package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class kh2 extends FrameLayout implements hrd {
    public final krd a;
    public final ImageView b;
    public final i5b c;
    public final i5b d;
    public final i5b e;
    public final jh2 f;
    public boolean h;
    public boolean n;

    public kh2(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tzg.e(52, 46, 51));
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        i5bVar.setTextSize(14);
        i5bVar.setTypeface(an.o());
        addView(i5bVar, tzg.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        i5b i5bVar2 = new i5b(context);
        this.d = i5bVar2;
        i5bVar2.setTextSize(14);
        e38.i(i5bVar2);
        addView(i5bVar2, tzg.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        i5b i5bVar3 = new i5b(context);
        this.e = i5bVar3;
        i5bVar3.setTextSize(14);
        i5bVar3.l(qo6.M0(2131743721, null), false);
        i5bVar3.setAlpha(0.0f);
        addView(i5bVar3, tzg.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        jh2 jh2Var = new jh2(this, context, new r8b());
        this.f = jh2Var;
        jh2Var.setRoundRadius(an.M(6.0f));
        addView(jh2Var, tzg.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    private int getObjectTextColor() {
        float f;
        krd krdVar = this.a;
        if (ord.h1(krdVar) && (krdVar == null ? ord.I.o() : krdVar.a())) {
            int u0 = ord.u0(ord.A6, krdVar);
            int u02 = ord.u0(ord.Ge, krdVar);
            int p = gr2.p(ord.u0(ord.De, krdVar), 255);
            double h = gr2.h(p);
            double h2 = gr2.h(u0);
            double h3 = gr2.h(gr2.l(u02, p));
            double d = h2 - h;
            if (d > 0.01d) {
                f = (float) Math.max(0.0d, Math.min(1.0d, (h3 - h) / d));
            } else {
                f = 0.4f;
            }
            return ord.q1(Math.min(1.0f, Math.max(f, 0.3f) * 1.4f), u0);
        }
        return ord.u0(ord.Gl, krdVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.ef));
        hashSet.add(Integer.valueOf(ord.gf));
        hashSet.add(Integer.valueOf(ord.Gl));
        hashSet.add(Integer.valueOf(ord.Rc));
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
        krd krdVar = this.a;
        boolean h1 = ord.h1(krdVar);
        i5b i5bVar = this.c;
        ImageView imageView = this.b;
        if (h1 && (krdVar == null ? ord.I.o() : krdVar.a())) {
            int u0 = ord.u0(ord.Je, krdVar) | (-16777216);
            imageView.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            i5bVar.setTextColor(gr2.f(0.28f, u0, -1));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.ef, krdVar), PorterDuff.Mode.MULTIPLY));
            i5bVar.setTextColor(ord.u0(ord.gf, krdVar));
        }
        int objectTextColor = getObjectTextColor();
        i5b i5bVar2 = this.d;
        i5bVar2.setTextColor(objectTextColor);
        i5bVar2.setLinkTextColor(ord.u0(ord.Rc, krdVar));
        this.e.setTextColor(objectTextColor);
    }
}
