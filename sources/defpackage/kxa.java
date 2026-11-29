package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class kxa implements View.OnClickListener {
    public final byte a;
    public final oxa b;

    public kxa(oxa oxaVar, byte b) {
        this.a = b;
        this.b = oxaVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        oxa oxaVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = oxaVar.w.getText();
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
                if (oxaVar.P.getVisibility() == 0 && (onClickListener = oxaVar.a0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
