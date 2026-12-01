package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class trf {
    public static final ph6 n = new ph6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final wx2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final pge f;
    public final String g;
    public final long h;
    public final long i;
    public ae1 j;
    public String k;
    public String l;
    public String m;

    public trf(pge pgeVar, String str) {
        q9f q9fVar = q9f.F;
        wx2 wx2Var = new wx2((byte) 2);
        wx2Var.c = q9fVar;
        this.a = wx2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = pgeVar;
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
        w1f.e("Must be called from the main thread.");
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
        lgd lgdVar = (lgd) map.get(valueOf);
        if (lgdVar == null) {
            lgd lgdVar2 = new lgd(new o00(i));
            lgdVar2.c = this.h;
            map.put(valueOf, lgdVar2);
            return;
        }
        lgdVar.d.incrementAndGet();
        lgdVar.b = System.currentTimeMillis();
    }
}
