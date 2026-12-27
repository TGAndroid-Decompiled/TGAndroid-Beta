package defpackage;

import android.content.Context;
import j$.util.function.IntConsumer$CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;
public final class sd4 {
    public final WeakReference a;
    public final qd4 b;
    public final td4 c;

    public sd4(td4 td4Var, Context context) {
        this.c = td4Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() {
            @Override
            public final void accept(int i) {
                td4 td4Var2 = sd4.this.c;
                if (td4Var2.i0) {
                    return;
                }
                td4Var2.n1(1, 19, Integer.valueOf(i));
            }

            public final IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new rd4(td4Var.v.a(td4Var.t, null), (byte) 0), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
