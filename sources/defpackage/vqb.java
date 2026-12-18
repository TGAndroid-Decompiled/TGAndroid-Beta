package defpackage;

import android.content.Context;
import android.view.View;
public final class vqb extends h3d {
    public final byte a;
    public final Context b;
    public final urb c;

    public vqb(urb urbVar, Context context, byte b) {
        this.a = b;
        this.c = urbVar;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((prb) view).b(i2);
                return;
            default:
                ((prb) view).b(i2);
                return;
        }
    }

    @Override
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        urb urbVar = this.c;
        switch (b) {
            case 0:
                return new prb(urbVar, context);
            default:
                return new prb(urbVar, context);
        }
    }

    @Override
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                return this.c.F1;
            default:
                return 5;
        }
    }
}
