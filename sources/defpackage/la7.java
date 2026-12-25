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
public final class la7 implements vg2, yy9, ic3, ln9 {
    public static zpd e;
    public final byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public la7(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        ba7 ba7Var;
        int i;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (!TextUtils.isEmpty(str)) {
            if (componentName == null) {
                int i2 = jd7.b;
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                intent.setPackage(context.getPackageName());
                List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                if (queryBroadcastReceivers.size() == 1) {
                    ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                    componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                } else if (queryBroadcastReceivers.size() > 1) {
                    b2e.g("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = componentName2;
                if (componentName == null) {
                    b2e.f("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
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
                ba7Var = new ba7(context, str, bundle);
                this.b = ba7Var;
            } else if (i3 >= 29) {
                ba7Var = new ba7(context, str, bundle);
                this.b = ba7Var;
            } else if (i3 >= 28) {
                ba7Var = new ba7(context, str, bundle);
                this.b = ba7Var;
            } else {
                ba7Var = new ba7(context, str, bundle);
                this.b = ba7Var;
            }
            Looper myLooper = Looper.myLooper();
            N(new y97((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
            ba7Var.a.setMediaButtonReceiver(pendingIntent);
            this.c = new sp4(context, this);
            return;
        }
        to6.k("tag must not be null or empty");
        throw null;
    }

    public static defpackage.la7 b(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la7.b(android.content.Context):la7");
    }

    public static Task c(Context context, Intent intent, boolean z) {
        zpd zpdVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            zpdVar = e;
            if (zpdVar == null) {
                zpdVar = new zpd(context);
                e = zpdVar;
            }
        }
        if (z) {
            if (qqa.B().I(context)) {
                a5e.c(context, zpdVar, intent);
            } else {
                zpdVar.b(intent);
            }
            return Tasks.forResult(-1);
        }
        return zpdVar.b(intent).continueWith(new oc((byte) 1), new fv3((byte) 27));
    }

    public static boolean h(Editable editable, KeyEvent keyEvent, boolean z) {
        urc[] urcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (urcVarArr = (urc[]) editable.getSpans(selectionStart, selectionEnd, urc.class)) != null && urcVarArr.length > 0) {
                for (urc urcVar : urcVarArr) {
                    int spanStart = editable.getSpanStart(urcVar);
                    int spanEnd = editable.getSpanEnd(urcVar);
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

    public static boolean s(defpackage.n44 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la7.s(n44, android.text.Editable, int, int, boolean):boolean");
    }

    @Override
    public final void A() {
        fz9 fz9Var = ((ob2) this.c).O;
        if (fz9Var != null) {
            int i = fz9Var.e0;
            if (i == 2) {
                i = 0;
            }
            fz9Var.f0 = i;
            fz9Var.e(false, false);
            fz9Var.g(2, true);
        }
    }

    @Override
    public final void B(pw9 pw9Var, boolean z) {
        ((ob2) this.c).d.A0(pw9Var, z);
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
        ((m50) this.c).a.post(new l50(this, j, (w07) this.b, file, (byte) 1));
    }

    public final boolean E(i9 i9Var, bf7 bf7Var) {
        ViewGroup viewGroup = ((cr) this.c).N;
        WeakHashMap weakHashMap = b3d.a;
        r2d.c(viewGroup);
        qqa qqaVar = (qqa) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) qqaVar.b;
        ryb v = qqaVar.v(i9Var);
        f4b f4bVar = (f4b) qqaVar.e;
        Menu menu = (Menu) f4bVar.get(bf7Var);
        if (menu == null) {
            menu = new zf7((Context) qqaVar.c, bf7Var);
            f4bVar.put(bf7Var, menu);
        }
        return callback.onPrepareActionMode(v, menu);
    }

    @Override
    public final void F() {
        ob2 ob2Var = (ob2) this.c;
        if (ob2Var.getCurrentItemTop() != ob2Var.a0) {
            ob2Var.d.q1(ob2Var, 0);
        }
        ob2Var.y0();
        ob2Var.s0();
    }

    @Override
    public final void G(mn0 mn0Var) {
        ob2 ob2Var = (ob2) this.c;
        y42 y42Var = ob2Var.d;
        e eVar = y42Var.n1;
        if (eVar != null && mn0Var != null && (mn0Var.b instanceof TL_iv.pageBlockMap) && cn.L1(eVar)) {
            y42 y42Var2 = new y42(ob2Var.getContext(), y42Var.n1, false, false, false, null);
            y42Var2.g3 = new h5g((byte) 15);
            y42Var2.T0 = true;
            y42Var2.E2.setVisibility(8);
            y42Var2.y4 = new eg(ob2Var, mn0Var, y42Var2, (byte) 26);
            y42Var2.v0();
            y42Var2.show();
        }
    }

    @Override
    public final void H(int i) {
        ob2 ob2Var = (ob2) this.c;
        ob2Var.d.q1(ob2Var, i);
        ob2Var.y0();
        ob2Var.s0();
    }

    public final void I(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        x06 q = x06.q(hashSet);
        hashSet.clear();
        zv4 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            fg3 fg3Var = (fg3) listIterator.next();
            fg3Var.getClass();
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            fg3Var.l(i, exc);
        }
    }

    public final void J(vw4 vw4Var) {
        ul0 ul0Var = (ul0) this.c;
        ap8 ap8Var = (ap8) this.b;
        int i = vw4Var.b;
        if (i == 0) {
            ul0Var.execute(new dde(ap8Var, vw4Var.a, (byte) 3));
        } else {
            ul0Var.execute(new rx(ap8Var, i));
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
        if (njf.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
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
        return Tasks.call(ocVar, new lc3(context, intent, (byte) 3)).continueWithTask(ocVar, new wi(context, intent, z2, (byte) 7));
    }

    public final void L(fg3 fg3Var) {
        ((HashSet) this.b).add(fg3Var);
        if (((fg3) this.c) != null) {
            return;
        }
        this.c = fg3Var;
        fd4 c = fg3Var.b.c();
        fg3Var.z = c;
        dg3 dg3Var = fg3Var.s;
        String str = swc.a;
        c.getClass();
        dg3Var.getClass();
        dg3Var.obtainMessage(1, new eg3(on6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
    }

    public final void M() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void N(y97 y97Var, Handler handler) {
        ba7 ba7Var = (ba7) this.b;
        synchronized (ba7Var.d) {
            ba7Var.l = y97Var;
            ba7Var.a.setCallback((x97) y97Var.e, handler);
            y97Var.d0(ba7Var, handler);
        }
    }

    public final void O(m67 m67Var) {
        ba7 ba7Var = (ba7) this.b;
        ba7Var.i = m67Var;
        MediaSession mediaSession = ba7Var.a;
        Bundle bundle = m67Var.a;
        MediaMetadata mediaMetadata = m67Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) m67.c.get(str);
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
                b2e.h("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            m67Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final void P(sv8 sv8Var) {
        RemoteCallbackList remoteCallbackList;
        ba7 ba7Var = (ba7) this.b;
        ba7Var.g = sv8Var;
        synchronized (ba7Var.d) {
            int beginBroadcast = ba7Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = ba7Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((qw5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(sv8Var);
                } catch (RemoteException | SecurityException e2) {
                    b2e.e("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = ba7Var.a;
        PlaybackState playbackState = sv8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(sv8Var.a, sv8Var.b, sv8Var.d, sv8Var.n);
            builder.setBufferedPosition(sv8Var.c);
            builder.setActions(sv8Var.e);
            builder.setErrorMessage(sv8Var.h);
            for (rv8 rv8Var : sv8Var.r) {
                rv8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(rv8Var.a, rv8Var.b, rv8Var.c);
                builder2.setExtras(rv8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(sv8Var.s);
            builder.setExtras(sv8Var.w);
            playbackState = builder.build();
            sv8Var.x = playbackState;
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
                long j = ((ja7) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    b2e.e("MediaSessionCompat", jz6.m(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        ba7 ba7Var = (ba7) this.b;
        MediaSession mediaSession = ba7Var.a;
        ba7Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ja7 ja7Var = (ja7) obj2;
            MediaSession.QueueItem queueItem = ja7Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(ja7Var.a.a(), ja7Var.b);
                ja7Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final llc R(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((aaa[]) this.c)[i2];
                }
                i2++;
            } else {
                b2e.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new jv3();
            }
        }
    }

    @Override
    public final void S(zy9 zy9Var, View view) {
        ob2 ob2Var = (ob2) this.c;
        d76 d76Var = new d76(ob2Var, (z6c) this.b, view, false, false, true);
        d76Var.h0 = true;
        e eVar = ob2Var.d.n1;
        ob2Var.getContext();
        ob2Var.W = nz9.b(d76Var, eVar, zy9Var, true);
    }

    @Override
    public final void T() {
        fz9 fz9Var = ((ob2) this.c).O;
        if (fz9Var != null) {
            int i = 0;
            fz9Var.e(false, true);
            int i2 = fz9Var.f0;
            if (i2 != 2) {
                i = i2;
            }
            fz9Var.g(i, true);
        }
    }

    public final void U() {
        BasePendingResult[] basePendingResultArr;
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((dc5) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
    public final d76 W(View view) {
        ob2 ob2Var = (ob2) this.c;
        d76 d76Var = new d76(ob2Var, (z6c) this.b, view, false, false, true);
        ob2Var.W = d76Var;
        return d76Var;
    }

    @Override
    public final void Y() {
        ob2 ob2Var = (ob2) this.c;
        ob2Var.v0();
        ob2Var.w0();
    }

    @Override
    public final void a0(xy9 xy9Var, View view) {
        ob2 ob2Var = (ob2) this.c;
        d76 d76Var = new d76(ob2Var, (z6c) this.b, view, false, false, true);
        d76Var.h0 = true;
        ob2Var.W = nz9.c(d76Var, ob2Var.d.n1, ob2Var.getContext(), (z6c) this.b, xy9Var, true);
    }

    @Override
    public final kc3 createDataSource() {
        return new cg3((Context) this.b, ((tq4) this.c).createDataSource());
    }

    @Override
    public final boolean d(float r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la7.d(float):boolean");
    }

    @Override
    public final void dismiss() {
        ((d76) this.b).v();
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 25:
                Point point = cn.q;
                if (point.x > point.y) {
                    ((eq3) this.c).finishPreviewFragment();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean mo10f(float f2, float f3, int i, View view) {
        switch (this.a) {
            case 25:
                eq3 eq3Var = (eq3) this.c;
                if (view instanceof am3) {
                    am3 am3Var = (am3) view;
                    if (am3Var.q2) {
                        eq3Var.q5(am3Var.getDialogId(), view);
                        return true;
                    }
                }
                sp3 sp3Var = eq3Var.D0;
                if (sp3Var != null && sp3Var.getVisibility() == 0 && eq3Var.D0.n) {
                    return false;
                }
                return eq3Var.L4(view, i, f2, ((dq3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                m14 m14Var = (m14) this.c;
                if (m14Var.getParentActivity() != null && (view instanceof ip5)) {
                    ((ImageView) view.getTag(2131296587)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m14Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{uo6.M0(2131751521, null)}, new h14(this, i, (byte) 0));
                        m14Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    public final void g() {
        String str = (String) this.b;
        try {
            new File((File) ((yl4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override
    public final void i(v2a v2aVar, String str) {
        ob2 ob2Var = (ob2) this.c;
        ehc ehcVar = ob2Var.P;
        if (ehcVar == null) {
            z6c z6cVar = (z6c) this.b;
            ehcVar = new ehc(new jb2(this, z6cVar, (byte) 0), z6cVar);
            ob2Var.P = ehcVar;
        }
        ehcVar.k(v2aVar, str);
    }

    @Override
    public final void j(float f2) {
        switch (this.a) {
            case 25:
                Point point = cn.q;
                if (point.x > point.y) {
                    ((eq3) this.c).movePreviewFragment(f2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(int i) {
        ((ob2) this.c).k0(74, i);
    }

    public final void l(we3 we3Var) {
        synchronized (we3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new d60(this, we3Var, (byte) 0));
        }
    }

    public final ArrayList m() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.b;
        Class cls = (Class) ((bw6) this.c).a;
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
            arrayList2.add(new jv2(str2, (byte) 0));
        }
        return arrayList2;
    }

    public final byte[] n(fc4 fc4Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(fc4Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(fc4Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(fc4Var.c);
            dataOutputStream.writeLong(fc4Var.d);
            dataOutputStream.write(fc4Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            qac.k(e2);
            return null;
        }
    }

    public final bw7 o(int i, long j, boolean z) {
        m3a m3aVar = (m3a) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray U = m3aVar.U(j, 0L);
        if (U != null) {
            obj = U.get(j2);
        }
        bw7 bw7Var = (bw7) obj;
        if (bw7Var == null && z) {
            bw7 bw7Var2 = new bw7();
            m3aVar.c0(j, 0L, j2, bw7Var2);
            return bw7Var2;
        }
        return bw7Var;
    }

    @Override
    public final void onContentChanged() {
        ob2 ob2Var = (ob2) this.c;
        fz9 fz9Var = ob2Var.O;
        if (fz9Var != null) {
            fz9Var.setSendLoading(ob2Var.N.r3());
        }
        ob2Var.r0(true);
        ob2Var.w0();
        eb2 eb2Var = ob2Var.p0;
        cn.r(eb2Var);
        cn.h3(eb2Var, 1000L);
    }

    public final rf4 p(Object... objArr) {
        Constructor b;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        b = ((kf3) this.b).b();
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
            return (rf4) b.newInstance(objArr);
        } catch (Exception e3) {
            fv3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    @Override
    public final void q() {
        ((d76) this.b).v();
        wx1 wx1Var = (wx1) this.c;
        wx1Var.Uc(true);
        b61.A(wx1Var, wx1Var.getMessagesController().t2(wx1Var.p6, wx1Var.c(), null), wx1Var.Ma).j();
    }

    @Override
    public final void r() {
        ((d76) this.b).v();
        wx1 wx1Var = (wx1) this.c;
        if (wx1Var.p6 != 0 && wx1Var.k4 != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", wx1Var.p6);
            if (wx1Var.c() != 0) {
                bundle.putLong("topic_id", wx1Var.c());
            }
            wx1Var.presentFragment(new sb9(bundle, wx1Var.Ma));
        }
    }

    public final boolean t(CharSequence charSequence, int i, int i2, r44 r44Var) {
        byte b;
        if (r44Var.c == 0) {
            xg3 xg3Var = (xg3) this.c;
            ft7 b2 = r44Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            xg3Var.getClass();
            ThreadLocal threadLocal = xg3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = xg3Var.a;
            String sb2 = sb.toString();
            int i3 = za8.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            r44Var.c = b;
        }
        if (r44Var.c != 2) {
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
                        mm0Var = ((ma7) this.b).G();
                        this.c = mm0Var;
                    }
                    return mm0Var.toString();
                } catch (e28 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final void u(i9 i9Var) {
        qqa qqaVar = (qqa) this.b;
        ((ActionMode.Callback) qqaVar.b).onDestroyActionMode(qqaVar.v(i9Var));
        cr crVar = (cr) this.c;
        if (crVar.I != null) {
            crVar.f.getDecorView().removeCallbacks(crVar.J);
        }
        if (crVar.H != null) {
            s4d s4dVar = crVar.K;
            if (s4dVar != null) {
                s4dVar.b();
            }
            s4d a = b3d.a(crVar.H);
            a.a(0.0f);
            crVar.K = a;
            a.d(new sq(this, (byte) 2));
        }
        crVar.y = null;
        ViewGroup viewGroup = crVar.N;
        WeakHashMap weakHashMap = b3d.a;
        r2d.c(viewGroup);
        crVar.x();
    }

    @Override
    public final void w() {
        int i;
        ((d76) this.b).v();
        wx1 wx1Var = (wx1) this.c;
        i = ((e) wx1Var).currentAccount;
        SharedPreferences sharedPreferences = cq7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + t48.p(wx1Var.p6, wx1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + t48.p(wx1Var.p6, wx1Var.c(), false), z2).apply();
        if (b61.a(wx1Var)) {
            b61.S(z ? 1 : 0, wx1Var.getResourceProvider(), wx1Var).j();
        }
        wx1Var.Nd(false);
    }

    @Override
    public final void x(int i) {
        ((d76) this.b).v();
        wx1 wx1Var = (wx1) this.c;
        if (i == 0) {
            if (wx1Var.getMessagesController().t2(wx1Var.p6, wx1Var.c(), null)) {
                wx1Var.Uc(true);
            }
            if (b61.a(wx1Var)) {
                b61.z(wx1Var, 4, i, wx1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        wx1Var.getNotificationsController().H(wx1Var.p6, i, wx1Var.c());
        if (b61.a(wx1Var)) {
            b61.z(wx1Var, 5, i, wx1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void y() {
        int i;
        ob2 ob2Var = (ob2) this.c;
        az9 az9Var = ob2Var.N;
        fz9 fz9Var = ob2Var.O;
        if (fz9Var != null) {
            ny9 ny9Var = az9Var.y3;
            if (ny9Var != null && ny9Var.w() && az9Var.N4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (fz9Var.e0 == 2) {
                fz9Var.f0 = i;
            } else {
                fz9Var.g(i, true);
            }
            if (i != 0) {
                ob2Var.t0();
            }
        }
        ob2Var.x0();
    }

    private final void v() {
    }

    @Override
    public final void a() {
    }

    private final void z(float f2) {
    }

    public la7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public la7(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new m3a((byte) 12);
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
                this.c = new vtd(this);
                return;
        }
    }

    public la7(ma7 ma7Var) {
        this.a = (byte) 8;
        this.b = ma7Var;
    }

    public la7(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 20:
                tq4 tq4Var = new tq4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = tq4Var;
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

    public la7(qqa qqaVar, h5g h5gVar, xg3 xg3Var) {
        this.a = (byte) 28;
        this.b = qqaVar;
        this.c = xg3Var;
    }

    public la7(Handler handler, h60 h60Var) {
        this.a = (byte) 6;
        if (h60Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = h60Var;
    }

    public la7(EditText editText) {
        this.a = (byte) 27;
        this.b = editText;
        c64 c64Var = new c64(editText);
        this.c = c64Var;
        editText.addTextChangedListener(c64Var);
        if (m44.b == null) {
            synchronized (m44.a) {
                if (m44.b == null) {
                    ?? factory = new Editable.Factory();
                    try {
                        m44.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, m44.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    m44.b = factory;
                }
            }
        }
        editText.setEditableFactory(m44.b);
    }

    public la7(ck3 ck3Var) {
        this.a = (byte) 23;
        this.c = ck3Var;
    }

    public la7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public la7(kf3 kf3Var) {
        this.a = (byte) 22;
        this.b = kf3Var;
        this.c = new AtomicBoolean(false);
    }

    public la7(m14 m14Var) {
        this.a = (byte) 26;
        this.c = m14Var;
        this.b = new Rect();
    }
}
