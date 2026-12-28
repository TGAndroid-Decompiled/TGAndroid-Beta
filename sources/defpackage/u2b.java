package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class u2b implements View.OnClickListener {
    public final byte a;
    public final y2b b;

    public u2b(y2b y2bVar, byte b) {
        this.a = b;
        this.b = y2bVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        y2b y2bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = y2bVar.w.getText();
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
                if (y2bVar.T.getVisibility() == 0 && (onClickListener = y2bVar.e0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
