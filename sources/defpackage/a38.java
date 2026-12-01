package defpackage;

import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;
public final class a38 implements bx4, nhc, NativeLifecycleLock.NativePointerCallable, k86, sd8, uc8, OnSuccessListener, ed, kl0, y94, l8, rv7, jhc, qm6, f26, c79, gb9 {
    public final byte a;
    public final Object b;

    public a38(dg3 dg3Var, vd9 vd9Var) {
        this.a = (byte) 29;
        this.b = dg3Var;
    }

    @Override
    public final boolean a(rm6 rm6Var, boolean z) {
        js8 js8Var = (js8) this.b;
        if (z) {
            js8Var.d.Y((Long) rm6Var.getTag(), rm6Var);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c(int i, View view) {
        b89 b89Var;
        c89 c89Var = (c89) this.b;
        ArrayList arrayList = c89Var.n;
        if (c89Var.f.d(i) == 0 && (b89Var = c89Var.G) != null) {
            b89Var.h(z77.B1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final void d() {
        ((wm8) this.b).e();
    }

    @Override
    public final void e() {
        ((cb8) this.b).y0(true);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((as8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    zn2 zn2Var = new zn2(2131232251, 0);
                    zn2Var.r = gl.M(2.0f);
                    zn2Var.s = gl.M(1.0f);
                    spannableString.setSpan(zn2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ue6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return ue6.H(',', "Stars", num2.intValue());
        }
        return ue6.E(num2.intValue(), ',');
    }

    @Override
    public final Object i(Object obj) {
        sk7 sk7Var = (sk7) obj;
        return Float.valueOf(((vm4) this.b).a / 100.0f);
    }

    @Override
    public final void j(int i, int i2) {
        id8 id8Var = (id8) ((c30) this.b).e;
        if (i == id8Var.b) {
            id8Var.H = i2;
        } else if (i == id8Var.r) {
            id8Var.Q = i2;
        } else if (i == id8Var.d) {
            id8Var.J = i2;
        } else if (i == id8Var.c) {
            id8Var.I = i2;
        } else if (i == id8Var.f) {
            id8Var.K = i2;
        } else if (i == id8Var.e) {
            id8Var.L = i2;
        } else if (i == id8Var.w) {
            id8Var.S = i2;
        } else if (i == id8Var.s) {
            id8Var.R = i2;
        } else if (i == id8Var.x) {
            id8Var.T = i2;
        } else if (i == id8Var.y) {
            id8Var.V = i2;
        } else if (i == id8Var.h) {
            id8Var.M = i2;
        } else if (i == id8Var.n) {
            id8Var.N = i2;
        }
        qh4 qh4Var = id8Var.m0;
        if (qh4Var != null) {
            qh4Var.b(true, false, false);
        }
        id8Var.d();
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((PasskeysActivity) obj3).c0((cdc) obj, (View) obj2);
                return;
            case 14:
                zn8 zn8Var = (zn8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((cdc) obj).H;
                if (obj4 instanceof z77) {
                    z77 z77Var = (z77) obj4;
                    Bundle bundle = new Bundle();
                    int i = (z77.B0(z77Var.k) > 0L ? 1 : (z77.B0(z77Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = z77Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", z77.B0(message));
                    } else {
                        bundle.putLong("chat_id", -z77.B0(message));
                    }
                    bundle.putInt("message_id", z77Var.e1());
                    ov1 ov1Var = new ov1(bundle);
                    e eVar = zn8Var.a;
                    yk3.B3(ov1Var, z77Var);
                    eVar.presentFragment(ov1Var);
                    return;
                }
                return;
            default:
                ((qb9) obj3).S0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
        }
    }

    @Override
    public final void n(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((hi8) obj).j(canvas, i);
                return;
            default:
                v59 v59Var = (v59) obj;
                canvas.save();
                RectF rectF = v59Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + gl.M(30.0f));
                v59Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void o(Exception exc) {
        RectF rectF = ProfileActivity.Z6;
        zd4.e("mlkit: failed to detect language in selection", exc);
        ((qt) this.b).run();
    }

    @Override
    public final void onSuccess(Object obj) {
        ce8 ce8Var = (ce8) this.b;
        bjb bjbVar = (bjb) obj;
        ce8Var.E0 = true;
        ce8Var.D0 = false;
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                kt5 I0 = gl.I0(b8dVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, gl.M(48.0f) + premiumPreviewFragment.p0.d);
                qb9 qb9Var = premiumPreviewFragment.a;
                kt5 kt5Var = premiumPreviewFragment.p0;
                gl.w3(qb9Var, kt5Var.a, 0, kt5Var.c, 0);
                fq8 fq8Var = premiumPreviewFragment.V;
                kt5 kt5Var2 = premiumPreviewFragment.p0;
                fq8Var.setPadding(kt5Var2.a, 0, kt5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = gl.M(14.0f);
                    kt5 kt5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, kt5Var3.c, kt5Var3.d);
                }
                return b8d.b;
            default:
                h09 h09Var = (h09) obj;
                h09Var.I = b8dVar.a.f(647);
                h09Var.h.requestLayout();
                return b8d.b;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) ((z31) obj).c;
                try {
                    gl.s2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.A(false, false);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 10:
                ((im8) obj).finishFragment();
                return;
            case 11:
                ((cm8) obj).a.S.p();
                return;
            case 13:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i2 = PopupNotificationActivity.c0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 19:
                RectF rectF = ProfileActivity.Z6;
                ((rt8) obj).a(1);
                return;
            case 23:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((u28) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    sja.i((rja) obj2);
                }
                if (sja.x1 == null) {
                    proxyListActivity.d = false;
                }
                kr7.e().n(proxyListActivity, 281);
                kr7.e().k(281, new Object[0]);
                kr7.e().b(proxyListActivity, 281);
                proxyListActivity.g0(true);
                c30 c30Var = proxyListActivity.a;
                if (c30Var != null) {
                    if (sja.x1 == null) {
                        c30Var.h(ProxyListActivity.Z(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                k59 k59Var = (k59) ((is8) obj).b;
                o59 f = o59.f(k59.b0(k59Var));
                ArrayList arrayList2 = k59Var.b;
                int i4 = f.a;
                int i5 = 0;
                while (i5 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i5)).intValue()) == null) {
                        arrayList2.remove(i5);
                        i5--;
                    }
                    i5++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        n59 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new ag2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = fg7.s1(i4).Y1(yfc.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                ui7.a0(i4).l2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = fg7.s1(i4).Y1(yfc.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                ui7.a0(i4).l2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    ui7 a0 = ui7.a0(i4);
                    a0.a.c(new c51(a0, arrayList2, (byte) 24));
                    kr7.f(i4).k(122, new Object[0]);
                }
                k59Var.d0();
                return;
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        jl8 jl8Var = (jl8) this.b;
        ara araVar = jl8Var.f;
        xr4.d(araVar, jl8Var.I.e);
        int i2 = zsb.A6;
        ov1 ov1Var = jl8Var.d;
        araVar.setTextColor(yn2.f(jl8Var.J.e, zsb.v0(i2, ov1Var.getResourceProvider()), zsb.v0(zsb.p7, ov1Var.getResourceProvider())));
    }

    public a38(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void D(float f, int i) {
    }
}
