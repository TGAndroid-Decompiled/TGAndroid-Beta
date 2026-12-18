package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class th implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public th(FrameLayout frameLayout, f6c f6cVar, jz0 jz0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, tl7 tl7Var) {
        this.c = frameLayout;
        this.d = f6cVar;
        this.e = jz0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = tl7Var;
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
                kx3 kx3Var = (kx3) obj2;
                sud sudVar = (sud) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                lz3 lz3Var = (lz3) kx3Var.c;
                int i2 = kx3Var.a;
                int i3 = kx3Var.b;
                Editable text = lz3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (ek.c(null, (s48) obj4, (s48) callback, (s48) viewGroup, (s48) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new hw4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                jz3 jz3Var = lz3Var.X1;
                if (jz3Var != null) {
                    jz3Var.i();
                }
                ((jz0) sudVar.b).z0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                f6c f6cVar = (f6c) obj4;
                jz0 jz0Var = (jz0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                tl7 tl7Var = (tl7) obj;
                if (!ztc.h(ztc.w0).p()) {
                    new d51(frameLayout, f6cVar).Q(2131624227, 36, cm.Q2(on6.M0(2131748179, null), -1, 2, new vc((byte) 1), null)).j();
                    return;
                }
                y56 I = y56.I(jz0Var.c, f6cVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new ir7(iArr2, iArr[i4], tl7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public th(boolean[] zArr, s48 s48Var, s48 s48Var2, s48 s48Var3, s48 s48Var4, kx3 kx3Var, int[] iArr, sud sudVar) {
        this.c = zArr;
        this.d = s48Var;
        this.e = s48Var2;
        this.f = s48Var3;
        this.h = s48Var4;
        this.n = kx3Var;
        this.b = iArr;
        this.r = sudVar;
    }
}
