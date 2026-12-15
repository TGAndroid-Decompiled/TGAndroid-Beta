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
public final class j0d extends vsc {
    public final ArrayList a;
    public final Context b;
    public final yxb c;
    public final Rect d;
    public final int e;
    public final xr7[] f;

    public j0d(ArrayList arrayList, Context context, yxb yxbVar, Rect rect, int i, xr7[] xr7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = yxbVar;
        this.d = rect;
        this.e = i;
        this.f = xr7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        xr7[] xr7VarArr = this.f;
        frameLayout.addView(i1d.l0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, xr7VarArr, true), h3f.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = bm.M(20.0f);
        int i2 = cyb.X5;
        yxb yxbVar = this.c;
        ShapeDrawable Z = cyb.Z(M, 0, cyb.u0(i2, yxbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) Z, rect.left, 0, rect.right, 0);
        azb M2 = ezb.M(i2);
        frameLayout.setBackground(insetDrawable);
        ezb.j(frameLayout, insetDrawable, M2, null, yxbVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
