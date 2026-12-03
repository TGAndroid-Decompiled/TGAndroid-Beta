package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
public final class lk1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public lk1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        ftb ftbVar;
        int[] iArr;
        gk5 gk5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        String str;
        String a0;
        TLRPC.Chat M0;
        ux1 ux1Var;
        byte b = this.a;
        u87 u87Var = null;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ok1 ok1Var = (ok1) obj2;
                nk1 nk1Var = (nk1) obj;
                md2 md2Var = ok1Var.a;
                nk1 nk1Var2 = ok1Var.E;
                if (nk1Var == nk1Var2) {
                    nk1Var2.n.c(false);
                    nk1 nk1Var3 = ok1Var.E;
                    if (nk1Var3.g) {
                        if (md2Var.getDelegate() != null) {
                            md2Var.getDelegate().k2();
                        }
                    } else {
                        TLObject tLObject = nk1Var3.o;
                        md2 md2Var2 = ok1Var.a;
                        if (md2Var2.getDelegate() != null) {
                            md2Var2.getDelegate().F1(md2Var2, tLObject, true);
                        }
                    }
                }
                ok1Var.E = null;
                ok1Var.F = null;
                ok1Var.A = false;
                ok1Var.z = false;
                ok1Var.x.c(false);
                VelocityTracker velocityTracker = ok1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    ok1Var.C = null;
                    return;
                }
                return;
            case 1:
                fm1 fm1Var = (fm1) obj2;
                fm1Var.g1.k(fm1Var, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                return;
            case 2:
                fm1 fm1Var2 = (fm1) obj2;
                TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
                tL_resolveStarGiftOffer.offer_msg_id = fm1Var2.getMessageObject().f1();
                tL_resolveStarGiftOffer.decline = true;
                ConnectionsManager.getInstance(fm1Var2.I).sendRequestTyped(tL_resolveStarGiftOffer, new hg2(fm1Var2, (e) obj, (byte) 4));
                return;
            case 3:
                c41.b0((e) obj2).g0((TLRPC.TL_error) obj, false);
                return;
            case 4:
                cw1 cw1Var = (cw1) obj2;
                ftb[] ftbVarArr = (ftb[]) obj;
                if (!cw1Var.dc && (ftbVar = ftbVarArr[0]) != null) {
                    ftbVarArr[0] = null;
                    if (cw1Var.y0 == ftbVar) {
                        cw1Var.y0 = null;
                    }
                    pl.D2(ftbVar);
                    return;
                }
                return;
            case 5:
                cw1 cw1Var2 = (cw1) obj2;
                md2 md2Var3 = (md2) obj;
                md2Var3.getLocationInWindow(new int[2]);
                cw1Var2.O1.setTranslationY(md2Var3.getTimeY() + ((iArr[1] - gk5Var.getTop()) - pl.M(120.0f)));
                cw1Var2.O1.p(0.0f, ((((-pl.M(16.0f)) + iArr[0]) + md2Var3.S9) + md2Var3.Q9) - (md2Var3.T9 / 2.0f));
                cw1Var2.O1.w();
                return;
            case 6:
                cw1 cw1Var3 = (cw1) obj2;
                cw1Var3.getClass();
                cw1Var3.presentFragment(ProfileActivity.Q2(((TLRPC.User[]) obj)[0].id));
                return;
            case 7:
                ((gv0) obj2).a((TLRPC.User) obj);
                return;
            case 8:
                ((cw1) obj2).q9((TLRPC.TL_inlineBotWebView) obj);
                return;
            case 9:
                ((cw1) obj2).Da((dy5) obj);
                return;
            case 10:
                ((cw1) obj2).v9((TLRPC.TL_messages_sendScheduledMessages) obj);
                return;
            case 11:
                cw1 cw1Var4 = (cw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                cw1Var4.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    rj.t0(qf6.M0(2131745014, null), cw1Var4);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    rj.t0(qf6.M0(2131753940, null), cw1Var4);
                    return;
                } else {
                    rj.t0(tL_error.text, cw1Var4);
                    return;
                }
            case 12:
                cw1 cw1Var5 = (cw1) obj2;
                Activity parentActivity = cw1Var5.getParentActivity();
                String str2 = ((TLRPC.TL_bankCardOpenUrl) obj).url;
                if (cw1Var5.y8 != 0) {
                    z = false;
                }
                l11.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 13:
                ((cw1) obj2).z6((lp1) obj);
                return;
            case 14:
                cw1 cw1Var6 = (cw1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    cw1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 15:
                ((cw1) obj2).Aa((TLRPC.Chat) obj);
                return;
            case 16:
                bm6 bm6Var = (bm6) obj2;
                p pVar = (p) obj;
                if (bm6Var.m() == 1 && bm6Var.n(0) != null && ((ArrayList) bm6Var.n(0)).size() == 1) {
                    u87Var = (u87) ((ArrayList) bm6Var.n(0)).get(0);
                }
                if (u87Var != null && (message = u87Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < u87Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = u87Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            pl.e3(new lk1(pVar, u87Var.k.media.webpage, (byte) 17));
                            return;
                        }
                    }
                }
                pl.e3(new cp1(pVar, (byte) 3));
                return;
            case 17:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                return;
            case 18:
                cw1 cw1Var7 = (cw1) obj2;
                View view = (View) obj;
                if (cw1Var7.getParentActivity() != null) {
                    cw1Var7.Z0.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
                    cw1Var7.Z0.l(cw1Var7.L);
                    cw1Var7.Z0.r(16.0f);
                    cw1Var7.Z0.q(true);
                    cw1Var7.Z0.u(qf6.M0(2131753087, null));
                    cw1Var7.Z0.o(0.0f, 96.0f);
                    cw1Var7.Z0.setTranslationY(pl.M(10.0f) + ((view.getTop() - cw1Var7.Za) - cw1Var7.m1.getHeight()));
                    cw1Var7.m1.addView(cw1Var7.Z0, sye.e(-1, 100, 87));
                    gk5 gk5Var2 = cw1Var7.Z0;
                    gk5Var2.r0 = new mz(cw1Var7, (byte) 8);
                    gk5Var2.w();
                    ik5.x.b();
                    return;
                }
                return;
            case 19:
                ((cw1) obj2).m1.removeView((it1) obj);
                return;
            case 20:
                u87 u87Var2 = (u87) obj;
                cw1 cw1Var8 = ((ar1) obj2).s;
                SparseArray[] sparseArrayArr = cw1Var8.G6;
                u87 u87Var3 = (u87) sparseArrayArr[0].get(u87Var2.f1());
                if (u87Var3 != null && u87Var3 != u87Var2) {
                    u87 u87Var4 = (u87) sparseArrayArr[0].get(u87Var2.f1());
                    u87Var4.k.reactions = u87Var2.k.reactions;
                    u87Var2 = u87Var4;
                }
                cw1Var8.Yc(u87Var2, true);
                ca9.f();
                return;
            case 21:
                fm1 fm1Var3 = (fm1) obj;
                cw1 cw1Var9 = ((gu1) ((du1) obj2).f).a.R;
                int i2 = cw1.Hd;
                cw1Var9.hb();
                fm1Var3.getMessageObject().r = false;
                fm1Var3.invalidate();
                return;
            case 22:
                gk5 gk5Var3 = (gk5) obj;
                cw1 cw1Var10 = ((mv1) obj2).a;
                cw1Var10.m1.removeView(gk5Var3);
                if (gk5Var3 == cw1Var10.P1) {
                    cw1Var10.P1 = null;
                    return;
                }
                return;
            case 23:
                Long l = (Long) obj;
                cw1 cw1Var11 = ((gv1) obj2).R2.a;
                if (l.longValue() < 0 && (M0 = cw1Var11.getMessagesController().M0(Long.valueOf(-l.longValue()))) != null) {
                    str = M0.title;
                } else {
                    str = "";
                }
                c41 b0 = c41.b0(cw1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = qf6.M0(2131745894, null);
                } else {
                    a0 = qf6.a0(null, null, 2131745895, str);
                }
                a10.v(a0, b0, 2131623990, 36);
                return;
            case 24:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.Y7;
                ((pw1) obj).run();
                p5f.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView2.Q3 == tL_document && (ux1Var = chatActivityEnterView2.f1) != null && ux1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.A1();
                    chatActivityEnterView2.z5 = false;
                    return;
                }
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.Y7;
                rj.I(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new rfd((ex1) obj), chatActivityEnterView3.K4);
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                dy5 dy5Var = (dy5) obj;
                int i6 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView4.y7 == dy5Var) {
                    chatActivityEnterView4.y7 = null;
                    return;
                }
                return;
            case 28:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.Y7;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                return;
            default:
                ((otc) obj2).setPillAlpha(1.0f);
                pl.D2((FrameLayout) obj);
                return;
        }
    }
}
