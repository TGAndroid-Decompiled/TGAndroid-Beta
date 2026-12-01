package defpackage;

import android.content.Context;
public final class uw7 implements shc {
    public final byte a;
    public final Context b;
    public final int c;
    public final ysb d;
    public final tw7 e;

    public uw7(Context context, int i, ysb ysbVar, tw7 tw7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = ysbVar;
        this.e = tw7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        tw7 tw7Var = this.e;
        switch (b) {
            case 0:
                p31 j = tw7Var.j();
                px7.t(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                p31 j2 = tw7Var.j();
                px7.t(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
