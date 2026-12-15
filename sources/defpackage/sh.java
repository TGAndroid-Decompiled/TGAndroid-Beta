package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class sh implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public sh(FrameLayout frameLayout, yxb yxbVar, vy0 vy0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, bg7 bg7Var) {
        this.c = frameLayout;
        this.d = yxbVar;
        this.e = vy0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = bg7Var;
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
                wu3 wu3Var = (wu3) obj2;
                akd akdVar = (akd) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                xw3 xw3Var = (xw3) wu3Var.c;
                int i2 = wu3Var.a;
                int i3 = wu3Var.b;
                Editable text = xw3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (dk.c(null, (oy7) obj4, (oy7) callback, (oy7) viewGroup, (oy7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new ks4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                vw3 vw3Var = xw3Var.U1;
                if (vw3Var != null) {
                    vw3Var.e();
                }
                ((vy0) akdVar.a).w0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                yxb yxbVar = (yxb) obj4;
                vy0 vy0Var = (vy0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                bg7 bg7Var = (bg7) obj;
                if (!dlc.h(dlc.t0).p()) {
                    new m41(frameLayout, yxbVar).Q(2131624214, 36, bm.Q2(hi6.M0(2131748215, null), -1, 2, new vc((byte) 1), null)).j();
                    return;
                }
                s06 I = s06.I(vy0Var.c, yxbVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new pl7(iArr2, iArr[i4], bg7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public sh(boolean[] zArr, oy7 oy7Var, oy7 oy7Var2, oy7 oy7Var3, oy7 oy7Var4, wu3 wu3Var, int[] iArr, akd akdVar) {
        this.c = zArr;
        this.d = oy7Var;
        this.e = oy7Var2;
        this.f = oy7Var3;
        this.h = oy7Var4;
        this.n = wu3Var;
        this.b = iArr;
        this.r = akdVar;
    }
}
