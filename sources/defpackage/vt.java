package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.Toast;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class vt implements View.OnClickListener {
    public final byte a;
    public final o b;

    public vt(o oVar, byte b) {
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
                tu tuVar = oVar.i0;
                if (tuVar.U) {
                    tuVar.h(false);
                    return;
                } else if (tuVar.a0) {
                    tuVar.k(false);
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
                    px pxVar = oVar.L;
                    if (pxVar != null) {
                        pxVar.a(false);
                        return;
                    } else {
                        oVar.l(true, true);
                        return;
                    }
                }
            case 3:
                px pxVar2 = oVar.L;
                if (pxVar2 != null) {
                    pxVar2.a(true);
                    return;
                }
                return;
            case 4:
                int intValue = ((Integer) view.getTag()).intValue();
                oVar.a = intValue;
                for (int i2 = 0; i2 < 2; i2++) {
                    kd kdVar = oVar.U0[i2];
                    if (i2 == intValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((RadioButton) kdVar.b).a(z, true);
                }
                kx kxVar = o.h1;
                int i3 = oVar.a;
                kxVar.getClass();
                a.b.getSharedPreferences("articles", 0).edit().putInt("font_type", i3).commit();
                if (i3 == 0) {
                    typeface = Typeface.DEFAULT;
                    Typeface q1 = bm.q1("fonts/ritalic.ttf");
                    Typeface o = bm.o();
                    create = bm.q1("fonts/rmediumitalic.ttf");
                    typeface3 = q1;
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
                for (int i4 = 0; i4 < kxVar.t.size(); i4++) {
                    kx.b(kxVar.t.keyAt(i4), (TextPaint) kxVar.t.valueAt(i4), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i5 = 0; i5 < kxVar.s.size(); i5++) {
                    kx.b(kxVar.s.keyAt(i5), (TextPaint) kxVar.s.valueAt(i5), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i6 = 0; i6 < kxVar.q.size(); i6++) {
                    kx.b(kxVar.q.keyAt(i6), (TextPaint) kxVar.q.valueAt(i6), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i7 = 0; i7 < kxVar.r.size(); i7++) {
                    kx.b(kxVar.r.keyAt(i7), (TextPaint) kxVar.r.valueAt(i7), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i8 = 0; i8 < kxVar.u.size(); i8++) {
                    kx.b(kxVar.u.keyAt(i8), (TextPaint) kxVar.u.valueAt(i8), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i9 = 0; i9 < kxVar.w.size(); i9++) {
                    kx.b(kxVar.w.keyAt(i9), (TextPaint) kxVar.w.valueAt(i9), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i10 = 0; i10 < kxVar.x.size(); i10++) {
                    kx.b(kxVar.x.keyAt(i10), (TextPaint) kxVar.x.valueAt(i10), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i11 = 0; i11 < kxVar.b.size(); i11++) {
                    kx.b(kxVar.b.keyAt(i11), (TextPaint) kxVar.b.valueAt(i11), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i12 = 0; i12 < kxVar.c.size(); i12++) {
                    kx.b(kxVar.c.keyAt(i12), (TextPaint) kxVar.c.valueAt(i12), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i13 = 0; i13 < kxVar.o.size(); i13++) {
                    kx.b(kxVar.o.keyAt(i13), (TextPaint) kxVar.o.valueAt(i13), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i14 = 0; i14 < kxVar.p.size(); i14++) {
                    kx.b(kxVar.p.keyAt(i14), (TextPaint) kxVar.p.valueAt(i14), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i15 = 0; i15 < kxVar.v.size(); i15++) {
                    kx.b(kxVar.v.keyAt(i15), (TextPaint) kxVar.v.valueAt(i15), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i16 = 0; i16 < kxVar.y.size(); i16++) {
                    kx.b(kxVar.y.keyAt(i16), (TextPaint) kxVar.y.valueAt(i16), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i17 = 0; i17 < kxVar.z.size(); i17++) {
                    kx.b(kxVar.z.keyAt(i17), (TextPaint) kxVar.z.valueAt(i17), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i18 = 0; i18 < kxVar.A.size(); i18++) {
                    kx.b(kxVar.A.keyAt(i18), (TextPaint) kxVar.A.valueAt(i18), typeface4, typeface5, typeface2, typeface3);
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
                yw ywVar = oVar.d;
                if (ywVar != null) {
                    bm.g(ywVar.d.getText());
                    if (bm.F3()) {
                        Toast.makeText(oVar.M, ki6.M0(2131743750, null), 0).show();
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
