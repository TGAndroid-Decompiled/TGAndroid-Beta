package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class pd2 extends FrameLayout implements qrb {
    public final trb a;
    public final ImageView b;
    public final xpa c;
    public final xpa d;
    public final xpa e;
    public final od2 f;
    public boolean h;
    public boolean n;

    public pd2(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, rwe.e(52, 46, 51));
        xpa xpaVar = new xpa(context);
        this.c = xpaVar;
        xpaVar.setTextSize(14);
        xpaVar.setTypeface(hl.o());
        addView(xpaVar, rwe.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        xpa xpaVar2 = new xpa(context);
        this.d = xpaVar2;
        xpaVar2.setTextSize(14);
        lq7.i(xpaVar2);
        addView(xpaVar2, rwe.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        xpa xpaVar3 = new xpa(context);
        this.e = xpaVar3;
        xpaVar3.setTextSize(14);
        xpaVar3.l(xd6.M0(2131743917, null), false);
        xpaVar3.setAlpha(0.0f);
        addView(xpaVar3, rwe.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        od2 od2Var = new od2(this, context, new hta());
        this.f = od2Var;
        od2Var.setRoundRadius(hl.M(6.0f));
        addView(od2Var, rwe.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.lf));
        hashSet.add(Integer.valueOf(xrb.nf));
        hashSet.add(Integer.valueOf(xrb.Ol));
        hashSet.add(Integer.valueOf(xrb.Xc));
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
        int i = xrb.lf;
        trb trbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(xrb.v0(i, trbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(xrb.v0(xrb.nf, trbVar));
        int i2 = xrb.Ol;
        int v0 = xrb.v0(i2, trbVar);
        xpa xpaVar = this.d;
        xpaVar.setTextColor(v0);
        xpaVar.setLinkTextColor(xrb.v0(xrb.Xc, trbVar));
        this.e.setTextColor(xrb.v0(i2, trbVar));
    }
}
