package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class ee0 implements kkc, td {
    public final byte a;
    public final ge0 b;

    public ee0(ge0 ge0Var, byte b) {
        this.a = b;
        this.b = ge0Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yfc yfcVar = (yfc) obj;
        final View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        final ge0 ge0Var = this.b;
        if (!ge0Var.c.h(yfcVar)) {
            int i = yfcVar.d;
            if (i != 2 && yfcVar.a != 17) {
                if (i == 1) {
                    ge0Var.r = !ge0Var.r;
                    ge0Var.b.h3.O(true);
                    ge0Var.Z(true);
                    return;
                } else if (i == 6) {
                    y51 y51Var = ge0Var.c;
                    ge0Var.s = true;
                    y51Var.h = true;
                    ge0Var.b.h3.O(true);
                    ge0Var.Z(true);
                    return;
                } else if (i == 7) {
                    y51 y51Var2 = ge0Var.c;
                    ge0Var.s = false;
                    y51Var2.h = false;
                    ge0Var.b.h3.O(true);
                    ge0Var.Z(true);
                    return;
                } else if (i == 3) {
                    ge0Var.x = (byte) 0;
                    ge0Var.b.h3.O(true);
                    ge0Var.Z(true);
                    return;
                } else if (i == 4) {
                    ge0Var.x = (byte) 1;
                    ge0Var.b.h3.O(true);
                    ge0Var.Z(true);
                    return;
                } else if (i == 5) {
                    ge0Var.x = (byte) 2;
                    ge0Var.b.h3.O(true);
                    ge0Var.Z(true);
                    return;
                } else if (i == 8) {
                    xj.x(ge0Var.getParentActivity(), fg6.M0(2131752797, null), fg6.M0(2131752799, null), ge0Var.F, new vj() {
                        @Override
                        public final void B(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            ge0 ge0Var2 = ge0Var;
                            switch (b) {
                                case 0:
                                    ge0Var2.F = i2;
                                    ((ksb) view2).w(fg6.Q(i2), true);
                                    ge0Var2.Z(true);
                                    return;
                                default:
                                    ge0Var2.G = i2;
                                    ((ksb) view2).w(fg6.Q(i2), true);
                                    ge0Var2.Z(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 9) {
                    xj.x(ge0Var.getParentActivity(), fg6.M0(2131752800, null), fg6.M0(2131752799, null), ge0Var.G, new vj() {
                        @Override
                        public final void B(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            ge0 ge0Var2 = ge0Var;
                            switch (b) {
                                case 0:
                                    ge0Var2.F = i2;
                                    ((ksb) view2).w(fg6.Q(i2), true);
                                    ge0Var2.Z(true);
                                    return;
                                default:
                                    ge0Var2.G = i2;
                                    ((ksb) view2).w(fg6.Q(i2), true);
                                    ge0Var2.Z(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 10) {
                    boolean z = !ge0Var.w;
                    ge0Var.w = z;
                    ((osb) view).setChecked(z);
                    ge0Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", ge0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            ge0Var.presentFragment(new gw1(bundle));
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        ge0 ge0Var = this.b;
        switch (b) {
            case 1:
                ge0Var.c0();
                return;
            default:
                ge0Var.finishFragment();
                return;
        }
    }
}
