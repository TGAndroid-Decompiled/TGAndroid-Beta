package defpackage;

import android.view.View;
public final class f7a implements View.OnClickListener {
    public final byte a;
    public final j7a b;

    public f7a(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        j7a j7aVar = this.b;
        switch (b) {
            case 0:
                if (j7aVar.Z == null) {
                    j7aVar.dismiss();
                    return;
                }
                return;
            default:
                j7aVar.dismiss();
                return;
        }
    }
}
