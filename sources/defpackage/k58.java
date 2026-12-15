package defpackage;

import android.text.SpannableString;
import android.text.Spanned;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class k58 implements p44 {
    public final r58 a;

    public k58(r58 r58Var) {
        this.a = r58Var;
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
        mx3 editText = ((wvb) this.a.k0).getEditText();
        if (editText == null || editText.length() == 0) {
            return false;
        }
        editText.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        wvb wvbVar;
        mx3 editText;
        ny3[] ny3VarArr;
        g74 g74Var = this.a.k0;
        if (!(g74Var instanceof wvb) || (editText = (wvbVar = (wvb) g74Var).getEditText()) == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = qy3.m(str, wvbVar.getFontMetricsInt(), false, null, 0);
            if ((m instanceof Spanned) && (ny3VarArr = (ny3[]) ((Spanned) m).getSpans(0, m.length(), ny3.class)) != null) {
                for (ny3 ny3Var : ny3VarArr) {
                    ny3Var.b = 0.85f;
                }
            }
            editText.setText(editText.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            editText.setSelection(length, length);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void n() {
        r58 r58Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, r58Var.h1, r58Var.getContext());
        String M0 = hi6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = hi6.M0(2131752028, null);
        alertDialog$Builder.j(hi6.M0(2131752058, null), new ts6(this, (byte) 27));
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        alertDialog$Builder.o();
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn bnVar;
        mx3 editText = ((wvb) this.a.k0).getEditText();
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
            bg4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void g(kgc kgcVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, wa7 wa7Var, boolean z, int i) {
    }
}
