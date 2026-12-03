package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class i0b implements View.OnClickListener {
    public final byte a;
    public final m0b b;

    public i0b(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = m0bVar.w.getText();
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
                if (m0bVar.P.getVisibility() == 0 && (onClickListener = m0bVar.a0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
