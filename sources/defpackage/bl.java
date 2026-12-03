package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
public final class bl extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bl(pd[] pdVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = pdVarArr;
        this.d = context;
        this.c = str;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ui0 ui0Var = (ui0) this.b;
                if (ui0Var != null) {
                    ui0Var.run();
                }
                k11.u(a.b, (String) this.c);
                return;
            case 1:
                ((rm5) this.b).a((px) this.c, (mrb) this.d);
                return;
            default:
                pd pdVar = ((pd[]) this.b)[0];
                if (pdVar != null) {
                    pdVar.dismiss();
                }
                k11.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(wtb.v0(wtb.Xc, (rtb) this.d));
                textPaint.setUnderlineText(false);
                return;
            case 1:
            default:
                super.updateDrawState(textPaint);
                return;
            case 2:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
        }
    }

    public bl(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
