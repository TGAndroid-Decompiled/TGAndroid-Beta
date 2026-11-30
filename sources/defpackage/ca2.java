package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class ca2 extends e implements hq7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public p76 H;
    public pob I;
    public fpb J;
    public kga K;
    public ba2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public te1 P;
    public ArrayList Q;
    public LinearLayout R;
    public oh5 S;
    public tob T;
    public fpb U;
    public y92 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public u92 a;
    public long a0;
    public l7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public fpb d;
    public boolean d0;
    public oh5 e;
    public boolean e0;
    public oh5 f;
    public kga f0;
    public ArrayList g0;
    public w92 h;
    public cd6 h0;
    public int i0;
    public String j0;
    public gy1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public ev5 q0;
    public fpa r;
    public p92 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public v59 w;
    public v59 x;
    public LinearLayout y;

    public static trb Y(ca2 ca2Var) {
        return ca2Var.resourceProvider;
    }

    public final void a0() {
        boolean z;
        fpa fpaVar = this.r;
        if (!this.W && this.b.length() <= 0) {
            ArrayList arrayList = this.O;
            z = false;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList.get(i);
                    if (tL_username == null || !tL_username.active || TextUtils.isEmpty(tL_username.username)) {
                    }
                }
            }
            fpaVar.a(z, true);
        }
        z = true;
        fpaVar.a(z, true);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.J6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.h7));
        hashSet.add(Integer.valueOf(xrb.g7));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.w6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
    }

    public final void b0(String str) {
        if (str != null && str.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        gy1 gy1Var = this.k0;
        if (gy1Var != null) {
            hl.r(gy1Var);
            this.k0 = null;
            this.j0 = null;
            if (this.i0 != 0) {
                getConnectionsManager().cancelRequest(this.i0, true);
            }
        }
        this.l0 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        boolean z = this.b0;
                        w92 w92Var = this.h;
                        if (z) {
                            w92Var.setText(xd6.M0(2131748651, null));
                        } else {
                            w92Var.setText(xd6.M0(2131748650, null));
                        }
                        this.h.setTextColorByKey(xrb.p7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(xd6.M0(2131748655, null));
                        this.h.setTextColorByKey(xrb.p7);
                        return;
                    }
                }
            } else {
                this.h.setText(xd6.M0(2131748655, null));
                this.h.setTextColorByKey(xrb.p7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            w92 w92Var2 = this.h;
            if (length > 32) {
                w92Var2.setText(xd6.M0(2131748654, null));
                this.h.setTextColorByKey(xrb.p7);
                return;
            }
            w92Var2.setText(xd6.M0(2131748668, null));
            this.h.setTextColorByKey(xrb.F6);
            this.j0 = str;
            gy1 gy1Var2 = new gy1(this, str, (byte) 27);
            this.k0 = gy1Var2;
            hl.e3(gy1Var2, 300L);
            return;
        }
        boolean z2 = this.b0;
        w92 w92Var3 = this.h;
        if (z2) {
            w92Var3.setText(xd6.M0(2131748653, null));
        } else {
            w92Var3.setText(xd6.M0(2131748652, null));
        }
        this.h.setTextColorByKey(xrb.p7);
    }

    public final void c0(boolean z) {
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.a0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new s81((byte) 3, this, z)), this.classGuid);
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t92(this, context));
        this.r = this.simpleActionBar.t(xd6.M0(2131745666, null));
        this.n = new u1(context, (byte) 9);
        this.a = new u92(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, rwe.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.o0;
        if (z2) {
            this.simpleActionBar.setTitle(xd6.M0(2131743577, null));
        } else {
            boolean z3 = this.b0;
            cpa cpaVar = this.simpleActionBar;
            if (z3) {
                cpaVar.setTitle(xd6.M0(2131752255, null));
            } else {
                cpaVar.setTitle(xd6.M0(2131749146, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, rwe.o(-1, -2));
        oh5 oh5Var = new oh5(context, 23);
        this.f = oh5Var;
        oh5Var.setHeight(46);
        boolean z4 = this.b0;
        oh5 oh5Var2 = this.f;
        if (z4) {
            oh5Var2.setText(xd6.M0(2131752233, null));
        } else {
            oh5Var2.setText(xd6.M0(2131749137, null));
        }
        this.s.addView(this.f);
        v59 v59Var = new v59(context, false);
        this.x = v59Var;
        if (this.b0) {
            v59Var.b(xd6.M0(2131752291, null), xd6.M0(2131752290, null), false, this.W);
        } else {
            v59Var.b(xd6.M0(2131748387, null), xd6.M0(2131748386, null), false, this.W);
        }
        this.s.addView(this.x, rwe.o(-1, -2));
        this.x.setOnClickListener(new s92(this, (byte) 1));
        v59 v59Var2 = new v59(context, false);
        this.w = v59Var2;
        if (this.b0) {
            v59Var2.b(xd6.M0(2131752280, null), xd6.M0(2131752277, null), false, !this.W);
        } else {
            v59Var2.b(xd6.M0(2131748384, null), xd6.M0(2131748383, null), false, !this.W);
        }
        this.s.addView(this.w, rwe.o(-1, -2));
        this.w.setOnClickListener(new s92(this, (byte) 2));
        kga kgaVar = new kga(context, (jl9) null);
        this.K = kgaVar;
        this.n.addView(kgaVar, rwe.o(-1, -2));
        if (z2) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, rwe.o(-1, -2));
        oh5 oh5Var3 = new oh5(context, 23);
        this.e = oh5Var3;
        this.E.addView(oh5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, rwe.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().N2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = xrb.H6;
        vsb.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = xrb.G6;
        vsb.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, rwe.o(-2, 36));
        l7 l7Var = new l7((byte) 1, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        vsb.D(this.b, i4, null);
        vsb.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(xd6.M0(2131752223, null));
        vsb.v(this.b, i5, null);
        this.b.setCursorSize(hl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, rwe.o(-1, 36));
        this.b.addTextChangedListener(new b7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, rwe.o(-1, -2));
        p76 p76Var = new p76(context, this, null, true, gd2.T(this.Y));
        this.H = p76Var;
        p76Var.setDelegate(new v92(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        w92 w92Var = new w92(this, context, this.resourceProvider);
        this.h = w92Var;
        w92Var.setBottomPadding(6);
        this.n.addView(this.h, rwe.o(-2, -2));
        fpb fpbVar = new fpb(12, this.resourceProvider, context);
        this.d = fpbVar;
        fpbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, rwe.o(-1, -2));
        cd6 cd6Var = new cd6(context);
        this.h0 = cd6Var;
        this.n.addView(cd6Var, rwe.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, rwe.o(-1, -2));
        kga kgaVar2 = new kga(context, (jl9) null);
        this.f0 = kgaVar2;
        this.n.addView(kgaVar2, rwe.o(-1, -2));
        u1 u1Var = this.n;
        ba2 ba2Var = new ba2(this, context);
        this.L = ba2Var;
        u1Var.addView(ba2Var, rwe.o(-1, -2));
        ba2 ba2Var2 = this.L;
        if (!this.W && !this.O.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        ba2Var2.setVisibility(i);
        pob pobVar = new pob(context);
        this.I = pobVar;
        pobVar.o(2131232212, xd6.M0(2131748441, null), false);
        this.I.setOnClickListener(new s92(this, (byte) 3));
        this.n.addView(this.I, rwe.o(-1, -2));
        fpb fpbVar2 = new fpb(12, this.resourceProvider, context);
        this.J = fpbVar2;
        this.n.addView(fpbVar2, rwe.o(-1, -2));
        y92 y92Var = new y92(this, context, this.Y, context);
        this.V = y92Var;
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.b0) {
            z = true;
        } else {
            z = false;
        }
        y92Var.c(z);
        y92 y92Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        fpb fpbVar3 = y92Var2.e;
        boolean V = gd2.V(y92Var2.n);
        boolean t0 = gd2.t0(y92Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + ig3.q(ef7.s1(wec.t0).X1(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752259;
            } else if (t0) {
                i3 = 2131749148;
            } else {
                i3 = 2131749151;
            }
            fpbVar3.setText(hl.N2(xd6.a0(null, null, i3, str), xrb.Zl, null, new qi5(chatFull2, this, (byte) 15), false));
        } else {
            if (V) {
                i2 = 2131752260;
            } else if (t0) {
                i2 = 2131749149;
            } else {
                i2 = 2131749152;
            }
            fpbVar3.setText(xd6.M0(i2, null));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        oh5 oh5Var4 = new oh5(context, 23);
        this.S = oh5Var4;
        oh5Var4.setHeight(46);
        this.S.setText(xd6.M0(2131745583, null));
        this.R.addView(this.S, rwe.o(-1, -2));
        tob tobVar = new tob(context);
        this.T = tobVar;
        tobVar.f(xd6.M0(2131745781, null), this.c0, false);
        this.T.setOnClickListener(new s92(this, (byte) 4));
        this.R.addView(this.T, rwe.o(-1, -2));
        this.U = new fpb(12, this.resourceProvider, context);
        if (this.b0 && !gd2.n0(this.Y)) {
            this.U.setText(xd6.M0(2131745780, null));
        } else {
            this.U.setText(xd6.M0(2131745779, null));
        }
        this.R.addView(this.U, rwe.o(-1, -2));
        String K = gd2.K(this.Y, true);
        if (!this.W && K != null) {
            this.n0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.n0 = false;
        }
        g0();
        return this.fragmentView;
    }

    public final void d0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        hl.e3(this.r0, 200L);
        if (getParentActivity() != null) {
            String K = gd2.K(this.Y, true);
            if (!this.W) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        hl.A3(this.h);
                        f0(false);
                        return;
                    }
                }
            }
            String str = "";
            if (K == null) {
                K = "";
            }
            if (!this.W) {
                str = this.b.getText().toString();
            }
            if (!K.equals(str)) {
                if (!gd2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new ph7(this) {
                        public final ca2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            ca2 ca2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        ca2Var.a0 = j;
                                        ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j));
                                        ca2Var.d0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        ca2Var.a0 = j;
                                        ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j));
                                        ca2Var.d0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        ca2Var.a0 = j;
                                        ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j));
                                        ef7 messagesController = ca2Var.getMessagesController();
                                        long j2 = -ca2Var.a0;
                                        TLRPC.Chat chat = ca2Var.Y;
                                        boolean z2 = ca2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.r5(j2, 0, z2, null);
                                        ca2Var.d0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                ef7 messagesController = getMessagesController();
                long j = this.a0;
                p92 p92Var = new p92(this, (byte) 1);
                p92 p92Var2 = new p92(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = str;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new ec7(messagesController, j, str, p92Var, this, tL_channels_updateUsername, p92Var2), 64);
                return;
            }
            if (this.W && (arrayList = this.Y.usernames) != null && !arrayList.isEmpty()) {
                if (this.t0) {
                    z = false;
                } else {
                    this.t0 = true;
                    boolean z2 = false;
                    for (int i = 0; i < this.Y.usernames.size(); i++) {
                        TLRPC.TL_username tL_username = this.Y.usernames.get(i);
                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        TLRPC.TL_channels_deactivateAllUsernames tL_channels_deactivateAllUsernames = new TLRPC.TL_channels_deactivateAllUsernames();
                        tL_channels_deactivateAllUsernames.channel = ef7.i1(this.Y);
                        getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new o92(this, (byte) 2));
                    } else {
                        this.t0 = false;
                    }
                    z = !z2;
                }
            } else {
                z = true;
            }
            if (z) {
                TLRPC.Chat chat = this.Y;
                if (chat.noforwards != this.c0) {
                    if (!gd2.T(chat)) {
                        f0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new ph7(this) {
                            public final ca2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                ca2 ca2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            ca2Var.a0 = j2;
                                            ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ca2Var.d0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            ca2Var.a0 = j2;
                                            ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ca2Var.d0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            ca2Var.a0 = j2;
                                            ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ef7 messagesController2 = ca2Var.getMessagesController();
                                            long j22 = -ca2Var.a0;
                                            TLRPC.Chat chat2 = ca2Var.Y;
                                            boolean z22 = ca2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.r5(j22, 0, z22, null);
                                            ca2Var.d0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    ef7 messagesController2 = getMessagesController();
                    long j2 = -this.a0;
                    TLRPC.Chat chat2 = this.Y;
                    boolean z3 = this.c0;
                    chat2.noforwards = z3;
                    messagesController2.r5(j2, 0, z3, null);
                }
                if (this.V != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.b0 && !gd2.T(this.Y)) {
                        y92 y92Var = this.V;
                        if (y92Var.f || y92Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new ph7(this) {
                                public final ca2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    ca2 ca2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                ca2Var.a0 = j22;
                                                ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ca2Var.d0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                ca2Var.a0 = j22;
                                                ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ca2Var.d0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                ca2Var.a0 = j22;
                                                ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ef7 messagesController22 = ca2Var.getMessagesController();
                                                long j222 = -ca2Var.a0;
                                                TLRPC.Chat chat22 = ca2Var.Y;
                                                boolean z22 = ca2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.r5(j222, 0, z22, null);
                                                ca2Var.d0();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            }, null);
                            return;
                        }
                    }
                    if (this.Y.join_to_send != this.V.f) {
                        ef7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new n85(messagesController3, null, null, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        ef7 messagesController4 = getMessagesController();
                        long j4 = this.a0;
                        TLRPC.Chat chat4 = this.Y;
                        boolean z5 = this.V.h;
                        chat4.join_request = z5;
                        messagesController4.q5(j4, 0L, z5, this.X, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                g0();
            }
        } else if (i == lq7.y1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                zm5 zm5Var = this.parentLayout;
                if (zm5Var != null && zm5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void e0() {
        if (getParentActivity() == null) {
            return;
        }
        s66 s66Var = new s66(2, this.currentAccount, null, getParentActivity(), this);
        s66Var.q2 = this.b0;
        s66Var.C2 = new p92(this, (byte) 0);
        showDialog(s66Var);
    }

    public final void f0(boolean z) {
        if (!z) {
            hl.r(this.r0);
        }
        fpa fpaVar = this.r;
        if (fpaVar != null) {
            fpaVar.b(z);
        }
    }

    public final void g0() {
        int i;
        String M0;
        int i2;
        int i3;
        int M;
        String str;
        int i4;
        int i5;
        int i6;
        String M02;
        int i7;
        if (this.K == null) {
            return;
        }
        int i8 = 8;
        if (!this.W && !this.d0 && getUserConfig().p()) {
            this.d.setText(xd6.M0(2131752506, null));
            fpb fpbVar = this.d;
            int i9 = xrb.p7;
            fpbVar.setTag(Integer.valueOf(i9));
            vsb.X(this.d.getTextView(), i9, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z = this.e0;
            cd6 cd6Var = this.h0;
            if (z) {
                cd6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                cd6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            fpb fpbVar2 = this.d;
            int i10 = xrb.B6;
            fpbVar2.setTag(Integer.valueOf(i10));
            vsb.X(this.d.getTextView(), i10, null);
            boolean z2 = this.o0;
            kga kgaVar = this.K;
            if (z2) {
                kgaVar.setVisibility(8);
            } else {
                kgaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z3 = this.b0;
            fpb fpbVar3 = this.d;
            boolean z4 = this.W;
            if (z3) {
                if (z4) {
                    i6 = 2131752289;
                } else {
                    i6 = 2131752224;
                }
                fpbVar3.setText(xd6.M0(i6, null));
                oh5 oh5Var = this.e;
                if (this.W) {
                    M02 = xd6.M0(2131752367, null);
                } else {
                    M02 = xd6.M0(2131752349, null);
                }
                oh5Var.setText(M02);
            } else {
                if (z4) {
                    i = 2131748385;
                } else {
                    i = 2131748382;
                }
                fpbVar3.setText(xd6.M0(i, null));
                oh5 oh5Var2 = this.e;
                if (this.W) {
                    M0 = xd6.M0(2131752367, null);
                } else {
                    M0 = xd6.M0(2131752349, null);
                }
                oh5Var2.setText(M0);
            }
            LinearLayout linearLayout = this.F;
            if (this.W) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.G;
            if (this.W) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
            this.R.setVisibility(0);
            this.I.setVisibility(0);
            this.J.setVisibility(0);
            LinearLayout linearLayout3 = this.E;
            if (this.W) {
                M = 0;
            } else {
                M = hl.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            p76 p76Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            p76Var.setLink(str);
            this.H.c(this.m0, this.a0);
            w92 w92Var = this.h;
            if (!this.W && w92Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            w92Var.setVisibility(i4);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.a0));
            fpb fpbVar4 = this.J;
            if (N0 != null && N0.paid_media_allowed && gd2.V(M03)) {
                i5 = 2131748439;
            } else {
                i5 = 2131748440;
            }
            fpbVar4.setText(xd6.M0(i5, null));
        }
        boolean z5 = true;
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        y92 y92Var = this.V;
        if (y92Var != null) {
            if (this.b0 && !this.W) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            y92Var.setVisibility(i7);
            y92 y92Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            if (chatFull == null || chatFull.linked_chat_id == 0 || this.b0) {
                z5 = false;
            }
            y92Var2.c(z5);
        }
        ba2 ba2Var = this.L;
        if (ba2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i8 = 0;
            }
            ba2Var.setVisibility(i8);
        }
        a0();
    }

    @Override
    public final f2a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = xrb.i6;
        arrayList.add(new xsb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb((View) null, 4, new Class[]{oqb.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.p7));
        arrayList.add(new xsb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = xrb.d6;
        arrayList.add(new xsb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.T, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        arrayList.add(new xsb(this.T, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.N6));
        arrayList.add(new xsb(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.h0, 0, new Class[]{cd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wsb) null, xrb.h6));
        arrayList.add(new xsb(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        l7 l7Var;
        super.onBecomeFullyVisible();
        if (this.o0 && (l7Var = this.b) != null) {
            l7Var.requestFocus();
            hl.F3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, lq7.T);
        getNotificationCenter().n(this, lq7.y1);
        hl.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        hl.W2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.m0 = tL_chatInviteExported;
            p76 p76Var = this.H;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            p76Var.setLink(str);
            this.H.c(this.m0, this.a0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            cd6 cd6Var = this.h0;
            if (cd6Var != null && cd6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(xrb.w0(null, xrb.h6, false));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof kb) {
                        kb kbVar = (kb) childAt;
                        kbVar.d.p(kbVar.f);
                        kbVar.a.invalidate();
                    }
                }
            }
            ev5 ev5Var = this.q0;
            if (ev5Var != null) {
                ev5Var.updateColors();
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
