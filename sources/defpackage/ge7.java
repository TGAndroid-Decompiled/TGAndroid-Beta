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
public final class ge7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ge7(z57 z57Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, qh7 qh7Var, gk7 gk7Var) {
        this.a = (byte) 19;
        this.c = z57Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = qh7Var;
        this.f = gk7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        at7 at7Var = (at7) this.b;
        ws7 ws7Var = (ws7) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        at7Var.g.remove(ws7Var);
        if (!ws7Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                to9.s(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    at7Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = ws7Var.b[i];
                if (ws7Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    at7Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        ys7 b = ys7.b(at7Var.a);
                        String str4 = (String) at7Var.c.get(at7.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        xs7 xs7Var = b.f;
                        if (xs7Var != null) {
                            ul.r(xs7Var);
                        }
                        xs7 xs7Var2 = new xs7(b, (byte) 0);
                        b.f = xs7Var2;
                        ul.f3(xs7Var2, 2000L);
                    } else {
                        at7Var.f.add(str3);
                    }
                    at7Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        ki9 ki9Var;
        ki9 ki9Var2;
        g61 g61Var;
        oi9 oi9Var = (oi9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        os1 os1Var = oi9Var.h1;
        if ((os1Var.getCurrentView() instanceof ni9) && (g61Var = ((ni9) os1Var.getCurrentView()).s) != null) {
            g61Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
            if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
                if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                    qh7.s1(oi9Var.a).n0(false);
                    ki9 ki9Var3 = oi9Var.q1;
                    if (ki9Var3 != null) {
                        ki9Var3.f();
                        oi9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (ki9Var2 = oi9Var.q1) != null) {
                    ki9Var2.d();
                    oi9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            os1Var.E(os1Var.b + 1);
            ni9 ni9Var = (ni9) os1Var.getViewPages()[1];
            if (ni9Var != null) {
                mhc mhcVar = ni9Var.f;
                if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                    ni9Var.b = null;
                    ni9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                    ni9Var.d = null;
                    mhcVar.h3.O(false);
                } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                    ni9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
                } else if (z) {
                    ni9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                    ni9Var.c = null;
                    ni9Var.d = null;
                    mhcVar.h3.O(false);
                }
                if (charSequence != null) {
                    mp0 mp0Var = ni9Var.h;
                    ((TextView) mp0Var.b).setText(charSequence);
                    ((TextView) mp0Var.b).getText();
                    mp0Var.measure(View.MeasureSpec.makeMeasureSpec(ul.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(120.0f), Integer.MIN_VALUE));
                    if (mhcVar != null) {
                        mhcVar.h3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!oi9Var.k1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = oi9Var.p1;
                String charSequence2 = charSequence.toString();
                int i = gw1.Md;
                e S = LaunchActivity.S();
                if (S != null) {
                    Bundle bundle = new Bundle();
                    if (ai3.D(j)) {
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
                ki9 ki9Var4 = oi9Var.q1;
                if (ki9Var4 != null) {
                    ki9Var4.j();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (ki9Var = oi9Var.q1) != null) {
                ki9Var.d();
            }
            oi9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge7.run():void");
    }

    public ge7(uw0 uw0Var, File file, wd wdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = uw0Var;
        this.f = file;
        this.c = wdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public ge7(r78 r78Var, TLRPC.TL_error tL_error, String str, z68 z68Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 25;
        this.b = r78Var;
        this.c = tL_error;
        this.h = str;
        this.d = z68Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public ge7(File file, File file2, boolean[] zArr, mkc mkcVar, wd wdVar, boolean[] zArr2) {
        this.a = (byte) 18;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = mkcVar;
        this.e = wdVar;
        this.h = zArr2;
    }

    public ge7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public ge7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public ge7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ge7(Runnable[] runnableArr, boolean[] zArr, uo3 uo3Var, kac kacVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = uo3Var;
        this.e = kacVar;
        this.h = str;
        this.f = jArr;
    }
}
