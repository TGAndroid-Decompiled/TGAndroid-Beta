package defpackage;

import android.content.Context;
import android.view.View;
public final class kz implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final hvb c;

    public kz(Context context, hvb hvbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = hvbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new i6b(this.b, this.c).show();
                return;
            case 1:
                new i6b(this.b, this.c).show();
                return;
            case 2:
                new i6b(this.b, this.c).show();
                return;
            default:
                new i6b(this.b, this.c).show();
                return;
        }
    }
}
