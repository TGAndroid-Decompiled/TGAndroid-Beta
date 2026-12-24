package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class oe extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public oe(Context context, h8c h8cVar) {
        super(context);
        int i;
        int i2 = l8c.C5;
        Drawable d0 = l8c.d0(l8c.u0(i2, h8cVar), 2, -1);
        j9c M = n9c.M(i2);
        setBackground(d0);
        n9c.j(this, d0, null, M, h8cVar);
        setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        n9c.s(imageView, l8c.D5, h8cVar, PorterDuff.Mode.MULTIPLY);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, mgf.e(-2, 40, i | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        n9c.X(textView, l8c.d5, h8cVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, mgf.e(-2, -2, (xo6.a0 ? 5 : 3) | 16));
    }

    public final void a(int i, CharSequence charSequence) {
        int M;
        int i2;
        TextView textView = this.a;
        textView.setText(charSequence);
        ImageView imageView = this.b;
        if (i != 0) {
            imageView.setImageResource(i);
            imageView.setVisibility(0);
            if (xo6.a0) {
                M = 0;
            } else {
                M = cn.M(56.0f);
            }
            if (xo6.a0) {
                i2 = cn.M(56.0f);
            } else {
                i2 = 0;
            }
            textView.setPadding(M, 0, i2, 0);
            return;
        }
        imageView.setVisibility(4);
        textView.setPadding(0, 0, 0, 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
