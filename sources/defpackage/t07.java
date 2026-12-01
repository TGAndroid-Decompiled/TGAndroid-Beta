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
public final class t07 implements o3a, qd2, gn9, l83, x71, dv3, r28, lo4 {
    public static y8d e;
    public final byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public t07(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        j07 j07Var;
        int i;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (!TextUtils.isEmpty(str)) {
            if (componentName == null) {
                int i2 = r37.b;
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                intent.setPackage(context.getPackageName());
                List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                if (queryBroadcastReceivers.size() == 1) {
                    ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                    componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                } else if (queryBroadcastReceivers.size() > 1) {
                    bld.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = componentName2;
                if (componentName == null) {
                    bld.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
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
                j07Var = new j07(context, str, bundle);
                this.b = j07Var;
            } else if (i3 >= 29) {
                j07Var = new j07(context, str, bundle);
                this.b = j07Var;
            } else if (i3 >= 28) {
                j07Var = new j07(context, str, bundle);
                this.b = j07Var;
            } else {
                j07Var = new j07(context, str, bundle);
                this.b = j07Var;
            }
            Looper myLooper = Looper.myLooper();
            R(new g07((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
            j07Var.a.setMediaButtonReceiver(pendingIntent);
            this.c = new th4(context, this);
            return;
        }
        te6.i("tag must not be null or empty");
        throw null;
    }

    public static sl2 C(sl2 sl2Var, List list) {
        sl2Var.getClass();
        Map map = sl2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new sl2(hashMap);
    }

    public static defpackage.t07 e(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t07.e(android.content.Context):t07");
    }

    public static Task t(Context context, Intent intent, boolean z) {
        y8d y8dVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            y8dVar = e;
            if (y8dVar == null) {
                y8dVar = new y8d(context);
                e = y8dVar;
            }
        }
        if (z) {
            if (sda.t().v(context)) {
                aod.c(context, y8dVar, intent);
            } else {
                y8dVar.b(intent);
            }
            return Tasks.forResult(-1);
        }
        return y8dVar.b(intent).continueWith(new hc((byte) 1), new dt3((byte) 22));
    }

    @Override
    public final hx5 A(View view) {
        w82 w82Var = (w82) this.c;
        hx5 hx5Var = new hx5(w82Var, (atb) this.b, view, false, false, true);
        w82Var.T = hx5Var;
        return hx5Var;
    }

    public final void B() {
        String str = (String) this.b;
        try {
            new File((File) ((df4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override
    public final void E() {
        w82 w82Var = (w82) this.c;
        w82Var.u0();
        w82Var.v0();
    }

    @Override
    public final void F(fn9 fn9Var, View view) {
        w82 w82Var = (w82) this.c;
        hx5 hx5Var = new hx5(w82Var, (atb) this.b, view, false, false, true);
        hx5Var.b0 = true;
        w82Var.T = vn9.c(hx5Var, w82Var.d.k1, w82Var.getContext(), (atb) this.b, fn9Var, true);
    }

    public final ArrayList G() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.b;
        Class cls = (Class) ((vr9) this.c).b;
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
            arrayList2.add(new vr2(str2, (byte) 0));
        }
        return arrayList2;
    }

    public final k94 I(Object... objArr) {
        Constructor b;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        b = ((jb3) this.b).b();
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
            return (k94) b.newInstance(objArr);
        } catch (Exception e3) {
            dt3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final KeyListener J(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            if (keyListener instanceof xy3) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new xy3(keyListener);
        }
        return keyListener;
    }

    public final void K(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, o69.i, i, 0);
        try {
            boolean z = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            S(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final uy3 L(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        sq3 sq3Var = (sq3) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            t07 t07Var = (t07) sq3Var.a;
            if (!(inputConnection instanceof uy3)) {
                inputConnection = new uy3((EditText) t07Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (uy3) inputConnection2;
    }

    public final void M(sl2 sl2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!C(sl2Var, list).equals(C((sl2) this.c, list))) {
                    throw null;
                }
            } else {
                nic.d();
                return;
            }
        }
        this.c = sl2Var;
    }

    public final void N(long j, byte[] bArr) {
        File file;
        e30 e30Var = (e30) this.c;
        if (e30Var.g) {
            e30Var.g = false;
            e30Var.b.h();
            return;
        }
        r30 r30Var = e30Var.b;
        r30Var.getClass();
        r30.q();
        p30 p30Var = r30Var.z;
        if (r30Var.G == 5 && p30Var != null) {
            file = p30Var.b;
        } else {
            file = null;
        }
        xq6 xq6Var = (xq6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = xq6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            zd4.e("AudioRecorderV2 failed", illegalStateException);
            or7.f(mediaController.i1).k(or7.m2, Integer.valueOf(mediaController.h1));
            mediaController.u(false);
            return;
        }
        MediaController mediaController2 = xq6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.K0(file, j, bArr);
        nv6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, iv6.a(mediaController2, file.getAbsolutePath(), mediaController2.K1));
        or7.f(mediaController2.i1).k(or7.o2, new Object[0]);
        or7.f(mediaController2.i1).k(or7.r2, Integer.valueOf(mediaController2.h1), mediaController2.g1, file.getAbsolutePath());
        mediaController2.b0(false);
        MediaController.l0(false);
    }

    public final void O(yp4 yp4Var) {
        kj0 kj0Var = (kj0) this.c;
        jc9 jc9Var = (jc9) this.b;
        int i = yp4Var.b;
        if (i == 0) {
            kj0Var.execute(new ewd(jc9Var, yp4Var.a, (byte) 3));
        } else {
            kj0Var.execute(new rv(jc9Var, i));
        }
    }

    public final Task P(Intent intent) {
        boolean z;
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z2 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        hc hcVar = (hc) this.c;
        if (q1f.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        } else {
            z = false;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z2 = true;
        }
        if (z && !z2) {
            return t(context, intent, z2);
        }
        return Tasks.call(hcVar, new o83(context, intent, (byte) 4)).continueWithTask(hcVar, new ah(context, intent, z2, (byte) 7));
    }

    public final void Q() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void R(g07 g07Var, Handler handler) {
        j07 j07Var = (j07) this.b;
        synchronized (j07Var.d) {
            j07Var.l = g07Var;
            j07Var.a.setCallback((f07) g07Var.e, handler);
            g07Var.d0(j07Var, handler);
        }
    }

    public final void S(boolean z) {
        j04 j04Var = (j04) ((t07) ((sq3) this.c).a).c;
        if (j04Var.c != z) {
            if (j04Var.b != null) {
                py3 a = py3.a();
                i04 i04Var = j04Var.b;
                a.getClass();
                c2f.a(i04Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(i04Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            j04Var.c = z;
            if (z) {
                j04.a(j04Var.a, py3.a().b());
            }
        }
    }

    public final void T(tw6 tw6Var) {
        j07 j07Var = (j07) this.b;
        j07Var.i = tw6Var;
        MediaSession mediaSession = j07Var.a;
        Bundle bundle = tw6Var.a;
        MediaMetadata mediaMetadata = tw6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) tw6.c.get(str);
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
                bld.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            tw6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void U(ik8 ik8Var) {
        RemoteCallbackList remoteCallbackList;
        j07 j07Var = (j07) this.b;
        j07Var.g = ik8Var;
        synchronized (j07Var.d) {
            int beginBroadcast = j07Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = j07Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((jn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(ik8Var);
                } catch (RemoteException | SecurityException e2) {
                    bld.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = j07Var.a;
        PlaybackState playbackState = ik8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(ik8Var.a, ik8Var.b, ik8Var.d, ik8Var.n);
            builder.setBufferedPosition(ik8Var.c);
            builder.setActions(ik8Var.e);
            builder.setErrorMessage(ik8Var.h);
            for (hk8 hk8Var : ik8Var.r) {
                hk8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(hk8Var.a, hk8Var.b, hk8Var.c);
                builder2.setExtras(hk8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(ik8Var.s);
            builder.setExtras(ik8Var.w);
            playbackState = builder.build();
            ik8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void V(pt8 pt8Var) {
        this.b = pt8Var;
        if (pt8Var.a() != null) {
            pt8Var.a().getClass();
            String str = pt8Var.a().d;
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
                long j = ((r07) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    bld.d("MediaSessionCompat", rw6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        j07 j07Var = (j07) this.b;
        MediaSession mediaSession = j07Var.a;
        j07Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            r07 r07Var = (r07) obj2;
            MediaSession.QueueItem queueItem = r07Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(r07Var.a.a(), r07Var.b);
                r07Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void X(ArrayList arrayList) {
        nv7 nv7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((mv7) arrayList.get(i)).a == 1) {
                try {
                    nv7Var = new nv7((mv7) arrayList.get(i));
                } catch (lv7 unused) {
                    nv7Var = null;
                }
                this.c = nv7Var;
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
                if (((b35) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t07.a(float):boolean");
    }

    @Override
    public final void b(er9 er9Var, String str) {
        w82 w82Var = (w82) this.c;
        v2c v2cVar = w82Var.M;
        if (v2cVar == null) {
            atb atbVar = (atb) this.b;
            v2cVar = new v2c(new r82(this, atbVar, (byte) 0), atbVar);
            w82Var.M = v2cVar;
        }
        v2cVar.e(er9Var, str);
    }

    @Override
    public final void c(int i) {
        ((w82) this.c).k0(74, i);
    }

    @Override
    public final n83 createDataSource() {
        return new wb3((Context) this.b, ((wj4) this.c).createDataSource());
    }

    @Override
    public final void d() {
        int i;
        w82 w82Var = (w82) this.c;
        in9 in9Var = w82Var.K;
        nn9 nn9Var = w82Var.L;
        if (nn9Var != null) {
            wm9 wm9Var = in9Var.v3;
            if (wm9Var != null && wm9Var.w() && in9Var.K4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (nn9Var.b0 == 2) {
                nn9Var.c0 = i;
            } else {
                nn9Var.g(i, true);
            }
            if (i != 0) {
                w82Var.t0();
            }
        }
        w82Var.w0();
    }

    @Override
    public final void dismiss() {
        switch (this.a) {
            case 13:
                ((hx5) this.b).v();
                return;
            default:
                ((ig3) this.c).dismiss();
                return;
        }
    }

    @Override
    public final void f() {
        nn9 nn9Var = ((w82) this.c).L;
        if (nn9Var != null) {
            int i = nn9Var.b0;
            if (i == 2) {
                i = 0;
            }
            nn9Var.c0 = i;
            nn9Var.e(false, false);
            nn9Var.g(2, true);
        }
    }

    @Override
    public final void g(xk9 xk9Var, boolean z) {
        ((w82) this.c).d.A0(xk9Var, z);
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final void i() {
        ((hx5) this.b).v();
        ov1 ov1Var = (ov1) this.c;
        ov1Var.Gc(true);
        p31.A(ov1Var, ov1Var.getMessagesController().p2(ov1Var.l6, ov1Var.c(), null), ov1Var.Da).j();
    }

    @Override
    public final void j() {
        w82 w82Var = (w82) this.c;
        if (w82Var.getCurrentItemTop() != w82Var.U) {
            w82Var.d.q1(w82Var, 0);
        }
        w82Var.x0();
        w82Var.s0();
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final java.lang.Object k(defpackage.mo4 r7, defpackage.dy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t07.k(mo4, dy2):java.lang.Object");
    }

    @Override
    public final void l(xk0 xk0Var) {
        w82 w82Var = (w82) this.c;
        j22 j22Var = w82Var.d;
        e eVar = j22Var.k1;
        if (eVar != null && xk0Var != null && (xk0Var.b instanceof TL_iv.pageBlockMap) && gl.I1(eVar)) {
            j22 j22Var2 = new j22(w82Var.getContext(), j22Var.k1, false, false, false, null);
            j22Var2.d3 = new Object();
            j22Var2.Q0 = true;
            j22Var2.B2.setVisibility(8);
            j22Var2.v4 = new he(w82Var, xk0Var, j22Var2, (byte) 26);
            j22Var2.v0();
            j22Var2.show();
        }
    }

    @Override
    public final void m(f71 f71Var, o71 o71Var, boolean z) {
        ig3 ig3Var = (ig3) this.c;
        hg3 hg3Var = ig3Var.O1;
        if (o71Var != null) {
            ((p71) this.b).i(o71Var);
            ig3Var.V1.e();
            p71 p71Var = ig3Var.X1;
            h65[] h65VarArr = ig3Var.S1;
            vh2[] vh2VarArr = ig3Var.T1;
            vh2 vh2Var = vh2VarArr[0];
            if (vh2Var != null) {
                h65 h65Var = h65VarArr[0];
                boolean z2 = p71Var.m;
                h65Var.b = z2;
                vh2Var.c(z2, true);
            }
            vh2 vh2Var2 = vh2VarArr[1];
            if (vh2Var2 != null) {
                h65 h65Var2 = h65VarArr[1];
                boolean z3 = p71Var.n;
                h65Var2.b = z3;
                vh2Var2.c(z3, true);
            }
            vh2 vh2Var3 = vh2VarArr[2];
            if (vh2Var3 != null) {
                h65 h65Var3 = h65VarArr[2];
                boolean z4 = p71Var.o;
                h65Var3.b = z4;
                vh2Var3.c(z4, true);
            }
            vh2 vh2Var4 = vh2VarArr[3];
            if (vh2Var4 != null) {
                h65 h65Var4 = h65VarArr[3];
                boolean z5 = p71Var.p;
                h65Var4.b = z5;
                vh2Var4.c(z5, true);
            }
            vh2 vh2Var5 = vh2VarArr[4];
            if (vh2Var5 != null) {
                h65 h65Var5 = h65VarArr[4];
                boolean z6 = p71Var.q;
                h65Var5.b = z6;
                vh2Var5.c(z6, true);
            }
            ig3Var.R1.a(hg3Var.d(), true);
            hg3Var.c(true);
        }
    }

    @Override
    public final void n(boolean z, float f2) {
        jl0.i1 = f2;
        ((TextView) this.b).setText("Saturation " + (f2 * 5.0f));
        wra wraVar = ((jl0) this.c).h1;
        wraVar.L();
        wraVar.K();
    }

    @Override
    public final void o() {
        ((hx5) this.b).v();
        ov1 ov1Var = (ov1) this.c;
        if (ov1Var.l6 != 0 && ov1Var.g4 != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", ov1Var.l6);
            if (ov1Var.c() != 0) {
                bundle.putLong("topic_id", ov1Var.c());
            }
            ov1Var.presentFragment(new sz8(bundle, ov1Var.Da));
        }
    }

    @Override
    public final void onContentChanged() {
        w82 w82Var = (w82) this.c;
        nn9 nn9Var = w82Var.L;
        if (nn9Var != null) {
            nn9Var.setSendLoading(w82Var.K.o3());
        }
        w82Var.r0(true);
        w82Var.v0();
        m82 m82Var = w82Var.m0;
        gl.r(m82Var);
        gl.e3(m82Var, 1000L);
    }

    @Override
    public final void p() {
        ((wu3) this.c).b(((fv3) this.b).getText());
    }

    @Override
    public final void q(int i) {
        w82 w82Var = (w82) this.c;
        w82Var.d.q1(w82Var, i);
        w82Var.x0();
        w82Var.s0();
    }

    @Override
    public final void r() {
        ((hx5) this.b).v();
        ov1 ov1Var = (ov1) this.c;
        SharedPreferences sharedPreferences = fg7.s1(ov1.K3(ov1Var)).X3;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + pt7.p(ov1Var.l6, ov1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + pt7.p(ov1Var.l6, ov1Var.c(), false), z2).apply();
        if (p31.a(ov1Var)) {
            p31.S(z ? 1 : 0, ov1Var.getResourceProvider(), ov1Var).j();
        }
        ov1Var.xd(false);
    }

    @Override
    public final void s(int i) {
        ((hx5) this.b).v();
        ov1 ov1Var = (ov1) this.c;
        if (i == 0) {
            if (ov1Var.getMessagesController().p2(ov1Var.l6, ov1Var.c(), null)) {
                ov1Var.Gc(true);
            }
            if (p31.a(ov1Var)) {
                p31.z(ov1Var, 4, i, ov1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        ov1Var.getNotificationsController().H(ov1Var.l6, i, ov1Var.c());
        if (p31.a(ov1Var)) {
            p31.z(ov1Var, 5, i, ov1Var.getResourceProvider()).j();
        }
    }

    public final oi0 u() {
        if (((pt8) this.b) != null) {
            return new oi0(this);
        }
        u5d.j("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override
    public final void v(hn9 hn9Var, View view) {
        w82 w82Var = (w82) this.c;
        hx5 hx5Var = new hx5(w82Var, (atb) this.b, view, false, false, true);
        hx5Var.b0 = true;
        e eVar = w82Var.d.k1;
        w82Var.getContext();
        w82Var.T = vn9.b(hx5Var, eVar, hn9Var, true);
    }

    @Override
    public final void w() {
        nn9 nn9Var = ((w82) this.c).L;
        if (nn9Var != null) {
            int i = 0;
            nn9Var.e(false, true);
            int i2 = nn9Var.c0;
            if (i2 != 2) {
                i = i2;
            }
            nn9Var.g(i, true);
        }
    }

    @Override
    public final Object y(Uri uri, r83 r83Var) {
        gi4 gi4Var = (gi4) ((r28) this.b).y(uri, r83Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (gi4) gi4Var.a(list);
        }
        return gi4Var;
    }

    public final boolean z(int i) {
        return ((jm4) this.b).a.get(i);
    }

    @Override
    public final void H() {
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void x() {
    }

    public t07(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public t07(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public t07(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = ByteBuffer.allocateDirect(500);
                return;
            case 25:
                this.b = new HashMap();
                this.c = sl2.b;
                return;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new ucd(this);
                return;
        }
    }

    public t07(EditText editText, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                this.b = editText;
                j04 j04Var = new j04(editText);
                this.c = j04Var;
                editText.addTextChangedListener(j04Var);
                if (ty3.b == null) {
                    synchronized (ty3.a) {
                        if (ty3.b == null) {
                            ?? factory = new Editable.Factory();
                            try {
                                ty3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, ty3.class.getClassLoader());
                            } catch (Throwable unused) {
                            }
                            ty3.b = factory;
                        }
                    }
                }
                editText.setEditableFactory(ty3.b);
                return;
            default:
                this.b = editText;
                ?? obj = new Object();
                obj.a = new t07(editText, (byte) 24);
                this.c = obj;
                return;
        }
    }

    public t07(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 20:
                wj4 wj4Var = new wj4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = wj4Var;
                return;
            default:
                this.b = context;
                this.c = new hc((byte) 1);
                return;
        }
    }

    public t07(jm4 jm4Var, SparseArray sparseArray) {
        this.a = (byte) 3;
        this.b = jm4Var;
        SparseBooleanArray sparseBooleanArray = jm4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = jm4Var.a(i);
            tj tjVar = (tj) sparseArray.get(a);
            tjVar.getClass();
            sparseArray2.append(a, tjVar);
        }
        this.c = sparseArray2;
    }

    public t07(String str) {
        this.a = (byte) 26;
        this.c = null;
        this.b = str;
    }

    public t07(byte b, boolean z) {
        this.a = b;
    }

    public t07(jb3 jb3Var) {
        this.a = (byte) 21;
        this.b = jb3Var;
        this.c = new AtomicBoolean(false);
    }
}
