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
public final class kv4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public kv4(cy5 cy5Var, yx5 yx5Var, int i) {
        this.a = (byte) 8;
        this.c = cy5Var;
        this.b = yx5Var;
    }

    @Override
    public final void run() {
        Throwable d;
        n57 n57Var;
        Exception exc;
        FileOutputStream x0;
        boolean z;
        Set set;
        fm5 fm5Var;
        fm5 fm5Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        byte b = this.a;
        FileOutputStream fileOutputStream = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                jv4 jv4Var = (jv4) obj;
                ib6 ib6Var = (ib6) obj2;
                if ((ib6Var instanceof u2) && (d = ((u2) ib6Var).d()) != null) {
                    jv4Var.o(d);
                    return;
                }
                try {
                    jv4Var.onSuccess(hyh.a(ib6Var));
                    return;
                } catch (ExecutionException e) {
                    jv4Var.o(e.getCause());
                    return;
                } catch (Throwable th) {
                    jv4Var.o(th);
                    return;
                }
            case 1:
                b9 b9Var = (b9) obj2;
                e9 e9Var = (e9) obj;
                p57 p57Var = e9Var.c;
                if (p57Var != null && (n57Var = p57Var.e) != null) {
                    n57Var.p(p57Var);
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
                ((Application) obj2).unregisterActivityLifecycleCallbacks((r9) obj);
                return;
            case 3:
                el0 el0Var = ((tk0) obj).p0;
                i3h i3hVar = el0Var.c;
                i3h i3hVar2 = i3hVar;
                if (i3hVar == null) {
                    ?? obj3 = new Object();
                    el0Var.c = obj3;
                    i3hVar2 = obj3;
                }
                i3hVar2.c((yk0) obj2);
                return;
            case 4:
                wu1 wu1Var = ((pt1) obj).b;
                if (this == wu1Var.g6) {
                    wu1Var.Fb((CharSequence) obj2, false);
                    wu1Var.g6 = null;
                    return;
                }
                return;
            case 5:
                ure ureVar = (ure) obj2;
                boolean z10 = ureVar.d.h;
                ureVar.setChecked(!z10);
                ig2 ig2Var = ((eg2) obj).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ig2Var.H;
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
                pm.a4(ig2Var.c);
                cg2 I0 = ig2Var.I0();
                ig2Var.N0();
                ig2Var.L0(I0);
                return;
            case 6:
                ad3 ad3Var = (ad3) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    yc3 yc3Var = (yc3) obj4;
                    ad3Var.B(yc3Var);
                    ad3Var.x.add(yc3Var);
                }
                arrayList.clear();
                ad3Var.v.remove(arrayList);
                return;
            case 7:
                ((c41) obj2).j();
                ((by3) obj).I = null;
                return;
            case 8:
                yx5 yx5Var = (yx5) obj2;
                rc9 rc9Var = yx5Var.e;
                cy5 cy5Var = (cy5) obj;
                RecyclerView recyclerView = cy5Var.L;
                if (recyclerView != null && recyclerView.K && !yx5Var.w && rc9Var.b() != -1) {
                    ac9 itemAnimator = cy5Var.L.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = cy5Var.J;
                        int size2 = arrayList2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            if (((yx5) arrayList2.get(i2)).x) {
                            }
                        }
                        cy5Var.y.r(rc9Var);
                        return;
                    }
                    cy5Var.L.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) obj2;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    if (arrayList3.get(i3) != null && ((ve2) arrayList3.get(i3)).a != null) {
                        ((ve2) arrayList3.get(i3)).a.n(0);
                    }
                }
                pm.h3(new mj6(this, arrayList3, (byte) 26));
                return;
            case 10:
                ((eq4) obj2).accept(obj);
                return;
            case 11:
                e84 e84Var = (e84) obj;
                iu5 iu5Var = (iu5) obj2;
                iu5Var.removeCallbacks(this);
                if (kt9.n0 == this) {
                    kt9.n0 = null;
                }
                e84Var.T0(iu5Var);
                e84Var.h1();
                return;
            case 12:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) obj;
                ArrayList arrayList4 = (ArrayList) obj2;
                shortcutInfoCompatSaverImpl.e(arrayList4);
                File file = shortcutInfoCompatSaverImpl.f;
                f17 f17Var = new f17(file);
                File file2 = (File) f17Var.c;
                try {
                    x0 = f17Var.x0();
                } catch (Exception e2) {
                    exc = e2;
                }
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(x0);
                    XmlSerializer newSerializer = Xml.newSerializer();
                    newSerializer.setOutput(bufferedOutputStream, "UTF_8");
                    newSerializer.startDocument(null, Boolean.TRUE);
                    newSerializer.startTag(null, "share_targets");
                    int size3 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj5 = arrayList4.get(i4);
                        i4++;
                        j9i.e(newSerializer, (cna) obj5);
                    }
                    newSerializer.endTag(null, "share_targets");
                    newSerializer.endDocument();
                    bufferedOutputStream.flush();
                    x0.flush();
                    try {
                        x0.getFD().sync();
                        z = true;
                    } catch (IOException unused) {
                        z = false;
                    }
                    if (!z) {
                        Log.e("AtomicFile", "Failed to sync file output stream");
                    }
                    try {
                        x0.close();
                    } catch (IOException e3) {
                        Log.e("AtomicFile", "Failed to close file output stream", e3);
                    }
                    f17.h0(file2, file);
                    return;
                } catch (Exception e4) {
                    exc = e4;
                    fileOutputStream = x0;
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
                    gp9.c("Failed to write to file ", file, exc);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl2 = (ShortcutInfoCompatSaverImpl) obj;
                cu cuVar = shortcutInfoCompatSaverImpl2.b;
                try {
                    ShortcutInfoCompatSaverImpl.f((File) obj2);
                    ShortcutInfoCompatSaverImpl.f(shortcutInfoCompatSaverImpl2.g);
                    cuVar.putAll(j9i.b(shortcutInfoCompatSaverImpl2.f, shortcutInfoCompatSaverImpl2.a));
                    shortcutInfoCompatSaverImpl2.e(new ArrayList(cuVar.values()));
                    return;
                } catch (Exception e6) {
                    Log.w("ShortcutInfoCompatSaver", "ShortcutInfoCompatSaver started with an exceptions ", e6);
                    return;
                }
            case 14:
                Bitmap bitmap = (Bitmap) obj2;
                String str = (String) obj;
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
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (IOException | OutOfMemoryError | RuntimeException e7) {
                        Log.wtf("ShortcutInfoCompatSaver", "Unable to write bitmap to file", e7);
                        v8f.h(c50.i("Unable to write bitmap to file ", str), e7);
                        return;
                    }
                }
                qf6.j("path is empty");
                return;
            case 15:
                gt2 gt2Var = (gt2) obj2;
                qfg qfgVar = (qfg) obj;
                f55 f55Var = qfgVar.f;
                w45 w45Var = qfgVar.a;
                ofg ofgVar = (ofg) f55Var.s.get(qfgVar.b);
                if (ofgVar != null) {
                    if (gt2Var.d()) {
                        qfgVar.e = true;
                        if (!w45Var.w()) {
                            try {
                                if (w45Var.w()) {
                                    set = w45Var.E;
                                } else {
                                    set = Collections.EMPTY_SET;
                                }
                                w45Var.j(null, set);
                                return;
                            } catch (SecurityException e8) {
                                Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                                w45Var.d("Failed to get service from broker.");
                                ofgVar.l(new gt2(10, null, null), null);
                                return;
                            }
                        } else if (qfgVar.e && (fm5Var = qfgVar.c) != null) {
                            w45Var.j(fm5Var, qfgVar.d);
                            return;
                        } else {
                            return;
                        }
                    }
                    ofgVar.l(gt2Var, null);
                    return;
                }
                return;
            case 16:
                dgg dggVar = (dgg) obj;
                xgg xggVar = (xgg) obj2;
                gt2 gt2Var2 = xggVar.b;
                if (gt2Var2.d()) {
                    ghg ghgVar = xggVar.c;
                    z6i.h(ghgVar);
                    gt2 gt2Var3 = ghgVar.c;
                    if (!gt2Var3.d()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(gt2Var3)), new Exception());
                        dggVar.k.b(gt2Var3);
                        dggVar.j.c();
                        return;
                    }
                    qfg qfgVar2 = dggVar.k;
                    IBinder iBinder = ghgVar.b;
                    if (iBinder == null) {
                        fm5Var2 = 0;
                    } else {
                        int i5 = h5.b;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        if (queryLocalInterface instanceof fm5) {
                            fm5Var2 = (fm5) queryLocalInterface;
                        } else {
                            fm5Var2 = new ycg(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                        }
                    }
                    Set set2 = dggVar.f;
                    qfgVar2.getClass();
                    if (fm5Var2 != 0 && set2 != null) {
                        qfgVar2.c = fm5Var2;
                        qfgVar2.d = set2;
                        if (qfgVar2.e) {
                            qfgVar2.a.j(fm5Var2, set2);
                        }
                    } else {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        qfgVar2.b(new gt2(4, null, null));
                    }
                } else {
                    dggVar.k.b(gt2Var2);
                }
                dggVar.j.c();
                return;
            case 17:
                Future future = (Future) obj2;
                if (!future.isDone() && !future.isCancelled()) {
                    Runnable runnable = (Runnable) obj;
                    future.cancel(true);
                    mug.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                zj0 zj0Var = exg.i;
                ((oj0) obj2).x(24, 7, zj0Var);
                hsg hsgVar = tsg.b;
                ((vj0) ((uf0) obj).b).d(zj0Var, cvg.e);
                return;
            case 19:
                ReferenceQueue referenceQueue = (ReferenceQueue) obj2;
                while (!((Set) obj).isEmpty()) {
                    try {
                        v0h v0hVar = (v0h) referenceQueue.remove();
                        if (v0hVar.a.remove(v0hVar)) {
                            v0hVar.clear();
                            v0hVar.b.getClass();
                        }
                    } catch (InterruptedException unused3) {
                    }
                }
                return;
            case 20:
                psg psgVar = ((isg) obj2).c;
                hjg hjgVar = (hjg) obj;
                ii6 ii6Var = psg.H;
                kt ktVar = hjgVar.d;
                tng tngVar = hjgVar.f;
                kt ktVar2 = psgVar.u;
                zui zuiVar = psgVar.E;
                if (!se1.d(ktVar, ktVar2)) {
                    psgVar.u = ktVar;
                    zuiVar.c();
                }
                double d2 = hjgVar.a;
                if (!Double.isNaN(d2) && Math.abs(d2 - psgVar.w) > 1.0E-7d) {
                    psgVar.w = d2;
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z11 = hjgVar.b;
                if (z11 != psgVar.x) {
                    psgVar.x = z11;
                    z2 = true;
                }
                ii6 ii6Var2 = psg.H;
                ii6Var2.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z2), Boolean.valueOf(psgVar.n));
                if (zuiVar != null && (z2 || psgVar.n)) {
                    zuiVar.f();
                }
                Double.isNaN(hjgVar.h);
                int i6 = hjgVar.c;
                if (i6 != psgVar.y) {
                    psgVar.y = i6;
                    z3 = true;
                } else {
                    z3 = false;
                }
                ii6Var2.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z3), Boolean.valueOf(psgVar.n));
                if (zuiVar != null && (z3 || psgVar.n)) {
                    zuiVar.a();
                }
                int i7 = hjgVar.e;
                if (i7 != psgVar.z) {
                    psgVar.z = i7;
                    z4 = true;
                } else {
                    z4 = false;
                }
                ii6Var2.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z4), Boolean.valueOf(psgVar.n));
                if (zuiVar != null && (z4 || psgVar.n)) {
                    zuiVar.e();
                }
                if (!se1.d(psgVar.A, tngVar)) {
                    psgVar.A = tngVar;
                }
                psgVar.n = false;
                return;
            case 21:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((Callable) obj2).call());
                    return;
                } catch (yj7 e9) {
                    taskCompletionSource.setException(e9);
                    return;
                } catch (Exception e10) {
                    taskCompletionSource.setException(new yj7("Internal error has occurred when executing ML Kit tasks", e10));
                    return;
                }
            case 22:
                gr2 gr2Var = (gr2) obj2;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) obj;
                int decrementAndGet = ((AtomicInteger) gr2Var.b).decrementAndGet();
                if (decrementAndGet >= 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6i.k(z5);
                if (decrementAndGet == 0) {
                    gr2Var.l();
                    ((AtomicBoolean) gr2Var.c).set(false);
                }
                kpi.a.clear();
                gri.a.clear();
                taskCompletionSource2.setResult(null);
                return;
            case 23:
                ebh ebhVar = (ebh) obj;
                ((tih) obj2).getClass();
                try {
                    ebhVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(ebhVar.c);
                    int i8 = qug.a;
                    obtain.writeInt(0);
                    obtain.writeByteArray(null);
                    ebhVar.b.transact(1, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e11) {
                    Log.e("WearableLS", "Failed to send a response back", e11);
                    return;
                }
            case 24:
                dui duiVar = (dui) obj2;
                hjg hjgVar2 = (hjg) obj;
                ii6 ii6Var3 = dui.X;
                kt ktVar3 = hjgVar2.d;
                tng tngVar2 = hjgVar2.f;
                kt ktVar4 = duiVar.F;
                zui zuiVar2 = duiVar.H;
                if (!se1.d(ktVar3, ktVar4)) {
                    duiVar.F = ktVar3;
                    zuiVar2.c();
                }
                double d3 = hjgVar2.a;
                if (!Double.isNaN(d3) && Math.abs(d3 - duiVar.P) > 1.0E-7d) {
                    duiVar.P = d3;
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z12 = hjgVar2.b;
                if (z12 != duiVar.M) {
                    duiVar.M = z12;
                    z6 = true;
                }
                Double.isNaN(hjgVar2.h);
                ii6 ii6Var4 = dui.X;
                ii6Var4.b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z6), Boolean.valueOf(duiVar.O));
                if (zuiVar2 != null && (z6 || duiVar.O)) {
                    zuiVar2.f();
                }
                int i9 = hjgVar2.c;
                if (i9 != duiVar.R) {
                    duiVar.R = i9;
                    z7 = true;
                } else {
                    z7 = false;
                }
                ii6Var4.b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z7), Boolean.valueOf(duiVar.O));
                if (zuiVar2 != null && (z7 || duiVar.O)) {
                    zuiVar2.a();
                }
                int i10 = hjgVar2.e;
                if (i10 != duiVar.S) {
                    duiVar.S = i10;
                    z8 = true;
                } else {
                    z8 = false;
                }
                ii6Var4.b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z8), Boolean.valueOf(duiVar.O));
                if (zuiVar2 != null && (z8 || duiVar.O)) {
                    zuiVar2.e();
                }
                if (!se1.d(duiVar.Q, tngVar2)) {
                    duiVar.Q = tngVar2;
                }
                duiVar.O = false;
                return;
            default:
                dui duiVar2 = (dui) obj2;
                ii6 ii6Var5 = dui.X;
                String str2 = ((vig) obj).a;
                if (!se1.d(str2, duiVar2.L)) {
                    duiVar2.L = str2;
                    z9 = true;
                } else {
                    z9 = false;
                }
                dui.X.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z9), Boolean.valueOf(duiVar2.N));
                zui zuiVar3 = duiVar2.H;
                if (zuiVar3 != null && (z9 || duiVar2.N)) {
                    zuiVar3.d();
                }
                duiVar2.N = false;
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                c27 c27Var = new c27(kv4.class.getSimpleName(), (byte) 6);
                oj3 oj3Var = new oj3((byte) 22, false);
                ((oj3) c27Var.d).c = oj3Var;
                c27Var.d = oj3Var;
                oj3Var.b = (jv4) this.c;
                return c27Var.toString();
            default:
                return super.toString();
        }
    }

    public kv4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public kv4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public kv4(Object obj, Parcelable parcelable, Object obj2, byte b) {
        this.a = b;
        this.b = parcelable;
        this.c = obj2;
    }
}
