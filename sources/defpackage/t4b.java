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
public abstract class t4b extends FrameLayout {
    public final r4b a;
    public final s4b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final rc0 n;
    public final n9b r;
    public final wqb s;
    public n4b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public t4b(Context context, TLRPC.ChatFull chatFull, wqb wqbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new rc0((wqb) null);
        this.r = new n9b(null, false);
        this.x = chatFull;
        this.s = wqbVar;
        r4b r4bVar = new r4b(this, context, wqbVar);
        this.a = r4bVar;
        setClipChildren(false);
        boolean z = nd6.a0;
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
        addView(r4bVar, dve.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = mk9.j(context, 0);
        ?? yoaVar = new yoa(context);
        this.b = yoaVar;
        op7.i(yoaVar);
        yoaVar.setTypeface(hm.o());
        yoaVar.setTextSize(16);
        yoaVar.setMaxLines(1);
        yoaVar.setTextColor(-16777216);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        yoaVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!nd6.a0) {
            j.addView((View) yoaVar, dve.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, dve.r(-2, -2, 80));
        } else {
            j.addView(textView, dve.r(-2, -2, 80));
            j.addView((View) yoaVar, dve.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(j, dve.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = mk9.j(context, 0);
        if (!nd6.a0) {
            j2.addView(textView2, dve.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, dve.r(-2, -2, 16));
            j2.addView(textView3, dve.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            j2.addView(textView3, dve.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, dve.r(-2, -2, 16));
            j2.addView(textView2, dve.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(j2, dve.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = nd6.a0;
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
        addView(linearLayout, dve.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i4 = brb.j5;
        asb.W(yoaVar, i4, null);
        asb.X(textView, i4, null);
        int i5 = brb.A6;
        asb.X(textView2, i5, null);
        asb.X(textView3, i5, null);
        asb.X(textView4, i5, null);
        Drawable mutate = context.getDrawable(2131231979).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.x(textView4, mutate, i5, null, mode);
        Drawable mutate2 = context.getDrawable(2131231980).mutate();
        asb.x(textView3, mutate2, i5, null, mode);
        go2 go2Var = new go2(null, mutate, 0, hm.L(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        go2Var.h = intrinsicWidth;
        go2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(go2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(hm.L(2.0f));
        go2 go2Var2 = new go2(null, mutate2, 0, hm.L(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        go2Var2.h = intrinsicWidth2;
        go2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(go2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(hm.L(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = brb.v0(brb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (nd6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - hm.L(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(hm.L(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public df0 getImageView() {
        return this.a;
    }

    public n4b getPostInfo() {
        return this.w;
    }

    public n9b getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(j4b j4bVar) {
        TLRPC.User user = j4bVar.a;
        rc0 rc0Var = this.n;
        rc0Var.q(user);
        TLRPC.User user2 = j4bVar.a;
        r4b r4bVar = this.a;
        r4bVar.g(user2, rc0Var);
        r4bVar.setRoundRadius(hm.L(46.0f) >> 1);
        this.b.k(j4bVar.a.first_name);
        this.e.setText(j4bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
