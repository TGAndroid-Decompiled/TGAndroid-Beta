package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.Toast;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class vu implements View.OnClickListener {
    public final byte a;
    public final o b;

    public vu(o oVar, byte b) {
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
                if (oVar.y0[0].e()) {
                    if (oVar.y0[0].getWebView() != null) {
                        oVar.y0[0].getWebView().findNext(false);
                        return;
                    }
                    return;
                }
                oVar.U(oVar.K - 1);
                return;
            case 1:
                if (oVar.y0[0].e()) {
                    if (oVar.y0[0].getWebView() != null) {
                        oVar.y0[0].getWebView().findNext(true);
                        return;
                    }
                    return;
                }
                oVar.U(oVar.K + 1);
                return;
            case 2:
                tv tvVar = oVar.l0;
                if (tvVar.a0) {
                    tvVar.h(false);
                    return;
                } else if (tvVar.d0) {
                    tvVar.k(false);
                    return;
                } else {
                    if (oVar.G()) {
                        m mVar = oVar.y0[0];
                        if (mVar.s) {
                            if (mVar.e() && mVar.getWebView() != null) {
                                mVar.getWebView().goBack();
                                return;
                            }
                            return;
                        }
                    }
                    if (oVar.h0.size() > 1) {
                        oVar.D();
                        return;
                    }
                    qy qyVar = oVar.O;
                    if (qyVar != null) {
                        qyVar.a(false);
                        return;
                    } else {
                        oVar.l(true, true);
                        return;
                    }
                }
            case 3:
                qy qyVar2 = oVar.O;
                if (qyVar2 != null) {
                    qyVar2.a(true);
                    return;
                }
                return;
            case 4:
                int intValue = ((Integer) view.getTag()).intValue();
                oVar.a = intValue;
                for (int i2 = 0; i2 < 2; i2++) {
                    me meVar = oVar.X0[i2];
                    if (i2 == intValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((RadioButton) meVar.b).a(z, true);
                }
                ly lyVar = o.k1;
                int i3 = oVar.a;
                lyVar.getClass();
                a.b.getSharedPreferences("articles", 0).edit().putInt("font_type", i3).commit();
                if (i3 == 0) {
                    typeface = Typeface.DEFAULT;
                    Typeface r1 = an.r1("fonts/ritalic.ttf");
                    Typeface o = an.o();
                    create = an.r1("fonts/rmediumitalic.ttf");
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
                for (int i4 = 0; i4 < lyVar.t.size(); i4++) {
                    ly.b(lyVar.t.keyAt(i4), (TextPaint) lyVar.t.valueAt(i4), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i5 = 0; i5 < lyVar.s.size(); i5++) {
                    ly.b(lyVar.s.keyAt(i5), (TextPaint) lyVar.s.valueAt(i5), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i6 = 0; i6 < lyVar.q.size(); i6++) {
                    ly.b(lyVar.q.keyAt(i6), (TextPaint) lyVar.q.valueAt(i6), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i7 = 0; i7 < lyVar.r.size(); i7++) {
                    ly.b(lyVar.r.keyAt(i7), (TextPaint) lyVar.r.valueAt(i7), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i8 = 0; i8 < lyVar.u.size(); i8++) {
                    ly.b(lyVar.u.keyAt(i8), (TextPaint) lyVar.u.valueAt(i8), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i9 = 0; i9 < lyVar.w.size(); i9++) {
                    ly.b(lyVar.w.keyAt(i9), (TextPaint) lyVar.w.valueAt(i9), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i10 = 0; i10 < lyVar.x.size(); i10++) {
                    ly.b(lyVar.x.keyAt(i10), (TextPaint) lyVar.x.valueAt(i10), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i11 = 0; i11 < lyVar.b.size(); i11++) {
                    ly.b(lyVar.b.keyAt(i11), (TextPaint) lyVar.b.valueAt(i11), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i12 = 0; i12 < lyVar.c.size(); i12++) {
                    ly.b(lyVar.c.keyAt(i12), (TextPaint) lyVar.c.valueAt(i12), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i13 = 0; i13 < lyVar.o.size(); i13++) {
                    ly.b(lyVar.o.keyAt(i13), (TextPaint) lyVar.o.valueAt(i13), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i14 = 0; i14 < lyVar.p.size(); i14++) {
                    ly.b(lyVar.p.keyAt(i14), (TextPaint) lyVar.p.valueAt(i14), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i15 = 0; i15 < lyVar.v.size(); i15++) {
                    ly.b(lyVar.v.keyAt(i15), (TextPaint) lyVar.v.valueAt(i15), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i16 = 0; i16 < lyVar.y.size(); i16++) {
                    ly.b(lyVar.y.keyAt(i16), (TextPaint) lyVar.y.valueAt(i16), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i17 = 0; i17 < lyVar.z.size(); i17++) {
                    ly.b(lyVar.z.keyAt(i17), (TextPaint) lyVar.z.valueAt(i17), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i18 = 0; i18 < lyVar.A.size(); i18++) {
                    ly.b(lyVar.A.keyAt(i18), (TextPaint) lyVar.A.valueAt(i18), typeface4, typeface5, typeface2, typeface3);
                }
                while (true) {
                    m[] mVarArr = oVar.y0;
                    if (i < mVarArr.length) {
                        mVarArr[i].c.f();
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                yx yxVar = oVar.d;
                if (yxVar != null) {
                    an.g(yxVar.d.getText());
                    if (an.H3()) {
                        Toast.makeText(oVar.P, qo6.M0(2131743643, null), 0).show();
                    }
                }
                o8 o8Var = oVar.L;
                if (o8Var != null && o8Var.isShowing()) {
                    oVar.L.d(true);
                    return;
                }
                return;
        }
    }
}
