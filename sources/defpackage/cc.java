package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class cc extends FrameLayout {
    public final krd a;
    public final ImageView b;
    public final FrameLayout.LayoutParams c;
    public final FrameLayout.LayoutParams d;
    public final TextView e;
    public final TextView f;
    public final TextView h;

    public cc(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        FrameLayout.LayoutParams d = tzg.d(28, 28.0f, 51, 17.0f, 14.33f, 0.0f, 0.0f);
        this.c = d;
        addView(imageView, d);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout.LayoutParams d2 = tzg.d(-1, -2.0f, 55, 62.0f, 10.0f, 40.0f, 8.66f);
        this.d = d2;
        addView(linearLayout, d2);
        TextView textView = new TextView(context);
        this.e = textView;
        g19.w(textView, 1, 15.0f);
        qsd.X(textView, ord.A6, krdVar);
        TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.f = l;
        l.setTextSize(1, 14.0f);
        qsd.X(l, ord.t6, krdVar);
        linearLayout.addView(l, tzg.t(-1, -2, 55, 0, 3, 0, 0));
        ImageView imageView2 = new ImageView(context);
        qsd.s(imageView2, ord.G6, krdVar, mode);
        imageView2.setImageResource(2131232074);
        imageView2.setScaleType(scaleType);
        addView(imageView2, tzg.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        int M = an.M(4.0f);
        int i = ord.dk;
        ShapeDrawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        textView2.setBackground(Z);
        qsd.j(textView2, Z, M2, null, krdVar);
        textView2.setTextSize(1, 13.0f);
        textView2.setTypeface(an.o());
        textView2.setPadding(an.M(5.0f), 0, an.M(4.0f), 0);
        textView2.setGravity(17);
        textView2.setVisibility(8);
        addView(textView2, tzg.d(-2, 18.0f, 21, 0.0f, 0.0f, 35.33f, 0.0f));
    }

    public final void a(int i, int i2, CharSequence charSequence, CharSequence charSequence2) {
        ImageView imageView = this.b;
        imageView.setImageResource(i2);
        ShapeDrawable Z = ord.Z(an.M(9.0f), i);
        int i3 = ord.dk;
        krd krdVar = this.a;
        if (i == ord.u0(i3, krdVar)) {
            qsd.B(imageView, Z, qsd.M(i3), krdVar);
        } else {
            imageView.setBackground(Z);
        }
        TextView textView = this.e;
        textView.setText(charSequence);
        boolean isEmpty = TextUtils.isEmpty(charSequence2);
        TextView textView2 = this.f;
        FrameLayout.LayoutParams layoutParams = this.c;
        FrameLayout.LayoutParams layoutParams2 = this.d;
        if (isEmpty) {
            layoutParams.topMargin = an.M(10.0f);
            layoutParams.bottomMargin = an.M(10.0f);
            textView.setTypeface(null);
            textView.setTextSize(1, 16.0f);
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
            layoutParams2.gravity = 23;
            textView2.setVisibility(8);
            return;
        }
        layoutParams.topMargin = an.M(14.33f);
        layoutParams.bottomMargin = an.M(10.0f);
        textView.setTypeface(an.o());
        textView.setTextSize(1, 15.0f);
        layoutParams2.topMargin = an.M(10.0f);
        layoutParams2.bottomMargin = an.M(8.66f);
        layoutParams2.gravity = 55;
        textView2.setText(charSequence2);
        textView2.setVisibility(0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setPercent(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.h;
        if (isEmpty) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(charSequence);
    }
}
