package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class nf2 extends FrameLayout implements vxb {
    public final yxb a;
    public final ImageView b;
    public final vva c;
    public final vva d;
    public final vva e;
    public final mf2 f;
    public boolean h;
    public boolean n;

    public nf2(Context context, yxb yxbVar) {
        super(context);
        this.a = yxbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, h3f.e(52, 46, 51));
        vva vvaVar = new vva(context);
        this.c = vvaVar;
        vvaVar.setTextSize(14);
        vvaVar.setTypeface(bm.o());
        addView(vvaVar, h3f.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        vva vvaVar2 = new vva(context);
        this.d = vvaVar2;
        vvaVar2.setTextSize(14);
        rv7.i(vvaVar2);
        addView(vvaVar2, h3f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        vva vvaVar3 = new vva(context);
        this.e = vvaVar3;
        vvaVar3.setTextSize(14);
        vvaVar3.l(hi6.M0(2131743828, null), false);
        vvaVar3.setAlpha(0.0f);
        addView(vvaVar3, h3f.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        mf2 mf2Var = new mf2(this, context, new cza());
        this.f = mf2Var;
        mf2Var.setRoundRadius(bm.M(6.0f));
        addView(mf2Var, h3f.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.ef));
        hashSet.add(Integer.valueOf(cyb.gf));
        hashSet.add(Integer.valueOf(cyb.Gl));
        hashSet.add(Integer.valueOf(cyb.Rc));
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
        int i = cyb.ef;
        yxb yxbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(cyb.u0(i, yxbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(cyb.u0(cyb.gf, yxbVar));
        int i2 = cyb.Gl;
        int u0 = cyb.u0(i2, yxbVar);
        vva vvaVar = this.d;
        vvaVar.setTextColor(u0);
        vvaVar.setLinkTextColor(cyb.u0(cyb.Rc, yxbVar));
        this.e.setTextColor(cyb.u0(i2, yxbVar));
    }
}
