package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class th2 extends FrameLayout implements e8c {
    public final h8c a;
    public final ImageView b;
    public final p5b c;
    public final p5b d;
    public final p5b e;
    public final sh2 f;
    public boolean h;
    public boolean n;

    public th2(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, mgf.e(52, 46, 51));
        p5b p5bVar = new p5b(context);
        this.c = p5bVar;
        p5bVar.setTextSize(14);
        p5bVar.setTypeface(cn.o());
        addView(p5bVar, mgf.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        p5b p5bVar2 = new p5b(context);
        this.d = p5bVar2;
        p5bVar2.setTextSize(14);
        j38.i(p5bVar2);
        addView(p5bVar2, mgf.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        p5b p5bVar3 = new p5b(context);
        this.e = p5bVar3;
        p5bVar3.setTextSize(14);
        p5bVar3.l(xo6.M0(2131743718, null), false);
        p5bVar3.setAlpha(0.0f);
        addView(p5bVar3, mgf.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        sh2 sh2Var = new sh2(this, context, new y8b());
        this.f = sh2Var;
        sh2Var.setRoundRadius(cn.M(6.0f));
        addView(sh2Var, mgf.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    private int getObjectTextColor() {
        float f;
        h8c h8cVar = this.a;
        if (l8c.h1(h8cVar) && (h8cVar == null ? l8c.I.o() : h8cVar.a())) {
            int u0 = l8c.u0(l8c.A6, h8cVar);
            int u02 = l8c.u0(l8c.Ge, h8cVar);
            int p = or2.p(l8c.u0(l8c.De, h8cVar), 255);
            double h = or2.h(p);
            double h2 = or2.h(u0);
            double h3 = or2.h(or2.l(u02, p));
            double d = h2 - h;
            if (d > 0.01d) {
                f = (float) Math.max(0.0d, Math.min(1.0d, (h3 - h) / d));
            } else {
                f = 0.4f;
            }
            return l8c.q1(Math.min(1.0f, Math.max(f, 0.3f) * 1.4f), u0);
        }
        return l8c.u0(l8c.Gl, h8cVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.ef));
        hashSet.add(Integer.valueOf(l8c.gf));
        hashSet.add(Integer.valueOf(l8c.Gl));
        hashSet.add(Integer.valueOf(l8c.Rc));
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
        h8c h8cVar = this.a;
        boolean h1 = l8c.h1(h8cVar);
        p5b p5bVar = this.c;
        ImageView imageView = this.b;
        if (h1 && (h8cVar == null ? l8c.I.o() : h8cVar.a())) {
            int u0 = l8c.u0(l8c.Je, h8cVar) | (-16777216);
            imageView.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            p5bVar.setTextColor(or2.f(0.28f, u0, -1));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.ef, h8cVar), PorterDuff.Mode.MULTIPLY));
            p5bVar.setTextColor(l8c.u0(l8c.gf, h8cVar));
        }
        int objectTextColor = getObjectTextColor();
        p5b p5bVar2 = this.d;
        p5bVar2.setTextColor(objectTextColor);
        p5bVar2.setLinkTextColor(l8c.u0(l8c.Rc, h8cVar));
        this.e.setTextColor(objectTextColor);
    }
}
