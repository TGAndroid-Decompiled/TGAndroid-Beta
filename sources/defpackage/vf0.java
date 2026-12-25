package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class vf0 implements axc, we {
    public final byte a;
    public final xf0 b;

    public vf0(xf0 xf0Var, byte b) {
        this.a = b;
        this.b = xf0Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yrc yrcVar = (yrc) obj;
        final View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        final xf0 xf0Var = this.b;
        if (!xf0Var.c.h(yrcVar)) {
            int i = yrcVar.d;
            if (i != 2 && yrcVar.a != 17) {
                if (i == 1) {
                    xf0Var.r = !xf0Var.r;
                    xf0Var.b.j3.O(true);
                    xf0Var.g0(true);
                    return;
                } else if (i == 6) {
                    s71 s71Var = xf0Var.c;
                    xf0Var.s = true;
                    s71Var.h = true;
                    xf0Var.b.j3.O(true);
                    xf0Var.g0(true);
                    return;
                } else if (i == 7) {
                    s71 s71Var2 = xf0Var.c;
                    xf0Var.s = false;
                    s71Var2.h = false;
                    xf0Var.b.j3.O(true);
                    xf0Var.g0(true);
                    return;
                } else if (i == 3) {
                    xf0Var.x = (byte) 0;
                    xf0Var.b.j3.O(true);
                    xf0Var.g0(true);
                    return;
                } else if (i == 4) {
                    xf0Var.x = (byte) 1;
                    xf0Var.b.j3.O(true);
                    xf0Var.g0(true);
                    return;
                } else if (i == 5) {
                    xf0Var.x = (byte) 2;
                    xf0Var.b.j3.O(true);
                    xf0Var.g0(true);
                    return;
                } else if (i == 8) {
                    el.x(xf0Var.getParentActivity(), uo6.M0(2131752766, null), uo6.M0(2131752768, null), xf0Var.I, new cl() {
                        @Override
                        public final void B(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            xf0 xf0Var2 = xf0Var;
                            switch (b) {
                                case 0:
                                    xf0Var2.I = i2;
                                    ((w3c) view2).w(uo6.Q(i2), true);
                                    xf0Var2.g0(true);
                                    return;
                                default:
                                    xf0Var2.J = i2;
                                    ((w3c) view2).w(uo6.Q(i2), true);
                                    xf0Var2.g0(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 9) {
                    el.x(xf0Var.getParentActivity(), uo6.M0(2131752769, null), uo6.M0(2131752768, null), xf0Var.J, new cl() {
                        @Override
                        public final void B(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            xf0 xf0Var2 = xf0Var;
                            switch (b) {
                                case 0:
                                    xf0Var2.I = i2;
                                    ((w3c) view2).w(uo6.Q(i2), true);
                                    xf0Var2.g0(true);
                                    return;
                                default:
                                    xf0Var2.J = i2;
                                    ((w3c) view2).w(uo6.Q(i2), true);
                                    xf0Var2.g0(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 10) {
                    boolean z = !xf0Var.w;
                    xf0Var.w = z;
                    ((a4c) view).setChecked(z);
                    xf0Var.g0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", xf0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            xf0Var.presentFragment(new wx1(bundle));
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        xf0 xf0Var = this.b;
        switch (b) {
            case 1:
                xf0Var.j0();
                return;
            default:
                xf0Var.finishFragment();
                return;
        }
    }
}
