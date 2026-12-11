package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class do9 implements z34 {
    public final ko9 a;

    public do9(ko9 ko9Var) {
        this.a = ko9Var;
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
        ko9 ko9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = ko9Var.Q.getFocusedEditTextOrNull()) != null) {
            ko9Var.S0 = focusedEditTextOrNull;
            ko9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        if (i != 0) {
            z = true;
        }
        ko9Var.D0 = z;
        ko9Var.c0(z);
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        pn9 u0 = this.a.u0();
        if (u0 == null || u0.length() == 0) {
            return false;
        }
        u0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        ko9 ko9Var = this.a;
        pn9 u0 = ko9Var.u0();
        if (u0 != null) {
            int v0 = ko9Var.v0(u0);
            try {
                CharSequence m = ay3.m(str, u0.getPaint().getFontMetricsInt(), false, null, 0);
                u0.setText(u0.getText().insert(v0, m));
                int length = v0 + m.length();
                u0.setSelection(length, length);
                if (u0 == ko9Var.S0) {
                    ko9Var.T0 = length;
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
        an anVar;
        ko9 ko9Var = this.a;
        pn9 u0 = ko9Var.u0();
        if (u0 != null) {
            int v0 = ko9Var.v0(u0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                if (document != null) {
                    anVar = new an(document, u0.getPaint().getFontMetricsInt());
                } else {
                    anVar = new an(j, u0.getPaint().getFontMetricsInt());
                }
                anVar.cacheType = pm.f();
                spannableString.setSpan(anVar, 0, spannableString.length(), 33);
                u0.setText(u0.getText().insert(v0, spannableString));
                int length = v0 + spannableString.length();
                u0.setSelection(length, length);
                if (u0 == ko9Var.S0) {
                    ko9Var.T0 = length;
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
