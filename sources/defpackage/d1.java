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

    public d1(ey6 ey6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = ey6Var;
    }

    private final void a(Message message) {
        hl2 hl2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                tc3 tc3Var = (tc3) this.b;
                if (obj == tc3Var.x && tc3Var.k()) {
                    tc3Var.x = null;
                    synchronized (tc3Var.o) {
                        gj4 gj4Var = tc3Var.y;
                        gj4Var.getClass();
                        hl2Var = new hl2((byte) 21);
                        ((hs5) gj4Var.b).f();
                        tc3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] o = tc3Var.b.o(tc3Var.v, ((mw6) obj2).a);
                            if (tc3Var.w != null && o != null && o.length != 0) {
                                tc3Var.w = o;
                            }
                            tc3Var.p = (byte) 4;
                            tc3Var.i(new ev2(hl2Var, (byte) 19));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            tc3Var.m(e, true);
                            return;
                        }
                    }
                    tc3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        tc3 tc3Var2 = (tc3) this.b;
        bj2 bj2Var = tc3Var2.c;
        if (obj == tc3Var2.z) {
            if (tc3Var2.p == 2 || tc3Var2.k()) {
                tc3Var2.z = null;
                if (obj2 instanceof Exception) {
                    bj2Var.L((Exception) obj2, false);
                    return;
                }
                try {
                    tc3Var2.b.r(((mw6) obj2).a);
                    bj2Var.c = null;
                    HashSet hashSet = (HashSet) bj2Var.b;
                    ks5 q = ks5.q(hashSet);
                    hashSet.clear();
                    is5 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        tc3 tc3Var3 = (tc3) listIterator.next();
                        if (tc3Var3.n()) {
                            tc3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    bj2Var.L(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        c17 c17Var;
        b17 b17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((b17) this.b).b) {
                c17Var = (c17) ((b17) this.b).d.get();
                b17Var = (b17) this.b;
                d1Var = (d1) b17Var.f;
            }
            if (c17Var != null && b17Var == c17Var.b() && d1Var != null) {
                c17Var.e((q27) message.obj);
                ((b17) this.b).a(c17Var, d1Var);
                c17Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        e17 e17Var;
        b17 b17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((b17) this.b).b) {
                e17Var = (e17) ((b17) this.b).d.get();
                b17Var = (b17) this.b;
                d1Var = (d1) b17Var.f;
            }
            if (e17Var != null && b17Var == e17Var.b() && d1Var != null) {
                e17Var.d((p27) message.obj);
                ((b17) this.b).b(e17Var, d1Var);
                e17Var.d(null);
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
                    ((rpc) this.b).run();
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
