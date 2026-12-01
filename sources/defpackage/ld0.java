package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class ld0 implements qhc, ed {
    public final byte a;
    public final nd0 b;

    public ld0(nd0 nd0Var, byte b) {
        this.a = b;
        this.b = nd0Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        fdc fdcVar = (fdc) obj;
        final View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        final nd0 nd0Var = this.b;
        if (!nd0Var.c.h(fdcVar)) {
            int i = fdcVar.d;
            if (i != 2 && fdcVar.a != 17) {
                if (i == 1) {
                    nd0Var.r = !nd0Var.r;
                    nd0Var.b.g3.O(true);
                    nd0Var.Y(true);
                    return;
                } else if (i == 6) {
                    g51 g51Var = nd0Var.c;
                    nd0Var.s = true;
                    g51Var.h = true;
                    nd0Var.b.g3.O(true);
                    nd0Var.Y(true);
                    return;
                } else if (i == 7) {
                    g51 g51Var2 = nd0Var.c;
                    nd0Var.s = false;
                    g51Var2.h = false;
                    nd0Var.b.g3.O(true);
                    nd0Var.Y(true);
                    return;
                } else if (i == 3) {
                    nd0Var.x = (byte) 0;
                    nd0Var.b.g3.O(true);
                    nd0Var.Y(true);
                    return;
                } else if (i == 4) {
                    nd0Var.x = (byte) 1;
                    nd0Var.b.g3.O(true);
                    nd0Var.Y(true);
                    return;
                } else if (i == 5) {
                    nd0Var.x = (byte) 2;
                    nd0Var.b.g3.O(true);
                    nd0Var.Y(true);
                    return;
                } else if (i == 8) {
                    ij.x(nd0Var.getParentActivity(), ve6.M0(2131752796, null), ve6.M0(2131752798, null), nd0Var.F, new gj() {
                        @Override
                        public final void y(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            nd0 nd0Var2 = nd0Var;
                            switch (b) {
                                case 0:
                                    nd0Var2.F = i2;
                                    ((vpb) view2).w(ve6.Q(i2), true);
                                    nd0Var2.Y(true);
                                    return;
                                default:
                                    nd0Var2.G = i2;
                                    ((vpb) view2).w(ve6.Q(i2), true);
                                    nd0Var2.Y(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 9) {
                    ij.x(nd0Var.getParentActivity(), ve6.M0(2131752799, null), ve6.M0(2131752798, null), nd0Var.G, new gj() {
                        @Override
                        public final void y(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            nd0 nd0Var2 = nd0Var;
                            switch (b) {
                                case 0:
                                    nd0Var2.F = i2;
                                    ((vpb) view2).w(ve6.Q(i2), true);
                                    nd0Var2.Y(true);
                                    return;
                                default:
                                    nd0Var2.G = i2;
                                    ((vpb) view2).w(ve6.Q(i2), true);
                                    nd0Var2.Y(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 10) {
                    boolean z = !nd0Var.w;
                    nd0Var.w = z;
                    ((zpb) view).setChecked(z);
                    nd0Var.Y(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", nd0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            nd0Var.presentFragment(new ov1(bundle));
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        nd0 nd0Var = this.b;
        switch (b) {
            case 1:
                nd0Var.b0();
                return;
            default:
                nd0Var.finishFragment();
                return;
        }
    }
}
