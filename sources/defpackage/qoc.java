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
public class qoc extends jz0 {
    public final int k1;
    public final GradientDrawable l1;
    public final epc m1;
    public int n1;

    public qoc(Context context, e eVar, epc epcVar, f6c f6cVar) {
        super(1, f6cVar, context, true);
        this.k1 = cm.M(12.0f);
        this.l1 = new GradientDrawable();
        poc pocVar = new poc(this, context);
        pocVar.addView(epcVar, zdf.c(-1.0f, -1));
        this.b = pocVar;
        this.m1 = epcVar;
        epcVar.setParentFragment(eVar);
        epcVar.setOnScrollListener(new moc(this));
    }

    @Override
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        epc epcVar = this.m1;
        Objects.requireNonNull(epcVar);
        l20 l20Var = new l20(epcVar, (byte) 24);
        toc tocVar = epcVar.h;
        arrayList.add(new o7c(tocVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.I5));
        arrayList.add(new o7c(tocVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.K5));
        dpc dpcVar = epcVar.s;
        uoc uocVar = epcVar.n;
        dpcVar.getClass();
        sf4.a(arrayList, l20Var);
        arrayList.add(new o7c(uocVar, 4, new Class[]{pf4.class}, new String[]{"delButton"}, (Drawable[]) null, (n7c) null, j6c.Ai));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.wi));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.zi));
        smb smbVar = epcVar.w;
        smbVar.getClass();
        sf4.a(arrayList, l20Var);
        int i = j6c.Ff;
        arrayList.add(new o7c(uocVar, 4, new Class[]{mlb.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(uocVar, 4, new Class[]{mlb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(uocVar, 8, new Class[]{mlb.class}, new String[]{"buttonView"}, (Drawable[]) null, (n7c) null, j6c.Hf));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.Gf));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, i));
        ImageView imageView = smbVar.P;
        int i2 = j6c.xf;
        arrayList.add(new o7c(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(smbVar.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(epcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.P5));
        arrayList.add(new o7c(epcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        epc epcVar = this.m1;
        v18 f = v18.f(epcVar.a);
        f.n(epcVar, v18.z0);
        f.n(epcVar, v18.B0);
        v18.e().k(v18.m1, 2);
    }

    @Override
    public final void m0(boolean z) {
        this.s0 = true;
    }

    @Override
    public final void show() {
        super.show();
        v18.e().k(v18.l1, 2);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.rj));
        hashSet.add(Integer.valueOf(j6c.b5));
    }

    @Override
    public final boolean z() {
        return false;
    }
}
