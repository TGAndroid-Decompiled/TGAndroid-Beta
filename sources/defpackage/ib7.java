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
public final class ib7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ib7(q37 q37Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ef7 ef7Var, uh7 uh7Var) {
        this.a = (byte) 19;
        this.c = q37Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ef7Var;
        this.f = uh7Var;
    }

    private final void a() {
        af9 af9Var;
        af9 af9Var2;
        d51 d51Var;
        ef9 ef9Var = (ef9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        kr1 kr1Var = ef9Var.l1;
        if ((kr1Var.getCurrentView() instanceof df9) && (d51Var = ((df9) kr1Var.getCurrentView()).s) != null) {
            d51Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    ef7.s1(ef9Var.a).n0(false);
                    af9 af9Var3 = ef9Var.u1;
                    if (af9Var3 != null) {
                        af9Var3.f();
                        ef9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (af9Var2 = ef9Var.u1) != null) {
                    af9Var2.d();
                    ef9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            kr1Var.F(kr1Var.b + 1);
            df9 df9Var = (df9) kr1Var.getViewPages()[1];
            if (df9Var != null) {
                odc odcVar = df9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    df9Var.b = null;
                    df9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    df9Var.d = null;
                    odcVar.g3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    df9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    df9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    df9Var.c = null;
                    df9Var.d = null;
                    odcVar.g3.O(false);
                }
                if (charSequence != null) {
                    jo0 jo0Var = df9Var.h;
                    ((TextView) jo0Var.b).setText(charSequence);
                    ((TextView) jo0Var.b).getText();
                    jo0Var.measure(View.MeasureSpec.makeMeasureSpec(hl.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(120.0f), Integer.MIN_VALUE));
                    if (odcVar != null) {
                        odcVar.g3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!ef9Var.o1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = ef9Var.t1;
                String charSequence2 = charSequence.toString();
                int i = cv1.Ed;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (ig3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    S.presentFragment(new cv1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                af9 af9Var4 = ef9Var.u1;
                if (af9Var4 != null) {
                    af9Var4.i();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (af9Var = ef9Var.u1) != null) {
                af9Var.d();
            }
            ef9Var.dismiss();
        }
    }

    private final void b() {
        ex9 ex9Var = (ex9) this.b;
        ArrayList arrayList = (ArrayList) this.f;
        ik6 ik6Var = (ik6) this.h;
        ArrayList arrayList2 = ex9Var.c;
        ArrayList arrayList3 = ex9Var.i;
        int i = ex9Var.a;
        ef7.s1(i).j4((ArrayList) this.c, true);
        ef7.s1(i).c4((ArrayList) this.d, true);
        wl.g(i).d((ArrayList) this.e);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ex9Var.i(((Long) arrayList.get(i2)).longValue());
        }
        for (int i3 = 0; i3 < ik6Var.m(); i3++) {
            long j = ik6Var.j(i3);
            a77 a77Var = new a77(ex9Var.a, (TLRPC.Message) ik6Var.n(i3), null, null, null, null, null, false, false, 0L, false, false, true, 0);
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                dx9 dx9Var = (dx9) arrayList3.get(i4);
                if (dx9Var.a == j) {
                    dx9Var.c = a77Var.e1();
                    dx9Var.d = a77Var;
                }
            }
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                dx9 dx9Var2 = (dx9) arrayList2.get(i5);
                if (dx9Var2.a == j) {
                    dx9Var2.c = a77Var.e1();
                    dx9Var2.d = a77Var;
                }
            }
        }
        ex9Var.k();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib7.run():void");
    }

    public ib7(rv0 rv0Var, File file, id idVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = rv0Var;
        this.f = file;
        this.c = idVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public ib7(g48 g48Var, TLRPC.TL_error tL_error, String str, o38 o38Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 24;
        this.b = g48Var;
        this.c = tL_error;
        this.h = str;
        this.d = o38Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public ib7(File file, File file2, boolean[] zArr, ngc ngcVar, id idVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = ngcVar;
        this.e = idVar;
        this.h = zArr2;
    }

    public ib7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public ib7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public ib7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ib7(Runnable[] runnableArr, boolean[] zArr, cn3 cn3Var, q6c q6cVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = cn3Var;
        this.e = q6cVar;
        this.h = str;
        this.f = jArr;
    }
}
