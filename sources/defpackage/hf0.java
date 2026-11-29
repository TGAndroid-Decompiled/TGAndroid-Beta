package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hf0 implements Runnable {
    public final byte a;
    public final wqb b;
    public final Context c;

    public hf0(tl3 tl3Var, wqb wqbVar, Context context) {
        this.a = (byte) 1;
        this.b = wqbVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wqb wqbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new y1b(context, wqbVar).show();
                return;
            case 1:
                ie[] ieVarArr = new ie[1];
                SpannableStringBuilder Q2 = hm.Q2(hm.H2(nd6.M0(2131754136, null), wqbVar, new xi0(ieVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(Q2);
                while (matcher.find()) {
                    Q2.setSpan(new ul(ieVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
                String M0 = nd6.M0(2131754135, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = Q2;
                alertDialog$Builder.j(nd6.M0(2131754137, null), null);
                ieVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                ytc.K0(context, wqbVar);
                return;
        }
    }

    public hf0(Context context, wqb wqbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = wqbVar;
    }
}
