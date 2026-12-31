package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.MediaMetadata;
import android.media.metrics.LogSessionId;
import android.media.session.MediaSession;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public class f17 implements ce6, j7b, m12, kab, wk2, q25, r25, b99, vf7, ne8 {
    public static int e;
    public static volatile f17 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final az2 n = new az2((byte) 0);
    public static final wa r = new wa((byte) 29);
    public static final r03 s = new Object();
    public static final byte[] w = new byte[0];
    public static final xd6 x = new xd6(0, -9223372036854775807L);
    public static final xd6 y = new xd6(2, -9223372036854775807L);
    public static final xd6 H = new xd6(3, -9223372036854775807L);

    public f17(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        s07 s07Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = fkb.b;
                    Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent.setPackage(context.getPackageName());
                    List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                    if (queryBroadcastReceivers.size() == 1) {
                        ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                        componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                    } else if (queryBroadcastReceivers.size() > 1) {
                        Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                    }
                    componentName = componentName2;
                    if (componentName == null) {
                        Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
                    }
                }
                if (componentName != null && pendingIntent == null) {
                    Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent2.setComponent(componentName);
                    if (Build.VERSION.SDK_INT >= 31) {
                        i = 33554432;
                    } else {
                        i = 0;
                    }
                    pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, i);
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 29) {
                    s07Var = new s07(context, str);
                    this.b = s07Var;
                } else if (i3 >= 28) {
                    s07Var = new s07(context, str);
                    this.b = s07Var;
                } else {
                    s07Var = new s07(context, str);
                    this.b = s07Var;
                }
                s07 s07Var2 = s07Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                m0(new r07((byte) 1), new Handler(mainLooper));
                s07Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new nw3(context, s07Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            qf6.j("tag must not be null or empty");
            throw null;
        }
        qf6.j("context must not be null");
        throw null;
    }

    public static void B(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(f17.class.getClassLoader());
        }
    }

    public static f17 K(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new f17(context);
                }
            }
        }
        return f;
    }

    public static int c0(int i, int i2, byte[] bArr) {
        return (((bArr[i] & 255) - i2) >>> 31) | ((((bArr[i + 1] & 255) - i2) >>> 31) << 1) | ((((bArr[i + 2] & 255) - i2) >>> 31) << 2) | ((((bArr[i + 3] & 255) - i2) >>> 31) << 3) | ((((bArr[i + 4] & 255) - i2) >>> 31) << 4) | ((((bArr[i + 5] & 255) - i2) >>> 31) << 5) | ((((bArr[i + 6] & 255) - i2) >>> 31) << 6) | ((((bArr[i + 7] & 255) - i2) >>> 31) << 7);
    }

    public static void e0(xf4 xf4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                xf4Var.b(str, "aqs.".concat(str2)).createNewFile();
            } catch (IOException e2) {
                Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
            }
        }
    }

    public static void h0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
        }
    }

    public static final void r() {
        if (!((Boolean) new q03(0, s, r03.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void s() {
        if (!((Boolean) new q03(0, s, r03.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static Bundle z0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        B(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public final Object A(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (pdi.b()) {
            try {
                pdi.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                at5 at5Var = (at5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = at5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            A(cls2, hashSet);
                        }
                    }
                }
                obj = at5Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } else {
                obj = hashMap.get(cls);
            }
            return obj;
        }
        String name = cls.getName();
        throw new IllegalStateException("Cannot initialize " + name + ". Cycle detected.");
    }

    @Override
    public final void A0() {
        byte b = this.a;
    }

    @Override
    public final synchronized void C() {
        ((mo6) this.c).C();
    }

    @Override
    public final boolean C0() {
        return false;
    }

    public final java.lang.Object D(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f17.D(android.graphics.Bitmap):java.lang.Object");
    }

    @Override
    public final void E(t25 t25Var) {
        ((pmf) this.d).f(new hf1(this, t25Var, (byte) 0), true);
    }

    @Override
    public final synchronized void F(t25 t25Var, long j) {
        ((mo6) this.c).z(t25Var, j);
    }

    public il0 G() {
        int[] iArr;
        mm6 mm6Var = (mm6) this.b;
        int i = mm6Var.a;
        int i2 = mm6Var.b;
        il0 il0Var = new il0(i, i2);
        if (((byte[]) this.c).length < i) {
            this.c = new byte[i];
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            iArr = (int[]) this.d;
            if (i4 >= 32) {
                break;
            }
            iArr[i4] = 0;
            i4++;
        }
        for (int i5 = 1; i5 < 5; i5++) {
            byte[] b = mm6Var.b((i2 * i5) / 5, (byte[]) this.c);
            int i6 = (i << 2) / 5;
            for (int i7 = i / 5; i7 < i6; i7++) {
                int i8 = (b[i7] & 255) >> 3;
                iArr[i8] = iArr[i8] + 1;
            }
        }
        int length = iArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            if (i13 > i9) {
                i11 = i12;
                i9 = i13;
            }
            if (i13 > i10) {
                i10 = i13;
            }
        }
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 - i11;
            int i18 = iArr[i16] * i17 * i17;
            if (i18 > i15) {
                i14 = i16;
                i15 = i18;
            }
        }
        if (i11 <= i14) {
            int i19 = i11;
            i11 = i14;
            i14 = i19;
        }
        if (i11 - i14 > length / 16) {
            int i20 = i11 - 1;
            int i21 = -1;
            int i22 = i20;
            while (i20 > i14) {
                int i23 = i20 - i14;
                int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
                if (i24 > i21) {
                    i22 = i20;
                    i21 = i24;
                }
                i20--;
            }
            int i25 = i22 << 3;
            byte[] a = mm6Var.a();
            int[] iArr2 = il0Var.d;
            int i26 = il0Var.c;
            int i27 = i >>> 5;
            int i28 = i & 31;
            int i29 = 0;
            while (i29 < i2) {
                int i30 = i29 * i;
                int i31 = i29 * i26;
                int i32 = i3;
                while (i32 < i27) {
                    iArr2[i31 + i32] = c0(i30, i25, a) | (c0(i30 + 8, i25, a) << 8) | (c0(i30 + 16, i25, a) << 16) | (c0(i30 + 24, i25, a) << 24);
                    i32++;
                    i30 += 32;
                }
                if (i28 != 0) {
                    int i33 = 0;
                    for (int i34 = 0; i34 < i28; i34++) {
                        i33 |= (((a[i30 + i34] & 255) - i25) >>> 31) << i34;
                    }
                    iArr2[i31 + i27] = i33;
                }
                i29++;
                i3 = 0;
            }
            return il0Var;
        }
        throw fs7.a();
    }

    @Override
    public final boolean G1() {
        switch (this.a) {
            case 12:
                return true;
            default:
                return false;
        }
    }

    public final View H(int i) {
        return ((RecyclerView) ((fx6) this.b).b).getChildAt(L(i));
    }

    public final int I() {
        return ((RecyclerView) ((fx6) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    @Override
    public final void I0(Object obj) {
        byte b = this.a;
    }

    public final long J() {
        ec3 ec3Var = (ec3) this.d;
        if (ec3Var != null) {
            return ec3Var.d;
        }
        return -1L;
    }

    @Override
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b = this.a;
    }

    public final int L(int i) {
        hh2 hh2Var = (hh2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((fx6) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int B = i - (i2 - hh2Var.B(i2));
                if (B == 0) {
                    while (hh2Var.E(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += B;
            }
            return -1;
        }
        return -1;
    }

    public final View M(int i) {
        return ((RecyclerView) ((fx6) this.b).b).getChildAt(i);
    }

    public final int N() {
        return ((RecyclerView) ((fx6) this.b).b).getChildCount();
    }

    public final boolean O() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean O1() {
        return false;
    }

    public final void P(View view) {
        ((ArrayList) this.d).add(view);
        fx6 fx6Var = (fx6) this.b;
        rc9 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) fx6Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = fqf.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.O0.add(X);
                return;
            }
            WeakHashMap weakHashMap2 = fqf.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void Q(defpackage.l73 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.e19 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f17.Q(l73, android.net.Uri, java.util.Map, long, long, e19):void");
    }

    public final boolean R() {
        if (((yd6) this.c) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void S() {
        ((y32) this.c).i0.E();
    }

    @Override
    public final void V(s8d s8dVar) {
        byte b = this.a;
    }

    @Override
    public final boolean Z() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a() {
        ((uq1) this.b).c(false);
        ((iu1) this.d).a.presentFragment((wu1) this.c);
    }

    @Override
    public final gb3 b(qq4 qq4Var, LogSessionId logSessionId) {
        gb3 b = ((ac3) this.b).b(qq4Var, logSessionId);
        this.c = b.c();
        return b;
    }

    @Override
    public final void c() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            yd6 yd6Var = (yd6) this.c;
            if (yd6Var != null) {
                int i = yd6Var.a;
                IOException iOException2 = yd6Var.e;
                if (iOException2 != null && yd6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final boolean d() {
        return ((ac3) this.b).d();
    }

    @Override
    public final void d0(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            y32 y32Var = (y32) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            s12 s12Var = y32Var.d;
            if (!hashMap.isEmpty() && y32Var.i0 != null && !y32Var.c0) {
                y32Var.c0 = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof ds6) {
                        ds6 ds6Var = (ds6) obj;
                        String str2 = ds6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = ds6Var.I;
                        }
                        obj2.e = ds6Var.c;
                        obj2.f = ds6Var.g;
                        obj2.k = ds6Var.s;
                        obj2.o = ds6Var.b;
                        CharSequence charSequence = ds6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = ds6Var.n;
                        obj2.j = ds6Var.r;
                        obj2.h = ds6Var.x;
                    }
                }
                sk.X(s12Var.Q2, s12Var.j0(), arrayList2.size() + s12Var.e0(), new k32(y32Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final boolean f() {
        return false;
    }

    public final void f0(ae6 ae6Var) {
        ee9 ee9Var = (ee9) this.b;
        yd6 yd6Var = (yd6) this.c;
        if (yd6Var != null) {
            yd6Var.a(true);
        }
        if (ae6Var != null) {
            ee9Var.execute(new bt3(ae6Var, (byte) 27));
        }
        c85 c85Var = ee9Var.b;
        ee9Var.a.shutdown();
    }

    @Override
    public final gb3 g(qq4 qq4Var, LogSessionId logSessionId) {
        gb3 g = ((ac3) this.b).g(qq4Var, logSessionId);
        this.d = g.c();
        return g;
    }

    public final void g0() {
        RecyclerView recyclerView;
        int i;
        ((hh2) this.c).J();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((fx6) this.b).b;
            if (size < 0) {
                break;
            }
            rc9 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.O0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = fqf.a;
                    view.setImportantForAccessibility(i2);
                }
                X.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    @Override
    public final void h() {
        ((uq1) this.b).c(false);
        ((iu1) this.d).a.presentFragment((wu1) this.c);
    }

    public final void i(int i, View view, boolean z) {
        int L;
        RecyclerView recyclerView = (RecyclerView) ((fx6) this.b).b;
        if (i < 0) {
            L = recyclerView.getChildCount();
        } else {
            L = L(i);
        }
        ((hh2) this.c).G(L, z);
        if (z) {
            P(view);
        }
        recyclerView.addView(view, L);
        rc9 X = RecyclerView.X(view);
        recyclerView.k0(view);
        vb9 vb9Var = recyclerView.x;
        if (vb9Var != null && X != null) {
            vb9Var.y(X);
        }
        ArrayList arrayList = recyclerView.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ec9) recyclerView.T.get(size)).c(view);
            }
        }
    }

    public final void j(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int L;
        RecyclerView recyclerView = (RecyclerView) ((fx6) this.b).b;
        if (i < 0) {
            L = recyclerView.getChildCount();
        } else {
            L = L(i);
        }
        ((hh2) this.c).G(L, z);
        if (z) {
            P(view);
        }
        rc9 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        RecyclerView.c(recyclerView, view, L, layoutParams);
    }

    @Override
    public final synchronized void k() {
        ((mo6) this.c).B();
    }

    public final void k0(boolean z) {
        ((s07) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw zo6.l(it);
    }

    @Override
    public final void l() {
        w09 w09Var = ((rt) ((View) this.b)).f;
        if (w09Var != null) {
            w09Var.a(true, true);
        }
        bm6 bm6Var = ((tt) this.d).a;
        szc szcVar = (szc) this.c;
        bm6Var.k(szcVar.set.id, szcVar);
    }

    public final void l0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            scg.i("Null backendName");
        }
    }

    @Override
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        meb mebVar;
        switch (this.a) {
            case 12:
                String str = (String) this.c;
                us0 us0Var = (us0) this.d;
                long j3 = us0Var.d;
                s12 s12Var = (s12) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.s1;
                if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
                    HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
                    chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
                    if (selectedPhotos.size() == 1) {
                        Object next = selectedPhotos.values().iterator().next();
                        if (next instanceof ds6) {
                            bbb l = bbb.l((ds6) next);
                            l.J0 = j3;
                            l.K0 = str;
                            l.z();
                            neb D = neb.D(us0Var.a.getParentActivity(), us0Var.b);
                            RectF rectF = D.L;
                            WindowManager.LayoutParams layoutParams = D.h;
                            int i5 = D.c;
                            WindowManager windowManager = D.f;
                            if (!D.d) {
                                if (gg7.w1(i5).B2()) {
                                    rzg.b(i5);
                                } else {
                                    D.z0 = j3;
                                    D.A0 = str;
                                    D.y0 = false;
                                    D.e = false;
                                    D.G2 = false;
                                    if (windowManager != null && (mebVar = D.n) != null && mebVar.getParent() == null) {
                                        pm.x3(windowManager, D.n, layoutParams);
                                        windowManager.addView(D.n, layoutParams);
                                        D.g0();
                                    }
                                    D.O1 = l;
                                    l.J0 = j3;
                                    l.K0 = str;
                                    D.S1 = l.K ? 1 : 0;
                                    D.w0.g = false;
                                    D.N = false;
                                    Point point = pm.q;
                                    rectF.set(0.0f, pm.M(100.0f), point.x, pm.M(100.0f) + point.y);
                                    D.K = pm.M(8.0f);
                                    D.r.c();
                                    beb bebVar = D.l0;
                                    boolean z5 = D.N;
                                    if (!z5 && z5) {
                                        i4 = -14737633;
                                    } else {
                                        i4 = 0;
                                    }
                                    bebVar.setBackgroundColor(i4);
                                    D.r.setTranslationX(0.0f);
                                    D.r.setTranslationY(0.0f);
                                    D.r.b(0.0f);
                                    D.r.setScaleX(1.0f);
                                    D.r.setScaleY(1.0f);
                                    D.O = 0.0f;
                                    pm.i2(D.b);
                                    bbb bbbVar = D.O1;
                                    if (bbbVar != null) {
                                        D.g1.setText(bbbVar.C0);
                                    }
                                    D.J(1, false);
                                    D.l0(-1, false, false);
                                    D.f1.b(false, false);
                                    D.f1.b(true, true);
                                    D.e(1.0f, true, new xcb(D, (byte) 26));
                                    D.b();
                                }
                            }
                            pm.i3(new is0(s12Var, (byte) 0), 400L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                yjf yjfVar = (yjf) this.c;
                e eVar = (e) this.b;
                l51 l51Var = (l51) this.d;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = l51Var.s1;
                if (i == 15) {
                    sk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new v62(yjfVar, (byte) 0), null);
                } else if (i == 7 || i == 8) {
                    HashMap<Object, Object> selectedPhotos2 = chatAttachAlertPhotoLayout2.getSelectedPhotos();
                    ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout2.getSelectedPhotosOrder();
                    if (selectedPhotosOrder.size() > 0) {
                        Object obj = selectedPhotos2.get(selectedPhotosOrder.get(0));
                        ?? obj2 = new Object();
                        String str2 = null;
                        if (obj instanceof ds6) {
                            ds6 ds6Var = (ds6) obj;
                            String str3 = ds6Var.h;
                            if (str3 != null) {
                                obj2.c = str3;
                            } else {
                                obj2.c = ds6Var.I;
                            }
                            obj2.e = ds6Var.c;
                            obj2.f = ds6Var.g;
                            obj2.k = ds6Var.s;
                            obj2.p = ds6Var.d();
                            obj2.z = ds6Var.m;
                            obj2.q = true;
                            obj2.o = ds6Var.b;
                            CharSequence charSequence = ds6Var.a;
                            if (charSequence != null) {
                                str2 = charSequence.toString();
                            }
                            obj2.d = str2;
                            obj2.i = ds6Var.n;
                            obj2.j = ds6Var.r;
                            obj2.h = ds6Var.x;
                            obj2.v = ds6Var.S;
                            obj2.y = ds6Var;
                        } else if (obj instanceof hs6) {
                            hs6 hs6Var = (hs6) obj;
                            String str4 = hs6Var.h;
                            if (str4 != null) {
                                obj2.c = str4;
                            } else {
                                obj2.l = hs6Var;
                            }
                            obj2.e = hs6Var.c;
                            obj2.f = hs6Var.g;
                            obj2.k = hs6Var.s;
                            CharSequence charSequence2 = hs6Var.I;
                            if (charSequence2 != null) {
                                str2 = charSequence2.toString();
                            }
                            obj2.d = str2;
                            obj2.i = hs6Var.n;
                            obj2.j = hs6Var.r;
                            obj2.h = hs6Var.x;
                            pmb pmbVar = hs6Var.N;
                            if (pmbVar != null && hs6Var.H) {
                                obj2.m = pmbVar;
                                obj2.n = hs6Var.O;
                            }
                            System.currentTimeMillis();
                        }
                        yjfVar.a(new nm8(obj2));
                    }
                }
                l51Var.V(true);
                return;
        }
    }

    @Override
    public final void m(ArrayList arrayList) {
        switch (this.a) {
            case 16:
                md1 md1Var = (md1) this.c;
                if (md1Var.getParent() == null) {
                    ((hd1) this.d).b.A();
                    return;
                } else {
                    md1Var.setSegments(arrayList);
                    return;
                }
            default:
                f82 f82Var = (f82) this.b;
                View view = f82Var.a;
                if (f82Var.c == ((qab[]) this.c)[0]) {
                    f82Var.d = arrayList;
                    if (view.isAttachedToWindow()) {
                        view.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void m0(r07 r07Var, Handler handler) {
        s07 s07Var = (s07) this.b;
        if (r07Var == null) {
            s07Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        s07Var.d(r07Var, handler);
    }

    public final qc0 n() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((xr8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new qc0((String) this.b, (byte[]) this.c, (xr8) this.d);
        }
        une.b("Missing required properties:".concat(str));
        return null;
    }

    @Override
    public final void n0() {
        byte b = this.a;
    }

    public final void o() {
        yd6 yd6Var = (yd6) this.c;
        yd6Var.getClass();
        yd6Var.a(false);
    }

    @Override
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        q99 q99Var;
        float f2;
        float f3;
        boolean z3;
        wu1 wu1Var = (wu1) this.d;
        bh0 U6 = wu1Var.U6(((z77) this.b).j1(), true);
        n99 n99Var = null;
        if (U6 instanceof hc2) {
            q99Var = ((hc2) U6).R;
        } else if (U6 instanceof wl1) {
            q99Var = ((wl1) U6).d0;
        } else {
            q99Var = null;
        }
        if (q99Var != null) {
            n99Var = q99Var.k(p99Var);
        }
        if (n99Var != null) {
            f3 = (n99Var.A / 2.0f) + q99Var.c + n99Var.x;
            f2 = (n99Var.z / 2.0f) + q99Var.b + n99Var.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        if (p99Var != null && p99Var.a) {
            z3 = true;
        } else {
            z3 = z;
        }
        wu1Var.Hb(U6, (z77) this.b, (c99) this.c, view, f2, f3, p99Var, false, z3, z2, false);
    }

    @Override
    public final void p(long j, long j2, boolean z) {
        switch (this.a) {
            case 16:
                ((id1) this.b).f(j, j2, z);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean p0() {
        return true;
    }

    @Override
    public final void q() {
        switch (this.a) {
            case 16:
                hd1 hd1Var = (hd1) this.d;
                gd1 gd1Var = hd1Var.a;
                id1 id1Var = hd1Var.c;
                if (id1Var != null) {
                    id1Var.b();
                    hd1Var.c = null;
                }
                md1 md1Var = (md1) this.c;
                if (md1Var.getParent() != null) {
                    gd1Var.v0(md1Var);
                }
                new j41(gd1Var.s(), gd1Var.u()).Q(2131624012, 36, rf6.M0(2131744123, null)).k(true);
                return;
            default:
                if (((f82) this.b).c == ((qab[]) this.c)[0]) {
                    g82.g((View) this.d);
                    return;
                }
                return;
        }
    }

    public final void q0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        s07 s07Var = (s07) this.b;
        s07Var.h = mediaMetadataCompat;
        MediaSession mediaSession = s07Var.a;
        if (mediaMetadataCompat == null) {
            mediaMetadata = null;
        } else {
            if (mediaMetadataCompat.b == null) {
                Parcel obtain = Parcel.obtain();
                mediaMetadataCompat.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
                obtain.recycle();
            }
            mediaMetadata = mediaMetadataCompat.b;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void r0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f17.r0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void s0(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) obj;
                if (mediaSessionCompat$QueueItem != null) {
                    long j = mediaSessionCompat$QueueItem.b;
                    if (hashSet.contains(Long.valueOf(j))) {
                        Log.e("MediaSessionCompat", zo6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    qf6.j("queue shouldn't have null items");
                    return;
                }
            }
        }
        s07 s07Var = (s07) this.b;
        MediaSession mediaSession = s07Var.a;
        s07Var.g = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem2 = (MediaSessionCompat$QueueItem) obj2;
            MediaSession.QueueItem queueItem = mediaSessionCompat$QueueItem2.c;
            if (queueItem == null) {
                queueItem = b17.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void t(int i) {
        rc9 X;
        int L = L(i);
        ((hh2) this.c).H(L);
        RecyclerView recyclerView = (RecyclerView) ((fx6) this.b).b;
        View childAt = recyclerView.getChildAt(L);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        RecyclerView.d(recyclerView, L);
    }

    @Override
    public final synchronized void t0() {
        ((mo6) this.c).t0();
        s25 s25Var = (s25) this.b;
        Objects.requireNonNull(s25Var);
        ((pmf) this.d).f(new if1(s25Var, (byte) 0), true);
    }

    public final String toString() {
        switch (this.a) {
            case 29:
                return ((hh2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final void u0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f17.u0(int):void");
    }

    public final void v0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f17.v0(int):void");
    }

    public final void w0(zd6 zd6Var, wd6 wd6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        yd6 yd6Var = new yd6(this, myLooper, zd6Var, wd6Var, i, SystemClock.elapsedRealtime());
        if (((yd6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        this.c = yd6Var;
        yd6Var.b();
    }

    @Override
    public final void x(o1 o1Var) {
        switch (this.a) {
            case 12:
                o1Var.run();
                return;
            default:
                ws7.f(((e) this.b).getCurrentAccount()).d(o1Var);
                return;
        }
    }

    public final FileOutputStream x0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            h0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (file.getParentFile().mkdirs()) {
                try {
                    return new FileOutputStream(file);
                } catch (FileNotFoundException e2) {
                    throw new IOException("Failed to create new file " + file, e2);
                }
            }
            fz.c(file, "Failed to create directory for ");
            return null;
        }
    }

    public final void y0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            fx6 fx6Var = (fx6) this.b;
            rc9 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) fx6Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.O0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = fqf.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    public final void z(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (at5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    A((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    private final void T() {
    }

    private final void U() {
    }

    private final void a0() {
    }

    private final void b0() {
    }

    @Override
    public final void p1() {
    }

    @Override
    public final void w() {
    }

    private final void X(Object obj) {
    }

    private final void Y(Object obj) {
    }

    private final void u(s8d s8dVar) {
    }

    private final void v(s8d s8dVar) {
    }

    @Override
    public final void y(Editable editable) {
    }

    private final void W(long j, long j2, boolean z) {
    }

    public f17(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public f17(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public f17(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public f17(CastDevice castDevice, zui zuiVar) {
        this.a = (byte) 19;
        z6i.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = zuiVar;
    }

    public f17(v8f v8fVar) {
        this.a = (byte) 10;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = v8fVar;
    }

    public f17(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new p03(executorService);
        this.c = new p03(executorService);
        Tasks.forResult(null);
        this.d = new p03(executorService2);
    }

    public f17(mm6 mm6Var) {
        this.a = (byte) 4;
        this.b = mm6Var;
        this.c = w;
        this.d = new int[32];
    }

    public f17(fx6 fx6Var) {
        this.a = (byte) 29;
        this.b = fx6Var;
        this.c = new hh2((byte) 0);
        this.d = new ArrayList();
    }

    public f17(xf4 xf4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = xf4Var;
    }

    public f17(m25 m25Var, s25 s25Var, s25 s25Var2, pmf pmfVar) {
        this.a = (byte) 21;
        a7i.h(s25Var != s25Var2, "Creating a self loop in the chain: %s", s25Var);
        this.b = s25Var;
        this.c = new mo6(m25Var, s25Var2, pmfVar);
        this.d = pmfVar;
    }

    public f17(File file) {
        this.a = (byte) 8;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public f17(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public f17(byte[] bArr, ib6 ib6Var) {
        this.a = (byte) 14;
        this.b = bArr;
        this.c = null;
        this.d = ib6Var;
    }

    public f17(ex6 ex6Var, ib6 ib6Var) {
        this.a = (byte) 14;
        this.b = ex6Var.k;
        this.c = ex6Var.n;
        this.d = ib6Var;
    }

    public f17(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f17.<init>(java.lang.String):void");
    }

    public f17(jt2 jt2Var) {
        this.a = (byte) 6;
        this.b = jt2Var;
        this.c = Choreographer.getInstance();
        this.d = new cp(this, (byte) 0);
    }

    public f17(y32 y32Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 25;
        this.c = y32Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public f17(byte b) {
        this.a = b;
    }

    private final void i0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void j0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void o1(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
