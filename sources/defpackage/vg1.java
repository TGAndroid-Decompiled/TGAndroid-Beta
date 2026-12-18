package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vg1 extends an9 {
    public final ch1 c;

    public vg1(ch1 ch1Var) {
        this.c = ch1Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        ch1 ch1Var = this.c;
        bn9 bn9Var = ch1Var.b;
        ArrayList arrayList = ch1Var.w;
        if (bn9Var != null) {
            ArrayList arrayList2 = bn9Var.O2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                bn9Var.O2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                ch1Var.b.O2.add(Long.valueOf(cm.x2(3, arrayList.size() + 3)));
            }
        }
        if (arrayList.size() > 0) {
            i = arrayList.size() + 2;
        } else {
            i = 0;
        }
        return i + 3;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 0;
        }
        if (i == b() - 1) {
            return 2;
        }
        return 4;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3;
        boolean z;
        ch1 ch1Var = this.c;
        long j = ch1Var.y;
        int i4 = co9Var.f;
        View view = co9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) ch1Var.w.get(i - 4);
                    yg1 yg1Var = (yg1) view;
                    if (tL_username.editable) {
                        ch1Var.I = yg1Var;
                    } else if (ch1Var.I == yg1Var) {
                        ch1Var.I = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yg1Var.a(tL_username, z, false, ch1Var.y);
                    return;
                }
                ch1Var.n = true;
                wg1 wg1Var = (wg1) view;
                ch1Var.H = wg1Var;
                wg1Var.a.setText(ch1Var.r);
                ch1Var.n = false;
                return;
            }
            r3c r3cVar = (r3c) view;
            if (j != 0) {
                i3 = 2131752912;
            } else {
                i3 = 2131743163;
            }
            r3cVar.setText(on6.M0(i3, null));
            return;
        }
        qq5 qq5Var = (qq5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752960;
            } else {
                i2 = 2131745096;
            }
        } else {
            i2 = 2131743164;
        }
        qq5Var.setText(on6.M0(i2, null));
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ch1 ch1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new co9(new ug1(this, ch1Var.getParentActivity(), ch1Var.getResourceProvider()));
                    }
                    return new co9(new wg1(ch1Var, ch1Var.getParentActivity()));
                }
                return new co9(new r3c(ch1Var.getParentActivity()));
            }
            bh1 bh1Var = new bh1(ch1Var, ch1Var.getParentActivity());
            bh1Var.setTag(-33024);
            return new co9(bh1Var);
        }
        return new co9(new qq5(ch1Var.getParentActivity()));
    }
}
