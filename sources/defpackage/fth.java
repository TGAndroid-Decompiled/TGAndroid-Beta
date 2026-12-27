package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class fth {
    public static final lr6 n = new lr6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final i13 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final big f;
    public final String g;
    public final long h;
    public final long i;
    public lg1 j;
    public String k;
    public String l;
    public String m;

    public fth(big bigVar, String str) {
        ihh ihhVar = ihh.I;
        i13 i13Var = new i13((byte) 2);
        i13Var.c = ihhVar;
        this.a = i13Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = bigVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(lg1 lg1Var) {
        if (lg1Var == null) {
            b(2);
            return;
        }
        g4h.e("Must be called from the main thread.");
        CastDevice castDevice = lg1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = lg1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            lg1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        eif eifVar = (eif) map.get(valueOf);
        if (eifVar == null) {
            eif eifVar2 = new eif(new o20(i));
            eifVar2.c = this.h;
            map.put(valueOf, eifVar2);
            return;
        }
        eifVar.d.incrementAndGet();
        eifVar.b = System.currentTimeMillis();
    }
}
