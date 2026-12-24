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
public final class uy1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public uy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.s9;
        SharedPreferences.Editor edit = pq7.v1(chatActivityEnterView.U).d4.edit();
        if (km0.d(chatActivityEnterView.H3.y8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (pq7.v1(chatActivityEnterView.U).r4.R0.f && pq7.v1(chatActivityEnterView.U).r4.Q0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull b2 = pq7.v1(chatActivityEnterView.U).b2(hwc.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().y8 == null || !chatActivityEnterView.getParentFragment().y8.display_gifts_button) && (b2 == null || !b2.display_gifts_button)) {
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
        efVar.setOnCancelListener(new cw0(chatActivityEnterView, nq0.l(chatActivityEnterView.U, null, new yy1(chatActivityEnterView, efVar, j, z, (byte) 0)), (byte) 3));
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
        q12 q12Var;
        w02 w02Var;
        String str;
        pn9 pn9Var;
        yj9 yj9Var;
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
        vad vadVar;
        a22 a22Var;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i9 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f8 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.l0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.k0();
                    ut3 ut3Var = chatActivityEnterView.m1;
                    if (ut3Var != null && ut3Var.s()) {
                        ut3 ut3Var2 = chatActivityEnterView.m1;
                        if (ut3Var2.s0 && ut3Var2.s()) {
                            ut3Var2.v();
                        }
                    } else {
                        ut3 ut3Var3 = chatActivityEnterView.m1;
                        if (ut3Var3 != null && ut3Var3.r()) {
                            w02 w02Var2 = chatActivityEnterView.I0;
                            if (w02Var2 != null) {
                                w02Var2.setText("");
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
                    chatActivityEnterView.R3.H0();
                    return;
                }
                return;
            case 2:
                float f10 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                yx1 yx1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.o9 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.Z0()) {
                    chatActivityEnterView2.v0 = new my1(chatActivityEnterView2, (byte) 18);
                    if (chatActivityEnterView2.o9) {
                        chatActivityEnterView2.R0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.R0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.e() > cn.M(20.0f)) {
                    int w0 = chatActivityEnterView2.R3.w0();
                    int e = chatActivityEnterView2.R3.e();
                    if (e <= cn.M(20.0f)) {
                        w0 += e;
                    }
                    if (chatActivityEnterView2.a1) {
                        w0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (w0 < cn.M(200.0f)) {
                        chatActivityEnterView2.y0 = new my1(chatActivityEnterView2, (byte) 19);
                        chatActivityEnterView2.W();
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.r() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    m02 m02Var = chatActivityEnterView2.u0;
                    if (m02Var != null) {
                        m02Var.e = false;
                        m02Var.l(new g9b[0]);
                        return;
                    }
                    pq7 v1 = pq7.v1(chatActivityEnterView2.U);
                    if (chatActivityEnterView2.o9) {
                        peer = chatActivityEnterView2.R3.g();
                    } else {
                        pq7.v1(chatActivityEnterView2.U).N0(Long.valueOf(-chatActivityEnterView2.I3));
                        TLRPC.ChatFull O0 = pq7.v1(chatActivityEnterView2.U).O0(-chatActivityEnterView2.I3);
                        if (O0 != null) {
                            peer2 = O0.default_send_as;
                        }
                        TLRPC.Peer peer3 = peer2;
                        peer2 = O0;
                        peer = peer3;
                    }
                    if (peer == null && chatActivityEnterView2.R3.r() != null && !chatActivityEnterView2.R3.r().peers.isEmpty()) {
                        peer = chatActivityEnterView2.R3.r().peers.get(0).peer;
                    }
                    TLRPC.Peer peer4 = peer;
                    boolean V = hh2.V(v1.N0(Long.valueOf(-chatActivityEnterView2.I3)));
                    if (chatActivityEnterView2.o9) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        yx1Var.getParentLayout().getOverlayContainerView();
                    }
                    m02 m02Var2 = new m02(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, v1, V, peer4, chatActivityEnterView2.R3.r(), new eg(chatActivityEnterView2, peer2, v1, (byte) 19), chatActivityEnterView2.N4);
                    chatActivityEnterView2.u0 = m02Var2;
                    m02Var2.e = true;
                    m02Var2.c = (short) 220;
                    m02Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.u0.setClippingEnabled(true);
                    chatActivityEnterView2.u0.setFocusable(true);
                    chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.u0.setInputMethodMode(2);
                    chatActivityEnterView2.u0.setSoftInputMode(0);
                    chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.u0.b = false;
                    int i10 = -cn.M(4.0f);
                    int[] iArr = new int[2];
                    if (cn.S1() && yx1Var != null) {
                        yx1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i10;
                    } else {
                        i = i10;
                    }
                    int w02 = chatActivityEnterView2.R3.w0();
                    int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                    int e2 = chatActivityEnterView2.R3.e();
                    if (e2 <= cn.M(20.0f)) {
                        w02 += e2;
                    }
                    if (chatActivityEnterView2.a1) {
                        w02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i11 = (i10 << 1) + w02;
                    if (yx1Var != null && yx1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = cn.m;
                    }
                    if (measuredHeight < (i11 - i2) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i10) - cn.M(2.0f);
                    } else {
                        if (yx1Var != null && yx1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = cn.m;
                        }
                        chatActivityEnterView2.u0.p.getLayoutParams().height = ((w02 - i3) - cn.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final m02 m02Var3 = chatActivityEnterView2.u0;
                    View view2 = m02Var3.v;
                    uo9 uo9Var = m02Var3.w;
                    TLRPC.Peer peer5 = m02Var3.s;
                    iqa iqaVar = m02Var3.p;
                    if6 if6Var = m02Var3.u;
                    ArrayList arrayList = m02Var3.A;
                    int size = arrayList.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj = arrayList.get(i12);
                        i12++;
                        ((g9b) obj).d();
                    }
                    arrayList.clear();
                    if6Var.setPivotX(cn.M(8.0f));
                    if6Var.setPivotY(if6Var.getMeasuredHeight() - cn.M(8.0f));
                    iqaVar.setPivotX(0.0f);
                    iqaVar.setPivotY(0.0f);
                    ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = m02Var3.t.peers;
                    if (peer5 != null) {
                        int M = cn.M(54.0f);
                        c = 2;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        int i13 = 0;
                        while (i13 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i13).peer;
                            View view3 = view2;
                            uo9 uo9Var2 = uo9Var;
                            long j = peer6.channel_id;
                            if (j == 0 || j != peer5.channel_id) {
                                long j2 = peer6.user_id;
                                if (j2 == 0 || j2 != peer5.user_id) {
                                    long j3 = peer6.chat_id;
                                    if (j3 == 0 || j3 != peer5.chat_id) {
                                        i13++;
                                        view2 = view3;
                                        uo9Var = uo9Var2;
                                    }
                                }
                            }
                            if (i13 != arrayList2.size() - 1 && uo9Var2.getMeasuredHeight() < size2) {
                                i5 = uo9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            m02Var3.x.g1(i13, (size2 - ((arrayList2.size() - 2) * M)) + cn.M(7.0f) + i5);
                            if (uo9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 2;
                    }
                    if6Var.setScaleX(0.25f);
                    if6Var.setScaleY(0.25f);
                    iqaVar.setAlpha(0.25f);
                    g9b g9bVar = new g9b(if6Var, g9b.q);
                    g9bVar.m = ds1.k(1.0f, 750.0f, 1.0f);
                    g9bVar.b(new mz3() {
                        @Override
                        public final void a(g9b g9bVar2, float f11, float f12) {
                            byte b3 = r2;
                            m02 m02Var4 = m02Var3;
                            switch (b3) {
                                case 0:
                                    m02Var4.p.setScaleX(1.0f / f11);
                                    return;
                                default:
                                    m02Var4.p.setScaleY(1.0f / f11);
                                    return;
                            }
                        }
                    });
                    g9b g9bVar2 = new g9b(if6Var, g9b.r);
                    g9bVar2.m = ds1.k(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    g9bVar2.b(new mz3() {
                        @Override
                        public final void a(g9b g9bVar22, float f11, float f12) {
                            byte b32 = b3;
                            m02 m02Var4 = m02Var3;
                            switch (b32) {
                                case 0:
                                    m02Var4.p.setScaleX(1.0f / f11);
                                    return;
                                default:
                                    m02Var4.p.setScaleY(1.0f / f11);
                                    return;
                            }
                        }
                    });
                    kz3 kz3Var = g9b.v;
                    g9b g9bVar3 = new g9b(if6Var, kz3Var);
                    g9bVar3.m = ds1.k(1.0f, 750.0f, 1.0f);
                    g9b g9bVar4 = new g9b(iqaVar, kz3Var);
                    g9bVar4.m = ds1.k(1.0f, 750.0f, 1.0f);
                    g9b[] g9bVarArr = new g9b[4];
                    g9bVarArr[0] = g9bVar;
                    g9bVarArr[1] = g9bVar2;
                    g9bVarArr[c] = g9bVar3;
                    g9bVarArr[3] = g9bVar4;
                    for (g9b g9bVar5 : Arrays.asList(g9bVarArr)) {
                        arrayList.add(g9bVar5);
                        g9bVar5.a(new y41(m02Var3, g9bVar5, (byte) 6));
                        g9bVar5.h();
                    }
                    m02 m02Var4 = chatActivityEnterView2.u0;
                    chatActivityEnterView2.w0 = i;
                    chatActivityEnterView2.x0 = i4;
                    m02Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.t0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                float f11 = ChatActivityEnterView.s9;
                yx1 yx1Var2 = chatActivityEnterView.H3;
                vz1 vz1Var = chatActivityEnterView.U0;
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
                        ofFloat.addUpdateListener(new rp1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.b7.addListener(new v7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(m93.i);
                        chatActivityEnterView.b7.start();
                        return;
                    }
                    return;
                }
                kb kbVar2 = chatActivityEnterView.b0;
                if (kbVar2 == null || !kbVar2.f) {
                    if (vz1Var.x) {
                        g76 g76Var = chatActivityEnterView.Q8;
                        if (g76Var != null) {
                            g76Var.v();
                            chatActivityEnterView.Q8 = null;
                            return;
                        }
                        w02 w02Var3 = chatActivityEnterView.I0;
                        if (w02Var3 != null && yx1Var2 != null) {
                            w02Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.e2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            g76 g76Var2 = new g76(frameLayout, chatActivityEnterView.N4, vz1Var, false, false, true);
                            g76Var2.p0 = cn.M(280.0f);
                            yx1.L6(new lg7(g76Var2, chatActivityEnterView.I0), yx1Var2.h, true, true, true, true);
                            g76Var2.l0 = true;
                            g76Var2.p = new dl1(chatActivityEnterView, g76Var2, (byte) 28);
                            chatActivityEnterView.Q8 = g76Var2;
                            g76Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.E0) {
                        chatActivityEnterView.p2();
                        return;
                    } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 0) {
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.f2(0, true);
                            q12 q12Var2 = chatActivityEnterView.Y0;
                            if (q12Var2 != null) {
                                q12Var2.r(false);
                            }
                            w02 w02Var4 = chatActivityEnterView.I0;
                            if (w02Var4 != null) {
                                w02Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.r4) {
                            chatActivityEnterView.g2(false, true, false, true);
                            chatActivityEnterView.d4 = true;
                            cn.h3(new iz1(chatActivityEnterView, (byte) 7), 200L);
                            return;
                        }
                        chatActivityEnterView.v1();
                        return;
                    } else {
                        chatActivityEnterView.o2(1, 0, true, true);
                        q12 q12Var3 = chatActivityEnterView.Y0;
                        w02 w02Var5 = chatActivityEnterView.I0;
                        if (w02Var5 != null && w02Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (yx1Var2 != null) {
                            ws5 ws5Var = yx1Var2.R1;
                            if (ws5Var != null) {
                                if (ws5Var.c0) {
                                    ws5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            yx1Var2.R1 = null;
                            if (z3) {
                                z2 = true;
                                q12Var3.B(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        q12Var3.B(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                float f12 = ChatActivityEnterView.s9;
                kb kbVar3 = chatActivityEnterView.b0;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.B1();
                    return;
                }
                return;
            case 5:
                float f13 = ChatActivityEnterView.s9;
                a22 a22Var2 = chatActivityEnterView.R3;
                if (a22Var2 != null) {
                    a22Var2.h0();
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
                    v12 E = chatActivityEnterView.E();
                    chatActivityEnterView.U2 = E;
                    r71 d = r71.d(chatActivityEnterView.U);
                    String str2 = chatActivityEnterView.T2.link;
                    String str3 = E.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = E.b;
                    iz1 iz1Var = new iz1(chatActivityEnterView, (byte) 8);
                    TL_account.TL_businessChatLink c2 = d.c(str2);
                    if (c2 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList3;
                        tL_inputBusinessChatLink.title = c2.title;
                        d.b(c2, tL_inputBusinessChatLink, iz1Var);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                float f15 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.W0.getVisibility() == 0 && chatActivityEnterView.W0.getAlpha() == 1.0f && !chatActivityEnterView.c4) {
                    if (!chatActivityEnterView.r3 || (w02Var = chatActivityEnterView.I0) == null || !w02Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.z();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.R(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (q12Var = chatActivityEnterView.Y0) != null) {
                                q12Var.N(false);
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
                ds0 ds0Var = chatActivityEnterView.p0;
                boolean z5 = ds0Var.w;
                ds0Var.setOpened(!z5);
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
                        cn.h3(new iz1(chatActivityEnterView, (byte) 22), 275L);
                        chatActivityEnterView.Q0(false);
                        return;
                    }
                    return;
                }
                u02 u02Var = chatActivityEnterView.q0;
                if (!z5) {
                    if (u02Var == null) {
                        u02 u02Var2 = new u02(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.q0 = u02Var2;
                        ew ewVar = u02Var2.c;
                        chatActivityEnterView.getContext();
                        ewVar.setLayoutManager(new di6());
                        ew ewVar2 = chatActivityEnterView.q0.c;
                        ?? zo9Var = new zo9();
                        zo9Var.c = new ArrayList();
                        zo9Var.d = new ArrayList();
                        zo9Var.e = new ArrayList();
                        chatActivityEnterView.r0 = zo9Var;
                        ewVar2.setAdapter(zo9Var);
                        chatActivityEnterView.q0.c.setOnItemClickListener(new v02(chatActivityEnterView));
                        chatActivityEnterView.q0.c.setOnItemLongClickListener(new k02(chatActivityEnterView));
                        chatActivityEnterView.q0.setClipToPadding(false);
                        chatActivityEnterView.e2.addView(chatActivityEnterView.q0, mgf.e(-1, -1, 80));
                        chatActivityEnterView.q0.setVisibility(8);
                        mv6 mv6Var = chatActivityEnterView.V8;
                        if (mv6Var != null) {
                            chatActivityEnterView.r0.E(mv6Var);
                        }
                        chatActivityEnterView.B2();
                    }
                    u02 u02Var3 = chatActivityEnterView.q0;
                    if (u02Var3.getVisibility() != 0) {
                        u02Var3.setVisibility(0);
                        u02Var3.c.B0(0);
                        u02Var3.n = true;
                        u02Var3.f = false;
                        return;
                    } else if (u02Var3.f) {
                        u02Var3.f = false;
                        u02Var3.a();
                        u02Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (u02Var != null) {
                    u02Var.c();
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
                w02 w02Var6 = chatActivityEnterView.I0;
                if (w02Var6 == null) {
                    str = "";
                } else {
                    str = w02Var6.getText().toString();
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
                r02 r02Var = chatActivityEnterView.R0;
                if (r02Var != null && r02Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                el.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new i02(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                return;
            case 14:
                float f22 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                r02 r02Var2 = chatActivityEnterView3.R0;
                if (r02Var2 != null && r02Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.L1(true, 2147483646, 0, 0L, true);
                return;
            case 15:
                float f23 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                r02 r02Var3 = chatActivityEnterView4.R0;
                if (r02Var3 != null && r02Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.L1(false, 0, 0, 0L, true);
                return;
            case 16:
                float f24 = ChatActivityEnterView.s9;
                fk7 fk7Var = chatActivityEnterView.P0;
                if (fk7Var == null || fk7Var.x0) {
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
                    if (chatActivityEnterView.M1 && !chatActivityEnterView.W1 && (pn9Var = chatActivityEnterView.l1) != null && chatActivityEnterView.T3 != null && pn9Var.getVisibility() == 0 && chatActivityEnterView.l1.getWidth() > 0 && (yj9Var = chatActivityEnterView.k1) != null) {
                        if (chatActivityEnterView.l1.V0 == null) {
                            yj9Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.l1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                            chatActivityEnterView.D5 = null;
                            float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - cn.M(3.0f);
                            chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                            xz1 xz1Var = chatActivityEnterView.j2;
                            if (xz1Var != null) {
                                xz1Var.invalidate();
                            }
                            cn.h3(new dl1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                            chatActivityEnterView.I5.setInterpolator(m93.g);
                            chatActivityEnterView.I5.addUpdateListener(new qy1(chatActivityEnterView, (byte) 6));
                            chatActivityEnterView.I5.start();
                            ebd ebdVar = chatActivityEnterView.u1;
                            if (ebdVar != null && (vadVar = ebdVar.R) != null && vadVar.T) {
                                vadVar.T = false;
                                vadVar.h0 = -1;
                                vadVar.invalidate();
                            }
                            pn9 pn9Var2 = chatActivityEnterView.l1;
                            l02 l02Var = new l02(chatActivityEnterView);
                            RectF rectF = pn9Var2.i0;
                            bfb bfbVar = pn9Var2.L0;
                            if (pn9Var2.V0 == null && !pn9Var2.Z0) {
                                int width2 = pn9Var2.getWidth();
                                int height2 = pn9Var2.getHeight();
                                if (pn9Var2.g0 && width2 > 0 && height2 > 0) {
                                    pn9Var2.setPlaying(false);
                                    pn9Var2.s0 = false;
                                    pn9Var2.c0 = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f26 = width2;
                                        rectF.set(0.0f, 0.0f, f26, height2);
                                        pn9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i14 = width2;
                                        int i15 = height2;
                                        pn9Var2.c1 = pn9Var2.f();
                                        if (width < f26 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        pn9Var2.b1 = z4;
                                        int max = Math.max(1, Math.round(cn.p * 0.75f));
                                        int i16 = 0;
                                        for (int i17 = 0; i17 < i15; i17 += max) {
                                            for (int i18 = 0; i18 < i14; i18 += max) {
                                                int i19 = iArr4[(i17 * i14) + i18];
                                                if ((i19 >>> 24) > 60) {
                                                    if (pn9Var2.e(i19)) {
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
                                        bfbVar.a();
                                        bfbVar.T = 0.0f;
                                        bfbVar.S = 0.0f;
                                        bfbVar.e(pn9Var2.c1);
                                        bfbVar.b = bfb.l(l8c.u0(l8c.Je, pn9Var2.a), pn9Var2.c1);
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
                                                    float c3 = pn9.c(i26 + 3);
                                                    if (pn9Var2.e(i24)) {
                                                        f6 = f28;
                                                    } else {
                                                        f6 = f3;
                                                    }
                                                    if (c3 <= f6) {
                                                        if (pn9Var2.b1) {
                                                            f7 = i23 / f26;
                                                        } else {
                                                            f7 = 1.0f - (i23 / f26);
                                                        }
                                                        float c4 = pn9.c(i26 + 13) * 0.04f;
                                                        float c5 = pn9.c(i26 + 11);
                                                        float f29 = c5 - 0.5f;
                                                        i8 = i15;
                                                        float f30 = max;
                                                        i6 = max;
                                                        float f31 = (f29 * f30) + i23;
                                                        float f32 = i20;
                                                        i7 = i20;
                                                        float c6 = pn9.c(i26 + 12) - 0.5f;
                                                        float f33 = (c6 * f30) + f32;
                                                        f5 = f3;
                                                        float g = ds1.g(c5, 0.25f, 0.25f, width - f31, f31);
                                                        f4 = height;
                                                        pn9Var2.L0.j(f31, f33, g, Math.min(f33, f4) - (((pn9.c(i26 + 14) * 9.0f) + 3.0f) * f27), y50.y(c6, 4.0f, f27, width), y50.y(f29, 4.0f, f27, f4), xyb.A(f7, 0.3f, 0.8f, (pn9.c(i26 + 15) * 0.2f) + 0.45f), ((c4 + (0.42f * f7)) * 760.0f) / 1000.0f);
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
                                        pn9Var2.V0 = createBitmap;
                                        pn9Var2.W0 = i21;
                                        pn9Var2.Y0 = l02Var;
                                        pn9Var2.X0 = SystemClock.uptimeMillis();
                                        pn9Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        l02Var.a();
                                        return;
                                    }
                                }
                                l02Var.a();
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
                    w02 w02Var7 = chatActivityEnterView.I0;
                    if (w02Var7 != null) {
                        w02Var7.requestFocus();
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
                    w02 w02Var8 = chatActivityEnterView.I0;
                    if (w02Var8 != null) {
                        w02Var8.requestFocus();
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
                if (chatActivityEnterView.q9 == 3 && (a22Var = chatActivityEnterView.R3) != null) {
                    a22Var.a1();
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
                a22 a22Var3 = chatActivityEnterView.R3;
                if (a22Var3 != null && !a22Var3.d()) {
                    a22 a22Var4 = chatActivityEnterView.R3;
                    h22 h22Var = chatActivityEnterView.J0;
                    a22Var4.N0(h22Var, ((p5b) h22Var.c).getText(), true);
                    return;
                }
                return;
        }
    }
}
