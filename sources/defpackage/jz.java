package defpackage;

import android.content.Context;
import android.view.View;
public final class jz implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final stb c;

    public jz(Context context, stb stbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = stbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new w4b(this.b, this.c).show();
                return;
            case 1:
                new w4b(this.b, this.c).show();
                return;
            case 2:
                new w4b(this.b, this.c).show();
                return;
            default:
                new w4b(this.b, this.c).show();
                return;
        }
    }
}
