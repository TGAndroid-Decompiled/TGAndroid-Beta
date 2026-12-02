package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ef0 implements Runnable {
    public final byte a;
    public final stb b;
    public final Context c;

    public ef0(jm3 jm3Var, stb stbVar, Context context) {
        this.a = (byte) 1;
        this.b = stbVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        stb stbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new w4b(context, stbVar).show();
                return;
            case 1:
                pd[] pdVarArr = new pd[1];
                SpannableStringBuilder R2 = ol.R2(ol.I2(pf6.M0(2131754160, null), stbVar, new ui0(pdVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(R2);
                while (matcher.find()) {
                    R2.setSpan(new bl(pdVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
                String M0 = pf6.M0(2131754159, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = R2;
                alertDialog$Builder.j(pf6.M0(2131754161, null), null);
                pdVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                ywc.N0(context, stbVar);
                return;
        }
    }

    public ef0(Context context, stb stbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = stbVar;
    }
}
