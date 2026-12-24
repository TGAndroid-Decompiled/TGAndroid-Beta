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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_aicompose_deleteTone;
import org.telegram.tlgen.TLMethod_bots_allowSendMessage;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class o implements vd, RequestTimeDelegate, ct, qh9, pwc, id8, vm7, bkc, r01, v01, RequestDelegateTimestamp {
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
        ((qm0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(u01 u01Var) {
        String str;
        int i;
        u01 u01Var2;
        w01 w01Var = (w01) this.b;
        v01 v01Var = (v01) this.c;
        if (u01Var.a == 0 && w01Var.b == 0) {
            int i2 = u01Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(u01Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                u01Var2 = new u01(u01Var.a, u01Var.b, u01Var.c, u01Var.d, 0, u01Var.f);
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
                u01Var2 = new u01(u01Var.a, u01Var.b, u01Var.c, u01Var.d, Math.max(i, 0), hashMap);
            }
            v01Var.b(u01Var2);
            return;
        }
        v01Var.b(u01Var);
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                ap0 ap0Var = (ap0) obj2;
                ap0 ap0Var2 = (ap0) obj;
                if (i == 1) {
                    ap0Var.a(null);
                    return;
                } else if (i != 3) {
                    ap0Var2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                cqc cqcVar = (cqc) obj2;
                cqc cqcVar2 = (cqc) obj;
                if (i == 1) {
                    cqcVar.a(null);
                    return;
                } else if (i != 3) {
                    cqcVar2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void cancel() {
        ((m11) this.b).b.removeCallbacks((d40) this.c);
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        float f3;
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            qyb qybVar = oVar.Q0;
            if (qybVar != null) {
                boolean w = qybVar.w();
                qyb qybVar2 = oVar.Q0;
                if (w) {
                    qybVar2.e(false);
                    return;
                }
                qybVar2.e(false);
            }
            ay adapter = mVar.getAdapter();
            if ((view instanceof jx) && adapter.F != null) {
                jx jxVar = (jx) view;
                if (oVar.I0 == 0) {
                    if ((!jxVar.c || f >= view.getMeasuredWidth() / 2) && !jxVar.d) {
                        TLObject e2 = pk7.u1(oVar.Y).e2("previews");
                        if (e2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) e2);
                            return;
                        }
                        int i2 = znc.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                        tLMethod_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_contacts_resolveUsername, new ku(oVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = org.telegram.ui.o.w(pageBlock);
                if (w2 instanceof qx) {
                    w2 = ((qx) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    pk7.u1(oVar.Y).K3(bf2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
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
        ((fu0) this.b).q0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void p(boolean z) {
        vs0 vs0Var = (vs0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        zv1 j0 = vs0Var.j0();
        if (j0 != null) {
            j0.removeSelfFromStack();
        }
        vs0Var.finishFragment();
        vs0Var.getNotificationCenter().k(xw7.L2, Long.valueOf(vs0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        o11 o11Var = (o11) this.b;
        j01 j01Var = (j01) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        o11Var.e.execute(new ph7(o11Var, arrayList, j01Var, j2, (byte) 3));
    }

    @Override
    public final void u(de deVar, int i) {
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
                r11 h = deVar.h(-1, true, true);
                h.d();
                TLMethod_aicompose_deleteTone tLMethod_aicompose_deleteTone = new TLMethod_aicompose_deleteTone();
                tLMethod_aicompose_deleteTone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(tLMethod_aicompose_deleteTone, new tc((byte) 0), new p(b1Var, h, tL_aiComposeTone, (byte) 0));
                return;
            case 1:
                ((ao) obj2).p(((boolean[]) obj)[0]);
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
                ti6 F0 = wi6.D0().F0(o40.j(str, str2));
                ti6 ti6Var = F0;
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
                        ti6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        ti6Var = obj3;
                    }
                }
                wi6.D0().c(ti6Var, true, false, false, true, znc.t0, null);
                launchActivity.z0(true);
                return;
            case 3:
                g92 g92Var = (g92) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = zArr[0];
                boolean z4 = zArr[1];
                om3 om3Var = (om3) g92Var.b;
                ArrayList arrayList = (ArrayList) g92Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z3) {
                        om3Var.getMessagesController().C4(longValue, om3Var.getMessagesController().Z1(l), null, null, false);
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
                ((y0) obj2).a(((EditText) obj).getText().toString());
                return;
            case 5:
                SharedPreferences.Editor edit = pk7.u1(znc.t0).Z3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((dw2) obj).accept(Boolean.FALSE);
                return;
            case 7:
                xm7 xm7Var = (xm7) obj;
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
                xm7Var.a(i2);
                return;
            case 8:
                hj hjVar = (hj) obj2;
                cqc cqcVar = (cqc) obj;
                String trim = hjVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = dk.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    bm.D3(hjVar);
                    return;
                }
                cqcVar.a(trim);
                deVar.dismiss();
                return;
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((uz7) obj).getValue();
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
                    q8a.i(znc.t0).z(encryptedChat, null);
                    en7 a0 = en7.a0(znc.t0);
                    a0.a.b(new dl7(a0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 10:
                ((vm7) obj2).p(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((lz6) obj).run();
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
                f00 f00Var = (f00) obj2;
                b00 b00Var = (b00) obj;
                try {
                    int parseInt = Integer.parseInt(b00Var.getText().toString().trim());
                    f00Var.X0(parseInt);
                    f00Var.T1.setValue(parseInt);
                    deVar.dismiss();
                    return;
                } catch (Throwable th) {
                    bm.D3(b00Var);
                    zf4.g(th, true);
                    return;
                }
            case 16:
                deVar.dismiss();
                ((f80) obj2).b0((View) obj, true);
                return;
            case 18:
                ((kn0) obj2).j0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((kda) obj).run();
                return;
            case 20:
                ((ap0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                return;
            case 25:
                vw0 vw0Var = (vw0) obj2;
                TLMethod_bots_allowSendMessage tLMethod_bots_allowSendMessage = new TLMethod_bots_allowSendMessage();
                tLMethod_bots_allowSendMessage.bot = pk7.u1(vw0Var.N).s1(vw0Var.V);
                ConnectionsManager.getInstance(vw0Var.N).sendRequest(tLMethod_bots_allowSendMessage, new mo0(vw0Var, (String[]) obj, deVar, (byte) 8));
                return;
        }
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    @Override
    public final void run(long j) {
        bm.g3(new bh2((boolean[]) this.b, j, (h61[]) this.c, (byte) 10));
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
