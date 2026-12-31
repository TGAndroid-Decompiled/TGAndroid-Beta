package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class me extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public me(Context context, wue wueVar) {
        super(context);
        int i;
        int i2 = ave.C5;
        Drawable d0 = ave.d0(ave.u0(i2, wueVar), 2, -1);
        xve M = bwe.M(i2);
        setBackground(d0);
        bwe.j(this, d0, null, M, wueVar);
        setPadding(pm.M(23.0f), 0, pm.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.D5, wueVar, PorterDuff.Mode.MULTIPLY);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, g2i.e(-2, 40, i | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        bwe.X(textView, ave.d5, wueVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, g2i.e(-2, -2, (rf6.a0 ? 5 : 3) | 16));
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
            if (rf6.a0) {
                M = 0;
            } else {
                M = pm.M(56.0f);
            }
            if (rf6.a0) {
                i2 = pm.M(56.0f);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), 1073741824));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
