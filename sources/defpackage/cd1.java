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
public final class cd1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public cd1(d43 d43Var, Context context, ltb ltbVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = ltbVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        int b;
        int i;
        String G2;
        boolean z;
        View view2;
        FrameLayout frameLayout;
        int length;
        View view3;
        byte b2 = this.a;
        zf9 zf9Var = null;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ed1 ed1Var = (ed1) obj2;
                z zVar = (z) obj;
                uz5 uz5Var = ed1Var.X0;
                if (uz5Var != null && uz5Var.G()) {
                    ed1Var.X0.v();
                    ed1Var.X0 = null;
                    return;
                }
                ed1Var.d1.f(true);
                uz5 I = uz5.I(zVar, new e83(), ed1Var.V0);
                ed1Var.X0 = I;
                I.s = (short) 0;
                I.p(13, am.M(200.0f), jh6.M0(2131743707, null));
                ed1Var.X0.k();
                for (int i2 : ed1Var.c1) {
                    if (i2 == 0) {
                        G = jh6.M0(2131743708, null);
                    } else if (i2 == Integer.MAX_VALUE) {
                        G = jh6.M0(2131743706, null);
                    } else {
                        G = jh6.G(i2, "Seconds", new Object[0]);
                    }
                    ed1Var.X0.b(0, G, new ae(ed1Var, i2, (byte) 11), false);
                    if (ed1Var.b1 == i2) {
                        ed1Var.X0.O();
                    }
                }
                ed1Var.X0.c0();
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
                d10 d10Var = (d10) obj2;
                Runnable runnable = (Runnable) obj;
                zta ztaVar = (zta) d10Var.d;
                if (ztaVar.I) {
                    d10Var.w = runnable;
                    ztaVar.a(true);
                    return;
                }
                return;
            case 3:
                sk1 sk1Var = (sk1) obj2;
                cab cabVar = (cab) obj;
                l61 l61Var = sk1Var.A0;
                if (view.isEnabled() && !l61Var.R) {
                    hk1 hk1Var = sk1Var.G0;
                    if (hk1Var == null || !hk1Var.R) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        yj1 yj1Var = new yj1(sk1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.Z = (byte) 1;
                        twoStepVerificationActivity.b0 = yj1Var;
                        l61Var.setLoading(true);
                        twoStepVerificationActivity.y0(new zj1(sk1Var, cabVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                v11.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((hw1) obj2).L9((String) obj);
                return;
            case 6:
                ((hw1) obj2).M9((uz5) obj);
                return;
            case 7:
                ri2 ri2Var = (ri2) obj2;
                boolean z3 = !ri2Var.b();
                ri2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                hw1 hw1Var = (hw1) obj2;
                rx6 mediaDataController = hw1Var.getMediaDataController();
                TLRPC.Document F0 = ((ca7) obj).F0();
                if (F0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.A0.c(F0.id) == null) {
                        if (F0.size > li7.s1(mediaDataController.currentAccount).n4.b1.f()) {
                            ru7.e().k(298, 4, jh6.a0("TooLargeError", null, 2131743615, new Object[0]), jh6.a0("ErrorRingtoneSizeTooBig", null, 2131751061, Integer.valueOf(li7.s1(djc.t0).n4.b1.f() / 1024)));
                        } else {
                            for (int i3 = 0; i3 < F0.attributes.size(); i3++) {
                                TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i3);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > li7.s1(mediaDataController.currentAccount).n4.c1.f()) {
                                    ru7.e().k(298, 4, jh6.a0("TooLongError", null, 2131743614, new Object[0]), jh6.a0("ErrorRingtoneDurationTooLong", null, 2131751063, Integer.valueOf(li7.s1(djc.t0).n4.c1.f())));
                                }
                            }
                            TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            saveringtone.id = tL_inputDocument;
                            tL_inputDocument.id = F0.id;
                            tL_inputDocument.file_reference = F0.file_reference;
                            tL_inputDocument.access_hash = F0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(saveringtone, new xy3(mediaDataController, F0, (byte) 25));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    hw1Var.j6();
                    UndoView undoView = hw1Var.N3;
                    if (undoView != null) {
                        long j = hw1Var.l6;
                        int i4 = UndoView.j0;
                        undoView.j(83, j, new ey(hw1Var, (byte) 1));
                    }
                }
                hw1Var.N5(true);
                return;
            case 9:
                ((hw1) obj2).R8((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.W7;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (ewb) obj, chatActivityEnterView.getContext());
                String M0 = jh6.M0(2131754021, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131754022, null);
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.j(jh6.M0(2131751557, null), new lx1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((i62) obj2).k0((ewb) obj);
                return;
            case 12:
                v82 v82Var = (v82) ((t82) obj2).e;
                zwb zwbVar = v82Var.L;
                View G3 = zwbVar.G((s82) obj);
                if (G3 != null) {
                    zf9Var = zwbVar.U(G3);
                }
                if (zf9Var != null && (b = zf9Var.b() - v82Var.F0) >= 0 && b < v82Var.W.length) {
                    v82Var.s0(b);
                    return;
                }
                return;
            case 13:
                aa2 aa2Var = (aa2) obj2;
                ewb ewbVar = (ewb) obj;
                hw1 hw1Var2 = aa2Var.H;
                if (aa2Var.U) {
                    hw1Var2.showDialog(ck.S(aa2Var.getContext(), hw1Var2.h, ewbVar).a);
                    return;
                }
                w92 w92Var = aa2Var.e;
                if (hw1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = hw1Var2.e;
                    if (chat != null && !ve2.y(13, chat)) {
                        if (aa2Var.a.f && hw1Var2.getParentActivity() != null && hw1Var2.fragmentView != null && hw1Var2.s8 != null) {
                            if (hw1Var2.D2 == null) {
                                xl5 y4 = hw1Var2.y4(310.0f, 1, -1, false);
                                hw1Var2.D2 = y4;
                                y4.d = 4000L;
                            }
                            int i6 = hw1Var2.s8.ttl_period;
                            if (i6 > 86400) {
                                G2 = jh6.G(i6 / 86400, "Days", new Object[0]);
                            } else if (i6 >= 3600) {
                                G2 = jh6.G(i6 / 3600, "Hours", new Object[0]);
                            } else if (i6 >= 60) {
                                G2 = jh6.G(i6 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = jh6.G(i6, "Seconds", new Object[0]);
                            }
                            hw1Var2.D2.u(jh6.a0("AutoDeleteSetInfo", null, 2131753830, G2));
                            hw1Var2.D2.y(hw1Var2.p1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = hw1Var2.s8;
                    TLRPC.UserFull userFull = hw1Var2.t8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    i80 i80Var = new i80(aa2Var.getContext(), null, new x92(aa2Var, r4), true, 0, aa2Var.e0);
                    i80Var.u(i);
                    y92 y92Var = new y92(aa2Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b);
                    o8[] o8VarArr = {y92Var};
                    y92Var.e = true;
                    y92Var.c = (short) 220;
                    y92Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(2131755192);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) i80Var.b).measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(w92Var, 0, (int) (aa2Var.getX() + w92Var.getX()), (int) w92Var.getY());
                    hw1Var2.z6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                da2 da2Var = ((ea2) obj2).w;
                if (da2Var != null) {
                    jp0 jp0Var = ((bp0) da2Var).a;
                    jp0Var.T1.remove(chat2);
                    jp0Var.a1(true, true);
                    return;
                }
                return;
            case 15:
                cb2 cb2Var = (cb2) obj2;
                Context context = (Context) obj;
                xhd xhdVar = new xhd(context, null);
                ((vy0) xhdVar.a).t0 = false;
                LinearLayout j2 = gp9.j(context, 1);
                yk5 yk5Var = new yk5(context, jwb.n5, 23, 15, false, null);
                yk5Var.setHeight(47);
                yk5Var.setText(jh6.M0(2131752192, "ChatHistory"));
                j2.addView(yk5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, b1f.o(-1, -2));
                fa9[] fa9VarArr = new fa9[2];
                int i7 = 0;
                for (int i8 = 2; i7 < i8; i8 = 2) {
                    fa9 fa9Var = new fa9(context, true);
                    fa9VarArr[i7] = fa9Var;
                    fa9Var.setTag(Integer.valueOf(i7));
                    hxb.R(fa9VarArr[i7], jwb.M0(false), null, hxb.M(jwb.i6), null);
                    if (i7 == 0) {
                        fa9VarArr[i7].b(jh6.M0(2131752187, "ChatHistoryVisible"), jh6.M0(2131752186, "ChatHistoryVisibleInfo"), true, !cb2Var.K0);
                    } else if (ve2.T(cb2Var.x0)) {
                        fa9VarArr[i7].b(jh6.M0(2131752191, "ChatHistoryHidden"), jh6.M0(2131752190, "ChatHistoryHiddenInfo"), false, cb2Var.K0);
                    } else {
                        fa9VarArr[i7].b(jh6.M0(2131752191, "ChatHistoryHidden"), jh6.M0(2131752189, "ChatHistoryHiddenInfo2"), false, cb2Var.K0);
                    }
                    linearLayout.addView(fa9VarArr[i7], b1f.o(-1, -2));
                    fa9VarArr[i7].setOnClickListener(new c0(cb2Var, fa9VarArr, xhdVar, (byte) 22));
                    i7++;
                }
                vy0 vy0Var = (vy0) xhdVar.a;
                vy0Var.N = j2;
                cb2Var.showDialog(vy0Var);
                return;
            case 16:
                ((cb2) obj2).i0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                ub2 ub2Var = ((vb2) obj2).d;
                if (ub2Var != null) {
                    ub2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                ub2 ub2Var2 = ((k51) obj2).d;
                if (ub2Var2 != null) {
                    ub2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((of2) obj2).i0((xhd) obj, view);
                return;
            case 20:
                mg2 mg2Var = (mg2) obj2;
                hw1 hw1Var3 = (hw1) obj;
                if (mg2Var.l1 != null) {
                    mg2Var.l1 = null;
                    mg2Var.dismiss();
                    yg2.e(mg2Var.a).a(hw1Var3.a(), true, false);
                    return;
                }
                mg2Var.dismiss();
                return;
            case 21:
                bi2 bi2Var = (bi2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                d61 d61Var = bi2Var.Q1;
                l61 l61Var2 = bi2Var.U1;
                if (!l61Var2.R) {
                    l61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.bot = li7.s1(bi2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = d61Var.b();
                    ConnectionsManager.getInstance(bi2Var.a).sendRequest(updateconnectedbot, new oo0(bi2Var, tL_connectedBot, d61Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                to2 to2Var = (to2) obj2;
                Context context2 = (Context) obj;
                ny nyVar = to2Var.n1;
                switch (nyVar.a) {
                    case 6:
                        z = nyVar.b;
                        break;
                    default:
                        z = nyVar.b;
                        break;
                }
                if (!z) {
                    ny nyVar2 = to2Var.n1;
                    switch (nyVar2.a) {
                        case 6:
                            view2 = (vj8) nyVar2.d;
                            break;
                        default:
                            view2 = (fjb) nyVar2.d;
                            break;
                    }
                    Bitmap K3 = am.K3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(K3.getWidth(), K3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    ny nyVar3 = to2Var.n1;
                    switch (nyVar3.a) {
                        case 6:
                            e46 e46Var = ((vj8) nyVar3.d).w0;
                            Matrix matrix = e46Var.getMatrix();
                            canvas.save();
                            canvas.translate(e46Var.getX(), e46Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) nyVar3.c;
                            canvas.scale(e46Var.getWidth() / bitmap.getWidth(), e46Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(K3, 0.0f, 0.0f, (Paint) null);
                            K3.recycle();
                            io2 io2Var = new io2(to2Var, context2, createBitmap);
                            ny nyVar4 = to2Var.n1;
                            switch (nyVar4.a) {
                                case 6:
                                    frameLayout = ((vj8) nyVar4.d).E0;
                                    break;
                                default:
                                    frameLayout = ((fjb) nyVar4.d).v0;
                                    break;
                            }
                            frameLayout.addView(io2Var, b1f.c(-1.0f, -1));
                            ny nyVar5 = to2Var.n1;
                            Objects.requireNonNull(nyVar5);
                            io2Var.setColorListener(new cx(nyVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(r63.f);
                            duration.addUpdateListener(new ue6(io2Var, (byte) 20));
                            duration.start();
                            ny nyVar6 = to2Var.n1;
                            switch (nyVar6.a) {
                                case 6:
                                    nyVar6.b = true;
                                    break;
                                default:
                                    nyVar6.b = true;
                                    break;
                            }
                            to2Var.dismiss();
                            return;
                        default:
                            f48 f48Var = ((fjb) nyVar3.d).o0;
                            Matrix matrix2 = f48Var.getMatrix();
                            canvas.save();
                            canvas.translate(f48Var.getX(), f48Var.getY());
                            canvas.concat(matrix2);
                            f48Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((xp2) obj2).dismiss();
                return;
            case 24:
                gw2 gw2Var = (gw2) obj2;
                gw2Var.showDialog((vy0) ck.l(gw2Var.getParentActivity(), jh6.a0(null, null, 2131743250, rjc.l((TLRPC.User) obj)), jh6.M0(2131743251, null), null, new rg2(gw2Var, (byte) 27), null, false, false, gw2Var.r).a);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                vy2 vy2Var = ((ry2) obj2).a;
                if (vy2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        ty2 ty2Var = vy2Var.l;
                        Object obj3 = vy2Var.W;
                        if (obj3 == null) {
                            obj3 = vy2Var.Z;
                        }
                        ty2Var.u(obj3, vy2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        ty2 ty2Var2 = vy2Var.l;
                        Object obj4 = vy2Var.W;
                        if (obj4 == null) {
                            obj4 = vy2Var.Z;
                        }
                        ty2Var2.u(obj4, vy2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        rx6 d0 = rx6.d0(vy2Var.r);
                        TLRPC.Document document3 = vy2Var.W;
                        int size = d0.j0.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size) {
                                if (((TLRPC.Document) d0.j0.get(i9)).id == document3.id) {
                                    d0.j0.remove(i9);
                                } else {
                                    i9++;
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
                        d0.getConnectionsManager().sendRequest(tL_messages_saveGif, new xy3(d0, tL_messages_saveGif, (byte) 24));
                        d0.getMessagesStorage().a.b(new tu6(d0, document3, (byte) 0));
                        vy2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        rx6.d0(vy2Var.r).c(vy2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        li7.s1(vy2Var.r).F4("gif", vy2Var.W);
                        vy2Var.l.P();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = vy2Var.W;
                        TLRPC.BotInlineResult botInlineResult = vy2Var.Z;
                        Object obj5 = vy2Var.b0;
                        ty2 ty2Var3 = vy2Var.l;
                        ck.I(vy2Var.w, ty2Var3.a(), new lu(ty2Var3, document4, botInlineResult, obj5, (byte) 7), vy2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        ty2 ty2Var4 = vy2Var.l;
                        Object obj6 = vy2Var.W;
                        if (obj6 == null) {
                            obj6 = vy2Var.Z;
                        }
                        ty2Var4.L(obj6, vy2Var.b0);
                    }
                    vy2Var.d();
                    return;
                }
                return;
            case 26:
                e43 e43Var = (e43) obj2;
                e43Var.Q1 = li7.s1(e43Var.a).j1(ca7.C1((TLRPC.Peer) obj));
                e43Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                am.g(((ltb) obj).a.getText().toString());
                if (am.F3()) {
                    Toast.makeText(context3, jh6.M0(2131743766, null), 0).show();
                    return;
                }
                return;
            case 28:
                r73 r73Var = (r73) obj2;
                String str = (String) obj;
                if (r73Var.b == null && (view3 = r73Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        r73Var.b = (EditText) findFocus;
                    }
                }
                if (r73Var.b != null) {
                    try {
                        r73Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = r73Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = r73Var.b.getText();
                    if (r73Var.b.getSelectionEnd() == r73Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + r73Var.b.getSelectionStart();
                    }
                    if (r73Var.b.getSelectionStart() != -1 && r73Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = r73Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), r73Var.b.getSelectionEnd(), str));
                        EditText editText3 = r73Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        r73Var.b.setText(str);
                        EditText editText4 = r73Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = r73Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                vg3 vg3Var = (vg3) obj2;
                ug3 ug3Var = (ug3) obj;
                vg3Var.N0();
                ug3Var.f = !ug3Var.f;
                ug3Var.j.O1.O(true);
                vg3Var.y0();
                return;
        }
    }

    public cd1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
