package defpackage;

import android.view.View;
public final class kbb implements View.OnClickListener {
    public final byte a;
    public final pbb b;

    public kbb(pbb pbbVar, byte b) {
        this.a = b;
        this.b = pbbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        pbb pbbVar = this.b;
        switch (b) {
            case 0:
                pbbVar.a1();
                return;
            default:
                pbbVar.d1();
                return;
        }
    }
}
