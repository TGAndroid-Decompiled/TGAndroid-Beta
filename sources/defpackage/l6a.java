package defpackage;

import android.view.View;
public final class l6a implements View.OnClickListener {
    public final byte a;
    public final q6a b;

    public l6a(q6a q6aVar, byte b) {
        this.a = b;
        this.b = q6aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        q6a q6aVar = this.b;
        switch (b) {
            case 0:
                q6aVar.Y1.clear();
                q6aVar.S1.d.b(true);
                q6aVar.e1(true, false);
                return;
            default:
                q6aVar.Z0(false);
                return;
        }
    }
}
