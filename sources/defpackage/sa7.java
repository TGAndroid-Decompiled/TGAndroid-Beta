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
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class sa7 implements og2, sz9, cc3, fo9 {
    public static naf e;
    public final byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public sa7(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        ia7 ia7Var;
        int i;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (!TextUtils.isEmpty(str)) {
            if (componentName == null) {
                int i2 = qd7.b;
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                intent.setPackage(context.getPackageName());
                List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                if (queryBroadcastReceivers.size() == 1) {
                    ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                    componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                } else if (queryBroadcastReceivers.size() > 1) {
                    rmf.g("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = componentName2;
                if (componentName == null) {
                    rmf.f("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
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
                ia7Var = new ia7(context, str, bundle);
                this.b = ia7Var;
            } else if (i3 >= 29) {
                ia7Var = new ia7(context, str, bundle);
                this.b = ia7Var;
            } else if (i3 >= 28) {
                ia7Var = new ia7(context, str, bundle);
                this.b = ia7Var;
            } else {
                ia7Var = new ia7(context, str, bundle);
                this.b = ia7Var;
            }
            Looper myLooper = Looper.myLooper();
            G(new fa7((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
            ia7Var.a.setMediaButtonReceiver(pendingIntent);
            this.c = new zo4(context, this);
            return;
        }
        po6.j("tag must not be null or empty");
        throw null;
    }

    public static defpackage.sa7 a(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa7.a(android.content.Context):sa7");
    }

    public static Task b(Context context, Intent intent, boolean z) {
        naf nafVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            nafVar = e;
            if (nafVar == null) {
                nafVar = new naf(context);
                e = nafVar;
            }
        }
        if (z) {
            if (ira.u().x(context)) {
                qpf.c(context, nafVar, intent);
            } else {
                nafVar.b(intent);
            }
            return Tasks.forResult(-1);
        }
        return nafVar.b(intent).continueWith(new oc((byte) 1), new bv3((byte) 26));
    }

    public static boolean e(Editable editable, KeyEvent keyEvent, boolean z) {
        hce[] hceVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (hceVarArr = (hce[]) editable.getSpans(selectionStart, selectionEnd, hce.class)) != null && hceVarArr.length > 0) {
                for (hce hceVar : hceVarArr) {
                    int spanStart = editable.getSpanStart(hceVar);
                    int spanEnd = editable.getSpanEnd(hceVar);
                    if (z) {
                        if (spanStart == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart && selectionStart < spanEnd) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                    } else {
                        if (spanEnd == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart) {
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean m(defpackage.k44 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa7.m(k44, android.text.Editable, int, int, boolean):boolean");
    }

    public final boolean A(i9 i9Var, hf7 hf7Var) {
        ViewGroup viewGroup = ((ar) this.c).N;
        WeakHashMap weakHashMap = sne.a;
        ine.c(viewGroup);
        t5f t5fVar = (t5f) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) t5fVar.b;
        rzb n = t5fVar.n(i9Var);
        x4b x4bVar = (x4b) t5fVar.e;
        Menu menu = (Menu) x4bVar.get(hf7Var);
        if (menu == null) {
            menu = new fg7((Context) t5fVar.c, hf7Var);
            x4bVar.put(hf7Var, menu);
        }
        return callback.onPrepareActionMode(n, menu);
    }

    @Override
    public final void A0() {
        ib2 ib2Var = (ib2) this.c;
        ib2Var.v0();
        ib2Var.w0();
    }

    public final void B(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        t06 q = t06.q(hashSet);
        hashSet.clear();
        vv4 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            zf3 zf3Var = (zf3) listIterator.next();
            zf3Var.getClass();
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            zf3Var.l(i, exc);
        }
    }

    public final void C(rw4 rw4Var) {
        rl0 rl0Var = (rl0) this.c;
        c89 c89Var = (c89) this.b;
        int i = rw4Var.b;
        if (i == 0) {
            rl0Var.execute(new sxf(c89Var, rw4Var.a, (byte) 3));
        } else {
            rl0Var.execute(new px(c89Var, i));
        }
    }

    public final Task D(Intent intent) {
        boolean z;
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z2 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        oc ocVar = (oc) this.c;
        if (c4h.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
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
        return Tasks.call(ocVar, new fc3(context, intent, (byte) 3)).continueWithTask(ocVar, new vi(context, intent, z2, (byte) 7));
    }

    public final void E(zf3 zf3Var) {
        ((HashSet) this.b).add(zf3Var);
        if (((zf3) this.c) != null) {
            return;
        }
        this.c = zf3Var;
        ad4 c = zf3Var.b.c();
        zf3Var.z = c;
        xf3 xf3Var = zf3Var.s;
        String str = ghe.a;
        c.getClass();
        xf3Var.getClass();
        xf3Var.obtainMessage(1, new yf3(kn6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
    }

    @Override
    public final void E0(rz9 rz9Var, View view) {
        ib2 ib2Var = (ib2) this.c;
        y66 y66Var = new y66(ib2Var, (krd) this.b, view, false, false, true);
        y66Var.h0 = true;
        ib2Var.W = h0a.c(y66Var, ib2Var.d.n1, ib2Var.getContext(), (krd) this.b, rz9Var, true);
    }

    public final void F() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void G(fa7 fa7Var, Handler handler) {
        ia7 ia7Var = (ia7) this.b;
        synchronized (ia7Var.d) {
            ia7Var.l = fa7Var;
            ia7Var.a.setCallback((ea7) fa7Var.e, handler);
            fa7Var.d0(ia7Var, handler);
        }
    }

    public final void H(u67 u67Var) {
        ia7 ia7Var = (ia7) this.b;
        ia7Var.i = u67Var;
        MediaSession mediaSession = ia7Var.a;
        Bundle bundle = u67Var.a;
        MediaMetadata mediaMetadata = u67Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) u67.c.get(str);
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
                rmf.h("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            u67Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void I(nw8 nw8Var) {
        RemoteCallbackList remoteCallbackList;
        ia7 ia7Var = (ia7) this.b;
        ia7Var.g = nw8Var;
        synchronized (ia7Var.d) {
            int beginBroadcast = ia7Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = ia7Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((lw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(nw8Var);
                } catch (RemoteException | SecurityException e2) {
                    rmf.e("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = ia7Var.a;
        PlaybackState playbackState = nw8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(nw8Var.a, nw8Var.b, nw8Var.d, nw8Var.n);
            builder.setBufferedPosition(nw8Var.c);
            builder.setActions(nw8Var.e);
            builder.setErrorMessage(nw8Var.h);
            for (mw8 mw8Var : nw8Var.r) {
                mw8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(mw8Var.a, mw8Var.b, mw8Var.c);
                builder2.setExtras(mw8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(nw8Var.s);
            builder.setExtras(nw8Var.w);
            playbackState = builder.build();
            nw8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void J(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((qa7) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    rmf.e("MediaSessionCompat", qz6.m(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        ia7 ia7Var = (ia7) this.b;
        MediaSession mediaSession = ia7Var.a;
        ia7Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            qa7 qa7Var = (qa7) obj2;
            MediaSession.QueueItem queueItem = qa7Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(qa7Var.a.a(), qa7Var.b);
                qa7Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final z5e K(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((saa[]) this.c)[i2];
                }
                i2++;
            } else {
                rmf.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new fv3();
            }
        }
    }

    @Override
    public final void L(int i) {
        ((ib2) this.c).l0(74, i);
    }

    public final void M() {
        BasePendingResult[] basePendingResultArr;
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((ac5) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
        int i;
        ib2 ib2Var = (ib2) this.c;
        uz9 uz9Var = ib2Var.N;
        zz9 zz9Var = ib2Var.O;
        if (zz9Var != null) {
            iz9 iz9Var = uz9Var.y3;
            if (iz9Var != null && iz9Var.w() && uz9Var.N4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (zz9Var.e0 == 2) {
                zz9Var.f0 = i;
            } else {
                zz9Var.g(i, true);
            }
            if (i != 0) {
                ib2Var.u0();
            }
        }
        ib2Var.x0();
    }

    @Override
    public final void V() {
        zz9 zz9Var = ((ib2) this.c).O;
        if (zz9Var != null) {
            int i = zz9Var.e0;
            if (i == 2) {
                i = 0;
            }
            zz9Var.f0 = i;
            zz9Var.e(false, false);
            zz9Var.g(2, true);
        }
    }

    @Override
    public final void X(ix9 ix9Var, boolean z) {
        ((ib2) this.c).d.A0(ix9Var, z);
    }

    public final void c() {
        String str = (String) this.b;
        try {
            new File((File) ((tl4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override
    public final ec3 createDataSource() {
        return new wf3((Context) this.b, ((mq4) this.c).createDataSource());
    }

    @Override
    public final boolean mo9d(float f2, float f3, int i, View view) {
        switch (this.a) {
            case 25:
                zp3 zp3Var = (zp3) this.c;
                if (view instanceof vl3) {
                    vl3 vl3Var = (vl3) view;
                    if (vl3Var.r2) {
                        zp3Var.q5(vl3Var.getDialogId(), view);
                        return true;
                    }
                }
                np3 np3Var = zp3Var.D0;
                if (np3Var != null && np3Var.getVisibility() == 0 && zp3Var.D0.n) {
                    return false;
                }
                return zp3Var.L4(view, i, f2, ((yp3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                j14 j14Var = (j14) this.c;
                if (j14Var.getParentActivity() != null && (view instanceof dp5)) {
                    ((ImageView) view.getTag(2131296587)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j14Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{qo6.M0(2131751521, null)}, new e14(this, i, (byte) 0));
                        j14Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d0() {
        ib2 ib2Var = (ib2) this.c;
        if (ib2Var.getCurrentItemTop() != ib2Var.a0) {
            ib2Var.d.q1(ib2Var, 0);
        }
        ib2Var.y0();
        ib2Var.t0();
    }

    @Override
    public final void dismiss() {
        ((y66) this.b).v();
    }

    public final void f(qe3 qe3Var) {
        synchronized (qe3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new b60(this, qe3Var, (byte) 0));
        }
    }

    @Override
    public final void f0(jn0 jn0Var) {
        ib2 ib2Var = (ib2) this.c;
        t42 t42Var = ib2Var.d;
        e eVar = t42Var.n1;
        if (eVar != null && jn0Var != null && (jn0Var.b instanceof TL_iv.pageBlockMap) && an.L1(eVar)) {
            t42 t42Var2 = new t42(ib2Var.getContext(), t42Var.n1, false, false, false, null);
            t42Var2.g3 = new wph((byte) 15);
            t42Var2.T0 = true;
            t42Var2.E2.setVisibility(8);
            t42Var2.y4 = new dg(ib2Var, jn0Var, t42Var2, (byte) 26);
            t42Var2.v0();
            t42Var2.show();
        }
    }

    @Override
    public final void g() {
        switch (this.a) {
            case 25:
                Point point = an.q;
                if (point.x > point.y) {
                    ((zp3) this.c).finishPreviewFragment();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void g0(int i) {
        ib2 ib2Var = (ib2) this.c;
        ib2Var.d.q1(ib2Var, i);
        ib2Var.y0();
        ib2Var.t0();
    }

    public final ArrayList h() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.b;
        Class cls = (Class) ((mgf) this.c).b;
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
            arrayList2.add(new dv2(str2, (byte) 0));
        }
        return arrayList2;
    }

    public final byte[] i(ac4 ac4Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(ac4Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(ac4Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(ac4Var.c);
            dataOutputStream.writeLong(ac4Var.d);
            dataOutputStream.write(ac4Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            zwd.j(e2);
            return null;
        }
    }

    @Override
    public final void j(float f2) {
        switch (this.a) {
            case 25:
                Point point = an.q;
                if (point.x > point.y) {
                    ((zp3) this.c).movePreviewFragment(f2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final lw7 k(int i, long j, boolean z) {
        g4a g4aVar = (g4a) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray B = g4aVar.B(j, 0L);
        if (B != null) {
            obj = B.get(j2);
        }
        lw7 lw7Var = (lw7) obj;
        if (lw7Var == null && z) {
            lw7 lw7Var2 = new lw7();
            g4aVar.R(j, 0L, j2, lw7Var2);
            return lw7Var2;
        }
        return lw7Var;
    }

    public final mf4 l(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((ef3) this.b).a();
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
            return (mf4) a.newInstance(objArr);
        } catch (Exception e3) {
            bv3.e("Unexpected error creating extractor", e3);
            return null;
        }
    }

    @Override
    public final void m0(tz9 tz9Var, View view) {
        ib2 ib2Var = (ib2) this.c;
        y66 y66Var = new y66(ib2Var, (krd) this.b, view, false, false, true);
        y66Var.h0 = true;
        e eVar = ib2Var.d.n1;
        ib2Var.getContext();
        ib2Var.W = h0a.b(y66Var, eVar, tz9Var, true);
    }

    @Override
    public final boolean o(float r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa7.o(float):boolean");
    }

    @Override
    public final void onContentChanged() {
        ib2 ib2Var = (ib2) this.c;
        zz9 zz9Var = ib2Var.O;
        if (zz9Var != null) {
            zz9Var.setSendLoading(ib2Var.N.r3());
        }
        ib2Var.s0(true);
        ib2Var.w0();
        za2 za2Var = ib2Var.p0;
        an.r(za2Var);
        an.i3(za2Var, 1000L);
    }

    @Override
    public final void p() {
        ((y66) this.b).v();
        rx1 rx1Var = (rx1) this.c;
        rx1Var.Xc(true);
        x51.A(rx1Var, rx1Var.getMessagesController().t2(rx1Var.q6, rx1Var.c(), null), rx1Var.Na).j();
    }

    @Override
    public final void p0() {
        zz9 zz9Var = ((ib2) this.c).O;
        if (zz9Var != null) {
            int i = 0;
            zz9Var.e(false, true);
            int i2 = zz9Var.f0;
            if (i2 != 2) {
                i = i2;
            }
            zz9Var.g(i, true);
        }
    }

    @Override
    public final void q(p3a p3aVar, String str) {
        ib2 ib2Var = (ib2) this.c;
        r1e r1eVar = ib2Var.P;
        if (r1eVar == null) {
            krd krdVar = (krd) this.b;
            r1eVar = new r1e(new eb2(this, krdVar, (byte) 0), krdVar);
            ib2Var.P = r1eVar;
        }
        r1eVar.k(p3aVar, str);
    }

    @Override
    public final void r() {
        ((y66) this.b).v();
        rx1 rx1Var = (rx1) this.c;
        if (rx1Var.q6 != 0 && rx1Var.k4 != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", rx1Var.q6);
            if (rx1Var.c() != 0) {
                bundle.putLong("topic_id", rx1Var.c());
            }
            rx1Var.presentFragment(new nc9(bundle, rx1Var.Na));
        }
    }

    public final boolean s(CharSequence charSequence, int i, int i2, o44 o44Var) {
        byte b;
        if (o44Var.c == 0) {
            rg3 rg3Var = (rg3) this.c;
            pt7 b2 = o44Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            rg3Var.getClass();
            ThreadLocal threadLocal = rg3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = rg3Var.a;
            String sb2 = sb.toString();
            int i3 = ub8.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            o44Var.c = b;
        }
        if (o44Var.c != 2) {
            return false;
        }
        return true;
    }

    public final void t(i9 i9Var) {
        t5f t5fVar = (t5f) this.b;
        ((ActionMode.Callback) t5fVar.b).onDestroyActionMode(t5fVar.n(i9Var));
        ar arVar = (ar) this.c;
        if (arVar.I != null) {
            arVar.f.getDecorView().removeCallbacks(arVar.J);
        }
        if (arVar.H != null) {
            jpe jpeVar = arVar.K;
            if (jpeVar != null) {
                jpeVar.b();
            }
            jpe a = sne.a(arVar.H);
            a.a(0.0f);
            arVar.K = a;
            a.d(new qq(this, (byte) 2));
        }
        arVar.y = null;
        ViewGroup viewGroup = arVar.N;
        WeakHashMap weakHashMap = sne.a;
        ine.c(viewGroup);
        arVar.x();
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                try {
                    jm0 jm0Var = (jm0) this.c;
                    if (jm0Var == null) {
                        jm0Var = ((ta7) this.b).G();
                        this.c = jm0Var;
                    }
                    return jm0Var.toString();
                } catch (m28 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    @Override
    public final void v() {
        int i;
        ((y66) this.b).v();
        rx1 rx1Var = (rx1) this.c;
        i = ((e) rx1Var).currentAccount;
        SharedPreferences sharedPreferences = kq7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + c58.p(rx1Var.q6, rx1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + c58.p(rx1Var.q6, rx1Var.c(), false), z2).apply();
        if (x51.a(rx1Var)) {
            x51.S(z ? 1 : 0, rx1Var.getResourceProvider(), rx1Var).j();
        }
        rx1Var.Rd(false);
    }

    @Override
    public final void w(int i) {
        ((y66) this.b).v();
        rx1 rx1Var = (rx1) this.c;
        if (i == 0) {
            if (rx1Var.getMessagesController().t2(rx1Var.q6, rx1Var.c(), null)) {
                rx1Var.Xc(true);
            }
            if (x51.a(rx1Var)) {
                x51.z(rx1Var, 4, i, rx1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        rx1Var.getNotificationsController().H(rx1Var.q6, i, rx1Var.c());
        if (x51.a(rx1Var)) {
            x51.z(rx1Var, 5, i, rx1Var.getResourceProvider()).j();
        }
    }

    public final void y(long j, File file) {
        synchronized (((k50) this.c).c) {
            ((k50) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final void z(long j, File file) {
        synchronized (((k50) this.c).c) {
            ((k50) this.c).d.put(Long.valueOf(j), file);
        }
        ((k50) this.c).a.post(new j50(this, j, (e17) this.b, file, (byte) 1));
    }

    @Override
    public final y66 z0(View view) {
        ib2 ib2Var = (ib2) this.c;
        y66 y66Var = new y66(ib2Var, (krd) this.b, view, false, false, true);
        ib2Var.W = y66Var;
        return y66Var;
    }

    private final void u() {
    }

    @Override
    public final void n() {
    }

    private final void x(float f2) {
    }

    public sa7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public sa7(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new g4a((byte) 12);
                this.c = new SparseIntArray();
                return;
            case 10:
                return;
            case 21:
                this.b = new HashSet();
                return;
            case 29:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                return;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new kef(this);
                return;
        }
    }

    public sa7(ta7 ta7Var) {
        this.a = (byte) 8;
        this.b = ta7Var;
    }

    public sa7(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 20:
                mq4 mq4Var = new mq4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = mq4Var;
                return;
            case 24:
                this.b = context;
                this.c = null;
                return;
            default:
                this.b = context;
                this.c = new oc((byte) 1);
                return;
        }
    }

    public sa7(t5f t5fVar, wph wphVar, rg3 rg3Var) {
        this.a = (byte) 28;
        this.b = t5fVar;
        this.c = rg3Var;
    }

    public sa7(Handler handler, f60 f60Var) {
        this.a = (byte) 6;
        if (f60Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = f60Var;
    }

    public sa7(EditText editText) {
        this.a = (byte) 27;
        this.b = editText;
        y54 y54Var = new y54(editText);
        this.c = y54Var;
        editText.addTextChangedListener(y54Var);
        if (j44.b == null) {
            synchronized (j44.a) {
                if (j44.b == null) {
                    ?? factory = new Editable.Factory();
                    try {
                        j44.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, j44.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    j44.b = factory;
                }
            }
        }
        editText.setEditableFactory(j44.b);
    }

    public sa7(vj3 vj3Var) {
        this.a = (byte) 23;
        this.c = vj3Var;
    }

    public sa7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public sa7(ef3 ef3Var) {
        this.a = (byte) 22;
        this.b = ef3Var;
        this.c = new AtomicBoolean(false);
    }

    public sa7(j14 j14Var) {
        this.a = (byte) 26;
        this.c = j14Var;
        this.b = new Rect();
    }
}
