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
public final class dde implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public dde(qk0 qk0Var, ky2 ky2Var, jy2 jy2Var) {
        this.a = (byte) 15;
        this.b = qk0Var;
        this.c = ky2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        pyf pyfVar = (pyf) this.b;
        synchronized (pyfVar) {
            if (iBinder == null) {
                pyfVar.b("Null service connection");
                return;
            }
            try {
                pyfVar.c = new t7b(iBinder);
                pyfVar.a = (byte) 2;
                ((ScheduledExecutorService) pyfVar.f.c).execute(new ydf(pyfVar, (byte) 1));
            } catch (RemoteException e) {
                pyfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        pyf pyfVar = (pyf) this.b;
        int i = ((h2g) this.c).a;
        synchronized (pyfVar) {
            SparseArray sparseArray = pyfVar.e;
            h2g h2gVar = (h2g) sparseArray.get(i);
            if (h2gVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                h2gVar.c(new Exception("Timed out waiting for response", null));
                pyfVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dde.c():void");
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
                od8 od8Var = (od8) this.c;
                hee heeVar = (hee) this.b;
                if ((heeVar instanceof jbe) && (d = ((jbe) heeVar).d()) != null) {
                    od8Var.c(d);
                    return;
                }
                try {
                    if (!heeVar.isDone()) {
                        throw new IllegalStateException(jsf.a("Future was expected to be done: %s", heeVar));
                    }
                    while (true) {
                        try {
                            Object obj = heeVar.get();
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            t9e t9eVar = (t9e) od8Var.e;
                            if (intValue > 0) {
                                byte b = od8Var.b;
                                bl0 a = zae.a(num.intValue(), "Billing override value was set by a license tester.");
                                t9eVar.E(93, b, a);
                                ((my2) od8Var.c).accept(a);
                                return;
                            }
                            ((Runnable) od8Var.d).run();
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
                    od8Var.c(e.getCause());
                    return;
                } catch (Throwable th2) {
                    od8Var.c(th2);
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
                ((js) ((ap8) this.b).b).l((Typeface) this.c);
                return;
            case 4:
                ff2 ff2Var = (ff2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    ff2Var.B((ph3) obj4);
                }
                arrayList.clear();
                ff2Var.v.remove(arrayList);
                return;
            case 5:
                ((xd1) this.b).C((sq5) this.c);
                return;
            case 6:
                qh6 qh6Var = (qh6) this.c;
                l23 l23Var = qh6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        m2f.a(t94.a, th4);
                    }
                    Runnable i3 = qh6Var.i();
                    if (i3 != null) {
                        this.b = i3;
                        i++;
                        if (i >= 16 && l23Var.e(qh6Var)) {
                            l23Var.d(qh6Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                qz qzVar = (qz) this.c;
                Object obj5 = this.b;
                boolean z3 = qzVar.c.get();
                jvd jvdVar = qzVar.e;
                if (z3) {
                    if (jvdVar.h == qzVar) {
                        SystemClock.uptimeMillis();
                        jvdVar.h = null;
                        jvdVar.a();
                    }
                } else if (jvdVar.g != qzVar) {
                    if (jvdVar.h == qzVar) {
                        SystemClock.uptimeMillis();
                        jvdVar.h = null;
                        jvdVar.a();
                    }
                } else if (!jvdVar.c) {
                    SystemClock.uptimeMillis();
                    jvdVar.g = null;
                    xn6 xn6Var = jvdVar.a;
                    if (xn6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            xn6Var.i(obj5);
                        } else {
                            xn6Var.g(obj5);
                        }
                    }
                }
                qzVar.b = 3;
                return;
            case 8:
                ((xd1) this.c).C((pc4) this.b);
                return;
            case 9:
                try {
                    c();
                    return;
                } catch (Error e3) {
                    synchronized (((eqa) this.c).b) {
                        ((eqa) this.c).c = 1;
                        throw e3;
                    }
                }
            case 10:
                eu9 eu9Var = (eu9) this.c;
                try {
                    ((eu9) this.b).get();
                    eu9Var.k(null);
                    return;
                } catch (Exception e4) {
                    eu9Var.l(e4);
                    return;
                }
            case 11:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                ru ruVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((ku) ruVar.values()).iterator();
                while (it.hasNext()) {
                    ((bl6) it.next()).cancel(false);
                }
                ruVar.clear();
                shortcutInfoCompatSaverImpl.h((eu9) this.b);
                return;
            case 12:
                if (!(((eu9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((eu9) this.b).k(null);
                        return;
                    } catch (Exception e5) {
                        ((eu9) this.b).l(e5);
                        return;
                    }
                }
                return;
            case 13:
                dl6 dl6Var = (dl6) this.c;
                cl6 cl6Var = ((el6) this.b).b;
                if (cl6Var != null) {
                    dl6Var.c(cl6Var.a);
                    return;
                }
                return;
            case 14:
                qk0 qk0Var = (qk0) this.b;
                bl0 bl0Var = (bl0) this.c;
                yk0 yk0Var = (yk0) qk0Var.f.c;
                al0 al0Var = qk0Var.f;
                if (yk0Var != null) {
                    ((yk0) al0Var.c).m(bl0Var, null, null);
                    return;
                } else {
                    f8e.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 15:
                bl0 bl0Var2 = zae.i;
                ((qk0) this.b).x(24, 4, bl0Var2);
                ((ky2) this.c).d(bl0Var2);
                return;
            case 16:
                bl0 bl0Var3 = zae.i;
                ((qk0) this.b).x(24, 9, bl0Var3);
                a6e a6eVar = m6e.b;
                ((ze9) this.c).a(bl0Var3, v8e.e);
                return;
            case 17:
                ((y3e) this.b).V((y87) this.c);
                return;
            case 18:
                i6e i6eVar = ((b6e) this.b).c;
                pr6 pr6Var = i6e.H;
                String str = ((pwd) this.c).a;
                if (!tg1.d(str, i6eVar.v)) {
                    i6eVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                i6e.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(i6eVar.o));
                x8g x8gVar = i6eVar.E;
                if (x8gVar != null && (z || i6eVar.o)) {
                    x8gVar.d();
                }
                i6eVar.o = false;
                return;
            case 19:
                a();
                return;
            case 20:
                b();
                return;
            case 21:
                WearAuthListenerService wearAuthListenerService = ((twd) this.c).c;
                owe oweVar = (owe) this.b;
                String str2 = oweVar.b;
                String str3 = oweVar.d;
                byte[] bArr = oweVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e6) {
                        rk4.e("wear-auth: failed to pop LaunchActivity", e6);
                    }
                }
                cn.g3(new l1d(str2, str3, bArr, (byte) 21));
                return;
            case 22:
                tq4 tq4Var = (tq4) this.b;
                AtomicReference atomicReference = (AtomicReference) tq4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) == null) {
                    z2 = true;
                }
                rjf.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    tq4Var.M();
                    return;
                } catch (Throwable th5) {
                    try {
                        atomicReference.set(null);
                        tq4Var.M();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            default:
                d4e d4eVar = (d4e) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((twd) this.c).c;
                d4eVar.b(wearAuthListenerService2);
                d4eVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                xg8 xg8Var = new xg8(dde.class.getSimpleName(), (byte) 29);
                f5b f5bVar = new f5b((byte) 16, false);
                ((f5b) xg8Var.d).c = f5bVar;
                xg8Var.d = f5bVar;
                f5bVar.b = (od8) obj;
                return xg8Var.toString();
            case 9:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((eqa) obj).c;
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

    public dde(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public dde(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public dde(eqa eqaVar) {
        this.a = (byte) 9;
        this.c = eqaVar;
    }
}
