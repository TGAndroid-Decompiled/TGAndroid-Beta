package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class juf {
    public static final ui6 n = new ui6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final py2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final dje f;
    public final String g;
    public final long h;
    public final long i;
    public ne1 j;
    public String k;
    public String l;
    public String m;

    public juf(dje djeVar, String str) {
        fcf fcfVar = fcf.F;
        py2 py2Var = new py2((byte) 2);
        py2Var.c = fcfVar;
        this.a = py2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = djeVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(ne1 ne1Var) {
        if (ne1Var == null) {
            b(2);
            return;
        }
        n4f.e("Must be called from the main thread.");
        CastDevice castDevice = ne1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = ne1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            ne1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        zid zidVar = (zid) map.get(valueOf);
        if (zidVar == null) {
            zid zidVar2 = new zid(new c10(i));
            zidVar2.c = this.h;
            map.put(valueOf, zidVar2);
            return;
        }
        zidVar.d.incrementAndGet();
        zidVar.b = System.currentTimeMillis();
    }
}
