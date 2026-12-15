package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class gx3 implements n44 {
    public final jx3 a;

    public gx3(jx3 jx3Var) {
        this.a = jx3Var;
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
        jx3 jx3Var = this.a;
        if (jx3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            jx3Var.y = z;
            jx3Var.C();
            jwa jwaVar = jx3Var.f;
            if (jwaVar != null) {
                jwaVar.K();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        cx3 cx3Var = this.a.a;
        if (cx3Var.length() == 0) {
            return false;
        }
        cx3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        cx3 cx3Var = this.a.a;
        int selectionEnd = cx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = oy3.m(str, cx3Var.getPaint().getFontMetricsInt(), false, null, 0);
            cx3Var.setText(cx3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            cx3Var.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void n() {
        jx3 jx3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jx3Var.M, jx3Var.getContext());
        String M0 = fi6.M0(2131752027, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131752028, null);
        alertDialog$Builder.j(fi6.M0(2131752058, null), new ex3(this, (byte) 0));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        e eVar = jx3Var.h;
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
            new ot8((e) new zv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new ot8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        bn bnVar;
        jx3 jx3Var = this.a;
        cx3 cx3Var = jx3Var.a;
        int selectionEnd = cx3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                bnVar = new bn(document, cx3Var.getPaint().getFontMetricsInt());
            } else {
                bnVar = new bn(j, cx3Var.getPaint().getFontMetricsInt());
            }
            bnVar.cacheType = jx3Var.d.c;
            spannableString.setSpan(bnVar, 0, spannableString.length(), 33);
            cx3Var.setText(cx3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            cx3Var.setSelection(length, length);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void g(dgc dgcVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, ta7 ta7Var, boolean z, int i) {
    }
}
