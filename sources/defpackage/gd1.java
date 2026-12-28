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
public final class gd1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public gd1(s33 s33Var, Context context, dge dgeVar) {
        this.a = (byte) 27;
        this.b = context;
        this.c = dgeVar;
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
        kg9 kg9Var = null;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                id1 id1Var = (id1) obj2;
                w wVar = (w) obj;
                g16 g16Var = id1Var.a1;
                if (g16Var != null && g16Var.G()) {
                    id1Var.a1.v();
                    id1Var.a1 = null;
                    return;
                }
                id1Var.g1.f(true);
                g16 I = g16.I(wVar, new x73(), id1Var.Y0);
                id1Var.a1 = I;
                I.s = (short) 0;
                I.p(13, nm.M(200.0f), ki6.M0(2131743582, null));
                id1Var.a1.k();
                for (int i2 : id1Var.f1) {
                    if (i2 == 0) {
                        G = ki6.M0(2131743583, null);
                    } else if (i2 == Integer.MAX_VALUE) {
                        G = ki6.M0(2131743581, null);
                    } else {
                        G = ki6.G(i2, "Seconds", new Object[0]);
                    }
                    id1Var.a1.b(0, G, new xe(id1Var, i2, (byte) 11), false);
                    if (id1Var.e1 == i2) {
                        id1Var.a1.O();
                    }
                }
                id1Var.a1.c0();
                return;
            case 1:
                qxb qxbVar = (qxb) obj;
                ((dz0) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(qxbVar.bot_id));
                    return;
                }
                return;
            case 2:
                t10 t10Var = (t10) obj2;
                Runnable runnable = (Runnable) obj;
                vta vtaVar = (vta) t10Var.d;
                if (vtaVar.L) {
                    t10Var.w = runnable;
                    vtaVar.a(true);
                    return;
                }
                return;
            case 3:
                yk1 yk1Var = (yk1) obj2;
                z9b z9bVar = (z9b) obj;
                v61 v61Var = yk1Var.D0;
                if (view.isEnabled() && !v61Var.U) {
                    nk1 nk1Var = yk1Var.J0;
                    if (nk1Var == null || !nk1Var.U) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        fk1 fk1Var = new fk1(yk1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = fk1Var;
                        v61Var.setLoading(true);
                        twoStepVerificationActivity.F0(new gk1(yk1Var, z9bVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                e21.u((Context) obj2, ((TL_stats.TL_broadcastRevenueTransactionWithdrawal) obj).transaction_url);
                return;
            case 5:
                ((yv1) obj2).V9((String) obj);
                return;
            case 6:
                ((yv1) obj2).W9((g16) obj);
                return;
            case 7:
                ni2 ni2Var = (ni2) obj2;
                boolean z3 = !ni2Var.b();
                ni2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 8:
                yv1 yv1Var = (yv1) obj2;
                sy6 mediaDataController = yv1Var.getMediaDataController();
                TLRPC.Document I0 = ((xa7) obj).I0();
                if (I0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.D0.c(I0.id) == null) {
                        if (I0.size > gj7.w1(mediaDataController.currentAccount).r4.h1.f()) {
                            yv7.e().k(302, 4, ki6.a0("TooLargeError", null, 2131743490, new Object[0]), ki6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(gj7.w1(b6f.w0).r4.h1.f() / 1024)));
                        } else {
                            for (int i3 = 0; i3 < I0.attributes.size(); i3++) {
                                TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i3);
                                if ((documentAttribute instanceof TLRPC.TL_documentAttributeAudio) && documentAttribute.duration > gj7.w1(mediaDataController.currentAccount).r4.i1.f()) {
                                    yv7.e().k(302, 4, ki6.a0("TooLongError", null, 2131743489, new Object[0]), ki6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(gj7.w1(b6f.w0).r4.i1.f())));
                                }
                            }
                            ?? tLMethod = new TLMethod();
                            i3c i3cVar = new i3c((byte) 0);
                            tLMethod.id = i3cVar;
                            i3cVar.id = I0.id;
                            i3cVar.file_reference = I0.file_reference;
                            i3cVar.access_hash = I0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(tLMethod, new i04(mediaDataController, I0, (byte) 26));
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
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (wie) obj, chatActivityEnterView.getContext());
                String M0 = ki6.M0(2131753989, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131753990, null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131751521, null), new ix1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 11:
                ((a62) obj2).l0((wie) obj);
                return;
            case 12:
                o82 o82Var = (o82) ((m82) obj2).e;
                qje qjeVar = o82Var.O;
                View I2 = qjeVar.I((l82) obj);
                if (I2 != null) {
                    kg9Var = qjeVar.W(I2);
                }
                if (kg9Var != null && (b = kg9Var.b() - o82Var.I0) >= 0 && b < o82Var.c0.length) {
                    o82Var.t0(b);
                    return;
                }
                return;
            case 13:
                u92 u92Var = (u92) obj2;
                wie wieVar = (wie) obj;
                yv1 yv1Var2 = u92Var.K;
                if (u92Var.a0) {
                    yv1Var2.showDialog(qk.S(u92Var.getContext(), yv1Var2.h, wieVar).a);
                    return;
                }
                r92 r92Var = u92Var.e;
                if (yv1Var2.getParentActivity() != null) {
                    tub tubVar = yv1Var2.e;
                    if (tubVar != null && !pe2.y(13, tubVar)) {
                        if (u92Var.a.f && yv1Var2.getParentActivity() != null && yv1Var2.fragmentView != null && yv1Var2.y8 != null) {
                            if (yv1Var2.H2 == null) {
                                ym5 D4 = yv1Var2.D4(310.0f, 1, -1, false);
                                yv1Var2.H2 = D4;
                                D4.d = 4000L;
                            }
                            int i5 = yv1Var2.y8.ttl_period;
                            if (i5 > 86400) {
                                G2 = ki6.G(i5 / 86400, "Days", new Object[0]);
                            } else if (i5 >= 3600) {
                                G2 = ki6.G(i5 / 3600, "Hours", new Object[0]);
                            } else if (i5 >= 60) {
                                G2 = ki6.G(i5 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = ki6.G(i5, "Seconds", new Object[0]);
                            }
                            yv1Var2.H2.v(ki6.a0("AutoDeleteSetInfo", null, 2131753798, G2));
                            yv1Var2.H2.A(yv1Var2.t1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    vub vubVar = yv1Var2.y8;
                    rzc rzcVar = yv1Var2.z8;
                    if (rzcVar != null) {
                        i = rzcVar.ttl_period;
                    } else if (vubVar != null) {
                        i = vubVar.ttl_period;
                    } else {
                        i = 0;
                    }
                    c90 c90Var = new c90(u92Var.getContext(), null, new fj2(u92Var, r4, false, (byte) 17), true, 0, u92Var.h0);
                    c90Var.F(i);
                    s92 s92Var = new s92(u92Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) c90Var.b);
                    m8[] m8VarArr = {s92Var};
                    s92Var.e = true;
                    s92Var.c = (short) 220;
                    s92Var.setOutsideTouchable(true);
                    m8VarArr[0].setClippingEnabled(true);
                    m8VarArr[0].setAnimationStyle(2131755192);
                    m8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) c90Var.b).measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
                    m8VarArr[0].setInputMethodMode(2);
                    m8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    m8VarArr[0].showAtLocation(r92Var, 0, (int) (u92Var.getX() + r92Var.getX()), (int) r92Var.getY());
                    yv1Var2.F6(false, true, 0.2f);
                    return;
                }
                return;
            case 14:
                tub tubVar2 = (tub) obj;
                aa2 aa2Var = ((ba2) obj2).w;
                if (aa2Var != null) {
                    yp0 yp0Var = ((qp0) aa2Var).a;
                    yp0Var.W1.remove(tubVar2);
                    yp0Var.b1(true, true);
                    return;
                }
                return;
            case 15:
                ab2 ab2Var = (ab2) obj2;
                Context context = (Context) obj;
                i75 i75Var = new i75(context, (wie) null);
                ((dz0) i75Var.b).w0 = false;
                LinearLayout j2 = g59.j(context, 1);
                zl5 zl5Var = new zl5(context, aje.h5, 23, 15, false, null);
                zl5Var.setHeight(47);
                zl5Var.setText(ki6.M0(2131752157, "ChatHistory"));
                j2.addView(zl5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, nqh.o(-1, -2));
                va9[] va9VarArr = new va9[2];
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    va9 va9Var = new va9(context, true);
                    va9VarArr[i6] = va9Var;
                    va9Var.setTag(Integer.valueOf(i6));
                    cke.R(va9VarArr[i6], aje.L0(false), null, cke.M(aje.c6), null);
                    if (i6 == 0) {
                        va9VarArr[i6].b(ki6.M0(2131752152, "ChatHistoryVisible"), ki6.M0(2131752151, "ChatHistoryVisibleInfo"), true, !ab2Var.O0);
                    } else if (pe2.T(ab2Var.B0)) {
                        va9VarArr[i6].b(ki6.M0(2131752156, "ChatHistoryHidden"), ki6.M0(2131752155, "ChatHistoryHiddenInfo"), false, ab2Var.O0);
                    } else {
                        va9VarArr[i6].b(ki6.M0(2131752156, "ChatHistoryHidden"), ki6.M0(2131752154, "ChatHistoryHiddenInfo2"), false, ab2Var.O0);
                    }
                    linearLayout.addView(va9VarArr[i6], nqh.o(-1, -2));
                    va9VarArr[i6].setOnClickListener(new b0(ab2Var, va9VarArr, i75Var, (byte) 22));
                    i6++;
                }
                dz0 dz0Var = (dz0) i75Var.b;
                dz0Var.Q = j2;
                ab2Var.showDialog(dz0Var);
                return;
            case 16:
                ((ab2) obj2).p0((FrameLayout) obj, view);
                return;
            case 17:
                TLRPC.Document document = (TLRPC.Document) obj;
                rb2 rb2Var = ((sb2) obj2).d;
                if (rb2Var != null) {
                    rb2Var.a(document);
                    return;
                }
                return;
            case 18:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                rb2 rb2Var2 = ((s51) obj2).d;
                if (rb2Var2 != null) {
                    rb2Var2.a(document2);
                    return;
                }
                return;
            case 19:
                ((lf2) obj2).p0((i75) obj, view);
                return;
            case 20:
                hg2 hg2Var = (hg2) obj2;
                yv1 yv1Var3 = (yv1) obj;
                if (hg2Var.o1 != null) {
                    hg2Var.o1 = null;
                    hg2Var.dismiss();
                    sg2.e(hg2Var.a).a(yv1Var3.a(), true, false);
                    return;
                }
                hg2Var.dismiss();
                return;
            case 21:
                yh2 yh2Var = (yh2) obj2;
                pxb pxbVar = (pxb) obj;
                k61 k61Var = yh2Var.T1;
                v61 v61Var2 = yh2Var.X1;
                if (!v61Var2.U) {
                    v61Var2.setLoading(true);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.bot = gj7.w1(yh2Var.a).s1(pxbVar.bot_id);
                    tLMethod2.recipients = k61Var.b();
                    ConnectionsManager.getInstance(yh2Var.a).sendRequest(tLMethod2, new dp0(yh2Var, pxbVar, k61Var.c(), (byte) 19));
                    return;
                }
                return;
            case 22:
                po2 po2Var = (po2) obj2;
                Context context2 = (Context) obj;
                cz czVar = po2Var.q1;
                switch (czVar.a) {
                    case 6:
                        z = czVar.b;
                        break;
                    default:
                        z = czVar.b;
                        break;
                }
                if (!z) {
                    cz czVar2 = po2Var.q1;
                    switch (czVar2.a) {
                        case 6:
                            view2 = (rk8) czVar2.d;
                            break;
                        default:
                            view2 = (bjb) czVar2.d;
                            break;
                    }
                    Bitmap M3 = nm.M3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(M3.getWidth(), M3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    cz czVar3 = po2Var.q1;
                    switch (czVar3.a) {
                        case 6:
                            m56 m56Var = ((rk8) czVar3.d).A0;
                            Matrix matrix = m56Var.getMatrix();
                            canvas.save();
                            canvas.translate(m56Var.getX(), m56Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) czVar3.c;
                            canvas.scale(m56Var.getWidth() / bitmap.getWidth(), m56Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(M3, 0.0f, 0.0f, (Paint) null);
                            M3.recycle();
                            eo2 eo2Var = new eo2(po2Var, context2, createBitmap);
                            cz czVar4 = po2Var.q1;
                            switch (czVar4.a) {
                                case 6:
                                    frameLayout = ((rk8) czVar4.d).I0;
                                    break;
                                default:
                                    frameLayout = ((bjb) czVar4.d).z0;
                                    break;
                            }
                            frameLayout.addView(eo2Var, nqh.c(-1.0f, -1));
                            cz czVar5 = po2Var.q1;
                            Objects.requireNonNull(czVar5);
                            eo2Var.setColorListener(new px(czVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(h63.f);
                            duration.addUpdateListener(new ja6(eo2Var, (byte) 24));
                            duration.start();
                            cz czVar6 = po2Var.q1;
                            switch (czVar6.a) {
                                case 6:
                                    czVar6.b = true;
                                    break;
                                default:
                                    czVar6.b = true;
                                    break;
                            }
                            po2Var.dismiss();
                            return;
                        default:
                            t58 t58Var = ((bjb) czVar3.d).s0;
                            Matrix matrix2 = t58Var.getMatrix();
                            canvas.save();
                            canvas.translate(t58Var.getX(), t58Var.getY());
                            canvas.concat(matrix2);
                            t58Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 23:
                ((Runnable) obj).run();
                ((up2) obj2).dismiss();
                return;
            case 24:
                bw2 bw2Var = (bw2) obj2;
                bw2Var.showDialog((dz0) qk.l(bw2Var.getParentActivity(), ki6.a0(null, null, 2131743125, n6f.l((qzc) obj)), ki6.M0(2131743126, null), null, new mg2(bw2Var, (byte) 27), null, false, false, bw2Var.r).b);
                return;
            case 25:
                ArrayList arrayList = (ArrayList) obj;
                my2 my2Var = ((jy2) obj2).a;
                if (my2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        ky2 ky2Var = my2Var.l;
                        Object obj3 = my2Var.W;
                        if (obj3 == null) {
                            obj3 = my2Var.Z;
                        }
                        ky2Var.q0(obj3, my2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        ky2 ky2Var2 = my2Var.l;
                        Object obj4 = my2Var.W;
                        if (obj4 == null) {
                            obj4 = my2Var.Z;
                        }
                        ky2Var2.q0(obj4, my2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        sy6 e0 = sy6.e0(my2Var.r);
                        TLRPC.Document document3 = my2Var.W;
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
                        i3c i3cVar2 = new i3c((byte) 0);
                        tLMethod3.id = i3cVar2;
                        i3cVar2.id = document3.id;
                        i3cVar2.access_hash = document3.access_hash;
                        byte[] bArr = document3.file_reference;
                        i3cVar2.file_reference = bArr;
                        if (bArr == null) {
                            i3cVar2.file_reference = new byte[0];
                        }
                        tLMethod3.unsave = true;
                        e0.getConnectionsManager().sendRequest(tLMethod3, new i04(e0, tLMethod3, (byte) 25));
                        e0.getMessagesStorage().a.b(new vv6(e0, document3, (byte) 0));
                        my2Var.l.T1();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        sy6.e0(my2Var.r).c(my2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        gj7.w1(my2Var.r).L4("gif", my2Var.W);
                        my2Var.l.T1();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = my2Var.W;
                        frb frbVar = my2Var.Z;
                        Object obj5 = my2Var.b0;
                        ky2 ky2Var3 = my2Var.l;
                        qk.I(my2Var.w, ky2Var3.a(), new yu(ky2Var3, document4, frbVar, obj5, (byte) 7), my2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        ky2 ky2Var4 = my2Var.l;
                        Object obj6 = my2Var.W;
                        if (obj6 == null) {
                            obj6 = my2Var.Z;
                        }
                        ky2Var4.w1(obj6, my2Var.b0);
                    }
                    my2Var.d();
                    return;
                }
                return;
            case 26:
                t33 t33Var = (t33) obj2;
                t33Var.T1 = gj7.w1(t33Var.a).n1(xa7.G1((cic) obj));
                t33Var.dismiss();
                return;
            case 27:
                Context context3 = (Context) obj2;
                nm.g(((dge) obj).a.getText().toString());
                if (nm.H3()) {
                    Toast.makeText(context3, ki6.M0(2131743643, null), 0).show();
                    return;
                }
                return;
            case 28:
                h73 h73Var = (h73) obj2;
                String str = (String) obj;
                if (h73Var.b == null && (view3 = h73Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        h73Var.b = (EditText) findFocus;
                    }
                }
                if (h73Var.b != null) {
                    try {
                        h73Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = h73Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = h73Var.b.getText();
                    if (h73Var.b.getSelectionEnd() == h73Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + h73Var.b.getSelectionStart();
                    }
                    if (h73Var.b.getSelectionStart() != -1 && h73Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = h73Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), h73Var.b.getSelectionEnd(), str));
                        EditText editText3 = h73Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        h73Var.b.setText(str);
                        EditText editText4 = h73Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = h73Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            default:
                xh3 xh3Var = (xh3) obj2;
                wh3 wh3Var = (wh3) obj;
                xh3Var.O0();
                wh3Var.f = !wh3Var.f;
                wh3Var.j.R1.O(true);
                xh3Var.z0();
                return;
        }
    }

    public gd1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
