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
public final class a0d extends nsc {
    public final ArrayList a;
    public final Context b;
    public final rxb c;
    public final Rect d;
    public final int e;
    public final ur7[] f;

    public a0d(ArrayList arrayList, Context context, rxb rxbVar, Rect rect, int i, ur7[] ur7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = rxbVar;
        this.d = rect;
        this.e = i;
        this.f = ur7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        ur7[] ur7VarArr = this.f;
        frameLayout.addView(z0d.l0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, ur7VarArr, true), x2f.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = bm.M(20.0f);
        int i2 = vxb.X5;
        rxb rxbVar = this.c;
        ShapeDrawable Z = vxb.Z(M, 0, vxb.u0(i2, rxbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) Z, rect.left, 0, rect.right, 0);
        tyb M2 = xyb.M(i2);
        frameLayout.setBackground(insetDrawable);
        xyb.j(frameLayout, insetDrawable, M2, null, rxbVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
