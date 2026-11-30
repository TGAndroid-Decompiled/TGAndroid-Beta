package defpackage;

import android.content.Context;
import android.view.View;
public final class ky implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final trb c;

    public ky(Context context, trb trbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = trbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new y2b(this.b, this.c).show();
                return;
            case 1:
                new y2b(this.b, this.c).show();
                return;
            case 2:
                new y2b(this.b, this.c).show();
                return;
            default:
                new y2b(this.b, this.c).show();
                return;
        }
    }
}
