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
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.V7;
        SharedPreferences.Editor edit = pk7.u1(chatActivityEnterView.R).a4.edit();
        if (yk0.d(chatActivityEnterView.E3.v8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (pk7.u1(chatActivityEnterView.R).n4.R0.f && pk7.u1(chatActivityEnterView.R).n4.Q0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull a2 = pk7.u1(chatActivityEnterView.R).a2(znc.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().v8 == null || !chatActivityEnterView.getParentFragment().v8.display_gifts_button) && (a2 == null || !a2.display_gifts_button)) {
            bm.V3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        if (chatActivityEnterView.getParentFragment().v8 != null && yk0.e(chatActivityEnterView.getParentFragment().v8.birthday)) {
            z = true;
        } else {
            z = false;
        }
        de deVar = new de(3, null, chatActivityEnterView.getContext());
        deVar.r(200L);
        deVar.setOnCancelListener(new lu0(chatActivityEnterView, vo0.l(chatActivityEnterView.R, null, new xw1(chatActivityEnterView, deVar, i2, z, (byte) 0)), (byte) 3));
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
        mz1 mz1Var;
        ty1 ty1Var;
        String str;
        xz1 xz1Var;
        vg9 vg9Var;
        fd9 fd9Var;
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
        h1d h1dVar;
        byte b2 = this.a;
        TLRPC.Peer peer2 = null;
        int i8 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i9 = ChatActivityEnterView.V7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    cq3 cq3Var = chatActivityEnterView.j1;
                    if (cq3Var != null && cq3Var.s()) {
                        cq3 cq3Var2 = chatActivityEnterView.j1;
                        if (cq3Var2.p0 && cq3Var2.s()) {
                            cq3Var2.v();
                        }
                    } else {
                        cq3 cq3Var3 = chatActivityEnterView.j1;
                        if (cq3Var3 != null && cq3Var3.r()) {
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
                        chatActivityEnterView.C2(2, true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                int i10 = ChatActivityEnterView.V7;
                kb kbVar = chatActivityEnterView.V;
                if ((kbVar == null || !kbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.I0();
                    return;
                }
                return;
            case 2:
                int i11 = ChatActivityEnterView.V7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                zv1 zv1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.R7 ? chatActivityEnterView2.getTranslationY() != 0.0f : chatActivityEnterView2.U0()) {
                    chatActivityEnterView2.s0 = new ow1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.R7) {
                        chatActivityEnterView2.O0(true, false, true);
                        return;
                    } else {
                        chatActivityEnterView2.O0(true, true, true);
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.g() > bm.M(20.0f)) {
                    int m0 = chatActivityEnterView2.O3.m0();
                    int g = chatActivityEnterView2.O3.g();
                    if (g <= bm.M(20.0f)) {
                        m0 += g;
                    }
                    if (chatActivityEnterView2.X0) {
                        m0 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    if (m0 < bm.M(200.0f)) {
                        chatActivityEnterView2.v0 = new ow1(chatActivityEnterView2, (byte) 17);
                        chatActivityEnterView2.V();
                        return;
                    }
                }
                if (chatActivityEnterView2.O3.v() != null) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    jy1 jy1Var = chatActivityEnterView2.r0;
                    if (jy1Var != null) {
                        jy1Var.e = false;
                        jy1Var.l(new l1b[0]);
                        return;
                    }
                    pk7 u1 = pk7.u1(chatActivityEnterView2.R);
                    if (chatActivityEnterView2.R7) {
                        peer = chatActivityEnterView2.O3.h();
                    } else {
                        pk7.u1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                        TLRPC.ChatFull N0 = pk7.u1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                        if (N0 != null) {
                            peer2 = N0.default_send_as;
                        }
                        TLRPC.Peer peer3 = peer2;
                        peer2 = N0;
                        peer = peer3;
                    }
                    if (peer == null && chatActivityEnterView2.O3.v() != null && !chatActivityEnterView2.O3.v().peers.isEmpty()) {
                        peer = chatActivityEnterView2.O3.v().peers.get(0).peer;
                    }
                    TLRPC.Peer peer4 = peer;
                    boolean V = bf2.V(u1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                    if (chatActivityEnterView2.R7) {
                        ViewGroup viewGroup = (ViewGroup) chatActivityEnterView2.getParent();
                    } else {
                        zv1Var.getParentLayout().getOverlayContainerView();
                    }
                    jy1 jy1Var2 = new jy1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, u1, V, peer4, chatActivityEnterView2.O3.v(), new cf(chatActivityEnterView2, peer2, u1, (byte) 19), chatActivityEnterView2.K4);
                    chatActivityEnterView2.r0 = jy1Var2;
                    jy1Var2.e = true;
                    jy1Var2.c = (short) 220;
                    jy1Var2.setOutsideTouchable(true);
                    chatActivityEnterView2.r0.setClippingEnabled(true);
                    chatActivityEnterView2.r0.setFocusable(true);
                    chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
                    chatActivityEnterView2.r0.setInputMethodMode(2);
                    chatActivityEnterView2.r0.setSoftInputMode(0);
                    chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                    chatActivityEnterView2.r0.b = false;
                    int i12 = -bm.M(4.0f);
                    int[] iArr = new int[2];
                    if (bm.S1() && zv1Var != null) {
                        zv1Var.getFragmentView().getLocationInWindow(iArr);
                        i = iArr[0] + i12;
                    } else {
                        i = i12;
                    }
                    int m02 = chatActivityEnterView2.O3.m0();
                    int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                    int g2 = chatActivityEnterView2.O3.g();
                    if (g2 <= bm.M(20.0f)) {
                        m02 += g2;
                    }
                    if (chatActivityEnterView2.X0) {
                        m02 -= chatActivityEnterView2.getEmojiPadding();
                    }
                    int i13 = (i12 << 1) + m02;
                    if (zv1Var != null && zv1Var.isInBubbleMode()) {
                        i2 = 0;
                    } else {
                        i2 = bm.m;
                    }
                    if (measuredHeight < (i13 - i2) - chatActivityEnterView2.r0.q.getMeasuredHeight()) {
                        chatActivityEnterView2.getLocationInWindow(iArr);
                        i4 = ((iArr[1] - measuredHeight) - i12) - bm.M(2.0f);
                    } else {
                        if (zv1Var != null && zv1Var.isInBubbleMode()) {
                            i3 = 0;
                        } else {
                            i3 = bm.m;
                        }
                        chatActivityEnterView2.r0.p.getLayoutParams().height = ((m02 - i3) - bm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                        i4 = i3;
                    }
                    final jy1 jy1Var3 = chatActivityEnterView2.r0;
                    View view2 = jy1Var3.v;
                    bi9 bi9Var = jy1Var3.w;
                    TLRPC.Peer peer5 = jy1Var3.s;
                    tia tiaVar = jy1Var3.p;
                    bm6 bm6Var = jy1Var3.u;
                    ArrayList arrayList = jy1Var3.A;
                    int size = arrayList.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = arrayList.get(i14);
                        i14++;
                        ((l1b) obj).d();
                    }
                    arrayList.clear();
                    bm6Var.setPivotX(bm.M(8.0f));
                    bm6Var.setPivotY(bm6Var.getMeasuredHeight() - bm.M(8.0f));
                    tiaVar.setPivotX(0.0f);
                    tiaVar.setPivotY(0.0f);
                    ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = jy1Var3.t.peers;
                    if (peer5 != null) {
                        int M = bm.M(54.0f);
                        c = 3;
                        int size2 = arrayList2.size() * M;
                        b = 1;
                        c2 = 2;
                        int i15 = 0;
                        while (i15 < arrayList2.size()) {
                            TLRPC.Peer peer6 = arrayList2.get(i15).peer;
                            View view3 = view2;
                            bi9 bi9Var2 = bi9Var;
                            long j = peer6.channel_id;
                            if (j == 0 || j != peer5.channel_id) {
                                long j2 = peer6.user_id;
                                if (j2 == 0 || j2 != peer5.user_id) {
                                    long j3 = peer6.chat_id;
                                    if (j3 == 0 || j3 != peer5.chat_id) {
                                        i15++;
                                        view2 = view3;
                                        bi9Var = bi9Var2;
                                    }
                                }
                            }
                            if (i15 != arrayList2.size() - 1 && bi9Var2.getMeasuredHeight() < size2) {
                                i5 = bi9Var2.getMeasuredHeight() % M;
                            } else {
                                i5 = 0;
                            }
                            jy1Var3.x.g1(i15, (size2 - ((arrayList2.size() - 2) * M)) + bm.M(7.0f) + i5);
                            if (bi9Var2.computeVerticalScrollOffset() > 0) {
                                view3.animate().cancel();
                                view3.animate().alpha(1.0f).setDuration(150L).start();
                            }
                        }
                    } else {
                        b = 1;
                        c = 3;
                        c2 = 2;
                    }
                    bm6Var.setScaleX(0.25f);
                    bm6Var.setScaleY(0.25f);
                    tiaVar.setAlpha(0.25f);
                    l1b l1bVar = new l1b(bm6Var, l1b.q);
                    l1bVar.m = xr1.n(1.0f, 750.0f, 1.0f);
                    l1bVar.b(new sv3() {
                        @Override
                        public final void a(l1b l1bVar2, float f9, float f10) {
                            byte b3 = r2;
                            jy1 jy1Var4 = jy1Var3;
                            switch (b3) {
                                case 0:
                                    jy1Var4.p.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    jy1Var4.p.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    l1b l1bVar2 = new l1b(bm6Var, l1b.r);
                    l1bVar2.m = xr1.n(1.0f, 750.0f, 1.0f);
                    final byte b3 = b;
                    l1bVar2.b(new sv3() {
                        @Override
                        public final void a(l1b l1bVar22, float f9, float f10) {
                            byte b32 = b3;
                            jy1 jy1Var4 = jy1Var3;
                            switch (b32) {
                                case 0:
                                    jy1Var4.p.setScaleX(1.0f / f9);
                                    return;
                                default:
                                    jy1Var4.p.setScaleY(1.0f / f9);
                                    return;
                            }
                        }
                    });
                    qv3 qv3Var = l1b.v;
                    l1b l1bVar3 = new l1b(bm6Var, qv3Var);
                    l1bVar3.m = xr1.n(1.0f, 750.0f, 1.0f);
                    l1b l1bVar4 = new l1b(tiaVar, qv3Var);
                    l1bVar4.m = xr1.n(1.0f, 750.0f, 1.0f);
                    l1b[] l1bVarArr = new l1b[4];
                    l1bVarArr[0] = l1bVar;
                    l1bVarArr[1] = l1bVar2;
                    l1bVarArr[c2] = l1bVar3;
                    l1bVarArr[c] = l1bVar4;
                    for (l1b l1bVar5 : Arrays.asList(l1bVarArr)) {
                        arrayList.add(l1bVar5);
                        l1bVar5.a(new d31(jy1Var3, l1bVar5, (byte) 6));
                        l1bVar5.h();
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
                int i16 = ChatActivityEnterView.V7;
                zv1 zv1Var2 = chatActivityEnterView.E3;
                ux1 ux1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.s0()) {
                    if (chatActivityEnterView.Y6 == null) {
                        chatActivityEnterView.Z6 = true;
                        if (chatActivityEnterView.B0) {
                            f = 0.5f;
                        } else {
                            f = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.Y6 = ofFloat;
                        ofFloat.addUpdateListener(new un1(chatActivityEnterView, f, (byte) 1));
                        chatActivityEnterView.Y6.addListener(new v7(chatActivityEnterView, f, (byte) 3));
                        chatActivityEnterView.Y6.setDuration(180L);
                        chatActivityEnterView.Y6.setInterpolator(a73.i);
                        chatActivityEnterView.Y6.start();
                        return;
                    }
                    return;
                }
                kb kbVar2 = chatActivityEnterView.V;
                if (kbVar2 == null || !kbVar2.f) {
                    if (ux1Var.x) {
                        g16 g16Var = chatActivityEnterView.v7;
                        if (g16Var != null) {
                            g16Var.v();
                            chatActivityEnterView.v7 = null;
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
                            g16 g16Var2 = new g16(frameLayout, chatActivityEnterView.K4, ux1Var, false, false, true);
                            g16Var2.p0 = bm.M(280.0f);
                            zv1.D6(new ka7(g16Var2, chatActivityEnterView.F0), zv1Var2.h, true, true, true, true);
                            g16Var2.l0 = true;
                            g16Var2.p = new ek1(chatActivityEnterView, g16Var2, (byte) 26);
                            chatActivityEnterView.v7 = g16Var2;
                            g16Var2.c0();
                            return;
                        }
                        return;
                    } else if (chatActivityEnterView.B0) {
                        chatActivityEnterView.j2();
                        return;
                    } else if (chatActivityEnterView.U0() && chatActivityEnterView.U2 == 0) {
                        if (chatActivityEnterView.G2 != 0) {
                            chatActivityEnterView.Z1(0, true);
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
                            chatActivityEnterView.a2(false, true, false, true);
                            chatActivityEnterView.a4 = true;
                            bm.h3(new gx1(chatActivityEnterView, (byte) 4), 200L);
                            return;
                        }
                        chatActivityEnterView.p1();
                        return;
                    } else {
                        chatActivityEnterView.i2(1, 0, true, true);
                        mz1 mz1Var3 = chatActivityEnterView.V0;
                        ty1 ty1Var5 = chatActivityEnterView.F0;
                        if (ty1Var5 != null && ty1Var5.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (zv1Var2 != null) {
                            in5 in5Var = zv1Var2.O1;
                            if (in5Var != null) {
                                if (in5Var.W) {
                                    in5Var.f(true);
                                }
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            zv1Var2.O1 = null;
                            if (z3) {
                                z2 = true;
                                mz1Var3.B(z, z2);
                                return;
                            }
                        }
                        z2 = false;
                        mz1Var3.B(z, z2);
                        return;
                    }
                }
                return;
            case 4:
                int i17 = ChatActivityEnterView.V7;
                kb kbVar3 = chatActivityEnterView.V;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.H1();
                    return;
                }
                return;
            case 5:
                int i18 = ChatActivityEnterView.V7;
                chatActivityEnterView.m1();
                return;
            case 6:
                int i19 = ChatActivityEnterView.V7;
                chatActivityEnterView.q1();
                return;
            case 7:
                int i20 = ChatActivityEnterView.V7;
                xz1 xz1Var2 = chatActivityEnterView.O3;
                if (xz1Var2 != null) {
                    xz1Var2.R();
                    return;
                }
                return;
            case 8:
                int i21 = ChatActivityEnterView.V7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 < 0) {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            bm.E3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.c0.performHapticFeedback(3, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    }
                    sz1 D = chatActivityEnterView.D();
                    chatActivityEnterView.R2 = D;
                    x51 d = x51.d(chatActivityEnterView.R);
                    String str2 = chatActivityEnterView.Q2.link;
                    String str3 = D.a;
                    ArrayList<TLRPC.MessageEntity> arrayList3 = D.b;
                    gx1 gx1Var = new gx1(chatActivityEnterView, (byte) 5);
                    TL_account.TL_businessChatLink c3 = d.c(str2);
                    if (c3 != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = str3;
                        tL_inputBusinessChatLink.entities = arrayList3;
                        tL_inputBusinessChatLink.title = c3.title;
                        d.b(c3, tL_inputBusinessChatLink, gx1Var);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                int i22 = ChatActivityEnterView.V7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (ty1Var = chatActivityEnterView.F0) == null || !ty1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Z1(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.z();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (mz1Var = chatActivityEnterView.V0) != null) {
                                mz1Var.N(false);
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
                int i23 = ChatActivityEnterView.V7;
                lq0 lq0Var = chatActivityEnterView.m0;
                boolean z5 = lq0Var.w;
                lq0Var.setOpened(!z5);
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
                        bm.h3(new gx1(chatActivityEnterView, (byte) 19), 275L);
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
                        cv cvVar = ry1Var2.c;
                        chatActivityEnterView.getContext();
                        cvVar.setLayoutManager(new cc6());
                        cv cvVar2 = chatActivityEnterView.n0.c;
                        ?? gi9Var = new gi9();
                        gi9Var.c = new ArrayList();
                        gi9Var.d = new ArrayList();
                        gi9Var.e = new ArrayList();
                        chatActivityEnterView.o0 = gi9Var;
                        cvVar2.setAdapter(gi9Var);
                        chatActivityEnterView.n0.c.setOnItemClickListener(new sy1(chatActivityEnterView));
                        chatActivityEnterView.n0.c.setOnItemLongClickListener(new hy1(chatActivityEnterView));
                        chatActivityEnterView.n0.setClipToPadding(false);
                        chatActivityEnterView.b2.addView(chatActivityEnterView.n0, o6f.e(-1, -1, 80));
                        chatActivityEnterView.n0.setVisibility(8);
                        kp6 kp6Var = chatActivityEnterView.y7;
                        if (kp6Var != null) {
                            chatActivityEnterView.o0.E(kp6Var);
                        }
                        chatActivityEnterView.t2();
                    }
                    ry1 ry1Var3 = chatActivityEnterView.n0;
                    if (ry1Var3.getVisibility() != 0) {
                        ry1Var3.setVisibility(0);
                        ry1Var3.c.B0(0);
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
            case 11:
                int i24 = ChatActivityEnterView.V7;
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
            case 12:
                int i25 = ChatActivityEnterView.V7;
                fe7 fe7Var = chatActivityEnterView.M0;
                if (fe7Var == null || fe7Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.E1();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                int i26 = ChatActivityEnterView.V7;
                chatActivityEnterView.q1();
                return;
            case 14:
                int i27 = ChatActivityEnterView.V7;
                oy1 oy1Var = chatActivityEnterView.O0;
                if (oy1Var != null && oy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new fy1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                return;
            case 15:
                int i28 = ChatActivityEnterView.V7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                oy1 oy1Var2 = chatActivityEnterView3.O0;
                if (oy1Var2 != null && oy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.F1(true, 2147483646, 0, 0L, true);
                return;
            case 16:
                int i29 = ChatActivityEnterView.V7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                oy1 oy1Var3 = chatActivityEnterView4.O0;
                if (oy1Var3 != null && oy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.F1(false, 0, 0, 0L, true);
                return;
            case 17:
                int i30 = ChatActivityEnterView.V7;
                if (chatActivityEnterView.T7 == 3 && (xz1Var = chatActivityEnterView.O3) != null) {
                    xz1Var.d1();
                    return;
                }
                return;
            case 18:
                int i31 = ChatActivityEnterView.V7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (chatActivityEnterView.J1 && !chatActivityEnterView.T1 && (vg9Var = chatActivityEnterView.i1) != null && chatActivityEnterView.Q3 != null && vg9Var.getVisibility() == 0 && chatActivityEnterView.i1.getWidth() > 0 && (fd9Var = chatActivityEnterView.h1) != null) {
                        if (chatActivityEnterView.i1.S0 == null) {
                            fd9Var.getLocationInWindow(iArr3);
                            chatActivityEnterView.i1.getLocationInWindow(iArr2);
                            float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                            TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                            chatActivityEnterView.A5 = null;
                            float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - bm.M(3.0f);
                            chatActivityEnterView.z7 = SystemClock.uptimeMillis() + 380;
                            wx1 wx1Var = chatActivityEnterView.g2;
                            if (wx1Var != null) {
                                wx1Var.invalidate();
                            }
                            bm.h3(new ek1(chatActivityEnterView, tL_document, (byte) 24), 100L);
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
                            chatActivityEnterView.F5.setInterpolator(a73.g);
                            chatActivityEnterView.F5.addUpdateListener(new sw1(chatActivityEnterView, (byte) 0));
                            chatActivityEnterView.F5.start();
                            q1d q1dVar = chatActivityEnterView.r1;
                            if (q1dVar != null && (h1dVar = q1dVar.O) != null && h1dVar.Q) {
                                h1dVar.Q = false;
                                h1dVar.e0 = -1;
                                h1dVar.invalidate();
                            }
                            vg9 vg9Var2 = chatActivityEnterView.i1;
                            iy1 iy1Var = new iy1(chatActivityEnterView);
                            RectF rectF = vg9Var2.f0;
                            e7b e7bVar = vg9Var2.I0;
                            if (vg9Var2.S0 == null && !vg9Var2.W0) {
                                int width2 = vg9Var2.getWidth();
                                int height2 = vg9Var2.getHeight();
                                if (vg9Var2.d0 && width2 > 0 && height2 > 0) {
                                    vg9Var2.setPlaying(false);
                                    vg9Var2.p0 = false;
                                    vg9Var2.W = false;
                                    try {
                                        Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                        float f9 = width2;
                                        rectF.set(0.0f, 0.0f, f9, height2);
                                        vg9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                        int[] iArr4 = new int[width2 * height2];
                                        createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                        int i32 = width2;
                                        int i33 = height2;
                                        vg9Var2.Z0 = vg9Var2.f();
                                        if (width < f9 / 2.0f) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        vg9Var2.Y0 = z4;
                                        int max = Math.max(1, Math.round(bm.p * 0.75f));
                                        int i34 = 0;
                                        for (int i35 = 0; i35 < i33; i35 += max) {
                                            for (int i36 = 0; i36 < i32; i36 += max) {
                                                int i37 = iArr4[(i35 * i32) + i36];
                                                if ((i37 >>> 24) > 60) {
                                                    if (vg9Var2.e(i37)) {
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
                                        e7bVar.a();
                                        e7bVar.T = 0.0f;
                                        e7bVar.S = 0.0f;
                                        e7bVar.e(vg9Var2.Z0);
                                        e7bVar.b = e7b.l(p0c.u0(p0c.Je, vg9Var2.a), vg9Var2.Z0);
                                        float f10 = bm.p;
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
                                                    float c4 = vg9.c(i45 + 3);
                                                    if (vg9Var2.e(i42)) {
                                                        f7 = f2;
                                                    } else {
                                                        f7 = f3;
                                                    }
                                                    if (c4 <= f7) {
                                                        if (vg9Var2.Y0) {
                                                            f8 = i41 / f9;
                                                        } else {
                                                            f8 = 1.0f - (i41 / f9);
                                                        }
                                                        float c5 = vg9.c(i45 + 13) * 0.04f;
                                                        float c6 = vg9.c(i45 + 11);
                                                        float f11 = c6 - 0.5f;
                                                        f5 = f2;
                                                        float f12 = max;
                                                        i6 = max;
                                                        float f13 = (f11 * f12) + i41;
                                                        float f14 = i38;
                                                        i7 = i38;
                                                        float c7 = vg9.c(i45 + 12) - 0.5f;
                                                        float f15 = (c7 * f12) + f14;
                                                        f6 = f3;
                                                        float j4 = xr1.j(c6, 0.25f, 0.25f, width - f13, f13);
                                                        f4 = height;
                                                        vg9Var2.I0.j(f13, f15, j4, Math.min(f15, f4) - (((vg9.c(i45 + 14) * 9.0f) + 3.0f) * f10), o40.y(c7, 4.0f, f10, width), o40.y(f11, 4.0f, f10, f4), m0c.z(f8, 0.3f, 0.8f, (vg9.c(i45 + 15) * 0.2f) + 0.45f), ((c5 + (0.42f * f8)) * 760.0f) / 1000.0f);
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
                                        vg9Var2.S0 = createBitmap;
                                        vg9Var2.T0 = i39;
                                        vg9Var2.V0 = iy1Var;
                                        vg9Var2.U0 = SystemClock.uptimeMillis();
                                        vg9Var2.invalidate();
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
                    chatActivityEnterView.B1();
                    return;
                }
                return;
            case 19:
                int i46 = ChatActivityEnterView.V7;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, false);
                    chatActivityEnterView.V0.r(false);
                    ty1 ty1Var7 = chatActivityEnterView.F0;
                    if (ty1Var7 != null) {
                        ty1Var7.requestFocus();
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
                    ty1 ty1Var8 = chatActivityEnterView.F0;
                    if (ty1Var8 != null) {
                        ty1Var8.requestFocus();
                    }
                    chatActivityEnterView.o1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.a2(false, false, false, true);
                    return;
                }
                return;
            case 20:
                int i47 = ChatActivityEnterView.V7;
                xz1 xz1Var3 = chatActivityEnterView.O3;
                if (xz1Var3 != null && !xz1Var3.f()) {
                    xz1 xz1Var4 = chatActivityEnterView.O3;
                    c02 c02Var = chatActivityEnterView.G0;
                    xz1Var4.N0(c02Var, ((xxa) c02Var.c).getText(), true);
                    return;
                }
                return;
            case 21:
                a(view);
                return;
            default:
                int i48 = ChatActivityEnterView.V7;
                chatActivityEnterView.w0();
                return;
        }
    }
}
