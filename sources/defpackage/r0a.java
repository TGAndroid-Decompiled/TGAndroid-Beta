package defpackage;

import android.view.View;
public final class r0a implements View.OnClickListener {
    public final byte a;
    public final v0a b;

    public r0a(v0a v0aVar, byte b) {
        this.a = b;
        this.b = v0aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        v0a v0aVar = this.b;
        switch (b) {
            case 0:
                if (v0aVar.Z == null) {
                    v0aVar.dismiss();
                    return;
                }
                return;
            default:
                v0aVar.dismiss();
                return;
        }
    }
}
