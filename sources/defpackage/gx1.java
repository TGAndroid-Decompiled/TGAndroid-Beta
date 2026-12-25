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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
import org.telegram.tlgen.TLMethod_messages_getRichMessage;
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
import org.telegram.tlgen.TLMethod_messages_toggleTodoCompleted;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class gx1 implements wf2 {
    public final wx1 a;

    public gx1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override
    public final boolean A(defpackage.dg2 r38, org.telegram.tgnet.TLRPC.TodoItem r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx1.A(dg2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void B0(defpackage.dg2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx1.B0(dg2):void");
    }

    @Override
    public final void B1(dg2 dg2Var, TLObject tLObject, boolean z) {
        dx5 dx5Var;
        int i;
        long j;
        int i2;
        dx5 dx5Var2;
        wx1 wx1Var = this.a;
        if (wx1Var.getParentActivity() != null && tLObject != null) {
            dx5Var = ((e) wx1Var).parentLayout;
            if (dx5Var != null) {
                dx5Var2 = ((e) wx1Var).parentLayout;
                if (((ActionBarLayout) dx5Var2).w()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, wx1Var.getResourceProvider(), wx1Var.getParentActivity());
                f8c.h(d7c.A8, wx1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                c8 c8Var = new c8(wx1Var.getParentActivity(), false, false);
                c8Var.k(uo6.M0(2131747376, null), 2131232103, null);
                c8Var.setMinimumWidth(160);
                c8Var.setOnClickListener(new x91(this, (byte) 11));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(wx1Var.getParentActivity(), false, false);
                c8Var2.k(uo6.M0(2131746226, null), 2131232059, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new b0(this, (TLRPC.Chat) tLObject, dg2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                wx1 wx1Var2 = new wx1(bundle);
                wx1Var2.ra = true;
                wx1Var.presentFragmentAsPreviewWithMenu(wx1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                wx1Var.v5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (fh2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) wx1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) wx1Var).currentAccount;
                vi4 vi4Var = new vi4(j2, j, 0, "open_channel", null, "channel_rec", null, si4.g(i2), Utilities.b.nextLong());
                String i3 = si4.i(i);
                if (i3 != null) {
                    si4.e.postRunnable(new mi4(i3, vi4Var, (byte) 0));
                }
            }
            wx1Var.presentFragment(new wx1(bundle));
        }
    }

    @Override
    public final void D(dg2 dg2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (dg2Var != null && document != null) {
            wx1 wx1Var = this.a;
            if (wx1Var.getParentLayout() != null && V1(dg2Var)) {
                boolean V3 = qh7.V3(document);
                dg2Var.setScrimBlockBounds(rectF);
                d76 K = d76.K(wx1Var, dg2Var);
                if (V3) {
                    i = 2131745473;
                } else {
                    i = 2131745493;
                }
                K.b(2131232129, uo6.M0(i, null), new hr1(this, dg2Var, document, (byte) 3), false);
                K.p = new qw1(dg2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void D1(dg2 dg2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull P0;
        TLRPC.User currentUser = dg2Var.getCurrentUser();
        wx1 wx1Var = this.a;
        if (cn.G1(wx1Var.getParentActivity()) && (chat = wx1Var.e) != null && currentUser != null && !fh2.V(chat)) {
            cq7 messagesController = wx1Var.getMessagesController();
            long j = wx1Var.e.id;
            long j2 = currentUser.id;
            jv6 jv6Var = (jv6) messagesController.v1.f(j);
            if (jv6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    chatParticipant = P0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) jv6Var.f(j2);
            d(dg2Var, chatParticipant);
        }
    }

    @Override
    public final void E(dg2 dg2Var) {
        qh7 messageObject = dg2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.u6(true);
        wx1 wx1Var = this.a;
        wx1Var.getMessagesStorage().c2(qh7.E0(messageObject.k), messageObject.k);
        wx1Var.getMessagesController().o4.h(messageObject, true, false);
        e(dg2Var, true, false, true);
    }

    @Override
    public final void F(defpackage.dg2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx1.F(dg2, int, float, float, boolean):void");
    }

    @Override
    public final boolean F0(dg2 dg2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean x3 = qh7.x3(dg2Var.getMessageObject().k);
        wx1 wx1Var = this.a;
        if (x3) {
            TLRPC.Message message = dg2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = im3.n(peer2);
            b61 b0 = b61.b0(wx1Var);
            i2 = ((e) wx1Var).currentAccount;
            b0.Q(2131624133, 36, cn.W2(uo6.a0(null, null, 2131743534, im3.k(i2, n)))).k(true);
            return false;
        } else if (!dg2Var.getMessageObject().q()) {
            TLRPC.Message message2 = dg2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = im3.n(peer);
            b61 b02 = b61.b0(wx1Var);
            i = ((e) wx1Var).currentAccount;
            b02.Q(2131624133, 36, cn.W2(uo6.a0(null, null, 2131743535, im3.k(i, n2)))).k(true);
            return false;
        } else if (!wx1Var.getUserConfig().p()) {
            b61.b0(wx1Var).Q(2131624228, 36, cn.R2(uo6.M0(2131743511, null), -1, 2, new ow1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = fh2.M(wx1Var.e, wx1Var.x8, true);
            final epa sendMessagesHelper = wx1Var.getSendMessagesHelper();
            final qh7 messageObject = dg2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(qh7.E0(messageObject.k)), Integer.valueOf(messageObject.i1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLMethod_messages_toggleTodoCompleted tLMethod_messages_toggleTodoCompleted = new TLMethod_messages_toggleTodoCompleted();
            tLMethod_messages_toggleTodoCompleted.msg_id = messageObject.i1();
            tLMethod_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().n1(qh7.E0(messageObject.k));
            if (z) {
                tLMethod_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tLMethod_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    epa epaVar = epa.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final qs7 messagesStorage = epaVar.getMessagesStorage();
                        qh7 qh7Var = messageObject;
                        final long E0 = qh7.E0(qh7Var.k);
                        final int i1 = qh7Var.i1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        nv3 nv3Var = messagesStorage.a;
                        final long j = M;
                        nv3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.wr7.run():void");
                            }
                        });
                        epaVar.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    }
                    cn.g3(new zd4(epaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void F1(dg2 dg2Var) {
        qh7 messageObject = dg2Var.getMessageObject();
        wx1 wx1Var = this.a;
        wx1Var.z5 = messageObject;
        wx1Var.I7();
    }

    @Override
    public final boolean G() {
        SparseArray[] sparseArrayArr = this.a.s6;
        if (sparseArrayArr[1].size() + sparseArrayArr[0].size() <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final cu8 G1() {
        return this.a.eb;
    }

    @Override
    public final void H(dg2 dg2Var, CharacterStyle characterStyle, boolean z) {
        w22 w22Var;
        String str;
        wx1 wx1Var = this.a;
        if (!z && (w22Var = wx1Var.g4) != null) {
            qh7 messageObject = dg2Var.getMessageObject();
            if (characterStyle instanceof fsc) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof jx4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            w22Var.b(messageObject, str);
        }
        wx1Var.s6(characterStyle, z, dg2Var.getMessageObject(), dg2Var);
    }

    @Override
    public final void H0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        wx1 wx1Var = this.a;
        if (!wx1Var.i8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (wx1Var.getParentActivity() != null) {
                if (wx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    ju1 ju1Var = wx1Var.e0;
                    qh7 messageObject = dg2Var.getMessageObject();
                    qh7 messageObject2 = dg2Var.getMessageObject();
                    at1 at1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    j31 j31Var = wx1Var.Jc;
                    if (j31Var != null) {
                        j31Var.a(true);
                        wx1Var.Jc = null;
                    }
                    if (str != null && dg2Var.getMessageObject() != null) {
                        at1Var = new at1(wx1Var, dg2Var.getMessageObject().i1(), str, dg2Var, (byte) 1);
                        wx1Var.Jc = at1Var;
                    } else {
                        wx1Var.Jc = null;
                    }
                    ju1Var.w0(keyboardButtonProto, messageObject, messageObject2, at1Var);
                }
            }
        }
    }

    @Override
    public final void H1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new xo2(str2, str, false), 0, spannableString.length(), 33);
        cn.g(spannableString);
        b61.b0(this.a).i(uo6.M0(2131751945, null)).j();
    }

    @Override
    public final boolean I() {
        wx1 wx1Var = this.a;
        if (!lvc.B(wx1Var.f) && !lvc.D(wx1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean I1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx1.I1(long):boolean");
    }

    @Override
    public final void K0(dg2 dg2Var) {
        int i;
        int i2;
        wt1 wt1Var;
        qh7 primaryMessageObject = dg2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.k3 = !primaryMessageObject.k3;
            primaryMessageObject.M1 = true;
            wx1 wx1Var = this.a;
            tt1 tt1Var = wx1Var.E0;
            if (tt1Var != null && (wt1Var = wx1Var.G0) != null && wt1Var.y < 0) {
                for (int childCount = tt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = wx1Var.E0.getChildAt(childCount);
                    wx1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && lje.d(childAt)) {
                        i2 = wx1Var.o7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            wx1Var.od(primaryMessageObject, false);
            ss5 ss5Var = wx1Var.T1;
            if (ss5Var != null) {
                ss5Var.f(true);
            }
            if (i >= 0 && dg2Var.getCurrentMessagesGroup() == null) {
                wx1Var.G0.g1(i, i2);
            }
        }
    }

    @Override
    public final void K1(dg2 dg2Var, mj8 mj8Var) {
        TLRPC.Message message;
        if (dg2Var == null) {
            mj8Var.run();
            return;
        }
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.z4() || messageObject.k3()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        mj8Var.run();
    }

    @Override
    public final void L0(dg2 dg2Var, float f, float f2) {
        this.a.e6(dg2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void M1(dg2 dg2Var) {
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.m6();
            messageObject.M1 = true;
            dg2Var.M1();
            dg2Var.requestLayout();
            this.a.H0.M(messageObject, false, false);
        }
    }

    @Override
    public final int N() {
        return this.a.k4;
    }

    @Override
    public final String N0(dg2 dg2Var) {
        wx1 wx1Var;
        int i;
        if (dg2Var.getMessageObject() != null && (i = (wx1Var = this.a).Fc) != 0 && i == dg2Var.getMessageObject().i1() && wx1Var.Gc == 3) {
            return wx1Var.Ic;
        }
        return null;
    }

    @Override
    public final void O(dg2 dg2Var) {
        qh7 primaryMessageObject = dg2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.od(primaryMessageObject, false);
    }

    @Override
    public final void O0(dg2 dg2Var) {
        if (dg2Var.getMessageObject().K3()) {
            Q0();
            return;
        }
        wx1 wx1Var = this.a;
        if (!wx1Var.E3 && wx1Var.E0 != null && wx1Var.getParentActivity() != null && wx1Var.fragmentView != null) {
            if (wx1Var.N2 == null) {
                int indexOfChild = wx1Var.q1.indexOfChild(wx1Var.Y);
                if (indexOfChild != -1) {
                    ss5 D4 = wx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    wx1Var.N2 = D4;
                    D4.v(uo6.M0(2131748971, null));
                } else {
                    return;
                }
            }
            qh7 messageObject = dg2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = dg2Var.getCurrentUser();
                float compactForwardHintTop = dg2Var.getCompactForwardHintTop();
                if (Float.isNaN(compactForwardHintTop)) {
                    if (currentUser != null && currentUser.id == 0) {
                        compactForwardHintTop = (dg2Var.getMeasuredHeight() - Math.max(0, dg2Var.getBottom() - ((View) dg2Var.getParent()).getMeasuredHeight())) - cn.M(50.0f);
                    } else {
                        compactForwardHintTop = cn.M(22.0f);
                        if (!messageObject.a4() && dg2Var.E9 && dg2Var.p9 != null) {
                            compactForwardHintTop += cn.M(20.0f);
                        }
                    }
                }
                if (wx1Var.C7(dg2Var, compactForwardHintTop) > cn.M(80.0f)) {
                    wx1Var.N2.z(wx1Var.B7(dg2Var, dg2Var.getForwardNameCenterX()), wx1Var.C7(dg2Var, compactForwardHintTop) - cn.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final int P(dg2 dg2Var) {
        yw8 yw8Var;
        wx1 wx1Var = this.a;
        if (wx1Var.Md.f && (yw8Var = wx1Var.Vd) != null && yw8Var.n == dg2Var && yw8Var.a.getWidth() > 0) {
            return wx1Var.Vd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final boolean P0(dg2 dg2Var, TL_iv.PageBlock pageBlock) {
        qh7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (dg2Var != null && pageBlock != null) {
            wx1 wx1Var = this.a;
            if (wx1Var.getParentActivity() != null && (messageObject = dg2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    o0a o0aVar = (o0a) arrayList2.get(i);
                    if (o0aVar instanceof b1a) {
                        arrayList.add(((b1a) o0aVar).w0);
                    } else if (o0aVar instanceof n1a) {
                        arrayList.add(((n1a) o0aVar).w0);
                    } else if (o0aVar instanceof t0a) {
                        ArrayList arrayList3 = ((t0a) o0aVar).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((i0a) obj).b);
                        }
                    } else if (o0aVar instanceof f1a) {
                        ArrayList arrayList4 = ((f1a) o0aVar).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((i0a) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.U1(null, wx1Var, null);
                    return r0.n1(null, null, null, null, null, null, null, indexOf, new mw1(wx1Var, arrayList), null, 0L, 0L, 0L, true, new lw1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final void Q(dg2 dg2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        wx1 wx1Var = this.a;
        if (wx1Var.getParentActivity() != null) {
            if (wx1Var.Fa == null) {
                di9 di9Var = new di9(wx1Var.getParentActivity());
                wx1Var.Fa = di9Var;
                wx1Var.q1.addView(di9Var, eff.e(-1, -1, 48));
            }
            di9 di9Var2 = wx1Var.Fa;
            HashMap hashMap = di9Var2.a;
            ArrayList arrayList = di9Var2.c;
            arrayList.clear();
            int i = di9Var2.d;
            yuc h = yuc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = i57.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && cq7.w1(i).b2(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = cq7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !im3.B(j3)) {
                        if (im3.D(dialog.id)) {
                            TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(dialog.id));
                            if (b2 != null && !lvc.v(b2) && !lvc.z(b2) && !lvc.C(b2.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-dialog.id));
                            if (O0 != null && !O0.forum && !fh2.r0(O0) && ((!O0.gigagroup || fh2.N(O0)) && (!fh2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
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
            String b = di9.b(dg2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && im3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                ci9 ci9Var = new ci9(di9Var2, dg2Var, arrayList5, new jg9(di9Var2, b, (byte) 8));
                ci9Var.setBounds(0, 0, di9Var2.getMeasuredWidth(), di9Var2.getMeasuredHeight());
                ci9Var.setCallback(di9Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, ci9Var);
                }
            }
        }
    }

    @Override
    public final void Q0() {
        wx1 wx1Var = this.a;
        wx1Var.o6();
        UndoView undoView = wx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, wx1Var.p6, null);
    }

    @Override
    public final boolean Q1(qh7 qh7Var) {
        return !this.a.s.containsKey(qh7Var);
    }

    @Override
    public final gy1 R() {
        return this.a.Zc;
    }

    @Override
    public final void R0(dg2 dg2Var) {
        wx1 wx1Var = this.a;
        if (!wx1Var.getMessagesController().m5()) {
            ef efVar = new ef(3, null, wx1Var.getParentActivity());
            efVar.r(200L);
            wx1Var.getMessagesController().T0(new se(this, efVar, dg2Var, (byte) 11));
            return;
        }
        if (dg2Var.getMessageObject() != null) {
            dg2Var.getMessageObject().u2 = Boolean.FALSE;
        }
        dg2Var.a4();
    }

    @Override
    public final void R1(dg2 dg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        qh7 messageObject;
        if (chat == null) {
            return;
        }
        wx1 wx1Var = this.a;
        aVar = ((e) wx1Var).actionBar;
        if (!aVar.E() && !wx1Var.j8()) {
            if (!z && chat.signature_profiles && (messageObject = dg2Var.getMessageObject()) != null && qh7.E0(messageObject.k) != 1271266957) {
                wx1Var.Ma(im3.n(messageObject.k.from_id));
                return;
            } else {
                h(dg2Var, chat, i, z);
                return;
            }
        }
        wx1Var.Za(dg2Var, f, f2, true);
    }

    @Override
    public final void S(qh7 qh7Var) {
        this.a.s.put(qh7Var, Boolean.TRUE);
    }

    @Override
    public final void S0(dg2 dg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.u6(dg2Var, reactionCount, z, f, f2);
    }

    @Override
    public final void S1(dg2 dg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        wx1 wx1Var = this.a;
        wx1Var.getSendMessagesHelper().m0(true, dg2Var.getMessageObject(), keyboardInlineButton, null, null, wx1Var);
    }

    @Override
    public final void T(dg2 dg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        bt1 bt1Var;
        int i;
        pr7 pr7Var;
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            wx1 wx1Var = this.a;
            j31 j31Var = wx1Var.Jc;
            if (j31Var != null) {
                j31Var.a(true);
                wx1Var.Jc = null;
            }
            if (dg2Var.getMessageObject() == null) {
                wx1Var.Jc = null;
                bt1Var = null;
            } else {
                bt1Var = new bt1(wx1Var, dg2Var.getMessageObject().i1(), dg2Var, (byte) 1);
                wx1Var.Jc = bt1Var;
            }
            i = ((e) this.a).currentAccount;
            zfb v = zfb.v(i, false);
            Objects.requireNonNull(bt1Var);
            xq1 xq1Var = new xq1(bt1Var, (byte) 11);
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            z6c F = zfb.F();
            if (messageObject != null && context != null) {
                long E0 = qh7.E0(messageObject.k);
                int i1 = messageObject.i1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = cq7.w1(v.a).n1(E0);
                tL_inputInvoiceMessage.msg_id = i1;
                TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                JSONObject u = rz0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                }
                tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                pr7Var = new pr7(v, ConnectionsManager.getInstance(v.a).sendRequest(tLMethod_payments_getPaymentForm, new vw0(v, messageObject, tL_inputInvoiceMessage, xq1Var, (byte) 24)), (byte) 24);
            } else {
                pr7Var = null;
            }
            if (pr7Var != null) {
                bt1Var.b = pr7Var;
                bt1Var.d();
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
                    TLRPC.TL_message U5 = wx1.U5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        U5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        U5.attachPath = message.attachPath;
                    }
                    U5.media = tL_messageExtendedMedia.media;
                    U5.noforwards = true;
                    arrayList.add(new qh7(messageObject.K1, U5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer r0 = PhotoViewer.r0();
                wx1 wx1Var2 = this.a;
                r0.U1(null, wx1Var2, wx1Var2.Ma);
                PhotoViewer.r0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.pb);
            }
        }
    }

    @Override
    public final boolean T1(dg2 dg2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        se0 b;
        int i2;
        nu1 nu1Var;
        mu1 mu1Var;
        if (!g()) {
            return false;
        }
        wx1 wx1Var = this.a;
        if (wx1Var.e != null && (((nu1Var = wx1Var.h1) == null || nu1Var.getVisibility() != 0) && ((mu1Var = wx1Var.X) == null || mu1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = wx1Var.e;
        if (chat != null && ((wx1Var.w4 == 0 || wx1Var.B4) && (!fh2.T(chat) || wx1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        ye0[] ye0VarArr = new ye0[r2 + 2 + r4];
        ye0VarArr[0] = ye0.d;
        ye0VarArr[1] = ye0.h;
        if (r2 != 0) {
            ye0VarArr[2] = ye0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            ye0VarArr[c] = ye0.r;
        }
        TLRPC.UserFull c2 = wx1Var.getMessagesController().c2(user.id);
        if (c2 == null) {
            i = ((e) wx1Var).classGuid;
            b = se0.b(user, i, ye0VarArr);
        } else {
            b = se0.c(user, c2, ye0VarArr);
            if (!tq4.h(b)) {
                i2 = ((e) wx1Var).classGuid;
                b = se0.b(user, i2, ye0VarArr);
            }
        }
        if (tq4.h(b)) {
            tq4.q().G((ViewGroup) wx1Var.fragmentView, wx1Var.Ma, b, new eg(this, dg2Var, user, (byte) 15));
            return true;
        }
        d76 K = d76.K(wx1Var, dg2Var);
        K.b(2131232281, uo6.M0(2131747351, null), new Runnable(this) {
            public final gx1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                gx1 gx1Var = this.b;
                switch (b2) {
                    case 0:
                        gx1Var.m(user2, false);
                        return;
                    case 1:
                        gx1Var.c(user2);
                        return;
                    default:
                        gx1Var.a.Ka(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232128, uo6.M0(2131745157, null), new hr1(this, dg2Var, user, (byte) 4), false);
        K.l(2131232237, uo6.M0(2131748248, null), new Runnable(this) {
            public final gx1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                gx1 gx1Var = this.b;
                switch (b2) {
                    case 0:
                        gx1Var.m(user2, false);
                        return;
                    case 1:
                        gx1Var.c(user2);
                        return;
                    default:
                        gx1Var.a.Ka(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232369, uo6.M0(2131753712, null), new Runnable(this) {
            public final gx1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                gx1 gx1Var = this.b;
                switch (b2) {
                    case 0:
                        gx1Var.m(user2, false);
                        return;
                    case 1:
                        gx1Var.c(user2);
                        return;
                    default:
                        gx1Var.a.Ka(user2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -cn.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void U(dg2 dg2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        wx1 wx1Var = this.a;
        aVar = ((e) wx1Var).actionBar;
        boolean z = true;
        if (!aVar.E() && !wx1Var.j8()) {
            if (dg2Var != null && dg2Var.getMessageObject() != null && dg2Var.getMessageObject().C4()) {
                n1(dg2Var, 10);
                return;
            }
            if (!fh2.c0(wx1Var.e) && !wx1Var.r8()) {
                z = false;
            }
            m(user, z);
            return;
        }
        wx1Var.Za(dg2Var, f, f2, true);
    }

    @Override
    public final void U0(dg2 dg2Var) {
        qh7 qh7Var;
        long j;
        int i;
        ArrayList arrayList;
        gj2 gj2Var;
        lh7 lh7Var;
        int i2;
        wx1 wx1Var = this.a;
        di9 di9Var = wx1Var.Fa;
        if (di9Var != null) {
            HashMap hashMap = di9Var.a;
            ci9 ci9Var = (ci9) hashMap.get(di9.b(dg2Var));
            u51 u51Var = null;
            if (ci9Var != null) {
                qh7Var = ci9Var.I;
            } else {
                qh7Var = null;
            }
            ci9 ci9Var2 = (ci9) wx1Var.Fa.a.get(di9.b(dg2Var));
            if (ci9Var2 != null && (i2 = ci9Var2.V) != -1) {
                j = ci9Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (qh7Var != null && j != 0) {
                Activity parentActivity = wx1Var.getParentActivity();
                i = ((e) wx1Var).currentAccount;
                boolean z = false;
                if (!el.h(parentActivity, i, j, false)) {
                    if (qh7Var.g1() != 0 && (lh7Var = (lh7) wx1Var.T6.f(qh7Var.g1())) != null) {
                        arrayList = lh7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = jz6.s(qh7Var);
                    }
                    if (j == yuc.h(yuc.w0).n) {
                        z = true;
                    }
                    long j2 = j;
                    gj2 gj2Var2 = new gj2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        gj2Var2.run();
                        gj2Var = null;
                    } else {
                        gj2Var = gj2Var2;
                    }
                    u51Var = b61.v(wx1Var.getParentActivity(), wx1Var, null, 1, j2, 1, wx1Var.getThemedColor(d7c.oj), wx1Var.getThemedColor(d7c.qj), 5000, false, gj2Var);
                    u51Var.k = true;
                    u51Var.k(u51Var.e instanceof f51);
                }
            }
            ci9 ci9Var3 = (ci9) hashMap.get(di9.b(dg2Var));
            if (ci9Var3 != null) {
                if (u51Var == null) {
                    ci9Var3.V = -1;
                    ci9Var3.d();
                    return;
                }
                y41 y41Var = u51Var.e;
                if (!(y41Var instanceof b51)) {
                    ci9Var3.d();
                    return;
                }
                b51 b51Var = (b51) y41Var;
                ci9Var3.a0 = b51Var;
                b51Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = ci9Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(ci9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final void V(int i) {
        CharSequence R2;
        int i2;
        SpannableStringBuilder W2;
        int i3;
        wx1 wx1Var = this.a;
        try {
            if (i == 0) {
                wx1Var.z5();
                gv1 gv1Var = wx1Var.S3;
                if (gv1Var != null) {
                    gv1Var.l(0L, 84, null, new ow1(this, (byte) 1));
                    wx1Var.S3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = uo6.x(wx1Var.getMessagesController().N3, true);
                if (wx1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) wx1Var).currentAccount;
                    W2 = cn.W2(uo6.G(jmc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) wx1Var).currentAccount;
                    W2 = cn.W2(uo6.G(jmc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                b61.b0(wx1Var).G(2131624312, 6, W2).k(true);
                wx1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = uo6.x(wx1Var.getMessagesController().N3, true);
                b61 b0 = b61.b0(wx1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) cn.W2(uo6.G(wx1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    R2 = cn.R2(uo6.M0(2131743417, null), -1, 0, new ow1(this, (byte) 2), null);
                } else if (wx1Var.getMessagesController().N3 <= 0) {
                    R2 = "";
                } else {
                    R2 = cn.R2(uo6.a0(null, null, 2131743416, x2), -1, 0, new ow1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(R2);
                b0.getClass();
                b51 b51Var = new b51(b0.X(), b0.c);
                b51Var.g(2131624312, 36, 36, new String[0]);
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
                b51Var.b.setText(append2);
                b51Var.b.setSingleLine(false);
                b51Var.b.setMaxLines(6);
                b0.b(b51Var, 7000).k(true);
                sz0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final boolean V1(dg2 dg2Var) {
        qh7 messageObject;
        if (dg2Var == null) {
            messageObject = null;
        } else {
            messageObject = dg2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            wx1 wx1Var = this.a;
            if (wx1Var.k4 != 1 && !wx1Var.f8() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean W() {
        if (this.a.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void W0(defpackage.dg2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx1.W0(dg2):void");
    }

    @Override
    public final CharacterStyle X(dg2 dg2Var) {
        wx1 wx1Var;
        int i;
        if (dg2Var.getMessageObject() != null && (i = (wx1Var = this.a).Fc) != 0 && i == dg2Var.getMessageObject().i1() && wx1Var.Gc == 1) {
            return wx1Var.Hc;
        }
        return null;
    }

    @Override
    public final void Y0(dg2 dg2Var, ArrayList arrayList, int i, int i2, int i3) {
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject != null) {
            int a = oy8.a(messageObject);
            boolean a2 = pge.a(a, 7);
            wx1 wx1Var = this.a;
            if (a2) {
                b61.b0(wx1Var).Q(2131624007, 36, oy8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                wx1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                dg2Var.X(true);
            } else if (wx1Var.getParentActivity() != null) {
                if (wx1Var.G2 == null) {
                    int indexOfChild = wx1Var.q1.indexOfChild(wx1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ss5 D4 = wx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    wx1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<bg2> pollButtons = dg2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        bg2 bg2Var = pollButtons.get(i4);
                        float y = ((dg2Var.getY() + bg2Var.b) - cn.M(4.0f)) - wx1Var.X9;
                        wx1Var.J2 = cn.M(13.3f) + bg2Var.a;
                        int h = bs1.h(6.0f, bg2Var.b, i3);
                        wx1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = wx1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        wx1Var.E0.C0(0, (int) f, null);
                        wx1Var.I2 = dg2Var;
                        return;
                    }
                }
                wx1Var.Cc(dg2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final void Z1(dg2 dg2Var, float f, float f2) {
        qh7 messageObject = dg2Var.getMessageObject();
        int i = messageObject.D;
        wx1 wx1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(wx1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(im3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.i1();
                ef efVar = new ef(3, null, wx1Var.getParentActivity());
                TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
                tLMethod_phone_getGroupCall.call = tL_inputGroupCallInviteMessage;
                tLMethod_phone_getGroupCall.limit = wx1Var.getMessagesController().r4.L3.f();
                efVar.setOnCancelListener(new bw0(this, wx1Var.getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new gq0(this, efVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                efVar.r(600L);
                return;
            }
            TLRPC.User user = wx1Var.f;
            if (user != null) {
                boolean V4 = messageObject.V4();
                TLRPC.UserFull userFull = wx1Var.y8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                t6d.m(user, V4, i2, wx1Var.getParentActivity(), wx1Var.getMessagesController().c2(wx1Var.f.id), wx1Var.getAccountInstance());
                return;
            }
            return;
        }
        wx1Var.e6(dg2Var, true, false, f, f2, messageObject.U3(), false, false);
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        wx1 wx1Var = this.a;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null) {
            CharSequence fieldText = ju1Var.getFieldText();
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
            String K = fh2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                wx1Var.e0.setFieldText(spannableStringBuilder);
                cn.h3(new ow1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final boolean a0() {
        boolean z;
        wx1 wx1Var = this.a;
        if (!wx1Var.j8()) {
            z = ((e) wx1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void a2() {
        this.a.V7();
    }

    @Override
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        wx1 wx1Var = this.a;
        aVar = ((e) wx1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) wx1Var).actionBar;
            if (!aVar2.E() && !wx1Var.j8()) {
                z = ((e) wx1Var).inPreviewMode;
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
    public final void b0(qh7 qh7Var) {
        if (qh7.X4(qh7Var.k)) {
            this.a.Mb(qh7Var, true);
        }
    }

    @Override
    public final void b1(dg2 dg2Var, float f, float f2) {
        ci9 ci9Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        di9 di9Var = this.a.Fa;
        if (di9Var != null && (ci9Var = (ci9) di9Var.a.get(di9.b(dg2Var))) != null) {
            zh9[] zh9VarArr = ci9Var.x;
            RectF rectF = ci9Var.r;
            if (ci9Var.Q) {
                float f4 = (f - rectF.left) + ci9Var.Y;
                float f5 = (f2 - rectF.top) + ci9Var.Z;
                int floor = (int) Math.floor((f4 - (cn.M(9.0f) - (cn.M(11.0f) / 2.0f))) / cn.M(53.0f));
                if ((-cn.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = igf.b(floor, 0, zh9VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (ci9Var.V != i) {
                    ci9Var.a.performHapticFeedback(3, 1);
                    ci9Var.V = i;
                    for (int i2 = 0; i2 < zh9VarArr.length; i2++) {
                        zh9 zh9Var = zh9VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (zh9Var.p != z) {
                            ValueAnimator valueAnimator = zh9Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            zh9Var.p = z;
                            float f7 = zh9Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            zh9Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            zh9Var.n.addUpdateListener(zh9Var);
                            zh9Var.n.setInterpolator(bi9.a);
                            zh9Var.n.start();
                        }
                        zh9 zh9Var2 = zh9VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (zh9Var2.m != z2) {
                            ValueAnimator valueAnimator2 = zh9Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            zh9Var2.m = z2;
                            float f8 = zh9Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            zh9Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            zh9Var2.k.addUpdateListener(zh9Var2);
                            zh9Var2.k.setInterpolator(bi9.a);
                            zh9Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void b2(dg2 dg2Var) {
        wx1 wx1Var = this.a;
        wx1Var.fb.k(dg2Var, wx1Var, true);
        wx1Var.E0.P0(false);
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        wx1 wx1Var = this.a;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null) {
            CharSequence fieldText = ju1Var.getFieldText();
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
            String p = lvc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(pl4.q(lvc.k(user, false), " "));
                spannableString.setSpan(new fsc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            wx1Var.e0.setFieldText(spannableStringBuilder);
            cn.h3(new ow1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final void c0(String str) {
        wx1 wx1Var = this.a;
        nu1 nu1Var = wx1Var.h1;
        if (nu1Var == null || nu1Var.getVisibility() != 0) {
            mu1 mu1Var = wx1Var.X;
            if ((mu1Var == null || mu1Var.getVisibility() != 0) && wx1Var.e0 != null && str != null && str.length() > 0) {
                ju1 ju1Var = wx1Var.e0;
                ju1Var.setFieldText("@" + str + " ");
                wx1Var.e0.u1();
            }
        }
    }

    @Override
    public final void c1(dg2 dg2Var) {
        yw8 yw8Var = this.a.Vd;
        if (yw8Var != null && yw8Var.n == dg2Var) {
            yw8Var.x.getClass();
        }
    }

    public final void d(dg2 dg2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        z6c z6cVar;
        TLRPC.User currentUser = dg2Var.getCurrentUser();
        wx1 wx1Var = this.a;
        wx1Var.getUserConfig().f();
        if (cn.G1(wx1Var.getParentActivity()) && (chat = wx1Var.e) != null && currentUser != null && !fh2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == wx1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == wx1Var.getUserConfig().e()) {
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
                Activity parentActivity = wx1Var.getParentActivity();
                i = ((e) wx1Var).currentAccount;
                z6cVar = ((e) wx1Var).resourceProvider;
                v2c.b(parentActivity, i, -wx1Var.e.id, currentUser, str2, z6, z7, z3, z6cVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == wx1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (fh2.T(wx1Var.e)) {
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                wx1Var.getMessagesController();
                tLMethod_channels_getParticipant.channel = cq7.k1(wx1Var.e);
                tLMethod_channels_getParticipant.participant = wx1Var.getMessagesController().n1(currentUser.id);
                wx1Var.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant, new oc((byte) 0), new cj2(this, dg2Var, (byte) 8));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = wx1Var.getParentActivity();
            i = ((e) wx1Var).currentAccount;
            z6cVar = ((e) wx1Var).resourceProvider;
            v2c.b(parentActivity2, i, -wx1Var.e.id, currentUser, str2, z62, z72, z3, z6cVar);
        }
    }

    @Override
    public final void d0(dg2 dg2Var, int i) {
        boolean z = dg2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        wx1 wx1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) dg2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (wx1Var.p6 != j) {
                wx1Var.presentFragment(wx1.oa(j));
            } else {
                wx1Var.t1.e(false, false);
            }
        }
        if (dg2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            wx1Var.presentFragment(ProfileActivity.m3(((TLRPC.TL_messageMediaGiveawayResults) dg2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final boolean d1() {
        wx1 wx1Var = this.a;
        if (wx1Var.q1.getMeasuredWidth() > wx1Var.q1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final void d2(dg2 dg2Var, boolean z, boolean z2) {
        e(dg2Var, z, true, z2);
    }

    public final void e(dg2 dg2Var, boolean z, boolean z2, boolean z3) {
        qh7 primaryMessageObject;
        int i;
        int i2;
        wt1 wt1Var;
        if (dg2Var == null || (primaryMessageObject = dg2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        wx1 wx1Var = this.a;
        tt1 tt1Var = wx1Var.E0;
        if (tt1Var != null && (wt1Var = wx1Var.G0) != null && wt1Var.y < 0) {
            for (int childCount = tt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = wx1Var.E0.getChildAt(childCount);
                wx1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && lje.d(childAt)) {
                    i2 = wx1Var.o7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && dg2Var.getCurrentMessagesGroup() == null) {
            wt1 wt1Var2 = wx1Var.G0;
            if (z3) {
                wx1Var.E0.getClass();
                wt1Var2.h1(RecyclerView.U(dg2Var), dg2Var.getTop() - ((int) wx1Var.X9), false);
            } else {
                wt1Var2.g1(i, i2);
            }
        }
        wx1Var.g1 = z2;
        wx1Var.od(primaryMessageObject, false);
        wx1Var.g1 = false;
    }

    @Override
    public final boolean e1(qh7 qh7Var) {
        ew1 ew1Var;
        wx1 wx1Var = this.a;
        if (wx1Var.Ob == 0 || qh7Var.i1() != wx1Var.Ob || qh7.E0(qh7Var.k) != wx1Var.p6 || wx1Var.k4 != 0) {
            if ((qh7.E0(qh7Var.k) == 1271266957 || ((ew1Var = wx1Var.H0) != null && ew1Var.R)) && wx1Var.k4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean e2(int i) {
        boolean z;
        dx5 dx5Var;
        dx5 dx5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        wx1 wx1Var = this.a;
        z = ((e) wx1Var).inPreviewMode;
        if (z && wx1Var.ra) {
            dx5Var = ((e) wx1Var).parentLayout;
            if (dx5Var != null) {
                dx5Var2 = ((e) wx1Var).parentLayout;
                ((ActionBarLayout) dx5Var2).p();
            }
            return true;
        }
        return !b();
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final void f0(dg2 dg2Var) {
        qh7 messageObject = dg2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = uo6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = uo6.M0(2131746158, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            qh7.d(spannableStringBuilder, false);
            lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
            wx1 wx1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((ih7) arrayList.get(i)).l & 1) != 0) {
                        qh7 qh7Var = (qh7) currentMessagesGroup.d.get(i);
                        if (qh7Var != messageObject) {
                            int childCount = wx1Var.E0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = wx1Var.E0.getChildAt(i2);
                                if (childAt instanceof dg2) {
                                    dg2 dg2Var2 = (dg2) childAt;
                                    if (qh7Var.U(dg2Var2.getMessageObject())) {
                                        dg2Var = dg2Var2;
                                    }
                                }
                            }
                            messageObject = qh7Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            wx1Var.xc(messageObject, spannableStringBuilder, 1);
            dg2Var.Z3(1, false, true);
        }
    }

    @Override
    public final boolean f1(dg2 dg2Var, int i) {
        wx1 wx1Var = this.a;
        if (wx1Var.Fc != 0 && dg2Var.getMessageObject() != null && wx1Var.Fc == dg2Var.getMessageObject().i1() && wx1Var.Gc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f2(dg2 dg2Var, qh7 qh7Var) {
        fp1 fp1Var;
        gj2 gj2Var;
        boolean z;
        z6c z6cVar;
        long j;
        ofa ofaVar;
        int i;
        boolean z2;
        int i2;
        pfa pfaVar;
        int i3;
        float f;
        ss5 ss5Var;
        int i4;
        k4a k4aVar;
        w22 w22Var;
        boolean z3;
        long j2;
        w22 w22Var2;
        ArrayList arrayList = null;
        if (!qh7Var.e5() && !qh7Var.r4()) {
            if (!qh7.d5(qh7Var.k) && !qh7Var.s4()) {
                if (qh7Var.U3()) {
                    MediaController x = MediaController.x();
                    ArrayList G = this.a.H0.G();
                    wx1 wx1Var = this.a;
                    long j3 = wx1Var.h7;
                    boolean z4 = !wx1Var.H0.R;
                    if (wx1Var.B4) {
                        long c = wx1Var.c();
                        z3 = z4;
                        j2 = c;
                    } else {
                        z3 = z4;
                        j2 = 0;
                    }
                    boolean m0 = x.m0(G, qh7Var, j3, z3, null, j2);
                    if (m0 && (w22Var2 = this.a.g4) != null) {
                        w22Var2.a(qh7Var, "open_media", si4.f(qh7Var), null, true);
                    }
                    return m0;
                }
            } else {
                if (dg2Var.Q2()) {
                    float voiceHeaderTop = dg2Var.getVoiceHeaderTop() + dg2Var.getY();
                    wx1 wx1Var2 = this.a;
                    if (voiceHeaderTop >= wx1Var2.X9) {
                        wx1Var2.fa = qh7Var.i1();
                        this.a.ga = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(qh7Var);
                if (!Q) {
                    this.a.fa = 0;
                }
                MediaController x2 = MediaController.x();
                if (Q) {
                    arrayList = this.a.p6(qh7Var, false);
                }
                x2.q0(arrayList, false);
                if (Q && (w22Var = this.a.g4) != null) {
                    w22Var.a(qh7Var, "open_media", si4.f(qh7Var), null, true);
                }
                return Q;
            }
        } else {
            qfa qfaVar = this.a.Ha;
            if (qfaVar == null || qfaVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!qh7Var.a4()) {
                            b61.b0(this.a).w(2131232827, uo6.M0(2131742959, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ha = new qfa(this.a.getParentActivity());
                qfa qfaVar2 = this.a.Ha;
                if (!qh7Var.a4()) {
                    fp1Var = this.a.Mb(qh7Var, true);
                } else {
                    fp1Var = null;
                }
                if (!qh7Var.a4()) {
                    gj2Var = this.a.Lb(qh7Var);
                } else {
                    gj2Var = null;
                }
                Activity activity = qfaVar2.a;
                ofa ofaVar2 = qfaVar2.c;
                qfaVar2.c0 = fp1Var;
                qfaVar2.d0 = gj2Var;
                pfa pfaVar2 = qfaVar2.R;
                if (pfaVar2 != null) {
                    ofaVar2.removeView(pfaVar2);
                    qfaVar2.R = null;
                }
                qfaVar2.S = dg2Var;
                qh7 messageObject = dg2Var.getMessageObject();
                qfaVar2.Q = messageObject;
                if (messageObject != null && messageObject.s4()) {
                    z = true;
                } else {
                    z = false;
                }
                qfaVar2.W = z;
                dg2 dg2Var2 = qfaVar2.S;
                if (dg2Var2 != null) {
                    z6cVar = dg2Var2.getResourcesProvider();
                } else {
                    z6cVar = null;
                }
                qfaVar2.P = z6cVar;
                if (qfaVar2.S != null) {
                    qfaVar2.Y = 0.0f;
                    qfaVar2.Z = dg2Var.h;
                    if (dg2Var.getParent() instanceof View) {
                        View view = (View) dg2Var.getParent();
                        qfaVar2.Y = view.getY() + qfaVar2.Y;
                        qfaVar2.Z = view.getY() + qfaVar2.Z;
                    }
                    int width = qfaVar2.S.getWidth();
                    int height = qfaVar2.S.getHeight();
                    if (qfaVar2.W) {
                        height = Math.min(cn.M(360.0f), Math.min(width, cn.q.y));
                    }
                    qfaVar2.O = height - qfaVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / cn.p);
                    j = 0;
                    int i5 = height;
                    ofaVar = ofaVar2;
                    pfa pfaVar3 = new pfa(qfaVar2, qfaVar2.getContext(), yuc.w0, qfaVar2.S.getResourcesProvider(), width, i5);
                    qfaVar2.R = pfaVar3;
                    qfaVar2.S.t0(pfaVar3);
                    qfaVar2.R.s0(qfaVar2.S);
                    qfaVar2.R.setDelegate(new twf((byte) 26));
                    pfa pfaVar4 = qfaVar2.R;
                    qh7 qh7Var2 = qfaVar2.Q;
                    lh7 currentMessagesGroup = qfaVar2.S.getCurrentMessagesGroup();
                    dg2 dg2Var3 = qfaVar2.S;
                    pfaVar4.M3(qh7Var2, currentMessagesGroup, dg2Var3.I, dg2Var3.H, false, false);
                    if (!qfaVar2.W) {
                        i70 i70Var = new i70();
                        qfaVar2.a0 = i70Var;
                        pfa pfaVar5 = qfaVar2.R;
                        i70Var.i = pfaVar5;
                        pfaVar5.gd = i70Var;
                        if (pfaVar5.getSeekBarWaveform() != null) {
                            gga seekBarWaveform = qfaVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = qfaVar2.s;
                            dg2 dg2Var4 = seekBarWaveform.n;
                            if (dg2Var4 != null) {
                                dg2Var4.invalidate();
                            }
                        }
                    }
                    qfaVar2.L = false;
                    ofaVar.addView(qfaVar2.R, new FrameLayout.LayoutParams(qfaVar2.S.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    ofaVar = ofaVar2;
                    i = 360;
                }
                TextureView textureView = qfaVar2.T;
                if (textureView != null) {
                    ofaVar.removeView(textureView);
                    qfaVar2.T = null;
                }
                if (qfaVar2.W) {
                    qfaVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    qfaVar2.T = textureView2;
                    ofaVar.addView(textureView2, 0, eff.c(i, i));
                }
                a1d a1dVar = MediaController.x().m0;
                if (a1dVar != null) {
                    a1dVar.f0();
                }
                a1d a1dVar2 = qfaVar2.x;
                if (a1dVar2 != null) {
                    a1dVar2.f0();
                    qfaVar2.x.l0();
                    qfaVar2.x = null;
                }
                dg2 dg2Var5 = qfaVar2.S;
                if (dg2Var5 != null && dg2Var5.getMessageObject() != null) {
                    mk4.I(qfaVar2.S.getMessageObject().K1);
                    File L = mk4.L(qfaVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        mk4.I(qfaVar2.S.getMessageObject().K1);
                        L = mk4.P(qfaVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && qfaVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(qfaVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        qfaVar2.x = new a1d();
                        if (qfaVar2.W) {
                            k4aVar = k4a.h(qfaVar2.S.getMessageObject(), L);
                        } else {
                            k4aVar = null;
                        }
                        qfaVar2.X = k4aVar;
                        if (k4aVar != null) {
                            qfaVar2.x.A0(Collections.singletonList(k4aVar));
                        }
                        a1d a1dVar3 = qfaVar2.x;
                        a1dVar3.N = new dv8(qfaVar2, (byte) 15);
                        if (qfaVar2.a0 != null) {
                            a1dVar3.O = new ef9(qfaVar2, (byte) 11);
                        }
                        if (qfaVar2.W) {
                            a1dVar3.z0(qfaVar2.T);
                        }
                        qfaVar2.x.i0(Uri.fromFile(L), "other");
                        qfaVar2.x.g0();
                        wz3 wz3Var = qfaVar2.I;
                        if (wz3Var != null) {
                            wz3Var.s = qfaVar2.x;
                            wz3Var.a();
                        }
                    }
                    wx1 wx1Var3 = this.a;
                    wx1Var3.showDialog(wx1Var3.Ha);
                    return false;
                }
                ss5 ss5Var2 = qfaVar2.y;
                if (ss5Var2 != null) {
                    ofaVar.removeView(ss5Var2);
                    qfaVar2.y = null;
                }
                qh7 qh7Var3 = qfaVar2.Q;
                if (qh7Var3 != null && qh7Var3.a4()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qh7 qh7Var4 = qfaVar2.Q;
                if (qh7Var4 != null && qh7.E0(qh7Var4.k) != yuc.h(qfaVar2.Q.K1).e()) {
                    ss5 ss5Var3 = new ss5(activity, 3);
                    qfaVar2.y = ss5Var3;
                    ss5Var3.r(true);
                    if (z2) {
                        long E0 = qh7.E0(qfaVar2.Q.k);
                        int i6 = (E0 > j ? 1 : (E0 == j ? 0 : -1));
                        qh7 qh7Var5 = qfaVar2.Q;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User b2 = cq7.w1(qh7Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = lvc.k(b2, true);
                            }
                        } else {
                            TLRPC.Chat O0 = cq7.w1(qh7Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        ss5 ss5Var4 = qfaVar2.y;
                        if (qfaVar2.W) {
                            i4 = 2131743039;
                        } else {
                            i4 = 2131742960;
                        }
                        ss5Var4.v(cn.W2(uo6.a0(null, null, i4, str)));
                    } else {
                        ss5 ss5Var5 = qfaVar2.y;
                        if (qfaVar2.W) {
                            i3 = 2131743040;
                        } else {
                            i3 = 2131742961;
                        }
                        ss5Var5.v(cn.W2(uo6.M0(i3, null)));
                    }
                    qfaVar2.y.s(12.0f);
                    ss5 ss5Var6 = qfaVar2.y;
                    if (!z2 && !qfaVar2.S.I) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    ss5Var6.setPadding(cn.M(f), 0, 0, 0);
                    boolean z5 = qfaVar2.W;
                    ss5 ss5Var7 = qfaVar2.y;
                    if (z5) {
                        ss5Var7.q(0.5f, 0.0f);
                        ss5Var = qfaVar2.y;
                        ss5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ss5Var7.q(0.0f, cn.M(34.0f));
                        ss5Var = qfaVar2.y;
                        ss5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ss5Var.x(14.0f);
                    ss5 ss5Var8 = qfaVar2.y;
                    ss5Var8.h = ss5.a(ss5Var8.getText(), qfaVar2.y.getTextPaint());
                    boolean z6 = qfaVar2.W;
                    ss5 ss5Var9 = qfaVar2.y;
                    dg2 dg2Var6 = qfaVar2.S;
                    if (z6) {
                        ofaVar.addView(ss5Var9, eff.d((int) ((dg2Var6.getWidth() / cn.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((qfaVar2.S.getHeight() + qfaVar2.O) / cn.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        ofaVar.addView(ss5Var9, eff.d((int) ((dg2Var6.getWidth() / cn.p) * 0.6f), 150.0f, 17, ((((qfaVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + qfaVar2.S.getBoundsLeft()) / cn.p) + 1.0f, ((-75.0f) - ((qfaVar2.S.getHeight() / cn.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    qfaVar2.y.y();
                }
                TextView textView = qfaVar2.H;
                if (textView != null) {
                    ofaVar.removeView(textView);
                    qfaVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                qfaVar2.H = textView2;
                textView2.setTextColor(-1);
                qfaVar2.H.setTypeface(cn.o());
                boolean o = d7c.I.o();
                TextView textView3 = qfaVar2.H;
                if (o) {
                    textView3.setBackground(d7c.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(d7c.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                qfaVar2.H.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(6.0f));
                slf.a(qfaVar2.H);
                TextView textView4 = qfaVar2.H;
                if (z2) {
                    i2 = 2131742965;
                } else {
                    i2 = 2131742962;
                }
                textView4.setText(uo6.M0(i2, null));
                qfaVar2.H.setOnClickListener(new lfa(qfaVar2, (byte) 1));
                ofaVar.addView(qfaVar2.H, eff.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (pfaVar = qfaVar2.R) != null && pfaVar.getMessageObject() != null && qfaVar2.R.getMessageObject().k != null) {
                    qfaVar2.R.getMessageObject().k.media_unread = false;
                    qfaVar2.R.invalidate();
                }
                wx1 wx1Var32 = this.a;
                wx1Var32.showDialog(wx1Var32.Ha);
                return false;
            }
        }
        return false;
    }

    public final boolean g() {
        wx1 wx1Var = this.a;
        if (!lvc.D(wx1Var.f)) {
            TLRPC.Chat chat = wx1Var.e;
            if (chat != null) {
                if (fh2.T(chat) && !wx1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void g1(dg2 dg2Var, boolean z) {
        e(dg2Var, z, false, false);
    }

    @Override
    public final void g2() {
        wx1 wx1Var = this.a;
        if (wx1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", wx1Var.p6);
            bundle.putInt("start_from", 10);
            wx1Var.presentFragment(new qz6(bundle, wx1Var.t1.getSharedMediaPreloader()));
            return;
        }
        b61.b0(wx1Var).Q(2131624228, 36, cn.R2(uo6.H(',', "UnlockSimilarChannelsPremium", wx1Var.getMessagesController().r4.g2.f()), -1, 0, new ow1(this, (byte) 4), null)).j();
    }

    public final void h(defpackage.dg2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx1.h(dg2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final boolean h0(defpackage.dg2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx1.h0(dg2, boolean):boolean");
    }

    @Override
    public final g5c h2() {
        return this.a.C9;
    }

    public final void i(dg2 dg2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, dg2Var.getMessageObject(), null)) {
                eVar.presentFragment(new wx1(bundle));
            }
        }
    }

    @Override
    public final void i0(dg2 dg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        wx1 wx1Var = this.a;
        if (!wx1Var.i8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) i0c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (wx1Var.getParentActivity() != null) {
                if (wx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || i0c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        h01 h01Var = new h01(1, (z6c) wx1Var.Ma, (Context) wx1Var.getParentActivity(), false);
                        h01Var.E();
                        h01Var.R = str;
                        h01Var.S = false;
                        h01Var.T = true;
                        CharSequence[] charSequenceArr = {uo6.M0(2131751690, null)};
                        jj jjVar = new jj(wx1Var, str, (byte) 3);
                        h01Var.O = charSequenceArr;
                        h01Var.N = jjVar;
                        wx1Var.showDialog(h01Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        wx1Var.wa(null, tL_inlineButtonTypeUrl.url, true, dg2Var, dg2Var.getMessageObject());
                        try {
                            dg2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void i1(nh7 nh7Var) {
        StaticLayout staticLayout = nh7Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = nh7Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new xo2(nh7Var.O, charSequence, false), 0, spannableString.length(), 33);
            cn.g(spannableString);
            b61.b0(this.a).i(uo6.M0(2131751945, null)).j();
        }
    }

    @Override
    public final void i2(dg2 dg2Var) {
        this.a.Ta(dg2Var);
    }

    @Override
    public final void j() {
        org.telegram.messenger.a.t();
        boolean z = e41.a;
        org.telegram.messenger.a.q();
        k31.u(this.a.getParentActivity(), e41.g);
    }

    @Override
    public final void k(dg2 dg2Var) {
        wx1 wx1Var = this.a;
        wx1Var.getNotificationCenter().k(v28.t3, Long.valueOf(wx1Var.p6), dg2Var);
    }

    @Override
    public final void k0(dg2 dg2Var, int i, int i2) {
        qh7 messageObject;
        TLRPC.TL_factCheck V0;
        String str;
        wx1 wx1Var = this.a;
        ss5 ss5Var = wx1Var.T1;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
        if (wx1Var.getParentActivity() != null && (messageObject = dg2Var.getMessageObject()) != null && (V0 = messageObject.V0()) != null && V0.country != null) {
            try {
                str = new Locale("", V0.country).getDisplayCountry(uo6.D0().y);
            } catch (Exception e) {
                rk4.g(e, true);
                str = V0.country;
            }
            ss5 ss5Var2 = new ss5(wx1Var.getParentActivity(), 3);
            ss5Var2.r(true);
            ss5Var2.O = Layout.Alignment.ALIGN_NORMAL;
            ss5Var2.d = -1L;
            ss5Var2.a0 = true;
            ss5Var2.e = true;
            ss5Var2.s(12.0f);
            wx1Var.T1 = ss5Var2;
            ss5Var2.u0 = new bl1(this, ss5Var2, (byte) 23);
            ss5Var2.v(cn.W2(uo6.a0(null, null, 2131750771, str)));
            wx1Var.T1.l(wx1Var.P, null);
            wx1Var.q1.addView(wx1Var.T1, eff.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            wx1Var.q1.post(new ys1(this, dg2Var, i2, i, (byte) 2));
        }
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
    public final boolean l0(dg2 dg2Var, TLRPC.Chat chat) {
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
        se0 se0Var;
        int i9;
        int i10;
        ye0 ye0Var;
        nu1 nu1Var;
        mu1 mu1Var;
        if (!g()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(fh2.K(chat, false));
        wx1 wx1Var = this.a;
        if (!isEmpty && wx1Var.e != null && (((nu1Var = wx1Var.h1) == null || nu1Var.getVisibility() != 0) && ((mu1Var = wx1Var.X) == null || mu1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = wx1Var.e;
        if (chat2 != null && ((wx1Var.w4 == 0 || wx1Var.B4) && (!fh2.T(chat2) || wx1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = wx1Var.e;
        if (chat3 != null && chat3.id == chat.id && !wx1Var.r8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        ye0[] ye0VarArr = new ye0[i3 + 1 + i + i2];
        ye0VarArr[0] = ye0.d;
        if (i3 != 0) {
            if (chat.broadcast) {
                ye0Var = ye0.e;
            } else {
                ye0Var = ye0.f;
            }
            ye0VarArr[1] = ye0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            ye0VarArr[i4] = ye0.n;
            i4++;
        }
        if (i2 != 0) {
            ye0VarArr[i4] = ye0.r;
        }
        TLRPC.ChatFull P0 = wx1Var.getMessagesController().P0(chat.id);
        if (P0 == null) {
            i5 = ((e) wx1Var).classGuid;
            tz5 m = tz5.m(yuc.w0, 0, chat);
            tz5 m2 = tz5.m(yuc.w0, 1, chat);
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
            se0Var = new se0(m, m2, null, str, null, null, bitmapDrawable, chat, ye0VarArr, new ue0(i5, v28.V, chat));
        } else {
            se0Var = se0.a(chat, P0, ye0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (tq4.h(se0Var)) {
            tq4.q().G((ViewGroup) wx1Var.fragmentView, wx1Var.Ma, se0Var, new eg(this, chat, dg2Var, (byte) 16));
            return true;
        }
        d76 K = d76.K(wx1Var, dg2Var);
        K.b(2131232281, uo6.M0(2131747351, str2), new rw1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232103;
            i10 = 2131747376;
        } else {
            i9 = 2131232128;
            i10 = 2131747364;
        }
        K.l(i9, uo6.M0(i10, str2), new hr1(this, dg2Var, chat, (byte) 5), i6);
        K.l(2131232237, uo6.M0(2131748248, str2), new rw1(this, chat, (byte) 2), i7);
        K.l(2131232369, uo6.M0(2131753712, str2), new rw1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -cn.M(48.0f));
        K.c0();
        return true;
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
                wx1 wx1Var = this.a;
                TLRPC.User user2 = wx1Var.f;
                if (user2 != null && user2.id == j && wx1Var.k4 == 0 && wx1Var.t1 != null) {
                    i3 = ((e) wx1Var).currentAccount;
                    if (mu0.m0(i3, user.id) != null) {
                        wx1Var.t1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) wx1Var).currentAccount;
                    mu0 m0 = mu0.m0(i, user.id);
                    if (m0 != null) {
                        wx1Var.presentFragment(m0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = wx1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = wx1Var.getParentActivity();
                i2 = ((e) wx1Var).classGuid;
                cn.k3(parentActivity, i2);
                wx1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void m0(defpackage.dg2 r25, float r26, float r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx1.m0(dg2, float, float, boolean):void");
    }

    @Override
    public final void n0() {
        dg2 dg2Var;
        qh7 messageObject;
        ho l;
        wx1 wx1Var = this.a;
        if (!wx1Var.E3 && !xwa.u0 && wx1Var.E0 != null && wx1Var.getParentActivity() != null && wx1Var.fragmentView != null) {
            ss5 ss5Var = wx1Var.M2;
            if (ss5Var != null) {
                if (ss5Var.c0) {
                    return;
                }
            } else {
                int indexOfChild = wx1Var.q1.indexOfChild(wx1Var.Y);
                if (indexOfChild != -1) {
                    ss5 D4 = wx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    wx1Var.M2 = D4;
                    D4.d = 10000L;
                    D4.n(wx1Var.getParentActivity().getResources().getDrawable(2131232827).mutate());
                    wx1Var.M2.v(uo6.M0(2131753716, null));
                } else {
                    return;
                }
            }
            int childCount = wx1Var.E0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = wx1Var.E0.getChildAt(i);
                if ((childAt instanceof dg2) && (messageObject = (dg2Var = (dg2) childAt).getMessageObject()) != null && qh7.X4(messageObject.k) && (l = dg2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !wx1Var.M2.c0) {
                    ImageReceiver photoImage = dg2Var.getPhotoImage();
                    float C7 = wx1Var.C7(dg2Var, photoImage.P0);
                    float f = photoImage.R0;
                    View view = (View) dg2Var.getParent();
                    float C72 = wx1Var.C7(dg2Var, -dg2Var.getTop());
                    if (C7 <= cn.M(80.0f)) {
                        continue;
                    } else if ((C7 + f) - C72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        wx1Var.oc = dg2Var;
                        ss5 ss5Var2 = wx1Var.M2;
                        ss5Var2.u0 = new fq1(wx1Var, (byte) 11);
                        ss5Var2.z(wx1Var.B7(dg2Var, dg2Var.getNoSoundIconCenterX()), C7, true);
                        xwa.E(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void n1(dg2 dg2Var, int i) {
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
        qh7 messageObject = dg2Var.getMessageObject();
        boolean z2 = false;
        zw1 zw1Var = null;
        zw1 zw1Var2 = null;
        File file = null;
        zw1 zw1Var3 = null;
        zw1 zw1Var4 = null;
        if (i == 19) {
            j31 j31Var = this.a.Jc;
            if (j31Var != null) {
                j31Var.a(true);
            }
            wx1 wx1Var = this.a;
            if (dg2Var.getMessageObject() != null) {
                zw1Var2 = new zw1(this, dg2Var, (byte) 2);
            }
            wx1Var.Jc = zw1Var2;
            wx1 wx1Var2 = this.a;
            final j31 j31Var2 = wx1Var2.Jc;
            final Activity parentActivity = wx1Var2.getParentActivity();
            final z6c resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            j31Var2.d();
            j31Var2.b = new sp0(atomicBoolean, (byte) 0);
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
            final String b = wp0.b(messageObject);
            TLRPC.Chat O0 = cq7.w1(yuc.w0).O0(Long.valueOf(-messageObject.d1()));
            if (O0 != null && fh2.V(O0)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            mq0.e(messageObject, new cxc(atomicBoolean, j31Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final j31 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final z6c g;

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
                        z6c z6cVar = this.g;
                        if (z3) {
                            wp0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, z6cVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            wp0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, z6cVar);
                        }
                    }
                }
            }, new mp0(atomicBoolean, j31Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = e41.a;
            org.telegram.messenger.a.q();
            k31.u(this.a.getParentActivity(), e41.g);
        } else if (i == 84) {
            this.a.Sa(dg2Var);
        } else if (i == 80) {
            wx1 wx1Var3 = this.a;
            ro roVar = xy8.K1;
            if (wx1Var3.getParentActivity() != null) {
                wx1Var3.showDialog(new xy8(wx1Var3.getContext(), wx1Var3.getCurrentAccount(), messageObject, wx1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                w22 w22Var = this.a.g4;
                if (w22Var != null) {
                    String str = webPage2.url;
                    bj4 bj4Var = w22Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(bj4Var.a) || uptimeMillis - bj4Var.b >= 1000) {
                        bj4Var.a = str;
                        bj4Var.b = uptimeMillis;
                        w22Var.a(messageObject, "open_iv", null, null, false);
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
                user2 = cq7.w1(i5).b2(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            wx1 wx1Var4 = this.a;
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
                wx1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File j1 = cn.j1();
                    j1.mkdirs();
                    file = new File(j1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                wx1Var4.showDialog(new mn8(wx1Var4, null, user2, null, file, an8.i(str2, false), str4, str5, wx1Var4.Ma));
            } catch (Exception e) {
                rk4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new wx1(jz6.j(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = cq7.w1(i4).b2(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    M0 = messageObject.a2.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = bxb.k(new StringBuilder("+"), user.phone, an8.g());
                } else {
                    String str6 = qh7.r1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = an8.g().f(str6);
                    } else {
                        M0 = uo6.M0(2131747397, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new zy2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.C4()) {
                this.a.ga(messageObject, false, false);
                if (messageObject.T0 != null) {
                    j31 j31Var3 = this.a.Jc;
                    if (j31Var3 != null) {
                        j31Var3.a(true);
                    }
                    wx1 wx1Var5 = this.a;
                    if (dg2Var.getMessageObject() != null) {
                        zw1Var3 = new zw1(this, dg2Var, (byte) 4);
                    }
                    wx1Var5.Jc = zw1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    wx1 wx1Var6 = this.a;
                    k31.t(parentActivity2, parse, true, false, false, wx1Var6.Jc, null, false, wx1Var6.getMessagesController().r4.P2.f, false, false);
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
                            storyItem.dialogId = im3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.i1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, cpb.a(this.a.E0));
                            return;
                        }
                    }
                }
                if (!this.a.Ba(webPage3.url, dg2Var, null, messageObject.i1(), 2)) {
                    j31 j31Var4 = this.a.Jc;
                    if (j31Var4 != null) {
                        j31Var4.a(true);
                    }
                    wx1 wx1Var7 = this.a;
                    if (dg2Var.getMessageObject() != null) {
                        zw1Var4 = new zw1(this, dg2Var, (byte) 5);
                    }
                    wx1Var7.Jc = zw1Var4;
                    k31.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Jc, null, false, true, false, false);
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
                j31 j31Var5 = this.a.Jc;
                if (j31Var5 != null) {
                    j31Var5.a(true);
                }
                wx1 wx1Var8 = this.a;
                if (dg2Var.getMessageObject() != null) {
                    zw1Var = new zw1(this, dg2Var, (byte) 3);
                }
                wx1Var8.Jc = zw1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (i57.e0(i2).r0(group) == null) {
                        this.a.Jc.d();
                        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.Jc.b = new cf(this, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_getStickerSet, new tb1((byte) 1, this, z2)), (byte) 22);
                        return;
                    }
                }
                k31.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.Jc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final void o(dg2 dg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        z6c z6cVar;
        z6c z6cVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        qh7 messageObject = dg2Var.getMessageObject();
        TLRPC.MessageMedia q1 = qh7.q1(messageObject);
        if (messageMedia != null && messageObject != null && (q1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                q1(dg2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            wx1 wx1Var = this.a;
            if (geoPoint != null) {
                if (cn.L1(wx1Var)) {
                    bq6 bq6Var = new bq6(3);
                    z6cVar2 = ((e) wx1Var).resourceProvider;
                    bq6Var.setResourceProvider(z6cVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = wx1Var.getMessagesController().C1(wx1Var.a());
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
                    bq6Var.Y0 = false;
                    bq6Var.O0(new qh7(yuc.w0, tL_message, false, false));
                    wx1Var.presentFragment(bq6Var);
                }
            } else if (qh7.X2(messageMedia.document)) {
                n13.e().m(wx1Var.getParentActivity());
                n13.e().l(new ex1(this, tL_messageMediaPoll, pollAnswer, dg2Var));
                n13 e = n13.e();
                TLRPC.Document document4 = messageMedia.document;
                if (qh7.R2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                qh7 messageObject2 = dg2Var.getMessageObject();
                z6cVar = ((e) wx1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, z6cVar, 200);
            } else if (qh7.V3(messageMedia.document)) {
                qh7 qh7Var = MediaController.x().y0;
                if (MediaController.x().H(messageObject) && qh7Var != null) {
                    boolean z3 = qh7Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.x().G()) {
                            MediaController.x().Q(qh7Var);
                            return;
                        } else {
                            MediaController.x().P(qh7Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message U5 = wx1.U5(message);
                U5.media = messageMedia;
                U5.attachPath = jx8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) wx1Var).currentAccount;
                qh7 qh7Var2 = new qh7(i8, U5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                qh7Var2.m0 = z;
                arrayList.add(qh7Var2);
                if (MediaController.x().H(messageObject)) {
                    MediaController.x().l(false, true, false, false);
                }
                MediaController.x().m0(arrayList, qh7Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !qh7.W4(document5)) {
                    i6 = ((e) wx1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    ql4 ql4Var = new ql4(i6, messageObject, document6, jx8.c(i, messageObject.k));
                    if (ql4Var.g) {
                        mk4.I(i6).g(document6);
                        ql4Var.a();
                        dg2Var.W();
                        return;
                    } else if (!ql4Var.f) {
                        mk4.I(i6).a0(document6, messageObject, 2, 0);
                        ql4Var.a();
                        dg2Var.W();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message U52 = wx1.U5(message2);
                        U52.media = messageMedia;
                        U52.attachPath = jx8.c(i, message2);
                        i7 = ((e) wx1Var).currentAccount;
                        qh7 qh7Var3 = new qh7(i7, U52, false, true);
                        if (qh7.y(messageMedia.document)) {
                            PhotoViewer.r0().U1(null, wx1Var, wx1Var.Ma);
                            PhotoViewer r0 = PhotoViewer.r0();
                            if (qh7Var3.D != 0) {
                                j = wx1Var.p6;
                                j2 = wx1Var.h7;
                                j3 = wx1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            r0.m1(qh7Var3, wx1Var, j, j2, j3, wx1Var.ob);
                            return;
                        }
                        try {
                            cn.v2(qh7Var3, wx1Var.getParentActivity(), wx1Var.Ma, false);
                            return;
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                            wx1Var.L4(qh7Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || qh7.W4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message U53 = wx1.U5(message3);
                    U53.media = messageMedia3;
                    U53.attachPath = jx8.c(-2, message3);
                    i5 = ((e) wx1Var).currentAccount;
                    arrayList3.add(new qh7(i5, U53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || qh7.W4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message U54 = wx1.U5(message3);
                    U54.media = messageMedia2;
                    U54.attachPath = jx8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    U54.message = pollResults2.solution;
                    U54.entities = pollResults2.solution_entities;
                    i4 = ((e) wx1Var).currentAccount;
                    arrayList3.add(new qh7(i4, U54, false, true));
                    arrayList2.add(-3);
                }
                qcc.b(tL_messageMediaPoll.poll, wx1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || qh7.W4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message U55 = wx1.U5(message3);
                        U55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        U55.message = tL_textWithEntities2.text;
                        U55.entities = tL_textWithEntities2.entities;
                        U55.attachPath = jx8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) wx1Var).currentAccount;
                        arrayList3.add(new qh7(i3, U55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.r0().U1(null, wx1Var, wx1Var.Ma);
                    PhotoViewer.r0().o1(arrayList3, i10, wx1Var.a(), 0L, 0L, wx1Var.pb);
                }
            }
        }
    }

    @Override
    public final boolean o0(defpackage.dg2 r41, org.telegram.tgnet.TLRPC.PollAnswer r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gx1.o0(dg2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final void o1(dg2 dg2Var, boolean z, boolean z2) {
        e(dg2Var, z, false, z2);
    }

    @Override
    public final void p1(qh7 qh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            wx1 wx1Var = this.a;
            l24.E0(wx1Var, qh7Var, wx1Var.ob, str2, str3, str4, str, i, i2, -1, wx1Var.d8());
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override
    public final void q() {
        this.a.Qc();
    }

    @Override
    public final void q0(dg2 dg2Var, long j) {
        Bundle j2 = jz6.j(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(j2, eVar, dg2Var.getMessageObject(), null)) {
            eVar.presentFragment(new wx1(j2));
        }
    }

    @Override
    public final void q1(dg2 dg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        cx1 cx1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && k31.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        wx1 wx1Var = this.a;
        w22 w22Var = wx1Var.g4;
        if (w22Var != null) {
            w22Var.b(dg2Var.getMessageObject(), str);
        }
        j31 j31Var = wx1Var.Jc;
        if (j31Var != null) {
            j31Var.a(true);
        }
        if (dg2Var.getMessageObject() == null) {
            cx1Var = null;
        } else {
            cx1Var = new cx1(this, dg2Var);
        }
        wx1Var.Jc = cx1Var;
        if (!z2 && !k31.g(parse, false, null)) {
            el.o0(wx1Var, str, true, true, true, !z2, wx1Var.Jc, webPage, wx1Var.Ma);
        } else {
            k31.t(wx1Var.getParentActivity(), parse, true, true, false, wx1Var.Jc, null, false, true, false, false);
        }
    }

    @Override
    public final boolean r0(dg2 dg2Var) {
        int i;
        qh7 messageObject;
        TLRPC.Message message;
        if (dg2Var != null) {
            wx1 wx1Var = this.a;
            if (wx1Var.getParentActivity() != null) {
                i = ((e) wx1Var).currentAccount;
                if (cq7.w1(i).J4() && (messageObject = dg2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.M2 || message.translatedRichMessage == null) {
                        return messageObject.u(wx1Var.e);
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
    public final void r1(dg2 dg2Var) {
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final String s(long j) {
        TLRPC.Peer peer;
        String D0;
        wx1 wx1Var = this.a;
        if (!lvc.w(wx1Var.f)) {
            TLRPC.Chat chat = wx1Var.e;
            if (chat != null && !fh2.V(chat) && (D0 = wx1Var.getMessagesController().D0(wx1Var.e.id, j)) != null) {
                return D0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = wx1Var.v4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return uo6.M0(2131743471, null);
            }
        }
        return null;
    }

    @Override
    public final int s0() {
        wx1 wx1Var = this.a;
        tt1 tt1Var = wx1Var.E0;
        if (tt1Var == null) {
            return 0;
        }
        return (tt1Var.getMeasuredHeight() - wx1Var.E0.getPaddingBottom()) - ((int) wx1Var.X9);
    }

    @Override
    public final boolean s1() {
        wx1 wx1Var = this.a;
        if (wx1Var.q1.getKeyboardHeight() + wx1Var.Wa >= cn.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void t1(dg2 dg2Var, gt0 gt0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        qh7 messageObject = dg2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = gt0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            wx1 wx1Var = this.a;
            if (b == 1) {
                long n = im3.n(message.from_id);
                uw1 uw1Var = new uw1(this, message, (byte) 0);
                Pattern pattern = el.a;
                Activity parentActivity = wx1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = uo6.M0(2131743836, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = cn.W2(uo6.a0(null, null, 2131743835, cq7.w1(yuc.w0).E1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                f8c.X(editText, d7c.A6, null);
                editText.setHint(uo6.M0(2131743834, null));
                f8c.D(editText, d7c.B6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(d7c.R(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new vk(parentActivity)});
                if (uo6.a0) {
                    i3 = cn.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = cn.M(8.0f);
                if (uo6.a0) {
                    M = 0;
                } else {
                    M = cn.M(24.0f);
                }
                editText.setPadding(i3, M2, M, cn.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(uo6.M0(2131751527, null), new n(uw1Var, editText, (byte) 4));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                efVar.R = new sg(editText, (byte) 0);
                frameLayout.addView(editText, eff.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                cn.h3(new b1(editText, (byte) 15), 100L);
                wx1Var.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) wx1Var).currentAccount;
                    boolean A = fh2.A(i, wx1Var.e, 24);
                    if (A) {
                        i2 = ((e) wx1Var).currentAccount;
                        fh2.A(i2, wx1Var.e, 5);
                    }
                    gi giVar = new gi(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    wx1Var.y5(giVar, jl.m(starsAmount), !A);
                }
            } else if (b == 3) {
                wx1Var.e6(dg2Var, true, false, dg2Var.getLastTouchX(), dg2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                wx1Var.k2.k(messageObject.f2(), true);
            }
        }
    }

    @Override
    public final void v(dg2 dg2Var, float f, float f2) {
        wx1 wx1Var = this.a;
        wx1Var.e6(dg2Var, false, false, f, f2, true, false, false);
        wx1Var.E0.getClass();
        wx1Var.Sc(RecyclerView.U(dg2Var));
    }

    @Override
    public final boolean w0(long j) {
        TLRPC.ChatFull P0;
        wx1 wx1Var = this.a;
        TLRPC.Chat chat = wx1Var.e;
        if (chat == null || fh2.V(chat)) {
            return false;
        }
        cq7 messagesController = wx1Var.getMessagesController();
        long j2 = wx1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        jv6 jv6Var = (jv6) messagesController.v1.f(j2);
        if (jv6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) jv6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void w1() {
        z6c z6cVar;
        wx1 wx1Var = this.a;
        if (wx1Var.q1 != null && wx1Var.getParentActivity() != null) {
            Context context = wx1Var.q1.getContext();
            z6cVar = ((e) wx1Var).resourceProvider;
            eq5.V0(context, wx1Var, z6cVar, null);
        }
    }

    @Override
    public final boolean x1(co coVar) {
        TLRPC.InputStickerSet m1;
        int i;
        wx1 wx1Var = this.a;
        if (!wx1Var.getMessagesController().S3() && coVar != null && !coVar.standard) {
            long documentId = coVar.getDocumentId();
            TLRPC.Document document = coVar.document;
            if (document == null) {
                i = ((e) wx1Var).currentAccount;
                document = rn.e(i, documentId);
            }
            if (document != null && (m1 = qh7.m1(document)) != null) {
                i57.e0(yuc.w0).o0(m1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(m1);
                m54 m54Var = new m54(wx1Var, wx1Var.getParentActivity(), wx1Var.Ma, arrayList);
                e54 e54Var = m54Var.o1;
                e54Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(e54Var);
                e54Var.r = imageReceiver;
                if (e54Var.d) {
                    imageReceiver.H();
                }
                e54Var.s = true;
                e54Var.w.f(true, 1.0f);
                e54Var.r.Y(tz5.b(document), "140_140", tz5.c(mk4.y(document.thumbs, 90, false, null, false), document), "140_140", fw3.d(document.thumbs, d7c.g6, 0.2f, true), 0L, null, null, 0);
                e54Var.r.l0(7);
                ImageReceiver imageReceiver2 = e54Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = e54Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.o0(e54Var);
                boolean d8 = wx1Var.d8();
                m54Var.j0 = d8;
                m54Var.h = d8;
                wx1Var.showDialog(m54Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void y(dg2 dg2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        sp7 sp7Var;
        Integer num;
        tz5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        wx1 wx1Var = this.a;
        if (isEmpty) {
            i = ((e) wx1Var).currentAccount;
            n19 n19Var = new n19(wx1Var, i, user, null, null, wx1Var.Ma);
            dg2Var.getLocationOnScreen(new int[2]);
            n19Var.p2 = dg2Var.getNameStatusX();
            n19Var.q2 = dg2Var.getNameStatusY();
            n19Var.t2 = dg2Var.getScaleX();
            n19Var.r2 = dg2Var.getLeft();
            n19Var.s2 = dg2Var.getTop();
            n19Var.u2 = dg2Var;
            int f = lvc.f(user);
            if (f >= 7) {
                i2 = ((e) wx1Var).currentAccount;
                tp7 tp7Var = cq7.w1(i2).K3;
                if (tp7Var != null) {
                    sp7Var = tp7Var.d(f);
                } else {
                    sp7Var = null;
                }
                if (sp7Var != null) {
                    num = Integer.valueOf(sp7Var.f());
                } else {
                    num = null;
                }
                n19Var.o2 = num;
            } else {
                n19Var.o2 = Integer.valueOf(wx1Var.getThemedColor(d7c.l8[f]));
            }
            pn pnVar = dg2Var.Pa;
            if (pnVar != null && (pnVar.f[0] instanceof rn)) {
                n19Var.t2 *= 0.95f;
                if (document != null) {
                    yg0 yg0Var = new yg0(wx1Var.getParentActivity());
                    jzb d = fw3.d(document.thumbs, d7c.g6, 0.2f, false);
                    TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = tz5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && qh7.U2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = tz5.b(document);
                        str2 = "160_160";
                    }
                    tz5 tz5Var = b;
                    String str3 = str2;
                    yg0Var.setLayerNum(7);
                    yg0Var.setRoundRadius(cn.M(4.0f));
                    yg0Var.k(tz5Var, str3, tz5.c(y, document), "140_140", d, document);
                    if (qh7.N4(document)) {
                        Integer num2 = n19Var.o2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = wx1Var.getThemedColor(d7c.p6);
                        }
                        yg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        n19Var.w2 = qh7.m1(document);
                    } else {
                        n19Var.w2 = qh7.m1(document);
                    }
                    n19Var.v2 = yg0Var;
                    n19Var.y2 = true;
                }
            }
            wx1Var.showDialog(n19Var);
            return;
        }
        k31.u(wx1Var.getParentActivity(), "https://" + wx1Var.getMessagesController().S2 + "/nft/" + str);
    }

    @Override
    public final void z(dg2 dg2Var) {
        qh7 messageObject;
        if (dg2Var != null && (messageObject = dg2Var.getMessageObject()) != null && messageObject.k != null) {
            int i1 = messageObject.i1();
            wx1 wx1Var = this.a;
            if (wx1Var.Fc != i1 || wx1Var.Gc != 7) {
                TLRPC.InputPeer n1 = wx1Var.getMessagesController().n1(qh7.E0(messageObject.k));
                TLMethod_messages_getRichMessage tLMethod_messages_getRichMessage = new TLMethod_messages_getRichMessage();
                tLMethod_messages_getRichMessage.peer = n1;
                tLMethod_messages_getRichMessage.id = i1;
                j31 j31Var = wx1Var.Jc;
                if (j31Var != null) {
                    j31Var.a(true);
                    wx1Var.Jc = null;
                }
                bt1 bt1Var = new bt1(wx1Var, i1, dg2Var, (byte) 2);
                bt1Var.b = new bl1(wx1Var, r3, (byte) 14);
                wx1Var.Jc = bt1Var;
                bt1Var.d();
                int[] iArr = {wx1Var.getConnectionsManager().sendRequestTyped(tLMethod_messages_getRichMessage, new oc((byte) 0), new op1(wx1Var, bt1Var, iArr, dg2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final void z0(dg2 dg2Var, boolean z) {
        e(dg2Var, z, true, false);
    }
}
