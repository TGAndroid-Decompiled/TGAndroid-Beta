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
public final class ftd implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public ftd(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }

    @Override
    public final void run() {
        Throwable d;
        Exception exc;
        FileOutputStream x0;
        int i;
        Set set;
        vj5 vj5Var;
        vj5 vj5Var2;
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
                rz7 rz7Var = (rz7) this.c;
                mud mudVar = (mud) this.b;
                if ((mudVar instanceof ord) && (d = ((ord) mudVar).d()) != null) {
                    rz7Var.b(d);
                    return;
                }
                try {
                    if (mudVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = mudVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                zpd zpdVar = (zpd) rz7Var.d;
                                if (intValue > 0) {
                                    byte b = rz7Var.a;
                                    gi0 a = erd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    zpdVar.E(93, b, a);
                                    ((yt2) rz7Var.b).accept(a);
                                    return;
                                }
                                ((Runnable) rz7Var.c).run();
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
                        throw new IllegalStateException(v7f.a("Future was expected to be done: %s", mudVar));
                    }
                } catch (ExecutionException e) {
                    rz7Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    rz7Var.b(th2);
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
                ((iq) ((gh9) this.b).b).h((Typeface) this.c);
                return;
            case 4:
                ib2 ib2Var = (ib2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    ib2Var.B((gc3) obj4);
                }
                arrayList.clear();
                ib2Var.v.remove(arrayList);
                return;
            case 5:
                ((xa1) this.b).C((jf5) this.c);
                return;
            case 6:
                p56 p56Var = (p56) this.c;
                yx2 yx2Var = p56Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        pge.a(d34.a, th4);
                    }
                    Runnable f = p56Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && yx2Var.d(p56Var)) {
                            yx2Var.c(p56Var, this);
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
                jbd jbdVar = nxVar.e;
                if (z10) {
                    if (jbdVar.h == nxVar) {
                        SystemClock.uptimeMillis();
                        jbdVar.h = null;
                        jbdVar.a();
                    }
                } else if (jbdVar.g != nxVar) {
                    if (jbdVar.h == nxVar) {
                        SystemClock.uptimeMillis();
                        jbdVar.h = null;
                        jbdVar.a();
                    }
                } else if (!jbdVar.c) {
                    SystemClock.uptimeMillis();
                    jbdVar.g = null;
                    wb6 wb6Var = jbdVar.a;
                    if (wb6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            wb6Var.i(obj5);
                        } else {
                            wb6Var.g(obj5);
                        }
                    }
                }
                nxVar.b = 3;
                return;
            case 8:
                ((xa1) this.c).C((y54) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                vy6 vy6Var = new vy6(file);
                File file2 = (File) vy6Var.c;
                try {
                    x0 = vy6Var.x0();
                } catch (Exception e3) {
                    exc = e3;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(x0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj6 = arrayList2.get(i3);
                        i3++;
                        v1f.e(newSerializer, (zma) obj6);
                        i2 = i2;
                    }
                    int i4 = i2;
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    x0.flush();
                    try {
                        x0.getFD().sync();
                        i = 1;
                    } catch (IOException unused2) {
                        i = i4;
                    }
                    if (i == 0) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        x0.close();
                    } catch (IOException e4) {
                        Log.e("AtomicFile", "Failed to close file output stream", e4);
                    }
                    vy6.m0(file2, file);
                    return;
                } catch (Exception e5) {
                    exc = e5;
                    fileOutputStream = x0;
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
                    eu9.k("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                ps psVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    psVar.putAll(v1f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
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
                        wtb.j(b00.i("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                kr5.i("path is empty");
                return;
            case 12:
                ft2 ft2Var = (ft2) this.b;
                k9d k9dVar = (k9d) this.c;
                k15 k15Var = k9dVar.f;
                a15 a15Var = k9dVar.a;
                i9d i9dVar = (i9d) k15Var.s.get(k9dVar.b);
                if (i9dVar != null) {
                    if (ft2Var.c()) {
                        k9dVar.e = true;
                        if (!a15Var.w()) {
                            try {
                                if (a15Var.w()) {
                                    set = a15Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                a15Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                a15Var.d("Failed to get service from broker.");
                                i9dVar.l(new ft2(10, null, null), null);
                                return;
                            }
                        } else if (k9dVar.e && (vj5Var = k9dVar.c) != null) {
                            a15Var.j(vj5Var, k9dVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    i9dVar.l(ft2Var, null);
                    return;
                }
                return;
            case 13:
                w9d w9dVar = (w9d) this.c;
                qad qadVar = (qad) this.b;
                ft2 ft2Var2 = qadVar.b;
                if (ft2Var2.c()) {
                    zad zadVar = qadVar.c;
                    vye.h(zadVar);
                    ft2 ft2Var3 = zadVar.c;
                    if (!ft2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(ft2Var3)), new Exception());
                        w9dVar.k.b(ft2Var3);
                        w9dVar.j.c();
                        return;
                    }
                    k9d k9dVar2 = w9dVar.k;
                    IBinder iBinder = zadVar.b;
                    if (iBinder == null) {
                        vj5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof vj5) {
                            vj5Var2 = (vj5) queryLocalInterface;
                        } else {
                            vj5Var2 = new s6d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = w9dVar.f;
                    k9dVar2.getClass();
                    if (vj5Var2 != 0 && set2 != null) {
                        k9dVar2.c = vj5Var2;
                        k9dVar2.d = set2;
                        if (k9dVar2.e) {
                            k9dVar2.a.j(vj5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        k9dVar2.b(new ft2(4, null, null));
                    }
                } else {
                    w9dVar.k.b(ft2Var2);
                }
                w9dVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    lod.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                gi0 gi0Var = erd.i;
                ((vh0) this.b).x(24, 7, gi0Var);
                gmd gmdVar = smd.b;
                ((ci0) ((tg0) this.c).b).b(gi0Var, bpd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        wud wudVar = (wud) referenceQueue.remove();
                        if (wudVar.a.remove(wudVar)) {
                            wudVar.clear();
                            wudVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                omd omdVar = ((hmd) this.b).c;
                cdd cddVar = (cdd) this.c;
                mf6 mf6Var = omd.H;
                wr wrVar = cddVar.d;
                rhd rhdVar = cddVar.f;
                wr wrVar2 = omdVar.u;
                hpf hpfVar = omdVar.E;
                if (!sd1.d(wrVar, wrVar2)) {
                    omdVar.u = wrVar;
                    hpfVar.c();
                }
                double d2 = cddVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - omdVar.w) > 1.0E-7d) {
                    omdVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = cddVar.b;
                if (z11 != omdVar.x) {
                    omdVar.x = z11;
                    z = true;
                }
                mf6 mf6Var2 = omd.H;
                mf6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(omdVar.n));
                if (hpfVar != null && (z || omdVar.n)) {
                    hpfVar.f();
                }
                Double.isNaN(cddVar.h);
                int i6 = cddVar.c;
                if (i6 != omdVar.y) {
                    omdVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                mf6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(omdVar.n));
                if (hpfVar != null && (z2 || omdVar.n)) {
                    hpfVar.a();
                }
                int i7 = cddVar.e;
                if (i7 != omdVar.z) {
                    omdVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                mf6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(omdVar.n));
                if (hpfVar != null && (z3 || omdVar.n)) {
                    hpfVar.e();
                }
                if (!sd1.d(omdVar.A, rhdVar)) {
                    omdVar.A = rhdVar;
                }
                omdVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (sh7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new sh7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                ai7 ai7Var = (ai7) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ai7Var.b.decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                vye.k(z8);
                if (decrementAndGet == 0) {
                    ai7Var.c();
                    ai7Var.c.set(false);
                }
                sjf.a.clear();
                olf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                f5e f5eVar = (f5e) this.c;
                ((uce) this.b).getClass();
                try {
                    f5eVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(f5eVar.c);
                    int i8 = pod.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    f5eVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                lof lofVar = (lof) this.b;
                cdd cddVar2 = (cdd) this.c;
                mf6 mf6Var3 = lof.X;
                wr wrVar3 = cddVar2.d;
                rhd rhdVar2 = cddVar2.f;
                wr wrVar4 = lofVar.F;
                hpf hpfVar2 = lofVar.H;
                if (!sd1.d(wrVar3, wrVar4)) {
                    lofVar.F = wrVar3;
                    hpfVar2.c();
                }
                double d3 = cddVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - lofVar.P) > 1.0E-7d) {
                    lofVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = cddVar2.b;
                if (z12 != lofVar.M) {
                    lofVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(cddVar2.h);
                mf6 mf6Var4 = lof.X;
                mf6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(lofVar.O));
                if (hpfVar2 != null && (z4 || lofVar.O)) {
                    hpfVar2.f();
                }
                int i9 = cddVar2.c;
                if (i9 != lofVar.R) {
                    lofVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                mf6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(lofVar.O));
                if (hpfVar2 != null && (z5 || lofVar.O)) {
                    hpfVar2.a();
                }
                int i10 = cddVar2.e;
                if (i10 != lofVar.S) {
                    lofVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                mf6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(lofVar.O));
                if (hpfVar2 != null && (z6 || lofVar.O)) {
                    hpfVar2.e();
                }
                if (!sd1.d(lofVar.Q, rhdVar2)) {
                    lofVar.Q = rhdVar2;
                }
                lofVar.O = false;
                return;
            default:
                lof lofVar2 = (lof) this.b;
                mf6 mf6Var5 = lof.X;
                String str2 = ((qcd) this.c).a;
                if (!sd1.d(str2, lofVar2.L)) {
                    lofVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                lof.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(lofVar2.N));
                hpf hpfVar3 = lofVar2.H;
                if (hpfVar3 != null && (z7 || lofVar2.N)) {
                    hpfVar3.d();
                }
                lofVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                uq9 uq9Var = new uq9(ftd.class.getSimpleName(), (byte) 22);
                z9b z9bVar = new z9b((byte) 15, false);
                ((z9b) uq9Var.d).c = z9bVar;
                uq9Var.d = z9bVar;
                z9bVar.b = (rz7) this.c;
                return uq9Var.toString();
            default:
                return super.toString();
        }
    }

    public ftd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ftd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
