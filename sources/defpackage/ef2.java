package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class ef2 extends FrameLayout implements bwb {
    public final ewb a;
    public final ImageView b;
    public final kua c;
    public final kua d;
    public final kua e;
    public final df2 f;
    public boolean h;
    public boolean n;

    public ef2(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, b1f.e(52, 46, 51));
        kua kuaVar = new kua(context);
        this.c = kuaVar;
        kuaVar.setTextSize(14);
        kuaVar.setTypeface(am.o());
        addView(kuaVar, b1f.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        kua kuaVar2 = new kua(context);
        this.d = kuaVar2;
        kuaVar2.setTextSize(14);
        ru7.i(kuaVar2);
        addView(kuaVar2, b1f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        kua kuaVar3 = new kua(context);
        this.e = kuaVar3;
        kuaVar3.setTextSize(14);
        kuaVar3.l(jh6.M0(2131743844, null), false);
        kuaVar3.setAlpha(0.0f);
        addView(kuaVar3, b1f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        df2 df2Var = new df2(this, context, new qxa());
        this.f = df2Var;
        df2Var.setRoundRadius(am.M(6.0f));
        addView(df2Var, b1f.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.lf));
        hashSet.add(Integer.valueOf(jwb.nf));
        hashSet.add(Integer.valueOf(jwb.Ml));
        hashSet.add(Integer.valueOf(jwb.Xc));
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.n) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        int i = jwb.lf;
        ewb ewbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(jwb.w0(i, ewbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(jwb.w0(jwb.nf, ewbVar));
        int i2 = jwb.Ml;
        int w0 = jwb.w0(i2, ewbVar);
        kua kuaVar = this.d;
        kuaVar.setTextColor(w0);
        kuaVar.setLinkTextColor(jwb.w0(jwb.Xc, ewbVar));
        this.e.setTextColor(jwb.w0(i2, ewbVar));
    }
}
