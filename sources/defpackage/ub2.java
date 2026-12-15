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
public final class ub2 extends e implements qv7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public cc6 H;
    public avb I;
    public qvb J;
    public cma K;
    public tb2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public eg1 P;
    public ArrayList Q;
    public LinearLayout R;
    public yl5 S;
    public evb T;
    public qvb U;
    public qb2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public mb2 a;
    public long a0;
    public n7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public qvb d;
    public boolean d0;
    public yl5 e;
    public boolean e0;
    public yl5 f;
    public cma f0;
    public ArrayList g0;
    public ob2 h;
    public ph6 h0;
    public int i0;
    public String j0;
    public kz1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public oz5 q0;
    public hva r;
    public hb2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public mb9 w;
    public mb9 x;
    public LinearLayout y;

    public static cyb a0(ub2 ub2Var) {
        return ub2Var.resourceProvider;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.D6));
        hashSet.add(Integer.valueOf(gyb.t6));
        hashSet.add(Integer.valueOf(gyb.b7));
        hashSet.add(Integer.valueOf(gyb.a7));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.q6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
    }

    public final void c0() {
        boolean z;
        hva hvaVar = this.r;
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
            hvaVar.a(z, true);
        }
        z = true;
        hvaVar.a(z, true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new lb2(this, context));
        this.r = this.simpleActionBar.C(1, ki6.M0(2131745586, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new mb2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, l3f.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.o0;
        if (z2) {
            this.simpleActionBar.setTitle(ki6.M0(2131743488, null));
        } else {
            boolean z3 = this.b0;
            eva evaVar = this.simpleActionBar;
            if (z3) {
                evaVar.setTitle(ki6.M0(2131752257, null));
            } else {
                evaVar.setTitle(ki6.M0(2131749121, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, l3f.o(-1, -2));
        yl5 yl5Var = new yl5(context, 23);
        this.f = yl5Var;
        yl5Var.setHeight(46);
        boolean z4 = this.b0;
        yl5 yl5Var2 = this.f;
        if (z4) {
            yl5Var2.setText(ki6.M0(2131752235, null));
        } else {
            yl5Var2.setText(ki6.M0(2131749112, null));
        }
        this.s.addView(this.f);
        mb9 mb9Var = new mb9(context, false);
        this.x = mb9Var;
        if (this.b0) {
            mb9Var.b(ki6.M0(2131752293, null), ki6.M0(2131752292, null), false, this.W);
        } else {
            mb9Var.b(ki6.M0(2131748359, null), ki6.M0(2131748358, null), false, this.W);
        }
        this.s.addView(this.x, l3f.o(-1, -2));
        this.x.setOnClickListener(new kb2(this, (byte) 1));
        mb9 mb9Var2 = new mb9(context, false);
        this.w = mb9Var2;
        if (this.b0) {
            mb9Var2.b(ki6.M0(2131752282, null), ki6.M0(2131752279, null), false, !this.W);
        } else {
            mb9Var2.b(ki6.M0(2131748356, null), ki6.M0(2131748355, null), false, !this.W);
        }
        this.s.addView(this.w, l3f.o(-1, -2));
        this.w.setOnClickListener(new kb2(this, (byte) 2));
        cma cmaVar = new cma(context, (ss9) null);
        this.K = cmaVar;
        this.n.addView(cmaVar, l3f.o(-1, -2));
        if (z2) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, l3f.o(-1, -2));
        yl5 yl5Var3 = new yl5(context, 23);
        this.e = yl5Var3;
        this.E.addView(yl5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, l3f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().P2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = gyb.B6;
        izb.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = gyb.A6;
        izb.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, l3f.o(-2, 36));
        n7 n7Var = new n7((byte) 1, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        izb.D(this.b, i4, null);
        izb.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(ki6.M0(2131752225, null));
        izb.v(this.b, i5, null);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, l3f.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 10));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, l3f.o(-1, -2));
        cc6 cc6Var = new cc6(context, this, null, true, bf2.T(this.Y));
        this.H = cc6Var;
        cc6Var.setDelegate(new nb2(this, context));
        this.H.e(0, null, false);
        this.G.addView(this.H);
        ob2 ob2Var = new ob2(this, context, this.resourceProvider);
        this.h = ob2Var;
        ob2Var.setBottomPadding(6);
        this.n.addView(this.h, l3f.o(-2, -2));
        qvb qvbVar = new qvb(12, this.resourceProvider, context);
        this.d = qvbVar;
        qvbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, l3f.o(-1, -2));
        ph6 ph6Var = new ph6(context);
        this.h0 = ph6Var;
        this.n.addView(ph6Var, l3f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, l3f.o(-1, -2));
        cma cmaVar2 = new cma(context, (ss9) null);
        this.f0 = cmaVar2;
        this.n.addView(cmaVar2, l3f.o(-1, -2));
        u1 u1Var = this.n;
        tb2 tb2Var = new tb2(this, context);
        this.L = tb2Var;
        u1Var.addView(tb2Var, l3f.o(-1, -2));
        tb2 tb2Var2 = this.L;
        if (!this.W && !this.O.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        tb2Var2.setVisibility(i);
        avb avbVar = new avb(context);
        this.I = avbVar;
        avbVar.o(2131232214, ki6.M0(2131748413, null), false);
        this.I.setOnClickListener(new kb2(this, (byte) 3));
        this.n.addView(this.I, l3f.o(-1, -2));
        qvb qvbVar2 = new qvb(12, this.resourceProvider, context);
        this.J = qvbVar2;
        this.n.addView(qvbVar2, l3f.o(-1, -2));
        qb2 qb2Var = new qb2(this, context, this.Y, context);
        this.V = qb2Var;
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.b0) {
            z = true;
        } else {
            z = false;
        }
        qb2Var.c(z);
        qb2 qb2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        qvb qvbVar3 = qb2Var2.e;
        boolean V = bf2.V(qb2Var2.n);
        boolean t0 = bf2.t0(qb2Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + si3.q(oj7.s1(ilc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752261;
            } else if (t0) {
                i3 = 2131749123;
            } else {
                i3 = 2131749126;
            }
            qvbVar3.setText(bm.P2(ki6.a0(null, null, i3, str), gyb.Rl, null, new uj5(chatFull2, this, (byte) 18), false));
        } else {
            if (V) {
                i2 = 2131752262;
            } else if (t0) {
                i2 = 2131749124;
            } else {
                i2 = 2131749127;
            }
            qvbVar3.setText(ki6.M0(i2, null));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        yl5 yl5Var4 = new yl5(context, 23);
        this.S = yl5Var4;
        yl5Var4.setHeight(46);
        this.S.setText(ki6.M0(2131745503, null));
        this.R.addView(this.S, l3f.o(-1, -2));
        evb evbVar = new evb(context);
        this.T = evbVar;
        evbVar.f(ki6.M0(2131745701, null), this.c0, false);
        this.T.setOnClickListener(new kb2(this, (byte) 4));
        this.R.addView(this.T, l3f.o(-1, -2));
        this.U = new qvb(12, this.resourceProvider, context);
        if (this.b0 && !bf2.n0(this.Y)) {
            this.U.setText(ki6.M0(2131745700, null));
        } else {
            this.U.setText(ki6.M0(2131745699, null));
        }
        this.R.addView(this.U, l3f.o(-1, -2));
        String K = bf2.K(this.Y, true);
        if (!this.W && K != null) {
            this.n0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.n0 = false;
        }
        i0();
        return this.fragmentView;
    }

    public final void d0(String str) {
        if (str != null && str.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        kz1 kz1Var = this.k0;
        if (kz1Var != null) {
            bm.r(kz1Var);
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
                        ob2 ob2Var = this.h;
                        if (z) {
                            ob2Var.setText(ki6.M0(2131748623, null));
                        } else {
                            ob2Var.setText(ki6.M0(2131748622, null));
                        }
                        this.h.setTextColorByKey(gyb.j7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(ki6.M0(2131748627, null));
                        this.h.setTextColorByKey(gyb.j7);
                        return;
                    }
                }
            } else {
                this.h.setText(ki6.M0(2131748627, null));
                this.h.setTextColorByKey(gyb.j7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            ob2 ob2Var2 = this.h;
            if (length > 32) {
                ob2Var2.setText(ki6.M0(2131748626, null));
                this.h.setTextColorByKey(gyb.j7);
                return;
            }
            ob2Var2.setText(ki6.M0(2131748640, null));
            this.h.setTextColorByKey(gyb.z6);
            this.j0 = str;
            kz1 kz1Var2 = new kz1(this, str, (byte) 25);
            this.k0 = kz1Var2;
            bm.g3(kz1Var2, 300L);
            return;
        }
        boolean z2 = this.b0;
        ob2 ob2Var3 = this.h;
        if (z2) {
            ob2Var3.setText(ki6.M0(2131748625, null));
        } else {
            ob2Var3.setText(ki6.M0(2131748624, null));
        }
        this.h.setTextColorByKey(gyb.j7);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                i0();
            }
        } else if (i == uv7.A1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                ir5 ir5Var = this.parentLayout;
                if (ir5Var != null && ir5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void e0(boolean z) {
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.a0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new fa1((byte) 3, this, z)), this.classGuid);
    }

    public final void f0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        bm.g3(this.r0, 200L);
        if (getParentActivity() != null) {
            String K = bf2.K(this.Y, true);
            if (!this.W) {
                n7 n7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(n7Var.getText().toString()) : n7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        bm.C3(this.h);
                        h0(false);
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
                if (!bf2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new wl7(this) {
                        public final ub2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            ub2 ub2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        ub2Var.a0 = j;
                                        ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j));
                                        ub2Var.f0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        ub2Var.a0 = j;
                                        ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j));
                                        ub2Var.f0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        ub2Var.a0 = j;
                                        ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j));
                                        oj7 messagesController = ub2Var.getMessagesController();
                                        long j2 = -ub2Var.a0;
                                        TLRPC.Chat chat = ub2Var.Y;
                                        boolean z2 = ub2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.s5(j2, 0, z2, null);
                                        ub2Var.f0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                oj7 messagesController = getMessagesController();
                long j = this.a0;
                hb2 hb2Var = new hb2(this, (byte) 1);
                hb2 hb2Var2 = new hb2(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = str;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new og7(messagesController, j, str, hb2Var, this, tL_channels_updateUsername, hb2Var2), 64);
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
                        tL_channels_deactivateAllUsernames.channel = oj7.i1(this.Y);
                        getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new gb2(this, (byte) 2));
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
                    if (!bf2.T(chat)) {
                        h0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new wl7(this) {
                            public final ub2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                ub2 ub2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            ub2Var.a0 = j2;
                                            ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ub2Var.f0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            ub2Var.a0 = j2;
                                            ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ub2Var.f0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            ub2Var.a0 = j2;
                                            ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j2));
                                            oj7 messagesController2 = ub2Var.getMessagesController();
                                            long j22 = -ub2Var.a0;
                                            TLRPC.Chat chat2 = ub2Var.Y;
                                            boolean z22 = ub2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.s5(j22, 0, z22, null);
                                            ub2Var.f0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    oj7 messagesController2 = getMessagesController();
                    long j2 = -this.a0;
                    TLRPC.Chat chat2 = this.Y;
                    boolean z3 = this.c0;
                    chat2.noforwards = z3;
                    messagesController2.s5(j2, 0, z3, null);
                }
                if (this.V != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.b0 && !bf2.T(this.Y)) {
                        qb2 qb2Var = this.V;
                        if (qb2Var.f || qb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new wl7(this) {
                                public final ub2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    ub2 ub2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                ub2Var.a0 = j22;
                                                ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ub2Var.f0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                ub2Var.a0 = j22;
                                                ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ub2Var.f0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                ub2Var.a0 = j22;
                                                ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(j22));
                                                oj7 messagesController22 = ub2Var.getMessagesController();
                                                long j222 = -ub2Var.a0;
                                                TLRPC.Chat chat22 = ub2Var.Y;
                                                boolean z22 = ub2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.s5(j222, 0, z22, null);
                                                ub2Var.f0();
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
                        oj7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new zc5(messagesController3, null, null, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        oj7 messagesController4 = getMessagesController();
                        long j4 = this.a0;
                        TLRPC.Chat chat4 = this.Y;
                        boolean z5 = this.V.h;
                        chat4.join_request = z5;
                        messagesController4.r5(j4, 0L, z5, this.X, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void g0() {
        if (getParentActivity() == null) {
            return;
        }
        eb6 eb6Var = new eb6(2, this.currentAccount, null, getParentActivity(), this);
        eb6Var.m2 = this.b0;
        eb6Var.y2 = new hb2(this, (byte) 0);
        showDialog(eb6Var);
    }

    @Override
    public final m7a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = gyb.c6;
        arrayList.add(new kzb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb((View) null, 4, new Class[]{ywb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.j7));
        arrayList.add(new kzb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = gyb.X5;
        arrayList.add(new kzb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.T, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.G6));
        arrayList.add(new kzb(this.T, 0, new Class[]{evb.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.H6));
        arrayList.add(new kzb(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.h0, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (jzb) null, gyb.b6));
        arrayList.add(new kzb(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        return arrayList;
    }

    public final void h0(boolean z) {
        if (!z) {
            bm.r(this.r0);
        }
        hva hvaVar = this.r;
        if (hvaVar != null) {
            hvaVar.b(z);
        }
    }

    public final void i0() {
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
            this.d.setText(ki6.M0(2131752508, null));
            qvb qvbVar = this.d;
            int i9 = gyb.j7;
            qvbVar.setTag(Integer.valueOf(i9));
            izb.X(this.d.getTextView(), i9, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z = this.e0;
            ph6 ph6Var = this.h0;
            if (z) {
                ph6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                ph6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            qvb qvbVar2 = this.d;
            int i10 = gyb.v6;
            qvbVar2.setTag(Integer.valueOf(i10));
            izb.X(this.d.getTextView(), i10, null);
            boolean z2 = this.o0;
            cma cmaVar = this.K;
            if (z2) {
                cmaVar.setVisibility(8);
            } else {
                cmaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z3 = this.b0;
            qvb qvbVar3 = this.d;
            boolean z4 = this.W;
            if (z3) {
                if (z4) {
                    i6 = 2131752291;
                } else {
                    i6 = 2131752226;
                }
                qvbVar3.setText(ki6.M0(i6, null));
                yl5 yl5Var = this.e;
                if (this.W) {
                    M02 = ki6.M0(2131752369, null);
                } else {
                    M02 = ki6.M0(2131752351, null);
                }
                yl5Var.setText(M02);
            } else {
                if (z4) {
                    i = 2131748357;
                } else {
                    i = 2131748354;
                }
                qvbVar3.setText(ki6.M0(i, null));
                yl5 yl5Var2 = this.e;
                if (this.W) {
                    M0 = ki6.M0(2131752369, null);
                } else {
                    M0 = ki6.M0(2131752351, null);
                }
                yl5Var2.setText(M0);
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
                M = bm.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            cc6 cc6Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            cc6Var.setLink(str);
            this.H.c(this.m0, this.a0);
            ob2 ob2Var = this.h;
            if (!this.W && ob2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            ob2Var.setVisibility(i4);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.a0));
            qvb qvbVar4 = this.J;
            if (N0 != null && N0.paid_media_allowed && bf2.V(M03)) {
                i5 = 2131748411;
            } else {
                i5 = 2131748412;
            }
            qvbVar4.setText(ki6.M0(i5, null));
        }
        boolean z5 = true;
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        qb2 qb2Var = this.V;
        if (qb2Var != null) {
            if (this.b0 && !this.W) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            qb2Var.setVisibility(i7);
            qb2 qb2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            if (chatFull == null || chatFull.linked_chat_id == 0 || this.b0) {
                z5 = false;
            }
            qb2Var2.c(z5);
        }
        tb2 tb2Var = this.L;
        if (tb2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i8 = 0;
            }
            tb2Var.setVisibility(i8);
        }
        c0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onBecomeFullyVisible() {
        n7 n7Var;
        super.onBecomeFullyVisible();
        if (this.o0 && (n7Var = this.b) != null) {
            n7Var.requestFocus();
            bm.H3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, uv7.V);
        getNotificationCenter().n(this, uv7.A1);
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.m0 = tL_chatInviteExported;
            cc6 cc6Var = this.H;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            cc6Var.setLink(str);
            this.H.c(this.m0, this.a0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            ph6 ph6Var = this.h0;
            if (ph6Var != null && ph6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(gyb.v0(null, gyb.b6, false));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.p(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
            oz5 oz5Var = this.q0;
            if (oz5Var != null) {
                oz5Var.updateColors();
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
