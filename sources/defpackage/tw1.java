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
        SharedPreferences.Editor edit = mk7.w1(chatActivityEnterView.U).d4.edit();
        if (ml0.e(chatActivityEnterView.H3.z8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (mk7.w1(chatActivityEnterView.U).r4.U0.f && mk7.w1(chatActivityEnterView.U).r4.T0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        l2d c2 = mk7.w1(chatActivityEnterView.U).c2(t9f.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().z8 == null || !chatActivityEnterView.getParentFragment().z8.display_gifts_button) && (c2 == null || !c2.display_gifts_button)) {
            nm.W3(chatActivityEnterView.C2, false);
        }
        k2d i = chatActivityEnterView.getParentFragment().i();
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
        ukc ukcVar;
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
        pz1 pz1Var;
        vy1 vy1Var;
        String str;
        xf9 xf9Var;
        lc9 lc9Var;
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
        iof iofVar;
        zz1 zz1Var;
        byte b2 = this.a;
        ukc ukcVar2 = null;
        int i9 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f8 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.m0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.l0();
                    nq3 nq3Var = chatActivityEnterView.m1;
                    if (nq3Var != null && nq3Var.q()) {
                        nq3 nq3Var2 = chatActivityEnterView.m1;
                        if (nq3Var2.s0 && nq3Var2.q()) {
                            nq3Var2.u();
                        }
                    } else {
                        nq3 nq3Var3 = chatActivityEnterView.m1;
                        if (nq3Var3 != null && nq3Var3.p()) {
                            vy1 vy1Var2 = chatActivityEnterView.I0;
                            if (vy1Var2 != null) {
                                vy1Var2.setText("");
                            }
                            chatActivityEnterView.m1.m();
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
                    chatActivityEnterView.R3.A0();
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
                    int i0 = chatActivityEnterView2.R3.i0();
                    int f11 = chatActivityEnterView2.R3.f();
                    if (f11 <= nm.M(20.0f)) {
                        i0 += f11;
                    }
                    if (chatActivityEnterView2.a1) {
                        i0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (i0 < nm.M(200.0f)) {
                        chatActivityEnterView2.y0 = new lw1(chatActivityEnterView2, (byte) 19);
                        chatActivityEnterView2.X();
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.q() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ly1 ly1Var = chatActivityEnterView2.u0;
                    if (ly1Var != null) {
                        ly1Var.e = false;
                        ly1Var.l(new sza[0]);
                        return;
                    }
                    mk7 w1 = mk7.w1(chatActivityEnterView2.U);
                    if (chatActivityEnterView2.o9) {
                        ukcVar = chatActivityEnterView2.R3.g();
                    } else {
                        mk7.w1(chatActivityEnterView2.U).O0(Long.valueOf(-chatActivityEnterView2.I3));
                        dxb P0 = mk7.w1(chatActivityEnterView2.U).P0(-chatActivityEnterView2.I3);
                        if (P0 != null) {
                            ukcVar2 = P0.default_send_as;
                        }
                        ukc ukcVar3 = ukcVar2;
                        ukcVar2 = P0;
                        ukcVar = ukcVar3;
                    }
                    if (ukcVar == null && chatActivityEnterView2.R3.q() != null && !chatActivityEnterView2.R3.q().peers.isEmpty()) {
                        ukcVar = chatActivityEnterView2.R3.q().peers.get(0).peer;
                    }
                    ukc ukcVar4 = ukcVar;
                    boolean V = qe2.V(w1.O0(Long.valueOf(-chatActivityEnterView2.I3)));
                    if (chatActivityEnterView2.o9) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        yv1Var.getParentLayout().getOverlayContainerView();
                    }
                    ly1 ly1Var2 = new ly1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, w1, V, ukcVar4, chatActivityEnterView2.R3.q(), new ag(chatActivityEnterView2, ukcVar2, w1, (byte) 19), chatActivityEnterView2.N4);
                    chatActivityEnterView2.u0 = ly1Var2;
                    ly1Var2.e = true;
                    ly1Var2.c = (short) 220;
                    ly1Var2.setOutsideTouchable(true);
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
                    int i02 = chatActivityEnterView2.R3.i0();
                    int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                    int f12 = chatActivityEnterView2.R3.f();
                    if (f12 <= nm.M(20.0f)) {
                        i02 += f12;
                    }
                    if (chatActivityEnterView2.a1) {
                        i02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i11 = (i10 << 1) + i02;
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
                        chatActivityEnterView2.u0.p.getLayoutParams().height = ((i02 - i3) - nm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final ly1 ly1Var3 = chatActivityEnterView2.u0;
                    View view2 = ly1Var3.v;
                    ch9 ch9Var = ly1Var3.w;
                    ukc ukcVar5 = ly1Var3.s;
                    sha shaVar = ly1Var3.p;
                    tx5 tx5Var = ly1Var3.u;
                    ArrayList arrayList = ly1Var3.A;
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj = arrayList.get(i12);
                        i12++;
                        ((sza) obj).d();
                    }
                    arrayList.clear();
                    tx5Var.setPivotX(nm.M(8.0f));
                    tx5Var.setPivotY(tx5Var.getMeasuredHeight() - nm.M(8.0f));
                    shaVar.setPivotX(0.0f);
                    shaVar.setPivotY(0.0f);
                    ArrayList<kqc> arrayList2 = ly1Var3.t.peers;
                    if (ukcVar5 != null) {
                        int M = nm.M(54.0f);
                        c = 2;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        int i13 = 0;
                        while (i13 < arrayList2.size()) {
                            ukc ukcVar6 = arrayList2.get(i13).peer;
                            View view3 = view2;
                            ch9 ch9Var2 = ch9Var;
                            long j = ukcVar6.channel_id;
                            if (j == 0 || j != ukcVar5.channel_id) {
                                long j2 = ukcVar6.user_id;
                                if (j2 == 0 || j2 != ukcVar5.user_id) {
                                    long j3 = ukcVar6.chat_id;
                                    if (j3 == 0 || j3 != ukcVar5.chat_id) {
                                        i13++;
                                        view2 = view3;
                                        ch9Var = ch9Var2;
                                    }
                                }
                            }
                            if (i13 != arrayList2.size() - 1 && ch9Var2.getMeasuredHeight() < size2) {
                                i5 = ch9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            ly1Var3.x.g1(i13, (size2 - ((arrayList2.size() - 2) * M)) + nm.M(7.0f) + i5);
                            if (ch9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 2;
                    }
                    tx5Var.setScaleX(0.25f);
                    tx5Var.setScaleY(0.25f);
                    shaVar.setAlpha(0.25f);
                    sza szaVar = new sza(tx5Var, sza.q);
                    szaVar.m = oq1.k(1.0f, 750.0f, 1.0f);
                    szaVar.b(new gw3() {
                        @Override
                        public final void a(sza szaVar2, float f13, float f14) {
                            byte b3 = r2;
                            ly1 ly1Var4 = ly1Var3;
                            switch (b3) {
                                case 0:
                                    ly1Var4.p.setScaleX(1.0f / f13);
                                    return;
                                default:
                                    ly1Var4.p.setScaleY(1.0f / f13);
                                    return;
                            }
                        }
                    });
                    sza szaVar2 = new sza(tx5Var, sza.r);
                    szaVar2.m = oq1.k(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    szaVar2.b(new gw3() {
                        @Override
                        public final void a(sza szaVar22, float f13, float f14) {
                            byte b32 = b3;
                            ly1 ly1Var4 = ly1Var3;
                            switch (b32) {
                                case 0:
                                    ly1Var4.p.setScaleX(1.0f / f13);
                                    return;
                                default:
                                    ly1Var4.p.setScaleY(1.0f / f13);
                                    return;
                            }
                        }
                    });
                    ew3 ew3Var = sza.v;
                    sza szaVar3 = new sza(tx5Var, ew3Var);
                    szaVar3.m = oq1.k(1.0f, 750.0f, 1.0f);
                    sza szaVar4 = new sza(shaVar, ew3Var);
                    szaVar4.m = oq1.k(1.0f, 750.0f, 1.0f);
                    sza[] szaVarArr = new sza[4];
                    szaVarArr[0] = szaVar;
                    szaVarArr[1] = szaVar2;
                    szaVarArr[c] = szaVar3;
                    szaVarArr[3] = szaVar4;
                    for (sza szaVar5 : Arrays.asList(szaVarArr)) {
                        arrayList.add(szaVar5);
                        szaVar5.a(new r31(ly1Var3, szaVar5, (byte) 6));
                        szaVar5.h();
                    }
                    ly1 ly1Var4 = chatActivityEnterView2.u0;
                    chatActivityEnterView2.w0 = i;
                    chatActivityEnterView2.x0 = i4;
                    ly1Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.t0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                float f13 = ChatActivityEnterView.s9;
                yv1 yv1Var2 = chatActivityEnterView.H3;
                vx1 vx1Var = chatActivityEnterView.U0;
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
                        ofFloat.addUpdateListener(new bo1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.b7.addListener(new t7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(i63.i);
                        chatActivityEnterView.b7.start();
                        return;
                    }
                    return;
                }
                ib ibVar2 = chatActivityEnterView.b0;
                if (ibVar2 == null || !ibVar2.f) {
                    if (vx1Var.x) {
                        h16 h16Var = chatActivityEnterView.Q8;
                        if (h16Var != null) {
                            h16Var.v();
                            chatActivityEnterView.Q8 = null;
                            return;
                        }
                        vy1 vy1Var3 = chatActivityEnterView.I0;
                        if (vy1Var3 != null && yv1Var2 != null) {
                            vy1Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.e2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            h16 h16Var2 = new h16(frameLayout, chatActivityEnterView.N4, vx1Var, false, false, true);
                            h16Var2.p0 = nm.M(280.0f);
                            yv1.M6(new ka7(h16Var2, chatActivityEnterView.I0), yv1Var2.h, true, true, true, true);
                            h16Var2.l0 = true;
                            h16Var2.p = new oj1(chatActivityEnterView, h16Var2, (byte) 28);
                            chatActivityEnterView.Q8 = h16Var2;
                            h16Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.E0) {
                        chatActivityEnterView.p2();
                        return;
                    } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 0) {
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            pz1 pz1Var2 = chatActivityEnterView.Y0;
                            if (pz1Var2 != null) {
                                pz1Var2.r(false);
                            }
                            vy1 vy1Var4 = chatActivityEnterView.I0;
                            if (vy1Var4 != null) {
                                vy1Var4.requestFocus();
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
                        pz1 pz1Var3 = chatActivityEnterView.Y0;
                        vy1 vy1Var5 = chatActivityEnterView.I0;
                        if (vy1Var5 != null && vy1Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (yv1Var2 != null) {
                            an5 an5Var = yv1Var2.R1;
                            if (an5Var != null) {
                                if (an5Var.c0) {
                                    an5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            yv1Var2.R1 = null;
                            if (z3) {
                                z2 = true;
                                pz1Var3.A(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        pz1Var3.A(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                float f14 = ChatActivityEnterView.s9;
                ib ibVar3 = chatActivityEnterView.b0;
                if ((ibVar3 == null || !ibVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.v1();
                    return;
                }
                return;
            case 5:
                float f15 = ChatActivityEnterView.s9;
                zz1 zz1Var2 = chatActivityEnterView.R3;
                if (zz1Var2 != null) {
                    zz1Var2.U();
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
                    uz1 D = chatActivityEnterView.D();
                    chatActivityEnterView.U2 = D;
                    j61 d = j61.d(chatActivityEnterView.U);
                    String str2 = chatActivityEnterView.T2.link;
                    String str3 = D.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = D.b;
                    hx1 hx1Var = new hx1(chatActivityEnterView, (byte) 8);
                    eub c2 = d.c(str2);
                    if (c2 != null) {
                        u4c u4cVar = new u4c();
                        u4cVar.message = str3;
                        u4cVar.entities = arrayList3;
                        u4cVar.title = c2.title;
                        d.b(c2, u4cVar, hx1Var);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                float f17 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.W0.getVisibility() == 0 && chatActivityEnterView.W0.getAlpha() == 1.0f && !chatActivityEnterView.c4) {
                    if (!chatActivityEnterView.r3 || (vy1Var = chatActivityEnterView.I0) == null || !vy1Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.y();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (pz1Var = chatActivityEnterView.Y0) != null) {
                                pz1Var.N(false);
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
                ty1 ty1Var = chatActivityEnterView.q0;
                if (!z5) {
                    if (ty1Var == null) {
                        ty1 ty1Var2 = new ty1(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.q0 = ty1Var2;
                        ov ovVar = ty1Var2.c;
                        chatActivityEnterView.getContext();
                        ovVar.setLayoutManager(new xb6());
                        ov ovVar2 = chatActivityEnterView.q0.c;
                        zq0 zq0Var = new zq0();
                        zq0Var.d = new ArrayList();
                        zq0Var.e = new ArrayList();
                        zq0Var.f = new ArrayList();
                        chatActivityEnterView.r0 = zq0Var;
                        ovVar2.setAdapter(zq0Var);
                        chatActivityEnterView.q0.c.setOnItemClickListener(new uy1(chatActivityEnterView));
                        chatActivityEnterView.q0.c.setOnItemLongClickListener(new jy1(chatActivityEnterView));
                        chatActivityEnterView.q0.setClipToPadding(false);
                        chatActivityEnterView.e2.addView(chatActivityEnterView.q0, euh.e(-1, -1, 80));
                        chatActivityEnterView.q0.setVisibility(8);
                        sp6 sp6Var = chatActivityEnterView.V8;
                        if (sp6Var != null) {
                            chatActivityEnterView.r0.E(sp6Var);
                        }
                        chatActivityEnterView.B2();
                    }
                    ty1 ty1Var3 = chatActivityEnterView.q0;
                    if (ty1Var3.getVisibility() != 0) {
                        ty1Var3.setVisibility(0);
                        ty1Var3.c.B0(0);
                        ty1Var3.n = true;
                        ty1Var3.f = false;
                        return;
                    } else if (ty1Var3.f) {
                        ty1Var3.f = false;
                        ty1Var3.a();
                        ty1Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (ty1Var != null) {
                    ty1Var.c();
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
                vy1 vy1Var6 = chatActivityEnterView.I0;
                if (vy1Var6 == null) {
                    str = "";
                } else {
                    str = vy1Var6.getText().toString();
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
                qy1 qy1Var = chatActivityEnterView.R0;
                if (qy1Var != null && qy1Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                qk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new hy1(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                return;
            case 14:
                float f24 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                qy1 qy1Var2 = chatActivityEnterView3.R0;
                if (qy1Var2 != null && qy1Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.L1(true, 2147483646, 0, 0L, true);
                return;
            case 15:
                float f25 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                qy1 qy1Var3 = chatActivityEnterView4.R0;
                if (qy1Var3 != null && qy1Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.L1(false, 0, 0, 0L, true);
                return;
            case 16:
                float f26 = ChatActivityEnterView.s9;
                be7 be7Var = chatActivityEnterView.P0;
                if (be7Var == null || be7Var.x0) {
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
                    if (chatActivityEnterView.M1 && !chatActivityEnterView.W1 && (xf9Var = chatActivityEnterView.l1) != null && chatActivityEnterView.T3 != null && xf9Var.getVisibility() == 0 && chatActivityEnterView.l1.getWidth() > 0 && (lc9Var = chatActivityEnterView.k1) != null) {
                        if (chatActivityEnterView.l1.V0 == null) {
                            lc9Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.l1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                            chatActivityEnterView.D5 = null;
                            float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - nm.M(3.0f);
                            chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                            wx1 wx1Var = chatActivityEnterView.j2;
                            if (wx1Var != null) {
                                wx1Var.invalidate();
                            }
                            nm.i3(new oj1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                            chatActivityEnterView.I5.setInterpolator(i63.g);
                            chatActivityEnterView.I5.addUpdateListener(new pw1(chatActivityEnterView, (byte) 6));
                            chatActivityEnterView.I5.start();
                            sof sofVar = chatActivityEnterView.u1;
                            if (sofVar != null && (iofVar = sofVar.R) != null && iofVar.T) {
                                iofVar.T = false;
                                iofVar.h0 = -1;
                                iofVar.invalidate();
                            }
                            xf9 xf9Var2 = chatActivityEnterView.l1;
                            ky1 ky1Var = new ky1(chatActivityEnterView);
                            RectF rectF = xf9Var2.i0;
                            k5b k5bVar = xf9Var2.L0;
                            if (xf9Var2.V0 == null && !xf9Var2.Z0) {
                                int width2 = xf9Var2.getWidth();
                                int height2 = xf9Var2.getHeight();
                                if (xf9Var2.g0 && width2 > 0 && height2 > 0) {
                                    xf9Var2.setPlaying(false);
                                    xf9Var2.s0 = false;
                                    xf9Var2.c0 = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f28 = width2;
                                        rectF.set(0.0f, 0.0f, f28, height2);
                                        xf9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i14 = width2;
                                        int i15 = height2;
                                        xf9Var2.c1 = xf9Var2.f();
                                        if (width < f28 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        xf9Var2.b1 = z4;
                                        int max = Math.max(1, Math.round(nm.p * 0.75f));
                                        int i16 = 0;
                                        for (int i17 = 0; i17 < i15; i17 += max) {
                                            for (int i18 = 0; i18 < i14; i18 += max) {
                                                int i19 = iArr4[(i17 * i14) + i18];
                                                if ((i19 >>> 24) > 60) {
                                                    if (xf9Var2.e(i19)) {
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
                                        k5bVar.a();
                                        k5bVar.T = 0.0f;
                                        k5bVar.S = 0.0f;
                                        k5bVar.e(xf9Var2.c1);
                                        k5bVar.b = k5b.l(yle.u0(yle.Je, xf9Var2.a), xf9Var2.c1);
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
                                                    float c3 = xf9.c(i26 + 3);
                                                    if (xf9Var2.e(i24)) {
                                                        f6 = f30;
                                                    } else {
                                                        f6 = f3;
                                                    }
                                                    if (c3 <= f6) {
                                                        if (xf9Var2.b1) {
                                                            f7 = i23 / f28;
                                                        } else {
                                                            f7 = 1.0f - (i23 / f28);
                                                        }
                                                        float c4 = xf9.c(i26 + 13) * 0.04f;
                                                        float c5 = xf9.c(i26 + 11);
                                                        float f31 = c5 - 0.5f;
                                                        i8 = i15;
                                                        float f32 = max;
                                                        i6 = max;
                                                        float f33 = (f31 * f32) + i23;
                                                        float f34 = i20;
                                                        i7 = i20;
                                                        float c6 = xf9.c(i26 + 12) - 0.5f;
                                                        float f35 = (c6 * f32) + f34;
                                                        f5 = f3;
                                                        float g = oq1.g(c5, 0.25f, 0.25f, width - f33, f33);
                                                        f4 = height;
                                                        xf9Var2.L0.j(f33, f35, g, Math.min(f35, f4) - (((xf9.c(i26 + 14) * 9.0f) + 3.0f) * f29), h50.y(c6, 4.0f, f29, width), h50.y(f31, 4.0f, f29, f4), mob.A(f7, 0.3f, 0.8f, (xf9.c(i26 + 15) * 0.2f) + 0.45f), ((c4 + (0.42f * f7)) * 760.0f) / 1000.0f);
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
                                        xf9Var2.V0 = createBitmap;
                                        xf9Var2.W0 = i21;
                                        xf9Var2.Y0 = ky1Var;
                                        xf9Var2.X0 = SystemClock.uptimeMillis();
                                        xf9Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        ky1Var.a();
                                        return;
                                    }
                                }
                                ky1Var.a();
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
                    vy1 vy1Var7 = chatActivityEnterView.I0;
                    if (vy1Var7 != null) {
                        vy1Var7.requestFocus();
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
                    vy1 vy1Var8 = chatActivityEnterView.I0;
                    if (vy1Var8 != null) {
                        vy1Var8.requestFocus();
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
                if (chatActivityEnterView.q9 == 3 && (zz1Var = chatActivityEnterView.R3) != null) {
                    zz1Var.K0();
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
                zz1 zz1Var3 = chatActivityEnterView.R3;
                if (zz1Var3 != null && !zz1Var3.d()) {
                    zz1 zz1Var4 = chatActivityEnterView.R3;
                    g02 g02Var = chatActivityEnterView.J0;
                    zz1Var4.E0(g02Var, ((bwa) g02Var.c).getText(), true);
                    return;
                }
                return;
        }
    }
}
