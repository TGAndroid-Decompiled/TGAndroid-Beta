package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
public final class nj1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public nj1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        o4f o4fVar;
        lm1 lm1Var;
        jie jieVar;
        int[] iArr;
        ym5 ym5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        j2d j2dVar;
        String str;
        String a0;
        tub O0;
        sx1 sx1Var;
        byte b = this.a;
        xa7 xa7Var = null;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((uj1) obj2).l0((String) obj);
                return;
            case 1:
                yk1 yk1Var = (yk1) obj2;
                ahd ahdVar = (ahd) obj;
                yk1Var.t0 = ahdVar;
                if (ahdVar != null) {
                    yk1Var.u0 = ahdVar.level;
                }
                t4f t4fVar = yk1Var.a1;
                if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
                    o4fVar.O(true);
                    return;
                }
                return;
            case 2:
                ((yk1) obj2).E((egd) obj);
                return;
            case 3:
                bl1 bl1Var = (bl1) obj2;
                al1 al1Var = (al1) obj;
                od2 od2Var = bl1Var.a;
                al1 al1Var2 = bl1Var.E;
                if (al1Var == al1Var2) {
                    al1Var2.n.c(false);
                    al1 al1Var3 = bl1Var.E;
                    if (al1Var3.g) {
                        if (od2Var.getDelegate() != null) {
                            od2Var.getDelegate().i2();
                        }
                    } else {
                        TLObject tLObject = al1Var3.o;
                        od2 od2Var2 = bl1Var.a;
                        if (od2Var2.getDelegate() != null) {
                            od2Var2.getDelegate().N1(od2Var2, tLObject, true);
                        }
                    }
                }
                bl1Var.E = null;
                bl1Var.F = null;
                bl1Var.A = false;
                bl1Var.z = false;
                bl1Var.x.c(false);
                VelocityTracker velocityTracker = bl1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    bl1Var.C = null;
                    return;
                }
                return;
            case 4:
                om1 om1Var = (om1) obj2;
                if (om1Var.g0 == ((xa7) obj) && (lm1Var = om1Var.o0) != null) {
                    lm1Var.u0(om1Var);
                    return;
                }
                return;
            case 5:
                yv1 yv1Var = (yv1) obj2;
                jie[] jieVarArr = (jie[]) obj;
                if (!yv1Var.sc && (jieVar = jieVarArr[0]) != null) {
                    jieVarArr[0] = null;
                    if (yv1Var.C0 == jieVar) {
                        yv1Var.C0 = null;
                    }
                    nm.F2(jieVar);
                    return;
                }
                return;
            case 6:
                yv1 yv1Var2 = (yv1) obj2;
                od2 od2Var3 = (od2) obj;
                od2Var3.getLocationInWindow(new int[2]);
                yv1Var2.S1.setTranslationY(od2Var3.getTimeY() + ((iArr[1] - ym5Var.getTop()) - nm.M(120.0f)));
                yv1Var2.S1.q(0.0f, ((((-nm.M(16.0f)) + iArr[0]) + od2Var3.X9) + od2Var3.V9) - (od2Var3.Y9 / 2.0f));
                yv1Var2.S1.y();
                return;
            case 7:
                ((yv1) obj2).B9((o1c) obj);
                return;
            case 8:
                yv1 yv1Var3 = (yv1) obj2;
                yv1Var3.getClass();
                yv1Var3.presentFragment(ProfileActivity.m3(((qzc[]) obj)[0].id));
                return;
            case 9:
                ((yv0) obj2).a((qzc) obj);
                return;
            case 10:
                ((yv1) obj2).Oa((g16) obj);
                return;
            case 11:
                yv1 yv1Var4 = (yv1) obj2;
                Activity parentActivity = yv1Var4.getParentActivity();
                String str2 = ((eqb) obj).url;
                if (yv1Var4.E8 != 0) {
                    z = false;
                }
                e21.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 12:
                ((yv1) obj2).G9((c3e) obj);
                return;
            case 13:
                yv1 yv1Var5 = (yv1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                yv1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    qk.t0(ki6.M0(2131744829, null), yv1Var5);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    qk.t0(ki6.M0(2131753908, null), yv1Var5);
                    return;
                } else {
                    qk.t0(tL_error.text, yv1Var5);
                    return;
                }
            case 14:
                ((yv1) obj2).G6((np1) obj);
                return;
            case 15:
                yv1 yv1Var6 = (yv1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    yv1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 16:
                ((yv1) obj2).La((tub) obj);
                return;
            case 17:
                xo6 xo6Var = (xo6) obj2;
                p pVar = (p) obj;
                if (xo6Var.m() == 1 && xo6Var.n(0) != null && ((ArrayList) xo6Var.n(0)).size() == 1) {
                    xa7Var = (xa7) ((ArrayList) xo6Var.n(0)).get(0);
                }
                if (xa7Var != null && (message = xa7Var.k) != null && (messageMedia = message.media) != null && (j2dVar = messageMedia.webpage) != null && j2dVar.attributes != null) {
                    for (int i = 0; i < xa7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = xa7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            nm.h3(new nj1(pVar, xa7Var.k.media.webpage, (byte) 18));
                            return;
                        }
                    }
                }
                nm.h3(new ep1(pVar, (byte) 4));
                return;
            case 18:
                ((p) obj2).a(Boolean.TRUE, (j2d) obj);
                return;
            case 19:
                yv1 yv1Var7 = (yv1) obj2;
                View view = (View) obj;
                if (yv1Var7.getParentActivity() != null) {
                    yv1Var7.d1.setPadding(nm.M(7.33f), 0, nm.M(7.33f), 0);
                    yv1Var7.d1.l(yv1Var7.P, null);
                    yv1Var7.d1.s(16.0f);
                    yv1Var7.d1.r(true);
                    yv1Var7.d1.v(ki6.M0(2131753057, null));
                    yv1Var7.d1.p(0.0f, 96.0f);
                    yv1Var7.d1.setTranslationY(nm.M(10.0f) + ((view.getTop() - yv1Var7.jb) - yv1Var7.q1.getHeight()));
                    yv1Var7.q1.addView(yv1Var7.d1, nqh.e(-1, 100, 87));
                    ym5 ym5Var2 = yv1Var7.d1;
                    ym5Var2.u0 = new m00(yv1Var7, (byte) 2);
                    ym5Var2.y();
                    an5.x.b();
                    return;
                }
                return;
            case 20:
                ((yv1) obj2).q1.removeView((it1) obj);
                return;
            case 21:
                xa7 xa7Var2 = (xa7) obj;
                yv1 yv1Var8 = ((hr1) obj2).s;
                SparseArray[] sparseArrayArr = yv1Var8.L6;
                xa7 xa7Var3 = (xa7) sparseArrayArr[0].get(xa7Var2.j1());
                if (xa7Var3 != null && xa7Var3 != xa7Var2) {
                    xa7 xa7Var4 = (xa7) sparseArrayArr[0].get(xa7Var2.j1());
                    xa7Var4.k.reactions = xa7Var2.k.reactions;
                    xa7Var2 = xa7Var4;
                }
                yv1Var8.rd(xa7Var2, true);
                ed9.f();
                return;
            case 22:
                om1 om1Var2 = (om1) obj;
                yv1 yv1Var9 = ((eu1) ((bu1) obj2).f).a.U;
                int i2 = yv1.Yd;
                yv1Var9.sb();
                om1Var2.getMessageObject().r = false;
                om1Var2.invalidate();
                return;
            case 23:
                ym5 ym5Var3 = (ym5) obj;
                yv1 yv1Var10 = ((kv1) obj2).a;
                yv1Var10.q1.removeView(ym5Var3);
                if (ym5Var3 == yv1Var10.T1) {
                    yv1Var10.T1 = null;
                    return;
                }
                return;
            case 24:
                Long l = (Long) obj;
                yv1 yv1Var11 = ((gv1) obj2).U2.a;
                if (l.longValue() < 0 && (O0 = yv1Var11.getMessagesController().O0(Long.valueOf(-l.longValue()))) != null) {
                    str = O0.title;
                } else {
                    str = "";
                }
                u41 b0 = u41.b0(yv1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = ki6.M0(2131745744, null);
                } else {
                    a0 = ki6.a0(null, null, 2131745745, str);
                }
                h50.w(a0, b0, 2131623990, 36);
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                ((lw1) obj).run();
                nxh.c(chatActivityEnterView.U, chatActivityEnterView.I3);
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                float f2 = ChatActivityEnterView.s9;
                if (chatActivityEnterView2.T3 == tL_document && (sx1Var = chatActivityEnterView2.i1) != null && sx1Var.getVisibility() == 0) {
                    chatActivityEnterView2.C5 = true;
                    chatActivityEnterView2.H1();
                    chatActivityEnterView2.C5 = false;
                    return;
                }
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                float f3 = ChatActivityEnterView.s9;
                qk.I(chatActivityEnterView3.G3, chatActivityEnterView3.H3.a(), new pp6((ex1) obj, (byte) 18), chatActivityEnterView3.N4);
                return;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                g16 g16Var = (g16) obj;
                float f4 = ChatActivityEnterView.s9;
                if (chatActivityEnterView4.Q8 == g16Var) {
                    chatActivityEnterView4.Q8 = null;
                    return;
                }
                return;
            default:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                float f5 = ChatActivityEnterView.s9;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.d0 = null;
                return;
        }
    }
}
