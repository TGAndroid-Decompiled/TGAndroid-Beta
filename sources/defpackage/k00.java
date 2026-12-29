package defpackage;

import android.content.Context;
import android.view.View;
public final class k00 implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final ule c;

    public k00(Context context, ule uleVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = uleVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new b9b(this.b, this.c).show();
                return;
            case 1:
                new b9b(this.b, this.c).show();
                return;
            case 2:
                new b9b(this.b, this.c).show();
                return;
            default:
                new b9b(this.b, this.c).show();
                return;
        }
    }
}
