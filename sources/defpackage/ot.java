package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.Toast;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ot implements View.OnClickListener {
    public final byte a;
    public final o b;

    public ot(o oVar, byte b) {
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
                ou ouVar = oVar.i0;
                if (ouVar.U) {
                    ouVar.h(false);
                    return;
                } else if (ouVar.a0) {
                    ouVar.k(false);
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
                    kx kxVar = oVar.L;
                    if (kxVar != null) {
                        kxVar.a(false);
                        return;
                    } else {
                        oVar.l(true, true);
                        return;
                    }
                }
            case 3:
                kx kxVar2 = oVar.L;
                if (kxVar2 != null) {
                    kxVar2.a(true);
                    return;
                }
                return;
            case 4:
                int intValue = ((Integer) view.getTag()).intValue();
                oVar.a = intValue;
                for (int i2 = 0; i2 < 2; i2++) {
                    ld ldVar = oVar.U0[i2];
                    if (i2 == intValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((RadioButton) ldVar.b).a(z, true);
                }
                fx fxVar = o.h1;
                int i3 = oVar.a;
                fxVar.getClass();
                a.b.getSharedPreferences("articles", 0).edit().putInt("font_type", i3).commit();
                if (i3 == 0) {
                    typeface = Typeface.DEFAULT;
                    Typeface p1 = ul.p1("fonts/ritalic.ttf");
                    Typeface o = ul.o();
                    create = ul.p1("fonts/rmediumitalic.ttf");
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
                for (int i4 = 0; i4 < fxVar.t.size(); i4++) {
                    fx.b(fxVar.t.keyAt(i4), (TextPaint) fxVar.t.valueAt(i4), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i5 = 0; i5 < fxVar.s.size(); i5++) {
                    fx.b(fxVar.s.keyAt(i5), (TextPaint) fxVar.s.valueAt(i5), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i6 = 0; i6 < fxVar.q.size(); i6++) {
                    fx.b(fxVar.q.keyAt(i6), (TextPaint) fxVar.q.valueAt(i6), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i7 = 0; i7 < fxVar.r.size(); i7++) {
                    fx.b(fxVar.r.keyAt(i7), (TextPaint) fxVar.r.valueAt(i7), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i8 = 0; i8 < fxVar.u.size(); i8++) {
                    fx.b(fxVar.u.keyAt(i8), (TextPaint) fxVar.u.valueAt(i8), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i9 = 0; i9 < fxVar.w.size(); i9++) {
                    fx.b(fxVar.w.keyAt(i9), (TextPaint) fxVar.w.valueAt(i9), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i10 = 0; i10 < fxVar.x.size(); i10++) {
                    fx.b(fxVar.x.keyAt(i10), (TextPaint) fxVar.x.valueAt(i10), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i11 = 0; i11 < fxVar.b.size(); i11++) {
                    fx.b(fxVar.b.keyAt(i11), (TextPaint) fxVar.b.valueAt(i11), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i12 = 0; i12 < fxVar.c.size(); i12++) {
                    fx.b(fxVar.c.keyAt(i12), (TextPaint) fxVar.c.valueAt(i12), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i13 = 0; i13 < fxVar.o.size(); i13++) {
                    fx.b(fxVar.o.keyAt(i13), (TextPaint) fxVar.o.valueAt(i13), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i14 = 0; i14 < fxVar.p.size(); i14++) {
                    fx.b(fxVar.p.keyAt(i14), (TextPaint) fxVar.p.valueAt(i14), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i15 = 0; i15 < fxVar.v.size(); i15++) {
                    fx.b(fxVar.v.keyAt(i15), (TextPaint) fxVar.v.valueAt(i15), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i16 = 0; i16 < fxVar.y.size(); i16++) {
                    fx.b(fxVar.y.keyAt(i16), (TextPaint) fxVar.y.valueAt(i16), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i17 = 0; i17 < fxVar.z.size(); i17++) {
                    fx.b(fxVar.z.keyAt(i17), (TextPaint) fxVar.z.valueAt(i17), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i18 = 0; i18 < fxVar.A.size(); i18++) {
                    fx.b(fxVar.A.keyAt(i18), (TextPaint) fxVar.A.valueAt(i18), typeface4, typeface5, typeface2, typeface3);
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
                tw twVar = oVar.d;
                if (twVar != null) {
                    ul.g(twVar.d.getText());
                    if (ul.E3()) {
                        Toast.makeText(oVar.M, fg6.M0(2131743789, null), 0).show();
                    }
                }
                o8 o8Var = oVar.I;
                if (o8Var != null && o8Var.isShowing()) {
                    oVar.I.d(true);
                    return;
                }
                return;
        }
    }
}
