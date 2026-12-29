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
public final class trg implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public trg(uj0 uj0Var, nv2 nv2Var, mv2 mv2Var) {
        this.a = (byte) 15;
        this.b = uj0Var;
        this.c = nv2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        fdi fdiVar = (fdi) this.b;
        synchronized (fdiVar) {
            if (iBinder == null) {
                fdiVar.b("Null service connection");
                return;
            }
            try {
                fdiVar.c = new dfi(iBinder);
                fdiVar.a = (byte) 2;
                ((ScheduledExecutorService) fdiVar.f.c).execute(new osh(fdiVar, (byte) 1));
            } catch (RemoteException e) {
                fdiVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        fdi fdiVar = (fdi) this.b;
        int i = ((ygi) this.c).a;
        synchronized (fdiVar) {
            SparseArray sparseArray = fdiVar.e;
            ygi ygiVar = (ygi) sparseArray.get(i);
            if (ygiVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                ygiVar.c(new Exception("Timed out waiting for response", null));
                fdiVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.trg.c():void");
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
                h88 h88Var = (h88) this.c;
                xsg xsgVar = (xsg) this.b;
                if ((xsgVar instanceof aqg) && (d = ((aqg) xsgVar).d()) != null) {
                    h88Var.c(d);
                    return;
                }
                try {
                    if (!xsgVar.isDone()) {
                        throw new IllegalStateException(m7i.a("Future was expected to be done: %s", xsgVar));
                    }
                    while (true) {
                        try {
                            Object obj = xsgVar.get();
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            log logVar = (log) h88Var.e;
                            if (intValue > 0) {
                                byte b = h88Var.b;
                                fk0 a = qpg.a(num.intValue(), "Billing override value was set by a license tester.");
                                logVar.E(93, b, a);
                                ((pv2) h88Var.c).accept(a);
                                return;
                            }
                            ((Runnable) h88Var.d).run();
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
                    h88Var.c(e.getCause());
                    return;
                } catch (Throwable th2) {
                    h88Var.c(th2);
                    return;
                }
                break;
            case 1:
                ((p9) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = q9.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        q9.e.invoke(obj3, obj2, Boolean.FALSE);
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
                ((ur) ((q8b) this.b).b).l((Typeface) this.c);
                return;
            case 4:
                rc2 rc2Var = (rc2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    rc2Var.B((pe3) obj4);
                }
                arrayList.clear();
                rc2Var.v.remove(arrayList);
                return;
            case 5:
                ((mc1) this.b).C((bl5) this.c);
                return;
            case 6:
                lb6 lb6Var = (lb6) this.c;
                mz2 mz2Var = lb6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        iih.a(a64.a, th4);
                    }
                    Runnable i3 = lb6Var.i();
                    if (i3 != null) {
                        this.b = i3;
                        i++;
                        if (i >= 16 && mz2Var.e(lb6Var)) {
                            mz2Var.d(lb6Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                zy zyVar = (zy) this.c;
                Object obj5 = this.b;
                boolean z3 = zyVar.c.get();
                bag bagVar = zyVar.e;
                if (z3) {
                    if (bagVar.h == zyVar) {
                        SystemClock.uptimeMillis();
                        bagVar.h = null;
                        bagVar.a();
                    }
                } else if (bagVar.g != zyVar) {
                    if (bagVar.h == zyVar) {
                        SystemClock.uptimeMillis();
                        bagVar.h = null;
                        bagVar.a();
                    }
                } else if (!bagVar.c) {
                    SystemClock.uptimeMillis();
                    bagVar.g = null;
                    rh6 rh6Var = bagVar.a;
                    if (rh6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            rh6Var.i(obj5);
                        } else {
                            rh6Var.g(obj5);
                        }
                    }
                }
                zyVar.b = 3;
                return;
            case 8:
                ((mc1) this.c).C((w84) this.b);
                return;
            case 9:
                try {
                    c();
                    return;
                } catch (Error e3) {
                    synchronized (((nia) this.c).b) {
                        ((nia) this.c).c = 1;
                        throw e3;
                    }
                }
            case 10:
                mn9 mn9Var = (mn9) this.c;
                try {
                    ((mn9) this.b).get();
                    mn9Var.k(null);
                    return;
                } catch (Exception e4) {
                    mn9Var.l(e4);
                    return;
                }
            case 11:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                bu buVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((ut) buVar.values()).iterator();
                while (it.hasNext()) {
                    ((we6) it.next()).cancel(false);
                }
                buVar.clear();
                shortcutInfoCompatSaverImpl.h((mn9) this.b);
                return;
            case 12:
                if (!(((mn9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((mn9) this.b).k(null);
                        return;
                    } catch (Exception e5) {
                        ((mn9) this.b).l(e5);
                        return;
                    }
                }
                return;
            case 13:
                ye6 ye6Var = (ye6) this.c;
                xe6 xe6Var = ((ze6) this.b).b;
                if (xe6Var != null) {
                    ye6Var.q(xe6Var.a);
                    return;
                }
                return;
            case 14:
                uj0 uj0Var = (uj0) this.b;
                fk0 fk0Var = (fk0) this.c;
                ck0 ck0Var = (ck0) uj0Var.f.c;
                ek0 ek0Var = uj0Var.f;
                if (ck0Var != null) {
                    ((ck0) ek0Var.c).m(fk0Var, null, null);
                    return;
                } else {
                    xmg.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 15:
                fk0 fk0Var2 = qpg.i;
                ((uj0) this.b).x(24, 4, fk0Var2);
                ((nv2) this.c).b(fk0Var2);
                return;
            case 16:
                fk0 fk0Var3 = qpg.i;
                ((uj0) this.b).x(24, 9, fk0Var3);
                rkg rkgVar = elg.b;
                ((o89) this.c).a(fk0Var3, nng.e);
                return;
            case 17:
                ((oig) this.b).V((p37) this.c);
                return;
            case 18:
                alg algVar = ((skg) this.b).c;
                zl6 zl6Var = alg.H;
                String str = ((fbg) this.c).a;
                if (!hf1.d(str, algVar.v)) {
                    algVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                alg.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(algVar.o));
                oni oniVar = algVar.E;
                if (oniVar != null && (z || algVar.o)) {
                    oniVar.d();
                }
                algVar.o = false;
                return;
            case 19:
                a();
                return;
            case 20:
                b();
                return;
            case 21:
                WearAuthListenerService wearAuthListenerService = ((jbg) this.c).c;
                fbh fbhVar = (fbh) this.b;
                String str2 = fbhVar.b;
                String str3 = fbhVar.d;
                byte[] bArr = fbhVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e6) {
                        ug4.e("wear-auth: failed to pop LaunchActivity", e6);
                    }
                }
                nm.h3(new def(str2, str3, bArr, (byte) 23));
                return;
            case 22:
                tm4 tm4Var = (tm4) this.b;
                AtomicReference atomicReference = (AtomicReference) tm4Var.e;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) == null) {
                    z2 = true;
                }
                ryh.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    tm4Var.T();
                    return;
                } catch (Throwable th5) {
                    try {
                        atomicReference.set(null);
                        tm4Var.T();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            default:
                tig tigVar = (tig) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((jbg) this.c).c;
                tigVar.b(wearAuthListenerService2);
                tigVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                sbg sbgVar = new sbg(trg.class.getSimpleName(), (byte) 4);
                ul9 ul9Var = new ul9((byte) 22, false);
                ((ul9) sbgVar.d).c = ul9Var;
                sbgVar.d = ul9Var;
                ul9Var.b = (h88) obj;
                return sbgVar.toString();
            case 9:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((nia) obj).c;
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

    public trg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public trg(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public trg(nia niaVar) {
        this.a = (byte) 9;
        this.c = niaVar;
    }
}
