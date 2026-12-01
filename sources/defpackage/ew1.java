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
public final class ew1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public ew1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.X7;
        SharedPreferences.Editor edit = fg7.s1(chatActivityEnterView.R).Y3.edit();
        boolean z = true;
        if (ak0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (fg7.s1(chatActivityEnterView.R).l4.L0.f && fg7.s1(chatActivityEnterView.R).l4.K0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = fg7.s1(chatActivityEnterView.R).Y1(bgc.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            gl.S3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().t8 == null || !ak0.e(chatActivityEnterView.getParentFragment().t8.birthday)) {
            z = false;
        }
        hd hdVar = new hd(3, null, chatActivityEnterView.getContext());
        hdVar.q(200L);
        hdVar.setOnCancelListener(new st0(chatActivityEnterView, zn0.l(chatActivityEnterView.R, null, new lw1(chatActivityEnterView, hdVar, i2, z)), (byte) 3));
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
        bz1 bz1Var;
        iy1 iy1Var;
        String str;
        mz1 mz1Var;
        na9 na9Var;
        u69 u69Var;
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
        rsc rscVar;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i8 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i9 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    io3 io3Var = chatActivityEnterView.j1;
                    if (io3Var != null && io3Var.s()) {
                        io3 io3Var2 = chatActivityEnterView.j1;
                        if (io3Var2.p0 && io3Var2.s()) {
                            io3Var2.v();
                        }
                    } else {
                        io3 io3Var3 = chatActivityEnterView.j1;
                        if (io3Var3 != null && io3Var3.r()) {
                            iy1 iy1Var2 = chatActivityEnterView.F0;
                            if (iy1Var2 != null) {
                                iy1Var2.setText("");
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
                gb gbVar = chatActivityEnterView.V;
                if ((gbVar == null || !gbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.O0();
                    return;
                }
                return;
            case 2:
                int i11 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                ov1 ov1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.T7 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.U0()) {
                    chatActivityEnterView2.s0 = new bw1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.T7) {
                        chatActivityEnterView2.O0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.O0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.j() > gl.M(20.0f)) {
                    int B0 = chatActivityEnterView2.O3.B0();
                    int j = chatActivityEnterView2.O3.j();
                    if (j <= gl.M(20.0f)) {
                        B0 += j;
                    }
                    if (chatActivityEnterView2.X0) {
                        B0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (B0 < gl.M(200.0f)) {
                        chatActivityEnterView2.v0 = new bw1(chatActivityEnterView2, (byte) 17);
                        chatActivityEnterView2.V();
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.x() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    xx1 xx1Var = chatActivityEnterView2.r0;
                    if (xx1Var != null) {
                        xx1Var.e = false;
                        xx1Var.l(new tua[0]);
                        return;
                    }
                    fg7 s1 = fg7.s1(chatActivityEnterView2.R);
                    if (chatActivityEnterView2.T7) {
                        peer = chatActivityEnterView2.O3.k();
                    } else {
                        fg7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                        TLRPC.ChatFull N0 = fg7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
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
                    boolean V = ae2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                    if (chatActivityEnterView2.T7) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        ov1Var.getParentLayout().getOverlayContainerView();
                    }
                    xx1 xx1Var2 = new xx1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer4, chatActivityEnterView2.O3.x(), new he(chatActivityEnterView2, peer2, s1, (byte) 19), chatActivityEnterView2.K4);
                    chatActivityEnterView2.r0 = xx1Var2;
                    xx1Var2.e = true;
                    xx1Var2.c = (short) 220;
                    xx1Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.r0.setClippingEnabled(true);
                    chatActivityEnterView2.r0.setFocusable(true);
                    chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.r0.setInputMethodMode(2);
                    chatActivityEnterView2.r0.setSoftInputMode(0);
                    chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.r0.b = false;
                    int i12 = -gl.M(4.0f);
                    int[] iArr = new int[2];
                    if (gl.P1() && ov1Var != null) {
                        ov1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i12;
                    } else {
                        i = i12;
                    }
                    int B02 = chatActivityEnterView2.O3.B0();
                    int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                    int j2 = chatActivityEnterView2.O3.j();
                    if (j2 <= gl.M(20.0f)) {
                        B02 += j2;
                    }
                    if (chatActivityEnterView2.X0) {
                        B02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i13 = (i12 << 1) + B02;
                    if (ov1Var != null && ov1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = gl.m;
                    }
                    if (measuredHeight < (i13 - i2) - chatActivityEnterView2.r0.p.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i12) - gl.M(2.0f);
                    } else {
                        if (ov1Var != null && ov1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = gl.m;
                        }
                        chatActivityEnterView2.r0.o.getLayoutParams().height = ((B02 - i3) - gl.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final xx1 xx1Var3 = chatActivityEnterView2.r0;
                    View view2 = xx1Var3.u;
                    tb9 tb9Var = xx1Var3.v;
                    TLRPC.Peer peer5 = xx1Var3.r;
                    rca rcaVar = xx1Var3.o;
                    g56 g56Var = xx1Var3.t;
                    ArrayList arrayList = xx1Var3.z;
                    int size = arrayList.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = arrayList.get(i14);
                        i14++;
                        ((tua) obj).d();
                    }
                    arrayList.clear();
                    g56Var.setPivotX(gl.M(8.0f));
                    g56Var.setPivotY(g56Var.getMeasuredHeight() - gl.M(8.0f));
                    rcaVar.setPivotX(0.0f);
                    rcaVar.setPivotY(0.0f);
                    ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = xx1Var3.s.peers;
                    if (peer5 != null) {
                        int M = gl.M(54.0f);
                        c = 3;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        c2 = 2;
                        int i15 = 0;
                        while (i15 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i15).peer;
                            View view3 = view2;
                            tb9 tb9Var2 = tb9Var;
                            long j3 = peer6.channel_id;
                            if (j3 == 0 || j3 != peer5.channel_id) {
                                long j4 = peer6.user_id;
                                if (j4 == 0 || j4 != peer5.user_id) {
                                    long j5 = peer6.chat_id;
                                    if (j5 == 0 || j5 != peer5.chat_id) {
                                        i15++;
                                        view2 = view3;
                                        tb9Var = tb9Var2;
                                    }
                                }
                            }
                            if (i15 != arrayList2.size() - 1 && tb9Var2.getMeasuredHeight() < size2) {
                                i5 = tb9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            xx1Var3.w.g1(i15, (size2 - ((arrayList2.size() - 2) * M)) + gl.M(7.0f) + i5);
                            if (tb9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 3;
                        c2 = 2;
                    }
                    g56Var.setScaleX(0.25f);
                    g56Var.setScaleY(0.25f);
                    rcaVar.setAlpha(0.25f);
                    tua tuaVar = new tua(g56Var, tua.q);
                    tuaVar.m = pp1.j(1.0f, 750.0f, 1.0f);
                    tuaVar.b(new zt3() {
                        @Override
                        public final void a(tua tuaVar2, float f9, float f10) {
                            byte b3 = r2;
                            xx1 xx1Var4 = xx1Var3;
                            switch (b3) {
                                case 0:
                                    xx1Var4.o.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    xx1Var4.o.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    tua tuaVar2 = new tua(g56Var, tua.r);
                    tuaVar2.m = pp1.j(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    tuaVar2.b(new zt3() {
                        @Override
                        public final void a(tua tuaVar22, float f9, float f10) {
                            byte b32 = b3;
                            xx1 xx1Var4 = xx1Var3;
                            switch (b32) {
                                case 0:
                                    xx1Var4.o.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    xx1Var4.o.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    xt3 xt3Var = tua.v;
                    tua tuaVar3 = new tua(g56Var, xt3Var);
                    tuaVar3.m = pp1.j(1.0f, 750.0f, 1.0f);
                    tua tuaVar4 = new tua(rcaVar, xt3Var);
                    tuaVar4.m = pp1.j(1.0f, 750.0f, 1.0f);
                    tua[] tuaVarArr = new tua[4];
                    tuaVarArr[0] = tuaVar;
                    tuaVarArr[1] = tuaVar2;
                    tuaVarArr[c2] = tuaVar3;
                    tuaVarArr[c] = tuaVar4;
                    for (tua tuaVar5 : Arrays.asList(tuaVarArr)) {
                        arrayList.add(tuaVar5);
                        tuaVar5.a(new j21(xx1Var3, tuaVar5, (byte) 6));
                        tuaVar5.h();
                    }
                    xx1 xx1Var4 = chatActivityEnterView2.r0;
                    chatActivityEnterView2.t0 = i;
                    chatActivityEnterView2.u0 = i4;
                    xx1Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.q0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                int i16 = ChatActivityEnterView.X7;
                ov1 ov1Var2 = chatActivityEnterView.E3;
                ix1 ix1Var = chatActivityEnterView.R0;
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
                        ofFloat.addUpdateListener(new en1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.b7.addListener(new t7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(q53.i);
                        chatActivityEnterView.b7.start();
                        return;
                    }
                    return;
                }
                gb gbVar2 = chatActivityEnterView.V;
                if (gbVar2 == null || !gbVar2.f) {
                    if (ix1Var.x) {
                        ix5 ix5Var = chatActivityEnterView.x7;
                        if (ix5Var != null) {
                            ix5Var.v();
                            chatActivityEnterView.x7 = null;
                            return;
                        }
                        iy1 iy1Var3 = chatActivityEnterView.F0;
                        if (iy1Var3 != null && ov1Var2 != null) {
                            iy1Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.b2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            ix5 ix5Var2 = new ix5(frameLayout, chatActivityEnterView.K4, ix1Var, false, false, true);
                            ix5Var2.i0 = gl.M(280.0f);
                            ov1.D6(new f67(ix5Var2, chatActivityEnterView.F0), ov1Var2.h, true, true, true, true);
                            ix5Var2.f0 = true;
                            ix5Var2.p = new xj1(chatActivityEnterView, ix5Var2, (byte) 27);
                            chatActivityEnterView.x7 = ix5Var2;
                            ix5Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.B0) {
                        chatActivityEnterView.j2();
                        return;
                    } else if (chatActivityEnterView.U0() && chatActivityEnterView.U2 == 0) {
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
                            bz1 bz1Var2 = chatActivityEnterView.V0;
                            if (bz1Var2 != null) {
                                bz1Var2.r(false);
                            }
                            iy1 iy1Var4 = chatActivityEnterView.F0;
                            if (iy1Var4 != null) {
                                iy1Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.o4) {
                            chatActivityEnterView.a2(false, true, false, true);
                            chatActivityEnterView.a4 = true;
                            gl.e3(new uw1(chatActivityEnterView, (byte) 4), 200L);
                            return;
                        }
                        chatActivityEnterView.p1();
                        return;
                    } else {
                        chatActivityEnterView.i2(1, 0, true, true);
                        bz1 bz1Var3 = chatActivityEnterView.V0;
                        iy1 iy1Var5 = chatActivityEnterView.F0;
                        if (iy1Var5 != null && iy1Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ov1Var2 != null) {
                            lj5 lj5Var = ov1Var2.N1;
                            if (lj5Var != null) {
                                if (lj5Var.W) {
                                    lj5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            ov1Var2.N1 = null;
                            if (z3) {
                                z2 = true;
                                bz1Var3.B(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        bz1Var3.B(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                int i17 = ChatActivityEnterView.X7;
                gb gbVar3 = chatActivityEnterView.V;
                if ((gbVar3 == null || !gbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.R1();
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
                mz1 mz1Var2 = chatActivityEnterView.O3;
                if (mz1Var2 != null) {
                    mz1Var2.f0();
                    return;
                }
                return;
            case 8:
                int i21 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            gl.B3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.c0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    hz1 C = chatActivityEnterView.C();
                    chatActivityEnterView.R2 = C;
                    d51 d = d51.d(chatActivityEnterView.R);
                    String str2 = chatActivityEnterView.Q2.link;
                    String str3 = C.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                    uw1 uw1Var = new uw1(chatActivityEnterView, (byte) 5);
                    TL_account.TL_businessChatLink c3 = d.c(str2);
                    if (c3 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList3;
                        tL_inputBusinessChatLink.title = c3.title;
                        d.b(c3, tL_inputBusinessChatLink, uw1Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                int i22 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (iy1Var = chatActivityEnterView.F0) == null || !iy1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Z1(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.z();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (bz1Var = chatActivityEnterView.V0) != null) {
                                bz1Var.O(false);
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
                int i23 = ChatActivityEnterView.X7;
                pp0 pp0Var = chatActivityEnterView.m0;
                boolean z5 = pp0Var.w;
                pp0Var.setOpened(!z5);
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
                        gl.e3(new uw1(chatActivityEnterView, (byte) 19), 275L);
                        chatActivityEnterView.N0(false);
                        return;
                    }
                    return;
                }
                fy1 fy1Var = chatActivityEnterView.n0;
                if (!z5) {
                    if (fy1Var == null) {
                        fy1 fy1Var2 = new fy1(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.n0 = fy1Var2;
                        eu euVar = fy1Var2.c;
                        chatActivityEnterView.getContext();
                        euVar.setLayoutManager(new b86());
                        eu euVar2 = chatActivityEnterView.n0.c;
                        ?? bc9Var = new bc9();
                        bc9Var.c = new ArrayList();
                        bc9Var.d = new ArrayList();
                        bc9Var.e = new ArrayList();
                        chatActivityEnterView.o0 = bc9Var;
                        euVar2.setAdapter(bc9Var);
                        chatActivityEnterView.n0.c.setOnItemClickListener(new hy1(chatActivityEnterView));
                        chatActivityEnterView.n0.c.setOnItemLongClickListener(new vx1(chatActivityEnterView));
                        chatActivityEnterView.n0.setClipToPadding(false);
                        chatActivityEnterView.b2.addView(chatActivityEnterView.n0, uxe.e(-1, -1, 80));
                        chatActivityEnterView.n0.setVisibility(8);
                        gl6 gl6Var = chatActivityEnterView.A7;
                        if (gl6Var != null) {
                            chatActivityEnterView.o0.E(gl6Var);
                        }
                        chatActivityEnterView.u2();
                    }
                    fy1 fy1Var3 = chatActivityEnterView.n0;
                    if (fy1Var3.getVisibility() != 0) {
                        fy1Var3.setVisibility(0);
                        fy1Var3.c.z0(0);
                        fy1Var3.n = true;
                        fy1Var3.f = false;
                        return;
                    } else if (fy1Var3.f) {
                        fy1Var3.f = false;
                        fy1Var3.a();
                        fy1Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (fy1Var != null) {
                    fy1Var.c();
                    return;
                } else {
                    return;
                }
            case 11:
                int i24 = ChatActivityEnterView.X7;
                iy1 iy1Var6 = chatActivityEnterView.F0;
                if (iy1Var6 == null) {
                    str = "";
                } else {
                    str = iy1Var6.getText().toString();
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
                aa7 aa7Var = chatActivityEnterView.M0;
                if (aa7Var == null || aa7Var.u0) {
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
                cy1 cy1Var = chatActivityEnterView.O0;
                if (cy1Var != null && cy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                ij.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new tx1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                return;
            case 15:
                int i28 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                cy1 cy1Var2 = chatActivityEnterView3.O0;
                if (cy1Var2 != null && cy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.F1(true, 2147483646, 0, 0L, true);
                return;
            case 16:
                int i29 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                cy1 cy1Var3 = chatActivityEnterView4.O0;
                if (cy1Var3 != null && cy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.F1(false, 0, 0, 0L, true);
                return;
            case 17:
                int i30 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.V7 == 3 && (mz1Var = chatActivityEnterView.O3) != null) {
                    mz1Var.e1();
                    return;
                }
                return;
            case 18:
                int i31 = ChatActivityEnterView.X7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (chatActivityEnterView.J1 && !chatActivityEnterView.T1 && (na9Var = chatActivityEnterView.i1) != null && chatActivityEnterView.Q3 != null && na9Var.getVisibility() == 0 && chatActivityEnterView.i1.getWidth() > 0 && (u69Var = chatActivityEnterView.h1) != null) {
                        if (chatActivityEnterView.i1.S0 == null) {
                            u69Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.i1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                            chatActivityEnterView.A5 = null;
                            float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - gl.M(3.0f);
                            chatActivityEnterView.B7 = SystemClock.uptimeMillis() + 380;
                            kx1 kx1Var = chatActivityEnterView.g2;
                            if (kx1Var != null) {
                                kx1Var.invalidate();
                            }
                            gl.e3(new xj1(chatActivityEnterView, tL_document, (byte) 25), 100L);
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
                            chatActivityEnterView.F5.setInterpolator(q53.g);
                            chatActivityEnterView.F5.addUpdateListener(new fw1(chatActivityEnterView, (byte) 0));
                            chatActivityEnterView.F5.start();
                            zsc zscVar = chatActivityEnterView.r1;
                            if (zscVar != null && (rscVar = zscVar.L) != null && rscVar.R) {
                                rscVar.R = false;
                                rscVar.f0 = -1;
                                rscVar.invalidate();
                            }
                            na9 na9Var2 = chatActivityEnterView.i1;
                            wx1 wx1Var = new wx1(chatActivityEnterView);
                            RectF rectF = na9Var2.f0;
                            l0b l0bVar = na9Var2.I0;
                            if (na9Var2.S0 == null && !na9Var2.W0) {
                                int width2 = na9Var2.getWidth();
                                int height2 = na9Var2.getHeight();
                                if (na9Var2.d0 && width2 > 0 && height2 > 0) {
                                    na9Var2.setPlaying(false);
                                    na9Var2.p0 = false;
                                    na9Var2.W = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f9 = width2;
                                        rectF.set(0.0f, 0.0f, f9, height2);
                                        na9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i32 = width2;
                                        int i33 = height2;
                                        na9Var2.Z0 = na9Var2.f();
                                        if (width < f9 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        na9Var2.Y0 = z4;
                                        int max = Math.max(1, Math.round(gl.p * 0.75f));
                                        int i34 = 0;
                                        for (int i35 = 0; i35 < i33; i35 += max) {
                                            for (int i36 = 0; i36 < i32; i36 += max) {
                                                int i37 = iArr4[(i35 * i32) + i36];
                                                if ((i37 >>> 24) > 60) {
                                                    if (na9Var2.e(i37)) {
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
                                        l0bVar.a();
                                        l0bVar.T = 0.0f;
                                        l0bVar.S = 0.0f;
                                        l0bVar.e(na9Var2.Z0);
                                        l0bVar.b = l0b.l(ctb.v0(ctb.Pe, na9Var2.a), na9Var2.Z0);
                                        float f10 = gl.p;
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
                                                    float c4 = na9.c(i45 + 3);
                                                    if (na9Var2.e(i42)) {
                                                        f7 = f2;
                                                    } else {
                                                        f7 = f3;
                                                    }
                                                    if (c4 <= f7) {
                                                        if (na9Var2.Y0) {
                                                            f8 = i41 / f9;
                                                        } else {
                                                            f8 = 1.0f - (i41 / f9);
                                                        }
                                                        float c5 = na9.c(i45 + 13) * 0.04f;
                                                        float c6 = na9.c(i45 + 11);
                                                        float f11 = c6 - 0.5f;
                                                        f5 = f2;
                                                        float f12 = max;
                                                        i6 = max;
                                                        float f13 = (f11 * f12) + i41;
                                                        float f14 = i38;
                                                        i7 = i38;
                                                        float c7 = na9.c(i45 + 12) - 0.5f;
                                                        float f15 = (c7 * f12) + f14;
                                                        f6 = f3;
                                                        float g = pp1.g(c6, 0.25f, 0.25f, width - f13, f13);
                                                        f4 = height;
                                                        na9Var2.I0.j(f13, f15, g, Math.min(f15, f4) - (((na9.c(i45 + 14) * 9.0f) + 3.0f) * f10), m00.x(c7, 4.0f, f10, width), m00.x(f11, 4.0f, f10, f4), nsb.A(f8, 0.3f, 0.8f, (na9.c(i45 + 15) * 0.2f) + 0.45f), ((c5 + (0.42f * f8)) * 760.0f) / 1000.0f);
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
                                        na9Var2.S0 = createBitmap;
                                        na9Var2.T0 = i39;
                                        na9Var2.V0 = wx1Var;
                                        na9Var2.U0 = SystemClock.uptimeMillis();
                                        na9Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        wx1Var.a();
                                        return;
                                    }
                                }
                                wx1Var.a();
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
                    iy1 iy1Var7 = chatActivityEnterView.F0;
                    if (iy1Var7 != null) {
                        iy1Var7.requestFocus();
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
                    iy1 iy1Var8 = chatActivityEnterView.F0;
                    if (iy1Var8 != null) {
                        iy1Var8.requestFocus();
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
                mz1 mz1Var3 = chatActivityEnterView.O3;
                if (mz1Var3 != null && !mz1Var3.i()) {
                    mz1 mz1Var4 = chatActivityEnterView.O3;
                    qz1 qz1Var = chatActivityEnterView.G0;
                    mz1Var4.a1(qz1Var, ((dra) qz1Var.c).getText(), true);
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
