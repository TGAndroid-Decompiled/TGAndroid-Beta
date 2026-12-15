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
public final class h3b extends FrameLayout {
    public final mf0 a;
    public final m3b b;
    public final jo c;
    public TL_stars.starGiftAttributeBackdrop d;
    public TL_stars.starGiftAttributePattern e;
    public float f;

    public h3b(Context context) {
        super(context);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(13.0f));
        addView(mf0Var, j3f.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        m3b m3bVar = new m3b(context);
        this.b = m3bVar;
        m3bVar.e = bm.M(18.0f);
        m3bVar.a.setStrokeWidth(bm.M(3.0f));
        addView(m3bVar, j3f.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.c = joVar;
        joVar.setTypeface(bm.o());
        joVar.setGravity(17);
        joVar.setTextSize(bm.M(12.0f));
        joVar.setTextColor(-1);
        addView(joVar, j3f.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        t9f.a(this);
    }

    public final void a(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        this.d = stargiftattributebackdrop;
        this.e = null;
        mf0 mf0Var = this.a;
        mf0Var.setScaleX(1.0f);
        mf0Var.setScaleY(1.0f);
        if (stargiftattributebackdrop != null) {
            mf0Var.setAlpha(1.0f);
            OvalShape ovalShape = new OvalShape();
            ovalShape.resize(bm.M(26.0f), bm.M(26.0f));
            ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
            shapeDrawable.setIntrinsicWidth(bm.M(26.0f));
            shapeDrawable.setIntrinsicHeight(bm.M(26.0f));
            shapeDrawable.getPaint().setShader(new RadialGradient(bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            mf0Var.setImageDrawable(shapeDrawable);
            return;
        }
        mf0Var.setAlpha(1.0f);
        mf0Var.setImageDrawable(eyb.H(bm.M(26.0f), eyb.p1(0.25f, -1)));
    }

    public final void b(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.d = null;
        this.e = stargiftattributepattern;
        mf0 mf0Var = this.a;
        if (stargiftattributepattern == null) {
            mf0Var.setAlpha(0.25f);
            mf0Var.setScaleX(0.75f);
            mf0Var.setScaleY(0.75f);
            mf0Var.setTranslationY(0.0f);
            mf0Var.setAnimatedEmojiDrawable(null);
            mf0Var.setImageResource(2131231981);
            return;
        }
        mf0Var.setAlpha(1.0f);
        mf0Var.setScaleX(0.95f);
        mf0Var.setScaleY(0.95f);
        mf0Var.setTranslationY(bm.M(2.0f));
        qm l = qm.l(glc.t0, 9, stargiftattributepattern.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        mf0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        m3b m3bVar = this.b;
        m3bVar.d = f;
        if (!z) {
            m3bVar.b.e(true, f);
        }
        m3bVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
