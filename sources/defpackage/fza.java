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
public final class fza extends FrameLayout {
    public final bf0 a;
    public final kza b;
    public final vn c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public fza(Context context) {
        super(context);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        bf0Var.setRoundRadius(pl.M(13.0f));
        addView(bf0Var, sye.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        kza kzaVar = new kza(context);
        this.b = kzaVar;
        kzaVar.e = pl.M(18.0f);
        kzaVar.a.setStrokeWidth(pl.M(3.0f));
        addView(kzaVar, sye.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        vn vnVar = new vn(context, false, false, false);
        this.c = vnVar;
        vnVar.setTypeface(pl.o());
        vnVar.setGravity(17);
        vnVar.setTextSize(pl.M(12.0f));
        vnVar.setTextColor(-1);
        addView(vnVar, sye.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        d5f.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        bf0 bf0Var = this.a;
        bf0Var.setScaleX(1.0f);
        bf0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            bf0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(pl.M(26.0f), pl.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(pl.M(26.0f));
            shapeDrawable.setIntrinsicHeight(pl.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(pl.M(13.0f), pl.M(13.0f), pl.M(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            bf0Var.setImageDrawable(shapeDrawable);
            return;
        }
        bf0Var.setAlpha(1.0f);
        bf0Var.setImageDrawable(wtb.K(pl.M(26.0f), wtb.p1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        bf0 bf0Var = this.a;
        if (stargiftattributepattern == null) {
            bf0Var.setAlpha(0.25f);
            bf0Var.setScaleX(0.75f);
            bf0Var.setScaleY(0.75f);
            bf0Var.setTranslationY(0.0f);
            bf0Var.setAnimatedEmojiDrawable(null);
            bf0Var.setImageResource(2131231979);
            return;
        }
        bf0Var.setAlpha(1.0f);
        bf0Var.setScaleX(0.95f);
        bf0Var.setScaleY(0.95f);
        bf0Var.setTranslationY(pl.M(2.0f));
        em l = em.l(ygc.t0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        bf0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        kza kzaVar = this.b;
        kzaVar.d = f;
        if (!z) {
            kzaVar.b.e(true, f);
        }
        kzaVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
