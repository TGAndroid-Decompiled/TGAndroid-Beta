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
public final class kv1 implements hd2 {
    public final yv1 a;

    public kv1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override
    public final void A(od2 od2Var) {
        xa7 messageObject;
        if (od2Var != null && (messageObject = od2Var.getMessageObject()) != null && messageObject.k != null) {
            int j1 = messageObject.j1();
            yv1 yv1Var = this.a;
            if (yv1Var.Gc != j1 || yv1Var.Hc != 7) {
                p5c n1 = yv1Var.getMessagesController().n1(xa7.E0(messageObject.k));
                ?? tLMethod = new TLMethod();
                tLMethod.peer = n1;
                tLMethod.id = j1;
                d21 d21Var = yv1Var.Kc;
                if (d21Var != null) {
                    d21Var.a(true);
                    yv1Var.Kc = null;
                }
                lr1 lr1Var = new lr1(yv1Var, j1, od2Var, (byte) 2);
                lr1Var.b = new nj1(yv1Var, r3, (byte) 15);
                yv1Var.Kc = lr1Var;
                lr1Var.d();
                int[] iArr = {yv1Var.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new zn1(yv1Var, lr1Var, iArr, od2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final boolean A1(od2 od2Var, tub tubVar) {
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
        vs1 vs1Var;
        us1 us1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(pe2.K(tubVar, false));
        yv1 yv1Var = this.a;
        if (!isEmpty && yv1Var.e != null && (((vs1Var = yv1Var.h1) == null || vs1Var.getVisibility() != 0) && ((us1Var = yv1Var.X) == null || us1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        tub tubVar2 = yv1Var.e;
        if (tubVar2 != null && ((yv1Var.w4 == 0 || yv1Var.B4) && (!pe2.T(tubVar2) || yv1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        tub tubVar3 = yv1Var.e;
        if (tubVar3 != null && tubVar3.id == tubVar.id && !yv1Var.u8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        ee0[] ee0VarArr = new ee0[i3 + 1 + i + i2];
        ee0VarArr[0] = ee0.d;
        if (i3 != 0) {
            if (tubVar.broadcast) {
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
        vub P0 = yv1Var.getMessagesController().P0(tubVar.id);
        if (P0 == null) {
            i5 = ((e) yv1Var).classGuid;
            yt5 m = yt5.m(b6f.w0, 0, tubVar);
            yt5 m2 = yt5.m(b6f.w0, 1, tubVar);
            if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
                str = "b";
            } else {
                str = null;
            }
            TLRPC.ChatPhoto chatPhoto = tubVar.photo;
            if (chatPhoto != null) {
                bitmapDrawable = chatPhoto.strippedBitmap;
            } else {
                bitmapDrawable = null;
            }
            i6 = i3;
            i7 = i;
            i8 = i2;
            str2 = null;
            zd0Var = new zd0(m, m2, null, str, null, null, bitmapDrawable, tubVar, ee0VarArr, new yd0(tubVar, i5, yv7.V, (byte) 0));
        } else {
            zd0Var = zd0.a(tubVar, P0, ee0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (sm4.k(zd0Var)) {
            sm4.t().P((ViewGroup) yv1Var.fragmentView, yv1Var.Na, zd0Var, new ag(this, tubVar, od2Var, (byte) 16));
            return true;
        }
        g16 K = g16.K(yv1Var, od2Var);
        K.b(2131232281, ki6.M0(2131747351, str2), new yu1(this, tubVar, (byte) 1), false);
        if (tubVar.broadcast) {
            i9 = 2131232103;
            i10 = 2131747376;
        } else {
            i9 = 2131232128;
            i10 = 2131747364;
        }
        K.l(i9, ki6.M0(i10, str2), new up1(this, od2Var, tubVar, (byte) 5), i6);
        K.l(2131232237, ki6.M0(2131748248, str2), new yu1(this, tubVar, (byte) 2), i7);
        K.l(2131232369, ki6.M0(2131753712, str2), new yu1(this, tubVar, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -nm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            yv1 yv1Var = this.a;
            gz3.E0(yv1Var, xa7Var, yv1Var.pb, str2, str3, str4, str, i, i2, -1, yv1Var.g8());
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override
    public final boolean C0(long j) {
        vub P0;
        yv1 yv1Var = this.a;
        tub tubVar = yv1Var.e;
        if (tubVar == null || pe2.V(tubVar)) {
            return false;
        }
        gj7 messagesController = yv1Var.getMessagesController();
        long j2 = yv1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        tub O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        xo6 xo6Var = (xo6) messagesController.v1.f(j2);
        if (xo6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) xo6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void D1(od2 od2Var) {
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (od2Var != null && document != null) {
            yv1 yv1Var = this.a;
            if (yv1Var.getParentLayout() != null && Z1(od2Var)) {
                boolean W3 = xa7.W3(document);
                od2Var.setScrimBlockBounds(rectF);
                g16 K = g16.K(yv1Var, od2Var);
                if (W3) {
                    i = 2131745473;
                } else {
                    i = 2131745493;
                }
                K.b(2131232129, ki6.M0(i, null), new up1(this, od2Var, document, (byte) 3), false);
                K.p = new vu1(od2Var, rectF, (byte) 0);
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
    public final void F(od2 od2Var) {
        xa7 messageObject = od2Var.getMessageObject();
        TLRPC.Message message = messageObject.k;
        message.summarizedOpen = !message.summarizedOpen;
        messageObject.v6(true);
        yv1 yv1Var = this.a;
        yv1Var.getMessagesStorage().d2(xa7.E0(messageObject.k), messageObject.k);
        yv1Var.getMessagesController().o4.h(messageObject, true, false);
        e(od2Var, true, false, true);
    }

    @Override
    public final void G0(od2 od2Var, boolean z) {
        e(od2Var, z, true, false);
    }

    @Override
    public final void G1(od2 od2Var, es0 es0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        int i3;
        int M;
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject != null && (message = messageObject.k) != null) {
            byte b = es0Var.a;
            TL_stars.StarsAmount starsAmount = null;
            yv1 yv1Var = this.a;
            if (b == 1) {
                long n = fj3.n(message.from_id);
                av1 av1Var = new av1(this, message, (byte) 0);
                Pattern pattern = qk.a;
                Activity parentActivity = yv1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = ki6.M0(2131743836, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.X2(ki6.a0(null, null, 2131743835, gj7.w1(b6f.w0).E1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                cke.X(editText, aje.A6, null);
                editText.setHint(ki6.M0(2131743834, null));
                cke.D(editText, aje.B6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(aje.R(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new jk(parentActivity)});
                if (ki6.a0) {
                    i3 = nm.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = nm.M(8.0f);
                if (ki6.a0) {
                    M = 0;
                } else {
                    M = nm.M(24.0f);
                }
                editText.setPadding(i3, M2, M, nm.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(ki6.M0(2131751527, null), new n(av1Var, editText, (byte) 1));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                zeVar.R = new mg(editText, (byte) 0);
                frameLayout.addView(editText, nqh.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                nm.i3(new b1(editText, (byte) 15), 100L);
                yv1Var.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                }
            } else if (b == 2) {
                if (message.suggested_post != null) {
                    i = ((e) yv1Var).currentAccount;
                    boolean A = pe2.A(i, yv1Var.e, 24);
                    if (A) {
                        i2 = ((e) yv1Var).currentAccount;
                        pe2.A(i2, yv1Var.e, 5);
                    }
                    di diVar = new di(this, message, A, messageObject, (byte) 6);
                    gsc gscVar = message.suggested_post;
                    if (gscVar != null) {
                        starsAmount = gscVar.price;
                    }
                    yv1Var.z5(diVar, uk.m(starsAmount), !A);
                }
            } else if (b == 3) {
                yv1Var.f6(od2Var, true, false, od2Var.getLastTouchX(), od2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                yv1Var.k2.k(messageObject.g2(), true);
            }
        }
    }

    @Override
    public final void H(defpackage.od2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.H(od2, int, float, float, boolean):void");
    }

    @Override
    public final void H0(defpackage.od2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.H0(od2):void");
    }

    @Override
    public final void I1() {
        wie wieVar;
        yv1 yv1Var = this.a;
        if (yv1Var.q1 != null && yv1Var.getParentActivity() != null) {
            Context context = yv1Var.q1.getContext();
            wieVar = ((e) yv1Var).resourceProvider;
            lk5.V0(context, yv1Var, wieVar, null);
        }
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
    public final boolean J1(nn nnVar) {
        x7c n1;
        int i;
        yv1 yv1Var = this.a;
        if (!yv1Var.getMessagesController().T3() && nnVar != null && !nnVar.standard) {
            long documentId = nnVar.getDocumentId();
            TLRPC.Document document = nnVar.document;
            if (document == null) {
                i = ((e) yv1Var).currentAccount;
                document = cn.e(i, documentId);
            }
            if (document != null && (n1 = xa7.n1(document)) != null) {
                sy6.e0(b6f.w0).o0(n1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(n1);
                e24 e24Var = new e24(yv1Var, yv1Var.getParentActivity(), yv1Var.Na, arrayList);
                w14 w14Var = e24Var.o1;
                w14Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(w14Var);
                w14Var.r = imageReceiver;
                if (w14Var.d) {
                    imageReceiver.H();
                }
                w14Var.s = true;
                w14Var.w.f(true, 1.0f);
                w14Var.r.X(yt5.b(document), "140_140", yt5.c(og4.y(document.thumbs, 90, false, null, false), document), "140_140", at3.d(document.thumbs, aje.g6, 0.2f, true), 0L, null, null, 0);
                w14Var.r.k0(7);
                ImageReceiver imageReceiver2 = w14Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = w14Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.n0(w14Var);
                boolean g8 = yv1Var.g8();
                e24Var.j0 = g8;
                e24Var.h = g8;
                yv1Var.showDialog(e24Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
        w02 w02Var;
        String str;
        yv1 yv1Var = this.a;
        if (!z && (w02Var = yv1Var.g4) != null) {
            xa7 messageObject = od2Var.getMessageObject();
            if (characterStyle instanceof k3f) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof gt4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            w02Var.b(messageObject, str);
        }
        yv1Var.t6(characterStyle, z, od2Var.getMessageObject(), od2Var);
    }

    @Override
    public final boolean L() {
        yv1 yv1Var = this.a;
        if (!n6f.B(yv1Var.f) && !n6f.D(yv1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean L1(od2 od2Var, final qzc qzcVar) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        zd0 b;
        int i2;
        vs1 vs1Var;
        us1 us1Var;
        if (!f()) {
            return false;
        }
        yv1 yv1Var = this.a;
        if (yv1Var.e != null && (((vs1Var = yv1Var.h1) == null || vs1Var.getVisibility() != 0) && ((us1Var = yv1Var.X) == null || us1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        tub tubVar = yv1Var.e;
        if (tubVar != null && ((yv1Var.w4 == 0 || yv1Var.B4) && (!pe2.T(tubVar) || yv1Var.e.megagroup))) {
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
        rzc c2 = yv1Var.getMessagesController().c2(qzcVar.id);
        if (c2 == null) {
            i = ((e) yv1Var).classGuid;
            b = zd0.b(qzcVar, i, ee0VarArr);
        } else {
            b = zd0.c(qzcVar, c2, ee0VarArr);
            if (!sm4.k(b)) {
                i2 = ((e) yv1Var).classGuid;
                b = zd0.b(qzcVar, i2, ee0VarArr);
            }
        }
        if (sm4.k(b)) {
            sm4.t().P((ViewGroup) yv1Var.fragmentView, yv1Var.Na, b, new ag(this, od2Var, qzcVar, (byte) 15));
            return true;
        }
        g16 K = g16.K(yv1Var, od2Var);
        K.b(2131232281, ki6.M0(2131747351, null), new Runnable(this) {
            public final kv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                qzc qzcVar2 = qzcVar;
                kv1 kv1Var = this.b;
                switch (b2) {
                    case 0:
                        kv1Var.k(qzcVar2, false);
                        return;
                    case 1:
                        kv1Var.b(qzcVar2);
                        return;
                    default:
                        kv1Var.a.Na(qzcVar2);
                        return;
                }
            }
        }, false);
        K.b(2131232128, ki6.M0(2131745157, null), new up1(this, od2Var, qzcVar, (byte) 4), false);
        K.l(2131232237, ki6.M0(2131748248, null), new Runnable(this) {
            public final kv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                qzc qzcVar2 = qzcVar;
                kv1 kv1Var = this.b;
                switch (b2) {
                    case 0:
                        kv1Var.k(qzcVar2, false);
                        return;
                    case 1:
                        kv1Var.b(qzcVar2);
                        return;
                    default:
                        kv1Var.a.Na(qzcVar2);
                        return;
                }
            }
        }, r2);
        K.l(2131232369, ki6.M0(2131753712, null), new Runnable(this) {
            public final kv1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                qzc qzcVar2 = qzcVar;
                kv1 kv1Var = this.b;
                switch (b2) {
                    case 0:
                        kv1Var.k(qzcVar2, false);
                        return;
                    case 1:
                        kv1Var.b(qzcVar2);
                        return;
                    default:
                        kv1Var.a.Na(qzcVar2);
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
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
        jr5 jr5Var;
        int i;
        long j;
        int i2;
        jr5 jr5Var2;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() != null && tLObject != null) {
            jr5Var = ((e) yv1Var).parentLayout;
            if (jr5Var != null) {
                jr5Var2 = ((e) yv1Var).parentLayout;
                if (((ActionBarLayout) jr5Var2).w()) {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            boolean z2 = tLObject instanceof tub;
            if (z2) {
                bundle.putLong("chat_id", ((tub) tLObject).id);
            } else if (tLObject instanceof qzc) {
                bundle.putLong("user_id", ((qzc) tLObject).id);
            } else {
                return;
            }
            tub tubVar = null;
            if (z && z2) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, yv1Var.getResourceProvider(), yv1Var.getParentActivity());
                cke.h(aje.A8, yv1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                a8 a8Var = new a8(yv1Var.getParentActivity(), false, false);
                a8Var.k(ki6.M0(2131747376, null), 2131232103, null);
                a8Var.setMinimumWidth(160);
                a8Var.setOnClickListener(new o81(this, (byte) 11));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(yv1Var.getParentActivity(), false, false);
                a8Var2.k(ki6.M0(2131746226, null), 2131232059, null);
                a8Var2.setMinimumWidth(160);
                a8Var2.setOnClickListener(new b0(this, (tub) tLObject, od2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                yv1 yv1Var2 = new yv1(bundle);
                yv1Var2.sa = true;
                yv1Var.presentFragmentAsPreviewWithMenu(yv1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                yv1Var.w5();
                return;
            }
            if (z2) {
                tubVar = (tub) tLObject;
            }
            if (pe2.V(tubVar)) {
                tub tubVar2 = (tub) tLObject;
                i = ((e) yv1Var).currentAccount;
                long j2 = -tubVar2.id;
                if (tubVar2.min) {
                    j = 0;
                } else {
                    j = tubVar2.access_hash;
                }
                i2 = ((e) yv1Var).currentAccount;
                xe4 xe4Var = new xe4(j2, j, 0, "open_channel", null, "channel_rec", null, ue4.g(i2), Utilities.b.nextLong());
                String i3 = ue4.i(i);
                if (i3 != null) {
                    ue4.e.postRunnable(new oe4(i3, xe4Var, (byte) 0));
                }
            }
            yv1Var.presentFragment(new yv1(bundle));
        }
    }

    @Override
    public final void O(od2 od2Var) {
        xa7 primaryMessageObject = od2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.sd(primaryMessageObject, false);
    }

    @Override
    public final void O1(od2 od2Var) {
        tub tubVar;
        TLRPC.ChatParticipant chatParticipant;
        vub P0;
        qzc currentUser = od2Var.getCurrentUser();
        yv1 yv1Var = this.a;
        if (nm.G1(yv1Var.getParentActivity()) && (tubVar = yv1Var.e) != null && currentUser != null && !pe2.V(tubVar)) {
            gj7 messagesController = yv1Var.getMessagesController();
            long j = yv1Var.e.id;
            long j2 = currentUser.id;
            xo6 xo6Var = (xo6) messagesController.v1.f(j);
            if (xo6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    chatParticipant = P0.participants.participants.get(i);
                    if (chatParticipant.user_id == j2) {
                        break;
                    }
                }
            }
            chatParticipant = (TLObject) xo6Var.f(j2);
            d(od2Var, chatParticipant);
        }
    }

    @Override
    public final int P(od2 od2Var) {
        jp8 jp8Var;
        yv1 yv1Var = this.a;
        if (yv1Var.Nd.f && (jp8Var = yv1Var.Wd) != null && jp8Var.n == od2Var && jp8Var.a.getWidth() > 0) {
            return yv1Var.Wd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        yv1 yv1Var = this.a;
        if (!yv1Var.l8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (yv1Var.getParentActivity() != null) {
                if (yv1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    rs1 rs1Var = yv1Var.e0;
                    xa7 messageObject = od2Var.getMessageObject();
                    xa7 messageObject2 = od2Var.getMessageObject();
                    kr1 kr1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    d21 d21Var = yv1Var.Kc;
                    if (d21Var != null) {
                        d21Var.a(true);
                        yv1Var.Kc = null;
                    }
                    if (str != null && od2Var.getMessageObject() != null) {
                        kr1Var = new kr1(yv1Var, od2Var.getMessageObject().j1(), str, od2Var, (byte) 1);
                        yv1Var.Kc = kr1Var;
                    } else {
                        yv1Var.Kc = null;
                    }
                    rs1Var.w0(keyboardButtonProto, messageObject, messageObject2, kr1Var);
                }
            }
        }
    }

    @Override
    public final void P1(od2 od2Var) {
        xa7 messageObject = od2Var.getMessageObject();
        yv1 yv1Var = this.a;
        yv1Var.A5 = messageObject;
        yv1Var.L7();
    }

    @Override
    public final void Q(od2 od2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() != null) {
            if (yv1Var.Ga == null) {
                x99 x99Var = new x99(yv1Var.getParentActivity());
                yv1Var.Ga = x99Var;
                yv1Var.q1.addView(x99Var, nqh.e(-1, -1, 48));
            }
            x99 x99Var2 = yv1Var.Ga;
            HashMap hashMap = x99Var2.a;
            ArrayList arrayList = x99Var2.c;
            arrayList.clear();
            int i = x99Var2.d;
            b6f h = b6f.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = sy6.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    tsc tscVar = (tsc) obj;
                    long j2 = tscVar.peer.user_id;
                    if (j2 != 0 && gj7.w1(i).b2(Long.valueOf(tscVar.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = gj7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                yxb yxbVar = (yxb) arrayList4.get(i3);
                if (yxbVar instanceof iyb) {
                    long j3 = yxbVar.id;
                    if (j3 != j && !fj3.B(j3)) {
                        if (fj3.D(yxbVar.id)) {
                            qzc b2 = gj7.w1(i).b2(Long.valueOf(yxbVar.id));
                            if (b2 != null && !n6f.v(b2) && !n6f.z(b2) && !n6f.C(b2.id)) {
                                int i4 = yxbVar.folder_id;
                                long j4 = yxbVar.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            tub O0 = gj7.w1(i).O0(Long.valueOf(-yxbVar.id));
                            if (O0 != null && !O0.forum && !pe2.r0(O0) && ((!O0.gigagroup || pe2.N(O0)) && (!pe2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                                int i5 = yxbVar.folder_id;
                                long j5 = yxbVar.id;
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
            String b = x99.b(od2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && fj3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                w99 w99Var = new w99(x99Var2, od2Var, arrayList5, new e89(x99Var2, b, (byte) 8));
                w99Var.setBounds(0, 0, x99Var2.getMeasuredWidth(), x99Var2.getMeasuredHeight());
                w99Var.setCallback(x99Var2);
                if (!hashMap.containsKey(b)) {
                    hashMap.put(b, w99Var);
                }
            }
        }
    }

    @Override
    public final om8 Q1() {
        return this.a.fb;
    }

    @Override
    public final hw1 R() {
        return this.a.ad;
    }

    @Override
    public final void R1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new cm2(str2, str, false), 0, spannableString.length(), 33);
        nm.g(spannableString);
        u41.b0(this.a).i(ki6.M0(2131751945, null)).j();
    }

    @Override
    public final void S0(od2 od2Var) {
        int i;
        int i2;
        fs1 fs1Var;
        xa7 primaryMessageObject = od2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.k3 = !primaryMessageObject.k3;
            primaryMessageObject.M1 = true;
            yv1 yv1Var = this.a;
            cs1 cs1Var = yv1Var.E0;
            if (cs1Var != null && (fs1Var = yv1Var.G0) != null && fs1Var.y < 0) {
                for (int childCount = cs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = yv1Var.E0.getChildAt(childCount);
                    yv1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && hwg.d(childAt)) {
                        i2 = yv1Var.r7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            yv1Var.sd(primaryMessageObject, false);
            ym5 ym5Var = yv1Var.T1;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            if (i >= 0 && od2Var.getCurrentMessagesGroup() == null) {
                yv1Var.G0.g1(i, i2);
            }
        }
    }

    @Override
    public final boolean S1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.S1(long):boolean");
    }

    @Override
    public final void T(xa7 xa7Var) {
        this.a.s.put(xa7Var, Boolean.TRUE);
    }

    @Override
    public final void T0(od2 od2Var, float f, float f2) {
        this.a.f6(od2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final boolean U0(defpackage.od2 r41, defpackage.nsc r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.U0(od2, nsc):boolean");
    }

    @Override
    public final void U1(od2 od2Var, dc8 dc8Var) {
        TLRPC.Message message;
        if (od2Var == null) {
            dc8Var.run();
            return;
        }
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.A4() || messageObject.l3()) && (message = messageObject.k) != null && message.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        dc8Var.run();
    }

    @Override
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
        int i;
        int i2;
        xi7 xi7Var;
        Integer num;
        yt5 b;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        yv1 yv1Var = this.a;
        if (isEmpty) {
            i = ((e) yv1Var).currentAccount;
            xt8 xt8Var = new xt8(yv1Var, i, qzcVar, null, null, yv1Var.Na);
            od2Var.getLocationOnScreen(new int[2]);
            xt8Var.p2 = od2Var.getNameStatusX();
            xt8Var.q2 = od2Var.getNameStatusY();
            xt8Var.t2 = od2Var.getScaleX();
            xt8Var.r2 = od2Var.getLeft();
            xt8Var.s2 = od2Var.getTop();
            xt8Var.u2 = od2Var;
            int f = n6f.f(qzcVar);
            if (f >= 7) {
                i2 = ((e) yv1Var).currentAccount;
                l01 l01Var = gj7.w1(i2).K3;
                if (l01Var != null) {
                    xi7Var = l01Var.g(f);
                } else {
                    xi7Var = null;
                }
                if (xi7Var != null) {
                    num = Integer.valueOf(xi7Var.f());
                } else {
                    num = null;
                }
                xt8Var.o2 = num;
            } else {
                xt8Var.o2 = Integer.valueOf(yv1Var.getThemedColor(aje.l8[f]));
            }
            an anVar = od2Var.Pa;
            if (anVar != null && (anVar.f[0] instanceof cn)) {
                xt8Var.t2 *= 0.95f;
                if (document != null) {
                    cg0 cg0Var = new cg0(yv1Var.getParentActivity());
                    lob d = at3.d(document.thumbs, aje.g6, 0.2f, false);
                    TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        b = yt5.b(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && xa7.V2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        b = yt5.b(document);
                        str2 = "160_160";
                    }
                    yt5 yt5Var = b;
                    String str3 = str2;
                    cg0Var.setLayerNum(7);
                    cg0Var.setRoundRadius(nm.M(4.0f));
                    cg0Var.k(yt5Var, str3, yt5.c(y, document), "140_140", d, document);
                    if (xa7.O4(document)) {
                        Integer num2 = xt8Var.o2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = yv1Var.getThemedColor(aje.p6);
                        }
                        cg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        xt8Var.w2 = xa7.n1(document);
                    } else {
                        xt8Var.w2 = xa7.n1(document);
                    }
                    xt8Var.v2 = cg0Var;
                    xt8Var.y2 = true;
                }
            }
            yv1Var.showDialog(xt8Var);
            return;
        }
        e21.u(yv1Var.getParentActivity(), "https://" + yv1Var.getMessagesController().S2 + "/nft/" + str);
    }

    @Override
    public final void V1(od2 od2Var) {
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.n6();
            messageObject.M1 = true;
            od2Var.N1();
            od2Var.requestLayout();
            this.a.H0.M(messageObject, false, false);
        }
    }

    @Override
    public final String W0(od2 od2Var) {
        yv1 yv1Var;
        int i;
        if (od2Var.getMessageObject() != null && (i = (yv1Var = this.a).Gc) != 0 && i == od2Var.getMessageObject().j1() && yv1Var.Hc == 3) {
            return yv1Var.Jc;
        }
        return null;
    }

    @Override
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
        a aVar;
        yv1 yv1Var = this.a;
        aVar = ((e) yv1Var).actionBar;
        boolean z = true;
        if (!aVar.D() && !yv1Var.m8()) {
            if (od2Var != null && od2Var.getMessageObject() != null && od2Var.getMessageObject().D4()) {
                x1(od2Var, 10);
                return;
            }
            if (!pe2.c0(yv1Var.e) && !yv1Var.u8()) {
                z = false;
            }
            k(qzcVar, z);
            return;
        }
        yv1Var.cb(od2Var, f, f2, true);
    }

    @Override
    public final void X(int i) {
        CharSequence S2;
        int i2;
        SpannableStringBuilder X2;
        int i3;
        yv1 yv1Var = this.a;
        try {
            if (i == 0) {
                yv1Var.A5();
                nt1 nt1Var = yv1Var.S3;
                if (nt1Var != null) {
                    nt1Var.l(0L, 84, null, new uu1(this, (byte) 1));
                    yv1Var.S3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = ki6.x(yv1Var.getMessagesController().N3, true);
                if (yv1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) yv1Var).currentAccount;
                    X2 = nm.X2(ki6.G(xxe.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) yv1Var).currentAccount;
                    X2 = nm.X2(ki6.G(xxe.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                u41.b0(yv1Var).G(2131624312, 6, X2).k(true);
                yv1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = ki6.x(yv1Var.getMessagesController().N3, true);
                u41 b0 = u41.b0(yv1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) nm.X2(ki6.G(yv1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    S2 = nm.S2(ki6.M0(2131743417, null), -1, 0, new uu1(this, (byte) 2), null);
                } else if (yv1Var.getMessagesController().N3 <= 0) {
                    S2 = "";
                } else {
                    S2 = nm.S2(ki6.a0(null, null, 2131743416, x2), -1, 0, new uu1(this, (byte) 3), null);
                }
                SpannableStringBuilder append2 = append.append(S2);
                b0.getClass();
                u31 u31Var = new u31(b0.X(), b0.c);
                u31Var.g(2131624312, 36, 36, new String[0]);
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
                u31Var.b.setText(append2);
                u31Var.b.setSingleLine(false);
                u31Var.b.setMaxLines(6);
                b0.b(u31Var, 7000).k(true);
                oy0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final boolean X1(xa7 xa7Var) {
        return !this.a.s.containsKey(xa7Var);
    }

    @Override
    public final boolean Y() {
        if (this.a.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void Y0(od2 od2Var) {
        if (od2Var.getMessageObject().L3()) {
            b1();
            return;
        }
        yv1 yv1Var = this.a;
        if (!yv1Var.E3 && yv1Var.E0 != null && yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
            if (yv1Var.N2 == null) {
                int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
                if (indexOfChild != -1) {
                    ym5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yv1Var.N2 = D4;
                    D4.v(ki6.M0(2131748971, null));
                } else {
                    return;
                }
            }
            xa7 messageObject = od2Var.getMessageObject();
            if (messageObject != null) {
                qzc currentUser = od2Var.getCurrentUser();
                float compactForwardHintTop = od2Var.getCompactForwardHintTop();
                if (Float.isNaN(compactForwardHintTop)) {
                    if (currentUser != null && currentUser.id == 0) {
                        compactForwardHintTop = (od2Var.getMeasuredHeight() - Math.max(0, od2Var.getBottom() - ((View) od2Var.getParent()).getMeasuredHeight())) - nm.M(50.0f);
                    } else {
                        compactForwardHintTop = nm.M(22.0f);
                        if (!messageObject.b4() && od2Var.E9 && od2Var.p9 != null) {
                            compactForwardHintTop += nm.M(20.0f);
                        }
                    }
                }
                if (yv1Var.F7(od2Var, compactForwardHintTop) > nm.M(80.0f)) {
                    yv1Var.N2.z(yv1Var.E7(od2Var, od2Var.getForwardNameCenterX()), yv1Var.F7(od2Var, compactForwardHintTop) - nm.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        yv1 yv1Var = this.a;
        yv1Var.getSendMessagesHelper().m0(true, od2Var.getMessageObject(), keyboardInlineButton, null, null, yv1Var);
    }

    @Override
    public final CharacterStyle Z(od2 od2Var) {
        yv1 yv1Var;
        int i;
        if (od2Var.getMessageObject() != null && (i = (yv1Var = this.a).Gc) != 0 && i == od2Var.getMessageObject().j1() && yv1Var.Hc == 1) {
            return yv1Var.Ic;
        }
        return null;
    }

    @Override
    public final boolean Z1(od2 od2Var) {
        xa7 messageObject;
        if (od2Var == null) {
            messageObject = null;
        } else {
            messageObject = od2Var.getMessageObject();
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

    public final void a(tub tubVar) {
        SpannableStringBuilder spannableStringBuilder;
        yv1 yv1Var = this.a;
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null) {
            CharSequence fieldText = rs1Var.getFieldText();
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
            String K = pe2.K(tubVar, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                yv1Var.e0.setFieldText(spannableStringBuilder);
                nm.i3(new uu1(this, (byte) 8), 200L);
            }
        }
    }

    @Override
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        xa7 messageObject;
        TLRPC.Message message;
        ylc ylcVar;
        if (od2Var != null && pageBlock != null) {
            yv1 yv1Var = this.a;
            if (yv1Var.getParentActivity() != null && (messageObject = od2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (ylcVar = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    bs9 bs9Var = (bs9) arrayList2.get(i);
                    if (bs9Var instanceof os9) {
                        arrayList.add(((os9) bs9Var).w0);
                    } else if (bs9Var instanceof at9) {
                        arrayList.add(((at9) bs9Var).w0);
                    } else if (bs9Var instanceof gs9) {
                        ArrayList arrayList3 = ((gs9) bs9Var).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((vr9) obj).b);
                        }
                    } else if (bs9Var instanceof ss9) {
                        ArrayList arrayList4 = ((ss9) bs9Var).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((vr9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.U1(null, yv1Var, null);
                    return s0.n1(null, null, null, null, null, null, null, indexOf, new su1(yv1Var, arrayList), null, 0L, 0L, 0L, true, new ru1(ylcVar, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    public final void b(qzc qzcVar) {
        SpannableStringBuilder spannableStringBuilder;
        yv1 yv1Var = this.a;
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null) {
            CharSequence fieldText = rs1Var.getFieldText();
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
            String p = n6f.p(qzcVar);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(rh4.q(n6f.k(qzcVar, false), " "));
                spannableString.setSpan(new k3f(String.valueOf(qzcVar.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            yv1Var.e0.setFieldText(spannableStringBuilder);
            nm.i3(new uu1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final boolean b0() {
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
    public final void b2(od2 od2Var, float f, float f2) {
        xa7 messageObject = od2Var.getMessageObject();
        int i = messageObject.D;
        yv1 yv1Var = this.a;
        if (i == 16) {
            ibc ibcVar = messageObject.k.action;
            int i2 = 0;
            if (ibcVar instanceof gcc) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(yv1Var.a()));
                ArrayList<cic> arrayList = ((gcc) ibcVar).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    cic cicVar = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(fj3.n(cicVar)));
                }
                ?? tLObject = new TLObject();
                tLObject.msg_id = messageObject.j1();
                ze zeVar = new ze(3, null, yv1Var.getParentActivity());
                ?? tLMethod = new TLMethod();
                tLMethod.call = tLObject;
                tLMethod.limit = yv1Var.getMessagesController().r4.M3.f();
                zeVar.setOnCancelListener(new xu0(this, yv1Var.getConnectionsManager().sendRequest(tLMethod, new hp0(this, zeVar, hashSet, (Object) tLObject, messageObject, (byte) 5)), (byte) 2));
                zeVar.r(600L);
                return;
            }
            qzc qzcVar = yv1Var.f;
            if (qzcVar != null) {
                boolean W4 = messageObject.W4();
                rzc rzcVar = yv1Var.z8;
                if (rzcVar != null && rzcVar.video_calls_available) {
                    i2 = 1;
                }
                yhf.m(qzcVar, W4, i2, yv1Var.getParentActivity(), yv1Var.getMessagesController().c2(yv1Var.f.id), yv1Var.getAccountInstance());
                return;
            }
            return;
        }
        yv1Var.f6(od2Var, true, false, f, f2, messageObject.V3(), false, false);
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
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
        a aVar;
        xa7 messageObject;
        if (tubVar == null) {
            return;
        }
        yv1 yv1Var = this.a;
        aVar = ((e) yv1Var).actionBar;
        if (!aVar.D() && !yv1Var.m8()) {
            if (!z && tubVar.signature_profiles && (messageObject = od2Var.getMessageObject()) != null && xa7.E0(messageObject.k) != 1271266957) {
                yv1Var.Pa(fj3.n(messageObject.k.from_id));
                return;
            } else {
                g(od2Var, tubVar, i, z);
                return;
            }
        }
        yv1Var.cb(od2Var, f, f2, true);
    }

    @Override
    public final void c1(od2 od2Var) {
        yv1 yv1Var = this.a;
        if (!yv1Var.getMessagesController().n5()) {
            ze zeVar = new ze(3, null, yv1Var.getParentActivity());
            zeVar.r(200L);
            yv1Var.getMessagesController().T0(new sh7(this, zeVar, od2Var, (byte) 12));
            return;
        }
        if (od2Var.getMessageObject() != null) {
            od2Var.getMessageObject().u2 = Boolean.FALSE;
        }
        od2Var.b4();
    }

    public final void d(od2 od2Var, TLObject tLObject) {
        tub tubVar;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        wie wieVar;
        qzc currentUser = od2Var.getCurrentUser();
        yv1 yv1Var = this.a;
        yv1Var.getUserConfig().f();
        if (nm.G1(yv1Var.getParentActivity()) && (tubVar = yv1Var.e) != null && currentUser != null && !pe2.V(tubVar)) {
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
                wieVar = ((e) yv1Var).resourceProvider;
                tee.b(parentActivity, i, -yv1Var.e.id, currentUser, str2, z6, z7, z3, wieVar);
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
            } else if (pe2.T(yv1Var.e)) {
                ?? tLMethod = new TLMethod();
                yv1Var.getMessagesController();
                tLMethod.channel = gj7.k1(yv1Var.e);
                tLMethod.participant = yv1Var.getMessagesController().n1(currentUser.id);
                yv1Var.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new jg2(this, od2Var, (byte) 8));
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
            wieVar = ((e) yv1Var).resourceProvider;
            tee.b(parentActivity2, i, -yv1Var.e.id, currentUser, str2, z62, z72, z3, wieVar);
        }
    }

    @Override
    public final void d0(xa7 xa7Var) {
        if (xa7.Y4(xa7Var.k)) {
            this.a.Pb(xa7Var, true);
        }
    }

    @Override
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.v6(od2Var, reactionCount, z, f, f2);
    }

    @Override
    public final void d2() {
        this.a.Y7();
    }

    public final void e(od2 od2Var, boolean z, boolean z2, boolean z3) {
        xa7 primaryMessageObject;
        int i;
        int i2;
        fs1 fs1Var;
        if (od2Var == null || (primaryMessageObject = od2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        yv1 yv1Var = this.a;
        cs1 cs1Var = yv1Var.E0;
        if (cs1Var != null && (fs1Var = yv1Var.G0) != null && fs1Var.y < 0) {
            for (int childCount = cs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = yv1Var.E0.getChildAt(childCount);
                yv1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && hwg.d(childAt)) {
                    i2 = yv1Var.r7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && od2Var.getCurrentMessagesGroup() == null) {
            fs1 fs1Var2 = yv1Var.G0;
            if (z3) {
                yv1Var.E0.getClass();
                fs1Var2.h1(RecyclerView.U(od2Var), od2Var.getTop() - ((int) yv1Var.Y9), false);
            } else {
                fs1Var2.g1(i, i2);
            }
        }
        yv1Var.g1 = z2;
        yv1Var.sd(primaryMessageObject, false);
        yv1Var.g1 = false;
    }

    @Override
    public final void e0(String str) {
        yv1 yv1Var = this.a;
        vs1 vs1Var = yv1Var.h1;
        if (vs1Var == null || vs1Var.getVisibility() != 0) {
            us1 us1Var = yv1Var.X;
            if ((us1Var == null || us1Var.getVisibility() != 0) && yv1Var.e0 != null && str != null && str.length() > 0) {
                rs1 rs1Var = yv1Var.e0;
                rs1Var.setFieldText("@" + str + " ");
                yv1Var.e0.u1();
            }
        }
    }

    @Override
    public final void e1(od2 od2Var) {
        xa7 xa7Var;
        long j;
        int i;
        ArrayList arrayList;
        ng2 ng2Var;
        ra7 ra7Var;
        int i2;
        yv1 yv1Var = this.a;
        x99 x99Var = yv1Var.Ga;
        if (x99Var != null) {
            HashMap hashMap = x99Var.a;
            w99 w99Var = (w99) hashMap.get(x99.b(od2Var));
            n41 n41Var = null;
            if (w99Var != null) {
                xa7Var = w99Var.I;
            } else {
                xa7Var = null;
            }
            w99 w99Var2 = (w99) yv1Var.Ga.a.get(x99.b(od2Var));
            if (w99Var2 != null && (i2 = w99Var2.V) != -1) {
                j = w99Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (xa7Var != null && j != 0) {
                Activity parentActivity = yv1Var.getParentActivity();
                i = ((e) yv1Var).currentAccount;
                boolean z = false;
                if (!qk.h(parentActivity, i, j, false)) {
                    if (xa7Var.h1() != 0 && (ra7Var = (ra7) yv1Var.U6.f(xa7Var.h1())) != null) {
                        arrayList = ra7Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = ss6.t(xa7Var);
                    }
                    if (j == b6f.h(b6f.w0).n) {
                        z = true;
                    }
                    long j2 = j;
                    ng2 ng2Var2 = new ng2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        ng2Var2.run();
                        ng2Var = null;
                    } else {
                        ng2Var = ng2Var2;
                    }
                    n41Var = u41.v(yv1Var.getParentActivity(), yv1Var, null, 1, j2, 1, yv1Var.getThemedColor(aje.oj), yv1Var.getThemedColor(aje.qj), 5000, false, ng2Var);
                    n41Var.k = true;
                    n41Var.k(n41Var.e instanceof y31);
                }
            }
            w99 w99Var3 = (w99) hashMap.get(x99.b(od2Var));
            if (w99Var3 != null) {
                if (n41Var == null) {
                    w99Var3.V = -1;
                    w99Var3.d();
                    return;
                }
                s31 s31Var = n41Var.e;
                if (!(s31Var instanceof u31)) {
                    w99Var3.d();
                    return;
                }
                u31 u31Var = (u31) s31Var;
                w99Var3.a0 = u31Var;
                u31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = w99Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(w99Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final void e2(od2 od2Var) {
        yv1 yv1Var = this.a;
        yv1Var.gb.k(od2Var, yv1Var, true);
        yv1Var.E0.P0(false);
    }

    public final boolean f() {
        yv1 yv1Var = this.a;
        if (!n6f.D(yv1Var.f)) {
            tub tubVar = yv1Var.e;
            if (tubVar != null) {
                if (pe2.T(tubVar) && !yv1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void f0(od2 od2Var, int i) {
        boolean z = od2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        yv1 yv1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) od2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (yv1Var.q6 != j) {
                yv1Var.presentFragment(yv1.ra(j));
            } else {
                yv1Var.t1.e(false, false);
            }
        }
        if (od2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            yv1Var.presentFragment(ProfileActivity.m3(((TLRPC.TL_messageMediaGiveawayResults) od2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override
    public final void f1(defpackage.od2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.f1(od2):void");
    }

    @Override
    public final void f2(od2 od2Var, boolean z, boolean z2) {
        e(od2Var, z, true, z2);
    }

    public final void g(defpackage.od2 r29, defpackage.tub r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.g(od2, tub, int, boolean):void");
    }

    @Override
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject != null) {
            int a = zq8.a(messageObject);
            boolean a2 = esg.a(a, 7);
            yv1 yv1Var = this.a;
            if (a2) {
                u41.b0(yv1Var).Q(2131624007, 36, zq8.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                yv1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                od2Var.Z(true);
            } else if (yv1Var.getParentActivity() != null) {
                if (yv1Var.G2 == null) {
                    int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ym5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yv1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<md2> pollButtons = od2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        md2 md2Var = pollButtons.get(i4);
                        float y = ((od2Var.getY() + md2Var.b) - nm.M(4.0f)) - yv1Var.Y9;
                        yv1Var.J2 = nm.M(13.3f) + md2Var.a;
                        int h = mq1.h(6.0f, md2Var.b, i3);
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
                        yv1Var.I2 = od2Var;
                        return;
                    }
                }
                yv1Var.Fc(od2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final boolean g2(int i) {
        boolean z;
        jr5 jr5Var;
        jr5 jr5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        yv1 yv1Var = this.a;
        z = ((e) yv1Var).inPreviewMode;
        if (z && yv1Var.sa) {
            jr5Var = ((e) yv1Var).parentLayout;
            if (jr5Var != null) {
                jr5Var2 = ((e) yv1Var).parentLayout;
                ((ActionBarLayout) jr5Var2).p();
            }
            return true;
        }
        return !c();
    }

    public final void h(od2 od2Var, qzc qzcVar) {
        if (qzcVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", qzcVar.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, od2Var.getMessageObject(), null)) {
                eVar.presentFragment(new yv1(bundle));
            }
        }
    }

    @Override
    public final void h0(od2 od2Var) {
        xa7 messageObject = od2Var.getMessageObject();
        hfc hfcVar = messageObject.k.fwd_from;
        if (hfcVar != null && !TextUtils.isEmpty(hfcVar.psa_type)) {
            String N0 = ki6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = ki6.M0(2131746158, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            xa7.d(spannableStringBuilder, false);
            ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
            yv1 yv1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((oa7) arrayList.get(i)).l & 1) != 0) {
                        xa7 xa7Var = (xa7) currentMessagesGroup.d.get(i);
                        if (xa7Var != messageObject) {
                            int childCount = yv1Var.E0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = yv1Var.E0.getChildAt(i2);
                                if (childAt instanceof od2) {
                                    od2 od2Var2 = (od2) childAt;
                                    if (xa7Var.U(od2Var2.getMessageObject())) {
                                        od2Var = od2Var2;
                                    }
                                }
                            }
                            messageObject = xa7Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            yv1Var.Ac(messageObject, spannableStringBuilder, 1);
            od2Var.a4(1, false, true);
        }
    }

    @Override
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        qn1 qn1Var;
        ng2 ng2Var;
        boolean z;
        wie wieVar;
        long j;
        l6a l6aVar;
        int i;
        boolean z2;
        int i2;
        m6a m6aVar;
        int i3;
        float f;
        ym5 ym5Var;
        int i4;
        vv9 vv9Var;
        w02 w02Var;
        boolean z3;
        long j2;
        w02 w02Var2;
        ArrayList arrayList = null;
        if (!xa7Var.f5() && !xa7Var.s4()) {
            if (!xa7.e5(xa7Var.k) && !xa7Var.t4()) {
                if (xa7Var.V3()) {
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
                    boolean m0 = x.m0(G, xa7Var, j3, z3, null, j2);
                    if (m0 && (w02Var2 = this.a.g4) != null) {
                        w02Var2.a(xa7Var, "open_media", ue4.f(xa7Var), null, true);
                    }
                    return m0;
                }
            } else {
                if (od2Var.R2()) {
                    float voiceHeaderTop = od2Var.getVoiceHeaderTop() + od2Var.getY();
                    yv1 yv1Var2 = this.a;
                    if (voiceHeaderTop >= yv1Var2.Y9) {
                        yv1Var2.ga = xa7Var.j1();
                        this.a.ha = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(xa7Var);
                if (!Q) {
                    this.a.ga = 0;
                }
                MediaController x2 = MediaController.x();
                if (Q) {
                    arrayList = this.a.p6(xa7Var, false);
                }
                x2.q0(arrayList, false);
                if (Q && (w02Var = this.a.g4) != null) {
                    w02Var.a(xa7Var, "open_media", ue4.f(xa7Var), null, true);
                }
                return Q;
            }
        } else {
            n6a n6aVar = this.a.Ia;
            if (n6aVar == null || n6aVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!xa7Var.b4()) {
                            u41.b0(this.a).w(2131232827, ki6.M0(2131742959, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ia = new n6a(this.a.getParentActivity());
                n6a n6aVar2 = this.a.Ia;
                if (!xa7Var.b4()) {
                    qn1Var = this.a.Pb(xa7Var, true);
                } else {
                    qn1Var = null;
                }
                if (!xa7Var.b4()) {
                    ng2Var = this.a.Ob(xa7Var);
                } else {
                    ng2Var = null;
                }
                Activity activity = n6aVar2.a;
                l6a l6aVar2 = n6aVar2.c;
                n6aVar2.c0 = qn1Var;
                n6aVar2.d0 = ng2Var;
                m6a m6aVar2 = n6aVar2.R;
                if (m6aVar2 != null) {
                    l6aVar2.removeView(m6aVar2);
                    n6aVar2.R = null;
                }
                n6aVar2.S = od2Var;
                xa7 messageObject = od2Var.getMessageObject();
                n6aVar2.Q = messageObject;
                if (messageObject != null && messageObject.t4()) {
                    z = true;
                } else {
                    z = false;
                }
                n6aVar2.W = z;
                od2 od2Var2 = n6aVar2.S;
                if (od2Var2 != null) {
                    wieVar = od2Var2.getResourcesProvider();
                } else {
                    wieVar = null;
                }
                n6aVar2.P = wieVar;
                if (n6aVar2.S != null) {
                    n6aVar2.Y = 0.0f;
                    n6aVar2.Z = od2Var.h;
                    if (od2Var.getParent() instanceof View) {
                        View view = (View) od2Var.getParent();
                        n6aVar2.Y = view.getY() + n6aVar2.Y;
                        n6aVar2.Z = view.getY() + n6aVar2.Z;
                    }
                    int width = n6aVar2.S.getWidth();
                    int height = n6aVar2.S.getHeight();
                    if (n6aVar2.W) {
                        height = Math.min(nm.M(360.0f), Math.min(width, nm.q.y));
                    }
                    n6aVar2.O = height - n6aVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / nm.p);
                    j = 0;
                    int i5 = height;
                    l6aVar = l6aVar2;
                    m6a m6aVar3 = new m6a(n6aVar2, n6aVar2.getContext(), b6f.w0, n6aVar2.S.getResourcesProvider(), width, i5);
                    n6aVar2.R = m6aVar3;
                    n6aVar2.S.v0(m6aVar3);
                    n6aVar2.R.u0(n6aVar2.S);
                    n6aVar2.R.setDelegate(new kl2((byte) 27));
                    m6a m6aVar4 = n6aVar2.R;
                    xa7 xa7Var2 = n6aVar2.Q;
                    ra7 currentMessagesGroup = n6aVar2.S.getCurrentMessagesGroup();
                    od2 od2Var3 = n6aVar2.S;
                    m6aVar4.N3(xa7Var2, currentMessagesGroup, od2Var3.I, od2Var3.H, false, false);
                    if (!n6aVar2.W) {
                        r60 r60Var = new r60();
                        n6aVar2.a0 = r60Var;
                        m6a m6aVar5 = n6aVar2.R;
                        r60Var.i = m6aVar5;
                        m6aVar5.gd = r60Var;
                        if (m6aVar5.getSeekBarWaveform() != null) {
                            d7a seekBarWaveform = n6aVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = n6aVar2.s;
                            od2 od2Var4 = seekBarWaveform.n;
                            if (od2Var4 != null) {
                                od2Var4.invalidate();
                            }
                        }
                    }
                    n6aVar2.L = false;
                    l6aVar.addView(n6aVar2.R, new FrameLayout.LayoutParams(n6aVar2.S.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    l6aVar = l6aVar2;
                    i = 360;
                }
                TextureView textureView = n6aVar2.T;
                if (textureView != null) {
                    l6aVar.removeView(textureView);
                    n6aVar2.T = null;
                }
                if (n6aVar2.W) {
                    n6aVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    n6aVar2.T = textureView2;
                    l6aVar.addView(textureView2, 0, nqh.c(i, i));
                }
                ccf ccfVar = MediaController.x().m0;
                if (ccfVar != null) {
                    ccfVar.f0();
                }
                ccf ccfVar2 = n6aVar2.x;
                if (ccfVar2 != null) {
                    ccfVar2.f0();
                    n6aVar2.x.l0();
                    n6aVar2.x = null;
                }
                od2 od2Var5 = n6aVar2.S;
                if (od2Var5 != null && od2Var5.getMessageObject() != null) {
                    og4.I(n6aVar2.S.getMessageObject().K1);
                    File L = og4.L(n6aVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        og4.I(n6aVar2.S.getMessageObject().K1);
                        L = og4.P(n6aVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && n6aVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(n6aVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        n6aVar2.x = new ccf();
                        if (n6aVar2.W) {
                            vv9Var = vv9.h(n6aVar2.S.getMessageObject(), L);
                        } else {
                            vv9Var = null;
                        }
                        n6aVar2.X = vv9Var;
                        if (vv9Var != null) {
                            n6aVar2.x.A0(Collections.singletonList(vv9Var));
                        }
                        ccf ccfVar3 = n6aVar2.x;
                        ccfVar3.N = new p77(n6aVar2, (byte) 23);
                        if (n6aVar2.a0 != null) {
                            ccfVar3.O = new f98(n6aVar2, (byte) 21);
                        }
                        if (n6aVar2.W) {
                            ccfVar3.z0(n6aVar2.T);
                        }
                        n6aVar2.x.i0(Uri.fromFile(L), "other");
                        n6aVar2.x.g0();
                        rw3 rw3Var = n6aVar2.I;
                        if (rw3Var != null) {
                            rw3Var.s = n6aVar2.x;
                            rw3Var.a();
                        }
                    }
                    yv1 yv1Var3 = this.a;
                    yv1Var3.showDialog(yv1Var3.Ia);
                    return false;
                }
                ym5 ym5Var2 = n6aVar2.y;
                if (ym5Var2 != null) {
                    l6aVar.removeView(ym5Var2);
                    n6aVar2.y = null;
                }
                xa7 xa7Var3 = n6aVar2.Q;
                if (xa7Var3 != null && xa7Var3.b4()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xa7 xa7Var4 = n6aVar2.Q;
                if (xa7Var4 != null && xa7.E0(xa7Var4.k) != b6f.h(n6aVar2.Q.K1).e()) {
                    ym5 ym5Var3 = new ym5(activity, 3);
                    n6aVar2.y = ym5Var3;
                    ym5Var3.r(true);
                    if (z2) {
                        long E0 = xa7.E0(n6aVar2.Q.k);
                        int i6 = (E0 > j ? 1 : (E0 == j ? 0 : -1));
                        xa7 xa7Var5 = n6aVar2.Q;
                        String str = "";
                        if (i6 > 0) {
                            qzc b2 = gj7.w1(xa7Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = n6f.k(b2, true);
                            }
                        } else {
                            tub O0 = gj7.w1(xa7Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        ym5 ym5Var4 = n6aVar2.y;
                        if (n6aVar2.W) {
                            i4 = 2131743039;
                        } else {
                            i4 = 2131742960;
                        }
                        ym5Var4.v(nm.X2(ki6.a0(null, null, i4, str)));
                    } else {
                        ym5 ym5Var5 = n6aVar2.y;
                        if (n6aVar2.W) {
                            i3 = 2131743040;
                        } else {
                            i3 = 2131742961;
                        }
                        ym5Var5.v(nm.X2(ki6.M0(i3, null)));
                    }
                    n6aVar2.y.s(12.0f);
                    ym5 ym5Var6 = n6aVar2.y;
                    if (!z2 && !n6aVar2.S.I) {
                        f = 6.0f;
                    } else {
                        f = 0.0f;
                    }
                    ym5Var6.setPadding(nm.M(f), 0, 0, 0);
                    boolean z5 = n6aVar2.W;
                    ym5 ym5Var7 = n6aVar2.y;
                    if (z5) {
                        ym5Var7.q(0.5f, 0.0f);
                        ym5Var = n6aVar2.y;
                        ym5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ym5Var7.q(0.0f, nm.M(34.0f));
                        ym5Var = n6aVar2.y;
                        ym5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ym5Var.x(14.0f);
                    ym5 ym5Var8 = n6aVar2.y;
                    ym5Var8.h = ym5.a(ym5Var8.getText(), n6aVar2.y.getTextPaint());
                    boolean z6 = n6aVar2.W;
                    ym5 ym5Var9 = n6aVar2.y;
                    od2 od2Var6 = n6aVar2.S;
                    if (z6) {
                        l6aVar.addView(ym5Var9, nqh.d((int) ((od2Var6.getWidth() / nm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((n6aVar2.S.getHeight() + n6aVar2.O) / nm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        l6aVar.addView(ym5Var9, nqh.d((int) ((od2Var6.getWidth() / nm.p) * 0.6f), 150.0f, 17, ((((n6aVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + n6aVar2.S.getBoundsLeft()) / nm.p) + 1.0f, ((-75.0f) - ((n6aVar2.S.getHeight() / nm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    n6aVar2.y.y();
                }
                TextView textView = n6aVar2.H;
                if (textView != null) {
                    l6aVar.removeView(textView);
                    n6aVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                n6aVar2.H = textView2;
                textView2.setTextColor(-1);
                n6aVar2.H.setTypeface(nm.o());
                boolean o = aje.I.o();
                TextView textView3 = n6aVar2.H;
                if (o) {
                    textView3.setBackground(aje.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(aje.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                n6aVar2.H.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(6.0f));
                cxh.a(n6aVar2.H);
                TextView textView4 = n6aVar2.H;
                if (z2) {
                    i2 = 2131742965;
                } else {
                    i2 = 2131742962;
                }
                textView4.setText(ki6.M0(i2, null));
                n6aVar2.H.setOnClickListener(new i6a(n6aVar2, (byte) 1));
                l6aVar.addView(n6aVar2.H, nqh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (m6aVar = n6aVar2.R) != null && m6aVar.getMessageObject() != null && n6aVar2.R.getMessageObject().k != null) {
                    n6aVar2.R.getMessageObject().k.media_unread = false;
                    n6aVar2.R.invalidate();
                }
                yv1 yv1Var32 = this.a;
                yv1Var32.showDialog(yv1Var32.Ia);
                return false;
            }
        }
        return false;
    }

    public final void i(tub tubVar) {
        if (tubVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", tubVar.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override
    public final boolean i0(defpackage.od2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.i0(od2, boolean):boolean");
    }

    @Override
    public final void i2() {
        yv1 yv1Var = this.a;
        if (yv1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", yv1Var.q6);
            bundle.putInt("start_from", 10);
            yv1Var.presentFragment(new zs6(bundle, yv1Var.t1.getSharedMediaPreloader()));
            return;
        }
        u41.b0(yv1Var).Q(2131624228, 36, nm.S2(ki6.H(',', "UnlockSimilarChannelsPremium", yv1Var.getMessagesController().r4.h2.f()), -1, 0, new uu1(this, (byte) 4), null)).j();
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void j1(od2 od2Var, float f, float f2) {
        w99 w99Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        x99 x99Var = this.a.Ga;
        if (x99Var != null && (w99Var = (w99) x99Var.a.get(x99.b(od2Var))) != null) {
            t99[] t99VarArr = w99Var.x;
            RectF rectF = w99Var.r;
            if (w99Var.Q) {
                float f4 = (f - rectF.left) + w99Var.Y;
                float f5 = (f2 - rectF.top) + w99Var.Z;
                int floor = (int) Math.floor((f4 - (nm.M(9.0f) - (nm.M(11.0f) / 2.0f))) / nm.M(53.0f));
                if ((-nm.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = trh.b(floor, 0, t99VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (w99Var.V != i) {
                    w99Var.a.performHapticFeedback(3, 1);
                    w99Var.V = i;
                    for (int i2 = 0; i2 < t99VarArr.length; i2++) {
                        t99 t99Var = t99VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (t99Var.p != z) {
                            ValueAnimator valueAnimator = t99Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            t99Var.p = z;
                            float f7 = t99Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            t99Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            t99Var.n.addUpdateListener(t99Var);
                            t99Var.n.setInterpolator(v99.a);
                            t99Var.n.start();
                        }
                        t99 t99Var2 = t99VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (t99Var2.m != z2) {
                            ValueAnimator valueAnimator2 = t99Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            t99Var2.m = z2;
                            float f8 = t99Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            t99Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            t99Var2.k.addUpdateListener(t99Var2);
                            t99Var2.k.setInterpolator(v99.a);
                            t99Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    public final void k(qzc qzcVar, boolean z) {
        int i;
        int i2;
        int i3;
        if (qzcVar != null) {
            long j = qzcVar.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                yv1 yv1Var = this.a;
                qzc qzcVar2 = yv1Var.f;
                if (qzcVar2 != null && qzcVar2.id == j && yv1Var.k4 == 0 && yv1Var.t1 != null) {
                    i3 = ((e) yv1Var).currentAccount;
                    if (kt0.n0(i3, qzcVar.id) != null) {
                        yv1Var.t1.e(false, false);
                        return;
                    }
                } else if (qzcVar.bot) {
                    i = ((e) yv1Var).currentAccount;
                    kt0 n0 = kt0.n0(i, qzcVar.id);
                    if (n0 != null) {
                        yv1Var.presentFragment(n0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", qzcVar.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                qzc qzcVar3 = yv1Var.f;
                if (qzcVar3 != null && qzcVar3.id == qzcVar.id) {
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
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        yv1 yv1Var = this.a;
        if (!yv1Var.l8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (yv1Var.getParentActivity() != null) {
                if (yv1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        dz0 dz0Var = new dz0(1, (wie) yv1Var.Na, (Context) yv1Var.getParentActivity(), false);
                        dz0Var.D();
                        dz0Var.R = str;
                        dz0Var.S = false;
                        dz0Var.T = true;
                        CharSequence[] charSequenceArr = {ki6.M0(2131751690, null)};
                        zi ziVar = new zi(yv1Var, str, (byte) 3);
                        dz0Var.O = charSequenceArr;
                        dz0Var.N = ziVar;
                        yv1Var.showDialog(dz0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        yv1Var.za(null, tL_inlineButtonTypeUrl.url, true, od2Var, od2Var.getMessageObject());
                        try {
                            od2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void k1(od2 od2Var) {
        jp8 jp8Var = this.a.Wd;
        if (jp8Var != null && jp8Var.n == od2Var) {
            jp8Var.x.getClass();
        }
    }

    @Override
    public final dhe k2() {
        return this.a.D9;
    }

    @Override
    public final void l2(od2 od2Var) {
        this.a.Wa(od2Var);
    }

    @Override
    public final void m0(od2 od2Var, int i, int i2) {
        xa7 messageObject;
        g0c V0;
        String str;
        yv1 yv1Var = this.a;
        ym5 ym5Var = yv1Var.T1;
        if (ym5Var != null) {
            ym5Var.f(true);
        }
        if (yv1Var.getParentActivity() != null && (messageObject = od2Var.getMessageObject()) != null && (V0 = messageObject.V0()) != null && V0.country != null) {
            try {
                str = new Locale("", V0.country).getDisplayCountry(ki6.D0().y);
            } catch (Exception e) {
                tg4.g(e, true);
                str = V0.country;
            }
            ym5 ym5Var2 = new ym5(yv1Var.getParentActivity(), 3);
            ym5Var2.r(true);
            ym5Var2.O = Layout.Alignment.ALIGN_NORMAL;
            ym5Var2.d = -1L;
            ym5Var2.a0 = true;
            ym5Var2.e = true;
            ym5Var2.s(12.0f);
            yv1Var.T1 = ym5Var2;
            ym5Var2.u0 = new nj1(this, ym5Var2, (byte) 23);
            ym5Var2.v(nm.X2(ki6.a0(null, null, 2131750771, str)));
            yv1Var.T1.l(yv1Var.P, null);
            yv1Var.q1.addView(yv1Var.T1, nqh.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            yv1Var.q1.post(new ir1(this, od2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final boolean m1(od2 od2Var, final nsc nscVar, final boolean z) {
        cic cicVar;
        int i;
        cic cicVar2;
        int i2;
        boolean y3 = xa7.y3(od2Var.getMessageObject().k);
        yv1 yv1Var = this.a;
        if (y3) {
            TLRPC.Message message = od2Var.getMessageObject().k;
            if (message != null) {
                cicVar2 = message.from_id;
            } else {
                cicVar2 = null;
            }
            long n = fj3.n(cicVar2);
            u41 b0 = u41.b0(yv1Var);
            i2 = ((e) yv1Var).currentAccount;
            b0.Q(2131624133, 36, nm.X2(ki6.a0(null, null, 2131743534, fj3.k(i2, n)))).k(true);
            return false;
        } else if (!od2Var.getMessageObject().q()) {
            TLRPC.Message message2 = od2Var.getMessageObject().k;
            if (message2 != null) {
                cicVar = message2.from_id;
            } else {
                cicVar = null;
            }
            long n2 = fj3.n(cicVar);
            u41 b02 = u41.b0(yv1Var);
            i = ((e) yv1Var).currentAccount;
            b02.Q(2131624133, 36, nm.X2(ki6.a0(null, null, 2131743535, fj3.k(i, n2)))).k(true);
            return false;
        } else if (!yv1Var.getUserConfig().p()) {
            u41.b0(yv1Var).Q(2131624228, 36, nm.S2(ki6.M0(2131743511, null), -1, 2, new uu1(this, (byte) 5), null)).k(true);
            return false;
        } else {
            final long M = pe2.M(yv1Var.e, yv1Var.y8, true);
            final vfa sendMessagesHelper = yv1Var.getSendMessagesHelper();
            final xa7 messageObject = od2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(xa7.E0(messageObject.k)), Integer.valueOf(messageObject.j1()), Integer.valueOf(nscVar.id));
            sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
            ?? tLMethod = new TLMethod();
            tLMethod.completed = new ArrayList<>();
            tLMethod.incompleted = new ArrayList<>();
            tLMethod.msg_id = messageObject.j1();
            tLMethod.peer = sendMessagesHelper.getMessagesController().n1(xa7.E0(messageObject.k));
            if (z) {
                tLMethod.completed.add(Integer.valueOf(nscVar.id));
            } else {
                tLMethod.incompleted.add(Integer.valueOf(nscVar.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    vfa vfaVar = vfa.this;
                    final boolean z2 = z;
                    if (tL_error == null) {
                        final xl7 messagesStorage = vfaVar.getMessagesStorage();
                        xa7 xa7Var = messageObject;
                        final long E0 = xa7.E0(xa7Var.k);
                        final int j1 = xa7Var.j1();
                        final int i3 = nscVar.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        is3 is3Var = messagesStorage.a;
                        final long j = M;
                        is3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.al7.run():void");
                            }
                        });
                        vfaVar.getMessagesController().f4((ezc) tLObject, false);
                    }
                    nm.h3(new fa4(vfaVar, hash, z2, (byte) 4));
                }
            });
            return true;
        }
    }

    @Override
    public final void n() {
        org.telegram.messenger.a.t();
        boolean z = y21.a;
        org.telegram.messenger.a.q();
        e21.u(this.a.getParentActivity(), y21.g);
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
    public final boolean o1(xa7 xa7Var) {
        ku1 ku1Var;
        yv1 yv1Var = this.a;
        if (yv1Var.Pb == 0 || xa7Var.j1() != yv1Var.Pb || xa7.E0(xa7Var.k) != yv1Var.q6 || yv1Var.k4 != 0) {
            if ((xa7.E0(xa7Var.k) == 1271266957 || ((ku1Var = yv1Var.H0) != null && ku1Var.R)) && yv1Var.k4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void p(od2 od2Var) {
        yv1 yv1Var = this.a;
        yv1Var.getNotificationCenter().k(yv7.t3, Long.valueOf(yv1Var.q6), od2Var);
    }

    @Override
    public final boolean p1(od2 od2Var, int i) {
        yv1 yv1Var = this.a;
        if (yv1Var.Gc != 0 && od2Var.getMessageObject() != null && yv1Var.Gc == od2Var.getMessageObject().j1() && yv1Var.Hc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        rjc rjcVar;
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
        wie wieVar;
        wie wieVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        xa7 messageObject = od2Var.getMessageObject();
        TLRPC.MessageMedia r1 = xa7.r1(messageObject);
        if (messageMedia != null && messageObject != null && (r1 instanceof TLRPC.TL_messageMediaPoll)) {
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
            j2d j2dVar = messageMedia.webpage;
            if (j2dVar != null) {
                z1(od2Var, j2dVar, j2dVar.url, messageMedia.safe);
                return;
            }
            t0c t0cVar = messageMedia.geo;
            yv1 yv1Var = this.a;
            if (t0cVar != null) {
                if (nm.L1(yv1Var)) {
                    qj6 qj6Var = new qj6(3);
                    wieVar2 = ((e) yv1Var).resourceProvider;
                    qj6Var.setResourceProvider(wieVar2);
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
                    qj6Var.Y0 = false;
                    qj6Var.O0(new xa7(b6f.w0, tL_message, false, false));
                    yv1Var.presentFragment(qj6Var);
                }
            } else if (xa7.Y2(messageMedia.document)) {
                my2.e().m(yv1Var.getParentActivity());
                my2.e().l(new iv1(this, tL_messageMediaPoll, pollAnswer, od2Var));
                my2 e = my2.e();
                TLRPC.Document document4 = messageMedia.document;
                if (xa7.S2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                xa7 messageObject2 = od2Var.getMessageObject();
                wieVar = ((e) yv1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, wieVar, 200);
            } else if (xa7.W3(messageMedia.document)) {
                xa7 xa7Var = MediaController.x().y0;
                if (MediaController.x().H(messageObject) && xa7Var != null) {
                    boolean z3 = xa7Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.x().G()) {
                            MediaController.x().Q(xa7Var);
                            return;
                        } else {
                            MediaController.x().P(xa7Var, true);
                            return;
                        }
                    }
                }
                TLRPC.Message message = messageObject.k;
                TLRPC.TL_message V5 = yv1.V5(message);
                V5.media = messageMedia;
                V5.attachPath = up8.c(i, message);
                ArrayList arrayList = new ArrayList();
                i8 = ((e) yv1Var).currentAccount;
                xa7 xa7Var2 = new xa7(i8, V5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                xa7Var2.m0 = z;
                arrayList.add(xa7Var2);
                if (MediaController.x().H(messageObject)) {
                    MediaController.x().l(false, true, false, false);
                }
                MediaController.x().m0(arrayList, xa7Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = messageMedia.document;
                if (document5 != null && !xa7.X4(document5)) {
                    i6 = ((e) yv1Var).currentAccount;
                    TLRPC.Document document6 = messageMedia.document;
                    sh4 sh4Var = new sh4(i6, messageObject, document6, up8.c(i, messageObject.k));
                    if (sh4Var.g) {
                        og4.I(i6).g(document6);
                        sh4Var.a();
                        od2Var.Y();
                        return;
                    } else if (!sh4Var.f) {
                        og4.I(i6).a0(document6, messageObject, 2, 0);
                        sh4Var.a();
                        od2Var.Y();
                        return;
                    } else {
                        TLRPC.Message message2 = messageObject.k;
                        TLRPC.TL_message V52 = yv1.V5(message2);
                        V52.media = messageMedia;
                        V52.attachPath = up8.c(i, message2);
                        i7 = ((e) yv1Var).currentAccount;
                        xa7 xa7Var3 = new xa7(i7, V52, false, true);
                        if (xa7.y(messageMedia.document)) {
                            PhotoViewer.s0().U1(null, yv1Var, yv1Var.Na);
                            PhotoViewer s0 = PhotoViewer.s0();
                            if (xa7Var3.D != 0) {
                                j = yv1Var.q6;
                                j2 = yv1Var.i7;
                                j3 = yv1Var.b();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            s0.m1(xa7Var3, yv1Var, j, j2, j3, yv1Var.pb);
                            return;
                        }
                        try {
                            nm.v2(xa7Var3, yv1Var.getParentActivity(), yv1Var.Na, false);
                            return;
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            yv1Var.L4(xa7Var3);
                            return;
                        }
                    }
                }
                TLRPC.Message message3 = messageObject.k;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
                if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || xa7.X4(document3))) {
                    if (messageMedia3 == messageMedia) {
                        i2 = arrayList3.size();
                    } else {
                        i2 = -1;
                    }
                    TLRPC.TL_message V53 = yv1.V5(message3);
                    V53.media = messageMedia3;
                    V53.attachPath = up8.c(-2, message3);
                    i5 = ((e) yv1Var).currentAccount;
                    arrayList3.add(new xa7(i5, V53, false, true));
                    arrayList2.add(-2);
                } else {
                    i2 = -1;
                }
                if (messageObject.L0 && (rjcVar = tL_messageMediaPoll.results) != null && (messageMedia2 = rjcVar.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || xa7.X4(document2))) {
                    if (messageMedia2 == messageMedia) {
                        i2 = arrayList3.size();
                    }
                    TLRPC.TL_message V54 = yv1.V5(message3);
                    V54.media = messageMedia2;
                    V54.attachPath = up8.c(-3, message3);
                    rjc rjcVar2 = tL_messageMediaPoll.results;
                    V54.message = rjcVar2.solution;
                    V54.entities = rjcVar2.solution_entities;
                    i4 = ((e) yv1Var).currentAccount;
                    arrayList3.add(new xa7(i4, V54, false, true));
                    arrayList2.add(-3);
                }
                goe.b(tL_messageMediaPoll.poll, yv1Var.getUserConfig().e());
                ojc ojcVar = tL_messageMediaPoll.poll;
                ArrayList<TLRPC.PollAnswer> arrayList4 = ojcVar.shuffled_answers;
                if (arrayList4 == null) {
                    arrayList4 = ojcVar.answers;
                }
                int i10 = i2;
                for (int i11 = 0; i11 < arrayList4.size(); i11++) {
                    TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
                    TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
                    if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || xa7.X4(document))) {
                        if (pollAnswer2.unshuffled_index == i) {
                            i10 = arrayList3.size();
                        }
                        TLRPC.TL_message V55 = yv1.V5(message3);
                        V55.media = messageMedia4;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                        V55.message = tL_textWithEntities2.text;
                        V55.entities = tL_textWithEntities2.entities;
                        V55.attachPath = up8.c(pollAnswer2.unshuffled_index, message3);
                        i3 = ((e) yv1Var).currentAccount;
                        arrayList3.add(new xa7(i3, V55, false, true));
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
    public final void s0(defpackage.od2 r25, float r26, float r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.s0(od2, float, float, boolean):void");
    }

    @Override
    public final void s1(od2 od2Var, boolean z) {
        e(od2Var, z, false, false);
    }

    @Override
    public final void t() {
        this.a.Tc();
    }

    @Override
    public final void t0() {
        od2 od2Var;
        xa7 messageObject;
        rn l;
        yv1 yv1Var = this.a;
        if (!yv1Var.E3 && !fna.u0 && yv1Var.E0 != null && yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
            ym5 ym5Var = yv1Var.M2;
            if (ym5Var != null) {
                if (ym5Var.c0) {
                    return;
                }
            } else {
                int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
                if (indexOfChild != -1) {
                    ym5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yv1Var.M2 = D4;
                    D4.d = 10000L;
                    D4.n(yv1Var.getParentActivity().getResources().getDrawable(2131232827).mutate());
                    yv1Var.M2.v(ki6.M0(2131753716, null));
                } else {
                    return;
                }
            }
            int childCount = yv1Var.E0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = yv1Var.E0.getChildAt(i);
                if ((childAt instanceof od2) && (messageObject = (od2Var = (od2) childAt).getMessageObject()) != null && xa7.Y4(messageObject.k) && (l = od2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !yv1Var.M2.c0) {
                    ImageReceiver photoImage = od2Var.getPhotoImage();
                    float F7 = yv1Var.F7(od2Var, photoImage.P0);
                    float f = photoImage.R0;
                    View view = (View) od2Var.getParent();
                    float F72 = yv1Var.F7(od2Var, -od2Var.getTop());
                    if (F7 <= nm.M(80.0f)) {
                        continue;
                    } else if ((F7 + f) - F72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        yv1Var.pc = od2Var;
                        ym5 ym5Var2 = yv1Var.M2;
                        ym5Var2.u0 = new qo1(yv1Var, (byte) 11);
                        ym5Var2.z(yv1Var.E7(od2Var, od2Var.getNoSoundIconCenterX()), F7, true);
                        fna.E(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void t1(ta7 ta7Var) {
        StaticLayout staticLayout = ta7Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = ta7Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new cm2(ta7Var.O, charSequence, false), 0, spannableString.length(), 33);
            nm.g(spannableString);
            u41.b0(this.a).i(ki6.M0(2131751945, null)).j();
        }
    }

    @Override
    public final void u(od2 od2Var, efc efcVar) {
        lr1 lr1Var;
        int i;
        sk7 sk7Var;
        xa7 messageObject = od2Var.getMessageObject();
        if (efcVar instanceof gfc) {
            yv1 yv1Var = this.a;
            d21 d21Var = yv1Var.Kc;
            if (d21Var != null) {
                d21Var.a(true);
                yv1Var.Kc = null;
            }
            if (od2Var.getMessageObject() == null) {
                yv1Var.Kc = null;
                lr1Var = null;
            } else {
                lr1Var = new lr1(yv1Var, od2Var.getMessageObject().j1(), od2Var, (byte) 1);
                yv1Var.Kc = lr1Var;
            }
            i = ((e) this.a).currentAccount;
            o5b v = o5b.v(i, false);
            Objects.requireNonNull(lr1Var);
            ep1 ep1Var = new ep1(lr1Var, (byte) 11);
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            wie F = o5b.F();
            if (messageObject != null && context != null) {
                long E0 = xa7.E0(messageObject.k);
                int j1 = messageObject.j1();
                ?? tLObject = new TLObject();
                tLObject.peer = gj7.w1(v.a).n1(E0);
                tLObject.msg_id = j1;
                ?? tLMethod = new TLMethod();
                JSONObject u = ny0.u(F, false);
                if (u != null) {
                    ?? tLObject2 = new TLObject();
                    tLMethod.theme_params = tLObject2;
                    tLObject2.data = u.toString();
                }
                tLMethod.invoice = tLObject;
                sk7Var = new sk7(v, ConnectionsManager.getInstance(v.a).sendRequest(tLMethod, new rv0(v, messageObject, (Object) tLObject, ep1Var, (byte) 23)), (byte) 24);
            } else {
                sk7Var = null;
            }
            if (sk7Var != null) {
                lr1Var.b = sk7Var;
                lr1Var.d();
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
                efc efcVar2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                if (efcVar2 instanceof ffc) {
                    ffc ffcVar = (ffc) efcVar2;
                    if (ffcVar == efcVar) {
                        i2 = arrayList.size();
                    }
                    TLRPC.TL_message V5 = yv1.V5(message);
                    if (!TextUtils.isEmpty(ffcVar.attachPath)) {
                        V5.attachPath = ffcVar.attachPath;
                    } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                        V5.attachPath = message.attachPath;
                    }
                    V5.media = ffcVar.media;
                    V5.noforwards = true;
                    arrayList.add(new xa7(messageObject.K1, V5, false, true));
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
    public final boolean v0(defpackage.od2 r44, org.telegram.tgnet.TLRPC.PollAnswer r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv1.v0(od2, org.telegram.tgnet.TLRPC$PollAnswer):boolean");
    }

    @Override
    public final String w(long j) {
        cic cicVar;
        String D0;
        yv1 yv1Var = this.a;
        if (!n6f.w(yv1Var.f)) {
            tub tubVar = yv1Var.e;
            if (tubVar != null && !pe2.V(tubVar) && (D0 = yv1Var.getMessagesController().D0(yv1Var.e.id, j)) != null) {
                return D0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = yv1Var.v4;
            if (tL_forumTopic != null && (cicVar = tL_forumTopic.from_id) != null && (cicVar.user_id == j || cicVar.channel_id == j || cicVar.chat_id == j)) {
                return ki6.M0(2131743471, null);
            }
        }
        return null;
    }

    @Override
    public final void w0(od2 od2Var, long j) {
        Bundle k = ss6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, od2Var.getMessageObject(), null)) {
            eVar.presentFragment(new yv1(k));
        }
    }

    @Override
    public final boolean x0(od2 od2Var) {
        int i;
        xa7 messageObject;
        TLRPC.Message message;
        if (od2Var != null) {
            yv1 yv1Var = this.a;
            if (yv1Var.getParentActivity() != null) {
                i = ((e) yv1Var).currentAccount;
                if (gj7.w1(i).K4() && (messageObject = od2Var.getMessageObject()) != null && (message = messageObject.k) != null && message.rich_message != null) {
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
    public final void x1(od2 od2Var, int i) {
        j2d j2dVar;
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        qzc qzcVar;
        String M0;
        int i4;
        qzc qzcVar2;
        int i5;
        j2d j2dVar2;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        final boolean z;
        xa7 messageObject = od2Var.getMessageObject();
        boolean z2 = false;
        fv1 fv1Var = null;
        fv1 fv1Var2 = null;
        File file = null;
        fv1 fv1Var3 = null;
        fv1 fv1Var4 = null;
        if (i == 19) {
            d21 d21Var = this.a.Kc;
            if (d21Var != null) {
                d21Var.a(true);
            }
            yv1 yv1Var = this.a;
            if (od2Var.getMessageObject() != null) {
                fv1Var2 = new fv1(this, od2Var, (byte) 2);
            }
            yv1Var.Kc = fv1Var2;
            yv1 yv1Var2 = this.a;
            final d21 d21Var2 = yv1Var2.Kc;
            final Activity parentActivity = yv1Var2.getParentActivity();
            final wie resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            d21Var2.d();
            d21Var2.b = new to0(atomicBoolean, (byte) 0);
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
            tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(-messageObject.d1()));
            if (O0 != null && pe2.V(O0)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            mp0.e(messageObject, new d8f(atomicBoolean, d21Var2, z, b, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final d21 b;
                public final boolean c;
                public final String d;
                public final TLRPC.TL_messageMediaGiveaway e;
                public final Activity f;
                public final wie g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override
                public final void a(Object obj) {
                    ved vedVar = (ved) obj;
                    if (!this.a.get()) {
                        this.b.b();
                        boolean z3 = vedVar instanceof wed;
                        boolean z4 = this.c;
                        String str = this.d;
                        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                        Activity activity = this.f;
                        wie wieVar = this.g;
                        if (z3) {
                            xo0.d(z4, str, (wed) vedVar, tL_messageMediaGiveaway3, activity, wieVar);
                        } else if (vedVar instanceof xed) {
                            xo0.e(z4, str, (xed) vedVar, tL_messageMediaGiveaway3, activity, wieVar);
                        }
                    }
                }
            }, new no0(atomicBoolean, d21Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = y21.a;
            org.telegram.messenger.a.q();
            e21.u(this.a.getParentActivity(), y21.g);
        } else if (i == 84) {
            this.a.Va(od2Var);
        } else if (i == 80) {
            yv1 yv1Var3 = this.a;
            bo boVar = ir8.K1;
            if (yv1Var3.getParentActivity() != null) {
                yv1Var3.showDialog(new ir8(yv1Var3.getContext(), yv1Var3.getCurrentAccount(), messageObject, yv1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 != null && (j2dVar2 = messageMedia4.webpage) != null && j2dVar2.cached_page != null) {
                w02 w02Var = this.a.g4;
                if (w02Var != null) {
                    String str = j2dVar2.url;
                    df4 df4Var = w02Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(df4Var.a) || uptimeMillis - df4Var.b >= 1000) {
                        df4Var.a = str;
                        df4Var.b = uptimeMillis;
                        w02Var.a(messageObject, "open_iv", null, null, false);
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
                qzcVar2 = gj7.w1(i5).b2(Long.valueOf(j2));
            } else {
                qzcVar2 = null;
            }
            yv1 yv1Var4 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (qzcVar2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", qzcVar2.id);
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
                yv1Var4.showDialog(new zf8(yv1Var4, null, qzcVar2, null, file, sf8.i(str2, false), str4, str5, yv1Var4.Na));
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new yv1(ss6.k(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                qzcVar = gj7.w1(i4).b2(Long.valueOf(j3));
            } else {
                qzcVar = null;
            }
            if (qzcVar != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    M0 = messageObject.a2.toString();
                } else if (!TextUtils.isEmpty(qzcVar.phone)) {
                    M0 = emb.l(new StringBuilder("+"), qzcVar.phone, sf8.g());
                } else {
                    String str6 = xa7.s1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = sf8.g().f(str6);
                    } else {
                        M0 = ki6.M0(2131747397, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", qzcVar.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new bw2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.D4()) {
                this.a.ja(messageObject, false, false);
                if (messageObject.T0 != null) {
                    d21 d21Var3 = this.a.Kc;
                    if (d21Var3 != null) {
                        d21Var3.a(true);
                    }
                    yv1 yv1Var5 = this.a;
                    if (od2Var.getMessageObject() != null) {
                        fv1Var3 = new fv1(this, od2Var, (byte) 4);
                    }
                    yv1Var5.Kc = fv1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    yv1 yv1Var6 = this.a;
                    e21.t(parentActivity2, parse, true, false, false, yv1Var6.Kc, null, false, yv1Var6.getMessagesController().r4.Q2.f, false, false);
                    return;
                }
                return;
            }
            j2d e2 = messageObject.e2();
            if (e2 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
                e2 = messageMedia2.webpage;
            }
            j2d j2dVar3 = e2;
            if (j2dVar3 != null) {
                if (j2dVar3.attributes != null) {
                    for (int i6 = 0; i6 < j2dVar3.attributes.size(); i6++) {
                        if ((j2dVar3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) j2dVar3.attributes.get(i6)).storyItem) != null) {
                            storyItem.dialogId = fj3.n(tL_webPageAttributeStory.peer);
                            tL_webPageAttributeStory.storyItem.messageId = messageObject.j1();
                            tL_webPageAttributeStory.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, leb.a(this.a.E0));
                            return;
                        }
                    }
                }
                if (!this.a.Ea(j2dVar3.url, od2Var, null, messageObject.j1(), 2)) {
                    d21 d21Var4 = this.a.Kc;
                    if (d21Var4 != null) {
                        d21Var4.a(true);
                    }
                    yv1 yv1Var7 = this.a;
                    if (od2Var.getMessageObject() != null) {
                        fv1Var4 = new fv1(this, od2Var, (byte) 5);
                    }
                    yv1Var7.Kc = fv1Var4;
                    e21.t(this.a.getParentActivity(), Uri.parse(j2dVar3.url), true, true, false, this.a.Kc, null, false, true, false, false);
                }
            }
        } else {
            if (i == 24) {
                z2 = true;
            }
            TLRPC.Message message2 = messageObject.k;
            if (message2 != null && (messageMedia = message2.media) != null) {
                j2dVar = messageMedia.webpage;
            } else {
                j2dVar = null;
            }
            if (j2dVar != null && j2dVar.url != null) {
                Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(j2dVar.url);
                d21 d21Var5 = this.a.Kc;
                if (d21Var5 != null) {
                    d21Var5.a(true);
                }
                yv1 yv1Var8 = this.a;
                if (od2Var.getMessageObject() != null) {
                    fv1Var = new fv1(this, od2Var, (byte) 3);
                }
                yv1Var8.Kc = fv1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (sy6.e0(i2).r0(group) == null) {
                        this.a.Kc.d();
                        ?? tLMethod = new TLMethod();
                        ?? tLObject = new TLObject();
                        tLObject.short_name = group;
                        tLMethod.stickerset = tLObject;
                        i3 = ((e) this.a).currentAccount;
                        this.a.Kc.b = new xe(this, ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new ka1(this, z2, (byte) 1)), (byte) 22);
                        return;
                    }
                }
                e21.t(this.a.getParentActivity(), Uri.parse(j2dVar.url), true, true, false, this.a.Kc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final int y0() {
        yv1 yv1Var = this.a;
        cs1 cs1Var = yv1Var.E0;
        if (cs1Var == null) {
            return 0;
        }
        return (cs1Var.getMeasuredHeight() - yv1Var.E0.getPaddingBottom()) - ((int) yv1Var.Y9);
    }

    @Override
    public final void y1(od2 od2Var, boolean z, boolean z2) {
        e(od2Var, z, false, z2);
    }

    @Override
    public final void z(od2 od2Var, float f, float f2) {
        yv1 yv1Var = this.a;
        yv1Var.f6(od2Var, false, false, f, f2, true, false, false);
        yv1Var.E0.getClass();
        yv1Var.Vc(RecyclerView.U(od2Var));
    }

    @Override
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        Uri parse;
        boolean z2;
        fv1 fv1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && e21.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        yv1 yv1Var = this.a;
        w02 w02Var = yv1Var.g4;
        if (w02Var != null) {
            w02Var.b(od2Var.getMessageObject(), str);
        }
        d21 d21Var = yv1Var.Kc;
        if (d21Var != null) {
            d21Var.a(true);
        }
        if (od2Var.getMessageObject() == null) {
            fv1Var = null;
        } else {
            fv1Var = new fv1(this, od2Var, (byte) 6);
        }
        yv1Var.Kc = fv1Var;
        if (!z2 && !e21.g(parse, false, null)) {
            qk.o0(yv1Var, str, true, true, true, !z2, yv1Var.Kc, j2dVar, yv1Var.Na);
        } else {
            e21.t(yv1Var.getParentActivity(), parse, true, true, false, yv1Var.Kc, null, false, true, false, false);
        }
    }
}
