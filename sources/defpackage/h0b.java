package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class h0b implements View.OnClickListener {
    public final byte a;
    public final l0b b;

    public h0b(l0b l0bVar, byte b) {
        this.a = b;
        this.b = l0bVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        l0b l0bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = l0bVar.w.getText();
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
                if (l0bVar.P.getVisibility() == 0 && (onClickListener = l0bVar.a0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
