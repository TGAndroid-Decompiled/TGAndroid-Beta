package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class nd extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public nd(Context context, nvb nvbVar) {
        super(context);
        int i;
        int i2 = svb.I5;
        Drawable f0 = svb.f0(svb.w0(i2, nvbVar), 2, -1);
        mwb M = qwb.M(i2);
        setBackground(f0);
        qwb.j(this, f0, null, M, nvbVar);
        setPadding(ul.M(23.0f), 0, ul.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qwb.s(imageView, svb.J5, nvbVar, PorterDuff.Mode.MULTIPLY);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, n0f.e(-2, 40, i | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        qwb.X(textView, svb.j5, nvbVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, n0f.e(-2, -2, (fg6.a0 ? 5 : 3) | 16));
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
            if (fg6.a0) {
                M = 0;
            } else {
                M = ul.M(56.0f);
            }
            if (fg6.a0) {
                i2 = ul.M(56.0f);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
