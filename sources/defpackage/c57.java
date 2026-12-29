package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.ViewGroup;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public class c57 implements he2, q22, ic6, br2, SuccessContinuation, g55, f91, mx3 {
    public static s4g e;
    public final byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public c57(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        s47 s47Var;
        int i;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (!TextUtils.isEmpty(str)) {
            if (componentName == null) {
                int i2 = a87.b;
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                intent.setPackage(context.getPackageName());
                List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                if (queryBroadcastReceivers.size() == 1) {
                    ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                    componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                } else if (queryBroadcastReceivers.size() > 1) {
                    tgg.g("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = componentName2;
                if (componentName == null) {
                    tgg.f("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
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
                s47Var = new s47(context, str, bundle);
                this.b = s47Var;
            } else if (i3 >= 29) {
                s47Var = new s47(context, str, bundle);
                this.b = s47Var;
            } else if (i3 >= 28) {
                s47Var = new s47(context, str, bundle);
                this.b = s47Var;
            } else {
                s47Var = new s47(context, str, bundle);
                this.b = s47Var;
            }
            Looper myLooper = Looper.myLooper();
            H(new p47((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
            s47Var.a.setMediaButtonReceiver(pendingIntent);
            this.c = new cf3(context, this);
            return;
        }
        ej6.j("tag must not be null or empty");
        throw null;
    }

    public static void b(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(mb3.a[i]);
        if (i2 != 0) {
            iArr2[0] = (iArr2[0] + 1) % 103;
        }
        iArr[0] = ((i * iArr2[0]) + iArr[0]) % 103;
    }

    public static Task f(Context context, Intent intent, boolean z) {
        s4g s4gVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            s4gVar = e;
            if (s4gVar == null) {
                s4gVar = new s4g(context);
                e = s4gVar;
            }
        }
        if (z) {
            if (zia.r().x(context)) {
                qjg.c(context, s4gVar, intent);
            } else {
                s4gVar.b(intent);
            }
            return Tasks.forResult(-1);
        }
        return s4gVar.b(intent).continueWith(new lc((byte) 1), new bs3((byte) 26));
    }

    public static boolean g(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c57.g(int, int, java.lang.CharSequence):boolean");
    }

    public static km2 t(km2 km2Var, List list) {
        km2Var.getClass();
        Map map = km2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new km2(hashMap);
    }

    @Override
    public final void A(long j) {
        ((e) this.b).presentFragment(yv1.ra(j));
        ((uq2) this.c).dismiss();
    }

    public final void B(long j, File file) {
        synchronized (((v40) this.c).c) {
            ((v40) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final void C(long j, File file) {
        synchronized (((v40) this.c).c) {
            ((v40) this.c).d.put(Long.valueOf(j), file);
        }
        ((v40) this.c).a.post(new u40(this, j, (mv6) this.b, file, (byte) 1));
    }

    public final void D(km2 km2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!t(km2Var, list).equals(t((km2) this.c, list))) {
                    throw null;
                }
            } else {
                cze.e();
                return;
            }
        }
        this.c = km2Var;
    }

    public final boolean E(g9 g9Var, p97 p97Var) {
        ViewGroup viewGroup = ((nq) this.c).N;
        WeakHashMap weakHashMap = cif.a;
        shf.c(viewGroup);
        zzf zzfVar = (zzf) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) zzfVar.b;
        bqb p = zzfVar.p(g9Var);
        qva qvaVar = (qva) zzfVar.e;
        Menu menu = (Menu) qvaVar.get(p97Var);
        if (menu == null) {
            menu = new na7((Context) zzfVar.c, p97Var);
            qvaVar.put(p97Var, menu);
        }
        return callback.onPrepareActionMode(p, menu);
    }

    public final void F(ts4 ts4Var) {
        xk0 xk0Var = (xk0) this.c;
        q8b q8bVar = (q8b) this.b;
        int i = ts4Var.b;
        if (i == 0) {
            xk0Var.execute(new trg(q8bVar, ts4Var.a, (byte) 3));
        } else {
            xk0Var.execute(new bx(q8bVar, i));
        }
    }

    public final Task G(Intent intent) {
        boolean z;
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z2 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        lc lcVar = (lc) this.c;
        if (kyh.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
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
        return Tasks.call(lcVar, new j93(context, intent, (byte) 3)).continueWithTask(lcVar, new ii(context, intent, z2, (byte) 7));
    }

    public final void H(p47 p47Var, Handler handler) {
        s47 s47Var = (s47) this.b;
        synchronized (s47Var.d) {
            s47Var.l = p47Var;
            s47Var.a.setCallback((o47) p47Var.e, handler);
            p47Var.d0(s47Var, handler);
        }
    }

    public final void I(e17 e17Var) {
        s47 s47Var = (s47) this.b;
        s47Var.i = e17Var;
        MediaSession mediaSession = s47Var.a;
        Bundle bundle = e17Var.a;
        MediaMetadata mediaMetadata = e17Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) e17.c.get(str);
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
                tgg.h("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            e17Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void J(vp8 vp8Var) {
        RemoteCallbackList remoteCallbackList;
        s47 s47Var = (s47) this.b;
        s47Var.g = vp8Var;
        synchronized (s47Var.d) {
            int beginBroadcast = s47Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = s47Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((yq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(vp8Var);
                } catch (RemoteException | SecurityException e2) {
                    tgg.e("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = s47Var.a;
        PlaybackState playbackState = vp8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(vp8Var.a, vp8Var.b, vp8Var.d, vp8Var.n);
            builder.setBufferedPosition(vp8Var.c);
            builder.setActions(vp8Var.e);
            builder.setErrorMessage(vp8Var.h);
            for (up8 up8Var : vp8Var.r) {
                up8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(up8Var.a, up8Var.b, up8Var.c);
                builder2.setExtras(up8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(vp8Var.s);
            builder.setExtras(vp8Var.w);
            playbackState = builder.build();
            vp8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void K(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((a57) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    tgg.e("MediaSessionCompat", zt6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        s47 s47Var = (s47) this.b;
        MediaSession mediaSession = s47Var.a;
        s47Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            a57 a57Var = (a57) obj2;
            MediaSession.QueueItem queueItem = a57Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(a57Var.a.a(), a57Var.b);
                a57Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final e0f L(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((w2a[]) this.c)[i2];
                }
                i2++;
            } else {
                tgg.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new fs3();
            }
        }
    }

    @Override
    public final boolean L1() {
        return false;
    }

    public final void M() {
        BasePendingResult[] basePendingResultArr;
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((z75) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
    public final void O() {
        uq2 uq2Var = (uq2) this.c;
        uq2Var.u1.d.j3.O(true);
        uq2Var.t1.d.j3.O(true);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a(m81 m81Var, w81 w81Var, boolean z) {
        oi3 oi3Var = (oi3) this.c;
        ni3 ni3Var = oi3Var.R1;
        if (w81Var != null) {
            ((x81) this.b).i(w81Var);
            oi3Var.Y1.e();
            x81 x81Var = oi3Var.a2;
            eb5[] eb5VarArr = oi3Var.V1;
            oi2[] oi2VarArr = oi3Var.W1;
            oi2 oi2Var = oi2VarArr[0];
            if (oi2Var != null) {
                eb5 eb5Var = eb5VarArr[0];
                boolean z2 = x81Var.m;
                eb5Var.b = z2;
                oi2Var.c(z2, true);
            }
            oi2 oi2Var2 = oi2VarArr[1];
            if (oi2Var2 != null) {
                eb5 eb5Var2 = eb5VarArr[1];
                boolean z3 = x81Var.n;
                eb5Var2.b = z3;
                oi2Var2.c(z3, true);
            }
            oi2 oi2Var3 = oi2VarArr[2];
            if (oi2Var3 != null) {
                eb5 eb5Var3 = eb5VarArr[2];
                boolean z4 = x81Var.o;
                eb5Var3.b = z4;
                oi2Var3.c(z4, true);
            }
            oi2 oi2Var4 = oi2VarArr[3];
            if (oi2Var4 != null) {
                eb5 eb5Var4 = eb5VarArr[3];
                boolean z5 = x81Var.p;
                eb5Var4.b = z5;
                oi2Var4.c(z5, true);
            }
            oi2 oi2Var5 = oi2VarArr[4];
            if (oi2Var5 != null) {
                eb5 eb5Var5 = eb5VarArr[4];
                boolean z6 = x81Var.q;
                eb5Var5.b = z6;
                oi2Var5.c(z6, true);
            }
            oi3Var.U1.a(ni3Var.d(), true);
            ni3Var.c(true);
        }
    }

    @Override
    public final void close() {
        ((uq2) this.c).m1.E(0);
    }

    @Override
    public final EGLContext d(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext h = agg.h((EGLContext) this.b, eGLDisplay, i, iArr);
        ((ArrayList) this.c).add(h);
        return h;
    }

    @Override
    public final void dismiss() {
        switch (this.a) {
            case 13:
                ((h16) this.b).v();
                return;
            default:
                ((oi3) this.c).dismiss();
                return;
        }
    }

    @Override
    public final void e() {
        ((ob2) this.c).l0(true);
    }

    @Override
    public final EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        int[] iArr;
        int[] iArr2 = agg.e;
        if (i != 3 && i != 10) {
            if (i != 7 && i != 6) {
                ej6.j(mob.j(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = agg.b;
            if (!z) {
                if (i == 6) {
                    if (agg.s()) {
                        iArr2 = agg.c;
                    } else {
                        throw new p55("BT.2020 PQ OpenGL output isn't supported.");
                    }
                } else if (agg.t("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                    iArr2 = agg.d;
                } else {
                    throw new p55("BT.2020 HLG OpenGL output isn't supported.");
                }
            }
        } else {
            iArr = agg.a;
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, agg.q(eGLDisplay, iArr), obj, iArr2, 0);
        agg.c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    @Override
    public final void i() {
        ob2 ob2Var = (ob2) this.c;
        c06 c06Var = new c06((Context) this.b, ob2Var.p0, ob2Var.c0, ob2Var.s0, ob2Var, ob2Var.d0, true, qe2.T(ob2Var.b0));
        ob2Var.t0 = c06Var;
        c06Var.show();
    }

    @Override
    public final n55 j(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        agg.d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        agg.d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        agg.d();
        return new n55(i, iArr[0], i2, i3);
    }

    @Override
    public final void k(o1 o1Var) {
        ex7.f(((i92) this.c).M).d(o1Var);
    }

    @Override
    public final void l() {
        ((ex3) this.c).b(((ox3) this.b).getText());
    }

    @Override
    public final EGLSurface o(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return agg.i(eGLContext, eGLDisplay);
    }

    @Override
    public final void p() {
        ((h16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        yv1Var.Zc(true);
        v41.A(yv1Var, yv1Var.getMessagesController().t2(yv1Var.q6, yv1Var.b(), null), yv1Var.Na).j();
    }

    public final void q(int i, int i2, CharSequence charSequence) {
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        String str;
        int i11 = i2 + 1;
        if (i11 >= charSequence.length()) {
            z = true;
        } else {
            z = false;
        }
        int[] iArr = {1, 2};
        int i12 = 0;
        int i13 = Integer.MAX_VALUE;
        int i14 = 5;
        for (int i15 = 1; i12 <= i15; i15 = 1) {
            if (g(iArr[i12], i2, charSequence)) {
                int i16 = iArr[i12];
                if (i != i16) {
                    i6 = i11;
                    if (i16 != i15) {
                        if (i16 != 2) {
                            if (i16 != 3) {
                                i7 = 4;
                                if (i16 == 4) {
                                    str = "NONE";
                                } else {
                                    throw null;
                                }
                            } else {
                                i7 = 4;
                                str = "C";
                            }
                        } else {
                            i7 = 4;
                            str = "B";
                        }
                    } else {
                        i7 = 4;
                        str = "A";
                    }
                    if (str.equals("A")) {
                        i9 = 1;
                    } else if (str.equals("B")) {
                        i9 = 2;
                    } else if (str.equals("C")) {
                        i9 = 3;
                    } else if (str.equals("SHIFT")) {
                        i9 = i7;
                    } else if (str.equals("NONE")) {
                        i9 = 5;
                    } else {
                        ej6.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i9 = 0;
                    }
                    i8 = 2;
                } else {
                    i6 = i11;
                    i7 = 4;
                    i8 = 1;
                    i9 = 5;
                }
                if (!z) {
                    i8 += ((int[][]) this.b)[nu8.F(iArr[i12])][i6];
                }
                if (i8 < i13) {
                    i13 = i8;
                    i14 = i9;
                }
                if (i == iArr[(i12 + 1) % 2]) {
                    if (!z) {
                        i10 = ((int[][]) this.b)[nu8.F(i)][i6] + 2;
                    } else {
                        i10 = 2;
                    }
                    if (i10 < i13) {
                        i13 = i10;
                        i14 = i7;
                    }
                }
            } else {
                i6 = i11;
            }
            i12++;
            i11 = i6;
        }
        if (g(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            if (charSequence.charAt(i2) == 241) {
                i5 = 1;
            } else {
                i5 = 2;
            }
            int i17 = i2 + i5;
            if (i17 < charSequence.length()) {
                i3 += ((int[][]) this.b)[2][i17];
            }
            if (i3 < i13) {
                i13 = i3;
                i14 = i4;
            }
        }
        if (i13 != Integer.MAX_VALUE) {
            ((int[][]) this.b)[nu8.F(i)][i2] = i13;
            ((int[][]) this.c)[nu8.F(i)][i2] = i14;
            return;
        }
        dn7.i(charSequence.charAt(i2), "Bad character in input: ASCII value=");
    }

    @Override
    public final void r() {
        ((h16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        if (yv1Var.q6 != 0 && yv1Var.k4 != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", yv1Var.q6);
            if (yv1Var.b() != 0) {
                bundle.putLong("topic_id", yv1Var.b());
            }
            yv1Var.presentFragment(new j59(bundle, yv1Var.Na));
        }
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        fs9 fs9Var = ((i92) this.c).N;
        w22 w22Var = (w22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            nm0 nm0Var = fs9Var.m4;
            fs9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof bw6) {
                    if (nm0Var != null) {
                        fs9Var.Y1(nm0Var, (bw6) obj);
                    } else {
                        fs9Var.j2((bw6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        fs9Var.m4 = null;
        w22Var.W(true);
    }

    @Override
    public final void s(EGLDisplay eGLDisplay) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            agg.k((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        agg.c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        agg.c("Error terminating display");
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        u03 u03Var = (u03) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            bi4 bi4Var = u03Var.g;
            for (File file : bi4.e(((File) bi4Var.c).listFiles(u03.r))) {
                file.delete();
            }
            bi4 bi4Var2 = u03Var.m.b.b;
            c23.b(bi4.e(((File) bi4Var2.e).listFiles()));
            c23.b(bi4.e(((File) bi4Var2.f).listFiles()));
            c23.b(bi4.e(((File) bi4Var2.h).listFiles()));
            u03Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        q83 q83Var = u03Var.b;
        if (booleanValue) {
            q83Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((e23) u03Var.e.b, new kq6(this, (byte) 25));
        }
        rfe.b("An invalid data collection token was used.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                try {
                    ol0 ol0Var = (ol0) this.c;
                    if (ol0Var == null) {
                        ol0Var = ((d57) this.b).F();
                        this.c = ol0Var;
                    }
                    return ol0Var.toString();
                } catch (nw7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final void u(ub3 ub3Var) {
        synchronized (ub3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new m50(this, ub3Var, (byte) 0));
        }
    }

    public final void v() {
        b62 b62Var = (b62) this.c;
        if (b62Var.Y0 == this.b) {
            b62Var.Y0 = null;
            b62Var.X0 = false;
        }
    }

    @Override
    public final void w() {
        ((h16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        SharedPreferences sharedPreferences = mk7.w1(yv1.O3(yv1Var)).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + dz7.p(yv1Var.q6, yv1Var.b(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + dz7.p(yv1Var.q6, yv1Var.b(), false), z2).apply();
        if (v41.a(yv1Var)) {
            v41.S(z ? 1 : 0, yv1Var.getResourceProvider(), yv1Var).j();
        }
        yv1Var.Td(false);
    }

    public final mq7 x(int i, long j, boolean z) {
        j75 j75Var = (j75) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray z2 = j75Var.z(j, 0L);
        if (z2 != null) {
            obj = z2.get(j2);
        }
        mq7 mq7Var = (mq7) obj;
        if (mq7Var == null && z) {
            mq7 mq7Var2 = new mq7();
            j75Var.J(j, 0L, j2, mq7Var2);
            return mq7Var2;
        }
        return mq7Var;
    }

    public final void y(g9 g9Var) {
        zzf zzfVar = (zzf) this.b;
        ((ActionMode.Callback) zzfVar.b).onDestroyActionMode(zzfVar.p(g9Var));
        nq nqVar = (nq) this.c;
        if (nqVar.I != null) {
            nqVar.f.getDecorView().removeCallbacks(nqVar.J);
        }
        if (nqVar.H != null) {
            ujf ujfVar = nqVar.K;
            if (ujfVar != null) {
                ujfVar.b();
            }
            ujf a = cif.a(nqVar.H);
            a.a(0.0f);
            nqVar.K = a;
            a.d(new dq(this, (byte) 2));
        }
        nqVar.y = null;
        ViewGroup viewGroup = nqVar.N;
        WeakHashMap weakHashMap = cif.a;
        shf.c(viewGroup);
        nqVar.y();
    }

    @Override
    public final void z(int i) {
        ((h16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        if (i == 0) {
            if (yv1Var.getMessagesController().t2(yv1Var.q6, yv1Var.b(), null)) {
                yv1Var.Zc(true);
            }
            if (v41.a(yv1Var)) {
                v41.z(yv1Var, 4, i, yv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        yv1Var.getNotificationsController().H(yv1Var.q6, i, yv1Var.b());
        if (v41.a(yv1Var)) {
            v41.z(yv1Var, 5, i, yv1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void V(k2d k2dVar) {
    }

    public c57(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public c57(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public c57(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new j75((byte) 13);
                this.c = new SparseIntArray();
                return;
            case 24:
                this.b = EGL14.EGL_NO_CONTEXT;
                this.c = new ArrayList();
                return;
            case 27:
                int i = rv5.c;
                this.c = new mwa(-2);
                this.b = new yu5(4);
                return;
            case 29:
                this.b = new HashMap();
                this.c = km2.b;
                return;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new o8g(this);
                return;
        }
    }

    public c57(d57 d57Var) {
        this.a = (byte) 8;
        this.b = d57Var;
    }

    public c57(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = context.getApplicationContext();
                this.c = new ic3((byte) 16);
                return;
            default:
                this.b = context;
                this.c = new lc((byte) 1);
                return;
        }
    }

    public c57(g93 g93Var) {
        this.a = (byte) 21;
        f51 f51Var = new f51((byte) 0);
        f51Var.c = new yji((byte) 18);
        this.c = f51Var;
        this.b = g93Var;
    }

    public c57(Set set) {
        this.a = (byte) 27;
        wyh.q(!set.isEmpty());
        wyh.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", ly3.e.containsAll(set));
        this.c = rv5.q(set);
        this.b = new yu5(4);
    }

    public c57(List list) {
        this.a = (byte) 27;
        int i = rv5.c;
        this.c = new mwa(-2);
        yu5 yu5Var = new yu5(4);
        yu5Var.d(list);
        this.b = yu5Var;
    }

    public c57(Handler handler, q50 q50Var) {
        this.a = (byte) 6;
        if (q50Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = q50Var;
    }

    public c57(byte b, boolean z) {
        this.a = b;
    }

    public c57(x14 x14Var) {
        this.a = (byte) 28;
        this.c = x14Var;
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
