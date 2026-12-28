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
public final class cnf extends lff {
    public final ArrayList a;
    public final Context b;
    public final wie c;
    public final Rect d;
    public final int e;
    public final fs7[] f;

    public cnf(ArrayList arrayList, Context context, wie wieVar, Rect rect, int i, fs7[] fs7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = wieVar;
        this.d = rect;
        this.e = i;
        this.f = fs7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        fs7[] fs7VarArr = this.f;
        frameLayout.addView(cof.s0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, fs7VarArr, true), nqh.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = nm.M(20.0f);
        int i2 = aje.X5;
        wie wieVar = this.c;
        ShapeDrawable a0 = aje.a0(M, 0, aje.u0(i2, wieVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        yje M2 = cke.M(i2);
        frameLayout.setBackground(insetDrawable);
        cke.j(frameLayout, insetDrawable, M2, null, wieVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
