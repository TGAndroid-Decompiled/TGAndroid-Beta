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
public final class ay4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ay4(n16 n16Var, j16 j16Var, int i) {
        this.a = (byte) 8;
        this.c = n16Var;
        this.b = j16Var;
    }

    @Override
    public final void run() {
        n97 n97Var;
        Exception exc;
        FileOutputStream r0;
        boolean z;
        Set set;
        lp5 lp5Var;
        lp5 lp5Var2;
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
                zx4 zx4Var = (zx4) this.c;
                we6 we6Var = (we6) this.b;
                if (we6Var instanceof t2) {
                    t2 t2Var = (t2) we6Var;
                    if (t2Var instanceof o2) {
                        Object obj = t2Var.a;
                        if (obj instanceof j2) {
                            th = ((j2) obj).a;
                        }
                    }
                    if (th != null) {
                        zx4Var.h(th);
                        return;
                    }
                }
                try {
                    zx4Var.onSuccess(uph.a(we6Var));
                    return;
                } catch (ExecutionException e) {
                    zx4Var.h(e.getCause());
                    return;
                } catch (Throwable th2) {
                    zx4Var.h(th2);
                    return;
                }
            case 1:
                z8 z8Var = (z8) this.b;
                c9 c9Var = (c9) this.c;
                p97 p97Var = c9Var.c;
                if (p97Var != null && (n97Var = p97Var.e) != null) {
                    n97Var.n(p97Var);
                }
                View view = (View) c9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!z8Var.b()) {
                        if (z8Var.e != null) {
                            z8Var.d(0, 0, false, false);
                        }
                    }
                    c9Var.M = z8Var;
                }
                c9Var.O = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((p9) this.c);
                return;
            case 3:
                kl0 kl0Var = ((zk0) this.c).p0;
                nvg nvgVar = kl0Var.c;
                nvg nvgVar2 = nvgVar;
                if (nvgVar == null) {
                    ?? obj2 = new Object();
                    kl0Var.c = obj2;
                    nvgVar2 = obj2;
                }
                nvgVar2.c((el0) this.b);
                return;
            case 4:
                yv1 yv1Var = ((nu1) this.c).b;
                if (this == yv1Var.g6) {
                    yv1Var.Fb((CharSequence) this.b, false);
                    yv1Var.g6 = null;
                    return;
                }
                return;
            case 5:
                sie sieVar = (sie) this.b;
                boolean z10 = sieVar.d.h;
                sieVar.setChecked(!z10);
                vh2 vh2Var = ((rh2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = vh2Var.H;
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
                nm.a4(vh2Var.c);
                ph2 I0 = vh2Var.I0();
                vh2Var.N0();
                vh2Var.L0(I0);
                return;
            case 6:
                re3 re3Var = (re3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    pe3 pe3Var = (pe3) obj3;
                    re3Var.B(pe3Var);
                    re3Var.x.add(pe3Var);
                }
                arrayList.clear();
                re3Var.v.remove(arrayList);
                return;
            case 7:
                ((o41) this.b).j();
                ((sz3) this.c).I = null;
                return;
            case 8:
                j16 j16Var = (j16) this.b;
                ci9 ci9Var = j16Var.e;
                n16 n16Var = (n16) this.c;
                RecyclerView recyclerView = n16Var.L;
                if (recyclerView != null && recyclerView.K && !j16Var.w && ci9Var.b() != -1) {
                    lh9 itemAnimator = n16Var.L.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = n16Var.J;
                        int size2 = arrayList2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            if (((j16) arrayList2.get(i2)).x) {
                            }
                        }
                        n16Var.y.r(ci9Var);
                        return;
                    }
                    n16Var.L.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    if (arrayList3.get(i3) != null && ((hg2) arrayList3.get(i3)).a != null) {
                        ((hg2) arrayList3.get(i3)).a.n(0);
                    }
                }
                nm.h3(new dn6(this, arrayList3, (byte) 26));
                return;
            case 10:
                ((ss4) this.b).accept(this.c);
                return;
            case 11:
                fa4 fa4Var = (fa4) this.c;
                sx5 sx5Var = (sx5) this.b;
                sx5Var.removeCallbacks(this);
                if (iz9.n0 == this) {
                    iz9.n0 = null;
                }
                fa4Var.T0(sx5Var);
                fa4Var.h1();
                return;
            case 12:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                shortcutInfoCompatSaverImpl.e(arrayList4);
                File file = shortcutInfoCompatSaverImpl.f;
                d57 d57Var = new d57(file);
                File file2 = (File) d57Var.c;
                try {
                    r0 = d57Var.r0();
                } catch (Exception e2) {
                    exc = e2;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(r0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj4 = arrayList4.get(i4);
                        i4++;
                        g1i.e(newSerializer, (uta) obj4);
                    }
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    r0.flush();
                    try {
                        r0.getFD().sync();
                        z = true;
                    } catch (IOException unused) {
                        z = false;
                    }
                    if (!z) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        r0.close();
                    } catch (IOException e3) {
                        Log.e("AtomicFile", "Failed to close file output stream", e3);
                    }
                    d57.e0(file2, file);
                    return;
                } catch (Exception e4) {
                    exc = e4;
                    fileOutputStream = r0;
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
                    yu9.d("Failed to write to file ", file, exc);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) this.c;
                bu buVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) this.b);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    buVar.putAll(g1i.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(buVar.values()));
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
                        cze.g(h50.i("Unable to write bitmap to file ", str), e7);
                        return;
                    }
                }
                ej6.j("path is empty");
                return;
            case 15:
                wu2 wu2Var = (wu2) this.b;
                a8g a8gVar = (a8g) this.c;
                a85 a85Var = a8gVar.f;
                q75 q75Var = a8gVar.a;
                y7g y7gVar = (y7g) a85Var.s.get(a8gVar.b);
                if (y7gVar != null) {
                    if (wu2Var.d()) {
                        a8gVar.e = true;
                        if (!q75Var.w()) {
                            try {
                                if (q75Var.w()) {
                                    set = q75Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                q75Var.j(null, set);
                                return;
                            } catch (SecurityException e8) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                                q75Var.d("Failed to get service from broker.");
                                y7gVar.l(new wu2(10, null, null), null);
                                return;
                            }
                        } else if (a8gVar.e && (lp5Var = a8gVar.c) != null) {
                            q75Var.j(lp5Var, a8gVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    y7gVar.l(wu2Var, null);
                    return;
                }
                return;
            case 16:
                m8g m8gVar = (m8g) this.c;
                g9g g9gVar = (g9g) this.b;
                wu2 wu2Var2 = g9gVar.b;
                if (wu2Var2.d()) {
                    r9g r9gVar = g9gVar.c;
                    ryh.h(r9gVar);
                    wu2 wu2Var3 = r9gVar.c;
                    if (!wu2Var3.d()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(wu2Var3)), new Exception());
                        m8gVar.k.b(wu2Var3);
                        m8gVar.j.c();
                        return;
                    }
                    a8g a8gVar2 = m8gVar.k;
                    IBinder iBinder = r9gVar.b;
                    if (iBinder == null) {
                        lp5Var2 = 0;
                    } else {
                        int i5 = f5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof lp5) {
                            lp5Var2 = (lp5) queryLocalInterface;
                        } else {
                            lp5Var2 = new i5g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = m8gVar.f;
                    a8gVar2.getClass();
                    if (lp5Var2 != 0 && set2 != null) {
                        a8gVar2.c = lp5Var2;
                        a8gVar2.d = set2;
                        if (a8gVar2.e) {
                            a8gVar2.a.j(lp5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        a8gVar2.b(new wu2(4, null, null));
                    }
                } else {
                    m8gVar.k.b(wu2Var2);
                }
                m8gVar.j.c();
                return;
            case 17:
                Future future = (Future) this.b;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) this.c;
                    future.cancel(true);
                    xmg.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                fk0 fk0Var = qpg.i;
                ((uj0) this.b).x(24, 7, fk0Var);
                rkg rkgVar = elg.b;
                ((bk0) ((ag0) this.c).b).e(fk0Var, nng.e);
                return;
            case 19:
                ReferenceQueue referenceQueue = (ReferenceQueue) this.b;
                while (!((Set) this.c).isEmpty()) {
                    try {
                        htg htgVar = (htg) referenceQueue.remove();
                        if (htgVar.a.remove(htgVar)) {
                            htgVar.clear();
                            htgVar.b.getClass();
                        }
                    } catch (InterruptedException unused3) {
                    }
                }
                return;
            case 20:
                alg algVar = ((skg) this.b).c;
                rbg rbgVar = (rbg) this.c;
                zl6 zl6Var = alg.H;
                ht htVar = rbgVar.d;
                egg eggVar = rbgVar.f;
                ht htVar2 = algVar.u;
                oni oniVar = algVar.E;
                if (!hf1.d(htVar, htVar2)) {
                    algVar.u = htVar;
                    oniVar.c();
                }
                double d = rbgVar.a;
                if (!Double.isNaN(d) && Math.abs(d - algVar.w) > 1.0E-7d) {
                    algVar.w = d;
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z11 = rbgVar.b;
                if (z11 != algVar.x) {
                    algVar.x = z11;
                    z2 = true;
                }
                zl6 zl6Var2 = alg.H;
                zl6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(algVar.n));
                if (oniVar != null && (z2 || algVar.n)) {
                    oniVar.f();
                }
                Double.isNaN(rbgVar.h);
                int i6 = rbgVar.c;
                if (i6 != algVar.y) {
                    algVar.y = i6;
                    z3 = true;
                } else {
                    z3 = false;
                }
                zl6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(algVar.n));
                if (oniVar != null && (z3 || algVar.n)) {
                    oniVar.a();
                }
                int i7 = rbgVar.e;
                if (i7 != algVar.z) {
                    algVar.z = i7;
                    z4 = true;
                } else {
                    z4 = false;
                }
                zl6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(algVar.n));
                if (oniVar != null && (z4 || algVar.n)) {
                    oniVar.e();
                }
                if (!hf1.d(algVar.A, eggVar)) {
                    algVar.A = eggVar;
                }
                algVar.n = false;
                return;
            case 21:
                Callable callable = (Callable) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                try {
                    taskCompletionSource.setResult(callable.call());
                    return;
                } catch (eo7 e9) {
                    taskCompletionSource.setException(e9);
                    return;
                } catch (Exception e10) {
                    taskCompletionSource.setException(new eo7("Internal error has occurred when executing ML Kit tasks", e10));
                    return;
                }
            case 22:
                ws2 ws2Var = (ws2) this.b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.c;
                int decrementAndGet = ((AtomicInteger) ws2Var.b).decrementAndGet();
                if (decrementAndGet < 0) {
                    z9 = false;
                }
                ryh.k(z9);
                if (decrementAndGet == 0) {
                    ws2Var.l();
                    ((AtomicBoolean) ws2Var.c).set(false);
                }
                zhi.a.clear();
                vji.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 23:
                q3h q3hVar = (q3h) this.c;
                ((fbh) this.b).getClass();
                try {
                    q3hVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(q3hVar.c);
                    int i8 = bng.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    q3hVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e11) {
                    Log.e("WearableLS", "Failed to send a response back", e11);
                    return;
                }
            case 24:
                smi smiVar = (smi) this.b;
                rbg rbgVar2 = (rbg) this.c;
                zl6 zl6Var3 = smi.X;
                ht htVar3 = rbgVar2.d;
                egg eggVar2 = rbgVar2.f;
                ht htVar4 = smiVar.F;
                oni oniVar2 = smiVar.H;
                if (!hf1.d(htVar3, htVar4)) {
                    smiVar.F = htVar3;
                    oniVar2.c();
                }
                double d2 = rbgVar2.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - smiVar.P) > 1.0E-7d) {
                    smiVar.P = d2;
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z12 = rbgVar2.b;
                if (z12 != smiVar.M) {
                    smiVar.M = z12;
                    z5 = true;
                }
                Double.isNaN(rbgVar2.h);
                zl6 zl6Var4 = smi.X;
                zl6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z5), Boolean.valueOf(smiVar.O));
                if (oniVar2 != null && (z5 || smiVar.O)) {
                    oniVar2.f();
                }
                int i9 = rbgVar2.c;
                if (i9 != smiVar.R) {
                    smiVar.R = i9;
                    z6 = true;
                } else {
                    z6 = false;
                }
                zl6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(smiVar.O));
                if (oniVar2 != null && (z6 || smiVar.O)) {
                    oniVar2.a();
                }
                int i10 = rbgVar2.e;
                if (i10 != smiVar.S) {
                    smiVar.S = i10;
                    z7 = true;
                } else {
                    z7 = false;
                }
                zl6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(smiVar.O));
                if (oniVar2 != null && (z7 || smiVar.O)) {
                    oniVar2.e();
                }
                if (!hf1.d(smiVar.Q, eggVar2)) {
                    smiVar.Q = eggVar2;
                }
                smiVar.O = false;
                return;
            default:
                smi smiVar2 = (smi) this.b;
                zl6 zl6Var5 = smi.X;
                String str2 = ((fbg) this.c).a;
                if (!hf1.d(str2, smiVar2.L)) {
                    smiVar2.L = str2;
                    z8 = true;
                } else {
                    z8 = false;
                }
                smi.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z8), Boolean.valueOf(smiVar2.N));
                oni oniVar3 = smiVar2.H;
                if (oniVar3 != null && (z8 || smiVar2.N)) {
                    oniVar3.d();
                }
                smiVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                cc7 cc7Var = new cc7(ay4.class.getSimpleName(), (byte) 3);
                ey3 ey3Var = new ey3((byte) 20, false);
                ((ey3) cc7Var.d).c = ey3Var;
                cc7Var.d = ey3Var;
                ey3Var.b = (zx4) this.c;
                return cc7Var.toString();
            default:
                return super.toString();
        }
    }

    public ay4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ay4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ay4(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }
}
