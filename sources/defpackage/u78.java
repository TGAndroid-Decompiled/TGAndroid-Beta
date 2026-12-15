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
public final class u78 implements omc, NativeLifecycleLock.NativePointerCallable, wb6, yh8, ah8, OnSuccessListener, vd, hm0, nb4, n8, sz7, kmc, bq6, o56, ob9, qf9 {
    public final byte a;
    public final Object b;

    public u78(sh3 sh3Var, bi9 bi9Var) {
        this.a = (byte) 28;
        this.b = sh3Var;
    }

    @Override
    public final void b() {
        ((ar8) this.b).e();
    }

    @Override
    public final boolean c(int i, View view) {
        mc9 mc9Var;
        nc9 nc9Var = (nc9) this.b;
        ArrayList arrayList = nc9Var.n;
        if (nc9Var.f.d(i) == 0 && (mc9Var = nc9Var.G) != null) {
            mc9Var.j(xa7.C1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
            return true;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        return PeerConnectionFactory.c((MediaConstraints) this.b, j);
    }

    @Override
    public final boolean d(cq6 cq6Var, boolean z) {
        mw8 mw8Var = (mw8) this.b;
        if (z) {
            mw8Var.d.a0((Long) cq6Var.getTag(), cq6Var);
            return true;
        }
        return true;
    }

    @Override
    public final void e() {
        ((jf8) this.b).y0(true);
    }

    @Override
    public final Object f(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((fw8) this.b).d;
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
                spannableStringBuilder.append((CharSequence) fi6.H(',', "Stars", num2.intValue()));
                return spannableStringBuilder;
            }
            return fi6.H(',', "Stars", num2.intValue());
        }
        return fi6.E(num2.intValue(), ',');
    }

    @Override
    public final void i(int i, int i2) {
        oh8 oh8Var = (oh8) ((t82) this.b).e;
        if (i == oh8Var.b) {
            oh8Var.H = i2;
        } else if (i == oh8Var.r) {
            oh8Var.Q = i2;
        } else if (i == oh8Var.d) {
            oh8Var.J = i2;
        } else if (i == oh8Var.c) {
            oh8Var.I = i2;
        } else if (i == oh8Var.f) {
            oh8Var.K = i2;
        } else if (i == oh8Var.e) {
            oh8Var.L = i2;
        } else if (i == oh8Var.w) {
            oh8Var.S = i2;
        } else if (i == oh8Var.s) {
            oh8Var.R = i2;
        } else if (i == oh8Var.x) {
            oh8Var.T = i2;
        } else if (i == oh8Var.y) {
            oh8Var.V = i2;
        } else if (i == oh8Var.h) {
            oh8Var.M = i2;
        } else if (i == oh8Var.n) {
            oh8Var.N = i2;
        }
        pj4 pj4Var = oh8Var.m0;
        if (pj4Var != null) {
            pj4Var.b(true, false, false);
        }
        oh8Var.d();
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
                ((PasskeysActivity) obj3).e0((zhc) obj, (View) obj2);
                return;
            case 13:
                ds8 ds8Var = (ds8) obj3;
                View view = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                Object obj4 = ((zhc) obj).H;
                if (obj4 instanceof xa7) {
                    xa7 xa7Var = (xa7) obj4;
                    Bundle bundle = new Bundle();
                    int i = (xa7.B0(xa7Var.k) > 0L ? 1 : (xa7.B0(xa7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = xa7Var.k;
                    if (i >= 0) {
                        bundle.putLong("user_id", xa7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -xa7.B0(message));
                    }
                    bundle.putInt("message_id", xa7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    e eVar = ds8Var.a;
                    nm3.C3(gw1Var, xa7Var);
                    eVar.presentFragment(gw1Var);
                    return;
                }
                return;
            case 27:
                ag9.U0((Canvas) obj, (RectF) obj2, ((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), ((ag9) obj3).o2);
                return;
            default:
                kk9 kk9Var = (kk9) obj3;
                zhc zhcVar = (zhc) obj;
                View view2 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                lk9 lk9Var = kk9Var.w;
                if (zhcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = kk9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(zhcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i2 = lk9.r1;
                            lk9Var.F0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = kk9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(zhcVar.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i3 = lk9.r1;
                            lk9Var.F0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = kk9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i4 = lk9.r1;
                            lk9Var.F0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = zhcVar.m;
                    int i5 = lk9.r1;
                    lk9Var.F0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(Exception exc) {
        RectF rectF = ProfileActivity.s7;
        zf4.e("mlkit: failed to detect language in selection", exc);
        ((pu) this.b).run();
    }

    @Override
    public final void n(Canvas canvas, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                ((nm8) obj).j(canvas, i);
                return;
            default:
                ha9 ha9Var = (ha9) obj;
                canvas.save();
                RectF rectF = ha9Var.r;
                canvas.translate(-rectF.left, (-rectF.top) + bm.M(30.0f));
                ha9Var.f(canvas, true, i);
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
                    zf4.g(e, true);
                    return;
                }
            case 9:
                ((nq8) obj).finishFragment();
                return;
            case 10:
                ((hq8) obj).a.S.p();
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
                    zf4.g(e2, true);
                    return;
                }
            case 18:
                RectF rectF = ProfileActivity.s7;
                ((ux8) obj).a(1);
                return;
            case 22:
                ProxyListActivity proxyListActivity = (ProxyListActivity) ((a78) obj).c;
                ArrayList arrayList = proxyListActivity.F;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    doa.i((coa) obj2);
                }
                if (doa.x1 == null) {
                    proxyListActivity.d = false;
                }
                ov7.e().n(proxyListActivity, 283);
                ov7.e().k(283, new Object[0]);
                ov7.e().b(proxyListActivity, 283);
                proxyListActivity.i0(true);
                t82 t82Var = proxyListActivity.a;
                if (t82Var != null) {
                    if (doa.x1 == null) {
                        t82Var.h(ProxyListActivity.b0(proxyListActivity), 0);
                    }
                    proxyListActivity.a.F();
                    return;
                }
                return;
            default:
                w99 w99Var = (w99) ((lw8) obj).b;
                aa9 f = aa9.f(w99.d0(w99Var));
                ArrayList arrayList2 = w99Var.b;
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
                        z99 c = f.c(((Integer) arrayList2.get(i6)).intValue());
                        f.b.remove(c);
                        f.a(c.b);
                        TLRPC.TL_messages_deleteQuickReplyShortcut tL_messages_deleteQuickReplyShortcut = new TLRPC.TL_messages_deleteQuickReplyShortcut();
                        tL_messages_deleteQuickReplyShortcut.shortcut_id = c.a;
                        ConnectionsManager.getInstance(i4).sendRequest(tL_messages_deleteQuickReplyShortcut, new eh2((byte) 6));
                        if ("hello".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessGreetingMessage(), null);
                            TLRPC.UserFull Y1 = ij7.s1(i4).Y1(wkc.h(i4).e());
                            if (Y1 != null) {
                                Y1.flags2 &= -5;
                                Y1.business_greeting_message = null;
                                wl7.a0(i4).o2(Y1, true);
                            }
                        } else if ("away".equals(c.b)) {
                            ConnectionsManager.getInstance(i4).sendRequest(new TL_account.updateBusinessAwayMessage(), null);
                            TLRPC.UserFull Y12 = ij7.s1(i4).Y1(wkc.h(i4).e());
                            if (Y12 != null) {
                                Y12.flags2 &= -9;
                                Y12.business_away_message = null;
                                wl7.a0(i4).o2(Y12, true);
                            }
                        }
                    }
                    f.l();
                    wl7 a0 = wl7.a0(i4);
                    a0.a.b(new z51(a0, arrayList2, (byte) 24));
                    ov7.f(i4).k(124, new Object[0]);
                }
                w99Var.f0();
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        ii8 ii8Var = (ii8) this.b;
        wnb wnbVar = (wnb) obj;
        ii8Var.E0 = true;
        ii8Var.D0 = false;
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                sw5 I0 = bm.I0(eddVar, false);
                premiumPreviewFragment.p0 = I0;
                premiumPreviewFragment.a.setPadding(0, I0.b, 0, bm.M(48.0f) + premiumPreviewFragment.p0.d);
                ag9 ag9Var = premiumPreviewFragment.a;
                sw5 sw5Var = premiumPreviewFragment.p0;
                bm.y3(ag9Var, sw5Var.a, 0, sw5Var.c, 0);
                ju8 ju8Var = premiumPreviewFragment.V;
                sw5 sw5Var2 = premiumPreviewFragment.p0;
                ju8Var.setPadding(sw5Var2.a, 0, sw5Var2.c, 0);
                FrameLayout frameLayout = premiumPreviewFragment.K;
                if (frameLayout != null) {
                    int i = premiumPreviewFragment.p0.a;
                    int M = bm.M(14.0f);
                    sw5 sw5Var3 = premiumPreviewFragment.p0;
                    frameLayout.setPadding(i, M, sw5Var3.c, sw5Var3.d);
                }
                return edd.b;
            default:
                u49 u49Var = (u49) obj;
                u49Var.I = eddVar.a.f(647);
                u49Var.h.requestLayout();
                return edd.b;
        }
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        op8 op8Var = (op8) this.b;
        sva svaVar = op8Var.f;
        tt4.d(svaVar, op8Var.I.e);
        int i2 = vxb.u6;
        gw1 gw1Var = op8Var.d;
        svaVar.setTextColor(hp2.f(op8Var.J.e, vxb.u0(i2, gw1Var.getResourceProvider()), vxb.u0(vxb.j7, gw1Var.getResourceProvider())));
    }

    public u78(Object obj, byte b) {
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
    public final void F(float f, int i) {
    }
}
