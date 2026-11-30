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
public class f8c extends nx0 {
    public final int l1;
    public final GradientDrawable m1;
    public final t8c n1;
    public int o1;

    public f8c(Context context, e eVar, t8c t8cVar, kqb kqbVar) {
        super(1, kqbVar, context, true);
        this.l1 = gl.M(12.0f);
        this.m1 = new GradientDrawable();
        e8c e8cVar = new e8c(this, context);
        e8cVar.addView(t8cVar, que.c(-1.0f, -1));
        this.b = e8cVar;
        this.n1 = t8cVar;
        t8cVar.setParentFragment(eVar);
        t8cVar.setOnScrollListener(new c8c(this));
    }

    @Override
    public final void A(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.zj));
        hashSet.add(Integer.valueOf(pqb.h5));
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final ArrayList S() {
        ArrayList arrayList = new ArrayList();
        t8c t8cVar = this.n1;
        Objects.requireNonNull(t8cVar);
        t00 t00Var = new t00(t8cVar, (byte) 24);
        i8c i8cVar = t8cVar.h;
        arrayList.add(new prb(i8cVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.O5));
        arrayList.add(new prb(i8cVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Q5));
        s8c s8cVar = t8cVar.s;
        j8c j8cVar = t8cVar.n;
        s8cVar.getClass();
        q94.a(arrayList, t00Var);
        arrayList.add(new prb(j8cVar, 4, new Class[]{n94.class}, new String[]{"delButton"}, (Drawable[]) null, (orb) null, pqb.Ii));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.Ei));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.Hi));
        p7b p7bVar = t8cVar.w;
        p7bVar.getClass();
        q94.a(arrayList, t00Var);
        int i = pqb.Lf;
        arrayList.add(new prb(j8cVar, 4, new Class[]{j6b.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(j8cVar, 4, new Class[]{j6b.class}, new String[]{"urlTextView"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(j8cVar, 8, new Class[]{j6b.class}, new String[]{"buttonView"}, (Drawable[]) null, (orb) null, pqb.Nf));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.Mf));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i));
        ImageView imageView = p7bVar.M;
        int i2 = pqb.Df;
        arrayList.add(new prb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(p7bVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(t8cVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.V5));
        arrayList.add(new prb(t8cVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        t8c t8cVar = this.n1;
        ep7 f = ep7.f(t8cVar.a);
        f.n(t8cVar, ep7.x0);
        f.n(t8cVar, ep7.z0);
        ep7.e().k(ep7.k1, 2);
    }

    @Override
    public final void r0(boolean z) {
        this.r0 = true;
    }

    @Override
    public final void show() {
        super.show();
        ep7.e().k(ep7.j1, 2);
    }
}
