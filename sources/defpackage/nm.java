package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
public final class nm extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public nm(df[] dfVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = dfVarArr;
        this.d = context;
        this.c = str;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                pk0 pk0Var = (pk0) this.b;
                if (pk0Var != null) {
                    pk0Var.run();
                }
                g31.u(a.b, (String) this.c);
                return;
            case 1:
                ((zu5) this.b).a((bz) this.c, (epd) this.d);
                return;
            default:
                df dfVar = ((df[]) this.b)[0];
                if (dfVar != null) {
                    dfVar.dismiss();
                }
                g31.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(ord.u0(ord.Rc, (krd) this.d));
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

    public nm(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
