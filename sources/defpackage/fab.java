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
public abstract class fab extends FrameLayout {
    public final dab a;
    public final eab b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final zc0 n;
    public final zeb r;
    public final ewb s;
    public z9b w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public fab(Context context, TLRPC.ChatFull chatFull, ewb ewbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new zc0((ewb) null);
        this.r = new zeb(null, false);
        this.x = chatFull;
        this.s = ewbVar;
        dab dabVar = new dab(this, context, ewbVar);
        this.a = dabVar;
        setClipChildren(false);
        boolean z = jh6.a0;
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
        addView(dabVar, b1f.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = gp9.j(context, 0);
        ?? kuaVar = new kua(context);
        this.b = kuaVar;
        ru7.i(kuaVar);
        kuaVar.setTypeface(am.o());
        kuaVar.setTextSize(16);
        kuaVar.setMaxLines(1);
        kuaVar.setTextColor(-16777216);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        kuaVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!jh6.a0) {
            j.addView((View) kuaVar, b1f.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, b1f.r(-2, -2, 80));
        } else {
            j.addView(textView, b1f.r(-2, -2, 80));
            j.addView((View) kuaVar, b1f.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(j, b1f.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = gp9.j(context, 0);
        if (!jh6.a0) {
            j2.addView(textView2, b1f.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, b1f.r(-2, -2, 16));
            j2.addView(textView3, b1f.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            j2.addView(textView3, b1f.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, b1f.r(-2, -2, 16));
            j2.addView(textView2, b1f.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(j2, b1f.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = jh6.a0;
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
        addView(linearLayout, b1f.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i4 = jwb.j5;
        hxb.W(kuaVar, i4, null);
        hxb.X(textView, i4, null);
        int i5 = jwb.A6;
        hxb.X(textView2, i5, null);
        hxb.X(textView3, i5, null);
        hxb.X(textView4, i5, null);
        Drawable mutate = context.getDrawable(2131231983).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.x(textView4, mutate, i5, null, mode);
        Drawable mutate2 = context.getDrawable(2131231984).mutate();
        hxb.x(textView3, mutate2, i5, null, mode);
        zo2 zo2Var = new zo2(null, mutate, 0, am.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        zo2Var.h = intrinsicWidth;
        zo2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(zo2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(am.M(2.0f));
        zo2 zo2Var2 = new zo2(null, mutate2, 0, am.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        zo2Var2.h = intrinsicWidth2;
        zo2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(zo2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(am.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int w0 = jwb.w0(jwb.d7, this.s);
            Paint paint = this.h;
            paint.setColor(w0);
            if (jh6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - am.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(am.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public lf0 getImageView() {
        return this.a;
    }

    public z9b getPostInfo() {
        return this.w;
    }

    public zeb getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(v9b v9bVar) {
        TLRPC.User user = v9bVar.a;
        zc0 zc0Var = this.n;
        zc0Var.q(user);
        TLRPC.User user2 = v9bVar.a;
        dab dabVar = this.a;
        dabVar.g(user2, zc0Var);
        dabVar.setRoundRadius(am.M(46.0f) >> 1);
        this.b.k(v9bVar.a.first_name);
        this.e.setText(v9bVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
