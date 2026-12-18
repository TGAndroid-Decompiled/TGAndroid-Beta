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

    public c1(f67 f67Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = f67Var;
    }

    private final void a(Message message) {
        c5g c5gVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                ef3 ef3Var = (ef3) this.b;
                if (obj == ef3Var.x && ef3Var.k()) {
                    ef3Var.x = null;
                    synchronized (ef3Var.o) {
                        br4 br4Var = ef3Var.y;
                        br4Var.getClass();
                        c5gVar = new c5g((byte) 21);
                        ((sz5) br4Var.b).g();
                        ef3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] s = ef3Var.b.s(ef3Var.v, ((p47) obj2).a);
                            if (ef3Var.w != null && s != null && s.length != 0) {
                                ef3Var.w = s;
                            }
                            ef3Var.p = (byte) 4;
                            ef3Var.i(new lz2(c5gVar, (byte) 17));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            ef3Var.m(e, true);
                            return;
                        }
                    }
                    ef3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        ef3 ef3Var2 = (ef3) this.b;
        yk2 yk2Var = ef3Var2.c;
        if (obj == ef3Var2.z) {
            if (ef3Var2.p == 2 || ef3Var2.k()) {
                ef3Var2.z = null;
                if (obj2 instanceof Exception) {
                    yk2Var.X((Exception) obj2, false);
                    return;
                }
                try {
                    ef3Var2.b.u(((p47) obj2).a);
                    yk2Var.c = null;
                    HashSet hashSet = (HashSet) yk2Var.b;
                    uz5 q = uz5.q(hashSet);
                    hashSet.clear();
                    xu4 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        ef3 ef3Var3 = (ef3) listIterator.next();
                        if (ef3Var3.n()) {
                            ef3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    yk2Var.X(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        c97 c97Var;
        b97 b97Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((b97) this.b).b) {
                c97Var = (c97) ((b97) this.b).d.get();
                b97Var = (b97) this.b;
                c1Var = (c1) b97Var.f;
            }
            if (c97Var != null && b97Var == c97Var.b() && c1Var != null) {
                c97Var.e((pa7) message.obj);
                ((b97) this.b).a(c97Var, c1Var);
                c97Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        e97 e97Var;
        b97 b97Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((b97) this.b).b) {
                e97Var = (e97) ((b97) this.b).d.get();
                b97Var = (b97) this.b;
                c1Var = (c1) b97Var.f;
            }
            if (e97Var != null && b97Var == e97Var.b() && c1Var != null) {
                e97Var.d((oa7) message.obj);
                ((b97) this.b).b(e97Var, c1Var);
                e97Var.d(null);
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
                    ((k4d) this.b).run();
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
