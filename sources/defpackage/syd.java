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
public final class syd implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public syd(Object obj, Parcelable parcelable, Object obj2, byte b) {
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
        zm5 zm5Var;
        zm5 zm5Var2;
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
                b48 b48Var = (b48) this.c;
                xzd xzdVar = (xzd) this.b;
                if ((xzdVar instanceof zwd) && (d = ((zwd) xzdVar).d()) != null) {
                    b48Var.b(d);
                    return;
                }
                try {
                    if (xzdVar.isDone()) {
                        boolean z9 = false;
                        while (true) {
                            try {
                                Object obj = xzdVar.get();
                                if (z9) {
                                    Thread.currentThread().interrupt();
                                }
                                Integer num = (Integer) obj;
                                int intValue = num.intValue();
                                kvd kvdVar = (kvd) b48Var.e;
                                if (intValue > 0) {
                                    byte b = b48Var.b;
                                    fj0 a = pwd.a(num.intValue(), "Billing override value was set by a license tester.");
                                    kvdVar.F(93, b, a);
                                    ((lv2) b48Var.c).accept(a);
                                    return;
                                }
                                ((Runnable) b48Var.d).run();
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
                        throw new IllegalStateException(kdf.a("Future was expected to be done: %s", xzdVar));
                    }
                } catch (ExecutionException e) {
                    b48Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    b48Var.b(th2);
                    return;
                }
                break;
            case 1:
                ((p9) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = q9.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        q9.e.invoke(obj3, obj2, Boolean.FALSE);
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
                ((vq) ((vp8) this.b).b).k((Typeface) this.c);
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
                ((wb1) this.b).C((oi5) this.c);
                return;
            case 6:
                v86 v86Var = (v86) this.c;
                mz2 mz2Var = v86Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        ome.a(y44.a, th4);
                    }
                    Runnable f = v86Var.f();
                    if (f != null) {
                        this.b = f;
                        i2++;
                        if (i2 >= 16 && mz2Var.d(v86Var)) {
                            mz2Var.c(v86Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                ay ayVar = (ay) this.c;
                Object obj5 = this.b;
                boolean z10 = ayVar.c.get();
                tgd tgdVar = ayVar.e;
                if (z10) {
                    if (tgdVar.h == ayVar) {
                        SystemClock.uptimeMillis();
                        tgdVar.h = null;
                        tgdVar.a();
                    }
                } else if (tgdVar.g != ayVar) {
                    if (tgdVar.h == ayVar) {
                        SystemClock.uptimeMillis();
                        tgdVar.h = null;
                        tgdVar.a();
                    }
                } else if (!tgdVar.c) {
                    SystemClock.uptimeMillis();
                    tgdVar.g = null;
                    df6 df6Var = tgdVar.a;
                    if (df6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            df6Var.i(obj5);
                        } else {
                            df6Var.g(obj5);
                        }
                    }
                }
                ayVar.b = 3;
                return;
            case 8:
                ((wb1) this.c).C((q74) this.b);
                return;
            case 9:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList2);
                File file = shortcutInfoCompatSaverImpl.f;
                z17 z17Var = new z17(file);
                File file2 = (File) z17Var.c;
                try {
                    A0 = z17Var.A0();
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
                        k7f.e(newSerializer, (kra) obj6);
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
                    z17.m0(file2, file);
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
                    zv9.c("Failed to write to file ", file, exc);
                    return;
                }
            case 10:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                ct ctVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    ctVar.putAll(k7f.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(ctVar.values()));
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
                        ucc.g(a10.i("Unable to write bitmap to file ", str), e8);
                        return;
                    }
                }
                zf6.i("path is empty");
                return;
            case 12:
                su2 su2Var = (su2) this.b;
                ted tedVar = (ted) this.c;
                g45 g45Var = tedVar.f;
                w35 w35Var = tedVar.a;
                red redVar = (red) g45Var.s.get(tedVar.b);
                if (redVar != null) {
                    if (su2Var.c()) {
                        tedVar.e = true;
                        if (!w35Var.w()) {
                            try {
                                if (w35Var.w()) {
                                    set = w35Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                w35Var.j(null, set);
                                return;
                            } catch (SecurityException e9) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e9);
                                w35Var.d("Failed to get service from broker.");
                                redVar.l(new su2(10, null, null), null);
                                return;
                            }
                        } else if (tedVar.e && (zm5Var = tedVar.c) != null) {
                            w35Var.j(zm5Var, tedVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    redVar.l(su2Var, null);
                    return;
                }
                return;
            case 13:
                ffd ffdVar = (ffd) this.c;
                zfd zfdVar = (zfd) this.b;
                su2 su2Var2 = zfdVar.b;
                if (su2Var2.c()) {
                    jgd jgdVar = zfdVar.c;
                    n4f.h(jgdVar);
                    su2 su2Var3 = jgdVar.c;
                    if (!su2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(su2Var3)), new Exception());
                        ffdVar.k.b(su2Var3);
                        ffdVar.j.c();
                        return;
                    }
                    ted tedVar2 = ffdVar.k;
                    IBinder iBinder = jgdVar.b;
                    if (iBinder == null) {
                        zm5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof zm5) {
                            zm5Var2 = (zm5) queryLocalInterface;
                        } else {
                            zm5Var2 = new bcd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = ffdVar.f;
                    tedVar2.getClass();
                    if (zm5Var2 != 0 && set2 != null) {
                        tedVar2.c = zm5Var2;
                        tedVar2.d = set2;
                        if (tedVar2.e) {
                            tedVar2.a.j(zm5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        tedVar2.b(new su2(4, null, null));
                    }
                } else {
                    ffdVar.k.b(su2Var2);
                }
                ffdVar.j.c();
                return;
            case 14:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    wtd.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                fj0 fj0Var = pwd.i;
                ((ti0) this.b).y(24, 7, fj0Var);
                srd srdVar = esd.b;
                ((aj0) ((bh0) this.c).b).b(fj0Var, mud.e);
                return;
            case 16:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        i0e i0eVar = (i0e) referenceQueue.remove();
                        if (i0eVar.a.remove(i0eVar)) {
                            i0eVar.clear();
                            i0eVar.b.getClass();
                        }
                    } catch (InterruptedException unused4) {
                    }
                }
                return;
            case 17:
                asd asdVar = ((trd) this.b).c;
                lid lidVar = (lid) this.c;
                ui6 ui6Var = asd.H;
                js jsVar = lidVar.d;
                cnd cndVar = lidVar.f;
                js jsVar2 = asdVar.u;
                ruf rufVar = asdVar.E;
                if (!re1.d(jsVar, jsVar2)) {
                    asdVar.u = jsVar;
                    rufVar.c();
                }
                double d2 = lidVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - asdVar.w) > 1.0E-7d) {
                    asdVar.w = d2;
                    z = true;
                } else {
                    z = false;
                }
                boolean z11 = lidVar.b;
                if (z11 != asdVar.x) {
                    asdVar.x = z11;
                    z = true;
                }
                ui6 ui6Var2 = asd.H;
                ui6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(asdVar.n));
                if (rufVar != null && (z || asdVar.n)) {
                    rufVar.f();
                }
                Double.isNaN(lidVar.h);
                int i6 = lidVar.c;
                if (i6 != asdVar.y) {
                    asdVar.y = i6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                ui6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(asdVar.n));
                if (rufVar != null && (z2 || asdVar.n)) {
                    rufVar.a();
                }
                int i7 = lidVar.e;
                if (i7 != asdVar.z) {
                    asdVar.z = i7;
                    z3 = true;
                } else {
                    z3 = false;
                }
                ui6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(asdVar.n));
                if (rufVar != null && (z3 || asdVar.n)) {
                    rufVar.e();
                }
                if (!re1.d(asdVar.A, cndVar)) {
                    asdVar.A = cndVar;
                }
                asdVar.n = false;
                return;
            case 18:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (bl7 e10) {
                    taskCompletionSource.setException(e10);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource.setException(new bl7("Internal error has occurred when executing ML Kit tasks", e11));
                    return;
                }
            case 19:
                qs2 qs2Var = (qs2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) qs2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z8 = false;
                }
                n4f.k(z8);
                if (decrementAndGet == 0) {
                    qs2Var.e();
                    ((AtomicBoolean) qs2Var.c).set(false);
                }
                bpf.a.clear();
                xqf.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 20:
                qae qaeVar = (qae) this.c;
                ((fie) this.b).getClass();
                try {
                    qaeVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(qaeVar.c);
                    int i8 = aud.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    qaeVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e12) {
                    Log.e("WearableLS", "Failed to send a response back", e12);
                    return;
                }
            case 21:
                utf utfVar = (utf) this.b;
                lid lidVar2 = (lid) this.c;
                ui6 ui6Var3 = utf.X;
                js jsVar3 = lidVar2.d;
                cnd cndVar2 = lidVar2.f;
                js jsVar4 = utfVar.F;
                ruf rufVar2 = utfVar.H;
                if (!re1.d(jsVar3, jsVar4)) {
                    utfVar.F = jsVar3;
                    rufVar2.c();
                }
                double d3 = lidVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - utfVar.P) > 1.0E-7d) {
                    utfVar.P = d3;
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = lidVar2.b;
                if (z12 != utfVar.M) {
                    utfVar.M = z12;
                    z4 = true;
                }
                Double.isNaN(lidVar2.h);
                ui6 ui6Var4 = utf.X;
                ui6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(utfVar.O));
                if (rufVar2 != null && (z4 || utfVar.O)) {
                    rufVar2.f();
                }
                int i9 = lidVar2.c;
                if (i9 != utfVar.R) {
                    utfVar.R = i9;
                    z5 = true;
                } else {
                    z5 = false;
                }
                ui6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(utfVar.O));
                if (rufVar2 != null && (z5 || utfVar.O)) {
                    rufVar2.a();
                }
                int i10 = lidVar2.e;
                if (i10 != utfVar.S) {
                    utfVar.S = i10;
                    z6 = true;
                } else {
                    z6 = false;
                }
                ui6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(utfVar.O));
                if (rufVar2 != null && (z6 || utfVar.O)) {
                    rufVar2.e();
                }
                if (!re1.d(utfVar.Q, cndVar2)) {
                    utfVar.Q = cndVar2;
                }
                utfVar.O = false;
                return;
            default:
                utf utfVar2 = (utf) this.b;
                ui6 ui6Var5 = utf.X;
                String str2 = ((zhd) this.c).a;
                if (!re1.d(str2, utfVar2.L)) {
                    utfVar2.L = str2;
                    z7 = true;
                } else {
                    z7 = false;
                }
                utf.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(utfVar2.N));
                ruf rufVar3 = utfVar2.H;
                if (rufVar3 != null && (z7 || utfVar2.N)) {
                    rufVar3.d();
                }
                utfVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                du9 du9Var = new du9(syd.class.getSimpleName(), (byte) 23);
                wqb wqbVar = new wqb((byte) 12, false);
                ((wqb) du9Var.d).c = wqbVar;
                du9Var.d = wqbVar;
                wqbVar.b = (b48) this.c;
                return du9Var.toString();
            default:
                return super.toString();
        }
    }

    public syd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public syd(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
