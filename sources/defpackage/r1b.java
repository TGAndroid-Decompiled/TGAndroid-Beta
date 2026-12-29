package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
public final class r1b implements ubf {
    public final byte a;
    public final v4b b;
    public final b48[] c;
    public final TL_stars.TL_starGiftUnique d;

    public r1b(v4b v4bVar, b48[] b48VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = b48VarArr;
        this.d = tL_starGiftUnique;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        b48[] b48VarArr = this.c;
        v4b v4bVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                b48VarArr[0].dismiss();
                Context context = v4bVar.getContext();
                int i = v4bVar.a;
                long longValue = l.longValue();
                ule uleVar = v4bVar.K0;
                w61 w61Var = v4bVar.e2;
                Objects.requireNonNull(w61Var);
                mc7 mc7Var = new mc7(w61Var, (byte) 8);
                v41 i2 = v4bVar.i();
                f1b f1bVar = new f1b(v4bVar, (byte) 11);
                HashMap hashMap = v38.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.d;
                if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.slug = tL_starGiftUnique.slug;
                    tLMethod.amount = longValue;
                    String j = v38.j(tL_starGiftUnique);
                    if (tL_starGiftUnique.onchain_sale) {
                        bool = Boolean.valueOf(tL_starGiftUnique.fixed_sale);
                    } else {
                        bool = null;
                    }
                    v38.s(context, i, tLMethod, bool, uleVar, mc7Var, i2, new k38(longValue, tL_starGiftUnique, context, i, uleVar, j, f1bVar), null);
                    return;
                }
                return;
            default:
                b48VarArr[0].dismiss();
                Context context2 = v4bVar.getContext();
                int i3 = v4bVar.a;
                long longValue2 = l.longValue();
                ule uleVar2 = v4bVar.K0;
                w61 w61Var2 = v4bVar.e2;
                Objects.requireNonNull(w61Var2);
                mc7 mc7Var2 = new mc7(w61Var2, (byte) 8);
                v41 i4 = v4bVar.i();
                f1b f1bVar2 = new f1b(v4bVar, (byte) 9);
                HashMap hashMap2 = v38.a;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = this.d;
                if (!TextUtils.isEmpty(tL_starGiftUnique2.slug)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.slug = tL_starGiftUnique2.slug;
                    tLMethod2.amount = longValue2;
                    v38.s(context2, i3, tLMethod2, Boolean.TRUE, uleVar2, mc7Var2, i4, new k38(tL_starGiftUnique2, longValue2, context2, i3, uleVar2, v38.j(tL_starGiftUnique2), f1bVar2), null);
                    return;
                }
                return;
        }
    }
}
