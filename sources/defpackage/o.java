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
public final class o implements md, RequestTimeDelegate, ps, bc9, xoc, a88, gj7, bdc, j01, n01, RequestDelegateTimestamp {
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
        ((gm0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(m01 m01Var) {
        String str;
        int i;
        m01 m01Var2;
        o01 o01Var = (o01) this.b;
        n01 n01Var = (n01) this.c;
        if (m01Var.a == 0 && o01Var.b == 0) {
            int i2 = m01Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(m01Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                m01Var2 = new m01(m01Var.a, m01Var.b, m01Var.c, m01Var.d, 0, m01Var.f);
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
                m01Var2 = new m01(m01Var.a, m01Var.b, m01Var.c, m01Var.d, Math.max(i, 0), hashMap);
            }
            n01Var.b(m01Var2);
            return;
        }
        n01Var.b(m01Var);
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                qo0 qo0Var = (qo0) obj2;
                qo0 qo0Var2 = (qo0) obj;
                if (i == 1) {
                    qo0Var.a(null);
                    return;
                } else if (i != 3) {
                    qo0Var2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                qic qicVar = (qic) obj2;
                qic qicVar2 = (qic) obj;
                if (i == 1) {
                    qicVar.a(null);
                    return;
                } else if (i != 3) {
                    qicVar2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void cancel() {
        ((e11) this.b).b.removeCallbacks((w30) this.c);
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((yt0) this.b).p0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        float f3;
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            zrb zrbVar = oVar.Q0;
            if (zrbVar != null) {
                boolean w = zrbVar.w();
                zrb zrbVar2 = oVar.Q0;
                if (w) {
                    zrbVar2.e(false);
                    return;
                }
                zrbVar2.e(false);
            }
            px adapter = mVar.getAdapter();
            if ((view instanceof yw) && adapter.F != null) {
                yw ywVar = (yw) view;
                if (oVar.I0 == 0) {
                    if ((!ywVar.c || f >= view.getMeasuredWidth() / 2) && !ywVar.d) {
                        TLObject c2 = zg7.s1(oVar.Y).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = ygc.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new yt(oVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = org.telegram.ui.o.w(pageBlock);
                if (w2 instanceof fx) {
                    w2 = ((fx) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    zg7.s1(oVar.Y).G3(ne2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                    oVar.l(false, true);
                } else if (w2 instanceof lx) {
                    lx lxVar = (lx) w2;
                    oVar.O(lxVar.a.articles.get(lxVar.b).url, null, null);
                } else if (w2 instanceof TL_iv.pageBlockDetails) {
                    View v = org.telegram.ui.o.v(view);
                    if (v instanceof av) {
                        oVar.d = null;
                        oVar.f = null;
                        if (adapter.e.indexOf(pageBlock) >= 0) {
                            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                            pageblockdetails.open = !pageblockdetails.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            av avVar = (av) v;
                            AnimatedArrowDrawable animatedArrowDrawable = avVar.f;
                            if (pageblockdetails.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            avVar.invalidate();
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
    public final void i(boolean z) {
        os0 os0Var = (os0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        bw1 j0 = os0Var.j0();
        if (j0 != null) {
            j0.removeSelfFromStack();
        }
        os0Var.finishFragment();
        os0Var.getNotificationCenter().k(es7.J2, Long.valueOf(os0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override
    public final void n(pd pdVar, int i) {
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
                j11 g = pdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new pc((byte) 0), new p(b1Var, g, tL_aiComposeTone, (byte) 0));
                return;
            case 1:
                ((mn) obj2).i(((boolean[]) obj)[0]);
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
                mf6 F0 = pf6.D0().F0(z00.i(str, str2));
                mf6 mf6Var = F0;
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
                        mf6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        mf6Var = obj3;
                    }
                }
                pf6.D0().c(mf6Var, true, false, false, true, ygc.t0, null);
                launchActivity.y0(true);
                return;
            case 3:
                e92 e92Var = (e92) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = zArr[0];
                boolean z4 = zArr[1];
                rl3 rl3Var = (rl3) e92Var.b;
                ArrayList arrayList = (ArrayList) e92Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z3) {
                        rl3Var.getMessagesController().y4(longValue, rl3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z4) {
                        rl3Var.getMessagesController().V(0, longValue, true);
                    }
                    rl3Var.getMessagesController().u(longValue);
                }
                rl3Var.A3(false);
                return;
            case 4:
                pdVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                return;
            case 5:
                SharedPreferences.Editor edit = zg7.s1(ygc.t0).X3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((lv2) obj).accept(Boolean.FALSE);
                return;
            case 7:
                ij7 ij7Var = (ij7) obj;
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
                ij7Var.a(i2);
                return;
            case 8:
                ui uiVar = (ui) obj2;
                qic qicVar = (qic) obj;
                String trim = uiVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = qj.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    ol.A3(uiVar);
                    return;
                }
                qicVar.a(trim);
                pdVar.dismiss();
                return;
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((fv7) obj).getValue();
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
                    h3a.i(ygc.t0).z(encryptedChat, null);
                    pj7 a0 = pj7.a0(ygc.t0);
                    a0.a.c(new oh7(a0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 10:
                ((gj7) obj2).i(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((aw6) obj).run();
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
                sz szVar = (sz) obj2;
                oz ozVar = (oz) obj;
                try {
                    int parseInt = Integer.parseInt(ozVar.getText().toString().trim());
                    szVar.W0(parseInt);
                    szVar.T1.setValue(parseInt);
                    pdVar.dismiss();
                    return;
                } catch (Throwable th) {
                    ol.A3(ozVar);
                    ve4.g(th, true);
                    return;
                }
            case 16:
                pdVar.dismiss();
                ((t70) obj2).b0((View) obj, true);
                return;
            case 18:
                ((an0) obj2).j0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((z7a) obj).run();
                return;
            case 20:
                ((qo0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                return;
            case 25:
                ow0 ow0Var = (ow0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = zg7.s1(ow0Var.N).q1(ow0Var.V);
                ConnectionsManager.getInstance(ow0Var.N).sendRequest(allowsendmessage, new co0(ow0Var, (String[]) obj, pdVar, (byte) 8));
                return;
        }
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        g11 g11Var = (g11) this.b;
        b01 b01Var = (b01) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        g11Var.e.execute(new fe7(g11Var, arrayList, b01Var, j2, (byte) 3));
    }

    @Override
    public final void run(long j) {
        ol.d3(new kg2((boolean[]) this.b, j, (w51[]) this.c, (byte) 10));
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
