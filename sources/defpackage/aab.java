package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class aab extends FrameLayout {
    public final tx5 a;
    public final eh0 b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final sd0 n;
    public final qeb r;
    public final wie s;
    public x9b w;
    public final vub x;
    public boolean y;

    public aab(Context context, vub vubVar, wie wieVar) {
        super(context);
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new sd0((wie) null);
        this.r = new qeb(null, false);
        this.x = vubVar;
        this.s = wieVar;
        tx5 tx5Var = new tx5(this, context, wieVar, (byte) 1);
        this.a = tx5Var;
        setClipChildren(false);
        boolean z = ki6.a0;
        if (!z) {
            i = 8388611;
        } else {
            i = 8388613;
        }
        int i2 = i | 16;
        if (!z) {
            f = 12.0f;
        } else {
            f = 16.0f;
        }
        if (!z) {
            f2 = 16.0f;
        } else {
            f2 = 12.0f;
        }
        addView(tx5Var, nqh.d(46, 46.0f, i2, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = g59.j(context, 0);
        eh0 eh0Var = new eh0(context, (byte) 5);
        this.b = eh0Var;
        yv7.i(eh0Var);
        eh0Var.setTypeface(nm.o());
        eh0Var.setTextSize(16);
        eh0Var.setMaxLines(1);
        eh0Var.setTextColor(-16777216);
        eh0Var.setGravity(ki6.a0 ? 5 : 3);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!ki6.a0) {
            j.addView(eh0Var, nqh.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, nqh.r(-2, -2, 80));
        } else {
            j.addView(textView, nqh.r(-2, -2, 80));
            j.addView(eh0Var, nqh.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(j, nqh.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-16777216);
        textView2.setLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView3 = new TextView(context);
        this.d = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(-16777216);
        textView3.setGravity(16);
        TextView textView4 = new TextView(context);
        this.f = textView4;
        textView4.setTextSize(1, 13.0f);
        textView4.setTextColor(-16777216);
        textView4.setGravity(16);
        LinearLayout j2 = g59.j(context, 0);
        if (!ki6.a0) {
            j2.addView(textView2, nqh.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, nqh.r(-2, -2, 16));
            j2.addView(textView3, nqh.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            j2.addView(textView3, nqh.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, nqh.r(-2, -2, 16));
            j2.addView(textView2, nqh.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(j2, nqh.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = ki6.a0;
        if (!z2) {
            f3 = 72.0f;
        } else {
            f3 = 18.0f;
        }
        if (!z2) {
            f4 = 18.0f;
        } else {
            f4 = 72.0f;
        }
        addView(linearLayout, nqh.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i3 = aje.d5;
        cke.W(eh0Var, i3, null);
        cke.X(textView, i3, null);
        int i4 = aje.u6;
        cke.X(textView2, i4, null);
        cke.X(textView3, i4, null);
        cke.X(textView4, i4, null);
        Drawable mutate = context.getDrawable(2131231988).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.x(textView4, mutate, i4, null, mode);
        Drawable mutate2 = context.getDrawable(2131231989).mutate();
        cke.x(textView3, mutate2, i4, null, mode);
        vo2 vo2Var = new vo2(null, mutate, 0, nm.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        vo2Var.h = intrinsicWidth;
        vo2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(vo2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(nm.M(2.0f));
        vo2 vo2Var2 = new vo2(null, mutate2, 0, nm.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        vo2Var2.h = intrinsicWidth2;
        vo2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(vo2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(nm.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = aje.u0(aje.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (ki6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - nm.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(nm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public cg0 getImageView() {
        return this.a;
    }

    public x9b getPostInfo() {
        return this.w;
    }

    public qeb getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(t9b t9bVar) {
        qzc qzcVar = t9bVar.a;
        sd0 sd0Var = this.n;
        sd0Var.p(qzcVar);
        qzc qzcVar2 = t9bVar.a;
        tx5 tx5Var = this.a;
        tx5Var.g(qzcVar2, sd0Var);
        tx5Var.setRoundRadius(nm.M(46.0f) >> 1);
        this.b.k(t9bVar.a.first_name);
        this.e.setText(t9bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
