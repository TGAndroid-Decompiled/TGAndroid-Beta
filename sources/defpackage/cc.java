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
    public final h8c a;
    public final ImageView b;
    public final FrameLayout.LayoutParams c;
    public final FrameLayout.LayoutParams d;
    public final TextView e;
    public final TextView f;
    public final TextView h;

    public cc(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        FrameLayout.LayoutParams d = mgf.d(28, 28.0f, 51, 17.0f, 14.33f, 0.0f, 0.0f);
        this.c = d;
        addView(imageView, d);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout.LayoutParams d2 = mgf.d(-1, -2.0f, 55, 62.0f, 10.0f, 40.0f, 8.66f);
        this.d = d2;
        addView(linearLayout, d2);
        TextView textView = new TextView(context);
        this.e = textView;
        j19.w(textView, 1, 15.0f);
        n9c.X(textView, l8c.A6, h8cVar);
        TextView l = dg9.l(linearLayout, textView, mgf.t(-1, -2, 55, 0, 0, 0, 0), context);
        this.f = l;
        l.setTextSize(1, 14.0f);
        n9c.X(l, l8c.t6, h8cVar);
        linearLayout.addView(l, mgf.t(-1, -2, 55, 0, 3, 0, 0));
        ImageView imageView2 = new ImageView(context);
        n9c.s(imageView2, l8c.G6, h8cVar, mode);
        imageView2.setImageResource(2131232074);
        imageView2.setScaleType(scaleType);
        addView(imageView2, mgf.d(24, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        int M = cn.M(4.0f);
        int i = l8c.dk;
        ShapeDrawable Z = l8c.Z(M, l8c.u0(i, h8cVar));
        j9c M2 = n9c.M(i);
        textView2.setBackground(Z);
        n9c.j(textView2, Z, M2, null, h8cVar);
        textView2.setTextSize(1, 13.0f);
        textView2.setTypeface(cn.o());
        textView2.setPadding(cn.M(5.0f), 0, cn.M(4.0f), 0);
        textView2.setGravity(17);
        textView2.setVisibility(8);
        addView(textView2, mgf.d(-2, 18.0f, 21, 0.0f, 0.0f, 35.33f, 0.0f));
    }

    public final void a(int i, int i2, CharSequence charSequence, CharSequence charSequence2) {
        ImageView imageView = this.b;
        imageView.setImageResource(i2);
        ShapeDrawable Z = l8c.Z(cn.M(9.0f), i);
        int i3 = l8c.dk;
        h8c h8cVar = this.a;
        if (i == l8c.u0(i3, h8cVar)) {
            n9c.B(imageView, Z, n9c.M(i3), h8cVar);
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
            layoutParams.topMargin = cn.M(10.0f);
            layoutParams.bottomMargin = cn.M(10.0f);
            textView.setTypeface(null);
            textView.setTextSize(1, 16.0f);
            layoutParams2.topMargin = 0;
            layoutParams2.bottomMargin = 0;
            layoutParams2.gravity = 23;
            textView2.setVisibility(8);
            return;
        }
        layoutParams.topMargin = cn.M(14.33f);
        layoutParams.bottomMargin = cn.M(10.0f);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 15.0f);
        layoutParams2.topMargin = cn.M(10.0f);
        layoutParams2.bottomMargin = cn.M(8.66f);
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
