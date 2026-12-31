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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class iu1 implements ac2 {
    public final wu1 a;

    public iu1(wu1 wu1Var) {
        this.a = wu1Var;
    }

    @Override
    public final void A(hc2 hc2Var) {
        z77 messageObject;
        if (hc2Var != null && (messageObject = hc2Var.getMessageObject()) != null && messageObject.k != null) {
            int j1 = messageObject.j1();
            wu1 wu1Var = this.a;
            if (wu1Var.Gc != j1 || wu1Var.Hc != 7) {
                h4c n1 = wu1Var.getMessagesController().n1(z77.E0(messageObject.k));
                ?? tLMethod = new TLMethod();
                tLMethod.peer = n1;
                tLMethod.id = j1;
                t11 t11Var = wu1Var.Kc;
                if (t11Var != null) {
                    t11Var.a(true);
                    wu1Var.Kc = null;
                }
                uq1 uq1Var = new uq1(wu1Var, j1, hc2Var, (byte) 2);
                uq1Var.b = new xi1(wu1Var, r3, (byte) 15);
                wu1Var.Kc = uq1Var;
                uq1Var.d();
                int[] iArr = {wu1Var.getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new bn1(wu1Var, uq1Var, iArr, hc2Var, messageObject, (byte) 2))};
            }
        }
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
        fac facVar;
        int i;
        int i2;
        int i3;
        int M;
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject != null && (facVar = messageObject.k) != null) {
            byte b = wr0Var.a;
            xxc xxcVar = null;
            wu1 wu1Var = this.a;
            if (b == 1) {
                long n = nth.n(facVar.from_id);
                x0 x0Var = new x0(this, facVar, (byte) 29);
                Pattern pattern = sk.a;
                Activity parentActivity = wu1Var.getParentActivity();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, parentActivity);
                String M0 = rf6.M0(2131743800, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = pm.X2(rf6.a0(null, null, 2131743799, gg7.w1(zhf.w0).E1(n, false)));
                FrameLayout frameLayout = new FrameLayout(parentActivity);
                frameLayout.setClipChildren(false);
                EditText editText = new EditText(parentActivity);
                bwe.X(editText, ave.A6, null);
                editText.setHint(rf6.M0(2131743798, null));
                bwe.D(editText, ave.B6, null);
                editText.setTextSize(1, 16.0f);
                editText.setBackground(ave.R(parentActivity));
                editText.setMaxLines(4);
                editText.setRawInputType(147457);
                editText.setImeOptions(6);
                editText.setFilters(new InputFilter[]{new lk(parentActivity)});
                if (rf6.a0) {
                    i3 = pm.M(24.0f);
                } else {
                    i3 = 0;
                }
                int M2 = pm.M(8.0f);
                if (rf6.a0) {
                    M = 0;
                } else {
                    M = pm.M(24.0f);
                }
                editText.setPadding(i3, M2, M, pm.M(8.0f));
                editText.setSelection(editText.getText().toString().length());
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.j(rf6.M0(2131751527, null), new n(x0Var, editText, (byte) 1));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                bfVar.R = new ng(editText, (byte) 0);
                frameLayout.addView(editText, g2i.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
                editText.requestFocus();
                pm.i3(new b1(editText, (byte) 15), 100L);
                wu1Var.showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                }
            } else if (b == 2) {
                if (facVar.suggested_post != null) {
                    i = ((e) wu1Var).currentAccount;
                    boolean A = gd2.A(i, wu1Var.e, 24);
                    if (A) {
                        i2 = ((e) wu1Var).currentAccount;
                        gd2.A(i2, wu1Var.e, 5);
                    }
                    gi giVar = new gi(this, facVar, A, messageObject, (byte) 6);
                    b1d b1dVar = facVar.suggested_post;
                    if (b1dVar != null) {
                        xxcVar = b1dVar.price;
                    }
                    wu1Var.z5(giVar, wk.m(xxcVar), !A);
                }
            } else if (b == 3) {
                wu1Var.f6(hc2Var, true, false, hc2Var.getLastTouchX(), hc2Var.getLastTouchY(), true, false, true);
            } else if (b == 4) {
                wu1Var.k2.k(messageObject.g2(), true);
            }
        }
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
        int i;
        if (hc2Var != null && document != null) {
            wu1 wu1Var = this.a;
            if (wu1Var.getParentLayout() != null && U1(hc2Var)) {
                boolean X3 = z77.X3(document);
                hc2Var.setScrimBlockBounds(rectF);
                wx5 K = wx5.K(wu1Var, hc2Var);
                if (X3) {
                    i = 2131745440;
                } else {
                    i = 2131745460;
                }
                K.b(2131232129, rf6.M0(i, null), new qo1(this, hc2Var, document, (byte) 4), false);
                K.p = new yt1(hc2Var, rectF, (byte) 0);
                K.c0();
            }
        }
    }

    @Override
    public final boolean B0(long j) {
        lqb P0;
        wu1 wu1Var = this.a;
        iqb iqbVar = wu1Var.e;
        if (iqbVar == null || gd2.V(iqbVar)) {
            return false;
        }
        gg7 messagesController = wu1Var.getMessagesController();
        long j2 = wu1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        iqb O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        bm6 bm6Var = (bm6) messagesController.v1.f(j2);
        if (bm6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                ksb ksbVar = P0.participants.participants.get(i);
                if (ksbVar.user_id == j) {
                    return ksbVar instanceof osb;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) bm6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override
    public final void D(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        fac facVar = messageObject.k;
        facVar.summarizedOpen = !facVar.summarizedOpen;
        messageObject.w6(true);
        wu1 wu1Var = this.a;
        wu1Var.getMessagesStorage().e2(z77.E0(messageObject.k), messageObject.k);
        wu1Var.getMessagesController().o4.j(messageObject, true, false);
        e(hc2Var, true, false, true);
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
        e(hc2Var, z, true, false);
    }

    @Override
    public final void E1() {
        wue wueVar;
        wu1 wu1Var = this.a;
        if (wu1Var.q1 != null && wu1Var.getParentActivity() != null) {
            Context context = wu1Var.q1.getContext();
            wueVar = ((e) wu1Var).resourceProvider;
            lh5.V0(context, wu1Var, wueVar, null);
        }
    }

    @Override
    public final void F0(defpackage.hc2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.F0(hc2):void");
    }

    @Override
    public final boolean F1(pn pnVar) {
        q6c o1;
        int i;
        wu1 wu1Var = this.a;
        if (!wu1Var.getMessagesController().R3() && pnVar != null && !pnVar.standard) {
            long documentId = pnVar.getDocumentId();
            TLRPC.Document document = pnVar.document;
            if (document == null) {
                i = ((e) wu1Var).currentAccount;
                document = en.e(i, documentId);
            }
            if (document != null && (o1 = z77.o1(document)) != null) {
                cw6.e0(zhf.w0).o0(o1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(o1);
                l04 l04Var = new l04(wu1Var, wu1Var.getParentActivity(), wu1Var.Na, arrayList);
                e04 e04Var = l04Var.o1;
                e04Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(e04Var);
                e04Var.r = imageReceiver;
                if (e04Var.d) {
                    imageReceiver.H();
                }
                e04Var.s = true;
                e04Var.w.f(true, 1.0f);
                e04Var.r.X(tq5.c(document), "140_140", tq5.d(le4.y(document.thumbs, 90, false, null, false), document), "140_140", lr3.d(document.thumbs, ave.g6, 0.2f, true), 0L, null, null, 0);
                e04Var.r.k0(7);
                ImageReceiver imageReceiver2 = e04Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = e04Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.n0(e04Var);
                boolean g8 = wu1Var.g8();
                l04Var.j0 = g8;
                l04Var.h = g8;
                wu1Var.showDialog(l04Var);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void G(defpackage.hc2 r22, int r23, float r24, float r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.G(hc2, int, float, float, boolean):void");
    }

    @Override
    public final boolean H() {
        SparseArray[] sparseArrayArr = this.a.t6;
        if (sparseArrayArr[1].size() + sparseArrayArr[0].size() <= 0) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean H1(hc2 hc2Var, final s8d s8dVar) {
        ?? r2;
        ?? r4;
        char c;
        int i;
        ud0 b;
        int i2;
        as1 as1Var;
        xq1 xq1Var;
        if (!f()) {
            return false;
        }
        wu1 wu1Var = this.a;
        if (wu1Var.e != null && (((as1Var = wu1Var.h1) == null || as1Var.getVisibility() != 0) && ((xq1Var = wu1Var.X) == null || xq1Var.getVisibility() != 0))) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        iqb iqbVar = wu1Var.e;
        if (iqbVar != null && ((wu1Var.w4 == 0 || wu1Var.B4) && (!gd2.T(iqbVar) || wu1Var.e.megagroup))) {
            r4 = 1;
        } else {
            r4 = 0;
        }
        zd0[] zd0VarArr = new zd0[r2 + 2 + r4];
        zd0VarArr[0] = zd0.d;
        zd0VarArr[1] = zd0.h;
        if (r2 != 0) {
            zd0VarArr[2] = zd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            zd0VarArr[c] = zd0.r;
        }
        t8d c2 = wu1Var.getMessagesController().c2(s8dVar.id);
        if (c2 == null) {
            i = ((e) wu1Var).classGuid;
            b = ud0.b(s8dVar, i, zd0VarArr);
        } else {
            b = ud0.c(s8dVar, c2, zd0VarArr);
            if (!gk4.j(b)) {
                i2 = ((e) wu1Var).classGuid;
                b = ud0.b(s8dVar, i2, zd0VarArr);
            }
        }
        if (gk4.j(b)) {
            gk4.u().X((ViewGroup) wu1Var.fragmentView, wu1Var.Na, b, new cg(this, hc2Var, s8dVar, (byte) 15));
            return true;
        }
        wx5 K = wx5.K(wu1Var, hc2Var);
        K.b(2131232281, rf6.M0(2131747318, null), new Runnable(this) {
            public final iu1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                s8d s8dVar2 = s8dVar;
                iu1 iu1Var = this.b;
                switch (b2) {
                    case 0:
                        iu1Var.k(s8dVar2, false);
                        return;
                    case 1:
                        iu1Var.b(s8dVar2);
                        return;
                    default:
                        iu1Var.a.Na(s8dVar2);
                        return;
                }
            }
        }, false);
        K.b(2131232128, rf6.M0(2131745124, null), new qo1(this, hc2Var, s8dVar, (byte) 5), false);
        K.l(2131232237, rf6.M0(2131748215, null), new Runnable(this) {
            public final iu1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                s8d s8dVar2 = s8dVar;
                iu1 iu1Var = this.b;
                switch (b2) {
                    case 0:
                        iu1Var.k(s8dVar2, false);
                        return;
                    case 1:
                        iu1Var.b(s8dVar2);
                        return;
                    default:
                        iu1Var.a.Na(s8dVar2);
                        return;
                }
            }
        }, r2);
        K.l(2131232369, rf6.M0(2131753712, null), new Runnable(this) {
            public final iu1 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r3;
                s8d s8dVar2 = s8dVar;
                iu1 iu1Var = this.b;
                switch (b2) {
                    case 0:
                        iu1Var.k(s8dVar2, false);
                        return;
                    case 1:
                        iu1Var.b(s8dVar2);
                        return;
                    default:
                        iu1Var.a.Na(s8dVar2);
                        return;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -pm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
        fo5 fo5Var;
        int i;
        long j;
        int i2;
        fo5 fo5Var2;
        wu1 wu1Var = this.a;
        if (wu1Var.getParentActivity() != null && tLObject != null) {
            fo5Var = ((e) wu1Var).parentLayout;
            if (fo5Var != null) {
                fo5Var2 = ((e) wu1Var).parentLayout;
                if (((ActionBarLayout) fo5Var2).w()) {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            boolean z2 = tLObject instanceof iqb;
            if (z2) {
                bundle.putLong("chat_id", ((iqb) tLObject).id);
            } else if (tLObject instanceof s8d) {
                bundle.putLong("user_id", ((s8d) tLObject).id);
            } else {
                return;
            }
            iqb iqbVar = null;
            if (z && z2) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 2, wu1Var.getResourceProvider(), wu1Var.getParentActivity());
                bwe.h(ave.A8, wu1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
                c8 c8Var = new c8(wu1Var.getParentActivity(), false, false);
                c8Var.k(rf6.M0(2131747343, null), 2131232103, null);
                c8Var.setMinimumWidth(160);
                c8Var.setOnClickListener(new d81(this, (byte) 11));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(wu1Var.getParentActivity(), false, false);
                c8Var2.k(rf6.M0(2131746193, null), 2131232059, null);
                c8Var2.setMinimumWidth(160);
                c8Var2.setOnClickListener(new b0(this, (iqb) tLObject, hc2Var, (byte) 19));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                wu1 wu1Var2 = new wu1(bundle);
                wu1Var2.sa = true;
                wu1Var.presentFragmentAsPreviewWithMenu(wu1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                wu1Var.w5();
                return;
            }
            if (z2) {
                iqbVar = (iqb) tLObject;
            }
            if (gd2.V(iqbVar)) {
                iqb iqbVar2 = (iqb) tLObject;
                i = ((e) wu1Var).currentAccount;
                long j2 = -iqbVar2.id;
                if (iqbVar2.min) {
                    j = 0;
                } else {
                    j = iqbVar2.access_hash;
                }
                i2 = ((e) wu1Var).currentAccount;
                vc4 vc4Var = new vc4(j2, j, 0, "open_channel", null, "channel_rec", null, sc4.g(i2), Utilities.b.nextLong());
                String i3 = sc4.i(i);
                if (i3 != null) {
                    sc4.e.postRunnable(new oc4(i3, vc4Var, (byte) 0));
                }
            }
            wu1Var.presentFragment(new wu1(bundle));
        }
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
        tz1 tz1Var;
        String str;
        wu1 wu1Var = this.a;
        if (!z && (tz1Var = wu1Var.g4) != null) {
            z77 messageObject = hc2Var.getMessageObject();
            if (characterStyle instanceof hff) {
                str = "@";
            } else if ((characterStyle instanceof URLSpan) && !(characterStyle instanceof tq4)) {
                str = ((URLSpan) characterStyle).getURL();
            } else {
                str = null;
            }
            tz1Var.b(messageObject, str);
        }
        wu1Var.t6(characterStyle, z, hc2Var.getMessageObject(), hc2Var);
    }

    @Override
    public final void J1(hc2 hc2Var) {
        iqb iqbVar;
        ksb ksbVar;
        lqb P0;
        s8d currentUser = hc2Var.getCurrentUser();
        wu1 wu1Var = this.a;
        if (pm.G1(wu1Var.getParentActivity()) && (iqbVar = wu1Var.e) != null && currentUser != null && !gd2.V(iqbVar)) {
            gg7 messagesController = wu1Var.getMessagesController();
            long j = wu1Var.e.id;
            long j2 = currentUser.id;
            bm6 bm6Var = (bm6) messagesController.v1.f(j);
            if (bm6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    ksbVar = P0.participants.participants.get(i);
                    if (ksbVar.user_id == j2) {
                        break;
                    }
                }
            }
            ksbVar = (TLObject) bm6Var.f(j2);
            d(hc2Var, ksbVar);
        }
    }

    @Override
    public final boolean K() {
        wu1 wu1Var = this.a;
        if (!iif.B(wu1Var.f) && !iif.D(wu1Var.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final void K1(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        wu1 wu1Var = this.a;
        wu1Var.A5 = messageObject;
        wu1Var.L7();
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        String str;
        wu1 wu1Var = this.a;
        if (!wu1Var.l8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (wu1Var.getParentActivity() != null) {
                if (wu1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    xr1 xr1Var = wu1Var.e0;
                    z77 messageObject = hc2Var.getMessageObject();
                    z77 messageObject2 = hc2Var.getMessageObject();
                    tq1 tq1Var = null;
                    if (tL_inlineButtonTypeUrl != null) {
                        str = tL_inlineButtonTypeUrl.url;
                    } else {
                        str = null;
                    }
                    t11 t11Var = wu1Var.Kc;
                    if (t11Var != null) {
                        t11Var.a(true);
                        wu1Var.Kc = null;
                    }
                    if (str != null && hc2Var.getMessageObject() != null) {
                        tq1Var = new tq1(wu1Var, hc2Var.getMessageObject().j1(), str, hc2Var, (byte) 1);
                        wu1Var.Kc = tq1Var;
                    } else {
                        wu1Var.Kc = null;
                    }
                    xr1Var.v0(keyboardButtonProto, messageObject, messageObject2, tq1Var);
                }
            }
        }
    }

    @Override
    public final mj8 L1() {
        return this.a.fb;
    }

    @Override
    public final int M() {
        return this.a.k4;
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
        ArrayList arrayList;
        int i2;
        TLRPC.Document document;
        int i3;
        apc apcVar;
        mfc mfcVar2;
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
        wue wueVar;
        wue wueVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        z77 messageObject = hc2Var.getMessageObject();
        mfc r1 = z77.r1(messageObject);
        if (mfcVar != null && messageObject != null && (r1 instanceof hgc)) {
            hgc hgcVar = (hgc) r1;
            tcd tcdVar = mfcVar.webpage;
            if (tcdVar != null) {
                s1(hc2Var, tcdVar, tcdVar.url, mfcVar.safe);
                return;
            }
            lyb lybVar = mfcVar.geo;
            int i10 = -1;
            wu1 wu1Var = this.a;
            if (lybVar != null) {
                if (pm.L1(wu1Var)) {
                    vg6 vg6Var = new vg6(3);
                    wueVar2 = ((e) wu1Var).resourceProvider;
                    vg6Var.setResourceProvider(wueVar2);
                    fac facVar = new fac();
                    facVar.local_id = -1;
                    facVar.peer_id = wu1Var.getMessagesController().C1(wu1Var.a());
                    mfc mfcVar3 = new mfc();
                    mfcVar3.geo = mfcVar.geo;
                    String str = mfcVar.address;
                    if (str == null) {
                        if (tocVar != null && (tL_textWithEntities = tocVar.text) != null) {
                            str = tL_textWithEntities.text;
                        } else {
                            str = "";
                        }
                    }
                    mfcVar3.address = str;
                    facVar.media = mfcVar3;
                    vg6Var.Y0 = false;
                    vg6Var.O0(new z77(zhf.w0, facVar, false, false));
                    wu1Var.presentFragment(vg6Var);
                }
            } else if (z77.Z2(mfcVar.document)) {
                zw2.e().m(wu1Var.getParentActivity());
                zw2.e().l(new hu1(this, hgcVar, tocVar, hc2Var));
                zw2 e = zw2.e();
                TLRPC.Document document4 = mfcVar.document;
                if (z77.T2(document4)) {
                    i9 = 2;
                } else {
                    i9 = 0;
                }
                z77 messageObject2 = hc2Var.getMessageObject();
                wueVar = ((e) wu1Var).resourceProvider;
                e.j(document4, null, "", null, null, i9, false, messageObject2, wueVar, 200);
            } else if (z77.X3(mfcVar.document)) {
                z77 z77Var = MediaController.x().y0;
                if (MediaController.x().H(messageObject) && z77Var != null) {
                    boolean z3 = z77Var.m0;
                    if (i == -3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z3 == z2) {
                        if (MediaController.x().G()) {
                            MediaController.x().Q(z77Var);
                            return;
                        } else {
                            MediaController.x().P(z77Var, true);
                            return;
                        }
                    }
                }
                fac facVar2 = messageObject.k;
                thc V5 = wu1.V5(facVar2);
                V5.media = mfcVar;
                V5.attachPath = sm8.c(i, facVar2);
                ArrayList arrayList2 = new ArrayList();
                i8 = ((e) wu1Var).currentAccount;
                z77 z77Var2 = new z77(i8, V5, false, true);
                if (i == -3) {
                    z = true;
                } else {
                    z = false;
                }
                z77Var2.m0 = z;
                arrayList2.add(z77Var2);
                if (MediaController.x().H(messageObject)) {
                    MediaController.x().l(false, true, false, false);
                }
                MediaController.x().m0(arrayList2, z77Var2, 0L, true, null, 0L);
            } else {
                TLRPC.Document document5 = mfcVar.document;
                if (document5 != null && !z77.Y4(document5)) {
                    i6 = ((e) wu1Var).currentAccount;
                    TLRPC.Document document6 = mfcVar.document;
                    pf4 pf4Var = new pf4(i6, messageObject, document6, sm8.c(i, messageObject.k));
                    if (pf4Var.g) {
                        le4.I(i6).g(document6);
                        pf4Var.a();
                        hc2Var.X();
                        return;
                    } else if (!pf4Var.f) {
                        le4.I(i6).a0(document6, messageObject, 2, 0);
                        pf4Var.a();
                        hc2Var.X();
                        return;
                    } else {
                        fac facVar3 = messageObject.k;
                        thc V52 = wu1.V5(facVar3);
                        V52.media = mfcVar;
                        V52.attachPath = sm8.c(i, facVar3);
                        i7 = ((e) wu1Var).currentAccount;
                        ps0 ps0Var = new ps0(i7, (fac) V52, false, true, (byte) 4);
                        if (z77.y(mfcVar.document)) {
                            PhotoViewer.q0().U1(null, wu1Var, wu1Var.Na);
                            PhotoViewer q0 = PhotoViewer.q0();
                            if (ps0Var.D != 0) {
                                j = wu1Var.q6;
                                j2 = wu1Var.i7;
                                j3 = wu1Var.b();
                            } else {
                                j = 0;
                                j2 = 0;
                                j3 = 0;
                            }
                            q0.m1(ps0Var, wu1Var, j, j2, j3, wu1Var.pb);
                            return;
                        }
                        try {
                            pm.v2(ps0Var, wu1Var.getParentActivity(), wu1Var.Na, false);
                            return;
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                            wu1Var.L4(ps0Var);
                            return;
                        }
                    }
                }
                fac facVar4 = messageObject.k;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                mfc mfcVar4 = hgcVar.attached_media;
                if (mfcVar4 != null && mfcVar4.geo == null && ((document3 = mfcVar4.document) == null || z77.Y4(document3))) {
                    if (mfcVar4 == mfcVar) {
                        i2 = arrayList4.size();
                    } else {
                        i2 = -1;
                    }
                    thc V53 = wu1.V5(facVar4);
                    V53.media = mfcVar4;
                    V53.attachPath = sm8.c(-2, facVar4);
                    i5 = ((e) wu1Var).currentAccount;
                    arrayList = arrayList4;
                    arrayList.add(new ps0(i5, (fac) V53, false, true, (byte) 1));
                    arrayList3.add(-2);
                } else {
                    arrayList = arrayList4;
                    i2 = -1;
                }
                if (messageObject.L0 && (apcVar = hgcVar.results) != null && (mfcVar2 = apcVar.solution_media) != null && mfcVar2.geo == null && ((document2 = mfcVar2.document) == null || z77.Y4(document2))) {
                    if (mfcVar2 == mfcVar) {
                        i2 = arrayList.size();
                    }
                    thc V54 = wu1.V5(facVar4);
                    V54.media = mfcVar2;
                    V54.attachPath = sm8.c(-3, facVar4);
                    apc apcVar2 = hgcVar.results;
                    V54.message = apcVar2.solution;
                    V54.entities = apcVar2.solution_entities;
                    i4 = ((e) wu1Var).currentAccount;
                    arrayList.add(new ps0(i4, (fac) V54, false, true, (byte) 2));
                    arrayList3.add(-3);
                }
                d0f.b(hgcVar.poll, wu1Var.getUserConfig().e());
                soc socVar = hgcVar.poll;
                ArrayList<toc> arrayList5 = socVar.shuffled_answers;
                if (arrayList5 == null) {
                    arrayList5 = socVar.answers;
                }
                int i11 = 0;
                int i12 = i2;
                while (i11 < arrayList5.size()) {
                    toc tocVar2 = arrayList5.get(i11);
                    mfc mfcVar5 = tocVar2.media;
                    if (mfcVar5 != null && mfcVar5.geo == null && ((document = mfcVar5.document) == null || z77.Y4(document))) {
                        if (tocVar2.unshuffled_index == i) {
                            i12 = arrayList.size();
                        }
                        thc V55 = wu1.V5(facVar4);
                        V55.media = mfcVar5;
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = tocVar2.text;
                        V55.message = tL_textWithEntities2.text;
                        V55.entities = tL_textWithEntities2.entities;
                        V55.attachPath = sm8.c(tocVar2.unshuffled_index, facVar4);
                        i3 = ((e) wu1Var).currentAccount;
                        arrayList.add(new ps0(i3, (fac) V55, false, true, (byte) 3));
                        arrayList3.add(Integer.valueOf(tocVar2.unshuffled_index));
                    }
                    i11++;
                    i10 = -1;
                }
                if (i12 > i10 && !arrayList.isEmpty()) {
                    messageObject.s0 = arrayList3;
                    PhotoViewer.q0().U1(null, wu1Var, wu1Var.Na);
                    PhotoViewer.q0().o1(arrayList, i12, wu1Var.a(), 0L, 0L, wu1Var.qb);
                }
            }
        }
    }

    @Override
    public final void M1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new qk2(str2, str, false), 0, spannableString.length(), 33);
        pm.g(spannableString);
        j41.b0(this.a).i(rf6.M0(2131751945, null)).j();
    }

    @Override
    public final void N(hc2 hc2Var) {
        z77 primaryMessageObject = hc2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ud(primaryMessageObject, false);
    }

    @Override
    public final void N0(hc2 hc2Var) {
        int i;
        int i2;
        mr1 mr1Var;
        z77 primaryMessageObject = hc2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.l3 = !primaryMessageObject.l3;
            primaryMessageObject.M1 = true;
            wu1 wu1Var = this.a;
            jr1 jr1Var = wu1Var.E0;
            if (jr1Var != null && (mr1Var = wu1Var.G0) != null && mr1Var.y < 0) {
                for (int childCount = jr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = wu1Var.E0.getChildAt(childCount);
                    wu1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && mmh.d(childAt)) {
                        i2 = wu1Var.r7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            wu1Var.ud(primaryMessageObject, false);
            wj5 wj5Var = wu1Var.T1;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            if (i >= 0 && hc2Var.getCurrentMessagesGroup() == null) {
                wu1Var.G0.g1(i, i2);
            }
        }
    }

    @Override
    public final boolean N1(long r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.N1(long):boolean");
    }

    @Override
    public final int O(hc2 hc2Var) {
        hm8 hm8Var;
        wu1 wu1Var = this.a;
        if (wu1Var.Nd.f && (hm8Var = wu1Var.Wd) != null && hm8Var.n == hc2Var && hm8Var.a.getWidth() > 0) {
            return wu1Var.Wd.a.getHeight();
        }
        return 0;
    }

    @Override
    public final void P(hc2 hc2Var) {
        jqb jqbVar;
        wu1 wu1Var = this.a;
        if (wu1Var.getParentActivity() != null) {
            if (wu1Var.Ga == null) {
                e77 e77Var = new e77(wu1Var.getParentActivity());
                wu1Var.Ga = e77Var;
                wu1Var.q1.addView(e77Var, g2i.e(-1, -1, 48));
            }
            e77 e77Var2 = wu1Var.Ga;
            HashMap hashMap = (HashMap) e77Var2.d;
            ArrayList arrayList = (ArrayList) e77Var2.e;
            arrayList.clear();
            int i = e77Var2.c;
            zhf h = zhf.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = cw6.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    v1d v1dVar = (v1d) obj;
                    long j2 = v1dVar.peer.user_id;
                    if (j2 != 0 && gg7.w1(i).b2(Long.valueOf(v1dVar.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = gg7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                qub qubVar = (qub) arrayList4.get(i3);
                if (qubVar instanceof evb) {
                    long j3 = qubVar.id;
                    if (j3 != j && !nth.B(j3)) {
                        if (nth.D(qubVar.id)) {
                            s8d b2 = gg7.w1(i).b2(Long.valueOf(qubVar.id));
                            if (b2 != null && !iif.v(b2) && !iif.z(b2) && !iif.C(b2.id)) {
                                int i4 = qubVar.folder_id;
                                long j4 = qubVar.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            iqb O0 = gg7.w1(i).O0(Long.valueOf(-qubVar.id));
                            if (O0 != null && !O0.forum && !gd2.r0(O0) && ((!O0.gigagroup || gd2.N(O0)) && (!gd2.T(O0) || O0.creator || (((jqbVar = O0.admin_rights) != null && jqbVar.post_messages) || O0.megagroup)))) {
                                int i5 = qubVar.folder_id;
                                long j5 = qubVar.id;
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
            String c = e77.c(hc2Var);
            if (c != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && nth.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                i69 i69Var = new i69(e77Var2, hc2Var, arrayList5, new e49(e77Var2, c, (byte) 13));
                i69Var.setBounds(0, 0, e77Var2.getMeasuredWidth(), e77Var2.getMeasuredHeight());
                i69Var.setCallback(e77Var2);
                if (!hashMap.containsKey(c)) {
                    hashMap.put(c, i69Var);
                }
            }
        }
    }

    @Override
    public final void P0(hc2 hc2Var, float f, float f2) {
        this.a.f6(hc2Var, true, false, f, f2, false, false, false);
    }

    @Override
    public final void P1(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject != null && messageObject.D == 27) {
            messageObject.o6();
            messageObject.M1 = true;
            hc2Var.P1();
            hc2Var.requestLayout();
            this.a.H0.M(messageObject, false, false);
        }
    }

    @Override
    public final boolean Q0(defpackage.hc2 r40, defpackage.p1d r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.Q0(hc2, p1d):boolean");
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
        a aVar;
        wu1 wu1Var = this.a;
        aVar = ((e) wu1Var).actionBar;
        boolean z = true;
        if (!aVar.D() && !wu1Var.m8()) {
            if (hc2Var != null && hc2Var.getMessageObject() != null && hc2Var.getMessageObject().E4()) {
                q1(hc2Var, 10);
                return;
            }
            if (!gd2.c0(wu1Var.e) && !wu1Var.u8()) {
                z = false;
            }
            k(s8dVar, z);
            return;
        }
        wu1Var.cb(hc2Var, f, f2, true);
    }

    @Override
    public final fv1 R() {
        return this.a.ad;
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
        int i;
        int i2;
        wf7 wf7Var;
        Integer num;
        tq5 c;
        String str2;
        int themedColor;
        boolean isEmpty = TextUtils.isEmpty(str);
        wu1 wu1Var = this.a;
        if (isEmpty) {
            i = ((e) wu1Var).currentAccount;
            sq8 sq8Var = new sq8(wu1Var, i, s8dVar, null, null, wu1Var.Na);
            hc2Var.getLocationOnScreen(new int[2]);
            sq8Var.p2 = hc2Var.getNameStatusX();
            sq8Var.q2 = hc2Var.getNameStatusY();
            sq8Var.t2 = hc2Var.getScaleX();
            sq8Var.r2 = hc2Var.getLeft();
            sq8Var.s2 = hc2Var.getTop();
            sq8Var.u2 = hc2Var;
            int f = iif.f(s8dVar);
            if (f >= 7) {
                i2 = ((e) wu1Var).currentAccount;
                a01 a01Var = gg7.w1(i2).K3;
                if (a01Var != null) {
                    wf7Var = a01Var.g(f);
                } else {
                    wf7Var = null;
                }
                if (wf7Var != null) {
                    num = Integer.valueOf(wf7Var.f());
                } else {
                    num = null;
                }
                sq8Var.o2 = num;
            } else {
                sq8Var.o2 = Integer.valueOf(wu1Var.getThemedColor(ave.l8[f]));
            }
            cn cnVar = hc2Var.cb;
            if (cnVar != null && (cnVar.f[0] instanceof en)) {
                sq8Var.t2 *= 0.95f;
                if (document != null) {
                    wf0 wf0Var = new wf0(wu1Var.getParentActivity());
                    ijb d = lr3.d(document.thumbs, ave.g6, 0.2f, false);
                    TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
                    if ("video/webm".equals(document.mime_type)) {
                        c = tq5.c(document);
                        if (d != null) {
                            d.d = 512;
                            d.e = 512;
                        }
                        str2 = "160_160_g";
                    } else {
                        if (d != null && z77.W2(document, false)) {
                            d.d = 512;
                            d.e = 512;
                        }
                        c = tq5.c(document);
                        str2 = "160_160";
                    }
                    tq5 tq5Var = c;
                    String str3 = str2;
                    wf0Var.setLayerNum(7);
                    wf0Var.setRoundRadius(pm.M(4.0f));
                    wf0Var.k(tq5Var, str3, tq5.d(y, document), "140_140", d, document);
                    if (z77.P4(document)) {
                        Integer num2 = sq8Var.o2;
                        if (num2 != null) {
                            themedColor = num2.intValue();
                        } else {
                            themedColor = wu1Var.getThemedColor(ave.p6);
                        }
                        wf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                        sq8Var.w2 = z77.o1(document);
                    } else {
                        sq8Var.w2 = z77.o1(document);
                    }
                    sq8Var.v2 = wf0Var;
                    sq8Var.y2 = true;
                }
            }
            wu1Var.showDialog(sq8Var);
            return;
        }
        j4h.u(wu1Var.getParentActivity(), "https://" + wu1Var.getMessagesController().S2 + "/nft/" + str);
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return !this.a.s.containsKey(z77Var);
    }

    @Override
    public final void S(z77 z77Var) {
        this.a.s.put(z77Var, Boolean.TRUE);
    }

    @Override
    public final String S0(hc2 hc2Var) {
        wu1 wu1Var;
        int i;
        if (hc2Var.getMessageObject() != null && (i = (wu1Var = this.a).Gc) != 0 && i == hc2Var.getMessageObject().j1() && wu1Var.Hc == 3) {
            return wu1Var.Jc;
        }
        return null;
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        wu1 wu1Var = this.a;
        wu1Var.getSendMessagesHelper().m0(true, hc2Var.getMessageObject(), keyboardInlineButton, null, null, wu1Var);
    }

    @Override
    public final boolean U(defpackage.hc2 r42, defpackage.toc r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.U(hc2, toc):boolean");
    }

    @Override
    public final void U0(hc2 hc2Var) {
        if (hc2Var.getMessageObject().M3()) {
            W0();
            return;
        }
        wu1 wu1Var = this.a;
        if (!wu1Var.E3 && wu1Var.E0 != null && wu1Var.getParentActivity() != null && wu1Var.fragmentView != null) {
            if (wu1Var.N2 == null) {
                int indexOfChild = wu1Var.q1.indexOfChild(wu1Var.Y);
                if (indexOfChild != -1) {
                    wj5 D4 = wu1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    wu1Var.N2 = D4;
                    D4.v(rf6.M0(2131748971, null));
                } else {
                    return;
                }
            }
            z77 messageObject = hc2Var.getMessageObject();
            if (messageObject != null) {
                s8d currentUser = hc2Var.getCurrentUser();
                float compactForwardHintTop = hc2Var.getCompactForwardHintTop();
                if (Float.isNaN(compactForwardHintTop)) {
                    if (currentUser != null && currentUser.id == 0) {
                        compactForwardHintTop = (hc2Var.getMeasuredHeight() - Math.max(0, hc2Var.getBottom() - ((View) hc2Var.getParent()).getMeasuredHeight())) - pm.M(50.0f);
                    } else {
                        compactForwardHintTop = pm.M(22.0f);
                        if (!messageObject.c4() && hc2Var.R9 && hc2Var.C9 != null) {
                            compactForwardHintTop += pm.M(20.0f);
                        }
                    }
                }
                if (wu1Var.F7(hc2Var, compactForwardHintTop) > pm.M(80.0f)) {
                    wu1Var.N2.z(wu1Var.E7(hc2Var, hc2Var.getForwardNameCenterX()), wu1Var.F7(hc2Var, compactForwardHintTop) - pm.M(4.0f), true);
                }
            }
        }
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        z77 messageObject;
        if (hc2Var == null) {
            messageObject = null;
        } else {
            messageObject = hc2Var.getMessageObject();
        }
        if (messageObject != null && messageObject.k != null) {
            wu1 wu1Var = this.a;
            if (wu1Var.k4 != 1 && !wu1Var.i8() && !messageObject.k.noforwards && messageObject.D != 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W(int i) {
        CharSequence S2;
        int i2;
        SpannableStringBuilder X2;
        int i3;
        wu1 wu1Var = this.a;
        try {
            if (i == 0) {
                wu1Var.A5();
                rs1 rs1Var = wu1Var.S3;
                if (rs1Var != null) {
                    rs1Var.l(0L, 84, null, new xt1(this, (byte) 0));
                    wu1Var.S3.performHapticFeedback(3, 2);
                }
            } else if (i == 1) {
                String x = rf6.x(wu1Var.getMessagesController().N3, true);
                if (wu1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) wu1Var).currentAccount;
                    X2 = pm.X2(rf6.G(k9f.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) wu1Var).currentAccount;
                    X2 = pm.X2(rf6.G(k9f.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                j41.b0(wu1Var).G(2131624312, 6, X2).k(true);
                wu1Var.fragmentView.performHapticFeedback(3, 2);
            } else if (i == 2 || i == 3) {
                String x2 = rf6.x(wu1Var.getMessagesController().N3, true);
                j41 b0 = j41.b0(wu1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) pm.X2(rf6.G(wu1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ");
                if (i == 2) {
                    S2 = pm.S2(rf6.M0(2131743381, null), -1, 0, new xt1(this, (byte) 1), null);
                } else if (wu1Var.getMessagesController().N3 <= 0) {
                    S2 = "";
                } else {
                    S2 = pm.S2(rf6.a0(null, null, 2131743380, x2), -1, 0, new xt1(this, (byte) 2), null);
                }
                SpannableStringBuilder append2 = append.append(S2);
                b0.getClass();
                j31 j31Var = new j31(b0.X(), b0.c);
                j31Var.g(2131624312, 36, 36, new String[0]);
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
                j31Var.b.setText(append2);
                j31Var.b.setSingleLine(false);
                j31Var.b.setMaxLines(6);
                b0.b(j31Var, 7000).k(true);
                dy0.APP_ERROR.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void W0() {
        wu1 wu1Var = this.a;
        wu1Var.o6();
        UndoView undoView = wu1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, wu1Var.q6, null);
    }

    @Override
    public final boolean X() {
        if (this.a.k4 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void X0(hc2 hc2Var) {
        wu1 wu1Var = this.a;
        if (!wu1Var.getMessagesController().l5()) {
            bf bfVar = new bf(3, null, wu1Var.getParentActivity());
            bfVar.r(200L);
            wu1Var.getMessagesController().T0(new se7(this, bfVar, hc2Var, (byte) 13));
            return;
        }
        if (hc2Var.getMessageObject() != null) {
            hc2Var.getMessageObject().u2 = Boolean.FALSE;
        }
        hc2Var.e4();
    }

    @Override
    public final void X1(hc2 hc2Var, float f, float f2) {
        z77 messageObject = hc2Var.getMessageObject();
        int i = messageObject.D;
        wu1 wu1Var = this.a;
        if (i == 16) {
            gac gacVar = messageObject.k.action;
            int i2 = 0;
            if (gacVar instanceof gbc) {
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(wu1Var.a()));
                ArrayList<bnc> arrayList = ((gbc) gacVar).other_participants;
                int size = arrayList.size();
                while (i2 < size) {
                    bnc bncVar = arrayList.get(i2);
                    i2++;
                    hashSet.add(Long.valueOf(nth.n(bncVar)));
                }
                ?? tLObject = new TLObject();
                tLObject.msg_id = messageObject.j1();
                bf bfVar = new bf(3, null, wu1Var.getParentActivity());
                ?? tLMethod = new TLMethod();
                tLMethod.call = tLObject;
                tLMethod.limit = wu1Var.getMessagesController().r4.O3.f();
                bfVar.setOnCancelListener(new mu0(this, wu1Var.getConnectionsManager().sendRequest(tLMethod, new zo0(this, bfVar, hashSet, (Object) tLObject, messageObject, (byte) 5)), (byte) 2));
                bfVar.r(600L);
                return;
            }
            s8d s8dVar = wu1Var.f;
            if (s8dVar != null) {
                boolean X4 = messageObject.X4();
                t8d t8dVar = wu1Var.z8;
                if (t8dVar != null && t8dVar.video_calls_available) {
                    i2 = 1;
                }
                pei.m(s8dVar, X4, i2, wu1Var.getParentActivity(), wu1Var.getMessagesController().c2(wu1Var.f.id), wu1Var.getAccountInstance());
                return;
            }
            return;
        }
        wu1Var.f6(hc2Var, true, false, f, f2, messageObject.W3(), false, false);
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        wu1 wu1Var;
        int i;
        if (hc2Var.getMessageObject() != null && (i = (wu1Var = this.a).Gc) != 0 && i == hc2Var.getMessageObject().j1() && wu1Var.Hc == 1) {
            return wu1Var.Ic;
        }
        return null;
    }

    @Override
    public final void Y0(hc2 hc2Var) {
        z77 z77Var;
        long j;
        int i;
        ArrayList arrayList;
        bf2 bf2Var;
        u77 u77Var;
        int i2;
        wu1 wu1Var = this.a;
        e77 e77Var = wu1Var.Ga;
        if (e77Var != null) {
            HashMap hashMap = (HashMap) e77Var.d;
            i69 i69Var = (i69) hashMap.get(e77.c(hc2Var));
            c41 c41Var = null;
            if (i69Var != null) {
                z77Var = i69Var.I;
            } else {
                z77Var = null;
            }
            i69 i69Var2 = (i69) ((HashMap) wu1Var.Ga.d).get(e77.c(hc2Var));
            if (i69Var2 != null && (i2 = i69Var2.V) != -1) {
                j = i69Var2.x[i2].d;
            } else {
                j = 0;
            }
            if (z77Var != null && j != 0) {
                Activity parentActivity = wu1Var.getParentActivity();
                i = ((e) wu1Var).currentAccount;
                boolean z = false;
                if (!sk.h(parentActivity, i, j, false)) {
                    if (z77Var.h1() != 0 && (u77Var = (u77) wu1Var.U6.f(z77Var.h1())) != null) {
                        arrayList = u77Var.d;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList == null) {
                        arrayList = zo6.t(z77Var);
                    }
                    if (j == zhf.h(zhf.w0).n) {
                        z = true;
                    }
                    long j2 = j;
                    bf2 bf2Var2 = new bf2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        bf2Var2.run();
                        bf2Var = null;
                    } else {
                        bf2Var = bf2Var2;
                    }
                    c41Var = j41.v(wu1Var.getParentActivity(), wu1Var, null, 1, j2, 1, wu1Var.getThemedColor(ave.oj), wu1Var.getThemedColor(ave.qj), 5000, false, bf2Var);
                    c41Var.k = true;
                    c41Var.k(c41Var.e instanceof n31);
                }
            }
            i69 i69Var3 = (i69) hashMap.get(e77.c(hc2Var));
            if (i69Var3 != null) {
                if (c41Var == null) {
                    i69Var3.V = -1;
                    i69Var3.d();
                    return;
                }
                h31 h31Var = c41Var.e;
                if (!(h31Var instanceof j31)) {
                    i69Var3.d();
                    return;
                }
                j31 j31Var = (j31) h31Var;
                i69Var3.a0 = j31Var;
                j31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = i69Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(i69Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override
    public final void Z0(defpackage.hc2 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.Z0(hc2):void");
    }

    @Override
    public final void Z1() {
        this.a.Y7();
    }

    public final void a(iqb iqbVar) {
        SpannableStringBuilder spannableStringBuilder;
        wu1 wu1Var = this.a;
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null) {
            CharSequence fieldText = xr1Var.getFieldText();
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
            String K = gd2.K(false, iqbVar);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                wu1Var.e0.setFieldText(spannableStringBuilder);
                pm.i3(new xt1(this, (byte) 8), 200L);
            }
        }
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject != null) {
            int a = w6i.a(messageObject);
            boolean a2 = o3h.a(a, 7);
            wu1 wu1Var = this.a;
            if (a2) {
                j41.b0(wu1Var).Q(2131624007, 36, w6i.b(a, messageObject)).j();
            } else if (i < 0 && !arrayList.isEmpty()) {
                wu1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                hc2Var.Y(true);
            } else if (wu1Var.getParentActivity() != null) {
                if (wu1Var.G2 == null) {
                    int indexOfChild = wu1Var.q1.indexOfChild(wu1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    wj5 D4 = wu1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    wu1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<fc2> pollButtons = hc2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        fc2 fc2Var = pollButtons.get(i4);
                        float y = ((hc2Var.getY() + fc2Var.b) - pm.M(4.0f)) - wu1Var.Y9;
                        wu1Var.J2 = pm.M(13.3f) + fc2Var.a;
                        int h = vp1.h(6.0f, fc2Var.b, i3);
                        wu1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = wu1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        wu1Var.E0.C0(0, (int) f, null);
                        wu1Var.I2 = hc2Var;
                        return;
                    }
                }
                wu1Var.Hc(hc2Var, i, i2, i3);
            }
        }
    }

    @Override
    public final void a2(hc2 hc2Var) {
        wu1 wu1Var = this.a;
        wu1Var.gb.k(hc2Var, wu1Var, true);
        wu1Var.E0.P0(false);
    }

    public final void b(s8d s8dVar) {
        SpannableStringBuilder spannableStringBuilder;
        wu1 wu1Var = this.a;
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null) {
            CharSequence fieldText = xr1Var.getFieldText();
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
            String p = iif.p(s8dVar);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(of4.r(iif.k(s8dVar, false), " "));
                spannableString.setSpan(new hff(String.valueOf(s8dVar.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            wu1Var.e0.setFieldText(spannableStringBuilder);
            pm.i3(new xt1(this, (byte) 7), 200L);
        }
    }

    @Override
    public final boolean b0() {
        boolean z;
        wu1 wu1Var = this.a;
        if (!wu1Var.m8()) {
            z = ((e) wu1Var).inPreviewMode;
            if (!z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean c() {
        a aVar;
        a aVar2;
        boolean z;
        wu1 wu1Var = this.a;
        aVar = ((e) wu1Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) wu1Var).actionBar;
            if (!aVar2.D() && !wu1Var.m8()) {
                z = ((e) wu1Var).inPreviewMode;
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
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
        a aVar;
        z77 messageObject;
        if (iqbVar == null) {
            return;
        }
        wu1 wu1Var = this.a;
        aVar = ((e) wu1Var).actionBar;
        if (!aVar.D() && !wu1Var.m8()) {
            if (!z && iqbVar.signature_profiles && (messageObject = hc2Var.getMessageObject()) != null && z77.E0(messageObject.k) != 1271266957) {
                wu1Var.Pa(nth.n(messageObject.k.from_id));
                return;
            } else {
                g(hc2Var, iqbVar, i, z);
                return;
            }
        }
        wu1Var.cb(hc2Var, f, f2, true);
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
        e(hc2Var, z, true, z2);
    }

    public final void d(hc2 hc2Var, TLObject tLObject) {
        iqb iqbVar;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        wue wueVar;
        s8d currentUser = hc2Var.getCurrentUser();
        wu1 wu1Var = this.a;
        wu1Var.getUserConfig().f();
        if (pm.G1(wu1Var.getParentActivity()) && (iqbVar = wu1Var.e) != null && currentUser != null && !gd2.V(iqbVar)) {
            boolean z4 = true;
            boolean z5 = false;
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                    z = false;
                    z5 = true;
                } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                    if (channelParticipant.promoted_by == wu1Var.getUserConfig().e()) {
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
                    if (channelParticipant2.promoted_by == wu1Var.getUserConfig().e()) {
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
                Activity parentActivity = wu1Var.getParentActivity();
                i = ((e) wu1Var).currentAccount;
                wueVar = ((e) wu1Var).resourceProvider;
                sqe.b(parentActivity, i, -wu1Var.e.id, currentUser, str2, z6, z7, z3, wueVar);
            } else if (tLObject instanceof ksb) {
                if (tLObject instanceof osb) {
                    z = false;
                    z5 = true;
                } else if (tLObject instanceof msb) {
                    if (((msb) tLObject).inviter_id == wu1Var.getUserConfig().e()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                    z4 = false;
                }
                str = ((ksb) tLObject).rank;
            } else if (gd2.T(wu1Var.e)) {
                ?? tLMethod = new TLMethod();
                wu1Var.getMessagesController();
                tLMethod.channel = gg7.k1(wu1Var.e);
                tLMethod.participant = wu1Var.getMessagesController().n1(currentUser.id);
                wu1Var.getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new ye2(this, hc2Var, (byte) 8));
                return;
            } else {
                return;
            }
            z3 = z;
            str2 = str;
            boolean z62 = z4;
            boolean z72 = z5;
            Activity parentActivity2 = wu1Var.getParentActivity();
            i = ((e) wu1Var).currentAccount;
            wueVar = ((e) wu1Var).resourceProvider;
            sqe.b(parentActivity2, i, -wu1Var.e.id, currentUser, str2, z62, z72, z3, wueVar);
        }
    }

    @Override
    public final void d0(z77 z77Var) {
        if (z77.Z4(z77Var.k)) {
            this.a.Pb(z77Var, true);
        }
    }

    @Override
    public final void d1(hc2 hc2Var, float f, float f2) {
        i69 i69Var;
        int i;
        boolean z;
        boolean z2;
        float f3;
        e77 e77Var = this.a.Ga;
        if (e77Var != null && (i69Var = (i69) ((HashMap) e77Var.d).get(e77.c(hc2Var))) != null) {
            f69[] f69VarArr = i69Var.x;
            RectF rectF = i69Var.r;
            if (i69Var.Q) {
                float f4 = (f - rectF.left) + i69Var.Y;
                float f5 = (f2 - rectF.top) + i69Var.Z;
                int floor = (int) Math.floor((f4 - (pm.M(9.0f) - (pm.M(11.0f) / 2.0f))) / pm.M(53.0f));
                if ((-pm.M(37.0f)) < f5 && f5 < rectF.height()) {
                    i = o3i.b(floor, 0, f69VarArr.length - 1);
                } else {
                    i = -1;
                }
                if (i69Var.V != i) {
                    i69Var.a.performHapticFeedback(3, 1);
                    i69Var.V = i;
                    for (int i2 = 0; i2 < f69VarArr.length; i2++) {
                        f69 f69Var = f69VarArr[i2];
                        if (i == i2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f6 = 1.0f;
                        if (f69Var.p != z) {
                            ValueAnimator valueAnimator = f69Var.n;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            f69Var.p = z;
                            float f7 = f69Var.o;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f7, f3);
                            f69Var.n = ofFloat;
                            ofFloat.setDuration(180L);
                            f69Var.n.addUpdateListener(f69Var);
                            f69Var.n.setInterpolator(h69.a);
                            f69Var.n.start();
                        }
                        f69 f69Var2 = f69VarArr[i2];
                        if (i != i2 && i != -1) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (f69Var2.m != z2) {
                            ValueAnimator valueAnimator2 = f69Var2.k;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            f69Var2.m = z2;
                            float f8 = f69Var2.l;
                            if (!z2) {
                                f6 = 0.0f;
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f8, f6);
                            f69Var2.k = ofFloat2;
                            ofFloat2.setDuration(180L);
                            f69Var2.k.addUpdateListener(f69Var2);
                            f69Var2.k.setInterpolator(h69.a);
                            f69Var2.k.start();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final boolean d2(int i) {
        boolean z;
        fo5 fo5Var;
        fo5 fo5Var2;
        if (i != 16 && i != 2131296267 && i != 2131296264) {
            return false;
        }
        wu1 wu1Var = this.a;
        z = ((e) wu1Var).inPreviewMode;
        if (z && wu1Var.sa) {
            fo5Var = ((e) wu1Var).parentLayout;
            if (fo5Var != null) {
                fo5Var2 = ((e) wu1Var).parentLayout;
                ((ActionBarLayout) fo5Var2).p();
            }
            return true;
        }
        return !c();
    }

    public final void e(hc2 hc2Var, boolean z, boolean z2, boolean z3) {
        z77 primaryMessageObject;
        int i;
        int i2;
        mr1 mr1Var;
        if (hc2Var == null || (primaryMessageObject = hc2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        wu1 wu1Var = this.a;
        jr1 jr1Var = wu1Var.E0;
        if (jr1Var != null && (mr1Var = wu1Var.G0) != null && mr1Var.y < 0) {
            for (int childCount = jr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = wu1Var.E0.getChildAt(childCount);
                wu1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && mmh.d(childAt)) {
                    i2 = wu1Var.r7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && hc2Var.getCurrentMessagesGroup() == null) {
            mr1 mr1Var2 = wu1Var.G0;
            if (z3) {
                wu1Var.E0.getClass();
                mr1Var2.h1(RecyclerView.U(hc2Var), hc2Var.getTop() - ((int) wu1Var.Y9), false);
            } else {
                mr1Var2.g1(i, i2);
            }
        }
        wu1Var.g1 = z2;
        wu1Var.ud(primaryMessageObject, false);
        wu1Var.g1 = false;
    }

    @Override
    public final void e0(String str) {
        wu1 wu1Var = this.a;
        as1 as1Var = wu1Var.h1;
        if (as1Var == null || as1Var.getVisibility() != 0) {
            xq1 xq1Var = wu1Var.X;
            if ((xq1Var == null || xq1Var.getVisibility() != 0) && wu1Var.e0 != null && str != null && str.length() > 0) {
                xr1 xr1Var = wu1Var.e0;
                xr1Var.setFieldText("@" + str + " ");
                wu1Var.e0.v1();
            }
        }
    }

    @Override
    public final void e1(hc2 hc2Var) {
        hm8 hm8Var = this.a.Wd;
        if (hm8Var != null && hm8Var.n == hc2Var) {
            hm8Var.x.getClass();
        }
    }

    public final boolean f() {
        wu1 wu1Var = this.a;
        if (!iif.D(wu1Var.f)) {
            iqb iqbVar = wu1Var.e;
            if (iqbVar != null) {
                if (gd2.T(iqbVar) && !wu1Var.e.megagroup) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
        boolean z = hc2Var.getMessageObject().k.media instanceof agc;
        wu1 wu1Var = this.a;
        if (z) {
            long j = -((agc) hc2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (wu1Var.q6 != j) {
                wu1Var.presentFragment(wu1.ra(j));
            } else {
                wu1Var.t1.e(false, false);
            }
        }
        if (hc2Var.getMessageObject().k.media instanceof bgc) {
            wu1Var.presentFragment(ProfileActivity.m3(((bgc) hc2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    public final void g(defpackage.hc2 r29, defpackage.iqb r30, int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.g(hc2, iqb, int, boolean):void");
    }

    @Override
    public final boolean g1(hc2 hc2Var, final p1d p1dVar, final boolean z) {
        bnc bncVar;
        int i;
        bnc bncVar2;
        int i2;
        boolean z3 = z77.z3(hc2Var.getMessageObject().k);
        wu1 wu1Var = this.a;
        if (z3) {
            fac facVar = hc2Var.getMessageObject().k;
            if (facVar != null) {
                bncVar2 = facVar.from_id;
            } else {
                bncVar2 = null;
            }
            long n = nth.n(bncVar2);
            j41 b0 = j41.b0(wu1Var);
            i2 = ((e) wu1Var).currentAccount;
            b0.Q(2131624133, 36, pm.X2(rf6.a0(null, null, 2131743498, nth.k(i2, n)))).k(true);
            return false;
        } else if (!hc2Var.getMessageObject().q()) {
            fac facVar2 = hc2Var.getMessageObject().k;
            if (facVar2 != null) {
                bncVar = facVar2.from_id;
            } else {
                bncVar = null;
            }
            long n2 = nth.n(bncVar);
            j41 b02 = j41.b0(wu1Var);
            i = ((e) wu1Var).currentAccount;
            b02.Q(2131624133, 36, pm.X2(rf6.a0(null, null, 2131743499, nth.k(i, n2)))).k(true);
            return false;
        } else if (!wu1Var.getUserConfig().p()) {
            j41.b0(wu1Var).Q(2131624228, 36, pm.S2(rf6.M0(2131743475, null), -1, 2, new xt1(this, (byte) 4), null)).k(true);
            return false;
        } else {
            final long M = gd2.M(wu1Var.e, wu1Var.y8, true);
            final hba sendMessagesHelper = wu1Var.getSendMessagesHelper();
            final z77 messageObject = hc2Var.getMessageObject();
            sendMessagesHelper.getClass();
            if (messageObject == null) {
                return true;
            }
            final int hash = Objects.hash(Long.valueOf(z77.E0(messageObject.k)), Integer.valueOf(messageObject.j1()), Integer.valueOf(p1dVar.id));
            sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
            ?? tLMethod = new TLMethod();
            tLMethod.completed = new ArrayList<>();
            tLMethod.incompleted = new ArrayList<>();
            tLMethod.msg_id = messageObject.j1();
            tLMethod.peer = sendMessagesHelper.getMessagesController().n1(z77.E0(messageObject.k));
            if (z) {
                tLMethod.completed.add(Integer.valueOf(p1dVar.id));
            } else {
                tLMethod.incompleted.add(Integer.valueOf(p1dVar.id));
            }
            sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject, jxb jxbVar) {
                    hba hbaVar = hba.this;
                    final boolean z2 = z;
                    if (jxbVar == null) {
                        final wi7 messagesStorage = hbaVar.getMessagesStorage();
                        z77 z77Var = messageObject;
                        final long E0 = z77.E0(z77Var.k);
                        final int j1 = z77Var.j1();
                        final int i3 = p1dVar.id;
                        final long e = messagesStorage.getUserConfig().e();
                        final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                        tq3 tq3Var = messagesStorage.a;
                        final long j = M;
                        tq3Var.b(new Runnable() {
                            @Override
                            public final void run() {
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.ai7.run():void");
                            }
                        });
                        hbaVar.getMessagesController().d4((g8d) tLObject, false);
                    }
                    pm.h3(new f84(hbaVar, hash, z2, (byte) 4));
                }
            });
            return true;
        }
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        ym1 ym1Var;
        bf2 bf2Var;
        boolean z;
        wue wueVar;
        long j;
        g2a g2aVar;
        float f;
        int i;
        boolean z2;
        int i2;
        h2a h2aVar;
        int i3;
        float f2;
        wj5 wj5Var;
        int i4;
        qr9 qr9Var;
        tz1 tz1Var;
        boolean z3;
        long j2;
        tz1 tz1Var2;
        ArrayList arrayList = null;
        if (!z77Var.g5() && !z77Var.t4()) {
            if (!z77.f5(z77Var.k) && !z77Var.u4()) {
                if (z77Var.W3()) {
                    MediaController x = MediaController.x();
                    ArrayList G = this.a.H0.G();
                    wu1 wu1Var = this.a;
                    long j3 = wu1Var.i7;
                    boolean z4 = !wu1Var.H0.R;
                    if (wu1Var.B4) {
                        long b = wu1Var.b();
                        z3 = z4;
                        j2 = b;
                    } else {
                        z3 = z4;
                        j2 = 0;
                    }
                    boolean m0 = x.m0(G, z77Var, j3, z3, null, j2);
                    if (m0 && (tz1Var2 = this.a.g4) != null) {
                        tz1Var2.a(z77Var, "open_media", sc4.f(z77Var), null, true);
                    }
                    return m0;
                }
            } else {
                if (hc2Var.T2()) {
                    float voiceHeaderTop = hc2Var.getVoiceHeaderTop() + hc2Var.getY();
                    wu1 wu1Var2 = this.a;
                    if (voiceHeaderTop >= wu1Var2.Y9) {
                        wu1Var2.ga = z77Var.j1();
                        this.a.ha = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(z77Var);
                if (!Q) {
                    this.a.ga = 0;
                }
                MediaController x2 = MediaController.x();
                if (Q) {
                    arrayList = this.a.p6(z77Var, false);
                }
                x2.q0(arrayList, false);
                if (Q && (tz1Var = this.a.g4) != null) {
                    tz1Var.a(z77Var, "open_media", sc4.f(z77Var), null, true);
                }
                return Q;
            }
        } else {
            i2a i2aVar = this.a.Ia;
            if (i2aVar == null || i2aVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService("audio");
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!z77Var.c4()) {
                            j41.b0(this.a).w(2131232827, rf6.M0(2131742922, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ia = new i2a(this.a.getParentActivity());
                i2a i2aVar2 = this.a.Ia;
                if (!z77Var.c4()) {
                    ym1Var = this.a.Pb(z77Var, true);
                } else {
                    ym1Var = null;
                }
                if (!z77Var.c4()) {
                    bf2Var = this.a.Ob(z77Var);
                } else {
                    bf2Var = null;
                }
                Activity activity = i2aVar2.a;
                g2a g2aVar2 = i2aVar2.c;
                i2aVar2.c0 = ym1Var;
                i2aVar2.d0 = bf2Var;
                h2a h2aVar2 = i2aVar2.R;
                if (h2aVar2 != null) {
                    g2aVar2.removeView(h2aVar2);
                    i2aVar2.R = null;
                }
                i2aVar2.S = hc2Var;
                z77 messageObject = hc2Var.getMessageObject();
                i2aVar2.Q = messageObject;
                if (messageObject != null && messageObject.u4()) {
                    z = true;
                } else {
                    z = false;
                }
                i2aVar2.W = z;
                hc2 hc2Var2 = i2aVar2.S;
                if (hc2Var2 != null) {
                    wueVar = hc2Var2.getResourcesProvider();
                } else {
                    wueVar = null;
                }
                i2aVar2.P = wueVar;
                if (i2aVar2.S != null) {
                    i2aVar2.Y = 0.0f;
                    i2aVar2.Z = hc2Var.h;
                    if (hc2Var.getParent() instanceof View) {
                        View view = (View) hc2Var.getParent();
                        i2aVar2.Y = view.getY() + i2aVar2.Y;
                        i2aVar2.Z = view.getY() + i2aVar2.Z;
                    }
                    int width = i2aVar2.S.getWidth();
                    int height = i2aVar2.S.getHeight();
                    if (i2aVar2.W) {
                        height = Math.min(pm.M(360.0f), Math.min(width, pm.q.y));
                    }
                    i2aVar2.O = height - i2aVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / pm.p);
                    j = 0;
                    f = 0.0f;
                    int i5 = height;
                    g2aVar = g2aVar2;
                    h2a h2aVar3 = new h2a(i2aVar2, i2aVar2.getContext(), zhf.w0, i2aVar2.S.getResourcesProvider(), width, i5);
                    i2aVar2.R = h2aVar3;
                    i2aVar2.S.u0(h2aVar3);
                    i2aVar2.R.s0(i2aVar2.S);
                    i2aVar2.R.setDelegate(new bj5((byte) 27));
                    h2a h2aVar4 = i2aVar2.R;
                    z77 z77Var2 = i2aVar2.Q;
                    u77 currentMessagesGroup = i2aVar2.S.getCurrentMessagesGroup();
                    hc2 hc2Var3 = i2aVar2.S;
                    h2aVar4.P3(z77Var2, currentMessagesGroup, hc2Var3.I, hc2Var3.H, false, false);
                    if (!i2aVar2.W) {
                        m60 m60Var = new m60();
                        i2aVar2.a0 = m60Var;
                        h2a h2aVar5 = i2aVar2.R;
                        m60Var.i = h2aVar5;
                        h2aVar5.ud = m60Var;
                        if (h2aVar5.getSeekBarWaveform() != null) {
                            y2a seekBarWaveform = i2aVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = i2aVar2.s;
                            hc2 hc2Var4 = seekBarWaveform.n;
                            if (hc2Var4 != null) {
                                hc2Var4.invalidate();
                            }
                        }
                    }
                    i2aVar2.L = false;
                    g2aVar.addView(i2aVar2.R, new FrameLayout.LayoutParams(i2aVar2.S.getWidth(), i5, 17));
                    i = ceil;
                } else {
                    j = 0;
                    g2aVar = g2aVar2;
                    f = 0.0f;
                    i = 360;
                }
                TextureView textureView = i2aVar2.T;
                if (textureView != null) {
                    g2aVar.removeView(textureView);
                    i2aVar2.T = null;
                }
                if (i2aVar2.W) {
                    i2aVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    i2aVar2.T = textureView2;
                    g2aVar.addView(textureView2, 0, g2i.c(i, i));
                }
                bof bofVar = MediaController.x().m0;
                if (bofVar != null) {
                    bofVar.f0();
                }
                bof bofVar2 = i2aVar2.x;
                if (bofVar2 != null) {
                    bofVar2.f0();
                    i2aVar2.x.l0();
                    i2aVar2.x = null;
                }
                hc2 hc2Var5 = i2aVar2.S;
                if (hc2Var5 != null && hc2Var5.getMessageObject() != null) {
                    le4.I(i2aVar2.S.getMessageObject().K1);
                    File L = le4.L(i2aVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        le4.I(i2aVar2.S.getMessageObject().K1);
                        L = le4.P(i2aVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && i2aVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(i2aVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        i2aVar2.x = new bof();
                        if (i2aVar2.W) {
                            qr9Var = qr9.h(i2aVar2.S.getMessageObject(), L);
                        } else {
                            qr9Var = null;
                        }
                        i2aVar2.X = qr9Var;
                        if (qr9Var != null) {
                            i2aVar2.x.A0(Collections.singletonList(qr9Var));
                        }
                        bof bofVar3 = i2aVar2.x;
                        bofVar3.N = new g88(i2aVar2, (byte) 22);
                        if (i2aVar2.a0 != null) {
                            bofVar3.O = new fx6(i2aVar2, (byte) 27);
                        }
                        if (i2aVar2.W) {
                            bofVar3.z0(i2aVar2.T);
                        }
                        i2aVar2.x.i0(Uri.fromFile(L), "other");
                        i2aVar2.x.g0();
                        cv3 cv3Var = i2aVar2.I;
                        if (cv3Var != null) {
                            cv3Var.s = i2aVar2.x;
                            cv3Var.a();
                        }
                    }
                    wu1 wu1Var3 = this.a;
                    wu1Var3.showDialog(wu1Var3.Ia);
                    return false;
                }
                wj5 wj5Var2 = i2aVar2.y;
                if (wj5Var2 != null) {
                    g2aVar.removeView(wj5Var2);
                    i2aVar2.y = null;
                }
                z77 z77Var3 = i2aVar2.Q;
                if (z77Var3 != null && z77Var3.c4()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z77 z77Var4 = i2aVar2.Q;
                if (z77Var4 != null && z77.E0(z77Var4.k) != zhf.h(i2aVar2.Q.K1).e()) {
                    wj5 wj5Var3 = new wj5(activity, 3);
                    i2aVar2.y = wj5Var3;
                    wj5Var3.r(true);
                    if (z2) {
                        long E0 = z77.E0(i2aVar2.Q.k);
                        int i6 = (E0 > j ? 1 : (E0 == j ? 0 : -1));
                        z77 z77Var5 = i2aVar2.Q;
                        String str = "";
                        if (i6 > 0) {
                            s8d b2 = gg7.w1(z77Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = iif.k(b2, true);
                            }
                        } else {
                            iqb O0 = gg7.w1(z77Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        wj5 wj5Var4 = i2aVar2.y;
                        if (i2aVar2.W) {
                            i4 = 2131743003;
                        } else {
                            i4 = 2131742923;
                        }
                        wj5Var4.v(pm.X2(rf6.a0(null, null, i4, str)));
                    } else {
                        wj5 wj5Var5 = i2aVar2.y;
                        if (i2aVar2.W) {
                            i3 = 2131743004;
                        } else {
                            i3 = 2131742924;
                        }
                        wj5Var5.v(pm.X2(rf6.M0(i3, null)));
                    }
                    i2aVar2.y.s(12.0f);
                    wj5 wj5Var6 = i2aVar2.y;
                    if (!z2 && !i2aVar2.S.I) {
                        f2 = 6.0f;
                    } else {
                        f2 = f;
                    }
                    wj5Var6.setPadding(pm.M(f2), 0, 0, 0);
                    boolean z5 = i2aVar2.W;
                    wj5 wj5Var7 = i2aVar2.y;
                    if (z5) {
                        wj5Var7.q(0.5f, f);
                        wj5Var = i2aVar2.y;
                        wj5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        wj5Var7.q(f, pm.M(34.0f));
                        wj5Var = i2aVar2.y;
                        wj5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    wj5Var.x(14.0f);
                    wj5 wj5Var8 = i2aVar2.y;
                    wj5Var8.h = wj5.a(wj5Var8.getText(), i2aVar2.y.getTextPaint());
                    boolean z6 = i2aVar2.W;
                    wj5 wj5Var9 = i2aVar2.y;
                    hc2 hc2Var6 = i2aVar2.S;
                    if (z6) {
                        g2aVar.addView(wj5Var9, g2i.d((int) ((hc2Var6.getWidth() / pm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((i2aVar2.S.getHeight() + i2aVar2.O) / pm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        g2aVar.addView(wj5Var9, g2i.d((int) ((hc2Var6.getWidth() / pm.p) * 0.6f), 150.0f, 17, ((((i2aVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + i2aVar2.S.getBoundsLeft()) / pm.p) + 1.0f, ((-75.0f) - ((i2aVar2.S.getHeight() / pm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    i2aVar2.y.y();
                }
                TextView textView = i2aVar2.H;
                if (textView != null) {
                    g2aVar.removeView(textView);
                    i2aVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                i2aVar2.H = textView2;
                textView2.setTextColor(-1);
                i2aVar2.H.setTypeface(pm.o());
                boolean o = ave.I.o();
                TextView textView3 = i2aVar2.H;
                if (o) {
                    textView3.setBackground(ave.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(ave.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                i2aVar2.H.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(6.0f));
                u8i.a(i2aVar2.H);
                TextView textView4 = i2aVar2.H;
                if (z2) {
                    i2 = 2131742928;
                } else {
                    i2 = 2131742925;
                }
                textView4.setText(rf6.M0(i2, null));
                i2aVar2.H.setOnClickListener(new d2a(i2aVar2, (byte) 1));
                g2aVar.addView(i2aVar2.H, g2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (h2aVar = i2aVar2.R) != null && h2aVar.getMessageObject() != null && i2aVar2.R.getMessageObject().k != null) {
                    i2aVar2.R.getMessageObject().k.media_unread = false;
                    i2aVar2.R.invalidate();
                }
                wu1 wu1Var32 = this.a;
                wu1Var32.showDialog(wu1Var32.Ia);
                return false;
            }
        }
        return false;
    }

    public final void h(hc2 hc2Var, s8d s8dVar) {
        if (s8dVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", s8dVar.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, hc2Var.getMessageObject(), null)) {
                eVar.presentFragment(new wu1(bundle));
            }
        }
    }

    @Override
    public final boolean h1() {
        wu1 wu1Var = this.a;
        if (wu1Var.q1.getMeasuredWidth() > wu1Var.q1.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final void i0(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        jfc jfcVar = messageObject.k.fwd_from;
        if (jfcVar != null && !TextUtils.isEmpty(jfcVar.psa_type)) {
            String N0 = rf6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
            if (TextUtils.isEmpty(N0)) {
                N0 = rf6.M0(2131746125, null);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
            z77.d(spannableStringBuilder, false);
            u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
            wu1 wu1Var = this.a;
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    } else if ((((r77) arrayList.get(i)).l & 1) != 0) {
                        z77 z77Var = (z77) currentMessagesGroup.d.get(i);
                        if (z77Var != messageObject) {
                            int childCount = wu1Var.E0.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = wu1Var.E0.getChildAt(i2);
                                if (childAt instanceof hc2) {
                                    hc2 hc2Var2 = (hc2) childAt;
                                    if (z77Var.U(hc2Var2.getMessageObject())) {
                                        hc2Var = hc2Var2;
                                    }
                                }
                            }
                            messageObject = z77Var;
                        }
                    } else {
                        i++;
                    }
                }
            }
            wu1Var.Cc(messageObject, spannableStringBuilder, 1);
            hc2Var.d4(1, false, true);
        }
    }

    @Override
    public final boolean i1(z77 z77Var) {
        nt1 nt1Var;
        wu1 wu1Var = this.a;
        if (wu1Var.Pb == 0 || z77Var.j1() != wu1Var.Pb || z77.E0(z77Var.k) != wu1Var.q6 || wu1Var.k4 != 0) {
            if ((z77.E0(z77Var.k) == 1271266957 || ((nt1Var = wu1Var.H0) != null && nt1Var.R)) && wu1Var.k4 != 7) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void i2() {
        wu1 wu1Var = this.a;
        if (wu1Var.getUserConfig().p()) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", wu1Var.q6);
            bundle.putInt("start_from", 10);
            wu1Var.presentFragment(new jq6(bundle, wu1Var.t1.getSharedMediaPreloader()));
            return;
        }
        j41.b0(wu1Var).Q(2131624228, 36, pm.S2(rf6.H(',', "UnlockSimilarChannelsPremium", wu1Var.getMessagesController().r4.j2.f()), -1, 0, new xt1(this, (byte) 3), null)).j();
    }

    public final void j(iqb iqbVar) {
        if (iqbVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", iqbVar.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override
    public final boolean j0(defpackage.hc2 r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.j0(hc2, boolean):boolean");
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        wu1 wu1Var = this.a;
        if (wu1Var.Gc != 0 && hc2Var.getMessageObject() != null && wu1Var.Gc == hc2Var.getMessageObject().j1() && wu1Var.Hc == i) {
            return true;
        }
        return false;
    }

    @Override
    public final bte j2() {
        return this.a.D9;
    }

    public final void k(s8d s8dVar, boolean z) {
        int i;
        int i2;
        int i3;
        if (s8dVar != null) {
            long j = s8dVar.id;
            if (j != 489000) {
                q9d q9dVar = s8dVar.photo;
                int i4 = 0;
                if (q9dVar == null || (q9dVar instanceof s9d)) {
                    z = false;
                }
                wu1 wu1Var = this.a;
                s8d s8dVar2 = wu1Var.f;
                if (s8dVar2 != null && s8dVar2.id == j && wu1Var.k4 == 0 && wu1Var.t1 != null) {
                    i3 = ((e) wu1Var).currentAccount;
                    if (zs0.m0(i3, s8dVar.id) != null) {
                        wu1Var.t1.e(false, false);
                        return;
                    }
                } else if (s8dVar.bot) {
                    i = ((e) wu1Var).currentAccount;
                    zs0 m0 = zs0.m0(i, s8dVar.id);
                    if (m0 != null) {
                        wu1Var.presentFragment(m0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", s8dVar.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                s8d s8dVar3 = wu1Var.f;
                if (s8dVar3 != null && s8dVar3.id == s8dVar.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = wu1Var.getParentActivity();
                i2 = ((e) wu1Var).classGuid;
                pm.l3(parentActivity, i2);
                wu1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        wu1 wu1Var = this.a;
        if (!wu1Var.l8()) {
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) jvd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
            if (wu1Var.getParentActivity() != null) {
                if (wu1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || jvd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                    if (tL_inlineButtonTypeCopy != null) {
                        String str = tL_inlineButtonTypeCopy.copy_text;
                        sy0 sy0Var = new sy0(1, (wue) wu1Var.Na, (Context) wu1Var.getParentActivity(), false);
                        sy0Var.D();
                        sy0Var.R = str;
                        sy0Var.S = false;
                        sy0Var.T = true;
                        CharSequence[] charSequenceArr = {rf6.M0(2131751690, null)};
                        cj cjVar = new cj(wu1Var, str, (byte) 3);
                        sy0Var.O = charSequenceArr;
                        sy0Var.N = cjVar;
                        wu1Var.showDialog(sy0Var);
                    } else if (tL_inlineButtonTypeUrl != null) {
                        wu1Var.za(null, tL_inlineButtonTypeUrl.url, true, hc2Var, hc2Var.getMessageObject());
                        try {
                            hc2Var.performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void k2(hc2 hc2Var) {
        this.a.Wa(hc2Var);
    }

    @Override
    public final void m() {
        org.telegram.messenger.a.t();
        boolean z = n21.a;
        org.telegram.messenger.a.q();
        j4h.u(this.a.getParentActivity(), n21.g);
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
        z77 messageObject;
        uxb V0;
        String str;
        wu1 wu1Var = this.a;
        wj5 wj5Var = wu1Var.T1;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
        if (wu1Var.getParentActivity() != null && (messageObject = hc2Var.getMessageObject()) != null && (V0 = messageObject.V0()) != null && V0.country != null) {
            try {
                str = new Locale("", V0.country).getDisplayCountry(rf6.D0().y);
            } catch (Exception e) {
                qe4.g(e, true);
                str = V0.country;
            }
            wj5 wj5Var2 = new wj5(wu1Var.getParentActivity(), 3);
            wj5Var2.r(true);
            wj5Var2.O = Layout.Alignment.ALIGN_NORMAL;
            wj5Var2.d = -1L;
            wj5Var2.a0 = true;
            wj5Var2.e = true;
            wj5Var2.s(12.0f);
            wu1Var.T1 = wj5Var2;
            wj5Var2.u0 = new xi1(this, wj5Var2, (byte) 23);
            wj5Var2.v(pm.X2(rf6.a0(null, null, 2131750771, str)));
            wu1Var.T1.l(wu1Var.P, null);
            wu1Var.q1.addView(wu1Var.T1, g2i.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
            wu1Var.q1.post(new rq1(this, hc2Var, i2, i, (byte) 2));
        }
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
        e(hc2Var, z, false, false);
    }

    @Override
    public final void n1(w77 w77Var) {
        StaticLayout staticLayout = w77Var.e;
        if (staticLayout != null && staticLayout.getText() != null) {
            String charSequence = w77Var.e.getText().toString();
            SpannableString spannableString = new SpannableString(charSequence);
            spannableString.setSpan(new qk2(w77Var.O, charSequence, false), 0, spannableString.length(), 33);
            pm.g(spannableString);
            j41.b0(this.a).i(rf6.M0(2131751945, null)).j();
        }
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
        this.a.v6(hc2Var, rqcVar, z, f, f2);
    }

    @Override
    public final void q(hc2 hc2Var) {
        wu1 wu1Var = this.a;
        wu1Var.getNotificationCenter().k(ws7.t3, Long.valueOf(wu1Var.q6), hc2Var);
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        z77 messageObject;
        fac facVar;
        trc trcVar;
        if (hc2Var != null && wjcVar != null) {
            wu1 wu1Var = this.a;
            if (wu1Var.getParentActivity() != null && (messageObject = hc2Var.getMessageObject()) != null && (facVar = messageObject.k) != null && messageObject.z2 != null && (trcVar = facVar.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    bo9 bo9Var = (bo9) arrayList2.get(i);
                    if (bo9Var instanceof oo9) {
                        arrayList.add(((oo9) bo9Var).w0);
                    } else if (bo9Var instanceof ap9) {
                        arrayList.add(((ap9) bo9Var).w0);
                    } else if (bo9Var instanceof go9) {
                        ArrayList arrayList3 = ((go9) bo9Var).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((vn9) obj).b);
                        }
                    } else if (bo9Var instanceof so9) {
                        ArrayList arrayList4 = ((so9) bo9Var).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((vn9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(wjcVar);
                if (indexOf >= 0) {
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.U1(null, wu1Var, null);
                    return q0.n1(null, null, null, null, null, null, null, indexOf, new vt1(wu1Var, arrayList), null, 0L, 0L, 0L, true, new ut1(trcVar, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
        tcd tcdVar;
        int i2;
        int i3;
        mfc mfcVar;
        zcd zcdVar;
        e0d e0dVar;
        fac facVar;
        mfc mfcVar2;
        s8d s8dVar;
        String M0;
        int i4;
        s8d s8dVar2;
        int i5;
        tcd tcdVar2;
        agc agcVar;
        final boolean z;
        z77 messageObject = hc2Var.getMessageObject();
        boolean z2 = false;
        eu1 eu1Var = null;
        eu1 eu1Var2 = null;
        File file = null;
        eu1 eu1Var3 = null;
        eu1 eu1Var4 = null;
        if (i == 19) {
            t11 t11Var = this.a.Kc;
            if (t11Var != null) {
                t11Var.a(true);
            }
            wu1 wu1Var = this.a;
            if (hc2Var.getMessageObject() != null) {
                eu1Var2 = new eu1(this, hc2Var, (byte) 2);
            }
            wu1Var.Kc = eu1Var2;
            wu1 wu1Var2 = this.a;
            final t11 t11Var2 = wu1Var2.Kc;
            final Activity parentActivity = wu1Var2.getParentActivity();
            final wue resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            t11Var2.d();
            t11Var2.b = new no0(atomicBoolean, (byte) 0);
            mfc mfcVar3 = messageObject.k.media;
            if (mfcVar3 instanceof bgc) {
                bgc bgcVar = (bgc) mfcVar3;
                agcVar = new agc();
                agcVar.prize_description = bgcVar.prize_description;
                agcVar.months = bgcVar.months;
                agcVar.quantity = bgcVar.winners_count + bgcVar.unclaimed_count;
                agcVar.only_new_subscribers = bgcVar.only_new_subscribers;
                agcVar.until_date = bgcVar.until_date;
                agcVar.stars = bgcVar.stars;
                agcVar.flags = bgcVar.flags;
            } else {
                agcVar = (agc) mfcVar3;
            }
            final agc agcVar2 = agcVar;
            final String b = x3h.b(messageObject);
            iqb O0 = gg7.w1(zhf.w0).O0(Long.valueOf(-messageObject.d1()));
            if (O0 != null && gd2.V(O0)) {
                z = true;
            } else {
                z = false;
            }
            final long j = messageObject.k.date * 1000;
            fp0.e(messageObject, new yjf(atomicBoolean, t11Var2, z, b, j, agcVar2, parentActivity, resourceProvider) {
                public final AtomicBoolean a;
                public final t11 b;
                public final boolean c;
                public final String d;
                public final agc e;
                public final Activity f;
                public final wue g;

                {
                    this.e = agcVar2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override
                public final void a(Object obj) {
                    eqd eqdVar = (eqd) obj;
                    if (!this.a.get()) {
                        this.b.b();
                        boolean z3 = eqdVar instanceof fqd;
                        boolean z4 = this.c;
                        String str = this.d;
                        agc agcVar3 = this.e;
                        Activity activity = this.f;
                        wue wueVar = this.g;
                        if (z3) {
                            x3h.d(z4, str, (fqd) eqdVar, agcVar3, activity, wueVar);
                        } else if (eqdVar instanceof gqd) {
                            x3h.e(z4, str, (gqd) eqdVar, agcVar3, activity, wueVar);
                        }
                    }
                }
            }, new ho0(atomicBoolean, t11Var2, (byte) 0));
        } else if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z3 = n21.a;
            org.telegram.messenger.a.q();
            j4h.u(this.a.getParentActivity(), n21.g);
        } else if (i == 84) {
            this.a.Va(hc2Var);
        } else if (i == 80) {
            wu1 wu1Var3 = this.a;
            eo eoVar = do8.K1;
            if (wu1Var3.getParentActivity() != null) {
                wu1Var3.showDialog(new do8(wu1Var3.getContext(), wu1Var3.getCurrentAccount(), messageObject, wu1Var3.getResourceProvider()));
            }
        } else if (i == 0) {
            mfc mfcVar4 = messageObject.k.media;
            if (mfcVar4 != null && (tcdVar2 = mfcVar4.webpage) != null && tcdVar2.cached_page != null) {
                tz1 tz1Var = this.a.g4;
                if (tz1Var != null) {
                    String str = tcdVar2.url;
                    bd4 bd4Var = tz1Var.n;
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (str == null || !str.equals(bd4Var.a) || uptimeMillis - bd4Var.b >= 1000) {
                        bd4Var.a = str;
                        bd4Var.b = uptimeMillis;
                        tz1Var.a(messageObject, "open_iv", null, null, false);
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
                s8dVar2 = gg7.w1(i5).b2(Long.valueOf(j2));
            } else {
                s8dVar2 = null;
            }
            wu1 wu1Var4 = this.a;
            mfc mfcVar5 = messageObject.k.media;
            String str2 = mfcVar5.phone_number;
            String str3 = mfcVar5.vcard;
            String str4 = mfcVar5.first_name;
            String str5 = mfcVar5.last_name;
            if (s8dVar2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", s8dVar2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                wu1Var4.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File j1 = pm.j1();
                    j1.mkdirs();
                    file = new File(j1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                wu1Var4.showDialog(new vc8(wu1Var4, null, s8dVar2, null, file, oc8.i(str2, false), str4, str5, wu1Var4.Na));
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } else if (i == 30) {
            this.a.presentFragment(new wu1(dd8.i(messageObject.k.media.user_id, "user_id")));
        } else if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                s8dVar = gg7.w1(i4).b2(Long.valueOf(j3));
            } else {
                s8dVar = null;
            }
            if (s8dVar != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    M0 = messageObject.a2.toString();
                } else if (!TextUtils.isEmpty(s8dVar.phone)) {
                    M0 = loa.m(new StringBuilder("+"), s8dVar.phone, oc8.g());
                } else {
                    String str6 = z77.s1(messageObject.k).phone_number;
                    if (!TextUtils.isEmpty(str6)) {
                        M0 = oc8.g().f(str6);
                    } else {
                        M0 = rf6.M0(2131747364, null);
                    }
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", s8dVar.id);
                bundle2.putString("phone", M0);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new nu2(bundle2));
            }
        } else if (i != 23 && i != 24) {
            if (messageObject.E4()) {
                this.a.ja(messageObject, false, false);
                if (messageObject.T0 != null) {
                    t11 t11Var3 = this.a.Kc;
                    if (t11Var3 != null) {
                        t11Var3.a(true);
                    }
                    wu1 wu1Var5 = this.a;
                    if (hc2Var.getMessageObject() != null) {
                        eu1Var3 = new eu1(this, hc2Var, (byte) 4);
                    }
                    wu1Var5.Kc = eu1Var3;
                    Activity parentActivity2 = this.a.getParentActivity();
                    Uri parse = Uri.parse(messageObject.T0);
                    wu1 wu1Var6 = this.a;
                    j4h.t(parentActivity2, parse, true, false, false, wu1Var6.Kc, null, false, wu1Var6.getMessagesController().r4.S2.f, false, false);
                    return;
                }
                return;
            }
            tcd e2 = messageObject.e2();
            if (e2 == null && (facVar = messageObject.k) != null && (mfcVar2 = facVar.media) != null) {
                e2 = mfcVar2.webpage;
            }
            tcd tcdVar3 = e2;
            if (tcdVar3 != null) {
                if (tcdVar3.attributes != null) {
                    for (int i6 = 0; i6 < tcdVar3.attributes.size(); i6++) {
                        if ((tcdVar3.attributes.get(i6) instanceof zcd) && (e0dVar = (zcdVar = (zcd) tcdVar3.attributes.get(i6)).storyItem) != null) {
                            e0dVar.dialogId = nth.n(zcdVar.peer);
                            zcdVar.storyItem.messageId = messageObject.j1();
                            zcdVar.storyItem.messageType = 1;
                            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), zcdVar.storyItem, b9b.a(this.a.E0));
                            return;
                        }
                    }
                }
                if (!this.a.Ea(tcdVar3.url, hc2Var, null, messageObject.j1(), 2)) {
                    t11 t11Var4 = this.a.Kc;
                    if (t11Var4 != null) {
                        t11Var4.a(true);
                    }
                    wu1 wu1Var7 = this.a;
                    if (hc2Var.getMessageObject() != null) {
                        eu1Var4 = new eu1(this, hc2Var, (byte) 5);
                    }
                    wu1Var7.Kc = eu1Var4;
                    j4h.t(this.a.getParentActivity(), Uri.parse(tcdVar3.url), true, true, false, this.a.Kc, null, false, true, false, false);
                }
            }
        } else {
            if (i == 24) {
                z2 = true;
            }
            fac facVar2 = messageObject.k;
            if (facVar2 != null && (mfcVar = facVar2.media) != null) {
                tcdVar = mfcVar.webpage;
            } else {
                tcdVar = null;
            }
            if (tcdVar != null && tcdVar.url != null) {
                Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(tcdVar.url);
                t11 t11Var5 = this.a.Kc;
                if (t11Var5 != null) {
                    t11Var5.a(true);
                }
                wu1 wu1Var8 = this.a;
                if (hc2Var.getMessageObject() != null) {
                    eu1Var = new eu1(this, hc2Var, (byte) 3);
                }
                wu1Var8.Kc = eu1Var;
                if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                    String group = matcher.group(1);
                    i2 = ((e) this.a).currentAccount;
                    if (cw6.e0(i2).r0(group) == null) {
                        this.a.Kc.d();
                        ?? tLMethod = new TLMethod();
                        ?? tLObject = new TLObject();
                        tLObject.short_name = group;
                        tLMethod.stickerset = tLObject;
                        i3 = ((e) this.a).currentAccount;
                        this.a.Kc.b = new ze(this, ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new x91(this, z2, (byte) 1)), (byte) 22);
                        return;
                    }
                }
                j4h.t(this.a.getParentActivity(), Uri.parse(tcdVar.url), true, true, false, this.a.Kc, null, false, true, false, false);
            }
        }
    }

    @Override
    public final void r0(defpackage.hc2 r26, float r27, float r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.r0(hc2, float, float, boolean):void");
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
        e(hc2Var, z, false, z2);
    }

    @Override
    public final void s() {
        this.a.Vc();
    }

    @Override
    public final void s0() {
        hc2 hc2Var;
        z77 messageObject;
        tn l;
        wu1 wu1Var = this.a;
        if (!wu1Var.E3 && !oia.u0 && wu1Var.E0 != null && wu1Var.getParentActivity() != null && wu1Var.fragmentView != null) {
            wj5 wj5Var = wu1Var.M2;
            if (wj5Var != null) {
                if (wj5Var.c0) {
                    return;
                }
            } else {
                int indexOfChild = wu1Var.q1.indexOfChild(wu1Var.Y);
                if (indexOfChild != -1) {
                    wj5 D4 = wu1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    wu1Var.M2 = D4;
                    D4.d = 10000L;
                    D4.n(wu1Var.getParentActivity().getResources().getDrawable(2131232827).mutate());
                    wu1Var.M2.v(rf6.M0(2131753716, null));
                } else {
                    return;
                }
            }
            int childCount = wu1Var.E0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = wu1Var.E0.getChildAt(i);
                if ((childAt instanceof hc2) && (messageObject = (hc2Var = (hc2) childAt).getMessageObject()) != null && z77.Z4(messageObject.k) && (l = hc2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !wu1Var.M2.c0) {
                    ImageReceiver photoImage = hc2Var.getPhotoImage();
                    float F7 = wu1Var.F7(hc2Var, photoImage.P0);
                    float f = photoImage.R0;
                    View view = (View) hc2Var.getParent();
                    float F72 = wu1Var.F7(hc2Var, -hc2Var.getTop());
                    if (F7 <= pm.M(80.0f)) {
                        continue;
                    } else if ((F7 + f) - F72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                        wu1Var.pc = hc2Var;
                        wj5 wj5Var2 = wu1Var.M2;
                        wj5Var2.u0 = new zn1(wu1Var, (byte) 11);
                        wj5Var2.z(wu1Var.E7(hc2Var, hc2Var.getNoSoundIconCenterX()), F7, true);
                        oia.E(true);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        Uri parse;
        boolean z2;
        eu1 eu1Var;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        if (!z && j4h.j(str, false, false)) {
            z2 = true;
        } else {
            z2 = z;
        }
        wu1 wu1Var = this.a;
        tz1 tz1Var = wu1Var.g4;
        if (tz1Var != null) {
            tz1Var.b(hc2Var.getMessageObject(), str);
        }
        t11 t11Var = wu1Var.Kc;
        if (t11Var != null) {
            t11Var.a(true);
        }
        if (hc2Var.getMessageObject() == null) {
            eu1Var = null;
        } else {
            eu1Var = new eu1(this, hc2Var, (byte) 6);
        }
        wu1Var.Kc = eu1Var;
        if (!z2 && !j4h.g(parse, false, null)) {
            sk.o0(wu1Var, str, true, true, true, !z2, wu1Var.Kc, tcdVar, wu1Var.Na);
        } else {
            j4h.t(wu1Var.getParentActivity(), parse, true, true, false, wu1Var.Kc, null, false, true, false, false);
        }
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
        uq1 uq1Var;
        int i;
        uh7 uh7Var;
        z77 messageObject = hc2Var.getMessageObject();
        if (gfcVar instanceof ifc) {
            wu1 wu1Var = this.a;
            t11 t11Var = wu1Var.Kc;
            if (t11Var != null) {
                t11Var.a(true);
                wu1Var.Kc = null;
            }
            if (hc2Var.getMessageObject() == null) {
                wu1Var.Kc = null;
                uq1Var = null;
            } else {
                uq1Var = new uq1(wu1Var, hc2Var.getMessageObject().j1(), hc2Var, (byte) 1);
                wu1Var.Kc = uq1Var;
            }
            i = ((e) this.a).currentAccount;
            l0b v = l0b.v(i, false);
            Objects.requireNonNull(uq1Var);
            ro1 ro1Var = new ro1(uq1Var, (byte) 11);
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = org.telegram.messenger.a.b;
            }
            wue F = l0b.F();
            if (messageObject != null && context != null) {
                long E0 = z77.E0(messageObject.k);
                int j1 = messageObject.j1();
                ?? tLObject = new TLObject();
                tLObject.peer = gg7.w1(v.a).n1(E0);
                tLObject.msg_id = j1;
                ?? tLMethod = new TLMethod();
                JSONObject u = cy0.u(F, false);
                if (u != null) {
                    ?? tLObject2 = new TLObject();
                    tLMethod.theme_params = tLObject2;
                    tLObject2.data = u.toString();
                }
                tLMethod.invoice = tLObject;
                uh7Var = new uh7(v, ConnectionsManager.getInstance(v.a).sendRequest(tLMethod, new gv0(v, messageObject, (Object) tLObject, ro1Var, (byte) 23)), (byte) 24);
            } else {
                uh7Var = null;
            }
            if (uh7Var != null) {
                uq1Var.b = uh7Var;
                uq1Var.d();
                return;
            }
            return;
        }
        fac facVar = messageObject.k;
        mfc mfcVar = facVar.media;
        if (mfcVar instanceof egc) {
            egc egcVar = (egc) mfcVar;
            ArrayList arrayList = new ArrayList();
            int i2 = -1;
            for (int i3 = 0; i3 < egcVar.extended_media.size(); i3++) {
                gfc gfcVar2 = egcVar.extended_media.get(i3);
                if (gfcVar2 instanceof hfc) {
                    hfc hfcVar = (hfc) gfcVar2;
                    if (hfcVar == gfcVar) {
                        i2 = arrayList.size();
                    }
                    thc V5 = wu1.V5(facVar);
                    if (!TextUtils.isEmpty(hfcVar.attachPath)) {
                        V5.attachPath = hfcVar.attachPath;
                    } else if (egcVar.extended_media.size() == 1) {
                        V5.attachPath = facVar.attachPath;
                    }
                    V5.media = hfcVar.media;
                    V5.noforwards = true;
                    arrayList.add(new z77(messageObject.K1, V5, false, true));
                }
            }
            if (i2 > -1 && !arrayList.isEmpty()) {
                PhotoViewer q0 = PhotoViewer.q0();
                wu1 wu1Var2 = this.a;
                q0.U1(null, wu1Var2, wu1Var2.Na);
                PhotoViewer.q0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.qb);
            }
        }
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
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
        ud0 ud0Var;
        int i9;
        int i10;
        zd0 zd0Var;
        as1 as1Var;
        xq1 xq1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(gd2.K(false, iqbVar));
        wu1 wu1Var = this.a;
        if (!isEmpty && wu1Var.e != null && (((as1Var = wu1Var.h1) == null || as1Var.getVisibility() != 0) && ((xq1Var = wu1Var.X) == null || xq1Var.getVisibility() != 0))) {
            i = 1;
        } else {
            i = 0;
        }
        iqb iqbVar2 = wu1Var.e;
        if (iqbVar2 != null && ((wu1Var.w4 == 0 || wu1Var.B4) && (!gd2.T(iqbVar2) || wu1Var.e.megagroup))) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        iqb iqbVar3 = wu1Var.e;
        if (iqbVar3 != null && iqbVar3.id == iqbVar.id && !wu1Var.u8()) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        zd0[] zd0VarArr = new zd0[i3 + 1 + i + i2];
        zd0VarArr[0] = zd0.d;
        if (i3 != 0) {
            if (iqbVar.broadcast) {
                zd0Var = zd0.e;
            } else {
                zd0Var = zd0.f;
            }
            zd0VarArr[1] = zd0Var;
            i4 = 2;
        } else {
            i4 = 1;
        }
        if (i != 0) {
            zd0VarArr[i4] = zd0.n;
            i4++;
        }
        if (i2 != 0) {
            zd0VarArr[i4] = zd0.r;
        }
        lqb P0 = wu1Var.getMessagesController().P0(iqbVar.id);
        if (P0 == null) {
            i5 = ((e) wu1Var).classGuid;
            tq5 m = tq5.m(zhf.w0, 0, iqbVar);
            tq5 m2 = tq5.m(zhf.w0, 1, iqbVar);
            if (m2 != null && (m2.k instanceof TLRPC.TL_photoStrippedSize)) {
                str = "b";
            } else {
                str = null;
            }
            wsb wsbVar = iqbVar.photo;
            if (wsbVar != null) {
                bitmapDrawable = wsbVar.strippedBitmap;
            } else {
                bitmapDrawable = null;
            }
            i6 = i3;
            i7 = i;
            i8 = i2;
            str2 = null;
            ud0Var = new ud0(m, m2, null, str, null, null, bitmapDrawable, iqbVar, zd0VarArr, new td0(iqbVar, i5, ws7.V, (byte) 0));
        } else {
            ud0Var = ud0.a(iqbVar, P0, zd0VarArr);
            i7 = i;
            i8 = i2;
            i6 = i3;
            str2 = null;
        }
        if (gk4.j(ud0Var)) {
            gk4.u().X((ViewGroup) wu1Var.fragmentView, wu1Var.Na, ud0Var, new cg(this, iqbVar, hc2Var, (byte) 16));
            return true;
        }
        wx5 K = wx5.K(wu1Var, hc2Var);
        K.b(2131232281, rf6.M0(2131747318, str2), new bu1(this, iqbVar, (byte) 1), false);
        if (iqbVar.broadcast) {
            i9 = 2131232103;
            i10 = 2131747343;
        } else {
            i9 = 2131232128;
            i10 = 2131747331;
        }
        K.l(i9, rf6.M0(i10, str2), new qo1(this, hc2Var, iqbVar, (byte) 6), i6);
        K.l(2131232237, rf6.M0(2131748215, str2), new bu1(this, iqbVar, (byte) 2), i7);
        K.l(2131232369, rf6.M0(2131753712, str2), new bu1(this, iqbVar, (byte) 3), i8);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -pm.M(48.0f));
        K.c0();
        return true;
    }

    @Override
    public final String u(long j) {
        bnc bncVar;
        String D0;
        wu1 wu1Var = this.a;
        if (!iif.w(wu1Var.f)) {
            iqb iqbVar = wu1Var.e;
            if (iqbVar != null && !gd2.V(iqbVar) && (D0 = wu1Var.getMessagesController().D0(wu1Var.e.id, j)) != null) {
                return D0;
            }
            fyb fybVar = wu1Var.v4;
            if (fybVar != null && (bncVar = fybVar.from_id) != null && (bncVar.user_id == j || bncVar.channel_id == j || bncVar.chat_id == j)) {
                return rf6.M0(2131743435, null);
            }
        }
        return null;
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
        fac facVar;
        if (hc2Var == null) {
            xw7Var.run();
            return;
        }
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject != null && ((!messageObject.B4() || messageObject.m3()) && (facVar = messageObject.k) != null && facVar.rich_message != null)) {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
            return;
        }
        xw7Var.run();
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            wu1 wu1Var = this.a;
            px3.D0(wu1Var, z77Var, wu1Var.pb, str2, str3, str4, str, i, i2, -1, wu1Var.g8());
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
        Bundle i = dd8.i(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(i, eVar, hc2Var.getMessageObject(), null)) {
            eVar.presentFragment(new wu1(i));
        }
    }

    @Override
    public final void w(hc2 hc2Var, float f, float f2) {
        wu1 wu1Var = this.a;
        wu1Var.f6(hc2Var, false, false, f, f2, true, false, false);
        wu1Var.E0.getClass();
        wu1Var.Xc(RecyclerView.U(hc2Var));
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        int i;
        z77 messageObject;
        fac facVar;
        if (hc2Var != null) {
            wu1 wu1Var = this.a;
            if (wu1Var.getParentActivity() != null) {
                i = ((e) wu1Var).currentAccount;
                if (gg7.w1(i).I4() && (messageObject = hc2Var.getMessageObject()) != null && (facVar = messageObject.k) != null && facVar.rich_message != null) {
                    if (!messageObject.M2 || facVar.translatedRichMessage == null) {
                        return messageObject.u(wu1Var.e);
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
    public final void w1(hc2 hc2Var) {
        z77 messageObject = hc2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override
    public final int x0() {
        wu1 wu1Var = this.a;
        jr1 jr1Var = wu1Var.E0;
        if (jr1Var == null) {
            return 0;
        }
        return (jr1Var.getMeasuredHeight() - wu1Var.E0.getPaddingBottom()) - ((int) wu1Var.Y9);
    }

    @Override
    public final boolean y1() {
        wu1 wu1Var = this.a;
        if (wu1Var.q1.getKeyboardHeight() + wu1Var.Xa >= pm.M(20.0f)) {
            return true;
        }
        return false;
    }
}
