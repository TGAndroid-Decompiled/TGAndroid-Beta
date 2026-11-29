package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class of1 extends t99 {
    public final vf1 c;

    public of1(vf1 vf1Var) {
        this.c = vf1Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        vf1 vf1Var = this.c;
        u99 u99Var = vf1Var.b;
        ArrayList arrayList = vf1Var.w;
        if (u99Var != null) {
            ArrayList arrayList2 = u99Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                u99Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                vf1Var.b.L2.add(Long.valueOf(hm.u2(3, arrayList.size() + 3)));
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
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3;
        boolean z;
        vf1 vf1Var = this.c;
        long j = vf1Var.y;
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) vf1Var.w.get(i - 4);
                    rf1 rf1Var = (rf1) view;
                    if (tL_username.editable) {
                        vf1Var.F = rf1Var;
                    } else if (vf1Var.F == rf1Var) {
                        vf1Var.F = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rf1Var.a(tL_username, z, false, vf1Var.y);
                    return;
                }
                vf1Var.n = true;
                pf1 pf1Var = (pf1) view;
                vf1Var.E = pf1Var;
                pf1Var.a.setText(vf1Var.r);
                vf1Var.n = false;
                return;
            }
            job jobVar = (job) view;
            if (j != 0) {
                i3 = 2131752886;
            } else {
                i3 = 2131743264;
            }
            jobVar.setText(nd6.M0(i3, null));
            return;
        }
        fh5 fh5Var = (fh5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752934;
            } else {
                i2 = 2131745194;
            }
        } else {
            i2 = 2131743265;
        }
        fh5Var.setText(nd6.M0(i2, null));
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        vf1 vf1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new xa9(new nf1(this, vf1Var.getParentActivity(), vf1Var.getResourceProvider()));
                    }
                    return new xa9(new pf1(vf1Var, vf1Var.getParentActivity()));
                }
                return new xa9(new job(vf1Var.getParentActivity()));
            }
            uf1 uf1Var = new uf1(vf1Var, vf1Var.getParentActivity());
            uf1Var.setTag(-33024);
            return new xa9(uf1Var);
        }
        return new xa9(new fh5(vf1Var.getParentActivity()));
    }
}
