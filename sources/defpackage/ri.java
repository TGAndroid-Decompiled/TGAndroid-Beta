package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class ri implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ri(FrameLayout frameLayout, ule uleVar, dz0 dz0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, jg7 jg7Var) {
        this.c = frameLayout;
        this.d = uleVar;
        this.e = dz0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = jg7Var;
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
                mv3 mv3Var = (mv3) obj2;
                j75 j75Var = (j75) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                ox3 ox3Var = (ox3) mv3Var.c;
                int i2 = mv3Var.a;
                int i3 = mv3Var.b;
                Editable text = ox3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (qk.c(null, (c08) obj4, (c08) callback, (c08) viewGroup, (c08) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new ht4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                mx3 mx3Var = ox3Var.X1;
                if (mx3Var != null) {
                    mx3Var.l();
                }
                ((dz0) j75Var.b).z0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                ule uleVar = (ule) obj4;
                dz0 dz0Var = (dz0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                jg7 jg7Var = (jg7) obj;
                if (!t9f.h(t9f.w0).p()) {
                    new v41(frameLayout, uleVar).Q(2131624228, 36, nm.S2(fj6.M0(2131748103, null), -1, 2, new sd((byte) 1), null)).j();
                    return;
                }
                h16 I = h16.I(dz0Var.c, uleVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new qm7(iArr2, iArr[i4], jg7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public ri(boolean[] zArr, c08 c08Var, c08 c08Var2, c08 c08Var3, c08 c08Var4, mv3 mv3Var, int[] iArr, j75 j75Var) {
        this.c = zArr;
        this.d = c08Var;
        this.e = c08Var2;
        this.f = c08Var3;
        this.h = c08Var4;
        this.n = mv3Var;
        this.b = iArr;
        this.r = j75Var;
    }
}
