package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ProfileActivity;
public final class b09 implements Runnable {
    public final byte a;
    public final k2d b;

    public b09(k2d k2dVar, byte b) {
        this.a = b;
        this.b = k2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k2d k2dVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                nm.g("@" + faf.p(k2dVar));
                return;
            case 1:
                fw8.c1(new ArrayList(Arrays.asList(k2dVar)));
                return;
            case 2:
                fw8.c1(new ArrayList(Arrays.asList(k2dVar)));
                return;
            default:
                fw8.c1(new ArrayList(Arrays.asList(k2dVar)));
                return;
        }
    }
}
