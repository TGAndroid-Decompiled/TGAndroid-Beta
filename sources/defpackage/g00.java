package defpackage;

import android.content.Context;
import android.view.View;
public final class g00 implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final wue c;

    public g00(Context context, wue wueVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = wueVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new d2b(this.b, this.c).show();
                return;
            case 1:
                new d2b(this.b, this.c).show();
                return;
            case 2:
                new d2b(this.b, this.c).show();
                return;
            default:
                new d2b(this.b, this.c).show();
                return;
        }
    }
}
