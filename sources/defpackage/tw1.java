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
public final class tw1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public tw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.s9;
        SharedPreferences.Editor edit = gj7.w1(chatActivityEnterView.U).d4.edit();
        if (ml0.e(chatActivityEnterView.H3.z8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (gj7.w1(chatActivityEnterView.U).r4.S0.f && gj7.w1(chatActivityEnterView.U).r4.R0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        rzc c2 = gj7.w1(chatActivityEnterView.U).c2(b6f.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().z8 == null || !chatActivityEnterView.getParentFragment().z8.display_gifts_button) && (c2 == null || !c2.display_gifts_button)) {
            nm.W3(chatActivityEnterView.C2, false);
        }
        qzc i = chatActivityEnterView.getParentFragment().i();
        if (i == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().z8 != null && ml0.d(chatActivityEnterView.getParentFragment().z8.birthday)) {
            z = true;
        } else {
            z = false;
        }
        ze zeVar = new ze(3, null, chatActivityEnterView.getContext());
        zeVar.r(200L);
        zeVar.setOnCancelListener(new xu0(chatActivityEnterView, mp0.l(chatActivityEnterView.U, null, new xw1(chatActivityEnterView, zeVar, i, z, (byte) 0)), (byte) 3));
    }

    @Override
    public final void onClick(View view) {
        ChatActivityEnterView.RecordCircle recordCircle;
        cic cicVar;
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
        oz1 oz1Var;
        uy1 uy1Var;
        String str;
        fe9 fe9Var;
        sa9 sa9Var;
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
        nkf nkfVar;
        yz1 yz1Var;
        byte b2 = this.a;
        cic cicVar2 = null;
        int i9 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f8 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.m0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.l0();
                    mq3 mq3Var = chatActivityEnterView.m1;
                    if (mq3Var != null && mq3Var.q()) {
                        mq3 mq3Var2 = chatActivityEnterView.m1;
                        if (mq3Var2.s0 && mq3Var2.q()) {
                            mq3Var2.t();
                        }
                    } else {
                        mq3 mq3Var3 = chatActivityEnterView.m1;
                        if (mq3Var3 != null && mq3Var3.p()) {
                            uy1 uy1Var2 = chatActivityEnterView.I0;
                            if (uy1Var2 != null) {
                                uy1Var2.setText("");
                            }
                            chatActivityEnterView.m1.l();
                        }
                    }
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.x3 = false;
                        chatActivityEnterView.a2 = 0L;
                        chatActivityEnterView.K2(2, true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f9 = ChatActivityEnterView.s9;
                ib ibVar = chatActivityEnterView.b0;
                if ((ibVar == null || !ibVar.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.z0();
                    return;
                }
                return;
            case 2:
                float f10 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                yv1 yv1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.o9 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.Z0()) {
                    chatActivityEnterView2.v0 = new lw1(chatActivityEnterView2, (byte) 18);
                    if (chatActivityEnterView2.o9) {
                        chatActivityEnterView2.R0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.R0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.f() > nm.M(20.0f)) {
                    int g0 = chatActivityEnterView2.R3.g0();
                    int f11 = chatActivityEnterView2.R3.f();
                    if (f11 <= nm.M(20.0f)) {
                        g0 += f11;
                    }
                    if (chatActivityEnterView2.a1) {
                        g0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (g0 < nm.M(200.0f)) {
                        chatActivityEnterView2.y0 = new lw1(chatActivityEnterView2, (byte) 19);
                        chatActivityEnterView2.W();
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.q() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ky1 ky1Var = chatActivityEnterView2.u0;
                    if (ky1Var != null) {
                        ky1Var.e = false;
                        ky1Var.l(new xxa[0]);
                        return;
                    }
                    gj7 w1 = gj7.w1(chatActivityEnterView2.U);
                    if (chatActivityEnterView2.o9) {
                        cicVar = chatActivityEnterView2.R3.g();
                    } else {
                        gj7.w1(chatActivityEnterView2.U).O0(Long.valueOf(-chatActivityEnterView2.I3));
                        vub P0 = gj7.w1(chatActivityEnterView2.U).P0(-chatActivityEnterView2.I3);
                        if (P0 != null) {
                            cicVar2 = P0.default_send_as;
                        }
                        cic cicVar3 = cicVar2;
                        cicVar2 = P0;
                        cicVar = cicVar3;
                    }
                    if (cicVar == null && chatActivityEnterView2.R3.q() != null && !chatActivityEnterView2.R3.q().peers.isEmpty()) {
                        cicVar = chatActivityEnterView2.R3.q().peers.get(0).peer;
                    }
                    cic cicVar4 = cicVar;
                    boolean V = pe2.V(w1.O0(Long.valueOf(-chatActivityEnterView2.I3)));
                    if (chatActivityEnterView2.o9) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        yv1Var.getParentLayout().getOverlayContainerView();
                    }
                    ky1 ky1Var2 = new ky1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, w1, V, cicVar4, chatActivityEnterView2.R3.q(), new ag(chatActivityEnterView2, cicVar2, w1, (byte) 19), chatActivityEnterView2.N4);
                    chatActivityEnterView2.u0 = ky1Var2;
                    ky1Var2.e = true;
                    ky1Var2.c = (short) 220;
                    ky1Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.u0.setClippingEnabled(true);
                    chatActivityEnterView2.u0.setFocusable(true);
                    chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.u0.setInputMethodMode(2);
                    chatActivityEnterView2.u0.setSoftInputMode(0);
                    chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.u0.b = false;
                    int i10 = -nm.M(4.0f);
                    int[] iArr = new int[2];
                    if (nm.S1() && yv1Var != null) {
                        yv1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i10;
                    } else {
                        i = i10;
                    }
                    int g02 = chatActivityEnterView2.R3.g0();
                    int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                    int f12 = chatActivityEnterView2.R3.f();
                    if (f12 <= nm.M(20.0f)) {
                        g02 += f12;
                    }
                    if (chatActivityEnterView2.a1) {
                        g02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i11 = (i10 << 1) + g02;
                    if (yv1Var != null && yv1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = nm.m;
                    }
                    if (measuredHeight < (i11 - i2) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i10) - nm.M(2.0f);
                    } else {
                        if (yv1Var != null && yv1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = nm.m;
                        }
                        chatActivityEnterView2.u0.p.getLayoutParams().height = ((g02 - i3) - nm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final ky1 ky1Var3 = chatActivityEnterView2.u0;
                    View view2 = ky1Var3.v;
                    kf9 kf9Var = ky1Var3.w;
                    cic cicVar5 = ky1Var3.s;
                    zfa zfaVar = ky1Var3.p;
                    sx5 sx5Var = ky1Var3.u;
                    ArrayList arrayList = ky1Var3.A;
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj = arrayList.get(i12);
                        i12++;
                        ((xxa) obj).d();
                    }
                    arrayList.clear();
                    sx5Var.setPivotX(nm.M(8.0f));
                    sx5Var.setPivotY(sx5Var.getMeasuredHeight() - nm.M(8.0f));
                    zfaVar.setPivotX(0.0f);
                    zfaVar.setPivotY(0.0f);
                    ArrayList<snc> arrayList2 = ky1Var3.t.peers;
                    if (cicVar5 != null) {
                        int M = nm.M(54.0f);
                        c = 2;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        int i13 = 0;
                        while (i13 < arrayList2.size()) {
                            cic cicVar6 = arrayList2.get(i13).peer;
                            View view3 = view2;
                            kf9 kf9Var2 = kf9Var;
                            long j = cicVar6.channel_id;
                            if (j == 0 || j != cicVar5.channel_id) {
                                long j2 = cicVar6.user_id;
                                if (j2 == 0 || j2 != cicVar5.user_id) {
                                    long j3 = cicVar6.chat_id;
                                    if (j3 == 0 || j3 != cicVar5.chat_id) {
                                        i13++;
                                        view2 = view3;
                                        kf9Var = kf9Var2;
                                    }
                                }
                            }
                            if (i13 != arrayList2.size() - 1 && kf9Var2.getMeasuredHeight() < size2) {
                                i5 = kf9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            ky1Var3.x.g1(i13, (size2 - ((arrayList2.size() - 2) * M)) + nm.M(7.0f) + i5);
                            if (kf9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 2;
                    }
                    sx5Var.setScaleX(0.25f);
                    sx5Var.setScaleY(0.25f);
                    zfaVar.setAlpha(0.25f);
                    xxa xxaVar = new xxa(sx5Var, xxa.q);
                    xxaVar.m = mq1.k(1.0f, 750.0f, 1.0f);
                    xxaVar.b(new fw3() {
                        @Override
                        public final void a(xxa xxaVar2, float f13, float f14) {
                            byte b3 = r2;
                            ky1 ky1Var4 = ky1Var3;
                            switch (b3) {
                                case 0:
                                    ky1Var4.p.setScaleX(1.0f / f13);
                                    return;
                                default:
                                    ky1Var4.p.setScaleY(1.0f / f13);
                                    return;
                            }
                        }
                    });
                    xxa xxaVar2 = new xxa(sx5Var, xxa.r);
                    xxaVar2.m = mq1.k(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    xxaVar2.b(new fw3() {
                        @Override
                        public final void a(xxa xxaVar22, float f13, float f14) {
                            byte b32 = b3;
                            ky1 ky1Var4 = ky1Var3;
                            switch (b32) {
                                case 0:
                                    ky1Var4.p.setScaleX(1.0f / f13);
                                    return;
                                default:
                                    ky1Var4.p.setScaleY(1.0f / f13);
                                    return;
                            }
                        }
                    });
                    dw3 dw3Var = xxa.v;
                    xxa xxaVar3 = new xxa(sx5Var, dw3Var);
                    xxaVar3.m = mq1.k(1.0f, 750.0f, 1.0f);
                    xxa xxaVar4 = new xxa(zfaVar, dw3Var);
                    xxaVar4.m = mq1.k(1.0f, 750.0f, 1.0f);
                    xxa[] xxaVarArr = new xxa[4];
                    xxaVarArr[0] = xxaVar;
                    xxaVarArr[1] = xxaVar2;
                    xxaVarArr[c] = xxaVar3;
                    xxaVarArr[3] = xxaVar4;
                    for (xxa xxaVar5 : Arrays.asList(xxaVarArr)) {
                        arrayList.add(xxaVar5);
                        xxaVar5.a(new q31(ky1Var3, xxaVar5, (byte) 6));
                        xxaVar5.h();
                    }
                    ky1 ky1Var4 = chatActivityEnterView2.u0;
                    chatActivityEnterView2.w0 = i;
                    chatActivityEnterView2.x0 = i4;
                    ky1Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.t0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                float f13 = ChatActivityEnterView.s9;
                yv1 yv1Var2 = chatActivityEnterView.H3;
                ux1 ux1Var = chatActivityEnterView.U0;
                if (chatActivityEnterView.t0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        if (chatActivityEnterView.E0) {
                            f = 0.5f;
                        } else {
                            f = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new ao1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.b7.addListener(new t7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(h63.i);
                        chatActivityEnterView.b7.start();
                        return;
                    }
                    return;
                }
                ib ibVar2 = chatActivityEnterView.b0;
                if (ibVar2 == null || !ibVar2.f) {
                    if (ux1Var.x) {
                        g16 g16Var = chatActivityEnterView.Q8;
                        if (g16Var != null) {
                            g16Var.v();
                            chatActivityEnterView.Q8 = null;
                            return;
                        }
                        uy1 uy1Var3 = chatActivityEnterView.I0;
                        if (uy1Var3 != null && yv1Var2 != null) {
                            uy1Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.e2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            g16 g16Var2 = new g16(frameLayout, chatActivityEnterView.N4, ux1Var, false, false, true);
                            g16Var2.p0 = nm.M(280.0f);
                            yv1.M6(new e97(g16Var2, chatActivityEnterView.I0), yv1Var2.h, true, true, true, true);
                            g16Var2.l0 = true;
                            g16Var2.p = new nj1(chatActivityEnterView, g16Var2, (byte) 28);
                            chatActivityEnterView.Q8 = g16Var2;
                            g16Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.E0) {
                        chatActivityEnterView.p2();
                        return;
                    } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 0) {
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            oz1 oz1Var2 = chatActivityEnterView.Y0;
                            if (oz1Var2 != null) {
                                oz1Var2.r(false);
                            }
                            uy1 uy1Var4 = chatActivityEnterView.I0;
                            if (uy1Var4 != null) {
                                uy1Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.r4) {
                            chatActivityEnterView.g2(false, true, false, true);
                            chatActivityEnterView.d4 = true;
                            nm.i3(new hx1(chatActivityEnterView, (byte) 7), 200L);
                            return;
                        }
                        chatActivityEnterView.v1();
                        return;
                    } else {
                        chatActivityEnterView.o2(1, 0, true, true);
                        oz1 oz1Var3 = chatActivityEnterView.Y0;
                        uy1 uy1Var5 = chatActivityEnterView.I0;
                        if (uy1Var5 != null && uy1Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (yv1Var2 != null) {
                            ym5 ym5Var = yv1Var2.R1;
                            if (ym5Var != null) {
                                if (ym5Var.c0) {
                                    ym5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            yv1Var2.R1 = null;
                            if (z3) {
                                z2 = true;
                                oz1Var3.A(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        oz1Var3.A(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                float f14 = ChatActivityEnterView.s9;
                ib ibVar3 = chatActivityEnterView.b0;
                if ((ibVar3 == null || !ibVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.u1();
                    return;
                }
                return;
            case 5:
                float f15 = ChatActivityEnterView.s9;
                yz1 yz1Var2 = chatActivityEnterView.R3;
                if (yz1Var2 != null) {
                    yz1Var2.U();
                    return;
                }
                return;
            case 6:
                float f16 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.f0;
                        if (numberTextView != null) {
                            nm.F3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.f0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    tz1 D = chatActivityEnterView.D();
                    chatActivityEnterView.U2 = D;
                    i61 d = i61.d(chatActivityEnterView.U);
                    String str2 = chatActivityEnterView.T2.link;
                    String str3 = D.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = D.b;
                    hx1 hx1Var = new hx1(chatActivityEnterView, (byte) 8);
                    wrb c2 = d.c(str2);
                    if (c2 != null) {
                        d2c d2cVar = new d2c();
                        d2cVar.message = str3;
                        d2cVar.entities = arrayList3;
                        d2cVar.title = c2.title;
                        d.b(c2, d2cVar, hx1Var);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                float f17 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.W0.getVisibility() == 0 && chatActivityEnterView.W0.getAlpha() == 1.0f && !chatActivityEnterView.c4) {
                    if (!chatActivityEnterView.r3 || (uy1Var = chatActivityEnterView.I0) == null || !uy1Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.y();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (oz1Var = chatActivityEnterView.Y0) != null) {
                                oz1Var.N(false);
                            }
                        } else if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.Y0.N(true);
                        }
                        if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.g2(!chatActivityEnterView.r4, true, false, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                float f18 = ChatActivityEnterView.s9;
                chatActivityEnterView.s1();
                return;
            case 9:
                float f19 = ChatActivityEnterView.s9;
                ar0 ar0Var = chatActivityEnterView.p0;
                boolean z5 = ar0Var.w;
                ar0Var.setOpened(!z5);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.N0()) {
                    if (!z5) {
                        if (!chatActivityEnterView.a1 && !chatActivityEnterView.b1) {
                            chatActivityEnterView.y1();
                            return;
                        }
                        nm.i3(new hx1(chatActivityEnterView, (byte) 22), 275L);
                        chatActivityEnterView.Q0(false);
                        return;
                    }
                    return;
                }
                sy1 sy1Var = chatActivityEnterView.q0;
                if (!z5) {
                    if (sy1Var == null) {
                        sy1 sy1Var2 = new sy1(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.q0 = sy1Var2;
                        ov ovVar = sy1Var2.c;
                        chatActivityEnterView.getContext();
                        ovVar.setLayoutManager(new tb6());
                        ov ovVar2 = chatActivityEnterView.q0.c;
                        zq0 zq0Var = new zq0();
                        zq0Var.d = new ArrayList();
                        zq0Var.e = new ArrayList();
                        zq0Var.f = new ArrayList();
                        chatActivityEnterView.r0 = zq0Var;
                        ovVar2.setAdapter(zq0Var);
                        chatActivityEnterView.q0.c.setOnItemClickListener(new ty1(chatActivityEnterView));
                        chatActivityEnterView.q0.c.setOnItemLongClickListener(new iy1(chatActivityEnterView));
                        chatActivityEnterView.q0.setClipToPadding(false);
                        chatActivityEnterView.e2.addView(chatActivityEnterView.q0, nqh.e(-1, -1, 80));
                        chatActivityEnterView.q0.setVisibility(8);
                        xo6 xo6Var = chatActivityEnterView.V8;
                        if (xo6Var != null) {
                            chatActivityEnterView.r0.E(xo6Var);
                        }
                        chatActivityEnterView.B2();
                    }
                    sy1 sy1Var3 = chatActivityEnterView.q0;
                    if (sy1Var3.getVisibility() != 0) {
                        sy1Var3.setVisibility(0);
                        sy1Var3.c.B0(0);
                        sy1Var3.n = true;
                        sy1Var3.f = false;
                        return;
                    } else if (sy1Var3.f) {
                        sy1Var3.f = false;
                        sy1Var3.a();
                        sy1Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (sy1Var != null) {
                    sy1Var.c();
                    return;
                } else {
                    return;
                }
            case 10:
                float f20 = ChatActivityEnterView.s9;
                chatActivityEnterView.w1();
                return;
            case 11:
                float f21 = ChatActivityEnterView.s9;
                chatActivityEnterView.w1();
                return;
            case 12:
                float f22 = ChatActivityEnterView.s9;
                uy1 uy1Var6 = chatActivityEnterView.I0;
                if (uy1Var6 == null) {
                    str = "";
                } else {
                    str = uy1Var6.getText().toString();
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
                float f23 = ChatActivityEnterView.s9;
                py1 py1Var = chatActivityEnterView.R0;
                if (py1Var != null && py1Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                qk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new gy1(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                return;
            case 14:
                float f24 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                py1 py1Var2 = chatActivityEnterView3.R0;
                if (py1Var2 != null && py1Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.L1(true, 2147483646, 0, 0L, true);
                return;
            case 15:
                float f25 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                py1 py1Var3 = chatActivityEnterView4.R0;
                if (py1Var3 != null && py1Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.L1(false, 0, 0, 0L, true);
                return;
            case 16:
                float f26 = ChatActivityEnterView.s9;
                vc7 vc7Var = chatActivityEnterView.P0;
                if (vc7Var == null || vc7Var.x0) {
                    AnimatorSet animatorSet = chatActivityEnterView.l3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.j0 == null) {
                        chatActivityEnterView.K1();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                float f27 = ChatActivityEnterView.s9;
                AnimatorSet animatorSet2 = chatActivityEnterView.l3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.U1;
                    int[] iArr3 = chatActivityEnterView.T1;
                    if (chatActivityEnterView.M1 && !chatActivityEnterView.W1 && (fe9Var = chatActivityEnterView.l1) != null && chatActivityEnterView.T3 != null && fe9Var.getVisibility() == 0 && chatActivityEnterView.l1.getWidth() > 0 && (sa9Var = chatActivityEnterView.k1) != null) {
                        if (chatActivityEnterView.l1.V0 == null) {
                            sa9Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.l1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                            chatActivityEnterView.D5 = null;
                            float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - nm.M(3.0f);
                            chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                            vx1 vx1Var = chatActivityEnterView.j2;
                            if (vx1Var != null) {
                                vx1Var.invalidate();
                            }
                            nm.i3(new nj1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                            chatActivityEnterView.I5.setInterpolator(h63.g);
                            chatActivityEnterView.I5.addUpdateListener(new pw1(chatActivityEnterView, (byte) 6));
                            chatActivityEnterView.I5.start();
                            ykf ykfVar = chatActivityEnterView.u1;
                            if (ykfVar != null && (nkfVar = ykfVar.R) != null && nkfVar.T) {
                                nkfVar.T = false;
                                nkfVar.h0 = -1;
                                nkfVar.invalidate();
                            }
                            fe9 fe9Var2 = chatActivityEnterView.l1;
                            jy1 jy1Var = new jy1(chatActivityEnterView);
                            RectF rectF = fe9Var2.i0;
                            r3b r3bVar = fe9Var2.L0;
                            if (fe9Var2.V0 == null && !fe9Var2.Z0) {
                                int width2 = fe9Var2.getWidth();
                                int height2 = fe9Var2.getHeight();
                                if (fe9Var2.g0 && width2 > 0 && height2 > 0) {
                                    fe9Var2.setPlaying(false);
                                    fe9Var2.s0 = false;
                                    fe9Var2.c0 = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f28 = width2;
                                        rectF.set(0.0f, 0.0f, f28, height2);
                                        fe9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i14 = width2;
                                        int i15 = height2;
                                        fe9Var2.c1 = fe9Var2.f();
                                        if (width < f28 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        fe9Var2.b1 = z4;
                                        int max = Math.max(1, Math.round(nm.p * 0.75f));
                                        int i16 = 0;
                                        for (int i17 = 0; i17 < i15; i17 += max) {
                                            for (int i18 = 0; i18 < i14; i18 += max) {
                                                int i19 = iArr4[(i17 * i14) + i18];
                                                if ((i19 >>> 24) > 60) {
                                                    if (fe9Var2.e(i19)) {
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
                                        r3bVar.a();
                                        r3bVar.T = 0.0f;
                                        r3bVar.S = 0.0f;
                                        r3bVar.e(fe9Var2.c1);
                                        r3bVar.b = r3b.l(aje.u0(aje.Je, fe9Var2.a), fe9Var2.c1);
                                        float f29 = nm.p;
                                        int i20 = 0;
                                        int i21 = 0;
                                        int i22 = 0;
                                        while (i20 < i15) {
                                            int i23 = 0;
                                            while (i23 < i14) {
                                                int i24 = iArr4[(i20 * i14) + i23];
                                                int i25 = i14;
                                                float f30 = f2;
                                                if ((i24 >>> 24) > 60) {
                                                    i22++;
                                                    int i26 = i22 * 7;
                                                    float c3 = fe9.c(i26 + 3);
                                                    if (fe9Var2.e(i24)) {
                                                        f6 = f30;
                                                    } else {
                                                        f6 = f3;
                                                    }
                                                    if (c3 <= f6) {
                                                        if (fe9Var2.b1) {
                                                            f7 = i23 / f28;
                                                        } else {
                                                            f7 = 1.0f - (i23 / f28);
                                                        }
                                                        float c4 = fe9.c(i26 + 13) * 0.04f;
                                                        float c5 = fe9.c(i26 + 11);
                                                        float f31 = c5 - 0.5f;
                                                        i8 = i15;
                                                        float f32 = max;
                                                        i6 = max;
                                                        float f33 = (f31 * f32) + i23;
                                                        float f34 = i20;
                                                        i7 = i20;
                                                        float c6 = fe9.c(i26 + 12) - 0.5f;
                                                        float f35 = (c6 * f32) + f34;
                                                        f5 = f3;
                                                        float g = mq1.g(c5, 0.25f, 0.25f, width - f33, f33);
                                                        f4 = height;
                                                        fe9Var2.L0.j(f33, f35, g, Math.min(f35, f4) - (((fe9.c(i26 + 14) * 9.0f) + 3.0f) * f29), h50.y(c6, 4.0f, f29, width), h50.y(f31, 4.0f, f29, f4), emb.A(f7, 0.3f, 0.8f, (fe9.c(i26 + 15) * 0.2f) + 0.45f), ((c4 + (0.42f * f7)) * 760.0f) / 1000.0f);
                                                        i21++;
                                                        i23 += i6;
                                                        height = f4;
                                                        f2 = f30;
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
                                                f2 = f30;
                                                f3 = f5;
                                                i14 = i25;
                                                i15 = i8;
                                                max = i6;
                                                i20 = i7;
                                            }
                                            i20 += max;
                                            f2 = f2;
                                        }
                                        fe9Var2.V0 = createBitmap;
                                        fe9Var2.W0 = i21;
                                        fe9Var2.Y0 = jy1Var;
                                        fe9Var2.X0 = SystemClock.uptimeMillis();
                                        fe9Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        jy1Var.a();
                                        return;
                                    }
                                }
                                jy1Var.a();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    chatActivityEnterView.H1();
                    return;
                }
                return;
            case 18:
                float f36 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    uy1 uy1Var7 = chatActivityEnterView.I0;
                    if (uy1Var7 != null) {
                        uy1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.f3 != null) {
                    if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 1) {
                        if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 1) {
                            chatActivityEnterView.o2(0, 1, true, false);
                        }
                    } else {
                        chatActivityEnterView.o2(1, 1, true, true);
                    }
                } else if (chatActivityEnterView.h3) {
                    chatActivityEnterView.setFieldText("/");
                    uy1 uy1Var8 = chatActivityEnterView.I0;
                    if (uy1Var8 != null) {
                        uy1Var8.requestFocus();
                    }
                    chatActivityEnterView.u1();
                }
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.g2(false, false, false, true);
                    return;
                }
                return;
            case 19:
                float f37 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.q9 == 3 && (yz1Var = chatActivityEnterView.R3) != null) {
                    yz1Var.J0();
                    return;
                }
                return;
            case 20:
                a(view);
                return;
            case 21:
                float f38 = ChatActivityEnterView.s9;
                chatActivityEnterView.x0();
                return;
            default:
                float f39 = ChatActivityEnterView.s9;
                yz1 yz1Var3 = chatActivityEnterView.R3;
                if (yz1Var3 != null && !yz1Var3.d()) {
                    yz1 yz1Var4 = chatActivityEnterView.R3;
                    f02 f02Var = chatActivityEnterView.J0;
                    yz1Var4.D0(f02Var, ((hua) f02Var.c).getText(), true);
                    return;
                }
                return;
        }
    }
}
