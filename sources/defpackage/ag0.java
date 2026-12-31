package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ag0 implements Runnable {
    public final byte a;
    public final wue b;
    public final Context c;

    public ag0(bm3 bm3Var, wue wueVar, Context context) {
        this.a = (byte) 1;
        this.b = wueVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wue wueVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new d2b(context, wueVar).show();
                return;
            case 1:
                bf[] bfVarArr = new bf[1];
                SpannableStringBuilder V2 = pm.V2(pm.M2(rf6.M0(2131754128, null), wueVar, new qj0(bfVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(V2);
                while (matcher.find()) {
                    V2.setSpan(new cm(bfVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context);
                String M0 = rf6.M0(2131754127, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = V2;
                alertDialog$Builder.j(rf6.M0(2131754129, null), null);
                bfVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                wzf.X0(context, wueVar);
                return;
        }
    }

    public ag0(Context context, wue wueVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = wueVar;
    }
}
