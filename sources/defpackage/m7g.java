package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class m7g {
    public static final jq6 n = new jq6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final o03 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final hwe f;
    public final String g;
    public final long h;
    public final long i;
    public rf1 j;
    public String k;
    public String l;
    public String m;

    public m7g(hwe hweVar, String str) {
        pvf pvfVar = pvf.I;
        o03 o03Var = new o03((byte) 2);
        o03Var.c = pvfVar;
        this.a = o03Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = hweVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(rf1 rf1Var) {
        if (rf1Var == null) {
            b(2);
            return;
        }
        mif.e("Must be called from the main thread.");
        CastDevice castDevice = rf1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = rf1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            rf1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        jwd jwdVar = (jwd) map.get(valueOf);
        if (jwdVar == null) {
            jwd jwdVar2 = new jwd(new q10(i));
            jwdVar2.c = this.h;
            map.put(valueOf, jwdVar2);
            return;
        }
        jwdVar.d.incrementAndGet();
        jwdVar.b = System.currentTimeMillis();
    }
}
