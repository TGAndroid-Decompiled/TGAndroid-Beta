package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
public final class rxa implements View.OnClickListener {
    public final byte a;
    public final vxa b;

    public rxa(vxa vxaVar, byte b) {
        this.a = b;
        this.b = vxaVar;
    }

    @Override
    public final void onClick(View view) {
        View.OnClickListener onClickListener;
        byte b = this.a;
        vxa vxaVar = this.b;
        switch (b) {
            case 0:
                CharSequence text = vxaVar.w.getText();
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
                if (vxaVar.T.getVisibility() == 0 && (onClickListener = vxaVar.e0) != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
        }
    }
}
