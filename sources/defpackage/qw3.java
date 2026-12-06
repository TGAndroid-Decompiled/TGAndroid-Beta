package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class qw3 implements x34 {
    public final tw3 a;

    public qw3(tw3 tw3Var) {
        this.a = tw3Var;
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
        tw3 tw3Var = this.a;
        if (tw3Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            tw3Var.y = z;
            tw3Var.C();
            kua kuaVar = tw3Var.f;
            if (kuaVar != null) {
                kuaVar.K();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        mw3 mw3Var = this.a.a;
        if (mw3Var.length() == 0) {
            return false;
        }
        mw3Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        mw3 mw3Var = this.a.a;
        int selectionEnd = mw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = yx3.m(str, mw3Var.getPaint().getFontMetricsInt(), false, null, 0);
            mw3Var.setText(mw3Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            mw3Var.setSelection(length, length);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void n() {
        tw3 tw3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tw3Var.M, tw3Var.getContext());
        String M0 = fg6.M0(2131752026, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131752027, null);
        alertDialog$Builder.j(fg6.M0(2131752057, null), new ow3(this, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        e eVar = tw3Var.h;
        if (eVar != null) {
            eVar.showDialog(wdVar);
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
            new tr8((e) new uv0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new tr8(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        um umVar;
        tw3 tw3Var = this.a;
        mw3 mw3Var = tw3Var.a;
        int selectionEnd = mw3Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                umVar = new um(document, mw3Var.getPaint().getFontMetricsInt());
            } else {
                umVar = new um(j, mw3Var.getPaint().getFontMetricsInt());
            }
            umVar.cacheType = tw3Var.d.c;
            spannableString.setSpan(umVar, 0, spannableString.length(), 33);
            mw3Var.setText(mw3Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            mw3Var.setSelection(length, length);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void g(vdc vdcVar) {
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
    public final void x(View view, TLRPC.Document document, String str, Object obj, g97 g97Var, boolean z, int i) {
    }
}
