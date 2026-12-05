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
public abstract class f9b extends FrameLayout {
    public final d9b a;
    public final e9b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final pc0 n;
    public final aeb r;
    public final hvb s;
    public z8b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public f9b(Context context, TLRPC.ChatFull chatFull, hvb hvbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new pc0((hvb) null);
        this.r = new aeb(null, false);
        this.x = chatFull;
        this.s = hvbVar;
        d9b d9bVar = new d9b(this, context, hvbVar);
        this.a = d9bVar;
        setClipChildren(false);
        boolean z = ag6.a0;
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
        addView(d9bVar, j0f.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i4 = io9.i(context, 0);
        ?? gtaVar = new gta(context);
        this.b = gtaVar;
        rt7.i(gtaVar);
        gtaVar.setTypeface(pl.o());
        gtaVar.setTextSize(16);
        gtaVar.setMaxLines(1);
        gtaVar.setTextColor(-16777216);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        gtaVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!ag6.a0) {
            i4.addView((View) gtaVar, j0f.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i4.addView(textView, j0f.r(-2, -2, 80));
        } else {
            i4.addView(textView, j0f.r(-2, -2, 80));
            i4.addView((View) gtaVar, j0f.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(i4, j0f.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout i5 = io9.i(context, 0);
        if (!ag6.a0) {
            i5.addView(textView2, j0f.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i5.addView(textView4, j0f.r(-2, -2, 16));
            i5.addView(textView3, j0f.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            i5.addView(textView3, j0f.t(-2, -2, 16, 0, 0, 10, 0));
            i5.addView(textView4, j0f.r(-2, -2, 16));
            i5.addView(textView2, j0f.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(i5, j0f.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = ag6.a0;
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
        addView(linearLayout, j0f.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i6 = lvb.j5;
        jwb.W(gtaVar, i6, null);
        jwb.X(textView, i6, null);
        int i7 = lvb.A6;
        jwb.X(textView2, i7, null);
        jwb.X(textView3, i7, null);
        jwb.X(textView4, i7, null);
        Drawable mutate = context.getDrawable(2131231981).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jwb.x(textView4, mutate, i7, null, mode);
        Drawable mutate2 = context.getDrawable(2131231982).mutate();
        jwb.x(textView3, mutate2, i7, null, mode);
        qo2 qo2Var = new qo2(null, mutate, 0, pl.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        qo2Var.h = intrinsicWidth;
        qo2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(qo2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(pl.M(2.0f));
        qo2 qo2Var2 = new qo2(null, mutate2, 0, pl.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        qo2Var2.h = intrinsicWidth2;
        qo2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(qo2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(pl.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = lvb.v0(lvb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (ag6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - pl.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(pl.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public bf0 getImageView() {
        return this.a;
    }

    public z8b getPostInfo() {
        return this.w;
    }

    public aeb getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(v8b v8bVar) {
        TLRPC.User user = v8bVar.a;
        pc0 pc0Var = this.n;
        pc0Var.q(user);
        TLRPC.User user2 = v8bVar.a;
        d9b d9bVar = this.a;
        d9bVar.g(user2, pc0Var);
        d9bVar.setRoundRadius(pl.M(46.0f) >> 1);
        this.b.k(v8bVar.a.first_name);
        this.e.setText(v8bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
