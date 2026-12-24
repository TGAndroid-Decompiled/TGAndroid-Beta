package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class lr9 implements o44 {
    public final sr9 a;

    public lr9(sr9 sr9Var) {
        this.a = sr9Var;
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
        wq9 focusedEditTextOrNull;
        boolean z = false;
        sr9 sr9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = sr9Var.Q.getFocusedEditTextOrNull()) != null) {
            sr9Var.S0 = focusedEditTextOrNull;
            sr9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        if (i != 0) {
            z = true;
        }
        sr9Var.D0 = z;
        sr9Var.b0(z);
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        wq9 u0 = this.a.u0();
        if (u0 == null || u0.length() == 0) {
            return false;
        }
        u0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        sr9 sr9Var = this.a;
        wq9 u0 = sr9Var.u0();
        if (u0 != null) {
            int v0 = sr9Var.v0(u0);
            try {
                CharSequence m = sy3.m(str, u0.getPaint().getFontMetricsInt(), false, null, 0);
                u0.setText(u0.getText().insert(v0, m));
                int length = v0 + m.length();
                u0.setSelection(length, length);
                if (u0 == sr9Var.S0) {
                    sr9Var.T0 = length;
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
        bn bnVar;
        sr9 sr9Var = this.a;
        wq9 u0 = sr9Var.u0();
        if (u0 != null) {
            int v0 = sr9Var.v0(u0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                if (document != null) {
                    bnVar = new bn(document, u0.getPaint().getFontMetricsInt());
                } else {
                    bnVar = new bn(j, u0.getPaint().getFontMetricsInt());
                }
                bnVar.cacheType = qm.f();
                spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
                u0.setText(u0.getText().insert(v0, spannableString));
                int length = v0 + spannableString.length();
                u0.setSelection(length, length);
                if (u0 == sr9Var.S0) {
                    sr9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean z() {
        return this.a.D0;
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
    public final void g(djc djcVar) {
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
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, bc7 bc7Var, boolean z, int i) {
    }
}
