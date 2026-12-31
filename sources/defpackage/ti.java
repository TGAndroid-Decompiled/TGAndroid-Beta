package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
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

    public ti(FrameLayout frameLayout, wue wueVar, sy0 sy0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, ic7 ic7Var) {
        this.c = frameLayout;
        this.d = wueVar;
        this.e = sy0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = ic7Var;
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
                wt3 wt3Var = (wt3) obj2;
                jt2 jt2Var = (jt2) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                xv3 xv3Var = (xv3) wt3Var.c;
                int i2 = wt3Var.a;
                int i3 = wt3Var.b;
                Editable text = xv3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                ?? tLObject = new TLObject();
                tLObject.date = (int) (sk.c(null, (vv7) obj4, (vv7) callback, (vv7) viewGroup, (vv7) obj3) / 1000);
                mbi.a(tLObject, i);
                try {
                    text.setSpan(new tq4(text.subSequence(i2, i3).toString(), obj6, tLObject), i2, i3, 33);
                } catch (Exception unused) {
                }
                vv3 vv3Var = xv3Var.X1;
                if (vv3Var != null) {
                    vv3Var.l();
                }
                ((sy0) jt2Var.b).z0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                wue wueVar = (wue) obj4;
                sy0 sy0Var = (sy0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                ic7 ic7Var = (ic7) obj;
                if (!zhf.h(zhf.w0).p()) {
                    new j41(frameLayout, wueVar).Q(2131624228, 36, pm.S2(rf6.M0(2131748103, null), -1, 2, new ud((byte) 1), null)).j();
                    return;
                }
                wx5 I = wx5.I(sy0Var.c, wueVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new rg7(iArr2, iArr[i4], ic7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public ti(boolean[] zArr, vv7 vv7Var, vv7 vv7Var2, vv7 vv7Var3, vv7 vv7Var4, wt3 wt3Var, int[] iArr, jt2 jt2Var) {
        this.c = zArr;
        this.d = vv7Var;
        this.e = vv7Var2;
        this.f = vv7Var3;
        this.h = vv7Var4;
        this.n = wt3Var;
        this.b = iArr;
        this.r = jt2Var;
    }
}
