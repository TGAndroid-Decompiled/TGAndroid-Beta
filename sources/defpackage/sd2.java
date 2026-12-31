package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class sd2 extends FrameLayout implements tue {
    public final wue a;
    public final ImageView b;
    public final kpa c;
    public final kpa d;
    public final kpa e;
    public final rd2 f;
    public boolean h;
    public boolean n;

    public sd2(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, g2i.e(52, 46, 51));
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        kpaVar.setTextSize(14);
        kpaVar.setTypeface(pm.o());
        addView(kpaVar, g2i.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        kpa kpaVar2 = new kpa(context);
        this.d = kpaVar2;
        kpaVar2.setTextSize(14);
        ws7.i(kpaVar2);
        addView(kpaVar2, g2i.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        kpa kpaVar3 = new kpa(context);
        this.e = kpaVar3;
        kpaVar3.setTextSize(14);
        kpaVar3.l(rf6.M0(2131743685, null), false);
        kpaVar3.setAlpha(0.0f);
        addView(kpaVar3, g2i.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        rd2 rd2Var = new rd2(this, context, new ssa());
        this.f = rd2Var;
        rd2Var.setRoundRadius(pm.M(6.0f));
        addView(rd2Var, g2i.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    private int getObjectTextColor() {
        float f;
        wue wueVar = this.a;
        if (ave.h1(wueVar) && (wueVar == null ? ave.I.o() : wueVar.a())) {
            int u0 = ave.u0(ave.A6, wueVar);
            int u02 = ave.u0(ave.Ge, wueVar);
            int p = en2.p(ave.u0(ave.De, wueVar), 255);
            double h = en2.h(p);
            double h2 = en2.h(u0);
            double h3 = en2.h(en2.l(u02, p));
            double d = h2 - h;
            if (d > 0.01d) {
                f = (float) Math.max(0.0d, Math.min(1.0d, (h3 - h) / d));
            } else {
                f = 0.4f;
            }
            return ave.q1(Math.min(1.0f, Math.max(f, 0.3f) * 1.4f), u0);
        }
        return ave.u0(ave.Gl, wueVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.ef));
        hashSet.add(Integer.valueOf(ave.gf));
        hashSet.add(Integer.valueOf(ave.Gl));
        hashSet.add(Integer.valueOf(ave.Rc));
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
        wue wueVar = this.a;
        boolean h1 = ave.h1(wueVar);
        kpa kpaVar = this.c;
        ImageView imageView = this.b;
        if (h1 && (wueVar == null ? ave.I.o() : wueVar.a())) {
            int u0 = ave.u0(ave.Je, wueVar) | (-16777216);
            imageView.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            kpaVar.setTextColor(en2.f(0.28f, u0, -1));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.ef, wueVar), PorterDuff.Mode.MULTIPLY));
            kpaVar.setTextColor(ave.u0(ave.gf, wueVar));
        }
        int objectTextColor = getObjectTextColor();
        kpa kpaVar2 = this.d;
        kpaVar2.setTextColor(objectTextColor);
        kpaVar2.setLinkTextColor(ave.u0(ave.Rc, wueVar));
        this.e.setTextColor(objectTextColor);
    }
}
