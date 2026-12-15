package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class k4b implements View.OnClickListener {
    public final byte a;
    public final p4b b;

    public k4b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = p4bVar.w.getText();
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
                if (p4bVar.Q.getVisibility() == 0 && (onClickListener = p4bVar.b0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
