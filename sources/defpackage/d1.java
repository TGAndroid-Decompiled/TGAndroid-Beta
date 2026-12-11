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

    public d1(nz6 nz6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = nz6Var;
    }

    private final void a(Message message) {
        pl2 pl2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                ad3 ad3Var = (ad3) this.b;
                if (obj == ad3Var.x && ad3Var.k()) {
                    ad3Var.x = null;
                    synchronized (ad3Var.o) {
                        fj4 fj4Var = ad3Var.y;
                        fj4Var.getClass();
                        pl2Var = new pl2((byte) 21);
                        ((yt5) fj4Var.b).f();
                        ad3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] n = ad3Var.b.n(ad3Var.v, ((vx6) obj2).a);
                            if (ad3Var.w != null && n != null && n.length != 0) {
                                ad3Var.w = n;
                            }
                            ad3Var.p = (byte) 4;
                            ad3Var.i(new lv2(pl2Var, (byte) 19));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            ad3Var.m(e, true);
                            return;
                        }
                    }
                    ad3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        ad3 ad3Var2 = (ad3) this.b;
        jj2 jj2Var = ad3Var2.c;
        if (obj == ad3Var2.z) {
            if (ad3Var2.p == 2 || ad3Var2.k()) {
                ad3Var2.z = null;
                if (obj2 instanceof Exception) {
                    jj2Var.K((Exception) obj2, false);
                    return;
                }
                try {
                    ad3Var2.b.p(((vx6) obj2).a);
                    jj2Var.c = null;
                    HashSet hashSet = (HashSet) jj2Var.b;
                    bu5 q = bu5.q(hashSet);
                    hashSet.clear();
                    zt5 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        ad3 ad3Var3 = (ad3) listIterator.next();
                        if (ad3Var3.n()) {
                            ad3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    jj2Var.K(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        k27 k27Var;
        j27 j27Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((j27) this.b).b) {
                k27Var = (k27) ((j27) this.b).d.get();
                j27Var = (j27) this.b;
                d1Var = (d1) j27Var.f;
            }
            if (k27Var != null && j27Var == k27Var.b() && d1Var != null) {
                k27Var.e((y37) message.obj);
                ((j27) this.b).a(k27Var, d1Var);
                k27Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        m27 m27Var;
        j27 j27Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((j27) this.b).b) {
                m27Var = (m27) ((j27) this.b).d.get();
                j27Var = (j27) this.b;
                d1Var = (d1) j27Var.f;
            }
            if (m27Var != null && j27Var == m27Var.b() && d1Var != null) {
                m27Var.d((x37) message.obj);
                ((j27) this.b).b(m27Var, d1Var);
                m27Var.d(null);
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
                    ((xrc) this.b).run();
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
