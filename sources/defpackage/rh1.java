package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rh1 extends tn9 {
    public final yh1 c;

    public rh1(yh1 yh1Var) {
        this.c = yh1Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        yh1 yh1Var = this.c;
        un9 un9Var = yh1Var.b;
        ArrayList arrayList = yh1Var.w;
        if (un9Var != null) {
            ArrayList arrayList2 = un9Var.O2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                un9Var.O2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                yh1Var.b.O2.add(Long.valueOf(cn.y2(3, arrayList.size() + 3)));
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
    public final void t(vo9 vo9Var, int i) {
        int i2;
        int i3;
        boolean z;
        yh1 yh1Var = this.c;
        long j = yh1Var.y;
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) yh1Var.w.get(i - 4);
                    uh1 uh1Var = (uh1) view;
                    if (tL_username.editable) {
                        yh1Var.I = uh1Var;
                    } else if (yh1Var.I == uh1Var) {
                        yh1Var.I = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uh1Var.a(tL_username, z, false, yh1Var.y);
                    return;
                }
                yh1Var.n = true;
                sh1 sh1Var = (sh1) view;
                yh1Var.H = sh1Var;
                sh1Var.a.setText(yh1Var.r);
                yh1Var.n = false;
                return;
            }
            m4c m4cVar = (m4c) view;
            if (j != 0) {
                i3 = 2131752880;
            } else {
                i3 = 2131743090;
            }
            m4cVar.setText(uo6.M0(i3, null));
            return;
        }
        tr5 tr5Var = (tr5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752928;
            } else {
                i2 = 2131745054;
            }
        } else {
            i2 = 2131743091;
        }
        tr5Var.setText(uo6.M0(i2, null));
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        yh1 yh1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new vo9(new qh1(this, yh1Var.getParentActivity(), yh1Var.getResourceProvider()));
                    }
                    return new vo9(new sh1(yh1Var, yh1Var.getParentActivity()));
                }
                return new vo9(new m4c(yh1Var.getParentActivity()));
            }
            xh1 xh1Var = new xh1(yh1Var, yh1Var.getParentActivity());
            xh1Var.setTag(-33024);
            return new vo9(xh1Var);
        }
        return new vo9(new tr5(yh1Var.getParentActivity()));
    }
}
