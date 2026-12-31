package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.ui.ProfileActivity;
public final class bv8 implements Runnable {
    public final byte a;
    public final s8d b;

    public bv8(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                pm.g("@" + iif.p(s8dVar));
                return;
            case 1:
                gr8.c1(new ArrayList(Arrays.asList(s8dVar)));
                return;
            case 2:
                gr8.c1(new ArrayList(Arrays.asList(s8dVar)));
                return;
            default:
                gr8.c1(new ArrayList(Arrays.asList(s8dVar)));
                return;
        }
    }
}
