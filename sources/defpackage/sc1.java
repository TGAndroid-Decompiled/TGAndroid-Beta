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
public final class sc1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public sc1(f23 f23Var, Context context, bse bseVar) {
        this.a = (byte) 26;
        this.b = context;
        this.c = bseVar;
    }

    @Override
    public final void onClick(View view) {
        int[] iArr;
        String G;
        rc9 W;
        int b;
        int i;
        String G2;
        boolean z;
        View view2;
        FrameLayout frameLayout;
        int length;
        View view3;
        gg3 gg3Var;
        byte b2 = this.a;
        int i2 = 2;
        ?? r11 = 0;
        boolean z2 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                uc1 uc1Var = (uc1) obj2;
                w wVar = (w) obj;
                wx5 wx5Var = uc1Var.a1;
                if (wx5Var != null && wx5Var.G()) {
                    uc1Var.a1.v();
                    uc1Var.a1 = null;
                    return;
                }
                uc1Var.g1.f(true);
                wx5 I = wx5.I(wVar, new j63(), uc1Var.Y0);
                uc1Var.a1 = I;
                I.s = (short) 0;
                I.p(13, pm.M(200.0f), rf6.M0(2131743546, null));
                uc1Var.a1.k();
                for (int i3 : uc1Var.f1) {
                    if (i3 == 0) {
                        G = rf6.M0(2131743547, null);
                    } else if (i3 == Integer.MAX_VALUE) {
                        G = rf6.M0(2131743545, null);
                    } else {
                        G = rf6.G(i3, "Seconds", new Object[0]);
                    }
                    uc1Var.a1.b(0, G, new ze(uc1Var, i3, (byte) 11), false);
                    if (uc1Var.e1 == i3) {
                        uc1Var.a1.O();
                    }
                }
                uc1Var.a1.c0();
                return;
            case 1:
                iub iubVar = (iub) obj;
                ((sy0) obj2).dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(iubVar.bot_id));
                    return;
                }
                return;
            case 2:
                o10 o10Var = (o10) obj2;
                Runnable runnable = (Runnable) obj;
                yoa yoaVar = (yoa) o10Var.d;
                if (yoaVar.L) {
                    o10Var.w = runnable;
                    yoaVar.a(true);
                    return;
                }
                return;
            case 3:
                gk1 gk1Var = (gk1) obj2;
                t4b t4bVar = (t4b) obj;
                k61 k61Var = gk1Var.D0;
                if (view.isEnabled() && !k61Var.U) {
                    wj1 wj1Var = gk1Var.J0;
                    if (wj1Var == null || !wj1Var.U) {
                        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                        oj1 oj1Var = new oj1(gk1Var, twoStepVerificationActivity, (byte) 0);
                        twoStepVerificationActivity.c0 = (byte) 1;
                        twoStepVerificationActivity.e0 = oj1Var;
                        k61Var.setLoading(true);
                        twoStepVerificationActivity.E0(new pj1(gk1Var, t4bVar, twoStepVerificationActivity, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((wu1) obj2).V9((String) obj);
                return;
            case 5:
                ((wu1) obj2).W9((wx5) obj);
                return;
            case 6:
                bh2 bh2Var = (bh2) obj2;
                boolean z3 = !bh2Var.b();
                bh2Var.c(z3, true);
                ((AtomicBoolean) obj).set(z3);
                return;
            case 7:
                wu1 wu1Var = (wu1) obj2;
                cw6 mediaDataController = wu1Var.getMediaDataController();
                TLRPC.Document I0 = ((z77) obj).I0();
                if (I0 == null) {
                    mediaDataController.getClass();
                } else {
                    if (mediaDataController.D0.c(I0.id) == null) {
                        if (I0.size > gg7.w1(mediaDataController.currentAccount).r4.j1.f()) {
                            ws7.e().k(302, 4, rf6.a0("TooLargeError", null, 2131743454, new Object[0]), rf6.a0("ErrorRingtoneSizeTooBig", null, 2131751025, Integer.valueOf(gg7.w1(zhf.w0).r4.j1.f() / 1024)));
                        } else {
                            for (int i4 = 0; i4 < I0.attributes.size(); i4++) {
                                jvb jvbVar = I0.attributes.get(i4);
                                if ((jvbVar instanceof TLRPC.TL_documentAttributeAudio) && jvbVar.duration > gg7.w1(mediaDataController.currentAccount).r4.k1.f()) {
                                    ws7.e().k(302, 4, rf6.a0("TooLongError", null, 2131743453, new Object[0]), rf6.a0("ErrorRingtoneDurationTooLong", null, 2131751027, Integer.valueOf(gg7.w1(zhf.w0).r4.k1.f())));
                                }
                            }
                            ?? tLMethod = new TLMethod();
                            d1c d1cVar = new d1c((byte) 0);
                            tLMethod.id = d1cVar;
                            d1cVar.id = I0.id;
                            d1cVar.file_reference = I0.file_reference;
                            d1cVar.access_hash = I0.access_hash;
                            ConnectionsManager.getInstance(mediaDataController.currentAccount).sendRequest(tLMethod, new sy3(mediaDataController, I0, (byte) 27));
                        }
                    }
                    z2 = true;
                }
                if (z2) {
                    wu1Var.o6();
                    UndoView undoView = wu1Var.R3;
                    if (undoView != null) {
                        long j = wu1Var.q6;
                        int i5 = UndoView.m0;
                        undoView.j(83, j, new my(wu1Var, (byte) 1));
                    }
                }
                wu1Var.T5(true);
                return;
            case 8:
                ((wu1) obj2).b9((Context) obj);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (wue) obj, chatActivityEnterView.getContext());
                String M0 = rf6.M0(2131753989, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131753990, null);
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.j(rf6.M0(2131751521, null), new gw1(chatActivityEnterView));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 10:
                ((x42) obj2).k0((wue) obj);
                return;
            case 11:
                i72 i72Var = (i72) ((st) obj2).e;
                pve pveVar = i72Var.O;
                View I2 = pveVar.I((g72) obj);
                if (I2 == null) {
                    W = null;
                } else {
                    W = pveVar.W(I2);
                }
                if (W != null && (b = W.b() - i72Var.I0) >= 0 && b < i72Var.c0.length) {
                    i72Var.s0(b);
                    return;
                }
                return;
            case 12:
                o82 o82Var = (o82) obj2;
                wue wueVar = (wue) obj;
                wu1 wu1Var2 = o82Var.K;
                if (o82Var.a0) {
                    wu1Var2.showDialog(sk.S(o82Var.getContext(), wu1Var2.h, wueVar).a);
                    return;
                }
                l82 l82Var = o82Var.e;
                if (wu1Var2.getParentActivity() != null) {
                    iqb iqbVar = wu1Var2.e;
                    if (iqbVar != null && !gd2.y(13, iqbVar)) {
                        if (o82Var.a.f && wu1Var2.getParentActivity() != null && wu1Var2.fragmentView != null && wu1Var2.y8 != null) {
                            if (wu1Var2.H2 == null) {
                                wj5 D4 = wu1Var2.D4(310.0f, 1, -1, false);
                                wu1Var2.H2 = D4;
                                D4.d = 4000L;
                            }
                            int i6 = wu1Var2.y8.ttl_period;
                            if (i6 > 86400) {
                                G2 = rf6.G(i6 / 86400, "Days", new Object[0]);
                            } else if (i6 >= 3600) {
                                G2 = rf6.G(i6 / 3600, "Hours", new Object[0]);
                            } else if (i6 >= 60) {
                                G2 = rf6.G(i6 / 60, "Minutes", new Object[0]);
                            } else {
                                G2 = rf6.G(i6, "Seconds", new Object[0]);
                            }
                            wu1Var2.H2.v(rf6.a0("AutoDeleteSetInfo", null, 2131753798, G2));
                            wu1Var2.H2.A(wu1Var2.t1.getTimeItem(), true);
                            return;
                        }
                        return;
                    }
                    lqb lqbVar = wu1Var2.y8;
                    t8d t8dVar = wu1Var2.z8;
                    if (t8dVar != null) {
                        i = t8dVar.ttl_period;
                    } else if (lqbVar != null) {
                        i = lqbVar.ttl_period;
                    } else {
                        i = 0;
                    }
                    x80 x80Var = new x80(o82Var.getContext(), null, new uh2(o82Var, r4, (byte) 17), true, 0, o82Var.h0);
                    x80Var.L(i);
                    m82 m82Var = new m82(o82Var, (ActionBarPopupWindow$ActionBarPopupWindowLayout) x80Var.b);
                    o8[] o8VarArr = {m82Var};
                    m82Var.e = true;
                    m82Var.c = (short) 220;
                    m82Var.setOutsideTouchable(true);
                    o8VarArr[0].setClippingEnabled(true);
                    o8VarArr[0].setAnimationStyle(2131755192);
                    o8VarArr[0].setFocusable(true);
                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) x80Var.b).measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), Integer.MIN_VALUE));
                    o8VarArr[0].setInputMethodMode(2);
                    o8VarArr[0].getContentView().setFocusableInTouchMode(true);
                    o8VarArr[0].showAtLocation(l82Var, 0, (int) (o82Var.getX() + l82Var.getX()), (int) l82Var.getY());
                    wu1Var2.F6(false, true, 0.2f);
                    return;
                }
                return;
            case 13:
                iqb iqbVar2 = (iqb) obj;
                u82 u82Var = ((v82) obj2).w;
                if (u82Var != null) {
                    rp0 rp0Var = ((jp0) u82Var).a;
                    rp0Var.W1.remove(iqbVar2);
                    rp0Var.b1(true, true);
                    return;
                }
                return;
            case 14:
                u92 u92Var = (u92) obj2;
                Context context = (Context) obj;
                jt2 jt2Var = new jt2(context, (wue) null);
                Object obj3 = jt2Var.b;
                ((sy0) obj3).w0 = false;
                LinearLayout j2 = dd8.j(context, 1);
                xi5 xi5Var = new xi5(context, ave.h5, 23, 15, false, null);
                xi5Var.setHeight(47);
                xi5Var.setText(rf6.M0(2131752157, "ChatHistory"));
                j2.addView(xi5Var);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                j2.addView(linearLayout, g2i.o(-1, -2));
                g79[] g79VarArr = new g79[2];
                int i7 = 0;
                while (i7 < i2) {
                    g79 g79Var = new g79(context, true);
                    g79VarArr[i7] = g79Var;
                    g79Var.setTag(Integer.valueOf(i7));
                    bwe.R(g79VarArr[i7], ave.L0(false), r11, bwe.M(ave.c6), r11);
                    if (i7 == 0) {
                        g79VarArr[i7].b(rf6.M0(2131752152, "ChatHistoryVisible"), rf6.M0(2131752151, "ChatHistoryVisibleInfo"), true, !u92Var.O0);
                    } else if (gd2.T(u92Var.B0)) {
                        g79VarArr[i7].b(rf6.M0(2131752156, "ChatHistoryHidden"), rf6.M0(2131752155, "ChatHistoryHiddenInfo"), false, u92Var.O0);
                    } else {
                        g79VarArr[i7].b(rf6.M0(2131752156, "ChatHistoryHidden"), rf6.M0(2131752154, "ChatHistoryHiddenInfo2"), false, u92Var.O0);
                    }
                    linearLayout.addView(g79VarArr[i7], g2i.o(-1, -2));
                    g79VarArr[i7].setOnClickListener(new b0(u92Var, g79VarArr, jt2Var, (byte) 22));
                    i7++;
                    i2 = 2;
                    r11 = 0;
                }
                sy0 sy0Var = (sy0) obj3;
                sy0Var.Q = j2;
                u92Var.showDialog(sy0Var);
                return;
            case 15:
                ((u92) obj2).o0((FrameLayout) obj, view);
                return;
            case 16:
                TLRPC.Document document = (TLRPC.Document) obj;
                ka2 ka2Var = ((la2) obj2).d;
                if (ka2Var != null) {
                    ka2Var.c(document);
                    return;
                }
                return;
            case 17:
                TLRPC.Document document2 = (TLRPC.Document) obj;
                ka2 ka2Var2 = ((h51) obj2).d;
                if (ka2Var2 != null) {
                    ka2Var2.c(document2);
                    return;
                }
                return;
            case 18:
                ((ce2) obj2).o0((jt2) obj, view);
                return;
            case 19:
                we2 we2Var = (we2) obj2;
                wu1 wu1Var3 = (wu1) obj;
                if (we2Var.o1 != null) {
                    we2Var.o1 = null;
                    we2Var.dismiss();
                    gf2.e(we2Var.a).a(wu1Var3.a(), true, false);
                    return;
                }
                we2Var.dismiss();
                return;
            case 20:
                mg2 mg2Var = (mg2) obj2;
                hub hubVar = (hub) obj;
                z51 z51Var = mg2Var.T1;
                k61 k61Var2 = mg2Var.X1;
                if (!k61Var2.U) {
                    k61Var2.setLoading(true);
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.bot = gg7.w1(mg2Var.a).s1(hubVar.bot_id);
                    tLMethod2.recipients = z51Var.b();
                    ConnectionsManager.getInstance(mg2Var.a).sendRequest(tLMethod2, new wo0(mg2Var, hubVar, z51Var.c(), (byte) 19));
                    return;
                }
                return;
            case 21:
                cn2 cn2Var = (cn2) obj2;
                Context context2 = (Context) obj;
                yy yyVar = cn2Var.q1;
                switch (yyVar.a) {
                    case 7:
                        z = yyVar.b;
                        break;
                    default:
                        z = yyVar.b;
                        break;
                }
                if (!z) {
                    yy yyVar2 = cn2Var.q1;
                    switch (yyVar2.a) {
                        case 7:
                            view2 = (oh8) yyVar2.d;
                            break;
                        default:
                            view2 = (sdb) yyVar2.d;
                            break;
                    }
                    Bitmap M3 = pm.M3(view2);
                    Bitmap createBitmap = Bitmap.createBitmap(M3.getWidth(), M3.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(-16777216);
                    yy yyVar3 = cn2Var.q1;
                    switch (yyVar3.a) {
                        case 7:
                            c26 c26Var = ((oh8) yyVar3.d).A0;
                            Matrix matrix = c26Var.getMatrix();
                            canvas.save();
                            canvas.translate(c26Var.getX(), c26Var.getY());
                            canvas.concat(matrix);
                            Bitmap bitmap = (Bitmap) yyVar3.c;
                            canvas.scale(c26Var.getWidth() / bitmap.getWidth(), c26Var.getHeight() / bitmap.getHeight(), 0.0f, 0.0f);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            canvas.drawBitmap(M3, 0.0f, 0.0f, (Paint) null);
                            M3.recycle();
                            rm2 rm2Var = new rm2(cn2Var, context2, createBitmap);
                            yy yyVar4 = cn2Var.q1;
                            switch (yyVar4.a) {
                                case 7:
                                    frameLayout = ((oh8) yyVar4.d).I0;
                                    break;
                                default:
                                    frameLayout = ((sdb) yyVar4.d).z0;
                                    break;
                            }
                            frameLayout.addView(rm2Var, g2i.c(-1.0f, -1));
                            yy yyVar5 = cn2Var.q1;
                            Objects.requireNonNull(yyVar5);
                            rm2Var.setColorListener(new lx(yyVar5, (byte) 7));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                            duration.setInterpolator(t43.f);
                            duration.addUpdateListener(new c76(rm2Var, (byte) 24));
                            duration.start();
                            yy yyVar6 = cn2Var.q1;
                            switch (yyVar6.a) {
                                case 7:
                                    yyVar6.b = true;
                                    break;
                                default:
                                    yyVar6.b = true;
                                    break;
                            }
                            cn2Var.dismiss();
                            return;
                        default:
                            b38 b38Var = ((sdb) yyVar3.d).s0;
                            Matrix matrix2 = b38Var.getMatrix();
                            canvas.save();
                            canvas.translate(b38Var.getX(), b38Var.getY());
                            canvas.concat(matrix2);
                            b38Var.getWidth();
                            throw null;
                    }
                }
                return;
            case 22:
                ((Runnable) obj).run();
                ((ho2) obj2).dismiss();
                return;
            case 23:
                nu2 nu2Var = (nu2) obj2;
                nu2Var.showDialog((sy0) sk.l(nu2Var.getParentActivity(), rf6.a0(null, null, 2131743089, iif.l((s8d) obj)), rf6.M0(2131743090, null), null, new af2(nu2Var, (byte) 27), null, false, false, nu2Var.r).b);
                return;
            case 24:
                ArrayList arrayList = (ArrayList) obj;
                zw2 zw2Var = ((ww2) obj2).a;
                if (zw2Var.w != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    if (((Integer) arrayList.get(intValue)).intValue() == 0) {
                        xw2 xw2Var = zw2Var.l;
                        Object obj4 = zw2Var.W;
                        if (obj4 == null) {
                            obj4 = zw2Var.Z;
                        }
                        xw2Var.o0(obj4, zw2Var.b0, true, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                        xw2 xw2Var2 = zw2Var.l;
                        Object obj5 = zw2Var.W;
                        if (obj5 == null) {
                            obj5 = zw2Var.Z;
                        }
                        xw2Var2.o0(obj5, zw2Var.b0, false, 0, 0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                        cw6 e0 = cw6.e0(zw2Var.r);
                        TLRPC.Document document3 = zw2Var.W;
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
                        d1c d1cVar2 = new d1c((byte) 0);
                        tLMethod3.id = d1cVar2;
                        d1cVar2.id = document3.id;
                        d1cVar2.access_hash = document3.access_hash;
                        byte[] bArr = document3.file_reference;
                        d1cVar2.file_reference = bArr;
                        if (bArr == null) {
                            d1cVar2.file_reference = new byte[0];
                        }
                        tLMethod3.unsave = true;
                        e0.getConnectionsManager().sendRequest(tLMethod3, new sy3(e0, tLMethod3, (byte) 26));
                        e0.getMessagesStorage().a.b(new ct6(e0, document3, (byte) 0));
                        zw2Var.l.O1();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                        cw6.e0(zw2Var.r).c(zw2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                        gg7.w1(zw2Var.r).J4("gif", zw2Var.W);
                        zw2Var.l.O1();
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                        TLRPC.Document document4 = zw2Var.W;
                        pmb pmbVar = zw2Var.Z;
                        Object obj6 = zw2Var.b0;
                        xw2 xw2Var3 = zw2Var.l;
                        sk.I(zw2Var.w, xw2Var3.a(), new zu(xw2Var3, document4, pmbVar, obj6, (byte) 7), zw2Var.c0);
                    } else if (((Integer) arrayList.get(intValue)).intValue() == 11) {
                        xw2 xw2Var4 = zw2Var.l;
                        Object obj7 = zw2Var.W;
                        if (obj7 == null) {
                            obj7 = zw2Var.Z;
                        }
                        xw2Var4.o1(obj7, zw2Var.b0);
                    }
                    zw2Var.d();
                    return;
                }
                return;
            case 25:
                g23 g23Var = (g23) obj2;
                g23Var.T1 = gg7.w1(g23Var.a).n1(z77.G1((bnc) obj));
                g23Var.dismiss();
                return;
            case 26:
                Context context3 = (Context) obj2;
                pm.g(((bse) obj).a.getText().toString());
                if (pm.H3()) {
                    Toast.makeText(context3, rf6.M0(2131743607, null), 0).show();
                    return;
                }
                return;
            case 27:
                s53 s53Var = (s53) obj2;
                String str = (String) obj;
                if (s53Var.b == null && (view3 = s53Var.d) != null) {
                    View findFocus = view3.findFocus();
                    if (findFocus instanceof EditText) {
                        s53Var.b = (EditText) findFocus;
                    }
                }
                if (s53Var.b != null) {
                    try {
                        s53Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    EditText editText = s53Var.b;
                    if (editText instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText).w(true, false);
                    }
                    Editable text = s53Var.b.getText();
                    if (s53Var.b.getSelectionEnd() == s53Var.b.length()) {
                        length = -1;
                    } else {
                        length = str.length() + s53Var.b.getSelectionStart();
                    }
                    if (s53Var.b.getSelectionStart() != -1 && s53Var.b.getSelectionEnd() != -1) {
                        EditText editText2 = s53Var.b;
                        editText2.setText(text.replace(editText2.getSelectionStart(), s53Var.b.getSelectionEnd(), str));
                        EditText editText3 = s53Var.b;
                        if (length == -1) {
                            length = editText3.length();
                        }
                        editText3.setSelection(length);
                    } else {
                        s53Var.b.setText(str);
                        EditText editText4 = s53Var.b;
                        editText4.setSelection(editText4.length());
                    }
                    EditText editText5 = s53Var.b;
                    if (editText5 instanceof EditTextBoldCursor) {
                        ((EditTextBoldCursor) editText5).w(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                gg3 gg3Var2 = (gg3) obj2;
                fg3 fg3Var = (fg3) obj;
                gg3Var2.O0();
                fg3Var.f = !fg3Var.f;
                fg3Var.j.R1.O(true);
                gg3Var2.y0();
                return;
            default:
                ((gg3) obj2).v2 = !gg3Var.v2;
                ((kgf) obj).O(true);
                return;
        }
    }

    public sc1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
