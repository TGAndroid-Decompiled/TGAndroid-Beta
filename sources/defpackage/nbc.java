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
public class nbc extends ly0 {
    public final int h1;
    public final GradientDrawable i1;
    public final bcc j1;
    public int k1;

    public nbc(Context context, e eVar, bcc bccVar, stb stbVar) {
        super(1, stbVar, context, true);
        this.h1 = pl.M(12.0f);
        this.i1 = new GradientDrawable();
        mbc mbcVar = new mbc(this, context);
        mbcVar.addView(bccVar, sye.c(-1.0f, -1));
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
        s10 s10Var = new s10(bccVar, (byte) 24);
        qbc qbcVar = bccVar.h;
        arrayList.add(new wub(qbcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.O5));
        arrayList.add(new wub(qbcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Q5));
        acc accVar = bccVar.s;
        rbc rbcVar = bccVar.n;
        accVar.getClass();
        ib4.a(arrayList, s10Var);
        arrayList.add(new wub(rbcVar, 4, new Class[]{fb4.class}, new String[]{"delButton"}, (Drawable[]) null, (vub) null, wtb.Ii));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, wtb.Ei));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, wtb.Hi));
        uab uabVar = bccVar.w;
        uabVar.getClass();
        ib4.a(arrayList, s10Var);
        int i = wtb.Lf;
        arrayList.add(new wub(rbcVar, 4, new Class[]{o9b.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(rbcVar, 4, new Class[]{o9b.class}, new String[]{"urlTextView"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(rbcVar, 8, new Class[]{o9b.class}, new String[]{"buttonView"}, (Drawable[]) null, (vub) null, wtb.Nf));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, wtb.Mf));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i));
        ImageView imageView = uabVar.M;
        int i2 = wtb.Df;
        arrayList.add(new wub(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(uabVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(bccVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.V5));
        arrayList.add(new wub(bccVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h5));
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
        hashSet.add(Integer.valueOf(wtb.zj));
        hashSet.add(Integer.valueOf(wtb.h5));
    }

    @Override
    public final boolean z() {
        return false;
    }
}
