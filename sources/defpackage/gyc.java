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
public final class gyc implements ap7 {
    public static final ep3 e = new ep3("wallpaperMaskQueue", true);
    public static final gyc[] f = new gyc[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public gyc(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(fyc fycVar, vxc vxcVar) {
        oj5 oj5Var = fycVar.a;
        ArrayList arrayList = fycVar.d;
        String a = oj5Var.a();
        HashMap hashMap = this.d;
        if (vxcVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((gfc) arrayList.get(i)).a(vxcVar);
        }
    }

    public final void c(fyc fycVar) {
        int i = this.a;
        tc4.H(i);
        File K = tc4.K(fycVar.e, null, true, true);
        if (K.exists()) {
            e.postRunnable(new avc(this, fycVar, K, (byte) 5));
            return;
        }
        String s = tc4.s(null, fycVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            ep7.f(i).a(this, ep7.Y1);
            ep7.f(i).a(this, ep7.Z1);
        }
        hashMap.put(s, fycVar);
        tc4 H = tc4.H(i);
        io5 b = io5.b(fycVar.e);
        Object obj = fycVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.W(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, gfc gfcVar) {
        oj5 c = oj5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            gfcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        fyc fycVar = (fyc) hashMap.get(a);
        if (fycVar != null) {
            fycVar.d.add(gfcVar);
            return;
        }
        fyc fycVar2 = new fyc(c, str);
        if (z) {
            str2 = str;
        }
        fycVar2.c = str2;
        fycVar2.e = document;
        fycVar2.f = obj;
        fycVar2.d.add(gfcVar);
        hashMap.put(a, fycVar2);
        e.postRunnable(new csc(this, str, c, fycVar2, (byte) 6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.Z1;
        int i4 = ep7.Y1;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            fyc fycVar = (fyc) hashMap.remove((String) objArr[0]);
            if (fycVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                ep7.f(i2).n(this, i4);
                ep7.f(i2).n(this, i3);
            }
            if (i == i4) {
                tc4.H(i2);
                e.postRunnable(new avc(this, fycVar, tc4.K(fycVar.e, null, true, true), (byte) 5));
                return;
            }
            e(fycVar);
        }
    }

    public final void e(fyc fycVar) {
        String str;
        boolean z = fycVar.g;
        String str2 = fycVar.b;
        if (!z && str2.equals(fycVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                fycVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new tua(this, fycVar, (byte) 27));
                return;
            }
        }
        a(fycVar, null);
    }
}
