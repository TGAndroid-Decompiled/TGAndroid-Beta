package defpackage;

import android.content.DialogInterface;
public final class qk6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final vk6 b;

    public qk6(vk6 vk6Var, byte b) {
        this.a = b;
        this.b = vk6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        vk6 vk6Var = this.b;
        switch (b) {
            case 0:
                vk6Var.v0.finishFragment();
                return;
            default:
                vk6Var.v0.finishFragment();
                return;
        }
    }
}
