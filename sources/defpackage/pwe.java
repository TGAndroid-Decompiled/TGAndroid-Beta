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
public final class pwe extends xoe {
    public final ArrayList a;
    public final Context b;
    public final krd c;
    public final Rect d;
    public final int e;
    public final lz7[] f;

    public pwe(ArrayList arrayList, Context context, krd krdVar, Rect rect, int i, lz7[] lz7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = krdVar;
        this.d = rect;
        this.e = i;
        this.f = lz7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        lz7[] lz7VarArr = this.f;
        frameLayout.addView(pxe.s0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, lz7VarArr, true), tzg.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = an.M(20.0f);
        int i2 = ord.X5;
        krd krdVar = this.c;
        ShapeDrawable a0 = ord.a0(M, 0, ord.u0(i2, krdVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        msd M2 = qsd.M(i2);
        frameLayout.setBackground(insetDrawable);
        qsd.j(frameLayout, insetDrawable, M2, null, krdVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
