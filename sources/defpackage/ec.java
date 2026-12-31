package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ec extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final TextView c;

    public ec(wue wueVar, Context context, boolean z) {
        super(context);
        float f;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = ave.A6;
        bwe.s(imageView, i, wueVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, g2i.d(24, 24.0f, 51, 20.0f, 11.46f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z) {
            f = 2.0f;
        } else {
            f = 9.8f;
        }
        addView(linearLayout, g2i.d(-1, -2.0f, 23, 64.0f, f, 24.0f, z ? 4.0f : 9.8f));
        TextView textView = new TextView(context);
        this.b = textView;
        bwe.X(textView, i, wueVar);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 14.0f);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 55, 0, 0, 0, 1), context);
        this.c = l;
        bwe.X(l, ave.t6, wueVar);
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, g2i.t(-1, -2, 55, 0, 0, 0, 0));
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.a.setImageResource(i);
        this.b.setText(charSequence);
        this.c.setText(charSequence2);
    }

    public void setText(CharSequence charSequence) {
        this.c.setText(charSequence);
    }
}
