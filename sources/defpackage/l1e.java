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
public final class l1e implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public l1e(Object obj, Parcelable parcelable, Object obj2, byte b) {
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
        fp5 fp5Var;
        fp5 fp5Var2;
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
                i68 i68Var = (i68) this.c;
                q2e q2eVar = (q2e) this.b;
                if ((q2eVar instanceof szd) && (d = ((szd) q2eVar).d()) != null) {
                    i68Var.b(d);
                    return;
                }
                try {
                    if (q2eVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = q2eVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                dyd dydVar = (dyd) i68Var.e;
                                if (intValue > 0) {
                                    byte b = i68Var.b;
                                    qj0 a = izd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    dydVar.F(93, b, a);
                                    ((fw2) i68Var.c).accept(a);
                                    return;
                                }
                                ((Runnable) i68Var.d).run();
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
                        throw new IllegalStateException(ggf.a("Future was expected to be done: %s", q2eVar));
                    }
                } catch (ExecutionException e) {
                    i68Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    i68Var.b(th2);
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
                ((ir) ((zz8) this.b).b).k((Typeface) this.c);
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
                ((jc1) this.b).C((uk5) this.c);
                return;
            case 6:
                cb6 cb6Var = (cb6) this.c;
                g03 g03Var = cb6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        qpe.a(u54.a, th4);
                    }
                    Runnable f = cb6Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && g03Var.d(cb6Var)) {
                            g03Var.c(cb6Var, this);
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
                njd njdVar = lyVar.e;
                if (z10) {
                    if (njdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        njdVar.h = null;
                        njdVar.a();
                    }
                } else if (njdVar.g != lyVar) {
                    if (njdVar.h == lyVar) {
                        SystemClock.uptimeMillis();
                        njdVar.h = null;
                        njdVar.a();
                    }
                } else if (!njdVar.c) {
                    SystemClock.uptimeMillis();
                    njdVar.g = null;
                    kh6 kh6Var = njdVar.a;
                    if (kh6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            kh6Var.i(obj5);
                        } else {
                            kh6Var.g(obj5);
                        }
                    }
                }
                lyVar.b = 3;
                return;
            case 8:
                ((jc1) this.c).C((n84) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                v37 v37Var = new v37(file);
                File file2 = (File) v37Var.c;
                try {
                    t0 = v37Var.t0();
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
                        faf.e(newSerializer, (xta) obj6);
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
                    v37.i0(file2, file);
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
                    gy9.d("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                pt ptVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    ptVar.putAll(faf.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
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
                        nfc.h(o40.j("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                gi6.j("path is empty");
                return;
            case 12:
                mv2 mv2Var = (mv2) this.b;
                mhd mhdVar = (mhd) this.c;
                i65 i65Var = mhdVar.f;
                y55 y55Var = mhdVar.a;
                khd khdVar = (khd) i65Var.s.get(mhdVar.b);
                if (khdVar != null) {
                    if (mv2Var.c()) {
                        mhdVar.e = true;
                        if (!y55Var.w()) {
                            try {
                                if (y55Var.w()) {
                                    set = y55Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                y55Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                y55Var.d("Failed to get service from broker.");
                                khdVar.l(new mv2(10, null, null), null);
                                return;
                            }
                        } else if (mhdVar.e && (fp5Var = mhdVar.c) != null) {
                            y55Var.j(fp5Var, mhdVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    khdVar.l(mv2Var, null);
                    return;
                }
                return;
            case 13:
                yhd yhdVar = (yhd) this.c;
                sid sidVar = (sid) this.b;
                mv2 mv2Var2 = sidVar.b;
                if (mv2Var2.c()) {
                    djd djdVar = sidVar.c;
                    j7f.h(djdVar);
                    mv2 mv2Var3 = djdVar.c;
                    if (!mv2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(mv2Var3)), new Exception());
                        yhdVar.k.b(mv2Var3);
                        yhdVar.j.c();
                        return;
                    }
                    mhd mhdVar2 = yhdVar.k;
                    IBinder iBinder = djdVar.b;
                    if (iBinder == null) {
                        fp5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof fp5) {
                            fp5Var2 = (fp5) queryLocalInterface;
                        } else {
                            fp5Var2 = new ued(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = yhdVar.f;
                    mhdVar2.getClass();
                    if (fp5Var2 != 0 && set2 != null) {
                        mhdVar2.c = fp5Var2;
                        mhdVar2.d = set2;
                        if (mhdVar2.e) {
                            mhdVar2.a.j(fp5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        mhdVar2.b(new mv2(4, null, null));
                    }
                } else {
                    yhdVar.k.b(mv2Var2);
                }
                yhdVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    owd.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                qj0 qj0Var = izd.i;
                ((ej0) this.b).y(24, 7, qj0Var);
                kud kudVar = wud.b;
                ((lj0) ((mh0) this.c).b).b(qj0Var, exd.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        a3e a3eVar = (a3e) referenceQueue.remove();
                        if (a3eVar.a.remove(a3eVar)) {
                            a3eVar.clear();
                            a3eVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                sud sudVar = ((lud) this.b).c;
                fld fldVar = (fld) this.c;
                bl6 bl6Var = sud.H;
                vs vsVar = fldVar.d;
                vpd vpdVar = fldVar.f;
                vs vsVar2 = sudVar.u;
                kxf kxfVar = sudVar.E;
                if (!ef1.d(vsVar, vsVar2)) {
                    sudVar.u = vsVar;
                    kxfVar.c();
                }
                double d2 = fldVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - sudVar.w) > 1.0E-7d) {
                    sudVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = fldVar.b;
                if (z11 != sudVar.x) {
                    sudVar.x = z11;
                    z = true;
                }
                bl6 bl6Var2 = sud.H;
                bl6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(sudVar.n));
                if (kxfVar != null && (z || sudVar.n)) {
                    kxfVar.f();
                }
                Double.isNaN(fldVar.h);
                int i6 = fldVar.c;
                if (i6 != sudVar.y) {
                    sudVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                bl6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(sudVar.n));
                if (kxfVar != null && (z2 || sudVar.n)) {
                    kxfVar.a();
                }
                int i7 = fldVar.e;
                if (i7 != sudVar.z) {
                    sudVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                bl6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(sudVar.n));
                if (kxfVar != null && (z3 || sudVar.n)) {
                    kxfVar.e();
                }
                if (!ef1.d(sudVar.A, vpdVar)) {
                    sudVar.A = vpdVar;
                }
                sudVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (an7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new an7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                kt2 kt2Var = (kt2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) kt2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                j7f.k(z8);
                if (decrementAndGet == 0) {
                    kt2Var.e();
                    ((AtomicBoolean) kt2Var.c).set(false);
                }
                vrf.a.clear();
                rtf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                jde jdeVar = (jde) this.c;
                ((yke) this.b).getClass();
                try {
                    jdeVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(jdeVar.c);
                    int i8 = swd.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    jdeVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                owf owfVar = (owf) this.b;
                fld fldVar2 = (fld) this.c;
                bl6 bl6Var3 = owf.X;
                vs vsVar3 = fldVar2.d;
                vpd vpdVar2 = fldVar2.f;
                vs vsVar4 = owfVar.F;
                kxf kxfVar2 = owfVar.H;
                if (!ef1.d(vsVar3, vsVar4)) {
                    owfVar.F = vsVar3;
                    kxfVar2.c();
                }
                double d3 = fldVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - owfVar.P) > 1.0E-7d) {
                    owfVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = fldVar2.b;
                if (z12 != owfVar.M) {
                    owfVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(fldVar2.h);
                bl6 bl6Var4 = owf.X;
                bl6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(owfVar.O));
                if (kxfVar2 != null && (z4 || owfVar.O)) {
                    kxfVar2.f();
                }
                int i9 = fldVar2.c;
                if (i9 != owfVar.R) {
                    owfVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                bl6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(owfVar.O));
                if (kxfVar2 != null && (z5 || owfVar.O)) {
                    kxfVar2.a();
                }
                int i10 = fldVar2.e;
                if (i10 != owfVar.S) {
                    owfVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                bl6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(owfVar.O));
                if (kxfVar2 != null && (z6 || owfVar.O)) {
                    kxfVar2.e();
                }
                if (!ef1.d(owfVar.Q, vpdVar2)) {
                    owfVar.Q = vpdVar2;
                }
                owfVar.O = false;
                return;
            default:
                owf owfVar2 = (owf) this.b;
                bl6 bl6Var5 = owf.X;
                String str2 = ((tkd) this.c).a;
                if (!ef1.d(str2, owfVar2.L)) {
                    owfVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                owf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(owfVar2.N));
                kxf kxfVar3 = owfVar2.H;
                if (kxfVar3 != null && (z7 || owfVar2.N)) {
                    kxfVar3.d();
                }
                owfVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                bn9 bn9Var = new bn9(l1e.class.getSimpleName(), (byte) 25);
                eza ezaVar = new eza((byte) 15, false);
                ((eza) bn9Var.d).c = ezaVar;
                bn9Var.d = ezaVar;
                ezaVar.b = (i68) this.c;
                return bn9Var.toString();
            default:
                return super.toString();
        }
    }

    public l1e(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public l1e(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
