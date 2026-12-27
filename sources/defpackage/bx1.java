package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class bx1 implements pf2 {
    public final rx1 a;

    public bx1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        aq7 aq7Var;
        Integer num;
        oz5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        rx1 rx1Var = this.a;
        if (isEmpty) {
            i = ((e) rx1Var).currentAccount;
            j29 j29Var = new j29(rx1Var, i, user, null, null, rx1Var.Na);
            wf2Var.getLocationOnScreen(new int[2]);
            j29Var.p2 = wf2Var.getNameStatusX();
            j29Var.q2 = wf2Var.getNameStatusY();
            j29Var.t2 = wf2Var.getScaleX();
            j29Var.r2 = wf2Var.getLeft();
            j29Var.s2 = wf2Var.getTop();
            j29Var.u2 = wf2Var;
            int f = zfe.f(user);
            if (f >= 7) {
                i2 = ((e) rx1Var).currentAccount;
                bq7 bq7Var = kq7.w1(i2).K3;
                if (bq7Var != null) {
                    aq7Var = bq7Var.d(f);
                } else {
                    aq7Var = null;
                }
                if (aq7Var != null) {
                    num = Integer.valueOf(aq7Var.f());
                } else {
                    num = null;
                }
                j29Var.o2 = num;
            } else {
                j29Var.o2 = Integer.valueOf(rx1Var.getThemedColor(ord.l8[f]));
            }
            nn nnVar = wf2Var.Pa;
            if (nnVar != null && (nnVar.f[0] instanceof pn)) {
                j29Var.t2 *= 0.95f;
                if (document != null) {
                    vg0 vg0Var = new vg0(rx1Var.getParentActivity());
                    j0c d = bw3.d(document.thumbs, ord.g6, 0.2f, false);
                    TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = oz5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && vh7.U2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = oz5.b(document);
                        str2 = "160_160";
                    }
                    oz5 oz5Var = b;
                    String str3 = str2;
                    vg0Var.setLayerNum(7);
                    vg0Var.setRoundRadius(an.M(4.0f));
                    vg0Var.k(oz5Var, str3, oz5.c(y, document), "140_140", d, document);
                    if (vh7.N4(document)) {
                        Integer num2 = j29Var.o2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = rx1Var.getThemedColor(ord.p6);
                        }
                        vg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        j29Var.w2 = vh7.m1(document);
                    } else {
                        j29Var.w2 = vh7.m1(document);
                    }
                    j29Var.v2 = vg0Var;
                    j29Var.y2 = true;
                }
            }
            rx1Var.showDialog(j29Var);
            return;
        }
        g31.u(rx1Var.getParentActivity(), "https://" + rx1Var.getMessagesController().S2 + "/nft/" + str);
    }

    @Override
    public final void A1() {
        krd krdVar;
        rx1 rx1Var = this.a;
        if (rx1Var.q1 != null && rx1Var.getParentActivity() != null) {
            Context context = rx1Var.q1.getContext();
            krdVar = ((e) rx1Var).resourceProvider;
            zp5.V0(context, rx1Var, krdVar, null);
        }
    }

    @Override
    public final void B(wf2 wf2Var) {
        vh7 messageObject;
        if (wf2Var != null && (messageObject = wf2Var.getMessageObject()) != null && messageObject.k != null) {
            int i1 = messageObject.i1();
            rx1 rx1Var = this.a;
            if (rx1Var.Gc != i1 || rx1Var.Hc != 7) {
                TLRPC.InputPeer n1 = rx1Var.getMessagesController().n1(vh7.E0(messageObject.k));
                ?? tLMethod = new TLMethod();
                tLMethod.peer = n1;
                tLMethod.id = i1;
                f31 f31Var = rx1Var.Kc;
                if (f31Var != null) {
                    f31Var.a(true);
                    rx1Var.Kc = null;
                }
                xs1 xs1Var = new xs1(rx1Var, i1, wf2Var, (byte) 2);
                xs1Var.b = new xk1(rx1Var, r3, (byte) 14);
                rx1Var.Kc = xs1Var;
                xs1Var.d();
                int[] iArr = {rx1Var.getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new kp1(rx1Var, xs1Var, iArr, wf2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
        e(wf2Var, z, true, false);
    }

    @Override
    public final boolean B1(ao aoVar) {
        TLRPC.InputStickerSet m1;
        int i;
        rx1 rx1Var = this.a;
        if (!rx1Var.getMessagesController().T3() && aoVar != null && !aoVar.standard) {
            long documentId = aoVar.getDocumentId();
            TLRPC.Document document = aoVar.document;
            if (document == null) {
                i = ((e) rx1Var).currentAccount;
                document = pn.e(i, documentId);
            }
            if (document != null && (m1 = vh7.m1(document)) != null) {
                q57.e0(mfe.w0).o0(m1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(m1);
                i54 i54Var = new i54(rx1Var, rx1Var.getParentActivity(), rx1Var.Na, arrayList);
                a54 a54Var = i54Var.o1;
                a54Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(a54Var);
                a54Var.r = imageReceiver;
                if (a54Var.d) {
                    imageReceiver.H();
                }
                a54Var.s = true;
                a54Var.w.f(true, 1.0f);
                a54Var.r.Y(oz5.b(document), "140_140", oz5.c(hk4.y(document.thumbs, 90, false, null, false), document), "140_140", bw3.d(document.thumbs, ord.g6, 0.2f, true), 0L, null, null, 0);
                a54Var.r.l0(7);
                ImageReceiver imageReceiver2 = a54Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = a54Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.o0(a54Var);
                boolean g8 = rx1Var.g8();
                i54Var.j0 = g8;
                i54Var.h = g8;
                rx1Var.showDialog(i54Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void D0(defpackage.wf2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx1.D0(wf2):void");
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (wf2Var != null && document != null) {
            rx1 rx1Var = this.a;
            if (rx1Var.getParentLayout() != null && Y1(wf2Var)) {
                boolean V3 = vh7.V3(document);
                wf2Var.setScrimBlockBounds(rectF);
                y66 K = y66.K(rx1Var, wf2Var);
                if (V3) {
                    i = 2131745473;
                } else {
                    i = 2131745493;
                }
                K.b(2131232129, qo6.M0(i, null), new dr1(this, wf2Var, document, (byte) 3), false);
                K.p = new kw1(wf2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void F(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.u6(true);
        rx1 rx1Var = this.a;
        rx1Var.getMessagesStorage().d2(vh7.E0(messageObject.k), messageObject.k);
        rx1Var.getMessagesController().o4.h(messageObject, true, false);
        e(wf2Var, true, false, true);
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
        yw5 yw5Var;
        int i;
        long j;
        int i2;
        yw5 yw5Var2;
        rx1 rx1Var = this.a;
        if (rx1Var.getParentActivity() != null && tLObject != null) {
            yw5Var = ((e) rx1Var).parentLayout;
            if (yw5Var != null) {
                yw5Var2 = ((e) rx1Var).parentLayout;
                if (((ActionBarLayout) yw5Var2).w()) {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            boolean z2 = tLObject instanceof TLRPC.Chat;
            if (z2) {
                bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
            } else if (tLObject instanceof TLRPC.User) {
                bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
            } else {
                return;
            }
            TLRPC.Chat chat = null;
            if (z && z2) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, rx1Var.getResourceProvider(), rx1Var.getParentActivity());
                qsd.h(ord.A8, rx1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                c8 c8Var = new c8(rx1Var.getParentActivity(), false, false);
                c8Var.k(qo6.M0(2131747376, null), 2131232103, null);
                c8Var.setMinimumWidth(160);
                c8Var.setOnClickListener(new t91(this, (byte) 11));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(rx1Var.getParentActivity(), false, false);
                c8Var2.k(qo6.M0(2131746226, null), 2131232059, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new b0(this, (TLRPC.Chat) tLObject, wf2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                rx1 rx1Var2 = new rx1(bundle);
                rx1Var2.sa = true;
                rx1Var.presentFragmentAsPreviewWithMenu(rx1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                rx1Var.w5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (yg2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) rx1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) rx1Var).currentAccount;
                qi4 qi4Var = new qi4(j2, j, 0, "open_channel", null, "channel_rec", null, ni4.g(i2), Utilities.b.nextLong());
                String i3 = ni4.i(i);
                if (i3 != null) {
                    ni4.e.postRunnable(new hi4(i3, qi4Var, (byte) 0));
                }
            }
            rx1Var.presentFragment(new rx1(bundle));
        }
    }

    @Override
    public final void H(defpackage.wf2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx1.H(wf2, int, float, float, boolean):void");
    }

    @Override
    public final void H1(wf2 wf2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull P0;
        TLRPC.User currentUser = wf2Var.getCurrentUser();
        rx1 rx1Var = this.a;
        if (an.G1(rx1Var.getParentActivity()) && (chat = rx1Var.e) != null && currentUser != null && !yg2.V(chat)) {
            kq7 messagesController = rx1Var.getMessagesController();
            long j = rx1Var.e.id;
            long j2 = currentUser.id;
            fv6 fv6Var = (fv6) messagesController.v1.f(j);
            if (fv6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    chatParticipant = P0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) fv6Var.f(j2);
            d(wf2Var, chatParticipant);
        }
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        rx1 rx1Var = this.a;
        if (!rx1Var.l8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) erc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (rx1Var.getParentActivity() != null) {
                if (rx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    eu1 eu1Var = rx1Var.e0;
                    vh7 messageObject = wf2Var.getMessageObject();
                    vh7 messageObject2 = wf2Var.getMessageObject();
                    ws1 ws1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    f31 f31Var = rx1Var.Kc;
                    if (f31Var != null) {
                        f31Var.a(true);
                        rx1Var.Kc = null;
                    }
                    if (str != null && wf2Var.getMessageObject() != null) {
                        ws1Var = new ws1(rx1Var, wf2Var.getMessageObject().i1(), str, wf2Var, (byte) 1);
                        rx1Var.Kc = ws1Var;
                    } else {
                        rx1Var.Kc = null;
                    }
                    eu1Var.w0(keyboardButtonProto, messageObject, messageObject2, ws1Var);
                }
            }
        }
    }

    @Override
    public final boolean J() {
        SparseArray[] sparseArrayArr = this.a.t6;
        if (sparseArrayArr[1].size() + sparseArrayArr[0].size() <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void J1(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        rx1 rx1Var = this.a;
        rx1Var.A5 = messageObject;
        rx1Var.L7();
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
        r22 r22Var;
        String str;
        rx1 rx1Var = this.a;
        if (!z && (r22Var = rx1Var.g4) != null) {
            vh7 messageObject = wf2Var.getMessageObject();
            if (characterStyle instanceof sce) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof fx4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            r22Var.b(messageObject, str);
        }
        rx1Var.t6(characterStyle, z, wf2Var.getMessageObject(), wf2Var);
    }

    @Override
    public final yu8 K1() {
        return this.a.fb;
    }

    @Override
    public final boolean L() {
        rx1 rx1Var = this.a;
        if (!zfe.B(rx1Var.f) && !zfe.D(rx1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final void L0(wf2 wf2Var) {
        int i;
        int i2;
        st1 st1Var;
        vh7 primaryMessageObject = wf2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.k3 = !primaryMessageObject.k3;
            primaryMessageObject.M1 = true;
            rx1 rx1Var = this.a;
            pt1 pt1Var = rx1Var.E0;
            if (pt1Var != null && (st1Var = rx1Var.G0) != null && st1Var.y < 0) {
                for (int childCount = pt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = rx1Var.E0.getChildAt(childCount);
                    rx1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && a4g.d(childAt)) {
                        i2 = rx1Var.r7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            rx1Var.sd(primaryMessageObject, false);
            ns5 ns5Var = rx1Var.T1;
            if (ns5Var != null) {
                ns5Var.f(true);
            }
            if (i >= 0 && wf2Var.getCurrentMessagesGroup() == null) {
                rx1Var.G0.g1(i, i2);
            }
        }
    }

    @Override
    public final void L1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ro2(str2, str, false), 0, spannableString.length(), 33);
        an.g(spannableString);
        x51.b0(this.a).i(qo6.M0(2131751945, null)).j();
    }

    @Override
    public final void M0(wf2 wf2Var, float f, float f2) {
        this.a.f6(wf2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final boolean M1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx1.M1(long):boolean");
    }

    @Override
    public final int O() {
        return this.a.k4;
    }

    @Override
    public final boolean O0(defpackage.wf2 r40, defpackage.q9c r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx1.O0(wf2, q9c):boolean");
    }

    @Override
    public final void P(wf2 wf2Var) {
        vh7 primaryMessageObject = wf2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.sd(primaryMessageObject, false);
    }

    @Override
    public final String P0(wf2 wf2Var) {
        rx1 rx1Var;
        int i;
        if (wf2Var.getMessageObject() != null && (i = (rx1Var = this.a).Gc) != 0 && i == wf2Var.getMessageObject().i1() && rx1Var.Hc == 3) {
            return rx1Var.Jc;
        }
        return null;
    }

    @Override
    public final void P1(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.m6();
            messageObject.M1 = true;
            wf2Var.N1();
            wf2Var.requestLayout();
            this.a.H0.M(messageObject, false, false);
        }
    }

    @Override
    public final int Q(wf2 wf2Var) {
        tx8 tx8Var;
        rx1 rx1Var = this.a;
        if (rx1Var.Nd.f && (tx8Var = rx1Var.Wd) != null && tx8Var.n == wf2Var && tx8Var.a.getWidth() > 0) {
            return rx1Var.Wd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final void Q0(wf2 wf2Var) {
        if (wf2Var.getMessageObject().K3()) {
            S0();
            return;
        }
        rx1 rx1Var = this.a;
        if (!rx1Var.E3 && rx1Var.E0 != null && rx1Var.getParentActivity() != null && rx1Var.fragmentView != null) {
            if (rx1Var.N2 == null) {
                int indexOfChild = rx1Var.q1.indexOfChild(rx1Var.Y);
                if (indexOfChild != -1) {
                    ns5 D4 = rx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    rx1Var.N2 = D4;
                    D4.v(qo6.M0(2131748971, null));
                } else {
                    return;
                }
            }
            vh7 messageObject = wf2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = wf2Var.getCurrentUser();
                float compactForwardHintTop = wf2Var.getCompactForwardHintTop();
                if (Float.isNaN(compactForwardHintTop)) {
                    if (currentUser != null && currentUser.id == 0) {
                        compactForwardHintTop = (wf2Var.getMeasuredHeight() - Math.max(0, wf2Var.getBottom() - ((View) wf2Var.getParent()).getMeasuredHeight())) - an.M(50.0f);
                    } else {
                        compactForwardHintTop = an.M(22.0f);
                        if (!messageObject.a4() && wf2Var.E9 && wf2Var.p9 != null) {
                            compactForwardHintTop += an.M(20.0f);
                        }
                    }
                }
                if (rx1Var.F7(wf2Var, compactForwardHintTop) > an.M(80.0f)) {
                    rx1Var.N2.z(rx1Var.E7(wf2Var, wf2Var.getForwardNameCenterX()), rx1Var.F7(wf2Var, compactForwardHintTop) - an.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void R(wf2 wf2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        rx1 rx1Var = this.a;
        if (rx1Var.getParentActivity() != null) {
            if (rx1Var.Ga == null) {
                yi9 yi9Var = new yi9(rx1Var.getParentActivity());
                rx1Var.Ga = yi9Var;
                rx1Var.q1.addView(yi9Var, tzg.e(-1, -1, 48));
            }
            yi9 yi9Var2 = rx1Var.Ga;
            HashMap hashMap = yi9Var2.a;
            ArrayList arrayList = yi9Var2.c;
            arrayList.clear();
            int i = yi9Var2.d;
            mfe h = mfe.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = q57.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    t9c t9cVar = (t9c) obj;
                    long j2 = t9cVar.peer.user_id;
                    if (j2 != 0 && kq7.w1(i).b2(Long.valueOf(t9cVar.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = kq7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !dm3.B(j3)) {
                        if (dm3.D(dialog.id)) {
                            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(dialog.id));
                            if (b2 != null && !zfe.v(b2) && !zfe.z(b2) && !zfe.C(b2.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-dialog.id));
                            if (O0 != null && !O0.forum && !yg2.r0(O0) && ((!O0.gigagroup || yg2.N(O0)) && (!yg2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                                int i5 = dialog.folder_id;
                                long j5 = dialog.id;
                                if (i5 == 1) {
                                    arrayList3.add(Long.valueOf(j5));
                                } else {
                                    arrayList.add(Long.valueOf(j5));
                                }
                            }
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
            String b = yi9.b(wf2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && dm3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                xi9 xi9Var = new xi9(yi9Var2, wf2Var, arrayList5, new wg9(yi9Var2, b, (byte) 11));
                xi9Var.setBounds(0, 0, yi9Var2.getMeasuredWidth(), yi9Var2.getMeasuredHeight());
                xi9Var.setCallback(yi9Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, xi9Var);
                }
            }
        }
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        vh7 messageObject;
        TLRPC.Message message;
        r7c r7cVar;
        if (wf2Var != null && pageBlock != null) {
            rx1 rx1Var = this.a;
            if (rx1Var.getParentActivity() != null && (messageObject = wf2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (r7cVar = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    i1a i1aVar = (i1a) arrayList2.get(i);
                    if (i1aVar instanceof v1a) {
                        arrayList.add(((v1a) i1aVar).w0);
                    } else if (i1aVar instanceof h2a) {
                        arrayList.add(((h2a) i1aVar).w0);
                    } else if (i1aVar instanceof n1a) {
                        ArrayList arrayList3 = ((n1a) i1aVar).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((c1a) obj).b);
                        }
                    } else if (i1aVar instanceof z1a) {
                        ArrayList arrayList4 = ((z1a) i1aVar).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((c1a) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.U1(null, rx1Var, null);
                    return s0.n1(null, null, null, null, null, null, null, indexOf, new hw1(rx1Var, arrayList), null, 0L, 0L, 0L, true, new gw1(r7cVar, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final void S0() {
        rx1 rx1Var = this.a;
        rx1Var.o6();
        UndoView undoView = rx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, rx1Var.q6, null);
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        return !this.a.s.containsKey(vh7Var);
    }

    @Override
    public final by1 T() {
        return this.a.ad;
    }

    @Override
    public final void T0(wf2 wf2Var) {
        rx1 rx1Var = this.a;
        if (!rx1Var.getMessagesController().n5()) {
            df dfVar = new df(3, null, rx1Var.getParentActivity());
            dfVar.r(200L);
            rx1Var.getMessagesController().T0(new vo7(this, dfVar, wf2Var, (byte) 12));
            return;
        }
        if (wf2Var.getMessageObject() != null) {
            wf2Var.getMessageObject().u2 = Boolean.FALSE;
        }
        wf2Var.b4();
    }

    @Override
    public final void U(vh7 vh7Var) {
        this.a.s.put(vh7Var, Boolean.TRUE);
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.v6(wf2Var, reactionCount, z, f, f2);
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        vh7 messageObject;
        if (chat == null) {
            return;
        }
        rx1 rx1Var = this.a;
        aVar = ((e) rx1Var).actionBar;
        if (!aVar.D() && !rx1Var.m8()) {
            if (!z && chat.signature_profiles && (messageObject = wf2Var.getMessageObject()) != null && vh7.E0(messageObject.k) != 1271266957) {
                rx1Var.Pa(dm3.n(messageObject.k.from_id));
                return;
            } else {
                g(wf2Var, chat, i, z);
                return;
            }
        }
        rx1Var.cb(wf2Var, f, f2, true);
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        xs1 xs1Var;
        int i;
        xr7 xr7Var;
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            rx1 rx1Var = this.a;
            f31 f31Var = rx1Var.Kc;
            if (f31Var != null) {
                f31Var.a(true);
                rx1Var.Kc = null;
            }
            if (wf2Var.getMessageObject() == null) {
                rx1Var.Kc = null;
                xs1Var = null;
            } else {
                xs1Var = new xs1(rx1Var, wf2Var.getMessageObject().i1(), wf2Var, (byte) 1);
                rx1Var.Kc = xs1Var;
            }
            i = ((e) this.a).currentAccount;
            sgb v = sgb.v(i, false);
            Objects.requireNonNull(xs1Var);
            tq1 tq1Var = new tq1(xs1Var, (byte) 11);
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            krd F = sgb.F();
            if (messageObject != null && context != null) {
                long E0 = vh7.E0(messageObject.k);
                int i1 = messageObject.i1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = kq7.w1(v.a).n1(E0);
                tL_inputInvoiceMessage.msg_id = i1;
                ?? tLMethod = new TLMethod();
                JSONObject u = nz0.u(F, false);
                if (u != null) {
                    ?? tLObject = new TLObject();
                    tLMethod.theme_params = tLObject;
                    tLObject.data = u.toString();
                }
                tLMethod.invoice = tL_inputInvoiceMessage;
                xr7Var = new xr7(v, ConnectionsManager.getInstance(v.a).sendRequest(tLMethod, new rw0(v, messageObject, tL_inputInvoiceMessage, tq1Var, (byte) 23)), (byte) 24);
            } else {
                xr7Var = null;
            }
            if (xr7Var != null) {
                xs1Var.b = xr7Var;
                xs1Var.d();
                return;
            }
            return;
        }
        TLRPC.Message message = messageObject.k;
        TLRPC.MessageMedia messageMedia = message.media;
        if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
            TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
            ArrayList arrayList = new ArrayList();
            int i2 = -1;
            for (int i3 = 0; i3 < tL_messageMediaPaidMedia.extended_media.size(); i3++) {
                TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                    TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia = (TLRPC.TL_messageExtendedMedia) messageExtendedMedia2;
                    if (tL_messageExtendedMedia == messageExtendedMedia) {
                        i2 = arrayList.size();
                    }
                    TLRPC.TL_message V5 = rx1.V5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        V5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        V5.attachPath = message.attachPath;
                    }
                    V5.media = tL_messageExtendedMedia.media;
                    V5.noforwards = true;
                    arrayList.add(new vh7(messageObject.K1, V5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer s0 = PhotoViewer.s0();
                rx1 rx1Var2 = this.a;
                s0.U1(null, rx1Var2, rx1Var2.Na);
                PhotoViewer.s0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.qb);
            }
        }
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        rx1 rx1Var = this.a;
        rx1Var.getSendMessagesHelper().m0(true, wf2Var.getMessageObject(), keyboardInlineButton, null, null, rx1Var);
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
        TLRPC.Message message;
        if (wf2Var == null) {
            vc8Var.run();
            return;
        }
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.z4() || messageObject.k3()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        vc8Var.run();
    }

    @Override
    public final void W0(wf2 wf2Var) {
        vh7 vh7Var;
        long j;
        int i;
        ArrayList arrayList;
        zi2 zi2Var;
        qh7 qh7Var;
        int i2;
        rx1 rx1Var = this.a;
        yi9 yi9Var = rx1Var.Ga;
        if (yi9Var != null) {
            HashMap hashMap = yi9Var.a;
            xi9 xi9Var = (xi9) hashMap.get(yi9.b(wf2Var));
            q51 q51Var = null;
            if (xi9Var != null) {
                vh7Var = xi9Var.I;
            } else {
                vh7Var = null;
            }
            xi9 xi9Var2 = (xi9) rx1Var.Ga.a.get(yi9.b(wf2Var));
            if (xi9Var2 != null && (i2 = xi9Var2.V) != -1) {
                j = xi9Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (vh7Var != null && j != 0) {
                Activity parentActivity = rx1Var.getParentActivity();
                i = ((e) rx1Var).currentAccount;
                boolean z = false;
                if (!dl.h(parentActivity, i, j, false)) {
                    if (vh7Var.g1() != 0 && (qh7Var = (qh7) rx1Var.U6.f(vh7Var.g1())) != null) {
                        arrayList = qh7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = qz6.s(vh7Var);
                    }
                    if (j == mfe.h(mfe.w0).n) {
                        z = true;
                    }
                    long j2 = j;
                    zi2 zi2Var2 = new zi2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        zi2Var2.run();
                        zi2Var = null;
                    } else {
                        zi2Var = zi2Var2;
                    }
                    q51Var = x51.v(rx1Var.getParentActivity(), rx1Var, null, 1, j2, 1, rx1Var.getThemedColor(ord.oj), rx1Var.getThemedColor(ord.qj), 5000, false, zi2Var);
                    q51Var.k = true;
                    q51Var.k(q51Var.e instanceof b51);
                }
            }
            xi9 xi9Var3 = (xi9) hashMap.get(yi9.b(wf2Var));
            if (xi9Var3 != null) {
                if (q51Var == null) {
                    xi9Var3.V = -1;
                    xi9Var3.d();
                    return;
                }
                u41 u41Var = q51Var.e;
                if (!(u41Var instanceof x41)) {
                    xi9Var3.d();
                    return;
                }
                x41 x41Var = (x41) u41Var;
                xi9Var3.a0 = x41Var;
                x41Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = xi9Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(xi9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final boolean W1(wf2 wf2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        qe0 b;
        int i2;
        iu1 iu1Var;
        hu1 hu1Var;
        if (!f()) {
            return false;
        }
        rx1 rx1Var = this.a;
        if (rx1Var.e != null && (((iu1Var = rx1Var.h1) == null || iu1Var.getVisibility() != 0) && ((hu1Var = rx1Var.X) == null || hu1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = rx1Var.e;
        if (chat != null && ((rx1Var.w4 == 0 || rx1Var.B4) && (!yg2.T(chat) || rx1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        we0[] we0VarArr = new we0[r2 + 2 + r4];
        we0VarArr[0] = we0.d;
        we0VarArr[1] = we0.h;
        if (r2 != 0) {
            we0VarArr[2] = we0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            we0VarArr[c] = we0.r;
        }
        TLRPC.UserFull c2 = rx1Var.getMessagesController().c2(user.id);
        if (c2 == null) {
            i = ((e) rx1Var).classGuid;
            b = qe0.b(user, i, we0VarArr);
        } else {
            b = qe0.c(user, c2, we0VarArr);
            if (!mq4.h(b)) {
                i2 = ((e) rx1Var).classGuid;
                b = qe0.b(user, i2, we0VarArr);
            }
        }
        if (mq4.h(b)) {
            mq4.p().H((ViewGroup) rx1Var.fragmentView, rx1Var.Na, b, new dg(this, wf2Var, user, (byte) 15));
            return true;
        }
        y66 K = y66.K(rx1Var, wf2Var);
        K.b(2131232281, qo6.M0(2131747351, null), new Runnable(this) {
            public final bx1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                bx1 bx1Var = this.b;
                switch (b2) {
                    case 0:
                        bx1Var.l(user2, false);
                        return;
                    case 1:
                        bx1Var.c(user2);
                        return;
                    default:
                        bx1Var.a.Na(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232128, qo6.M0(2131745157, null), new dr1(this, wf2Var, user, (byte) 4), false);
        K.l(2131232237, qo6.M0(2131748248, null), new Runnable(this) {
            public final bx1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                bx1 bx1Var = this.b;
                switch (b2) {
                    case 0:
                        bx1Var.l(user2, false);
                        return;
                    case 1:
                        bx1Var.c(user2);
                        return;
                    default:
                        bx1Var.a.Na(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232369, qo6.M0(2131753712, null), new Runnable(this) {
            public final bx1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                bx1 bx1Var = this.b;
                switch (b2) {
                    case 0:
                        bx1Var.l(user2, false);
                        return;
                    case 1:
                        bx1Var.c(user2);
                        return;
                    default:
                        bx1Var.a.Na(user2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -an.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        rx1 rx1Var = this.a;
        aVar = ((e) rx1Var).actionBar;
        boolean z = true;
        if (!aVar.D() && !rx1Var.m8()) {
            if (wf2Var != null && wf2Var.getMessageObject() != null && wf2Var.getMessageObject().C4()) {
                r1(wf2Var, 10);
                return;
            }
            if (!yg2.c0(rx1Var.e) && !rx1Var.u8()) {
                z = false;
            }
            l(user, z);
            return;
        }
        rx1Var.cb(wf2Var, f, f2, true);
    }

    @Override
    public final boolean Y1(wf2 wf2Var) {
        vh7 messageObject;
        if (wf2Var == null) {
            messageObject = null;
        } else {
            messageObject = wf2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            rx1 rx1Var = this.a;
            if (rx1Var.k4 != 1 && !rx1Var.i8() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void Z(int i) {
        CharSequence S2;
        int i2;
        SpannableStringBuilder X2;
        int i3;
        rx1 rx1Var = this.a;
        try {
            if (i == 0) {
                rx1Var.A5();
                bv1 bv1Var = rx1Var.S3;
                if (bv1Var != null) {
                    bv1Var.l(0L, 84, null, new jw1(this, (byte) 1));
                    rx1Var.S3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = qo6.x(rx1Var.getMessagesController().N3, true);
                if (rx1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) rx1Var).currentAccount;
                    X2 = an.X2(qo6.G(v6e.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) rx1Var).currentAccount;
                    X2 = an.X2(qo6.G(v6e.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                x51.b0(rx1Var).G(2131624312, 6, X2).k(true);
                rx1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = qo6.x(rx1Var.getMessagesController().N3, true);
                x51 b0 = x51.b0(rx1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) an.X2(qo6.G(rx1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    S2 = an.S2(qo6.M0(2131743417, null), -1, 0, new jw1(this, (byte) 2), null);
                } else if (rx1Var.getMessagesController().N3 <= 0) {
                    S2 = "";
                } else {
                    S2 = an.S2(qo6.a0(null, null, 2131743416, x2), -1, 0, new jw1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(S2);
                b0.getClass();
                x41 x41Var = new x41(b0.X(), b0.c);
                x41Var.g(2131624312, 36, 36, new String[0]);
                if (append2 != null) {
                    String charSequence = append2.toString();
                    int i4 = 0;
                    for (int indexOf = charSequence.indexOf(10); indexOf >= 0 && indexOf < append2.length(); indexOf = charSequence.indexOf(10, indexOf + 1)) {
                        if (i4 >= 6) {
                            append2.replace(indexOf, indexOf + 1, (CharSequence) " ");
                        }
                        i4++;
                    }
                }
                x41Var.b.setText(append2);
                x41Var.b.setSingleLine(false);
                x41Var.b.setMaxLines(6);
                b0.b(x41Var, 7000).k(true);
                oz0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void Z0(defpackage.wf2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx1.Z0(wf2):void");
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        rx1 rx1Var = this.a;
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null) {
            CharSequence fieldText = eu1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String K = yg2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                rx1Var.e0.setFieldText(spannableStringBuilder);
                an.i3(new jw1(this, (byte) 7), 200L);
            }
        }
    }

    @Override
    public final boolean a0() {
        if (this.a.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        rx1 rx1Var = this.a;
        aVar = ((e) rx1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) rx1Var).actionBar;
            if (!aVar2.D() && !rx1Var.m8()) {
                z = ((e) rx1Var).inPreviewMode;
                if (!z) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final CharacterStyle b0(wf2 wf2Var) {
        rx1 rx1Var;
        int i;
        if (wf2Var.getMessageObject() != null && (i = (rx1Var = this.a).Gc) != 0 && i == wf2Var.getMessageObject().i1() && rx1Var.Hc == 1) {
            return rx1Var.Ic;
        }
        return null;
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject != null) {
            int a = jz8.a(messageObject);
            boolean a2 = e1g.a(a, 7);
            rx1 rx1Var = this.a;
            if (a2) {
                x51.b0(rx1Var).Q(2131624007, 36, jz8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                rx1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                wf2Var.X(true);
            } else if (rx1Var.getParentActivity() != null) {
                if (rx1Var.G2 == null) {
                    int indexOfChild = rx1Var.q1.indexOfChild(rx1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ns5 D4 = rx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    rx1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<uf2> pollButtons = wf2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        uf2 uf2Var = pollButtons.get(i4);
                        float y = ((wf2Var.getY() + uf2Var.b) - an.M(4.0f)) - rx1Var.Y9;
                        rx1Var.J2 = an.M(13.3f) + uf2Var.a;
                        int h = xr1.h(6.0f, uf2Var.b, i3);
                        rx1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = rx1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        rx1Var.E0.C0(0, (int) f, null);
                        rx1Var.I2 = wf2Var;
                        return;
                    }
                }
                rx1Var.Fc(wf2Var, i, i2, i3);
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        rx1 rx1Var = this.a;
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null) {
            CharSequence fieldText = eu1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String p = zfe.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(kl4.q(zfe.k(user, false), " "));
                spannableString.setSpan(new sce(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            rx1Var.e0.setFieldText(spannableStringBuilder);
            an.i3(new jw1(this, (byte) 8), 200L);
        }
    }

    @Override
    public final void c2(wf2 wf2Var, float f, float f2) {
        vh7 messageObject = wf2Var.getMessageObject();
        int i = messageObject.D;
        rx1 rx1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(rx1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(dm3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.i1();
                df dfVar = new df(3, null, rx1Var.getParentActivity());
                ?? tLMethod = new TLMethod();
                tLMethod.call = tL_inputGroupCallInviteMessage;
                tLMethod.limit = rx1Var.getMessagesController().r4.N3.f();
                dfVar.setOnCancelListener(new xv0(this, rx1Var.getConnectionsManager().sendRequest(tLMethod, new dq0(this, dfVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                dfVar.r(600L);
                return;
            }
            TLRPC.User user = rx1Var.f;
            if (user != null) {
                boolean V4 = messageObject.V4();
                TLRPC.UserFull userFull = rx1Var.z8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                lre.m(user, V4, i2, rx1Var.getParentActivity(), rx1Var.getMessagesController().c2(rx1Var.f.id), rx1Var.getAccountInstance());
                return;
            }
            return;
        }
        rx1Var.f6(wf2Var, true, false, f, f2, messageObject.U3(), false, false);
    }

    public final void d(wf2 wf2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        krd krdVar;
        TLRPC.User currentUser = wf2Var.getCurrentUser();
        rx1 rx1Var = this.a;
        rx1Var.getUserConfig().f();
        if (an.G1(rx1Var.getParentActivity()) && (chat = rx1Var.e) != null && currentUser != null && !yg2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == rx1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = channelParticipant.rank;
            } else if (tLObject instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) tLObject).channelParticipant;
                if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                    z2 = false;
                    z5 = true;
                } else if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant2.promoted_by == rx1Var.getUserConfig().e()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z6 = z4;
                boolean z7 = z5;
                Activity parentActivity = rx1Var.getParentActivity();
                i = ((e) rx1Var).currentAccount;
                krdVar = ((e) rx1Var).resourceProvider;
                gnd.b(parentActivity, i, -rx1Var.e.id, currentUser, str2, z6, z7, z3, krdVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == rx1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (yg2.T(rx1Var.e)) {
                ?? tLMethod = new TLMethod();
                rx1Var.getMessagesController();
                tLMethod.channel = kq7.k1(rx1Var.e);
                tLMethod.participant = rx1Var.getMessagesController().n1(currentUser.id);
                rx1Var.getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new vi2(this, wf2Var, (byte) 8));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = rx1Var.getParentActivity();
            i = ((e) rx1Var).currentAccount;
            krdVar = ((e) rx1Var).resourceProvider;
            gnd.b(parentActivity2, i, -rx1Var.e.id, currentUser, str2, z62, z72, z3, krdVar);
        }
    }

    @Override
    public final boolean d0() {
        boolean z;
        rx1 rx1Var = this.a;
        if (!rx1Var.m8()) {
            z = ((e) rx1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d2() {
        this.a.Y7();
    }

    public final void e(wf2 wf2Var, boolean z, boolean z2, boolean z3) {
        vh7 primaryMessageObject;
        int i;
        int i2;
        st1 st1Var;
        if (wf2Var == null || (primaryMessageObject = wf2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        rx1 rx1Var = this.a;
        pt1 pt1Var = rx1Var.E0;
        if (pt1Var != null && (st1Var = rx1Var.G0) != null && st1Var.y < 0) {
            for (int childCount = pt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = rx1Var.E0.getChildAt(childCount);
                rx1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && a4g.d(childAt)) {
                    i2 = rx1Var.r7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && wf2Var.getCurrentMessagesGroup() == null) {
            st1 st1Var2 = rx1Var.G0;
            if (z3) {
                rx1Var.E0.getClass();
                st1Var2.h1(RecyclerView.U(wf2Var), wf2Var.getTop() - ((int) rx1Var.Y9), false);
            } else {
                st1Var2.g1(i, i2);
            }
        }
        rx1Var.g1 = z2;
        rx1Var.sd(primaryMessageObject, false);
        rx1Var.g1 = false;
    }

    @Override
    public final void e0(vh7 vh7Var) {
        if (vh7.X4(vh7Var.k)) {
            this.a.Pb(vh7Var, true);
        }
    }

    @Override
    public final void e2(wf2 wf2Var) {
        rx1 rx1Var = this.a;
        rx1Var.gb.k(wf2Var, rx1Var, true);
        rx1Var.E0.P0(false);
    }

    public final boolean f() {
        rx1 rx1Var = this.a;
        if (!zfe.D(rx1Var.f)) {
            TLRPC.Chat chat = rx1Var.e;
            if (chat != null) {
                if (yg2.T(chat) && !rx1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void f0(String str) {
        rx1 rx1Var = this.a;
        iu1 iu1Var = rx1Var.h1;
        if (iu1Var == null || iu1Var.getVisibility() != 0) {
            hu1 hu1Var = rx1Var.X;
            if ((hu1Var == null || hu1Var.getVisibility() != 0) && rx1Var.e0 != null && str != null && str.length() > 0) {
                eu1 eu1Var = rx1Var.e0;
                eu1Var.setFieldText("@" + str + " ");
                rx1Var.e0.u1();
            }
        }
    }

    @Override
    public final void f1(wf2 wf2Var, float f, float f2) {
        xi9 xi9Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        yi9 yi9Var = this.a.Ga;
        if (yi9Var != null && (xi9Var = (xi9) yi9Var.a.get(yi9.b(wf2Var))) != null) {
            ti9[] ti9VarArr = xi9Var.x;
            RectF rectF = xi9Var.r;
            if (xi9Var.Q) {
                float f4 = (f - rectF.left) + xi9Var.Y;
                float f5 = (f2 - rectF.top) + xi9Var.Z;
                int floor = (int) Math.floor((f4 - (an.M(9.0f) - (an.M(11.0f) / 2.0f))) / an.M(53.0f));
                if ((-an.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = x0h.b(floor, 0, ti9VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (xi9Var.V != i) {
                    xi9Var.a.performHapticFeedback(3, 1);
                    xi9Var.V = i;
                    for (int i2 = 0; i2 < ti9VarArr.length; i2++) {
                        ti9 ti9Var = ti9VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (ti9Var.p != z) {
                            ValueAnimator valueAnimator = ti9Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ti9Var.p = z;
                            float f7 = ti9Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            ti9Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            ti9Var.n.addUpdateListener(ti9Var);
                            ti9Var.n.setInterpolator(wi9.a);
                            ti9Var.n.start();
                        }
                        ti9 ti9Var2 = ti9VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (ti9Var2.m != z2) {
                            ValueAnimator valueAnimator2 = ti9Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ti9Var2.m = z2;
                            float f8 = ti9Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            ti9Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            ti9Var2.k.addUpdateListener(ti9Var2);
                            ti9Var2.k.setInterpolator(wi9.a);
                            ti9Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    public final void g(defpackage.wf2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx1.g(wf2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
        boolean z = wf2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        rx1 rx1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) wf2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (rx1Var.q6 != j) {
                rx1Var.presentFragment(rx1.ra(j));
            } else {
                rx1Var.t1.e(false, false);
            }
        }
        if (wf2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            rx1Var.presentFragment(ProfileActivity.m3(((TLRPC.TL_messageMediaGiveawayResults) wf2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void g1(wf2 wf2Var) {
        tx8 tx8Var = this.a.Wd;
        if (tx8Var != null && tx8Var.n == wf2Var) {
            tx8Var.x.getClass();
        }
    }

    public final void h(wf2 wf2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, wf2Var.getMessageObject(), null)) {
                eVar.presentFragment(new rx1(bundle));
            }
        }
    }

    @Override
    public final boolean h1(wf2 wf2Var, final q9c q9cVar, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean x3 = vh7.x3(wf2Var.getMessageObject().k);
        rx1 rx1Var = this.a;
        if (x3) {
            TLRPC.Message message = wf2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = dm3.n(peer2);
            x51 b0 = x51.b0(rx1Var);
            i2 = ((e) rx1Var).currentAccount;
            b0.Q(2131624133, 36, an.X2(qo6.a0(null, null, 2131743534, dm3.k(i2, n)))).k(true);
            return false;
        } else if (!wf2Var.getMessageObject().q()) {
            TLRPC.Message message2 = wf2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = dm3.n(peer);
            x51 b02 = x51.b0(rx1Var);
            i = ((e) rx1Var).currentAccount;
            b02.Q(2131624133, 36, an.X2(qo6.a0(null, null, 2131743535, dm3.k(i, n2)))).k(true);
            return false;
        } else if (!rx1Var.getUserConfig().p()) {
            x51.b0(rx1Var).Q(2131624228, 36, an.S2(qo6.M0(2131743511, null), -1, 2, new jw1(this, (byte) 5), null)).k(true);
            return false;
        } else {
            final long M = yg2.M(rx1Var.e, rx1Var.y8, true);
            final wpa sendMessagesHelper = rx1Var.getSendMessagesHelper();
            final vh7 messageObject = wf2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(vh7.E0(messageObject.k)), Integer.valueOf(messageObject.i1()), Integer.valueOf(q9cVar.id));
            sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
            ?? tLMethod = new TLMethod();
            tLMethod.completed = new ArrayList<>();
            tLMethod.incompleted = new ArrayList<>();
            tLMethod.msg_id = messageObject.i1();
            tLMethod.peer = sendMessagesHelper.getMessagesController().n1(vh7.E0(messageObject.k));
            if (z) {
                tLMethod.completed.add(Integer.valueOf(q9cVar.id));
            } else {
                tLMethod.incompleted.add(Integer.valueOf(q9cVar.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    wpa wpaVar = wpa.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final at7 messagesStorage = wpaVar.getMessagesStorage();
                        vh7 vh7Var = messageObject;
                        final long E0 = vh7.E0(vh7Var.k);
                        final int i1 = vh7Var.i1();
                        final int i3 = q9cVar.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        jv3 jv3Var = messagesStorage.a;
                        final long j = M;
                        jv3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.es7.run():void");
                            }
                        });
                        wpaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    }
                    an.h3(new ud4(wpaVar, hash, z2, (byte) 4));
                }
            });
            return true;
        }
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
        e(wf2Var, z, true, z2);
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void i0(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = qo6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = qo6.M0(2131746158, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            vh7.d(spannableStringBuilder, false);
            qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
            rx1 rx1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((nh7) arrayList.get(i)).l & 1) != 0) {
                        vh7 vh7Var = (vh7) currentMessagesGroup.d.get(i);
                        if (vh7Var != messageObject) {
                            int childCount = rx1Var.E0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = rx1Var.E0.getChildAt(i2);
                                if (childAt instanceof wf2) {
                                    wf2 wf2Var2 = (wf2) childAt;
                                    if (vh7Var.U(wf2Var2.getMessageObject())) {
                                        wf2Var = wf2Var2;
                                    }
                                }
                            }
                            messageObject = vh7Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            rx1Var.Ac(messageObject, spannableStringBuilder, 1);
            wf2Var.a4(1, false, true);
        }
    }

    @Override
    public final boolean i1() {
        rx1 rx1Var = this.a;
        if (rx1Var.q1.getMeasuredWidth() > rx1Var.q1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i2(int i) {
        boolean z;
        yw5 yw5Var;
        yw5 yw5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        rx1 rx1Var = this.a;
        z = ((e) rx1Var).inPreviewMode;
        if (z && rx1Var.sa) {
            yw5Var = ((e) rx1Var).parentLayout;
            if (yw5Var != null) {
                yw5Var2 = ((e) rx1Var).parentLayout;
                ((ActionBarLayout) yw5Var2).p();
            }
            return true;
        }
        return !b();
    }

    @Override
    public final void j() {
        org.telegram.messenger.a.t();
        boolean z = a41.a;
        org.telegram.messenger.a.q();
        g31.u(this.a.getParentActivity(), a41.g);
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        zv1 zv1Var;
        rx1 rx1Var = this.a;
        if (rx1Var.Pb == 0 || vh7Var.i1() != rx1Var.Pb || vh7.E0(vh7Var.k) != rx1Var.q6 || rx1Var.k4 != 0) {
            if ((vh7.E0(vh7Var.k) == 1271266957 || ((zv1Var = rx1Var.H0) != null && zv1Var.R)) && rx1Var.k4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        bp1 bp1Var;
        zi2 zi2Var;
        boolean z;
        krd krdVar;
        long j;
        gga ggaVar;
        int i;
        boolean z2;
        int i2;
        hga hgaVar;
        int i3;
        float f;
        ns5 ns5Var;
        int i4;
        d5a d5aVar;
        r22 r22Var;
        boolean z3;
        long j2;
        r22 r22Var2;
        ArrayList arrayList = null;
        if (!vh7Var.e5() && !vh7Var.r4()) {
            if (!vh7.d5(vh7Var.k) && !vh7Var.s4()) {
                if (vh7Var.U3()) {
                    MediaController x = MediaController.x();
                    ArrayList G = this.a.H0.G();
                    rx1 rx1Var = this.a;
                    long j3 = rx1Var.i7;
                    boolean z4 = !rx1Var.H0.R;
                    if (rx1Var.B4) {
                        long c = rx1Var.c();
                        z3 = z4;
                        j2 = c;
                    } else {
                        z3 = z4;
                        j2 = 0;
                    }
                    boolean m0 = x.m0(G, vh7Var, j3, z3, null, j2);
                    if (m0 && (r22Var2 = this.a.g4) != null) {
                        r22Var2.a(vh7Var, "open_media", ni4.f(vh7Var), null, true);
                    }
                    return m0;
                }
            } else {
                if (wf2Var.R2()) {
                    float voiceHeaderTop = wf2Var.getVoiceHeaderTop() + wf2Var.getY();
                    rx1 rx1Var2 = this.a;
                    if (voiceHeaderTop >= rx1Var2.Y9) {
                        rx1Var2.ga = vh7Var.i1();
                        this.a.ha = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(vh7Var);
                if (!Q) {
                    this.a.ga = 0;
                }
                MediaController x2 = MediaController.x();
                if (Q) {
                    arrayList = this.a.p6(vh7Var, false);
                }
                x2.q0(arrayList, false);
                if (Q && (r22Var = this.a.g4) != null) {
                    r22Var.a(vh7Var, "open_media", ni4.f(vh7Var), null, true);
                }
                return Q;
            }
        } else {
            iga igaVar = this.a.Ia;
            if (igaVar == null || igaVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!vh7Var.a4()) {
                            x51.b0(this.a).w(2131232827, qo6.M0(2131742959, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ia = new iga(this.a.getParentActivity());
                iga igaVar2 = this.a.Ia;
                if (!vh7Var.a4()) {
                    bp1Var = this.a.Pb(vh7Var, true);
                } else {
                    bp1Var = null;
                }
                if (!vh7Var.a4()) {
                    zi2Var = this.a.Ob(vh7Var);
                } else {
                    zi2Var = null;
                }
                Activity activity = igaVar2.a;
                gga ggaVar2 = igaVar2.c;
                igaVar2.c0 = bp1Var;
                igaVar2.d0 = zi2Var;
                hga hgaVar2 = igaVar2.R;
                if (hgaVar2 != null) {
                    ggaVar2.removeView(hgaVar2);
                    igaVar2.R = null;
                }
                igaVar2.S = wf2Var;
                vh7 messageObject = wf2Var.getMessageObject();
                igaVar2.Q = messageObject;
                if (messageObject != null && messageObject.s4()) {
                    z = true;
                } else {
                    z = false;
                }
                igaVar2.W = z;
                wf2 wf2Var2 = igaVar2.S;
                if (wf2Var2 != null) {
                    krdVar = wf2Var2.getResourcesProvider();
                } else {
                    krdVar = null;
                }
                igaVar2.P = krdVar;
                if (igaVar2.S != null) {
                    igaVar2.Y = 0.0f;
                    igaVar2.Z = wf2Var.h;
                    if (wf2Var.getParent() instanceof View) {
                        View view = (View) wf2Var.getParent();
                        igaVar2.Y = view.getY() + igaVar2.Y;
                        igaVar2.Z = view.getY() + igaVar2.Z;
                    }
                    int width = igaVar2.S.getWidth();
                    int height = igaVar2.S.getHeight();
                    if (igaVar2.W) {
                        height = Math.min(an.M(360.0f), Math.min(width, an.q.y));
                    }
                    igaVar2.O = height - igaVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / an.p);
                    j = 0;
                    int i5 = height;
                    ggaVar = ggaVar2;
                    hga hgaVar3 = new hga(igaVar2, igaVar2.getContext(), mfe.w0, igaVar2.S.getResourcesProvider(), width, i5);
                    igaVar2.R = hgaVar3;
                    igaVar2.S.u0(hgaVar3);
                    igaVar2.R.t0(igaVar2.S);
                    igaVar2.R.setDelegate(new ihh((byte) 26));
                    hga hgaVar4 = igaVar2.R;
                    vh7 vh7Var2 = igaVar2.Q;
                    qh7 currentMessagesGroup = igaVar2.S.getCurrentMessagesGroup();
                    wf2 wf2Var3 = igaVar2.S;
                    hgaVar4.N3(vh7Var2, currentMessagesGroup, wf2Var3.I, wf2Var3.H, false, false);
                    if (!igaVar2.W) {
                        g70 g70Var = new g70();
                        igaVar2.a0 = g70Var;
                        hga hgaVar5 = igaVar2.R;
                        g70Var.i = hgaVar5;
                        hgaVar5.gd = g70Var;
                        if (hgaVar5.getSeekBarWaveform() != null) {
                            yga seekBarWaveform = igaVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = igaVar2.s;
                            wf2 wf2Var4 = seekBarWaveform.n;
                            if (wf2Var4 != null) {
                                wf2Var4.invalidate();
                            }
                        }
                    }
                    igaVar2.L = false;
                    ggaVar.addView(igaVar2.R, new FrameLayout.LayoutParams(igaVar2.S.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    ggaVar = ggaVar2;
                    i = 360;
                }
                TextureView textureView = igaVar2.T;
                if (textureView != null) {
                    ggaVar.removeView(textureView);
                    igaVar2.T = null;
                }
                if (igaVar2.W) {
                    igaVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    igaVar2.T = textureView2;
                    ggaVar.addView(textureView2, 0, tzg.c(i, i));
                }
                rle rleVar = MediaController.x().m0;
                if (rleVar != null) {
                    rleVar.f0();
                }
                rle rleVar2 = igaVar2.x;
                if (rleVar2 != null) {
                    rleVar2.f0();
                    igaVar2.x.l0();
                    igaVar2.x = null;
                }
                wf2 wf2Var5 = igaVar2.S;
                if (wf2Var5 != null && wf2Var5.getMessageObject() != null) {
                    hk4.I(igaVar2.S.getMessageObject().K1);
                    File L = hk4.L(igaVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        hk4.I(igaVar2.S.getMessageObject().K1);
                        L = hk4.P(igaVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && igaVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(igaVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        igaVar2.x = new rle();
                        if (igaVar2.W) {
                            d5aVar = d5a.h(igaVar2.S.getMessageObject(), L);
                        } else {
                            d5aVar = null;
                        }
                        igaVar2.X = d5aVar;
                        if (d5aVar != null) {
                            igaVar2.x.A0(Collections.singletonList(d5aVar));
                        }
                        rle rleVar3 = igaVar2.x;
                        rleVar3.N = new c89(igaVar2, (byte) 12);
                        if (igaVar2.a0 != null) {
                            rleVar3.O = new g9a(igaVar2, (byte) 2);
                        }
                        if (igaVar2.W) {
                            rleVar3.z0(igaVar2.T);
                        }
                        igaVar2.x.i0(Uri.fromFile(L), "other");
                        igaVar2.x.g0();
                        sz3 sz3Var = igaVar2.I;
                        if (sz3Var != null) {
                            sz3Var.s = igaVar2.x;
                            sz3Var.a();
                        }
                    }
                    rx1 rx1Var3 = this.a;
                    rx1Var3.showDialog(rx1Var3.Ia);
                    return false;
                }
                ns5 ns5Var2 = igaVar2.y;
                if (ns5Var2 != null) {
                    ggaVar.removeView(ns5Var2);
                    igaVar2.y = null;
                }
                vh7 vh7Var3 = igaVar2.Q;
                if (vh7Var3 != null && vh7Var3.a4()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                vh7 vh7Var4 = igaVar2.Q;
                if (vh7Var4 != null && vh7.E0(vh7Var4.k) != mfe.h(igaVar2.Q.K1).e()) {
                    ns5 ns5Var3 = new ns5(activity, 3);
                    igaVar2.y = ns5Var3;
                    ns5Var3.r(true);
                    if (z2) {
                        long E0 = vh7.E0(igaVar2.Q.k);
                        int i6 = (E0 > j ? 1 : (E0 == j ? 0 : -1));
                        vh7 vh7Var5 = igaVar2.Q;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User b2 = kq7.w1(vh7Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = zfe.k(b2, true);
                            }
                        } else {
                            TLRPC.Chat O0 = kq7.w1(vh7Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        ns5 ns5Var4 = igaVar2.y;
                        if (igaVar2.W) {
                            i4 = 2131743039;
                        } else {
                            i4 = 2131742960;
                        }
                        ns5Var4.v(an.X2(qo6.a0(null, null, i4, str)));
                    } else {
                        ns5 ns5Var5 = igaVar2.y;
                        if (igaVar2.W) {
                            i3 = 2131743040;
                        } else {
                            i3 = 2131742961;
                        }
                        ns5Var5.v(an.X2(qo6.M0(i3, null)));
                    }
                    igaVar2.y.s(12.0f);
                    ns5 ns5Var6 = igaVar2.y;
                    if (!z2 && !igaVar2.S.I) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    ns5Var6.setPadding(an.M(f), 0, 0, 0);
                    boolean z5 = igaVar2.W;
                    ns5 ns5Var7 = igaVar2.y;
                    if (z5) {
                        ns5Var7.q(0.5f, 0.0f);
                        ns5Var = igaVar2.y;
                        ns5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ns5Var7.q(0.0f, an.M(34.0f));
                        ns5Var = igaVar2.y;
                        ns5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ns5Var.x(14.0f);
                    ns5 ns5Var8 = igaVar2.y;
                    ns5Var8.h = ns5.a(ns5Var8.getText(), igaVar2.y.getTextPaint());
                    boolean z6 = igaVar2.W;
                    ns5 ns5Var9 = igaVar2.y;
                    wf2 wf2Var6 = igaVar2.S;
                    if (z6) {
                        ggaVar.addView(ns5Var9, tzg.d((int) ((wf2Var6.getWidth() / an.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((igaVar2.S.getHeight() + igaVar2.O) / an.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        ggaVar.addView(ns5Var9, tzg.d((int) ((wf2Var6.getWidth() / an.p) * 0.6f), 150.0f, 17, ((((igaVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + igaVar2.S.getBoundsLeft()) / an.p) + 1.0f, ((-75.0f) - ((igaVar2.S.getHeight() / an.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    igaVar2.y.y();
                }
                TextView textView = igaVar2.H;
                if (textView != null) {
                    ggaVar.removeView(textView);
                    igaVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                igaVar2.H = textView2;
                textView2.setTextColor(-1);
                igaVar2.H.setTypeface(an.o());
                boolean o = ord.I.o();
                TextView textView3 = igaVar2.H;
                if (o) {
                    textView3.setBackground(ord.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(ord.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                igaVar2.H.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(6.0f));
                m6h.a(igaVar2.H);
                TextView textView4 = igaVar2.H;
                if (z2) {
                    i2 = 2131742965;
                } else {
                    i2 = 2131742962;
                }
                textView4.setText(qo6.M0(i2, null));
                igaVar2.H.setOnClickListener(new dga(igaVar2, (byte) 1));
                ggaVar.addView(igaVar2.H, tzg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (hgaVar = igaVar2.R) != null && hgaVar.getMessageObject() != null && igaVar2.R.getMessageObject().k != null) {
                    igaVar2.R.getMessageObject().k.media_unread = false;
                    igaVar2.R.invalidate();
                }
                rx1 rx1Var32 = this.a;
                rx1Var32.showDialog(rx1Var32.Ia);
                return false;
            }
        }
        return false;
    }

    public final void k(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override
    public final boolean k0(defpackage.wf2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx1.k0(wf2, boolean):boolean");
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        rx1 rx1Var = this.a;
        if (rx1Var.Gc != 0 && wf2Var.getMessageObject() != null && rx1Var.Gc == wf2Var.getMessageObject().i1() && rx1Var.Hc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void k2() {
        rx1 rx1Var = this.a;
        if (rx1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", rx1Var.q6);
            bundle.putInt("start_from", 10);
            rx1Var.presentFragment(new xz6(bundle, rx1Var.t1.getSharedMediaPreloader()));
            return;
        }
        x51.b0(rx1Var).Q(2131624228, 36, an.S2(qo6.H(',', "UnlockSimilarChannelsPremium", rx1Var.getMessagesController().r4.i2.f()), -1, 0, new jw1(this, (byte) 4), null)).j();
    }

    public final void l(TLRPC.User user, boolean z) {
        int i;
        int i2;
        int i3;
        if (user != null) {
            long j = user.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                rx1 rx1Var = this.a;
                TLRPC.User user2 = rx1Var.f;
                if (user2 != null && user2.id == j && rx1Var.k4 == 0 && rx1Var.t1 != null) {
                    i3 = ((e) rx1Var).currentAccount;
                    if (iu0.n0(i3, user.id) != null) {
                        rx1Var.t1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) rx1Var).currentAccount;
                    iu0 n0 = iu0.n0(i, user.id);
                    if (n0 != null) {
                        rx1Var.presentFragment(n0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = rx1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = rx1Var.getParentActivity();
                i2 = ((e) rx1Var).classGuid;
                an.l3(parentActivity, i2);
                rx1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        rx1 rx1Var = this.a;
        if (!rx1Var.l8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) erc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) erc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (rx1Var.getParentActivity() != null) {
                if (rx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        d01 d01Var = new d01(1, (krd) rx1Var.Na, (Context) rx1Var.getParentActivity(), false);
                        d01Var.D();
                        d01Var.R = str;
                        d01Var.S = false;
                        d01Var.T = true;
                        CharSequence[] charSequenceArr = {qo6.M0(2131751690, null)};
                        ij ijVar = new ij(rx1Var, str, (byte) 3);
                        d01Var.O = charSequenceArr;
                        d01Var.N = ijVar;
                        rx1Var.showDialog(d01Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        rx1Var.za(null, tL_inlineButtonTypeUrl.url, true, wf2Var, wf2Var.getMessageObject());
                        try {
                            wf2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
        e(wf2Var, z, false, false);
    }

    @Override
    public final rpd l2() {
        return this.a.D9;
    }

    @Override
    public final void m1(sh7 sh7Var) {
        StaticLayout staticLayout = sh7Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = sh7Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new ro2(sh7Var.O, charSequence, false), 0, spannableString.length(), 33);
            an.g(spannableString);
            x51.b0(this.a).i(qo6.M0(2131751945, null)).j();
        }
    }

    @Override
    public final void m2(wf2 wf2Var) {
        this.a.Wa(wf2Var);
    }

    @Override
    public final void n(wf2 wf2Var) {
        rx1 rx1Var = this.a;
        rx1Var.getNotificationCenter().k(e38.t3, Long.valueOf(rx1Var.q6), wf2Var);
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
        vh7 messageObject;
        c3c V0;
        String str;
        rx1 rx1Var = this.a;
        ns5 ns5Var = rx1Var.T1;
        if (ns5Var != null) {
            ns5Var.f(true);
        }
        if (rx1Var.getParentActivity() != null && (messageObject = wf2Var.getMessageObject()) != null && (V0 = messageObject.V0()) != null && V0.country != null) {
            try {
                str = new Locale("", V0.country).getDisplayCountry(qo6.D0().y);
            } catch (Exception e) {
                mk4.g(e, true);
                str = V0.country;
            }
            ns5 ns5Var2 = new ns5(rx1Var.getParentActivity(), 3);
            ns5Var2.r(true);
            ns5Var2.O = Layout.Alignment.ALIGN_NORMAL;
            ns5Var2.d = -1L;
            ns5Var2.a0 = true;
            ns5Var2.e = true;
            ns5Var2.s(12.0f);
            rx1Var.T1 = ns5Var2;
            ns5Var2.u0 = new xk1(this, ns5Var2, (byte) 23);
            ns5Var2.v(an.X2(qo6.a0(null, null, 2131750771, str)));
            rx1Var.T1.l(rx1Var.P, null);
            rx1Var.q1.addView(rx1Var.T1, tzg.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            rx1Var.q1.post(new us1(this, wf2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        BitmapDrawable bitmapDrawable;
        int i6;
        int i7;
        int i8;
        String str2;
        qe0 qe0Var;
        int i9;
        int i10;
        we0 we0Var;
        iu1 iu1Var;
        hu1 hu1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(yg2.K(chat, false));
        rx1 rx1Var = this.a;
        if (!isEmpty && rx1Var.e != null && (((iu1Var = rx1Var.h1) == null || iu1Var.getVisibility() != 0) && ((hu1Var = rx1Var.X) == null || hu1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = rx1Var.e;
        if (chat2 != null && ((rx1Var.w4 == 0 || rx1Var.B4) && (!yg2.T(chat2) || rx1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = rx1Var.e;
        if (chat3 != null && chat3.id == chat.id && !rx1Var.u8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        we0[] we0VarArr = new we0[i3 + 1 + i + i2];
        we0VarArr[0] = we0.d;
        if (i3 != 0) {
            if (chat.broadcast) {
                we0Var = we0.e;
            } else {
                we0Var = we0.f;
            }
            we0VarArr[1] = we0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            we0VarArr[i4] = we0.n;
            i4++;
        }
        if (i2 != 0) {
            we0VarArr[i4] = we0.r;
        }
        TLRPC.ChatFull P0 = rx1Var.getMessagesController().P0(chat.id);
        if (P0 == null) {
            i5 = ((e) rx1Var).classGuid;
            oz5 m = oz5.m(mfe.w0, 0, chat);
            oz5 m2 = oz5.m(mfe.w0, 1, chat);
            if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
                str = "b";
            } else {
                str = null;
            }
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            if (chatPhoto != null) {
                bitmapDrawable = chatPhoto.strippedBitmap;
            } else {
                bitmapDrawable = null;
            }
            i6 = i3;
            i7 = i;
            i8 = i2;
            str2 = null;
            qe0Var = new qe0(m, m2, null, str, null, null, bitmapDrawable, chat, we0VarArr, new se0(i5, e38.V, chat));
        } else {
            qe0Var = qe0.a(chat, P0, we0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (mq4.h(qe0Var)) {
            mq4.p().H((ViewGroup) rx1Var.fragmentView, rx1Var.Na, qe0Var, new dg(this, chat, wf2Var, (byte) 16));
            return true;
        }
        y66 K = y66.K(rx1Var, wf2Var);
        K.b(2131232281, qo6.M0(2131747351, str2), new mw1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232103;
            i10 = 2131747376;
        } else {
            i9 = 2131232128;
            i10 = 2131747364;
        }
        K.l(i9, qo6.M0(i10, str2), new dr1(this, wf2Var, chat, (byte) 5), i6);
        K.l(2131232237, qo6.M0(2131748248, str2), new mw1(this, chat, (byte) 2), i7);
        K.l(2131232369, qo6.M0(2131753712, str2), new mw1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -an.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void p0(defpackage.wf2 r25, float r26, float r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx1.p0(wf2, float, float, boolean):void");
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        int i4;
        TLRPC.Document document3;
        int i5;
        int i6;
        int i7;
        long j;
        long j2;
        long j3;
        int i8;
        boolean z;
        boolean z2;
        int i9;
        krd krdVar;
        krd krdVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        vh7 messageObject = wf2Var.getMessageObject();
        TLRPC.MessageMedia q1 = vh7.q1(messageObject);
        if (messageMedia != null && messageObject != null && (q1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                v1(wf2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            rx1 rx1Var = this.a;
            if (geoPoint != null) {
                if (an.L1(rx1Var)) {
                    xp6 xp6Var = new xp6(3);
                    krdVar2 = ((e) rx1Var).resourceProvider;
                    xp6Var.setResourceProvider(krdVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = rx1Var.getMessagesController().C1(rx1Var.a());
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = messageMedia.geo;
                    String str = messageMedia.address;
                    if (str == null) {
                        if (pollAnswer != null && (tL_textWithEntities = pollAnswer.text) != null) {
                            str = tL_textWithEntities.text;
                        } else {
                            str = "";
                        }
                    }
                    tL_messageMediaGeo.address = str;
                    tL_message.media = tL_messageMediaGeo;
                    xp6Var.Y0 = false;
                    xp6Var.O0(new vh7(mfe.w0, tL_message, false, false));
                    rx1Var.presentFragment(xp6Var);
                }
            } else if (vh7.X2(messageMedia.document)) {
                h13.e().m(rx1Var.getParentActivity());
                h13.e().l(new zw1(this, tL_messageMediaPoll, pollAnswer, wf2Var));
                h13 e = h13.e();
                TLRPC.Document document4 = messageMedia.document;
                if (vh7.R2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                vh7 messageObject2 = wf2Var.getMessageObject();
                krdVar = ((e) rx1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, krdVar, 200);
            } else if (vh7.V3(messageMedia.document)) {
                vh7 vh7Var = MediaController.x().y0;
                if (MediaController.x().H(messageObject) && vh7Var != null) {
                    boolean z3 = vh7Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.x().G()) {
                            MediaController.x().Q(vh7Var);
                            return;
                        } else {
                            MediaController.x().P(vh7Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message V5 = rx1.V5(message);
                V5.media = messageMedia;
                V5.attachPath = ey8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) rx1Var).currentAccount;
                vh7 vh7Var2 = new vh7(i8, V5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                vh7Var2.m0 = z;
                arrayList.add(vh7Var2);
                if (MediaController.x().H(messageObject)) {
                    MediaController.x().l(false, true, false, false);
                }
                MediaController.x().m0(arrayList, vh7Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !vh7.W4(document5)) {
                    i6 = ((e) rx1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    ll4 ll4Var = new ll4(i6, messageObject, document6, ey8.c(i, messageObject.k));
                    if (ll4Var.g) {
                        hk4.I(i6).g(document6);
                        ll4Var.a();
                        wf2Var.W();
                        return;
                    } else if (!ll4Var.f) {
                        hk4.I(i6).a0(document6, messageObject, 2, 0);
                        ll4Var.a();
                        wf2Var.W();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message V52 = rx1.V5(message2);
                        V52.media = messageMedia;
                        V52.attachPath = ey8.c(i, message2);
                        i7 = ((e) rx1Var).currentAccount;
                        vh7 vh7Var3 = new vh7(i7, V52, false, true);
                        if (vh7.y(messageMedia.document)) {
                            PhotoViewer.s0().U1(null, rx1Var, rx1Var.Na);
                            PhotoViewer s0 = PhotoViewer.s0();
                            if (vh7Var3.D != 0) {
                                j = rx1Var.q6;
                                j2 = rx1Var.i7;
                                j3 = rx1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            s0.m1(vh7Var3, rx1Var, j, j2, j3, rx1Var.pb);
                            return;
                        }
                        try {
                            an.v2(vh7Var3, rx1Var.getParentActivity(), rx1Var.Na, false);
                            return;
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                            rx1Var.L4(vh7Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || vh7.W4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message V53 = rx1.V5(message3);
                    V53.media = messageMedia3;
                    V53.attachPath = ey8.c(-2, message3);
                    i5 = ((e) rx1Var).currentAccount;
                    arrayList3.add(new vh7(i5, V53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || vh7.W4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message V54 = rx1.V5(message3);
                    V54.media = messageMedia2;
                    V54.attachPath = ey8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    V54.message = pollResults2.solution;
                    V54.entities = pollResults2.solution_entities;
                    i4 = ((e) rx1Var).currentAccount;
                    arrayList3.add(new vh7(i4, V54, false, true));
                    arrayList2.add(-3);
                }
                fxd.b(tL_messageMediaPoll.poll, rx1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || vh7.W4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message V55 = rx1.V5(message3);
                        V55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        V55.message = tL_textWithEntities2.text;
                        V55.entities = tL_textWithEntities2.entities;
                        V55.attachPath = ey8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) rx1Var).currentAccount;
                        arrayList3.add(new vh7(i3, V55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.s0().U1(null, rx1Var, rx1Var.Na);
                    PhotoViewer.s0().o1(arrayList3, i10, rx1Var.a(), 0L, 0L, rx1Var.qb);
                }
            }
        }
    }

    @Override
    public final void q0() {
        wf2 wf2Var;
        vh7 messageObject;
        fo l;
        rx1 rx1Var = this.a;
        if (!rx1Var.E3 && !pxa.u0 && rx1Var.E0 != null && rx1Var.getParentActivity() != null && rx1Var.fragmentView != null) {
            ns5 ns5Var = rx1Var.M2;
            if (ns5Var != null) {
                if (ns5Var.c0) {
                    return;
                }
            } else {
                int indexOfChild = rx1Var.q1.indexOfChild(rx1Var.Y);
                if (indexOfChild != -1) {
                    ns5 D4 = rx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    rx1Var.M2 = D4;
                    D4.d = 10000L;
                    D4.n(rx1Var.getParentActivity().getResources().getDrawable(2131232827).mutate());
                    rx1Var.M2.v(qo6.M0(2131753716, null));
                } else {
                    return;
                }
            }
            int childCount = rx1Var.E0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = rx1Var.E0.getChildAt(i);
                if ((childAt instanceof wf2) && (messageObject = (wf2Var = (wf2) childAt).getMessageObject()) != null && vh7.X4(messageObject.k) && (l = wf2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !rx1Var.M2.c0) {
                    ImageReceiver photoImage = wf2Var.getPhotoImage();
                    float F7 = rx1Var.F7(wf2Var, photoImage.P0);
                    float f = photoImage.R0;
                    View view = (View) wf2Var.getParent();
                    float F72 = rx1Var.F7(wf2Var, -wf2Var.getTop());
                    if (F7 <= an.M(80.0f)) {
                        continue;
                    } else if ((F7 + f) - F72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        rx1Var.pc = wf2Var;
                        ns5 ns5Var2 = rx1Var.M2;
                        ns5Var2.u0 = new bq1(rx1Var, (byte) 11);
                        ns5Var2.z(rx1Var.E7(wf2Var, wf2Var.getNoSoundIconCenterX()), F7, true);
                        pxa.E(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void r() {
        this.a.Tc();
    }

    @Override
    public final boolean r0(defpackage.wf2 r41, org.telegram.tgnet.TLRPC.PollAnswer r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bx1.r0(wf2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.User user;
        String M0;
        int i4;
        TLRPC.User user2;
        int i5;
        TLRPC.WebPage webPage2;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        final boolean z;
        vh7 messageObject = wf2Var.getMessageObject();
        boolean z2 = false;
        uw1 uw1Var = null;
        uw1 uw1Var2 = null;
        File file = null;
        uw1 uw1Var3 = null;
        uw1 uw1Var4 = null;
        if (i == 19) {
            f31 f31Var = this.a.Kc;
            if (f31Var != null) {
                f31Var.a(true);
            }
            rx1 rx1Var = this.a;
            if (wf2Var.getMessageObject() != null) {
                uw1Var2 = new uw1(this, wf2Var, (byte) 2);
            }
            rx1Var.Kc = uw1Var2;
            rx1 rx1Var2 = this.a;
            final f31 f31Var2 = rx1Var2.Kc;
            final Activity parentActivity = rx1Var2.getParentActivity();
            final krd resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            f31Var2.d();
            f31Var2.b = new pp0(atomicBoolean, (byte) 0);
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia3;
                tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                tL_messageMediaGiveaway.flags = tL_messageMediaGiveawayResults.flags;
            } else {
                tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia3;
            }
            final TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
            final String b = tp0.b(messageObject);
            TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(-messageObject.d1()));
            if (O0 != null && yg2.V(O0)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            jq0.e(messageObject, new qhe(atomicBoolean, f31Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final f31 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final krd g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override
                public final void a(Object obj) {
                    TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                    if (!this.a.get()) {
                        this.b.b();
                        boolean z3 = payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo;
                        boolean z4 = this.c;
                        String str = this.d;
                        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                        Activity activity = this.f;
                        krd krdVar = this.g;
                        if (z3) {
                            tp0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, krdVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            tp0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, krdVar);
                        }
                    }
                }
            }, new jp0(atomicBoolean, f31Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = a41.a;
            org.telegram.messenger.a.q();
            g31.u(this.a.getParentActivity(), a41.g);
        } else if (i == 84) {
            this.a.Va(wf2Var);
        } else if (i == 80) {
            rx1 rx1Var3 = this.a;
            po poVar = sz8.K1;
            if (rx1Var3.getParentActivity() != null) {
                rx1Var3.showDialog(new sz8(rx1Var3.getContext(), rx1Var3.getCurrentAccount(), messageObject, rx1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                r22 r22Var = this.a.g4;
                if (r22Var != null) {
                    String str = webPage2.url;
                    wi4 wi4Var = r22Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(wi4Var.a) || uptimeMillis - wi4Var.b >= 1000) {
                        wi4Var.a = str;
                        wi4Var.b = uptimeMillis;
                        r22Var.a(messageObject, "open_iv", null, null, false);
                    }
                }
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                    this.a.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = kq7.w1(i5).b2(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            rx1 rx1Var4 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (user2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                rx1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File j1 = an.j1();
                    j1.mkdirs();
                    file = new File(j1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                rx1Var4.showDialog(new io8(rx1Var4, null, user2, null, file, wn8.i(str2, false), str4, str5, rx1Var4.Na));
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new rx1(qz6.j(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = kq7.w1(i4).b2(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    M0 = messageObject.a2.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = ayb.k(new StringBuilder("+"), user.phone, wn8.g());
                } else {
                    String str6 = vh7.r1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = wn8.g().f(str6);
                    } else {
                        M0 = qo6.M0(2131747397, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new ty2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.C4()) {
                this.a.ja(messageObject, false, false);
                if (messageObject.T0 != null) {
                    f31 f31Var3 = this.a.Kc;
                    if (f31Var3 != null) {
                        f31Var3.a(true);
                    }
                    rx1 rx1Var5 = this.a;
                    if (wf2Var.getMessageObject() != null) {
                        uw1Var3 = new uw1(this, wf2Var, (byte) 4);
                    }
                    rx1Var5.Kc = uw1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    rx1 rx1Var6 = this.a;
                    g31.t(parentActivity2, parse, true, false, false, rx1Var6.Kc, null, false, rx1Var6.getMessagesController().r4.R2.f, false, false);
                    return;
                }
                return;
            }
            TLRPC.WebPage d2 = messageObject.d2();
            if (d2 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
                d2 = messageMedia2.webpage;
            }
            TLRPC.WebPage webPage3 = d2;
            if (webPage3 != null) {
                if (webPage3.attributes != null) {
                    for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                        if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                            storyItem.dialogId = dm3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.i1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, vpb.a(this.a.E0));
                            return;
                        }
                    }
                }
                if (!this.a.Ea(webPage3.url, wf2Var, null, messageObject.i1(), 2)) {
                    f31 f31Var4 = this.a.Kc;
                    if (f31Var4 != null) {
                        f31Var4.a(true);
                    }
                    rx1 rx1Var7 = this.a;
                    if (wf2Var.getMessageObject() != null) {
                        uw1Var4 = new uw1(this, wf2Var, (byte) 5);
                    }
                    rx1Var7.Kc = uw1Var4;
                    g31.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Kc, null, false, true, false, false);
                }
            }
        } else {
            if (i == 24) {
                z2 = true;
            }
            TLRPC.Message message2 = messageObject.k;
            if (message2 != null && (messageMedia = message2.media) != null) {
                webPage = messageMedia.webpage;
            } else {
                webPage = null;
            }
            if (webPage != null && webPage.url != null) {
                Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(webPage.url);
                f31 f31Var5 = this.a.Kc;
                if (f31Var5 != null) {
                    f31Var5.a(true);
                }
                rx1 rx1Var8 = this.a;
                if (wf2Var.getMessageObject() != null) {
                    uw1Var = new uw1(this, wf2Var, (byte) 3);
                }
                rx1Var8.Kc = uw1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (q57.e0(i2).r0(group) == null) {
                        this.a.Kc.d();
                        ?? tLMethod = new TLMethod();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tLMethod.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.Kc.b = new bf(this, ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new pb1((byte) 1, this, z2)), (byte) 22);
                        return;
                    }
                }
                g31.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.Kc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
        e(wf2Var, z, false, z2);
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
        Bundle j2 = qz6.j(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(j2, eVar, wf2Var.getMessageObject(), null)) {
            eVar.presentFragment(new rx1(j2));
        }
    }

    @Override
    public final String u(long j) {
        TLRPC.Peer peer;
        String D0;
        rx1 rx1Var = this.a;
        if (!zfe.w(rx1Var.f)) {
            TLRPC.Chat chat = rx1Var.e;
            if (chat != null && !yg2.V(chat) && (D0 = rx1Var.getMessagesController().D0(rx1Var.e.id, j)) != null) {
                return D0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = rx1Var.v4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return qo6.M0(2131743471, null);
            }
        }
        return null;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        int i;
        vh7 messageObject;
        TLRPC.Message message;
        if (wf2Var != null) {
            rx1 rx1Var = this.a;
            if (rx1Var.getParentActivity() != null) {
                i = ((e) rx1Var).currentAccount;
                if (kq7.w1(i).K4() && (messageObject = wf2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.M2 || message.translatedRichMessage == null) {
                        return messageObject.u(rx1Var.e);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            rx1 rx1Var = this.a;
            i24.E0(rx1Var, vh7Var, rx1Var.pb, str2, str3, str4, str, i, i2, -1, rx1Var.g8());
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override
    public final int v0() {
        rx1 rx1Var = this.a;
        pt1 pt1Var = rx1Var.E0;
        if (pt1Var == null) {
            return 0;
        }
        return (pt1Var.getMeasuredHeight() - rx1Var.E0.getPaddingBottom()) - ((int) rx1Var.Y9);
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        xw1 xw1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && g31.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        rx1 rx1Var = this.a;
        r22 r22Var = rx1Var.g4;
        if (r22Var != null) {
            r22Var.b(wf2Var.getMessageObject(), str);
        }
        f31 f31Var = rx1Var.Kc;
        if (f31Var != null) {
            f31Var.a(true);
        }
        if (wf2Var.getMessageObject() == null) {
            xw1Var = null;
        } else {
            xw1Var = new xw1(this, wf2Var);
        }
        rx1Var.Kc = xw1Var;
        if (!z2 && !g31.g(parse, false, null)) {
            dl.o0(rx1Var, str, true, true, true, !z2, rx1Var.Kc, webPage, rx1Var.Na);
        } else {
            g31.t(rx1Var.getParentActivity(), parse, true, true, false, rx1Var.Kc, null, false, true, false, false);
        }
    }

    @Override
    public final void w(wf2 wf2Var, float f, float f2) {
        rx1 rx1Var = this.a;
        rx1Var.f6(wf2Var, false, false, f, f2, true, false, false);
        rx1Var.E0.getClass();
        rx1Var.Vc(RecyclerView.U(wf2Var));
    }

    @Override
    public final void w1(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final boolean x1() {
        rx1 rx1Var = this.a;
        if (rx1Var.q1.getKeyboardHeight() + rx1Var.Xa >= an.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y0(long j) {
        TLRPC.ChatFull P0;
        rx1 rx1Var = this.a;
        TLRPC.Chat chat = rx1Var.e;
        if (chat == null || yg2.V(chat)) {
            return false;
        }
        kq7 messagesController = rx1Var.getMessagesController();
        long j2 = rx1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        fv6 fv6Var = (fv6) messagesController.v1.f(j2);
        if (fv6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) fv6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = ct0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            rx1 rx1Var = this.a;
            if (b == 1) {
                long n = dm3.n(message.from_id);
                pw1 pw1Var = new pw1(this, message, (byte) 0);
                Pattern pattern = dl.a;
                Activity parentActivity = rx1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = qo6.M0(2131743836, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = an.X2(qo6.a0(null, null, 2131743835, kq7.w1(mfe.w0).E1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                qsd.X(editText, ord.A6, null);
                editText.setHint(qo6.M0(2131743834, null));
                qsd.D(editText, ord.B6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(ord.R(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new uk(parentActivity)});
                if (qo6.a0) {
                    i3 = an.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = an.M(8.0f);
                if (qo6.a0) {
                    M = 0;
                } else {
                    M = an.M(24.0f);
                }
                editText.setPadding(i3, M2, M, an.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(qo6.M0(2131751527, null), new n(pw1Var, editText, (byte) 4));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                dfVar.R = new rg(editText, (byte) 0);
                frameLayout.addView(editText, tzg.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                an.i3(new b1(editText, (byte) 15), 100L);
                rx1Var.showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) rx1Var).currentAccount;
                    boolean A = yg2.A(i, rx1Var.e, 24);
                    if (A) {
                        i2 = ((e) rx1Var).currentAccount;
                        yg2.A(i2, rx1Var.e, 5);
                    }
                    fi fiVar = new fi(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    rx1Var.z5(fiVar, hl.m(starsAmount), !A);
                }
            } else if (b == 3) {
                rx1Var.f6(wf2Var, true, false, wf2Var.getLastTouchX(), wf2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                rx1Var.k2.k(messageObject.f2(), true);
            }
        }
    }
}
