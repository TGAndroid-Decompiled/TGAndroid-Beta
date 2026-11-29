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
public final class o implements fe, RequestTimeDelegate, dt, j99, ylc, i58, fh7, cac, l01, p01, RequestDelegateTimestamp {
    public final byte a;
    public final Object b;
    public final Object c;

    public o(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void A(boolean z) {
        rs0 rs0Var = (rs0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        zv1 j0 = rs0Var.j0();
        if (j0 != null) {
            j0.removeSelfFromStack();
        }
        rs0Var.finishFragment();
        rs0Var.getNotificationCenter().k(op7.J2, Long.valueOf(rs0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override
    public final void a(View view, RectF rectF) {
        ((jm0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(o01 o01Var) {
        String str;
        int i;
        o01 o01Var2;
        q01 q01Var = (q01) this.b;
        p01 p01Var = (p01) this.c;
        if (o01Var.a == 0 && q01Var.b == 0) {
            int i2 = o01Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(o01Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                o01Var2 = new o01(o01Var.a, o01Var.b, o01Var.c, o01Var.d, 0, o01Var.f);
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
                o01Var2 = new o01(o01Var.a, o01Var.b, o01Var.c, o01Var.d, Math.max(i, 0), hashMap);
            }
            p01Var.b(o01Var2);
            return;
        }
        p01Var.b(o01Var);
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                to0 to0Var = (to0) obj2;
                to0 to0Var2 = (to0) obj;
                if (i == 1) {
                    to0Var.a(null);
                    return;
                } else if (i != 3) {
                    to0Var2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                rfc rfcVar = (rfc) obj2;
                rfc rfcVar2 = (rfc) obj;
                if (i == 1) {
                    rfcVar.a(null);
                    return;
                } else if (i != 3) {
                    rfcVar2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void cancel() {
        ((g11) this.b).b.removeCallbacks((x30) this.c);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        float f3;
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            cpb cpbVar = oVar.Q0;
            if (cpbVar != null) {
                boolean w = cpbVar.w();
                cpb cpbVar2 = oVar.Q0;
                if (w) {
                    cpbVar2.e(false);
                    return;
                }
                cpbVar2.e(false);
            }
            ey adapter = mVar.getAdapter();
            if ((view instanceof mx) && adapter.F != null) {
                mx mxVar = (mx) view;
                if (oVar.I0 == 0) {
                    if ((!mxVar.c || f >= view.getMeasuredWidth() / 2) && !mxVar.d) {
                        TLObject d2 = ye7.t1(oVar.Y).d2("previews");
                        if (d2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) d2);
                            return;
                        }
                        int i2 = aec.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new mu(oVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = org.telegram.ui.o.w(pageBlock);
                if (w2 instanceof tx) {
                    w2 = ((tx) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    ye7.t1(oVar.Y).I3(de2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                    oVar.l(false, true);
                } else if (w2 instanceof zx) {
                    zx zxVar = (zx) w2;
                    oVar.O(zxVar.a.articles.get(zxVar.b).url, null, null);
                } else if (w2 instanceof TL_iv.pageBlockDetails) {
                    View v = org.telegram.ui.o.v(view);
                    if (v instanceof ov) {
                        oVar.d = null;
                        oVar.f = null;
                        if (adapter.e.indexOf(pageBlock) >= 0) {
                            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                            pageblockdetails.open = !pageblockdetails.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            ov ovVar = (ov) v;
                            AnimatedArrowDrawable animatedArrowDrawable = ovVar.f;
                            if (pageblockdetails.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            ovVar.invalidate();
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
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((au0) this.b).p0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        i11 i11Var = (i11) this.b;
        d01 d01Var = (d01) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        i11Var.e.execute(new gc7(i11Var, arrayList, d01Var, j2, (byte) 3));
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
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
                l11 g = ieVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new lc((byte) 0), new p(b1Var, g, tL_aiComposeTone, (byte) 0));
                return;
            case 1:
                ((ao) obj2).A(((boolean[]) obj)[0]);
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
                ld6 F0 = nd6.D0().F0(b10.i(str, str2));
                ld6 ld6Var = F0;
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
                        ld6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        ld6Var = obj3;
                    }
                }
                nd6.D0().c(ld6Var, true, false, false, true, aec.t0, null);
                launchActivity.y0(true);
                return;
            case 3:
                t82 t82Var = (t82) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = zArr[0];
                boolean z4 = zArr[1];
                bl3 bl3Var = (bl3) t82Var.b;
                ArrayList arrayList = (ArrayList) t82Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z3) {
                        bl3Var.getMessagesController().A4(longValue, bl3Var.getMessagesController().Y1(l), null, null, false);
                    }
                    if (z4) {
                        bl3Var.getMessagesController().V(0, longValue, true);
                    }
                    bl3Var.getMessagesController().u(longValue);
                }
                bl3Var.A3(false);
                return;
            case 4:
                ieVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                return;
            case 5:
                SharedPreferences.Editor edit = ye7.t1(aec.t0).X3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((uu2) obj).accept(Boolean.FALSE);
                return;
            case 7:
                hh7 hh7Var = (hh7) obj;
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
                hh7Var.a(i2);
                return;
            case 8:
                nj njVar = (nj) obj2;
                rfc rfcVar = (rfc) obj;
                String trim = njVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = jk.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    hm.z3(njVar);
                    return;
                }
                rfcVar.a(trim);
                ieVar.dismiss();
                return;
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((ns7) obj).getValue();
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
                    p0a.i(aec.t0).z(encryptedChat, null);
                    nh7 a0 = nh7.a0(aec.t0);
                    a0.a.c(new of7(a0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 10:
                ((fh7) obj2).A(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((bu6) obj).run();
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
                    tzVar.c1(parseInt);
                    tzVar.X1.setValue(parseInt);
                    ieVar.dismiss();
                    return;
                } catch (Throwable th) {
                    hm.z3(pzVar);
                    fd4.g(th, true);
                    return;
                }
            case 16:
                ieVar.dismiss();
                ((w70) obj2).b0((View) obj, true);
                return;
            case 18:
                ((dn0) obj2).j0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((g5a) obj).run();
                return;
            case 20:
                ((to0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                return;
            case 25:
                qw0 qw0Var = (qw0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = ye7.t1(qw0Var.N).r1(qw0Var.V);
                ConnectionsManager.getInstance(qw0Var.N).sendRequest(allowsendmessage, new fo0(qw0Var, (String[]) obj, ieVar, (byte) 8));
                return;
        }
    }

    @Override
    public final void run(long j) {
        hm.c3(new ag2((boolean[]) this.b, j, (y51[]) this.c, (byte) 10));
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
