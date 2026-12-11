package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.Toast;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ut implements View.OnClickListener {
    public final byte a;
    public final o b;

    public ut(o oVar, byte b) {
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
                su suVar = oVar.i0;
                if (suVar.U) {
                    suVar.h(false);
                    return;
                } else if (suVar.a0) {
                    suVar.k(false);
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
                    ox oxVar = oVar.L;
                    if (oxVar != null) {
                        oxVar.a(false);
                        return;
                    } else {
                        oVar.l(true, true);
                        return;
                    }
                }
            case 3:
                ox oxVar2 = oVar.L;
                if (oxVar2 != null) {
                    oxVar2.a(true);
                    return;
                }
                return;
            case 4:
                int intValue = ((Integer) view.getTag()).intValue();
                oVar.a = intValue;
                for (int i2 = 0; i2 < 2; i2++) {
                    jd jdVar = oVar.U0[i2];
                    if (i2 == intValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((RadioButton) jdVar.b).a(z, true);
                }
                jx jxVar = o.h1;
                int i3 = oVar.a;
                jxVar.getClass();
                a.b.getSharedPreferences("articles", 0).edit().putInt("font_type", i3).commit();
                if (i3 == 0) {
                    typeface = Typeface.DEFAULT;
                    Typeface q1 = am.q1("fonts/ritalic.ttf");
                    Typeface o = am.o();
                    create = am.q1("fonts/rmediumitalic.ttf");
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
                for (int i4 = 0; i4 < jxVar.t.size(); i4++) {
                    jx.b(jxVar.t.keyAt(i4), (TextPaint) jxVar.t.valueAt(i4), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i5 = 0; i5 < jxVar.s.size(); i5++) {
                    jx.b(jxVar.s.keyAt(i5), (TextPaint) jxVar.s.valueAt(i5), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i6 = 0; i6 < jxVar.q.size(); i6++) {
                    jx.b(jxVar.q.keyAt(i6), (TextPaint) jxVar.q.valueAt(i6), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i7 = 0; i7 < jxVar.r.size(); i7++) {
                    jx.b(jxVar.r.keyAt(i7), (TextPaint) jxVar.r.valueAt(i7), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i8 = 0; i8 < jxVar.u.size(); i8++) {
                    jx.b(jxVar.u.keyAt(i8), (TextPaint) jxVar.u.valueAt(i8), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i9 = 0; i9 < jxVar.w.size(); i9++) {
                    jx.b(jxVar.w.keyAt(i9), (TextPaint) jxVar.w.valueAt(i9), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i10 = 0; i10 < jxVar.x.size(); i10++) {
                    jx.b(jxVar.x.keyAt(i10), (TextPaint) jxVar.x.valueAt(i10), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i11 = 0; i11 < jxVar.b.size(); i11++) {
                    jx.b(jxVar.b.keyAt(i11), (TextPaint) jxVar.b.valueAt(i11), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i12 = 0; i12 < jxVar.c.size(); i12++) {
                    jx.b(jxVar.c.keyAt(i12), (TextPaint) jxVar.c.valueAt(i12), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i13 = 0; i13 < jxVar.o.size(); i13++) {
                    jx.b(jxVar.o.keyAt(i13), (TextPaint) jxVar.o.valueAt(i13), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i14 = 0; i14 < jxVar.p.size(); i14++) {
                    jx.b(jxVar.p.keyAt(i14), (TextPaint) jxVar.p.valueAt(i14), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i15 = 0; i15 < jxVar.v.size(); i15++) {
                    jx.b(jxVar.v.keyAt(i15), (TextPaint) jxVar.v.valueAt(i15), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i16 = 0; i16 < jxVar.y.size(); i16++) {
                    jx.b(jxVar.y.keyAt(i16), (TextPaint) jxVar.y.valueAt(i16), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i17 = 0; i17 < jxVar.z.size(); i17++) {
                    jx.b(jxVar.z.keyAt(i17), (TextPaint) jxVar.z.valueAt(i17), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i18 = 0; i18 < jxVar.A.size(); i18++) {
                    jx.b(jxVar.A.keyAt(i18), (TextPaint) jxVar.A.valueAt(i18), typeface4, typeface5, typeface2, typeface3);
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
                xw xwVar = oVar.d;
                if (xwVar != null) {
                    am.g(xwVar.d.getText());
                    if (am.F3()) {
                        Toast.makeText(oVar.M, jh6.M0(2131743766, null), 0).show();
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
