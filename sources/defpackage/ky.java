package defpackage;

import android.content.Context;
import android.view.View;
public final class ky implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final kqb c;

    public ky(Context context, kqb kqbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = kqbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new s1b(this.b, this.c).show();
                return;
            case 1:
                new s1b(this.b, this.c).show();
                return;
            case 2:
                new s1b(this.b, this.c).show();
                return;
            default:
                new s1b(this.b, this.c).show();
                return;
        }
    }
}
