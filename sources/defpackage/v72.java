package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class v72 implements v44 {
    public final o82 a;

    public v72(o82 o82Var) {
        this.a = o82Var;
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
        o82 o82Var = this.a;
        o82Var.w1 = z;
        o82Var.d.B2.requestLayout();
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j() {
        EditTextBoldCursor editField;
        lq8 lq8Var = this.a.v1;
        if (lq8Var == null || (editField = lq8Var.getEditField()) == null) {
            return false;
        }
        editField.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void k(String str) {
        EditTextBoldCursor editField;
        lq8 lq8Var = this.a.v1;
        if (lq8Var == null || (editField = lq8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = nz3.m(str, editField.getPaint().getFontMetricsInt(), false, null, 0);
            editField.setText(editField.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void n() {
        o82 o82Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o82Var.c, o82Var.getContext());
        String M0 = ki6.M0(2131751991, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131751992, null);
        alertDialog$Builder.j(ki6.M0(2131752022, null), new ld1(this, (byte) 20));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        EditTextBoldCursor editField;
        nn nnVar;
        lq8 lq8Var = this.a.v1;
        if (lq8Var == null || (editField = lq8Var.getEditField()) == null) {
            return;
        }
        int selectionEnd = editField.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                nnVar = new nn(document, editField.getPaint().getFontMetricsInt());
            } else {
                nnVar = new nn(j, editField.getPaint().getFontMetricsInt());
            }
            nnVar.cacheType = 3;
            spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
            editField.setText(editField.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editField.setSelection(length, length);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final boolean y() {
        return this.a.w1;
    }

    @Override
    public final void p() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void f(g1f g1fVar) {
    }

    @Override
    public final void m(rrc rrcVar) {
    }

    @Override
    public final void q(int i) {
    }

    @Override
    public final void r(ArrayList arrayList) {
    }

    @Override
    public final void x(long j) {
    }

    @Override
    public final void z(rrc rrcVar) {
    }

    @Override
    public final void c(Object obj, Object obj2) {
    }

    @Override
    public final void l(TLRPC.StickerSet stickerSet, x7c x7cVar, boolean z) {
    }

    @Override
    public final void t(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void w(View view, TLRPC.Document document, String str, Object obj, sa7 sa7Var, boolean z, int i) {
    }
}
