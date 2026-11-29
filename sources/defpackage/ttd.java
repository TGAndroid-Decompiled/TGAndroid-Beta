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
public final class ttd implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public ttd(Object obj, Parcelable parcelable, Object obj2, byte b) {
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
        qk5 qk5Var;
        qk5 qk5Var2;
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
                d08 d08Var = (d08) this.c;
                yud yudVar = (yud) this.b;
                if ((yudVar instanceof asd) && (d = ((asd) yudVar).d()) != null) {
                    d08Var.b(d);
                    return;
                }
                try {
                    if (yudVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = yudVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                lqd lqdVar = (lqd) d08Var.d;
                                if (intValue > 0) {
                                    byte b = d08Var.a;
                                    gj0 a = qrd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    lqdVar.E(93, b, a);
                                    ((uu2) d08Var.b).accept(a);
                                    return;
                                }
                                ((Runnable) d08Var.c).run();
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
                        throw new IllegalStateException(h8f.a("Future was expected to be done: %s", yudVar));
                    }
                } catch (ExecutionException e) {
                    d08Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    d08Var.b(th2);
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
                ((ir) ((dr8) this.b).b).h((Typeface) this.c);
                return;
            case 4:
                fc2 fc2Var = (fc2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    fc2Var.B((fd3) obj4);
                }
                arrayList.clear();
                fc2Var.v.remove(arrayList);
                return;
            case 5:
                ((xb1) this.b).C((eg5) this.c);
                return;
            case 6:
                k66 k66Var = (k66) this.c;
                vy2 vy2Var = k66Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        hhe.a(z34.a, th4);
                    }
                    Runnable f = k66Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && vy2Var.d(k66Var)) {
                            vy2Var.c(k66Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                oy oyVar = (oy) this.c;
                Object obj5 = this.b;
                boolean z10 = oyVar.c.get();
                wbd wbdVar = oyVar.e;
                if (z10) {
                    if (wbdVar.h == oyVar) {
                        SystemClock.uptimeMillis();
                        wbdVar.h = null;
                        wbdVar.a();
                    }
                } else if (wbdVar.g != oyVar) {
                    if (wbdVar.h == oyVar) {
                        SystemClock.uptimeMillis();
                        wbdVar.h = null;
                        wbdVar.a();
                    }
                } else if (!wbdVar.c) {
                    SystemClock.uptimeMillis();
                    wbdVar.g = null;
                    rc6 rc6Var = wbdVar.a;
                    if (rc6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            rc6Var.i(obj5);
                        } else {
                            rc6Var.g(obj5);
                        }
                    }
                }
                oyVar.b = 3;
                return;
            case 8:
                ((xb1) this.c).C((t64) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                oz6 oz6Var = new oz6(file);
                File file2 = (File) oz6Var.c;
                try {
                    u0 = oz6Var.u0();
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
                        h2f.e(newSerializer, (ina) obj6);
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
                    oz6.i0(file2, file);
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
                    ou9.h("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                qt qtVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    qtVar.putAll(h2f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(qtVar.values()));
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
                        okb.h(b10.i("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                no5.i("path is empty");
                return;
            case 12:
                cu2 cu2Var = (cu2) this.b;
                w9d w9dVar = (w9d) this.c;
                f25 f25Var = w9dVar.f;
                w15 w15Var = w9dVar.a;
                u9d u9dVar = (u9d) f25Var.s.get(w9dVar.b);
                if (u9dVar != null) {
                    if (cu2Var.c()) {
                        w9dVar.e = true;
                        if (!w15Var.w()) {
                            try {
                                if (w15Var.w()) {
                                    set = w15Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                w15Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                w15Var.d("Failed to get service from broker.");
                                u9dVar.l(new cu2(10, null, null), null);
                                return;
                            }
                        } else if (w9dVar.e && (qk5Var = w9dVar.c) != null) {
                            w15Var.j(qk5Var, w9dVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    u9dVar.l(cu2Var, null);
                    return;
                }
                return;
            case 13:
                iad iadVar = (iad) this.c;
                cbd cbdVar = (cbd) this.b;
                cu2 cu2Var2 = cbdVar.b;
                if (cu2Var2.c()) {
                    lbd lbdVar = cbdVar.c;
                    hze.h(lbdVar);
                    cu2 cu2Var3 = lbdVar.c;
                    if (!cu2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(cu2Var3)), new Exception());
                        iadVar.k.b(cu2Var3);
                        iadVar.j.c();
                        return;
                    }
                    w9d w9dVar2 = iadVar.k;
                    IBinder iBinder = lbdVar.b;
                    if (iBinder == null) {
                        qk5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof qk5) {
                            qk5Var2 = (qk5) queryLocalInterface;
                        } else {
                            qk5Var2 = new e7d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = iadVar.f;
                    w9dVar2.getClass();
                    if (qk5Var2 != 0 && set2 != null) {
                        w9dVar2.c = qk5Var2;
                        w9dVar2.d = set2;
                        if (w9dVar2.e) {
                            w9dVar2.a.j(qk5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        w9dVar2.b(new cu2(4, null, null));
                    }
                } else {
                    iadVar.k.b(cu2Var2);
                }
                iadVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    xod.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                gj0 gj0Var = qrd.i;
                ((vi0) this.b).x(24, 7, gj0Var);
                smd smdVar = end.b;
                ((cj0) ((zg0) this.c).b).b(gj0Var, npd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        jvd jvdVar = (jvd) referenceQueue.remove();
                        if (jvdVar.a.remove(jvdVar)) {
                            jvdVar.clear();
                            jvdVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                and andVar = ((tmd) this.b).c;
                odd oddVar = (odd) this.c;
                hg6 hg6Var = and.H;
                ws wsVar = oddVar.d;
                did didVar = oddVar.f;
                ws wsVar2 = andVar.u;
                tpf tpfVar = andVar.E;
                if (!re1.d(wsVar, wsVar2)) {
                    andVar.u = wsVar;
                    tpfVar.c();
                }
                double d2 = oddVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - andVar.w) > 1.0E-7d) {
                    andVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = oddVar.b;
                if (z11 != andVar.x) {
                    andVar.x = z11;
                    z = true;
                }
                hg6 hg6Var2 = and.H;
                hg6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(andVar.n));
                if (tpfVar != null && (z || andVar.n)) {
                    tpfVar.f();
                }
                Double.isNaN(oddVar.h);
                int i6 = oddVar.c;
                if (i6 != andVar.y) {
                    andVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                hg6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(andVar.n));
                if (tpfVar != null && (z2 || andVar.n)) {
                    tpfVar.a();
                }
                int i7 = oddVar.e;
                if (i7 != andVar.z) {
                    andVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                hg6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(andVar.n));
                if (tpfVar != null && (z3 || andVar.n)) {
                    tpfVar.e();
                }
                if (!re1.d(andVar.A, didVar)) {
                    andVar.A = didVar;
                }
                andVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (oi7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new oi7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                wi7 wi7Var = (wi7) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = wi7Var.b.decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                hze.k(z8);
                if (decrementAndGet == 0) {
                    wi7Var.c();
                    wi7Var.c.set(false);
                }
                ekf.a.clear();
                amf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                s5e s5eVar = (s5e) this.c;
                ((ide) this.b).getClass();
                try {
                    s5eVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(s5eVar.c);
                    int i8 = bpd.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    s5eVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                xof xofVar = (xof) this.b;
                odd oddVar2 = (odd) this.c;
                hg6 hg6Var3 = xof.X;
                ws wsVar3 = oddVar2.d;
                did didVar2 = oddVar2.f;
                ws wsVar4 = xofVar.F;
                tpf tpfVar2 = xofVar.H;
                if (!re1.d(wsVar3, wsVar4)) {
                    xofVar.F = wsVar3;
                    tpfVar2.c();
                }
                double d3 = oddVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - xofVar.P) > 1.0E-7d) {
                    xofVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = oddVar2.b;
                if (z12 != xofVar.M) {
                    xofVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(oddVar2.h);
                hg6 hg6Var4 = xof.X;
                hg6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(xofVar.O));
                if (tpfVar2 != null && (z4 || xofVar.O)) {
                    tpfVar2.f();
                }
                int i9 = oddVar2.c;
                if (i9 != xofVar.R) {
                    xofVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                hg6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(xofVar.O));
                if (tpfVar2 != null && (z5 || xofVar.O)) {
                    tpfVar2.a();
                }
                int i10 = oddVar2.e;
                if (i10 != xofVar.S) {
                    xofVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                hg6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(xofVar.O));
                if (tpfVar2 != null && (z6 || xofVar.O)) {
                    tpfVar2.e();
                }
                if (!re1.d(xofVar.Q, didVar2)) {
                    xofVar.Q = didVar2;
                }
                xofVar.O = false;
                return;
            default:
                xof xofVar2 = (xof) this.b;
                hg6 hg6Var5 = xof.X;
                String str2 = ((cdd) this.c).a;
                if (!re1.d(str2, xofVar2.L)) {
                    xofVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                xof.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(xofVar2.N));
                tpf tpfVar3 = xofVar2.H;
                if (tpfVar3 != null && (z7 || xofVar2.N)) {
                    tpfVar3.d();
                }
                xofVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                gq9 gq9Var = new gq9(ttd.class.getSimpleName(), (byte) 23);
                ufb ufbVar = new ufb((byte) 14, false);
                ((ufb) gq9Var.d).c = ufbVar;
                gq9Var.d = ufbVar;
                ufbVar.b = (d08) this.c;
                return gq9Var.toString();
            default:
                return super.toString();
        }
    }

    public ttd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ttd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
