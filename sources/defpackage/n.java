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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class n implements re, RequestTimeDelegate, ot, ze9, uff, mb8, ol7, g2f, c11, g11, RequestDelegateTimestamp {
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
        ((in0) this.b).i(rectF.left, rectF.top);
        View view2 = (View) ((WeakReference) this.c).get();
        if (view2 != null) {
            view2.invalidate();
        }
    }

    @Override
    public final void b(f11 f11Var) {
        String str;
        int i;
        f11 f11Var2;
        h11 h11Var = (h11) this.b;
        g11 g11Var = (g11) this.c;
        if (f11Var.a == 0 && h11Var.b == 0) {
            int i2 = f11Var.c;
            if (i2 > 0) {
                str = NativeInstance.probeListenerAudio(f11Var.b, i2);
            } else {
                str = null;
            }
            if (str == null) {
                f11Var2 = new f11(f11Var.a, f11Var.b, f11Var.c, f11Var.d, 0, f11Var.f);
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
                f11Var2 = new f11(f11Var.a, f11Var.b, f11Var.c, f11Var.d, Math.max(i, 0), hashMap);
            }
            g11Var.b(f11Var2);
            return;
        }
        g11Var.b(f11Var);
    }

    @Override
    public final void cancel() {
        ((x11) this.b).b.removeCallbacks((j20) this.c);
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                rp0 rp0Var = (rp0) obj2;
                rp0 rp0Var2 = (rp0) obj;
                if (i == 1) {
                    rp0Var.a(null);
                    return;
                } else if (i != 3) {
                    rp0Var2.a(null);
                    return;
                } else {
                    return;
                }
            default:
                d8f d8fVar = (d8f) obj2;
                d8f d8fVar2 = (d8f) obj;
                if (i == 1) {
                    d8fVar.a(null);
                    return;
                } else if (i != 3) {
                    d8fVar2.a(null);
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
            che cheVar = lVar.T0;
            if (cheVar != null) {
                boolean w = cheVar.w();
                che cheVar2 = lVar.T0;
                if (w) {
                    cheVar2.e(false);
                    return;
                }
                cheVar2.e(false);
            }
            my adapter = kVar.getAdapter();
            if ((view instanceof ux) && adapter.I != null) {
                ux uxVar = (ux) view;
                if (lVar.L0 == 0) {
                    if ((!uxVar.c || f >= view.getMeasuredWidth() / 2) && !uxVar.d) {
                        TLObject g2 = gj7.w1(lVar.b0).g2("previews");
                        if (g2 instanceof y0d) {
                            lVar.N(adapter.I.id, (qzc) g2);
                            return;
                        }
                        int i2 = b6f.w0;
                        long j = adapter.I.id;
                        lVar.Z(true);
                        ?? tLMethod = new TLMethod();
                        tLMethod.username = "previews";
                        lVar.L0 = ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new wu(lVar, i2, j));
                    }
                }
            } else if (i >= 0 && i < adapter.d.size()) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) adapter.d.get(i);
                TL_iv.PageBlock w2 = l.w(pageBlock);
                if (w2 instanceof cy) {
                    w2 = ((cy) w2).b;
                }
                if (w2 instanceof TL_iv.pageBlockChannel) {
                    gj7.w1(lVar.b0).O3(pe2.K(((TL_iv.pageBlockChannel) w2).channel, false), lVar.Q, 2, null);
                    lVar.l(false, true);
                } else if (w2 instanceof iy) {
                    iy iyVar = (iy) w2;
                    lVar.O(iyVar.a.articles.get(iyVar.b).url, null, null);
                } else if (w2 instanceof TL_iv.pageBlockDetails) {
                    View v = l.v(view);
                    if (v instanceof xv) {
                        lVar.d = null;
                        lVar.f = null;
                        if (adapter.e.indexOf(pageBlock) >= 0) {
                            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) w2;
                            pageblockdetails.open = !pageblockdetails.open;
                            int b = adapter.b();
                            adapter.M();
                            int abs = Math.abs(adapter.b() - b);
                            xv xvVar = (xv) v;
                            AnimatedArrowDrawable animatedArrowDrawable = xvVar.f;
                            if (pageblockdetails.open) {
                                f3 = 0.0f;
                            } else {
                                f3 = 1.0f;
                            }
                            animatedArrowDrawable.a(f3);
                            xvVar.invalidate();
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
    public final void f(y2c y2cVar) {
        ((ru0) this.b).x0(false, 0L, y2cVar, (TwoStepVerificationActivity) this.c);
    }

    @Override
    public final void n(boolean z) {
        kt0 kt0Var = (kt0) this.b;
        qzc qzcVar = (qzc) this.c;
        yv1 r0 = kt0Var.r0();
        if (r0 != null) {
            r0.removeSelfFromStack();
        }
        kt0Var.finishFragment();
        kt0Var.getNotificationCenter().k(yv7.L2, Long.valueOf(kt0Var.a), qzcVar, null, Boolean.valueOf(z));
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        ArrayList<i1c> arrayList;
        a21 a21Var = (a21) this.b;
        u01 u01Var = (u01) this.c;
        long j2 = 0;
        if (tLObject instanceof qgd) {
            arrayList = ((qgd) tLObject).channels;
            if (!arrayList.isEmpty() && arrayList.get(0).last_timestamp_ms > 0) {
                j2 = arrayList.get(0).last_timestamp_ms + 1000;
            }
        } else {
            arrayList = null;
        }
        a21Var.e.execute(new kg7(a21Var, arrayList, u01Var, j2, (byte) 3));
    }

    @Override
    public final void u(ze zeVar, int i) {
        String str;
        byte b = this.a;
        int i2 = 3600;
        boolean z = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj2;
                npb npbVar = (npb) obj;
                d21 h = zeVar.h(-1, true, true);
                h.d();
                ?? tLMethod = new TLMethod();
                tLMethod.tone = ozh.b(npbVar);
                ConnectionsManager.getInstance(a1Var.a).sendRequestTyped(tLMethod, new lc((byte) 0), new p(a1Var, h, npbVar, (byte) 0));
                return;
            case 1:
                zeVar.dismiss();
                ((av1) obj2).a(((EditText) obj).getText().toString());
                return;
            case 2:
                SharedPreferences.Editor edit = gj7.w1(b6f.w0).c4.edit();
                edit.remove("color_" + ((String) obj2));
                edit.commit();
                ((Runnable) obj).run();
                return;
            case 3:
                ((AtomicBoolean) obj2).set(true);
                ((ov2) obj).accept(Boolean.FALSE);
                return;
            case 4:
                ql7 ql7Var = (ql7) obj;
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
                ql7Var.a(i2);
                return;
            case 5:
                xj xjVar = (xj) obj2;
                d8f d8fVar = (d8f) obj;
                String trim = xjVar.getText().toString().trim();
                if (!TextUtils.isEmpty(trim)) {
                    z = qk.a.matcher(trim.trim()).matches();
                }
                if (!z) {
                    nm.E3(xjVar);
                    return;
                }
                d8fVar.a(trim);
                zeVar.dismiss();
                return;
            case 6:
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj2;
                int i4 = encryptedChat.ttl;
                int value = ((wy7) obj).getValue();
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
                    y5a.i(b6f.w0).z(encryptedChat, null);
                    xl7 b0 = xl7.b0(b6f.w0);
                    b0.a.b(new tj7(b0, encryptedChat, (byte) 0));
                    return;
                }
                return;
            case 7:
                ((ol7) obj2).n(((boolean[]) obj)[0]);
                return;
            case 8:
                e92 e92Var = (e92) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z2 = zArr[0];
                boolean z3 = zArr[1];
                zm3 zm3Var = (zm3) e92Var.b;
                ArrayList arrayList = (ArrayList) e92Var.c;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Long l = (Long) arrayList.get(i5);
                    long longValue = l.longValue();
                    if (z2) {
                        zm3Var.getMessagesController().G4(longValue, zm3Var.getMessagesController().b2(l), null, null, false);
                    }
                    if (z3) {
                        zm3Var.getMessagesController().V(0, longValue, true);
                    }
                    zm3Var.getMessagesController().u(longValue);
                }
                zm3Var.H3(false);
                return;
            case 9:
                oac oacVar = (oac) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                boolean z4 = oacVar.official;
                String str2 = oacVar.lang_code;
                if (z4) {
                    str = "remote_";
                } else {
                    str = "unofficial_";
                }
                hi6 F0 = ki6.D0().F0(h50.i(str, str2));
                hi6 hi6Var = F0;
                if (F0 == null) {
                    ?? obj3 = new Object();
                    obj3.a = oacVar.native_name;
                    obj3.b = oacVar.name;
                    obj3.c = oacVar.lang_code;
                    obj3.e = oacVar.base_lang_code;
                    obj3.f = oacVar.plural_code;
                    obj3.g = oacVar.rtl;
                    if (oacVar.official) {
                        obj3.d = "remote";
                        hi6Var = obj3;
                    } else {
                        obj3.d = "unofficial";
                        hi6Var = obj3;
                    }
                }
                ki6.D0().c(hi6Var, true, false, false, true, b6f.w0, null);
                launchActivity.z0(true);
                return;
            case 10:
                ((no) obj2).n(((boolean[]) obj)[0]);
                return;
            case 11:
                ((SharedPreferences) obj2).edit().putBoolean("proxycheckstatusip", true).apply();
                ((jy6) obj).run();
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
                t00 t00Var = (t00) obj2;
                p00 p00Var = (p00) obj;
                try {
                    int parseInt = Integer.parseInt(p00Var.getText().toString().trim());
                    t00Var.X0(parseInt);
                    t00Var.W1.setValue(parseInt);
                    zeVar.dismiss();
                    return;
                } catch (Throwable th) {
                    nm.E3(p00Var);
                    tg4.g(th, true);
                    return;
                }
            case 16:
                zeVar.dismiss();
                ((y80) obj2).j0((View) obj, true);
                return;
            case 18:
                ((do0) obj2).r0((HashSet) obj);
                return;
            case 19:
                ((AtomicBoolean) obj2).set(true);
                ((paa) obj).run();
                return;
            case 20:
                ((rp0) obj2).a((ckc) obj);
                return;
            case 25:
                hx0 hx0Var = (hx0) obj2;
                ?? tLMethod2 = new TLMethod();
                tLMethod2.bot = gj7.w1(hx0Var.Q).u1(hx0Var.b0);
                ConnectionsManager.getInstance(hx0Var.Q).sendRequest(tLMethod2, new dp0(hx0Var, (String[]) obj, zeVar, (byte) 8));
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void run(long j) {
        nm.h3(new ng2((boolean[]) this.b, j, (r61[]) this.c, (byte) 10));
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
