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
public class o4f extends dz0 {
    public final int k1;
    public final GradientDrawable l1;
    public final y4f m1;
    public int n1;

    public o4f(Context context, e eVar, y4f y4fVar, ule uleVar) {
        super(1, uleVar, context, true);
        this.k1 = nm.M(12.0f);
        this.l1 = new GradientDrawable();
        n4f n4fVar = new n4f(this, context);
        n4fVar.addView(y4fVar, euh.c(-1.0f, -1));
        this.b = n4fVar;
        this.m1 = y4fVar;
        y4fVar.setParentFragment(eVar);
        y4fVar.setOnScrollListener(new l4f(this));
    }

    @Override
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        y4f y4fVar = this.m1;
        Objects.requireNonNull(y4fVar);
        v20 v20Var = new v20(y4fVar, (byte) 24);
        q4f q4fVar = y4fVar.h;
        arrayList.add(new cne(q4fVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.I5));
        arrayList.add(new cne(q4fVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.K5));
        x4f x4fVar = y4fVar.s;
        qx qxVar = y4fVar.n;
        x4fVar.getClass();
        yc4.a(arrayList, v20Var);
        arrayList.add(new cne(qxVar, 4, new Class[]{wc4.class}, new String[]{"delButton"}, (Drawable[]) null, (bne) null, yle.Ai));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.wi));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.zi));
        seb sebVar = y4fVar.w;
        sebVar.getClass();
        yc4.a(arrayList, v20Var);
        int i = yle.Ff;
        arrayList.add(new cne(qxVar, 4, new Class[]{odb.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(qxVar, 4, new Class[]{odb.class}, new String[]{"urlTextView"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(qxVar, 8, new Class[]{odb.class}, new String[]{"buttonView"}, (Drawable[]) null, (bne) null, yle.Hf));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.Gf));
        arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, i));
        ImageView imageView = sebVar.P;
        int i2 = yle.xf;
        arrayList.add(new cne(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(sebVar.Q, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(y4fVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.P5));
        arrayList.add(new cne(y4fVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        y4f y4fVar = this.m1;
        ex7 f = ex7.f(y4fVar.a);
        f.n(y4fVar, ex7.z0);
        f.n(y4fVar, ex7.B0);
        ex7.e().k(ex7.m1, 2);
    }

    @Override
    public final void o0(boolean z) {
        this.s0 = true;
    }

    @Override
    public final void show() {
        super.show();
        ex7.e().k(ex7.l1, 2);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.rj));
        hashSet.add(Integer.valueOf(yle.b5));
    }

    @Override
    public final boolean z() {
        return false;
    }
}
