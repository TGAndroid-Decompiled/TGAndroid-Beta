package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class nf2 extends FrameLayout implements xxb {
    public final ayb a;
    public final ImageView b;
    public final wva c;
    public final wva d;
    public final wva e;
    public final mf2 f;
    public boolean h;
    public boolean n;

    public nf2(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j3f.e(52, 46, 51));
        wva wvaVar = new wva(context);
        this.c = wvaVar;
        wvaVar.setTextSize(14);
        wvaVar.setTypeface(bm.o());
        addView(wvaVar, j3f.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        wva wvaVar2 = new wva(context);
        this.d = wvaVar2;
        wvaVar2.setTextSize(14);
        sv7.i(wvaVar2);
        addView(wvaVar2, j3f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        wva wvaVar3 = new wva(context);
        this.e = wvaVar3;
        wvaVar3.setTextSize(14);
        wvaVar3.l(ii6.M0(2131743828, null), false);
        wvaVar3.setAlpha(0.0f);
        addView(wvaVar3, j3f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        mf2 mf2Var = new mf2(this, context, new dza());
        this.f = mf2Var;
        mf2Var.setRoundRadius(bm.M(6.0f));
        addView(mf2Var, j3f.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.ef));
        hashSet.add(Integer.valueOf(eyb.gf));
        hashSet.add(Integer.valueOf(eyb.Gl));
        hashSet.add(Integer.valueOf(eyb.Rc));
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
        int i = eyb.ef;
        ayb aybVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(eyb.u0(i, aybVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(eyb.u0(eyb.gf, aybVar));
        int i2 = eyb.Gl;
        int u0 = eyb.u0(i2, aybVar);
        wva wvaVar = this.d;
        wvaVar.setTextColor(u0);
        wvaVar.setLinkTextColor(eyb.u0(eyb.Rc, aybVar));
        this.e.setTextColor(eyb.u0(i2, aybVar));
    }
}
