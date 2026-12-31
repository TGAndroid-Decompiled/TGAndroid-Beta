package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class an8 implements a34 {
    public final fn8 a;

    public an8(fn8 fn8Var) {
        this.a = fn8Var;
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
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        fn8 fn8Var = this.a;
        fn8Var.F0 = z;
        fn8Var.e.requestLayout();
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j() {
        EditTextBoldCursor editField = this.a.f0.getEditField();
        if (editField == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void k(String str) {
        EditTextBoldCursor editField = this.a.f0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = wx3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void m() {
        wue wueVar;
        fn8 fn8Var = this.a;
        Activity parentActivity = fn8Var.getParentActivity();
        wueVar = ((e) fn8Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, parentActivity);
        String M0 = rf6.M0(2131751991, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131751992, null);
        alertDialog$Builder.j(rf6.M0(2131752022, null), new kv7(this, (byte) 20));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override
    public final float n() {
        return 0.0f;
    }

    @Override
    public final void u(long j, TLRPC.Document document, String str, boolean z) {
        pn pnVar;
        fn8 fn8Var = this.a;
        EditTextBoldCursor editField = fn8Var.f0.getEditField();
        if (editField == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                pnVar = new pn(document, editField.getPaint().getFontMetricsInt());
            } else {
                pnVar = new pn(j, editField.getPaint().getFontMetricsInt());
            }
            pnVar.cacheType = fn8Var.V.c;
            spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean y() {
        return this.a.F0;
    }

    @Override
    public final void o() {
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
