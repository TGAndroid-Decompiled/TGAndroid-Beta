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
public final class evc extends tnc {
    public final ArrayList a;
    public final Context b;
    public final atb c;
    public final Rect d;
    public final int e;
    public final wo7[] f;

    public evc(ArrayList arrayList, Context context, atb atbVar, Rect rect, int i, wo7[] wo7VarArr) {
        this.a = arrayList;
        this.b = context;
        this.c = atbVar;
        this.d = rect;
        this.e = i;
        this.f = wo7VarArr;
    }

    @Override
    public final void b(View view, int i, int i2) {
        FrameLayout frameLayout = (FrameLayout) view;
        frameLayout.removeAllViews();
        wo7[] wo7VarArr = this.f;
        frameLayout.addView(dwc.k0(this.b, this.e, (TL_wallet.walletTransaction) this.a.get(i), null, null, null, null, this.c, wo7VarArr, true), vxe.c(-2.0f, -1));
    }

    @Override
    public final View d(int i) {
        FrameLayout frameLayout = new FrameLayout(this.b);
        int M = gl.M(20.0f);
        int i2 = etb.d6;
        atb atbVar = this.c;
        ShapeDrawable c0 = etb.c0(M, 0, etb.v0(i2, atbVar));
        Rect rect = this.d;
        InsetDrawable insetDrawable = new InsetDrawable((Drawable) c0, rect.left, 0, rect.right, 0);
        ytb M2 = cub.M(i2);
        frameLayout.setBackground(insetDrawable);
        cub.j(frameLayout, insetDrawable, M2, null, atbVar);
        return frameLayout;
    }

    @Override
    public final int e() {
        return this.a.size();
    }
}
