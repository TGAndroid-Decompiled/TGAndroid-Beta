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
public final class mv1 implements gd2 {
    public final cw1 a;

    public mv1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override
    public final void A(md2 md2Var) {
        u87 messageObject;
        if (md2Var != null && (messageObject = md2Var.getMessageObject()) != null && messageObject.k != null) {
            int f1 = messageObject.f1();
            cw1 cw1Var = this.a;
            if (cw1Var.pc != f1 || cw1Var.qc != 7) {
                TLRPC.InputPeer j1 = cw1Var.getMessagesController().j1(u87.B0(messageObject.k));
                TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
                getrichmessage.peer = j1;
                getrichmessage.id = f1;
                k11 k11Var = cw1Var.tc;
                if (k11Var != null) {
                    k11Var.a(true);
                    cw1Var.tc = null;
                }
                fr1 fr1Var = new fr1(cw1Var, f1, md2Var, (byte) 2);
                fr1Var.b = new lk1(cw1Var, r3, (byte) 14);
                cw1Var.tc = fr1Var;
                fr1Var.d();
                int[] iArr = {cw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new qc((byte) 0), new rn1(cw1Var, fr1Var, iArr, md2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final void A0(md2 md2Var, boolean z) {
        f(md2Var, z, true, false);
    }

    @Override
    public final boolean A1(pm pmVar) {
        TLRPC.InputStickerSet j1;
        int i;
        cw1 cw1Var = this.a;
        if (!cw1Var.getMessagesController().N3() && pmVar != null && !pmVar.standard) {
            long documentId = pmVar.getDocumentId();
            TLRPC.Document document = pmVar.document;
            if (document == null) {
                i = ((e) cw1Var).currentAccount;
                document = em.e(i, documentId);
            }
            if (document != null && (j1 = u87.j1(document)) != null) {
                iw6.d0(ygc.t0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                p04 p04Var = new p04(cw1Var, cw1Var.getParentActivity(), cw1Var.Da, arrayList);
                h04 h04Var = p04Var.l1;
                h04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(h04Var);
                h04Var.w = imageReceiver;
                if (h04Var.d) {
                    imageReceiver.I();
                }
                h04Var.x = true;
                h04Var.y.e(true, 1.0f);
                h04Var.w.Z(er5.b(document), "140_140", er5.c(qe4.x(document.thumbs, 90, false, null, false), document), "140_140", nr3.d(document.thumbs, wtb.m6, 0.2f, true), 0L, null, null, 0);
                h04Var.w.m0(7);
                ImageReceiver imageReceiver2 = h04Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = h04Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(h04Var);
                boolean X7 = cw1Var.X7();
                p04Var.g0 = X7;
                p04Var.h = X7;
                cw1Var.showDialog(p04Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void C0(defpackage.md2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.C0(md2):void");
    }

    @Override
    public final boolean E(defpackage.md2 r39, org.telegram.tgnet.TLRPC.TodoItem r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.E(md2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void F(md2 md2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (md2Var != null && document != null) {
            cw1 cw1Var = this.a;
            if (cw1Var.getParentLayout() != null && W1(md2Var)) {
                boolean K3 = u87.K3(document);
                md2Var.setScrimBlockBounds(rectF);
                dy5 K = dy5.K(cw1Var, md2Var);
                if (K3) {
                    i = 2131745624;
                } else {
                    i = 2131745644;
                }
                K.b(2131232122, qf6.M0(i, null), new ko1(this, md2Var, document, (byte) 6), false);
                K.p = new xu1(md2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void F1(md2 md2Var, TLObject tLObject, boolean z) {
        so5 so5Var;
        int i;
        long j;
        int i2;
        so5 so5Var2;
        cw1 cw1Var = this.a;
        if (cw1Var.getParentActivity() != null && tLObject != null) {
            so5Var = ((e) cw1Var).parentLayout;
            if (so5Var != null) {
                so5Var2 = ((e) cw1Var).parentLayout;
                if (((ActionBarLayout) so5Var2).w()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232587, 2, cw1Var.getResourceProvider(), cw1Var.getParentActivity());
                uub.h(wtb.G8, cw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                a8 a8Var = new a8(cw1Var.getParentActivity(), false, false);
                a8Var.j(qf6.M0(2131747525, null), 2131232096, null);
                a8Var.setMinimumWidth(160);
                a8Var.setOnClickListener(new s91(this, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(cw1Var.getParentActivity(), false, false);
                a8Var2.j(qf6.M0(2131746376, null), 2131232052, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, md2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                cw1 cw1Var2 = new cw1(bundle);
                cw1Var2.ia = true;
                cw1Var.presentFragmentAsPreviewWithMenu(cw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                cw1Var.p5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (oe2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) cw1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) cw1Var).currentAccount;
                zc4 zc4Var = new zc4(j2, j, 0, "open_channel", null, "channel_rec", null, wc4.g(i2), Utilities.b.nextLong());
                String i3 = wc4.i(i);
                if (i3 != null) {
                    wc4.e.postRunnable(new pc4(i3, zc4Var, (byte) 0));
                }
            }
            cw1Var.presentFragment(new cw1(bundle));
        }
    }

    @Override
    public final void G(md2 md2Var) {
        u87 messageObject = md2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.h6(true);
        cw1 cw1Var = this.a;
        cw1Var.getMessagesStorage().a2(u87.B0(messageObject.k), messageObject.k);
        cw1Var.getMessagesController().l4.g(messageObject, true, false);
        f(md2Var, true, false, true);
    }

    @Override
    public final boolean G0(md2 md2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean m3 = u87.m3(md2Var.getMessageObject().k);
        cw1 cw1Var = this.a;
        if (m3) {
            TLRPC.Message message = md2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = vh3.n(peer2);
            c41 b0 = c41.b0(cw1Var);
            i2 = ((e) cw1Var).currentAccount;
            b0.Q(2131624115, 36, pl.U2(qf6.a0(null, null, 2131743724, vh3.k(i2, n)))).k(true);
            return false;
        } else if (!md2Var.getMessageObject().q()) {
            TLRPC.Message message2 = md2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = vh3.n(peer);
            c41 b02 = c41.b0(cw1Var);
            i = ((e) cw1Var).currentAccount;
            b02.Q(2131624115, 36, pl.U2(qf6.a0(null, null, 2131743725, vh3.k(i, n2)))).k(true);
            return false;
        } else if (!cw1Var.getUserConfig().p()) {
            c41.b0(cw1Var).Q(2131624213, 36, pl.P2(qf6.M0(2131743701, null), -1, 2, new vu1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = oe2.M(cw1Var.e, cw1Var.s8, true);
            final dda sendMessagesHelper = cw1Var.getSendMessagesHelper();
            final u87 messageObject = md2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(u87.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
            tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
            tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(u87.B0(messageObject.k));
            if (z) {
                tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    dda ddaVar = dda.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final pj7 messagesStorage = ddaVar.getMessagesStorage();
                        u87 u87Var = messageObject;
                        final long B0 = u87.B0(u87Var.k);
                        final int f1 = u87Var.f1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        vq3 vq3Var = messagesStorage.a;
                        final long j = M;
                        vq3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.vi7.run():void");
                            }
                        });
                        ddaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    }
                    pl.e3(new v84(ddaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void G1(md2 md2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = md2Var.getCurrentUser();
        cw1 cw1Var = this.a;
        if (pl.E1(cw1Var.getParentActivity()) && (chat = cw1Var.e) != null && currentUser != null && !oe2.V(chat)) {
            ah7 messagesController = cw1Var.getMessagesController();
            long j = cw1Var.e.id;
            long j2 = currentUser.id;
            bm6 bm6Var = (bm6) messagesController.s1.f(j);
            if (bm6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) bm6Var.f(j2);
            e(md2Var, chatParticipant);
        }
    }

    @Override
    public final void H(defpackage.md2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.H(md2, int, float, float, boolean):void");
    }

    @Override
    public final void I0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        cw1 cw1Var = this.a;
        if (!cw1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (cw1Var.getParentActivity() != null) {
                if (cw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    os1 os1Var = cw1Var.a0;
                    u87 messageObject = md2Var.getMessageObject();
                    u87 messageObject2 = md2Var.getMessageObject();
                    er1 er1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    k11 k11Var = cw1Var.tc;
                    if (k11Var != null) {
                        k11Var.a(true);
                        cw1Var.tc = null;
                    }
                    if (str != null && md2Var.getMessageObject() != null) {
                        er1Var = new er1(cw1Var, md2Var.getMessageObject().f1(), str, md2Var, (byte) 1);
                        cw1Var.tc = er1Var;
                    } else {
                        cw1Var.tc = null;
                    }
                    os1Var.u0(keyboardButtonProto, messageObject, messageObject2, er1Var);
                }
            }
        }
    }

    @Override
    public final void I1(md2 md2Var) {
        u87 messageObject = md2Var.getMessageObject();
        cw1 cw1Var = this.a;
        cw1Var.v5 = messageObject;
        cw1Var.C7();
    }

    @Override
    public final void J0(md2 md2Var) {
        int i;
        int i2;
        as1 as1Var;
        u87 primaryMessageObject = md2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            cw1 cw1Var = this.a;
            xr1 xr1Var = cw1Var.A0;
            if (xr1Var != null && (as1Var = cw1Var.C0) != null && as1Var.y < 0) {
                for (int childCount = xr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = cw1Var.A0.getChildAt(childCount);
                    cw1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (childAt instanceof md2) {
                            if (((md2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = cw1Var.h7(childAt);
                                break;
                            }
                        } else if (childAt instanceof fm1) {
                            i2 = cw1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            cw1Var.Zc(primaryMessageObject, false);
            gk5 gk5Var = cw1Var.P1;
            if (gk5Var != null) {
                gk5Var.f(true);
            }
            if (i >= 0 && md2Var.getCurrentMessagesGroup() == null) {
                cw1Var.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final ij8 J1() {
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
    public final void K0(md2 md2Var, float f, float f2) {
        this.a.Y5(md2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void K1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new am2(str2, str, false), 0, spannableString.length(), 33);
        pl.g(spannableString);
        c41.b0(this.a).i(qf6.M0(2131751979, null)).j();
    }

    @Override
    public final void L(md2 md2Var, CharacterStyle characterStyle, boolean z) {
        u02 u02Var;
        String str;
        cw1 cw1Var = this.a;
        if (!z && (u02Var = cw1Var.c4) != null) {
            u87 messageObject = md2Var.getMessageObject();
            if (characterStyle instanceof jec) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof hr4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            u02Var.b(messageObject, str);
        }
        cw1Var.m6(characterStyle, z, md2Var.getMessageObject(), md2Var);
    }

    @Override
    public final boolean L1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.L1(long):boolean");
    }

    @Override
    public final boolean M() {
        cw1 cw1Var = this.a;
        if (!mhc.B(cw1Var.f) && !mhc.D(cw1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final String M0(md2 md2Var) {
        cw1 cw1Var;
        int i;
        if (md2Var.getMessageObject() != null && (i = (cw1Var = this.a).pc) != 0 && i == md2Var.getMessageObject().f1() && cw1Var.qc == 3) {
            return cw1Var.sc;
        }
        return null;
    }

    @Override
    public final void M1(md2 md2Var, r88 r88Var) {
        TLRPC.Message message;
        if (md2Var == null) {
            r88Var.run();
            return;
        }
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.o4() || messageObject.Z2()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        r88Var.run();
    }

    @Override
    public final int N() {
        return this.a.g4;
    }

    @Override
    public final void N0(md2 md2Var) {
        float f;
        if (md2Var.getMessageObject().z3()) {
            Q0();
            return;
        }
        cw1 cw1Var = this.a;
        if (!cw1Var.A3 && cw1Var.A0 != null && cw1Var.getParentActivity() != null && cw1Var.fragmentView != null) {
            if (cw1Var.J2 == null) {
                int indexOfChild = cw1Var.m1.indexOfChild(cw1Var.U);
                if (indexOfChild != -1) {
                    gk5 x4 = cw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    cw1Var.J2 = x4;
                    x4.u(qf6.M0(2131749075, null));
                } else {
                    return;
                }
            }
            u87 messageObject = md2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = md2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (md2Var.getMeasuredHeight() - Math.max(0, md2Var.getBottom() - ((View) md2Var.getParent()).getMeasuredHeight())) - pl.M(50.0f);
                } else {
                    float M = pl.M(22.0f);
                    if (!messageObject.P3() && md2Var.z9 && md2Var.k9 != null) {
                        f = pl.M(20.0f) + M;
                    } else {
                        f = M;
                    }
                }
                if (cw1Var.w7(md2Var, f) > pl.M(80.0f)) {
                    cw1Var.J2.x(cw1Var.v7(md2Var, md2Var.getForwardNameCenterX()), cw1Var.w7(md2Var, f) - pl.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void N1(md2 md2Var) {
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.Z5();
            messageObject.M1 = true;
            md2Var.J1();
            md2Var.requestLayout();
            this.a.D0.M(messageObject, false, false);
        }
    }

    @Override
    public final void O(md2 md2Var) {
        u87 primaryMessageObject = md2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.Zc(primaryMessageObject, false);
    }

    @Override
    public final int P(md2 md2Var) {
        dm8 dm8Var;
        cw1 cw1Var = this.a;
        if (cw1Var.wd.f && (dm8Var = cw1Var.Fd) != null && dm8Var.n == md2Var && dm8Var.a.getWidth() > 0) {
            return cw1Var.Fd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final boolean P0(md2 md2Var, TL_iv.PageBlock pageBlock) {
        u87 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (md2Var != null && pageBlock != null) {
            cw1 cw1Var = this.a;
            if (cw1Var.getParentActivity() != null && (messageObject = md2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    np9 np9Var = (np9) arrayList2.get(i);
                    if (np9Var instanceof aq9) {
                        arrayList.add(((aq9) np9Var).t0);
                    } else if (np9Var instanceof mq9) {
                        arrayList.add(((mq9) np9Var).t0);
                    } else if (np9Var instanceof sp9) {
                        ArrayList arrayList3 = ((sp9) np9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((hp9) obj).b);
                        }
                    } else if (np9Var instanceof eq9) {
                        ArrayList arrayList4 = ((eq9) np9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((hp9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, cw1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new tu1(cw1Var, arrayList), null, 0L, 0L, 0L, true, new su1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final void Q(md2 md2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        cw1 cw1Var = this.a;
        if (cw1Var.getParentActivity() != null) {
            if (cw1Var.wa == null) {
                t69 t69Var = new t69(cw1Var.getParentActivity());
                cw1Var.wa = t69Var;
                cw1Var.m1.addView(t69Var, sye.e(-1, -1, 48));
            }
            t69 t69Var2 = cw1Var.wa;
            HashMap hashMap = t69Var2.a;
            ArrayList arrayList = t69Var2.c;
            arrayList.clear();
            int i = t69Var2.d;
            ygc h = ygc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = iw6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && ah7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ah7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !vh3.B(j3)) {
                        if (vh3.D(dialog.id)) {
                            TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !mhc.v(X1) && !mhc.z(X1) && !mhc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !oe2.r0(M0) && ((!M0.gigagroup || oe2.N(M0)) && (!oe2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = t69.b(md2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && vh3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                s69 s69Var = new s69(t69Var2, md2Var, arrayList5, new s49(t69Var2, b, (byte) 10));
                s69Var.setBounds(0, 0, t69Var2.getMeasuredWidth(), t69Var2.getMeasuredHeight());
                s69Var.setCallback(t69Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, s69Var);
                }
            }
        }
    }

    @Override
    public final void Q0() {
        cw1 cw1Var = this.a;
        cw1Var.i6();
        UndoView undoView = cw1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, cw1Var.l6, null);
    }

    @Override
    public final boolean R1(u87 u87Var) {
        return !this.a.s.containsKey(u87Var);
    }

    @Override
    public final lw1 S() {
        return this.a.Jc;
    }

    @Override
    public final void T(u87 u87Var) {
        this.a.s.put(u87Var, Boolean.TRUE);
    }

    @Override
    public final void T0(md2 md2Var) {
        cw1 cw1Var = this.a;
        if (!cw1Var.getMessagesController().h5()) {
            qd qdVar = new qd(3, null, cw1Var.getParentActivity());
            qdVar.q(200L);
            cw1Var.getMessagesController().R0(new tt(this, qdVar, md2Var, (byte) 10));
            return;
        }
        if (md2Var.getMessageObject() != null) {
            md2Var.getMessageObject().t2 = Boolean.FALSE;
        }
        md2Var.L3();
    }

    @Override
    public final void T1(md2 md2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        u87 messageObject;
        if (chat == null) {
            return;
        }
        cw1 cw1Var = this.a;
        aVar = ((e) cw1Var).actionBar;
        if (!aVar.B() && !cw1Var.b8()) {
            if (!z && chat.signature_profiles && (messageObject = md2Var.getMessageObject()) != null && u87.B0(messageObject.k) != 1271266957) {
                cw1Var.Ea(vh3.n(messageObject.k.from_id));
                return;
            } else {
                j(md2Var, chat, i, z);
                return;
            }
        }
        cw1Var.Ra(md2Var, f, f2, true);
    }

    @Override
    public final void U(md2 md2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        fr1 fr1Var;
        int i;
        oi7 oi7Var;
        u87 messageObject = md2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            cw1 cw1Var = this.a;
            k11 k11Var = cw1Var.tc;
            if (k11Var != null) {
                k11Var.a(true);
                cw1Var.tc = null;
            }
            if (md2Var.getMessageObject() == null) {
                cw1Var.tc = null;
                fr1Var = null;
            } else {
                fr1Var = new fr1(cw1Var, md2Var.getMessageObject().f1(), md2Var, (byte) 1);
                cw1Var.tc = fr1Var;
            }
            i = ((e) this.a).currentAccount;
            c3b v = c3b.v(i, false);
            Objects.requireNonNull(fr1Var);
            cp1 cp1Var = new cp1(fr1Var, (byte) 10);
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            stb F = c3b.F();
            if (messageObject != null && context != null) {
                long B0 = u87.B0(messageObject.k);
                int f1 = messageObject.f1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = ah7.s1(v.a).j1(B0);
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
                oi7Var = new oi7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new zu0(v, messageObject, tL_inputInvoiceMessage, cp1Var, (byte) 22)), (byte) 20);
            } else {
                oi7Var = null;
            }
            if (oi7Var != null) {
                fr1Var.b = oi7Var;
                fr1Var.d();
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
                    TLRPC.TL_message O5 = cw1.O5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        O5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        O5.attachPath = message.attachPath;
                    }
                    O5.media = tL_messageExtendedMedia.media;
                    O5.noforwards = true;
                    arrayList.add(new u87(messageObject.K1, O5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer r0 = PhotoViewer.r0();
                cw1 cw1Var2 = this.a;
                r0.T1(null, cw1Var2, cw1Var2.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
            }
        }
    }

    @Override
    public final void U0(md2 md2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(md2Var, reactionCount, z, f, f2);
    }

    @Override
    public final void U1(md2 md2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        cw1 cw1Var = this.a;
        cw1Var.getSendMessagesHelper().m0(true, md2Var.getMessageObject(), keyboardInlineButton, null, null, cw1Var);
    }

    @Override
    public final boolean V1(md2 md2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        wc0 b;
        int i2;
        ss1 ss1Var;
        rs1 rs1Var;
        if (!i()) {
            return false;
        }
        cw1 cw1Var = this.a;
        if (cw1Var.e != null && (((ss1Var = cw1Var.d1) == null || ss1Var.getVisibility() != 0) && ((rs1Var = cw1Var.T) == null || rs1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = cw1Var.e;
        if (chat != null && ((cw1Var.s4 == 0 || cw1Var.x4) && (!oe2.T(chat) || cw1Var.e.megagroup))) {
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
        TLRPC.UserFull Y1 = cw1Var.getMessagesController().Y1(user.id);
        if (Y1 == null) {
            i = ((e) cw1Var).classGuid;
            b = wc0.b(user, i, cd0VarArr);
        } else {
            b = wc0.c(user, Y1, cd0VarArr);
            if (!qk4.i(b)) {
                i2 = ((e) cw1Var).classGuid;
                b = wc0.b(user, i2, cd0VarArr);
            }
        }
        if (qk4.i(b)) {
            qk4.t().J((ViewGroup) cw1Var.fragmentView, cw1Var.Da, b, new qe(this, md2Var, user, (byte) 15));
            return true;
        }
        dy5 K = dy5.K(cw1Var, md2Var);
        K.b(2131232274, qf6.M0(2131747500, null), new Runnable(this) {
            public final mv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                mv1 mv1Var = this.b;
                switch (b2) {
                    case 0:
                        mv1Var.n(user2, false);
                        return;
                    case 1:
                        mv1Var.c(user2);
                        return;
                    default:
                        mv1Var.a.Ca(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232121, qf6.M0(2131745314, null), new ko1(this, md2Var, user, (byte) 7), false);
        K.l(2131232230, qf6.M0(2131748352, null), new Runnable(this) {
            public final mv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                mv1 mv1Var = this.b;
                switch (b2) {
                    case 0:
                        mv1Var.n(user2, false);
                        return;
                    case 1:
                        mv1Var.c(user2);
                        return;
                    default:
                        mv1Var.a.Ca(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232362, qf6.M0(2131753743, null), new Runnable(this) {
            public final mv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                mv1 mv1Var = this.b;
                switch (b2) {
                    case 0:
                        mv1Var.n(user2, false);
                        return;
                    case 1:
                        mv1Var.c(user2);
                        return;
                    default:
                        mv1Var.a.Ca(user2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -pl.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void W(md2 md2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        cw1 cw1Var = this.a;
        aVar = ((e) cw1Var).actionBar;
        boolean z = true;
        if (!aVar.B() && !cw1Var.b8()) {
            if (md2Var != null && md2Var.getMessageObject() != null && md2Var.getMessageObject().r4()) {
                q1(md2Var, 10);
                return;
            }
            if (!oe2.c0(cw1Var.e) && !cw1Var.j8()) {
                z = false;
            }
            n(user, z);
            return;
        }
        cw1Var.Ra(md2Var, f, f2, true);
    }

    @Override
    public final boolean W1(md2 md2Var) {
        u87 messageObject;
        if (md2Var == null) {
            messageObject = null;
        } else {
            messageObject = md2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            cw1 cw1Var = this.a;
            if (cw1Var.g4 != 1 && !cw1Var.Z7() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void X0(md2 md2Var) {
        u87 u87Var;
        long j;
        int i;
        ArrayList arrayList;
        lg2 lg2Var;
        p87 p87Var;
        int i2;
        cw1 cw1Var = this.a;
        t69 t69Var = cw1Var.wa;
        if (t69Var != null) {
            HashMap hashMap = t69Var.a;
            s69 s69Var = (s69) hashMap.get(t69.b(md2Var));
            u31 u31Var = null;
            if (s69Var != null) {
                u87Var = s69Var.F;
            } else {
                u87Var = null;
            }
            s69 s69Var2 = (s69) cw1Var.wa.a.get(t69.b(md2Var));
            if (s69Var2 != null && (i2 = s69Var2.S) != -1) {
                j = s69Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (u87Var != null && j != 0) {
                Activity parentActivity = cw1Var.getParentActivity();
                i = ((e) cw1Var).currentAccount;
                boolean z = false;
                if (!rj.h(parentActivity, i, j, false)) {
                    if (u87Var.d1() != 0 && (p87Var = (p87) cw1Var.P6.f(u87Var.d1())) != null) {
                        arrayList = p87Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = en4.t(u87Var);
                    }
                    if (j == ygc.h(ygc.t0).n) {
                        z = true;
                    }
                    long j2 = j;
                    lg2 lg2Var2 = new lg2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        lg2Var2.run();
                        lg2Var = null;
                    } else {
                        lg2Var = lg2Var2;
                    }
                    u31Var = c41.v(cw1Var.getParentActivity(), cw1Var, null, 1, j2, 1, cw1Var.getThemedColor(wtb.wj), cw1Var.getThemedColor(wtb.yj), 5000, false, lg2Var);
                    u31Var.k = true;
                    u31Var.k(u31Var.e instanceof f31);
                }
            }
            s69 s69Var3 = (s69) hashMap.get(t69.b(md2Var));
            if (s69Var3 != null) {
                if (u31Var == null) {
                    s69Var3.S = -1;
                    s69Var3.d();
                    return;
                }
                y21 y21Var = u31Var.e;
                if (!(y21Var instanceof b31)) {
                    s69Var3.d();
                    return;
                }
                b31 b31Var = (b31) y21Var;
                s69Var3.X = b31Var;
                b31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = s69Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(s69Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final void Y(int i) {
        CharSequence P2;
        int i2;
        SpannableStringBuilder U2;
        int i3;
        cw1 cw1Var = this.a;
        try {
            if (i == 0) {
                cw1Var.t5();
                nt1 nt1Var = cw1Var.O3;
                if (nt1Var != null) {
                    nt1Var.l(0L, 84, null, new vu1(this, (byte) 1));
                    cw1Var.O3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = qf6.x(cw1Var.getMessagesController().K3, true);
                if (cw1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) cw1Var).currentAccount;
                    U2 = pl.U2(qf6.G(s8c.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) cw1Var).currentAccount;
                    U2 = pl.U2(qf6.G(s8c.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                c41.b0(cw1Var).G(2131624297, 6, U2).k(true);
                cw1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = qf6.x(cw1Var.getMessagesController().K3, true);
                c41 b0 = c41.b0(cw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) pl.U2(qf6.G(cw1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    P2 = pl.P2(qf6.M0(2131743607, null), -1, 0, new vu1(this, (byte) 2), null);
                } else if (cw1Var.getMessagesController().K3 <= 0) {
                    P2 = "";
                } else {
                    P2 = pl.P2(qf6.a0(null, null, 2131743606, x2), -1, 0, new vu1(this, (byte) 3), null);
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
    public final void Z0(defpackage.md2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.Z0(md2):void");
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        cw1 cw1Var = this.a;
        os1 os1Var = cw1Var.a0;
        if (os1Var != null) {
            CharSequence fieldText = os1Var.getFieldText();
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
            String K = oe2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                cw1Var.a0.setFieldText(spannableStringBuilder);
                pl.f3(new vu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final CharacterStyle a0(md2 md2Var) {
        cw1 cw1Var;
        int i;
        if (md2Var.getMessageObject() != null && (i = (cw1Var = this.a).pc) != 0 && i == md2Var.getMessageObject().f1() && cw1Var.qc == 1) {
            return cw1Var.rc;
        }
        return null;
    }

    @Override
    public final void a2(md2 md2Var, float f, float f2) {
        u87 messageObject = md2Var.getMessageObject();
        int i = messageObject.D;
        cw1 cw1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(cw1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(vh3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
                qd qdVar = new qd(3, null, cw1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = cw1Var.getMessagesController().n4.G3.f();
                qdVar.setOnCancelListener(new fu0(this, cw1Var.getConnectionsManager().sendRequest(getgroupcall, new go0(this, qdVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                qdVar.q(600L);
                return;
            }
            TLRPC.User user = cw1Var.f;
            if (user != null) {
                boolean J4 = messageObject.J4();
                TLRPC.UserFull userFull = cw1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                brc.m(user, J4, i2, cw1Var.getParentActivity(), cw1Var.getMessagesController().Y1(cw1Var.f.id), cw1Var.getAccountInstance());
                return;
            }
            return;
        }
        cw1Var.Y5(md2Var, true, false, f, f2, messageObject.J3(), false, false);
    }

    @Override
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        cw1 cw1Var = this.a;
        aVar = ((e) cw1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) cw1Var).actionBar;
            if (!aVar2.B() && !cw1Var.b8()) {
                z = ((e) cw1Var).inPreviewMode;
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
    public final void b1(md2 md2Var, ArrayList arrayList, int i, int i2, int i3) {
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject != null) {
            int a = tn8.a(messageObject);
            boolean a2 = a0e.a(a, 7);
            cw1 cw1Var = this.a;
            if (a2) {
                c41.b0(cw1Var).Q(2131624007, 36, tn8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                cw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                md2Var.c0(true);
            } else if (cw1Var.getParentActivity() != null) {
                if (cw1Var.C2 == null) {
                    int indexOfChild = cw1Var.m1.indexOfChild(cw1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    gk5 x4 = cw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    cw1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<ld2> pollButtons = md2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        ld2 ld2Var = pollButtons.get(i4);
                        float y = ((md2Var.getY() + ld2Var.b) - pl.M(4.0f)) - cw1Var.R9;
                        cw1Var.F2 = pl.M(13.3f) + ld2Var.a;
                        int A = a10.A(6.0f, ld2Var.b, i3);
                        cw1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = cw1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        cw1Var.A0.A0(0, (int) f, null);
                        cw1Var.E2 = md2Var;
                        return;
                    }
                }
                cw1Var.pc(md2Var, i, i2, i3);
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        cw1 cw1Var = this.a;
        os1 os1Var = cw1Var.a0;
        if (os1Var != null) {
            CharSequence fieldText = os1Var.getFieldText();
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
            String p = mhc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(en4.o(mhc.k(user, false), " "));
                spannableString.setSpan(new jec(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            cw1Var.a0.setFieldText(spannableStringBuilder);
            pl.f3(new vu1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final boolean c0() {
        boolean z;
        cw1 cw1Var = this.a;
        if (!cw1Var.b8()) {
            z = ((e) cw1Var).inPreviewMode;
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
    public final void d0(u87 u87Var) {
        if (u87.L4(u87Var.k)) {
            this.a.Eb(u87Var, true);
        }
    }

    @Override
    public final void d2() {
        this.a.P7();
    }

    public final void e(md2 md2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        stb stbVar;
        TLRPC.User currentUser = md2Var.getCurrentUser();
        cw1 cw1Var = this.a;
        cw1Var.getUserConfig().f();
        if (pl.E1(cw1Var.getParentActivity()) && (chat = cw1Var.e) != null && currentUser != null && !oe2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == cw1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == cw1Var.getUserConfig().e()) {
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
                Activity parentActivity = cw1Var.getParentActivity();
                i = ((e) cw1Var).currentAccount;
                stbVar = ((e) cw1Var).resourceProvider;
                ppb.b(parentActivity, i, -cw1Var.e.id, currentUser, str2, z6, z7, z3, stbVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == cw1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (oe2.T(cw1Var.e)) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                cw1Var.getMessagesController();
                tL_channels_getParticipant.channel = ah7.i1(cw1Var.e);
                tL_channels_getParticipant.participant = cw1Var.getMessagesController().j1(currentUser.id);
                cw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new qc((byte) 0), new hg2(this, md2Var, (byte) 7));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = cw1Var.getParentActivity();
            i = ((e) cw1Var).currentAccount;
            stbVar = ((e) cw1Var).resourceProvider;
            ppb.b(parentActivity2, i, -cw1Var.e.id, currentUser, str2, z62, z72, z3, stbVar);
        }
    }

    @Override
    public final void e2(md2 md2Var) {
        cw1 cw1Var = this.a;
        cw1Var.Wa.k(md2Var, cw1Var, true);
        cw1Var.A0.M0(false);
    }

    public final void f(md2 md2Var, boolean z, boolean z2, boolean z3) {
        u87 primaryMessageObject;
        int i;
        int i2;
        as1 as1Var;
        if (md2Var == null || (primaryMessageObject = md2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        cw1 cw1Var = this.a;
        xr1 xr1Var = cw1Var.A0;
        if (xr1Var != null && (as1Var = cw1Var.C0) != null && as1Var.y < 0) {
            for (int childCount = xr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = cw1Var.A0.getChildAt(childCount);
                cw1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (childAt instanceof md2) {
                        if (((md2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = cw1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof fm1) {
                        i2 = cw1Var.h7(childAt);
                        break;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && md2Var.getCurrentMessagesGroup() == null) {
            as1 as1Var2 = cw1Var.C0;
            if (z3) {
                cw1Var.A0.getClass();
                as1Var2.h1(RecyclerView.S(md2Var), md2Var.getTop() - ((int) cw1Var.R9), false);
            } else {
                as1Var2.g1(i, i2);
            }
        }
        cw1Var.c1 = z2;
        cw1Var.Zc(primaryMessageObject, false);
        cw1Var.c1 = false;
    }

    @Override
    public final void f1(md2 md2Var, float f, float f2) {
        s69 s69Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        t69 t69Var = this.a.wa;
        if (t69Var != null && (s69Var = (s69) t69Var.a.get(t69.b(md2Var))) != null) {
            p69[] p69VarArr = s69Var.x;
            RectF rectF = s69Var.r;
            if (s69Var.N) {
                float f4 = (f - rectF.left) + s69Var.V;
                float f5 = (f2 - rectF.top) + s69Var.W;
                int floor = (int) Math.floor((f4 - (pl.M(9.0f) - (pl.M(11.0f) / 2.0f))) / pl.M(53.0f));
                if ((-pl.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = yze.b(floor, 0, p69VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (s69Var.S != i) {
                    s69Var.a.performHapticFeedback(3, 1);
                    s69Var.S = i;
                    for (int i2 = 0; i2 < p69VarArr.length; i2++) {
                        p69 p69Var = p69VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (p69Var.p != z) {
                            ValueAnimator valueAnimator = p69Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            p69Var.p = z;
                            float f7 = p69Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            p69Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            p69Var.n.addUpdateListener(p69Var);
                            p69Var.n.setInterpolator(r69.a);
                            p69Var.n.start();
                        }
                        p69 p69Var2 = p69VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (p69Var2.m != z2) {
                            ValueAnimator valueAnimator2 = p69Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            p69Var2.m = z2;
                            float f8 = p69Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            p69Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            p69Var2.k.addUpdateListener(p69Var2);
                            p69Var2.k.setInterpolator(r69.a);
                            p69Var2.k.start();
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
        cw1 cw1Var = this.a;
        ss1 ss1Var = cw1Var.d1;
        if (ss1Var == null || ss1Var.getVisibility() != 0) {
            rs1 rs1Var = cw1Var.T;
            if ((rs1Var == null || rs1Var.getVisibility() != 0) && cw1Var.a0 != null && str != null && str.length() > 0) {
                os1 os1Var = cw1Var.a0;
                os1Var.setFieldText("@" + str + " ");
                cw1Var.a0.n1();
            }
        }
    }

    @Override
    public final void h() {
        org.telegram.messenger.a.t();
        boolean z = e21.a;
        org.telegram.messenger.a.q();
        l11.u(this.a.getParentActivity(), e21.g);
    }

    @Override
    public final void h0(md2 md2Var, int i) {
        boolean z = md2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        cw1 cw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) md2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (cw1Var.l6 != j) {
                cw1Var.presentFragment(cw1.ga(j));
            } else {
                cw1Var.p1.e(false, false);
            }
        }
        if (md2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            cw1Var.presentFragment(ProfileActivity.Q2(((TLRPC.TL_messageMediaGiveawayResults) md2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void h1(md2 md2Var) {
        dm8 dm8Var = this.a.Fd;
        if (dm8Var != null && dm8Var.n == md2Var) {
            dm8Var.x.getClass();
        }
    }

    @Override
    public final void h2(md2 md2Var, boolean z, boolean z2) {
        f(md2Var, z, true, z2);
    }

    public final boolean i() {
        cw1 cw1Var = this.a;
        if (!mhc.D(cw1Var.f)) {
            TLRPC.Chat chat = cw1Var.e;
            if (chat != null) {
                if (oe2.T(chat) && !cw1Var.e.megagroup) {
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
        cw1 cw1Var = this.a;
        if (cw1Var.m1.getMeasuredWidth() > cw1Var.m1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i2(int i) {
        boolean z;
        so5 so5Var;
        so5 so5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        cw1 cw1Var = this.a;
        z = ((e) cw1Var).inPreviewMode;
        if (z && cw1Var.ia) {
            so5Var = ((e) cw1Var).parentLayout;
            if (so5Var != null) {
                so5Var2 = ((e) cw1Var).parentLayout;
                ((ActionBarLayout) so5Var2).p();
            }
            return true;
        }
        return !b();
    }

    public final void j(defpackage.md2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.j(md2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void j0(md2 md2Var) {
        u87 messageObject = md2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = qf6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = qf6.M0(2131746308, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            u87.d(spannableStringBuilder, false);
            p87 currentMessagesGroup = md2Var.getCurrentMessagesGroup();
            cw1 cw1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((m87) arrayList.get(i)).l & 1) != 0) {
                        u87 u87Var = (u87) currentMessagesGroup.d.get(i);
                        if (u87Var != messageObject) {
                            int childCount = cw1Var.A0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = cw1Var.A0.getChildAt(i2);
                                if (childAt instanceof md2) {
                                    md2 md2Var2 = (md2) childAt;
                                    if (u87Var.T(md2Var2.getMessageObject())) {
                                        md2Var = md2Var2;
                                    }
                                }
                            }
                            messageObject = u87Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            cw1Var.kc(messageObject, spannableStringBuilder, 1);
            md2Var.K3(1, false, true);
        }
    }

    @Override
    public final boolean j1(u87 u87Var) {
        lu1 lu1Var;
        cw1 cw1Var = this.a;
        if (cw1Var.Ab == 0 || u87Var.f1() != cw1Var.Ab || u87.B0(u87Var.k) != cw1Var.l6 || cw1Var.g4 != 0) {
            if ((u87.B0(u87Var.k) == 1271266957 || ((lu1Var = cw1Var.D0) != null && lu1Var.O)) && cw1Var.g4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean j2(md2 md2Var, u87 u87Var) {
        hn1 hn1Var;
        lg2 lg2Var;
        boolean z;
        stb stbVar;
        long j;
        t3a t3aVar;
        int i;
        boolean z2;
        int i2;
        u3a u3aVar;
        int i3;
        float f;
        gk5 gk5Var;
        int i4;
        u02 u02Var;
        boolean z3;
        long j2;
        u02 u02Var2;
        ArrayList arrayList = null;
        if (!u87Var.S4() && !u87Var.g4()) {
            if (!u87.R4(u87Var.k) && !u87Var.h4()) {
                if (u87Var.J3()) {
                    MediaController z4 = MediaController.z();
                    ArrayList G = this.a.D0.G();
                    cw1 cw1Var = this.a;
                    long j3 = cw1Var.d7;
                    boolean z5 = !cw1Var.D0.O;
                    if (cw1Var.x4) {
                        long c = cw1Var.c();
                        z3 = z5;
                        j2 = c;
                    } else {
                        z3 = z5;
                        j2 = 0;
                    }
                    boolean q0 = z4.q0(G, u87Var, j3, z3, null, j2);
                    if (q0 && (u02Var2 = this.a.c4) != null) {
                        u02Var2.a(u87Var, "open_media", wc4.f(u87Var), null, true);
                    }
                    return q0;
                }
            } else {
                boolean V = MediaController.z().V(u87Var);
                MediaController z6 = MediaController.z();
                if (V) {
                    arrayList = this.a.j6(u87Var, false);
                }
                z6.u0(arrayList, false);
                if (V && (u02Var = this.a.c4) != null) {
                    u02Var.a(u87Var, "open_media", wc4.f(u87Var), null, true);
                }
                return V;
            }
        } else {
            v3a v3aVar = this.a.ya;
            if (v3aVar == null || v3aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!u87Var.P3()) {
                            c41.b0(this.a).w(2131232815, qf6.M0(2131743149, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new v3a(this.a.getParentActivity());
                v3a v3aVar2 = this.a.ya;
                if (!u87Var.P3()) {
                    hn1Var = this.a.Eb(u87Var, true);
                } else {
                    hn1Var = null;
                }
                if (!u87Var.P3()) {
                    lg2Var = this.a.Db(u87Var);
                } else {
                    lg2Var = null;
                }
                Activity activity = v3aVar2.a;
                t3a t3aVar2 = v3aVar2.c;
                v3aVar2.Y = hn1Var;
                v3aVar2.Z = lg2Var;
                u3a u3aVar2 = v3aVar2.O;
                if (u3aVar2 != null) {
                    t3aVar2.removeView(u3aVar2);
                    v3aVar2.O = null;
                }
                v3aVar2.P = md2Var;
                u87 messageObject = md2Var.getMessageObject();
                v3aVar2.N = messageObject;
                if (messageObject != null && messageObject.h4()) {
                    z = true;
                } else {
                    z = false;
                }
                v3aVar2.T = z;
                md2 md2Var2 = v3aVar2.P;
                if (md2Var2 != null) {
                    stbVar = md2Var2.getResourcesProvider();
                } else {
                    stbVar = null;
                }
                v3aVar2.M = stbVar;
                if (v3aVar2.P != null) {
                    v3aVar2.U = 0.0f;
                    v3aVar2.V = md2Var.n;
                    if (md2Var.getParent() instanceof View) {
                        View view = (View) md2Var.getParent();
                        v3aVar2.U = view.getY() + v3aVar2.U;
                        v3aVar2.V = view.getY() + v3aVar2.V;
                    }
                    int width = v3aVar2.P.getWidth();
                    int height = v3aVar2.P.getHeight();
                    if (v3aVar2.T) {
                        height = Math.min(pl.M(360.0f), Math.min(width, pl.q.y));
                    }
                    v3aVar2.L = height - v3aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / pl.p);
                    j = 0;
                    int i5 = height;
                    t3aVar = t3aVar2;
                    u3a u3aVar3 = new u3a(v3aVar2, v3aVar2.getContext(), ygc.t0, v3aVar2.P.getResourcesProvider(), width, i5);
                    v3aVar2.O = u3aVar3;
                    v3aVar2.P.u0(u3aVar3);
                    v3aVar2.O.t0(v3aVar2.P);
                    v3aVar2.O.setDelegate(new lpf((byte) 25));
                    u3a u3aVar4 = v3aVar2.O;
                    u87 u87Var2 = v3aVar2.N;
                    p87 currentMessagesGroup = v3aVar2.P.getCurrentMessagesGroup();
                    md2 md2Var3 = v3aVar2.P;
                    u3aVar4.z3(u87Var2, currentMessagesGroup, md2Var3.G, md2Var3.F, false, false);
                    if (!v3aVar2.T) {
                        m50 m50Var = new m50();
                        v3aVar2.W = m50Var;
                        u3a u3aVar5 = v3aVar2.O;
                        m50Var.i = u3aVar5;
                        u3aVar5.Mc = m50Var;
                        if (u3aVar5.getSeekBarWaveform() != null) {
                            i4a seekBarWaveform = v3aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = v3aVar2.s;
                            md2 md2Var4 = seekBarWaveform.n;
                            if (md2Var4 != null) {
                                md2Var4.invalidate();
                            }
                        }
                    }
                    v3aVar2.I = false;
                    t3aVar.addView(v3aVar2.O, new FrameLayout.LayoutParams(v3aVar2.P.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    t3aVar = t3aVar2;
                    i = 360;
                }
                TextureView textureView = v3aVar2.Q;
                if (textureView != null) {
                    t3aVar.removeView(textureView);
                    v3aVar2.Q = null;
                }
                if (v3aVar2.T) {
                    v3aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    v3aVar2.Q = textureView2;
                    t3aVar.addView(textureView2, 0, sye.c(i, i));
                }
                mlc mlcVar = MediaController.z().j0;
                if (mlcVar != null) {
                    mlcVar.f0();
                }
                mlc mlcVar2 = v3aVar2.x;
                if (mlcVar2 != null) {
                    mlcVar2.f0();
                    v3aVar2.x.l0();
                    v3aVar2.x = null;
                }
                md2 md2Var5 = v3aVar2.P;
                if (md2Var5 != null && md2Var5.getMessageObject() != null) {
                    qe4.H(v3aVar2.P.getMessageObject().K1);
                    File J = qe4.J(v3aVar2.P.getMessageObject().F0());
                    if (J != null && !J.exists()) {
                        J = new File(J.getPath() + ".enc");
                    }
                    if (J == null || !J.exists()) {
                        qe4.H(v3aVar2.P.getMessageObject().K1);
                        J = qe4.O(v3aVar2.P.getMessageObject().k, false, true);
                        if (J != null && !J.exists()) {
                            J = new File(J.getPath() + ".enc");
                        }
                    }
                    if ((J == null || !J.exists()) && v3aVar2.P.getMessageObject().k.attachPath != null) {
                        J = new File(v3aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (J != null && J.exists()) {
                        mlc mlcVar3 = new mlc();
                        v3aVar2.x = mlcVar3;
                        mlcVar3.K = new yt8(v3aVar2, (byte) 13);
                        if (v3aVar2.W != null) {
                            mlcVar3.L = new gw8(v3aVar2, (byte) 12);
                        }
                        if (v3aVar2.T) {
                            mlcVar3.z0(v3aVar2.Q);
                        }
                        v3aVar2.x.i0(Uri.fromFile(J), "other");
                        v3aVar2.x.g0();
                        fv3 fv3Var = v3aVar2.F;
                        if (fv3Var != null) {
                            fv3Var.s = v3aVar2.x;
                            fv3Var.a();
                        }
                    }
                    cw1 cw1Var2 = this.a;
                    cw1Var2.showDialog(cw1Var2.ya);
                    return false;
                }
                gk5 gk5Var2 = v3aVar2.y;
                if (gk5Var2 != null) {
                    t3aVar.removeView(gk5Var2);
                    v3aVar2.y = null;
                }
                u87 u87Var3 = v3aVar2.N;
                if (u87Var3 != null && u87Var3.P3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                u87 u87Var4 = v3aVar2.N;
                if (u87Var4 != null && u87.B0(u87Var4.k) != ygc.h(v3aVar2.N.K1).e()) {
                    gk5 gk5Var3 = new gk5(activity, 3);
                    v3aVar2.y = gk5Var3;
                    gk5Var3.q(true);
                    if (z2) {
                        long B0 = u87.B0(v3aVar2.N.k);
                        int i6 = (B0 > j ? 1 : (B0 == j ? 0 : -1));
                        u87 u87Var5 = v3aVar2.N;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User X1 = ah7.s1(u87Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = mhc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = ah7.s1(u87Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        gk5 gk5Var4 = v3aVar2.y;
                        if (v3aVar2.T) {
                            i4 = 2131743229;
                        } else {
                            i4 = 2131743150;
                        }
                        gk5Var4.u(pl.U2(qf6.a0(null, null, i4, str)));
                    } else {
                        gk5 gk5Var5 = v3aVar2.y;
                        if (v3aVar2.T) {
                            i3 = 2131743230;
                        } else {
                            i3 = 2131743151;
                        }
                        gk5Var5.u(pl.U2(qf6.M0(i3, null)));
                    }
                    v3aVar2.y.r(12.0f);
                    gk5 gk5Var6 = v3aVar2.y;
                    if (!z2 && !v3aVar2.P.G) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    gk5Var6.setPadding(pl.M(f), 0, 0, 0);
                    boolean z7 = v3aVar2.T;
                    gk5 gk5Var7 = v3aVar2.y;
                    if (z7) {
                        gk5Var7.p(0.5f, 0.0f);
                        gk5Var = v3aVar2.y;
                        gk5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        gk5Var7.p(0.0f, pl.M(34.0f));
                        gk5Var = v3aVar2.y;
                        gk5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    gk5Var.v(14.0f);
                    gk5 gk5Var8 = v3aVar2.y;
                    gk5Var8.h = gk5.a(gk5Var8.getText(), v3aVar2.y.getTextPaint());
                    boolean z8 = v3aVar2.T;
                    gk5 gk5Var9 = v3aVar2.y;
                    md2 md2Var6 = v3aVar2.P;
                    if (z8) {
                        t3aVar.addView(gk5Var9, sye.d((int) ((md2Var6.getWidth() / pl.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((v3aVar2.P.getHeight() + v3aVar2.L) / pl.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        t3aVar.addView(gk5Var9, sye.d((int) ((md2Var6.getWidth() / pl.p) * 0.6f), 150.0f, 17, ((((v3aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + v3aVar2.P.getBoundsLeft()) / pl.p) + 1.0f, ((-75.0f) - ((v3aVar2.P.getHeight() / pl.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    v3aVar2.y.w();
                }
                TextView textView = v3aVar2.E;
                if (textView != null) {
                    t3aVar.removeView(textView);
                    v3aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                v3aVar2.E = textView2;
                textView2.setTextColor(-1);
                v3aVar2.E.setTypeface(pl.o());
                boolean o = wtb.I.o();
                TextView textView3 = v3aVar2.E;
                if (o) {
                    textView3.setBackground(wtb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(wtb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                v3aVar2.E.setPadding(pl.M(12.0f), pl.M(6.0f), pl.M(12.0f), pl.M(6.0f));
                d5f.a(v3aVar2.E);
                TextView textView4 = v3aVar2.E;
                if (z2) {
                    i2 = 2131743155;
                } else {
                    i2 = 2131743152;
                }
                textView4.setText(qf6.M0(i2, null));
                v3aVar2.E.setOnClickListener(new r3a(v3aVar2, (byte) 1));
                t3aVar.addView(v3aVar2.E, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (u3aVar = v3aVar2.O) != null && u3aVar.getMessageObject() != null && v3aVar2.O.getMessageObject().k != null) {
                    v3aVar2.O.getMessageObject().k.media_unread = false;
                    v3aVar2.O.invalidate();
                }
                cw1 cw1Var22 = this.a;
                cw1Var22.showDialog(cw1Var22.ya);
                return false;
            }
        }
        return false;
    }

    public final void k(md2 md2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, md2Var.getMessageObject(), null)) {
                eVar.presentFragment(new cw1(bundle));
            }
        }
    }

    @Override
    public final boolean k0(defpackage.md2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.k0(md2, boolean):boolean");
    }

    @Override
    public final boolean k1(md2 md2Var, int i) {
        cw1 cw1Var = this.a;
        if (cw1Var.pc != 0 && md2Var.getMessageObject() != null && cw1Var.pc == md2Var.getMessageObject().f1() && cw1Var.qc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void k2() {
        cw1 cw1Var = this.a;
        if (cw1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", cw1Var.l6);
            bundle.putInt("start_from", 10);
            cw1Var.presentFragment(new eq6(bundle, cw1Var.p1.getSharedMediaPreloader()));
            return;
        }
        c41.b0(cw1Var).Q(2131624213, 36, pl.P2(qf6.H(',', "UnlockSimilarChannelsPremium", cw1Var.getMessagesController().n4.b2.f()), -1, 0, new vu1(this, (byte) 4), null)).j();
    }

    @Override
    public final void l(md2 md2Var) {
        cw1 cw1Var = this.a;
        cw1Var.getNotificationCenter().k(es7.o3, Long.valueOf(cw1Var.l6), md2Var);
    }

    @Override
    public final void l0(md2 md2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        cw1 cw1Var = this.a;
        if (!cw1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) anb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (cw1Var.getParentActivity() != null) {
                if (cw1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || anb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        ly0 ly0Var = new ly0(1, (stb) cw1Var.Da, (Context) cw1Var.getParentActivity(), false);
                        ly0Var.F();
                        ly0Var.O = str;
                        ly0Var.P = false;
                        ly0Var.Q = true;
                        CharSequence[] charSequenceArr = {qf6.M0(2131751724, null)};
                        wh whVar = new wh(cw1Var, str, (byte) 3);
                        ly0Var.L = charSequenceArr;
                        ly0Var.K = whVar;
                        cw1Var.showDialog(ly0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        cw1Var.oa(null, tL_inlineButtonTypeUrl.url, true, md2Var, md2Var.getMessageObject());
                        try {
                            md2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void l1(md2 md2Var, boolean z) {
        f(md2Var, z, false, false);
    }

    @Override
    public final asb l2() {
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
    public final void m2(md2 md2Var) {
        this.a.La(md2Var);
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
                cw1 cw1Var = this.a;
                TLRPC.User user2 = cw1Var.f;
                if (user2 != null && user2.id == j && cw1Var.g4 == 0 && cw1Var.p1 != null) {
                    i3 = ((e) cw1Var).currentAccount;
                    if (ps0.f0(i3, user.id) != null) {
                        cw1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) cw1Var).currentAccount;
                    ps0 f0 = ps0.f0(i, user.id);
                    if (f0 != null) {
                        cw1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = cw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.y3(i4);
                Activity parentActivity = cw1Var.getParentActivity();
                i2 = ((e) cw1Var).classGuid;
                pl.i3(parentActivity, i2);
                cw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void n0(md2 md2Var, int i, int i2) {
        u87 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        cw1 cw1Var = this.a;
        gk5 gk5Var = cw1Var.P1;
        if (gk5Var != null) {
            gk5Var.f(true);
        }
        if (cw1Var.getParentActivity() != null && (messageObject = md2Var.getMessageObject()) != null && (S0 = messageObject.S0()) != null && S0.country != null) {
            try {
                str = new Locale("", S0.country).getDisplayCountry(qf6.D0().y);
            } catch (Exception e) {
                ve4.g(e, true);
                str = S0.country;
            }
            gk5 gk5Var2 = new gk5(cw1Var.getParentActivity(), 3);
            gk5Var2.q(true);
            gk5Var2.L = Layout.Alignment.ALIGN_NORMAL;
            gk5Var2.d = -1L;
            gk5Var2.U = true;
            gk5Var2.e = true;
            gk5Var2.r(12.0f);
            cw1Var.P1 = gk5Var2;
            gk5Var2.r0 = new lk1(this, gk5Var2, (byte) 22);
            gk5Var2.u(pl.U2(qf6.a0(null, null, 2131750805, str)));
            cw1Var.P1.l(cw1Var.L);
            cw1Var.m1.addView(cw1Var.P1, sye.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            cw1Var.m1.post(new cr1(this, md2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final void n1(r87 r87Var) {
        StaticLayout staticLayout = r87Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = r87Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new am2(r87Var.L, charSequence, false), 0, spannableString.length(), 33);
            pl.g(spannableString);
            c41.b0(this.a).i(qf6.M0(2131751979, null)).j();
        }
    }

    @Override
    public final boolean o0(md2 md2Var, TLRPC.Chat chat) {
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
        ss1 ss1Var;
        rs1 rs1Var;
        if (!i()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(oe2.K(chat, false));
        cw1 cw1Var = this.a;
        if (!isEmpty && cw1Var.e != null && (((ss1Var = cw1Var.d1) == null || ss1Var.getVisibility() != 0) && ((rs1Var = cw1Var.T) == null || rs1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = cw1Var.e;
        if (chat2 != null && ((cw1Var.s4 == 0 || cw1Var.x4) && (!oe2.T(chat2) || cw1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = cw1Var.e;
        if (chat3 != null && chat3.id == chat.id && !cw1Var.j8()) {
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
        TLRPC.ChatFull N0 = cw1Var.getMessagesController().N0(chat.id);
        if (N0 == null) {
            i5 = ((e) cw1Var).classGuid;
            er5 m = er5.m(ygc.t0, 0, chat);
            er5 m2 = er5.m(ygc.t0, 1, chat);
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
            wc0Var = new wc0(m, m2, null, str, null, null, bitmapDrawable, chat, cd0VarArr, new yc0(i5, es7.T, chat));
        } else {
            wc0Var = wc0.a(chat, N0, cd0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (qk4.i(wc0Var)) {
            qk4.t().J((ViewGroup) cw1Var.fragmentView, cw1Var.Da, wc0Var, new qe(this, chat, md2Var, (byte) 16));
            return true;
        }
        dy5 K = dy5.K(cw1Var, md2Var);
        K.b(2131232274, qf6.M0(2131747500, str2), new yu1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232096;
            i10 = 2131747525;
        } else {
            i9 = 2131232121;
            i10 = 2131747513;
        }
        K.l(i9, qf6.M0(i10, str2), new ko1(this, md2Var, chat, (byte) 8), i6);
        K.l(2131232230, qf6.M0(2131748352, str2), new yu1(this, chat, (byte) 2), i7);
        K.l(2131232362, qf6.M0(2131753743, str2), new yu1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -pl.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void p(md2 md2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        stb stbVar;
        stb stbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        u87 messageObject = md2Var.getMessageObject();
        TLRPC.MessageMedia n1 = u87.n1(messageObject);
        if (messageMedia != null && messageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                u1(md2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            cw1 cw1Var = this.a;
            if (geoPoint != null) {
                if (pl.J1(cw1Var)) {
                    wg6 wg6Var = new wg6(3);
                    stbVar2 = ((e) cw1Var).resourceProvider;
                    wg6Var.setResourceProvider(stbVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = cw1Var.getMessagesController().y1(cw1Var.a());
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
                    wg6Var.V0 = false;
                    wg6Var.G0(new u87(ygc.t0, tL_message, false, false));
                    cw1Var.presentFragment(wg6Var);
                }
            } else if (u87.O2(messageMedia.document)) {
                py2.e().m(cw1Var.getParentActivity());
                py2.e().l(new kv1(this, tL_messageMediaPoll, pollAnswer, md2Var));
                py2 e = py2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (u87.I2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                u87 messageObject2 = md2Var.getMessageObject();
                stbVar = ((e) cw1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, stbVar, 200);
            } else if (u87.K3(messageMedia.document)) {
                u87 u87Var = MediaController.z().v0;
                if (MediaController.z().H(messageObject) && u87Var != null) {
                    boolean z3 = u87Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.z().G()) {
                            MediaController.z().V(u87Var);
                            return;
                        } else {
                            MediaController.z().U(u87Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message O5 = cw1.O5(message);
                O5.media = messageMedia;
                O5.attachPath = om8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) cw1Var).currentAccount;
                u87 u87Var2 = new u87(i8, O5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                u87Var2.m0 = z;
                arrayList.add(u87Var2);
                if (MediaController.z().H(messageObject)) {
                    MediaController.z().m(false, true, false, false);
                }
                MediaController.z().q0(arrayList, u87Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !u87.K4(document5)) {
                    i6 = ((e) cw1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    sf4 sf4Var = new sf4(i6, messageObject, document6, om8.c(i, messageObject.k));
                    if (sf4Var.g) {
                        qe4.H(i6).g(document6);
                        sf4Var.a();
                        md2Var.b0();
                        return;
                    } else if (!sf4Var.f) {
                        qe4.H(i6).Z(document6, messageObject, 2, 0);
                        sf4Var.a();
                        md2Var.b0();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message O52 = cw1.O5(message2);
                        O52.media = messageMedia;
                        O52.attachPath = om8.c(i, message2);
                        i7 = ((e) cw1Var).currentAccount;
                        u87 u87Var3 = new u87(i7, O52, false, true);
                        if (u87.y(messageMedia.document)) {
                            PhotoViewer.r0().T1(null, cw1Var, cw1Var.Da);
                            PhotoViewer r0 = PhotoViewer.r0();
                            if (u87Var3.D != 0) {
                                j = cw1Var.l6;
                                j2 = cw1Var.d7;
                                j3 = cw1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            r0.l1(u87Var3, cw1Var, j, j2, j3, cw1Var.fb);
                            return;
                        }
                        try {
                            pl.t2(u87Var3, cw1Var.getParentActivity(), cw1Var.Da, false);
                            return;
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                            cw1Var.F4(u87Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || u87.K4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message O53 = cw1.O5(message3);
                    O53.media = messageMedia3;
                    O53.attachPath = om8.c(-2, message3);
                    i5 = ((e) cw1Var).currentAccount;
                    arrayList3.add(new u87(i5, O53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || u87.K4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message O54 = cw1.O5(message3);
                    O54.media = messageMedia2;
                    O54.attachPath = om8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    O54.message = pollResults2.solution;
                    O54.entities = pollResults2.solution_entities;
                    i4 = ((e) cw1Var).currentAccount;
                    arrayList3.add(new u87(i4, O54, false, true));
                    arrayList2.add(-3);
                }
                yyb.b(tL_messageMediaPoll.poll, cw1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || u87.K4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message O55 = cw1.O5(message3);
                        O55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        O55.message = tL_textWithEntities2.text;
                        O55.entities = tL_textWithEntities2.entities;
                        O55.attachPath = om8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) cw1Var).currentAccount;
                        arrayList3.add(new u87(i3, O55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.r0().T1(null, cw1Var, cw1Var.Da);
                    PhotoViewer.r0().n1(arrayList3, i10, cw1Var.a(), 0L, 0L, cw1Var.gb);
                }
            }
        }
    }

    @Override
    public final void q0(defpackage.md2 r26, float r27, float r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.q0(md2, float, float, boolean):void");
    }

    @Override
    public final void q1(md2 md2Var, int i) {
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
        u87 messageObject = md2Var.getMessageObject();
        boolean z2 = false;
        fv1 fv1Var = null;
        fv1 fv1Var2 = null;
        File file = null;
        fv1 fv1Var3 = null;
        fv1 fv1Var4 = null;
        if (i == 19) {
            k11 k11Var = this.a.tc;
            if (k11Var != null) {
                k11Var.a(true);
            }
            cw1 cw1Var = this.a;
            if (md2Var.getMessageObject() != null) {
                fv1Var2 = new fv1(this, md2Var, (byte) 2);
            }
            cw1Var.tc = fv1Var2;
            cw1 cw1Var2 = this.a;
            final k11 k11Var2 = cw1Var2.tc;
            final Activity parentActivity = cw1Var2.getParentActivity();
            final stb resourceProvider = this.a.getResourceProvider();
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
            TLRPC.Chat M02 = ah7.s1(ygc.t0).M0(Long.valueOf(-messageObject.a1()));
            if (M02 != null && oe2.V(M02)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            mo0.e(messageObject, new qic(atomicBoolean, k11Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final k11 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final stb g;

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
                        stb stbVar = this.g;
                        if (z3) {
                            wn0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, stbVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            wn0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, stbVar);
                        }
                    }
                }
            }, new ln0(atomicBoolean, k11Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = e21.a;
            org.telegram.messenger.a.q();
            l11.u(this.a.getParentActivity(), e21.g);
        } else if (i == 84) {
            this.a.Ka(md2Var);
        } else if (i == 80) {
            cw1 cw1Var3 = this.a;
            dn dnVar = bo8.H1;
            if (cw1Var3.getParentActivity() != null) {
                cw1Var3.showDialog(new bo8(cw1Var3.getContext(), cw1Var3.getCurrentAccount(), messageObject, cw1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                u02 u02Var = this.a.c4;
                if (u02Var != null) {
                    String str = webPage2.url;
                    ed4 ed4Var = u02Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(ed4Var.a) || uptimeMillis - ed4Var.b >= 1000) {
                        ed4Var.a = str;
                        ed4Var.b = uptimeMillis;
                        u02Var.a(messageObject, "open_iv", null, null, false);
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
                user2 = ah7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            cw1 cw1Var4 = this.a;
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
                cw1Var4.presentFragment(new ProfileActivity(bundle, null));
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
                cw1Var4.showDialog(new rc8(cw1Var4, null, user2, null, file, fc8.i(str2, false), str4, str5, cw1Var4.Da));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new cw1(x07.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = ah7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    M0 = messageObject.Z1.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = zzb.k(new StringBuilder("+"), user.phone, fc8.g());
                } else {
                    String str6 = u87.o1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = fc8.g().f(str6);
                    } else {
                        M0 = qf6.M0(2131747546, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new zv2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.r4()) {
                this.a.Y9(messageObject, false, false);
                if (messageObject.T0 != null) {
                    k11 k11Var3 = this.a.tc;
                    if (k11Var3 != null) {
                        k11Var3.a(true);
                    }
                    cw1 cw1Var5 = this.a;
                    if (md2Var.getMessageObject() != null) {
                        fv1Var3 = new fv1(this, md2Var, (byte) 4);
                    }
                    cw1Var5.tc = fv1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    cw1 cw1Var6 = this.a;
                    l11.t(parentActivity2, parse, true, false, false, cw1Var6.tc, null, false, cw1Var6.getMessagesController().n4.K2.f, false, false);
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
                            storyItem.dialogId = vh3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, fcb.a(this.a.A0));
                            return;
                        }
                    }
                }
                if (!this.a.ta(webPage3.url, md2Var, null, messageObject.f1(), 2)) {
                    k11 k11Var4 = this.a.tc;
                    if (k11Var4 != null) {
                        k11Var4.a(true);
                    }
                    cw1 cw1Var7 = this.a;
                    if (md2Var.getMessageObject() != null) {
                        fv1Var4 = new fv1(this, md2Var, (byte) 5);
                    }
                    cw1Var7.tc = fv1Var4;
                    l11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.tc, null, false, true, false, false);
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
                k11 k11Var5 = this.a.tc;
                if (k11Var5 != null) {
                    k11Var5.a(true);
                }
                cw1 cw1Var8 = this.a;
                if (md2Var.getMessageObject() != null) {
                    fv1Var = new fv1(this, md2Var, (byte) 3);
                }
                cw1Var8.tc = fv1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (iw6.d0(i2).q0(group) == null) {
                        this.a.tc.d();
                        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.tc.b = new he(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new r91((byte) 1, this, z2)), (byte) 21);
                        return;
                    }
                }
                l11.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.tc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final void r() {
        this.a.Cc();
    }

    @Override
    public final void r0() {
        md2 md2Var;
        u87 messageObject;
        tm m;
        cw1 cw1Var = this.a;
        if (!cw1Var.A3 && !mka.v0 && cw1Var.A0 != null && cw1Var.getParentActivity() != null && cw1Var.fragmentView != null) {
            gk5 gk5Var = cw1Var.I2;
            if (gk5Var != null) {
                if (gk5Var.W) {
                    return;
                }
            } else {
                int indexOfChild = cw1Var.m1.indexOfChild(cw1Var.U);
                if (indexOfChild != -1) {
                    gk5 x4 = cw1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    cw1Var.I2 = x4;
                    x4.d = 10000L;
                    x4.m(cw1Var.getParentActivity().getResources().getDrawable(2131232815).mutate());
                    cw1Var.I2.u(qf6.M0(2131753747, null));
                } else {
                    return;
                }
            }
            int childCount = cw1Var.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = cw1Var.A0.getChildAt(i);
                if ((childAt instanceof md2) && (messageObject = (md2Var = (md2) childAt).getMessageObject()) != null && u87.L4(messageObject.k) && (m = md2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !cw1Var.I2.W) {
                    ImageReceiver photoImage = md2Var.getPhotoImage();
                    float w7 = cw1Var.w7(md2Var, photoImage.M0);
                    float f = photoImage.O0;
                    View view = (View) md2Var.getParent();
                    float w72 = cw1Var.w7(md2Var, -md2Var.getTop());
                    if (w7 <= pl.M(80.0f)) {
                        continue;
                    } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        cw1Var.ac = md2Var;
                        gk5 gk5Var2 = cw1Var.I2;
                        gk5Var2.r0 = new no1(cw1Var, (byte) 9);
                        gk5Var2.x(cw1Var.v7(md2Var, md2Var.getNoSoundIconCenterX()), w7, true);
                        mka.C(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void r1(md2 md2Var, boolean z, boolean z2) {
        f(md2Var, z, false, z2);
    }

    @Override
    public final boolean s0(defpackage.md2 r49, org.telegram.tgnet.TLRPC.PollAnswer r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mv1.s0(md2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final void t1(u87 u87Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            cw1 cw1Var = this.a;
            mx3.D0(cw1Var, u87Var, cw1Var.fb, str2, str3, str4, str, i, i2, -1, cw1Var.X7());
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override
    public final String u(long j) {
        TLRPC.Peer peer;
        String C0;
        cw1 cw1Var = this.a;
        if (!mhc.w(cw1Var.f)) {
            TLRPC.Chat chat = cw1Var.e;
            if (chat != null && !oe2.V(chat) && (C0 = cw1Var.getMessagesController().C0(cw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = cw1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return qf6.M0(2131743661, null);
            }
        }
        return null;
    }

    @Override
    public final void u0(md2 md2Var, long j) {
        Bundle k = x07.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, md2Var.getMessageObject(), null)) {
            eVar.presentFragment(new cw1(k));
        }
    }

    @Override
    public final void u1(md2 md2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        iv1 iv1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && l11.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        cw1 cw1Var = this.a;
        u02 u02Var = cw1Var.c4;
        if (u02Var != null) {
            u02Var.b(md2Var.getMessageObject(), str);
        }
        k11 k11Var = cw1Var.tc;
        if (k11Var != null) {
            k11Var.a(true);
        }
        if (md2Var.getMessageObject() == null) {
            iv1Var = null;
        } else {
            iv1Var = new iv1(this, md2Var);
        }
        cw1Var.tc = iv1Var;
        if (!z2 && !l11.g(parse, false, null)) {
            rj.o0(cw1Var, str, true, true, true, !z2, cw1Var.tc, webPage, cw1Var.Da);
        } else {
            l11.t(cw1Var.getParentActivity(), parse, true, true, false, cw1Var.tc, null, false, true, false, false);
        }
    }

    @Override
    public final void v(md2 md2Var, float f, float f2) {
        cw1 cw1Var = this.a;
        cw1Var.Y5(md2Var, false, false, f, f2, true, false, false);
        cw1Var.A0.getClass();
        cw1Var.Ec(RecyclerView.S(md2Var));
    }

    @Override
    public final void v1(md2 md2Var) {
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final boolean w0(md2 md2Var) {
        int i;
        u87 messageObject;
        TLRPC.Message message;
        if (md2Var != null) {
            cw1 cw1Var = this.a;
            if (cw1Var.getParentActivity() != null) {
                i = ((e) cw1Var).currentAccount;
                if (ah7.s1(i).E4() && (messageObject = md2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.L2 || message.translatedRichMessage == null) {
                        return messageObject.u(cw1Var.e);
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
        cw1 cw1Var = this.a;
        if (cw1Var.m1.getKeyboardHeight() + cw1Var.Na >= pl.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y0(long j) {
        TLRPC.ChatFull N0;
        cw1 cw1Var = this.a;
        TLRPC.Chat chat = cw1Var.e;
        if (chat == null || oe2.V(chat)) {
            return false;
        }
        ah7 messagesController = cw1Var.getMessagesController();
        long j2 = cw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        bm6 bm6Var = (bm6) messagesController.s1.f(j2);
        if (bm6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) bm6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void y1(md2 md2Var, gr0 gr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        u87 messageObject = md2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = gr0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            cw1 cw1Var = this.a;
            if (b == 1) {
                long n = vh3.n(message.from_id);
                y0 y0Var = new y0(this, message, (byte) 28);
                Pattern pattern = rj.a;
                Activity parentActivity = cw1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = qf6.M0(2131744024, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = pl.U2(qf6.a0(null, null, 2131744023, ah7.s1(ygc.t0).A1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                uub.X(editText, wtb.G6, null);
                editText.setHint(qf6.M0(2131744022, null));
                uub.D(editText, wtb.H6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(wtb.T(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new ij(parentActivity)});
                if (qf6.a0) {
                    i3 = pl.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = pl.M(8.0f);
                if (qf6.a0) {
                    M = 0;
                } else {
                    M = pl.M(24.0f);
                }
                editText.setPadding(i3, M2, M, pl.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(qf6.M0(2131751561, null), new o(y0Var, editText, (byte) 4));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                qdVar.O = new ef(editText, (byte) 0);
                frameLayout.addView(editText, sye.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                pl.f3(new c1(editText, (byte) 11), 100L);
                cw1Var.showDialog(qdVar);
                TextView textView = (TextView) qdVar.c(-1);
                if (textView != null) {
                    uub.X(textView, wtb.q7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) cw1Var).currentAccount;
                    boolean A = oe2.A(i, cw1Var.e, 24);
                    if (A) {
                        i2 = ((e) cw1Var).currentAccount;
                        oe2.A(i2, cw1Var.e, 5);
                    }
                    tg tgVar = new tg(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    cw1Var.s5(tgVar, wj.m(starsAmount), !A);
                }
            } else if (b == 3) {
                cw1Var.Y5(md2Var, true, false, md2Var.getLastTouchX(), md2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                cw1Var.g2.k(messageObject.Z1(), true);
            }
        }
    }

    @Override
    public final void z(md2 md2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        qg7 qg7Var;
        Integer num;
        er5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        cw1 cw1Var = this.a;
        if (isEmpty) {
            i = ((e) cw1Var).currentAccount;
            qq8 qq8Var = new qq8(cw1Var, i, user, null, null, cw1Var.Da);
            md2Var.getLocationOnScreen(new int[2]);
            qq8Var.m2 = md2Var.getNameStatusX();
            qq8Var.n2 = md2Var.getNameStatusY();
            qq8Var.q2 = md2Var.getScaleX();
            qq8Var.o2 = md2Var.getLeft();
            qq8Var.p2 = md2Var.getTop();
            qq8Var.r2 = md2Var;
            int f = mhc.f(user);
            if (f >= 7) {
                i2 = ((e) cw1Var).currentAccount;
                rg7 rg7Var = ah7.s1(i2).H3;
                if (rg7Var != null) {
                    qg7Var = rg7Var.d(f);
                } else {
                    qg7Var = null;
                }
                if (qg7Var != null) {
                    num = Integer.valueOf(qg7Var.f());
                } else {
                    num = null;
                }
                qq8Var.l2 = num;
            } else {
                qq8Var.l2 = Integer.valueOf(cw1Var.getThemedColor(wtb.r8[f]));
            }
            cm cmVar = md2Var.Ga;
            if (cmVar != null && (cmVar.f[0] instanceof em)) {
                qq8Var.q2 *= 0.95f;
                if (document != null) {
                    bf0 bf0Var = new bf0(cw1Var.getParentActivity());
                    cmb d = nr3.d(document.thumbs, wtb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = er5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && u87.L2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = er5.b(document);
                        str2 = "160_160";
                    }
                    er5 er5Var = b;
                    String str3 = str2;
                    bf0Var.setLayerNum(7);
                    bf0Var.setRoundRadius(pl.M(4.0f));
                    bf0Var.k(er5Var, str3, er5.c(x, document), "140_140", d, document);
                    if (u87.C4(document)) {
                        Integer num2 = qq8Var.l2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = cw1Var.getThemedColor(wtb.v6);
                        }
                        bf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        qq8Var.t2 = u87.j1(document);
                    } else {
                        qq8Var.t2 = u87.j1(document);
                    }
                    qq8Var.s2 = bf0Var;
                    qq8Var.v2 = true;
                }
            }
            cw1Var.showDialog(qq8Var);
            return;
        }
        l11.u(cw1Var.getParentActivity(), "https://" + cw1Var.getMessagesController().P2 + "/nft/" + str);
    }

    @Override
    public final void z1() {
        stb stbVar;
        cw1 cw1Var = this.a;
        if (cw1Var.m1 != null && cw1Var.getParentActivity() != null) {
            Context context = cw1Var.m1.getContext();
            stbVar = ((e) cw1Var).resourceProvider;
            sh5.U0(context, cw1Var, stbVar, null);
        }
    }
}
