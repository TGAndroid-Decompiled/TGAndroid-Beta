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
public final class o implements ed, RequestTimeDelegate, cs, fb9, vnc, g78, mi7, bcc, xz0, b01, RequestDelegateTimestamp {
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
        ((ul0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(a01 a01Var) {
        String str;
        int i;
        a01 a01Var2;
        c01 c01Var = (c01) this.b;
        b01 b01Var = (b01) this.c;
        if (a01Var.a == 0 && c01Var.b == 0) {
            int i2 = a01Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(a01Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                a01Var2 = new a01(a01Var.a, a01Var.b, a01Var.c, a01Var.d, 0, a01Var.f);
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
                a01Var2 = new a01(a01Var.a, a01Var.b, a01Var.c, a01Var.d, Math.max(i, 0), hashMap);
            }
            b01Var.b(a01Var2);
            return;
        }
        b01Var.b(a01Var);
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                eo0 eo0Var = (eo0) obj2;
                eo0 eo0Var2 = (eo0) obj;
                if (i == 1) {
                    eo0Var.a(null);
                    return;
                } else if (i != 3) {
                    eo0Var2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                phc phcVar = (phc) obj2;
                phc phcVar2 = (phc) obj;
                if (i == 1) {
                    phcVar.a(null);
                    return;
                } else if (i != 3) {
                    phcVar2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void cancel() {
        ((s01) this.b).b.removeCallbacks((j30) this.c);
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((mt0) this.b).o0(false, 0L, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        float f3;
        org.telegram.ui.o oVar = (org.telegram.ui.o) this.b;
        m mVar = (m) this.c;
        if (oVar.L == null || i - 1 >= 0) {
            brb brbVar = oVar.Q0;
            if (brbVar != null) {
                boolean w = brbVar.w();
                brb brbVar2 = oVar.Q0;
                if (w) {
                    brbVar2.e(false);
                    return;
                }
                brbVar2.e(false);
            }
            cx adapter = mVar.getAdapter();
            if ((view instanceof lw) && adapter.F != null) {
                lw lwVar = (lw) view;
                if (oVar.I0 == 0) {
                    if ((!lwVar.c || f >= view.getMeasuredWidth() / 2) && !lwVar.d) {
                        TLObject c2 = fg7.s1(oVar.Y).c2("previews");
                        if (c2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.F.id, (TLRPC.User) c2);
                            return;
                        }
                        int i2 = yfc.t0;
                        long j = adapter.F.id;
                        oVar.Z(true);
                        TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                        tL_contacts_resolveUsername.username = "previews";
                        oVar.I0 = ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new lt(oVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = org.telegram.ui.o.w(pageBlock);
                if (w2 instanceof sw) {
                    w2 = ((sw) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    fg7.s1(oVar.Y).H3(ae2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.N, 2, null);
                    oVar.l(false, true);
                } else if (w2 instanceof yw) {
                    yw ywVar = (yw) w2;
                    oVar.O(ywVar.a.articles.get(ywVar.b).url, null, null);
                } else if (w2 instanceof TL_iv.pageBlockDetails) {
                    View v = org.telegram.ui.o.v(view);
                    if (v instanceof nu) {
                        oVar.d = null;
                        oVar.f = null;
                        if (adapter.e.indexOf(pageBlock) >= 0) {
                            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                            pageblockdetails.open = !pageblockdetails.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            nu nuVar = (nu) v;
                            AnimatedArrowDrawable animatedArrowDrawable = nuVar.f;
                            if (pageblockdetails.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            nuVar.invalidate();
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
        cs0 cs0Var = (cs0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        ov1 i0 = cs0Var.i0();
        if (i0 != null) {
            i0.removeSelfFromStack();
        }
        cs0Var.finishFragment();
        cs0Var.getNotificationCenter().k(kr7.J2, Long.valueOf(cs0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override
    public final void r(hd hdVar, int i) {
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
                x01 g = hdVar.g(-1, true, true);
                g.d();
                TL_aicompose.deleteTone deletetone = new TL_aicompose.deleteTone();
                deletetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(b1Var.a).sendRequestTyped(deletetone, new hc((byte) 0), new p(b1Var, g, tL_aiComposeTone, (byte) 0));
                return;
            case 1:
                ((zm) obj2).i(((boolean[]) obj)[0]);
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
                re6 F0 = ue6.D0().F0(m00.i(str, str2));
                re6 re6Var = F0;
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
                        re6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        re6Var = obj3;
                    }
                }
                ue6.D0().c(re6Var, true, false, false, true, yfc.t0, null);
                launchActivity.y0(true);
                return;
            case 3:
                r82 r82Var = (r82) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = zArr[0];
                boolean z4 = zArr[1];
                yk3 yk3Var = (yk3) r82Var.b;
                ArrayList arrayList = (ArrayList) r82Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z3) {
                        yk3Var.getMessagesController().z4(longValue, yk3Var.getMessagesController().X1(l), null, null, false);
                    }
                    if (z4) {
                        yk3Var.getMessagesController().V(0, longValue, true);
                    }
                    yk3Var.getMessagesController().u(longValue);
                }
                yk3Var.z3(false);
                return;
            case 4:
                hdVar.dismiss();
                ((y0) obj2).a(((EditText) obj).getText().toString());
                return;
            case 5:
                SharedPreferences.Editor edit = fg7.s1(yfc.t0).X3.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((su2) obj).accept(Boolean.FALSE);
                return;
            case 7:
                oi7 oi7Var = (oi7) obj;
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
                oi7Var.a(i2);
                return;
            case 8:
                mi miVar = (mi) obj2;
                phc phcVar = (phc) obj;
                String trim = miVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = ij.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    gl.A3(miVar);
                    return;
                }
                phcVar.a(trim);
                hdVar.dismiss();
                return;
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((lu7) obj).getValue();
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
                    n2a.i(yfc.t0).z(encryptedChat, null);
                    ui7 a0 = ui7.a0(yfc.t0);
                    a0.a.c(new ug7(a0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 10:
                ((mi7) obj2).i(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((gv6) obj).run();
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
                fz fzVar = (fz) obj2;
                bz bzVar = (bz) obj;
                try {
                    int parseInt = Integer.parseInt(bzVar.getText().toString().trim());
                    fzVar.W0(parseInt);
                    fzVar.T1.setValue(parseInt);
                    hdVar.dismiss();
                    return;
                } catch (Throwable th) {
                    gl.A3(bzVar);
                    zd4.g(th, true);
                    return;
                }
            case 16:
                hdVar.dismiss();
                ((g70) obj2).a0((View) obj, true);
                return;
            case 18:
                ((om0) obj2).i0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((g7a) obj).run();
                return;
            case 20:
                ((eo0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                return;
            case 25:
                cw0 cw0Var = (cw0) obj2;
                TL_bots.allowSendMessage allowsendmessage = new TL_bots.allowSendMessage();
                allowsendmessage.bot = fg7.s1(cw0Var.N).q1(cw0Var.V);
                ConnectionsManager.getInstance(cw0Var.N).sendRequest(allowsendmessage, new qn0(cw0Var, (String[]) obj, hdVar, (byte) 8));
                return;
        }
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<TL_phone.TL_groupCallStreamChannel> arrayList;
        u01 u01Var = (u01) this.b;
        pz0 pz0Var = (pz0) this.c;
        long j2 = 0;
        if (tLObject instanceof TL_phone.groupCallStreamChannels) {
            arrayList = ((TL_phone.groupCallStreamChannels) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        u01Var.e.execute(new md7(u01Var, arrayList, pz0Var, j2, (byte) 3));
    }

    @Override
    public final void run(long j) {
        gl.d3(new xf2((boolean[]) this.b, j, (k51[]) this.c, (byte) 10));
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
