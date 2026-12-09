package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class je0 implements elc, vd {
    public final byte a;
    public final le0 b;

    public je0(le0 le0Var, byte b) {
        this.a = b;
        this.b = le0Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        sgc sgcVar = (sgc) obj;
        final View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        final le0 le0Var = this.b;
        if (!le0Var.c.h(sgcVar)) {
            int i = sgcVar.d;
            if (i != 2 && sgcVar.a != 17) {
                if (i == 1) {
                    le0Var.r = !le0Var.r;
                    le0Var.b.h3.O(true);
                    le0Var.Z(true);
                    return;
                } else if (i == 6) {
                    d61 d61Var = le0Var.c;
                    le0Var.s = true;
                    d61Var.h = true;
                    le0Var.b.h3.O(true);
                    le0Var.Z(true);
                    return;
                } else if (i == 7) {
                    d61 d61Var2 = le0Var.c;
                    le0Var.s = false;
                    d61Var2.h = false;
                    le0Var.b.h3.O(true);
                    le0Var.Z(true);
                    return;
                } else if (i == 3) {
                    le0Var.x = (byte) 0;
                    le0Var.b.h3.O(true);
                    le0Var.Z(true);
                    return;
                } else if (i == 4) {
                    le0Var.x = (byte) 1;
                    le0Var.b.h3.O(true);
                    le0Var.Z(true);
                    return;
                } else if (i == 5) {
                    le0Var.x = (byte) 2;
                    le0Var.b.h3.O(true);
                    le0Var.Z(true);
                    return;
                } else if (i == 8) {
                    dk.x(le0Var.getParentActivity(), kh6.M0(2131752797, null), kh6.M0(2131752799, null), le0Var.F, new bk() {
                        @Override
                        public final void A(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            le0 le0Var2 = le0Var;
                            switch (b) {
                                case 0:
                                    le0Var2.F = i2;
                                    ((gtb) view2).w(kh6.Q(i2), true);
                                    le0Var2.Z(true);
                                    return;
                                default:
                                    le0Var2.G = i2;
                                    ((gtb) view2).w(kh6.Q(i2), true);
                                    le0Var2.Z(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 9) {
                    dk.x(le0Var.getParentActivity(), kh6.M0(2131752800, null), kh6.M0(2131752799, null), le0Var.G, new bk() {
                        @Override
                        public final void A(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            le0 le0Var2 = le0Var;
                            switch (b) {
                                case 0:
                                    le0Var2.F = i2;
                                    ((gtb) view2).w(kh6.Q(i2), true);
                                    le0Var2.Z(true);
                                    return;
                                default:
                                    le0Var2.G = i2;
                                    ((gtb) view2).w(kh6.Q(i2), true);
                                    le0Var2.Z(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 10) {
                    boolean z = !le0Var.w;
                    le0Var.w = z;
                    ((ktb) view).setChecked(z);
                    le0Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", le0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            le0Var.presentFragment(new kw1(bundle));
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        le0 le0Var = this.b;
        switch (b) {
            case 1:
                le0Var.c0();
                return;
            default:
                le0Var.finishFragment();
                return;
        }
    }
}
