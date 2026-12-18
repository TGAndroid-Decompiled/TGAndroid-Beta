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
public final class jw1 implements ve2 {
    public final zw1 a;

    public jw1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override
    public final boolean A(defpackage.bf2 r39, org.telegram.tgnet.TLRPC.TodoItem r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.A(bf2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void B0(bf2 bf2Var, boolean z) {
        e(bf2Var, z, true, false);
    }

    @Override
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (bf2Var != null && document != null) {
            zw1 zw1Var = this.a;
            if (zw1Var.getParentLayout() != null && U1(bf2Var)) {
                boolean O3 = ug7.O3(document);
                bf2Var.setScrimBlockBounds(rectF);
                y56 K = y56.K(zw1Var, bf2Var);
                if (O3) {
                    i = 2131745515;
                } else {
                    i = 2131745535;
                }
                K.b(2131232128, on6.M0(i, null), new hq1(this, bf2Var, document, (byte) 3), false);
                K.p = new uv1(bf2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void D0(defpackage.bf2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.D0(bf2):void");
    }

    @Override
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
        aw5 aw5Var;
        int i;
        long j;
        int i2;
        aw5 aw5Var2;
        zw1 zw1Var = this.a;
        if (zw1Var.getParentActivity() != null && tLObject != null) {
            aw5Var = ((e) zw1Var).parentLayout;
            if (aw5Var != null) {
                aw5Var2 = ((e) zw1Var).parentLayout;
                if (((ActionBarLayout) aw5Var2).v()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232597, 2, zw1Var.getResourceProvider(), zw1Var.getParentActivity());
                m7c.h(j6c.A8, zw1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                c8 c8Var = new c8(zw1Var.getParentActivity(), false, false);
                c8Var.k(on6.M0(2131747417, null), 2131232102, null);
                c8Var.setMinimumWidth(160);
                c8Var.setOnClickListener(new o91(this, (byte) 10));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(zw1Var.getParentActivity(), false, false);
                c8Var2.k(on6.M0(2131746268, null), 2131232058, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new b0(this, (TLRPC.Chat) tLObject, bf2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                zw1 zw1Var2 = new zw1(bundle);
                zw1Var2.pa = true;
                zw1Var.presentFragmentAsPreviewWithMenu(zw1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                zw1Var.v5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (dg2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) zw1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) zw1Var).currentAccount;
                th4 th4Var = new th4(j2, j, 0, "open_channel", null, "channel_rec", null, qh4.g(i2), Utilities.b.nextLong());
                String i3 = qh4.i(i);
                if (i3 != null) {
                    qh4.e.postRunnable(new kh4(i3, th4Var, (byte) 0));
                }
            }
            zw1Var.presentFragment(new zw1(bundle));
        }
    }

    @Override
    public final void E(bf2 bf2Var) {
        ug7 messageObject = bf2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.n6(true);
        zw1 zw1Var = this.a;
        zw1Var.getMessagesStorage().c2(ug7.B0(messageObject.k), messageObject.k);
        zw1Var.getMessagesController().o4.h(messageObject, true, false);
        e(bf2Var, true, false, true);
    }

    @Override
    public final void E1(bf2 bf2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = bf2Var.getCurrentUser();
        zw1 zw1Var = this.a;
        if (cm.F1(zw1Var.getParentActivity()) && (chat = zw1Var.e) != null && currentUser != null && !dg2.V(chat)) {
            ep7 messagesController = zw1Var.getMessagesController();
            long j = zw1Var.e.id;
            long j2 = currentUser.id;
            cu6 cu6Var = (cu6) messagesController.v1.f(j);
            if (cu6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) cu6Var.f(j2);
            d(bf2Var, chatParticipant);
        }
    }

    @Override
    public final void G1(bf2 bf2Var) {
        ug7 messageObject = bf2Var.getMessageObject();
        zw1 zw1Var = this.a;
        zw1Var.y5 = messageObject;
        zw1Var.G7();
    }

    @Override
    public final void H(defpackage.bf2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.H(bf2, int, float, float, boolean):void");
    }

    @Override
    public final boolean H0(bf2 bf2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean q3 = ug7.q3(bf2Var.getMessageObject().k);
        zw1 zw1Var = this.a;
        if (q3) {
            TLRPC.Message message = bf2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = gl3.n(peer2);
            d51 b0 = d51.b0(zw1Var);
            i2 = ((e) zw1Var).currentAccount;
            b0.Q(2131624132, 36, cm.V2(on6.a0(null, null, 2131743607, gl3.k(i2, n)))).k(true);
            return false;
        } else if (!bf2Var.getMessageObject().q()) {
            TLRPC.Message message2 = bf2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = gl3.n(peer);
            d51 b02 = d51.b0(zw1Var);
            i = ((e) zw1Var).currentAccount;
            b02.Q(2131624132, 36, cm.V2(on6.a0(null, null, 2131743608, gl3.k(i, n2)))).k(true);
            return false;
        } else if (!zw1Var.getUserConfig().p()) {
            d51.b0(zw1Var).Q(2131624227, 36, cm.Q2(on6.M0(2131743584, null), -1, 2, new sv1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = dg2.M(zw1Var.e, zw1Var.v8, true);
            final noa sendMessagesHelper = zw1Var.getSendMessagesHelper();
            final ug7 messageObject = bf2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(ug7.B0(messageObject.k)), Integer.valueOf(messageObject.f1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
            tL_messages_toggleTodoCompleted.msg_id = messageObject.f1();
            tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(ug7.B0(messageObject.k));
            if (z) {
                tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    noa noaVar = noa.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final sr7 messagesStorage = noaVar.getMessagesStorage();
                        ug7 ug7Var = messageObject;
                        final long B0 = ug7.B0(ug7Var.k);
                        final int f1 = ug7Var.f1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        iu3 iu3Var = messagesStorage.a;
                        final long j = M;
                        iu3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.yq7.run():void");
                            }
                        });
                        noaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    }
                    cm.f3(new wc4(noaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final qt8 H1() {
        return this.a.cb;
    }

    @Override
    public final boolean I() {
        SparseArray[] sparseArrayArr = this.a.r6;
        if (sparseArrayArr[1].size() + sparseArrayArr[0].size() <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        zw1 zw1Var = this.a;
        if (!zw1Var.e8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (zw1Var.getParentActivity() != null) {
                if (zw1Var.g1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    ot1 ot1Var = zw1Var.d0;
                    ug7 messageObject = bf2Var.getMessageObject();
                    ug7 messageObject2 = bf2Var.getMessageObject();
                    es1 es1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    k21 k21Var = zw1Var.Fc;
                    if (k21Var != null) {
                        k21Var.a(true);
                        zw1Var.Fc = null;
                    }
                    if (str != null && bf2Var.getMessageObject() != null) {
                        es1Var = new es1(zw1Var, bf2Var.getMessageObject().f1(), str, bf2Var, (byte) 1);
                        zw1Var.Fc = es1Var;
                    } else {
                        zw1Var.Fc = null;
                    }
                    ot1Var.u0(keyboardButtonProto, messageObject, messageObject2, es1Var);
                }
            }
        }
    }

    @Override
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
        b22 b22Var;
        String str;
        zw1 zw1Var = this.a;
        if (!z && (b22Var = zw1Var.f4) != null) {
            ug7 messageObject = bf2Var.getMessageObject();
            if (characterStyle instanceof grc) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof hw4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            b22Var.b(messageObject, str);
        }
        zw1Var.s6(characterStyle, z, bf2Var.getMessageObject(), bf2Var);
    }

    @Override
    public final void J1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new xn2(str2, str, false), 0, spannableString.length(), 33);
        cm.g(spannableString);
        d51.b0(this.a).i(on6.M0(2131751981, null)).j();
    }

    @Override
    public final boolean K() {
        zw1 zw1Var = this.a;
        if (!muc.B(zw1Var.f) && !muc.D(zw1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean K1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.K1(long):boolean");
    }

    @Override
    public final void L0(bf2 bf2Var) {
        int i;
        int i2;
        at1 at1Var;
        ug7 primaryMessageObject = bf2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.g3 = !primaryMessageObject.g3;
            primaryMessageObject.M1 = true;
            zw1 zw1Var = this.a;
            xs1 xs1Var = zw1Var.D0;
            if (xs1Var != null && (at1Var = zw1Var.F0) != null && at1Var.y < 0) {
                for (int childCount = xs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = zw1Var.D0.getChildAt(childCount);
                    zw1Var.D0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && bie.d(childAt)) {
                        i2 = zw1Var.n7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            zw1Var.hd(primaryMessageObject, false);
            pr5 pr5Var = zw1Var.S1;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            if (i >= 0 && bf2Var.getCurrentMessagesGroup() == null) {
                zw1Var.F0.g1(i, i2);
            }
        }
    }

    @Override
    public final void M0(bf2 bf2Var, float f, float f2) {
        this.a.e6(bf2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void M1(bf2 bf2Var) {
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.f6();
            messageObject.M1 = true;
            bf2Var.J1();
            bf2Var.requestLayout();
            this.a.G0.M(messageObject, false, false);
        }
    }

    @Override
    public final boolean O1(ug7 ug7Var) {
        return !this.a.s.containsKey(ug7Var);
    }

    @Override
    public final int P() {
        return this.a.j4;
    }

    @Override
    public final String P0(bf2 bf2Var) {
        zw1 zw1Var;
        int i;
        if (bf2Var.getMessageObject() != null && (i = (zw1Var = this.a).Bc) != 0 && i == bf2Var.getMessageObject().f1() && zw1Var.Cc == 3) {
            return zw1Var.Ec;
        }
        return null;
    }

    @Override
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        ug7 messageObject;
        if (chat == null) {
            return;
        }
        zw1 zw1Var = this.a;
        aVar = ((e) zw1Var).actionBar;
        if (!aVar.B() && !zw1Var.f8()) {
            if (!z && chat.signature_profiles && (messageObject = bf2Var.getMessageObject()) != null && ug7.B0(messageObject.k) != 1271266957) {
                zw1Var.Ia(gl3.n(messageObject.k.from_id));
                return;
            } else {
                g(bf2Var, chat, i, z);
                return;
            }
        }
        zw1Var.Va(bf2Var, f, f2, true);
    }

    @Override
    public final void Q(bf2 bf2Var) {
        ug7 primaryMessageObject = bf2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.hd(primaryMessageObject, false);
    }

    @Override
    public final void Q0(bf2 bf2Var) {
        float f;
        if (bf2Var.getMessageObject().D3()) {
            S0();
            return;
        }
        zw1 zw1Var = this.a;
        if (!zw1Var.D3 && zw1Var.D0 != null && zw1Var.getParentActivity() != null && zw1Var.fragmentView != null) {
            if (zw1Var.M2 == null) {
                int indexOfChild = zw1Var.p1.indexOfChild(zw1Var.X);
                if (indexOfChild != -1) {
                    pr5 D4 = zw1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    zw1Var.M2 = D4;
                    D4.v(on6.M0(2131749014, null));
                } else {
                    return;
                }
            }
            ug7 messageObject = bf2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = bf2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (bf2Var.getMeasuredHeight() - Math.max(0, bf2Var.getBottom() - ((View) bf2Var.getParent()).getMeasuredHeight())) - cm.M(50.0f);
                } else {
                    float M = cm.M(22.0f);
                    if (!messageObject.T3() && bf2Var.E9 && bf2Var.p9 != null) {
                        f = cm.M(20.0f) + M;
                    } else {
                        f = M;
                    }
                }
                if (zw1Var.A7(bf2Var, f) > cm.M(80.0f)) {
                    zw1Var.M2.y(zw1Var.z7(bf2Var, bf2Var.getForwardNameCenterX()), zw1Var.A7(bf2Var, f) - cm.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        zw1 zw1Var = this.a;
        zw1Var.getSendMessagesHelper().m0(true, bf2Var.getMessageObject(), keyboardInlineButton, null, null, zw1Var);
    }

    @Override
    public final int R(bf2 bf2Var) {
        lw8 lw8Var;
        zw1 zw1Var = this.a;
        if (zw1Var.Id.f && (lw8Var = zw1Var.Rd) != null && lw8Var.n == bf2Var && lw8Var.a.getWidth() > 0) {
            return zw1Var.Rd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        ug7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (bf2Var != null && pageBlock != null) {
            zw1 zw1Var = this.a;
            if (zw1Var.getParentActivity() != null && (messageObject = bf2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    yz9 yz9Var = (yz9) arrayList2.get(i);
                    if (yz9Var instanceof l0a) {
                        arrayList.add(((l0a) yz9Var).w0);
                    } else if (yz9Var instanceof y0a) {
                        arrayList.add(((y0a) yz9Var).w0);
                    } else if (yz9Var instanceof d0a) {
                        ArrayList arrayList3 = ((d0a) yz9Var).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((sz9) obj).b);
                        }
                    } else if (yz9Var instanceof p0a) {
                        ArrayList arrayList4 = ((p0a) yz9Var).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((sz9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.T1(null, zw1Var, null);
                    return q0.m1(null, null, null, null, null, null, null, indexOf, new qv1(zw1Var, arrayList), null, 0L, 0L, 0L, true, new pv1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean R1(bf2 bf2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        sd0 b;
        int i2;
        st1 st1Var;
        rt1 rt1Var;
        if (!f()) {
            return false;
        }
        zw1 zw1Var = this.a;
        if (zw1Var.e != null && (((st1Var = zw1Var.g1) == null || st1Var.getVisibility() != 0) && ((rt1Var = zw1Var.W) == null || rt1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = zw1Var.e;
        if (chat != null && ((zw1Var.v4 == 0 || zw1Var.A4) && (!dg2.T(chat) || zw1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        yd0[] yd0VarArr = new yd0[r2 + 2 + r4];
        yd0VarArr[0] = yd0.d;
        yd0VarArr[1] = yd0.h;
        if (r2 != 0) {
            yd0VarArr[2] = yd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            yd0VarArr[c] = yd0.r;
        }
        TLRPC.UserFull Y1 = zw1Var.getMessagesController().Y1(user.id);
        if (Y1 == null) {
            i = ((e) zw1Var).classGuid;
            b = sd0.b(user, i, yd0VarArr);
        } else {
            b = sd0.c(user, Y1, yd0VarArr);
            if (!pp4.h(b)) {
                i2 = ((e) zw1Var).classGuid;
                b = sd0.b(user, i2, yd0VarArr);
            }
        }
        if (pp4.h(b)) {
            pp4.p().G((ViewGroup) zw1Var.fragmentView, zw1Var.Ka, b, new df(this, bf2Var, user, (byte) 15));
            return true;
        }
        y56 K = y56.K(zw1Var, bf2Var);
        K.b(2131232280, on6.M0(2131747392, null), new Runnable(this) {
            public final jw1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                jw1 jw1Var = this.b;
                switch (b2) {
                    case 0:
                        jw1Var.l(user2, false);
                        return;
                    case 1:
                        jw1Var.c(user2);
                        return;
                    default:
                        jw1Var.a.Ga(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232127, on6.M0(2131745199, null), new hq1(this, bf2Var, user, (byte) 4), false);
        K.l(2131232236, on6.M0(2131748291, null), new Runnable(this) {
            public final jw1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                jw1 jw1Var = this.b;
                switch (b2) {
                    case 0:
                        jw1Var.l(user2, false);
                        return;
                    case 1:
                        jw1Var.c(user2);
                        return;
                    default:
                        jw1Var.a.Ga(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232368, on6.M0(2131753744, null), new Runnable(this) {
            public final jw1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                jw1 jw1Var = this.b;
                switch (b2) {
                    case 0:
                        jw1Var.l(user2, false);
                        return;
                    case 1:
                        jw1Var.c(user2);
                        return;
                    default:
                        jw1Var.a.Ga(user2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -cm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void S(bf2 bf2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        zw1 zw1Var = this.a;
        if (zw1Var.getParentActivity() != null) {
            if (zw1Var.Da == null) {
                jh9 jh9Var = new jh9(zw1Var.getParentActivity());
                zw1Var.Da = jh9Var;
                zw1Var.p1.addView(jh9Var, zdf.e(-1, -1, 48));
            }
            jh9 jh9Var2 = zw1Var.Da;
            HashMap hashMap = jh9Var2.a;
            ArrayList arrayList = jh9Var2.c;
            arrayList.clear();
            int i = jh9Var2.d;
            ztc h = ztc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = l47.d0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && ep7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ep7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !gl3.B(j3)) {
                        if (gl3.D(dialog.id)) {
                            TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !muc.v(X1) && !muc.z(X1) && !muc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !dg2.r0(M0) && ((!M0.gigagroup || dg2.N(M0)) && (!dg2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = jh9.b(bf2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && gl3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                ih9 ih9Var = new ih9(jh9Var2, bf2Var, arrayList5, new of9(jh9Var2, b, (byte) 7));
                ih9Var.setBounds(0, 0, jh9Var2.getMeasuredWidth(), jh9Var2.getMeasuredHeight());
                ih9Var.setCallback(jh9Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, ih9Var);
                }
            }
        }
    }

    @Override
    public final void S0() {
        zw1 zw1Var = this.a;
        zw1Var.o6();
        UndoView undoView = zw1Var.Q3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, zw1Var.o6, null);
    }

    @Override
    public final jx1 T() {
        return this.a.Vc;
    }

    @Override
    public final void T0(bf2 bf2Var) {
        zw1 zw1Var = this.a;
        if (!zw1Var.getMessagesController().h5()) {
            ee eeVar = new ee(3, null, zw1Var.getParentActivity());
            eeVar.r(200L);
            zw1Var.getMessagesController().R0(new sd(this, eeVar, bf2Var, (byte) 11));
            return;
        }
        if (bf2Var.getMessageObject() != null) {
            bf2Var.getMessageObject().t2 = Boolean.FALSE;
        }
        bf2Var.R3();
    }

    @Override
    public final void U(ug7 ug7Var) {
        this.a.s.put(ug7Var, Boolean.TRUE);
    }

    @Override
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.u6(bf2Var, reactionCount, z, f, f2);
    }

    @Override
    public final boolean U1(bf2 bf2Var) {
        ug7 messageObject;
        if (bf2Var == null) {
            messageObject = null;
        } else {
            messageObject = bf2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            zw1 zw1Var = this.a;
            if (zw1Var.j4 != 1 && !zw1Var.d8() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        fs1 fs1Var;
        int i;
        do7 do7Var;
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            zw1 zw1Var = this.a;
            k21 k21Var = zw1Var.Fc;
            if (k21Var != null) {
                k21Var.a(true);
                zw1Var.Fc = null;
            }
            if (bf2Var.getMessageObject() == null) {
                zw1Var.Fc = null;
                fs1Var = null;
            } else {
                fs1Var = new fs1(zw1Var, bf2Var.getMessageObject().f1(), bf2Var, (byte) 1);
                zw1Var.Fc = fs1Var;
            }
            i = ((e) this.a).currentAccount;
            afb v = afb.v(i, false);
            Objects.requireNonNull(fs1Var);
            fq1 fq1Var = new fq1(fs1Var, (byte) 9);
            Context context = LaunchActivity.L1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            f6c F = afb.F();
            if (messageObject != null && context != null) {
                long B0 = ug7.B0(messageObject.k);
                int f1 = messageObject.f1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = ep7.s1(v.a).j1(B0);
                tL_inputInvoiceMessage.msg_id = f1;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                JSONObject u = ty0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                do7Var = new do7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new xv0(v, messageObject, tL_inputInvoiceMessage, fq1Var, (byte) 24)), (byte) 24);
            } else {
                do7Var = null;
            }
            if (do7Var != null) {
                fs1Var.b = do7Var;
                fs1Var.d();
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
                    TLRPC.TL_message U5 = zw1.U5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        U5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        U5.attachPath = message.attachPath;
                    }
                    U5.media = tL_messageExtendedMedia.media;
                    U5.noforwards = true;
                    arrayList.add(new ug7(messageObject.K1, U5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer q0 = PhotoViewer.q0();
                zw1 zw1Var2 = this.a;
                q0.T1(null, zw1Var2, zw1Var2.Ka);
                PhotoViewer.q0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.nb);
            }
        }
    }

    @Override
    public final void W(bf2 bf2Var, lb8 lb8Var) {
        TLRPC.Message message;
        if (bf2Var == null) {
            lb8Var.run();
            return;
        }
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.s4() || messageObject.d3()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        lb8Var.run();
    }

    @Override
    public final void W0(bf2 bf2Var) {
        ug7 ug7Var;
        long j;
        int i;
        ArrayList arrayList;
        ei2 ei2Var;
        pg7 pg7Var;
        int i2;
        zw1 zw1Var = this.a;
        jh9 jh9Var = zw1Var.Da;
        if (jh9Var != null) {
            HashMap hashMap = jh9Var.a;
            ih9 ih9Var = (ih9) hashMap.get(jh9.b(bf2Var));
            w41 w41Var = null;
            if (ih9Var != null) {
                ug7Var = ih9Var.I;
            } else {
                ug7Var = null;
            }
            ih9 ih9Var2 = (ih9) zw1Var.Da.a.get(jh9.b(bf2Var));
            if (ih9Var2 != null && (i2 = ih9Var2.V) != -1) {
                j = ih9Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (ug7Var != null && j != 0) {
                Activity parentActivity = zw1Var.getParentActivity();
                i = ((e) zw1Var).currentAccount;
                boolean z = false;
                if (!ek.h(parentActivity, i, j, false)) {
                    if (ug7Var.d1() != 0 && (pg7Var = (pg7) zw1Var.S6.f(ug7Var.d1())) != null) {
                        arrayList = pg7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = ny6.r(ug7Var);
                    }
                    if (j == ztc.h(ztc.w0).n) {
                        z = true;
                    }
                    long j2 = j;
                    ei2 ei2Var2 = new ei2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        ei2Var2.run();
                        ei2Var = null;
                    } else {
                        ei2Var = ei2Var2;
                    }
                    w41Var = d51.v(zw1Var.getParentActivity(), zw1Var, null, 1, j2, 1, zw1Var.getThemedColor(j6c.oj), zw1Var.getThemedColor(j6c.qj), 5000, false, ei2Var);
                    w41Var.k = true;
                    w41Var.k(w41Var.e instanceof h41);
                }
            }
            ih9 ih9Var3 = (ih9) hashMap.get(jh9.b(bf2Var));
            if (ih9Var3 != null) {
                if (w41Var == null) {
                    ih9Var3.V = -1;
                    ih9Var3.d();
                    return;
                }
                a41 a41Var = w41Var.e;
                if (!(a41Var instanceof d41)) {
                    ih9Var3.d();
                    return;
                }
                d41 d41Var = (d41) a41Var;
                ih9Var3.a0 = d41Var;
                d41Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = ih9Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(ih9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final void W1(bf2 bf2Var, float f, float f2) {
        ug7 messageObject = bf2Var.getMessageObject();
        int i = messageObject.D;
        zw1 zw1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(zw1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(gl3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.f1();
                ee eeVar = new ee(3, null, zw1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = zw1Var.getMessagesController().q4.G3.f();
                eeVar.setOnCancelListener(new dv0(this, zw1Var.getConnectionsManager().sendRequest(getgroupcall, new hp0(this, eeVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                eeVar.r(600L);
                return;
            }
            TLRPC.User user = zw1Var.f;
            if (user != null) {
                boolean O4 = messageObject.O4();
                TLRPC.UserFull userFull = zw1Var.w8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                u5d.m(user, O4, i2, zw1Var.getParentActivity(), zw1Var.getMessagesController().Y1(zw1Var.f.id), zw1Var.getAccountInstance());
                return;
            }
            return;
        }
        zw1Var.e6(bf2Var, true, false, f, f2, messageObject.N3(), false, false);
    }

    @Override
    public final void X(bf2 bf2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        zw1 zw1Var = this.a;
        aVar = ((e) zw1Var).actionBar;
        boolean z = true;
        if (!aVar.B() && !zw1Var.f8()) {
            if (bf2Var != null && bf2Var.getMessageObject() != null && bf2Var.getMessageObject().v4()) {
                p1(bf2Var, 10);
                return;
            }
            if (!dg2.c0(zw1Var.e) && !zw1Var.n8()) {
                z = false;
            }
            l(user, z);
            return;
        }
        zw1Var.Va(bf2Var, f, f2, true);
    }

    @Override
    public final void X1() {
        this.a.T7();
    }

    @Override
    public final void Y(int i) {
        CharSequence Q2;
        int i2;
        SpannableStringBuilder V2;
        int i3;
        zw1 zw1Var = this.a;
        try {
            if (i == 0) {
                zw1Var.z5();
                ku1 ku1Var = zw1Var.R3;
                if (ku1Var != null) {
                    ku1Var.l(0L, 84, null, new sv1(this, (byte) 1));
                    zw1Var.R3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = on6.x(zw1Var.getMessagesController().N3, true);
                if (zw1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) zw1Var).currentAccount;
                    V2 = cm.V2(on6.G(nlc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) zw1Var).currentAccount;
                    V2 = cm.V2(on6.G(nlc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                d51.b0(zw1Var).G(2131624311, 6, V2).k(true);
                zw1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = on6.x(zw1Var.getMessagesController().N3, true);
                d51 b0 = d51.b0(zw1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) cm.V2(on6.G(zw1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    Q2 = cm.Q2(on6.M0(2131743490, null), -1, 0, new sv1(this, (byte) 2), null);
                } else if (zw1Var.getMessagesController().N3 <= 0) {
                    Q2 = "";
                } else {
                    Q2 = cm.Q2(on6.a0(null, null, 2131743489, x2), -1, 0, new sv1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(Q2);
                b0.getClass();
                d41 d41Var = new d41(b0.X(), b0.c);
                d41Var.g(2131624311, 36, 36, new String[0]);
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
                d41Var.b.setText(append2);
                d41Var.b.setSingleLine(false);
                d41Var.b.setMaxLines(6);
                b0.b(d41Var, 7000).k(true);
                uy0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void Y0(defpackage.bf2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.Y0(bf2):void");
    }

    @Override
    public final void Y1(bf2 bf2Var) {
        zw1 zw1Var = this.a;
        zw1Var.db.k(bf2Var, zw1Var, true);
        zw1Var.D0.O0(false);
    }

    @Override
    public final boolean Z() {
        if (this.a.j4 == 0) {
            return true;
        }
        return false;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        zw1 zw1Var = this.a;
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null) {
            CharSequence fieldText = ot1Var.getFieldText();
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
            String K = dg2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                zw1Var.d0.setFieldText(spannableStringBuilder);
                cm.g3(new sv1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final CharacterStyle a0(bf2 bf2Var) {
        zw1 zw1Var;
        int i;
        if (bf2Var.getMessageObject() != null && (i = (zw1Var = this.a).Bc) != 0 && i == bf2Var.getMessageObject().f1() && zw1Var.Cc == 1) {
            return zw1Var.Dc;
        }
        return null;
    }

    @Override
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject != null) {
            int a = by8.a(messageObject);
            boolean a2 = dfe.a(a, 7);
            zw1 zw1Var = this.a;
            if (a2) {
                d51.b0(zw1Var).Q(2131624007, 36, by8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                zw1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                bf2Var.Y(true);
            } else if (zw1Var.getParentActivity() != null) {
                if (zw1Var.F2 == null) {
                    int indexOfChild = zw1Var.p1.indexOfChild(zw1Var.X);
                    if (indexOfChild == -1) {
                        return;
                    }
                    pr5 D4 = zw1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    zw1Var.F2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<af2> pollButtons = bf2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        af2 af2Var = pollButtons.get(i4);
                        float y = ((bf2Var.getY() + af2Var.b) - cm.M(4.0f)) - zw1Var.V9;
                        zw1Var.I2 = cm.M(13.3f) + af2Var.a;
                        int h = fr1.h(6.0f, af2Var.b, i3);
                        zw1Var.J2 = h;
                        if (y > 0.0f) {
                            i2 = zw1Var.I2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        zw1Var.D0.C0(0, (int) f, null);
                        zw1Var.H2 = bf2Var;
                        return;
                    }
                }
                zw1Var.wc(bf2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
        e(bf2Var, z, true, z2);
    }

    @Override
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        zw1 zw1Var = this.a;
        aVar = ((e) zw1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) zw1Var).actionBar;
            if (!aVar2.B() && !zw1Var.f8()) {
                z = ((e) zw1Var).inPreviewMode;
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
    public final boolean b2(int i) {
        boolean z;
        aw5 aw5Var;
        aw5 aw5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        zw1 zw1Var = this.a;
        z = ((e) zw1Var).inPreviewMode;
        if (z && zw1Var.pa) {
            aw5Var = ((e) zw1Var).parentLayout;
            if (aw5Var != null) {
                aw5Var2 = ((e) zw1Var).parentLayout;
                ((ActionBarLayout) aw5Var2).o();
            }
            return true;
        }
        return !b();
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        zw1 zw1Var = this.a;
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null) {
            CharSequence fieldText = ot1Var.getFieldText();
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
            String p = muc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(nk4.q(muc.k(user, false), " "));
                spannableString.setSpan(new grc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            zw1Var.d0.setFieldText(spannableStringBuilder);
            cm.g3(new sv1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final boolean c0() {
        boolean z;
        zw1 zw1Var = this.a;
        if (!zw1Var.f8()) {
            z = ((e) zw1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        io1 io1Var;
        ei2 ei2Var;
        boolean z;
        f6c f6cVar;
        long j;
        xea xeaVar;
        int i;
        boolean z2;
        int i2;
        yea yeaVar;
        int i3;
        float f;
        pr5 pr5Var;
        int i4;
        w3a w3aVar;
        b22 b22Var;
        boolean z3;
        long j2;
        b22 b22Var2;
        ArrayList arrayList = null;
        if (!ug7Var.X4() && !ug7Var.k4()) {
            if (!ug7.W4(ug7Var.k) && !ug7Var.l4()) {
                if (ug7Var.N3()) {
                    MediaController x = MediaController.x();
                    ArrayList G = this.a.G0.G();
                    zw1 zw1Var = this.a;
                    long j3 = zw1Var.g7;
                    boolean z4 = !zw1Var.G0.R;
                    if (zw1Var.A4) {
                        long c = zw1Var.c();
                        z3 = z4;
                        j2 = c;
                    } else {
                        z3 = z4;
                        j2 = 0;
                    }
                    boolean m0 = x.m0(G, ug7Var, j3, z3, null, j2);
                    if (m0 && (b22Var2 = this.a.f4) != null) {
                        b22Var2.a(ug7Var, "open_media", qh4.f(ug7Var), null, true);
                    }
                    return m0;
                }
            } else {
                if (bf2Var.I2()) {
                    float voiceHeaderTop = bf2Var.getVoiceHeaderTop() + bf2Var.getY();
                    zw1 zw1Var2 = this.a;
                    if (voiceHeaderTop >= zw1Var2.V9) {
                        zw1Var2.da = ug7Var.f1();
                        this.a.ea = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(ug7Var);
                if (!Q) {
                    this.a.da = 0;
                }
                MediaController x2 = MediaController.x();
                if (Q) {
                    arrayList = this.a.p6(ug7Var, false);
                }
                x2.q0(arrayList, false);
                if (Q && (b22Var = this.a.f4) != null) {
                    b22Var.a(ug7Var, "open_media", qh4.f(ug7Var), null, true);
                }
                return Q;
            }
        } else {
            zea zeaVar = this.a.Fa;
            if (zeaVar == null || zeaVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!ug7Var.T3()) {
                            d51.b0(this.a).w(2131232826, on6.M0(2131743032, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Fa = new zea(this.a.getParentActivity());
                zea zeaVar2 = this.a.Fa;
                if (!ug7Var.T3()) {
                    io1Var = this.a.Ib(ug7Var, true);
                } else {
                    io1Var = null;
                }
                if (!ug7Var.T3()) {
                    ei2Var = this.a.Hb(ug7Var);
                } else {
                    ei2Var = null;
                }
                Activity activity = zeaVar2.a;
                xea xeaVar2 = zeaVar2.c;
                zeaVar2.c0 = io1Var;
                zeaVar2.d0 = ei2Var;
                yea yeaVar2 = zeaVar2.R;
                if (yeaVar2 != null) {
                    xeaVar2.removeView(yeaVar2);
                    zeaVar2.R = null;
                }
                zeaVar2.S = bf2Var;
                ug7 messageObject = bf2Var.getMessageObject();
                zeaVar2.Q = messageObject;
                if (messageObject != null && messageObject.l4()) {
                    z = true;
                } else {
                    z = false;
                }
                zeaVar2.W = z;
                bf2 bf2Var2 = zeaVar2.S;
                if (bf2Var2 != null) {
                    f6cVar = bf2Var2.getResourcesProvider();
                } else {
                    f6cVar = null;
                }
                zeaVar2.P = f6cVar;
                if (zeaVar2.S != null) {
                    zeaVar2.Y = 0.0f;
                    zeaVar2.Z = bf2Var.h;
                    if (bf2Var.getParent() instanceof View) {
                        View view = (View) bf2Var.getParent();
                        zeaVar2.Y = view.getY() + zeaVar2.Y;
                        zeaVar2.Z = view.getY() + zeaVar2.Z;
                    }
                    int width = zeaVar2.S.getWidth();
                    int height = zeaVar2.S.getHeight();
                    if (zeaVar2.W) {
                        height = Math.min(cm.M(360.0f), Math.min(width, cm.q.y));
                    }
                    zeaVar2.O = height - zeaVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / cm.p);
                    j = 0;
                    int i5 = height;
                    xeaVar = xeaVar2;
                    yea yeaVar3 = new yea(zeaVar2, zeaVar2.getContext(), ztc.w0, zeaVar2.S.getResourcesProvider(), width, i5);
                    zeaVar2.R = yeaVar3;
                    zeaVar2.S.s0(yeaVar3);
                    zeaVar2.R.r0(zeaVar2.S);
                    zeaVar2.R.setDelegate(new pvf((byte) 26));
                    yea yeaVar4 = zeaVar2.R;
                    ug7 ug7Var2 = zeaVar2.Q;
                    pg7 currentMessagesGroup = zeaVar2.S.getCurrentMessagesGroup();
                    bf2 bf2Var3 = zeaVar2.S;
                    yeaVar4.D3(ug7Var2, currentMessagesGroup, bf2Var3.I, bf2Var3.H, false, false);
                    if (!zeaVar2.W) {
                        i60 i60Var = new i60();
                        zeaVar2.a0 = i60Var;
                        yea yeaVar5 = zeaVar2.R;
                        i60Var.i = yeaVar5;
                        yeaVar5.Xc = i60Var;
                        if (yeaVar5.getSeekBarWaveform() != null) {
                            qfa seekBarWaveform = zeaVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = zeaVar2.s;
                            bf2 bf2Var4 = seekBarWaveform.n;
                            if (bf2Var4 != null) {
                                bf2Var4.invalidate();
                            }
                        }
                    }
                    zeaVar2.L = false;
                    xeaVar.addView(zeaVar2.R, new FrameLayout.LayoutParams(zeaVar2.S.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    xeaVar = xeaVar2;
                    i = 360;
                }
                TextureView textureView = zeaVar2.T;
                if (textureView != null) {
                    xeaVar.removeView(textureView);
                    zeaVar2.T = null;
                }
                if (zeaVar2.W) {
                    zeaVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    zeaVar2.T = textureView2;
                    xeaVar.addView(textureView2, 0, zdf.c(i, i));
                }
                b0d b0dVar = MediaController.x().m0;
                if (b0dVar != null) {
                    b0dVar.f0();
                }
                b0d b0dVar2 = zeaVar2.x;
                if (b0dVar2 != null) {
                    b0dVar2.f0();
                    zeaVar2.x.l0();
                    zeaVar2.x = null;
                }
                bf2 bf2Var5 = zeaVar2.S;
                if (bf2Var5 != null && bf2Var5.getMessageObject() != null) {
                    kj4.H(zeaVar2.S.getMessageObject().K1);
                    File K = kj4.K(zeaVar2.S.getMessageObject().F0());
                    if (K != null && !K.exists()) {
                        K = new File(K.getPath() + ".enc");
                    }
                    if (K == null || !K.exists()) {
                        kj4.H(zeaVar2.S.getMessageObject().K1);
                        K = kj4.O(zeaVar2.S.getMessageObject().k, false, true);
                        if (K != null && !K.exists()) {
                            K = new File(K.getPath() + ".enc");
                        }
                    }
                    if ((K == null || !K.exists()) && zeaVar2.S.getMessageObject().k.attachPath != null) {
                        K = new File(zeaVar2.S.getMessageObject().k.attachPath);
                    }
                    if (K != null && K.exists()) {
                        zeaVar2.x = new b0d();
                        if (zeaVar2.W) {
                            w3aVar = w3a.h(zeaVar2.S.getMessageObject(), K);
                        } else {
                            w3aVar = null;
                        }
                        zeaVar2.X = w3aVar;
                        if (w3aVar != null) {
                            zeaVar2.x.A0(Collections.singletonList(w3aVar));
                        }
                        b0d b0dVar3 = zeaVar2.x;
                        b0dVar3.N = new it8(zeaVar2, (byte) 14);
                        if (zeaVar2.a0 != null) {
                            b0dVar3.O = new kf8(zeaVar2, (byte) 21);
                        }
                        if (zeaVar2.W) {
                            b0dVar3.z0(zeaVar2.T);
                        }
                        zeaVar2.x.i0(Uri.fromFile(K), "other");
                        zeaVar2.x.g0();
                        qy3 qy3Var = zeaVar2.I;
                        if (qy3Var != null) {
                            qy3Var.s = zeaVar2.x;
                            qy3Var.a();
                        }
                    }
                    zw1 zw1Var3 = this.a;
                    zw1Var3.showDialog(zw1Var3.Fa);
                    return false;
                }
                pr5 pr5Var2 = zeaVar2.y;
                if (pr5Var2 != null) {
                    xeaVar.removeView(pr5Var2);
                    zeaVar2.y = null;
                }
                ug7 ug7Var3 = zeaVar2.Q;
                if (ug7Var3 != null && ug7Var3.T3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ug7 ug7Var4 = zeaVar2.Q;
                if (ug7Var4 != null && ug7.B0(ug7Var4.k) != ztc.h(zeaVar2.Q.K1).e()) {
                    pr5 pr5Var3 = new pr5(activity, 3);
                    zeaVar2.y = pr5Var3;
                    pr5Var3.r(true);
                    if (z2) {
                        long B0 = ug7.B0(zeaVar2.Q.k);
                        int i6 = (B0 > j ? 1 : (B0 == j ? 0 : -1));
                        ug7 ug7Var5 = zeaVar2.Q;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User X1 = ep7.s1(ug7Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = muc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = ep7.s1(ug7Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        pr5 pr5Var4 = zeaVar2.y;
                        if (zeaVar2.W) {
                            i4 = 2131743112;
                        } else {
                            i4 = 2131743033;
                        }
                        pr5Var4.v(cm.V2(on6.a0(null, null, i4, str)));
                    } else {
                        pr5 pr5Var5 = zeaVar2.y;
                        if (zeaVar2.W) {
                            i3 = 2131743113;
                        } else {
                            i3 = 2131743034;
                        }
                        pr5Var5.v(cm.V2(on6.M0(i3, null)));
                    }
                    zeaVar2.y.s(12.0f);
                    pr5 pr5Var6 = zeaVar2.y;
                    if (!z2 && !zeaVar2.S.I) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    pr5Var6.setPadding(cm.M(f), 0, 0, 0);
                    boolean z5 = zeaVar2.W;
                    pr5 pr5Var7 = zeaVar2.y;
                    if (z5) {
                        pr5Var7.q(0.5f, 0.0f);
                        pr5Var = zeaVar2.y;
                        pr5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        pr5Var7.q(0.0f, cm.M(34.0f));
                        pr5Var = zeaVar2.y;
                        pr5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    pr5Var.w(14.0f);
                    pr5 pr5Var8 = zeaVar2.y;
                    pr5Var8.h = pr5.a(pr5Var8.getText(), zeaVar2.y.getTextPaint());
                    boolean z6 = zeaVar2.W;
                    pr5 pr5Var9 = zeaVar2.y;
                    bf2 bf2Var6 = zeaVar2.S;
                    if (z6) {
                        xeaVar.addView(pr5Var9, zdf.d((int) ((bf2Var6.getWidth() / cm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((zeaVar2.S.getHeight() + zeaVar2.O) / cm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        xeaVar.addView(pr5Var9, zdf.d((int) ((bf2Var6.getWidth() / cm.p) * 0.6f), 150.0f, 17, ((((zeaVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + zeaVar2.S.getBoundsLeft()) / cm.p) + 1.0f, ((-75.0f) - ((zeaVar2.S.getHeight() / cm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    zeaVar2.y.x();
                }
                TextView textView = zeaVar2.H;
                if (textView != null) {
                    xeaVar.removeView(textView);
                    zeaVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                zeaVar2.H = textView2;
                textView2.setTextColor(-1);
                zeaVar2.H.setTypeface(cm.o());
                boolean o = j6c.I.o();
                TextView textView3 = zeaVar2.H;
                if (o) {
                    textView3.setBackground(j6c.g0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(j6c.g0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                zeaVar2.H.setPadding(cm.M(12.0f), cm.M(6.0f), cm.M(12.0f), cm.M(6.0f));
                nkf.a(zeaVar2.H);
                TextView textView4 = zeaVar2.H;
                if (z2) {
                    i2 = 2131743038;
                } else {
                    i2 = 2131743035;
                }
                textView4.setText(on6.M0(i2, null));
                zeaVar2.H.setOnClickListener(new vea(zeaVar2, (byte) 1));
                xeaVar.addView(zeaVar2.H, zdf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (yeaVar = zeaVar2.R) != null && yeaVar.getMessageObject() != null && zeaVar2.R.getMessageObject().k != null) {
                    zeaVar2.R.getMessageObject().k.media_unread = false;
                    zeaVar2.R.invalidate();
                }
                zw1 zw1Var32 = this.a;
                zw1Var32.showDialog(zw1Var32.Fa);
                return false;
            }
        }
        return false;
    }

    public final void d(bf2 bf2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        f6c f6cVar;
        TLRPC.User currentUser = bf2Var.getCurrentUser();
        zw1 zw1Var = this.a;
        zw1Var.getUserConfig().f();
        if (cm.F1(zw1Var.getParentActivity()) && (chat = zw1Var.e) != null && currentUser != null && !dg2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == zw1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == zw1Var.getUserConfig().e()) {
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
                Activity parentActivity = zw1Var.getParentActivity();
                i = ((e) zw1Var).currentAccount;
                f6cVar = ((e) zw1Var).resourceProvider;
                a2c.b(parentActivity, i, -zw1Var.e.id, currentUser, str2, z6, z7, z3, f6cVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == zw1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (dg2.T(zw1Var.e)) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                zw1Var.getMessagesController();
                tL_channels_getParticipant.channel = ep7.i1(zw1Var.e);
                tL_channels_getParticipant.participant = zw1Var.getMessagesController().j1(currentUser.id);
                zw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new tc((byte) 0), new ai2(this, bf2Var, (byte) 6));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = zw1Var.getParentActivity();
            i = ((e) zw1Var).currentAccount;
            f6cVar = ((e) zw1Var).resourceProvider;
            a2c.b(parentActivity2, i, -zw1Var.e.id, currentUser, str2, z62, z72, z3, f6cVar);
        }
    }

    @Override
    public final void d0(ug7 ug7Var) {
        if (ug7.Q4(ug7Var.k)) {
            this.a.Ib(ug7Var, true);
        }
    }

    @Override
    public final void d2() {
        zw1 zw1Var = this.a;
        if (zw1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", zw1Var.o6);
            bundle.putInt("start_from", 10);
            zw1Var.presentFragment(new uy6(bundle, zw1Var.s1.getSharedMediaPreloader()));
            return;
        }
        d51.b0(zw1Var).Q(2131624227, 36, cm.Q2(on6.H(',', "UnlockSimilarChannelsPremium", zw1Var.getMessagesController().q4.b2.f()), -1, 0, new sv1(this, (byte) 4), null)).j();
    }

    public final void e(bf2 bf2Var, boolean z, boolean z2, boolean z3) {
        ug7 primaryMessageObject;
        int i;
        int i2;
        at1 at1Var;
        if (bf2Var == null || (primaryMessageObject = bf2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        zw1 zw1Var = this.a;
        xs1 xs1Var = zw1Var.D0;
        if (xs1Var != null && (at1Var = zw1Var.F0) != null && at1Var.y < 0) {
            for (int childCount = xs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = zw1Var.D0.getChildAt(childCount);
                zw1Var.D0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && bie.d(childAt)) {
                    i2 = zw1Var.n7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && bf2Var.getCurrentMessagesGroup() == null) {
            at1 at1Var2 = zw1Var.F0;
            if (z3) {
                zw1Var.D0.getClass();
                at1Var2.h1(RecyclerView.U(bf2Var), bf2Var.getTop() - ((int) zw1Var.V9), false);
            } else {
                at1Var2.g1(i, i2);
            }
        }
        zw1Var.f1 = z2;
        zw1Var.hd(primaryMessageObject, false);
        zw1Var.f1 = false;
    }

    @Override
    public final void e0(String str) {
        zw1 zw1Var = this.a;
        st1 st1Var = zw1Var.g1;
        if (st1Var == null || st1Var.getVisibility() != 0) {
            rt1 rt1Var = zw1Var.W;
            if ((rt1Var == null || rt1Var.getVisibility() != 0) && zw1Var.d0 != null && str != null && str.length() > 0) {
                ot1 ot1Var = zw1Var.d0;
                ot1Var.setFieldText("@" + str + " ");
                zw1Var.d0.q1();
            }
        }
    }

    @Override
    public final l4c e2() {
        return this.a.A9;
    }

    public final boolean f() {
        zw1 zw1Var = this.a;
        if (!muc.D(zw1Var.f)) {
            TLRPC.Chat chat = zw1Var.e;
            if (chat != null) {
                if (dg2.T(chat) && !zw1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
        boolean z = bf2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        zw1 zw1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) bf2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (zw1Var.o6 != j) {
                zw1Var.presentFragment(zw1.ka(j));
            } else {
                zw1Var.s1.e(false, false);
            }
        }
        if (bf2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            zw1Var.presentFragment(ProfileActivity.i3(((TLRPC.TL_messageMediaGiveawayResults) bf2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void f1(bf2 bf2Var, float f, float f2) {
        ih9 ih9Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        jh9 jh9Var = this.a.Da;
        if (jh9Var != null && (ih9Var = (ih9) jh9Var.a.get(jh9.b(bf2Var))) != null) {
            fh9[] fh9VarArr = ih9Var.x;
            RectF rectF = ih9Var.r;
            if (ih9Var.Q) {
                float f4 = (f - rectF.left) + ih9Var.Y;
                float f5 = (f2 - rectF.top) + ih9Var.Z;
                int floor = (int) Math.floor((f4 - (cm.M(9.0f) - (cm.M(11.0f) / 2.0f))) / cm.M(53.0f));
                if ((-cm.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = dff.b(floor, 0, fh9VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (ih9Var.V != i) {
                    ih9Var.a.performHapticFeedback(3, 1);
                    ih9Var.V = i;
                    for (int i2 = 0; i2 < fh9VarArr.length; i2++) {
                        fh9 fh9Var = fh9VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (fh9Var.p != z) {
                            ValueAnimator valueAnimator = fh9Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            fh9Var.p = z;
                            float f7 = fh9Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            fh9Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            fh9Var.n.addUpdateListener(fh9Var);
                            fh9Var.n.setInterpolator(hh9.a);
                            fh9Var.n.start();
                        }
                        fh9 fh9Var2 = fh9VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (fh9Var2.m != z2) {
                            ValueAnimator valueAnimator2 = fh9Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            fh9Var2.m = z2;
                            float f8 = fh9Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            fh9Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            fh9Var2.k.addUpdateListener(fh9Var2);
                            fh9Var2.k.setInterpolator(hh9.a);
                            fh9Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void f2(bf2 bf2Var) {
        this.a.Pa(bf2Var);
    }

    public final void g(defpackage.bf2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.g(bf2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void g1(bf2 bf2Var) {
        lw8 lw8Var = this.a.Rd;
        if (lw8Var != null && lw8Var.n == bf2Var) {
            lw8Var.x.getClass();
        }
    }

    public final void h(bf2 bf2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, bf2Var.getMessageObject(), null)) {
                eVar.presentFragment(new zw1(bundle));
            }
        }
    }

    @Override
    public final void h0(bf2 bf2Var) {
        ug7 messageObject = bf2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = on6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = on6.M0(2131746200, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            ug7.d(spannableStringBuilder, false);
            pg7 currentMessagesGroup = bf2Var.getCurrentMessagesGroup();
            zw1 zw1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((mg7) arrayList.get(i)).l & 1) != 0) {
                        ug7 ug7Var = (ug7) currentMessagesGroup.d.get(i);
                        if (ug7Var != messageObject) {
                            int childCount = zw1Var.D0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = zw1Var.D0.getChildAt(i2);
                                if (childAt instanceof bf2) {
                                    bf2 bf2Var2 = (bf2) childAt;
                                    if (ug7Var.T(bf2Var2.getMessageObject())) {
                                        bf2Var = bf2Var2;
                                    }
                                }
                            }
                            messageObject = ug7Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            zw1Var.rc(messageObject, spannableStringBuilder, 1);
            bf2Var.Q3(1, false, true);
        }
    }

    @Override
    public final boolean h1() {
        zw1 zw1Var = this.a;
        if (zw1Var.p1.getMeasuredWidth() > zw1Var.p1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean i1(ug7 ug7Var) {
        iv1 iv1Var;
        zw1 zw1Var = this.a;
        if (zw1Var.Mb == 0 || ug7Var.f1() != zw1Var.Mb || ug7.B0(ug7Var.k) != zw1Var.o6 || zw1Var.j4 != 0) {
            if ((ug7.B0(ug7Var.k) == 1271266957 || ((iv1Var = zw1Var.G0) != null && iv1Var.R)) && zw1Var.j4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void j(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override
    public final boolean j0(defpackage.bf2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.j0(bf2, boolean):boolean");
    }

    @Override
    public final boolean j1(bf2 bf2Var, int i) {
        zw1 zw1Var = this.a;
        if (zw1Var.Bc != 0 && bf2Var.getMessageObject() != null && zw1Var.Bc == bf2Var.getMessageObject().f1() && zw1Var.Cc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void k() {
        org.telegram.messenger.a.t();
        boolean z = g31.a;
        org.telegram.messenger.a.q();
        l21.u(this.a.getParentActivity(), g31.g);
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        zw1 zw1Var = this.a;
        if (!zw1Var.e8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) nzb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (zw1Var.getParentActivity() != null) {
                if (zw1Var.g1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || nzb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        jz0 jz0Var = new jz0(1, (f6c) zw1Var.Ka, (Context) zw1Var.getParentActivity(), false);
                        jz0Var.D();
                        jz0Var.R = str;
                        jz0Var.S = false;
                        jz0Var.T = true;
                        CharSequence[] charSequenceArr = {on6.M0(2131751726, null)};
                        ji jiVar = new ji(zw1Var, str, (byte) 3);
                        jz0Var.O = charSequenceArr;
                        jz0Var.N = jiVar;
                        zw1Var.showDialog(jz0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        zw1Var.sa(null, tL_inlineButtonTypeUrl.url, true, bf2Var, bf2Var.getMessageObject());
                        try {
                            bf2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
        e(bf2Var, z, false, false);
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
                zw1 zw1Var = this.a;
                TLRPC.User user2 = zw1Var.f;
                if (user2 != null && user2.id == j && zw1Var.j4 == 0 && zw1Var.s1 != null) {
                    i3 = ((e) zw1Var).currentAccount;
                    if (nt0.m0(i3, user.id) != null) {
                        zw1Var.s1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) zw1Var).currentAccount;
                    nt0 m0 = nt0.m0(i, user.id);
                    if (m0 != null) {
                        zw1Var.presentFragment(m0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = zw1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.Q3(i4);
                Activity parentActivity = zw1Var.getParentActivity();
                i2 = ((e) zw1Var).classGuid;
                cm.j3(parentActivity, i2);
                zw1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
        ug7 messageObject;
        TLRPC.TL_factCheck S0;
        String str;
        zw1 zw1Var = this.a;
        pr5 pr5Var = zw1Var.S1;
        if (pr5Var != null) {
            pr5Var.f(true);
        }
        if (zw1Var.getParentActivity() != null && (messageObject = bf2Var.getMessageObject()) != null && (S0 = messageObject.S0()) != null && S0.country != null) {
            try {
                str = new Locale("", S0.country).getDisplayCountry(on6.D0().y);
            } catch (Exception e) {
                pj4.g(e, true);
                str = S0.country;
            }
            pr5 pr5Var2 = new pr5(zw1Var.getParentActivity(), 3);
            pr5Var2.r(true);
            pr5Var2.O = Layout.Alignment.ALIGN_NORMAL;
            pr5Var2.d = -1L;
            pr5Var2.a0 = true;
            pr5Var2.e = true;
            pr5Var2.s(12.0f);
            zw1Var.S1 = pr5Var2;
            pr5Var2.u0 = new bl1(this, pr5Var2, (byte) 22);
            pr5Var2.v(cm.V2(on6.a0(null, null, 2131750807, str)));
            zw1Var.S1.l(zw1Var.O, null);
            zw1Var.p1.addView(zw1Var.S1, zdf.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            zw1Var.p1.post(new cs1(this, bf2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final void l1(rg7 rg7Var) {
        StaticLayout staticLayout = rg7Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = rg7Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new xn2(rg7Var.O, charSequence, false), 0, spannableString.length(), 33);
            cm.g(spannableString);
            d51.b0(this.a).i(on6.M0(2131751981, null)).j();
        }
    }

    @Override
    public final void m(bf2 bf2Var) {
        zw1 zw1Var = this.a;
        zw1Var.getNotificationCenter().k(v18.q3, Long.valueOf(zw1Var.o6), bf2Var);
    }

    @Override
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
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
        sd0 sd0Var;
        int i9;
        int i10;
        yd0 yd0Var;
        st1 st1Var;
        rt1 rt1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(dg2.K(chat, false));
        zw1 zw1Var = this.a;
        if (!isEmpty && zw1Var.e != null && (((st1Var = zw1Var.g1) == null || st1Var.getVisibility() != 0) && ((rt1Var = zw1Var.W) == null || rt1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = zw1Var.e;
        if (chat2 != null && ((zw1Var.v4 == 0 || zw1Var.A4) && (!dg2.T(chat2) || zw1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = zw1Var.e;
        if (chat3 != null && chat3.id == chat.id && !zw1Var.n8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        yd0[] yd0VarArr = new yd0[i3 + 1 + i + i2];
        yd0VarArr[0] = yd0.d;
        if (i3 != 0) {
            if (chat.broadcast) {
                yd0Var = yd0.e;
            } else {
                yd0Var = yd0.f;
            }
            yd0VarArr[1] = yd0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            yd0VarArr[i4] = yd0.n;
            i4++;
        }
        if (i2 != 0) {
            yd0VarArr[i4] = yd0.r;
        }
        TLRPC.ChatFull N0 = zw1Var.getMessagesController().N0(chat.id);
        if (N0 == null) {
            i5 = ((e) zw1Var).classGuid;
            qy5 m = qy5.m(ztc.w0, 0, chat);
            qy5 m2 = qy5.m(ztc.w0, 1, chat);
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
            sd0Var = new sd0(m, m2, null, str, null, null, bitmapDrawable, chat, yd0VarArr, new ud0(i5, v18.V, chat));
        } else {
            sd0Var = sd0.a(chat, N0, yd0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (pp4.h(sd0Var)) {
            pp4.p().G((ViewGroup) zw1Var.fragmentView, zw1Var.Ka, sd0Var, new df(this, chat, bf2Var, (byte) 16));
            return true;
        }
        y56 K = y56.K(zw1Var, bf2Var);
        K.b(2131232280, on6.M0(2131747392, str2), new vv1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232102;
            i10 = 2131747417;
        } else {
            i9 = 2131232127;
            i10 = 2131747405;
        }
        K.l(i9, on6.M0(i10, str2), new hq1(this, bf2Var, chat, (byte) 5), i6);
        K.l(2131232236, on6.M0(2131748291, str2), new vv1(this, chat, (byte) 2), i7);
        K.l(2131232368, on6.M0(2131753744, str2), new vv1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -cm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void o0(defpackage.bf2 r25, float r26, float r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.o0(bf2, float, float, boolean):void");
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        f6c f6cVar;
        f6c f6cVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        ug7 messageObject = bf2Var.getMessageObject();
        TLRPC.MessageMedia n1 = ug7.n1(messageObject);
        if (messageMedia != null && messageObject != null && (n1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                s1(bf2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            zw1 zw1Var = this.a;
            if (geoPoint != null) {
                if (cm.K1(zw1Var)) {
                    vo6 vo6Var = new vo6(3);
                    f6cVar2 = ((e) zw1Var).resourceProvider;
                    vo6Var.setResourceProvider(f6cVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = zw1Var.getMessagesController().y1(zw1Var.a());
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
                    vo6Var.Y0 = false;
                    vo6Var.O0(new ug7(ztc.w0, tL_message, false, false));
                    zw1Var.presentFragment(vo6Var);
                }
            } else if (ug7.S2(messageMedia.document)) {
                n03.e().m(zw1Var.getParentActivity());
                n03.e().l(new hw1(this, tL_messageMediaPoll, pollAnswer, bf2Var));
                n03 e = n03.e();
                TLRPC.Document document4 = messageMedia.document;
                if (ug7.M2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                ug7 messageObject2 = bf2Var.getMessageObject();
                f6cVar = ((e) zw1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, f6cVar, 200);
            } else if (ug7.O3(messageMedia.document)) {
                ug7 ug7Var = MediaController.x().y0;
                if (MediaController.x().H(messageObject) && ug7Var != null) {
                    boolean z3 = ug7Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.x().G()) {
                            MediaController.x().Q(ug7Var);
                            return;
                        } else {
                            MediaController.x().P(ug7Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message U5 = zw1.U5(message);
                U5.media = messageMedia;
                U5.attachPath = ww8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) zw1Var).currentAccount;
                ug7 ug7Var2 = new ug7(i8, U5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                ug7Var2.m0 = z;
                arrayList.add(ug7Var2);
                if (MediaController.x().H(messageObject)) {
                    MediaController.x().l(false, true, false, false);
                }
                MediaController.x().m0(arrayList, ug7Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !ug7.P4(document5)) {
                    i6 = ((e) zw1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    ok4 ok4Var = new ok4(i6, messageObject, document6, ww8.c(i, messageObject.k));
                    if (ok4Var.g) {
                        kj4.H(i6).g(document6);
                        ok4Var.a();
                        bf2Var.X();
                        return;
                    } else if (!ok4Var.f) {
                        kj4.H(i6).Z(document6, messageObject, 2, 0);
                        ok4Var.a();
                        bf2Var.X();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message U52 = zw1.U5(message2);
                        U52.media = messageMedia;
                        U52.attachPath = ww8.c(i, message2);
                        i7 = ((e) zw1Var).currentAccount;
                        ug7 ug7Var3 = new ug7(i7, U52, false, true);
                        if (ug7.y(messageMedia.document)) {
                            PhotoViewer.q0().T1(null, zw1Var, zw1Var.Ka);
                            PhotoViewer q0 = PhotoViewer.q0();
                            if (ug7Var3.D != 0) {
                                j = zw1Var.o6;
                                j2 = zw1Var.g7;
                                j3 = zw1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            q0.l1(ug7Var3, zw1Var, j, j2, j3, zw1Var.mb);
                            return;
                        }
                        try {
                            cm.u2(ug7Var3, zw1Var.getParentActivity(), zw1Var.Ka, false);
                            return;
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                            zw1Var.L4(ug7Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || ug7.P4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message U53 = zw1.U5(message3);
                    U53.media = messageMedia3;
                    U53.attachPath = ww8.c(-2, message3);
                    i5 = ((e) zw1Var).currentAccount;
                    arrayList3.add(new ug7(i5, U53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || ug7.P4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message U54 = zw1.U5(message3);
                    U54.media = messageMedia2;
                    U54.attachPath = ww8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    U54.message = pollResults2.solution;
                    U54.entities = pollResults2.solution_entities;
                    i4 = ((e) zw1Var).currentAccount;
                    arrayList3.add(new ug7(i4, U54, false, true));
                    arrayList2.add(-3);
                }
                vbc.b(tL_messageMediaPoll.poll, zw1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || ug7.P4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message U55 = zw1.U5(message3);
                        U55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        U55.message = tL_textWithEntities2.text;
                        U55.entities = tL_textWithEntities2.entities;
                        U55.attachPath = ww8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) zw1Var).currentAccount;
                        arrayList3.add(new ug7(i3, U55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.q0().T1(null, zw1Var, zw1Var.Ka);
                    PhotoViewer.q0().n1(arrayList3, i10, zw1Var.a(), 0L, 0L, zw1Var.nb);
                }
            }
        }
    }

    @Override
    public final void p0() {
        bf2 bf2Var;
        ug7 messageObject;
        gn l;
        zw1 zw1Var = this.a;
        if (!zw1Var.D3 && !hwa.v0 && zw1Var.D0 != null && zw1Var.getParentActivity() != null && zw1Var.fragmentView != null) {
            pr5 pr5Var = zw1Var.L2;
            if (pr5Var != null) {
                if (pr5Var.c0) {
                    return;
                }
            } else {
                int indexOfChild = zw1Var.p1.indexOfChild(zw1Var.X);
                if (indexOfChild != -1) {
                    pr5 D4 = zw1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    zw1Var.L2 = D4;
                    D4.d = 10000L;
                    D4.n(zw1Var.getParentActivity().getResources().getDrawable(2131232826).mutate());
                    zw1Var.L2.v(on6.M0(2131753748, null));
                } else {
                    return;
                }
            }
            int childCount = zw1Var.D0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = zw1Var.D0.getChildAt(i);
                if ((childAt instanceof bf2) && (messageObject = (bf2Var = (bf2) childAt).getMessageObject()) != null && ug7.Q4(messageObject.k) && (l = bf2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !zw1Var.L2.c0) {
                    ImageReceiver photoImage = bf2Var.getPhotoImage();
                    float A7 = zw1Var.A7(bf2Var, photoImage.P0);
                    float f = photoImage.R0;
                    View view = (View) bf2Var.getParent();
                    float A72 = zw1Var.A7(bf2Var, -bf2Var.getTop());
                    if (A7 <= cm.M(80.0f)) {
                        continue;
                    } else if ((A7 + f) - A72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        zw1Var.mc = bf2Var;
                        pr5 pr5Var2 = zw1Var.L2;
                        pr5Var2.u0 = new jp1(zw1Var, (byte) 10);
                        pr5Var2.y(zw1Var.z7(bf2Var, bf2Var.getNoSoundIconCenterX()), A7, true);
                        hwa.C(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void p1(bf2 bf2Var, int i) {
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
        ug7 messageObject = bf2Var.getMessageObject();
        boolean z2 = false;
        cw1 cw1Var = null;
        cw1 cw1Var2 = null;
        File file = null;
        cw1 cw1Var3 = null;
        cw1 cw1Var4 = null;
        if (i == 19) {
            k21 k21Var = this.a.Fc;
            if (k21Var != null) {
                k21Var.a(true);
            }
            zw1 zw1Var = this.a;
            if (bf2Var.getMessageObject() != null) {
                cw1Var2 = new cw1(this, bf2Var, (byte) 2);
            }
            zw1Var.Fc = cw1Var2;
            zw1 zw1Var2 = this.a;
            final k21 k21Var2 = zw1Var2.Fc;
            final Activity parentActivity = zw1Var2.getParentActivity();
            final f6c resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            k21Var2.d();
            k21Var2.b = new to0(atomicBoolean, (byte) 0);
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
            final String b = xo0.b(messageObject);
            TLRPC.Chat M02 = ep7.s1(ztc.w0).M0(Long.valueOf(-messageObject.a1()));
            if (M02 != null && dg2.V(M02)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            np0.e(messageObject, new yvc(atomicBoolean, k21Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final k21 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final f6c g;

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
                        f6c f6cVar = this.g;
                        if (z3) {
                            xo0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, f6cVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            xo0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, f6cVar);
                        }
                    }
                }
            }, new no0(atomicBoolean, k21Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = g31.a;
            org.telegram.messenger.a.q();
            l21.u(this.a.getParentActivity(), g31.g);
        } else if (i == 84) {
            this.a.Oa(bf2Var);
        } else if (i == 80) {
            zw1 zw1Var3 = this.a;
            qn qnVar = jy8.K1;
            if (zw1Var3.getParentActivity() != null) {
                zw1Var3.showDialog(new jy8(zw1Var3.getContext(), zw1Var3.getCurrentAccount(), messageObject, zw1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                b22 b22Var = this.a.f4;
                if (b22Var != null) {
                    String str = webPage2.url;
                    yh4 yh4Var = b22Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(yh4Var.a) || uptimeMillis - yh4Var.b >= 1000) {
                        yh4Var.a = str;
                        yh4Var.b = uptimeMillis;
                        b22Var.a(messageObject, "open_iv", null, null, false);
                    }
                }
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity == null || launchActivity.O() == null || LaunchActivity.L1.O().k(messageObject) == null) {
                    this.a.createArticleViewer(false).L(messageObject, null, null, null);
                }
            }
        } else if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = ep7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            zw1 zw1Var4 = this.a;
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
                zw1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File i1 = cm.i1();
                    i1.mkdirs();
                    file = new File(i1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                zw1Var4.showDialog(new an8(zw1Var4, null, user2, null, file, om8.i(str2, false), str4, str5, zw1Var4.Ka));
            } catch (Exception e) {
                pj4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new zw1(ny6.i(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = ep7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    M0 = messageObject.Z1.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = cyb.i(new StringBuilder("+"), user.phone, om8.g());
                } else {
                    String str6 = ug7.o1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = om8.g().f(str6);
                    } else {
                        M0 = on6.M0(2131747438, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new yx2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.v4()) {
                this.a.ca(messageObject, false, false);
                if (messageObject.T0 != null) {
                    k21 k21Var3 = this.a.Fc;
                    if (k21Var3 != null) {
                        k21Var3.a(true);
                    }
                    zw1 zw1Var5 = this.a;
                    if (bf2Var.getMessageObject() != null) {
                        cw1Var3 = new cw1(this, bf2Var, (byte) 4);
                    }
                    zw1Var5.Fc = cw1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    zw1 zw1Var6 = this.a;
                    l21.t(parentActivity2, parse, true, false, false, zw1Var6.Fc, null, false, zw1Var6.getMessagesController().q4.K2.f, false, false);
                    return;
                }
                return;
            }
            TLRPC.WebPage Z1 = messageObject.Z1();
            if (Z1 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
                Z1 = messageMedia2.webpage;
            }
            TLRPC.WebPage webPage3 = Z1;
            if (webPage3 != null) {
                if (webPage3.attributes != null) {
                    for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                        if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                            storyItem.dialogId = gl3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.f1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, dob.a(this.a.D0));
                            return;
                        }
                    }
                }
                if (!this.a.xa(webPage3.url, bf2Var, null, messageObject.f1(), 2)) {
                    k21 k21Var4 = this.a.Fc;
                    if (k21Var4 != null) {
                        k21Var4.a(true);
                    }
                    zw1 zw1Var7 = this.a;
                    if (bf2Var.getMessageObject() != null) {
                        cw1Var4 = new cw1(this, bf2Var, (byte) 5);
                    }
                    zw1Var7.Fc = cw1Var4;
                    l21.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Fc, null, false, true, false, false);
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
                k21 k21Var5 = this.a.Fc;
                if (k21Var5 != null) {
                    k21Var5.a(true);
                }
                zw1 zw1Var8 = this.a;
                if (bf2Var.getMessageObject() != null) {
                    cw1Var = new cw1(this, bf2Var, (byte) 3);
                }
                zw1Var8.Fc = cw1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (l47.d0(i2).q0(group) == null) {
                        this.a.Fc.d();
                        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.Fc.b = new ce(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new wa1((byte) 1, this, z2)), (byte) 22);
                        return;
                    }
                }
                l21.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.Fc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final boolean q0(defpackage.bf2 r41, org.telegram.tgnet.TLRPC.PollAnswer r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw1.q0(bf2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
        e(bf2Var, z, false, z2);
    }

    @Override
    public final void r() {
        this.a.Jc();
    }

    @Override
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            zw1 zw1Var = this.a;
            f14.D0(zw1Var, ug7Var, zw1Var.mb, str2, str3, str4, str, i, i2, -1, zw1Var.b8());
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        fw1 fw1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && l21.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        zw1 zw1Var = this.a;
        b22 b22Var = zw1Var.f4;
        if (b22Var != null) {
            b22Var.b(bf2Var.getMessageObject(), str);
        }
        k21 k21Var = zw1Var.Fc;
        if (k21Var != null) {
            k21Var.a(true);
        }
        if (bf2Var.getMessageObject() == null) {
            fw1Var = null;
        } else {
            fw1Var = new fw1(this, bf2Var);
        }
        zw1Var.Fc = fw1Var;
        if (!z2 && !l21.g(parse, false, null)) {
            ek.o0(zw1Var, str, true, true, true, !z2, zw1Var.Fc, webPage, zw1Var.Ka);
        } else {
            l21.t(zw1Var.getParentActivity(), parse, true, true, false, zw1Var.Fc, null, false, true, false, false);
        }
    }

    @Override
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        zw1 zw1Var = this.a;
        if (!muc.w(zw1Var.f)) {
            TLRPC.Chat chat = zw1Var.e;
            if (chat != null && !dg2.V(chat) && (C0 = zw1Var.getMessagesController().C0(zw1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = zw1Var.u4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return on6.M0(2131743544, null);
            }
        }
        return null;
    }

    @Override
    public final void t0(bf2 bf2Var, long j) {
        Bundle i = ny6.i(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(i, eVar, bf2Var.getMessageObject(), null)) {
            eVar.presentFragment(new zw1(i));
        }
    }

    @Override
    public final void t1(bf2 bf2Var) {
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final boolean u0(bf2 bf2Var) {
        int i;
        ug7 messageObject;
        TLRPC.Message message;
        if (bf2Var != null) {
            zw1 zw1Var = this.a;
            if (zw1Var.getParentActivity() != null) {
                i = ((e) zw1Var).currentAccount;
                if (ep7.s1(i).E4() && (messageObject = bf2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.L2 || message.translatedRichMessage == null) {
                        return messageObject.u(zw1Var.e);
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
    public final boolean u1() {
        zw1 zw1Var = this.a;
        if (zw1Var.p1.getKeyboardHeight() + zw1Var.Ua >= cm.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void v(bf2 bf2Var, float f, float f2) {
        zw1 zw1Var = this.a;
        zw1Var.e6(bf2Var, false, false, f, f2, true, false, false);
        zw1Var.D0.getClass();
        zw1Var.Lc(RecyclerView.U(bf2Var));
    }

    @Override
    public final int v0() {
        zw1 zw1Var = this.a;
        xs1 xs1Var = zw1Var.D0;
        if (xs1Var == null) {
            return 0;
        }
        return (xs1Var.getMeasuredHeight() - zw1Var.D0.getPaddingBottom()) - ((int) zw1Var.V9);
    }

    @Override
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        ug7 messageObject = bf2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = hs0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            zw1 zw1Var = this.a;
            if (b == 1) {
                long n = gl3.n(message.from_id);
                xid xidVar = new xid(this, message, (byte) 1);
                Pattern pattern = ek.a;
                Activity parentActivity = zw1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = on6.M0(2131743907, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = cm.V2(on6.a0(null, null, 2131743906, ep7.s1(ztc.w0).A1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                m7c.X(editText, j6c.A6, null);
                editText.setHint(on6.M0(2131743905, null));
                m7c.D(editText, j6c.B6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(j6c.Q(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new vj(parentActivity)});
                if (on6.a0) {
                    i3 = cm.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = cm.M(8.0f);
                if (on6.a0) {
                    M = 0;
                } else {
                    M = cm.M(24.0f);
                }
                editText.setPadding(i3, M2, M, cm.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(on6.M0(2131751563, null), new n(xidVar, editText, (byte) 4));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                eeVar.R = new sf(editText, (byte) 0);
                frameLayout.addView(editText, zdf.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                cm.g3(new b1(editText, (byte) 13), 100L);
                zw1Var.showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) zw1Var).currentAccount;
                    boolean A = dg2.A(i, zw1Var.e, 24);
                    if (A) {
                        i2 = ((e) zw1Var).currentAccount;
                        dg2.A(i2, zw1Var.e, 5);
                    }
                    gh ghVar = new gh(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    zw1Var.y5(ghVar, jk.m(starsAmount), !A);
                }
            } else if (b == 3) {
                zw1Var.e6(bf2Var, true, false, bf2Var.getLastTouchX(), bf2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                zw1Var.j2.k(messageObject.b2(), true);
            }
        }
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        uo7 uo7Var;
        Integer num;
        qy5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        zw1 zw1Var = this.a;
        if (isEmpty) {
            i = ((e) zw1Var).currentAccount;
            z09 z09Var = new z09(zw1Var, i, user, null, null, zw1Var.Ka);
            bf2Var.getLocationOnScreen(new int[2]);
            z09Var.p2 = bf2Var.getNameStatusX();
            z09Var.q2 = bf2Var.getNameStatusY();
            z09Var.t2 = bf2Var.getScaleX();
            z09Var.r2 = bf2Var.getLeft();
            z09Var.s2 = bf2Var.getTop();
            z09Var.u2 = bf2Var;
            int f = muc.f(user);
            if (f >= 7) {
                i2 = ((e) zw1Var).currentAccount;
                vo7 vo7Var = ep7.s1(i2).K3;
                if (vo7Var != null) {
                    uo7Var = vo7Var.d(f);
                } else {
                    uo7Var = null;
                }
                if (uo7Var != null) {
                    num = Integer.valueOf(uo7Var.f());
                } else {
                    num = null;
                }
                z09Var.o2 = num;
            } else {
                z09Var.o2 = Integer.valueOf(zw1Var.getThemedColor(j6c.l8[f]));
            }
            pm pmVar = bf2Var.Pa;
            if (pmVar != null && (pmVar.f[0] instanceof rm)) {
                z09Var.t2 *= 0.95f;
                if (document != null) {
                    xf0 xf0Var = new xf0(zw1Var.getParentActivity());
                    oyb d = av3.d(document.thumbs, j6c.g6, 0.2f, false);
                    TLRPC.PhotoSize x = kj4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = qy5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && ug7.P2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = qy5.b(document);
                        str2 = "160_160";
                    }
                    qy5 qy5Var = b;
                    String str3 = str2;
                    xf0Var.setLayerNum(7);
                    xf0Var.setRoundRadius(cm.M(4.0f));
                    xf0Var.k(qy5Var, str3, qy5.c(x, document), "140_140", d, document);
                    if (ug7.G4(document)) {
                        Integer num2 = z09Var.o2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = zw1Var.getThemedColor(j6c.p6);
                        }
                        xf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        z09Var.w2 = ug7.j1(document);
                    } else {
                        z09Var.w2 = ug7.j1(document);
                    }
                    z09Var.v2 = xf0Var;
                    z09Var.y2 = true;
                }
            }
            zw1Var.showDialog(z09Var);
            return;
        }
        l21.u(zw1Var.getParentActivity(), "https://" + zw1Var.getMessagesController().S2 + "/nft/" + str);
    }

    @Override
    public final boolean y0(long j) {
        TLRPC.ChatFull N0;
        zw1 zw1Var = this.a;
        TLRPC.Chat chat = zw1Var.e;
        if (chat == null || dg2.V(chat)) {
            return false;
        }
        ep7 messagesController = zw1Var.getMessagesController();
        long j2 = zw1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        cu6 cu6Var = (cu6) messagesController.v1.f(j2);
        if (cu6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) cu6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void y1() {
        f6c f6cVar;
        zw1 zw1Var = this.a;
        if (zw1Var.p1 != null && zw1Var.getParentActivity() != null) {
            Context context = zw1Var.p1.getContext();
            f6cVar = ((e) zw1Var).resourceProvider;
            bp5.U0(context, zw1Var, f6cVar, null);
        }
    }

    @Override
    public final void z(bf2 bf2Var) {
        ug7 messageObject;
        if (bf2Var != null && (messageObject = bf2Var.getMessageObject()) != null && messageObject.k != null) {
            int f1 = messageObject.f1();
            zw1 zw1Var = this.a;
            if (zw1Var.Bc != f1 || zw1Var.Cc != 7) {
                TLRPC.InputPeer j1 = zw1Var.getMessagesController().j1(ug7.B0(messageObject.k));
                TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
                getrichmessage.peer = j1;
                getrichmessage.id = f1;
                k21 k21Var = zw1Var.Fc;
                if (k21Var != null) {
                    k21Var.a(true);
                    zw1Var.Fc = null;
                }
                fs1 fs1Var = new fs1(zw1Var, f1, bf2Var, (byte) 2);
                fs1Var.b = new bl1(zw1Var, r3, (byte) 14);
                zw1Var.Fc = fs1Var;
                fs1Var.d();
                int[] iArr = {zw1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new tc((byte) 0), new so1(zw1Var, fs1Var, iArr, bf2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final boolean z1(cn cnVar) {
        TLRPC.InputStickerSet j1;
        int i;
        zw1 zw1Var = this.a;
        if (!zw1Var.getMessagesController().N3() && cnVar != null && !cnVar.standard) {
            long documentId = cnVar.getDocumentId();
            TLRPC.Document document = cnVar.document;
            if (document == null) {
                i = ((e) zw1Var).currentAccount;
                document = rm.e(i, documentId);
            }
            if (document != null && (j1 = ug7.j1(document)) != null) {
                l47.d0(ztc.w0).n0(j1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j1);
                h44 h44Var = new h44(zw1Var, zw1Var.getParentActivity(), zw1Var.Ka, arrayList);
                z34 z34Var = h44Var.o1;
                z34Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(z34Var);
                z34Var.r = imageReceiver;
                if (z34Var.d) {
                    imageReceiver.H();
                }
                z34Var.s = true;
                z34Var.w.e(true, 1.0f);
                z34Var.r.Y(qy5.b(document), "140_140", qy5.c(kj4.x(document.thumbs, 90, false, null, false), document), "140_140", av3.d(document.thumbs, j6c.g6, 0.2f, true), 0L, null, null, 0);
                z34Var.r.l0(7);
                ImageReceiver imageReceiver2 = z34Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = z34Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.o0(z34Var);
                boolean b8 = zw1Var.b8();
                h44Var.j0 = b8;
                h44Var.h = b8;
                zw1Var.showDialog(h44Var);
                return true;
            }
        }
        return false;
    }
}
