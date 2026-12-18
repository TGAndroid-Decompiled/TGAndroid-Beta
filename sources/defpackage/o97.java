package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public class o97 implements yg5, ch5, tl0, jr7, us2, SuccessContinuation, e85, p91, jz3, nd8 {
    public static tod d;
    public Object a;
    public Object b;
    public static final Object c = new Object();
    public static final Status e = new Status(8, "The connection to Google Play services was lost", null, null);

    public o97(byte b) {
        switch (b) {
            case 6:
                this.a = ByteBuffer.allocateDirect(500);
                return;
            case 12:
                return;
            case 21:
                this.a = EGL14.EGL_NO_CONTEXT;
                this.b = new ArrayList();
                return;
            case 24:
                int i = g06.c;
                this.b = new e4b(-2);
                this.a = new nz5(4);
                return;
            case 26:
                this.a = new HashMap();
                this.b = eo2.b;
                return;
            default:
                this.a = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.b = new rsd(this);
                return;
        }
    }

    public static eo2 B(eo2 eo2Var, List list) {
        eo2Var.getClass();
        Map map = eo2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new eo2(hashMap);
    }

    public static void a(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(sa3.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    public static Task d(Context context, Intent intent, boolean z) {
        tod todVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (c) {
            todVar = d;
            if (todVar == null) {
                todVar = new tod(context);
                d = todVar;
            }
        }
        if (z) {
            if (zpa.B().I(context)) {
                s3e.c(context, todVar, intent);
            } else {
                todVar.b(intent);
            }
            return Tasks.forResult(-1);
        }
        return todVar.b(intent).continueWith(new tc((byte) 1), new au3((byte) 26));
    }

    public static boolean p(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o97.p(int, int, java.lang.CharSequence):boolean");
    }

    @Override
    public final void A(EGLDisplay eGLDisplay) {
        ArrayList arrayList = (ArrayList) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            c0e.k((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        c0e.c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        c0e.c("Error terminating display");
    }

    public final int C(int i, int i2, CharSequence charSequence) {
        boolean z;
        int i3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        int i9;
        String str;
        int i10 = ((int[][]) this.a)[wz8.F(i)][i2];
        if (i10 > 0) {
            return i10;
        }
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
            if (p(iArr[i12], i2, charSequence)) {
                int i16 = iArr[i12];
                if (i != i16) {
                    z2 = z;
                    if (i16 != i15) {
                        if (i16 != 2) {
                            if (i16 != 3) {
                                i6 = 4;
                                if (i16 == 4) {
                                    str = "NONE";
                                } else {
                                    throw null;
                                }
                            } else {
                                i6 = 4;
                                str = "C";
                            }
                        } else {
                            i6 = 4;
                            str = "B";
                        }
                    } else {
                        i6 = 4;
                        str = "A";
                    }
                    if (str.equals("A")) {
                        i8 = 1;
                    } else if (str.equals("B")) {
                        i8 = 2;
                    } else if (str.equals("C")) {
                        i8 = 3;
                    } else if (str.equals("SHIFT")) {
                        i8 = i6;
                    } else if (str.equals("NONE")) {
                        i8 = 5;
                    } else {
                        nn6.k("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i8 = 0;
                    }
                    i7 = 2;
                } else {
                    z2 = z;
                    i6 = 4;
                    i7 = 1;
                    i8 = 5;
                }
                if (!z2) {
                    i7 += C(iArr[i12], i11, charSequence);
                }
                if (i7 < i13) {
                    i13 = i7;
                    i14 = i8;
                }
                if (i == iArr[(i12 + 1) % 2]) {
                    if (!z2) {
                        i9 = C(i, i11, charSequence) + 2;
                    } else {
                        i9 = 2;
                    }
                    if (i9 < i13) {
                        i13 = i9;
                        i14 = i6;
                    }
                }
            } else {
                z2 = z;
            }
            i12++;
            z = z2;
        }
        if (p(3, i2, charSequence)) {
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
                i3 += C(3, i17, charSequence);
            }
            if (i3 < i13) {
                i13 = i3;
                i14 = i4;
            }
        }
        if (i13 != Integer.MAX_VALUE) {
            ((int[][]) this.a)[wz8.F(i)][i2] = i13;
            ((int[][]) this.b)[wz8.F(i)][i2] = i14;
            return i13;
        }
        tr7.h(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        return 0;
    }

    public final void D() {
        k72 k72Var = (k72) this.b;
        if (k72Var.Y0 == this.a) {
            k72Var.Y0 = null;
            k72Var.X0 = false;
        }
    }

    @Override
    public final void E() {
        dt0 dt0Var = (dt0) this.b;
        dt0Var.b();
        dt0Var.c.invalidate();
    }

    @Override
    public final void F() {
        ((dt0) this.b).c.O0(true);
    }

    public final KeyListener G(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            if (keyListener instanceof k34) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new k34(keyListener);
        }
        return keyListener;
    }

    public final void H(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.a).getContext().obtainStyledAttributes(attributeSet, wh9.i, i, 0);
        try {
            boolean z = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            T(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final h34 I(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        uu6 uu6Var = (uu6) this.b;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            yk2 yk2Var = (yk2) uu6Var.a;
            if (!(inputConnection instanceof h34)) {
                inputConnection = new h34((EditText) yk2Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (h34) inputConnection2;
    }

    public final void J(eo2 eo2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.a).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!B(eo2Var, list).equals(B((eo2) this.b, list))) {
                    throw null;
                }
            } else {
                nhc.g();
                return;
            }
        }
        this.b = eo2Var;
    }

    @Override
    public final int K(Object obj) {
        inb inbVar;
        ys0 ys0Var = ((dt0) this.b).n;
        int indexOf = ys0Var.d.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if ((obj instanceof ug7) && (inbVar = ys0Var.e) != null) {
            ug7 ug7Var = (ug7) obj;
            ArrayList arrayList = inbVar.i;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ug7 ug7Var2 = (ug7) arrayList.get(i);
                if (ug7Var2 == ug7Var || ug7Var2.f1() == ug7Var.f1()) {
                    return ys0Var.d.size() + i;
                }
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final uj6 L(o57 o57Var) {
        Uri uri;
        byte[] bArr;
        p97 p97Var = (p97) this.b;
        if (p97Var != null && (((uri = (Uri) p97Var.c) != null && uri.equals(o57Var.n)) || ((bArr = (byte[]) p97Var.b) != null && Arrays.equals(bArr, o57Var.k)))) {
            uj6 uj6Var = (uj6) ((p97) this.b).d;
            uj6Var.getClass();
            return uj6Var;
        }
        uj6 L = ((tl0) this.a).L(o57Var);
        if (L == null) {
            return null;
        }
        this.b = new p97(o57Var, L);
        return L;
    }

    @Override
    public final void M(bh5 bh5Var) {
        int[] iArr;
        z32 z32Var = (z32) this.a;
        dt0 dt0Var = (dt0) this.b;
        int b = dt0Var.n.b();
        xs0 xs0Var = dt0Var.c;
        int paddingBottom = xs0Var.getPaddingBottom();
        bh5Var.j = false;
        bh5Var.k = false;
        bh5Var.l = b;
        bh5Var.m = 0;
        bh5Var.n = paddingBottom;
        int width = xs0Var.getWidth();
        for (int i : (int[]) bh5Var.c.clone()) {
            z32Var.b(width, cm.M(2.0f), i, cm.M(2.0f));
            int i2 = z32Var.c;
            int i3 = z32Var.b;
            int i4 = z32Var.d;
            int i5 = z32Var.a;
            bh5Var.p(i, i2, (int) (i2 * 1.25f), i3, i4, fr1.i(i5, 1, i3, i2 * i5), 0);
        }
    }

    @Override
    public final float N() {
        return ((dt0) this.b).c.getPaddingTop();
    }

    public final void O(long j, byte[] bArr) {
        File file;
        char c2;
        long j2;
        int i = v18.t2;
        l40 l40Var = (l40) this.b;
        if (l40Var.h) {
            l40Var.h = false;
            l40Var.b.i();
            return;
        }
        a50 a50Var = l40Var.b;
        a50Var.getClass();
        a50.s();
        x40 x40Var = a50Var.z;
        g47 g47Var = null;
        if (a50Var.G == 5 && x40Var != null) {
            file = x40Var.b;
        } else {
            file = null;
        }
        a07 a07Var = (a07) this.a;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = a07Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            pj4.e("AudioRecorderV2 failed", illegalStateException);
            v18.f(mediaController.j1).k(v18.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            return;
        }
        MediaController mediaController2 = a07Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.E0(file, j, bArr);
        g47 g47Var2 = mediaController2.F1;
        mediaController2.F1 = null;
        v18.f(mediaController2.j1).k(v18.q2, new Object[0]);
        int i2 = mediaController2.j1;
        if (g47Var2 != null) {
            v18.f(i2).k(i, Integer.valueOf(mediaController2.i1), mediaController2.h1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(g47Var2.d), Float.valueOf(g47Var2.e));
        } else {
            l47 d0 = l47.d0(i2);
            long j3 = mediaController2.m1;
            long j4 = mediaController2.n1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.D1;
            if (mediaController2.h1 == null) {
                c2 = 2;
                j2 = j3;
            } else {
                g47Var = new g47();
                g47Var.a = absolutePath;
                c2 = 2;
                j2 = j3;
                g47Var.b = mediaController2.l1;
                g47Var.c = z;
                g47Var.d = 0.0f;
                g47Var.e = 1.0f;
            }
            d0.E1(j2, j4, g47Var);
            v18 f = v18.f(mediaController2.j1);
            Integer valueOf = Integer.valueOf(mediaController2.i1);
            TLRPC.TL_document tL_document = mediaController2.h1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c2] = absolutePath2;
            f.k(i, objArr);
        }
        if (g47Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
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
        Context context = (Context) this.a;
        tc tcVar = (tc) this.b;
        if (iif.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        } else {
            z = false;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z2 = true;
        }
        if (z && !z2) {
            return d(context, intent, z2);
        }
        return Tasks.call(tcVar, new jb3(context, intent, (byte) 3)).continueWithTask(tcVar, new wh(context, intent, z2, (byte) 7));
    }

    @Override
    public final int Q() {
        return ((dt0) this.b).d.J;
    }

    @Override
    public final void R(int i, boolean z) {
        dt0 dt0Var = (dt0) this.b;
        xs0 xs0Var = dt0Var.c;
        if (z) {
            lxa lxaVar = dt0Var.J;
            dt0Var.b = i;
            lxaVar.H = i;
            hwa.E(i);
        }
        xs0Var.I1();
        cm.Y3(xs0Var);
        dt0Var.b();
        xs0Var.invalidate();
    }

    public final void S(b97 b97Var, Handler handler) {
        e97 e97Var = (e97) this.a;
        synchronized (e97Var.d) {
            e97Var.l = b97Var;
            e97Var.a.setCallback((a97) b97Var.e, handler);
            b97Var.d0(e97Var, handler);
        }
    }

    public final void T(boolean z) {
        x44 x44Var = (x44) ((yk2) ((uu6) this.b).a).c;
        if (x44Var.c != z) {
            if (x44Var.b != null) {
                c34 a = c34.a();
                w44 w44Var = x44Var.b;
                a.getClass();
                rif.a(w44Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(w44Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            x44Var.c = z;
            if (z) {
                x44.a(x44Var.a, c34.a().b());
            }
        }
    }

    public final void U(p57 p57Var) {
        e97 e97Var = (e97) this.a;
        e97Var.i = p57Var;
        MediaSession mediaSession = e97Var.a;
        Bundle bundle = p57Var.a;
        MediaMetadata mediaMetadata = p57Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) p57.c.get(str);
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
                v0e.h("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            p57Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void V(fv8 fv8Var) {
        RemoteCallbackList remoteCallbackList;
        e97 e97Var = (e97) this.a;
        e97Var.g = fv8Var;
        synchronized (e97Var.d) {
            int beginBroadcast = e97Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = e97Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((nv5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(fv8Var);
                } catch (RemoteException | SecurityException e2) {
                    v0e.e("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = e97Var.a;
        PlaybackState playbackState = fv8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(fv8Var.a, fv8Var.b, fv8Var.d, fv8Var.n);
            builder.setBufferedPosition(fv8Var.c);
            builder.setActions(fv8Var.e);
            builder.setErrorMessage(fv8Var.h);
            for (ev8 ev8Var : fv8Var.r) {
                ev8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(ev8Var.a, ev8Var.b, ev8Var.c);
                builder2.setExtras(ev8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(fv8Var.s);
            builder.setExtras(fv8Var.w);
            playbackState = builder.build();
            fv8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void W(n49 n49Var) {
        this.a = n49Var;
        if (n49Var.a() != null) {
            n49Var.a().getClass();
            String str = n49Var.a().d;
            if (str != null) {
                this.b = str;
            }
        }
    }

    public final void X(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((m97) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    v0e.e("MediaSessionCompat", ny6.l(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        e97 e97Var = (e97) this.a;
        MediaSession mediaSession = e97Var.a;
        e97Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            m97 m97Var = (m97) obj2;
            MediaSession.QueueItem queueItem = m97Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(m97Var.a.a(), m97Var.b);
                m97Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void Y(ArrayList arrayList) {
        p58 p58Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((o58) arrayList.get(i)).a == 1) {
                try {
                    p58Var = new p58((o58) arrayList.get(i));
                } catch (n58 unused) {
                    p58Var = null;
                }
                this.b = p58Var;
            }
        }
    }

    public final void Z() {
        BasePendingResult[] basePendingResultArr;
        boolean f;
        Set set = (Set) this.a;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((ya5) basePendingResult.c.get()) == null || !basePendingResult.m) {
                    basePendingResult.c();
                }
                f = basePendingResult.f();
            }
            if (f) {
                set.remove(basePendingResult);
            }
        }
    }

    @Override
    public final EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext h = c0e.h((EGLContext) this.a, eGLDisplay, i, iArr);
        ((ArrayList) this.b).add(h);
        return h;
    }

    @Override
    public final uj6 b0(byte[] bArr) {
        byte[] bArr2;
        p97 p97Var = (p97) this.b;
        if (p97Var != null && (bArr2 = (byte[]) p97Var.b) != null && Arrays.equals(bArr2, bArr)) {
            uj6 uj6Var = (uj6) ((p97) this.b).d;
            uj6Var.getClass();
            return uj6Var;
        }
        uj6 b0 = ((tl0) this.a).b0(bArr);
        this.b = new p97(bArr, b0);
        return b0;
    }

    @Override
    public final Object b1(Uri uri, mb3 mb3Var) {
        xn4 xn4Var = (xn4) ((nd8) this.a).b1(uri, mb3Var);
        List list = (List) this.b;
        if (list != null && !list.isEmpty()) {
            return (xn4) xn4Var.a(list);
        }
        return xn4Var;
    }

    @Override
    public final int c(View view) {
        if ((view instanceof p0b) && (view.getLayoutParams() instanceof on9)) {
            ((dt0) this.b).c.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void close() {
        ((ns2) this.b).m1.E(0);
    }

    @Override
    public final void dismiss() {
        ((nk3) this.b).dismiss();
    }

    @Override
    public final void e(w81 w81Var, f91 f91Var, boolean z) {
        nk3 nk3Var = (nk3) this.b;
        mk3 mk3Var = nk3Var.R1;
        if (f91Var != null) {
            ((g91) this.a).i(f91Var);
            nk3Var.Y1.e();
            g91 g91Var = nk3Var.a2;
            fe5[] fe5VarArr = nk3Var.V1;
            gk2[] gk2VarArr = nk3Var.W1;
            gk2 gk2Var = gk2VarArr[0];
            if (gk2Var != null) {
                fe5 fe5Var = fe5VarArr[0];
                boolean z2 = g91Var.m;
                fe5Var.b = z2;
                gk2Var.c(z2, true);
            }
            gk2 gk2Var2 = gk2VarArr[1];
            if (gk2Var2 != null) {
                fe5 fe5Var2 = fe5VarArr[1];
                boolean z3 = g91Var.n;
                fe5Var2.b = z3;
                gk2Var2.c(z3, true);
            }
            gk2 gk2Var3 = gk2VarArr[2];
            if (gk2Var3 != null) {
                fe5 fe5Var3 = fe5VarArr[2];
                boolean z4 = g91Var.o;
                fe5Var3.b = z4;
                gk2Var3.c(z4, true);
            }
            gk2 gk2Var4 = gk2VarArr[3];
            if (gk2Var4 != null) {
                fe5 fe5Var4 = fe5VarArr[3];
                boolean z5 = g91Var.p;
                fe5Var4.b = z5;
                gk2Var4.c(z5, true);
            }
            gk2 gk2Var5 = gk2VarArr[4];
            if (gk2Var5 != null) {
                fe5 fe5Var5 = fe5VarArr[4];
                boolean z6 = g91Var.q;
                fe5Var5.b = z6;
                gk2Var5.c(z6, true);
            }
            nk3Var.U1.a(mk3Var.d(), true);
            mk3Var.c(true);
        }
    }

    @Override
    public final boolean g() {
        return !((dt0) this.b).J.L.a;
    }

    @Override
    public final EGLSurface h(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        int[] iArr;
        int[] iArr2 = c0e.e;
        if (i != 3 && i != 10) {
            if (i != 7 && i != 6) {
                nn6.k(le9.l(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = c0e.b;
            if (!z) {
                if (i == 6) {
                    if (c0e.s()) {
                        iArr2 = c0e.c;
                    } else {
                        throw new n85("BT.2020 PQ OpenGL output isn't supported.");
                    }
                } else if (c0e.t("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                    iArr2 = c0e.d;
                } else {
                    throw new n85("BT.2020 HLG OpenGL output isn't supported.");
                }
            }
        } else {
            iArr = c0e.a;
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, c0e.q(eGLDisplay, iArr), obj, iArr2, 0);
        c0e.c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    @Override
    public final void i() {
        ((cz3) this.b).b(((lz3) this.a).getText());
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final Object k(int i) {
        ys0 ys0Var = ((dt0) this.b).n;
        if (i >= 0) {
            if (i < ys0Var.d.size()) {
                return ys0Var.d.get(i);
            }
            int size = i - ys0Var.d.size();
            inb inbVar = ys0Var.e;
            if (inbVar != null && size < inbVar.i.size()) {
                return ys0Var.e.i.get(size);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void m(boolean z) {
        ma1 ma1Var = ((ka1) this.b).b;
        ma1Var.y.finishFragment();
        pa1 pa1Var = ma1Var.y;
        ((zw1) this.a).q6(pa1Var.T, pa1Var.U + 86400, z);
    }

    @Override
    public final int n() {
        return cm.M(18.0f);
    }

    public final zj0 o() {
        if (((n49) this.a) != null) {
            return new zj0(this);
        }
        ild.c("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override
    public final void q(Canvas canvas, View view, long j) {
        ((dt0) this.b).c.drawChild(canvas, view, j);
    }

    @Override
    public final void r(long j) {
        ((e) this.a).presentFragment(zw1.ka(j));
        ((ns2) this.b).dismiss();
    }

    @Override
    public final void t() {
        ((dt0) this.b).c.I1();
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        t23 t23Var = (t23) this.b;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            wk4 wk4Var = t23Var.g;
            for (File file : wk4.g(((File) wk4Var.c).listFiles(t23.r))) {
                file.delete();
            }
            wk4 wk4Var2 = t23Var.m.b.b;
            b43.b(wk4.g(((File) wk4Var2.e).listFiles()));
            b43.b(wk4.g(((File) wk4Var2.f).listFiles()));
            b43.b(wk4.g(((File) wk4Var2.h).listFiles()));
            t23Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        qa3 qa3Var = t23Var.b;
        if (booleanValue) {
            qa3Var.h.trySetResult(null);
            return ((Task) this.a).onSuccessTask((d43) t23Var.e.b, new uu6(this));
        }
        wzb.b("An invalid data collection token was used.");
        return null;
    }

    public final boolean u(int i) {
        return ((bs4) this.a).a.get(i);
    }

    @Override
    public final void v(float f, float f2, int i, int i2) {
        dt0 dt0Var = (dt0) this.b;
        nsc nscVar = dt0Var.d;
        nscVar.x1(i);
        xs0 xs0Var = dt0Var.c;
        dt0Var.d(xs0Var.getWidth());
        xs0Var.e0();
        if (i2 >= 0) {
            f = f2;
        } else {
            i2 = 0;
        }
        nscVar.g1(i2, Math.round(f) - xs0Var.getPaddingTop());
    }

    @Override
    public final l85 w(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        c0e.d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        c0e.d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        c0e.d();
        return new l85(i, iArr[0], i2, i3);
    }

    @Override
    public final boolean x(float f) {
        dt0 dt0Var = (dt0) this.b;
        xs0 xs0Var = dt0Var.c;
        lxa lxaVar = dt0Var.J;
        if (dt0Var.a != null && dt0Var.getParent() != null && lxaVar.n.getCurrentView() == dt0Var && !lxaVar.L.p1 && !dt0Var.y && dt0Var.n.b() > 0 && !xs0Var.getFastScroll().n && f >= xs0Var.getPaddingTop() - cm.M(2.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void y() {
        ns2 ns2Var = (ns2) this.b;
        ns2Var.u1.d.k3.O(true);
        ns2Var.t1.d.k3.O(true);
    }

    @Override
    public final EGLSurface z(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return c0e.i(eGLContext, eGLDisplay);
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void s() {
    }

    public o97(Object obj, Object obj2, boolean z) {
        this.a = obj;
        this.b = obj2;
    }

    public o97(Object obj, Object obj2) {
        this.b = obj;
        this.a = obj2;
    }

    public o97(EditText editText) {
        this.a = editText;
        this.b = new uu6(editText);
    }

    public o97(Context context, byte b) {
        switch (b) {
            case 19:
                this.a = context.getApplicationContext();
                this.b = new ie3((byte) 16);
                return;
            default:
                this.a = context;
                this.b = new tc((byte) 1);
                return;
        }
    }

    @Override
    public final void f(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
    }
}
