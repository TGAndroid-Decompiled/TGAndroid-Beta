package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
public final class hk1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public hk1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        im1 im1Var;
        lxb lxbVar;
        int[] iArr;
        um5 um5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        String str;
        String a0;
        TLRPC.Chat M0;
        zx1 zx1Var;
        byte b = this.a;
        boolean z = true;
        ab7 ab7Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((vk1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                return;
            case 1:
                yk1 yk1Var = (yk1) obj2;
                xk1 xk1Var = (xk1) obj;
                yd2 yd2Var = yk1Var.a;
                xk1 xk1Var2 = yk1Var.E;
                if (xk1Var == xk1Var2) {
                    xk1Var2.n.c(false);
                    xk1 xk1Var3 = yk1Var.E;
                    if (xk1Var3.g) {
                        if (yd2Var.getDelegate() != null) {
                            yd2Var.getDelegate().z2();
                        }
                    } else {
                        TLObject tLObject = xk1Var3.o;
                        yd2 yd2Var2 = yk1Var.a;
                        if (yd2Var2.getDelegate() != null) {
                            yd2Var2.getDelegate().V1(yd2Var2, tLObject, true);
                        }
                    }
                }
                yk1Var.E = null;
                yk1Var.F = null;
                yk1Var.A = false;
                yk1Var.z = false;
                yk1Var.x.c(false);
                VelocityTracker velocityTracker = yk1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    yk1Var.C = null;
                    return;
                }
                return;
            case 2:
                lm1 lm1Var = (lm1) obj2;
                if (lm1Var.d0 == ((ab7) obj) && (im1Var = lm1Var.l0) != null) {
                    im1Var.I(lm1Var);
                    return;
                }
                return;
            case 3:
                gw1 gw1Var = (gw1) obj2;
                lxb[] lxbVarArr = (lxb[]) obj;
                if (!gw1Var.lc && (lxbVar = lxbVarArr[0]) != null) {
                    lxbVarArr[0] = null;
                    if (gw1Var.y0 == lxbVar) {
                        gw1Var.y0 = null;
                    }
                    bm.E2(lxbVar);
                    return;
                }
                return;
            case 4:
                gw1 gw1Var2 = (gw1) obj2;
                yd2 yd2Var3 = (yd2) obj;
                yd2Var3.getLocationInWindow(new int[2]);
                gw1Var2.O1.setTranslationY(yd2Var3.getTimeY() + ((iArr[1] - um5Var.getTop()) - bm.M(120.0f)));
                gw1Var2.O1.p(0.0f, ((((-bm.M(16.0f)) + iArr[0]) + yd2Var3.U9) + yd2Var3.S9) - (yd2Var3.V9 / 2.0f));
                gw1Var2.O1.w();
                return;
            case 5:
                ((qv0) obj2).a((TLRPC.User) obj);
                return;
            case 6:
                ((gw1) obj2).n9((TLRPC.TL_inlineBotWebView) obj);
                return;
            case 7:
                gw1 gw1Var3 = (gw1) obj2;
                gw1Var3.getClass();
                gw1Var3.presentFragment(ProfileActivity.b3(((TLRPC.User[]) obj)[0].id));
                return;
            case 8:
                ((gw1) obj2).Aa((s06) obj);
                return;
            case 9:
                gw1 gw1Var4 = (gw1) obj2;
                Activity parentActivity = gw1Var4.getParentActivity();
                String str2 = ((TLRPC.TL_bankCardOpenUrl) obj).url;
                if (gw1Var4.y8 != 0) {
                    z = false;
                }
                v11.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 10:
                ((gw1) obj2).s9((TLRPC.TL_messages_sendScheduledMessages) obj);
                return;
            case 11:
                gw1 gw1Var5 = (gw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                gw1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    dk.t0(hi6.M0(2131744936, null), gw1Var5);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    dk.t0(hi6.M0(2131753940, null), gw1Var5);
                    return;
                } else {
                    dk.t0(tL_error.text, gw1Var5);
                    return;
                }
            case 12:
                ((gw1) obj2).y6((rp1) obj);
                return;
            case 13:
                gw1 gw1Var6 = (gw1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    gw1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 14:
                ((gw1) obj2).xa((TLRPC.Chat) obj);
                return;
            case 15:
                to6 to6Var = (to6) obj2;
                p pVar = (p) obj;
                if (to6Var.m() == 1 && to6Var.n(0) != null && ((ArrayList) to6Var.n(0)).size() == 1) {
                    ab7Var = (ab7) ((ArrayList) to6Var.n(0)).get(0);
                }
                if (ab7Var != null && (message = ab7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < ab7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = ab7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            bm.f3(new hk1(pVar, ab7Var.k.media.webpage, (byte) 16));
                            return;
                        }
                    }
                }
                bm.f3(new hp1(pVar, (byte) 3));
                return;
            case 16:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                return;
            case 17:
                gw1 gw1Var7 = (gw1) obj2;
                View view = (View) obj;
                if (gw1Var7.getParentActivity() != null) {
                    gw1Var7.Z0.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                    gw1Var7.Z0.l(gw1Var7.L);
                    gw1Var7.Z0.r(16.0f);
                    gw1Var7.Z0.q(true);
                    gw1Var7.Z0.u(hi6.M0(2131753089, null));
                    gw1Var7.Z0.o(0.0f, 96.0f);
                    gw1Var7.Z0.setTranslationY(bm.M(10.0f) + ((view.getTop() - gw1Var7.cb) - gw1Var7.m1.getHeight()));
                    gw1Var7.m1.addView(gw1Var7.Z0, h3f.e(-1, 100, 87));
                    um5 um5Var2 = gw1Var7.Z0;
                    um5Var2.r0 = new xz(gw1Var7, (byte) 2);
                    um5Var2.w();
                    wm5.x.b();
                    return;
                }
                return;
            case 18:
                ((gw1) obj2).m1.removeView((nt1) obj);
                return;
            case 19:
                ab7 ab7Var2 = (ab7) obj;
                gw1 gw1Var8 = ((gr1) obj2).s;
                SparseArray[] sparseArrayArr = gw1Var8.G6;
                ab7 ab7Var3 = (ab7) sparseArrayArr[0].get(ab7Var2.f1());
                if (ab7Var3 != null && ab7Var3 != ab7Var2) {
                    ab7 ab7Var4 = (ab7) sparseArrayArr[0].get(ab7Var2.f1());
                    ab7Var4.k.reactions = ab7Var2.k.reactions;
                    ab7Var2 = ab7Var4;
                }
                gw1Var8.Zc(ab7Var2, true);
                td9.f();
                return;
            case 20:
                lm1 lm1Var2 = (lm1) obj;
                gw1 gw1Var9 = ((ku1) ((hu1) obj2).f).a.R;
                int i2 = gw1.Pd;
                gw1Var9.eb();
                lm1Var2.getMessageObject().r = false;
                lm1Var2.invalidate();
                return;
            case 21:
                um5 um5Var3 = (um5) obj;
                gw1 gw1Var10 = ((qv1) obj2).a;
                gw1Var10.m1.removeView(um5Var3);
                if (um5Var3 == gw1Var10.P1) {
                    gw1Var10.P1 = null;
                    return;
                }
                return;
            case 22:
                Long l = (Long) obj;
                gw1 gw1Var11 = ((kv1) obj2).R2.a;
                if (l.longValue() < 0 && (M0 = gw1Var11.getMessagesController().M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                m41 b0 = m41.b0(gw1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = hi6.M0(2131745822, null);
                } else {
                    a0 = hi6.a0(null, null, 2131745823, str);
                }
                o40.w(a0, b0, 2131623990, 36);
                return;
            case 23:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.U7;
                ((vw1) obj).run();
                eaf.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                return;
            case 24:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.U7;
                if (chatActivityEnterView2.Q3 == tL_document && (zx1Var = chatActivityEnterView2.f1) != null && zx1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.A1();
                    chatActivityEnterView2.z5 = false;
                    return;
                }
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.U7;
                dk.I(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new akd((jx1) obj), chatActivityEnterView3.K4);
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                s06 s06Var = (s06) obj;
                int i6 = ChatActivityEnterView.U7;
                if (chatActivityEnterView4.u7 == s06Var) {
                    chatActivityEnterView4.u7 = null;
                    return;
                }
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.U7;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                return;
            case 28:
                ((vxc) obj2).setPillAlpha(1.0f);
                bm.E2((FrameLayout) obj);
                return;
            default:
                ((yxc) obj2).a((uo3) obj);
                return;
        }
    }
}
