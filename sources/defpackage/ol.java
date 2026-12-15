package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
public final class ol extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ol(de[] deVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = deVarArr;
        this.d = context;
        this.c = str;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                gj0 gj0Var = (gj0) this.b;
                if (gj0Var != null) {
                    gj0Var.run();
                }
                v11.u(a.b, (String) this.c);
                return;
            case 1:
                ((ep5) this.b).a((ay) this.c, (mvb) this.d);
                return;
            default:
                de deVar = ((de[]) this.b)[0];
                if (deVar != null) {
                    deVar.dismiss();
                }
                v11.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(vxb.u0(vxb.Rc, (rxb) this.d));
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

    public ol(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
