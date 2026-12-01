package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class je2 extends FrameLayout implements vsb {
    public final ysb a;
    public final ImageView b;
    public final dra c;
    public final dra d;
    public final dra e;
    public final ie2 f;
    public boolean h;
    public boolean n;

    public je2(Context context, ysb ysbVar) {
        super(context);
        this.a = ysbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, uxe.e(52, 46, 51));
        dra draVar = new dra(context);
        this.c = draVar;
        draVar.setTextSize(14);
        draVar.setTypeface(gl.o());
        addView(draVar, uxe.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        dra draVar2 = new dra(context);
        this.d = draVar2;
        draVar2.setTextSize(14);
        nr7.i(draVar2);
        addView(draVar2, uxe.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        dra draVar3 = new dra(context);
        this.e = draVar3;
        draVar3.setTextSize(14);
        draVar3.l(ve6.M0(2131743917, null), false);
        draVar3.setAlpha(0.0f);
        addView(draVar3, uxe.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        ie2 ie2Var = new ie2(this, context, new lua());
        this.f = ie2Var;
        ie2Var.setRoundRadius(gl.M(6.0f));
        addView(ie2Var, uxe.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.lf));
        hashSet.add(Integer.valueOf(ctb.nf));
        hashSet.add(Integer.valueOf(ctb.Ol));
        hashSet.add(Integer.valueOf(ctb.Xc));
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
        int i = ctb.lf;
        ysb ysbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(ctb.v0(i, ysbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(ctb.v0(ctb.nf, ysbVar));
        int i2 = ctb.Ol;
        int v0 = ctb.v0(i2, ysbVar);
        dra draVar = this.d;
        draVar.setTextColor(v0);
        draVar.setLinkTextColor(ctb.v0(ctb.Xc, ysbVar));
        this.e.setTextColor(ctb.v0(i2, ysbVar));
    }
}
