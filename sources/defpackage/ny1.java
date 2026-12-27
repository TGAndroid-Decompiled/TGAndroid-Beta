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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.l;
public final class ny1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public ny1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.s9;
        SharedPreferences.Editor edit = kq7.w1(chatActivityEnterView.U).d4.edit();
        if (hm0.d(chatActivityEnterView.H3.z8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (kq7.w1(chatActivityEnterView.U).r4.T0.f && kq7.w1(chatActivityEnterView.U).r4.S0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull c2 = kq7.w1(chatActivityEnterView.U).c2(mfe.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().z8 == null || !chatActivityEnterView.getParentFragment().z8.display_gifts_button) && (c2 == null || !c2.display_gifts_button)) {
            an.W3(chatActivityEnterView.C2, false);
        }
        TLRPC.User j = chatActivityEnterView.getParentFragment().j();
        if (j == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().z8 != null && hm0.e(chatActivityEnterView.getParentFragment().z8.birthday)) {
            z = true;
        } else {
            z = false;
        }
        df dfVar = new df(3, null, chatActivityEnterView.getContext());
        dfVar.r(200L);
        dfVar.setOnCancelListener(new xv0(chatActivityEnterView, jq0.l(chatActivityEnterView.U, null, new ry1(chatActivityEnterView, dfVar, j, z, (byte) 0)), (byte) 3));
    }

    @Override
    public final void onClick(View view) {
        ChatActivityEnterView.RecordCircle recordCircle;
        TLRPC.Peer peer;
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
        j12 j12Var;
        p02 p02Var;
        String str;
        jn9 jn9Var;
        tj9 tj9Var;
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
        bue bueVar;
        t12 t12Var;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i9 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f8 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.m0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.l0();
                    nt3 nt3Var = chatActivityEnterView.m1;
                    if (nt3Var != null && nt3Var.s()) {
                        nt3 nt3Var2 = chatActivityEnterView.m1;
                        if (nt3Var2.s0 && nt3Var2.s()) {
                            nt3Var2.v();
                        }
                    } else {
                        nt3 nt3Var3 = chatActivityEnterView.m1;
                        if (nt3Var3 != null && nt3Var3.r()) {
                            p02 p02Var2 = chatActivityEnterView.I0;
                            if (p02Var2 != null) {
                                p02Var2.setText("");
                            }
                            chatActivityEnterView.m1.o();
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
                kb kbVar = chatActivityEnterView.b0;
                if ((kbVar == null || !kbVar.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.F0();
                    return;
                }
                return;
            case 2:
                float f10 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                rx1 rx1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.o9 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.Z0()) {
                    chatActivityEnterView2.v0 = new fy1(chatActivityEnterView2, (byte) 18);
                    if (chatActivityEnterView2.o9) {
                        chatActivityEnterView2.R0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.R0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.e() > an.M(20.0f)) {
                    int s0 = chatActivityEnterView2.R3.s0();
                    int e = chatActivityEnterView2.R3.e();
                    if (e <= an.M(20.0f)) {
                        s0 += e;
                    }
                    if (chatActivityEnterView2.a1) {
                        s0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (s0 < an.M(200.0f)) {
                        chatActivityEnterView2.y0 = new fy1(chatActivityEnterView2, (byte) 19);
                        chatActivityEnterView2.W();
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.p() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    f02 f02Var = chatActivityEnterView2.u0;
                    if (f02Var != null) {
                        f02Var.e = false;
                        f02Var.l(new z8b[0]);
                        return;
                    }
                    kq7 w1 = kq7.w1(chatActivityEnterView2.U);
                    if (chatActivityEnterView2.o9) {
                        peer = chatActivityEnterView2.R3.f();
                    } else {
                        kq7.w1(chatActivityEnterView2.U).O0(Long.valueOf(-chatActivityEnterView2.I3));
                        TLRPC.ChatFull P0 = kq7.w1(chatActivityEnterView2.U).P0(-chatActivityEnterView2.I3);
                        if (P0 != null) {
                            peer2 = P0.default_send_as;
                        }
                        TLRPC.Peer peer3 = peer2;
                        peer2 = P0;
                        peer = peer3;
                    }
                    if (peer == null && chatActivityEnterView2.R3.p() != null && !chatActivityEnterView2.R3.p().peers.isEmpty()) {
                        peer = chatActivityEnterView2.R3.p().peers.get(0).peer;
                    }
                    TLRPC.Peer peer4 = peer;
                    boolean V = yg2.V(w1.O0(Long.valueOf(-chatActivityEnterView2.I3)));
                    if (chatActivityEnterView2.o9) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        rx1Var.getParentLayout().getOverlayContainerView();
                    }
                    f02 f02Var2 = new f02(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, w1, V, peer4, chatActivityEnterView2.R3.p(), new dg(chatActivityEnterView2, peer2, w1, (byte) 19), chatActivityEnterView2.N4);
                    chatActivityEnterView2.u0 = f02Var2;
                    f02Var2.e = true;
                    f02Var2.c = (short) 220;
                    f02Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.u0.setClippingEnabled(true);
                    chatActivityEnterView2.u0.setFocusable(true);
                    chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.u0.setInputMethodMode(2);
                    chatActivityEnterView2.u0.setSoftInputMode(0);
                    chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.u0.b = false;
                    int i10 = -an.M(4.0f);
                    int[] iArr = new int[2];
                    if (an.S1() && rx1Var != null) {
                        rx1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i10;
                    } else {
                        i = i10;
                    }
                    int s02 = chatActivityEnterView2.R3.s0();
                    int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                    int e2 = chatActivityEnterView2.R3.e();
                    if (e2 <= an.M(20.0f)) {
                        s02 += e2;
                    }
                    if (chatActivityEnterView2.a1) {
                        s02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i11 = (i10 << 1) + s02;
                    if (rx1Var != null && rx1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = an.m;
                    }
                    if (measuredHeight < (i11 - i2) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i10) - an.M(2.0f);
                    } else {
                        if (rx1Var != null && rx1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = an.m;
                        }
                        chatActivityEnterView2.u0.p.getLayoutParams().height = ((s02 - i3) - an.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final f02 f02Var3 = chatActivityEnterView2.u0;
                    View view2 = f02Var3.v;
                    oo9 oo9Var = f02Var3.w;
                    TLRPC.Peer peer5 = f02Var3.s;
                    aqa aqaVar = f02Var3.p;
                    af6 af6Var = f02Var3.u;
                    ArrayList arrayList = f02Var3.A;
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj = arrayList.get(i12);
                        i12++;
                        ((z8b) obj).d();
                    }
                    arrayList.clear();
                    af6Var.setPivotX(an.M(8.0f));
                    af6Var.setPivotY(af6Var.getMeasuredHeight() - an.M(8.0f));
                    aqaVar.setPivotX(0.0f);
                    aqaVar.setPivotY(0.0f);
                    ArrayList<s8c> arrayList2 = f02Var3.t.peers;
                    if (peer5 != null) {
                        int M = an.M(54.0f);
                        c = 2;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        int i13 = 0;
                        while (i13 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i13).peer;
                            View view3 = view2;
                            oo9 oo9Var2 = oo9Var;
                            long j = peer6.channel_id;
                            if (j == 0 || j != peer5.channel_id) {
                                long j2 = peer6.user_id;
                                if (j2 == 0 || j2 != peer5.user_id) {
                                    long j3 = peer6.chat_id;
                                    if (j3 == 0 || j3 != peer5.chat_id) {
                                        i13++;
                                        view2 = view3;
                                        oo9Var = oo9Var2;
                                    }
                                }
                            }
                            if (i13 != arrayList2.size() - 1 && oo9Var2.getMeasuredHeight() < size2) {
                                i5 = oo9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            f02Var3.x.g1(i13, (size2 - ((arrayList2.size() - 2) * M)) + an.M(7.0f) + i5);
                            if (oo9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 2;
                    }
                    af6Var.setScaleX(0.25f);
                    af6Var.setScaleY(0.25f);
                    aqaVar.setAlpha(0.25f);
                    z8b z8bVar = new z8b(af6Var, z8b.q);
                    z8bVar.m = xr1.k(1.0f, 750.0f, 1.0f);
                    z8bVar.b(new gz3() {
                        @Override
                        public final void a(z8b z8bVar2, float f11, float f12) {
                            byte b3 = r2;
                            f02 f02Var4 = f02Var3;
                            switch (b3) {
                                case 0:
                                    f02Var4.p.setScaleX(1.0f / f11);
                                    return;
                                default:
                                    f02Var4.p.setScaleY(1.0f / f11);
                                    return;
                            }
                        }
                    });
                    z8b z8bVar2 = new z8b(af6Var, z8b.r);
                    z8bVar2.m = xr1.k(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    z8bVar2.b(new gz3() {
                        @Override
                        public final void a(z8b z8bVar22, float f11, float f12) {
                            byte b32 = b3;
                            f02 f02Var4 = f02Var3;
                            switch (b32) {
                                case 0:
                                    f02Var4.p.setScaleX(1.0f / f11);
                                    return;
                                default:
                                    f02Var4.p.setScaleY(1.0f / f11);
                                    return;
                            }
                        }
                    });
                    ez3 ez3Var = z8b.v;
                    z8b z8bVar3 = new z8b(af6Var, ez3Var);
                    z8bVar3.m = xr1.k(1.0f, 750.0f, 1.0f);
                    z8b z8bVar4 = new z8b(aqaVar, ez3Var);
                    z8bVar4.m = xr1.k(1.0f, 750.0f, 1.0f);
                    z8b[] z8bVarArr = new z8b[4];
                    z8bVarArr[0] = z8bVar;
                    z8bVarArr[1] = z8bVar2;
                    z8bVarArr[c] = z8bVar3;
                    z8bVarArr[3] = z8bVar4;
                    for (z8b z8bVar5 : Arrays.asList(z8bVarArr)) {
                        arrayList.add(z8bVar5);
                        z8bVar5.a(new s41(f02Var3, z8bVar5, (byte) 6));
                        z8bVar5.h();
                    }
                    f02 f02Var4 = chatActivityEnterView2.u0;
                    chatActivityEnterView2.w0 = i;
                    chatActivityEnterView2.x0 = i4;
                    f02Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.t0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                float f11 = ChatActivityEnterView.s9;
                rx1 rx1Var2 = chatActivityEnterView.H3;
                oz1 oz1Var = chatActivityEnterView.U0;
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
                        ofFloat.addUpdateListener(new lp1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.b7.addListener(new v7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(d93.i);
                        chatActivityEnterView.b7.start();
                        return;
                    }
                    return;
                }
                kb kbVar2 = chatActivityEnterView.b0;
                if (kbVar2 == null || !kbVar2.f) {
                    if (oz1Var.x) {
                        y66 y66Var = chatActivityEnterView.Q8;
                        if (y66Var != null) {
                            y66Var.v();
                            chatActivityEnterView.Q8 = null;
                            return;
                        }
                        p02 p02Var3 = chatActivityEnterView.I0;
                        if (p02Var3 != null && rx1Var2 != null) {
                            p02Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.e2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            y66 y66Var2 = new y66(frameLayout, chatActivityEnterView.N4, oz1Var, false, false, true);
                            y66Var2.p0 = an.M(280.0f);
                            rx1.M6(new cg7(y66Var2, chatActivityEnterView.I0), rx1Var2.h, true, true, true, true);
                            y66Var2.l0 = true;
                            y66Var2.p = new xk1(chatActivityEnterView, y66Var2, (byte) 28);
                            chatActivityEnterView.Q8 = y66Var2;
                            y66Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.E0) {
                        chatActivityEnterView.p2();
                        return;
                    } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 0) {
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            j12 j12Var2 = chatActivityEnterView.Y0;
                            if (j12Var2 != null) {
                                j12Var2.r(false);
                            }
                            p02 p02Var4 = chatActivityEnterView.I0;
                            if (p02Var4 != null) {
                                p02Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.r4) {
                            chatActivityEnterView.g2(false, true, false, true);
                            chatActivityEnterView.d4 = true;
                            an.i3(new bz1(chatActivityEnterView, (byte) 7), 200L);
                            return;
                        }
                        chatActivityEnterView.v1();
                        return;
                    } else {
                        chatActivityEnterView.o2(1, 0, true, true);
                        j12 j12Var3 = chatActivityEnterView.Y0;
                        p02 p02Var5 = chatActivityEnterView.I0;
                        if (p02Var5 != null && p02Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (rx1Var2 != null) {
                            ns5 ns5Var = rx1Var2.R1;
                            if (ns5Var != null) {
                                if (ns5Var.c0) {
                                    ns5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            rx1Var2.R1 = null;
                            if (z3) {
                                z2 = true;
                                j12Var3.A(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        j12Var3.A(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                float f12 = ChatActivityEnterView.s9;
                kb kbVar3 = chatActivityEnterView.b0;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.z1();
                    return;
                }
                return;
            case 5:
                float f13 = ChatActivityEnterView.s9;
                t12 t12Var2 = chatActivityEnterView.R3;
                if (t12Var2 != null) {
                    t12Var2.Y();
                    return;
                }
                return;
            case 6:
                float f14 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.f0;
                        if (numberTextView != null) {
                            an.F3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.f0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    o12 D = chatActivityEnterView.D();
                    chatActivityEnterView.U2 = D;
                    l71 d = l71.d(chatActivityEnterView.U);
                    String str2 = chatActivityEnterView.T2.link;
                    String str3 = D.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = D.b;
                    bz1 bz1Var = new bz1(chatActivityEnterView, (byte) 8);
                    TL_account.TL_businessChatLink c2 = d.c(str2);
                    if (c2 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList3;
                        tL_inputBusinessChatLink.title = c2.title;
                        d.b(c2, tL_inputBusinessChatLink, bz1Var);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                float f15 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.W0.getVisibility() == 0 && chatActivityEnterView.W0.getAlpha() == 1.0f && !chatActivityEnterView.c4) {
                    if (!chatActivityEnterView.r3 || (p02Var = chatActivityEnterView.I0) == null || !p02Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.y();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.R(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (j12Var = chatActivityEnterView.Y0) != null) {
                                j12Var.M(false);
                            }
                        } else if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.Y0.M(true);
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
                float f16 = ChatActivityEnterView.s9;
                chatActivityEnterView.s1();
                return;
            case 9:
                float f17 = ChatActivityEnterView.s9;
                yr0 yr0Var = chatActivityEnterView.p0;
                boolean z5 = yr0Var.w;
                yr0Var.setOpened(!z5);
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
                        an.i3(new bz1(chatActivityEnterView, (byte) 22), 275L);
                        chatActivityEnterView.Q0(false);
                        return;
                    }
                    return;
                }
                n02 n02Var = chatActivityEnterView.q0;
                if (!z5) {
                    if (n02Var == null) {
                        n02 n02Var2 = new n02(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.q0 = n02Var2;
                        cw cwVar = n02Var2.c;
                        chatActivityEnterView.getContext();
                        cwVar.setLayoutManager(new xh6());
                        cw cwVar2 = chatActivityEnterView.q0.c;
                        ?? to9Var = new to9();
                        to9Var.c = new ArrayList();
                        to9Var.d = new ArrayList();
                        to9Var.e = new ArrayList();
                        chatActivityEnterView.r0 = to9Var;
                        cwVar2.setAdapter(to9Var);
                        chatActivityEnterView.q0.c.setOnItemClickListener(new o02(chatActivityEnterView));
                        chatActivityEnterView.q0.c.setOnItemLongClickListener(new d02(chatActivityEnterView));
                        chatActivityEnterView.q0.setClipToPadding(false);
                        chatActivityEnterView.e2.addView(chatActivityEnterView.q0, tzg.e(-1, -1, 80));
                        chatActivityEnterView.q0.setVisibility(8);
                        fv6 fv6Var = chatActivityEnterView.V8;
                        if (fv6Var != null) {
                            chatActivityEnterView.r0.E(fv6Var);
                        }
                        chatActivityEnterView.B2();
                    }
                    n02 n02Var3 = chatActivityEnterView.q0;
                    if (n02Var3.getVisibility() != 0) {
                        n02Var3.setVisibility(0);
                        n02Var3.c.B0(0);
                        n02Var3.n = true;
                        n02Var3.f = false;
                        return;
                    } else if (n02Var3.f) {
                        n02Var3.f = false;
                        n02Var3.a();
                        n02Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (n02Var != null) {
                    n02Var.c();
                    return;
                } else {
                    return;
                }
            case 10:
                float f18 = ChatActivityEnterView.s9;
                chatActivityEnterView.w1();
                return;
            case 11:
                float f19 = ChatActivityEnterView.s9;
                chatActivityEnterView.w1();
                return;
            case 12:
                float f20 = ChatActivityEnterView.s9;
                p02 p02Var6 = chatActivityEnterView.I0;
                if (p02Var6 == null) {
                    str = "";
                } else {
                    str = p02Var6.getText().toString();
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
                k02 k02Var = chatActivityEnterView.R0;
                if (k02Var != null && k02Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                dl.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new b02(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                return;
            case 14:
                float f22 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                k02 k02Var2 = chatActivityEnterView3.R0;
                if (k02Var2 != null && k02Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.L1(true, 2147483646, 0, 0L, true);
                return;
            case 15:
                float f23 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                k02 k02Var3 = chatActivityEnterView4.R0;
                if (k02Var3 != null && k02Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.L1(false, 0, 0, 0L, true);
                return;
            case 16:
                float f24 = ChatActivityEnterView.s9;
                vj7 vj7Var = chatActivityEnterView.P0;
                if (vj7Var == null || vj7Var.x0) {
                    AnimatorSet animatorSet = chatActivityEnterView.l3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.j0 == null) {
                        chatActivityEnterView.K1();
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
                    if (chatActivityEnterView.M1 && !chatActivityEnterView.W1 && (jn9Var = chatActivityEnterView.l1) != null && chatActivityEnterView.T3 != null && jn9Var.getVisibility() == 0 && chatActivityEnterView.l1.getWidth() > 0 && (tj9Var = chatActivityEnterView.k1) != null) {
                        if (chatActivityEnterView.l1.V0 == null) {
                            tj9Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.l1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                            chatActivityEnterView.D5 = null;
                            float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - an.M(3.0f);
                            chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                            qz1 qz1Var = chatActivityEnterView.j2;
                            if (qz1Var != null) {
                                qz1Var.invalidate();
                            }
                            an.i3(new xk1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                            chatActivityEnterView.I5.setInterpolator(d93.g);
                            chatActivityEnterView.I5.addUpdateListener(new jy1(chatActivityEnterView, (byte) 6));
                            chatActivityEnterView.I5.start();
                            lue lueVar = chatActivityEnterView.u1;
                            if (lueVar != null && (bueVar = lueVar.R) != null && bueVar.T) {
                                bueVar.T = false;
                                bueVar.h0 = -1;
                                bueVar.invalidate();
                            }
                            jn9 jn9Var2 = chatActivityEnterView.l1;
                            e02 e02Var = new e02(chatActivityEnterView);
                            RectF rectF = jn9Var2.i0;
                            veb vebVar = jn9Var2.L0;
                            if (jn9Var2.V0 == null && !jn9Var2.Z0) {
                                int width2 = jn9Var2.getWidth();
                                int height2 = jn9Var2.getHeight();
                                if (jn9Var2.g0 && width2 > 0 && height2 > 0) {
                                    jn9Var2.setPlaying(false);
                                    jn9Var2.s0 = false;
                                    jn9Var2.c0 = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f26 = width2;
                                        rectF.set(0.0f, 0.0f, f26, height2);
                                        jn9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i14 = width2;
                                        int i15 = height2;
                                        jn9Var2.c1 = jn9Var2.f();
                                        if (width < f26 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        jn9Var2.b1 = z4;
                                        int max = Math.max(1, Math.round(an.p * 0.75f));
                                        int i16 = 0;
                                        for (int i17 = 0; i17 < i15; i17 += max) {
                                            for (int i18 = 0; i18 < i14; i18 += max) {
                                                int i19 = iArr4[(i17 * i14) + i18];
                                                if ((i19 >>> 24) > 60) {
                                                    if (jn9Var2.e(i19)) {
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
                                        vebVar.a();
                                        vebVar.T = 0.0f;
                                        vebVar.S = 0.0f;
                                        vebVar.e(jn9Var2.c1);
                                        vebVar.b = veb.l(ord.u0(ord.Je, jn9Var2.a), jn9Var2.c1);
                                        float f27 = an.p;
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
                                                    float c3 = jn9.c(i26 + 3);
                                                    if (jn9Var2.e(i24)) {
                                                        f6 = f28;
                                                    } else {
                                                        f6 = f3;
                                                    }
                                                    if (c3 <= f6) {
                                                        if (jn9Var2.b1) {
                                                            f7 = i23 / f26;
                                                        } else {
                                                            f7 = 1.0f - (i23 / f26);
                                                        }
                                                        float c4 = jn9.c(i26 + 13) * 0.04f;
                                                        float c5 = jn9.c(i26 + 11);
                                                        float f29 = c5 - 0.5f;
                                                        i8 = i15;
                                                        float f30 = max;
                                                        i6 = max;
                                                        float f31 = (f29 * f30) + i23;
                                                        float f32 = i20;
                                                        i7 = i20;
                                                        float c6 = jn9.c(i26 + 12) - 0.5f;
                                                        float f33 = (c6 * f30) + f32;
                                                        f5 = f3;
                                                        float g = xr1.g(c5, 0.25f, 0.25f, width - f31, f31);
                                                        f4 = height;
                                                        jn9Var2.L0.j(f31, f33, g, Math.min(f33, f4) - (((jn9.c(i26 + 14) * 9.0f) + 3.0f) * f27), w50.y(c6, 4.0f, f27, width), w50.y(f29, 4.0f, f27, f4), ayb.A(f7, 0.3f, 0.8f, (jn9.c(i26 + 15) * 0.2f) + 0.45f), ((c4 + (0.42f * f7)) * 760.0f) / 1000.0f);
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
                                        jn9Var2.V0 = createBitmap;
                                        jn9Var2.W0 = i21;
                                        jn9Var2.Y0 = e02Var;
                                        jn9Var2.X0 = SystemClock.uptimeMillis();
                                        jn9Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        e02Var.a();
                                        return;
                                    }
                                }
                                e02Var.a();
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
                float f34 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    p02 p02Var7 = chatActivityEnterView.I0;
                    if (p02Var7 != null) {
                        p02Var7.requestFocus();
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
                    p02 p02Var8 = chatActivityEnterView.I0;
                    if (p02Var8 != null) {
                        p02Var8.requestFocus();
                    }
                    chatActivityEnterView.u1();
                }
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.g2(false, false, false, true);
                    return;
                }
                return;
            case 19:
                float f35 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.q9 == 3 && (t12Var = chatActivityEnterView.R3) != null) {
                    t12Var.X0();
                    return;
                }
                return;
            case 20:
                a(view);
                return;
            case 21:
                float f36 = ChatActivityEnterView.s9;
                chatActivityEnterView.x0();
                return;
            default:
                float f37 = ChatActivityEnterView.s9;
                t12 t12Var3 = chatActivityEnterView.R3;
                if (t12Var3 != null && !t12Var3.d()) {
                    t12 t12Var4 = chatActivityEnterView.R3;
                    a22 a22Var = chatActivityEnterView.J0;
                    t12Var4.J0(a22Var, ((i5b) a22Var.c).getText(), true);
                    return;
                }
                return;
        }
    }
}
