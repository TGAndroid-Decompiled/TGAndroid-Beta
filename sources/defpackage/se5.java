package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.Wallet.c;
public final class se5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public se5(au1 au1Var, boolean[] zArr, String str, LinearLayout linearLayout, ArrayList arrayList, String str2, boc bocVar, o8 o8Var, ArrayList arrayList2) {
        this.a = (byte) 5;
        this.b = au1Var;
        this.h = zArr;
        this.c = str;
        this.e = linearLayout;
        this.d = arrayList;
        this.n = str2;
        this.r = bocVar;
        this.s = o8Var;
        this.f = arrayList2;
    }

    @Override
    public final void run() {
        String str;
        boolean z;
        b57 b57Var;
        long X;
        boolean z2;
        boolean z3;
        boolean z4;
        View view;
        String A0;
        y47 y47Var = null;
        boolean z5 = false;
        switch (this.a) {
            case 0:
                wf5 wf5Var = (wf5) this.b;
                pd5 pd5Var = (pd5) this.h;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                String str2 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                JSONArray jSONArray = (JSONArray) this.n;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.r;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.s;
                ai2 ai2Var = (ai2) this.f;
                wf5Var.getClass();
                try {
                    cm.f3(new rl7((Object) wf5Var, str2, (Object) bArr, (Object) wf5.s(pd5Var, tonconnectsession, str2, bArr, jSONArray, tL_urlAuthResultRequest.domain, null, tonconnectchallenge, wf5Var.f.getCurrentTime()), (Object) ai2Var, (Object) tonconnectsession, (byte) 14));
                    return;
                } catch (Exception e) {
                    ai2Var.a(null, wf5.h("prepare OAuth connect", e));
                    return;
                }
            case 1:
                final wf5 wf5Var2 = (wf5) this.b;
                final String str3 = (String) this.c;
                final byte[] bArr2 = (byte[]) this.d;
                final TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.e;
                String str4 = ((tf5) this.s).a;
                final ai2 ai2Var2 = (ai2) this.f;
                final pd5 pd5Var2 = (pd5) this.h;
                final JSONArray jSONArray2 = (JSONArray) this.n;
                final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) this.r;
                c cVar = wf5Var2.b;
                if (TextUtils.equals(str3, cVar.y()) && Arrays.equals(bArr2, cVar.E()) && ((str = tonconnectsession2.client_id) == null || str4.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession2.id;
                    tonconnectregisterkey.client_id = str4;
                    wf5Var2.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new rvc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            wf5 wf5Var3 = wf5.this;
                            ai2 ai2Var3 = ai2Var2;
                            pd5 pd5Var3 = pd5Var2;
                            TL_wallet.tonConnectSession tonconnectsession3 = tonconnectsession2;
                            String str5 = str3;
                            byte[] bArr3 = bArr2;
                            JSONArray jSONArray3 = jSONArray2;
                            TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                            TL_wallet.tonConnectChallenge tonconnectchallenge2 = (TL_wallet.tonConnectChallenge) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            wf5Var3.getClass();
                            if (tL_error == null && tonconnectchallenge2 != null) {
                                Utilities.e.b(new se5(wf5Var3, pd5Var3, tonconnectsession3, str5, bArr3, jSONArray3, tL_urlAuthResultRequest3, tonconnectchallenge2, ai2Var3, (byte) 0));
                            } else {
                                ai2Var3.a(null, wf5.z(tL_error, "registerKey"));
                            }
                        }
                    });
                    return;
                }
                ai2Var2.a(null, "Wallet or TON Connect session changed. Open the request again.");
                return;
            case 2:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.b;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.n;
                ArrayList arrayList3 = (ArrayList) this.r;
                ArrayList arrayList4 = (ArrayList) this.s;
                ArrayList arrayList5 = (ArrayList) this.f;
                notificationsCustomSettingsActivity.getMessagesController().k4((ArrayList) this.h, true);
                notificationsCustomSettingsActivity.getMessagesController().d4((ArrayList) this.e, true);
                notificationsCustomSettingsActivity.getMessagesController().h4((ArrayList) this.c);
                int i = notificationsCustomSettingsActivity.s;
                if (i == 1) {
                    notificationsCustomSettingsActivity.x = arrayList;
                } else if (i == 0) {
                    notificationsCustomSettingsActivity.x = arrayList2;
                } else if (i == 3) {
                    notificationsCustomSettingsActivity.x = arrayList3;
                    notificationsCustomSettingsActivity.w = arrayList4;
                } else {
                    notificationsCustomSettingsActivity.x = arrayList5;
                }
                notificationsCustomSettingsActivity.x0(true);
                return;
            case 3:
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = (TLRPC.TL_urlAuthResultRequest) this.r;
                jz0 jz0Var = (jz0) this.b;
                jz0[] jz0VarArr = (jz0[]) this.h;
                Context context = (Context) this.e;
                int[] iArr = (int[]) this.c;
                f6c f6cVar = (f6c) this.d;
                boolean[] zArr = (boolean[]) this.n;
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.s;
                pf pfVar = (pf) this.f;
                if (!tL_urlAuthResultRequest3.request_wallet) {
                    e58.a = jz0Var;
                    jz0Var.show();
                    return;
                }
                dy7 D = wf5.D(context, iArr[0], null, tL_urlAuthResultRequest3, f6cVar, new kf5(jz0VarArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest3, jz0Var, pfVar, (byte) 5), new j18(jz0VarArr, zArr, (byte) 7));
                jz0VarArr[0] = D;
                e58.a = D;
                return;
            case 4:
                File file = (File) this.b;
                z5a z5aVar = (z5a) this.h;
                ulc[] ulcVarArr = (ulc[]) this.e;
                HandlerThread handlerThread = (HandlerThread) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                CountDownLatch countDownLatch = (CountDownLatch) this.n;
                File file2 = (File) this.r;
                Handler handler = (Handler) this.s;
                x3a x3aVar = (x3a) this.f;
                try {
                    Uri fromFile = Uri.fromFile(file);
                    g57 g57Var = g57.g;
                    u47 u47Var = new u47();
                    x47 x47Var = new x47();
                    List list = Collections.EMPTY_LIST;
                    xu4 xu4Var = uz5.b;
                    hp9 hp9Var = hp9.e;
                    z47 z47Var = new z47();
                    c57 c57Var = c57.d;
                    if (x47Var.b != null && x47Var.a == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    nif.q(z);
                    if (fromFile != null) {
                        if (x47Var.a != null) {
                            y47Var = new y47(x47Var);
                        }
                        b57Var = new b57(fromFile, null, y47Var, null, list, null, hp9Var, -9223372036854775807L);
                    } else {
                        b57Var = null;
                    }
                    g57 g57Var2 = new g57("", new v47(u47Var), b57Var, new a57(z47Var), o57.M, c57Var);
                    ?? obj = new Object();
                    obj.a = g57Var2;
                    b57 b57Var2 = g57Var2.b;
                    if (b57Var2 == null) {
                        X = -9223372036854775807L;
                    } else {
                        X = ovc.X(b57Var2.h);
                    }
                    obj.d = X;
                    obj.e = -2147483647;
                    obj.f = q04.c;
                    obj.g = uq5.c;
                    xu4 xu4Var2 = uz5.b;
                    obj.h = hp9.e;
                    obj.f = new q04(Collections.EMPTY_LIST, Collections.singletonList(new w3a(z5aVar, 0L, true)));
                    j04 j04Var = new j04(obj);
                    slc slcVar = new slc(a.b);
                    Looper looper = handlerThread.getLooper();
                    slcVar.l = looper;
                    bk6 bk6Var = slcVar.g;
                    dzb dzbVar = bk6Var.a;
                    zj6 zj6Var = bk6Var.d;
                    if (dzbVar == null && zj6Var != null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    nif.q(z2);
                    slcVar.g = new bk6(bk6Var.e, looper, looper.getThread(), dzbVar, zj6Var, bk6Var.j);
                    String n = ns7.n("video/avc");
                    nif.h(ns7.m(n), "Not a video MIME type: %s", n);
                    slcVar.b = n;
                    slcVar.g.a(new y3a(zArr2, countDownLatch));
                    ulc a = slcVar.a();
                    ulcVarArr[0] = a;
                    a.e(j04Var, file2.getAbsolutePath());
                    handler.post(x3aVar);
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    countDownLatch.countDown();
                    return;
                }
            default:
                final au1 au1Var = (au1) this.b;
                boolean[] zArr3 = (boolean[]) this.h;
                String str5 = (String) this.c;
                LinearLayout linearLayout = (LinearLayout) this.e;
                ArrayList arrayList6 = (ArrayList) this.d;
                String str6 = (String) this.n;
                final boc bocVar = (boc) this.r;
                final o8 o8Var = (o8) this.s;
                ArrayList arrayList7 = (ArrayList) this.f;
                if (!zArr3[0]) {
                    if (str5 != null && (A0 = rmc.A0(rmc.F0(str5, null, null, false))) != null) {
                        c8 c8Var = new c8(2, au1Var.d, au1Var.getContext(), false, false);
                        c8Var.setChecked(true);
                        c8Var.setText(A0);
                        linearLayout.addView(c8Var);
                    }
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        int i3 = i2 + 1;
                        tnc tncVar = (tnc) arrayList6.get(i2);
                        final String str7 = tncVar.a;
                        if (TextUtils.equals(str7, str6)) {
                            i2 = i3;
                        } else {
                            c8 c8Var2 = new c8(2, au1Var.d, au1Var.getContext(), false, false);
                            if (str5 != null && str5.equals(str7)) {
                                z4 = z5 ? 1 : 0;
                                z5 = true;
                            } else {
                                z4 = z5 ? 1 : 0;
                            }
                            c8Var2.setChecked(z5);
                            c8Var2.setText(tncVar.b);
                            if (!z5) {
                                view = c8Var2;
                                view.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        o8 o8Var2 = o8Var;
                                        String str8 = str7;
                                        boc bocVar2 = bocVar;
                                        au1 au1Var2 = au1Var;
                                        switch (b) {
                                            case 0:
                                                bocVar2.J(au1Var2.b, str8);
                                                o8Var2.d(true);
                                                au1Var2.b();
                                                return;
                                            default:
                                                bocVar2.J(au1Var2.b, str8);
                                                o8Var2.d(true);
                                                au1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            } else {
                                view = c8Var2;
                            }
                            linearLayout.addView(view);
                            i2 = i3;
                            z5 = z4;
                        }
                    }
                    int i4 = z5 ? 1 : 0;
                    linearLayout.addView(new l8(au1Var.getContext(), au1Var.d), zdf.o(-1, 8));
                    int size2 = arrayList7.size();
                    int i5 = i4;
                    while (i5 < size2) {
                        Object obj2 = arrayList7.get(i5);
                        i5++;
                        tnc tncVar2 = (tnc) obj2;
                        final String str8 = tncVar2.a;
                        if (!TextUtils.equals(str8, str6)) {
                            if (str5 != null && str5.equals(str8)) {
                                z3 = 1;
                            } else {
                                z3 = i4;
                            }
                            c8 c8Var3 = new c8(2, au1Var.d, au1Var.getContext(), false, false);
                            c8Var3.setChecked(z3);
                            c8Var3.setText(tncVar2.b);
                            if (z3 == 0) {
                                c8Var3.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public final void onClick(View view2) {
                                        byte b = r5;
                                        o8 o8Var2 = o8Var;
                                        String str82 = str8;
                                        boc bocVar2 = bocVar;
                                        au1 au1Var2 = au1Var;
                                        switch (b) {
                                            case 0:
                                                bocVar2.J(au1Var2.b, str82);
                                                o8Var2.d(true);
                                                au1Var2.b();
                                                return;
                                            default:
                                                bocVar2.J(au1Var2.b, str82);
                                                o8Var2.d(true);
                                                au1Var2.b();
                                                return;
                                        }
                                    }
                                });
                            }
                            linearLayout.addView(c8Var3);
                        }
                    }
                    zArr3[i4] = true;
                    return;
                }
                return;
        }
    }

    public se5(wf5 wf5Var, String str, byte[] bArr, TL_wallet.tonConnectSession tonconnectsession, tf5 tf5Var, ai2 ai2Var, pd5 pd5Var, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.a = (byte) 1;
        this.b = wf5Var;
        this.c = str;
        this.d = bArr;
        this.e = tonconnectsession;
        this.s = tf5Var;
        this.f = ai2Var;
        this.h = pd5Var;
        this.n = jSONArray;
        this.r = tL_urlAuthResultRequest;
    }

    public se5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.e = obj3;
        this.c = obj4;
        this.d = obj5;
        this.n = obj6;
        this.r = obj7;
        this.s = obj8;
        this.f = obj9;
    }

    public se5(TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, jz0 jz0Var, jz0[] jz0VarArr, Context context, int[] iArr, f6c f6cVar, boolean[] zArr, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, pf pfVar) {
        this.a = (byte) 3;
        this.r = tL_urlAuthResultRequest;
        this.b = jz0Var;
        this.h = jz0VarArr;
        this.e = context;
        this.c = iArr;
        this.d = f6cVar;
        this.n = zArr;
        this.s = inputtonconnectoauthsessionArr;
        this.f = pfVar;
    }
}
