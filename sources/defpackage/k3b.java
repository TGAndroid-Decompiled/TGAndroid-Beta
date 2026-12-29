package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.widget.FrameLayout;
public final class k3b extends FrameLayout {
    public final cg0 a;
    public final p3b b;
    public final vo c;
    public jsc d;
    public psc e;
    public float f;

    public k3b(Context context) {
        super(context);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(13.0f));
        addView(cg0Var, euh.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        p3b p3bVar = new p3b(context);
        this.b = p3bVar;
        p3bVar.e = nm.M(18.0f);
        p3bVar.a.setStrokeWidth(nm.M(3.0f));
        addView(p3bVar, euh.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        vo voVar = new vo(context, false, false, false);
        this.c = voVar;
        voVar.setTypeface(nm.o());
        voVar.setGravity(17);
        voVar.setTextSize(nm.M(12.0f));
        voVar.setTextColor(-1);
        addView(voVar, euh.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        u0i.a(this);
    }

    public final void a(jsc jscVar) {
        this.d = jscVar;
        this.e = null;
        cg0 cg0Var = this.a;
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
        if (jscVar != null) {
            cg0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(nm.M(26.0f), nm.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(nm.M(26.0f));
            shapeDrawable.setIntrinsicHeight(nm.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), new int[]{jscVar.center_color | (-16777216), jscVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            cg0Var.setImageDrawable(shapeDrawable);
            return;
        }
        cg0Var.setAlpha(1.0f);
        cg0Var.setImageDrawable(yle.I(nm.M(26.0f), yle.q1(0.25f, -1)));
    }

    public final void b(psc pscVar) {
        this.d = null;
        this.e = pscVar;
        cg0 cg0Var = this.a;
        if (pscVar == null) {
            cg0Var.setAlpha(0.25f);
            cg0Var.setScaleX(0.75f);
            cg0Var.setScaleY(0.75f);
            cg0Var.setTranslationY(0.0f);
            cg0Var.setAnimatedEmojiDrawable(null);
            cg0Var.setImageResource(2131231986);
            return;
        }
        cg0Var.setAlpha(1.0f);
        cg0Var.setScaleX(0.95f);
        cg0Var.setScaleY(0.95f);
        cg0Var.setTranslationY(nm.M(2.0f));
        cn l = cn.l(t9f.w0, 9, pscVar.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        cg0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        p3b p3bVar = this.b;
        p3bVar.d = f;
        if (!z) {
            p3bVar.b.f(true, f);
        }
        p3bVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
