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
public class vqc extends i01 {
    public final int k1;
    public final GradientDrawable l1;
    public final jrc m1;
    public int n1;

    public vqc(Context context, e eVar, jrc jrcVar, h8c h8cVar) {
        super(1, h8cVar, context, true);
        this.k1 = cn.M(12.0f);
        this.l1 = new GradientDrawable();
        uqc uqcVar = new uqc(this, context);
        uqcVar.addView(jrcVar, mgf.c(-1.0f, -1));
        this.b = uqcVar;
        this.m1 = jrcVar;
        jrcVar.setParentFragment(eVar);
        jrcVar.setOnScrollListener(new sqc(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        jrc jrcVar = this.m1;
        Objects.requireNonNull(jrcVar);
        m30 m30Var = new m30(jrcVar, (byte) 24);
        yqc yqcVar = jrcVar.h;
        arrayList.add(new p9c(yqcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.I5));
        arrayList.add(new p9c(yqcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.K5));
        irc ircVar = jrcVar.s;
        zqc zqcVar = jrcVar.n;
        ircVar.getClass();
        wg4.a(arrayList, m30Var);
        arrayList.add(new p9c(zqcVar, 4, new Class[]{tg4.class}, new String[]{"delButton"}, (Drawable[]) null, (o9c) null, l8c.Ai));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.wi));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.zi));
        pob pobVar = jrcVar.w;
        pobVar.getClass();
        wg4.a(arrayList, m30Var);
        int i = l8c.Ff;
        arrayList.add(new p9c(zqcVar, 4, new Class[]{knb.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(zqcVar, 4, new Class[]{knb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(zqcVar, 8, new Class[]{knb.class}, new String[]{"buttonView"}, (Drawable[]) null, (o9c) null, l8c.Hf));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.Gf));
        arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i));
        ImageView imageView = pobVar.P;
        int i2 = l8c.xf;
        arrayList.add(new p9c(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(pobVar.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(jrcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.P5));
        arrayList.add(new p9c(jrcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        jrc jrcVar = this.m1;
        j38 f = j38.f(jrcVar.a);
        f.n(jrcVar, j38.z0);
        f.n(jrcVar, j38.B0);
        j38.e().k(j38.m1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.s0 = true;
    }

    @Override
    public final void show() {
        super.show();
        j38.e().k(j38.l1, 2);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.rj));
        hashSet.add(Integer.valueOf(l8c.b5));
    }
}
