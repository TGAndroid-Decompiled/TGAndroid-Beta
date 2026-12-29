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
public final class oj1 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public oj1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        f8f f8fVar;
        mm1 mm1Var;
        hle hleVar;
        int[] iArr;
        an5 an5Var;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        d5d d5dVar;
        String str;
        String a0;
        bxb O0;
        tx1 tx1Var;
        byte b = this.a;
        dc7 dc7Var = null;
        boolean z = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((vj1) obj2).l0((String) obj);
                return;
            case 1:
                zk1 zk1Var = (zk1) obj2;
                ujd ujdVar = (ujd) obj;
                zk1Var.t0 = ujdVar;
                if (ujdVar != null) {
                    zk1Var.u0 = ujdVar.level;
                }
                l8f l8fVar = zk1Var.a1;
                if (l8fVar != null && (f8fVar = l8fVar.j3) != null) {
                    f8fVar.O(true);
                    return;
                }
                return;
            case 2:
                ((zk1) obj2).E((yid) obj);
                return;
            case 3:
                cl1 cl1Var = (cl1) obj2;
                bl1 bl1Var = (bl1) obj;
                pd2 pd2Var = cl1Var.a;
                bl1 bl1Var2 = cl1Var.E;
                if (bl1Var == bl1Var2) {
                    bl1Var2.n.c(false);
                    bl1 bl1Var3 = cl1Var.E;
                    if (bl1Var3.g) {
                        if (pd2Var.getDelegate() != null) {
                            pd2Var.getDelegate().i2();
                        }
                    } else {
                        TLObject tLObject = bl1Var3.o;
                        pd2 pd2Var2 = cl1Var.a;
                        if (pd2Var2.getDelegate() != null) {
                            pd2Var2.getDelegate().O1(pd2Var2, tLObject, true);
                        }
                    }
                }
                cl1Var.E = null;
                cl1Var.F = null;
                cl1Var.A = false;
                cl1Var.z = false;
                cl1Var.x.c(false);
                VelocityTracker velocityTracker = cl1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    cl1Var.C = null;
                    return;
                }
                return;
            case 4:
                pm1 pm1Var = (pm1) obj2;
                if (pm1Var.g0 == ((dc7) obj) && (mm1Var = pm1Var.o0) != null) {
                    mm1Var.t0(pm1Var);
                    return;
                }
                return;
            case 5:
                yv1 yv1Var = (yv1) obj2;
                hle[] hleVarArr = (hle[]) obj;
                if (!yv1Var.sc && (hleVar = hleVarArr[0]) != null) {
                    hleVarArr[0] = null;
                    if (yv1Var.C0 == hleVar) {
                        yv1Var.C0 = null;
                    }
                    nm.F2(hleVar);
                    return;
                }
                return;
            case 6:
                yv1 yv1Var2 = (yv1) obj2;
                pd2 pd2Var3 = (pd2) obj;
                pd2Var3.getLocationInWindow(new int[2]);
                yv1Var2.S1.setTranslationY(pd2Var3.getTimeY() + ((iArr[1] - an5Var.getTop()) - nm.M(120.0f)));
                yv1Var2.S1.q(0.0f, ((((-nm.M(16.0f)) + iArr[0]) + pd2Var3.ka) + pd2Var3.ia) - (pd2Var3.la / 2.0f));
                yv1Var2.S1.y();
                return;
            case 7:
                yv1 yv1Var3 = (yv1) obj2;
                yv1Var3.getClass();
                yv1Var3.presentFragment(ProfileActivity.m3(((k2d[]) obj)[0].id));
                return;
            case 8:
                ((yv1) obj2).B9((f4c) obj);
                return;
            case 9:
                ((yv0) obj2).a((k2d) obj);
                return;
            case 10:
                yv1 yv1Var4 = (yv1) obj2;
                Activity parentActivity = yv1Var4.getParentActivity();
                String str2 = ((msb) obj).url;
                if (yv1Var4.E8 != 0) {
                    z = false;
                }
                f21.r(parentActivity, Uri.parse(str2), z, false);
                return;
            case 11:
                ((yv1) obj2).Oa((h16) obj);
                return;
            case 12:
                ((yv1) obj2).G9((z5e) obj);
                return;
            case 13:
                yv1 yv1Var5 = (yv1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                yv1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    qk.t0(fj6.M0(2131744796, null), yv1Var5);
                    return;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    qk.t0(fj6.M0(2131753908, null), yv1Var5);
                    return;
                } else {
                    qk.t0(tL_error.text, yv1Var5);
                    return;
                }
            case 14:
                yv1 yv1Var6 = (yv1) obj2;
                int[] iArr2 = (int[]) obj;
                if (iArr2[0] != 0) {
                    yv1Var6.getConnectionsManager().cancelRequest(iArr2[0], true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 15:
                ((yv1) obj2).G6((wp1) obj);
                return;
            case 16:
                ((yv1) obj2).La((bxb) obj);
                return;
            case 17:
                sp6 sp6Var = (sp6) obj2;
                p pVar = (p) obj;
                if (sp6Var.m() == 1 && sp6Var.n(0) != null && ((ArrayList) sp6Var.n(0)).size() == 1) {
                    dc7Var = (dc7) ((ArrayList) sp6Var.n(0)).get(0);
                }
                if (dc7Var != null && (message = dc7Var.k) != null && (messageMedia = message.media) != null && (d5dVar = messageMedia.webpage) != null && d5dVar.attributes != null) {
                    for (int i = 0; i < dc7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = dc7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            nm.h3(new oj1(pVar, dc7Var.k.media.webpage, (byte) 18));
                            return;
                        }
                    }
                }
                nm.h3(new jp1(pVar, (byte) 4));
                return;
            case 18:
                ((p) obj2).a(Boolean.TRUE, (d5d) obj);
                return;
            case 19:
                yv1 yv1Var7 = (yv1) obj2;
                View view = (View) obj;
                if (yv1Var7.getParentActivity() != null) {
                    yv1Var7.d1.setPadding(nm.M(7.33f), 0, nm.M(7.33f), 0);
                    yv1Var7.d1.l(yv1Var7.P, null);
                    yv1Var7.d1.s(16.0f);
                    yv1Var7.d1.r(true);
                    yv1Var7.d1.v(fj6.M0(2131753057, null));
                    yv1Var7.d1.p(0.0f, 96.0f);
                    yv1Var7.d1.setTranslationY(nm.M(10.0f) + ((view.getTop() - yv1Var7.jb) - yv1Var7.q1.getHeight()));
                    yv1Var7.q1.addView(yv1Var7.d1, euh.e(-1, 100, 87));
                    an5 an5Var2 = yv1Var7.d1;
                    an5Var2.u0 = new m00(yv1Var7, (byte) 2);
                    an5Var2.y();
                    cn5.x.b();
                    return;
                }
                return;
            case 20:
                ((yv1) obj2).q1.removeView((kt1) obj);
                return;
            case 21:
                dc7 dc7Var2 = (dc7) obj;
                yv1 yv1Var8 = ((jr1) obj2).s;
                SparseArray[] sparseArrayArr = yv1Var8.L6;
                dc7 dc7Var3 = (dc7) sparseArrayArr[0].get(dc7Var2.j1());
                if (dc7Var3 != null && dc7Var3 != dc7Var2) {
                    dc7 dc7Var4 = (dc7) sparseArrayArr[0].get(dc7Var2.j1());
                    dc7Var4.k.reactions = dc7Var2.k.reactions;
                    dc7Var2 = dc7Var4;
                }
                yv1Var8.td(dc7Var2, true);
                we9.f();
                return;
            case 22:
                pm1 pm1Var2 = (pm1) obj;
                yv1 yv1Var9 = ((fu1) ((fv1) obj2).f).a.U;
                int i2 = yv1.Yd;
                yv1Var9.sb();
                pm1Var2.getMessageObject().r = false;
                pm1Var2.invalidate();
                return;
            case 23:
                an5 an5Var3 = (an5) obj;
                yv1 yv1Var10 = ((kv1) obj2).a;
                yv1Var10.q1.removeView(an5Var3);
                if (an5Var3 == yv1Var10.T1) {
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
                v41 b0 = v41.b0(yv1Var11);
                if (TextUtils.isEmpty(str)) {
                    a0 = fj6.M0(2131745711, null);
                } else {
                    a0 = fj6.a0(null, null, 2131745712, str);
                }
                h50.w(a0, b0, 2131623990, 36);
                return;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                ((lw1) obj).run();
                f1i.c(chatActivityEnterView.U, chatActivityEnterView.I3);
                return;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                float f2 = ChatActivityEnterView.s9;
                if (chatActivityEnterView2.T3 == tL_document && (tx1Var = chatActivityEnterView2.i1) != null && tx1Var.getVisibility() == 0) {
                    chatActivityEnterView2.C5 = true;
                    chatActivityEnterView2.H1();
                    chatActivityEnterView2.C5 = false;
                    return;
                }
                return;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                float f3 = ChatActivityEnterView.s9;
                qk.I(chatActivityEnterView3.G3, chatActivityEnterView3.H3.a(), new kq6((ex1) obj, (byte) 18), chatActivityEnterView3.N4);
                return;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                h16 h16Var = (h16) obj;
                float f4 = ChatActivityEnterView.s9;
                if (chatActivityEnterView4.Q8 == h16Var) {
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
