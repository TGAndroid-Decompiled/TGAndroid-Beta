package defpackage;

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class f78 implements o44 {
    public final l78 a;

    public f78(l78 l78Var) {
        this.a = l78Var;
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
    public final boolean c() {
        return false;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        ox3 editText = ((hyb) this.a.k0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        hyb hybVar;
        ox3 editText;
        py3[] py3VarArr;
        e74 e74Var = this.a.k0;
        if (!(e74Var instanceof hyb) || (editText = (hybVar = (hyb) e74Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = sy3.m(str, hybVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (py3VarArr = (py3[]) ((Spanned) m).getSpans(0, m.length(), py3.class)) != null) {
                for (py3 py3Var : py3VarArr) {
                    py3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void n() {
        l78 l78Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l78Var.j1, l78Var.getContext());
        String M0 = wi6.M0(2131752024, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131752025, null);
        alertDialog$Builder.j(wi6.M0(2131752055, null), new e78(this, (byte) 0));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn bnVar;
        ox3 editText = ((hyb) this.a.k0).getEditText();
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
                bnVar = new bn(document.id, 1.0f, editText.getPaint().getFontMetricsInt());
                bnVar.document = document;
            } else {
                bnVar = new bn(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void p() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void g(djc djcVar) {
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override
    public final void j(int i) {
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override
    public final void r(int i) {
    }

    @Override
    public final void s(ArrayList arrayList) {
    }

    @Override
    public final void y(long j) {
    }

    @Override
    public final void e(Object obj, Object obj2) {
    }

    @Override
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, bc7 bc7Var, boolean z, int i) {
    }
}
