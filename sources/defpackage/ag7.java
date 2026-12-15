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
public final class ag7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ag7(q77 q77Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, mj7 mj7Var, am7 am7Var) {
        this.a = (byte) 19;
        this.c = q77Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = mj7Var;
        this.f = am7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        tu7 tu7Var = (tu7) this.b;
        pu7 pu7Var = (pu7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        tu7Var.g.remove(pu7Var);
        if (!pu7Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                qs9.r(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    tu7Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = pu7Var.b[i];
                if (pu7Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    tu7Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        ru7 b = ru7.b(tu7Var.a);
                        String str4 = (String) tu7Var.c.get(tu7.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        qu7 qu7Var = b.f;
                        if (qu7Var != null) {
                            bm.r(qu7Var);
                        }
                        qu7 qu7Var2 = new qu7(b, (byte) 0);
                        b.f = qu7Var2;
                        bm.g3(qu7Var2, 2000L);
                    } else {
                        tu7Var.f.add(str3);
                    }
                    tu7Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        lk9 lk9Var;
        lk9 lk9Var2;
        o61 o61Var;
        pk9 pk9Var = (pk9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        rs1 rs1Var = pk9Var.h1;
        if ((rs1Var.getCurrentView() instanceof ok9) && (o61Var = ((ok9) rs1Var.getCurrentView()).s) != null) {
            o61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    mj7.s1(pk9Var.a).n0(false);
                    lk9 lk9Var3 = pk9Var.q1;
                    if (lk9Var3 != null) {
                        lk9Var3.g();
                        pk9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (lk9Var2 = pk9Var.q1) != null) {
                    lk9Var2.d();
                    pk9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            rs1Var.E(rs1Var.b + 1);
            ok9 ok9Var = (ok9) rs1Var.getViewPages()[1];
            if (ok9Var != null) {
                yjc yjcVar = ok9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    ok9Var.b = null;
                    ok9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    ok9Var.d = null;
                    yjcVar.h3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    ok9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    ok9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    ok9Var.c = null;
                    ok9Var.d = null;
                    yjcVar.h3.O(false);
                }
                if (charSequence != null) {
                    sp0 sp0Var = ok9Var.h;
                    ((TextView) sp0Var.b).setText(charSequence);
                    ((TextView) sp0Var.b).getText();
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), Integer.MIN_VALUE));
                    if (yjcVar != null) {
                        yjcVar.h3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!pk9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = pk9Var.p1;
                String charSequence2 = charSequence.toString();
                int i = gw1.Pd;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (si3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    S.presentFragment(new gw1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                lk9 lk9Var4 = pk9Var.q1;
                if (lk9Var4 != null) {
                    lk9Var4.k();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (lk9Var = pk9Var.q1) != null) {
                lk9Var.d();
            }
            pk9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag7.run():void");
    }

    public ag7(zw0 zw0Var, File file, de deVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = zw0Var;
        this.f = file;
        this.c = deVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public ag7(s98 s98Var, TLRPC.TL_error tL_error, String str, y88 y88Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = s98Var;
        this.c = tL_error;
        this.h = str;
        this.d = y88Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public ag7(File file, File file2, boolean[] zArr, zmc zmcVar, de deVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = zmcVar;
        this.e = deVar;
        this.h = zArr2;
    }

    public ag7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public ag7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public ag7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ag7(Runnable[] runnableArr, boolean[] zArr, lp3 lp3Var, adc adcVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = lp3Var;
        this.e = adcVar;
        this.h = str;
        this.f = jArr;
    }
}
