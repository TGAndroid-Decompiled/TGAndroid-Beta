package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class b14 implements o84 {
    public final e14 a;

    public b14(e14 e14Var) {
        this.a = e14Var;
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
        e14 e14Var = this.a;
        if (e14Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            e14Var.y = z;
            e14Var.C();
            j5b j5bVar = e14Var.f;
            if (j5bVar != null) {
                j5bVar.K();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        y04 y04Var = this.a.a;
        if (y04Var.length() == 0) {
            return false;
        }
        y04Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        y04 y04Var = this.a.a;
        int selectionEnd = y04Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = s24.m(str, y04Var.getPaint().getFontMetricsInt(), false, null, 0);
            y04Var.setText(y04Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            y04Var.setSelection(length, length);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void n() {
        e14 e14Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e14Var.P, e14Var.getContext());
        String M0 = uo6.M0(2131751991, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131751992, null);
        alertDialog$Builder.j(uo6.M0(2131752022, null), new yx3(this, (byte) 2));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        e eVar = e14Var.h;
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
            new a19((e) new lx0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new a19(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        co coVar;
        e14 e14Var = this.a;
        y04 y04Var = e14Var.a;
        int selectionEnd = y04Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                coVar = new co(document, y04Var.getPaint().getFontMetricsInt());
            } else {
                coVar = new co(j, y04Var.getPaint().getFontMetricsInt());
            }
            coVar.cacheType = e14Var.d.c;
            spannableString.setSpan(coVar, 0, spannableString.length(), 33);
            y04Var.setText(y04Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            y04Var.setSelection(length, length);
        } catch (Exception e) {
            rk4.g(e, true);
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
