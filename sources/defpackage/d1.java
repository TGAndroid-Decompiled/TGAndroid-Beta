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

    public d1(l07 l07Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = l07Var;
    }

    private final void a(Message message) {
        bm2 bm2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                od3 od3Var = (od3) this.b;
                if (obj == od3Var.x && od3Var.k()) {
                    od3Var.x = null;
                    synchronized (od3Var.o) {
                        xl4 xl4Var = od3Var.y;
                        xl4Var.getClass();
                        bm2Var = new bm2((byte) 21);
                        ((vu5) xl4Var.b).f();
                        od3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] r = od3Var.b.r(od3Var.v, ((ty6) obj2).a);
                            if (od3Var.w != null && r != null && r.length != 0) {
                                od3Var.w = r;
                            }
                            od3Var.p = (byte) 4;
                            od3Var.i(new ow2(bm2Var, (byte) 18));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            od3Var.m(e, true);
                            return;
                        }
                    }
                    od3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        od3 od3Var2 = (od3) this.b;
        vj2 vj2Var = od3Var2.c;
        if (obj == od3Var2.z) {
            if (od3Var2.p == 2 || od3Var2.k()) {
                od3Var2.z = null;
                if (obj2 instanceof Exception) {
                    vj2Var.J((Exception) obj2, false);
                    return;
                }
                try {
                    od3Var2.b.s(((ty6) obj2).a);
                    vj2Var.c = null;
                    HashSet hashSet = (HashSet) vj2Var.b;
                    yu5 q = yu5.q(hashSet);
                    hashSet.clear();
                    wu5 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        od3 od3Var3 = (od3) listIterator.next();
                        if (od3Var3.n()) {
                            od3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    vj2Var.J(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        i37 i37Var;
        h37 h37Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((h37) this.b).b) {
                i37Var = (i37) ((h37) this.b).d.get();
                h37Var = (h37) this.b;
                d1Var = (d1) h37Var.f;
            }
            if (i37Var != null && h37Var == i37Var.b() && d1Var != null) {
                i37Var.e((w47) message.obj);
                ((h37) this.b).a(i37Var, d1Var);
                i37Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        k37 k37Var;
        h37 h37Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((h37) this.b).b) {
                k37Var = (k37) ((h37) this.b).d.get();
                h37Var = (h37) this.b;
                d1Var = (d1) h37Var.f;
            }
            if (k37Var != null && h37Var == k37Var.b() && d1Var != null) {
                k37Var.d((v47) message.obj);
                ((h37) this.b).b(k37Var, d1Var);
                k37Var.d(null);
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
                    ((ytc) this.b).run();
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
