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

    public c1(k77 k77Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = k77Var;
    }

    private final void a(Message message) {
        vqh vqhVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                zf3 zf3Var = (zf3) this.b;
                if (obj == zf3Var.x && zf3Var.k()) {
                    zf3Var.x = null;
                    synchronized (zf3Var.o) {
                        zo4 zo4Var = zf3Var.y;
                        zo4Var.getClass();
                        vqhVar = new vqh((byte) 21);
                        ((r06) zo4Var.b).g();
                        zf3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] t = zf3Var.b.t(zf3Var.v, ((u57) obj2).a);
                            if (zf3Var.w != null && t != null && t.length != 0) {
                                zf3Var.w = t;
                            }
                            zf3Var.p = (byte) 4;
                            zf3Var.i(new oq2(vqhVar, (byte) 20));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            zf3Var.m(e, true);
                            return;
                        }
                    }
                    zf3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        zf3 zf3Var2 = (zf3) this.b;
        sa7 sa7Var = zf3Var2.c;
        if (obj == zf3Var2.z) {
            if (zf3Var2.p == 2 || zf3Var2.k()) {
                zf3Var2.z = null;
                if (obj2 instanceof Exception) {
                    sa7Var.B((Exception) obj2, false);
                    return;
                }
                try {
                    zf3Var2.b.v(((u57) obj2).a);
                    sa7Var.c = null;
                    HashSet hashSet = (HashSet) sa7Var.b;
                    t06 q = t06.q(hashSet);
                    hashSet.clear();
                    vv4 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        zf3 zf3Var3 = (zf3) listIterator.next();
                        if (zf3Var3.n()) {
                            zf3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    sa7Var.B(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        ga7 ga7Var;
        fa7 fa7Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((fa7) this.b).b) {
                ga7Var = (ga7) ((fa7) this.b).d.get();
                fa7Var = (fa7) this.b;
                c1Var = (c1) fa7Var.f;
            }
            if (ga7Var != null && fa7Var == ga7Var.b() && c1Var != null) {
                ga7Var.e((ub7) message.obj);
                ((fa7) this.b).a(ga7Var, c1Var);
                ga7Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        ia7 ia7Var;
        fa7 fa7Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((fa7) this.b).b) {
                ia7Var = (ia7) ((fa7) this.b).d.get();
                fa7Var = (fa7) this.b;
                c1Var = (c1) fa7Var.f;
            }
            if (ia7Var != null && fa7Var == ia7Var.b() && c1Var != null) {
                ia7Var.d((tb7) message.obj);
                ((fa7) this.b).b(ia7Var, c1Var);
                ia7Var.d(null);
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
                    ((zpe) this.b).run();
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
