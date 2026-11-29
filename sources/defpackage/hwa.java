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
public final class hwa extends FrameLayout {
    public final df0 a;
    public final mwa b;
    public final jo c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public hwa(Context context) {
        super(context);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(13.0f));
        addView(df0Var, dve.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        mwa mwaVar = new mwa(context);
        this.b = mwaVar;
        mwaVar.e = hm.L(18.0f);
        mwaVar.a.setStrokeWidth(hm.L(3.0f));
        addView(mwaVar, dve.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.c = joVar;
        joVar.setTypeface(hm.o());
        joVar.setGravity(17);
        joVar.setTextSize(hm.L(12.0f));
        joVar.setTextColor(-1);
        addView(joVar, dve.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        s1f.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        df0 df0Var = this.a;
        df0Var.setScaleX(1.0f);
        df0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            df0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(hm.L(26.0f), hm.L(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(hm.L(26.0f));
            shapeDrawable.setIntrinsicHeight(hm.L(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(hm.L(13.0f), hm.L(13.0f), hm.L(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            df0Var.setImageDrawable(shapeDrawable);
            return;
        }
        df0Var.setAlpha(1.0f);
        df0Var.setImageDrawable(brb.K(hm.L(26.0f), brb.p1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        df0 df0Var = this.a;
        if (stargiftattributepattern == null) {
            df0Var.setAlpha(0.25f);
            df0Var.setScaleX(0.75f);
            df0Var.setScaleY(0.75f);
            df0Var.setTranslationY(0.0f);
            df0Var.setAnimatedEmojiDrawable(null);
            df0Var.setImageResource(2131231977);
            return;
        }
        df0Var.setAlpha(1.0f);
        df0Var.setScaleX(0.95f);
        df0Var.setScaleY(0.95f);
        df0Var.setTranslationY(hm.L(2.0f));
        wm l = wm.l(aec.t0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        df0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        mwa mwaVar = this.b;
        mwaVar.d = f;
        if (!z) {
            mwaVar.b.e(true, f);
        }
        mwaVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
