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

    public nd(Context context, f6c f6cVar) {
        super(context);
        int i;
        int i2 = j6c.C5;
        Drawable c0 = j6c.c0(j6c.u0(i2, f6cVar), 2, -1);
        i7c M = m7c.M(i2);
        setBackground(c0);
        m7c.j(this, c0, null, M, f6cVar);
        setPadding(cm.M(23.0f), 0, cm.M(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.D5, f6cVar, PorterDuff.Mode.MULTIPLY);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, zdf.e(-2, 40, i | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        m7c.X(textView, j6c.d5, f6cVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, zdf.e(-2, -2, (on6.a0 ? 5 : 3) | 16));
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
            if (on6.a0) {
                M = 0;
            } else {
                M = cm.M(56.0f);
            }
            if (on6.a0) {
                i2 = cm.M(56.0f);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
