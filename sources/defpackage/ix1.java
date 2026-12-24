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
public final class ix1 implements xf2 {
    public final yx1 a;

    public ix1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override
    public final boolean A(defpackage.eg2 r38, org.telegram.tgnet.TLRPC.TodoItem r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix1.A(eg2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void A0(eg2 eg2Var, boolean z) {
        e(eg2Var, z, true, false);
    }

    @Override
    public final void C0(defpackage.eg2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix1.C0(eg2):void");
    }

    @Override
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
        hx5 hx5Var;
        int i;
        long j;
        int i2;
        hx5 hx5Var2;
        yx1 yx1Var = this.a;
        if (yx1Var.getParentActivity() != null && tLObject != null) {
            hx5Var = ((e) yx1Var).parentLayout;
            if (hx5Var != null) {
                hx5Var2 = ((e) yx1Var).parentLayout;
                if (((ActionBarLayout) hx5Var2).w()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, yx1Var.getResourceProvider(), yx1Var.getParentActivity());
                n9c.h(l8c.A8, yx1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                c8 c8Var = new c8(yx1Var.getParentActivity(), false, false);
                c8Var.k(xo6.M0(2131747373, null), 2131232103, null);
                c8Var.setMinimumWidth(160);
                c8Var.setOnClickListener(new z91(this, (byte) 11));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(yx1Var.getParentActivity(), false, false);
                c8Var2.k(xo6.M0(2131746223, null), 2131232059, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new b0(this, (TLRPC.Chat) tLObject, eg2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                yx1 yx1Var2 = new yx1(bundle);
                yx1Var2.ra = true;
                yx1Var.presentFragmentAsPreviewWithMenu(yx1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                yx1Var.v5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (hh2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) yx1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) yx1Var).currentAccount;
                xi4 xi4Var = new xi4(j2, j, 0, "open_channel", null, "channel_rec", null, ui4.g(i2), Utilities.b.nextLong());
                String i3 = ui4.i(i);
                if (i3 != null) {
                    ui4.e.postRunnable(new oi4(i3, xi4Var, (byte) 0));
                }
            }
            yx1Var.presentFragment(new yx1(bundle));
        }
    }

    @Override
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (eg2Var != null && document != null) {
            yx1 yx1Var = this.a;
            if (yx1Var.getParentLayout() != null && V1(eg2Var)) {
                boolean V3 = fi7.V3(document);
                eg2Var.setScrimBlockBounds(rectF);
                g76 K = g76.K(yx1Var, eg2Var);
                if (V3) {
                    i = 2131745470;
                } else {
                    i = 2131745490;
                }
                K.b(2131232129, xo6.M0(i, null), new jr1(this, eg2Var, document, (byte) 3), false);
                K.p = new sw1(eg2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void E(eg2 eg2Var) {
        fi7 messageObject = eg2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.u6(true);
        yx1 yx1Var = this.a;
        yx1Var.getMessagesStorage().c2(fi7.E0(messageObject.k), messageObject.k);
        yx1Var.getMessagesController().o4.h(messageObject, true, false);
        e(eg2Var, true, false, true);
    }

    @Override
    public final void E1(eg2 eg2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull O0;
        TLRPC.User currentUser = eg2Var.getCurrentUser();
        yx1 yx1Var = this.a;
        if (cn.G1(yx1Var.getParentActivity()) && (chat = yx1Var.e) != null && currentUser != null && !hh2.V(chat)) {
            pq7 messagesController = yx1Var.getMessagesController();
            long j = yx1Var.e.id;
            long j2 = currentUser.id;
            mv6 mv6Var = (mv6) messagesController.v1.f(j);
            if (mv6Var == null && (O0 = messagesController.O0(j)) != null && O0.participants != null) {
                for (int i = 0; i < O0.participants.participants.size(); i++) {
                    chatParticipant = O0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) mv6Var.f(j2);
            d(eg2Var, chatParticipant);
        }
    }

    @Override
    public final void F(defpackage.eg2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix1.F(eg2, int, float, float, boolean):void");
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
    public final boolean G0(eg2 eg2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean x3 = fi7.x3(eg2Var.getMessageObject().k);
        yx1 yx1Var = this.a;
        if (x3) {
            TLRPC.Message message = eg2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = km3.n(peer2);
            d61 b0 = d61.b0(yx1Var);
            i2 = ((e) yx1Var).currentAccount;
            b0.Q(2131624133, 36, cn.W2(xo6.a0(null, null, 2131743531, km3.k(i2, n)))).k(true);
            return false;
        } else if (!eg2Var.getMessageObject().q()) {
            TLRPC.Message message2 = eg2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = km3.n(peer);
            d61 b02 = d61.b0(yx1Var);
            i = ((e) yx1Var).currentAccount;
            b02.Q(2131624133, 36, cn.W2(xo6.a0(null, null, 2131743532, km3.k(i, n2)))).k(true);
            return false;
        } else if (!yx1Var.getUserConfig().p()) {
            d61.b0(yx1Var).Q(2131624228, 36, cn.R2(xo6.M0(2131743508, null), -1, 2, new qw1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = hh2.M(yx1Var.e, yx1Var.x8, true);
            final eqa sendMessagesHelper = yx1Var.getSendMessagesHelper();
            final fi7 messageObject = eg2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(fi7.E0(messageObject.k)), Integer.valueOf(messageObject.i1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLMethod_messages_toggleTodoCompleted tLMethod_messages_toggleTodoCompleted = new TLMethod_messages_toggleTodoCompleted();
            tLMethod_messages_toggleTodoCompleted.msg_id = messageObject.i1();
            tLMethod_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().m1(fi7.E0(messageObject.k));
            if (z) {
                tLMethod_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tLMethod_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    eqa eqaVar = eqa.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final et7 messagesStorage = eqaVar.getMessagesStorage();
                        fi7 fi7Var = messageObject;
                        final long E0 = fi7.E0(fi7Var.k);
                        final int i1 = fi7Var.i1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        pv3 pv3Var = messagesStorage.a;
                        final long j = M;
                        pv3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.ks7.run():void");
                            }
                        });
                        eqaVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    }
                    cn.g3(new be4(eqaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void G1(eg2 eg2Var) {
        fi7 messageObject = eg2Var.getMessageObject();
        yx1 yx1Var = this.a;
        yx1Var.z5 = messageObject;
        yx1Var.I7();
    }

    @Override
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
        y22 y22Var;
        String str;
        yx1 yx1Var = this.a;
        if (!z && (y22Var = yx1Var.g4) != null) {
            fi7 messageObject = eg2Var.getMessageObject();
            if (characterStyle instanceof otc) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof lx4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            y22Var.b(messageObject, str);
        }
        yx1Var.s6(characterStyle, z, eg2Var.getMessageObject(), eg2Var);
    }

    @Override
    public final cv8 H1() {
        return this.a.eb;
    }

    @Override
    public final boolean I() {
        yx1 yx1Var = this.a;
        if (!uwc.B(yx1Var.f) && !uwc.D(yx1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        yx1 yx1Var = this.a;
        if (!yx1Var.h8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (yx1Var.getParentActivity() != null) {
                if (yx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    lu1 lu1Var = yx1Var.e0;
                    fi7 messageObject = eg2Var.getMessageObject();
                    fi7 messageObject2 = eg2Var.getMessageObject();
                    ct1 ct1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    l31 l31Var = yx1Var.Jc;
                    if (l31Var != null) {
                        l31Var.a(true);
                        yx1Var.Jc = null;
                    }
                    if (str != null && eg2Var.getMessageObject() != null) {
                        ct1Var = new ct1(yx1Var, eg2Var.getMessageObject().i1(), str, eg2Var, (byte) 1);
                        yx1Var.Jc = ct1Var;
                    } else {
                        yx1Var.Jc = null;
                    }
                    lu1Var.w0(keyboardButtonProto, messageObject, messageObject2, ct1Var);
                }
            }
        }
    }

    @Override
    public final void I1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new zo2(str2, str, false), 0, spannableString.length(), 33);
        cn.g(spannableString);
        d61.b0(this.a).i(xo6.M0(2131751945, null)).j();
    }

    @Override
    public final boolean J1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix1.J1(long):boolean");
    }

    @Override
    public final void L0(eg2 eg2Var) {
        int i;
        int i2;
        yt1 yt1Var;
        fi7 primaryMessageObject = eg2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.k3 = !primaryMessageObject.k3;
            primaryMessageObject.M1 = true;
            yx1 yx1Var = this.a;
            vt1 vt1Var = yx1Var.E0;
            if (vt1Var != null && (yt1Var = yx1Var.G0) != null && yt1Var.y < 0) {
                for (int childCount = vt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = yx1Var.E0.getChildAt(childCount);
                    yx1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && rke.d(childAt)) {
                        i2 = yx1Var.o7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            yx1Var.nd(primaryMessageObject, false);
            ws5 ws5Var = yx1Var.T1;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            if (i >= 0 && eg2Var.getCurrentMessagesGroup() == null) {
                yx1Var.G0.g1(i, i2);
            }
        }
    }

    @Override
    public final void M0(eg2 eg2Var, float f, float f2) {
        this.a.e6(eg2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void M1(eg2 eg2Var) {
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.m6();
            messageObject.M1 = true;
            eg2Var.M1();
            eg2Var.requestLayout();
            this.a.H0.M(messageObject, false, false);
        }
    }

    @Override
    public final int N() {
        return this.a.k4;
    }

    @Override
    public final void O(eg2 eg2Var) {
        fi7 primaryMessageObject = eg2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.nd(primaryMessageObject, false);
    }

    @Override
    public final String O0(eg2 eg2Var) {
        yx1 yx1Var;
        int i;
        if (eg2Var.getMessageObject() != null && (i = (yx1Var = this.a).Fc) != 0 && i == eg2Var.getMessageObject().i1() && yx1Var.Gc == 3) {
            return yx1Var.Ic;
        }
        return null;
    }

    @Override
    public final int P(eg2 eg2Var) {
        yx8 yx8Var;
        yx1 yx1Var = this.a;
        if (yx1Var.Md.f && (yx8Var = yx1Var.Vd) != null && yx8Var.n == eg2Var && yx8Var.a.getWidth() > 0) {
            return yx1Var.Vd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final void P0(eg2 eg2Var) {
        if (eg2Var.getMessageObject().K3()) {
            R0();
            return;
        }
        yx1 yx1Var = this.a;
        if (!yx1Var.E3 && yx1Var.E0 != null && yx1Var.getParentActivity() != null && yx1Var.fragmentView != null) {
            if (yx1Var.N2 == null) {
                int indexOfChild = yx1Var.q1.indexOfChild(yx1Var.Y);
                if (indexOfChild != -1) {
                    ws5 D4 = yx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yx1Var.N2 = D4;
                    D4.v(xo6.M0(2131748968, null));
                } else {
                    return;
                }
            }
            fi7 messageObject = eg2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = eg2Var.getCurrentUser();
                float compactForwardHintTop = eg2Var.getCompactForwardHintTop();
                if (Float.isNaN(compactForwardHintTop)) {
                    if (currentUser != null && currentUser.id == 0) {
                        compactForwardHintTop = (eg2Var.getMeasuredHeight() - Math.max(0, eg2Var.getBottom() - ((View) eg2Var.getParent()).getMeasuredHeight())) - cn.M(50.0f);
                    } else {
                        compactForwardHintTop = cn.M(22.0f);
                        if (!messageObject.a4() && eg2Var.E9 && eg2Var.p9 != null) {
                            compactForwardHintTop += cn.M(20.0f);
                        }
                    }
                }
                if (yx1Var.C7(eg2Var, compactForwardHintTop) > cn.M(80.0f)) {
                    yx1Var.N2.z(yx1Var.B7(eg2Var, eg2Var.getForwardNameCenterX()), yx1Var.C7(eg2Var, compactForwardHintTop) - cn.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void Q(eg2 eg2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        yx1 yx1Var = this.a;
        if (yx1Var.getParentActivity() != null) {
            if (yx1Var.Fa == null) {
                dj9 dj9Var = new dj9(yx1Var.getParentActivity());
                yx1Var.Fa = dj9Var;
                yx1Var.q1.addView(dj9Var, mgf.e(-1, -1, 48));
            }
            dj9 dj9Var2 = yx1Var.Fa;
            HashMap hashMap = dj9Var2.a;
            ArrayList arrayList = dj9Var2.c;
            arrayList.clear();
            int i = dj9Var2.d;
            hwc h = hwc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = x57.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && pq7.v1(i).a2(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = pq7.v1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !km3.B(j3)) {
                        if (km3.D(dialog.id)) {
                            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(dialog.id));
                            if (a2 != null && !uwc.v(a2) && !uwc.z(a2) && !uwc.C(a2.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-dialog.id));
                            if (N0 != null && !N0.forum && !hh2.r0(N0) && ((!N0.gigagroup || hh2.N(N0)) && (!hh2.T(N0) || N0.creator || (((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages) || N0.megagroup)))) {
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
            String b = dj9.b(eg2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && km3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                cj9 cj9Var = new cj9(dj9Var2, eg2Var, arrayList5, new bh9(dj9Var2, b, (byte) 11));
                cj9Var.setBounds(0, 0, dj9Var2.getMeasuredWidth(), dj9Var2.getMeasuredHeight());
                cj9Var.setCallback(dj9Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, cj9Var);
                }
            }
        }
    }

    @Override
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        fi7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (eg2Var != null && pageBlock != null) {
            yx1 yx1Var = this.a;
            if (yx1Var.getParentActivity() != null && (messageObject = eg2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    p1a p1aVar = (p1a) arrayList2.get(i);
                    if (p1aVar instanceof c2a) {
                        arrayList.add(((c2a) p1aVar).w0);
                    } else if (p1aVar instanceof o2a) {
                        arrayList.add(((o2a) p1aVar).w0);
                    } else if (p1aVar instanceof u1a) {
                        ArrayList arrayList3 = ((u1a) p1aVar).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((j1a) obj).b);
                        }
                    } else if (p1aVar instanceof g2a) {
                        ArrayList arrayList4 = ((g2a) p1aVar).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((j1a) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.U1(null, yx1Var, null);
                    return r0.n1(null, null, null, null, null, null, null, indexOf, new ow1(yx1Var, arrayList), null, 0L, 0L, 0L, true, new nw1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean Q1(fi7 fi7Var) {
        return !this.a.s.containsKey(fi7Var);
    }

    @Override
    public final iy1 R() {
        return this.a.Zc;
    }

    @Override
    public final void R0() {
        yx1 yx1Var = this.a;
        yx1Var.o6();
        UndoView undoView = yx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, yx1Var.p6, null);
    }

    @Override
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        fi7 messageObject;
        if (chat == null) {
            return;
        }
        yx1 yx1Var = this.a;
        aVar = ((e) yx1Var).actionBar;
        if (!aVar.D() && !yx1Var.i8()) {
            if (!z && chat.signature_profiles && (messageObject = eg2Var.getMessageObject()) != null && fi7.E0(messageObject.k) != 1271266957) {
                yx1Var.La(km3.n(messageObject.k.from_id));
                return;
            } else {
                h(eg2Var, chat, i, z);
                return;
            }
        }
        yx1Var.Ya(eg2Var, f, f2, true);
    }

    @Override
    public final void S(fi7 fi7Var) {
        this.a.s.put(fi7Var, Boolean.TRUE);
    }

    @Override
    public final void S0(eg2 eg2Var) {
        yx1 yx1Var = this.a;
        if (!yx1Var.getMessagesController().l5()) {
            ef efVar = new ef(3, null, yx1Var.getParentActivity());
            efVar.r(200L);
            yx1Var.getMessagesController().S0(new se(this, efVar, eg2Var, (byte) 11));
            return;
        }
        if (eg2Var.getMessageObject() != null) {
            eg2Var.getMessageObject().u2 = Boolean.FALSE;
        }
        eg2Var.a4();
    }

    @Override
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        yx1 yx1Var = this.a;
        yx1Var.getSendMessagesHelper().m0(true, eg2Var.getMessageObject(), keyboardInlineButton, null, null, yx1Var);
    }

    @Override
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        dt1 dt1Var;
        int i;
        ds7 ds7Var;
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            yx1 yx1Var = this.a;
            l31 l31Var = yx1Var.Jc;
            if (l31Var != null) {
                l31Var.a(true);
                yx1Var.Jc = null;
            }
            if (eg2Var.getMessageObject() == null) {
                yx1Var.Jc = null;
                dt1Var = null;
            } else {
                dt1Var = new dt1(yx1Var, eg2Var.getMessageObject().i1(), eg2Var, (byte) 1);
                yx1Var.Jc = dt1Var;
            }
            i = ((e) this.a).currentAccount;
            ygb v = ygb.v(i, false);
            Objects.requireNonNull(dt1Var);
            zq1 zq1Var = new zq1(dt1Var, (byte) 11);
            Context context = LaunchActivity.O1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            h8c F = ygb.F();
            if (messageObject != null && context != null) {
                long E0 = fi7.E0(messageObject.k);
                int i1 = messageObject.i1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = pq7.v1(v.a).m1(E0);
                tL_inputInvoiceMessage.msg_id = i1;
                TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                JSONObject u = sz0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                }
                tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                ds7Var = new ds7(v, ConnectionsManager.getInstance(v.a).sendRequest(tLMethod_payments_getPaymentForm, new ww0(v, messageObject, tL_inputInvoiceMessage, zq1Var, (byte) 24)), (byte) 24);
            } else {
                ds7Var = null;
            }
            if (ds7Var != null) {
                dt1Var.b = ds7Var;
                dt1Var.d();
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
                    TLRPC.TL_message U5 = yx1.U5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        U5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        U5.attachPath = message.attachPath;
                    }
                    U5.media = tL_messageExtendedMedia.media;
                    U5.noforwards = true;
                    arrayList.add(new fi7(messageObject.K1, U5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer r0 = PhotoViewer.r0();
                yx1 yx1Var2 = this.a;
                r0.U1(null, yx1Var2, yx1Var2.Ma);
                PhotoViewer.r0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.pb);
            }
        }
    }

    @Override
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.u6(eg2Var, reactionCount, z, f, f2);
    }

    @Override
    public final boolean T1(eg2 eg2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        se0 b;
        int i2;
        pu1 pu1Var;
        ou1 ou1Var;
        if (!g()) {
            return false;
        }
        yx1 yx1Var = this.a;
        if (yx1Var.e != null && (((pu1Var = yx1Var.h1) == null || pu1Var.getVisibility() != 0) && ((ou1Var = yx1Var.X) == null || ou1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = yx1Var.e;
        if (chat != null && ((yx1Var.w4 == 0 || yx1Var.B4) && (!hh2.T(chat) || yx1Var.e.megagroup))) {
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
        TLRPC.UserFull b2 = yx1Var.getMessagesController().b2(user.id);
        if (b2 == null) {
            i = ((e) yx1Var).classGuid;
            b = se0.b(user, i, ye0VarArr);
        } else {
            b = se0.c(user, b2, ye0VarArr);
            if (!vq4.h(b)) {
                i2 = ((e) yx1Var).classGuid;
                b = se0.b(user, i2, ye0VarArr);
            }
        }
        if (vq4.h(b)) {
            vq4.q().G((ViewGroup) yx1Var.fragmentView, yx1Var.Ma, b, new eg(this, eg2Var, user, (byte) 15));
            return true;
        }
        g76 K = g76.K(yx1Var, eg2Var);
        K.b(2131232281, xo6.M0(2131747348, null), new Runnable(this) {
            public final ix1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b3 = r3;
                TLRPC.User user2 = user;
                ix1 ix1Var = this.b;
                switch (b3) {
                    case 0:
                        ix1Var.m(user2, false);
                        return;
                    case 1:
                        ix1Var.c(user2);
                        return;
                    default:
                        ix1Var.a.Ja(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232128, xo6.M0(2131745154, null), new jr1(this, eg2Var, user, (byte) 4), false);
        K.l(2131232237, xo6.M0(2131748245, null), new Runnable(this) {
            public final ix1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b3 = r3;
                TLRPC.User user2 = user;
                ix1 ix1Var = this.b;
                switch (b3) {
                    case 0:
                        ix1Var.m(user2, false);
                        return;
                    case 1:
                        ix1Var.c(user2);
                        return;
                    default:
                        ix1Var.a.Ja(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232369, xo6.M0(2131753712, null), new Runnable(this) {
            public final ix1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b3 = r3;
                TLRPC.User user2 = user;
                ix1 ix1Var = this.b;
                switch (b3) {
                    case 0:
                        ix1Var.m(user2, false);
                        return;
                    case 1:
                        ix1Var.c(user2);
                        return;
                    default:
                        ix1Var.a.Ja(user2);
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
    public final void U(eg2 eg2Var, ad8 ad8Var) {
        TLRPC.Message message;
        if (eg2Var == null) {
            ad8Var.run();
            return;
        }
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.z4() || messageObject.k3()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        ad8Var.run();
    }

    @Override
    public final void V(eg2 eg2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        yx1 yx1Var = this.a;
        aVar = ((e) yx1Var).actionBar;
        boolean z = true;
        if (!aVar.D() && !yx1Var.i8()) {
            if (eg2Var != null && eg2Var.getMessageObject() != null && eg2Var.getMessageObject().C4()) {
                o1(eg2Var, 10);
                return;
            }
            if (!hh2.c0(yx1Var.e) && !yx1Var.q8()) {
                z = false;
            }
            m(user, z);
            return;
        }
        yx1Var.Ya(eg2Var, f, f2, true);
    }

    @Override
    public final void V0(eg2 eg2Var) {
        fi7 fi7Var;
        long j;
        int i;
        ArrayList arrayList;
        ij2 ij2Var;
        ai7 ai7Var;
        int i2;
        yx1 yx1Var = this.a;
        dj9 dj9Var = yx1Var.Fa;
        if (dj9Var != null) {
            HashMap hashMap = dj9Var.a;
            cj9 cj9Var = (cj9) hashMap.get(dj9.b(eg2Var));
            w51 w51Var = null;
            if (cj9Var != null) {
                fi7Var = cj9Var.I;
            } else {
                fi7Var = null;
            }
            cj9 cj9Var2 = (cj9) yx1Var.Fa.a.get(dj9.b(eg2Var));
            if (cj9Var2 != null && (i2 = cj9Var2.V) != -1) {
                j = cj9Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (fi7Var != null && j != 0) {
                Activity parentActivity = yx1Var.getParentActivity();
                i = ((e) yx1Var).currentAccount;
                boolean z = false;
                if (!el.h(parentActivity, i, j, false)) {
                    if (fi7Var.g1() != 0 && (ai7Var = (ai7) yx1Var.T6.f(fi7Var.g1())) != null) {
                        arrayList = ai7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = yz6.r(fi7Var);
                    }
                    if (j == hwc.h(hwc.w0).n) {
                        z = true;
                    }
                    long j2 = j;
                    ij2 ij2Var2 = new ij2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        ij2Var2.run();
                        ij2Var = null;
                    } else {
                        ij2Var = ij2Var2;
                    }
                    w51Var = d61.v(yx1Var.getParentActivity(), yx1Var, null, 1, j2, 1, yx1Var.getThemedColor(l8c.oj), yx1Var.getThemedColor(l8c.qj), 5000, false, ij2Var);
                    w51Var.k = true;
                    w51Var.k(w51Var.e instanceof h51);
                }
            }
            cj9 cj9Var3 = (cj9) hashMap.get(dj9.b(eg2Var));
            if (cj9Var3 != null) {
                if (w51Var == null) {
                    cj9Var3.V = -1;
                    cj9Var3.d();
                    return;
                }
                a51 a51Var = w51Var.e;
                if (!(a51Var instanceof d51)) {
                    cj9Var3.d();
                    return;
                }
                d51 d51Var = (d51) a51Var;
                cj9Var3.a0 = d51Var;
                d51Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = cj9Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(cj9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final boolean V1(eg2 eg2Var) {
        fi7 messageObject;
        if (eg2Var == null) {
            messageObject = null;
        } else {
            messageObject = eg2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            yx1 yx1Var = this.a;
            if (yx1Var.k4 != 1 && !yx1Var.e8() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i) {
        CharSequence R2;
        int i2;
        SpannableStringBuilder W2;
        int i3;
        yx1 yx1Var = this.a;
        try {
            if (i == 0) {
                yx1Var.z5();
                iv1 iv1Var = yx1Var.S3;
                if (iv1Var != null) {
                    iv1Var.l(0L, 84, null, new qw1(this, (byte) 1));
                    yx1Var.S3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = xo6.x(yx1Var.getMessagesController().N3, true);
                if (yx1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) yx1Var).currentAccount;
                    W2 = cn.W2(xo6.G(rnc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) yx1Var).currentAccount;
                    W2 = cn.W2(xo6.G(rnc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                d61.b0(yx1Var).G(2131624312, 6, W2).k(true);
                yx1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = xo6.x(yx1Var.getMessagesController().N3, true);
                d61 b0 = d61.b0(yx1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) cn.W2(xo6.G(yx1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    R2 = cn.R2(xo6.M0(2131743414, null), -1, 0, new qw1(this, (byte) 2), null);
                } else if (yx1Var.getMessagesController().N3 <= 0) {
                    R2 = "";
                } else {
                    R2 = cn.R2(xo6.a0(null, null, 2131743413, x2), -1, 0, new qw1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(R2);
                b0.getClass();
                d51 d51Var = new d51(b0.X(), b0.c);
                d51Var.g(2131624312, 36, 36, new String[0]);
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
                d51Var.b.setText(append2);
                d51Var.b.setSingleLine(false);
                d51Var.b.setMaxLines(6);
                b0.b(d51Var, 7000).k(true);
                tz0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final boolean X() {
        if (this.a.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void X0(defpackage.eg2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix1.X0(eg2):void");
    }

    @Override
    public final CharacterStyle Y(eg2 eg2Var) {
        yx1 yx1Var;
        int i;
        if (eg2Var.getMessageObject() != null && (i = (yx1Var = this.a).Fc) != 0 && i == eg2Var.getMessageObject().i1() && yx1Var.Gc == 1) {
            return yx1Var.Hc;
        }
        return null;
    }

    @Override
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject != null) {
            int a = oz8.a(messageObject);
            boolean a2 = the.a(a, 7);
            yx1 yx1Var = this.a;
            if (a2) {
                d61.b0(yx1Var).Q(2131624007, 36, oz8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                yx1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                eg2Var.X(true);
            } else if (yx1Var.getParentActivity() != null) {
                if (yx1Var.G2 == null) {
                    int indexOfChild = yx1Var.q1.indexOfChild(yx1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ws5 D4 = yx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yx1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<cg2> pollButtons = eg2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        cg2 cg2Var = pollButtons.get(i4);
                        float y = ((eg2Var.getY() + cg2Var.b) - cn.M(4.0f)) - yx1Var.X9;
                        yx1Var.J2 = cn.M(13.3f) + cg2Var.a;
                        int h = ds1.h(6.0f, cg2Var.b, i3);
                        yx1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = yx1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        yx1Var.E0.C0(0, (int) f, null);
                        yx1Var.I2 = eg2Var;
                        return;
                    }
                }
                yx1Var.Bc(eg2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final void Z1(eg2 eg2Var, float f, float f2) {
        fi7 messageObject = eg2Var.getMessageObject();
        int i = messageObject.D;
        yx1 yx1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(yx1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(km3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.i1();
                ef efVar = new ef(3, null, yx1Var.getParentActivity());
                TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
                tLMethod_phone_getGroupCall.call = tL_inputGroupCallInviteMessage;
                tLMethod_phone_getGroupCall.limit = yx1Var.getMessagesController().r4.L3.f();
                efVar.setOnCancelListener(new cw0(this, yx1Var.getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new hq0(this, efVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                efVar.r(600L);
                return;
            }
            TLRPC.User user = yx1Var.f;
            if (user != null) {
                boolean V4 = messageObject.V4();
                TLRPC.UserFull userFull = yx1Var.y8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                d8d.m(user, V4, i2, yx1Var.getParentActivity(), yx1Var.getMessagesController().b2(yx1Var.f.id), yx1Var.getAccountInstance());
                return;
            }
            return;
        }
        yx1Var.e6(eg2Var, true, false, f, f2, messageObject.U3(), false, false);
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        yx1 yx1Var = this.a;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null) {
            CharSequence fieldText = lu1Var.getFieldText();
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
            String K = hh2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                yx1Var.e0.setFieldText(spannableStringBuilder);
                cn.h3(new qw1(this, (byte) 6), 200L);
            }
        }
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
        yx1 yx1Var = this.a;
        aVar = ((e) yx1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) yx1Var).actionBar;
            if (!aVar2.D() && !yx1Var.i8()) {
                z = ((e) yx1Var).inPreviewMode;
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
        yx1 yx1Var = this.a;
        if (!yx1Var.i8()) {
            z = ((e) yx1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void b2(eg2 eg2Var) {
        yx1 yx1Var = this.a;
        yx1Var.fb.k(eg2Var, yx1Var, true);
        yx1Var.E0.P0(false);
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        yx1 yx1Var = this.a;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null) {
            CharSequence fieldText = lu1Var.getFieldText();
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
            String p = uwc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(rl4.q(uwc.k(user, false), " "));
                spannableString.setSpan(new otc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            yx1Var.e0.setFieldText(spannableStringBuilder);
            cn.h3(new qw1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final void c0(fi7 fi7Var) {
        if (fi7.X4(fi7Var.k)) {
            this.a.Lb(fi7Var, true);
        }
    }

    @Override
    public final void c1(eg2 eg2Var, float f, float f2) {
        cj9 cj9Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        dj9 dj9Var = this.a.Fa;
        if (dj9Var != null && (cj9Var = (cj9) dj9Var.a.get(dj9.b(eg2Var))) != null) {
            zi9[] zi9VarArr = cj9Var.x;
            RectF rectF = cj9Var.r;
            if (cj9Var.Q) {
                float f4 = (f - rectF.left) + cj9Var.Y;
                float f5 = (f2 - rectF.top) + cj9Var.Z;
                int floor = (int) Math.floor((f4 - (cn.M(9.0f) - (cn.M(11.0f) / 2.0f))) / cn.M(53.0f));
                if ((-cn.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = qhf.b(floor, 0, zi9VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (cj9Var.V != i) {
                    cj9Var.a.performHapticFeedback(3, 1);
                    cj9Var.V = i;
                    for (int i2 = 0; i2 < zi9VarArr.length; i2++) {
                        zi9 zi9Var = zi9VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (zi9Var.p != z) {
                            ValueAnimator valueAnimator = zi9Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            zi9Var.p = z;
                            float f7 = zi9Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            zi9Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            zi9Var.n.addUpdateListener(zi9Var);
                            zi9Var.n.setInterpolator(bj9.a);
                            zi9Var.n.start();
                        }
                        zi9 zi9Var2 = zi9VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (zi9Var2.m != z2) {
                            ValueAnimator valueAnimator2 = zi9Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            zi9Var2.m = z2;
                            float f8 = zi9Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            zi9Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            zi9Var2.k.addUpdateListener(zi9Var2);
                            zi9Var2.k.setInterpolator(bj9.a);
                            zi9Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    public final void d(eg2 eg2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        h8c h8cVar;
        TLRPC.User currentUser = eg2Var.getCurrentUser();
        yx1 yx1Var = this.a;
        yx1Var.getUserConfig().f();
        if (cn.G1(yx1Var.getParentActivity()) && (chat = yx1Var.e) != null && currentUser != null && !hh2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == yx1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == yx1Var.getUserConfig().e()) {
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
                Activity parentActivity = yx1Var.getParentActivity();
                i = ((e) yx1Var).currentAccount;
                h8cVar = ((e) yx1Var).resourceProvider;
                b4c.b(parentActivity, i, -yx1Var.e.id, currentUser, str2, z6, z7, z3, h8cVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == yx1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (hh2.T(yx1Var.e)) {
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                yx1Var.getMessagesController();
                tLMethod_channels_getParticipant.channel = pq7.j1(yx1Var.e);
                tLMethod_channels_getParticipant.participant = yx1Var.getMessagesController().m1(currentUser.id);
                yx1Var.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant, new oc((byte) 0), new ej2(this, eg2Var, (byte) 8));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = yx1Var.getParentActivity();
            i = ((e) yx1Var).currentAccount;
            h8cVar = ((e) yx1Var).resourceProvider;
            b4c.b(parentActivity2, i, -yx1Var.e.id, currentUser, str2, z62, z72, z3, h8cVar);
        }
    }

    @Override
    public final void d0(String str) {
        yx1 yx1Var = this.a;
        pu1 pu1Var = yx1Var.h1;
        if (pu1Var == null || pu1Var.getVisibility() != 0) {
            ou1 ou1Var = yx1Var.X;
            if ((ou1Var == null || ou1Var.getVisibility() != 0) && yx1Var.e0 != null && str != null && str.length() > 0) {
                lu1 lu1Var = yx1Var.e0;
                lu1Var.setFieldText("@" + str + " ");
                yx1Var.e0.u1();
            }
        }
    }

    @Override
    public final void d1(eg2 eg2Var) {
        yx8 yx8Var = this.a.Vd;
        if (yx8Var != null && yx8Var.n == eg2Var) {
            yx8Var.x.getClass();
        }
    }

    @Override
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
        e(eg2Var, z, true, z2);
    }

    public final void e(eg2 eg2Var, boolean z, boolean z2, boolean z3) {
        fi7 primaryMessageObject;
        int i;
        int i2;
        yt1 yt1Var;
        if (eg2Var == null || (primaryMessageObject = eg2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        yx1 yx1Var = this.a;
        vt1 vt1Var = yx1Var.E0;
        if (vt1Var != null && (yt1Var = yx1Var.G0) != null && yt1Var.y < 0) {
            for (int childCount = vt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = yx1Var.E0.getChildAt(childCount);
                yx1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && rke.d(childAt)) {
                    i2 = yx1Var.o7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && eg2Var.getCurrentMessagesGroup() == null) {
            yt1 yt1Var2 = yx1Var.G0;
            if (z3) {
                yx1Var.E0.getClass();
                yt1Var2.h1(RecyclerView.U(eg2Var), eg2Var.getTop() - ((int) yx1Var.X9), false);
            } else {
                yt1Var2.g1(i, i2);
            }
        }
        yx1Var.g1 = z2;
        yx1Var.nd(primaryMessageObject, false);
        yx1Var.g1 = false;
    }

    @Override
    public final void e0(eg2 eg2Var, int i) {
        boolean z = eg2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        yx1 yx1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) eg2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (yx1Var.p6 != j) {
                yx1Var.presentFragment(yx1.na(j));
            } else {
                yx1Var.t1.e(false, false);
            }
        }
        if (eg2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            yx1Var.presentFragment(ProfileActivity.m3(((TLRPC.TL_messageMediaGiveawayResults) eg2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final boolean e1() {
        yx1 yx1Var = this.a;
        if (yx1Var.q1.getMeasuredWidth() > yx1Var.q1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e2(int i) {
        boolean z;
        hx5 hx5Var;
        hx5 hx5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        yx1 yx1Var = this.a;
        z = ((e) yx1Var).inPreviewMode;
        if (z && yx1Var.ra) {
            hx5Var = ((e) yx1Var).parentLayout;
            if (hx5Var != null) {
                hx5Var2 = ((e) yx1Var).parentLayout;
                ((ActionBarLayout) hx5Var2).p();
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
    public final boolean f1(fi7 fi7Var) {
        gw1 gw1Var;
        yx1 yx1Var = this.a;
        if (yx1Var.Ob == 0 || fi7Var.i1() != yx1Var.Ob || fi7.E0(fi7Var.k) != yx1Var.p6 || yx1Var.k4 != 0) {
            if ((fi7.E0(fi7Var.k) == 1271266957 || ((gw1Var = yx1Var.H0) != null && gw1Var.R)) && yx1Var.k4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        hp1 hp1Var;
        ij2 ij2Var;
        boolean z;
        h8c h8cVar;
        long j;
        nga ngaVar;
        int i;
        boolean z2;
        int i2;
        oga ogaVar;
        int i3;
        float f;
        ws5 ws5Var;
        int i4;
        l5a l5aVar;
        y22 y22Var;
        boolean z3;
        long j2;
        y22 y22Var2;
        ArrayList arrayList = null;
        if (!fi7Var.e5() && !fi7Var.r4()) {
            if (!fi7.d5(fi7Var.k) && !fi7Var.s4()) {
                if (fi7Var.U3()) {
                    MediaController x = MediaController.x();
                    ArrayList G = this.a.H0.G();
                    yx1 yx1Var = this.a;
                    long j3 = yx1Var.h7;
                    boolean z4 = !yx1Var.H0.R;
                    if (yx1Var.B4) {
                        long c = yx1Var.c();
                        z3 = z4;
                        j2 = c;
                    } else {
                        z3 = z4;
                        j2 = 0;
                    }
                    boolean m0 = x.m0(G, fi7Var, j3, z3, null, j2);
                    if (m0 && (y22Var2 = this.a.g4) != null) {
                        y22Var2.a(fi7Var, "open_media", ui4.f(fi7Var), null, true);
                    }
                    return m0;
                }
            } else {
                if (eg2Var.Q2()) {
                    float voiceHeaderTop = eg2Var.getVoiceHeaderTop() + eg2Var.getY();
                    yx1 yx1Var2 = this.a;
                    if (voiceHeaderTop >= yx1Var2.X9) {
                        yx1Var2.fa = fi7Var.i1();
                        this.a.ga = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(fi7Var);
                if (!Q) {
                    this.a.fa = 0;
                }
                MediaController x2 = MediaController.x();
                if (Q) {
                    arrayList = this.a.p6(fi7Var, false);
                }
                x2.q0(arrayList, false);
                if (Q && (y22Var = this.a.g4) != null) {
                    y22Var.a(fi7Var, "open_media", ui4.f(fi7Var), null, true);
                }
                return Q;
            }
        } else {
            pga pgaVar = this.a.Ha;
            if (pgaVar == null || pgaVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!fi7Var.a4()) {
                            d61.b0(this.a).w(2131232827, xo6.M0(2131742956, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ha = new pga(this.a.getParentActivity());
                pga pgaVar2 = this.a.Ha;
                if (!fi7Var.a4()) {
                    hp1Var = this.a.Lb(fi7Var, true);
                } else {
                    hp1Var = null;
                }
                if (!fi7Var.a4()) {
                    ij2Var = this.a.Kb(fi7Var);
                } else {
                    ij2Var = null;
                }
                Activity activity = pgaVar2.a;
                nga ngaVar2 = pgaVar2.c;
                pgaVar2.c0 = hp1Var;
                pgaVar2.d0 = ij2Var;
                oga ogaVar2 = pgaVar2.R;
                if (ogaVar2 != null) {
                    ngaVar2.removeView(ogaVar2);
                    pgaVar2.R = null;
                }
                pgaVar2.S = eg2Var;
                fi7 messageObject = eg2Var.getMessageObject();
                pgaVar2.Q = messageObject;
                if (messageObject != null && messageObject.s4()) {
                    z = true;
                } else {
                    z = false;
                }
                pgaVar2.W = z;
                eg2 eg2Var2 = pgaVar2.S;
                if (eg2Var2 != null) {
                    h8cVar = eg2Var2.getResourcesProvider();
                } else {
                    h8cVar = null;
                }
                pgaVar2.P = h8cVar;
                if (pgaVar2.S != null) {
                    pgaVar2.Y = 0.0f;
                    pgaVar2.Z = eg2Var.h;
                    if (eg2Var.getParent() instanceof View) {
                        View view = (View) eg2Var.getParent();
                        pgaVar2.Y = view.getY() + pgaVar2.Y;
                        pgaVar2.Z = view.getY() + pgaVar2.Z;
                    }
                    int width = pgaVar2.S.getWidth();
                    int height = pgaVar2.S.getHeight();
                    if (pgaVar2.W) {
                        height = Math.min(cn.M(360.0f), Math.min(width, cn.q.y));
                    }
                    pgaVar2.O = height - pgaVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / cn.p);
                    j = 0;
                    int i5 = height;
                    ngaVar = ngaVar2;
                    oga ogaVar3 = new oga(pgaVar2, pgaVar2.getContext(), hwc.w0, pgaVar2.S.getResourcesProvider(), width, i5);
                    pgaVar2.R = ogaVar3;
                    pgaVar2.S.t0(ogaVar3);
                    pgaVar2.R.s0(pgaVar2.S);
                    pgaVar2.R.setDelegate(new cyf((byte) 26));
                    oga ogaVar4 = pgaVar2.R;
                    fi7 fi7Var2 = pgaVar2.Q;
                    ai7 currentMessagesGroup = pgaVar2.S.getCurrentMessagesGroup();
                    eg2 eg2Var3 = pgaVar2.S;
                    ogaVar4.M3(fi7Var2, currentMessagesGroup, eg2Var3.I, eg2Var3.H, false, false);
                    if (!pgaVar2.W) {
                        i70 i70Var = new i70();
                        pgaVar2.a0 = i70Var;
                        oga ogaVar5 = pgaVar2.R;
                        i70Var.i = ogaVar5;
                        ogaVar5.gd = i70Var;
                        if (ogaVar5.getSeekBarWaveform() != null) {
                            gha seekBarWaveform = pgaVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = pgaVar2.s;
                            eg2 eg2Var4 = seekBarWaveform.n;
                            if (eg2Var4 != null) {
                                eg2Var4.invalidate();
                            }
                        }
                    }
                    pgaVar2.L = false;
                    ngaVar.addView(pgaVar2.R, new FrameLayout.LayoutParams(pgaVar2.S.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    ngaVar = ngaVar2;
                    i = 360;
                }
                TextureView textureView = pgaVar2.T;
                if (textureView != null) {
                    ngaVar.removeView(textureView);
                    pgaVar2.T = null;
                }
                if (pgaVar2.W) {
                    pgaVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    pgaVar2.T = textureView2;
                    ngaVar.addView(textureView2, 0, mgf.c(i, i));
                }
                m2d m2dVar = MediaController.x().m0;
                if (m2dVar != null) {
                    m2dVar.f0();
                }
                m2d m2dVar2 = pgaVar2.x;
                if (m2dVar2 != null) {
                    m2dVar2.f0();
                    pgaVar2.x.l0();
                    pgaVar2.x = null;
                }
                eg2 eg2Var5 = pgaVar2.S;
                if (eg2Var5 != null && eg2Var5.getMessageObject() != null) {
                    ok4.I(pgaVar2.S.getMessageObject().K1);
                    File L = ok4.L(pgaVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        ok4.I(pgaVar2.S.getMessageObject().K1);
                        L = ok4.P(pgaVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && pgaVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(pgaVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        pgaVar2.x = new m2d();
                        if (pgaVar2.W) {
                            l5aVar = l5a.h(pgaVar2.S.getMessageObject(), L);
                        } else {
                            l5aVar = null;
                        }
                        pgaVar2.X = l5aVar;
                        if (l5aVar != null) {
                            pgaVar2.x.A0(Collections.singletonList(l5aVar));
                        }
                        m2d m2dVar3 = pgaVar2.x;
                        m2dVar3.N = new dw8(pgaVar2, (byte) 15);
                        if (pgaVar2.a0 != null) {
                            m2dVar3.O = new eg9(pgaVar2, (byte) 11);
                        }
                        if (pgaVar2.W) {
                            m2dVar3.z0(pgaVar2.T);
                        }
                        pgaVar2.x.i0(Uri.fromFile(L), "other");
                        pgaVar2.x.g0();
                        yz3 yz3Var = pgaVar2.I;
                        if (yz3Var != null) {
                            yz3Var.s = pgaVar2.x;
                            yz3Var.a();
                        }
                    }
                    yx1 yx1Var3 = this.a;
                    yx1Var3.showDialog(yx1Var3.Ha);
                    return false;
                }
                ws5 ws5Var2 = pgaVar2.y;
                if (ws5Var2 != null) {
                    ngaVar.removeView(ws5Var2);
                    pgaVar2.y = null;
                }
                fi7 fi7Var3 = pgaVar2.Q;
                if (fi7Var3 != null && fi7Var3.a4()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fi7 fi7Var4 = pgaVar2.Q;
                if (fi7Var4 != null && fi7.E0(fi7Var4.k) != hwc.h(pgaVar2.Q.K1).e()) {
                    ws5 ws5Var3 = new ws5(activity, 3);
                    pgaVar2.y = ws5Var3;
                    ws5Var3.r(true);
                    if (z2) {
                        long E0 = fi7.E0(pgaVar2.Q.k);
                        int i6 = (E0 > j ? 1 : (E0 == j ? 0 : -1));
                        fi7 fi7Var5 = pgaVar2.Q;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User a2 = pq7.v1(fi7Var5.K1).a2(Long.valueOf(E0));
                            if (a2 != null) {
                                str = uwc.k(a2, true);
                            }
                        } else {
                            TLRPC.Chat N0 = pq7.v1(fi7Var5.K1).N0(Long.valueOf(-E0));
                            if (N0 != null) {
                                str = N0.title;
                            }
                        }
                        ws5 ws5Var4 = pgaVar2.y;
                        if (pgaVar2.W) {
                            i4 = 2131743036;
                        } else {
                            i4 = 2131742957;
                        }
                        ws5Var4.v(cn.W2(xo6.a0(null, null, i4, str)));
                    } else {
                        ws5 ws5Var5 = pgaVar2.y;
                        if (pgaVar2.W) {
                            i3 = 2131743037;
                        } else {
                            i3 = 2131742958;
                        }
                        ws5Var5.v(cn.W2(xo6.M0(i3, null)));
                    }
                    pgaVar2.y.s(12.0f);
                    ws5 ws5Var6 = pgaVar2.y;
                    if (!z2 && !pgaVar2.S.I) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    ws5Var6.setPadding(cn.M(f), 0, 0, 0);
                    boolean z5 = pgaVar2.W;
                    ws5 ws5Var7 = pgaVar2.y;
                    if (z5) {
                        ws5Var7.q(0.5f, 0.0f);
                        ws5Var = pgaVar2.y;
                        ws5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ws5Var7.q(0.0f, cn.M(34.0f));
                        ws5Var = pgaVar2.y;
                        ws5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ws5Var.x(14.0f);
                    ws5 ws5Var8 = pgaVar2.y;
                    ws5Var8.h = ws5.a(ws5Var8.getText(), pgaVar2.y.getTextPaint());
                    boolean z6 = pgaVar2.W;
                    ws5 ws5Var9 = pgaVar2.y;
                    eg2 eg2Var6 = pgaVar2.S;
                    if (z6) {
                        ngaVar.addView(ws5Var9, mgf.d((int) ((eg2Var6.getWidth() / cn.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((pgaVar2.S.getHeight() + pgaVar2.O) / cn.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        ngaVar.addView(ws5Var9, mgf.d((int) ((eg2Var6.getWidth() / cn.p) * 0.6f), 150.0f, 17, ((((pgaVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + pgaVar2.S.getBoundsLeft()) / cn.p) + 1.0f, ((-75.0f) - ((pgaVar2.S.getHeight() / cn.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    pgaVar2.y.y();
                }
                TextView textView = pgaVar2.H;
                if (textView != null) {
                    ngaVar.removeView(textView);
                    pgaVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                pgaVar2.H = textView2;
                textView2.setTextColor(-1);
                pgaVar2.H.setTypeface(cn.o());
                boolean o = l8c.I.o();
                TextView textView3 = pgaVar2.H;
                if (o) {
                    textView3.setBackground(l8c.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(l8c.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                pgaVar2.H.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(6.0f));
                anf.a(pgaVar2.H);
                TextView textView4 = pgaVar2.H;
                if (z2) {
                    i2 = 2131742962;
                } else {
                    i2 = 2131742959;
                }
                textView4.setText(xo6.M0(i2, null));
                pgaVar2.H.setOnClickListener(new lga(pgaVar2, (byte) 1));
                ngaVar.addView(pgaVar2.H, mgf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (ogaVar = pgaVar2.R) != null && ogaVar.getMessageObject() != null && pgaVar2.R.getMessageObject().k != null) {
                    pgaVar2.R.getMessageObject().k.media_unread = false;
                    pgaVar2.R.invalidate();
                }
                yx1 yx1Var32 = this.a;
                yx1Var32.showDialog(yx1Var32.Ha);
                return false;
            }
        }
        return false;
    }

    public final boolean g() {
        yx1 yx1Var = this.a;
        if (!uwc.D(yx1Var.f)) {
            TLRPC.Chat chat = yx1Var.e;
            if (chat != null) {
                if (hh2.T(chat) && !yx1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void g0(eg2 eg2Var) {
        fi7 messageObject = eg2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = xo6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = xo6.M0(2131746155, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            fi7.d(spannableStringBuilder, false);
            ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
            yx1 yx1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((xh7) arrayList.get(i)).l & 1) != 0) {
                        fi7 fi7Var = (fi7) currentMessagesGroup.d.get(i);
                        if (fi7Var != messageObject) {
                            int childCount = yx1Var.E0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = yx1Var.E0.getChildAt(i2);
                                if (childAt instanceof eg2) {
                                    eg2 eg2Var2 = (eg2) childAt;
                                    if (fi7Var.U(eg2Var2.getMessageObject())) {
                                        eg2Var = eg2Var2;
                                    }
                                }
                            }
                            messageObject = fi7Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            yx1Var.wc(messageObject, spannableStringBuilder, 1);
            eg2Var.Z3(1, false, true);
        }
    }

    @Override
    public final boolean g1(eg2 eg2Var, int i) {
        yx1 yx1Var = this.a;
        if (yx1Var.Fc != 0 && eg2Var.getMessageObject() != null && yx1Var.Fc == eg2Var.getMessageObject().i1() && yx1Var.Gc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void g2() {
        yx1 yx1Var = this.a;
        if (yx1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", yx1Var.p6);
            bundle.putInt("start_from", 10);
            yx1Var.presentFragment(new f07(bundle, yx1Var.t1.getSharedMediaPreloader()));
            return;
        }
        d61.b0(yx1Var).Q(2131624228, 36, cn.R2(xo6.H(',', "UnlockSimilarChannelsPremium", yx1Var.getMessagesController().r4.g2.f()), -1, 0, new qw1(this, (byte) 4), null)).j();
    }

    public final void h(defpackage.eg2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix1.h(eg2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void h1(eg2 eg2Var, boolean z) {
        e(eg2Var, z, false, false);
    }

    @Override
    public final n6c h2() {
        return this.a.C9;
    }

    public final void i(eg2 eg2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, eg2Var.getMessageObject(), null)) {
                eVar.presentFragment(new yx1(bundle));
            }
        }
    }

    @Override
    public final boolean i0(defpackage.eg2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix1.i0(eg2, boolean):boolean");
    }

    @Override
    public final void i2(eg2 eg2Var) {
        this.a.Sa(eg2Var);
    }

    @Override
    public final void j() {
        org.telegram.messenger.a.t();
        boolean z = g41.a;
        org.telegram.messenger.a.q();
        m31.u(this.a.getParentActivity(), g41.g);
    }

    @Override
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        yx1 yx1Var = this.a;
        if (!yx1Var.h8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (yx1Var.getParentActivity() != null) {
                if (yx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        i01 i01Var = new i01(1, (h8c) yx1Var.Ma, (Context) yx1Var.getParentActivity(), false);
                        i01Var.E();
                        i01Var.R = str;
                        i01Var.S = false;
                        i01Var.T = true;
                        CharSequence[] charSequenceArr = {xo6.M0(2131751690, null)};
                        jj jjVar = new jj(yx1Var, str, (byte) 3);
                        i01Var.O = charSequenceArr;
                        i01Var.N = jjVar;
                        yx1Var.showDialog(i01Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        yx1Var.va(null, tL_inlineButtonTypeUrl.url, true, eg2Var, eg2Var.getMessageObject());
                        try {
                            eg2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void j1(ci7 ci7Var) {
        StaticLayout staticLayout = ci7Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = ci7Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new zo2(ci7Var.O, charSequence, false), 0, spannableString.length(), 33);
            cn.g(spannableString);
            d61.b0(this.a).i(xo6.M0(2131751945, null)).j();
        }
    }

    @Override
    public final void k(eg2 eg2Var) {
        yx1 yx1Var = this.a;
        yx1Var.getNotificationCenter().k(j38.t3, Long.valueOf(yx1Var.p6), eg2Var);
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
    public final void l0(eg2 eg2Var, int i, int i2) {
        fi7 messageObject;
        TLRPC.TL_factCheck V0;
        String str;
        yx1 yx1Var = this.a;
        ws5 ws5Var = yx1Var.T1;
        if (ws5Var != null) {
            ws5Var.f(true);
        }
        if (yx1Var.getParentActivity() != null && (messageObject = eg2Var.getMessageObject()) != null && (V0 = messageObject.V0()) != null && V0.country != null) {
            try {
                str = new Locale("", V0.country).getDisplayCountry(xo6.D0().y);
            } catch (Exception e) {
                tk4.g(e, true);
                str = V0.country;
            }
            ws5 ws5Var2 = new ws5(yx1Var.getParentActivity(), 3);
            ws5Var2.r(true);
            ws5Var2.O = Layout.Alignment.ALIGN_NORMAL;
            ws5Var2.d = -1L;
            ws5Var2.a0 = true;
            ws5Var2.e = true;
            ws5Var2.s(12.0f);
            yx1Var.T1 = ws5Var2;
            ws5Var2.u0 = new dl1(this, ws5Var2, (byte) 23);
            ws5Var2.v(cn.W2(xo6.a0(null, null, 2131750771, str)));
            yx1Var.T1.l(yx1Var.P, null);
            yx1Var.q1.addView(yx1Var.T1, mgf.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            yx1Var.q1.post(new at1(this, eg2Var, i2, i, (byte) 2));
        }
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
                yx1 yx1Var = this.a;
                TLRPC.User user2 = yx1Var.f;
                if (user2 != null && user2.id == j && yx1Var.k4 == 0 && yx1Var.t1 != null) {
                    i3 = ((e) yx1Var).currentAccount;
                    if (nu0.m0(i3, user.id) != null) {
                        yx1Var.t1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) yx1Var).currentAccount;
                    nu0 m0 = nu0.m0(i, user.id);
                    if (m0 != null) {
                        yx1Var.presentFragment(m0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = yx1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = yx1Var.getParentActivity();
                i2 = ((e) yx1Var).classGuid;
                cn.k3(parentActivity, i2);
                yx1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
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
        pu1 pu1Var;
        ou1 ou1Var;
        if (!g()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(hh2.K(chat, false));
        yx1 yx1Var = this.a;
        if (!isEmpty && yx1Var.e != null && (((pu1Var = yx1Var.h1) == null || pu1Var.getVisibility() != 0) && ((ou1Var = yx1Var.X) == null || ou1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = yx1Var.e;
        if (chat2 != null && ((yx1Var.w4 == 0 || yx1Var.B4) && (!hh2.T(chat2) || yx1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = yx1Var.e;
        if (chat3 != null && chat3.id == chat.id && !yx1Var.q8()) {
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
        TLRPC.ChatFull O0 = yx1Var.getMessagesController().O0(chat.id);
        if (O0 == null) {
            i5 = ((e) yx1Var).classGuid;
            xz5 m = xz5.m(hwc.w0, 0, chat);
            xz5 m2 = xz5.m(hwc.w0, 1, chat);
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
            se0Var = new se0(m, m2, null, str, null, null, bitmapDrawable, chat, ye0VarArr, new ue0(i5, j38.V, chat));
        } else {
            se0Var = se0.a(chat, O0, ye0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (vq4.h(se0Var)) {
            vq4.q().G((ViewGroup) yx1Var.fragmentView, yx1Var.Ma, se0Var, new eg(this, chat, eg2Var, (byte) 16));
            return true;
        }
        g76 K = g76.K(yx1Var, eg2Var);
        K.b(2131232281, xo6.M0(2131747348, str2), new tw1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232103;
            i10 = 2131747373;
        } else {
            i9 = 2131232128;
            i10 = 2131747361;
        }
        K.l(i9, xo6.M0(i10, str2), new jr1(this, eg2Var, chat, (byte) 5), i6);
        K.l(2131232237, xo6.M0(2131748245, str2), new tw1(this, chat, (byte) 2), i7);
        K.l(2131232369, xo6.M0(2131753712, str2), new tw1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -cn.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void n0(defpackage.eg2 r25, float r26, float r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix1.n0(eg2, float, float, boolean):void");
    }

    @Override
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        h8c h8cVar;
        h8c h8cVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fi7 messageObject = eg2Var.getMessageObject();
        TLRPC.MessageMedia q1 = fi7.q1(messageObject);
        if (messageMedia != null && messageObject != null && (q1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                r1(eg2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            yx1 yx1Var = this.a;
            if (geoPoint != null) {
                if (cn.L1(yx1Var)) {
                    eq6 eq6Var = new eq6(3);
                    h8cVar2 = ((e) yx1Var).resourceProvider;
                    eq6Var.setResourceProvider(h8cVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = yx1Var.getMessagesController().B1(yx1Var.a());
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
                    eq6Var.Y0 = false;
                    eq6Var.O0(new fi7(hwc.w0, tL_message, false, false));
                    yx1Var.presentFragment(eq6Var);
                }
            } else if (fi7.X2(messageMedia.document)) {
                p13.e().m(yx1Var.getParentActivity());
                p13.e().l(new gx1(this, tL_messageMediaPoll, pollAnswer, eg2Var));
                p13 e = p13.e();
                TLRPC.Document document4 = messageMedia.document;
                if (fi7.R2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                fi7 messageObject2 = eg2Var.getMessageObject();
                h8cVar = ((e) yx1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, h8cVar, 200);
            } else if (fi7.V3(messageMedia.document)) {
                fi7 fi7Var = MediaController.x().y0;
                if (MediaController.x().H(messageObject) && fi7Var != null) {
                    boolean z3 = fi7Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.x().G()) {
                            MediaController.x().Q(fi7Var);
                            return;
                        } else {
                            MediaController.x().P(fi7Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message U5 = yx1.U5(message);
                U5.media = messageMedia;
                U5.attachPath = jy8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) yx1Var).currentAccount;
                fi7 fi7Var2 = new fi7(i8, U5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                fi7Var2.m0 = z;
                arrayList.add(fi7Var2);
                if (MediaController.x().H(messageObject)) {
                    MediaController.x().l(false, true, false, false);
                }
                MediaController.x().m0(arrayList, fi7Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !fi7.W4(document5)) {
                    i6 = ((e) yx1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    sl4 sl4Var = new sl4(i6, messageObject, document6, jy8.c(i, messageObject.k));
                    if (sl4Var.g) {
                        ok4.I(i6).g(document6);
                        sl4Var.a();
                        eg2Var.W();
                        return;
                    } else if (!sl4Var.f) {
                        ok4.I(i6).a0(document6, messageObject, 2, 0);
                        sl4Var.a();
                        eg2Var.W();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message U52 = yx1.U5(message2);
                        U52.media = messageMedia;
                        U52.attachPath = jy8.c(i, message2);
                        i7 = ((e) yx1Var).currentAccount;
                        fi7 fi7Var3 = new fi7(i7, U52, false, true);
                        if (fi7.y(messageMedia.document)) {
                            PhotoViewer.r0().U1(null, yx1Var, yx1Var.Ma);
                            PhotoViewer r0 = PhotoViewer.r0();
                            if (fi7Var3.D != 0) {
                                j = yx1Var.p6;
                                j2 = yx1Var.h7;
                                j3 = yx1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            r0.m1(fi7Var3, yx1Var, j, j2, j3, yx1Var.ob);
                            return;
                        }
                        try {
                            cn.v2(fi7Var3, yx1Var.getParentActivity(), yx1Var.Ma, false);
                            return;
                        } catch (Exception e2) {
                            tk4.g(e2, true);
                            yx1Var.L4(fi7Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || fi7.W4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message U53 = yx1.U5(message3);
                    U53.media = messageMedia3;
                    U53.attachPath = jy8.c(-2, message3);
                    i5 = ((e) yx1Var).currentAccount;
                    arrayList3.add(new fi7(i5, U53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || fi7.W4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message U54 = yx1.U5(message3);
                    U54.media = messageMedia2;
                    U54.attachPath = jy8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    U54.message = pollResults2.solution;
                    U54.entities = pollResults2.solution_entities;
                    i4 = ((e) yx1Var).currentAccount;
                    arrayList3.add(new fi7(i4, U54, false, true));
                    arrayList2.add(-3);
                }
                aec.b(tL_messageMediaPoll.poll, yx1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || fi7.W4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message U55 = yx1.U5(message3);
                        U55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        U55.message = tL_textWithEntities2.text;
                        U55.entities = tL_textWithEntities2.entities;
                        U55.attachPath = jy8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) yx1Var).currentAccount;
                        arrayList3.add(new fi7(i3, U55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.r0().U1(null, yx1Var, yx1Var.Ma);
                    PhotoViewer.r0().o1(arrayList3, i10, yx1Var.a(), 0L, 0L, yx1Var.pb);
                }
            }
        }
    }

    @Override
    public final void o0() {
        eg2 eg2Var;
        fi7 messageObject;
        ho l;
        yx1 yx1Var = this.a;
        if (!yx1Var.E3 && !yxa.u0 && yx1Var.E0 != null && yx1Var.getParentActivity() != null && yx1Var.fragmentView != null) {
            ws5 ws5Var = yx1Var.M2;
            if (ws5Var != null) {
                if (ws5Var.c0) {
                    return;
                }
            } else {
                int indexOfChild = yx1Var.q1.indexOfChild(yx1Var.Y);
                if (indexOfChild != -1) {
                    ws5 D4 = yx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yx1Var.M2 = D4;
                    D4.d = 10000L;
                    D4.n(yx1Var.getParentActivity().getResources().getDrawable(2131232827).mutate());
                    yx1Var.M2.v(xo6.M0(2131753716, null));
                } else {
                    return;
                }
            }
            int childCount = yx1Var.E0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = yx1Var.E0.getChildAt(i);
                if ((childAt instanceof eg2) && (messageObject = (eg2Var = (eg2) childAt).getMessageObject()) != null && fi7.X4(messageObject.k) && (l = eg2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !yx1Var.M2.c0) {
                    ImageReceiver photoImage = eg2Var.getPhotoImage();
                    float C7 = yx1Var.C7(eg2Var, photoImage.P0);
                    float f = photoImage.R0;
                    View view = (View) eg2Var.getParent();
                    float C72 = yx1Var.C7(eg2Var, -eg2Var.getTop());
                    if (C7 <= cn.M(80.0f)) {
                        continue;
                    } else if ((C7 + f) - C72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        yx1Var.oc = eg2Var;
                        ws5 ws5Var2 = yx1Var.M2;
                        ws5Var2.u0 = new hq1(yx1Var, (byte) 11);
                        ws5Var2.z(yx1Var.B7(eg2Var, eg2Var.getNoSoundIconCenterX()), C7, true);
                        yxa.E(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void o1(eg2 eg2Var, int i) {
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
        fi7 messageObject = eg2Var.getMessageObject();
        boolean z2 = false;
        bx1 bx1Var = null;
        bx1 bx1Var2 = null;
        File file = null;
        bx1 bx1Var3 = null;
        bx1 bx1Var4 = null;
        if (i == 19) {
            l31 l31Var = this.a.Jc;
            if (l31Var != null) {
                l31Var.a(true);
            }
            yx1 yx1Var = this.a;
            if (eg2Var.getMessageObject() != null) {
                bx1Var2 = new bx1(this, eg2Var, (byte) 2);
            }
            yx1Var.Jc = bx1Var2;
            yx1 yx1Var2 = this.a;
            final l31 l31Var2 = yx1Var2.Jc;
            final Activity parentActivity = yx1Var2.getParentActivity();
            final h8c resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            l31Var2.d();
            l31Var2.b = new tp0(atomicBoolean, (byte) 0);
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
            final String b = xp0.b(messageObject);
            TLRPC.Chat N0 = pq7.v1(hwc.w0).N0(Long.valueOf(-messageObject.d1()));
            if (N0 != null && hh2.V(N0)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            nq0.e(messageObject, new kyc(atomicBoolean, l31Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final l31 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final h8c g;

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
                        h8c h8cVar = this.g;
                        if (z3) {
                            xp0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, h8cVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            xp0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, h8cVar);
                        }
                    }
                }
            }, new np0(atomicBoolean, l31Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = g41.a;
            org.telegram.messenger.a.q();
            m31.u(this.a.getParentActivity(), g41.g);
        } else if (i == 84) {
            this.a.Ra(eg2Var);
        } else if (i == 80) {
            yx1 yx1Var3 = this.a;
            ro roVar = wz8.K1;
            if (yx1Var3.getParentActivity() != null) {
                yx1Var3.showDialog(new wz8(yx1Var3.getContext(), yx1Var3.getCurrentAccount(), messageObject, yx1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                y22 y22Var = this.a.g4;
                if (y22Var != null) {
                    String str = webPage2.url;
                    dj4 dj4Var = y22Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(dj4Var.a) || uptimeMillis - dj4Var.b >= 1000) {
                        dj4Var.a = str;
                        dj4Var.b = uptimeMillis;
                        y22Var.a(messageObject, "open_iv", null, null, false);
                    }
                }
                LaunchActivity launchActivity = LaunchActivity.O1;
                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.O1.P().k(messageObject) == null) {
                    this.a.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = pq7.v1(i5).a2(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            yx1 yx1Var4 = this.a;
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
                yx1Var4.presentFragment(new ProfileActivity(bundle, null));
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
                yx1Var4.showDialog(new mo8(yx1Var4, null, user2, null, file, ao8.i(str2, false), str4, str5, yx1Var4.Ma));
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new yx1(yz6.i(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = pq7.v1(i4).a2(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    M0 = messageObject.a2.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = xyb.j(new StringBuilder("+"), user.phone, ao8.g());
                } else {
                    String str6 = fi7.r1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = ao8.g().f(str6);
                    } else {
                        M0 = xo6.M0(2131747394, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new bz2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.C4()) {
                this.a.fa(messageObject, false, false);
                if (messageObject.T0 != null) {
                    l31 l31Var3 = this.a.Jc;
                    if (l31Var3 != null) {
                        l31Var3.a(true);
                    }
                    yx1 yx1Var5 = this.a;
                    if (eg2Var.getMessageObject() != null) {
                        bx1Var3 = new bx1(this, eg2Var, (byte) 4);
                    }
                    yx1Var5.Jc = bx1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    yx1 yx1Var6 = this.a;
                    m31.t(parentActivity2, parse, true, false, false, yx1Var6.Jc, null, false, yx1Var6.getMessagesController().r4.P2.f, false, false);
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
                            storyItem.dialogId = km3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.i1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, cqb.a(this.a.E0));
                            return;
                        }
                    }
                }
                if (!this.a.Aa(webPage3.url, eg2Var, null, messageObject.i1(), 2)) {
                    l31 l31Var4 = this.a.Jc;
                    if (l31Var4 != null) {
                        l31Var4.a(true);
                    }
                    yx1 yx1Var7 = this.a;
                    if (eg2Var.getMessageObject() != null) {
                        bx1Var4 = new bx1(this, eg2Var, (byte) 5);
                    }
                    yx1Var7.Jc = bx1Var4;
                    m31.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Jc, null, false, true, false, false);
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
                l31 l31Var5 = this.a.Jc;
                if (l31Var5 != null) {
                    l31Var5.a(true);
                }
                yx1 yx1Var8 = this.a;
                if (eg2Var.getMessageObject() != null) {
                    bx1Var = new bx1(this, eg2Var, (byte) 3);
                }
                yx1Var8.Jc = bx1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (x57.e0(i2).r0(group) == null) {
                        this.a.Jc.d();
                        TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.Jc.b = new cf(this, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_getStickerSet, new vb1((byte) 1, this, z2)), (byte) 22);
                        return;
                    }
                }
                m31.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.Jc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final boolean p0(defpackage.eg2 r41, org.telegram.tgnet.TLRPC.PollAnswer r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix1.p0(eg2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
        e(eg2Var, z, false, z2);
    }

    @Override
    public final void q() {
        this.a.Pc();
    }

    @Override
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            yx1 yx1Var = this.a;
            n24.E0(yx1Var, fi7Var, yx1Var.ob, str2, str3, str4, str, i, i2, -1, yx1Var.c8());
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override
    public final void r0(eg2 eg2Var, long j) {
        Bundle i = yz6.i(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(i, eVar, eg2Var.getMessageObject(), null)) {
            eVar.presentFragment(new yx1(i));
        }
    }

    @Override
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        ex1 ex1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && m31.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        yx1 yx1Var = this.a;
        y22 y22Var = yx1Var.g4;
        if (y22Var != null) {
            y22Var.b(eg2Var.getMessageObject(), str);
        }
        l31 l31Var = yx1Var.Jc;
        if (l31Var != null) {
            l31Var.a(true);
        }
        if (eg2Var.getMessageObject() == null) {
            ex1Var = null;
        } else {
            ex1Var = new ex1(this, eg2Var);
        }
        yx1Var.Jc = ex1Var;
        if (!z2 && !m31.g(parse, false, null)) {
            el.o0(yx1Var, str, true, true, true, !z2, yx1Var.Jc, webPage, yx1Var.Ma);
        } else {
            m31.t(yx1Var.getParentActivity(), parse, true, true, false, yx1Var.Jc, null, false, true, false, false);
        }
    }

    @Override
    public final String s(long j) {
        TLRPC.Peer peer;
        String C0;
        yx1 yx1Var = this.a;
        if (!uwc.w(yx1Var.f)) {
            TLRPC.Chat chat = yx1Var.e;
            if (chat != null && !hh2.V(chat) && (C0 = yx1Var.getMessagesController().C0(yx1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = yx1Var.v4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return xo6.M0(2131743468, null);
            }
        }
        return null;
    }

    @Override
    public final boolean s0(eg2 eg2Var) {
        int i;
        fi7 messageObject;
        TLRPC.Message message;
        if (eg2Var != null) {
            yx1 yx1Var = this.a;
            if (yx1Var.getParentActivity() != null) {
                i = ((e) yx1Var).currentAccount;
                if (pq7.v1(i).I4() && (messageObject = eg2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.M2 || message.translatedRichMessage == null) {
                        return messageObject.u(yx1Var.e);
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
    public final void s1(eg2 eg2Var) {
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final int t0() {
        yx1 yx1Var = this.a;
        vt1 vt1Var = yx1Var.E0;
        if (vt1Var == null) {
            return 0;
        }
        return (vt1Var.getMeasuredHeight() - yx1Var.E0.getPaddingBottom()) - ((int) yx1Var.X9);
    }

    @Override
    public final boolean t1() {
        yx1 yx1Var = this.a;
        if (yx1Var.q1.getKeyboardHeight() + yx1Var.Wa >= cn.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        fi7 messageObject = eg2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = ht0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            yx1 yx1Var = this.a;
            if (b == 1) {
                long n = km3.n(message.from_id);
                ww1 ww1Var = new ww1(this, message, (byte) 0);
                Pattern pattern = el.a;
                Activity parentActivity = yx1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = xo6.M0(2131743833, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = cn.W2(xo6.a0(null, null, 2131743832, pq7.v1(hwc.w0).D1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                n9c.X(editText, l8c.A6, null);
                editText.setHint(xo6.M0(2131743831, null));
                n9c.D(editText, l8c.B6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(l8c.R(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new vk(parentActivity)});
                if (xo6.a0) {
                    i3 = cn.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = cn.M(8.0f);
                if (xo6.a0) {
                    M = 0;
                } else {
                    M = cn.M(24.0f);
                }
                editText.setPadding(i3, M2, M, cn.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(xo6.M0(2131751527, null), new n(ww1Var, editText, (byte) 4));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                efVar.R = new sg(editText, (byte) 0);
                frameLayout.addView(editText, mgf.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                cn.h3(new b1(editText, (byte) 15), 100L);
                yx1Var.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) yx1Var).currentAccount;
                    boolean A = hh2.A(i, yx1Var.e, 24);
                    if (A) {
                        i2 = ((e) yx1Var).currentAccount;
                        hh2.A(i2, yx1Var.e, 5);
                    }
                    gi giVar = new gi(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    yx1Var.y5(giVar, jl.m(starsAmount), !A);
                }
            } else if (b == 3) {
                yx1Var.e6(eg2Var, true, false, eg2Var.getLastTouchX(), eg2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                yx1Var.k2.k(messageObject.f2(), true);
            }
        }
    }

    @Override
    public final void v(eg2 eg2Var, float f, float f2) {
        yx1 yx1Var = this.a;
        yx1Var.e6(eg2Var, false, false, f, f2, true, false, false);
        yx1Var.E0.getClass();
        yx1Var.Rc(RecyclerView.U(eg2Var));
    }

    @Override
    public final boolean x0(long j) {
        TLRPC.ChatFull O0;
        yx1 yx1Var = this.a;
        TLRPC.Chat chat = yx1Var.e;
        if (chat == null || hh2.V(chat)) {
            return false;
        }
        pq7 messagesController = yx1Var.getMessagesController();
        long j2 = yx1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && N0 != null && N0.creator) {
            return true;
        }
        mv6 mv6Var = (mv6) messagesController.v1.f(j2);
        if (mv6Var == null && (O0 = messagesController.O0(j2)) != null && O0.participants != null) {
            for (int i = 0; i < O0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = O0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) mv6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void x1() {
        h8c h8cVar;
        yx1 yx1Var = this.a;
        if (yx1Var.q1 != null && yx1Var.getParentActivity() != null) {
            Context context = yx1Var.q1.getContext();
            h8cVar = ((e) yx1Var).resourceProvider;
            iq5.V0(context, yx1Var, h8cVar, null);
        }
    }

    @Override
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        fq7 fq7Var;
        Integer num;
        xz5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        yx1 yx1Var = this.a;
        if (isEmpty) {
            i = ((e) yx1Var).currentAccount;
            n29 n29Var = new n29(yx1Var, i, user, null, null, yx1Var.Ma);
            eg2Var.getLocationOnScreen(new int[2]);
            n29Var.p2 = eg2Var.getNameStatusX();
            n29Var.q2 = eg2Var.getNameStatusY();
            n29Var.t2 = eg2Var.getScaleX();
            n29Var.r2 = eg2Var.getLeft();
            n29Var.s2 = eg2Var.getTop();
            n29Var.u2 = eg2Var;
            int f = uwc.f(user);
            if (f >= 7) {
                i2 = ((e) yx1Var).currentAccount;
                gq7 gq7Var = pq7.v1(i2).K3;
                if (gq7Var != null) {
                    fq7Var = gq7Var.d(f);
                } else {
                    fq7Var = null;
                }
                if (fq7Var != null) {
                    num = Integer.valueOf(fq7Var.f());
                } else {
                    num = null;
                }
                n29Var.o2 = num;
            } else {
                n29Var.o2 = Integer.valueOf(yx1Var.getThemedColor(l8c.l8[f]));
            }
            pn pnVar = eg2Var.Pa;
            if (pnVar != null && (pnVar.f[0] instanceof rn)) {
                n29Var.t2 *= 0.95f;
                if (document != null) {
                    yg0 yg0Var = new yg0(yx1Var.getParentActivity());
                    q0c d = hw3.d(document.thumbs, l8c.g6, 0.2f, false);
                    TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = xz5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && fi7.U2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = xz5.b(document);
                        str2 = "160_160";
                    }
                    xz5 xz5Var = b;
                    String str3 = str2;
                    yg0Var.setLayerNum(7);
                    yg0Var.setRoundRadius(cn.M(4.0f));
                    yg0Var.k(xz5Var, str3, xz5.c(y, document), "140_140", d, document);
                    if (fi7.N4(document)) {
                        Integer num2 = n29Var.o2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = yx1Var.getThemedColor(l8c.p6);
                        }
                        yg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        n29Var.w2 = fi7.m1(document);
                    } else {
                        n29Var.w2 = fi7.m1(document);
                    }
                    n29Var.v2 = yg0Var;
                    n29Var.y2 = true;
                }
            }
            yx1Var.showDialog(n29Var);
            return;
        }
        m31.u(yx1Var.getParentActivity(), "https://" + yx1Var.getMessagesController().S2 + "/nft/" + str);
    }

    @Override
    public final boolean y1(co coVar) {
        TLRPC.InputStickerSet m1;
        int i;
        yx1 yx1Var = this.a;
        if (!yx1Var.getMessagesController().R3() && coVar != null && !coVar.standard) {
            long documentId = coVar.getDocumentId();
            TLRPC.Document document = coVar.document;
            if (document == null) {
                i = ((e) yx1Var).currentAccount;
                document = rn.e(i, documentId);
            }
            if (document != null && (m1 = fi7.m1(document)) != null) {
                x57.e0(hwc.w0).o0(m1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(m1);
                o54 o54Var = new o54(yx1Var, yx1Var.getParentActivity(), yx1Var.Ma, arrayList);
                g54 g54Var = o54Var.o1;
                g54Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(g54Var);
                g54Var.r = imageReceiver;
                if (g54Var.d) {
                    imageReceiver.H();
                }
                g54Var.s = true;
                g54Var.w.f(true, 1.0f);
                g54Var.r.Y(xz5.b(document), "140_140", xz5.c(ok4.y(document.thumbs, 90, false, null, false), document), "140_140", hw3.d(document.thumbs, l8c.g6, 0.2f, true), 0L, null, null, 0);
                g54Var.r.l0(7);
                ImageReceiver imageReceiver2 = g54Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = g54Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.o0(g54Var);
                boolean c8 = yx1Var.c8();
                o54Var.j0 = c8;
                o54Var.h = c8;
                yx1Var.showDialog(o54Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void z(eg2 eg2Var) {
        fi7 messageObject;
        if (eg2Var != null && (messageObject = eg2Var.getMessageObject()) != null && messageObject.k != null) {
            int i1 = messageObject.i1();
            yx1 yx1Var = this.a;
            if (yx1Var.Fc != i1 || yx1Var.Gc != 7) {
                TLRPC.InputPeer m1 = yx1Var.getMessagesController().m1(fi7.E0(messageObject.k));
                TLMethod_messages_getRichMessage tLMethod_messages_getRichMessage = new TLMethod_messages_getRichMessage();
                tLMethod_messages_getRichMessage.peer = m1;
                tLMethod_messages_getRichMessage.id = i1;
                l31 l31Var = yx1Var.Jc;
                if (l31Var != null) {
                    l31Var.a(true);
                    yx1Var.Jc = null;
                }
                dt1 dt1Var = new dt1(yx1Var, i1, eg2Var, (byte) 2);
                dt1Var.b = new dl1(yx1Var, r3, (byte) 14);
                yx1Var.Jc = dt1Var;
                dt1Var.d();
                int[] iArr = {yx1Var.getConnectionsManager().sendRequestTyped(tLMethod_messages_getRichMessage, new oc((byte) 0), new qp1(yx1Var, dt1Var, iArr, eg2Var, messageObject, (byte) 2))};
            }
        }
    }
}
