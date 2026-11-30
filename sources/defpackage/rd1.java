package defpackage;

import android.database.ContentObserver;
import android.os.Handler;
import org.telegram.messenger.MediaController;
public final class rd1 extends ContentObserver {
    public final byte a;

    public rd1(Handler handler, byte b) {
        super(handler);
        this.a = b;
    }

    @Override
    public final void onChange(boolean z) {
        switch (this.a) {
            case 0:
                fo.C(fo.g());
                return;
            case 1:
                super.onChange(z);
                Runnable runnable = MediaController.Z1;
                if (runnable != null) {
                    gl.r(runnable);
                }
                uh6 uh6Var = new uh6((byte) 2);
                MediaController.Z1 = uh6Var;
                gl.e3(uh6Var, 2000L);
                return;
            case 2:
                super.onChange(z);
                Runnable runnable2 = MediaController.Z1;
                if (runnable2 != null) {
                    gl.r(runnable2);
                }
                gb6 gb6Var = new gb6(this, (byte) 13);
                MediaController.Z1 = gb6Var;
                gl.e3(gb6Var, 2000L);
                return;
            default:
                dpf.e.set(true);
                return;
        }
    }
}
