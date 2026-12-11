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
public final class hyc extends uqc {
    public final ArrayList a;
    public final Context b;
    public final ewb c;
    public final Rect d;
    public final int e;
    public final yq7[] f;

    public hyc(ArrayList arrayList, Context context, ewb ewbVar, Rect rect, int i, yq7[] yq7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = ewbVar;
        this.d = rect;
        this.e = i;
        this.f = yq7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        yq7[] yq7VarArr = this.f;
        frameLayout.addView(hzc.l0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, yq7VarArr, true), b1f.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = am.M(20.0f);
        int i2 = jwb.d6;
        ewb ewbVar = this.c;
        ShapeDrawable c0 = jwb.c0(M, 0, jwb.w0(i2, ewbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        dxb M2 = hxb.M(i2);
        frameLayout.setBackground(insetDrawable);
        hxb.j(frameLayout, insetDrawable, M2, null, ewbVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
