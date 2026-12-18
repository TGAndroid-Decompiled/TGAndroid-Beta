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
public final class tx1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public tx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.j9;
        SharedPreferences.Editor edit = ep7.s1(chatActivityEnterView.U).d4.edit();
        if (kl0.d(chatActivityEnterView.H3.w8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (ep7.s1(chatActivityEnterView.U).q4.M0.f && ep7.s1(chatActivityEnterView.U).q4.L0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = ep7.s1(chatActivityEnterView.U).Y1(ztc.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().w8 == null || !chatActivityEnterView.getParentFragment().w8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            cm.U3(chatActivityEnterView.C2, false);
        }
        TLRPC.User j = chatActivityEnterView.getParentFragment().j();
        if (j == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().w8 != null && kl0.e(chatActivityEnterView.getParentFragment().w8.birthday)) {
            z = true;
        } else {
            z = false;
        }
        ee eeVar = new ee(3, null, chatActivityEnterView.getContext());
        eeVar.r(200L);
        eeVar.setOnCancelListener(new dv0(chatActivityEnterView, np0.l(chatActivityEnterView.U, null, new ay1(chatActivityEnterView, eeVar, j, z, (byte) 0)), (byte) 3));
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
        s02 s02Var;
        yz1 yz1Var;
        String str;
        c12 c12Var;
        vl9 vl9Var;
        ei9 ei9Var;
        boolean z4;
        float f2;
        float f3;
        float f4;
        int i6;
        float f5;
        int i7;
        float f6;
        float f7;
        float f8;
        float f9;
        j8d j8dVar;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i8 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f10 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.k0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.j0();
                    ns3 ns3Var = chatActivityEnterView.m1;
                    if (ns3Var != null && ns3Var.s()) {
                        ns3 ns3Var2 = chatActivityEnterView.m1;
                        if (ns3Var2.s0 && ns3Var2.s()) {
                            ns3Var2.v();
                        }
                    } else {
                        ns3 ns3Var3 = chatActivityEnterView.m1;
                        if (ns3Var3 != null && ns3Var3.r()) {
                            yz1 yz1Var2 = chatActivityEnterView.I0;
                            if (yz1Var2 != null) {
                                yz1Var2.setText("");
                            }
                            chatActivityEnterView.m1.o();
                        }
                    }
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.x3 = false;
                        chatActivityEnterView.a2 = 0L;
                        chatActivityEnterView.E2(2, true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f11 = ChatActivityEnterView.j9;
                kb kbVar = chatActivityEnterView.b0;
                if ((kbVar == null || !kbVar.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.G0();
                    return;
                }
                return;
            case 2:
                float f12 = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                zw1 zw1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.f9 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.W0()) {
                    chatActivityEnterView2.v0 = new ox1(chatActivityEnterView2, (byte) 17);
                    if (chatActivityEnterView2.f9) {
                        chatActivityEnterView2.Q0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.Q0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.e() > cm.M(20.0f)) {
                    int w0 = chatActivityEnterView2.R3.w0();
                    int e = chatActivityEnterView2.R3.e();
                    if (e <= cm.M(20.0f)) {
                        w0 += e;
                    }
                    if (chatActivityEnterView2.a1) {
                        w0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (w0 < cm.M(200.0f)) {
                        chatActivityEnterView2.y0 = new ox1(chatActivityEnterView2, (byte) 18);
                        chatActivityEnterView2.V();
                        return;
                    }
                }
                if (chatActivityEnterView2.R3.q() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    oz1 oz1Var = chatActivityEnterView2.u0;
                    if (oz1Var != null) {
                        oz1Var.e = false;
                        oz1Var.l(new j7b[0]);
                        return;
                    }
                    ep7 s1 = ep7.s1(chatActivityEnterView2.U);
                    if (chatActivityEnterView2.f9) {
                        peer = chatActivityEnterView2.R3.f();
                    } else {
                        ep7.s1(chatActivityEnterView2.U).M0(Long.valueOf(-chatActivityEnterView2.I3));
                        TLRPC.ChatFull N0 = ep7.s1(chatActivityEnterView2.U).N0(-chatActivityEnterView2.I3);
                        if (N0 != null) {
                            peer2 = N0.default_send_as;
                        }
                        TLRPC.Peer peer3 = peer2;
                        peer2 = N0;
                        peer = peer3;
                    }
                    if (peer == null && chatActivityEnterView2.R3.q() != null && !chatActivityEnterView2.R3.q().peers.isEmpty()) {
                        peer = chatActivityEnterView2.R3.q().peers.get(0).peer;
                    }
                    TLRPC.Peer peer4 = peer;
                    boolean V = dg2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.I3)));
                    if (chatActivityEnterView2.f9) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        zw1Var.getParentLayout().getOverlayContainerView();
                    }
                    oz1 oz1Var2 = new oz1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, s1, V, peer4, chatActivityEnterView2.R3.q(), new df(chatActivityEnterView2, peer2, s1, (byte) 19), chatActivityEnterView2.N4);
                    chatActivityEnterView2.u0 = oz1Var2;
                    oz1Var2.e = true;
                    oz1Var2.c = (short) 220;
                    oz1Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.u0.setClippingEnabled(true);
                    chatActivityEnterView2.u0.setFocusable(true);
                    chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.u0.setInputMethodMode(2);
                    chatActivityEnterView2.u0.setSoftInputMode(0);
                    chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.u0.b = false;
                    int i9 = -cm.M(4.0f);
                    int[] iArr = new int[2];
                    if (cm.R1() && zw1Var != null) {
                        zw1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i9;
                    } else {
                        i = i9;
                    }
                    int w02 = chatActivityEnterView2.R3.w0();
                    int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                    int e2 = chatActivityEnterView2.R3.e();
                    if (e2 <= cm.M(20.0f)) {
                        w02 += e2;
                    }
                    if (chatActivityEnterView2.a1) {
                        w02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i10 = (i9 << 1) + w02;
                    if (zw1Var != null && zw1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = cm.m;
                    }
                    if (measuredHeight < (i10 - i2) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i9) - cm.M(2.0f);
                    } else {
                        if (zw1Var != null && zw1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = cm.m;
                        }
                        chatActivityEnterView2.u0.p.getLayoutParams().height = ((w02 - i3) - cm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final oz1 oz1Var3 = chatActivityEnterView2.u0;
                    View view2 = oz1Var3.v;
                    bn9 bn9Var = oz1Var3.w;
                    TLRPC.Peer peer5 = oz1Var3.s;
                    roa roaVar = oz1Var3.p;
                    la6 la6Var = oz1Var3.u;
                    ArrayList arrayList = oz1Var3.A;
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = arrayList.get(i11);
                        i11++;
                        ((j7b) obj).d();
                    }
                    arrayList.clear();
                    la6Var.setPivotX(cm.M(8.0f));
                    la6Var.setPivotY(la6Var.getMeasuredHeight() - cm.M(8.0f));
                    roaVar.setPivotX(0.0f);
                    roaVar.setPivotY(0.0f);
                    ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = oz1Var3.t.peers;
                    if (peer5 != null) {
                        int M = cm.M(54.0f);
                        c = 2;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        int i12 = 0;
                        while (i12 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i12).peer;
                            View view3 = view2;
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList3 = arrayList2;
                            long j = peer6.channel_id;
                            if (j == 0 || j != peer5.channel_id) {
                                long j2 = peer6.user_id;
                                if (j2 == 0 || j2 != peer5.user_id) {
                                    long j3 = peer6.chat_id;
                                    if (j3 == 0 || j3 != peer5.chat_id) {
                                        i12++;
                                        view2 = view3;
                                        arrayList2 = arrayList3;
                                    }
                                }
                            }
                            if (i12 != arrayList3.size() - 1 && bn9Var.getMeasuredHeight() < size2) {
                                i5 = bn9Var.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            oz1Var3.x.g1(i12, (size2 - ((arrayList3.size() - 2) * M)) + cm.M(7.0f) + i5);
                            if (bn9Var.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 2;
                    }
                    la6Var.setScaleX(0.25f);
                    la6Var.setScaleY(0.25f);
                    roaVar.setAlpha(0.25f);
                    j7b j7bVar = new j7b(la6Var, j7b.q);
                    j7bVar.m = fr1.k(1.0f, 750.0f, 1.0f);
                    j7bVar.b(new ey3() {
                        @Override
                        public final void a(j7b j7bVar2, float f13, float f14) {
                            byte b3 = r2;
                            oz1 oz1Var4 = oz1Var3;
                            switch (b3) {
                                case 0:
                                    oz1Var4.p.setScaleX(1.0f / f13);
                                    return;
                                default:
                                    oz1Var4.p.setScaleY(1.0f / f13);
                                    return;
                            }
                        }
                    });
                    j7b j7bVar2 = new j7b(la6Var, j7b.r);
                    j7bVar2.m = fr1.k(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    j7bVar2.b(new ey3() {
                        @Override
                        public final void a(j7b j7bVar22, float f13, float f14) {
                            byte b32 = b3;
                            oz1 oz1Var4 = oz1Var3;
                            switch (b32) {
                                case 0:
                                    oz1Var4.p.setScaleX(1.0f / f13);
                                    return;
                                default:
                                    oz1Var4.p.setScaleY(1.0f / f13);
                                    return;
                            }
                        }
                    });
                    cy3 cy3Var = j7b.v;
                    j7b j7bVar3 = new j7b(la6Var, cy3Var);
                    j7bVar3.m = fr1.k(1.0f, 750.0f, 1.0f);
                    j7b j7bVar4 = new j7b(roaVar, cy3Var);
                    j7bVar4.m = fr1.k(1.0f, 750.0f, 1.0f);
                    j7b[] j7bVarArr = new j7b[4];
                    j7bVarArr[0] = j7bVar;
                    j7bVarArr[1] = j7bVar2;
                    j7bVarArr[c] = j7bVar3;
                    j7bVarArr[3] = j7bVar4;
                    for (j7b j7bVar5 : Arrays.asList(j7bVarArr)) {
                        arrayList.add(j7bVar5);
                        j7bVar5.a(new y31(oz1Var3, j7bVar5, (byte) 6));
                        j7bVar5.h();
                    }
                    oz1 oz1Var4 = chatActivityEnterView2.u0;
                    chatActivityEnterView2.w0 = i;
                    chatActivityEnterView2.x0 = i4;
                    oz1Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.t0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                float f13 = ChatActivityEnterView.j9;
                zw1 zw1Var2 = chatActivityEnterView.H3;
                xy1 xy1Var = chatActivityEnterView.U0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        if (chatActivityEnterView.E0) {
                            f = 0.5f;
                        } else {
                            f = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new to1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.b7.addListener(new v7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(i83.i);
                        chatActivityEnterView.b7.start();
                        return;
                    }
                    return;
                }
                kb kbVar2 = chatActivityEnterView.b0;
                if (kbVar2 == null || !kbVar2.f) {
                    if (xy1Var.x) {
                        y56 y56Var = chatActivityEnterView.H8;
                        if (y56Var != null) {
                            y56Var.v();
                            chatActivityEnterView.H8 = null;
                            return;
                        }
                        yz1 yz1Var3 = chatActivityEnterView.I0;
                        if (yz1Var3 != null && zw1Var2 != null) {
                            yz1Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.e2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            y56 y56Var2 = new y56(frameLayout, chatActivityEnterView.N4, xy1Var, false, false, true);
                            y56Var2.p0 = cm.M(280.0f);
                            zw1.K6(new ye7(y56Var2, chatActivityEnterView.I0), zw1Var2.h, true, true, true, true);
                            y56Var2.l0 = true;
                            y56Var2.p = new bl1(chatActivityEnterView, y56Var2, (byte) 27);
                            chatActivityEnterView.H8 = y56Var2;
                            y56Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.E0) {
                        chatActivityEnterView.l2();
                        return;
                    } else if (chatActivityEnterView.W0() && chatActivityEnterView.X2 == 0) {
                        if (chatActivityEnterView.J2 != 0) {
                            chatActivityEnterView.b2(0, true);
                            s02 s02Var2 = chatActivityEnterView.Y0;
                            if (s02Var2 != null) {
                                s02Var2.r(false);
                            }
                            yz1 yz1Var4 = chatActivityEnterView.I0;
                            if (yz1Var4 != null) {
                                yz1Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.r4) {
                            chatActivityEnterView.c2(false, true, false, true);
                            chatActivityEnterView.d4 = true;
                            cm.g3(new iy1(chatActivityEnterView, (byte) 5), 200L);
                            return;
                        }
                        chatActivityEnterView.r1();
                        return;
                    } else {
                        chatActivityEnterView.k2(1, 0, true, true);
                        s02 s02Var3 = chatActivityEnterView.Y0;
                        yz1 yz1Var5 = chatActivityEnterView.I0;
                        if (yz1Var5 != null && yz1Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (zw1Var2 != null) {
                            pr5 pr5Var = zw1Var2.Q1;
                            if (pr5Var != null) {
                                if (pr5Var.c0) {
                                    pr5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            zw1Var2.Q1 = null;
                            if (z3) {
                                z2 = true;
                                s02Var3.A(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        s02Var3.A(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                float f14 = ChatActivityEnterView.j9;
                kb kbVar3 = chatActivityEnterView.b0;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.B1();
                    return;
                }
                return;
            case 5:
                float f15 = ChatActivityEnterView.j9;
                chatActivityEnterView.o1();
                return;
            case 6:
                float f16 = ChatActivityEnterView.j9;
                chatActivityEnterView.s1();
                return;
            case 7:
                float f17 = ChatActivityEnterView.j9;
                c12 c12Var2 = chatActivityEnterView.R3;
                if (c12Var2 != null) {
                    c12Var2.b0();
                    return;
                }
                return;
            case 8:
                float f18 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.f0;
                        if (numberTextView != null) {
                            cm.D3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.f0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    x02 C = chatActivityEnterView.C();
                    chatActivityEnterView.U2 = C;
                    r61 d = r61.d(chatActivityEnterView.U);
                    String str2 = chatActivityEnterView.T2.link;
                    String str3 = C.a;
                    ArrayList<TLRPC.MessageEntity> arrayList4 = C.b;
                    iy1 iy1Var = new iy1(chatActivityEnterView, (byte) 6);
                    TL_account.TL_businessChatLink c2 = d.c(str2);
                    if (c2 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList4;
                        tL_inputBusinessChatLink.title = c2.title;
                        d.b(c2, tL_inputBusinessChatLink, iy1Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                float f19 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.W0.getVisibility() == 0 && chatActivityEnterView.W0.getAlpha() == 1.0f && !chatActivityEnterView.c4) {
                    if (!chatActivityEnterView.r3 || (yz1Var = chatActivityEnterView.I0) == null || !yz1Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.b2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.y();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.P(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (s02Var = chatActivityEnterView.Y0) != null) {
                                s02Var.N(false);
                            }
                        } else if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.Y0.N(true);
                        }
                        if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.c2(!chatActivityEnterView.r4, true, false, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                float f20 = ChatActivityEnterView.j9;
                dr0 dr0Var = chatActivityEnterView.p0;
                boolean z5 = dr0Var.w;
                dr0Var.setOpened(!z5);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.M0()) {
                    if (!z5) {
                        if (!chatActivityEnterView.a1 && !chatActivityEnterView.b1) {
                            chatActivityEnterView.u1();
                            return;
                        }
                        cm.g3(new iy1(chatActivityEnterView, (byte) 20), 275L);
                        chatActivityEnterView.P0(false);
                        return;
                    }
                    return;
                }
                wz1 wz1Var = chatActivityEnterView.q0;
                if (!z5) {
                    if (wz1Var == null) {
                        wz1 wz1Var2 = new wz1(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.q0 = wz1Var2;
                        ev evVar = wz1Var2.c;
                        chatActivityEnterView.getContext();
                        evVar.setLayoutManager(new ug6());
                        ev evVar2 = chatActivityEnterView.q0.c;
                        ?? gn9Var = new gn9();
                        gn9Var.c = new ArrayList();
                        gn9Var.d = new ArrayList();
                        gn9Var.e = new ArrayList();
                        chatActivityEnterView.r0 = gn9Var;
                        evVar2.setAdapter(gn9Var);
                        chatActivityEnterView.q0.c.setOnItemClickListener(new xz1(chatActivityEnterView));
                        chatActivityEnterView.q0.c.setOnItemLongClickListener(new mz1(chatActivityEnterView));
                        chatActivityEnterView.q0.setClipToPadding(false);
                        chatActivityEnterView.e2.addView(chatActivityEnterView.q0, zdf.e(-1, -1, 80));
                        chatActivityEnterView.q0.setVisibility(8);
                        cu6 cu6Var = chatActivityEnterView.M8;
                        if (cu6Var != null) {
                            chatActivityEnterView.r0.E(cu6Var);
                        }
                        chatActivityEnterView.v2();
                    }
                    wz1 wz1Var3 = chatActivityEnterView.q0;
                    if (wz1Var3.getVisibility() != 0) {
                        wz1Var3.setVisibility(0);
                        wz1Var3.c.B0(0);
                        wz1Var3.n = true;
                        wz1Var3.f = false;
                        return;
                    } else if (wz1Var3.f) {
                        wz1Var3.f = false;
                        wz1Var3.a();
                        wz1Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (wz1Var != null) {
                    wz1Var.c();
                    return;
                } else {
                    return;
                }
            case 11:
                float f21 = ChatActivityEnterView.j9;
                yz1 yz1Var6 = chatActivityEnterView.I0;
                if (yz1Var6 == null) {
                    str = "";
                } else {
                    str = yz1Var6.getText().toString();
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
                float f22 = ChatActivityEnterView.j9;
                ui7 ui7Var = chatActivityEnterView.P0;
                if (ui7Var == null || ui7Var.x0) {
                    AnimatorSet animatorSet = chatActivityEnterView.l3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.j0 == null) {
                        chatActivityEnterView.G1();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                float f23 = ChatActivityEnterView.j9;
                chatActivityEnterView.s1();
                return;
            case 14:
                float f24 = ChatActivityEnterView.j9;
                tz1 tz1Var = chatActivityEnterView.R0;
                if (tz1Var != null && tz1Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                ek.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new kz1(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                return;
            case 15:
                float f25 = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                tz1 tz1Var2 = chatActivityEnterView3.R0;
                if (tz1Var2 != null && tz1Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.H1(true, 2147483646, 0, 0L, true);
                return;
            case 16:
                float f26 = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                tz1 tz1Var3 = chatActivityEnterView4.R0;
                if (tz1Var3 != null && tz1Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.H1(false, 0, 0, 0L, true);
                return;
            case 17:
                float f27 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.h9 == 3 && (c12Var = chatActivityEnterView.R3) != null) {
                    c12Var.Z0();
                    return;
                }
                return;
            case 18:
                float f28 = ChatActivityEnterView.j9;
                AnimatorSet animatorSet2 = chatActivityEnterView.l3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.U1;
                    int[] iArr3 = chatActivityEnterView.T1;
                    if (chatActivityEnterView.M1 && !chatActivityEnterView.W1 && (vl9Var = chatActivityEnterView.l1) != null && chatActivityEnterView.T3 != null && vl9Var.getVisibility() == 0 && chatActivityEnterView.l1.getWidth() > 0 && (ei9Var = chatActivityEnterView.k1) != null) {
                        if (chatActivityEnterView.l1.V0 == null) {
                            ei9Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.l1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                            chatActivityEnterView.D5 = null;
                            float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - cm.M(3.0f);
                            chatActivityEnterView.N8 = SystemClock.uptimeMillis() + 380;
                            zy1 zy1Var = chatActivityEnterView.j2;
                            if (zy1Var != null) {
                                zy1Var.invalidate();
                            }
                            cm.g3(new bl1(chatActivityEnterView, tL_document, (byte) 25), 100L);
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
                            chatActivityEnterView.I5.setInterpolator(i83.g);
                            chatActivityEnterView.I5.addUpdateListener(new qx1(chatActivityEnterView, (byte) 6));
                            chatActivityEnterView.I5.start();
                            s8d s8dVar = chatActivityEnterView.u1;
                            if (s8dVar != null && (j8dVar = s8dVar.R) != null && j8dVar.T) {
                                j8dVar.T = false;
                                j8dVar.h0 = -1;
                                j8dVar.invalidate();
                            }
                            vl9 vl9Var2 = chatActivityEnterView.l1;
                            nz1 nz1Var = new nz1(chatActivityEnterView);
                            RectF rectF = vl9Var2.i0;
                            edb edbVar = vl9Var2.L0;
                            if (vl9Var2.V0 == null && !vl9Var2.Z0) {
                                int width2 = vl9Var2.getWidth();
                                int height2 = vl9Var2.getHeight();
                                if (vl9Var2.g0 && width2 > 0 && height2 > 0) {
                                    vl9Var2.setPlaying(false);
                                    vl9Var2.s0 = false;
                                    vl9Var2.c0 = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f29 = width2;
                                        rectF.set(0.0f, 0.0f, f29, height2);
                                        vl9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i13 = width2;
                                        int i14 = height2;
                                        vl9Var2.c1 = vl9Var2.f();
                                        if (width < f29 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        vl9Var2.b1 = z4;
                                        int max = Math.max(1, Math.round(cm.p * 0.75f));
                                        int i15 = 0;
                                        for (int i16 = 0; i16 < i14; i16 += max) {
                                            for (int i17 = 0; i17 < i13; i17 += max) {
                                                int i18 = iArr4[(i16 * i13) + i17];
                                                if ((i18 >>> 24) > 60) {
                                                    if (vl9Var2.e(i18)) {
                                                        i15++;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                        }
                                        if (i15 > 1100) {
                                            f2 = 1100.0f / i15;
                                        } else {
                                            f2 = 1.0f;
                                        }
                                        if (i8 > 0) {
                                            f3 = Math.min(1.0f, 360.0f / i8);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        edbVar.a();
                                        edbVar.T = 0.0f;
                                        edbVar.S = 0.0f;
                                        edbVar.e(vl9Var2.c1);
                                        edbVar.b = edb.l(j6c.u0(j6c.Je, vl9Var2.a), vl9Var2.c1);
                                        float f30 = cm.p;
                                        int i19 = 0;
                                        int i20 = 0;
                                        int i21 = 0;
                                        while (i19 < i14) {
                                            int i22 = 0;
                                            while (i22 < i13) {
                                                int i23 = iArr4[(i19 * i13) + i22];
                                                int i24 = i13;
                                                int i25 = i14;
                                                if ((i23 >>> 24) > 60) {
                                                    i21++;
                                                    int i26 = i21 * 7;
                                                    float c3 = vl9.c(i26 + 3);
                                                    if (vl9Var2.e(i23)) {
                                                        f8 = f2;
                                                    } else {
                                                        f8 = f3;
                                                    }
                                                    if (c3 <= f8) {
                                                        if (vl9Var2.b1) {
                                                            f9 = i22 / f29;
                                                        } else {
                                                            f9 = 1.0f - (i22 / f29);
                                                        }
                                                        float c4 = vl9.c(i26 + 13) * 0.04f;
                                                        float c5 = vl9.c(i26 + 11);
                                                        float f31 = c5 - 0.5f;
                                                        f5 = f2;
                                                        float f32 = max;
                                                        i6 = max;
                                                        float f33 = (f31 * f32) + i22;
                                                        float c6 = vl9.c(i26 + 12) - 0.5f;
                                                        i7 = i19;
                                                        float f34 = (c6 * f32) + i19;
                                                        f6 = f3;
                                                        f7 = f29;
                                                        float g = fr1.g(c5, 0.25f, 0.25f, width - f33, f33);
                                                        f4 = height;
                                                        vl9Var2.L0.j(f33, f34, g, Math.min(f34, f4) - (((vl9.c(i26 + 14) * 9.0f) + 3.0f) * f30), y40.y(c6, 4.0f, f30, width), y40.y(f31, 4.0f, f30, f4), cyb.A(f9, 0.3f, 0.8f, (vl9.c(i26 + 15) * 0.2f) + 0.45f), ((c4 + (0.42f * f9)) * 760.0f) / 1000.0f);
                                                        i20++;
                                                        i22 += i6;
                                                        height = f4;
                                                        f3 = f6;
                                                        i13 = i24;
                                                        i14 = i25;
                                                        f2 = f5;
                                                        max = i6;
                                                        i19 = i7;
                                                        f29 = f7;
                                                    }
                                                }
                                                f4 = height;
                                                i6 = max;
                                                f5 = f2;
                                                i7 = i19;
                                                f6 = f3;
                                                f7 = f29;
                                                i22 += i6;
                                                height = f4;
                                                f3 = f6;
                                                i13 = i24;
                                                i14 = i25;
                                                f2 = f5;
                                                max = i6;
                                                i19 = i7;
                                                f29 = f7;
                                            }
                                            i19 += max;
                                            i14 = i14;
                                        }
                                        vl9Var2.V0 = createBitmap;
                                        vl9Var2.W0 = i20;
                                        vl9Var2.Y0 = nz1Var;
                                        vl9Var2.X0 = SystemClock.uptimeMillis();
                                        vl9Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        nz1Var.a();
                                        return;
                                    }
                                }
                                nz1Var.a();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    chatActivityEnterView.D1();
                    return;
                }
                return;
            case 19:
                float f35 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.b2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    yz1 yz1Var7 = chatActivityEnterView.I0;
                    if (yz1Var7 != null) {
                        yz1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.f3 != null) {
                    if (chatActivityEnterView.W0() && chatActivityEnterView.X2 == 1) {
                        if (chatActivityEnterView.W0() && chatActivityEnterView.X2 == 1) {
                            chatActivityEnterView.k2(0, 1, true, false);
                        }
                    } else {
                        chatActivityEnterView.k2(1, 1, true, true);
                    }
                } else if (chatActivityEnterView.h3) {
                    chatActivityEnterView.setFieldText("/");
                    yz1 yz1Var8 = chatActivityEnterView.I0;
                    if (yz1Var8 != null) {
                        yz1Var8.requestFocus();
                    }
                    chatActivityEnterView.q1();
                }
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.c2(false, false, false, true);
                    return;
                }
                return;
            case 20:
                float f36 = ChatActivityEnterView.j9;
                c12 c12Var3 = chatActivityEnterView.R3;
                if (c12Var3 != null && !c12Var3.d()) {
                    c12 c12Var4 = chatActivityEnterView.R3;
                    k12 k12Var = chatActivityEnterView.J0;
                    c12Var4.N0(k12Var, ((t3b) k12Var.c).getText(), true);
                    return;
                }
                return;
            case 21:
                a(view);
                return;
            default:
                float f37 = ChatActivityEnterView.j9;
                chatActivityEnterView.v0();
                return;
        }
    }
}
