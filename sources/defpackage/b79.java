package defpackage;

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;
public final class b79 implements IntSupplier {
    public final byte a;
    public final f38 b;

    public b79(f38 f38Var, byte b) {
        this.a = b;
        this.b = f38Var;
    }

    @Override
    public final int getAsInt() {
        byte b = this.a;
        f38 f38Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                t99 t99Var = ((ProfileActivity) f38Var).g1;
                if (t99Var != null && t99Var.c) {
                    return t99Var.f;
                }
                return 0;
            default:
                return or2.f(((f9a) f38Var).X, -1290001879, 1375731712);
        }
    }
}
