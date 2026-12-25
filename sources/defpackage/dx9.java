package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class dx9 implements o84 {
    public final kx9 a;

    public dx9(kx9 kx9Var) {
        this.a = kx9Var;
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
        kx9 kx9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = kx9Var.T.getFocusedEditTextOrNull()) != null) {
            kx9Var.V0 = focusedEditTextOrNull;
            kx9Var.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        if (i != 0) {
            z = true;
        }
        kx9Var.G0 = z;
        kx9Var.i0(z);
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        pw9 B0 = this.a.B0();
        if (B0 == null || B0.length() == 0) {
            return false;
        }
        B0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        kx9 kx9Var = this.a;
        pw9 B0 = kx9Var.B0();
        if (B0 != null) {
            int C0 = kx9Var.C0(B0);
            try {
                CharSequence m = s24.m(str, B0.getPaint().getFontMetricsInt(), false, null, 0);
                B0.setText(B0.getText().insert(C0, m));
                int length = C0 + m.length();
                B0.setSelection(length, length);
                if (B0 == kx9Var.V0) {
                    kx9Var.W0 = length;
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
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        co coVar;
        kx9 kx9Var = this.a;
        pw9 B0 = kx9Var.B0();
        if (B0 != null) {
            int C0 = kx9Var.C0(B0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                if (document != null) {
                    coVar = new co(document, B0.getPaint().getFontMetricsInt());
                } else {
                    coVar = new co(j, B0.getPaint().getFontMetricsInt());
                }
                coVar.cacheType = rn.f();
                spannableString.setSpan(coVar, 0, spannableString.length(), 33);
                B0.setText(B0.getText().insert(C0, spannableString));
                int length = C0 + spannableString.length();
                B0.setSelection(length, length);
                if (B0 == kx9Var.V0) {
                    kx9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean z() {
        return this.a.G0;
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
