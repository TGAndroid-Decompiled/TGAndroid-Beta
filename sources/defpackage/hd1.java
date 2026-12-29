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
import org.telegram.ui.w;
public final class hd1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public hd1(t33 t33Var, Context context, zie zieVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = zieVar;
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
        ci9 ci9Var = null;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                jd1 jd1Var = (jd1) obj2;
                w wVar = (w) obj;
                h16 h16Var = jd1Var.a1;
                if (h16Var != null && h16Var.G()) {
                    jd1Var.a1.v();
                    jd1Var.a1 = null;
                    return;
                }
                jd1Var.g1.f(true);
                h16 I = h16.I(wVar, new y73(), jd1Var.Y0);
                jd1Var.a1 = I;
                I.s = (short) 0;
                I.p(13, nm.M(200.0f), fj6.M0(2131743548, null));
                jd1Var.a1.k();
                for (int i2 : jd1Var.f1) {
                    if (i2 == 0) {
                        G = fj6.M0(2131743549, null);
                    } else if (i2 == Integer.MAX_VALUE) {
                        G = fj6.M0(2131743547, null);
                    } else {
                        G = fj6.G(i2, "Seconds", new Object[0]);
                    }
                    jd1Var.a1.b(0, G, new xe(jd1Var, i2, (byte) 11), false);
                    if (jd1Var.e1 == i2) {
                        jd1Var.a1.O();
                    }
                }
                jd1Var.a1.c0();
                return;
            case 1:
                yzb yzbVar = (yzb) obj;
                ((dz0) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(yzbVar.bot_id));
                    return;
                }
                return;
            case 2:
                t10 t10Var = (t10) obj2;
                Runnable runnable = (Runnable) obj;
                pva pvaVar = (pva) t10Var.d;
                if (pvaVar.L) {
                    t10Var.w = runnable;
                    pvaVar.a(true);
                    return;
                }
                return;
            case 3:
                zk1 zk1Var = (zk1) obj2;
                sbb sbbVar = (sbb) obj;
                w61 w61Var = zk1Var.D0;
                if (view.isEnabled() && !w61Var.U) {
                    ok1 ok1Var = zk1Var.J0;
                    if (ok1Var == null || !ok1Var.U) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        gk1 gk1Var = new gk1(zk1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = gk1Var;
                        w61Var.setLoading(true);
                        twoStepVerificationActivity.F0(new hk1(zk1Var, sbbVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                f21.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((yv1) obj2).V9((String) obj);
                return;
            case 6:
                ((yv1) obj2).W9((h16) obj);
                return;
            case 7:
                oi2 oi2Var = (oi2) obj2;
                boolean z3 = !oi2Var.b();
                oi2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                yv1 yv1Var = (yv1) obj2;
                zz6 mediaDataController = yv1Var.getMediaDataController();
                TLRPC.Document I0 = ((dc7) obj).I0();
                if (I0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.D0.c(I0.id) == null) {
                        if (I0.size > mk7.w1(mediaDataController.currentAccount).r4.j1.f()) {
                            ex7.e().k(302, 4, fj6.a0("TooLargeError", null, 2131743456, new Object[0]), fj6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(mk7.w1(t9f.w0).r4.j1.f() / 1024)));
                        } else {
                            for (int i3 = 0; i3 < I0.attributes.size(); i3++) {
                                u0c u0cVar = I0.attributes.get(i3);
                                if ((u0cVar instanceof TLRPC.TL_documentAttributeAudio) && u0cVar.duration > mk7.w1(mediaDataController.currentAccount).r4.k1.f()) {
                                    ex7.e().k(302, 4, fj6.a0("TooLongError", null, 2131743455, new Object[0]), fj6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(mk7.w1(t9f.w0).r4.k1.f())));
                                }
                            }
                            ?? tLMethod = new TLMethod();
                            z5c z5cVar = new z5c((byte) 0);
                            tLMethod.id = z5cVar;
                            z5cVar.id = I0.id;
                            z5cVar.file_reference = I0.file_reference;
                            z5cVar.access_hash = I0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(tLMethod, new j04(mediaDataController, I0, (byte) 27));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    yv1Var.o6();
                    UndoView undoView = yv1Var.R3;
                    if (undoView != null) {
                        long j = yv1Var.q6;
                        int i4 = UndoView.m0;
                        undoView.j(83, j, new qy(yv1Var, (byte) 1));
                    }
                }
                yv1Var.T5(true);
                return;
            case 9:
                ((yv1) obj2).b9((Context) obj);
                return;
            case 10:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (ule) obj, chatActivityEnterView.getContext());
                String M0 = fj6.M0(2131753989, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131753990, null);
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new ix1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((b62) obj2).l0((ule) obj);
                return;
            case 12:
                p82 p82Var = (p82) ((n82) obj2).e;
                ome omeVar = p82Var.O;
                View I2 = omeVar.I((m82) obj);
                if (I2 != null) {
                    ci9Var = omeVar.W(I2);
                }
                if (ci9Var != null && (b = ci9Var.b() - p82Var.I0) >= 0 && b < p82Var.c0.length) {
                    p82Var.t0(b);
                    return;
                }
                return;
            case 13:
                v92 v92Var = (v92) obj2;
                ule uleVar = (ule) obj;
                yv1 yv1Var2 = v92Var.K;
                if (v92Var.a0) {
                    yv1Var2.showDialog(qk.S(v92Var.getContext(), yv1Var2.h, uleVar).a);
                    return;
                }
                s92 s92Var = v92Var.e;
                if (yv1Var2.getParentActivity() != null) {
                    bxb bxbVar = yv1Var2.e;
                    if (bxbVar != null && !qe2.y(13, bxbVar)) {
                        if (v92Var.a.f && yv1Var2.getParentActivity() != null && yv1Var2.fragmentView != null && yv1Var2.y8 != null) {
                            if (yv1Var2.H2 == null) {
                                an5 D4 = yv1Var2.D4(310.0f, 1, -1, false);
                                yv1Var2.H2 = D4;
                                D4.d = 4000L;
                            }
                            int i5 = yv1Var2.y8.ttl_period;
                            if (i5 > 86400) {
                                G2 = fj6.G(i5 / 86400, "Days", new Object[0]);
                            } else if (i5 >= 3600) {
                                G2 = fj6.G(i5 / 3600, "Hours", new Object[0]);
                            } else if (i5 >= 60) {
                                G2 = fj6.G(i5 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = fj6.G(i5, "Seconds", new Object[0]);
                            }
                            yv1Var2.H2.v(fj6.a0("AutoDeleteSetInfo", null, 2131753798, G2));
                            yv1Var2.H2.A(yv1Var2.t1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    dxb dxbVar = yv1Var2.y8;
                    l2d l2dVar = yv1Var2.z8;
                    if (l2dVar != null) {
                        i = l2dVar.ttl_period;
                    } else if (dxbVar != null) {
                        i = dxbVar.ttl_period;
                    } else {
                        i = 0;
                    }
                    c90 c90Var = new c90(v92Var.getContext(), null, new gj2(v92Var, r4, false, (byte) 17), true, 0, v92Var.h0);
                    c90Var.F(i);
                    t92 t92Var = new t92(v92Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) c90Var.b);
                    m8[] m8VarArr = {t92Var};
                    t92Var.e = true;
                    t92Var.c = (short) 220;
                    t92Var.setOutsideTouchable(true);
                    m8VarArr[0].setClippingEnabled(true);
                    m8VarArr[0].setAnimationStyle(2131755192);
                    m8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) c90Var.b).measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
                    m8VarArr[0].setInputMethodMode(2);
                    m8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    m8VarArr[0].showAtLocation(s92Var, 0, (int) (v92Var.getX() + s92Var.getX()), (int) s92Var.getY());
                    yv1Var2.F6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                bxb bxbVar2 = (bxb) obj;
                ba2 ba2Var = ((ca2) obj2).w;
                if (ba2Var != null) {
                    yp0 yp0Var = ((qp0) ba2Var).a;
                    yp0Var.W1.remove(bxbVar2);
                    yp0Var.b1(true, true);
                    return;
                }
                return;
            case 15:
                bb2 bb2Var = (bb2) obj2;
                Context context = (Context) obj;
                j75 j75Var = new j75(context, (ule) null);
                ((dz0) j75Var.b).w0 = false;
                LinearLayout j2 = y69.j(context, 1);
                bm5 bm5Var = new bm5(context, yle.h5, 23, 15, false, null);
                bm5Var.setHeight(47);
                bm5Var.setText(fj6.M0(2131752157, "ChatHistory"));
                j2.addView(bm5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, euh.o(-1, -2));
                oc9[] oc9VarArr = new oc9[2];
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    oc9 oc9Var = new oc9(context, true);
                    oc9VarArr[i6] = oc9Var;
                    oc9Var.setTag(Integer.valueOf(i6));
                    ane.R(oc9VarArr[i6], yle.L0(false), null, ane.M(yle.c6), null);
                    if (i6 == 0) {
                        oc9VarArr[i6].b(fj6.M0(2131752152, "ChatHistoryVisible"), fj6.M0(2131752151, "ChatHistoryVisibleInfo"), true, !bb2Var.O0);
                    } else if (qe2.T(bb2Var.B0)) {
                        oc9VarArr[i6].b(fj6.M0(2131752156, "ChatHistoryHidden"), fj6.M0(2131752155, "ChatHistoryHiddenInfo"), false, bb2Var.O0);
                    } else {
                        oc9VarArr[i6].b(fj6.M0(2131752156, "ChatHistoryHidden"), fj6.M0(2131752154, "ChatHistoryHiddenInfo2"), false, bb2Var.O0);
                    }
                    linearLayout.addView(oc9VarArr[i6], euh.o(-1, -2));
                    oc9VarArr[i6].setOnClickListener(new b0(bb2Var, oc9VarArr, j75Var, (byte) 22));
                    i6++;
                }
                dz0 dz0Var = (dz0) j75Var.b;
                dz0Var.Q = j2;
                bb2Var.showDialog(dz0Var);
                return;
            case 16:
                ((bb2) obj2).p0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                sb2 sb2Var = ((tb2) obj2).d;
                if (sb2Var != null) {
                    sb2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                sb2 sb2Var2 = ((t51) obj2).d;
                if (sb2Var2 != null) {
                    sb2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((mf2) obj2).p0((j75) obj, view);
                return;
            case 20:
                ig2 ig2Var = (ig2) obj2;
                yv1 yv1Var3 = (yv1) obj;
                if (ig2Var.o1 != null) {
                    ig2Var.o1 = null;
                    ig2Var.dismiss();
                    tg2.e(ig2Var.a).a(yv1Var3.a(), true, false);
                    return;
                }
                ig2Var.dismiss();
                return;
            case 21:
                zh2 zh2Var = (zh2) obj2;
                xzb xzbVar = (xzb) obj;
                l61 l61Var = zh2Var.T1;
                w61 w61Var2 = zh2Var.X1;
                if (!w61Var2.U) {
                    w61Var2.setLoading(true);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.bot = mk7.w1(zh2Var.a).s1(xzbVar.bot_id);
                    tLMethod2.recipients = l61Var.b();
                    ConnectionsManager.getInstance(zh2Var.a).sendRequest(tLMethod2, new dp0(zh2Var, xzbVar, l61Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                qo2 qo2Var = (qo2) obj2;
                Context context2 = (Context) obj;
                cz czVar = qo2Var.q1;
                switch (czVar.a) {
                    case 6:
                        z = czVar.b;
                        break;
                    default:
                        z = czVar.b;
                        break;
                }
                if (!z) {
                    cz czVar2 = qo2Var.q1;
                    switch (czVar2.a) {
                        case 6:
                            view2 = (jm8) czVar2.d;
                            break;
                        default:
                            view2 = (wkb) czVar2.d;
                            break;
                    }
                    Bitmap M3 = nm.M3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(M3.getWidth(), M3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    cz czVar3 = qo2Var.q1;
                    switch (czVar3.a) {
                        case 6:
                            n56 n56Var = ((jm8) czVar3.d).A0;
                            Matrix matrix = n56Var.getMatrix();
                            canvas.save();
                            canvas.translate(n56Var.getX(), n56Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) czVar3.c;
                            canvas.scale(n56Var.getWidth() / bitmap.getWidth(), n56Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(M3, 0.0f, 0.0f, (Paint) null);
                            M3.recycle();
                            fo2 fo2Var = new fo2(qo2Var, context2, createBitmap);
                            cz czVar4 = qo2Var.q1;
                            switch (czVar4.a) {
                                case 6:
                                    frameLayout = ((jm8) czVar4.d).I0;
                                    break;
                                default:
                                    frameLayout = ((wkb) czVar4.d).z0;
                                    break;
                            }
                            frameLayout.addView(fo2Var, euh.c(-1.0f, -1));
                            cz czVar5 = qo2Var.q1;
                            Objects.requireNonNull(czVar5);
                            fo2Var.setColorListener(new px(czVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(i63.f);
                            duration.addUpdateListener(new na6(fo2Var, (byte) 24));
                            duration.start();
                            cz czVar6 = qo2Var.q1;
                            switch (czVar6.a) {
                                case 6:
                                    czVar6.b = true;
                                    break;
                                default:
                                    czVar6.b = true;
                                    break;
                            }
                            qo2Var.dismiss();
                            return;
                        default:
                            l78 l78Var = ((wkb) czVar3.d).s0;
                            Matrix matrix2 = l78Var.getMatrix();
                            canvas.save();
                            canvas.translate(l78Var.getX(), l78Var.getY());
                            canvas.concat(matrix2);
                            l78Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((vp2) obj2).dismiss();
                return;
            case 24:
                cw2 cw2Var = (cw2) obj2;
                cw2Var.showDialog((dz0) qk.l(cw2Var.getParentActivity(), fj6.a0(null, null, 2131743091, faf.l((k2d) obj)), fj6.M0(2131743092, null), null, new ng2(cw2Var, (byte) 27), null, false, false, cw2Var.r).b);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                oy2 oy2Var = ((ly2) obj2).a;
                if (oy2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        my2 my2Var = oy2Var.l;
                        Object obj3 = oy2Var.W;
                        if (obj3 == null) {
                            obj3 = oy2Var.Z;
                        }
                        my2Var.p0(obj3, oy2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        my2 my2Var2 = oy2Var.l;
                        Object obj4 = oy2Var.W;
                        if (obj4 == null) {
                            obj4 = oy2Var.Z;
                        }
                        my2Var2.p0(obj4, oy2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        zz6 e0 = zz6.e0(oy2Var.r);
                        TLRPC.Document document3 = oy2Var.W;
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
                        z5c z5cVar2 = new z5c((byte) 0);
                        tLMethod3.id = z5cVar2;
                        z5cVar2.id = document3.id;
                        z5cVar2.access_hash = document3.access_hash;
                        byte[] bArr = document3.file_reference;
                        z5cVar2.file_reference = bArr;
                        if (bArr == null) {
                            z5cVar2.file_reference = new byte[0];
                        }
                        tLMethod3.unsave = true;
                        e0.getConnectionsManager().sendRequest(tLMethod3, new j04(e0, tLMethod3, (byte) 26));
                        e0.getMessagesStorage().a.b(new bx6(e0, document3, (byte) 0));
                        oy2Var.l.U1();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        zz6.e0(oy2Var.r).c(oy2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        mk7.w1(oy2Var.r).J4("gif", oy2Var.W);
                        oy2Var.l.U1();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = oy2Var.W;
                        ntb ntbVar = oy2Var.Z;
                        Object obj5 = oy2Var.b0;
                        my2 my2Var3 = oy2Var.l;
                        qk.I(oy2Var.w, my2Var3.a(), new yu(my2Var3, document4, ntbVar, obj5, (byte) 7), oy2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        my2 my2Var4 = oy2Var.l;
                        Object obj6 = oy2Var.W;
                        if (obj6 == null) {
                            obj6 = oy2Var.Z;
                        }
                        my2Var4.w1(obj6, oy2Var.b0);
                    }
                    oy2Var.d();
                    return;
                }
                return;
            case 26:
                u33 u33Var = (u33) obj2;
                u33Var.T1 = mk7.w1(u33Var.a).n1(dc7.G1((ukc) obj));
                u33Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                nm.g(((zie) obj).a.getText().toString());
                if (nm.H3()) {
                    Toast.makeText(context3, fj6.M0(2131743609, null), 0).show();
                    return;
                }
                return;
            case 28:
                i73 i73Var = (i73) obj2;
                String str = (String) obj;
                if (i73Var.b == null && (view3 = i73Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        i73Var.b = (EditText) findFocus;
                    }
                }
                if (i73Var.b != null) {
                    try {
                        i73Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = i73Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = i73Var.b.getText();
                    if (i73Var.b.getSelectionEnd() == i73Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + i73Var.b.getSelectionStart();
                    }
                    if (i73Var.b.getSelectionStart() != -1 && i73Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = i73Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), i73Var.b.getSelectionEnd(), str));
                        EditText editText3 = i73Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        i73Var.b.setText(str);
                        EditText editText4 = i73Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = i73Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                yh3 yh3Var = (yh3) obj2;
                xh3 xh3Var = (xh3) obj;
                yh3Var.O0();
                xh3Var.f = !xh3Var.f;
                xh3Var.j.R1.O(true);
                yh3Var.z0();
                return;
        }
    }

    public hd1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
