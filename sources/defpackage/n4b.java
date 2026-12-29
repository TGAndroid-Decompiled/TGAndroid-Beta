package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class n4b implements View.OnClickListener {
    public final byte a;
    public final r4b b;

    public n4b(r4b r4bVar, byte b) {
        this.a = b;
        this.b = r4bVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = r4bVar.w.getText();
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
                if (r4bVar.T.getVisibility() == 0 && (onClickListener = r4bVar.e0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
