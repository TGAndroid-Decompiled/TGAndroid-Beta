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
public final class auc extends mmc {
    public final ArrayList a;
    public final Context b;
    public final trb c;
    public final Rect d;
    public final int e;
    public final wn7[] f;

    public auc(ArrayList arrayList, Context context, trb trbVar, Rect rect, int i, wn7[] wn7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = trbVar;
        this.d = rect;
        this.e = i;
        this.f = wn7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        wn7[] wn7VarArr = this.f;
        frameLayout.addView(zuc.j0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, wn7VarArr, true), rwe.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = hl.M(20.0f);
        int i2 = xrb.d6;
        trb trbVar = this.c;
        ShapeDrawable c0 = xrb.c0(M, 0, xrb.v0(i2, trbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        rsb M2 = vsb.M(i2);
        frameLayout.setBackground(insetDrawable);
        vsb.j(frameLayout, insetDrawable, M2, null, trbVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
