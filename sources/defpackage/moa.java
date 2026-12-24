package defpackage;

import android.view.View;
public final class moa implements sv3 {
    public final byte a;
    public final int[] b;
    public final tw7 c;
    public final View d;

    public moa(tw7 tw7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = tw7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                ((tpa) tw7Var).G0((wpa) view, iArr, f / 1000.0f);
                return;
            default:
                ((bpa) tw7Var).d.G0(view, iArr, f / 1000.0f);
                return;
        }
    }
}
