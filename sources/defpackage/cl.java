package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
public final class cl extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public cl(qd[] qdVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = qdVarArr;
        this.d = context;
        this.c = str;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                vi0 vi0Var = (vi0) this.b;
                if (vi0Var != null) {
                    vi0Var.run();
                }
                l11.u(a.b, (String) this.c);
                return;
            case 1:
                ((tm5) this.b).a((qx) this.c, (nrb) this.d);
                return;
            default:
                qd qdVar = ((qd[]) this.b)[0];
                if (qdVar != null) {
                    qdVar.dismiss();
                }
                l11.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(wtb.v0(wtb.Xc, (stb) this.d));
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

    public cl(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
