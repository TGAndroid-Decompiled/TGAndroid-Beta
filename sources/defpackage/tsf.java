package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class tsf {
    public static final ii6 n = new ii6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final py2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final ohe f;
    public final String g;
    public final long h;
    public final long i;
    public me1 j;
    public String k;
    public String l;
    public String m;

    public tsf(ohe oheVar, String str) {
        qaf qafVar = qaf.F;
        py2 py2Var = new py2((byte) 2);
        py2Var.c = qafVar;
        this.a = py2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = oheVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(me1 me1Var) {
        if (me1Var == null) {
            b(2);
            return;
        }
        u2f.e("Must be called from the main thread.");
        CastDevice castDevice = me1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = me1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            me1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        khd khdVar = (khd) map.get(valueOf);
        if (khdVar == null) {
            khd khdVar2 = new khd(new b10(i));
            khdVar2.c = this.h;
            map.put(valueOf, khdVar2);
            return;
        }
        khdVar.d.incrementAndGet();
        khdVar.b = System.currentTimeMillis();
    }
}
