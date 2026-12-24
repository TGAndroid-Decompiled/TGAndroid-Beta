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
public final class jdd extends r5d {
    public final ArrayList a;
    public final Context b;
    public final h8c c;
    public final Rect d;
    public final int e;
    public final oz7[] f;

    public jdd(ArrayList arrayList, Context context, h8c h8cVar, Rect rect, int i, oz7[] oz7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = h8cVar;
        this.d = rect;
        this.e = i;
        this.f = oz7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        oz7[] oz7VarArr = this.f;
        frameLayout.addView(ied.r0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, oz7VarArr, true), mgf.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = cn.M(20.0f);
        int i2 = l8c.X5;
        h8c h8cVar = this.c;
        ShapeDrawable a0 = l8c.a0(M, 0, l8c.u0(i2, h8cVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) a0, rect.left, 0, rect.right, 0);
        j9c M2 = n9c.M(i2);
        frameLayout.setBackground(insetDrawable);
        n9c.j(frameLayout, insetDrawable, M2, null, h8cVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
