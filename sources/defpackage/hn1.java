package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
public final class hn1 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final tw7 e;

    public hn1(zv1 zv1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = zv1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        byte b = this.a;
        int i = 2131751870;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        tw7 tw7Var = this.e;
        switch (b) {
            case 0:
                ((zv1) tw7Var).b9(j, z2, z);
                return;
            case 1:
                gq2 gq2Var = (gq2) tw7Var;
                String M0 = wi6.M0(2131751871, null);
                if (z2) {
                    i = 2131751873;
                } else if (z) {
                    i = 2131751872;
                }
                dk.s0(gq2Var, M0, wi6.M0(i, null), wi6.M0(2131745913, null), true, new aq2(gq2Var, j, (byte) 0));
                return;
            case 2:
                gr2 gr2Var = (gr2) tw7Var;
                Context context = gr2Var.getContext();
                k0c k0cVar = gr2Var.H0;
                String M02 = wi6.M0(2131751871, null);
                if (z2) {
                    i = 2131751873;
                } else if (z) {
                    i = 2131751872;
                }
                de M = dk.M(context, k0cVar, M02, wi6.M0(i, null), wi6.M0(2131745913, null), new hu(gr2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, null);
                    return;
                }
                return;
            default:
                pk7 pk7Var = (pk7) tw7Var;
                if (z2) {
                    arrayList = pk7Var.o0;
                } else {
                    arrayList = pk7Var.n0;
                }
                if (z) {
                    if (!arrayList.contains(Long.valueOf(j))) {
                        arrayList.add(Long.valueOf(j));
                        return;
                    }
                    return;
                }
                arrayList.remove(Long.valueOf(j));
                return;
        }
    }

    public hn1(tw7 tw7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = tw7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}
