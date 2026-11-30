package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class rqf {
    public static final rg6 n = new rg6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final dx2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final mfe f;
    public final String g;
    public final long h;
    public final long i;
    public od1 j;
    public String k;
    public String l;
    public String m;

    public rqf(mfe mfeVar, String str) {
        o8f o8fVar = o8f.F;
        dx2 dx2Var = new dx2((byte) 2);
        dx2Var.c = o8fVar;
        this.a = dx2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = mfeVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(od1 od1Var) {
        if (od1Var == null) {
            b(2);
            return;
        }
        r0f.e("Must be called from the main thread.");
        CastDevice castDevice = od1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = od1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            od1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        ifd ifdVar = (ifd) map.get(valueOf);
        if (ifdVar == null) {
            ifd ifdVar2 = new ifd(new d00(i));
            ifdVar2.c = this.h;
            map.put(valueOf, ifdVar2);
            return;
        }
        ifdVar.d.incrementAndGet();
        ifdVar.b = System.currentTimeMillis();
    }
}
