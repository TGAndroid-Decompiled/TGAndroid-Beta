package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.Toast;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ht implements View.OnClickListener {
    public final byte a;
    public final o b;

    public ht(o oVar, byte b) {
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
                iu iuVar = oVar.i0;
                if (iuVar.U) {
                    iuVar.h(false);
                    return;
                } else if (iuVar.a0) {
                    iuVar.k(false);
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
                    ex exVar = oVar.L;
                    if (exVar != null) {
                        exVar.a(false);
                        return;
                    } else {
                        oVar.l(true, true);
                        return;
                    }
                }
            case 3:
                ex exVar2 = oVar.L;
                if (exVar2 != null) {
                    exVar2.a(true);
                    return;
                }
                return;
            case 4:
                int intValue = ((Integer) view.getTag()).intValue();
                oVar.a = intValue;
                for (int i2 = 0; i2 < 2; i2++) {
                    gd gdVar = oVar.U0[i2];
                    if (i2 == intValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((RadioButton) gdVar.b).a(z, true);
                }
                zw zwVar = o.h1;
                int i3 = oVar.a;
                zwVar.getClass();
                a.b.getSharedPreferences("articles", 0).edit().putInt("font_type", i3).commit();
                if (i3 == 0) {
                    typeface = Typeface.DEFAULT;
                    Typeface o1 = ol.o1("fonts/ritalic.ttf");
                    Typeface o = ol.o();
                    create = ol.o1("fonts/rmediumitalic.ttf");
                    typeface3 = o1;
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
                for (int i4 = 0; i4 < zwVar.t.size(); i4++) {
                    zw.b(zwVar.t.keyAt(i4), (TextPaint) zwVar.t.valueAt(i4), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i5 = 0; i5 < zwVar.s.size(); i5++) {
                    zw.b(zwVar.s.keyAt(i5), (TextPaint) zwVar.s.valueAt(i5), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i6 = 0; i6 < zwVar.q.size(); i6++) {
                    zw.b(zwVar.q.keyAt(i6), (TextPaint) zwVar.q.valueAt(i6), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i7 = 0; i7 < zwVar.r.size(); i7++) {
                    zw.b(zwVar.r.keyAt(i7), (TextPaint) zwVar.r.valueAt(i7), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i8 = 0; i8 < zwVar.u.size(); i8++) {
                    zw.b(zwVar.u.keyAt(i8), (TextPaint) zwVar.u.valueAt(i8), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i9 = 0; i9 < zwVar.w.size(); i9++) {
                    zw.b(zwVar.w.keyAt(i9), (TextPaint) zwVar.w.valueAt(i9), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i10 = 0; i10 < zwVar.x.size(); i10++) {
                    zw.b(zwVar.x.keyAt(i10), (TextPaint) zwVar.x.valueAt(i10), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i11 = 0; i11 < zwVar.b.size(); i11++) {
                    zw.b(zwVar.b.keyAt(i11), (TextPaint) zwVar.b.valueAt(i11), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i12 = 0; i12 < zwVar.c.size(); i12++) {
                    zw.b(zwVar.c.keyAt(i12), (TextPaint) zwVar.c.valueAt(i12), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i13 = 0; i13 < zwVar.o.size(); i13++) {
                    zw.b(zwVar.o.keyAt(i13), (TextPaint) zwVar.o.valueAt(i13), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i14 = 0; i14 < zwVar.p.size(); i14++) {
                    zw.b(zwVar.p.keyAt(i14), (TextPaint) zwVar.p.valueAt(i14), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i15 = 0; i15 < zwVar.v.size(); i15++) {
                    zw.b(zwVar.v.keyAt(i15), (TextPaint) zwVar.v.valueAt(i15), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i16 = 0; i16 < zwVar.y.size(); i16++) {
                    zw.b(zwVar.y.keyAt(i16), (TextPaint) zwVar.y.valueAt(i16), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i17 = 0; i17 < zwVar.z.size(); i17++) {
                    zw.b(zwVar.z.keyAt(i17), (TextPaint) zwVar.z.valueAt(i17), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i18 = 0; i18 < zwVar.A.size(); i18++) {
                    zw.b(zwVar.A.keyAt(i18), (TextPaint) zwVar.A.valueAt(i18), typeface4, typeface5, typeface2, typeface3);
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
                nw nwVar = oVar.d;
                if (nwVar != null) {
                    ol.g(nwVar.d.getText());
                    if (ol.D3()) {
                        Toast.makeText(oVar.M, of6.M0(2131743833, null), 0).show();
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
