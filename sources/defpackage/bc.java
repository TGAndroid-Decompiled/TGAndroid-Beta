package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class bc extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final TextView c;

    public bc(rtb rtbVar, Context context, boolean z) {
        super(context);
        float f;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = wtb.G6;
        uub.s(imageView, i, rtbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, sye.d(24, 24.0f, 51, 20.0f, 11.46f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z) {
            f = 2.0f;
        } else {
            f = 9.8f;
        }
        addView(linearLayout, sye.d(-1, -2.0f, 23, 64.0f, f, 24.0f, z ? 4.0f : 9.8f));
        TextView textView = new TextView(context);
        this.b = textView;
        uub.X(textView, i, rtbVar);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 14.0f);
        TextView m = np8.m(linearLayout, textView, sye.t(-1, -2, 55, 0, 0, 0, 1), context);
        this.c = m;
        uub.X(m, wtb.z6, rtbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, sye.t(-1, -2, 55, 0, 0, 0, 0));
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
