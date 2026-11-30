package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class cxa implements View.OnClickListener {
    public final byte a;
    public final gxa b;

    public cxa(gxa gxaVar, byte b) {
        this.a = b;
        this.b = gxaVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        gxa gxaVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = gxaVar.w.getText();
                if (text instanceof Spanned) {
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
                    if (clickableSpanArr.length > 0) {
                        clickableSpanArr[0].onClick(view);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (gxaVar.P.getVisibility() == 0 && (onClickListener = gxaVar.a0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
