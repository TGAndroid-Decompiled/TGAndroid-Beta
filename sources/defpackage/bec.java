package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public class bec extends vy0 {
    public final int h1;
    public final GradientDrawable i1;
    public final pec j1;
    public int k1;

    public bec(Context context, e eVar, pec pecVar, iwb iwbVar) {
        super(1, iwbVar, context, true);
        this.h1 = bm.M(12.0f);
        this.i1 = new GradientDrawable();
        aec aecVar = new aec(this, context);
        aecVar.addView(pecVar, k1f.c(-1.0f, -1));
        this.b = aecVar;
        this.j1 = pecVar;
        pecVar.setParentFragment(eVar);
        pecVar.setOnScrollListener(new ydc(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        pec pecVar = this.j1;
        Objects.requireNonNull(pecVar);
        c20 c20Var = new c20(pecVar, (byte) 24);
        eec eecVar = pecVar.h;
        arrayList.add(new nxb(eecVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.O5));
        arrayList.add(new nxb(eecVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Q5));
        oec oecVar = pecVar.s;
        fec fecVar = pecVar.n;
        oecVar.getClass();
        pb4.a(arrayList, c20Var);
        arrayList.add(new nxb(fecVar, 4, new Class[]{mb4.class}, new String[]{"delButton"}, (Drawable[]) null, (mxb) null, nwb.Gi));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.Ci));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.Fi));
        mdb mdbVar = pecVar.w;
        mdbVar.getClass();
        pb4.a(arrayList, c20Var);
        int i = nwb.Lf;
        arrayList.add(new nxb(fecVar, 4, new Class[]{fcb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(fecVar, 4, new Class[]{fcb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(fecVar, 8, new Class[]{fcb.class}, new String[]{"buttonView"}, (Drawable[]) null, (mxb) null, nwb.Nf));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.Mf));
        arrayList.add(new nxb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, i));
        ImageView imageView = mdbVar.M;
        int i2 = nwb.Df;
        arrayList.add(new nxb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(mdbVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(pecVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.V5));
        arrayList.add(new nxb(pecVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        pec pecVar = this.j1;
        dv7 f = dv7.f(pecVar.a);
        f.n(pecVar, dv7.z0);
        f.n(pecVar, dv7.B0);
        dv7.e().k(dv7.m1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        dv7.e().k(dv7.l1, 2);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.xj));
        hashSet.add(Integer.valueOf(nwb.h5));
    }
}
