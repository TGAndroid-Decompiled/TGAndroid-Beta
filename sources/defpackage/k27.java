package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class k27 extends Handler {
    public boolean a;
    public boolean b;
    public final m27 c;

    public k27(m27 m27Var, Looper looper) {
        super(looper);
        this.c = m27Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        boolean z4 = false;
        if (this.a && z) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.a = z3;
        if (this.b && z2) {
            z4 = true;
        }
        this.b = z4;
        if (!hasMessages(1)) {
            sendEmptyMessage(1);
        }
    }

    @Override
    public final void handleMessage(Message message) {
        m27 m27Var;
        boolean z;
        ys5 ys5Var;
        ht htVar;
        int i;
        l17 l17Var;
        boolean z2;
        x9c x9cVar;
        boolean z3;
        int i2;
        tm8 tm8Var;
        uzb uzbVar;
        x9c x9cVar2;
        m27 m27Var2 = this.c;
        g47 g47Var = m27Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            en8 en8Var = m27Var2.s;
            m27Var2.t();
            uzb T0 = m27Var2.t.T0();
            m27Var2.t();
            en8 c = en8Var.c(T0, m27Var2.t.R0(), m27Var2.s.k);
            m27Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            en8 b0 = g47Var.b0(c);
            f27 f27Var = g47Var.b;
            en8 a0 = g47Var.a0(b0);
            x9c x9cVar3 = a0.F;
            uzb uzbVar2 = a0.j;
            ys5 M = f27Var.M();
            ht htVar2 = (ht) f27Var.c;
            int i3 = 0;
            while (i3 < M.size()) {
                l17 l17Var2 = (l17) M.get(i3);
                try {
                    if (!f27Var.Y(l17Var2)) {
                        m27Var = m27Var2;
                        z = z5;
                        ys5Var = M;
                        htVar = htVar2;
                        i = i3;
                    } else {
                        f27Var.E0();
                        uu2 uu2Var = (uu2) htVar2.get(l17Var2);
                        uu2Var.getClass();
                        uzb uzbVar3 = uu2Var.h;
                        f27Var.E0();
                        uu2 uu2Var2 = (uu2) htVar2.get(l17Var2);
                        uu2Var2.getClass();
                        x9c x9cVar4 = uu2Var2.i;
                        if (z5 && uzbVar2.equals(uzbVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && x9cVar3.equals(x9cVar4)) {
                            x9cVar = x9cVar4;
                            z3 = z4;
                        } else {
                            x9cVar = x9cVar4;
                            z3 = false;
                        }
                        zz0 S = f27Var.S(l17Var2);
                        if (S != null) {
                            i2 = S.d();
                        } else if (!m27Var2.g(l17Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        f27Var.E0();
                        uu2 uu2Var3 = (uu2) htVar2.get(l17Var2);
                        f27Var.E0();
                        uu2 uu2Var4 = (uu2) htVar2.get(l17Var2);
                        f27Var.E0();
                        uu2 uu2Var5 = (uu2) htVar2.get(l17Var2);
                        if (uu2Var5 != null) {
                            tm8Var = uu2Var5.e;
                        } else {
                            tm8Var = null;
                        }
                        m27Var2.t();
                        tm8 a = e2f.a(tm8Var, m27Var2.t.q());
                        ys5Var = M;
                        try {
                            k17 k17Var = l17Var2.e;
                            k17Var.getClass();
                            z = z5;
                            l17Var = l17Var2;
                            boolean z7 = z2;
                            m27Var = m27Var2;
                            htVar = htVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                k17Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    uzbVar = uzbVar3;
                                } else {
                                    uzbVar = uzbVar2;
                                }
                                if (z3) {
                                    x9cVar2 = x9cVar;
                                } else {
                                    x9cVar2 = x9cVar3;
                                }
                                f27Var.E0();
                                uu2 uu2Var6 = (uu2) htVar.get(l17Var);
                                if (uu2Var6 != null) {
                                    uu2Var6.h = uzbVar;
                                    uu2Var6.i = x9cVar2;
                                }
                            } catch (DeadObjectException unused) {
                                g47Var.b.j0(l17Var);
                                i3 = i + 1;
                                z5 = z;
                                htVar2 = htVar;
                                M = ys5Var;
                                m27Var2 = m27Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                vnd.g("MediaSessionImpl", "Exception in " + l17Var, e);
                                i3 = i + 1;
                                z5 = z;
                                htVar2 = htVar;
                                M = ys5Var;
                                m27Var2 = m27Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            m27Var = m27Var2;
                            z = z5;
                            htVar = htVar2;
                            i = i3;
                            l17Var = l17Var2;
                            g47Var.b.j0(l17Var);
                            i3 = i + 1;
                            z5 = z;
                            htVar2 = htVar;
                            M = ys5Var;
                            m27Var2 = m27Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            m27Var = m27Var2;
                            z = z5;
                            htVar = htVar2;
                            i = i3;
                            l17Var = l17Var2;
                            vnd.g("MediaSessionImpl", "Exception in " + l17Var, e);
                            i3 = i + 1;
                            z5 = z;
                            htVar2 = htVar;
                            M = ys5Var;
                            m27Var2 = m27Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    m27Var = m27Var2;
                    z = z5;
                    ys5Var = M;
                } catch (RemoteException e3) {
                    e = e3;
                    m27Var = m27Var2;
                    z = z5;
                    ys5Var = M;
                }
                i3 = i + 1;
                z5 = z;
                htVar2 = htVar;
                M = ys5Var;
                m27Var2 = m27Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        i8d.g(message.what, "Invalid message what=");
    }
}
