package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class gw3 implements a34 {
    public final jw3 a;

    public gw3(jw3 jw3Var) {
        this.a = jw3Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final int d() {
        return 0;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final void h(int i) {
        boolean z;
        jw3 jw3Var = this.a;
        if (jw3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            jw3Var.y = z;
            jw3Var.C();
            cqa cqaVar = jw3Var.f;
            if (cqaVar != null) {
                cqaVar.K();
            }
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j() {
        dw3 dw3Var = this.a.a;
        if (dw3Var.length() == 0) {
            return false;
        }
        dw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void k(String str) {
        dw3 dw3Var = this.a.a;
        int selectionEnd = dw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = wx3.m(str, dw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            dw3Var.setText(dw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            dw3Var.setSelection(length, length);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void m() {
        jw3 jw3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jw3Var.P, jw3Var.getContext());
        String M0 = rf6.M0(2131751991, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131751992, null);
        alertDialog$Builder.j(rf6.M0(2131752022, null), new et3(this, (byte) 2));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        e eVar = jw3Var.h;
        if (eVar != null) {
            eVar.showDialog(bfVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override
    public final float n() {
        return 0.0f;
    }

    @Override
    public final void o() {
        e eVar = this.a.h;
        if (eVar == null) {
            new gq8((e) new wv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new gq8(eVar, 11, false));
        }
    }

    @Override
    public final void u(long j, TLRPC.Document document, String str, boolean z) {
        pn pnVar;
        jw3 jw3Var = this.a;
        dw3 dw3Var = jw3Var.a;
        int selectionEnd = dw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                pnVar = new pn(document, dw3Var.getPaint().getFontMetricsInt());
            } else {
                pnVar = new pn(j, dw3Var.getPaint().getFontMetricsInt());
            }
            pnVar.cacheType = jw3Var.d.c;
            spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
            dw3Var.setText(dw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            dw3Var.setSelection(length, length);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean y() {
        return this.a.y;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void f(edf edfVar) {
    }

    @Override
    public final void l(szc szcVar) {
    }

    @Override
    public final void p(int i) {
    }

    @Override
    public final void q(ArrayList arrayList) {
    }

    @Override
    public final void x(long j) {
    }

    @Override
    public final void z(szc szcVar) {
    }

    @Override
    public final void c(Object obj, Object obj2) {
    }

    @Override
    public final void w(rzc rzcVar, q6c q6cVar, boolean z) {
    }

    @Override
    public final void s(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void v(View view, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, int i) {
    }
}
