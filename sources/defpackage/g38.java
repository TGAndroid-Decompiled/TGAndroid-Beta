package defpackage;

import org.telegram.messenger.voip.OpusDred;
public final class g38 implements Runnable {
    public final byte a = 1;
    public final xw7 b;
    public final tw7[] c;

    public g38(xw7 xw7Var, tw7[] tw7VarArr) {
        this.b = xw7Var;
        this.c = tw7VarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tw7[] tw7VarArr = this.c;
        xw7 xw7Var = this.b;
        switch (b) {
            case 0:
                tw7 tw7Var = tw7VarArr[0];
                if (tw7Var != null) {
                    xw7Var.n(tw7Var, 1);
                    tw7VarArr[0] = null;
                    return;
                }
                return;
            default:
                OpusDred.lambda$loadDocument$12(xw7Var, tw7VarArr);
                return;
        }
    }

    public g38(tw7[] tw7VarArr, xw7 xw7Var) {
        this.c = tw7VarArr;
        this.b = xw7Var;
    }
}
