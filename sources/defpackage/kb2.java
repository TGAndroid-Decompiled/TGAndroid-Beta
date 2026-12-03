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
public final class kb2 extends e implements as7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public h96 H;
    public qqb I;
    public grb J;
    public fia K;
    public jb2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public tf1 P;
    public ArrayList Q;
    public LinearLayout R;
    public hj5 S;
    public uqb T;
    public grb U;
    public gb2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public cb2 a;
    public long a0;
    public l7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public grb d;
    public boolean d0;
    public hj5 e;
    public boolean e0;
    public hj5 f;
    public fia f0;
    public ArrayList g0;
    public eb2 h;
    public ve6 h0;
    public int i0;
    public String j0;
    public gz1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public yw5 q0;
    public era r;
    public xa2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public r79 w;
    public r79 x;
    public LinearLayout y;

    public static stb Z(kb2 kb2Var) {
        return kb2Var.resourceProvider;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.J6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.h7));
        hashSet.add(Integer.valueOf(wtb.g7));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.w6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
    }

    public final void b0() {
        boolean z;
        era eraVar = this.r;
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
            eraVar.a(z, true);
        }
        z = true;
        eraVar.a(z, true);
    }

    public final void c0(String str) {
        if (str != null && str.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        gz1 gz1Var = this.k0;
        if (gz1Var != null) {
            pl.r(gz1Var);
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
                        eb2 eb2Var = this.h;
                        if (z) {
                            eb2Var.setText(qf6.M0(2131748648, null));
                        } else {
                            eb2Var.setText(qf6.M0(2131748647, null));
                        }
                        this.h.setTextColorByKey(wtb.p7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(qf6.M0(2131748652, null));
                        this.h.setTextColorByKey(wtb.p7);
                        return;
                    }
                }
            } else {
                this.h.setText(qf6.M0(2131748652, null));
                this.h.setTextColorByKey(wtb.p7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            eb2 eb2Var2 = this.h;
            if (length > 32) {
                eb2Var2.setText(qf6.M0(2131748651, null));
                this.h.setTextColorByKey(wtb.p7);
                return;
            }
            eb2Var2.setText(qf6.M0(2131748665, null));
            this.h.setTextColorByKey(wtb.F6);
            this.j0 = str;
            gz1 gz1Var2 = new gz1(this, str, (byte) 26);
            this.k0 = gz1Var2;
            pl.f3(gz1Var2, 300L);
            return;
        }
        boolean z2 = this.b0;
        eb2 eb2Var3 = this.h;
        if (z2) {
            eb2Var3.setText(qf6.M0(2131748650, null));
        } else {
            eb2Var3.setText(qf6.M0(2131748649, null));
        }
        this.h.setTextColorByKey(wtb.p7);
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new bb2(this, context));
        this.r = this.simpleActionBar.B(1, qf6.M0(2131745659, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new cb2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, sye.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.o0;
        if (z2) {
            this.simpleActionBar.setTitle(qf6.M0(2131743569, null));
        } else {
            boolean z3 = this.b0;
            bra braVar = this.simpleActionBar;
            if (z3) {
                braVar.setTitle(qf6.M0(2131752255, null));
            } else {
                braVar.setTitle(qf6.M0(2131749146, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, sye.o(-1, -2));
        hj5 hj5Var = new hj5(context, 23);
        this.f = hj5Var;
        hj5Var.setHeight(46);
        boolean z4 = this.b0;
        hj5 hj5Var2 = this.f;
        if (z4) {
            hj5Var2.setText(qf6.M0(2131752233, null));
        } else {
            hj5Var2.setText(qf6.M0(2131749137, null));
        }
        this.s.addView(this.f);
        r79 r79Var = new r79(context, false);
        this.x = r79Var;
        if (this.b0) {
            r79Var.b(qf6.M0(2131752291, null), qf6.M0(2131752290, null), false, this.W);
        } else {
            r79Var.b(qf6.M0(2131748384, null), qf6.M0(2131748383, null), false, this.W);
        }
        this.s.addView(this.x, sye.o(-1, -2));
        this.x.setOnClickListener(new ab2(this, (byte) 1));
        r79 r79Var2 = new r79(context, false);
        this.w = r79Var2;
        if (this.b0) {
            r79Var2.b(qf6.M0(2131752280, null), qf6.M0(2131752277, null), false, !this.W);
        } else {
            r79Var2.b(qf6.M0(2131748381, null), qf6.M0(2131748380, null), false, !this.W);
        }
        this.s.addView(this.w, sye.o(-1, -2));
        this.w.setOnClickListener(new ab2(this, (byte) 2));
        fia fiaVar = new fia(context, (ep9) null);
        this.K = fiaVar;
        this.n.addView(fiaVar, sye.o(-1, -2));
        if (z2) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, sye.o(-1, -2));
        hj5 hj5Var3 = new hj5(context, 23);
        this.e = hj5Var3;
        this.E.addView(hj5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, sye.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().P2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = wtb.H6;
        uub.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = wtb.G6;
        uub.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, sye.o(-2, 36));
        l7 l7Var = new l7((byte) 1, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        uub.D(this.b, i4, null);
        uub.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(qf6.M0(2131752223, null));
        uub.v(this.b, i5, null);
        this.b.setCursorSize(pl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, sye.o(-1, 36));
        this.b.addTextChangedListener(new b7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, sye.o(-1, -2));
        h96 h96Var = new h96(context, this, null, true, oe2.T(this.Y));
        this.H = h96Var;
        h96Var.setDelegate(new db2(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        eb2 eb2Var = new eb2(this, context, this.resourceProvider);
        this.h = eb2Var;
        eb2Var.setBottomPadding(6);
        this.n.addView(this.h, sye.o(-2, -2));
        grb grbVar = new grb(12, this.resourceProvider, context);
        this.d = grbVar;
        grbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, sye.o(-1, -2));
        ve6 ve6Var = new ve6(context);
        this.h0 = ve6Var;
        this.n.addView(ve6Var, sye.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, sye.o(-1, -2));
        fia fiaVar2 = new fia(context, (ep9) null);
        this.f0 = fiaVar2;
        this.n.addView(fiaVar2, sye.o(-1, -2));
        u1 u1Var = this.n;
        jb2 jb2Var = new jb2(this, context);
        this.L = jb2Var;
        u1Var.addView(jb2Var, sye.o(-1, -2));
        jb2 jb2Var2 = this.L;
        if (!this.W && !this.O.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        jb2Var2.setVisibility(i);
        qqb qqbVar = new qqb(context);
        this.I = qqbVar;
        qqbVar.o(2131232212, qf6.M0(2131748438, null), false);
        this.I.setOnClickListener(new ab2(this, (byte) 3));
        this.n.addView(this.I, sye.o(-1, -2));
        grb grbVar2 = new grb(12, this.resourceProvider, context);
        this.J = grbVar2;
        this.n.addView(grbVar2, sye.o(-1, -2));
        gb2 gb2Var = new gb2(this, context, this.Y, context);
        this.V = gb2Var;
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.b0) {
            z = true;
        } else {
            z = false;
        }
        gb2Var.c(z);
        gb2 gb2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        grb grbVar3 = gb2Var2.e;
        boolean V = oe2.V(gb2Var2.n);
        boolean t0 = oe2.t0(gb2Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + vh3.q(ah7.s1(ygc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752259;
            } else if (t0) {
                i3 = 2131749148;
            } else {
                i3 = 2131749151;
            }
            grbVar3.setText(pl.O2(qf6.a0(null, null, i3, str), wtb.Zl, null, new pk5(chatFull2, this, (byte) 14), false));
        } else {
            if (V) {
                i2 = 2131752260;
            } else if (t0) {
                i2 = 2131749149;
            } else {
                i2 = 2131749152;
            }
            grbVar3.setText(qf6.M0(i2, null));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        hj5 hj5Var4 = new hj5(context, 23);
        this.S = hj5Var4;
        hj5Var4.setHeight(46);
        this.S.setText(qf6.M0(2131745576, null));
        this.R.addView(this.S, sye.o(-1, -2));
        uqb uqbVar = new uqb(context);
        this.T = uqbVar;
        uqbVar.f(qf6.M0(2131745774, null), this.c0, false);
        this.T.setOnClickListener(new ab2(this, (byte) 4));
        this.R.addView(this.T, sye.o(-1, -2));
        this.U = new grb(12, this.resourceProvider, context);
        if (this.b0 && !oe2.n0(this.Y)) {
            this.U.setText(qf6.M0(2131745773, null));
        } else {
            this.U.setText(qf6.M0(2131745772, null));
        }
        this.R.addView(this.U, sye.o(-1, -2));
        String K = oe2.K(this.Y, true);
        if (!this.W && K != null) {
            this.n0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.n0 = false;
        }
        h0();
        return this.fragmentView;
    }

    public final void d0(boolean z) {
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.a0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new r91((byte) 3, this, z)), this.classGuid);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                h0();
            }
        } else if (i == es7.y1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                so5 so5Var = this.parentLayout;
                if (so5Var != null && so5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void e0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        pl.f3(this.r0, 200L);
        if (getParentActivity() != null) {
            String K = oe2.K(this.Y, true);
            if (!this.W) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        pl.B3(this.h);
                        g0(false);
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
                if (!oe2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new jj7(this) {
                        public final kb2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            kb2 kb2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        kb2Var.a0 = j;
                                        kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j));
                                        kb2Var.e0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        kb2Var.a0 = j;
                                        kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j));
                                        kb2Var.e0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        kb2Var.a0 = j;
                                        kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j));
                                        ah7 messagesController = kb2Var.getMessagesController();
                                        long j2 = -kb2Var.a0;
                                        TLRPC.Chat chat = kb2Var.Y;
                                        boolean z2 = kb2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.s5(j2, 0, z2, null);
                                        kb2Var.e0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                ah7 messagesController = getMessagesController();
                long j = this.a0;
                xa2 xa2Var = new xa2(this, (byte) 1);
                xa2 xa2Var2 = new xa2(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = str;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new yd7(messagesController, j, str, xa2Var, this, tL_channels_updateUsername, xa2Var2), 64);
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
                        tL_channels_deactivateAllUsernames.channel = ah7.i1(this.Y);
                        getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new wa2(this, (byte) 2));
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
                    if (!oe2.T(chat)) {
                        g0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new jj7(this) {
                            public final kb2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                kb2 kb2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            kb2Var.a0 = j2;
                                            kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            kb2Var.e0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            kb2Var.a0 = j2;
                                            kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            kb2Var.e0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            kb2Var.a0 = j2;
                                            kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            ah7 messagesController2 = kb2Var.getMessagesController();
                                            long j22 = -kb2Var.a0;
                                            TLRPC.Chat chat2 = kb2Var.Y;
                                            boolean z22 = kb2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.s5(j22, 0, z22, null);
                                            kb2Var.e0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    ah7 messagesController2 = getMessagesController();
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
                    if (!this.b0 && !oe2.T(this.Y)) {
                        gb2 gb2Var = this.V;
                        if (gb2Var.f || gb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new jj7(this) {
                                public final kb2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    kb2 kb2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                kb2Var.a0 = j22;
                                                kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                kb2Var.e0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                kb2Var.a0 = j22;
                                                kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                kb2Var.e0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                kb2Var.a0 = j22;
                                                kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                ah7 messagesController22 = kb2Var.getMessagesController();
                                                long j222 = -kb2Var.a0;
                                                TLRPC.Chat chat22 = kb2Var.Y;
                                                boolean z22 = kb2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.s5(j222, 0, z22, null);
                                                kb2Var.e0();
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
                        ah7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new ga5(messagesController3, null, null, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        ah7 messagesController4 = getMessagesController();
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

    public final void f0() {
        if (getParentActivity() == null) {
            return;
        }
        k86 k86Var = new k86(2, this.currentAccount, null, getParentActivity(), this);
        k86Var.m2 = this.b0;
        k86Var.y2 = new xa2(this, (byte) 0);
        showDialog(k86Var);
    }

    public final void g0(boolean z) {
        if (!z) {
            pl.r(this.r0);
        }
        era eraVar = this.r;
        if (eraVar != null) {
            eraVar.b(z);
        }
    }

    @Override
    public final y3a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = wtb.i6;
        arrayList.add(new wub((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub((View) null, 4, new Class[]{osb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = wtb.d6;
        arrayList.add(new wub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.T, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.M6));
        arrayList.add(new wub(this.T, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.N6));
        arrayList.add(new wub(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.h0, 0, new Class[]{ve6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, wtb.h6));
        arrayList.add(new wub(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        return arrayList;
    }

    public final void h0() {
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
            this.d.setText(qf6.M0(2131752506, null));
            grb grbVar = this.d;
            int i9 = wtb.p7;
            grbVar.setTag(Integer.valueOf(i9));
            uub.X(this.d.getTextView(), i9, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z = this.e0;
            ve6 ve6Var = this.h0;
            if (z) {
                ve6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                ve6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            grb grbVar2 = this.d;
            int i10 = wtb.B6;
            grbVar2.setTag(Integer.valueOf(i10));
            uub.X(this.d.getTextView(), i10, null);
            boolean z2 = this.o0;
            fia fiaVar = this.K;
            if (z2) {
                fiaVar.setVisibility(8);
            } else {
                fiaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z3 = this.b0;
            grb grbVar3 = this.d;
            boolean z4 = this.W;
            if (z3) {
                if (z4) {
                    i6 = 2131752289;
                } else {
                    i6 = 2131752224;
                }
                grbVar3.setText(qf6.M0(i6, null));
                hj5 hj5Var = this.e;
                if (this.W) {
                    M02 = qf6.M0(2131752367, null);
                } else {
                    M02 = qf6.M0(2131752349, null);
                }
                hj5Var.setText(M02);
            } else {
                if (z4) {
                    i = 2131748382;
                } else {
                    i = 2131748379;
                }
                grbVar3.setText(qf6.M0(i, null));
                hj5 hj5Var2 = this.e;
                if (this.W) {
                    M0 = qf6.M0(2131752367, null);
                } else {
                    M0 = qf6.M0(2131752349, null);
                }
                hj5Var2.setText(M0);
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
                M = pl.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            h96 h96Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            h96Var.setLink(str);
            this.H.c(this.m0, this.a0);
            eb2 eb2Var = this.h;
            if (!this.W && eb2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            eb2Var.setVisibility(i4);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.a0));
            grb grbVar4 = this.J;
            if (N0 != null && N0.paid_media_allowed && oe2.V(M03)) {
                i5 = 2131748436;
            } else {
                i5 = 2131748437;
            }
            grbVar4.setText(qf6.M0(i5, null));
        }
        boolean z5 = true;
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        gb2 gb2Var = this.V;
        if (gb2Var != null) {
            if (this.b0 && !this.W) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            gb2Var.setVisibility(i7);
            gb2 gb2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            if (chatFull == null || chatFull.linked_chat_id == 0 || this.b0) {
                z5 = false;
            }
            gb2Var2.c(z5);
        }
        jb2 jb2Var = this.L;
        if (jb2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i8 = 0;
            }
            jb2Var.setVisibility(i8);
        }
        b0();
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
            pl.G3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kb2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.T);
        getNotificationCenter().n(this, es7.y1);
        pl.A2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        pl.X2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.m0 = tL_chatInviteExported;
            h96 h96Var = this.H;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            h96Var.setLink(str);
            this.H.c(this.m0, this.a0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            ve6 ve6Var = this.h0;
            if (ve6Var != null && ve6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(wtb.w0(null, wtb.h6, false));
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
            yw5 yw5Var = this.q0;
            if (yw5Var != null) {
                yw5Var.updateColors();
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
