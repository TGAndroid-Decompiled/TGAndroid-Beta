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
public final class bd7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public bd7(h57 h57Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, yg7 yg7Var, oj7 oj7Var) {
        this.a = (byte) 19;
        this.c = h57Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = yg7Var;
        this.f = oj7Var;
    }

    private final void a() {
        tg9 tg9Var;
        tg9 tg9Var2;
        a61 a61Var;
        xg9 xg9Var = (xg9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        is1 is1Var = xg9Var.h1;
        if ((is1Var.getCurrentView() instanceof wg9) && (a61Var = ((wg9) is1Var.getCurrentView()).s) != null) {
            a61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    yg7.s1(xg9Var.a).n0(false);
                    tg9 tg9Var3 = xg9Var.q1;
                    if (tg9Var3 != null) {
                        tg9Var3.g();
                        xg9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (tg9Var2 = xg9Var.q1) != null) {
                    tg9Var2.e();
                    xg9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            is1Var.D(is1Var.b + 1);
            wg9 wg9Var = (wg9) is1Var.getViewPages()[1];
            if (wg9Var != null) {
                pfc pfcVar = wg9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    wg9Var.b = null;
                    wg9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    wg9Var.d = null;
                    pfcVar.g3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    wg9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    wg9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    wg9Var.c = null;
                    wg9Var.d = null;
                    pfcVar.g3.O(false);
                }
                if (charSequence != null) {
                    gp0 gp0Var = wg9Var.h;
                    ((TextView) gp0Var.b).setText(charSequence);
                    ((TextView) gp0Var.b).getText();
                    gp0Var.measure(View.MeasureSpec.makeMeasureSpec(ol.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(120.0f), Integer.MIN_VALUE));
                    if (pfcVar != null) {
                        pfcVar.g3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!xg9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = xg9Var.p1;
                String charSequence2 = charSequence.toString();
                int i = bw1.Ed;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (uh3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    S.presentFragment(new bw1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                tg9 tg9Var4 = xg9Var.q1;
                if (tg9Var4 != null) {
                    tg9Var4.j();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (tg9Var = xg9Var.q1) != null) {
                tg9Var.e();
            }
            xg9Var.dismiss();
        }
    }

    private final void b() {
        wy9 wy9Var = (wy9) this.b;
        ArrayList arrayList = (ArrayList) this.f;
        zl6 zl6Var = (zl6) this.h;
        ArrayList arrayList2 = wy9Var.c;
        ArrayList arrayList3 = wy9Var.i;
        int i = wy9Var.a;
        yg7.s1(i).i4((ArrayList) this.c, true);
        yg7.s1(i).b4((ArrayList) this.d, true);
        dm.g(i).d((ArrayList) this.e);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wy9Var.i(((Long) arrayList.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < zl6Var.m(); i3++) {
            long j = zl6Var.j(i3);
            s87 s87Var = new s87(wy9Var.a, (TLRPC.Message) zl6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                vy9 vy9Var = (vy9) arrayList3.get(i4);
                if (vy9Var.a == j) {
                    vy9Var.c = s87Var.e1();
                    vy9Var.d = s87Var;
                }
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                vy9 vy9Var2 = (vy9) arrayList2.get(i5);
                if (vy9Var2.a == j) {
                    vy9Var2.c = s87Var.e1();
                    vy9Var2.d = s87Var;
                }
            }
        }
        wy9Var.k();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd7.run():void");
    }

    public bd7(ow0 ow0Var, File file, pd pdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = ow0Var;
        this.f = file;
        this.c = pdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public bd7(a68 a68Var, TLRPC.TL_error tL_error, String str, h58 h58Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 24;
        this.b = a68Var;
        this.c = tL_error;
        this.h = str;
        this.d = h58Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public bd7(File file, File file2, boolean[] zArr, pic picVar, pd pdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = picVar;
        this.e = pdVar;
        this.h = zArr2;
    }

    public bd7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public bd7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public bd7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public bd7(Runnable[] runnableArr, boolean[] zArr, no3 no3Var, p8c p8cVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = no3Var;
        this.e = p8cVar;
        this.h = str;
        this.f = jArr;
    }
}
