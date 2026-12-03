package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.Toast;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class jt implements View.OnClickListener {
    public final byte a;
    public final o b;

    public jt(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override
    public final void onClick(View view) {
        Typeface typeface;
        Typeface create;
        Typeface typeface2;
        Typeface typeface3;
        boolean z;
        byte b = this.a;
        int i = 0;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (oVar.v0[0].e()) {
                    if (oVar.v0[0].getWebView() != null) {
                        oVar.v0[0].getWebView().findNext(false);
                        return;
                    }
                    return;
                }
                oVar.U(oVar.H - 1);
                return;
            case 1:
                if (oVar.v0[0].e()) {
                    if (oVar.v0[0].getWebView() != null) {
                        oVar.v0[0].getWebView().findNext(true);
                        return;
                    }
                    return;
                }
                oVar.U(oVar.H + 1);
                return;
            case 2:
                ju juVar = oVar.i0;
                if (juVar.U) {
                    juVar.h(false);
                    return;
                } else if (juVar.a0) {
                    juVar.k(false);
                    return;
                } else {
                    if (oVar.G()) {
                        m mVar = oVar.v0[0];
                        if (mVar.s) {
                            if (mVar.e() && mVar.getWebView() != null) {
                                mVar.getWebView().goBack();
                                return;
                            }
                            return;
                        }
                    }
                    if (oVar.e0.size() > 1) {
                        oVar.D();
                        return;
                    }
                    fx fxVar = oVar.L;
                    if (fxVar != null) {
                        fxVar.a(false);
                        return;
                    } else {
                        oVar.l(true, true);
                        return;
                    }
                }
            case 3:
                fx fxVar2 = oVar.L;
                if (fxVar2 != null) {
                    fxVar2.a(true);
                    return;
                }
                return;
            case 4:
                int intValue = ((Integer) view.getTag()).intValue();
                oVar.a = intValue;
                for (int i2 = 0; i2 < 2; i2++) {
                    hd hdVar = oVar.U0[i2];
                    if (i2 == intValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((RadioButton) hdVar.b).a(z, true);
                }
                ax axVar = o.h1;
                int i3 = oVar.a;
                axVar.getClass();
                a.b.getSharedPreferences("articles", 0).edit().putInt("font_type", i3).commit();
                if (i3 == 0) {
                    typeface = Typeface.DEFAULT;
                    Typeface p1 = pl.p1("fonts/ritalic.ttf");
                    Typeface o = pl.o();
                    create = pl.p1("fonts/rmediumitalic.ttf");
                    typeface3 = p1;
                    typeface2 = o;
                } else {
                    typeface = Typeface.SERIF;
                    Typeface create2 = Typeface.create("serif", 2);
                    Typeface create3 = Typeface.create("serif", 1);
                    create = Typeface.create("serif", 3);
                    typeface2 = create3;
                    typeface3 = create2;
                }
                Typeface typeface4 = typeface;
                Typeface typeface5 = create;
                for (int i4 = 0; i4 < axVar.t.size(); i4++) {
                    ax.b(axVar.t.keyAt(i4), (TextPaint) axVar.t.valueAt(i4), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i5 = 0; i5 < axVar.s.size(); i5++) {
                    ax.b(axVar.s.keyAt(i5), (TextPaint) axVar.s.valueAt(i5), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i6 = 0; i6 < axVar.q.size(); i6++) {
                    ax.b(axVar.q.keyAt(i6), (TextPaint) axVar.q.valueAt(i6), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i7 = 0; i7 < axVar.r.size(); i7++) {
                    ax.b(axVar.r.keyAt(i7), (TextPaint) axVar.r.valueAt(i7), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i8 = 0; i8 < axVar.u.size(); i8++) {
                    ax.b(axVar.u.keyAt(i8), (TextPaint) axVar.u.valueAt(i8), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i9 = 0; i9 < axVar.w.size(); i9++) {
                    ax.b(axVar.w.keyAt(i9), (TextPaint) axVar.w.valueAt(i9), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i10 = 0; i10 < axVar.x.size(); i10++) {
                    ax.b(axVar.x.keyAt(i10), (TextPaint) axVar.x.valueAt(i10), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i11 = 0; i11 < axVar.b.size(); i11++) {
                    ax.b(axVar.b.keyAt(i11), (TextPaint) axVar.b.valueAt(i11), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i12 = 0; i12 < axVar.c.size(); i12++) {
                    ax.b(axVar.c.keyAt(i12), (TextPaint) axVar.c.valueAt(i12), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i13 = 0; i13 < axVar.o.size(); i13++) {
                    ax.b(axVar.o.keyAt(i13), (TextPaint) axVar.o.valueAt(i13), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i14 = 0; i14 < axVar.p.size(); i14++) {
                    ax.b(axVar.p.keyAt(i14), (TextPaint) axVar.p.valueAt(i14), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i15 = 0; i15 < axVar.v.size(); i15++) {
                    ax.b(axVar.v.keyAt(i15), (TextPaint) axVar.v.valueAt(i15), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i16 = 0; i16 < axVar.y.size(); i16++) {
                    ax.b(axVar.y.keyAt(i16), (TextPaint) axVar.y.valueAt(i16), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i17 = 0; i17 < axVar.z.size(); i17++) {
                    ax.b(axVar.z.keyAt(i17), (TextPaint) axVar.z.valueAt(i17), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i18 = 0; i18 < axVar.A.size(); i18++) {
                    ax.b(axVar.A.keyAt(i18), (TextPaint) axVar.A.valueAt(i18), typeface4, typeface5, typeface2, typeface3);
                }
                while (true) {
                    m[] mVarArr = oVar.v0;
                    if (i < mVarArr.length) {
                        mVarArr[i].c.f();
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                ow owVar = oVar.d;
                if (owVar != null) {
                    pl.g(owVar.d.getText());
                    if (pl.E3()) {
                        Toast.makeText(oVar.M, qf6.M0(2131743831, null), 0).show();
                    }
                }
                m8 m8Var = oVar.I;
                if (m8Var != null && m8Var.isShowing()) {
                    oVar.I.d(true);
                    return;
                }
                return;
        }
    }
}
