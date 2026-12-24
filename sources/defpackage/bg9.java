package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class bg9 extends FrameLayout {
    public final byte a = 1;
    public float b;
    public final ImageView c;
    public final KeyEvent.Callback d;

    public bg9(Context context) {
        super(context);
        this.b = 12.0f;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        addView(imageView, mgf.d(24, 24.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 12.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        addView(textView, mgf.d(-1, -2.0f, 49, 4.0f, 35.0f, 4.0f, 0.0f));
    }

    public final void a(int i, CharSequence charSequence, boolean z) {
        ImageView imageView = this.c;
        if (z) {
            cn.P3(imageView, i);
        } else {
            imageView.setImageResource(i);
        }
        ((TextView) this.d).setText(charSequence);
        requestLayout();
    }

    @Override
    public final void onMeasure(int r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg9.onMeasure(int, int):void");
    }

    public bg9(cg9 cg9Var, Context context, d71 d71Var) {
        super(context);
        this.d = cg9Var;
        this.c = d71Var;
    }
}
