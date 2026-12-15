package defpackage;

import android.net.Uri;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
public final class ch6 {
    public static final AtomicLong h = new AtomicLong();
    public final long a;
    public final ia3 b;
    public final Uri c;
    public final Map d;
    public final long e;
    public final long f;
    public final long g;

    public ch6(bh6 bh6Var) {
        this.a = bh6Var.a;
        this.b = bh6Var.b;
        this.c = bh6Var.d;
        this.d = bh6Var.e;
        this.e = bh6Var.c;
        this.f = bh6Var.f;
        this.g = bh6Var.g;
    }

    public final bh6 a() {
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
