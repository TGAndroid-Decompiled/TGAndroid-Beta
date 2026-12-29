package defpackage;

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class k78 implements w44 {
    public final q78 a;

    public k78(q78 q78Var) {
        this.a = q78Var;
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
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j() {
        by3 editText = ((pje) this.a.n0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void k(String str) {
        pje pjeVar;
        by3 editText;
        lz3[] lz3VarArr;
        o74 o74Var = this.a.n0;
        if (!(o74Var instanceof pje) || (editText = (pjeVar = (pje) o74Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = oz3.m(str, pjeVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (lz3VarArr = (lz3[]) ((Spanned) m).getSpans(0, m.length(), lz3.class)) != null) {
                for (lz3 lz3Var : lz3VarArr) {
                    lz3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void n() {
        q78 q78Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, q78Var.m1, q78Var.getContext());
        String M0 = fj6.M0(2131751991, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131751992, null);
        alertDialog$Builder.j(fj6.M0(2131752022, null), new c18(this, (byte) 5));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.o();
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        nn nnVar;
        by3 editText = ((pje) this.a.n0).getEditText();
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                nnVar = new nn(document.id, 1.0f, editText.getPaint().getFontMetricsInt());
                nnVar.document = document;
            } else {
                nnVar = new nn(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final boolean y() {
        return false;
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
    public final void f(y4f y4fVar) {
    }

    @Override
    public final void h(int i) {
    }

    @Override
    public final void m(juc jucVar) {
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
    public final void z(juc jucVar) {
    }

    @Override
    public final void c(Object obj, Object obj2) {
    }

    @Override
    public final void l(TLRPC.StickerSet stickerSet, oac oacVar, boolean z) {
    }

    @Override
    public final void t(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void w(View view, TLRPC.Document document, String str, Object obj, yb7 yb7Var, boolean z, int i) {
    }
}
