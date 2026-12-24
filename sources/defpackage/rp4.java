package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class rp4 extends po9 {
    public final Context r;
    public final byte s;
    public final xp4 w;

    public rp4(xp4 xp4Var, Context context, int i) {
        this.w = xp4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        xp4 xp4Var = this.w;
        ArrayList arrayList = xp4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) xp4Var.r.get(arrayList.get(i))).size();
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
        xp4 xp4Var = this.w;
        ArrayList arrayList = xp4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !xp4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        xp4 xp4Var = this.w;
        ArrayList arrayList = xp4Var.n;
        if (view == null) {
            view = new vh5(this.r, null);
            view.setBackgroundColor(l8c.v0(null, l8c.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            vh5 vh5Var = (vh5) view;
            vh5Var.setText(xo6.e0(((fi7) ((ArrayList) xp4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, vp9 vp9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, vp9 vp9Var) {
        boolean z;
        boolean z2;
        xp4 xp4Var = this.w;
        ArrayList arrayList = xp4Var.n;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) xp4Var.r.get((String) arrayList.get(i));
            int i4 = vp9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        wxa wxaVar = (wxa) view;
                        fi7 fi7Var = (fi7) arrayList2.get(i2);
                        if (wxaVar.getMessage() != null && wxaVar.getMessage().i1() == fi7Var.i1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && xp4Var.Q)) {
                            z3 = true;
                        }
                        wxaVar.f(fi7Var, z3);
                        wxaVar.getViewTreeObserver().addOnPreDrawListener(new e72(this, wxaVar, fi7Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                aya ayaVar = (aya) view;
                fi7 fi7Var2 = (fi7) arrayList2.get(i2);
                if (ayaVar.getMessage() != null && ayaVar.getMessage().i1() == fi7Var2.i1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && xp4Var.Q)) {
                    z = true;
                }
                ayaVar.c(fi7Var2, z);
                ayaVar.getViewTreeObserver().addOnPreDrawListener(new e72(this, ayaVar, fi7Var2, z3, (byte) 2));
                return;
            }
            ((vh5) view).setText(xo6.e0(((fi7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout vh5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new qp4(this, context);
                } else {
                    pt4 pt4Var = new pt4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        pt4Var.setViewType(3);
                    } else {
                        pt4Var.setViewType(4);
                    }
                    pt4Var.setIsSingleCell(true);
                    frameLayout = pt4Var;
                }
                return yz6.g(frameLayout, frameLayout, -1, -2);
            }
            vh5Var = new aya(2, null, context);
        } else {
            vh5Var = new vh5(context, null);
        }
        frameLayout = vh5Var;
        return yz6.g(frameLayout, frameLayout, -1, -2);
    }
}
