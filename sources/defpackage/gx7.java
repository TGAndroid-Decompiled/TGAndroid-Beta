package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class gx7 implements phc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final qw7 g;
    public final Context h;
    public final long i;
    public final vsb j;
    public final qwa k;
    public final p31 l;
    public final rwa m;
    public final swa n;
    public final long o;

    public gx7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, qw7 qw7Var, Context context, long j2, vsb vsbVar, qwa qwaVar, p31 p31Var, rwa rwaVar, swa swaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = qw7Var;
        this.h = context;
        this.i = j2;
        this.j = vsbVar;
        this.k = qwaVar;
        this.l = p31Var;
        this.m = rwaVar;
        this.n = swaVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        final phc phcVar = (phc) obj;
        final long j = this.f;
        final qw7 qw7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final vsb vsbVar = this.j;
        final qwa qwaVar = this.k;
        final p31 p31Var = this.l;
        final rwa rwaVar = this.m;
        final swa swaVar = this.n;
        final long j3 = this.o;
        mx7.r(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new ihc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                p55 p55Var = (p55) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                phc phcVar2 = phcVar;
                if (p55Var != null && p55Var.b == j) {
                    phcVar2.a(p55Var);
                    return;
                }
                phcVar2.a(null);
                qw7 qw7Var2 = qw7Var;
                Context context2 = context;
                int i2 = i;
                vsb vsbVar2 = vsbVar;
                if (p55Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    mx7.w(context2, i2, vsbVar2, qw7Var2.j(), tL_error, j3);
                    return;
                }
                qw7Var2.dismiss();
                String M0 = ue6.M0(2131749379, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                mx7.v(tL_starGiftUnique2, M0);
                mx7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, vsbVar2, qwaVar, p31Var, rwaVar, swaVar);
            }
        });
    }
}
