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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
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
public final class pe1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public pe1(p63 p63Var, Context context, rod rodVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = rodVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        pp9 W;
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
        ?? r11 = 0;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                re1 re1Var = (re1) obj2;
                z zVar = (z) obj;
                y66 y66Var = re1Var.a1;
                if (y66Var != null && y66Var.G()) {
                    re1Var.a1.v();
                    re1Var.a1 = null;
                    return;
                }
                re1Var.g1.f(true);
                y66 I = y66.I(zVar, new ua3(), re1Var.Y0);
                re1Var.a1 = I;
                I.s = (short) 0;
                I.p(13, an.M(200.0f), qo6.M0(2131743582, null));
                re1Var.a1.k();
                for (int i3 : re1Var.f1) {
                    if (i3 == 0) {
                        G = qo6.M0(2131743583, null);
                    } else if (i3 == Integer.MAX_VALUE) {
                        G = qo6.M0(2131743581, null);
                    } else {
                        G = qo6.G(i3, "Seconds", new Object[0]);
                    }
                    re1Var.a1.b(0, G, new bf(re1Var, i3, (byte) 11), false);
                    if (re1Var.e1 == i3) {
                        re1Var.a1.O();
                    }
                }
                re1Var.a1.c0();
                return;
            case 1:
                j2c j2cVar = (j2c) obj;
                ((d01) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(j2cVar.bot_id));
                    return;
                }
                return;
            case 2:
                i20 i20Var = (i20) obj2;
                Runnable runnable = (Runnable) obj;
                w4b w4bVar = (w4b) i20Var.d;
                if (w4bVar.L) {
                    i20Var.w = runnable;
                    w4bVar.a(true);
                    return;
                }
                return;
            case 3:
                jm1 jm1Var = (jm1) obj2;
                elb elbVar = (elb) obj;
                z71 z71Var = jm1Var.D0;
                if (view.isEnabled() && !z71Var.U) {
                    yl1 yl1Var = jm1Var.J0;
                    if (yl1Var == null || !yl1Var.U) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        ql1 ql1Var = new ql1(jm1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = ql1Var;
                        z71Var.setLoading(true);
                        twoStepVerificationActivity.F0(new rl1(jm1Var, elbVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                g31.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((rx1) obj2).V9((String) obj);
                return;
            case 6:
                ((rx1) obj2).W9((y66) obj);
                return;
            case 7:
                al2 al2Var = (al2) obj2;
                boolean z3 = !al2Var.b();
                al2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                rx1 rx1Var = (rx1) obj2;
                q57 mediaDataController = rx1Var.getMediaDataController();
                TLRPC.Document I0 = ((vh7) obj).I0();
                if (I0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.D0.c(I0.id) == null) {
                        if (I0.size > kq7.w1(mediaDataController.currentAccount).r4.i1.f()) {
                            e38.e().k(302, 4, qo6.a0("TooLargeError", null, 2131743490, new Object[0]), qo6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(kq7.w1(mfe.w0).r4.i1.f() / 1024)));
                        } else {
                            for (int i4 = 0; i4 < I0.attributes.size(); i4++) {
                                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i4);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > kq7.w1(mediaDataController.currentAccount).r4.j1.f()) {
                                    e38.e().k(302, 4, qo6.a0("TooLongError", null, 2131743489, new Object[0]), qo6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(kq7.w1(mfe.w0).r4.j1.f())));
                                }
                            }
                            ?? tLMethod = new TLMethod();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod.id = tL_inputDocument;
                            tL_inputDocument.id = I0.id;
                            tL_inputDocument.file_reference = I0.file_reference;
                            tL_inputDocument.access_hash = I0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(tLMethod, new l34(mediaDataController, I0, (byte) 27));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    rx1Var.o6();
                    UndoView undoView = rx1Var.R3;
                    if (undoView != null) {
                        long j = rx1Var.q6;
                        int i5 = UndoView.m0;
                        undoView.j(83, j, new fz(rx1Var, (byte) 1));
                    }
                }
                rx1Var.T5(true);
                return;
            case 9:
                ((rx1) obj2).b9((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (krd) obj, chatActivityEnterView.getContext());
                String M0 = qo6.M0(2131753989, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131753990, null);
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.j(qo6.M0(2131751521, null), new cz1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((a82) obj2).l0((krd) obj);
                return;
            case 12:
                oa2 oa2Var = (oa2) ((ma2) obj2).e;
                esd esdVar = oa2Var.O;
                View I2 = esdVar.I((la2) obj);
                if (I2 == null) {
                    W = null;
                } else {
                    W = esdVar.W(I2);
                }
                if (W != null && (b = W.b() - oa2Var.I0) >= 0 && b < oa2Var.c0.length) {
                    oa2Var.t0(b);
                    return;
                }
                return;
            case 13:
                wb2 wb2Var = (wb2) obj2;
                krd krdVar = (krd) obj;
                rx1 rx1Var2 = wb2Var.K;
                if (wb2Var.a0) {
                    rx1Var2.showDialog(dl.S(wb2Var.getContext(), rx1Var2.h, krdVar).a);
                    return;
                }
                sb2 sb2Var = wb2Var.e;
                if (rx1Var2.getParentActivity() != null) {
                    TLRPC.Chat chat = rx1Var2.e;
                    if (chat != null && !yg2.y(13, chat)) {
                        if (wb2Var.a.f && rx1Var2.getParentActivity() != null && rx1Var2.fragmentView != null && rx1Var2.y8 != null) {
                            if (rx1Var2.H2 == null) {
                                ns5 D4 = rx1Var2.D4(310.0f, 1, -1, false);
                                rx1Var2.H2 = D4;
                                D4.d = 4000L;
                            }
                            int i6 = rx1Var2.y8.ttl_period;
                            if (i6 > 86400) {
                                G2 = qo6.G(i6 / 86400, "Days", new Object[0]);
                            } else if (i6 >= 3600) {
                                G2 = qo6.G(i6 / 3600, "Hours", new Object[0]);
                            } else if (i6 >= 60) {
                                G2 = qo6.G(i6 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = qo6.G(i6, "Seconds", new Object[0]);
                            }
                            rx1Var2.H2.v(qo6.a0("AutoDeleteSetInfo", null, 2131753798, G2));
                            rx1Var2.H2.A(rx1Var2.t1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull = rx1Var2.y8;
                    TLRPC.UserFull userFull = rx1Var2.z8;
                    if (userFull != null) {
                        i = userFull.ttl_period;
                    } else if (chatFull != null) {
                        i = chatFull.ttl_period;
                    } else {
                        i = 0;
                    }
                    s90 s90Var = new s90(wb2Var.getContext(), null, new tb2(wb2Var, r4), true, 0, wb2Var.h0);
                    s90Var.u(i);
                    ub2 ub2Var = new ub2(wb2Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) s90Var.b);
                    o8[] o8VarArr = {ub2Var};
                    ub2Var.e = true;
                    ub2Var.c = (short) 220;
                    ub2Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(2131755192);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) s90Var.b).measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(sb2Var, 0, (int) (wb2Var.getX() + sb2Var.getX()), (int) sb2Var.getY());
                    rx1Var2.F6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                cc2 cc2Var = ((dc2) obj2).w;
                if (cc2Var != null) {
                    vq0 vq0Var = ((nq0) cc2Var).a;
                    vq0Var.W1.remove(chat2);
                    vq0Var.b1(true, true);
                    return;
                }
                return;
            case 15:
                cd2 cd2Var = (cd2) obj2;
                Context context = (Context) obj;
                mgf mgfVar = new mgf(context, (krd) null);
                Object obj3 = mgfVar.b;
                ((d01) obj3).w0 = false;
                LinearLayout j2 = de9.j(context, 1);
                or5 or5Var = new or5(context, ord.h5, 23, 15, false, null);
                or5Var.setHeight(47);
                or5Var.setText(qo6.M0(2131752157, "ChatHistory"));
                j2.addView(or5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, tzg.o(-1, -2));
                wj9[] wj9VarArr = new wj9[2];
                int i7 = 0;
                while (i7 < i2) {
                    wj9 wj9Var = new wj9(context, true);
                    wj9VarArr[i7] = wj9Var;
                    wj9Var.setTag(Integer.valueOf(i7));
                    qsd.R(wj9VarArr[i7], ord.L0(false), r11, qsd.M(ord.c6), r11);
                    if (i7 == 0) {
                        wj9VarArr[i7].b(qo6.M0(2131752152, "ChatHistoryVisible"), qo6.M0(2131752151, "ChatHistoryVisibleInfo"), true, !cd2Var.O0);
                    } else if (yg2.T(cd2Var.B0)) {
                        wj9VarArr[i7].b(qo6.M0(2131752156, "ChatHistoryHidden"), qo6.M0(2131752155, "ChatHistoryHiddenInfo"), false, cd2Var.O0);
                    } else {
                        wj9VarArr[i7].b(qo6.M0(2131752156, "ChatHistoryHidden"), qo6.M0(2131752154, "ChatHistoryHiddenInfo2"), false, cd2Var.O0);
                    }
                    linearLayout.addView(wj9VarArr[i7], tzg.o(-1, -2));
                    wj9VarArr[i7].setOnClickListener(new b0(cd2Var, wj9VarArr, mgfVar, (byte) 22));
                    i7++;
                    i2 = 2;
                    r11 = 0;
                }
                d01 d01Var = (d01) obj3;
                d01Var.Q = j2;
                cd2Var.showDialog(d01Var);
                return;
            case 16:
                ((cd2) obj2).p0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                ud2 ud2Var = ((vd2) obj2).d;
                if (ud2Var != null) {
                    ud2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                ud2 ud2Var2 = ((v61) obj2).d;
                if (ud2Var2 != null) {
                    ud2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((uh2) obj2).p0((mgf) obj, view);
                return;
            case 20:
                ti2 ti2Var = (ti2) obj2;
                rx1 rx1Var3 = (rx1) obj;
                if (ti2Var.o1 != null) {
                    ti2Var.o1 = null;
                    ti2Var.dismiss();
                    fj2.e(ti2Var.a).a(rx1Var3.a(), true, false);
                    return;
                }
                ti2Var.dismiss();
                return;
            case 21:
                lk2 lk2Var = (lk2) obj2;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj;
                o71 o71Var = lk2Var.T1;
                z71 z71Var2 = lk2Var.X1;
                if (!z71Var2.U) {
                    z71Var2.setLoading(true);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.bot = kq7.w1(lk2Var.a).s1(tL_connectedBot.bot_id);
                    tLMethod2.recipients = o71Var.b();
                    ConnectionsManager.getInstance(lk2Var.a).sendRequest(tLMethod2, new aq0(lk2Var, tL_connectedBot, o71Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                er2 er2Var = (er2) obj2;
                Context context2 = (Context) obj;
                rz rzVar = er2Var.q1;
                switch (rzVar.a) {
                    case 6:
                        z = rzVar.b;
                        break;
                    default:
                        z = rzVar.b;
                        break;
                }
                if (!z) {
                    rz rzVar2 = er2Var.q1;
                    switch (rzVar2.a) {
                        case 6:
                            view2 = (bt8) rzVar2.d;
                            break;
                        default:
                            view2 = (qub) rzVar2.d;
                            break;
                    }
                    Bitmap M3 = an.M3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(M3.getWidth(), M3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    rz rzVar3 = er2Var.q1;
                    switch (rzVar3.a) {
                        case 6:
                            kb6 kb6Var = ((bt8) rzVar3.d).A0;
                            Matrix matrix = kb6Var.getMatrix();
                            canvas.save();
                            canvas.translate(kb6Var.getX(), kb6Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) rzVar3.c;
                            canvas.scale(kb6Var.getWidth() / bitmap.getWidth(), kb6Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(M3, 0.0f, 0.0f, (Paint) null);
                            M3.recycle();
                            tq2 tq2Var = new tq2(er2Var, context2, createBitmap);
                            rz rzVar4 = er2Var.q1;
                            switch (rzVar4.a) {
                                case 6:
                                    frameLayout = ((bt8) rzVar4.d).I0;
                                    break;
                                default:
                                    frameLayout = ((qub) rzVar4.d).z0;
                                    break;
                            }
                            frameLayout.addView(tq2Var, tzg.c(-1.0f, -1));
                            rz rzVar5 = er2Var.q1;
                            Objects.requireNonNull(rzVar5);
                            tq2Var.setColorListener(new ey(rzVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(d93.f);
                            duration.addUpdateListener(new lg6(tq2Var, (byte) 24));
                            duration.start();
                            rz rzVar6 = er2Var.q1;
                            switch (rzVar6.a) {
                                case 6:
                                    rzVar6.b = true;
                                    break;
                                default:
                                    rzVar6.b = true;
                                    break;
                            }
                            er2Var.dismiss();
                            return;
                        default:
                            nd8 nd8Var = ((qub) rzVar3.d).s0;
                            Matrix matrix2 = nd8Var.getMatrix();
                            canvas.save();
                            canvas.translate(nd8Var.getX(), nd8Var.getY());
                            canvas.concat(matrix2);
                            nd8Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((js2) obj2).dismiss();
                return;
            case 24:
                ty2 ty2Var = (ty2) obj2;
                ty2Var.showDialog((d01) dl.l(ty2Var.getParentActivity(), qo6.a0(null, null, 2131743125, zfe.l((TLRPC.User) obj)), qo6.M0(2131743126, null), null, new yi2(ty2Var, (byte) 27), null, false, false, ty2Var.r).b);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                h13 h13Var = ((d13) obj2).a;
                if (h13Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        f13 f13Var = h13Var.l;
                        Object obj4 = h13Var.W;
                        if (obj4 == null) {
                            obj4 = h13Var.Z;
                        }
                        f13Var.A(obj4, h13Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        f13 f13Var2 = h13Var.l;
                        Object obj5 = h13Var.W;
                        if (obj5 == null) {
                            obj5 = h13Var.Z;
                        }
                        f13Var2.A(obj5, h13Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        q57 e0 = q57.e0(h13Var.r);
                        TLRPC.Document document3 = h13Var.W;
                        int size = e0.m0.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size) {
                                if (((TLRPC.Document) e0.m0.get(i8)).id == document3.id) {
                                    e0.m0.remove(i8);
                                } else {
                                    i8++;
                                }
                            }
                        }
                        ?? tLMethod3 = new TLMethod();
                        TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                        tLMethod3.id = tL_inputDocument2;
                        tL_inputDocument2.id = document3.id;
                        tL_inputDocument2.access_hash = document3.access_hash;
                        byte[] bArr = document3.file_reference;
                        tL_inputDocument2.file_reference = bArr;
                        if (bArr == null) {
                            tL_inputDocument2.file_reference = new byte[0];
                        }
                        tLMethod3.unsave = true;
                        e0.getConnectionsManager().sendRequest(tLMethod3, new l34(e0, tLMethod3, (byte) 26));
                        e0.getMessagesStorage().a.b(new s27(e0, document3, (byte) 0));
                        h13Var.l.T();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        q57.e0(h13Var.r).c(h13Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        kq7.w1(h13Var.r).L4("gif", h13Var.W);
                        h13Var.l.T();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = h13Var.W;
                        TLRPC.BotInlineResult botInlineResult = h13Var.Z;
                        Object obj6 = h13Var.b0;
                        f13 f13Var3 = h13Var.l;
                        dl.I(h13Var.w, f13Var3.a(), new mv(f13Var3, document4, botInlineResult, obj6, (byte) 7), h13Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        f13 f13Var4 = h13Var.l;
                        Object obj7 = h13Var.W;
                        if (obj7 == null) {
                            obj7 = h13Var.Z;
                        }
                        f13Var4.P(obj7, h13Var.b0);
                    }
                    h13Var.d();
                    return;
                }
                return;
            case 26:
                q63 q63Var = (q63) obj2;
                q63Var.T1 = kq7.w1(q63Var.a).n1(vh7.F1((TLRPC.Peer) obj));
                q63Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                an.g(((rod) obj).a.getText().toString());
                if (an.H3()) {
                    Toast.makeText(context3, qo6.M0(2131743643, null), 0).show();
                    return;
                }
                return;
            case 28:
                da3 da3Var = (da3) obj2;
                String str = (String) obj;
                if (da3Var.b == null && (view3 = da3Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        da3Var.b = (EditText) findFocus;
                    }
                }
                if (da3Var.b != null) {
                    try {
                        da3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = da3Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = da3Var.b.getText();
                    if (da3Var.b.getSelectionEnd() == da3Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + da3Var.b.getSelectionStart();
                    }
                    if (da3Var.b.getSelectionStart() != -1 && da3Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = da3Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), da3Var.b.getSelectionEnd(), str));
                        EditText editText3 = da3Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        da3Var.b.setText(str);
                        EditText editText4 = da3Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = da3Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                tk3 tk3Var = (tk3) obj2;
                sk3 sk3Var = (sk3) obj;
                tk3Var.O0();
                sk3Var.f = !sk3Var.f;
                sk3Var.j.R1.O(true);
                tk3Var.z0();
                return;
        }
    }

    public pe1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
