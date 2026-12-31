package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.widget.FrameLayout;
public final class qwa extends FrameLayout {
    public final wf0 a;
    public final vwa b;
    public final xo c;
    public twc d;
    public zwc e;
    public float f;

    public qwa(Context context) {
        super(context);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(13.0f));
        addView(wf0Var, g2i.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        vwa vwaVar = new vwa(context);
        this.b = vwaVar;
        vwaVar.e = pm.M(18.0f);
        vwaVar.a.setStrokeWidth(pm.M(3.0f));
        addView(vwaVar, g2i.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        xo xoVar = new xo(context, false, false, false);
        this.c = xoVar;
        xoVar.setTypeface(pm.o());
        xoVar.setGravity(17);
        xoVar.setTextSize(pm.M(12.0f));
        xoVar.setTextColor(-1);
        addView(xoVar, g2i.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        u8i.a(this);
    }

    public final void a(twc twcVar) {
        this.d = twcVar;
        this.e = null;
        wf0 wf0Var = this.a;
        wf0Var.setScaleX(1.0f);
        wf0Var.setScaleY(1.0f);
        if (twcVar != null) {
            wf0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(pm.M(26.0f), pm.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(pm.M(26.0f));
            shapeDrawable.setIntrinsicHeight(pm.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(pm.M(13.0f), pm.M(13.0f), pm.M(13.0f), new int[]{twcVar.center_color | (-16777216), twcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            wf0Var.setImageDrawable(shapeDrawable);
            return;
        }
        wf0Var.setAlpha(1.0f);
        wf0Var.setImageDrawable(ave.I(pm.M(26.0f), ave.q1(0.25f, -1)));
    }

    public final void b(zwc zwcVar) {
        this.d = null;
        this.e = zwcVar;
        wf0 wf0Var = this.a;
        if (zwcVar == null) {
            wf0Var.setAlpha(0.25f);
            wf0Var.setScaleX(0.75f);
            wf0Var.setScaleY(0.75f);
            wf0Var.setTranslationY(0.0f);
            wf0Var.setAnimatedEmojiDrawable(null);
            wf0Var.setImageResource(2131231986);
            return;
        }
        wf0Var.setAlpha(1.0f);
        wf0Var.setScaleX(0.95f);
        wf0Var.setScaleY(0.95f);
        wf0Var.setTranslationY(pm.M(2.0f));
        en l = en.l(zhf.w0, 9, zwcVar.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        wf0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        vwa vwaVar = this.b;
        vwaVar.d = f;
        if (!z) {
            vwaVar.b.f(true, f);
        }
        vwaVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
