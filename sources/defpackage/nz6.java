package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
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
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
public final class nz6 implements m1a, xk0, fh7, fl9, n83, m81, ev3, r08, pn4 {
    public static m6d e;
    public final byte a;
    public Object b;
    public Object c;
    public static final Object d = new Object();
    public static final Status f = new Status(8, "The connection to Google Play services was lost", null, null);

    public nz6(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        dz6 dz6Var;
        int i;
        this.a = (byte) 0;
        ComponentName componentName2 = null;
        if (!TextUtils.isEmpty(str)) {
            if (componentName == null) {
                int i2 = l27.b;
                Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                intent.setPackage(context.getPackageName());
                List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                if (queryBroadcastReceivers.size() == 1) {
                    ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                    componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                } else if (queryBroadcastReceivers.size() > 1) {
                    rid.f("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = componentName2;
                if (componentName == null) {
                    rid.e("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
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
                dz6Var = new dz6(context, str, bundle);
                this.b = dz6Var;
            } else if (i3 >= 29) {
                dz6Var = new dz6(context, str, bundle);
                this.b = dz6Var;
            } else if (i3 >= 28) {
                dz6Var = new dz6(context, str, bundle);
                this.b = dz6Var;
            } else {
                dz6Var = new dz6(context, str, bundle);
                this.b = dz6Var;
            }
            Looper myLooper = Looper.myLooper();
            I(new az6((byte) 0), new Handler(myLooper == null ? Looper.getMainLooper() : myLooper));
            dz6Var.a.setMediaButtonReceiver(pendingIntent);
            this.c = new dj4(context, this);
            return;
        }
        no5.i("tag must not be null or empty");
        throw null;
    }

    public static defpackage.nz6 e(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz6.e(android.content.Context):nz6");
    }

    public static Task h(Context context, Intent intent, boolean z) {
        m6d m6dVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (d) {
            m6dVar = e;
            if (m6dVar == null) {
                m6dVar = new m6d(context);
                e = m6dVar;
            }
        }
        if (z) {
            if (nba.t().v(context)) {
                mld.c(context, m6dVar, intent);
            } else {
                m6dVar.b(intent);
            }
            return Tasks.forResult(-1);
        }
        return m6dVar.b(intent).continueWith(new lc((byte) 1), new et3((byte) 22));
    }

    public static wl2 m(wl2 wl2Var, List list) {
        wl2Var.getClass();
        Map map = wl2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new wl2(hashMap);
    }

    @Override
    public final void A(boolean z) {
        j91 j91Var = ((h91) this.c).b;
        j91Var.y.finishFragment();
        m91 m91Var = j91Var.y;
        ((zv1) this.b).k6(m91Var.Q, m91Var.R + 86400, z);
    }

    public final boolean B(f9 f9Var, d47 d47Var) {
        ViewGroup viewGroup = ((bq) this.c).K;
        WeakHashMap weakHashMap = lkc.a;
        bkc.c(viewGroup);
        nba nbaVar = (nba) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) nbaVar.a;
        pib p = nbaVar.p(f9Var);
        poa poaVar = (poa) nbaVar.d;
        Menu menu = (Menu) poaVar.get(d47Var);
        if (menu == null) {
            menu = new b57((Context) nbaVar.b, d47Var);
            poaVar.put(d47Var, menu);
        }
        return callback.onPrepareActionMode(p, menu);
    }

    @Override
    public final Object C(Uri uri, t83 t83Var) {
        lh4 lh4Var = (lh4) ((r08) this.b).C(uri, t83Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (lh4) lh4Var.a(list);
        }
        return lh4Var;
    }

    public final Task E(Intent intent) {
        boolean z;
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        boolean z2 = false;
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        Context context = (Context) this.b;
        lc lcVar = (lc) this.c;
        if (bze.a() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        } else {
            z = false;
        }
        if ((intent.getFlags() & 268435456) != 0) {
            z2 = true;
        }
        if (z && !z2) {
            return h(context, intent, z2);
        }
        return Tasks.call(lcVar, new q83(context, intent, (byte) 4)).continueWithTask(lcVar, new bi(context, intent, z2, (byte) 7));
    }

    public final void F() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    @Override
    public final v96 G(lv6 lv6Var) {
        Uri uri;
        byte[] bArr;
        oz6 oz6Var = (oz6) this.c;
        if (oz6Var != null && (((uri = (Uri) oz6Var.c) != null && uri.equals(lv6Var.n)) || ((bArr = (byte[]) oz6Var.b) != null && Arrays.equals(bArr, lv6Var.k)))) {
            v96 v96Var = (v96) ((oz6) this.c).d;
            v96Var.getClass();
            return v96Var;
        }
        v96 G = ((xk0) this.b).G(lv6Var);
        if (G == null) {
            return null;
        }
        this.c = new oz6(lv6Var, G);
        return G;
    }

    @Override
    public final void H(gl9 gl9Var, View view) {
        y82 y82Var = (y82) this.c;
        bw5 bw5Var = new bw5(y82Var, (wqb) this.b, view, false, false, true);
        bw5Var.W = true;
        e eVar = y82Var.b.Z1;
        y82Var.getContext();
        y82Var.I = ul9.b(bw5Var, eVar, gl9Var, true);
    }

    public final void I(az6 az6Var, Handler handler) {
        dz6 dz6Var = (dz6) this.b;
        synchronized (dz6Var.d) {
            dz6Var.l = az6Var;
            dz6Var.a.setCallback((zy6) az6Var.e, handler);
            az6Var.d0(dz6Var, handler);
        }
    }

    @Override
    public final void J() {
        ml9 ml9Var = ((y82) this.c).s;
        if (ml9Var != null) {
            int i = 0;
            ml9Var.e(false, true);
            int i2 = ml9Var.c0;
            if (i2 != 2) {
                i = i2;
            }
            ml9Var.g(i, true);
        }
    }

    public final void K(nv6 nv6Var) {
        dz6 dz6Var = (dz6) this.b;
        dz6Var.i = nv6Var;
        MediaSession mediaSession = dz6Var.a;
        Bundle bundle = nv6Var.a;
        MediaMetadata mediaMetadata = nv6Var.b;
        if (mediaMetadata == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            try {
                for (String str : bundle.keySet()) {
                    Integer num = (Integer) nv6.c.get(str);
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
                rid.g("MediaMetadata", "Failed to convert MediaMetadataCompat to MediaMetadata", e2);
            }
            mediaMetadata = builder.build();
            nv6Var.b = mediaMetadata;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    @Override
    public final bw5 L(View view) {
        y82 y82Var = (y82) this.c;
        bw5 bw5Var = new bw5(y82Var, (wqb) this.b, view, false, false, true);
        y82Var.I = bw5Var;
        return bw5Var;
    }

    public final void M(di8 di8Var) {
        RemoteCallbackList remoteCallbackList;
        dz6 dz6Var = (dz6) this.b;
        dz6Var.g = di8Var;
        synchronized (dz6Var.d) {
            int beginBroadcast = dz6Var.f.beginBroadcast() - 1;
            while (true) {
                remoteCallbackList = dz6Var.f;
                if (beginBroadcast < 0) {
                    break;
                }
                try {
                    ((dm5) remoteCallbackList.getBroadcastItem(beginBroadcast)).j(di8Var);
                } catch (RemoteException | SecurityException e2) {
                    rid.d("MediaSessionCompat", "Dead object in setPlaybackState.", e2);
                }
                beginBroadcast--;
            }
            remoteCallbackList.finishBroadcast();
        }
        MediaSession mediaSession = dz6Var.a;
        PlaybackState playbackState = di8Var.x;
        if (playbackState == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(di8Var.a, di8Var.b, di8Var.d, di8Var.n);
            builder.setBufferedPosition(di8Var.c);
            builder.setActions(di8Var.e);
            builder.setErrorMessage(di8Var.h);
            for (ci8 ci8Var : di8Var.r) {
                ci8Var.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(ci8Var.a, ci8Var.b, ci8Var.c);
                builder2.setExtras(ci8Var.d);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(di8Var.s);
            builder.setExtras(di8Var.w);
            playbackState = builder.build();
            di8Var.x = playbackState;
        }
        mediaSession.setPlaybackState(playbackState);
    }

    @Override
    public final void N() {
        y82 y82Var = (y82) this.c;
        y82Var.c0();
        y82Var.d0();
    }

    @Override
    public final v96 O(byte[] bArr) {
        byte[] bArr2;
        oz6 oz6Var = (oz6) this.c;
        if (oz6Var != null && (bArr2 = (byte[]) oz6Var.b) != null && Arrays.equals(bArr2, bArr)) {
            v96 v96Var = (v96) ((oz6) this.c).d;
            v96Var.getClass();
            return v96Var;
        }
        v96 O = ((xk0) this.b).O(bArr);
        this.c = new oz6(bArr, O);
        return O;
    }

    public final void P(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                long j = ((lz6) obj).b;
                if (hashSet.contains(Long.valueOf(j))) {
                    rid.d("MediaSessionCompat", ow6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j));
            }
        }
        dz6 dz6Var = (dz6) this.b;
        MediaSession mediaSession = dz6Var.a;
        dz6Var.h = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            lz6 lz6Var = (lz6) obj2;
            MediaSession.QueueItem queueItem = lz6Var.c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(lz6Var.a.a(), lz6Var.b);
                lz6Var.c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final y4c Q(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((rv9[]) this.c)[i2];
                }
                i2++;
            } else {
                rid.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new wp3();
            }
        }
    }

    @Override
    public final void R(el9 el9Var, View view) {
        y82 y82Var = (y82) this.c;
        bw5 bw5Var = new bw5(y82Var, (wqb) this.b, view, false, false, true);
        bw5Var.W = true;
        y82Var.I = ul9.c(bw5Var, y82Var.b.Z1, y82Var.getContext(), (wqb) this.b, el9Var, true);
    }

    public final void S() {
        BasePendingResult[] basePendingResultArr;
        boolean f2;
        Set set = (Set) this.b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.g.set(null);
            synchronized (basePendingResult.a) {
                if (((e25) basePendingResult.c.get()) == null || !basePendingResult.m) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz6.a(float):boolean");
    }

    @Override
    public final void b(cp9 cp9Var, String str) {
        y82 y82Var = (y82) this.c;
        ds2 ds2Var = y82Var.w;
        if (ds2Var == null) {
            wqb wqbVar = (wqb) this.b;
            ds2Var = new ds2(new t82(this, wqbVar, (byte) 0), wqbVar);
            y82Var.w = ds2Var;
        }
        ds2Var.x(cp9Var, str);
    }

    @Override
    public final void c() {
        ((xu3) this.c).b(((gv3) this.b).getText());
    }

    @Override
    public final p83 createDataSource() {
        return new yb3((Context) this.b, ((bj4) this.c).createDataSource());
    }

    @Override
    public final void d(int i) {
        ((y82) this.c).S(74, i);
    }

    @Override
    public final void dismiss() {
        ((mg3) this.c).dismiss();
    }

    @Override
    public final void f() {
        int i;
        y82 y82Var = (y82) this.c;
        hl9 hl9Var = y82Var.r;
        ml9 ml9Var = y82Var.s;
        if (ml9Var != null) {
            vk9 vk9Var = hl9Var.v3;
            if (vk9Var != null && vk9Var.w() && hl9Var.G4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (ml9Var.b0 == 2) {
                ml9Var.c0 = i;
            } else {
                ml9Var.g(i, true);
            }
            if (i != 0) {
                y82Var.b0();
            }
        }
        y82Var.e0();
    }

    @Override
    public final void g(t71 t71Var, c81 c81Var, boolean z) {
        mg3 mg3Var = (mg3) this.c;
        lg3 lg3Var = mg3Var.S1;
        if (c81Var != null) {
            ((d81) this.b).i(c81Var);
            mg3Var.Z1.e();
            d81 d81Var = mg3Var.b2;
            c55[] c55VarArr = mg3Var.W1;
            ai2[] ai2VarArr = mg3Var.X1;
            ai2 ai2Var = ai2VarArr[0];
            if (ai2Var != null) {
                c55 c55Var = c55VarArr[0];
                boolean z2 = d81Var.m;
                c55Var.b = z2;
                ai2Var.c(z2, true);
            }
            ai2 ai2Var2 = ai2VarArr[1];
            if (ai2Var2 != null) {
                c55 c55Var2 = c55VarArr[1];
                boolean z3 = d81Var.n;
                c55Var2.b = z3;
                ai2Var2.c(z3, true);
            }
            ai2 ai2Var3 = ai2VarArr[2];
            if (ai2Var3 != null) {
                c55 c55Var3 = c55VarArr[2];
                boolean z4 = d81Var.o;
                c55Var3.b = z4;
                ai2Var3.c(z4, true);
            }
            ai2 ai2Var4 = ai2VarArr[3];
            if (ai2Var4 != null) {
                c55 c55Var4 = c55VarArr[3];
                boolean z5 = d81Var.p;
                c55Var4.b = z5;
                ai2Var4.c(z5, true);
            }
            ai2 ai2Var5 = ai2VarArr[4];
            if (ai2Var5 != null) {
                c55 c55Var5 = c55VarArr[4];
                boolean z6 = d81Var.q;
                c55Var5.b = z6;
                ai2Var5.c(z6, true);
            }
            mg3Var.V1.a(lg3Var.d(), true);
            lg3Var.c(true);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final void i() {
        ml9 ml9Var = ((y82) this.c).s;
        if (ml9Var != null) {
            int i = ml9Var.b0;
            if (i == 2) {
                i = 0;
            }
            ml9Var.c0 = i;
            ml9Var.e(false, false);
            ml9Var.g(2, true);
        }
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final java.lang.Object j(defpackage.qn4 r7, defpackage.fy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz6.j(qn4, fy2):java.lang.Object");
    }

    @Override
    public final void k(vi9 vi9Var, boolean z) {
        ((y82) this.c).b.d1(vi9Var, z);
    }

    public final void l() {
        String str = (String) this.b;
        try {
            new File((File) ((je4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    public final void n(xa3 xa3Var) {
        synchronized (xa3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new k40(this, xa3Var, (byte) 0));
        }
    }

    @Override
    public final void o(boolean z, float f2) {
        ((TextView) this.b).setText("Alpha " + yl0.o1);
        yl0.o1 = f2;
        ((yl0) this.c).l1.K();
    }

    @Override
    public final void onContentChanged() {
        y82 y82Var = (y82) this.c;
        ml9 ml9Var = y82Var.s;
        if (ml9Var != null) {
            ml9Var.setSendLoading(y82Var.r.k3());
        }
        y82Var.Z(true);
        y82Var.d0();
        n82 n82Var = y82Var.Q;
        hm.r(n82Var);
        hm.d3(n82Var, 1000L);
    }

    public final ArrayList p() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.b;
        Class cls = (Class) ((rk6) this.c).b;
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
            arrayList2.add(new yr2(str2, (byte) 0));
        }
        return arrayList2;
    }

    public final zk7 q(int i, long j, boolean z) {
        tp9 tp9Var = (tp9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray C0 = tp9Var.C0(j, 0L);
        if (C0 != null) {
            obj = C0.get(j2);
        }
        zk7 zk7Var = (zk7) obj;
        if (zk7Var == null && z) {
            zk7 zk7Var2 = new zk7();
            tp9Var.J0(j, 0L, j2, zk7Var2);
            return zk7Var2;
        }
        return zk7Var;
    }

    public final h94 r(Object... objArr) {
        Constructor b;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        b = ((lb3) this.b).b();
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
            return (h94) b.newInstance(objArr);
        } catch (Exception e3) {
            et3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final void s(f9 f9Var) {
        nba nbaVar = (nba) this.b;
        ((ActionMode.Callback) nbaVar.a).onDestroyActionMode(nbaVar.p(f9Var));
        bq bqVar = (bq) this.c;
        if (bqVar.F != null) {
            bqVar.f.getDecorView().removeCallbacks(bqVar.G);
        }
        if (bqVar.E != null) {
            bmc bmcVar = bqVar.H;
            if (bmcVar != null) {
                bmcVar.b();
            }
            bmc a = lkc.a(bqVar.E);
            a.a(0.0f);
            bqVar.H = a;
            a.d(new rp(this, (byte) 2));
        }
        bqVar.y = null;
        ViewGroup viewGroup = bqVar.K;
        WeakHashMap weakHashMap = lkc.a;
        bkc.c(viewGroup);
        bqVar.w();
    }

    public final void t(long j, File file) {
        synchronized (((u30) this.c).c) {
            ((u30) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                try {
                    rk0 rk0Var = (rk0) this.c;
                    if (rk0Var == null) {
                        rk0Var = ((oz6) this.b).H();
                        this.c = rk0Var;
                    }
                    return rk0Var.toString();
                } catch (yo7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    @Override
    public final void u() {
        y82 y82Var = (y82) this.c;
        if (y82Var.getCurrentItemTop() != y82Var.J) {
            y82Var.b.I1(y82Var, 0);
        }
        y82Var.f0();
        y82Var.a0();
    }

    public final void w(wl2 wl2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!m(wl2Var, list).equals(m((wl2) this.c, list))) {
                    throw null;
                }
            } else {
                xjc.d();
                return;
            }
        }
        this.c = wl2Var;
    }

    @Override
    public final void y(ml0 ml0Var) {
        y82 y82Var = (y82) this.c;
        o22 o22Var = y82Var.b;
        e eVar = o22Var.Z1;
        if (eVar != null && ml0Var != null && (ml0Var.b instanceof TL_iv.pageBlockMap) && hm.H1(eVar)) {
            o22 o22Var2 = new o22(y82Var.getContext(), o22Var.Z1, false, false, false, null);
            o22Var2.W3 = new Object();
            o22Var2.J1 = true;
            o22Var2.u3.setVisibility(8);
            o22Var2.t4 = new jf(y82Var, ml0Var, o22Var2, (byte) 26);
            o22Var2.a1();
            o22Var2.show();
        }
    }

    @Override
    public final void z(int i) {
        y82 y82Var = (y82) this.c;
        y82Var.b.I1(y82Var, i);
        y82Var.f0();
        y82Var.a0();
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void x() {
    }

    public nz6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public nz6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public nz6(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new tp9((byte) 11);
                this.c = new SparseIntArray();
                return;
            case 13:
                return;
            case 25:
                this.b = new HashMap();
                this.c = wl2.b;
                return;
            default:
                this.b = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.c = new kad(this);
                return;
        }
    }

    public nz6(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 20:
                bj4 bj4Var = new bj4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = bj4Var;
                return;
            default:
                this.b = context;
                this.c = new lc((byte) 1);
                return;
        }
    }

    public nz6(String str) {
        this.a = (byte) 26;
        this.c = null;
        this.b = str;
    }

    public nz6(Handler handler, o40 o40Var) {
        this.a = (byte) 6;
        if (o40Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = o40Var;
    }

    public nz6(EditText editText) {
        this.a = (byte) 24;
        this.b = editText;
        g04 g04Var = new g04(editText);
        this.c = g04Var;
        editText.addTextChangedListener(g04Var);
        if (qy3.b == null) {
            synchronized (qy3.a) {
                if (qy3.b == null) {
                    ?? factory = new Editable.Factory();
                    try {
                        qy3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, qy3.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    qy3.b = factory;
                }
            }
        }
        editText.setEditableFactory(qy3.b);
    }

    public nz6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public nz6(lb3 lb3Var) {
        this.a = (byte) 21;
        this.b = lb3Var;
        this.c = new AtomicBoolean(false);
    }
}
