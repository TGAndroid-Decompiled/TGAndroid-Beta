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
import org.telegram.tlgen.TLMethod_account_updateBusinessAwayMessage;
import org.telegram.tlgen.TLMethod_account_updateBusinessGreetingMessage;
import org.telegram.tlgen.TLMethod_messages_deleteQuickReplyShortcut;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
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
public final class e78 implements vd, kz4, aqc, NativeLifecycleLock.NativePointerCallable, nc6, tj8, vi8, OnSuccessListener, gm0, nb4, n8, l18, wpc, wq6, f66, qd9, rh9 {
    public final byte a;
    public final Object b;

    public e78(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                hx5 J0 = bm.J0(bhdVar, false);
                premiumPreviewFragment.p0 = J0;
                premiumPreviewFragment.a.setPadding(0, J0.b, 0, bm.M(48.0f) + premiumPreviewFragment.p0.d);
                bi9 bi9Var = premiumPreviewFragment.a;
                hx5 hx5Var = premiumPreviewFragment.p0;
                bm.z3(bi9Var, hx5Var.a, 0, hx5Var.c, 0);
                hw8 hw8Var = premiumPreviewFragment.V;
                hx5 hx5Var2 = premiumPreviewFragment.p0;
                hw8Var.setPadding(hx5Var2.a, 0, hx5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = bm.M(14.0f);
                    hx5 hx5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, hx5Var3.c, hx5Var3.d);
                }
                return bhd.b;
            default:
                u69 u69Var = (u69) obj;
                u69Var.I = bhdVar.a.f(647);
                u69Var.h.requestLayout();
                return bhd.b;
        }
    }

    @Override
    public final void b() {
        ((ws8) this.b).e();
    }

    @Override
    public final boolean c(xq6 xq6Var, boolean z) {
        hy8 hy8Var = (hy8) this.b;
        if (z) {
            hy8Var.d.Z((Long) xq6Var.getTag(), xq6Var);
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
        ((dh8) this.b).z0(true);
    }

    @Override
    public final boolean e(int i, View view) {
        oe9 oe9Var;
        pe9 pe9Var = (pe9) this.b;
        ArrayList arrayList = pe9Var.n;
        if (pe9Var.f.d(i) == 0 && (oe9Var = pe9Var.G) != null) {
            oe9Var.j(fc7.F1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final void h(int i, int i2) {
        jj8 jj8Var = (jj8) ((o82) this.b).e;
        if (i == jj8Var.b) {
            jj8Var.H = i2;
        } else if (i == jj8Var.r) {
            jj8Var.Q = i2;
        } else if (i == jj8Var.d) {
            jj8Var.J = i2;
        } else if (i == jj8Var.c) {
            jj8Var.I = i2;
        } else if (i == jj8Var.f) {
            jj8Var.K = i2;
        } else if (i == jj8Var.e) {
            jj8Var.L = i2;
        } else if (i == jj8Var.w) {
            jj8Var.S = i2;
        } else if (i == jj8Var.s) {
            jj8Var.R = i2;
        } else if (i == jj8Var.x) {
            jj8Var.T = i2;
        } else if (i == jj8Var.y) {
            jj8Var.V = i2;
        } else if (i == jj8Var.h) {
            jj8Var.M = i2;
        } else if (i == jj8Var.n) {
            jj8Var.N = i2;
        }
        oj4 oj4Var = jj8Var.m0;
        if (oj4Var != null) {
            oj4Var.b(true, false, false);
        }
        jj8Var.d();
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((ay8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    gp2 gp2Var = new gp2(2131232257, 0);
                    gp2Var.r = bm.M(2.0f);
                    gp2Var.s = bm.M(1.0f);
                    spannableString.setSpan(gp2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) wi6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return wi6.H(',', "Stars", num2.intValue());
        }
        return wi6.E(num2.intValue(), ',');
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((PasskeysActivity) obj3).d0((ykc) obj, (View) obj2);
                return;
            default:
                zt8 zt8Var = (zt8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((ykc) obj).H;
                if (obj4 instanceof fc7) {
                    fc7 fc7Var = (fc7) obj4;
                    Bundle bundle = new Bundle();
                    int i = (fc7.E0(fc7Var.k) > 0L ? 1 : (fc7.E0(fc7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = fc7Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", fc7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -fc7.E0(message));
                    }
                    bundle.putInt("message_id", fc7Var.i1());
                    zv1 zv1Var = new zv1(bundle);
                    e eVar = zt8Var.a;
                    om3.C3(zv1Var, fc7Var);
                    eVar.presentFragment(zv1Var);
                    return;
                }
                return;
        }
    }

    @Override
    public final Object k(Object obj) {
        cp7 cp7Var = (cp7) obj;
        return Float.valueOf(((to4) this.b).a / 100.0f);
    }

    @Override
    public final void l(Exception exc) {
        RectF rectF = ProfileActivity.g7;
        zf4.e("mlkit: failed to detect language in selection", exc);
        ((pu) this.b).run();
    }

    @Override
    public final void n(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ((jo8) obj).j(canvas, i);
                return;
            default:
                ic9 ic9Var = (ic9) obj;
                canvas.save();
                RectF rectF = ic9Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + bm.M(30.0f));
                ic9Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        dk8 dk8Var = (dk8) this.b;
        pqb pqbVar = (pqb) obj;
        dk8Var.E0 = true;
        dk8Var.D0 = false;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((f78) obj).a.W1.p();
                return;
            case 1:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                hqa.q = "";
                hqa.v = false;
                hqa.z();
                passcodeActivity.getMediaDataController().p();
                int childCount = passcodeActivity.c.getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i2);
                        if (childAt instanceof fzb) {
                            r1c.X(((fzb) childAt).getTextView(), p0c.y6, null);
                        } else {
                            i2++;
                        }
                    }
                }
                xw7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                return;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) ((t41) obj).c;
                try {
                    bm.v2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.C(false, false);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 12:
                ((js8) obj).finishFragment();
                return;
            case 13:
                ((ds8) obj).a.S.p();
                return;
            case 15:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i3 = PopupNotificationActivity.c0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 21:
                RectF rectF = ProfileActivity.g7;
                ((pz8) obj).a(1);
                return;
            case 25:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((x88) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    hqa.i((gqa) obj2);
                }
                if (hqa.y1 == null) {
                    proxyListActivity.d = false;
                }
                xw7.e().n(proxyListActivity, 286);
                xw7.e().k(286, new Object[0]);
                xw7.e().b(proxyListActivity, 286);
                proxyListActivity.h0(true);
                o82 o82Var = proxyListActivity.a;
                if (o82Var != null) {
                    if (hqa.y1 == null) {
                        o82Var.h(ProxyListActivity.a0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                xb9 xb9Var = (xb9) ((ey8) obj).b;
                bc9 f = bc9.f(xb9.c0(xb9Var));
                ArrayList arrayList2 = xb9Var.b;
                int i5 = f.a;
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    if (f.c(((Integer) arrayList2.get(i6)).intValue()) == null) {
                        arrayList2.remove(i6);
                        i6--;
                    }
                    i6++;
                }
                if (!arrayList2.isEmpty()) {
                    for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                        ac9 c = f.c(((Integer) arrayList2.get(i7)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLMethod_messages_deleteQuickReplyShortcut tLMethod_messages_deleteQuickReplyShortcut = new TLMethod_messages_deleteQuickReplyShortcut();
                        tLMethod_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i5).sendRequest(tLMethod_messages_deleteQuickReplyShortcut, new eh2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new TLMethod_account_updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull a2 = pk7.u1(i5).a2(znc.h(i5).e());
                            if (a2 != null) {
                                a2.flags2 &= -5;
                                a2.business_greeting_message = null;
                                en7.a0(i5).p2(a2, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i5).sendRequest(new TLMethod_account_updateBusinessAwayMessage(), null);
                            TLRPC.UserFull a22 = pk7.u1(i5).a2(znc.h(i5).e());
                            if (a22 != null) {
                                a22.flags2 &= -9;
                                a22.business_away_message = null;
                                en7.a0(i5).p2(a22, true);
                            }
                        }
                    }
                    f.l();
                    en7 a0 = en7.a0(i5);
                    a0.a.b(new w51(a0, arrayList2, (byte) 24));
                    xw7.f(i5).k(124, new Object[0]);
                }
                xb9Var.e0();
                return;
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        kr8 kr8Var = (kr8) this.b;
        xxa xxaVar = kr8Var.f;
        wt4.d(xxaVar, kr8Var.I.e);
        int i2 = p0c.u6;
        zv1 zv1Var = kr8Var.d;
        xxaVar.setTextColor(fp2.f(kr8Var.J.e, p0c.u0(i2, zv1Var.getResourceProvider()), p0c.u0(p0c.j7, zv1Var.getResourceProvider())));
    }

    @Override
    public final void a() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
