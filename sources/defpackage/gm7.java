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
public final class gm7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public gm7(ve7 ve7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, pq7 pq7Var, et7 et7Var) {
        this.a = (byte) 21;
        this.c = ve7Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = pq7Var;
        this.f = et7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        j28 j28Var = (j28) this.b;
        f28 f28Var = (f28) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        j28Var.g.remove(f28Var);
        if (!f28Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                dg9.s(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    j28Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = f28Var.b[i];
                if (f28Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    j28Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        h28 b = h28.b(j28Var.a);
                        String str4 = (String) j28Var.c.get(j28.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        g28 g28Var = b.f;
                        if (g28Var != null) {
                            cn.r(g28Var);
                        }
                        g28 g28Var2 = new g28(b, (byte) 0);
                        b.f = g28Var2;
                        cn.h3(g28Var2, 2000L);
                    } else {
                        j28Var.f.add(str3);
                    }
                    j28Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        ((wh8) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (dh8) this.d, (TLObject) this.e, (TLMethod_account_sendVerifyPhoneCode) this.f);
    }

    private final void c() {
        ct9 ct9Var;
        ct9 ct9Var2;
        f81 f81Var;
        gt9 gt9Var = (gt9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        gu1 gu1Var = gt9Var.k1;
        if ((gu1Var.getCurrentView() instanceof ft9) && (f81Var = ((ft9) gu1Var.getCurrentView()).s) != null) {
            f81Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    pq7.v1(gt9Var.a).n0(false);
                    ct9 ct9Var3 = gt9Var.t1;
                    if (ct9Var3 != null) {
                        ct9Var3.f();
                        gt9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (ct9Var2 = gt9Var.t1) != null) {
                    ct9Var2.e();
                    gt9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            gu1Var.E(gu1Var.b + 1);
            ft9 ft9Var = (ft9) gu1Var.getViewPages()[1];
            if (ft9Var != null) {
                yuc yucVar = ft9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    ft9Var.b = null;
                    ft9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    ft9Var.d = null;
                    yucVar.j3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    ft9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    ft9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    ft9Var.c = null;
                    ft9Var.d = null;
                    yucVar.j3.O(false);
                }
                if (charSequence != null) {
                    ir0 ir0Var = ft9Var.h;
                    ((TextView) ir0Var.b).setText(charSequence);
                    ((TextView) ir0Var.b).getText();
                    ir0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(120.0f), Integer.MIN_VALUE));
                    if (yucVar != null) {
                        yucVar.j3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!gt9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = gt9Var.s1;
                String charSequence2 = charSequence.toString();
                int i = yx1.Xd;
                e T = LaunchActivity.T();
                if (T != null) {
                    Bundle bundle = new Bundle();
                    if (km3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    T.presentFragment(new yx1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                ct9 ct9Var4 = gt9Var.t1;
                if (ct9Var4 != null) {
                    ct9Var4.l();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (ct9Var = gt9Var.t1) != null) {
                ct9Var.e();
            }
            gt9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gm7.run():void");
    }

    public gm7(my0 my0Var, File file, ef efVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = my0Var;
        this.f = file;
        this.c = efVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public gm7(fi7 fi7Var, File file, AtomicBoolean atomicBoolean, ef efVar, boolean[] zArr, io1 io1Var) {
        this.a = (byte) 20;
        this.b = fi7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = efVar;
        this.e = zArr;
        this.h = io1Var;
    }

    public gm7(wh8 wh8Var, TLRPC.TL_error tL_error, String str, dh8 dh8Var, TLObject tLObject, TLMethod_account_sendVerifyPhoneCode tLMethod_account_sendVerifyPhoneCode) {
        this.a = (byte) 27;
        this.b = wh8Var;
        this.c = tL_error;
        this.h = str;
        this.d = dh8Var;
        this.e = tLObject;
        this.f = tLMethod_account_sendVerifyPhoneCode;
    }

    public gm7(File file, File file2, boolean[] zArr, kyc kycVar, ef efVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = kycVar;
        this.e = efVar;
        this.h = zArr2;
    }

    public gm7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public gm7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public gm7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public gm7(Runnable[] runnableArr, boolean[] zArr, b73 b73Var, pnc pncVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = b73Var;
        this.e = pncVar;
        this.h = str;
        this.f = jArr;
    }
}
