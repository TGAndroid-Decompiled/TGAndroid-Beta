package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ff0 implements Runnable {
    public final byte a;
    public final hvb b;
    public final Context c;

    public ff0(jm3 jm3Var, hvb hvbVar, Context context) {
        this.a = (byte) 1;
        this.b = hvbVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hvb hvbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new i6b(context, hvbVar).show();
                return;
            case 1:
                qd[] qdVarArr = new qd[1];
                SpannableStringBuilder S2 = pl.S2(pl.J2(ag6.M0(2131754160, null), hvbVar, new vi0(qdVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(S2);
                while (matcher.find()) {
                    S2.setSpan(new cl(qdVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
                String M0 = ag6.M0(2131754159, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = S2;
                alertDialog$Builder.j(ag6.M0(2131754161, null), null);
                qdVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                pyc.N0(context, hvbVar);
                return;
        }
    }

    public ff0(Context context, hvb hvbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = hvbVar;
    }
}
