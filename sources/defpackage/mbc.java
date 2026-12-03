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
public class mbc extends ky0 {
    public final int h1;
    public final GradientDrawable i1;
    public final acc j1;
    public int k1;

    public mbc(Context context, e eVar, acc accVar, rtb rtbVar) {
        super(1, rtbVar, context, true);
        this.h1 = ol.M(12.0f);
        this.i1 = new GradientDrawable();
        lbc lbcVar = new lbc(this, context);
        lbcVar.addView(accVar, sye.c(-1.0f, -1));
        this.b = lbcVar;
        this.j1 = accVar;
        accVar.setParentFragment(eVar);
        accVar.setOnScrollListener(new jbc(this));
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        acc accVar = this.j1;
        Objects.requireNonNull(accVar);
        r10 r10Var = new r10(accVar, (byte) 24);
        pbc pbcVar = accVar.h;
        arrayList.add(new wub(pbcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.O5));
        arrayList.add(new wub(pbcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Q5));
        zbc zbcVar = accVar.s;
        qbc qbcVar = accVar.n;
        zbcVar.getClass();
        hb4.a(arrayList, r10Var);
        arrayList.add(new wub(qbcVar, 4, new Class[]{eb4.class}, new String[]{"delButton"}, (Drawable[]) null, (vub) null, wtb.Ii));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.Ei));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.Hi));
        tab tabVar = accVar.w;
        tabVar.getClass();
        hb4.a(arrayList, r10Var);
        int i = wtb.Lf;
        arrayList.add(new wub(qbcVar, 4, new Class[]{n9b.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(qbcVar, 4, new Class[]{n9b.class}, new String[]{"urlTextView"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(qbcVar, 8, new Class[]{n9b.class}, new String[]{"buttonView"}, (Drawable[]) null, (vub) null, wtb.Nf));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.Mf));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i));
        ImageView imageView = tabVar.M;
        int i2 = wtb.Df;
        arrayList.add(new wub(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(tabVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(accVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.V5));
        arrayList.add(new wub(accVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        acc accVar = this.j1;
        ds7 f = ds7.f(accVar.a);
        f.n(accVar, ds7.x0);
        f.n(accVar, ds7.z0);
        ds7.e().k(ds7.k1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        ds7.e().k(ds7.j1, 2);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.zj));
        hashSet.add(Integer.valueOf(wtb.h5));
    }

    @Override
    public final boolean z() {
        return false;
    }
}
