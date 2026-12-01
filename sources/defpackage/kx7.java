package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class kx7 implements vhc {
    public final int a;
    public final TL_stars.TL_starGiftUnique b;
    public final TLRPC.InputPeer c;
    public final TLRPC.TL_textWithEntities d;
    public final boolean e;
    public final long f;
    public final uw7 g;
    public final Context h;
    public final long i;
    public final atb j;
    public final uwa k;
    public final p31 l;
    public final vwa m;
    public final wwa n;
    public final long o;

    public kx7(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, uw7 uw7Var, Context context, long j2, atb atbVar, uwa uwaVar, p31 p31Var, vwa vwaVar, wwa wwaVar, long j3) {
        this.a = i;
        this.b = tL_starGiftUnique;
        this.c = inputPeer;
        this.d = tL_textWithEntities;
        this.e = z;
        this.f = j;
        this.g = uw7Var;
        this.h = context;
        this.i = j2;
        this.j = atbVar;
        this.k = uwaVar;
        this.l = p31Var;
        this.m = vwaVar;
        this.n = wwaVar;
        this.o = j3;
    }

    @Override
    public final void a(Object obj) {
        final vhc vhcVar = (vhc) obj;
        final long j = this.f;
        final uw7 uw7Var = this.g;
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.b;
        final Context context = this.h;
        final int i = this.a;
        final long j2 = this.i;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.d;
        final boolean z = this.e;
        final atb atbVar = this.j;
        final uwa uwaVar = this.k;
        final p31 p31Var = this.l;
        final vwa vwaVar = this.m;
        final wwa wwaVar = this.n;
        final long j3 = this.o;
        qx7.r(i, tL_starGiftUnique, this.c, tL_textWithEntities, z, j, null, new ohc() {
            @Override
            public final void a(Object obj2, Object obj3) {
                p55 p55Var = (p55) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                vhc vhcVar2 = vhcVar;
                if (p55Var != null && p55Var.b == j) {
                    vhcVar2.a(p55Var);
                    return;
                }
                vhcVar2.a(null);
                uw7 uw7Var2 = uw7Var;
                Context context2 = context;
                int i2 = i;
                atb atbVar2 = atbVar;
                if (p55Var == null && (tL_error == null || !"STARGIFT_ONCHAIN_PRICE_CHANGED".equals(tL_error.text))) {
                    qx7.w(context2, i2, atbVar2, uw7Var2.j(), tL_error, j3);
                    return;
                }
                uw7Var2.dismiss();
                String M0 = ue6.M0(2131749379, null);
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                qx7.v(tL_starGiftUnique2, M0);
                qx7.e(context2, i2, tL_starGiftUnique2, j2, tL_textWithEntities, z, atbVar2, uwaVar, p31Var, vwaVar, wwaVar);
            }
        });
    }
}
