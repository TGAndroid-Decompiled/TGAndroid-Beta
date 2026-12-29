package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.Toast;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class hu implements View.OnClickListener {
    public final byte a;
    public final l b;

    public hu(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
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
        l lVar = this.b;
        switch (b) {
            case 0:
                if (lVar.y0[0].e()) {
                    if (lVar.y0[0].getWebView() != null) {
                        lVar.y0[0].getWebView().findNext(false);
                        return;
                    }
                    return;
                }
                lVar.U(lVar.K - 1);
                return;
            case 1:
                if (lVar.y0[0].e()) {
                    if (lVar.y0[0].getWebView() != null) {
                        lVar.y0[0].getWebView().findNext(true);
                        return;
                    }
                    return;
                }
                lVar.U(lVar.K + 1);
                return;
            case 2:
                fv fvVar = lVar.l0;
                if (fvVar.a0) {
                    fvVar.h(false);
                    return;
                } else if (fvVar.d0) {
                    fvVar.k(false);
                    return;
                } else {
                    if (lVar.G()) {
                        k kVar = lVar.y0[0];
                        if (kVar.s) {
                            if (kVar.e() && kVar.getWebView() != null) {
                                kVar.getWebView().goBack();
                                return;
                            }
                            return;
                        }
                    }
                    if (lVar.h0.size() > 1) {
                        lVar.D();
                        return;
                    }
                    ay ayVar = lVar.O;
                    if (ayVar != null) {
                        ayVar.a(false);
                        return;
                    } else {
                        lVar.l(true, true);
                        return;
                    }
                }
            case 3:
                ay ayVar2 = lVar.O;
                if (ayVar2 != null) {
                    ayVar2.a(true);
                    return;
                }
                return;
            case 4:
                int intValue = ((Integer) view.getTag()).intValue();
                lVar.a = intValue;
                for (int i2 = 0; i2 < 2; i2++) {
                    ie ieVar = lVar.X0[i2];
                    if (i2 == intValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((RadioButton) ieVar.b).a(z, true);
                }
                vx vxVar = l.k1;
                int i3 = lVar.a;
                vxVar.getClass();
                a.b.getSharedPreferences("articles", 0).edit().putInt("font_type", i3).commit();
                if (i3 == 0) {
                    typeface = Typeface.DEFAULT;
                    Typeface r1 = nm.r1("fonts/ritalic.ttf");
                    Typeface o = nm.o();
                    create = nm.r1("fonts/rmediumitalic.ttf");
                    typeface3 = r1;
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
                for (int i4 = 0; i4 < vxVar.t.size(); i4++) {
                    vx.b(vxVar.t.keyAt(i4), (TextPaint) vxVar.t.valueAt(i4), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i5 = 0; i5 < vxVar.s.size(); i5++) {
                    vx.b(vxVar.s.keyAt(i5), (TextPaint) vxVar.s.valueAt(i5), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i6 = 0; i6 < vxVar.q.size(); i6++) {
                    vx.b(vxVar.q.keyAt(i6), (TextPaint) vxVar.q.valueAt(i6), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i7 = 0; i7 < vxVar.r.size(); i7++) {
                    vx.b(vxVar.r.keyAt(i7), (TextPaint) vxVar.r.valueAt(i7), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i8 = 0; i8 < vxVar.u.size(); i8++) {
                    vx.b(vxVar.u.keyAt(i8), (TextPaint) vxVar.u.valueAt(i8), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i9 = 0; i9 < vxVar.w.size(); i9++) {
                    vx.b(vxVar.w.keyAt(i9), (TextPaint) vxVar.w.valueAt(i9), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i10 = 0; i10 < vxVar.x.size(); i10++) {
                    vx.b(vxVar.x.keyAt(i10), (TextPaint) vxVar.x.valueAt(i10), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i11 = 0; i11 < vxVar.b.size(); i11++) {
                    vx.b(vxVar.b.keyAt(i11), (TextPaint) vxVar.b.valueAt(i11), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i12 = 0; i12 < vxVar.c.size(); i12++) {
                    vx.b(vxVar.c.keyAt(i12), (TextPaint) vxVar.c.valueAt(i12), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i13 = 0; i13 < vxVar.o.size(); i13++) {
                    vx.b(vxVar.o.keyAt(i13), (TextPaint) vxVar.o.valueAt(i13), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i14 = 0; i14 < vxVar.p.size(); i14++) {
                    vx.b(vxVar.p.keyAt(i14), (TextPaint) vxVar.p.valueAt(i14), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i15 = 0; i15 < vxVar.v.size(); i15++) {
                    vx.b(vxVar.v.keyAt(i15), (TextPaint) vxVar.v.valueAt(i15), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i16 = 0; i16 < vxVar.y.size(); i16++) {
                    vx.b(vxVar.y.keyAt(i16), (TextPaint) vxVar.y.valueAt(i16), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i17 = 0; i17 < vxVar.z.size(); i17++) {
                    vx.b(vxVar.z.keyAt(i17), (TextPaint) vxVar.z.valueAt(i17), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i18 = 0; i18 < vxVar.A.size(); i18++) {
                    vx.b(vxVar.A.keyAt(i18), (TextPaint) vxVar.A.valueAt(i18), typeface4, typeface5, typeface2, typeface3);
                }
                while (true) {
                    k[] kVarArr = lVar.y0;
                    if (i < kVarArr.length) {
                        kVarArr[i].c.f();
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                kx kxVar = lVar.d;
                if (kxVar != null) {
                    nm.g(kxVar.d.getText());
                    if (nm.H3()) {
                        Toast.makeText(lVar.P, fj6.M0(2131743609, null), 0).show();
                    }
                }
                m8 m8Var = lVar.L;
                if (m8Var != null && m8Var.isShowing()) {
                    lVar.L.d(true);
                    return;
                }
                return;
        }
    }
}
