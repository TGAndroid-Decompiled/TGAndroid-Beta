package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class mji {
    public static final el6 n = new el6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final ny2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final j8h f;
    public final String g;
    public final long h;
    public final long i;
    public cf1 j;
    public String k;
    public String l;
    public String m;

    public mji(j8h j8hVar, String str) {
        q7i q7iVar = q7i.I;
        ny2 ny2Var = new ny2((byte) 2);
        ny2Var.c = q7iVar;
        this.a = ny2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = j8hVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(cf1 cf1Var) {
        if (cf1Var == null) {
            b(2);
            return;
        }
        dvh.e("Must be called from the main thread.");
        CastDevice castDevice = cf1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = cf1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            cf1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        l8g l8gVar = (l8g) map.get(valueOf);
        if (l8gVar == null) {
            l8g l8gVar2 = new l8g(new z10(i));
            l8gVar2.c = this.h;
            map.put(valueOf, l8gVar2);
            return;
        }
        l8gVar.d.incrementAndGet();
        l8gVar.b = System.currentTimeMillis();
    }
}
