package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_sendVerifyPhoneCode;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public gg7(u87 u87Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, pk7 pk7Var, en7 en7Var) {
        this.a = (byte) 20;
        this.c = u87Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = pk7Var;
        this.f = en7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        yv7 yv7Var = (yv7) this.b;
        uv7 uv7Var = (uv7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        yv7Var.g.remove(uv7Var);
        if (!uv7Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                nu9.s(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    yv7Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = uv7Var.b[i];
                if (uv7Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    yv7Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        wv7 b = wv7.b(yv7Var.a);
                        String str4 = (String) yv7Var.c.get(yv7.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        vv7 vv7Var = b.f;
                        if (vv7Var != null) {
                            bm.r(vv7Var);
                        }
                        vv7 vv7Var2 = new vv7(b, (byte) 0);
                        b.f = vv7Var2;
                        bm.h3(vv7Var2, 2000L);
                    } else {
                        yv7Var.f.add(str3);
                    }
                    yv7Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        im9 im9Var;
        im9 im9Var2;
        l61 l61Var;
        mm9 mm9Var = (mm9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        ks1 ks1Var = mm9Var.h1;
        if ((ks1Var.getCurrentView() instanceof lm9) && (l61Var = ((lm9) ks1Var.getCurrentView()).s) != null) {
            l61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    pk7.u1(mm9Var.a).n0(false);
                    im9 im9Var3 = mm9Var.q1;
                    if (im9Var3 != null) {
                        im9Var3.g();
                        mm9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (im9Var2 = mm9Var.q1) != null) {
                    im9Var2.d();
                    mm9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            ks1Var.E(ks1Var.b + 1);
            lm9 lm9Var = (lm9) ks1Var.getViewPages()[1];
            if (lm9Var != null) {
                pmc pmcVar = lm9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    lm9Var.b = null;
                    lm9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    lm9Var.d = null;
                    pmcVar.g3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    lm9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    lm9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    lm9Var.c = null;
                    lm9Var.d = null;
                    pmcVar.g3.O(false);
                }
                if (charSequence != null) {
                    qp0 qp0Var = lm9Var.h;
                    ((TextView) qp0Var.b).setText(charSequence);
                    ((TextView) qp0Var.b).getText();
                    qp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), Integer.MIN_VALUE));
                    if (pmcVar != null) {
                        pmcVar.g3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!mm9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = mm9Var.p1;
                String charSequence2 = charSequence.toString();
                int i = zv1.Sd;
                e T = LaunchActivity.T();
                if (T != null) {
                    Bundle bundle = new Bundle();
                    if (qi3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    T.presentFragment(new zv1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                im9 im9Var4 = mm9Var.q1;
                if (im9Var4 != null) {
                    im9Var4.l();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (im9Var = mm9Var.q1) != null) {
                im9Var.d();
            }
            mm9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg7.run():void");
    }

    public gg7(vw0 vw0Var, File file, de deVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = vw0Var;
        this.f = file;
        this.c = deVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public gg7(jb8 jb8Var, TLRPC.TL_error tL_error, String str, qa8 qa8Var, TLObject tLObject, TLMethod_account_sendVerifyPhoneCode tLMethod_account_sendVerifyPhoneCode) {
        this.a = (byte) 26;
        this.b = jb8Var;
        this.c = tL_error;
        this.h = str;
        this.d = qa8Var;
        this.e = tLObject;
        this.f = tLMethod_account_sendVerifyPhoneCode;
    }

    public gg7(File file, File file2, boolean[] zArr, cqc cqcVar, de deVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = cqcVar;
        this.e = deVar;
        this.h = zArr2;
    }

    public gg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public gg7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public gg7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public gg7(Runnable[] runnableArr, boolean[] zArr, ue3 ue3Var, rfc rfcVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = ue3Var;
        this.e = rfcVar;
        this.h = str;
        this.f = jArr;
    }
}
