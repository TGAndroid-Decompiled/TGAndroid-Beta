package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class g6b implements View.OnClickListener {
    public final byte a;
    public final k6b b;

    public g6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = k6bVar.w.getText();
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
                if (k6bVar.Q.getVisibility() == 0 && (onClickListener = k6bVar.b0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
