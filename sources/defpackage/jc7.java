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

    public jc7(o47 o47Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, fg7 fg7Var, ui7 ui7Var) {
        this.a = (byte) 19;
        this.c = o47Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = fg7Var;
        this.f = ui7Var;
    }

    private final void a() {
        ag9 ag9Var;
        ag9 ag9Var2;
        o51 o51Var;
        fg9 fg9Var = (fg9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        vr1 vr1Var = fg9Var.h1;
        if ((vr1Var.getCurrentView() instanceof eg9) && (o51Var = ((eg9) vr1Var.getCurrentView()).s) != null) {
            o51Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    fg7.s1(fg9Var.a).n0(false);
                    ag9 ag9Var3 = fg9Var.q1;
                    if (ag9Var3 != null) {
                        ag9Var3.g();
                        fg9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (ag9Var2 = fg9Var.q1) != null) {
                    ag9Var2.e();
                    fg9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            vr1Var.E(vr1Var.b + 1);
            eg9 eg9Var = (eg9) vr1Var.getViewPages()[1];
            if (eg9Var != null) {
                qec qecVar = eg9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    eg9Var.b = null;
                    eg9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    eg9Var.d = null;
                    qecVar.g3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    eg9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    eg9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    eg9Var.c = null;
                    eg9Var.d = null;
                    qecVar.g3.O(false);
                }
                if (charSequence != null) {
                    uo0 uo0Var = eg9Var.h;
                    ((TextView) uo0Var.b).setText(charSequence);
                    ((TextView) uo0Var.b).getText();
                    uo0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), Integer.MIN_VALUE));
                    if (qecVar != null) {
                        qecVar.g3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!fg9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = fg9Var.p1;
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
                ag9 ag9Var4 = fg9Var.q1;
                if (ag9Var4 != null) {
                    ag9Var4.m();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (ag9Var = fg9Var.q1) != null) {
                ag9Var.e();
            }
            fg9Var.dismiss();
        }
    }

    private final void b() {
        dy9 dy9Var = (dy9) this.b;
        ArrayList arrayList = (ArrayList) this.f;
        fl6 fl6Var = (fl6) this.h;
        ArrayList arrayList2 = dy9Var.c;
        ArrayList arrayList3 = dy9Var.i;
        int i = dy9Var.a;
        fg7.s1(i).j4((ArrayList) this.c, true);
        fg7.s1(i).c4((ArrayList) this.d, true);
        vl.g(i).d((ArrayList) this.e);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            dy9Var.i(((Long) arrayList.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < fl6Var.m(); i3++) {
            long j = fl6Var.j(i3);
            z77 z77Var = new z77(dy9Var.a, (TLRPC.Message) fl6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                cy9 cy9Var = (cy9) arrayList3.get(i4);
                if (cy9Var.a == j) {
                    cy9Var.c = z77Var.e1();
                    cy9Var.d = z77Var;
                }
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                cy9 cy9Var2 = (cy9) arrayList2.get(i5);
                if (cy9Var2.a == j) {
                    cy9Var2.c = z77Var.e1();
                    cy9Var2.d = z77Var;
                }
            }
        }
        dy9Var.k();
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

    public jc7(h58 h58Var, TLRPC.TL_error tL_error, String str, o48 o48Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 24;
        this.b = h58Var;
        this.c = tL_error;
        this.h = str;
        this.d = o48Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public jc7(File file, File file2, boolean[] zArr, phc phcVar, hd hdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = phcVar;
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

    public jc7(Runnable[] runnableArr, boolean[] zArr, un3 un3Var, s7c s7cVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = un3Var;
        this.e = s7cVar;
        this.h = str;
        this.f = jArr;
    }
}
