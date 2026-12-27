package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class t9h {
    public final aj4 a;
    public final AtomicLong b;

    public t9h(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new vb5(context, aj4.o, new wnd("mlkit:vision"), ub5.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new vb5(context, aj4.o, new wnd("mlkit:natural_language"), ub5.c);
                return;
        }
    }
}
