package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class cf2 extends FrameLayout implements rle {
    public final ule a;
    public final ImageView b;
    public final bwa c;
    public final bwa d;
    public final bwa e;
    public final bf2 f;
    public boolean h;
    public boolean n;

    public cf2(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, euh.e(52, 46, 51));
        bwa bwaVar = new bwa(context);
        this.c = bwaVar;
        bwaVar.setTextSize(14);
        bwaVar.setTypeface(nm.o());
        addView(bwaVar, euh.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        bwa bwaVar2 = new bwa(context);
        this.d = bwaVar2;
        bwaVar2.setTextSize(14);
        ex7.i(bwaVar2);
        addView(bwaVar2, euh.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        bwa bwaVar3 = new bwa(context);
        this.e = bwaVar3;
        bwaVar3.setTextSize(14);
        bwaVar3.l(fj6.M0(2131743687, null), false);
        bwaVar3.setAlpha(0.0f);
        addView(bwaVar3, euh.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        bf2 bf2Var = new bf2(this, context, new kza());
        this.f = bf2Var;
        bf2Var.setRoundRadius(nm.M(6.0f));
        addView(bf2Var, euh.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    private int getObjectTextColor() {
        float f;
        ule uleVar = this.a;
        if (yle.h1(uleVar) && (uleVar == null ? yle.I.o() : uleVar.a())) {
            int u0 = yle.u0(yle.A6, uleVar);
            int u02 = yle.u0(yle.Ge, uleVar);
            int p = so2.p(yle.u0(yle.De, uleVar), 255);
            double h = so2.h(p);
            double h2 = so2.h(u0);
            double h3 = so2.h(so2.l(u02, p));
            double d = h2 - h;
            if (d > 0.01d) {
                f = (float) Math.max(0.0d, Math.min(1.0d, (h3 - h) / d));
            } else {
                f = 0.4f;
            }
            return yle.q1(Math.min(1.0f, Math.max(f, 0.3f) * 1.4f), u0);
        }
        return yle.u0(yle.Gl, uleVar);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.ef));
        hashSet.add(Integer.valueOf(yle.gf));
        hashSet.add(Integer.valueOf(yle.Gl));
        hashSet.add(Integer.valueOf(yle.Rc));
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
        ule uleVar = this.a;
        boolean h1 = yle.h1(uleVar);
        bwa bwaVar = this.c;
        ImageView imageView = this.b;
        if (h1 && (uleVar == null ? yle.I.o() : uleVar.a())) {
            int u0 = yle.u0(yle.Je, uleVar) | (-16777216);
            imageView.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            bwaVar.setTextColor(so2.f(0.28f, u0, -1));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.ef, uleVar), PorterDuff.Mode.MULTIPLY));
            bwaVar.setTextColor(yle.u0(yle.gf, uleVar));
        }
        int objectTextColor = getObjectTextColor();
        bwa bwaVar2 = this.d;
        bwaVar2.setTextColor(objectTextColor);
        bwaVar2.setLinkTextColor(yle.u0(yle.Rc, uleVar));
        this.e.setTextColor(objectTextColor);
    }
}
