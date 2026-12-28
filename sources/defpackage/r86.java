package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r86 implements Runnable {
    public final byte a;
    public final ag2 b;
    public final j5 c;
    public final long d;
    public final e e;

    public r86(ag2 ag2Var, j5 j5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = ag2Var;
        this.c = j5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new r86(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                j5 j5Var = this.c;
                int i = j5Var.a;
                gj7 w1 = gj7.w1(i);
                long j = this.d;
                long j2 = -j;
                boolean z = false;
                ne2 i1 = w1.i1(j2, false, null);
                tub O0 = gj7.w1(i).O0(Long.valueOf(j2));
                gj7.w1(i).n1(j);
                yhf.l(O0, null, false, Boolean.valueOf((i1 == null || !i1.b.rtmp_stream) ? true : true), (LaunchActivity) this.b.h, this.e, j5Var);
                return;
        }
    }
}
