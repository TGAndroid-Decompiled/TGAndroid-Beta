package defpackage;

import android.content.DialogInterface;
import org.telegram.messenger.MediaController;
public final class j5 implements DialogInterface.OnDismissListener {
    public final byte a;

    public j5(boolean[] zArr) {
        this.a = (byte) 1;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.a) {
            case 0:
                rzg.a = false;
                return;
            case 1:
                return;
            case 2:
                f9i.a.edit().putInt("dismissed_count", f9i.a.getInt("dismissed_count", 0) + 1).apply();
                return;
            case 3:
            case 4:
                return;
            case 5:
                MediaController.Q1 = false;
                return;
            case 6:
                return;
            default:
                q9g.i = false;
                return;
        }
    }

    public j5(ud udVar, boolean[] zArr, byte b) {
        this.a = b;
    }

    public j5(byte b) {
        this.a = b;
    }

    private final void a(DialogInterface dialogInterface) {
    }

    private final void b(DialogInterface dialogInterface) {
    }

    private final void c(DialogInterface dialogInterface) {
    }

    private final void d(DialogInterface dialogInterface) {
    }
}
