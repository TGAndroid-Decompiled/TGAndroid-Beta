package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pf0 implements Runnable {
    public final byte a;
    public final iwb b;
    public final Context c;

    public pf0(tm3 tm3Var, iwb iwbVar, Context context) {
        this.a = (byte) 1;
        this.b = iwbVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iwb iwbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new o7b(context, iwbVar).show();
                return;
            case 1:
                de[] deVarArr = new de[1];
                SpannableStringBuilder T2 = bm.T2(bm.K2(kh6.M0(2131754160, null), iwbVar, new fj0(deVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(T2);
                while (matcher.find()) {
                    T2.setSpan(new ol(deVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
                String M0 = kh6.M0(2131754159, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = T2;
                alertDialog$Builder.j(kh6.M0(2131754161, null), null);
                deVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                ozc.N0(context, iwbVar);
                return;
        }
    }

    public pf0(Context context, iwb iwbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = iwbVar;
    }
}
