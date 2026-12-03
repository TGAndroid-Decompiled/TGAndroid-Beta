package defpackage;

import android.content.DialogInterface;
public final class ib3 implements DialogInterface.OnClickListener {
    public final byte a;
    public final int b;

    public ib3(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                int i2 = 2 - i;
                if (i2 == this.b) {
                    mka.v(-1);
                    return;
                } else {
                    mka.v(i2);
                    return;
                }
            default:
                int i3 = 2 - i;
                if (i3 == this.b) {
                    mka.v(-1);
                    return;
                } else {
                    mka.v(i3);
                    return;
                }
        }
    }
}
