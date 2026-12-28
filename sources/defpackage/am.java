package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
public final class am extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public am(ze[] zeVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = zeVarArr;
        this.d = context;
        this.c = str;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                wj0 wj0Var = (wj0) this.b;
                if (wj0Var != null) {
                    wj0Var.run();
                }
                e21.u(a.b, (String) this.c);
                return;
            case 1:
                ((kp5) this.b).a((my) this.c, (qge) this.d);
                return;
            default:
                ze zeVar = ((ze[]) this.b)[0];
                if (zeVar != null) {
                    zeVar.dismiss();
                }
                e21.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(aje.u0(aje.Rc, (wie) this.d));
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

    public am(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
