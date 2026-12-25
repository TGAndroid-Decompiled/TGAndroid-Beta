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
public final class sy1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public sy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.s9;
        SharedPreferences.Editor edit = cq7.w1(chatActivityEnterView.U).d4.edit();
        if (km0.d(chatActivityEnterView.H3.y8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (cq7.w1(chatActivityEnterView.U).r4.R0.f && cq7.w1(chatActivityEnterView.U).r4.Q0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull c2 = cq7.w1(chatActivityEnterView.U).c2(yuc.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().y8 == null || !chatActivityEnterView.getParentFragment().y8.display_gifts_button) && (c2 == null || !c2.display_gifts_button)) {
            cn.V3(chatActivityEnterView.C2, false);
        }
        TLRPC.User j = chatActivityEnterView.getParentFragment().j();
        if (j == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().y8 != null && km0.e(chatActivityEnterView.getParentFragment().y8.birthday)) {
            z = true;
        } else {
            z = false;
        }
        ef efVar = new ef(3, null, chatActivityEnterView.getContext());
        efVar.r(200L);
        efVar.setOnCancelListener(new bw0(chatActivityEnterView, mq0.l(chatActivityEnterView.U, null, new wy1(chatActivityEnterView, efVar, j, z, (byte) 0)), (byte) 3));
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
        o12 o12Var;
        u02 u02Var;
        String str;
        pm9 pm9Var;
        yi9 yi9Var;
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
        j9d j9dVar;
        y12 y12Var;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i9 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f8 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.l0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.k0();
                    st3 st3Var = chatActivityEnterView.m1;
                    if (st3Var != null && st3Var.s()) {
                        st3 st3Var2 = chatActivityEnterView.m1;
                        if (st3Var2.s0 && st3Var2.s()) {
                            st3Var2.v();
                        }
                    } else {
                        st3 st3Var3 = chatActivityEnterView.m1;
                        if (st3Var3 != null && st3Var3.r()) {
                            u02 u02Var2 = chatActivityEnterView.I0;
                            if (u02Var2 != null) {
                                u02Var2.setText("");
                            }
                            chatActivityEnterView.m1.n();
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
                    chatActivityEnterView.R3.G0();
                    return;
                }
                return;
            case 2:
                float f10 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                wx1 wx1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.o9 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.Z0()) {
                    chatActivityEnterView2.v0 = new ky1(chatActivityEnterView2, (byte) 18);
                    if (chatActivityEnterView2.o9) {
                        chatActivityEnterView2.R0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.R0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.e() > cn.M(20.0f)) {
                    int v0 = chatActivityEnterView2.R3.v0();
                    int e = chatActivityEnterView2.R3.e();
                    if (e <= cn.M(20.0f)) {
                        v0 += e;
                    }
                    if (chatActivityEnterView2.a1) {
                        v0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (v0 < cn.M(200.0f)) {
                        chatActivityEnterView2.y0 = new ky1(chatActivityEnterView2, (byte) 19);
                        chatActivityEnterView2.W();
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.r() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    k02 k02Var = chatActivityEnterView2.u0;
                    if (k02Var != null) {
                        k02Var.e = false;
                        k02Var.l(new h8b[0]);
                        return;
                    }
                    cq7 w1 = cq7.w1(chatActivityEnterView2.U);
                    if (chatActivityEnterView2.o9) {
                        peer = chatActivityEnterView2.R3.g();
                    } else {
                        cq7.w1(chatActivityEnterView2.U).O0(Long.valueOf(-chatActivityEnterView2.I3));
                        TLRPC.ChatFull P0 = cq7.w1(chatActivityEnterView2.U).P0(-chatActivityEnterView2.I3);
                        if (P0 != null) {
                            peer2 = P0.default_send_as;
                        }
                        TLRPC.Peer peer3 = peer2;
                        peer2 = P0;
                        peer = peer3;
                    }
                    if (peer == null && chatActivityEnterView2.R3.r() != null && !chatActivityEnterView2.R3.r().peers.isEmpty()) {
                        peer = chatActivityEnterView2.R3.r().peers.get(0).peer;
                    }
                    TLRPC.Peer peer4 = peer;
                    boolean V = fh2.V(w1.O0(Long.valueOf(-chatActivityEnterView2.I3)));
                    if (chatActivityEnterView2.o9) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        wx1Var.getParentLayout().getOverlayContainerView();
                    }
                    k02 k02Var2 = new k02(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, w1, V, peer4, chatActivityEnterView2.R3.r(), new eg(chatActivityEnterView2, peer2, w1, (byte) 19), chatActivityEnterView2.N4);
                    chatActivityEnterView2.u0 = k02Var2;
                    k02Var2.e = true;
                    k02Var2.c = (short) 220;
                    k02Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.u0.setClippingEnabled(true);
                    chatActivityEnterView2.u0.setFocusable(true);
                    chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.u0.setInputMethodMode(2);
                    chatActivityEnterView2.u0.setSoftInputMode(0);
                    chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.u0.b = false;
                    int i10 = -cn.M(4.0f);
                    int[] iArr = new int[2];
                    if (cn.S1() && wx1Var != null) {
                        wx1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i10;
                    } else {
                        i = i10;
                    }
                    int v02 = chatActivityEnterView2.R3.v0();
                    int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                    int e2 = chatActivityEnterView2.R3.e();
                    if (e2 <= cn.M(20.0f)) {
                        v02 += e2;
                    }
                    if (chatActivityEnterView2.a1) {
                        v02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i11 = (i10 << 1) + v02;
                    if (wx1Var != null && wx1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = cn.m;
                    }
                    if (measuredHeight < (i11 - i2) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i10) - cn.M(2.0f);
                    } else {
                        if (wx1Var != null && wx1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = cn.m;
                        }
                        chatActivityEnterView2.u0.p.getLayoutParams().height = ((v02 - i3) - cn.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final k02 k02Var3 = chatActivityEnterView2.u0;
                    View view2 = k02Var3.v;
                    un9 un9Var = k02Var3.w;
                    TLRPC.Peer peer5 = k02Var3.s;
                    ipa ipaVar = k02Var3.p;
                    ff6 ff6Var = k02Var3.u;
                    ArrayList arrayList = k02Var3.A;
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj = arrayList.get(i12);
                        i12++;
                        ((h8b) obj).d();
                    }
                    arrayList.clear();
                    ff6Var.setPivotX(cn.M(8.0f));
                    ff6Var.setPivotY(ff6Var.getMeasuredHeight() - cn.M(8.0f));
                    ipaVar.setPivotX(0.0f);
                    ipaVar.setPivotY(0.0f);
                    ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = k02Var3.t.peers;
                    if (peer5 != null) {
                        int M = cn.M(54.0f);
                        c = 2;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        int i13 = 0;
                        while (i13 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i13).peer;
                            View view3 = view2;
                            un9 un9Var2 = un9Var;
                            long j = peer6.channel_id;
                            if (j == 0 || j != peer5.channel_id) {
                                long j2 = peer6.user_id;
                                if (j2 == 0 || j2 != peer5.user_id) {
                                    long j3 = peer6.chat_id;
                                    if (j3 == 0 || j3 != peer5.chat_id) {
                                        i13++;
                                        view2 = view3;
                                        un9Var = un9Var2;
                                    }
                                }
                            }
                            if (i13 != arrayList2.size() - 1 && un9Var2.getMeasuredHeight() < size2) {
                                i5 = un9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            k02Var3.x.g1(i13, (size2 - ((arrayList2.size() - 2) * M)) + cn.M(7.0f) + i5);
                            if (un9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 2;
                    }
                    ff6Var.setScaleX(0.25f);
                    ff6Var.setScaleY(0.25f);
                    ipaVar.setAlpha(0.25f);
                    h8b h8bVar = new h8b(ff6Var, h8b.q);
                    h8bVar.m = bs1.k(1.0f, 750.0f, 1.0f);
                    h8bVar.b(new kz3() {
                        @Override
                        public final void a(h8b h8bVar2, float f11, float f12) {
                            byte b3 = r2;
                            k02 k02Var4 = k02Var3;
                            switch (b3) {
                                case 0:
                                    k02Var4.p.setScaleX(1.0f / f11);
                                    return;
                                default:
                                    k02Var4.p.setScaleY(1.0f / f11);
                                    return;
                            }
                        }
                    });
                    h8b h8bVar2 = new h8b(ff6Var, h8b.r);
                    h8bVar2.m = bs1.k(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    h8bVar2.b(new kz3() {
                        @Override
                        public final void a(h8b h8bVar22, float f11, float f12) {
                            byte b32 = b3;
                            k02 k02Var4 = k02Var3;
                            switch (b32) {
                                case 0:
                                    k02Var4.p.setScaleX(1.0f / f11);
                                    return;
                                default:
                                    k02Var4.p.setScaleY(1.0f / f11);
                                    return;
                            }
                        }
                    });
                    iz3 iz3Var = h8b.v;
                    h8b h8bVar3 = new h8b(ff6Var, iz3Var);
                    h8bVar3.m = bs1.k(1.0f, 750.0f, 1.0f);
                    h8b h8bVar4 = new h8b(ipaVar, iz3Var);
                    h8bVar4.m = bs1.k(1.0f, 750.0f, 1.0f);
                    h8b[] h8bVarArr = new h8b[4];
                    h8bVarArr[0] = h8bVar;
                    h8bVarArr[1] = h8bVar2;
                    h8bVarArr[c] = h8bVar3;
                    h8bVarArr[3] = h8bVar4;
                    for (h8b h8bVar5 : Arrays.asList(h8bVarArr)) {
                        arrayList.add(h8bVar5);
                        h8bVar5.a(new w41(k02Var3, h8bVar5, (byte) 6));
                        h8bVar5.h();
                    }
                    k02 k02Var4 = chatActivityEnterView2.u0;
                    chatActivityEnterView2.w0 = i;
                    chatActivityEnterView2.x0 = i4;
                    k02Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.t0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                float f11 = ChatActivityEnterView.s9;
                wx1 wx1Var2 = chatActivityEnterView.H3;
                tz1 tz1Var = chatActivityEnterView.U0;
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
                        ofFloat.addUpdateListener(new pp1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.b7.addListener(new v7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(k93.i);
                        chatActivityEnterView.b7.start();
                        return;
                    }
                    return;
                }
                kb kbVar2 = chatActivityEnterView.b0;
                if (kbVar2 == null || !kbVar2.f) {
                    if (tz1Var.x) {
                        d76 d76Var = chatActivityEnterView.Q8;
                        if (d76Var != null) {
                            d76Var.v();
                            chatActivityEnterView.Q8 = null;
                            return;
                        }
                        u02 u02Var3 = chatActivityEnterView.I0;
                        if (u02Var3 != null && wx1Var2 != null) {
                            u02Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.e2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            d76 d76Var2 = new d76(frameLayout, chatActivityEnterView.N4, tz1Var, false, false, true);
                            d76Var2.p0 = cn.M(280.0f);
                            wx1.L6(new wf7(d76Var2, chatActivityEnterView.I0), wx1Var2.h, true, true, true, true);
                            d76Var2.l0 = true;
                            d76Var2.p = new bl1(chatActivityEnterView, d76Var2, (byte) 28);
                            chatActivityEnterView.Q8 = d76Var2;
                            d76Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.E0) {
                        chatActivityEnterView.p2();
                        return;
                    } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 0) {
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            o12 o12Var2 = chatActivityEnterView.Y0;
                            if (o12Var2 != null) {
                                o12Var2.r(false);
                            }
                            u02 u02Var4 = chatActivityEnterView.I0;
                            if (u02Var4 != null) {
                                u02Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.r4) {
                            chatActivityEnterView.g2(false, true, false, true);
                            chatActivityEnterView.d4 = true;
                            cn.h3(new gz1(chatActivityEnterView, (byte) 7), 200L);
                            return;
                        }
                        chatActivityEnterView.v1();
                        return;
                    } else {
                        chatActivityEnterView.o2(1, 0, true, true);
                        o12 o12Var3 = chatActivityEnterView.Y0;
                        u02 u02Var5 = chatActivityEnterView.I0;
                        if (u02Var5 != null && u02Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (wx1Var2 != null) {
                            ss5 ss5Var = wx1Var2.R1;
                            if (ss5Var != null) {
                                if (ss5Var.c0) {
                                    ss5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            wx1Var2.R1 = null;
                            if (z3) {
                                z2 = true;
                                o12Var3.B(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        o12Var3.B(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                float f12 = ChatActivityEnterView.s9;
                kb kbVar3 = chatActivityEnterView.b0;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.A1();
                    return;
                }
                return;
            case 5:
                float f13 = ChatActivityEnterView.s9;
                y12 y12Var2 = chatActivityEnterView.R3;
                if (y12Var2 != null) {
                    y12Var2.g0();
                    return;
                }
                return;
            case 6:
                float f14 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.f0;
                        if (numberTextView != null) {
                            cn.E3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.f0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    t12 E = chatActivityEnterView.E();
                    chatActivityEnterView.U2 = E;
                    p71 d = p71.d(chatActivityEnterView.U);
                    String str2 = chatActivityEnterView.T2.link;
                    String str3 = E.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = E.b;
                    gz1 gz1Var = new gz1(chatActivityEnterView, (byte) 8);
                    TL_account.TL_businessChatLink c2 = d.c(str2);
                    if (c2 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList3;
                        tL_inputBusinessChatLink.title = c2.title;
                        d.b(c2, tL_inputBusinessChatLink, gz1Var);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                float f15 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.W0.getVisibility() == 0 && chatActivityEnterView.W0.getAlpha() == 1.0f && !chatActivityEnterView.c4) {
                    if (!chatActivityEnterView.r3 || (u02Var = chatActivityEnterView.I0) == null || !u02Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.z();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.R(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (o12Var = chatActivityEnterView.Y0) != null) {
                                o12Var.N(false);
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
                float f16 = ChatActivityEnterView.s9;
                chatActivityEnterView.s1();
                return;
            case 9:
                float f17 = ChatActivityEnterView.s9;
                cs0 cs0Var = chatActivityEnterView.p0;
                boolean z5 = cs0Var.w;
                cs0Var.setOpened(!z5);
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
                        cn.h3(new gz1(chatActivityEnterView, (byte) 22), 275L);
                        chatActivityEnterView.Q0(false);
                        return;
                    }
                    return;
                }
                s02 s02Var = chatActivityEnterView.q0;
                if (!z5) {
                    if (s02Var == null) {
                        s02 s02Var2 = new s02(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.q0 = s02Var2;
                        ew ewVar = s02Var2.c;
                        chatActivityEnterView.getContext();
                        ewVar.setLayoutManager(new bi6());
                        ew ewVar2 = chatActivityEnterView.q0.c;
                        ?? zn9Var = new zn9();
                        zn9Var.c = new ArrayList();
                        zn9Var.d = new ArrayList();
                        zn9Var.e = new ArrayList();
                        chatActivityEnterView.r0 = zn9Var;
                        ewVar2.setAdapter(zn9Var);
                        chatActivityEnterView.q0.c.setOnItemClickListener(new t02(chatActivityEnterView));
                        chatActivityEnterView.q0.c.setOnItemLongClickListener(new i02(chatActivityEnterView));
                        chatActivityEnterView.q0.setClipToPadding(false);
                        chatActivityEnterView.e2.addView(chatActivityEnterView.q0, eff.e(-1, -1, 80));
                        chatActivityEnterView.q0.setVisibility(8);
                        jv6 jv6Var = chatActivityEnterView.V8;
                        if (jv6Var != null) {
                            chatActivityEnterView.r0.E(jv6Var);
                        }
                        chatActivityEnterView.B2();
                    }
                    s02 s02Var3 = chatActivityEnterView.q0;
                    if (s02Var3.getVisibility() != 0) {
                        s02Var3.setVisibility(0);
                        s02Var3.c.B0(0);
                        s02Var3.n = true;
                        s02Var3.f = false;
                        return;
                    } else if (s02Var3.f) {
                        s02Var3.f = false;
                        s02Var3.a();
                        s02Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (s02Var != null) {
                    s02Var.c();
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
                u02 u02Var6 = chatActivityEnterView.I0;
                if (u02Var6 == null) {
                    str = "";
                } else {
                    str = u02Var6.getText().toString();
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
                p02 p02Var = chatActivityEnterView.R0;
                if (p02Var != null && p02Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                el.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new g02(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                return;
            case 14:
                float f22 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                p02 p02Var2 = chatActivityEnterView3.R0;
                if (p02Var2 != null && p02Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.L1(true, 2147483646, 0, 0L, true);
                return;
            case 15:
                float f23 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                p02 p02Var3 = chatActivityEnterView4.R0;
                if (p02Var3 != null && p02Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.L1(false, 0, 0, 0L, true);
                return;
            case 16:
                float f24 = ChatActivityEnterView.s9;
                qj7 qj7Var = chatActivityEnterView.P0;
                if (qj7Var == null || qj7Var.x0) {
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
                    if (chatActivityEnterView.M1 && !chatActivityEnterView.W1 && (pm9Var = chatActivityEnterView.l1) != null && chatActivityEnterView.T3 != null && pm9Var.getVisibility() == 0 && chatActivityEnterView.l1.getWidth() > 0 && (yi9Var = chatActivityEnterView.k1) != null) {
                        if (chatActivityEnterView.l1.V0 == null) {
                            yi9Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.l1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                            chatActivityEnterView.D5 = null;
                            float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - cn.M(3.0f);
                            chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                            vz1 vz1Var = chatActivityEnterView.j2;
                            if (vz1Var != null) {
                                vz1Var.invalidate();
                            }
                            cn.h3(new bl1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                            chatActivityEnterView.I5.setInterpolator(k93.g);
                            chatActivityEnterView.I5.addUpdateListener(new oy1(chatActivityEnterView, (byte) 6));
                            chatActivityEnterView.I5.start();
                            u9d u9dVar = chatActivityEnterView.u1;
                            if (u9dVar != null && (j9dVar = u9dVar.R) != null && j9dVar.T) {
                                j9dVar.T = false;
                                j9dVar.h0 = -1;
                                j9dVar.invalidate();
                            }
                            pm9 pm9Var2 = chatActivityEnterView.l1;
                            j02 j02Var = new j02(chatActivityEnterView);
                            RectF rectF = pm9Var2.i0;
                            ceb cebVar = pm9Var2.L0;
                            if (pm9Var2.V0 == null && !pm9Var2.Z0) {
                                int width2 = pm9Var2.getWidth();
                                int height2 = pm9Var2.getHeight();
                                if (pm9Var2.g0 && width2 > 0 && height2 > 0) {
                                    pm9Var2.setPlaying(false);
                                    pm9Var2.s0 = false;
                                    pm9Var2.c0 = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f26 = width2;
                                        rectF.set(0.0f, 0.0f, f26, height2);
                                        pm9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i14 = width2;
                                        int i15 = height2;
                                        pm9Var2.c1 = pm9Var2.f();
                                        if (width < f26 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        pm9Var2.b1 = z4;
                                        int max = Math.max(1, Math.round(cn.p * 0.75f));
                                        int i16 = 0;
                                        for (int i17 = 0; i17 < i15; i17 += max) {
                                            for (int i18 = 0; i18 < i14; i18 += max) {
                                                int i19 = iArr4[(i17 * i14) + i18];
                                                if ((i19 >>> 24) > 60) {
                                                    if (pm9Var2.e(i19)) {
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
                                        cebVar.a();
                                        cebVar.T = 0.0f;
                                        cebVar.S = 0.0f;
                                        cebVar.e(pm9Var2.c1);
                                        cebVar.b = ceb.l(d7c.u0(d7c.Je, pm9Var2.a), pm9Var2.c1);
                                        float f27 = cn.p;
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
                                                    float c3 = pm9.c(i26 + 3);
                                                    if (pm9Var2.e(i24)) {
                                                        f6 = f28;
                                                    } else {
                                                        f6 = f3;
                                                    }
                                                    if (c3 <= f6) {
                                                        if (pm9Var2.b1) {
                                                            f7 = i23 / f26;
                                                        } else {
                                                            f7 = 1.0f - (i23 / f26);
                                                        }
                                                        float c4 = pm9.c(i26 + 13) * 0.04f;
                                                        float c5 = pm9.c(i26 + 11);
                                                        float f29 = c5 - 0.5f;
                                                        i8 = i15;
                                                        float f30 = max;
                                                        i6 = max;
                                                        float f31 = (f29 * f30) + i23;
                                                        float f32 = i20;
                                                        i7 = i20;
                                                        float c6 = pm9.c(i26 + 12) - 0.5f;
                                                        float f33 = (c6 * f30) + f32;
                                                        f5 = f3;
                                                        float g = bs1.g(c5, 0.25f, 0.25f, width - f31, f31);
                                                        f4 = height;
                                                        pm9Var2.L0.j(f31, f33, g, Math.min(f33, f4) - (((pm9.c(i26 + 14) * 9.0f) + 3.0f) * f27), y50.y(c6, 4.0f, f27, width), y50.y(f29, 4.0f, f27, f4), bxb.A(f7, 0.3f, 0.8f, (pm9.c(i26 + 15) * 0.2f) + 0.45f), ((c4 + (0.42f * f7)) * 760.0f) / 1000.0f);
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
                                        pm9Var2.V0 = createBitmap;
                                        pm9Var2.W0 = i21;
                                        pm9Var2.Y0 = j02Var;
                                        pm9Var2.X0 = SystemClock.uptimeMillis();
                                        pm9Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        j02Var.a();
                                        return;
                                    }
                                }
                                j02Var.a();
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
                    u02 u02Var7 = chatActivityEnterView.I0;
                    if (u02Var7 != null) {
                        u02Var7.requestFocus();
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
                    u02 u02Var8 = chatActivityEnterView.I0;
                    if (u02Var8 != null) {
                        u02Var8.requestFocus();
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
                if (chatActivityEnterView.q9 == 3 && (y12Var = chatActivityEnterView.R3) != null) {
                    y12Var.Z0();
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
                y12 y12Var3 = chatActivityEnterView.R3;
                if (y12Var3 != null && !y12Var3.d()) {
                    y12 y12Var4 = chatActivityEnterView.R3;
                    f22 f22Var = chatActivityEnterView.J0;
                    y12Var4.M0(f22Var, ((q4b) f22Var.c).getText(), true);
                    return;
                }
                return;
        }
    }
}
