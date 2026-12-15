package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.xmlpull.v1.XmlSerializer;
public final class b1e implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public b1e(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Throwable d;
        Exception exc;
        FileOutputStream t0;
        int i;
        Set set;
        dp5 dp5Var;
        dp5 dp5Var2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        FileOutputStream fileOutputStream = null;
        int i2 = 0;
        boolean z8 = true;
        switch (this.a) {
            case 0:
                f68 f68Var = (f68) this.c;
                g2e g2eVar = (g2e) this.b;
                if ((g2eVar instanceof izd) && (d = ((izd) g2eVar).d()) != null) {
                    f68Var.b(d);
                    return;
                }
                try {
                    if (g2eVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = g2eVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                txd txdVar = (txd) f68Var.e;
                                if (intValue > 0) {
                                    byte b = f68Var.b;
                                    qj0 a = yyd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    txdVar.F(93, b, a);
                                    ((fw2) f68Var.c).accept(a);
                                    return;
                                }
                                ((Runnable) f68Var.d).run();
                                return;
                            } catch (InterruptedException unused) {
                                z9 = true;
                            } catch (Throwable th) {
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th;
                            }
                        }
                    } else {
                        throw new IllegalStateException(wff.a("Future was expected to be done: %s", g2eVar));
                    }
                } catch (ExecutionException e) {
                    f68Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    f68Var.b(th2);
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
                ((ir) ((uz8) this.b).b).k((Typeface) this.c);
                return;
            case 4:
                cd2 cd2Var = (cd2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    cd2Var.B((te3) obj4);
                }
                arrayList.clear();
                cd2Var.v.remove(arrayList);
                return;
            case 5:
                ((jc1) this.b).C((sk5) this.c);
                return;
            case 6:
                ab6 ab6Var = (ab6) this.c;
                g03 g03Var = ab6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        gpe.a(s54.a, th4);
                    }
                    Runnable f = ab6Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && g03Var.d(ab6Var)) {
                            g03Var.c(ab6Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                ly lyVar = (ly) this.c;
                Object obj5 = this.b;
                boolean z10 = lyVar.c.get();
                ejd ejdVar = lyVar.e;
                if (z10) {
                    if (ejdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        ejdVar.h = null;
                        ejdVar.a();
                    }
                } else if (ejdVar.g != lyVar) {
                    if (ejdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        ejdVar.h = null;
                        ejdVar.a();
                    }
                } else if (!ejdVar.c) {
                    SystemClock.uptimeMillis();
                    ejdVar.g = null;
                    ih6 ih6Var = ejdVar.a;
                    if (ih6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            ih6Var.i(obj5);
                        } else {
                            ih6Var.g(obj5);
                        }
                    }
                }
                lyVar.b = 3;
                return;
            case 8:
                ((jc1) this.c).C((l84) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                s37 s37Var = new s37(file);
                File file2 = (File) s37Var.c;
                try {
                    t0 = s37Var.t0();
                } catch (Exception e3) {
                    exc = e3;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(t0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj6 = arrayList2.get(i3);
                        i3++;
                        v9f.e(newSerializer, (uta) obj6);
                        i2 = i2;
                    }
                    int i4 = i2;
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    t0.flush();
                    try {
                        t0.getFD().sync();
                        i = 1;
                    } catch (IOException unused2) {
                        i = i4;
                    }
                    if (i == 0) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        t0.close();
                    } catch (IOException e4) {
                        Log.e("AtomicFile", "Failed to close file output stream", e4);
                    }
                    s37.i0(file2, file);
                    return;
                } catch (Exception e5) {
                    exc = e5;
                    fileOutputStream = t0;
                    Log.e("ShortcutInfoCompatSaver", "Failed to write to file " + file, exc);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.getFD().sync();
                        } catch (IOException unused3) {
                            Log.e("AtomicFile", "Failed to sync file output stream");
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e6) {
                            Log.e("AtomicFile", "Failed to close file output stream", e6);
                        }
                        if (!file2.delete()) {
                            Log.e("AtomicFile", "Failed to delete new file " + file2);
                        }
                    }
                    dy9.d("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                pt ptVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    ptVar.putAll(v9f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(ptVar.values()));
                    return;
                } catch (Exception e7) {
                    Log.w("ShortcutInfoCompatSaver", "ShortcutInfoCompatSaver started with an exceptions ", e7);
                    return;
                }
            case 11:
                Bitmap bitmap = (Bitmap) this.b;
                String str = (String) this.c;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(new File(str));
                        try {
                            if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2)) {
                                fileOutputStream2.close();
                                return;
                            }
                            Log.wtf("ShortcutInfoCompatSaver", "Unable to compress bitmap");
                            throw new RuntimeException("Unable to compress bitmap for saving " + str);
                        } catch (Throwable th5) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                            }
                            throw th5;
                        }
                    } catch (IOException | OutOfMemoryError | RuntimeException e8) {
                        Log.wtf("ShortcutInfoCompatSaver", "Unable to write bitmap to file", e8);
                        gfc.h(o40.j("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                ei6.j("path is empty");
                return;
            case 12:
                mv2 mv2Var = (mv2) this.b;
                dhd dhdVar = (dhd) this.c;
                g65 g65Var = dhdVar.f;
                w55 w55Var = dhdVar.a;
                bhd bhdVar = (bhd) g65Var.s.get(dhdVar.b);
                if (bhdVar != null) {
                    if (mv2Var.c()) {
                        dhdVar.e = true;
                        if (!w55Var.w()) {
                            try {
                                if (w55Var.w()) {
                                    set = w55Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                w55Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                w55Var.d("Failed to get service from broker.");
                                bhdVar.l(new mv2(10, null, null), null);
                                return;
                            }
                        } else if (dhdVar.e && (dp5Var = dhdVar.c) != null) {
                            w55Var.j(dp5Var, dhdVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    bhdVar.l(mv2Var, null);
                    return;
                }
                return;
            case 13:
                phd phdVar = (phd) this.c;
                jid jidVar = (jid) this.b;
                mv2 mv2Var2 = jidVar.b;
                if (mv2Var2.c()) {
                    uid uidVar = jidVar.c;
                    z6f.h(uidVar);
                    mv2 mv2Var3 = uidVar.c;
                    if (!mv2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(mv2Var3)), new Exception());
                        phdVar.k.b(mv2Var3);
                        phdVar.j.c();
                        return;
                    }
                    dhd dhdVar2 = phdVar.k;
                    IBinder iBinder = uidVar.b;
                    if (iBinder == null) {
                        dp5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof dp5) {
                            dp5Var2 = (dp5) queryLocalInterface;
                        } else {
                            dp5Var2 = new led(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = phdVar.f;
                    dhdVar2.getClass();
                    if (dp5Var2 != 0 && set2 != null) {
                        dhdVar2.c = dp5Var2;
                        dhdVar2.d = set2;
                        if (dhdVar2.e) {
                            dhdVar2.a.j(dp5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        dhdVar2.b(new mv2(4, null, null));
                    }
                } else {
                    phdVar.k.b(mv2Var2);
                }
                phdVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    ewd.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                qj0 qj0Var = yyd.i;
                ((ej0) this.b).y(24, 7, qj0Var);
                aud audVar = mud.b;
                ((lj0) ((mh0) this.c).b).b(qj0Var, uwd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        q2e q2eVar = (q2e) referenceQueue.remove();
                        if (q2eVar.a.remove(q2eVar)) {
                            q2eVar.clear();
                            q2eVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                iud iudVar = ((bud) this.b).c;
                wkd wkdVar = (wkd) this.c;
                zk6 zk6Var = iud.H;
                vs vsVar = wkdVar.d;
                lpd lpdVar = wkdVar.f;
                vs vsVar2 = iudVar.u;
                axf axfVar = iudVar.E;
                if (!ef1.d(vsVar, vsVar2)) {
                    iudVar.u = vsVar;
                    axfVar.c();
                }
                double d2 = wkdVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - iudVar.w) > 1.0E-7d) {
                    iudVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = wkdVar.b;
                if (z11 != iudVar.x) {
                    iudVar.x = z11;
                    z = true;
                }
                zk6 zk6Var2 = iud.H;
                zk6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(iudVar.n));
                if (axfVar != null && (z || iudVar.n)) {
                    axfVar.f();
                }
                Double.isNaN(wkdVar.h);
                int i6 = wkdVar.c;
                if (i6 != iudVar.y) {
                    iudVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                zk6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(iudVar.n));
                if (axfVar != null && (z2 || iudVar.n)) {
                    axfVar.a();
                }
                int i7 = wkdVar.e;
                if (i7 != iudVar.z) {
                    iudVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                zk6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(iudVar.n));
                if (axfVar != null && (z3 || iudVar.n)) {
                    axfVar.e();
                }
                if (!ef1.d(iudVar.A, lpdVar)) {
                    iudVar.A = lpdVar;
                }
                iudVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (xm7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new xm7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                kt2 kt2Var = (kt2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) kt2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                z6f.k(z8);
                if (decrementAndGet == 0) {
                    kt2Var.e();
                    ((AtomicBoolean) kt2Var.c).set(false);
                }
                lrf.a.clear();
                htf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                zce zceVar = (zce) this.c;
                ((oke) this.b).getClass();
                try {
                    zceVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(zceVar.c);
                    int i8 = iwd.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    zceVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                ewf ewfVar = (ewf) this.b;
                wkd wkdVar2 = (wkd) this.c;
                zk6 zk6Var3 = ewf.X;
                vs vsVar3 = wkdVar2.d;
                lpd lpdVar2 = wkdVar2.f;
                vs vsVar4 = ewfVar.F;
                axf axfVar2 = ewfVar.H;
                if (!ef1.d(vsVar3, vsVar4)) {
                    ewfVar.F = vsVar3;
                    axfVar2.c();
                }
                double d3 = wkdVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - ewfVar.P) > 1.0E-7d) {
                    ewfVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = wkdVar2.b;
                if (z12 != ewfVar.M) {
                    ewfVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(wkdVar2.h);
                zk6 zk6Var4 = ewf.X;
                zk6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(ewfVar.O));
                if (axfVar2 != null && (z4 || ewfVar.O)) {
                    axfVar2.f();
                }
                int i9 = wkdVar2.c;
                if (i9 != ewfVar.R) {
                    ewfVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                zk6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(ewfVar.O));
                if (axfVar2 != null && (z5 || ewfVar.O)) {
                    axfVar2.a();
                }
                int i10 = wkdVar2.e;
                if (i10 != ewfVar.S) {
                    ewfVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                zk6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(ewfVar.O));
                if (axfVar2 != null && (z6 || ewfVar.O)) {
                    axfVar2.e();
                }
                if (!ef1.d(ewfVar.Q, lpdVar2)) {
                    ewfVar.Q = lpdVar2;
                }
                ewfVar.O = false;
                return;
            default:
                ewf ewfVar2 = (ewf) this.b;
                zk6 zk6Var5 = ewf.X;
                String str2 = ((kkd) this.c).a;
                if (!ef1.d(str2, ewfVar2.L)) {
                    ewfVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                ewf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(ewfVar2.N));
                axf axfVar3 = ewfVar2.H;
                if (axfVar3 != null && (z7 || ewfVar2.N)) {
                    axfVar3.d();
                }
                ewfVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                ym9 ym9Var = new ym9(b1e.class.getSimpleName(), (byte) 25);
                jgc jgcVar = new jgc((byte) 13, false);
                ((jgc) ym9Var.d).c = jgcVar;
                ym9Var.d = jgcVar;
                jgcVar.b = (f68) this.c;
                return ym9Var.toString();
            default:
                return super.toString();
        }
    }

    public b1e(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public b1e(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
