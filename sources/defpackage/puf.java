package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class puf extends FrameLayout {
    public final ule a;
    public final FrameLayout b;
    public final sd0 c;
    public final cg0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final ouf h;
    public final ImageView n;
    public k2d r;
    public String s;

    public puf(ule uleVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new sd0((ule) null);
        this.a = uleVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, euh.c(-1.0f, -1));
        int i = yle.U6;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(i, uleVar);
        int i2 = yle.c6;
        qw9 X = yle.X(u0, yle.s(u02, yle.u0(i2, uleVar)), nm.M(32.0f), nm.M(32.0f));
        wme M = ane.M(i);
        wme p = ane.p(i, i2);
        frameLayout.setBackground(X);
        ane.j(frameLayout, X, M, p, uleVar);
        u0i.b(this, 0.02f, 1.2f);
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.setRoundRadius(nm.M(18.0f));
        frameLayout.addView(cg0Var, euh.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        ane.X(textView, yle.A6, uleVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(nm.o());
        frameLayout.addView(textView, euh.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        ouf oufVar = new ouf(this, context);
        this.h = oufVar;
        frameLayout.addView(oufVar, euh.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232043);
        ane.s(imageView, yle.x6, uleVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, euh.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new th(this, uleVar, runnable, runnable2, (byte) 22));
    }

    public final void a(k2d k2dVar, String str) {
        long j;
        boolean z;
        k2d k2dVar2 = this.r;
        long j2 = 0;
        if (k2dVar2 == null) {
            j = 0;
        } else {
            j = k2dVar2.id;
        }
        if (k2dVar != null) {
            j2 = k2dVar.id;
        }
        if (j != j2) {
            z = true;
        } else {
            z = false;
        }
        this.r = k2dVar;
        this.s = str;
        setClickable(!TextUtils.isEmpty(str));
        k2d k2dVar3 = this.r;
        TextView textView = this.f;
        ImageView imageView = this.n;
        ouf oufVar = this.h;
        cg0 cg0Var = this.d;
        if (k2dVar3 != null) {
            setClickable(true);
            setVisibility(0);
            k2d k2dVar4 = this.r;
            sd0 sd0Var = this.c;
            sd0Var.p(k2dVar4);
            cg0Var.g(this.r, sd0Var);
            textView.setText(faf.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                oufVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            oufVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable I = yle.I(nm.M(34.0f), -1);
                this.e = I;
                ane.x(cg0Var, I, yle.xi, this.a, PorterDuff.Mode.SRC_IN);
            }
            cg0Var.setImageDrawable(new wo2(this.e, getContext().getResources().getDrawable(2131231842).mutate()));
            textView.setText(fj6.M0(2131742506, null));
            oufVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            oufVar.c(null, true);
        }
    }

    public float getContentBottom() {
        FrameLayout frameLayout = this.b;
        return (frameLayout.getScaleY() * (frameLayout.getHeight() - frameLayout.getPivotY())) + frameLayout.getPivotY() + frameLayout.getY();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout = this.b;
        int round = Math.round((getMeasuredHeight() - (frameLayout.getScaleY() * frameLayout.getMeasuredHeight())) / 2.0f);
        frameLayout.layout(0, round, frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight() + round);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ouf oufVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) oufVar.getLayoutParams();
        int ceil = ((int) Math.ceil(oufVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
        setMeasuredDimension(View.resolveSize(Math.max(getMeasuredWidth(), ceil), i), getMeasuredHeight());
        int max = Math.max(getMeasuredWidth(), ceil);
        float measuredWidth = getMeasuredWidth() / max;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        FrameLayout frameLayout = this.b;
        frameLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        frameLayout.setScaleX(measuredWidth);
        frameLayout.setScaleY(measuredWidth);
    }
}
