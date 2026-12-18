package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
public final class pl extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pl(ee[] eeVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = eeVarArr;
        this.d = context;
        this.c = str;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                sj0 sj0Var = (sj0) this.b;
                if (sj0Var != null) {
                    sj0Var.run();
                }
                l21.u(a.b, (String) this.c);
                return;
            case 1:
                ((bu5) this.b).a((dy) this.c, (y3c) this.d);
                return;
            default:
                ee eeVar = ((ee[]) this.b)[0];
                if (eeVar != null) {
                    eeVar.dismiss();
                }
                l21.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(j6c.u0(j6c.Rc, (f6c) this.d));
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

    public pl(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
