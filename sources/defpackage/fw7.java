package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class fw7 implements ngc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final pv7 g;
    public final Context h;
    public final long i;
    public final trb j;
    public final pva k;
    public final e31 l;
    public final qva m;
    public final rva n;
    public final long o;

    public fw7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, pv7 pv7Var, Context context, long j2, trb trbVar, pva pvaVar, e31 e31Var, qva qvaVar, rva rvaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = pv7Var;
        this.h = context;
        this.i = j2;
        this.j = trbVar;
        this.k = pvaVar;
        this.l = e31Var;
        this.m = qvaVar;
        this.n = rvaVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        final ngc ngcVar = (ngc) obj;
        final long j = this.f;
        final pv7 pv7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final trb trbVar = this.j;
        final pva pvaVar = this.k;
        final e31 e31Var = this.l;
        final qva qvaVar = this.m;
        final rva rvaVar = this.n;
        final long j3 = this.o;
        lw7.r(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new ggc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                s45 s45Var = (s45) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                ngc ngcVar2 = ngcVar;
                if (s45Var != null && s45Var.b == j) {
                    ngcVar2.a(s45Var);
                    return;
                }
                ngcVar2.a(null);
                pv7 pv7Var2 = pv7Var;
                Context context2 = context;
                int i2 = i;
                trb trbVar2 = trbVar;
                if (s45Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    lw7.w(context2, i2, trbVar2, pv7Var2.j(), tL_error, j3);
                    return;
                }
                pv7Var2.dismiss();
                String M0 = xd6.M0(2131749379, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                lw7.v(tL_starGiftUnique2, M0);
                lw7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, trbVar2, pvaVar, e31Var, qvaVar, rvaVar);
            }
        });
    }
}
