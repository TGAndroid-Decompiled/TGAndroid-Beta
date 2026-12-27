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
public abstract class hlb extends FrameLayout {
    public final flb a;
    public final glb b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Paint h;
    public final je0 n;
    public final aqb r;
    public final krd s;
    public clb w;
    public final TLRPC.ChatFull x;
    public boolean y;

    public hlb(Context context, TLRPC.ChatFull chatFull, krd krdVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        this.h = new Paint(1);
        this.n = new je0((krd) null);
        this.r = new aqb(null, false);
        this.x = chatFull;
        this.s = krdVar;
        flb flbVar = new flb(this, context, krdVar);
        this.a = flbVar;
        setClipChildren(false);
        boolean z = qo6.a0;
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
        addView(flbVar, tzg.d(46, 46.0f, i3, f, 0.0f, f2, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = de9.j(context, 0);
        ?? i5bVar = new i5b(context);
        this.b = i5bVar;
        e38.i(i5bVar);
        i5bVar.setTypeface(an.o());
        i5bVar.setTextSize(16);
        i5bVar.setMaxLines(1);
        i5bVar.setTextColor(-16777216);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        i5bVar.setGravity(i2);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-16777216);
        if (!qo6.a0) {
            j.addView((View) i5bVar, tzg.q(0, -2, 1.0f, 0, 0, 0, 16, 0));
            j.addView(textView, tzg.r(-2, -2, 80));
        } else {
            j.addView(textView, tzg.r(-2, -2, 80));
            j.addView((View) i5bVar, tzg.q(0, -2, 1.0f, 0, 16, 0, 0, 0));
        }
        linearLayout.addView(j, tzg.d(-1, -2.0f, 8388659, 0.0f, 7.0f, 0.0f, 0.0f));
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
        LinearLayout j2 = de9.j(context, 0);
        if (!qo6.a0) {
            j2.addView(textView2, tzg.q(0, -2, 1.0f, 0, 0, 0, 8, 0));
            j2.addView(textView4, tzg.r(-2, -2, 16));
            j2.addView(textView3, tzg.t(-2, -2, 16, 10, 0, 0, 0));
        } else {
            j2.addView(textView3, tzg.t(-2, -2, 16, 0, 0, 10, 0));
            j2.addView(textView4, tzg.r(-2, -2, 16));
            j2.addView(textView2, tzg.q(0, -2, 1.0f, 0, 8, 0, 0, 0));
        }
        linearLayout.addView(j2, tzg.d(-1, -2.0f, 8388659, 0.0f, 3.0f, 0.0f, 9.0f));
        boolean z2 = qo6.a0;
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
        addView(linearLayout, tzg.d(-1, -2.0f, 0, f3, 0.0f, f4, 0.0f));
        int i4 = ord.d5;
        qsd.W(i5bVar, i4, null);
        qsd.X(textView, i4, null);
        int i5 = ord.u6;
        qsd.X(textView2, i5, null);
        qsd.X(textView3, i5, null);
        qsd.X(textView4, i5, null);
        Drawable mutate = context.getDrawable(2131231988).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.x(textView4, mutate, i5, null, mode);
        Drawable mutate2 = context.getDrawable(2131231989).mutate();
        qsd.x(textView3, mutate2, i5, null, mode);
        kr2 kr2Var = new kr2(null, mutate, 0, an.M(1.0f));
        int intrinsicWidth = mutate2.getIntrinsicWidth();
        int intrinsicHeight = mutate2.getIntrinsicHeight();
        kr2Var.h = intrinsicWidth;
        kr2Var.n = intrinsicHeight;
        textView4.setCompoundDrawablesWithIntrinsicBounds(kr2Var, (Drawable) null, (Drawable) null, (Drawable) null);
        textView4.setCompoundDrawablePadding(an.M(2.0f));
        kr2 kr2Var2 = new kr2(null, mutate2, 0, an.M(1.0f));
        int intrinsicWidth2 = mutate2.getIntrinsicWidth();
        int intrinsicHeight2 = mutate2.getIntrinsicHeight();
        kr2Var2.h = intrinsicWidth2;
        kr2Var2.n = intrinsicHeight2;
        textView3.setCompoundDrawablesWithIntrinsicBounds(kr2Var2, (Drawable) null, (Drawable) null, (Drawable) null);
        textView3.setCompoundDrawablePadding(an.M(2.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.y) {
            int u0 = ord.u0(ord.X6, this.s);
            Paint paint = this.h;
            paint.setColor(u0);
            if (qo6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - an.M(72.0f), getHeight(), paint);
            } else {
                canvas.drawRect(an.M(72.0f), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public vg0 getImageView() {
        return this.a;
    }

    public clb getPostInfo() {
        return this.w;
    }

    public aqb getStoryAvatarParams() {
        return this.r;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.g();
    }

    public void setData(ykb ykbVar) {
        TLRPC.User user = ykbVar.a;
        je0 je0Var = this.n;
        je0Var.q(user);
        TLRPC.User user2 = ykbVar.a;
        flb flbVar = this.a;
        flbVar.g(user2, je0Var);
        flbVar.setRoundRadius(an.M(46.0f) >> 1);
        this.b.k(ykbVar.a.first_name);
        this.e.setText(ykbVar.b);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
    }

    public void setImageViewAction(View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }
}
