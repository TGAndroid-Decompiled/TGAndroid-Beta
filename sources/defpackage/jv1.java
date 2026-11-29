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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_phone;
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
public final class jv1 implements vc2 {
    public final zv1 a;

    public jv1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override
    public final void A(bd2 bd2Var) {
        s67 messageObject;
        if (bd2Var != null && (messageObject = bd2Var.getMessageObject()) != null && messageObject.k != null) {
            int e1 = messageObject.e1();
            zv1 zv1Var = this.a;
            if (zv1Var.oc != e1 || zv1Var.pc != 7) {
                TLRPC.InputPeer k1 = zv1Var.getMessagesController().k1(s67.B0(messageObject.k));
                TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
                getrichmessage.peer = k1;
                getrichmessage.id = e1;
                l11 l11Var = zv1Var.sc;
                if (l11Var != null) {
                    l11Var.a(true);
                    zv1Var.sc = null;
                }
                dr1 dr1Var = new dr1(zv1Var, e1, bd2Var, (byte) 2);
                dr1Var.b = new vj1(zv1Var, r3, (byte) 15);
                zv1Var.sc = dr1Var;
                dr1Var.d();
                int[] iArr = {zv1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new lc((byte) 0), new pn1(zv1Var, dr1Var, iArr, bd2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final void A0(bd2 bd2Var, boolean z) {
        f(bd2Var, z, true, false);
    }

    @Override
    public final boolean A1(hn hnVar) {
        TLRPC.InputStickerSet i1;
        int i;
        zv1 zv1Var = this.a;
        if (!zv1Var.getMessagesController().N3() && hnVar != null && !hnVar.standard) {
            long documentId = hnVar.getDocumentId();
            TLRPC.Document document = hnVar.document;
            if (document == null) {
                i = ((e) zv1Var).currentAccount;
                document = wm.e(i, documentId);
            }
            if (document != null && (i1 = s67.i1(document)) != null) {
                iu6.d0(aec.t0).n0(i1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(i1);
                qz3 qz3Var = new qz3(zv1Var, zv1Var.getParentActivity(), zv1Var.Ca, arrayList);
                iz3 iz3Var = qz3Var.p1;
                iz3Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(iz3Var);
                iz3Var.w = imageReceiver;
                if (iz3Var.d) {
                    imageReceiver.I();
                }
                iz3Var.x = true;
                iz3Var.y.e(true, 1.0f);
                iz3Var.w.Z(ep5.b(document), "140_140", ep5.c(ad4.w(document.thumbs, 90, false, null, false), document), "140_140", sq3.d(document.thumbs, brb.m6, 0.2f, true), 0L, null, null, 0);
                iz3Var.w.m0(7);
                ImageReceiver imageReceiver2 = iz3Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = iz3Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(iz3Var);
                boolean Y7 = zv1Var.Y7();
                qz3Var.i0 = Y7;
                qz3Var.n = Y7;
                zv1Var.showDialog(qz3Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void C0(defpackage.bd2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.C0(bd2):void");
    }

    @Override
    public final boolean E(defpackage.bd2 r38, org.telegram.tgnet.TLRPC.TodoItem r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.E(bd2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (bd2Var != null && document != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.getParentLayout() != null && W1(bd2Var)) {
                boolean J3 = s67.J3(document);
                bd2Var.setScrimBlockBounds(rectF);
                bw5 I = bw5.I(zv1Var, bd2Var);
                if (J3) {
                    i = 2131745607;
                } else {
                    i = 2131745627;
                }
                I.b(2131232120, nd6.M0(i, null), new oo1(this, bd2Var, document, (byte) 6), false);
                I.p = new uu1(bd2Var, rectF, (byte) 0);
                I.a0();
            }
        }
    }

    @Override
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
        qm5 qm5Var;
        int i;
        long j;
        int i2;
        qm5 qm5Var2;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() != null && tLObject != null) {
            qm5Var = ((e) zv1Var).parentLayout;
            if (qm5Var != null) {
                qm5Var2 = ((e) zv1Var).parentLayout;
                if (((ActionBarLayout) qm5Var2).w()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 2, zv1Var.getResourceProvider(), zv1Var.getParentActivity());
                asb.h(brb.G8, zv1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                a8 a8Var = new a8(zv1Var.getParentActivity(), false, false);
                a8Var.j(nd6.M0(2131747506, null), 2131232094, null);
                a8Var.setMinimumWidth(160);
                a8Var.setOnClickListener(new l81(this, (byte) 10));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(zv1Var.getParentActivity(), false, false);
                a8Var2.j(nd6.M0(2131746357, null), 2131232050, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, bd2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                zv1 zv1Var2 = new zv1(bundle);
                zv1Var2.ha = true;
                zv1Var.presentFragmentAsPreviewWithMenu(zv1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                zv1Var.p5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (de2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) zv1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) zv1Var).currentAccount;
                kb4 kb4Var = new kb4(j2, j, 0, "open_channel", null, "channel_rec", null, hb4.g(i2), Utilities.b.nextLong());
                String i3 = hb4.i(i);
                if (i3 != null) {
                    hb4.e.postRunnable(new ab4(i3, kb4Var, (byte) 0));
                }
            }
            zv1Var.presentFragment(new zv1(bundle));
        }
    }

    @Override
    public final void G(bd2 bd2Var) {
        s67 messageObject = bd2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.f6(true);
        zv1 zv1Var = this.a;
        zv1Var.getMessagesStorage().Z1(s67.B0(messageObject.k), messageObject.k);
        zv1Var.getMessagesController().j4.g(messageObject, true, false);
        f(bd2Var, true, false, true);
    }

    @Override
    public final boolean G0(bd2 bd2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean l3 = s67.l3(bd2Var.getMessageObject().k);
        zv1 zv1Var = this.a;
        if (l3) {
            TLRPC.Message message = bd2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = fh3.n(peer2);
            d41 b0 = d41.b0(zv1Var);
            i2 = ((e) zv1Var).currentAccount;
            b0.Q(2131624113, 36, hm.S2(nd6.a0(null, null, 2131743708, fh3.k(i2, n)))).k(true);
            return false;
        } else if (!bd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = bd2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = fh3.n(peer);
            d41 b02 = d41.b0(zv1Var);
            i = ((e) zv1Var).currentAccount;
            b02.Q(2131624113, 36, hm.S2(nd6.a0(null, null, 2131743709, fh3.k(i, n2)))).k(true);
            return false;
        } else if (!zv1Var.getUserConfig().p()) {
            d41.b0(zv1Var).Q(2131624211, 36, hm.N2(nd6.M0(2131743685, null), -1, 2, new su1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = de2.M(zv1Var.e, zv1Var.r8, true);
            final jaa sendMessagesHelper = zv1Var.getSendMessagesHelper();
            final s67 messageObject = bd2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(s67.B0(messageObject.k)), Integer.valueOf(messageObject.e1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
            tL_messages_toggleTodoCompleted.msg_id = messageObject.e1();
            tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().k1(s67.B0(messageObject.k));
            if (z) {
                tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    jaa jaaVar = jaa.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final nh7 messagesStorage = jaaVar.getMessagesStorage();
                        s67 s67Var = messageObject;
                        final long B0 = s67.B0(s67Var.k);
                        final int e1 = s67Var.e1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        aq3 aq3Var = messagesStorage.a;
                        final long j = M;
                        aq3Var.c(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.tg7.run():void");
                            }
                        });
                        jaaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    }
                    hm.c3(new w74(jaaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void G1(bd2 bd2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull O0;
        TLRPC.User currentUser = bd2Var.getCurrentUser();
        zv1 zv1Var = this.a;
        if (hm.C1(zv1Var.getParentActivity()) && (chat = zv1Var.e) != null && currentUser != null && !de2.V(chat)) {
            ye7 messagesController = zv1Var.getMessagesController();
            long j = zv1Var.e.id;
            long j2 = currentUser.id;
            zj6 zj6Var = (zj6) messagesController.q1.f(j);
            if (zj6Var == null && (O0 = messagesController.O0(j)) != null && O0.participants != null) {
                for (int i = 0; i < O0.participants.participants.size(); i++) {
                    chatParticipant = O0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) zj6Var.f(j2);
            e(bd2Var, chatParticipant);
        }
    }

    @Override
    public final void H(defpackage.bd2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.H(bd2, int, float, float, boolean):void");
    }

    @Override
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        zv1 zv1Var = this.a;
        if (!zv1Var.b8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (zv1Var.getParentActivity() != null) {
                if (zv1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    ns1 ns1Var = zv1Var.a0;
                    s67 messageObject = bd2Var.getMessageObject();
                    s67 messageObject2 = bd2Var.getMessageObject();
                    cr1 cr1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    l11 l11Var = zv1Var.sc;
                    if (l11Var != null) {
                        l11Var.a(true);
                        zv1Var.sc = null;
                    }
                    if (str != null && bd2Var.getMessageObject() != null) {
                        cr1Var = new cr1(zv1Var, bd2Var.getMessageObject().e1(), str, bd2Var, (byte) 1);
                        zv1Var.sc = cr1Var;
                    } else {
                        zv1Var.sc = null;
                    }
                    ns1Var.v0(keyboardButtonProto, messageObject, messageObject2, cr1Var);
                }
            }
        }
    }

    @Override
    public final void I1(bd2 bd2Var) {
        s67 messageObject = bd2Var.getMessageObject();
        zv1 zv1Var = this.a;
        zv1Var.v5 = messageObject;
        zv1Var.D7();
    }

    @Override
    public final void J0(bd2 bd2Var) {
        int i;
        int i2;
        zr1 zr1Var;
        s67 primaryMessageObject = bd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            zv1 zv1Var = this.a;
            wr1 wr1Var = zv1Var.A0;
            if (wr1Var != null && (zr1Var = zv1Var.C0) != null && zr1Var.y < 0) {
                for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = zv1Var.A0.getChildAt(childCount);
                    zv1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (childAt instanceof bd2) {
                            if (((bd2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = zv1Var.i7(childAt);
                                break;
                            }
                        } else if (childAt instanceof dm1) {
                            i2 = zv1Var.i7(childAt);
                            break;
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            zv1Var.ad(primaryMessageObject, false);
            ei5 ei5Var = zv1Var.P1;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            if (i >= 0 && bd2Var.getCurrentMessagesGroup() == null) {
                zv1Var.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final og8 J1() {
        return this.a.Ua;
    }

    @Override
    public final boolean K() {
        SparseArray[] sparseArrayArr = this.a.o6;
        if (sparseArrayArr[1].size() + sparseArrayArr[0].size() <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void K0(bd2 bd2Var, float f, float f2) {
        this.a.Y5(bd2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void K1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ql2(str2, str, false), 0, spannableString.length(), 33);
        hm.g(spannableString);
        d41.b0(this.a).i(nd6.M0(2131751955, null)).j();
    }

    @Override
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
        r02 r02Var;
        String str;
        zv1 zv1Var = this.a;
        if (!z && (r02Var = zv1Var.c4) != null) {
            s67 messageObject = bd2Var.getMessageObject();
            if (characterStyle instanceof lbc) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof qp4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            r02Var.b(messageObject, str);
        }
        zv1Var.m6(characterStyle, z, bd2Var.getMessageObject(), bd2Var);
    }

    @Override
    public final boolean L1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.L1(long):boolean");
    }

    @Override
    public final boolean M() {
        zv1 zv1Var = this.a;
        if (!nec.B(zv1Var.f) && !nec.D(zv1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final String M0(bd2 bd2Var) {
        zv1 zv1Var;
        int i;
        if (bd2Var.getMessageObject() != null && (i = (zv1Var = this.a).oc) != 0 && i == bd2Var.getMessageObject().e1() && zv1Var.pc == 3) {
            return zv1Var.rc;
        }
        return null;
    }

    @Override
    public final void M1(bd2 bd2Var, z58 z58Var) {
        TLRPC.Message message;
        if (bd2Var == null) {
            z58Var.run();
            return;
        }
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.n4() || messageObject.Y2()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        z58Var.run();
    }

    @Override
    public final int N() {
        return this.a.g4;
    }

    @Override
    public final void N0(bd2 bd2Var) {
        float f;
        if (bd2Var.getMessageObject().y3()) {
            Q0();
            return;
        }
        zv1 zv1Var = this.a;
        if (!zv1Var.A3 && zv1Var.A0 != null && zv1Var.getParentActivity() != null && zv1Var.fragmentView != null) {
            if (zv1Var.J2 == null) {
                int indexOfChild = zv1Var.m1.indexOfChild(zv1Var.U);
                if (indexOfChild != -1) {
                    ei5 x4 = zv1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    zv1Var.J2 = x4;
                    x4.u(nd6.M0(2131749051, null));
                } else {
                    return;
                }
            }
            s67 messageObject = bd2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = bd2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (bd2Var.getMeasuredHeight() - Math.max(0, bd2Var.getBottom() - ((View) bd2Var.getParent()).getMeasuredHeight())) - hm.L(50.0f);
                } else {
                    float L = hm.L(22.0f);
                    if (!messageObject.O3() && bd2Var.w9 && bd2Var.h9 != null) {
                        f = hm.L(20.0f) + L;
                    } else {
                        f = L;
                    }
                }
                if (zv1Var.x7(bd2Var, f) > hm.L(80.0f)) {
                    zv1Var.J2.x(zv1Var.w7(bd2Var, bd2Var.getForwardNameCenterX()), zv1Var.x7(bd2Var, f) - hm.L(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void N1(bd2 bd2Var) {
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.X5();
            messageObject.M1 = true;
            bd2Var.J1();
            bd2Var.requestLayout();
            this.a.D0.M(messageObject, false, false);
        }
    }

    @Override
    public final void O(bd2 bd2Var) {
        s67 primaryMessageObject = bd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ad(primaryMessageObject, false);
    }

    @Override
    public final int P(bd2 bd2Var) {
        jj8 jj8Var;
        zv1 zv1Var = this.a;
        if (zv1Var.vd.f && (jj8Var = zv1Var.Bd) != null && jj8Var.n == bd2Var && jj8Var.a.getWidth() > 0) {
            return zv1Var.Bd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        s67 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (bd2Var != null && pageBlock != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.getParentActivity() != null && (messageObject = bd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    vm9 vm9Var = (vm9) arrayList2.get(i);
                    if (vm9Var instanceof in9) {
                        arrayList.add(((in9) vm9Var).r0);
                    } else if (vm9Var instanceof un9) {
                        arrayList.add(((un9) vm9Var).r0);
                    } else if (vm9Var instanceof an9) {
                        ArrayList arrayList3 = ((an9) vm9Var).Y;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((pm9) obj).b);
                        }
                    } else if (vm9Var instanceof mn9) {
                        ArrayList arrayList4 = ((mn9) vm9Var).Y;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((pm9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, zv1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new qu1(zv1Var, arrayList), null, 0L, 0L, 0L, true, new pu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final void Q(bd2 bd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() != null) {
            if (zv1Var.va == null) {
                y39 y39Var = new y39(zv1Var.getParentActivity());
                zv1Var.va = y39Var;
                zv1Var.m1.addView(y39Var, dve.e(-1, -1, 48));
            }
            y39 y39Var2 = zv1Var.va;
            HashMap hashMap = y39Var2.a;
            ArrayList arrayList = y39Var2.c;
            arrayList.clear();
            int i = y39Var2.d;
            aec h = aec.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = iu6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && ye7.t1(i).Y1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ye7.t1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !fh3.B(j3)) {
                        if (fh3.D(dialog.id)) {
                            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(dialog.id));
                            if (Y1 != null && !nec.v(Y1) && !nec.z(Y1) && !nec.C(Y1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-dialog.id));
                            if (N0 != null && !N0.forum && !de2.r0(N0) && ((!N0.gigagroup || de2.N(N0)) && (!de2.T(N0) || N0.creator || (((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages) || N0.megagroup)))) {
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
            String b = y39.b(bd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && fh3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                x39 x39Var = new x39(y39Var2, bd2Var, arrayList5, new d29(y39Var2, b, (byte) 6));
                x39Var.setBounds(0, 0, y39Var2.getMeasuredWidth(), y39Var2.getMeasuredHeight());
                x39Var.setCallback(y39Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, x39Var);
                }
            }
        }
    }

    @Override
    public final void Q0() {
        zv1 zv1Var = this.a;
        zv1Var.i6();
        UndoView undoView = zv1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, zv1Var.l6, null);
    }

    @Override
    public final boolean R1(s67 s67Var) {
        return !this.a.s.containsKey(s67Var);
    }

    @Override
    public final iw1 S() {
        return this.a.Ic;
    }

    @Override
    public final void T(s67 s67Var) {
        this.a.s.put(s67Var, Boolean.TRUE);
    }

    @Override
    public final void T0(bd2 bd2Var) {
        zv1 zv1Var = this.a;
        if (!zv1Var.getMessagesController().h5()) {
            ie ieVar = new ie(3, null, zv1Var.getParentActivity());
            ieVar.q(200L);
            zv1Var.getMessagesController().S0(new gu(this, ieVar, bd2Var, (byte) 10));
            return;
        }
        if (bd2Var.getMessageObject() != null) {
            bd2Var.getMessageObject().t2 = Boolean.FALSE;
        }
        bd2Var.K3();
    }

    @Override
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        s67 messageObject;
        if (chat == null) {
            return;
        }
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        if (!aVar.z() && !zv1Var.c8()) {
            if (!z && chat.signature_profiles && (messageObject = bd2Var.getMessageObject()) != null && s67.B0(messageObject.k) != 1271266957) {
                zv1Var.Fa(fh3.n(messageObject.k.from_id));
                return;
            } else {
                j(bd2Var, chat, i, z);
                return;
            }
        }
        zv1Var.Sa(bd2Var, f, f2, true);
    }

    @Override
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        dr1 dr1Var;
        int i;
        rg7 rg7Var;
        s67 messageObject = bd2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            zv1 zv1Var = this.a;
            l11 l11Var = zv1Var.sc;
            if (l11Var != null) {
                l11Var.a(true);
                zv1Var.sc = null;
            }
            if (bd2Var.getMessageObject() == null) {
                zv1Var.sc = null;
                dr1Var = null;
            } else {
                dr1Var = new dr1(zv1Var, bd2Var.getMessageObject().e1(), bd2Var, (byte) 1);
                zv1Var.sc = dr1Var;
            }
            i = ((e) this.a).currentAccount;
            e0b v = e0b.v(i, false);
            Objects.requireNonNull(dr1Var);
            zo1 zo1Var = new zo1(dr1Var, (byte) 10);
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            wqb F = e0b.F();
            if (messageObject != null && context != null) {
                long B0 = s67.B0(messageObject.k);
                int e1 = messageObject.e1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = ye7.t1(v.a).k1(B0);
                tL_inputInvoiceMessage.msg_id = e1;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                JSONObject u = wx0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                rg7Var = new rg7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new av0(v, messageObject, tL_inputInvoiceMessage, zo1Var, (byte) 22)), (byte) 18);
            } else {
                rg7Var = null;
            }
            if (rg7Var != null) {
                dr1Var.b = rg7Var;
                dr1Var.d();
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
                    TLRPC.TL_message O5 = zv1.O5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        O5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        O5.attachPath = message.attachPath;
                    }
                    O5.media = tL_messageExtendedMedia.media;
                    O5.noforwards = true;
                    arrayList.add(new s67(messageObject.K1, O5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer r0 = PhotoViewer.r0();
                zv1 zv1Var2 = this.a;
                r0.T1(null, zv1Var2, zv1Var2.Ca);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.fb);
            }
        }
    }

    @Override
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(bd2Var, reactionCount, z, f, f2);
    }

    @Override
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        zv1 zv1Var = this.a;
        zv1Var.getSendMessagesHelper().m0(true, bd2Var.getMessageObject(), keyboardInlineButton, null, null, zv1Var);
    }

    @Override
    public final boolean V1(bd2 bd2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        yc0 b;
        int i2;
        rs1 rs1Var;
        qs1 qs1Var;
        if (!g()) {
            return false;
        }
        zv1 zv1Var = this.a;
        if (zv1Var.e != null && (((rs1Var = zv1Var.d1) == null || rs1Var.getVisibility() != 0) && ((qs1Var = zv1Var.T) == null || qs1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = zv1Var.e;
        if (chat != null && ((zv1Var.s4 == 0 || zv1Var.x4) && (!de2.T(chat) || zv1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        ed0[] ed0VarArr = new ed0[r2 + 2 + r4];
        ed0VarArr[0] = ed0.d;
        ed0VarArr[1] = ed0.h;
        if (r2 != 0) {
            ed0VarArr[2] = ed0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            ed0VarArr[c] = ed0.r;
        }
        TLRPC.UserFull Z1 = zv1Var.getMessagesController().Z1(user.id);
        if (Z1 == null) {
            i = ((e) zv1Var).classGuid;
            b = yc0.b(user, i, ed0VarArr);
        } else {
            b = yc0.c(user, Z1, ed0VarArr);
            if (!bj4.h(b)) {
                i2 = ((e) zv1Var).classGuid;
                b = yc0.b(user, i2, ed0VarArr);
            }
        }
        if (bj4.h(b)) {
            bj4.t().J((ViewGroup) zv1Var.fragmentView, zv1Var.Ca, b, new jf(this, bd2Var, user, (byte) 15));
            return true;
        }
        bw5 I = bw5.I(zv1Var, bd2Var);
        I.b(2131232272, nd6.M0(2131747481, null), new Runnable(this) {
            public final jv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b2) {
                    case 0:
                        jv1Var.o(user2, false);
                        return;
                    case 1:
                        jv1Var.c(user2);
                        return;
                    default:
                        jv1Var.a.Da(user2);
                        return;
                }
            }
        }, false);
        I.b(2131232119, nd6.M0(2131745297, null), new oo1(this, bd2Var, user, (byte) 7), false);
        I.k(2131232228, nd6.M0(2131748331, null), new Runnable(this) {
            public final jv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b2) {
                    case 0:
                        jv1Var.o(user2, false);
                        return;
                    case 1:
                        jv1Var.c(user2);
                        return;
                    default:
                        jv1Var.a.Da(user2);
                        return;
                }
            }
        }, r2);
        I.k(2131232360, nd6.M0(2131753719, null), new Runnable(this) {
            public final jv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b2) {
                    case 0:
                        jv1Var.o(user2, false);
                        return;
                    case 1:
                        jv1Var.c(user2);
                        return;
                    default:
                        jv1Var.a.Da(user2);
                        return;
                }
            }
        }, r4);
        I.t = false;
        I.i = (byte) 3;
        I.c0 = true;
        I.b0(0.0f, -hm.L(48.0f));
        I.a0();
        return true;
    }

    @Override
    public final void W(bd2 bd2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        boolean z = true;
        if (!aVar.z() && !zv1Var.c8()) {
            if (bd2Var != null && bd2Var.getMessageObject() != null && bd2Var.getMessageObject().q4()) {
                q1(bd2Var, 10);
                return;
            }
            if (!de2.c0(zv1Var.e) && !zv1Var.k8()) {
                z = false;
            }
            o(user, z);
            return;
        }
        zv1Var.Sa(bd2Var, f, f2, true);
    }

    @Override
    public final boolean W1(bd2 bd2Var) {
        s67 messageObject;
        if (bd2Var == null) {
            messageObject = null;
        } else {
            messageObject = bd2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.g4 != 1 && !zv1Var.a8() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void X0(bd2 bd2Var) {
        s67 s67Var;
        long j;
        int i;
        ArrayList arrayList;
        ag2 ag2Var;
        n67 n67Var;
        int i2;
        zv1 zv1Var = this.a;
        y39 y39Var = zv1Var.va;
        if (y39Var != null) {
            HashMap hashMap = y39Var.a;
            x39 x39Var = (x39) hashMap.get(y39.b(bd2Var));
            v31 v31Var = null;
            if (x39Var != null) {
                s67Var = x39Var.F;
            } else {
                s67Var = null;
            }
            x39 x39Var2 = (x39) zv1Var.va.a.get(y39.b(bd2Var));
            if (x39Var2 != null && (i2 = x39Var2.S) != -1) {
                j = x39Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (s67Var != null && j != 0) {
                Activity parentActivity = zv1Var.getParentActivity();
                i = ((e) zv1Var).currentAccount;
                boolean z = false;
                if (!jk.h(parentActivity, i, j, false)) {
                    if (s67Var.c1() != 0 && (n67Var = (n67) zv1Var.P6.f(s67Var.c1())) != null) {
                        arrayList = n67Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = te4.t(s67Var);
                    }
                    if (j == aec.h(aec.t0).n) {
                        z = true;
                    }
                    long j2 = j;
                    ag2 ag2Var2 = new ag2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        ag2Var2.run();
                        ag2Var = null;
                    } else {
                        ag2Var = ag2Var2;
                    }
                    v31Var = d41.v(zv1Var.getParentActivity(), zv1Var, null, 1, j2, 1, zv1Var.getThemedColor(brb.wj), zv1Var.getThemedColor(brb.yj), 5000, false, ag2Var);
                    v31Var.k = true;
                    v31Var.k(v31Var.e instanceof g31);
                }
            }
            x39 x39Var3 = (x39) hashMap.get(y39.b(bd2Var));
            if (x39Var3 != null) {
                if (v31Var == null) {
                    x39Var3.S = -1;
                    x39Var3.d();
                    return;
                }
                z21 z21Var = v31Var.e;
                if (!(z21Var instanceof c31)) {
                    x39Var3.d();
                    return;
                }
                c31 c31Var = (c31) z21Var;
                x39Var3.X = c31Var;
                c31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = x39Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(x39Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final void Y(int i) {
        CharSequence N2;
        int i2;
        SpannableStringBuilder S2;
        int i3;
        zv1 zv1Var = this.a;
        try {
            if (i == 0) {
                zv1Var.t5();
                lt1 lt1Var = zv1Var.O3;
                if (lt1Var != null) {
                    lt1Var.l(0L, 84, null, new su1(this, (byte) 1));
                    zv1Var.O3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = nd6.x(zv1Var.getMessagesController().I3, true);
                if (zv1Var.getMessagesController().I3 > 0) {
                    i3 = ((e) zv1Var).currentAccount;
                    S2 = hm.S2(nd6.G(v5c.h(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) zv1Var).currentAccount;
                    S2 = hm.S2(nd6.G(v5c.h(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                d41.b0(zv1Var).G(2131624295, 6, S2).k(true);
                zv1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = nd6.x(zv1Var.getMessagesController().I3, true);
                d41 b0 = d41.b0(zv1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) hm.S2(nd6.G(zv1Var.getMessagesController().H3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    N2 = hm.N2(nd6.M0(2131743591, null), -1, 0, new su1(this, (byte) 2), null);
                } else if (zv1Var.getMessagesController().I3 <= 0) {
                    N2 = "";
                } else {
                    N2 = hm.N2(nd6.a0(null, null, 2131743590, x2), -1, 0, new su1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(N2);
                b0.getClass();
                c31 c31Var = new c31(b0.X(), b0.c);
                c31Var.g(2131624295, 36, 36, new String[0]);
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
                c31Var.b.setText(append2);
                c31Var.b.setSingleLine(false);
                c31Var.b.setMaxLines(6);
                b0.b(c31Var, 7000).k(true);
                xx0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final boolean Z() {
        if (this.a.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void Z0(defpackage.bd2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.Z0(bd2):void");
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        zv1 zv1Var = this.a;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null) {
            CharSequence fieldText = ns1Var.getFieldText();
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
            String K = de2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                zv1Var.a0.setFieldText(spannableStringBuilder);
                hm.d3(new su1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final CharacterStyle a0(bd2 bd2Var) {
        zv1 zv1Var;
        int i;
        if (bd2Var.getMessageObject() != null && (i = (zv1Var = this.a).oc) != 0 && i == bd2Var.getMessageObject().e1() && zv1Var.pc == 1) {
            return zv1Var.qc;
        }
        return null;
    }

    @Override
    public final void a2(bd2 bd2Var, float f, float f2) {
        s67 messageObject = bd2Var.getMessageObject();
        int i = messageObject.D;
        zv1 zv1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(zv1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(fh3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.e1();
                ie ieVar = new ie(3, null, zv1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = zv1Var.getMessagesController().m4.E3.f();
                ieVar.setOnCancelListener(new gu0(this, zv1Var.getConnectionsManager().sendRequest(getgroupcall, new io0(this, ieVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                ieVar.q(600L);
                return;
            }
            TLRPC.User user = zv1Var.f;
            if (user != null) {
                boolean I4 = messageObject.I4();
                TLRPC.UserFull userFull = zv1Var.s8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                aoc.m(user, I4, i2, zv1Var.getParentActivity(), zv1Var.getMessagesController().Z1(zv1Var.f.id), zv1Var.getAccountInstance());
                return;
            }
            return;
        }
        zv1Var.Y5(bd2Var, true, false, f, f2, messageObject.I3(), false, false);
    }

    @Override
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) zv1Var).actionBar;
            if (!aVar2.z() && !zv1Var.c8()) {
                z = ((e) zv1Var).inPreviewMode;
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
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject != null) {
            int a = yk8.a(messageObject);
            boolean a2 = nwd.a(a, 7);
            zv1 zv1Var = this.a;
            if (a2) {
                d41.b0(zv1Var).Q(2131624007, 36, yk8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                zv1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                bd2Var.c0(true);
            } else if (zv1Var.getParentActivity() != null) {
                if (zv1Var.C2 == null) {
                    int indexOfChild = zv1Var.m1.indexOfChild(zv1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ei5 x4 = zv1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    zv1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<ad2> pollButtons = bd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        ad2 ad2Var = pollButtons.get(i4);
                        float y = ((bd2Var.getY() + ad2Var.b) - hm.L(4.0f)) - zv1Var.Q9;
                        zv1Var.F2 = hm.L(13.3f) + ad2Var.a;
                        int A = b10.A(6.0f, ad2Var.b, i3);
                        zv1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = zv1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        zv1Var.A0.y0(0, (int) f, null);
                        zv1Var.E2 = bd2Var;
                        return;
                    }
                }
                zv1Var.rc(bd2Var, i, i2, i3);
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        zv1 zv1Var = this.a;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null) {
            CharSequence fieldText = ns1Var.getFieldText();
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
            String p = nec.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(te4.o(nec.k(user, false), " "));
                spannableString.setSpan(new lbc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            zv1Var.a0.setFieldText(spannableStringBuilder);
            hm.d3(new su1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final boolean c0() {
        boolean z;
        zv1 zv1Var = this.a;
        if (!zv1Var.c8()) {
            z = ((e) zv1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d() {
        this.a.m1.getClass();
    }

    @Override
    public final void d0(s67 s67Var) {
        if (s67.K4(s67Var.k)) {
            this.a.Eb(s67Var, true);
        }
    }

    @Override
    public final void d2() {
        this.a.Q7();
    }

    public final void e(bd2 bd2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        wqb wqbVar;
        TLRPC.User currentUser = bd2Var.getCurrentUser();
        zv1 zv1Var = this.a;
        zv1Var.getUserConfig().f();
        if (hm.C1(zv1Var.getParentActivity()) && (chat = zv1Var.e) != null && currentUser != null && !de2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == zv1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == zv1Var.getUserConfig().e()) {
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
                Activity parentActivity = zv1Var.getParentActivity();
                i = ((e) zv1Var).currentAccount;
                wqbVar = ((e) zv1Var).resourceProvider;
                tmb.b(parentActivity, i, -zv1Var.e.id, currentUser, str2, z6, z7, z3, wqbVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == zv1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (de2.T(zv1Var.e)) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                zv1Var.getMessagesController();
                tL_channels_getParticipant.channel = ye7.j1(zv1Var.e);
                tL_channels_getParticipant.participant = zv1Var.getMessagesController().k1(currentUser.id);
                zv1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new lc((byte) 0), new wf2(this, bd2Var, (byte) 9));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = zv1Var.getParentActivity();
            i = ((e) zv1Var).currentAccount;
            wqbVar = ((e) zv1Var).resourceProvider;
            tmb.b(parentActivity2, i, -zv1Var.e.id, currentUser, str2, z62, z72, z3, wqbVar);
        }
    }

    @Override
    public final void e2(bd2 bd2Var) {
        zv1 zv1Var = this.a;
        zv1Var.Va.k(bd2Var, zv1Var, true);
        zv1Var.A0.K0(false);
    }

    public final void f(bd2 bd2Var, boolean z, boolean z2, boolean z3) {
        s67 primaryMessageObject;
        int i;
        int i2;
        zr1 zr1Var;
        if (bd2Var == null || (primaryMessageObject = bd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        zv1 zv1Var = this.a;
        wr1 wr1Var = zv1Var.A0;
        if (wr1Var != null && (zr1Var = zv1Var.C0) != null && zr1Var.y < 0) {
            for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = zv1Var.A0.getChildAt(childCount);
                zv1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (childAt instanceof bd2) {
                        if (((bd2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = zv1Var.i7(childAt);
                            break;
                        }
                    } else if (childAt instanceof dm1) {
                        i2 = zv1Var.i7(childAt);
                        break;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && bd2Var.getCurrentMessagesGroup() == null) {
            zr1 zr1Var2 = zv1Var.C0;
            if (z3) {
                zv1Var.A0.getClass();
                zr1Var2.h1(RecyclerView.S(bd2Var), bd2Var.getTop() - ((int) zv1Var.Q9), false);
            } else {
                zr1Var2.g1(i, i2);
            }
        }
        zv1Var.c1 = z2;
        zv1Var.ad(primaryMessageObject, false);
        zv1Var.c1 = false;
    }

    @Override
    public final void f1(bd2 bd2Var, float f, float f2) {
        x39 x39Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        y39 y39Var = this.a.va;
        if (y39Var != null && (x39Var = (x39) y39Var.a.get(y39.b(bd2Var))) != null) {
            u39[] u39VarArr = x39Var.x;
            RectF rectF = x39Var.r;
            if (x39Var.N) {
                float f4 = (f - rectF.left) + x39Var.V;
                float f5 = (f2 - rectF.top) + x39Var.W;
                int floor = (int) Math.floor((f4 - (hm.L(9.0f) - (hm.L(11.0f) / 2.0f))) / hm.L(53.0f));
                if ((-hm.L(37.0f)) < f5 && f5 < rectF.height()) {
                    i = owe.b(floor, 0, u39VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (x39Var.S != i) {
                    x39Var.a.performHapticFeedback(3, 1);
                    x39Var.S = i;
                    for (int i2 = 0; i2 < u39VarArr.length; i2++) {
                        u39 u39Var = u39VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (u39Var.p != z) {
                            ValueAnimator valueAnimator = u39Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            u39Var.p = z;
                            float f7 = u39Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            u39Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            u39Var.n.addUpdateListener(u39Var);
                            u39Var.n.setInterpolator(w39.a);
                            u39Var.n.start();
                        }
                        u39 u39Var2 = u39VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (u39Var2.m != z2) {
                            ValueAnimator valueAnimator2 = u39Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            u39Var2.m = z2;
                            float f8 = u39Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            u39Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            u39Var2.k.addUpdateListener(u39Var2);
                            u39Var2.k.setInterpolator(w39.a);
                            u39Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    public final boolean g() {
        zv1 zv1Var = this.a;
        if (!nec.D(zv1Var.f)) {
            TLRPC.Chat chat = zv1Var.e;
            if (chat != null) {
                if (de2.T(chat) && !zv1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void g0(String str) {
        zv1 zv1Var = this.a;
        rs1 rs1Var = zv1Var.d1;
        if (rs1Var == null || rs1Var.getVisibility() != 0) {
            qs1 qs1Var = zv1Var.T;
            if ((qs1Var == null || qs1Var.getVisibility() != 0) && zv1Var.a0 != null && str != null && str.length() > 0) {
                ns1 ns1Var = zv1Var.a0;
                ns1Var.setFieldText("@" + str + " ");
                zv1Var.a0.q1();
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final void h0(bd2 bd2Var, int i) {
        boolean z = bd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        zv1 zv1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) bd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (zv1Var.l6 != j) {
                zv1Var.presentFragment(zv1.ha(j));
            } else {
                zv1Var.p1.e(false, false);
            }
        }
        if (bd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            zv1Var.presentFragment(ProfileActivity.S2(((TLRPC.TL_messageMediaGiveawayResults) bd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void h1(bd2 bd2Var) {
        jj8 jj8Var = this.a.Bd;
        if (jj8Var != null && jj8Var.n == bd2Var) {
            jj8Var.x.getClass();
        }
    }

    @Override
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
        f(bd2Var, z, true, z2);
    }

    @Override
    public final void i() {
        org.telegram.messenger.a.t();
        boolean z = f21.a;
        org.telegram.messenger.a.q();
        m11.u(this.a.getParentActivity(), f21.g);
    }

    @Override
    public final boolean i1() {
        zv1 zv1Var = this.a;
        if (zv1Var.m1.getMeasuredWidth() > zv1Var.m1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i2(int i) {
        boolean z;
        qm5 qm5Var;
        qm5 qm5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        zv1 zv1Var = this.a;
        z = ((e) zv1Var).inPreviewMode;
        if (z && zv1Var.ha) {
            qm5Var = ((e) zv1Var).parentLayout;
            if (qm5Var != null) {
                qm5Var2 = ((e) zv1Var).parentLayout;
                ((ActionBarLayout) qm5Var2).p();
            }
            return true;
        }
        return !b();
    }

    public final void j(defpackage.bd2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.j(bd2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void j0(bd2 bd2Var) {
        s67 messageObject = bd2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = nd6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = nd6.M0(2131746289, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            s67.d(spannableStringBuilder, false);
            n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
            zv1 zv1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((k67) arrayList.get(i)).l & 1) != 0) {
                        s67 s67Var = (s67) currentMessagesGroup.d.get(i);
                        if (s67Var != messageObject) {
                            int childCount = zv1Var.A0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = zv1Var.A0.getChildAt(i2);
                                if (childAt instanceof bd2) {
                                    bd2 bd2Var2 = (bd2) childAt;
                                    if (s67Var.T(bd2Var2.getMessageObject())) {
                                        bd2Var = bd2Var2;
                                    }
                                }
                            }
                            messageObject = s67Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            zv1Var.mc(messageObject, spannableStringBuilder, 1);
            bd2Var.J3(1, false, true);
        }
    }

    @Override
    public final boolean j1(s67 s67Var) {
        iu1 iu1Var;
        int i = (s67.B0(s67Var.k) > 1271266957L ? 1 : (s67.B0(s67Var.k) == 1271266957L ? 0 : -1));
        zv1 zv1Var = this.a;
        if ((i == 0 || ((iu1Var = zv1Var.D0) != null && iu1Var.O)) && zv1Var.g4 != 7) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        fn1 fn1Var;
        ag2 ag2Var;
        boolean z;
        wqb wqbVar;
        long j;
        b1a b1aVar;
        int i;
        boolean z2;
        int i2;
        c1a c1aVar;
        int i3;
        float f;
        ei5 ei5Var;
        int i4;
        r02 r02Var;
        boolean z3;
        long j2;
        r02 r02Var2;
        ArrayList arrayList = null;
        if (!s67Var.R4() && !s67Var.f4()) {
            if (!s67.Q4(s67Var.k) && !s67Var.g4()) {
                if (s67Var.I3()) {
                    MediaController z4 = MediaController.z();
                    ArrayList G = this.a.D0.G();
                    zv1 zv1Var = this.a;
                    long j3 = zv1Var.d7;
                    boolean z5 = !zv1Var.D0.O;
                    if (zv1Var.x4) {
                        long c = zv1Var.c();
                        z3 = z5;
                        j2 = c;
                    } else {
                        z3 = z5;
                        j2 = 0;
                    }
                    boolean q0 = z4.q0(G, s67Var, j3, z3, null, j2);
                    if (q0 && (r02Var2 = this.a.c4) != null) {
                        r02Var2.a(s67Var, "open_media", hb4.f(s67Var), null, true);
                    }
                    return q0;
                }
            } else {
                boolean V = MediaController.z().V(s67Var);
                MediaController z6 = MediaController.z();
                if (V) {
                    arrayList = this.a.j6(s67Var, false);
                }
                z6.u0(arrayList, false);
                if (V && (r02Var = this.a.c4) != null) {
                    r02Var.a(s67Var, "open_media", hb4.f(s67Var), null, true);
                }
                return V;
            }
        } else {
            d1a d1aVar = this.a.xa;
            if (d1aVar == null || d1aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!s67Var.O3()) {
                            d41.b0(this.a).w(2131232812, nd6.M0(2131743133, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.xa = new d1a(this.a.getParentActivity());
                d1a d1aVar2 = this.a.xa;
                if (!s67Var.O3()) {
                    fn1Var = this.a.Eb(s67Var, true);
                } else {
                    fn1Var = null;
                }
                if (!s67Var.O3()) {
                    ag2Var = this.a.Db(s67Var);
                } else {
                    ag2Var = null;
                }
                Activity activity = d1aVar2.a;
                b1a b1aVar2 = d1aVar2.c;
                d1aVar2.Y = fn1Var;
                d1aVar2.Z = ag2Var;
                c1a c1aVar2 = d1aVar2.O;
                if (c1aVar2 != null) {
                    b1aVar2.removeView(c1aVar2);
                    d1aVar2.O = null;
                }
                d1aVar2.P = bd2Var;
                s67 messageObject = bd2Var.getMessageObject();
                d1aVar2.N = messageObject;
                if (messageObject != null && messageObject.g4()) {
                    z = true;
                } else {
                    z = false;
                }
                d1aVar2.T = z;
                bd2 bd2Var2 = d1aVar2.P;
                if (bd2Var2 != null) {
                    wqbVar = bd2Var2.getResourcesProvider();
                } else {
                    wqbVar = null;
                }
                d1aVar2.M = wqbVar;
                if (d1aVar2.P != null) {
                    d1aVar2.U = 0.0f;
                    d1aVar2.V = bd2Var.n;
                    if (bd2Var.getParent() instanceof View) {
                        View view = (View) bd2Var.getParent();
                        d1aVar2.U = view.getY() + d1aVar2.U;
                        d1aVar2.V = view.getY() + d1aVar2.V;
                    }
                    int width = d1aVar2.P.getWidth();
                    int height = d1aVar2.P.getHeight();
                    if (d1aVar2.T) {
                        height = Math.min(hm.L(360.0f), Math.min(width, hm.q.y));
                    }
                    d1aVar2.L = height - d1aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / hm.p);
                    j = 0;
                    int i5 = height;
                    b1aVar = b1aVar2;
                    c1a c1aVar3 = new c1a(d1aVar2, d1aVar2.getContext(), aec.t0, d1aVar2.P.getResourcesProvider(), width, i5);
                    d1aVar2.O = c1aVar3;
                    d1aVar2.P.u0(c1aVar3);
                    d1aVar2.O.t0(d1aVar2.P);
                    d1aVar2.O.setDelegate(new dmf((byte) 25));
                    c1a c1aVar4 = d1aVar2.O;
                    s67 s67Var2 = d1aVar2.N;
                    n67 currentMessagesGroup = d1aVar2.P.getCurrentMessagesGroup();
                    bd2 bd2Var3 = d1aVar2.P;
                    c1aVar4.z3(s67Var2, currentMessagesGroup, bd2Var3.G, bd2Var3.F, false, false);
                    if (!d1aVar2.T) {
                        o50 o50Var = new o50();
                        d1aVar2.W = o50Var;
                        c1a c1aVar5 = d1aVar2.O;
                        o50Var.i = c1aVar5;
                        c1aVar5.Jc = o50Var;
                        if (c1aVar5.getSeekBarWaveform() != null) {
                            q1a seekBarWaveform = d1aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = d1aVar2.s;
                            bd2 bd2Var4 = seekBarWaveform.n;
                            if (bd2Var4 != null) {
                                bd2Var4.invalidate();
                            }
                        }
                    }
                    d1aVar2.I = false;
                    b1aVar.addView(d1aVar2.O, new FrameLayout.LayoutParams(d1aVar2.P.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    b1aVar = b1aVar2;
                    i = 360;
                }
                TextureView textureView = d1aVar2.Q;
                if (textureView != null) {
                    b1aVar.removeView(textureView);
                    d1aVar2.Q = null;
                }
                if (d1aVar2.T) {
                    d1aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    d1aVar2.Q = textureView2;
                    b1aVar.addView(textureView2, 0, dve.c(i, i));
                }
                mic micVar = MediaController.z().j0;
                if (micVar != null) {
                    micVar.f0();
                }
                mic micVar2 = d1aVar2.x;
                if (micVar2 != null) {
                    micVar2.f0();
                    d1aVar2.x.l0();
                    d1aVar2.x = null;
                }
                bd2 bd2Var5 = d1aVar2.P;
                if (bd2Var5 != null && bd2Var5.getMessageObject() != null) {
                    ad4.G(d1aVar2.P.getMessageObject().K1);
                    File I = ad4.I(d1aVar2.P.getMessageObject().F0());
                    if (I != null && !I.exists()) {
                        I = new File(I.getPath() + ".enc");
                    }
                    if (I == null || !I.exists()) {
                        ad4.G(d1aVar2.P.getMessageObject().K1);
                        I = ad4.M(d1aVar2.P.getMessageObject().k, false, true);
                        if (I != null && !I.exists()) {
                            I = new File(I.getPath() + ".enc");
                        }
                    }
                    if ((I == null || !I.exists()) && d1aVar2.P.getMessageObject().k.attachPath != null) {
                        I = new File(d1aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (I != null && I.exists()) {
                        mic micVar3 = new mic();
                        d1aVar2.x = micVar3;
                        micVar3.K = new dr8(d1aVar2, (byte) 13);
                        if (d1aVar2.W != null) {
                            micVar3.L = new ha9(d1aVar2, (byte) 8);
                        }
                        if (d1aVar2.T) {
                            micVar3.z0(d1aVar2.Q);
                        }
                        d1aVar2.x.i0(Uri.fromFile(I), "other");
                        d1aVar2.x.g0();
                        lu3 lu3Var = d1aVar2.F;
                        if (lu3Var != null) {
                            lu3Var.s = d1aVar2.x;
                            lu3Var.a();
                        }
                    }
                    zv1 zv1Var2 = this.a;
                    zv1Var2.showDialog(zv1Var2.xa);
                    return false;
                }
                ei5 ei5Var2 = d1aVar2.y;
                if (ei5Var2 != null) {
                    b1aVar.removeView(ei5Var2);
                    d1aVar2.y = null;
                }
                s67 s67Var3 = d1aVar2.N;
                if (s67Var3 != null && s67Var3.O3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                s67 s67Var4 = d1aVar2.N;
                if (s67Var4 != null && s67.B0(s67Var4.k) != aec.h(d1aVar2.N.K1).e()) {
                    ei5 ei5Var3 = new ei5(activity, 3);
                    d1aVar2.y = ei5Var3;
                    ei5Var3.q(true);
                    if (z2) {
                        long B0 = s67.B0(d1aVar2.N.k);
                        int i6 = (B0 > j ? 1 : (B0 == j ? 0 : -1));
                        s67 s67Var5 = d1aVar2.N;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User Y1 = ye7.t1(s67Var5.K1).Y1(Long.valueOf(B0));
                            if (Y1 != null) {
                                str = nec.k(Y1, true);
                            }
                        } else {
                            TLRPC.Chat N0 = ye7.t1(s67Var5.K1).N0(Long.valueOf(-B0));
                            if (N0 != null) {
                                str = N0.title;
                            }
                        }
                        ei5 ei5Var4 = d1aVar2.y;
                        if (d1aVar2.T) {
                            i4 = 2131743213;
                        } else {
                            i4 = 2131743134;
                        }
                        ei5Var4.u(hm.S2(nd6.a0(null, null, i4, str)));
                    } else {
                        ei5 ei5Var5 = d1aVar2.y;
                        if (d1aVar2.T) {
                            i3 = 2131743214;
                        } else {
                            i3 = 2131743135;
                        }
                        ei5Var5.u(hm.S2(nd6.M0(i3, null)));
                    }
                    d1aVar2.y.r(12.0f);
                    ei5 ei5Var6 = d1aVar2.y;
                    if (!z2 && !d1aVar2.P.G) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    ei5Var6.setPadding(hm.L(f), 0, 0, 0);
                    boolean z7 = d1aVar2.T;
                    ei5 ei5Var7 = d1aVar2.y;
                    if (z7) {
                        ei5Var7.p(0.5f, 0.0f);
                        ei5Var = d1aVar2.y;
                        ei5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ei5Var7.p(0.0f, hm.L(34.0f));
                        ei5Var = d1aVar2.y;
                        ei5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ei5Var.v(14.0f);
                    ei5 ei5Var8 = d1aVar2.y;
                    ei5Var8.h = ei5.a(ei5Var8.getText(), d1aVar2.y.getTextPaint());
                    boolean z8 = d1aVar2.T;
                    ei5 ei5Var9 = d1aVar2.y;
                    bd2 bd2Var6 = d1aVar2.P;
                    if (z8) {
                        b1aVar.addView(ei5Var9, dve.d((int) ((bd2Var6.getWidth() / hm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((d1aVar2.P.getHeight() + d1aVar2.L) / hm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        b1aVar.addView(ei5Var9, dve.d((int) ((bd2Var6.getWidth() / hm.p) * 0.6f), 150.0f, 17, ((((d1aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + d1aVar2.P.getBoundsLeft()) / hm.p) + 1.0f, ((-75.0f) - ((d1aVar2.P.getHeight() / hm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    d1aVar2.y.w();
                }
                TextView textView = d1aVar2.E;
                if (textView != null) {
                    b1aVar.removeView(textView);
                    d1aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                d1aVar2.E = textView2;
                textView2.setTextColor(-1);
                d1aVar2.E.setTypeface(hm.o());
                boolean o = brb.I.o();
                TextView textView3 = d1aVar2.E;
                if (o) {
                    textView3.setBackground(brb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(brb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                d1aVar2.E.setPadding(hm.L(12.0f), hm.L(6.0f), hm.L(12.0f), hm.L(6.0f));
                s1f.a(d1aVar2.E);
                TextView textView4 = d1aVar2.E;
                if (z2) {
                    i2 = 2131743139;
                } else {
                    i2 = 2131743136;
                }
                textView4.setText(nd6.M0(i2, null));
                d1aVar2.E.setOnClickListener(new z0a(d1aVar2, (byte) 1));
                b1aVar.addView(d1aVar2.E, dve.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (c1aVar = d1aVar2.O) != null && c1aVar.getMessageObject() != null && d1aVar2.O.getMessageObject().k != null) {
                    d1aVar2.O.getMessageObject().k.media_unread = false;
                    d1aVar2.O.invalidate();
                }
                zv1 zv1Var22 = this.a;
                zv1Var22.showDialog(zv1Var22.xa);
                return false;
            }
        }
        return false;
    }

    @Override
    public final void k(bd2 bd2Var) {
        zv1 zv1Var = this.a;
        zv1Var.getNotificationCenter().k(op7.o3, Long.valueOf(zv1Var.l6), bd2Var);
    }

    @Override
    public final boolean k0(defpackage.bd2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.k0(bd2, boolean):boolean");
    }

    @Override
    public final boolean k1(bd2 bd2Var, int i) {
        zv1 zv1Var = this.a;
        if (zv1Var.oc != 0 && bd2Var.getMessageObject() != null && zv1Var.oc == bd2Var.getMessageObject().e1() && zv1Var.pc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void k2() {
        zv1 zv1Var = this.a;
        if (zv1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", zv1Var.l6);
            bundle.putInt("start_from", 10);
            zv1Var.presentFragment(new co6(bundle, zv1Var.p1.getSharedMediaPreloader()));
            return;
        }
        d41.b0(zv1Var).Q(2131624211, 36, hm.N2(nd6.H(',', "UnlockSimilarChannelsPremium", zv1Var.getMessagesController().m4.Z1.f()), -1, 0, new su1(this, (byte) 4), null)).j();
    }

    public final void l(bd2 bd2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, bd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new zv1(bundle));
            }
        }
    }

    @Override
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        zv1 zv1Var = this.a;
        if (!zv1Var.b8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) ekb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (zv1Var.getParentActivity() != null) {
                if (zv1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || ekb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        my0 my0Var = new my0(1, (wqb) zv1Var.Ca, (Context) zv1Var.getParentActivity(), false);
                        my0Var.J();
                        my0Var.P = str;
                        my0Var.Q = false;
                        my0Var.R = true;
                        CharSequence[] charSequenceArr = {nd6.M0(2131751700, null)};
                        oi oiVar = new oi(zv1Var, str, (byte) 3);
                        my0Var.M = charSequenceArr;
                        my0Var.L = oiVar;
                        zv1Var.showDialog(my0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        zv1Var.pa(null, tL_inlineButtonTypeUrl.url, true, bd2Var, bd2Var.getMessageObject());
                        try {
                            bd2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void l1(bd2 bd2Var, boolean z) {
        f(bd2Var, z, false, false);
    }

    @Override
    public final dpb l2() {
        return this.a.v9;
    }

    @Override
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        wqb wqbVar;
        wqb wqbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        s67 messageObject = bd2Var.getMessageObject();
        TLRPC.MessageMedia m1 = s67.m1(messageObject);
        if (messageMedia != null && messageObject != null && (m1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                u1(bd2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            zv1 zv1Var = this.a;
            if (geoPoint != null) {
                if (hm.H1(zv1Var)) {
                    te6 te6Var = new te6(3);
                    wqbVar2 = ((e) zv1Var).resourceProvider;
                    te6Var.setResourceProvider(wqbVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = zv1Var.getMessagesController().z1(zv1Var.a());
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
                    te6Var.V0 = false;
                    te6Var.G0(new s67(aec.t0, tL_message, false, false));
                    zv1Var.presentFragment(te6Var);
                }
            } else if (s67.N2(messageMedia.document)) {
                xx2.e().m(zv1Var.getParentActivity());
                xx2.e().l(new hv1(this, tL_messageMediaPoll, pollAnswer, bd2Var));
                xx2 e = xx2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (s67.H2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                s67 messageObject2 = bd2Var.getMessageObject();
                wqbVar = ((e) zv1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, wqbVar, 200);
            } else if (s67.J3(messageMedia.document)) {
                s67 s67Var = MediaController.z().v0;
                if (MediaController.z().H(messageObject) && s67Var != null) {
                    boolean z3 = s67Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.z().G()) {
                            MediaController.z().V(s67Var);
                            return;
                        } else {
                            MediaController.z().U(s67Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message O5 = zv1.O5(message);
                O5.media = messageMedia;
                O5.attachPath = uj8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) zv1Var).currentAccount;
                s67 s67Var2 = new s67(i8, O5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                s67Var2.m0 = z;
                arrayList.add(s67Var2);
                if (MediaController.z().H(messageObject)) {
                    MediaController.z().m(false, true, false, false);
                }
                MediaController.z().q0(arrayList, s67Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !s67.J4(document5)) {
                    i6 = ((e) zv1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    be4 be4Var = new be4(i6, messageObject, document6, uj8.c(i, messageObject.k));
                    if (be4Var.g) {
                        ad4.G(i6).f(document6);
                        be4Var.a();
                        bd2Var.b0();
                        return;
                    } else if (!be4Var.f) {
                        ad4.G(i6).X(document6, messageObject, 2, 0);
                        be4Var.a();
                        bd2Var.b0();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message O52 = zv1.O5(message2);
                        O52.media = messageMedia;
                        O52.attachPath = uj8.c(i, message2);
                        i7 = ((e) zv1Var).currentAccount;
                        s67 s67Var3 = new s67(i7, O52, false, true);
                        if (s67.y(messageMedia.document)) {
                            PhotoViewer.r0().T1(null, zv1Var, zv1Var.Ca);
                            PhotoViewer r0 = PhotoViewer.r0();
                            if (s67Var3.D != 0) {
                                j = zv1Var.l6;
                                j2 = zv1Var.d7;
                                j3 = zv1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            r0.l1(s67Var3, zv1Var, j, j2, j3, zv1Var.eb);
                            return;
                        }
                        try {
                            hm.r2(s67Var3, zv1Var.getParentActivity(), zv1Var.Ca, false);
                            return;
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                            zv1Var.F4(s67Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || s67.J4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message O53 = zv1.O5(message3);
                    O53.media = messageMedia3;
                    O53.attachPath = uj8.c(-2, message3);
                    i5 = ((e) zv1Var).currentAccount;
                    arrayList3.add(new s67(i5, O53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || s67.J4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message O54 = zv1.O5(message3);
                    O54.media = messageMedia2;
                    O54.attachPath = uj8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    O54.message = pollResults2.solution;
                    O54.entities = pollResults2.solution_entities;
                    i4 = ((e) zv1Var).currentAccount;
                    arrayList3.add(new s67(i4, O54, false, true));
                    arrayList2.add(-3);
                }
                cwb.b(tL_messageMediaPoll.poll, zv1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || s67.J4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message O55 = zv1.O5(message3);
                        O55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        O55.message = tL_textWithEntities2.text;
                        O55.entities = tL_textWithEntities2.entities;
                        O55.attachPath = uj8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) zv1Var).currentAccount;
                        arrayList3.add(new s67(i3, O55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.r0().T1(null, zv1Var, zv1Var.Ca);
                    PhotoViewer.r0().n1(arrayList3, i10, zv1Var.a(), 0L, 0L, zv1Var.fb);
                }
            }
        }
    }

    @Override
    public final void m2(bd2 bd2Var) {
        this.a.Ma(bd2Var);
    }

    public final void n(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override
    public final void n0(bd2 bd2Var, int i, int i2) {
        s67 messageObject;
        TLRPC.TL_factCheck R0;
        String str;
        zv1 zv1Var = this.a;
        ei5 ei5Var = zv1Var.P1;
        if (ei5Var != null) {
            ei5Var.f(true);
        }
        if (zv1Var.getParentActivity() != null && (messageObject = bd2Var.getMessageObject()) != null && (R0 = messageObject.R0()) != null && R0.country != null) {
            try {
                str = new Locale("", R0.country).getDisplayCountry(nd6.D0().y);
            } catch (Exception e) {
                fd4.g(e, true);
                str = R0.country;
            }
            ei5 ei5Var2 = new ei5(zv1Var.getParentActivity(), 3);
            ei5Var2.q(true);
            ei5Var2.L = Layout.Alignment.ALIGN_NORMAL;
            ei5Var2.d = -1L;
            ei5Var2.U = true;
            ei5Var2.e = true;
            ei5Var2.r(12.0f);
            zv1Var.P1 = ei5Var2;
            ei5Var2.r0 = new vj1(this, ei5Var2, (byte) 23);
            ei5Var2.u(hm.S2(nd6.a0(null, null, 2131750781, str)));
            zv1Var.P1.l(zv1Var.L);
            zv1Var.m1.addView(zv1Var.P1, dve.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            zv1Var.m1.post(new ar1(this, bd2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final void n1(p67 p67Var) {
        StaticLayout staticLayout = p67Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = p67Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new ql2(p67Var.L, charSequence, false), 0, spannableString.length(), 33);
            hm.g(spannableString);
            d41.b0(this.a).i(nd6.M0(2131751955, null)).j();
        }
    }

    public final void o(TLRPC.User user, boolean z) {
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
                zv1 zv1Var = this.a;
                TLRPC.User user2 = zv1Var.f;
                if (user2 != null && user2.id == j && zv1Var.g4 == 0 && zv1Var.p1 != null) {
                    i3 = ((e) zv1Var).currentAccount;
                    if (rs0.f0(i3, user.id) != null) {
                        zv1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) zv1Var).currentAccount;
                    rs0 f0 = rs0.f0(i, user.id);
                    if (f0 != null) {
                        zv1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = zv1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.B3(i4);
                Activity parentActivity = zv1Var.getParentActivity();
                i2 = ((e) zv1Var).classGuid;
                hm.g3(parentActivity, i2);
                zv1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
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
        yc0 yc0Var;
        int i9;
        int i10;
        ed0 ed0Var;
        rs1 rs1Var;
        qs1 qs1Var;
        if (!g()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(de2.K(chat, false));
        zv1 zv1Var = this.a;
        if (!isEmpty && zv1Var.e != null && (((rs1Var = zv1Var.d1) == null || rs1Var.getVisibility() != 0) && ((qs1Var = zv1Var.T) == null || qs1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = zv1Var.e;
        if (chat2 != null && ((zv1Var.s4 == 0 || zv1Var.x4) && (!de2.T(chat2) || zv1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = zv1Var.e;
        if (chat3 != null && chat3.id == chat.id && !zv1Var.k8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        ed0[] ed0VarArr = new ed0[i3 + 1 + i + i2];
        ed0VarArr[0] = ed0.d;
        if (i3 != 0) {
            if (chat.broadcast) {
                ed0Var = ed0.e;
            } else {
                ed0Var = ed0.f;
            }
            ed0VarArr[1] = ed0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            ed0VarArr[i4] = ed0.n;
            i4++;
        }
        if (i2 != 0) {
            ed0VarArr[i4] = ed0.r;
        }
        TLRPC.ChatFull O0 = zv1Var.getMessagesController().O0(chat.id);
        if (O0 == null) {
            i5 = ((e) zv1Var).classGuid;
            ep5 m = ep5.m(aec.t0, 0, chat);
            ep5 m2 = ep5.m(aec.t0, 1, chat);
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
            yc0Var = new yc0(m, m2, null, str, null, null, bitmapDrawable, chat, ed0VarArr, new ad0(i5, op7.T, chat));
        } else {
            yc0Var = yc0.a(chat, O0, ed0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (bj4.h(yc0Var)) {
            bj4.t().J((ViewGroup) zv1Var.fragmentView, zv1Var.Ca, yc0Var, new jf(this, chat, bd2Var, (byte) 16));
            return true;
        }
        bw5 I = bw5.I(zv1Var, bd2Var);
        I.b(2131232272, nd6.M0(2131747481, str2), new vu1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232094;
            i10 = 2131747506;
        } else {
            i9 = 2131232119;
            i10 = 2131747494;
        }
        I.k(i9, nd6.M0(i10, str2), new oo1(this, bd2Var, chat, (byte) 8), i6);
        I.k(2131232228, nd6.M0(2131748331, str2), new vu1(this, chat, (byte) 2), i7);
        I.k(2131232360, nd6.M0(2131753719, str2), new vu1(this, chat, (byte) 3), i8);
        I.t = false;
        I.i = (byte) 3;
        I.c0 = true;
        I.b0(0.0f, -hm.L(48.0f));
        I.a0();
        return true;
    }

    @Override
    public final void q() {
        this.a.Ec();
    }

    @Override
    public final void q0(defpackage.bd2 r25, float r26, float r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.q0(bd2, float, float, boolean):void");
    }

    @Override
    public final void q1(bd2 bd2Var, int i) {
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
        s67 messageObject = bd2Var.getMessageObject();
        boolean z2 = false;
        cv1 cv1Var = null;
        cv1 cv1Var2 = null;
        File file = null;
        cv1 cv1Var3 = null;
        cv1 cv1Var4 = null;
        if (i == 19) {
            l11 l11Var = this.a.sc;
            if (l11Var != null) {
                l11Var.a(true);
            }
            zv1 zv1Var = this.a;
            if (bd2Var.getMessageObject() != null) {
                cv1Var2 = new cv1(this, bd2Var, (byte) 2);
            }
            zv1Var.sc = cv1Var2;
            zv1 zv1Var2 = this.a;
            final l11 l11Var2 = zv1Var2.sc;
            final Activity parentActivity = zv1Var2.getParentActivity();
            final wqb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            l11Var2.d();
            l11Var2.b = new un0(atomicBoolean, (byte) 0);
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
            final String b = yn0.b(messageObject);
            TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(-messageObject.Z0()));
            if (N0 != null && de2.V(N0)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            oo0.e(messageObject, new rfc(atomicBoolean, l11Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final l11 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final wqb g;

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
                        wqb wqbVar = this.g;
                        if (z3) {
                            yn0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, wqbVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            yn0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, wqbVar);
                        }
                    }
                }
            }, new nn0(atomicBoolean, l11Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = f21.a;
            org.telegram.messenger.a.q();
            m11.u(this.a.getParentActivity(), f21.g);
        } else if (i == 84) {
            this.a.La(bd2Var);
        } else if (i == 80) {
            zv1 zv1Var3 = this.a;
            qn qnVar = gl8.L1;
            if (zv1Var3.getParentActivity() != null) {
                zv1Var3.showDialog(new gl8(zv1Var3.getContext(), zv1Var3.getCurrentAccount(), messageObject, zv1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                r02 r02Var = this.a.c4;
                if (r02Var != null) {
                    String str = webPage2.url;
                    pb4 pb4Var = r02Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(pb4Var.a) || uptimeMillis - pb4Var.b >= 1000) {
                        pb4Var.a = str;
                        pb4Var.b = uptimeMillis;
                        r02Var.a(messageObject, "open_iv", null, null, false);
                    }
                }
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                    this.a.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = ye7.t1(i5).Y1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            zv1 zv1Var4 = this.a;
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
                zv1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File f1 = hm.f1();
                    f1.mkdirs();
                    file = new File(f1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                zv1Var4.showDialog(new aa8(zv1Var4, null, user2, null, file, o98.h(str2, false), str4, str5, zv1Var4.Ca));
            } catch (Exception e) {
                fd4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new zv1(ow6.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = ye7.t1(i4).Y1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    M0 = messageObject.Z1.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = yqb.k(new StringBuilder("+"), user.phone, o98.f());
                } else {
                    String str6 = s67.n1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = o98.f().e(str6);
                    } else {
                        M0 = nd6.M0(2131747527, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new hv2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.q4()) {
                this.a.Z9(messageObject, false, false);
                if (messageObject.T0 != null) {
                    l11 l11Var3 = this.a.sc;
                    if (l11Var3 != null) {
                        l11Var3.a(true);
                    }
                    zv1 zv1Var5 = this.a;
                    if (bd2Var.getMessageObject() != null) {
                        cv1Var3 = new cv1(this, bd2Var, (byte) 4);
                    }
                    zv1Var5.sc = cv1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    zv1 zv1Var6 = this.a;
                    m11.t(parentActivity2, parse, true, false, false, zv1Var6.sc, null, false, zv1Var6.getMessagesController().m4.I2.f, false, false);
                    return;
                }
                return;
            }
            TLRPC.WebPage W1 = messageObject.W1();
            if (W1 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
                W1 = messageMedia2.webpage;
            }
            TLRPC.WebPage webPage3 = W1;
            if (webPage3 != null) {
                if (webPage3.attributes != null) {
                    for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                        if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                            storyItem.dialogId = fh3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.e1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, i9b.a(this.a.A0));
                            return;
                        }
                    }
                }
                if (!this.a.ua(webPage3.url, bd2Var, null, messageObject.e1(), 2)) {
                    l11 l11Var4 = this.a.sc;
                    if (l11Var4 != null) {
                        l11Var4.a(true);
                    }
                    zv1 zv1Var7 = this.a;
                    if (bd2Var.getMessageObject() != null) {
                        cv1Var4 = new cv1(this, bd2Var, (byte) 5);
                    }
                    zv1Var7.sc = cv1Var4;
                    m11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.sc, null, false, true, false, false);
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
                l11 l11Var5 = this.a.sc;
                if (l11Var5 != null) {
                    l11Var5.a(true);
                }
                zv1 zv1Var8 = this.a;
                if (bd2Var.getMessageObject() != null) {
                    cv1Var = new cv1(this, bd2Var, (byte) 3);
                }
                zv1Var8.sc = cv1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (iu6.d0(i2).q0(group) == null) {
                        this.a.sc.d();
                        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.sc.b = new ze(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new t91((byte) 1, this, z2)), (byte) 21);
                        return;
                    }
                }
                m11.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.sc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final void r0() {
        bd2 bd2Var;
        s67 messageObject;
        ln m;
        zv1 zv1Var = this.a;
        if (!zv1Var.A3 && !rha.w0 && zv1Var.A0 != null && zv1Var.getParentActivity() != null && zv1Var.fragmentView != null) {
            ei5 ei5Var = zv1Var.I2;
            if (ei5Var != null) {
                if (ei5Var.W) {
                    return;
                }
            } else {
                int indexOfChild = zv1Var.m1.indexOfChild(zv1Var.U);
                if (indexOfChild != -1) {
                    ei5 x4 = zv1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    zv1Var.I2 = x4;
                    x4.d = 10000L;
                    x4.m(zv1Var.getParentActivity().getResources().getDrawable(2131232812).mutate());
                    zv1Var.I2.u(nd6.M0(2131753723, null));
                } else {
                    return;
                }
            }
            int childCount = zv1Var.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = zv1Var.A0.getChildAt(i);
                if ((childAt instanceof bd2) && (messageObject = (bd2Var = (bd2) childAt).getMessageObject()) != null && s67.K4(messageObject.k) && (m = bd2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !zv1Var.I2.W) {
                    ImageReceiver photoImage = bd2Var.getPhotoImage();
                    float x7 = zv1Var.x7(bd2Var, photoImage.M0);
                    float f = photoImage.O0;
                    View view = (View) bd2Var.getParent();
                    float x72 = zv1Var.x7(bd2Var, -bd2Var.getTop());
                    if (x7 <= hm.L(80.0f)) {
                        continue;
                    } else if ((x7 + f) - x72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        zv1Var.Xb = bd2Var;
                        ei5 ei5Var2 = zv1Var.I2;
                        ei5Var2.r0 = new go1(zv1Var, (byte) 9);
                        ei5Var2.x(zv1Var.w7(bd2Var, bd2Var.getNoSoundIconCenterX()), x7, true);
                        rha.C(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
        f(bd2Var, z, false, z2);
    }

    @Override
    public final boolean s0(defpackage.bd2 r41, org.telegram.tgnet.TLRPC.PollAnswer r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv1.s0(bd2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        zv1 zv1Var = this.a;
        if (!nec.w(zv1Var.f)) {
            TLRPC.Chat chat = zv1Var.e;
            if (chat != null && !de2.V(chat) && (C0 = zv1Var.getMessagesController().C0(zv1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = zv1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return nd6.M0(2131743645, null);
            }
        }
        return null;
    }

    @Override
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            zv1 zv1Var = this.a;
            nw3.J0(zv1Var, s67Var, zv1Var.eb, str2, str3, str4, str, i, i2, -1, zv1Var.Y7());
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    @Override
    public final void u(bd2 bd2Var, float f, float f2) {
        zv1 zv1Var = this.a;
        zv1Var.Y5(bd2Var, false, false, f, f2, true, false, false);
        zv1Var.A0.getClass();
        zv1Var.Gc(RecyclerView.S(bd2Var));
    }

    @Override
    public final void u0(bd2 bd2Var, long j) {
        Bundle k = ow6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, bd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new zv1(k));
        }
    }

    @Override
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        fv1 fv1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && m11.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        zv1 zv1Var = this.a;
        r02 r02Var = zv1Var.c4;
        if (r02Var != null) {
            r02Var.b(bd2Var.getMessageObject(), str);
        }
        l11 l11Var = zv1Var.sc;
        if (l11Var != null) {
            l11Var.a(true);
        }
        if (bd2Var.getMessageObject() == null) {
            fv1Var = null;
        } else {
            fv1Var = new fv1(this, bd2Var);
        }
        zv1Var.sc = fv1Var;
        if (!z2 && !m11.g(parse, false, null)) {
            jk.o0(zv1Var, str, true, true, true, !z2, zv1Var.sc, webPage, zv1Var.Ca);
        } else {
            m11.t(zv1Var.getParentActivity(), parse, true, true, false, zv1Var.sc, null, false, true, false, false);
        }
    }

    @Override
    public final void v1(bd2 bd2Var) {
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final boolean w0(bd2 bd2Var) {
        int i;
        s67 messageObject;
        TLRPC.Message message;
        if (bd2Var != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.getParentActivity() != null) {
                i = ((e) zv1Var).currentAccount;
                if (ye7.t1(i).E4() && (messageObject = bd2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.L2 || message.translatedRichMessage == null) {
                        return messageObject.u(zv1Var.e);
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
    public final boolean w1() {
        zv1 zv1Var = this.a;
        if (zv1Var.m1.getKeyboardHeight() + zv1Var.Ma >= hm.L(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y0(long j) {
        TLRPC.ChatFull O0;
        zv1 zv1Var = this.a;
        TLRPC.Chat chat = zv1Var.e;
        if (chat == null || de2.V(chat)) {
            return false;
        }
        ye7 messagesController = zv1Var.getMessagesController();
        long j2 = zv1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && N0 != null && N0.creator) {
            return true;
        }
        zj6 zj6Var = (zj6) messagesController.q1.f(j2);
        if (zj6Var == null && (O0 = messagesController.O0(j2)) != null && O0.participants != null) {
            for (int i = 0; i < O0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) zj6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int L;
        s67 messageObject = bd2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = ir0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            zv1 zv1Var = this.a;
            if (b == 1) {
                long n = fh3.n(message.from_id);
                y0 y0Var = new y0(this, message, (byte) 29);
                Pattern pattern = jk.a;
                Activity parentActivity = zv1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = nd6.M0(2131744008, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = hm.S2(nd6.a0(null, null, 2131744007, ye7.t1(aec.t0).B1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                asb.X(editText, brb.G6, null);
                editText.setHint(nd6.M0(2131744006, null));
                asb.D(editText, brb.H6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(brb.T(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new ak(parentActivity)});
                if (nd6.a0) {
                    i3 = hm.L(24.0f);
                } else {
                    i3 = 0;
                }
                int L2 = hm.L(8.0f);
                if (nd6.a0) {
                    L = 0;
                } else {
                    L = hm.L(24.0f);
                }
                editText.setPadding(i3, L2, L, hm.L(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(nd6.M0(2131751537, null), new o(y0Var, editText, (byte) 4));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                ieVar.O = new xf(editText, (byte) 0);
                frameLayout.addView(editText, dve.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                hm.d3(new c1(editText, (byte) 13), 100L);
                zv1Var.showDialog(ieVar);
                TextView textView = (TextView) ieVar.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) zv1Var).currentAccount;
                    boolean A = de2.A(i, zv1Var.e, 24);
                    if (A) {
                        i2 = ((e) zv1Var).currentAccount;
                        de2.A(i2, zv1Var.e, 5);
                    }
                    lh lhVar = new lh(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    zv1Var.s5(lhVar, ok.m(starsAmount), !A);
                }
            } else if (b == 3) {
                zv1Var.Y5(bd2Var, true, false, bd2Var.getLastTouchX(), bd2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                zv1Var.g2.k(messageObject.Y1(), true);
            }
        }
    }

    @Override
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        oe7 oe7Var;
        Integer num;
        ep5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        zv1 zv1Var = this.a;
        if (isEmpty) {
            i = ((e) zv1Var).currentAccount;
            wn8 wn8Var = new wn8(zv1Var, i, user, null, null, zv1Var.Ca);
            bd2Var.getLocationOnScreen(new int[2]);
            wn8Var.q2 = bd2Var.getNameStatusX();
            wn8Var.r2 = bd2Var.getNameStatusY();
            wn8Var.u2 = bd2Var.getScaleX();
            wn8Var.s2 = bd2Var.getLeft();
            wn8Var.t2 = bd2Var.getTop();
            wn8Var.v2 = bd2Var;
            int f = nec.f(user);
            if (f >= 7) {
                i2 = ((e) zv1Var).currentAccount;
                pe7 pe7Var = ye7.t1(i2).F3;
                if (pe7Var != null) {
                    oe7Var = pe7Var.d(f);
                } else {
                    oe7Var = null;
                }
                if (oe7Var != null) {
                    num = Integer.valueOf(oe7Var.f());
                } else {
                    num = null;
                }
                wn8Var.p2 = num;
            } else {
                wn8Var.p2 = Integer.valueOf(zv1Var.getThemedColor(brb.r8[f]));
            }
            um umVar = bd2Var.Da;
            if (umVar != null && (umVar.f[0] instanceof wm)) {
                wn8Var.u2 *= 0.95f;
                if (document != null) {
                    df0 df0Var = new df0(zv1Var.getParentActivity());
                    gjb d = sq3.d(document.thumbs, brb.m6, 0.2f, false);
                    TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = ep5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && s67.K2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = ep5.b(document);
                        str2 = "160_160";
                    }
                    ep5 ep5Var = b;
                    String str3 = str2;
                    df0Var.setLayerNum(7);
                    df0Var.setRoundRadius(hm.L(4.0f));
                    df0Var.k(ep5Var, str3, ep5.c(w, document), "140_140", d, document);
                    if (s67.B4(document)) {
                        Integer num2 = wn8Var.p2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = zv1Var.getThemedColor(brb.v6);
                        }
                        df0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        wn8Var.x2 = s67.i1(document);
                    } else {
                        wn8Var.x2 = s67.i1(document);
                    }
                    wn8Var.w2 = df0Var;
                    wn8Var.z2 = true;
                }
            }
            zv1Var.showDialog(wn8Var);
            return;
        }
        m11.u(zv1Var.getParentActivity(), "https://" + zv1Var.getMessagesController().N2 + "/nft/" + str);
    }

    @Override
    public final void z1() {
        wqb wqbVar;
        zv1 zv1Var = this.a;
        if (zv1Var.m1 != null && zv1Var.getParentActivity() != null) {
            Context context = zv1Var.m1.getContext();
            wqbVar = ((e) zv1Var).resourceProvider;
            kh9.Z0(context, zv1Var, false, wqbVar, null);
        }
    }
}
