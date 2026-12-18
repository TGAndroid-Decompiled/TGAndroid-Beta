package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class hcb implements View.OnClickListener {
    public final byte a;
    public final lcb b;

    public hcb(lcb lcbVar, byte b) {
        this.a = b;
        this.b = lcbVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        lcb lcbVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = lcbVar.w.getText();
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
                if (lcbVar.T.getVisibility() == 0 && (onClickListener = lcbVar.e0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
