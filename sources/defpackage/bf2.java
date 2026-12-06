package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class bf2 extends FrameLayout implements kvb {
    public final nvb a;
    public final ImageView b;
    public final tta c;
    public final tta d;
    public final tta e;
    public final af2 f;
    public boolean h;
    public boolean n;

    public bf2(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n0f.e(52, 46, 51));
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        ttaVar.setTextSize(14);
        ttaVar.setTypeface(ul.o());
        addView(ttaVar, n0f.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        tta ttaVar2 = new tta(context);
        this.d = ttaVar2;
        ttaVar2.setTextSize(14);
        yt7.i(ttaVar2);
        addView(ttaVar2, n0f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        tta ttaVar3 = new tta(context);
        this.e = ttaVar3;
        ttaVar3.setTextSize(14);
        ttaVar3.l(fg6.M0(2131743867, null), false);
        ttaVar3.setAlpha(0.0f);
        addView(ttaVar3, n0f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        af2 af2Var = new af2(this, context, new axa());
        this.f = af2Var;
        af2Var.setRoundRadius(ul.M(6.0f));
        addView(af2Var, n0f.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.lf));
        hashSet.add(Integer.valueOf(svb.nf));
        hashSet.add(Integer.valueOf(svb.Ml));
        hashSet.add(Integer.valueOf(svb.Xc));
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
        int i = svb.lf;
        nvb nvbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(svb.w0(i, nvbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(svb.w0(svb.nf, nvbVar));
        int i2 = svb.Ml;
        int w0 = svb.w0(i2, nvbVar);
        tta ttaVar = this.d;
        ttaVar.setTextColor(w0);
        ttaVar.setLinkTextColor(svb.w0(svb.Xc, nvbVar));
        this.e.setTextColor(svb.w0(i2, nvbVar));
    }
}
