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
public final class o implements nd, RequestTimeDelegate, qs, id9, nqc, i98, rj7, qec, k01, o01, RequestDelegateTimestamp {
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
        ((hm0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(n01 n01Var) {
        String str;
        int i;
        n01 n01Var2;
        p01 p01Var = (p01) this.b;
        o01 o01Var = (o01) this.c;
        if (n01Var.a == 0 && p01Var.b == 0) {
            int i2 = n01Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(n01Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                n01Var2 = new n01(n01Var.a, n01Var.b, n01Var.c, n01Var.d, 0, n01Var.f);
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
                n01Var2 = new n01(n01Var.a, n01Var.b, n01Var.c, n01Var.d, Math.max(i, 0), hashMap);
            }
            o01Var.b(n01Var2);
            return;
        }
        o01Var.b(n01Var);
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                ro0 ro0Var = (ro0) obj2;
                ro0 ro0Var2 = (ro0) obj;
                if (i == 1) {
                    ro0Var.a(null);
                    return;
                } else if (i != 3) {
                    ro0Var2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                fkc fkcVar = (fkc) obj2;
                fkc fkcVar2 = (fkc) obj;
                if (i == 1) {
                    fkcVar.a(null);
                    return;
                } else if (i != 3) {
                    fkcVar2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void cancel() {
        ((f11) this.b).b.removeCallbacks((x30) this.c);
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        float f3;
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            mtb mtbVar = oVar.Q0;
            if (mtbVar != null) {
                boolean w = mtbVar.w();
                mtb mtbVar2 = oVar.Q0;
                if (w) {
                    mtbVar2.e(false);
                    return;
                }
                mtbVar2.e(false);
            }
            qx adapter = mVar.getAdapter();
            if ((view instanceof zw) && adapter.F != null) {
                zw zwVar = (zw) view;
                if (oVar.I0 == 0) {
                    if ((!zwVar.c || f >= view.getMeasuredWidth() / 2) && !zwVar.d) {
                        TLObject c2 = kh7.s1(oVar.Y).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = nic.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new zt(oVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = org.telegram.ui.o.w(pageBlock);
                if (w2 instanceof gx) {
                    w2 = ((gx) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    kh7.s1(oVar.Y).I3(ne2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                    oVar.l(false, true);
                } else if (w2 instanceof mx) {
                    mx mxVar = (mx) w2;
                    oVar.O(mxVar.a.articles.get(mxVar.b).url, null, null);
                } else if (w2 instanceof TL_iv.pageBlockDetails) {
                    View v = org.telegram.ui.o.v(view);
                    if (v instanceof bv) {
                        oVar.d = null;
                        oVar.f = null;
                        if (adapter.e.indexOf(pageBlock) >= 0) {
                            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                            pageblockdetails.open = !pageblockdetails.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            bv bvVar = (bv) v;
                            AnimatedArrowDrawable animatedArrowDrawable = bvVar.f;
                            if (pageblockdetails.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            bvVar.invalidate();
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
    public final void g(boolean z) {
        ps0 ps0Var = (ps0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        bw1 j0 = ps0Var.j0();
        if (j0 != null) {
            j0.removeSelfFromStack();
        }
        ps0Var.finishFragment();
        ps0Var.getNotificationCenter().k(rt7.L2, Long.valueOf(ps0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override
    public final void j(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((zt0) this.b).p0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void n(qd qdVar, int i) {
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
                k11 g = qdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new qc((byte) 0), new p(b1Var, g, tL_aiComposeTone, (byte) 0));
                return;
            case 1:
                ((nn) obj2).g(((boolean[]) obj)[0]);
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
                xf6 F0 = ag6.D0().F0(a10.i(str, str2));
                xf6 xf6Var = F0;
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
                        xf6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        xf6Var = obj3;
                    }
                }
                ag6.D0().c(xf6Var, true, false, false, true, nic.t0, null);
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
                        rl3Var.getMessagesController().A4(longValue, rl3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z4) {
                        rl3Var.getMessagesController().V(0, longValue, true);
                    }
                    rl3Var.getMessagesController().u(longValue);
                }
                rl3Var.A3(false);
                return;
            case 4:
                qdVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                return;
            case 5:
                SharedPreferences.Editor edit = kh7.s1(nic.t0).Z3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((lv2) obj).accept(Boolean.FALSE);
                return;
            case 7:
                tj7 tj7Var = (tj7) obj;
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
                tj7Var.a(i2);
                return;
            case 8:
                vi viVar = (vi) obj2;
                fkc fkcVar = (fkc) obj;
                String trim = viVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = rj.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    pl.B3(viVar);
                    return;
                }
                fkcVar.a(trim);
                qdVar.dismiss();
                return;
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((pw7) obj).getValue();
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
                    p4a.i(nic.t0).z(encryptedChat, null);
                    ak7 a0 = ak7.a0(nic.t0);
                    a0.a.b(new zh7(a0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 10:
                ((rj7) obj2).g(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((lw6) obj).run();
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
                tz tzVar = (tz) obj2;
                pz pzVar = (pz) obj;
                try {
                    int parseInt = Integer.parseInt(pzVar.getText().toString().trim());
                    tzVar.W0(parseInt);
                    tzVar.T1.setValue(parseInt);
                    qdVar.dismiss();
                    return;
                } catch (Throwable th) {
                    pl.B3(pzVar);
                    ef4.g(th, true);
                    return;
                }
            case 16:
                qdVar.dismiss();
                ((u70) obj2).b0((View) obj, true);
                return;
            case 18:
                ((bn0) obj2).j0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((g9a) obj).run();
                return;
            case 20:
                ((ro0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                return;
            case 25:
                pw0 pw0Var = (pw0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = kh7.s1(pw0Var.N).q1(pw0Var.V);
                ConnectionsManager.getInstance(pw0Var.N).sendRequest(allowsendmessage, new do0(pw0Var, (String[]) obj, qdVar, (byte) 8));
                return;
        }
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        h11 h11Var = (h11) this.b;
        c01 c01Var = (c01) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        h11Var.e.execute(new ke7(h11Var, arrayList, c01Var, j2, (byte) 3));
    }

    @Override
    public final void run(long j) {
        pl.e3(new kg2((boolean[]) this.b, j, (x51[]) this.c, (byte) 10));
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
