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
public final class nd7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public nd7(t57 t57Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, kh7 kh7Var, ak7 ak7Var) {
        this.a = (byte) 19;
        this.c = t57Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = kh7Var;
        this.f = ak7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ts7 ts7Var = (ts7) this.b;
        ps7 ps7Var = (ps7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        ts7Var.g.remove(ps7Var);
        if (!ps7Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                io9.r(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    ts7Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = ps7Var.b[i];
                if (ps7Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    ts7Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        rs7 b = rs7.b(ts7Var.a);
                        String str4 = (String) ts7Var.c.get(ts7.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        qs7 qs7Var = b.f;
                        if (qs7Var != null) {
                            pl.r(qs7Var);
                        }
                        qs7 qs7Var2 = new qs7(b, (byte) 0);
                        b.f = qs7Var2;
                        pl.f3(qs7Var2, 2000L);
                    } else {
                        ts7Var.f.add(str3);
                    }
                    ts7Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        zh9 zh9Var;
        zh9 zh9Var2;
        b61 b61Var;
        di9 di9Var = (di9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        is1 is1Var = di9Var.h1;
        if ((is1Var.getCurrentView() instanceof ci9) && (b61Var = ((ci9) is1Var.getCurrentView()).s) != null) {
            b61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    kh7.s1(di9Var.a).n0(false);
                    zh9 zh9Var3 = di9Var.q1;
                    if (zh9Var3 != null) {
                        zh9Var3.f();
                        di9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (zh9Var2 = di9Var.q1) != null) {
                    zh9Var2.d();
                    di9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            is1Var.D(is1Var.b + 1);
            ci9 ci9Var = (ci9) is1Var.getViewPages()[1];
            if (ci9Var != null) {
                fhc fhcVar = ci9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    ci9Var.b = null;
                    ci9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    ci9Var.d = null;
                    fhcVar.g3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    ci9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    ci9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    ci9Var.c = null;
                    ci9Var.d = null;
                    fhcVar.g3.O(false);
                }
                if (charSequence != null) {
                    hp0 hp0Var = ci9Var.h;
                    ((TextView) hp0Var.b).setText(charSequence);
                    ((TextView) hp0Var.b).getText();
                    hp0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(120.0f), Integer.MIN_VALUE));
                    if (fhcVar != null) {
                        fhcVar.g3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!di9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = di9Var.p1;
                String charSequence2 = charSequence.toString();
                int i = bw1.Md;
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
                zh9 zh9Var4 = di9Var.q1;
                if (zh9Var4 != null) {
                    zh9Var4.n();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (zh9Var = di9Var.q1) != null) {
                zh9Var.d();
            }
            di9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd7.run():void");
    }

    public nd7(pw0 pw0Var, File file, qd qdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = pw0Var;
        this.f = file;
        this.c = qdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public nd7(k78 k78Var, TLRPC.TL_error tL_error, String str, s68 s68Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = k78Var;
        this.c = tL_error;
        this.h = str;
        this.d = s68Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public nd7(File file, File file2, boolean[] zArr, fkc fkcVar, qd qdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = fkcVar;
        this.e = qdVar;
        this.h = zArr2;
    }

    public nd7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public nd7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public nd7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public nd7(Runnable[] runnableArr, boolean[] zArr, oo3 oo3Var, eac eacVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = oo3Var;
        this.e = eacVar;
        this.h = str;
        this.f = jArr;
    }
}
