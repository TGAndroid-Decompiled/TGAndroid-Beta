package defpackage;

import android.net.Uri;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
public final class rn6 {
    public static final AtomicLong h = new AtomicLong();
    public final long a;
    public final sc3 b;
    public final Uri c;
    public final Map d;
    public final long e;
    public final long f;
    public final long g;

    public rn6(qn6 qn6Var) {
        this.a = qn6Var.a;
        this.b = qn6Var.b;
        this.c = qn6Var.d;
        this.d = qn6Var.e;
        this.e = qn6Var.c;
        this.f = qn6Var.f;
        this.g = qn6Var.g;
    }

    public final qn6 a() {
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
