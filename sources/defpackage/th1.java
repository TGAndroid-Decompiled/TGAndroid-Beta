package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class th1 extends to9 {
    public final ai1 c;

    public th1(ai1 ai1Var) {
        this.c = ai1Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        ai1 ai1Var = this.c;
        uo9 uo9Var = ai1Var.b;
        ArrayList arrayList = ai1Var.w;
        if (uo9Var != null) {
            ArrayList arrayList2 = uo9Var.O2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                uo9Var.O2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                ai1Var.b.O2.add(Long.valueOf(cn.y2(3, arrayList.size() + 3)));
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
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3;
        boolean z;
        ai1 ai1Var = this.c;
        long j = ai1Var.y;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) ai1Var.w.get(i - 4);
                    wh1 wh1Var = (wh1) view;
                    if (tL_username.editable) {
                        ai1Var.I = wh1Var;
                    } else if (ai1Var.I == wh1Var) {
                        ai1Var.I = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wh1Var.a(tL_username, z, false, ai1Var.y);
                    return;
                }
                ai1Var.n = true;
                uh1 uh1Var = (uh1) view;
                ai1Var.H = uh1Var;
                uh1Var.a.setText(ai1Var.r);
                ai1Var.n = false;
                return;
            }
            s5c s5cVar = (s5c) view;
            if (j != 0) {
                i3 = 2131752880;
            } else {
                i3 = 2131743087;
            }
            s5cVar.setText(xo6.M0(i3, null));
            return;
        }
        xr5 xr5Var = (xr5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752928;
            } else {
                i2 = 2131745051;
            }
        } else {
            i2 = 2131743088;
        }
        xr5Var.setText(xo6.M0(i2, null));
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        ai1 ai1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new vp9(new sh1(this, ai1Var.getParentActivity(), ai1Var.getResourceProvider()));
                    }
                    return new vp9(new uh1(ai1Var, ai1Var.getParentActivity()));
                }
                return new vp9(new s5c(ai1Var.getParentActivity()));
            }
            zh1 zh1Var = new zh1(ai1Var, ai1Var.getParentActivity());
            zh1Var.setTag(-33024);
            return new vp9(zh1Var);
        }
        return new vp9(new xr5(ai1Var.getParentActivity()));
    }
}
