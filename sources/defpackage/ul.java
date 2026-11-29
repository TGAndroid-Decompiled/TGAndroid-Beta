package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
public final class ul extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ul(ie[] ieVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = ieVarArr;
        this.d = context;
        this.c = str;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                xi0 xi0Var = (xi0) this.b;
                if (xi0Var != null) {
                    xi0Var.run();
                }
                m11.u(a.b, (String) this.c);
                return;
            case 1:
                ((rk5) this.b).a((ey) this.c, (qob) this.d);
                return;
            default:
                ie ieVar = ((ie[]) this.b)[0];
                if (ieVar != null) {
                    ieVar.dismiss();
                }
                m11.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(brb.v0(brb.Xc, (wqb) this.d));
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

    public ul(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
