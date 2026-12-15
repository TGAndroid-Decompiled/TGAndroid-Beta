package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
public final class v37 implements re2, ir9, aa3, y81, ww3, x68, kq4 {
    public static ged e;
    public final byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public v37(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        l37 l37Var;
        int i;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (!TextUtils.isEmpty(str)) {
            if (componentName == null) {
                int i2 = t67.b;
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                intent.setPackage(context.getPackageName());
                List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                if (queryBroadcastReceivers.size() == 1) {
                    ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                    componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                } else if (queryBroadcastReceivers.size() > 1) {
                    lqd.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = componentName2;
                if (componentName == null) {
                    lqd.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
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
            if (i3 >= 37) {
                l37Var = new l37(context, str, bundle);
                this.b = l37Var;
            } else if (i3 >= 29) {
                l37Var = new l37(context, str, bundle);
                this.b = l37Var;
            } else if (i3 >= 28) {
                l37Var = new l37(context, str, bundle);
                this.b = l37Var;
            } else {
                l37Var = new l37(context, str, bundle);
                this.b = l37Var;
            }
            Looper myLooper = Looper.myLooper();
            P(new i37((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
            l37Var.a.setMediaButtonReceiver(pendingIntent);
            this.c = new xl4(context, this);
            return;
        }
        hi6.j("tag must not be null or empty");
        throw null;
    }

    public static defpackage.v37 d(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.d(android.content.Context):v37");
    }

    public static Task f(Context context, Intent intent, boolean z) {
        ged gedVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            gedVar = e;
            if (gedVar == null) {
                gedVar = new ged(context);
                e = gedVar;
            }
        }
        if (z) {
            if (aia.E().K(context)) {
                jtd.c(context, gedVar, intent);
            } else {
                gedVar.b(intent);
            }
            return Tasks.forResult(-1);
        }
        return gedVar.b(intent).continueWith(new tc((byte) 1), new wu3((byte) 22));
    }

    public static bn2 z(bn2 bn2Var, List list) {
        bn2Var.getClass();
        Map map = bn2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new bn2(hashMap);
    }

    public final ArrayList A() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.b;
        Class cls = (Class) ((pv2) this.c).a;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, cls), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        for (String str2 : arrayList) {
            arrayList2.add(new dt2(str2, (byte) 0));
        }
        return arrayList2;
    }

    public final cb4 B(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((yc3) this.b).a();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            a = null;
        }
        if (a == null) {
            return null;
        }
        try {
            return (cb4) a.newInstance(objArr);
        } catch (Exception e3) {
            wu3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final KeyListener C(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            if (keyListener instanceof q04) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new q04(keyListener);
        }
        return keyListener;
    }

    public final void D(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, za9.i, i, 0);
        try {
            boolean z = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            Q(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override
    public final void E(jr9 jr9Var, View view) {
        q92 q92Var = (q92) this.c;
        t06 t06Var = new t06(q92Var, (ayb) this.b, view, false, false, true);
        t06Var.h0 = true;
        e eVar = q92Var.d.k1;
        q92Var.getContext();
        q92Var.T = xr9.b(t06Var, eVar, jr9Var, true);
    }

    @Override
    public final void F() {
        pr9 pr9Var = ((q92) this.c).L;
        if (pr9Var != null) {
            int i = 0;
            pr9Var.e(false, true);
            int i2 = pr9Var.c0;
            if (i2 != 2) {
                i = i2;
            }
            pr9Var.g(i, true);
        }
    }

    @Override
    public final t06 G(View view) {
        q92 q92Var = (q92) this.c;
        t06 t06Var = new t06(q92Var, (ayb) this.b, view, false, false, true);
        q92Var.T = t06Var;
        return t06Var;
    }

    @Override
    public final void H() {
        q92 q92Var = (q92) this.c;
        q92Var.v0();
        q92Var.w0();
    }

    public final n04 I(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        pv2 pv2Var = (pv2) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            v37 v37Var = (v37) pv2Var.a;
            if (!(inputConnection instanceof n04)) {
                inputConnection = new n04((EditText) v37Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (n04) inputConnection2;
    }

    public final void J(bn2 bn2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!z(bn2Var, list).equals(z((bn2) this.c, list))) {
                    throw null;
                }
            } else {
                pfc.e();
                return;
            }
        }
        this.c = bn2Var;
    }

    @Override
    public final void K(hr9 hr9Var, View view) {
        q92 q92Var = (q92) this.c;
        t06 t06Var = new t06(q92Var, (ayb) this.b, view, false, false, true);
        t06Var.h0 = true;
        q92Var.T = xr9.c(t06Var, q92Var.d.k1, q92Var.getContext(), (ayb) this.b, hr9Var, true);
    }

    public final void L(long j, byte[] bArr) {
        File file;
        char c;
        long j2;
        int i = sv7.t2;
        b40 b40Var = (b40) this.c;
        if (b40Var.h) {
            b40Var.h = false;
            b40Var.b.i();
            return;
        }
        q40 q40Var = b40Var.b;
        q40Var.getClass();
        q40.s();
        n40 n40Var = q40Var.z;
        ly6 ly6Var = null;
        if (q40Var.G == 5 && n40Var != null) {
            file = n40Var.b;
        } else {
            file = null;
        }
        du6 du6Var = (du6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = du6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.K1;
            cg4.e("AudioRecorderV2 failed", illegalStateException);
            sv7.f(mediaController.g1).k(sv7.o2, Integer.valueOf(mediaController.f1));
            mediaController.t(false);
            return;
        }
        MediaController mediaController2 = du6Var.a;
        mediaController2.h1 = file;
        mediaController2.i1 = j;
        mediaController2.E0(file, j, bArr);
        ly6 ly6Var2 = mediaController2.C1;
        mediaController2.C1 = null;
        sv7.f(mediaController2.g1).k(sv7.q2, new Object[0]);
        int i2 = mediaController2.g1;
        if (ly6Var2 != null) {
            sv7.f(i2).k(i, Integer.valueOf(mediaController2.f1), mediaController2.e1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(ly6Var2.d), Float.valueOf(ly6Var2.e));
        } else {
            qy6 d0 = qy6.d0(i2);
            long j3 = mediaController2.j1;
            long j4 = mediaController2.k1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.A1;
            if (mediaController2.e1 == null) {
                c = 2;
                j2 = j3;
            } else {
                ly6Var = new ly6();
                ly6Var.a = absolutePath;
                c = 2;
                j2 = j3;
                ly6Var.b = mediaController2.i1;
                ly6Var.c = z;
                ly6Var.d = 0.0f;
                ly6Var.e = 1.0f;
            }
            d0.E1(j2, j4, ly6Var);
            sv7 f2 = sv7.f(mediaController2.g1);
            Integer valueOf = Integer.valueOf(mediaController2.f1);
            TLRPC.TL_document tL_document = mediaController2.e1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (ly6Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
        }
    }

    public final void M(xr4 xr4Var) {
        jk0 jk0Var = (jk0) this.c;
        a09 a09Var = (a09) this.b;
        int i = xr4Var.b;
        if (i == 0) {
            jk0Var.execute(new n1e(a09Var, xr4Var.a, (byte) 3));
        } else {
            jk0Var.execute(new pw(a09Var, i));
        }
    }

    public final Task N(Intent intent) {
        boolean z;
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z2 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        tc tcVar = (tc) this.c;
        if (g7f.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        } else {
            z = false;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z2 = true;
        }
        if (z && !z2) {
            return f(context, intent, z2);
        }
        return Tasks.call(tcVar, new da3(context, intent, (byte) 3)).continueWithTask(tcVar, new vh(context, intent, z2, (byte) 7));
    }

    public final void O() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void P(i37 i37Var, Handler handler) {
        l37 l37Var = (l37) this.b;
        synchronized (l37Var.d) {
            l37Var.l = i37Var;
            l37Var.a.setCallback((h37) i37Var.e, handler);
            i37Var.d0(l37Var, handler);
        }
    }

    public final void Q(boolean z) {
        c24 c24Var = (c24) ((v37) ((pv2) this.c).a).c;
        if (c24Var.c != z) {
            if (c24Var.b != null) {
                i04 a = i04.a();
                b24 b24Var = c24Var.b;
                a.getClass();
                z7f.a(b24Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(b24Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            c24Var.c = z;
            if (z) {
                c24.a(c24Var.a, i04.a().b());
            }
        }
    }

    public final void R(vz6 vz6Var) {
        l37 l37Var = (l37) this.b;
        l37Var.i = vz6Var;
        MediaSession mediaSession = l37Var.a;
        Bundle bundle = vz6Var.a;
        MediaMetadata mediaMetadata = vz6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) vz6.c.get(str);
                    if (num == null) {
                        num = -1;
                    }
                    int intValue = num.intValue();
                    if (intValue != 0) {
                        if (intValue != 1) {
                            if (intValue != 2) {
                                if (intValue != 3) {
                                    Object obj = bundle.get(str);
                                    if (obj != null && !(obj instanceof CharSequence)) {
                                        if (obj instanceof Long) {
                                            builder.putLong(str, ((Long) obj).longValue());
                                        }
                                    } else {
                                        builder.putText(str, (CharSequence) obj);
                                    }
                                } else {
                                    builder.putRating(str, (Rating) bundle.getParcelable(str));
                                }
                            } else {
                                builder.putBitmap(str, (Bitmap) bundle.getParcelable(str));
                            }
                        } else {
                            builder.putText(str, bundle.getCharSequence(str));
                        }
                    } else {
                        builder.putLong(str, bundle.getLong(str));
                    }
                }
            } catch (RuntimeException e2) {
                lqd.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            vz6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void S(no8 no8Var) {
        RemoteCallbackList remoteCallbackList;
        l37 l37Var = (l37) this.b;
        l37Var.g = no8Var;
        synchronized (l37Var.d) {
            int beginBroadcast = l37Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = l37Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((tq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(no8Var);
                } catch (RemoteException | SecurityException e2) {
                    lqd.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = l37Var.a;
        PlaybackState playbackState = no8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(no8Var.a, no8Var.b, no8Var.d, no8Var.n);
            builder.setBufferedPosition(no8Var.c);
            builder.setActions(no8Var.e);
            builder.setErrorMessage(no8Var.h);
            for (mo8 mo8Var : no8Var.r) {
                mo8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(mo8Var.a, mo8Var.b, mo8Var.c);
                builder2.setExtras(mo8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(no8Var.s);
            builder.setExtras(no8Var.w);
            playbackState = builder.build();
            no8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void T(sx8 sx8Var) {
        this.b = sx8Var;
        if (sx8Var.a() != null) {
            sx8Var.a().getClass();
            String str = sx8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    public final void U(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((t37) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    lqd.d("MediaSessionCompat", e37.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        l37 l37Var = (l37) this.b;
        MediaSession mediaSession = l37Var.a;
        l37Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            t37 t37Var = (t37) obj2;
            MediaSession.QueueItem queueItem = t37Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(t37Var.a.a(), t37Var.b);
                t37Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void V(ArrayList arrayList) {
        mz7 mz7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((lz7) arrayList.get(i)).a == 1) {
                try {
                    mz7Var = new mz7((lz7) arrayList.get(i));
                } catch (kz7 unused) {
                    mz7Var = null;
                }
                this.c = mz7Var;
            }
        }
    }

    public final void W() {
        BasePendingResult[] basePendingResultArr;
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((i65) basePendingResult.c.get()) == null || !basePendingResult.m) {
                    basePendingResult.c();
                }
                f2 = basePendingResult.f();
            }
            if (f2) {
                set.remove(basePendingResult);
            }
        }
    }

    @Override
    public final boolean a(float r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.a(float):boolean");
    }

    @Override
    public final void b(gv9 gv9Var, String str) {
        q92 q92Var = (q92) this.c;
        z7c z7cVar = q92Var.M;
        if (z7cVar == null) {
            ayb aybVar = (ayb) this.b;
            z7cVar = new z7c(new l92(this, aybVar, (byte) 0), aybVar);
            q92Var.M = z7cVar;
        }
        z7cVar.e(gv9Var, str);
    }

    @Override
    public final void c(f81 f81Var, o81 o81Var, boolean z) {
        yh3 yh3Var = (yh3) this.c;
        xh3 xh3Var = yh3Var.O1;
        if (o81Var != null) {
            ((p81) this.b).i(o81Var);
            yh3Var.V1.e();
            p81 p81Var = yh3Var.X1;
            p95[] p95VarArr = yh3Var.S1;
            dj2[] dj2VarArr = yh3Var.T1;
            dj2 dj2Var = dj2VarArr[0];
            if (dj2Var != null) {
                p95 p95Var = p95VarArr[0];
                boolean z2 = p81Var.m;
                p95Var.b = z2;
                dj2Var.c(z2, true);
            }
            dj2 dj2Var2 = dj2VarArr[1];
            if (dj2Var2 != null) {
                p95 p95Var2 = p95VarArr[1];
                boolean z3 = p81Var.n;
                p95Var2.b = z3;
                dj2Var2.c(z3, true);
            }
            dj2 dj2Var3 = dj2VarArr[2];
            if (dj2Var3 != null) {
                p95 p95Var3 = p95VarArr[2];
                boolean z4 = p81Var.o;
                p95Var3.b = z4;
                dj2Var3.c(z4, true);
            }
            dj2 dj2Var4 = dj2VarArr[3];
            if (dj2Var4 != null) {
                p95 p95Var4 = p95VarArr[3];
                boolean z5 = p81Var.p;
                p95Var4.b = z5;
                dj2Var4.c(z5, true);
            }
            dj2 dj2Var5 = dj2VarArr[4];
            if (dj2Var5 != null) {
                p95 p95Var5 = p95VarArr[4];
                boolean z6 = p81Var.q;
                p95Var5.b = z6;
                dj2Var5.c(z6, true);
            }
            yh3Var.R1.a(xh3Var.d(), true);
            xh3Var.c(true);
        }
    }

    @Override
    public final ca3 createDataSource() {
        return new ld3((Context) this.b, ((wl4) this.c).createDataSource());
    }

    @Override
    public final void dismiss() {
        switch (this.a) {
            case 12:
                ((t06) this.b).v();
                return;
            default:
                ((yh3) this.c).dismiss();
                return;
        }
    }

    @Override
    public final void e() {
        ((pw3) this.c).b(((yw3) this.b).getText());
    }

    @Override
    public final java.lang.Object g(defpackage.lq4 r10, defpackage.qz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.g(lq4, qz2):java.lang.Object");
    }

    public final nj0 h() {
        if (((sx8) this.b) != null) {
            return new nj0(this);
        }
        zad.f("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override
    public final void i(int i) {
        ((q92) this.c).l0(74, i);
    }

    @Override
    public final void k() {
        ((t06) this.b).v();
        gw1 gw1Var = (gw1) this.c;
        gw1Var.Gc(true);
        m41.A(gw1Var, gw1Var.getMessagesController().p2(gw1Var.l6, gw1Var.c(), null), gw1Var.Ga).j();
    }

    @Override
    public final void l() {
        ((t06) this.b).v();
        gw1 gw1Var = (gw1) this.c;
        if (gw1Var.l6 != 0 && gw1Var.g4 != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", gw1Var.l6);
            if (gw1Var.c() != 0) {
                bundle.putLong("topic_id", gw1Var.c());
            }
            gw1Var.presentFragment(new f49(bundle, gw1Var.Ga));
        }
    }

    @Override
    public final void n() {
        int i;
        q92 q92Var = (q92) this.c;
        kr9 kr9Var = q92Var.K;
        pr9 pr9Var = q92Var.L;
        if (pr9Var != null) {
            yq9 yq9Var = kr9Var.w3;
            if (yq9Var != null && yq9Var.w() && kr9Var.L4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (pr9Var.b0 == 2) {
                pr9Var.c0 = i;
            } else {
                pr9Var.g(i, true);
            }
            if (i != 0) {
                q92Var.u0();
            }
        }
        q92Var.x0();
    }

    @Override
    public final void o() {
        pr9 pr9Var = ((q92) this.c).L;
        if (pr9Var != null) {
            int i = pr9Var.b0;
            if (i == 2) {
                i = 0;
            }
            pr9Var.c0 = i;
            pr9Var.e(false, false);
            pr9Var.g(2, true);
        }
    }

    @Override
    public final void onContentChanged() {
        q92 q92Var = (q92) this.c;
        pr9 pr9Var = q92Var.L;
        if (pr9Var != null) {
            pr9Var.setSendLoading(q92Var.K.p3());
        }
        q92Var.s0(true);
        q92Var.w0();
        g92 g92Var = q92Var.m0;
        bm.r(g92Var);
        bm.g3(g92Var, 1000L);
    }

    @Override
    public final void p() {
        ((t06) this.b).v();
        gw1 gw1Var = (gw1) this.c;
        SharedPreferences sharedPreferences = mj7.s1(gw1.H3(gw1Var)).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + qx7.p(gw1Var.l6, gw1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + qx7.p(gw1Var.l6, gw1Var.c(), false), z2).apply();
        if (m41.a(gw1Var)) {
            m41.S(z ? 1 : 0, gw1Var.getResourceProvider(), gw1Var).j();
        }
        gw1Var.zd(false);
    }

    public final boolean q(int i) {
        return ((io4) this.b).a.get(i);
    }

    @Override
    public final void r(zo9 zo9Var, boolean z) {
        ((q92) this.c).d.A0(zo9Var, z);
    }

    @Override
    public final Object s(Uri uri, ga3 ga3Var) {
        hk4 hk4Var = (hk4) ((x68) this.b).s(uri, ga3Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (hk4) hk4Var.a(list);
        }
        return hk4Var;
    }

    @Override
    public final void t(int i) {
        ((t06) this.b).v();
        gw1 gw1Var = (gw1) this.c;
        if (i == 0) {
            if (gw1Var.getMessagesController().p2(gw1Var.l6, gw1Var.c(), null)) {
                gw1Var.Gc(true);
            }
            if (m41.a(gw1Var)) {
                m41.z(gw1Var, 4, i, gw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        gw1Var.getNotificationsController().H(gw1Var.l6, i, gw1Var.c());
        if (m41.a(gw1Var)) {
            m41.z(gw1Var, 5, i, gw1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void u() {
        q92 q92Var = (q92) this.c;
        if (q92Var.getCurrentItemTop() != q92Var.U) {
            q92Var.d.q1(q92Var, 0);
        }
        q92Var.y0();
        q92Var.t0();
    }

    public final void v() {
        String str = (String) this.b;
        try {
            new File((File) ((hh4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override
    public final void x(wl0 wl0Var) {
        q92 q92Var = (q92) this.c;
        b32 b32Var = q92Var.d;
        e eVar = b32Var.k1;
        if (eVar != null && wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockMap) && bm.K1(eVar)) {
            b32 b32Var2 = new b32(q92Var.getContext(), b32Var.k1, false, false, false, null);
            b32Var2.d3 = new Object();
            b32Var2.Q0 = true;
            b32Var2.B2.setVisibility(8);
            b32Var2.v4 = new cf(q92Var, wl0Var, b32Var2, (byte) 26);
            b32Var2.v0();
            b32Var2.show();
        }
    }

    @Override
    public final void y(int i) {
        q92 q92Var = (q92) this.c;
        q92Var.d.q1(q92Var, i);
        q92Var.y0();
        q92Var.t0();
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void w() {
    }

    public v37(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public v37(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public v37(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = ByteBuffer.allocateDirect(500);
                return;
            case 24:
                this.b = new HashMap();
                this.c = bn2.b;
                return;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new cid(this);
                return;
        }
    }

    public v37(EditText editText, byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.b = editText;
                c24 c24Var = new c24(editText);
                this.c = c24Var;
                editText.addTextChangedListener(c24Var);
                if (m04.b == null) {
                    synchronized (m04.a) {
                        if (m04.b == null) {
                            ?? factory = new Editable.Factory();
                            try {
                                m04.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, m04.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            m04.b = factory;
                        }
                    }
                }
                editText.setEditableFactory(m04.b);
                return;
            default:
                this.b = editText;
                this.c = new pv2(editText);
                return;
        }
    }

    public v37(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 19:
                wl4 wl4Var = new wl4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = wl4Var;
                return;
            default:
                this.b = context;
                this.c = new tc((byte) 1);
                return;
        }
    }

    public v37(io4 io4Var, SparseArray sparseArray) {
        this.a = (byte) 3;
        this.b = io4Var;
        SparseBooleanArray sparseBooleanArray = io4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = io4Var.a(i);
            ok okVar = (ok) sparseArray.get(a);
            okVar.getClass();
            sparseArray2.append(a, okVar);
        }
        this.c = sparseArray2;
    }

    public v37(String str) {
        this.a = (byte) 25;
        this.c = null;
        this.b = str;
    }

    public v37(byte b, boolean z) {
        this.a = b;
    }

    public v37(yc3 yc3Var) {
        this.a = (byte) 20;
        this.b = yc3Var;
        this.c = new AtomicBoolean(false);
    }
}
