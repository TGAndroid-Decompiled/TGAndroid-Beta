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
public final class ucb extends FrameLayout {
    public final vg0 a;
    public final adb b;
    public final ip c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public ucb(Context context) {
        super(context);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(13.0f));
        addView(vg0Var, tzg.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        adb adbVar = new adb(context);
        this.b = adbVar;
        adbVar.e = an.M(18.0f);
        adbVar.a.setStrokeWidth(an.M(3.0f));
        addView(adbVar, tzg.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        ip ipVar = new ip(context, false, false, false);
        this.c = ipVar;
        ipVar.setTypeface(an.o());
        ipVar.setGravity(17);
        ipVar.setTextSize(an.M(12.0f));
        ipVar.setTextColor(-1);
        addView(ipVar, tzg.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        m6h.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        vg0 vg0Var = this.a;
        vg0Var.setScaleX(1.0f);
        vg0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            vg0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(an.M(26.0f), an.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(an.M(26.0f));
            shapeDrawable.setIntrinsicHeight(an.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(an.M(13.0f), an.M(13.0f), an.M(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            vg0Var.setImageDrawable(shapeDrawable);
            return;
        }
        vg0Var.setAlpha(1.0f);
        vg0Var.setImageDrawable(ord.I(an.M(26.0f), ord.q1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        vg0 vg0Var = this.a;
        if (stargiftattributepattern == null) {
            vg0Var.setAlpha(0.25f);
            vg0Var.setScaleX(0.75f);
            vg0Var.setScaleY(0.75f);
            vg0Var.setTranslationY(0.0f);
            vg0Var.setAnimatedEmojiDrawable(null);
            vg0Var.setImageResource(2131231986);
            return;
        }
        vg0Var.setAlpha(1.0f);
        vg0Var.setScaleX(0.95f);
        vg0Var.setScaleY(0.95f);
        vg0Var.setTranslationY(an.M(2.0f));
        pn l = pn.l(mfe.w0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        vg0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        adb adbVar = this.b;
        adbVar.d = f;
        if (!z) {
            adbVar.b.f(true, f);
        }
        adbVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
