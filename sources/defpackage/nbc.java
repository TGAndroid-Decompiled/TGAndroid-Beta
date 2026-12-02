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
public class nbc extends ky0 {
    public final int h1;
    public final GradientDrawable i1;
    public final bcc j1;
    public int k1;

    public nbc(Context context, e eVar, bcc bccVar, stb stbVar) {
        super(1, stbVar, context, true);
        this.h1 = ol.M(12.0f);
        this.i1 = new GradientDrawable();
        mbc mbcVar = new mbc(this, context);
        mbcVar.addView(bccVar, tye.c(-1.0f, -1));
        this.b = mbcVar;
        this.j1 = bccVar;
        bccVar.setParentFragment(eVar);
        bccVar.setOnScrollListener(new kbc(this));
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        bcc bccVar = this.j1;
        Objects.requireNonNull(bccVar);
        r10 r10Var = new r10(bccVar, (byte) 24);
        qbc qbcVar = bccVar.h;
        arrayList.add(new xub(qbcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.O5));
        arrayList.add(new xub(qbcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.Q5));
        acc accVar = bccVar.s;
        rbc rbcVar = bccVar.n;
        accVar.getClass();
        ib4.a(arrayList, r10Var);
        arrayList.add(new xub(rbcVar, 4, new Class[]{fb4.class}, new String[]{"delButton"}, (Drawable[]) null, (wub) null, xtb.Ii));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, xtb.Ei));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, xtb.Hi));
        uab uabVar = bccVar.w;
        uabVar.getClass();
        ib4.a(arrayList, r10Var);
        int i = xtb.Lf;
        arrayList.add(new xub(rbcVar, 4, new Class[]{o9b.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(rbcVar, 4, new Class[]{o9b.class}, new String[]{"urlTextView"}, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(rbcVar, 8, new Class[]{o9b.class}, new String[]{"buttonView"}, (Drawable[]) null, (wub) null, xtb.Nf));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, xtb.Mf));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i));
        ImageView imageView = uabVar.M;
        int i2 = xtb.Df;
        arrayList.add(new xub(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(uabVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(bccVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.V5));
        arrayList.add(new xub(bccVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        bcc bccVar = this.j1;
        es7 f = es7.f(bccVar.a);
        f.n(bccVar, es7.x0);
        f.n(bccVar, es7.z0);
        es7.e().k(es7.k1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        es7.e().k(es7.j1, 2);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.zj));
        hashSet.add(Integer.valueOf(xtb.h5));
    }

    @Override
    public final boolean z() {
        return false;
    }
}
