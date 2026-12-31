package defpackage;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class bwa implements Runnable {
    public final byte a;
    public final zxa b;

    public bwa(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override
    public final void run() {
        ImageReceiver imageReceiver;
        fwc fwcVar;
        TLRPC.Document b;
        gxa gxaVar;
        String str;
        byte b2 = this.a;
        zxa zxaVar = this.b;
        switch (b2) {
            case 0:
                c41 Q = zxaVar.U0().Q(2131624305, 24, rf6.M0(2131749637, null));
                axa.a(Q);
                Q.j();
                return;
            case 1:
                Bundle bundle = new Bundle();
                long j = zxaVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == zhf.h(zxaVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                zxa.i2(new ProfileActivity(bundle, null));
                return;
            case 2:
                vxa vxaVar = zxaVar.Z1;
                k61 k61Var = zxaVar.e2;
                hxa hxaVar = zxaVar.M2.h;
                if (hxaVar != null && (gxaVar = hxaVar.c) != null) {
                    imageReceiver = ((jxa) gxaVar).d;
                } else {
                    imageReceiver = null;
                }
                wf0 wf0Var = vxaVar.d[0];
                if (imageReceiver != null && wf0Var != null && wf0Var.getImageReceiver() != null) {
                    a79 x = imageReceiver.x();
                    a79 x2 = wf0Var.getImageReceiver().x();
                    if (x2 != null) {
                        if (x != null) {
                            x2.P(false, x.p());
                        }
                    } else if (x != null) {
                        imageReceiver.f();
                        wf0Var.setImageDrawable(x);
                    }
                }
                vxaVar.b.setAlpha(1.0f);
                vxaVar.c.setAlpha(0.0f);
                if (zxaVar.o2 && zxaVar.T1 != null && zxaVar.D2 != null && zxaVar.w1() >= 0 && zxaVar.D2.b(zxaVar.w1()) >= 0) {
                    k61Var.setFilled(false);
                    int b3 = zxaVar.D2.b(zxaVar.w1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) rf6.M0(2131749721, null));
                    Object obj = zxaVar.D2.get(b3);
                    if ((obj instanceof etc) && (fwcVar = ((etc) obj).gift) != null && (b = roe.b(fwcVar)) != null) {
                        spannableStringBuilder.append((CharSequence) " e");
                        spannableStringBuilder.setSpan(new pn(b, k61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    k61Var.i(spannableStringBuilder, true, true);
                    k61Var.g(null, true);
                    k61Var.setOnClickListener(new sua(zxaVar, b3, (byte) 1));
                    return;
                }
                k61Var.setFilled(true);
                k61Var.i(rf6.M0(2131747363, null), true, true);
                k61Var.g(null, true);
                k61Var.setOnClickListener(new mua(zxaVar, (byte) 10));
                return;
            case 3:
                if (zxaVar.r1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(zxaVar.r1().title);
                    sb.append(" #");
                    str = zo6.m(zxaVar.r1().num, ',', sb);
                } else {
                    str = "";
                }
                c41 I = zxaVar.j().I(2131624053, rf6.M0(2131749715, null), pm.X2(rf6.a0(null, null, 2131749716, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                zl4 zl4Var = zxaVar.U1;
                if (zl4Var != null) {
                    zl4Var.c(true);
                    return;
                }
                return;
            default:
                zxaVar.m1.B0(((zxa) zxaVar.S2.d).R2.length - 1);
                return;
        }
    }
}
