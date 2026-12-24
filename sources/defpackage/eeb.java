package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class eeb implements View.OnClickListener {
    public final byte a;
    public final ieb b;

    public eeb(ieb iebVar, byte b) {
        this.a = b;
        this.b = iebVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        ieb iebVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = iebVar.w.getText();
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
                if (iebVar.T.getVisibility() == 0 && (onClickListener = iebVar.e0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
