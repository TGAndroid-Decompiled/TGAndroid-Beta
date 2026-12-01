package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class je2 extends FrameLayout implements xsb {
    public final atb a;
    public final ImageView b;
    public final era c;
    public final era d;
    public final era e;
    public final ie2 f;
    public boolean h;
    public boolean n;

    public je2(Context context, atb atbVar) {
        super(context);
        this.a = atbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, vxe.e(52, 46, 51));
        era eraVar = new era(context);
        this.c = eraVar;
        eraVar.setTextSize(14);
        eraVar.setTypeface(gl.o());
        addView(eraVar, vxe.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        era eraVar2 = new era(context);
        this.d = eraVar2;
        eraVar2.setTextSize(14);
        or7.i(eraVar2);
        addView(eraVar2, vxe.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        era eraVar3 = new era(context);
        this.e = eraVar3;
        eraVar3.setTextSize(14);
        eraVar3.l(ue6.M0(2131743915, null), false);
        eraVar3.setAlpha(0.0f);
        addView(eraVar3, vxe.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        ie2 ie2Var = new ie2(this, context, new mua());
        this.f = ie2Var;
        ie2Var.setRoundRadius(gl.M(6.0f));
        addView(ie2Var, vxe.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.lf));
        hashSet.add(Integer.valueOf(etb.nf));
        hashSet.add(Integer.valueOf(etb.Ol));
        hashSet.add(Integer.valueOf(etb.Xc));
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
        int i = etb.lf;
        atb atbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(etb.v0(i, atbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(etb.v0(etb.nf, atbVar));
        int i2 = etb.Ol;
        int v0 = etb.v0(i2, atbVar);
        era eraVar = this.d;
        eraVar.setTextColor(v0);
        eraVar.setLinkTextColor(etb.v0(etb.Xc, atbVar));
        this.e.setTextColor(etb.v0(i2, atbVar));
    }
}
