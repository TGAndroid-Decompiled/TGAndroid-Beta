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

    public c1(c77 c77Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = c77Var;
    }

    private final void a(Message message) {
        f6g f6gVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                fg3 fg3Var = (fg3) this.b;
                if (obj == fg3Var.x && fg3Var.k()) {
                    fg3Var.x = null;
                    synchronized (fg3Var.o) {
                        sp4 sp4Var = fg3Var.y;
                        sp4Var.getClass();
                        f6gVar = new f6g((byte) 21);
                        ((v06) sp4Var.b).g();
                        fg3Var.y = null;
                    }
                    if (!(obj2 instanceof Exception) && !(obj2 instanceof NoSuchMethodError)) {
                        try {
                            byte[] r = fg3Var.b.r(fg3Var.v, ((m57) obj2).a);
                            if (fg3Var.w != null && r != null && r.length != 0) {
                                fg3Var.w = r;
                            }
                            fg3Var.p = (byte) 4;
                            fg3Var.i(new uq2(f6gVar, (byte) 20));
                            return;
                        } catch (Exception | NoSuchMethodError e) {
                            fg3Var.m(e, true);
                            return;
                        }
                    }
                    fg3Var.m((Throwable) obj2, false);
                    return;
                }
                return;
            }
            return;
        }
        fg3 fg3Var2 = (fg3) this.b;
        la7 la7Var = fg3Var2.c;
        if (obj == fg3Var2.z) {
            if (fg3Var2.p == 2 || fg3Var2.k()) {
                fg3Var2.z = null;
                if (obj2 instanceof Exception) {
                    la7Var.I((Exception) obj2, false);
                    return;
                }
                try {
                    fg3Var2.b.t(((m57) obj2).a);
                    la7Var.c = null;
                    HashSet hashSet = (HashSet) la7Var.b;
                    x06 q = x06.q(hashSet);
                    hashSet.clear();
                    zv4 listIterator = q.listIterator(0);
                    while (listIterator.hasNext()) {
                        fg3 fg3Var3 = (fg3) listIterator.next();
                        if (fg3Var3.n()) {
                            fg3Var3.j(true);
                        }
                    }
                } catch (Exception e2) {
                    la7Var.I(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        z97 z97Var;
        y97 y97Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((y97) this.b).b) {
                z97Var = (z97) ((y97) this.b).d.get();
                y97Var = (y97) this.b;
                c1Var = (c1) y97Var.f;
            }
            if (z97Var != null && y97Var == z97Var.b() && c1Var != null) {
                z97Var.e((nb7) message.obj);
                ((y97) this.b).a(z97Var, c1Var);
                z97Var.e(null);
            }
        }
    }

    private final void c(Message message) {
        ba7 ba7Var;
        y97 y97Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((y97) this.b).b) {
                ba7Var = (ba7) ((y97) this.b).d.get();
                y97Var = (y97) this.b;
                c1Var = (c1) y97Var.f;
            }
            if (ba7Var != null && y97Var == ba7Var.b() && c1Var != null) {
                ba7Var.d((mb7) message.obj);
                ((y97) this.b).b(ba7Var, c1Var);
                ba7Var.d(null);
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
                    ((i5d) this.b).run();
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
