package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.media.MediaExtractor;
import android.os.Parcel;
import android.os.PowerManager;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.WindowInsetsAnimation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.xml.sax.Attributes;
public final class ck9 implements p22, m59, l59, SuccessContinuation, xfb, c08, OnCompleteListener, xh9, pag, obg {
    public final byte a;
    public Object b;
    public Object c;

    public ck9(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 9;
        this.c = attributes;
        String k = mob.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new kob(k));
            return;
        }
        String k2 = mob.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                kob kobVar = (kob) hashMap.get(str.trim());
                if (kobVar != null) {
                    ((ArrayList) this.b).add(kobVar);
                }
            }
        }
    }

    public static ck9 i(char c) {
        return new ck9(new q19(new rl1(c, (byte) 0), (byte) 16));
    }

    public static String s(ck9 ck9Var) {
        List<String> list = (List) ck9Var.c;
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) ck9Var.b;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (upperCase.matches("[A-F0-9]+")) {
                sb.append("/");
                sb.append(upperCase);
            } else {
                ji6.l("Invalid application ID: ".concat(str));
                return null;
            }
        }
        if (list != null) {
            if (!list.isEmpty()) {
                if (str == null) {
                    sb.append("/");
                }
                sb.append("/");
                boolean z = true;
                for (String str2 : list) {
                    gf1.b(str2);
                    if (!z) {
                        sb.append(",");
                    }
                    if (!gf1.a.matcher(str2).matches()) {
                        StringBuilder sb2 = new StringBuilder(str2.length());
                        for (int i = 0; i < str2.length(); i++) {
                            char charAt = str2.charAt(i);
                            if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && ((charAt < '0' || charAt > '9') && charAt != '_' && charAt != '-' && charAt != '.' && charAt != ':'))) {
                                sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                            } else {
                                sb2.append(charAt);
                            }
                        }
                        str2 = sb2.toString();
                    }
                    sb.append(str2);
                    z = false;
                }
            } else {
                ji6.l("Must specify at least one namespace");
                return null;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    @Override
    public final String C() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override
    public final boolean K1() {
        return false;
    }

    @Override
    public final void V(String str, long j, int i, czf czfVar, long j2, long j3) {
        int i2;
        hbg hbgVar = (hbg) this.c;
        if (((obg) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(hbgVar.i)};
                el6 el6Var = hbgVar.a;
                Log.w(el6Var.a, el6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((ai9) hbgVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((zh9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((obg) this.b).V(str, j, i2, czfVar, j2, j3);
        }
    }

    public final void a(int i, int i2, int i3) {
        i11[] i11VarArr = (i11[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        i11VarArr[i] = obj;
        obj.c = i2;
        obj.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            obj.a = j;
            obj.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        a(i4, i2, i5);
        int i6 = i4 + 1;
        a(i6, i2 + i5, i3 - i5);
        i11 i11Var = i11VarArr[i];
        i11 i11Var2 = i11VarArr[i4];
        i11Var2.getClass();
        i11 i11Var3 = i11VarArr[i6];
        i11Var3.getClass();
        i11Var.getClass();
        i11Var.a = Math.max(i11Var2.a, i11Var3.a);
        i11VarArr[i].b = Math.min(i11VarArr[i4].b, i11VarArr[i6].b);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        int i;
        switch (this.a) {
            case 18:
                j5g j5gVar = new j5g((hf4) this.b, (TaskCompletionSource) obj2, (byte) 1);
                a5g a5gVar = (a5g) ((z5g) obj).k();
                Parcel c = a5gVar.c();
                o4g.c(c, j5gVar);
                o4g.b(c, (rp) this.c);
                c.writeStrongBinder(null);
                a5gVar.d(c, 2);
                return;
            default:
                hf4 hf4Var = (hf4) this.b;
                fpg fpgVar = (fpg) obj;
                z0h z0hVar = new z0h(hf4Var, (TaskCompletionSource) obj2);
                Context context = hf4Var.a;
                try {
                    i = a1g.a(context).a(0, context.getPackageName()).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    i = 0;
                }
                ch9 ch9Var = (ch9) this.c;
                ch9Var.f = i;
                gvg gvgVar = (gvg) fpgVar.k();
                up upVar = new up(new yr2(-1, -1, 0, true), true);
                upVar.c = false;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
                int i2 = rig.a;
                obtain.writeStrongBinder(z0hVar);
                obtain.writeInt(1);
                ch9Var.writeToParcel(obtain, 0);
                obtain.writeInt(1);
                upVar.writeToParcel(obtain, 0);
                Parcel obtain2 = Parcel.obtain();
                try {
                    gvgVar.a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    obtain.recycle();
                    obtain2.recycle();
                }
        }
    }

    public final void b(i11 i11Var, int i) {
        i11Var.e = Integer.valueOf(i);
        int i2 = i11Var.c;
        long j = i;
        i11Var.a = j;
        i11Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final View c(int i, int i2, int i3, int i4) {
        int i5;
        r22 r22Var = (r22) this.c;
        rdf rdfVar = (rdf) this.b;
        int E = rdfVar.E();
        int L = rdfVar.L();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View R = rdfVar.R(i);
            int j = rdfVar.j(R);
            int b0 = rdfVar.b0(R);
            r22Var.b = E;
            r22Var.c = L;
            r22Var.d = j;
            r22Var.e = b0;
            if (i3 != 0) {
                r22Var.a = i3;
                if (r22Var.a()) {
                    return R;
                }
            }
            if (i4 != 0) {
                r22Var.a = i4;
                if (r22Var.a()) {
                    view = R;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override
    public final boolean d() {
        return false;
    }

    public final String e(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((kob) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return mob.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final java.lang.Integer f(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck9.f(java.lang.String):java.lang.Integer");
    }

    public final int g() {
        return ((g1f) this.c).s.w;
    }

    @Override
    public final Closeable g0(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 2:
                ?? obj = new Object();
                egi egiVar = new egi((byte) 29);
                l2a l2aVar = (l2a) ((w33) this.b).mo6get();
                return new h0a(obj, egiVar, ub0.f, l2aVar, (m59) this.c);
            default:
                return new fia((tme) ((l59) this.b).mo6get(), (j8f) ((l59) this.c).mo6get());
        }
    }

    public final boolean h(View view) {
        r22 r22Var = (r22) this.c;
        rdf rdfVar = (rdf) this.b;
        int E = rdfVar.E();
        int L = rdfVar.L();
        int j = rdfVar.j(view);
        int b0 = rdfVar.b0(view);
        r22Var.b = E;
        r22Var.c = L;
        r22Var.d = j;
        r22Var.e = b0;
        r22Var.a = 24579;
        return r22Var.a();
    }

    public final void j(int i) {
        i11[] i11VarArr = (i11[]) this.b;
        i11 i11Var = i11VarArr[i];
        Integer num = (Integer) i11Var.e;
        if (num != null) {
            int i2 = i << 1;
            b(i11VarArr[i2], num.intValue());
            b(i11VarArr[i2 + 1], ((Integer) i11Var.e).intValue());
            i11Var.e = null;
        }
    }

    @Override
    public final void k(o1 o1Var) {
        yv7.f(((xo9) this.c).getCurrentAccount()).d(o1Var);
    }

    public final long l(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MIN_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 > j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return m(1, i, i2);
    }

    public final long m(int i, int i2, int i3) {
        i11 i11Var = ((i11[]) this.b)[i];
        Integer num = (Integer) i11Var.e;
        if (num != null) {
            int i4 = i11Var.c;
            int i5 = i11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = i11Var.c;
        int i7 = i11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return i11Var.a;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            j(i);
            int i8 = i << 1;
            return Math.max(m(i8, i2, i3), m(i8 + 1, i2, i3));
        }
        return 0L;
    }

    public final long n(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MAX_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 < j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return o(1, i, i2);
    }

    public final long o(int i, int i2, int i3) {
        i11 i11Var = ((i11[]) this.b)[i];
        Integer num = (Integer) i11Var.e;
        if (num != null) {
            int i4 = i11Var.c;
            int i5 = i11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = i11Var.c;
        int i7 = i11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return i11Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            j(i);
            int i8 = i << 1;
            return Math.min(o(i8, i2, i3), o(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 16:
                r1g r1gVar = (r1g) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (r1gVar.f) {
                    r1gVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((cj9) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    public final void p(boolean z) {
        g1f g1fVar = (g1f) this.c;
        qx qxVar = g1fVar.n;
        if (z) {
            of9 adapter = qxVar.getAdapter();
            zcb zcbVar = g1fVar.w;
            if (adapter != zcbVar) {
                qxVar.setAdapter(zcbVar);
            } else {
                return;
            }
        } else {
            of9 adapter2 = qxVar.getAdapter();
            f1f f1fVar = g1fVar.s;
            if (adapter2 != f1fVar) {
                qxVar.setAdapter(f1fVar);
            } else {
                return;
            }
        }
        if (qxVar.getAdapter().b() > 0) {
            g1fVar.r.h1(0, nm.M(58.0f) + (-qxVar.getPaddingTop()) + g1fVar.I, false);
        }
    }

    public final List q(CharSequence charSequence) {
        charSequence.getClass();
        ixa ixaVar = new ixa((q19) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (ixaVar.hasNext()) {
            arrayList.add((String) ixaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        dff dffVar = (dff) this.c;
        g0g i = fef.i(view, g0gVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = dffVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            g0g b = fef.b(dffVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final synchronized void r(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    cdg.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    cdg.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                }
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.c = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        xo9 xo9Var = (xo9) this.c;
        v22 v22Var = (v22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            mq9 mq9Var = xo9Var.T;
            nm0 nm0Var = mq9Var.m4;
            mq9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof uu6) {
                    mq9 mq9Var2 = xo9Var.T;
                    if (nm0Var != null) {
                        mq9Var2.Y1(nm0Var, (uu6) obj);
                    } else {
                        mq9Var2.j2((uu6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        xo9Var.T.m4 = null;
        v22Var.V(true);
    }

    @Override
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        Void r9 = (Void) obj;
        wd1 wd1Var = (wd1) this.c;
        JSONObject jSONObject = (JSONObject) ((d23) ((w37) this.b).d).a.submit(new sl(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            nja j0 = ((p77) wd1Var.d).j0(jSONObject);
            yu9 yu9Var = (yu9) wd1Var.e;
            long j = j0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) yu9Var.b);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        ep2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    ep2.b(closeable, "Failed to close settings writer.");
                    wd1.f("Loaded settings: ", jSONObject);
                    String str = ((hka) wd1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) wd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) wd1Var.g).set(j0);
                    ((TaskCompletionSource) ((AtomicReference) wd1Var.h).get()).trySetResult(j0);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                ep2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            ep2.b(closeable, "Failed to close settings writer.");
            wd1.f("Loaded settings: ", jSONObject);
            String str2 = ((hka) wd1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) wd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) wd1Var.g).set(j0);
            ((TaskCompletionSource) ((AtomicReference) wd1Var.h).get()).trySetResult(j0);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 15:
                return "Bounds{lower=" + ((dx5) this.b) + " upper=" + ((dx5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final void v(String str, long j, long j2, long j3) {
        obg obgVar = (obg) this.b;
        if (obgVar != null) {
            obgVar.v(str, j, j2, j3);
        }
    }

    @Override
    public final Object zzp() {
        Map map;
        p8g p8gVar = (p8g) this.b;
        b8g b8gVar = (b8g) this.c;
        b8gVar.getClass();
        boolean z = false;
        if (p8g.e()) {
            z = ((Boolean) p8g.c(new gx5("gms:phenotype:phenotype_flag:debug_disable_caching", false))).booleanValue();
        }
        if (z) {
            map = b8gVar.a();
        } else {
            map = b8gVar.e;
        }
        if (map == null) {
            synchronized (b8gVar.d) {
                Map map2 = b8gVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = b8gVar.a();
                    b8gVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(p8gVar.b);
    }

    @Override
    public final void B0() {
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

    public ck9(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public ck9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ck9(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ck9(String str, List list) {
        this.a = (byte) 29;
        this.b = str;
        this.c = list;
    }

    public ck9(cj9 cj9Var, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 19;
        this.b = taskCompletionSource;
        Objects.requireNonNull(cj9Var);
        this.c = cj9Var;
    }

    public ck9(avf avfVar) {
        this.a = (byte) 27;
        this.b = avfVar == null ? null : avfVar.b;
    }

    public ck9(long[] jArr) {
        this.a = (byte) 3;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new i11[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            a(1, 0, jArr.length);
        }
    }

    public ck9(ExecutorService executorService) {
        this.a = (byte) 0;
        this.c = new wta(0);
        this.b = executorService;
    }

    public ck9(q19 q19Var) {
        this.a = (byte) 6;
        ol1 ol1Var = ol1.f;
        this.c = q19Var;
        this.b = ol1Var;
    }

    public ck9(rdf rdfVar) {
        this.a = (byte) 11;
        this.b = rdfVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public ck9(byte b) {
        this.a = b;
        switch (b) {
            case 24:
                this.b = new ConcurrentHashMap(16, 0.75f, 10);
                this.c = new ReferenceQueue();
                return;
            default:
                this.b = new Object();
                return;
        }
    }

    public ck9(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 15;
        this.b = pzf.f(bounds);
        this.c = pzf.e(bounds);
    }

    public ck9(dff dffVar) {
        this.a = (byte) 12;
        this.c = dffVar;
        this.b = new Rect();
    }

    public ck9(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
