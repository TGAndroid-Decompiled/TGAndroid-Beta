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

    public c1(u17 u17Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = u17Var;
    }

    private final void a(Message message) {
        Object obj;
        Pair pair = (Pair) message.obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                dd3 dd3Var = (dd3) this.b;
                if (obj2 == dd3Var.x && dd3Var.k()) {
                    dd3Var.x = null;
                    synchronized (dd3Var.o) {
                        be3 be3Var = dd3Var.y;
                        be3Var.getClass();
                        obj = new Object();
                        ((dv5) be3Var.b).g();
                        dd3Var.y = null;
                    }
                    if (!(obj3 instanceof Exception) && !(obj3 instanceof NoSuchMethodError)) {
                        try {
                            byte[] f0 = dd3Var.b.f0(dd3Var.v, ((d07) obj3).a);
                            if (dd3Var.w != null && f0 != null && f0.length != 0) {
                                dd3Var.w = f0;
                            }
                            dd3Var.p = (byte) 4;
                            dd3Var.i(new ao2(obj, (byte) 20));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            dd3Var.m(e, true);
                            return;
                        }
                    }
                    dd3Var.m((Throwable) obj3, false);
                    return;
                }
                return;
            }
            return;
        }
        dd3 dd3Var2 = (dd3) this.b;
        gj2 gj2Var = dd3Var2.c;
        if (obj2 == dd3Var2.z) {
            if (dd3Var2.p == 2 || dd3Var2.k()) {
                dd3Var2.z = null;
                if (obj3 instanceof Exception) {
                    gj2Var.e0((Exception) obj3, false);
                    return;
                }
                try {
                    dd3Var2.b.p0(((d07) obj3).a);
                    gj2Var.c = null;
                    HashSet hashSet = (HashSet) gj2Var.b;
                    fv5 q = fv5.q(hashSet);
                    hashSet.clear();
                    yr4 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        dd3 dd3Var3 = (dd3) listIterator.next();
                        if (dd3Var3.n()) {
                            dd3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    gj2Var.e0(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        q47 q47Var;
        p47 p47Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((p47) this.b).b) {
                q47Var = (q47) ((p47) this.b).d.get();
                p47Var = (p47) this.b;
                c1Var = (c1) p47Var.f;
            }
            if (q47Var != null && p47Var == q47Var.b() && c1Var != null) {
                q47Var.e((f67) message.obj);
                ((p47) this.b).a(q47Var, c1Var);
                q47Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        s47 s47Var;
        p47 p47Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((p47) this.b).b) {
                s47Var = (s47) ((p47) this.b).d.get();
                p47Var = (p47) this.b;
                c1Var = (c1) p47Var.f;
            }
            if (s47Var != null && p47Var == s47Var.b() && c1Var != null) {
                s47Var.d((e67) message.obj);
                ((p47) this.b).b(s47Var, c1Var);
                s47Var.d(null);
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
                    ((mkf) this.b).run();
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
