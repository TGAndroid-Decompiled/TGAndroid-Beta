package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class pd8 implements vpc {
    public final byte a;
    public final TL_stars.TL_starGiftUnique b;
    public final long c;
    public final tw7 d;
    public final Object e;
    public final Object f;

    public pd8(tw7 tw7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = tw7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        tw7 tw7Var = this.d;
        switch (b) {
            case 0:
                ((oe8) tw7Var).I0((boolean[]) obj4, this.b, this.c, (md8) obj3, (r5b) obj, (r11) obj2);
                return;
            default:
                o6b o6bVar = (o6b) tw7Var;
                k25 k25Var = (k25) obj3;
                String str = (String) obj2;
                ((r11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    z4b z4bVar = o6bVar.L2;
                    if (z4bVar != null) {
                        if (k25Var != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z4bVar.a(this.b, this.c, z);
                    }
                    if (k25Var != null) {
                        bm.g3(new d25(k25Var, (byte) 3));
                        o6bVar.M0 = true;
                    }
                    o6bVar.dismiss();
                    return;
                }
                return;
        }
    }
}
