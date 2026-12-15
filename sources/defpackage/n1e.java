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
public final class n1e implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public n1e(Object obj, Parcelable parcelable, Object obj2, byte b) {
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
        gp5 gp5Var;
        gp5 gp5Var2;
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
                j68 j68Var = (j68) this.c;
                s2e s2eVar = (s2e) this.b;
                if ((s2eVar instanceof uzd) && (d = ((uzd) s2eVar).d()) != null) {
                    j68Var.b(d);
                    return;
                }
                try {
                    if (s2eVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = s2eVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                fyd fydVar = (fyd) j68Var.e;
                                if (intValue > 0) {
                                    byte b = j68Var.b;
                                    qj0 a = kzd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    fydVar.F(93, b, a);
                                    ((fw2) j68Var.c).accept(a);
                                    return;
                                }
                                ((Runnable) j68Var.d).run();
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
                        throw new IllegalStateException(igf.a("Future was expected to be done: %s", s2eVar));
                    }
                } catch (ExecutionException e) {
                    j68Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    j68Var.b(th2);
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
                ((ir) ((a09) this.b).b).k((Typeface) this.c);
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
                ((jc1) this.b).C((vk5) this.c);
                return;
            case 6:
                db6 db6Var = (db6) this.c;
                g03 g03Var = db6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        spe.a(v54.a, th4);
                    }
                    Runnable f = db6Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && g03Var.d(db6Var)) {
                            g03Var.c(db6Var, this);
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
                pjd pjdVar = lyVar.e;
                if (z10) {
                    if (pjdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        pjdVar.h = null;
                        pjdVar.a();
                    }
                } else if (pjdVar.g != lyVar) {
                    if (pjdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        pjdVar.h = null;
                        pjdVar.a();
                    }
                } else if (!pjdVar.c) {
                    SystemClock.uptimeMillis();
                    pjdVar.g = null;
                    lh6 lh6Var = pjdVar.a;
                    if (lh6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            lh6Var.i(obj5);
                        } else {
                            lh6Var.g(obj5);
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
                w37 w37Var = new w37(file);
                File file2 = (File) w37Var.c;
                try {
                    t0 = w37Var.t0();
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
                        haf.e(newSerializer, (yta) obj6);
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
                    w37.i0(file2, file);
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
                    hy9.d("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                pt ptVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    ptVar.putAll(haf.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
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
                        pfc.h(o40.j("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                hi6.j("path is empty");
                return;
            case 12:
                mv2 mv2Var = (mv2) this.b;
                ohd ohdVar = (ohd) this.c;
                j65 j65Var = ohdVar.f;
                z55 z55Var = ohdVar.a;
                mhd mhdVar = (mhd) j65Var.s.get(ohdVar.b);
                if (mhdVar != null) {
                    if (mv2Var.c()) {
                        ohdVar.e = true;
                        if (!z55Var.w()) {
                            try {
                                if (z55Var.w()) {
                                    set = z55Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                z55Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                z55Var.d("Failed to get service from broker.");
                                mhdVar.l(new mv2(10, null, null), null);
                                return;
                            }
                        } else if (ohdVar.e && (gp5Var = ohdVar.c) != null) {
                            z55Var.j(gp5Var, ohdVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    mhdVar.l(mv2Var, null);
                    return;
                }
                return;
            case 13:
                aid aidVar = (aid) this.c;
                uid uidVar = (uid) this.b;
                mv2 mv2Var2 = uidVar.b;
                if (mv2Var2.c()) {
                    fjd fjdVar = uidVar.c;
                    l7f.h(fjdVar);
                    mv2 mv2Var3 = fjdVar.c;
                    if (!mv2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(mv2Var3)), new Exception());
                        aidVar.k.b(mv2Var3);
                        aidVar.j.c();
                        return;
                    }
                    ohd ohdVar2 = aidVar.k;
                    IBinder iBinder = fjdVar.b;
                    if (iBinder == null) {
                        gp5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof gp5) {
                            gp5Var2 = (gp5) queryLocalInterface;
                        } else {
                            gp5Var2 = new wed(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = aidVar.f;
                    ohdVar2.getClass();
                    if (gp5Var2 != 0 && set2 != null) {
                        ohdVar2.c = gp5Var2;
                        ohdVar2.d = set2;
                        if (ohdVar2.e) {
                            ohdVar2.a.j(gp5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        ohdVar2.b(new mv2(4, null, null));
                    }
                } else {
                    aidVar.k.b(mv2Var2);
                }
                aidVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    qwd.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                qj0 qj0Var = kzd.i;
                ((ej0) this.b).y(24, 7, qj0Var);
                mud mudVar = yud.b;
                ((lj0) ((mh0) this.c).b).b(qj0Var, gxd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        c3e c3eVar = (c3e) referenceQueue.remove();
                        if (c3eVar.a.remove(c3eVar)) {
                            c3eVar.clear();
                            c3eVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                uud uudVar = ((nud) this.b).c;
                hld hldVar = (hld) this.c;
                cl6 cl6Var = uud.H;
                vs vsVar = hldVar.d;
                xpd xpdVar = hldVar.f;
                vs vsVar2 = uudVar.u;
                mxf mxfVar = uudVar.E;
                if (!ef1.d(vsVar, vsVar2)) {
                    uudVar.u = vsVar;
                    mxfVar.c();
                }
                double d2 = hldVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - uudVar.w) > 1.0E-7d) {
                    uudVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = hldVar.b;
                if (z11 != uudVar.x) {
                    uudVar.x = z11;
                    z = true;
                }
                cl6 cl6Var2 = uud.H;
                cl6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(uudVar.n));
                if (mxfVar != null && (z || uudVar.n)) {
                    mxfVar.f();
                }
                Double.isNaN(hldVar.h);
                int i6 = hldVar.c;
                if (i6 != uudVar.y) {
                    uudVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                cl6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(uudVar.n));
                if (mxfVar != null && (z2 || uudVar.n)) {
                    mxfVar.a();
                }
                int i7 = hldVar.e;
                if (i7 != uudVar.z) {
                    uudVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                cl6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(uudVar.n));
                if (mxfVar != null && (z3 || uudVar.n)) {
                    mxfVar.e();
                }
                if (!ef1.d(uudVar.A, xpdVar)) {
                    uudVar.A = xpdVar;
                }
                uudVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (bn7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new bn7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                kt2 kt2Var = (kt2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) kt2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                l7f.k(z8);
                if (decrementAndGet == 0) {
                    kt2Var.e();
                    ((AtomicBoolean) kt2Var.c).set(false);
                }
                xrf.a.clear();
                ttf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                lde ldeVar = (lde) this.c;
                ((ale) this.b).getClass();
                try {
                    ldeVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(ldeVar.c);
                    int i8 = uwd.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    ldeVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                qwf qwfVar = (qwf) this.b;
                hld hldVar2 = (hld) this.c;
                cl6 cl6Var3 = qwf.X;
                vs vsVar3 = hldVar2.d;
                xpd xpdVar2 = hldVar2.f;
                vs vsVar4 = qwfVar.F;
                mxf mxfVar2 = qwfVar.H;
                if (!ef1.d(vsVar3, vsVar4)) {
                    qwfVar.F = vsVar3;
                    mxfVar2.c();
                }
                double d3 = hldVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - qwfVar.P) > 1.0E-7d) {
                    qwfVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = hldVar2.b;
                if (z12 != qwfVar.M) {
                    qwfVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(hldVar2.h);
                cl6 cl6Var4 = qwf.X;
                cl6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(qwfVar.O));
                if (mxfVar2 != null && (z4 || qwfVar.O)) {
                    mxfVar2.f();
                }
                int i9 = hldVar2.c;
                if (i9 != qwfVar.R) {
                    qwfVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                cl6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(qwfVar.O));
                if (mxfVar2 != null && (z5 || qwfVar.O)) {
                    mxfVar2.a();
                }
                int i10 = hldVar2.e;
                if (i10 != qwfVar.S) {
                    qwfVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                cl6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(qwfVar.O));
                if (mxfVar2 != null && (z6 || qwfVar.O)) {
                    mxfVar2.e();
                }
                if (!ef1.d(qwfVar.Q, xpdVar2)) {
                    qwfVar.Q = xpdVar2;
                }
                qwfVar.O = false;
                return;
            default:
                qwf qwfVar2 = (qwf) this.b;
                cl6 cl6Var5 = qwf.X;
                String str2 = ((vkd) this.c).a;
                if (!ef1.d(str2, qwfVar2.L)) {
                    qwfVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                qwf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(qwfVar2.N));
                mxf mxfVar3 = qwfVar2.H;
                if (mxfVar3 != null && (z7 || qwfVar2.N)) {
                    mxfVar3.d();
                }
                qwfVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                cn9 cn9Var = new cn9(n1e.class.getSimpleName(), (byte) 25);
                fza fzaVar = new fza((byte) 15, false);
                ((fza) cn9Var.d).c = fzaVar;
                cn9Var.d = fzaVar;
                fzaVar.b = (j68) this.c;
                return cn9Var.toString();
            default:
                return super.toString();
        }
    }

    public n1e(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public n1e(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
