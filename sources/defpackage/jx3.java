package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class jx3 implements q44 {
    public final mx3 a;

    public jx3(mx3 mx3Var) {
        this.a = mx3Var;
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
        mx3 mx3Var = this.a;
        if (mx3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            mx3Var.y = z;
            mx3Var.C();
            pwa pwaVar = mx3Var.f;
            if (pwaVar != null) {
                pwaVar.K();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        fx3 fx3Var = this.a.a;
        if (fx3Var.length() == 0) {
            return false;
        }
        fx3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        fx3 fx3Var = this.a.a;
        int selectionEnd = fx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = ry3.m(str, fx3Var.getPaint().getFontMetricsInt(), false, null, 0);
            fx3Var.setText(fx3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            fx3Var.setSelection(length, length);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void n() {
        mx3 mx3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mx3Var.M, mx3Var.getContext());
        String M0 = ki6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131752028, null);
        alertDialog$Builder.j(ki6.M0(2131752058, null), new hx3(this, (byte) 0));
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        e eVar = mx3Var.h;
        if (eVar != null) {
            eVar.showDialog(deVar);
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
            new ut8((e) new zv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new ut8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn bnVar;
        mx3 mx3Var = this.a;
        fx3 fx3Var = mx3Var.a;
        int selectionEnd = fx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                bnVar = new bn(document, fx3Var.getPaint().getFontMetricsInt());
            } else {
                bnVar = new bn(j, fx3Var.getPaint().getFontMetricsInt());
            }
            bnVar.cacheType = mx3Var.d.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            fx3Var.setText(fx3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            fx3Var.setSelection(length, length);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void g(ogc ogcVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, za7 za7Var, boolean z, int i) {
    }
}
