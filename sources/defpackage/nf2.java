package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class nf2 extends FrameLayout implements zxb {
    public final cyb a;
    public final ImageView b;
    public final yva c;
    public final yva d;
    public final yva e;
    public final mf2 f;
    public boolean h;
    public boolean n;

    public nf2(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, l3f.e(52, 46, 51));
        yva yvaVar = new yva(context);
        this.c = yvaVar;
        yvaVar.setTextSize(14);
        yvaVar.setTypeface(bm.o());
        addView(yvaVar, l3f.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        yva yvaVar2 = new yva(context);
        this.d = yvaVar2;
        yvaVar2.setTextSize(14);
        uv7.i(yvaVar2);
        addView(yvaVar2, l3f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        yva yvaVar3 = new yva(context);
        this.e = yvaVar3;
        yvaVar3.setTextSize(14);
        yvaVar3.l(ki6.M0(2131743828, null), false);
        yvaVar3.setAlpha(0.0f);
        addView(yvaVar3, l3f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        mf2 mf2Var = new mf2(this, context, new fza());
        this.f = mf2Var;
        mf2Var.setRoundRadius(bm.M(6.0f));
        addView(mf2Var, l3f.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.ef));
        hashSet.add(Integer.valueOf(gyb.gf));
        hashSet.add(Integer.valueOf(gyb.Gl));
        hashSet.add(Integer.valueOf(gyb.Rc));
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
        int i = gyb.ef;
        cyb cybVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(gyb.u0(i, cybVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(gyb.u0(gyb.gf, cybVar));
        int i2 = gyb.Gl;
        int u0 = gyb.u0(i2, cybVar);
        yva yvaVar = this.d;
        yvaVar.setTextColor(u0);
        yvaVar.setLinkTextColor(gyb.u0(gyb.Rc, cybVar));
        this.e.setTextColor(gyb.u0(i2, cybVar));
    }
}
