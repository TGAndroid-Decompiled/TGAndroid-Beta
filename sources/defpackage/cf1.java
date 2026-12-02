package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cf1 extends tb9 {
    public final jf1 c;

    public cf1(jf1 jf1Var) {
        this.c = jf1Var;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        jf1 jf1Var = this.c;
        ub9 ub9Var = jf1Var.b;
        ArrayList arrayList = jf1Var.w;
        if (ub9Var != null) {
            ArrayList arrayList2 = ub9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                ub9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                jf1Var.b.L2.add(Long.valueOf(gl.v2(3, arrayList.size() + 3)));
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
    public final void t(zc9 zc9Var, int i) {
        int i2;
        int i3;
        boolean z;
        jf1 jf1Var = this.c;
        long j = jf1Var.y;
        int i4 = zc9Var.f;
        View view = zc9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) jf1Var.w.get(i - 4);
                    ff1 ff1Var = (ff1) view;
                    if (tL_username.editable) {
                        jf1Var.F = ff1Var;
                    } else if (jf1Var.F == ff1Var) {
                        jf1Var.F = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ff1Var.a(tL_username, z, false, jf1Var.y);
                    return;
                }
                jf1Var.n = true;
                df1 df1Var = (df1) view;
                jf1Var.E = df1Var;
                df1Var.a.setText(jf1Var.r);
                jf1Var.n = false;
                return;
            }
            nqb nqbVar = (nqb) view;
            if (j != 0) {
                i3 = 2131752910;
            } else {
                i3 = 2131743283;
            }
            nqbVar.setText(ue6.M0(i3, null));
            return;
        }
        li5 li5Var = (li5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752958;
            } else {
                i2 = 2131745213;
            }
        } else {
            i2 = 2131743284;
        }
        li5Var.setText(ue6.M0(i2, null));
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        jf1 jf1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new zc9(new bf1(this, jf1Var.getParentActivity(), jf1Var.getResourceProvider()));
                    }
                    return new zc9(new df1(jf1Var, jf1Var.getParentActivity()));
                }
                return new zc9(new nqb(jf1Var.getParentActivity()));
            }
            if1 if1Var = new if1(jf1Var, jf1Var.getParentActivity());
            if1Var.setTag(-33024);
            return new zc9(if1Var);
        }
        return new zc9(new li5(jf1Var.getParentActivity()));
    }
}
