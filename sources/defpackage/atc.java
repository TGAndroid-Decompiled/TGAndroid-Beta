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
public final class atc extends plc {
    public final ArrayList a;
    public final Context b;
    public final wqb c;
    public final Rect d;
    public final int e;
    public final pn7[] f;

    public atc(ArrayList arrayList, Context context, wqb wqbVar, Rect rect, int i, pn7[] pn7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = wqbVar;
        this.d = rect;
        this.e = i;
        this.f = pn7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        pn7[] pn7VarArr = this.f;
        frameLayout.addView(ytc.k0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, pn7VarArr, true), dve.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int L = hm.L(20.0f);
        int i2 = brb.d6;
        wqb wqbVar = this.c;
        ShapeDrawable c0 = brb.c0(L, 0, brb.v0(i2, wqbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        wrb M = asb.M(i2);
        frameLayout.setBackground(insetDrawable);
        asb.j(frameLayout, insetDrawable, M, null, wqbVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
