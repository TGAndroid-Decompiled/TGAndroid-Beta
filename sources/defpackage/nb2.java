package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nb2 implements o84 {
    public final ob2 a;

    public nb2(ob2 ob2Var) {
        this.a = ob2Var;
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
    public final boolean d() {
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
    public final void j(int i) {
        pw9 focusedEditTextOrNull;
        boolean z = false;
        ob2 ob2Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = ob2Var.N.getFocusedEditTextOrNull()) != null) {
            ob2Var.U = focusedEditTextOrNull;
            ob2Var.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        if (i != 0) {
            z = true;
        }
        ob2Var.S = z;
        ob2Var.j0();
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        pw9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        ob2 ob2Var = this.a;
        pw9 m0 = ob2Var.m0();
        if (m0 != null) {
            int n0 = ob2Var.n0(m0);
            try {
                CharSequence m = s24.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == ob2Var.U) {
                    ob2Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        co coVar;
        ob2 ob2Var = this.a;
        pw9 m0 = ob2Var.m0();
        if (m0 != null) {
            int n0 = ob2Var.n0(m0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                if (document != null) {
                    coVar = new co(document, m0.getPaint().getFontMetricsInt());
                } else {
                    coVar = new co(j, m0.getPaint().getFontMetricsInt());
                }
                coVar.cacheType = rn.f();
                spannableString.setSpan(coVar, 0, spannableString.length(), 33);
                m0.setText(m0.getText().insert(n0, spannableString));
                int length = n0 + spannableString.length();
                m0.setSelection(length, length);
                if (m0 == ob2Var.U) {
                    ob2Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean z() {
        return this.a.S;
    }

    @Override
    public final void n() {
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
    public final void g(aqc aqcVar) {
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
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
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, mh7 mh7Var, boolean z, int i) {
    }
}
