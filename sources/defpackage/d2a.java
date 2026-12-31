package defpackage;

import android.view.View;
public final class d2a implements View.OnClickListener {
    public final byte a;
    public final i2a b;

    public d2a(i2a i2aVar, byte b) {
        this.a = b;
        this.b = i2aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        i2a i2aVar = this.b;
        switch (b) {
            case 0:
                if (i2aVar.d0 == null) {
                    i2aVar.dismiss();
                    return;
                }
                return;
            default:
                i2aVar.dismiss();
                return;
        }
    }
}
