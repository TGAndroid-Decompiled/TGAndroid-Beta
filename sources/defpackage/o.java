package defpackage;

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JsPromptResult;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class o implements ud, RequestTimeDelegate, bt, ne9, drc, la8, qk7, jfc, u01, y01 {
    public final byte a;
    public final Object b;
    public final Object c;

    public o(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(View view, RectF rectF) {
        ((rm0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(x01 x01Var) {
        String str;
        int i;
        x01 x01Var2;
        z01 z01Var = (z01) this.b;
        y01 y01Var = (y01) this.c;
        if (x01Var.a == 0 && z01Var.b == 0) {
            int i2 = x01Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(x01Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                x01Var2 = new x01(x01Var.a, x01Var.b, x01Var.c, x01Var.d, 0, x01Var.f);
            } else {
                String[] split = str.split("\n");
                try {
                    i = Integer.parseInt(split[0]);
                } catch (NumberFormatException unused) {
                    i = 0;
                }
                HashMap hashMap = new HashMap();
                for (int i3 = 1; i3 < split.length; i3++) {
                    int lastIndexOf = split[i3].lastIndexOf(61);
                    if (lastIndexOf > 0) {
                        try {
                            hashMap.put(split[i3].substring(0, lastIndexOf), Integer.valueOf(Integer.parseInt(split[i3].substring(lastIndexOf + 1))));
                        } catch (NumberFormatException unused2) {
                        }
                    }
                }
                x01Var2 = new x01(x01Var.a, x01Var.b, x01Var.c, x01Var.d, Math.max(i, 0), hashMap);
            }
            y01Var.b(x01Var2);
            return;
        }
        y01Var.b(x01Var);
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        float f3;
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            lub lubVar = oVar.Q0;
            if (lubVar != null) {
                boolean w = lubVar.w();
                lub lubVar2 = oVar.Q0;
                if (w) {
                    lubVar2.e(false);
                    return;
                }
                lubVar2.e(false);
            }
            zx adapter = mVar.getAdapter();
            if ((view instanceof ix) && adapter.F != null) {
                ix ixVar = (ix) view;
                if (oVar.I0 == 0) {
                    if ((!ixVar.c || f >= view.getMeasuredWidth() / 2) && !ixVar.d) {
                        TLObject c2 = li7.s1(oVar.Y).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = djc.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new ju(oVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = org.telegram.ui.o.w(pageBlock);
                if (w2 instanceof px) {
                    w2 = ((px) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    li7.s1(oVar.Y).I3(ve2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                    oVar.l(false, true);
                } else if (w2 instanceof vx) {
                    vx vxVar = (vx) w2;
                    oVar.O(vxVar.a.articles.get(vxVar.b).url, null, null);
                } else if (w2 instanceof TL_iv.pageBlockDetails) {
                    View v = org.telegram.ui.o.v(view);
                    if (v instanceof kv) {
                        oVar.d = null;
                        oVar.f = null;
                        if (adapter.e.indexOf(pageBlock) >= 0) {
                            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                            pageblockdetails.open = !pageblockdetails.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            kv kvVar = (kv) v;
                            AnimatedArrowDrawable animatedArrowDrawable = kvVar.f;
                            if (pageblockdetails.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            kvVar.invalidate();
                            if (abs != 0) {
                                int i3 = i + 1;
                                if (pageblockdetails.open) {
                                    adapter.p(i3, abs);
                                } else {
                                    adapter.q(i3, abs);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void cancel() {
        ((p11) this.b).b.removeCallbacks((d40) this.c);
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                cp0 cp0Var = (cp0) obj2;
                cp0 cp0Var2 = (cp0) obj;
                if (i == 1) {
                    cp0Var.a(null);
                    return;
                } else if (i != 3) {
                    cp0Var2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                xkc xkcVar = (xkc) obj2;
                xkc xkcVar2 = (xkc) obj;
                if (i == 1) {
                    xkcVar.a(null);
                    return;
                } else if (i != 3) {
                    xkcVar2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void f(boolean z) {
        zs0 zs0Var = (zs0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        hw1 k0 = zs0Var.k0();
        if (k0 != null) {
            k0.removeSelfFromStack();
        }
        zs0Var.finishFragment();
        zs0Var.getNotificationCenter().k(ru7.L2, Long.valueOf(zs0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((ju0) this.b).q0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void p(ce ceVar, int i) {
        String str;
        byte b = this.a;
        int i2 = 3600;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                u11 h = ceVar.h(-1, true, true);
                h.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new sc((byte) 0), new p(b1Var, h, tL_aiComposeTone, (byte) 0));
                return;
            case 1:
                ((zn) obj2).f(((boolean[]) obj)[0]);
                return;
            case 2:
                TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                boolean z2 = tL_langPackLanguage.official;
                String str2 = tL_langPackLanguage.lang_code;
                if (z2) {
                    str = "remote_";
                } else {
                    str = "unofficial_";
                }
                gh6 F0 = jh6.D0().F0(j10.i(str, str2));
                gh6 gh6Var = F0;
                if (F0 == null) {
                    ?? obj3 = new Object();
                    obj3.a = tL_langPackLanguage.native_name;
                    obj3.b = tL_langPackLanguage.name;
                    obj3.c = tL_langPackLanguage.lang_code;
                    obj3.e = tL_langPackLanguage.base_lang_code;
                    obj3.f = tL_langPackLanguage.plural_code;
                    obj3.g = tL_langPackLanguage.rtl;
                    if (tL_langPackLanguage.official) {
                        obj3.d = "remote";
                        gh6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        gh6Var = obj3;
                    }
                }
                jh6.D0().c(gh6Var, true, false, false, true, djc.t0, null);
                launchActivity.y0(true);
                return;
            case 3:
                l92 l92Var = (l92) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = zArr[0];
                boolean z4 = zArr[1];
                am3 am3Var = (am3) l92Var.b;
                ArrayList arrayList = (ArrayList) l92Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z3) {
                        am3Var.getMessagesController().A4(longValue, am3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z4) {
                        am3Var.getMessagesController().V(0, longValue, true);
                    }
                    am3Var.getMessagesController().u(longValue);
                }
                am3Var.A3(false);
                return;
            case 4:
                ceVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                return;
            case 5:
                SharedPreferences.Editor edit = li7.s1(djc.t0).Z3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((tv2) obj).accept(Boolean.FALSE);
                return;
            case 7:
                sk7 sk7Var = (sk7) obj;
                int i4 = ((int[]) obj2)[0];
                if (i4 == 0) {
                    i2 = 900;
                } else if (i4 != 1) {
                    if (i4 == 2) {
                        i2 = 28800;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                }
                sk7Var.a(i2);
                return;
            case 8:
                gj gjVar = (gj) obj2;
                xkc xkcVar = (xkc) obj;
                String trim = gjVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = ck.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    am.C3(gjVar);
                    return;
                }
                xkcVar.a(trim);
                ceVar.dismiss();
                return;
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((ox7) obj).getValue();
                if (value >= 0 && value < 16) {
                    encryptedChat.ttl = value;
                } else if (value == 16) {
                    encryptedChat.ttl = 30;
                } else if (value == 17) {
                    encryptedChat.ttl = 60;
                } else if (value == 18) {
                    encryptedChat.ttl = 3600;
                } else if (value == 19) {
                    encryptedChat.ttl = 86400;
                } else if (value == 20) {
                    encryptedChat.ttl = 604800;
                }
                if (i5 != encryptedChat.ttl) {
                    l5a.i(djc.t0).z(encryptedChat, null);
                    zk7 a0 = zk7.a0(djc.t0);
                    a0.a.b(new zi7(a0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 10:
                ((qk7) obj2).f(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((kx6) obj).run();
                return;
            case 12:
            case 13:
            case 14:
            case 17:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                boolean[] zArr2 = (boolean[]) obj2;
                JsPromptResult jsPromptResult = (JsPromptResult) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.cancel();
                    return;
                }
                return;
            case 15:
                d00 d00Var = (d00) obj2;
                zz zzVar = (zz) obj;
                try {
                    int parseInt = Integer.parseInt(zzVar.getText().toString().trim());
                    d00Var.W0(parseInt);
                    d00Var.T1.setValue(parseInt);
                    ceVar.dismiss();
                    return;
                } catch (Throwable th) {
                    am.C3(zzVar);
                    lf4.g(th, true);
                    return;
                }
            case 16:
                ceVar.dismiss();
                ((e80) obj2).c0((View) obj, true);
                return;
            case 18:
                ((mn0) obj2).k0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((eaa) obj).run();
                return;
            case 20:
                ((cp0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                return;
            case 25:
                zw0 zw0Var = (zw0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = li7.s1(zw0Var.N).q1(zw0Var.V);
                ConnectionsManager.getInstance(zw0Var.N).sendRequest(allowsendmessage, new oo0(zw0Var, (String[]) obj, ceVar, (byte) 8));
                return;
        }
    }

    @Override
    public final void run(long j) {
        am.f3(new sg2((boolean[]) this.b, j, (h61[]) this.c, (byte) 10));
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
