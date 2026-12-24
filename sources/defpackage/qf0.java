package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qf0 implements Runnable {
    public final byte a;
    public final k0c b;
    public final Context c;

    public qf0(fn3 fn3Var, k0c k0cVar, Context context) {
        this.a = (byte) 1;
        this.b = k0cVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k0c k0cVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new vab(context, k0cVar).show();
                return;
            case 1:
                de[] deVarArr = new de[1];
                SpannableStringBuilder U2 = bm.U2(bm.L2(wi6.M0(2131754160, null), k0cVar, new gj0(deVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(U2);
                while (matcher.find()) {
                    U2.setSpan(new ol(deVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context);
                String M0 = wi6.M0(2131754159, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = U2;
                alertDialog$Builder.j(wi6.M0(2131754161, null), null);
                deVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                s4d.O0(context, k0cVar);
                return;
        }
    }

    public qf0(Context context, k0c k0cVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = k0cVar;
    }
}
