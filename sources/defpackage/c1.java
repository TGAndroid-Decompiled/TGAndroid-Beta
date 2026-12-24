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

    public c1(r77 r77Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = r77Var;
    }

    private final void a(Message message) {
        o7g o7gVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                hg3 hg3Var = (hg3) this.b;
                if (obj == hg3Var.x && hg3Var.k()) {
                    hg3Var.x = null;
                    synchronized (hg3Var.o) {
                        up4 up4Var = hg3Var.y;
                        up4Var.getClass();
                        o7gVar = new o7g((byte) 21);
                        ((z06) up4Var.b).g();
                        hg3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] r = hg3Var.b.r(hg3Var.v, ((b67) obj2).a);
                            if (hg3Var.w != null && r != null && r.length != 0) {
                                hg3Var.w = r;
                            }
                            hg3Var.p = (byte) 4;
                            hg3Var.i(new wq2(o7gVar, (byte) 20));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            hg3Var.m(e, true);
                            return;
                        }
                    }
                    hg3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        hg3 hg3Var2 = (hg3) this.b;
        ab7 ab7Var = hg3Var2.c;
        if (obj == hg3Var2.z) {
            if (hg3Var2.p == 2 || hg3Var2.k()) {
                hg3Var2.z = null;
                if (obj2 instanceof Exception) {
                    ab7Var.I((Exception) obj2, false);
                    return;
                }
                try {
                    hg3Var2.b.t(((b67) obj2).a);
                    ab7Var.c = null;
                    HashSet hashSet = (HashSet) ab7Var.b;
                    b16 q = b16.q(hashSet);
                    hashSet.clear();
                    bw4 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        hg3 hg3Var3 = (hg3) listIterator.next();
                        if (hg3Var3.n()) {
                            hg3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    ab7Var.I(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        oa7 oa7Var;
        na7 na7Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((na7) this.b).b) {
                oa7Var = (oa7) ((na7) this.b).d.get();
                na7Var = (na7) this.b;
                c1Var = (c1) na7Var.f;
            }
            if (oa7Var != null && na7Var == oa7Var.b() && c1Var != null) {
                oa7Var.e((cc7) message.obj);
                ((na7) this.b).a(oa7Var, c1Var);
                oa7Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        qa7 qa7Var;
        na7 na7Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((na7) this.b).b) {
                qa7Var = (qa7) ((na7) this.b).d.get();
                na7Var = (na7) this.b;
                c1Var = (c1) na7Var.f;
            }
            if (qa7Var != null && na7Var == qa7Var.b() && c1Var != null) {
                qa7Var.d((bc7) message.obj);
                ((na7) this.b).b(qa7Var, c1Var);
                qa7Var.d(null);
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
                    ((t6d) this.b).run();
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
