package defpackage;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.ui.LaunchActivity;
public final class hzg implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public hzg(oj0 oj0Var, yt2 yt2Var, xt2 xt2Var) {
        this.a = (byte) 15;
        this.b = oj0Var;
        this.c = yt2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        ski skiVar = (ski) this.b;
        synchronized (skiVar) {
            if (iBinder == null) {
                skiVar.b("Null service connection");
                return;
            }
            try {
                skiVar.c = new mqg(iBinder);
                skiVar.a = (byte) 2;
                ((ScheduledExecutorService) skiVar.f.c).execute(new c0i(skiVar, (byte) 1));
            } catch (RemoteException e) {
                skiVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        ski skiVar = (ski) this.b;
        int i = ((joi) this.c).a;
        synchronized (skiVar) {
            SparseArray sparseArray = skiVar.e;
            joi joiVar = (joi) sparseArray.get(i);
            if (joiVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                joiVar.c(new Exception("Timed out waiting for response", null));
                skiVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hzg.c():void");
    }

    @Override
    public final void run() {
        Throwable d;
        boolean z;
        Object[] objArr = null;
        boolean z2 = false;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                x38 x38Var = (x38) this.c;
                l0h l0hVar = (l0h) this.b;
                if ((l0hVar instanceof oxg) && (d = ((oxg) l0hVar).d()) != null) {
                    x38Var.c(d);
                    return;
                }
                try {
                    if (!l0hVar.isDone()) {
                        throw new IllegalStateException(igi.a("Future was expected to be done: %s", l0hVar));
                    }
                    while (true) {
                        try {
                            Object obj = l0hVar.get();
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            awg awgVar = (awg) x38Var.e;
                            if (intValue > 0) {
                                byte b = x38Var.b;
                                zj0 a = exg.a(num.intValue(), "Billing override value was set by a license tester.");
                                awgVar.E(93, b, a);
                                ((au2) x38Var.c).accept(a);
                                return;
                            }
                            ((Runnable) x38Var.d).run();
                            return;
                        } catch (InterruptedException unused) {
                            objArr = 1;
                        } catch (Throwable th) {
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e) {
                    x38Var.c(e.getCause());
                    return;
                } catch (Throwable th2) {
                    x38Var.c(th2);
                    return;
                }
                break;
            case 1:
                ((r9) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = s9.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        s9.e.invoke(obj3, obj2, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e2) {
                    if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                        throw e2;
                    }
                    return;
                } catch (Throwable th3) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th3);
                    return;
                }
            case 3:
                ((wr) ((ina) this.b).b).l((Typeface) this.c);
                return;
            case 4:
                jb2 jb2Var = (jb2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    jb2Var.B((yc3) obj4);
                }
                arrayList.clear();
                jb2Var.v.remove(arrayList);
                return;
            case 5:
                ((xb1) this.b).C((zh5) this.c);
                return;
            case 6:
                a86 a86Var = (a86) this.c;
                xx2 xx2Var = a86Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        wqh.a(c44.a, th4);
                    }
                    Runnable i3 = a86Var.i();
                    if (i3 != null) {
                        this.b = i3;
                        i++;
                        if (i >= 16 && xx2Var.e(a86Var)) {
                            xx2Var.d(a86Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                vy vyVar = (vy) this.c;
                Object obj5 = this.b;
                boolean z3 = vyVar.c.get();
                qhg qhgVar = vyVar.e;
                if (z3) {
                    if (qhgVar.h == vyVar) {
                        SystemClock.uptimeMillis();
                        qhgVar.h = null;
                        qhgVar.a();
                    }
                } else if (qhgVar.g != vyVar) {
                    if (qhgVar.h == vyVar) {
                        SystemClock.uptimeMillis();
                        qhgVar.h = null;
                        qhgVar.a();
                    }
                } else if (!qhgVar.c) {
                    SystemClock.uptimeMillis();
                    qhgVar.g = null;
                    de6 de6Var = qhgVar.a;
                    if (de6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            de6Var.i(obj5);
                        } else {
                            de6Var.g(obj5);
                        }
                    }
                }
                vyVar.b = 3;
                return;
            case 8:
                ((xb1) this.c).C((v64) this.b);
                return;
            case 9:
                try {
                    c();
                    return;
                } catch (Error e3) {
                    synchronized (((gca) this.c).b) {
                        ((gca) this.c).c = 1;
                        throw e3;
                    }
                }
            case 10:
                zh9 zh9Var = (zh9) this.c;
                try {
                    ((zh9) this.b).get();
                    zh9Var.k(null);
                    return;
                } catch (Exception e4) {
                    zh9Var.l(e4);
                    return;
                }
            case 11:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                cu cuVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((vt) cuVar.values()).iterator();
                while (it.hasNext()) {
                    ((ib6) it.next()).cancel(false);
                }
                cuVar.clear();
                shortcutInfoCompatSaverImpl.h((zh9) this.b);
                return;
            case 12:
                if (!(((zh9) this.b).a instanceof v3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((zh9) this.b).k(null);
                        return;
                    } catch (Exception e5) {
                        ((zh9) this.b).l(e5);
                        return;
                    }
                }
                return;
            case 13:
                kb6 kb6Var = (kb6) this.c;
                jb6 jb6Var = ((lb6) this.b).b;
                if (jb6Var != null) {
                    kb6Var.n(jb6Var.a);
                    return;
                }
                return;
            case 14:
                oj0 oj0Var = (oj0) this.b;
                zj0 zj0Var = (zj0) this.c;
                wj0 wj0Var = (wj0) oj0Var.f.c;
                yj0 yj0Var = oj0Var.f;
                if (wj0Var != null) {
                    ((wj0) yj0Var.c).m(zj0Var, null, null);
                    return;
                } else {
                    mug.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 15:
                zj0 zj0Var2 = exg.i;
                ((oj0) this.b).x(24, 4, zj0Var2);
                ((yt2) this.c).b(zj0Var2);
                return;
            case 16:
                zj0 zj0Var3 = exg.i;
                ((oj0) this.b).x(24, 9, zj0Var3);
                hsg hsgVar = tsg.b;
                ((f39) this.c).a(zj0Var3, cvg.e);
                return;
            case 17:
                ((eqg) this.b).V((rz6) this.c);
                return;
            case 18:
                psg psgVar = ((isg) this.b).c;
                ii6 ii6Var = psg.H;
                String str = ((vig) this.c).a;
                if (!se1.d(str, psgVar.v)) {
                    psgVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                psg.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(psgVar.o));
                zui zuiVar = psgVar.E;
                if (zuiVar != null && (z || psgVar.o)) {
                    zuiVar.d();
                }
                psgVar.o = false;
                return;
            case 19:
                a();
                return;
            case 20:
                b();
                return;
            case 21:
                WearAuthListenerService wearAuthListenerService = ((zig) this.c).c;
                tih tihVar = (tih) this.b;
                String str2 = tihVar.b;
                String str3 = tihVar.d;
                byte[] bArr = tihVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e6) {
                        qe4.e("wear-auth: failed to pop LaunchActivity", e6);
                    }
                }
                pm.h3(new gmf(str2, str3, bArr, (byte) 23));
                return;
            case 22:
                gk4 gk4Var = (gk4) this.b;
                AtomicReference atomicReference = (AtomicReference) gk4Var.e;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) == null) {
                    z2 = true;
                }
                z6i.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    gk4Var.b0();
                    return;
                } catch (Throwable th5) {
                    try {
                        atomicReference.set(null);
                        gk4Var.b0();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            default:
                jqg jqgVar = (jqg) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((zig) this.c).c;
                jqgVar.b(wearAuthListenerService2);
                jqgVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                qqf qqfVar = new qqf(hzg.class.getSimpleName(), (byte) 9);
                xc9 xc9Var = new xc9((byte) 29, false);
                ((xc9) qqfVar.d).c = xc9Var;
                qqfVar.d = xc9Var;
                xc9Var.b = (x38) obj;
                return qqfVar.toString();
            case 9:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((gca) obj).c;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                str = "null";
                            } else {
                                str = "RUNNING";
                            }
                        } else {
                            str = "QUEUED";
                        }
                    } else {
                        str = "QUEUING";
                    }
                } else {
                    str = "IDLE";
                }
                sb.append(str);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public hzg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public hzg(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public hzg(gca gcaVar) {
        this.a = (byte) 9;
        this.c = gcaVar;
    }
}
