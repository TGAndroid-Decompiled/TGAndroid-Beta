package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class e27 extends Handler {
    public boolean a;
    public boolean b;
    public final g27 c;

    public e27(g27 g27Var, Looper looper) {
        super(looper);
        this.c = g27Var;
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
        g27 g27Var;
        boolean z;
        rs5 rs5Var;
        ct ctVar;
        int i;
        f17 f17Var;
        boolean z2;
        r9c r9cVar;
        boolean z3;
        int i2;
        mm8 mm8Var;
        nzb nzbVar;
        r9c r9cVar2;
        g27 g27Var2 = this.c;
        a47 a47Var = g27Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            xm8 xm8Var = g27Var2.s;
            g27Var2.t();
            nzb T0 = g27Var2.t.T0();
            g27Var2.t();
            xm8 c = xm8Var.c(T0, g27Var2.t.R0(), g27Var2.s.k);
            g27Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            xm8 b0 = a47Var.b0(c);
            z17 z17Var = a47Var.b;
            xm8 a0 = a47Var.a0(b0);
            r9c r9cVar3 = a0.F;
            nzb nzbVar2 = a0.j;
            rs5 N = z17Var.N();
            ct ctVar2 = (ct) z17Var.c;
            int i3 = 0;
            while (i3 < N.size()) {
                f17 f17Var2 = (f17) N.get(i3);
                try {
                    if (!z17Var.Y(f17Var2)) {
                        g27Var = g27Var2;
                        z = z5;
                        rs5Var = N;
                        ctVar = ctVar2;
                        i = i3;
                    } else {
                        z17Var.F0();
                        qu2 qu2Var = (qu2) ctVar2.get(f17Var2);
                        qu2Var.getClass();
                        nzb nzbVar3 = qu2Var.h;
                        z17Var.F0();
                        qu2 qu2Var2 = (qu2) ctVar2.get(f17Var2);
                        qu2Var2.getClass();
                        r9c r9cVar4 = qu2Var2.i;
                        if (z5 && nzbVar2.equals(nzbVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && r9cVar3.equals(r9cVar4)) {
                            r9cVar = r9cVar4;
                            z3 = z4;
                        } else {
                            r9cVar = r9cVar4;
                            z3 = false;
                        }
                        uz0 S = z17Var.S(f17Var2);
                        if (S != null) {
                            i2 = S.d();
                        } else if (!g27Var2.g(f17Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        z17Var.F0();
                        qu2 qu2Var3 = (qu2) ctVar2.get(f17Var2);
                        z17Var.F0();
                        qu2 qu2Var4 = (qu2) ctVar2.get(f17Var2);
                        z17Var.F0();
                        qu2 qu2Var5 = (qu2) ctVar2.get(f17Var2);
                        if (qu2Var5 != null) {
                            mm8Var = qu2Var5.e;
                        } else {
                            mm8Var = null;
                        }
                        g27Var2.t();
                        mm8 a = a2f.a(mm8Var, g27Var2.t.q());
                        rs5Var = N;
                        try {
                            e17 e17Var = f17Var2.e;
                            e17Var.getClass();
                            z = z5;
                            f17Var = f17Var2;
                            boolean z7 = z2;
                            g27Var = g27Var2;
                            ctVar = ctVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                e17Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    nzbVar = nzbVar3;
                                } else {
                                    nzbVar = nzbVar2;
                                }
                                if (z3) {
                                    r9cVar2 = r9cVar;
                                } else {
                                    r9cVar2 = r9cVar3;
                                }
                                z17Var.F0();
                                qu2 qu2Var6 = (qu2) ctVar.get(f17Var);
                                if (qu2Var6 != null) {
                                    qu2Var6.h = nzbVar;
                                    qu2Var6.i = r9cVar2;
                                }
                            } catch (DeadObjectException unused) {
                                a47Var.b.k0(f17Var);
                                i3 = i + 1;
                                z5 = z;
                                ctVar2 = ctVar;
                                N = rs5Var;
                                g27Var2 = g27Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                qnd.g("MediaSessionImpl", "Exception in " + f17Var, e);
                                i3 = i + 1;
                                z5 = z;
                                ctVar2 = ctVar;
                                N = rs5Var;
                                g27Var2 = g27Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            g27Var = g27Var2;
                            z = z5;
                            ctVar = ctVar2;
                            i = i3;
                            f17Var = f17Var2;
                            a47Var.b.k0(f17Var);
                            i3 = i + 1;
                            z5 = z;
                            ctVar2 = ctVar;
                            N = rs5Var;
                            g27Var2 = g27Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            g27Var = g27Var2;
                            z = z5;
                            ctVar = ctVar2;
                            i = i3;
                            f17Var = f17Var2;
                            qnd.g("MediaSessionImpl", "Exception in " + f17Var, e);
                            i3 = i + 1;
                            z5 = z;
                            ctVar2 = ctVar;
                            N = rs5Var;
                            g27Var2 = g27Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    g27Var = g27Var2;
                    z = z5;
                    rs5Var = N;
                } catch (RemoteException e3) {
                    e = e3;
                    g27Var = g27Var2;
                    z = z5;
                    rs5Var = N;
                }
                i3 = i + 1;
                z5 = z;
                ctVar2 = ctVar;
                N = rs5Var;
                g27Var2 = g27Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        b8d.g(message.what, "Invalid message what=");
    }
}
