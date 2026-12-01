package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class jx7 implements shc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final tw7 g;
    public final Context h;
    public final long i;
    public final ysb j;
    public final twa k;
    public final p31 l;
    public final uwa m;
    public final vwa n;
    public final long o;

    public jx7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, tw7 tw7Var, Context context, long j2, ysb ysbVar, twa twaVar, p31 p31Var, uwa uwaVar, vwa vwaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = tw7Var;
        this.h = context;
        this.i = j2;
        this.j = ysbVar;
        this.k = twaVar;
        this.l = p31Var;
        this.m = uwaVar;
        this.n = vwaVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        final shc shcVar = (shc) obj;
        final long j = this.f;
        final tw7 tw7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final ysb ysbVar = this.j;
        final twa twaVar = this.k;
        final p31 p31Var = this.l;
        final uwa uwaVar = this.m;
        final vwa vwaVar = this.n;
        final long j3 = this.o;
        px7.r(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new lhc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                q55 q55Var = (q55) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                shc shcVar2 = shcVar;
                if (q55Var != null && q55Var.b == j) {
                    shcVar2.a(q55Var);
                    return;
                }
                shcVar2.a(null);
                tw7 tw7Var2 = tw7Var;
                Context context2 = context;
                int i2 = i;
                ysb ysbVar2 = ysbVar;
                if (q55Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    px7.w(context2, i2, ysbVar2, tw7Var2.j(), tL_error, j3);
                    return;
                }
                tw7Var2.dismiss();
                String M0 = ve6.M0(2131749379, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                px7.v(tL_starGiftUnique2, M0);
                px7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, ysbVar2, twaVar, p31Var, uwaVar, vwaVar);
            }
        });
    }
}
