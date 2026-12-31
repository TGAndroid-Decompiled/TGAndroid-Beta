package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.Toast;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class iu implements View.OnClickListener {
    public final byte a;
    public final l b;

    public iu(l lVar, byte b) {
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
                gv gvVar = lVar.l0;
                if (gvVar.a0) {
                    gvVar.h(false);
                    return;
                } else if (gvVar.d0) {
                    gvVar.k(false);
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
                    wx wxVar = lVar.O;
                    if (wxVar != null) {
                        wxVar.a(false);
                        return;
                    } else {
                        lVar.l(true, true);
                        return;
                    }
                }
            case 3:
                wx wxVar2 = lVar.O;
                if (wxVar2 != null) {
                    wxVar2.a(true);
                    return;
                }
                return;
            case 4:
                int intValue = ((Integer) view.getTag()).intValue();
                lVar.a = intValue;
                for (int i2 = 0; i2 < 2; i2++) {
                    ke keVar = lVar.X0[i2];
                    if (i2 == intValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((RadioButton) keVar.b).a(z, true);
                }
                rx rxVar = l.k1;
                int i3 = lVar.a;
                rxVar.getClass();
                a.b.getSharedPreferences("articles", 0).edit().putInt("font_type", i3).commit();
                if (i3 == 0) {
                    typeface = Typeface.DEFAULT;
                    Typeface r1 = pm.r1("fonts/ritalic.ttf");
                    Typeface o = pm.o();
                    create = pm.r1("fonts/rmediumitalic.ttf");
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
                for (int i4 = 0; i4 < rxVar.t.size(); i4++) {
                    rx.b(rxVar.t.keyAt(i4), (TextPaint) rxVar.t.valueAt(i4), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i5 = 0; i5 < rxVar.s.size(); i5++) {
                    rx.b(rxVar.s.keyAt(i5), (TextPaint) rxVar.s.valueAt(i5), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i6 = 0; i6 < rxVar.q.size(); i6++) {
                    rx.b(rxVar.q.keyAt(i6), (TextPaint) rxVar.q.valueAt(i6), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i7 = 0; i7 < rxVar.r.size(); i7++) {
                    rx.b(rxVar.r.keyAt(i7), (TextPaint) rxVar.r.valueAt(i7), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i8 = 0; i8 < rxVar.u.size(); i8++) {
                    rx.b(rxVar.u.keyAt(i8), (TextPaint) rxVar.u.valueAt(i8), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i9 = 0; i9 < rxVar.w.size(); i9++) {
                    rx.b(rxVar.w.keyAt(i9), (TextPaint) rxVar.w.valueAt(i9), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i10 = 0; i10 < rxVar.x.size(); i10++) {
                    rx.b(rxVar.x.keyAt(i10), (TextPaint) rxVar.x.valueAt(i10), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i11 = 0; i11 < rxVar.b.size(); i11++) {
                    rx.b(rxVar.b.keyAt(i11), (TextPaint) rxVar.b.valueAt(i11), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i12 = 0; i12 < rxVar.c.size(); i12++) {
                    rx.b(rxVar.c.keyAt(i12), (TextPaint) rxVar.c.valueAt(i12), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i13 = 0; i13 < rxVar.o.size(); i13++) {
                    rx.b(rxVar.o.keyAt(i13), (TextPaint) rxVar.o.valueAt(i13), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i14 = 0; i14 < rxVar.p.size(); i14++) {
                    rx.b(rxVar.p.keyAt(i14), (TextPaint) rxVar.p.valueAt(i14), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i15 = 0; i15 < rxVar.v.size(); i15++) {
                    rx.b(rxVar.v.keyAt(i15), (TextPaint) rxVar.v.valueAt(i15), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i16 = 0; i16 < rxVar.y.size(); i16++) {
                    rx.b(rxVar.y.keyAt(i16), (TextPaint) rxVar.y.valueAt(i16), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i17 = 0; i17 < rxVar.z.size(); i17++) {
                    rx.b(rxVar.z.keyAt(i17), (TextPaint) rxVar.z.valueAt(i17), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i18 = 0; i18 < rxVar.A.size(); i18++) {
                    rx.b(rxVar.A.keyAt(i18), (TextPaint) rxVar.A.valueAt(i18), typeface4, typeface5, typeface2, typeface3);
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
                gx gxVar = lVar.d;
                if (gxVar != null) {
                    pm.g(gxVar.d.getText());
                    if (pm.H3()) {
                        Toast.makeText(lVar.P, rf6.M0(2131743607, null), 0).show();
                    }
                }
                o8 o8Var = lVar.L;
                if (o8Var != null && o8Var.isShowing()) {
                    lVar.L.d(true);
                    return;
                }
                return;
        }
    }
}
