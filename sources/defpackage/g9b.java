package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class g9b implements yvc {
    public final byte a;
    public final pcb b;
    public final q88[] c;
    public final TL_stars.TL_starGiftUnique d;

    public g9b(pcb pcbVar, q88[] q88VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = q88VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        q88[] q88VarArr = this.c;
        pcb pcbVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                q88VarArr[0].dismiss();
                Context context = pcbVar.getContext();
                int i = pcbVar.a;
                long longValue = l.longValue();
                f6c f6cVar = pcbVar.K0;
                f71 f71Var = pcbVar.e2;
                Objects.requireNonNull(f71Var);
                hi7 hi7Var = new hi7(f71Var, (byte) 7);
                d51 j = pcbVar.j();
                u8b u8bVar = new u8b(pcbVar, (byte) 11);
                HashMap hashMap = j88.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice.slug = tL_starGiftUnique.slug;
                    updatestargiftonchainprice.amount = longValue;
                    String j2 = j88.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    j88.s(context, i, updatestargiftonchainprice, bool, f6cVar, hi7Var, j, new y78(longValue, tL_starGiftUnique, context, i, f6cVar, j2, u8bVar), null);
                    return;
                }
                return;
            default:
                q88VarArr[0].dismiss();
                Context context2 = pcbVar.getContext();
                int i2 = pcbVar.a;
                long longValue2 = l.longValue();
                f6c f6cVar2 = pcbVar.K0;
                f71 f71Var2 = pcbVar.e2;
                Objects.requireNonNull(f71Var2);
                hi7 hi7Var2 = new hi7(f71Var2, (byte) 7);
                d51 j3 = pcbVar.j();
                u8b u8bVar2 = new u8b(pcbVar, (byte) 12);
                HashMap hashMap2 = j88.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    TL_stars.updateStarGiftOnchainPrice updatestargiftonchainprice2 = new TL_stars.updateStarGiftOnchainPrice();
                    updatestargiftonchainprice2.slug = tL_starGiftUnique2.slug;
                    updatestargiftonchainprice2.amount = longValue2;
                    j88.s(context2, i2, updatestargiftonchainprice2, Boolean.TRUE, f6cVar2, hi7Var2, j3, new y78(tL_starGiftUnique2, longValue2, context2, i2, f6cVar2, j88.j(tL_starGiftUnique2), u8bVar2), null);
                    return;
                }
                return;
        }
    }
}
