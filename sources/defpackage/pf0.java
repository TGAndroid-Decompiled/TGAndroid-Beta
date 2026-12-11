package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pf0 implements Runnable {
    public final byte a;
    public final ewb b;
    public final Context c;

    public pf0(sm3 sm3Var, ewb ewbVar, Context context) {
        this.a = (byte) 1;
        this.b = ewbVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ewb ewbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new j7b(context, ewbVar).show();
                return;
            case 1:
                ce[] ceVarArr = new ce[1];
                SpannableStringBuilder T2 = am.T2(am.K2(jh6.M0(2131754160, null), ewbVar, new gj0(ceVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(T2);
                while (matcher.find()) {
                    T2.setSpan(new nl(ceVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
                String M0 = jh6.M0(2131754159, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = T2;
                alertDialog$Builder.j(jh6.M0(2131754161, null), null);
                ceVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                hzc.O0(context, ewbVar);
                return;
        }
    }

    public pf0(Context context, ewb ewbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = ewbVar;
    }
}
