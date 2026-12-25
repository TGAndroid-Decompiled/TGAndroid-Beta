package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class rh2 extends FrameLayout implements w6c {
    public final z6c a;
    public final ImageView b;
    public final q4b c;
    public final q4b d;
    public final q4b e;
    public final qh2 f;
    public boolean h;
    public boolean n;

    public rh2(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, eff.e(52, 46, 51));
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        q4bVar.setTextSize(14);
        q4bVar.setTypeface(cn.o());
        addView(q4bVar, eff.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        q4b q4bVar2 = new q4b(context);
        this.d = q4bVar2;
        q4bVar2.setTextSize(14);
        v28.i(q4bVar2);
        addView(q4bVar2, eff.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        q4b q4bVar3 = new q4b(context);
        this.e = q4bVar3;
        q4bVar3.setTextSize(14);
        q4bVar3.l(uo6.M0(2131743721, null), false);
        q4bVar3.setAlpha(0.0f);
        addView(q4bVar3, eff.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        qh2 qh2Var = new qh2(this, context, new z7b());
        this.f = qh2Var;
        qh2Var.setRoundRadius(cn.M(6.0f));
        addView(qh2Var, eff.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    private int getObjectTextColor() {
        float f;
        z6c z6cVar = this.a;
        if (d7c.h1(z6cVar) && (z6cVar == null ? d7c.I.o() : z6cVar.a())) {
            int u0 = d7c.u0(d7c.A6, z6cVar);
            int u02 = d7c.u0(d7c.Ge, z6cVar);
            int p = mr2.p(d7c.u0(d7c.De, z6cVar), 255);
            double h = mr2.h(p);
            double h2 = mr2.h(u0);
            double h3 = mr2.h(mr2.l(u02, p));
            double d = h2 - h;
            if (d > 0.01d) {
                f = (float) Math.max(0.0d, Math.min(1.0d, (h3 - h) / d));
            } else {
                f = 0.4f;
            }
            return d7c.q1(Math.min(1.0f, Math.max(f, 0.3f) * 1.4f), u0);
        }
        return d7c.u0(d7c.Gl, z6cVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.ef));
        hashSet.add(Integer.valueOf(d7c.gf));
        hashSet.add(Integer.valueOf(d7c.Gl));
        hashSet.add(Integer.valueOf(d7c.Rc));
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
        z6c z6cVar = this.a;
        boolean h1 = d7c.h1(z6cVar);
        q4b q4bVar = this.c;
        ImageView imageView = this.b;
        if (h1 && (z6cVar == null ? d7c.I.o() : z6cVar.a())) {
            int u0 = d7c.u0(d7c.Je, z6cVar) | (-16777216);
            imageView.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            q4bVar.setTextColor(mr2.f(0.28f, u0, -1));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.ef, z6cVar), PorterDuff.Mode.MULTIPLY));
            q4bVar.setTextColor(d7c.u0(d7c.gf, z6cVar));
        }
        int objectTextColor = getObjectTextColor();
        q4b q4bVar2 = this.d;
        q4bVar2.setTextColor(objectTextColor);
        q4bVar2.setLinkTextColor(d7c.u0(d7c.Rc, z6cVar));
        this.e.setTextColor(objectTextColor);
    }
}
