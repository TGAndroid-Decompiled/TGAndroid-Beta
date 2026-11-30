package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class qh4 extends g99 {
    public final Context r;
    public final byte s;
    public final vh4 w;

    public qh4(vh4 vh4Var, Context context, int i) {
        this.w = vh4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) vh4Var.r.get(arrayList.get(i))).size();
        if (i == 0) {
            i2 = 0;
        }
        return size + i2;
    }

    @Override
    public final int P(int i, int i2) {
        if (i >= this.w.n.size()) {
            return 2;
        }
        if (i != 0 && i2 == 0) {
            return 0;
        }
        byte b = this.s;
        if (b != 2 && b != 4) {
            return 1;
        }
        return 3;
    }

    @Override
    public final int R() {
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !vh4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        if (view == null) {
            view = new m65(this.r, null);
            view.setBackgroundColor(pqb.w0(null, pqb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            m65 m65Var = (m65) view;
            m65Var.setText(sc6.e0(((y57) ((ArrayList) vh4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, na9 na9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, na9 na9Var) {
        boolean z;
        boolean z2;
        vh4 vh4Var = this.w;
        ArrayList arrayList = vh4Var.n;
        int i3 = na9Var.f;
        View view = na9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) vh4Var.r.get((String) arrayList.get(i));
            int i4 = na9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        iha ihaVar = (iha) view;
                        y57 y57Var = (y57) arrayList2.get(i2);
                        if (ihaVar.getMessage() != null && ihaVar.getMessage().e1() == y57Var.e1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vh4Var.N)) {
                            z3 = true;
                        }
                        ihaVar.f(y57Var, z3);
                        ihaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, ihaVar, y57Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                mha mhaVar = (mha) view;
                y57 y57Var2 = (y57) arrayList2.get(i2);
                if (mhaVar.getMessage() != null && mhaVar.getMessage().e1() == y57Var2.e1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vh4Var.N)) {
                    z = true;
                }
                mhaVar.c(y57Var2, z);
                mhaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, mhaVar, y57Var2, z3, (byte) 2));
                return;
            }
            ((m65) view).setText(sc6.e0(((y57) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout m65Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ph4(this, context);
                } else {
                    pl4 pl4Var = new pl4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        pl4Var.setViewType(3);
                    } else {
                        pl4Var.setViewType(4);
                    }
                    pl4Var.setIsSingleCell(true);
                    frameLayout = pl4Var;
                }
                return uv6.h(frameLayout, frameLayout, -1, -2);
            }
            m65Var = new mha(2, null, context);
        } else {
            m65Var = new m65(context, null);
        }
        frameLayout = m65Var;
        return uv6.h(frameLayout, frameLayout, -1, -2);
    }
}
