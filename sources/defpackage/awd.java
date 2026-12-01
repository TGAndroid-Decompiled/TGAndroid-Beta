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
import org.xmlpull.v1.XmlSerializer;
public final class awd implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public awd(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Throwable d;
        Exception exc;
        FileOutputStream y0;
        int i;
        Set set;
        wl5 wl5Var;
        wl5 wl5Var2;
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
                z18 z18Var = (z18) this.c;
                exd exdVar = (exd) this.b;
                if ((exdVar instanceof hud) && (d = ((hud) exdVar).d()) != null) {
                    z18Var.b(d);
                    return;
                }
                try {
                    if (exdVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = exdVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                ssd ssdVar = (ssd) z18Var.d;
                                if (intValue > 0) {
                                    byte b = z18Var.a;
                                    ri0 a = xtd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    ssdVar.F(93, b, a);
                                    ((su2) z18Var.b).accept(a);
                                    return;
                                }
                                ((Runnable) z18Var.c).run();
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
                        throw new IllegalStateException(qaf.a("Future was expected to be done: %s", exdVar));
                    }
                } catch (ExecutionException e) {
                    z18Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    z18Var.b(th2);
                    return;
                }
                break;
            case 1:
                ((o9) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = p9.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        p9.e.invoke(obj3, obj2, Boolean.FALSE);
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
                ((hq) ((fc9) this.b).b).k((Typeface) this.c);
                return;
            case 4:
                cc2 cc2Var = (cc2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    cc2Var.B((dd3) obj4);
                }
                arrayList.clear();
                cc2Var.v.remove(arrayList);
                return;
            case 5:
                ((jb1) this.b).C((kh5) this.c);
                return;
            case 6:
                p76 p76Var = (p76) this.c;
                ty2 ty2Var = p76Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        xje.a(c44.a, th4);
                    }
                    Runnable f = p76Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && ty2Var.d(p76Var)) {
                            ty2Var.c(p76Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                mx mxVar = (mx) this.c;
                Object obj5 = this.b;
                boolean z10 = mxVar.c.get();
                bed bedVar = mxVar.e;
                if (z10) {
                    if (bedVar.h == mxVar) {
                        SystemClock.uptimeMillis();
                        bedVar.h = null;
                        bedVar.a();
                    }
                } else if (bedVar.g != mxVar) {
                    if (bedVar.h == mxVar) {
                        SystemClock.uptimeMillis();
                        bedVar.h = null;
                        bedVar.a();
                    }
                } else if (!bedVar.c) {
                    SystemClock.uptimeMillis();
                    bedVar.g = null;
                    xd6 xd6Var = bedVar.a;
                    if (xd6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            xd6Var.i(obj5);
                        } else {
                            xd6Var.g(obj5);
                        }
                    }
                }
                mxVar.b = 3;
                return;
            case 8:
                ((jb1) this.c).C((v64) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                u07 u07Var = new u07(file);
                File file2 = (File) u07Var.c;
                try {
                    y0 = u07Var.y0();
                } catch (Exception e3) {
                    exc = e3;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(y0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj6 = arrayList2.get(i3);
                        i3++;
                        p4f.e(newSerializer, (kpa) obj6);
                        i2 = i2;
                    }
                    int i4 = i2;
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    y0.flush();
                    try {
                        y0.getFD().sync();
                        i = 1;
                    } catch (IOException unused2) {
                        i = i4;
                    }
                    if (i == 0) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        y0.close();
                    } catch (IOException e4) {
                        Log.e("AtomicFile", "Failed to close file output stream", e4);
                    }
                    u07.l0(file2, file);
                    return;
                } catch (Exception e5) {
                    exc = e5;
                    fileOutputStream = y0;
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
                    aw9.g("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                os osVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    osVar.putAll(p4f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(osVar.values()));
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
                        hic.g(m00.i("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                te6.j("path is empty");
                return;
            case 12:
                zt2 zt2Var = (zt2) this.b;
                ccd ccdVar = (ccd) this.c;
                c35 c35Var = ccdVar.f;
                s25 s25Var = ccdVar.a;
                acd acdVar = (acd) c35Var.s.get(ccdVar.b);
                if (acdVar != null) {
                    if (zt2Var.c()) {
                        ccdVar.e = true;
                        if (!s25Var.w()) {
                            try {
                                if (s25Var.w()) {
                                    set = s25Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                s25Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                s25Var.d("Failed to get service from broker.");
                                acdVar.l(new zt2(10, null, null), null);
                                return;
                            }
                        } else if (ccdVar.e && (wl5Var = ccdVar.c) != null) {
                            s25Var.j(wl5Var, ccdVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    acdVar.l(zt2Var, null);
                    return;
                }
                return;
            case 13:
                ocd ocdVar = (ocd) this.c;
                idd iddVar = (idd) this.b;
                zt2 zt2Var2 = iddVar.b;
                if (zt2Var2.c()) {
                    rdd rddVar = iddVar.c;
                    t1f.h(rddVar);
                    zt2 zt2Var3 = rddVar.c;
                    if (!zt2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(zt2Var3)), new Exception());
                        ocdVar.k.b(zt2Var3);
                        ocdVar.j.c();
                        return;
                    }
                    ccd ccdVar2 = ocdVar.k;
                    IBinder iBinder = rddVar.b;
                    if (iBinder == null) {
                        wl5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof wl5) {
                            wl5Var2 = (wl5) queryLocalInterface;
                        } else {
                            wl5Var2 = new k9d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = ocdVar.f;
                    ccdVar2.getClass();
                    if (wl5Var2 != 0 && set2 != null) {
                        ccdVar2.c = wl5Var2;
                        ccdVar2.d = set2;
                        if (ccdVar2.e) {
                            ccdVar2.a.j(wl5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        ccdVar2.b(new zt2(4, null, null));
                    }
                } else {
                    ocdVar.k.b(zt2Var2);
                }
                ocdVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    drd.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ri0 ri0Var = xtd.i;
                ((fi0) this.b).y(24, 7, ri0Var);
                zod zodVar = lpd.b;
                ((mi0) ((ng0) this.c).b).b(ri0Var, trd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        pxd pxdVar = (pxd) referenceQueue.remove();
                        if (pxdVar.a.remove(pxdVar)) {
                            pxdVar.clear();
                            pxdVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                hpd hpdVar = ((apd) this.b).c;
                ufd ufdVar = (ufd) this.c;
                oh6 oh6Var = hpd.H;
                vr vrVar = ufdVar.d;
                jkd jkdVar = ufdVar.f;
                vr vrVar2 = hpdVar.u;
                yrf yrfVar = hpdVar.E;
                if (!ee1.d(vrVar, vrVar2)) {
                    hpdVar.u = vrVar;
                    yrfVar.c();
                }
                double d2 = ufdVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - hpdVar.w) > 1.0E-7d) {
                    hpdVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = ufdVar.b;
                if (z11 != hpdVar.x) {
                    hpdVar.x = z11;
                    z = true;
                }
                oh6 oh6Var2 = hpd.H;
                oh6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(hpdVar.n));
                if (yrfVar != null && (z || hpdVar.n)) {
                    yrfVar.f();
                }
                Double.isNaN(ufdVar.h);
                int i6 = ufdVar.c;
                if (i6 != hpdVar.y) {
                    hpdVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                oh6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(hpdVar.n));
                if (yrfVar != null && (z2 || hpdVar.n)) {
                    yrfVar.a();
                }
                int i7 = ufdVar.e;
                if (i7 != hpdVar.z) {
                    hpdVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                oh6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(hpdVar.n));
                if (yrfVar != null && (z3 || hpdVar.n)) {
                    yrfVar.e();
                }
                if (!ee1.d(hpdVar.A, jkdVar)) {
                    hpdVar.A = jkdVar;
                }
                hpdVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (vj7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new vj7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                dk7 dk7Var = (dk7) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = dk7Var.b.decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                t1f.k(z8);
                if (decrementAndGet == 0) {
                    dk7Var.c();
                    dk7Var.c.set(false);
                }
                jmf.a.clear();
                fof.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                y7e y7eVar = (y7e) this.c;
                ((nfe) this.b).getClass();
                try {
                    y7eVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(y7eVar.c);
                    int i8 = hrd.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    y7eVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                crf crfVar = (crf) this.b;
                ufd ufdVar2 = (ufd) this.c;
                oh6 oh6Var3 = crf.X;
                vr vrVar3 = ufdVar2.d;
                jkd jkdVar2 = ufdVar2.f;
                vr vrVar4 = crfVar.F;
                yrf yrfVar2 = crfVar.H;
                if (!ee1.d(vrVar3, vrVar4)) {
                    crfVar.F = vrVar3;
                    yrfVar2.c();
                }
                double d3 = ufdVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - crfVar.P) > 1.0E-7d) {
                    crfVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = ufdVar2.b;
                if (z12 != crfVar.M) {
                    crfVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(ufdVar2.h);
                oh6 oh6Var4 = crf.X;
                oh6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(crfVar.O));
                if (yrfVar2 != null && (z4 || crfVar.O)) {
                    yrfVar2.f();
                }
                int i9 = ufdVar2.c;
                if (i9 != crfVar.R) {
                    crfVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                oh6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(crfVar.O));
                if (yrfVar2 != null && (z5 || crfVar.O)) {
                    yrfVar2.a();
                }
                int i10 = ufdVar2.e;
                if (i10 != crfVar.S) {
                    crfVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                oh6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(crfVar.O));
                if (yrfVar2 != null && (z6 || crfVar.O)) {
                    yrfVar2.e();
                }
                if (!ee1.d(crfVar.Q, jkdVar2)) {
                    crfVar.Q = jkdVar2;
                }
                crfVar.O = false;
                return;
            default:
                crf crfVar2 = (crf) this.b;
                oh6 oh6Var5 = crf.X;
                String str2 = ((ifd) this.c).a;
                if (!ee1.d(str2, crfVar2.L)) {
                    crfVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                crf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(crfVar2.N));
                yrf yrfVar3 = crfVar2.H;
                if (yrfVar3 != null && (z7 || crfVar2.N)) {
                    yrfVar3.d();
                }
                crfVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                ds9 ds9Var = new ds9(awd.class.getSimpleName(), (byte) 23);
                thb thbVar = new thb((byte) 14, false);
                ((thb) ds9Var.d).c = thbVar;
                ds9Var.d = thbVar;
                thbVar.b = (z18) this.c;
                return ds9Var.toString();
            default:
                return super.toString();
        }
    }

    public awd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public awd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
