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
public final class fb extends FrameLayout implements w6c {
    public final z6c a;
    public final yg0 b;
    public final LinearLayout c;
    public final FrameLayout.LayoutParams d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final ImageView n;
    public final cb r;
    public int s;
    public final Paint w;
    public boolean x;

    public fb(Context context, z6c z6cVar) {
        super(context);
        this.w = new Paint(1);
        this.a = z6cVar;
        slf.b(this, 0.03f, 1.25f);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.setRoundRadius(cn.M(6.0f));
        addView(yg0Var, eff.d(32, 32.0f, 19, 10.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, eff.r(-1, -2, 51));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setMaxLines(1);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, eff.t(-1, -2, 51, 0, 3, 0, 0));
        FrameLayout.LayoutParams d = eff.d(-1, -2.0f, 19, 64.0f, 0.0f, 70.0f, 0.0f);
        this.d = d;
        addView(linearLayout, d);
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setMaxLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(5);
        textView3.setTextAlignment(6);
        addView(textView3, eff.d(-2, -2.0f, 21, 64.0f, -10.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230879);
        addView(imageView, eff.d(32, 32.0f, 21, 8.0f, 8.0f, 8.0f, 8.0f));
        cb cbVar = new cb(this, getContext(), z6cVar, (byte) 0);
        this.r = cbVar;
        cbVar.b(-1, d7c.X5, d7c.e7);
        cbVar.setDrawUnchecked(false);
        cbVar.setDrawBackgroundAsArc(3);
        addView(cbVar, eff.d(24, 24.0f, 19, 26.0f, 12.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.X5));
        hashSet.add(Integer.valueOf(d7c.A6));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.x) {
            canvas.drawRect(cn.M(59.0f), getHeight() - Math.max(cn.M(0.66f), 1), getWidth(), getHeight(), this.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
    }

    public void setChecked(boolean z) {
        this.r.a(z, true);
    }

    @Override
    public final void updateColors() {
        int i = d7c.X5;
        z6c z6cVar = this.a;
        int u0 = d7c.u0(i, z6cVar);
        int u02 = d7c.u0(d7c.A6, z6cVar);
        this.s = u02;
        this.e.setTextColor(u02);
        this.f.setTextColor(d7c.s(u0, d7c.q1(0.55f, u02)));
        this.h.setTextColor(d7c.q1(0.55f, u02));
        this.n.setColorFilter(new PorterDuffColorFilter(d7c.q1(0.6f, u02), PorterDuff.Mode.SRC_IN));
        this.w.setColor(d7c.q1(0.1f, u02));
        this.b.invalidate();
    }
}
