package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class bd0 implements efc, ed {
    public final byte a;
    public final dd0 b;

    public bd0(dd0 dd0Var, byte b) {
        this.a = b;
        this.b = dd0Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tac tacVar = (tac) obj;
        final View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        final dd0 dd0Var = this.b;
        if (!dd0Var.c.h(tacVar)) {
            int i = tacVar.d;
            if (i != 2 && tacVar.a != 17) {
                if (i == 1) {
                    dd0Var.r = !dd0Var.r;
                    dd0Var.b.g3.O(true);
                    dd0Var.X(true);
                    return;
                } else if (i == 6) {
                    v41 v41Var = dd0Var.c;
                    dd0Var.s = true;
                    v41Var.h = true;
                    dd0Var.b.g3.O(true);
                    dd0Var.X(true);
                    return;
                } else if (i == 7) {
                    v41 v41Var2 = dd0Var.c;
                    dd0Var.s = false;
                    v41Var2.h = false;
                    dd0Var.b.g3.O(true);
                    dd0Var.X(true);
                    return;
                } else if (i == 3) {
                    dd0Var.x = (byte) 0;
                    dd0Var.b.g3.O(true);
                    dd0Var.X(true);
                    return;
                } else if (i == 4) {
                    dd0Var.x = (byte) 1;
                    dd0Var.b.g3.O(true);
                    dd0Var.X(true);
                    return;
                } else if (i == 5) {
                    dd0Var.x = (byte) 2;
                    dd0Var.b.g3.O(true);
                    dd0Var.X(true);
                    return;
                } else if (i == 8) {
                    ij.x(dd0Var.getParentActivity(), sc6.M0(2131752796, null), sc6.M0(2131752798, null), dd0Var.F, new gj() {
                        @Override
                        public final void y(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            dd0 dd0Var2 = dd0Var;
                            switch (b) {
                                case 0:
                                    dd0Var2.F = i2;
                                    ((hnb) view2).w(sc6.Q(i2), true);
                                    dd0Var2.X(true);
                                    return;
                                default:
                                    dd0Var2.G = i2;
                                    ((hnb) view2).w(sc6.Q(i2), true);
                                    dd0Var2.X(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 9) {
                    ij.x(dd0Var.getParentActivity(), sc6.M0(2131752799, null), sc6.M0(2131752798, null), dd0Var.G, new gj() {
                        @Override
                        public final void y(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            dd0 dd0Var2 = dd0Var;
                            switch (b) {
                                case 0:
                                    dd0Var2.F = i2;
                                    ((hnb) view2).w(sc6.Q(i2), true);
                                    dd0Var2.X(true);
                                    return;
                                default:
                                    dd0Var2.G = i2;
                                    ((hnb) view2).w(sc6.Q(i2), true);
                                    dd0Var2.X(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 10) {
                    boolean z = !dd0Var.w;
                    dd0Var.w = z;
                    ((lnb) view).setChecked(z);
                    dd0Var.X(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", dd0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            dd0Var.presentFragment(new cv1(bundle));
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        dd0 dd0Var = this.b;
        switch (b) {
            case 1:
                dd0Var.a0();
                return;
            default:
                dd0Var.finishFragment();
                return;
        }
    }
}
