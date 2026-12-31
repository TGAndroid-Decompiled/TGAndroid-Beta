package defpackage;

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;
public final class av8 implements IntSupplier {
    public final byte a;
    public final ss7 b;

    public av8(ss7 ss7Var, byte b) {
        this.a = b;
        this.b = ss7Var;
    }

    @Override
    public final int getAsInt() {
        byte b = this.a;
        ss7 ss7Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                jx8 jx8Var = ((ProfileActivity) ss7Var).g1;
                if (jx8Var != null && jx8Var.c) {
                    return jx8Var.f;
                }
                return 0;
            default:
                return en2.f(((ev9) ss7Var).X, -1290001879, 1375731712);
        }
    }
}
