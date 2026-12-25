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
public class mpc extends h01 {
    public final int k1;
    public final GradientDrawable l1;
    public final aqc m1;
    public int n1;

    public mpc(Context context, e eVar, aqc aqcVar, z6c z6cVar) {
        super(1, z6cVar, context, true);
        this.k1 = cn.M(12.0f);
        this.l1 = new GradientDrawable();
        lpc lpcVar = new lpc(this, context);
        lpcVar.addView(aqcVar, eff.c(-1.0f, -1));
        this.b = lpcVar;
        this.m1 = aqcVar;
        aqcVar.setParentFragment(eVar);
        aqcVar.setOnScrollListener(new jpc(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        aqc aqcVar = this.m1;
        Objects.requireNonNull(aqcVar);
        m30 m30Var = new m30(aqcVar, (byte) 24);
        ppc ppcVar = aqcVar.h;
        arrayList.add(new h8c(ppcVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.I5));
        arrayList.add(new h8c(ppcVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.K5));
        zpc zpcVar = aqcVar.s;
        qpc qpcVar = aqcVar.n;
        zpcVar.getClass();
        ug4.a(arrayList, m30Var);
        arrayList.add(new h8c(qpcVar, 4, new Class[]{rg4.class}, new String[]{"delButton"}, (Drawable[]) null, (g8c) null, d7c.Ai));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.wi));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.zi));
        qnb qnbVar = aqcVar.w;
        qnbVar.getClass();
        ug4.a(arrayList, m30Var);
        int i = d7c.Ff;
        arrayList.add(new h8c(qpcVar, 4, new Class[]{lmb.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(qpcVar, 4, new Class[]{lmb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(qpcVar, 8, new Class[]{lmb.class}, new String[]{"buttonView"}, (Drawable[]) null, (g8c) null, d7c.Hf));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.Gf));
        arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i));
        ImageView imageView = qnbVar.P;
        int i2 = d7c.xf;
        arrayList.add(new h8c(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(qnbVar.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(aqcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.P5));
        arrayList.add(new h8c(aqcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        aqc aqcVar = this.m1;
        v28 f = v28.f(aqcVar.a);
        f.n(aqcVar, v28.z0);
        f.n(aqcVar, v28.B0);
        v28.e().k(v28.m1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.s0 = true;
    }

    @Override
    public final void show() {
        super.show();
        v28.e().k(v28.l1, 2);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.rj));
        hashSet.add(Integer.valueOf(d7c.b5));
    }
}
