package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLObject;
public final class ez7 implements rjf {
    public final byte a = 1;
    public final long b;
    public final nxc c;
    public final Context d;
    public final int e;
    public final wue f;
    public final String g;
    public final Runnable h;

    public ez7(long j, nxc nxcVar, Context context, int i, wue wueVar, String str, rua ruaVar) {
        this.b = j;
        this.c = nxcVar;
        this.d = context;
        this.e = i;
        this.f = wueVar;
        this.g = str;
        this.h = ruaVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                rua ruaVar = (rua) runnable;
                t75 t75Var = (t75) obj;
                Boolean bool = (Boolean) obj2;
                ?? tLObject = new TLObject();
                xk xkVar = xk.b;
                nxc nxcVar = this.c;
                long j = roe.c(nxcVar, xkVar).b;
                if (j > 0) {
                    tLObject.flags |= 1;
                    tLObject.old_price = j;
                }
                long j2 = this.b;
                tLObject.new_price = j2;
                t75Var.h = tLObject;
                t75Var.i = nxcVar;
                Context context = this.d;
                int i4 = this.e;
                wue wueVar = this.f;
                ly7 ly7Var = new ly7(context, i4, nxcVar, wueVar);
                String M0 = rf6.M0(2131750142, null);
                String n = mz7.n(j2);
                String str = this.g;
                ly7Var.c1(pm.X2(rf6.a0(null, null, 2131749517, str, n)), M0);
                String M02 = rf6.M0(2131749396, null);
                SpannableStringBuilder o = mz7.o(j2);
                mqe mqeVar = ly7Var.X1;
                mqeVar.g(M02, o, null, null);
                mz7.c(ly7Var, j2, mz7.h(nxcVar), wueVar);
                mqeVar.g(rf6.M0(2131749401, null), mz7.l(t75Var.b), null, null);
                ly7Var.Z0(rf6.M0(2131750142, null));
                ly7Var.o2 = 2131749476;
                ly7Var.a1(t75Var);
                ly7Var.Y0(new t00(ruaVar, nxcVar, str, i4, j2, (byte) 9), new qbf(nxcVar, str, j2, (byte) 6), new zy7(context, i4, wueVar, ly7Var, bool, (byte) 2));
                ly7Var.show();
                return;
            default:
                rua ruaVar2 = (rua) runnable;
                t75 t75Var2 = (t75) obj;
                Boolean bool2 = (Boolean) obj2;
                ?? tLObject2 = new TLObject();
                long j3 = this.b;
                tLObject2.new_price = j3;
                t75Var2.h = tLObject2;
                nxc nxcVar2 = this.c;
                t75Var2.i = nxcVar2;
                Context context2 = this.d;
                int i5 = this.e;
                wue wueVar2 = this.f;
                ly7 ly7Var2 = new ly7(context2, i5, nxcVar2, wueVar2);
                if (bool2.booleanValue()) {
                    i = 2131749390;
                } else {
                    i = 2131749377;
                }
                String M03 = rf6.M0(i, null);
                if (bool2.booleanValue()) {
                    i2 = 2131749389;
                } else {
                    i2 = 2131749391;
                }
                int i6 = i2;
                String n2 = mz7.n(j3);
                String str2 = this.g;
                ly7Var2.c1(pm.X2(rf6.a0(null, null, i6, str2, n2)), M03);
                String M04 = rf6.M0(2131749396, null);
                SpannableStringBuilder o2 = mz7.o(j3);
                mqe mqeVar2 = ly7Var2.X1;
                mqeVar2.g(M04, o2, null, null);
                mz7.c(ly7Var2, j3, mz7.h(nxcVar2), wueVar2);
                mqeVar2.g(rf6.M0(2131749401, null), mz7.l(t75Var2.b), null, null);
                mz7.b(ly7Var2, nxcVar2);
                if (bool2.booleanValue()) {
                    i3 = 2131749385;
                } else {
                    i3 = 2131749388;
                }
                ly7Var2.b1(rf6.M0(i3, null));
                ly7Var2.Z0(rf6.M0(2131749392, null));
                ly7Var2.o2 = 2131749476;
                ly7Var2.a1(t75Var2);
                ly7Var2.Y0(new yi(ruaVar2, nxcVar2, bool2, str2, i5, j3, (byte) 4), new av6(nxcVar2, bool2, str2, (byte) 4), new zy7(context2, i5, wueVar2, ly7Var2, bool2, (byte) 3));
                ly7Var2.show();
                return;
        }
    }

    public ez7(nxc nxcVar, long j, Context context, int i, wue wueVar, String str, rua ruaVar) {
        this.c = nxcVar;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = wueVar;
        this.g = str;
        this.h = ruaVar;
    }
}
