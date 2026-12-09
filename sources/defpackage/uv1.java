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
public final class uv1 implements pd2 {
    public final kw1 a;

    public uv1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override
    public final void A1(vd2 vd2Var, qr0 qr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = qr0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            kw1 kw1Var = this.a;
            if (b == 1) {
                long n = gi3.n(message.from_id);
                y0 y0Var = new y0(this, message, (byte) 29);
                Pattern pattern = dk.a;
                Activity parentActivity = kw1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = kh6.M0(2131743973, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.V2(kh6.a0(null, null, 2131743972, xi7.s1(njc.t0).A1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                lxb.X(editText, nwb.G6, null);
                editText.setHint(kh6.M0(2131743971, null));
                lxb.D(editText, nwb.H6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(nwb.T(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new uj(parentActivity)});
                if (kh6.a0) {
                    i3 = bm.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = bm.M(8.0f);
                if (kh6.a0) {
                    M = 0;
                } else {
                    M = bm.M(24.0f);
                }
                editText.setPadding(i3, M2, M, bm.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(kh6.M0(2131751562, null), new o(y0Var, editText, (byte) 4));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                deVar.O = new rf(editText, (byte) 0);
                frameLayout.addView(editText, k1f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                bm.g3(new c1(editText, (byte) 13), 100L);
                kw1Var.showDialog(deVar);
                TextView textView = (TextView) deVar.d(-1);
                if (textView != null) {
                    lxb.X(textView, nwb.q7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) kw1Var).currentAccount;
                    boolean A = we2.A(i, kw1Var.e, 24);
                    if (A) {
                        i2 = ((e) kw1Var).currentAccount;
                        we2.A(i2, kw1Var.e, 5);
                    }
                    fh fhVar = new fh(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    kw1Var.s5(fhVar, ik.m(starsAmount), !A);
                }
            } else if (b == 3) {
                kw1Var.Y5(vd2Var, true, false, vd2Var.getLastTouchX(), vd2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                kw1Var.g2.k(messageObject.Z1(), true);
            }
        }
    }

    @Override
    public final void B0(vd2 vd2Var, boolean z) {
        e(vd2Var, z, true, false);
    }

    @Override
    public final void B1() {
        iwb iwbVar;
        kw1 kw1Var = this.a;
        if (kw1Var.m1 != null && kw1Var.getParentActivity() != null) {
            Context context = kw1Var.m1.getContext();
            iwbVar = ((e) kw1Var).resourceProvider;
            kj5.U0(context, kw1Var, iwbVar, null);
        }
    }

    @Override
    public final boolean C1(bn bnVar) {
        TLRPC.InputStickerSet j1;
        int i;
        kw1 kw1Var = this.a;
        if (!kw1Var.getMessagesController().N3() && bnVar != null && !bnVar.standard) {
            long documentId = bnVar.getDocumentId();
            TLRPC.Document document = bnVar.document;
            if (document == null) {
                i = ((e) kw1Var).currentAccount;
                document = qm.e(i, documentId);
            }
            if (document != null && (j1 = pa7.j1(document)) != null) {
                dy6.d0(njc.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                y04 y04Var = new y04(kw1Var, kw1Var.getParentActivity(), kw1Var.Da, arrayList);
                q04 q04Var = y04Var.l1;
                q04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(q04Var);
                q04Var.w = imageReceiver;
                if (q04Var.d) {
                    imageReceiver.I();
                }
                q04Var.x = true;
                q04Var.y.e(true, 1.0f);
                q04Var.w.Z(ws5.b(document), "140_140", ws5.c(hf4.x(document.thumbs, 90, false, null, false), document), "140_140", vr3.d(document.thumbs, nwb.m6, 0.2f, true), 0L, null, null, 0);
                q04Var.w.m0(7);
                ImageReceiver imageReceiver2 = q04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = q04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(q04Var);
                boolean X7 = kw1Var.X7();
                y04Var.g0 = X7;
                y04Var.h = X7;
                kw1Var.showDialog(y04Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean D(defpackage.vd2 r34, org.telegram.tgnet.TLRPC.TodoItem r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv1.D(vd2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void D0(defpackage.vd2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv1.D0(vd2):void");
    }

    @Override
    public final void E(vd2 vd2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (vd2Var != null && document != null) {
            kw1 kw1Var = this.a;
            if (kw1Var.getParentLayout() != null && X1(vd2Var)) {
                boolean K3 = pa7.K3(document);
                vd2Var.setScrimBlockBounds(rectF);
                wz5 K = wz5.K(kw1Var, vd2Var);
                if (K3) {
                    i = 2131745575;
                } else {
                    i = 2131745595;
                }
                K.b(2131232124, kh6.M0(i, null), new yo1(this, vd2Var, document, (byte) 6), false);
                K.p = new fv1(vd2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void F(vd2 vd2Var) {
        pa7 messageObject = vd2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.h6(true);
        kw1 kw1Var = this.a;
        kw1Var.getMessagesStorage().a2(pa7.B0(messageObject.k), messageObject.k);
        kw1Var.getMessagesController().l4.h(messageObject, true, false);
        e(vd2Var, true, false, true);
    }

    @Override
    public final void G(defpackage.vd2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv1.G(vd2, int, float, float, boolean):void");
    }

    @Override
    public final void G1(vd2 vd2Var, TLObject tLObject, boolean z) {
        jq5 jq5Var;
        int i;
        long j;
        int i2;
        jq5 jq5Var2;
        kw1 kw1Var = this.a;
        if (kw1Var.getParentActivity() != null && tLObject != null) {
            jq5Var = ((e) kw1Var).parentLayout;
            if (jq5Var != null) {
                jq5Var2 = ((e) kw1Var).parentLayout;
                if (((ActionBarLayout) jq5Var2).w()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232593, 2, kw1Var.getResourceProvider(), kw1Var.getParentActivity());
                lxb.h(nwb.G8, kw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                c8 c8Var = new c8(kw1Var.getParentActivity(), false, false);
                c8Var.k(kh6.M0(2131747477, null), 2131232098, null);
                c8Var.setMinimumWidth(160);
                c8Var.setOnClickListener(new u81(this, (byte) 10));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(kw1Var.getParentActivity(), false, false);
                c8Var2.k(kh6.M0(2131746328, null), 2131232054, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, vd2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                kw1 kw1Var2 = new kw1(bundle);
                kw1Var2.ia = true;
                kw1Var.presentFragmentAsPreviewWithMenu(kw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                kw1Var.p5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (we2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) kw1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) kw1Var).currentAccount;
                rd4 rd4Var = new rd4(j2, j, 0, "open_channel", null, "channel_rec", null, od4.g(i2), Utilities.b.nextLong());
                String i3 = od4.i(i);
                if (i3 != null) {
                    od4.e.postRunnable(new hd4(i3, rd4Var, (byte) 0));
                }
            }
            kw1Var.presentFragment(new kw1(bundle));
        }
    }

    @Override
    public final boolean H0(vd2 vd2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean m3 = pa7.m3(vd2Var.getMessageObject().k);
        kw1 kw1Var = this.a;
        if (m3) {
            TLRPC.Message message = vd2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = gi3.n(peer2);
            m41 b0 = m41.b0(kw1Var);
            i2 = ((e) kw1Var).currentAccount;
            b0.Q(2131624116, 36, bm.V2(kh6.a0(null, null, 2131743673, gi3.k(i2, n)))).k(true);
            return false;
        } else if (!vd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = vd2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = gi3.n(peer);
            m41 b02 = m41.b0(kw1Var);
            i = ((e) kw1Var).currentAccount;
            b02.Q(2131624116, 36, bm.V2(kh6.a0(null, null, 2131743674, gi3.k(i, n2)))).k(true);
            return false;
        } else if (!kw1Var.getUserConfig().p()) {
            m41.b0(kw1Var).Q(2131624214, 36, bm.Q2(kh6.M0(2131743650, null), -1, 2, new dv1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = we2.M(kw1Var.e, kw1Var.s8, true);
            final qfa sendMessagesHelper = kw1Var.getSendMessagesHelper();
            final pa7 messageObject = vd2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(pa7.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
            tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
            tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(pa7.B0(messageObject.k));
            if (z) {
                tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    qfa qfaVar = qfa.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final ml7 messagesStorage = qfaVar.getMessagesStorage();
                        pa7 pa7Var = messageObject;
                        final long B0 = pa7.B0(pa7Var.k);
                        final int f1 = pa7Var.f1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        dr3 dr3Var = messagesStorage.a;
                        final long j = M;
                        dr3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.rk7.run():void");
                            }
                        });
                        qfaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    }
                    bm.f3(new c94(qfaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void H1(vd2 vd2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = vd2Var.getCurrentUser();
        kw1 kw1Var = this.a;
        if (bm.F1(kw1Var.getParentActivity()) && (chat = kw1Var.e) != null && currentUser != null && !we2.V(chat)) {
            xi7 messagesController = kw1Var.getMessagesController();
            long j = kw1Var.e.id;
            long j2 = currentUser.id;
            wn6 wn6Var = (wn6) messagesController.s1.f(j);
            if (wn6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) wn6Var.f(j2);
            d(vd2Var, chatParticipant);
        }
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
    public final void J0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        kw1 kw1Var = this.a;
        if (!kw1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rpb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (kw1Var.getParentActivity() != null) {
                if (kw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    ys1 ys1Var = kw1Var.a0;
                    pa7 messageObject = vd2Var.getMessageObject();
                    pa7 messageObject2 = vd2Var.getMessageObject();
                    or1 or1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    u11 u11Var = kw1Var.yc;
                    if (u11Var != null) {
                        u11Var.a(true);
                        kw1Var.yc = null;
                    }
                    if (str != null && vd2Var.getMessageObject() != null) {
                        or1Var = new or1(kw1Var, vd2Var.getMessageObject().f1(), str, vd2Var, (byte) 1);
                        kw1Var.yc = or1Var;
                    } else {
                        kw1Var.yc = null;
                    }
                    ys1Var.u0(keyboardButtonProto, messageObject, messageObject2, or1Var);
                }
            }
        }
    }

    @Override
    public final void J1(vd2 vd2Var) {
        pa7 messageObject = vd2Var.getMessageObject();
        kw1 kw1Var = this.a;
        kw1Var.v5 = messageObject;
        kw1Var.C7();
    }

    @Override
    public final void K0(vd2 vd2Var) {
        int i;
        int i2;
        ks1 ks1Var;
        pa7 primaryMessageObject = vd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            kw1 kw1Var = this.a;
            hs1 hs1Var = kw1Var.A0;
            if (hs1Var != null && (ks1Var = kw1Var.C0) != null && ks1Var.y < 0) {
                for (int childCount = hs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = kw1Var.A0.getChildAt(childCount);
                    kw1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (childAt instanceof vd2) {
                            if (((vd2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = kw1Var.h7(childAt);
                                break;
                            }
                        } else if (childAt instanceof pm1) {
                            i2 = kw1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            kw1Var.bd(primaryMessageObject, false);
            yl5 yl5Var = kw1Var.P1;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            if (i >= 0 && vd2Var.getCurrentMessagesGroup() == null) {
                kw1Var.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final em8 K1() {
        return this.a.Va;
    }

    @Override
    public final void L(vd2 vd2Var, CharacterStyle characterStyle, boolean z) {
        c12 c12Var;
        String str;
        kw1 kw1Var = this.a;
        if (!z && (c12Var = kw1Var.c4) != null) {
            pa7 messageObject = vd2Var.getMessageObject();
            if (characterStyle instanceof zgc) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof xr4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            c12Var.b(messageObject, str);
        }
        kw1Var.m6(characterStyle, z, vd2Var.getMessageObject(), vd2Var);
    }

    @Override
    public final void L1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new im2(str2, str, false), 0, spannableString.length(), 33);
        bm.g(spannableString);
        m41.b0(this.a).i(kh6.M0(2131751980, null)).j();
    }

    @Override
    public final boolean M() {
        kw1 kw1Var = this.a;
        if (!bkc.B(kw1Var.f) && !bkc.D(kw1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final void M0(vd2 vd2Var, float f, float f2) {
        this.a.Y5(vd2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final boolean M1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv1.M1(long):boolean");
    }

    @Override
    public final int N() {
        return this.a.g4;
    }

    @Override
    public final String N0(vd2 vd2Var) {
        kw1 kw1Var;
        int i;
        if (vd2Var.getMessageObject() != null && (i = (kw1Var = this.a).uc) != 0 && i == vd2Var.getMessageObject().f1() && kw1Var.vc == 3) {
            return kw1Var.xc;
        }
        return null;
    }

    @Override
    public final void N1(vd2 vd2Var, lb8 lb8Var) {
        TLRPC.Message message;
        if (vd2Var == null) {
            lb8Var.run();
            return;
        }
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.o4() || messageObject.Z2()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        lb8Var.run();
    }

    @Override
    public final void O(vd2 vd2Var) {
        pa7 primaryMessageObject = vd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.bd(primaryMessageObject, false);
    }

    @Override
    public final void O0(vd2 vd2Var) {
        float f;
        if (vd2Var.getMessageObject().z3()) {
            S0();
            return;
        }
        kw1 kw1Var = this.a;
        if (!kw1Var.A3 && kw1Var.A0 != null && kw1Var.getParentActivity() != null && kw1Var.fragmentView != null) {
            if (kw1Var.J2 == null) {
                int indexOfChild = kw1Var.m1.indexOfChild(kw1Var.U);
                if (indexOfChild != -1) {
                    yl5 x4 = kw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    kw1Var.J2 = x4;
                    x4.u(kh6.M0(2131749067, null));
                } else {
                    return;
                }
            }
            pa7 messageObject = vd2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = vd2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (vd2Var.getMeasuredHeight() - Math.max(0, vd2Var.getBottom() - ((View) vd2Var.getParent()).getMeasuredHeight())) - bm.M(50.0f);
                } else {
                    float M = bm.M(22.0f);
                    if (!messageObject.P3() && vd2Var.y9 && vd2Var.j9 != null) {
                        f = bm.M(20.0f) + M;
                    } else {
                        f = M;
                    }
                }
                if (kw1Var.w7(vd2Var, f) > bm.M(80.0f)) {
                    kw1Var.J2.x(kw1Var.v7(vd2Var, vd2Var.getForwardNameCenterX()), kw1Var.w7(vd2Var, f) - bm.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void O1(vd2 vd2Var) {
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.Z5();
            messageObject.M1 = true;
            vd2Var.I1();
            vd2Var.requestLayout();
            this.a.D0.M(messageObject, false, false);
        }
    }

    @Override
    public final int P(vd2 vd2Var) {
        yo8 yo8Var;
        kw1 kw1Var = this.a;
        if (kw1Var.Bd.f && (yo8Var = kw1Var.Kd) != null && yo8Var.n == vd2Var && yo8Var.a.getWidth() > 0) {
            return kw1Var.Kd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final void Q(vd2 vd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        kw1 kw1Var = this.a;
        if (kw1Var.getParentActivity() != null) {
            if (kw1Var.wa == null) {
                q99 q99Var = new q99(kw1Var.getParentActivity());
                kw1Var.wa = q99Var;
                kw1Var.m1.addView(q99Var, k1f.e(-1, -1, 48));
            }
            q99 q99Var2 = kw1Var.wa;
            HashMap hashMap = q99Var2.a;
            ArrayList arrayList = q99Var2.c;
            arrayList.clear();
            int i = q99Var2.d;
            njc h = njc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = dy6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && xi7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = xi7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !gi3.B(j3)) {
                        if (gi3.D(dialog.id)) {
                            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !bkc.v(X1) && !bkc.z(X1) && !bkc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !we2.r0(M0) && ((!M0.gigagroup || we2.N(M0)) && (!we2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = q99.b(vd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && gi3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                p99 p99Var = new p99(q99Var2, vd2Var, arrayList5, new rz8(q99Var2, b, (byte) 23));
                p99Var.setBounds(0, 0, q99Var2.getMeasuredWidth(), q99Var2.getMeasuredHeight());
                p99Var.setCallback(q99Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, p99Var);
                }
            }
        }
    }

    @Override
    public final tw1 R() {
        return this.a.Oc;
    }

    @Override
    public final boolean R0(vd2 vd2Var, TL_iv.PageBlock pageBlock) {
        pa7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (vd2Var != null && pageBlock != null) {
            kw1 kw1Var = this.a;
            if (kw1Var.getParentActivity() != null && (messageObject = vd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    xr9 xr9Var = (xr9) arrayList2.get(i);
                    if (xr9Var instanceof ks9) {
                        arrayList.add(((ks9) xr9Var).t0);
                    } else if (xr9Var instanceof ws9) {
                        arrayList.add(((ws9) xr9Var).t0);
                    } else if (xr9Var instanceof cs9) {
                        ArrayList arrayList3 = ((cs9) xr9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((rr9) obj).b);
                        }
                    } else if (xr9Var instanceof os9) {
                        ArrayList arrayList4 = ((os9) xr9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((rr9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, kw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new bv1(kw1Var, arrayList), null, 0L, 0L, 0L, true, new av1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final void S(pa7 pa7Var) {
        this.a.s.put(pa7Var, Boolean.TRUE);
    }

    @Override
    public final void S0() {
        kw1 kw1Var = this.a;
        kw1Var.i6();
        UndoView undoView = kw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, kw1Var.l6, null);
    }

    @Override
    public final boolean S1(pa7 pa7Var) {
        return !this.a.s.containsKey(pa7Var);
    }

    @Override
    public final void T(vd2 vd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        pr1 pr1Var;
        int i;
        xh7 xh7Var;
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            kw1 kw1Var = this.a;
            u11 u11Var = kw1Var.yc;
            if (u11Var != null) {
                u11Var.a(true);
                kw1Var.yc = null;
            }
            if (vd2Var.getMessageObject() == null) {
                kw1Var.yc = null;
                pr1Var = null;
            } else {
                pr1Var = new pr1(kw1Var, vd2Var.getMessageObject().f1(), vd2Var, (byte) 1);
                kw1Var.yc = pr1Var;
            }
            i = ((e) this.a).currentAccount;
            s5b v = s5b.v(i, false);
            Objects.requireNonNull(pr1Var);
            wj1 wj1Var = new wj1(pr1Var, (byte) 12);
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            iwb F = s5b.F();
            if (messageObject != null && context != null) {
                long B0 = pa7.B0(messageObject.k);
                int f1 = messageObject.f1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = xi7.s1(v.a).j1(B0);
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
                xh7Var = new xh7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new jv0(v, messageObject, tL_inputInvoiceMessage, wj1Var, (byte) 25)), (byte) 24);
            } else {
                xh7Var = null;
            }
            if (xh7Var != null) {
                pr1Var.b = xh7Var;
                pr1Var.d();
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
                    TLRPC.TL_message O5 = kw1.O5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        O5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        O5.attachPath = message.attachPath;
                    }
                    O5.media = tL_messageExtendedMedia.media;
                    O5.noforwards = true;
                    arrayList.add(new pa7(messageObject.K1, O5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer r0 = PhotoViewer.r0();
                kw1 kw1Var2 = this.a;
                r0.T1(null, kw1Var2, kw1Var2.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
            }
        }
    }

    @Override
    public final void U1(vd2 vd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        pa7 messageObject;
        if (chat == null) {
            return;
        }
        kw1 kw1Var = this.a;
        aVar = ((e) kw1Var).actionBar;
        if (!aVar.C() && !kw1Var.b8()) {
            if (!z && chat.signature_profiles && (messageObject = vd2Var.getMessageObject()) != null && pa7.B0(messageObject.k) != 1271266957) {
                kw1Var.Ea(gi3.n(messageObject.k.from_id));
                return;
            } else {
                i(vd2Var, chat, i, z);
                return;
            }
        }
        kw1Var.Ra(vd2Var, f, f2, true);
    }

    @Override
    public final void V(vd2 vd2Var, TLRPC.User user, float f, float f2) {
        org.telegram.ui.ActionBar.a aVar;
        kw1 kw1Var = this.a;
        aVar = ((e) kw1Var).actionBar;
        boolean z = true;
        if (!aVar.C() && !kw1Var.b8()) {
            if (vd2Var != null && vd2Var.getMessageObject() != null && vd2Var.getMessageObject().r4()) {
                t1(vd2Var, 10);
                return;
            }
            if (!we2.c0(kw1Var.e) && !kw1Var.j8()) {
                z = false;
            }
            n(user, z);
            return;
        }
        kw1Var.Ra(vd2Var, f, f2, true);
    }

    @Override
    public final void V1(vd2 vd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        kw1 kw1Var = this.a;
        kw1Var.getSendMessagesHelper().m0(true, vd2Var.getMessageObject(), keyboardInlineButton, null, null, kw1Var);
    }

    @Override
    public final void W0(vd2 vd2Var) {
        kw1 kw1Var = this.a;
        if (!kw1Var.getMessagesController().h5()) {
            de deVar = new de(3, null, kw1Var.getParentActivity());
            deVar.r(200L);
            kw1Var.getMessagesController().R0(new rd(this, deVar, vd2Var, (byte) 11));
            return;
        }
        if (vd2Var.getMessageObject() != null) {
            vd2Var.getMessageObject().t2 = Boolean.FALSE;
        }
        vd2Var.I3();
    }

    @Override
    public final boolean W1(vd2 vd2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        gd0 b;
        int i2;
        ct1 ct1Var;
        bt1 bt1Var;
        if (!h()) {
            return false;
        }
        kw1 kw1Var = this.a;
        if (kw1Var.e != null && (((ct1Var = kw1Var.d1) == null || ct1Var.getVisibility() != 0) && ((bt1Var = kw1Var.T) == null || bt1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = kw1Var.e;
        if (chat != null && ((kw1Var.s4 == 0 || kw1Var.x4) && (!we2.T(chat) || kw1Var.e.megagroup))) {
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
        TLRPC.UserFull Y1 = kw1Var.getMessagesController().Y1(user.id);
        if (Y1 == null) {
            i = ((e) kw1Var).classGuid;
            b = gd0.b(user, i, md0VarArr);
        } else {
            b = gd0.c(user, Y1, md0VarArr);
            if (!hl4.i(b)) {
                i2 = ((e) kw1Var).classGuid;
                b = gd0.b(user, i2, md0VarArr);
            }
        }
        if (hl4.i(b)) {
            hl4.r().J((ViewGroup) kw1Var.fragmentView, kw1Var.Da, b, new cf(this, vd2Var, user, (byte) 15));
            return true;
        }
        wz5 K = wz5.K(kw1Var, vd2Var);
        K.b(2131232276, kh6.M0(2131747452, null), new Runnable(this) {
            public final uv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                uv1 uv1Var = this.b;
                switch (b2) {
                    case 0:
                        uv1Var.n(user2, false);
                        return;
                    case 1:
                        uv1Var.c(user2);
                        return;
                    default:
                        uv1Var.a.Ca(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232123, kh6.M0(2131745265, null), new yo1(this, vd2Var, user, (byte) 7), false);
        K.l(2131232232, kh6.M0(2131748344, null), new Runnable(this) {
            public final uv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                uv1 uv1Var = this.b;
                switch (b2) {
                    case 0:
                        uv1Var.n(user2, false);
                        return;
                    case 1:
                        uv1Var.c(user2);
                        return;
                    default:
                        uv1Var.a.Ca(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232364, kh6.M0(2131753743, null), new Runnable(this) {
            public final uv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                uv1 uv1Var = this.b;
                switch (b2) {
                    case 0:
                        uv1Var.n(user2, false);
                        return;
                    case 1:
                        uv1Var.c(user2);
                        return;
                    default:
                        uv1Var.a.Ca(user2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -bm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void X(int i) {
        CharSequence Q2;
        int i2;
        SpannableStringBuilder V2;
        int i3;
        kw1 kw1Var = this.a;
        try {
            if (i == 0) {
                kw1Var.t5();
                vt1 vt1Var = kw1Var.O3;
                if (vt1Var != null) {
                    vt1Var.l(0L, 84, null, new dv1(this, (byte) 1));
                    kw1Var.O3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = kh6.x(kw1Var.getMessagesController().K3, true);
                if (kw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) kw1Var).currentAccount;
                    V2 = bm.V2(kh6.G(gbc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) kw1Var).currentAccount;
                    V2 = bm.V2(kh6.G(gbc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                m41.b0(kw1Var).G(2131624298, 6, V2).k(true);
                kw1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = kh6.x(kw1Var.getMessagesController().K3, true);
                m41 b0 = m41.b0(kw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) bm.V2(kh6.G(kw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    Q2 = bm.Q2(kh6.M0(2131743556, null), -1, 0, new dv1(this, (byte) 2), null);
                } else if (kw1Var.getMessagesController().K3 <= 0) {
                    Q2 = "";
                } else {
                    Q2 = bm.Q2(kh6.a0(null, null, 2131743555, x2), -1, 0, new dv1(this, (byte) 3), null);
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
    public final void X0(vd2 vd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(vd2Var, reactionCount, z, f, f2);
    }

    @Override
    public final boolean X1(vd2 vd2Var) {
        pa7 messageObject;
        if (vd2Var == null) {
            messageObject = null;
        } else {
            messageObject = vd2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            kw1 kw1Var = this.a;
            if (kw1Var.g4 != 1 && !kw1Var.Z7() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean Y() {
        if (this.a.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final CharacterStyle Z(vd2 vd2Var) {
        kw1 kw1Var;
        int i;
        if (vd2Var.getMessageObject() != null && (i = (kw1Var = this.a).uc) != 0 && i == vd2Var.getMessageObject().f1() && kw1Var.vc == 1) {
            return kw1Var.wc;
        }
        return null;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        kw1 kw1Var = this.a;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null) {
            CharSequence fieldText = ys1Var.getFieldText();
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
            String K = we2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                kw1Var.a0.setFieldText(spannableStringBuilder);
                bm.g3(new dv1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final void a1(vd2 vd2Var) {
        pa7 pa7Var;
        long j;
        int i;
        ArrayList arrayList;
        tg2 tg2Var;
        ka7 ka7Var;
        int i2;
        kw1 kw1Var = this.a;
        q99 q99Var = kw1Var.wa;
        if (q99Var != null) {
            HashMap hashMap = q99Var.a;
            p99 p99Var = (p99) hashMap.get(q99.b(vd2Var));
            e41 e41Var = null;
            if (p99Var != null) {
                pa7Var = p99Var.F;
            } else {
                pa7Var = null;
            }
            p99 p99Var2 = (p99) kw1Var.wa.a.get(q99.b(vd2Var));
            if (p99Var2 != null && (i2 = p99Var2.S) != -1) {
                j = p99Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (pa7Var != null && j != 0) {
                Activity parentActivity = kw1Var.getParentActivity();
                i = ((e) kw1Var).currentAccount;
                boolean z = false;
                if (!dk.h(parentActivity, i, j, false)) {
                    if (pa7Var.d1() != 0 && (ka7Var = (ka7) kw1Var.P6.f(pa7Var.d1())) != null) {
                        arrayList = ka7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = bh4.t(pa7Var);
                    }
                    if (j == njc.h(njc.t0).n) {
                        z = true;
                    }
                    long j2 = j;
                    tg2 tg2Var2 = new tg2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        tg2Var2.run();
                        tg2Var = null;
                    } else {
                        tg2Var = tg2Var2;
                    }
                    e41Var = m41.v(kw1Var.getParentActivity(), kw1Var, null, 1, j2, 1, kw1Var.getThemedColor(nwb.uj), kw1Var.getThemedColor(nwb.wj), 5000, false, tg2Var);
                    e41Var.k = true;
                    e41Var.k(e41Var.e instanceof p31);
                }
            }
            p99 p99Var3 = (p99) hashMap.get(q99.b(vd2Var));
            if (p99Var3 != null) {
                if (e41Var == null) {
                    p99Var3.S = -1;
                    p99Var3.d();
                    return;
                }
                i31 i31Var = e41Var.e;
                if (!(i31Var instanceof l31)) {
                    p99Var3.d();
                    return;
                }
                l31 l31Var = (l31) i31Var;
                p99Var3.X = l31Var;
                l31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = p99Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(p99Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final boolean b() {
        org.telegram.ui.ActionBar.a aVar;
        org.telegram.ui.ActionBar.a aVar2;
        boolean z;
        kw1 kw1Var = this.a;
        aVar = ((e) kw1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) kw1Var).actionBar;
            if (!aVar2.C() && !kw1Var.b8()) {
                z = ((e) kw1Var).inPreviewMode;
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
    public final void b2(vd2 vd2Var, float f, float f2) {
        pa7 messageObject = vd2Var.getMessageObject();
        int i = messageObject.D;
        kw1 kw1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(kw1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(gi3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
                de deVar = new de(3, null, kw1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = kw1Var.getMessagesController().n4.H3.f();
                deVar.setOnCancelListener(new pu0(this, kw1Var.getConnectionsManager().sendRequest(getgroupcall, new qo0(this, deVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                deVar.r(600L);
                return;
            }
            TLRPC.User user = kw1Var.f;
            if (user != null) {
                boolean J4 = messageObject.J4();
                TLRPC.UserFull userFull = kw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                ptc.m(user, J4, i2, kw1Var.getParentActivity(), kw1Var.getMessagesController().Y1(kw1Var.f.id), kw1Var.getAccountInstance());
                return;
            }
            return;
        }
        kw1Var.Y5(vd2Var, true, false, f, f2, messageObject.J3(), false, false);
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        kw1 kw1Var = this.a;
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null) {
            CharSequence fieldText = ys1Var.getFieldText();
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
            String p = bkc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(bh4.o(bkc.k(user, false), " "));
                spannableString.setSpan(new zgc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            kw1Var.a0.setFieldText(spannableStringBuilder);
            bm.g3(new dv1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final boolean c0() {
        boolean z;
        kw1 kw1Var = this.a;
        if (!kw1Var.b8()) {
            z = ((e) kw1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c1(defpackage.vd2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv1.c1(vd2):void");
    }

    public final void d(vd2 vd2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        iwb iwbVar;
        TLRPC.User currentUser = vd2Var.getCurrentUser();
        kw1 kw1Var = this.a;
        kw1Var.getUserConfig().f();
        if (bm.F1(kw1Var.getParentActivity()) && (chat = kw1Var.e) != null && currentUser != null && !we2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == kw1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == kw1Var.getUserConfig().e()) {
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
                Activity parentActivity = kw1Var.getParentActivity();
                i = ((e) kw1Var).currentAccount;
                iwbVar = ((e) kw1Var).resourceProvider;
                esb.b(parentActivity, i, -kw1Var.e.id, currentUser, str2, z6, z7, z3, iwbVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == kw1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (we2.T(kw1Var.e)) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                kw1Var.getMessagesController();
                tL_channels_getParticipant.channel = xi7.i1(kw1Var.e);
                tL_channels_getParticipant.participant = kw1Var.getMessagesController().j1(currentUser.id);
                kw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new tc((byte) 0), new pg2(this, vd2Var, (byte) 7));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = kw1Var.getParentActivity();
            i = ((e) kw1Var).currentAccount;
            iwbVar = ((e) kw1Var).resourceProvider;
            esb.b(parentActivity2, i, -kw1Var.e.id, currentUser, str2, z62, z72, z3, iwbVar);
        }
    }

    @Override
    public final void d0(pa7 pa7Var) {
        if (pa7.L4(pa7Var.k)) {
            this.a.Eb(pa7Var, true);
        }
    }

    public final void e(vd2 vd2Var, boolean z, boolean z2, boolean z3) {
        pa7 primaryMessageObject;
        int i;
        int i2;
        ks1 ks1Var;
        if (vd2Var == null || (primaryMessageObject = vd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        kw1 kw1Var = this.a;
        hs1 hs1Var = kw1Var.A0;
        if (hs1Var != null && (ks1Var = kw1Var.C0) != null && ks1Var.y < 0) {
            for (int childCount = hs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = kw1Var.A0.getChildAt(childCount);
                kw1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (childAt instanceof vd2) {
                        if (((vd2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = kw1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof pm1) {
                        i2 = kw1Var.h7(childAt);
                        break;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && vd2Var.getCurrentMessagesGroup() == null) {
            ks1 ks1Var2 = kw1Var.C0;
            if (z3) {
                kw1Var.A0.getClass();
                ks1Var2.h1(RecyclerView.S(vd2Var), vd2Var.getTop() - ((int) kw1Var.R9), false);
            } else {
                ks1Var2.g1(i, i2);
            }
        }
        kw1Var.c1 = z2;
        kw1Var.bd(primaryMessageObject, false);
        kw1Var.c1 = false;
    }

    @Override
    public final void e1(vd2 vd2Var, ArrayList arrayList, int i, int i2, int i3) {
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject != null) {
            int a = oq8.a(messageObject);
            boolean a2 = o2e.a(a, 7);
            kw1 kw1Var = this.a;
            if (a2) {
                m41.b0(kw1Var).Q(2131624007, 36, oq8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                kw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                vd2Var.Z(true);
            } else if (kw1Var.getParentActivity() != null) {
                if (kw1Var.C2 == null) {
                    int indexOfChild = kw1Var.m1.indexOfChild(kw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    yl5 x4 = kw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    kw1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<ud2> pollButtons = vd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        ud2 ud2Var = pollButtons.get(i4);
                        float y = ((vd2Var.getY() + ud2Var.b) - bm.M(4.0f)) - kw1Var.R9;
                        kw1Var.F2 = bm.M(13.3f) + ud2Var.a;
                        int A = k10.A(6.0f, ud2Var.b, i3);
                        kw1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = kw1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        kw1Var.A0.A0(0, (int) f, null);
                        kw1Var.E2 = vd2Var;
                        return;
                    }
                }
                kw1Var.rc(vd2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final void e2() {
        this.a.P7();
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final void f2(vd2 vd2Var) {
        kw1 kw1Var = this.a;
        kw1Var.Wa.k(vd2Var, kw1Var, true);
        kw1Var.A0.N0(false);
    }

    @Override
    public final void g() {
        a.t();
        boolean z = o21.a;
        a.q();
        v11.u(this.a.getParentActivity(), o21.g);
    }

    @Override
    public final void g0(String str) {
        kw1 kw1Var = this.a;
        ct1 ct1Var = kw1Var.d1;
        if (ct1Var == null || ct1Var.getVisibility() != 0) {
            bt1 bt1Var = kw1Var.T;
            if ((bt1Var == null || bt1Var.getVisibility() != 0) && kw1Var.a0 != null && str != null && str.length() > 0) {
                ys1 ys1Var = kw1Var.a0;
                ys1Var.setFieldText("@" + str + " ");
                kw1Var.a0.n1();
            }
        }
    }

    public final boolean h() {
        kw1 kw1Var = this.a;
        if (!bkc.D(kw1Var.f)) {
            TLRPC.Chat chat = kw1Var.e;
            if (chat != null) {
                if (we2.T(chat) && !kw1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void h0(vd2 vd2Var, int i) {
        boolean z = vd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        kw1 kw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) vd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (kw1Var.l6 != j) {
                kw1Var.presentFragment(kw1.ga(j));
            } else {
                kw1Var.p1.e(false, false);
            }
        }
        if (vd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            kw1Var.presentFragment(ProfileActivity.a3(((TLRPC.TL_messageMediaGiveawayResults) vd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    public final void i(defpackage.vd2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv1.i(vd2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void i1(vd2 vd2Var, float f, float f2) {
        p99 p99Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        q99 q99Var = this.a.wa;
        if (q99Var != null && (p99Var = (p99) q99Var.a.get(q99.b(vd2Var))) != null) {
            m99[] m99VarArr = p99Var.x;
            RectF rectF = p99Var.r;
            if (p99Var.N) {
                float f4 = (f - rectF.left) + p99Var.V;
                float f5 = (f2 - rectF.top) + p99Var.W;
                int floor = (int) Math.floor((f4 - (bm.M(9.0f) - (bm.M(11.0f) / 2.0f))) / bm.M(53.0f));
                if ((-bm.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = r2f.b(floor, 0, m99VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (p99Var.S != i) {
                    p99Var.a.performHapticFeedback(3, 1);
                    p99Var.S = i;
                    for (int i2 = 0; i2 < m99VarArr.length; i2++) {
                        m99 m99Var = m99VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (m99Var.p != z) {
                            ValueAnimator valueAnimator = m99Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            m99Var.p = z;
                            float f7 = m99Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            m99Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            m99Var.n.addUpdateListener(m99Var);
                            m99Var.n.setInterpolator(o99.a);
                            m99Var.n.start();
                        }
                        m99 m99Var2 = m99VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (m99Var2.m != z2) {
                            ValueAnimator valueAnimator2 = m99Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            m99Var2.m = z2;
                            float f8 = m99Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            m99Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            m99Var2.k.addUpdateListener(m99Var2);
                            m99Var2.k.setInterpolator(o99.a);
                            m99Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void i2(vd2 vd2Var, boolean z, boolean z2) {
        e(vd2Var, z, true, z2);
    }

    public final void j(vd2 vd2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, vd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new kw1(bundle));
            }
        }
    }

    @Override
    public final void j0(vd2 vd2Var) {
        pa7 messageObject = vd2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = kh6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = kh6.M0(2131746260, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            pa7.d(spannableStringBuilder, false);
            ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
            kw1 kw1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((ha7) arrayList.get(i)).l & 1) != 0) {
                        pa7 pa7Var = (pa7) currentMessagesGroup.d.get(i);
                        if (pa7Var != messageObject) {
                            int childCount = kw1Var.A0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = kw1Var.A0.getChildAt(i2);
                                if (childAt instanceof vd2) {
                                    vd2 vd2Var2 = (vd2) childAt;
                                    if (pa7Var.T(vd2Var2.getMessageObject())) {
                                        vd2Var = vd2Var2;
                                    }
                                }
                            }
                            messageObject = pa7Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            kw1Var.mc(messageObject, spannableStringBuilder, 1);
            vd2Var.H3(1, false, true);
        }
    }

    @Override
    public final void j1(vd2 vd2Var) {
        yo8 yo8Var = this.a.Kd;
        if (yo8Var != null && yo8Var.n == vd2Var) {
            yo8Var.x.getClass();
        }
    }

    @Override
    public final boolean j2(int i) {
        boolean z;
        jq5 jq5Var;
        jq5 jq5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        kw1 kw1Var = this.a;
        z = ((e) kw1Var).inPreviewMode;
        if (z && kw1Var.ia) {
            jq5Var = ((e) kw1Var).parentLayout;
            if (jq5Var != null) {
                jq5Var2 = ((e) kw1Var).parentLayout;
                ((ActionBarLayout) jq5Var2).p();
            }
            return true;
        }
        return !b();
    }

    @Override
    public final void k(vd2 vd2Var) {
        kw1 kw1Var = this.a;
        kw1Var.getNotificationCenter().k(dv7.q3, Long.valueOf(kw1Var.l6), vd2Var);
    }

    @Override
    public final boolean k0(defpackage.vd2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv1.k0(vd2, boolean):boolean");
    }

    @Override
    public final boolean k2(vd2 vd2Var, pa7 pa7Var) {
        rn1 rn1Var;
        tg2 tg2Var;
        boolean z;
        iwb iwbVar;
        long j;
        f6a f6aVar;
        int i;
        boolean z2;
        int i2;
        g6a g6aVar;
        int i3;
        float f;
        yl5 yl5Var;
        int i4;
        c12 c12Var;
        boolean z3;
        long j2;
        c12 c12Var2;
        ArrayList arrayList = null;
        if (!pa7Var.S4() && !pa7Var.g4()) {
            if (!pa7.R4(pa7Var.k) && !pa7Var.h4()) {
                if (pa7Var.J3()) {
                    MediaController z4 = MediaController.z();
                    ArrayList G = this.a.D0.G();
                    kw1 kw1Var = this.a;
                    long j3 = kw1Var.d7;
                    boolean z5 = !kw1Var.D0.O;
                    if (kw1Var.x4) {
                        long c = kw1Var.c();
                        z3 = z5;
                        j2 = c;
                    } else {
                        z3 = z5;
                        j2 = 0;
                    }
                    boolean q0 = z4.q0(G, pa7Var, j3, z3, null, j2);
                    if (q0 && (c12Var2 = this.a.c4) != null) {
                        c12Var2.a(pa7Var, "open_media", od4.f(pa7Var), null, true);
                    }
                    return q0;
                }
            } else {
                boolean V = MediaController.z().V(pa7Var);
                MediaController z6 = MediaController.z();
                if (V) {
                    arrayList = this.a.j6(pa7Var, false);
                }
                z6.u0(arrayList, false);
                if (V && (c12Var = this.a.c4) != null) {
                    c12Var.a(pa7Var, "open_media", od4.f(pa7Var), null, true);
                }
                return V;
            }
        } else {
            h6a h6aVar = this.a.ya;
            if (h6aVar == null || h6aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!pa7Var.P3()) {
                            m41.b0(this.a).w(2131232822, kh6.M0(2131743098, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new h6a(this.a.getParentActivity());
                h6a h6aVar2 = this.a.ya;
                if (!pa7Var.P3()) {
                    rn1Var = this.a.Eb(pa7Var, true);
                } else {
                    rn1Var = null;
                }
                if (!pa7Var.P3()) {
                    tg2Var = this.a.Db(pa7Var);
                } else {
                    tg2Var = null;
                }
                Activity activity = h6aVar2.a;
                f6a f6aVar2 = h6aVar2.c;
                h6aVar2.Y = rn1Var;
                h6aVar2.Z = tg2Var;
                g6a g6aVar2 = h6aVar2.O;
                if (g6aVar2 != null) {
                    f6aVar2.removeView(g6aVar2);
                    h6aVar2.O = null;
                }
                h6aVar2.P = vd2Var;
                pa7 messageObject = vd2Var.getMessageObject();
                h6aVar2.N = messageObject;
                if (messageObject != null && messageObject.h4()) {
                    z = true;
                } else {
                    z = false;
                }
                h6aVar2.T = z;
                vd2 vd2Var2 = h6aVar2.P;
                if (vd2Var2 != null) {
                    iwbVar = vd2Var2.getResourcesProvider();
                } else {
                    iwbVar = null;
                }
                h6aVar2.M = iwbVar;
                if (h6aVar2.P != null) {
                    h6aVar2.U = 0.0f;
                    h6aVar2.V = vd2Var.h;
                    if (vd2Var.getParent() instanceof View) {
                        View view = (View) vd2Var.getParent();
                        h6aVar2.U = view.getY() + h6aVar2.U;
                        h6aVar2.V = view.getY() + h6aVar2.V;
                    }
                    int width = h6aVar2.P.getWidth();
                    int height = h6aVar2.P.getHeight();
                    if (h6aVar2.T) {
                        height = Math.min(bm.M(360.0f), Math.min(width, bm.q.y));
                    }
                    h6aVar2.L = height - h6aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / bm.p);
                    j = 0;
                    int i5 = height;
                    f6aVar = f6aVar2;
                    g6a g6aVar3 = new g6a(h6aVar2, h6aVar2.getContext(), njc.t0, h6aVar2.P.getResourcesProvider(), width, i5);
                    h6aVar2.O = g6aVar3;
                    h6aVar2.P.s0(g6aVar3);
                    h6aVar2.O.r0(h6aVar2.P);
                    h6aVar2.O.setDelegate(new zrf((byte) 25));
                    g6a g6aVar4 = h6aVar2.O;
                    pa7 pa7Var2 = h6aVar2.N;
                    ka7 currentMessagesGroup = h6aVar2.P.getCurrentMessagesGroup();
                    vd2 vd2Var3 = h6aVar2.P;
                    g6aVar4.w3(pa7Var2, currentMessagesGroup, vd2Var3.F, vd2Var3.E, false, false);
                    if (!h6aVar2.T) {
                        w50 w50Var = new w50();
                        h6aVar2.W = w50Var;
                        g6a g6aVar5 = h6aVar2.O;
                        w50Var.i = g6aVar5;
                        g6aVar5.Kc = w50Var;
                        if (g6aVar5.getSeekBarWaveform() != null) {
                            u6a seekBarWaveform = h6aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = h6aVar2.s;
                            vd2 vd2Var4 = seekBarWaveform.n;
                            if (vd2Var4 != null) {
                                vd2Var4.invalidate();
                            }
                        }
                    }
                    h6aVar2.I = false;
                    f6aVar.addView(h6aVar2.O, new FrameLayout.LayoutParams(h6aVar2.P.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    f6aVar = f6aVar2;
                    i = 360;
                }
                TextureView textureView = h6aVar2.Q;
                if (textureView != null) {
                    f6aVar.removeView(textureView);
                    h6aVar2.Q = null;
                }
                if (h6aVar2.T) {
                    h6aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    h6aVar2.Q = textureView2;
                    f6aVar.addView(textureView2, 0, k1f.c(i, i));
                }
                doc docVar = MediaController.z().j0;
                if (docVar != null) {
                    docVar.f0();
                }
                doc docVar2 = h6aVar2.x;
                if (docVar2 != null) {
                    docVar2.f0();
                    h6aVar2.x.l0();
                    h6aVar2.x = null;
                }
                vd2 vd2Var5 = h6aVar2.P;
                if (vd2Var5 != null && vd2Var5.getMessageObject() != null) {
                    hf4.H(h6aVar2.P.getMessageObject().K1);
                    File K = hf4.K(h6aVar2.P.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        hf4.H(h6aVar2.P.getMessageObject().K1);
                        K = hf4.O(h6aVar2.P.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && h6aVar2.P.getMessageObject().k.attachPath != null) {
                        K = new File(h6aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        doc docVar3 = new doc();
                        h6aVar2.x = docVar3;
                        docVar3.K = new sm9(h6aVar2, (byte) 6);
                        if (h6aVar2.W != null) {
                            docVar3.L = new wl8(h6aVar2, (byte) 15);
                        }
                        if (h6aVar2.T) {
                            docVar3.z0(h6aVar2.Q);
                        }
                        h6aVar2.x.i0(Uri.fromFile(K), "other");
                        h6aVar2.x.g0();
                        ov3 ov3Var = h6aVar2.F;
                        if (ov3Var != null) {
                            ov3Var.s = h6aVar2.x;
                            ov3Var.a();
                        }
                    }
                    kw1 kw1Var2 = this.a;
                    kw1Var2.showDialog(kw1Var2.ya);
                    return false;
                }
                yl5 yl5Var2 = h6aVar2.y;
                if (yl5Var2 != null) {
                    f6aVar.removeView(yl5Var2);
                    h6aVar2.y = null;
                }
                pa7 pa7Var3 = h6aVar2.N;
                if (pa7Var3 != null && pa7Var3.P3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pa7 pa7Var4 = h6aVar2.N;
                if (pa7Var4 != null && pa7.B0(pa7Var4.k) != njc.h(h6aVar2.N.K1).e()) {
                    yl5 yl5Var3 = new yl5(activity, 3);
                    h6aVar2.y = yl5Var3;
                    yl5Var3.q(true);
                    if (z2) {
                        long B0 = pa7.B0(h6aVar2.N.k);
                        int i6 = (B0 > j ? 1 : (B0 == j ? 0 : -1));
                        pa7 pa7Var5 = h6aVar2.N;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User X1 = xi7.s1(pa7Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = bkc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = xi7.s1(pa7Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        yl5 yl5Var4 = h6aVar2.y;
                        if (h6aVar2.T) {
                            i4 = 2131743178;
                        } else {
                            i4 = 2131743099;
                        }
                        yl5Var4.u(bm.V2(kh6.a0(null, null, i4, str)));
                    } else {
                        yl5 yl5Var5 = h6aVar2.y;
                        if (h6aVar2.T) {
                            i3 = 2131743179;
                        } else {
                            i3 = 2131743100;
                        }
                        yl5Var5.u(bm.V2(kh6.M0(i3, null)));
                    }
                    h6aVar2.y.r(12.0f);
                    yl5 yl5Var6 = h6aVar2.y;
                    if (!z2 && !h6aVar2.P.F) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    yl5Var6.setPadding(bm.M(f), 0, 0, 0);
                    boolean z7 = h6aVar2.T;
                    yl5 yl5Var7 = h6aVar2.y;
                    if (z7) {
                        yl5Var7.p(0.5f, 0.0f);
                        yl5Var = h6aVar2.y;
                        yl5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        yl5Var7.p(0.0f, bm.M(34.0f));
                        yl5Var = h6aVar2.y;
                        yl5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    yl5Var.v(14.0f);
                    yl5 yl5Var8 = h6aVar2.y;
                    yl5Var8.h = yl5.a(yl5Var8.getText(), h6aVar2.y.getTextPaint());
                    boolean z8 = h6aVar2.T;
                    yl5 yl5Var9 = h6aVar2.y;
                    vd2 vd2Var6 = h6aVar2.P;
                    if (z8) {
                        f6aVar.addView(yl5Var9, k1f.d((int) ((vd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((h6aVar2.P.getHeight() + h6aVar2.L) / bm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        f6aVar.addView(yl5Var9, k1f.d((int) ((vd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, ((((h6aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + h6aVar2.P.getBoundsLeft()) / bm.p) + 1.0f, ((-75.0f) - ((h6aVar2.P.getHeight() / bm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    h6aVar2.y.w();
                }
                TextView textView = h6aVar2.E;
                if (textView != null) {
                    f6aVar.removeView(textView);
                    h6aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                h6aVar2.E = textView2;
                textView2.setTextColor(-1);
                h6aVar2.E.setTypeface(bm.o());
                boolean o = nwb.I.o();
                TextView textView3 = h6aVar2.E;
                if (o) {
                    textView3.setBackground(nwb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(nwb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                h6aVar2.E.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(6.0f));
                w7f.a(h6aVar2.E);
                TextView textView4 = h6aVar2.E;
                if (z2) {
                    i2 = 2131743104;
                } else {
                    i2 = 2131743101;
                }
                textView4.setText(kh6.M0(i2, null));
                h6aVar2.E.setOnClickListener(new d6a(h6aVar2, (byte) 1));
                f6aVar.addView(h6aVar2.E, k1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (g6aVar = h6aVar2.O) != null && g6aVar.getMessageObject() != null && h6aVar2.O.getMessageObject().k != null) {
                    h6aVar2.O.getMessageObject().k.media_unread = false;
                    h6aVar2.O.invalidate();
                }
                kw1 kw1Var22 = this.a;
                kw1Var22.showDialog(kw1Var22.ya);
                return false;
            }
        }
        return false;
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
    public final void l0(vd2 vd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        kw1 kw1Var = this.a;
        if (!kw1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rpb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) rpb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (kw1Var.getParentActivity() != null) {
                if (kw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || rpb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        vy0 vy0Var = new vy0(1, (iwb) kw1Var.Da, (Context) kw1Var.getParentActivity(), false);
                        vy0Var.G();
                        vy0Var.O = str;
                        vy0Var.P = false;
                        vy0Var.Q = true;
                        CharSequence[] charSequenceArr = {kh6.M0(2131751725, null)};
                        ii iiVar = new ii(kw1Var, str, (byte) 3);
                        vy0Var.L = charSequenceArr;
                        vy0Var.K = iiVar;
                        kw1Var.showDialog(vy0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        kw1Var.oa(null, tL_inlineButtonTypeUrl.url, true, vd2Var, vd2Var.getMessageObject());
                        try {
                            vd2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean l1() {
        kw1 kw1Var = this.a;
        if (kw1Var.m1.getMeasuredWidth() > kw1Var.m1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final void l2() {
        kw1 kw1Var = this.a;
        if (kw1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", kw1Var.l6);
            bundle.putInt("start_from", 10);
            kw1Var.presentFragment(new as6(bundle, kw1Var.p1.getSharedMediaPreloader()));
            return;
        }
        m41.b0(kw1Var).Q(2131624214, 36, bm.Q2(kh6.H(',', "UnlockSimilarChannelsPremium", kw1Var.getMessagesController().n4.c2.f()), -1, 0, new dv1(this, (byte) 4), null)).j();
    }

    @Override
    public final void m(vd2 vd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        iwb iwbVar;
        iwb iwbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        pa7 messageObject = vd2Var.getMessageObject();
        TLRPC.MessageMedia n1 = pa7.n1(messageObject);
        if (messageMedia != null && messageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                w1(vd2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            kw1 kw1Var = this.a;
            if (geoPoint != null) {
                if (bm.K1(kw1Var)) {
                    qi6 qi6Var = new qi6(3);
                    iwbVar2 = ((e) kw1Var).resourceProvider;
                    qi6Var.setResourceProvider(iwbVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = kw1Var.getMessagesController().y1(kw1Var.a());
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
                    qi6Var.V0 = false;
                    qi6Var.G0(new pa7(njc.t0, tL_message, false, false));
                    kw1Var.presentFragment(qi6Var);
                }
            } else if (pa7.O2(messageMedia.document)) {
                yy2.e().m(kw1Var.getParentActivity());
                yy2.e().l(new sv1(this, tL_messageMediaPoll, pollAnswer, vd2Var));
                yy2 e = yy2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (pa7.I2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                pa7 messageObject2 = vd2Var.getMessageObject();
                iwbVar = ((e) kw1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, iwbVar, 200);
            } else if (pa7.K3(messageMedia.document)) {
                pa7 pa7Var = MediaController.z().v0;
                if (MediaController.z().H(messageObject) && pa7Var != null) {
                    boolean z3 = pa7Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.z().G()) {
                            MediaController.z().V(pa7Var);
                            return;
                        } else {
                            MediaController.z().U(pa7Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message O5 = kw1.O5(message);
                O5.media = messageMedia;
                O5.attachPath = jp8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) kw1Var).currentAccount;
                pa7 pa7Var2 = new pa7(i8, O5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                pa7Var2.m0 = z;
                arrayList.add(pa7Var2);
                if (MediaController.z().H(messageObject)) {
                    MediaController.z().m(false, true, false, false);
                }
                MediaController.z().q0(arrayList, pa7Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !pa7.K4(document5)) {
                    i6 = ((e) kw1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    jg4 jg4Var = new jg4(i6, messageObject, document6, jp8.c(i, messageObject.k));
                    if (jg4Var.g) {
                        hf4.H(i6).g(document6);
                        jg4Var.a();
                        vd2Var.Y();
                        return;
                    } else if (!jg4Var.f) {
                        hf4.H(i6).Z(document6, messageObject, 2, 0);
                        jg4Var.a();
                        vd2Var.Y();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message O52 = kw1.O5(message2);
                        O52.media = messageMedia;
                        O52.attachPath = jp8.c(i, message2);
                        i7 = ((e) kw1Var).currentAccount;
                        pa7 pa7Var3 = new pa7(i7, O52, false, true);
                        if (pa7.y(messageMedia.document)) {
                            PhotoViewer.r0().T1(null, kw1Var, kw1Var.Da);
                            PhotoViewer r0 = PhotoViewer.r0();
                            if (pa7Var3.D != 0) {
                                j = kw1Var.l6;
                                j2 = kw1Var.d7;
                                j3 = kw1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            r0.l1(pa7Var3, kw1Var, j, j2, j3, kw1Var.fb);
                            return;
                        }
                        try {
                            bm.u2(pa7Var3, kw1Var.getParentActivity(), kw1Var.Da, false);
                            return;
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                            kw1Var.F4(pa7Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || pa7.K4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message O53 = kw1.O5(message3);
                    O53.media = messageMedia3;
                    O53.attachPath = jp8.c(-2, message3);
                    i5 = ((e) kw1Var).currentAccount;
                    arrayList3.add(new pa7(i5, O53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || pa7.K4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message O54 = kw1.O5(message3);
                    O54.media = messageMedia2;
                    O54.attachPath = jp8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    O54.message = pollResults2.solution;
                    O54.entities = pollResults2.solution_entities;
                    i4 = ((e) kw1Var).currentAccount;
                    arrayList3.add(new pa7(i4, O54, false, true));
                    arrayList2.add(-3);
                }
                p1c.b(tL_messageMediaPoll.poll, kw1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || pa7.K4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message O55 = kw1.O5(message3);
                        O55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        O55.message = tL_textWithEntities2.text;
                        O55.entities = tL_textWithEntities2.entities;
                        O55.attachPath = jp8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) kw1Var).currentAccount;
                        arrayList3.add(new pa7(i3, O55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.r0().T1(null, kw1Var, kw1Var.Da);
                    PhotoViewer.r0().n1(arrayList3, i10, kw1Var.a(), 0L, 0L, kw1Var.gb);
                }
            }
        }
    }

    @Override
    public final boolean m1(pa7 pa7Var) {
        tu1 tu1Var;
        kw1 kw1Var = this.a;
        if (kw1Var.Fb == 0 || pa7Var.f1() != kw1Var.Fb || pa7.B0(pa7Var.k) != kw1Var.l6 || kw1Var.g4 != 0) {
            if ((pa7.B0(pa7Var.k) == 1271266957 || ((tu1Var = kw1Var.D0) != null && tu1Var.O)) && kw1Var.g4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final qub m2() {
        return this.a.w9;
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
                kw1 kw1Var = this.a;
                TLRPC.User user2 = kw1Var.f;
                if (user2 != null && user2.id == j && kw1Var.g4 == 0 && kw1Var.p1 != null) {
                    i3 = ((e) kw1Var).currentAccount;
                    if (zs0.f0(i3, user.id) != null) {
                        kw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) kw1Var).currentAccount;
                    zs0 f0 = zs0.f0(i, user.id);
                    if (f0 != null) {
                        kw1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = kw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.I3(i4);
                Activity parentActivity = kw1Var.getParentActivity();
                i2 = ((e) kw1Var).classGuid;
                bm.j3(parentActivity, i2);
                kw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void n0(vd2 vd2Var, int i, int i2) {
        pa7 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        kw1 kw1Var = this.a;
        yl5 yl5Var = kw1Var.P1;
        if (yl5Var != null) {
            yl5Var.f(true);
        }
        if (kw1Var.getParentActivity() != null && (messageObject = vd2Var.getMessageObject()) != null && (S0 = messageObject.S0()) != null && S0.country != null) {
            try {
                str = new Locale("", S0.country).getDisplayCountry(kh6.D0().y);
            } catch (Exception e) {
                mf4.g(e, true);
                str = S0.country;
            }
            yl5 yl5Var2 = new yl5(kw1Var.getParentActivity(), 3);
            yl5Var2.q(true);
            yl5Var2.L = Layout.Alignment.ALIGN_NORMAL;
            yl5Var2.d = -1L;
            yl5Var2.U = true;
            yl5Var2.e = true;
            yl5Var2.r(12.0f);
            kw1Var.P1 = yl5Var2;
            yl5Var2.r0 = new hk1(this, yl5Var2, (byte) 23);
            yl5Var2.u(bm.V2(kh6.a0(null, null, 2131750806, str)));
            kw1Var.P1.l(kw1Var.L);
            kw1Var.m1.addView(kw1Var.P1, k1f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            kw1Var.m1.post(new mr1(this, vd2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final boolean n1(vd2 vd2Var, int i) {
        kw1 kw1Var = this.a;
        if (kw1Var.uc != 0 && vd2Var.getMessageObject() != null && kw1Var.uc == vd2Var.getMessageObject().f1() && kw1Var.vc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void n2(vd2 vd2Var) {
        this.a.La(vd2Var);
    }

    @Override
    public final boolean o0(vd2 vd2Var, TLRPC.Chat chat) {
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
        ct1 ct1Var;
        bt1 bt1Var;
        if (!h()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(we2.K(chat, false));
        kw1 kw1Var = this.a;
        if (!isEmpty && kw1Var.e != null && (((ct1Var = kw1Var.d1) == null || ct1Var.getVisibility() != 0) && ((bt1Var = kw1Var.T) == null || bt1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = kw1Var.e;
        if (chat2 != null && ((kw1Var.s4 == 0 || kw1Var.x4) && (!we2.T(chat2) || kw1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = kw1Var.e;
        if (chat3 != null && chat3.id == chat.id && !kw1Var.j8()) {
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
        TLRPC.ChatFull N0 = kw1Var.getMessagesController().N0(chat.id);
        if (N0 == null) {
            i5 = ((e) kw1Var).classGuid;
            ws5 m = ws5.m(njc.t0, 0, chat);
            ws5 m2 = ws5.m(njc.t0, 1, chat);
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
            gd0Var = new gd0(m, m2, null, str, null, null, bitmapDrawable, chat, md0VarArr, new id0(i5, dv7.V, chat));
        } else {
            gd0Var = gd0.a(chat, N0, md0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (hl4.i(gd0Var)) {
            hl4.r().J((ViewGroup) kw1Var.fragmentView, kw1Var.Da, gd0Var, new cf(this, chat, vd2Var, (byte) 16));
            return true;
        }
        wz5 K = wz5.K(kw1Var, vd2Var);
        K.b(2131232276, kh6.M0(2131747452, str2), new gv1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232098;
            i10 = 2131747477;
        } else {
            i9 = 2131232123;
            i10 = 2131747465;
        }
        K.l(i9, kh6.M0(i10, str2), new yo1(this, vd2Var, chat, (byte) 8), i6);
        K.l(2131232232, kh6.M0(2131748344, str2), new gv1(this, chat, (byte) 2), i7);
        K.l(2131232364, kh6.M0(2131753743, str2), new gv1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -bm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void o1(vd2 vd2Var, boolean z) {
        e(vd2Var, z, false, false);
    }

    @Override
    public final void p1(ma7 ma7Var) {
        StaticLayout staticLayout = ma7Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = ma7Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new im2(ma7Var.L, charSequence, false), 0, spannableString.length(), 33);
            bm.g(spannableString);
            m41.b0(this.a).i(kh6.M0(2131751980, null)).j();
        }
    }

    @Override
    public final void q() {
        this.a.Ec();
    }

    @Override
    public final void q0(defpackage.vd2 r26, float r27, float r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv1.q0(vd2, float, float, boolean):void");
    }

    @Override
    public final void r0() {
        vd2 vd2Var;
        pa7 messageObject;
        fn m;
        kw1 kw1Var = this.a;
        if (!kw1Var.A3 && !bna.v0 && kw1Var.A0 != null && kw1Var.getParentActivity() != null && kw1Var.fragmentView != null) {
            yl5 yl5Var = kw1Var.I2;
            if (yl5Var != null) {
                if (yl5Var.W) {
                    return;
                }
            } else {
                int indexOfChild = kw1Var.m1.indexOfChild(kw1Var.U);
                if (indexOfChild != -1) {
                    yl5 x4 = kw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    kw1Var.I2 = x4;
                    x4.d = 10000L;
                    x4.m(kw1Var.getParentActivity().getResources().getDrawable(2131232822).mutate());
                    kw1Var.I2.u(kh6.M0(2131753747, null));
                } else {
                    return;
                }
            }
            int childCount = kw1Var.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = kw1Var.A0.getChildAt(i);
                if ((childAt instanceof vd2) && (messageObject = (vd2Var = (vd2) childAt).getMessageObject()) != null && pa7.L4(messageObject.k) && (m = vd2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !kw1Var.I2.W) {
                    ImageReceiver photoImage = vd2Var.getPhotoImage();
                    float w7 = kw1Var.w7(vd2Var, photoImage.M0);
                    float f = photoImage.O0;
                    View view = (View) vd2Var.getParent();
                    float w72 = kw1Var.w7(vd2Var, -vd2Var.getTop());
                    if (w7 <= bm.M(80.0f)) {
                        continue;
                    } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        kw1Var.fc = vd2Var;
                        yl5 yl5Var2 = kw1Var.I2;
                        yl5Var2.r0 = new so1(kw1Var, (byte) 10);
                        yl5Var2.x(kw1Var.v7(vd2Var, vd2Var.getNoSoundIconCenterX()), w7, true);
                        bna.C(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final boolean s0(defpackage.vd2 r42, org.telegram.tgnet.TLRPC.PollAnswer r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv1.s0(vd2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        kw1 kw1Var = this.a;
        if (!bkc.w(kw1Var.f)) {
            TLRPC.Chat chat = kw1Var.e;
            if (chat != null && !we2.V(chat) && (C0 = kw1Var.getMessagesController().C0(kw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = kw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return kh6.M0(2131743610, null);
            }
        }
        return null;
    }

    @Override
    public final void t1(vd2 vd2Var, int i) {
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
        pa7 messageObject = vd2Var.getMessageObject();
        boolean z2 = false;
        nv1 nv1Var = null;
        nv1 nv1Var2 = null;
        File file = null;
        nv1 nv1Var3 = null;
        nv1 nv1Var4 = null;
        if (i == 19) {
            u11 u11Var = this.a.yc;
            if (u11Var != null) {
                u11Var.a(true);
            }
            kw1 kw1Var = this.a;
            if (vd2Var.getMessageObject() != null) {
                nv1Var2 = new nv1(this, vd2Var, (byte) 2);
            }
            kw1Var.yc = nv1Var2;
            kw1 kw1Var2 = this.a;
            final u11 u11Var2 = kw1Var2.yc;
            final Activity parentActivity = kw1Var2.getParentActivity();
            final iwb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            u11Var2.d();
            u11Var2.b = new co0(atomicBoolean, (byte) 0);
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
            final String b = go0.b(messageObject);
            TLRPC.Chat M02 = xi7.s1(njc.t0).M0(Long.valueOf(-messageObject.a1()));
            if (M02 != null && we2.V(M02)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            wo0.e(messageObject, new glc(atomicBoolean, u11Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final u11 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final iwb g;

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
                        iwb iwbVar = this.g;
                        if (z3) {
                            go0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, iwbVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            go0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, iwbVar);
                        }
                    }
                }
            }, new vn0(atomicBoolean, u11Var2, (byte) 0));
        } else if (i == 21) {
            a.t();
            boolean z3 = o21.a;
            a.q();
            v11.u(this.a.getParentActivity(), o21.g);
        } else if (i == 84) {
            this.a.Ka(vd2Var);
        } else if (i == 80) {
            kw1 kw1Var3 = this.a;
            pn pnVar = wq8.H1;
            if (kw1Var3.getParentActivity() != null) {
                kw1Var3.showDialog(new wq8(kw1Var3.getContext(), kw1Var3.getCurrentAccount(), messageObject, kw1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                c12 c12Var = this.a.c4;
                if (c12Var != null) {
                    String str = webPage2.url;
                    wd4 wd4Var = c12Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(wd4Var.a) || uptimeMillis - wd4Var.b >= 1000) {
                        wd4Var.a = str;
                        wd4Var.b = uptimeMillis;
                        c12Var.a(messageObject, "open_iv", null, null, false);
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
                user2 = xi7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            kw1 kw1Var4 = this.a;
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
                kw1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File i1 = bm.i1();
                    i1.mkdirs();
                    file = new File(i1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                kw1Var4.showDialog(new lf8(kw1Var4, null, user2, null, file, ze8.i(str2, false), str4, str5, kw1Var4.Da));
            } catch (Exception e) {
                mf4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new kw1(j07.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = xi7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    M0 = messageObject.Z1.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = kwb.k(new StringBuilder("+"), user.phone, ze8.g());
                } else {
                    String str6 = pa7.o1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = ze8.g().f(str6);
                    } else {
                        M0 = kh6.M0(2131747498, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new iw2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.r4()) {
                this.a.Y9(messageObject, false, false);
                if (messageObject.T0 != null) {
                    u11 u11Var3 = this.a.yc;
                    if (u11Var3 != null) {
                        u11Var3.a(true);
                    }
                    kw1 kw1Var5 = this.a;
                    if (vd2Var.getMessageObject() != null) {
                        nv1Var3 = new nv1(this, vd2Var, (byte) 4);
                    }
                    kw1Var5.yc = nv1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    kw1 kw1Var6 = this.a;
                    v11.t(parentActivity2, parse, true, false, false, kw1Var6.yc, null, false, kw1Var6.getMessagesController().n4.L2.f, false, false);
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
                            storyItem.dialogId = gi3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, zeb.a(this.a.A0));
                            return;
                        }
                    }
                }
                if (!this.a.ta(webPage3.url, vd2Var, null, messageObject.f1(), 2)) {
                    u11 u11Var4 = this.a.yc;
                    if (u11Var4 != null) {
                        u11Var4.a(true);
                    }
                    kw1 kw1Var7 = this.a;
                    if (vd2Var.getMessageObject() != null) {
                        nv1Var4 = new nv1(this, vd2Var, (byte) 5);
                    }
                    kw1Var7.yc = nv1Var4;
                    v11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.yc, null, false, true, false, false);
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
                u11 u11Var5 = this.a.yc;
                if (u11Var5 != null) {
                    u11Var5.a(true);
                }
                kw1 kw1Var8 = this.a;
                if (vd2Var.getMessageObject() != null) {
                    nv1Var = new nv1(this, vd2Var, (byte) 3);
                }
                kw1Var8.yc = nv1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (dy6.d0(i2).q0(group) == null) {
                        this.a.yc.d();
                        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.yc.b = new be(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new ca1((byte) 1, this, z2)), (byte) 22);
                        return;
                    }
                }
                v11.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.yc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final void u(vd2 vd2Var, float f, float f2) {
        kw1 kw1Var = this.a;
        kw1Var.Y5(vd2Var, false, false, f, f2, true, false, false);
        kw1Var.A0.getClass();
        kw1Var.Gc(RecyclerView.S(vd2Var));
    }

    @Override
    public final void u0(vd2 vd2Var, long j) {
        Bundle k = j07.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, vd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new kw1(k));
        }
    }

    @Override
    public final void u1(vd2 vd2Var, boolean z, boolean z2) {
        e(vd2Var, z, false, z2);
    }

    @Override
    public final void v1(pa7 pa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            kw1 kw1Var = this.a;
            wx3.D0(kw1Var, pa7Var, kw1Var.fb, str2, str3, str4, str, i, i2, -1, kw1Var.X7());
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override
    public final boolean w0(vd2 vd2Var) {
        int i;
        pa7 messageObject;
        TLRPC.Message message;
        if (vd2Var != null) {
            kw1 kw1Var = this.a;
            if (kw1Var.getParentActivity() != null) {
                i = ((e) kw1Var).currentAccount;
                if (xi7.s1(i).E4() && (messageObject = vd2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.L2 || message.translatedRichMessage == null) {
                        return messageObject.u(kw1Var.e);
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
    public final void w1(vd2 vd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        qv1 qv1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && v11.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        kw1 kw1Var = this.a;
        c12 c12Var = kw1Var.c4;
        if (c12Var != null) {
            c12Var.b(vd2Var.getMessageObject(), str);
        }
        u11 u11Var = kw1Var.yc;
        if (u11Var != null) {
            u11Var.a(true);
        }
        if (vd2Var.getMessageObject() == null) {
            qv1Var = null;
        } else {
            qv1Var = new qv1(this, vd2Var);
        }
        kw1Var.yc = qv1Var;
        if (!z2 && !v11.g(parse, false, null)) {
            dk.o0(kw1Var, str, true, true, true, !z2, kw1Var.yc, webPage, kw1Var.Da);
        } else {
            v11.t(kw1Var.getParentActivity(), parse, true, true, false, kw1Var.yc, null, false, true, false, false);
        }
    }

    @Override
    public final void x1(vd2 vd2Var) {
        pa7 messageObject = vd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final void y(vd2 vd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        ni7 ni7Var;
        Integer num;
        ws5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        kw1 kw1Var = this.a;
        if (isEmpty) {
            i = ((e) kw1Var).currentAccount;
            lt8 lt8Var = new lt8(kw1Var, i, user, null, null, kw1Var.Da);
            vd2Var.getLocationOnScreen(new int[2]);
            lt8Var.m2 = vd2Var.getNameStatusX();
            lt8Var.n2 = vd2Var.getNameStatusY();
            lt8Var.q2 = vd2Var.getScaleX();
            lt8Var.o2 = vd2Var.getLeft();
            lt8Var.p2 = vd2Var.getTop();
            lt8Var.r2 = vd2Var;
            int f = bkc.f(user);
            if (f >= 7) {
                i2 = ((e) kw1Var).currentAccount;
                oi7 oi7Var = xi7.s1(i2).H3;
                if (oi7Var != null) {
                    ni7Var = oi7Var.d(f);
                } else {
                    ni7Var = null;
                }
                if (ni7Var != null) {
                    num = Integer.valueOf(ni7Var.f());
                } else {
                    num = null;
                }
                lt8Var.l2 = num;
            } else {
                lt8Var.l2 = Integer.valueOf(kw1Var.getThemedColor(nwb.r8[f]));
            }
            om omVar = vd2Var.Fa;
            if (omVar != null && (omVar.f[0] instanceof qm)) {
                lt8Var.q2 *= 0.95f;
                if (document != null) {
                    lf0 lf0Var = new lf0(kw1Var.getParentActivity());
                    tob d = vr3.d(document.thumbs, nwb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = hf4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = ws5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && pa7.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = ws5.b(document);
                        str2 = "160_160";
                    }
                    ws5 ws5Var = b;
                    String str3 = str2;
                    lf0Var.setLayerNum(7);
                    lf0Var.setRoundRadius(bm.M(4.0f));
                    lf0Var.k(ws5Var, str3, ws5.c(x, document), "140_140", d, document);
                    if (pa7.C4(document)) {
                        Integer num2 = lt8Var.l2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = kw1Var.getThemedColor(nwb.v6);
                        }
                        lf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        lt8Var.t2 = pa7.j1(document);
                    } else {
                        lt8Var.t2 = pa7.j1(document);
                    }
                    lt8Var.s2 = lf0Var;
                    lt8Var.v2 = true;
                }
            }
            kw1Var.showDialog(lt8Var);
            return;
        }
        v11.u(kw1Var.getParentActivity(), "https://" + kw1Var.getMessagesController().P2 + "/nft/" + str);
    }

    @Override
    public final boolean y0(long j) {
        TLRPC.ChatFull N0;
        kw1 kw1Var = this.a;
        TLRPC.Chat chat = kw1Var.e;
        if (chat == null || we2.V(chat)) {
            return false;
        }
        xi7 messagesController = kw1Var.getMessagesController();
        long j2 = kw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        wn6 wn6Var = (wn6) messagesController.s1.f(j2);
        if (wn6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) wn6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final boolean y1() {
        kw1 kw1Var = this.a;
        if (kw1Var.m1.getKeyboardHeight() + kw1Var.Na >= bm.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void z(vd2 vd2Var) {
        pa7 messageObject;
        if (vd2Var != null && (messageObject = vd2Var.getMessageObject()) != null && messageObject.k != null) {
            int f1 = messageObject.f1();
            kw1 kw1Var = this.a;
            if (kw1Var.uc != f1 || kw1Var.vc != 7) {
                TLRPC.InputPeer j1 = kw1Var.getMessagesController().j1(pa7.B0(messageObject.k));
                TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
                getrichmessage.peer = j1;
                getrichmessage.id = f1;
                u11 u11Var = kw1Var.yc;
                if (u11Var != null) {
                    u11Var.a(true);
                    kw1Var.yc = null;
                }
                pr1 pr1Var = new pr1(kw1Var, f1, vd2Var, (byte) 2);
                pr1Var.b = new hk1(kw1Var, r3, (byte) 15);
                kw1Var.yc = pr1Var;
                pr1Var.d();
                int[] iArr = {kw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new tc((byte) 0), new bo1(kw1Var, pr1Var, iArr, vd2Var, messageObject, (byte) 2))};
            }
        }
    }
}
