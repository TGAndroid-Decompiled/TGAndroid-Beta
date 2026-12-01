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
public final class lya extends FrameLayout {
    public final ne0 a;
    public final qya b;
    public final hn c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public lya(Context context) {
        super(context);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(13.0f));
        addView(ne0Var, uxe.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        qya qyaVar = new qya(context);
        this.b = qyaVar;
        qyaVar.e = gl.M(18.0f);
        qyaVar.a.setStrokeWidth(gl.M(3.0f));
        addView(qyaVar, uxe.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        hn hnVar = new hn(context, false, false, false);
        this.c = hnVar;
        hnVar.setTypeface(gl.o());
        hnVar.setGravity(17);
        hnVar.setTextSize(gl.M(12.0f));
        hnVar.setTextColor(-1);
        addView(hnVar, uxe.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        f4f.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        ne0 ne0Var = this.a;
        ne0Var.setScaleX(1.0f);
        ne0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            ne0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(gl.M(26.0f), gl.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(gl.M(26.0f));
            shapeDrawable.setIntrinsicHeight(gl.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(gl.M(13.0f), gl.M(13.0f), gl.M(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            ne0Var.setImageDrawable(shapeDrawable);
            return;
        }
        ne0Var.setAlpha(1.0f);
        ne0Var.setImageDrawable(ctb.K(gl.M(26.0f), ctb.p1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        ne0 ne0Var = this.a;
        if (stargiftattributepattern == null) {
            ne0Var.setAlpha(0.25f);
            ne0Var.setScaleX(0.75f);
            ne0Var.setScaleY(0.75f);
            ne0Var.setTranslationY(0.0f);
            ne0Var.setAnimatedEmojiDrawable(null);
            ne0Var.setImageResource(2131231979);
            return;
        }
        ne0Var.setAlpha(1.0f);
        ne0Var.setScaleX(0.95f);
        ne0Var.setScaleY(0.95f);
        ne0Var.setTranslationY(gl.M(2.0f));
        vl l = vl.l(bgc.t0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ne0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        qya qyaVar = this.b;
        qyaVar.d = f;
        if (!z) {
            qyaVar.b.e(true, f);
        }
        qyaVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
