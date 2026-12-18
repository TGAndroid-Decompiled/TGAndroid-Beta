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
public final class a15 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public a15(e66 e66Var, a66 a66Var, int i) {
        this.a = (byte) 8;
        this.c = e66Var;
        this.b = a66Var;
    }

    @Override
    public final void run() {
        be7 be7Var;
        Exception exc;
        FileOutputStream B0;
        boolean z;
        Set set;
        au5 au5Var;
        au5 au5Var2;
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
                z05 z05Var = (z05) this.c;
                uj6 uj6Var = (uj6) this.b;
                if (uj6Var instanceof t2) {
                    t2 t2Var = (t2) uj6Var;
                    if (t2Var instanceof o2) {
                        Object obj = t2Var.a;
                        if (obj instanceof j2) {
                            th = ((j2) obj).a;
                        }
                    }
                    if (th != null) {
                        z05Var.g(th);
                        return;
                    }
                }
                try {
                    z05Var.onSuccess(l9f.a(uj6Var));
                    return;
                } catch (ExecutionException e) {
                    z05Var.g(e.getCause());
                    return;
                } catch (Throwable th2) {
                    z05Var.g(th2);
                    return;
                }
            case 1:
                b9 b9Var = (b9) this.b;
                e9 e9Var = (e9) this.c;
                de7 de7Var = e9Var.c;
                if (de7Var != null && (be7Var = de7Var.e) != null) {
                    be7Var.c1(de7Var);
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
                hl0 hl0Var = ((wk0) this.c).p0;
                wee weeVar = hl0Var.c;
                wee weeVar2 = weeVar;
                if (weeVar == null) {
                    ?? obj2 = new Object();
                    hl0Var.c = obj2;
                    weeVar2 = obj2;
                }
                weeVar2.c((bl0) this.b);
                return;
            case 4:
                zw1 zw1Var = ((kv1) this.c).b;
                if (this == zw1Var.e6) {
                    zw1Var.yb((CharSequence) this.b, false);
                    zw1Var.e6 = null;
                    return;
                }
                return;
            case 5:
                e3c e3cVar = (e3c) this.b;
                boolean z10 = e3cVar.d.h;
                e3cVar.setChecked(!z10);
                mj2 mj2Var = ((ij2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = mj2Var.H;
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
                cm.Y3(mj2Var.c);
                gj2 I0 = mj2Var.I0();
                mj2Var.N0();
                mj2Var.L0(I0);
                return;
            case 6:
                pg3 pg3Var = (pg3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ng3 ng3Var = (ng3) obj3;
                    pg3Var.B(ng3Var);
                    pg3Var.x.add(ng3Var);
                }
                arrayList.clear();
                pg3Var.v.remove(arrayList);
                return;
            case 7:
                ((w41) this.b).j();
                ((q14) this.c).I = null;
                return;
            case 8:
                a66 a66Var = (a66) this.b;
                co9 co9Var = a66Var.e;
                e66 e66Var = (e66) this.c;
                RecyclerView recyclerView = e66Var.L;
                if (recyclerView != null && recyclerView.K && !a66Var.w && co9Var.b() != -1) {
                    ln9 itemAnimator = e66Var.L.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = e66Var.J;
                        int size2 = arrayList2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            if (((a66) arrayList2.get(i2)).x) {
                            }
                        }
                        e66Var.y.r(co9Var);
                        return;
                    }
                    e66Var.L.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    if (arrayList3.get(i3) != null && ((xh2) arrayList3.get(i3)).a != null) {
                        ((xh2) arrayList3.get(i3)).a.m(0);
                    }
                }
                cm.f3(new ps6(this, arrayList3, (byte) 22));
                return;
            case 10:
                ((sv4) this.b).accept(this.c);
                return;
            case 11:
                vc4 vc4Var = (vc4) this.c;
                i26 i26Var = (i26) this.b;
                i26Var.removeCallbacks(this);
                if (r5a.m0 == this) {
                    r5a.m0 = null;
                }
                vc4Var.T0(i26Var);
                vc4Var.h1();
                return;
            case 12:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList4);
                File file = shortcutInfoCompatSaverImpl.f;
                p97 p97Var = new p97(file);
                File file2 = (File) p97Var.c;
                try {
                    B0 = p97Var.B0();
                } catch (Exception e2) {
                    exc = e2;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(B0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj4 = arrayList4.get(i4);
                        i4++;
                        blf.e(newSerializer, (t1b) obj4);
                    }
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    B0.flush();
                    try {
                        B0.getFD().sync();
                        z = true;
                    } catch (IOException unused) {
                        z = false;
                    }
                    if (!z) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        B0.close();
                    } catch (IOException e3) {
                        Log.e("AtomicFile", "Failed to close file output stream", e3);
                    }
                    p97.m0(file2, file);
                    return;
                } catch (Exception e4) {
                    exc = e4;
                    fileOutputStream = B0;
                    Log.e("ShortcutInfoCompatSaver", "Failed to write to file " + file, exc);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.getFD().sync();
                        } catch (IOException unused2) {
                            Log.e("AtomicFile", "Failed to sync file output stream");
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            Log.e("AtomicFile", "Failed to close file output stream", e5);
                        }
                        if (!file2.delete()) {
                            Log.e("AtomicFile", "Failed to delete new file " + file2);
                        }
                    }
                    xt9.c("Failed to write to file ", file, exc);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                rt rtVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    rtVar.putAll(blf.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(rtVar.values()));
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
                        nhc.k(y40.i("Unable to write bitmap to file ", str), e7);
                        return;
                    }
                }
                nn6.k("path is empty");
                return;
            case 15:
                sw2 sw2Var = (sw2) this.b;
                dsd dsdVar = (dsd) this.c;
                za5 za5Var = dsdVar.f;
                oa5 oa5Var = dsdVar.a;
                bsd bsdVar = (bsd) za5Var.s.get(dsdVar.b);
                if (bsdVar != null) {
                    if (sw2Var.c()) {
                        dsdVar.e = true;
                        if (!oa5Var.w()) {
                            try {
                                if (oa5Var.w()) {
                                    set = oa5Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                oa5Var.j(null, set);
                                return;
                            } catch (SecurityException e8) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                                oa5Var.d("Failed to get service from broker.");
                                bsdVar.l(new sw2(10, null, null), null);
                                return;
                            }
                        } else if (dsdVar.e && (au5Var = dsdVar.c) != null) {
                            oa5Var.j(au5Var, dsdVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    bsdVar.l(sw2Var, null);
                    return;
                }
                return;
            case 16:
                psd psdVar = (psd) this.c;
                jtd jtdVar = (jtd) this.b;
                sw2 sw2Var2 = jtdVar.b;
                if (sw2Var2.c()) {
                    utd utdVar = jtdVar.c;
                    mif.h(utdVar);
                    sw2 sw2Var3 = utdVar.c;
                    if (!sw2Var3.c()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(sw2Var3)), new Exception());
                        psdVar.k.b(sw2Var3);
                        psdVar.j.c();
                        return;
                    }
                    dsd dsdVar2 = psdVar.k;
                    IBinder iBinder = utdVar.b;
                    if (iBinder == null) {
                        au5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof au5) {
                            au5Var2 = (au5) queryLocalInterface;
                        } else {
                            au5Var2 = new kpd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = psdVar.f;
                    dsdVar2.getClass();
                    if (au5Var2 != 0 && set2 != null) {
                        dsdVar2.c = au5Var2;
                        dsdVar2.d = set2;
                        if (dsdVar2.e) {
                            dsdVar2.a.j(au5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        dsdVar2.b(new sw2(4, null, null));
                    }
                } else {
                    psdVar.k.b(sw2Var2);
                }
                psdVar.j.c();
                return;
            case 17:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    z6e.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                bk0 bk0Var = s9e.i;
                ((qj0) this.b).x(24, 7, bk0Var);
                u4e u4eVar = g5e.b;
                ((xj0) ((xh0) this.c).b).b(bk0Var, p7e.e);
                return;
            case 19:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        jde jdeVar = (jde) referenceQueue.remove();
                        if (jdeVar.a.remove(jdeVar)) {
                            jdeVar.clear();
                            jdeVar.b.getClass();
                        }
                    } catch (InterruptedException unused3) {
                    }
                }
                return;
            case 20:
                c5e c5eVar = ((v4e) this.b).c;
                wvd wvdVar = (wvd) this.c;
                jq6 jq6Var = c5e.H;
                ws wsVar = wvdVar.d;
                h0e h0eVar = wvdVar.f;
                ws wsVar2 = c5eVar.u;
                u7g u7gVar = c5eVar.E;
                if (!vf1.d(wsVar, wsVar2)) {
                    c5eVar.u = wsVar;
                    u7gVar.c();
                }
                double d = wvdVar.a;
                if (!Double.isNaN(d) && Math.abs(d - c5eVar.w) > 1.0E-7d) {
                    c5eVar.w = d;
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z11 = wvdVar.b;
                if (z11 != c5eVar.x) {
                    c5eVar.x = z11;
                    z2 = true;
                }
                jq6 jq6Var2 = c5e.H;
                jq6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(c5eVar.n));
                if (u7gVar != null && (z2 || c5eVar.n)) {
                    u7gVar.f();
                }
                Double.isNaN(wvdVar.h);
                int i6 = wvdVar.c;
                if (i6 != c5eVar.y) {
                    c5eVar.y = i6;
                    z3 = true;
                } else {
                    z3 = false;
                }
                jq6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(c5eVar.n));
                if (u7gVar != null && (z3 || c5eVar.n)) {
                    u7gVar.a();
                }
                int i7 = wvdVar.e;
                if (i7 != c5eVar.z) {
                    c5eVar.z = i7;
                    z4 = true;
                } else {
                    z4 = false;
                }
                jq6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(c5eVar.n));
                if (u7gVar != null && (z4 || c5eVar.n)) {
                    u7gVar.e();
                }
                if (!vf1.d(c5eVar.A, h0eVar)) {
                    c5eVar.A = h0eVar;
                }
                c5eVar.n = false;
                return;
            case 21:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (us7 e9) {
                    taskCompletionSource.setException(e9);
                    return;
                } catch (Exception e10) {
                    taskCompletionSource.setException(new us7("Internal error has occurred when executing ML Kit tasks", e10));
                    return;
                }
            case 22:
                pu2 pu2Var = (pu2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) pu2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z9 = false;
                }
                mif.k(z9);
                if (decrementAndGet == 0) {
                    pu2Var.l();
                    ((AtomicBoolean) pu2Var.c).set(false);
                }
                f2g.a.clear();
                b4g.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 23:
                tne tneVar = (tne) this.c;
                ((jve) this.b).getClass();
                try {
                    tneVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(tneVar.c);
                    int i8 = d7e.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    tneVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e11) {
                    Log.e("WearableLS", "Failed to send a response back", e11);
                    return;
                }
            case 24:
                y6g y6gVar = (y6g) this.b;
                wvd wvdVar2 = (wvd) this.c;
                jq6 jq6Var3 = y6g.X;
                ws wsVar3 = wvdVar2.d;
                h0e h0eVar2 = wvdVar2.f;
                ws wsVar4 = y6gVar.F;
                u7g u7gVar2 = y6gVar.H;
                if (!vf1.d(wsVar3, wsVar4)) {
                    y6gVar.F = wsVar3;
                    u7gVar2.c();
                }
                double d2 = wvdVar2.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - y6gVar.P) > 1.0E-7d) {
                    y6gVar.P = d2;
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z12 = wvdVar2.b;
                if (z12 != y6gVar.M) {
                    y6gVar.M = z12;
                    z5 = true;
                }
                Double.isNaN(wvdVar2.h);
                jq6 jq6Var4 = y6g.X;
                jq6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(y6gVar.O));
                if (u7gVar2 != null && (z5 || y6gVar.O)) {
                    u7gVar2.f();
                }
                int i9 = wvdVar2.c;
                if (i9 != y6gVar.R) {
                    y6gVar.R = i9;
                    z6 = true;
                } else {
                    z6 = false;
                }
                jq6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(y6gVar.O));
                if (u7gVar2 != null && (z6 || y6gVar.O)) {
                    u7gVar2.a();
                }
                int i10 = wvdVar2.e;
                if (i10 != y6gVar.S) {
                    y6gVar.S = i10;
                    z7 = true;
                } else {
                    z7 = false;
                }
                jq6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(y6gVar.O));
                if (u7gVar2 != null && (z7 || y6gVar.O)) {
                    u7gVar2.e();
                }
                if (!vf1.d(y6gVar.Q, h0eVar2)) {
                    y6gVar.Q = h0eVar2;
                }
                y6gVar.O = false;
                return;
            default:
                y6g y6gVar2 = (y6g) this.b;
                jq6 jq6Var5 = y6g.X;
                String str2 = ((kvd) this.c).a;
                if (!vf1.d(str2, y6gVar2.L)) {
                    y6gVar2.L = str2;
                    z8 = true;
                } else {
                    z8 = false;
                }
                y6g.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z8), Boolean.valueOf(y6gVar2.N));
                u7g u7gVar3 = y6gVar2.H;
                if (u7gVar3 != null && (z8 || y6gVar2.N)) {
                    u7gVar3.d();
                }
                y6gVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                re3 re3Var = new re3(a15.class.getSimpleName(), (byte) 28);
                bb4 bb4Var = new bb4((byte) 16, false);
                ((bb4) re3Var.d).c = bb4Var;
                re3Var.d = bb4Var;
                bb4Var.b = (z05) this.c;
                return re3Var.toString();
            default:
                return super.toString();
        }
    }

    public a15(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public a15(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public a15(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }
}
