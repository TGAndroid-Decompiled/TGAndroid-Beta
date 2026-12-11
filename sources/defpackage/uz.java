package defpackage;

import android.content.Context;
import android.view.View;
public final class uz implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final ewb c;

    public uz(Context context, ewb ewbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = ewbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new j7b(this.b, this.c).show();
                return;
            case 1:
                new j7b(this.b, this.c).show();
                return;
            case 2:
                new j7b(this.b, this.c).show();
                return;
            default:
                new j7b(this.b, this.c).show();
                return;
        }
    }
}
