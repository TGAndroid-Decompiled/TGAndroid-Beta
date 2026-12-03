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
public final class rw1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public rw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.Y7;
        SharedPreferences.Editor edit = yg7.s1(chatActivityEnterView.R).Y3.edit();
        boolean z = true;
        if (nk0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (yg7.s1(chatActivityEnterView.R).l4.M0.f && yg7.s1(chatActivityEnterView.R).l4.L0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = yg7.s1(chatActivityEnterView.R).Y1(xgc.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            ol.S3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().t8 == null || !nk0.e(chatActivityEnterView.getParentFragment().t8.birthday)) {
            z = false;
        }
        pd pdVar = new pd(3, null, chatActivityEnterView.getContext());
        pdVar.q(200L);
        pdVar.setOnCancelListener(new eu0(chatActivityEnterView, lo0.l(chatActivityEnterView.R, null, new yw1(chatActivityEnterView, pdVar, i2, z)), (byte) 3));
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
        oz1 oz1Var;
        vy1 vy1Var;
        String str;
        zz1 zz1Var;
        fb9 fb9Var;
        n79 n79Var;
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
        ntc ntcVar;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i8 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i9 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    cp3 cp3Var = chatActivityEnterView.j1;
                    if (cp3Var != null && cp3Var.s()) {
                        cp3 cp3Var2 = chatActivityEnterView.j1;
                        if (cp3Var2.p0 && cp3Var2.s()) {
                            cp3Var2.v();
                        }
                    } else {
                        cp3 cp3Var3 = chatActivityEnterView.j1;
                        if (cp3Var3 != null && cp3Var3.r()) {
                            vy1 vy1Var2 = chatActivityEnterView.F0;
                            if (vy1Var2 != null) {
                                vy1Var2.setText("");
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
                int i10 = ChatActivityEnterView.Y7;
                hb hbVar = chatActivityEnterView.V;
                if ((hbVar == null || !hbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.V0();
                    return;
                }
                return;
            case 2:
                int i11 = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                bw1 bw1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.U7 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.U0()) {
                    chatActivityEnterView2.s0 = new ow1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.U7) {
                        chatActivityEnterView2.O0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.O0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.j() > ol.M(20.0f)) {
                    int D0 = chatActivityEnterView2.O3.D0();
                    int j = chatActivityEnterView2.O3.j();
                    if (j <= ol.M(20.0f)) {
                        D0 += j;
                    }
                    if (chatActivityEnterView2.X0) {
                        D0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (D0 < ol.M(200.0f)) {
                        chatActivityEnterView2.v0 = new ow1(chatActivityEnterView2, (byte) 17);
                        chatActivityEnterView2.V();
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.x() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ky1 ky1Var = chatActivityEnterView2.r0;
                    if (ky1Var != null) {
                        ky1Var.e = false;
                        ky1Var.l(new mva[0]);
                        return;
                    }
                    yg7 s1 = yg7.s1(chatActivityEnterView2.R);
                    if (chatActivityEnterView2.U7) {
                        peer = chatActivityEnterView2.O3.k();
                    } else {
                        yg7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                        TLRPC.ChatFull N0 = yg7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                        if (N0 != null) {
                            peer2 = N0.default_send_as;
                        }
                        TLRPC.Peer peer3 = peer2;
                        peer2 = N0;
                        peer = peer3;
                    }
                    if (peer == null && chatActivityEnterView2.O3.x() != null && !chatActivityEnterView2.O3.x().peers.isEmpty()) {
                        peer = chatActivityEnterView2.O3.x().peers.get(0).peer;
                    }
                    TLRPC.Peer peer4 = peer;
                    boolean V = ne2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                    if (chatActivityEnterView2.U7) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        bw1Var.getParentLayout().getOverlayContainerView();
                    }
                    ky1 ky1Var2 = new ky1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer4, chatActivityEnterView2.O3.x(), new pe(chatActivityEnterView2, peer2, s1, (byte) 19), chatActivityEnterView2.K4);
                    chatActivityEnterView2.r0 = ky1Var2;
                    ky1Var2.e = true;
                    ky1Var2.c = (short) 220;
                    ky1Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.r0.setClippingEnabled(true);
                    chatActivityEnterView2.r0.setFocusable(true);
                    chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.r0.setInputMethodMode(2);
                    chatActivityEnterView2.r0.setSoftInputMode(0);
                    chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.r0.b = false;
                    int i12 = -ol.M(4.0f);
                    int[] iArr = new int[2];
                    if (ol.P1() && bw1Var != null) {
                        bw1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i12;
                    } else {
                        i = i12;
                    }
                    int D02 = chatActivityEnterView2.O3.D0();
                    int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                    int j2 = chatActivityEnterView2.O3.j();
                    if (j2 <= ol.M(20.0f)) {
                        D02 += j2;
                    }
                    if (chatActivityEnterView2.X0) {
                        D02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i13 = (i12 << 1) + D02;
                    if (bw1Var != null && bw1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = ol.m;
                    }
                    if (measuredHeight < (i13 - i2) - chatActivityEnterView2.r0.p.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i12) - ol.M(2.0f);
                    } else {
                        if (bw1Var != null && bw1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = ol.m;
                        }
                        chatActivityEnterView2.r0.o.getLayoutParams().height = ((D02 - i3) - ol.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final ky1 ky1Var3 = chatActivityEnterView2.r0;
                    View view2 = ky1Var3.u;
                    lc9 lc9Var = ky1Var3.v;
                    TLRPC.Peer peer5 = ky1Var3.r;
                    gda gdaVar = ky1Var3.o;
                    z56 z56Var = ky1Var3.t;
                    ArrayList arrayList = ky1Var3.z;
                    int size = arrayList.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = arrayList.get(i14);
                        i14++;
                        ((mva) obj).d();
                    }
                    arrayList.clear();
                    z56Var.setPivotX(ol.M(8.0f));
                    z56Var.setPivotY(z56Var.getMeasuredHeight() - ol.M(8.0f));
                    gdaVar.setPivotX(0.0f);
                    gdaVar.setPivotY(0.0f);
                    ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = ky1Var3.s.peers;
                    if (peer5 != null) {
                        int M = ol.M(54.0f);
                        c = 3;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        c2 = 2;
                        int i15 = 0;
                        while (i15 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i15).peer;
                            View view3 = view2;
                            lc9 lc9Var2 = lc9Var;
                            long j3 = peer6.channel_id;
                            if (j3 == 0 || j3 != peer5.channel_id) {
                                long j4 = peer6.user_id;
                                if (j4 == 0 || j4 != peer5.user_id) {
                                    long j5 = peer6.chat_id;
                                    if (j5 == 0 || j5 != peer5.chat_id) {
                                        i15++;
                                        view2 = view3;
                                        lc9Var = lc9Var2;
                                    }
                                }
                            }
                            if (i15 != arrayList2.size() - 1 && lc9Var2.getMeasuredHeight() < size2) {
                                i5 = lc9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            ky1Var3.w.g1(i15, (size2 - ((arrayList2.size() - 2) * M)) + ol.M(7.0f) + i5);
                            if (lc9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 3;
                        c2 = 2;
                    }
                    z56Var.setScaleX(0.25f);
                    z56Var.setScaleY(0.25f);
                    gdaVar.setAlpha(0.25f);
                    mva mvaVar = new mva(z56Var, mva.q);
                    mvaVar.m = cq1.j(1.0f, 750.0f, 1.0f);
                    mvaVar.b(new su3() {
                        @Override
                        public final void a(mva mvaVar2, float f9, float f10) {
                            byte b3 = r2;
                            ky1 ky1Var4 = ky1Var3;
                            switch (b3) {
                                case 0:
                                    ky1Var4.o.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    ky1Var4.o.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    mva mvaVar2 = new mva(z56Var, mva.r);
                    mvaVar2.m = cq1.j(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    mvaVar2.b(new su3() {
                        @Override
                        public final void a(mva mvaVar22, float f9, float f10) {
                            byte b32 = b3;
                            ky1 ky1Var4 = ky1Var3;
                            switch (b32) {
                                case 0:
                                    ky1Var4.o.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    ky1Var4.o.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    qu3 qu3Var = mva.v;
                    mva mvaVar3 = new mva(z56Var, qu3Var);
                    mvaVar3.m = cq1.j(1.0f, 750.0f, 1.0f);
                    mva mvaVar4 = new mva(gdaVar, qu3Var);
                    mvaVar4.m = cq1.j(1.0f, 750.0f, 1.0f);
                    mva[] mvaVarArr = new mva[4];
                    mvaVarArr[0] = mvaVar;
                    mvaVarArr[1] = mvaVar2;
                    mvaVarArr[c2] = mvaVar3;
                    mvaVarArr[c] = mvaVar4;
                    for (mva mvaVar5 : Arrays.asList(mvaVarArr)) {
                        arrayList.add(mvaVar5);
                        mvaVar5.a(new v21(ky1Var3, mvaVar5, (byte) 6));
                        mvaVar5.h();
                    }
                    ky1 ky1Var4 = chatActivityEnterView2.r0;
                    chatActivityEnterView2.t0 = i;
                    chatActivityEnterView2.u0 = i4;
                    ky1Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.q0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                int i16 = ChatActivityEnterView.Y7;
                bw1 bw1Var2 = chatActivityEnterView.E3;
                vx1 vx1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.c7 == null) {
                        chatActivityEnterView.d7 = true;
                        if (chatActivityEnterView.B0) {
                            f = 0.5f;
                        } else {
                            f = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.c7 = ofFloat;
                        ofFloat.addUpdateListener(new rn1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.c7.addListener(new t7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.c7.setDuration(180L);
                        chatActivityEnterView.c7.setInterpolator(j63.i);
                        chatActivityEnterView.c7.start();
                        return;
                    }
                    return;
                }
                hb hbVar2 = chatActivityEnterView.V;
                if (hbVar2 == null || !hbVar2.f) {
                    if (vx1Var.x) {
                        by5 by5Var = chatActivityEnterView.y7;
                        if (by5Var != null) {
                            by5Var.v();
                            chatActivityEnterView.y7 = null;
                            return;
                        }
                        vy1 vy1Var3 = chatActivityEnterView.F0;
                        if (vy1Var3 != null && bw1Var2 != null) {
                            vy1Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.b2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            by5 by5Var2 = new by5(frameLayout, chatActivityEnterView.K4, vx1Var, false, false, true);
                            by5Var2.i0 = ol.M(280.0f);
                            bw1.E6(new x67(by5Var2, chatActivityEnterView.F0), bw1Var2.h, true, true, true, true);
                            by5Var2.f0 = true;
                            by5Var2.p = new kk1(chatActivityEnterView, by5Var2, (byte) 27);
                            chatActivityEnterView.y7 = by5Var2;
                            by5Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.B0) {
                        chatActivityEnterView.j2();
                        return;
                    } else if (chatActivityEnterView.U0() && chatActivityEnterView.U2 == 0) {
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            oz1 oz1Var2 = chatActivityEnterView.V0;
                            if (oz1Var2 != null) {
                                oz1Var2.r(false);
                            }
                            vy1 vy1Var4 = chatActivityEnterView.F0;
                            if (vy1Var4 != null) {
                                vy1Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.o4) {
                            chatActivityEnterView.a2(false, true, false, true);
                            chatActivityEnterView.a4 = true;
                            ol.e3(new hx1(chatActivityEnterView, (byte) 4), 200L);
                            return;
                        }
                        chatActivityEnterView.p1();
                        return;
                    } else {
                        chatActivityEnterView.i2(1, 0, true, true);
                        oz1 oz1Var3 = chatActivityEnterView.V0;
                        vy1 vy1Var5 = chatActivityEnterView.F0;
                        if (vy1Var5 != null && vy1Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (bw1Var2 != null) {
                            ek5 ek5Var = bw1Var2.N1;
                            if (ek5Var != null) {
                                if (ek5Var.W) {
                                    ek5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            bw1Var2.N1 = null;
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
                int i17 = ChatActivityEnterView.Y7;
                hb hbVar3 = chatActivityEnterView.V;
                if ((hbVar3 == null || !hbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.S1();
                    return;
                }
                return;
            case 5:
                int i18 = ChatActivityEnterView.Y7;
                chatActivityEnterView.m1();
                return;
            case 6:
                int i19 = ChatActivityEnterView.Y7;
                chatActivityEnterView.q1();
                return;
            case 7:
                int i20 = ChatActivityEnterView.Y7;
                zz1 zz1Var2 = chatActivityEnterView.O3;
                if (zz1Var2 != null) {
                    zz1Var2.f0();
                    return;
                }
                return;
            case 8:
                int i21 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            ol.B3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.c0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    uz1 B = chatActivityEnterView.B();
                    chatActivityEnterView.R2 = B;
                    p51 d = p51.d(chatActivityEnterView.R);
                    String str2 = chatActivityEnterView.Q2.link;
                    String str3 = B.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = B.b;
                    hx1 hx1Var = new hx1(chatActivityEnterView, (byte) 5);
                    TL_account.TL_businessChatLink c3 = d.c(str2);
                    if (c3 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList3;
                        tL_inputBusinessChatLink.title = c3.title;
                        d.b(c3, tL_inputBusinessChatLink, hx1Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                int i22 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (vy1Var = chatActivityEnterView.F0) == null || !vy1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Z1(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.y();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (oz1Var = chatActivityEnterView.V0) != null) {
                                oz1Var.O(false);
                            }
                        } else if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.V0.O(true);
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
                int i23 = ChatActivityEnterView.Y7;
                bq0 bq0Var = chatActivityEnterView.m0;
                boolean z5 = bq0Var.w;
                bq0Var.setOpened(!z5);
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
                        ol.e3(new hx1(chatActivityEnterView, (byte) 19), 275L);
                        chatActivityEnterView.N0(false);
                        return;
                    }
                    return;
                }
                sy1 sy1Var = chatActivityEnterView.n0;
                if (!z5) {
                    if (sy1Var == null) {
                        sy1 sy1Var2 = new sy1(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.n0 = sy1Var2;
                        ru ruVar = sy1Var2.c;
                        chatActivityEnterView.getContext();
                        ruVar.setLayoutManager(new u86());
                        ru ruVar2 = chatActivityEnterView.n0.c;
                        ?? rc9Var = new rc9();
                        rc9Var.c = new ArrayList();
                        rc9Var.d = new ArrayList();
                        rc9Var.e = new ArrayList();
                        chatActivityEnterView.o0 = rc9Var;
                        ruVar2.setAdapter(rc9Var);
                        chatActivityEnterView.n0.c.setOnItemClickListener(new uy1(chatActivityEnterView));
                        chatActivityEnterView.n0.c.setOnItemLongClickListener(new iy1(chatActivityEnterView));
                        chatActivityEnterView.n0.setClipToPadding(false);
                        chatActivityEnterView.b2.addView(chatActivityEnterView.n0, sye.e(-1, -1, 80));
                        chatActivityEnterView.n0.setVisibility(8);
                        zl6 zl6Var = chatActivityEnterView.B7;
                        if (zl6Var != null) {
                            chatActivityEnterView.o0.E(zl6Var);
                        }
                        chatActivityEnterView.u2();
                    }
                    sy1 sy1Var3 = chatActivityEnterView.n0;
                    if (sy1Var3.getVisibility() != 0) {
                        sy1Var3.setVisibility(0);
                        sy1Var3.c.z0(0);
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
            case 11:
                int i24 = ChatActivityEnterView.Y7;
                vy1 vy1Var6 = chatActivityEnterView.F0;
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
            case 12:
                int i25 = ChatActivityEnterView.Y7;
                sa7 sa7Var = chatActivityEnterView.M0;
                if (sa7Var == null || sa7Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.E1();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                int i26 = ChatActivityEnterView.Y7;
                chatActivityEnterView.q1();
                return;
            case 14:
                int i27 = ChatActivityEnterView.Y7;
                py1 py1Var = chatActivityEnterView.O0;
                if (py1Var != null && py1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                qj.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new gy1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                return;
            case 15:
                int i28 = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                py1 py1Var2 = chatActivityEnterView3.O0;
                if (py1Var2 != null && py1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.F1(true, 2147483646, 0, 0L, true);
                return;
            case 16:
                int i29 = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                py1 py1Var3 = chatActivityEnterView4.O0;
                if (py1Var3 != null && py1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.F1(false, 0, 0, 0L, true);
                return;
            case 17:
                int i30 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.W7 == 3 && (zz1Var = chatActivityEnterView.O3) != null) {
                    zz1Var.e1();
                    return;
                }
                return;
            case 18:
                int i31 = ChatActivityEnterView.Y7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (chatActivityEnterView.J1 && !chatActivityEnterView.T1 && (fb9Var = chatActivityEnterView.i1) != null && chatActivityEnterView.Q3 != null && fb9Var.getVisibility() == 0 && chatActivityEnterView.i1.getWidth() > 0 && (n79Var = chatActivityEnterView.h1) != null) {
                        if (chatActivityEnterView.i1.S0 == null) {
                            n79Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.i1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                            chatActivityEnterView.A5 = null;
                            float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - ol.M(3.0f);
                            chatActivityEnterView.C7 = SystemClock.uptimeMillis() + 380;
                            xx1 xx1Var = chatActivityEnterView.g2;
                            if (xx1Var != null) {
                                xx1Var.invalidate();
                            }
                            ol.e3(new kk1(chatActivityEnterView, tL_document, (byte) 25), 100L);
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
                            chatActivityEnterView.F5.setInterpolator(j63.g);
                            chatActivityEnterView.F5.addUpdateListener(new sw1(chatActivityEnterView, (byte) 0));
                            chatActivityEnterView.F5.start();
                            vtc vtcVar = chatActivityEnterView.r1;
                            if (vtcVar != null && (ntcVar = vtcVar.L) != null && ntcVar.R) {
                                ntcVar.R = false;
                                ntcVar.f0 = -1;
                                ntcVar.invalidate();
                            }
                            fb9 fb9Var2 = chatActivityEnterView.i1;
                            jy1 jy1Var = new jy1(chatActivityEnterView);
                            RectF rectF = fb9Var2.f0;
                            e1b e1bVar = fb9Var2.I0;
                            if (fb9Var2.S0 == null && !fb9Var2.W0) {
                                int width2 = fb9Var2.getWidth();
                                int height2 = fb9Var2.getHeight();
                                if (fb9Var2.d0 && width2 > 0 && height2 > 0) {
                                    fb9Var2.setPlaying(false);
                                    fb9Var2.p0 = false;
                                    fb9Var2.W = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f9 = width2;
                                        rectF.set(0.0f, 0.0f, f9, height2);
                                        fb9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i32 = width2;
                                        int i33 = height2;
                                        fb9Var2.Z0 = fb9Var2.f();
                                        if (width < f9 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        fb9Var2.Y0 = z4;
                                        int max = Math.max(1, Math.round(ol.p * 0.75f));
                                        int i34 = 0;
                                        for (int i35 = 0; i35 < i33; i35 += max) {
                                            for (int i36 = 0; i36 < i32; i36 += max) {
                                                int i37 = iArr4[(i35 * i32) + i36];
                                                if ((i37 >>> 24) > 60) {
                                                    if (fb9Var2.e(i37)) {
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
                                        e1bVar.a();
                                        e1bVar.T = 0.0f;
                                        e1bVar.S = 0.0f;
                                        e1bVar.e(fb9Var2.Z0);
                                        e1bVar.b = e1b.l(wtb.v0(wtb.Pe, fb9Var2.a), fb9Var2.Z0);
                                        float f10 = ol.p;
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
                                                    float c4 = fb9.c(i45 + 3);
                                                    if (fb9Var2.e(i42)) {
                                                        f7 = f2;
                                                    } else {
                                                        f7 = f3;
                                                    }
                                                    if (c4 <= f7) {
                                                        if (fb9Var2.Y0) {
                                                            f8 = i41 / f9;
                                                        } else {
                                                            f8 = 1.0f - (i41 / f9);
                                                        }
                                                        float c5 = fb9.c(i45 + 13) * 0.04f;
                                                        float c6 = fb9.c(i45 + 11);
                                                        float f11 = c6 - 0.5f;
                                                        f5 = f2;
                                                        float f12 = max;
                                                        i6 = max;
                                                        float f13 = (f11 * f12) + i41;
                                                        float f14 = i38;
                                                        i7 = i38;
                                                        float c7 = fb9.c(i45 + 12) - 0.5f;
                                                        float f15 = (c7 * f12) + f14;
                                                        f6 = f3;
                                                        float g = cq1.g(c6, 0.25f, 0.25f, width - f13, f13);
                                                        f4 = height;
                                                        fb9Var2.I0.j(f13, f15, g, Math.min(f15, f4) - (((fb9.c(i45 + 14) * 9.0f) + 3.0f) * f10), z00.x(c7, 4.0f, f10, width), z00.x(f11, 4.0f, f10, f4), ttb.z(f8, 0.3f, 0.8f, (fb9.c(i45 + 15) * 0.2f) + 0.45f), ((c5 + (0.42f * f8)) * 760.0f) / 1000.0f);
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
                                        fb9Var2.S0 = createBitmap;
                                        fb9Var2.T0 = i39;
                                        fb9Var2.V0 = jy1Var;
                                        fb9Var2.U0 = SystemClock.uptimeMillis();
                                        fb9Var2.invalidate();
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
                    chatActivityEnterView.B1();
                    return;
                }
                return;
            case 19:
                int i46 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, false);
                    chatActivityEnterView.V0.r(false);
                    vy1 vy1Var7 = chatActivityEnterView.F0;
                    if (vy1Var7 != null) {
                        vy1Var7.requestFocus();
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
                    vy1 vy1Var8 = chatActivityEnterView.F0;
                    if (vy1Var8 != null) {
                        vy1Var8.requestFocus();
                    }
                    chatActivityEnterView.o1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.a2(false, false, false, true);
                    return;
                }
                return;
            case 20:
                int i47 = ChatActivityEnterView.Y7;
                zz1 zz1Var3 = chatActivityEnterView.O3;
                if (zz1Var3 != null && !zz1Var3.f()) {
                    zz1 zz1Var4 = chatActivityEnterView.O3;
                    d02 d02Var = chatActivityEnterView.G0;
                    zz1Var4.a1(d02Var, ((tra) d02Var.c).getText(), true);
                    return;
                }
                return;
            case 21:
                a(view);
                return;
            default:
                int i48 = ChatActivityEnterView.Y7;
                chatActivityEnterView.w0();
                return;
        }
    }
}
