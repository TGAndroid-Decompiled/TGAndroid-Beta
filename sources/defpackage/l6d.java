package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class l6d implements ov7 {
    public static final ur3 e = new ur3("wallpaperMaskQueue", true);
    public static final l6d[] f = new l6d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public l6d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(k6d k6dVar, z5d z5dVar) {
        zo5 zo5Var = k6dVar.a;
        ArrayList arrayList = k6dVar.d;
        String a = zo5Var.a();
        HashMap hashMap = this.d;
        if (z5dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zmc) arrayList.get(i)).a(z5dVar);
        }
    }

    public final void c(k6d k6dVar) {
        int i = this.a;
        xf4.H(i);
        File L = xf4.L(k6dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new d0d(this, k6dVar, L, (byte) 10));
            return;
        }
        String s = xf4.s(null, k6dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            sv7.f(i).a(this, sv7.a2);
            sv7.f(i).a(this, sv7.b2);
        }
        hashMap.put(s, k6dVar);
        xf4 H = xf4.H(i);
        tt5 b = tt5.b(k6dVar.e);
        Object obj = k6dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, zmc zmcVar) {
        zo5 c = zo5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            zmcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        k6d k6dVar = (k6d) hashMap.get(a);
        if (k6dVar != null) {
            k6dVar.d.add(zmcVar);
            return;
        }
        k6d k6dVar2 = new k6d(c, str);
        if (z) {
            str2 = str;
        }
        k6dVar2.c = str2;
        k6dVar2.e = document;
        k6dVar2.f = obj;
        k6dVar2.d.add(zmcVar);
        hashMap.put(a, k6dVar2);
        e.postRunnable(new xzc(this, str, c, k6dVar2, (byte) 6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.b2;
        int i4 = sv7.a2;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            k6d k6dVar = (k6d) hashMap.remove((String) objArr[0]);
            if (k6dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                sv7.f(i2).n(this, i4);
                sv7.f(i2).n(this, i3);
            }
            if (i == i4) {
                xf4.H(i2);
                e.postRunnable(new d0d(this, k6dVar, xf4.L(k6dVar.e, null, true, true), (byte) 10));
                return;
            }
            e(k6dVar);
        }
    }

    public final void e(k6d k6dVar) {
        String str;
        boolean z = k6dVar.g;
        String str2 = k6dVar.b;
        if (!z && str2.equals(k6dVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                k6dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new u2b(this, k6dVar, (byte) 26));
                return;
            }
        }
        a(k6dVar, null);
    }
}
