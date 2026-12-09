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

    public d1(zz6 zz6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = zz6Var;
    }

    private final void a(Message message) {
        pl2 pl2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                cd3 cd3Var = (cd3) this.b;
                if (obj == cd3Var.x && cd3Var.k()) {
                    cd3Var.x = null;
                    synchronized (cd3Var.o) {
                        so4 so4Var = cd3Var.y;
                        so4Var.getClass();
                        pl2Var = new pl2((byte) 21);
                        ((zt5) so4Var.b).f();
                        cd3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] o = cd3Var.b.o(cd3Var.v, ((hy6) obj2).a);
                            if (cd3Var.w != null && o != null && o.length != 0) {
                                cd3Var.w = o;
                            }
                            cd3Var.p = (byte) 4;
                            cd3Var.i(new nv2(pl2Var, (byte) 19));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            cd3Var.m(e, true);
                            return;
                        }
                    }
                    cd3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        cd3 cd3Var2 = (cd3) this.b;
        jj2 jj2Var = cd3Var2.c;
        if (obj == cd3Var2.z) {
            if (cd3Var2.p == 2 || cd3Var2.k()) {
                cd3Var2.z = null;
                if (obj2 instanceof Exception) {
                    jj2Var.E((Exception) obj2, false);
                    return;
                }
                try {
                    cd3Var2.b.q(((hy6) obj2).a);
                    jj2Var.c = null;
                    HashSet hashSet = (HashSet) jj2Var.b;
                    cu5 q = cu5.q(hashSet);
                    hashSet.clear();
                    au5 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        cd3 cd3Var3 = (cd3) listIterator.next();
                        if (cd3Var3.n()) {
                            cd3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    jj2Var.E(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        w27 w27Var;
        v27 v27Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((v27) this.b).b) {
                w27Var = (w27) ((v27) this.b).d.get();
                v27Var = (v27) this.b;
                d1Var = (d1) v27Var.f;
            }
            if (w27Var != null && v27Var == w27Var.b() && d1Var != null) {
                w27Var.e((k47) message.obj);
                ((v27) this.b).a(w27Var, d1Var);
                w27Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        y27 y27Var;
        v27 v27Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((v27) this.b).b) {
                y27Var = (y27) ((v27) this.b).d.get();
                v27Var = (v27) this.b;
                d1Var = (d1) v27Var.f;
            }
            if (y27Var != null && v27Var == y27Var.b() && d1Var != null) {
                y27Var.d((j47) message.obj);
                ((v27) this.b).b(y27Var, d1Var);
                y27Var.d(null);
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
                    ((gsc) this.b).run();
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
