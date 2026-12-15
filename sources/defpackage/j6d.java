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
public final class j6d implements nv7 {
    public static final tr3 e = new tr3("wallpaperMaskQueue", true);
    public static final j6d[] f = new j6d[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public j6d(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(i6d i6dVar, x5d x5dVar) {
        yo5 yo5Var = i6dVar.a;
        ArrayList arrayList = i6dVar.d;
        String a = yo5Var.a();
        HashMap hashMap = this.d;
        if (x5dVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((xmc) arrayList.get(i)).a(x5dVar);
        }
    }

    public final void c(i6d i6dVar) {
        int i = this.a;
        wf4.H(i);
        File L = wf4.L(i6dVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new b0d(this, i6dVar, L, (byte) 10));
            return;
        }
        String s = wf4.s(null, i6dVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            rv7.f(i).a(this, rv7.a2);
            rv7.f(i).a(this, rv7.b2);
        }
        hashMap.put(s, i6dVar);
        wf4 H = wf4.H(i);
        st5 b = st5.b(i6dVar.e);
        Object obj = i6dVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, xmc xmcVar) {
        yo5 c = yo5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            xmcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        i6d i6dVar = (i6d) hashMap.get(a);
        if (i6dVar != null) {
            i6dVar.d.add(xmcVar);
            return;
        }
        i6d i6dVar2 = new i6d(c, str);
        if (z) {
            str2 = str;
        }
        i6dVar2.c = str2;
        i6dVar2.e = document;
        i6dVar2.f = obj;
        i6dVar2.d.add(xmcVar);
        hashMap.put(a, i6dVar2);
        e.postRunnable(new vzc(this, str, c, i6dVar2, (byte) 6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.b2;
        int i4 = rv7.a2;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            i6d i6dVar = (i6d) hashMap.remove((String) objArr[0]);
            if (i6dVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                rv7.f(i2).n(this, i4);
                rv7.f(i2).n(this, i3);
            }
            if (i == i4) {
                wf4.H(i2);
                e.postRunnable(new b0d(this, i6dVar, wf4.L(i6dVar.e, null, true, true), (byte) 10));
                return;
            }
            e(i6dVar);
        }
    }

    public final void e(i6d i6dVar) {
        String str;
        boolean z = i6dVar.g;
        String str2 = i6dVar.b;
        if (!z && str2.equals(i6dVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                i6dVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new t2b(this, i6dVar, (byte) 26));
                return;
            }
        }
        a(i6dVar, null);
    }
}
