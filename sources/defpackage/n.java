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
import org.telegram.ui.o;
public final class n implements wd, RequestTimeDelegate, dt, qm9, q3d, ki8, jr7, cqc, k11, o11, RequestDelegateTimestamp {
    public final byte a;
    public final Object b;
    public final Object c;

    public n(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void a(View view, RectF rectF) {
        ((hn0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(n11 n11Var) {
        String str;
        int i;
        n11 n11Var2;
        p11 p11Var = (p11) this.b;
        o11 o11Var = (o11) this.c;
        if (n11Var.a == 0 && p11Var.b == 0) {
            int i2 = n11Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(n11Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                n11Var2 = new n11(n11Var.a, n11Var.b, n11Var.c, n11Var.d, 0, n11Var.f);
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
                n11Var2 = new n11(n11Var.a, n11Var.b, n11Var.c, n11Var.d, Math.max(i, 0), hashMap);
            }
            o11Var.b(n11Var2);
            return;
        }
        o11Var.b(n11Var);
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                sp0 sp0Var = (sp0) obj2;
                sp0 sp0Var2 = (sp0) obj;
                if (i == 1) {
                    sp0Var.a(null);
                    return;
                } else if (i != 3) {
                    sp0Var2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                yvc yvcVar = (yvc) obj2;
                yvc yvcVar2 = (yvc) obj;
                if (i == 1) {
                    yvcVar.a(null);
                    return;
                } else if (i != 3) {
                    yvcVar2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void cancel() {
        ((f21) this.b).b.removeCallbacks((n40) this.c);
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        float f3;
        o oVar = (o) this.b;
        m mVar = (m) this.c;
        if (oVar.O == null || i - 1 >= 0) {
            k4c k4cVar = oVar.T0;
            if (k4cVar != null) {
                boolean w = k4cVar.w();
                k4c k4cVar2 = oVar.T0;
                if (w) {
                    k4cVar2.e(false);
                    return;
                }
                k4cVar2.e(false);
            }
            dy adapter = mVar.getAdapter();
            if ((view instanceof lx) && adapter.I != null) {
                lx lxVar = (lx) view;
                if (oVar.L0 == 0) {
                    if ((!lxVar.c || f >= view.getMeasuredWidth() / 2) && !lxVar.d) {
                        TLObject c2 = ep7.s1(oVar.b0).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.I.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = ztc.w0;
                        long j = adapter.I.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.L0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new mu(oVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = o.w(pageBlock);
                if (w2 instanceof sx) {
                    w2 = ((sx) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    ep7.s1(oVar.b0).I3(dg2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.Q, 2, null);
                    oVar.l(false, true);
                } else if (w2 instanceof yx) {
                    yx yxVar = (yx) w2;
                    oVar.O(yxVar.a.articles.get(yxVar.b).url, null, null);
                } else if (w2 instanceof TL_iv.pageBlockDetails) {
                    View v = o.v(view);
                    if (v instanceof nv) {
                        oVar.d = null;
                        oVar.f = null;
                        if (adapter.e.indexOf(pageBlock) >= 0) {
                            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                            pageblockdetails.open = !pageblockdetails.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            nv nvVar = (nv) v;
                            AnimatedArrowDrawable animatedArrowDrawable = nvVar.f;
                            if (pageblockdetails.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            nvVar.invalidate();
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
        ((xu0) this.b).w0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void m(boolean z) {
        nt0 nt0Var = (nt0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        zw1 q0 = nt0Var.q0();
        if (q0 != null) {
            q0.removeSelfFromStack();
        }
        nt0Var.finishFragment();
        nt0Var.getNotificationCenter().k(v18.L2, Long.valueOf(nt0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override
    public final void p(ee eeVar, int i) {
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
                k21 h = eeVar.h(-1, true, true);
                h.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(a1Var.a).sendRequestTyped(deletetone, new tc((byte) 0), new o(a1Var, h, tL_aiComposeTone, (byte) 0));
                return;
            case 1:
                ((bo) obj2).m(((boolean[]) obj)[0]);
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
                ln6 F0 = on6.D0().F0(y40.i(str, str2));
                ln6 ln6Var = F0;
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
                        ln6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        ln6Var = obj3;
                    }
                }
                on6.D0().c(ln6Var, true, false, false, true, ztc.w0, null);
                launchActivity.y0(true);
                return;
            case 3:
                oa2 oa2Var = (oa2) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = zArr[0];
                boolean z4 = zArr[1];
                bp3 bp3Var = (bp3) oa2Var.b;
                ArrayList arrayList = (ArrayList) oa2Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z3) {
                        bp3Var.getMessagesController().A4(longValue, bp3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z4) {
                        bp3Var.getMessagesController().V(0, longValue, true);
                    }
                    bp3Var.getMessagesController().u(longValue);
                }
                bp3Var.H3(false);
                return;
            case 4:
                eeVar.dismiss();
                ((xid) obj2).a(((EditText) obj).getText().toString());
                return;
            case 5:
                SharedPreferences.Editor edit = ep7.s1(ztc.w0).c4.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((lx2) obj).accept(Boolean.FALSE);
                return;
            case 7:
                lr7 lr7Var = (lr7) obj;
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
                lr7Var.a(i2);
                return;
            case 8:
                ij ijVar = (ij) obj2;
                yvc yvcVar = (yvc) obj;
                String trim = ijVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = ek.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    cm.C3(ijVar);
                    return;
                }
                yvcVar.a(trim);
                eeVar.dismiss();
                return;
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((s48) obj).getValue();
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
                    lea.i(ztc.w0).z(encryptedChat, null);
                    sr7 a0 = sr7.a0(ztc.w0);
                    a0.a.b(new sp7(a0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 10:
                ((jr7) obj2).m(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((e47) obj).run();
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
                k00 k00Var = (k00) obj2;
                g00 g00Var = (g00) obj;
                try {
                    int parseInt = Integer.parseInt(g00Var.getText().toString().trim());
                    k00Var.W0(parseInt);
                    k00Var.W1.setValue(parseInt);
                    eeVar.dismiss();
                    return;
                } catch (Throwable th) {
                    cm.C3(g00Var);
                    pj4.g(th, true);
                    return;
                }
            case 16:
                eeVar.dismiss();
                ((q80) obj2).i0((View) obj, true);
                return;
            case 18:
                ((do0) obj2).q0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((ija) obj).run();
                return;
            case 20:
                ((sp0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                return;
            case 25:
                nx0 nx0Var = (nx0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = ep7.s1(nx0Var.Q).q1(nx0Var.b0);
                ConnectionsManager.getInstance(nx0Var.Q).sendRequest(allowsendmessage, new ep0(nx0Var, (String[]) obj, eeVar, (byte) 8));
                return;
        }
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        h21 h21Var = (h21) this.b;
        c11 c11Var = (c11) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        h21Var.e.execute(new jm7(h21Var, arrayList, c11Var, j2, (byte) 3));
    }

    @Override
    public final void run(long j) {
        cm.f3(new ei2((boolean[]) this.b, j, (b71[]) this.c, (byte) 10));
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
