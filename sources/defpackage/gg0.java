package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gg0 implements Runnable {
    public final byte a;
    public final ule b;
    public final Context c;

    public gg0(sn3 sn3Var, ule uleVar, Context context) {
        this.a = (byte) 1;
        this.b = uleVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ule uleVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new b9b(context, uleVar).show();
                return;
            case 1:
                ze[] zeVarArr = new ze[1];
                SpannableStringBuilder V2 = nm.V2(nm.M2(fj6.M0(2131754128, null), uleVar, new wj0(zeVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(V2);
                while (matcher.find()) {
                    V2.setSpan(new am(zeVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
                String M0 = fj6.M0(2131754127, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = V2;
                alertDialog$Builder.j(fj6.M0(2131754129, null), null);
                zeVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                wrf.X0(context, uleVar);
                return;
        }
    }

    public gg0(Context context, ule uleVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = uleVar;
    }
}
