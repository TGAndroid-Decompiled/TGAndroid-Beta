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
public class hdc extends qy0 {
    public final int h1;
    public final GradientDrawable i1;
    public final vdc j1;
    public int k1;

    public hdc(Context context, e eVar, vdc vdcVar, nvb nvbVar) {
        super(1, nvbVar, context, true);
        this.h1 = ul.M(12.0f);
        this.i1 = new GradientDrawable();
        gdc gdcVar = new gdc(this, context);
        gdcVar.addView(vdcVar, n0f.c(-1.0f, -1));
        this.b = gdcVar;
        this.j1 = vdcVar;
        vdcVar.setParentFragment(eVar);
        vdcVar.setOnScrollListener(new edc(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        vdc vdcVar = this.j1;
        Objects.requireNonNull(vdcVar);
        x10 x10Var = new x10(vdcVar, (byte) 24);
        kdc kdcVar = vdcVar.h;
        arrayList.add(new swb(kdcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.O5));
        arrayList.add(new swb(kdcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Q5));
        udc udcVar = vdcVar.s;
        ldc ldcVar = vdcVar.n;
        udcVar.getClass();
        lb4.a(arrayList, x10Var);
        arrayList.add(new swb(ldcVar, 4, new Class[]{ib4.class}, new String[]{"delButton"}, (Drawable[]) null, (rwb) null, svb.Gi));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.Ci));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.Fi));
        pcb pcbVar = vdcVar.w;
        pcbVar.getClass();
        lb4.a(arrayList, x10Var);
        int i = svb.Lf;
        arrayList.add(new swb(ldcVar, 4, new Class[]{kbb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(ldcVar, 4, new Class[]{kbb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(ldcVar, 8, new Class[]{kbb.class}, new String[]{"buttonView"}, (Drawable[]) null, (rwb) null, svb.Nf));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.Mf));
        arrayList.add(new swb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i));
        ImageView imageView = pcbVar.M;
        int i2 = svb.Df;
        arrayList.add(new swb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(pcbVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(vdcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.V5));
        arrayList.add(new swb(vdcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        vdc vdcVar = this.j1;
        yt7 f = yt7.f(vdcVar.a);
        f.n(vdcVar, yt7.z0);
        f.n(vdcVar, yt7.B0);
        yt7.e().k(yt7.m1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        yt7.e().k(yt7.l1, 2);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.xj));
        hashSet.add(Integer.valueOf(svb.h5));
    }
}
