package defpackage;

import java.util.ListIterator;
public final class nw7 extends x26 implements ku4 {
    public final byte b;
    public final tw7 c;

    public nw7(tw7 tw7Var, byte b) {
        super(0);
        this.b = b;
        this.c = tw7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        gfc gfcVar = gfc.a;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                tw7Var.a();
                return gfcVar;
            case 1:
                us4 us4Var = tw7Var.c;
                if (us4Var == null) {
                    ws wsVar = tw7Var.b;
                    ListIterator listIterator = wsVar.listIterator(wsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((us4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    us4Var = r3;
                }
                tw7Var.c = null;
                if (us4Var != null) {
                    us4Var.a();
                }
                return gfcVar;
            default:
                tw7Var.a();
                return gfcVar;
        }
    }
}
