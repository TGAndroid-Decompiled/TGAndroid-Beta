package defpackage;

import android.net.Uri;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
public final class je6 {
    public static final AtomicLong h = new AtomicLong();
    public final long a;
    public final m93 b;
    public final Uri c;
    public final Map d;
    public final long e;
    public final long f;
    public final long g;

    public je6(ie6 ie6Var) {
        this.a = ie6Var.a;
        this.b = ie6Var.b;
        this.c = ie6Var.d;
        this.d = ie6Var.e;
        this.e = ie6Var.c;
        this.f = ie6Var.f;
        this.g = ie6Var.g;
    }

    public final ie6 a() {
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
