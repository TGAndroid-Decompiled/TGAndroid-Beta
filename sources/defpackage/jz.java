package defpackage;

import android.content.Context;
import android.view.View;
public final class jz implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final rtb c;

    public jz(Context context, rtb rtbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = rtbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new v4b(this.b, this.c).show();
                return;
            case 1:
                new v4b(this.b, this.c).show();
                return;
            case 2:
                new v4b(this.b, this.c).show();
                return;
            default:
                new v4b(this.b, this.c).show();
                return;
        }
    }
}
