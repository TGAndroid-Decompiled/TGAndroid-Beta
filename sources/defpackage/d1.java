package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import java.util.HashSet;
import org.webrtc.Logging;
public final class d1 extends Handler {
    public final byte a;
    public final Object b;

    public d1(ew6 ew6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = ew6Var;
    }

    private final void a(Message message) {
        yk2 yk2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                bc3 bc3Var = (bc3) this.b;
                if (obj == bc3Var.x && bc3Var.k()) {
                    bc3Var.x = null;
                    synchronized (bc3Var.o) {
                        tk3 tk3Var = bc3Var.y;
                        tk3Var.getClass();
                        yk2Var = new yk2((byte) 21);
                        ((hq5) tk3Var.b).f();
                        bc3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] l = bc3Var.b.l(bc3Var.v, ((mu6) obj2).a);
                            if (bc3Var.w != null && l != null && l.length != 0) {
                                bc3Var.w = l;
                            }
                            bc3Var.p = (byte) 4;
                            bc3Var.i(new uh2(yk2Var, (byte) 21));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            bc3Var.m(e, true);
                            return;
                        }
                    }
                    bc3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        bc3 bc3Var2 = (bc3) this.b;
        si2 si2Var = bc3Var2.c;
        if (obj == bc3Var2.z) {
            if (bc3Var2.p == 2 || bc3Var2.k()) {
                bc3Var2.z = null;
                if (obj2 instanceof Exception) {
                    si2Var.N((Exception) obj2, false);
                    return;
                }
                try {
                    bc3Var2.b.o(((mu6) obj2).a);
                    si2Var.c = null;
                    HashSet hashSet = (HashSet) si2Var.b;
                    kq5 q = kq5.q(hashSet);
                    hashSet.clear();
                    iq5 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        bc3 bc3Var3 = (bc3) listIterator.next();
                        if (bc3Var3.n()) {
                            bc3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    si2Var.N(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        bz6 bz6Var;
        az6 az6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((az6) this.b).b) {
                bz6Var = (bz6) ((az6) this.b).d.get();
                az6Var = (az6) this.b;
                d1Var = (d1) az6Var.f;
            }
            if (bz6Var != null && az6Var == bz6Var.b() && d1Var != null) {
                bz6Var.e((p07) message.obj);
                ((az6) this.b).a(bz6Var, d1Var);
                bz6Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        dz6 dz6Var;
        az6 az6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((az6) this.b).b) {
                dz6Var = (dz6) ((az6) this.b).d.get();
                az6Var = (az6) this.b;
                d1Var = (d1) az6Var.f;
            }
            if (dz6Var != null && az6Var == dz6Var.b() && d1Var != null) {
                dz6Var.d((o07) message.obj);
                ((az6) this.b).b(dz6Var, d1Var);
                dz6Var.d(null);
            }
        }
    }

    @Override
    public final void dispatchMessage(Message message) {
        switch (this.a) {
            case 14:
                try {
                    super.dispatchMessage(message);
                    return;
                } catch (Exception e) {
                    Logging.e("VoIPEglRenderer", "Exception on VoIPEglRenderer thread", e);
                    ((rmc) this.b).run();
                    throw e;
                }
            default:
                super.dispatchMessage(message);
                return;
        }
    }

    @Override
    public final void handleMessage(android.os.Message r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d1.handleMessage(android.os.Message):void");
    }

    public d1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public d1(Object obj, Looper looper, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }

    public d1(Looper looper, Object obj, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }
}
