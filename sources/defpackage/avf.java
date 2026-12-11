package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class avf {
    public static final dk6 n = new dk6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final wy2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final uje f;
    public final String g;
    public final long h;
    public final long i;
    public we1 j;
    public String k;
    public String l;
    public String m;

    public avf(uje ujeVar, String str) {
        wcf wcfVar = wcf.F;
        wy2 wy2Var = new wy2((byte) 2);
        wy2Var.c = wcfVar;
        this.a = wy2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = ujeVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(we1 we1Var) {
        if (we1Var == null) {
            b(2);
            return;
        }
        f5f.e("Must be called from the main thread.");
        CastDevice castDevice = we1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = we1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            we1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        qjd qjdVar = (qjd) map.get(valueOf);
        if (qjdVar == null) {
            qjd qjdVar2 = new qjd(new l10(i));
            qjdVar2.c = this.h;
            map.put(valueOf, qjdVar2);
            return;
        }
        qjdVar.d.incrementAndGet();
        qjdVar.b = System.currentTimeMillis();
    }
}
