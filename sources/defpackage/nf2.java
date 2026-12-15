package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class nf2 extends FrameLayout implements oxb {
    public final rxb a;
    public final ImageView b;
    public final sva c;
    public final sva d;
    public final sva e;
    public final mf2 f;
    public boolean h;
    public boolean n;

    public nf2(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, x2f.e(52, 46, 51));
        sva svaVar = new sva(context);
        this.c = svaVar;
        svaVar.setTextSize(14);
        svaVar.setTypeface(bm.o());
        addView(svaVar, x2f.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        sva svaVar2 = new sva(context);
        this.d = svaVar2;
        svaVar2.setTextSize(14);
        ov7.i(svaVar2);
        addView(svaVar2, x2f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        sva svaVar3 = new sva(context);
        this.e = svaVar3;
        svaVar3.setTextSize(14);
        svaVar3.l(fi6.M0(2131743828, null), false);
        svaVar3.setAlpha(0.0f);
        addView(svaVar3, x2f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        mf2 mf2Var = new mf2(this, context, new zya());
        this.f = mf2Var;
        mf2Var.setRoundRadius(bm.M(6.0f));
        addView(mf2Var, x2f.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.ef));
        hashSet.add(Integer.valueOf(vxb.gf));
        hashSet.add(Integer.valueOf(vxb.Gl));
        hashSet.add(Integer.valueOf(vxb.Rc));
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
        int i = vxb.ef;
        rxb rxbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(vxb.u0(i, rxbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(vxb.u0(vxb.gf, rxbVar));
        int i2 = vxb.Gl;
        int u0 = vxb.u0(i2, rxbVar);
        sva svaVar = this.d;
        svaVar.setTextColor(u0);
        svaVar.setLinkTextColor(vxb.u0(vxb.Rc, rxbVar));
        this.e.setTextColor(vxb.u0(i2, rxbVar));
    }
}
