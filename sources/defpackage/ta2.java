package defpackage;

import android.widget.LinearLayout;
public final class ta2 extends LinearLayout implements ss7 {
    public wf0 a;
    public ke6 b;
    public int c;

    public final void a() {
        boolean z;
        wf0 wf0Var = this.a;
        int i = this.c;
        dpd r0 = cw6.e0(i).r0("tg_placeholders_android");
        if (r0 == null) {
            r0 = cw6.e0(i).p0("tg_placeholders_android");
        }
        dpd dpdVar = r0;
        if (dpdVar != null && dpdVar.documents.size() >= 3) {
            wf0Var.o(tq5.c(dpdVar.documents.get(2)), "104_104", "tgs", this.b, dpdVar);
            return;
        }
        cw6 e0 = cw6.e0(i);
        if (dpdVar == null) {
            z = true;
        } else {
            z = false;
        }
        e0.f1("tg_placeholders_android", false, z);
        wf0Var.setImageDrawable(this.b);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        ws7.f(this.c).b(this, ws7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.c).n(this, ws7.A0);
    }
}
