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
import android.widget.TextView;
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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
public final class o17 implements e4a, ee2, vn9, f93, k81, yv3, h38, gp4 {
    public static w9d e;
    public final byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public o17(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        e17 e17Var;
        int i;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (!TextUtils.isEmpty(str)) {
            if (componentName == null) {
                int i2 = m47.b;
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                intent.setPackage(context.getPackageName());
                List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                if (queryBroadcastReceivers.size() == 1) {
                    ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                    componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                } else if (queryBroadcastReceivers.size() > 1) {
                    amd.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = componentName2;
                if (componentName == null) {
                    amd.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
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
                e17Var = new e17(context, str, bundle);
                this.b = e17Var;
            } else if (i3 >= 29) {
                e17Var = new e17(context, str, bundle);
                this.b = e17Var;
            } else if (i3 >= 28) {
                e17Var = new e17(context, str, bundle);
                this.b = e17Var;
            } else {
                e17Var = new e17(context, str, bundle);
                this.b = e17Var;
            }
            Looper myLooper = Looper.myLooper();
            Q(new b17((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
            e17Var.a.setMediaButtonReceiver(pendingIntent);
            this.c = new do4(context, this);
            return;
        }
        pf6.i("tag must not be null or empty");
        throw null;
    }

    public static hm2 B(hm2 hm2Var, List list) {
        hm2Var.getClass();
        Map map = hm2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new hm2(hashMap);
    }

    public static defpackage.o17 e(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o17.e(android.content.Context):o17");
    }

    public static Task r(Context context, Intent intent, boolean z) {
        w9d w9dVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            w9dVar = e;
            if (w9dVar == null) {
                w9dVar = new w9d(context);
                e = w9dVar;
            }
        }
        if (z) {
            if (hea.t().v(context)) {
                zod.c(context, w9dVar, intent);
            } else {
                w9dVar.b(intent);
            }
            return Tasks.forResult(-1);
        }
        return w9dVar.b(intent).continueWith(new qc((byte) 1), new yt3((byte) 22));
    }

    public final void A() {
        String str = (String) this.b;
        try {
            new File((File) ((ag4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    public final ArrayList C() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.b;
        Class cls = (Class) ((ls9) this.c).b;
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
            arrayList2.add(new js2(str2, (byte) 0));
        }
        return arrayList2;
    }

    public final fa4 E(Object... objArr) {
        Constructor b;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        b = ((dc3) this.b).b();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            b = null;
        }
        if (b == null) {
            return null;
        }
        try {
            return (fa4) b.newInstance(objArr);
        } catch (Exception e3) {
            yt3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final KeyListener F(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            if (keyListener instanceof tz3) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new tz3(keyListener);
        }
        return keyListener;
    }

    public final void G(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, g79.i, i, 0);
        try {
            boolean z = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            R(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final qz3 H(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        oz3 oz3Var = (oz3) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            o17 o17Var = (o17) oz3Var.b;
            if (!(inputConnection instanceof qz3)) {
                inputConnection = new qz3((EditText) o17Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (qz3) inputConnection2;
    }

    @Override
    public final void I() {
        co9 co9Var = ((k92) this.c).L;
        if (co9Var != null) {
            int i = 0;
            co9Var.e(false, true);
            int i2 = co9Var.c0;
            if (i2 != 2) {
                i = i2;
            }
            co9Var.g(i, true);
        }
    }

    @Override
    public final dy5 J(View view) {
        k92 k92Var = (k92) this.c;
        dy5 dy5Var = new dy5(k92Var, (stb) this.b, view, false, false, true);
        k92Var.T = dy5Var;
        return dy5Var;
    }

    public final void K(hm2 hm2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!B(hm2Var, list).equals(B((hm2) this.c, list))) {
                    throw null;
                }
            } else {
                rkc.c();
                return;
            }
        }
        this.c = hm2Var;
    }

    @Override
    public final void L() {
        k92 k92Var = (k92) this.c;
        k92Var.u0();
        k92Var.v0();
    }

    public final void M(long j, byte[] bArr) {
        File file;
        s30 s30Var = (s30) this.c;
        if (s30Var.g) {
            s30Var.g = false;
            s30Var.b.h();
            return;
        }
        f40 f40Var = s30Var.b;
        f40Var.getClass();
        f40.q();
        d40 d40Var = f40Var.z;
        if (f40Var.G == 5 && d40Var != null) {
            file = d40Var.b;
        } else {
            file = null;
        }
        sr6 sr6Var = (sr6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = sr6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            ve4.e("AudioRecorderV2 failed", illegalStateException);
            es7.f(mediaController.i1).k(es7.m2, Integer.valueOf(mediaController.h1));
            mediaController.u(false);
            return;
        }
        MediaController mediaController2 = sr6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.K0(file, j, bArr);
        iw6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, dw6.a(mediaController2, file.getAbsolutePath(), mediaController2.K1));
        es7.f(mediaController2.i1).k(es7.o2, new Object[0]);
        es7.f(mediaController2.i1).k(es7.r2, Integer.valueOf(mediaController2.h1), mediaController2.g1, file.getAbsolutePath());
        mediaController2.b0(false);
        MediaController.l0(false);
    }

    public final void N(tq4 tq4Var) {
        yj0 yj0Var = (yj0) this.c;
        yt8 yt8Var = (yt8) this.b;
        int i = tq4Var.b;
        if (i == 0) {
            yj0Var.execute(new cxd(yt8Var, tq4Var.a, (byte) 3));
        } else {
            yj0Var.execute(new fw(yt8Var, i));
        }
    }

    public final Task O(Intent intent) {
        boolean z;
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z2 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        qc qcVar = (qc) this.c;
        if (n2f.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        } else {
            z = false;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z2 = true;
        }
        if (z && !z2) {
            return r(context, intent, z2);
        }
        return Tasks.call(qcVar, new i93(context, intent, (byte) 4)).continueWithTask(qcVar, new jh(context, intent, z2, (byte) 7));
    }

    public final void P() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void Q(b17 b17Var, Handler handler) {
        e17 e17Var = (e17) this.b;
        synchronized (e17Var.d) {
            e17Var.l = b17Var;
            e17Var.a.setCallback((a17) b17Var.e, handler);
            b17Var.d0(e17Var, handler);
        }
    }

    public final void R(boolean z) {
        f14 f14Var = (f14) ((o17) ((oz3) this.c).b).c;
        if (f14Var.c != z) {
            if (f14Var.b != null) {
                kz3 a = kz3.a();
                e14 e14Var = f14Var.b;
                a.getClass();
                z2f.a(e14Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(e14Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            f14Var.c = z;
            if (z) {
                f14.a(f14Var.a, kz3.a().b());
            }
        }
    }

    public final void S(nx6 nx6Var) {
        e17 e17Var = (e17) this.b;
        e17Var.i = nx6Var;
        MediaSession mediaSession = e17Var.a;
        Bundle bundle = nx6Var.a;
        MediaMetadata mediaMetadata = nx6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) nx6.c.get(str);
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
                amd.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            nx6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void T(yk8 yk8Var) {
        RemoteCallbackList remoteCallbackList;
        e17 e17Var = (e17) this.b;
        e17Var.g = yk8Var;
        synchronized (e17Var.d) {
            int beginBroadcast = e17Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = e17Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((fo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(yk8Var);
                } catch (RemoteException | SecurityException e2) {
                    amd.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = e17Var.a;
        PlaybackState playbackState = yk8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(yk8Var.a, yk8Var.b, yk8Var.d, yk8Var.n);
            builder.setBufferedPosition(yk8Var.c);
            builder.setActions(yk8Var.e);
            builder.setErrorMessage(yk8Var.h);
            for (xk8 xk8Var : yk8Var.r) {
                xk8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(xk8Var.a, xk8Var.b, xk8Var.c);
                builder2.setExtras(xk8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(yk8Var.s);
            builder.setExtras(yk8Var.w);
            playbackState = builder.build();
            yk8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    @Override
    public final void U(un9 un9Var, View view) {
        k92 k92Var = (k92) this.c;
        dy5 dy5Var = new dy5(k92Var, (stb) this.b, view, false, false, true);
        dy5Var.b0 = true;
        k92Var.T = ko9.c(dy5Var, k92Var.d.k1, k92Var.getContext(), (stb) this.b, un9Var, true);
    }

    public final void V(gu8 gu8Var) {
        this.b = gu8Var;
        if (gu8Var.a() != null) {
            gu8Var.a().getClass();
            String str = gu8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    public final void W(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((m17) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    amd.d("MediaSessionCompat", x07.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        e17 e17Var = (e17) this.b;
        MediaSession mediaSession = e17Var.a;
        e17Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            m17 m17Var = (m17) obj2;
            MediaSession.QueueItem queueItem = m17Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(m17Var.a.a(), m17Var.b);
                m17Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void X(ArrayList arrayList) {
        dw7 dw7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((cw7) arrayList.get(i)).a == 1) {
                try {
                    dw7Var = new dw7((cw7) arrayList.get(i));
                } catch (bw7 unused) {
                    dw7Var = null;
                }
                this.c = dw7Var;
            }
        }
    }

    public final void Y() {
        BasePendingResult[] basePendingResultArr;
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((x35) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o17.a(float):boolean");
    }

    @Override
    public final void b(ur9 ur9Var, String str) {
        k92 k92Var = (k92) this.c;
        o3c o3cVar = k92Var.M;
        if (o3cVar == null) {
            stb stbVar = (stb) this.b;
            o3cVar = new o3c(new f92(this, stbVar, (byte) 0), stbVar);
            k92Var.M = o3cVar;
        }
        o3cVar.e(ur9Var, str);
    }

    @Override
    public final void c(int i) {
        ((k92) this.c).k0(74, i);
    }

    @Override
    public final h93 createDataSource() {
        return new qc3((Context) this.b, ((qk4) this.c).createDataSource());
    }

    @Override
    public final void d() {
        int i;
        k92 k92Var = (k92) this.c;
        xn9 xn9Var = k92Var.K;
        co9 co9Var = k92Var.L;
        if (co9Var != null) {
            ln9 ln9Var = xn9Var.v3;
            if (ln9Var != null && ln9Var.w() && xn9Var.L4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (co9Var.b0 == 2) {
                co9Var.c0 = i;
            } else {
                co9Var.g(i, true);
            }
            if (i != 0) {
                k92Var.t0();
            }
        }
        k92Var.w0();
    }

    @Override
    public final void dismiss() {
        switch (this.a) {
            case 13:
                ((dy5) this.b).v();
                return;
            default:
                ((ch3) this.c).dismiss();
                return;
        }
    }

    @Override
    public final void f() {
        co9 co9Var = ((k92) this.c).L;
        if (co9Var != null) {
            int i = co9Var.b0;
            if (i == 2) {
                i = 0;
            }
            co9Var.c0 = i;
            co9Var.e(false, false);
            co9Var.g(2, true);
        }
    }

    @Override
    public final void g(nl9 nl9Var, boolean z) {
        ((k92) this.c).d.A0(nl9Var, z);
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final void h(s71 s71Var, b81 b81Var, boolean z) {
        ch3 ch3Var = (ch3) this.c;
        bh3 bh3Var = ch3Var.O1;
        if (b81Var != null) {
            ((c81) this.b).i(b81Var);
            ch3Var.V1.e();
            c81 c81Var = ch3Var.X1;
            d75[] d75VarArr = ch3Var.S1;
            ji2[] ji2VarArr = ch3Var.T1;
            ji2 ji2Var = ji2VarArr[0];
            if (ji2Var != null) {
                d75 d75Var = d75VarArr[0];
                boolean z2 = c81Var.m;
                d75Var.b = z2;
                ji2Var.c(z2, true);
            }
            ji2 ji2Var2 = ji2VarArr[1];
            if (ji2Var2 != null) {
                d75 d75Var2 = d75VarArr[1];
                boolean z3 = c81Var.n;
                d75Var2.b = z3;
                ji2Var2.c(z3, true);
            }
            ji2 ji2Var3 = ji2VarArr[2];
            if (ji2Var3 != null) {
                d75 d75Var3 = d75VarArr[2];
                boolean z4 = c81Var.o;
                d75Var3.b = z4;
                ji2Var3.c(z4, true);
            }
            ji2 ji2Var4 = ji2VarArr[3];
            if (ji2Var4 != null) {
                d75 d75Var4 = d75VarArr[3];
                boolean z5 = c81Var.p;
                d75Var4.b = z5;
                ji2Var4.c(z5, true);
            }
            ji2 ji2Var5 = ji2VarArr[4];
            if (ji2Var5 != null) {
                d75 d75Var5 = d75VarArr[4];
                boolean z6 = c81Var.q;
                d75Var5.b = z6;
                ji2Var5.c(z6, true);
            }
            ch3Var.R1.a(bh3Var.d(), true);
            bh3Var.c(true);
        }
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j() {
        ((dy5) this.b).v();
        cw1 cw1Var = (cw1) this.c;
        cw1Var.Gc(true);
        c41.A(cw1Var, cw1Var.getMessagesController().p2(cw1Var.l6, cw1Var.c(), null), cw1Var.Da).j();
    }

    @Override
    public final java.lang.Object k(defpackage.hp4 r7, defpackage.xy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o17.k(hp4, xy2):java.lang.Object");
    }

    @Override
    public final void l() {
        k92 k92Var = (k92) this.c;
        if (k92Var.getCurrentItemTop() != k92Var.U) {
            k92Var.d.q1(k92Var, 0);
        }
        k92Var.x0();
        k92Var.s0();
    }

    @Override
    public final void m(kl0 kl0Var) {
        k92 k92Var = (k92) this.c;
        x22 x22Var = k92Var.d;
        e eVar = x22Var.k1;
        if (eVar != null && kl0Var != null && (kl0Var.b instanceof TL_iv.pageBlockMap) && pl.J1(eVar)) {
            x22 x22Var2 = new x22(k92Var.getContext(), x22Var.k1, false, false, false, null);
            x22Var2.d3 = new Object();
            x22Var2.Q0 = true;
            x22Var2.B2.setVisibility(8);
            x22Var2.v4 = new qe(k92Var, kl0Var, x22Var2, (byte) 26);
            x22Var2.v0();
            x22Var2.show();
        }
    }

    @Override
    public final void n(boolean z, float f2) {
        wl0.i1 = f2;
        ((TextView) this.b).setText("Saturation " + (f2 * 5.0f));
        psa psaVar = ((wl0) this.c).h1;
        psaVar.N();
        psaVar.L();
    }

    @Override
    public final void o() {
        ((rv3) this.c).b(((aw3) this.b).getText());
    }

    @Override
    public final void onContentChanged() {
        k92 k92Var = (k92) this.c;
        co9 co9Var = k92Var.L;
        if (co9Var != null) {
            co9Var.setSendLoading(k92Var.K.p3());
        }
        k92Var.r0(true);
        k92Var.v0();
        a92 a92Var = k92Var.m0;
        pl.r(a92Var);
        pl.f3(a92Var, 1000L);
    }

    @Override
    public final void p() {
        ((dy5) this.b).v();
        cw1 cw1Var = (cw1) this.c;
        if (cw1Var.l6 != 0 && cw1Var.g4 != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", cw1Var.l6);
            if (cw1Var.c() != 0) {
                bundle.putLong("topic_id", cw1Var.c());
            }
            cw1Var.presentFragment(new k09(bundle, cw1Var.Da));
        }
    }

    @Override
    public final void q() {
        ((dy5) this.b).v();
        cw1 cw1Var = (cw1) this.c;
        SharedPreferences sharedPreferences = ah7.s1(cw1.K3(cw1Var)).Z3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + fu7.p(cw1Var.l6, cw1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + fu7.p(cw1Var.l6, cw1Var.c(), false), z2).apply();
        if (c41.a(cw1Var)) {
            c41.S(z ? 1 : 0, cw1Var.getResourceProvider(), cw1Var).j();
        }
        cw1Var.yd(false);
    }

    @Override
    public final void s(int i) {
        ((dy5) this.b).v();
        cw1 cw1Var = (cw1) this.c;
        if (i == 0) {
            if (cw1Var.getMessagesController().p2(cw1Var.l6, cw1Var.c(), null)) {
                cw1Var.Gc(true);
            }
            if (c41.a(cw1Var)) {
                c41.z(cw1Var, 4, i, cw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        cw1Var.getNotificationsController().H(cw1Var.l6, i, cw1Var.c());
        if (c41.a(cw1Var)) {
            c41.z(cw1Var, 5, i, cw1Var.getResourceProvider()).j();
        }
    }

    public final cj0 t() {
        if (((gu8) this.b) != null) {
            return new cj0(this);
        }
        h7d.j("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override
    public final void u(int i) {
        k92 k92Var = (k92) this.c;
        k92Var.d.q1(k92Var, i);
        k92Var.x0();
        k92Var.s0();
    }

    @Override
    public final void v(wn9 wn9Var, View view) {
        k92 k92Var = (k92) this.c;
        dy5 dy5Var = new dy5(k92Var, (stb) this.b, view, false, false, true);
        dy5Var.b0 = true;
        e eVar = k92Var.d.k1;
        k92Var.getContext();
        k92Var.T = ko9.b(dy5Var, eVar, wn9Var, true);
    }

    @Override
    public final Object y(Uri uri, l93 l93Var) {
        bj4 bj4Var = (bj4) ((h38) this.b).y(uri, l93Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (bj4) bj4Var.a(list);
        }
        return bj4Var;
    }

    public final boolean z(int i) {
        return ((dn4) this.b).a.get(i);
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x() {
    }

    public o17(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public o17(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public o17(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = ByteBuffer.allocateDirect(500);
                return;
            case 25:
                this.b = new HashMap();
                this.c = hm2.b;
                return;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new sdd(this);
                return;
        }
    }

    public o17(EditText editText, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                this.b = editText;
                f14 f14Var = new f14(editText);
                this.c = f14Var;
                editText.addTextChangedListener(f14Var);
                if (pz3.b == null) {
                    synchronized (pz3.a) {
                        if (pz3.b == null) {
                            ?? factory = new Editable.Factory();
                            try {
                                pz3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, pz3.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            pz3.b = factory;
                        }
                    }
                }
                editText.setEditableFactory(pz3.b);
                return;
            default:
                this.b = editText;
                this.c = new oz3(editText);
                return;
        }
    }

    public o17(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 20:
                qk4 qk4Var = new qk4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = qk4Var;
                return;
            default:
                this.b = context;
                this.c = new qc((byte) 1);
                return;
        }
    }

    public o17(dn4 dn4Var, SparseArray sparseArray) {
        this.a = (byte) 3;
        this.b = dn4Var;
        SparseBooleanArray sparseBooleanArray = dn4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = dn4Var.a(i);
            ck ckVar = (ck) sparseArray.get(a);
            ckVar.getClass();
            sparseArray2.append(a, ckVar);
        }
        this.c = sparseArray2;
    }

    public o17(String str) {
        this.a = (byte) 26;
        this.c = null;
        this.b = str;
    }

    public o17(byte b, boolean z) {
        this.a = b;
    }

    public o17(dc3 dc3Var) {
        this.a = (byte) 21;
        this.b = dc3Var;
        this.c = new AtomicBoolean(false);
    }
}
