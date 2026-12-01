package defpackage;

import android.content.Context;
import android.view.View;
public final class aeb extends tnc {
    public final byte a;
    public final Context b;
    public final zeb c;

    public aeb(zeb zebVar, Context context, byte b) {
        this.a = b;
        this.c = zebVar;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((ueb) view).b(i2);
                return;
            default:
                ((ueb) view).b(i2);
                return;
        }
    }

    @Override
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        zeb zebVar = this.c;
        switch (b) {
            case 0:
                return new ueb(zebVar, context);
            default:
                return new ueb(zebVar, context);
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
