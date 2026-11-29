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
public class p8c extends my0 {
    public final int l1;
    public final GradientDrawable m1;
    public final e9c n1;
    public int o1;

    public p8c(Context context, e eVar, e9c e9cVar, wqb wqbVar) {
        super(1, wqbVar, context, true);
        this.l1 = hm.L(12.0f);
        this.m1 = new GradientDrawable();
        o8c o8cVar = new o8c(this, context);
        o8cVar.addView(e9cVar, dve.c(-1.0f, -1));
        this.b = o8cVar;
        this.n1 = e9cVar;
        e9cVar.setParentFragment(eVar);
        e9cVar.setOnScrollListener(new m8c(this));
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final ArrayList S() {
        ArrayList arrayList = new ArrayList();
        e9c e9cVar = this.n1;
        Objects.requireNonNull(e9cVar);
        t10 t10Var = new t10(e9cVar, (byte) 24);
        s8c s8cVar = e9cVar.h;
        arrayList.add(new csb(s8cVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.O5));
        arrayList.add(new csb(s8cVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Q5));
        d9c d9cVar = e9cVar.s;
        t8c t8cVar = e9cVar.n;
        d9cVar.getClass();
        ka4.a(arrayList, t10Var);
        arrayList.add(new csb(t8cVar, 4, new Class[]{ha4.class}, new String[]{"delButton"}, (Drawable[]) null, (bsb) null, brb.Ii));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.Ei));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.Hi));
        w7b w7bVar = e9cVar.w;
        w7bVar.getClass();
        ka4.a(arrayList, t10Var);
        int i = brb.Lf;
        arrayList.add(new csb(t8cVar, 4, new Class[]{q6b.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(t8cVar, 4, new Class[]{q6b.class}, new String[]{"urlTextView"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(t8cVar, 8, new Class[]{q6b.class}, new String[]{"buttonView"}, (Drawable[]) null, (bsb) null, brb.Nf));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.Mf));
        arrayList.add(new csb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i));
        ImageView imageView = w7bVar.M;
        int i2 = brb.Df;
        arrayList.add(new csb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(w7bVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(e9cVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.V5));
        arrayList.add(new csb(e9cVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        e9c e9cVar = this.n1;
        op7 f = op7.f(e9cVar.a);
        f.n(e9cVar, op7.x0);
        f.n(e9cVar, op7.z0);
        op7.e().k(op7.k1, 2);
    }

    @Override
    public final void s0(boolean z) {
        this.r0 = true;
    }

    @Override
    public final void show() {
        super.show();
        op7.e().k(op7.j1, 2);
    }

    @Override
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.zj));
        hashSet.add(Integer.valueOf(brb.h5));
    }
}
