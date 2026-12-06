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

    public d1(uy6 uy6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = uy6Var;
    }

    private final void a(Message message) {
        ll2 ll2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                xc3 xc3Var = (xc3) this.b;
                if (obj == xc3Var.x && xc3Var.k()) {
                    xc3Var.x = null;
                    synchronized (xc3Var.o) {
                        xu4 xu4Var = xc3Var.y;
                        xu4Var.getClass();
                        ll2Var = new ll2((byte) 21);
                        ((vs5) xu4Var.b).f();
                        xc3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] o = xc3Var.b.o(xc3Var.v, ((cx6) obj2).a);
                            if (xc3Var.w != null && o != null && o.length != 0) {
                                xc3Var.w = o;
                            }
                            xc3Var.p = (byte) 4;
                            xc3Var.i(new yv2(ll2Var, (byte) 18));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            xc3Var.m(e, true);
                            return;
                        }
                    }
                    xc3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        xc3 xc3Var2 = (xc3) this.b;
        fj2 fj2Var = xc3Var2.c;
        if (obj == xc3Var2.z) {
            if (xc3Var2.p == 2 || xc3Var2.k()) {
                xc3Var2.z = null;
                if (obj2 instanceof Exception) {
                    fj2Var.I((Exception) obj2, false);
                    return;
                }
                try {
                    xc3Var2.b.q(((cx6) obj2).a);
                    fj2Var.c = null;
                    HashSet hashSet = (HashSet) fj2Var.b;
                    ys5 q = ys5.q(hashSet);
                    hashSet.clear();
                    ws5 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        xc3 xc3Var3 = (xc3) listIterator.next();
                        if (xc3Var3.n()) {
                            xc3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    fj2Var.I(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        s17 s17Var;
        r17 r17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((r17) this.b).b) {
                s17Var = (s17) ((r17) this.b).d.get();
                r17Var = (r17) this.b;
                d1Var = (d1) r17Var.f;
            }
            if (s17Var != null && r17Var == s17Var.b() && d1Var != null) {
                s17Var.e((g37) message.obj);
                ((r17) this.b).a(s17Var, d1Var);
                s17Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        u17 u17Var;
        r17 r17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((r17) this.b).b) {
                u17Var = (u17) ((r17) this.b).d.get();
                r17Var = (r17) this.b;
                d1Var = (d1) r17Var.f;
            }
            if (u17Var != null && r17Var == u17Var.b() && d1Var != null) {
                u17Var.d((f37) message.obj);
                ((r17) this.b).b(u17Var, d1Var);
                u17Var.d(null);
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
                    ((orc) this.b).run();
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
