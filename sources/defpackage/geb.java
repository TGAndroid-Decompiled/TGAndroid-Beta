package defpackage;

import android.view.View;
public final class geb implements View.OnClickListener {
    public final byte a;
    public final meb b;

    public geb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.U0();
                return;
            default:
                mebVar.X0();
                return;
        }
    }
}
