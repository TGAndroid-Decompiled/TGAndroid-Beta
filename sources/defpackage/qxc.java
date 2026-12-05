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
public final class qxc extends dqc {
    public final ArrayList a;
    public final Context b;
    public final hvb c;
    public final Rect d;
    public final int e;
    public final xp7[] f;

    public qxc(ArrayList arrayList, Context context, hvb hvbVar, Rect rect, int i, xp7[] xp7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = hvbVar;
        this.d = rect;
        this.e = i;
        this.f = xp7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        xp7[] xp7VarArr = this.f;
        frameLayout.addView(pyc.k0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, xp7VarArr, true), j0f.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = pl.M(20.0f);
        int i2 = lvb.d6;
        hvb hvbVar = this.c;
        ShapeDrawable c0 = lvb.c0(M, 0, lvb.v0(i2, hvbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        fwb M2 = jwb.M(i2);
        frameLayout.setBackground(insetDrawable);
        jwb.j(frameLayout, insetDrawable, M2, null, hvbVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
