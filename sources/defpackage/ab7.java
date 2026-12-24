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
public final class ab7 implements xg2, zz9, kc3, lo9 {
    public static ird e;
    public final byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public ab7(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        qa7 qa7Var;
        int i;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (!TextUtils.isEmpty(str)) {
            if (componentName == null) {
                int i2 = yd7.b;
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                intent.setPackage(context.getPackageName());
                List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                if (queryBroadcastReceivers.size() == 1) {
                    ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                    componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                } else if (queryBroadcastReceivers.size() > 1) {
                    j3e.g("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = componentName2;
                if (componentName == null) {
                    j3e.f("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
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
                qa7Var = new qa7(context, str, bundle);
                this.b = qa7Var;
            } else if (i3 >= 29) {
                qa7Var = new qa7(context, str, bundle);
                this.b = qa7Var;
            } else if (i3 >= 28) {
                qa7Var = new qa7(context, str, bundle);
                this.b = qa7Var;
            } else {
                qa7Var = new qa7(context, str, bundle);
                this.b = qa7Var;
            }
            Looper myLooper = Looper.myLooper();
            N(new na7((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
            qa7Var.a.setMediaButtonReceiver(pendingIntent);
            this.c = new up4(context, this);
            return;
        }
        wo6.j("tag must not be null or empty");
        throw null;
    }

    public static defpackage.ab7 b(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab7.b(android.content.Context):ab7");
    }

    public static Task c(Context context, Intent intent, boolean z) {
        ird irdVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            irdVar = e;
            if (irdVar == null) {
                irdVar = new ird(context);
                e = irdVar;
            }
        }
        if (z) {
            if (qra.B().I(context)) {
                h6e.c(context, irdVar, intent);
            } else {
                irdVar.b(intent);
            }
            return Tasks.forResult(-1);
        }
        return irdVar.b(intent).continueWith(new oc((byte) 1), new hv3((byte) 26));
    }

    public static boolean h(Editable editable, KeyEvent keyEvent, boolean z) {
        dtc[] dtcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (dtcVarArr = (dtc[]) editable.getSpans(selectionStart, selectionEnd, dtc.class)) != null && dtcVarArr.length > 0) {
                for (dtc dtcVar : dtcVarArr) {
                    int spanStart = editable.getSpanStart(dtcVar);
                    int spanEnd = editable.getSpanEnd(dtcVar);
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

    public static boolean s(defpackage.p44 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab7.s(p44, android.text.Editable, int, int, boolean):boolean");
    }

    @Override
    public final void A() {
        g0a g0aVar = ((qb2) this.c).O;
        if (g0aVar != null) {
            int i = g0aVar.e0;
            if (i == 2) {
                i = 0;
            }
            g0aVar.f0 = i;
            g0aVar.e(false, false);
            g0aVar.g(2, true);
        }
    }

    @Override
    public final void B(px9 px9Var, boolean z) {
        ((qb2) this.c).d.A0(px9Var, z);
    }

    public final void C(long j, File file) {
        synchronized (((m50) this.c).c) {
            ((m50) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final void D(long j, File file) {
        synchronized (((m50) this.c).c) {
            ((m50) this.c).d.put(Long.valueOf(j), file);
        }
        ((m50) this.c).a.post(new l50(this, j, (l17) this.b, file, (byte) 1));
    }

    public final boolean E(i9 i9Var, qf7 qf7Var) {
        ViewGroup viewGroup = ((cr) this.c).N;
        WeakHashMap weakHashMap = m4d.a;
        c4d.c(viewGroup);
        qra qraVar = (qra) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) qraVar.b;
        yzb v = qraVar.v(i9Var);
        f5b f5bVar = (f5b) qraVar.e;
        Menu menu = (Menu) f5bVar.get(qf7Var);
        if (menu == null) {
            menu = new og7((Context) qraVar.c, qf7Var);
            f5bVar.put(qf7Var, menu);
        }
        return callback.onPrepareActionMode(v, menu);
    }

    @Override
    public final void F() {
        qb2 qb2Var = (qb2) this.c;
        if (qb2Var.getCurrentItemTop() != qb2Var.a0) {
            qb2Var.d.q1(qb2Var, 0);
        }
        qb2Var.y0();
        qb2Var.s0();
    }

    @Override
    public final void G(nn0 nn0Var) {
        qb2 qb2Var = (qb2) this.c;
        a52 a52Var = qb2Var.d;
        e eVar = a52Var.n1;
        if (eVar != null && nn0Var != null && (nn0Var.b instanceof TL_iv.pageBlockMap) && cn.L1(eVar)) {
            a52 a52Var2 = new a52(qb2Var.getContext(), a52Var.n1, false, false, false, null);
            a52Var2.g3 = new q6g((byte) 15);
            a52Var2.T0 = true;
            a52Var2.E2.setVisibility(8);
            a52Var2.y4 = new eg(qb2Var, nn0Var, a52Var2, (byte) 26);
            a52Var2.u0();
            a52Var2.show();
        }
    }

    @Override
    public final void H(int i) {
        qb2 qb2Var = (qb2) this.c;
        qb2Var.d.q1(qb2Var, i);
        qb2Var.y0();
        qb2Var.s0();
    }

    public final void I(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        b16 q = b16.q(hashSet);
        hashSet.clear();
        bw4 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            hg3 hg3Var = (hg3) listIterator.next();
            hg3Var.getClass();
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            hg3Var.l(i, exc);
        }
    }

    public final void J(xw4 xw4Var) {
        ul0 ul0Var = (ul0) this.c;
        zp8 zp8Var = (zp8) this.b;
        int i = xw4Var.b;
        if (i == 0) {
            ul0Var.execute(new mee(zp8Var, xw4Var.a, (byte) 3));
        } else {
            ul0Var.execute(new rx(zp8Var, i));
        }
    }

    public final Task K(Intent intent) {
        boolean z;
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z2 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        oc ocVar = (oc) this.c;
        if (vkf.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        } else {
            z = false;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z2 = true;
        }
        if (z && !z2) {
            return c(context, intent, z2);
        }
        return Tasks.call(ocVar, new nc3(context, intent, (byte) 3)).continueWithTask(ocVar, new wi(context, intent, z2, (byte) 7));
    }

    public final void L(hg3 hg3Var) {
        ((HashSet) this.b).add(hg3Var);
        if (((hg3) this.c) != null) {
            return;
        }
        this.c = hg3Var;
        hd4 c = hg3Var.b.c();
        hg3Var.z = c;
        fg3 fg3Var = hg3Var.s;
        String str = ayc.a;
        c.getClass();
        fg3Var.getClass();
        fg3Var.obtainMessage(1, new gg3(rn6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
    }

    public final void M() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void N(na7 na7Var, Handler handler) {
        qa7 qa7Var = (qa7) this.b;
        synchronized (qa7Var.d) {
            qa7Var.l = na7Var;
            qa7Var.a.setCallback((ma7) na7Var.e, handler);
            na7Var.d0(qa7Var, handler);
        }
    }

    public final void O(b77 b77Var) {
        qa7 qa7Var = (qa7) this.b;
        qa7Var.i = b77Var;
        MediaSession mediaSession = qa7Var.a;
        Bundle bundle = b77Var.a;
        MediaMetadata mediaMetadata = b77Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) b77.c.get(str);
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
                j3e.h("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            b77Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void P(sw8 sw8Var) {
        RemoteCallbackList remoteCallbackList;
        qa7 qa7Var = (qa7) this.b;
        qa7Var.g = sw8Var;
        synchronized (qa7Var.d) {
            int beginBroadcast = qa7Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = qa7Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((uw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(sw8Var);
                } catch (RemoteException | SecurityException e2) {
                    j3e.e("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = qa7Var.a;
        PlaybackState playbackState = sw8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(sw8Var.a, sw8Var.b, sw8Var.d, sw8Var.n);
            builder.setBufferedPosition(sw8Var.c);
            builder.setActions(sw8Var.e);
            builder.setErrorMessage(sw8Var.h);
            for (rw8 rw8Var : sw8Var.r) {
                rw8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(rw8Var.a, rw8Var.b, rw8Var.c);
                builder2.setExtras(rw8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(sw8Var.s);
            builder.setExtras(sw8Var.w);
            playbackState = builder.build();
            sw8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    public final void Q(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((ya7) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    j3e.e("MediaSessionCompat", yz6.l(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        qa7 qa7Var = (qa7) this.b;
        MediaSession mediaSession = qa7Var.a;
        qa7Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ya7 ya7Var = (ya7) obj2;
            MediaSession.QueueItem queueItem = ya7Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(ya7Var.a.a(), ya7Var.b);
                ya7Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final vmc R(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((aba[]) this.c)[i2];
                }
                i2++;
            } else {
                j3e.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new lv3();
            }
        }
    }

    @Override
    public final void S(a0a a0aVar, View view) {
        qb2 qb2Var = (qb2) this.c;
        g76 g76Var = new g76(qb2Var, (h8c) this.b, view, false, false, true);
        g76Var.h0 = true;
        e eVar = qb2Var.d.n1;
        qb2Var.getContext();
        qb2Var.W = o0a.b(g76Var, eVar, a0aVar, true);
    }

    @Override
    public final void T() {
        g0a g0aVar = ((qb2) this.c).O;
        if (g0aVar != null) {
            int i = 0;
            g0aVar.e(false, true);
            int i2 = g0aVar.f0;
            if (i2 != 2) {
                i = i2;
            }
            g0aVar.g(i, true);
        }
    }

    public final void U() {
        BasePendingResult[] basePendingResultArr;
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((gc5) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
    public final g76 W(View view) {
        qb2 qb2Var = (qb2) this.c;
        g76 g76Var = new g76(qb2Var, (h8c) this.b, view, false, false, true);
        qb2Var.W = g76Var;
        return g76Var;
    }

    @Override
    public final void Y() {
        qb2 qb2Var = (qb2) this.c;
        qb2Var.u0();
        qb2Var.w0();
    }

    @Override
    public final void Z(yz9 yz9Var, View view) {
        qb2 qb2Var = (qb2) this.c;
        g76 g76Var = new g76(qb2Var, (h8c) this.b, view, false, false, true);
        g76Var.h0 = true;
        qb2Var.W = o0a.c(g76Var, qb2Var.d.n1, qb2Var.getContext(), (h8c) this.b, yz9Var, true);
    }

    @Override
    public final mc3 createDataSource() {
        return new eg3((Context) this.b, ((vq4) this.c).createDataSource());
    }

    @Override
    public final boolean d(float r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab7.d(float):boolean");
    }

    @Override
    public final void dismiss() {
        ((g76) this.b).v();
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 25:
                Point point = cn.q;
                if (point.x > point.y) {
                    ((gq3) this.c).finishPreviewFragment();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean mo4f(float f2, float f3, int i, View view) {
        switch (this.a) {
            case 25:
                gq3 gq3Var = (gq3) this.c;
                if (view instanceof cm3) {
                    cm3 cm3Var = (cm3) view;
                    if (cm3Var.q2) {
                        gq3Var.q5(cm3Var.getDialogId(), view);
                        return true;
                    }
                }
                up3 up3Var = gq3Var.D0;
                if (up3Var != null && up3Var.getVisibility() == 0 && gq3Var.D0.n) {
                    return false;
                }
                return gq3Var.L4(view, i, f2, ((fq3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                o14 o14Var = (o14) this.c;
                if (o14Var.getParentActivity() != null && (view instanceof mp5)) {
                    ((ImageView) view.getTag(2131296587)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(o14Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{xo6.M0(2131751521, null)}, new j14(this, i, (byte) 0));
                        o14Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    public final void g() {
        String str = (String) this.b;
        try {
            new File((File) ((am4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override
    public final void i(w3a w3aVar, String str) {
        qb2 qb2Var = (qb2) this.c;
        oic oicVar = qb2Var.P;
        if (oicVar == null) {
            h8c h8cVar = (h8c) this.b;
            oicVar = new oic(new lb2(this, h8cVar, (byte) 0), h8cVar);
            qb2Var.P = oicVar;
        }
        oicVar.k(w3aVar, str);
    }

    @Override
    public final void j(float f2) {
        switch (this.a) {
            case 25:
                Point point = cn.q;
                if (point.x > point.y) {
                    ((gq3) this.c).movePreviewFragment(f2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(int i) {
        ((qb2) this.c).k0(74, i);
    }

    public final void l(ye3 ye3Var) {
        synchronized (ye3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new d60(this, ye3Var, (byte) 0));
        }
    }

    public final ArrayList m() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.b;
        Class cls = (Class) ((ew6) this.c).a;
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
            arrayList2.add(new lv2(str2, (byte) 0));
        }
        return arrayList2;
    }

    public final byte[] n(hc4 hc4Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(hc4Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(hc4Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(hc4Var.c);
            dataOutputStream.writeLong(hc4Var.d);
            dataOutputStream.write(hc4Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            w5c.m(e2);
            return null;
        }
    }

    public final pw7 o(int i, long j, boolean z) {
        n4a n4aVar = (n4a) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray U = n4aVar.U(j, 0L);
        if (U != null) {
            obj = U.get(j2);
        }
        pw7 pw7Var = (pw7) obj;
        if (pw7Var == null && z) {
            pw7 pw7Var2 = new pw7();
            n4aVar.c0(j, 0L, j2, pw7Var2);
            return pw7Var2;
        }
        return pw7Var;
    }

    @Override
    public final void onContentChanged() {
        qb2 qb2Var = (qb2) this.c;
        g0a g0aVar = qb2Var.O;
        if (g0aVar != null) {
            g0aVar.setSendLoading(qb2Var.N.q3());
        }
        qb2Var.r0(true);
        qb2Var.w0();
        gb2 gb2Var = qb2Var.p0;
        cn.r(gb2Var);
        cn.h3(gb2Var, 1000L);
    }

    public final tf4 p(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((mf3) this.b).a();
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
            return (tf4) a.newInstance(objArr);
        } catch (Exception e3) {
            hv3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    @Override
    public final void q() {
        ((g76) this.b).v();
        yx1 yx1Var = (yx1) this.c;
        yx1Var.Tc(true);
        d61.A(yx1Var, yx1Var.getMessagesController().s2(yx1Var.p6, yx1Var.c(), null), yx1Var.Ma).j();
    }

    @Override
    public final void r() {
        ((g76) this.b).v();
        yx1 yx1Var = (yx1) this.c;
        if (yx1Var.p6 != 0 && yx1Var.k4 != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", yx1Var.p6);
            if (yx1Var.c() != 0) {
                bundle.putLong("topic_id", yx1Var.c());
            }
            yx1Var.presentFragment(new rc9(bundle, yx1Var.Ma));
        }
    }

    public final boolean t(CharSequence charSequence, int i, int i2, t44 t44Var) {
        byte b;
        if (t44Var.c == 0) {
            zg3 zg3Var = (zg3) this.c;
            tt7 b2 = t44Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            zg3Var.getClass();
            ThreadLocal threadLocal = zg3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = zg3Var.a;
            String sb2 = sb.toString();
            int i3 = yb8.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            t44Var.c = b;
        }
        if (t44Var.c != 2) {
            return false;
        }
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                try {
                    mm0 mm0Var = (mm0) this.c;
                    if (mm0Var == null) {
                        mm0Var = ((bb7) this.b).G();
                        this.c = mm0Var;
                    }
                    return mm0Var.toString();
                } catch (r28 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final void u(i9 i9Var) {
        qra qraVar = (qra) this.b;
        ((ActionMode.Callback) qraVar.b).onDestroyActionMode(qraVar.v(i9Var));
        cr crVar = (cr) this.c;
        if (crVar.I != null) {
            crVar.f.getDecorView().removeCallbacks(crVar.J);
        }
        if (crVar.H != null) {
            d6d d6dVar = crVar.K;
            if (d6dVar != null) {
                d6dVar.b();
            }
            d6d a = m4d.a(crVar.H);
            a.a(0.0f);
            crVar.K = a;
            a.d(new sq(this, (byte) 2));
        }
        crVar.y = null;
        ViewGroup viewGroup = crVar.N;
        WeakHashMap weakHashMap = m4d.a;
        c4d.c(viewGroup);
        crVar.x();
    }

    @Override
    public final void w() {
        int i;
        ((g76) this.b).v();
        yx1 yx1Var = (yx1) this.c;
        i = ((e) yx1Var).currentAccount;
        SharedPreferences sharedPreferences = pq7.v1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + h58.p(yx1Var.p6, yx1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + h58.p(yx1Var.p6, yx1Var.c(), false), z2).apply();
        if (d61.a(yx1Var)) {
            d61.S(z ? 1 : 0, yx1Var.getResourceProvider(), yx1Var).j();
        }
        yx1Var.Md(false);
    }

    @Override
    public final void x(int i) {
        ((g76) this.b).v();
        yx1 yx1Var = (yx1) this.c;
        if (i == 0) {
            if (yx1Var.getMessagesController().s2(yx1Var.p6, yx1Var.c(), null)) {
                yx1Var.Tc(true);
            }
            if (d61.a(yx1Var)) {
                d61.z(yx1Var, 4, i, yx1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        yx1Var.getNotificationsController().H(yx1Var.p6, i, yx1Var.c());
        if (d61.a(yx1Var)) {
            d61.z(yx1Var, 5, i, yx1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void y() {
        int i;
        qb2 qb2Var = (qb2) this.c;
        b0a b0aVar = qb2Var.N;
        g0a g0aVar = qb2Var.O;
        if (g0aVar != null) {
            pz9 pz9Var = b0aVar.y3;
            if (pz9Var != null && pz9Var.w() && b0aVar.M4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (g0aVar.e0 == 2) {
                g0aVar.f0 = i;
            } else {
                g0aVar.g(i, true);
            }
            if (i != 0) {
                qb2Var.t0();
            }
        }
        qb2Var.x0();
    }

    private final void v() {
    }

    @Override
    public final void a() {
    }

    private final void z(float f2) {
    }

    public ab7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ab7(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new n4a((byte) 12);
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
                this.c = new evd(this);
                return;
        }
    }

    public ab7(bb7 bb7Var) {
        this.a = (byte) 8;
        this.b = bb7Var;
    }

    public ab7(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 20:
                vq4 vq4Var = new vq4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = vq4Var;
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

    public ab7(qra qraVar, q6g q6gVar, zg3 zg3Var) {
        this.a = (byte) 28;
        this.b = qraVar;
        this.c = zg3Var;
    }

    public ab7(Handler handler, h60 h60Var) {
        this.a = (byte) 6;
        if (h60Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = h60Var;
    }

    public ab7(EditText editText) {
        this.a = (byte) 27;
        this.b = editText;
        e64 e64Var = new e64(editText);
        this.c = e64Var;
        editText.addTextChangedListener(e64Var);
        if (o44.b == null) {
            synchronized (o44.a) {
                if (o44.b == null) {
                    ?? factory = new Editable.Factory();
                    try {
                        o44.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, o44.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    o44.b = factory;
                }
            }
        }
        editText.setEditableFactory(o44.b);
    }

    public ab7(ek3 ek3Var) {
        this.a = (byte) 23;
        this.c = ek3Var;
    }

    public ab7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ab7(mf3 mf3Var) {
        this.a = (byte) 22;
        this.b = mf3Var;
        this.c = new AtomicBoolean(false);
    }

    public ab7(o14 o14Var) {
        this.a = (byte) 26;
        this.c = o14Var;
        this.b = new Rect();
    }
}
