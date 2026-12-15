package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class md extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public md(Context context, yxb yxbVar) {
        super(context);
        int i;
        int i2 = cyb.C5;
        Drawable c0 = cyb.c0(cyb.u0(i2, yxbVar), 2, -1);
        azb M = ezb.M(i2);
        setBackground(c0);
        ezb.j(this, c0, null, M, yxbVar);
        setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(imageView, cyb.D5, yxbVar, PorterDuff.Mode.MULTIPLY);
        if (hi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, h3f.e(-2, 40, i | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        ezb.X(textView, cyb.d5, yxbVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, h3f.e(-2, -2, (hi6.a0 ? 5 : 3) | 16));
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
            if (hi6.a0) {
                M = 0;
            } else {
                M = bm.M(56.0f);
            }
            if (hi6.a0) {
                i2 = bm.M(56.0f);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
