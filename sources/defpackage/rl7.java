package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rl7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public rl7(id7 id7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ep7 ep7Var, sr7 sr7Var) {
        this.a = (byte) 20;
        this.c = id7Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ep7Var;
        this.f = sr7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        v08 v08Var = (v08) this.b;
        r08 r08Var = (r08) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        v08Var.g.remove(r08Var);
        if (!r08Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                le9.s(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    v08Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = r08Var.b[i];
                if (r08Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    v08Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        t08 b = t08.b(v08Var.a);
                        String str4 = (String) v08Var.c.get(v08.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        s08 s08Var = b.f;
                        if (s08Var != null) {
                            cm.r(s08Var);
                        }
                        s08 s08Var2 = new s08(b, (byte) 0);
                        b.f = s08Var2;
                        cm.g3(s08Var2, 2000L);
                    } else {
                        v08Var.f.add(str3);
                    }
                    v08Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        kr9 kr9Var;
        kr9 kr9Var2;
        f71 f71Var;
        or9 or9Var = (or9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        jt1 jt1Var = or9Var.k1;
        if ((jt1Var.getCurrentView() instanceof nr9) && (f71Var = ((nr9) jt1Var.getCurrentView()).s) != null) {
            f71Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    ep7.s1(or9Var.a).n0(false);
                    kr9 kr9Var3 = or9Var.t1;
                    if (kr9Var3 != null) {
                        kr9Var3.e();
                        or9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (kr9Var2 = or9Var.t1) != null) {
                    kr9Var2.b();
                    or9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            jt1Var.E(jt1Var.b + 1);
            nr9 nr9Var = (nr9) jt1Var.getViewPages()[1];
            if (nr9Var != null) {
                qsc qscVar = nr9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    nr9Var.b = null;
                    nr9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    nr9Var.d = null;
                    qscVar.k3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    nr9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    nr9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    nr9Var.c = null;
                    nr9Var.d = null;
                    qscVar.k3.O(false);
                }
                if (charSequence != null) {
                    iq0 iq0Var = nr9Var.h;
                    ((TextView) iq0Var.b).setText(charSequence);
                    ((TextView) iq0Var.b).getText();
                    iq0Var.measure(View.MeasureSpec.makeMeasureSpec(cm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(120.0f), Integer.MIN_VALUE));
                    if (qscVar != null) {
                        qscVar.k3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!or9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = or9Var.s1;
                String charSequence2 = charSequence.toString();
                int i = zw1.Td;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (gl3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    S.presentFragment(new zw1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                kr9 kr9Var4 = or9Var.t1;
                if (kr9Var4 != null) {
                    kr9Var4.o();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (kr9Var = or9Var.t1) != null) {
                kr9Var.b();
            }
            or9Var.dismiss();
        }
    }

    private final void c() {
        Context context = (Context) this.c;
        f6c f6cVar = (f6c) this.d;
        or9 or9Var = new or9(context, f6cVar, 0L, (byte[]) this.e);
        or9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b);
        or9Var.t1 = new zpa((e) this.f, context, f6cVar, (ay9) this.h, (byte) 15);
        or9Var.show();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl7.run():void");
    }

    public rl7(nx0 nx0Var, File file, ee eeVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = nx0Var;
        this.f = file;
        this.c = eeVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public rl7(ug7 ug7Var, File file, AtomicBoolean atomicBoolean, ee eeVar, boolean[] zArr, kn1 kn1Var) {
        this.a = (byte) 19;
        this.b = ug7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = eeVar;
        this.e = zArr;
        this.h = kn1Var;
    }

    public rl7(lg8 lg8Var, TLRPC.TL_error tL_error, String str, qf8 qf8Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 26;
        this.b = lg8Var;
        this.c = tL_error;
        this.h = str;
        this.d = qf8Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public rl7(File file, File file2, boolean[] zArr, yvc yvcVar, ee eeVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = yvcVar;
        this.e = eeVar;
        this.h = zArr2;
    }

    public rl7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public rl7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public rl7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public rl7(Runnable[] runnableArr, boolean[] zArr, re3 re3Var, llc llcVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = re3Var;
        this.e = llcVar;
        this.h = str;
        this.f = jArr;
    }
}
