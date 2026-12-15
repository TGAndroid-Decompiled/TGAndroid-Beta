package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.z;
public final class fd1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public fd1(q43 q43Var, Context context, gvb gvbVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = gvbVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        eh9 V;
        int b;
        int i;
        String G2;
        boolean z;
        View view2;
        FrameLayout frameLayout;
        int length;
        View view3;
        byte b2 = this.a;
        int i2 = 2;
        ?? r10 = 0;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                hd1 hd1Var = (hd1) obj2;
                z zVar = (z) obj;
                s06 s06Var = hd1Var.X0;
                if (s06Var != null && s06Var.G()) {
                    hd1Var.X0.v();
                    hd1Var.X0 = null;
                    return;
                }
                hd1Var.d1.f(true);
                s06 I = s06.I(zVar, new s83(), hd1Var.V0);
                hd1Var.X0 = I;
                I.s = (short) 0;
                I.p(13, bm.M(200.0f), hi6.M0(2131743691, null));
                hd1Var.X0.k();
                for (int i3 : hd1Var.c1) {
                    if (i3 == 0) {
                        G = hi6.M0(2131743692, null);
                    } else if (i3 == Integer.MAX_VALUE) {
                        G = hi6.M0(2131743690, null);
                    } else {
                        G = hi6.G(i3, "Seconds", new Object[0]);
                    }
                    hd1Var.X0.b(0, G, new be(hd1Var, i3, (byte) 11), false);
                    if (hd1Var.b1 == i3) {
                        hd1Var.X0.O();
                    }
                }
                hd1Var.X0.c0();
                return;
            case 1:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                ((vy0) obj2).dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.b3(connectedbotstarref.bot_id));
                    return;
                }
                return;
            case 2:
                e10 e10Var = (e10) obj2;
                Runnable runnable = (Runnable) obj;
                kva kvaVar = (kva) e10Var.d;
                if (kvaVar.I) {
                    e10Var.w = runnable;
                    kvaVar.a(true);
                    return;
                }
                return;
            case 3:
                vk1 vk1Var = (vk1) obj2;
                sbb sbbVar = (sbb) obj;
                o61 o61Var = vk1Var.A0;
                if (view.isEnabled() && !o61Var.R) {
                    kk1 kk1Var = vk1Var.G0;
                    if (kk1Var == null || !kk1Var.R) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        bk1 bk1Var = new bk1(vk1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.Z = (byte) 1;
                        twoStepVerificationActivity.b0 = bk1Var;
                        o61Var.setLoading(true);
                        twoStepVerificationActivity.y0(new ck1(vk1Var, sbbVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                v11.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((gw1) obj2).H9((String) obj);
                return;
            case 6:
                ((gw1) obj2).I9((s06) obj);
                return;
            case 7:
                dj2 dj2Var = (dj2) obj2;
                boolean z3 = !dj2Var.b();
                dj2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                gw1 gw1Var = (gw1) obj2;
                py6 mediaDataController = gw1Var.getMediaDataController();
                TLRPC.Document F0 = ((ab7) obj).F0();
                if (F0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.A0.c(F0.id) == null) {
                        if (F0.size > lj7.s1(mediaDataController.currentAccount).n4.a1.f()) {
                            rv7.e().k(298, 4, hi6.a0("TooLargeError", null, 2131743599, new Object[0]), hi6.a0("ErrorRingtoneSizeTooBig", null, 2131751061, Integer.valueOf(lj7.s1(dlc.t0).n4.a1.f() / 1024)));
                        } else {
                            for (int i4 = 0; i4 < F0.attributes.size(); i4++) {
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i4);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > lj7.s1(mediaDataController.currentAccount).n4.b1.f()) {
                                    rv7.e().k(298, 4, hi6.a0("TooLongError", null, 2131743598, new Object[0]), hi6.a0("ErrorRingtoneDurationTooLong", null, 2131751063, Integer.valueOf(lj7.s1(dlc.t0).n4.b1.f())));
                                }
                            }
                            TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            saveringtone.id = tL_inputDocument;
                            tL_inputDocument.id = F0.id;
                            tL_inputDocument.file_reference = F0.file_reference;
                            tL_inputDocument.access_hash = F0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(saveringtone, new nz3(mediaDataController, F0, (byte) 25));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    gw1Var.h6();
                    UndoView undoView = gw1Var.N3;
                    if (undoView != null) {
                        long j = gw1Var.l6;
                        int i5 = UndoView.j0;
                        undoView.j(83, j, new fy(gw1Var, (byte) 1));
                    }
                }
                gw1Var.L5(true);
                return;
            case 9:
                ((gw1) obj2).N8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i6 = ChatActivityEnterView.U7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (yxb) obj, chatActivityEnterView.getContext());
                String M0 = hi6.M0(2131754021, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.M0(2131754022, null);
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder.j(hi6.M0(2131751557, null), new mx1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((i62) obj2).l0((yxb) obj);
                return;
            case 12:
                v82 v82Var = (v82) ((t82) obj2).e;
                syb sybVar = v82Var.L;
                View H = sybVar.H((s82) obj);
                if (H == null) {
                    V = null;
                } else {
                    V = sybVar.V(H);
                }
                if (V != null && (b = V.b() - v82Var.F0) >= 0 && b < v82Var.W.length) {
                    v82Var.t0(b);
                    return;
                }
                return;
            case 13:
                aa2 aa2Var = (aa2) obj2;
                yxb yxbVar = (yxb) obj;
                gw1 gw1Var2 = aa2Var.H;
                if (aa2Var.U) {
                    gw1Var2.showDialog(dk.S(aa2Var.getContext(), gw1Var2.h, yxbVar).a);
                    return;
                }
                w92 w92Var = aa2Var.e;
                if (gw1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = gw1Var2.e;
                    if (chat != null && !bf2.y(13, chat)) {
                        if (aa2Var.a.f && gw1Var2.getParentActivity() != null && gw1Var2.fragmentView != null && gw1Var2.s8 != null) {
                            if (gw1Var2.D2 == null) {
                                um5 w4 = gw1Var2.w4(310.0f, 1, -1, false);
                                gw1Var2.D2 = w4;
                                w4.d = 4000L;
                            }
                            int i7 = gw1Var2.s8.ttl_period;
                            if (i7 > 86400) {
                                G2 = hi6.G(i7 / 86400, "Days", new Object[0]);
                            } else if (i7 >= 3600) {
                                G2 = hi6.G(i7 / 3600, "Hours", new Object[0]);
                            } else if (i7 >= 60) {
                                G2 = hi6.G(i7 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = hi6.G(i7, "Seconds", new Object[0]);
                            }
                            gw1Var2.D2.u(hi6.a0("AutoDeleteSetInfo", null, 2131753830, G2));
                            gw1Var2.D2.y(gw1Var2.p1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = gw1Var2.s8;
                    TLRPC.UserFull userFull = gw1Var2.t8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    j80 j80Var = new j80(aa2Var.getContext(), null, new x92(aa2Var, r4), true, 0, aa2Var.e0);
                    j80Var.u(i);
                    y92 y92Var = new y92(aa2Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) j80Var.b);
                    o8[] o8VarArr = {y92Var};
                    y92Var.e = true;
                    y92Var.c = (short) 220;
                    y92Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(2131755192);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) j80Var.b).measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(w92Var, 0, (int) (aa2Var.getX() + w92Var.getX()), (int) w92Var.getY());
                    gw1Var2.x6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                ga2 ga2Var = ((ha2) obj2).w;
                if (ga2Var != null) {
                    jp0 jp0Var = ((bp0) ga2Var).a;
                    jp0Var.T1.remove(chat2);
                    jp0Var.a1(true, true);
                    return;
                }
                return;
            case 15:
                fb2 fb2Var = (fb2) obj2;
                Context context = (Context) obj;
                akd akdVar = new akd(context, (yxb) null);
                Object obj3 = akdVar.a;
                ((vy0) obj3).t0 = false;
                LinearLayout i8 = ps9.i(context, 1);
                vl5 vl5Var = new vl5(context, cyb.h5, 23, 15, false, null);
                vl5Var.setHeight(47);
                vl5Var.setText(hi6.M0(2131752192, "ChatHistory"));
                i8.addView(vl5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                i8.addView(linearLayout, h3f.o(-1, -2));
                jb9[] jb9VarArr = new jb9[2];
                int i9 = 0;
                while (i9 < i2) {
                    jb9 jb9Var = new jb9(context, true);
                    jb9VarArr[i9] = jb9Var;
                    jb9Var.setTag(Integer.valueOf(i9));
                    ezb.R(jb9VarArr[i9], cyb.K0(false), r10, ezb.M(cyb.c6), r10);
                    if (i9 == 0) {
                        jb9VarArr[i9].b(hi6.M0(2131752187, "ChatHistoryVisible"), hi6.M0(2131752186, "ChatHistoryVisibleInfo"), true, !fb2Var.K0);
                    } else if (bf2.T(fb2Var.x0)) {
                        jb9VarArr[i9].b(hi6.M0(2131752191, "ChatHistoryHidden"), hi6.M0(2131752190, "ChatHistoryHiddenInfo"), false, fb2Var.K0);
                    } else {
                        jb9VarArr[i9].b(hi6.M0(2131752191, "ChatHistoryHidden"), hi6.M0(2131752189, "ChatHistoryHiddenInfo2"), false, fb2Var.K0);
                    }
                    linearLayout.addView(jb9VarArr[i9], h3f.o(-1, -2));
                    jb9VarArr[i9].setOnClickListener(new c0(fb2Var, jb9VarArr, akdVar, (byte) 22));
                    i9++;
                    i2 = 2;
                    r10 = 0;
                }
                vy0 vy0Var = (vy0) obj3;
                vy0Var.N = i8;
                fb2Var.showDialog(vy0Var);
                return;
            case 16:
                ((fb2) obj2).i0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                yb2 yb2Var = ((zb2) obj2).d;
                if (yb2Var != null) {
                    yb2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                yb2 yb2Var2 = ((k51) obj2).d;
                if (yb2Var2 != null) {
                    yb2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((xf2) obj2).i0((akd) obj, view);
                return;
            case 20:
                vg2 vg2Var = (vg2) obj2;
                gw1 gw1Var3 = (gw1) obj;
                if (vg2Var.l1 != null) {
                    vg2Var.l1 = null;
                    vg2Var.dismiss();
                    hh2.e(vg2Var.a).a(gw1Var3.a(), true, false);
                    return;
                }
                vg2Var.dismiss();
                return;
            case 21:
                ni2 ni2Var = (ni2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                d61 d61Var = ni2Var.Q1;
                o61 o61Var2 = ni2Var.U1;
                if (!o61Var2.R) {
                    o61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.bot = lj7.s1(ni2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = d61Var.b();
                    ConnectionsManager.getInstance(ni2Var.a).sendRequest(updateconnectedbot, new oo0(ni2Var, tL_connectedBot, d61Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                fp2 fp2Var = (fp2) obj2;
                Context context2 = (Context) obj;
                oy oyVar = fp2Var.n1;
                switch (oyVar.a) {
                    case 6:
                        z = oyVar.b;
                        break;
                    default:
                        z = oyVar.b;
                        break;
                }
                if (!z) {
                    oy oyVar2 = fp2Var.n1;
                    switch (oyVar2.a) {
                        case 6:
                            view2 = (yk8) oyVar2.d;
                            break;
                        default:
                            view2 = (ykb) oyVar2.d;
                            break;
                    }
                    Bitmap K3 = bm.K3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(K3.getWidth(), K3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    oy oyVar3 = fp2Var.n1;
                    switch (oyVar3.a) {
                        case 6:
                            c56 c56Var = ((yk8) oyVar3.d).x0;
                            Matrix matrix = c56Var.getMatrix();
                            canvas.save();
                            canvas.translate(c56Var.getX(), c56Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) oyVar3.c;
                            canvas.scale(c56Var.getWidth() / bitmap.getWidth(), c56Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(K3, 0.0f, 0.0f, (Paint) null);
                            K3.recycle();
                            uo2 uo2Var = new uo2(fp2Var, context2, createBitmap);
                            oy oyVar4 = fp2Var.n1;
                            switch (oyVar4.a) {
                                case 6:
                                    frameLayout = ((yk8) oyVar4.d).F0;
                                    break;
                                default:
                                    frameLayout = ((ykb) oyVar4.d).w0;
                                    break;
                            }
                            frameLayout.addView(uo2Var, h3f.c(-1.0f, -1));
                            oy oyVar5 = fp2Var.n1;
                            Objects.requireNonNull(oyVar5);
                            uo2Var.setColorListener(new dx(oyVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(f73.f);
                            duration.addUpdateListener(new sf6(uo2Var, (byte) 21));
                            duration.start();
                            oy oyVar6 = fp2Var.n1;
                            switch (oyVar6.a) {
                                case 6:
                                    oyVar6.b = true;
                                    break;
                                default:
                                    oyVar6.b = true;
                                    break;
                            }
                            fp2Var.dismiss();
                            return;
                        default:
                            l58 l58Var = ((ykb) oyVar3.d).p0;
                            Matrix matrix2 = l58Var.getMatrix();
                            canvas.save();
                            canvas.translate(l58Var.getX(), l58Var.getY());
                            canvas.concat(matrix2);
                            l58Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((jq2) obj2).dismiss();
                return;
            case 24:
                tw2 tw2Var = (tw2) obj2;
                tw2Var.showDialog((vy0) dk.l(tw2Var.getParentActivity(), hi6.a0(null, null, 2131743234, rlc.l((TLRPC.User) obj)), hi6.M0(2131743235, null), null, new ah2(tw2Var, (byte) 28), null, false, false, tw2Var.r).a);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                iz2 iz2Var = ((ez2) obj2).a;
                if (iz2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        gz2 gz2Var = iz2Var.l;
                        Object obj4 = iz2Var.W;
                        if (obj4 == null) {
                            obj4 = iz2Var.Z;
                        }
                        gz2Var.v(obj4, iz2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        gz2 gz2Var2 = iz2Var.l;
                        Object obj5 = iz2Var.W;
                        if (obj5 == null) {
                            obj5 = iz2Var.Z;
                        }
                        gz2Var2.v(obj5, iz2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        py6 d0 = py6.d0(iz2Var.r);
                        TLRPC.Document document3 = iz2Var.W;
                        int size = d0.j0.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size) {
                                if (((TLRPC.Document) d0.j0.get(i10)).id == document3.id) {
                                    d0.j0.remove(i10);
                                } else {
                                    i10++;
                                }
                            }
                        }
                        TLRPC.TL_messages_saveGif tL_messages_saveGif = new TLRPC.TL_messages_saveGif();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tL_messages_saveGif.id = tL_inputDocument2;
                        tL_inputDocument2.id = document3.id;
                        tL_inputDocument2.access_hash = document3.access_hash;
                        byte[] bArr = document3.file_reference;
                        tL_inputDocument2.file_reference = bArr;
                        if (bArr == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tL_messages_saveGif.unsave = true;
                        d0.getConnectionsManager().sendRequest(tL_messages_saveGif, new nz3(d0, tL_messages_saveGif, (byte) 24));
                        d0.getMessagesStorage().a.b(new rv6(d0, document3, (byte) 0));
                        iz2Var.l.O();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        py6.d0(iz2Var.r).c(iz2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        lj7.s1(iz2Var.r).F4("gif", iz2Var.W);
                        iz2Var.l.O();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = iz2Var.W;
                        TLRPC.BotInlineResult botInlineResult = iz2Var.Z;
                        Object obj6 = iz2Var.b0;
                        gz2 gz2Var3 = iz2Var.l;
                        dk.I(iz2Var.w, gz2Var3.a(), new mu(gz2Var3, document4, botInlineResult, obj6, (byte) 7), iz2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        gz2 gz2Var4 = iz2Var.l;
                        Object obj7 = iz2Var.W;
                        if (obj7 == null) {
                            obj7 = iz2Var.Z;
                        }
                        gz2Var4.K(obj7, iz2Var.b0);
                    }
                    iz2Var.d();
                    return;
                }
                return;
            case 26:
                r43 r43Var = (r43) obj2;
                r43Var.Q1 = lj7.s1(r43Var.a).j1(ab7.C1((TLRPC.Peer) obj));
                r43Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                bm.g(((gvb) obj).a.getText().toString());
                if (bm.F3()) {
                    Toast.makeText(context3, hi6.M0(2131743750, null), 0).show();
                    return;
                }
                return;
            case 28:
                f83 f83Var = (f83) obj2;
                String str = (String) obj;
                if (f83Var.b == null && (view3 = f83Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        f83Var.b = (EditText) findFocus;
                    }
                }
                if (f83Var.b != null) {
                    try {
                        f83Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = f83Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = f83Var.b.getText();
                    if (f83Var.b.getSelectionEnd() == f83Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + f83Var.b.getSelectionStart();
                    }
                    if (f83Var.b.getSelectionStart() != -1 && f83Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = f83Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), f83Var.b.getSelectionEnd(), str));
                        EditText editText3 = f83Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        f83Var.b.setText(str);
                        EditText editText4 = f83Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = f83Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                hh3 hh3Var = (hh3) obj2;
                gh3 gh3Var = (gh3) obj;
                hh3Var.N0();
                gh3Var.f = !gh3Var.f;
                gh3Var.j.O1.O(true);
                hh3Var.y0();
                return;
        }
    }

    public fd1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
