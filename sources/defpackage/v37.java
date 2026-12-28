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
public class v37 implements ge2, p22, ec6, ar2, SuccessContinuation, f55, e91, lx3 {
    public static x0g e;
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
                    cdg.g("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = componentName2;
                if (componentName == null) {
                    cdg.f("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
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
            H(new i37((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
            l37Var.a.setMediaButtonReceiver(pendingIntent);
            this.c = new bf3(context, this);
            return;
        }
        ji6.l("tag must not be null or empty");
        throw null;
    }

    public static void b(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(lb3.a[i]);
        if (i2 != 0) {
            iArr2[0] = (iArr2[0] + 1) % 103;
        }
        iArr[0] = ((i * iArr2[0]) + iArr[0]) % 103;
    }

    public static Task f(Context context, Intent intent, boolean z) {
        x0g x0gVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            x0gVar = e;
            if (x0gVar == null) {
                x0gVar = new x0g(context);
                e = x0gVar;
            }
        }
        if (z) {
            if (fha.r().x(context)) {
                xfg.c(context, x0gVar, intent);
            } else {
                x0gVar.b(intent);
            }
            return Tasks.forResult(-1);
        }
        return x0gVar.b(intent).continueWith(new lc((byte) 1), new as3((byte) 27));
    }

    public static boolean g(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.g(int, int, java.lang.CharSequence):boolean");
    }

    public static jm2 t(jm2 jm2Var, List list) {
        jm2Var.getClass();
        Map map = jm2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new jm2(hashMap);
    }

    @Override
    public final void A(long j) {
        ((e) this.b).presentFragment(yv1.ra(j));
        ((tq2) this.c).dismiss();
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
        ((v40) this.c).a.post(new u40(this, j, (gu6) this.b, file, (byte) 1));
    }

    public final void D(jm2 jm2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!t(jm2Var, list).equals(t((jm2) this.c, list))) {
                    throw null;
                }
            } else {
                wte.g();
                return;
            }
        }
        this.c = jm2Var;
    }

    public final boolean E(g9 g9Var, j87 j87Var) {
        ViewGroup viewGroup = ((nq) this.c).N;
        WeakHashMap weakHashMap = fef.a;
        vdf.c(viewGroup);
        ewf ewfVar = (ewf) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) ewfVar.b;
        tnb p = ewfVar.p(g9Var);
        wta wtaVar = (wta) ewfVar.e;
        Menu menu = (Menu) wtaVar.get(j87Var);
        if (menu == null) {
            menu = new h97((Context) ewfVar.c, j87Var);
            wtaVar.put(j87Var, menu);
        }
        return callback.onPrepareActionMode(p, menu);
    }

    public final void F(ss4 ss4Var) {
        xk0 xk0Var = (xk0) this.c;
        x6b x6bVar = (x6b) this.b;
        int i = ss4Var.b;
        if (i == 0) {
            xk0Var.execute(new zng(x6bVar, ss4Var.a, (byte) 3));
        } else {
            xk0Var.execute(new bx(x6bVar, i));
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
        if (suh.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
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
        return Tasks.call(lcVar, new i93(context, intent, (byte) 3)).continueWithTask(lcVar, new ii(context, intent, z2, (byte) 7));
    }

    public final void H(i37 i37Var, Handler handler) {
        l37 l37Var = (l37) this.b;
        synchronized (l37Var.d) {
            l37Var.l = i37Var;
            l37Var.a.setCallback((h37) i37Var.e, handler);
            i37Var.d0(l37Var, handler);
        }
    }

    public final void I(xz6 xz6Var) {
        l37 l37Var = (l37) this.b;
        l37Var.i = xz6Var;
        MediaSession mediaSession = l37Var.a;
        Bundle bundle = xz6Var.a;
        MediaMetadata mediaMetadata = xz6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) xz6.c.get(str);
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
                cdg.h("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            xz6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void J(do8 do8Var) {
        RemoteCallbackList remoteCallbackList;
        l37 l37Var = (l37) this.b;
        l37Var.g = do8Var;
        synchronized (l37Var.d) {
            int beginBroadcast = l37Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = l37Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((wq5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(do8Var);
                } catch (RemoteException | SecurityException e2) {
                    cdg.e("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = l37Var.a;
        PlaybackState playbackState = do8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(do8Var.a, do8Var.b, do8Var.d, do8Var.n);
            builder.setBufferedPosition(do8Var.c);
            builder.setActions(do8Var.e);
            builder.setErrorMessage(do8Var.h);
            for (co8 co8Var : do8Var.r) {
                co8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(co8Var.a, co8Var.b, co8Var.c);
                builder2.setExtras(co8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(do8Var.s);
            builder.setExtras(do8Var.w);
            playbackState = builder.build();
            do8Var.x = playbackState;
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
                long j = ((t37) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    cdg.e("MediaSessionCompat", ss6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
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

    @Override
    public final boolean K1() {
        return false;
    }

    public final axe L(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((d1a[]) this.c)[i2];
                }
                i2++;
            } else {
                cdg.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new es3();
            }
        }
    }

    public final void M() {
        BasePendingResult[] basePendingResultArr;
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((y75) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
        tq2 tq2Var = (tq2) this.c;
        tq2Var.u1.d.j3.O(true);
        tq2Var.t1.d.j3.O(true);
    }

    @Override
    public final void a(l81 l81Var, v81 v81Var, boolean z) {
        ni3 ni3Var = (ni3) this.c;
        mi3 mi3Var = ni3Var.R1;
        if (v81Var != null) {
            ((w81) this.b).i(v81Var);
            ni3Var.Y1.e();
            w81 w81Var = ni3Var.a2;
            cb5[] cb5VarArr = ni3Var.V1;
            ni2[] ni2VarArr = ni3Var.W1;
            ni2 ni2Var = ni2VarArr[0];
            if (ni2Var != null) {
                cb5 cb5Var = cb5VarArr[0];
                boolean z2 = w81Var.m;
                cb5Var.b = z2;
                ni2Var.c(z2, true);
            }
            ni2 ni2Var2 = ni2VarArr[1];
            if (ni2Var2 != null) {
                cb5 cb5Var2 = cb5VarArr[1];
                boolean z3 = w81Var.n;
                cb5Var2.b = z3;
                ni2Var2.c(z3, true);
            }
            ni2 ni2Var3 = ni2VarArr[2];
            if (ni2Var3 != null) {
                cb5 cb5Var3 = cb5VarArr[2];
                boolean z4 = w81Var.o;
                cb5Var3.b = z4;
                ni2Var3.c(z4, true);
            }
            ni2 ni2Var4 = ni2VarArr[3];
            if (ni2Var4 != null) {
                cb5 cb5Var4 = cb5VarArr[3];
                boolean z5 = w81Var.p;
                cb5Var4.b = z5;
                ni2Var4.c(z5, true);
            }
            ni2 ni2Var5 = ni2VarArr[4];
            if (ni2Var5 != null) {
                cb5 cb5Var5 = cb5VarArr[4];
                boolean z6 = w81Var.q;
                cb5Var5.b = z6;
                ni2Var5.c(z6, true);
            }
            ni3Var.U1.a(mi3Var.d(), true);
            mi3Var.c(true);
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void close() {
        ((tq2) this.c).m1.E(0);
    }

    @Override
    public final EGLContext d(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext h = ncg.h((EGLContext) this.b, eGLDisplay, i, iArr);
        ((ArrayList) this.c).add(h);
        return h;
    }

    @Override
    public final void dismiss() {
        switch (this.a) {
            case 13:
                ((g16) this.b).v();
                return;
            default:
                ((ni3) this.c).dismiss();
                return;
        }
    }

    @Override
    public final void e() {
        ((nb2) this.c).l0(true);
    }

    @Override
    public final EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        int[] iArr;
        int[] iArr2 = ncg.e;
        if (i != 3 && i != 10) {
            if (i != 7 && i != 6) {
                ji6.l(emb.j(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = ncg.b;
            if (!z) {
                if (i == 6) {
                    if (ncg.s()) {
                        iArr2 = ncg.c;
                    } else {
                        throw new o55("BT.2020 PQ OpenGL output isn't supported.");
                    }
                } else if (ncg.t("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                    iArr2 = ncg.d;
                } else {
                    throw new o55("BT.2020 HLG OpenGL output isn't supported.");
                }
            }
        } else {
            iArr = ncg.a;
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, ncg.q(eGLDisplay, iArr), obj, iArr2, 0);
        ncg.c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    @Override
    public final void i() {
        nb2 nb2Var = (nb2) this.c;
        b06 b06Var = new b06((Context) this.b, nb2Var.p0, nb2Var.c0, nb2Var.s0, nb2Var, nb2Var.d0, true, pe2.T(nb2Var.b0));
        nb2Var.t0 = b06Var;
        b06Var.show();
    }

    @Override
    public final m55 j(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        ncg.d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        ncg.d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        ncg.d();
        return new m55(i, iArr[0], i2, i3);
    }

    @Override
    public final void k(o1 o1Var) {
        yv7.f(((h92) this.c).M).d(o1Var);
    }

    @Override
    public final void l() {
        ((dx3) this.c).b(((nx3) this.b).getText());
    }

    @Override
    public final EGLSurface o(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return ncg.i(eGLContext, eGLDisplay);
    }

    @Override
    public final void p() {
        ((g16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        yv1Var.Xc(true);
        u41.A(yv1Var, yv1Var.getMessagesController().t2(yv1Var.q6, yv1Var.b(), null), yv1Var.Na).j();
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
                        ji6.l("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
                    i8 += ((int[][]) this.b)[vs8.F(iArr[i12])][i6];
                }
                if (i8 < i13) {
                    i13 = i8;
                    i14 = i9;
                }
                if (i == iArr[(i12 + 1) % 2]) {
                    if (!z) {
                        i10 = ((int[][]) this.b)[vs8.F(i)][i6] + 2;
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
            ((int[][]) this.b)[vs8.F(i)][i2] = i13;
            ((int[][]) this.c)[vs8.F(i)][i2] = i14;
            return;
        }
        yl7.i(charSequence.charAt(i2), "Bad character in input: ASCII value=");
    }

    @Override
    public final void r() {
        ((g16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        if (yv1Var.q6 != 0 && yv1Var.k4 != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", yv1Var.q6);
            if (yv1Var.b() != 0) {
                bundle.putLong("topic_id", yv1Var.b());
            }
            yv1Var.presentFragment(new r39(bundle, yv1Var.Na));
        }
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        mq9 mq9Var = ((h92) this.c).N;
        v22 v22Var = (v22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            nm0 nm0Var = mq9Var.m4;
            mq9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof uu6) {
                    if (nm0Var != null) {
                        mq9Var.Y1(nm0Var, (uu6) obj);
                    } else {
                        mq9Var.j2((uu6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        mq9Var.m4 = null;
        v22Var.V(true);
    }

    @Override
    public final void s(EGLDisplay eGLDisplay) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            ncg.k((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        ncg.c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        ncg.c("Error terminating display");
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        s03 s03Var = (s03) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            ai4 ai4Var = s03Var.g;
            for (File file : ai4.e(((File) ai4Var.c).listFiles(s03.r))) {
                file.delete();
            }
            ai4 ai4Var2 = s03Var.m.b.b;
            b23.b(ai4.e(((File) ai4Var2.e).listFiles()));
            b23.b(ai4.e(((File) ai4Var2.f).listFiles()));
            b23.b(ai4.e(((File) ai4Var2.h).listFiles()));
            s03Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        p83 p83Var = s03Var.b;
        if (booleanValue) {
            p83Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((d23) s03Var.e.b, new pp6(this, (byte) 25));
        }
        vce.b("An invalid data collection token was used.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                try {
                    ol0 ol0Var = (ol0) this.c;
                    if (ol0Var == null) {
                        ol0Var = ((w37) this.b).F();
                        this.c = ol0Var;
                    }
                    return ol0Var.toString();
                } catch (hv7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final void u(tb3 tb3Var) {
        synchronized (tb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new m50(this, tb3Var, (byte) 0));
        }
    }

    public final void v() {
        a62 a62Var = (a62) this.c;
        if (a62Var.Y0 == this.b) {
            a62Var.Y0 = null;
            a62Var.X0 = false;
        }
    }

    @Override
    public final void w() {
        int i;
        ((g16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        i = ((e) yv1Var).currentAccount;
        SharedPreferences sharedPreferences = gj7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + xx7.p(yv1Var.q6, yv1Var.b(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + xx7.p(yv1Var.q6, yv1Var.b(), false), z2).apply();
        if (u41.a(yv1Var)) {
            u41.S(z ? 1 : 0, yv1Var.getResourceProvider(), yv1Var).j();
        }
        yv1Var.Rd(false);
    }

    public final hp7 x(int i, long j, boolean z) {
        i75 i75Var = (i75) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray z2 = i75Var.z(j, 0L);
        if (z2 != null) {
            obj = z2.get(j2);
        }
        hp7 hp7Var = (hp7) obj;
        if (hp7Var == null && z) {
            hp7 hp7Var2 = new hp7();
            i75Var.J(j, 0L, j2, hp7Var2);
            return hp7Var2;
        }
        return hp7Var;
    }

    public final void y(g9 g9Var) {
        ewf ewfVar = (ewf) this.b;
        ((ActionMode.Callback) ewfVar.b).onDestroyActionMode(ewfVar.p(g9Var));
        nq nqVar = (nq) this.c;
        if (nqVar.I != null) {
            nqVar.f.getDecorView().removeCallbacks(nqVar.J);
        }
        if (nqVar.H != null) {
            xff xffVar = nqVar.K;
            if (xffVar != null) {
                xffVar.b();
            }
            xff a = fef.a(nqVar.H);
            a.a(0.0f);
            nqVar.K = a;
            a.d(new dq(this, (byte) 2));
        }
        nqVar.y = null;
        ViewGroup viewGroup = nqVar.N;
        WeakHashMap weakHashMap = fef.a;
        vdf.c(viewGroup);
        nqVar.y();
    }

    @Override
    public final void z(int i) {
        ((g16) this.b).v();
        yv1 yv1Var = (yv1) this.c;
        if (i == 0) {
            if (yv1Var.getMessagesController().t2(yv1Var.q6, yv1Var.b(), null)) {
                yv1Var.Xc(true);
            }
            if (u41.a(yv1Var)) {
                u41.z(yv1Var, 4, i, yv1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        yv1Var.getNotificationsController().H(yv1Var.q6, i, yv1Var.b());
        if (u41.a(yv1Var)) {
            u41.z(yv1Var, 5, i, yv1Var.getResourceProvider()).j();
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
    public final void p0() {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void W(qzc qzcVar) {
    }

    public v37(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public v37(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public v37(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new i75((byte) 13);
                this.c = new SparseIntArray();
                return;
            case 24:
                this.b = EGL14.EGL_NO_CONTEXT;
                this.c = new ArrayList();
                return;
            case 27:
                int i = pv5.c;
                this.c = new sua(-2);
                this.b = new wu5(4);
                return;
            case 29:
                this.b = new HashMap();
                this.c = jm2.b;
                return;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new u4g(this);
                return;
        }
    }

    public v37(w37 w37Var) {
        this.a = (byte) 8;
        this.b = w37Var;
    }

    public v37(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = context.getApplicationContext();
                this.c = new hc3((byte) 16);
                return;
            default:
                this.b = context;
                this.c = new lc((byte) 1);
                return;
        }
    }

    public v37(f93 f93Var) {
        this.a = (byte) 21;
        e51 e51Var = new e51((byte) 0);
        e51Var.c = new egi((byte) 18);
        this.c = e51Var;
        this.b = f93Var;
    }

    public v37(Set set) {
        this.a = (byte) 27;
        evh.q(!set.isEmpty());
        evh.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", ky3.e.containsAll(set));
        this.c = pv5.q(set);
        this.b = new wu5(4);
    }

    public v37(List list) {
        this.a = (byte) 27;
        int i = pv5.c;
        this.c = new sua(-2);
        wu5 wu5Var = new wu5(4);
        wu5Var.d(list);
        this.b = wu5Var;
    }

    public v37(Handler handler, q50 q50Var) {
        this.a = (byte) 6;
        if (q50Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = q50Var;
    }

    public v37(byte b, boolean z) {
        this.a = b;
    }

    public v37(w14 w14Var) {
        this.a = (byte) 28;
        this.c = w14Var;
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
