package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class p8g {
    public static final pr6 n = new pr6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final o13 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final mxe f;
    public final String g;
    public final long h;
    public final long i;
    public pg1 j;
    public String k;
    public String l;
    public String m;

    public p8g(mxe mxeVar, String str) {
        twf twfVar = twf.I;
        o13 o13Var = new o13((byte) 2);
        o13Var.c = twfVar;
        this.a = o13Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = mxeVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(pg1 pg1Var) {
        if (pg1Var == null) {
            b(2);
            return;
        }
        rjf.e("Must be called from the main thread.");
        CastDevice castDevice = pg1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = pg1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            pg1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        oxd oxdVar = (oxd) map.get(valueOf);
        if (oxdVar == null) {
            oxd oxdVar2 = new oxd(new q20(i));
            oxdVar2.c = this.h;
            map.put(valueOf, oxdVar2);
            return;
        }
        oxdVar.d.incrementAndGet();
        oxdVar.b = System.currentTimeMillis();
    }
}
