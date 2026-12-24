package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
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
import android.os.SystemClock;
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
import android.widget.ImageView;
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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class a57 implements oc5, sc5, hl0, vm7, nr2, SuccessContinuation, sh9, q88, jq4 {
    public static shd e;
    public final byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public a57(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        q47 q47Var;
        int i;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (!TextUtils.isEmpty(str)) {
            if (componentName == null) {
                int i2 = y77.b;
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                intent.setPackage(context.getPackageName());
                List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                if (queryBroadcastReceivers.size() == 1) {
                    ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                    componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                } else if (queryBroadcastReceivers.size() > 1) {
                    rtd.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = componentName2;
                if (componentName == null) {
                    rtd.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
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
                q47Var = new q47(context, str, bundle);
                this.b = q47Var;
            } else if (i3 >= 29) {
                q47Var = new q47(context, str, bundle);
                this.b = q47Var;
            } else if (i3 >= 28) {
                q47Var = new q47(context, str, bundle);
                this.b = q47Var;
            } else {
                q47Var = new q47(context, str, bundle);
                this.b = q47Var;
            }
            Looper myLooper = Looper.myLooper();
            R(new n47((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
            q47Var.a.setMediaButtonReceiver(pendingIntent);
            this.c = new pr4(context, this);
            return;
        }
        vi6.i("tag must not be null or empty");
        throw null;
    }

    public static void a(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(h93.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    public static Task b(Context context, Intent intent, boolean z) {
        shd shdVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            shdVar = e;
            if (shdVar == null) {
                shdVar = new shd(context);
                e = shdVar;
            }
        }
        if (z) {
            if (yja.E().K(context)) {
                rwd.c(context, shdVar, intent);
            } else {
                shdVar.b(intent);
            }
            return Tasks.forResult(-1);
        }
        return shdVar.b(intent).continueWith(new tc((byte) 1), new xu3((byte) 21));
    }

    public static boolean h(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a57.h(int, int, java.lang.CharSequence):boolean");
    }

    public static zm2 o(zm2 zm2Var, List list) {
        zm2Var.getClass();
        Map map = zm2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new zm2(hashMap);
    }

    @Override
    public final int A() {
        return bm.M(18.0f);
    }

    @Override
    public final boolean B(float f2) {
        ls0 ls0Var = (ls0) this.c;
        fs0 fs0Var = ls0Var.c;
        lra lraVar = ls0Var.G;
        if (ls0Var.a != null && ls0Var.getParent() != null && lraVar.n.getCurrentView() == ls0Var && !lraVar.I.o1 && !ls0Var.y && ls0Var.n.b() > 0 && !fs0Var.getFastScroll().n && f2 >= fs0Var.getPaddingTop() - bm.M(2.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void C() {
        gr2 gr2Var = (gr2) this.c;
        gr2Var.r1.d.g3.O(true);
        gr2Var.q1.d.g3.O(true);
    }

    public final n04 D(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        cq6 cq6Var = (cq6) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            vj2 vj2Var = (vj2) cq6Var.b;
            if (!(inputConnection instanceof n04)) {
                inputConnection = new n04((EditText) vj2Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (n04) inputConnection2;
    }

    @Override
    public final cf6 F(x07 x07Var) {
        Uri uri;
        byte[] bArr;
        b57 b57Var = (b57) this.c;
        if (b57Var != null && (((uri = (Uri) b57Var.c) != null && uri.equals(x07Var.n)) || ((bArr = (byte[]) b57Var.b) != null && Arrays.equals(bArr, x07Var.k)))) {
            cf6 cf6Var = (cf6) ((b57) this.c).d;
            cf6Var.getClass();
            return cf6Var;
        }
        cf6 F = ((hl0) this.b).F(x07Var);
        if (F == null) {
            return null;
        }
        this.c = new b57(x07Var, F);
        return F;
    }

    public final void H(zm2 zm2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!o(zm2Var, list).equals(o((zm2) this.c, list))) {
                    throw null;
                }
            } else {
                xhc.e();
                return;
            }
        }
        this.c = zm2Var;
    }

    @Override
    public final void I() {
        ls0 ls0Var = (ls0) this.c;
        ls0Var.b();
        ls0Var.c.invalidate();
    }

    @Override
    public final void J() {
        ((ls0) this.c).c.P0(true);
    }

    public final void K(long j, byte[] bArr) {
        File file;
        char c;
        long j2;
        int i = xw7.t2;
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
        pz6 pz6Var = null;
        if (q40Var.G == 5 && n40Var != null) {
            file = n40Var.b;
        } else {
            file = null;
        }
        gv6 gv6Var = (gv6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = gv6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.K1;
            zf4.e("AudioRecorderV2 failed", illegalStateException);
            xw7.f(mediaController.g1).k(xw7.o2, Integer.valueOf(mediaController.f1));
            mediaController.t(false);
            return;
        }
        MediaController mediaController2 = gv6Var.a;
        mediaController2.h1 = file;
        mediaController2.i1 = j;
        mediaController2.E0(file, j, bArr);
        pz6 pz6Var2 = mediaController2.C1;
        mediaController2.C1 = null;
        xw7.f(mediaController2.g1).k(xw7.q2, new Object[0]);
        int i2 = mediaController2.g1;
        if (pz6Var2 != null) {
            xw7.f(i2).k(i, Integer.valueOf(mediaController2.f1), mediaController2.e1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(pz6Var2.d), Float.valueOf(pz6Var2.e));
        } else {
            uz6 e0 = uz6.e0(i2);
            long j3 = mediaController2.j1;
            long j4 = mediaController2.k1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.A1;
            if (mediaController2.e1 == null) {
                c = 2;
                j2 = j3;
            } else {
                pz6Var = new pz6();
                pz6Var.a = absolutePath;
                c = 2;
                j2 = j3;
                pz6Var.b = mediaController2.i1;
                pz6Var.c = z;
                pz6Var.d = 0.0f;
                pz6Var.e = 1.0f;
            }
            e0.F1(j2, j4, pz6Var);
            xw7 f2 = xw7.f(mediaController2.g1);
            Integer valueOf = Integer.valueOf(mediaController2.f1);
            TLRPC.TL_document tL_document = mediaController2.e1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (pz6Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
        }
    }

    public final void L(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        lv5 q = lv5.q(hashSet);
        hashSet.clear();
        jv5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            jd3 jd3Var = (jd3) listIterator.next();
            jd3Var.getClass();
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            jd3Var.l(i, exc);
        }
    }

    public final Task M(Intent intent) {
        boolean z;
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z2 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        tc tcVar = (tc) this.c;
        if (naf.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        } else {
            z = false;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z2 = true;
        }
        if (z && !z2) {
            return b(context, intent, z2);
        }
        return Tasks.call(tcVar, new y93(context, intent, (byte) 3)).continueWithTask(tcVar, new vh(context, intent, z2, (byte) 7));
    }

    public final void N(jd3 jd3Var) {
        ((HashSet) this.b).add(jd3Var);
        if (((jd3) this.c) != null) {
            return;
        }
        this.c = jd3Var;
        y84 f2 = jd3Var.b.f();
        jd3Var.z = f2;
        hd3 hd3Var = jd3Var.s;
        String str = spc.a;
        f2.getClass();
        hd3Var.getClass();
        hd3Var.obtainMessage(1, new id3(qh6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), f2)).sendToTarget();
    }

    @Override
    public final cf6 O(byte[] bArr) {
        byte[] bArr2;
        b57 b57Var = (b57) this.c;
        if (b57Var != null && (bArr2 = (byte[]) b57Var.b) != null && Arrays.equals(bArr2, bArr)) {
            cf6 cf6Var = (cf6) ((b57) this.c).d;
            cf6Var.getClass();
            return cf6Var;
        }
        cf6 O = ((hl0) this.b).O(bArr);
        this.c = new b57(bArr, O);
        return O;
    }

    @Override
    public final int P(Object obj) {
        lhb lhbVar;
        gs0 gs0Var = ((ls0) this.c).n;
        int indexOf = gs0Var.d.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if ((obj instanceof fc7) && (lhbVar = gs0Var.e) != null) {
            fc7 fc7Var = (fc7) obj;
            ArrayList arrayList = lhbVar.i;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                fc7 fc7Var2 = (fc7) arrayList.get(i);
                if (fc7Var2 == fc7Var || fc7Var2.i1() == fc7Var.i1()) {
                    return gs0Var.d.size() + i;
                }
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void Q(rc5 rc5Var) {
        int[] iArr;
        q22 q22Var = (q22) this.b;
        ls0 ls0Var = (ls0) this.c;
        int b = ls0Var.n.b();
        fs0 fs0Var = ls0Var.c;
        int paddingBottom = fs0Var.getPaddingBottom();
        rc5Var.j = false;
        rc5Var.k = false;
        rc5Var.l = b;
        rc5Var.m = 0;
        rc5Var.n = paddingBottom;
        int width = fs0Var.getWidth();
        for (int i : (int[]) rc5Var.c.clone()) {
            q22Var.b(width, bm.M(2.0f), i, bm.M(2.0f));
            int i2 = q22Var.c;
            int i3 = q22Var.b;
            int i4 = q22Var.d;
            int i5 = q22Var.a;
            rc5Var.p(i, i2, (int) (i2 * 1.25f), i3, i4, xr1.l(i5, 1, i3, i2 * i5), 0);
        }
    }

    public final void R(n47 n47Var, Handler handler) {
        q47 q47Var = (q47) this.b;
        synchronized (q47Var.d) {
            q47Var.l = n47Var;
            q47Var.a.setCallback((m47) n47Var.e, handler);
            n47Var.d0(q47Var, handler);
        }
    }

    public final void S(boolean z) {
        b24 b24Var = (b24) ((vj2) ((cq6) this.c).b).c;
        if (b24Var.c != z) {
            if (b24Var.b != null) {
                i04 a = i04.a();
                a24 a24Var = b24Var.b;
                a.getClass();
                xaf.a(a24Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(a24Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            b24Var.c = z;
            if (z) {
                b24.a(b24Var.a, i04.a().b());
            }
        }
    }

    @Override
    public final float T() {
        return ((ls0) this.c).c.getPaddingTop();
    }

    public final void U(z07 z07Var) {
        q47 q47Var = (q47) this.b;
        q47Var.i = z07Var;
        MediaSession mediaSession = q47Var.a;
        Bundle bundle = z07Var.a;
        MediaMetadata mediaMetadata = z07Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) z07.c.get(str);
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
                rtd.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            z07Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    @Override
    public final int V() {
        return ((ls0) this.c).d.J;
    }

    @Override
    public final void W(int i, boolean z) {
        ls0 ls0Var = (ls0) this.c;
        fs0 fs0Var = ls0Var.c;
        if (z) {
            lra lraVar = ls0Var.G;
            ls0Var.b = i;
            lraVar.E = i;
            hqa.G(i);
        }
        fs0Var.J1();
        bm.Z3(fs0Var);
        ls0Var.b();
        fs0Var.invalidate();
    }

    public final void X(fq8 fq8Var) {
        RemoteCallbackList remoteCallbackList;
        q47 q47Var = (q47) this.b;
        q47Var.g = fq8Var;
        synchronized (q47Var.d) {
            int beginBroadcast = q47Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = q47Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((gr5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(fq8Var);
                } catch (RemoteException | SecurityException e2) {
                    rtd.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = q47Var.a;
        PlaybackState playbackState = fq8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(fq8Var.a, fq8Var.b, fq8Var.d, fq8Var.n);
            builder.setBufferedPosition(fq8Var.c);
            builder.setActions(fq8Var.e);
            builder.setErrorMessage(fq8Var.h);
            for (eq8 eq8Var : fq8Var.r) {
                eq8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(eq8Var.a, eq8Var.b, eq8Var.c);
                builder2.setExtras(eq8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(fq8Var.s);
            builder.setExtras(fq8Var.w);
            playbackState = builder.build();
            fq8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void Y(jz8 jz8Var) {
        this.b = jz8Var;
        if (jz8Var.a() != null) {
            jz8Var.a().getClass();
            String str = jz8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    public final void Z(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((y47) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    rtd.d("MediaSessionCompat", j47.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        q47 q47Var = (q47) this.b;
        MediaSession mediaSession = q47Var.a;
        q47Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            y47 y47Var = (y47) obj2;
            MediaSession.QueueItem queueItem = y47Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(y47Var.a.a(), y47Var.b);
                y47Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void a0(ArrayList arrayList) {
        s08 s08Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((r08) arrayList.get(i)).a == 1) {
                try {
                    s08Var = new s08((r08) arrayList.get(i));
                } catch (q08 unused) {
                    s08Var = null;
                }
                this.c = s08Var;
            }
        }
    }

    public final void b0() {
        BasePendingResult[] basePendingResultArr;
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((s65) basePendingResult.c.get()) == null || !basePendingResult.m) {
                    basePendingResult.c();
                }
                f2 = basePendingResult.f();
            }
            if (f2) {
                set.remove(basePendingResult);
            }
        }
    }

    public final nj0 c() {
        if (((jz8) this.b) != null) {
            return new nj0(this);
        }
        hed.e("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override
    public final void close() {
        ((gr2) this.c).j1.E(0);
    }

    @Override
    public final int d(View view) {
        if ((view instanceof nua) && (view.getLayoutParams() instanceof oi9)) {
            ((ls0) this.c).c.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final java.lang.Object e(defpackage.kq4 r7, defpackage.nz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a57.e(kq4, nz2):java.lang.Object");
    }

    @Override
    public final boolean mo14f(float f2, float f3, int i, View view) {
        switch (this.a) {
            case 22:
                om3 om3Var = (om3) this.c;
                if (view instanceof ii3) {
                    ii3 ii3Var = (ii3) view;
                    if (ii3Var.n2) {
                        om3Var.j5(ii3Var.getDialogId(), view);
                        return true;
                    }
                }
                bm3 bm3Var = om3Var.A0;
                if (bm3Var != null && bm3Var.getVisibility() == 0 && om3Var.A0.n) {
                    return false;
                }
                return om3Var.E4(view, i, f2, ((nm3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                vx3 vx3Var = (vx3) this.c;
                if (vx3Var.getParentActivity() != null && (view instanceof xj5)) {
                    ((ImageView) view.getTag(2131296587)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vx3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{wi6.M0(2131751554, null)}, new qx3(this, i, (byte) 0));
                        vx3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void g() {
        switch (this.a) {
            case 22:
                Point point = bm.q;
                if (point.x > point.y) {
                    ((om3) this.c).finishPreviewFragment();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean i() {
        return !((ls0) this.c).G.I.a;
    }

    @Override
    public final int j() {
        return 0;
    }

    public final boolean k(int i) {
        return ((go4) this.b).a.get(i);
    }

    @Override
    public final void m(float f2) {
        switch (this.a) {
            case 22:
                Point point = bm.q;
                if (point.x > point.y) {
                    ((om3) this.c).movePreviewFragment(f2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final Object n(int i) {
        gs0 gs0Var = ((ls0) this.c).n;
        if (i >= 0) {
            if (i < gs0Var.d.size()) {
                return gs0Var.d.get(i);
            }
            int size = i - gs0Var.d.size();
            lhb lhbVar = gs0Var.e;
            if (lhbVar != null && size < lhbVar.i.size()) {
                return gs0Var.e.i.get(size);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void p(boolean z) {
        s91 s91Var = ((q91) this.c).b;
        s91Var.y.finishFragment();
        v91 v91Var = s91Var.y;
        ((zv1) this.b).j6(v91Var.Q, v91Var.R + 86400, z);
    }

    public final int r(int i, int i2, CharSequence charSequence) {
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
        int i10 = ((int[][]) this.b)[vu8.F(i)][i2];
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
            if (h(iArr[i12], i2, charSequence)) {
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
                        vi6.i("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
                    i7 += r(iArr[i12], i11, charSequence);
                }
                if (i7 < i13) {
                    i13 = i7;
                    i14 = i8;
                }
                if (i == iArr[(i12 + 1) % 2]) {
                    if (!z2) {
                        i9 = r(i, i11, charSequence) + 2;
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
        if (h(3, i2, charSequence)) {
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
                i3 += r(3, i17, charSequence);
            }
            if (i3 < i13) {
                i13 = i3;
                i14 = i4;
            }
        }
        if (i13 != Integer.MAX_VALUE) {
            ((int[][]) this.b)[vu8.F(i)][i2] = i13;
            ((int[][]) this.c)[vu8.F(i)][i2] = i14;
            return i13;
        }
        nm4.d(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        return 0;
    }

    @Override
    public final void r0(Canvas canvas, View view, long j) {
        ((ls0) this.c).c.drawChild(canvas, view, j);
    }

    @Override
    public final Object s(Uri uri, ba3 ba3Var) {
        dk4 dk4Var = (dk4) ((q88) this.b).s(uri, ba3Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (dk4) dk4Var.a(list);
        }
        return dk4Var;
    }

    public final void t() {
        c62 c62Var = (c62) this.c;
        if (c62Var.V0 == this.b) {
            c62Var.V0 = null;
            c62Var.U0 = false;
        }
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        l13 l13Var = (l13) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            eh4 eh4Var = l13Var.g;
            for (File file : eh4.e(((File) eh4Var.c).listFiles(l13.r))) {
                file.delete();
            }
            eh4 eh4Var2 = l13Var.m.b.b;
            u23.b(eh4.e(((File) eh4Var2.e).listFiles()));
            u23.b(eh4.e(((File) eh4Var2.f).listFiles()));
            u23.b(eh4.e(((File) eh4Var2.h).listFiles()));
            l13Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        f93 f93Var = l13Var.b;
        if (booleanValue) {
            f93Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((w23) l13Var.e.b, new cq6(this, (byte) 19));
        }
        cub.b("An invalid data collection token was used.");
        return null;
    }

    @Override
    public final void u(long j) {
        ((e) this.b).presentFragment(zv1.fa(j));
        ((gr2) this.c).dismiss();
    }

    @Override
    public final void w() {
        ((ls0) this.c).c.J1();
    }

    public final KeyListener x(KeyListener keyListener) {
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

    @Override
    public final void y(float f2, float f3, int i, int i2) {
        ls0 ls0Var = (ls0) this.c;
        mmc mmcVar = ls0Var.d;
        mmcVar.x1(i);
        fs0 fs0Var = ls0Var.c;
        ls0Var.d(fs0Var.getWidth());
        fs0Var.e0();
        if (i2 >= 0) {
            f2 = f3;
        } else {
            i2 = 0;
        }
        mmcVar.g1(i2, Math.round(f2) - fs0Var.getPaddingTop());
    }

    public final void z(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, wc9.i, i, 0);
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

    private final void E() {
    }

    @Override
    public final void v() {
    }

    private final void G(float f2) {
    }

    public a57(byte b, boolean z) {
        this.a = b;
    }

    public a57(Object obj, byte b) {
        this.a = b;
        this.c = obj;
    }

    public a57(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public a57(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public a57(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = ByteBuffer.allocateDirect(500);
                return;
            case 19:
                this.b = new HashSet();
                return;
            case 25:
                this.b = new HashMap();
                this.c = zm2.b;
                return;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new old(this);
                return;
        }
    }

    public a57(hl0 hl0Var) {
        this.a = (byte) 10;
        this.b = hl0Var;
    }

    public a57(EditText editText) {
        this.a = (byte) 4;
        this.b = editText;
        this.c = new cq6(editText);
    }

    public a57(Context context) {
        this.a = (byte) 1;
        this.b = context;
        this.c = new tc((byte) 1);
    }

    public a57(v93 v93Var) {
        this.a = (byte) 18;
        t41 t41Var = new t41((byte) 0);
        t41Var.c = new gxf((byte) 17);
        this.c = t41Var;
        this.b = v93Var;
    }

    public a57(go4 go4Var, SparseArray sparseArray) {
        this.a = (byte) 3;
        this.b = go4Var;
        SparseBooleanArray sparseBooleanArray = go4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = go4Var.a(i);
            ok okVar = (ok) sparseArray.get(a);
            okVar.getClass();
            sparseArray2.append(a, okVar);
        }
        this.c = sparseArray2;
    }

    public a57(byte b, Object obj, boolean z) {
        this.a = b;
        this.b = obj;
        this.c = null;
    }

    public a57(vx3 vx3Var) {
        this.a = (byte) 23;
        this.c = vx3Var;
        this.b = new Rect();
    }

    public a57(ls0 ls0Var) {
        this.a = (byte) 9;
        this.c = ls0Var;
        this.b = new q22();
    }

    @Override
    public final void l(Canvas canvas, float f2, float f3, float f4, float f5, boolean z) {
    }
}
