package defpackage;

import android.net.Uri;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
public final class ud6 {
    public static final AtomicLong h = new AtomicLong();
    public final long a;
    public final z73 b;
    public final Uri c;
    public final Map d;
    public final long e;
    public final long f;
    public final long g;

    public ud6(td6 td6Var) {
        this.a = td6Var.a;
        this.b = td6Var.b;
        this.c = td6Var.d;
        this.d = td6Var.e;
        this.e = td6Var.c;
        this.f = td6Var.f;
        this.g = td6Var.g;
    }

    public final td6 a() {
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
