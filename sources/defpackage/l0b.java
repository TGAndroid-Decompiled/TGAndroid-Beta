package defpackage;

import android.view.View;
import android.widget.TextView;
public final class l0b implements View.OnLayoutChangeListener {
    public final byte a;
    public final TextView b;
    public final Object c;

    public l0b(TextView textView, Object obj, byte b) {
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
                    nm.h3(new mda(textView, charSequence, (byte) 29));
                    return;
                }
                return;
            default:
                kd6 kd6Var = (kd6) textView;
                r61 r61Var = (r61) obj;
                if (kd6Var.getLayout() != null && kd6Var.getLayout().getLineCount() > 0) {
                    int left = kd6Var.getLeft();
                    r61Var.setTranslationX(Math.min(0.0f, ((kd6Var.getLayout().getLineRight(0) + (kd6Var.getPaddingLeft() + left)) + nm.M(6.0f)) - r61Var.getLeft()));
                    return;
                }
                return;
        }
    }
}
