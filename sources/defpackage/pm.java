package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
public final class pm extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pm(ef[] efVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = efVarArr;
        this.d = context;
        this.c = str;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                sk0 sk0Var = (sk0) this.b;
                if (sk0Var != null) {
                    sk0Var.run();
                }
                k31.u(a.b, (String) this.c);
                return;
            case 1:
                ((ev5) this.b).a((dz) this.c, (t4c) this.d);
                return;
            default:
                ef efVar = ((ef[]) this.b)[0];
                if (efVar != null) {
                    efVar.dismiss();
                }
                k31.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(d7c.u0(d7c.Rc, (z6c) this.d));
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

    public pm(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
