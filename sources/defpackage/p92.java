package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p92 implements q44 {
    public final q92 a;

    public p92(q92 q92Var) {
        this.a = q92Var;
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
    public final void j(int i) {
        bp9 focusedEditTextOrNull;
        boolean z = false;
        q92 q92Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = q92Var.K.getFocusedEditTextOrNull()) != null) {
            q92Var.R = focusedEditTextOrNull;
            q92Var.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        if (i != 0) {
            z = true;
        }
        q92Var.P = z;
        q92Var.k0();
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        bp9 n0 = this.a.n0();
        if (n0 == null || n0.length() == 0) {
            return false;
        }
        n0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        q92 q92Var = this.a;
        bp9 n0 = q92Var.n0();
        if (n0 != null) {
            int o0 = q92Var.o0(n0);
            try {
                CharSequence m = ry3.m(str, n0.getPaint().getFontMetricsInt(), false, null, 0);
                n0.setText(n0.getText().insert(o0, m));
                int length = o0 + m.length();
                n0.setSelection(length, length);
                if (n0 == q92Var.R) {
                    q92Var.S = length;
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
        bn bnVar;
        q92 q92Var = this.a;
        bp9 n0 = q92Var.n0();
        if (n0 != null) {
            int o0 = q92Var.o0(n0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                if (document != null) {
                    bnVar = new bn(document, n0.getPaint().getFontMetricsInt());
                } else {
                    bnVar = new bn(j, n0.getPaint().getFontMetricsInt());
                }
                bnVar.cacheType = qm.f();
                spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                n0.setText(n0.getText().insert(o0, spannableString));
                int length = o0 + spannableString.length();
                n0.setSelection(length, length);
                if (n0 == q92Var.R) {
                    q92Var.S = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean z() {
        return this.a.P;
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
    public final void g(ogc ogcVar) {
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
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, za7 za7Var, boolean z, int i) {
    }
}
