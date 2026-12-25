package defpackage;

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;
public final class c69 implements IntSupplier {
    public final byte a;
    public final r28 b;

    public c69(r28 r28Var, byte b) {
        this.a = b;
        this.b = r28Var;
    }

    @Override
    public final int getAsInt() {
        byte b = this.a;
        r28 r28Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                u89 u89Var = ((ProfileActivity) r28Var).g1;
                if (u89Var != null && u89Var.c) {
                    return u89Var.f;
                }
                return 0;
            default:
                return mr2.f(((f8a) r28Var).X, -1290001879, 1375731712);
        }
    }
}
