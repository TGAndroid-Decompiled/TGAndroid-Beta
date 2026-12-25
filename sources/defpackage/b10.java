package defpackage;

import android.content.Context;
import android.view.View;
public final class b10 implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final z6c c;

    public b10(Context context, z6c z6cVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = z6cVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new uhb(this.b, this.c).show();
                return;
            case 1:
                new uhb(this.b, this.c).show();
                return;
            case 2:
                new uhb(this.b, this.c).show();
                return;
            default:
                new uhb(this.b, this.c).show();
                return;
        }
    }
}
