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

    public d1(py6 py6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = py6Var;
    }

    private final void a(Message message) {
        gl2 gl2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                sc3 sc3Var = (sc3) this.b;
                if (obj == sc3Var.x && sc3Var.k()) {
                    sc3Var.x = null;
                    synchronized (sc3Var.o) {
                        qj4 qj4Var = sc3Var.y;
                        qj4Var.getClass();
                        gl2Var = new gl2((byte) 21);
                        ((os5) qj4Var.b).f();
                        sc3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] n = sc3Var.b.n(sc3Var.v, ((ww6) obj2).a);
                            if (sc3Var.w != null && n != null && n.length != 0) {
                                sc3Var.w = n;
                            }
                            sc3Var.p = (byte) 4;
                            sc3Var.i(new dv2(gl2Var, (byte) 19));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            sc3Var.m(e, true);
                            return;
                        }
                    }
                    sc3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        sc3 sc3Var2 = (sc3) this.b;
        aj2 aj2Var = sc3Var2.c;
        if (obj == sc3Var2.z) {
            if (sc3Var2.p == 2 || sc3Var2.k()) {
                sc3Var2.z = null;
                if (obj2 instanceof Exception) {
                    aj2Var.L((Exception) obj2, false);
                    return;
                }
                try {
                    sc3Var2.b.p(((ww6) obj2).a);
                    aj2Var.c = null;
                    HashSet hashSet = (HashSet) aj2Var.b;
                    rs5 q = rs5.q(hashSet);
                    hashSet.clear();
                    ps5 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        sc3 sc3Var3 = (sc3) listIterator.next();
                        if (sc3Var3.n()) {
                            sc3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    aj2Var.L(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        m17 m17Var;
        l17 l17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((l17) this.b).b) {
                m17Var = (m17) ((l17) this.b).d.get();
                l17Var = (l17) this.b;
                d1Var = (d1) l17Var.f;
            }
            if (m17Var != null && l17Var == m17Var.b() && d1Var != null) {
                m17Var.e((a37) message.obj);
                ((l17) this.b).a(m17Var, d1Var);
                m17Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        o17 o17Var;
        l17 l17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((l17) this.b).b) {
                o17Var = (o17) ((l17) this.b).d.get();
                l17Var = (l17) this.b;
                d1Var = (d1) l17Var.f;
            }
            if (o17Var != null && l17Var == o17Var.b() && d1Var != null) {
                o17Var.d((z27) message.obj);
                ((l17) this.b).b(o17Var, d1Var);
                o17Var.d(null);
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
                    ((grc) this.b).run();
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
