package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class af0 implements sbf, re {
    public final byte a;
    public final cf0 b;

    public af0(cf0 cf0Var, byte b) {
        this.a = b;
        this.b = cf0Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        v6f v6fVar = (v6f) obj;
        final View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        final cf0 cf0Var = this.b;
        if (!cf0Var.c.h(v6fVar)) {
            int i = v6fVar.d;
            if (i != 2 && v6fVar.a != 17) {
                if (i == 1) {
                    cf0Var.r = !cf0Var.r;
                    cf0Var.b.j3.O(true);
                    cf0Var.h0(true);
                    return;
                } else if (i == 6) {
                    l61 l61Var = cf0Var.c;
                    cf0Var.s = true;
                    l61Var.h = true;
                    cf0Var.b.j3.O(true);
                    cf0Var.h0(true);
                    return;
                } else if (i == 7) {
                    l61 l61Var2 = cf0Var.c;
                    cf0Var.s = false;
                    l61Var2.h = false;
                    cf0Var.b.j3.O(true);
                    cf0Var.h0(true);
                    return;
                } else if (i == 3) {
                    cf0Var.x = (byte) 0;
                    cf0Var.b.j3.O(true);
                    cf0Var.h0(true);
                    return;
                } else if (i == 4) {
                    cf0Var.x = (byte) 1;
                    cf0Var.b.j3.O(true);
                    cf0Var.h0(true);
                    return;
                } else if (i == 5) {
                    cf0Var.x = (byte) 2;
                    cf0Var.b.j3.O(true);
                    cf0Var.h0(true);
                    return;
                } else if (i == 8) {
                    qk.x(cf0Var.getParentActivity(), fj6.M0(2131752766, null), fj6.M0(2131752768, null), cf0Var.I, new ok() {
                        @Override
                        public final void C(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            cf0 cf0Var2 = cf0Var;
                            switch (b) {
                                case 0:
                                    cf0Var2.I = i2;
                                    ((pie) view2).w(fj6.Q(i2), true);
                                    cf0Var2.h0(true);
                                    return;
                                default:
                                    cf0Var2.J = i2;
                                    ((pie) view2).w(fj6.Q(i2), true);
                                    cf0Var2.h0(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 9) {
                    qk.x(cf0Var.getParentActivity(), fj6.M0(2131752769, null), fj6.M0(2131752768, null), cf0Var.J, new ok() {
                        @Override
                        public final void C(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            cf0 cf0Var2 = cf0Var;
                            switch (b) {
                                case 0:
                                    cf0Var2.I = i2;
                                    ((pie) view2).w(fj6.Q(i2), true);
                                    cf0Var2.h0(true);
                                    return;
                                default:
                                    cf0Var2.J = i2;
                                    ((pie) view2).w(fj6.Q(i2), true);
                                    cf0Var2.h0(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 10) {
                    boolean z = !cf0Var.w;
                    cf0Var.w = z;
                    ((tie) view).setChecked(z);
                    cf0Var.h0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", cf0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            cf0Var.presentFragment(new yv1(bundle));
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        cf0 cf0Var = this.b;
        switch (b) {
            case 1:
                cf0Var.k0();
                return;
            default:
                cf0Var.finishFragment();
                return;
        }
    }
}
