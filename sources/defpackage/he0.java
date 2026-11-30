package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class he0 implements Runnable {
    public final byte a;
    public final trb b;
    public final Context c;

    public he0(yk3 yk3Var, trb trbVar, Context context) {
        this.a = (byte) 1;
        this.b = trbVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        trb trbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new y2b(context, trbVar).show();
                return;
            case 1:
                id[] idVarArr = new id[1];
                SpannableStringBuilder R2 = hl.R2(hl.I2(xd6.M0(2131754160, null), trbVar, new xh0(idVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(R2);
                while (matcher.find()) {
                    R2.setSpan(new uk(idVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
                String M0 = xd6.M0(2131754159, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = R2;
                alertDialog$Builder.j(xd6.M0(2131754161, null), null);
                idVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                zuc.M0(context, trbVar);
                return;
        }
    }

    public he0(Context context, trb trbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = trbVar;
    }
}
