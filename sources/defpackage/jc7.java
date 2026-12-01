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

    public jc7(p47 p47Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, fg7 fg7Var, vi7 vi7Var) {
        this.a = (byte) 19;
        this.c = p47Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = fg7Var;
        this.f = vi7Var;
    }

    private final void a() {
        dg9 dg9Var;
        dg9 dg9Var2;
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
                    dg9 dg9Var3 = ig9Var.q1;
                    if (dg9Var3 != null) {
                        dg9Var3.h();
                        ig9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (dg9Var2 = ig9Var.q1) != null) {
                    dg9Var2.e();
                    ig9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            vr1Var.E(vr1Var.b + 1);
            hg9 hg9Var = (hg9) vr1Var.getViewPages()[1];
            if (hg9Var != null) {
                tec tecVar = hg9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    hg9Var.b = null;
                    hg9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    hg9Var.d = null;
                    tecVar.g3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    hg9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    hg9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    hg9Var.c = null;
                    hg9Var.d = null;
                    tecVar.g3.O(false);
                }
                if (charSequence != null) {
                    uo0 uo0Var = hg9Var.h;
                    ((TextView) uo0Var.b).setText(charSequence);
                    ((TextView) uo0Var.b).getText();
                    uo0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), Integer.MIN_VALUE));
                    if (tecVar != null) {
                        tecVar.g3.O(true);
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
                dg9 dg9Var4 = ig9Var.q1;
                if (dg9Var4 != null) {
                    dg9Var4.m();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (dg9Var = ig9Var.q1) != null) {
                dg9Var.e();
            }
            ig9Var.dismiss();
        }
    }

    private final void b() {
        gy9 gy9Var = (gy9) this.b;
        ArrayList arrayList = (ArrayList) this.f;
        gl6 gl6Var = (gl6) this.h;
        ArrayList arrayList2 = gy9Var.c;
        ArrayList arrayList3 = gy9Var.i;
        int i = gy9Var.a;
        fg7.s1(i).j4((ArrayList) this.c, true);
        fg7.s1(i).c4((ArrayList) this.d, true);
        vl.g(i).d((ArrayList) this.e);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            gy9Var.i(((Long) arrayList.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < gl6Var.m(); i3++) {
            long j = gl6Var.j(i3);
            a87 a87Var = new a87(gy9Var.a, (TLRPC.Message) gl6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                fy9 fy9Var = (fy9) arrayList3.get(i4);
                if (fy9Var.a == j) {
                    fy9Var.c = a87Var.e1();
                    fy9Var.d = a87Var;
                }
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                fy9 fy9Var2 = (fy9) arrayList2.get(i5);
                if (fy9Var2.a == j) {
                    fy9Var2.c = a87Var.e1();
                    fy9Var2.d = a87Var;
                }
            }
        }
        gy9Var.k();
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

    public jc7(j58 j58Var, TLRPC.TL_error tL_error, String str, r48 r48Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 24;
        this.b = j58Var;
        this.c = tL_error;
        this.h = str;
        this.d = r48Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public jc7(File file, File file2, boolean[] zArr, shc shcVar, hd hdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = shcVar;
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

    public jc7(Runnable[] runnableArr, boolean[] zArr, vn3 vn3Var, v7c v7cVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = vn3Var;
        this.e = v7cVar;
        this.h = str;
        this.f = jArr;
    }
}
