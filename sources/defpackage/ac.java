package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ac extends FrameLayout {
    public final ImageView a;
    public final TextView b;
    public final TextView c;

    public ac(atb atbVar, Context context, boolean z) {
        super(context);
        float f;
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i = etb.G6;
        cub.s(imageView, i, atbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, vxe.d(24, 24.0f, 51, 20.0f, 11.46f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        if (z) {
            f = 2.0f;
        } else {
            f = 9.8f;
        }
        addView(linearLayout, vxe.d(-1, -2.0f, 23, 64.0f, f, 24.0f, z ? 4.0f : 9.8f));
        TextView textView = new TextView(context);
        this.b = textView;
        cub.X(textView, i, atbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 14.0f);
        TextView m = zo8.m(linearLayout, textView, vxe.t(-1, -2, 55, 0, 0, 0, 1), context);
        this.c = m;
        cub.X(m, etb.z6, atbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, vxe.t(-1, -2, 55, 0, 0, 0, 0));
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
