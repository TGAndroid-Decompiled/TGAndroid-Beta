package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class eb extends FrameLayout implements bwb {
    public final ewb a;
    public final lf0 b;
    public final LinearLayout c;
    public final FrameLayout.LayoutParams d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final ImageView n;
    public final bb r;
    public int s;
    public final Paint w;
    public boolean x;

    public eb(Context context, ewb ewbVar) {
        super(context);
        this.w = new Paint(1);
        this.a = ewbVar;
        n7f.b(this, 0.03f, 1.25f);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(am.M(6.0f));
        addView(lf0Var, b1f.d(32, 32.0f, 19, 10.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, b1f.r(-1, -2, 51));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setMaxLines(1);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, b1f.t(-1, -2, 51, 0, 3, 0, 0));
        FrameLayout.LayoutParams d = b1f.d(-1, -2.0f, 19, 64.0f, 0.0f, 70.0f, 0.0f);
        this.d = d;
        addView(linearLayout, d);
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setMaxLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(5);
        textView3.setTextAlignment(6);
        addView(textView3, b1f.d(-2, -2.0f, 21, 64.0f, -10.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230878);
        addView(imageView, b1f.d(32, 32.0f, 21, 8.0f, 8.0f, 8.0f, 8.0f));
        bb bbVar = new bb(this, getContext(), ewbVar, (byte) 0);
        this.r = bbVar;
        bbVar.b(-1, jwb.d6, jwb.k7);
        bbVar.setDrawUnchecked(false);
        bbVar.setDrawBackgroundAsArc(3);
        addView(bbVar, b1f.d(24, 24.0f, 19, 26.0f, 12.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.G6));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.x) {
            canvas.drawRect(am.M(59.0f), getHeight() - Math.max(am.M(0.66f), 1), getWidth(), getHeight(), this.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), 1073741824));
    }

    public void setChecked(boolean z) {
        this.r.a(z, true);
    }

    @Override
    public final void updateColors() {
        int i = jwb.d6;
        ewb ewbVar = this.a;
        int w0 = jwb.w0(i, ewbVar);
        int w02 = jwb.w0(jwb.G6, ewbVar);
        this.s = w02;
        this.e.setTextColor(w02);
        this.f.setTextColor(jwb.v(w0, jwb.r1(0.55f, w02)));
        this.h.setTextColor(jwb.r1(0.55f, w02));
        this.n.setColorFilter(new PorterDuffColorFilter(jwb.r1(0.6f, w02), PorterDuff.Mode.SRC_IN));
        this.w.setColor(jwb.r1(0.1f, w02));
        this.b.invalidate();
    }
}
