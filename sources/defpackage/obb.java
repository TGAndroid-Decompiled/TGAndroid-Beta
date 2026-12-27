package defpackage;

import android.view.View;
import android.widget.TextView;
public final class obb implements View.OnLayoutChangeListener {
    public final byte a;
    public final TextView b;
    public final Object c;

    public obb(TextView textView, Object obj, byte b) {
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
                    an.h3(new jbb(textView, charSequence, (byte) 3));
                    return;
                }
                return;
            default:
                pj6 pj6Var = (pj6) textView;
                v71 v71Var = (v71) obj;
                if (pj6Var.getLayout() != null && pj6Var.getLayout().getLineCount() > 0) {
                    int left = pj6Var.getLeft();
                    v71Var.setTranslationX(Math.min(0.0f, ((pj6Var.getLayout().getLineRight(0) + (pj6Var.getPaddingLeft() + left)) + an.M(6.0f)) - v71Var.getLeft()));
                    return;
                }
                return;
        }
    }
}
