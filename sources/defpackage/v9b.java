package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public final class v9b implements yvc {
    public final pcb a;
    public final long b;
    public final k21 c;
    public final long d;
    public final TL_stars.TL_starGiftUnique e;
    public final TL_wallet.nftItem f;
    public final y65 g;
    public final boolean h;
    public final String i;

    public v9b(pcb pcbVar, long j, k21 k21Var, long j2, TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_wallet.nftItem nftitem, y65 y65Var, boolean z, String str) {
        this.a = pcbVar;
        this.b = j;
        this.c = k21Var;
        this.d = j2;
        this.e = tL_starGiftUnique;
        this.f = nftitem;
        this.g = y65Var;
        this.h = z;
        this.i = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        yvc yvcVar;
        String message;
        TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
        long max = Math.max(0L, this.b) + stargiftdepositpayload.amount;
        pcb pcbVar = this.a;
        int i = (c.D(pcbVar.a).A() > max ? 1 : (c.D(pcbVar.a).A() == max ? 0 : -1));
        k21 k21Var = this.c;
        py1 py1Var = null;
        if (i < 0) {
            k21Var.b();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pcbVar.K0, pcbVar.getContext());
            String M0 = on6.M0(2131742581, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.V(null, null, 2131742580, c.r(max, false));
            alertDialog$Builder.g(on6.M0(2131742579, null), null);
            alertDialog$Builder.j(on6.M0(2131742423, null), new l9b(pcbVar, (byte) 1));
            alertDialog$Builder.o();
            return;
        }
        final long j = this.d;
        if (j > 0) {
            user = ep7.s1(pcbVar.a).X1(Long.valueOf(j));
        } else {
            user = null;
        }
        final long e = ztc.h(pcbVar.a).e();
        final TL_stars.TL_starGiftUnique tL_starGiftUnique = this.e;
        final TLRPC.Document document = tL_starGiftUnique.getDocument();
        final int i2 = pcbVar.a;
        c D = c.D(i2);
        a08 a08Var = new a08(pcbVar, k21Var, this.g, (byte) 11);
        int i3 = (j > e ? 1 : (j == e ? 0 : -1));
        final boolean z = this.h;
        final String str = this.i;
        if (i3 != 0) {
            if (z) {
                yvcVar = null;
            } else {
                yvcVar = new yvc() {
                    @Override
                    public final void a(Object obj2) {
                        Object a0;
                        Boolean bool = (Boolean) obj2;
                        if (bool.booleanValue()) {
                            afb.v(i2, false).M(e);
                        }
                        boolean booleanValue = bool.booleanValue();
                        String str2 = str;
                        if (booleanValue) {
                            a0 = cm.V2(on6.a0(null, null, 2131749811, str2, gl3.s(j)));
                        } else {
                            a0 = on6.a0(null, null, 2131749527, str2);
                        }
                        cm.f3(new eza((Object) null, document, a0, (byte) 9));
                    }
                };
            }
        } else {
            yvcVar = new yvc() {
                @Override
                public final void a(Object obj2) {
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    TLRPC.Document document2 = document;
                    if (!booleanValue) {
                        if (!z) {
                            cm.f3(new eza((Object) null, document2, on6.a0(null, null, 2131749527, str), (byte) 9));
                            return;
                        }
                        return;
                    }
                    int i4 = i2;
                    afb v = afb.v(i4, false);
                    long j2 = e;
                    v.M(j2);
                    String str2 = tL_starGiftUnique.slug;
                    HashMap hashMap = j88.a;
                    if (!TextUtils.isEmpty(str2)) {
                        cm.g3(new pq1(i4, 0, str2, false), j88.c[0]);
                    }
                    cm.f3(new eza(new qb7((byte) 3, j2), document2, on6.M0(2131750027, null), (byte) 9));
                }
            };
        }
        try {
            int indexOf = stargiftdepositpayload.nft_address.indexOf(58);
            String str2 = stargiftdepositpayload.nft_address;
            if (indexOf >= 0) {
                str2 = c.i0(str2, true);
            }
            String str3 = str2;
            vf5 i4 = c.i(stargiftdepositpayload);
            if (yvcVar != null) {
                py1Var = new py1(D, yvcVar, (byte) 28);
            }
            D.s0(user, str3, 0L, null, null, this.f, null, a08Var, py1Var, i4, null, null);
        } catch (Exception e2) {
            c.n("depositNFT: invalid payload", e2);
            if (e2.getMessage() == null) {
                message = "NULL_ERROR";
            } else {
                message = e2.getMessage();
            }
            a08Var.a(message);
        }
    }
}
