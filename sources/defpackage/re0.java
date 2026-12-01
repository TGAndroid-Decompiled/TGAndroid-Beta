package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class re0 implements Runnable {
    public final byte a;
    public final ysb b;
    public final Context c;

    public re0(ql3 ql3Var, ysb ysbVar, Context context) {
        this.a = (byte) 1;
        this.b = ysbVar;
        this.c = context;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ysb ysbVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                new c4b(context, ysbVar).show();
                return;
            case 1:
                hd[] hdVarArr = new hd[1];
                SpannableStringBuilder R2 = gl.R2(gl.I2(ve6.M0(2131754160, null), ysbVar, new hi0(hdVarArr, (byte) 8)));
                Matcher matcher = Pattern.compile("@([a-zA-Z0-9_-]+)").matcher(R2);
                while (matcher.find()) {
                    R2.setSpan(new tk(hdVarArr, context, matcher.group(1)), matcher.start(), matcher.end(), 33);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
                String M0 = ve6.M0(2131754159, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = R2;
                alertDialog$Builder.j(ve6.M0(2131754161, null), null);
                hdVarArr[0] = alertDialog$Builder.o();
                return;
            default:
                cwc.M0(context, ysbVar);
                return;
        }
    }

    public re0(Context context, ysb ysbVar, byte b) {
        this.a = b;
        this.c = context;
        this.b = ysbVar;
    }
}
