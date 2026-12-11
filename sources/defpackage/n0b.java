package defpackage;

import android.view.View;
import android.widget.TextView;
public final class n0b implements View.OnLayoutChangeListener {
    public final byte a;
    public final TextView b;
    public final Object c;

    public n0b(TextView textView, Object obj, byte b) {
        this.a = b;
        this.b = textView;
        this.c = obj;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.c;
        TextView textView = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                if (i3 - i != i7 - i5) {
                    am.f3(new zpa(textView, charSequence, (byte) 10));
                    return;
                }
                return;
            default:
                hc6 hc6Var = (hc6) textView;
                h61 h61Var = (h61) obj;
                if (hc6Var.getLayout() != null && hc6Var.getLayout().getLineCount() > 0) {
                    int left = hc6Var.getLeft();
                    h61Var.setTranslationX(Math.min(0.0f, ((hc6Var.getLayout().getLineRight(0) + (hc6Var.getPaddingLeft() + left)) + am.M(6.0f)) - h61Var.getLeft()));
                    return;
                }
                return;
        }
    }
}
