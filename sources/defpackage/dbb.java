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
public final class dbb extends FrameLayout {
    public final xf0 a;
    public final jbb b;
    public final ko c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public dbb(Context context) {
        super(context);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(13.0f));
        addView(xf0Var, zdf.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        jbb jbbVar = new jbb(context);
        this.b = jbbVar;
        jbbVar.e = cm.M(18.0f);
        jbbVar.a.setStrokeWidth(cm.M(3.0f));
        addView(jbbVar, zdf.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        ko koVar = new ko(context, false, false, false);
        this.c = koVar;
        koVar.setTypeface(cm.o());
        koVar.setGravity(17);
        koVar.setTextSize(cm.M(12.0f));
        koVar.setTextColor(-1);
        addView(koVar, zdf.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        nkf.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        xf0 xf0Var = this.a;
        xf0Var.setScaleX(1.0f);
        xf0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            xf0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(cm.M(26.0f), cm.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(cm.M(26.0f));
            shapeDrawable.setIntrinsicHeight(cm.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(cm.M(13.0f), cm.M(13.0f), cm.M(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            xf0Var.setImageDrawable(shapeDrawable);
            return;
        }
        xf0Var.setAlpha(1.0f);
        xf0Var.setImageDrawable(j6c.H(cm.M(26.0f), j6c.p1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        xf0 xf0Var = this.a;
        if (stargiftattributepattern == null) {
            xf0Var.setAlpha(0.25f);
            xf0Var.setScaleX(0.75f);
            xf0Var.setScaleY(0.75f);
            xf0Var.setTranslationY(0.0f);
            xf0Var.setAnimatedEmojiDrawable(null);
            xf0Var.setImageResource(2131231985);
            return;
        }
        xf0Var.setAlpha(1.0f);
        xf0Var.setScaleX(0.95f);
        xf0Var.setScaleY(0.95f);
        xf0Var.setTranslationY(cm.M(2.0f));
        rm l = rm.l(ztc.w0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        xf0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        jbb jbbVar = this.b;
        jbbVar.d = f;
        if (!z) {
            jbbVar.b.e(true, f);
        }
        jbbVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
