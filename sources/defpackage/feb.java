package defpackage;

import android.view.View;
public final class feb implements View.OnClickListener {
    public final byte a;
    public final leb b;

    public feb(leb lebVar, byte b) {
        this.a = b;
        this.b = lebVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        leb lebVar = this.b;
        switch (b) {
            case 0:
                lebVar.U0();
                return;
            default:
                lebVar.X0();
                return;
        }
    }
}
