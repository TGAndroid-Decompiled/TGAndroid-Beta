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
public final class avd implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public avd(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Throwable d;
        Exception exc;
        FileOutputStream u0;
        int i;
        Set set;
        zk5 zk5Var;
        zk5 zk5Var2;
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
                y08 y08Var = (y08) this.c;
                ewd ewdVar = (ewd) this.b;
                if ((ewdVar instanceof gtd) && (d = ((gtd) ewdVar).d()) != null) {
                    y08Var.b(d);
                    return;
                }
                try {
                    if (ewdVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = ewdVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                rrd rrdVar = (rrd) y08Var.d;
                                if (intValue > 0) {
                                    byte b = y08Var.a;
                                    gi0 a = wsd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    rrdVar.E(93, b, a);
                                    ((yt2) y08Var.b).accept(a);
                                    return;
                                }
                                ((Runnable) y08Var.c).run();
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
                        throw new IllegalStateException(o9f.a("Future was expected to be done: %s", ewdVar));
                    }
                } catch (ExecutionException e) {
                    y08Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    y08Var.b(th2);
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
                ((iq) ((es8) this.b).b).h((Typeface) this.c);
                return;
            case 4:
                jb2 jb2Var = (jb2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    jb2Var.B((jc3) obj4);
                }
                arrayList.clear();
                jb2Var.v.remove(arrayList);
                return;
            case 5:
                ((xa1) this.b).C((ng5) this.c);
                return;
            case 6:
                t66 t66Var = (t66) this.c;
                ay2 ay2Var = t66Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        tie.a(g34.a, th4);
                    }
                    Runnable f = t66Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && ay2Var.d(t66Var)) {
                            ay2Var.c(t66Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                nx nxVar = (nx) this.c;
                Object obj5 = this.b;
                boolean z10 = nxVar.c.get();
                cdd cddVar = nxVar.e;
                if (z10) {
                    if (cddVar.h == nxVar) {
                        SystemClock.uptimeMillis();
                        cddVar.h = null;
                        cddVar.a();
                    }
                } else if (cddVar.g != nxVar) {
                    if (cddVar.h == nxVar) {
                        SystemClock.uptimeMillis();
                        cddVar.h = null;
                        cddVar.a();
                    }
                } else if (!cddVar.c) {
                    SystemClock.uptimeMillis();
                    cddVar.g = null;
                    ad6 ad6Var = cddVar.a;
                    if (ad6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            ad6Var.i(obj5);
                        } else {
                            ad6Var.g(obj5);
                        }
                    }
                }
                nxVar.b = 3;
                return;
            case 8:
                ((xa1) this.c).C((a64) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                wz6 wz6Var = new wz6(file);
                File file2 = (File) wz6Var.c;
                try {
                    u0 = wz6Var.u0();
                } catch (Exception e3) {
                    exc = e3;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(u0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj6 = arrayList2.get(i3);
                        i3++;
                        p3f.e(newSerializer, (goa) obj6);
                        i2 = i2;
                    }
                    int i4 = i2;
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    u0.flush();
                    try {
                        u0.getFD().sync();
                        i = 1;
                    } catch (IOException unused2) {
                        i = i4;
                    }
                    if (i == 0) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        u0.close();
                    } catch (IOException e4) {
                        Log.e("AtomicFile", "Failed to close file output stream", e4);
                    }
                    wz6.i0(file2, file);
                    return;
                } catch (Exception e5) {
                    exc = e5;
                    fileOutputStream = u0;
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
                    bv9.g("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                ps psVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    psVar.putAll(p3f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(psVar.values()));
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
                        fhc.g(b00.i("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                wd6.i("path is empty");
                return;
            case 12:
                gt2 gt2Var = (gt2) this.b;
                cbd cbdVar = (cbd) this.c;
                e25 e25Var = cbdVar.f;
                v15 v15Var = cbdVar.a;
                abd abdVar = (abd) e25Var.s.get(cbdVar.b);
                if (abdVar != null) {
                    if (gt2Var.c()) {
                        cbdVar.e = true;
                        if (!v15Var.w()) {
                            try {
                                if (v15Var.w()) {
                                    set = v15Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                v15Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                v15Var.d("Failed to get service from broker.");
                                abdVar.l(new gt2(10, null, null), null);
                                return;
                            }
                        } else if (cbdVar.e && (zk5Var = cbdVar.c) != null) {
                            v15Var.j(zk5Var, cbdVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    abdVar.l(gt2Var, null);
                    return;
                }
                return;
            case 13:
                obd obdVar = (obd) this.c;
                icd icdVar = (icd) this.b;
                gt2 gt2Var2 = icdVar.b;
                if (gt2Var2.c()) {
                    rcd rcdVar = icdVar.c;
                    r0f.h(rcdVar);
                    gt2 gt2Var3 = rcdVar.c;
                    if (!gt2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(gt2Var3)), new Exception());
                        obdVar.k.b(gt2Var3);
                        obdVar.j.c();
                        return;
                    }
                    cbd cbdVar2 = obdVar.k;
                    IBinder iBinder = rcdVar.b;
                    if (iBinder == null) {
                        zk5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof zk5) {
                            zk5Var2 = (zk5) queryLocalInterface;
                        } else {
                            zk5Var2 = new k8d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = obdVar.f;
                    cbdVar2.getClass();
                    if (zk5Var2 != 0 && set2 != null) {
                        cbdVar2.c = zk5Var2;
                        cbdVar2.d = set2;
                        if (cbdVar2.e) {
                            cbdVar2.a.j(zk5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        cbdVar2.b(new gt2(4, null, null));
                    }
                } else {
                    obdVar.k.b(gt2Var2);
                }
                obdVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    dqd.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                gi0 gi0Var = wsd.i;
                ((vh0) this.b).x(24, 7, gi0Var);
                ynd yndVar = kod.b;
                ((ci0) ((tg0) this.c).b).c(gi0Var, tqd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        pwd pwdVar = (pwd) referenceQueue.remove();
                        if (pwdVar.a.remove(pwdVar)) {
                            pwdVar.clear();
                            pwdVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                god godVar = ((znd) this.b).c;
                ued uedVar = (ued) this.c;
                rg6 rg6Var = god.H;
                wr wrVar = uedVar.d;
                jjd jjdVar = uedVar.f;
                wr wrVar2 = godVar.u;
                zqf zqfVar = godVar.E;
                if (!sd1.d(wrVar, wrVar2)) {
                    godVar.u = wrVar;
                    zqfVar.c();
                }
                double d2 = uedVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - godVar.w) > 1.0E-7d) {
                    godVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = uedVar.b;
                if (z11 != godVar.x) {
                    godVar.x = z11;
                    z = true;
                }
                rg6 rg6Var2 = god.H;
                rg6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(godVar.n));
                if (zqfVar != null && (z || godVar.n)) {
                    zqfVar.f();
                }
                Double.isNaN(uedVar.h);
                int i6 = uedVar.c;
                if (i6 != godVar.y) {
                    godVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                rg6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(godVar.n));
                if (zqfVar != null && (z2 || godVar.n)) {
                    zqfVar.a();
                }
                int i7 = uedVar.e;
                if (i7 != godVar.z) {
                    godVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                rg6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(godVar.n));
                if (zqfVar != null && (z3 || godVar.n)) {
                    zqfVar.e();
                }
                if (!sd1.d(godVar.A, jjdVar)) {
                    godVar.A = jjdVar;
                }
                godVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (vi7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new vi7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                dj7 dj7Var = (dj7) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = dj7Var.b.decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                r0f.k(z8);
                if (decrementAndGet == 0) {
                    dj7Var.c();
                    dj7Var.c.set(false);
                }
                klf.a.clear();
                gnf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                y6e y6eVar = (y6e) this.c;
                ((oee) this.b).getClass();
                try {
                    y6eVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(y6eVar.c);
                    int i8 = hqd.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    y6eVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                dqf dqfVar = (dqf) this.b;
                ued uedVar2 = (ued) this.c;
                rg6 rg6Var3 = dqf.X;
                wr wrVar3 = uedVar2.d;
                jjd jjdVar2 = uedVar2.f;
                wr wrVar4 = dqfVar.F;
                zqf zqfVar2 = dqfVar.H;
                if (!sd1.d(wrVar3, wrVar4)) {
                    dqfVar.F = wrVar3;
                    zqfVar2.c();
                }
                double d3 = uedVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - dqfVar.P) > 1.0E-7d) {
                    dqfVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = uedVar2.b;
                if (z12 != dqfVar.M) {
                    dqfVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(uedVar2.h);
                rg6 rg6Var4 = dqf.X;
                rg6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(dqfVar.O));
                if (zqfVar2 != null && (z4 || dqfVar.O)) {
                    zqfVar2.f();
                }
                int i9 = uedVar2.c;
                if (i9 != dqfVar.R) {
                    dqfVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                rg6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(dqfVar.O));
                if (zqfVar2 != null && (z5 || dqfVar.O)) {
                    zqfVar2.a();
                }
                int i10 = uedVar2.e;
                if (i10 != dqfVar.S) {
                    dqfVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                rg6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(dqfVar.O));
                if (zqfVar2 != null && (z6 || dqfVar.O)) {
                    zqfVar2.e();
                }
                if (!sd1.d(dqfVar.Q, jjdVar2)) {
                    dqfVar.Q = jjdVar2;
                }
                dqfVar.O = false;
                return;
            default:
                dqf dqfVar2 = (dqf) this.b;
                rg6 rg6Var5 = dqf.X;
                String str2 = ((ied) this.c).a;
                if (!sd1.d(str2, dqfVar2.L)) {
                    dqfVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                dqf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(dqfVar2.N));
                zqf zqfVar3 = dqfVar2.H;
                if (zqfVar3 != null && (z7 || dqfVar2.N)) {
                    zqfVar3.d();
                }
                dqfVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                er9 er9Var = new er9(avd.class.getSimpleName(), (byte) 23);
                gbb gbbVar = new gbb((byte) 15, false);
                ((gbb) er9Var.d).c = gbbVar;
                er9Var.d = gbbVar;
                gbbVar.b = (y08) this.c;
                return er9Var.toString();
            default:
                return super.toString();
        }
    }

    public avd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public avd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
