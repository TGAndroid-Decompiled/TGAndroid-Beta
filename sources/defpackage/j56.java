package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class j56 implements Runnable {
    public final byte a;
    public final re2 b;
    public final l5 c;
    public final long d;
    public final e e;

    public j56(re2 re2Var, l5 l5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = re2Var;
        this.c = l5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new j56(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                l5 l5Var = this.c;
                int i = l5Var.a;
                gg7 w1 = gg7.w1(i);
                long j = this.d;
                long j2 = -j;
                boolean z = false;
                ed2 i1 = w1.i1(j2, false, null);
                iqb O0 = gg7.w1(i).O0(Long.valueOf(j2));
                gg7.w1(i).n1(j);
                pei.l(O0, null, false, Boolean.valueOf((i1 == null || !i1.b.rtmp_stream) ? true : true), (LaunchActivity) this.b.h, this.e, l5Var);
                return;
        }
    }
}
