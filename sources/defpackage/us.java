package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.widget.Toast;
import org.telegram.messenger.a;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class us implements View.OnClickListener {
    public final byte a;
    public final o b;

    public us(o oVar, byte b) {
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
                vt vtVar = oVar.i0;
                if (vtVar.U) {
                    vtVar.h(false);
                    return;
                } else if (vtVar.a0) {
                    vtVar.k(false);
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
                    rw rwVar = oVar.L;
                    if (rwVar != null) {
                        rwVar.a(false);
                        return;
                    } else {
                        oVar.l(true, true);
                        return;
                    }
                }
            case 3:
                rw rwVar2 = oVar.L;
                if (rwVar2 != null) {
                    rwVar2.a(true);
                    return;
                }
                return;
            case 4:
                int intValue = ((Integer) view.getTag()).intValue();
                oVar.a = intValue;
                for (int i2 = 0; i2 < 2; i2++) {
                    yc ycVar = oVar.U0[i2];
                    if (i2 == intValue) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((RadioButton) ycVar.b).a(z, true);
                }
                mw mwVar = o.h1;
                int i3 = oVar.a;
                mwVar.getClass();
                a.b.getSharedPreferences("articles", 0).edit().putInt("font_type", i3).commit();
                if (i3 == 0) {
                    typeface = Typeface.DEFAULT;
                    Typeface o1 = gl.o1("fonts/ritalic.ttf");
                    Typeface o = gl.o();
                    create = gl.o1("fonts/rmediumitalic.ttf");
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
                for (int i4 = 0; i4 < mwVar.t.size(); i4++) {
                    mw.b(mwVar.t.keyAt(i4), (TextPaint) mwVar.t.valueAt(i4), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i5 = 0; i5 < mwVar.s.size(); i5++) {
                    mw.b(mwVar.s.keyAt(i5), (TextPaint) mwVar.s.valueAt(i5), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i6 = 0; i6 < mwVar.q.size(); i6++) {
                    mw.b(mwVar.q.keyAt(i6), (TextPaint) mwVar.q.valueAt(i6), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i7 = 0; i7 < mwVar.r.size(); i7++) {
                    mw.b(mwVar.r.keyAt(i7), (TextPaint) mwVar.r.valueAt(i7), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i8 = 0; i8 < mwVar.u.size(); i8++) {
                    mw.b(mwVar.u.keyAt(i8), (TextPaint) mwVar.u.valueAt(i8), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i9 = 0; i9 < mwVar.w.size(); i9++) {
                    mw.b(mwVar.w.keyAt(i9), (TextPaint) mwVar.w.valueAt(i9), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i10 = 0; i10 < mwVar.x.size(); i10++) {
                    mw.b(mwVar.x.keyAt(i10), (TextPaint) mwVar.x.valueAt(i10), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i11 = 0; i11 < mwVar.b.size(); i11++) {
                    mw.b(mwVar.b.keyAt(i11), (TextPaint) mwVar.b.valueAt(i11), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i12 = 0; i12 < mwVar.c.size(); i12++) {
                    mw.b(mwVar.c.keyAt(i12), (TextPaint) mwVar.c.valueAt(i12), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i13 = 0; i13 < mwVar.o.size(); i13++) {
                    mw.b(mwVar.o.keyAt(i13), (TextPaint) mwVar.o.valueAt(i13), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i14 = 0; i14 < mwVar.p.size(); i14++) {
                    mw.b(mwVar.p.keyAt(i14), (TextPaint) mwVar.p.valueAt(i14), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i15 = 0; i15 < mwVar.v.size(); i15++) {
                    mw.b(mwVar.v.keyAt(i15), (TextPaint) mwVar.v.valueAt(i15), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i16 = 0; i16 < mwVar.y.size(); i16++) {
                    mw.b(mwVar.y.keyAt(i16), (TextPaint) mwVar.y.valueAt(i16), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i17 = 0; i17 < mwVar.z.size(); i17++) {
                    mw.b(mwVar.z.keyAt(i17), (TextPaint) mwVar.z.valueAt(i17), typeface4, typeface5, typeface2, typeface3);
                }
                for (int i18 = 0; i18 < mwVar.A.size(); i18++) {
                    mw.b(mwVar.A.keyAt(i18), (TextPaint) mwVar.A.valueAt(i18), typeface4, typeface5, typeface2, typeface3);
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
                aw awVar = oVar.d;
                if (awVar != null) {
                    gl.g(awVar.d.getText());
                    if (gl.D3()) {
                        Toast.makeText(oVar.M, ve6.M0(2131743839, null), 0).show();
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
