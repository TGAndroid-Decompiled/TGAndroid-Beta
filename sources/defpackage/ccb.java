package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stars;
public final class ccb extends FrameLayout {
    public final yg0 a;
    public final hcb b;
    public final kp c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public ccb(Context context) {
        super(context);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(13.0f));
        addView(yg0Var, eff.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        hcb hcbVar = new hcb(context);
        this.b = hcbVar;
        hcbVar.e = cn.M(18.0f);
        hcbVar.a.setStrokeWidth(cn.M(3.0f));
        addView(hcbVar, eff.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        kp kpVar = new kp(context, false, false, false);
        this.c = kpVar;
        kpVar.setTypeface(cn.o());
        kpVar.setGravity(17);
        kpVar.setTextSize(cn.M(12.0f));
        kpVar.setTextColor(-1);
        addView(kpVar, eff.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        slf.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        yg0 yg0Var = this.a;
        yg0Var.setScaleX(1.0f);
        yg0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            yg0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(cn.M(26.0f), cn.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(cn.M(26.0f));
            shapeDrawable.setIntrinsicHeight(cn.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(cn.M(13.0f), cn.M(13.0f), cn.M(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            yg0Var.setImageDrawable(shapeDrawable);
            return;
        }
        yg0Var.setAlpha(1.0f);
        yg0Var.setImageDrawable(d7c.I(cn.M(26.0f), d7c.q1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        yg0 yg0Var = this.a;
        if (stargiftattributepattern == null) {
            yg0Var.setAlpha(0.25f);
            yg0Var.setScaleX(0.75f);
            yg0Var.setScaleY(0.75f);
            yg0Var.setTranslationY(0.0f);
            yg0Var.setAnimatedEmojiDrawable(null);
            yg0Var.setImageResource(2131231986);
            return;
        }
        yg0Var.setAlpha(1.0f);
        yg0Var.setScaleX(0.95f);
        yg0Var.setScaleY(0.95f);
        yg0Var.setTranslationY(cn.M(2.0f));
        rn l = rn.l(yuc.w0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        yg0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        hcb hcbVar = this.b;
        hcbVar.d = f;
        if (!z) {
            hcbVar.b.f(true, f);
        }
        hcbVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
