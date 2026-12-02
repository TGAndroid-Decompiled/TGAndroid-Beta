package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class id extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public id(Context context, stb stbVar) {
        super(context);
        int i;
        int i2 = xtb.I5;
        Drawable f0 = xtb.f0(xtb.v0(i2, stbVar), 2, -1);
        rub M = vub.M(i2);
        setBackground(f0);
        vub.j(this, f0, null, M, stbVar);
        setPadding(ol.M(23.0f), 0, ol.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vub.s(imageView, xtb.J5, stbVar, PorterDuff.Mode.MULTIPLY);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, tye.e(-2, 40, i | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        vub.X(textView, xtb.j5, stbVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, tye.e(-2, -2, (pf6.a0 ? 5 : 3) | 16));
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
            if (pf6.a0) {
                M = 0;
            } else {
                M = ol.M(56.0f);
            }
            if (pf6.a0) {
                i2 = ol.M(56.0f);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
