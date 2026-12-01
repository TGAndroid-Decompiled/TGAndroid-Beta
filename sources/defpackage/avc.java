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
public final class avc extends mnc {
    public final ArrayList a;
    public final Context b;
    public final vsb c;
    public final Rect d;
    public final int e;
    public final vo7[] f;

    public avc(ArrayList arrayList, Context context, vsb vsbVar, Rect rect, int i, vo7[] vo7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = vsbVar;
        this.d = rect;
        this.e = i;
        this.f = vo7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        vo7[] vo7VarArr = this.f;
        frameLayout.addView(zvc.j0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, vo7VarArr, true), rxe.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = gl.M(20.0f);
        int i2 = zsb.d6;
        vsb vsbVar = this.c;
        ShapeDrawable c0 = zsb.c0(M, 0, zsb.v0(i2, vsbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        ttb M2 = xtb.M(i2);
        frameLayout.setBackground(insetDrawable);
        xtb.j(frameLayout, insetDrawable, M2, null, vsbVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
