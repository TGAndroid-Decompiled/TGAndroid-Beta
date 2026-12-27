package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class sx1 extends LinearLayout {
    public final krd a;
    public final dr b;
    public final dr c;
    public Boolean d;
    public boolean e;
    public float f;

    public sx1(go0 go0Var, et1 et1Var, krd krdVar, Context context) {
        super(context);
        dr drVar = new dr(this);
        this.b = drVar;
        dr drVar2 = new dr(this);
        this.c = drVar2;
        this.a = krdVar;
        ux1 c = ux1.c(go0Var, et1Var, krdVar, context);
        drVar.a = c;
        c.setOnClickListener(new o30((byte) 1));
        m6h.b((ux1) drVar.a, 0.065f, 2.0f);
        ux1 c2 = ux1.c(go0Var, et1Var, krdVar, context);
        drVar2.a = c2;
        c2.setOnClickListener(new o30((byte) 1));
        m6h.b((ux1) drVar2.a, 0.065f, 2.0f);
        a(drVar, qo6.M0(2131745825, null), 2131231520, false);
        a(drVar2, qo6.M0(2131750505, null), 2131231512, true);
        setOrientation(0);
        setClipChildren(false);
        addView((ux1) drVar.a, tzg.m(1.0f, 0, 56, 1, -1, 0));
        addView((ux1) drVar2.a, tzg.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(dr drVar, String str, int i, boolean z) {
        Drawable drawable;
        Drawable drawable2;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
        textView.setCompoundDrawablePadding(an.M(6.0f));
        textView.setTypeface(an.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (z) {
            drawable2 = mutate;
            drawable = null;
        } else {
            drawable = mutate;
            drawable2 = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        drVar.b = textView;
        drVar.c = mutate;
        b(drVar);
        ((ux1) drVar.a).addView(textView, tzg.e(-2, -2, 17));
    }

    public final void b(dr drVar) {
        int i;
        int i2;
        krd krdVar = this.a;
        boolean h1 = ord.h1(krdVar);
        if (h1) {
            i = ord.A6;
        } else {
            i = ord.Gl;
        }
        int u0 = ord.u0(i, krdVar);
        if (h1) {
            i2 = ord.A6;
        } else {
            i2 = ord.Fl;
        }
        int u02 = ord.u0(i2, krdVar);
        ((TextView) drVar.b).setTextColor(u0);
        ((Drawable) drVar.c).setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(dr drVar) {
        int i;
        float f = this.f * ((bp0) drVar.d).e;
        float f2 = (1.0f - f) * (-an.M(54.0f));
        float interpolation = (1.0f - up.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (drVar == this.b) {
            interpolation *= -1.0f;
        }
        ((ux1) drVar.a).setTranslationX(interpolation);
        ((ux1) drVar.a).setTranslationY(f2);
        ((ux1) drVar.a).setAlpha(f);
        ux1 ux1Var = (ux1) drVar.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        ux1Var.setVisibility(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean o;
        krd krdVar = this.a;
        if (krdVar != null) {
            o = krdVar.a();
        } else {
            o = ord.I.o();
        }
        Boolean bool = this.d;
        if (bool == null || o != bool.booleanValue() || ord.h1(krdVar) != this.e) {
            this.e = ord.h1(krdVar);
            this.d = Boolean.valueOf(o);
            b(this.b);
            b(this.c);
        }
        super.dispatchDraw(canvas);
    }

    public View getForwardButton() {
        return (ux1) this.c.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c(this.c);
        c(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((ux1) this.c.a).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((ux1) this.b.a).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.f != f) {
            this.f = f;
            c(this.c);
            c(this.b);
        }
    }
}
