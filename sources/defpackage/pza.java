package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class pza implements View.OnClickListener {
    public final byte a;
    public final tza b;

    public pza(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = tzaVar.w.getText();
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
                if (tzaVar.P.getVisibility() == 0 && (onClickListener = tzaVar.a0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
