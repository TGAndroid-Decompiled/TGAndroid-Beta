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
public final class g4d implements nu7 {
    public static final dr3 e = new dr3("wallpaperMaskQueue", true);
    public static final g4d[] f = new g4d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public g4d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(f4d f4dVar, u3d u3dVar) {
        bo5 bo5Var = f4dVar.a;
        ArrayList arrayList = f4dVar.d;
        String a = bo5Var.a();
        HashMap hashMap = this.d;
        if (u3dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((xkc) arrayList.get(i)).a(u3dVar);
        }
    }

    public final void c(f4d f4dVar) {
        int i = this.a;
        gf4.H(i);
        File L = gf4.L(f4dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new nyc(this, f4dVar, L, (byte) 8));
            return;
        }
        String s = gf4.s(null, f4dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            ru7.f(i).a(this, ru7.a2);
            ru7.f(i).a(this, ru7.b2);
        }
        hashMap.put(s, f4dVar);
        gf4 H = gf4.H(i);
        vs5 b = vs5.b(f4dVar.e);
        Object obj = f4dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, xkc xkcVar) {
        bo5 c = bo5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            xkcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        f4d f4dVar = (f4d) hashMap.get(a);
        if (f4dVar != null) {
            f4dVar.d.add(xkcVar);
            return;
        }
        f4d f4dVar2 = new f4d(c, str);
        if (z) {
            str2 = str;
        }
        f4dVar2.c = str2;
        f4dVar2.e = document;
        f4dVar2.f = obj;
        f4dVar2.d.add(xkcVar);
        hashMap.put(a, f4dVar2);
        e.postRunnable(new uxc(this, str, c, f4dVar2, (byte) 5));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.b2;
        int i4 = ru7.a2;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            f4d f4dVar = (f4d) hashMap.remove((String) objArr[0]);
            if (f4dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                ru7.f(i2).n(this, i4);
                ru7.f(i2).n(this, i3);
            }
            if (i == i4) {
                gf4.H(i2);
                e.postRunnable(new nyc(this, f4dVar, gf4.L(f4dVar.e, null, true, true), (byte) 8));
                return;
            }
            e(f4dVar);
        }
    }

    public final void e(f4d f4dVar) {
        String str;
        boolean z = f4dVar.g;
        String str2 = f4dVar.b;
        if (!z && str2.equals(f4dVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                f4dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new g1b(this, f4dVar, (byte) 26));
                return;
            }
        }
        a(f4dVar, null);
    }
}
