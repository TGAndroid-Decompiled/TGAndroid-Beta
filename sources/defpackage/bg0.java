package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bg0 implements Runnable {
    public final byte a;
    public final f6c b;
    public final Context c;

    public bg0(tp3 tp3Var, f6c f6cVar, Context context) {
        this.a = (byte) 1;
        this.b = f6cVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f6c f6cVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new vgb(context, f6cVar).show();
                return;
            case 1:
                ee[] eeVarArr = new ee[1];
                SpannableStringBuilder T2 = cm.T2(cm.K2(on6.M0(2131754160, null), f6cVar, new sj0(eeVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(T2);
                while (matcher.find()) {
                    T2.setSpan(new pl(eeVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
                String M0 = on6.M0(2131754159, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = T2;
                alertDialog$Builder.j(on6.M0(2131754161, null), null);
                eeVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                vbd.V0(context, f6cVar);
                return;
        }
    }

    public bg0(Context context, f6c f6cVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = f6cVar;
    }
}
