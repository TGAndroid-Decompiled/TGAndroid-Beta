package defpackage;

import android.view.View;
public final class d8a implements View.OnClickListener {
    public final byte a;
    public final i8a b;

    public d8a(i8a i8aVar, byte b) {
        this.a = b;
        this.b = i8aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        i8a i8aVar = this.b;
        switch (b) {
            case 0:
                if (i8aVar.d0 == null) {
                    i8aVar.dismiss();
                    return;
                }
                return;
            default:
                i8aVar.dismiss();
                return;
        }
    }
}
