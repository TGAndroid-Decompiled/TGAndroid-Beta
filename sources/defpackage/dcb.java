package defpackage;

import android.content.DialogInterface;
public final class dcb implements DialogInterface.OnDismissListener {
    public final byte a;
    public final meb b;

    public dcb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.e2.setLoading(false);
                return;
            default:
                mebVar.e2.setLoading(false);
                return;
        }
    }
}
