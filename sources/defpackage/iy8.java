package defpackage;

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;
public final class iy8 implements IntSupplier {
    public final byte a;
    public final uv7 b;

    public iy8(uv7 uv7Var, byte b) {
        this.a = b;
        this.b = uv7Var;
    }

    @Override
    public final int getAsInt() {
        byte b = this.a;
        uv7 uv7Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                v09 v09Var = ((ProfileActivity) uv7Var).g1;
                if (v09Var != null && v09Var.c) {
                    return v09Var.f;
                }
                return 0;
            default:
                return ro2.f(((kz9) uv7Var).X, -1290001879, 1375731712);
        }
    }
}
