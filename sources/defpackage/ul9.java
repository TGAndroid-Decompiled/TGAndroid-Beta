package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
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
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.xml.sax.Attributes;
public final class ul9 implements q22, e79, d79, SuccessContinuation, rhb, t18, OnCompleteListener, pj9, jeg, ifg, dbg {
    public final byte a;
    public Object b;
    public Object c;

    public ul9(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 9;
        this.c = attributes;
        String k = uqb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new sqb(k));
            return;
        }
        String k2 = uqb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                sqb sqbVar = (sqb) hashMap.get(str.trim());
                if (sqbVar != null) {
                    ((ArrayList) this.b).add(sqbVar);
                }
            }
        }
    }

    public static ul9 j(char c) {
        return new ul9(new h39(new sl1(c, (byte) 0), (byte) 16));
    }

    @Override
    public final boolean L1() {
        return false;
    }

    @Override
    public final Closeable T(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a(Bitmap bitmap) {
        i2i i2iVar = (i2i) this.b;
        i2iVar.b = bitmap;
        xai xaiVar = (xai) this.c;
        xaiVar.l = i2iVar;
        xaiVar.b();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        d9g d9gVar = new d9g((if4) this.b, (TaskCompletionSource) obj2, (byte) 1);
        u8g u8gVar = (u8g) ((t9g) obj).k();
        Parcel c = u8gVar.c();
        i8g.c(c, d9gVar);
        i8g.b(c, (rp) this.c);
        c.writeStrongBinder(null);
        u8gVar.d(c, 2);
    }

    public final void b(int i, int i2, int i3) {
        j11[] j11VarArr = (j11[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        j11VarArr[i] = obj;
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
        b(i4, i2, i5);
        int i6 = i4 + 1;
        b(i6, i2 + i5, i3 - i5);
        j11 j11Var = j11VarArr[i];
        j11 j11Var2 = j11VarArr[i4];
        j11Var2.getClass();
        j11 j11Var3 = j11VarArr[i6];
        j11Var3.getClass();
        j11Var.getClass();
        j11Var.a = Math.max(j11Var2.a, j11Var3.a);
        j11VarArr[i].b = Math.min(j11VarArr[i4].b, j11VarArr[i6].b);
    }

    public final void c(j11 j11Var, int i) {
        j11Var.e = Integer.valueOf(i);
        int i2 = j11Var.c;
        long j = i;
        j11Var.a = j;
        j11Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override
    public final boolean d() {
        return false;
    }

    public final View e(int i, int i2, int i3, int i4) {
        int i5;
        s22 s22Var = (s22) this.c;
        ohf ohfVar = (ohf) this.b;
        int E = ohfVar.E();
        int L = ohfVar.L();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View R = ohfVar.R(i);
            int j = ohfVar.j(R);
            int a0 = ohfVar.a0(R);
            s22Var.b = E;
            s22Var.c = L;
            s22Var.d = j;
            s22Var.e = a0;
            if (i3 != 0) {
                s22Var.a = i3;
                if (s22Var.a()) {
                    return R;
                }
            }
            if (i4 != 0) {
                s22Var.a = i4;
                if (s22Var.a()) {
                    view = R;
                }
            }
            i += i5;
        }
        return view;
    }

    public final String f(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((sqb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return uqb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    public final java.lang.Integer g(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul9.g(java.lang.String):java.lang.Integer");
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 2:
                ?? obj = new Object();
                yji yjiVar = new yji((byte) 29);
                g4a g4aVar = (g4a) ((x33) this.b).mo6get();
                return new a2a(obj, yjiVar, ub0.f, g4aVar, (e79) this.c);
            default:
                return new zja((upe) ((d79) this.b).mo6get(), (acf) ((d79) this.c).mo6get());
        }
    }

    public final int h() {
        return ((y4f) this.c).s.w;
    }

    public final boolean i(View view) {
        s22 s22Var = (s22) this.c;
        ohf ohfVar = (ohf) this.b;
        int E = ohfVar.E();
        int L = ohfVar.L();
        int j = ohfVar.j(view);
        int a0 = ohfVar.a0(view);
        s22Var.b = E;
        s22Var.c = L;
        s22Var.d = j;
        s22Var.e = a0;
        s22Var.a = 24579;
        return s22Var.a();
    }

    @Override
    public final void i0(String str, long j, int i, w2g w2gVar, long j2, long j3) {
        int i2;
        bfg bfgVar = (bfg) this.c;
        if (((ifg) this.b) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(bfgVar.i)};
                zl6 zl6Var = bfgVar.a;
                Log.w(zl6Var.a, zl6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((sj9) bfgVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((rj9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((ifg) this.b).i0(str, j, i2, w2gVar, j2, j3);
        }
    }

    @Override
    public final void k(o1 o1Var) {
        ex7.f(((qq9) this.c).getCurrentAccount()).d(o1Var);
    }

    public final void l(int i) {
        j11[] j11VarArr = (j11[]) this.b;
        j11 j11Var = j11VarArr[i];
        Integer num = (Integer) j11Var.e;
        if (num != null) {
            int i2 = i << 1;
            c(j11VarArr[i2], num.intValue());
            c(j11VarArr[i2 + 1], ((Integer) j11Var.e).intValue());
            j11Var.e = null;
        }
    }

    @Override
    public final String m() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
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
        return o(1, i, i2);
    }

    public final long o(int i, int i2, int i3) {
        j11 j11Var = ((j11[]) this.b)[i];
        Integer num = (Integer) j11Var.e;
        if (num != null) {
            int i4 = j11Var.c;
            int i5 = j11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = j11Var.c;
        int i7 = j11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return j11Var.a;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            l(i);
            int i8 = i << 1;
            return Math.max(o(i8, i2, i3), o(i8 + 1, i2, i3));
        }
        return 0L;
    }

    @Override
    public final void onComplete(Task task) {
        switch (this.a) {
            case 16:
                l5g l5gVar = (l5g) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (l5gVar.f) {
                    l5gVar.e.remove(taskCompletionSource);
                }
                return;
            default:
                ((Map) ((uk9) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    public final long p(int i, int i2) {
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
        return q(1, i, i2);
    }

    public final long q(int i, int i2, int i3) {
        j11 j11Var = ((j11[]) this.b)[i];
        Integer num = (Integer) j11Var.e;
        if (num != null) {
            int i4 = j11Var.c;
            int i5 = j11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = j11Var.c;
        int i7 = j11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return j11Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            l(i);
            int i8 = i << 1;
            return Math.min(q(i8, i2, i3), q(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    public final void r(boolean z) {
        y4f y4fVar = (y4f) this.c;
        qx qxVar = y4fVar.n;
        if (z) {
            gh9 adapter = qxVar.getAdapter();
            seb sebVar = y4fVar.w;
            if (adapter != sebVar) {
                qxVar.setAdapter(sebVar);
            } else {
                return;
            }
        } else {
            gh9 adapter2 = qxVar.getAdapter();
            x4f x4fVar = y4fVar.s;
            if (adapter2 != x4fVar) {
                qxVar.setAdapter(x4fVar);
            } else {
                return;
            }
        }
        if (qxVar.getAdapter().b() > 0) {
            y4fVar.r.h1(0, nm.M(58.0f) + (-qxVar.getPaddingTop()) + y4fVar.I, false);
        }
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        qq9 qq9Var = (qq9) this.c;
        w22 w22Var = (w22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            fs9 fs9Var = qq9Var.T;
            nm0 nm0Var = fs9Var.m4;
            fs9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (obj instanceof bw6) {
                    fs9 fs9Var2 = qq9Var.T;
                    if (nm0Var != null) {
                        fs9Var2.Y1(nm0Var, (bw6) obj);
                    } else {
                        fs9Var2.j2((bw6) obj);
                    }
                } else {
                    i4++;
                }
            }
        }
        qq9Var.T.m4 = null;
        w22Var.W(true);
    }

    public final List s(CharSequence charSequence) {
        charSequence.getClass();
        dza dzaVar = new dza((h39) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (dzaVar.hasNext()) {
            arrayList.add((String) dzaVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final synchronized void t(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    tgg.g("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    tgg.g("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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
    public final Task then(Object obj) {
        FileWriter fileWriter;
        Void r9 = (Void) obj;
        w89 w89Var = (w89) this.c;
        JSONObject jSONObject = (JSONObject) ((e23) ((d57) this.b).d).a.submit(new sl(this, (byte) 3)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            ila h0 = ((v87) w89Var.d).h0(jSONObject);
            sw9 sw9Var = (sw9) w89Var.e;
            long j = h0.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter((File) sw9Var.b);
                try {
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                        fp2.b(fileWriter, "Failed to close settings writer.");
                        w89.e("Loaded settings: ", jSONObject);
                        String str = ((cma) w89Var.c).f;
                        SharedPreferences.Editor edit = ((Context) w89Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                        edit.putString("existing_instance_identifier", str);
                        edit.apply();
                        w89Var.a.set(h0);
                        ((TaskCompletionSource) ((AtomicReference) w89Var.h).get()).trySetResult(h0);
                        return Tasks.forResult(null);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileWriter2 = fileWriter;
                    fp2.b(fileWriter2, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileWriter = null;
            } catch (Throwable th2) {
                th = th2;
                fp2.b(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
            fp2.b(fileWriter, "Failed to close settings writer.");
            w89.e("Loaded settings: ", jSONObject);
            String str2 = ((cma) w89Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) w89Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            w89Var.a.set(h0);
            ((TaskCompletionSource) ((AtomicReference) w89Var.h).get()).trySetResult(h0);
        }
        return Tasks.forResult(null);
    }

    public final String toString() {
        switch (this.a) {
            case 15:
                return "Bounds{lower=" + ((ex5) this.b) + " upper=" + ((ex5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    @Override
    public final void v(String str, long j, long j2, long j3) {
        ifg ifgVar = (ifg) this.b;
        if (ifgVar != null) {
            ifgVar.v(str, j, j2, j3);
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        ajf ajfVar = (ajf) this.c;
        b4g i = cif.i(view, b4gVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = ajfVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            b4g b = cif.b(ajfVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override
    public final Object zzp() {
        Map map;
        jcg jcgVar = (jcg) this.b;
        vbg vbgVar = (vbg) this.c;
        vbgVar.getClass();
        boolean z = false;
        if (jcg.e()) {
            z = ((Boolean) jcg.c(new hx5("gms:phenotype:phenotype_flag:debug_disable_caching", false))).booleanValue();
        }
        if (z) {
            map = vbgVar.a();
        } else {
            map = vbgVar.e;
        }
        if (map == null) {
            synchronized (vbgVar.d) {
                Map map2 = vbgVar.e;
                map = map2;
                if (map2 == null) {
                    HashMap a = vbgVar.a();
                    vbgVar.e = a;
                    map = a;
                }
            }
        }
        if (map == null) {
            map = Collections.EMPTY_MAP;
        }
        return (String) map.get(jcgVar.b);
    }

    @Override
    public final void B0() {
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

    public ul9(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    public ul9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ul9(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ul9(uk9 uk9Var, TaskCompletionSource taskCompletionSource) {
        this.a = (byte) 19;
        this.b = taskCompletionSource;
        Objects.requireNonNull(uk9Var);
        this.c = uk9Var;
    }

    public ul9(sbg sbgVar) {
        this.a = (byte) 28;
        this.c = new Object();
        this.b = sbgVar;
        d8i.k();
    }

    public ul9(long[] jArr) {
        this.a = (byte) 3;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new j11[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            b(1, 0, jArr.length);
        }
    }

    public ul9(ExecutorService executorService) {
        this.a = (byte) 0;
        this.c = new qva(0);
        this.b = executorService;
    }

    public ul9(h39 h39Var) {
        this.a = (byte) 6;
        pl1 pl1Var = pl1.f;
        this.c = h39Var;
        this.b = pl1Var;
    }

    public ul9(ohf ohfVar) {
        this.a = (byte) 11;
        this.b = ohfVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public ul9(byte b) {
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

    public ul9(WindowInsetsAnimation.Bounds bounds) {
        this.a = (byte) 15;
        this.b = k3g.f(bounds);
        this.c = k3g.e(bounds);
    }

    public ul9(ajf ajfVar) {
        this.a = (byte) 12;
        this.c = ajfVar;
        this.b = new Rect();
    }

    public ul9(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
