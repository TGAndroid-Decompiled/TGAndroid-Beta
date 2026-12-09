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
public final class ax1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public ax1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.W7;
        SharedPreferences.Editor edit = xi7.s1(chatActivityEnterView.R).a4.edit();
        boolean z = true;
        if (yk0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (xi7.s1(chatActivityEnterView.R).n4.N0.f && xi7.s1(chatActivityEnterView.R).n4.M0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = xi7.s1(chatActivityEnterView.R).Y1(njc.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            bm.U3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().t8 == null || !yk0.e(chatActivityEnterView.getParentFragment().t8.birthday)) {
            z = false;
        }
        de deVar = new de(3, null, chatActivityEnterView.getContext());
        deVar.r(200L);
        deVar.setOnCancelListener(new pu0(chatActivityEnterView, wo0.l(chatActivityEnterView.R, null, new hx1(chatActivityEnterView, deVar, i2, z)), (byte) 3));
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
        char c2;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        FrameLayout frameLayout;
        float f;
        xz1 xz1Var;
        ez1 ez1Var;
        String str;
        i02 i02Var;
        be9 be9Var;
        la9 la9Var;
        boolean z4;
        float f2;
        float f3;
        float f4;
        int i6;
        int i7;
        float f5;
        float f6;
        float f7;
        float f8;
        dwc dwcVar;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i8 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i9 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    lp3 lp3Var = chatActivityEnterView.j1;
                    if (lp3Var != null && lp3Var.s()) {
                        lp3 lp3Var2 = chatActivityEnterView.j1;
                        if (lp3Var2.p0 && lp3Var2.s()) {
                            lp3Var2.v();
                        }
                    } else {
                        lp3 lp3Var3 = chatActivityEnterView.j1;
                        if (lp3Var3 != null && lp3Var3.r()) {
                            ez1 ez1Var2 = chatActivityEnterView.F0;
                            if (ez1Var2 != null) {
                                ez1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    }
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.u3 = false;
                        chatActivityEnterView.X1 = 0L;
                        chatActivityEnterView.B2(2, true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                int i10 = ChatActivityEnterView.W7;
                kb kbVar = chatActivityEnterView.V;
                if ((kbVar == null || !kbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.Y0();
                    return;
                }
                return;
            case 2:
                int i11 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                kw1 kw1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.S7 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.T0()) {
                    chatActivityEnterView2.s0 = new xw1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.S7) {
                        chatActivityEnterView2.N0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.N0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.i() > bm.M(20.0f)) {
                    int E0 = chatActivityEnterView2.O3.E0();
                    int i12 = chatActivityEnterView2.O3.i();
                    if (i12 <= bm.M(20.0f)) {
                        E0 += i12;
                    }
                    if (chatActivityEnterView2.X0) {
                        E0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (E0 < bm.M(200.0f)) {
                        chatActivityEnterView2.v0 = new xw1(chatActivityEnterView2, (byte) 17);
                        chatActivityEnterView2.V();
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.w() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    uy1 uy1Var = chatActivityEnterView2.r0;
                    if (uy1Var != null) {
                        uy1Var.e = false;
                        uy1Var.l(new fya[0]);
                        return;
                    }
                    xi7 s1 = xi7.s1(chatActivityEnterView2.R);
                    if (chatActivityEnterView2.S7) {
                        peer = chatActivityEnterView2.O3.j();
                    } else {
                        xi7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                        TLRPC.ChatFull N0 = xi7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                        if (N0 != null) {
                            peer2 = N0.default_send_as;
                        }
                        TLRPC.Peer peer3 = peer2;
                        peer2 = N0;
                        peer = peer3;
                    }
                    if (peer == null && chatActivityEnterView2.O3.w() != null && !chatActivityEnterView2.O3.w().peers.isEmpty()) {
                        peer = chatActivityEnterView2.O3.w().peers.get(0).peer;
                    }
                    TLRPC.Peer peer4 = peer;
                    boolean V = we2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                    if (chatActivityEnterView2.S7) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        kw1Var.getParentLayout().getOverlayContainerView();
                    }
                    uy1 uy1Var2 = new uy1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer4, chatActivityEnterView2.O3.w(), new cf(chatActivityEnterView2, peer2, s1, (byte) 19), chatActivityEnterView2.K4);
                    chatActivityEnterView2.r0 = uy1Var2;
                    uy1Var2.e = true;
                    uy1Var2.c = (short) 220;
                    uy1Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.r0.setClippingEnabled(true);
                    chatActivityEnterView2.r0.setFocusable(true);
                    chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.r0.setInputMethodMode(2);
                    chatActivityEnterView2.r0.setSoftInputMode(0);
                    chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.r0.b = false;
                    int i13 = -bm.M(4.0f);
                    int[] iArr = new int[2];
                    if (bm.R1() && kw1Var != null) {
                        kw1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i13;
                    } else {
                        i = i13;
                    }
                    int E02 = chatActivityEnterView2.O3.E0();
                    int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                    int i14 = chatActivityEnterView2.O3.i();
                    if (i14 <= bm.M(20.0f)) {
                        E02 += i14;
                    }
                    if (chatActivityEnterView2.X0) {
                        E02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i15 = (i13 << 1) + E02;
                    if (kw1Var != null && kw1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = bm.m;
                    }
                    if (measuredHeight < (i15 - i2) - chatActivityEnterView2.r0.q.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i13) - bm.M(2.0f);
                    } else {
                        if (kw1Var != null && kw1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = bm.m;
                        }
                        chatActivityEnterView2.r0.p.getLayoutParams().height = ((E02 - i3) - bm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final uy1 uy1Var3 = chatActivityEnterView2.r0;
                    View view2 = uy1Var3.v;
                    hf9 hf9Var = uy1Var3.w;
                    TLRPC.Peer peer5 = uy1Var3.s;
                    ufa ufaVar = uy1Var3.p;
                    i46 i46Var = uy1Var3.u;
                    ArrayList arrayList = uy1Var3.A;
                    int size = arrayList.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj = arrayList.get(i16);
                        i16++;
                        ((fya) obj).d();
                    }
                    arrayList.clear();
                    i46Var.setPivotX(bm.M(8.0f));
                    i46Var.setPivotY(i46Var.getMeasuredHeight() - bm.M(8.0f));
                    ufaVar.setPivotX(0.0f);
                    ufaVar.setPivotY(0.0f);
                    ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = uy1Var3.t.peers;
                    if (peer5 != null) {
                        int M = bm.M(54.0f);
                        c = 3;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        c2 = 2;
                        int i17 = 0;
                        while (i17 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i17).peer;
                            View view3 = view2;
                            hf9 hf9Var2 = hf9Var;
                            long j = peer6.channel_id;
                            if (j == 0 || j != peer5.channel_id) {
                                long j2 = peer6.user_id;
                                if (j2 == 0 || j2 != peer5.user_id) {
                                    long j3 = peer6.chat_id;
                                    if (j3 == 0 || j3 != peer5.chat_id) {
                                        i17++;
                                        view2 = view3;
                                        hf9Var = hf9Var2;
                                    }
                                }
                            }
                            if (i17 != arrayList2.size() - 1 && hf9Var2.getMeasuredHeight() < size2) {
                                i5 = hf9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            uy1Var3.x.g1(i17, (size2 - ((arrayList2.size() - 2) * M)) + bm.M(7.0f) + i5);
                            if (hf9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 3;
                        c2 = 2;
                    }
                    i46Var.setScaleX(0.25f);
                    i46Var.setScaleY(0.25f);
                    ufaVar.setAlpha(0.25f);
                    fya fyaVar = new fya(i46Var, fya.q);
                    fyaVar.m = nq1.l(1.0f, 750.0f, 1.0f);
                    fyaVar.b(new cv3() {
                        @Override
                        public final void a(fya fyaVar2, float f9, float f10) {
                            byte b3 = r2;
                            uy1 uy1Var4 = uy1Var3;
                            switch (b3) {
                                case 0:
                                    uy1Var4.p.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    uy1Var4.p.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    fya fyaVar2 = new fya(i46Var, fya.r);
                    fyaVar2.m = nq1.l(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    fyaVar2.b(new cv3() {
                        @Override
                        public final void a(fya fyaVar22, float f9, float f10) {
                            byte b32 = b3;
                            uy1 uy1Var4 = uy1Var3;
                            switch (b32) {
                                case 0:
                                    uy1Var4.p.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    uy1Var4.p.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    av3 av3Var = fya.v;
                    fya fyaVar3 = new fya(i46Var, av3Var);
                    fyaVar3.m = nq1.l(1.0f, 750.0f, 1.0f);
                    fya fyaVar4 = new fya(ufaVar, av3Var);
                    fyaVar4.m = nq1.l(1.0f, 750.0f, 1.0f);
                    fya[] fyaVarArr = new fya[4];
                    fyaVarArr[0] = fyaVar;
                    fyaVarArr[1] = fyaVar2;
                    fyaVarArr[c2] = fyaVar3;
                    fyaVarArr[c] = fyaVar4;
                    for (fya fyaVar5 : Arrays.asList(fyaVarArr)) {
                        arrayList.add(fyaVar5);
                        fyaVar5.a(new g31(uy1Var3, fyaVar5, (byte) 6));
                        fyaVar5.h();
                    }
                    uy1 uy1Var4 = chatActivityEnterView2.r0;
                    chatActivityEnterView2.t0 = i;
                    chatActivityEnterView2.u0 = i4;
                    uy1Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.q0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                int i18 = ChatActivityEnterView.W7;
                kw1 kw1Var2 = chatActivityEnterView.E3;
                fy1 fy1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.a7 == null) {
                        chatActivityEnterView.b7 = true;
                        if (chatActivityEnterView.B0) {
                            f = 0.5f;
                        } else {
                            f = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.a7 = ofFloat;
                        ofFloat.addUpdateListener(new co1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.a7.addListener(new v7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.a7.setDuration(180L);
                        chatActivityEnterView.a7.setInterpolator(t63.i);
                        chatActivityEnterView.a7.start();
                        return;
                    }
                    return;
                }
                kb kbVar2 = chatActivityEnterView.V;
                if (kbVar2 == null || !kbVar2.f) {
                    if (fy1Var.x) {
                        wz5 wz5Var = chatActivityEnterView.w7;
                        if (wz5Var != null) {
                            wz5Var.v();
                            chatActivityEnterView.w7 = null;
                            return;
                        }
                        ez1 ez1Var3 = chatActivityEnterView.F0;
                        if (ez1Var3 != null && kw1Var2 != null) {
                            ez1Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.b2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            wz5 wz5Var2 = new wz5(frameLayout, chatActivityEnterView.K4, fy1Var, false, false, true);
                            wz5Var2.p0 = bm.M(280.0f);
                            kw1.E6(new t87(wz5Var2, chatActivityEnterView.F0), kw1Var2.h, true, true, true, true);
                            wz5Var2.l0 = true;
                            wz5Var2.p = new hk1(chatActivityEnterView, wz5Var2, (byte) 28);
                            chatActivityEnterView.w7 = wz5Var2;
                            wz5Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.B0) {
                        chatActivityEnterView.i2();
                        return;
                    } else if (chatActivityEnterView.T0() && chatActivityEnterView.U2 == 0) {
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Y1(0, true);
                            xz1 xz1Var2 = chatActivityEnterView.V0;
                            if (xz1Var2 != null) {
                                xz1Var2.r(false);
                            }
                            ez1 ez1Var4 = chatActivityEnterView.F0;
                            if (ez1Var4 != null) {
                                ez1Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.o4) {
                            chatActivityEnterView.Z1(false, true, false, true);
                            chatActivityEnterView.a4 = true;
                            bm.g3(new qx1(chatActivityEnterView, (byte) 4), 200L);
                            return;
                        }
                        chatActivityEnterView.o1();
                        return;
                    } else {
                        chatActivityEnterView.h2(1, 0, true, true);
                        xz1 xz1Var3 = chatActivityEnterView.V0;
                        ez1 ez1Var5 = chatActivityEnterView.F0;
                        if (ez1Var5 != null && ez1Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (kw1Var2 != null) {
                            yl5 yl5Var = kw1Var2.N1;
                            if (yl5Var != null) {
                                if (yl5Var.W) {
                                    yl5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            kw1Var2.N1 = null;
                            if (z3) {
                                z2 = true;
                                xz1Var3.B(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        xz1Var3.B(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                int i19 = ChatActivityEnterView.W7;
                kb kbVar3 = chatActivityEnterView.V;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.a2();
                    return;
                }
                return;
            case 5:
                int i20 = ChatActivityEnterView.W7;
                chatActivityEnterView.l1();
                return;
            case 6:
                int i21 = ChatActivityEnterView.W7;
                chatActivityEnterView.p1();
                return;
            case 7:
                int i22 = ChatActivityEnterView.W7;
                i02 i02Var2 = chatActivityEnterView.O3;
                if (i02Var2 != null) {
                    i02Var2.m0();
                    return;
                }
                return;
            case 8:
                int i23 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            bm.D3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.c0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    d02 C = chatActivityEnterView.C();
                    chatActivityEnterView.R2 = C;
                    a61 d = a61.d(chatActivityEnterView.R);
                    String str2 = chatActivityEnterView.Q2.link;
                    String str3 = C.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                    qx1 qx1Var = new qx1(chatActivityEnterView, (byte) 5);
                    TL_account.TL_businessChatLink c3 = d.c(str2);
                    if (c3 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList3;
                        tL_inputBusinessChatLink.title = c3.title;
                        d.b(c3, tL_inputBusinessChatLink, qx1Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                int i24 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (ez1Var = chatActivityEnterView.F0) == null || !ez1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Y1(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.z();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (xz1Var = chatActivityEnterView.V0) != null) {
                                xz1Var.O(false);
                            }
                        } else if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.V0.O(true);
                        }
                        if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.Z1(!chatActivityEnterView.o4, true, false, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                int i25 = ChatActivityEnterView.W7;
                mq0 mq0Var = chatActivityEnterView.m0;
                boolean z5 = mq0Var.w;
                mq0Var.setOpened(!z5);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.J0()) {
                    if (!z5) {
                        if (!chatActivityEnterView.X0 && !chatActivityEnterView.Y0) {
                            chatActivityEnterView.r1();
                            return;
                        }
                        bm.g3(new qx1(chatActivityEnterView, (byte) 19), 275L);
                        chatActivityEnterView.M0(false);
                        return;
                    }
                    return;
                }
                cz1 cz1Var = chatActivityEnterView.n0;
                if (!z5) {
                    if (cz1Var == null) {
                        cz1 cz1Var2 = new cz1(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.n0 = cz1Var2;
                        cv cvVar = cz1Var2.c;
                        chatActivityEnterView.getContext();
                        cvVar.setLayoutManager(new ra6());
                        cv cvVar2 = chatActivityEnterView.n0.c;
                        ?? mf9Var = new mf9();
                        mf9Var.c = new ArrayList();
                        mf9Var.d = new ArrayList();
                        mf9Var.e = new ArrayList();
                        chatActivityEnterView.o0 = mf9Var;
                        cvVar2.setAdapter(mf9Var);
                        chatActivityEnterView.n0.c.setOnItemClickListener(new dz1(chatActivityEnterView));
                        chatActivityEnterView.n0.c.setOnItemLongClickListener(new sy1(chatActivityEnterView));
                        chatActivityEnterView.n0.setClipToPadding(false);
                        chatActivityEnterView.b2.addView(chatActivityEnterView.n0, k1f.e(-1, -1, 80));
                        chatActivityEnterView.n0.setVisibility(8);
                        wn6 wn6Var = chatActivityEnterView.z7;
                        if (wn6Var != null) {
                            chatActivityEnterView.o0.E(wn6Var);
                        }
                        chatActivityEnterView.s2();
                    }
                    cz1 cz1Var3 = chatActivityEnterView.n0;
                    if (cz1Var3.getVisibility() != 0) {
                        cz1Var3.setVisibility(0);
                        cz1Var3.c.z0(0);
                        cz1Var3.n = true;
                        cz1Var3.f = false;
                        return;
                    } else if (cz1Var3.f) {
                        cz1Var3.f = false;
                        cz1Var3.a();
                        cz1Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (cz1Var != null) {
                    cz1Var.c();
                    return;
                } else {
                    return;
                }
            case 11:
                int i26 = ChatActivityEnterView.W7;
                ez1 ez1Var6 = chatActivityEnterView.F0;
                if (ez1Var6 == null) {
                    str = "";
                } else {
                    str = ez1Var6.getText().toString();
                }
                int indexOf = str.indexOf(32);
                if (indexOf != -1 && indexOf != str.length() - 1) {
                    chatActivityEnterView.setFieldText(str.substring(0, indexOf + 1));
                    return;
                } else {
                    chatActivityEnterView.setFieldText("");
                    return;
                }
            case 12:
                int i27 = ChatActivityEnterView.W7;
                pc7 pc7Var = chatActivityEnterView.M0;
                if (pc7Var == null || pc7Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.D1();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                int i28 = ChatActivityEnterView.W7;
                chatActivityEnterView.p1();
                return;
            case 14:
                int i29 = ChatActivityEnterView.W7;
                zy1 zy1Var = chatActivityEnterView.O0;
                if (zy1Var != null && zy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new qy1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                return;
            case 15:
                int i30 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                zy1 zy1Var2 = chatActivityEnterView3.O0;
                if (zy1Var2 != null && zy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.E1(true, 2147483646, 0, 0L, true);
                return;
            case 16:
                int i31 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                zy1 zy1Var3 = chatActivityEnterView4.O0;
                if (zy1Var3 != null && zy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.E1(false, 0, 0, 0L, true);
                return;
            case 17:
                int i32 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.U7 == 3 && (i02Var = chatActivityEnterView.O3) != null) {
                    i02Var.k1();
                    return;
                }
                return;
            case 18:
                int i33 = ChatActivityEnterView.W7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (chatActivityEnterView.J1 && !chatActivityEnterView.T1 && (be9Var = chatActivityEnterView.i1) != null && chatActivityEnterView.Q3 != null && be9Var.getVisibility() == 0 && chatActivityEnterView.i1.getWidth() > 0 && (la9Var = chatActivityEnterView.h1) != null) {
                        if (chatActivityEnterView.i1.S0 == null) {
                            la9Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.i1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                            chatActivityEnterView.A5 = null;
                            float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - bm.M(3.0f);
                            chatActivityEnterView.A7 = SystemClock.uptimeMillis() + 380;
                            hy1 hy1Var = chatActivityEnterView.g2;
                            if (hy1Var != null) {
                                hy1Var.invalidate();
                            }
                            bm.g3(new hk1(chatActivityEnterView, tL_document, (byte) 26), 100L);
                            try {
                                chatActivityEnterView.h1.performHapticFeedback(3, 2);
                            } catch (Exception unused4) {
                            }
                            l lVar = chatActivityEnterView.D2;
                            if (lVar != null) {
                                lVar.invalidate();
                            }
                            chatActivityEnterView.H5 = 0.0f;
                            chatActivityEnterView.G5 = 0.0f;
                            ValueAnimator valueAnimator = chatActivityEnterView.F5;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            chatActivityEnterView.F5 = ofFloat2;
                            ofFloat2.setDuration(160L);
                            chatActivityEnterView.F5.setInterpolator(t63.g);
                            chatActivityEnterView.F5.addUpdateListener(new bx1(chatActivityEnterView, (byte) 0));
                            chatActivityEnterView.F5.start();
                            mwc mwcVar = chatActivityEnterView.r1;
                            if (mwcVar != null && (dwcVar = mwcVar.L) != null && dwcVar.R) {
                                dwcVar.R = false;
                                dwcVar.f0 = -1;
                                dwcVar.invalidate();
                            }
                            be9 be9Var2 = chatActivityEnterView.i1;
                            ty1 ty1Var = new ty1(chatActivityEnterView);
                            RectF rectF = be9Var2.f0;
                            w3b w3bVar = be9Var2.I0;
                            if (be9Var2.S0 == null && !be9Var2.W0) {
                                int width2 = be9Var2.getWidth();
                                int height2 = be9Var2.getHeight();
                                if (be9Var2.d0 && width2 > 0 && height2 > 0) {
                                    be9Var2.setPlaying(false);
                                    be9Var2.p0 = false;
                                    be9Var2.W = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f9 = width2;
                                        rectF.set(0.0f, 0.0f, f9, height2);
                                        be9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i34 = width2;
                                        int i35 = height2;
                                        be9Var2.Z0 = be9Var2.f();
                                        if (width < f9 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        be9Var2.Y0 = z4;
                                        int max = Math.max(1, Math.round(bm.p * 0.75f));
                                        int i36 = 0;
                                        for (int i37 = 0; i37 < i35; i37 += max) {
                                            for (int i38 = 0; i38 < i34; i38 += max) {
                                                int i39 = iArr4[(i37 * i34) + i38];
                                                if ((i39 >>> 24) > 60) {
                                                    if (be9Var2.e(i39)) {
                                                        i36++;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                        }
                                        if (i36 > 1100) {
                                            f2 = 1100.0f / i36;
                                        } else {
                                            f2 = 1.0f;
                                        }
                                        if (i8 > 0) {
                                            f3 = Math.min(1.0f, 360.0f / i8);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        w3bVar.a();
                                        w3bVar.T = 0.0f;
                                        w3bVar.S = 0.0f;
                                        w3bVar.e(be9Var2.Z0);
                                        w3bVar.b = w3b.l(nwb.w0(nwb.Pe, be9Var2.a), be9Var2.Z0);
                                        float f10 = bm.p;
                                        int i40 = 0;
                                        int i41 = 0;
                                        int i42 = 0;
                                        while (i40 < i35) {
                                            int i43 = 0;
                                            while (i43 < i34) {
                                                int i44 = iArr4[(i40 * i34) + i43];
                                                int i45 = i34;
                                                int i46 = i35;
                                                if ((i44 >>> 24) > 60) {
                                                    i42++;
                                                    int i47 = i42 * 7;
                                                    float c4 = be9.c(i47 + 3);
                                                    if (be9Var2.e(i44)) {
                                                        f7 = f2;
                                                    } else {
                                                        f7 = f3;
                                                    }
                                                    if (c4 <= f7) {
                                                        if (be9Var2.Y0) {
                                                            f8 = i43 / f9;
                                                        } else {
                                                            f8 = 1.0f - (i43 / f9);
                                                        }
                                                        float c5 = be9.c(i47 + 13) * 0.04f;
                                                        float c6 = be9.c(i47 + 11);
                                                        float f11 = c6 - 0.5f;
                                                        f5 = f2;
                                                        float f12 = max;
                                                        i6 = max;
                                                        float f13 = (f11 * f12) + i43;
                                                        float f14 = i40;
                                                        i7 = i40;
                                                        float c7 = be9.c(i47 + 12) - 0.5f;
                                                        float f15 = (c7 * f12) + f14;
                                                        f6 = f3;
                                                        float i48 = nq1.i(c6, 0.25f, 0.25f, width - f13, f13);
                                                        f4 = height;
                                                        be9Var2.I0.j(f13, f15, i48, Math.min(f15, f4) - (((be9.c(i47 + 14) * 9.0f) + 3.0f) * f10), k10.x(c7, 4.0f, f10, width), k10.x(f11, 4.0f, f10, f4), kwb.z(f8, 0.3f, 0.8f, (be9.c(i47 + 15) * 0.2f) + 0.45f), ((c5 + (0.42f * f8)) * 760.0f) / 1000.0f);
                                                        i41++;
                                                        i43 += i6;
                                                        height = f4;
                                                        f3 = f6;
                                                        i34 = i45;
                                                        i35 = i46;
                                                        f2 = f5;
                                                        max = i6;
                                                        i40 = i7;
                                                    }
                                                }
                                                f4 = height;
                                                i6 = max;
                                                i7 = i40;
                                                f5 = f2;
                                                f6 = f3;
                                                i43 += i6;
                                                height = f4;
                                                f3 = f6;
                                                i34 = i45;
                                                i35 = i46;
                                                f2 = f5;
                                                max = i6;
                                                i40 = i7;
                                            }
                                            i40 += max;
                                            i35 = i35;
                                        }
                                        be9Var2.S0 = createBitmap;
                                        be9Var2.T0 = i41;
                                        be9Var2.V0 = ty1Var;
                                        be9Var2.U0 = SystemClock.uptimeMillis();
                                        be9Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        ty1Var.a();
                                        return;
                                    }
                                }
                                ty1Var.a();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    chatActivityEnterView.A1();
                    return;
                }
                return;
            case 19:
                int i49 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.r(false);
                    ez1 ez1Var7 = chatActivityEnterView.F0;
                    if (ez1Var7 != null) {
                        ez1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.c3 != null) {
                    if (chatActivityEnterView.T0() && chatActivityEnterView.U2 == 1) {
                        if (chatActivityEnterView.T0() && chatActivityEnterView.U2 == 1) {
                            chatActivityEnterView.h2(0, 1, true, false);
                        }
                    } else {
                        chatActivityEnterView.h2(1, 1, true, true);
                    }
                } else if (chatActivityEnterView.e3) {
                    chatActivityEnterView.setFieldText("/");
                    ez1 ez1Var8 = chatActivityEnterView.F0;
                    if (ez1Var8 != null) {
                        ez1Var8.requestFocus();
                    }
                    chatActivityEnterView.n1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.Z1(false, false, false, true);
                    return;
                }
                return;
            case 20:
                int i50 = ChatActivityEnterView.W7;
                i02 i02Var3 = chatActivityEnterView.O3;
                if (i02Var3 != null && !i02Var3.e()) {
                    i02 i02Var4 = chatActivityEnterView.O3;
                    m02 m02Var = chatActivityEnterView.G0;
                    i02Var4.d1(m02Var, ((qua) m02Var.c).getText(), true);
                    return;
                }
                return;
            case 21:
                a(view);
                return;
            default:
                int i51 = ChatActivityEnterView.W7;
                chatActivityEnterView.v0();
                return;
        }
    }
}
