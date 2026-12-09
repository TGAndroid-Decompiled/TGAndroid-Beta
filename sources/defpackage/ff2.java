package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class ff2 extends FrameLayout implements fwb {
    public final iwb a;
    public final ImageView b;
    public final qua c;
    public final qua d;
    public final qua e;
    public final ef2 f;
    public boolean h;
    public boolean n;

    public ff2(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, k1f.e(52, 46, 51));
        qua quaVar = new qua(context);
        this.c = quaVar;
        quaVar.setTextSize(14);
        quaVar.setTypeface(bm.o());
        addView(quaVar, k1f.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        qua quaVar2 = new qua(context);
        this.d = quaVar2;
        quaVar2.setTextSize(14);
        dv7.i(quaVar2);
        addView(quaVar2, k1f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        qua quaVar3 = new qua(context);
        this.e = quaVar3;
        quaVar3.setTextSize(14);
        quaVar3.l(kh6.M0(2131743858, null), false);
        quaVar3.setAlpha(0.0f);
        addView(quaVar3, k1f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        ef2 ef2Var = new ef2(this, context, new wxa());
        this.f = ef2Var;
        ef2Var.setRoundRadius(bm.M(6.0f));
        addView(ef2Var, k1f.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.lf));
        hashSet.add(Integer.valueOf(nwb.nf));
        hashSet.add(Integer.valueOf(nwb.Ml));
        hashSet.add(Integer.valueOf(nwb.Xc));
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
        int i = nwb.lf;
        iwb iwbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(nwb.w0(i, iwbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(nwb.w0(nwb.nf, iwbVar));
        int i2 = nwb.Ml;
        int w0 = nwb.w0(i2, iwbVar);
        qua quaVar = this.d;
        quaVar.setTextColor(w0);
        quaVar.setLinkTextColor(nwb.w0(nwb.Xc, iwbVar));
        this.e.setTextColor(nwb.w0(i2, iwbVar));
    }
}
