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
public abstract class pkb extends FrameLayout {
    public final nkb a;
    public final okb b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final le0 n;
    public final ipb r;
    public final z6c s;
    public kkb w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public pkb(Context context, TLRPC.ChatFull chatFull, z6c z6cVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new le0((z6c) null);
        this.r = new ipb(null, false);
        this.x = chatFull;
        this.s = z6cVar;
        nkb nkbVar = new nkb(this, context, z6cVar);
        this.a = nkbVar;
        setClipChildren(false);
        boolean z = uo6.a0;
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
        addView(nkbVar, eff.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = hd9.j(context, 0);
        ?? q4bVar = new q4b(context);
        this.b = q4bVar;
        v28.i(q4bVar);
        q4bVar.setTypeface(cn.o());
        q4bVar.setTextSize(16);
        q4bVar.setMaxLines(1);
        q4bVar.setTextColor(-16777216);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        q4bVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!uo6.a0) {
            j.addView((View) q4bVar, eff.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, eff.r(-2, -2, 80));
        } else {
            j.addView(textView, eff.r(-2, -2, 80));
            j.addView((View) q4bVar, eff.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(j, eff.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = hd9.j(context, 0);
        if (!uo6.a0) {
            j2.addView(textView2, eff.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, eff.r(-2, -2, 16));
            j2.addView(textView3, eff.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            j2.addView(textView3, eff.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, eff.r(-2, -2, 16));
            j2.addView(textView2, eff.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(j2, eff.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = uo6.a0;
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
        addView(linearLayout, eff.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i4 = d7c.d5;
        f8c.W(q4bVar, i4, null);
        f8c.X(textView, i4, null);
        int i5 = d7c.u6;
        f8c.X(textView2, i5, null);
        f8c.X(textView3, i5, null);
        f8c.X(textView4, i5, null);
        Drawable mutate = context.getDrawable(2131231988).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.x(textView4, mutate, i5, null, mode);
        Drawable mutate2 = context.getDrawable(2131231989).mutate();
        f8c.x(textView3, mutate2, i5, null, mode);
        qr2 qr2Var = new qr2(null, mutate, 0, cn.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        qr2Var.h = intrinsicWidth;
        qr2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(qr2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(cn.M(2.0f));
        qr2 qr2Var2 = new qr2(null, mutate2, 0, cn.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        qr2Var2.h = intrinsicWidth2;
        qr2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(qr2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(cn.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = d7c.u0(d7c.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (uo6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - cn.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(cn.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public yg0 getImageView() {
        return this.a;
    }

    public kkb getPostInfo() {
        return this.w;
    }

    public ipb getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(gkb gkbVar) {
        TLRPC.User user = gkbVar.a;
        le0 le0Var = this.n;
        le0Var.q(user);
        TLRPC.User user2 = gkbVar.a;
        nkb nkbVar = this.a;
        nkbVar.g(user2, le0Var);
        nkbVar.setRoundRadius(cn.M(46.0f) >> 1);
        this.b.k(gkbVar.a.first_name);
        this.e.setText(gkbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
