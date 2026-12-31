package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class sk9 implements a34 {
    public final zk9 a;

    public sk9(zk9 zk9Var) {
        this.a = zk9Var;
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
        gk9 focusedEditTextOrNull;
        boolean z = false;
        zk9 zk9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = zk9Var.T.getFocusedEditTextOrNull()) != null) {
            zk9Var.V0 = focusedEditTextOrNull;
            zk9Var.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        if (i != 0) {
            z = true;
        }
        zk9Var.G0 = z;
        zk9Var.i0(z);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j() {
        gk9 A0 = this.a.A0();
        if (A0 == null || A0.length() == 0) {
            return false;
        }
        A0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void k(String str) {
        zk9 zk9Var = this.a;
        gk9 A0 = zk9Var.A0();
        if (A0 != null) {
            int B0 = zk9Var.B0(A0);
            try {
                CharSequence m = wx3.m(str, A0.getPaint().getFontMetricsInt(), false, null, 0);
                A0.setText(A0.getText().insert(B0, m));
                int length = B0 + m.length();
                A0.setSelection(length, length);
                if (A0 == zk9Var.V0) {
                    zk9Var.W0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final float n() {
        return 0.0f;
    }

    @Override
    public final void q(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override
    public final void t() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override
    public final void u(long j, TLRPC.Document document, String str, boolean z) {
        pn pnVar;
        zk9 zk9Var = this.a;
        gk9 A0 = zk9Var.A0();
        if (A0 != null) {
            int B0 = zk9Var.B0(A0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                if (document != null) {
                    pnVar = new pn(document, A0.getPaint().getFontMetricsInt());
                } else {
                    pnVar = new pn(j, A0.getPaint().getFontMetricsInt());
                }
                pnVar.cacheType = en.f();
                spannableString.setSpan(pnVar, 0, spannableString.length(), 33);
                A0.setText(A0.getText().insert(B0, spannableString));
                int length = B0 + spannableString.length();
                A0.setSelection(length, length);
                if (A0 == zk9Var.V0) {
                    zk9Var.W0 = length;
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
    public final void m() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void f(edf edfVar) {
    }

    @Override
    public final void l(szc szcVar) {
    }

    @Override
    public final void p(int i) {
    }

    @Override
    public final void x(long j) {
    }

    @Override
    public final void z(szc szcVar) {
    }

    @Override
    public final void c(Object obj, Object obj2) {
    }

    @Override
    public final void w(rzc rzcVar, q6c q6cVar, boolean z) {
    }

    @Override
    public final void s(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void v(View view, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, int i) {
    }
}
