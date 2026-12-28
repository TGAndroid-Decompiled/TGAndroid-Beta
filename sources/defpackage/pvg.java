package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class pvg extends z33 {
    public final ym7 b;

    public pvg(ym7 ym7Var) {
        super((byte) 4);
        this.b = ym7Var;
    }

    @Override
    public final Object a(Object obj) {
        sgi b = ahi.b();
        ym7 ym7Var = this.b;
        Context b2 = ym7Var.b();
        ?? obj2 = new Object();
        obj2.b = new AtomicLong(-1L);
        obj2.a = new t75(b2, hf4.o, new ife("mlkit:vision"), s75.c);
        return new woh(ym7Var, (jmb) obj, b, obj2);
    }
}
