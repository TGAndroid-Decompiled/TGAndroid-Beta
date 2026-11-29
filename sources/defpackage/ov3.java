package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ov3 implements u24 {
    public final qv3 a;

    public ov3(qv3 qv3Var) {
        this.a = qv3Var;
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
        qv3 qv3Var = this.a;
        if (qv3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            qv3Var.y = z;
            qv3Var.y();
            rpa rpaVar = qv3Var.f;
            if (rpaVar != null) {
                rpaVar.R();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        lv3 lv3Var = this.a.a;
        if (lv3Var.length() == 0) {
            return false;
        }
        lv3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        lv3 lv3Var = this.a.a;
        int selectionEnd = lv3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = uw3.m(str, lv3Var.getPaint().getFontMetricsInt(), false, null, 0);
            lv3Var.setText(lv3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            lv3Var.setSelection(length, length);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void n() {
        qv3 qv3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qv3Var.N, qv3Var.getContext());
        String M0 = nd6.M0(2131752001, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131752002, null);
        alertDialog$Builder.j(nd6.M0(2131752032, null), new ks3(this, (byte) 2));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        e eVar = qv3Var.h;
        if (eVar != null) {
            eVar.showDialog(ieVar);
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
            new jn8((e) new qv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new jn8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        hn hnVar;
        qv3 qv3Var = this.a;
        lv3 lv3Var = qv3Var.a;
        int selectionEnd = lv3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                hnVar = new hn(document, lv3Var.getPaint().getFontMetricsInt());
            } else {
                hnVar = new hn(j, lv3Var.getPaint().getFontMetricsInt());
            }
            hnVar.cacheType = qv3Var.d.c;
            spannableString.setSpan(hnVar, 0, spannableString.length(), 33);
            lv3Var.setText(lv3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            lv3Var.setSelection(length, length);
        } catch (Exception e) {
            fd4.g(e, true);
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
    public final void g(e9c e9cVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z, int i) {
    }
}
