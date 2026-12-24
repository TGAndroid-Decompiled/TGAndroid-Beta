package defpackage;

import android.view.View;
import android.widget.TextView;
public final class vbb implements View.OnLayoutChangeListener {
    public final byte a;
    public final TextView b;
    public final Object c;

    public vbb(TextView textView, Object obj, byte b) {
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
                    cn.g3(new abb(textView, charSequence, (byte) 4));
                    return;
                }
                return;
            default:
                vj6 vj6Var = (vj6) textView;
                b81 b81Var = (b81) obj;
                if (vj6Var.getLayout() != null && vj6Var.getLayout().getLineCount() > 0) {
                    int left = vj6Var.getLeft();
                    b81Var.setTranslationX(Math.min(0.0f, ((vj6Var.getLayout().getLineRight(0) + (vj6Var.getPaddingLeft() + left)) + cn.M(6.0f)) - b81Var.getLeft()));
                    return;
                }
                return;
        }
    }
}
