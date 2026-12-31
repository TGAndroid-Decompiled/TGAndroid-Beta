package defpackage;

import android.view.View;
import android.widget.TextView;
public final class rva implements View.OnLayoutChangeListener {
    public final byte a;
    public final TextView b;
    public final Object c;

    public rva(TextView textView, Object obj, byte b) {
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
                    pm.h3(new jua(textView, charSequence, (byte) 6));
                    return;
                }
                return;
            default:
                aa6 aa6Var = (aa6) textView;
                g61 g61Var = (g61) obj;
                if (aa6Var.getLayout() != null && aa6Var.getLayout().getLineCount() > 0) {
                    int left = aa6Var.getLeft();
                    g61Var.setTranslationX(Math.min(0.0f, ((aa6Var.getLayout().getLineRight(0) + (aa6Var.getPaddingLeft() + left)) + pm.M(6.0f)) - g61Var.getLeft()));
                    return;
                }
                return;
        }
    }
}
