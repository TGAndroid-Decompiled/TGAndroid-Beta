package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gg0 implements Runnable {
    public final byte a;
    public final wie b;
    public final Context c;

    public gg0(rn3 rn3Var, wie wieVar, Context context) {
        this.a = (byte) 1;
        this.b = wieVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wie wieVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new i7b(context, wieVar).show();
                return;
            case 1:
                ze[] zeVarArr = new ze[1];
                SpannableStringBuilder V2 = nm.V2(nm.M2(ki6.M0(2131754128, null), wieVar, new wj0(zeVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(V2);
                while (matcher.find()) {
                    V2.setSpan(new am(zeVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
                String M0 = ki6.M0(2131754127, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = V2;
                alertDialog$Builder.j(ki6.M0(2131754129, null), null);
                zeVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                cof.X0(context, wieVar);
                return;
        }
    }

    public gg0(Context context, wie wieVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = wieVar;
    }
}
