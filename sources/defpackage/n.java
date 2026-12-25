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
import org.telegram.ui.o;
public final class n implements we, RequestTimeDelegate, eu, jn9, p4d, vi8, hs7, arc, i21, m21, RequestDelegateTimestamp {
    public final byte a;
    public final Object b;
    public final Object c;

    public n(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void a(View view, RectF rectF) {
        ((ho0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(l21 l21Var) {
        String str;
        int i;
        l21 l21Var2;
        n21 n21Var = (n21) this.b;
        m21 m21Var = (m21) this.c;
        if (l21Var.a == 0 && n21Var.b == 0) {
            int i2 = l21Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(l21Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                l21Var2 = new l21(l21Var.a, l21Var.b, l21Var.c, l21Var.d, 0, l21Var.f);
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
                l21Var2 = new l21(l21Var.a, l21Var.b, l21Var.c, l21Var.d, Math.max(i, 0), hashMap);
            }
            m21Var.b(l21Var2);
            return;
        }
        m21Var.b(l21Var);
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                rq0 rq0Var = (rq0) obj2;
                rq0 rq0Var2 = (rq0) obj;
                if (i == 1) {
                    rq0Var.a(null);
                    return;
                } else if (i != 3) {
                    rq0Var2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                cxc cxcVar = (cxc) obj2;
                cxc cxcVar2 = (cxc) obj;
                if (i == 1) {
                    cxcVar.a(null);
                    return;
                } else if (i != 3) {
                    cxcVar2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void cancel() {
        ((d31) this.b).b.removeCallbacks((a30) this.c);
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        float f3;
        o oVar = (o) this.b;
        m mVar = (m) this.c;
        if (oVar.O == null || i - 1 >= 0) {
            f5c f5cVar = oVar.T0;
            if (f5cVar != null) {
                boolean w = f5cVar.w();
                f5c f5cVar2 = oVar.T0;
                if (w) {
                    f5cVar2.e(false);
                    return;
                }
                f5cVar2.e(false);
            }
            dz adapter = mVar.getAdapter();
            if ((view instanceof my) && adapter.I != null) {
                my myVar = (my) view;
                if (oVar.L0 == 0) {
                    if ((!myVar.c || f >= view.getMeasuredWidth() / 2) && !myVar.d) {
                        TLObject g2 = cq7.w1(oVar.b0).g2("previews");
                        if (g2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.I.id, (TLRPC.User) g2);
                            return;
                        }
                        int i2 = yuc.w0;
                        long j = adapter.I.id;
                        oVar.Z(true);
                        TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                        tLMethod_contacts_resolveUsername.username = "previews";
                        oVar.L0 = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_contacts_resolveUsername, new mv(oVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = o.w(pageBlock);
                if (w2 instanceof ty) {
                    w2 = ((ty) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    cq7.w1(oVar.b0).N3(fh2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.Q, 2, null);
                    oVar.l(false, true);
                } else if (w2 instanceof zy) {
                    zy zyVar = (zy) w2;
                    oVar.O(zyVar.a.articles.get(zyVar.b).url, null, null);
                } else if (w2 instanceof TL_iv.pageBlockDetails) {
                    View v = o.v(view);
                    if (v instanceof nw) {
                        oVar.d = null;
                        oVar.f = null;
                        if (adapter.e.indexOf(pageBlock) >= 0) {
                            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                            pageblockdetails.open = !pageblockdetails.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            nw nwVar = (nw) v;
                            AnimatedArrowDrawable animatedArrowDrawable = nwVar.f;
                            if (pageblockdetails.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            nwVar.invalidate();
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
        ((vv0) this.b).x0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void p(boolean z) {
        mu0 mu0Var = (mu0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        wx1 q0 = mu0Var.q0();
        if (q0 != null) {
            q0.removeSelfFromStack();
        }
        mu0Var.finishFragment();
        mu0Var.getNotificationCenter().k(v28.L2, Long.valueOf(mu0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        g31 g31Var = (g31) this.b;
        a21 a21Var = (a21) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        g31Var.e.execute(new bn7(g31Var, arrayList, a21Var, j2, (byte) 3));
    }

    @Override
    public final void y(ef efVar, int i) {
        String str;
        byte b = this.a;
        int i2 = 3600;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                j31 h = efVar.h(-1, true, true);
                h.d();
                TLMethod_aicompose_deleteTone tLMethod_aicompose_deleteTone = new TLMethod_aicompose_deleteTone();
                tLMethod_aicompose_deleteTone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(a1Var.a).sendRequestTyped(tLMethod_aicompose_deleteTone, new oc((byte) 0), new o(a1Var, h, tL_aiComposeTone, (byte) 0));
                return;
            case 1:
                ((cp) obj2).p(((boolean[]) obj)[0]);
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
                ro6 F0 = uo6.D0().F0(y50.i(str, str2));
                ro6 ro6Var = F0;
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
                        ro6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        ro6Var = obj3;
                    }
                }
                uo6.D0().c(ro6Var, true, false, false, true, yuc.w0, null);
                launchActivity.z0(true);
                return;
            case 3:
                jb2 jb2Var = (jb2) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = zArr[0];
                boolean z4 = zArr[1];
                eq3 eq3Var = (eq3) jb2Var.b;
                ArrayList arrayList = (ArrayList) jb2Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z3) {
                        eq3Var.getMessagesController().F4(longValue, eq3Var.getMessagesController().b2(l), null, null, false);
                    }
                    if (z4) {
                        eq3Var.getMessagesController().V(0, longValue, true);
                    }
                    eq3Var.getMessagesController().u(longValue);
                }
                eq3Var.H3(false);
                return;
            case 4:
                efVar.dismiss();
                ((uw1) obj2).a(((EditText) obj).getText().toString());
                return;
            case 5:
                SharedPreferences.Editor edit = cq7.w1(yuc.w0).c4.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((my2) obj).accept(Boolean.FALSE);
                return;
            case 7:
                js7 js7Var = (js7) obj;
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
                js7Var.a(i2);
                return;
            case 8:
                ik ikVar = (ik) obj2;
                cxc cxcVar = (cxc) obj;
                String trim = ikVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = el.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    cn.D3(ikVar);
                    return;
                }
                cxcVar.a(trim);
                efVar.dismiss();
                return;
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((t58) obj).getValue();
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
                    bfa.i(yuc.w0).z(encryptedChat, null);
                    qs7 a0 = qs7.a0(yuc.w0);
                    a0.a.b(new qq7(a0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 10:
                ((hs7) obj2).p(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((z47) obj).run();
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
                k10 k10Var = (k10) obj2;
                g10 g10Var = (g10) obj;
                try {
                    int parseInt = Integer.parseInt(g10Var.getText().toString().trim());
                    k10Var.X0(parseInt);
                    k10Var.W1.setValue(parseInt);
                    efVar.dismiss();
                    return;
                } catch (Throwable th) {
                    cn.D3(g10Var);
                    rk4.g(th, true);
                    return;
                }
            case 16:
                efVar.dismiss();
                ((q90) obj2).i0((View) obj, true);
                return;
            case 18:
                ((cp0) obj2).q0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((zja) obj).run();
                return;
            case 20:
                ((rq0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                return;
            case 25:
                ly0 ly0Var = (ly0) obj2;
                TLMethod_bots_allowSendMessage tLMethod_bots_allowSendMessage = new TLMethod_bots_allowSendMessage();
                tLMethod_bots_allowSendMessage.bot = cq7.w1(ly0Var.Q).u1(ly0Var.b0);
                ConnectionsManager.getInstance(ly0Var.Q).sendRequest(tLMethod_bots_allowSendMessage, new dq0(ly0Var, (String[]) obj, efVar, (byte) 8));
                return;
        }
    }

    @Override
    public final void run(long j) {
        cn.g3(new gj2((boolean[]) this.b, j, (z71[]) this.c, (byte) 10));
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
