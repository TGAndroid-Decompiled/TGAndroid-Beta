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

    public oe(Context context, krd krdVar) {
        super(context);
        int i;
        int i2 = ord.C5;
        Drawable d0 = ord.d0(ord.u0(i2, krdVar), 2, -1);
        msd M = qsd.M(i2);
        setBackground(d0);
        qsd.j(this, d0, null, M, krdVar);
        setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView, ord.D5, krdVar, PorterDuff.Mode.MULTIPLY);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, tzg.e(-2, 40, i | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        qsd.X(textView, ord.d5, krdVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, tzg.e(-2, -2, (qo6.a0 ? 5 : 3) | 16));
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
            if (qo6.a0) {
                M = 0;
            } else {
                M = an.M(56.0f);
            }
            if (qo6.a0) {
                i2 = an.M(56.0f);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
