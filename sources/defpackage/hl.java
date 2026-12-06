package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
public final class hl extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public hl(wd[] wdVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = wdVarArr;
        this.d = context;
        this.c = str;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                aj0 aj0Var = (aj0) this.b;
                if (aj0Var != null) {
                    aj0Var.run();
                }
                q11.u(a.b, (String) this.c);
                return;
            case 1:
                ((gn5) this.b).a((vx) this.c, (htb) this.d);
                return;
            default:
                wd wdVar = ((wd[]) this.b)[0];
                if (wdVar != null) {
                    wdVar.dismiss();
                }
                q11.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(svb.w0(svb.Xc, (nvb) this.d));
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

    public hl(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
