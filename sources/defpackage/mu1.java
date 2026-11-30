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
public final class mu1 implements yb2 {
    public final cv1 a;

    public mu1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override
    public final void A(ec2 ec2Var) {
        y57 messageObject;
        if (ec2Var != null && (messageObject = ec2Var.getMessageObject()) != null && messageObject.k != null) {
            int e1 = messageObject.e1();
            cv1 cv1Var = this.a;
            if (cv1Var.mc != e1 || cv1Var.nc != 7) {
                TLRPC.InputPeer j1 = cv1Var.getMessagesController().j1(y57.B0(messageObject.k));
                TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
                getrichmessage.peer = j1;
                getrichmessage.id = e1;
                m01 m01Var = cv1Var.qc;
                if (m01Var != null) {
                    m01Var.a(true);
                    cv1Var.qc = null;
                }
                fq1 fq1Var = new fq1(cv1Var, e1, ec2Var, (byte) 2);
                fq1Var.b = new lj1(cv1Var, r3, (byte) 14);
                cv1Var.qc = fq1Var;
                fq1Var.d();
                int[] iArr = {cv1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new hc((byte) 0), new rm1(cv1Var, fq1Var, iArr, ec2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final void A0(ec2 ec2Var, boolean z) {
        f(ec2Var, z, true, false);
    }

    @Override
    public final boolean A1(gm gmVar) {
        TLRPC.InputStickerSet i1;
        int i;
        cv1 cv1Var = this.a;
        if (!cv1Var.getMessagesController().M3() && gmVar != null && !gmVar.standard) {
            long documentId = gmVar.getDocumentId();
            TLRPC.Document document = gmVar.document;
            if (document == null) {
                i = ((e) cv1Var).currentAccount;
                document = vl.e(i, documentId);
            }
            if (document != null && (i1 = y57.i1(document)) != null) {
                ot6.d0(pdc.t0).n0(i1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(i1);
                uy3 uy3Var = new uy3(cv1Var, cv1Var.getParentActivity(), cv1Var.Ca, arrayList);
                my3 my3Var = uy3Var.p1;
                my3Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(my3Var);
                my3Var.w = imageReceiver;
                if (my3Var.d) {
                    imageReceiver.I();
                }
                my3Var.x = true;
                my3Var.y.e(true, 1.0f);
                my3Var.w.Z(io5.b(document), "140_140", io5.c(tc4.x(document.thumbs, 90, false, null, false), document), "140_140", vp3.d(document.thumbs, pqb.m6, 0.2f, true), 0L, null, null, 0);
                my3Var.w.m0(7);
                ImageReceiver imageReceiver2 = my3Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = my3Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(my3Var);
                boolean X7 = cv1Var.X7();
                uy3Var.i0 = X7;
                uy3Var.n = X7;
                cv1Var.showDialog(uy3Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void C0(defpackage.ec2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu1.C0(ec2):void");
    }

    @Override
    public final boolean E(defpackage.ec2 r38, org.telegram.tgnet.TLRPC.TodoItem r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu1.E(ec2, org.telegram.tgnet.TLRPC$TodoItem):boolean");
    }

    @Override
    public final void F(ec2 ec2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (ec2Var != null && document != null) {
            cv1 cv1Var = this.a;
            if (cv1Var.getParentLayout() != null && W1(ec2Var)) {
                boolean J3 = y57.J3(document);
                ec2Var.setScrimBlockBounds(rectF);
                gv5 K = gv5.K(cv1Var, ec2Var);
                if (J3) {
                    i = 2131745631;
                } else {
                    i = 2131745651;
                }
                K.b(2131232122, sc6.M0(i, null), new qn1(this, ec2Var, document, (byte) 6), false);
                K.p = new xt1(ec2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final void F1(ec2 ec2Var, TLObject tLObject, boolean z) {
        vl5 vl5Var;
        int i;
        long j;
        int i2;
        vl5 vl5Var2;
        cv1 cv1Var = this.a;
        if (cv1Var.getParentActivity() != null && tLObject != null) {
            vl5Var = ((e) cv1Var).parentLayout;
            if (vl5Var != null) {
                vl5Var2 = ((e) cv1Var).parentLayout;
                if (((ActionBarLayout) vl5Var2).w()) {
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
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232586, 2, cv1Var.getResourceProvider(), cv1Var.getParentActivity());
                nrb.h(pqb.G8, cv1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                a8 a8Var = new a8(cv1Var.getParentActivity(), false, false);
                a8Var.j(sc6.M0(2131747530, null), 2131232096, null);
                a8Var.setMinimumWidth(160);
                a8Var.setOnClickListener(new t81(this, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(cv1Var.getParentActivity(), false, false);
                a8Var2.j(sc6.M0(2131746381, null), 2131232052, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, ec2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                cv1 cv1Var2 = new cv1(bundle);
                cv1Var2.ha = true;
                cv1Var.presentFragmentAsPreviewWithMenu(cv1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                cv1Var.o5();
                return;
            }
            if (z2) {
                chat = (TLRPC.Chat) tLObject;
            }
            if (fd2.V(chat)) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject;
                i = ((e) cv1Var).currentAccount;
                long j2 = -chat2.id;
                if (chat2.min) {
                    j = 0;
                } else {
                    j = chat2.access_hash;
                }
                i2 = ((e) cv1Var).currentAccount;
                db4 db4Var = new db4(j2, j, 0, "open_channel", null, "channel_rec", null, ab4.g(i2), Utilities.b.nextLong());
                String i3 = ab4.i(i);
                if (i3 != null) {
                    ab4.e.postRunnable(new ta4(i3, db4Var, (byte) 0));
                }
            }
            cv1Var.presentFragment(new cv1(bundle));
        }
    }

    @Override
    public final void G(ec2 ec2Var) {
        y57 messageObject = ec2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.f6(true);
        cv1 cv1Var = this.a;
        cv1Var.getMessagesStorage().Z1(y57.B0(messageObject.k), messageObject.k);
        cv1Var.getMessagesController().j4.g(messageObject, true, false);
        f(ec2Var, true, false, true);
    }

    @Override
    public final boolean G0(ec2 ec2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        TLRPC.Peer peer;
        int i;
        TLRPC.Peer peer2;
        int i2;
        boolean l3 = y57.l3(ec2Var.getMessageObject().k);
        cv1 cv1Var = this.a;
        if (l3) {
            TLRPC.Message message = ec2Var.getMessageObject().k;
            if (message != null) {
                peer2 = message.from_id;
            } else {
                peer2 = null;
            }
            long n = fg3.n(peer2);
            e31 b0 = e31.b0(cv1Var);
            i2 = ((e) cv1Var).currentAccount;
            b0.Q(2131624115, 36, gl.T2(sc6.a0(null, null, 2131743732, fg3.k(i2, n)))).k(true);
            return false;
        } else if (!ec2Var.getMessageObject().q()) {
            TLRPC.Message message2 = ec2Var.getMessageObject().k;
            if (message2 != null) {
                peer = message2.from_id;
            } else {
                peer = null;
            }
            long n2 = fg3.n(peer);
            e31 b02 = e31.b0(cv1Var);
            i = ((e) cv1Var).currentAccount;
            b02.Q(2131624115, 36, gl.T2(sc6.a0(null, null, 2131743733, fg3.k(i, n2)))).k(true);
            return false;
        } else if (!cv1Var.getUserConfig().p()) {
            e31.b0(cv1Var).Q(2131624213, 36, gl.O2(sc6.M0(2131743709, null), -1, 2, new vt1(this, (byte) 9), null)).k(true);
            return false;
        } else {
            final long M = fd2.M(cv1Var.e, cv1Var.r8, true);
            final eaa sendMessagesHelper = cv1Var.getSendMessagesHelper();
            final y57 messageObject = ec2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(y57.B0(messageObject.k)), Integer.valueOf(messageObject.e1()), Integer.valueOf(todoItem.id));
            sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
            TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
            tL_messages_toggleTodoCompleted.msg_id = messageObject.e1();
            tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(y57.B0(messageObject.k));
            if (z) {
                tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
            } else {
                tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    eaa eaaVar = eaa.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final rg7 messagesStorage = eaaVar.getMessagesStorage();
                        y57 y57Var = messageObject;
                        final long B0 = y57.B0(y57Var.k);
                        final int e1 = y57Var.e1();
                        final int i3 = todoItem.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        dp3 dp3Var = messagesStorage.a;
                        final long j = M;
                        dp3Var.c(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.xf7.run():void");
                            }
                        });
                        eaaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    }
                    gl.d3(new c74(eaaVar, hash, z2, (byte) 3));
                }
            });
            return true;
        }
    }

    @Override
    public final void G1(ec2 ec2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = ec2Var.getCurrentUser();
        cv1 cv1Var = this.a;
        if (gl.D1(cv1Var.getParentActivity()) && (chat = cv1Var.e) != null && currentUser != null && !fd2.V(chat)) {
            ce7 messagesController = cv1Var.getMessagesController();
            long j = cv1Var.e.id;
            long j2 = currentUser.id;
            ej6 ej6Var = (ej6) messagesController.q1.f(j);
            if (ej6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) ej6Var.f(j2);
            e(ec2Var, chatParticipant);
        }
    }

    @Override
    public final void H(defpackage.ec2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu1.H(ec2, int, float, float, boolean):void");
    }

    @Override
    public final void I0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        cv1 cv1Var = this.a;
        if (!cv1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ujb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (cv1Var.getParentActivity() != null) {
                if (cv1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    pr1 pr1Var = cv1Var.a0;
                    y57 messageObject = ec2Var.getMessageObject();
                    y57 messageObject2 = ec2Var.getMessageObject();
                    eq1 eq1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    m01 m01Var = cv1Var.qc;
                    if (m01Var != null) {
                        m01Var.a(true);
                        cv1Var.qc = null;
                    }
                    if (str != null && ec2Var.getMessageObject() != null) {
                        eq1Var = new eq1(cv1Var, ec2Var.getMessageObject().e1(), str, ec2Var, (byte) 1);
                        cv1Var.qc = eq1Var;
                    } else {
                        cv1Var.qc = null;
                    }
                    pr1Var.u0(keyboardButtonProto, messageObject, messageObject2, eq1Var);
                }
            }
        }
    }

    @Override
    public final void I1(ec2 ec2Var) {
        y57 messageObject = ec2Var.getMessageObject();
        cv1 cv1Var = this.a;
        cv1Var.v5 = messageObject;
        cv1Var.C7();
    }

    @Override
    public final void J0(ec2 ec2Var) {
        int i;
        int i2;
        br1 br1Var;
        y57 primaryMessageObject = ec2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            cv1 cv1Var = this.a;
            yq1 yq1Var = cv1Var.A0;
            if (yq1Var != null && (br1Var = cv1Var.C0) != null && br1Var.y < 0) {
                for (int childCount = yq1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = cv1Var.A0.getChildAt(childCount);
                    cv1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (childAt instanceof ec2) {
                            if (((ec2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = cv1Var.h7(childAt);
                                break;
                            }
                        } else if (childAt instanceof fl1) {
                            i2 = cv1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            cv1Var.Yc(primaryMessageObject, false);
            jh5 jh5Var = cv1Var.P1;
            if (jh5Var != null) {
                jh5Var.f(true);
            }
            if (i >= 0 && ec2Var.getCurrentMessagesGroup() == null) {
                cv1Var.C0.g1(i, i2);
            }
        }
    }

    @Override
    public final fg8 J1() {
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
    public final void K0(ec2 ec2Var, float f, float f2) {
        this.a.X5(ec2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void K1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new sk2(str2, str, false), 0, spannableString.length(), 33);
        gl.g(spannableString);
        e31.b0(this.a).i(sc6.M0(2131751979, null)).j();
    }

    @Override
    public final void L(ec2 ec2Var, CharacterStyle characterStyle, boolean z) {
        vz1 vz1Var;
        String str;
        cv1 cv1Var = this.a;
        if (!z && (vz1Var = cv1Var.c4) != null) {
            y57 messageObject = ec2Var.getMessageObject();
            if (characterStyle instanceof abc) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof lp4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            vz1Var.b(messageObject, str);
        }
        cv1Var.l6(characterStyle, z, ec2Var.getMessageObject(), ec2Var);
    }

    @Override
    public final boolean L1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu1.L1(long):boolean");
    }

    @Override
    public final boolean M() {
        cv1 cv1Var = this.a;
        if (!cec.B(cv1Var.f) && !cec.D(cv1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final String M0(ec2 ec2Var) {
        cv1 cv1Var;
        int i;
        if (ec2Var.getMessageObject() != null && (i = (cv1Var = this.a).mc) != 0 && i == ec2Var.getMessageObject().e1() && cv1Var.nc == 3) {
            return cv1Var.pc;
        }
        return null;
    }

    @Override
    public final void M1(ec2 ec2Var, q58 q58Var) {
        TLRPC.Message message;
        if (ec2Var == null) {
            q58Var.run();
            return;
        }
        y57 messageObject = ec2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.n4() || messageObject.Y2()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        q58Var.run();
    }

    @Override
    public final int N() {
        return this.a.g4;
    }

    @Override
    public final void N0(ec2 ec2Var) {
        float f;
        if (ec2Var.getMessageObject().y3()) {
            Q0();
            return;
        }
        cv1 cv1Var = this.a;
        if (!cv1Var.A3 && cv1Var.A0 != null && cv1Var.getParentActivity() != null && cv1Var.fragmentView != null) {
            if (cv1Var.J2 == null) {
                int indexOfChild = cv1Var.m1.indexOfChild(cv1Var.U);
                if (indexOfChild != -1) {
                    jh5 w4 = cv1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    cv1Var.J2 = w4;
                    w4.u(sc6.M0(2131749075, null));
                } else {
                    return;
                }
            }
            y57 messageObject = ec2Var.getMessageObject();
            if (messageObject != null) {
                TLRPC.User currentUser = ec2Var.getCurrentUser();
                if (currentUser != null && currentUser.id == 0) {
                    f = (ec2Var.getMeasuredHeight() - Math.max(0, ec2Var.getBottom() - ((View) ec2Var.getParent()).getMeasuredHeight())) - gl.M(50.0f);
                } else {
                    float M = gl.M(22.0f);
                    if (!messageObject.O3() && ec2Var.w9 && ec2Var.h9 != null) {
                        f = gl.M(20.0f) + M;
                    } else {
                        f = M;
                    }
                }
                if (cv1Var.w7(ec2Var, f) > gl.M(80.0f)) {
                    cv1Var.J2.x(cv1Var.v7(ec2Var, ec2Var.getForwardNameCenterX()), cv1Var.w7(ec2Var, f) - gl.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void N1(ec2 ec2Var) {
        y57 messageObject = ec2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.X5();
            messageObject.M1 = true;
            ec2Var.J1();
            ec2Var.requestLayout();
            this.a.D0.M(messageObject, false, false);
        }
    }

    @Override
    public final void O(ec2 ec2Var) {
        y57 primaryMessageObject = ec2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.Yc(primaryMessageObject, false);
    }

    @Override
    public final int P(ec2 ec2Var) {
        zi8 zi8Var;
        cv1 cv1Var = this.a;
        if (cv1Var.td.f && (zi8Var = cv1Var.zd) != null && zi8Var.n == ec2Var && zi8Var.a.getWidth() > 0) {
            return cv1Var.zd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final boolean P0(ec2 ec2Var, TL_iv.PageBlock pageBlock) {
        y57 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (ec2Var != null && pageBlock != null) {
            cv1 cv1Var = this.a;
            if (cv1Var.getParentActivity() != null && (messageObject = ec2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    lm9 lm9Var = (lm9) arrayList2.get(i);
                    if (lm9Var instanceof ym9) {
                        arrayList.add(((ym9) lm9Var).r0);
                    } else if (lm9Var instanceof kn9) {
                        arrayList.add(((kn9) lm9Var).r0);
                    } else if (lm9Var instanceof qm9) {
                        ArrayList arrayList3 = ((qm9) lm9Var).Y;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((fm9) obj).b);
                        }
                    } else if (lm9Var instanceof cn9) {
                        ArrayList arrayList4 = ((cn9) lm9Var).Y;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((fm9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.T1(null, cv1Var, null);
                    return q0.m1(null, null, null, null, null, null, null, indexOf, new tt1(cv1Var, arrayList), null, 0L, 0L, 0L, true, new st1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final void Q(ec2 ec2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        cv1 cv1Var = this.a;
        if (cv1Var.getParentActivity() != null) {
            if (cv1Var.va == null) {
                r39 r39Var = new r39(cv1Var.getParentActivity());
                cv1Var.va = r39Var;
                cv1Var.m1.addView(r39Var, que.e(-1, -1, 48));
            }
            r39 r39Var2 = cv1Var.va;
            HashMap hashMap = r39Var2.a;
            ArrayList arrayList = r39Var2.c;
            arrayList.clear();
            int i = r39Var2.d;
            pdc h = pdc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = ot6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && ce7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = ce7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !fg3.B(j3)) {
                        if (fg3.D(dialog.id)) {
                            TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !cec.v(X1) && !cec.z(X1) && !cec.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !fd2.r0(M0) && ((!M0.gigagroup || fd2.N(M0)) && (!fd2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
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
            String b = r39.b(ec2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && fg3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                q39 q39Var = new q39(r39Var2, ec2Var, arrayList5, new v19(r39Var2, b, (byte) 8));
                q39Var.setBounds(0, 0, r39Var2.getMeasuredWidth(), r39Var2.getMeasuredHeight());
                q39Var.setCallback(r39Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, q39Var);
                }
            }
        }
    }

    @Override
    public final void Q0() {
        cv1 cv1Var = this.a;
        cv1Var.h6();
        UndoView undoView = cv1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, cv1Var.l6, null);
    }

    @Override
    public final boolean R1(y57 y57Var) {
        return !this.a.s.containsKey(y57Var);
    }

    @Override
    public final lv1 S() {
        return this.a.Gc;
    }

    @Override
    public final void T(y57 y57Var) {
        this.a.s.put(y57Var, Boolean.TRUE);
    }

    @Override
    public final void T1(ec2 ec2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        y57 messageObject;
        if (chat == null) {
            return;
        }
        cv1 cv1Var = this.a;
        aVar = ((e) cv1Var).actionBar;
        if (!aVar.z() && !cv1Var.b8()) {
            if (!z && chat.signature_profiles && (messageObject = ec2Var.getMessageObject()) != null && y57.B0(messageObject.k) != 1271266957) {
                cv1Var.Ea(fg3.n(messageObject.k.from_id));
                return;
            } else {
                j(ec2Var, chat, i, z);
                return;
            }
        }
        cv1Var.Ra(ec2Var, f, f2, true);
    }

    @Override
    public final void U(ec2 ec2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        fq1 fq1Var;
        int i;
        vf7 vf7Var;
        y57 messageObject = ec2Var.getMessageObject();
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            cv1 cv1Var = this.a;
            m01 m01Var = cv1Var.qc;
            if (m01Var != null) {
                m01Var.a(true);
                cv1Var.qc = null;
            }
            if (ec2Var.getMessageObject() == null) {
                cv1Var.qc = null;
                fq1Var = null;
            } else {
                fq1Var = new fq1(cv1Var, ec2Var.getMessageObject().e1(), ec2Var, (byte) 1);
                cv1Var.qc = fq1Var;
            }
            i = ((e) this.a).currentAccount;
            wza v = wza.v(i, false);
            Objects.requireNonNull(fq1Var);
            io1 io1Var = new io1(fq1Var, (byte) 8);
            Context context = LaunchActivity.H1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            kqb F = wza.F();
            if (messageObject != null && context != null) {
                long B0 = y57.B0(messageObject.k);
                int e1 = messageObject.e1();
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = ce7.s1(v.a).j1(B0);
                tL_inputInvoiceMessage.msg_id = e1;
                TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                JSONObject u = xw0.u(F, false);
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_payments_getPaymentForm.flags |= 1;
                }
                tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
                vf7Var = new vf7(v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new au0(v, messageObject, tL_inputInvoiceMessage, io1Var, (byte) 22)), (byte) 19);
            } else {
                vf7Var = null;
            }
            if (vf7Var != null) {
                fq1Var.b = vf7Var;
                fq1Var.d();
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
                    TLRPC.TL_message N5 = cv1.N5(message);
                    if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                        N5.attachPath = tL_messageExtendedMedia.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        N5.attachPath = message.attachPath;
                    }
                    N5.media = tL_messageExtendedMedia.media;
                    N5.noforwards = true;
                    arrayList.add(new y57(messageObject.K1, N5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer q0 = PhotoViewer.q0();
                cv1 cv1Var2 = this.a;
                q0.T1(null, cv1Var2, cv1Var2.Ca);
                PhotoViewer.q0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.fb);
            }
        }
    }

    @Override
    public final void U0(ec2 ec2Var) {
        cv1 cv1Var = this.a;
        if (!cv1Var.getMessagesController().g5()) {
            hd hdVar = new hd(3, null, cv1Var.getParentActivity());
            hdVar.q(200L);
            cv1Var.getMessagesController().R0(new ft(this, hdVar, ec2Var, (byte) 10));
            return;
        }
        if (ec2Var.getMessageObject() != null) {
            ec2Var.getMessageObject().t2 = Boolean.FALSE;
        }
        ec2Var.K3();
    }

    @Override
    public final void U1(ec2 ec2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        cv1 cv1Var = this.a;
        cv1Var.getSendMessagesHelper().m0(true, ec2Var.getMessageObject(), keyboardInlineButton, null, null, cv1Var);
    }

    @Override
    public final void V0(ec2 ec2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.n6(ec2Var, reactionCount, z, f, f2);
    }

    @Override
    public final boolean V1(ec2 ec2Var, final TLRPC.User user) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        yb0 b;
        int i2;
        tr1 tr1Var;
        sr1 sr1Var;
        if (!g()) {
            return false;
        }
        cv1 cv1Var = this.a;
        if (cv1Var.e != null && (((tr1Var = cv1Var.d1) == null || tr1Var.getVisibility() != 0) && ((sr1Var = cv1Var.T) == null || sr1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        TLRPC.Chat chat = cv1Var.e;
        if (chat != null && ((cv1Var.s4 == 0 || cv1Var.x4) && (!fd2.T(chat) || cv1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        ec0[] ec0VarArr = new ec0[r2 + 2 + r4];
        ec0VarArr[0] = ec0.d;
        ec0VarArr[1] = ec0.h;
        if (r2 != 0) {
            ec0VarArr[2] = ec0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            ec0VarArr[c] = ec0.r;
        }
        TLRPC.UserFull Y1 = cv1Var.getMessagesController().Y1(user.id);
        if (Y1 == null) {
            i = ((e) cv1Var).classGuid;
            b = yb0.b(user, i, ec0VarArr);
        } else {
            b = yb0.c(user, Y1, ec0VarArr);
            if (!si4.i(b)) {
                i2 = ((e) cv1Var).classGuid;
                b = yb0.b(user, i2, ec0VarArr);
            }
        }
        if (si4.i(b)) {
            si4.r().J((ViewGroup) cv1Var.fragmentView, cv1Var.Ca, b, new he(this, ec2Var, user, (byte) 15));
            return true;
        }
        gv5 K = gv5.K(cv1Var, ec2Var);
        K.b(2131232274, sc6.M0(2131747505, null), new Runnable(this) {
            public final mu1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                mu1 mu1Var = this.b;
                switch (b2) {
                    case 0:
                        mu1Var.o(user2, false);
                        return;
                    case 1:
                        mu1Var.c(user2);
                        return;
                    default:
                        mu1Var.a.Ca(user2);
                        return;
                }
            }
        }, false);
        K.b(2131232121, sc6.M0(2131745321, null), new qn1(this, ec2Var, user, (byte) 7), false);
        K.l(2131232230, sc6.M0(2131748355, null), new Runnable(this) {
            public final mu1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                mu1 mu1Var = this.b;
                switch (b2) {
                    case 0:
                        mu1Var.o(user2, false);
                        return;
                    case 1:
                        mu1Var.c(user2);
                        return;
                    default:
                        mu1Var.a.Ca(user2);
                        return;
                }
            }
        }, r2);
        K.l(2131232362, sc6.M0(2131753743, null), new Runnable(this) {
            public final mu1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                TLRPC.User user2 = user;
                mu1 mu1Var = this.b;
                switch (b2) {
                    case 0:
                        mu1Var.o(user2, false);
                        return;
                    case 1:
                        mu1Var.c(user2);
                        return;
                    default:
                        mu1Var.a.Ca(user2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -gl.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void W(ec2 ec2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        cv1 cv1Var = this.a;
        aVar = ((e) cv1Var).actionBar;
        boolean z = true;
        if (!aVar.z() && !cv1Var.b8()) {
            if (ec2Var != null && ec2Var.getMessageObject() != null && ec2Var.getMessageObject().q4()) {
                q1(ec2Var, 10);
                return;
            }
            if (!fd2.c0(cv1Var.e) && !cv1Var.j8()) {
                z = false;
            }
            o(user, z);
            return;
        }
        cv1Var.Ra(ec2Var, f, f2, true);
    }

    @Override
    public final boolean W1(ec2 ec2Var) {
        y57 messageObject;
        if (ec2Var == null) {
            messageObject = null;
        } else {
            messageObject = ec2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            cv1 cv1Var = this.a;
            if (cv1Var.g4 != 1 && !cv1Var.Z7() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void Y(int i) {
        CharSequence O2;
        int i2;
        SpannableStringBuilder T2;
        int i3;
        cv1 cv1Var = this.a;
        try {
            if (i == 0) {
                cv1Var.s5();
                ns1 ns1Var = cv1Var.O3;
                if (ns1Var != null) {
                    ns1Var.l(0L, 84, null, new vt1(this, (byte) 1));
                    cv1Var.O3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = sc6.x(cv1Var.getMessagesController().I3, true);
                if (cv1Var.getMessagesController().I3 > 0) {
                    i3 = ((e) cv1Var).currentAccount;
                    T2 = gl.T2(sc6.G(l5c.h(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) cv1Var).currentAccount;
                    T2 = gl.T2(sc6.G(l5c.h(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                e31.b0(cv1Var).G(2131624297, 6, T2).k(true);
                cv1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = sc6.x(cv1Var.getMessagesController().I3, true);
                e31 b0 = e31.b0(cv1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) gl.T2(sc6.G(cv1Var.getMessagesController().H3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    O2 = gl.O2(sc6.M0(2131743615, null), -1, 0, new vt1(this, (byte) 2), null);
                } else if (cv1Var.getMessagesController().I3 <= 0) {
                    O2 = "";
                } else {
                    O2 = gl.O2(sc6.a0(null, null, 2131743614, x2), -1, 0, new vt1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(O2);
                b0.getClass();
                d21 d21Var = new d21(b0.X(), b0.c);
                d21Var.g(2131624297, 36, 36, new String[0]);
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
                d21Var.b.setText(append2);
                d21Var.b.setSingleLine(false);
                d21Var.b.setMaxLines(6);
                b0.b(d21Var, 7000).k(true);
                yw0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void Y0(ec2 ec2Var) {
        y57 y57Var;
        long j;
        int i;
        ArrayList arrayList;
        df2 df2Var;
        t57 t57Var;
        int i2;
        cv1 cv1Var = this.a;
        r39 r39Var = cv1Var.va;
        if (r39Var != null) {
            HashMap hashMap = r39Var.a;
            q39 q39Var = (q39) hashMap.get(r39.b(ec2Var));
            w21 w21Var = null;
            if (q39Var != null) {
                y57Var = q39Var.F;
            } else {
                y57Var = null;
            }
            q39 q39Var2 = (q39) cv1Var.va.a.get(r39.b(ec2Var));
            if (q39Var2 != null && (i2 = q39Var2.S) != -1) {
                j = q39Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (y57Var != null && j != 0) {
                Activity parentActivity = cv1Var.getParentActivity();
                i = ((e) cv1Var).currentAccount;
                boolean z = false;
                if (!ij.h(parentActivity, i, j, false)) {
                    if (y57Var.c1() != 0 && (t57Var = (t57) cv1Var.P6.f(y57Var.c1())) != null) {
                        arrayList = t57Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = me4.t(y57Var);
                    }
                    if (j == pdc.h(pdc.t0).n) {
                        z = true;
                    }
                    long j2 = j;
                    df2 df2Var2 = new df2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        df2Var2.run();
                        df2Var = null;
                    } else {
                        df2Var = df2Var2;
                    }
                    w21Var = e31.v(cv1Var.getParentActivity(), cv1Var, null, 1, j2, 1, cv1Var.getThemedColor(pqb.wj), cv1Var.getThemedColor(pqb.yj), 5000, false, df2Var);
                    w21Var.k = true;
                    w21Var.k(w21Var.e instanceof h21);
                }
            }
            q39 q39Var3 = (q39) hashMap.get(r39.b(ec2Var));
            if (q39Var3 != null) {
                if (w21Var == null) {
                    q39Var3.S = -1;
                    q39Var3.d();
                    return;
                }
                a21 a21Var = w21Var.e;
                if (!(a21Var instanceof d21)) {
                    q39Var3.d();
                    return;
                }
                d21 d21Var = (d21) a21Var;
                q39Var3.X = d21Var;
                d21Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = q39Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(q39Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final boolean Z() {
        if (this.a.g4 == 0) {
            return true;
        }
        return false;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        cv1 cv1Var = this.a;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            CharSequence fieldText = pr1Var.getFieldText();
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
            String K = fd2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                cv1Var.a0.setFieldText(spannableStringBuilder);
                gl.e3(new vt1(this, (byte) 6), 200L);
            }
        }
    }

    @Override
    public final CharacterStyle a0(ec2 ec2Var) {
        cv1 cv1Var;
        int i;
        if (ec2Var.getMessageObject() != null && (i = (cv1Var = this.a).mc) != 0 && i == ec2Var.getMessageObject().e1() && cv1Var.nc == 1) {
            return cv1Var.oc;
        }
        return null;
    }

    @Override
    public final void a1(defpackage.ec2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu1.a1(ec2):void");
    }

    @Override
    public final void a2(ec2 ec2Var, float f, float f2) {
        y57 messageObject = ec2Var.getMessageObject();
        int i = messageObject.D;
        cv1 cv1Var = this.a;
        if (i == 16) {
            TLRPC.MessageAction messageAction = messageObject.k.action;
            int i2 = 0;
            if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(cv1Var.a()));
                ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    TLRPC.Peer peer = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(fg3.n(peer)));
                }
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                tL_inputGroupCallInviteMessage.msg_id = messageObject.e1();
                hd hdVar = new hd(3, null, cv1Var.getParentActivity());
                TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                getgroupcall.call = tL_inputGroupCallInviteMessage;
                getgroupcall.limit = cv1Var.getMessagesController().l4.E3.f();
                hdVar.setOnCancelListener(new gt0(this, cv1Var.getConnectionsManager().sendRequest(getgroupcall, new in0(this, hdVar, hashSet, tL_inputGroupCallInviteMessage, messageObject, (byte) 5)), (byte) 2));
                hdVar.q(600L);
                return;
            }
            TLRPC.User user = cv1Var.f;
            if (user != null) {
                boolean I4 = messageObject.I4();
                TLRPC.UserFull userFull = cv1Var.s8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                pnc.m(user, I4, i2, cv1Var.getParentActivity(), cv1Var.getMessagesController().Y1(cv1Var.f.id), cv1Var.getAccountInstance());
                return;
            }
            return;
        }
        cv1Var.X5(ec2Var, true, false, f, f2, messageObject.I3(), false, false);
    }

    @Override
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        cv1 cv1Var = this.a;
        aVar = ((e) cv1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) cv1Var).actionBar;
            if (!aVar2.z() && !cv1Var.b8()) {
                z = ((e) cv1Var).inPreviewMode;
                if (!z) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        cv1 cv1Var = this.a;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            CharSequence fieldText = pr1Var.getFieldText();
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
            String p = cec.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(me4.o(cec.k(user, false), " "));
                spannableString.setSpan(new abc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            cv1Var.a0.setFieldText(spannableStringBuilder);
            gl.e3(new vt1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final boolean c0() {
        boolean z;
        cv1 cv1Var = this.a;
        if (!cv1Var.b8()) {
            z = ((e) cv1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c1(ec2 ec2Var, ArrayList arrayList, int i, int i2, int i3) {
        y57 messageObject = ec2Var.getMessageObject();
        if (messageObject != null) {
            int a = ok8.a(messageObject);
            boolean a2 = svd.a(a, 7);
            cv1 cv1Var = this.a;
            if (a2) {
                e31.b0(cv1Var).Q(2131624007, 36, ok8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                cv1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                ec2Var.b0(true);
            } else if (cv1Var.getParentActivity() != null) {
                if (cv1Var.C2 == null) {
                    int indexOfChild = cv1Var.m1.indexOfChild(cv1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    jh5 w4 = cv1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    cv1Var.C2 = w4;
                    w4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<dc2> pollButtons = ec2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        dc2 dc2Var = pollButtons.get(i4);
                        float y = ((ec2Var.getY() + dc2Var.b) - gl.M(4.0f)) - cv1Var.Q9;
                        cv1Var.F2 = gl.M(13.3f) + dc2Var.a;
                        int A = b00.A(6.0f, dc2Var.b, i3);
                        cv1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = cv1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        cv1Var.A0.z0(0, (int) f, null);
                        cv1Var.E2 = ec2Var;
                        return;
                    }
                }
                cv1Var.pc(ec2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final void d() {
        this.a.m1.getClass();
    }

    @Override
    public final void d0(y57 y57Var) {
        if (y57.K4(y57Var.k)) {
            this.a.Db(y57Var, true);
        }
    }

    @Override
    public final void d2() {
        this.a.P7();
    }

    public final void e(ec2 ec2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        kqb kqbVar;
        TLRPC.User currentUser = ec2Var.getCurrentUser();
        cv1 cv1Var = this.a;
        cv1Var.getUserConfig().f();
        if (gl.D1(cv1Var.getParentActivity()) && (chat = cv1Var.e) != null && currentUser != null && !fd2.V(chat)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == cv1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == cv1Var.getUserConfig().e()) {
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
                Activity parentActivity = cv1Var.getParentActivity();
                i = ((e) cv1Var).currentAccount;
                kqbVar = ((e) cv1Var).resourceProvider;
                hmb.b(parentActivity, i, -cv1Var.e.id, currentUser, str2, z6, z7, z3, kqbVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == cv1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (fd2.T(cv1Var.e)) {
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                cv1Var.getMessagesController();
                tL_channels_getParticipant.channel = ce7.i1(cv1Var.e);
                tL_channels_getParticipant.participant = cv1Var.getMessagesController().j1(currentUser.id);
                cv1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new hc((byte) 0), new ze2(this, ec2Var, (byte) 7));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = cv1Var.getParentActivity();
            i = ((e) cv1Var).currentAccount;
            kqbVar = ((e) cv1Var).resourceProvider;
            hmb.b(parentActivity2, i, -cv1Var.e.id, currentUser, str2, z62, z72, z3, kqbVar);
        }
    }

    @Override
    public final void e2(ec2 ec2Var) {
        cv1 cv1Var = this.a;
        cv1Var.Va.k(ec2Var, cv1Var, true);
        cv1Var.A0.L0(false);
    }

    public final void f(ec2 ec2Var, boolean z, boolean z2, boolean z3) {
        y57 primaryMessageObject;
        int i;
        int i2;
        br1 br1Var;
        if (ec2Var == null || (primaryMessageObject = ec2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        cv1 cv1Var = this.a;
        yq1 yq1Var = cv1Var.A0;
        if (yq1Var != null && (br1Var = cv1Var.C0) != null && br1Var.y < 0) {
            for (int childCount = yq1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = cv1Var.A0.getChildAt(childCount);
                cv1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (childAt instanceof ec2) {
                        if (((ec2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = cv1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof fl1) {
                        i2 = cv1Var.h7(childAt);
                        break;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && ec2Var.getCurrentMessagesGroup() == null) {
            br1 br1Var2 = cv1Var.C0;
            if (z3) {
                cv1Var.A0.getClass();
                br1Var2.h1(RecyclerView.S(ec2Var), ec2Var.getTop() - ((int) cv1Var.Q9), false);
            } else {
                br1Var2.g1(i, i2);
            }
        }
        cv1Var.c1 = z2;
        cv1Var.Yc(primaryMessageObject, false);
        cv1Var.c1 = false;
    }

    @Override
    public final void f1(ec2 ec2Var, float f, float f2) {
        q39 q39Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        r39 r39Var = this.a.va;
        if (r39Var != null && (q39Var = (q39) r39Var.a.get(r39.b(ec2Var))) != null) {
            n39[] n39VarArr = q39Var.x;
            RectF rectF = q39Var.r;
            if (q39Var.N) {
                float f4 = (f - rectF.left) + q39Var.V;
                float f5 = (f2 - rectF.top) + q39Var.W;
                int floor = (int) Math.floor((f4 - (gl.M(9.0f) - (gl.M(11.0f) / 2.0f))) / gl.M(53.0f));
                if ((-gl.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = bwe.b(floor, 0, n39VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (q39Var.S != i) {
                    q39Var.a.performHapticFeedback(3, 1);
                    q39Var.S = i;
                    for (int i2 = 0; i2 < n39VarArr.length; i2++) {
                        n39 n39Var = n39VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (n39Var.p != z) {
                            ValueAnimator valueAnimator = n39Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            n39Var.p = z;
                            float f7 = n39Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            n39Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            n39Var.n.addUpdateListener(n39Var);
                            n39Var.n.setInterpolator(p39.a);
                            n39Var.n.start();
                        }
                        n39 n39Var2 = n39VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (n39Var2.m != z2) {
                            ValueAnimator valueAnimator2 = n39Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            n39Var2.m = z2;
                            float f8 = n39Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            n39Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            n39Var2.k.addUpdateListener(n39Var2);
                            n39Var2.k.setInterpolator(p39.a);
                            n39Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    public final boolean g() {
        cv1 cv1Var = this.a;
        if (!cec.D(cv1Var.f)) {
            TLRPC.Chat chat = cv1Var.e;
            if (chat != null) {
                if (fd2.T(chat) && !cv1Var.e.megagroup) {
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
        cv1 cv1Var = this.a;
        tr1 tr1Var = cv1Var.d1;
        if (tr1Var == null || tr1Var.getVisibility() != 0) {
            sr1 sr1Var = cv1Var.T;
            if ((sr1Var == null || sr1Var.getVisibility() != 0) && cv1Var.a0 != null && str != null && str.length() > 0) {
                pr1 pr1Var = cv1Var.a0;
                pr1Var.setFieldText("@" + str + " ");
                cv1Var.a0.o1();
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final void h0(ec2 ec2Var, int i) {
        boolean z = ec2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        cv1 cv1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) ec2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (cv1Var.l6 != j) {
                cv1Var.presentFragment(cv1.ga(j));
            } else {
                cv1Var.p1.e(false, false);
            }
        }
        if (ec2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            cv1Var.presentFragment(ProfileActivity.P2(((TLRPC.TL_messageMediaGiveawayResults) ec2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void h1(ec2 ec2Var) {
        zi8 zi8Var = this.a.zd;
        if (zi8Var != null && zi8Var.n == ec2Var) {
            zi8Var.x.getClass();
        }
    }

    @Override
    public final void h2(ec2 ec2Var, boolean z, boolean z2) {
        f(ec2Var, z, true, z2);
    }

    @Override
    public final void i() {
        org.telegram.messenger.a.t();
        boolean z = g11.a;
        org.telegram.messenger.a.q();
        n01.u(this.a.getParentActivity(), g11.g);
    }

    @Override
    public final boolean i1() {
        cv1 cv1Var = this.a;
        if (cv1Var.m1.getMeasuredWidth() > cv1Var.m1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i2(int i) {
        boolean z;
        vl5 vl5Var;
        vl5 vl5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        cv1 cv1Var = this.a;
        z = ((e) cv1Var).inPreviewMode;
        if (z && cv1Var.ha) {
            vl5Var = ((e) cv1Var).parentLayout;
            if (vl5Var != null) {
                vl5Var2 = ((e) cv1Var).parentLayout;
                ((ActionBarLayout) vl5Var2).p();
            }
            return true;
        }
        return !b();
    }

    public final void j(defpackage.ec2 r29, org.telegram.tgnet.TLRPC.Chat r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu1.j(ec2, org.telegram.tgnet.TLRPC$Chat, int, boolean):void");
    }

    @Override
    public final void j0(ec2 ec2Var) {
        y57 messageObject = ec2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            String N0 = sc6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = sc6.M0(2131746313, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            y57.d(spannableStringBuilder, false);
            t57 currentMessagesGroup = ec2Var.getCurrentMessagesGroup();
            cv1 cv1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((q57) arrayList.get(i)).l & 1) != 0) {
                        y57 y57Var = (y57) currentMessagesGroup.d.get(i);
                        if (y57Var != messageObject) {
                            int childCount = cv1Var.A0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = cv1Var.A0.getChildAt(i2);
                                if (childAt instanceof ec2) {
                                    ec2 ec2Var2 = (ec2) childAt;
                                    if (y57Var.T(ec2Var2.getMessageObject())) {
                                        ec2Var = ec2Var2;
                                    }
                                }
                            }
                            messageObject = y57Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            cv1Var.kc(messageObject, spannableStringBuilder, 1);
            ec2Var.J3(1, false, true);
        }
    }

    @Override
    public final boolean j1(y57 y57Var) {
        lt1 lt1Var;
        int i = (y57.B0(y57Var.k) > 1271266957L ? 1 : (y57.B0(y57Var.k) == 1271266957L ? 0 : -1));
        cv1 cv1Var = this.a;
        if ((i == 0 || ((lt1Var = cv1Var.D0) != null && lt1Var.O)) && cv1Var.g4 != 7) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean j2(ec2 ec2Var, y57 y57Var) {
        hm1 hm1Var;
        df2 df2Var;
        boolean z;
        kqb kqbVar;
        long j;
        t0a t0aVar;
        int i;
        boolean z2;
        int i2;
        u0a u0aVar;
        int i3;
        float f;
        jh5 jh5Var;
        int i4;
        vz1 vz1Var;
        boolean z3;
        long j2;
        vz1 vz1Var2;
        ArrayList arrayList = null;
        if (!y57Var.R4() && !y57Var.f4()) {
            if (!y57.Q4(y57Var.k) && !y57Var.g4()) {
                if (y57Var.I3()) {
                    MediaController z4 = MediaController.z();
                    ArrayList G = this.a.D0.G();
                    cv1 cv1Var = this.a;
                    long j3 = cv1Var.d7;
                    boolean z5 = !cv1Var.D0.O;
                    if (cv1Var.x4) {
                        long c = cv1Var.c();
                        z3 = z5;
                        j2 = c;
                    } else {
                        z3 = z5;
                        j2 = 0;
                    }
                    boolean r0 = z4.r0(G, y57Var, j3, z3, null, j2);
                    if (r0 && (vz1Var2 = this.a.c4) != null) {
                        vz1Var2.a(y57Var, "open_media", ab4.f(y57Var), null, true);
                    }
                    return r0;
                }
            } else {
                boolean W = MediaController.z().W(y57Var);
                MediaController z6 = MediaController.z();
                if (W) {
                    arrayList = this.a.i6(y57Var, false);
                }
                z6.v0(arrayList, false);
                if (W && (vz1Var = this.a.c4) != null) {
                    vz1Var.a(y57Var, "open_media", ab4.f(y57Var), null, true);
                }
                return W;
            }
        } else {
            v0a v0aVar = this.a.xa;
            if (v0aVar == null || v0aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!y57Var.O3()) {
                            e31.b0(this.a).w(2131232814, sc6.M0(2131743157, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.xa = new v0a(this.a.getParentActivity());
                v0a v0aVar2 = this.a.xa;
                if (!y57Var.O3()) {
                    hm1Var = this.a.Db(y57Var, true);
                } else {
                    hm1Var = null;
                }
                if (!y57Var.O3()) {
                    df2Var = this.a.Cb(y57Var);
                } else {
                    df2Var = null;
                }
                Activity activity = v0aVar2.a;
                t0a t0aVar2 = v0aVar2.c;
                v0aVar2.Y = hm1Var;
                v0aVar2.Z = df2Var;
                u0a u0aVar2 = v0aVar2.O;
                if (u0aVar2 != null) {
                    t0aVar2.removeView(u0aVar2);
                    v0aVar2.O = null;
                }
                v0aVar2.P = ec2Var;
                y57 messageObject = ec2Var.getMessageObject();
                v0aVar2.N = messageObject;
                if (messageObject != null && messageObject.g4()) {
                    z = true;
                } else {
                    z = false;
                }
                v0aVar2.T = z;
                ec2 ec2Var2 = v0aVar2.P;
                if (ec2Var2 != null) {
                    kqbVar = ec2Var2.getResourcesProvider();
                } else {
                    kqbVar = null;
                }
                v0aVar2.M = kqbVar;
                if (v0aVar2.P != null) {
                    v0aVar2.U = 0.0f;
                    v0aVar2.V = ec2Var.n;
                    if (ec2Var.getParent() instanceof View) {
                        View view = (View) ec2Var.getParent();
                        v0aVar2.U = view.getY() + v0aVar2.U;
                        v0aVar2.V = view.getY() + v0aVar2.V;
                    }
                    int width = v0aVar2.P.getWidth();
                    int height = v0aVar2.P.getHeight();
                    if (v0aVar2.T) {
                        height = Math.min(gl.M(360.0f), Math.min(width, gl.q.y));
                    }
                    v0aVar2.L = height - v0aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / gl.p);
                    j = 0;
                    int i5 = height;
                    t0aVar = t0aVar2;
                    u0a u0aVar3 = new u0a(v0aVar2, v0aVar2.getContext(), pdc.t0, v0aVar2.P.getResourcesProvider(), width, i5);
                    v0aVar2.O = u0aVar3;
                    v0aVar2.P.t0(u0aVar3);
                    v0aVar2.O.s0(v0aVar2.P);
                    v0aVar2.O.setDelegate(new rlf((byte) 25));
                    u0a u0aVar4 = v0aVar2.O;
                    y57 y57Var2 = v0aVar2.N;
                    t57 currentMessagesGroup = v0aVar2.P.getCurrentMessagesGroup();
                    ec2 ec2Var3 = v0aVar2.P;
                    u0aVar4.z3(y57Var2, currentMessagesGroup, ec2Var3.G, ec2Var3.F, false, false);
                    if (!v0aVar2.T) {
                        o40 o40Var = new o40();
                        v0aVar2.W = o40Var;
                        u0a u0aVar5 = v0aVar2.O;
                        o40Var.i = u0aVar5;
                        u0aVar5.Jc = o40Var;
                        if (u0aVar5.getSeekBarWaveform() != null) {
                            i1a seekBarWaveform = v0aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = v0aVar2.s;
                            ec2 ec2Var4 = seekBarWaveform.n;
                            if (ec2Var4 != null) {
                                ec2Var4.invalidate();
                            }
                        }
                    }
                    v0aVar2.I = false;
                    t0aVar.addView(v0aVar2.O, new FrameLayout.LayoutParams(v0aVar2.P.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    t0aVar = t0aVar2;
                    i = 360;
                }
                TextureView textureView = v0aVar2.Q;
                if (textureView != null) {
                    t0aVar.removeView(textureView);
                    v0aVar2.Q = null;
                }
                if (v0aVar2.T) {
                    v0aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    v0aVar2.Q = textureView2;
                    t0aVar.addView(textureView2, 0, que.c(i, i));
                }
                bic bicVar = MediaController.z().j0;
                if (bicVar != null) {
                    bicVar.f0();
                }
                bic bicVar2 = v0aVar2.x;
                if (bicVar2 != null) {
                    bicVar2.f0();
                    v0aVar2.x.l0();
                    v0aVar2.x = null;
                }
                ec2 ec2Var5 = v0aVar2.P;
                if (ec2Var5 != null && ec2Var5.getMessageObject() != null) {
                    tc4.H(v0aVar2.P.getMessageObject().K1);
                    File J = tc4.J(v0aVar2.P.getMessageObject().F0());
                    if (J != null && !J.exists()) {
                        J = new File(J.getPath() + ".enc");
                    }
                    if (J == null || !J.exists()) {
                        tc4.H(v0aVar2.P.getMessageObject().K1);
                        J = tc4.N(v0aVar2.P.getMessageObject().k, false, true);
                        if (J != null && !J.exists()) {
                            J = new File(J.getPath() + ".enc");
                        }
                    }
                    if ((J == null || !J.exists()) && v0aVar2.P.getMessageObject().k.attachPath != null) {
                        J = new File(v0aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (J != null && J.exists()) {
                        bic bicVar3 = new bic();
                        v0aVar2.x = bicVar3;
                        bicVar3.K = new gh9(v0aVar2, (byte) 6);
                        if (v0aVar2.W != null) {
                            bicVar3.L = new r29(v0aVar2, (byte) 10);
                        }
                        if (v0aVar2.T) {
                            bicVar3.z0(v0aVar2.Q);
                        }
                        v0aVar2.x.i0(Uri.fromFile(J), "other");
                        v0aVar2.x.g0();
                        mt3 mt3Var = v0aVar2.F;
                        if (mt3Var != null) {
                            mt3Var.s = v0aVar2.x;
                            mt3Var.a();
                        }
                    }
                    cv1 cv1Var2 = this.a;
                    cv1Var2.showDialog(cv1Var2.xa);
                    return false;
                }
                jh5 jh5Var2 = v0aVar2.y;
                if (jh5Var2 != null) {
                    t0aVar.removeView(jh5Var2);
                    v0aVar2.y = null;
                }
                y57 y57Var3 = v0aVar2.N;
                if (y57Var3 != null && y57Var3.O3()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y57 y57Var4 = v0aVar2.N;
                if (y57Var4 != null && y57.B0(y57Var4.k) != pdc.h(v0aVar2.N.K1).e()) {
                    jh5 jh5Var3 = new jh5(activity, 3);
                    v0aVar2.y = jh5Var3;
                    jh5Var3.q(true);
                    if (z2) {
                        long B0 = y57.B0(v0aVar2.N.k);
                        int i6 = (B0 > j ? 1 : (B0 == j ? 0 : -1));
                        y57 y57Var5 = v0aVar2.N;
                        String str = "";
                        if (i6 > 0) {
                            TLRPC.User X1 = ce7.s1(y57Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = cec.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = ce7.s1(y57Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        jh5 jh5Var4 = v0aVar2.y;
                        if (v0aVar2.T) {
                            i4 = 2131743237;
                        } else {
                            i4 = 2131743158;
                        }
                        jh5Var4.u(gl.T2(sc6.a0(null, null, i4, str)));
                    } else {
                        jh5 jh5Var5 = v0aVar2.y;
                        if (v0aVar2.T) {
                            i3 = 2131743238;
                        } else {
                            i3 = 2131743159;
                        }
                        jh5Var5.u(gl.T2(sc6.M0(i3, null)));
                    }
                    v0aVar2.y.r(12.0f);
                    jh5 jh5Var6 = v0aVar2.y;
                    if (!z2 && !v0aVar2.P.G) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    jh5Var6.setPadding(gl.M(f), 0, 0, 0);
                    boolean z7 = v0aVar2.T;
                    jh5 jh5Var7 = v0aVar2.y;
                    if (z7) {
                        jh5Var7.p(0.5f, 0.0f);
                        jh5Var = v0aVar2.y;
                        jh5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        jh5Var7.p(0.0f, gl.M(34.0f));
                        jh5Var = v0aVar2.y;
                        jh5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    jh5Var.v(14.0f);
                    jh5 jh5Var8 = v0aVar2.y;
                    jh5Var8.h = jh5.a(jh5Var8.getText(), v0aVar2.y.getTextPaint());
                    boolean z8 = v0aVar2.T;
                    jh5 jh5Var9 = v0aVar2.y;
                    ec2 ec2Var6 = v0aVar2.P;
                    if (z8) {
                        t0aVar.addView(jh5Var9, que.d((int) ((ec2Var6.getWidth() / gl.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((v0aVar2.P.getHeight() + v0aVar2.L) / gl.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        t0aVar.addView(jh5Var9, que.d((int) ((ec2Var6.getWidth() / gl.p) * 0.6f), 150.0f, 17, ((((v0aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + v0aVar2.P.getBoundsLeft()) / gl.p) + 1.0f, ((-75.0f) - ((v0aVar2.P.getHeight() / gl.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    v0aVar2.y.w();
                }
                TextView textView = v0aVar2.E;
                if (textView != null) {
                    t0aVar.removeView(textView);
                    v0aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                v0aVar2.E = textView2;
                textView2.setTextColor(-1);
                v0aVar2.E.setTypeface(gl.o());
                boolean o = pqb.I.o();
                TextView textView3 = v0aVar2.E;
                if (o) {
                    textView3.setBackground(pqb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(pqb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                v0aVar2.E.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(6.0f));
                g1f.a(v0aVar2.E);
                TextView textView4 = v0aVar2.E;
                if (z2) {
                    i2 = 2131743163;
                } else {
                    i2 = 2131743160;
                }
                textView4.setText(sc6.M0(i2, null));
                v0aVar2.E.setOnClickListener(new r0a(v0aVar2, (byte) 1));
                t0aVar.addView(v0aVar2.E, que.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (u0aVar = v0aVar2.O) != null && u0aVar.getMessageObject() != null && v0aVar2.O.getMessageObject().k != null) {
                    v0aVar2.O.getMessageObject().k.media_unread = false;
                    v0aVar2.O.invalidate();
                }
                cv1 cv1Var22 = this.a;
                cv1Var22.showDialog(cv1Var22.xa);
                return false;
            }
        }
        return false;
    }

    public final void k(ec2 ec2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, ec2Var.getMessageObject(), null)) {
                eVar.presentFragment(new cv1(bundle));
            }
        }
    }

    @Override
    public final boolean k0(defpackage.ec2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu1.k0(ec2, boolean):boolean");
    }

    @Override
    public final boolean k1(ec2 ec2Var, int i) {
        cv1 cv1Var = this.a;
        if (cv1Var.mc != 0 && ec2Var.getMessageObject() != null && cv1Var.mc == ec2Var.getMessageObject().e1() && cv1Var.nc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void k2() {
        cv1 cv1Var = this.a;
        if (cv1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", cv1Var.l6);
            bundle.putInt("start_from", 10);
            cv1Var.presentFragment(new jn6(bundle, cv1Var.p1.getSharedMediaPreloader()));
            return;
        }
        e31.b0(cv1Var).Q(2131624213, 36, gl.O2(sc6.H(',', "UnlockSimilarChannelsPremium", cv1Var.getMessagesController().l4.Z1.f()), -1, 0, new vt1(this, (byte) 4), null)).j();
    }

    @Override
    public final void l(ec2 ec2Var) {
        cv1 cv1Var = this.a;
        cv1Var.getNotificationCenter().k(ep7.p3, Long.valueOf(cv1Var.l6), ec2Var);
    }

    @Override
    public final void l0(ec2 ec2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        cv1 cv1Var = this.a;
        if (!cv1Var.a8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ujb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) ujb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (cv1Var.getParentActivity() != null) {
                if (cv1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || ujb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        nx0 nx0Var = new nx0(1, (kqb) cv1Var.Ca, (Context) cv1Var.getParentActivity(), false);
                        nx0Var.J();
                        nx0Var.P = str;
                        nx0Var.Q = false;
                        nx0Var.R = true;
                        CharSequence[] charSequenceArr = {sc6.M0(2131751724, null)};
                        nh nhVar = new nh(cv1Var, str, (byte) 3);
                        nx0Var.M = charSequenceArr;
                        nx0Var.L = nhVar;
                        cv1Var.showDialog(nx0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        cv1Var.oa(null, tL_inlineButtonTypeUrl.url, true, ec2Var, ec2Var.getMessageObject());
                        try {
                            ec2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void l1(ec2 ec2Var, boolean z) {
        f(ec2Var, z, false, false);
    }

    @Override
    public final rob l2() {
        return this.a.v9;
    }

    @Override
    public final void m(ec2 ec2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        kqb kqbVar;
        kqb kqbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        y57 messageObject = ec2Var.getMessageObject();
        TLRPC.MessageMedia m1 = y57.m1(messageObject);
        if (messageMedia != null && messageObject != null && (m1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
            TLRPC.WebPage webPage = messageMedia.webpage;
            if (webPage != null) {
                u1(ec2Var, webPage, webPage.url, messageMedia.safe);
                return;
            }
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            cv1 cv1Var = this.a;
            if (geoPoint != null) {
                if (gl.I1(cv1Var)) {
                    yd6 yd6Var = new yd6(3);
                    kqbVar2 = ((e) cv1Var).resourceProvider;
                    yd6Var.setResourceProvider(kqbVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = cv1Var.getMessagesController().y1(cv1Var.a());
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
                    yd6Var.V0 = false;
                    yd6Var.F0(new y57(pdc.t0, tL_message, false, false));
                    cv1Var.presentFragment(yd6Var);
                }
            } else if (y57.N2(messageMedia.document)) {
                ax2.e().m(cv1Var.getParentActivity());
                ax2.e().l(new ku1(this, tL_messageMediaPoll, pollAnswer, ec2Var));
                ax2 e = ax2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (y57.H2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                y57 messageObject2 = ec2Var.getMessageObject();
                kqbVar = ((e) cv1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, kqbVar, 200);
            } else if (y57.J3(messageMedia.document)) {
                y57 y57Var = MediaController.z().v0;
                if (MediaController.z().H(messageObject) && y57Var != null) {
                    boolean z3 = y57Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.z().G()) {
                            MediaController.z().W(y57Var);
                            return;
                        } else {
                            MediaController.z().V(y57Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message N5 = cv1.N5(message);
                N5.media = messageMedia;
                N5.attachPath = kj8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) cv1Var).currentAccount;
                y57 y57Var2 = new y57(i8, N5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                y57Var2.m0 = z;
                arrayList.add(y57Var2);
                if (MediaController.z().H(messageObject)) {
                    MediaController.z().m(false, true, false, false);
                }
                MediaController.z().r0(arrayList, y57Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !y57.J4(document5)) {
                    i6 = ((e) cv1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    ud4 ud4Var = new ud4(i6, messageObject, document6, kj8.c(i, messageObject.k));
                    if (ud4Var.g) {
                        tc4.H(i6).g(document6);
                        ud4Var.a();
                        ec2Var.a0();
                        return;
                    } else if (!ud4Var.f) {
                        tc4.H(i6).Y(document6, messageObject, 2, 0);
                        ud4Var.a();
                        ec2Var.a0();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message N52 = cv1.N5(message2);
                        N52.media = messageMedia;
                        N52.attachPath = kj8.c(i, message2);
                        i7 = ((e) cv1Var).currentAccount;
                        y57 y57Var3 = new y57(i7, N52, false, true);
                        if (y57.y(messageMedia.document)) {
                            PhotoViewer.q0().T1(null, cv1Var, cv1Var.Ca);
                            PhotoViewer q0 = PhotoViewer.q0();
                            if (y57Var3.D != 0) {
                                j = cv1Var.l6;
                                j2 = cv1Var.d7;
                                j3 = cv1Var.c();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            q0.l1(y57Var3, cv1Var, j, j2, j3, cv1Var.eb);
                            return;
                        }
                        try {
                            gl.s2(y57Var3, cv1Var.getParentActivity(), cv1Var.Ca, false);
                            return;
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                            cv1Var.E4(y57Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || y57.J4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message N53 = cv1.N5(message3);
                    N53.media = messageMedia3;
                    N53.attachPath = kj8.c(-2, message3);
                    i5 = ((e) cv1Var).currentAccount;
                    arrayList3.add(new y57(i5, N53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || y57.J4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message N54 = cv1.N5(message3);
                    N54.media = messageMedia2;
                    N54.attachPath = kj8.c(-3, message3);
                    TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
                    N54.message = pollResults2.solution;
                    N54.entities = pollResults2.solution_entities;
                    i4 = ((e) cv1Var).currentAccount;
                    arrayList3.add(new y57(i4, N54, false, true));
                    arrayList2.add(-3);
                }
                svb.b(tL_messageMediaPoll.poll, cv1Var.getUserConfig().e());
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = poll.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || y57.J4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message N55 = cv1.N5(message3);
                        N55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        N55.message = tL_textWithEntities2.text;
                        N55.entities = tL_textWithEntities2.entities;
                        N55.attachPath = kj8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) cv1Var).currentAccount;
                        arrayList3.add(new y57(i3, N55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.q0().T1(null, cv1Var, cv1Var.Ca);
                    PhotoViewer.q0().n1(arrayList3, i10, cv1Var.a(), 0L, 0L, cv1Var.fb);
                }
            }
        }
    }

    @Override
    public final void m2(ec2 ec2Var) {
        this.a.La(ec2Var);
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
    public final void n0(ec2 ec2Var, int i, int i2) {
        y57 messageObject;
        TLRPC.TL_factCheck R0;
        String str;
        cv1 cv1Var = this.a;
        jh5 jh5Var = cv1Var.P1;
        if (jh5Var != null) {
            jh5Var.f(true);
        }
        if (cv1Var.getParentActivity() != null && (messageObject = ec2Var.getMessageObject()) != null && (R0 = messageObject.R0()) != null && R0.country != null) {
            try {
                str = new Locale("", R0.country).getDisplayCountry(sc6.D0().y);
            } catch (Exception e) {
                yc4.g(e, true);
                str = R0.country;
            }
            jh5 jh5Var2 = new jh5(cv1Var.getParentActivity(), 3);
            jh5Var2.q(true);
            jh5Var2.L = Layout.Alignment.ALIGN_NORMAL;
            jh5Var2.d = -1L;
            jh5Var2.U = true;
            jh5Var2.e = true;
            jh5Var2.r(12.0f);
            cv1Var.P1 = jh5Var2;
            jh5Var2.r0 = new lj1(this, jh5Var2, (byte) 22);
            jh5Var2.u(gl.T2(sc6.a0(null, null, 2131750805, str)));
            cv1Var.P1.l(cv1Var.L);
            cv1Var.m1.addView(cv1Var.P1, que.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            cv1Var.m1.post(new cq1(this, ec2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final void n1(v57 v57Var) {
        StaticLayout staticLayout = v57Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = v57Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new sk2(v57Var.L, charSequence, false), 0, spannableString.length(), 33);
            gl.g(spannableString);
            e31.b0(this.a).i(sc6.M0(2131751979, null)).j();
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
                cv1 cv1Var = this.a;
                TLRPC.User user2 = cv1Var.f;
                if (user2 != null && user2.id == j && cv1Var.g4 == 0 && cv1Var.p1 != null) {
                    i3 = ((e) cv1Var).currentAccount;
                    if (rr0.d0(i3, user.id) != null) {
                        cv1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) cv1Var).currentAccount;
                    rr0 d0 = rr0.d0(i, user.id);
                    if (d0 != null) {
                        cv1Var.presentFragment(d0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = cv1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.x3(i4);
                Activity parentActivity = cv1Var.getParentActivity();
                i2 = ((e) cv1Var).classGuid;
                gl.h3(parentActivity, i2);
                cv1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final boolean o0(ec2 ec2Var, TLRPC.Chat chat) {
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
        yb0 yb0Var;
        int i9;
        int i10;
        ec0 ec0Var;
        tr1 tr1Var;
        sr1 sr1Var;
        if (!g()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(fd2.K(chat, false));
        cv1 cv1Var = this.a;
        if (!isEmpty && cv1Var.e != null && (((tr1Var = cv1Var.d1) == null || tr1Var.getVisibility() != 0) && ((sr1Var = cv1Var.T) == null || sr1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        TLRPC.Chat chat2 = cv1Var.e;
        if (chat2 != null && ((cv1Var.s4 == 0 || cv1Var.x4) && (!fd2.T(chat2) || cv1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TLRPC.Chat chat3 = cv1Var.e;
        if (chat3 != null && chat3.id == chat.id && !cv1Var.j8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        ec0[] ec0VarArr = new ec0[i3 + 1 + i + i2];
        ec0VarArr[0] = ec0.d;
        if (i3 != 0) {
            if (chat.broadcast) {
                ec0Var = ec0.e;
            } else {
                ec0Var = ec0.f;
            }
            ec0VarArr[1] = ec0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            ec0VarArr[i4] = ec0.n;
            i4++;
        }
        if (i2 != 0) {
            ec0VarArr[i4] = ec0.r;
        }
        TLRPC.ChatFull N0 = cv1Var.getMessagesController().N0(chat.id);
        if (N0 == null) {
            i5 = ((e) cv1Var).classGuid;
            io5 m = io5.m(pdc.t0, 0, chat);
            io5 m2 = io5.m(pdc.t0, 1, chat);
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
            yb0Var = new yb0(m, m2, null, str, null, null, bitmapDrawable, chat, ec0VarArr, new ac0(i5, ep7.T, chat));
        } else {
            yb0Var = yb0.a(chat, N0, ec0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (si4.i(yb0Var)) {
            si4.r().J((ViewGroup) cv1Var.fragmentView, cv1Var.Ca, yb0Var, new he(this, chat, ec2Var, (byte) 16));
            return true;
        }
        gv5 K = gv5.K(cv1Var, ec2Var);
        K.b(2131232274, sc6.M0(2131747505, str2), new yt1(this, chat, (byte) 1), false);
        if (chat.broadcast) {
            i9 = 2131232096;
            i10 = 2131747530;
        } else {
            i9 = 2131232121;
            i10 = 2131747518;
        }
        K.l(i9, sc6.M0(i10, str2), new qn1(this, ec2Var, chat, (byte) 8), i6);
        K.l(2131232230, sc6.M0(2131748355, str2), new yt1(this, chat, (byte) 2), i7);
        K.l(2131232362, sc6.M0(2131753743, str2), new yt1(this, chat, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -gl.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void q0(defpackage.ec2 r25, float r26, float r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu1.q0(ec2, float, float, boolean):void");
    }

    @Override
    public final void q1(ec2 ec2Var, int i) {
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
        y57 messageObject = ec2Var.getMessageObject();
        boolean z2 = false;
        fu1 fu1Var = null;
        fu1 fu1Var2 = null;
        File file = null;
        fu1 fu1Var3 = null;
        fu1 fu1Var4 = null;
        if (i == 19) {
            m01 m01Var = this.a.qc;
            if (m01Var != null) {
                m01Var.a(true);
            }
            cv1 cv1Var = this.a;
            if (ec2Var.getMessageObject() != null) {
                fu1Var2 = new fu1(this, ec2Var, (byte) 2);
            }
            cv1Var.qc = fu1Var2;
            cv1 cv1Var2 = this.a;
            final m01 m01Var2 = cv1Var2.qc;
            final Activity parentActivity = cv1Var2.getParentActivity();
            final kqb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            m01Var2.d();
            m01Var2.b = new um0(atomicBoolean, (byte) 0);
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
            final String b = ym0.b(messageObject);
            TLRPC.Chat M02 = ce7.s1(pdc.t0).M0(Long.valueOf(-messageObject.Z0()));
            if (M02 != null && fd2.V(M02)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            on0.e(messageObject, new gfc(atomicBoolean, m01Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final m01 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final kqb g;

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
                        kqb kqbVar = this.g;
                        if (z3) {
                            ym0.d(z4, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, kqbVar);
                        } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                            ym0.e(z4, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, kqbVar);
                        }
                    }
                }
            }, new nm0(atomicBoolean, m01Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = g11.a;
            org.telegram.messenger.a.q();
            n01.u(this.a.getParentActivity(), g11.g);
        } else if (i == 84) {
            this.a.Ka(ec2Var);
        } else if (i == 80) {
            cv1 cv1Var3 = this.a;
            pm pmVar = wk8.L1;
            if (cv1Var3.getParentActivity() != null) {
                cv1Var3.showDialog(new wk8(cv1Var3.getContext(), cv1Var3.getCurrentAccount(), messageObject, cv1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (webPage2 = messageMedia4.webpage) != null && webPage2.cached_page != null) {
                vz1 vz1Var = this.a.c4;
                if (vz1Var != null) {
                    String str = webPage2.url;
                    hh2 hh2Var = vz1Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals((String) hh2Var.c) || uptimeMillis - hh2Var.b >= 1000) {
                        hh2Var.c = str;
                        hh2Var.b = uptimeMillis;
                        vz1Var.a(messageObject, "open_iv", null, null, false);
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
                user2 = ce7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            cv1 cv1Var4 = this.a;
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
                cv1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File g1 = gl.g1();
                    g1.mkdirs();
                    file = new File(g1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                cv1Var4.showDialog(new p98(cv1Var4, null, user2, null, file, d98.h(str2, false), str4, str5, cv1Var4.Ca));
            } catch (Exception e) {
                yc4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new cv1(uv6.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = ce7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    M0 = messageObject.Z1.toString();
                } else if (!TextUtils.isEmpty(user.phone)) {
                    M0 = mqb.k(new StringBuilder("+"), user.phone, d98.f());
                } else {
                    String str6 = y57.n1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = d98.f().e(str6);
                    } else {
                        M0 = sc6.M0(2131747551, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new lu2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.q4()) {
                this.a.Y9(messageObject, false, false);
                if (messageObject.T0 != null) {
                    m01 m01Var3 = this.a.qc;
                    if (m01Var3 != null) {
                        m01Var3.a(true);
                    }
                    cv1 cv1Var5 = this.a;
                    if (ec2Var.getMessageObject() != null) {
                        fu1Var3 = new fu1(this, ec2Var, (byte) 4);
                    }
                    cv1Var5.qc = fu1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    cv1 cv1Var6 = this.a;
                    n01.t(parentActivity2, parse, true, false, false, cv1Var6.qc, null, false, cv1Var6.getMessagesController().l4.I2.f, false, false);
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
                            storyItem.dialogId = fg3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.e1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, a9b.a(this.a.A0));
                            return;
                        }
                    }
                }
                if (!this.a.ta(webPage3.url, ec2Var, null, messageObject.e1(), 2)) {
                    m01 m01Var4 = this.a.qc;
                    if (m01Var4 != null) {
                        m01Var4.a(true);
                    }
                    cv1 cv1Var7 = this.a;
                    if (ec2Var.getMessageObject() != null) {
                        fu1Var4 = new fu1(this, ec2Var, (byte) 5);
                    }
                    cv1Var7.qc = fu1Var4;
                    n01.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.qc, null, false, true, false, false);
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
                m01 m01Var5 = this.a.qc;
                if (m01Var5 != null) {
                    m01Var5.a(true);
                }
                cv1 cv1Var8 = this.a;
                if (ec2Var.getMessageObject() != null) {
                    fu1Var = new fu1(this, ec2Var, (byte) 3);
                }
                cv1Var8.qc = fu1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (ot6.d0(i2).q0(group) == null) {
                        this.a.qc.d();
                        TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = group;
                        tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                        i3 = ((e) this.a).currentAccount;
                        this.a.qc.b = new yd(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new s81((byte) 1, this, z2)), (byte) 21);
                        return;
                    }
                }
                n01.t(this.a.getParentActivity(), Uri.parse(webPage.url), true, true, false, this.a.qc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final void r() {
        this.a.Cc();
    }

    @Override
    public final void r0() {
        ec2 ec2Var;
        y57 messageObject;
        km m;
        cv1 cv1Var = this.a;
        if (!cv1Var.A3 && !kha.w0 && cv1Var.A0 != null && cv1Var.getParentActivity() != null && cv1Var.fragmentView != null) {
            jh5 jh5Var = cv1Var.I2;
            if (jh5Var != null) {
                if (jh5Var.W) {
                    return;
                }
            } else {
                int indexOfChild = cv1Var.m1.indexOfChild(cv1Var.U);
                if (indexOfChild != -1) {
                    jh5 w4 = cv1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    cv1Var.I2 = w4;
                    w4.d = 10000L;
                    w4.m(cv1Var.getParentActivity().getResources().getDrawable(2131232814).mutate());
                    cv1Var.I2.u(sc6.M0(2131753747, null));
                } else {
                    return;
                }
            }
            int childCount = cv1Var.A0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = cv1Var.A0.getChildAt(i);
                if ((childAt instanceof ec2) && (messageObject = (ec2Var = (ec2) childAt).getMessageObject()) != null && y57.K4(messageObject.k) && (m = ec2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !cv1Var.I2.W) {
                    ImageReceiver photoImage = ec2Var.getPhotoImage();
                    float w7 = cv1Var.w7(ec2Var, photoImage.M0);
                    float f = photoImage.O0;
                    View view = (View) ec2Var.getParent();
                    float w72 = cv1Var.w7(ec2Var, -ec2Var.getTop());
                    if (w7 <= gl.M(80.0f)) {
                        continue;
                    } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        cv1Var.Xb = ec2Var;
                        jh5 jh5Var2 = cv1Var.I2;
                        jh5Var2.r0 = new in1(cv1Var, (byte) 9);
                        jh5Var2.x(cv1Var.v7(ec2Var, ec2Var.getNoSoundIconCenterX()), w7, true);
                        kha.C(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void r1(ec2 ec2Var, boolean z, boolean z2) {
        f(ec2Var, z, false, z2);
    }

    @Override
    public final boolean s0(defpackage.ec2 r49, org.telegram.tgnet.TLRPC.PollAnswer r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mu1.s0(ec2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final void t1(y57 y57Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            cv1 cv1Var = this.a;
            rv3.J0(cv1Var, y57Var, cv1Var.eb, str2, str3, str4, str, i, i2, -1, cv1Var.X7());
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override
    public final String u(long j) {
        TLRPC.Peer peer;
        String C0;
        cv1 cv1Var = this.a;
        if (!cec.w(cv1Var.f)) {
            TLRPC.Chat chat = cv1Var.e;
            if (chat != null && !fd2.V(chat) && (C0 = cv1Var.getMessagesController().C0(cv1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = cv1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return sc6.M0(2131743669, null);
            }
        }
        return null;
    }

    @Override
    public final void u0(ec2 ec2Var, long j) {
        Bundle k = uv6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, ec2Var.getMessageObject(), null)) {
            eVar.presentFragment(new cv1(k));
        }
    }

    @Override
    public final void u1(ec2 ec2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        boolean z2;
        iu1 iu1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && n01.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        cv1 cv1Var = this.a;
        vz1 vz1Var = cv1Var.c4;
        if (vz1Var != null) {
            vz1Var.b(ec2Var.getMessageObject(), str);
        }
        m01 m01Var = cv1Var.qc;
        if (m01Var != null) {
            m01Var.a(true);
        }
        if (ec2Var.getMessageObject() == null) {
            iu1Var = null;
        } else {
            iu1Var = new iu1(this, ec2Var);
        }
        cv1Var.qc = iu1Var;
        if (!z2 && !n01.g(parse, false, null)) {
            ij.o0(cv1Var, str, true, true, true, !z2, cv1Var.qc, webPage, cv1Var.Ca);
        } else {
            n01.t(cv1Var.getParentActivity(), parse, true, true, false, cv1Var.qc, null, false, true, false, false);
        }
    }

    @Override
    public final void v(ec2 ec2Var, float f, float f2) {
        cv1 cv1Var = this.a;
        cv1Var.X5(ec2Var, false, false, f, f2, true, false, false);
        cv1Var.A0.getClass();
        cv1Var.Ec(RecyclerView.S(ec2Var));
    }

    @Override
    public final void v1(ec2 ec2Var) {
        y57 messageObject = ec2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final boolean w0(ec2 ec2Var) {
        int i;
        y57 messageObject;
        TLRPC.Message message;
        if (ec2Var != null) {
            cv1 cv1Var = this.a;
            if (cv1Var.getParentActivity() != null) {
                i = ((e) cv1Var).currentAccount;
                if (ce7.s1(i).D4() && (messageObject = ec2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.L2 || message.translatedRichMessage == null) {
                        return messageObject.u(cv1Var.e);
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
        cv1 cv1Var = this.a;
        if (cv1Var.m1.getKeyboardHeight() + cv1Var.Ma >= gl.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean y0(long j) {
        TLRPC.ChatFull N0;
        cv1 cv1Var = this.a;
        TLRPC.Chat chat = cv1Var.e;
        if (chat == null || fd2.V(chat)) {
            return false;
        }
        ce7 messagesController = cv1Var.getMessagesController();
        long j2 = cv1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        ej6 ej6Var = (ej6) messagesController.q1.f(j2);
        if (ej6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) ej6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void y1(ec2 ec2Var, iq0 iq0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        y57 messageObject = ec2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = iq0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            cv1 cv1Var = this.a;
            if (b == 1) {
                long n = fg3.n(message.from_id);
                y0 y0Var = new y0(this, message, (byte) 28);
                Pattern pattern = ij.a;
                Activity parentActivity = cv1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = sc6.M0(2131744032, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(sc6.a0(null, null, 2131744031, ce7.s1(pdc.t0).A1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                nrb.X(editText, pqb.G6, null);
                editText.setHint(sc6.M0(2131744030, null));
                nrb.D(editText, pqb.H6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(pqb.T(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new zi(parentActivity)});
                if (sc6.a0) {
                    i3 = gl.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = gl.M(8.0f);
                if (sc6.a0) {
                    M = 0;
                } else {
                    M = gl.M(24.0f);
                }
                editText.setPadding(i3, M2, M, gl.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(sc6.M0(2131751561, null), new o(y0Var, editText, (byte) 4));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                hdVar.O = new ve(editText, (byte) 0);
                frameLayout.addView(editText, que.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                gl.e3(new c1(editText, (byte) 11), 100L);
                cv1Var.showDialog(hdVar);
                TextView textView = (TextView) hdVar.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) cv1Var).currentAccount;
                    boolean A = fd2.A(i, cv1Var.e, 24);
                    if (A) {
                        i2 = ((e) cv1Var).currentAccount;
                        fd2.A(i2, cv1Var.e, 5);
                    }
                    kg kgVar = new kg(this, message, A, messageObject, (byte) 6);
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        starsAmount = suggestedPost.price;
                    }
                    cv1Var.r5(kgVar, nj.m(starsAmount), !A);
                }
            } else if (b == 3) {
                cv1Var.X5(ec2Var, true, false, ec2Var.getLastTouchX(), ec2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                cv1Var.g2.k(messageObject.Y1(), true);
            }
        }
    }

    @Override
    public final void z(ec2 ec2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        sd7 sd7Var;
        Integer num;
        io5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        cv1 cv1Var = this.a;
        if (isEmpty) {
            i = ((e) cv1Var).currentAccount;
            on8 on8Var = new on8(cv1Var, i, user, null, null, cv1Var.Ca);
            ec2Var.getLocationOnScreen(new int[2]);
            on8Var.q2 = ec2Var.getNameStatusX();
            on8Var.r2 = ec2Var.getNameStatusY();
            on8Var.u2 = ec2Var.getScaleX();
            on8Var.s2 = ec2Var.getLeft();
            on8Var.t2 = ec2Var.getTop();
            on8Var.v2 = ec2Var;
            int f = cec.f(user);
            if (f >= 7) {
                i2 = ((e) cv1Var).currentAccount;
                td7 td7Var = ce7.s1(i2).F3;
                if (td7Var != null) {
                    sd7Var = td7Var.d(f);
                } else {
                    sd7Var = null;
                }
                if (sd7Var != null) {
                    num = Integer.valueOf(sd7Var.f());
                } else {
                    num = null;
                }
                on8Var.p2 = num;
            } else {
                on8Var.p2 = Integer.valueOf(cv1Var.getThemedColor(pqb.r8[f]));
            }
            tl tlVar = ec2Var.Da;
            if (tlVar != null && (tlVar.f[0] instanceof vl)) {
                on8Var.u2 *= 0.95f;
                if (document != null) {
                    de0 de0Var = new de0(cv1Var.getParentActivity());
                    wib d = vp3.d(document.thumbs, pqb.m6, 0.2f, false);
                    TLRPC.PhotoSize x = tc4.x(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = io5.b(document);
                        if (d != null) {
                            d.e = 512;
                            d.f = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && y57.K2(document, false)) {
                            d.e = 512;
                            d.f = 512;
                        }
                        b = io5.b(document);
                        str2 = "160_160";
                    }
                    io5 io5Var = b;
                    String str3 = str2;
                    de0Var.setLayerNum(7);
                    de0Var.setRoundRadius(gl.M(4.0f));
                    de0Var.k(io5Var, str3, io5.c(x, document), "140_140", d, document);
                    if (y57.B4(document)) {
                        Integer num2 = on8Var.p2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = cv1Var.getThemedColor(pqb.v6);
                        }
                        de0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        on8Var.x2 = y57.i1(document);
                    } else {
                        on8Var.x2 = y57.i1(document);
                    }
                    on8Var.w2 = de0Var;
                    on8Var.z2 = true;
                }
            }
            cv1Var.showDialog(on8Var);
            return;
        }
        n01.u(cv1Var.getParentActivity(), "https://" + cv1Var.getMessagesController().N2 + "/nft/" + str);
    }

    @Override
    public final void z1() {
        kqb kqbVar;
        cv1 cv1Var = this.a;
        if (cv1Var.m1 != null && cv1Var.getParentActivity() != null) {
            Context context = cv1Var.m1.getContext();
            kqbVar = ((e) cv1Var).resourceProvider;
            ve5.a1(context, cv1Var, kqbVar, null);
        }
    }
}
