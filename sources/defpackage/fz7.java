package defpackage;

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fz7 implements u24 {
    public final mz7 a;

    public fz7(mz7 mz7Var) {
        this.a = mz7Var;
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
        rv3 editText = ((tob) this.a.z0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        tob tobVar;
        rv3 editText;
        rw3[] rw3VarArr;
        m54 m54Var = this.a.z0;
        if (!(m54Var instanceof tob) || (editText = (tobVar = (tob) m54Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = uw3.m(str, tobVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (rw3VarArr = (rw3[]) ((Spanned) m).getSpans(0, m.length(), rw3.class)) != null) {
                for (rw3 rw3Var : rw3VarArr) {
                    rw3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void n() {
        mz7 mz7Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mz7Var.w1, mz7Var.getContext());
        String M0 = nd6.M0(2131752001, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131752002, null);
        alertDialog$Builder.j(nd6.M0(2131752032, null), new ez7(this, (byte) 0));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.o();
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        hn hnVar;
        rv3 editText = ((tob) this.a.z0).getEditText();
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
                hnVar = new hn(document.id, 1.0f, editText.getPaint().getFontMetricsInt());
                hnVar.document = document;
            } else {
                hnVar = new hn(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(hnVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            fd4.g(e, true);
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
    public final void g(e9c e9cVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z, int i) {
    }
}
