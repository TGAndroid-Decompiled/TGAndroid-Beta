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
public final class q4d implements zu7 {
    public static final er3 e = new er3("wallpaperMaskQueue", true);
    public static final q4d[] f = new q4d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public q4d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(p4d p4dVar, e4d e4dVar) {
        co5 co5Var = p4dVar.a;
        ArrayList arrayList = p4dVar.d;
        String a = co5Var.a();
        HashMap hashMap = this.d;
        if (e4dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((glc) arrayList.get(i)).a(e4dVar);
        }
    }

    public final void c(p4d p4dVar) {
        int i = this.a;
        hf4.H(i);
        File L = hf4.L(p4dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new szc(this, p4dVar, L, (byte) 7));
            return;
        }
        String s = hf4.s(null, p4dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            dv7.f(i).a(this, dv7.a2);
            dv7.f(i).a(this, dv7.b2);
        }
        hashMap.put(s, p4dVar);
        hf4 H = hf4.H(i);
        ws5 b = ws5.b(p4dVar.e);
        Object obj = p4dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, glc glcVar) {
        co5 c = co5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            glcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        p4d p4dVar = (p4d) hashMap.get(a);
        if (p4dVar != null) {
            p4dVar.d.add(glcVar);
            return;
        }
        p4d p4dVar2 = new p4d(c, str);
        if (z) {
            str2 = str;
        }
        p4dVar2.c = str2;
        p4dVar2.e = document;
        p4dVar2.f = obj;
        p4dVar2.d.add(glcVar);
        hashMap.put(a, p4dVar2);
        e.postRunnable(new cyc(this, str, c, p4dVar2, (byte) 6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.b2;
        int i4 = dv7.a2;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            p4d p4dVar = (p4d) hashMap.remove((String) objArr[0]);
            if (p4dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                dv7.f(i2).n(this, i4);
                dv7.f(i2).n(this, i3);
            }
            if (i == i4) {
                hf4.H(i2);
                e.postRunnable(new szc(this, p4dVar, hf4.L(p4dVar.e, null, true, true), (byte) 7));
                return;
            }
            e(p4dVar);
        }
    }

    public final void e(p4d p4dVar) {
        String str;
        boolean z = p4dVar.g;
        String str2 = p4dVar.b;
        if (!z && str2.equals(p4dVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                p4dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new u0b(this, p4dVar, (byte) 27));
                return;
            }
        }
        a(p4dVar, null);
    }
}
