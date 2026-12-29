package defpackage;

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;
public final class a09 implements IntSupplier {
    public final byte a;
    public final ax7 b;

    public a09(ax7 ax7Var, byte b) {
        this.a = b;
        this.b = ax7Var;
    }

    @Override
    public final int getAsInt() {
        byte b = this.a;
        ax7 ax7Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                m29 m29Var = ((ProfileActivity) ax7Var).g1;
                if (m29Var != null && m29Var.c) {
                    return m29Var.f;
                }
                return 0;
            default:
                return so2.f(((d1a) ax7Var).X, -1290001879, 1375731712);
        }
    }
}
