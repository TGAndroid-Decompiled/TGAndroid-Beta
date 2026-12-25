package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_sendVerifyPhoneCode;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ol7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ol7(ge7 ge7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, cq7 cq7Var, qs7 qs7Var) {
        this.a = (byte) 21;
        this.c = ge7Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = cq7Var;
        this.f = qs7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        w18 w18Var = (w18) this.b;
        r18 r18Var = (r18) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        w18Var.g.remove(r18Var);
        if (!r18Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                hd9.r(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    w18Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = r18Var.b[i];
                if (r18Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    w18Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        u18 b = u18.b(w18Var.a);
                        String str4 = (String) w18Var.c.get(w18.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        s18 s18Var = b.f;
                        if (s18Var != null) {
                            cn.r(s18Var);
                        }
                        s18 s18Var2 = new s18(b, (byte) 0);
                        b.f = s18Var2;
                        cn.h3(s18Var2, 2000L);
                    } else {
                        w18Var.f.add(str3);
                    }
                    w18Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        ((wg8) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (dg8) this.d, (TLObject) this.e, (TLMethod_account_sendVerifyPhoneCode) this.f);
    }

    private final void c() {
        cs9 cs9Var;
        cs9 cs9Var2;
        d81 d81Var;
        gs9 gs9Var = (gs9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        eu1 eu1Var = gs9Var.k1;
        if ((eu1Var.getCurrentView() instanceof fs9) && (d81Var = ((fs9) eu1Var.getCurrentView()).s) != null) {
            d81Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    cq7.w1(gs9Var.a).o0(false);
                    cs9 cs9Var3 = gs9Var.t1;
                    if (cs9Var3 != null) {
                        cs9Var3.f();
                        gs9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (cs9Var2 = gs9Var.t1) != null) {
                    cs9Var2.e();
                    gs9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            eu1Var.E(eu1Var.b + 1);
            fs9 fs9Var = (fs9) eu1Var.getViewPages()[1];
            if (fs9Var != null) {
                ptc ptcVar = fs9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    fs9Var.b = null;
                    fs9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    fs9Var.d = null;
                    ptcVar.j3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    fs9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    fs9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    fs9Var.c = null;
                    fs9Var.d = null;
                    ptcVar.j3.O(false);
                }
                if (charSequence != null) {
                    hr0 hr0Var = fs9Var.h;
                    ((TextView) hr0Var.b).setText(charSequence);
                    ((TextView) hr0Var.b).getText();
                    hr0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(120.0f), Integer.MIN_VALUE));
                    if (ptcVar != null) {
                        ptcVar.j3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!gs9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = gs9Var.s1;
                String charSequence2 = charSequence.toString();
                int i = wx1.Xd;
                e T = LaunchActivity.T();
                if (T != null) {
                    Bundle bundle = new Bundle();
                    if (im3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    T.presentFragment(new wx1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                cs9 cs9Var4 = gs9Var.t1;
                if (cs9Var4 != null) {
                    cs9Var4.l();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (cs9Var = gs9Var.t1) != null) {
                cs9Var.e();
            }
            gs9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ol7.run():void");
    }

    public ol7(ly0 ly0Var, File file, ef efVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = ly0Var;
        this.f = file;
        this.c = efVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public ol7(qh7 qh7Var, File file, AtomicBoolean atomicBoolean, ef efVar, boolean[] zArr, go1 go1Var) {
        this.a = (byte) 20;
        this.b = qh7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = efVar;
        this.e = zArr;
        this.h = go1Var;
    }

    public ol7(wg8 wg8Var, TLRPC.TL_error tL_error, String str, dg8 dg8Var, TLObject tLObject, TLMethod_account_sendVerifyPhoneCode tLMethod_account_sendVerifyPhoneCode) {
        this.a = (byte) 27;
        this.b = wg8Var;
        this.c = tL_error;
        this.h = str;
        this.d = dg8Var;
        this.e = tLObject;
        this.f = tLMethod_account_sendVerifyPhoneCode;
    }

    public ol7(File file, File file2, boolean[] zArr, cxc cxcVar, ef efVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = cxcVar;
        this.e = efVar;
        this.h = zArr2;
    }

    public ol7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public ol7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public ol7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ol7(Runnable[] runnableArr, boolean[] zArr, z63 z63Var, hmc hmcVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = z63Var;
        this.e = hmcVar;
        this.h = str;
        this.f = jArr;
    }
}
