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
public class agc extends vy0 {
    public final int h1;
    public final GradientDrawable i1;
    public final ogc j1;
    public int k1;

    public agc(Context context, e eVar, ogc ogcVar, cyb cybVar) {
        super(1, cybVar, context, true);
        this.h1 = bm.M(12.0f);
        this.i1 = new GradientDrawable();
        zfc zfcVar = new zfc(this, context);
        zfcVar.addView(ogcVar, l3f.c(-1.0f, -1));
        this.b = zfcVar;
        this.j1 = ogcVar;
        ogcVar.setParentFragment(eVar);
        ogcVar.setOnScrollListener(new xfc(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        ogc ogcVar = this.j1;
        Objects.requireNonNull(ogcVar);
        b20 b20Var = new b20(ogcVar, (byte) 24);
        dgc dgcVar = ogcVar.h;
        arrayList.add(new kzb(dgcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.I5));
        arrayList.add(new kzb(dgcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.K5));
        ngc ngcVar = ogcVar.s;
        egc egcVar = ogcVar.n;
        ngcVar.getClass();
        fc4.a(arrayList, b20Var);
        arrayList.add(new kzb(egcVar, 4, new Class[]{cc4.class}, new String[]{"delButton"}, (Drawable[]) null, (jzb) null, gyb.Ai));
        arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, gyb.wi));
        arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, gyb.zi));
        afb afbVar = ogcVar.w;
        afbVar.getClass();
        fc4.a(arrayList, b20Var);
        int i = gyb.Ff;
        arrayList.add(new kzb(egcVar, 4, new Class[]{udb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(egcVar, 4, new Class[]{udb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(egcVar, 8, new Class[]{udb.class}, new String[]{"buttonView"}, (Drawable[]) null, (jzb) null, gyb.Hf));
        arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, gyb.Gf));
        arrayList.add(new kzb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i));
        ImageView imageView = afbVar.M;
        int i2 = gyb.xf;
        arrayList.add(new kzb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(afbVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(ogcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.P5));
        arrayList.add(new kzb(ogcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        ogc ogcVar = this.j1;
        uv7 f = uv7.f(ogcVar.a);
        f.n(ogcVar, uv7.z0);
        f.n(ogcVar, uv7.B0);
        uv7.e().k(uv7.m1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        uv7.e().k(uv7.l1, 2);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.rj));
        hashSet.add(Integer.valueOf(gyb.b5));
    }
}
