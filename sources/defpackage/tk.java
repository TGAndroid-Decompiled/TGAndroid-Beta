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
                hi0 hi0Var = (hi0) this.b;
                if (hi0Var != null) {
                    hi0Var.run();
                }
                y01.u(a.b, (String) this.c);
                return;
            case 1:
                ((xl5) this.b).a((cx) this.c, (uqb) this.d);
                return;
            default:
                hd hdVar = ((hd[]) this.b)[0];
                if (hdVar != null) {
                    hdVar.dismiss();
                }
                y01.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(etb.v0(etb.Xc, (atb) this.d));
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
