package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class g4b implements View.OnClickListener {
    public final byte a;
    public final l4b b;

    public g4b(l4b l4bVar, byte b) {
        this.a = b;
        this.b = l4bVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        l4b l4bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = l4bVar.w.getText();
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
                if (l4bVar.Q.getVisibility() == 0 && (onClickListener = l4bVar.b0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
