package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class ke0 implements anc, vd {
    public final byte a;
    public final me0 b;

    public ke0(me0 me0Var, byte b) {
        this.a = b;
        this.b = me0Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kic kicVar = (kic) obj;
        final View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        final me0 me0Var = this.b;
        if (!me0Var.c.h(kicVar)) {
            int i = kicVar.d;
            if (i != 2 && kicVar.a != 17) {
                if (i == 1) {
                    me0Var.r = !me0Var.r;
                    me0Var.b.h3.O(true);
                    me0Var.a0(true);
                    return;
                } else if (i == 6) {
                    d61 d61Var = me0Var.c;
                    me0Var.s = true;
                    d61Var.h = true;
                    me0Var.b.h3.O(true);
                    me0Var.a0(true);
                    return;
                } else if (i == 7) {
                    d61 d61Var2 = me0Var.c;
                    me0Var.s = false;
                    d61Var2.h = false;
                    me0Var.b.h3.O(true);
                    me0Var.a0(true);
                    return;
                } else if (i == 3) {
                    me0Var.x = (byte) 0;
                    me0Var.b.h3.O(true);
                    me0Var.a0(true);
                    return;
                } else if (i == 4) {
                    me0Var.x = (byte) 1;
                    me0Var.b.h3.O(true);
                    me0Var.a0(true);
                    return;
                } else if (i == 5) {
                    me0Var.x = (byte) 2;
                    me0Var.b.h3.O(true);
                    me0Var.a0(true);
                    return;
                } else if (i == 8) {
                    dk.x(me0Var.getParentActivity(), ki6.M0(2131752798, null), ki6.M0(2131752800, null), me0Var.F, new bk() {
                        @Override
                        public final void H(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            me0 me0Var2 = me0Var;
                            switch (b) {
                                case 0:
                                    me0Var2.F = i2;
                                    ((avb) view2).w(ki6.Q(i2), true);
                                    me0Var2.a0(true);
                                    return;
                                default:
                                    me0Var2.G = i2;
                                    ((avb) view2).w(ki6.Q(i2), true);
                                    me0Var2.a0(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 9) {
                    dk.x(me0Var.getParentActivity(), ki6.M0(2131752801, null), ki6.M0(2131752800, null), me0Var.G, new bk() {
                        @Override
                        public final void H(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            me0 me0Var2 = me0Var;
                            switch (b) {
                                case 0:
                                    me0Var2.F = i2;
                                    ((avb) view2).w(ki6.Q(i2), true);
                                    me0Var2.a0(true);
                                    return;
                                default:
                                    me0Var2.G = i2;
                                    ((avb) view2).w(ki6.Q(i2), true);
                                    me0Var2.a0(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 10) {
                    boolean z = !me0Var.w;
                    me0Var.w = z;
                    ((evb) view).setChecked(z);
                    me0Var.a0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", me0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            me0Var.presentFragment(new gw1(bundle));
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        me0 me0Var = this.b;
        switch (b) {
            case 1:
                me0Var.d0();
                return;
            default:
                me0Var.finishFragment();
                return;
        }
    }
}
