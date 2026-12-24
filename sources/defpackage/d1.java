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

    public d1(q17 q17Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = q17Var;
    }

    private final void a(Message message) {
        bm2 bm2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                jd3 jd3Var = (jd3) this.b;
                if (obj == jd3Var.x && jd3Var.k()) {
                    jd3Var.x = null;
                    synchronized (jd3Var.o) {
                        gm3 gm3Var = jd3Var.y;
                        gm3Var.getClass();
                        bm2Var = new bm2((byte) 21);
                        ((iv5) gm3Var.b).f();
                        jd3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] o = jd3Var.b.o(jd3Var.v, ((yz6) obj2).a);
                            if (jd3Var.w != null && o != null && o.length != 0) {
                                jd3Var.w = o;
                            }
                            jd3Var.p = (byte) 4;
                            jd3Var.i(new uv2(bm2Var, (byte) 19));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            jd3Var.m(e, true);
                            return;
                        }
                    }
                    jd3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        jd3 jd3Var2 = (jd3) this.b;
        a57 a57Var = jd3Var2.c;
        if (obj == jd3Var2.z) {
            if (jd3Var2.p == 2 || jd3Var2.k()) {
                jd3Var2.z = null;
                if (obj2 instanceof Exception) {
                    a57Var.L((Exception) obj2, false);
                    return;
                }
                try {
                    jd3Var2.b.t(((yz6) obj2).a);
                    a57Var.c = null;
                    HashSet hashSet = (HashSet) a57Var.b;
                    lv5 q = lv5.q(hashSet);
                    hashSet.clear();
                    jv5 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        jd3 jd3Var3 = (jd3) listIterator.next();
                        if (jd3Var3.n()) {
                            jd3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    a57Var.L(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        o47 o47Var;
        n47 n47Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((n47) this.b).b) {
                o47Var = (o47) ((n47) this.b).d.get();
                n47Var = (n47) this.b;
                d1Var = (d1) n47Var.f;
            }
            if (o47Var != null && n47Var == o47Var.b() && d1Var != null) {
                o47Var.e((b67) message.obj);
                ((n47) this.b).a(o47Var, d1Var);
                o47Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        q47 q47Var;
        n47 n47Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((n47) this.b).b) {
                q47Var = (q47) ((n47) this.b).d.get();
                n47Var = (n47) this.b;
                d1Var = (d1) n47Var.f;
            }
            if (q47Var != null && n47Var == q47Var.b() && d1Var != null) {
                q47Var.d((a67) message.obj);
                ((n47) this.b).b(q47Var, d1Var);
                q47Var.d(null);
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
                    ((ixc) this.b).run();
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
