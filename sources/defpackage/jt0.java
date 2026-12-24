package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jt0 implements tw7 {
    public final long a;
    public final tw7[] b;
    public final int c;
    public final gt0 d;

    public jt0(long j, tw7[] tw7VarArr, int i, gt0 gt0Var) {
        this.a = j;
        this.b = tw7VarArr;
        this.c = i;
        this.d = gt0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kp6 kp6Var;
        int i3 = xw7.y0;
        if (i == i3 && (kp6Var = (kp6) objArr[0]) != null) {
            long j = this.a;
            if (kp6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) kp6Var.f(j);
                tw7[] tw7VarArr = this.b;
                if (tw7VarArr[0] != null) {
                    xw7.f(this.c).n(tw7VarArr[0], i3);
                    tw7VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}
