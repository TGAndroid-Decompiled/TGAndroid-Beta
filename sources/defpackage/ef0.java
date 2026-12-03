package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ef0 implements Runnable {
    public final byte a;
    public final rtb b;
    public final Context c;

    public ef0(jm3 jm3Var, rtb rtbVar, Context context) {
        this.a = (byte) 1;
        this.b = rtbVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rtb rtbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new v4b(context, rtbVar).show();
                return;
            case 1:
                pd[] pdVarArr = new pd[1];
                SpannableStringBuilder R2 = ol.R2(ol.I2(of6.M0(2131754160, null), rtbVar, new ui0(pdVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(R2);
                while (matcher.find()) {
                    R2.setSpan(new bl(pdVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
                String M0 = of6.M0(2131754159, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = R2;
                alertDialog$Builder.j(of6.M0(2131754161, null), null);
                pdVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                xwc.N0(context, rtbVar);
                return;
        }
    }

    public ef0(Context context, rtb rtbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = rtbVar;
    }
}
