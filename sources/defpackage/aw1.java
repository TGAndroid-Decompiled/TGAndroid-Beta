package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class aw1 extends LinearLayout {
    public final k0c a;
    public final eq b;
    public final eq c;
    public Boolean d;
    public boolean e;
    public float f;

    public aw1(sm0 sm0Var, mr1 mr1Var, k0c k0cVar, Context context) {
        super(context);
        eq eqVar = new eq(this);
        this.b = eqVar;
        eq eqVar2 = new eq(this);
        this.c = eqVar2;
        this.a = k0cVar;
        cw1 c = cw1.c(sm0Var, mr1Var, k0cVar, context);
        eqVar.a = c;
        c.setOnClickListener(new f20((byte) 1));
        cdf.b((cw1) eqVar.a, 0.065f, 2.0f);
        cw1 c2 = cw1.c(sm0Var, mr1Var, k0cVar, context);
        eqVar2.a = c2;
        c2.setOnClickListener(new f20((byte) 1));
        cdf.b((cw1) eqVar2.a, 0.065f, 2.0f);
        a(eqVar, wi6.M0(2131745853, null), 2131231519, false);
        a(eqVar2, wi6.M0(2131750538, null), 2131231511, true);
        setOrientation(0);
        setClipChildren(false);
        addView((cw1) eqVar.a, o6f.m(1.0f, 0, 56, 1, -1, 0));
        addView((cw1) eqVar2.a, o6f.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(eq eqVar, String str, int i, boolean z) {
        Drawable drawable;
        Drawable drawable2;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        textView.setCompoundDrawablePadding(bm.M(6.0f));
        textView.setTypeface(bm.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (z) {
            drawable2 = mutate;
            drawable = null;
        } else {
            drawable = mutate;
            drawable2 = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        eqVar.b = textView;
        eqVar.c = mutate;
        b(eqVar);
        ((cw1) eqVar.a).addView(textView, o6f.e(-2, -2, 17));
    }

    public final void b(eq eqVar) {
        int i;
        int i2;
        k0c k0cVar = this.a;
        boolean g1 = p0c.g1(k0cVar);
        if (g1) {
            i = p0c.A6;
        } else {
            i = p0c.Gl;
        }
        int u0 = p0c.u0(i, k0cVar);
        if (g1) {
            i2 = p0c.A6;
        } else {
            i2 = p0c.Fl;
        }
        int u02 = p0c.u0(i2, k0cVar);
        ((TextView) eqVar.b).setTextColor(u0);
        ((Drawable) eqVar.c).setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(eq eqVar) {
        int i;
        float f = this.f * ((mn0) eqVar.d).e;
        float f2 = (1.0f - f) * (-bm.M(54.0f));
        float interpolation = (1.0f - vo.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (eqVar == this.b) {
            interpolation *= -1.0f;
        }
        ((cw1) eqVar.a).setTranslationX(interpolation);
        ((cw1) eqVar.a).setTranslationY(f2);
        ((cw1) eqVar.a).setAlpha(f);
        cw1 cw1Var = (cw1) eqVar.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        cw1Var.setVisibility(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean o;
        k0c k0cVar = this.a;
        if (k0cVar != null) {
            o = k0cVar.a();
        } else {
            o = p0c.I.o();
        }
        Boolean bool = this.d;
        if (bool == null || o != bool.booleanValue() || p0c.g1(k0cVar) != this.e) {
            this.e = p0c.g1(k0cVar);
            this.d = Boolean.valueOf(o);
            b(this.b);
            b(this.c);
        }
        super.dispatchDraw(canvas);
    }

    public View getForwardButton() {
        return (cw1) this.c.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c(this.c);
        c(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((cw1) this.c.a).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((cw1) this.b.a).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.f != f) {
            this.f = f;
            c(this.c);
            c(this.b);
        }
    }
}
