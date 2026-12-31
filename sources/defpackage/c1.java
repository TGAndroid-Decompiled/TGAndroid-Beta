package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import java.util.HashSet;
import org.webrtc.Logging;
public final class c1 extends Handler {
    public final byte a;
    public final Object b;

    public c1(xx6 xx6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = xx6Var;
    }

    private final void a(Message message) {
        ojh ojhVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                ob3 ob3Var = (ob3) this.b;
                if (obj == ob3Var.x && ob3Var.k()) {
                    ob3Var.x = null;
                    synchronized (ob3Var.o) {
                        lh3 lh3Var = ob3Var.y;
                        lh3Var.getClass();
                        ojhVar = new ojh((byte) 22);
                        ((tr5) lh3Var.b).g();
                        ob3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] Z = ob3Var.b.Z(ob3Var.v, ((gw6) obj2).a);
                            if (ob3Var.w != null && Z != null && Z.length != 0) {
                                ob3Var.w = Z;
                            }
                            ob3Var.p = (byte) 4;
                            ob3Var.i(new mm2(ojhVar, (byte) 20));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            ob3Var.m(e, true);
                            return;
                        }
                    }
                    ob3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        ob3 ob3Var2 = (ob3) this.b;
        e17 e17Var = ob3Var2.c;
        if (obj == ob3Var2.z) {
            if (ob3Var2.p == 2 || ob3Var2.k()) {
                ob3Var2.z = null;
                if (obj2 instanceof Exception) {
                    e17Var.u((Exception) obj2, false);
                    return;
                }
                try {
                    ob3Var2.b.n0(((gw6) obj2).a);
                    e17Var.c = null;
                    HashSet hashSet = (HashSet) e17Var.b;
                    vr5 q = vr5.q(hashSet);
                    hashSet.clear();
                    mp4 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        ob3 ob3Var3 = (ob3) listIterator.next();
                        if (ob3Var3.n()) {
                            ob3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    e17Var.u(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        s07 s07Var;
        r07 r07Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((r07) this.b).b) {
                s07Var = (s07) ((r07) this.b).d.get();
                r07Var = (r07) this.b;
                c1Var = (c1) r07Var.f;
            }
            if (s07Var != null && r07Var == s07Var.b() && c1Var != null) {
                s07Var.e((i27) message.obj);
                ((r07) this.b).a(s07Var, c1Var);
                s07Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        u07 u07Var;
        r07 r07Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((r07) this.b).b) {
                u07Var = (u07) ((r07) this.b).d.get();
                r07Var = (r07) this.b;
                c1Var = (c1) r07Var.f;
            }
            if (u07Var != null && r07Var == u07Var.b() && c1Var != null) {
                u07Var.d((h27) message.obj);
                ((r07) this.b).b(u07Var, c1Var);
                u07Var.d(null);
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
                    ((qsf) this.b).run();
                    throw e;
                }
            default:
                super.dispatchMessage(message);
                return;
        }
    }

    @Override
    public final void handleMessage(android.os.Message r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1.handleMessage(android.os.Message):void");
    }

    public c1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public c1(Object obj, Looper looper, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }

    public c1(Looper looper, Object obj, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }
}
