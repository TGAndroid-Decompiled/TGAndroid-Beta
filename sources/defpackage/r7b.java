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
public abstract class r7b extends FrameLayout {
    public final p7b a;
    public final q7b b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final oc0 n;
    public final jcb r;
    public final rtb s;
    public l7b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public r7b(Context context, TLRPC.ChatFull chatFull, rtb rtbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new oc0((rtb) null);
        this.r = new jcb(null, false);
        this.x = chatFull;
        this.s = rtbVar;
        p7b p7bVar = new p7b(this, context, rtbVar);
        this.a = p7bVar;
        setClipChildren(false);
        boolean z = of6.a0;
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
        addView(p7bVar, sye.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = cn9.j(context, 0);
        ?? traVar = new tra(context);
        this.b = traVar;
        ds7.i(traVar);
        traVar.setTypeface(ol.o());
        traVar.setTextSize(16);
        traVar.setMaxLines(1);
        traVar.setTextColor(-16777216);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        traVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!of6.a0) {
            j.addView((View) traVar, sye.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, sye.r(-2, -2, 80));
        } else {
            j.addView(textView, sye.r(-2, -2, 80));
            j.addView((View) traVar, sye.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(j, sye.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = cn9.j(context, 0);
        if (!of6.a0) {
            j2.addView(textView2, sye.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, sye.r(-2, -2, 16));
            j2.addView(textView3, sye.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            j2.addView(textView3, sye.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, sye.r(-2, -2, 16));
            j2.addView(textView2, sye.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(j2, sye.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = of6.a0;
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
        addView(linearLayout, sye.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i4 = wtb.j5;
        uub.W(traVar, i4, null);
        uub.X(textView, i4, null);
        int i5 = wtb.A6;
        uub.X(textView2, i5, null);
        uub.X(textView3, i5, null);
        uub.X(textView4, i5, null);
        Drawable mutate = context.getDrawable(2131231981).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.x(textView4, mutate, i5, null, mode);
        Drawable mutate2 = context.getDrawable(2131231982).mutate();
        uub.x(textView3, mutate2, i5, null, mode);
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
            int v0 = wtb.v0(wtb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(v0);
            if (of6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - ol.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(ol.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public af0 getImageView() {
        return this.a;
    }

    public l7b getPostInfo() {
        return this.w;
    }

    public jcb getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(h7b h7bVar) {
        TLRPC.User user = h7bVar.a;
        oc0 oc0Var = this.n;
        oc0Var.q(user);
        TLRPC.User user2 = h7bVar.a;
        p7b p7bVar = this.a;
        p7bVar.g(user2, oc0Var);
        p7bVar.setRoundRadius(ol.M(46.0f) >> 1);
        this.b.k(h7bVar.a.first_name);
        this.e.setText(h7bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
