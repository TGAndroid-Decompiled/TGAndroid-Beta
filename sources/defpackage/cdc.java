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
public class cdc extends ly0 {
    public final int h1;
    public final GradientDrawable i1;
    public final qdc j1;
    public int k1;

    public cdc(Context context, e eVar, qdc qdcVar, hvb hvbVar) {
        super(1, hvbVar, context, true);
        this.h1 = pl.M(12.0f);
        this.i1 = new GradientDrawable();
        bdc bdcVar = new bdc(this, context);
        bdcVar.addView(qdcVar, j0f.c(-1.0f, -1));
        this.b = bdcVar;
        this.j1 = qdcVar;
        qdcVar.setParentFragment(eVar);
        qdcVar.setOnScrollListener(new zcc(this));
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        qdc qdcVar = this.j1;
        Objects.requireNonNull(qdcVar);
        s10 s10Var = new s10(qdcVar, (byte) 24);
        fdc fdcVar = qdcVar.h;
        arrayList.add(new lwb(fdcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.O5));
        arrayList.add(new lwb(fdcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Q5));
        pdc pdcVar = qdcVar.s;
        gdc gdcVar = qdcVar.n;
        pdcVar.getClass();
        hb4.a(arrayList, s10Var);
        arrayList.add(new lwb(gdcVar, 4, new Class[]{eb4.class}, new String[]{"delButton"}, (Drawable[]) null, (kwb) null, lvb.Ii));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, lvb.Ei));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, lvb.Hi));
        gcb gcbVar = qdcVar.w;
        gcbVar.getClass();
        hb4.a(arrayList, s10Var);
        int i = lvb.Lf;
        arrayList.add(new lwb(gdcVar, 4, new Class[]{bbb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(gdcVar, 4, new Class[]{bbb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(gdcVar, 8, new Class[]{bbb.class}, new String[]{"buttonView"}, (Drawable[]) null, (kwb) null, lvb.Nf));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, lvb.Mf));
        arrayList.add(new lwb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i));
        ImageView imageView = gcbVar.M;
        int i2 = lvb.Df;
        arrayList.add(new lwb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(gcbVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(qdcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.V5));
        arrayList.add(new lwb(qdcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        qdc qdcVar = this.j1;
        rt7 f = rt7.f(qdcVar.a);
        f.n(qdcVar, rt7.z0);
        f.n(qdcVar, rt7.B0);
        rt7.e().k(rt7.m1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        rt7.e().k(rt7.l1, 2);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.zj));
        hashSet.add(Integer.valueOf(lvb.h5));
    }

    @Override
    public final boolean z() {
        return false;
    }
}
