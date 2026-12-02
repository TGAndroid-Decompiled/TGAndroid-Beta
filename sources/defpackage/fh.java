package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class fh implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public fh(FrameLayout frameLayout, stb stbVar, ky0 ky0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, rd7 rd7Var) {
        this.c = frameLayout;
        this.d = stbVar;
        this.e = ky0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = rd7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        int[] iArr = this.b;
        ViewGroup viewGroup = this.f;
        KeyEvent.Callback callback = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                yt3 yt3Var = (yt3) obj2;
                sfd sfdVar = (sfd) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                zv3 zv3Var = (zv3) yt3Var.c;
                int i2 = yt3Var.a;
                int i3 = yt3Var.b;
                Editable text = zv3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (qj.c(null, (fv7) obj4, (fv7) callback, (fv7) viewGroup, (fv7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new gr4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                xv3 xv3Var = zv3Var.U1;
                if (xv3Var != null) {
                    xv3Var.o();
                }
                ((ky0) sfdVar.a).w0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                stb stbVar = (stb) obj4;
                ky0 ky0Var = (ky0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                rd7 rd7Var = (rd7) obj;
                if (!ygc.h(ygc.t0).p()) {
                    new b41(frameLayout, stbVar).Q(2131624213, 36, ol.O2(pf6.M0(2131748240, null), -1, 2, new rc((byte) 1), null)).j();
                    return;
                }
                cy5 I = cy5.I(ky0Var.c, stbVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new fj7(iArr2, iArr[i4], rd7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public fh(boolean[] zArr, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, fv7 fv7Var4, yt3 yt3Var, int[] iArr, sfd sfdVar) {
        this.c = zArr;
        this.d = fv7Var;
        this.e = fv7Var2;
        this.f = fv7Var3;
        this.h = fv7Var4;
        this.n = yt3Var;
        this.b = iArr;
        this.r = sfdVar;
    }
}
