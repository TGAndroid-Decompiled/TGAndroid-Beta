package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class od2 extends FrameLayout implements hqb {
    public final kqb a;
    public final ImageView b;
    public final qoa c;
    public final qoa d;
    public final qoa e;
    public final nd2 f;
    public boolean h;
    public boolean n;

    public od2(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, que.e(52, 46, 51));
        qoa qoaVar = new qoa(context);
        this.c = qoaVar;
        qoaVar.setTextSize(14);
        qoaVar.setTypeface(gl.o());
        addView(qoaVar, que.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        qoa qoaVar2 = new qoa(context);
        this.d = qoaVar2;
        qoaVar2.setTextSize(14);
        ep7.i(qoaVar2);
        addView(qoaVar2, que.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        qoa qoaVar3 = new qoa(context);
        this.e = qoaVar3;
        qoaVar3.setTextSize(14);
        qoaVar3.l(sc6.M0(2131743917, null), false);
        qoaVar3.setAlpha(0.0f);
        addView(qoaVar3, que.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        nd2 nd2Var = new nd2(this, context, new zra());
        this.f = nd2Var;
        nd2Var.setRoundRadius(gl.M(6.0f));
        addView(nd2Var, que.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.lf));
        hashSet.add(Integer.valueOf(pqb.nf));
        hashSet.add(Integer.valueOf(pqb.Ol));
        hashSet.add(Integer.valueOf(pqb.Xc));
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
        int i = pqb.lf;
        kqb kqbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(pqb.v0(i, kqbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(pqb.v0(pqb.nf, kqbVar));
        int i2 = pqb.Ol;
        int v0 = pqb.v0(i2, kqbVar);
        qoa qoaVar = this.d;
        qoaVar.setTextColor(v0);
        qoaVar.setLinkTextColor(pqb.v0(pqb.Xc, kqbVar));
        this.e.setTextColor(pqb.v0(i2, kqbVar));
    }
}
