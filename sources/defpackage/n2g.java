package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class n2g extends FrameLayout {
    public final wue a;
    public final FrameLayout b;
    public final nd0 c;
    public final wf0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final m2g h;
    public final ImageView n;
    public s8d r;
    public String s;

    public n2g(wue wueVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new nd0((wue) null);
        this.a = wueVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, g2i.c(-1.0f, -1));
        int i = ave.U6;
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(i, wueVar);
        int i2 = ave.c6;
        rq9 X = ave.X(u0, ave.s(u02, ave.u0(i2, wueVar)), pm.M(32.0f), pm.M(32.0f));
        xve M = bwe.M(i);
        xve p = bwe.p(i, i2);
        frameLayout.setBackground(X);
        bwe.j(frameLayout, X, M, p, wueVar);
        u8i.b(this, 0.02f, 1.2f);
        wf0 wf0Var = new wf0(context);
        this.d = wf0Var;
        wf0Var.setRoundRadius(pm.M(18.0f));
        frameLayout.addView(wf0Var, g2i.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        bwe.X(textView, ave.A6, wueVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pm.o());
        frameLayout.addView(textView, g2i.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        m2g m2gVar = new m2g(this, context);
        this.h = m2gVar;
        frameLayout.addView(m2gVar, g2i.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232043);
        bwe.s(imageView, ave.x6, wueVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, g2i.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new vh(this, wueVar, runnable, runnable2, (byte) 22));
    }

    public final void a(s8d s8dVar, String str) {
        long j;
        boolean z;
        s8d s8dVar2 = this.r;
        long j2 = 0;
        if (s8dVar2 == null) {
            j = 0;
        } else {
            j = s8dVar2.id;
        }
        if (s8dVar != null) {
            j2 = s8dVar.id;
        }
        if (j != j2) {
            z = true;
        } else {
            z = false;
        }
        this.r = s8dVar;
        this.s = str;
        setClickable(!TextUtils.isEmpty(str));
        s8d s8dVar3 = this.r;
        TextView textView = this.f;
        ImageView imageView = this.n;
        m2g m2gVar = this.h;
        wf0 wf0Var = this.d;
        if (s8dVar3 != null) {
            setClickable(true);
            setVisibility(0);
            s8d s8dVar4 = this.r;
            nd0 nd0Var = this.c;
            nd0Var.p(s8dVar4);
            wf0Var.g(this.r, nd0Var);
            textView.setText(iif.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                m2gVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            m2gVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable I = ave.I(pm.M(34.0f), -1);
                this.e = I;
                bwe.x(wf0Var, I, ave.xi, this.a, PorterDuff.Mode.SRC_IN);
            }
            wf0Var.setImageDrawable(new in2(this.e, getContext().getResources().getDrawable(2131231842).mutate()));
            textView.setText(rf6.M0(2131742504, null));
            m2gVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            m2gVar.c(null, true);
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
        m2g m2gVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) m2gVar.getLayoutParams();
        int ceil = ((int) Math.ceil(m2gVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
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
