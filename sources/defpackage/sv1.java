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
public final class sv1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public sv1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.X7;
        SharedPreferences.Editor edit = ef7.s1(chatActivityEnterView.R).Y3.edit();
        boolean z = true;
        if (pj0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (ef7.s1(chatActivityEnterView.R).l4.L0.f && ef7.s1(chatActivityEnterView.R).l4.K0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = ef7.s1(chatActivityEnterView.R).Y1(wec.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            hl.S3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().t8 == null || !pj0.e(chatActivityEnterView.getParentFragment().t8.birthday)) {
            z = false;
        }
        id idVar = new id(3, null, chatActivityEnterView.getContext());
        idVar.q(200L);
        idVar.setOnCancelListener(new gt0(chatActivityEnterView, on0.l(chatActivityEnterView.R, null, new zv1(chatActivityEnterView, idVar, i2, z)), (byte) 3));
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
        py1 py1Var;
        wx1 wx1Var;
        String str;
        az1 az1Var;
        l99 l99Var;
        s59 s59Var;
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
        orc orcVar;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i8 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i9 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    on3 on3Var = chatActivityEnterView.j1;
                    if (on3Var != null && on3Var.s()) {
                        on3 on3Var2 = chatActivityEnterView.j1;
                        if (on3Var2.p0 && on3Var2.s()) {
                            on3Var2.v();
                        }
                    } else {
                        on3 on3Var3 = chatActivityEnterView.j1;
                        if (on3Var3 != null && on3Var3.r()) {
                            wx1 wx1Var2 = chatActivityEnterView.F0;
                            if (wx1Var2 != null) {
                                wx1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    }
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.u3 = false;
                        chatActivityEnterView.X1 = 0L;
                        chatActivityEnterView.D2(2, true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                int i10 = ChatActivityEnterView.X7;
                hb hbVar = chatActivityEnterView.V;
                if ((hbVar == null || !hbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.W0();
                    return;
                }
                return;
            case 2:
                int i11 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                cv1 cv1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.T7 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.U0()) {
                    chatActivityEnterView2.s0 = new pv1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.T7) {
                        chatActivityEnterView2.O0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.O0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.j() > hl.M(20.0f)) {
                    int E0 = chatActivityEnterView2.O3.E0();
                    int j = chatActivityEnterView2.O3.j();
                    if (j <= hl.M(20.0f)) {
                        E0 += j;
                    }
                    if (chatActivityEnterView2.X0) {
                        E0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (E0 < hl.M(200.0f)) {
                        chatActivityEnterView2.v0 = new pv1(chatActivityEnterView2, (byte) 17);
                        chatActivityEnterView2.U();
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.y() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    lx1 lx1Var = chatActivityEnterView2.r0;
                    if (lx1Var != null) {
                        lx1Var.e = false;
                        lx1Var.l(new pta[0]);
                        return;
                    }
                    ef7 s1 = ef7.s1(chatActivityEnterView2.R);
                    if (chatActivityEnterView2.T7) {
                        peer = chatActivityEnterView2.O3.l();
                    } else {
                        ef7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                        TLRPC.ChatFull N0 = ef7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                        if (N0 != null) {
                            peer2 = N0.default_send_as;
                        }
                        TLRPC.Peer peer3 = peer2;
                        peer2 = N0;
                        peer = peer3;
                    }
                    if (peer == null && chatActivityEnterView2.O3.y() != null && !chatActivityEnterView2.O3.y().peers.isEmpty()) {
                        peer = chatActivityEnterView2.O3.y().peers.get(0).peer;
                    }
                    TLRPC.Peer peer4 = peer;
                    boolean V = gd2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                    if (chatActivityEnterView2.T7) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        cv1Var.getParentLayout().getOverlayContainerView();
                    }
                    lx1 lx1Var2 = new lx1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer4, chatActivityEnterView2.O3.y(), new ie(chatActivityEnterView2, peer2, s1, (byte) 19), chatActivityEnterView2.K4);
                    chatActivityEnterView2.r0 = lx1Var2;
                    lx1Var2.e = true;
                    lx1Var2.c = (short) 220;
                    lx1Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.r0.setClippingEnabled(true);
                    chatActivityEnterView2.r0.setFocusable(true);
                    chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.r0.setInputMethodMode(2);
                    chatActivityEnterView2.r0.setSoftInputMode(0);
                    chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.r0.b = false;
                    int i12 = -hl.M(4.0f);
                    int[] iArr = new int[2];
                    if (hl.P1() && cv1Var != null) {
                        cv1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i12;
                    } else {
                        i = i12;
                    }
                    int E02 = chatActivityEnterView2.O3.E0();
                    int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                    int j2 = chatActivityEnterView2.O3.j();
                    if (j2 <= hl.M(20.0f)) {
                        E02 += j2;
                    }
                    if (chatActivityEnterView2.X0) {
                        E02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i13 = (i12 << 1) + E02;
                    if (cv1Var != null && cv1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = hl.m;
                    }
                    if (measuredHeight < (i13 - i2) - chatActivityEnterView2.r0.p.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i12) - hl.M(2.0f);
                    } else {
                        if (cv1Var != null && cv1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = hl.m;
                        }
                        chatActivityEnterView2.r0.o.getLayoutParams().height = ((E02 - i3) - hl.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final lx1 lx1Var3 = chatActivityEnterView2.r0;
                    View view2 = lx1Var3.u;
                    ra9 ra9Var = lx1Var3.v;
                    TLRPC.Peer peer5 = lx1Var3.r;
                    oba obaVar = lx1Var3.o;
                    i46 i46Var = lx1Var3.t;
                    ArrayList arrayList = lx1Var3.z;
                    int size = arrayList.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = arrayList.get(i14);
                        i14++;
                        ((pta) obj).d();
                    }
                    arrayList.clear();
                    i46Var.setPivotX(hl.M(8.0f));
                    i46Var.setPivotY(i46Var.getMeasuredHeight() - hl.M(8.0f));
                    obaVar.setPivotX(0.0f);
                    obaVar.setPivotY(0.0f);
                    ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = lx1Var3.s.peers;
                    if (peer5 != null) {
                        int M = hl.M(54.0f);
                        c = 3;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        c2 = 2;
                        int i15 = 0;
                        while (i15 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i15).peer;
                            View view3 = view2;
                            ra9 ra9Var2 = ra9Var;
                            long j3 = peer6.channel_id;
                            if (j3 == 0 || j3 != peer5.channel_id) {
                                long j4 = peer6.user_id;
                                if (j4 == 0 || j4 != peer5.user_id) {
                                    long j5 = peer6.chat_id;
                                    if (j5 == 0 || j5 != peer5.chat_id) {
                                        i15++;
                                        view2 = view3;
                                        ra9Var = ra9Var2;
                                    }
                                }
                            }
                            if (i15 != arrayList2.size() - 1 && ra9Var2.getMeasuredHeight() < size2) {
                                i5 = ra9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            lx1Var3.w.g1(i15, (size2 - ((arrayList2.size() - 2) * M)) + hl.M(7.0f) + i5);
                            if (ra9Var2.computeVerticalScrollOffset() > 0) {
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
                    obaVar.setAlpha(0.25f);
                    pta ptaVar = new pta(i46Var, pta.q);
                    ptaVar.m = dp1.j(1.0f, 750.0f, 1.0f);
                    ptaVar.b(new et3() {
                        @Override
                        public final void a(pta ptaVar2, float f9, float f10) {
                            byte b3 = r2;
                            lx1 lx1Var4 = lx1Var3;
                            switch (b3) {
                                case 0:
                                    lx1Var4.o.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    lx1Var4.o.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    pta ptaVar2 = new pta(i46Var, pta.r);
                    ptaVar2.m = dp1.j(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    ptaVar2.b(new et3() {
                        @Override
                        public final void a(pta ptaVar22, float f9, float f10) {
                            byte b32 = b3;
                            lx1 lx1Var4 = lx1Var3;
                            switch (b32) {
                                case 0:
                                    lx1Var4.o.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    lx1Var4.o.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    ct3 ct3Var = pta.v;
                    pta ptaVar3 = new pta(i46Var, ct3Var);
                    ptaVar3.m = dp1.j(1.0f, 750.0f, 1.0f);
                    pta ptaVar4 = new pta(obaVar, ct3Var);
                    ptaVar4.m = dp1.j(1.0f, 750.0f, 1.0f);
                    pta[] ptaVarArr = new pta[4];
                    ptaVarArr[0] = ptaVar;
                    ptaVarArr[1] = ptaVar2;
                    ptaVarArr[c2] = ptaVar3;
                    ptaVarArr[c] = ptaVar4;
                    for (pta ptaVar5 : Arrays.asList(ptaVarArr)) {
                        arrayList.add(ptaVar5);
                        ptaVar5.a(new y11(lx1Var3, ptaVar5, (byte) 7));
                        ptaVar5.h();
                    }
                    lx1 lx1Var4 = chatActivityEnterView2.r0;
                    chatActivityEnterView2.t0 = i;
                    chatActivityEnterView2.u0 = i4;
                    lx1Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.q0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                int i16 = ChatActivityEnterView.X7;
                cv1 cv1Var2 = chatActivityEnterView.E3;
                ww1 ww1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        if (chatActivityEnterView.B0) {
                            f = 0.5f;
                        } else {
                            f = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new sm1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.b7.addListener(new t7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(v43.i);
                        chatActivityEnterView.b7.start();
                        return;
                    }
                    return;
                }
                hb hbVar2 = chatActivityEnterView.V;
                if (hbVar2 == null || !hbVar2.f) {
                    if (ww1Var.x) {
                        jw5 jw5Var = chatActivityEnterView.x7;
                        if (jw5Var != null) {
                            jw5Var.v();
                            chatActivityEnterView.x7 = null;
                            return;
                        }
                        wx1 wx1Var3 = chatActivityEnterView.F0;
                        if (wx1Var3 != null && cv1Var2 != null) {
                            wx1Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.b2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            jw5 jw5Var2 = new jw5(frameLayout, chatActivityEnterView.K4, ww1Var, false, false, true);
                            jw5Var2.i0 = hl.M(280.0f);
                            cv1.D6(new g57(jw5Var2, chatActivityEnterView.F0), cv1Var2.h, true, true, true, true);
                            jw5Var2.f0 = true;
                            jw5Var2.p = new lj1(chatActivityEnterView, jw5Var2, (byte) 27);
                            chatActivityEnterView.x7 = jw5Var2;
                            jw5Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.B0) {
                        chatActivityEnterView.j2();
                        return;
                    } else if (chatActivityEnterView.U0() && chatActivityEnterView.U2 == 0) {
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            py1 py1Var2 = chatActivityEnterView.V0;
                            if (py1Var2 != null) {
                                py1Var2.r(false);
                            }
                            wx1 wx1Var4 = chatActivityEnterView.F0;
                            if (wx1Var4 != null) {
                                wx1Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.o4) {
                            chatActivityEnterView.a2(false, true, false, true);
                            chatActivityEnterView.a4 = true;
                            hl.e3(new iw1(chatActivityEnterView, (byte) 4), 200L);
                            return;
                        }
                        chatActivityEnterView.p1();
                        return;
                    } else {
                        chatActivityEnterView.i2(1, 0, true, true);
                        py1 py1Var3 = chatActivityEnterView.V0;
                        wx1 wx1Var5 = chatActivityEnterView.F0;
                        if (wx1Var5 != null && wx1Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (cv1Var2 != null) {
                            ni5 ni5Var = cv1Var2.N1;
                            if (ni5Var != null) {
                                if (ni5Var.W) {
                                    ni5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            cv1Var2.N1 = null;
                            if (z3) {
                                z2 = true;
                                py1Var3.A(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        py1Var3.A(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                int i17 = ChatActivityEnterView.X7;
                hb hbVar3 = chatActivityEnterView.V;
                if ((hbVar3 == null || !hbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.S1();
                    return;
                }
                return;
            case 5:
                int i18 = ChatActivityEnterView.X7;
                chatActivityEnterView.m1();
                return;
            case 6:
                int i19 = ChatActivityEnterView.X7;
                chatActivityEnterView.q1();
                return;
            case 7:
                int i20 = ChatActivityEnterView.X7;
                az1 az1Var2 = chatActivityEnterView.O3;
                if (az1Var2 != null) {
                    az1Var2.i0();
                    return;
                }
                return;
            case 8:
                int i21 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            hl.B3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.c0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    vy1 C = chatActivityEnterView.C();
                    chatActivityEnterView.R2 = C;
                    s41 d = s41.d(chatActivityEnterView.R);
                    String str2 = chatActivityEnterView.Q2.link;
                    String str3 = C.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                    iw1 iw1Var = new iw1(chatActivityEnterView, (byte) 5);
                    TL_account.TL_businessChatLink c3 = d.c(str2);
                    if (c3 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList3;
                        tL_inputBusinessChatLink.title = c3.title;
                        d.b(c3, tL_inputBusinessChatLink, iw1Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                int i22 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (wx1Var = chatActivityEnterView.F0) == null || !wx1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Z1(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.y();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.P(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (py1Var = chatActivityEnterView.V0) != null) {
                                py1Var.N(false);
                            }
                        } else if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.V0.N(true);
                        }
                        if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.a2(!chatActivityEnterView.o4, true, false, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 10:
                int i23 = ChatActivityEnterView.X7;
                ep0 ep0Var = chatActivityEnterView.m0;
                boolean z5 = ep0Var.w;
                ep0Var.setOpened(!z5);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.K0()) {
                    if (!z5) {
                        if (!chatActivityEnterView.X0 && !chatActivityEnterView.Y0) {
                            chatActivityEnterView.s1();
                            return;
                        }
                        hl.e3(new iw1(chatActivityEnterView, (byte) 19), 275L);
                        chatActivityEnterView.N0(false);
                        return;
                    }
                    return;
                }
                tx1 tx1Var = chatActivityEnterView.n0;
                if (!z5) {
                    if (tx1Var == null) {
                        tx1 tx1Var2 = new tx1(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.n0 = tx1Var2;
                        fu fuVar = tx1Var2.c;
                        chatActivityEnterView.getContext();
                        fuVar.setLayoutManager(new e76());
                        fu fuVar2 = chatActivityEnterView.n0.c;
                        ?? xa9Var = new xa9();
                        xa9Var.c = new ArrayList();
                        xa9Var.d = new ArrayList();
                        xa9Var.e = new ArrayList();
                        chatActivityEnterView.o0 = xa9Var;
                        fuVar2.setAdapter(xa9Var);
                        chatActivityEnterView.n0.c.setOnItemClickListener(new vx1(chatActivityEnterView));
                        chatActivityEnterView.n0.c.setOnItemLongClickListener(new jx1(chatActivityEnterView));
                        chatActivityEnterView.n0.setClipToPadding(false);
                        chatActivityEnterView.b2.addView(chatActivityEnterView.n0, rwe.e(-1, -1, 80));
                        chatActivityEnterView.n0.setVisibility(8);
                        ik6 ik6Var = chatActivityEnterView.A7;
                        if (ik6Var != null) {
                            chatActivityEnterView.o0.E(ik6Var);
                        }
                        chatActivityEnterView.u2();
                    }
                    tx1 tx1Var3 = chatActivityEnterView.n0;
                    if (tx1Var3.getVisibility() != 0) {
                        tx1Var3.setVisibility(0);
                        tx1Var3.c.y0(0);
                        tx1Var3.n = true;
                        tx1Var3.f = false;
                        return;
                    } else if (tx1Var3.f) {
                        tx1Var3.f = false;
                        tx1Var3.a();
                        tx1Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (tx1Var != null) {
                    tx1Var.c();
                    return;
                } else {
                    return;
                }
            case 11:
                int i24 = ChatActivityEnterView.X7;
                wx1 wx1Var6 = chatActivityEnterView.F0;
                if (wx1Var6 == null) {
                    str = "";
                } else {
                    str = wx1Var6.getText().toString();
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
                int i25 = ChatActivityEnterView.X7;
                z87 z87Var = chatActivityEnterView.M0;
                if (z87Var == null || z87Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.E1();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                int i26 = ChatActivityEnterView.X7;
                chatActivityEnterView.q1();
                return;
            case 14:
                int i27 = ChatActivityEnterView.X7;
                qx1 qx1Var = chatActivityEnterView.O0;
                if (qx1Var != null && qx1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                jj.J(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new hx1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                return;
            case 15:
                int i28 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                qx1 qx1Var2 = chatActivityEnterView3.O0;
                if (qx1Var2 != null && qx1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.F1(true, 2147483646, 0, 0L, true);
                return;
            case 16:
                int i29 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                qx1 qx1Var3 = chatActivityEnterView4.O0;
                if (qx1Var3 != null && qx1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.F1(false, 0, 0, 0L, true);
                return;
            case 17:
                int i30 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.V7 == 3 && (az1Var = chatActivityEnterView.O3) != null) {
                    az1Var.g1();
                    return;
                }
                return;
            case 18:
                int i31 = ChatActivityEnterView.X7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (chatActivityEnterView.J1 && !chatActivityEnterView.T1 && (l99Var = chatActivityEnterView.i1) != null && chatActivityEnterView.Q3 != null && l99Var.getVisibility() == 0 && chatActivityEnterView.i1.getWidth() > 0 && (s59Var = chatActivityEnterView.h1) != null) {
                        if (chatActivityEnterView.i1.S0 == null) {
                            s59Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.i1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                            chatActivityEnterView.A5 = null;
                            float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - hl.M(3.0f);
                            chatActivityEnterView.B7 = SystemClock.uptimeMillis() + 380;
                            yw1 yw1Var = chatActivityEnterView.g2;
                            if (yw1Var != null) {
                                yw1Var.invalidate();
                            }
                            hl.e3(new lj1(chatActivityEnterView, tL_document, (byte) 25), 100L);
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
                            chatActivityEnterView.F5.setInterpolator(v43.g);
                            chatActivityEnterView.F5.addUpdateListener(new tv1(chatActivityEnterView, (byte) 0));
                            chatActivityEnterView.F5.start();
                            wrc wrcVar = chatActivityEnterView.r1;
                            if (wrcVar != null && (orcVar = wrcVar.L) != null && orcVar.R) {
                                orcVar.R = false;
                                orcVar.f0 = -1;
                                orcVar.invalidate();
                            }
                            l99 l99Var2 = chatActivityEnterView.i1;
                            kx1 kx1Var = new kx1(chatActivityEnterView);
                            RectF rectF = l99Var2.f0;
                            hza hzaVar = l99Var2.I0;
                            if (l99Var2.S0 == null && !l99Var2.W0) {
                                int width2 = l99Var2.getWidth();
                                int height2 = l99Var2.getHeight();
                                if (l99Var2.d0 && width2 > 0 && height2 > 0) {
                                    l99Var2.setPlaying(false);
                                    l99Var2.p0 = false;
                                    l99Var2.W = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f9 = width2;
                                        rectF.set(0.0f, 0.0f, f9, height2);
                                        l99Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i32 = width2;
                                        int i33 = height2;
                                        l99Var2.Z0 = l99Var2.f();
                                        if (width < f9 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        l99Var2.Y0 = z4;
                                        int max = Math.max(1, Math.round(hl.p * 0.75f));
                                        int i34 = 0;
                                        for (int i35 = 0; i35 < i33; i35 += max) {
                                            for (int i36 = 0; i36 < i32; i36 += max) {
                                                int i37 = iArr4[(i35 * i32) + i36];
                                                if ((i37 >>> 24) > 60) {
                                                    if (l99Var2.e(i37)) {
                                                        i34++;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                        }
                                        if (i34 > 1100) {
                                            f2 = 1100.0f / i34;
                                        } else {
                                            f2 = 1.0f;
                                        }
                                        if (i8 > 0) {
                                            f3 = Math.min(1.0f, 360.0f / i8);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        hzaVar.a();
                                        hzaVar.T = 0.0f;
                                        hzaVar.S = 0.0f;
                                        hzaVar.e(l99Var2.Z0);
                                        hzaVar.b = hza.l(xrb.v0(xrb.Pe, l99Var2.a), l99Var2.Z0);
                                        float f10 = hl.p;
                                        int i38 = 0;
                                        int i39 = 0;
                                        int i40 = 0;
                                        while (i38 < i33) {
                                            int i41 = 0;
                                            while (i41 < i32) {
                                                int i42 = iArr4[(i38 * i32) + i41];
                                                int i43 = i32;
                                                int i44 = i33;
                                                if ((i42 >>> 24) > 60) {
                                                    i40++;
                                                    int i45 = i40 * 7;
                                                    float c4 = l99.c(i45 + 3);
                                                    if (l99Var2.e(i42)) {
                                                        f7 = f2;
                                                    } else {
                                                        f7 = f3;
                                                    }
                                                    if (c4 <= f7) {
                                                        if (l99Var2.Y0) {
                                                            f8 = i41 / f9;
                                                        } else {
                                                            f8 = 1.0f - (i41 / f9);
                                                        }
                                                        float c5 = l99.c(i45 + 13) * 0.04f;
                                                        float c6 = l99.c(i45 + 11);
                                                        float f11 = c6 - 0.5f;
                                                        f5 = f2;
                                                        float f12 = max;
                                                        i6 = max;
                                                        float f13 = (f11 * f12) + i41;
                                                        float f14 = i38;
                                                        i7 = i38;
                                                        float c7 = l99.c(i45 + 12) - 0.5f;
                                                        float f15 = (c7 * f12) + f14;
                                                        f6 = f3;
                                                        float g = dp1.g(c6, 0.25f, 0.25f, width - f13, f13);
                                                        f4 = height;
                                                        l99Var2.I0.j(f13, f15, g, Math.min(f15, f4) - (((l99.c(i45 + 14) * 9.0f) + 3.0f) * f10), b00.x(c7, 4.0f, f10, width), b00.x(f11, 4.0f, f10, f4), irb.A(f8, 0.3f, 0.8f, (l99.c(i45 + 15) * 0.2f) + 0.45f), ((c5 + (0.42f * f8)) * 760.0f) / 1000.0f);
                                                        i39++;
                                                        i41 += i6;
                                                        height = f4;
                                                        f3 = f6;
                                                        i32 = i43;
                                                        i33 = i44;
                                                        f2 = f5;
                                                        max = i6;
                                                        i38 = i7;
                                                    }
                                                }
                                                f4 = height;
                                                i6 = max;
                                                i7 = i38;
                                                f5 = f2;
                                                f6 = f3;
                                                i41 += i6;
                                                height = f4;
                                                f3 = f6;
                                                i32 = i43;
                                                i33 = i44;
                                                f2 = f5;
                                                max = i6;
                                                i38 = i7;
                                            }
                                            i38 += max;
                                            i33 = i33;
                                        }
                                        l99Var2.S0 = createBitmap;
                                        l99Var2.T0 = i39;
                                        l99Var2.V0 = kx1Var;
                                        l99Var2.U0 = SystemClock.uptimeMillis();
                                        l99Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        kx1Var.a();
                                        return;
                                    }
                                }
                                kx1Var.a();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    chatActivityEnterView.B1();
                    return;
                }
                return;
            case 19:
                int i46 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, false);
                    chatActivityEnterView.V0.r(false);
                    wx1 wx1Var7 = chatActivityEnterView.F0;
                    if (wx1Var7 != null) {
                        wx1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.c3 != null) {
                    if (chatActivityEnterView.U0() && chatActivityEnterView.U2 == 1) {
                        if (chatActivityEnterView.U0() && chatActivityEnterView.U2 == 1) {
                            chatActivityEnterView.i2(0, 1, true, false);
                        }
                    } else {
                        chatActivityEnterView.i2(1, 1, true, true);
                    }
                } else if (chatActivityEnterView.e3) {
                    chatActivityEnterView.setFieldText("/");
                    wx1 wx1Var8 = chatActivityEnterView.F0;
                    if (wx1Var8 != null) {
                        wx1Var8.requestFocus();
                    }
                    chatActivityEnterView.o1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.a2(false, false, false, true);
                    return;
                }
                return;
            case 20:
                int i47 = ChatActivityEnterView.X7;
                az1 az1Var3 = chatActivityEnterView.O3;
                if (az1Var3 != null && !az1Var3.g()) {
                    az1 az1Var4 = chatActivityEnterView.O3;
                    fz1 fz1Var = chatActivityEnterView.G0;
                    az1Var4.b1(fz1Var, ((xpa) fz1Var.c).getText(), true);
                    return;
                }
                return;
            case 21:
                a(view);
                return;
            default:
                int i48 = ChatActivityEnterView.X7;
                chatActivityEnterView.w0();
                return;
        }
    }
}
