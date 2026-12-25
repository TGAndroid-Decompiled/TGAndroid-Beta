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
import org.telegram.tlgen.TLMethod_account_getWallPaper;
public final class aid implements r28 {
    public static final ov3 e = new ov3("wallpaperMaskQueue", true);
    public static final aid[] f = new aid[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public aid(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(zhd zhdVar, ohd ohdVar) {
        wu5 wu5Var = zhdVar.a;
        ArrayList arrayList = zhdVar.d;
        String a = wu5Var.a();
        HashMap hashMap = this.d;
        if (ohdVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((cxc) arrayList.get(i)).a(ohdVar);
        }
    }

    public final void c(zhd zhdVar) {
        int i = this.a;
        mk4.I(i);
        File M = mk4.M(zhdVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new l1d(this, zhdVar, M, (byte) 20));
            return;
        }
        String t = mk4.t(null, zhdVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            v28.f(i).a(this, v28.a2);
            v28.f(i).a(this, v28.b2);
        }
        hashMap.put(t, zhdVar);
        mk4 I = mk4.I(i);
        tz5 b = tz5.b(zhdVar.e);
        Object obj = zhdVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, cxc cxcVar) {
        wu5 c = wu5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            cxcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        zhd zhdVar = (zhd) hashMap.get(a);
        if (zhdVar != null) {
            zhdVar.d.add(cxcVar);
            return;
        }
        zhd zhdVar2 = new zhd(c, str);
        if (z) {
            str2 = str;
        }
        zhdVar2.c = str2;
        zhdVar2.e = document;
        zhdVar2.f = obj;
        zhdVar2.d.add(cxcVar);
        hashMap.put(a, zhdVar2);
        e.postRunnable(new u7d(this, str, c, zhdVar2, (byte) 9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.b2;
        int i4 = v28.a2;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            zhd zhdVar = (zhd) hashMap.remove((String) objArr[0]);
            if (zhdVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                v28.f(i2).n(this, i4);
                v28.f(i2).n(this, i3);
            }
            if (i == i4) {
                mk4.I(i2);
                e.postRunnable(new l1d(this, zhdVar, mk4.M(zhdVar.e, null, true, true), (byte) 20));
                return;
            }
            e(zhdVar);
        }
    }

    public final void e(zhd zhdVar) {
        String str;
        boolean z = zhdVar.g;
        String str2 = zhdVar.b;
        if (!z && str2.equals(zhdVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                zhdVar.g = true;
                TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str2;
                tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_getWallPaper, new s7d(this, zhdVar, (byte) 2));
                return;
            }
        }
        a(zhdVar, null);
    }
}
