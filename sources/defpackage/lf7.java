package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lf7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public lf7(d77 d77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, xi7 xi7Var, ml7 ml7Var) {
        this.a = (byte) 19;
        this.c = d77Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = xi7Var;
        this.f = ml7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fu7 fu7Var = (fu7) this.b;
        bu7 bu7Var = (bu7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        fu7Var.g.remove(bu7Var);
        if (!bu7Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                op9.s(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    fu7Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = bu7Var.b[i];
                if (bu7Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    fu7Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        du7 b = du7.b(fu7Var.a);
                        String str4 = (String) fu7Var.c.get(fu7.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        cu7 cu7Var = b.f;
                        if (cu7Var != null) {
                            bm.r(cu7Var);
                        }
                        cu7 cu7Var2 = new cu7(b, (byte) 0);
                        b.f = cu7Var2;
                        bm.g3(cu7Var2, 2000L);
                    } else {
                        fu7Var.f.add(str3);
                    }
                    fu7Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        oj9 oj9Var;
        oj9 oj9Var2;
        l61 l61Var;
        tj9 tj9Var = (tj9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        ts1 ts1Var = tj9Var.h1;
        if ((ts1Var.getCurrentView() instanceof sj9) && (l61Var = ((sj9) ts1Var.getCurrentView()).s) != null) {
            l61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    xi7.s1(tj9Var.a).n0(false);
                    oj9 oj9Var3 = tj9Var.q1;
                    if (oj9Var3 != null) {
                        oj9Var3.f();
                        tj9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (oj9Var2 = tj9Var.q1) != null) {
                    oj9Var2.d();
                    tj9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            ts1Var.E(ts1Var.b + 1);
            sj9 sj9Var = (sj9) ts1Var.getViewPages()[1];
            if (sj9Var != null) {
                gic gicVar = sj9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    sj9Var.b = null;
                    sj9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    sj9Var.d = null;
                    gicVar.h3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    sj9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    sj9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    sj9Var.c = null;
                    sj9Var.d = null;
                    gicVar.h3.O(false);
                }
                if (charSequence != null) {
                    rp0 rp0Var = sj9Var.h;
                    ((TextView) rp0Var.b).setText(charSequence);
                    ((TextView) rp0Var.b).getText();
                    rp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), Integer.MIN_VALUE));
                    if (gicVar != null) {
                        gicVar.h3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!tj9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = tj9Var.p1;
                String charSequence2 = charSequence.toString();
                int i = kw1.Md;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (gi3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    S.presentFragment(new kw1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                oj9 oj9Var4 = tj9Var.q1;
                if (oj9Var4 != null) {
                    oj9Var4.j();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (oj9Var = tj9Var.q1) != null) {
                oj9Var.d();
            }
            tj9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf7.run():void");
    }

    public lf7(zw0 zw0Var, File file, de deVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = zw0Var;
        this.f = file;
        this.c = deVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public lf7(w88 w88Var, TLRPC.TL_error tL_error, String str, e88 e88Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = w88Var;
        this.c = tL_error;
        this.h = str;
        this.d = e88Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public lf7(File file, File file2, boolean[] zArr, glc glcVar, de deVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = glcVar;
        this.e = deVar;
        this.h = zArr2;
    }

    public lf7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public lf7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public lf7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public lf7(Runnable[] runnableArr, boolean[] zArr, xo3 xo3Var, ebc ebcVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = xo3Var;
        this.e = ebcVar;
        this.h = str;
        this.f = jArr;
    }
}
