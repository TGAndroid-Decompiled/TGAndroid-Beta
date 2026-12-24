package defpackage;

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;
public final class l09 implements IntSupplier {
    public final byte a;
    public final tw7 b;

    public l09(tw7 tw7Var, byte b) {
        this.a = b;
        this.b = tw7Var;
    }

    @Override
    public final int getAsInt() {
        byte b = this.a;
        tw7 tw7Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.g7;
                b39 b39Var = ((ProfileActivity) tw7Var).d1;
                if (b39Var != null && b39Var.c) {
                    return b39Var.f;
                }
                return 0;
            default:
                return fp2.f(((y1a) tw7Var).U, -1290001879, 1375731712);
        }
    }
}
