package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class ti implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ti(FrameLayout frameLayout, h8c h8cVar, i01 i01Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, om7 om7Var) {
        this.c = frameLayout;
        this.d = h8cVar;
        this.e = i01Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = om7Var;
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
                sy3 sy3Var = (sy3) obj2;
                fxd fxdVar = (fxd) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                t04 t04Var = (t04) sy3Var.c;
                int i2 = sy3Var.a;
                int i3 = sy3Var.b;
                Editable text = t04Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (el.c(null, (h68) obj4, (h68) callback, (h68) viewGroup, (h68) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new lx4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                r04 r04Var = t04Var.X1;
                if (r04Var != null) {
                    r04Var.u();
                }
                ((i01) fxdVar.b).z0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                h8c h8cVar = (h8c) obj4;
                i01 i01Var = (i01) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                om7 om7Var = (om7) obj;
                if (!hwc.h(hwc.w0).p()) {
                    new d61(frameLayout, h8cVar).Q(2131624228, 36, cn.R2(xo6.M0(2131748133, null), -1, 2, new wd((byte) 1), null)).j();
                    return;
                }
                g76 I = g76.I(i01Var.c, h8cVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new us7(iArr2, iArr[i4], om7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public ti(boolean[] zArr, h68 h68Var, h68 h68Var2, h68 h68Var3, h68 h68Var4, sy3 sy3Var, int[] iArr, fxd fxdVar) {
        this.c = zArr;
        this.d = h68Var;
        this.e = h68Var2;
        this.f = h68Var3;
        this.h = h68Var4;
        this.n = sy3Var;
        this.b = iArr;
        this.r = fxdVar;
    }
}
