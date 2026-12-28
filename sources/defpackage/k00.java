package defpackage;

import android.content.Context;
import android.view.View;
public final class k00 implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final wie c;

    public k00(Context context, wie wieVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = wieVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new i7b(this.b, this.c).show();
                return;
            case 1:
                new i7b(this.b, this.c).show();
                return;
            case 2:
                new i7b(this.b, this.c).show();
                return;
            default:
                new i7b(this.b, this.c).show();
                return;
        }
    }
}
