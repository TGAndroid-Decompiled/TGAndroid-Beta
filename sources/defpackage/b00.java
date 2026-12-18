package defpackage;

import android.content.Context;
import android.view.View;
public final class b00 implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final f6c c;

    public b00(Context context, f6c f6cVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = f6cVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new vgb(this.b, this.c).show();
                return;
            case 1:
                new vgb(this.b, this.c).show();
                return;
            case 2:
                new vgb(this.b, this.c).show();
                return;
            default:
                new vgb(this.b, this.c).show();
                return;
        }
    }
}
