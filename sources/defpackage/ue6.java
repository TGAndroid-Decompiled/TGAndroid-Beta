package defpackage;

import android.net.Uri;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
public final class ue6 {
    public static final AtomicLong h = new AtomicLong();
    public final long a;
    public final m93 b;
    public final Uri c;
    public final Map d;
    public final long e;
    public final long f;
    public final long g;

    public ue6(te6 te6Var) {
        this.a = te6Var.a;
        this.b = te6Var.b;
        this.c = te6Var.d;
        this.d = te6Var.e;
        this.e = te6Var.c;
        this.f = te6Var.f;
        this.g = te6Var.g;
    }

    public final te6 a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.b = this.b;
        obj.d = this.c;
        obj.e = this.d;
        obj.c = this.e;
        obj.f = this.f;
        obj.g = this.g;
        return obj;
    }
}
