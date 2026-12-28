package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ProfileActivity;
public final class jy8 implements Runnable {
    public final byte a;
    public final qzc b;

    public jy8(qzc qzcVar, byte b) {
        this.a = b;
        this.b = qzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qzc qzcVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                nm.g("@" + n6f.p(qzcVar));
                return;
            case 1:
                mu8.c1(new ArrayList(Arrays.asList(qzcVar)));
                return;
            case 2:
                mu8.c1(new ArrayList(Arrays.asList(qzcVar)));
                return;
            default:
                mu8.c1(new ArrayList(Arrays.asList(qzcVar)));
                return;
        }
    }
}
