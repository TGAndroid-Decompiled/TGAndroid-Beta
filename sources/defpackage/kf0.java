package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kf0 implements Runnable {
    public final byte a;
    public final nvb b;
    public final Context c;

    public kf0(pm3 pm3Var, nvb nvbVar, Context context) {
        this.a = (byte) 1;
        this.b = nvbVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nvb nvbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new r6b(context, nvbVar).show();
                return;
            case 1:
                wd[] wdVarArr = new wd[1];
                SpannableStringBuilder S2 = ul.S2(ul.J2(fg6.M0(2131754160, null), nvbVar, new aj0(wdVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(S2);
                while (matcher.find()) {
                    S2.setSpan(new hl(wdVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
                String M0 = fg6.M0(2131754159, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = S2;
                alertDialog$Builder.j(fg6.M0(2131754161, null), null);
                wdVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                wyc.N0(context, nvbVar);
                return;
        }
    }

    public kf0(Context context, nvb nvbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = nvbVar;
    }
}
