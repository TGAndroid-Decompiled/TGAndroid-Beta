package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.widget.FrameLayout;
public final class r1b extends FrameLayout {
    public final cg0 a;
    public final w1b b;
    public final vo c;
    public rpc d;
    public xpc e;
    public float f;

    public r1b(Context context) {
        super(context);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(13.0f));
        addView(cg0Var, nqh.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        w1b w1bVar = new w1b(context);
        this.b = w1bVar;
        w1bVar.e = nm.M(18.0f);
        w1bVar.a.setStrokeWidth(nm.M(3.0f));
        addView(w1bVar, nqh.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        vo voVar = new vo(context, false, false, false);
        this.c = voVar;
        voVar.setTypeface(nm.o());
        voVar.setGravity(17);
        voVar.setTextSize(nm.M(12.0f));
        voVar.setTextColor(-1);
        addView(voVar, nqh.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        cxh.a(this);
    }

    public final void a(rpc rpcVar) {
        this.d = rpcVar;
        this.e = null;
        cg0 cg0Var = this.a;
        cg0Var.setScaleX(1.0f);
        cg0Var.setScaleY(1.0f);
        if (rpcVar != null) {
            cg0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(nm.M(26.0f), nm.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(nm.M(26.0f));
            shapeDrawable.setIntrinsicHeight(nm.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(nm.M(13.0f), nm.M(13.0f), nm.M(13.0f), new int[]{rpcVar.center_color | (-16777216), rpcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            cg0Var.setImageDrawable(shapeDrawable);
            return;
        }
        cg0Var.setAlpha(1.0f);
        cg0Var.setImageDrawable(aje.I(nm.M(26.0f), aje.q1(0.25f, -1)));
    }

    public final void b(xpc xpcVar) {
        this.d = null;
        this.e = xpcVar;
        cg0 cg0Var = this.a;
        if (xpcVar == null) {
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
        cn l = cn.l(b6f.w0, 9, xpcVar.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        cg0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        w1b w1bVar = this.b;
        w1bVar.d = f;
        if (!z) {
            w1bVar.b.f(true, f);
        }
        w1bVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
