package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class pp4 extends pn9 {
    public final Context r;
    public final byte s;
    public final vp4 w;

    public pp4(vp4 vp4Var, Context context, int i) {
        this.w = vp4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(un9 un9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        vp4 vp4Var = this.w;
        ArrayList arrayList = vp4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) vp4Var.r.get(arrayList.get(i))).size();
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
        vp4 vp4Var = this.w;
        ArrayList arrayList = vp4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !vp4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        vp4 vp4Var = this.w;
        ArrayList arrayList = vp4Var.n;
        if (view == null) {
            view = new rh5(this.r, null);
            view.setBackgroundColor(d7c.v0(null, d7c.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            rh5 rh5Var = (rh5) view;
            rh5Var.setText(uo6.e0(((qh7) ((ArrayList) vp4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, vo9 vo9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, vo9 vo9Var) {
        boolean z;
        boolean z2;
        vp4 vp4Var = this.w;
        ArrayList arrayList = vp4Var.n;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) vp4Var.r.get((String) arrayList.get(i));
            int i4 = vo9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        vwa vwaVar = (vwa) view;
                        qh7 qh7Var = (qh7) arrayList2.get(i2);
                        if (vwaVar.getMessage() != null && vwaVar.getMessage().i1() == qh7Var.i1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vp4Var.Q)) {
                            z3 = true;
                        }
                        vwaVar.f(qh7Var, z3);
                        vwaVar.getViewTreeObserver().addOnPreDrawListener(new c72(this, vwaVar, qh7Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                zwa zwaVar = (zwa) view;
                qh7 qh7Var2 = (qh7) arrayList2.get(i2);
                if (zwaVar.getMessage() != null && zwaVar.getMessage().i1() == qh7Var2.i1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vp4Var.Q)) {
                    z = true;
                }
                zwaVar.c(qh7Var2, z);
                zwaVar.getViewTreeObserver().addOnPreDrawListener(new c72(this, zwaVar, qh7Var2, z3, (byte) 2));
                return;
            }
            ((rh5) view).setText(uo6.e0(((qh7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout rh5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new op4(this, context);
                } else {
                    nt4 nt4Var = new nt4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        nt4Var.setViewType(3);
                    } else {
                        nt4Var.setViewType(4);
                    }
                    nt4Var.setIsSingleCell(true);
                    frameLayout = nt4Var;
                }
                return jz6.h(frameLayout, frameLayout, -1, -2);
            }
            rh5Var = new zwa(2, null, context);
        } else {
            rh5Var = new rh5(context, null);
        }
        frameLayout = rh5Var;
        return jz6.h(frameLayout, frameLayout, -1, -2);
    }
}
