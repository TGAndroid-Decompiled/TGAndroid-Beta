package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
public final class tk extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public tk(hd[] hdVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = hdVarArr;
        this.d = context;
        this.c = str;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                xh0 xh0Var = (xh0) this.b;
                if (xh0Var != null) {
                    xh0Var.run();
                }
                n01.u(a.b, (String) this.c);
                return;
            case 1:
                ((wj5) this.b).a((dx) this.c, (eob) this.d);
                return;
            default:
                hd hdVar = ((hd[]) this.b)[0];
                if (hdVar != null) {
                    hdVar.dismiss();
                }
                n01.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(pqb.v0(pqb.Xc, (kqb) this.d));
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

    public tk(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
