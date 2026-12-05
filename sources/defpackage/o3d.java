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
public final class o3d implements nt7 {
    public static final wq3 e = new wq3("wallpaperMaskQueue", true);
    public static final o3d[] f = new o3d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public o3d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(n3d n3dVar, c3d c3dVar) {
        sm5 sm5Var = n3dVar.a;
        ArrayList arrayList = n3dVar.d;
        String a = sm5Var.a();
        HashMap hashMap = this.d;
        if (c3dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((fkc) arrayList.get(i)).a(c3dVar);
        }
    }

    public final void c(n3d n3dVar) {
        int i = this.a;
        ze4.H(i);
        File L = ze4.L(n3dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new tyc(this, n3dVar, L, (byte) 7));
            return;
        }
        String s = ze4.s(null, n3dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            rt7.f(i).a(this, rt7.a2);
            rt7.f(i).a(this, rt7.b2);
        }
        hashMap.put(s, n3dVar);
        ze4 H = ze4.H(i);
        lr5 b = lr5.b(n3dVar.e);
        Object obj = n3dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, fkc fkcVar) {
        sm5 c = sm5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            fkcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        n3d n3dVar = (n3d) hashMap.get(a);
        if (n3dVar != null) {
            n3dVar.d.add(fkcVar);
            return;
        }
        n3d n3dVar2 = new n3d(c, str);
        if (z) {
            str2 = str;
        }
        n3dVar2.c = str2;
        n3dVar2.e = document;
        n3dVar2.f = obj;
        n3dVar2.d.add(fkcVar);
        hashMap.put(a, n3dVar2);
        e.postRunnable(new cxc(this, str, c, n3dVar2, (byte) 6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.b2;
        int i4 = rt7.a2;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            n3d n3dVar = (n3d) hashMap.remove((String) objArr[0]);
            if (n3dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                rt7.f(i2).n(this, i4);
                rt7.f(i2).n(this, i3);
            }
            if (i == i4) {
                ze4.H(i2);
                e.postRunnable(new tyc(this, n3dVar, ze4.L(n3dVar.e, null, true, true), (byte) 7));
                return;
            }
            e(n3dVar);
        }
    }

    public final void e(n3d n3dVar) {
        String str;
        boolean z = n3dVar.g;
        String str2 = n3dVar.b;
        if (!z && str2.equals(n3dVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                n3dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new oza(this, n3dVar, (byte) 27));
                return;
            }
        }
        a(n3dVar, null);
    }
}
