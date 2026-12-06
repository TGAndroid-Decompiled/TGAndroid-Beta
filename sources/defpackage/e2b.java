package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class e2b implements View.OnClickListener {
    public final byte a;
    public final i2b b;

    public e2b(i2b i2bVar, byte b) {
        this.a = b;
        this.b = i2bVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        i2b i2bVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = i2bVar.w.getText();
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
                if (i2bVar.P.getVisibility() == 0 && (onClickListener = i2bVar.a0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
