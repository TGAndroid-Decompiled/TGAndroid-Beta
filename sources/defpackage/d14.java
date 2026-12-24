package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class d14 implements q84 {
    public final g14 a;

    public d14(g14 g14Var) {
        this.a = g14Var;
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
        boolean z;
        g14 g14Var = this.a;
        if (g14Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            g14Var.y = z;
            g14Var.C();
            i6b i6bVar = g14Var.f;
            if (i6bVar != null) {
                i6bVar.K();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        a14 a14Var = this.a.a;
        if (a14Var.length() == 0) {
            return false;
        }
        a14Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        a14 a14Var = this.a.a;
        int selectionEnd = a14Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = u24.m(str, a14Var.getPaint().getFontMetricsInt(), false, null, 0);
            a14Var.setText(a14Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            a14Var.setSelection(length, length);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void n() {
        g14 g14Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g14Var.P, g14Var.getContext());
        String M0 = xo6.M0(2131751991, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131751992, null);
        alertDialog$Builder.j(xo6.M0(2131752022, null), new ay3(this, (byte) 2));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        e eVar = g14Var.h;
        if (eVar != null) {
            eVar.showDialog(efVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new z19((e) new mx0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new z19(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        co coVar;
        g14 g14Var = this.a;
        a14 a14Var = g14Var.a;
        int selectionEnd = a14Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                coVar = new co(document, a14Var.getPaint().getFontMetricsInt());
            } else {
                coVar = new co(j, a14Var.getPaint().getFontMetricsInt());
            }
            coVar.cacheType = g14Var.d.c;
            spannableString.setSpan(coVar, 0, spannableString.length(), 33);
            a14Var.setText(a14Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            a14Var.setSelection(length, length);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void t() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void g(jrc jrcVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, bi7 bi7Var, boolean z, int i) {
    }
}
