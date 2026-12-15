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

    public md(Context context, ayb aybVar) {
        super(context);
        int i;
        int i2 = eyb.C5;
        Drawable c0 = eyb.c0(eyb.u0(i2, aybVar), 2, -1);
        czb M = gzb.M(i2);
        setBackground(c0);
        gzb.j(this, c0, null, M, aybVar);
        setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gzb.s(imageView, eyb.D5, aybVar, PorterDuff.Mode.MULTIPLY);
        if (ii6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, j3f.e(-2, 40, i | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        gzb.X(textView, eyb.d5, aybVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, j3f.e(-2, -2, (ii6.a0 ? 5 : 3) | 16));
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
            if (ii6.a0) {
                M = 0;
            } else {
                M = bm.M(56.0f);
            }
            if (ii6.a0) {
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
