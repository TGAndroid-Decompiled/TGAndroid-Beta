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
public abstract class o9b extends FrameLayout {
    public final m9b a;
    public final n9b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final uc0 n;
    public final jeb r;
    public final nvb s;
    public i9b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public o9b(Context context, TLRPC.ChatFull chatFull, nvb nvbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new uc0((nvb) null);
        this.r = new jeb(null, false);
        this.x = chatFull;
        this.s = nvbVar;
        m9b m9bVar = new m9b(this, context, nvbVar);
        this.a = m9bVar;
        setClipChildren(false);
        boolean z = fg6.a0;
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
        addView(m9bVar, n0f.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = to9.j(context, 0);
        ?? ttaVar = new tta(context);
        this.b = ttaVar;
        yt7.i(ttaVar);
        ttaVar.setTypeface(ul.o());
        ttaVar.setTextSize(16);
        ttaVar.setMaxLines(1);
        ttaVar.setTextColor(-16777216);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ttaVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!fg6.a0) {
            j.addView((View) ttaVar, n0f.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, n0f.r(-2, -2, 80));
        } else {
            j.addView(textView, n0f.r(-2, -2, 80));
            j.addView((View) ttaVar, n0f.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(j, n0f.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = to9.j(context, 0);
        if (!fg6.a0) {
            j2.addView(textView2, n0f.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, n0f.r(-2, -2, 16));
            j2.addView(textView3, n0f.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            j2.addView(textView3, n0f.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, n0f.r(-2, -2, 16));
            j2.addView(textView2, n0f.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(j2, n0f.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = fg6.a0;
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
        addView(linearLayout, n0f.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i4 = svb.j5;
        qwb.W(ttaVar, i4, null);
        qwb.X(textView, i4, null);
        int i5 = svb.A6;
        qwb.X(textView2, i5, null);
        qwb.X(textView3, i5, null);
        qwb.X(textView4, i5, null);
        Drawable mutate = context.getDrawable(2131231981).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.x(textView4, mutate, i5, null, mode);
        Drawable mutate2 = context.getDrawable(2131231982).mutate();
        qwb.x(textView3, mutate2, i5, null, mode);
        uo2 uo2Var = new uo2(null, mutate, 0, ul.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        uo2Var.h = intrinsicWidth;
        uo2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(uo2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(ul.M(2.0f));
        uo2 uo2Var2 = new uo2(null, mutate2, 0, ul.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        uo2Var2.h = intrinsicWidth2;
        uo2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(uo2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(ul.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int w0 = svb.w0(svb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(w0);
            if (fg6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - ul.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(ul.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public gf0 getImageView() {
        return this.a;
    }

    public i9b getPostInfo() {
        return this.w;
    }

    public jeb getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(e9b e9bVar) {
        TLRPC.User user = e9bVar.a;
        uc0 uc0Var = this.n;
        uc0Var.q(user);
        TLRPC.User user2 = e9bVar.a;
        m9b m9bVar = this.a;
        m9bVar.g(user2, uc0Var);
        m9bVar.setRoundRadius(ul.M(46.0f) >> 1);
        this.b.k(e9bVar.a.first_name);
        this.e.setText(e9bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
