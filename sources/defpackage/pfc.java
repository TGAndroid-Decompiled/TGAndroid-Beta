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
public class pfc extends vy0 {
    public final int h1;
    public final GradientDrawable i1;
    public final dgc j1;
    public int k1;

    public pfc(Context context, e eVar, dgc dgcVar, rxb rxbVar) {
        super(1, rxbVar, context, true);
        this.h1 = bm.M(12.0f);
        this.i1 = new GradientDrawable();
        ofc ofcVar = new ofc(this, context);
        ofcVar.addView(dgcVar, x2f.c(-1.0f, -1));
        this.b = ofcVar;
        this.j1 = dgcVar;
        dgcVar.setParentFragment(eVar);
        dgcVar.setOnScrollListener(new mfc(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        dgc dgcVar = this.j1;
        Objects.requireNonNull(dgcVar);
        b20 b20Var = new b20(dgcVar, (byte) 24);
        sfc sfcVar = dgcVar.h;
        arrayList.add(new zyb(sfcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.I5));
        arrayList.add(new zyb(sfcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.K5));
        cgc cgcVar = dgcVar.s;
        tfc tfcVar = dgcVar.n;
        cgcVar.getClass();
        cc4.a(arrayList, b20Var);
        arrayList.add(new zyb(tfcVar, 4, new Class[]{zb4.class}, new String[]{"delButton"}, (Drawable[]) null, (yyb) null, vxb.Ai));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, vxb.wi));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, vxb.zi));
        teb tebVar = dgcVar.w;
        tebVar.getClass();
        cc4.a(arrayList, b20Var);
        int i = vxb.Ff;
        arrayList.add(new zyb(tfcVar, 4, new Class[]{odb.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(tfcVar, 4, new Class[]{odb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(tfcVar, 8, new Class[]{odb.class}, new String[]{"buttonView"}, (Drawable[]) null, (yyb) null, vxb.Hf));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, vxb.Gf));
        arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i));
        ImageView imageView = tebVar.M;
        int i2 = vxb.xf;
        arrayList.add(new zyb(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(tebVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(dgcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.P5));
        arrayList.add(new zyb(dgcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.b5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        dgc dgcVar = this.j1;
        ov7 f = ov7.f(dgcVar.a);
        f.n(dgcVar, ov7.z0);
        f.n(dgcVar, ov7.B0);
        ov7.e().k(ov7.m1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        ov7.e().k(ov7.l1, 2);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.rj));
        hashSet.add(Integer.valueOf(vxb.b5));
    }
}
