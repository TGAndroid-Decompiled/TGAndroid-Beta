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
public final class hxa extends FrameLayout {
    public final de0 a;
    public final mxa b;
    public final in c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public hxa(Context context) {
        super(context);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.setRoundRadius(hl.M(13.0f));
        addView(de0Var, rwe.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        mxa mxaVar = new mxa(context);
        this.b = mxaVar;
        mxaVar.e = hl.M(18.0f);
        mxaVar.a.setStrokeWidth(hl.M(3.0f));
        addView(mxaVar, rwe.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        in inVar = new in(context, false, false, false);
        this.c = inVar;
        inVar.setTypeface(hl.o());
        inVar.setGravity(17);
        inVar.setTextSize(hl.M(12.0f));
        inVar.setTextColor(-1);
        addView(inVar, rwe.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        c3f.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        de0 de0Var = this.a;
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            de0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(hl.M(26.0f), hl.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(hl.M(26.0f));
            shapeDrawable.setIntrinsicHeight(hl.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(hl.M(13.0f), hl.M(13.0f), hl.M(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            de0Var.setImageDrawable(shapeDrawable);
            return;
        }
        de0Var.setAlpha(1.0f);
        de0Var.setImageDrawable(xrb.K(hl.M(26.0f), xrb.p1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        de0 de0Var = this.a;
        if (stargiftattributepattern == null) {
            de0Var.setAlpha(0.25f);
            de0Var.setScaleX(0.75f);
            de0Var.setScaleY(0.75f);
            de0Var.setTranslationY(0.0f);
            de0Var.setAnimatedEmojiDrawable(null);
            de0Var.setImageResource(2131231979);
            return;
        }
        de0Var.setAlpha(1.0f);
        de0Var.setScaleX(0.95f);
        de0Var.setScaleY(0.95f);
        de0Var.setTranslationY(hl.M(2.0f));
        wl l = wl.l(wec.t0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        de0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        mxa mxaVar = this.b;
        mxaVar.d = f;
        if (!z) {
            mxaVar.b.e(true, f);
        }
        mxaVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
