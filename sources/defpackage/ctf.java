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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ctf implements uv7 {
    public static final js3 e = new js3("wallpaperMaskQueue", true);
    public static final ctf[] f = new ctf[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public ctf(int i) {
        this.a = i;
    }

    public static String b(s1d s1dVar) {
        if (!TextUtils.isEmpty(s1dVar.slug)) {
            return s1dVar.slug;
        }
        return "id" + s1dVar.id;
    }

    public final void a(btf btfVar, qsf qsfVar) {
        cp5 cp5Var = btfVar.a;
        ArrayList arrayList = btfVar.d;
        String a = cp5Var.a();
        HashMap hashMap = this.d;
        if (qsfVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((d8f) arrayList.get(i)).a(qsfVar);
        }
    }

    public final void c(btf btfVar) {
        int i = this.a;
        og4.I(i);
        File M = og4.M(btfVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new ocf(this, btfVar, M, (byte) 20));
            return;
        }
        String t = og4.t(null, btfVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            yv7.f(i).a(this, yv7.a2);
            yv7.f(i).a(this, yv7.b2);
        }
        hashMap.put(t, btfVar);
        og4 I = og4.I(i);
        yt5 b = yt5.b(btfVar.e);
        Object obj = btfVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, d8f d8fVar) {
        cp5 c = cp5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        String str2 = null;
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            d8fVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        btf btfVar = (btf) hashMap.get(a);
        if (btfVar != null) {
            btfVar.d.add(d8fVar);
            return;
        }
        btf btfVar2 = new btf(c, str);
        if (z) {
            str2 = str;
        }
        btfVar2.c = str2;
        btfVar2.e = document;
        btfVar2.f = obj;
        btfVar2.d.add(d8fVar);
        hashMap.put(a, btfVar2);
        e.postRunnable(new djf(this, str, c, btfVar2, (byte) 8));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.b2;
        int i4 = yv7.a2;
        if (i == i4 || i == i3) {
            HashMap hashMap = this.c;
            btf btfVar = (btf) hashMap.remove((String) objArr[0]);
            if (btfVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                yv7.f(i2).n(this, i4);
                yv7.f(i2).n(this, i3);
            }
            if (i == i4) {
                og4.I(i2);
                e.postRunnable(new ocf(this, btfVar, og4.M(btfVar.e, null, true, true), (byte) 20));
                return;
            }
            e(btfVar);
        }
    }

    public final void e(btf btfVar) {
        String str;
        boolean z = btfVar.g;
        String str2 = btfVar.b;
        if (!z && str2.equals(btfVar.c)) {
            boolean isTestBackend = ConnectionsManager.getInstance(this.a).isTestBackend();
            Context context = a.b;
            if (isTestBackend) {
                str = "wallpaper_patterns_test";
            } else {
                str = "wallpaper_patterns";
            }
            long j = context.getSharedPreferences(str, 0).getLong("rejected_".concat(str2), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                btfVar.g = true;
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.slug = str2;
                tLMethod.wallpaper = tLObject;
                ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new xif(this, btfVar, (byte) 2));
                return;
            }
        }
        a(btfVar, null);
    }
}
