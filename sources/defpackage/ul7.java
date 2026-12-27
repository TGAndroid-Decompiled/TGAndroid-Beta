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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ul7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ul7(ne7 ne7Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, kq7 kq7Var, at7 at7Var) {
        this.a = (byte) 21;
        this.c = ne7Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = kq7Var;
        this.f = at7Var;
    }

    private final void a() {
        ArrayList<TLRPC.TL_textWithEntities> arrayList;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        e28 e28Var = (e28) this.b;
        a28 a28Var = (a28) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        String str = (String) this.h;
        e28Var.g.remove(a28Var);
        if (!a28Var.e) {
            if (tLObject instanceof TLRPC.TL_messages_translateResult) {
                arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
            } else {
                arrayList = null;
            }
            if (tL_error != null) {
                de9.r(tL_error.text, new StringBuilder("news translate: "));
                String str2 = tL_error.text;
                if (str2 != null && (str2.contains("QUOTA") || tL_error.text.contains("PREMIUM") || tL_error.text.contains("FLOOD"))) {
                    e28Var.l = true;
                }
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                String str3 = a28Var.b[i];
                if (a28Var.c.contains(str3)) {
                    TLRPC.Message message = (TLRPC.Message) arrayList2.get(i);
                    e28Var.e.remove(str3);
                    if (arrayList != null && i < arrayList.size()) {
                        tL_textWithEntities = arrayList.get(i);
                    } else {
                        tL_textWithEntities = null;
                    }
                    if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !TextUtils.equals(tL_textWithEntities.text, message.message)) {
                        message.translatedText = tL_textWithEntities;
                        message.translatedToLanguage = str;
                        c28 b = c28.b(e28Var.a);
                        String str4 = (String) e28Var.c.get(e28.g(message));
                        b.getClass();
                        ?? obj = new Object();
                        if (str4 == null) {
                            str4 = "";
                        }
                        obj.a = str4;
                        obj.b = tL_textWithEntities;
                        b.b.put(str3, obj);
                        b28 b28Var = b.f;
                        if (b28Var != null) {
                            an.r(b28Var);
                        }
                        b28 b28Var2 = new b28(b, (byte) 0);
                        b.f = b28Var2;
                        an.i3(b28Var2, 2000L);
                    } else {
                        e28Var.f.add(str3);
                    }
                    e28Var.b.a(message);
                }
            }
        }
    }

    private final void b() {
        ((rh8) this.b).G1((TLRPC.TL_error) this.c, (String) this.h, (yg8) this.d, (TLObject) this.e, (euc) this.f);
    }

    private final void c() {
        ws9 ws9Var;
        ws9 ws9Var2;
        z71 z71Var;
        zs9 zs9Var = (zs9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        zt1 zt1Var = zs9Var.k1;
        if ((zt1Var.getCurrentView() instanceof ys9) && (z71Var = ((ys9) zt1Var.getCurrentView()).s) != null) {
            z71Var.setLoading(false);
        }
        if (tLObject != null) {
            boolean z = tLObject instanceof tic;
            if (!z && !(tLObject instanceof p7c) && !(tLObject instanceof o7c)) {
                if (tLObject instanceof sic) {
                    kq7.w1(zs9Var.a).o0(false);
                    ws9 ws9Var3 = zs9Var.t1;
                    if (ws9Var3 != null) {
                        ws9Var3.j();
                        zs9Var.dismiss();
                        return;
                    }
                    return;
                } else if (((tLObject instanceof uic) || (tLObject instanceof q7c)) && (ws9Var2 = zs9Var.t1) != null) {
                    ws9Var2.f();
                    zs9Var.dismiss();
                    return;
                } else {
                    return;
                }
            }
            zt1Var.E(zt1Var.b + 1);
            ys9 ys9Var = (ys9) zt1Var.getViewPages()[1];
            if (ys9Var != null) {
                cee ceeVar = ys9Var.f;
                if (tLObject instanceof p7c) {
                    ys9Var.b = null;
                    ys9Var.c = (p7c) tLObject;
                    ys9Var.d = null;
                    ceeVar.j3.O(false);
                } else if (tLObject instanceof o7c) {
                    ys9Var.b((o7c) tLObject);
                } else if (z) {
                    ys9Var.b = (tic) tLObject;
                    ys9Var.c = null;
                    ys9Var.d = null;
                    ceeVar.j3.O(false);
                }
                if (charSequence != null) {
                    dr0 dr0Var = ys9Var.h;
                    ((TextView) dr0Var.b).setText(charSequence);
                    ((TextView) dr0Var.b).getText();
                    dr0Var.measure(View.MeasureSpec.makeMeasureSpec(an.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(120.0f), Integer.MIN_VALUE));
                    if (ceeVar != null) {
                        ceeVar.j3.O(true);
                    }
                }
            }
        } else if (tL_error != null) {
            if (!zs9Var.n1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                long j = zs9Var.s1;
                String charSequence2 = charSequence.toString();
                int i = rx1.Yd;
                e T = LaunchActivity.T();
                if (T != null) {
                    Bundle bundle = new Bundle();
                    if (dm3.D(j)) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putString("reportTitle", charSequence2);
                    bundle.putByteArray("reportOption", bArr);
                    bundle.putString("reportMessage", str);
                    T.presentFragment(new rx1(bundle));
                }
            } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                ws9 ws9Var4 = zs9Var.t1;
                if (ws9Var4 != null) {
                    ws9Var4.m();
                }
            } else if ("AD_EXPIRED".equals(tL_error.text) && (ws9Var = zs9Var.t1) != null) {
                ws9Var.f();
            }
            zs9Var.dismiss();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul7.run():void");
    }

    public ul7(hy0 hy0Var, File file, df dfVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = hy0Var;
        this.f = file;
        this.c = dfVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public ul7(vh7 vh7Var, File file, AtomicBoolean atomicBoolean, df dfVar, boolean[] zArr, co1 co1Var) {
        this.a = (byte) 20;
        this.b = vh7Var;
        this.f = file;
        this.c = atomicBoolean;
        this.d = dfVar;
        this.e = zArr;
        this.h = co1Var;
    }

    public ul7(rh8 rh8Var, TLRPC.TL_error tL_error, String str, yg8 yg8Var, TLObject tLObject, euc eucVar) {
        this.a = (byte) 27;
        this.b = rh8Var;
        this.c = tL_error;
        this.h = str;
        this.d = yg8Var;
        this.e = tLObject;
        this.f = eucVar;
    }

    public ul7(File file, File file2, boolean[] zArr, qhe qheVar, df dfVar, boolean[] zArr2) {
        this.a = (byte) 19;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = qheVar;
        this.e = dfVar;
        this.h = zArr2;
    }

    public ul7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public ul7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public ul7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public ul7(Runnable[] runnableArr, boolean[] zArr, t63 t63Var, t6e t6eVar, String str, long[] jArr) {
        this.a = (byte) 9;
        this.b = runnableArr;
        this.c = zArr;
        this.d = t63Var;
        this.e = t6eVar;
        this.h = str;
        this.f = jArr;
    }
}
