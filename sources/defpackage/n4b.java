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
public abstract class n4b extends FrameLayout {
    public final l4b a;
    public final m4b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final rb0 n;
    public final f9b r;
    public final kqb s;
    public h4b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public n4b(Context context, TLRPC.ChatFull chatFull, kqb kqbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new rb0((kqb) null);
        this.r = new f9b(null, false);
        this.x = chatFull;
        this.s = kqbVar;
        l4b l4bVar = new l4b(this, context, kqbVar);
        this.a = l4bVar;
        setClipChildren(false);
        boolean z = sc6.a0;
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
        addView(l4bVar, que.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = ck9.j(context, 0);
        ?? qoaVar = new qoa(context);
        this.b = qoaVar;
        ep7.i(qoaVar);
        qoaVar.setTypeface(gl.o());
        qoaVar.setTextSize(16);
        qoaVar.setMaxLines(1);
        qoaVar.setTextColor(-16777216);
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        qoaVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!sc6.a0) {
            j.addView((View) qoaVar, que.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, que.r(-2, -2, 80));
        } else {
            j.addView(textView, que.r(-2, -2, 80));
            j.addView((View) qoaVar, que.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(j, que.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = ck9.j(context, 0);
        if (!sc6.a0) {
            j2.addView(textView2, que.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, que.r(-2, -2, 16));
            j2.addView(textView3, que.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            j2.addView(textView3, que.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, que.r(-2, -2, 16));
            j2.addView(textView2, que.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(j2, que.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = sc6.a0;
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
        addView(linearLayout, que.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i4 = pqb.j5;
        nrb.W(qoaVar, i4, null);
        nrb.X(textView, i4, null);
        int i5 = pqb.A6;
        nrb.X(textView2, i5, null);
        nrb.X(textView3, i5, null);
        nrb.X(textView4, i5, null);
        Drawable mutate = context.getDrawable(2131231981).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.x(textView4, mutate, i5, null, mode);
        Drawable mutate2 = context.getDrawable(2131231982).mutate();
        nrb.x(textView3, mutate2, i5, null, mode);
        in2 in2Var = new in2(null, mutate, 0, gl.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        in2Var.h = intrinsicWidth;
        in2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(in2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(gl.M(2.0f));
        in2 in2Var2 = new in2(null, mutate2, 0, gl.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        in2Var2.h = intrinsicWidth2;
        in2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(in2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(gl.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = pqb.v0(pqb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (sc6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - gl.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(gl.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public de0 getImageView() {
        return this.a;
    }

    public h4b getPostInfo() {
        return this.w;
    }

    public f9b getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(d4b d4bVar) {
        TLRPC.User user = d4bVar.a;
        rb0 rb0Var = this.n;
        rb0Var.q(user);
        TLRPC.User user2 = d4bVar.a;
        l4b l4bVar = this.a;
        l4bVar.g(user2, rb0Var);
        l4bVar.setRoundRadius(gl.M(46.0f) >> 1);
        this.b.k(d4bVar.a.first_name);
        this.e.setText(d4bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
