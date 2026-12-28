package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class ke extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public ke(Context context, wie wieVar) {
        super(context);
        int i;
        int i2 = aje.C5;
        Drawable d0 = aje.d0(aje.u0(i2, wieVar), 2, -1);
        yje M = cke.M(i2);
        setBackground(d0);
        cke.j(this, d0, null, M, wieVar);
        setPadding(nm.M(23.0f), 0, nm.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(imageView, aje.D5, wieVar, PorterDuff.Mode.MULTIPLY);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, nqh.e(-2, 40, i | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        cke.X(textView, aje.d5, wieVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, nqh.e(-2, -2, (ki6.a0 ? 5 : 3) | 16));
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
            if (ki6.a0) {
                M = 0;
            } else {
                M = nm.M(56.0f);
            }
            if (ki6.a0) {
                i2 = nm.M(56.0f);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
