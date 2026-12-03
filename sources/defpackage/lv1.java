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
public final class lv1 implements fd2 {
    public final bw1 a;

    public lv1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override
    public final void A(ld2 ld2Var) {
        s87 messageObject;
        if (ld2Var != null && (messageObject = ld2Var.getMessageObject()) != null && messageObject.k != null) {
            int e1 = messageObject.e1();
            bw1 bw1Var = this.a;
            if (bw1Var.pc != e1 || bw1Var.qc != 7) {
                TLRPC.InputPeer j1 = bw1Var.getMessagesController().j1(s87.B0(messageObject.k));
                TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
                getrichmessage.peer = j1;
                getrichmessage.id = e1;
                j11 j11Var = bw1Var.tc;
                if (j11Var != null) {
                    j11Var.a(true);
                    bw1Var.tc = null;
                }
                er1 er1Var = new er1(bw1Var, e1, ld2Var, (byte) 2);
                er1Var.b = new kk1(bw1Var, r3, (byte) 14);
                bw1Var.tc = er1Var;
                er1Var.d();
                int[] iArr = {bw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new pc((byte) 0), new qn1(bw1Var, er1Var, iArr, ld2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final void A0(ld2 ld2Var, boolean z) {
        f(ld2Var, z, true, false);
    }

    @Override
    public final boolean A1(om omVar) {
        TLRPC.InputStickerSet i1;
        int i;
        bw1 bw1Var = this.a;
        if (!bw1Var.getMessagesController().L3() && omVar != null && !omVar.standard) {
            long documentId = omVar.getDocumentId();
            TLRPC.Document document = omVar.document;
            if (document == null) {
                i = ((e) bw1Var).currentAccount;
                document = dm.e(i, documentId);
            }
            if (document != null && (i1 = s87.i1(document)) != null) {
                gw6.d0(xgc.t0).n0(i1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(i1);
                o04 o04Var = new o04(bw1Var, bw1Var.getParentActivity(), bw1Var.Da, arrayList);
                g04 g04Var = o04Var.l1;
                g04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(g04Var);
                g04Var.w = imageReceiver;
                if (g04Var.d) {
                    imageReceiver.I();
                }
                g04Var.x = true;
                g04Var.y.e(true, 1.0f);
                g04Var.w.Z(cr5.b(document), "140_140", cr5.c(pe4.x(document.thumbs, 90, false, null, false), document), "140_140", mr3.d(document.thumbs, wtb.m6, 0.2f, true), 0L, null, null, 0);
                g04Var.w.m0(7);
                ImageReceiver imageReceiver2 = g04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = g04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(g04Var);
                boolean X7 = bw1Var.X7();
                o04Var.g0 = X7;
                o04Var.h = X7;
                bw1Var.showDialog(o04Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void C0(defpackage.ld2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.C0(ld2):void");
    }

    @Override
    public final boolean E(defpackage.ld2 r39, org.telegram.tgnet.TLRPC.TodoItem r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.E(ld2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (ld2Var != null && document != null) {
            bw1 bw1Var = this.a;
            if (bw1Var.getParentLayout() != null && W1(ld2Var)) {
                boolean J3 = s87.J3(document);
                ld2Var.setScrimBlockBounds(rectF);
                by5 K = by5.K(bw1Var, ld2Var);
                if (J3) {
                    i = 2131745626;
                } else {
                    i = 2131745646;
                }
                K.b(2131232122, of6.M0(i, null), new po1(this, ld2Var, document, (byte) 6), false);
                K.p = new wu1(ld2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void F1(ld2 ld2Var, TLObject tLObject, boolean z) {
        qo5 qo5Var;
        int i;
        long j;
        int i2;
        qo5 qo5Var2;
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() != null && tLObject != null) {
            qo5Var = ((e) bw1Var).parentLayout;
            if (qo5Var != null) {
                qo5Var2 = ((e) bw1Var).parentLayout;
                if (((ActionBarLayout) qo5Var2).w()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232587, 2, bw1Var.getResourceProvider(), bw1Var.getParentActivity());
                uub.h(wtb.G8, bw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                a8 a8Var = new a8(bw1Var.getParentActivity(), false, false);
                a8Var.j(of6.M0(2131747525, null), 2131232096, null);
                a8Var.setMinimumWidth(160);
                a8Var.setOnClickListener(new r91(this, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(bw1Var.getParentActivity(), false, false);
                a8Var2.j(of6.M0(2131746376, null), 2131232052, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, ld2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                bw1 bw1Var2 = new bw1(bundle);
                bw1Var2.ia = true;
                bw1Var.presentFragmentAsPreviewWithMenu(bw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                bw1Var.p5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (ne2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) bw1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) bw1Var).currentAccount;
                yc4 yc4Var = new yc4(j2, j, 0, "open_channel", null, "channel_rec", null, vc4.g(i2), Utilities.b.nextLong());
                String i3 = vc4.i(i);
                if (i3 != null) {
                    vc4.e.postRunnable(new oc4(i3, yc4Var, (byte) 0));
                }
            }
            bw1Var.presentFragment(new bw1(bundle));
        }
    }

    @Override
    public final void G(ld2 ld2Var) {
        s87 messageObject = ld2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.g6(true);
        bw1 bw1Var = this.a;
        bw1Var.getMessagesStorage().Z1(s87.B0(messageObject.k), messageObject.k);
        bw1Var.getMessagesController().j4.g(messageObject, true, false);
        f(ld2Var, true, false, true);
    }

    @Override
    public final boolean G0(ld2 ld2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean l3 = s87.l3(ld2Var.getMessageObject().k);
        bw1 bw1Var = this.a;
        if (l3) {
            TLRPC.Message message = ld2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = uh3.n(peer2);
            b41 b0 = b41.b0(bw1Var);
            i2 = ((e) bw1Var).currentAccount;
            b0.Q(2131624115, 36, ol.T2(of6.a0(null, null, 2131743726, uh3.k(i2, n)))).k(true);
            return false;
        } else if (!ld2Var.getMessageObject().q()) {
            TLRPC.Message message2 = ld2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = uh3.n(peer);
            b41 b02 = b41.b0(bw1Var);
            i = ((e) bw1Var).currentAccount;
            b02.Q(2131624115, 36, ol.T2(of6.a0(null, null, 2131743727, uh3.k(i, n2)))).k(true);
            return false;
        } else if (!bw1Var.getUserConfig().p()) {
            b41.b0(bw1Var).Q(2131624213, 36, ol.O2(of6.M0(2131743703, null), -1, 2, new uu1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = ne2.M(bw1Var.e, bw1Var.s8, true);
            final cda sendMessagesHelper = bw1Var.getSendMessagesHelper();
            final s87 messageObject = ld2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(s87.B0(messageObject.k)), Integer.valueOf(messageObject.e1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
            tL_messages_toggleTodoCompleted.msg_id = messageObject.e1();
            tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(s87.B0(messageObject.k));
            if (z) {
                tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    cda cdaVar = cda.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final oj7 messagesStorage = cdaVar.getMessagesStorage();
                        s87 s87Var = messageObject;
                        final long B0 = s87.B0(s87Var.k);
                        final int e1 = s87Var.e1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        uq3 uq3Var = messagesStorage.a;
                        final long j = M;
                        uq3Var.c(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.ti7.run():void");
                            }
                        });
                        cdaVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    }
                    ol.d3(new u84(cdaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void G1(ld2 ld2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = ld2Var.getCurrentUser();
        bw1 bw1Var = this.a;
        if (ol.D1(bw1Var.getParentActivity()) && (chat = bw1Var.e) != null && currentUser != null && !ne2.V(chat)) {
            yg7 messagesController = bw1Var.getMessagesController();
            long j = bw1Var.e.id;
            long j2 = currentUser.id;
            zl6 zl6Var = (zl6) messagesController.q1.f(j);
            if (zl6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) zl6Var.f(j2);
            e(ld2Var, chatParticipant);
        }
    }

    @Override
    public final void H(defpackage.ld2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.H(ld2, int, float, float, boolean):void");
    }

    @Override
    public final void I0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        bw1 bw1Var = this.a;
        if (!bw1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) zmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (bw1Var.getParentActivity() != null) {
                if (bw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    ns1 ns1Var = bw1Var.a0;
                    s87 messageObject = ld2Var.getMessageObject();
                    s87 messageObject2 = ld2Var.getMessageObject();
                    dr1 dr1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    j11 j11Var = bw1Var.tc;
                    if (j11Var != null) {
                        j11Var.a(true);
                        bw1Var.tc = null;
                    }
                    if (str != null && ld2Var.getMessageObject() != null) {
                        dr1Var = new dr1(bw1Var, ld2Var.getMessageObject().e1(), str, ld2Var, (byte) 1);
                        bw1Var.tc = dr1Var;
                    } else {
                        bw1Var.tc = null;
                    }
                    ns1Var.v0(keyboardButtonProto, messageObject, messageObject2, dr1Var);
                }
            }
        }
    }

    @Override
    public final void I1(ld2 ld2Var) {
        s87 messageObject = ld2Var.getMessageObject();
        bw1 bw1Var = this.a;
        bw1Var.v5 = messageObject;
        bw1Var.C7();
    }

    @Override
    public final void J0(ld2 ld2Var) {
        int i;
        int i2;
        zr1 zr1Var;
        s87 primaryMessageObject = ld2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            bw1 bw1Var = this.a;
            wr1 wr1Var = bw1Var.A0;
            if (wr1Var != null && (zr1Var = bw1Var.C0) != null && zr1Var.y < 0) {
                for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = bw1Var.A0.getChildAt(childCount);
                    bw1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (childAt instanceof ld2) {
                            if (((ld2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = bw1Var.h7(childAt);
                                break;
                            }
                        } else if (childAt instanceof em1) {
                            i2 = bw1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            bw1Var.Zc(primaryMessageObject, false);
            ek5 ek5Var = bw1Var.P1;
            if (ek5Var != null) {
                ek5Var.f(true);
            }
            if (i >= 0 && ld2Var.getCurrentMessagesGroup() == null) {
                bw1Var.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final hj8 J1() {
        return this.a.Va;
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
    public final void K0(ld2 ld2Var, float f, float f2) {
        this.a.Y5(ld2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void K1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new zl2(str2, str, false), 0, spannableString.length(), 33);
        ol.g(spannableString);
        b41.b0(this.a).i(of6.M0(2131751979, null)).j();
    }

    @Override
    public final void L(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
        t02 t02Var;
        String str;
        bw1 bw1Var = this.a;
        if (!z && (t02Var = bw1Var.c4) != null) {
            s87 messageObject = ld2Var.getMessageObject();
            if (characterStyle instanceof iec) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof fr4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            t02Var.b(messageObject, str);
        }
        bw1Var.m6(characterStyle, z, ld2Var.getMessageObject(), ld2Var);
    }

    @Override
    public final boolean L1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.L1(long):boolean");
    }

    @Override
    public final boolean M() {
        bw1 bw1Var = this.a;
        if (!lhc.B(bw1Var.f) && !lhc.D(bw1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final String M0(ld2 ld2Var) {
        bw1 bw1Var;
        int i;
        if (ld2Var.getMessageObject() != null && (i = (bw1Var = this.a).pc) != 0 && i == ld2Var.getMessageObject().e1() && bw1Var.qc == 3) {
            return bw1Var.sc;
        }
        return null;
    }

    @Override
    public final void M1(ld2 ld2Var, q88 q88Var) {
        TLRPC.Message message;
        if (ld2Var == null) {
            q88Var.run();
            return;
        }
        s87 messageObject = ld2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.n4() || messageObject.Y2()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        q88Var.run();
    }

    @Override
    public final int N() {
        return this.a.g4;
    }

    @Override
    public final void N0(ld2 ld2Var) {
        float f;
        if (ld2Var.getMessageObject().y3()) {
            Q0();
            return;
        }
        bw1 bw1Var = this.a;
        if (!bw1Var.A3 && bw1Var.A0 != null && bw1Var.getParentActivity() != null && bw1Var.fragmentView != null) {
            if (bw1Var.J2 == null) {
                int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
                if (indexOfChild != -1) {
                    ek5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    bw1Var.J2 = x4;
                    x4.u(of6.M0(2131749075, null));
                } else {
                    return;
                }
            }
            s87 messageObject = ld2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = ld2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (ld2Var.getMeasuredHeight() - Math.max(0, ld2Var.getBottom() - ((View) ld2Var.getParent()).getMeasuredHeight())) - ol.M(50.0f);
                } else {
                    float M = ol.M(22.0f);
                    if (!messageObject.O3() && ld2Var.z9 && ld2Var.k9 != null) {
                        f = ol.M(20.0f) + M;
                    } else {
                        f = M;
                    }
                }
                if (bw1Var.w7(ld2Var, f) > ol.M(80.0f)) {
                    bw1Var.J2.x(bw1Var.v7(ld2Var, ld2Var.getForwardNameCenterX()), bw1Var.w7(ld2Var, f) - ol.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void N1(ld2 ld2Var) {
        s87 messageObject = ld2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.Y5();
            messageObject.M1 = true;
            ld2Var.J1();
            ld2Var.requestLayout();
            this.a.D0.M(messageObject, false, false);
        }
    }

    @Override
    public final void O(ld2 ld2Var) {
        s87 primaryMessageObject = ld2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.Zc(primaryMessageObject, false);
    }

    @Override
    public final int P(ld2 ld2Var) {
        cm8 cm8Var;
        bw1 bw1Var = this.a;
        if (bw1Var.wd.f && (cm8Var = bw1Var.Cd) != null && cm8Var.n == ld2Var && cm8Var.a.getWidth() > 0) {
            return bw1Var.Cd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final boolean P0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        s87 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (ld2Var != null && pageBlock != null) {
            bw1 bw1Var = this.a;
            if (bw1Var.getParentActivity() != null && (messageObject = ld2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    mp9 mp9Var = (mp9) arrayList2.get(i);
                    if (mp9Var instanceof zp9) {
                        arrayList.add(((zp9) mp9Var).t0);
                    } else if (mp9Var instanceof lq9) {
                        arrayList.add(((lq9) mp9Var).t0);
                    } else if (mp9Var instanceof rp9) {
                        ArrayList arrayList3 = ((rp9) mp9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((gp9) obj).b);
                        }
                    } else if (mp9Var instanceof dq9) {
                        ArrayList arrayList4 = ((dq9) mp9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((gp9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, bw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new su1(bw1Var, arrayList), null, 0L, 0L, 0L, true, new ru1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final void Q(ld2 ld2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() != null) {
            if (bw1Var.wa == null) {
                s69 s69Var = new s69(bw1Var.getParentActivity());
                bw1Var.wa = s69Var;
                bw1Var.m1.addView(s69Var, sye.e(-1, -1, 48));
            }
            s69 s69Var2 = bw1Var.wa;
            HashMap hashMap = s69Var2.a;
            ArrayList arrayList = s69Var2.c;
            arrayList.clear();
            int i = s69Var2.d;
            xgc h = xgc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = gw6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && yg7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = yg7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !uh3.B(j3)) {
                        if (uh3.D(dialog.id)) {
                            TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !lhc.v(X1) && !lhc.z(X1) && !lhc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !ne2.r0(M0) && ((!M0.gigagroup || ne2.N(M0)) && (!ne2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = s69.b(ld2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && uh3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                r69 r69Var = new r69(s69Var2, ld2Var, arrayList5, new r49(s69Var2, b, (byte) 10));
                r69Var.setBounds(0, 0, s69Var2.getMeasuredWidth(), s69Var2.getMeasuredHeight());
                r69Var.setCallback(s69Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, r69Var);
                }
            }
        }
    }

    @Override
    public final void Q0() {
        bw1 bw1Var = this.a;
        bw1Var.i6();
        UndoView undoView = bw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, bw1Var.l6, null);
    }

    @Override
    public final boolean R1(s87 s87Var) {
        return !this.a.s.containsKey(s87Var);
    }

    @Override
    public final kw1 S() {
        return this.a.Jc;
    }

    @Override
    public final void T(s87 s87Var) {
        this.a.s.put(s87Var, Boolean.TRUE);
    }

    @Override
    public final void T0(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        if (!bw1Var.getMessagesController().f5()) {
            pd pdVar = new pd(3, null, bw1Var.getParentActivity());
            pdVar.q(200L);
            bw1Var.getMessagesController().R0(new st(this, pdVar, ld2Var, (byte) 10));
            return;
        }
        if (ld2Var.getMessageObject() != null) {
            ld2Var.getMessageObject().t2 = Boolean.FALSE;
        }
        ld2Var.L3();
    }

    @Override
    public final void T1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        s87 messageObject;
        if (chat == null) {
            return;
        }
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        if (!aVar.B() && !bw1Var.b8()) {
            if (!z && chat.signature_profiles && (messageObject = ld2Var.getMessageObject()) != null && s87.B0(messageObject.k) != 1271266957) {
                bw1Var.Ea(uh3.n(messageObject.k.from_id));
                return;
            } else {
                j(ld2Var, chat, i, z);
                return;
            }
        }
        bw1Var.Ra(ld2Var, f, f2, true);
    }

    @Override
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        er1 er1Var;
        int i;
        mi7 mi7Var;
        s87 messageObject = ld2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            bw1 bw1Var = this.a;
            j11 j11Var = bw1Var.tc;
            if (j11Var != null) {
                j11Var.a(true);
                bw1Var.tc = null;
            }
            if (ld2Var.getMessageObject() == null) {
                bw1Var.tc = null;
                er1Var = null;
            } else {
                er1Var = new er1(bw1Var, ld2Var.getMessageObject().e1(), ld2Var, (byte) 1);
                bw1Var.tc = er1Var;
            }
            i = ((e) this.a).currentAccount;
            b3b v = b3b.v(i, false);
            Objects.requireNonNull(er1Var);
            ap1 ap1Var = new ap1(er1Var, (byte) 10);
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            rtb F = b3b.F();
            if (messageObject != null && context != null) {
                long B0 = s87.B0(messageObject.k);
                int e1 = messageObject.e1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = yg7.s1(v.a).j1(B0);
                tL_inputInvoiceMessage.msg_id = e1;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                JSONObject u = ux0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                mi7Var = new mi7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new yu0(v, messageObject, tL_inputInvoiceMessage, ap1Var, (byte) 22)), (byte) 20);
            } else {
                mi7Var = null;
            }
            if (mi7Var != null) {
                er1Var.b = mi7Var;
                er1Var.d();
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
                    TLRPC.TL_message O5 = bw1.O5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        O5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        O5.attachPath = message.attachPath;
                    }
                    O5.media = tL_messageExtendedMedia.media;
                    O5.noforwards = true;
                    arrayList.add(new s87(messageObject.K1, O5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer r0 = PhotoViewer.r0();
                bw1 bw1Var2 = this.a;
                r0.T1(null, bw1Var2, bw1Var2.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
            }
        }
    }

    @Override
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(ld2Var, reactionCount, z, f, f2);
    }

    @Override
    public final void U1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        bw1 bw1Var = this.a;
        bw1Var.getSendMessagesHelper().m0(true, ld2Var.getMessageObject(), keyboardInlineButton, null, null, bw1Var);
    }

    @Override
    public final boolean V1(ld2 ld2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        vc0 b;
        int i2;
        rs1 rs1Var;
        qs1 qs1Var;
        if (!i()) {
            return false;
        }
        bw1 bw1Var = this.a;
        if (bw1Var.e != null && (((rs1Var = bw1Var.d1) == null || rs1Var.getVisibility() != 0) && ((qs1Var = bw1Var.T) == null || qs1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = bw1Var.e;
        if (chat != null && ((bw1Var.s4 == 0 || bw1Var.x4) && (!ne2.T(chat) || bw1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        bd0[] bd0VarArr = new bd0[r2 + 2 + r4];
        bd0VarArr[0] = bd0.d;
        bd0VarArr[1] = bd0.h;
        if (r2 != 0) {
            bd0VarArr[2] = bd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            bd0VarArr[c] = bd0.r;
        }
        TLRPC.UserFull Y1 = bw1Var.getMessagesController().Y1(user.id);
        if (Y1 == null) {
            i = ((e) bw1Var).classGuid;
            b = vc0.b(user, i, bd0VarArr);
        } else {
            b = vc0.c(user, Y1, bd0VarArr);
            if (!pk4.i(b)) {
                i2 = ((e) bw1Var).classGuid;
                b = vc0.b(user, i2, bd0VarArr);
            }
        }
        if (pk4.i(b)) {
            pk4.t().J((ViewGroup) bw1Var.fragmentView, bw1Var.Da, b, new pe(this, ld2Var, user, (byte) 15));
            return true;
        }
        by5 K = by5.K(bw1Var, ld2Var);
        K.b(2131232274, of6.M0(2131747500, null), new Runnable(this) {
            public final lv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                lv1 lv1Var = this.b;
                switch (b2) {
                    case 0:
                        lv1Var.n(user2, false);
                        return;
                    case 1:
                        lv1Var.c(user2);
                        return;
                    default:
                        lv1Var.a.Ca(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232121, of6.M0(2131745316, null), new po1(this, ld2Var, user, (byte) 7), false);
        K.l(2131232230, of6.M0(2131748352, null), new Runnable(this) {
            public final lv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                lv1 lv1Var = this.b;
                switch (b2) {
                    case 0:
                        lv1Var.n(user2, false);
                        return;
                    case 1:
                        lv1Var.c(user2);
                        return;
                    default:
                        lv1Var.a.Ca(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232362, of6.M0(2131753743, null), new Runnable(this) {
            public final lv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                lv1 lv1Var = this.b;
                switch (b2) {
                    case 0:
                        lv1Var.n(user2, false);
                        return;
                    case 1:
                        lv1Var.c(user2);
                        return;
                    default:
                        lv1Var.a.Ca(user2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -ol.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        boolean z = true;
        if (!aVar.B() && !bw1Var.b8()) {
            if (ld2Var != null && ld2Var.getMessageObject() != null && ld2Var.getMessageObject().q4()) {
                q1(ld2Var, 10);
                return;
            }
            if (!ne2.c0(bw1Var.e) && !bw1Var.j8()) {
                z = false;
            }
            n(user, z);
            return;
        }
        bw1Var.Ra(ld2Var, f, f2, true);
    }

    @Override
    public final boolean W1(ld2 ld2Var) {
        s87 messageObject;
        if (ld2Var == null) {
            messageObject = null;
        } else {
            messageObject = ld2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            bw1 bw1Var = this.a;
            if (bw1Var.g4 != 1 && !bw1Var.Z7() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void X0(ld2 ld2Var) {
        s87 s87Var;
        long j;
        int i;
        ArrayList arrayList;
        kg2 kg2Var;
        n87 n87Var;
        int i2;
        bw1 bw1Var = this.a;
        s69 s69Var = bw1Var.wa;
        if (s69Var != null) {
            HashMap hashMap = s69Var.a;
            r69 r69Var = (r69) hashMap.get(s69.b(ld2Var));
            t31 t31Var = null;
            if (r69Var != null) {
                s87Var = r69Var.F;
            } else {
                s87Var = null;
            }
            r69 r69Var2 = (r69) bw1Var.wa.a.get(s69.b(ld2Var));
            if (r69Var2 != null && (i2 = r69Var2.S) != -1) {
                j = r69Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (s87Var != null && j != 0) {
                Activity parentActivity = bw1Var.getParentActivity();
                i = ((e) bw1Var).currentAccount;
                boolean z = false;
                if (!qj.h(parentActivity, i, j, false)) {
                    if (s87Var.c1() != 0 && (n87Var = (n87) bw1Var.P6.f(s87Var.c1())) != null) {
                        arrayList = n87Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = ig4.t(s87Var);
                    }
                    if (j == xgc.h(xgc.t0).n) {
                        z = true;
                    }
                    long j2 = j;
                    kg2 kg2Var2 = new kg2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        kg2Var2.run();
                        kg2Var = null;
                    } else {
                        kg2Var = kg2Var2;
                    }
                    t31Var = b41.v(bw1Var.getParentActivity(), bw1Var, null, 1, j2, 1, bw1Var.getThemedColor(wtb.wj), bw1Var.getThemedColor(wtb.yj), 5000, false, kg2Var);
                    t31Var.k = true;
                    t31Var.k(t31Var.e instanceof e31);
                }
            }
            r69 r69Var3 = (r69) hashMap.get(s69.b(ld2Var));
            if (r69Var3 != null) {
                if (t31Var == null) {
                    r69Var3.S = -1;
                    r69Var3.d();
                    return;
                }
                x21 x21Var = t31Var.e;
                if (!(x21Var instanceof a31)) {
                    r69Var3.d();
                    return;
                }
                a31 a31Var = (a31) x21Var;
                r69Var3.X = a31Var;
                a31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = r69Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(r69Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final void Y(int i) {
        CharSequence O2;
        int i2;
        SpannableStringBuilder T2;
        int i3;
        bw1 bw1Var = this.a;
        try {
            if (i == 0) {
                bw1Var.t5();
                mt1 mt1Var = bw1Var.O3;
                if (mt1Var != null) {
                    mt1Var.l(0L, 84, null, new uu1(this, (byte) 1));
                    bw1Var.O3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = of6.x(bw1Var.getMessagesController().I3, true);
                if (bw1Var.getMessagesController().I3 > 0) {
                    i3 = ((e) bw1Var).currentAccount;
                    T2 = ol.T2(of6.G(r8c.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) bw1Var).currentAccount;
                    T2 = ol.T2(of6.G(r8c.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                b41.b0(bw1Var).G(2131624297, 6, T2).k(true);
                bw1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = of6.x(bw1Var.getMessagesController().I3, true);
                b41 b0 = b41.b0(bw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) ol.T2(of6.G(bw1Var.getMessagesController().H3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    O2 = ol.O2(of6.M0(2131743609, null), -1, 0, new uu1(this, (byte) 2), null);
                } else if (bw1Var.getMessagesController().I3 <= 0) {
                    O2 = "";
                } else {
                    O2 = ol.O2(of6.a0(null, null, 2131743608, x2), -1, 0, new uu1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(O2);
                b0.getClass();
                a31 a31Var = new a31(b0.X(), b0.c);
                a31Var.g(2131624297, 36, 36, new String[0]);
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
                a31Var.b.setText(append2);
                a31Var.b.setSingleLine(false);
                a31Var.b.setMaxLines(6);
                b0.b(a31Var, 7000).k(true);
                vx0.APP_ERROR.a();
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
    public final void Z0(defpackage.ld2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.Z0(ld2):void");
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        bw1 bw1Var = this.a;
        ns1 ns1Var = bw1Var.a0;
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
            String K = ne2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                bw1Var.a0.setFieldText(spannableStringBuilder);
                ol.e3(new uu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final CharacterStyle a0(ld2 ld2Var) {
        bw1 bw1Var;
        int i;
        if (ld2Var.getMessageObject() != null && (i = (bw1Var = this.a).pc) != 0 && i == ld2Var.getMessageObject().e1() && bw1Var.qc == 1) {
            return bw1Var.rc;
        }
        return null;
    }

    @Override
    public final void a2(ld2 ld2Var, float f, float f2) {
        s87 messageObject = ld2Var.getMessageObject();
        int i = messageObject.D;
        bw1 bw1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(bw1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(uh3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.e1();
                pd pdVar = new pd(3, null, bw1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = bw1Var.getMessagesController().l4.G3.f();
                pdVar.setOnCancelListener(new eu0(this, bw1Var.getConnectionsManager().sendRequest(getgroupcall, new fo0(this, pdVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                pdVar.q(600L);
                return;
            }
            TLRPC.User user = bw1Var.f;
            if (user != null) {
                boolean I4 = messageObject.I4();
                TLRPC.UserFull userFull = bw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                arc.m(user, I4, i2, bw1Var.getParentActivity(), bw1Var.getMessagesController().Y1(bw1Var.f.id), bw1Var.getAccountInstance());
                return;
            }
            return;
        }
        bw1Var.Y5(ld2Var, true, false, f, f2, messageObject.I3(), false, false);
    }

    @Override
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) bw1Var).actionBar;
            if (!aVar2.B() && !bw1Var.b8()) {
                z = ((e) bw1Var).inPreviewMode;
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
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
        s87 messageObject = ld2Var.getMessageObject();
        if (messageObject != null) {
            int a = sn8.a(messageObject);
            boolean a2 = a0e.a(a, 7);
            bw1 bw1Var = this.a;
            if (a2) {
                b41.b0(bw1Var).Q(2131624007, 36, sn8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                bw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                ld2Var.c0(true);
            } else if (bw1Var.getParentActivity() != null) {
                if (bw1Var.C2 == null) {
                    int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ek5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    bw1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<kd2> pollButtons = ld2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        kd2 kd2Var = pollButtons.get(i4);
                        float y = ((ld2Var.getY() + kd2Var.b) - ol.M(4.0f)) - bw1Var.R9;
                        bw1Var.F2 = ol.M(13.3f) + kd2Var.a;
                        int A = z00.A(6.0f, kd2Var.b, i3);
                        bw1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = bw1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        bw1Var.A0.A0(0, (int) f, null);
                        bw1Var.E2 = ld2Var;
                        return;
                    }
                }
                bw1Var.qc(ld2Var, i, i2, i3);
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        bw1 bw1Var = this.a;
        ns1 ns1Var = bw1Var.a0;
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
            String p = lhc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(ig4.o(lhc.k(user, false), " "));
                spannableString.setSpan(new iec(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            bw1Var.a0.setFieldText(spannableStringBuilder);
            ol.e3(new uu1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final boolean c0() {
        boolean z;
        bw1 bw1Var = this.a;
        if (!bw1Var.b8()) {
            z = ((e) bw1Var).inPreviewMode;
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
    public final void d0(s87 s87Var) {
        if (s87.K4(s87Var.k)) {
            this.a.Eb(s87Var, true);
        }
    }

    @Override
    public final void d2() {
        this.a.P7();
    }

    public final void e(ld2 ld2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        rtb rtbVar;
        TLRPC.User currentUser = ld2Var.getCurrentUser();
        bw1 bw1Var = this.a;
        bw1Var.getUserConfig().f();
        if (ol.D1(bw1Var.getParentActivity()) && (chat = bw1Var.e) != null && currentUser != null && !ne2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == bw1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == bw1Var.getUserConfig().e()) {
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
                Activity parentActivity = bw1Var.getParentActivity();
                i = ((e) bw1Var).currentAccount;
                rtbVar = ((e) bw1Var).resourceProvider;
                opb.b(parentActivity, i, -bw1Var.e.id, currentUser, str2, z6, z7, z3, rtbVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == bw1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (ne2.T(bw1Var.e)) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                bw1Var.getMessagesController();
                tL_channels_getParticipant.channel = yg7.i1(bw1Var.e);
                tL_channels_getParticipant.participant = bw1Var.getMessagesController().j1(currentUser.id);
                bw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new pc((byte) 0), new gg2(this, ld2Var, (byte) 7));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = bw1Var.getParentActivity();
            i = ((e) bw1Var).currentAccount;
            rtbVar = ((e) bw1Var).resourceProvider;
            opb.b(parentActivity2, i, -bw1Var.e.id, currentUser, str2, z62, z72, z3, rtbVar);
        }
    }

    @Override
    public final void e2(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        bw1Var.Wa.k(ld2Var, bw1Var, true);
        bw1Var.A0.M0(false);
    }

    public final void f(ld2 ld2Var, boolean z, boolean z2, boolean z3) {
        s87 primaryMessageObject;
        int i;
        int i2;
        zr1 zr1Var;
        if (ld2Var == null || (primaryMessageObject = ld2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        bw1 bw1Var = this.a;
        wr1 wr1Var = bw1Var.A0;
        if (wr1Var != null && (zr1Var = bw1Var.C0) != null && zr1Var.y < 0) {
            for (int childCount = wr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = bw1Var.A0.getChildAt(childCount);
                bw1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (childAt instanceof ld2) {
                        if (((ld2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = bw1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof em1) {
                        i2 = bw1Var.h7(childAt);
                        break;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && ld2Var.getCurrentMessagesGroup() == null) {
            zr1 zr1Var2 = bw1Var.C0;
            if (z3) {
                bw1Var.A0.getClass();
                zr1Var2.h1(RecyclerView.S(ld2Var), ld2Var.getTop() - ((int) bw1Var.R9), false);
            } else {
                zr1Var2.g1(i, i2);
            }
        }
        bw1Var.c1 = z2;
        bw1Var.Zc(primaryMessageObject, false);
        bw1Var.c1 = false;
    }

    @Override
    public final void f1(ld2 ld2Var, float f, float f2) {
        r69 r69Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        s69 s69Var = this.a.wa;
        if (s69Var != null && (r69Var = (r69) s69Var.a.get(s69.b(ld2Var))) != null) {
            o69[] o69VarArr = r69Var.x;
            RectF rectF = r69Var.r;
            if (r69Var.N) {
                float f4 = (f - rectF.left) + r69Var.V;
                float f5 = (f2 - rectF.top) + r69Var.W;
                int floor = (int) Math.floor((f4 - (ol.M(9.0f) - (ol.M(11.0f) / 2.0f))) / ol.M(53.0f));
                if ((-ol.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = yze.b(floor, 0, o69VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (r69Var.S != i) {
                    r69Var.a.performHapticFeedback(3, 1);
                    r69Var.S = i;
                    for (int i2 = 0; i2 < o69VarArr.length; i2++) {
                        o69 o69Var = o69VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (o69Var.p != z) {
                            ValueAnimator valueAnimator = o69Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            o69Var.p = z;
                            float f7 = o69Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            o69Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            o69Var.n.addUpdateListener(o69Var);
                            o69Var.n.setInterpolator(q69.a);
                            o69Var.n.start();
                        }
                        o69 o69Var2 = o69VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (o69Var2.m != z2) {
                            ValueAnimator valueAnimator2 = o69Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            o69Var2.m = z2;
                            float f8 = o69Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            o69Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            o69Var2.k.addUpdateListener(o69Var2);
                            o69Var2.k.setInterpolator(q69.a);
                            o69Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final void g0(String str) {
        bw1 bw1Var = this.a;
        rs1 rs1Var = bw1Var.d1;
        if (rs1Var == null || rs1Var.getVisibility() != 0) {
            qs1 qs1Var = bw1Var.T;
            if ((qs1Var == null || qs1Var.getVisibility() != 0) && bw1Var.a0 != null && str != null && str.length() > 0) {
                ns1 ns1Var = bw1Var.a0;
                ns1Var.setFieldText("@" + str + " ");
                bw1Var.a0.o1();
            }
        }
    }

    @Override
    public final void h() {
        org.telegram.messenger.a.t();
        boolean z = d21.a;
        org.telegram.messenger.a.q();
        k11.u(this.a.getParentActivity(), d21.g);
    }

    @Override
    public final void h0(ld2 ld2Var, int i) {
        boolean z = ld2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        bw1 bw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) ld2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (bw1Var.l6 != j) {
                bw1Var.presentFragment(bw1.ga(j));
            } else {
                bw1Var.p1.e(false, false);
            }
        }
        if (ld2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            bw1Var.presentFragment(ProfileActivity.Q2(((TLRPC.TL_messageMediaGiveawayResults) ld2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void h1(ld2 ld2Var) {
        cm8 cm8Var = this.a.Cd;
        if (cm8Var != null && cm8Var.n == ld2Var) {
            cm8Var.x.getClass();
        }
    }

    @Override
    public final void h2(ld2 ld2Var, boolean z, boolean z2) {
        f(ld2Var, z, true, z2);
    }

    public final boolean i() {
        bw1 bw1Var = this.a;
        if (!lhc.D(bw1Var.f)) {
            TLRPC.Chat chat = bw1Var.e;
            if (chat != null) {
                if (ne2.T(chat) && !bw1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean i1() {
        bw1 bw1Var = this.a;
        if (bw1Var.m1.getMeasuredWidth() > bw1Var.m1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i2(int i) {
        boolean z;
        qo5 qo5Var;
        qo5 qo5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        bw1 bw1Var = this.a;
        z = ((e) bw1Var).inPreviewMode;
        if (z && bw1Var.ia) {
            qo5Var = ((e) bw1Var).parentLayout;
            if (qo5Var != null) {
                qo5Var2 = ((e) bw1Var).parentLayout;
                ((ActionBarLayout) qo5Var2).p();
            }
            return true;
        }
        return !b();
    }

    public final void j(defpackage.ld2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.j(ld2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void j0(ld2 ld2Var) {
        s87 messageObject = ld2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = of6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = of6.M0(2131746308, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            s87.d(spannableStringBuilder, false);
            n87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
            bw1 bw1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((k87) arrayList.get(i)).l & 1) != 0) {
                        s87 s87Var = (s87) currentMessagesGroup.d.get(i);
                        if (s87Var != messageObject) {
                            int childCount = bw1Var.A0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = bw1Var.A0.getChildAt(i2);
                                if (childAt instanceof ld2) {
                                    ld2 ld2Var2 = (ld2) childAt;
                                    if (s87Var.T(ld2Var2.getMessageObject())) {
                                        ld2Var = ld2Var2;
                                    }
                                }
                            }
                            messageObject = s87Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            bw1Var.lc(messageObject, spannableStringBuilder, 1);
            ld2Var.K3(1, false, true);
        }
    }

    @Override
    public final boolean j1(s87 s87Var) {
        ku1 ku1Var;
        bw1 bw1Var = this.a;
        if (bw1Var.Ab == 0 || s87Var.e1() != bw1Var.Ab || s87.B0(s87Var.k) != bw1Var.l6 || bw1Var.g4 != 0) {
            if ((s87.B0(s87Var.k) == 1271266957 || ((ku1Var = bw1Var.D0) != null && ku1Var.O)) && bw1Var.g4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean j2(ld2 ld2Var, s87 s87Var) {
        gn1 gn1Var;
        kg2 kg2Var;
        boolean z;
        rtb rtbVar;
        long j;
        s3a s3aVar;
        int i;
        boolean z2;
        int i2;
        t3a t3aVar;
        int i3;
        float f;
        ek5 ek5Var;
        int i4;
        t02 t02Var;
        boolean z3;
        long j2;
        t02 t02Var2;
        ArrayList arrayList = null;
        if (!s87Var.R4() && !s87Var.f4()) {
            if (!s87.Q4(s87Var.k) && !s87Var.g4()) {
                if (s87Var.I3()) {
                    MediaController y = MediaController.y();
                    ArrayList G = this.a.D0.G();
                    bw1 bw1Var = this.a;
                    long j3 = bw1Var.d7;
                    boolean z4 = !bw1Var.D0.O;
                    if (bw1Var.x4) {
                        long c = bw1Var.c();
                        z3 = z4;
                        j2 = c;
                    } else {
                        z3 = z4;
                        j2 = 0;
                    }
                    boolean p0 = y.p0(G, s87Var, j3, z3, null, j2);
                    if (p0 && (t02Var2 = this.a.c4) != null) {
                        t02Var2.a(s87Var, "open_media", vc4.f(s87Var), null, true);
                    }
                    return p0;
                }
            } else {
                boolean U = MediaController.y().U(s87Var);
                MediaController y2 = MediaController.y();
                if (U) {
                    arrayList = this.a.j6(s87Var, false);
                }
                y2.t0(arrayList, false);
                if (U && (t02Var = this.a.c4) != null) {
                    t02Var.a(s87Var, "open_media", vc4.f(s87Var), null, true);
                }
                return U;
            }
        } else {
            u3a u3aVar = this.a.ya;
            if (u3aVar == null || u3aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!s87Var.O3()) {
                            b41.b0(this.a).w(2131232815, of6.M0(2131743151, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new u3a(this.a.getParentActivity());
                u3a u3aVar2 = this.a.ya;
                if (!s87Var.O3()) {
                    gn1Var = this.a.Eb(s87Var, true);
                } else {
                    gn1Var = null;
                }
                if (!s87Var.O3()) {
                    kg2Var = this.a.Db(s87Var);
                } else {
                    kg2Var = null;
                }
                Activity activity = u3aVar2.a;
                s3a s3aVar2 = u3aVar2.c;
                u3aVar2.Y = gn1Var;
                u3aVar2.Z = kg2Var;
                t3a t3aVar2 = u3aVar2.O;
                if (t3aVar2 != null) {
                    s3aVar2.removeView(t3aVar2);
                    u3aVar2.O = null;
                }
                u3aVar2.P = ld2Var;
                s87 messageObject = ld2Var.getMessageObject();
                u3aVar2.N = messageObject;
                if (messageObject != null && messageObject.g4()) {
                    z = true;
                } else {
                    z = false;
                }
                u3aVar2.T = z;
                ld2 ld2Var2 = u3aVar2.P;
                if (ld2Var2 != null) {
                    rtbVar = ld2Var2.getResourcesProvider();
                } else {
                    rtbVar = null;
                }
                u3aVar2.M = rtbVar;
                if (u3aVar2.P != null) {
                    u3aVar2.U = 0.0f;
                    u3aVar2.V = ld2Var.n;
                    if (ld2Var.getParent() instanceof View) {
                        View view = (View) ld2Var.getParent();
                        u3aVar2.U = view.getY() + u3aVar2.U;
                        u3aVar2.V = view.getY() + u3aVar2.V;
                    }
                    int width = u3aVar2.P.getWidth();
                    int height = u3aVar2.P.getHeight();
                    if (u3aVar2.T) {
                        height = Math.min(ol.M(360.0f), Math.min(width, ol.q.y));
                    }
                    u3aVar2.L = height - u3aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / ol.p);
                    j = 0;
                    int i5 = height;
                    s3aVar = s3aVar2;
                    t3a t3aVar3 = new t3a(u3aVar2, u3aVar2.getContext(), xgc.t0, u3aVar2.P.getResourcesProvider(), width, i5);
                    u3aVar2.O = t3aVar3;
                    u3aVar2.P.u0(t3aVar3);
                    u3aVar2.O.t0(u3aVar2.P);
                    u3aVar2.O.setDelegate(new lpf((byte) 25));
                    t3a t3aVar4 = u3aVar2.O;
                    s87 s87Var2 = u3aVar2.N;
                    n87 currentMessagesGroup = u3aVar2.P.getCurrentMessagesGroup();
                    ld2 ld2Var3 = u3aVar2.P;
                    t3aVar4.z3(s87Var2, currentMessagesGroup, ld2Var3.G, ld2Var3.F, false, false);
                    if (!u3aVar2.T) {
                        l50 l50Var = new l50();
                        u3aVar2.W = l50Var;
                        t3a t3aVar5 = u3aVar2.O;
                        l50Var.i = t3aVar5;
                        t3aVar5.Mc = l50Var;
                        if (t3aVar5.getSeekBarWaveform() != null) {
                            h4a seekBarWaveform = u3aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = u3aVar2.s;
                            ld2 ld2Var4 = seekBarWaveform.n;
                            if (ld2Var4 != null) {
                                ld2Var4.invalidate();
                            }
                        }
                    }
                    u3aVar2.I = false;
                    s3aVar.addView(u3aVar2.O, new FrameLayout.LayoutParams(u3aVar2.P.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    s3aVar = s3aVar2;
                    i = 360;
                }
                TextureView textureView = u3aVar2.Q;
                if (textureView != null) {
                    s3aVar.removeView(textureView);
                    u3aVar2.Q = null;
                }
                if (u3aVar2.T) {
                    u3aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    u3aVar2.Q = textureView2;
                    s3aVar.addView(textureView2, 0, sye.c(i, i));
                }
                llc llcVar = MediaController.y().j0;
                if (llcVar != null) {
                    llcVar.f0();
                }
                llc llcVar2 = u3aVar2.x;
                if (llcVar2 != null) {
                    llcVar2.f0();
                    u3aVar2.x.l0();
                    u3aVar2.x = null;
                }
                ld2 ld2Var5 = u3aVar2.P;
                if (ld2Var5 != null && ld2Var5.getMessageObject() != null) {
                    pe4.H(u3aVar2.P.getMessageObject().K1);
                    File J = pe4.J(u3aVar2.P.getMessageObject().F0());
                    if (J != null && !J.exists()) {
                        J = new File(J.getPath() + ".enc");
                    }
                    if (J == null || !J.exists()) {
                        pe4.H(u3aVar2.P.getMessageObject().K1);
                        J = pe4.O(u3aVar2.P.getMessageObject().k, false, true);
                        if (J != null && !J.exists()) {
                            J = new File(J.getPath() + ".enc");
                        }
                    }
                    if ((J == null || !J.exists()) && u3aVar2.P.getMessageObject().k.attachPath != null) {
                        J = new File(u3aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (J != null && J.exists()) {
                        llc llcVar3 = new llc();
                        u3aVar2.x = llcVar3;
                        llcVar3.K = new xt8(u3aVar2, (byte) 13);
                        if (u3aVar2.W != null) {
                            llcVar3.L = new fw8(u3aVar2, (byte) 12);
                        }
                        if (u3aVar2.T) {
                            llcVar3.z0(u3aVar2.Q);
                        }
                        u3aVar2.x.i0(Uri.fromFile(J), "other");
                        u3aVar2.x.g0();
                        ev3 ev3Var = u3aVar2.F;
                        if (ev3Var != null) {
                            ev3Var.s = u3aVar2.x;
                            ev3Var.a();
                        }
                    }
                    bw1 bw1Var2 = this.a;
                    bw1Var2.showDialog(bw1Var2.ya);
                    return false;
                }
                ek5 ek5Var2 = u3aVar2.y;
                if (ek5Var2 != null) {
                    s3aVar.removeView(ek5Var2);
                    u3aVar2.y = null;
                }
                s87 s87Var3 = u3aVar2.N;
                if (s87Var3 != null && s87Var3.O3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                s87 s87Var4 = u3aVar2.N;
                if (s87Var4 != null && s87.B0(s87Var4.k) != xgc.h(u3aVar2.N.K1).e()) {
                    ek5 ek5Var3 = new ek5(activity, 3);
                    u3aVar2.y = ek5Var3;
                    ek5Var3.q(true);
                    if (z2) {
                        long B0 = s87.B0(u3aVar2.N.k);
                        int i6 = (B0 > j ? 1 : (B0 == j ? 0 : -1));
                        s87 s87Var5 = u3aVar2.N;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User X1 = yg7.s1(s87Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = lhc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = yg7.s1(s87Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        ek5 ek5Var4 = u3aVar2.y;
                        if (u3aVar2.T) {
                            i4 = 2131743231;
                        } else {
                            i4 = 2131743152;
                        }
                        ek5Var4.u(ol.T2(of6.a0(null, null, i4, str)));
                    } else {
                        ek5 ek5Var5 = u3aVar2.y;
                        if (u3aVar2.T) {
                            i3 = 2131743232;
                        } else {
                            i3 = 2131743153;
                        }
                        ek5Var5.u(ol.T2(of6.M0(i3, null)));
                    }
                    u3aVar2.y.r(12.0f);
                    ek5 ek5Var6 = u3aVar2.y;
                    if (!z2 && !u3aVar2.P.G) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    ek5Var6.setPadding(ol.M(f), 0, 0, 0);
                    boolean z5 = u3aVar2.T;
                    ek5 ek5Var7 = u3aVar2.y;
                    if (z5) {
                        ek5Var7.p(0.5f, 0.0f);
                        ek5Var = u3aVar2.y;
                        ek5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ek5Var7.p(0.0f, ol.M(34.0f));
                        ek5Var = u3aVar2.y;
                        ek5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ek5Var.v(14.0f);
                    ek5 ek5Var8 = u3aVar2.y;
                    ek5Var8.h = ek5.a(ek5Var8.getText(), u3aVar2.y.getTextPaint());
                    boolean z6 = u3aVar2.T;
                    ek5 ek5Var9 = u3aVar2.y;
                    ld2 ld2Var6 = u3aVar2.P;
                    if (z6) {
                        s3aVar.addView(ek5Var9, sye.d((int) ((ld2Var6.getWidth() / ol.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((u3aVar2.P.getHeight() + u3aVar2.L) / ol.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        s3aVar.addView(ek5Var9, sye.d((int) ((ld2Var6.getWidth() / ol.p) * 0.6f), 150.0f, 17, ((((u3aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + u3aVar2.P.getBoundsLeft()) / ol.p) + 1.0f, ((-75.0f) - ((u3aVar2.P.getHeight() / ol.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    u3aVar2.y.w();
                }
                TextView textView = u3aVar2.E;
                if (textView != null) {
                    s3aVar.removeView(textView);
                    u3aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                u3aVar2.E = textView2;
                textView2.setTextColor(-1);
                u3aVar2.E.setTypeface(ol.o());
                boolean o = wtb.I.o();
                TextView textView3 = u3aVar2.E;
                if (o) {
                    textView3.setBackground(wtb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(wtb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                u3aVar2.E.setPadding(ol.M(12.0f), ol.M(6.0f), ol.M(12.0f), ol.M(6.0f));
                d5f.a(u3aVar2.E);
                TextView textView4 = u3aVar2.E;
                if (z2) {
                    i2 = 2131743157;
                } else {
                    i2 = 2131743154;
                }
                textView4.setText(of6.M0(i2, null));
                u3aVar2.E.setOnClickListener(new q3a(u3aVar2, (byte) 1));
                s3aVar.addView(u3aVar2.E, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (t3aVar = u3aVar2.O) != null && t3aVar.getMessageObject() != null && u3aVar2.O.getMessageObject().k != null) {
                    u3aVar2.O.getMessageObject().k.media_unread = false;
                    u3aVar2.O.invalidate();
                }
                bw1 bw1Var22 = this.a;
                bw1Var22.showDialog(bw1Var22.ya);
                return false;
            }
        }
        return false;
    }

    public final void k(ld2 ld2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, ld2Var.getMessageObject(), null)) {
                eVar.presentFragment(new bw1(bundle));
            }
        }
    }

    @Override
    public final boolean k0(defpackage.ld2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.k0(ld2, boolean):boolean");
    }

    @Override
    public final boolean k1(ld2 ld2Var, int i) {
        bw1 bw1Var = this.a;
        if (bw1Var.pc != 0 && ld2Var.getMessageObject() != null && bw1Var.pc == ld2Var.getMessageObject().e1() && bw1Var.qc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void k2() {
        bw1 bw1Var = this.a;
        if (bw1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", bw1Var.l6);
            bundle.putInt("start_from", 10);
            bw1Var.presentFragment(new cq6(bundle, bw1Var.p1.getSharedMediaPreloader()));
            return;
        }
        b41.b0(bw1Var).Q(2131624213, 36, ol.O2(of6.H(',', "UnlockSimilarChannelsPremium", bw1Var.getMessagesController().l4.b2.f()), -1, 0, new uu1(this, (byte) 4), null)).j();
    }

    @Override
    public final void l(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        bw1Var.getNotificationCenter().k(ds7.o3, Long.valueOf(bw1Var.l6), ld2Var);
    }

    @Override
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        bw1 bw1Var = this.a;
        if (!bw1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) zmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) zmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (bw1Var.getParentActivity() != null) {
                if (bw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || zmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        ky0 ky0Var = new ky0(1, (rtb) bw1Var.Da, (Context) bw1Var.getParentActivity(), false);
                        ky0Var.F();
                        ky0Var.O = str;
                        ky0Var.P = false;
                        ky0Var.Q = true;
                        CharSequence[] charSequenceArr = {of6.M0(2131751724, null)};
                        vh vhVar = new vh(bw1Var, str, (byte) 3);
                        ky0Var.L = charSequenceArr;
                        ky0Var.K = vhVar;
                        bw1Var.showDialog(ky0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        bw1Var.oa(null, tL_inlineButtonTypeUrl.url, true, ld2Var, ld2Var.getMessageObject());
                        try {
                            ld2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void l1(ld2 ld2Var, boolean z) {
        f(ld2Var, z, false, false);
    }

    @Override
    public final zrb l2() {
        return this.a.w9;
    }

    public final void m(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override
    public final void m2(ld2 ld2Var) {
        this.a.La(ld2Var);
    }

    public final void n(TLRPC.User user, boolean z) {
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
                bw1 bw1Var = this.a;
                TLRPC.User user2 = bw1Var.f;
                if (user2 != null && user2.id == j && bw1Var.g4 == 0 && bw1Var.p1 != null) {
                    i3 = ((e) bw1Var).currentAccount;
                    if (os0.f0(i3, user.id) != null) {
                        bw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) bw1Var).currentAccount;
                    os0 f0 = os0.f0(i, user.id);
                    if (f0 != null) {
                        bw1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = bw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.y3(i4);
                Activity parentActivity = bw1Var.getParentActivity();
                i2 = ((e) bw1Var).classGuid;
                ol.h3(parentActivity, i2);
                bw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
        s87 messageObject;
        TLRPC.TL_factCheck R0;
        String str;
        bw1 bw1Var = this.a;
        ek5 ek5Var = bw1Var.P1;
        if (ek5Var != null) {
            ek5Var.f(true);
        }
        if (bw1Var.getParentActivity() != null && (messageObject = ld2Var.getMessageObject()) != null && (R0 = messageObject.R0()) != null && R0.country != null) {
            try {
                str = new Locale("", R0.country).getDisplayCountry(of6.D0().y);
            } catch (Exception e) {
                ue4.g(e, true);
                str = R0.country;
            }
            ek5 ek5Var2 = new ek5(bw1Var.getParentActivity(), 3);
            ek5Var2.q(true);
            ek5Var2.L = Layout.Alignment.ALIGN_NORMAL;
            ek5Var2.d = -1L;
            ek5Var2.U = true;
            ek5Var2.e = true;
            ek5Var2.r(12.0f);
            bw1Var.P1 = ek5Var2;
            ek5Var2.r0 = new kk1(this, ek5Var2, (byte) 22);
            ek5Var2.u(ol.T2(of6.a0(null, null, 2131750805, str)));
            bw1Var.P1.l(bw1Var.L);
            bw1Var.m1.addView(bw1Var.P1, sye.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            bw1Var.m1.post(new br1(this, ld2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final void n1(p87 p87Var) {
        StaticLayout staticLayout = p87Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = p87Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new zl2(p87Var.L, charSequence, false), 0, spannableString.length(), 33);
            ol.g(spannableString);
            b41.b0(this.a).i(of6.M0(2131751979, null)).j();
        }
    }

    @Override
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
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
        vc0 vc0Var;
        int i9;
        int i10;
        bd0 bd0Var;
        rs1 rs1Var;
        qs1 qs1Var;
        if (!i()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(ne2.K(chat, false));
        bw1 bw1Var = this.a;
        if (!isEmpty && bw1Var.e != null && (((rs1Var = bw1Var.d1) == null || rs1Var.getVisibility() != 0) && ((qs1Var = bw1Var.T) == null || qs1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = bw1Var.e;
        if (chat2 != null && ((bw1Var.s4 == 0 || bw1Var.x4) && (!ne2.T(chat2) || bw1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = bw1Var.e;
        if (chat3 != null && chat3.id == chat.id && !bw1Var.j8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        bd0[] bd0VarArr = new bd0[i3 + 1 + i + i2];
        bd0VarArr[0] = bd0.d;
        if (i3 != 0) {
            if (chat.broadcast) {
                bd0Var = bd0.e;
            } else {
                bd0Var = bd0.f;
            }
            bd0VarArr[1] = bd0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            bd0VarArr[i4] = bd0.n;
            i4++;
        }
        if (i2 != 0) {
            bd0VarArr[i4] = bd0.r;
        }
        TLRPC.ChatFull N0 = bw1Var.getMessagesController().N0(chat.id);
        if (N0 == null) {
            i5 = ((e) bw1Var).classGuid;
            cr5 m = cr5.m(xgc.t0, 0, chat);
            cr5 m2 = cr5.m(xgc.t0, 1, chat);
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
            vc0Var = new vc0(m, m2, null, str, null, null, bitmapDrawable, chat, bd0VarArr, new xc0(i5, ds7.T, chat));
        } else {
            vc0Var = vc0.a(chat, N0, bd0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (pk4.i(vc0Var)) {
            pk4.t().J((ViewGroup) bw1Var.fragmentView, bw1Var.Da, vc0Var, new pe(this, chat, ld2Var, (byte) 16));
            return true;
        }
        by5 K = by5.K(bw1Var, ld2Var);
        K.b(2131232274, of6.M0(2131747500, str2), new xu1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232096;
            i10 = 2131747525;
        } else {
            i9 = 2131232121;
            i10 = 2131747513;
        }
        K.l(i9, of6.M0(i10, str2), new po1(this, ld2Var, chat, (byte) 8), i6);
        K.l(2131232230, of6.M0(2131748352, str2), new xu1(this, chat, (byte) 2), i7);
        K.l(2131232362, of6.M0(2131753743, str2), new xu1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -ol.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        rtb rtbVar;
        rtb rtbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        s87 messageObject = ld2Var.getMessageObject();
        TLRPC.MessageMedia m1 = s87.m1(messageObject);
        if (messageMedia != null && messageObject != null && (m1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                u1(ld2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            bw1 bw1Var = this.a;
            if (geoPoint != null) {
                if (ol.I1(bw1Var)) {
                    ug6 ug6Var = new ug6(3);
                    rtbVar2 = ((e) bw1Var).resourceProvider;
                    ug6Var.setResourceProvider(rtbVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = bw1Var.getMessagesController().y1(bw1Var.a());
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
                    ug6Var.V0 = false;
                    ug6Var.G0(new s87(xgc.t0, tL_message, false, false));
                    bw1Var.presentFragment(ug6Var);
                }
            } else if (s87.N2(messageMedia.document)) {
                oy2.e().m(bw1Var.getParentActivity());
                oy2.e().l(new jv1(this, tL_messageMediaPoll, pollAnswer, ld2Var));
                oy2 e = oy2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (s87.H2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                s87 messageObject2 = ld2Var.getMessageObject();
                rtbVar = ((e) bw1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, rtbVar, 200);
            } else if (s87.J3(messageMedia.document)) {
                s87 s87Var = MediaController.y().v0;
                if (MediaController.y().G(messageObject) && s87Var != null) {
                    boolean z3 = s87Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.y().F()) {
                            MediaController.y().U(s87Var);
                            return;
                        } else {
                            MediaController.y().T(s87Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message O5 = bw1.O5(message);
                O5.media = messageMedia;
                O5.attachPath = nm8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) bw1Var).currentAccount;
                s87 s87Var2 = new s87(i8, O5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                s87Var2.m0 = z;
                arrayList.add(s87Var2);
                if (MediaController.y().G(messageObject)) {
                    MediaController.y().m(false, true, false, false);
                }
                MediaController.y().p0(arrayList, s87Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !s87.J4(document5)) {
                    i6 = ((e) bw1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    qf4 qf4Var = new qf4(i6, messageObject, document6, nm8.c(i, messageObject.k));
                    if (qf4Var.g) {
                        pe4.H(i6).g(document6);
                        qf4Var.a();
                        ld2Var.b0();
                        return;
                    } else if (!qf4Var.f) {
                        pe4.H(i6).Z(document6, messageObject, 2, 0);
                        qf4Var.a();
                        ld2Var.b0();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message O52 = bw1.O5(message2);
                        O52.media = messageMedia;
                        O52.attachPath = nm8.c(i, message2);
                        i7 = ((e) bw1Var).currentAccount;
                        s87 s87Var3 = new s87(i7, O52, false, true);
                        if (s87.y(messageMedia.document)) {
                            PhotoViewer.r0().T1(null, bw1Var, bw1Var.Da);
                            PhotoViewer r0 = PhotoViewer.r0();
                            if (s87Var3.D != 0) {
                                j = bw1Var.l6;
                                j2 = bw1Var.d7;
                                j3 = bw1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            r0.l1(s87Var3, bw1Var, j, j2, j3, bw1Var.fb);
                            return;
                        }
                        try {
                            ol.s2(s87Var3, bw1Var.getParentActivity(), bw1Var.Da, false);
                            return;
                        } catch (Exception e2) {
                            ue4.g(e2, true);
                            bw1Var.F4(s87Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || s87.J4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message O53 = bw1.O5(message3);
                    O53.media = messageMedia3;
                    O53.attachPath = nm8.c(-2, message3);
                    i5 = ((e) bw1Var).currentAccount;
                    arrayList3.add(new s87(i5, O53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || s87.J4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message O54 = bw1.O5(message3);
                    O54.media = messageMedia2;
                    O54.attachPath = nm8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    O54.message = pollResults2.solution;
                    O54.entities = pollResults2.solution_entities;
                    i4 = ((e) bw1Var).currentAccount;
                    arrayList3.add(new s87(i4, O54, false, true));
                    arrayList2.add(-3);
                }
                yyb.b(tL_messageMediaPoll.poll, bw1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || s87.J4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message O55 = bw1.O5(message3);
                        O55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        O55.message = tL_textWithEntities2.text;
                        O55.entities = tL_textWithEntities2.entities;
                        O55.attachPath = nm8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) bw1Var).currentAccount;
                        arrayList3.add(new s87(i3, O55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.r0().T1(null, bw1Var, bw1Var.Da);
                    PhotoViewer.r0().n1(arrayList3, i10, bw1Var.a(), 0L, 0L, bw1Var.gb);
                }
            }
        }
    }

    @Override
    public final void q0(defpackage.ld2 r26, float r27, float r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.q0(ld2, float, float, boolean):void");
    }

    @Override
    public final void q1(ld2 ld2Var, int i) {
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
        s87 messageObject = ld2Var.getMessageObject();
        boolean z2 = false;
        ev1 ev1Var = null;
        ev1 ev1Var2 = null;
        File file = null;
        ev1 ev1Var3 = null;
        ev1 ev1Var4 = null;
        if (i == 19) {
            j11 j11Var = this.a.tc;
            if (j11Var != null) {
                j11Var.a(true);
            }
            bw1 bw1Var = this.a;
            if (ld2Var.getMessageObject() != null) {
                ev1Var2 = new ev1(this, ld2Var, (byte) 2);
            }
            bw1Var.tc = ev1Var2;
            bw1 bw1Var2 = this.a;
            final j11 j11Var2 = bw1Var2.tc;
            final Activity parentActivity = bw1Var2.getParentActivity();
            final rtb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            j11Var2.d();
            j11Var2.b = new rn0(atomicBoolean, (byte) 0);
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
            final String b = vn0.b(messageObject);
            TLRPC.Chat M02 = yg7.s1(xgc.t0).M0(Long.valueOf(-messageObject.Z0()));
            if (M02 != null && ne2.V(M02)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            lo0.e(messageObject, new pic(atomicBoolean, j11Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final j11 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final rtb g;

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
                        rtb rtbVar = this.g;
                        if (z3) {
                            vn0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, rtbVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            vn0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, rtbVar);
                        }
                    }
                }
            }, new kn0(atomicBoolean, j11Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = d21.a;
            org.telegram.messenger.a.q();
            k11.u(this.a.getParentActivity(), d21.g);
        } else if (i == 84) {
            this.a.Ka(ld2Var);
        } else if (i == 80) {
            bw1 bw1Var3 = this.a;
            cn cnVar = ao8.H1;
            if (bw1Var3.getParentActivity() != null) {
                bw1Var3.showDialog(new ao8(bw1Var3.getContext(), bw1Var3.getCurrentAccount(), messageObject, bw1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                t02 t02Var = this.a.c4;
                if (t02Var != null) {
                    String str = webPage2.url;
                    dd4 dd4Var = t02Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(dd4Var.a) || uptimeMillis - dd4Var.b >= 1000) {
                        dd4Var.a = str;
                        dd4Var.b = uptimeMillis;
                        t02Var.a(messageObject, "open_iv", null, null, false);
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
                user2 = yg7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            bw1 bw1Var4 = this.a;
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
                bw1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File g1 = ol.g1();
                    g1.mkdirs();
                    file = new File(g1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                bw1Var4.showDialog(new qc8(bw1Var4, null, user2, null, file, ec8.i(str2, false), str4, str5, bw1Var4.Da));
            } catch (Exception e) {
                ue4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new bw1(my6.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = yg7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    M0 = messageObject.Z1.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = ttb.k(new StringBuilder("+"), user.phone, ec8.g());
                } else {
                    String str6 = s87.n1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = ec8.g().f(str6);
                    } else {
                        M0 = of6.M0(2131747546, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new yv2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.q4()) {
                this.a.Y9(messageObject, false, false);
                if (messageObject.T0 != null) {
                    j11 j11Var3 = this.a.tc;
                    if (j11Var3 != null) {
                        j11Var3.a(true);
                    }
                    bw1 bw1Var5 = this.a;
                    if (ld2Var.getMessageObject() != null) {
                        ev1Var3 = new ev1(this, ld2Var, (byte) 4);
                    }
                    bw1Var5.tc = ev1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    bw1 bw1Var6 = this.a;
                    k11.t(parentActivity2, parse, true, false, false, bw1Var6.tc, null, false, bw1Var6.getMessagesController().l4.K2.f, false, false);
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
                            storyItem.dialogId = uh3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.e1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, ecb.a(this.a.A0));
                            return;
                        }
                    }
                }
                if (!this.a.ta(webPage3.url, ld2Var, null, messageObject.e1(), 2)) {
                    j11 j11Var4 = this.a.tc;
                    if (j11Var4 != null) {
                        j11Var4.a(true);
                    }
                    bw1 bw1Var7 = this.a;
                    if (ld2Var.getMessageObject() != null) {
                        ev1Var4 = new ev1(this, ld2Var, (byte) 5);
                    }
                    bw1Var7.tc = ev1Var4;
                    k11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.tc, null, false, true, false, false);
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
                j11 j11Var5 = this.a.tc;
                if (j11Var5 != null) {
                    j11Var5.a(true);
                }
                bw1 bw1Var8 = this.a;
                if (ld2Var.getMessageObject() != null) {
                    ev1Var = new ev1(this, ld2Var, (byte) 3);
                }
                bw1Var8.tc = ev1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (gw6.d0(i2).q0(group) == null) {
                        this.a.tc.d();
                        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.tc.b = new ge(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new q91((byte) 1, this, z2)), (byte) 21);
                        return;
                    }
                }
                k11.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.tc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final void r() {
        this.a.Dc();
    }

    @Override
    public final void r0() {
        ld2 ld2Var;
        s87 messageObject;
        sm m;
        bw1 bw1Var = this.a;
        if (!bw1Var.A3 && !lka.v0 && bw1Var.A0 != null && bw1Var.getParentActivity() != null && bw1Var.fragmentView != null) {
            ek5 ek5Var = bw1Var.I2;
            if (ek5Var != null) {
                if (ek5Var.W) {
                    return;
                }
            } else {
                int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
                if (indexOfChild != -1) {
                    ek5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    bw1Var.I2 = x4;
                    x4.d = 10000L;
                    x4.m(bw1Var.getParentActivity().getResources().getDrawable(2131232815).mutate());
                    bw1Var.I2.u(of6.M0(2131753747, null));
                } else {
                    return;
                }
            }
            int childCount = bw1Var.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = bw1Var.A0.getChildAt(i);
                if ((childAt instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && s87.K4(messageObject.k) && (m = ld2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !bw1Var.I2.W) {
                    ImageReceiver photoImage = ld2Var.getPhotoImage();
                    float w7 = bw1Var.w7(ld2Var, photoImage.M0);
                    float f = photoImage.O0;
                    View view = (View) ld2Var.getParent();
                    float w72 = bw1Var.w7(ld2Var, -ld2Var.getTop());
                    if (w7 <= ol.M(80.0f)) {
                        continue;
                    } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        bw1Var.ac = ld2Var;
                        ek5 ek5Var2 = bw1Var.I2;
                        ek5Var2.r0 = new ho1(bw1Var, (byte) 9);
                        ek5Var2.x(bw1Var.v7(ld2Var, ld2Var.getNoSoundIconCenterX()), w7, true);
                        lka.C(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void r1(ld2 ld2Var, boolean z, boolean z2) {
        f(ld2Var, z, false, z2);
    }

    @Override
    public final boolean s0(defpackage.ld2 r49, org.telegram.tgnet.TLRPC.PollAnswer r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.s0(ld2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final void t1(s87 s87Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            bw1 bw1Var = this.a;
            lx3.D0(bw1Var, s87Var, bw1Var.fb, str2, str3, str4, str, i, i2, -1, bw1Var.X7());
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    @Override
    public final String u(long j) {
        TLRPC.Peer peer;
        String C0;
        bw1 bw1Var = this.a;
        if (!lhc.w(bw1Var.f)) {
            TLRPC.Chat chat = bw1Var.e;
            if (chat != null && !ne2.V(chat) && (C0 = bw1Var.getMessagesController().C0(bw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = bw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return of6.M0(2131743663, null);
            }
        }
        return null;
    }

    @Override
    public final void u0(ld2 ld2Var, long j) {
        Bundle k = my6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, ld2Var.getMessageObject(), null)) {
            eVar.presentFragment(new bw1(k));
        }
    }

    @Override
    public final void u1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        hv1 hv1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && k11.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        bw1 bw1Var = this.a;
        t02 t02Var = bw1Var.c4;
        if (t02Var != null) {
            t02Var.b(ld2Var.getMessageObject(), str);
        }
        j11 j11Var = bw1Var.tc;
        if (j11Var != null) {
            j11Var.a(true);
        }
        if (ld2Var.getMessageObject() == null) {
            hv1Var = null;
        } else {
            hv1Var = new hv1(this, ld2Var);
        }
        bw1Var.tc = hv1Var;
        if (!z2 && !k11.g(parse, false, null)) {
            qj.o0(bw1Var, str, true, true, true, !z2, bw1Var.tc, webPage, bw1Var.Da);
        } else {
            k11.t(bw1Var.getParentActivity(), parse, true, true, false, bw1Var.tc, null, false, true, false, false);
        }
    }

    @Override
    public final void v(ld2 ld2Var, float f, float f2) {
        bw1 bw1Var = this.a;
        bw1Var.Y5(ld2Var, false, false, f, f2, true, false, false);
        bw1Var.A0.getClass();
        bw1Var.Fc(RecyclerView.S(ld2Var));
    }

    @Override
    public final void v1(ld2 ld2Var) {
        s87 messageObject = ld2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final boolean w0(ld2 ld2Var) {
        int i;
        s87 messageObject;
        TLRPC.Message message;
        if (ld2Var != null) {
            bw1 bw1Var = this.a;
            if (bw1Var.getParentActivity() != null) {
                i = ((e) bw1Var).currentAccount;
                if (yg7.s1(i).C4() && (messageObject = ld2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.L2 || message.translatedRichMessage == null) {
                        return messageObject.u(bw1Var.e);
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
        bw1 bw1Var = this.a;
        if (bw1Var.m1.getKeyboardHeight() + bw1Var.Na >= ol.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y0(long j) {
        TLRPC.ChatFull N0;
        bw1 bw1Var = this.a;
        TLRPC.Chat chat = bw1Var.e;
        if (chat == null || ne2.V(chat)) {
            return false;
        }
        yg7 messagesController = bw1Var.getMessagesController();
        long j2 = bw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        zl6 zl6Var = (zl6) messagesController.q1.f(j2);
        if (zl6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) zl6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void y1(ld2 ld2Var, fr0 fr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        s87 messageObject = ld2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = fr0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            bw1 bw1Var = this.a;
            if (b == 1) {
                long n = uh3.n(message.from_id);
                y0 y0Var = new y0(this, message, (byte) 28);
                Pattern pattern = qj.a;
                Activity parentActivity = bw1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = of6.M0(2131744026, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = ol.T2(of6.a0(null, null, 2131744025, yg7.s1(xgc.t0).A1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                uub.X(editText, wtb.G6, null);
                editText.setHint(of6.M0(2131744024, null));
                uub.D(editText, wtb.H6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(wtb.T(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new hj(parentActivity)});
                if (of6.a0) {
                    i3 = ol.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = ol.M(8.0f);
                if (of6.a0) {
                    M = 0;
                } else {
                    M = ol.M(24.0f);
                }
                editText.setPadding(i3, M2, M, ol.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(of6.M0(2131751561, null), new o(y0Var, editText, (byte) 4));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                pdVar.O = new df(editText, (byte) 0);
                frameLayout.addView(editText, sye.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                ol.e3(new c1(editText, (byte) 11), 100L);
                bw1Var.showDialog(pdVar);
                TextView textView = (TextView) pdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) bw1Var).currentAccount;
                    boolean A = ne2.A(i, bw1Var.e, 24);
                    if (A) {
                        i2 = ((e) bw1Var).currentAccount;
                        ne2.A(i2, bw1Var.e, 5);
                    }
                    sg sgVar = new sg(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    bw1Var.s5(sgVar, vj.m(starsAmount), !A);
                }
            } else if (b == 3) {
                bw1Var.Y5(ld2Var, true, false, ld2Var.getLastTouchX(), ld2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                bw1Var.g2.k(messageObject.Y1(), true);
            }
        }
    }

    @Override
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        og7 og7Var;
        Integer num;
        cr5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        bw1 bw1Var = this.a;
        if (isEmpty) {
            i = ((e) bw1Var).currentAccount;
            pq8 pq8Var = new pq8(bw1Var, i, user, null, null, bw1Var.Da);
            ld2Var.getLocationOnScreen(new int[2]);
            pq8Var.m2 = ld2Var.getNameStatusX();
            pq8Var.n2 = ld2Var.getNameStatusY();
            pq8Var.q2 = ld2Var.getScaleX();
            pq8Var.o2 = ld2Var.getLeft();
            pq8Var.p2 = ld2Var.getTop();
            pq8Var.r2 = ld2Var;
            int f = lhc.f(user);
            if (f >= 7) {
                i2 = ((e) bw1Var).currentAccount;
                pg7 pg7Var = yg7.s1(i2).F3;
                if (pg7Var != null) {
                    og7Var = pg7Var.d(f);
                } else {
                    og7Var = null;
                }
                if (og7Var != null) {
                    num = Integer.valueOf(og7Var.f());
                } else {
                    num = null;
                }
                pq8Var.l2 = num;
            } else {
                pq8Var.l2 = Integer.valueOf(bw1Var.getThemedColor(wtb.r8[f]));
            }
            bm bmVar = ld2Var.Ga;
            if (bmVar != null && (bmVar.f[0] instanceof dm)) {
                pq8Var.q2 *= 0.95f;
                if (document != null) {
                    af0 af0Var = new af0(bw1Var.getParentActivity());
                    bmb d = mr3.d(document.thumbs, wtb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = pe4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = cr5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && s87.K2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = cr5.b(document);
                        str2 = "160_160";
                    }
                    cr5 cr5Var = b;
                    String str3 = str2;
                    af0Var.setLayerNum(7);
                    af0Var.setRoundRadius(ol.M(4.0f));
                    af0Var.k(cr5Var, str3, cr5.c(x, document), "140_140", d, document);
                    if (s87.B4(document)) {
                        Integer num2 = pq8Var.l2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = bw1Var.getThemedColor(wtb.v6);
                        }
                        af0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        pq8Var.t2 = s87.i1(document);
                    } else {
                        pq8Var.t2 = s87.i1(document);
                    }
                    pq8Var.s2 = af0Var;
                    pq8Var.v2 = true;
                }
            }
            bw1Var.showDialog(pq8Var);
            return;
        }
        k11.u(bw1Var.getParentActivity(), "https://" + bw1Var.getMessagesController().N2 + "/nft/" + str);
    }

    @Override
    public final void z1() {
        rtb rtbVar;
        bw1 bw1Var = this.a;
        if (bw1Var.m1 != null && bw1Var.getParentActivity() != null) {
            Context context = bw1Var.m1.getContext();
            rtbVar = ((e) bw1Var).resourceProvider;
            qh5.U0(context, bw1Var, rtbVar, null);
        }
    }
}
