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
public final class p1e implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public p1e(Object obj, Parcelable parcelable, Object obj2, byte b) {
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
        ip5 ip5Var;
        ip5 ip5Var2;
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
                l68 l68Var = (l68) this.c;
                u2e u2eVar = (u2e) this.b;
                if ((u2eVar instanceof wzd) && (d = ((wzd) u2eVar).d()) != null) {
                    l68Var.b(d);
                    return;
                }
                try {
                    if (u2eVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = u2eVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                hyd hydVar = (hyd) l68Var.e;
                                if (intValue > 0) {
                                    byte b = l68Var.b;
                                    qj0 a = mzd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    hydVar.F(93, b, a);
                                    ((fw2) l68Var.c).accept(a);
                                    return;
                                }
                                ((Runnable) l68Var.d).run();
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
                        throw new IllegalStateException(kgf.a("Future was expected to be done: %s", u2eVar));
                    }
                } catch (ExecutionException e) {
                    l68Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    l68Var.b(th2);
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
                ((ir) ((c09) this.b).b).k((Typeface) this.c);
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
                ((jc1) this.b).C((xk5) this.c);
                return;
            case 6:
                fb6 fb6Var = (fb6) this.c;
                g03 g03Var = fb6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        upe.a(v54.a, th4);
                    }
                    Runnable f = fb6Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && g03Var.d(fb6Var)) {
                            g03Var.c(fb6Var, this);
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
                rjd rjdVar = lyVar.e;
                if (z10) {
                    if (rjdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        rjdVar.h = null;
                        rjdVar.a();
                    }
                } else if (rjdVar.g != lyVar) {
                    if (rjdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        rjdVar.h = null;
                        rjdVar.a();
                    }
                } else if (!rjdVar.c) {
                    SystemClock.uptimeMillis();
                    rjdVar.g = null;
                    nh6 nh6Var = rjdVar.a;
                    if (nh6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            nh6Var.i(obj5);
                        } else {
                            nh6Var.g(obj5);
                        }
                    }
                }
                lyVar.b = 3;
                return;
            case 8:
                ((jc1) this.c).C((o84) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                y37 y37Var = new y37(file);
                File file2 = (File) y37Var.c;
                try {
                    t0 = y37Var.t0();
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
                        jaf.e(newSerializer, (aua) obj6);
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
                    y37.i0(file2, file);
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
                    jy9.d("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                pt ptVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    ptVar.putAll(jaf.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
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
                        rfc.h(o40.j("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                ji6.j("path is empty");
                return;
            case 12:
                mv2 mv2Var = (mv2) this.b;
                qhd qhdVar = (qhd) this.c;
                l65 l65Var = qhdVar.f;
                b65 b65Var = qhdVar.a;
                ohd ohdVar = (ohd) l65Var.s.get(qhdVar.b);
                if (ohdVar != null) {
                    if (mv2Var.c()) {
                        qhdVar.e = true;
                        if (!b65Var.w()) {
                            try {
                                if (b65Var.w()) {
                                    set = b65Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                b65Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                b65Var.d("Failed to get service from broker.");
                                ohdVar.l(new mv2(10, null, null), null);
                                return;
                            }
                        } else if (qhdVar.e && (ip5Var = qhdVar.c) != null) {
                            b65Var.j(ip5Var, qhdVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    ohdVar.l(mv2Var, null);
                    return;
                }
                return;
            case 13:
                cid cidVar = (cid) this.c;
                wid widVar = (wid) this.b;
                mv2 mv2Var2 = widVar.b;
                if (mv2Var2.c()) {
                    hjd hjdVar = widVar.c;
                    n7f.h(hjdVar);
                    mv2 mv2Var3 = hjdVar.c;
                    if (!mv2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(mv2Var3)), new Exception());
                        cidVar.k.b(mv2Var3);
                        cidVar.j.c();
                        return;
                    }
                    qhd qhdVar2 = cidVar.k;
                    IBinder iBinder = hjdVar.b;
                    if (iBinder == null) {
                        ip5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof ip5) {
                            ip5Var2 = (ip5) queryLocalInterface;
                        } else {
                            ip5Var2 = new yed(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = cidVar.f;
                    qhdVar2.getClass();
                    if (ip5Var2 != 0 && set2 != null) {
                        qhdVar2.c = ip5Var2;
                        qhdVar2.d = set2;
                        if (qhdVar2.e) {
                            qhdVar2.a.j(ip5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        qhdVar2.b(new mv2(4, null, null));
                    }
                } else {
                    cidVar.k.b(mv2Var2);
                }
                cidVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    swd.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                qj0 qj0Var = mzd.i;
                ((ej0) this.b).y(24, 7, qj0Var);
                oud oudVar = avd.b;
                ((lj0) ((mh0) this.c).b).b(qj0Var, ixd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        e3e e3eVar = (e3e) referenceQueue.remove();
                        if (e3eVar.a.remove(e3eVar)) {
                            e3eVar.clear();
                            e3eVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                wud wudVar = ((pud) this.b).c;
                jld jldVar = (jld) this.c;
                el6 el6Var = wud.H;
                vs vsVar = jldVar.d;
                zpd zpdVar = jldVar.f;
                vs vsVar2 = wudVar.u;
                oxf oxfVar = wudVar.E;
                if (!ef1.d(vsVar, vsVar2)) {
                    wudVar.u = vsVar;
                    oxfVar.c();
                }
                double d2 = jldVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - wudVar.w) > 1.0E-7d) {
                    wudVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = jldVar.b;
                if (z11 != wudVar.x) {
                    wudVar.x = z11;
                    z = true;
                }
                el6 el6Var2 = wud.H;
                el6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(wudVar.n));
                if (oxfVar != null && (z || wudVar.n)) {
                    oxfVar.f();
                }
                Double.isNaN(jldVar.h);
                int i6 = jldVar.c;
                if (i6 != wudVar.y) {
                    wudVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                el6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(wudVar.n));
                if (oxfVar != null && (z2 || wudVar.n)) {
                    oxfVar.a();
                }
                int i7 = jldVar.e;
                if (i7 != wudVar.z) {
                    wudVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                el6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(wudVar.n));
                if (oxfVar != null && (z3 || wudVar.n)) {
                    oxfVar.e();
                }
                if (!ef1.d(wudVar.A, zpdVar)) {
                    wudVar.A = zpdVar;
                }
                wudVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (dn7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new dn7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                kt2 kt2Var = (kt2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) kt2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                n7f.k(z8);
                if (decrementAndGet == 0) {
                    kt2Var.e();
                    ((AtomicBoolean) kt2Var.c).set(false);
                }
                zrf.a.clear();
                vtf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                nde ndeVar = (nde) this.c;
                ((cle) this.b).getClass();
                try {
                    ndeVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(ndeVar.c);
                    int i8 = wwd.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    ndeVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                swf swfVar = (swf) this.b;
                jld jldVar2 = (jld) this.c;
                el6 el6Var3 = swf.X;
                vs vsVar3 = jldVar2.d;
                zpd zpdVar2 = jldVar2.f;
                vs vsVar4 = swfVar.F;
                oxf oxfVar2 = swfVar.H;
                if (!ef1.d(vsVar3, vsVar4)) {
                    swfVar.F = vsVar3;
                    oxfVar2.c();
                }
                double d3 = jldVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - swfVar.P) > 1.0E-7d) {
                    swfVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = jldVar2.b;
                if (z12 != swfVar.M) {
                    swfVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(jldVar2.h);
                el6 el6Var4 = swf.X;
                el6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(swfVar.O));
                if (oxfVar2 != null && (z4 || swfVar.O)) {
                    oxfVar2.f();
                }
                int i9 = jldVar2.c;
                if (i9 != swfVar.R) {
                    swfVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                el6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(swfVar.O));
                if (oxfVar2 != null && (z5 || swfVar.O)) {
                    oxfVar2.a();
                }
                int i10 = jldVar2.e;
                if (i10 != swfVar.S) {
                    swfVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                el6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(swfVar.O));
                if (oxfVar2 != null && (z6 || swfVar.O)) {
                    oxfVar2.e();
                }
                if (!ef1.d(swfVar.Q, zpdVar2)) {
                    swfVar.Q = zpdVar2;
                }
                swfVar.O = false;
                return;
            default:
                swf swfVar2 = (swf) this.b;
                el6 el6Var5 = swf.X;
                String str2 = ((xkd) this.c).a;
                if (!ef1.d(str2, swfVar2.L)) {
                    swfVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                swf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(swfVar2.N));
                oxf oxfVar3 = swfVar2.H;
                if (oxfVar3 != null && (z7 || swfVar2.N)) {
                    oxfVar3.d();
                }
                swfVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                en9 en9Var = new en9(p1e.class.getSimpleName(), (byte) 25);
                hza hzaVar = new hza((byte) 15, false);
                ((hza) en9Var.d).c = hzaVar;
                en9Var.d = hzaVar;
                hzaVar.b = (l68) this.c;
                return en9Var.toString();
            default:
                return super.toString();
        }
    }

    public p1e(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public p1e(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
