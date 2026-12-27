package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class tf0 implements ohe, ve {
    public final byte a;
    public final vf0 b;

    public tf0(vf0 vf0Var, byte b) {
        this.a = b;
        this.b = vf0Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lce lceVar = (lce) obj;
        final View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        final vf0 vf0Var = this.b;
        if (!vf0Var.c.h(lceVar)) {
            int i = lceVar.d;
            if (i != 2 && lceVar.a != 17) {
                if (i == 1) {
                    vf0Var.r = !vf0Var.r;
                    vf0Var.b.j3.O(true);
                    vf0Var.h0(true);
                    return;
                } else if (i == 6) {
                    o71 o71Var = vf0Var.c;
                    vf0Var.s = true;
                    o71Var.h = true;
                    vf0Var.b.j3.O(true);
                    vf0Var.h0(true);
                    return;
                } else if (i == 7) {
                    o71 o71Var2 = vf0Var.c;
                    vf0Var.s = false;
                    o71Var2.h = false;
                    vf0Var.b.j3.O(true);
                    vf0Var.h0(true);
                    return;
                } else if (i == 3) {
                    vf0Var.x = (byte) 0;
                    vf0Var.b.j3.O(true);
                    vf0Var.h0(true);
                    return;
                } else if (i == 4) {
                    vf0Var.x = (byte) 1;
                    vf0Var.b.j3.O(true);
                    vf0Var.h0(true);
                    return;
                } else if (i == 5) {
                    vf0Var.x = (byte) 2;
                    vf0Var.b.j3.O(true);
                    vf0Var.h0(true);
                    return;
                } else if (i == 8) {
                    dl.x(vf0Var.getParentActivity(), qo6.M0(2131752766, null), qo6.M0(2131752768, null), vf0Var.I, new bl() {
                        @Override
                        public final void D(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            vf0 vf0Var2 = vf0Var;
                            switch (b) {
                                case 0:
                                    vf0Var2.I = i2;
                                    ((hod) view2).w(qo6.Q(i2), true);
                                    vf0Var2.h0(true);
                                    return;
                                default:
                                    vf0Var2.J = i2;
                                    ((hod) view2).w(qo6.Q(i2), true);
                                    vf0Var2.h0(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 9) {
                    dl.x(vf0Var.getParentActivity(), qo6.M0(2131752769, null), qo6.M0(2131752768, null), vf0Var.J, new bl() {
                        @Override
                        public final void D(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            vf0 vf0Var2 = vf0Var;
                            switch (b) {
                                case 0:
                                    vf0Var2.I = i2;
                                    ((hod) view2).w(qo6.Q(i2), true);
                                    vf0Var2.h0(true);
                                    return;
                                default:
                                    vf0Var2.J = i2;
                                    ((hod) view2).w(qo6.Q(i2), true);
                                    vf0Var2.h0(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 10) {
                    boolean z = !vf0Var.w;
                    vf0Var.w = z;
                    ((lod) view).setChecked(z);
                    vf0Var.h0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", vf0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            vf0Var.presentFragment(new rx1(bundle));
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        vf0 vf0Var = this.b;
        switch (b) {
            case 1:
                vf0Var.k0();
                return;
            default:
                vf0Var.finishFragment();
                return;
        }
    }
}
