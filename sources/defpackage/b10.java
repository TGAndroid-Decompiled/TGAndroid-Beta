package defpackage;

import android.content.Context;
import android.view.View;
public final class b10 implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final h8c c;

    public b10(Context context, h8c h8cVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = h8cVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new tib(this.b, this.c).show();
                return;
            case 1:
                new tib(this.b, this.c).show();
                return;
            case 2:
                new tib(this.b, this.c).show();
                return;
            default:
                new tib(this.b, this.c).show();
                return;
        }
    }
}
