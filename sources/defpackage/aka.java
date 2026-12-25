package defpackage;

import android.view.View;
public final class aka implements View.OnClickListener {
    public final byte a;
    public final fka b;

    public aka(fka fkaVar, byte b) {
        this.a = b;
        this.b = fkaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fka fkaVar = this.b;
        switch (b) {
            case 0:
                fkaVar.Y1.clear();
                fkaVar.S1.d.b(true);
                fkaVar.e1(true, false);
                return;
            default:
                fkaVar.Z0(false);
                return;
        }
    }
}
