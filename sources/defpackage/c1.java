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

    public c1(n07 n07Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = n07Var;
    }

    private final void a(Message message) {
        Object obj;
        Pair pair = (Pair) message.obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                cd3 cd3Var = (cd3) this.b;
                if (obj2 == cd3Var.x && cd3Var.k()) {
                    cd3Var.x = null;
                    synchronized (cd3Var.o) {
                        ae3 ae3Var = cd3Var.y;
                        ae3Var.getClass();
                        obj = new Object();
                        ((bv5) ae3Var.b).g();
                        cd3Var.y = null;
                    }
                    if (!(obj3 instanceof Exception) && !(obj3 instanceof NoSuchMethodError)) {
                        try {
                            byte[] a0 = cd3Var.b.a0(cd3Var.v, ((wy6) obj3).a);
                            if (cd3Var.w != null && a0 != null && a0.length != 0) {
                                cd3Var.w = a0;
                            }
                            cd3Var.p = (byte) 4;
                            cd3Var.i(new zn2(obj, (byte) 20));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            cd3Var.m(e, true);
                            return;
                        }
                    }
                    cd3Var.m((Throwable) obj3, false);
                    return;
                }
                return;
            }
            return;
        }
        cd3 cd3Var2 = (cd3) this.b;
        fj2 fj2Var = cd3Var2.c;
        if (obj2 == cd3Var2.z) {
            if (cd3Var2.p == 2 || cd3Var2.k()) {
                cd3Var2.z = null;
                if (obj3 instanceof Exception) {
                    fj2Var.c0((Exception) obj3, false);
                    return;
                }
                try {
                    cd3Var2.b.q0(((wy6) obj3).a);
                    fj2Var.c = null;
                    HashSet hashSet = (HashSet) fj2Var.b;
                    dv5 q = dv5.q(hashSet);
                    hashSet.clear();
                    xr4 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        cd3 cd3Var3 = (cd3) listIterator.next();
                        if (cd3Var3.n()) {
                            cd3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    fj2Var.c0(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        j37 j37Var;
        i37 i37Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((i37) this.b).b) {
                j37Var = (j37) ((i37) this.b).d.get();
                i37Var = (i37) this.b;
                c1Var = (c1) i37Var.f;
            }
            if (j37Var != null && i37Var == j37Var.b() && c1Var != null) {
                j37Var.e((x47) message.obj);
                ((i37) this.b).a(j37Var, c1Var);
                j37Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        l37 l37Var;
        i37 i37Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((i37) this.b).b) {
                l37Var = (l37) ((i37) this.b).d.get();
                i37Var = (i37) this.b;
                c1Var = (c1) i37Var.f;
            }
            if (l37Var != null && i37Var == l37Var.b() && c1Var != null) {
                l37Var.d((w47) message.obj);
                ((i37) this.b).b(l37Var, c1Var);
                l37Var.d(null);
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
                    ((ogf) this.b).run();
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
