package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class fdb implements View.OnClickListener {
    public final byte a;
    public final jdb b;

    public fdb(jdb jdbVar, byte b) {
        this.a = b;
        this.b = jdbVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        jdb jdbVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = jdbVar.w.getText();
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
                if (jdbVar.T.getVisibility() == 0 && (onClickListener = jdbVar.e0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
