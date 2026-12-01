package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ui4 extends pb9 {
    public final Context r;
    public final byte s;
    public final zi4 w;

    public ui4(zi4 zi4Var, Context context, int i) {
        this.w = zi4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) zi4Var.r.get(arrayList.get(i))).size();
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
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !zi4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        if (view == null) {
            view = new m85(this.r, null);
            view.setBackgroundColor(etb.w0(null, etb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            m85 m85Var = (m85) view;
            m85Var.setText(ue6.e0(((z77) ((ArrayList) zi4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, zc9 zc9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, zc9 zc9Var) {
        boolean z;
        boolean z2;
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) zi4Var.r.get((String) arrayList.get(i));
            int i4 = zc9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        uja ujaVar = (uja) view;
                        z77 z77Var = (z77) arrayList2.get(i2);
                        if (ujaVar.getMessage() != null && ujaVar.getMessage().e1() == z77Var.e1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zi4Var.N)) {
                            z3 = true;
                        }
                        ujaVar.f(z77Var, z3);
                        ujaVar.getViewTreeObserver().addOnPreDrawListener(new n42(this, ujaVar, z77Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                yja yjaVar = (yja) view;
                z77 z77Var2 = (z77) arrayList2.get(i2);
                if (yjaVar.getMessage() != null && yjaVar.getMessage().e1() == z77Var2.e1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zi4Var.N)) {
                    z = true;
                }
                yjaVar.c(z77Var2, z);
                yjaVar.getViewTreeObserver().addOnPreDrawListener(new n42(this, yjaVar, z77Var2, z3, (byte) 2));
                return;
            }
            ((m85) view).setText(ue6.e0(((z77) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout m85Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ti4(this, context);
                } else {
                    rm4 rm4Var = new rm4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        rm4Var.setViewType(3);
                    } else {
                        rm4Var.setViewType(4);
                    }
                    rm4Var.setIsSingleCell(true);
                    frameLayout = rm4Var;
                }
                return rw6.h(frameLayout, frameLayout, -1, -2);
            }
            m85Var = new yja(2, null, context);
        } else {
            m85Var = new m85(context, null);
        }
        frameLayout = m85Var;
        return rw6.h(frameLayout, frameLayout, -1, -2);
    }
}
