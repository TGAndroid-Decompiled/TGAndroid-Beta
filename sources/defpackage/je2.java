package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class je2 extends FrameLayout implements ssb {
    public final vsb a;
    public final ImageView b;
    public final ara c;
    public final ara d;
    public final ara e;
    public final ie2 f;
    public boolean h;
    public boolean n;

    public je2(Context context, vsb vsbVar) {
        super(context);
        this.a = vsbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, rxe.e(52, 46, 51));
        ara araVar = new ara(context);
        this.c = araVar;
        araVar.setTextSize(14);
        araVar.setTypeface(gl.o());
        addView(araVar, rxe.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        ara araVar2 = new ara(context);
        this.d = araVar2;
        araVar2.setTextSize(14);
        kr7.i(araVar2);
        addView(araVar2, rxe.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        ara araVar3 = new ara(context);
        this.e = araVar3;
        araVar3.setTextSize(14);
        araVar3.l(ue6.M0(2131743917, null), false);
        araVar3.setAlpha(0.0f);
        addView(araVar3, rxe.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        ie2 ie2Var = new ie2(this, context, new iua());
        this.f = ie2Var;
        ie2Var.setRoundRadius(gl.M(6.0f));
        addView(ie2Var, rxe.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.lf));
        hashSet.add(Integer.valueOf(zsb.nf));
        hashSet.add(Integer.valueOf(zsb.Ol));
        hashSet.add(Integer.valueOf(zsb.Xc));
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
        int i = zsb.lf;
        vsb vsbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(zsb.v0(i, vsbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(zsb.v0(zsb.nf, vsbVar));
        int i2 = zsb.Ol;
        int v0 = zsb.v0(i2, vsbVar);
        ara araVar = this.d;
        araVar.setTextColor(v0);
        araVar.setLinkTextColor(zsb.v0(zsb.Xc, vsbVar));
        this.e.setTextColor(zsb.v0(i2, vsbVar));
    }
}
