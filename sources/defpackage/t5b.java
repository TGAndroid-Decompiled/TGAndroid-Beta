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
import org.telegram.tgnet.TLRPC;
public abstract class t5b extends FrameLayout {
    public final r5b a;
    public final s5b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final rb0 n;
    public final mab r;
    public final trb s;
    public n5b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public t5b(Context context, TLRPC.ChatFull chatFull, trb trbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new rb0((trb) null);
        this.r = new mab(null, false);
        this.x = chatFull;
        this.s = trbVar;
        r5b r5bVar = new r5b(this, context, trbVar);
        this.a = r5bVar;
        setClipChildren(false);
        boolean z = xd6.a0;
        if (!z) {
            i = 8388611;
        } else {
            i = 8388613;
        }
        int i3 = i | 16;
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
        addView(r5bVar, rwe.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i4 = jl9.i(context, 0);
        ?? xpaVar = new xpa(context);
        this.b = xpaVar;
        lq7.i(xpaVar);
        xpaVar.setTypeface(hl.o());
        xpaVar.setTextSize(16);
        xpaVar.setMaxLines(1);
        xpaVar.setTextColor(-16777216);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        xpaVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!xd6.a0) {
            i4.addView((View) xpaVar, rwe.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i4.addView(textView, rwe.r(-2, -2, 80));
        } else {
            i4.addView(textView, rwe.r(-2, -2, 80));
            i4.addView((View) xpaVar, rwe.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(i4, rwe.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout i5 = jl9.i(context, 0);
        if (!xd6.a0) {
            i5.addView(textView2, rwe.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i5.addView(textView4, rwe.r(-2, -2, 16));
            i5.addView(textView3, rwe.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            i5.addView(textView3, rwe.t(-2, -2, 16, 0, 0, 10, 0));
            i5.addView(textView4, rwe.r(-2, -2, 16));
            i5.addView(textView2, rwe.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(i5, rwe.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = xd6.a0;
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
        addView(linearLayout, rwe.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i6 = xrb.j5;
        vsb.W(xpaVar, i6, null);
        vsb.X(textView, i6, null);
        int i7 = xrb.A6;
        vsb.X(textView2, i7, null);
        vsb.X(textView3, i7, null);
        vsb.X(textView4, i7, null);
        Drawable mutate = context.getDrawable(2131231981).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.x(textView4, mutate, i7, null, mode);
        Drawable mutate2 = context.getDrawable(2131231982).mutate();
        vsb.x(textView3, mutate2, i7, null, mode);
        jn2 jn2Var = new jn2(null, mutate, 0, hl.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        jn2Var.h = intrinsicWidth;
        jn2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(jn2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(hl.M(2.0f));
        jn2 jn2Var2 = new jn2(null, mutate2, 0, hl.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        jn2Var2.h = intrinsicWidth2;
        jn2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(jn2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(hl.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = xrb.v0(xrb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (xd6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - hl.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(hl.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public de0 getImageView() {
        return this.a;
    }

    public n5b getPostInfo() {
        return this.w;
    }

    public mab getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(j5b j5bVar) {
        TLRPC.User user = j5bVar.a;
        rb0 rb0Var = this.n;
        rb0Var.q(user);
        TLRPC.User user2 = j5bVar.a;
        r5b r5bVar = this.a;
        r5bVar.g(user2, rb0Var);
        r5bVar.setRoundRadius(hl.M(46.0f) >> 1);
        this.b.k(j5bVar.a.first_name);
        this.e.setText(j5bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
