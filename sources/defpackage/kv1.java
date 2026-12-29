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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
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
public final class kv1 implements id2 {
    public final yv1 a;

    public kv1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override
    public final void A(pd2 pd2Var) {
        dc7 messageObject;
        if (pd2Var != null && (messageObject = pd2Var.getMessageObject()) != null && messageObject.k != null) {
            int j1 = messageObject.j1();
            yv1 yv1Var = this.a;
            if (yv1Var.Gc != j1 || yv1Var.Hc != 7) {
                g8c n1 = yv1Var.getMessagesController().n1(dc7.E0(messageObject.k));
                ?? tLMethod = new TLMethod();
                tLMethod.peer = n1;
                tLMethod.id = j1;
                e21 e21Var = yv1Var.Kc;
                if (e21Var != null) {
                    e21Var.a(true);
                    yv1Var.Kc = null;
                }
                nr1 nr1Var = new nr1(yv1Var, j1, pd2Var, (byte) 2);
                nr1Var.b = new oj1(yv1Var, r3, (byte) 14);
                yv1Var.Kc = nr1Var;
                nr1Var.d();
                int[] iArr = {yv1Var.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new ao1(yv1Var, nr1Var, iArr, pd2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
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
        zd0 zd0Var;
        int i9;
        int i10;
        ee0 ee0Var;
        xs1 xs1Var;
        ws1 ws1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(qe2.K(bxbVar, false));
        yv1 yv1Var = this.a;
        if (!isEmpty && yv1Var.e != null && (((xs1Var = yv1Var.h1) == null || xs1Var.getVisibility() != 0) && ((ws1Var = yv1Var.X) == null || ws1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        bxb bxbVar2 = yv1Var.e;
        if (bxbVar2 != null && ((yv1Var.w4 == 0 || yv1Var.B4) && (!qe2.T(bxbVar2) || yv1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        bxb bxbVar3 = yv1Var.e;
        if (bxbVar3 != null && bxbVar3.id == bxbVar.id && !yv1Var.u8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        ee0[] ee0VarArr = new ee0[i3 + 1 + i + i2];
        ee0VarArr[0] = ee0.d;
        if (i3 != 0) {
            if (bxbVar.broadcast) {
                ee0Var = ee0.e;
            } else {
                ee0Var = ee0.f;
            }
            ee0VarArr[1] = ee0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            ee0VarArr[i4] = ee0.n;
            i4++;
        }
        if (i2 != 0) {
            ee0VarArr[i4] = ee0.r;
        }
        dxb P0 = yv1Var.getMessagesController().P0(bxbVar.id);
        if (P0 == null) {
            i5 = ((e) yv1Var).classGuid;
            au5 m = au5.m(t9f.w0, 0, bxbVar);
            au5 m2 = au5.m(t9f.w0, 1, bxbVar);
            if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
                str = "b";
            } else {
                str = null;
            }
            TLRPC.ChatPhoto chatPhoto = bxbVar.photo;
            if (chatPhoto != null) {
                bitmapDrawable = chatPhoto.strippedBitmap;
            } else {
                bitmapDrawable = null;
            }
            i6 = i3;
            i7 = i;
            i8 = i2;
            str2 = null;
            zd0Var = new zd0(m, m2, null, str, null, null, bitmapDrawable, bxbVar, ee0VarArr, new yd0(bxbVar, i5, ex7.V, (byte) 0));
        } else {
            zd0Var = zd0.a(bxbVar, P0, ee0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (tm4.k(zd0Var)) {
            tm4.t().P((ViewGroup) yv1Var.fragmentView, yv1Var.Na, zd0Var, new ag(this, bxbVar, pd2Var, (byte) 16));
            return true;
        }
        h16 K = h16.K(yv1Var, pd2Var);
        K.b(2131232281, fj6.M0(2131747318, str2), new zu1(this, bxbVar, (byte) 1), false);
        if (bxbVar.broadcast) {
            i9 = 2131232103;
            i10 = 2131747343;
        } else {
            i9 = 2131232128;
            i10 = 2131747331;
        }
        K.l(i9, fj6.M0(i10, str2), new ip1(this, pd2Var, bxbVar, (byte) 6), i6);
        K.l(2131232237, fj6.M0(2131748215, str2), new zu1(this, bxbVar, (byte) 2), i7);
        K.l(2131232369, fj6.M0(2131753712, str2), new zu1(this, bxbVar, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -nm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            yv1 yv1Var = this.a;
            hz3.E0(yv1Var, dc7Var, yv1Var.pb, str2, str3, str4, str, i, i2, -1, yv1Var.g8());
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    @Override
    public final boolean C0(long j) {
        dxb P0;
        yv1 yv1Var = this.a;
        bxb bxbVar = yv1Var.e;
        if (bxbVar == null || qe2.V(bxbVar)) {
            return false;
        }
        mk7 messagesController = yv1Var.getMessagesController();
        long j2 = yv1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        bxb O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        sp6 sp6Var = (sp6) messagesController.v1.f(j2);
        if (sp6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) sp6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void D1(pd2 pd2Var) {
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (pd2Var != null && document != null) {
            yv1 yv1Var = this.a;
            if (yv1Var.getParentLayout() != null && Z1(pd2Var)) {
                boolean X3 = dc7.X3(document);
                pd2Var.setScrimBlockBounds(rectF);
                h16 K = h16.K(yv1Var, pd2Var);
                if (X3) {
                    i = 2131745440;
                } else {
                    i = 2131745460;
                }
                K.b(2131232129, fj6.M0(i, null), new ip1(this, pd2Var, document, (byte) 4), false);
                K.p = new wu1(pd2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final boolean E1() {
        yv1 yv1Var = this.a;
        if (yv1Var.q1.getKeyboardHeight() + yv1Var.Xa >= nm.M(20.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void F(pd2 pd2Var) {
        dc7 messageObject = pd2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.w6(true);
        yv1 yv1Var = this.a;
        yv1Var.getMessagesStorage().e2(dc7.E0(messageObject.k), messageObject.k);
        yv1Var.getMessagesController().o4.j(messageObject, true, false);
        e(pd2Var, true, false, true);
    }

    @Override
    public final void G0(pd2 pd2Var, boolean z) {
        e(pd2Var, z, true, false);
    }

    @Override
    public final void G1(pd2 pd2Var, es0 es0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = es0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            yv1 yv1Var = this.a;
            if (b == 1) {
                long n = gj3.n(message.from_id);
                x0 x0Var = new x0(this, message, (byte) 29);
                Pattern pattern = qk.a;
                Activity parentActivity = yv1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = fj6.M0(2131743802, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.X2(fj6.a0(null, null, 2131743801, mk7.w1(t9f.w0).E1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                ane.X(editText, yle.A6, null);
                editText.setHint(fj6.M0(2131743800, null));
                ane.D(editText, yle.B6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(yle.R(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new jk(parentActivity)});
                if (fj6.a0) {
                    i3 = nm.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = nm.M(8.0f);
                if (fj6.a0) {
                    M = 0;
                } else {
                    M = nm.M(24.0f);
                }
                editText.setPadding(i3, M2, M, nm.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(fj6.M0(2131751527, null), new n(x0Var, editText, (byte) 1));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                zeVar.R = new mg(editText, (byte) 0);
                frameLayout.addView(editText, euh.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                nm.i3(new b1(editText, (byte) 15), 100L);
                yv1Var.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) yv1Var).currentAccount;
                    boolean A = qe2.A(i, yv1Var.e, 24);
                    if (A) {
                        i2 = ((e) yv1Var).currentAccount;
                        qe2.A(i2, yv1Var.e, 5);
                    }
                    di diVar = new di(this, message, A, messageObject, (byte) 6);
                    zuc zucVar = message.suggested_post;
                    if (zucVar != null) {
                        starsAmount = zucVar.price;
                    }
                    yv1Var.z5(diVar, uk.m(starsAmount), !A);
                }
            } else if (b == 3) {
                yv1Var.f6(pd2Var, true, false, pd2Var.getLastTouchX(), pd2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                yv1Var.k2.k(messageObject.g2(), true);
            }
        }
    }

    @Override
    public final void H(defpackage.pd2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.H(pd2, int, float, float, boolean):void");
    }

    @Override
    public final void H0(defpackage.pd2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.H0(pd2):void");
    }

    @Override
    public final boolean J() {
        SparseArray[] sparseArrayArr = this.a.t6;
        if (sparseArrayArr[1].size() + sparseArrayArr[0].size() <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void J1() {
        ule uleVar;
        yv1 yv1Var = this.a;
        if (yv1Var.q1 != null && yv1Var.getParentActivity() != null) {
            Context context = yv1Var.q1.getContext();
            uleVar = ((e) yv1Var).resourceProvider;
            nk5.V0(context, yv1Var, uleVar, null);
        }
    }

    @Override
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
        x02 x02Var;
        String str;
        yv1 yv1Var = this.a;
        if (!z && (x02Var = yv1Var.g4) != null) {
            dc7 messageObject = pd2Var.getMessageObject();
            if (characterStyle instanceof c7f) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof ht4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            x02Var.b(messageObject, str);
        }
        yv1Var.t6(characterStyle, z, pd2Var.getMessageObject(), pd2Var);
    }

    @Override
    public final boolean K1(nn nnVar) {
        oac n1;
        int i;
        yv1 yv1Var = this.a;
        if (!yv1Var.getMessagesController().R3() && nnVar != null && !nnVar.standard) {
            long documentId = nnVar.getDocumentId();
            TLRPC.Document document = nnVar.document;
            if (document == null) {
                i = ((e) yv1Var).currentAccount;
                document = cn.e(i, documentId);
            }
            if (document != null && (n1 = dc7.n1(document)) != null) {
                zz6.e0(t9f.w0).o0(n1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(n1);
                f24 f24Var = new f24(yv1Var, yv1Var.getParentActivity(), yv1Var.Na, arrayList);
                x14 x14Var = f24Var.o1;
                x14Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(x14Var);
                x14Var.r = imageReceiver;
                if (x14Var.d) {
                    imageReceiver.H();
                }
                x14Var.s = true;
                x14Var.w.f(true, 1.0f);
                x14Var.r.X(au5.b(document), "140_140", au5.c(pg4.y(document.thumbs, 90, false, null, false), document), "140_140", bt3.d(document.thumbs, yle.g6, 0.2f, true), 0L, null, null, 0);
                x14Var.r.k0(7);
                ImageReceiver imageReceiver2 = x14Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = x14Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.n0(x14Var);
                boolean g8 = yv1Var.g8();
                f24Var.j0 = g8;
                f24Var.h = g8;
                yv1Var.showDialog(f24Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean L() {
        yv1 yv1Var = this.a;
        if (!faf.B(yv1Var.f) && !faf.D(yv1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean M1(pd2 pd2Var, final k2d k2dVar) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        zd0 b;
        int i2;
        xs1 xs1Var;
        ws1 ws1Var;
        if (!f()) {
            return false;
        }
        yv1 yv1Var = this.a;
        if (yv1Var.e != null && (((xs1Var = yv1Var.h1) == null || xs1Var.getVisibility() != 0) && ((ws1Var = yv1Var.X) == null || ws1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        bxb bxbVar = yv1Var.e;
        if (bxbVar != null && ((yv1Var.w4 == 0 || yv1Var.B4) && (!qe2.T(bxbVar) || yv1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        ee0[] ee0VarArr = new ee0[r2 + 2 + r4];
        ee0VarArr[0] = ee0.d;
        ee0VarArr[1] = ee0.h;
        if (r2 != 0) {
            ee0VarArr[2] = ee0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            ee0VarArr[c] = ee0.r;
        }
        l2d c2 = yv1Var.getMessagesController().c2(k2dVar.id);
        if (c2 == null) {
            i = ((e) yv1Var).classGuid;
            b = zd0.b(k2dVar, i, ee0VarArr);
        } else {
            b = zd0.c(k2dVar, c2, ee0VarArr);
            if (!tm4.k(b)) {
                i2 = ((e) yv1Var).classGuid;
                b = zd0.b(k2dVar, i2, ee0VarArr);
            }
        }
        if (tm4.k(b)) {
            tm4.t().P((ViewGroup) yv1Var.fragmentView, yv1Var.Na, b, new ag(this, pd2Var, k2dVar, (byte) 15));
            return true;
        }
        h16 K = h16.K(yv1Var, pd2Var);
        K.b(2131232281, fj6.M0(2131747318, null), new Runnable(this) {
            public final kv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                k2d k2dVar2 = k2dVar;
                kv1 kv1Var = this.b;
                switch (b2) {
                    case 0:
                        kv1Var.k(k2dVar2, false);
                        return;
                    case 1:
                        kv1Var.b(k2dVar2);
                        return;
                    default:
                        kv1Var.a.Na(k2dVar2);
                        return;
                }
            }
        }, false);
        K.b(2131232128, fj6.M0(2131745124, null), new ip1(this, pd2Var, k2dVar, (byte) 5), false);
        K.l(2131232237, fj6.M0(2131748215, null), new Runnable(this) {
            public final kv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                k2d k2dVar2 = k2dVar;
                kv1 kv1Var = this.b;
                switch (b2) {
                    case 0:
                        kv1Var.k(k2dVar2, false);
                        return;
                    case 1:
                        kv1Var.b(k2dVar2);
                        return;
                    default:
                        kv1Var.a.Na(k2dVar2);
                        return;
                }
            }
        }, r2);
        K.l(2131232369, fj6.M0(2131753712, null), new Runnable(this) {
            public final kv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                k2d k2dVar2 = k2dVar;
                kv1 kv1Var = this.b;
                switch (b2) {
                    case 0:
                        kv1Var.k(k2dVar2, false);
                        return;
                    case 1:
                        kv1Var.b(k2dVar2);
                        return;
                    default:
                        kv1Var.a.Na(k2dVar2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -nm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final int N() {
        return this.a.k4;
    }

    @Override
    public final void O(pd2 pd2Var) {
        dc7 primaryMessageObject = pd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ud(primaryMessageObject, false);
    }

    @Override
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
        lr5 lr5Var;
        int i;
        long j;
        int i2;
        lr5 lr5Var2;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() != null && tLObject != null) {
            lr5Var = ((e) yv1Var).parentLayout;
            if (lr5Var != null) {
                lr5Var2 = ((e) yv1Var).parentLayout;
                if (((ActionBarLayout) lr5Var2).w()) {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            boolean z2 = tLObject instanceof bxb;
            if (z2) {
                bundle.putLong("chat_id", ((bxb) tLObject).id);
            } else if (tLObject instanceof k2d) {
                bundle.putLong("user_id", ((k2d) tLObject).id);
            } else {
                return;
            }
            bxb bxbVar = null;
            if (z && z2) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, yv1Var.getResourceProvider(), yv1Var.getParentActivity());
                ane.h(yle.A8, yv1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                a8 a8Var = new a8(yv1Var.getParentActivity(), false, false);
                a8Var.k(fj6.M0(2131747343, null), 2131232103, null);
                a8Var.setMinimumWidth(160);
                a8Var.setOnClickListener(new p81(this, (byte) 11));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(yv1Var.getParentActivity(), false, false);
                a8Var2.k(fj6.M0(2131746193, null), 2131232059, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new b0(this, (bxb) tLObject, pd2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                yv1 yv1Var2 = new yv1(bundle);
                yv1Var2.sa = true;
                yv1Var.presentFragmentAsPreviewWithMenu(yv1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                yv1Var.w5();
                return;
            }
            if (z2) {
                bxbVar = (bxb) tLObject;
            }
            if (qe2.V(bxbVar)) {
                bxb bxbVar2 = (bxb) tLObject;
                i = ((e) yv1Var).currentAccount;
                long j2 = -bxbVar2.id;
                if (bxbVar2.min) {
                    j = 0;
                } else {
                    j = bxbVar2.access_hash;
                }
                i2 = ((e) yv1Var).currentAccount;
                ye4 ye4Var = new ye4(j2, j, 0, "open_channel", null, "channel_rec", null, ve4.g(i2), Utilities.b.nextLong());
                String i3 = ve4.i(i);
                if (i3 != null) {
                    ve4.e.postRunnable(new pe4(i3, ye4Var, (byte) 0));
                }
            }
            yv1Var.presentFragment(new yv1(bundle));
        }
    }

    @Override
    public final int P(pd2 pd2Var) {
        br8 br8Var;
        yv1 yv1Var = this.a;
        if (yv1Var.Nd.f && (br8Var = yv1Var.Wd) != null && br8Var.n == pd2Var && br8Var.a.getWidth() > 0) {
            return yv1Var.Wd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        yv1 yv1Var = this.a;
        if (!yv1Var.l8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (yv1Var.getParentActivity() != null) {
                if (yv1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    ts1 ts1Var = yv1Var.e0;
                    dc7 messageObject = pd2Var.getMessageObject();
                    dc7 messageObject2 = pd2Var.getMessageObject();
                    mr1 mr1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    e21 e21Var = yv1Var.Kc;
                    if (e21Var != null) {
                        e21Var.a(true);
                        yv1Var.Kc = null;
                    }
                    if (str != null && pd2Var.getMessageObject() != null) {
                        mr1Var = new mr1(yv1Var, pd2Var.getMessageObject().j1(), str, pd2Var, (byte) 1);
                        yv1Var.Kc = mr1Var;
                    } else {
                        yv1Var.Kc = null;
                    }
                    ts1Var.w0(keyboardButtonProto, messageObject, messageObject2, mr1Var);
                }
            }
        }
    }

    @Override
    public final void P1(pd2 pd2Var) {
        bxb bxbVar;
        TLRPC.ChatParticipant chatParticipant;
        dxb P0;
        k2d currentUser = pd2Var.getCurrentUser();
        yv1 yv1Var = this.a;
        if (nm.G1(yv1Var.getParentActivity()) && (bxbVar = yv1Var.e) != null && currentUser != null && !qe2.V(bxbVar)) {
            mk7 messagesController = yv1Var.getMessagesController();
            long j = yv1Var.e.id;
            long j2 = currentUser.id;
            sp6 sp6Var = (sp6) messagesController.v1.f(j);
            if (sp6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    chatParticipant = P0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) sp6Var.f(j2);
            d(pd2Var, chatParticipant);
        }
    }

    @Override
    public final void Q(pd2 pd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() != null) {
            if (yv1Var.Ga == null) {
                qb9 qb9Var = new qb9(yv1Var.getParentActivity());
                yv1Var.Ga = qb9Var;
                yv1Var.q1.addView(qb9Var, euh.e(-1, -1, 48));
            }
            qb9 qb9Var2 = yv1Var.Ga;
            HashMap hashMap = qb9Var2.a;
            ArrayList arrayList = qb9Var2.c;
            arrayList.clear();
            int i = qb9Var2.d;
            t9f h = t9f.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = zz6.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    mvc mvcVar = (mvc) obj;
                    long j2 = mvcVar.peer.user_id;
                    if (j2 != 0 && mk7.w1(i).b2(Long.valueOf(mvcVar.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = mk7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                g0c g0cVar = (g0c) arrayList4.get(i3);
                if (g0cVar instanceof q0c) {
                    long j3 = g0cVar.id;
                    if (j3 != j && !gj3.B(j3)) {
                        if (gj3.D(g0cVar.id)) {
                            k2d b2 = mk7.w1(i).b2(Long.valueOf(g0cVar.id));
                            if (b2 != null && !faf.v(b2) && !faf.z(b2) && !faf.C(b2.id)) {
                                int i4 = g0cVar.folder_id;
                                long j4 = g0cVar.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            bxb O0 = mk7.w1(i).O0(Long.valueOf(-g0cVar.id));
                            if (O0 != null && !O0.forum && !qe2.r0(O0) && ((!O0.gigagroup || qe2.N(O0)) && (!qe2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                                int i5 = g0cVar.folder_id;
                                long j5 = g0cVar.id;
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
            String b = qb9.b(pd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && gj3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                pb9 pb9Var = new pb9(qb9Var2, pd2Var, arrayList5, new n99(qb9Var2, b, (byte) 13));
                pb9Var.setBounds(0, 0, qb9Var2.getMeasuredWidth(), qb9Var2.getMeasuredHeight());
                pb9Var.setCallback(qb9Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, pb9Var);
                }
            }
        }
    }

    @Override
    public final void Q1(pd2 pd2Var) {
        dc7 messageObject = pd2Var.getMessageObject();
        yv1 yv1Var = this.a;
        yv1Var.A5 = messageObject;
        yv1Var.L7();
    }

    @Override
    public final hw1 R() {
        return this.a.ad;
    }

    @Override
    public final go8 R1() {
        return this.a.fb;
    }

    @Override
    public final void S(dc7 dc7Var) {
        this.a.s.put(dc7Var, Boolean.TRUE);
    }

    @Override
    public final void S0(pd2 pd2Var) {
        int i;
        int i2;
        hs1 hs1Var;
        dc7 primaryMessageObject = pd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.l3 = !primaryMessageObject.l3;
            primaryMessageObject.M1 = true;
            yv1 yv1Var = this.a;
            es1 es1Var = yv1Var.E0;
            if (es1Var != null && (hs1Var = yv1Var.G0) != null && hs1Var.y < 0) {
                for (int childCount = es1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = yv1Var.E0.getChildAt(childCount);
                    yv1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && vzg.d(childAt)) {
                        i2 = yv1Var.r7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            yv1Var.ud(primaryMessageObject, false);
            an5 an5Var = yv1Var.T1;
            if (an5Var != null) {
                an5Var.f(true);
            }
            if (i >= 0 && pd2Var.getCurrentMessagesGroup() == null) {
                yv1Var.G0.g1(i, i2);
            }
        }
    }

    @Override
    public final void S1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new dm2(str2, str, false), 0, spannableString.length(), 33);
        nm.g(spannableString);
        v41.b0(this.a).i(fj6.M0(2131751945, null)).j();
    }

    @Override
    public final void T0(pd2 pd2Var, float f, float f2) {
        this.a.f6(pd2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final boolean T1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.T1(long):boolean");
    }

    @Override
    public final boolean U0(defpackage.pd2 r41, defpackage.gvc r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.U0(pd2, gvc):boolean");
    }

    @Override
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
        int i;
        int i2;
        ck7 ck7Var;
        Integer num;
        au5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        yv1 yv1Var = this.a;
        if (isEmpty) {
            i = ((e) yv1Var).currentAccount;
            pv8 pv8Var = new pv8(yv1Var, i, k2dVar, null, null, yv1Var.Na);
            pd2Var.getLocationOnScreen(new int[2]);
            pv8Var.p2 = pd2Var.getNameStatusX();
            pv8Var.q2 = pd2Var.getNameStatusY();
            pv8Var.t2 = pd2Var.getScaleX();
            pv8Var.r2 = pd2Var.getLeft();
            pv8Var.s2 = pd2Var.getTop();
            pv8Var.u2 = pd2Var;
            int f = faf.f(k2dVar);
            if (f >= 7) {
                i2 = ((e) yv1Var).currentAccount;
                l01 l01Var = mk7.w1(i2).K3;
                if (l01Var != null) {
                    ck7Var = l01Var.g(f);
                } else {
                    ck7Var = null;
                }
                if (ck7Var != null) {
                    num = Integer.valueOf(ck7Var.f());
                } else {
                    num = null;
                }
                pv8Var.o2 = num;
            } else {
                pv8Var.o2 = Integer.valueOf(yv1Var.getThemedColor(yle.l8[f]));
            }
            an anVar = pd2Var.cb;
            if (anVar != null && (anVar.f[0] instanceof cn)) {
                pv8Var.t2 *= 0.95f;
                if (document != null) {
                    cg0 cg0Var = new cg0(yv1Var.getParentActivity());
                    tqb d = bt3.d(document.thumbs, yle.g6, 0.2f, false);
                    TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = au5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && dc7.W2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = au5.b(document);
                        str2 = "160_160";
                    }
                    au5 au5Var = b;
                    String str3 = str2;
                    cg0Var.setLayerNum(7);
                    cg0Var.setRoundRadius(nm.M(4.0f));
                    cg0Var.k(au5Var, str3, au5.c(y, document), "140_140", d, document);
                    if (dc7.P4(document)) {
                        Integer num2 = pv8Var.o2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = yv1Var.getThemedColor(yle.p6);
                        }
                        cg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        pv8Var.w2 = dc7.n1(document);
                    } else {
                        pv8Var.w2 = dc7.n1(document);
                    }
                    pv8Var.v2 = cg0Var;
                    pv8Var.y2 = true;
                }
            }
            yv1Var.showDialog(pv8Var);
            return;
        }
        f21.u(yv1Var.getParentActivity(), "https://" + yv1Var.getMessagesController().S2 + "/nft/" + str);
    }

    @Override
    public final void V1(pd2 pd2Var) {
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.o6();
            messageObject.M1 = true;
            pd2Var.P1();
            pd2Var.requestLayout();
            this.a.H0.M(messageObject, false, false);
        }
    }

    @Override
    public final void W(int i) {
        CharSequence S2;
        int i2;
        SpannableStringBuilder X2;
        int i3;
        yv1 yv1Var = this.a;
        try {
            if (i == 0) {
                yv1Var.A5();
                pt1 pt1Var = yv1Var.S3;
                if (pt1Var != null) {
                    pt1Var.l(0L, 84, null, new vu1(this, (byte) 1));
                    yv1Var.S3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = fj6.x(yv1Var.getMessagesController().N3, true);
                if (yv1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) yv1Var).currentAccount;
                    X2 = nm.X2(fj6.G(a1f.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) yv1Var).currentAccount;
                    X2 = nm.X2(fj6.G(a1f.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                v41.b0(yv1Var).G(2131624312, 6, X2).k(true);
                yv1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = fj6.x(yv1Var.getMessagesController().N3, true);
                v41 b0 = v41.b0(yv1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) nm.X2(fj6.G(yv1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    S2 = nm.S2(fj6.M0(2131743383, null), -1, 0, new vu1(this, (byte) 2), null);
                } else if (yv1Var.getMessagesController().N3 <= 0) {
                    S2 = "";
                } else {
                    S2 = nm.S2(fj6.a0(null, null, 2131743382, x2), -1, 0, new vu1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(S2);
                b0.getClass();
                v31 v31Var = new v31(b0.X(), b0.c);
                v31Var.g(2131624312, 36, 36, new String[0]);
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
                v31Var.b.setText(append2);
                v31Var.b.setSingleLine(false);
                v31Var.b.setMaxLines(6);
                b0.b(v31Var, 7000).k(true);
                oy0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final String W0(pd2 pd2Var) {
        yv1 yv1Var;
        int i;
        if (pd2Var.getMessageObject() != null && (i = (yv1Var = this.a).Gc) != 0 && i == pd2Var.getMessageObject().j1() && yv1Var.Hc == 3) {
            return yv1Var.Jc;
        }
        return null;
    }

    @Override
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
        a aVar;
        yv1 yv1Var = this.a;
        aVar = ((e) yv1Var).actionBar;
        boolean z = true;
        if (!aVar.D() && !yv1Var.m8()) {
            if (pd2Var != null && pd2Var.getMessageObject() != null && pd2Var.getMessageObject().E4()) {
                x1(pd2Var, 10);
                return;
            }
            if (!qe2.c0(yv1Var.e) && !yv1Var.u8()) {
                z = false;
            }
            k(k2dVar, z);
            return;
        }
        yv1Var.cb(pd2Var, f, f2, true);
    }

    @Override
    public final boolean X() {
        if (this.a.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean X1(dc7 dc7Var) {
        return !this.a.s.containsKey(dc7Var);
    }

    @Override
    public final CharacterStyle Y(pd2 pd2Var) {
        yv1 yv1Var;
        int i;
        if (pd2Var.getMessageObject() != null && (i = (yv1Var = this.a).Gc) != 0 && i == pd2Var.getMessageObject().j1() && yv1Var.Hc == 1) {
            return yv1Var.Ic;
        }
        return null;
    }

    @Override
    public final void Y0(pd2 pd2Var) {
        if (pd2Var.getMessageObject().M3()) {
            b1();
            return;
        }
        yv1 yv1Var = this.a;
        if (!yv1Var.E3 && yv1Var.E0 != null && yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
            if (yv1Var.N2 == null) {
                int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
                if (indexOfChild != -1) {
                    an5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yv1Var.N2 = D4;
                    D4.v(fj6.M0(2131748971, null));
                } else {
                    return;
                }
            }
            dc7 messageObject = pd2Var.getMessageObject();
            if (messageObject != null) {
                k2d currentUser = pd2Var.getCurrentUser();
                float compactForwardHintTop = pd2Var.getCompactForwardHintTop();
                if (Float.isNaN(compactForwardHintTop)) {
                    if (currentUser != null && currentUser.id == 0) {
                        compactForwardHintTop = (pd2Var.getMeasuredHeight() - Math.max(0, pd2Var.getBottom() - ((View) pd2Var.getParent()).getMeasuredHeight())) - nm.M(50.0f);
                    } else {
                        compactForwardHintTop = nm.M(22.0f);
                        if (!messageObject.c4() && pd2Var.R9 && pd2Var.C9 != null) {
                            compactForwardHintTop += nm.M(20.0f);
                        }
                    }
                }
                if (yv1Var.F7(pd2Var, compactForwardHintTop) > nm.M(80.0f)) {
                    yv1Var.N2.z(yv1Var.E7(pd2Var, pd2Var.getForwardNameCenterX()), yv1Var.F7(pd2Var, compactForwardHintTop) - nm.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        yv1 yv1Var = this.a;
        yv1Var.getSendMessagesHelper().m0(true, pd2Var.getMessageObject(), keyboardInlineButton, null, null, yv1Var);
    }

    @Override
    public final boolean Z1(pd2 pd2Var) {
        dc7 messageObject;
        if (pd2Var == null) {
            messageObject = null;
        } else {
            messageObject = pd2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            yv1 yv1Var = this.a;
            if (yv1Var.k4 != 1 && !yv1Var.i8() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(bxb bxbVar) {
        SpannableStringBuilder spannableStringBuilder;
        yv1 yv1Var = this.a;
        ts1 ts1Var = yv1Var.e0;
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
            String K = qe2.K(bxbVar, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                yv1Var.e0.setFieldText(spannableStringBuilder);
                nm.i3(new vu1(this, (byte) 8), 200L);
            }
        }
    }

    @Override
    public final boolean a0() {
        boolean z;
        yv1 yv1Var = this.a;
        if (!yv1Var.m8()) {
            z = ((e) yv1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        dc7 messageObject;
        TLRPC.Message message;
        qoc qocVar;
        if (pd2Var != null && pageBlock != null) {
            yv1 yv1Var = this.a;
            if (yv1Var.getParentActivity() != null && (messageObject = pd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (qocVar = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    tt9 tt9Var = (tt9) arrayList2.get(i);
                    if (tt9Var instanceof gu9) {
                        arrayList.add(((gu9) tt9Var).w0);
                    } else if (tt9Var instanceof su9) {
                        arrayList.add(((su9) tt9Var).w0);
                    } else if (tt9Var instanceof yt9) {
                        ArrayList arrayList3 = ((yt9) tt9Var).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((nt9) obj).b);
                        }
                    } else if (tt9Var instanceof ku9) {
                        ArrayList arrayList4 = ((ku9) tt9Var).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((nt9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.U1(null, yv1Var, null);
                    return s0.n1(null, null, null, null, null, null, null, indexOf, new tu1(yv1Var, arrayList), null, 0L, 0L, 0L, true, new su1(qocVar, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    public final void b(k2d k2dVar) {
        SpannableStringBuilder spannableStringBuilder;
        yv1 yv1Var = this.a;
        ts1 ts1Var = yv1Var.e0;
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
            String p = faf.p(k2dVar);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(sh4.q(faf.k(k2dVar, false), " "));
                spannableString.setSpan(new c7f(String.valueOf(k2dVar.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            yv1Var.e0.setFieldText(spannableStringBuilder);
            nm.i3(new vu1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
        a aVar;
        dc7 messageObject;
        if (bxbVar == null) {
            return;
        }
        yv1 yv1Var = this.a;
        aVar = ((e) yv1Var).actionBar;
        if (!aVar.D() && !yv1Var.m8()) {
            if (!z && bxbVar.signature_profiles && (messageObject = pd2Var.getMessageObject()) != null && dc7.E0(messageObject.k) != 1271266957) {
                yv1Var.Pa(gj3.n(messageObject.k.from_id));
                return;
            } else {
                g(pd2Var, bxbVar, i, z);
                return;
            }
        }
        yv1Var.cb(pd2Var, f, f2, true);
    }

    @Override
    public final void b1() {
        yv1 yv1Var = this.a;
        yv1Var.o6();
        UndoView undoView = yv1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, yv1Var.q6, null);
    }

    @Override
    public final void b2(pd2 pd2Var, float f, float f2) {
        dc7 messageObject = pd2Var.getMessageObject();
        int i = messageObject.D;
        yv1 yv1Var = this.a;
        if (i == 16) {
            aec aecVar = messageObject.k.action;
            int i2 = 0;
            if (aecVar instanceof yec) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(yv1Var.a()));
                ArrayList<ukc> arrayList = ((yec) aecVar).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    ukc ukcVar = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(gj3.n(ukcVar)));
                }
                ?? tLObject = new TLObject();
                tLObject.msg_id = messageObject.j1();
                ze zeVar = new ze(3, null, yv1Var.getParentActivity());
                ?? tLMethod = new TLMethod();
                tLMethod.call = tLObject;
                tLMethod.limit = yv1Var.getMessagesController().r4.O3.f();
                zeVar.setOnCancelListener(new xu0(this, yv1Var.getConnectionsManager().sendRequest(tLMethod, new hp0(this, zeVar, hashSet, (Object) tLObject, messageObject, (byte) 5)), (byte) 2));
                zeVar.r(600L);
                return;
            }
            k2d k2dVar = yv1Var.f;
            if (k2dVar != null) {
                boolean X4 = messageObject.X4();
                l2d l2dVar = yv1Var.z8;
                if (l2dVar != null && l2dVar.video_calls_available) {
                    i2 = 1;
                }
                ulf.m(k2dVar, X4, i2, yv1Var.getParentActivity(), yv1Var.getMessagesController().c2(yv1Var.f.id), yv1Var.getAccountInstance());
                return;
            }
            return;
        }
        yv1Var.f6(pd2Var, true, false, f, f2, messageObject.W3(), false, false);
    }

    @Override
    public final boolean c() {
        a aVar;
        a aVar2;
        boolean z;
        yv1 yv1Var = this.a;
        aVar = ((e) yv1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) yv1Var).actionBar;
            if (!aVar2.D() && !yv1Var.m8()) {
                z = ((e) yv1Var).inPreviewMode;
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
    public final void c0(dc7 dc7Var) {
        if (dc7.Z4(dc7Var.k)) {
            this.a.Pb(dc7Var, true);
        }
    }

    @Override
    public final void c1(pd2 pd2Var) {
        yv1 yv1Var = this.a;
        if (!yv1Var.getMessagesController().l5()) {
            ze zeVar = new ze(3, null, yv1Var.getParentActivity());
            zeVar.r(200L);
            yv1Var.getMessagesController().T0(new xi7(this, zeVar, pd2Var, (byte) 13));
            return;
        }
        if (pd2Var.getMessageObject() != null) {
            pd2Var.getMessageObject().u2 = Boolean.FALSE;
        }
        pd2Var.e4();
    }

    public final void d(pd2 pd2Var, TLObject tLObject) {
        bxb bxbVar;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        ule uleVar;
        k2d currentUser = pd2Var.getCurrentUser();
        yv1 yv1Var = this.a;
        yv1Var.getUserConfig().f();
        if (nm.G1(yv1Var.getParentActivity()) && (bxbVar = yv1Var.e) != null && currentUser != null && !qe2.V(bxbVar)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == yv1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == yv1Var.getUserConfig().e()) {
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
                Activity parentActivity = yv1Var.getParentActivity();
                i = ((e) yv1Var).currentAccount;
                uleVar = ((e) yv1Var).resourceProvider;
                phe.b(parentActivity, i, -yv1Var.e.id, currentUser, str2, z6, z7, z3, uleVar);
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                    if (((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == yv1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((TLRPC.ChatParticipant) tLObject).rank;
            } else if (qe2.T(yv1Var.e)) {
                ?? tLMethod = new TLMethod();
                yv1Var.getMessagesController();
                tLMethod.channel = mk7.k1(yv1Var.e);
                tLMethod.participant = yv1Var.getMessagesController().n1(currentUser.id);
                yv1Var.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new kg2(this, pd2Var, (byte) 8));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = yv1Var.getParentActivity();
            i = ((e) yv1Var).currentAccount;
            uleVar = ((e) yv1Var).resourceProvider;
            phe.b(parentActivity2, i, -yv1Var.e.id, currentUser, str2, z62, z72, z3, uleVar);
        }
    }

    @Override
    public final void d0(String str) {
        yv1 yv1Var = this.a;
        xs1 xs1Var = yv1Var.h1;
        if (xs1Var == null || xs1Var.getVisibility() != 0) {
            ws1 ws1Var = yv1Var.X;
            if ((ws1Var == null || ws1Var.getVisibility() != 0) && yv1Var.e0 != null && str != null && str.length() > 0) {
                ts1 ts1Var = yv1Var.e0;
                ts1Var.setFieldText("@" + str + " ");
                yv1Var.e0.u1();
            }
        }
    }

    @Override
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.v6(pd2Var, reactionCount, z, f, f2);
    }

    @Override
    public final void d2() {
        this.a.Y7();
    }

    public final void e(pd2 pd2Var, boolean z, boolean z2, boolean z3) {
        dc7 primaryMessageObject;
        int i;
        int i2;
        hs1 hs1Var;
        if (pd2Var == null || (primaryMessageObject = pd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        yv1 yv1Var = this.a;
        es1 es1Var = yv1Var.E0;
        if (es1Var != null && (hs1Var = yv1Var.G0) != null && hs1Var.y < 0) {
            for (int childCount = es1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = yv1Var.E0.getChildAt(childCount);
                yv1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && vzg.d(childAt)) {
                    i2 = yv1Var.r7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && pd2Var.getCurrentMessagesGroup() == null) {
            hs1 hs1Var2 = yv1Var.G0;
            if (z3) {
                yv1Var.E0.getClass();
                hs1Var2.h1(RecyclerView.U(pd2Var), pd2Var.getTop() - ((int) yv1Var.Y9), false);
            } else {
                hs1Var2.g1(i, i2);
            }
        }
        yv1Var.g1 = z2;
        yv1Var.ud(primaryMessageObject, false);
        yv1Var.g1 = false;
    }

    @Override
    public final void e0(pd2 pd2Var, int i) {
        boolean z = pd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        yv1 yv1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) pd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (yv1Var.q6 != j) {
                yv1Var.presentFragment(yv1.ra(j));
            } else {
                yv1Var.t1.e(false, false);
            }
        }
        if (pd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            yv1Var.presentFragment(ProfileActivity.m3(((TLRPC.TL_messageMediaGiveawayResults) pd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void e1(pd2 pd2Var) {
        dc7 dc7Var;
        long j;
        int i;
        ArrayList arrayList;
        og2 og2Var;
        xb7 xb7Var;
        int i2;
        yv1 yv1Var = this.a;
        qb9 qb9Var = yv1Var.Ga;
        if (qb9Var != null) {
            HashMap hashMap = qb9Var.a;
            pb9 pb9Var = (pb9) hashMap.get(qb9.b(pd2Var));
            o41 o41Var = null;
            if (pb9Var != null) {
                dc7Var = pb9Var.I;
            } else {
                dc7Var = null;
            }
            pb9 pb9Var2 = (pb9) yv1Var.Ga.a.get(qb9.b(pd2Var));
            if (pb9Var2 != null && (i2 = pb9Var2.V) != -1) {
                j = pb9Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (dc7Var != null && j != 0) {
                Activity parentActivity = yv1Var.getParentActivity();
                i = ((e) yv1Var).currentAccount;
                boolean z = false;
                if (!qk.h(parentActivity, i, j, false)) {
                    if (dc7Var.h1() != 0 && (xb7Var = (xb7) yv1Var.U6.f(dc7Var.h1())) != null) {
                        arrayList = xb7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = zt6.t(dc7Var);
                    }
                    if (j == t9f.h(t9f.w0).n) {
                        z = true;
                    }
                    long j2 = j;
                    og2 og2Var2 = new og2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        og2Var2.run();
                        og2Var = null;
                    } else {
                        og2Var = og2Var2;
                    }
                    o41Var = v41.v(yv1Var.getParentActivity(), yv1Var, null, 1, j2, 1, yv1Var.getThemedColor(yle.oj), yv1Var.getThemedColor(yle.qj), 5000, false, og2Var);
                    o41Var.k = true;
                    o41Var.k(o41Var.e instanceof z31);
                }
            }
            pb9 pb9Var3 = (pb9) hashMap.get(qb9.b(pd2Var));
            if (pb9Var3 != null) {
                if (o41Var == null) {
                    pb9Var3.V = -1;
                    pb9Var3.d();
                    return;
                }
                t31 t31Var = o41Var.e;
                if (!(t31Var instanceof v31)) {
                    pb9Var3.d();
                    return;
                }
                v31 v31Var = (v31) t31Var;
                pb9Var3.a0 = v31Var;
                v31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = pb9Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(pb9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final void e2(pd2 pd2Var) {
        yv1 yv1Var = this.a;
        yv1Var.gb.k(pd2Var, yv1Var, true);
        yv1Var.E0.P0(false);
    }

    public final boolean f() {
        yv1 yv1Var = this.a;
        if (!faf.D(yv1Var.f)) {
            bxb bxbVar = yv1Var.e;
            if (bxbVar != null) {
                if (qe2.T(bxbVar) && !yv1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void f1(defpackage.pd2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.f1(pd2):void");
    }

    @Override
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
        e(pd2Var, z, true, z2);
    }

    public final void g(defpackage.pd2 r29, defpackage.bxb r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.g(pd2, bxb, int, boolean):void");
    }

    @Override
    public final void g0(pd2 pd2Var) {
        dc7 messageObject = pd2Var.getMessageObject();
        zhc zhcVar = messageObject.k.fwd_from;
        if (zhcVar != null && !TextUtils.isEmpty(zhcVar.psa_type)) {
            String N0 = fj6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = fj6.M0(2131746125, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            dc7.d(spannableStringBuilder, false);
            xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
            yv1 yv1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((ub7) arrayList.get(i)).l & 1) != 0) {
                        dc7 dc7Var = (dc7) currentMessagesGroup.d.get(i);
                        if (dc7Var != messageObject) {
                            int childCount = yv1Var.E0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = yv1Var.E0.getChildAt(i2);
                                if (childAt instanceof pd2) {
                                    pd2 pd2Var2 = (pd2) childAt;
                                    if (dc7Var.U(pd2Var2.getMessageObject())) {
                                        pd2Var = pd2Var2;
                                    }
                                }
                            }
                            messageObject = dc7Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            yv1Var.Cc(messageObject, spannableStringBuilder, 1);
            pd2Var.d4(1, false, true);
        }
    }

    @Override
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject != null) {
            int a = rs8.a(messageObject);
            boolean a2 = uvg.a(a, 7);
            yv1 yv1Var = this.a;
            if (a2) {
                v41.b0(yv1Var).Q(2131624007, 36, rs8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                yv1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                pd2Var.a0(true);
            } else if (yv1Var.getParentActivity() != null) {
                if (yv1Var.G2 == null) {
                    int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    an5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yv1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<nd2> pollButtons = pd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        nd2 nd2Var = pollButtons.get(i4);
                        float y = ((pd2Var.getY() + nd2Var.b) - nm.M(4.0f)) - yv1Var.Y9;
                        yv1Var.J2 = nm.M(13.3f) + nd2Var.a;
                        int h = oq1.h(6.0f, nd2Var.b, i3);
                        yv1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = yv1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        yv1Var.E0.C0(0, (int) f, null);
                        yv1Var.I2 = pd2Var;
                        return;
                    }
                }
                yv1Var.Hc(pd2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final boolean g2(int i) {
        boolean z;
        lr5 lr5Var;
        lr5 lr5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        yv1 yv1Var = this.a;
        z = ((e) yv1Var).inPreviewMode;
        if (z && yv1Var.sa) {
            lr5Var = ((e) yv1Var).parentLayout;
            if (lr5Var != null) {
                lr5Var2 = ((e) yv1Var).parentLayout;
                ((ActionBarLayout) lr5Var2).p();
            }
            return true;
        }
        return !c();
    }

    public final void h(pd2 pd2Var, k2d k2dVar) {
        if (k2dVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", k2dVar.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, pd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new yv1(bundle));
            }
        }
    }

    @Override
    public final boolean h0(defpackage.pd2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.h0(pd2, boolean):boolean");
    }

    @Override
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        rn1 rn1Var;
        og2 og2Var;
        boolean z;
        ule uleVar;
        long j;
        g8a g8aVar;
        int i;
        boolean z2;
        int i2;
        h8a h8aVar;
        int i3;
        float f;
        an5 an5Var;
        int i4;
        px9 px9Var;
        x02 x02Var;
        boolean z3;
        long j2;
        x02 x02Var2;
        ArrayList arrayList = null;
        if (!dc7Var.g5() && !dc7Var.t4()) {
            if (!dc7.f5(dc7Var.k) && !dc7Var.u4()) {
                if (dc7Var.W3()) {
                    MediaController x = MediaController.x();
                    ArrayList G = this.a.H0.G();
                    yv1 yv1Var = this.a;
                    long j3 = yv1Var.i7;
                    boolean z4 = !yv1Var.H0.R;
                    if (yv1Var.B4) {
                        long b = yv1Var.b();
                        z3 = z4;
                        j2 = b;
                    } else {
                        z3 = z4;
                        j2 = 0;
                    }
                    boolean m0 = x.m0(G, dc7Var, j3, z3, null, j2);
                    if (m0 && (x02Var2 = this.a.g4) != null) {
                        x02Var2.a(dc7Var, "open_media", ve4.f(dc7Var), null, true);
                    }
                    return m0;
                }
            } else {
                if (pd2Var.T2()) {
                    float voiceHeaderTop = pd2Var.getVoiceHeaderTop() + pd2Var.getY();
                    yv1 yv1Var2 = this.a;
                    if (voiceHeaderTop >= yv1Var2.Y9) {
                        yv1Var2.ga = dc7Var.j1();
                        this.a.ha = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(dc7Var);
                if (!Q) {
                    this.a.ga = 0;
                }
                MediaController x2 = MediaController.x();
                if (Q) {
                    arrayList = this.a.p6(dc7Var, false);
                }
                x2.q0(arrayList, false);
                if (Q && (x02Var = this.a.g4) != null) {
                    x02Var.a(dc7Var, "open_media", ve4.f(dc7Var), null, true);
                }
                return Q;
            }
        } else {
            i8a i8aVar = this.a.Ia;
            if (i8aVar == null || i8aVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!dc7Var.c4()) {
                            v41.b0(this.a).w(2131232827, fj6.M0(2131742924, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ia = new i8a(this.a.getParentActivity());
                i8a i8aVar2 = this.a.Ia;
                if (!dc7Var.c4()) {
                    rn1Var = this.a.Pb(dc7Var, true);
                } else {
                    rn1Var = null;
                }
                if (!dc7Var.c4()) {
                    og2Var = this.a.Ob(dc7Var);
                } else {
                    og2Var = null;
                }
                Activity activity = i8aVar2.a;
                g8a g8aVar2 = i8aVar2.c;
                i8aVar2.c0 = rn1Var;
                i8aVar2.d0 = og2Var;
                h8a h8aVar2 = i8aVar2.R;
                if (h8aVar2 != null) {
                    g8aVar2.removeView(h8aVar2);
                    i8aVar2.R = null;
                }
                i8aVar2.S = pd2Var;
                dc7 messageObject = pd2Var.getMessageObject();
                i8aVar2.Q = messageObject;
                if (messageObject != null && messageObject.u4()) {
                    z = true;
                } else {
                    z = false;
                }
                i8aVar2.W = z;
                pd2 pd2Var2 = i8aVar2.S;
                if (pd2Var2 != null) {
                    uleVar = pd2Var2.getResourcesProvider();
                } else {
                    uleVar = null;
                }
                i8aVar2.P = uleVar;
                if (i8aVar2.S != null) {
                    i8aVar2.Y = 0.0f;
                    i8aVar2.Z = pd2Var.h;
                    if (pd2Var.getParent() instanceof View) {
                        View view = (View) pd2Var.getParent();
                        i8aVar2.Y = view.getY() + i8aVar2.Y;
                        i8aVar2.Z = view.getY() + i8aVar2.Z;
                    }
                    int width = i8aVar2.S.getWidth();
                    int height = i8aVar2.S.getHeight();
                    if (i8aVar2.W) {
                        height = Math.min(nm.M(360.0f), Math.min(width, nm.q.y));
                    }
                    i8aVar2.O = height - i8aVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / nm.p);
                    j = 0;
                    int i5 = height;
                    g8aVar = g8aVar2;
                    h8a h8aVar3 = new h8a(i8aVar2, i8aVar2.getContext(), t9f.w0, i8aVar2.S.getResourcesProvider(), width, i5);
                    i8aVar2.R = h8aVar3;
                    i8aVar2.S.v0(h8aVar3);
                    i8aVar2.R.u0(i8aVar2.S);
                    i8aVar2.R.setDelegate(new ll2((byte) 27));
                    h8a h8aVar4 = i8aVar2.R;
                    dc7 dc7Var2 = i8aVar2.Q;
                    xb7 currentMessagesGroup = i8aVar2.S.getCurrentMessagesGroup();
                    pd2 pd2Var3 = i8aVar2.S;
                    h8aVar4.P3(dc7Var2, currentMessagesGroup, pd2Var3.I, pd2Var3.H, false, false);
                    if (!i8aVar2.W) {
                        r60 r60Var = new r60();
                        i8aVar2.a0 = r60Var;
                        h8a h8aVar5 = i8aVar2.R;
                        r60Var.i = h8aVar5;
                        h8aVar5.ud = r60Var;
                        if (h8aVar5.getSeekBarWaveform() != null) {
                            z8a seekBarWaveform = i8aVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = i8aVar2.s;
                            pd2 pd2Var4 = seekBarWaveform.n;
                            if (pd2Var4 != null) {
                                pd2Var4.invalidate();
                            }
                        }
                    }
                    i8aVar2.L = false;
                    g8aVar.addView(i8aVar2.R, new FrameLayout.LayoutParams(i8aVar2.S.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    g8aVar = g8aVar2;
                    i = 360;
                }
                TextureView textureView = i8aVar2.T;
                if (textureView != null) {
                    g8aVar.removeView(textureView);
                    i8aVar2.T = null;
                }
                if (i8aVar2.W) {
                    i8aVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    i8aVar2.T = textureView2;
                    g8aVar.addView(textureView2, 0, euh.c(i, i));
                }
                yff yffVar = MediaController.x().m0;
                if (yffVar != null) {
                    yffVar.f0();
                }
                yff yffVar2 = i8aVar2.x;
                if (yffVar2 != null) {
                    yffVar2.f0();
                    i8aVar2.x.l0();
                    i8aVar2.x = null;
                }
                pd2 pd2Var5 = i8aVar2.S;
                if (pd2Var5 != null && pd2Var5.getMessageObject() != null) {
                    pg4.I(i8aVar2.S.getMessageObject().K1);
                    File L = pg4.L(i8aVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        pg4.I(i8aVar2.S.getMessageObject().K1);
                        L = pg4.P(i8aVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && i8aVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(i8aVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        i8aVar2.x = new yff();
                        if (i8aVar2.W) {
                            px9Var = px9.h(i8aVar2.S.getMessageObject(), L);
                        } else {
                            px9Var = null;
                        }
                        i8aVar2.X = px9Var;
                        if (px9Var != null) {
                            i8aVar2.x.A0(Collections.singletonList(px9Var));
                        }
                        yff yffVar3 = i8aVar2.x;
                        yffVar3.N = new v87(i8aVar2, (byte) 23);
                        if (i8aVar2.a0 != null) {
                            yffVar3.O = new xa8(i8aVar2, (byte) 21);
                        }
                        if (i8aVar2.W) {
                            yffVar3.z0(i8aVar2.T);
                        }
                        i8aVar2.x.i0(Uri.fromFile(L), "other");
                        i8aVar2.x.g0();
                        sw3 sw3Var = i8aVar2.I;
                        if (sw3Var != null) {
                            sw3Var.s = i8aVar2.x;
                            sw3Var.a();
                        }
                    }
                    yv1 yv1Var3 = this.a;
                    yv1Var3.showDialog(yv1Var3.Ia);
                    return false;
                }
                an5 an5Var2 = i8aVar2.y;
                if (an5Var2 != null) {
                    g8aVar.removeView(an5Var2);
                    i8aVar2.y = null;
                }
                dc7 dc7Var3 = i8aVar2.Q;
                if (dc7Var3 != null && dc7Var3.c4()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dc7 dc7Var4 = i8aVar2.Q;
                if (dc7Var4 != null && dc7.E0(dc7Var4.k) != t9f.h(i8aVar2.Q.K1).e()) {
                    an5 an5Var3 = new an5(activity, 3);
                    i8aVar2.y = an5Var3;
                    an5Var3.r(true);
                    if (z2) {
                        long E0 = dc7.E0(i8aVar2.Q.k);
                        int i6 = (E0 > j ? 1 : (E0 == j ? 0 : -1));
                        dc7 dc7Var5 = i8aVar2.Q;
                        String str = "";
                        if (i6 > 0) {
                            k2d b2 = mk7.w1(dc7Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = faf.k(b2, true);
                            }
                        } else {
                            bxb O0 = mk7.w1(dc7Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        an5 an5Var4 = i8aVar2.y;
                        if (i8aVar2.W) {
                            i4 = 2131743005;
                        } else {
                            i4 = 2131742925;
                        }
                        an5Var4.v(nm.X2(fj6.a0(null, null, i4, str)));
                    } else {
                        an5 an5Var5 = i8aVar2.y;
                        if (i8aVar2.W) {
                            i3 = 2131743006;
                        } else {
                            i3 = 2131742926;
                        }
                        an5Var5.v(nm.X2(fj6.M0(i3, null)));
                    }
                    i8aVar2.y.s(12.0f);
                    an5 an5Var6 = i8aVar2.y;
                    if (!z2 && !i8aVar2.S.I) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    an5Var6.setPadding(nm.M(f), 0, 0, 0);
                    boolean z5 = i8aVar2.W;
                    an5 an5Var7 = i8aVar2.y;
                    if (z5) {
                        an5Var7.q(0.5f, 0.0f);
                        an5Var = i8aVar2.y;
                        an5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        an5Var7.q(0.0f, nm.M(34.0f));
                        an5Var = i8aVar2.y;
                        an5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    an5Var.x(14.0f);
                    an5 an5Var8 = i8aVar2.y;
                    an5Var8.h = an5.a(an5Var8.getText(), i8aVar2.y.getTextPaint());
                    boolean z6 = i8aVar2.W;
                    an5 an5Var9 = i8aVar2.y;
                    pd2 pd2Var6 = i8aVar2.S;
                    if (z6) {
                        g8aVar.addView(an5Var9, euh.d((int) ((pd2Var6.getWidth() / nm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((i8aVar2.S.getHeight() + i8aVar2.O) / nm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        g8aVar.addView(an5Var9, euh.d((int) ((pd2Var6.getWidth() / nm.p) * 0.6f), 150.0f, 17, ((((i8aVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + i8aVar2.S.getBoundsLeft()) / nm.p) + 1.0f, ((-75.0f) - ((i8aVar2.S.getHeight() / nm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    i8aVar2.y.y();
                }
                TextView textView = i8aVar2.H;
                if (textView != null) {
                    g8aVar.removeView(textView);
                    i8aVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                i8aVar2.H = textView2;
                textView2.setTextColor(-1);
                i8aVar2.H.setTypeface(nm.o());
                boolean o = yle.I.o();
                TextView textView3 = i8aVar2.H;
                if (o) {
                    textView3.setBackground(yle.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(yle.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                i8aVar2.H.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(6.0f));
                u0i.a(i8aVar2.H);
                TextView textView4 = i8aVar2.H;
                if (z2) {
                    i2 = 2131742930;
                } else {
                    i2 = 2131742927;
                }
                textView4.setText(fj6.M0(i2, null));
                i8aVar2.H.setOnClickListener(new d8a(i8aVar2, (byte) 1));
                g8aVar.addView(i8aVar2.H, euh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (h8aVar = i8aVar2.R) != null && h8aVar.getMessageObject() != null && i8aVar2.R.getMessageObject().k != null) {
                    i8aVar2.R.getMessageObject().k.media_unread = false;
                    i8aVar2.R.invalidate();
                }
                yv1 yv1Var32 = this.a;
                yv1Var32.showDialog(yv1Var32.Ia);
                return false;
            }
        }
        return false;
    }

    public final void i(bxb bxbVar) {
        if (bxbVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", bxbVar.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override
    public final void i2() {
        yv1 yv1Var = this.a;
        if (yv1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", yv1Var.q6);
            bundle.putInt("start_from", 10);
            yv1Var.presentFragment(new gu6(bundle, yv1Var.t1.getSharedMediaPreloader()));
            return;
        }
        v41.b0(yv1Var).Q(2131624228, 36, nm.S2(fj6.H(',', "UnlockSimilarChannelsPremium", yv1Var.getMessagesController().r4.j2.f()), -1, 0, new vu1(this, (byte) 4), null)).j();
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        yv1 yv1Var = this.a;
        if (!yv1Var.l8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) hmd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (yv1Var.getParentActivity() != null) {
                if (yv1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        dz0 dz0Var = new dz0(1, (ule) yv1Var.Na, (Context) yv1Var.getParentActivity(), false);
                        dz0Var.D();
                        dz0Var.R = str;
                        dz0Var.S = false;
                        dz0Var.T = true;
                        CharSequence[] charSequenceArr = {fj6.M0(2131751690, null)};
                        zi ziVar = new zi(yv1Var, str, (byte) 3);
                        dz0Var.O = charSequenceArr;
                        dz0Var.N = ziVar;
                        yv1Var.showDialog(dz0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        yv1Var.za(null, tL_inlineButtonTypeUrl.url, true, pd2Var, pd2Var.getMessageObject());
                        try {
                            pd2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void j1(pd2 pd2Var, float f, float f2) {
        pb9 pb9Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        qb9 qb9Var = this.a.Ga;
        if (qb9Var != null && (pb9Var = (pb9) qb9Var.a.get(qb9.b(pd2Var))) != null) {
            mb9[] mb9VarArr = pb9Var.x;
            RectF rectF = pb9Var.r;
            if (pb9Var.Q) {
                float f4 = (f - rectF.left) + pb9Var.Y;
                float f5 = (f2 - rectF.top) + pb9Var.Z;
                int floor = (int) Math.floor((f4 - (nm.M(9.0f) - (nm.M(11.0f) / 2.0f))) / nm.M(53.0f));
                if ((-nm.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = mvh.b(floor, 0, mb9VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (pb9Var.V != i) {
                    pb9Var.a.performHapticFeedback(3, 1);
                    pb9Var.V = i;
                    for (int i2 = 0; i2 < mb9VarArr.length; i2++) {
                        mb9 mb9Var = mb9VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (mb9Var.p != z) {
                            ValueAnimator valueAnimator = mb9Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            mb9Var.p = z;
                            float f7 = mb9Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            mb9Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            mb9Var.n.addUpdateListener(mb9Var);
                            mb9Var.n.setInterpolator(ob9.a);
                            mb9Var.n.start();
                        }
                        mb9 mb9Var2 = mb9VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (mb9Var2.m != z2) {
                            ValueAnimator valueAnimator2 = mb9Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            mb9Var2.m = z2;
                            float f8 = mb9Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            mb9Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            mb9Var2.k.addUpdateListener(mb9Var2);
                            mb9Var2.k.setInterpolator(ob9.a);
                            mb9Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    public final void k(k2d k2dVar, boolean z) {
        int i;
        int i2;
        int i3;
        if (k2dVar != null) {
            long j = k2dVar.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                yv1 yv1Var = this.a;
                k2d k2dVar2 = yv1Var.f;
                if (k2dVar2 != null && k2dVar2.id == j && yv1Var.k4 == 0 && yv1Var.t1 != null) {
                    i3 = ((e) yv1Var).currentAccount;
                    if (kt0.n0(i3, k2dVar.id) != null) {
                        yv1Var.t1.e(false, false);
                        return;
                    }
                } else if (k2dVar.bot) {
                    i = ((e) yv1Var).currentAccount;
                    kt0 n0 = kt0.n0(i, k2dVar.id);
                    if (n0 != null) {
                        yv1Var.presentFragment(n0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", k2dVar.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                k2d k2dVar3 = yv1Var.f;
                if (k2dVar3 != null && k2dVar3.id == k2dVar.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = yv1Var.getParentActivity();
                i2 = ((e) yv1Var).classGuid;
                nm.l3(parentActivity, i2);
                yv1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void k1(pd2 pd2Var) {
        br8 br8Var = this.a.Wd;
        if (br8Var != null && br8Var.n == pd2Var) {
            br8Var.x.getClass();
        }
    }

    @Override
    public final zje k2() {
        return this.a.D9;
    }

    @Override
    public final void l0(pd2 pd2Var, int i, int i2) {
        dc7 messageObject;
        x2c V0;
        String str;
        yv1 yv1Var = this.a;
        an5 an5Var = yv1Var.T1;
        if (an5Var != null) {
            an5Var.f(true);
        }
        if (yv1Var.getParentActivity() != null && (messageObject = pd2Var.getMessageObject()) != null && (V0 = messageObject.V0()) != null && V0.country != null) {
            try {
                str = new Locale("", V0.country).getDisplayCountry(fj6.D0().y);
            } catch (Exception e) {
                ug4.g(e, true);
                str = V0.country;
            }
            an5 an5Var2 = new an5(yv1Var.getParentActivity(), 3);
            an5Var2.r(true);
            an5Var2.O = Layout.Alignment.ALIGN_NORMAL;
            an5Var2.d = -1L;
            an5Var2.a0 = true;
            an5Var2.e = true;
            an5Var2.s(12.0f);
            yv1Var.T1 = an5Var2;
            an5Var2.u0 = new oj1(this, an5Var2, (byte) 23);
            an5Var2.v(nm.X2(fj6.a0(null, null, 2131750771, str)));
            yv1Var.T1.l(yv1Var.P, null);
            yv1Var.q1.addView(yv1Var.T1, euh.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            yv1Var.q1.post(new kr1(this, pd2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final void l2(pd2 pd2Var) {
        this.a.Wa(pd2Var);
    }

    @Override
    public final boolean m1(pd2 pd2Var, final gvc gvcVar, final boolean z) {
        ukc ukcVar;
        int i;
        ukc ukcVar2;
        int i2;
        boolean z3 = dc7.z3(pd2Var.getMessageObject().k);
        yv1 yv1Var = this.a;
        if (z3) {
            TLRPC.Message message = pd2Var.getMessageObject().k;
            if (message != null) {
                ukcVar2 = message.from_id;
            } else {
                ukcVar2 = null;
            }
            long n = gj3.n(ukcVar2);
            v41 b0 = v41.b0(yv1Var);
            i2 = ((e) yv1Var).currentAccount;
            b0.Q(2131624133, 36, nm.X2(fj6.a0(null, null, 2131743500, gj3.k(i2, n)))).k(true);
            return false;
        } else if (!pd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = pd2Var.getMessageObject().k;
            if (message2 != null) {
                ukcVar = message2.from_id;
            } else {
                ukcVar = null;
            }
            long n2 = gj3.n(ukcVar);
            v41 b02 = v41.b0(yv1Var);
            i = ((e) yv1Var).currentAccount;
            b02.Q(2131624133, 36, nm.X2(fj6.a0(null, null, 2131743501, gj3.k(i, n2)))).k(true);
            return false;
        } else if (!yv1Var.getUserConfig().p()) {
            v41.b0(yv1Var).Q(2131624228, 36, nm.S2(fj6.M0(2131743477, null), -1, 2, new vu1(this, (byte) 5), null)).k(true);
            return false;
        } else {
            final long M = qe2.M(yv1Var.e, yv1Var.y8, true);
            final oha sendMessagesHelper = yv1Var.getSendMessagesHelper();
            final dc7 messageObject = pd2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(dc7.E0(messageObject.k)), Integer.valueOf(messageObject.j1()), Integer.valueOf(gvcVar.id));
            sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
            ?? tLMethod = new TLMethod();
            tLMethod.completed = new ArrayList<>();
            tLMethod.incompleted = new ArrayList<>();
            tLMethod.msg_id = messageObject.j1();
            tLMethod.peer = sendMessagesHelper.getMessagesController().n1(dc7.E0(messageObject.k));
            if (z) {
                tLMethod.completed.add(Integer.valueOf(gvcVar.id));
            } else {
                tLMethod.incompleted.add(Integer.valueOf(gvcVar.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    oha ohaVar = oha.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final cn7 messagesStorage = ohaVar.getMessagesStorage();
                        dc7 dc7Var = messageObject;
                        final long E0 = dc7.E0(dc7Var.k);
                        final int j1 = dc7Var.j1();
                        final int i3 = gvcVar.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        js3 js3Var = messagesStorage.a;
                        final long j = M;
                        js3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.fm7.run():void");
                            }
                        });
                        ohaVar.getMessagesController().d4((y1d) tLObject, false);
                    }
                    nm.h3(new ga4(ohaVar, hash, z2, (byte) 4));
                }
            });
            return true;
        }
    }

    @Override
    public final void n() {
        org.telegram.messenger.a.t();
        boolean z = z21.a;
        org.telegram.messenger.a.q();
        f21.u(this.a.getParentActivity(), z21.g);
    }

    @Override
    public final boolean n1() {
        yv1 yv1Var = this.a;
        if (yv1Var.q1.getMeasuredWidth() > yv1Var.q1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean o1(dc7 dc7Var) {
        lu1 lu1Var;
        yv1 yv1Var = this.a;
        if (yv1Var.Pb == 0 || dc7Var.j1() != yv1Var.Pb || dc7.E0(dc7Var.k) != yv1Var.q6 || yv1Var.k4 != 0) {
            if ((dc7.E0(dc7Var.k) == 1271266957 || ((lu1Var = yv1Var.H0) != null && lu1Var.R)) && yv1Var.k4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void p(pd2 pd2Var) {
        yv1 yv1Var = this.a;
        yv1Var.getNotificationCenter().k(ex7.t3, Long.valueOf(yv1Var.q6), pd2Var);
    }

    @Override
    public final boolean p1(pd2 pd2Var, int i) {
        yv1 yv1Var = this.a;
        if (yv1Var.Gc != 0 && pd2Var.getMessageObject() != null && yv1Var.Gc == pd2Var.getMessageObject().j1() && yv1Var.Hc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        jmc jmcVar;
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
        ule uleVar;
        ule uleVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        dc7 messageObject = pd2Var.getMessageObject();
        TLRPC.MessageMedia r1 = dc7.r1(messageObject);
        if (messageMedia != null && messageObject != null && (r1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
            d5d d5dVar = messageMedia.webpage;
            if (d5dVar != null) {
                z1(pd2Var, d5dVar, d5dVar.url, messageMedia.safe);
                return;
            }
            k3c k3cVar = messageMedia.geo;
            yv1 yv1Var = this.a;
            if (k3cVar != null) {
                if (nm.L1(yv1Var)) {
                    lk6 lk6Var = new lk6(3);
                    uleVar2 = ((e) yv1Var).resourceProvider;
                    lk6Var.setResourceProvider(uleVar2);
                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                    tL_message.local_id = -1;
                    tL_message.peer_id = yv1Var.getMessagesController().C1(yv1Var.a());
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
                    lk6Var.Y0 = false;
                    lk6Var.O0(new dc7(t9f.w0, tL_message, false, false));
                    yv1Var.presentFragment(lk6Var);
                }
            } else if (dc7.Z2(messageMedia.document)) {
                oy2.e().m(yv1Var.getParentActivity());
                oy2.e().l(new iv1(this, tL_messageMediaPoll, pollAnswer, pd2Var));
                oy2 e = oy2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (dc7.T2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                dc7 messageObject2 = pd2Var.getMessageObject();
                uleVar = ((e) yv1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, uleVar, 200);
            } else if (dc7.X3(messageMedia.document)) {
                dc7 dc7Var = MediaController.x().y0;
                if (MediaController.x().H(messageObject) && dc7Var != null) {
                    boolean z3 = dc7Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.x().G()) {
                            MediaController.x().Q(dc7Var);
                            return;
                        } else {
                            MediaController.x().P(dc7Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message V5 = yv1.V5(message);
                V5.media = messageMedia;
                V5.attachPath = mr8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) yv1Var).currentAccount;
                dc7 dc7Var2 = new dc7(i8, V5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                dc7Var2.m0 = z;
                arrayList.add(dc7Var2);
                if (MediaController.x().H(messageObject)) {
                    MediaController.x().l(false, true, false, false);
                }
                MediaController.x().m0(arrayList, dc7Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !dc7.Y4(document5)) {
                    i6 = ((e) yv1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    th4 th4Var = new th4(i6, messageObject, document6, mr8.c(i, messageObject.k));
                    if (th4Var.g) {
                        pg4.I(i6).g(document6);
                        th4Var.a();
                        pd2Var.Z();
                        return;
                    } else if (!th4Var.f) {
                        pg4.I(i6).a0(document6, messageObject, 2, 0);
                        th4Var.a();
                        pd2Var.Z();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message V52 = yv1.V5(message2);
                        V52.media = messageMedia;
                        V52.attachPath = mr8.c(i, message2);
                        i7 = ((e) yv1Var).currentAccount;
                        dc7 dc7Var3 = new dc7(i7, V52, false, true);
                        if (dc7.y(messageMedia.document)) {
                            PhotoViewer.s0().U1(null, yv1Var, yv1Var.Na);
                            PhotoViewer s0 = PhotoViewer.s0();
                            if (dc7Var3.D != 0) {
                                j = yv1Var.q6;
                                j2 = yv1Var.i7;
                                j3 = yv1Var.b();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            s0.m1(dc7Var3, yv1Var, j, j2, j3, yv1Var.pb);
                            return;
                        }
                        try {
                            nm.v2(dc7Var3, yv1Var.getParentActivity(), yv1Var.Na, false);
                            return;
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                            yv1Var.L4(dc7Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || dc7.Y4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message V53 = yv1.V5(message3);
                    V53.media = messageMedia3;
                    V53.attachPath = mr8.c(-2, message3);
                    i5 = ((e) yv1Var).currentAccount;
                    arrayList3.add(new dc7(i5, V53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (jmcVar = tL_messageMediaPoll.results) != null && (messageMedia2 = jmcVar.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || dc7.Y4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message V54 = yv1.V5(message3);
                    V54.media = messageMedia2;
                    V54.attachPath = mr8.c(-3, message3);
                    jmc jmcVar2 = tL_messageMediaPoll.results;
                    V54.message = jmcVar2.solution;
                    V54.entities = jmcVar2.solution_entities;
                    i4 = ((e) yv1Var).currentAccount;
                    arrayList3.add(new dc7(i4, V54, false, true));
                    arrayList2.add(-3);
                }
                hre.b(tL_messageMediaPoll.poll, yv1Var.getUserConfig().e());
                gmc gmcVar = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = gmcVar.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = gmcVar.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || dc7.Y4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message V55 = yv1.V5(message3);
                        V55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        V55.message = tL_textWithEntities2.text;
                        V55.entities = tL_textWithEntities2.entities;
                        V55.attachPath = mr8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) yv1Var).currentAccount;
                        arrayList3.add(new dc7(i3, V55, false, true));
                        arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
                    }
                }
                if (i10 > -1 && !arrayList3.isEmpty()) {
                    messageObject.s0 = arrayList2;
                    PhotoViewer.s0().U1(null, yv1Var, yv1Var.Na);
                    PhotoViewer.s0().o1(arrayList3, i10, yv1Var.a(), 0L, 0L, yv1Var.qb);
                }
            }
        }
    }

    @Override
    public final void r0(defpackage.pd2 r26, float r27, float r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.r0(pd2, float, float, boolean):void");
    }

    @Override
    public final void s0() {
        pd2 pd2Var;
        dc7 messageObject;
        rn l;
        yv1 yv1Var = this.a;
        if (!yv1Var.E3 && !apa.u0 && yv1Var.E0 != null && yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
            an5 an5Var = yv1Var.M2;
            if (an5Var != null) {
                if (an5Var.c0) {
                    return;
                }
            } else {
                int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
                if (indexOfChild != -1) {
                    an5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yv1Var.M2 = D4;
                    D4.d = 10000L;
                    D4.n(yv1Var.getParentActivity().getResources().getDrawable(2131232827).mutate());
                    yv1Var.M2.v(fj6.M0(2131753716, null));
                } else {
                    return;
                }
            }
            int childCount = yv1Var.E0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = yv1Var.E0.getChildAt(i);
                if ((childAt instanceof pd2) && (messageObject = (pd2Var = (pd2) childAt).getMessageObject()) != null && dc7.Z4(messageObject.k) && (l = pd2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !yv1Var.M2.c0) {
                    ImageReceiver photoImage = pd2Var.getPhotoImage();
                    float F7 = yv1Var.F7(pd2Var, photoImage.P0);
                    float f = photoImage.R0;
                    View view = (View) pd2Var.getParent();
                    float F72 = yv1Var.F7(pd2Var, -pd2Var.getTop());
                    if (F7 <= nm.M(80.0f)) {
                        continue;
                    } else if ((F7 + f) - F72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        yv1Var.pc = pd2Var;
                        an5 an5Var2 = yv1Var.M2;
                        an5Var2.u0 = new so1(yv1Var, (byte) 11);
                        an5Var2.z(yv1Var.E7(pd2Var, pd2Var.getNoSoundIconCenterX()), F7, true);
                        apa.E(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void s1(pd2 pd2Var, boolean z) {
        e(pd2Var, z, false, false);
    }

    @Override
    public final void t() {
        this.a.Vc();
    }

    @Override
    public final void t1(zb7 zb7Var) {
        StaticLayout staticLayout = zb7Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = zb7Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new dm2(zb7Var.O, charSequence, false), 0, spannableString.length(), 33);
            nm.g(spannableString);
            v41.b0(this.a).i(fj6.M0(2131751945, null)).j();
        }
    }

    @Override
    public final void u(pd2 pd2Var, whc whcVar) {
        nr1 nr1Var;
        int i;
        yl7 yl7Var;
        dc7 messageObject = pd2Var.getMessageObject();
        if (whcVar instanceof yhc) {
            yv1 yv1Var = this.a;
            e21 e21Var = yv1Var.Kc;
            if (e21Var != null) {
                e21Var.a(true);
                yv1Var.Kc = null;
            }
            if (pd2Var.getMessageObject() == null) {
                yv1Var.Kc = null;
                nr1Var = null;
            } else {
                nr1Var = new nr1(yv1Var, pd2Var.getMessageObject().j1(), pd2Var, (byte) 1);
                yv1Var.Kc = nr1Var;
            }
            i = ((e) this.a).currentAccount;
            h7b v = h7b.v(i, false);
            Objects.requireNonNull(nr1Var);
            jp1 jp1Var = new jp1(nr1Var, (byte) 11);
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            ule F = h7b.F();
            if (messageObject != null && context != null) {
                long E0 = dc7.E0(messageObject.k);
                int j1 = messageObject.j1();
                ?? tLObject = new TLObject();
                tLObject.peer = mk7.w1(v.a).n1(E0);
                tLObject.msg_id = j1;
                ?? tLMethod = new TLMethod();
                JSONObject u = ny0.u(F, false);
                if (u != null) {
                    ?? tLObject2 = new TLObject();
                    tLMethod.theme_params = tLObject2;
                    tLObject2.data = u.toString();
                }
                tLMethod.invoice = tLObject;
                yl7Var = new yl7(v, ConnectionsManager.getInstance(v.a).sendRequest(tLMethod, new rv0(v, messageObject, (Object) tLObject, jp1Var, (byte) 23)), (byte) 24);
            } else {
                yl7Var = null;
            }
            if (yl7Var != null) {
                nr1Var.b = yl7Var;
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
                whc whcVar2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                if (whcVar2 instanceof xhc) {
                    xhc xhcVar = (xhc) whcVar2;
                    if (xhcVar == whcVar) {
                        i2 = arrayList.size();
                    }
                    TLRPC.TL_message V5 = yv1.V5(message);
                    if (!TextUtils.isEmpty(xhcVar.attachPath)) {
                        V5.attachPath = xhcVar.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        V5.attachPath = message.attachPath;
                    }
                    V5.media = xhcVar.media;
                    V5.noforwards = true;
                    arrayList.add(new dc7(messageObject.K1, V5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer s0 = PhotoViewer.s0();
                yv1 yv1Var2 = this.a;
                s0.U1(null, yv1Var2, yv1Var2.Na);
                PhotoViewer.s0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.qb);
            }
        }
    }

    @Override
    public final void u0(pd2 pd2Var, f18 f18Var) {
        TLRPC.Message message;
        if (pd2Var == null) {
            f18Var.run();
            return;
        }
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.B4() || messageObject.m3()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        f18Var.run();
    }

    @Override
    public final boolean v0(defpackage.pd2 r43, org.telegram.tgnet.TLRPC.PollAnswer r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.v0(pd2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final String w(long j) {
        ukc ukcVar;
        String D0;
        yv1 yv1Var = this.a;
        if (!faf.w(yv1Var.f)) {
            bxb bxbVar = yv1Var.e;
            if (bxbVar != null && !qe2.V(bxbVar) && (D0 = yv1Var.getMessagesController().D0(yv1Var.e.id, j)) != null) {
                return D0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = yv1Var.v4;
            if (tL_forumTopic != null && (ukcVar = tL_forumTopic.from_id) != null && (ukcVar.user_id == j || ukcVar.channel_id == j || ukcVar.chat_id == j)) {
                return fj6.M0(2131743437, null);
            }
        }
        return null;
    }

    @Override
    public final void w0(pd2 pd2Var, long j) {
        Bundle k = zt6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, pd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new yv1(k));
        }
    }

    @Override
    public final boolean x0(pd2 pd2Var) {
        int i;
        dc7 messageObject;
        TLRPC.Message message;
        if (pd2Var != null) {
            yv1 yv1Var = this.a;
            if (yv1Var.getParentActivity() != null) {
                i = ((e) yv1Var).currentAccount;
                if (mk7.w1(i).I4() && (messageObject = pd2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
                    if (!messageObject.M2 || message.translatedRichMessage == null) {
                        return messageObject.u(yv1Var.e);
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
    public final void x1(pd2 pd2Var, int i) {
        d5d d5dVar;
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        k2d k2dVar;
        String M0;
        int i4;
        k2d k2dVar2;
        int i5;
        d5d d5dVar2;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        final boolean z;
        dc7 messageObject = pd2Var.getMessageObject();
        boolean z2 = false;
        fv1 fv1Var = null;
        fv1 fv1Var2 = null;
        File file = null;
        fv1 fv1Var3 = null;
        fv1 fv1Var4 = null;
        if (i == 19) {
            e21 e21Var = this.a.Kc;
            if (e21Var != null) {
                e21Var.a(true);
            }
            yv1 yv1Var = this.a;
            if (pd2Var.getMessageObject() != null) {
                fv1Var2 = new fv1(this, pd2Var, (byte) 2);
            }
            yv1Var.Kc = fv1Var2;
            yv1 yv1Var2 = this.a;
            final e21 e21Var2 = yv1Var2.Kc;
            final Activity parentActivity = yv1Var2.getParentActivity();
            final ule resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            e21Var2.d();
            e21Var2.b = new to0(atomicBoolean, (byte) 0);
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
            bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(-messageObject.d1()));
            if (O0 != null && qe2.V(O0)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            mp0.e(messageObject, new ubf(atomicBoolean, e21Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final e21 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final ule g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override
                public final void a(Object obj) {
                    phd phdVar = (phd) obj;
                    if (!this.a.get()) {
                        this.b.b();
                        boolean z3 = phdVar instanceof qhd;
                        boolean z4 = this.c;
                        String str = this.d;
                        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                        Activity activity = this.f;
                        ule uleVar = this.g;
                        if (z3) {
                            xo0.d(z4, str, (qhd) phdVar, tL_messageMediaGiveaway3, activity, uleVar);
                        } else if (phdVar instanceof rhd) {
                            xo0.e(z4, str, (rhd) phdVar, tL_messageMediaGiveaway3, activity, uleVar);
                        }
                    }
                }
            }, new no0(atomicBoolean, e21Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = z21.a;
            org.telegram.messenger.a.q();
            f21.u(this.a.getParentActivity(), z21.g);
        } else if (i == 84) {
            this.a.Va(pd2Var);
        } else if (i == 80) {
            yv1 yv1Var3 = this.a;
            bo boVar = at8.K1;
            if (yv1Var3.getParentActivity() != null) {
                yv1Var3.showDialog(new at8(yv1Var3.getContext(), yv1Var3.getCurrentAccount(), messageObject, yv1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (d5dVar2 = messageMedia4.webpage) != null && d5dVar2.cached_page != null) {
                x02 x02Var = this.a.g4;
                if (x02Var != null) {
                    String str = d5dVar2.url;
                    ef4 ef4Var = x02Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(ef4Var.a) || uptimeMillis - ef4Var.b >= 1000) {
                        ef4Var.a = str;
                        ef4Var.b = uptimeMillis;
                        x02Var.a(messageObject, "open_iv", null, null, false);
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
                k2dVar2 = mk7.w1(i5).b2(Long.valueOf(j2));
            } else {
                k2dVar2 = null;
            }
            yv1 yv1Var4 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (k2dVar2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", k2dVar2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                yv1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File j1 = nm.j1();
                    j1.mkdirs();
                    file = new File(j1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                yv1Var4.showDialog(new rh8(yv1Var4, null, k2dVar2, null, file, kh8.i(str2, false), str4, str5, yv1Var4.Na));
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new yv1(zt6.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                k2dVar = mk7.w1(i4).b2(Long.valueOf(j3));
            } else {
                k2dVar = null;
            }
            if (k2dVar != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    M0 = messageObject.a2.toString();
                } else if (!TextUtils.isEmpty(k2dVar.phone)) {
                    M0 = mob.l(new StringBuilder("+"), k2dVar.phone, kh8.g());
                } else {
                    String str6 = dc7.s1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = kh8.g().f(str6);
                    } else {
                        M0 = fj6.M0(2131747364, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", k2dVar.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new cw2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.E4()) {
                this.a.ja(messageObject, false, false);
                if (messageObject.T0 != null) {
                    e21 e21Var3 = this.a.Kc;
                    if (e21Var3 != null) {
                        e21Var3.a(true);
                    }
                    yv1 yv1Var5 = this.a;
                    if (pd2Var.getMessageObject() != null) {
                        fv1Var3 = new fv1(this, pd2Var, (byte) 4);
                    }
                    yv1Var5.Kc = fv1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    yv1 yv1Var6 = this.a;
                    f21.t(parentActivity2, parse, true, false, false, yv1Var6.Kc, null, false, yv1Var6.getMessagesController().r4.S2.f, false, false);
                    return;
                }
                return;
            }
            d5d e2 = messageObject.e2();
            if (e2 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
                e2 = messageMedia2.webpage;
            }
            d5d d5dVar3 = e2;
            if (d5dVar3 != null) {
                if (d5dVar3.attributes != null) {
                    for (int i6 = 0; i6 < d5dVar3.attributes.size(); i6++) {
                        if ((d5dVar3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) d5dVar3.attributes.get(i6)).storyItem) != null) {
                            storyItem.dialogId = gj3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.j1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, fgb.a(this.a.E0));
                            return;
                        }
                    }
                }
                if (!this.a.Ea(d5dVar3.url, pd2Var, null, messageObject.j1(), 2)) {
                    e21 e21Var4 = this.a.Kc;
                    if (e21Var4 != null) {
                        e21Var4.a(true);
                    }
                    yv1 yv1Var7 = this.a;
                    if (pd2Var.getMessageObject() != null) {
                        fv1Var4 = new fv1(this, pd2Var, (byte) 5);
                    }
                    yv1Var7.Kc = fv1Var4;
                    f21.t(this.a.getParentActivity(), Uri.parse(d5dVar3.url), true, true, false, this.a.Kc, null, false, true, false, false);
                }
            }
        } else {
            if (i == 24) {
                z2 = true;
            }
            TLRPC.Message message2 = messageObject.k;
            if (message2 != null && (messageMedia = message2.media) != null) {
                d5dVar = messageMedia.webpage;
            } else {
                d5dVar = null;
            }
            if (d5dVar != null && d5dVar.url != null) {
                Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(d5dVar.url);
                e21 e21Var5 = this.a.Kc;
                if (e21Var5 != null) {
                    e21Var5.a(true);
                }
                yv1 yv1Var8 = this.a;
                if (pd2Var.getMessageObject() != null) {
                    fv1Var = new fv1(this, pd2Var, (byte) 3);
                }
                yv1Var8.Kc = fv1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (zz6.e0(i2).r0(group) == null) {
                        this.a.Kc.d();
                        ?? tLMethod = new TLMethod();
                        ?? tLObject = new TLObject();
                        tLObject.short_name = group;
                        tLMethod.stickerset = tLObject;
                        i3 = ((e) this.a).currentAccount;
                        this.a.Kc.b = new xe(this, ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new la1(this, z2, (byte) 1)), (byte) 22);
                        return;
                    }
                }
                f21.t(this.a.getParentActivity(), Uri.parse(d5dVar.url), true, true, false, this.a.Kc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final int y0() {
        yv1 yv1Var = this.a;
        es1 es1Var = yv1Var.E0;
        if (es1Var == null) {
            return 0;
        }
        return (es1Var.getMeasuredHeight() - yv1Var.E0.getPaddingBottom()) - ((int) yv1Var.Y9);
    }

    @Override
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
        e(pd2Var, z, false, z2);
    }

    @Override
    public final void z(pd2 pd2Var, float f, float f2) {
        yv1 yv1Var = this.a;
        yv1Var.f6(pd2Var, false, false, f, f2, true, false, false);
        yv1Var.E0.getClass();
        yv1Var.Xc(RecyclerView.U(pd2Var));
    }

    @Override
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        Uri parse;
        boolean z2;
        fv1 fv1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && f21.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        yv1 yv1Var = this.a;
        x02 x02Var = yv1Var.g4;
        if (x02Var != null) {
            x02Var.b(pd2Var.getMessageObject(), str);
        }
        e21 e21Var = yv1Var.Kc;
        if (e21Var != null) {
            e21Var.a(true);
        }
        if (pd2Var.getMessageObject() == null) {
            fv1Var = null;
        } else {
            fv1Var = new fv1(this, pd2Var, (byte) 6);
        }
        yv1Var.Kc = fv1Var;
        if (!z2 && !f21.g(parse, false, null)) {
            qk.o0(yv1Var, str, true, true, true, !z2, yv1Var.Kc, d5dVar, yv1Var.Na);
        } else {
            f21.t(yv1Var.getParentActivity(), parse, true, true, false, yv1Var.Kc, null, false, true, false, false);
        }
    }
}
