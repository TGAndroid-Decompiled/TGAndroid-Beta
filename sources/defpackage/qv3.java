package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class qv3 implements x24 {
    public final tv3 a;

    public qv3(tv3 tv3Var) {
        this.a = tv3Var;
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
        tv3 tv3Var = this.a;
        if (tv3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            tv3Var.y = z;
            tv3Var.C();
            wra wraVar = tv3Var.f;
            if (wraVar != null) {
                wraVar.R();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        mv3 mv3Var = this.a.a;
        if (mv3Var.length() == 0) {
            return false;
        }
        mv3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        mv3 mv3Var = this.a.a;
        int selectionEnd = mv3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = yw3.m(str, mv3Var.getPaint().getFontMetricsInt(), false, null, 0);
            mv3Var.setText(mv3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            mv3Var.setSelection(length, length);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void n() {
        tv3 tv3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tv3Var.M, tv3Var.getContext());
        String M0 = ue6.M0(2131752025, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131752026, null);
        alertDialog$Builder.j(ue6.M0(2131752056, null), new ov3(this, (byte) 0));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        e eVar = tv3Var.h;
        if (eVar != null) {
            eVar.showDialog(hdVar);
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
            new op8((e) new cv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new op8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        gm gmVar;
        tv3 tv3Var = this.a;
        mv3 mv3Var = tv3Var.a;
        int selectionEnd = mv3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                gmVar = new gm(document, mv3Var.getPaint().getFontMetricsInt());
            } else {
                gmVar = new gm(j, mv3Var.getPaint().getFontMetricsInt());
            }
            gmVar.cacheType = tv3Var.d.c;
            spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
            mv3Var.setText(mv3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            mv3Var.setSelection(length, length);
        } catch (Exception e) {
            zd4.g(e, true);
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
    public final void g(ibc ibcVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, int i) {
    }
}
