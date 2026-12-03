package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class lw3 implements t34 {
    public final ow3 a;

    public lw3(ow3 ow3Var) {
        this.a = ow3Var;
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
        boolean z;
        ow3 ow3Var = this.a;
        if (ow3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            ow3Var.y = z;
            ow3Var.C();
            psa psaVar = ow3Var.f;
            if (psaVar != null) {
                psaVar.S();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        hw3 hw3Var = this.a.a;
        if (hw3Var.length() == 0) {
            return false;
        }
        hw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        hw3 hw3Var = this.a.a;
        int selectionEnd = hw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = tx3.m(str, hw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            hw3Var.setText(hw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            hw3Var.setSelection(length, length);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void n() {
        ow3 ow3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ow3Var.M, ow3Var.getContext());
        String M0 = qf6.M0(2131752025, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131752026, null);
        alertDialog$Builder.j(qf6.M0(2131752056, null), new jw3(this, (byte) 0));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        e eVar = ow3Var.h;
        if (eVar != null) {
            eVar.showDialog(qdVar);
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
            new dq8((e) new pv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new dq8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        pm pmVar;
        ow3 ow3Var = this.a;
        hw3 hw3Var = ow3Var.a;
        int selectionEnd = hw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                pmVar = new pm(document, hw3Var.getPaint().getFontMetricsInt());
            } else {
                pmVar = new pm(j, hw3Var.getPaint().getFontMetricsInt());
            }
            pmVar.cacheType = ow3Var.d.c;
            spannableString.setSpan(pmVar, 0, spannableString.length(), 33);
            hw3Var.setText(hw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            hw3Var.setSelection(length, length);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void g(bcc bccVar) {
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
    public final void t() {
    }

    @Override
    public final void v() {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, q87 q87Var, boolean z, int i) {
    }
}
