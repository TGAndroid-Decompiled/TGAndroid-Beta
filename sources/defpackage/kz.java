package defpackage;

import android.content.Context;
import android.view.View;
public final class kz implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final wqb c;

    public kz(Context context, wqb wqbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = wqbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new y1b(this.b, this.c).show();
                return;
            case 1:
                new y1b(this.b, this.c).show();
                return;
            case 2:
                new y1b(this.b, this.c).show();
                return;
            default:
                new y1b(this.b, this.c).show();
                return;
        }
    }
}
