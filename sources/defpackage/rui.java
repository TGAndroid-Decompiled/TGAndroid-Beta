package defpackage;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class rui {
    public static final ii6 n = new ii6("SessionFlowSummary", null);
    public static final String o = "21.4.0";
    public static long p = System.currentTimeMillis();
    public final ax2 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final rjh f;
    public final String g;
    public final long h;
    public final long i;
    public oe1 j;
    public String k;
    public String l;
    public String m;

    public rui(rjh rjhVar, String str) {
        wii wiiVar = wii.I;
        ax2 ax2Var = new ax2((byte) 2);
        ax2Var.c = wiiVar;
        this.a = ax2Var;
        this.b = DesugarCollections.synchronizedList(new ArrayList());
        this.c = DesugarCollections.synchronizedList(new ArrayList());
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.e = DesugarCollections.synchronizedMap(new HashMap());
        this.f = rjhVar;
        this.g = str;
        this.h = System.currentTimeMillis();
        long j = p;
        p = 1 + j;
        this.i = j;
    }

    public final void a(oe1 oe1Var) {
        if (oe1Var == null) {
            b(2);
            return;
        }
        z6i.e("Must be called from the main thread.");
        CastDevice castDevice = oe1Var.k;
        if (castDevice == null) {
            b(3);
            return;
        }
        this.j = oe1Var;
        String str = this.l;
        String str2 = castDevice.x;
        if (str == null) {
            this.l = str2;
            this.m = castDevice.e;
            oe1Var.e();
        } else if (!TextUtils.equals(str, str2)) {
            b(5);
        }
    }

    public final void b(int i) {
        Integer valueOf = Integer.valueOf(i - 1);
        Map map = this.e;
        ujg ujgVar = (ujg) map.get(valueOf);
        if (ujgVar == null) {
            ujg ujgVar2 = new ujg(new u10(i));
            ujgVar2.c = this.h;
            map.put(valueOf, ujgVar2);
            return;
        }
        ujgVar.d.incrementAndGet();
        ujgVar.b = System.currentTimeMillis();
    }
}
