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
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class n implements te, RequestTimeDelegate, qt, gb9, vrf, r88, ni7, def, s01, w01, RequestDelegateTimestamp {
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
        ((cn0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(v01 v01Var) {
        String str;
        int i;
        v01 v01Var2;
        x01 x01Var = (x01) this.b;
        w01 w01Var = (w01) this.c;
        if (v01Var.a == 0 && x01Var.b == 0) {
            int i2 = v01Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(v01Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                v01Var2 = new v01(v01Var.a, v01Var.b, v01Var.c, v01Var.d, 0, v01Var.f);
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
                v01Var2 = new v01(v01Var.a, v01Var.b, v01Var.c, v01Var.d, Math.max(i, 0), hashMap);
            }
            w01Var.b(v01Var2);
            return;
        }
        w01Var.b(v01Var);
    }

    @Override
    public final void cancel() {
        ((n11) this.b).b.removeCallbacks((e20) this.c);
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                yjf yjfVar = (yjf) obj2;
                yjf yjfVar2 = (yjf) obj;
                if (i == 1) {
                    yjfVar.a(null);
                    return;
                } else if (i != 3) {
                    yjfVar2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                kp0 kp0Var = (kp0) obj2;
                kp0 kp0Var2 = (kp0) obj;
                if (i == 1) {
                    kp0Var.a(null);
                    return;
                } else if (i != 3) {
                    kp0Var2.a(null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        float f3;
        l lVar = (l) this.b;
        k kVar = (k) this.c;
        if (lVar.O == null || i - 1 >= 0) {
            ate ateVar = lVar.T0;
            if (ateVar != null) {
                boolean w = ateVar.w();
                ate ateVar2 = lVar.T0;
                if (w) {
                    ateVar2.e(false);
                    return;
                }
                ateVar2.e(false);
            }
            iy adapter = kVar.getAdapter();
            if ((view instanceof qx) && adapter.I != null) {
                qx qxVar = (qx) view;
                if (lVar.L0 == 0) {
                    if ((!qxVar.c || f >= view.getMeasuredWidth() / 2) && !qxVar.d) {
                        TLObject g2 = gg7.w1(lVar.b0).g2("previews");
                        if (g2 instanceof ead) {
                            lVar.N(adapter.I.id, (s8d) g2);
                            return;
                        }
                        int i2 = zhf.w0;
                        long j = adapter.I.id;
                        lVar.Z(true);
                        ?? tLMethod = new TLMethod();
                        tLMethod.username = "previews";
                        lVar.L0 = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new xu(lVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                wjc wjcVar = (wjc) adapter.d.get(i);
                wjc w2 = l.w(wjcVar);
                if (w2 instanceof xx) {
                    w2 = ((xx) w2).b;
                }
                if (w2 instanceof ikc) {
                    gg7.w1(lVar.b0).M3(gd2.K(false, ((ikc) w2).channel), lVar.Q, 2, null);
                    lVar.l(false, true);
                } else if (w2 instanceof ey) {
                    ey eyVar = (ey) w2;
                    lVar.O(eyVar.a.articles.get(eyVar.b).url, null, null);
                } else if (w2 instanceof mkc) {
                    View v = l.v(view);
                    if (v instanceof wv) {
                        lVar.d = null;
                        lVar.f = null;
                        if (adapter.e.indexOf(wjcVar) >= 0) {
                            mkc mkcVar = (mkc) w2;
                            mkcVar.open = !mkcVar.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            wv wvVar = (wv) v;
                            AnimatedArrowDrawable animatedArrowDrawable = wvVar.f;
                            if (mkcVar.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            wvVar.invalidate();
                            if (abs != 0) {
                                int i3 = i + 1;
                                if (mkcVar.open) {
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
    public final void f(t0c t0cVar) {
        ((gu0) this.b).w0(false, 0L, t0cVar, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void q(bf bfVar, int i) {
        String str;
        byte b = this.a;
        int i2 = 3600;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj2;
                kkb kkbVar = (kkb) obj;
                t11 h = bfVar.h(-1, true, true);
                h.d();
                ?? tLMethod = new TLMethod();
                tLMethod.tone = kbi.b(kkbVar);
                ConnectionsManager.getInstance(a1Var.a).sendRequestTyped(tLMethod, new mc((byte) 0), new p(a1Var, h, kkbVar, (byte) 0));
                return;
            case 1:
                bfVar.dismiss();
                ((x0) obj2).a(((EditText) obj).getText().toString());
                return;
            case 2:
                SharedPreferences.Editor edit = gg7.w1(zhf.w0).c4.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 3:
                ((AtomicBoolean) obj2).set(true);
                ((au2) obj).accept(Boolean.FALSE);
                return;
            case 4:
                pi7 pi7Var = (pi7) obj;
                int i3 = ((int[]) obj2)[0];
                if (i3 == 0) {
                    i2 = 900;
                } else if (i3 != 1) {
                    if (i3 == 2) {
                        i2 = 28800;
                    } else {
                        i2 = Integer.MAX_VALUE;
                    }
                }
                pi7Var.a(i2);
                return;
            case 5:
                zj zjVar = (zj) obj2;
                yjf yjfVar = (yjf) obj;
                String trim = zjVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = sk.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    pm.E3(zjVar);
                    return;
                }
                yjfVar.a(trim);
                bfVar.dismiss();
                return;
            case 6:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i4 = encryptedChat.ttl;
                int value = ((vv7) obj).getValue();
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
                if (i4 != encryptedChat.ttl) {
                    t1a.i(zhf.w0).z(encryptedChat, null);
                    wi7 c0 = wi7.c0(zhf.w0);
                    c0.a.b(new ug7(c0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 7:
                ((ni7) obj2).s(((boolean[]) obj)[0]);
                return;
            case 8:
                y72 y72Var = (y72) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z2 = zArr[0];
                boolean z3 = zArr[1];
                jl3 jl3Var = (jl3) y72Var.b;
                ArrayList arrayList = (ArrayList) y72Var.c;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Long l = (Long) arrayList.get(i5);
                    long longValue = l.longValue();
                    if (z2) {
                        jl3Var.getMessagesController().E4(longValue, jl3Var.getMessagesController().b2(l), null, null, false);
                    }
                    if (z3) {
                        jl3Var.getMessagesController().V(0, longValue, true);
                    }
                    jl3Var.getMessagesController().u(longValue);
                }
                jl3Var.H3(false);
                return;
            case 9:
                k9c k9cVar = (k9c) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                boolean z4 = k9cVar.official;
                String str2 = k9cVar.lang_code;
                if (z4) {
                    str = "remote_";
                } else {
                    str = "unofficial_";
                }
                of6 F0 = rf6.D0().F0(c50.i(str, str2));
                of6 of6Var = F0;
                if (F0 == null) {
                    ?? obj3 = new Object();
                    obj3.a = k9cVar.native_name;
                    obj3.b = k9cVar.name;
                    obj3.c = k9cVar.lang_code;
                    obj3.e = k9cVar.base_lang_code;
                    obj3.f = k9cVar.plural_code;
                    obj3.g = k9cVar.rtl;
                    if (k9cVar.official) {
                        obj3.d = "remote";
                        of6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        of6Var = obj3;
                    }
                }
                rf6.D0().c(of6Var, true, false, false, true, zhf.w0, null);
                launchActivity.z0(true);
                return;
            case 10:
                ((po) obj2).s(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((ft6) obj).run();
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
                p00 p00Var = (p00) obj2;
                l00 l00Var = (l00) obj;
                try {
                    int parseInt = Integer.parseInt(l00Var.getText().toString().trim());
                    p00Var.X0(parseInt);
                    p00Var.W1.setValue(parseInt);
                    bfVar.dismiss();
                    return;
                } catch (Throwable th) {
                    pm.E3(l00Var);
                    qe4.g(th, true);
                    return;
                }
            case 16:
                bfVar.dismiss();
                ((t80) obj2).i0((View) obj, true);
                return;
            case 18:
                ((xn0) obj2).q0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((k6a) obj).run();
                return;
            case 20:
                ((kp0) obj2).a((qpc) obj);
                return;
            case 25:
                ww0 ww0Var = (ww0) obj2;
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = gg7.w1(ww0Var.Q).u1(ww0Var.b0);
                ConnectionsManager.getInstance(ww0Var.Q).sendRequest(tLMethod2, new wo0(ww0Var, (String[]) obj, bfVar, (byte) 8));
                return;
        }
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar, long j) {
        ArrayList<czb> arrayList;
        q11 q11Var = (q11) this.b;
        k01 k01Var = (k01) this.c;
        long j2 = 0;
        if (tLObject instanceof esd) {
            arrayList = ((esd) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        q11Var.e.execute(new dd7(q11Var, arrayList, k01Var, j2, (byte) 3));
    }

    @Override
    public final void s(boolean z) {
        zs0 zs0Var = (zs0) this.b;
        s8d s8dVar = (s8d) this.c;
        wu1 q0 = zs0Var.q0();
        if (q0 != null) {
            q0.removeSelfFromStack();
        }
        zs0Var.finishFragment();
        zs0Var.getNotificationCenter().k(ws7.L2, Long.valueOf(zs0Var.a), s8dVar, null, Boolean.valueOf(z));
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void run(long j) {
        pm.h3(new bf2((boolean[]) this.b, j, (g61[]) this.c, (byte) 10));
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
