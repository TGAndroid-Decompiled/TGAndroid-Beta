package defpackage;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import org.telegram.tgnet.TLRPC;
public final class oe implements vd, Continuation, bk7 {
    public final byte a;
    public final Runnable b;

    public oe(Runnable runnable, byte b) {
        this.a = b;
        this.b = runnable;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 9:
                runnable.run();
                return true;
            case 10:
                runnable.run();
                return true;
            case 11:
                runnable.run();
                return true;
            case 12:
                runnable.run();
                return true;
            case 13:
                runnable.run();
                return true;
            default:
                runnable.run();
                return true;
        }
    }

    @Override
    public final Object then(Task task) {
        this.b.run();
        return Tasks.forResult(null);
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                return;
            case 1:
                runnable.run();
                return;
            case 2:
                runnable.run();
                return;
            case 3:
                deVar.dismiss();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                runnable.run();
                return;
            case 5:
                runnable.run();
                return;
            case 6:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            default:
                runnable.run();
                return;
            case 7:
                runnable.run();
                return;
            case 8:
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                runnable.run();
                return;
        }
    }
}
