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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class n implements ve, RequestTimeDelegate, cu, do9, gpe, sj8, rs7, nbe, e21, i21, RequestDelegateTimestamp {
    public final byte a;
    public final Object b;
    public final Object c;

    public n(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(View view, RectF rectF) {
        ((eo0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(h21 h21Var) {
        String str;
        int i;
        h21 h21Var2;
        j21 j21Var = (j21) this.b;
        i21 i21Var = (i21) this.c;
        if (h21Var.a == 0 && j21Var.b == 0) {
            int i2 = h21Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(h21Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                h21Var2 = new h21(h21Var.a, h21Var.b, h21Var.c, h21Var.d, 0, h21Var.f);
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
                h21Var2 = new h21(h21Var.a, h21Var.b, h21Var.c, h21Var.d, Math.max(i, 0), hashMap);
            }
            i21Var.b(h21Var2);
            return;
        }
        i21Var.b(h21Var);
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                oq0 oq0Var = (oq0) obj2;
                oq0 oq0Var2 = (oq0) obj;
                if (i == 1) {
                    oq0Var.a(null);
                    return;
                } else if (i != 3) {
                    oq0Var2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                qhe qheVar = (qhe) obj2;
                qhe qheVar2 = (qhe) obj;
                if (i == 1) {
                    qheVar.a(null);
                    return;
                } else if (i != 3) {
                    qheVar2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void cancel() {
        ((z21) this.b).b.removeCallbacks((y20) this.c);
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        float f3;
        o oVar = (o) this.b;
        m mVar = (m) this.c;
        if (oVar.O == null || i - 1 >= 0) {
            qpd qpdVar = oVar.T0;
            if (qpdVar != null) {
                boolean w = qpdVar.w();
                qpd qpdVar2 = oVar.T0;
                if (w) {
                    qpdVar2.e(false);
                    return;
                }
                qpdVar2.e(false);
            }
            bz adapter = mVar.getAdapter();
            if ((view instanceof ky) && adapter.I != null) {
                ky kyVar = (ky) view;
                if (oVar.L0 == 0) {
                    if ((!kyVar.c || f >= view.getMeasuredWidth() / 2) && !kyVar.d) {
                        TLObject g2 = kq7.w1(oVar.b0).g2("previews");
                        if (g2 instanceof TLRPC.TL_user) {
                            oVar.N(adapter.I.id, (TLRPC.User) g2);
                            return;
                        }
                        int i2 = mfe.w0;
                        long j = adapter.I.id;
                        oVar.Z(true);
                        ?? tLMethod = new TLMethod();
                        tLMethod.username = "previews";
                        oVar.L0 = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new kv(oVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = o.w(pageBlock);
                if (w2 instanceof ry) {
                    w2 = ((ry) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    kq7.w1(oVar.b0).O3(yg2.K(((TL_iv.pageBlockChannel) w2).channel, false), oVar.Q, 2, null);
                    oVar.l(false, true);
                } else if (w2 instanceof xy) {
                    xy xyVar = (xy) w2;
                    oVar.O(xyVar.a.articles.get(xyVar.b).url, null, null);
                } else if (w2 instanceof TL_iv.pageBlockDetails) {
                    View v = o.v(view);
                    if (v instanceof lw) {
                        oVar.d = null;
                        oVar.f = null;
                        if (adapter.e.indexOf(pageBlock) >= 0) {
                            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                            pageblockdetails.open = !pageblockdetails.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            lw lwVar = (lw) v;
                            AnimatedArrowDrawable animatedArrowDrawable = lwVar.f;
                            if (pageblockdetails.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            lwVar.invalidate();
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
    public final void e(d4c d4cVar) {
        ((rv0) this.b).x0(false, 0L, d4cVar, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void o(df dfVar, int i) {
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
                f31 h = dfVar.h(-1, true, true);
                h.d();
                ?? tLMethod = new TLMethod();
                tLMethod.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                ConnectionsManager.getInstance(a1Var.a).sendRequestTyped(tLMethod, new oc((byte) 0), new o(a1Var, h, tL_aiComposeTone, (byte) 0));
                return;
            case 1:
                ((ap) obj2).p(((boolean[]) obj)[0]);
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
                no6 F0 = qo6.D0().F0(w50.i(str, str2));
                no6 no6Var = F0;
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
                        no6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        no6Var = obj3;
                    }
                }
                qo6.D0().c(no6Var, true, false, false, true, mfe.w0, null);
                launchActivity.z0(true);
                return;
            case 3:
                eb2 eb2Var = (eb2) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z3 = zArr[0];
                boolean z4 = zArr[1];
                zp3 zp3Var = (zp3) eb2Var.b;
                ArrayList arrayList = (ArrayList) eb2Var.c;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Long l = (Long) arrayList.get(i3);
                    long longValue = l.longValue();
                    if (z3) {
                        zp3Var.getMessagesController().G4(longValue, zp3Var.getMessagesController().b2(l), null, null, false);
                    }
                    if (z4) {
                        zp3Var.getMessagesController().V(0, longValue, true);
                    }
                    zp3Var.getMessagesController().u(longValue);
                }
                zp3Var.H3(false);
                return;
            case 4:
                dfVar.dismiss();
                ((pw1) obj2).a(((EditText) obj).getText().toString());
                return;
            case 5:
                SharedPreferences.Editor edit = kq7.w1(mfe.w0).c4.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 6:
                ((AtomicBoolean) obj2).set(true);
                ((gy2) obj).accept(Boolean.FALSE);
                return;
            case 7:
                ts7 ts7Var = (ts7) obj;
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
                ts7Var.a(i2);
                return;
            case 8:
                hk hkVar = (hk) obj2;
                qhe qheVar = (qhe) obj;
                String trim = hkVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = dl.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    an.E3(hkVar);
                    return;
                }
                qheVar.a(trim);
                dfVar.dismiss();
                return;
            case 9:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i5 = encryptedChat.ttl;
                int value = ((c68) obj).getValue();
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
                    tfa.i(mfe.w0).z(encryptedChat, null);
                    at7 b0 = at7.b0(mfe.w0);
                    b0.a.b(new zq7(b0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 10:
                ((rs7) obj2).p(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((h57) obj).run();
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
                i10 i10Var = (i10) obj2;
                e10 e10Var = (e10) obj;
                try {
                    int parseInt = Integer.parseInt(e10Var.getText().toString().trim());
                    i10Var.X0(parseInt);
                    i10Var.W1.setValue(parseInt);
                    dfVar.dismiss();
                    return;
                } catch (Throwable th) {
                    an.E3(e10Var);
                    mk4.g(th, true);
                    return;
                }
            case 16:
                dfVar.dismiss();
                ((o90) obj2).j0((View) obj, true);
                return;
            case 18:
                ((zo0) obj2).r0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((tka) obj).run();
                return;
            case 20:
                ((oq0) obj2).a((TLRPC.TL_premiumGiftCodeOption) obj);
                return;
            case 25:
                hy0 hy0Var = (hy0) obj2;
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = kq7.w1(hy0Var.Q).u1(hy0Var.b0);
                ConnectionsManager.getInstance(hy0Var.Q).sendRequest(tLMethod2, new aq0(hy0Var, (String[]) obj, dfVar, (byte) 8));
                return;
        }
    }

    @Override
    public final void p(boolean z) {
        iu0 iu0Var = (iu0) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        rx1 r0 = iu0Var.r0();
        if (r0 != null) {
            r0.removeSelfFromStack();
        }
        iu0Var.finishFragment();
        iu0Var.getNotificationCenter().k(e38.L2, Long.valueOf(iu0Var.a), user, null, Boolean.valueOf(z));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<m3c> arrayList;
        c31 c31Var = (c31) this.b;
        w11 w11Var = (w11) this.c;
        long j2 = 0;
        if (tLObject instanceof hpc) {
            arrayList = ((hpc) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        c31Var.e.execute(new sn7(c31Var, arrayList, w11Var, j2, (byte) 3));
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void run(long j) {
        an.h3(new zi2((boolean[]) this.b, j, (v71[]) this.c, (byte) 10));
    }

    @Override
    public final void q(View view, float f, float f2) {
    }
}
