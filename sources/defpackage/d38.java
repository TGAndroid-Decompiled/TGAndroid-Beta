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
public final class d38 implements cx4, qhc, NativeLifecycleLock.NativePointerCallable, l86, vd8, xc8, OnSuccessListener, ed, kl0, z94, l8, uv7, mhc, rm6, g26, f79, jb9 {
    public final byte a;
    public final Object b;

    public d38(dg3 dg3Var, yd9 yd9Var) {
        this.a = (byte) 29;
        this.b = dg3Var;
    }

    @Override
    public final boolean a(sm6 sm6Var, boolean z) {
        ms8 ms8Var = (ms8) this.b;
        if (z) {
            ms8Var.d.Y((Long) sm6Var.getTag(), sm6Var);
            return true;
        }
        return true;
    }

    @Override
    public final boolean c(int i, View view) {
        e89 e89Var;
        f89 f89Var = (f89) this.b;
        ArrayList arrayList = f89Var.n;
        if (f89Var.f.d(i) == 0 && (e89Var = f89Var.G) != null) {
            e89Var.h(a87.B1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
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
        ((zm8) this.b).e();
    }

    @Override
    public final void e() {
        ((fb8) this.b).y0(true);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((ds8) this.b).d;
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
                spannableStringBuilder.append((CharSequence) ve6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return ve6.H(',', "Stars", num2.intValue());
        }
        return ve6.E(num2.intValue(), ',');
    }

    @Override
    public final Object i(Object obj) {
        tk7 tk7Var = (tk7) obj;
        return Float.valueOf(((wm4) this.b).a / 100.0f);
    }

    @Override
    public final void j(int i, int i2) {
        ld8 ld8Var = (ld8) ((c30) this.b).e;
        if (i == ld8Var.b) {
            ld8Var.H = i2;
        } else if (i == ld8Var.r) {
            ld8Var.Q = i2;
        } else if (i == ld8Var.d) {
            ld8Var.J = i2;
        } else if (i == ld8Var.c) {
            ld8Var.I = i2;
        } else if (i == ld8Var.f) {
            ld8Var.K = i2;
        } else if (i == ld8Var.e) {
            ld8Var.L = i2;
        } else if (i == ld8Var.w) {
            ld8Var.S = i2;
        } else if (i == ld8Var.s) {
            ld8Var.R = i2;
        } else if (i == ld8Var.x) {
            ld8Var.T = i2;
        } else if (i == ld8Var.y) {
            ld8Var.V = i2;
        } else if (i == ld8Var.h) {
            ld8Var.M = i2;
        } else if (i == ld8Var.n) {
            ld8Var.N = i2;
        }
        rh4 rh4Var = ld8Var.m0;
        if (rh4Var != null) {
            rh4Var.b(true, false, false);
        }
        ld8Var.d();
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
                ((PasskeysActivity) obj3).c0((fdc) obj, (View) obj2);
                return;
            case 14:
                co8 co8Var = (co8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((fdc) obj).H;
                if (obj4 instanceof a87) {
                    a87 a87Var = (a87) obj4;
                    Bundle bundle = new Bundle();
                    int i = (a87.B0(a87Var.k) > 0L ? 1 : (a87.B0(a87Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = a87Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", a87.B0(message));
                    } else {
                        bundle.putLong("chat_id", -a87.B0(message));
                    }
                    bundle.putInt("message_id", a87Var.e1());
                    ov1 ov1Var = new ov1(bundle);
                    e eVar = co8Var.a;
                    yk3.B3(ov1Var, a87Var);
                    eVar.presentFragment(ov1Var);
                    return;
                }
                return;
            default:
                ((tb9) obj3).S0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
        }
    }

    @Override
    public final void n(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((ki8) obj).j(canvas, i);
                return;
            default:
                y59 y59Var = (y59) obj;
                canvas.save();
                RectF rectF = y59Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + gl.M(30.0f));
                y59Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void o(Exception exc) {
        RectF rectF = ProfileActivity.Z6;
        ae4.e("mlkit: failed to detect language in selection", exc);
        ((qt) this.b).run();
    }

    @Override
    public final void onSuccess(Object obj) {
        fe8 fe8Var = (fe8) this.b;
        ejb ejbVar = (ejb) obj;
        fe8Var.E0 = true;
        fe8Var.D0 = false;
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                lt5 I0 = gl.I0(e8dVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, gl.M(48.0f) + premiumPreviewFragment.p0.d);
                tb9 tb9Var = premiumPreviewFragment.a;
                lt5 lt5Var = premiumPreviewFragment.p0;
                gl.w3(tb9Var, lt5Var.a, 0, lt5Var.c, 0);
                iq8 iq8Var = premiumPreviewFragment.V;
                lt5 lt5Var2 = premiumPreviewFragment.p0;
                iq8Var.setPadding(lt5Var2.a, 0, lt5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = gl.M(14.0f);
                    lt5 lt5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, lt5Var3.c, lt5Var3.d);
                }
                return e8d.b;
            default:
                k09 k09Var = (k09) obj;
                k09Var.I = e8dVar.a.f(647);
                k09Var.h.requestLayout();
                return e8d.b;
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
                    ae4.g(e, true);
                    return;
                }
            case 10:
                ((lm8) obj).finishFragment();
                return;
            case 11:
                ((fm8) obj).a.S.p();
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
                    ae4.g(e2, true);
                    return;
                }
            case 19:
                RectF rectF = ProfileActivity.Z6;
                ((ut8) obj).a(1);
                return;
            case 23:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((x28) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    vja.i((uja) obj2);
                }
                if (vja.x1 == null) {
                    proxyListActivity.d = false;
                }
                nr7.e().n(proxyListActivity, 281);
                nr7.e().k(281, new Object[0]);
                nr7.e().b(proxyListActivity, 281);
                proxyListActivity.g0(true);
                c30 c30Var = proxyListActivity.a;
                if (c30Var != null) {
                    if (vja.x1 == null) {
                        c30Var.h(ProxyListActivity.Z(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                n59 n59Var = (n59) ((ls8) obj).b;
                r59 f = r59.f(n59.b0(n59Var));
                ArrayList arrayList2 = n59Var.b;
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
                        q59 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new ag2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = fg7.s1(i4).Y1(bgc.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                vi7.a0(i4).l2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = fg7.s1(i4).Y1(bgc.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                vi7.a0(i4).l2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    vi7 a0 = vi7.a0(i4);
                    a0.a.c(new c51(a0, arrayList2, (byte) 24));
                    nr7.f(i4).k(122, new Object[0]);
                }
                n59Var.d0();
                return;
        }
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        ml8 ml8Var = (ml8) this.b;
        dra draVar = ml8Var.f;
        yr4.d(draVar, ml8Var.I.e);
        int i2 = ctb.A6;
        ov1 ov1Var = ml8Var.d;
        draVar.setTextColor(yn2.f(ml8Var.J.e, ctb.v0(i2, ov1Var.getResourceProvider()), ctb.v0(ctb.p7, ov1Var.getResourceProvider())));
    }

    public d38(Object obj, byte b) {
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
