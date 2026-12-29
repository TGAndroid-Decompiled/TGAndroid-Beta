package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class gni {
    public static final zl6 n = new zl6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final py2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final dch f;
    public final String g;
    public final long h;
    public final long i;
    public df1 j;
    public String k;
    public String l;
    public String m;

    public gni(dch dchVar, String str) {
        jbi jbiVar = jbi.I;
        py2 py2Var = new py2((byte) 2);
        py2Var.c = jbiVar;
        this.a = py2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = dchVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(df1 df1Var) {
        if (df1Var == null) {
            b(2);
            return;
        }
        ryh.e("Must be called from the main thread.");
        CastDevice castDevice = df1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = df1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            df1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        fcg fcgVar = (fcg) map.get(valueOf);
        if (fcgVar == null) {
            fcg fcgVar2 = new fcg(new z10(i));
            fcgVar2.c = this.h;
            map.put(valueOf, fcgVar2);
            return;
        }
        fcgVar.d.incrementAndGet();
        fcgVar.b = System.currentTimeMillis();
    }
}
