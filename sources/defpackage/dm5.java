package defpackage;

import android.os.SystemClock;
import java.util.List;
public final class dm5 extends fi0 {
    public int h;

    @Override
    public final void b(long j, long j2, long j3, List list, bs6[] bs6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!a(this.h, elapsedRealtime)) {
            return;
        }
        for (int i = this.b - 1; i >= 0; i--) {
            if (!a(i, elapsedRealtime)) {
                this.h = i;
                return;
            }
        }
        xpb.b();
    }

    @Override
    public final int d() {
        return this.h;
    }

    @Override
    public final int o() {
        return 0;
    }

    @Override
    public final Object r() {
        return null;
    }
}
