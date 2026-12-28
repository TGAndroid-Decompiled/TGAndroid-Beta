package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class qo9 implements v44 {
    public final xo9 a;

    public qo9(xo9 xo9Var) {
        this.a = xo9Var;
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
        xo9 xo9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = xo9Var.T.getFocusedEditTextOrNull()) != null) {
            xo9Var.V0 = focusedEditTextOrNull;
            xo9Var.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        if (i != 0) {
            z = true;
        }
        xo9Var.G0 = z;
        xo9Var.j0(z);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j() {
        do9 B0 = this.a.B0();
        if (B0 == null || B0.length() == 0) {
            return false;
        }
        B0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void k(String str) {
        xo9 xo9Var = this.a;
        do9 B0 = xo9Var.B0();
        if (B0 != null) {
            int C0 = xo9Var.C0(B0);
            try {
                CharSequence m = nz3.m(str, B0.getPaint().getFontMetricsInt(), false, null, 0);
                B0.setText(B0.getText().insert(C0, m));
                int length = C0 + m.length();
                B0.setSelection(length, length);
                if (B0 == xo9Var.V0) {
                    xo9Var.W0 = length;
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
    public final void r(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override
    public final void u() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override
    public final void v(long j, TLRPC.Document document, String str, boolean z) {
        nn nnVar;
        xo9 xo9Var = this.a;
        do9 B0 = xo9Var.B0();
        if (B0 != null) {
            int C0 = xo9Var.C0(B0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                if (document != null) {
                    nnVar = new nn(document, B0.getPaint().getFontMetricsInt());
                } else {
                    nnVar = new nn(j, B0.getPaint().getFontMetricsInt());
                }
                nnVar.cacheType = cn.f();
                spannableString.setSpan(nnVar, 0, spannableString.length(), 33);
                B0.setText(B0.getText().insert(C0, spannableString));
                int length = C0 + spannableString.length();
                B0.setSelection(length, length);
                if (B0 == xo9Var.V0) {
                    xo9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean y() {
        return this.a.G0;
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
    public final void f(g1f g1fVar) {
    }

    @Override
    public final void m(rrc rrcVar) {
    }

    @Override
    public final void q(int i) {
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
