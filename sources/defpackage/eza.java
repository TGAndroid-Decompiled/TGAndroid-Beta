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
public final class eza extends FrameLayout {
    public final af0 a;
    public final jza b;
    public final un c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public eza(Context context) {
        super(context);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(13.0f));
        addView(af0Var, sye.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        jza jzaVar = new jza(context);
        this.b = jzaVar;
        jzaVar.e = ol.M(18.0f);
        jzaVar.a.setStrokeWidth(ol.M(3.0f));
        addView(jzaVar, sye.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        un unVar = new un(context, false, false, false);
        this.c = unVar;
        unVar.setTypeface(ol.o());
        unVar.setGravity(17);
        unVar.setTextSize(ol.M(12.0f));
        unVar.setTextColor(-1);
        addView(unVar, sye.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        d5f.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        af0 af0Var = this.a;
        af0Var.setScaleX(1.0f);
        af0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            af0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(ol.M(26.0f), ol.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(ol.M(26.0f));
            shapeDrawable.setIntrinsicHeight(ol.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(ol.M(13.0f), ol.M(13.0f), ol.M(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            af0Var.setImageDrawable(shapeDrawable);
            return;
        }
        af0Var.setAlpha(1.0f);
        af0Var.setImageDrawable(wtb.K(ol.M(26.0f), wtb.p1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        af0 af0Var = this.a;
        if (stargiftattributepattern == null) {
            af0Var.setAlpha(0.25f);
            af0Var.setScaleX(0.75f);
            af0Var.setScaleY(0.75f);
            af0Var.setTranslationY(0.0f);
            af0Var.setAnimatedEmojiDrawable(null);
            af0Var.setImageResource(2131231979);
            return;
        }
        af0Var.setAlpha(1.0f);
        af0Var.setScaleX(0.95f);
        af0Var.setScaleY(0.95f);
        af0Var.setTranslationY(ol.M(2.0f));
        dm l = dm.l(xgc.t0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        af0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        jza jzaVar = this.b;
        jzaVar.d = f;
        if (!z) {
            jzaVar.b.e(true, f);
        }
        jzaVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
