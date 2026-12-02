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
public final class jb2 extends e implements as7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public g96 H;
    public qqb I;
    public grb J;
    public fia K;
    public ib2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public sf1 P;
    public ArrayList Q;
    public LinearLayout R;
    public gj5 S;
    public uqb T;
    public grb U;
    public fb2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public bb2 a;
    public long a0;
    public l7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public grb d;
    public boolean d0;
    public gj5 e;
    public boolean e0;
    public gj5 f;
    public fia f0;
    public ArrayList g0;
    public db2 h;
    public ue6 h0;
    public int i0;
    public String j0;
    public fz1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public xw5 q0;
    public era r;
    public wa2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public r79 w;
    public r79 x;
    public LinearLayout y;

    public static stb Z(jb2 jb2Var) {
        return jb2Var.resourceProvider;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.m6));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.J6));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.h7));
        hashSet.add(Integer.valueOf(xtb.g7));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.w6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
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
        fz1 fz1Var = this.k0;
        if (fz1Var != null) {
            ol.r(fz1Var);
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
                        db2 db2Var = this.h;
                        if (z) {
                            db2Var.setText(pf6.M0(2131748648, null));
                        } else {
                            db2Var.setText(pf6.M0(2131748647, null));
                        }
                        this.h.setTextColorByKey(xtb.p7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(pf6.M0(2131748652, null));
                        this.h.setTextColorByKey(xtb.p7);
                        return;
                    }
                }
            } else {
                this.h.setText(pf6.M0(2131748652, null));
                this.h.setTextColorByKey(xtb.p7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            db2 db2Var2 = this.h;
            if (length > 32) {
                db2Var2.setText(pf6.M0(2131748651, null));
                this.h.setTextColorByKey(xtb.p7);
                return;
            }
            db2Var2.setText(pf6.M0(2131748665, null));
            this.h.setTextColorByKey(xtb.F6);
            this.j0 = str;
            fz1 fz1Var2 = new fz1(this, str, (byte) 26);
            this.k0 = fz1Var2;
            ol.e3(fz1Var2, 300L);
            return;
        }
        boolean z2 = this.b0;
        db2 db2Var3 = this.h;
        if (z2) {
            db2Var3.setText(pf6.M0(2131748650, null));
        } else {
            db2Var3.setText(pf6.M0(2131748649, null));
        }
        this.h.setTextColorByKey(xtb.p7);
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ab2(this, context));
        this.r = this.simpleActionBar.B(1, pf6.M0(2131745661, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new bb2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, tye.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.o0;
        if (z2) {
            this.simpleActionBar.setTitle(pf6.M0(2131743571, null));
        } else {
            boolean z3 = this.b0;
            bra braVar = this.simpleActionBar;
            if (z3) {
                braVar.setTitle(pf6.M0(2131752255, null));
            } else {
                braVar.setTitle(pf6.M0(2131749146, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, tye.o(-1, -2));
        gj5 gj5Var = new gj5(context, 23);
        this.f = gj5Var;
        gj5Var.setHeight(46);
        boolean z4 = this.b0;
        gj5 gj5Var2 = this.f;
        if (z4) {
            gj5Var2.setText(pf6.M0(2131752233, null));
        } else {
            gj5Var2.setText(pf6.M0(2131749137, null));
        }
        this.s.addView(this.f);
        r79 r79Var = new r79(context, false);
        this.x = r79Var;
        if (this.b0) {
            r79Var.b(pf6.M0(2131752291, null), pf6.M0(2131752290, null), false, this.W);
        } else {
            r79Var.b(pf6.M0(2131748384, null), pf6.M0(2131748383, null), false, this.W);
        }
        this.s.addView(this.x, tye.o(-1, -2));
        this.x.setOnClickListener(new za2(this, (byte) 1));
        r79 r79Var2 = new r79(context, false);
        this.w = r79Var2;
        if (this.b0) {
            r79Var2.b(pf6.M0(2131752280, null), pf6.M0(2131752277, null), false, !this.W);
        } else {
            r79Var2.b(pf6.M0(2131748381, null), pf6.M0(2131748380, null), false, !this.W);
        }
        this.s.addView(this.w, tye.o(-1, -2));
        this.w.setOnClickListener(new za2(this, (byte) 2));
        fia fiaVar = new fia(context, (dn9) null);
        this.K = fiaVar;
        this.n.addView(fiaVar, tye.o(-1, -2));
        if (z2) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, tye.o(-1, -2));
        gj5 gj5Var3 = new gj5(context, 23);
        this.e = gj5Var3;
        this.E.addView(gj5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, tye.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().N2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = xtb.H6;
        vub.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = xtb.G6;
        vub.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, tye.o(-2, 36));
        l7 l7Var = new l7((byte) 1, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        vub.D(this.b, i4, null);
        vub.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(pf6.M0(2131752223, null));
        vub.v(this.b, i5, null);
        this.b.setCursorSize(ol.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, tye.o(-1, 36));
        this.b.addTextChangedListener(new b7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, tye.o(-1, -2));
        g96 g96Var = new g96(context, this, null, true, ne2.T(this.Y));
        this.H = g96Var;
        g96Var.setDelegate(new cb2(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        db2 db2Var = new db2(this, context, this.resourceProvider);
        this.h = db2Var;
        db2Var.setBottomPadding(6);
        this.n.addView(this.h, tye.o(-2, -2));
        grb grbVar = new grb(12, this.resourceProvider, context);
        this.d = grbVar;
        grbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, tye.o(-1, -2));
        ue6 ue6Var = new ue6(context);
        this.h0 = ue6Var;
        this.n.addView(ue6Var, tye.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, tye.o(-1, -2));
        fia fiaVar2 = new fia(context, (dn9) null);
        this.f0 = fiaVar2;
        this.n.addView(fiaVar2, tye.o(-1, -2));
        u1 u1Var = this.n;
        ib2 ib2Var = new ib2(this, context);
        this.L = ib2Var;
        u1Var.addView(ib2Var, tye.o(-1, -2));
        ib2 ib2Var2 = this.L;
        if (!this.W && !this.O.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        ib2Var2.setVisibility(i);
        qqb qqbVar = new qqb(context);
        this.I = qqbVar;
        qqbVar.o(2131232212, pf6.M0(2131748438, null), false);
        this.I.setOnClickListener(new za2(this, (byte) 3));
        this.n.addView(this.I, tye.o(-1, -2));
        grb grbVar2 = new grb(12, this.resourceProvider, context);
        this.J = grbVar2;
        this.n.addView(grbVar2, tye.o(-1, -2));
        fb2 fb2Var = new fb2(this, context, this.Y, context);
        this.V = fb2Var;
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.b0) {
            z = true;
        } else {
            z = false;
        }
        fb2Var.c(z);
        fb2 fb2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        grb grbVar3 = fb2Var2.e;
        boolean V = ne2.V(fb2Var2.n);
        boolean t0 = ne2.t0(fb2Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + uh3.q(zg7.s1(ygc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752259;
            } else if (t0) {
                i3 = 2131749148;
            } else {
                i3 = 2131749151;
            }
            grbVar3.setText(ol.N2(pf6.a0(null, null, i3, str), xtb.Zl, null, new ok5(chatFull2, this, (byte) 14), false));
        } else {
            if (V) {
                i2 = 2131752260;
            } else if (t0) {
                i2 = 2131749149;
            } else {
                i2 = 2131749152;
            }
            grbVar3.setText(pf6.M0(i2, null));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        gj5 gj5Var4 = new gj5(context, 23);
        this.S = gj5Var4;
        gj5Var4.setHeight(46);
        this.S.setText(pf6.M0(2131745578, null));
        this.R.addView(this.S, tye.o(-1, -2));
        uqb uqbVar = new uqb(context);
        this.T = uqbVar;
        uqbVar.f(pf6.M0(2131745776, null), this.c0, false);
        this.T.setOnClickListener(new za2(this, (byte) 4));
        this.R.addView(this.T, tye.o(-1, -2));
        this.U = new grb(12, this.resourceProvider, context);
        if (this.b0 && !ne2.n0(this.Y)) {
            this.U.setText(pf6.M0(2131745775, null));
        } else {
            this.U.setText(pf6.M0(2131745774, null));
        }
        this.R.addView(this.U, tye.o(-1, -2));
        String K = ne2.K(this.Y, true);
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
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new q91((byte) 3, this, z)), this.classGuid);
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
                ro5 ro5Var = this.parentLayout;
                if (ro5Var != null && ro5Var.getLastFragment() == this) {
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
        ol.e3(this.r0, 200L);
        if (getParentActivity() != null) {
            String K = ne2.K(this.Y, true);
            if (!this.W) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        ol.A3(this.h);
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
                if (!ne2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new jj7(this) {
                        public final jb2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            jb2 jb2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        jb2Var.a0 = j;
                                        jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j));
                                        jb2Var.e0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        jb2Var.a0 = j;
                                        jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j));
                                        jb2Var.e0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        jb2Var.a0 = j;
                                        jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j));
                                        zg7 messagesController = jb2Var.getMessagesController();
                                        long j2 = -jb2Var.a0;
                                        TLRPC.Chat chat = jb2Var.Y;
                                        boolean z2 = jb2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.q5(j2, 0, z2, null);
                                        jb2Var.e0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                zg7 messagesController = getMessagesController();
                long j = this.a0;
                wa2 wa2Var = new wa2(this, (byte) 1);
                wa2 wa2Var2 = new wa2(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = str;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new yd7(messagesController, j, str, wa2Var, this, tL_channels_updateUsername, wa2Var2), 64);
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
                        tL_channels_deactivateAllUsernames.channel = zg7.i1(this.Y);
                        getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new va2(this, (byte) 2));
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
                    if (!ne2.T(chat)) {
                        g0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new jj7(this) {
                            public final jb2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                jb2 jb2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            jb2Var.a0 = j2;
                                            jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            jb2Var.e0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            jb2Var.a0 = j2;
                                            jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            jb2Var.e0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            jb2Var.a0 = j2;
                                            jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            zg7 messagesController2 = jb2Var.getMessagesController();
                                            long j22 = -jb2Var.a0;
                                            TLRPC.Chat chat2 = jb2Var.Y;
                                            boolean z22 = jb2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.q5(j22, 0, z22, null);
                                            jb2Var.e0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    zg7 messagesController2 = getMessagesController();
                    long j2 = -this.a0;
                    TLRPC.Chat chat2 = this.Y;
                    boolean z3 = this.c0;
                    chat2.noforwards = z3;
                    messagesController2.q5(j2, 0, z3, null);
                }
                if (this.V != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.b0 && !ne2.T(this.Y)) {
                        fb2 fb2Var = this.V;
                        if (fb2Var.f || fb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new jj7(this) {
                                public final jb2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    jb2 jb2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                jb2Var.a0 = j22;
                                                jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                jb2Var.e0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                jb2Var.a0 = j22;
                                                jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                jb2Var.e0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                jb2Var.a0 = j22;
                                                jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                zg7 messagesController22 = jb2Var.getMessagesController();
                                                long j222 = -jb2Var.a0;
                                                TLRPC.Chat chat22 = jb2Var.Y;
                                                boolean z22 = jb2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.q5(j222, 0, z22, null);
                                                jb2Var.e0();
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
                        zg7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new fa5(messagesController3, null, null, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        zg7 messagesController4 = getMessagesController();
                        long j4 = this.a0;
                        TLRPC.Chat chat4 = this.Y;
                        boolean z5 = this.V.h;
                        chat4.join_request = z5;
                        messagesController4.p5(j4, 0L, z5, this.X, false, null, null);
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
        j86 j86Var = new j86(2, this.currentAccount, null, getParentActivity(), this);
        j86Var.m2 = this.b0;
        j86Var.y2 = new wa2(this, (byte) 0);
        showDialog(j86Var);
    }

    public final void g0(boolean z) {
        if (!z) {
            ol.r(this.r0);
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
        int i = xtb.i6;
        arrayList.add(new xub((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub((View) null, 4, new Class[]{osb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.p7));
        arrayList.add(new xub((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = xtb.d6;
        arrayList.add(new xub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.T, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.M6));
        arrayList.add(new xub(this.T, 0, new Class[]{uqb.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, xtb.N6));
        arrayList.add(new xub(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.h0, 0, new Class[]{ue6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wub) null, xtb.h6));
        arrayList.add(new xub(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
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
            this.d.setText(pf6.M0(2131752506, null));
            grb grbVar = this.d;
            int i9 = xtb.p7;
            grbVar.setTag(Integer.valueOf(i9));
            vub.X(this.d.getTextView(), i9, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z = this.e0;
            ue6 ue6Var = this.h0;
            if (z) {
                ue6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                ue6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            grb grbVar2 = this.d;
            int i10 = xtb.B6;
            grbVar2.setTag(Integer.valueOf(i10));
            vub.X(this.d.getTextView(), i10, null);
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
                grbVar3.setText(pf6.M0(i6, null));
                gj5 gj5Var = this.e;
                if (this.W) {
                    M02 = pf6.M0(2131752367, null);
                } else {
                    M02 = pf6.M0(2131752349, null);
                }
                gj5Var.setText(M02);
            } else {
                if (z4) {
                    i = 2131748382;
                } else {
                    i = 2131748379;
                }
                grbVar3.setText(pf6.M0(i, null));
                gj5 gj5Var2 = this.e;
                if (this.W) {
                    M0 = pf6.M0(2131752367, null);
                } else {
                    M0 = pf6.M0(2131752349, null);
                }
                gj5Var2.setText(M0);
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
                M = ol.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            g96 g96Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            g96Var.setLink(str);
            this.H.c(this.m0, this.a0);
            db2 db2Var = this.h;
            if (!this.W && db2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            db2Var.setVisibility(i4);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.a0));
            grb grbVar4 = this.J;
            if (N0 != null && N0.paid_media_allowed && ne2.V(M03)) {
                i5 = 2131748436;
            } else {
                i5 = 2131748437;
            }
            grbVar4.setText(pf6.M0(i5, null));
        }
        boolean z5 = true;
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        fb2 fb2Var = this.V;
        if (fb2Var != null) {
            if (this.b0 && !this.W) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            fb2Var.setVisibility(i7);
            fb2 fb2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            if (chatFull == null || chatFull.linked_chat_id == 0 || this.b0) {
                z5 = false;
            }
            fb2Var2.c(z5);
        }
        ib2 ib2Var = this.L;
        if (ib2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i8 = 0;
            }
            ib2Var.setVisibility(i8);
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
            ol.F3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jb2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.T);
        getNotificationCenter().n(this, es7.y1);
        ol.z2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        ol.W2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.m0 = tL_chatInviteExported;
            g96 g96Var = this.H;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            g96Var.setLink(str);
            this.H.c(this.m0, this.a0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            ue6 ue6Var = this.h0;
            if (ue6Var != null && ue6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(xtb.w0(null, xtb.h6, false));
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
            xw5 xw5Var = this.q0;
            if (xw5Var != null) {
                xw5Var.updateColors();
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
