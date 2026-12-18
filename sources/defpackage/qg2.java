package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class qg2 extends FrameLayout implements c6c {
    public final f6c a;
    public final ImageView b;
    public final t3b c;
    public final t3b d;
    public final t3b e;
    public final pg2 f;
    public boolean h;
    public boolean n;

    public qg2(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, zdf.e(52, 46, 51));
        t3b t3bVar = new t3b(context);
        this.c = t3bVar;
        t3bVar.setTextSize(14);
        t3bVar.setTypeface(cm.o());
        addView(t3bVar, zdf.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        t3b t3bVar2 = new t3b(context);
        this.d = t3bVar2;
        t3bVar2.setTextSize(14);
        v18.i(t3bVar2);
        addView(t3bVar2, zdf.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        t3b t3bVar3 = new t3b(context);
        this.e = t3bVar3;
        t3bVar3.setTextSize(14);
        t3bVar3.l(on6.M0(2131743792, null), false);
        t3bVar3.setAlpha(0.0f);
        addView(t3bVar3, zdf.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        pg2 pg2Var = new pg2(this, context, new b7b());
        this.f = pg2Var;
        pg2Var.setRoundRadius(cm.M(6.0f));
        addView(pg2Var, zdf.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.ef));
        hashSet.add(Integer.valueOf(j6c.gf));
        hashSet.add(Integer.valueOf(j6c.Gl));
        hashSet.add(Integer.valueOf(j6c.Rc));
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
        int i = j6c.ef;
        f6c f6cVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(j6c.u0(i, f6cVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(j6c.u0(j6c.gf, f6cVar));
        int i2 = j6c.Gl;
        int u0 = j6c.u0(i2, f6cVar);
        t3b t3bVar = this.d;
        t3bVar.setTextColor(u0);
        t3bVar.setLinkTextColor(j6c.u0(j6c.Rc, f6cVar));
        this.e.setTextColor(j6c.u0(i2, f6cVar));
    }
}
