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
public class uac extends yx0 {
    public final int h1;
    public final GradientDrawable i1;
    public final ibc j1;
    public int k1;

    public uac(Context context, e eVar, ibc ibcVar, atb atbVar) {
        super(1, atbVar, context, true);
        this.h1 = gl.M(12.0f);
        this.i1 = new GradientDrawable();
        tac tacVar = new tac(this, context);
        tacVar.addView(ibcVar, vxe.c(-1.0f, -1));
        this.b = tacVar;
        this.j1 = ibcVar;
        ibcVar.setParentFragment(eVar);
        ibcVar.setOnScrollListener(new rac(this));
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        ibc ibcVar = this.j1;
        Objects.requireNonNull(ibcVar);
        e10 e10Var = new e10(ibcVar, (byte) 24);
        xac xacVar = ibcVar.h;
        arrayList.add(new eub(xacVar.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.O5));
        arrayList.add(new eub(xacVar.b, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Q5));
        hbc hbcVar = ibcVar.s;
        yac yacVar = ibcVar.n;
        hbcVar.getClass();
        na4.a(arrayList, e10Var);
        arrayList.add(new eub(yacVar, 4, new Class[]{ka4.class}, new String[]{"delButton"}, (Drawable[]) null, (dub) null, etb.Ii));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, etb.Ei));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, etb.Hi));
        bab babVar = ibcVar.w;
        babVar.getClass();
        na4.a(arrayList, e10Var);
        int i = etb.Lf;
        arrayList.add(new eub(yacVar, 4, new Class[]{v8b.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(yacVar, 4, new Class[]{v8b.class}, new String[]{"urlTextView"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(yacVar, 8, new Class[]{v8b.class}, new String[]{"buttonView"}, (Drawable[]) null, (dub) null, etb.Nf));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, etb.Mf));
        arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i));
        ImageView imageView = babVar.M;
        int i2 = etb.Df;
        arrayList.add(new eub(imageView, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(babVar.N, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(ibcVar.f, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.V5));
        arrayList.add(new eub(ibcVar.x, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h5));
        return arrayList;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        ibc ibcVar = this.j1;
        or7 f = or7.f(ibcVar.a);
        f.n(ibcVar, or7.x0);
        f.n(ibcVar, or7.z0);
        or7.e().k(or7.k1, 2);
    }

    @Override
    public final void n0(boolean z) {
        this.p0 = true;
    }

    @Override
    public final void show() {
        super.show();
        or7.e().k(or7.j1, 2);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.zj));
        hashSet.add(Integer.valueOf(etb.h5));
    }
}
