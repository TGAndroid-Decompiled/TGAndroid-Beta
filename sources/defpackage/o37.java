package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class o37 extends Handler {
    public boolean a;
    public boolean b;
    public final q37 c;

    public o37(q37 q37Var, Looper looper) {
        super(looper);
        this.c = q37Var;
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
        q37 q37Var;
        boolean z;
        cu5 cu5Var;
        ot otVar;
        int i;
        p27 p27Var;
        boolean z2;
        rac racVar;
        boolean z3;
        int i2;
        ao8 ao8Var;
        o0c o0cVar;
        rac racVar2;
        q37 q37Var2 = this.c;
        k57 k57Var = q37Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            lo8 lo8Var = q37Var2.s;
            q37Var2.t();
            o0c T0 = q37Var2.t.T0();
            q37Var2.t();
            lo8 c = lo8Var.c(T0, q37Var2.t.R0(), q37Var2.s.k);
            q37Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            lo8 b0 = k57Var.b0(c);
            j37 j37Var = k57Var.b;
            lo8 a0 = k57Var.a0(b0);
            rac racVar3 = a0.F;
            o0c o0cVar2 = a0.j;
            cu5 P = j37Var.P();
            ot otVar2 = (ot) j37Var.c;
            int i3 = 0;
            while (i3 < P.size()) {
                p27 p27Var2 = (p27) P.get(i3);
                try {
                    if (!j37Var.b0(p27Var2)) {
                        q37Var = q37Var2;
                        z = z5;
                        cu5Var = P;
                        otVar = otVar2;
                        i = i3;
                    } else {
                        j37Var.F0();
                        zu2 zu2Var = (zu2) otVar2.get(p27Var2);
                        zu2Var.getClass();
                        o0c o0cVar3 = zu2Var.h;
                        j37Var.F0();
                        zu2 zu2Var2 = (zu2) otVar2.get(p27Var2);
                        zu2Var2.getClass();
                        rac racVar4 = zu2Var2.i;
                        if (z5 && o0cVar2.equals(o0cVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && racVar3.equals(racVar4)) {
                            racVar = racVar4;
                            z3 = z4;
                        } else {
                            racVar = racVar4;
                            z3 = false;
                        }
                        e01 U = j37Var.U(p27Var2);
                        if (U != null) {
                            i2 = U.d();
                        } else if (!q37Var2.g(p27Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        j37Var.F0();
                        zu2 zu2Var3 = (zu2) otVar2.get(p27Var2);
                        j37Var.F0();
                        zu2 zu2Var4 = (zu2) otVar2.get(p27Var2);
                        j37Var.F0();
                        zu2 zu2Var5 = (zu2) otVar2.get(p27Var2);
                        if (zu2Var5 != null) {
                            ao8Var = zu2Var5.e;
                        } else {
                            ao8Var = null;
                        }
                        q37Var2.t();
                        ao8 a = z2f.a(ao8Var, q37Var2.t.q());
                        cu5Var = P;
                        try {
                            o27 o27Var = p27Var2.e;
                            o27Var.getClass();
                            z = z5;
                            p27Var = p27Var2;
                            boolean z7 = z2;
                            q37Var = q37Var2;
                            otVar = otVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                o27Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    o0cVar = o0cVar3;
                                } else {
                                    o0cVar = o0cVar2;
                                }
                                if (z3) {
                                    racVar2 = racVar;
                                } else {
                                    racVar2 = racVar3;
                                }
                                j37Var.F0();
                                zu2 zu2Var6 = (zu2) otVar.get(p27Var);
                                if (zu2Var6 != null) {
                                    zu2Var6.h = o0cVar;
                                    zu2Var6.i = racVar2;
                                }
                            } catch (DeadObjectException unused) {
                                k57Var.b.l0(p27Var);
                                i3 = i + 1;
                                z5 = z;
                                otVar2 = otVar;
                                P = cu5Var;
                                q37Var2 = q37Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                ood.g("MediaSessionImpl", "Exception in " + p27Var, e);
                                i3 = i + 1;
                                z5 = z;
                                otVar2 = otVar;
                                P = cu5Var;
                                q37Var2 = q37Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            q37Var = q37Var2;
                            z = z5;
                            otVar = otVar2;
                            i = i3;
                            p27Var = p27Var2;
                            k57Var.b.l0(p27Var);
                            i3 = i + 1;
                            z5 = z;
                            otVar2 = otVar;
                            P = cu5Var;
                            q37Var2 = q37Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            q37Var = q37Var2;
                            z = z5;
                            otVar = otVar2;
                            i = i3;
                            p27Var = p27Var2;
                            ood.g("MediaSessionImpl", "Exception in " + p27Var, e);
                            i3 = i + 1;
                            z5 = z;
                            otVar2 = otVar;
                            P = cu5Var;
                            q37Var2 = q37Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    q37Var = q37Var2;
                    z = z5;
                    cu5Var = P;
                } catch (RemoteException e3) {
                    e = e3;
                    q37Var = q37Var2;
                    z = z5;
                    cu5Var = P;
                }
                i3 = i + 1;
                z5 = z;
                otVar2 = otVar;
                P = cu5Var;
                q37Var2 = q37Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        c9d.g(message.what, "Invalid message what=");
    }
}
