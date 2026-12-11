package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class p92 implements z34 {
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
        pn9 focusedEditTextOrNull;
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
        q92Var.j0();
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        pn9 m0 = this.a.m0();
        if (m0 == null || m0.length() == 0) {
            return false;
        }
        m0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        q92 q92Var = this.a;
        pn9 m0 = q92Var.m0();
        if (m0 != null) {
            int n0 = q92Var.n0(m0);
            try {
                CharSequence m = ay3.m(str, m0.getPaint().getFontMetricsInt(), false, null, 0);
                m0.setText(m0.getText().insert(n0, m));
                int length = n0 + m.length();
                m0.setSelection(length, length);
                if (m0 == q92Var.R) {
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
        an anVar;
        q92 q92Var = this.a;
        pn9 m0 = q92Var.m0();
        if (m0 != null) {
            int n0 = q92Var.n0(m0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                if (document != null) {
                    anVar = new an(document, m0.getPaint().getFontMetricsInt());
                } else {
                    anVar = new an(j, m0.getPaint().getFontMetricsInt());
                }
                anVar.cacheType = pm.f();
                spannableString.setSpan(anVar, 0, spannableString.length(), 33);
                m0.setText(m0.getText().insert(n0, spannableString));
                int length = n0 + spannableString.length();
                m0.setSelection(length, length);
                if (m0 == q92Var.R) {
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
    public final void g(kec kecVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, y97 y97Var, boolean z, int i) {
    }
}
