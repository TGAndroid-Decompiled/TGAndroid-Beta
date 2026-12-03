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

    public d1(cy6 cy6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = cy6Var;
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
                        fj4 fj4Var = sc3Var.y;
                        fj4Var.getClass();
                        gl2Var = new gl2((byte) 21);
                        ((fs5) fj4Var.b).f();
                        sc3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] o = sc3Var.b.o(sc3Var.v, ((kw6) obj2).a);
                            if (sc3Var.w != null && o != null && o.length != 0) {
                                sc3Var.w = o;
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
                    sc3Var2.b.r(((kw6) obj2).a);
                    aj2Var.c = null;
                    HashSet hashSet = (HashSet) aj2Var.b;
                    is5 q = is5.q(hashSet);
                    hashSet.clear();
                    gs5 listIterator = q.listIterator(0);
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
        a17 a17Var;
        z07 z07Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((z07) this.b).b) {
                a17Var = (a17) ((z07) this.b).d.get();
                z07Var = (z07) this.b;
                d1Var = (d1) z07Var.f;
            }
            if (a17Var != null && z07Var == a17Var.b() && d1Var != null) {
                a17Var.e((o27) message.obj);
                ((z07) this.b).a(a17Var, d1Var);
                a17Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        c17 c17Var;
        z07 z07Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((z07) this.b).b) {
                c17Var = (c17) ((z07) this.b).d.get();
                z07Var = (z07) this.b;
                d1Var = (d1) z07Var.f;
            }
            if (c17Var != null && z07Var == c17Var.b() && d1Var != null) {
                c17Var.d((n27) message.obj);
                ((z07) this.b).b(c17Var, d1Var);
                c17Var.d(null);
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
                    ((qpc) this.b).run();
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
