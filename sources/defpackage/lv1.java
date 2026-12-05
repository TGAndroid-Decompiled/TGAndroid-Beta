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
public final class lv1 implements fd2 {
    public final bw1 a;

    public lv1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override
    public final void A(ld2 ld2Var) {
        e97 messageObject;
        if (ld2Var != null && (messageObject = ld2Var.getMessageObject()) != null && messageObject.k != null) {
            int f1 = messageObject.f1();
            bw1 bw1Var = this.a;
            if (bw1Var.uc != f1 || bw1Var.vc != 7) {
                TLRPC.InputPeer j1 = bw1Var.getMessagesController().j1(e97.B0(messageObject.k));
                TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
                getrichmessage.peer = j1;
                getrichmessage.id = f1;
                k11 k11Var = bw1Var.yc;
                if (k11Var != null) {
                    k11Var.a(true);
                    bw1Var.yc = null;
                }
                er1 er1Var = new er1(bw1Var, f1, ld2Var, (byte) 2);
                er1Var.b = new kk1(bw1Var, r3, (byte) 14);
                bw1Var.yc = er1Var;
                er1Var.d();
                int[] iArr = {bw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new qc((byte) 0), new qn1(bw1Var, er1Var, iArr, ld2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final void A1() {
        hvb hvbVar;
        bw1 bw1Var = this.a;
        if (bw1Var.m1 != null && bw1Var.getParentActivity() != null) {
            Context context = bw1Var.m1.getContext();
            hvbVar = ((e) bw1Var).resourceProvider;
            ai5.U0(context, bw1Var, hvbVar, null);
        }
    }

    @Override
    public final void B0(ld2 ld2Var, boolean z) {
        f(ld2Var, z, true, false);
    }

    @Override
    public final boolean B1(pm pmVar) {
        TLRPC.InputStickerSet j1;
        int i;
        bw1 bw1Var = this.a;
        if (!bw1Var.getMessagesController().N3() && pmVar != null && !pmVar.standard) {
            long documentId = pmVar.getDocumentId();
            TLRPC.Document document = pmVar.document;
            if (document == null) {
                i = ((e) bw1Var).currentAccount;
                document = em.e(i, documentId);
            }
            if (document != null && (j1 = e97.j1(document)) != null) {
                sw6.d0(nic.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                p04 p04Var = new p04(bw1Var, bw1Var.getParentActivity(), bw1Var.Da, arrayList);
                h04 h04Var = p04Var.l1;
                h04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(h04Var);
                h04Var.w = imageReceiver;
                if (h04Var.d) {
                    imageReceiver.I();
                }
                h04Var.x = true;
                h04Var.y.e(true, 1.0f);
                h04Var.w.Z(lr5.b(document), "140_140", lr5.c(ze4.x(document.thumbs, 90, false, null, false), document), "140_140", nr3.d(document.thumbs, lvb.m6, 0.2f, true), 0L, null, null, 0);
                h04Var.w.m0(7);
                ImageReceiver imageReceiver2 = h04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = h04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(h04Var);
                boolean X7 = bw1Var.X7();
                p04Var.g0 = X7;
                p04Var.h = X7;
                bw1Var.showDialog(p04Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void D0(defpackage.ld2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.D0(ld2):void");
    }

    @Override
    public final boolean E(defpackage.ld2 r33, org.telegram.tgnet.TLRPC.TodoItem r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.E(ld2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (ld2Var != null && document != null) {
            bw1 bw1Var = this.a;
            if (bw1Var.getParentLayout() != null && X1(ld2Var)) {
                boolean K3 = e97.K3(document);
                ld2Var.setScrimBlockBounds(rectF);
                ny5 K = ny5.K(bw1Var, ld2Var);
                if (K3) {
                    i = 2131745583;
                } else {
                    i = 2131745603;
                }
                K.b(2131232122, ag6.M0(i, null), new no1(this, ld2Var, document, (byte) 6), false);
                K.p = new wu1(ld2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void G(ld2 ld2Var) {
        e97 messageObject = ld2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.h6(true);
        bw1 bw1Var = this.a;
        bw1Var.getMessagesStorage().a2(e97.B0(messageObject.k), messageObject.k);
        bw1Var.getMessagesController().l4.h(messageObject, true, false);
        f(ld2Var, true, false, true);
    }

    @Override
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
        zo5 zo5Var;
        int i;
        long j;
        int i2;
        zo5 zo5Var2;
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() != null && tLObject != null) {
            zo5Var = ((e) bw1Var).parentLayout;
            if (zo5Var != null) {
                zo5Var2 = ((e) bw1Var).parentLayout;
                if (((ActionBarLayout) zo5Var2).w()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232591, 2, bw1Var.getResourceProvider(), bw1Var.getParentActivity());
                jwb.h(lvb.G8, bw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                b8 b8Var = new b8(bw1Var.getParentActivity(), false, false);
                b8Var.j(ag6.M0(2131747485, null), 2131232096, null);
                b8Var.setMinimumWidth(160);
                b8Var.setOnClickListener(new s91(this, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
                b8 b8Var2 = new b8(bw1Var.getParentActivity(), false, false);
                b8Var2.j(ag6.M0(2131746336, null), 2131232052, null);
                b8Var2.setMinimumWidth(160);
                b8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, ld2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var2);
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
                jd4 jd4Var = new jd4(j2, j, 0, "open_channel", null, "channel_rec", null, gd4.g(i2), Utilities.b.nextLong());
                String i3 = gd4.i(i);
                if (i3 != null) {
                    gd4.e.postRunnable(new zc4(i3, jd4Var, (byte) 0));
                }
            }
            bw1Var.presentFragment(new bw1(bundle));
        }
    }

    @Override
    public final void H(defpackage.ld2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.H(ld2, int, float, float, boolean):void");
    }

    @Override
    public final boolean H0(ld2 ld2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean m3 = e97.m3(ld2Var.getMessageObject().k);
        bw1 bw1Var = this.a;
        if (m3) {
            TLRPC.Message message = ld2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = uh3.n(peer2);
            c41 b0 = c41.b0(bw1Var);
            i2 = ((e) bw1Var).currentAccount;
            b0.Q(2131624115, 36, pl.U2(ag6.a0(null, null, 2131743681, uh3.k(i2, n)))).k(true);
            return false;
        } else if (!ld2Var.getMessageObject().q()) {
            TLRPC.Message message2 = ld2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = uh3.n(peer);
            c41 b02 = c41.b0(bw1Var);
            i = ((e) bw1Var).currentAccount;
            b02.Q(2131624115, 36, pl.U2(ag6.a0(null, null, 2131743682, uh3.k(i, n2)))).k(true);
            return false;
        } else if (!bw1Var.getUserConfig().p()) {
            c41.b0(bw1Var).Q(2131624213, 36, pl.P2(ag6.M0(2131743658, null), -1, 2, new uu1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = ne2.M(bw1Var.e, bw1Var.s8, true);
            final kea sendMessagesHelper = bw1Var.getSendMessagesHelper();
            final e97 messageObject = ld2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(e97.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
            tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
            tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(e97.B0(messageObject.k));
            if (z) {
                tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    kea keaVar = kea.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final ak7 messagesStorage = keaVar.getMessagesStorage();
                        e97 e97Var = messageObject;
                        final long B0 = e97.B0(e97Var.k);
                        final int f1 = e97Var.f1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        vq3 vq3Var = messagesStorage.a;
                        final long j = M;
                        vq3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.fj7.run():void");
                            }
                        });
                        keaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    }
                    pl.e3(new u84(keaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void H1(ld2 ld2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = ld2Var.getCurrentUser();
        bw1 bw1Var = this.a;
        if (pl.E1(bw1Var.getParentActivity()) && (chat = bw1Var.e) != null && currentUser != null && !ne2.V(chat)) {
            kh7 messagesController = bw1Var.getMessagesController();
            long j = bw1Var.e.id;
            long j2 = currentUser.id;
            lm6 lm6Var = (lm6) messagesController.s1.f(j);
            if (lm6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) lm6Var.f(j2);
            e(ld2Var, chatParticipant);
        }
    }

    @Override
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        bw1 bw1Var = this.a;
        if (!bw1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (bw1Var.getParentActivity() != null) {
                if (bw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    ns1 ns1Var = bw1Var.a0;
                    e97 messageObject = ld2Var.getMessageObject();
                    e97 messageObject2 = ld2Var.getMessageObject();
                    dr1 dr1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    k11 k11Var = bw1Var.yc;
                    if (k11Var != null) {
                        k11Var.a(true);
                        bw1Var.yc = null;
                    }
                    if (str != null && ld2Var.getMessageObject() != null) {
                        dr1Var = new dr1(bw1Var, ld2Var.getMessageObject().f1(), str, ld2Var, (byte) 1);
                        bw1Var.yc = dr1Var;
                    } else {
                        bw1Var.yc = null;
                    }
                    ns1Var.u0(keyboardButtonProto, messageObject, messageObject2, dr1Var);
                }
            }
        }
    }

    @Override
    public final void J1(ld2 ld2Var) {
        e97 messageObject = ld2Var.getMessageObject();
        bw1 bw1Var = this.a;
        bw1Var.v5 = messageObject;
        bw1Var.C7();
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
    public final void K0(ld2 ld2Var) {
        int i;
        int i2;
        zr1 zr1Var;
        e97 primaryMessageObject = ld2Var.getPrimaryMessageObject();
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
            bw1Var.ad(primaryMessageObject, false);
            ok5 ok5Var = bw1Var.P1;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            if (i >= 0 && ld2Var.getCurrentMessagesGroup() == null) {
                bw1Var.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final qk8 K1() {
        return this.a.Va;
    }

    @Override
    public final void L0(ld2 ld2Var, float f, float f2) {
        this.a.Y5(ld2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void L1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new zl2(str2, str, false), 0, spannableString.length(), 33);
        pl.g(spannableString);
        c41.b0(this.a).i(ag6.M0(2131751979, null)).j();
    }

    @Override
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
        t02 t02Var;
        String str;
        bw1 bw1Var = this.a;
        if (!z && (t02Var = bw1Var.c4) != null) {
            e97 messageObject = ld2Var.getMessageObject();
            if (characterStyle instanceof yfc) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof pr4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            t02Var.b(messageObject, str);
        }
        bw1Var.m6(characterStyle, z, ld2Var.getMessageObject(), ld2Var);
    }

    @Override
    public final boolean M1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.M1(long):boolean");
    }

    @Override
    public final boolean N() {
        bw1 bw1Var = this.a;
        if (!bjc.B(bw1Var.f) && !bjc.D(bw1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final String N0(ld2 ld2Var) {
        bw1 bw1Var;
        int i;
        if (ld2Var.getMessageObject() != null && (i = (bw1Var = this.a).uc) != 0 && i == ld2Var.getMessageObject().f1() && bw1Var.vc == 3) {
            return bw1Var.xc;
        }
        return null;
    }

    @Override
    public final void N1(ld2 ld2Var, z98 z98Var) {
        TLRPC.Message message;
        if (ld2Var == null) {
            z98Var.run();
            return;
        }
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.o4() || messageObject.Z2()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        z98Var.run();
    }

    @Override
    public final int O() {
        return this.a.g4;
    }

    @Override
    public final void O0(ld2 ld2Var) {
        float f;
        if (ld2Var.getMessageObject().z3()) {
            R0();
            return;
        }
        bw1 bw1Var = this.a;
        if (!bw1Var.A3 && bw1Var.A0 != null && bw1Var.getParentActivity() != null && bw1Var.fragmentView != null) {
            if (bw1Var.J2 == null) {
                int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
                if (indexOfChild != -1) {
                    ok5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    bw1Var.J2 = x4;
                    x4.u(ag6.M0(2131749075, null));
                } else {
                    return;
                }
            }
            e97 messageObject = ld2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = ld2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (ld2Var.getMeasuredHeight() - Math.max(0, ld2Var.getBottom() - ((View) ld2Var.getParent()).getMeasuredHeight())) - pl.M(50.0f);
                } else {
                    float M = pl.M(22.0f);
                    if (!messageObject.P3() && ld2Var.z9 && ld2Var.k9 != null) {
                        f = pl.M(20.0f) + M;
                    } else {
                        f = M;
                    }
                }
                if (bw1Var.w7(ld2Var, f) > pl.M(80.0f)) {
                    bw1Var.J2.x(bw1Var.v7(ld2Var, ld2Var.getForwardNameCenterX()), bw1Var.w7(ld2Var, f) - pl.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void O1(ld2 ld2Var) {
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.Z5();
            messageObject.M1 = true;
            ld2Var.J1();
            ld2Var.requestLayout();
            this.a.D0.M(messageObject, false, false);
        }
    }

    @Override
    public final void P(ld2 ld2Var) {
        e97 primaryMessageObject = ld2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ad(primaryMessageObject, false);
    }

    @Override
    public final int Q(ld2 ld2Var) {
        kn8 kn8Var;
        bw1 bw1Var = this.a;
        if (bw1Var.Bd.f && (kn8Var = bw1Var.Kd) != null && kn8Var.n == ld2Var && kn8Var.a.getWidth() > 0) {
            return bw1Var.Kd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        e97 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (ld2Var != null && pageBlock != null) {
            bw1 bw1Var = this.a;
            if (bw1Var.getParentActivity() != null && (messageObject = ld2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    rq9 rq9Var = (rq9) arrayList2.get(i);
                    if (rq9Var instanceof er9) {
                        arrayList.add(((er9) rq9Var).t0);
                    } else if (rq9Var instanceof qr9) {
                        arrayList.add(((qr9) rq9Var).t0);
                    } else if (rq9Var instanceof wq9) {
                        ArrayList arrayList3 = ((wq9) rq9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((lq9) obj).b);
                        }
                    } else if (rq9Var instanceof ir9) {
                        ArrayList arrayList4 = ((ir9) rq9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((lq9) obj2).b);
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
    public final void R(ld2 ld2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() != null) {
            if (bw1Var.wa == null) {
                c89 c89Var = new c89(bw1Var.getParentActivity());
                bw1Var.wa = c89Var;
                bw1Var.m1.addView(c89Var, j0f.e(-1, -1, 48));
            }
            c89 c89Var2 = bw1Var.wa;
            HashMap hashMap = c89Var2.a;
            ArrayList arrayList = c89Var2.c;
            arrayList.clear();
            int i = c89Var2.d;
            nic h = nic.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = sw6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && kh7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = kh7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !uh3.B(j3)) {
                        if (uh3.D(dialog.id)) {
                            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !bjc.v(X1) && !bjc.z(X1) && !bjc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-dialog.id));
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
            String b = c89.b(ld2Var);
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
                b89 b89Var = new b89(c89Var2, ld2Var, arrayList5, new qy8(c89Var2, b, (byte) 20));
                b89Var.setBounds(0, 0, c89Var2.getMeasuredWidth(), c89Var2.getMeasuredHeight());
                b89Var.setCallback(c89Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, b89Var);
                }
            }
        }
    }

    @Override
    public final void R0() {
        bw1 bw1Var = this.a;
        bw1Var.i6();
        UndoView undoView = bw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, bw1Var.l6, null);
    }

    @Override
    public final kw1 S() {
        return this.a.Oc;
    }

    @Override
    public final boolean S1(e97 e97Var) {
        return !this.a.s.containsKey(e97Var);
    }

    @Override
    public final void T(e97 e97Var) {
        this.a.s.put(e97Var, Boolean.TRUE);
    }

    @Override
    public final void T0(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        if (!bw1Var.getMessagesController().h5()) {
            qd qdVar = new qd(3, null, bw1Var.getParentActivity());
            qdVar.q(200L);
            bw1Var.getMessagesController().R0(new tt(this, qdVar, ld2Var, (byte) 10));
            return;
        }
        if (ld2Var.getMessageObject() != null) {
            ld2Var.getMessageObject().t2 = Boolean.FALSE;
        }
        ld2Var.L3();
    }

    @Override
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        er1 er1Var;
        int i;
        yi7 yi7Var;
        e97 messageObject = ld2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            bw1 bw1Var = this.a;
            k11 k11Var = bw1Var.yc;
            if (k11Var != null) {
                k11Var.a(true);
                bw1Var.yc = null;
            }
            if (ld2Var.getMessageObject() == null) {
                bw1Var.yc = null;
                er1Var = null;
            } else {
                er1Var = new er1(bw1Var, ld2Var.getMessageObject().f1(), ld2Var, (byte) 1);
                bw1Var.yc = er1Var;
            }
            i = ((e) this.a).currentAccount;
            o4b v = o4b.v(i, false);
            Objects.requireNonNull(er1Var);
            bp1 bp1Var = new bp1(er1Var, (byte) 10);
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = a.b;
            }
            hvb F = o4b.F();
            if (messageObject != null && context != null) {
                long B0 = e97.B0(messageObject.k);
                int f1 = messageObject.f1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = kh7.s1(v.a).j1(B0);
                tL_inputInvoiceMessage.msg_id = f1;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                JSONObject u = vx0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                yi7Var = new yi7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new zu0(v, messageObject, tL_inputInvoiceMessage, bp1Var, (byte) 23)), (byte) 23);
            } else {
                yi7Var = null;
            }
            if (yi7Var != null) {
                er1Var.b = yi7Var;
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
                    arrayList.add(new e97(messageObject.K1, O5, false, true));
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
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        e97 messageObject;
        if (chat == null) {
            return;
        }
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        if (!aVar.C() && !bw1Var.b8()) {
            if (!z && chat.signature_profiles && (messageObject = ld2Var.getMessageObject()) != null && e97.B0(messageObject.k) != 1271266957) {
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
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        bw1 bw1Var = this.a;
        bw1Var.getSendMessagesHelper().m0(true, ld2Var.getMessageObject(), keyboardInlineButton, null, null, bw1Var);
    }

    @Override
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
        org.telegram.ui.ActionBar.a aVar;
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        boolean z = true;
        if (!aVar.C() && !bw1Var.b8()) {
            if (ld2Var != null && ld2Var.getMessageObject() != null && ld2Var.getMessageObject().r4()) {
                r1(ld2Var, 10);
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
    public final boolean W1(ld2 ld2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        wc0 b;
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
        cd0[] cd0VarArr = new cd0[r2 + 2 + r4];
        cd0VarArr[0] = cd0.d;
        cd0VarArr[1] = cd0.h;
        if (r2 != 0) {
            cd0VarArr[2] = cd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            cd0VarArr[c] = cd0.r;
        }
        TLRPC.UserFull Y1 = bw1Var.getMessagesController().Y1(user.id);
        if (Y1 == null) {
            i = ((e) bw1Var).classGuid;
            b = wc0.b(user, i, cd0VarArr);
        } else {
            b = wc0.c(user, Y1, cd0VarArr);
            if (!bl4.i(b)) {
                i2 = ((e) bw1Var).classGuid;
                b = wc0.b(user, i2, cd0VarArr);
            }
        }
        if (bl4.i(b)) {
            bl4.t().J((ViewGroup) bw1Var.fragmentView, bw1Var.Da, b, new qe(this, ld2Var, user, (byte) 15));
            return true;
        }
        ny5 K = ny5.K(bw1Var, ld2Var);
        K.b(2131232274, ag6.M0(2131747460, null), new Runnable(this) {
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
        K.b(2131232121, ag6.M0(2131745273, null), new no1(this, ld2Var, user, (byte) 7), false);
        K.l(2131232230, ag6.M0(2131748352, null), new Runnable(this) {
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
        K.l(2131232362, ag6.M0(2131753743, null), new Runnable(this) {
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
        K.n0 = true;
        K.d0(0.0f, -pl.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void X0(ld2 ld2Var) {
        e97 e97Var;
        long j;
        int i;
        ArrayList arrayList;
        kg2 kg2Var;
        z87 z87Var;
        int i2;
        bw1 bw1Var = this.a;
        c89 c89Var = bw1Var.wa;
        if (c89Var != null) {
            HashMap hashMap = c89Var.a;
            b89 b89Var = (b89) hashMap.get(c89.b(ld2Var));
            u31 u31Var = null;
            if (b89Var != null) {
                e97Var = b89Var.F;
            } else {
                e97Var = null;
            }
            b89 b89Var2 = (b89) bw1Var.wa.a.get(c89.b(ld2Var));
            if (b89Var2 != null && (i2 = b89Var2.S) != -1) {
                j = b89Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (e97Var != null && j != 0) {
                Activity parentActivity = bw1Var.getParentActivity();
                i = ((e) bw1Var).currentAccount;
                boolean z = false;
                if (!rj.h(parentActivity, i, j, false)) {
                    if (e97Var.d1() != 0 && (z87Var = (z87) bw1Var.P6.f(e97Var.d1())) != null) {
                        arrayList = z87Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = tg4.u(e97Var);
                    }
                    if (j == nic.h(nic.t0).n) {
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
                    u31Var = c41.v(bw1Var.getParentActivity(), bw1Var, null, 1, j2, 1, bw1Var.getThemedColor(lvb.wj), bw1Var.getThemedColor(lvb.yj), 5000, false, kg2Var);
                    u31Var.k = true;
                    u31Var.k(u31Var.e instanceof f31);
                }
            }
            b89 b89Var3 = (b89) hashMap.get(c89.b(ld2Var));
            if (b89Var3 != null) {
                if (u31Var == null) {
                    b89Var3.S = -1;
                    b89Var3.d();
                    return;
                }
                y21 y21Var = u31Var.e;
                if (!(y21Var instanceof b31)) {
                    b89Var3.d();
                    return;
                }
                b31 b31Var = (b31) y21Var;
                b89Var3.X = b31Var;
                b31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = b89Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(b89Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final boolean X1(ld2 ld2Var) {
        e97 messageObject;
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
    public final void Y(int i) {
        CharSequence P2;
        int i2;
        SpannableStringBuilder U2;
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
                String x = ag6.x(bw1Var.getMessagesController().K3, true);
                if (bw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) bw1Var).currentAccount;
                    U2 = pl.U2(ag6.G(gac.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) bw1Var).currentAccount;
                    U2 = pl.U2(ag6.G(gac.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                c41.b0(bw1Var).G(2131624297, 6, U2).k(true);
                bw1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = ag6.x(bw1Var.getMessagesController().K3, true);
                c41 b0 = c41.b0(bw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) pl.U2(ag6.G(bw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    P2 = pl.P2(ag6.M0(2131743564, null), -1, 0, new uu1(this, (byte) 2), null);
                } else if (bw1Var.getMessagesController().K3 <= 0) {
                    P2 = "";
                } else {
                    P2 = pl.P2(ag6.a0(null, null, 2131743563, x2), -1, 0, new uu1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(P2);
                b0.getClass();
                b31 b31Var = new b31(b0.X(), b0.c);
                b31Var.g(2131624297, 36, 36, new String[0]);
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
                b31Var.b.setText(append2);
                b31Var.b.setSingleLine(false);
                b31Var.b.setMaxLines(6);
                b0.b(b31Var, 7000).k(true);
                wx0.APP_ERROR.a();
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
                pl.f3(new uu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final CharacterStyle a0(ld2 ld2Var) {
        bw1 bw1Var;
        int i;
        if (ld2Var.getMessageObject() != null && (i = (bw1Var = this.a).uc) != 0 && i == ld2Var.getMessageObject().f1() && bw1Var.vc == 1) {
            return bw1Var.wc;
        }
        return null;
    }

    @Override
    public final boolean b() {
        org.telegram.ui.ActionBar.a aVar;
        org.telegram.ui.ActionBar.a aVar2;
        boolean z;
        bw1 bw1Var = this.a;
        aVar = ((e) bw1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) bw1Var).actionBar;
            if (!aVar2.C() && !bw1Var.b8()) {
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
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject != null) {
            int a = bp8.a(messageObject);
            boolean a2 = q1e.a(a, 7);
            bw1 bw1Var = this.a;
            if (a2) {
                c41.b0(bw1Var).Q(2131624007, 36, bp8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                bw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                ld2Var.a0(true);
            } else if (bw1Var.getParentActivity() != null) {
                if (bw1Var.C2 == null) {
                    int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ok5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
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
                        float y = ((ld2Var.getY() + kd2Var.b) - pl.M(4.0f)) - bw1Var.R9;
                        bw1Var.F2 = pl.M(13.3f) + kd2Var.a;
                        int A = a10.A(6.0f, kd2Var.b, i3);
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

    @Override
    public final void b2(ld2 ld2Var, float f, float f2) {
        e97 messageObject = ld2Var.getMessageObject();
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
                tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
                qd qdVar = new qd(3, null, bw1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = bw1Var.getMessagesController().n4.H3.f();
                qdVar.setOnCancelListener(new fu0(this, bw1Var.getConnectionsManager().sendRequest(getgroupcall, new go0(this, qdVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                qdVar.q(600L);
                return;
            }
            TLRPC.User user = bw1Var.f;
            if (user != null) {
                boolean J4 = messageObject.J4();
                TLRPC.UserFull userFull = bw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                psc.m(user, J4, i2, bw1Var.getParentActivity(), bw1Var.getMessagesController().Y1(bw1Var.f.id), bw1Var.getAccountInstance());
                return;
            }
            return;
        }
        bw1Var.Y5(ld2Var, true, false, f, f2, messageObject.J3(), false, false);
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
            String p = bjc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(tg4.p(bjc.k(user, false), " "));
                spannableString.setSpan(new yfc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            bw1Var.a0.setFieldText(spannableStringBuilder);
            pl.f3(new uu1(this, (byte) 7), 200L);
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
    public final void d0(e97 e97Var) {
        if (e97.L4(e97Var.k)) {
            this.a.Eb(e97Var, true);
        }
    }

    public final void e(ld2 ld2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        hvb hvbVar;
        TLRPC.User currentUser = ld2Var.getCurrentUser();
        bw1 bw1Var = this.a;
        bw1Var.getUserConfig().f();
        if (pl.E1(bw1Var.getParentActivity()) && (chat = bw1Var.e) != null && currentUser != null && !ne2.V(chat)) {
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
                hvbVar = ((e) bw1Var).resourceProvider;
                crb.b(parentActivity, i, -bw1Var.e.id, currentUser, str2, z6, z7, z3, hvbVar);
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
                tL_channels_getParticipant.channel = kh7.i1(bw1Var.e);
                tL_channels_getParticipant.participant = bw1Var.getMessagesController().j1(currentUser.id);
                bw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new qc((byte) 0), new gg2(this, ld2Var, (byte) 7));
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
            hvbVar = ((e) bw1Var).resourceProvider;
            crb.b(parentActivity2, i, -bw1Var.e.id, currentUser, str2, z62, z72, z3, hvbVar);
        }
    }

    @Override
    public final void e2() {
        this.a.P7();
    }

    public final void f(ld2 ld2Var, boolean z, boolean z2, boolean z3) {
        e97 primaryMessageObject;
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
        bw1Var.ad(primaryMessageObject, false);
        bw1Var.c1 = false;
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
                bw1Var.a0.n1();
            }
        }
    }

    @Override
    public final void g1(ld2 ld2Var, float f, float f2) {
        b89 b89Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        c89 c89Var = this.a.wa;
        if (c89Var != null && (b89Var = (b89) c89Var.a.get(c89.b(ld2Var))) != null) {
            y79[] y79VarArr = b89Var.x;
            RectF rectF = b89Var.r;
            if (b89Var.N) {
                float f4 = (f - rectF.left) + b89Var.V;
                float f5 = (f2 - rectF.top) + b89Var.W;
                int floor = (int) Math.floor((f4 - (pl.M(9.0f) - (pl.M(11.0f) / 2.0f))) / pl.M(53.0f));
                if ((-pl.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = p1f.b(floor, 0, y79VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (b89Var.S != i) {
                    b89Var.a.performHapticFeedback(3, 1);
                    b89Var.S = i;
                    for (int i2 = 0; i2 < y79VarArr.length; i2++) {
                        y79 y79Var = y79VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (y79Var.p != z) {
                            ValueAnimator valueAnimator = y79Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            y79Var.p = z;
                            float f7 = y79Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            y79Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            y79Var.n.addUpdateListener(y79Var);
                            y79Var.n.setInterpolator(a89.a);
                            y79Var.n.start();
                        }
                        y79 y79Var2 = y79VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (y79Var2.m != z2) {
                            ValueAnimator valueAnimator2 = y79Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            y79Var2.m = z2;
                            float f8 = y79Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            y79Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            y79Var2.k.addUpdateListener(y79Var2);
                            y79Var2.k.setInterpolator(a89.a);
                            y79Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void g2(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        bw1Var.Wa.k(ld2Var, bw1Var, true);
        bw1Var.A0.M0(false);
    }

    @Override
    public final void h() {
        a.t();
        boolean z = e21.a;
        a.q();
        l11.u(this.a.getParentActivity(), e21.g);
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

    public final boolean i() {
        bw1 bw1Var = this.a;
        if (!bjc.D(bw1Var.f)) {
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
    public final void i1(ld2 ld2Var) {
        kn8 kn8Var = this.a.Kd;
        if (kn8Var != null && kn8Var.n == ld2Var) {
            kn8Var.x.getClass();
        }
    }

    public final void j(defpackage.ld2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.j(ld2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void j0(ld2 ld2Var) {
        e97 messageObject = ld2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = ag6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = ag6.M0(2131746268, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            e97.d(spannableStringBuilder, false);
            z87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
            bw1 bw1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((w87) arrayList.get(i)).l & 1) != 0) {
                        e97 e97Var = (e97) currentMessagesGroup.d.get(i);
                        if (e97Var != messageObject) {
                            int childCount = bw1Var.A0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = bw1Var.A0.getChildAt(i2);
                                if (childAt instanceof ld2) {
                                    ld2 ld2Var2 = (ld2) childAt;
                                    if (e97Var.T(ld2Var2.getMessageObject())) {
                                        ld2Var = ld2Var2;
                                    }
                                }
                            }
                            messageObject = e97Var;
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
    public final boolean j1() {
        bw1 bw1Var = this.a;
        if (bw1Var.m1.getMeasuredWidth() > bw1Var.m1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
        f(ld2Var, z, true, z2);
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
    public final boolean k1(e97 e97Var) {
        ku1 ku1Var;
        bw1 bw1Var = this.a;
        if (bw1Var.Fb == 0 || e97Var.f1() != bw1Var.Fb || e97.B0(e97Var.k) != bw1Var.l6 || bw1Var.g4 != 0) {
            if ((e97.B0(e97Var.k) == 1271266957 || ((ku1Var = bw1Var.D0) != null && ku1Var.O)) && bw1Var.g4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean k2(int i) {
        boolean z;
        zo5 zo5Var;
        zo5 zo5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        bw1 bw1Var = this.a;
        z = ((e) bw1Var).inPreviewMode;
        if (z && bw1Var.ia) {
            zo5Var = ((e) bw1Var).parentLayout;
            if (zo5Var != null) {
                zo5Var2 = ((e) bw1Var).parentLayout;
                ((ActionBarLayout) zo5Var2).p();
            }
            return true;
        }
        return !b();
    }

    @Override
    public final void l(ld2 ld2Var) {
        bw1 bw1Var = this.a;
        bw1Var.getNotificationCenter().k(rt7.q3, Long.valueOf(bw1Var.l6), ld2Var);
    }

    @Override
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        bw1 bw1Var = this.a;
        if (!bw1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) nob.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (bw1Var.getParentActivity() != null) {
                if (bw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || nob.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        ly0 ly0Var = new ly0(1, (hvb) bw1Var.Da, (Context) bw1Var.getParentActivity(), false);
                        ly0Var.F();
                        ly0Var.O = str;
                        ly0Var.P = false;
                        ly0Var.Q = true;
                        CharSequence[] charSequenceArr = {ag6.M0(2131751724, null)};
                        wh whVar = new wh(bw1Var, str, (byte) 3);
                        ly0Var.L = charSequenceArr;
                        ly0Var.K = whVar;
                        bw1Var.showDialog(ly0Var);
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
    public final boolean l1(ld2 ld2Var, int i) {
        bw1 bw1Var = this.a;
        if (bw1Var.uc != 0 && ld2Var.getMessageObject() != null && bw1Var.uc == ld2Var.getMessageObject().f1() && bw1Var.vc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        gn1 gn1Var;
        kg2 kg2Var;
        boolean z;
        hvb hvbVar;
        long j;
        b5a b5aVar;
        int i;
        boolean z2;
        int i2;
        c5a c5aVar;
        int i3;
        float f;
        ok5 ok5Var;
        int i4;
        t02 t02Var;
        boolean z3;
        long j2;
        t02 t02Var2;
        ArrayList arrayList = null;
        if (!e97Var.S4() && !e97Var.g4()) {
            if (!e97.R4(e97Var.k) && !e97Var.h4()) {
                if (e97Var.J3()) {
                    MediaController z4 = MediaController.z();
                    ArrayList G = this.a.D0.G();
                    bw1 bw1Var = this.a;
                    long j3 = bw1Var.d7;
                    boolean z5 = !bw1Var.D0.O;
                    if (bw1Var.x4) {
                        long c = bw1Var.c();
                        z3 = z5;
                        j2 = c;
                    } else {
                        z3 = z5;
                        j2 = 0;
                    }
                    boolean q0 = z4.q0(G, e97Var, j3, z3, null, j2);
                    if (q0 && (t02Var2 = this.a.c4) != null) {
                        t02Var2.a(e97Var, "open_media", gd4.f(e97Var), null, true);
                    }
                    return q0;
                }
            } else {
                boolean V = MediaController.z().V(e97Var);
                MediaController z6 = MediaController.z();
                if (V) {
                    arrayList = this.a.j6(e97Var, false);
                }
                z6.u0(arrayList, false);
                if (V && (t02Var = this.a.c4) != null) {
                    t02Var.a(e97Var, "open_media", gd4.f(e97Var), null, true);
                }
                return V;
            }
        } else {
            d5a d5aVar = this.a.ya;
            if (d5aVar == null || d5aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!e97Var.P3()) {
                            c41.b0(this.a).w(2131232819, ag6.M0(2131743106, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new d5a(this.a.getParentActivity());
                d5a d5aVar2 = this.a.ya;
                if (!e97Var.P3()) {
                    gn1Var = this.a.Eb(e97Var, true);
                } else {
                    gn1Var = null;
                }
                if (!e97Var.P3()) {
                    kg2Var = this.a.Db(e97Var);
                } else {
                    kg2Var = null;
                }
                Activity activity = d5aVar2.a;
                b5a b5aVar2 = d5aVar2.c;
                d5aVar2.Y = gn1Var;
                d5aVar2.Z = kg2Var;
                c5a c5aVar2 = d5aVar2.O;
                if (c5aVar2 != null) {
                    b5aVar2.removeView(c5aVar2);
                    d5aVar2.O = null;
                }
                d5aVar2.P = ld2Var;
                e97 messageObject = ld2Var.getMessageObject();
                d5aVar2.N = messageObject;
                if (messageObject != null && messageObject.h4()) {
                    z = true;
                } else {
                    z = false;
                }
                d5aVar2.T = z;
                ld2 ld2Var2 = d5aVar2.P;
                if (ld2Var2 != null) {
                    hvbVar = ld2Var2.getResourcesProvider();
                } else {
                    hvbVar = null;
                }
                d5aVar2.M = hvbVar;
                if (d5aVar2.P != null) {
                    d5aVar2.U = 0.0f;
                    d5aVar2.V = ld2Var.n;
                    if (ld2Var.getParent() instanceof View) {
                        View view = (View) ld2Var.getParent();
                        d5aVar2.U = view.getY() + d5aVar2.U;
                        d5aVar2.V = view.getY() + d5aVar2.V;
                    }
                    int width = d5aVar2.P.getWidth();
                    int height = d5aVar2.P.getHeight();
                    if (d5aVar2.T) {
                        height = Math.min(pl.M(360.0f), Math.min(width, pl.q.y));
                    }
                    d5aVar2.L = height - d5aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / pl.p);
                    j = 0;
                    int i5 = height;
                    b5aVar = b5aVar2;
                    c5a c5aVar3 = new c5a(d5aVar2, d5aVar2.getContext(), nic.t0, d5aVar2.P.getResourcesProvider(), width, i5);
                    d5aVar2.O = c5aVar3;
                    d5aVar2.P.t0(c5aVar3);
                    d5aVar2.O.s0(d5aVar2.P);
                    d5aVar2.O.setDelegate(new arf((byte) 25));
                    c5a c5aVar4 = d5aVar2.O;
                    e97 e97Var2 = d5aVar2.N;
                    z87 currentMessagesGroup = d5aVar2.P.getCurrentMessagesGroup();
                    ld2 ld2Var3 = d5aVar2.P;
                    c5aVar4.z3(e97Var2, currentMessagesGroup, ld2Var3.G, ld2Var3.F, false, false);
                    if (!d5aVar2.T) {
                        m50 m50Var = new m50();
                        d5aVar2.W = m50Var;
                        c5a c5aVar5 = d5aVar2.O;
                        m50Var.i = c5aVar5;
                        c5aVar5.Mc = m50Var;
                        if (c5aVar5.getSeekBarWaveform() != null) {
                            q5a seekBarWaveform = d5aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = d5aVar2.s;
                            ld2 ld2Var4 = seekBarWaveform.n;
                            if (ld2Var4 != null) {
                                ld2Var4.invalidate();
                            }
                        }
                    }
                    d5aVar2.I = false;
                    b5aVar.addView(d5aVar2.O, new FrameLayout.LayoutParams(d5aVar2.P.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    b5aVar = b5aVar2;
                    i = 360;
                }
                TextureView textureView = d5aVar2.Q;
                if (textureView != null) {
                    b5aVar.removeView(textureView);
                    d5aVar2.Q = null;
                }
                if (d5aVar2.T) {
                    d5aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    d5aVar2.Q = textureView2;
                    b5aVar.addView(textureView2, 0, j0f.c(i, i));
                }
                bnc bncVar = MediaController.z().j0;
                if (bncVar != null) {
                    bncVar.f0();
                }
                bnc bncVar2 = d5aVar2.x;
                if (bncVar2 != null) {
                    bncVar2.f0();
                    d5aVar2.x.l0();
                    d5aVar2.x = null;
                }
                ld2 ld2Var5 = d5aVar2.P;
                if (ld2Var5 != null && ld2Var5.getMessageObject() != null) {
                    ze4.H(d5aVar2.P.getMessageObject().K1);
                    File K = ze4.K(d5aVar2.P.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        ze4.H(d5aVar2.P.getMessageObject().K1);
                        K = ze4.O(d5aVar2.P.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && d5aVar2.P.getMessageObject().k.attachPath != null) {
                        K = new File(d5aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        bnc bncVar3 = new bnc();
                        d5aVar2.x = bncVar3;
                        bncVar3.K = new vp8(d5aVar2, (byte) 14);
                        if (d5aVar2.W != null) {
                            bncVar3.L = new e59(d5aVar2, (byte) 11);
                        }
                        if (d5aVar2.T) {
                            bncVar3.z0(d5aVar2.Q);
                        }
                        d5aVar2.x.i0(Uri.fromFile(K), "other");
                        d5aVar2.x.g0();
                        gv3 gv3Var = d5aVar2.F;
                        if (gv3Var != null) {
                            gv3Var.s = d5aVar2.x;
                            gv3Var.a();
                        }
                    }
                    bw1 bw1Var2 = this.a;
                    bw1Var2.showDialog(bw1Var2.ya);
                    return false;
                }
                ok5 ok5Var2 = d5aVar2.y;
                if (ok5Var2 != null) {
                    b5aVar.removeView(ok5Var2);
                    d5aVar2.y = null;
                }
                e97 e97Var3 = d5aVar2.N;
                if (e97Var3 != null && e97Var3.P3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                e97 e97Var4 = d5aVar2.N;
                if (e97Var4 != null && e97.B0(e97Var4.k) != nic.h(d5aVar2.N.K1).e()) {
                    ok5 ok5Var3 = new ok5(activity, 3);
                    d5aVar2.y = ok5Var3;
                    ok5Var3.q(true);
                    if (z2) {
                        long B0 = e97.B0(d5aVar2.N.k);
                        int i6 = (B0 > j ? 1 : (B0 == j ? 0 : -1));
                        e97 e97Var5 = d5aVar2.N;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User X1 = kh7.s1(e97Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = bjc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = kh7.s1(e97Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        ok5 ok5Var4 = d5aVar2.y;
                        if (d5aVar2.T) {
                            i4 = 2131743186;
                        } else {
                            i4 = 2131743107;
                        }
                        ok5Var4.u(pl.U2(ag6.a0(null, null, i4, str)));
                    } else {
                        ok5 ok5Var5 = d5aVar2.y;
                        if (d5aVar2.T) {
                            i3 = 2131743187;
                        } else {
                            i3 = 2131743108;
                        }
                        ok5Var5.u(pl.U2(ag6.M0(i3, null)));
                    }
                    d5aVar2.y.r(12.0f);
                    ok5 ok5Var6 = d5aVar2.y;
                    if (!z2 && !d5aVar2.P.G) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    ok5Var6.setPadding(pl.M(f), 0, 0, 0);
                    boolean z7 = d5aVar2.T;
                    ok5 ok5Var7 = d5aVar2.y;
                    if (z7) {
                        ok5Var7.p(0.5f, 0.0f);
                        ok5Var = d5aVar2.y;
                        ok5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ok5Var7.p(0.0f, pl.M(34.0f));
                        ok5Var = d5aVar2.y;
                        ok5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ok5Var.v(14.0f);
                    ok5 ok5Var8 = d5aVar2.y;
                    ok5Var8.h = ok5.a(ok5Var8.getText(), d5aVar2.y.getTextPaint());
                    boolean z8 = d5aVar2.T;
                    ok5 ok5Var9 = d5aVar2.y;
                    ld2 ld2Var6 = d5aVar2.P;
                    if (z8) {
                        b5aVar.addView(ok5Var9, j0f.d((int) ((ld2Var6.getWidth() / pl.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((d5aVar2.P.getHeight() + d5aVar2.L) / pl.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        b5aVar.addView(ok5Var9, j0f.d((int) ((ld2Var6.getWidth() / pl.p) * 0.6f), 150.0f, 17, ((((d5aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + d5aVar2.P.getBoundsLeft()) / pl.p) + 1.0f, ((-75.0f) - ((d5aVar2.P.getHeight() / pl.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    d5aVar2.y.w();
                }
                TextView textView = d5aVar2.E;
                if (textView != null) {
                    b5aVar.removeView(textView);
                    d5aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                d5aVar2.E = textView2;
                textView2.setTextColor(-1);
                d5aVar2.E.setTypeface(pl.o());
                boolean o = lvb.I.o();
                TextView textView3 = d5aVar2.E;
                if (o) {
                    textView3.setBackground(lvb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(lvb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                d5aVar2.E.setPadding(pl.M(12.0f), pl.M(6.0f), pl.M(12.0f), pl.M(6.0f));
                x6f.a(d5aVar2.E);
                TextView textView4 = d5aVar2.E;
                if (z2) {
                    i2 = 2131743112;
                } else {
                    i2 = 2131743109;
                }
                textView4.setText(ag6.M0(i2, null));
                d5aVar2.E.setOnClickListener(new z4a(d5aVar2, (byte) 1));
                b5aVar.addView(d5aVar2.E, j0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (c5aVar = d5aVar2.O) != null && c5aVar.getMessageObject() != null && d5aVar2.O.getMessageObject().k != null) {
                    d5aVar2.O.getMessageObject().k.media_unread = false;
                    d5aVar2.O.invalidate();
                }
                bw1 bw1Var22 = this.a;
                bw1Var22.showDialog(bw1Var22.ya);
                return false;
            }
        }
        return false;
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
    public final void m1(ld2 ld2Var, boolean z) {
        f(ld2Var, z, false, false);
    }

    @Override
    public final void m2() {
        bw1 bw1Var = this.a;
        if (bw1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", bw1Var.l6);
            bundle.putInt("start_from", 10);
            bw1Var.presentFragment(new pq6(bundle, bw1Var.p1.getSharedMediaPreloader()));
            return;
        }
        c41.b0(bw1Var).Q(2131624213, 36, pl.P2(ag6.H(',', "UnlockSimilarChannelsPremium", bw1Var.getMessagesController().n4.c2.f()), -1, 0, new uu1(this, (byte) 4), null)).j();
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
                    if (ps0.f0(i3, user.id) != null) {
                        bw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) bw1Var).currentAccount;
                    ps0 f0 = ps0.f0(i, user.id);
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
                pl.i3(parentActivity, i2);
                bw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
        e97 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        bw1 bw1Var = this.a;
        ok5 ok5Var = bw1Var.P1;
        if (ok5Var != null) {
            ok5Var.f(true);
        }
        if (bw1Var.getParentActivity() != null && (messageObject = ld2Var.getMessageObject()) != null && (S0 = messageObject.S0()) != null && S0.country != null) {
            try {
                str = new Locale("", S0.country).getDisplayCountry(ag6.D0().y);
            } catch (Exception e) {
                ef4.g(e, true);
                str = S0.country;
            }
            ok5 ok5Var2 = new ok5(bw1Var.getParentActivity(), 3);
            ok5Var2.q(true);
            ok5Var2.L = Layout.Alignment.ALIGN_NORMAL;
            ok5Var2.d = -1L;
            ok5Var2.U = true;
            ok5Var2.e = true;
            ok5Var2.r(12.0f);
            bw1Var.P1 = ok5Var2;
            ok5Var2.r0 = new kk1(this, ok5Var2, (byte) 22);
            ok5Var2.u(pl.U2(ag6.a0(null, null, 2131750805, str)));
            bw1Var.P1.l(bw1Var.L);
            bw1Var.m1.addView(bw1Var.P1, j0f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            bw1Var.m1.post(new br1(this, ld2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final ntb n2() {
        return this.a.w9;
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
        wc0 wc0Var;
        int i9;
        int i10;
        cd0 cd0Var;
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
        cd0[] cd0VarArr = new cd0[i3 + 1 + i + i2];
        cd0VarArr[0] = cd0.d;
        if (i3 != 0) {
            if (chat.broadcast) {
                cd0Var = cd0.e;
            } else {
                cd0Var = cd0.f;
            }
            cd0VarArr[1] = cd0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            cd0VarArr[i4] = cd0.n;
            i4++;
        }
        if (i2 != 0) {
            cd0VarArr[i4] = cd0.r;
        }
        TLRPC.ChatFull N0 = bw1Var.getMessagesController().N0(chat.id);
        if (N0 == null) {
            i5 = ((e) bw1Var).classGuid;
            lr5 m = lr5.m(nic.t0, 0, chat);
            lr5 m2 = lr5.m(nic.t0, 1, chat);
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
            wc0Var = new wc0(m, m2, null, str, null, null, bitmapDrawable, chat, cd0VarArr, new yc0(i5, rt7.V, chat));
        } else {
            wc0Var = wc0.a(chat, N0, cd0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (bl4.i(wc0Var)) {
            bl4.t().J((ViewGroup) bw1Var.fragmentView, bw1Var.Da, wc0Var, new qe(this, chat, ld2Var, (byte) 16));
            return true;
        }
        ny5 K = ny5.K(bw1Var, ld2Var);
        K.b(2131232274, ag6.M0(2131747460, str2), new xu1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232096;
            i10 = 2131747485;
        } else {
            i9 = 2131232121;
            i10 = 2131747473;
        }
        K.l(i9, ag6.M0(i10, str2), new no1(this, ld2Var, chat, (byte) 8), i6);
        K.l(2131232230, ag6.M0(2131748352, str2), new xu1(this, chat, (byte) 2), i7);
        K.l(2131232362, ag6.M0(2131753743, str2), new xu1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.n0 = true;
        K.d0(0.0f, -pl.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void o1(b97 b97Var) {
        StaticLayout staticLayout = b97Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = b97Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new zl2(b97Var.L, charSequence, false), 0, spannableString.length(), 33);
            pl.g(spannableString);
            c41.b0(this.a).i(ag6.M0(2131751979, null)).j();
        }
    }

    @Override
    public final void o2(ld2 ld2Var) {
        this.a.La(ld2Var);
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
        hvb hvbVar;
        hvb hvbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        e97 messageObject = ld2Var.getMessageObject();
        TLRPC.MessageMedia n1 = e97.n1(messageObject);
        if (messageMedia != null && messageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                v1(ld2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            bw1 bw1Var = this.a;
            if (geoPoint != null) {
                if (pl.J1(bw1Var)) {
                    gh6 gh6Var = new gh6(3);
                    hvbVar2 = ((e) bw1Var).resourceProvider;
                    gh6Var.setResourceProvider(hvbVar2);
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
                    gh6Var.V0 = false;
                    gh6Var.G0(new e97(nic.t0, tL_message, false, false));
                    bw1Var.presentFragment(gh6Var);
                }
            } else if (e97.O2(messageMedia.document)) {
                oy2.e().m(bw1Var.getParentActivity());
                oy2.e().l(new jv1(this, tL_messageMediaPoll, pollAnswer, ld2Var));
                oy2 e = oy2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (e97.I2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                e97 messageObject2 = ld2Var.getMessageObject();
                hvbVar = ((e) bw1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, hvbVar, 200);
            } else if (e97.K3(messageMedia.document)) {
                e97 e97Var = MediaController.z().v0;
                if (MediaController.z().H(messageObject) && e97Var != null) {
                    boolean z3 = e97Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.z().G()) {
                            MediaController.z().V(e97Var);
                            return;
                        } else {
                            MediaController.z().U(e97Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message O5 = bw1.O5(message);
                O5.media = messageMedia;
                O5.attachPath = vn8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) bw1Var).currentAccount;
                e97 e97Var2 = new e97(i8, O5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                e97Var2.m0 = z;
                arrayList.add(e97Var2);
                if (MediaController.z().H(messageObject)) {
                    MediaController.z().m(false, true, false, false);
                }
                MediaController.z().q0(arrayList, e97Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !e97.K4(document5)) {
                    i6 = ((e) bw1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    bg4 bg4Var = new bg4(i6, messageObject, document6, vn8.c(i, messageObject.k));
                    if (bg4Var.g) {
                        ze4.H(i6).g(document6);
                        bg4Var.a();
                        ld2Var.Z();
                        return;
                    } else if (!bg4Var.f) {
                        ze4.H(i6).Z(document6, messageObject, 2, 0);
                        bg4Var.a();
                        ld2Var.Z();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message O52 = bw1.O5(message2);
                        O52.media = messageMedia;
                        O52.attachPath = vn8.c(i, message2);
                        i7 = ((e) bw1Var).currentAccount;
                        e97 e97Var3 = new e97(i7, O52, false, true);
                        if (e97.y(messageMedia.document)) {
                            PhotoViewer.r0().T1(null, bw1Var, bw1Var.Da);
                            PhotoViewer r0 = PhotoViewer.r0();
                            if (e97Var3.D != 0) {
                                j = bw1Var.l6;
                                j2 = bw1Var.d7;
                                j3 = bw1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            r0.l1(e97Var3, bw1Var, j, j2, j3, bw1Var.fb);
                            return;
                        }
                        try {
                            pl.t2(e97Var3, bw1Var.getParentActivity(), bw1Var.Da, false);
                            return;
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                            bw1Var.F4(e97Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || e97.K4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message O53 = bw1.O5(message3);
                    O53.media = messageMedia3;
                    O53.attachPath = vn8.c(-2, message3);
                    i5 = ((e) bw1Var).currentAccount;
                    arrayList3.add(new e97(i5, O53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || e97.K4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message O54 = bw1.O5(message3);
                    O54.media = messageMedia2;
                    O54.attachPath = vn8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    O54.message = pollResults2.solution;
                    O54.entities = pollResults2.solution_entities;
                    i4 = ((e) bw1Var).currentAccount;
                    arrayList3.add(new e97(i4, O54, false, true));
                    arrayList2.add(-3);
                }
                n0c.b(tL_messageMediaPoll.poll, bw1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || e97.K4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message O55 = bw1.O5(message3);
                        O55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        O55.message = tL_textWithEntities2.text;
                        O55.entities = tL_textWithEntities2.entities;
                        O55.attachPath = vn8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) bw1Var).currentAccount;
                        arrayList3.add(new e97(i3, O55, false, true));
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
    public final void r() {
        this.a.Dc();
    }

    @Override
    public final void r0() {
        ld2 ld2Var;
        e97 messageObject;
        tm m;
        bw1 bw1Var = this.a;
        if (!bw1Var.A3 && !tla.v0 && bw1Var.A0 != null && bw1Var.getParentActivity() != null && bw1Var.fragmentView != null) {
            ok5 ok5Var = bw1Var.I2;
            if (ok5Var != null) {
                if (ok5Var.W) {
                    return;
                }
            } else {
                int indexOfChild = bw1Var.m1.indexOfChild(bw1Var.U);
                if (indexOfChild != -1) {
                    ok5 x4 = bw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    bw1Var.I2 = x4;
                    x4.d = 10000L;
                    x4.m(bw1Var.getParentActivity().getResources().getDrawable(2131232819).mutate());
                    bw1Var.I2.u(ag6.M0(2131753747, null));
                } else {
                    return;
                }
            }
            int childCount = bw1Var.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = bw1Var.A0.getChildAt(i);
                if ((childAt instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && e97.L4(messageObject.k) && (m = ld2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !bw1Var.I2.W) {
                    ImageReceiver photoImage = ld2Var.getPhotoImage();
                    float w7 = bw1Var.w7(ld2Var, photoImage.M0);
                    float f = photoImage.O0;
                    View view = (View) ld2Var.getParent();
                    float w72 = bw1Var.w7(ld2Var, -ld2Var.getTop());
                    if (w7 <= pl.M(80.0f)) {
                        continue;
                    } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        bw1Var.fc = ld2Var;
                        ok5 ok5Var2 = bw1Var.I2;
                        ok5Var2.r0 = new ho1(bw1Var, (byte) 10);
                        ok5Var2.x(bw1Var.v7(ld2Var, ld2Var.getNoSoundIconCenterX()), w7, true);
                        tla.C(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void r1(ld2 ld2Var, int i) {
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
        e97 messageObject = ld2Var.getMessageObject();
        boolean z2 = false;
        ev1 ev1Var = null;
        ev1 ev1Var2 = null;
        File file = null;
        ev1 ev1Var3 = null;
        ev1 ev1Var4 = null;
        if (i == 19) {
            k11 k11Var = this.a.yc;
            if (k11Var != null) {
                k11Var.a(true);
            }
            bw1 bw1Var = this.a;
            if (ld2Var.getMessageObject() != null) {
                ev1Var2 = new ev1(this, ld2Var, (byte) 2);
            }
            bw1Var.yc = ev1Var2;
            bw1 bw1Var2 = this.a;
            final k11 k11Var2 = bw1Var2.yc;
            final Activity parentActivity = bw1Var2.getParentActivity();
            final hvb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            k11Var2.d();
            k11Var2.b = new sn0(atomicBoolean, (byte) 0);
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
            final String b = wn0.b(messageObject);
            TLRPC.Chat M02 = kh7.s1(nic.t0).M0(Long.valueOf(-messageObject.a1()));
            if (M02 != null && ne2.V(M02)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            mo0.e(messageObject, new fkc(atomicBoolean, k11Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final k11 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final hvb g;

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
                        hvb hvbVar = this.g;
                        if (z3) {
                            wn0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, hvbVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            wn0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, hvbVar);
                        }
                    }
                }
            }, new ln0(atomicBoolean, k11Var2, (byte) 0));
        } else if (i == 21) {
            a.t();
            boolean z3 = e21.a;
            a.q();
            l11.u(this.a.getParentActivity(), e21.g);
        } else if (i == 84) {
            this.a.Ka(ld2Var);
        } else if (i == 80) {
            bw1 bw1Var3 = this.a;
            dn dnVar = jp8.H1;
            if (bw1Var3.getParentActivity() != null) {
                bw1Var3.showDialog(new jp8(bw1Var3.getContext(), bw1Var3.getCurrentAccount(), messageObject, bw1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                t02 t02Var = this.a.c4;
                if (t02Var != null) {
                    String str = webPage2.url;
                    od4 od4Var = t02Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(od4Var.a) || uptimeMillis - od4Var.b >= 1000) {
                        od4Var.a = str;
                        od4Var.b = uptimeMillis;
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
                user2 = kh7.s1(i5).X1(Long.valueOf(j2));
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
                    File h1 = pl.h1();
                    h1.mkdirs();
                    file = new File(h1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                bw1Var4.showDialog(new zd8(bw1Var4, null, user2, null, file, nd8.i(str2, false), str4, str5, bw1Var4.Da));
            } catch (Exception e) {
                ef4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new bw1(wx6.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = kh7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    M0 = messageObject.Z1.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = wub.l(new StringBuilder("+"), user.phone, nd8.g());
                } else {
                    String str6 = e97.o1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = nd8.g().f(str6);
                    } else {
                        M0 = ag6.M0(2131747506, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new yv2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.r4()) {
                this.a.Y9(messageObject, false, false);
                if (messageObject.T0 != null) {
                    k11 k11Var3 = this.a.yc;
                    if (k11Var3 != null) {
                        k11Var3.a(true);
                    }
                    bw1 bw1Var5 = this.a;
                    if (ld2Var.getMessageObject() != null) {
                        ev1Var3 = new ev1(this, ld2Var, (byte) 4);
                    }
                    bw1Var5.yc = ev1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    bw1 bw1Var6 = this.a;
                    l11.t(parentActivity2, parse, true, false, false, bw1Var6.yc, null, false, bw1Var6.getMessagesController().n4.L2.f, false, false);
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
                            storyItem.dialogId = uh3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, udb.a(this.a.A0));
                            return;
                        }
                    }
                }
                if (!this.a.ta(webPage3.url, ld2Var, null, messageObject.f1(), 2)) {
                    k11 k11Var4 = this.a.yc;
                    if (k11Var4 != null) {
                        k11Var4.a(true);
                    }
                    bw1 bw1Var7 = this.a;
                    if (ld2Var.getMessageObject() != null) {
                        ev1Var4 = new ev1(this, ld2Var, (byte) 5);
                    }
                    bw1Var7.yc = ev1Var4;
                    l11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.yc, null, false, true, false, false);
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
                k11 k11Var5 = this.a.yc;
                if (k11Var5 != null) {
                    k11Var5.a(true);
                }
                bw1 bw1Var8 = this.a;
                if (ld2Var.getMessageObject() != null) {
                    ev1Var = new ev1(this, ld2Var, (byte) 3);
                }
                bw1Var8.yc = ev1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (sw6.d0(i2).q0(group) == null) {
                        this.a.yc.d();
                        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.yc.b = new he(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new r91((byte) 1, this, z2)), (byte) 21);
                        return;
                    }
                }
                l11.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.yc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final boolean s0(defpackage.ld2 r44, org.telegram.tgnet.TLRPC.PollAnswer r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv1.s0(ld2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
        f(ld2Var, z, false, z2);
    }

    @Override
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        bw1 bw1Var = this.a;
        if (!bjc.w(bw1Var.f)) {
            TLRPC.Chat chat = bw1Var.e;
            if (chat != null && !ne2.V(chat) && (C0 = bw1Var.getMessagesController().C0(bw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = bw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return ag6.M0(2131743618, null);
            }
        }
        return null;
    }

    @Override
    public final void t0(ld2 ld2Var, long j) {
        Bundle k = wx6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, ld2Var.getMessageObject(), null)) {
            eVar.presentFragment(new bw1(k));
        }
    }

    @Override
    public final void u(ld2 ld2Var, float f, float f2) {
        bw1 bw1Var = this.a;
        bw1Var.Y5(ld2Var, false, false, f, f2, true, false, false);
        bw1Var.A0.getClass();
        bw1Var.Fc(RecyclerView.S(ld2Var));
    }

    @Override
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            bw1 bw1Var = this.a;
            nx3.D0(bw1Var, e97Var, bw1Var.fb, str2, str3, str4, str, i, i2, -1, bw1Var.X7());
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    @Override
    public final boolean v0(ld2 ld2Var) {
        int i;
        e97 messageObject;
        TLRPC.Message message;
        if (ld2Var != null) {
            bw1 bw1Var = this.a;
            if (bw1Var.getParentActivity() != null) {
                i = ((e) bw1Var).currentAccount;
                if (kh7.s1(i).E4() && (messageObject = ld2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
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
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        hv1 hv1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && l11.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        bw1 bw1Var = this.a;
        t02 t02Var = bw1Var.c4;
        if (t02Var != null) {
            t02Var.b(ld2Var.getMessageObject(), str);
        }
        k11 k11Var = bw1Var.yc;
        if (k11Var != null) {
            k11Var.a(true);
        }
        if (ld2Var.getMessageObject() == null) {
            hv1Var = null;
        } else {
            hv1Var = new hv1(this, ld2Var);
        }
        bw1Var.yc = hv1Var;
        if (!z2 && !l11.g(parse, false, null)) {
            rj.o0(bw1Var, str, true, true, true, !z2, bw1Var.yc, webPage, bw1Var.Da);
        } else {
            l11.t(bw1Var.getParentActivity(), parse, true, true, false, bw1Var.yc, null, false, true, false, false);
        }
    }

    @Override
    public final void w1(ld2 ld2Var) {
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final boolean x1() {
        bw1 bw1Var = this.a;
        if (bw1Var.m1.getKeyboardHeight() + bw1Var.Na >= pl.M(20.0f)) {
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
        kh7 messagesController = bw1Var.getMessagesController();
        long j2 = bw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        lm6 lm6Var = (lm6) messagesController.s1.f(j2);
        if (lm6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) lm6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        ah7 ah7Var;
        Integer num;
        lr5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        bw1 bw1Var = this.a;
        if (isEmpty) {
            i = ((e) bw1Var).currentAccount;
            zr8 zr8Var = new zr8(bw1Var, i, user, null, null, bw1Var.Da);
            ld2Var.getLocationOnScreen(new int[2]);
            zr8Var.m2 = ld2Var.getNameStatusX();
            zr8Var.n2 = ld2Var.getNameStatusY();
            zr8Var.q2 = ld2Var.getScaleX();
            zr8Var.o2 = ld2Var.getLeft();
            zr8Var.p2 = ld2Var.getTop();
            zr8Var.r2 = ld2Var;
            int f = bjc.f(user);
            if (f >= 7) {
                i2 = ((e) bw1Var).currentAccount;
                bh7 bh7Var = kh7.s1(i2).H3;
                if (bh7Var != null) {
                    ah7Var = bh7Var.d(f);
                } else {
                    ah7Var = null;
                }
                if (ah7Var != null) {
                    num = Integer.valueOf(ah7Var.f());
                } else {
                    num = null;
                }
                zr8Var.l2 = num;
            } else {
                zr8Var.l2 = Integer.valueOf(bw1Var.getThemedColor(lvb.r8[f]));
            }
            cm cmVar = ld2Var.Ga;
            if (cmVar != null && (cmVar.f[0] instanceof em)) {
                zr8Var.q2 *= 0.95f;
                if (document != null) {
                    bf0 bf0Var = new bf0(bw1Var.getParentActivity());
                    pnb d = nr3.d(document.thumbs, lvb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = ze4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = lr5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && e97.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = lr5.b(document);
                        str2 = "160_160";
                    }
                    lr5 lr5Var = b;
                    String str3 = str2;
                    bf0Var.setLayerNum(7);
                    bf0Var.setRoundRadius(pl.M(4.0f));
                    bf0Var.k(lr5Var, str3, lr5.c(x, document), "140_140", d, document);
                    if (e97.C4(document)) {
                        Integer num2 = zr8Var.l2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = bw1Var.getThemedColor(lvb.v6);
                        }
                        bf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        zr8Var.t2 = e97.j1(document);
                    } else {
                        zr8Var.t2 = e97.j1(document);
                    }
                    zr8Var.s2 = bf0Var;
                    zr8Var.v2 = true;
                }
            }
            bw1Var.showDialog(zr8Var);
            return;
        }
        l11.u(bw1Var.getParentActivity(), "https://" + bw1Var.getMessagesController().P2 + "/nft/" + str);
    }

    @Override
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        e97 messageObject = ld2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = gr0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            bw1 bw1Var = this.a;
            if (b == 1) {
                long n = uh3.n(message.from_id);
                y0 y0Var = new y0(this, message, (byte) 28);
                Pattern pattern = rj.a;
                Activity parentActivity = bw1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = ag6.M0(2131743981, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = pl.U2(ag6.a0(null, null, 2131743980, kh7.s1(nic.t0).A1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                jwb.X(editText, lvb.G6, null);
                editText.setHint(ag6.M0(2131743979, null));
                jwb.D(editText, lvb.H6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(lvb.T(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new ij(parentActivity)});
                if (ag6.a0) {
                    i3 = pl.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = pl.M(8.0f);
                if (ag6.a0) {
                    M = 0;
                } else {
                    M = pl.M(24.0f);
                }
                editText.setPadding(i3, M2, M, pl.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(ag6.M0(2131751561, null), new o(y0Var, editText, (byte) 4));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                qdVar.O = new ef(editText, (byte) 0);
                frameLayout.addView(editText, j0f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                pl.f3(new c1(editText, (byte) 11), 100L);
                bw1Var.showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    jwb.X(textView, lvb.q7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) bw1Var).currentAccount;
                    boolean A = ne2.A(i, bw1Var.e, 24);
                    if (A) {
                        i2 = ((e) bw1Var).currentAccount;
                        ne2.A(i2, bw1Var.e, 5);
                    }
                    tg tgVar = new tg(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    bw1Var.s5(tgVar, wj.m(starsAmount), !A);
                }
            } else if (b == 3) {
                bw1Var.Y5(ld2Var, true, false, ld2Var.getLastTouchX(), ld2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                bw1Var.g2.k(messageObject.Z1(), true);
            }
        }
    }
}
