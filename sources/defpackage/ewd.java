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
public final class ewd implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public ewd(Object obj, Parcelable parcelable, Object obj2, byte b) {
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
                d28 d28Var = (d28) this.c;
                ixd ixdVar = (ixd) this.b;
                if ((ixdVar instanceof lud) && (d = ((lud) ixdVar).d()) != null) {
                    d28Var.b(d);
                    return;
                }
                try {
                    if (ixdVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = ixdVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                wsd wsdVar = (wsd) d28Var.d;
                                if (intValue > 0) {
                                    byte b = d28Var.a;
                                    ri0 a = bud.a(num.intValue(), "Billing override value was set by a license tester.");
                                    wsdVar.F(93, b, a);
                                    ((su2) d28Var.b).accept(a);
                                    return;
                                }
                                ((Runnable) d28Var.c).run();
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
                        throw new IllegalStateException(uaf.a("Future was expected to be done: %s", ixdVar));
                    }
                } catch (ExecutionException e) {
                    d28Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    d28Var.b(th2);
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
                ((hq) ((jc9) this.b).b).k((Typeface) this.c);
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
                        bke.a(c44.a, th4);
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
                fed fedVar = mxVar.e;
                if (z10) {
                    if (fedVar.h == mxVar) {
                        SystemClock.uptimeMillis();
                        fedVar.h = null;
                        fedVar.a();
                    }
                } else if (fedVar.g != mxVar) {
                    if (fedVar.h == mxVar) {
                        SystemClock.uptimeMillis();
                        fedVar.h = null;
                        fedVar.a();
                    }
                } else if (!fedVar.c) {
                    SystemClock.uptimeMillis();
                    fedVar.g = null;
                    xd6 xd6Var = fedVar.a;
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
                        t4f.e(newSerializer, (opa) obj6);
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
                    ew9.g("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                os osVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    osVar.putAll(t4f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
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
                        nic.g(m00.i("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                te6.i("path is empty");
                return;
            case 12:
                zt2 zt2Var = (zt2) this.b;
                gcd gcdVar = (gcd) this.c;
                c35 c35Var = gcdVar.f;
                s25 s25Var = gcdVar.a;
                ecd ecdVar = (ecd) c35Var.s.get(gcdVar.b);
                if (ecdVar != null) {
                    if (zt2Var.c()) {
                        gcdVar.e = true;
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
                                ecdVar.l(new zt2(10, null, null), null);
                                return;
                            }
                        } else if (gcdVar.e && (wl5Var = gcdVar.c) != null) {
                            s25Var.j(wl5Var, gcdVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    ecdVar.l(zt2Var, null);
                    return;
                }
                return;
            case 13:
                scd scdVar = (scd) this.c;
                mdd mddVar = (mdd) this.b;
                zt2 zt2Var2 = mddVar.b;
                if (zt2Var2.c()) {
                    vdd vddVar = mddVar.c;
                    x1f.h(vddVar);
                    zt2 zt2Var3 = vddVar.c;
                    if (!zt2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(zt2Var3)), new Exception());
                        scdVar.k.b(zt2Var3);
                        scdVar.j.c();
                        return;
                    }
                    gcd gcdVar2 = scdVar.k;
                    IBinder iBinder = vddVar.b;
                    if (iBinder == null) {
                        wl5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof wl5) {
                            wl5Var2 = (wl5) queryLocalInterface;
                        } else {
                            wl5Var2 = new o9d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = scdVar.f;
                    gcdVar2.getClass();
                    if (wl5Var2 != 0 && set2 != null) {
                        gcdVar2.c = wl5Var2;
                        gcdVar2.d = set2;
                        if (gcdVar2.e) {
                            gcdVar2.a.j(wl5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        gcdVar2.b(new zt2(4, null, null));
                    }
                } else {
                    scdVar.k.b(zt2Var2);
                }
                scdVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    hrd.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ri0 ri0Var = bud.i;
                ((fi0) this.b).y(24, 7, ri0Var);
                dpd dpdVar = ppd.b;
                ((mi0) ((ng0) this.c).b).f(ri0Var, xrd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        txd txdVar = (txd) referenceQueue.remove();
                        if (txdVar.a.remove(txdVar)) {
                            txdVar.clear();
                            txdVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                lpd lpdVar = ((epd) this.b).c;
                yfd yfdVar = (yfd) this.c;
                oh6 oh6Var = lpd.H;
                vr vrVar = yfdVar.d;
                nkd nkdVar = yfdVar.f;
                vr vrVar2 = lpdVar.u;
                csf csfVar = lpdVar.E;
                if (!ee1.d(vrVar, vrVar2)) {
                    lpdVar.u = vrVar;
                    csfVar.c();
                }
                double d2 = yfdVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - lpdVar.w) > 1.0E-7d) {
                    lpdVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = yfdVar.b;
                if (z11 != lpdVar.x) {
                    lpdVar.x = z11;
                    z = true;
                }
                oh6 oh6Var2 = lpd.H;
                oh6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(lpdVar.n));
                if (csfVar != null && (z || lpdVar.n)) {
                    csfVar.f();
                }
                Double.isNaN(yfdVar.h);
                int i6 = yfdVar.c;
                if (i6 != lpdVar.y) {
                    lpdVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                oh6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(lpdVar.n));
                if (csfVar != null && (z2 || lpdVar.n)) {
                    csfVar.a();
                }
                int i7 = yfdVar.e;
                if (i7 != lpdVar.z) {
                    lpdVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                oh6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(lpdVar.n));
                if (csfVar != null && (z3 || lpdVar.n)) {
                    csfVar.e();
                }
                if (!ee1.d(lpdVar.A, nkdVar)) {
                    lpdVar.A = nkdVar;
                }
                lpdVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (wj7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new wj7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                ek7 ek7Var = (ek7) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ek7Var.b.decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                x1f.k(z8);
                if (decrementAndGet == 0) {
                    ek7Var.c();
                    ek7Var.c.set(false);
                }
                nmf.a.clear();
                jof.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                c8e c8eVar = (c8e) this.c;
                ((rfe) this.b).getClass();
                try {
                    c8eVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(c8eVar.c);
                    int i8 = lrd.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    c8eVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                grf grfVar = (grf) this.b;
                yfd yfdVar2 = (yfd) this.c;
                oh6 oh6Var3 = grf.X;
                vr vrVar3 = yfdVar2.d;
                nkd nkdVar2 = yfdVar2.f;
                vr vrVar4 = grfVar.F;
                csf csfVar2 = grfVar.H;
                if (!ee1.d(vrVar3, vrVar4)) {
                    grfVar.F = vrVar3;
                    csfVar2.c();
                }
                double d3 = yfdVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - grfVar.P) > 1.0E-7d) {
                    grfVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = yfdVar2.b;
                if (z12 != grfVar.M) {
                    grfVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(yfdVar2.h);
                oh6 oh6Var4 = grf.X;
                oh6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(grfVar.O));
                if (csfVar2 != null && (z4 || grfVar.O)) {
                    csfVar2.f();
                }
                int i9 = yfdVar2.c;
                if (i9 != grfVar.R) {
                    grfVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                oh6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(grfVar.O));
                if (csfVar2 != null && (z5 || grfVar.O)) {
                    csfVar2.a();
                }
                int i10 = yfdVar2.e;
                if (i10 != grfVar.S) {
                    grfVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                oh6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(grfVar.O));
                if (csfVar2 != null && (z6 || grfVar.O)) {
                    csfVar2.e();
                }
                if (!ee1.d(grfVar.Q, nkdVar2)) {
                    grfVar.Q = nkdVar2;
                }
                grfVar.O = false;
                return;
            default:
                grf grfVar2 = (grf) this.b;
                oh6 oh6Var5 = grf.X;
                String str2 = ((mfd) this.c).a;
                if (!ee1.d(str2, grfVar2.L)) {
                    grfVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                grf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(grfVar2.N));
                csf csfVar3 = grfVar2.H;
                if (csfVar3 != null && (z7 || grfVar2.N)) {
                    csfVar3.d();
                }
                grfVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                is9 is9Var = new is9(ewd.class.getSimpleName(), (byte) 23);
                xhb xhbVar = new xhb((byte) 14, false);
                ((xhb) is9Var.d).c = xhbVar;
                is9Var.d = xhbVar;
                xhbVar.b = (d28) this.c;
                return is9Var.toString();
            default:
                return super.toString();
        }
    }

    public ewd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ewd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
