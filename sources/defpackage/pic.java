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
public class pic extends ry0 {
    public final int h1;
    public final GradientDrawable i1;
    public final djc j1;
    public int k1;

    public pic(Context context, e eVar, djc djcVar, k0c k0cVar) {
        super(1, k0cVar, context, true);
        this.h1 = bm.M(12.0f);
        this.i1 = new GradientDrawable();
        oic oicVar = new oic(this, context);
        oicVar.addView(djcVar, n6f.c(-1.0f, -1));
        this.b = oicVar;
        this.j1 = djcVar;
        djcVar.setParentFragment(eVar);
        djcVar.setOnScrollListener(new mic(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        djc djcVar = this.j1;
        Objects.requireNonNull(djcVar);
        b20 b20Var = new b20(djcVar, (byte) 24);
        sic sicVar = djcVar.h;
        arrayList.add(new t1c(sicVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.I5));
        arrayList.add(new t1c(sicVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.K5));
        cjc cjcVar = djcVar.s;
        tic ticVar = djcVar.n;
        cjcVar.getClass();
        cc4.a(arrayList, b20Var);
        arrayList.add(new t1c(ticVar, 4, new Class[]{zb4.class}, new String[]{"delButton"}, (Drawable[]) null, (s1c) null, p0c.Ai));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.wi));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.zi));
        ugb ugbVar = djcVar.w;
        ugbVar.getClass();
        cc4.a(arrayList, b20Var);
        int i = p0c.Ff;
        arrayList.add(new t1c(ticVar, 4, new Class[]{pfb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(ticVar, 4, new Class[]{pfb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(ticVar, 8, new Class[]{pfb.class}, new String[]{"buttonView"}, (Drawable[]) null, (s1c) null, p0c.Hf));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.Gf));
        arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i));
        ImageView imageView = ugbVar.M;
        int i2 = p0c.xf;
        arrayList.add(new t1c(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(ugbVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(djcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.P5));
        arrayList.add(new t1c(djcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        djc djcVar = this.j1;
        xw7 f = xw7.f(djcVar.a);
        f.n(djcVar, xw7.z0);
        f.n(djcVar, xw7.B0);
        xw7.e().k(xw7.m1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        xw7.e().k(xw7.l1, 2);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.rj));
        hashSet.add(Integer.valueOf(p0c.b5));
    }
}
