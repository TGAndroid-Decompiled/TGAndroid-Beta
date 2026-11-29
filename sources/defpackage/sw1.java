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
public final class sw1 implements View.OnClickListener {
    public final byte a;
    public final ChatActivityEnterView b;

    public sw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.f8;
        SharedPreferences.Editor edit = ye7.t1(chatActivityEnterView.R).Y3.edit();
        boolean z = true;
        if (pk0.d(chatActivityEnterView.E3.s8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (ye7.t1(chatActivityEnterView.R).m4.K0.f && ye7.t1(chatActivityEnterView.R).m4.J0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Z1 = ye7.t1(chatActivityEnterView.R).Z1(aec.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().s8 == null || !chatActivityEnterView.getParentFragment().s8.display_gifts_button) && (Z1 == null || !Z1.display_gifts_button)) {
            hm.R3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().s8 == null || !pk0.e(chatActivityEnterView.getParentFragment().s8.birthday)) {
            z = false;
        }
        ie ieVar = new ie(3, null, chatActivityEnterView.getContext());
        ieVar.q(200L);
        ieVar.setOnCancelListener(new gu0(chatActivityEnterView, oo0.l(chatActivityEnterView.R, null, new xw1(chatActivityEnterView, ieVar, i2, z)), (byte) 3));
    }

    @Override
    public final void onClick(View view) {
        ChatActivityEnterView.RecordCircle recordCircle;
        TLRPC.Peer peer;
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        byte b;
        char c2;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        FrameLayout frameLayout;
        float f;
        mz1 mz1Var;
        ty1 ty1Var;
        String str;
        m89 m89Var;
        t49 t49Var;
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
        oqc oqcVar;
        xz1 xz1Var;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i8 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i9 = ChatActivityEnterView.f8;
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
                            ty1 ty1Var2 = chatActivityEnterView.F0;
                            if (ty1Var2 != null) {
                                ty1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    }
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.u3 = false;
                        chatActivityEnterView.X1 = 0L;
                        chatActivityEnterView.H2(2, true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                int i10 = ChatActivityEnterView.f8;
                hb hbVar = chatActivityEnterView.V;
                if ((hbVar == null || !hbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.V0();
                    return;
                }
                return;
            case 2:
                int i11 = ChatActivityEnterView.f8;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                zv1 zv1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.b8 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.V0()) {
                    chatActivityEnterView2.s0 = new ow1(chatActivityEnterView2, (byte) 15);
                    if (chatActivityEnterView2.b8) {
                        chatActivityEnterView2.O0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.O0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.j() > hm.L(20.0f)) {
                    int z0 = chatActivityEnterView2.O3.z0();
                    int j = chatActivityEnterView2.O3.j();
                    if (j <= hm.L(20.0f)) {
                        z0 += j;
                    }
                    if (chatActivityEnterView2.X0) {
                        z0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (z0 < hm.L(200.0f)) {
                        chatActivityEnterView2.v0 = new ow1(chatActivityEnterView2, (byte) 16);
                        chatActivityEnterView2.U();
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.x() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    jy1 jy1Var = chatActivityEnterView2.r0;
                    if (jy1Var != null) {
                        jy1Var.e = false;
                        jy1Var.l(new qsa[0]);
                        return;
                    }
                    ye7 t1 = ye7.t1(chatActivityEnterView2.R);
                    if (chatActivityEnterView2.b8) {
                        peer = chatActivityEnterView2.O3.l();
                    } else {
                        ye7.t1(chatActivityEnterView2.R).N0(Long.valueOf(-chatActivityEnterView2.F3));
                        TLRPC.ChatFull O0 = ye7.t1(chatActivityEnterView2.R).O0(-chatActivityEnterView2.F3);
                        if (O0 != null) {
                            peer2 = O0.default_send_as;
                        }
                        TLRPC.Peer peer3 = peer2;
                        peer2 = O0;
                        peer = peer3;
                    }
                    if (peer == null && chatActivityEnterView2.O3.x() != null && !chatActivityEnterView2.O3.x().peers.isEmpty()) {
                        peer = chatActivityEnterView2.O3.x().peers.get(0).peer;
                    }
                    TLRPC.Peer peer4 = peer;
                    boolean V = de2.V(t1.N0(Long.valueOf(-chatActivityEnterView2.F3)));
                    if (chatActivityEnterView2.b8) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        zv1Var.getParentLayout().getOverlayContainerView();
                    }
                    jy1 jy1Var2 = new jy1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, t1, V, peer4, chatActivityEnterView2.O3.x(), new jf(chatActivityEnterView2, peer2, t1, (byte) 19), chatActivityEnterView2.K4);
                    chatActivityEnterView2.r0 = jy1Var2;
                    jy1Var2.e = true;
                    jy1Var2.c = (short) 220;
                    jy1Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.r0.setClippingEnabled(true);
                    chatActivityEnterView2.r0.setFocusable(true);
                    chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.r0.setInputMethodMode(2);
                    chatActivityEnterView2.r0.setSoftInputMode(0);
                    chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.r0.b = false;
                    int i12 = -hm.L(4.0f);
                    int[] iArr = new int[2];
                    if (hm.O1() && zv1Var != null) {
                        zv1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i12;
                    } else {
                        i = i12;
                    }
                    int z02 = chatActivityEnterView2.O3.z0();
                    int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                    int j2 = chatActivityEnterView2.O3.j();
                    if (j2 <= hm.L(20.0f)) {
                        z02 += j2;
                    }
                    if (chatActivityEnterView2.X0) {
                        z02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i13 = (i12 << 1) + z02;
                    if (zv1Var != null && zv1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = hm.m;
                    }
                    if (measuredHeight < (i13 - i2) - chatActivityEnterView2.r0.p.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i12) - hm.L(2.0f);
                    } else {
                        if (zv1Var != null && zv1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = hm.m;
                        }
                        chatActivityEnterView2.r0.o.getLayoutParams().height = ((z02 - i3) - hm.L(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final jy1 jy1Var3 = chatActivityEnterView2.r0;
                    View view2 = jy1Var3.u;
                    u99 u99Var = jy1Var3.v;
                    TLRPC.Peer peer5 = jy1Var3.r;
                    oaa oaaVar = jy1Var3.o;
                    a46 a46Var = jy1Var3.t;
                    ArrayList arrayList = jy1Var3.z;
                    int size = arrayList.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = arrayList.get(i14);
                        i14++;
                        ((qsa) obj).d();
                    }
                    arrayList.clear();
                    a46Var.setPivotX(hm.L(8.0f));
                    a46Var.setPivotY(a46Var.getMeasuredHeight() - hm.L(8.0f));
                    oaaVar.setPivotX(0.0f);
                    oaaVar.setPivotY(0.0f);
                    ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = jy1Var3.s.peers;
                    if (peer5 != null) {
                        int L = hm.L(54.0f);
                        c2 = 3;
                        int size2 = arrayList2.size() * L;
                        c = 2;
                        b = 1;
                        int i15 = 0;
                        while (i15 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i15).peer;
                            View view3 = view2;
                            u99 u99Var2 = u99Var;
                            long j3 = peer6.channel_id;
                            if (j3 == 0 || j3 != peer5.channel_id) {
                                long j4 = peer6.user_id;
                                if (j4 == 0 || j4 != peer5.user_id) {
                                    long j5 = peer6.chat_id;
                                    if (j5 == 0 || j5 != peer5.chat_id) {
                                        i15++;
                                        view2 = view3;
                                        u99Var = u99Var2;
                                    }
                                }
                            }
                            if (i15 != arrayList2.size() - 1 && u99Var2.getMeasuredHeight() < size2) {
                                i5 = u99Var2.getMeasuredHeight() % L;
                            } else {
                                i5 = 0;
                            }
                            jy1Var3.w.g1(i15, (size2 - ((arrayList2.size() - 2) * L)) + hm.L(7.0f) + i5);
                            if (u99Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        c = 2;
                        b = 1;
                        c2 = 3;
                    }
                    a46Var.setScaleX(0.25f);
                    a46Var.setScaleY(0.25f);
                    oaaVar.setAlpha(0.25f);
                    qsa qsaVar = new qsa(a46Var, qsa.q);
                    qsaVar.m = bq1.j(1.0f, 750.0f, 1.0f);
                    qsaVar.b(new zt3() {
                        @Override
                        public final void a(qsa qsaVar2, float f10, float f11) {
                            byte b3 = r2;
                            jy1 jy1Var4 = jy1Var3;
                            switch (b3) {
                                case 0:
                                    jy1Var4.o.setScaleX(1.0f / f10);
                                    return;
                                default:
                                    jy1Var4.o.setScaleY(1.0f / f10);
                                    return;
                            }
                        }
                    });
                    qsa qsaVar2 = new qsa(a46Var, qsa.r);
                    qsaVar2.m = bq1.j(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    qsaVar2.b(new zt3() {
                        @Override
                        public final void a(qsa qsaVar22, float f10, float f11) {
                            byte b32 = b3;
                            jy1 jy1Var4 = jy1Var3;
                            switch (b32) {
                                case 0:
                                    jy1Var4.o.setScaleX(1.0f / f10);
                                    return;
                                default:
                                    jy1Var4.o.setScaleY(1.0f / f10);
                                    return;
                            }
                        }
                    });
                    xt3 xt3Var = qsa.v;
                    qsa qsaVar3 = new qsa(a46Var, xt3Var);
                    qsaVar3.m = bq1.j(1.0f, 750.0f, 1.0f);
                    qsa qsaVar4 = new qsa(oaaVar, xt3Var);
                    qsaVar4.m = bq1.j(1.0f, 750.0f, 1.0f);
                    qsa[] qsaVarArr = new qsa[4];
                    qsaVarArr[0] = qsaVar;
                    qsaVarArr[1] = qsaVar2;
                    qsaVarArr[c] = qsaVar3;
                    qsaVarArr[c2] = qsaVar4;
                    for (qsa qsaVar5 : Arrays.asList(qsaVarArr)) {
                        arrayList.add(qsaVar5);
                        qsaVar5.a(new x21(jy1Var3, qsaVar5, (byte) 7));
                        qsaVar5.h();
                    }
                    jy1 jy1Var4 = chatActivityEnterView2.r0;
                    chatActivityEnterView2.t0 = i;
                    chatActivityEnterView2.u0 = i4;
                    jy1Var4.showAtLocation(view, 51, i, i4);
                    chatActivityEnterView2.q0.setProgress(1.0f);
                    return;
                }
                return;
            case 3:
                int i16 = ChatActivityEnterView.f8;
                zv1 zv1Var2 = chatActivityEnterView.E3;
                ux1 ux1Var = chatActivityEnterView.R0;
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
                        ofFloat.addUpdateListener(new qn1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.b7.addListener(new t7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(r53.i);
                        chatActivityEnterView.b7.start();
                        return;
                    }
                    return;
                }
                hb hbVar2 = chatActivityEnterView.V;
                if (hbVar2 == null || !hbVar2.f) {
                    if (ux1Var.x) {
                        bw5 bw5Var = chatActivityEnterView.F7;
                        if (bw5Var != null) {
                            bw5Var.u();
                            chatActivityEnterView.F7 = null;
                            return;
                        }
                        ty1 ty1Var3 = chatActivityEnterView.F0;
                        if (ty1Var3 != null && zv1Var2 != null) {
                            ty1Var3.m();
                            FrameLayout frameLayout2 = chatActivityEnterView.b2;
                            if (frameLayout2 != null) {
                                frameLayout = frameLayout2;
                            } else {
                                frameLayout = chatActivityEnterView;
                            }
                            bw5 bw5Var2 = new bw5(frameLayout, chatActivityEnterView.K4, ux1Var, false, false, true);
                            bw5Var2.d0 = hm.L(280.0f);
                            zv1.E6(new y47(bw5Var2, chatActivityEnterView.F0), zv1Var2.h, true, true, true, true);
                            bw5Var2.a0 = true;
                            bw5Var2.p = new vj1(chatActivityEnterView, bw5Var2, (byte) 28);
                            chatActivityEnterView.F7 = bw5Var2;
                            bw5Var2.a0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.B0) {
                        chatActivityEnterView.l2();
                        return;
                    } else if (chatActivityEnterView.V0() && chatActivityEnterView.U2 == 0) {
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.b2(0, true);
                            mz1 mz1Var2 = chatActivityEnterView.V0;
                            if (mz1Var2 != null) {
                                mz1Var2.r(false);
                            }
                            ty1 ty1Var4 = chatActivityEnterView.F0;
                            if (ty1Var4 != null) {
                                ty1Var4.requestFocus();
                            }
                        }
                        if (chatActivityEnterView.o4) {
                            chatActivityEnterView.c2(false, true, false, true);
                            chatActivityEnterView.a4 = true;
                            hm.d3(new ix1(chatActivityEnterView, (byte) 5), 200L);
                            return;
                        }
                        chatActivityEnterView.r1();
                        return;
                    } else {
                        chatActivityEnterView.k2(1, 0, true, true);
                        mz1 mz1Var3 = chatActivityEnterView.V0;
                        ty1 ty1Var5 = chatActivityEnterView.F0;
                        if (ty1Var5 != null && ty1Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (zv1Var2 != null) {
                            ei5 ei5Var = zv1Var2.N1;
                            if (ei5Var != null) {
                                if (ei5Var.W) {
                                    ei5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            zv1Var2.N1 = null;
                            if (z3) {
                                z2 = true;
                                mz1Var3.A(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        mz1Var3.A(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                int i17 = ChatActivityEnterView.f8;
                hb hbVar3 = chatActivityEnterView.V;
                if ((hbVar3 == null || !hbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.S1();
                    return;
                }
                return;
            case 5:
                int i18 = ChatActivityEnterView.f8;
                xz1 xz1Var2 = chatActivityEnterView.O3;
                if (xz1Var2 != null) {
                    xz1Var2.f0();
                    return;
                }
                return;
            case 6:
                int i19 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            hm.A3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.c0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    sz1 C = chatActivityEnterView.C();
                    chatActivityEnterView.R2 = C;
                    r51 d = r51.d(chatActivityEnterView.R);
                    String str2 = chatActivityEnterView.Q2.link;
                    String str3 = C.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                    ix1 ix1Var = new ix1(chatActivityEnterView, (byte) 6);
                    TL_account.TL_businessChatLink c3 = d.c(str2);
                    if (c3 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList3;
                        tL_inputBusinessChatLink.title = c3.title;
                        d.b(c3, tL_inputBusinessChatLink, ix1Var);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                int i20 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (ty1Var = chatActivityEnterView.F0) == null || !ty1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.b2(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.y();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.P(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (mz1Var = chatActivityEnterView.V0) != null) {
                                mz1Var.N(false);
                            }
                        } else if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.V0.N(true);
                        }
                        if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.c2(!chatActivityEnterView.o4, true, false, true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                int i21 = ChatActivityEnterView.f8;
                chatActivityEnterView.o1();
                return;
            case 9:
                int i22 = ChatActivityEnterView.f8;
                eq0 eq0Var = chatActivityEnterView.m0;
                boolean z5 = eq0Var.w;
                eq0Var.setOpened(!z5);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.K0()) {
                    if (!z5) {
                        if (!chatActivityEnterView.X0 && !chatActivityEnterView.Y0) {
                            chatActivityEnterView.u1();
                            return;
                        }
                        hm.d3(new ix1(chatActivityEnterView, (byte) 20), 275L);
                        chatActivityEnterView.N0(false);
                        return;
                    }
                    return;
                }
                ry1 ry1Var = chatActivityEnterView.n0;
                if (!z5) {
                    if (ry1Var == null) {
                        ry1 ry1Var2 = new ry1(chatActivityEnterView, chatActivityEnterView.getContext());
                        chatActivityEnterView.n0 = ry1Var2;
                        fv fvVar = ry1Var2.c;
                        chatActivityEnterView.getContext();
                        fvVar.setLayoutManager(new v66());
                        fv fvVar2 = chatActivityEnterView.n0.c;
                        ?? aa9Var = new aa9();
                        aa9Var.c = new ArrayList();
                        aa9Var.d = new ArrayList();
                        aa9Var.e = new ArrayList();
                        chatActivityEnterView.o0 = aa9Var;
                        fvVar2.setAdapter(aa9Var);
                        chatActivityEnterView.n0.c.setOnItemClickListener(new sy1(chatActivityEnterView));
                        chatActivityEnterView.n0.c.setOnItemLongClickListener(new hy1(chatActivityEnterView));
                        chatActivityEnterView.n0.setClipToPadding(false);
                        chatActivityEnterView.b2.addView(chatActivityEnterView.n0, dve.e(-1, -1, 80));
                        chatActivityEnterView.n0.setVisibility(8);
                        zj6 zj6Var = chatActivityEnterView.I7;
                        if (zj6Var != null) {
                            chatActivityEnterView.o0.E(zj6Var);
                        }
                        chatActivityEnterView.y2();
                    }
                    ry1 ry1Var3 = chatActivityEnterView.n0;
                    if (ry1Var3.getVisibility() != 0) {
                        ry1Var3.setVisibility(0);
                        ry1Var3.c.x0(0);
                        ry1Var3.n = true;
                        ry1Var3.f = false;
                        return;
                    } else if (ry1Var3.f) {
                        ry1Var3.f = false;
                        ry1Var3.a();
                        ry1Var3.d(false);
                        return;
                    } else {
                        return;
                    }
                } else if (ry1Var != null) {
                    ry1Var.c();
                    return;
                } else {
                    return;
                }
            case 10:
                int i23 = ChatActivityEnterView.f8;
                chatActivityEnterView.s1();
                return;
            case 11:
                int i24 = ChatActivityEnterView.f8;
                chatActivityEnterView.s1();
                return;
            case 12:
                int i25 = ChatActivityEnterView.f8;
                ty1 ty1Var6 = chatActivityEnterView.F0;
                if (ty1Var6 == null) {
                    str = "";
                } else {
                    str = ty1Var6.getText().toString();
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
                int i26 = ChatActivityEnterView.f8;
                oy1 oy1Var = chatActivityEnterView.O0;
                if (oy1Var != null && oy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                jk.J(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new fy1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                return;
            case 14:
                int i27 = ChatActivityEnterView.f8;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                oy1 oy1Var2 = chatActivityEnterView3.O0;
                if (oy1Var2 != null && oy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.H1(true, 2147483646, 0, 0L, true);
                return;
            case 15:
                int i28 = ChatActivityEnterView.f8;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                oy1 oy1Var3 = chatActivityEnterView4.O0;
                if (oy1Var3 != null && oy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.H1(false, 0, 0, 0L, true);
                return;
            case 16:
                int i29 = ChatActivityEnterView.f8;
                r87 r87Var = chatActivityEnterView.M0;
                if (r87Var == null || r87Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.G1();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                int i30 = ChatActivityEnterView.f8;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (chatActivityEnterView.J1 && !chatActivityEnterView.T1 && (m89Var = chatActivityEnterView.i1) != null && chatActivityEnterView.Q3 != null && m89Var.getVisibility() == 0 && chatActivityEnterView.i1.getWidth() > 0 && (t49Var = chatActivityEnterView.h1) != null) {
                        if (chatActivityEnterView.i1.S0 == null) {
                            t49Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.i1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                            chatActivityEnterView.A5 = null;
                            float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - hm.L(3.0f);
                            chatActivityEnterView.J7 = SystemClock.uptimeMillis() + 380;
                            wx1 wx1Var = chatActivityEnterView.g2;
                            if (wx1Var != null) {
                                wx1Var.invalidate();
                            }
                            hm.d3(new vj1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                            chatActivityEnterView.F5.setInterpolator(r53.g);
                            chatActivityEnterView.F5.addUpdateListener(new tw1(chatActivityEnterView, (byte) 0));
                            chatActivityEnterView.F5.start();
                            wqc wqcVar = chatActivityEnterView.r1;
                            if (wqcVar != null && (oqcVar = wqcVar.L) != null && oqcVar.R) {
                                oqcVar.R = false;
                                oqcVar.f0 = -1;
                                oqcVar.invalidate();
                            }
                            m89 m89Var2 = chatActivityEnterView.i1;
                            iy1 iy1Var = new iy1(chatActivityEnterView);
                            RectF rectF = m89Var2.f0;
                            hya hyaVar = m89Var2.I0;
                            if (m89Var2.S0 == null && !m89Var2.W0) {
                                int width2 = m89Var2.getWidth();
                                int height2 = m89Var2.getHeight();
                                if (m89Var2.d0 && width2 > 0 && height2 > 0) {
                                    m89Var2.setPlaying(false);
                                    m89Var2.p0 = false;
                                    m89Var2.W = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f10 = width2;
                                        rectF.set(0.0f, 0.0f, f10, height2);
                                        m89Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i31 = width2;
                                        int i32 = height2;
                                        m89Var2.Z0 = m89Var2.f();
                                        if (width < f10 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        m89Var2.Y0 = z4;
                                        int max = Math.max(1, Math.round(hm.p * 0.75f));
                                        int i33 = 0;
                                        for (int i34 = 0; i34 < i32; i34 += max) {
                                            for (int i35 = 0; i35 < i31; i35 += max) {
                                                int i36 = iArr4[(i34 * i31) + i35];
                                                if ((i36 >>> 24) > 60) {
                                                    if (m89Var2.e(i36)) {
                                                        i33++;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                        }
                                        if (i33 > 1100) {
                                            f2 = 1100.0f / i33;
                                        } else {
                                            f2 = 1.0f;
                                        }
                                        if (i8 > 0) {
                                            f3 = Math.min(1.0f, 360.0f / i8);
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        hyaVar.a();
                                        hyaVar.T = 0.0f;
                                        hyaVar.S = 0.0f;
                                        hyaVar.e(m89Var2.Z0);
                                        hyaVar.b = hya.l(brb.v0(brb.Pe, m89Var2.a), m89Var2.Z0);
                                        float f11 = hm.p;
                                        int i37 = 0;
                                        int i38 = 0;
                                        int i39 = 0;
                                        while (i37 < i32) {
                                            int i40 = 0;
                                            while (i40 < i31) {
                                                int i41 = iArr4[(i37 * i31) + i40];
                                                int i42 = i31;
                                                int i43 = i32;
                                                if ((i41 >>> 24) > 60) {
                                                    i39++;
                                                    int i44 = i39 * 7;
                                                    float c4 = m89.c(i44 + 3);
                                                    if (m89Var2.e(i41)) {
                                                        f8 = f2;
                                                    } else {
                                                        f8 = f3;
                                                    }
                                                    if (c4 <= f8) {
                                                        if (m89Var2.Y0) {
                                                            f9 = i40 / f10;
                                                        } else {
                                                            f9 = 1.0f - (i40 / f10);
                                                        }
                                                        float c5 = m89.c(i44 + 13) * 0.04f;
                                                        float c6 = m89.c(i44 + 11);
                                                        float f12 = c6 - 0.5f;
                                                        f5 = f2;
                                                        float f13 = max;
                                                        float f14 = (f12 * f13) + i40;
                                                        i7 = max;
                                                        float f15 = i37;
                                                        i6 = i37;
                                                        float c7 = m89.c(i44 + 12) - 0.5f;
                                                        float f16 = (c7 * f13) + f15;
                                                        f6 = f3;
                                                        f7 = f10;
                                                        float g = bq1.g(c6, 0.25f, 0.25f, width - f14, f14);
                                                        f4 = height;
                                                        m89Var2.I0.j(f14, f16, g, Math.min(f16, f4) - (((m89.c(i44 + 14) * 9.0f) + 3.0f) * f11), b10.x(c7, 4.0f, f11, width), b10.x(f12, 4.0f, f11, f4), yqb.z(f9, 0.3f, 0.8f, (m89.c(i44 + 15) * 0.2f) + 0.45f), ((c5 + (0.42f * f9)) * 760.0f) / 1000.0f);
                                                        i38++;
                                                        i40 += i7;
                                                        height = f4;
                                                        f3 = f6;
                                                        i31 = i42;
                                                        i32 = i43;
                                                        f2 = f5;
                                                        max = i7;
                                                        i37 = i6;
                                                        f10 = f7;
                                                    }
                                                }
                                                f4 = height;
                                                i6 = i37;
                                                f5 = f2;
                                                i7 = max;
                                                f6 = f3;
                                                f7 = f10;
                                                i40 += i7;
                                                height = f4;
                                                f3 = f6;
                                                i31 = i42;
                                                i32 = i43;
                                                f2 = f5;
                                                max = i7;
                                                i37 = i6;
                                                f10 = f7;
                                            }
                                            i37 += max;
                                            i32 = i32;
                                        }
                                        m89Var2.S0 = createBitmap;
                                        m89Var2.T0 = i38;
                                        m89Var2.V0 = iy1Var;
                                        m89Var2.U0 = SystemClock.uptimeMillis();
                                        m89Var2.invalidate();
                                        return;
                                    } catch (Throwable unused5) {
                                        iy1Var.a();
                                        return;
                                    }
                                }
                                iy1Var.a();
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
            case 18:
                int i45 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.b2(0, false);
                    chatActivityEnterView.V0.r(false);
                    ty1 ty1Var7 = chatActivityEnterView.F0;
                    if (ty1Var7 != null) {
                        ty1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.c3 != null) {
                    if (chatActivityEnterView.V0() && chatActivityEnterView.U2 == 1) {
                        if (chatActivityEnterView.V0() && chatActivityEnterView.U2 == 1) {
                            chatActivityEnterView.k2(0, 1, true, false);
                        }
                    } else {
                        chatActivityEnterView.k2(1, 1, true, true);
                    }
                } else if (chatActivityEnterView.e3) {
                    chatActivityEnterView.setFieldText("/");
                    ty1 ty1Var8 = chatActivityEnterView.F0;
                    if (ty1Var8 != null) {
                        ty1Var8.requestFocus();
                    }
                    chatActivityEnterView.q1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.c2(false, false, false, true);
                    return;
                }
                return;
            case 19:
                int i46 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.d8 == 3 && (xz1Var = chatActivityEnterView.O3) != null) {
                    xz1Var.e1();
                    return;
                }
                return;
            case 20:
                a(view);
                return;
            case 21:
                int i47 = ChatActivityEnterView.f8;
                chatActivityEnterView.w0();
                return;
            default:
                int i48 = ChatActivityEnterView.f8;
                xz1 xz1Var3 = chatActivityEnterView.O3;
                if (xz1Var3 != null && !xz1Var3.g()) {
                    xz1 xz1Var4 = chatActivityEnterView.O3;
                    b02 b02Var = chatActivityEnterView.G0;
                    xz1Var4.a1(b02Var, ((yoa) b02Var.c).getText(), true);
                    return;
                }
                return;
        }
    }
}
