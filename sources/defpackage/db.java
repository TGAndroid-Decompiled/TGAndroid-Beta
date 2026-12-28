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
public final class db extends FrameLayout implements tie {
    public final wie a;
    public final cg0 b;
    public final LinearLayout c;
    public final FrameLayout.LayoutParams d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final ImageView n;
    public final ab r;
    public int s;
    public final Paint w;
    public boolean x;

    public db(Context context, wie wieVar) {
        super(context);
        this.w = new Paint(1);
        this.a = wieVar;
        cxh.b(this, 0.03f, 1.25f);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(6.0f));
        addView(cg0Var, nqh.d(32, 32.0f, 19, 10.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, nqh.r(-1, -2, 51));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setMaxLines(1);
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, nqh.t(-1, -2, 51, 0, 3, 0, 0));
        FrameLayout.LayoutParams d = nqh.d(-1, -2.0f, 19, 64.0f, 0.0f, 70.0f, 0.0f);
        this.d = d;
        addView(linearLayout, d);
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setMaxLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setGravity(5);
        textView3.setTextAlignment(6);
        addView(textView3, nqh.d(-2, -2.0f, 21, 64.0f, -10.0f, 12.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131230879);
        addView(imageView, nqh.d(32, 32.0f, 21, 8.0f, 8.0f, 8.0f, 8.0f));
        ab abVar = new ab(this, getContext(), wieVar, (byte) 0);
        this.r = abVar;
        abVar.b(-1, aje.X5, aje.e7);
        abVar.setDrawUnchecked(false);
        abVar.setDrawBackgroundAsArc(3);
        addView(abVar, nqh.d(24, 24.0f, 19, 26.0f, 12.0f, 0.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.A6));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.x) {
            canvas.drawRect(nm.M(59.0f), getHeight() - Math.max(nm.M(0.66f), 1), getWidth(), getHeight(), this.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
    }

    public void setChecked(boolean z) {
        this.r.a(z, true);
    }

    @Override
    public final void updateColors() {
        int i = aje.X5;
        wie wieVar = this.a;
        int u0 = aje.u0(i, wieVar);
        int u02 = aje.u0(aje.A6, wieVar);
        this.s = u02;
        this.e.setTextColor(u02);
        this.f.setTextColor(aje.s(u0, aje.q1(0.55f, u02)));
        this.h.setTextColor(aje.q1(0.55f, u02));
        this.n.setColorFilter(new PorterDuffColorFilter(aje.q1(0.6f, u02), PorterDuff.Mode.SRC_IN));
        this.w.setColor(aje.q1(0.1f, u02));
        this.b.invalidate();
    }
}
