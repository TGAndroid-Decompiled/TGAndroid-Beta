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
public final class jzd implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public jzd(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Throwable d;
        Exception exc;
        FileOutputStream w0;
        int i;
        Set set;
        io5 io5Var;
        io5 io5Var2;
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
                e58 e58Var = (e58) this.c;
                n0e n0eVar = (n0e) this.b;
                if ((n0eVar instanceof qxd) && (d = ((qxd) n0eVar).d()) != null) {
                    e58Var.b(d);
                    return;
                }
                try {
                    if (n0eVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = n0eVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                bwd bwdVar = (bwd) e58Var.e;
                                if (intValue > 0) {
                                    byte b = e58Var.b;
                                    qj0 a = gxd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    bwdVar.F(93, b, a);
                                    ((tv2) e58Var.c).accept(a);
                                    return;
                                }
                                ((Runnable) e58Var.d).run();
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
                        throw new IllegalStateException(cef.a("Future was expected to be done: %s", n0eVar));
                    }
                } catch (ExecutionException e) {
                    e58Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    e58Var.b(th2);
                    return;
                }
                break;
            case 1:
                ((q9) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = r9.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        r9.e.invoke(obj3, obj2, Boolean.FALSE);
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
                ((hr) ((q79) this.b).b).k((Typeface) this.c);
                return;
            case 4:
                xc2 xc2Var = (xc2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    xc2Var.B((fe3) obj4);
                }
                arrayList.clear();
                xc2Var.v.remove(arrayList);
                return;
            case 5:
                ((gc1) this.b).C((xj5) this.c);
                return;
            case 6:
                ea6 ea6Var = (ea6) this.c;
                tz2 tz2Var = ea6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        fne.a(e54.a, th4);
                    }
                    Runnable f = ea6Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && tz2Var.d(ea6Var)) {
                            tz2Var.c(ea6Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                ky kyVar = (ky) this.c;
                Object obj5 = this.b;
                boolean z10 = kyVar.c.get();
                khd khdVar = kyVar.e;
                if (z10) {
                    if (khdVar.h == kyVar) {
                        SystemClock.uptimeMillis();
                        khdVar.h = null;
                        khdVar.a();
                    }
                } else if (khdVar.g != kyVar) {
                    if (khdVar.h == kyVar) {
                        SystemClock.uptimeMillis();
                        khdVar.h = null;
                        khdVar.a();
                    }
                } else if (!khdVar.c) {
                    SystemClock.uptimeMillis();
                    khdVar.g = null;
                    mg6 mg6Var = khdVar.a;
                    if (mg6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            mg6Var.i(obj5);
                        } else {
                            mg6Var.g(obj5);
                        }
                    }
                }
                kyVar.b = 3;
                return;
            case 8:
                ((gc1) this.c).C((x74) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                x27 x27Var = new x27(file);
                File file2 = (File) x27Var.c;
                try {
                    w0 = x27Var.w0();
                } catch (Exception e3) {
                    exc = e3;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(w0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj6 = arrayList2.get(i3);
                        i3++;
                        b8f.e(newSerializer, (lsa) obj6);
                        i2 = i2;
                    }
                    int i4 = i2;
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    w0.flush();
                    try {
                        w0.getFD().sync();
                        i = 1;
                    } catch (IOException unused2) {
                        i = i4;
                    }
                    if (i == 0) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        w0.close();
                    } catch (IOException e4) {
                        Log.e("AtomicFile", "Failed to close file output stream", e4);
                    }
                    x27.k0(file2, file);
                    return;
                } catch (Exception e5) {
                    exc = e5;
                    fileOutputStream = w0;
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
                    xw9.f("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                ot otVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    otVar.putAll(b8f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(otVar.values()));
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
                        odc.g(j10.i("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                ih6.i("path is empty");
                return;
            case 12:
                av2 av2Var = (av2) this.b;
                lfd lfdVar = (lfd) this.c;
                q55 q55Var = lfdVar.f;
                h55 h55Var = lfdVar.a;
                jfd jfdVar = (jfd) q55Var.s.get(lfdVar.b);
                if (jfdVar != null) {
                    if (av2Var.c()) {
                        lfdVar.e = true;
                        if (!h55Var.w()) {
                            try {
                                if (h55Var.w()) {
                                    set = h55Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                h55Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                h55Var.d("Failed to get service from broker.");
                                jfdVar.l(new av2(10, null, null), null);
                                return;
                            }
                        } else if (lfdVar.e && (io5Var = lfdVar.c) != null) {
                            h55Var.j(io5Var, lfdVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    jfdVar.l(av2Var, null);
                    return;
                }
                return;
            case 13:
                xfd xfdVar = (xfd) this.c;
                rgd rgdVar = (rgd) this.b;
                av2 av2Var2 = rgdVar.b;
                if (av2Var2.c()) {
                    ahd ahdVar = rgdVar.c;
                    f5f.h(ahdVar);
                    av2 av2Var3 = ahdVar.c;
                    if (!av2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(av2Var3)), new Exception());
                        xfdVar.k.b(av2Var3);
                        xfdVar.j.c();
                        return;
                    }
                    lfd lfdVar2 = xfdVar.k;
                    IBinder iBinder = ahdVar.b;
                    if (iBinder == null) {
                        io5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof io5) {
                            io5Var2 = (io5) queryLocalInterface;
                        } else {
                            io5Var2 = new tcd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = xfdVar.f;
                    lfdVar2.getClass();
                    if (io5Var2 != 0 && set2 != null) {
                        lfdVar2.c = io5Var2;
                        lfdVar2.d = set2;
                        if (lfdVar2.e) {
                            lfdVar2.a.j(io5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        lfdVar2.b(new av2(4, null, null));
                    }
                } else {
                    xfdVar.k.b(av2Var2);
                }
                xfdVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    nud.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                qj0 qj0Var = gxd.i;
                ((ej0) this.b).y(24, 7, qj0Var);
                jsd jsdVar = vsd.b;
                ((lj0) ((mh0) this.c).b).b(qj0Var, dvd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        y0e y0eVar = (y0e) referenceQueue.remove();
                        if (y0eVar.a.remove(y0eVar)) {
                            y0eVar.clear();
                            y0eVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                rsd rsdVar = ((ksd) this.b).c;
                cjd cjdVar = (cjd) this.c;
                dk6 dk6Var = rsd.H;
                us usVar = cjdVar.d;
                tnd tndVar = cjdVar.f;
                us usVar2 = rsdVar.u;
                ivf ivfVar = rsdVar.E;
                if (!af1.d(usVar, usVar2)) {
                    rsdVar.u = usVar;
                    ivfVar.c();
                }
                double d2 = cjdVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - rsdVar.w) > 1.0E-7d) {
                    rsdVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = cjdVar.b;
                if (z11 != rsdVar.x) {
                    rsdVar.x = z11;
                    z = true;
                }
                dk6 dk6Var2 = rsd.H;
                dk6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(rsdVar.n));
                if (ivfVar != null && (z || rsdVar.n)) {
                    ivfVar.f();
                }
                Double.isNaN(cjdVar.h);
                int i6 = cjdVar.c;
                if (i6 != rsdVar.y) {
                    rsdVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                dk6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(rsdVar.n));
                if (ivfVar != null && (z2 || rsdVar.n)) {
                    ivfVar.a();
                }
                int i7 = cjdVar.e;
                if (i7 != rsdVar.z) {
                    rsdVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                dk6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(rsdVar.n));
                if (ivfVar != null && (z3 || rsdVar.n)) {
                    ivfVar.e();
                }
                if (!af1.d(rsdVar.A, tndVar)) {
                    rsdVar.A = tndVar;
                }
                rsdVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (am7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new am7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                ys2 ys2Var = (ys2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) ys2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                f5f.k(z8);
                if (decrementAndGet == 0) {
                    ys2Var.e();
                    ((AtomicBoolean) ys2Var.c).set(false);
                }
                spf.a.clear();
                orf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                hbe hbeVar = (hbe) this.c;
                ((wie) this.b).getClass();
                try {
                    hbeVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(hbeVar.c);
                    int i8 = rud.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    hbeVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                luf lufVar = (luf) this.b;
                cjd cjdVar2 = (cjd) this.c;
                dk6 dk6Var3 = luf.X;
                us usVar3 = cjdVar2.d;
                tnd tndVar2 = cjdVar2.f;
                us usVar4 = lufVar.F;
                ivf ivfVar2 = lufVar.H;
                if (!af1.d(usVar3, usVar4)) {
                    lufVar.F = usVar3;
                    ivfVar2.c();
                }
                double d3 = cjdVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - lufVar.P) > 1.0E-7d) {
                    lufVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = cjdVar2.b;
                if (z12 != lufVar.M) {
                    lufVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(cjdVar2.h);
                dk6 dk6Var4 = luf.X;
                dk6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(lufVar.O));
                if (ivfVar2 != null && (z4 || lufVar.O)) {
                    ivfVar2.f();
                }
                int i9 = cjdVar2.c;
                if (i9 != lufVar.R) {
                    lufVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                dk6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(lufVar.O));
                if (ivfVar2 != null && (z5 || lufVar.O)) {
                    ivfVar2.a();
                }
                int i10 = cjdVar2.e;
                if (i10 != lufVar.S) {
                    lufVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                dk6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(lufVar.O));
                if (ivfVar2 != null && (z6 || lufVar.O)) {
                    ivfVar2.e();
                }
                if (!af1.d(lufVar.Q, tndVar2)) {
                    lufVar.Q = tndVar2;
                }
                lufVar.O = false;
                return;
            default:
                luf lufVar2 = (luf) this.b;
                dk6 dk6Var5 = luf.X;
                String str2 = ((qid) this.c).a;
                if (!af1.d(str2, lufVar2.L)) {
                    lufVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                luf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(lufVar2.N));
                ivf ivfVar3 = lufVar2.H;
                if (ivfVar3 != null && (z7 || lufVar2.N)) {
                    ivfVar3.d();
                }
                lufVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                op9 op9Var = new op9(jzd.class.getSimpleName(), (byte) 24);
                sxa sxaVar = new sxa((byte) 15, false);
                ((sxa) op9Var.d).c = sxaVar;
                op9Var.d = sxaVar;
                sxaVar.b = (e58) this.c;
                return op9Var.toString();
            default:
                return super.toString();
        }
    }

    public jzd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public jzd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
