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
public class oac extends yx0 {
    public final int h1;
    public final GradientDrawable i1;
    public final cbc j1;
    public int k1;

    public oac(Context context, e eVar, cbc cbcVar, vsb vsbVar) {
        super(1, vsbVar, context, true);
        this.h1 = gl.M(12.0f);
        this.i1 = new GradientDrawable();
        nac nacVar = new nac(this, context);
        nacVar.addView(cbcVar, rxe.c(-1.0f, -1));
        this.b = nacVar;
        this.j1 = cbcVar;
        cbcVar.setParentFragment(eVar);
        cbcVar.setOnScrollListener(new lac(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        cbc cbcVar = this.j1;
        Objects.requireNonNull(cbcVar);
        e10 e10Var = new e10(cbcVar, (byte) 24);
        rac racVar = cbcVar.h;
        arrayList.add(new ztb(racVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.O5));
        arrayList.add(new ztb(racVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.Q5));
        bbc bbcVar = cbcVar.s;
        sac sacVar = cbcVar.n;
        bbcVar.getClass();
        na4.a(arrayList, e10Var);
        arrayList.add(new ztb(sacVar, 4, new Class[]{ka4.class}, new String[]{"delButton"}, (Drawable[]) null, (ytb) null, zsb.Ii));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, zsb.Ei));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, zsb.Hi));
        x9b x9bVar = cbcVar.w;
        x9bVar.getClass();
        na4.a(arrayList, e10Var);
        int i = zsb.Lf;
        arrayList.add(new ztb(sacVar, 4, new Class[]{r8b.class}, new String[]{"textView"}, (Drawable[]) null, (ytb) null, i));
        arrayList.add(new ztb(sacVar, 4, new Class[]{r8b.class}, new String[]{"urlTextView"}, (Drawable[]) null, (ytb) null, i));
        arrayList.add(new ztb(sacVar, 8, new Class[]{r8b.class}, new String[]{"buttonView"}, (Drawable[]) null, (ytb) null, zsb.Nf));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, zsb.Mf));
        arrayList.add(new ztb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i));
        ImageView imageView = x9bVar.M;
        int i2 = zsb.Df;
        arrayList.add(new ztb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i2));
        arrayList.add(new ztb(x9bVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, i2));
        arrayList.add(new ztb(cbcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.V5));
        arrayList.add(new ztb(cbcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        cbc cbcVar = this.j1;
        kr7 f = kr7.f(cbcVar.a);
        f.n(cbcVar, kr7.x0);
        f.n(cbcVar, kr7.z0);
        kr7.e().k(kr7.k1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        kr7.e().k(kr7.j1, 2);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.zj));
        hashSet.add(Integer.valueOf(zsb.h5));
    }
}
