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

    public ti(FrameLayout frameLayout, z6c z6cVar, h01 h01Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, xl7 xl7Var) {
        this.c = frameLayout;
        this.d = z6cVar;
        this.e = h01Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = xl7Var;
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
                qy3 qy3Var = (qy3) obj2;
                wvd wvdVar = (wvd) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                r04 r04Var = (r04) qy3Var.c;
                int i2 = qy3Var.a;
                int i3 = qy3Var.b;
                Editable text = r04Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (el.c(null, (t58) obj4, (t58) callback, (t58) viewGroup, (t58) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new jx4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                p04 p04Var = r04Var.X1;
                if (p04Var != null) {
                    p04Var.u();
                }
                ((h01) wvdVar.b).z0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                z6c z6cVar = (z6c) obj4;
                h01 h01Var = (h01) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                xl7 xl7Var = (xl7) obj;
                if (!yuc.h(yuc.w0).p()) {
                    new b61(frameLayout, z6cVar).Q(2131624228, 36, cn.R2(uo6.M0(2131748136, null), -1, 2, new wd((byte) 1), null)).j();
                    return;
                }
                d76 I = d76.I(h01Var.c, z6cVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new gs7(iArr2, iArr[i4], xl7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public ti(boolean[] zArr, t58 t58Var, t58 t58Var2, t58 t58Var3, t58 t58Var4, qy3 qy3Var, int[] iArr, wvd wvdVar) {
        this.c = zArr;
        this.d = t58Var;
        this.e = t58Var2;
        this.f = t58Var3;
        this.h = t58Var4;
        this.n = qy3Var;
        this.b = iArr;
        this.r = wvdVar;
    }
}
