package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qf0 implements Runnable {
    public final byte a;
    public final ayb b;
    public final Context c;

    public qf0(fn3 fn3Var, ayb aybVar, Context context) {
        this.a = (byte) 1;
        this.b = aybVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ayb aybVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new a9b(context, aybVar).show();
                return;
            case 1:
                de[] deVarArr = new de[1];
                SpannableStringBuilder T2 = bm.T2(bm.K2(ii6.M0(2131754160, null), aybVar, new gj0(deVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(T2);
                while (matcher.find()) {
                    T2.setSpan(new ol(deVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context);
                String M0 = ii6.M0(2131754159, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = T2;
                alertDialog$Builder.j(ii6.M0(2131754161, null), null);
                deVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                k1d.O0(context, aybVar);
                return;
        }
    }

    public qf0(Context context, ayb aybVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = aybVar;
    }
}
