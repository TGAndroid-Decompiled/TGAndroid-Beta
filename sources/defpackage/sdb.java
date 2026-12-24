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
public abstract class sdb extends FrameLayout {
    public final qdb a;
    public final rdb b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final ad0 n;
    public final lib r;
    public final k0c s;
    public mdb w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public sdb(Context context, TLRPC.ChatFull chatFull, k0c k0cVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new ad0((k0c) null);
        this.r = new lib(null, false);
        this.x = chatFull;
        this.s = k0cVar;
        qdb qdbVar = new qdb(this, context, k0cVar);
        this.a = qdbVar;
        setClipChildren(false);
        boolean z = wi6.a0;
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
        addView(qdbVar, n6f.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i4 = nu9.i(context, 0);
        ?? xxaVar = new xxa(context);
        this.b = xxaVar;
        xw7.i(xxaVar);
        xxaVar.setTypeface(bm.o());
        xxaVar.setTextSize(16);
        xxaVar.setMaxLines(1);
        xxaVar.setTextColor(-16777216);
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        xxaVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!wi6.a0) {
            i4.addView((View) xxaVar, n6f.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            i4.addView(textView, n6f.r(-2, -2, 80));
        } else {
            i4.addView(textView, n6f.r(-2, -2, 80));
            i4.addView((View) xxaVar, n6f.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(i4, n6f.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout i5 = nu9.i(context, 0);
        if (!wi6.a0) {
            i5.addView(textView2, n6f.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            i5.addView(textView4, n6f.r(-2, -2, 16));
            i5.addView(textView3, n6f.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            i5.addView(textView3, n6f.t(-2, -2, 16, 0, 0, 10, 0));
            i5.addView(textView4, n6f.r(-2, -2, 16));
            i5.addView(textView2, n6f.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(i5, n6f.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = wi6.a0;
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
        addView(linearLayout, n6f.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i6 = p0c.d5;
        r1c.W(xxaVar, i6, null);
        r1c.X(textView, i6, null);
        int i7 = p0c.u6;
        r1c.X(textView2, i7, null);
        r1c.X(textView3, i7, null);
        r1c.X(textView4, i7, null);
        Drawable mutate = context.getDrawable(2131231987).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.x(textView4, mutate, i7, null, mode);
        Drawable mutate2 = context.getDrawable(2131231988).mutate();
        r1c.x(textView3, mutate2, i7, null, mode);
        jp2 jp2Var = new jp2(null, mutate, 0, bm.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        jp2Var.h = intrinsicWidth;
        jp2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(jp2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(bm.M(2.0f));
        jp2 jp2Var2 = new jp2(null, mutate2, 0, bm.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        jp2Var2.h = intrinsicWidth2;
        jp2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(jp2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(bm.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = p0c.u0(p0c.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (wi6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(bm.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public mf0 getImageView() {
        return this.a;
    }

    public mdb getPostInfo() {
        return this.w;
    }

    public lib getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(idb idbVar) {
        TLRPC.User user = idbVar.a;
        ad0 ad0Var = this.n;
        ad0Var.q(user);
        TLRPC.User user2 = idbVar.a;
        qdb qdbVar = this.a;
        qdbVar.g(user2, ad0Var);
        qdbVar.setRoundRadius(bm.M(46.0f) >> 1);
        this.b.k(idbVar.a.first_name);
        this.e.setText(idbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
