package defpackage;

import android.app.Application;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlSerializer;
public final class f25 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public f25(m76 m76Var, i76 i76Var, int i) {
        this.a = (byte) 8;
        this.c = m76Var;
        this.b = i76Var;
    }

    @Override
    public final void run() {
        of7 of7Var;
        Exception exc;
        boolean z;
        Set set;
        hv5 hv5Var;
        hv5 hv5Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Throwable th = null;
        FileOutputStream fileOutputStream = null;
        th = null;
        boolean z9 = true;
        switch (this.a) {
            case 0:
                e25 e25Var = (e25) this.c;
                dl6 dl6Var = (dl6) this.b;
                if (dl6Var instanceof t2) {
                    t2 t2Var = (t2) dl6Var;
                    if (t2Var instanceof o2) {
                        Object obj = t2Var.a;
                        if (obj instanceof j2) {
                            th = ((j2) obj).a;
                        }
                    }
                    if (th != null) {
                        e25Var.g(th);
                        return;
                    }
                }
                try {
                    e25Var.onSuccess(ybf.a(dl6Var));
                    return;
                } catch (ExecutionException e) {
                    e25Var.g(e.getCause());
                    return;
                } catch (Throwable th2) {
                    e25Var.g(th2);
                    return;
                }
            case 1:
                b9 b9Var = (b9) this.b;
                e9 e9Var = (e9) this.c;
                qf7 qf7Var = e9Var.c;
                if (qf7Var != null && (of7Var = qf7Var.e) != null) {
                    of7Var.P1(qf7Var);
                }
                View view = (View) e9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!b9Var.b()) {
                        if (b9Var.e != null) {
                            b9Var.d(0, 0, false, false);
                        }
                    }
                    e9Var.M = b9Var;
                }
                e9Var.O = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((r9) this.c);
                return;
            case 3:
                hm0 hm0Var = ((wl0) this.c).p0;
                mhe mheVar = hm0Var.c;
                mhe mheVar2 = mheVar;
                if (mheVar == null) {
                    ?? obj2 = new Object();
                    hm0Var.c = obj2;
                    mheVar2 = obj2;
                }
                mheVar2.c((bm0) this.b);
                return;
            case 4:
                yx1 yx1Var = ((iw1) this.c).b;
                if (this == yx1Var.f6) {
                    yx1Var.Bb((CharSequence) this.b, false);
                    yx1Var.f6 = null;
                    return;
                }
                return;
            case 5:
                f5c f5cVar = (f5c) this.b;
                boolean z10 = f5cVar.d.h;
                f5cVar.setChecked(!z10);
                qk2 qk2Var = ((mk2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = qk2Var.H;
                tL_chatBannedRights.send_media = z10;
                tL_chatBannedRights.send_gifs = z10;
                tL_chatBannedRights.send_inline = z10;
                tL_chatBannedRights.send_games = z10;
                tL_chatBannedRights.send_photos = z10;
                tL_chatBannedRights.send_videos = z10;
                tL_chatBannedRights.send_stickers = z10;
                tL_chatBannedRights.send_audios = z10;
                tL_chatBannedRights.send_docs = z10;
                tL_chatBannedRights.send_voices = z10;
                tL_chatBannedRights.send_roundvideos = z10;
                tL_chatBannedRights.embed_links = z10;
                tL_chatBannedRights.send_polls = z10;
                tL_chatBannedRights.send_reactions = z10;
                cn.Z3(qk2Var.c);
                kk2 I0 = qk2Var.I0();
                qk2Var.N0();
                qk2Var.L0(I0);
                return;
            case 6:
                th3 th3Var = (th3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    rh3 rh3Var = (rh3) obj3;
                    th3Var.B(rh3Var);
                    th3Var.x.add(rh3Var);
                }
                arrayList.clear();
                th3Var.v.remove(arrayList);
                return;
            case 7:
                ((w51) this.b).j();
                ((y24) this.c).I = null;
                return;
            case 8:
                i76 i76Var = (i76) this.b;
                vp9 vp9Var = i76Var.e;
                m76 m76Var = (m76) this.c;
                RecyclerView recyclerView = m76Var.L;
                if (recyclerView != null && recyclerView.K && !i76Var.w && vp9Var.b() != -1) {
                    ep9 itemAnimator = m76Var.L.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = m76Var.J;
                        int size2 = arrayList2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            if (((i76) arrayList2.get(i2)).x) {
                            }
                        }
                        m76Var.y.r(vp9Var);
                        return;
                    }
                    m76Var.L.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    if (arrayList3.get(i3) != null && ((bj2) arrayList3.get(i3)).a != null) {
                        ((bj2) arrayList3.get(i3)).a.n(0);
                    }
                }
                cn.g3(new kt6(this, arrayList3, (byte) 24));
                return;
            case 10:
                ((ww4) this.b).accept(this.c);
                return;
            case 11:
                ae4 ae4Var = (ae4) this.c;
                p36 p36Var = (p36) this.b;
                p36Var.removeCallbacks(this);
                if (f7a.m0 == this) {
                    f7a.m0 = null;
                }
                ae4Var.T0(p36Var);
                ae4Var.h1();
                return;
            case 12:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList4);
                File file = shortcutInfoCompatSaverImpl.f;
                bb7 bb7Var = new bb7(file);
                File file2 = (File) bb7Var.c;
                try {
                    FileOutputStream D0 = bb7Var.D0();
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(D0);
                        XmlSerializer newSerializer = Xml.newSerializer();
                        newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                        newSerializer.startDocument(null, Boolean.TRUE);
                        newSerializer.startTag(null, "share_targets");
                        int size3 = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            onf.e(newSerializer, (h3b) obj4);
                        }
                        newSerializer.endTag(null, "share_targets");
                        newSerializer.endDocument();
                        bufferedOutputStream.flush();
                        D0.flush();
                        try {
                            D0.getFD().sync();
                            z = true;
                        } catch (IOException unused) {
                            z = false;
                        }
                        if (!z) {
                            Log.e("AtomicFile", "Failed to sync file output stream");
                        }
                        try {
                            D0.close();
                        } catch (IOException e2) {
                            Log.e("AtomicFile", "Failed to close file output stream", e2);
                        }
                        bb7.p0(file2, file);
                        return;
                    } catch (Exception e3) {
                        exc = e3;
                        fileOutputStream = D0;
                        Log.e("ShortcutInfoCompatSaver", "Failed to write to file " + file, exc);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.getFD().sync();
                            } catch (IOException unused2) {
                                Log.e("AtomicFile", "Failed to sync file output stream");
                            }
                            try {
                                fileOutputStream.close();
                            } catch (IOException e4) {
                                Log.e("AtomicFile", "Failed to close file output stream", e4);
                            }
                            if (!file2.delete()) {
                                Log.e("AtomicFile", "Failed to delete new file " + file2);
                            }
                        }
                        ov9.c("Failed to write to file ", file, exc);
                        return;
                    }
                } catch (Exception e5) {
                    exc = e5;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                ru ruVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    ruVar.putAll(onf.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(ruVar.values()));
                    return;
                } catch (Exception e6) {
                    Log.w("ShortcutInfoCompatSaver", "ShortcutInfoCompatSaver started with an exceptions ", e6);
                    return;
                }
            case 14:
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
                        } catch (Throwable th3) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (IOException | OutOfMemoryError | RuntimeException e7) {
                        Log.wtf("ShortcutInfoCompatSaver", "Unable to write bitmap to file", e7);
                        w5c.i(y50.i("Unable to write bitmap to file ", str), e7);
                        return;
                    }
                }
                wo6.j("path is empty");
                return;
            case 15:
                vx2 vx2Var = (vx2) this.b;
                qud qudVar = (qud) this.c;
                hc5 hc5Var = qudVar.f;
                yb5 yb5Var = qudVar.a;
                oud oudVar = (oud) hc5Var.s.get(qudVar.b);
                if (oudVar != null) {
                    if (vx2Var.d()) {
                        qudVar.e = true;
                        if (!yb5Var.w()) {
                            try {
                                if (yb5Var.w()) {
                                    set = yb5Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                yb5Var.j(null, set);
                                return;
                            } catch (SecurityException e8) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                                yb5Var.d("Failed to get service from broker.");
                                oudVar.l(new vx2(10, null, null), null);
                                return;
                            }
                        } else if (qudVar.e && (hv5Var = qudVar.c) != null) {
                            yb5Var.j(hv5Var, qudVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    oudVar.l(vx2Var, null);
                    return;
                }
                return;
            case 16:
                cvd cvdVar = (cvd) this.c;
                wvd wvdVar = (wvd) this.b;
                vx2 vx2Var2 = wvdVar.b;
                if (vx2Var2.d()) {
                    hwd hwdVar = wvdVar.c;
                    zkf.h(hwdVar);
                    vx2 vx2Var3 = hwdVar.c;
                    if (!vx2Var3.d()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(vx2Var3)), new Exception());
                        cvdVar.k.b(vx2Var3);
                        cvdVar.j.c();
                        return;
                    }
                    qud qudVar2 = cvdVar.k;
                    IBinder iBinder = hwdVar.b;
                    if (iBinder == null) {
                        hv5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof hv5) {
                            hv5Var2 = (hv5) queryLocalInterface;
                        } else {
                            hv5Var2 = new yrd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = cvdVar.f;
                    qudVar2.getClass();
                    if (hv5Var2 != 0 && set2 != null) {
                        qudVar2.c = hv5Var2;
                        qudVar2.d = set2;
                        if (qudVar2.e) {
                            qudVar2.a.j(hv5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        qudVar2.b(new vx2(4, null, null));
                    }
                } else {
                    cvdVar.k.b(vx2Var2);
                }
                cvdVar.j.c();
                return;
            case 17:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    o9e.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                bl0 bl0Var = hce.i;
                ((qk0) this.b).x(24, 7, bl0Var);
                j7e j7eVar = v7e.b;
                ((xk0) ((wg0) this.c).b).b(bl0Var, eae.e);
                return;
            case 19:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        age ageVar = (age) referenceQueue.remove();
                        if (ageVar.a.remove(ageVar)) {
                            ageVar.clear();
                            ageVar.b.getClass();
                        }
                    } catch (InterruptedException unused3) {
                    }
                }
                return;
            case 20:
                r7e r7eVar = ((k7e) this.b).c;
                kyd kydVar = (kyd) this.c;
                sr6 sr6Var = r7e.H;
                xt xtVar = kydVar.d;
                v2e v2eVar = kydVar.f;
                xt xtVar2 = r7eVar.u;
                gag gagVar = r7eVar.E;
                if (!vg1.d(xtVar, xtVar2)) {
                    r7eVar.u = xtVar;
                    gagVar.c();
                }
                double d = kydVar.a;
                if (!Double.isNaN(d) && Math.abs(d - r7eVar.w) > 1.0E-7d) {
                    r7eVar.w = d;
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z11 = kydVar.b;
                if (z11 != r7eVar.x) {
                    r7eVar.x = z11;
                    z2 = true;
                }
                sr6 sr6Var2 = r7e.H;
                sr6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(r7eVar.n));
                if (gagVar != null && (z2 || r7eVar.n)) {
                    gagVar.f();
                }
                Double.isNaN(kydVar.h);
                int i6 = kydVar.c;
                if (i6 != r7eVar.y) {
                    r7eVar.y = i6;
                    z3 = true;
                } else {
                    z3 = false;
                }
                sr6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(r7eVar.n));
                if (gagVar != null && (z3 || r7eVar.n)) {
                    gagVar.a();
                }
                int i7 = kydVar.e;
                if (i7 != r7eVar.z) {
                    r7eVar.z = i7;
                    z4 = true;
                } else {
                    z4 = false;
                }
                sr6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(r7eVar.n));
                if (gagVar != null && (z4 || r7eVar.n)) {
                    gagVar.e();
                }
                if (!vg1.d(r7eVar.A, v2eVar)) {
                    r7eVar.A = v2eVar;
                }
                r7eVar.n = false;
                return;
            case 21:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (gu7 e9) {
                    taskCompletionSource.setException(e9);
                    return;
                } catch (Exception e10) {
                    taskCompletionSource.setException(new gu7("Internal error has occurred when executing ML Kit tasks", e10));
                    return;
                }
            case 22:
                sv2 sv2Var = (sv2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) sv2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z9 = false;
                }
                zkf.k(z9);
                if (decrementAndGet == 0) {
                    sv2Var.l();
                    ((AtomicBoolean) sv2Var.c).set(false);
                }
                r4g.a.clear();
                n6g.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 23:
                iqe iqeVar = (iqe) this.c;
                ((xxe) this.b).getClass();
                try {
                    iqeVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(iqeVar.c);
                    int i8 = s9e.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    iqeVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e11) {
                    Log.e("WearableLS", "Failed to send a response back", e11);
                    return;
                }
            case 24:
                k9g k9gVar = (k9g) this.b;
                kyd kydVar2 = (kyd) this.c;
                sr6 sr6Var3 = k9g.X;
                xt xtVar3 = kydVar2.d;
                v2e v2eVar2 = kydVar2.f;
                xt xtVar4 = k9gVar.F;
                gag gagVar2 = k9gVar.H;
                if (!vg1.d(xtVar3, xtVar4)) {
                    k9gVar.F = xtVar3;
                    gagVar2.c();
                }
                double d2 = kydVar2.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - k9gVar.P) > 1.0E-7d) {
                    k9gVar.P = d2;
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z12 = kydVar2.b;
                if (z12 != k9gVar.M) {
                    k9gVar.M = z12;
                    z5 = true;
                }
                Double.isNaN(kydVar2.h);
                sr6 sr6Var4 = k9g.X;
                sr6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(k9gVar.O));
                if (gagVar2 != null && (z5 || k9gVar.O)) {
                    gagVar2.f();
                }
                int i9 = kydVar2.c;
                if (i9 != k9gVar.R) {
                    k9gVar.R = i9;
                    z6 = true;
                } else {
                    z6 = false;
                }
                sr6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(k9gVar.O));
                if (gagVar2 != null && (z6 || k9gVar.O)) {
                    gagVar2.a();
                }
                int i10 = kydVar2.e;
                if (i10 != k9gVar.S) {
                    k9gVar.S = i10;
                    z7 = true;
                } else {
                    z7 = false;
                }
                sr6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(k9gVar.O));
                if (gagVar2 != null && (z7 || k9gVar.O)) {
                    gagVar2.e();
                }
                if (!vg1.d(k9gVar.Q, v2eVar2)) {
                    k9gVar.Q = v2eVar2;
                }
                k9gVar.O = false;
                return;
            default:
                k9g k9gVar2 = (k9g) this.b;
                sr6 sr6Var5 = k9g.X;
                String str2 = ((yxd) this.c).a;
                if (!vg1.d(str2, k9gVar2.L)) {
                    k9gVar2.L = str2;
                    z8 = true;
                } else {
                    z8 = false;
                }
                k9g.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z8), Boolean.valueOf(k9gVar2.N));
                gag gagVar3 = k9gVar2.H;
                if (gagVar3 != null && (z8 || k9gVar2.N)) {
                    gagVar3.d();
                }
                k9gVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                b73 b73Var = new b73(f25.class.getSimpleName());
                aj4 aj4Var = new aj4((byte) 15, false);
                ((aj4) b73Var.d).c = aj4Var;
                b73Var.d = aj4Var;
                aj4Var.b = (e25) this.c;
                return b73Var.toString();
            default:
                return super.toString();
        }
    }

    public f25(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public f25(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public f25(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }
}
