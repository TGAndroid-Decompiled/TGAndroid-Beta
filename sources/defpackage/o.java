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
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class o implements vd, RequestTimeDelegate, ct, sf9, etc, qb8, ql7, jhc, u01, y01, RequestDelegateTimestamp {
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
    public final void c(int i) {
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
                xmc xmcVar = (xmc) obj2;
                xmc xmcVar2 = (xmc) obj;
                if (i == 1) {
                    xmcVar.a(null);
                    return;
                } else if (i != 3) {
                    xmcVar2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void cancel() {
        ((p11) this.b).b.removeCallbacks((d40) this.c);
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        float f3;
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            fwb fwbVar = oVar.Q0;
            if (fwbVar != null) {
                boolean w = fwbVar.w();
                fwb fwbVar2 = oVar.Q0;
                if (w) {
                    fwbVar2.e(false);
                    return;
                }
                fwbVar2.e(false);
            }
            ay adapter = mVar.getAdapter();
            if ((view instanceof jx) && adapter.F != null) {
                jx jxVar = (jx) view;
                if (oVar.I0 == 0) {
                    if ((!jxVar.c || f >= view.getMeasuredWidth() / 2) && !jxVar.d) {
                        TLObject c2 = lj7.s1(oVar.Y).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = dlc.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new ku(oVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = org.telegram.ui.o.w(pageBlock);
                if (w2 instanceof qx) {
                    w2 = ((qx) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    lj7.s1(oVar.Y).I3(bf2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                    oVar.l(false, true);
                } else if (w2 instanceof wx) {
                    wx wxVar = (wx) w2;
                    oVar.O(wxVar.a.articles.get(wxVar.b).url, null, null);
                } else if (w2 instanceof TL_iv.pageBlockDetails) {
                    View v = org.telegram.ui.o.v(view);
                    if (v instanceof lv) {
                        oVar.d = null;
                        oVar.f = null;
                        if (adapter.e.indexOf(pageBlock) >= 0) {
                            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                            pageblockdetails.open = !pageblockdetails.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            lv lvVar = (lv) v;
                            AnimatedArrowDrawable animatedArrowDrawable = lvVar.f;
                            if (pageblockdetails.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            lvVar.invalidate();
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
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((ju0) this.b).q0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void n(boolean z) {
        zs0 zs0Var = (zs0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        gw1 k0 = zs0Var.k0();
        if (k0 != null) {
            k0.removeSelfFromStack();
        }
        zs0Var.finishFragment();
        zs0Var.getNotificationCenter().k(rv7.L2, Long.valueOf(zs0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override
    public final void o(de deVar, int i) {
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
                u11 h = deVar.h(-1, true, true);
                h.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new tc((byte) 0), new p(b1Var, h, tL_aiComposeTone, (byte) 0));
                return;
            case 1:
                ((ao) obj2).n(((boolean[]) obj)[0]);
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
                ei6 F0 = hi6.D0().F0(o40.j(str, str2));
                ei6 ei6Var = F0;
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
                        ei6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        ei6Var = obj3;
                    }
                }
                hi6.D0().c(ei6Var, true, false, false, true, dlc.t0, null);
                launchActivity.y0(true);
                return;
            case 3:
                l92 l92Var = (l92) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = zArr[0];
                boolean z4 = zArr[1];
                om3 om3Var = (om3) l92Var.b;
                ArrayList arrayList = (ArrayList) l92Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z3) {
                        om3Var.getMessagesController().A4(longValue, om3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z4) {
                        om3Var.getMessagesController().V(0, longValue, true);
                    }
                    om3Var.getMessagesController().u(longValue);
                }
                om3Var.A3(false);
                return;
            case 4:
                deVar.dismiss();
                ((m8d) obj2).a(((EditText) obj).getText().toString());
                return;
            case 5:
                SharedPreferences.Editor edit = lj7.s1(dlc.t0).Z3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((fw2) obj).accept(Boolean.FALSE);
                return;
            case 7:
                sl7 sl7Var = (sl7) obj;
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
                sl7Var.a(i2);
                return;
            case 8:
                hj hjVar = (hj) obj2;
                xmc xmcVar = (xmc) obj;
                String trim = hjVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = dk.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    bm.C3(hjVar);
                    return;
                }
                xmcVar.a(trim);
                deVar.dismiss();
                return;
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((oy7) obj).getValue();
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
                    s6a.i(dlc.t0).z(encryptedChat, null);
                    zl7 a0 = zl7.a0(dlc.t0);
                    a0.a.b(new zj7(a0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 10:
                ((ql7) obj2).n(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((iy6) obj).run();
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
                e00 e00Var = (e00) obj2;
                a00 a00Var = (a00) obj;
                try {
                    int parseInt = Integer.parseInt(a00Var.getText().toString().trim());
                    e00Var.W0(parseInt);
                    e00Var.T1.setValue(parseInt);
                    deVar.dismiss();
                    return;
                } catch (Throwable th) {
                    bm.C3(a00Var);
                    bg4.g(th, true);
                    return;
                }
            case 16:
                deVar.dismiss();
                ((f80) obj2).c0((View) obj, true);
                return;
            case 18:
                ((mn0) obj2).k0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((mba) obj).run();
                return;
            case 20:
                ((cp0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                return;
            case 25:
                zw0 zw0Var = (zw0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = lj7.s1(zw0Var.N).q1(zw0Var.V);
                ConnectionsManager.getInstance(zw0Var.N).sendRequest(allowsendmessage, new oo0(zw0Var, (String[]) obj, deVar, (byte) 8));
                return;
        }
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        r11 r11Var = (r11) this.b;
        m01 m01Var = (m01) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        r11Var.e.execute(new rg7(r11Var, arrayList, m01Var, j2, (byte) 3));
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void run(long j) {
        bm.f3(new bh2((boolean[]) this.b, j, (k61[]) this.c, (byte) 10));
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
