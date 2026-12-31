package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.l;
public final class rv1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public rv1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.s9;
        SharedPreferences.Editor edit = gg7.w1(chatActivityEnterView.U).d4.edit();
        if (gl0.e(chatActivityEnterView.H3.z8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (gg7.w1(chatActivityEnterView.U).r4.U0.f && gg7.w1(chatActivityEnterView.U).r4.T0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        t8d c2 = gg7.w1(chatActivityEnterView.U).c2(zhf.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().z8 == null || !chatActivityEnterView.getParentFragment().z8.display_gifts_button) && (c2 == null || !c2.display_gifts_button)) {
            pm.W3(chatActivityEnterView.C2, false);
        }
        s8d h = chatActivityEnterView.getParentFragment().h();
        if (h == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().z8 != null && gl0.d(chatActivityEnterView.getParentFragment().z8.birthday)) {
            z = true;
        } else {
            z = false;
        }
        bf bfVar = new bf(3, null, chatActivityEnterView.getContext());
        bfVar.r(200L);
        bfVar.setOnCancelListener(new mu0(chatActivityEnterView, fp0.l(chatActivityEnterView.U, null, new vv1(chatActivityEnterView, bfVar, h, z, (byte) 0)), (byte) 3));
    }

    @Override
    public final void onClick(View view) {
        ChatActivityEnterView.RecordCircle recordCircle;
        bnc bncVar;
        int i;
        int i2;
        int i3;
        int i4;
        byte b;
        char c;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        FrameLayout frameLayout;
        float f;
        ny1 ny1Var;
        ux1 ux1Var;
        String str;
        ma9 ma9Var;
        d79 d79Var;
        boolean z4;
        float f2;
        float f3;
        float f4;
        int i6;
        int i7;
        int i8;
        float f5;
        float f6;
        float f7;
        lwf lwfVar;
        vy1 vy1Var;
        byte b2 = this.a;
        bnc bncVar2 = null;
        int i9 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f8 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.l0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.k0();
                    xo3 xo3Var = chatActivityEnterView.m1;
                    if (xo3Var != null && xo3Var.s()) {
                        xo3 xo3Var2 = chatActivityEnterView.m1;
                        if (xo3Var2.s0 && xo3Var2.s()) {
                            xo3Var2.w();
                        }
                    } else {
                        xo3 xo3Var3 = chatActivityEnterView.m1;
                        if (xo3Var3 != null && xo3Var3.r()) {
                            ux1 ux1Var2 = chatActivityEnterView.I0;
                            if (ux1Var2 != null) {
                                ux1Var2.setText("");
                            }
                            chatActivityEnterView.m1.n();
                        }
                    }
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.x3 = false;
                        chatActivityEnterView.a2 = 0L;
                        chatActivityEnterView.L2(2, true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f9 = ChatActivityEnterView.s9;
                kb kbVar = chatActivityEnterView.b0;
                if ((kbVar == null || !kbVar.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.z0();
                    return;
                }
                return;
            case 2:
                float f10 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                wu1 wu1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.o9 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.a1()) {
                    chatActivityEnterView2.v0 = new jv1(chatActivityEnterView2, (byte) 19);
                    if (chatActivityEnterView2.o9) {
                        chatActivityEnterView2.S0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.S0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.r() > pm.M(20.0f)) {
                    int q0 = chatActivityEnterView2.R3.q0();
                    int r = chatActivityEnterView2.R3.r();
                    if (r <= pm.M(20.0f)) {
                        q0 += r;
                    }
                    if (chatActivityEnterView2.a1) {
                        q0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (q0 < pm.M(200.0f)) {
                        chatActivityEnterView2.y0 = new jv1(chatActivityEnterView2, (byte) 20);
                        chatActivityEnterView2.W();
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.L() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    kx1 kx1Var = chatActivityEnterView2.u0;
                    if (kx1Var != null) {
                        kx1Var.e = false;
                        kx1Var.l(new ata[0]);
                        return;
                    }
                    gg7 w1 = gg7.w1(chatActivityEnterView2.U);
                    if (chatActivityEnterView2.o9) {
                        bncVar = chatActivityEnterView2.R3.t();
                    } else {
                        gg7.w1(chatActivityEnterView2.U).O0(Long.valueOf(-chatActivityEnterView2.I3));
                        lqb P0 = gg7.w1(chatActivityEnterView2.U).P0(-chatActivityEnterView2.I3);
                        if (P0 != null) {
                            bncVar2 = P0.default_send_as;
                        }
                        bnc bncVar3 = bncVar2;
                        bncVar2 = P0;
                        bncVar = bncVar3;
                    }
                    if (bncVar == null && chatActivityEnterView2.R3.L() != null && !chatActivityEnterView2.R3.L().peers.isEmpty()) {
                        bncVar = chatActivityEnterView2.R3.L().peers.get(0).peer;
                    }
                    bnc bncVar4 = bncVar;
                    boolean V = gd2.V(w1.O0(Long.valueOf(-chatActivityEnterView2.I3)));
                    if (chatActivityEnterView2.o9) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        wu1Var.getParentLayout().getOverlayContainerView();
                    }
                    kx1 kx1Var2 = new kx1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, w1, V, bncVar4, chatActivityEnterView2.R3.L(), new cg(chatActivityEnterView2, bncVar2, w1, (byte) 19), chatActivityEnterView2.N4);
                    chatActivityEnterView2.u0 = kx1Var2;
                    kx1Var2.e = true;
                    kx1Var2.c = (short) 220;
                    kx1Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.u0.setClippingEnabled(true);
                    chatActivityEnterView2.u0.setFocusable(true);
                    chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.u0.setInputMethodMode(2);
                    chatActivityEnterView2.u0.setSoftInputMode(0);
                    chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.u0.b = false;
                    int i10 = -pm.M(4.0f);
                    int[] iArr = new int[2];
                    if (pm.S1() && wu1Var != null) {
                        wu1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i10;
                    } else {
                        i = i10;
                    }
                    int q02 = chatActivityEnterView2.R3.q0();
                    int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                    int r2 = chatActivityEnterView2.R3.r();
                    if (r2 <= pm.M(20.0f)) {
                        q02 += r2;
                    }
                    if (chatActivityEnterView2.a1) {
                        q02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i11 = (i10 << 1) + q02;
                    if (wu1Var != null && wu1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = pm.m;
                    }
                    if (measuredHeight < (i11 - i2) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i10) - pm.M(2.0f);
                    } else {
                        if (wu1Var != null && wu1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = pm.m;
                        }
                        chatActivityEnterView2.u0.p.getLayoutParams().height = ((q02 - i3) - pm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final kx1 kx1Var3 = chatActivityEnterView2.u0;
                    View view2 = kx1Var3.v;
                    rb9 rb9Var = kx1Var3.w;
                    bnc bncVar5 = kx1Var3.s;
                    lba lbaVar = kx1Var3.p;
                    ju5 ju5Var = kx1Var3.u;
                    ArrayList arrayList = kx1Var3.A;
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj = arrayList.get(i12);
                        i12++;
                        ((ata) obj).d();
                    }
                    arrayList.clear();
                    ju5Var.setPivotX(pm.M(8.0f));
                    ju5Var.setPivotY(ju5Var.getMeasuredHeight() - pm.M(8.0f));
                    lbaVar.setPivotX(0.0f);
                    lbaVar.setPivotY(0.0f);
                    ArrayList<tuc> arrayList2 = kx1Var3.t.peers;
                    if (bncVar5 != null) {
                        int M = pm.M(54.0f);
                        c = 2;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        int i13 = 0;
                        while (i13 < arrayList2.size()) {
                            bnc bncVar6 = arrayList2.get(i13).peer;
                            View view3 = view2;
                            rb9 rb9Var2 = rb9Var;
                            long j = bncVar6.channel_id;
                            if (j == 0 || j != bncVar5.channel_id) {
                                long j2 = bncVar6.user_id;
                                if (j2 == 0 || j2 != bncVar5.user_id) {
                                    long j3 = bncVar6.chat_id;
                                    if (j3 == 0 || j3 != bncVar5.chat_id) {
                                        i13++;
                                        view2 = view3;
                                        rb9Var = rb9Var2;
                                    }
                                }
                            }
                            if (i13 != arrayList2.size() - 1 && rb9Var2.getMeasuredHeight() < size2) {
                                i5 = rb9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            kx1Var3.x.g1(i13, (size2 - ((arrayList2.size() - 2) * M)) + pm.M(7.0f) + i5);
                            if (rb9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 2;
                    }
                    ju5Var.setScaleX(0.25f);
                    ju5Var.setScaleY(0.25f);
                    lbaVar.setAlpha(0.25f);
                    ata ataVar = new ata(ju5Var, ata.q);
                    ataVar.m = vp1.k(1.0f, 750.0f, 1.0f);
                    ataVar.b(new qu3() {
                        @Override
                        public final void a(ata ataVar2, float f11, float f12) {
                            byte b3 = r2;
                            kx1 kx1Var4 = kx1Var3;
                            switch (b3) {
                                case 0:
                                    kx1Var4.p.setScaleX(1.0f / f11);
                                    return;
                                default:
                                    kx1Var4.p.setScaleY(1.0f / f11);
                                    return;
                            }
                        }
                    });
                    ata ataVar2 = new ata(ju5Var, ata.r);
                    ataVar2.m = vp1.k(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    ataVar2.b(new qu3() {
                        @Override
                        public final void a(ata ataVar22, float f11, float f12) {
                            byte b32 = b3;
                            kx1 kx1Var4 = kx1Var3;
                            switch (b32) {
                                case 0:
                                    kx1Var4.p.setScaleX(1.0f / f11);
                                    return;
                                default:
                                    kx1Var4.p.setScaleY(1.0f / f11);
                                    return;
                            }
                        }
                    });
                    ou3 ou3Var = ata.v;
                    ata ataVar3 = new ata(ju5Var, ou3Var);
                    ataVar3.m = vp1.k(1.0f, 750.0f, 1.0f);
                    ata ataVar4 = new ata(lbaVar, ou3Var);
                    ataVar4.m = vp1.k(1.0f, 750.0f, 1.0f);
                    ata[] ataVarArr = new ata[4];
                    ataVarArr[0] = ataVar;
                    ataVarArr[1] = ataVar2;
                    ataVarArr[c] = ataVar3;
                    ataVarArr[3] = ataVar4;
                    for (ata ataVar5 : Arrays.asList(ataVarArr)) {
                        arrayList.add(ataVar5);
                        ataVar5.a(new f31(kx1Var3, ataVar5, (byte) 6));
                        ataVar5.h();
                    }
                    kx1 kx1Var4 = chatActivityEnterView2.u0;
                    chatActivityEnterView2.w0 = i;
                    chatActivityEnterView2.x0 = i4;
                    kx1Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.t0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                float f11 = ChatActivityEnterView.s9;
                wu1 wu1Var2 = chatActivityEnterView.H3;
                tw1 tw1Var = chatActivityEnterView.U0;
                if (chatActivityEnterView.s0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        if (chatActivityEnterView.E0) {
                            f = 0.5f;
                        } else {
                            f = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new gn1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.b7.addListener(new v7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(t43.i);
                        chatActivityEnterView.b7.start();
                        return;
                    }
                    return;
                }
                kb kbVar2 = chatActivityEnterView.b0;
                if (kbVar2 == null || !kbVar2.f) {
                    if (tw1Var.x) {
                        wx5 wx5Var = chatActivityEnterView.Q8;
                        if (wx5Var != null) {
                            wx5Var.v();
                            chatActivityEnterView.Q8 = null;
                            return;
                        }
                        ux1 ux1Var3 = chatActivityEnterView.I0;
                        if (ux1Var3 != null && wu1Var2 != null) {
                            ux1Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.e2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            wx5 wx5Var2 = new wx5(frameLayout, chatActivityEnterView.N4, tw1Var, false, false, true);
                            wx5Var2.p0 = pm.M(280.0f);
                            wu1.M6(new k67(wx5Var2, chatActivityEnterView.I0), wu1Var2.h, true, true, true, true);
                            wx5Var2.l0 = true;
                            wx5Var2.p = new xi1(chatActivityEnterView, wx5Var2, (byte) 28);
                            chatActivityEnterView.Q8 = wx5Var2;
                            wx5Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.E0) {
                        chatActivityEnterView.q2();
                        return;
                    } else if (chatActivityEnterView.a1() && chatActivityEnterView.X2 == 0) {
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.g2(0, true);
                            ny1 ny1Var2 = chatActivityEnterView.Y0;
                            if (ny1Var2 != null) {
                                ny1Var2.r(false);
                            }
                            ux1 ux1Var4 = chatActivityEnterView.I0;
                            if (ux1Var4 != null) {
                                ux1Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.r4) {
                            chatActivityEnterView.h2(false, true, false, true);
                            chatActivityEnterView.d4 = true;
                            pm.i3(new fw1(chatActivityEnterView, (byte) 7), 200L);
                            return;
                        }
                        chatActivityEnterView.w1();
                        return;
                    } else {
                        chatActivityEnterView.p2(1, 0, true, true);
                        ny1 ny1Var3 = chatActivityEnterView.Y0;
                        ux1 ux1Var5 = chatActivityEnterView.I0;
                        if (ux1Var5 != null && ux1Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wu1Var2 != null) {
                            wj5 wj5Var = wu1Var2.R1;
                            if (wj5Var != null) {
                                if (wj5Var.c0) {
                                    wj5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            wu1Var2.R1 = null;
                            if (z3) {
                                z2 = true;
                                ny1Var3.A(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        ny1Var3.A(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                float f12 = ChatActivityEnterView.s9;
                kb kbVar3 = chatActivityEnterView.b0;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.g1();
                    return;
                }
                return;
            case 5:
                float f13 = ChatActivityEnterView.s9;
                vy1 vy1Var2 = chatActivityEnterView.R3;
                if (vy1Var2 != null) {
                    vy1Var2.h0();
                    return;
                }
                return;
            case 6:
                float f14 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.f0;
                        if (numberTextView != null) {
                            pm.F3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.f0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    uh2 D = chatActivityEnterView.D();
                    chatActivityEnterView.U2 = D;
                    x51 d = x51.d(chatActivityEnterView.U);
                    String str2 = chatActivityEnterView.T2.link;
                    String str3 = (String) D.b;
                    ArrayList<fec> arrayList3 = (ArrayList) D.c;
                    fw1 fw1Var = new fw1(chatActivityEnterView, (byte) 8);
                    lnb c2 = d.c(str2);
                    if (c2 != null) {
                        yzb yzbVar = new yzb();
                        yzbVar.message = str3;
                        yzbVar.entities = arrayList3;
                        yzbVar.title = c2.title;
                        d.b(c2, yzbVar, fw1Var);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                float f15 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.W0.getVisibility() == 0 && chatActivityEnterView.W0.getAlpha() == 1.0f && !chatActivityEnterView.c4) {
                    if (!chatActivityEnterView.r3 || (ux1Var = chatActivityEnterView.I0) == null || !ux1Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.g2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.y();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.R(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (ny1Var = chatActivityEnterView.Y0) != null) {
                                ny1Var.M(false);
                            }
                        } else if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.Y0.M(true);
                        }
                        if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.h2(!chatActivityEnterView.r4, true, false, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                float f16 = ChatActivityEnterView.s9;
                chatActivityEnterView.t1();
                return;
            case 9:
                float f17 = ChatActivityEnterView.s9;
                sq0 sq0Var = chatActivityEnterView.p0;
                boolean z5 = sq0Var.w;
                sq0Var.setOpened(!z5);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.N0()) {
                    if (!z5) {
                        if (!chatActivityEnterView.a1 && !chatActivityEnterView.b1) {
                            chatActivityEnterView.z1();
                            return;
                        }
                        pm.i3(new fw1(chatActivityEnterView, (byte) 22), 275L);
                        chatActivityEnterView.R0(false);
                        return;
                    }
                    return;
                }
                sx1 sx1Var = chatActivityEnterView.q0;
                if (!z5) {
                    if (sx1Var == null) {
                        sx1 sx1Var2 = new sx1(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.q0 = sx1Var2;
                        pv pvVar = sx1Var2.c;
                        chatActivityEnterView.getContext();
                        pvVar.setLayoutManager(new l86());
                        pv pvVar2 = chatActivityEnterView.q0.c;
                        rq0 rq0Var = new rq0();
                        rq0Var.d = new ArrayList();
                        rq0Var.e = new ArrayList();
                        rq0Var.f = new ArrayList();
                        chatActivityEnterView.r0 = rq0Var;
                        pvVar2.setAdapter(rq0Var);
                        chatActivityEnterView.q0.c.setOnItemClickListener(new tx1(chatActivityEnterView));
                        chatActivityEnterView.q0.c.setOnItemLongClickListener(new ix1(chatActivityEnterView));
                        chatActivityEnterView.q0.setClipToPadding(false);
                        chatActivityEnterView.e2.addView(chatActivityEnterView.q0, g2i.e(-1, -1, 80));
                        chatActivityEnterView.q0.setVisibility(8);
                        bm6 bm6Var = chatActivityEnterView.V8;
                        if (bm6Var != null) {
                            chatActivityEnterView.r0.F(bm6Var);
                        }
                        chatActivityEnterView.C2();
                    }
                    sx1 sx1Var3 = chatActivityEnterView.q0;
                    if (sx1Var3.getVisibility() != 0) {
                        sx1Var3.setVisibility(0);
                        sx1Var3.c.B0(0);
                        sx1Var3.n = true;
                        sx1Var3.f = false;
                        return;
                    } else if (sx1Var3.f) {
                        sx1Var3.f = false;
                        sx1Var3.a();
                        sx1Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (sx1Var != null) {
                    sx1Var.c();
                    return;
                } else {
                    return;
                }
            case 10:
                float f18 = ChatActivityEnterView.s9;
                chatActivityEnterView.x1();
                return;
            case 11:
                float f19 = ChatActivityEnterView.s9;
                chatActivityEnterView.x1();
                return;
            case 12:
                float f20 = ChatActivityEnterView.s9;
                ux1 ux1Var6 = chatActivityEnterView.I0;
                if (ux1Var6 == null) {
                    str = "";
                } else {
                    str = ux1Var6.getText().toString();
                }
                int indexOf = str.indexOf(32);
                if (indexOf != -1 && indexOf != str.length() - 1) {
                    chatActivityEnterView.setFieldText(str.substring(0, indexOf + 1));
                    return;
                } else {
                    chatActivityEnterView.setFieldText("");
                    return;
                }
            case 13:
                float f21 = ChatActivityEnterView.s9;
                px1 px1Var = chatActivityEnterView.R0;
                if (px1Var != null && px1Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                sk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new gx1(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                return;
            case 14:
                float f22 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                px1 px1Var2 = chatActivityEnterView3.R0;
                if (px1Var2 != null && px1Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.M1(true, 2147483646, 0, 0L, true);
                return;
            case 15:
                float f23 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                px1 px1Var3 = chatActivityEnterView4.R0;
                if (px1Var3 != null && px1Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.M1(false, 0, 0, 0L, true);
                return;
            case 16:
                float f24 = ChatActivityEnterView.s9;
                w97 w97Var = chatActivityEnterView.P0;
                if (w97Var == null || w97Var.x0) {
                    AnimatorSet animatorSet = chatActivityEnterView.l3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.j0 == null) {
                        chatActivityEnterView.L1();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                float f25 = ChatActivityEnterView.s9;
                AnimatorSet animatorSet2 = chatActivityEnterView.l3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.U1;
                    int[] iArr3 = chatActivityEnterView.T1;
                    if (chatActivityEnterView.M1 && !chatActivityEnterView.W1 && (ma9Var = chatActivityEnterView.l1) != null && chatActivityEnterView.T3 != null && ma9Var.getVisibility() == 0 && chatActivityEnterView.l1.getWidth() > 0 && (d79Var = chatActivityEnterView.k1) != null) {
                        if (chatActivityEnterView.l1.V0 == null) {
                            d79Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.l1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                            chatActivityEnterView.D5 = null;
                            float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - pm.M(3.0f);
                            chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                            vw1 vw1Var = chatActivityEnterView.j2;
                            if (vw1Var != null) {
                                vw1Var.invalidate();
                            }
                            pm.i3(new xi1(chatActivityEnterView, tL_document, (byte) 26), 100L);
                            try {
                                chatActivityEnterView.k1.performHapticFeedback(3, 2);
                            } catch (Exception unused4) {
                            }
                            l lVar = chatActivityEnterView.G2;
                            if (lVar != null) {
                                lVar.invalidate();
                            }
                            chatActivityEnterView.K5 = 0.0f;
                            chatActivityEnterView.J5 = 0.0f;
                            ValueAnimator valueAnimator = chatActivityEnterView.I5;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            chatActivityEnterView.I5 = ofFloat2;
                            ofFloat2.setDuration(160L);
                            chatActivityEnterView.I5.setInterpolator(t43.g);
                            chatActivityEnterView.I5.addUpdateListener(new nv1(chatActivityEnterView, (byte) 6));
                            chatActivityEnterView.I5.start();
                            vwf vwfVar = chatActivityEnterView.u1;
                            if (vwfVar != null && (lwfVar = vwfVar.R) != null && lwfVar.T) {
                                lwfVar.T = false;
                                lwfVar.h0 = -1;
                                lwfVar.invalidate();
                            }
                            ma9 ma9Var2 = chatActivityEnterView.l1;
                            jx1 jx1Var = new jx1(chatActivityEnterView);
                            RectF rectF = ma9Var2.i0;
                            oya oyaVar = ma9Var2.L0;
                            if (ma9Var2.V0 == null && !ma9Var2.Z0) {
                                int width2 = ma9Var2.getWidth();
                                int height2 = ma9Var2.getHeight();
                                if (ma9Var2.g0 && width2 > 0 && height2 > 0) {
                                    ma9Var2.setPlaying(false);
                                    ma9Var2.s0 = false;
                                    ma9Var2.c0 = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f26 = width2;
                                        rectF.set(0.0f, 0.0f, f26, height2);
                                        ma9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i14 = width2;
                                        int i15 = height2;
                                        ma9Var2.c1 = ma9Var2.f();
                                        if (width < f26 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        ma9Var2.b1 = z4;
                                        int max = Math.max(1, Math.round(pm.p * 0.75f));
                                        int i16 = 0;
                                        for (int i17 = 0; i17 < i15; i17 += max) {
                                            for (int i18 = 0; i18 < i14; i18 += max) {
                                                int i19 = iArr4[(i17 * i14) + i18];
                                                if ((i19 >>> 24) > 60) {
                                                    if (ma9Var2.e(i19)) {
                                                        i16++;
                                                    } else {
                                                        i9++;
                                                    }
                                                }
                                            }
                                        }
                                        if (i16 > 1100) {
                                            f2 = 1100.0f / i16;
                                        } else {
                                            f2 = 1.0f;
                                        }
                                        if (i9 > 0) {
                                            f3 = Math.min(1.0f, 360.0f / i9);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        oyaVar.a();
                                        oyaVar.T = 0.0f;
                                        oyaVar.S = 0.0f;
                                        oyaVar.e(ma9Var2.c1);
                                        oyaVar.b = oya.l(ave.u0(ave.Je, ma9Var2.a), ma9Var2.c1);
                                        float f27 = pm.p;
                                        int i20 = 0;
                                        int i21 = 0;
                                        int i22 = 0;
                                        while (i20 < i15) {
                                            int i23 = 0;
                                            while (i23 < i14) {
                                                int i24 = iArr4[(i20 * i14) + i23];
                                                int i25 = i14;
                                                float f28 = f2;
                                                if ((i24 >>> 24) > 60) {
                                                    i22++;
                                                    int i26 = i22 * 7;
                                                    float c3 = ma9.c(i26 + 3);
                                                    if (ma9Var2.e(i24)) {
                                                        f6 = f28;
                                                    } else {
                                                        f6 = f3;
                                                    }
                                                    if (c3 <= f6) {
                                                        if (ma9Var2.b1) {
                                                            f7 = i23 / f26;
                                                        } else {
                                                            f7 = 1.0f - (i23 / f26);
                                                        }
                                                        float c4 = ma9.c(i26 + 13) * 0.04f;
                                                        float c5 = ma9.c(i26 + 11);
                                                        float f29 = c5 - 0.5f;
                                                        i8 = i15;
                                                        float f30 = max;
                                                        i6 = max;
                                                        float f31 = (f29 * f30) + i23;
                                                        float f32 = i20;
                                                        i7 = i20;
                                                        float c6 = ma9.c(i26 + 12) - 0.5f;
                                                        float f33 = (c6 * f30) + f32;
                                                        f5 = f3;
                                                        float g = vp1.g(c5, 0.25f, 0.25f, width - f31, f31);
                                                        f4 = height;
                                                        ma9Var2.L0.j(f31, f33, g, Math.min(f33, f4) - (((ma9.c(i26 + 14) * 9.0f) + 3.0f) * f27), c50.y(c6, 4.0f, f27, width), c50.y(f29, 4.0f, f27, f4), loa.A(f7, 0.3f, 0.8f, (ma9.c(i26 + 15) * 0.2f) + 0.45f), ((c4 + (0.42f * f7)) * 760.0f) / 1000.0f);
                                                        i21++;
                                                        i23 += i6;
                                                        height = f4;
                                                        f2 = f28;
                                                        f3 = f5;
                                                        i14 = i25;
                                                        i15 = i8;
                                                        max = i6;
                                                        i20 = i7;
                                                    }
                                                }
                                                f4 = height;
                                                i6 = max;
                                                i7 = i20;
                                                i8 = i15;
                                                f5 = f3;
                                                i23 += i6;
                                                height = f4;
                                                f2 = f28;
                                                f3 = f5;
                                                i14 = i25;
                                                i15 = i8;
                                                max = i6;
                                                i20 = i7;
                                            }
                                            i20 += max;
                                            f2 = f2;
                                        }
                                        ma9Var2.V0 = createBitmap;
                                        ma9Var2.W0 = i21;
                                        ma9Var2.Y0 = jx1Var;
                                        ma9Var2.X0 = SystemClock.uptimeMillis();
                                        ma9Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        jx1Var.a();
                                        return;
                                    }
                                }
                                jx1Var.a();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    chatActivityEnterView.I1();
                    return;
                }
                return;
            case 18:
                float f34 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.g2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    ux1 ux1Var7 = chatActivityEnterView.I0;
                    if (ux1Var7 != null) {
                        ux1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.f3 != null) {
                    if (chatActivityEnterView.a1() && chatActivityEnterView.X2 == 1) {
                        if (chatActivityEnterView.a1() && chatActivityEnterView.X2 == 1) {
                            chatActivityEnterView.p2(0, 1, true, false);
                        }
                    } else {
                        chatActivityEnterView.p2(1, 1, true, true);
                    }
                } else if (chatActivityEnterView.h3) {
                    chatActivityEnterView.setFieldText("/");
                    ux1 ux1Var8 = chatActivityEnterView.I0;
                    if (ux1Var8 != null) {
                        ux1Var8.requestFocus();
                    }
                    chatActivityEnterView.v1();
                }
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.h2(false, false, false, true);
                    return;
                }
                return;
            case 19:
                float f35 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.q9 == 3 && (vy1Var = chatActivityEnterView.R3) != null) {
                    vy1Var.P0();
                    return;
                }
                return;
            case 20:
                a(view);
                return;
            case 21:
                float f36 = ChatActivityEnterView.s9;
                chatActivityEnterView.w0();
                return;
            default:
                float f37 = ChatActivityEnterView.s9;
                vy1 vy1Var3 = chatActivityEnterView.R3;
                if (vy1Var3 != null && !vy1Var3.n()) {
                    vy1 vy1Var4 = chatActivityEnterView.R3;
                    cz1 cz1Var = chatActivityEnterView.J0;
                    vy1Var4.H0(cz1Var, ((kpa) cz1Var.c).getText(), true);
                    return;
                }
                return;
        }
    }
}
