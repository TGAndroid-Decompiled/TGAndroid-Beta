package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class qrf {
    public static final oh6 n = new oh6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final wx2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final mge f;
    public final String g;
    public final long h;
    public final long i;
    public ae1 j;
    public String k;
    public String l;
    public String m;

    public qrf(mge mgeVar, String str) {
        n9f n9fVar = n9f.F;
        wx2 wx2Var = new wx2((byte) 2);
        wx2Var.c = n9fVar;
        this.a = wx2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = mgeVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(ae1 ae1Var) {
        if (ae1Var == null) {
            b(2);
            return;
        }
        t1f.e("Must be called from the main thread.");
        CastDevice castDevice = ae1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = ae1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            ae1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        igd igdVar = (igd) map.get(valueOf);
        if (igdVar == null) {
            igd igdVar2 = new igd(new o00(i));
            igdVar2.c = this.h;
            map.put(valueOf, igdVar2);
            return;
        }
        igdVar.d.incrementAndGet();
        igdVar.b = System.currentTimeMillis();
    }
}
