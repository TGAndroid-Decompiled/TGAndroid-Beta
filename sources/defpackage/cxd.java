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
public final class cxd implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public cxd(Object obj, Parcelable parcelable, Object obj2, byte b) {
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
        qm5 qm5Var;
        qm5 qm5Var2;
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
                s28 s28Var = (s28) this.c;
                hyd hydVar = (hyd) this.b;
                if ((hydVar instanceof jvd) && (d = ((jvd) hydVar).d()) != null) {
                    s28Var.b(d);
                    return;
                }
                try {
                    if (hydVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = hydVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                utd utdVar = (utd) s28Var.d;
                                if (intValue > 0) {
                                    byte b = s28Var.a;
                                    ej0 a = zud.a(num.intValue(), "Billing override value was set by a license tester.");
                                    utdVar.F(93, b, a);
                                    ((lv2) s28Var.b).accept(a);
                                    return;
                                }
                                ((Runnable) s28Var.c).run();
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
                        throw new IllegalStateException(tbf.a("Future was expected to be done: %s", hydVar));
                    }
                } catch (ExecutionException e) {
                    s28Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    s28Var.b(th2);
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
                ((uq) ((xt8) this.b).b).k((Typeface) this.c);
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
                ((vb1) this.b).C((ei5) this.c);
                return;
            case 6:
                j86 j86Var = (j86) this.c;
                mz2 mz2Var = j86Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        zke.a(x44.a, th4);
                    }
                    Runnable f = j86Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && mz2Var.d(j86Var)) {
                            mz2Var.c(j86Var, this);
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
                efd efdVar = zxVar.e;
                if (z10) {
                    if (efdVar.h == zxVar) {
                        SystemClock.uptimeMillis();
                        efdVar.h = null;
                        efdVar.a();
                    }
                } else if (efdVar.g != zxVar) {
                    if (efdVar.h == zxVar) {
                        SystemClock.uptimeMillis();
                        efdVar.h = null;
                        efdVar.a();
                    }
                } else if (!efdVar.c) {
                    SystemClock.uptimeMillis();
                    efdVar.g = null;
                    re6 re6Var = efdVar.a;
                    if (re6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            re6Var.i(obj5);
                        } else {
                            re6Var.g(obj5);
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
                n17 n17Var = new n17(file);
                File file2 = (File) n17Var.c;
                try {
                    A0 = n17Var.A0();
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
                        q5f.e(newSerializer, (dqa) obj6);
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
                    n17.m0(file2, file);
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
                    cx9.f("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                bt btVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    btVar.putAll(q5f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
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
                        qkc.f(z00.i("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                nf6.i("path is empty");
                return;
            case 12:
                ru2 ru2Var = (ru2) this.b;
                edd eddVar = (edd) this.c;
                w35 w35Var = eddVar.f;
                m35 m35Var = eddVar.a;
                cdd cddVar = (cdd) w35Var.s.get(eddVar.b);
                if (cddVar != null) {
                    if (ru2Var.c()) {
                        eddVar.e = true;
                        if (!m35Var.w()) {
                            try {
                                if (m35Var.w()) {
                                    set = m35Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                m35Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                m35Var.d("Failed to get service from broker.");
                                cddVar.l(new ru2(10, null, null), null);
                                return;
                            }
                        } else if (eddVar.e && (qm5Var = eddVar.c) != null) {
                            m35Var.j(qm5Var, eddVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    cddVar.l(ru2Var, null);
                    return;
                }
                return;
            case 13:
                qdd qddVar = (qdd) this.c;
                ked kedVar = (ked) this.b;
                ru2 ru2Var2 = kedVar.b;
                if (ru2Var2.c()) {
                    ted tedVar = kedVar.c;
                    u2f.h(tedVar);
                    ru2 ru2Var3 = tedVar.c;
                    if (!ru2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(ru2Var3)), new Exception());
                        qddVar.k.b(ru2Var3);
                        qddVar.j.c();
                        return;
                    }
                    edd eddVar2 = qddVar.k;
                    IBinder iBinder = tedVar.b;
                    if (iBinder == null) {
                        qm5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof qm5) {
                            qm5Var2 = (qm5) queryLocalInterface;
                        } else {
                            qm5Var2 = new mad(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = qddVar.f;
                    eddVar2.getClass();
                    if (qm5Var2 != 0 && set2 != null) {
                        eddVar2.c = qm5Var2;
                        eddVar2.d = set2;
                        if (eddVar2.e) {
                            eddVar2.a.j(qm5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        eddVar2.b(new ru2(4, null, null));
                    }
                } else {
                    qddVar.k.b(ru2Var2);
                }
                qddVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    gsd.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ej0 ej0Var = zud.i;
                ((si0) this.b).y(24, 7, ej0Var);
                cqd cqdVar = oqd.b;
                ((zi0) ((ah0) this.c).b).f(ej0Var, wsd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        syd sydVar = (syd) referenceQueue.remove();
                        if (sydVar.a.remove(sydVar)) {
                            sydVar.clear();
                            sydVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                kqd kqdVar = ((dqd) this.b).c;
                wgd wgdVar = (wgd) this.c;
                ii6 ii6Var = kqd.H;
                is isVar = wgdVar.d;
                mld mldVar = wgdVar.f;
                is isVar2 = kqdVar.u;
                btf btfVar = kqdVar.E;
                if (!qe1.d(isVar, isVar2)) {
                    kqdVar.u = isVar;
                    btfVar.c();
                }
                double d2 = wgdVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - kqdVar.w) > 1.0E-7d) {
                    kqdVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = wgdVar.b;
                if (z11 != kqdVar.x) {
                    kqdVar.x = z11;
                    z = true;
                }
                ii6 ii6Var2 = kqd.H;
                ii6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(kqdVar.n));
                if (btfVar != null && (z || kqdVar.n)) {
                    btfVar.f();
                }
                Double.isNaN(wgdVar.h);
                int i6 = wgdVar.c;
                if (i6 != kqdVar.y) {
                    kqdVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                ii6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(kqdVar.n));
                if (btfVar != null && (z2 || kqdVar.n)) {
                    btfVar.a();
                }
                int i7 = wgdVar.e;
                if (i7 != kqdVar.z) {
                    kqdVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                ii6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(kqdVar.n));
                if (btfVar != null && (z3 || kqdVar.n)) {
                    btfVar.e();
                }
                if (!qe1.d(kqdVar.A, mldVar)) {
                    kqdVar.A = mldVar;
                }
                kqdVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (pk7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new pk7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                ps2 ps2Var = (ps2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) ps2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                u2f.k(z8);
                if (decrementAndGet == 0) {
                    ps2Var.e();
                    ((AtomicBoolean) ps2Var.c).set(false);
                }
                mnf.a.clear();
                ipf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                a9e a9eVar = (a9e) this.c;
                ((pge) this.b).getClass();
                try {
                    a9eVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(a9eVar.c);
                    int i8 = ksd.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    a9eVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                fsf fsfVar = (fsf) this.b;
                wgd wgdVar2 = (wgd) this.c;
                ii6 ii6Var3 = fsf.X;
                is isVar3 = wgdVar2.d;
                mld mldVar2 = wgdVar2.f;
                is isVar4 = fsfVar.F;
                btf btfVar2 = fsfVar.H;
                if (!qe1.d(isVar3, isVar4)) {
                    fsfVar.F = isVar3;
                    btfVar2.c();
                }
                double d3 = wgdVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - fsfVar.P) > 1.0E-7d) {
                    fsfVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = wgdVar2.b;
                if (z12 != fsfVar.M) {
                    fsfVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(wgdVar2.h);
                ii6 ii6Var4 = fsf.X;
                ii6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(fsfVar.O));
                if (btfVar2 != null && (z4 || fsfVar.O)) {
                    btfVar2.f();
                }
                int i9 = wgdVar2.c;
                if (i9 != fsfVar.R) {
                    fsfVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                ii6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(fsfVar.O));
                if (btfVar2 != null && (z5 || fsfVar.O)) {
                    btfVar2.a();
                }
                int i10 = wgdVar2.e;
                if (i10 != fsfVar.S) {
                    fsfVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                ii6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(fsfVar.O));
                if (btfVar2 != null && (z6 || fsfVar.O)) {
                    btfVar2.e();
                }
                if (!qe1.d(fsfVar.Q, mldVar2)) {
                    fsfVar.Q = mldVar2;
                }
                fsfVar.O = false;
                return;
            default:
                fsf fsfVar2 = (fsf) this.b;
                ii6 ii6Var5 = fsf.X;
                String str2 = ((kgd) this.c).a;
                if (!qe1.d(str2, fsfVar2.L)) {
                    fsfVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                fsf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(fsfVar2.N));
                btf btfVar3 = fsfVar2.H;
                if (btfVar3 != null && (z7 || fsfVar2.N)) {
                    btfVar3.d();
                }
                fsfVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                xs9 xs9Var = new xs9(cxd.class.getSimpleName(), (byte) 23);
                ipb ipbVar = new ipb((byte) 12, false);
                ((ipb) xs9Var.d).c = ipbVar;
                xs9Var.d = ipbVar;
                ipbVar.b = (s28) this.c;
                return xs9Var.toString();
            default:
                return super.toString();
        }
    }

    public cxd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public cxd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
