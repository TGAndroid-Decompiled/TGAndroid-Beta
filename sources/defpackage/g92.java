package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class g92 implements v44 {
    public final h92 a;

    public g92(h92 h92Var) {
        this.a = h92Var;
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
        do9 focusedEditTextOrNull;
        boolean z = false;
        h92 h92Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = h92Var.N.getFocusedEditTextOrNull()) != null) {
            h92Var.U = focusedEditTextOrNull;
            h92Var.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        if (i != 0) {
            z = true;
        }
        h92Var.S = z;
        h92Var.k0();
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j() {
        do9 n0 = this.a.n0();
        if (n0 == null || n0.length() == 0) {
            return false;
        }
        n0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void k(String str) {
        h92 h92Var = this.a;
        do9 n0 = h92Var.n0();
        if (n0 != null) {
            int o0 = h92Var.o0(n0);
            try {
                CharSequence m = nz3.m(str, n0.getPaint().getFontMetricsInt(), false, null, 0);
                n0.setText(n0.getText().insert(o0, m));
                int length = o0 + m.length();
                n0.setSelection(length, length);
                if (n0 == h92Var.U) {
                    h92Var.V = length;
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
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        nn nnVar;
        h92 h92Var = this.a;
        do9 n0 = h92Var.n0();
        if (n0 != null) {
            int o0 = h92Var.o0(n0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                if (document != null) {
                    nnVar = new nn(document, n0.getPaint().getFontMetricsInt());
                } else {
                    nnVar = new nn(j, n0.getPaint().getFontMetricsInt());
                }
                nnVar.cacheType = cn.f();
                spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
                n0.setText(n0.getText().insert(o0, spannableString));
                int length = o0 + spannableString.length();
                n0.setSelection(length, length);
                if (n0 == h92Var.U) {
                    h92Var.V = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean y() {
        return this.a.S;
    }

    @Override
    public final void n() {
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
