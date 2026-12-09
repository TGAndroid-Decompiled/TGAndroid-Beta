package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class ivf {
    public static final ek6 n = new ek6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final zy2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final bke f;
    public final String g;
    public final long h;
    public final long i;
    public xe1 j;
    public String k;
    public String l;
    public String m;

    public ivf(bke bkeVar, String str) {
        edf edfVar = edf.F;
        zy2 zy2Var = new zy2((byte) 2);
        zy2Var.c = edfVar;
        this.a = zy2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = bkeVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(xe1 xe1Var) {
        if (xe1Var == null) {
            b(2);
            return;
        }
        o5f.e("Must be called from the main thread.");
        CastDevice castDevice = xe1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = xe1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            xe1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        yjd yjdVar = (yjd) map.get(valueOf);
        if (yjdVar == null) {
            yjd yjdVar2 = new yjd(new m10(i));
            yjdVar2.c = this.h;
            map.put(valueOf, yjdVar2);
            return;
        }
        yjdVar.d.incrementAndGet();
        yjdVar.b = System.currentTimeMillis();
    }
}
