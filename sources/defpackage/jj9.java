package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class jj9 implements Runnable {
    public final byte a;
    public final e b;
    public final Context c;
    public final iwb d;
    public final wx9 e;

    public jj9(e eVar, Context context, iwb iwbVar, wx9 wx9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = iwbVar;
        this.e = wx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wx9 wx9Var = this.e;
        iwb iwbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                m41.b0(eVar).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new ih1(context, (byte) 11), iwbVar)).j();
                bm.f3(wx9Var);
                return;
            case 1:
                m41.b0(eVar).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new ih1(context, (byte) 9), iwbVar)).j();
                bm.f3(wx9Var);
                return;
            default:
                m41.b0(eVar).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new ih1(context, (byte) 14), iwbVar)).j();
                bm.f3(wx9Var);
                return;
        }
    }
}
