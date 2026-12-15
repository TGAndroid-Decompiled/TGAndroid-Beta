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
public final class l0d extends xsc {
    public final ArrayList a;
    public final Context b;
    public final ayb c;
    public final Rect d;
    public final int e;
    public final yr7[] f;

    public l0d(ArrayList arrayList, Context context, ayb aybVar, Rect rect, int i, yr7[] yr7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = aybVar;
        this.d = rect;
        this.e = i;
        this.f = yr7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        yr7[] yr7VarArr = this.f;
        frameLayout.addView(k1d.l0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, yr7VarArr, true), j3f.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = bm.M(20.0f);
        int i2 = eyb.X5;
        ayb aybVar = this.c;
        ShapeDrawable Z = eyb.Z(M, 0, eyb.u0(i2, aybVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) Z, rect.left, 0, rect.right, 0);
        czb M2 = gzb.M(i2);
        frameLayout.setBackground(insetDrawable);
        gzb.j(frameLayout, insetDrawable, M2, null, aybVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
