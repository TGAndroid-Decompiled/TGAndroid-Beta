package defpackage;

import android.view.View;
import android.widget.TextView;
public final class g2b implements View.OnLayoutChangeListener {
    public final byte a;
    public final TextView b;
    public final Object c;

    public g2b(TextView textView, Object obj, byte b) {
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
                    nm.h3(new o1b(textView, charSequence, (byte) 4));
                    return;
                }
                return;
            default:
                od6 od6Var = (od6) textView;
                s61 s61Var = (s61) obj;
                if (od6Var.getLayout() != null && od6Var.getLayout().getLineCount() > 0) {
                    int left = od6Var.getLeft();
                    s61Var.setTranslationX(Math.min(0.0f, ((od6Var.getLayout().getLineRight(0) + (od6Var.getPaddingLeft() + left)) + nm.M(6.0f)) - s61Var.getLeft()));
                    return;
                }
                return;
        }
    }
}
