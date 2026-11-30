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

    public d1(nw6 nw6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = nw6Var;
    }

    private final void a(Message message) {
        ak2 ak2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                fb3 fb3Var = (fb3) this.b;
                if (obj == fb3Var.x && fb3Var.k()) {
                    fb3Var.x = null;
                    synchronized (fb3Var.o) {
                        yj3 yj3Var = fb3Var.y;
                        yj3Var.getClass();
                        ak2Var = new ak2((byte) 21);
                        ((pq5) yj3Var.b).f();
                        fb3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] l = fb3Var.b.l(fb3Var.v, ((uu6) obj2).a);
                            if (fb3Var.w != null && l != null && l.length != 0) {
                                fb3Var.w = l;
                            }
                            fb3Var.p = (byte) 4;
                            fb3Var.i(new hu2(ak2Var, (byte) 18));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            fb3Var.m(e, true);
                            return;
                        }
                    }
                    fb3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        fb3 fb3Var2 = (fb3) this.b;
        vz6 vz6Var = fb3Var2.c;
        if (obj == fb3Var2.z) {
            if (fb3Var2.p == 2 || fb3Var2.k()) {
                fb3Var2.z = null;
                if (obj2 instanceof Exception) {
                    vz6Var.E((Exception) obj2, false);
                    return;
                }
                try {
                    fb3Var2.b.o(((uu6) obj2).a);
                    vz6Var.c = null;
                    HashSet hashSet = (HashSet) vz6Var.b;
                    sq5 q = sq5.q(hashSet);
                    hashSet.clear();
                    qq5 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        fb3 fb3Var3 = (fb3) listIterator.next();
                        if (fb3Var3.n()) {
                            fb3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    vz6Var.E(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        jz6 jz6Var;
        iz6 iz6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((iz6) this.b).b) {
                jz6Var = (jz6) ((iz6) this.b).d.get();
                iz6Var = (iz6) this.b;
                d1Var = (d1) iz6Var.f;
            }
            if (jz6Var != null && iz6Var == jz6Var.b() && d1Var != null) {
                jz6Var.e((x07) message.obj);
                ((iz6) this.b).a(jz6Var, d1Var);
                jz6Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        lz6 lz6Var;
        iz6 iz6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((iz6) this.b).b) {
                lz6Var = (lz6) ((iz6) this.b).d.get();
                iz6Var = (iz6) this.b;
                d1Var = (d1) iz6Var.f;
            }
            if (lz6Var != null && iz6Var == lz6Var.b() && d1Var != null) {
                lz6Var.d((w07) message.obj);
                ((iz6) this.b).b(lz6Var, d1Var);
                lz6Var.d(null);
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
                    ((pnc) this.b).run();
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
