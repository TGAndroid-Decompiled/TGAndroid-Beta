package defpackage;

import android.view.View;
public final class qkb implements View.OnClickListener {
    public final byte a;
    public final vkb b;

    public qkb(vkb vkbVar, byte b) {
        this.a = b;
        this.b = vkbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vkb vkbVar = this.b;
        switch (b) {
            case 0:
                vkbVar.V0();
                return;
            default:
                vkbVar.Y0();
                return;
        }
    }
}
