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
import org.telegram.messenger.a;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class rv1 implements nd2 {
    public final hw1 a;

    public rv1(hw1 hw1Var) {
        this.a = hw1Var;
    }

    @Override
    public final void A0(td2 td2Var, boolean z) {
        e(td2Var, z, true, false);
    }

    @Override
    public final void B1(td2 td2Var, rr0 rr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = rr0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            hw1 hw1Var = this.a;
            if (b == 1) {
                long n = fi3.n(message.from_id);
                y0 y0Var = new y0(this, message, (byte) 29);
                Pattern pattern = ck.a;
                Activity parentActivity = hw1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = jh6.M0(2131743959, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = am.V2(jh6.a0(null, null, 2131743958, li7.s1(djc.t0).A1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                hxb.X(editText, jwb.G6, null);
                editText.setHint(jh6.M0(2131743957, null));
                hxb.D(editText, jwb.H6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(jwb.T(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new tj(parentActivity)});
                if (jh6.a0) {
                    i3 = am.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = am.M(8.0f);
                if (jh6.a0) {
                    M = 0;
                } else {
                    M = am.M(24.0f);
                }
                editText.setPadding(i3, M2, M, am.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(jh6.M0(2131751563, null), new o(y0Var, editText, (byte) 4));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                ceVar.O = new qf(editText, (byte) 0);
                frameLayout.addView(editText, b1f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                am.g3(new c1(editText, (byte) 13), 100L);
                hw1Var.showDialog(ceVar);
                TextView textView = (TextView) ceVar.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) hw1Var).currentAccount;
                    boolean A = ve2.A(i, hw1Var.e, 24);
                    if (A) {
                        i2 = ((e) hw1Var).currentAccount;
                        ve2.A(i2, hw1Var.e, 5);
                    }
                    eh ehVar = new eh(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    hw1Var.t5(ehVar, hk.m(starsAmount), !A);
                }
            } else if (b == 3) {
                hw1Var.Z5(td2Var, true, false, td2Var.getLastTouchX(), td2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                hw1Var.g2.k(messageObject.Z1(), true);
            }
        }
    }

    @Override
    public final void C0(defpackage.td2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv1.C0(td2):void");
    }

    @Override
    public final void C1() {
        ewb ewbVar;
        hw1 hw1Var = this.a;
        if (hw1Var.m1 != null && hw1Var.getParentActivity() != null) {
            Context context = hw1Var.m1.getContext();
            ewbVar = ((e) hw1Var).resourceProvider;
            jj5.U0(context, hw1Var, ewbVar, null);
        }
    }

    @Override
    public final boolean D(defpackage.td2 r38, org.telegram.tgnet.TLRPC.TodoItem r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv1.D(td2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final boolean D1(an anVar) {
        TLRPC.InputStickerSet j1;
        int i;
        hw1 hw1Var = this.a;
        if (!hw1Var.getMessagesController().N3() && anVar != null && !anVar.standard) {
            long documentId = anVar.getDocumentId();
            TLRPC.Document document = anVar.document;
            if (document == null) {
                i = ((e) hw1Var).currentAccount;
                document = pm.e(i, documentId);
            }
            if (document != null && (j1 = ca7.j1(document)) != null) {
                rx6.d0(djc.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                w04 w04Var = new w04(hw1Var, hw1Var.getParentActivity(), hw1Var.Ha, arrayList);
                o04 o04Var = w04Var.l1;
                o04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(o04Var);
                o04Var.w = imageReceiver;
                if (o04Var.d) {
                    imageReceiver.I();
                }
                o04Var.x = true;
                o04Var.y.e(true, 1.0f);
                o04Var.w.Z(vs5.b(document), "140_140", vs5.c(gf4.x(document.thumbs, 90, false, null, false), document), "140_140", ur3.d(document.thumbs, jwb.m6, 0.2f, true), 0L, null, null, 0);
                o04Var.w.m0(7);
                ImageReceiver imageReceiver2 = o04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = o04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(o04Var);
                boolean Y7 = hw1Var.Y7();
                w04Var.g0 = Y7;
                w04Var.h = Y7;
                hw1Var.showDialog(w04Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (td2Var != null && document != null) {
            hw1 hw1Var = this.a;
            if (hw1Var.getParentLayout() != null && W1(td2Var)) {
                boolean K3 = ca7.K3(document);
                td2Var.setScrimBlockBounds(rectF);
                uz5 K = uz5.K(hw1Var, td2Var);
                if (K3) {
                    i = 2131745567;
                } else {
                    i = 2131745587;
                }
                K.b(2131232124, jh6.M0(i, null), new wo1(this, td2Var, document, (byte) 5), false);
                K.p = new cv1(td2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void F(td2 td2Var) {
        ca7 messageObject = td2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.i6(true);
        hw1 hw1Var = this.a;
        hw1Var.getMessagesStorage().a2(ca7.B0(messageObject.k), messageObject.k);
        hw1Var.getMessagesController().l4.h(messageObject, true, false);
        e(td2Var, true, false, true);
    }

    @Override
    public final void G(defpackage.td2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv1.G(td2, int, float, float, boolean):void");
    }

    @Override
    public final boolean G0(td2 td2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean m3 = ca7.m3(td2Var.getMessageObject().k);
        hw1 hw1Var = this.a;
        if (m3) {
            TLRPC.Message message = td2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = fi3.n(peer2);
            m41 b0 = m41.b0(hw1Var);
            i2 = ((e) hw1Var).currentAccount;
            b0.Q(2131624116, 36, am.V2(jh6.a0(null, null, 2131743659, fi3.k(i2, n)))).k(true);
            return false;
        } else if (!td2Var.getMessageObject().q()) {
            TLRPC.Message message2 = td2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = fi3.n(peer);
            m41 b02 = m41.b0(hw1Var);
            i = ((e) hw1Var).currentAccount;
            b02.Q(2131624116, 36, am.V2(jh6.a0(null, null, 2131743660, fi3.k(i, n2)))).k(true);
            return false;
        } else if (!hw1Var.getUserConfig().p()) {
            m41.b0(hw1Var).Q(2131624214, 36, am.Q2(jh6.M0(2131743636, null), -1, 2, new av1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = ve2.M(hw1Var.e, hw1Var.s8, true);
            final ifa sendMessagesHelper = hw1Var.getSendMessagesHelper();
            final ca7 messageObject = td2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(ca7.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
            tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
            tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(ca7.B0(messageObject.k));
            if (z) {
                tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    ifa ifaVar = ifa.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final zk7 messagesStorage = ifaVar.getMessagesStorage();
                        ca7 ca7Var = messageObject;
                        final long B0 = ca7.B0(ca7Var.k);
                        final int f1 = ca7Var.f1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        cr3 cr3Var = messagesStorage.a;
                        final long j = M;
                        cr3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.ek7.run():void");
                            }
                        });
                        ifaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    }
                    am.f3(new b94(ifaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
        iq5 iq5Var;
        int i;
        long j;
        int i2;
        iq5 iq5Var2;
        hw1 hw1Var = this.a;
        if (hw1Var.getParentActivity() != null && tLObject != null) {
            iq5Var = ((e) hw1Var).parentLayout;
            if (iq5Var != null) {
                iq5Var2 = ((e) hw1Var).parentLayout;
                if (((ActionBarLayout) iq5Var2).v()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232593, 2, hw1Var.getResourceProvider(), hw1Var.getParentActivity());
                hxb.h(jwb.G8, hw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                c8 c8Var = new c8(hw1Var.getParentActivity(), false, false);
                c8Var.k(jh6.M0(2131747469, null), 2131232098, null);
                c8Var.setMinimumWidth(160);
                c8Var.setOnClickListener(new u81(this, (byte) 10));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(hw1Var.getParentActivity(), false, false);
                c8Var2.k(jh6.M0(2131746320, null), 2131232054, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, td2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                hw1 hw1Var2 = new hw1(bundle);
                hw1Var2.ma = true;
                hw1Var.presentFragmentAsPreviewWithMenu(hw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                hw1Var.q5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (ve2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) hw1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) hw1Var).currentAccount;
                qd4 qd4Var = new qd4(j2, j, 0, "open_channel", null, "channel_rec", null, nd4.g(i2), Utilities.b.nextLong());
                String i3 = nd4.i(i);
                if (i3 != null) {
                    nd4.e.postRunnable(new gd4(i3, qd4Var, (byte) 0));
                }
            }
            hw1Var.presentFragment(new hw1(bundle));
        }
    }

    @Override
    public final void H1(td2 td2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = td2Var.getCurrentUser();
        hw1 hw1Var = this.a;
        if (am.F1(hw1Var.getParentActivity()) && (chat = hw1Var.e) != null && currentUser != null && !ve2.V(chat)) {
            li7 messagesController = hw1Var.getMessagesController();
            long j = hw1Var.e.id;
            long j2 = currentUser.id;
            vn6 vn6Var = (vn6) messagesController.s1.f(j);
            if (vn6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) vn6Var.f(j2);
            d(td2Var, chatParticipant);
        }
    }

    @Override
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        hw1 hw1Var = this.a;
        if (!hw1Var.b8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (hw1Var.getParentActivity() != null) {
                if (hw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    ws1 ws1Var = hw1Var.a0;
                    ca7 messageObject = td2Var.getMessageObject();
                    ca7 messageObject2 = td2Var.getMessageObject();
                    mr1 mr1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    u11 u11Var = hw1Var.Cc;
                    if (u11Var != null) {
                        u11Var.a(true);
                        hw1Var.Cc = null;
                    }
                    if (str != null && td2Var.getMessageObject() != null) {
                        mr1Var = new mr1(hw1Var, td2Var.getMessageObject().f1(), str, td2Var, (byte) 1);
                        hw1Var.Cc = mr1Var;
                    } else {
                        hw1Var.Cc = null;
                    }
                    ws1Var.u0(keyboardButtonProto, messageObject, messageObject2, mr1Var);
                }
            }
        }
    }

    @Override
    public final void I1(td2 td2Var) {
        ca7 messageObject = td2Var.getMessageObject();
        hw1 hw1Var = this.a;
        hw1Var.v5 = messageObject;
        hw1Var.D7();
    }

    @Override
    public final boolean J() {
        SparseArray[] sparseArrayArr = this.a.o6;
        if (sparseArrayArr[1].size() + sparseArrayArr[0].size() <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final ul8 J1() {
        return this.a.Za;
    }

    @Override
    public final void K0(td2 td2Var) {
        int i;
        int i2;
        is1 is1Var;
        ca7 primaryMessageObject = td2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            hw1 hw1Var = this.a;
            fs1 fs1Var = hw1Var.A0;
            if (fs1Var != null && (is1Var = hw1Var.C0) != null && is1Var.y < 0) {
                for (int childCount = fs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = hw1Var.A0.getChildAt(childCount);
                    hw1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (childAt instanceof td2) {
                            if (((td2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = hw1Var.i7(childAt);
                                break;
                            }
                        } else if (childAt instanceof mm1) {
                            i2 = hw1Var.i7(childAt);
                            break;
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            hw1Var.cd(primaryMessageObject, false);
            xl5 xl5Var = hw1Var.P1;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
            if (i >= 0 && td2Var.getCurrentMessagesGroup() == null) {
                hw1Var.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final void K1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new im2(str2, str, false), 0, spannableString.length(), 33);
        am.g(spannableString);
        m41.b0(this.a).i(jh6.M0(2131751981, null)).j();
    }

    @Override
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
        z02 z02Var;
        String str;
        hw1 hw1Var = this.a;
        if (!z && (z02Var = hw1Var.c4) != null) {
            ca7 messageObject = td2Var.getMessageObject();
            if (characterStyle instanceof ngc) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof vr4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            z02Var.b(messageObject, str);
        }
        hw1Var.n6(characterStyle, z, td2Var.getMessageObject(), td2Var);
    }

    @Override
    public final boolean L1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv1.L1(long):boolean");
    }

    @Override
    public final boolean M() {
        hw1 hw1Var = this.a;
        if (!rjc.B(hw1Var.f) && !rjc.D(hw1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final void M1(td2 td2Var, cb8 cb8Var) {
        TLRPC.Message message;
        if (td2Var == null) {
            cb8Var.run();
            return;
        }
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.o4() || messageObject.Z2()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        cb8Var.run();
    }

    @Override
    public final int N() {
        return this.a.g4;
    }

    @Override
    public final void N0(td2 td2Var, float f, float f2) {
        this.a.Z5(td2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void N1(td2 td2Var) {
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.a6();
            messageObject.M1 = true;
            td2Var.L1();
            td2Var.requestLayout();
            this.a.D0.M(messageObject, false, false);
        }
    }

    @Override
    public final void O(td2 td2Var) {
        ca7 primaryMessageObject = td2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.cd(primaryMessageObject, false);
    }

    @Override
    public final String O0(td2 td2Var) {
        hw1 hw1Var;
        int i;
        if (td2Var.getMessageObject() != null && (i = (hw1Var = this.a).yc) != 0 && i == td2Var.getMessageObject().f1() && hw1Var.zc == 3) {
            return hw1Var.Bc;
        }
        return null;
    }

    @Override
    public final int P(td2 td2Var) {
        oo8 oo8Var;
        hw1 hw1Var = this.a;
        if (hw1Var.Fd.f && (oo8Var = hw1Var.Od) != null && oo8Var.n == td2Var && oo8Var.a.getWidth() > 0) {
            return hw1Var.Od.a.getHeight();
        }
        return 0;
    }

    @Override
    public final void P0(td2 td2Var) {
        float f;
        if (td2Var.getMessageObject().z3()) {
            T0();
            return;
        }
        hw1 hw1Var = this.a;
        if (!hw1Var.A3 && hw1Var.A0 != null && hw1Var.getParentActivity() != null && hw1Var.fragmentView != null) {
            if (hw1Var.J2 == null) {
                int indexOfChild = hw1Var.m1.indexOfChild(hw1Var.U);
                if (indexOfChild != -1) {
                    xl5 y4 = hw1Var.y4(250.0f, 3, indexOfChild + 1, false);
                    hw1Var.J2 = y4;
                    y4.u(jh6.M0(2131749059, null));
                } else {
                    return;
                }
            }
            ca7 messageObject = td2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = td2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (td2Var.getMeasuredHeight() - Math.max(0, td2Var.getBottom() - ((View) td2Var.getParent()).getMeasuredHeight())) - am.M(50.0f);
                } else {
                    float M = am.M(22.0f);
                    if (!messageObject.P3() && td2Var.y9 && td2Var.j9 != null) {
                        f = am.M(20.0f) + M;
                    } else {
                        f = M;
                    }
                }
                if (hw1Var.x7(td2Var, f) > am.M(80.0f)) {
                    hw1Var.J2.x(hw1Var.w7(td2Var, td2Var.getForwardNameCenterX()), hw1Var.x7(td2Var, f) - am.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void Q(td2 td2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        hw1 hw1Var = this.a;
        if (hw1Var.getParentActivity() != null) {
            if (hw1Var.Aa == null) {
                h99 h99Var = new h99(hw1Var.getParentActivity());
                hw1Var.Aa = h99Var;
                hw1Var.m1.addView(h99Var, b1f.e(-1, -1, 48));
            }
            h99 h99Var2 = hw1Var.Aa;
            HashMap hashMap = h99Var2.a;
            ArrayList arrayList = h99Var2.c;
            arrayList.clear();
            int i = h99Var2.d;
            djc h = djc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = rx6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && li7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = li7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !fi3.B(j3)) {
                        if (fi3.D(dialog.id)) {
                            TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !rjc.v(X1) && !rjc.z(X1) && !rjc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !ve2.r0(M0) && ((!M0.gigagroup || ve2.N(M0)) && (!ve2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = h99.b(td2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && fi3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                g99 g99Var = new g99(h99Var2, td2Var, arrayList5, new iz8(h99Var2, b, (byte) 23));
                g99Var.setBounds(0, 0, h99Var2.getMeasuredWidth(), h99Var2.getMeasuredHeight());
                g99Var.setCallback(h99Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, g99Var);
                }
            }
        }
    }

    @Override
    public final qw1 R() {
        return this.a.Sc;
    }

    @Override
    public final boolean R1(ca7 ca7Var) {
        return !this.a.s.containsKey(ca7Var);
    }

    @Override
    public final void S(ca7 ca7Var) {
        this.a.s.put(ca7Var, Boolean.TRUE);
    }

    @Override
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        ca7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (td2Var != null && pageBlock != null) {
            hw1 hw1Var = this.a;
            if (hw1Var.getParentActivity() != null && (messageObject = td2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    qr9 qr9Var = (qr9) arrayList2.get(i);
                    if (qr9Var instanceof ds9) {
                        arrayList.add(((ds9) qr9Var).t0);
                    } else if (qr9Var instanceof ps9) {
                        arrayList.add(((ps9) qr9Var).t0);
                    } else if (qr9Var instanceof vr9) {
                        ArrayList arrayList3 = ((vr9) qr9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((kr9) obj).b);
                        }
                    } else if (qr9Var instanceof hs9) {
                        ArrayList arrayList4 = ((hs9) qr9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((kr9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, hw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new yu1(hw1Var, arrayList), null, 0L, 0L, 0L, true, new xu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        nr1 nr1Var;
        int i;
        jh7 jh7Var;
        ca7 messageObject = td2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            hw1 hw1Var = this.a;
            u11 u11Var = hw1Var.Cc;
            if (u11Var != null) {
                u11Var.a(true);
                hw1Var.Cc = null;
            }
            if (td2Var.getMessageObject() == null) {
                hw1Var.Cc = null;
                nr1Var = null;
            } else {
                nr1Var = new nr1(hw1Var, td2Var.getMessageObject().f1(), td2Var, (byte) 1);
                hw1Var.Cc = nr1Var;
            }
            i = ((e) this.a).currentAccount;
            o5b v = o5b.v(i, false);
            Objects.requireNonNull(nr1Var);
            jp1 jp1Var = new jp1(nr1Var, (byte) 10);
            Context context = LaunchActivity.I1;
            if (context == null) {
                context = a.b;
            }
            ewb F = o5b.F();
            if (messageObject != null && context != null) {
                long B0 = ca7.B0(messageObject.k);
                int f1 = messageObject.f1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = li7.s1(v.a).j1(B0);
                tL_inputInvoiceMessage.msg_id = f1;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                JSONObject u = fy0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                jh7Var = new jh7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new jv0(v, messageObject, tL_inputInvoiceMessage, jp1Var, (byte) 24)), (byte) 24);
            } else {
                jh7Var = null;
            }
            if (jh7Var != null) {
                nr1Var.b = jh7Var;
                nr1Var.d();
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
                    TLRPC.TL_message P5 = hw1.P5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        P5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        P5.attachPath = message.attachPath;
                    }
                    P5.media = tL_messageExtendedMedia.media;
                    P5.noforwards = true;
                    arrayList.add(new ca7(messageObject.K1, P5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer r0 = PhotoViewer.r0();
                hw1 hw1Var2 = this.a;
                r0.T1(null, hw1Var2, hw1Var2.Ha);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.kb);
            }
        }
    }

    @Override
    public final void T0() {
        hw1 hw1Var = this.a;
        hw1Var.j6();
        UndoView undoView = hw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, hw1Var.l6, null);
    }

    @Override
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        ca7 messageObject;
        if (chat == null) {
            return;
        }
        hw1 hw1Var = this.a;
        aVar = ((e) hw1Var).actionBar;
        if (!aVar.C() && !hw1Var.c8()) {
            if (!z && chat.signature_profiles && (messageObject = td2Var.getMessageObject()) != null && ca7.B0(messageObject.k) != 1271266957) {
                hw1Var.Fa(fi3.n(messageObject.k.from_id));
                return;
            } else {
                i(td2Var, chat, i, z);
                return;
            }
        }
        hw1Var.Sa(td2Var, f, f2, true);
    }

    @Override
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        hw1 hw1Var = this.a;
        hw1Var.getSendMessagesHelper().m0(true, td2Var.getMessageObject(), keyboardInlineButton, null, null, hw1Var);
    }

    @Override
    public final void V(td2 td2Var, TLRPC.User user, float f, float f2) {
        org.telegram.ui.ActionBar.a aVar;
        hw1 hw1Var = this.a;
        aVar = ((e) hw1Var).actionBar;
        boolean z = true;
        if (!aVar.C() && !hw1Var.c8()) {
            if (td2Var != null && td2Var.getMessageObject() != null && td2Var.getMessageObject().r4()) {
                u1(td2Var, 10);
                return;
            }
            if (!ve2.c0(hw1Var.e) && !hw1Var.k8()) {
                z = false;
            }
            m(user, z);
            return;
        }
        hw1Var.Sa(td2Var, f, f2, true);
    }

    @Override
    public final boolean V1(td2 td2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        gd0 b;
        int i2;
        at1 at1Var;
        zs1 zs1Var;
        if (!h()) {
            return false;
        }
        hw1 hw1Var = this.a;
        if (hw1Var.e != null && (((at1Var = hw1Var.d1) == null || at1Var.getVisibility() != 0) && ((zs1Var = hw1Var.T) == null || zs1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = hw1Var.e;
        if (chat != null && ((hw1Var.s4 == 0 || hw1Var.x4) && (!ve2.T(chat) || hw1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        md0[] md0VarArr = new md0[r2 + 2 + r4];
        md0VarArr[0] = md0.d;
        md0VarArr[1] = md0.h;
        if (r2 != 0) {
            md0VarArr[2] = md0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            md0VarArr[c] = md0.r;
        }
        TLRPC.UserFull Y1 = hw1Var.getMessagesController().Y1(user.id);
        if (Y1 == null) {
            i = ((e) hw1Var).classGuid;
            b = gd0.b(user, i, md0VarArr);
        } else {
            b = gd0.c(user, Y1, md0VarArr);
            if (!hl4.i(b)) {
                i2 = ((e) hw1Var).classGuid;
                b = gd0.b(user, i2, md0VarArr);
            }
        }
        if (hl4.i(b)) {
            hl4.t().I((ViewGroup) hw1Var.fragmentView, hw1Var.Ha, b, new bf(this, td2Var, user, (byte) 15));
            return true;
        }
        uz5 K = uz5.K(hw1Var, td2Var);
        K.b(2131232276, jh6.M0(2131747444, null), new Runnable(this) {
            public final rv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                rv1 rv1Var = this.b;
                switch (b2) {
                    case 0:
                        rv1Var.m(user2, false);
                        return;
                    case 1:
                        rv1Var.c(user2);
                        return;
                    default:
                        rv1Var.a.Da(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232123, jh6.M0(2131745251, null), new wo1(this, td2Var, user, (byte) 6), false);
        K.l(2131232232, jh6.M0(2131748336, null), new Runnable(this) {
            public final rv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                rv1 rv1Var = this.b;
                switch (b2) {
                    case 0:
                        rv1Var.m(user2, false);
                        return;
                    case 1:
                        rv1Var.c(user2);
                        return;
                    default:
                        rv1Var.a.Da(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232364, jh6.M0(2131753744, null), new Runnable(this) {
            public final rv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                rv1 rv1Var = this.b;
                switch (b2) {
                    case 0:
                        rv1Var.m(user2, false);
                        return;
                    case 1:
                        rv1Var.c(user2);
                        return;
                    default:
                        rv1Var.a.Da(user2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -am.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final boolean W1(td2 td2Var) {
        ca7 messageObject;
        if (td2Var == null) {
            messageObject = null;
        } else {
            messageObject = td2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            hw1 hw1Var = this.a;
            if (hw1Var.g4 != 1 && !hw1Var.a8() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void X(int i) {
        CharSequence Q2;
        int i2;
        SpannableStringBuilder V2;
        int i3;
        hw1 hw1Var = this.a;
        try {
            if (i == 0) {
                hw1Var.u5();
                st1 st1Var = hw1Var.O3;
                if (st1Var != null) {
                    st1Var.l(0L, 84, null, new av1(this, (byte) 1));
                    hw1Var.O3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = jh6.x(hw1Var.getMessagesController().K3, true);
                if (hw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) hw1Var).currentAccount;
                    V2 = am.V2(jh6.G(abc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) hw1Var).currentAccount;
                    V2 = am.V2(jh6.G(abc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                m41.b0(hw1Var).G(2131624298, 6, V2).k(true);
                hw1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = jh6.x(hw1Var.getMessagesController().K3, true);
                m41 b0 = m41.b0(hw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) am.V2(jh6.G(hw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    Q2 = am.Q2(jh6.M0(2131743542, null), -1, 0, new av1(this, (byte) 2), null);
                } else if (hw1Var.getMessagesController().K3 <= 0) {
                    Q2 = "";
                } else {
                    Q2 = am.Q2(jh6.a0(null, null, 2131743541, x2), -1, 0, new av1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(Q2);
                b0.getClass();
                l31 l31Var = new l31(b0.X(), b0.c);
                l31Var.g(2131624298, 36, 36, new String[0]);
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
                l31Var.b.setText(append2);
                l31Var.b.setSingleLine(false);
                l31Var.b.setMaxLines(6);
                b0.b(l31Var, 7000).k(true);
                gy0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void X0(td2 td2Var) {
        hw1 hw1Var = this.a;
        if (!hw1Var.getMessagesController().h5()) {
            ce ceVar = new ce(3, null, hw1Var.getParentActivity());
            ceVar.r(200L);
            hw1Var.getMessagesController().R0(new qd(this, ceVar, td2Var, (byte) 11));
            return;
        }
        if (td2Var.getMessageObject() != null) {
            td2Var.getMessageObject().t2 = Boolean.FALSE;
        }
        td2Var.M3();
    }

    @Override
    public final boolean Y() {
        if (this.a.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.p6(td2Var, reactionCount, z, f, f2);
    }

    @Override
    public final CharacterStyle Z(td2 td2Var) {
        hw1 hw1Var;
        int i;
        if (td2Var.getMessageObject() != null && (i = (hw1Var = this.a).yc) != 0 && i == td2Var.getMessageObject().f1() && hw1Var.zc == 1) {
            return hw1Var.Ac;
        }
        return null;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        hw1 hw1Var = this.a;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null) {
            CharSequence fieldText = ws1Var.getFieldText();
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
            String K = ve2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                hw1Var.a0.setFieldText(spannableStringBuilder);
                am.g3(new av1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final void a2(td2 td2Var, float f, float f2) {
        ca7 messageObject = td2Var.getMessageObject();
        int i = messageObject.D;
        hw1 hw1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(hw1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(fi3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
                ce ceVar = new ce(3, null, hw1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = hw1Var.getMessagesController().n4.G3.f();
                ceVar.setOnCancelListener(new pu0(this, hw1Var.getConnectionsManager().sendRequest(getgroupcall, new ro0(this, ceVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                ceVar.r(600L);
                return;
            }
            TLRPC.User user = hw1Var.f;
            if (user != null) {
                boolean J4 = messageObject.J4();
                TLRPC.UserFull userFull = hw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                gtc.m(user, J4, i2, hw1Var.getParentActivity(), hw1Var.getMessagesController().Y1(hw1Var.f.id), hw1Var.getAccountInstance());
                return;
            }
            return;
        }
        hw1Var.Z5(td2Var, true, false, f, f2, messageObject.J3(), false, false);
    }

    @Override
    public final boolean b() {
        org.telegram.ui.ActionBar.a aVar;
        org.telegram.ui.ActionBar.a aVar2;
        boolean z;
        hw1 hw1Var = this.a;
        aVar = ((e) hw1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) hw1Var).actionBar;
            if (!aVar2.C() && !hw1Var.c8()) {
                z = ((e) hw1Var).inPreviewMode;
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
    public final boolean b0() {
        boolean z;
        hw1 hw1Var = this.a;
        if (!hw1Var.c8()) {
            z = ((e) hw1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void b1(td2 td2Var) {
        ca7 ca7Var;
        long j;
        int i;
        ArrayList arrayList;
        sg2 sg2Var;
        x97 x97Var;
        int i2;
        hw1 hw1Var = this.a;
        h99 h99Var = hw1Var.Aa;
        if (h99Var != null) {
            HashMap hashMap = h99Var.a;
            g99 g99Var = (g99) hashMap.get(h99.b(td2Var));
            e41 e41Var = null;
            if (g99Var != null) {
                ca7Var = g99Var.F;
            } else {
                ca7Var = null;
            }
            g99 g99Var2 = (g99) hw1Var.Aa.a.get(h99.b(td2Var));
            if (g99Var2 != null && (i2 = g99Var2.S) != -1) {
                j = g99Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (ca7Var != null && j != 0) {
                Activity parentActivity = hw1Var.getParentActivity();
                i = ((e) hw1Var).currentAccount;
                boolean z = false;
                if (!ck.h(parentActivity, i, j, false)) {
                    if (ca7Var.d1() != 0 && (x97Var = (x97) hw1Var.P6.f(ca7Var.d1())) != null) {
                        arrayList = x97Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = ah4.t(ca7Var);
                    }
                    if (j == djc.h(djc.t0).n) {
                        z = true;
                    }
                    long j2 = j;
                    sg2 sg2Var2 = new sg2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        sg2Var2.run();
                        sg2Var = null;
                    } else {
                        sg2Var = sg2Var2;
                    }
                    e41Var = m41.v(hw1Var.getParentActivity(), hw1Var, null, 1, j2, 1, hw1Var.getThemedColor(jwb.uj), hw1Var.getThemedColor(jwb.wj), 5000, false, sg2Var);
                    e41Var.k = true;
                    e41Var.k(e41Var.e instanceof p31);
                }
            }
            g99 g99Var3 = (g99) hashMap.get(h99.b(td2Var));
            if (g99Var3 != null) {
                if (e41Var == null) {
                    g99Var3.S = -1;
                    g99Var3.d();
                    return;
                }
                i31 i31Var = e41Var.e;
                if (!(i31Var instanceof l31)) {
                    g99Var3.d();
                    return;
                }
                l31 l31Var = (l31) i31Var;
                g99Var3.X = l31Var;
                l31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = g99Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(g99Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        hw1 hw1Var = this.a;
        ws1 ws1Var = hw1Var.a0;
        if (ws1Var != null) {
            CharSequence fieldText = ws1Var.getFieldText();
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
            String p = rjc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(ah4.o(rjc.k(user, false), " "));
                spannableString.setSpan(new ngc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            hw1Var.a0.setFieldText(spannableStringBuilder);
            am.g3(new av1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final void c0(ca7 ca7Var) {
        if (ca7.L4(ca7Var.k)) {
            this.a.Fb(ca7Var, true);
        }
    }

    public final void d(td2 td2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        ewb ewbVar;
        TLRPC.User currentUser = td2Var.getCurrentUser();
        hw1 hw1Var = this.a;
        hw1Var.getUserConfig().f();
        if (am.F1(hw1Var.getParentActivity()) && (chat = hw1Var.e) != null && currentUser != null && !ve2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == hw1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == hw1Var.getUserConfig().e()) {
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
                Activity parentActivity = hw1Var.getParentActivity();
                i = ((e) hw1Var).currentAccount;
                ewbVar = ((e) hw1Var).resourceProvider;
                asb.b(parentActivity, i, -hw1Var.e.id, currentUser, str2, z6, z7, z3, ewbVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == hw1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (ve2.T(hw1Var.e)) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                hw1Var.getMessagesController();
                tL_channels_getParticipant.channel = li7.i1(hw1Var.e);
                tL_channels_getParticipant.participant = hw1Var.getMessagesController().j1(currentUser.id);
                hw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new sc((byte) 0), new og2(this, td2Var, (byte) 7));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = hw1Var.getParentActivity();
            i = ((e) hw1Var).currentAccount;
            ewbVar = ((e) hw1Var).resourceProvider;
            asb.b(parentActivity2, i, -hw1Var.e.id, currentUser, str2, z62, z72, z3, ewbVar);
        }
    }

    @Override
    public final void d1(defpackage.td2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv1.d1(td2):void");
    }

    @Override
    public final void d2() {
        this.a.Q7();
    }

    public final void e(td2 td2Var, boolean z, boolean z2, boolean z3) {
        ca7 primaryMessageObject;
        int i;
        int i2;
        is1 is1Var;
        if (td2Var == null || (primaryMessageObject = td2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        hw1 hw1Var = this.a;
        fs1 fs1Var = hw1Var.A0;
        if (fs1Var != null && (is1Var = hw1Var.C0) != null && is1Var.y < 0) {
            for (int childCount = fs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = hw1Var.A0.getChildAt(childCount);
                hw1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (childAt instanceof td2) {
                        if (((td2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = hw1Var.i7(childAt);
                            break;
                        }
                    } else if (childAt instanceof mm1) {
                        i2 = hw1Var.i7(childAt);
                        break;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && td2Var.getCurrentMessagesGroup() == null) {
            is1 is1Var2 = hw1Var.C0;
            if (z3) {
                hw1Var.A0.getClass();
                is1Var2.h1(RecyclerView.S(td2Var), td2Var.getTop() - ((int) hw1Var.R9), false);
            } else {
                is1Var2.g1(i, i2);
            }
        }
        hw1Var.c1 = z2;
        hw1Var.cd(primaryMessageObject, false);
        hw1Var.c1 = false;
    }

    @Override
    public final void e2(td2 td2Var) {
        hw1 hw1Var = this.a;
        hw1Var.ab.k(td2Var, hw1Var, true);
        hw1Var.A0.N0(false);
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final void f0(String str) {
        hw1 hw1Var = this.a;
        at1 at1Var = hw1Var.d1;
        if (at1Var == null || at1Var.getVisibility() != 0) {
            zs1 zs1Var = hw1Var.T;
            if ((zs1Var == null || zs1Var.getVisibility() != 0) && hw1Var.a0 != null && str != null && str.length() > 0) {
                ws1 ws1Var = hw1Var.a0;
                ws1Var.setFieldText("@" + str + " ");
                hw1Var.a0.n1();
            }
        }
    }

    @Override
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject != null) {
            int a = eq8.a(messageObject);
            boolean a2 = h2e.a(a, 7);
            hw1 hw1Var = this.a;
            if (a2) {
                m41.b0(hw1Var).Q(2131624007, 36, eq8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                hw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                td2Var.b0(true);
            } else if (hw1Var.getParentActivity() != null) {
                if (hw1Var.C2 == null) {
                    int indexOfChild = hw1Var.m1.indexOfChild(hw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    xl5 y4 = hw1Var.y4(250.0f, 3, indexOfChild + 1, false);
                    hw1Var.C2 = y4;
                    y4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<sd2> pollButtons = td2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        sd2 sd2Var = pollButtons.get(i4);
                        float y = ((td2Var.getY() + sd2Var.b) - am.M(4.0f)) - hw1Var.R9;
                        hw1Var.F2 = am.M(13.3f) + sd2Var.a;
                        int A = j10.A(6.0f, sd2Var.b, i3);
                        hw1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = hw1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        hw1Var.A0.A0(0, (int) f, null);
                        hw1Var.E2 = td2Var;
                        return;
                    }
                }
                hw1Var.sc(td2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final void g() {
        a.t();
        boolean z = o21.a;
        a.q();
        v11.u(this.a.getParentActivity(), o21.g);
    }

    @Override
    public final void g0(td2 td2Var, int i) {
        boolean z = td2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        hw1 hw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) td2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (hw1Var.l6 != j) {
                hw1Var.presentFragment(hw1.ha(j));
            } else {
                hw1Var.p1.e(false, false);
            }
        }
        if (td2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            hw1Var.presentFragment(ProfileActivity.b3(((TLRPC.TL_messageMediaGiveawayResults) td2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    public final boolean h() {
        hw1 hw1Var = this.a;
        if (!rjc.D(hw1Var.f)) {
            TLRPC.Chat chat = hw1Var.e;
            if (chat != null) {
                if (ve2.T(chat) && !hw1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void h2(td2 td2Var, boolean z, boolean z2) {
        e(td2Var, z, true, z2);
    }

    public final void i(defpackage.td2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv1.i(td2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void i0(td2 td2Var) {
        ca7 messageObject = td2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = jh6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = jh6.M0(2131746252, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            ca7.d(spannableStringBuilder, false);
            x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
            hw1 hw1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((u97) arrayList.get(i)).l & 1) != 0) {
                        ca7 ca7Var = (ca7) currentMessagesGroup.d.get(i);
                        if (ca7Var != messageObject) {
                            int childCount = hw1Var.A0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = hw1Var.A0.getChildAt(i2);
                                if (childAt instanceof td2) {
                                    td2 td2Var2 = (td2) childAt;
                                    if (ca7Var.T(td2Var2.getMessageObject())) {
                                        td2Var = td2Var2;
                                    }
                                }
                            }
                            messageObject = ca7Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            hw1Var.nc(messageObject, spannableStringBuilder, 1);
            td2Var.L3(1, false, true);
        }
    }

    @Override
    public final boolean i2(int i) {
        boolean z;
        iq5 iq5Var;
        iq5 iq5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        hw1 hw1Var = this.a;
        z = ((e) hw1Var).inPreviewMode;
        if (z && hw1Var.ma) {
            iq5Var = ((e) hw1Var).parentLayout;
            if (iq5Var != null) {
                iq5Var2 = ((e) hw1Var).parentLayout;
                ((ActionBarLayout) iq5Var2).o();
            }
            return true;
        }
        return !b();
    }

    public final void j(td2 td2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, td2Var.getMessageObject(), null)) {
                eVar.presentFragment(new hw1(bundle));
            }
        }
    }

    @Override
    public final boolean j0(defpackage.td2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv1.j0(td2, boolean):boolean");
    }

    @Override
    public final void j1(td2 td2Var, float f, float f2) {
        g99 g99Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        h99 h99Var = this.a.Aa;
        if (h99Var != null && (g99Var = (g99) h99Var.a.get(h99.b(td2Var))) != null) {
            d99[] d99VarArr = g99Var.x;
            RectF rectF = g99Var.r;
            if (g99Var.N) {
                float f4 = (f - rectF.left) + g99Var.V;
                float f5 = (f2 - rectF.top) + g99Var.W;
                int floor = (int) Math.floor((f4 - (am.M(9.0f) - (am.M(11.0f) / 2.0f))) / am.M(53.0f));
                if ((-am.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = i2f.b(floor, 0, d99VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (g99Var.S != i) {
                    g99Var.a.performHapticFeedback(3, 1);
                    g99Var.S = i;
                    for (int i2 = 0; i2 < d99VarArr.length; i2++) {
                        d99 d99Var = d99VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (d99Var.p != z) {
                            ValueAnimator valueAnimator = d99Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            d99Var.p = z;
                            float f7 = d99Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            d99Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            d99Var.n.addUpdateListener(d99Var);
                            d99Var.n.setInterpolator(f99.a);
                            d99Var.n.start();
                        }
                        d99 d99Var2 = d99VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (d99Var2.m != z2) {
                            ValueAnimator valueAnimator2 = d99Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            d99Var2.m = z2;
                            float f8 = d99Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            d99Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            d99Var2.k.addUpdateListener(d99Var2);
                            d99Var2.k.setInterpolator(f99.a);
                            d99Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        on1 on1Var;
        sg2 sg2Var;
        boolean z;
        ewb ewbVar;
        long j;
        x5a x5aVar;
        int i;
        boolean z2;
        int i2;
        y5a y5aVar;
        int i3;
        float f;
        xl5 xl5Var;
        int i4;
        z02 z02Var;
        boolean z3;
        long j2;
        z02 z02Var2;
        ArrayList arrayList = null;
        if (!ca7Var.S4() && !ca7Var.g4()) {
            if (!ca7.R4(ca7Var.k) && !ca7Var.h4()) {
                if (ca7Var.J3()) {
                    MediaController y = MediaController.y();
                    ArrayList G = this.a.D0.G();
                    hw1 hw1Var = this.a;
                    long j3 = hw1Var.d7;
                    boolean z4 = !hw1Var.D0.O;
                    if (hw1Var.x4) {
                        long c = hw1Var.c();
                        z3 = z4;
                        j2 = c;
                    } else {
                        z3 = z4;
                        j2 = 0;
                    }
                    boolean n0 = y.n0(G, ca7Var, j3, z3, null, j2);
                    if (n0 && (z02Var2 = this.a.c4) != null) {
                        z02Var2.a(ca7Var, "open_media", nd4.f(ca7Var), null, true);
                    }
                    return n0;
                }
            } else {
                if (td2Var.I2()) {
                    float voiceHeaderTop = td2Var.getVoiceHeaderTop() + td2Var.getY();
                    hw1 hw1Var2 = this.a;
                    if (voiceHeaderTop >= hw1Var2.R9) {
                        hw1Var2.aa = ca7Var.f1();
                        this.a.ba = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean R = MediaController.y().R(ca7Var);
                if (!R) {
                    this.a.aa = 0;
                }
                MediaController y2 = MediaController.y();
                if (R) {
                    arrayList = this.a.k6(ca7Var, false);
                }
                y2.r0(arrayList, false);
                if (R && (z02Var = this.a.c4) != null) {
                    z02Var.a(ca7Var, "open_media", nd4.f(ca7Var), null, true);
                }
                return R;
            }
        } else {
            z5a z5aVar = this.a.Ca;
            if (z5aVar == null || z5aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!ca7Var.P3()) {
                            m41.b0(this.a).w(2131232822, jh6.M0(2131743084, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ca = new z5a(this.a.getParentActivity());
                z5a z5aVar2 = this.a.Ca;
                if (!ca7Var.P3()) {
                    on1Var = this.a.Fb(ca7Var, true);
                } else {
                    on1Var = null;
                }
                if (!ca7Var.P3()) {
                    sg2Var = this.a.Eb(ca7Var);
                } else {
                    sg2Var = null;
                }
                Activity activity = z5aVar2.a;
                x5a x5aVar2 = z5aVar2.c;
                z5aVar2.Y = on1Var;
                z5aVar2.Z = sg2Var;
                y5a y5aVar2 = z5aVar2.O;
                if (y5aVar2 != null) {
                    x5aVar2.removeView(y5aVar2);
                    z5aVar2.O = null;
                }
                z5aVar2.P = td2Var;
                ca7 messageObject = td2Var.getMessageObject();
                z5aVar2.N = messageObject;
                if (messageObject != null && messageObject.h4()) {
                    z = true;
                } else {
                    z = false;
                }
                z5aVar2.T = z;
                td2 td2Var2 = z5aVar2.P;
                if (td2Var2 != null) {
                    ewbVar = td2Var2.getResourcesProvider();
                } else {
                    ewbVar = null;
                }
                z5aVar2.M = ewbVar;
                if (z5aVar2.P != null) {
                    z5aVar2.U = 0.0f;
                    z5aVar2.V = td2Var.h;
                    if (td2Var.getParent() instanceof View) {
                        View view = (View) td2Var.getParent();
                        z5aVar2.U = view.getY() + z5aVar2.U;
                        z5aVar2.V = view.getY() + z5aVar2.V;
                    }
                    int width = z5aVar2.P.getWidth();
                    int height = z5aVar2.P.getHeight();
                    if (z5aVar2.T) {
                        height = Math.min(am.M(360.0f), Math.min(width, am.q.y));
                    }
                    z5aVar2.L = height - z5aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / am.p);
                    j = 0;
                    int i5 = height;
                    x5aVar = x5aVar2;
                    y5a y5aVar3 = new y5a(z5aVar2, z5aVar2.getContext(), djc.t0, z5aVar2.P.getResourcesProvider(), width, i5);
                    z5aVar2.O = y5aVar3;
                    z5aVar2.P.u0(y5aVar3);
                    z5aVar2.O.t0(z5aVar2.P);
                    z5aVar2.O.setDelegate(new rrf((byte) 25));
                    y5a y5aVar4 = z5aVar2.O;
                    ca7 ca7Var2 = z5aVar2.N;
                    x97 currentMessagesGroup = z5aVar2.P.getCurrentMessagesGroup();
                    td2 td2Var3 = z5aVar2.P;
                    y5aVar4.A3(ca7Var2, currentMessagesGroup, td2Var3.F, td2Var3.E, false, false);
                    if (!z5aVar2.T) {
                        w50 w50Var = new w50();
                        z5aVar2.W = w50Var;
                        y5a y5aVar5 = z5aVar2.O;
                        w50Var.i = y5aVar5;
                        y5aVar5.Nc = w50Var;
                        if (y5aVar5.getSeekBarWaveform() != null) {
                            o6a seekBarWaveform = z5aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = z5aVar2.s;
                            td2 td2Var4 = seekBarWaveform.n;
                            if (td2Var4 != null) {
                                td2Var4.invalidate();
                            }
                        }
                    }
                    z5aVar2.I = false;
                    x5aVar.addView(z5aVar2.O, new FrameLayout.LayoutParams(z5aVar2.P.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    x5aVar = x5aVar2;
                    i = 360;
                }
                TextureView textureView = z5aVar2.Q;
                if (textureView != null) {
                    x5aVar.removeView(textureView);
                    z5aVar2.Q = null;
                }
                if (z5aVar2.T) {
                    z5aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    z5aVar2.Q = textureView2;
                    x5aVar.addView(textureView2, 0, b1f.c(i, i));
                }
                tnc tncVar = MediaController.y().j0;
                if (tncVar != null) {
                    tncVar.f0();
                }
                tnc tncVar2 = z5aVar2.x;
                if (tncVar2 != null) {
                    tncVar2.f0();
                    z5aVar2.x.l0();
                    z5aVar2.x = null;
                }
                td2 td2Var5 = z5aVar2.P;
                if (td2Var5 != null && td2Var5.getMessageObject() != null) {
                    gf4.H(z5aVar2.P.getMessageObject().K1);
                    File K = gf4.K(z5aVar2.P.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        gf4.H(z5aVar2.P.getMessageObject().K1);
                        K = gf4.O(z5aVar2.P.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && z5aVar2.P.getMessageObject().k.attachPath != null) {
                        K = new File(z5aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        tnc tncVar3 = new tnc();
                        z5aVar2.x = tncVar3;
                        tncVar3.K = new q79(z5aVar2, (byte) 10);
                        if (z5aVar2.W != null) {
                            tncVar3.L = new tf8(z5aVar2, (byte) 18);
                        }
                        if (z5aVar2.T) {
                            tncVar3.z0(z5aVar2.Q);
                        }
                        z5aVar2.x.i0(Uri.fromFile(K), "other");
                        z5aVar2.x.g0();
                        mv3 mv3Var = z5aVar2.F;
                        if (mv3Var != null) {
                            mv3Var.s = z5aVar2.x;
                            mv3Var.a();
                        }
                    }
                    hw1 hw1Var3 = this.a;
                    hw1Var3.showDialog(hw1Var3.Ca);
                    return false;
                }
                xl5 xl5Var2 = z5aVar2.y;
                if (xl5Var2 != null) {
                    x5aVar.removeView(xl5Var2);
                    z5aVar2.y = null;
                }
                ca7 ca7Var3 = z5aVar2.N;
                if (ca7Var3 != null && ca7Var3.P3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ca7 ca7Var4 = z5aVar2.N;
                if (ca7Var4 != null && ca7.B0(ca7Var4.k) != djc.h(z5aVar2.N.K1).e()) {
                    xl5 xl5Var3 = new xl5(activity, 3);
                    z5aVar2.y = xl5Var3;
                    xl5Var3.q(true);
                    if (z2) {
                        long B0 = ca7.B0(z5aVar2.N.k);
                        int i6 = (B0 > j ? 1 : (B0 == j ? 0 : -1));
                        ca7 ca7Var5 = z5aVar2.N;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User X1 = li7.s1(ca7Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = rjc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = li7.s1(ca7Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        xl5 xl5Var4 = z5aVar2.y;
                        if (z5aVar2.T) {
                            i4 = 2131743164;
                        } else {
                            i4 = 2131743085;
                        }
                        xl5Var4.u(am.V2(jh6.a0(null, null, i4, str)));
                    } else {
                        xl5 xl5Var5 = z5aVar2.y;
                        if (z5aVar2.T) {
                            i3 = 2131743165;
                        } else {
                            i3 = 2131743086;
                        }
                        xl5Var5.u(am.V2(jh6.M0(i3, null)));
                    }
                    z5aVar2.y.r(12.0f);
                    xl5 xl5Var6 = z5aVar2.y;
                    if (!z2 && !z5aVar2.P.F) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    xl5Var6.setPadding(am.M(f), 0, 0, 0);
                    boolean z5 = z5aVar2.T;
                    xl5 xl5Var7 = z5aVar2.y;
                    if (z5) {
                        xl5Var7.p(0.5f, 0.0f);
                        xl5Var = z5aVar2.y;
                        xl5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        xl5Var7.p(0.0f, am.M(34.0f));
                        xl5Var = z5aVar2.y;
                        xl5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    xl5Var.v(14.0f);
                    xl5 xl5Var8 = z5aVar2.y;
                    xl5Var8.h = xl5.a(xl5Var8.getText(), z5aVar2.y.getTextPaint());
                    boolean z6 = z5aVar2.T;
                    xl5 xl5Var9 = z5aVar2.y;
                    td2 td2Var6 = z5aVar2.P;
                    if (z6) {
                        x5aVar.addView(xl5Var9, b1f.d((int) ((td2Var6.getWidth() / am.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((z5aVar2.P.getHeight() + z5aVar2.L) / am.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        x5aVar.addView(xl5Var9, b1f.d((int) ((td2Var6.getWidth() / am.p) * 0.6f), 150.0f, 17, ((((z5aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + z5aVar2.P.getBoundsLeft()) / am.p) + 1.0f, ((-75.0f) - ((z5aVar2.P.getHeight() / am.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    z5aVar2.y.w();
                }
                TextView textView = z5aVar2.E;
                if (textView != null) {
                    x5aVar.removeView(textView);
                    z5aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                z5aVar2.E = textView2;
                textView2.setTextColor(-1);
                z5aVar2.E.setTypeface(am.o());
                boolean o = jwb.I.o();
                TextView textView3 = z5aVar2.E;
                if (o) {
                    textView3.setBackground(jwb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(jwb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                z5aVar2.E.setPadding(am.M(12.0f), am.M(6.0f), am.M(12.0f), am.M(6.0f));
                n7f.a(z5aVar2.E);
                TextView textView4 = z5aVar2.E;
                if (z2) {
                    i2 = 2131743090;
                } else {
                    i2 = 2131743087;
                }
                textView4.setText(jh6.M0(i2, null));
                z5aVar2.E.setOnClickListener(new v5a(z5aVar2, (byte) 1));
                x5aVar.addView(z5aVar2.E, b1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (y5aVar = z5aVar2.O) != null && y5aVar.getMessageObject() != null && z5aVar2.O.getMessageObject().k != null) {
                    z5aVar2.O.getMessageObject().k.media_unread = false;
                    z5aVar2.O.invalidate();
                }
                hw1 hw1Var32 = this.a;
                hw1Var32.showDialog(hw1Var32.Ca);
                return false;
            }
        }
        return false;
    }

    @Override
    public final void k(td2 td2Var) {
        hw1 hw1Var = this.a;
        hw1Var.getNotificationCenter().k(ru7.q3, Long.valueOf(hw1Var.l6), td2Var);
    }

    @Override
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        hw1 hw1Var = this.a;
        if (!hw1Var.b8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) npb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (hw1Var.getParentActivity() != null) {
                if (hw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || npb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        vy0 vy0Var = new vy0(1, (ewb) hw1Var.Ha, (Context) hw1Var.getParentActivity(), false);
                        vy0Var.F();
                        vy0Var.O = str;
                        vy0Var.P = false;
                        vy0Var.Q = true;
                        CharSequence[] charSequenceArr = {jh6.M0(2131751726, null)};
                        hi hiVar = new hi(hw1Var, str, (byte) 3);
                        vy0Var.L = charSequenceArr;
                        vy0Var.K = hiVar;
                        hw1Var.showDialog(vy0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        hw1Var.pa(null, tL_inlineButtonTypeUrl.url, true, td2Var, td2Var.getMessageObject());
                        try {
                            td2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void k1(td2 td2Var) {
        oo8 oo8Var = this.a.Od;
        if (oo8Var != null && oo8Var.n == td2Var) {
            oo8Var.x.getClass();
        }
    }

    @Override
    public final void k2() {
        hw1 hw1Var = this.a;
        if (hw1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", hw1Var.l6);
            bundle.putInt("start_from", 10);
            hw1Var.presentFragment(new zr6(bundle, hw1Var.p1.getSharedMediaPreloader()));
            return;
        }
        m41.b0(hw1Var).Q(2131624214, 36, am.Q2(jh6.H(',', "UnlockSimilarChannelsPremium", hw1Var.getMessagesController().n4.b2.f()), -1, 0, new av1(this, (byte) 4), null)).j();
    }

    public final void l(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override
    public final mub l2() {
        return this.a.w9;
    }

    public final void m(TLRPC.User user, boolean z) {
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
                hw1 hw1Var = this.a;
                TLRPC.User user2 = hw1Var.f;
                if (user2 != null && user2.id == j && hw1Var.g4 == 0 && hw1Var.p1 != null) {
                    i3 = ((e) hw1Var).currentAccount;
                    if (zs0.g0(i3, user.id) != null) {
                        hw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) hw1Var).currentAccount;
                    zs0 g0 = zs0.g0(i, user.id);
                    if (g0 != null) {
                        hw1Var.presentFragment(g0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = hw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.J3(i4);
                Activity parentActivity = hw1Var.getParentActivity();
                i2 = ((e) hw1Var).classGuid;
                am.j3(parentActivity, i2);
                hw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void m0(td2 td2Var, int i, int i2) {
        ca7 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        hw1 hw1Var = this.a;
        xl5 xl5Var = hw1Var.P1;
        if (xl5Var != null) {
            xl5Var.f(true);
        }
        if (hw1Var.getParentActivity() != null && (messageObject = td2Var.getMessageObject()) != null && (S0 = messageObject.S0()) != null && S0.country != null) {
            try {
                str = new Locale("", S0.country).getDisplayCountry(jh6.D0().y);
            } catch (Exception e) {
                lf4.g(e, true);
                str = S0.country;
            }
            xl5 xl5Var2 = new xl5(hw1Var.getParentActivity(), 3);
            xl5Var2.q(true);
            xl5Var2.L = Layout.Alignment.ALIGN_NORMAL;
            xl5Var2.d = -1L;
            xl5Var2.U = true;
            xl5Var2.e = true;
            xl5Var2.r(12.0f);
            hw1Var.P1 = xl5Var2;
            xl5Var2.r0 = new ek1(this, xl5Var2, (byte) 23);
            xl5Var2.u(am.V2(jh6.a0(null, null, 2131750807, str)));
            hw1Var.P1.l(hw1Var.L);
            hw1Var.m1.addView(hw1Var.P1, b1f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            hw1Var.m1.post(new kr1(this, td2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final boolean m1() {
        hw1 hw1Var = this.a;
        if (hw1Var.m1.getMeasuredWidth() > hw1Var.m1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final void m2(td2 td2Var) {
        this.a.Ma(td2Var);
    }

    @Override
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        ewb ewbVar;
        ewb ewbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ca7 messageObject = td2Var.getMessageObject();
        TLRPC.MessageMedia n1 = ca7.n1(messageObject);
        if (messageMedia != null && messageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                x1(td2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            hw1 hw1Var = this.a;
            if (geoPoint != null) {
                if (am.K1(hw1Var)) {
                    pi6 pi6Var = new pi6(3);
                    ewbVar2 = ((e) hw1Var).resourceProvider;
                    pi6Var.setResourceProvider(ewbVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = hw1Var.getMessagesController().y1(hw1Var.a());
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
                    pi6Var.V0 = false;
                    pi6Var.H0(new ca7(djc.t0, tL_message, false, false));
                    hw1Var.presentFragment(pi6Var);
                }
            } else if (ca7.O2(messageMedia.document)) {
                vy2.e().m(hw1Var.getParentActivity());
                vy2.e().l(new pv1(this, tL_messageMediaPoll, pollAnswer, td2Var));
                vy2 e = vy2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (ca7.I2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                ca7 messageObject2 = td2Var.getMessageObject();
                ewbVar = ((e) hw1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, ewbVar, 200);
            } else if (ca7.K3(messageMedia.document)) {
                ca7 ca7Var = MediaController.y().v0;
                if (MediaController.y().I(messageObject) && ca7Var != null) {
                    boolean z3 = ca7Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.y().H()) {
                            MediaController.y().R(ca7Var);
                            return;
                        } else {
                            MediaController.y().Q(ca7Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message P5 = hw1.P5(message);
                P5.media = messageMedia;
                P5.attachPath = zo8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) hw1Var).currentAccount;
                ca7 ca7Var2 = new ca7(i8, P5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                ca7Var2.m0 = z;
                arrayList.add(ca7Var2);
                if (MediaController.y().I(messageObject)) {
                    MediaController.y().l(false, true, false, false);
                }
                MediaController.y().n0(arrayList, ca7Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !ca7.K4(document5)) {
                    i6 = ((e) hw1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    ig4 ig4Var = new ig4(i6, messageObject, document6, zo8.c(i, messageObject.k));
                    if (ig4Var.g) {
                        gf4.H(i6).g(document6);
                        ig4Var.a();
                        td2Var.Z();
                        return;
                    } else if (!ig4Var.f) {
                        gf4.H(i6).Z(document6, messageObject, 2, 0);
                        ig4Var.a();
                        td2Var.Z();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message P52 = hw1.P5(message2);
                        P52.media = messageMedia;
                        P52.attachPath = zo8.c(i, message2);
                        i7 = ((e) hw1Var).currentAccount;
                        ca7 ca7Var3 = new ca7(i7, P52, false, true);
                        if (ca7.y(messageMedia.document)) {
                            PhotoViewer.r0().T1(null, hw1Var, hw1Var.Ha);
                            PhotoViewer r0 = PhotoViewer.r0();
                            if (ca7Var3.D != 0) {
                                j = hw1Var.l6;
                                j2 = hw1Var.d7;
                                j3 = hw1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            r0.l1(ca7Var3, hw1Var, j, j2, j3, hw1Var.jb);
                            return;
                        }
                        try {
                            am.u2(ca7Var3, hw1Var.getParentActivity(), hw1Var.Ha, false);
                            return;
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                            hw1Var.G4(ca7Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || ca7.K4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message P53 = hw1.P5(message3);
                    P53.media = messageMedia3;
                    P53.attachPath = zo8.c(-2, message3);
                    i5 = ((e) hw1Var).currentAccount;
                    arrayList3.add(new ca7(i5, P53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || ca7.K4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message P54 = hw1.P5(message3);
                    P54.media = messageMedia2;
                    P54.attachPath = zo8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    P54.message = pollResults2.solution;
                    P54.entities = pollResults2.solution_entities;
                    i4 = ((e) hw1Var).currentAccount;
                    arrayList3.add(new ca7(i4, P54, false, true));
                    arrayList2.add(-3);
                }
                j1c.b(tL_messageMediaPoll.poll, hw1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || ca7.K4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message P55 = hw1.P5(message3);
                        P55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        P55.message = tL_textWithEntities2.text;
                        P55.entities = tL_textWithEntities2.entities;
                        P55.attachPath = zo8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) hw1Var).currentAccount;
                        arrayList3.add(new ca7(i3, P55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.r0().T1(null, hw1Var, hw1Var.Ha);
                    PhotoViewer.r0().n1(arrayList3, i10, hw1Var.a(), 0L, 0L, hw1Var.kb);
                }
            }
        }
    }

    @Override
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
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
        gd0 gd0Var;
        int i9;
        int i10;
        md0 md0Var;
        at1 at1Var;
        zs1 zs1Var;
        if (!h()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(ve2.K(chat, false));
        hw1 hw1Var = this.a;
        if (!isEmpty && hw1Var.e != null && (((at1Var = hw1Var.d1) == null || at1Var.getVisibility() != 0) && ((zs1Var = hw1Var.T) == null || zs1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = hw1Var.e;
        if (chat2 != null && ((hw1Var.s4 == 0 || hw1Var.x4) && (!ve2.T(chat2) || hw1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = hw1Var.e;
        if (chat3 != null && chat3.id == chat.id && !hw1Var.k8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        md0[] md0VarArr = new md0[i3 + 1 + i + i2];
        md0VarArr[0] = md0.d;
        if (i3 != 0) {
            if (chat.broadcast) {
                md0Var = md0.e;
            } else {
                md0Var = md0.f;
            }
            md0VarArr[1] = md0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            md0VarArr[i4] = md0.n;
            i4++;
        }
        if (i2 != 0) {
            md0VarArr[i4] = md0.r;
        }
        TLRPC.ChatFull N0 = hw1Var.getMessagesController().N0(chat.id);
        if (N0 == null) {
            i5 = ((e) hw1Var).classGuid;
            vs5 m = vs5.m(djc.t0, 0, chat);
            vs5 m2 = vs5.m(djc.t0, 1, chat);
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
            gd0Var = new gd0(m, m2, null, str, null, null, bitmapDrawable, chat, md0VarArr, new id0(i5, ru7.V, chat));
        } else {
            gd0Var = gd0.a(chat, N0, md0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (hl4.i(gd0Var)) {
            hl4.t().I((ViewGroup) hw1Var.fragmentView, hw1Var.Ha, gd0Var, new bf(this, chat, td2Var, (byte) 16));
            return true;
        }
        uz5 K = uz5.K(hw1Var, td2Var);
        K.b(2131232276, jh6.M0(2131747444, str2), new dv1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232098;
            i10 = 2131747469;
        } else {
            i9 = 2131232123;
            i10 = 2131747457;
        }
        K.l(i9, jh6.M0(i10, str2), new wo1(this, td2Var, chat, (byte) 7), i6);
        K.l(2131232232, jh6.M0(2131748336, str2), new dv1(this, chat, (byte) 2), i7);
        K.l(2131232364, jh6.M0(2131753744, str2), new dv1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -am.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final boolean n1(ca7 ca7Var) {
        qu1 qu1Var;
        hw1 hw1Var = this.a;
        if (hw1Var.Jb == 0 || ca7Var.f1() != hw1Var.Jb || ca7.B0(ca7Var.k) != hw1Var.l6 || hw1Var.g4 != 0) {
            if ((ca7.B0(ca7Var.k) == 1271266957 || ((qu1Var = hw1Var.D0) != null && qu1Var.O)) && hw1Var.g4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean o1(td2 td2Var, int i) {
        hw1 hw1Var = this.a;
        if (hw1Var.yc != 0 && td2Var.getMessageObject() != null && hw1Var.yc == td2Var.getMessageObject().f1() && hw1Var.zc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void p0(defpackage.td2 r26, float r27, float r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv1.p0(td2, float, float, boolean):void");
    }

    @Override
    public final void p1(td2 td2Var, boolean z) {
        e(td2Var, z, false, false);
    }

    @Override
    public final void q() {
        this.a.Fc();
    }

    @Override
    public final void q0() {
        td2 td2Var;
        ca7 messageObject;
        en m;
        hw1 hw1Var = this.a;
        if (!hw1Var.A3 && !uma.v0 && hw1Var.A0 != null && hw1Var.getParentActivity() != null && hw1Var.fragmentView != null) {
            xl5 xl5Var = hw1Var.I2;
            if (xl5Var != null) {
                if (xl5Var.W) {
                    return;
                }
            } else {
                int indexOfChild = hw1Var.m1.indexOfChild(hw1Var.U);
                if (indexOfChild != -1) {
                    xl5 y4 = hw1Var.y4(250.0f, 3, indexOfChild + 1, false);
                    hw1Var.I2 = y4;
                    y4.d = 10000L;
                    y4.m(hw1Var.getParentActivity().getResources().getDrawable(2131232822).mutate());
                    hw1Var.I2.u(jh6.M0(2131753748, null));
                } else {
                    return;
                }
            }
            int childCount = hw1Var.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = hw1Var.A0.getChildAt(i);
                if ((childAt instanceof td2) && (messageObject = (td2Var = (td2) childAt).getMessageObject()) != null && ca7.L4(messageObject.k) && (m = td2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !hw1Var.I2.W) {
                    ImageReceiver photoImage = td2Var.getPhotoImage();
                    float x7 = hw1Var.x7(td2Var, photoImage.M0);
                    float f = photoImage.O0;
                    View view = (View) td2Var.getParent();
                    float x72 = hw1Var.x7(td2Var, -td2Var.getTop());
                    if (x7 <= am.M(80.0f)) {
                        continue;
                    } else if ((x7 + f) - x72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        hw1Var.jc = td2Var;
                        xl5 xl5Var2 = hw1Var.I2;
                        xl5Var2.r0 = new po1(hw1Var, (byte) 10);
                        xl5Var2.x(hw1Var.w7(td2Var, td2Var.getNoSoundIconCenterX()), x7, true);
                        uma.C(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void q1(z97 z97Var) {
        StaticLayout staticLayout = z97Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = z97Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new im2(z97Var.L, charSequence, false), 0, spannableString.length(), 33);
            am.g(spannableString);
            m41.b0(this.a).i(jh6.M0(2131751981, null)).j();
        }
    }

    @Override
    public final boolean r0(defpackage.td2 r43, org.telegram.tgnet.TLRPC.PollAnswer r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rv1.r0(td2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final void s0(td2 td2Var, long j) {
        Bundle k = xz6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, td2Var.getMessageObject(), null)) {
            eVar.presentFragment(new hw1(k));
        }
    }

    @Override
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        hw1 hw1Var = this.a;
        if (!rjc.w(hw1Var.f)) {
            TLRPC.Chat chat = hw1Var.e;
            if (chat != null && !ve2.V(chat) && (C0 = hw1Var.getMessagesController().C0(hw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = hw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return jh6.M0(2131743596, null);
            }
        }
        return null;
    }

    @Override
    public final void u(td2 td2Var, float f, float f2) {
        hw1 hw1Var = this.a;
        hw1Var.Z5(td2Var, false, false, f, f2, true, false, false);
        hw1Var.A0.getClass();
        hw1Var.Hc(RecyclerView.S(td2Var));
    }

    @Override
    public final boolean u0(td2 td2Var) {
        int i;
        ca7 messageObject;
        TLRPC.Message message;
        if (td2Var != null) {
            hw1 hw1Var = this.a;
            if (hw1Var.getParentActivity() != null) {
                i = ((e) hw1Var).currentAccount;
                if (li7.s1(i).E4() && (messageObject = td2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.L2 || message.translatedRichMessage == null) {
                        return messageObject.u(hw1Var.e);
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
    public final void u1(td2 td2Var, int i) {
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
        ca7 messageObject = td2Var.getMessageObject();
        boolean z2 = false;
        kv1 kv1Var = null;
        kv1 kv1Var2 = null;
        File file = null;
        kv1 kv1Var3 = null;
        kv1 kv1Var4 = null;
        if (i == 19) {
            u11 u11Var = this.a.Cc;
            if (u11Var != null) {
                u11Var.a(true);
            }
            hw1 hw1Var = this.a;
            if (td2Var.getMessageObject() != null) {
                kv1Var2 = new kv1(this, td2Var, (byte) 2);
            }
            hw1Var.Cc = kv1Var2;
            hw1 hw1Var2 = this.a;
            final u11 u11Var2 = hw1Var2.Cc;
            final Activity parentActivity = hw1Var2.getParentActivity();
            final ewb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            u11Var2.d();
            u11Var2.b = new do0(atomicBoolean, (byte) 0);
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
            final String b = ho0.b(messageObject);
            TLRPC.Chat M02 = li7.s1(djc.t0).M0(Long.valueOf(-messageObject.a1()));
            if (M02 != null && ve2.V(M02)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            xo0.e(messageObject, new xkc(atomicBoolean, u11Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final u11 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final ewb g;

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
                        ewb ewbVar = this.g;
                        if (z3) {
                            ho0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, ewbVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            ho0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, ewbVar);
                        }
                    }
                }
            }, new wn0(atomicBoolean, u11Var2, (byte) 0));
        } else if (i == 21) {
            a.t();
            boolean z3 = o21.a;
            a.q();
            v11.u(this.a.getParentActivity(), o21.g);
        } else if (i == 84) {
            this.a.La(td2Var);
        } else if (i == 80) {
            hw1 hw1Var3 = this.a;
            on onVar = mq8.H1;
            if (hw1Var3.getParentActivity() != null) {
                hw1Var3.showDialog(new mq8(hw1Var3.getContext(), hw1Var3.getCurrentAccount(), messageObject, hw1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                z02 z02Var = this.a.c4;
                if (z02Var != null) {
                    String str = webPage2.url;
                    vd4 vd4Var = z02Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(vd4Var.a) || uptimeMillis - vd4Var.b >= 1000) {
                        vd4Var.a = str;
                        vd4Var.b = uptimeMillis;
                        z02Var.a(messageObject, "open_iv", null, null, false);
                    }
                }
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(messageObject) == null) {
                    this.a.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = li7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            hw1 hw1Var4 = this.a;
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
                hw1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File i1 = am.i1();
                    i1.mkdirs();
                    file = new File(i1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                hw1Var4.showDialog(new cf8(hw1Var4, null, user2, null, file, qe8.i(str2, false), str4, str5, hw1Var4.Ha));
            } catch (Exception e) {
                lf4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new hw1(xz6.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = li7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    M0 = messageObject.Z1.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = gwb.k(new StringBuilder("+"), user.phone, qe8.g());
                } else {
                    String str6 = ca7.o1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = qe8.g().f(str6);
                    } else {
                        M0 = jh6.M0(2131747490, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new gw2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.r4()) {
                this.a.Z9(messageObject, false, false);
                if (messageObject.T0 != null) {
                    u11 u11Var3 = this.a.Cc;
                    if (u11Var3 != null) {
                        u11Var3.a(true);
                    }
                    hw1 hw1Var5 = this.a;
                    if (td2Var.getMessageObject() != null) {
                        kv1Var3 = new kv1(this, td2Var, (byte) 4);
                    }
                    hw1Var5.Cc = kv1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    hw1 hw1Var6 = this.a;
                    v11.t(parentActivity2, parse, true, false, false, hw1Var6.Cc, null, false, hw1Var6.getMessagesController().n4.K2.f, false, false);
                    return;
                }
                return;
            }
            TLRPC.WebPage X1 = messageObject.X1();
            if (X1 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
                X1 = messageMedia2.webpage;
            }
            TLRPC.WebPage webPage3 = X1;
            if (webPage3 != null) {
                if (webPage3.attributes != null) {
                    for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                        if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                            storyItem.dialogId = fi3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, ueb.a(this.a.A0));
                            return;
                        }
                    }
                }
                if (!this.a.ua(webPage3.url, td2Var, null, messageObject.f1(), 2)) {
                    u11 u11Var4 = this.a.Cc;
                    if (u11Var4 != null) {
                        u11Var4.a(true);
                    }
                    hw1 hw1Var7 = this.a;
                    if (td2Var.getMessageObject() != null) {
                        kv1Var4 = new kv1(this, td2Var, (byte) 5);
                    }
                    hw1Var7.Cc = kv1Var4;
                    v11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Cc, null, false, true, false, false);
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
                u11 u11Var5 = this.a.Cc;
                if (u11Var5 != null) {
                    u11Var5.a(true);
                }
                hw1 hw1Var8 = this.a;
                if (td2Var.getMessageObject() != null) {
                    kv1Var = new kv1(this, td2Var, (byte) 3);
                }
                hw1Var8.Cc = kv1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (rx6.d0(i2).q0(group) == null) {
                        this.a.Cc.d();
                        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.Cc.b = new ae(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new ca1((byte) 1, this, z2)), (byte) 22);
                        return;
                    }
                }
                v11.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.Cc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final int v0() {
        hw1 hw1Var = this.a;
        fs1 fs1Var = hw1Var.A0;
        if (fs1Var == null) {
            return 0;
        }
        return (fs1Var.getMeasuredHeight() - hw1Var.A0.getPaddingBottom()) - ((int) hw1Var.R9);
    }

    @Override
    public final void v1(td2 td2Var, boolean z, boolean z2) {
        e(td2Var, z, false, z2);
    }

    @Override
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            hw1 hw1Var = this.a;
            tx3.D0(hw1Var, ca7Var, hw1Var.jb, str2, str3, str4, str, i, i2, -1, hw1Var.Y7());
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    @Override
    public final boolean x0(long j) {
        TLRPC.ChatFull N0;
        hw1 hw1Var = this.a;
        TLRPC.Chat chat = hw1Var.e;
        if (chat == null || ve2.V(chat)) {
            return false;
        }
        li7 messagesController = hw1Var.getMessagesController();
        long j2 = hw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        vn6 vn6Var = (vn6) messagesController.s1.f(j2);
        if (vn6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) vn6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        nv1 nv1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && v11.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        hw1 hw1Var = this.a;
        z02 z02Var = hw1Var.c4;
        if (z02Var != null) {
            z02Var.b(td2Var.getMessageObject(), str);
        }
        u11 u11Var = hw1Var.Cc;
        if (u11Var != null) {
            u11Var.a(true);
        }
        if (td2Var.getMessageObject() == null) {
            nv1Var = null;
        } else {
            nv1Var = new nv1(this, td2Var);
        }
        hw1Var.Cc = nv1Var;
        if (!z2 && !v11.g(parse, false, null)) {
            ck.o0(hw1Var, str, true, true, true, !z2, hw1Var.Cc, webPage, hw1Var.Ha);
        } else {
            v11.t(hw1Var.getParentActivity(), parse, true, true, false, hw1Var.Cc, null, false, true, false, false);
        }
    }

    @Override
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        ai7 ai7Var;
        Integer num;
        vs5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        hw1 hw1Var = this.a;
        if (isEmpty) {
            i = ((e) hw1Var).currentAccount;
            bt8 bt8Var = new bt8(hw1Var, i, user, null, null, hw1Var.Ha);
            td2Var.getLocationOnScreen(new int[2]);
            bt8Var.m2 = td2Var.getNameStatusX();
            bt8Var.n2 = td2Var.getNameStatusY();
            bt8Var.q2 = td2Var.getScaleX();
            bt8Var.o2 = td2Var.getLeft();
            bt8Var.p2 = td2Var.getTop();
            bt8Var.r2 = td2Var;
            int f = rjc.f(user);
            if (f >= 7) {
                i2 = ((e) hw1Var).currentAccount;
                bi7 bi7Var = li7.s1(i2).H3;
                if (bi7Var != null) {
                    ai7Var = bi7Var.d(f);
                } else {
                    ai7Var = null;
                }
                if (ai7Var != null) {
                    num = Integer.valueOf(ai7Var.f());
                } else {
                    num = null;
                }
                bt8Var.l2 = num;
            } else {
                bt8Var.l2 = Integer.valueOf(hw1Var.getThemedColor(jwb.r8[f]));
            }
            nm nmVar = td2Var.Fa;
            if (nmVar != null && (nmVar.f[0] instanceof pm)) {
                bt8Var.q2 *= 0.95f;
                if (document != null) {
                    lf0 lf0Var = new lf0(hw1Var.getParentActivity());
                    pob d = ur3.d(document.thumbs, jwb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = gf4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = vs5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && ca7.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = vs5.b(document);
                        str2 = "160_160";
                    }
                    vs5 vs5Var = b;
                    String str3 = str2;
                    lf0Var.setLayerNum(7);
                    lf0Var.setRoundRadius(am.M(4.0f));
                    lf0Var.k(vs5Var, str3, vs5.c(x, document), "140_140", d, document);
                    if (ca7.C4(document)) {
                        Integer num2 = bt8Var.l2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = hw1Var.getThemedColor(jwb.v6);
                        }
                        lf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        bt8Var.t2 = ca7.j1(document);
                    } else {
                        bt8Var.t2 = ca7.j1(document);
                    }
                    bt8Var.s2 = lf0Var;
                    bt8Var.v2 = true;
                }
            }
            hw1Var.showDialog(bt8Var);
            return;
        }
        v11.u(hw1Var.getParentActivity(), "https://" + hw1Var.getMessagesController().P2 + "/nft/" + str);
    }

    @Override
    public final void y1(td2 td2Var) {
        ca7 messageObject = td2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final void z(td2 td2Var) {
        ca7 messageObject;
        if (td2Var != null && (messageObject = td2Var.getMessageObject()) != null && messageObject.k != null) {
            int f1 = messageObject.f1();
            hw1 hw1Var = this.a;
            if (hw1Var.yc != f1 || hw1Var.zc != 7) {
                TLRPC.InputPeer j1 = hw1Var.getMessagesController().j1(ca7.B0(messageObject.k));
                TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
                getrichmessage.peer = j1;
                getrichmessage.id = f1;
                u11 u11Var = hw1Var.Cc;
                if (u11Var != null) {
                    u11Var.a(true);
                    hw1Var.Cc = null;
                }
                nr1 nr1Var = new nr1(hw1Var, f1, td2Var, (byte) 2);
                nr1Var.b = new ek1(hw1Var, r3, (byte) 15);
                hw1Var.Cc = nr1Var;
                nr1Var.d();
                int[] iArr = {hw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new sc((byte) 0), new yn1(hw1Var, nr1Var, iArr, td2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final boolean z1() {
        hw1 hw1Var = this.a;
        if (hw1Var.m1.getKeyboardHeight() + hw1Var.Ra >= am.M(20.0f)) {
            return true;
        }
        return false;
    }
}
