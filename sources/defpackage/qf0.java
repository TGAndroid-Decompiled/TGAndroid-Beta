package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qf0 implements Runnable {
    public final byte a;
    public final rxb b;
    public final Context c;

    public qf0(fn3 fn3Var, rxb rxbVar, Context context) {
        this.a = (byte) 1;
        this.b = rxbVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rxb rxbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new w8b(context, rxbVar).show();
                return;
            case 1:
                de[] deVarArr = new de[1];
                SpannableStringBuilder T2 = bm.T2(bm.K2(fi6.M0(2131754160, null), rxbVar, new gj0(deVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(T2);
                while (matcher.find()) {
                    T2.setSpan(new ol(deVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
                String M0 = fi6.M0(2131754159, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = T2;
                alertDialog$Builder.j(fi6.M0(2131754161, null), null);
                deVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                z0d.O0(context, rxbVar);
                return;
        }
    }

    public qf0(Context context, rxb rxbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = rxbVar;
    }
}
