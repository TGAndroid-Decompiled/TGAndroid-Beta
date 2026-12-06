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
public final class b1b extends FrameLayout {
    public final gf0 a;
    public final g1b b;
    public final ao c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public b1b(Context context) {
        super(context);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(13.0f));
        addView(gf0Var, n0f.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        g1b g1bVar = new g1b(context);
        this.b = g1bVar;
        g1bVar.e = ul.M(18.0f);
        g1bVar.a.setStrokeWidth(ul.M(3.0f));
        addView(g1bVar, n0f.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        ao aoVar = new ao(context, false, false, false);
        this.c = aoVar;
        aoVar.setTypeface(ul.o());
        aoVar.setGravity(17);
        aoVar.setTextSize(ul.M(12.0f));
        aoVar.setTextColor(-1);
        addView(aoVar, n0f.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        b7f.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        gf0 gf0Var = this.a;
        gf0Var.setScaleX(1.0f);
        gf0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            gf0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(ul.M(26.0f), ul.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(ul.M(26.0f));
            shapeDrawable.setIntrinsicHeight(ul.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(ul.M(13.0f), ul.M(13.0f), ul.M(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            gf0Var.setImageDrawable(shapeDrawable);
            return;
        }
        gf0Var.setAlpha(1.0f);
        gf0Var.setImageDrawable(svb.K(ul.M(26.0f), svb.r1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        gf0 gf0Var = this.a;
        if (stargiftattributepattern == null) {
            gf0Var.setAlpha(0.25f);
            gf0Var.setScaleX(0.75f);
            gf0Var.setScaleY(0.75f);
            gf0Var.setTranslationY(0.0f);
            gf0Var.setAnimatedEmojiDrawable(null);
            gf0Var.setImageResource(2131231979);
            return;
        }
        gf0Var.setAlpha(1.0f);
        gf0Var.setScaleX(0.95f);
        gf0Var.setScaleY(0.95f);
        gf0Var.setTranslationY(ul.M(2.0f));
        jm l = jm.l(uic.t0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        gf0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        g1b g1bVar = this.b;
        g1bVar.d = f;
        if (!z) {
            g1bVar.b.e(true, f);
        }
        g1bVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
