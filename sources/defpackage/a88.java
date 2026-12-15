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
public final class a88 implements anc, NativeLifecycleLock.NativePointerCallable, bc6, ei8, gh8, OnSuccessListener, vd, hm0, qb4, n8, yz7, wmc, gq6, t56, ub9, wf9 {
    public final byte a;
    public final Object b;

    public a88(sh3 sh3Var, hi9 hi9Var) {
        this.a = (byte) 28;
        this.b = sh3Var;
    }

    @Override
    public final void b() {
        ((gr8) this.b).e();
    }

    @Override
    public final boolean c(int i, View view) {
        sc9 sc9Var;
        tc9 tc9Var = (tc9) this.b;
        ArrayList arrayList = tc9Var.n;
        if (tc9Var.f.d(i) == 0 && (sc9Var = tc9Var.G) != null) {
            sc9Var.j(db7.C1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final boolean d(hq6 hq6Var, boolean z) {
        sw8 sw8Var = (sw8) this.b;
        if (z) {
            sw8Var.d.a0((Long) hq6Var.getTag(), hq6Var);
            return true;
        }
        return true;
    }

    @Override
    public final void e() {
        ((pf8) this.b).y0(true);
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((lw8) this.b).d;
        if (num.intValue() == 0) {
            if (!privacyControlActivity.getUserConfig().p()) {
                if (privacyControlActivity.B0 == null) {
                    SpannableString spannableString = new SpannableString("l");
                    ip2 ip2Var = new ip2(2131232253, 0);
                    ip2Var.r = bm.M(2.0f);
                    ip2Var.s = bm.M(1.0f);
                    spannableString.setSpan(ip2Var, 0, 1, 33);
                    privacyControlActivity.B0 = spannableString;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) privacyControlActivity.B0);
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.append((CharSequence) ki6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return ki6.H(',', "Stars", num2.intValue());
        }
        return ki6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(int i, int i2) {
        uh8 uh8Var = (uh8) ((t82) this.b).e;
        if (i == uh8Var.b) {
            uh8Var.H = i2;
        } else if (i == uh8Var.r) {
            uh8Var.Q = i2;
        } else if (i == uh8Var.d) {
            uh8Var.J = i2;
        } else if (i == uh8Var.c) {
            uh8Var.I = i2;
        } else if (i == uh8Var.f) {
            uh8Var.K = i2;
        } else if (i == uh8Var.e) {
            uh8Var.L = i2;
        } else if (i == uh8Var.w) {
            uh8Var.S = i2;
        } else if (i == uh8Var.s) {
            uh8Var.R = i2;
        } else if (i == uh8Var.x) {
            uh8Var.T = i2;
        } else if (i == uh8Var.y) {
            uh8Var.V = i2;
        } else if (i == uh8Var.h) {
            uh8Var.M = i2;
        } else if (i == uh8Var.n) {
            uh8Var.N = i2;
        }
        sj4 sj4Var = uh8Var.m0;
        if (sj4Var != null) {
            sj4Var.b(true, false, false);
        }
        uh8Var.d();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((PasskeysActivity) obj3).e0((kic) obj, (View) obj2);
                return;
            case 13:
                js8 js8Var = (js8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((kic) obj).H;
                if (obj4 instanceof db7) {
                    db7 db7Var = (db7) obj4;
                    Bundle bundle = new Bundle();
                    int i = (db7.B0(db7Var.k) > 0L ? 1 : (db7.B0(db7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = db7Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", db7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -db7.B0(message));
                    }
                    bundle.putInt("message_id", db7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    e eVar = js8Var.a;
                    om3.C3(gw1Var, db7Var);
                    eVar.presentFragment(gw1Var);
                    return;
                }
                return;
            case 27:
                gg9.U0((Canvas) obj, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), ((gg9) obj3).o2);
                return;
            default:
                qk9 qk9Var = (qk9) obj3;
                kic kicVar = (kic) obj;
                View view2 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                rk9 rk9Var = qk9Var.w;
                if (kicVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = qk9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(kicVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i2 = rk9.r1;
                            rk9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = qk9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(kicVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i3 = rk9.r1;
                            rk9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = qk9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i4 = rk9.r1;
                            rk9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = kicVar.m;
                    int i5 = rk9.r1;
                    rk9Var.F0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(Exception exc) {
        RectF rectF = ProfileActivity.s7;
        cg4.e("mlkit: failed to detect language in selection", exc);
        ((pu) this.b).run();
    }

    @Override
    public final void n(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((tm8) obj).j(canvas, i);
                return;
            default:
                na9 na9Var = (na9) obj;
                canvas.save();
                RectF rectF = na9Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + bm.M(30.0f));
                na9Var.f(canvas, true, i);
                canvas.restore();
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) ((w41) obj).c;
                try {
                    bm.u2(photoViewer.S4, photoViewer.E, photoViewer.w2, true);
                    photoViewer.A(false, false);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 9:
                ((tq8) obj).finishFragment();
                return;
            case 10:
                ((nq8) obj).a.S.p();
                return;
            case 12:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i2 = PopupNotificationActivity.c0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 18:
                RectF rectF = ProfileActivity.s7;
                ((ay8) obj).a(1);
                return;
            case 22:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((g78) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    joa.i((ioa) obj2);
                }
                if (joa.x1 == null) {
                    proxyListActivity.d = false;
                }
                uv7.e().n(proxyListActivity, 283);
                uv7.e().k(283, new Object[0]);
                uv7.e().b(proxyListActivity, 283);
                proxyListActivity.i0(true);
                t82 t82Var = proxyListActivity.a;
                if (t82Var != null) {
                    if (joa.x1 == null) {
                        t82Var.h(ProxyListActivity.b0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                ca9 ca9Var = (ca9) ((rw8) obj).b;
                ga9 f = ga9.f(ca9.d0(ca9Var));
                ArrayList arrayList2 = ca9Var.b;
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
                        fa9 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new eh2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = oj7.s1(i4).Y1(ilc.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                cm7.a0(i4).p2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = oj7.s1(i4).Y1(ilc.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                cm7.a0(i4).p2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    cm7 a0 = cm7.a0(i4);
                    a0.a.b(new z51(a0, arrayList2, (byte) 24));
                    uv7.f(i4).k(124, new Object[0]);
                }
                ca9Var.f0();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        oi8 oi8Var = (oi8) this.b;
        iob iobVar = (iob) obj;
        oi8Var.E0 = true;
        oi8Var.D0 = false;
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                xw5 I0 = bm.I0(rddVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, bm.M(48.0f) + premiumPreviewFragment.p0.d);
                gg9 gg9Var = premiumPreviewFragment.a;
                xw5 xw5Var = premiumPreviewFragment.p0;
                bm.y3(gg9Var, xw5Var.a, 0, xw5Var.c, 0);
                pu8 pu8Var = premiumPreviewFragment.V;
                xw5 xw5Var2 = premiumPreviewFragment.p0;
                pu8Var.setPadding(xw5Var2.a, 0, xw5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = bm.M(14.0f);
                    xw5 xw5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, xw5Var3.c, xw5Var3.d);
                }
                return rdd.b;
            default:
                a59 a59Var = (a59) obj;
                a59Var.I = rddVar.a.f(647);
                a59Var.h.requestLayout();
                return rdd.b;
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        up8 up8Var = (up8) this.b;
        yva yvaVar = up8Var.f;
        wt4.d(yvaVar, up8Var.I.e);
        int i2 = gyb.u6;
        gw1 gw1Var = up8Var.d;
        yvaVar.setTextColor(hp2.f(up8Var.J.e, gyb.u0(i2, gw1Var.getResourceProvider()), gyb.u0(gyb.j7, gw1Var.getResourceProvider())));
    }

    public a88(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void E(float f, int i) {
    }
}
