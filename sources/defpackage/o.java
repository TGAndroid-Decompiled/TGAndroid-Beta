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
public final class o implements td, RequestTimeDelegate, vs, rd9, uqc, p98, xj7, xec, p01, t01, RequestDelegateTimestamp {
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
        ((lm0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(s01 s01Var) {
        String str;
        int i;
        s01 s01Var2;
        u01 u01Var = (u01) this.b;
        t01 t01Var = (t01) this.c;
        if (s01Var.a == 0 && u01Var.b == 0) {
            int i2 = s01Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(s01Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                s01Var2 = new s01(s01Var.a, s01Var.b, s01Var.c, s01Var.d, 0, s01Var.f);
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
                s01Var2 = new s01(s01Var.a, s01Var.b, s01Var.c, s01Var.d, Math.max(i, 0), hashMap);
            }
            t01Var.b(s01Var2);
            return;
        }
        t01Var.b(s01Var);
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        float f3;
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            ttb ttbVar = oVar.Q0;
            if (ttbVar != null) {
                boolean w = ttbVar.w();
                ttb ttbVar2 = oVar.Q0;
                if (w) {
                    ttbVar2.e(false);
                    return;
                }
                ttbVar2.e(false);
            }
            vx adapter = mVar.getAdapter();
            if ((view instanceof ex) && adapter.F != null) {
                ex exVar = (ex) view;
                if (oVar.I0 == 0) {
                    if ((!exVar.c || f >= view.getMeasuredWidth() / 2) && !exVar.d) {
                        TLObject c2 = qh7.s1(oVar.Y).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = uic.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new eu(oVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = org.telegram.ui.o.w(pageBlock);
                if (w2 instanceof lx) {
                    w2 = ((lx) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    qh7.s1(oVar.Y).I3(se2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                    oVar.l(false, true);
                } else if (w2 instanceof rx) {
                    rx rxVar = (rx) w2;
                    oVar.O(rxVar.a.articles.get(rxVar.b).url, null, null);
                } else if (w2 instanceof TL_iv.pageBlockDetails) {
                    View v = org.telegram.ui.o.v(view);
                    if (v instanceof gv) {
                        oVar.d = null;
                        oVar.f = null;
                        if (adapter.e.indexOf(pageBlock) >= 0) {
                            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                            pageblockdetails.open = !pageblockdetails.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            gv gvVar = (gv) v;
                            AnimatedArrowDrawable animatedArrowDrawable = gvVar.f;
                            if (pageblockdetails.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            gvVar.invalidate();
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
        ((k11) this.b).b.removeCallbacks((c40) this.c);
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                wo0 wo0Var = (wo0) obj2;
                wo0 wo0Var2 = (wo0) obj;
                if (i == 1) {
                    wo0Var.a(null);
                    return;
                } else if (i != 3) {
                    wo0Var2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                mkc mkcVar = (mkc) obj2;
                mkc mkcVar2 = (mkc) obj;
                if (i == 1) {
                    mkcVar.a(null);
                    return;
                } else if (i != 3) {
                    mkcVar2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((eu0) this.b).p0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void i(boolean z) {
        us0 us0Var = (us0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        gw1 j0 = us0Var.j0();
        if (j0 != null) {
            j0.removeSelfFromStack();
        }
        us0Var.finishFragment();
        us0Var.getNotificationCenter().k(yt7.L2, Long.valueOf(us0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void r(wd wdVar, int i) {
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
                p11 j = wdVar.j(-1, true, true);
                j.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new sc((byte) 0), new p(b1Var, j, tL_aiComposeTone, (byte) 0));
                return;
            case 1:
                ((sn) obj2).i(((boolean[]) obj)[0]);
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
                cg6 F0 = fg6.D0().F0(f10.i(str, str2));
                cg6 cg6Var = F0;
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
                        cg6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        cg6Var = obj3;
                    }
                }
                fg6.D0().c(cg6Var, true, false, false, true, uic.t0, null);
                launchActivity.y0(true);
                return;
            case 3:
                j92 j92Var = (j92) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = zArr[0];
                boolean z4 = zArr[1];
                xl3 xl3Var = (xl3) j92Var.b;
                ArrayList arrayList = (ArrayList) j92Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z3) {
                        xl3Var.getMessagesController().A4(longValue, xl3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z4) {
                        xl3Var.getMessagesController().V(0, longValue, true);
                    }
                    xl3Var.getMessagesController().u(longValue);
                }
                xl3Var.z3(false);
                return;
            case 4:
                wdVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                return;
            case 5:
                SharedPreferences.Editor edit = qh7.s1(uic.t0).Z3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((pv2) obj).accept(Boolean.FALSE);
                return;
            case 7:
                zj7 zj7Var = (zj7) obj;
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
                zj7Var.a(i2);
                return;
            case 8:
                bj bjVar = (bj) obj2;
                mkc mkcVar = (mkc) obj;
                String trim = bjVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = xj.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    ul.B3(bjVar);
                    return;
                }
                mkcVar.a(trim);
                wdVar.dismiss();
                return;
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((ww7) obj).getValue();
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
                    z4a.i(uic.t0).z(encryptedChat, null);
                    gk7 a0 = gk7.a0(uic.t0);
                    a0.a.b(new fi7(a0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 10:
                ((xj7) obj2).i(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((rw6) obj).run();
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
                yz yzVar = (yz) obj2;
                uz uzVar = (uz) obj;
                try {
                    int parseInt = Integer.parseInt(uzVar.getText().toString().trim());
                    yzVar.W0(parseInt);
                    yzVar.T1.setValue(parseInt);
                    wdVar.dismiss();
                    return;
                } catch (Throwable th) {
                    ul.B3(uzVar);
                    if4.g(th, true);
                    return;
                }
            case 16:
                wdVar.dismiss();
                ((z70) obj2).b0((View) obj, true);
                return;
            case 18:
                ((gn0) obj2).j0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((r9a) obj).run();
                return;
            case 20:
                ((wo0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                return;
            case 25:
                uw0 uw0Var = (uw0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = qh7.s1(uw0Var.N).q1(uw0Var.V);
                ConnectionsManager.getInstance(uw0Var.N).sendRequest(allowsendmessage, new io0(uw0Var, (String[]) obj, wdVar, (byte) 8));
                return;
        }
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        m11 m11Var = (m11) this.b;
        h01 h01Var = (h01) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        m11Var.e.execute(new ye7(m11Var, arrayList, h01Var, j2, (byte) 3));
    }

    @Override
    public final void run(long j) {
        ul.e3(new pg2((boolean[]) this.b, j, (c61[]) this.c, (byte) 10));
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
