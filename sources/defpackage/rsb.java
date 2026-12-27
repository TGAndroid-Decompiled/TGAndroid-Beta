package defpackage;

import android.content.Context;
import android.view.View;
public final class rsb extends xoe {
    public final byte a;
    public final Context b;
    public final ptb c;

    public rsb(ptb ptbVar, Context context, byte b) {
        this.a = b;
        this.c = ptbVar;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((ktb) view).b(i2);
                return;
            default:
                ((ktb) view).b(i2);
                return;
        }
    }

    @Override
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        ptb ptbVar = this.c;
        switch (b) {
            case 0:
                return new ktb(ptbVar, context);
            default:
                return new ktb(ptbVar, context);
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
