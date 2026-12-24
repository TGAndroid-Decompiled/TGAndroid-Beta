package defpackage;

import android.content.Context;
import android.view.View;
public final class clb extends gwc {
    public final byte a;
    public final Context b;
    public final bmb c;

    public clb(bmb bmbVar, Context context, byte b) {
        this.a = b;
        this.c = bmbVar;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((vlb) view).b(i2);
                return;
            default:
                ((vlb) view).b(i2);
                return;
        }
    }

    @Override
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        bmb bmbVar = this.c;
        switch (b) {
            case 0:
                return new vlb(bmbVar, context);
            default:
                return new vlb(bmbVar, context);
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
                return this.c.C1;
            default:
                return 5;
        }
    }
}
