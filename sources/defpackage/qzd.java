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
public final class qzd implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public qzd(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Throwable d;
        Exception exc;
        FileOutputStream A0;
        int i;
        Set set;
        jo5 jo5Var;
        jo5 jo5Var2;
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
                p58 p58Var = (p58) this.c;
                u0e u0eVar = (u0e) this.b;
                if ((u0eVar instanceof xxd) && (d = ((xxd) u0eVar).d()) != null) {
                    p58Var.b(d);
                    return;
                }
                try {
                    if (u0eVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = u0eVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                iwd iwdVar = (iwd) p58Var.e;
                                if (intValue > 0) {
                                    byte b = p58Var.b;
                                    pj0 a = nxd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    iwdVar.F(93, b, a);
                                    ((vv2) p58Var.c).accept(a);
                                    return;
                                }
                                ((Runnable) p58Var.d).run();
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
                        throw new IllegalStateException(kef.a("Future was expected to be done: %s", u0eVar));
                    }
                } catch (ExecutionException e) {
                    p58Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    p58Var.b(th2);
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
                ((hr) ((sm9) this.b).b).k((Typeface) this.c);
                return;
            case 4:
                zc2 zc2Var = (zc2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    zc2Var.B((he3) obj4);
                }
                arrayList.clear();
                zc2Var.v.remove(arrayList);
                return;
            case 5:
                ((gc1) this.b).C((yj5) this.c);
                return;
            case 6:
                ga6 ga6Var = (ga6) this.c;
                wz2 wz2Var = ga6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        nne.a(g54.a, th4);
                    }
                    Runnable f = ga6Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && wz2Var.d(ga6Var)) {
                            wz2Var.c(ga6Var, this);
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
                shd shdVar = lyVar.e;
                if (z10) {
                    if (shdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        shdVar.h = null;
                        shdVar.a();
                    }
                } else if (shdVar.g != lyVar) {
                    if (shdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        shdVar.h = null;
                        shdVar.a();
                    }
                } else if (!shdVar.c) {
                    SystemClock.uptimeMillis();
                    shdVar.g = null;
                    ng6 ng6Var = shdVar.a;
                    if (ng6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            ng6Var.i(obj5);
                        } else {
                            ng6Var.g(obj5);
                        }
                    }
                }
                lyVar.b = 3;
                return;
            case 8:
                ((gc1) this.c).C((y74) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                j37 j37Var = new j37(file);
                File file2 = (File) j37Var.c;
                try {
                    A0 = j37Var.A0();
                } catch (Exception e3) {
                    exc = e3;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(A0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj6 = arrayList2.get(i3);
                        i3++;
                        k8f.e(newSerializer, (tsa) obj6);
                        i2 = i2;
                    }
                    int i4 = i2;
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    A0.flush();
                    try {
                        A0.getFD().sync();
                        i = 1;
                    } catch (IOException unused2) {
                        i = i4;
                    }
                    if (i == 0) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        A0.close();
                    } catch (IOException e4) {
                        Log.e("AtomicFile", "Failed to close file output stream", e4);
                    }
                    j37.n0(file2, file);
                    return;
                } catch (Exception e5) {
                    exc = e5;
                    fileOutputStream = A0;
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
                    gx9.i("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                ot otVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    otVar.putAll(k8f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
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
                        ffc.g(k10.i("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                jh6.j("path is empty");
                return;
            case 12:
                bv2 bv2Var = (bv2) this.b;
                sfd sfdVar = (sfd) this.c;
                q55 q55Var = sfdVar.f;
                h55 h55Var = sfdVar.a;
                qfd qfdVar = (qfd) q55Var.s.get(sfdVar.b);
                if (qfdVar != null) {
                    if (bv2Var.c()) {
                        sfdVar.e = true;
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
                                qfdVar.l(new bv2(10, null, null), null);
                                return;
                            }
                        } else if (sfdVar.e && (jo5Var = sfdVar.c) != null) {
                            h55Var.j(jo5Var, sfdVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    qfdVar.l(bv2Var, null);
                    return;
                }
                return;
            case 13:
                egd egdVar = (egd) this.c;
                ygd ygdVar = (ygd) this.b;
                bv2 bv2Var2 = ygdVar.b;
                if (bv2Var2.c()) {
                    ihd ihdVar = ygdVar.c;
                    o5f.h(ihdVar);
                    bv2 bv2Var3 = ihdVar.c;
                    if (!bv2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(bv2Var3)), new Exception());
                        egdVar.k.b(bv2Var3);
                        egdVar.j.c();
                        return;
                    }
                    sfd sfdVar2 = egdVar.k;
                    IBinder iBinder = ihdVar.b;
                    if (iBinder == null) {
                        jo5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof jo5) {
                            jo5Var2 = (jo5) queryLocalInterface;
                        } else {
                            jo5Var2 = new add(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = egdVar.f;
                    sfdVar2.getClass();
                    if (jo5Var2 != 0 && set2 != null) {
                        sfdVar2.c = jo5Var2;
                        sfdVar2.d = set2;
                        if (sfdVar2.e) {
                            sfdVar2.a.j(jo5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        sfdVar2.b(new bv2(4, null, null));
                    }
                } else {
                    egdVar.k.b(bv2Var2);
                }
                egdVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    tud.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                pj0 pj0Var = nxd.i;
                ((dj0) this.b).y(24, 7, pj0Var);
                psd psdVar = btd.b;
                ((kj0) ((lh0) this.c).b).b(pj0Var, jvd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        f1e f1eVar = (f1e) referenceQueue.remove();
                        if (f1eVar.a.remove(f1eVar)) {
                            f1eVar.clear();
                            f1eVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                xsd xsdVar = ((qsd) this.b).c;
                kjd kjdVar = (kjd) this.c;
                ek6 ek6Var = xsd.H;
                us usVar = kjdVar.d;
                aod aodVar = kjdVar.f;
                us usVar2 = xsdVar.u;
                qvf qvfVar = xsdVar.E;
                if (!bf1.d(usVar, usVar2)) {
                    xsdVar.u = usVar;
                    qvfVar.c();
                }
                double d2 = kjdVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - xsdVar.w) > 1.0E-7d) {
                    xsdVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = kjdVar.b;
                if (z11 != xsdVar.x) {
                    xsdVar.x = z11;
                    z = true;
                }
                ek6 ek6Var2 = xsd.H;
                ek6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(xsdVar.n));
                if (qvfVar != null && (z || xsdVar.n)) {
                    qvfVar.f();
                }
                Double.isNaN(kjdVar.h);
                int i6 = kjdVar.c;
                if (i6 != xsdVar.y) {
                    xsdVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                ek6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(xsdVar.n));
                if (qvfVar != null && (z2 || xsdVar.n)) {
                    qvfVar.a();
                }
                int i7 = kjdVar.e;
                if (i7 != xsdVar.z) {
                    xsdVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                ek6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(xsdVar.n));
                if (qvfVar != null && (z3 || xsdVar.n)) {
                    qvfVar.e();
                }
                if (!bf1.d(xsdVar.A, aodVar)) {
                    xsdVar.A = aodVar;
                }
                xsdVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (nm7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new nm7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                zs2 zs2Var = (zs2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) zs2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                o5f.k(z8);
                if (decrementAndGet == 0) {
                    zs2Var.e();
                    ((AtomicBoolean) zs2Var.c).set(false);
                }
                aqf.a.clear();
                wrf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                obe obeVar = (obe) this.c;
                ((dje) this.b).getClass();
                try {
                    obeVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(obeVar.c);
                    int i8 = xud.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    obeVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                tuf tufVar = (tuf) this.b;
                kjd kjdVar2 = (kjd) this.c;
                ek6 ek6Var3 = tuf.X;
                us usVar3 = kjdVar2.d;
                aod aodVar2 = kjdVar2.f;
                us usVar4 = tufVar.F;
                qvf qvfVar2 = tufVar.H;
                if (!bf1.d(usVar3, usVar4)) {
                    tufVar.F = usVar3;
                    qvfVar2.c();
                }
                double d3 = kjdVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - tufVar.P) > 1.0E-7d) {
                    tufVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = kjdVar2.b;
                if (z12 != tufVar.M) {
                    tufVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(kjdVar2.h);
                ek6 ek6Var4 = tuf.X;
                ek6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(tufVar.O));
                if (qvfVar2 != null && (z4 || tufVar.O)) {
                    qvfVar2.f();
                }
                int i9 = kjdVar2.c;
                if (i9 != tufVar.R) {
                    tufVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                ek6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(tufVar.O));
                if (qvfVar2 != null && (z5 || tufVar.O)) {
                    qvfVar2.a();
                }
                int i10 = kjdVar2.e;
                if (i10 != tufVar.S) {
                    tufVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                ek6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(tufVar.O));
                if (qvfVar2 != null && (z6 || tufVar.O)) {
                    qvfVar2.e();
                }
                if (!bf1.d(tufVar.Q, aodVar2)) {
                    tufVar.Q = aodVar2;
                }
                tufVar.O = false;
                return;
            default:
                tuf tufVar2 = (tuf) this.b;
                ek6 ek6Var5 = tuf.X;
                String str2 = ((yid) this.c).a;
                if (!bf1.d(str2, tufVar2.L)) {
                    tufVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                tuf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(tufVar2.N));
                qvf qvfVar3 = tufVar2.H;
                if (qvfVar3 != null && (z7 || tufVar2.N)) {
                    qvfVar3.d();
                }
                tufVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                kv9 kv9Var = new kv9(qzd.class.getSimpleName(), (byte) 23);
                yxa yxaVar = new yxa((byte) 15, false);
                ((yxa) kv9Var.d).c = yxaVar;
                kv9Var.d = yxaVar;
                yxaVar.b = (p58) this.c;
                return kv9Var.toString();
            default:
                return super.toString();
        }
    }

    public qzd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qzd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
