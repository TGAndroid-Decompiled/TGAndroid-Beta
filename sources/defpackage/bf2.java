package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class bf2 extends FrameLayout implements tie {
    public final wie a;
    public final ImageView b;
    public final hua c;
    public final hua d;
    public final hua e;
    public final af2 f;
    public boolean h;
    public boolean n;

    public bf2(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, nqh.e(52, 46, 51));
        hua huaVar = new hua(context);
        this.c = huaVar;
        huaVar.setTextSize(14);
        huaVar.setTypeface(nm.o());
        addView(huaVar, nqh.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        hua huaVar2 = new hua(context);
        this.d = huaVar2;
        huaVar2.setTextSize(14);
        yv7.i(huaVar2);
        addView(huaVar2, nqh.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        hua huaVar3 = new hua(context);
        this.e = huaVar3;
        huaVar3.setTextSize(14);
        huaVar3.l(ki6.M0(2131743721, null), false);
        huaVar3.setAlpha(0.0f);
        addView(huaVar3, nqh.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        af2 af2Var = new af2(this, context, new pxa());
        this.f = af2Var;
        af2Var.setRoundRadius(nm.M(6.0f));
        addView(af2Var, nqh.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    private int getObjectTextColor() {
        float f;
        wie wieVar = this.a;
        if (aje.h1(wieVar) && (wieVar == null ? aje.I.o() : wieVar.a())) {
            int u0 = aje.u0(aje.A6, wieVar);
            int u02 = aje.u0(aje.Ge, wieVar);
            int p = ro2.p(aje.u0(aje.De, wieVar), 255);
            double h = ro2.h(p);
            double h2 = ro2.h(u0);
            double h3 = ro2.h(ro2.l(u02, p));
            double d = h2 - h;
            if (d > 0.01d) {
                f = (float) Math.max(0.0d, Math.min(1.0d, (h3 - h) / d));
            } else {
                f = 0.4f;
            }
            return aje.q1(Math.min(1.0f, Math.max(f, 0.3f) * 1.4f), u0);
        }
        return aje.u0(aje.Gl, wieVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.ef));
        hashSet.add(Integer.valueOf(aje.gf));
        hashSet.add(Integer.valueOf(aje.Gl));
        hashSet.add(Integer.valueOf(aje.Rc));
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
        wie wieVar = this.a;
        boolean h1 = aje.h1(wieVar);
        hua huaVar = this.c;
        ImageView imageView = this.b;
        if (h1 && (wieVar == null ? aje.I.o() : wieVar.a())) {
            int u0 = aje.u0(aje.Je, wieVar) | (-16777216);
            imageView.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            huaVar.setTextColor(ro2.f(0.28f, u0, -1));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.ef, wieVar), PorterDuff.Mode.MULTIPLY));
            huaVar.setTextColor(aje.u0(aje.gf, wieVar));
        }
        int objectTextColor = getObjectTextColor();
        hua huaVar2 = this.d;
        huaVar2.setTextColor(objectTextColor);
        huaVar2.setLinkTextColor(aje.u0(aje.Rc, wieVar));
        this.e.setTextColor(objectTextColor);
    }
}
