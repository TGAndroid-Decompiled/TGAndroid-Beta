package defpackage;

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class a08 implements b24 {
    public final h08 a;

    public a08(h08 h08Var) {
        this.a = h08Var;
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
        wu3 editText = ((ppb) this.a.z0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        ppb ppbVar;
        wu3 editText;
        yv3[] yv3VarArr;
        t44 t44Var = this.a.z0;
        if (!(t44Var instanceof ppb) || (editText = (ppbVar = (ppb) t44Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = bw3.m(str, ppbVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (yv3VarArr = (yv3[]) ((Spanned) m).getSpans(0, m.length(), yv3.class)) != null) {
                for (yv3 yv3Var : yv3VarArr) {
                    yv3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void n() {
        h08 h08Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h08Var.w1, h08Var.getContext());
        String M0 = xd6.M0(2131752025, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131752026, null);
        alertDialog$Builder.j(xd6.M0(2131752056, null), new fp6(this, (byte) 27));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.o();
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        hm hmVar;
        wu3 editText = ((ppb) this.a.z0).getEditText();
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
                hmVar = new hm(document.id, 1.0f, editText.getPaint().getFontMetricsInt());
                hmVar.document = document;
            } else {
                hmVar = new hm(j, 1.0f, editText.getPaint().getFontMetricsInt());
            }
            spannableString.setSpan(hmVar, 0, spannableString.length(), 33);
            editText.setText(editText.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void g(aac aacVar) {
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override
    public final void j(int i) {
    }

    @Override
    public final void p() {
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
    public final void t() {
    }

    @Override
    public final void v() {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, w67 w67Var, boolean z, int i) {
    }
}
