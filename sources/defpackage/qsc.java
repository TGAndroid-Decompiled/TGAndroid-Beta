package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_wallet;
public final class qsc extends elc {
    public final ArrayList a;
    public final Context b;
    public final kqb c;
    public final Rect d;
    public final int e;
    public final um7[] f;

    public qsc(ArrayList arrayList, Context context, kqb kqbVar, Rect rect, int i, um7[] um7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = kqbVar;
        this.d = rect;
        this.e = i;
        this.f = um7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        um7[] um7VarArr = this.f;
        frameLayout.addView(otc.i0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, um7VarArr, true), que.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = gl.M(20.0f);
        int i2 = pqb.d6;
        kqb kqbVar = this.c;
        ShapeDrawable c0 = pqb.c0(M, 0, pqb.v0(i2, kqbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        jrb M2 = nrb.M(i2);
        frameLayout.setBackground(insetDrawable);
        nrb.j(frameLayout, insetDrawable, M2, null, kqbVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
