package defpackage;

import android.content.Context;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
public final class eva implements yjf {
    public final byte a;
    public final zxa b;
    public final rz7[] c;
    public final nxc d;

    public eva(zxa zxaVar, rz7[] rz7VarArr, nxc nxcVar, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = rz7VarArr;
        this.d = nxcVar;
    }

    @Override
    public final void a(Object obj) {
        Boolean bool;
        byte b = this.a;
        rz7[] rz7VarArr = this.c;
        zxa zxaVar = this.b;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                rz7VarArr[0].dismiss();
                Context context = zxaVar.getContext();
                int i = zxaVar.a;
                long longValue = l.longValue();
                wue wueVar = zxaVar.K0;
                k61 k61Var = zxaVar.e2;
                Objects.requireNonNull(k61Var);
                i87 i87Var = new i87(k61Var, (byte) 8);
                j41 j = zxaVar.j();
                rua ruaVar = new rua(zxaVar, (byte) 7);
                HashMap hashMap = mz7.a;
                nxc nxcVar = this.d;
                if (nxcVar != null && !TextUtils.isEmpty(nxcVar.slug)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.slug = nxcVar.slug;
                    tLMethod.amount = longValue;
                    String j2 = mz7.j(nxcVar);
                    if (nxcVar.onchain_sale) {
                        bool = Boolean.valueOf(nxcVar.fixed_sale);
                    } else {
                        bool = null;
                    }
                    mz7.s(context, i, tLMethod, bool, wueVar, i87Var, j, new ez7(longValue, nxcVar, context, i, wueVar, j2, ruaVar), null);
                    return;
                }
                return;
            default:
                rz7VarArr[0].dismiss();
                Context context2 = zxaVar.getContext();
                int i2 = zxaVar.a;
                long longValue2 = l.longValue();
                wue wueVar2 = zxaVar.K0;
                k61 k61Var2 = zxaVar.e2;
                Objects.requireNonNull(k61Var2);
                i87 i87Var2 = new i87(k61Var2, (byte) 8);
                j41 j3 = zxaVar.j();
                rua ruaVar2 = new rua(zxaVar, (byte) 8);
                HashMap hashMap2 = mz7.a;
                nxc nxcVar2 = this.d;
                if (!TextUtils.isEmpty(nxcVar2.slug)) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.slug = nxcVar2.slug;
                    tLMethod2.amount = longValue2;
                    mz7.s(context2, i2, tLMethod2, Boolean.TRUE, wueVar2, i87Var2, j3, new ez7(nxcVar2, longValue2, context2, i2, wueVar2, mz7.j(nxcVar2), ruaVar2), null);
                    return;
                }
                return;
        }
    }
}
