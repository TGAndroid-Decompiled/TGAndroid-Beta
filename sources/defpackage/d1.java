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

    public d1(kv6 kv6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = kv6Var;
    }

    private final void a(Message message) {
        zj2 zj2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                cb3 cb3Var = (cb3) this.b;
                if (obj == cb3Var.x && cb3Var.k()) {
                    cb3Var.x = null;
                    synchronized (cb3Var.o) {
                        ui4 ui4Var = cb3Var.y;
                        ui4Var.getClass();
                        zj2Var = new zj2((byte) 21);
                        ((lp5) ui4Var.b).f();
                        cb3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] l = cb3Var.b.l(cb3Var.v, ((st6) obj2).a);
                            if (cb3Var.w != null && l != null && l.length != 0) {
                                cb3Var.w = l;
                            }
                            cb3Var.p = (byte) 4;
                            cb3Var.i(new qt2(zj2Var, (byte) 19));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            cb3Var.m(e, true);
                            return;
                        }
                    }
                    cb3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        cb3 cb3Var2 = (cb3) this.b;
        uy6 uy6Var = cb3Var2.c;
        if (obj == cb3Var2.z) {
            if (cb3Var2.p == 2 || cb3Var2.k()) {
                cb3Var2.z = null;
                if (obj2 instanceof Exception) {
                    uy6Var.E((Exception) obj2, false);
                    return;
                }
                try {
                    cb3Var2.b.r(((st6) obj2).a);
                    uy6Var.c = null;
                    HashSet hashSet = (HashSet) uy6Var.b;
                    op5 q = op5.q(hashSet);
                    hashSet.clear();
                    mp5 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        cb3 cb3Var3 = (cb3) listIterator.next();
                        if (cb3Var3.n()) {
                            cb3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    uy6Var.E(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        iy6 iy6Var;
        hy6 hy6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((hy6) this.b).b) {
                iy6Var = (iy6) ((hy6) this.b).d.get();
                hy6Var = (hy6) this.b;
                d1Var = (d1) hy6Var.f;
            }
            if (iy6Var != null && hy6Var == iy6Var.b() && d1Var != null) {
                iy6Var.e((wz6) message.obj);
                ((hy6) this.b).a(iy6Var, d1Var);
                iy6Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        ky6 ky6Var;
        hy6 hy6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((hy6) this.b).b) {
                ky6Var = (ky6) ((hy6) this.b).d.get();
                hy6Var = (hy6) this.b;
                d1Var = (d1) hy6Var.f;
            }
            if (ky6Var != null && hy6Var == ky6Var.b() && d1Var != null) {
                ky6Var.d((vz6) message.obj);
                ((hy6) this.b).b(ky6Var, d1Var);
                ky6Var.d(null);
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
                    ((hmc) this.b).run();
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
