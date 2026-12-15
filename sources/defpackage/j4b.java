package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class j4b implements View.OnClickListener {
    public final byte a;
    public final o4b b;

    public j4b(o4b o4bVar, byte b) {
        this.a = b;
        this.b = o4bVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        o4b o4bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = o4bVar.w.getText();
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
                if (o4bVar.Q.getVisibility() == 0 && (onClickListener = o4bVar.b0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
