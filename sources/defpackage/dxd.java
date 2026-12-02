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
public final class dxd implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public dxd(Object obj, Parcelable parcelable, Object obj2, byte b) {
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
        rm5 rm5Var;
        rm5 rm5Var2;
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
                t28 t28Var = (t28) this.c;
                iyd iydVar = (iyd) this.b;
                if ((iydVar instanceof kvd) && (d = ((kvd) iydVar).d()) != null) {
                    t28Var.b(d);
                    return;
                }
                try {
                    if (iydVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = iydVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                vtd vtdVar = (vtd) t28Var.d;
                                if (intValue > 0) {
                                    byte b = t28Var.a;
                                    ej0 a = avd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    vtdVar.F(93, b, a);
                                    ((lv2) t28Var.b).accept(a);
                                    return;
                                }
                                ((Runnable) t28Var.c).run();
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
                        throw new IllegalStateException(ubf.a("Future was expected to be done: %s", iydVar));
                    }
                } catch (ExecutionException e) {
                    t28Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    t28Var.b(th2);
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
                ((uq) ((yt8) this.b).b).k((Typeface) this.c);
                return;
            case 4:
                pc2 pc2Var = (pc2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    pc2Var.B((wd3) obj4);
                }
                arrayList.clear();
                pc2Var.v.remove(arrayList);
                return;
            case 5:
                ((vb1) this.b).C((fi5) this.c);
                return;
            case 6:
                k86 k86Var = (k86) this.c;
                mz2 mz2Var = k86Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        ale.a(x44.a, th4);
                    }
                    Runnable f = k86Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && mz2Var.d(k86Var)) {
                            mz2Var.c(k86Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                zx zxVar = (zx) this.c;
                Object obj5 = this.b;
                boolean z10 = zxVar.c.get();
                ffd ffdVar = zxVar.e;
                if (z10) {
                    if (ffdVar.h == zxVar) {
                        SystemClock.uptimeMillis();
                        ffdVar.h = null;
                        ffdVar.a();
                    }
                } else if (ffdVar.g != zxVar) {
                    if (ffdVar.h == zxVar) {
                        SystemClock.uptimeMillis();
                        ffdVar.h = null;
                        ffdVar.a();
                    }
                } else if (!ffdVar.c) {
                    SystemClock.uptimeMillis();
                    ffdVar.g = null;
                    se6 se6Var = ffdVar.a;
                    if (se6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            se6Var.i(obj5);
                        } else {
                            se6Var.g(obj5);
                        }
                    }
                }
                zxVar.b = 3;
                return;
            case 8:
                ((vb1) this.c).C((q74) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                o17 o17Var = new o17(file);
                File file2 = (File) o17Var.c;
                try {
                    A0 = o17Var.A0();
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
                        r5f.e(newSerializer, (eqa) obj6);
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
                    o17.m0(file2, file);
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
                    dx9.f("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                bt btVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    btVar.putAll(r5f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(btVar.values()));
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
                        rkc.f(z00.i("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                of6.i("path is empty");
                return;
            case 12:
                ru2 ru2Var = (ru2) this.b;
                fdd fddVar = (fdd) this.c;
                x35 x35Var = fddVar.f;
                n35 n35Var = fddVar.a;
                ddd dddVar = (ddd) x35Var.s.get(fddVar.b);
                if (dddVar != null) {
                    if (ru2Var.c()) {
                        fddVar.e = true;
                        if (!n35Var.w()) {
                            try {
                                if (n35Var.w()) {
                                    set = n35Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                n35Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                n35Var.d("Failed to get service from broker.");
                                dddVar.l(new ru2(10, null, null), null);
                                return;
                            }
                        } else if (fddVar.e && (rm5Var = fddVar.c) != null) {
                            n35Var.j(rm5Var, fddVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    dddVar.l(ru2Var, null);
                    return;
                }
                return;
            case 13:
                rdd rddVar = (rdd) this.c;
                led ledVar = (led) this.b;
                ru2 ru2Var2 = ledVar.b;
                if (ru2Var2.c()) {
                    ued uedVar = ledVar.c;
                    v2f.h(uedVar);
                    ru2 ru2Var3 = uedVar.c;
                    if (!ru2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(ru2Var3)), new Exception());
                        rddVar.k.b(ru2Var3);
                        rddVar.j.c();
                        return;
                    }
                    fdd fddVar2 = rddVar.k;
                    IBinder iBinder = uedVar.b;
                    if (iBinder == null) {
                        rm5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof rm5) {
                            rm5Var2 = (rm5) queryLocalInterface;
                        } else {
                            rm5Var2 = new nad(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = rddVar.f;
                    fddVar2.getClass();
                    if (rm5Var2 != 0 && set2 != null) {
                        fddVar2.c = rm5Var2;
                        fddVar2.d = set2;
                        if (fddVar2.e) {
                            fddVar2.a.j(rm5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        fddVar2.b(new ru2(4, null, null));
                    }
                } else {
                    rddVar.k.b(ru2Var2);
                }
                rddVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    hsd.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ej0 ej0Var = avd.i;
                ((si0) this.b).y(24, 7, ej0Var);
                dqd dqdVar = pqd.b;
                ((zi0) ((ah0) this.c).b).f(ej0Var, xsd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        tyd tydVar = (tyd) referenceQueue.remove();
                        if (tydVar.a.remove(tydVar)) {
                            tydVar.clear();
                            tydVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                lqd lqdVar = ((eqd) this.b).c;
                xgd xgdVar = (xgd) this.c;
                ji6 ji6Var = lqd.H;
                is isVar = xgdVar.d;
                nld nldVar = xgdVar.f;
                is isVar2 = lqdVar.u;
                ctf ctfVar = lqdVar.E;
                if (!qe1.d(isVar, isVar2)) {
                    lqdVar.u = isVar;
                    ctfVar.c();
                }
                double d2 = xgdVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - lqdVar.w) > 1.0E-7d) {
                    lqdVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = xgdVar.b;
                if (z11 != lqdVar.x) {
                    lqdVar.x = z11;
                    z = true;
                }
                ji6 ji6Var2 = lqd.H;
                ji6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(lqdVar.n));
                if (ctfVar != null && (z || lqdVar.n)) {
                    ctfVar.f();
                }
                Double.isNaN(xgdVar.h);
                int i6 = xgdVar.c;
                if (i6 != lqdVar.y) {
                    lqdVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                ji6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(lqdVar.n));
                if (ctfVar != null && (z2 || lqdVar.n)) {
                    ctfVar.a();
                }
                int i7 = xgdVar.e;
                if (i7 != lqdVar.z) {
                    lqdVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                ji6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(lqdVar.n));
                if (ctfVar != null && (z3 || lqdVar.n)) {
                    ctfVar.e();
                }
                if (!qe1.d(lqdVar.A, nldVar)) {
                    lqdVar.A = nldVar;
                }
                lqdVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (qk7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new qk7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                ps2 ps2Var = (ps2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) ps2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                v2f.k(z8);
                if (decrementAndGet == 0) {
                    ps2Var.e();
                    ((AtomicBoolean) ps2Var.c).set(false);
                }
                nnf.a.clear();
                jpf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                b9e b9eVar = (b9e) this.c;
                ((qge) this.b).getClass();
                try {
                    b9eVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(b9eVar.c);
                    int i8 = lsd.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    b9eVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                gsf gsfVar = (gsf) this.b;
                xgd xgdVar2 = (xgd) this.c;
                ji6 ji6Var3 = gsf.X;
                is isVar3 = xgdVar2.d;
                nld nldVar2 = xgdVar2.f;
                is isVar4 = gsfVar.F;
                ctf ctfVar2 = gsfVar.H;
                if (!qe1.d(isVar3, isVar4)) {
                    gsfVar.F = isVar3;
                    ctfVar2.c();
                }
                double d3 = xgdVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - gsfVar.P) > 1.0E-7d) {
                    gsfVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = xgdVar2.b;
                if (z12 != gsfVar.M) {
                    gsfVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(xgdVar2.h);
                ji6 ji6Var4 = gsf.X;
                ji6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(gsfVar.O));
                if (ctfVar2 != null && (z4 || gsfVar.O)) {
                    ctfVar2.f();
                }
                int i9 = xgdVar2.c;
                if (i9 != gsfVar.R) {
                    gsfVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                ji6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(gsfVar.O));
                if (ctfVar2 != null && (z5 || gsfVar.O)) {
                    ctfVar2.a();
                }
                int i10 = xgdVar2.e;
                if (i10 != gsfVar.S) {
                    gsfVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                ji6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(gsfVar.O));
                if (ctfVar2 != null && (z6 || gsfVar.O)) {
                    ctfVar2.e();
                }
                if (!qe1.d(gsfVar.Q, nldVar2)) {
                    gsfVar.Q = nldVar2;
                }
                gsfVar.O = false;
                return;
            default:
                gsf gsfVar2 = (gsf) this.b;
                ji6 ji6Var5 = gsf.X;
                String str2 = ((lgd) this.c).a;
                if (!qe1.d(str2, gsfVar2.L)) {
                    gsfVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                gsf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(gsfVar2.N));
                ctf ctfVar3 = gsfVar2.H;
                if (ctfVar3 != null && (z7 || gsfVar2.N)) {
                    ctfVar3.d();
                }
                gsfVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                ys9 ys9Var = new ys9(dxd.class.getSimpleName(), (byte) 23);
                jpb jpbVar = new jpb((byte) 12, false);
                ((jpb) ys9Var.d).c = jpbVar;
                ys9Var.d = jpbVar;
                jpbVar.b = (t28) this.c;
                return ys9Var.toString();
            default:
                return super.toString();
        }
    }

    public dxd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public dxd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
