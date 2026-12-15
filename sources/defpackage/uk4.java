package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class uk4 extends zf9 {
    public final Context r;
    public final byte s;
    public final zk4 w;

    public uk4(zk4 zk4Var, Context context, int i) {
        this.w = zk4Var;
        this.r = context;
        this.s = i;
    }

    @Override
    public final String F(int i) {
        return null;
    }

    @Override
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override
    public final int M(int i) {
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i2 = 1;
        if (i >= arrayList.size()) {
            return 1;
        }
        int size = ((ArrayList) zk4Var.r.get(arrayList.get(i))).size();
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
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !zk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override
    public final View T(int i, View view) {
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        if (view == null) {
            view = new vb5(this.r, null);
            view.setBackgroundColor(eyb.v0(null, eyb.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            vb5 vb5Var = (vb5) view;
            vb5Var.setText(ii6.e0(((bb7) ((ArrayList) zk4Var.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override
    public final boolean V(int i, int i2, fh9 fh9Var) {
        if (i != 0 && i2 == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void W(int i, int i2, fh9 fh9Var) {
        boolean z;
        boolean z2;
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) zk4Var.r.get((String) arrayList.get(i));
            int i4 = fh9Var.f;
            boolean z3 = false;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 3) {
                        if (i != 0) {
                            i2--;
                        }
                        foa foaVar = (foa) view;
                        bb7 bb7Var = (bb7) arrayList2.get(i2);
                        if (foaVar.getMessage() != null && foaVar.getMessage().f1() == bb7Var.f1()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zk4Var.N)) {
                            z3 = true;
                        }
                        foaVar.f(bb7Var, z3);
                        foaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, foaVar, bb7Var, z2, (byte) 3));
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    i2--;
                }
                joa joaVar = (joa) view;
                bb7 bb7Var2 = (bb7) arrayList2.get(i2);
                if (joaVar.getMessage() != null && joaVar.getMessage().f1() == bb7Var2.f1()) {
                    z = false;
                    z3 = true;
                } else {
                    z = false;
                }
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zk4Var.N)) {
                    z = true;
                }
                joaVar.c(bb7Var2, z);
                joaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, joaVar, bb7Var2, z3, (byte) 2));
                return;
            }
            ((vb5) view).setText(ii6.e0(((bb7) arrayList2.get(0)).k.date, false));
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout vb5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new tk4(this, context);
                } else {
                    ro4 ro4Var = new ro4(context, null);
                    byte b = this.s;
                    if (b != 2 && b != 4) {
                        ro4Var.setViewType(3);
                    } else {
                        ro4Var.setViewType(4);
                    }
                    ro4Var.setIsSingleCell(true);
                    frameLayout = ro4Var;
                }
                return e37.h(frameLayout, frameLayout, -1, -2);
            }
            vb5Var = new joa(2, null, context);
        } else {
            vb5Var = new vb5(context, null);
        }
        frameLayout = vb5Var;
        return e37.h(frameLayout, frameLayout, -1, -2);
    }
}
