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
public final class n0d extends zsc {
    public final ArrayList a;
    public final Context b;
    public final cyb c;
    public final Rect d;
    public final int e;
    public final as7[] f;

    public n0d(ArrayList arrayList, Context context, cyb cybVar, Rect rect, int i, as7[] as7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = cybVar;
        this.d = rect;
        this.e = i;
        this.f = as7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        as7[] as7VarArr = this.f;
        frameLayout.addView(m1d.l0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, as7VarArr, true), l3f.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = bm.M(20.0f);
        int i2 = gyb.X5;
        cyb cybVar = this.c;
        ShapeDrawable Z = gyb.Z(M, 0, gyb.u0(i2, cybVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) Z, rect.left, 0, rect.right, 0);
        ezb M2 = izb.M(i2);
        frameLayout.setBackground(insetDrawable);
        izb.j(frameLayout, insetDrawable, M2, null, cybVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
