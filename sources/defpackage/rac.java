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
public class rac extends yx0 {
    public final int h1;
    public final GradientDrawable i1;
    public final fbc j1;
    public int k1;

    public rac(Context context, e eVar, fbc fbcVar, ysb ysbVar) {
        super(1, ysbVar, context, true);
        this.h1 = gl.M(12.0f);
        this.i1 = new GradientDrawable();
        qac qacVar = new qac(this, context);
        qacVar.addView(fbcVar, uxe.c(-1.0f, -1));
        this.b = qacVar;
        this.j1 = fbcVar;
        fbcVar.setParentFragment(eVar);
        fbcVar.setOnScrollListener(new oac(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        fbc fbcVar = this.j1;
        Objects.requireNonNull(fbcVar);
        e10 e10Var = new e10(fbcVar, (byte) 24);
        uac uacVar = fbcVar.h;
        arrayList.add(new cub(uacVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.O5));
        arrayList.add(new cub(uacVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Q5));
        ebc ebcVar = fbcVar.s;
        vac vacVar = fbcVar.n;
        ebcVar.getClass();
        oa4.a(arrayList, e10Var);
        arrayList.add(new cub(vacVar, 4, new Class[]{la4.class}, new String[]{"delButton"}, (Drawable[]) null, (bub) null, ctb.Ii));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, ctb.Ei));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, ctb.Hi));
        aab aabVar = fbcVar.w;
        aabVar.getClass();
        oa4.a(arrayList, e10Var);
        int i = ctb.Lf;
        arrayList.add(new cub(vacVar, 4, new Class[]{u8b.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(vacVar, 4, new Class[]{u8b.class}, new String[]{"urlTextView"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(vacVar, 8, new Class[]{u8b.class}, new String[]{"buttonView"}, (Drawable[]) null, (bub) null, ctb.Nf));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, ctb.Mf));
        arrayList.add(new cub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i));
        ImageView imageView = aabVar.M;
        int i2 = ctb.Df;
        arrayList.add(new cub(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(aabVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(fbcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.V5));
        arrayList.add(new cub(fbcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        fbc fbcVar = this.j1;
        nr7 f = nr7.f(fbcVar.a);
        f.n(fbcVar, nr7.x0);
        f.n(fbcVar, nr7.z0);
        nr7.e().k(nr7.k1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        nr7.e().k(nr7.j1, 2);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.zj));
        hashSet.add(Integer.valueOf(ctb.h5));
    }
}
