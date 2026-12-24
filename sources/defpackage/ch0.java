package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ch0 implements Runnable {
    public final byte a;
    public final h8c b;
    public final Context c;

    public ch0(yq3 yq3Var, h8c h8cVar, Context context) {
        this.a = (byte) 1;
        this.b = h8cVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h8c h8cVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new tib(context, h8cVar).show();
                return;
            case 1:
                ef[] efVarArr = new ef[1];
                SpannableStringBuilder U2 = cn.U2(cn.L2(xo6.M0(2131754128, null), h8cVar, new sk0(efVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(U2);
                while (matcher.find()) {
                    U2.setSpan(new pm(efVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                String M0 = xo6.M0(2131754127, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = U2;
                alertDialog$Builder.j(xo6.M0(2131754129, null), null);
                efVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                ied.V0(context, h8cVar);
                return;
        }
    }

    public ch0(Context context, h8c h8cVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = h8cVar;
    }
}
