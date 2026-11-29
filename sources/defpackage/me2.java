package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class me2 extends FrameLayout implements tqb {
    public final wqb a;
    public final ImageView b;
    public final yoa c;
    public final yoa d;
    public final yoa e;
    public final le2 f;
    public boolean h;
    public boolean n;

    public me2(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, dve.e(52, 46, 51));
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        yoaVar.setTextSize(14);
        yoaVar.setTypeface(hm.o());
        addView(yoaVar, dve.d(-1, 18.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        yoa yoaVar2 = new yoa(context);
        this.d = yoaVar2;
        yoaVar2.setTextSize(14);
        op7.i(yoaVar2);
        addView(yoaVar2, dve.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        yoa yoaVar3 = new yoa(context);
        this.e = yoaVar3;
        yoaVar3.setTextSize(14);
        yoaVar3.l(nd6.M0(2131743893, null), false);
        yoaVar3.setAlpha(0.0f);
        addView(yoaVar3, dve.d(-1, 18.0f, 51, 52.0f, 24.0f, 0.0f, 0.0f));
        le2 le2Var = new le2(this, context, new isa());
        this.f = le2Var;
        le2Var.setRoundRadius(hm.L(6.0f));
        addView(le2Var, dve.d(34, 34.0f, 51, 52.0f, 6.0f, 0.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.lf));
        hashSet.add(Integer.valueOf(brb.nf));
        hashSet.add(Integer.valueOf(brb.Ol));
        hashSet.add(Integer.valueOf(brb.Xc));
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
        int i = brb.lf;
        wqb wqbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(brb.v0(i, wqbVar), PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(brb.v0(brb.nf, wqbVar));
        int i2 = brb.Ol;
        int v0 = brb.v0(i2, wqbVar);
        yoa yoaVar = this.d;
        yoaVar.setTextColor(v0);
        yoaVar.setLinkTextColor(brb.v0(brb.Xc, wqbVar));
        this.e.setTextColor(brb.v0(i2, wqbVar));
    }
}
