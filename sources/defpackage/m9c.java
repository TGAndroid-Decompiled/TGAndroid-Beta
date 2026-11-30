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
public class m9c extends nx0 {
    public final int l1;
    public final GradientDrawable m1;
    public final aac n1;
    public int o1;

    public m9c(Context context, e eVar, aac aacVar, trb trbVar) {
        super(1, trbVar, context, true);
        this.l1 = hl.M(12.0f);
        this.m1 = new GradientDrawable();
        l9c l9cVar = new l9c(this, context);
        l9cVar.addView(aacVar, rwe.c(-1.0f, -1));
        this.b = l9cVar;
        this.n1 = aacVar;
        aacVar.setParentFragment(eVar);
        aacVar.setOnScrollListener(new j9c(this));
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final ArrayList S() {
        ArrayList arrayList = new ArrayList();
        aac aacVar = this.n1;
        Objects.requireNonNull(aacVar);
        t00 t00Var = new t00(aacVar, (byte) 24);
        p9c p9cVar = aacVar.h;
        arrayList.add(new xsb(p9cVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.O5));
        arrayList.add(new xsb(p9cVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Q5));
        z9c z9cVar = aacVar.s;
        q9c q9cVar = aacVar.n;
        z9cVar.getClass();
        s94.a(arrayList, t00Var);
        arrayList.add(new xsb(q9cVar, 4, new Class[]{p94.class}, new String[]{"delButton"}, (Drawable[]) null, (wsb) null, xrb.Ii));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.Ei));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.Hi));
        w8b w8bVar = aacVar.w;
        w8bVar.getClass();
        s94.a(arrayList, t00Var);
        int i = xrb.Lf;
        arrayList.add(new xsb(q9cVar, 4, new Class[]{p7b.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(q9cVar, 4, new Class[]{p7b.class}, new String[]{"urlTextView"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(q9cVar, 8, new Class[]{p7b.class}, new String[]{"buttonView"}, (Drawable[]) null, (wsb) null, xrb.Nf));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.Mf));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i));
        ImageView imageView = w8bVar.M;
        int i2 = xrb.Df;
        arrayList.add(new xsb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(w8bVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(aacVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.V5));
        arrayList.add(new xsb(aacVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        aac aacVar = this.n1;
        lq7 f = lq7.f(aacVar.a);
        f.n(aacVar, lq7.x0);
        f.n(aacVar, lq7.z0);
        lq7.e().k(lq7.k1, 2);
    }

    @Override
    public final void s0(boolean z) {
        this.r0 = true;
    }

    @Override
    public final void show() {
        super.show();
        lq7.e().k(lq7.j1, 2);
    }

    @Override
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.zj));
        hashSet.add(Integer.valueOf(xrb.h5));
    }
}
