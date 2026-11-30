package defpackage;

import android.net.Uri;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
public final class nb6 {
    public static final AtomicLong h = new AtomicLong();
    public final long a;
    public final w73 b;
    public final Uri c;
    public final Map d;
    public final long e;
    public final long f;
    public final long g;

    public nb6(mb6 mb6Var) {
        this.a = mb6Var.a;
        this.b = mb6Var.b;
        this.c = mb6Var.d;
        this.d = mb6Var.e;
        this.e = mb6Var.c;
        this.f = mb6Var.f;
        this.g = mb6Var.g;
    }

    public final mb6 a() {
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
