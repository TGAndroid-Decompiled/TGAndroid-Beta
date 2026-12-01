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

    public d1(lx6 lx6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = lx6Var;
    }

    private final void a(Message message) {
        tk2 tk2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                zb3 zb3Var = (zb3) this.b;
                if (obj == zb3Var.x && zb3Var.k()) {
                    zb3Var.x = null;
                    synchronized (zb3Var.o) {
                        mi4 mi4Var = zb3Var.y;
                        mi4Var.getClass();
                        tk2Var = new tk2((byte) 21);
                        ((mr5) mi4Var.b).f();
                        zb3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] n = zb3Var.b.n(zb3Var.v, ((sv6) obj2).a);
                            if (zb3Var.w != null && n != null && n.length != 0) {
                                zb3Var.w = n;
                            }
                            zb3Var.p = (byte) 4;
                            zb3Var.i(new ku2(tk2Var, (byte) 19));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            zb3Var.m(e, true);
                            return;
                        }
                    }
                    zb3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        zb3 zb3Var2 = (zb3) this.b;
        ni2 ni2Var = zb3Var2.c;
        if (obj == zb3Var2.z) {
            if (zb3Var2.p == 2 || zb3Var2.k()) {
                zb3Var2.z = null;
                if (obj2 instanceof Exception) {
                    ni2Var.J((Exception) obj2, false);
                    return;
                }
                try {
                    zb3Var2.b.r(((sv6) obj2).a);
                    ni2Var.c = null;
                    HashSet hashSet = (HashSet) ni2Var.b;
                    pr5 q = pr5.q(hashSet);
                    hashSet.clear();
                    nr5 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        zb3 zb3Var3 = (zb3) listIterator.next();
                        if (zb3Var3.n()) {
                            zb3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    ni2Var.J(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        i07 i07Var;
        h07 h07Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((h07) this.b).b) {
                i07Var = (i07) ((h07) this.b).d.get();
                h07Var = (h07) this.b;
                d1Var = (d1) h07Var.f;
            }
            if (i07Var != null && h07Var == i07Var.b() && d1Var != null) {
                i07Var.e((w17) message.obj);
                ((h07) this.b).a(i07Var, d1Var);
                i07Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        k07 k07Var;
        h07 h07Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((h07) this.b).b) {
                k07Var = (k07) ((h07) this.b).d.get();
                h07Var = (h07) this.b;
                d1Var = (d1) h07Var.f;
            }
            if (k07Var != null && h07Var == k07Var.b() && d1Var != null) {
                k07Var.d((v17) message.obj);
                ((h07) this.b).b(k07Var, d1Var);
                k07Var.d(null);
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
                    ((toc) this.b).run();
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
