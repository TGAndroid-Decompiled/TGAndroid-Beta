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
public abstract class s7b extends FrameLayout {
    public final q7b a;
    public final r7b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final oc0 n;
    public final kcb r;
    public final stb s;
    public m7b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public s7b(Context context, TLRPC.ChatFull chatFull, stb stbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new oc0((stb) null);
        this.r = new kcb(null, false);
        this.x = chatFull;
        this.s = stbVar;
        q7b q7bVar = new q7b(this, context, stbVar);
        this.a = q7bVar;
        setClipChildren(false);
        boolean z = pf6.a0;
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
        addView(q7bVar, tye.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = dn9.j(context, 0);
        ?? uraVar = new ura(context);
        this.b = uraVar;
        es7.i(uraVar);
        uraVar.setTypeface(ol.o());
        uraVar.setTextSize(16);
        uraVar.setMaxLines(1);
        uraVar.setTextColor(-16777216);
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        uraVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!pf6.a0) {
            j.addView((View) uraVar, tye.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, tye.r(-2, -2, 80));
        } else {
            j.addView(textView, tye.r(-2, -2, 80));
            j.addView((View) uraVar, tye.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(j, tye.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = dn9.j(context, 0);
        if (!pf6.a0) {
            j2.addView(textView2, tye.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, tye.r(-2, -2, 16));
            j2.addView(textView3, tye.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            j2.addView(textView3, tye.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, tye.r(-2, -2, 16));
            j2.addView(textView2, tye.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(j2, tye.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = pf6.a0;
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
        addView(linearLayout, tye.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i4 = xtb.j5;
        vub.W(uraVar, i4, null);
        vub.X(textView, i4, null);
        int i5 = xtb.A6;
        vub.X(textView2, i5, null);
        vub.X(textView3, i5, null);
        vub.X(textView4, i5, null);
        Drawable mutate = context.getDrawable(2131231981).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vub.x(textView4, mutate, i5, null, mode);
        Drawable mutate2 = context.getDrawable(2131231982).mutate();
        vub.x(textView3, mutate2, i5, null, mode);
        po2 po2Var = new po2(null, mutate, 0, ol.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        po2Var.h = intrinsicWidth;
        po2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(po2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(ol.M(2.0f));
        po2 po2Var2 = new po2(null, mutate2, 0, ol.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        po2Var2.h = intrinsicWidth2;
        po2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(po2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(ol.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int v0 = xtb.v0(xtb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (pf6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - ol.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(ol.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public af0 getImageView() {
        return this.a;
    }

    public m7b getPostInfo() {
        return this.w;
    }

    public kcb getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(i7b i7bVar) {
        TLRPC.User user = i7bVar.a;
        oc0 oc0Var = this.n;
        oc0Var.q(user);
        TLRPC.User user2 = i7bVar.a;
        q7b q7bVar = this.a;
        q7bVar.g(user2, oc0Var);
        q7bVar.setRoundRadius(ol.M(46.0f) >> 1);
        this.b.k(i7bVar.a.first_name);
        this.e.setText(i7bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
