package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jc7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public jc7(o47 o47Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, fg7 fg7Var, vi7 vi7Var) {
        this.a = (byte) 19;
        this.c = o47Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = fg7Var;
        this.f = vi7Var;
    }

    private final void a() {
        eg9 eg9Var;
        eg9 eg9Var2;
        o51 o51Var;
        ig9 ig9Var = (ig9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        vr1 vr1Var = ig9Var.h1;
        if ((vr1Var.getCurrentView() instanceof hg9) && (o51Var = ((hg9) vr1Var.getCurrentView()).s) != null) {
            o51Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    fg7.s1(ig9Var.a).n0(false);
                    eg9 eg9Var3 = ig9Var.q1;
                    if (eg9Var3 != null) {
                        eg9Var3.g();
                        ig9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (eg9Var2 = ig9Var.q1) != null) {
                    eg9Var2.e();
                    ig9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            vr1Var.E(vr1Var.b + 1);
            hg9 hg9Var = (hg9) vr1Var.getViewPages()[1];
            if (hg9Var != null) {
                vec vecVar = hg9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    hg9Var.b = null;
                    hg9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    hg9Var.d = null;
                    vecVar.g3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    hg9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    hg9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    hg9Var.c = null;
                    hg9Var.d = null;
                    vecVar.g3.O(false);
                }
                if (charSequence != null) {
                    uo0 uo0Var = hg9Var.h;
                    ((TextView) uo0Var.b).setText(charSequence);
                    ((TextView) uo0Var.b).getText();
                    uo0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), Integer.MIN_VALUE));
                    if (vecVar != null) {
                        vecVar.g3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!ig9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = ig9Var.p1;
                String charSequence2 = charSequence.toString();
                int i = ov1.Ed;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (bh3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    S.presentFragment(new ov1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                eg9 eg9Var4 = ig9Var.q1;
                if (eg9Var4 != null) {
                    eg9Var4.m();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (eg9Var = ig9Var.q1) != null) {
                eg9Var.e();
            }
            ig9Var.dismiss();
        }
    }

    private final void b() {
        hy9 hy9Var = (hy9) this.b;
        ArrayList arrayList = (ArrayList) this.f;
        fl6 fl6Var = (fl6) this.h;
        ArrayList arrayList2 = hy9Var.c;
        ArrayList arrayList3 = hy9Var.i;
        int i = hy9Var.a;
        fg7.s1(i).j4((ArrayList) this.c, true);
        fg7.s1(i).c4((ArrayList) this.d, true);
        vl.g(i).d((ArrayList) this.e);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            hy9Var.i(((Long) arrayList.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < fl6Var.m(); i3++) {
            long j = fl6Var.j(i3);
            z77 z77Var = new z77(hy9Var.a, (TLRPC.Message) fl6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                gy9 gy9Var = (gy9) arrayList3.get(i4);
                if (gy9Var.a == j) {
                    gy9Var.c = z77Var.e1();
                    gy9Var.d = z77Var;
                }
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                gy9 gy9Var2 = (gy9) arrayList2.get(i5);
                if (gy9Var2.a == j) {
                    gy9Var2.c = z77Var.e1();
                    gy9Var2.d = z77Var;
                }
            }
        }
        hy9Var.k();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc7.run():void");
    }

    public jc7(cw0 cw0Var, File file, hd hdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = cw0Var;
        this.f = file;
        this.c = hdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public jc7(l58 l58Var, TLRPC.TL_error tL_error, String str, s48 s48Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 24;
        this.b = l58Var;
        this.c = tL_error;
        this.h = str;
        this.d = s48Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public jc7(File file, File file2, boolean[] zArr, vhc vhcVar, hd hdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = vhcVar;
        this.e = hdVar;
        this.h = zArr2;
    }

    public jc7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public jc7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public jc7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public jc7(Runnable[] runnableArr, boolean[] zArr, un3 un3Var, x7c x7cVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = un3Var;
        this.e = x7cVar;
        this.h = str;
        this.f = jArr;
    }
}
