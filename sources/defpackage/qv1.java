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
public final class qv1 implements kd2 {
    public final gw1 a;

    public qv1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override
    public final void A(qd2 qd2Var) {
        k97 messageObject;
        if (qd2Var != null && (messageObject = qd2Var.getMessageObject()) != null && messageObject.k != null) {
            int f1 = messageObject.f1();
            gw1 gw1Var = this.a;
            if (gw1Var.uc != f1 || gw1Var.vc != 7) {
                TLRPC.InputPeer j1 = gw1Var.getMessagesController().j1(k97.B0(messageObject.k));
                TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
                getrichmessage.peer = j1;
                getrichmessage.id = f1;
                p11 p11Var = gw1Var.yc;
                if (p11Var != null) {
                    p11Var.a(true);
                    gw1Var.yc = null;
                }
                kr1 kr1Var = new kr1(gw1Var, f1, qd2Var, (byte) 2);
                kr1Var.b = new qk1(gw1Var, r3, (byte) 14);
                gw1Var.yc = kr1Var;
                kr1Var.d();
                int[] iArr = {gw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new sc((byte) 0), new wn1(gw1Var, kr1Var, iArr, qd2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = lr0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            gw1 gw1Var = this.a;
            if (b == 1) {
                long n = ai3.n(message.from_id);
                y0 y0Var = new y0(this, message, (byte) 28);
                Pattern pattern = xj.a;
                Activity parentActivity = gw1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = fg6.M0(2131743982, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = ul.U2(fg6.a0(null, null, 2131743981, qh7.s1(uic.t0).A1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                qwb.X(editText, svb.G6, null);
                editText.setHint(fg6.M0(2131743980, null));
                qwb.D(editText, svb.H6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(svb.T(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new oj(parentActivity)});
                if (fg6.a0) {
                    i3 = ul.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = ul.M(8.0f);
                if (fg6.a0) {
                    M = 0;
                } else {
                    M = ul.M(24.0f);
                }
                editText.setPadding(i3, M2, M, ul.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(fg6.M0(2131751562, null), new o(y0Var, editText, (byte) 4));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                wdVar.O = new lf(editText, (byte) 0);
                frameLayout.addView(editText, n0f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                ul.f3(new c1(editText, (byte) 11), 100L);
                gw1Var.showDialog(wdVar);
                TextView textView = (TextView) wdVar.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) gw1Var).currentAccount;
                    boolean A = se2.A(i, gw1Var.e, 24);
                    if (A) {
                        i2 = ((e) gw1Var).currentAccount;
                        se2.A(i2, gw1Var.e, 5);
                    }
                    zg zgVar = new zg(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    gw1Var.s5(zgVar, ck.m(starsAmount), !A);
                }
            } else if (b == 3) {
                gw1Var.Y5(qd2Var, true, false, qd2Var.getLastTouchX(), qd2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                gw1Var.g2.k(messageObject.Z1(), true);
            }
        }
    }

    @Override
    public final void B0(defpackage.qd2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.B0(qd2):void");
    }

    @Override
    public final void B1() {
        nvb nvbVar;
        gw1 gw1Var = this.a;
        if (gw1Var.m1 != null && gw1Var.getParentActivity() != null) {
            Context context = gw1Var.m1.getContext();
            nvbVar = ((e) gw1Var).resourceProvider;
            gi5.U0(context, gw1Var, nvbVar, null);
        }
    }

    @Override
    public final boolean C1(um umVar) {
        TLRPC.InputStickerSet j1;
        int i;
        gw1 gw1Var = this.a;
        if (!gw1Var.getMessagesController().N3() && umVar != null && !umVar.standard) {
            long documentId = umVar.getDocumentId();
            TLRPC.Document document = umVar.document;
            if (document == null) {
                i = ((e) gw1Var).currentAccount;
                document = jm.e(i, documentId);
            }
            if (document != null && (j1 = k97.j1(document)) != null) {
                yw6.d0(uic.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                t04 t04Var = new t04(gw1Var, gw1Var.getParentActivity(), gw1Var.Da, arrayList);
                l04 l04Var = t04Var.l1;
                l04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(l04Var);
                l04Var.w = imageReceiver;
                if (l04Var.d) {
                    imageReceiver.I();
                }
                l04Var.x = true;
                l04Var.y.e(true, 1.0f);
                l04Var.w.Z(sr5.b(document), "140_140", sr5.c(df4.x(document.thumbs, 90, false, null, false), document), "140_140", sr3.d(document.thumbs, svb.m6, 0.2f, true), 0L, null, null, 0);
                l04Var.w.m0(7);
                ImageReceiver imageReceiver2 = l04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = l04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(l04Var);
                boolean X7 = gw1Var.X7();
                t04Var.g0 = X7;
                t04Var.h = X7;
                gw1Var.showDialog(t04Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean E(defpackage.qd2 r33, org.telegram.tgnet.TLRPC.TodoItem r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.E(qd2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
        fp5 fp5Var;
        int i;
        long j;
        int i2;
        fp5 fp5Var2;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() != null && tLObject != null) {
            fp5Var = ((e) gw1Var).parentLayout;
            if (fp5Var != null) {
                fp5Var2 = ((e) gw1Var).parentLayout;
                if (((ActionBarLayout) fp5Var2).w()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232591, 2, gw1Var.getResourceProvider(), gw1Var.getParentActivity());
                qwb.h(svb.G8, gw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                c8 c8Var = new c8(gw1Var.getParentActivity(), false, false);
                c8Var.k(fg6.M0(2131747486, null), 2131232096, null);
                c8Var.setMinimumWidth(160);
                c8Var.setOnClickListener(new x91(this, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(gw1Var.getParentActivity(), false, false);
                c8Var2.k(fg6.M0(2131746337, null), 2131232052, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, qd2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                gw1 gw1Var2 = new gw1(bundle);
                gw1Var2.ia = true;
                gw1Var.presentFragmentAsPreviewWithMenu(gw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                gw1Var.p5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (se2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) gw1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) gw1Var).currentAccount;
                nd4 nd4Var = new nd4(j2, j, 0, "open_channel", null, "channel_rec", null, kd4.g(i2), Utilities.b.nextLong());
                String i3 = kd4.i(i);
                if (i3 != null) {
                    kd4.e.postRunnable(new dd4(i3, nd4Var, (byte) 0));
                }
            }
            gw1Var.presentFragment(new gw1(bundle));
        }
    }

    @Override
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (qd2Var != null && document != null) {
            gw1 gw1Var = this.a;
            if (gw1Var.getParentLayout() != null && V1(qd2Var)) {
                boolean K3 = k97.K3(document);
                qd2Var.setScrimBlockBounds(rectF);
                sy5 K = sy5.K(gw1Var, qd2Var);
                if (K3) {
                    i = 2131745584;
                } else {
                    i = 2131745604;
                }
                K.b(2131232122, fg6.M0(i, null), new to1(this, qd2Var, document, (byte) 6), false);
                K.p = new bv1(qd2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final boolean F0(qd2 qd2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean m3 = k97.m3(qd2Var.getMessageObject().k);
        gw1 gw1Var = this.a;
        if (m3) {
            TLRPC.Message message = qd2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = ai3.n(peer2);
            h41 b0 = h41.b0(gw1Var);
            i2 = ((e) gw1Var).currentAccount;
            b0.Q(2131624116, 36, ul.U2(fg6.a0(null, null, 2131743682, ai3.k(i2, n)))).k(true);
            return false;
        } else if (!qd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = qd2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = ai3.n(peer);
            h41 b02 = h41.b0(gw1Var);
            i = ((e) gw1Var).currentAccount;
            b02.Q(2131624116, 36, ul.U2(fg6.a0(null, null, 2131743683, ai3.k(i, n2)))).k(true);
            return false;
        } else if (!gw1Var.getUserConfig().p()) {
            h41.b0(gw1Var).Q(2131624214, 36, ul.P2(fg6.M0(2131743659, null), -1, 2, new zu1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = se2.M(gw1Var.e, gw1Var.s8, true);
            final vea sendMessagesHelper = gw1Var.getSendMessagesHelper();
            final k97 messageObject = qd2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(k97.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
            tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
            tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(k97.B0(messageObject.k));
            if (z) {
                tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    vea veaVar = vea.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final gk7 messagesStorage = veaVar.getMessagesStorage();
                        k97 k97Var = messageObject;
                        final long B0 = k97.B0(k97Var.k);
                        final int f1 = k97Var.f1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        ar3 ar3Var = messagesStorage.a;
                        final long j = M;
                        ar3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.lj7.run():void");
                            }
                        });
                        veaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    }
                    ul.e3(new y84(veaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void F1(qd2 qd2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = qd2Var.getCurrentUser();
        gw1 gw1Var = this.a;
        if (ul.E1(gw1Var.getParentActivity()) && (chat = gw1Var.e) != null && currentUser != null && !se2.V(chat)) {
            qh7 messagesController = gw1Var.getMessagesController();
            long j = gw1Var.e.id;
            long j2 = currentUser.id;
            qm6 qm6Var = (qm6) messagesController.s1.f(j);
            if (qm6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) qm6Var.f(j2);
            d(qd2Var, chatParticipant);
        }
    }

    @Override
    public final void G(qd2 qd2Var) {
        k97 messageObject = qd2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.h6(true);
        gw1 gw1Var = this.a;
        gw1Var.getMessagesStorage().a2(k97.B0(messageObject.k), messageObject.k);
        gw1Var.getMessagesController().l4.h(messageObject, true, false);
        e(qd2Var, true, false, true);
    }

    @Override
    public final void H(defpackage.qd2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.H(qd2, int, float, float, boolean):void");
    }

    @Override
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        gw1 gw1Var = this.a;
        if (!gw1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (gw1Var.getParentActivity() != null) {
                if (gw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    ts1 ts1Var = gw1Var.a0;
                    k97 messageObject = qd2Var.getMessageObject();
                    k97 messageObject2 = qd2Var.getMessageObject();
                    jr1 jr1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    p11 p11Var = gw1Var.yc;
                    if (p11Var != null) {
                        p11Var.a(true);
                        gw1Var.yc = null;
                    }
                    if (str != null && qd2Var.getMessageObject() != null) {
                        jr1Var = new jr1(gw1Var, qd2Var.getMessageObject().f1(), str, qd2Var, (byte) 1);
                        gw1Var.yc = jr1Var;
                    } else {
                        gw1Var.yc = null;
                    }
                    ts1Var.u0(keyboardButtonProto, messageObject, messageObject2, jr1Var);
                }
            }
        }
    }

    @Override
    public final void H1(qd2 qd2Var) {
        k97 messageObject = qd2Var.getMessageObject();
        gw1 gw1Var = this.a;
        gw1Var.v5 = messageObject;
        gw1Var.C7();
    }

    @Override
    public final xk8 I1() {
        return this.a.Va;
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
    public final void J0(qd2 qd2Var) {
        int i;
        int i2;
        fs1 fs1Var;
        k97 primaryMessageObject = qd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            gw1 gw1Var = this.a;
            cs1 cs1Var = gw1Var.A0;
            if (cs1Var != null && (fs1Var = gw1Var.C0) != null && fs1Var.y < 0) {
                for (int childCount = cs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = gw1Var.A0.getChildAt(childCount);
                    gw1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (childAt instanceof qd2) {
                            if (((qd2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = gw1Var.h7(childAt);
                                break;
                            }
                        } else if (childAt instanceof km1) {
                            i2 = gw1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            gw1Var.bd(primaryMessageObject, false);
            uk5 uk5Var = gw1Var.P1;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            if (i >= 0 && qd2Var.getCurrentMessagesGroup() == null) {
                gw1Var.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final void J1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new em2(str2, str, false), 0, spannableString.length(), 33);
        ul.g(spannableString);
        h41.b0(this.a).i(fg6.M0(2131751980, null)).j();
    }

    @Override
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
        y02 y02Var;
        String str;
        gw1 gw1Var = this.a;
        if (!z && (y02Var = gw1Var.c4) != null) {
            k97 messageObject = qd2Var.getMessageObject();
            if (characterStyle instanceof fgc) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof rr4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            y02Var.b(messageObject, str);
        }
        gw1Var.m6(characterStyle, z, qd2Var.getMessageObject(), qd2Var);
    }

    @Override
    public final boolean K1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.K1(long):boolean");
    }

    @Override
    public final boolean L() {
        gw1 gw1Var = this.a;
        if (!ijc.B(gw1Var.f) && !ijc.D(gw1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
        TLRPC.Message message;
        if (qd2Var == null) {
            ga8Var.run();
            return;
        }
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.o4() || messageObject.Z2()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        ga8Var.run();
    }

    @Override
    public final int M() {
        return this.a.g4;
    }

    @Override
    public final void M0(qd2 qd2Var, float f, float f2) {
        this.a.Y5(qd2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void M1(qd2 qd2Var) {
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.Z5();
            messageObject.M1 = true;
            qd2Var.I1();
            qd2Var.requestLayout();
            this.a.D0.M(messageObject, false, false);
        }
    }

    @Override
    public final void N(qd2 qd2Var) {
        k97 primaryMessageObject = qd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.bd(primaryMessageObject, false);
    }

    @Override
    public final String N0(qd2 qd2Var) {
        gw1 gw1Var;
        int i;
        if (qd2Var.getMessageObject() != null && (i = (gw1Var = this.a).uc) != 0 && i == qd2Var.getMessageObject().f1() && gw1Var.vc == 3) {
            return gw1Var.xc;
        }
        return null;
    }

    @Override
    public final int O(qd2 qd2Var) {
        rn8 rn8Var;
        gw1 gw1Var = this.a;
        if (gw1Var.Bd.f && (rn8Var = gw1Var.Kd) != null && rn8Var.n == qd2Var && rn8Var.a.getWidth() > 0) {
            return gw1Var.Kd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final void O0(qd2 qd2Var) {
        float f;
        if (qd2Var.getMessageObject().z3()) {
            S0();
            return;
        }
        gw1 gw1Var = this.a;
        if (!gw1Var.A3 && gw1Var.A0 != null && gw1Var.getParentActivity() != null && gw1Var.fragmentView != null) {
            if (gw1Var.J2 == null) {
                int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
                if (indexOfChild != -1) {
                    uk5 x4 = gw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    gw1Var.J2 = x4;
                    x4.u(fg6.M0(2131749076, null));
                } else {
                    return;
                }
            }
            k97 messageObject = qd2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = qd2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (qd2Var.getMeasuredHeight() - Math.max(0, qd2Var.getBottom() - ((View) qd2Var.getParent()).getMeasuredHeight())) - ul.M(50.0f);
                } else {
                    float M = ul.M(22.0f);
                    if (!messageObject.P3() && qd2Var.y9 && qd2Var.j9 != null) {
                        f = ul.M(20.0f) + M;
                    } else {
                        f = M;
                    }
                }
                if (gw1Var.w7(qd2Var, f) > ul.M(80.0f)) {
                    gw1Var.J2.x(gw1Var.v7(qd2Var, qd2Var.getForwardNameCenterX()), gw1Var.w7(qd2Var, f) - ul.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void P(qd2 qd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        gw1 gw1Var = this.a;
        if (gw1Var.getParentActivity() != null) {
            if (gw1Var.wa == null) {
                l89 l89Var = new l89(gw1Var.getParentActivity());
                gw1Var.wa = l89Var;
                gw1Var.m1.addView(l89Var, n0f.e(-1, -1, 48));
            }
            l89 l89Var2 = gw1Var.wa;
            HashMap hashMap = l89Var2.a;
            ArrayList arrayList = l89Var2.c;
            arrayList.clear();
            int i = l89Var2.d;
            uic h = uic.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = yw6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && qh7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = qh7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !ai3.B(j3)) {
                        if (ai3.D(dialog.id)) {
                            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !ijc.v(X1) && !ijc.z(X1) && !ijc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !se2.r0(M0) && ((!M0.gigagroup || se2.N(M0)) && (!se2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = l89.b(qd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && ai3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                k89 k89Var = new k89(l89Var2, qd2Var, arrayList5, new zy8(l89Var2, b, (byte) 20));
                k89Var.setBounds(0, 0, l89Var2.getMeasuredWidth(), l89Var2.getMeasuredHeight());
                k89Var.setCallback(l89Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, k89Var);
                }
            }
        }
    }

    @Override
    public final boolean Q1(k97 k97Var) {
        return !this.a.s.containsKey(k97Var);
    }

    @Override
    public final pw1 R() {
        return this.a.Oc;
    }

    @Override
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        k97 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (qd2Var != null && pageBlock != null) {
            gw1 gw1Var = this.a;
            if (gw1Var.getParentActivity() != null && (messageObject = qd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    cr9 cr9Var = (cr9) arrayList2.get(i);
                    if (cr9Var instanceof pr9) {
                        arrayList.add(((pr9) cr9Var).t0);
                    } else if (cr9Var instanceof bs9) {
                        arrayList.add(((bs9) cr9Var).t0);
                    } else if (cr9Var instanceof hr9) {
                        ArrayList arrayList3 = ((hr9) cr9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((wq9) obj).b);
                        }
                    } else if (cr9Var instanceof tr9) {
                        ArrayList arrayList4 = ((tr9) cr9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((wq9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, gw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new xu1(gw1Var, arrayList), null, 0L, 0L, 0L, true, new wu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final void S(k97 k97Var) {
        this.a.s.put(k97Var, Boolean.TRUE);
    }

    @Override
    public final void S0() {
        gw1 gw1Var = this.a;
        gw1Var.i6();
        UndoView undoView = gw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, gw1Var.l6, null);
    }

    @Override
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        k97 messageObject;
        if (chat == null) {
            return;
        }
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        if (!aVar.C() && !gw1Var.b8()) {
            if (!z && chat.signature_profiles && (messageObject = qd2Var.getMessageObject()) != null && k97.B0(messageObject.k) != 1271266957) {
                gw1Var.Ea(ai3.n(messageObject.k.from_id));
                return;
            } else {
                i(qd2Var, chat, i, z);
                return;
            }
        }
        gw1Var.Ra(qd2Var, f, f2, true);
    }

    @Override
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        kr1 kr1Var;
        int i;
        ej7 ej7Var;
        k97 messageObject = qd2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            gw1 gw1Var = this.a;
            p11 p11Var = gw1Var.yc;
            if (p11Var != null) {
                p11Var.a(true);
                gw1Var.yc = null;
            }
            if (qd2Var.getMessageObject() == null) {
                gw1Var.yc = null;
                kr1Var = null;
            } else {
                kr1Var = new kr1(gw1Var, qd2Var.getMessageObject().f1(), qd2Var, (byte) 1);
                gw1Var.yc = kr1Var;
            }
            i = ((e) this.a).currentAccount;
            x4b v = x4b.v(i, false);
            Objects.requireNonNull(kr1Var);
            hp1 hp1Var = new hp1(kr1Var, (byte) 10);
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            nvb F = x4b.F();
            if (messageObject != null && context != null) {
                long B0 = k97.B0(messageObject.k);
                int f1 = messageObject.f1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = qh7.s1(v.a).j1(B0);
                tL_inputInvoiceMessage.msg_id = f1;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                JSONObject u = ay0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                ej7Var = new ej7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new ev0(v, messageObject, tL_inputInvoiceMessage, hp1Var, (byte) 23)), (byte) 23);
            } else {
                ej7Var = null;
            }
            if (ej7Var != null) {
                kr1Var.b = ej7Var;
                kr1Var.d();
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
                    TLRPC.TL_message O5 = gw1.O5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        O5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        O5.attachPath = message.attachPath;
                    }
                    O5.media = tL_messageExtendedMedia.media;
                    O5.noforwards = true;
                    arrayList.add(new k97(messageObject.K1, O5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer r0 = PhotoViewer.r0();
                gw1 gw1Var2 = this.a;
                r0.T1(null, gw1Var2, gw1Var2.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
            }
        }
    }

    @Override
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        gw1 gw1Var = this.a;
        gw1Var.getSendMessagesHelper().m0(true, qd2Var.getMessageObject(), keyboardInlineButton, null, null, gw1Var);
    }

    @Override
    public final boolean U1(qd2 qd2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        bd0 b;
        int i2;
        xs1 xs1Var;
        ws1 ws1Var;
        if (!h()) {
            return false;
        }
        gw1 gw1Var = this.a;
        if (gw1Var.e != null && (((xs1Var = gw1Var.d1) == null || xs1Var.getVisibility() != 0) && ((ws1Var = gw1Var.T) == null || ws1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = gw1Var.e;
        if (chat != null && ((gw1Var.s4 == 0 || gw1Var.x4) && (!se2.T(chat) || gw1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        hd0[] hd0VarArr = new hd0[r2 + 2 + r4];
        hd0VarArr[0] = hd0.d;
        hd0VarArr[1] = hd0.h;
        if (r2 != 0) {
            hd0VarArr[2] = hd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            hd0VarArr[c] = hd0.r;
        }
        TLRPC.UserFull Y1 = gw1Var.getMessagesController().Y1(user.id);
        if (Y1 == null) {
            i = ((e) gw1Var).classGuid;
            b = bd0.b(user, i, hd0VarArr);
        } else {
            b = bd0.c(user, Y1, hd0VarArr);
            if (!dl4.i(b)) {
                i2 = ((e) gw1Var).classGuid;
                b = bd0.b(user, i2, hd0VarArr);
            }
        }
        if (dl4.i(b)) {
            dl4.t().J((ViewGroup) gw1Var.fragmentView, gw1Var.Da, b, new we(this, qd2Var, user, (byte) 15));
            return true;
        }
        sy5 K = sy5.K(gw1Var, qd2Var);
        K.b(2131232274, fg6.M0(2131747461, null), new Runnable(this) {
            public final qv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b2) {
                    case 0:
                        qv1Var.n(user2, false);
                        return;
                    case 1:
                        qv1Var.c(user2);
                        return;
                    default:
                        qv1Var.a.Ca(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232121, fg6.M0(2131745274, null), new to1(this, qd2Var, user, (byte) 7), false);
        K.l(2131232230, fg6.M0(2131748353, null), new Runnable(this) {
            public final qv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b2) {
                    case 0:
                        qv1Var.n(user2, false);
                        return;
                    case 1:
                        qv1Var.c(user2);
                        return;
                    default:
                        qv1Var.a.Ca(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232362, fg6.M0(2131753743, null), new Runnable(this) {
            public final qv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                qv1 qv1Var = this.b;
                switch (b2) {
                    case 0:
                        qv1Var.n(user2, false);
                        return;
                    case 1:
                        qv1Var.c(user2);
                        return;
                    default:
                        qv1Var.a.Ca(user2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -ul.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void V(qd2 qd2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        boolean z = true;
        if (!aVar.C() && !gw1Var.b8()) {
            if (qd2Var != null && qd2Var.getMessageObject() != null && qd2Var.getMessageObject().r4()) {
                t1(qd2Var, 10);
                return;
            }
            if (!se2.c0(gw1Var.e) && !gw1Var.j8()) {
                z = false;
            }
            n(user, z);
            return;
        }
        gw1Var.Ra(qd2Var, f, f2, true);
    }

    @Override
    public final boolean V1(qd2 qd2Var) {
        k97 messageObject;
        if (qd2Var == null) {
            messageObject = null;
        } else {
            messageObject = qd2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            gw1 gw1Var = this.a;
            if (gw1Var.g4 != 1 && !gw1Var.Z7() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W0(qd2 qd2Var) {
        gw1 gw1Var = this.a;
        if (!gw1Var.getMessagesController().h5()) {
            wd wdVar = new wd(3, null, gw1Var.getParentActivity());
            wdVar.t(200L);
            gw1Var.getMessagesController().R0(new yt(this, wdVar, qd2Var, (byte) 10));
            return;
        }
        if (qd2Var.getMessageObject() != null) {
            qd2Var.getMessageObject().t2 = Boolean.FALSE;
        }
        qd2Var.I3();
    }

    @Override
    public final void X(int i) {
        CharSequence P2;
        int i2;
        SpannableStringBuilder U2;
        int i3;
        gw1 gw1Var = this.a;
        try {
            if (i == 0) {
                gw1Var.t5();
                rt1 rt1Var = gw1Var.O3;
                if (rt1Var != null) {
                    rt1Var.l(0L, 84, null, new zu1(this, (byte) 1));
                    gw1Var.O3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = fg6.x(gw1Var.getMessagesController().K3, true);
                if (gw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) gw1Var).currentAccount;
                    U2 = ul.U2(fg6.G(mac.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) gw1Var).currentAccount;
                    U2 = ul.U2(fg6.G(mac.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                h41.b0(gw1Var).G(2131624298, 6, U2).k(true);
                gw1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = fg6.x(gw1Var.getMessagesController().K3, true);
                h41 b0 = h41.b0(gw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) ul.U2(fg6.G(gw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    P2 = ul.P2(fg6.M0(2131743565, null), -1, 0, new zu1(this, (byte) 2), null);
                } else if (gw1Var.getMessagesController().K3 <= 0) {
                    P2 = "";
                } else {
                    P2 = ul.P2(fg6.a0(null, null, 2131743564, x2), -1, 0, new zu1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(P2);
                b0.getClass();
                g31 g31Var = new g31(b0.X(), b0.c);
                g31Var.g(2131624298, 36, 36, new String[0]);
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
                g31Var.b.setText(append2);
                g31Var.b.setSingleLine(false);
                g31Var.b.setMaxLines(6);
                b0.b(g31Var, 7000).k(true);
                by0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(qd2Var, reactionCount, z, f, f2);
    }

    @Override
    public final boolean Y() {
        if (this.a.g4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final CharacterStyle Z(qd2 qd2Var) {
        gw1 gw1Var;
        int i;
        if (qd2Var.getMessageObject() != null && (i = (gw1Var = this.a).uc) != 0 && i == qd2Var.getMessageObject().f1() && gw1Var.vc == 1) {
            return gw1Var.wc;
        }
        return null;
    }

    @Override
    public final void Z1(qd2 qd2Var, float f, float f2) {
        k97 messageObject = qd2Var.getMessageObject();
        int i = messageObject.D;
        gw1 gw1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(gw1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(ai3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
                wd wdVar = new wd(3, null, gw1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = gw1Var.getMessagesController().n4.H3.f();
                wdVar.setOnCancelListener(new ku0(this, gw1Var.getConnectionsManager().sendRequest(getgroupcall, new lo0(this, wdVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                wdVar.t(600L);
                return;
            }
            TLRPC.User user = gw1Var.f;
            if (user != null) {
                boolean J4 = messageObject.J4();
                TLRPC.UserFull userFull = gw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                xsc.m(user, J4, i2, gw1Var.getParentActivity(), gw1Var.getMessagesController().Y1(gw1Var.f.id), gw1Var.getAccountInstance());
                return;
            }
            return;
        }
        gw1Var.Y5(qd2Var, true, false, f, f2, messageObject.J3(), false, false);
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        gw1 gw1Var = this.a;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null) {
            CharSequence fieldText = ts1Var.getFieldText();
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
            String K = se2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                gw1Var.a0.setFieldText(spannableStringBuilder);
                ul.f3(new zu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final void a1(qd2 qd2Var) {
        k97 k97Var;
        long j;
        int i;
        ArrayList arrayList;
        pg2 pg2Var;
        f97 f97Var;
        int i2;
        gw1 gw1Var = this.a;
        l89 l89Var = gw1Var.wa;
        if (l89Var != null) {
            HashMap hashMap = l89Var.a;
            k89 k89Var = (k89) hashMap.get(l89.b(qd2Var));
            z31 z31Var = null;
            if (k89Var != null) {
                k97Var = k89Var.F;
            } else {
                k97Var = null;
            }
            k89 k89Var2 = (k89) gw1Var.wa.a.get(l89.b(qd2Var));
            if (k89Var2 != null && (i2 = k89Var2.S) != -1) {
                j = k89Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (k97Var != null && j != 0) {
                Activity parentActivity = gw1Var.getParentActivity();
                i = ((e) gw1Var).currentAccount;
                boolean z = false;
                if (!xj.h(parentActivity, i, j, false)) {
                    if (k97Var.d1() != 0 && (f97Var = (f97) gw1Var.P6.f(k97Var.d1())) != null) {
                        arrayList = f97Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = xg4.t(k97Var);
                    }
                    if (j == uic.h(uic.t0).n) {
                        z = true;
                    }
                    long j2 = j;
                    pg2 pg2Var2 = new pg2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        pg2Var2.run();
                        pg2Var = null;
                    } else {
                        pg2Var = pg2Var2;
                    }
                    z31Var = h41.v(gw1Var.getParentActivity(), gw1Var, null, 1, j2, 1, gw1Var.getThemedColor(svb.uj), gw1Var.getThemedColor(svb.wj), 5000, false, pg2Var);
                    z31Var.k = true;
                    z31Var.k(z31Var.e instanceof k31);
                }
            }
            k89 k89Var3 = (k89) hashMap.get(l89.b(qd2Var));
            if (k89Var3 != null) {
                if (z31Var == null) {
                    k89Var3.S = -1;
                    k89Var3.d();
                    return;
                }
                d31 d31Var = z31Var.e;
                if (!(d31Var instanceof g31)) {
                    k89Var3.d();
                    return;
                }
                g31 g31Var = (g31) d31Var;
                k89Var3.X = g31Var;
                g31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = k89Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(k89Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        gw1 gw1Var = this.a;
        aVar = ((e) gw1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) gw1Var).actionBar;
            if (!aVar2.C() && !gw1Var.b8()) {
                z = ((e) gw1Var).inPreviewMode;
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
        gw1 gw1Var = this.a;
        if (!gw1Var.b8()) {
            z = ((e) gw1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        gw1 gw1Var = this.a;
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null) {
            CharSequence fieldText = ts1Var.getFieldText();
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
            String p = ijc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(xg4.o(ijc.k(user, false), " "));
                spannableString.setSpan(new fgc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            gw1Var.a0.setFieldText(spannableStringBuilder);
            ul.f3(new zu1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final void c0(k97 k97Var) {
        if (k97.L4(k97Var.k)) {
            this.a.Eb(k97Var, true);
        }
    }

    @Override
    public final void c1(defpackage.qd2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.c1(qd2):void");
    }

    @Override
    public final void c2() {
        this.a.P7();
    }

    public final void d(qd2 qd2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        nvb nvbVar;
        TLRPC.User currentUser = qd2Var.getCurrentUser();
        gw1 gw1Var = this.a;
        gw1Var.getUserConfig().f();
        if (ul.E1(gw1Var.getParentActivity()) && (chat = gw1Var.e) != null && currentUser != null && !se2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == gw1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == gw1Var.getUserConfig().e()) {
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
                Activity parentActivity = gw1Var.getParentActivity();
                i = ((e) gw1Var).currentAccount;
                nvbVar = ((e) gw1Var).resourceProvider;
                jrb.b(parentActivity, i, -gw1Var.e.id, currentUser, str2, z6, z7, z3, nvbVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == gw1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (se2.T(gw1Var.e)) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                gw1Var.getMessagesController();
                tL_channels_getParticipant.channel = qh7.i1(gw1Var.e);
                tL_channels_getParticipant.participant = gw1Var.getMessagesController().j1(currentUser.id);
                gw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new sc((byte) 0), new lg2(this, qd2Var, (byte) 7));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = gw1Var.getParentActivity();
            i = ((e) gw1Var).currentAccount;
            nvbVar = ((e) gw1Var).resourceProvider;
            jrb.b(parentActivity2, i, -gw1Var.e.id, currentUser, str2, z62, z72, z3, nvbVar);
        }
    }

    @Override
    public final void d2(qd2 qd2Var) {
        gw1 gw1Var = this.a;
        gw1Var.Wa.k(qd2Var, gw1Var, true);
        gw1Var.A0.N0(false);
    }

    public final void e(qd2 qd2Var, boolean z, boolean z2, boolean z3) {
        k97 primaryMessageObject;
        int i;
        int i2;
        fs1 fs1Var;
        if (qd2Var == null || (primaryMessageObject = qd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        gw1 gw1Var = this.a;
        cs1 cs1Var = gw1Var.A0;
        if (cs1Var != null && (fs1Var = gw1Var.C0) != null && fs1Var.y < 0) {
            for (int childCount = cs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = gw1Var.A0.getChildAt(childCount);
                gw1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (childAt instanceof qd2) {
                        if (((qd2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = gw1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof km1) {
                        i2 = gw1Var.h7(childAt);
                        break;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && qd2Var.getCurrentMessagesGroup() == null) {
            fs1 fs1Var2 = gw1Var.C0;
            if (z3) {
                gw1Var.A0.getClass();
                fs1Var2.h1(RecyclerView.S(qd2Var), qd2Var.getTop() - ((int) gw1Var.R9), false);
            } else {
                fs1Var2.g1(i, i2);
            }
        }
        gw1Var.c1 = z2;
        gw1Var.bd(primaryMessageObject, false);
        gw1Var.c1 = false;
    }

    @Override
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject != null) {
            int a = jp8.a(messageObject);
            boolean a2 = v1e.a(a, 7);
            gw1 gw1Var = this.a;
            if (a2) {
                h41.b0(gw1Var).Q(2131624007, 36, jp8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                gw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                qd2Var.b0(true);
            } else if (gw1Var.getParentActivity() != null) {
                if (gw1Var.C2 == null) {
                    int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    uk5 x4 = gw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    gw1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<pd2> pollButtons = qd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        pd2 pd2Var = pollButtons.get(i4);
                        float y = ((qd2Var.getY() + pd2Var.b) - ul.M(4.0f)) - gw1Var.R9;
                        gw1Var.F2 = ul.M(13.3f) + pd2Var.a;
                        int A = f10.A(6.0f, pd2Var.b, i3);
                        gw1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = gw1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        gw1Var.A0.A0(0, (int) f, null);
                        gw1Var.E2 = qd2Var;
                        return;
                    }
                }
                gw1Var.rc(qd2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final void f0(String str) {
        gw1 gw1Var = this.a;
        xs1 xs1Var = gw1Var.d1;
        if (xs1Var == null || xs1Var.getVisibility() != 0) {
            ws1 ws1Var = gw1Var.T;
            if ((ws1Var == null || ws1Var.getVisibility() != 0) && gw1Var.a0 != null && str != null && str.length() > 0) {
                ts1 ts1Var = gw1Var.a0;
                ts1Var.setFieldText("@" + str + " ");
                gw1Var.a0.n1();
            }
        }
    }

    @Override
    public final void g() {
        org.telegram.messenger.a.t();
        boolean z = j21.a;
        org.telegram.messenger.a.q();
        q11.u(this.a.getParentActivity(), j21.g);
    }

    @Override
    public final void g0(qd2 qd2Var, int i) {
        boolean z = qd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        gw1 gw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) qd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (gw1Var.l6 != j) {
                gw1Var.presentFragment(gw1.ga(j));
            } else {
                gw1Var.p1.e(false, false);
            }
        }
        if (qd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            gw1Var.presentFragment(ProfileActivity.a3(((TLRPC.TL_messageMediaGiveawayResults) qd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
        e(qd2Var, z, true, z2);
    }

    public final boolean h() {
        gw1 gw1Var = this.a;
        if (!ijc.D(gw1Var.f)) {
            TLRPC.Chat chat = gw1Var.e;
            if (chat != null) {
                if (se2.T(chat) && !gw1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean h2(int i) {
        boolean z;
        fp5 fp5Var;
        fp5 fp5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        gw1 gw1Var = this.a;
        z = ((e) gw1Var).inPreviewMode;
        if (z && gw1Var.ia) {
            fp5Var = ((e) gw1Var).parentLayout;
            if (fp5Var != null) {
                fp5Var2 = ((e) gw1Var).parentLayout;
                ((ActionBarLayout) fp5Var2).p();
            }
            return true;
        }
        return !b();
    }

    public final void i(defpackage.qd2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.i(qd2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void i0(qd2 qd2Var) {
        k97 messageObject = qd2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = fg6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = fg6.M0(2131746269, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            k97.d(spannableStringBuilder, false);
            f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
            gw1 gw1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((c97) arrayList.get(i)).l & 1) != 0) {
                        k97 k97Var = (k97) currentMessagesGroup.d.get(i);
                        if (k97Var != messageObject) {
                            int childCount = gw1Var.A0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = gw1Var.A0.getChildAt(i2);
                                if (childAt instanceof qd2) {
                                    qd2 qd2Var2 = (qd2) childAt;
                                    if (k97Var.T(qd2Var2.getMessageObject())) {
                                        qd2Var = qd2Var2;
                                    }
                                }
                            }
                            messageObject = k97Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            gw1Var.mc(messageObject, spannableStringBuilder, 1);
            qd2Var.H3(1, false, true);
        }
    }

    @Override
    public final void i1(qd2 qd2Var, float f, float f2) {
        k89 k89Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        l89 l89Var = this.a.wa;
        if (l89Var != null && (k89Var = (k89) l89Var.a.get(l89.b(qd2Var))) != null) {
            h89[] h89VarArr = k89Var.x;
            RectF rectF = k89Var.r;
            if (k89Var.N) {
                float f4 = (f - rectF.left) + k89Var.V;
                float f5 = (f2 - rectF.top) + k89Var.W;
                int floor = (int) Math.floor((f4 - (ul.M(9.0f) - (ul.M(11.0f) / 2.0f))) / ul.M(53.0f));
                if ((-ul.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = t1f.b(floor, 0, h89VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (k89Var.S != i) {
                    k89Var.a.performHapticFeedback(3, 1);
                    k89Var.S = i;
                    for (int i2 = 0; i2 < h89VarArr.length; i2++) {
                        h89 h89Var = h89VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (h89Var.p != z) {
                            ValueAnimator valueAnimator = h89Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            h89Var.p = z;
                            float f7 = h89Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            h89Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            h89Var.n.addUpdateListener(h89Var);
                            h89Var.n.setInterpolator(j89.a);
                            h89Var.n.start();
                        }
                        h89 h89Var2 = h89VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (h89Var2.m != z2) {
                            ValueAnimator valueAnimator2 = h89Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            h89Var2.m = z2;
                            float f8 = h89Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            h89Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            h89Var2.k.addUpdateListener(h89Var2);
                            h89Var2.k.setInterpolator(j89.a);
                            h89Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        mn1 mn1Var;
        pg2 pg2Var;
        boolean z;
        nvb nvbVar;
        long j;
        l5a l5aVar;
        int i;
        boolean z2;
        int i2;
        m5a m5aVar;
        int i3;
        float f;
        uk5 uk5Var;
        int i4;
        y02 y02Var;
        boolean z3;
        long j2;
        y02 y02Var2;
        ArrayList arrayList = null;
        if (!k97Var.S4() && !k97Var.g4()) {
            if (!k97.R4(k97Var.k) && !k97Var.h4()) {
                if (k97Var.J3()) {
                    MediaController z4 = MediaController.z();
                    ArrayList G = this.a.D0.G();
                    gw1 gw1Var = this.a;
                    long j3 = gw1Var.d7;
                    boolean z5 = !gw1Var.D0.O;
                    if (gw1Var.x4) {
                        long c = gw1Var.c();
                        z3 = z5;
                        j2 = c;
                    } else {
                        z3 = z5;
                        j2 = 0;
                    }
                    boolean q0 = z4.q0(G, k97Var, j3, z3, null, j2);
                    if (q0 && (y02Var2 = this.a.c4) != null) {
                        y02Var2.a(k97Var, "open_media", kd4.f(k97Var), null, true);
                    }
                    return q0;
                }
            } else {
                boolean V = MediaController.z().V(k97Var);
                MediaController z6 = MediaController.z();
                if (V) {
                    arrayList = this.a.j6(k97Var, false);
                }
                z6.u0(arrayList, false);
                if (V && (y02Var = this.a.c4) != null) {
                    y02Var.a(k97Var, "open_media", kd4.f(k97Var), null, true);
                }
                return V;
            }
        } else {
            n5a n5aVar = this.a.ya;
            if (n5aVar == null || n5aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!k97Var.P3()) {
                            h41.b0(this.a).w(2131232819, fg6.M0(2131743107, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new n5a(this.a.getParentActivity());
                n5a n5aVar2 = this.a.ya;
                if (!k97Var.P3()) {
                    mn1Var = this.a.Eb(k97Var, true);
                } else {
                    mn1Var = null;
                }
                if (!k97Var.P3()) {
                    pg2Var = this.a.Db(k97Var);
                } else {
                    pg2Var = null;
                }
                Activity activity = n5aVar2.a;
                l5a l5aVar2 = n5aVar2.c;
                n5aVar2.Y = mn1Var;
                n5aVar2.Z = pg2Var;
                m5a m5aVar2 = n5aVar2.O;
                if (m5aVar2 != null) {
                    l5aVar2.removeView(m5aVar2);
                    n5aVar2.O = null;
                }
                n5aVar2.P = qd2Var;
                k97 messageObject = qd2Var.getMessageObject();
                n5aVar2.N = messageObject;
                if (messageObject != null && messageObject.h4()) {
                    z = true;
                } else {
                    z = false;
                }
                n5aVar2.T = z;
                qd2 qd2Var2 = n5aVar2.P;
                if (qd2Var2 != null) {
                    nvbVar = qd2Var2.getResourcesProvider();
                } else {
                    nvbVar = null;
                }
                n5aVar2.M = nvbVar;
                if (n5aVar2.P != null) {
                    n5aVar2.U = 0.0f;
                    n5aVar2.V = qd2Var.h;
                    if (qd2Var.getParent() instanceof View) {
                        View view = (View) qd2Var.getParent();
                        n5aVar2.U = view.getY() + n5aVar2.U;
                        n5aVar2.V = view.getY() + n5aVar2.V;
                    }
                    int width = n5aVar2.P.getWidth();
                    int height = n5aVar2.P.getHeight();
                    if (n5aVar2.T) {
                        height = Math.min(ul.M(360.0f), Math.min(width, ul.q.y));
                    }
                    n5aVar2.L = height - n5aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / ul.p);
                    j = 0;
                    int i5 = height;
                    l5aVar = l5aVar2;
                    m5a m5aVar3 = new m5a(n5aVar2, n5aVar2.getContext(), uic.t0, n5aVar2.P.getResourcesProvider(), width, i5);
                    n5aVar2.O = m5aVar3;
                    n5aVar2.P.t0(m5aVar3);
                    n5aVar2.O.s0(n5aVar2.P);
                    n5aVar2.O.setDelegate(new grf((byte) 25));
                    m5a m5aVar4 = n5aVar2.O;
                    k97 k97Var2 = n5aVar2.N;
                    f97 currentMessagesGroup = n5aVar2.P.getCurrentMessagesGroup();
                    qd2 qd2Var3 = n5aVar2.P;
                    m5aVar4.w3(k97Var2, currentMessagesGroup, qd2Var3.F, qd2Var3.E, false, false);
                    if (!n5aVar2.T) {
                        r50 r50Var = new r50();
                        n5aVar2.W = r50Var;
                        m5a m5aVar5 = n5aVar2.O;
                        r50Var.i = m5aVar5;
                        m5aVar5.Kc = r50Var;
                        if (m5aVar5.getSeekBarWaveform() != null) {
                            a6a seekBarWaveform = n5aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = n5aVar2.s;
                            qd2 qd2Var4 = seekBarWaveform.n;
                            if (qd2Var4 != null) {
                                qd2Var4.invalidate();
                            }
                        }
                    }
                    n5aVar2.I = false;
                    l5aVar.addView(n5aVar2.O, new FrameLayout.LayoutParams(n5aVar2.P.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    l5aVar = l5aVar2;
                    i = 360;
                }
                TextureView textureView = n5aVar2.Q;
                if (textureView != null) {
                    l5aVar.removeView(textureView);
                    n5aVar2.Q = null;
                }
                if (n5aVar2.T) {
                    n5aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    n5aVar2.Q = textureView2;
                    l5aVar.addView(textureView2, 0, n0f.c(i, i));
                }
                inc incVar = MediaController.z().j0;
                if (incVar != null) {
                    incVar.f0();
                }
                inc incVar2 = n5aVar2.x;
                if (incVar2 != null) {
                    incVar2.f0();
                    n5aVar2.x.l0();
                    n5aVar2.x = null;
                }
                qd2 qd2Var5 = n5aVar2.P;
                if (qd2Var5 != null && qd2Var5.getMessageObject() != null) {
                    df4.H(n5aVar2.P.getMessageObject().K1);
                    File K = df4.K(n5aVar2.P.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        df4.H(n5aVar2.P.getMessageObject().K1);
                        K = df4.O(n5aVar2.P.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && n5aVar2.P.getMessageObject().k.attachPath != null) {
                        K = new File(n5aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        inc incVar3 = new inc();
                        n5aVar2.x = incVar3;
                        incVar3.K = new cp8(n5aVar2, (byte) 13);
                        if (n5aVar2.W != null) {
                            incVar3.L = new n59(n5aVar2, (byte) 11);
                        }
                        if (n5aVar2.T) {
                            incVar3.z0(n5aVar2.Q);
                        }
                        n5aVar2.x.i0(Uri.fromFile(K), "other");
                        n5aVar2.x.g0();
                        kv3 kv3Var = n5aVar2.F;
                        if (kv3Var != null) {
                            kv3Var.s = n5aVar2.x;
                            kv3Var.a();
                        }
                    }
                    gw1 gw1Var2 = this.a;
                    gw1Var2.showDialog(gw1Var2.ya);
                    return false;
                }
                uk5 uk5Var2 = n5aVar2.y;
                if (uk5Var2 != null) {
                    l5aVar.removeView(uk5Var2);
                    n5aVar2.y = null;
                }
                k97 k97Var3 = n5aVar2.N;
                if (k97Var3 != null && k97Var3.P3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                k97 k97Var4 = n5aVar2.N;
                if (k97Var4 != null && k97.B0(k97Var4.k) != uic.h(n5aVar2.N.K1).e()) {
                    uk5 uk5Var3 = new uk5(activity, 3);
                    n5aVar2.y = uk5Var3;
                    uk5Var3.q(true);
                    if (z2) {
                        long B0 = k97.B0(n5aVar2.N.k);
                        int i6 = (B0 > j ? 1 : (B0 == j ? 0 : -1));
                        k97 k97Var5 = n5aVar2.N;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User X1 = qh7.s1(k97Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = ijc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = qh7.s1(k97Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        uk5 uk5Var4 = n5aVar2.y;
                        if (n5aVar2.T) {
                            i4 = 2131743187;
                        } else {
                            i4 = 2131743108;
                        }
                        uk5Var4.u(ul.U2(fg6.a0(null, null, i4, str)));
                    } else {
                        uk5 uk5Var5 = n5aVar2.y;
                        if (n5aVar2.T) {
                            i3 = 2131743188;
                        } else {
                            i3 = 2131743109;
                        }
                        uk5Var5.u(ul.U2(fg6.M0(i3, null)));
                    }
                    n5aVar2.y.r(12.0f);
                    uk5 uk5Var6 = n5aVar2.y;
                    if (!z2 && !n5aVar2.P.F) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    uk5Var6.setPadding(ul.M(f), 0, 0, 0);
                    boolean z7 = n5aVar2.T;
                    uk5 uk5Var7 = n5aVar2.y;
                    if (z7) {
                        uk5Var7.p(0.5f, 0.0f);
                        uk5Var = n5aVar2.y;
                        uk5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        uk5Var7.p(0.0f, ul.M(34.0f));
                        uk5Var = n5aVar2.y;
                        uk5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    uk5Var.v(14.0f);
                    uk5 uk5Var8 = n5aVar2.y;
                    uk5Var8.h = uk5.a(uk5Var8.getText(), n5aVar2.y.getTextPaint());
                    boolean z8 = n5aVar2.T;
                    uk5 uk5Var9 = n5aVar2.y;
                    qd2 qd2Var6 = n5aVar2.P;
                    if (z8) {
                        l5aVar.addView(uk5Var9, n0f.d((int) ((qd2Var6.getWidth() / ul.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((n5aVar2.P.getHeight() + n5aVar2.L) / ul.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        l5aVar.addView(uk5Var9, n0f.d((int) ((qd2Var6.getWidth() / ul.p) * 0.6f), 150.0f, 17, ((((n5aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + n5aVar2.P.getBoundsLeft()) / ul.p) + 1.0f, ((-75.0f) - ((n5aVar2.P.getHeight() / ul.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    n5aVar2.y.w();
                }
                TextView textView = n5aVar2.E;
                if (textView != null) {
                    l5aVar.removeView(textView);
                    n5aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                n5aVar2.E = textView2;
                textView2.setTextColor(-1);
                n5aVar2.E.setTypeface(ul.o());
                boolean o = svb.I.o();
                TextView textView3 = n5aVar2.E;
                if (o) {
                    textView3.setBackground(svb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(svb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                n5aVar2.E.setPadding(ul.M(12.0f), ul.M(6.0f), ul.M(12.0f), ul.M(6.0f));
                b7f.a(n5aVar2.E);
                TextView textView4 = n5aVar2.E;
                if (z2) {
                    i2 = 2131743113;
                } else {
                    i2 = 2131743110;
                }
                textView4.setText(fg6.M0(i2, null));
                n5aVar2.E.setOnClickListener(new j5a(n5aVar2, (byte) 1));
                l5aVar.addView(n5aVar2.E, n0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (m5aVar = n5aVar2.O) != null && m5aVar.getMessageObject() != null && n5aVar2.O.getMessageObject().k != null) {
                    n5aVar2.O.getMessageObject().k.media_unread = false;
                    n5aVar2.O.invalidate();
                }
                gw1 gw1Var22 = this.a;
                gw1Var22.showDialog(gw1Var22.ya);
                return false;
            }
        }
        return false;
    }

    public final void j(qd2 qd2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, qd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new gw1(bundle));
            }
        }
    }

    @Override
    public final boolean j0(defpackage.qd2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.j0(qd2, boolean):boolean");
    }

    @Override
    public final void j1(qd2 qd2Var) {
        rn8 rn8Var = this.a.Kd;
        if (rn8Var != null && rn8Var.n == qd2Var) {
            rn8Var.x.getClass();
        }
    }

    @Override
    public final void j2() {
        gw1 gw1Var = this.a;
        if (gw1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", gw1Var.l6);
            bundle.putInt("start_from", 10);
            gw1Var.presentFragment(new vq6(bundle, gw1Var.p1.getSharedMediaPreloader()));
            return;
        }
        h41.b0(gw1Var).Q(2131624214, 36, ul.P2(fg6.H(',', "UnlockSimilarChannelsPremium", gw1Var.getMessagesController().n4.c2.f()), -1, 0, new zu1(this, (byte) 4), null)).j();
    }

    @Override
    public final void k(qd2 qd2Var) {
        gw1 gw1Var = this.a;
        gw1Var.getNotificationCenter().k(yt7.q3, Long.valueOf(gw1Var.l6), qd2Var);
    }

    @Override
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        gw1 gw1Var = this.a;
        if (!gw1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) vob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (gw1Var.getParentActivity() != null) {
                if (gw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || vob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        qy0 qy0Var = new qy0(1, (nvb) gw1Var.Da, (Context) gw1Var.getParentActivity(), false);
                        qy0Var.F();
                        qy0Var.O = str;
                        qy0Var.P = false;
                        qy0Var.Q = true;
                        CharSequence[] charSequenceArr = {fg6.M0(2131751725, null)};
                        ci ciVar = new ci(gw1Var, str, (byte) 3);
                        qy0Var.L = charSequenceArr;
                        qy0Var.K = ciVar;
                        gw1Var.showDialog(qy0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        gw1Var.oa(null, tL_inlineButtonTypeUrl.url, true, qd2Var, qd2Var.getMessageObject());
                        try {
                            qd2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final utb k2() {
        return this.a.w9;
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
    public final boolean l1() {
        gw1 gw1Var = this.a;
        if (gw1Var.m1.getMeasuredWidth() > gw1Var.m1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final void l2(qd2 qd2Var) {
        this.a.La(qd2Var);
    }

    @Override
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        nvb nvbVar;
        nvb nvbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        k97 messageObject = qd2Var.getMessageObject();
        TLRPC.MessageMedia n1 = k97.n1(messageObject);
        if (messageMedia != null && messageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                w1(qd2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            gw1 gw1Var = this.a;
            if (geoPoint != null) {
                if (ul.J1(gw1Var)) {
                    lh6 lh6Var = new lh6(3);
                    nvbVar2 = ((e) gw1Var).resourceProvider;
                    lh6Var.setResourceProvider(nvbVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = gw1Var.getMessagesController().y1(gw1Var.a());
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
                    lh6Var.V0 = false;
                    lh6Var.G0(new k97(uic.t0, tL_message, false, false));
                    gw1Var.presentFragment(lh6Var);
                }
            } else if (k97.O2(messageMedia.document)) {
                ty2.e().m(gw1Var.getParentActivity());
                ty2.e().l(new ov1(this, tL_messageMediaPoll, pollAnswer, qd2Var));
                ty2 e = ty2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (k97.I2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                k97 messageObject2 = qd2Var.getMessageObject();
                nvbVar = ((e) gw1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, nvbVar, 200);
            } else if (k97.K3(messageMedia.document)) {
                k97 k97Var = MediaController.z().v0;
                if (MediaController.z().H(messageObject) && k97Var != null) {
                    boolean z3 = k97Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.z().G()) {
                            MediaController.z().V(k97Var);
                            return;
                        } else {
                            MediaController.z().U(k97Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message O5 = gw1.O5(message);
                O5.media = messageMedia;
                O5.attachPath = co8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) gw1Var).currentAccount;
                k97 k97Var2 = new k97(i8, O5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                k97Var2.m0 = z;
                arrayList.add(k97Var2);
                if (MediaController.z().H(messageObject)) {
                    MediaController.z().m(false, true, false, false);
                }
                MediaController.z().q0(arrayList, k97Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !k97.K4(document5)) {
                    i6 = ((e) gw1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    fg4 fg4Var = new fg4(i6, messageObject, document6, co8.c(i, messageObject.k));
                    if (fg4Var.g) {
                        df4.H(i6).g(document6);
                        fg4Var.a();
                        qd2Var.a0();
                        return;
                    } else if (!fg4Var.f) {
                        df4.H(i6).Z(document6, messageObject, 2, 0);
                        fg4Var.a();
                        qd2Var.a0();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message O52 = gw1.O5(message2);
                        O52.media = messageMedia;
                        O52.attachPath = co8.c(i, message2);
                        i7 = ((e) gw1Var).currentAccount;
                        k97 k97Var3 = new k97(i7, O52, false, true);
                        if (k97.y(messageMedia.document)) {
                            PhotoViewer.r0().T1(null, gw1Var, gw1Var.Da);
                            PhotoViewer r0 = PhotoViewer.r0();
                            if (k97Var3.D != 0) {
                                j = gw1Var.l6;
                                j2 = gw1Var.d7;
                                j3 = gw1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            r0.l1(k97Var3, gw1Var, j, j2, j3, gw1Var.fb);
                            return;
                        }
                        try {
                            ul.t2(k97Var3, gw1Var.getParentActivity(), gw1Var.Da, false);
                            return;
                        } catch (Exception e2) {
                            if4.g(e2, true);
                            gw1Var.F4(k97Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || k97.K4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message O53 = gw1.O5(message3);
                    O53.media = messageMedia3;
                    O53.attachPath = co8.c(-2, message3);
                    i5 = ((e) gw1Var).currentAccount;
                    arrayList3.add(new k97(i5, O53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || k97.K4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message O54 = gw1.O5(message3);
                    O54.media = messageMedia2;
                    O54.attachPath = co8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    O54.message = pollResults2.solution;
                    O54.entities = pollResults2.solution_entities;
                    i4 = ((e) gw1Var).currentAccount;
                    arrayList3.add(new k97(i4, O54, false, true));
                    arrayList2.add(-3);
                }
                u0c.b(tL_messageMediaPoll.poll, gw1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || k97.K4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message O55 = gw1.O5(message3);
                        O55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        O55.message = tL_textWithEntities2.text;
                        O55.entities = tL_textWithEntities2.entities;
                        O55.attachPath = co8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) gw1Var).currentAccount;
                        arrayList3.add(new k97(i3, O55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.r0().T1(null, gw1Var, gw1Var.Da);
                    PhotoViewer.r0().n1(arrayList3, i10, gw1Var.a(), 0L, 0L, gw1Var.gb);
                }
            }
        }
    }

    @Override
    public final void m0(qd2 qd2Var, int i, int i2) {
        k97 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        gw1 gw1Var = this.a;
        uk5 uk5Var = gw1Var.P1;
        if (uk5Var != null) {
            uk5Var.f(true);
        }
        if (gw1Var.getParentActivity() != null && (messageObject = qd2Var.getMessageObject()) != null && (S0 = messageObject.S0()) != null && S0.country != null) {
            try {
                str = new Locale("", S0.country).getDisplayCountry(fg6.D0().y);
            } catch (Exception e) {
                if4.g(e, true);
                str = S0.country;
            }
            uk5 uk5Var2 = new uk5(gw1Var.getParentActivity(), 3);
            uk5Var2.q(true);
            uk5Var2.L = Layout.Alignment.ALIGN_NORMAL;
            uk5Var2.d = -1L;
            uk5Var2.U = true;
            uk5Var2.e = true;
            uk5Var2.r(12.0f);
            gw1Var.P1 = uk5Var2;
            uk5Var2.r0 = new qk1(this, uk5Var2, (byte) 22);
            uk5Var2.u(ul.U2(fg6.a0(null, null, 2131750806, str)));
            gw1Var.P1.l(gw1Var.L);
            gw1Var.m1.addView(gw1Var.P1, n0f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            gw1Var.m1.post(new hr1(this, qd2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final boolean m1(k97 k97Var) {
        pu1 pu1Var;
        gw1 gw1Var = this.a;
        if (gw1Var.Fb == 0 || k97Var.f1() != gw1Var.Fb || k97.B0(k97Var.k) != gw1Var.l6 || gw1Var.g4 != 0) {
            if ((k97.B0(k97Var.k) == 1271266957 || ((pu1Var = gw1Var.D0) != null && pu1Var.O)) && gw1Var.g4 != 7) {
                return true;
            }
            return false;
        }
        return true;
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
                gw1 gw1Var = this.a;
                TLRPC.User user2 = gw1Var.f;
                if (user2 != null && user2.id == j && gw1Var.g4 == 0 && gw1Var.p1 != null) {
                    i3 = ((e) gw1Var).currentAccount;
                    if (us0.f0(i3, user.id) != null) {
                        gw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) gw1Var).currentAccount;
                    us0 f0 = us0.f0(i, user.id);
                    if (f0 != null) {
                        gw1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = gw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.I3(i4);
                Activity parentActivity = gw1Var.getParentActivity();
                i2 = ((e) gw1Var).classGuid;
                ul.i3(parentActivity, i2);
                gw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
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
        bd0 bd0Var;
        int i9;
        int i10;
        hd0 hd0Var;
        xs1 xs1Var;
        ws1 ws1Var;
        if (!h()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(se2.K(chat, false));
        gw1 gw1Var = this.a;
        if (!isEmpty && gw1Var.e != null && (((xs1Var = gw1Var.d1) == null || xs1Var.getVisibility() != 0) && ((ws1Var = gw1Var.T) == null || ws1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = gw1Var.e;
        if (chat2 != null && ((gw1Var.s4 == 0 || gw1Var.x4) && (!se2.T(chat2) || gw1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = gw1Var.e;
        if (chat3 != null && chat3.id == chat.id && !gw1Var.j8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        hd0[] hd0VarArr = new hd0[i3 + 1 + i + i2];
        hd0VarArr[0] = hd0.d;
        if (i3 != 0) {
            if (chat.broadcast) {
                hd0Var = hd0.e;
            } else {
                hd0Var = hd0.f;
            }
            hd0VarArr[1] = hd0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            hd0VarArr[i4] = hd0.n;
            i4++;
        }
        if (i2 != 0) {
            hd0VarArr[i4] = hd0.r;
        }
        TLRPC.ChatFull N0 = gw1Var.getMessagesController().N0(chat.id);
        if (N0 == null) {
            i5 = ((e) gw1Var).classGuid;
            sr5 m = sr5.m(uic.t0, 0, chat);
            sr5 m2 = sr5.m(uic.t0, 1, chat);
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
            bd0Var = new bd0(m, m2, null, str, null, null, bitmapDrawable, chat, hd0VarArr, new dd0(i5, yt7.V, chat));
        } else {
            bd0Var = bd0.a(chat, N0, hd0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (dl4.i(bd0Var)) {
            dl4.t().J((ViewGroup) gw1Var.fragmentView, gw1Var.Da, bd0Var, new we(this, chat, qd2Var, (byte) 16));
            return true;
        }
        sy5 K = sy5.K(gw1Var, qd2Var);
        K.b(2131232274, fg6.M0(2131747461, str2), new cv1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232096;
            i10 = 2131747486;
        } else {
            i9 = 2131232121;
            i10 = 2131747474;
        }
        K.l(i9, fg6.M0(i10, str2), new to1(this, qd2Var, chat, (byte) 8), i6);
        K.l(2131232230, fg6.M0(2131748353, str2), new cv1(this, chat, (byte) 2), i7);
        K.l(2131232362, fg6.M0(2131753743, str2), new cv1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -ul.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final boolean n1(qd2 qd2Var, int i) {
        gw1 gw1Var = this.a;
        if (gw1Var.uc != 0 && qd2Var.getMessageObject() != null && gw1Var.uc == qd2Var.getMessageObject().f1() && gw1Var.vc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void o1(qd2 qd2Var, boolean z) {
        e(qd2Var, z, false, false);
    }

    @Override
    public final void p0(defpackage.qd2 r25, float r26, float r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.p0(qd2, float, float, boolean):void");
    }

    @Override
    public final void p1(h97 h97Var) {
        StaticLayout staticLayout = h97Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = h97Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new em2(h97Var.L, charSequence, false), 0, spannableString.length(), 33);
            ul.g(spannableString);
            h41.b0(this.a).i(fg6.M0(2131751980, null)).j();
        }
    }

    @Override
    public final void q() {
        this.a.Ec();
    }

    @Override
    public final void q0() {
        qd2 qd2Var;
        k97 messageObject;
        ym m;
        gw1 gw1Var = this.a;
        if (!gw1Var.A3 && !fma.v0 && gw1Var.A0 != null && gw1Var.getParentActivity() != null && gw1Var.fragmentView != null) {
            uk5 uk5Var = gw1Var.I2;
            if (uk5Var != null) {
                if (uk5Var.W) {
                    return;
                }
            } else {
                int indexOfChild = gw1Var.m1.indexOfChild(gw1Var.U);
                if (indexOfChild != -1) {
                    uk5 x4 = gw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    gw1Var.I2 = x4;
                    x4.d = 10000L;
                    x4.m(gw1Var.getParentActivity().getResources().getDrawable(2131232819).mutate());
                    gw1Var.I2.u(fg6.M0(2131753747, null));
                } else {
                    return;
                }
            }
            int childCount = gw1Var.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = gw1Var.A0.getChildAt(i);
                if ((childAt instanceof qd2) && (messageObject = (qd2Var = (qd2) childAt).getMessageObject()) != null && k97.L4(messageObject.k) && (m = qd2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !gw1Var.I2.W) {
                    ImageReceiver photoImage = qd2Var.getPhotoImage();
                    float w7 = gw1Var.w7(qd2Var, photoImage.M0);
                    float f = photoImage.O0;
                    View view = (View) qd2Var.getParent();
                    float w72 = gw1Var.w7(qd2Var, -qd2Var.getTop());
                    if (w7 <= ul.M(80.0f)) {
                        continue;
                    } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        gw1Var.fc = qd2Var;
                        uk5 uk5Var2 = gw1Var.I2;
                        uk5Var2.r0 = new no1(gw1Var, (byte) 10);
                        uk5Var2.x(gw1Var.v7(qd2Var, qd2Var.getNoSoundIconCenterX()), w7, true);
                        fma.C(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final boolean r0(defpackage.qd2 r44, org.telegram.tgnet.TLRPC.PollAnswer r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qv1.r0(qd2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        gw1 gw1Var = this.a;
        if (!ijc.w(gw1Var.f)) {
            TLRPC.Chat chat = gw1Var.e;
            if (chat != null && !se2.V(chat) && (C0 = gw1Var.getMessagesController().C0(gw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = gw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return fg6.M0(2131743619, null);
            }
        }
        return null;
    }

    @Override
    public final void t0(qd2 qd2Var, long j) {
        Bundle k = ez6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, qd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new gw1(k));
        }
    }

    @Override
    public final void t1(qd2 qd2Var, int i) {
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
        k97 messageObject = qd2Var.getMessageObject();
        boolean z2 = false;
        jv1 jv1Var = null;
        jv1 jv1Var2 = null;
        File file = null;
        jv1 jv1Var3 = null;
        jv1 jv1Var4 = null;
        if (i == 19) {
            p11 p11Var = this.a.yc;
            if (p11Var != null) {
                p11Var.a(true);
            }
            gw1 gw1Var = this.a;
            if (qd2Var.getMessageObject() != null) {
                jv1Var2 = new jv1(this, qd2Var, (byte) 2);
            }
            gw1Var.yc = jv1Var2;
            gw1 gw1Var2 = this.a;
            final p11 p11Var2 = gw1Var2.yc;
            final Activity parentActivity = gw1Var2.getParentActivity();
            final nvb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            p11Var2.d();
            p11Var2.b = new xn0(atomicBoolean, (byte) 0);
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
            final String b = bo0.b(messageObject);
            TLRPC.Chat M02 = qh7.s1(uic.t0).M0(Long.valueOf(-messageObject.a1()));
            if (M02 != null && se2.V(M02)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            ro0.e(messageObject, new mkc(atomicBoolean, p11Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final p11 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final nvb g;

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
                        nvb nvbVar = this.g;
                        if (z3) {
                            bo0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, nvbVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            bo0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, nvbVar);
                        }
                    }
                }
            }, new qn0(atomicBoolean, p11Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = j21.a;
            org.telegram.messenger.a.q();
            q11.u(this.a.getParentActivity(), j21.g);
        } else if (i == 84) {
            this.a.Ka(qd2Var);
        } else if (i == 80) {
            gw1 gw1Var3 = this.a;
            in inVar = rp8.H1;
            if (gw1Var3.getParentActivity() != null) {
                gw1Var3.showDialog(new rp8(gw1Var3.getContext(), gw1Var3.getCurrentAccount(), messageObject, gw1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                y02 y02Var = this.a.c4;
                if (y02Var != null) {
                    String str = webPage2.url;
                    sd4 sd4Var = y02Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(sd4Var.a) || uptimeMillis - sd4Var.b >= 1000) {
                        sd4Var.a = str;
                        sd4Var.b = uptimeMillis;
                        y02Var.a(messageObject, "open_iv", null, null, false);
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
                user2 = qh7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            gw1 gw1Var4 = this.a;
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
                gw1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File h1 = ul.h1();
                    h1.mkdirs();
                    file = new File(h1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                gw1Var4.showDialog(new ge8(gw1Var4, null, user2, null, file, ud8.i(str2, false), str4, str5, gw1Var4.Da));
            } catch (Exception e) {
                if4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new gw1(ez6.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = qh7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    M0 = messageObject.Z1.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = pvb.k(new StringBuilder("+"), user.phone, ud8.g());
                } else {
                    String str6 = k97.o1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = ud8.g().f(str6);
                    } else {
                        M0 = fg6.M0(2131747507, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new dw2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.r4()) {
                this.a.Y9(messageObject, false, false);
                if (messageObject.T0 != null) {
                    p11 p11Var3 = this.a.yc;
                    if (p11Var3 != null) {
                        p11Var3.a(true);
                    }
                    gw1 gw1Var5 = this.a;
                    if (qd2Var.getMessageObject() != null) {
                        jv1Var3 = new jv1(this, qd2Var, (byte) 4);
                    }
                    gw1Var5.yc = jv1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    gw1 gw1Var6 = this.a;
                    q11.t(parentActivity2, parse, true, false, false, gw1Var6.yc, null, false, gw1Var6.getMessagesController().n4.L2.f, false, false);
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
                            storyItem.dialogId = ai3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, deb.a(this.a.A0));
                            return;
                        }
                    }
                }
                if (!this.a.ta(webPage3.url, qd2Var, null, messageObject.f1(), 2)) {
                    p11 p11Var4 = this.a.yc;
                    if (p11Var4 != null) {
                        p11Var4.a(true);
                    }
                    gw1 gw1Var7 = this.a;
                    if (qd2Var.getMessageObject() != null) {
                        jv1Var4 = new jv1(this, qd2Var, (byte) 5);
                    }
                    gw1Var7.yc = jv1Var4;
                    q11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.yc, null, false, true, false, false);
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
                p11 p11Var5 = this.a.yc;
                if (p11Var5 != null) {
                    p11Var5.a(true);
                }
                gw1 gw1Var8 = this.a;
                if (qd2Var.getMessageObject() != null) {
                    jv1Var = new jv1(this, qd2Var, (byte) 3);
                }
                gw1Var8.yc = jv1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (yw6.d0(i2).q0(group) == null) {
                        this.a.yc.d();
                        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.yc.b = new ne(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new w91((byte) 1, this, z2)), (byte) 21);
                        return;
                    }
                }
                q11.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.yc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final void u(qd2 qd2Var, float f, float f2) {
        gw1 gw1Var = this.a;
        gw1Var.Y5(qd2Var, false, false, f, f2, true, false, false);
        gw1Var.A0.getClass();
        gw1Var.Gc(RecyclerView.S(qd2Var));
    }

    @Override
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
        e(qd2Var, z, false, z2);
    }

    @Override
    public final boolean v0(qd2 qd2Var) {
        int i;
        k97 messageObject;
        TLRPC.Message message;
        if (qd2Var != null) {
            gw1 gw1Var = this.a;
            if (gw1Var.getParentActivity() != null) {
                i = ((e) gw1Var).currentAccount;
                if (qh7.s1(i).E4() && (messageObject = qd2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.L2 || message.translatedRichMessage == null) {
                        return messageObject.u(gw1Var.e);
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
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            gw1 gw1Var = this.a;
            rx3.D0(gw1Var, k97Var, gw1Var.fb, str2, str3, str4, str, i, i2, -1, gw1Var.X7());
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    @Override
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        mv1 mv1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && q11.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        gw1 gw1Var = this.a;
        y02 y02Var = gw1Var.c4;
        if (y02Var != null) {
            y02Var.b(qd2Var.getMessageObject(), str);
        }
        p11 p11Var = gw1Var.yc;
        if (p11Var != null) {
            p11Var.a(true);
        }
        if (qd2Var.getMessageObject() == null) {
            mv1Var = null;
        } else {
            mv1Var = new mv1(this, qd2Var);
        }
        gw1Var.yc = mv1Var;
        if (!z2 && !q11.g(parse, false, null)) {
            xj.o0(gw1Var, str, true, true, true, !z2, gw1Var.yc, webPage, gw1Var.Da);
        } else {
            q11.t(gw1Var.getParentActivity(), parse, true, true, false, gw1Var.yc, null, false, true, false, false);
        }
    }

    @Override
    public final boolean x0(long j) {
        TLRPC.ChatFull N0;
        gw1 gw1Var = this.a;
        TLRPC.Chat chat = gw1Var.e;
        if (chat == null || se2.V(chat)) {
            return false;
        }
        qh7 messagesController = gw1Var.getMessagesController();
        long j2 = gw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        qm6 qm6Var = (qm6) messagesController.s1.f(j2);
        if (qm6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) qm6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void x1(qd2 qd2Var) {
        k97 messageObject = qd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final boolean y1() {
        gw1 gw1Var = this.a;
        if (gw1Var.m1.getKeyboardHeight() + gw1Var.Na >= ul.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        gh7 gh7Var;
        Integer num;
        sr5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        gw1 gw1Var = this.a;
        if (isEmpty) {
            i = ((e) gw1Var).currentAccount;
            gs8 gs8Var = new gs8(gw1Var, i, user, null, null, gw1Var.Da);
            qd2Var.getLocationOnScreen(new int[2]);
            gs8Var.m2 = qd2Var.getNameStatusX();
            gs8Var.n2 = qd2Var.getNameStatusY();
            gs8Var.q2 = qd2Var.getScaleX();
            gs8Var.o2 = qd2Var.getLeft();
            gs8Var.p2 = qd2Var.getTop();
            gs8Var.r2 = qd2Var;
            int f = ijc.f(user);
            if (f >= 7) {
                i2 = ((e) gw1Var).currentAccount;
                hh7 hh7Var = qh7.s1(i2).H3;
                if (hh7Var != null) {
                    gh7Var = hh7Var.d(f);
                } else {
                    gh7Var = null;
                }
                if (gh7Var != null) {
                    num = Integer.valueOf(gh7Var.f());
                } else {
                    num = null;
                }
                gs8Var.l2 = num;
            } else {
                gs8Var.l2 = Integer.valueOf(gw1Var.getThemedColor(svb.r8[f]));
            }
            hm hmVar = qd2Var.Fa;
            if (hmVar != null && (hmVar.f[0] instanceof jm)) {
                gs8Var.q2 *= 0.95f;
                if (document != null) {
                    gf0 gf0Var = new gf0(gw1Var.getParentActivity());
                    xnb d = sr3.d(document.thumbs, svb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = df4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = sr5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && k97.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = sr5.b(document);
                        str2 = "160_160";
                    }
                    sr5 sr5Var = b;
                    String str3 = str2;
                    gf0Var.setLayerNum(7);
                    gf0Var.setRoundRadius(ul.M(4.0f));
                    gf0Var.k(sr5Var, str3, sr5.c(x, document), "140_140", d, document);
                    if (k97.C4(document)) {
                        Integer num2 = gs8Var.l2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = gw1Var.getThemedColor(svb.v6);
                        }
                        gf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        gs8Var.t2 = k97.j1(document);
                    } else {
                        gs8Var.t2 = k97.j1(document);
                    }
                    gs8Var.s2 = gf0Var;
                    gs8Var.v2 = true;
                }
            }
            gw1Var.showDialog(gs8Var);
            return;
        }
        q11.u(gw1Var.getParentActivity(), "https://" + gw1Var.getMessagesController().P2 + "/nft/" + str);
    }

    @Override
    public final void z0(qd2 qd2Var, boolean z) {
        e(qd2Var, z, true, false);
    }
}
