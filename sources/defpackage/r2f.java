package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class r2f implements a38 {
    public static final kv3 e = new kv3("wallpaperMaskQueue", true);
    public static final r2f[] f = new r2f[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public r2f(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(q2f q2fVar, f2f f2fVar) {
        ru5 ru5Var = q2fVar.a;
        ArrayList arrayList = q2fVar.d;
        String a = ru5Var.a();
        HashMap hashMap = this.d;
        if (f2fVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qhe) arrayList.get(i)).a(f2fVar);
        }
    }

    public final void c(q2f q2fVar) {
        int i = this.a;
        hk4.I(i);
        File M = hk4.M(q2fVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new yle(this, q2fVar, M, (byte) 21));
            return;
        }
        String t = hk4.t(null, q2fVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            e38.f(i).a(this, e38.a2);
            e38.f(i).a(this, e38.b2);
        }
        hashMap.put(t, q2fVar);
        hk4 I = hk4.I(i);
        oz5 b = oz5.b(q2fVar.e);
        Object obj = q2fVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, qhe qheVar) {
        ru5 c = ru5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            qheVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        q2f q2fVar = (q2f) hashMap.get(a);
        if (q2fVar != null) {
            q2fVar.d.add(qheVar);
            return;
        }
        q2f q2fVar2 = new q2f(c, str);
        if (z) {
            str2 = str;
        }
        q2fVar2.c = str2;
        q2fVar2.e = document;
        q2fVar2.f = obj;
        q2fVar2.d.add(qheVar);
        hashMap.put(a, q2fVar2);
        e.postRunnable(new ose(this, str, c, q2fVar2, (byte) 8));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.b2;
        int i4 = e38.a2;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            q2f q2fVar = (q2f) hashMap.remove((String) objArr[0]);
            if (q2fVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                e38.f(i2).n(this, i4);
                e38.f(i2).n(this, i3);
            }
            if (i == i4) {
                hk4.I(i2);
                e.postRunnable(new yle(this, q2fVar, hk4.M(q2fVar.e, null, true, true), (byte) 21));
                return;
            }
            e(q2fVar);
        }
    }

    public final void e(q2f q2fVar) {
        String str;
        boolean z = q2fVar.g;
        String str2 = q2fVar.b;
        if (!z && str2.equals(q2fVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                q2fVar.g = true;
                ?? tLMethod = new TLMethod();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                tLMethod.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ase(this, q2fVar, (byte) 3));
                return;
            }
        }
        a(q2fVar, null);
    }
}
