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
public final class rb2 extends e implements nu7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public bb6 H;
    public btb I;
    public rtb J;
    public mka K;
    public qb2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public ag1 P;
    public ArrayList Q;
    public LinearLayout R;
    public yk5 S;
    public ftb T;
    public rtb U;
    public nb2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public jb2 a;
    public long a0;
    public n7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public rtb d;
    public boolean d0;
    public yk5 e;
    public boolean e0;
    public yk5 f;
    public mka f0;
    public ArrayList g0;
    public lb2 h;
    public og6 h0;
    public int i0;
    public String j0;
    public gz1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public ny5 q0;
    public tta r;
    public eb2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public fa9 w;
    public fa9 x;
    public LinearLayout y;

    public static ewb a0(rb2 rb2Var) {
        return rb2Var.resourceProvider;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.J6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.h7));
        hashSet.add(Integer.valueOf(jwb.g7));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.w6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
    }

    public final void c0() {
        boolean z;
        tta ttaVar = this.r;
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
            ttaVar.a(z, true);
        }
        z = true;
        ttaVar.a(z, true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ib2(this, context));
        this.r = this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new jb2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, b1f.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.o0;
        if (z2) {
            this.simpleActionBar.setTitle(jh6.M0(2131743504, null));
        } else {
            boolean z3 = this.b0;
            qta qtaVar = this.simpleActionBar;
            if (z3) {
                qtaVar.setTitle(jh6.M0(2131752257, null));
            } else {
                qtaVar.setTitle(jh6.M0(2131749130, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, b1f.o(-1, -2));
        yk5 yk5Var = new yk5(context, 23);
        this.f = yk5Var;
        yk5Var.setHeight(46);
        boolean z4 = this.b0;
        yk5 yk5Var2 = this.f;
        if (z4) {
            yk5Var2.setText(jh6.M0(2131752235, null));
        } else {
            yk5Var2.setText(jh6.M0(2131749121, null));
        }
        this.s.addView(this.f);
        fa9 fa9Var = new fa9(context, false);
        this.x = fa9Var;
        if (this.b0) {
            fa9Var.b(jh6.M0(2131752293, null), jh6.M0(2131752292, null), false, this.W);
        } else {
            fa9Var.b(jh6.M0(2131748368, null), jh6.M0(2131748367, null), false, this.W);
        }
        this.s.addView(this.x, b1f.o(-1, -2));
        this.x.setOnClickListener(new hb2(this, (byte) 1));
        fa9 fa9Var2 = new fa9(context, false);
        this.w = fa9Var2;
        if (this.b0) {
            fa9Var2.b(jh6.M0(2131752282, null), jh6.M0(2131752279, null), false, !this.W);
        } else {
            fa9Var2.b(jh6.M0(2131748365, null), jh6.M0(2131748364, null), false, !this.W);
        }
        this.s.addView(this.w, b1f.o(-1, -2));
        this.w.setOnClickListener(new hb2(this, (byte) 2));
        mka mkaVar = new mka(context, (gp9) null);
        this.K = mkaVar;
        this.n.addView(mkaVar, b1f.o(-1, -2));
        if (z2) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, b1f.o(-1, -2));
        yk5 yk5Var3 = new yk5(context, 23);
        this.e = yk5Var3;
        this.E.addView(yk5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, b1f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().P2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = jwb.H6;
        hxb.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = jwb.G6;
        hxb.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, b1f.o(-2, 36));
        n7 n7Var = new n7((byte) 1, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        hxb.D(this.b, i4, null);
        hxb.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(jh6.M0(2131752225, null));
        hxb.v(this.b, i5, null);
        this.b.setCursorSize(am.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, b1f.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 10));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, b1f.o(-1, -2));
        bb6 bb6Var = new bb6(context, this, null, true, ve2.T(this.Y));
        this.H = bb6Var;
        bb6Var.setDelegate(new kb2(this, context));
        this.H.e(0, null, false);
        this.G.addView(this.H);
        lb2 lb2Var = new lb2(this, context, this.resourceProvider);
        this.h = lb2Var;
        lb2Var.setBottomPadding(6);
        this.n.addView(this.h, b1f.o(-2, -2));
        rtb rtbVar = new rtb(12, this.resourceProvider, context);
        this.d = rtbVar;
        rtbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, b1f.o(-1, -2));
        og6 og6Var = new og6(context);
        this.h0 = og6Var;
        this.n.addView(og6Var, b1f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, b1f.o(-1, -2));
        mka mkaVar2 = new mka(context, (gp9) null);
        this.f0 = mkaVar2;
        this.n.addView(mkaVar2, b1f.o(-1, -2));
        u1 u1Var = this.n;
        qb2 qb2Var = new qb2(this, context);
        this.L = qb2Var;
        u1Var.addView(qb2Var, b1f.o(-1, -2));
        qb2 qb2Var2 = this.L;
        if (!this.W && !this.O.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        qb2Var2.setVisibility(i);
        btb btbVar = new btb(context);
        this.I = btbVar;
        btbVar.o(2131232214, jh6.M0(2131748422, null), false);
        this.I.setOnClickListener(new hb2(this, (byte) 3));
        this.n.addView(this.I, b1f.o(-1, -2));
        rtb rtbVar2 = new rtb(12, this.resourceProvider, context);
        this.J = rtbVar2;
        this.n.addView(rtbVar2, b1f.o(-1, -2));
        nb2 nb2Var = new nb2(this, context, this.Y, context);
        this.V = nb2Var;
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.b0) {
            z = true;
        } else {
            z = false;
        }
        nb2Var.c(z);
        nb2 nb2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        rtb rtbVar3 = nb2Var2.e;
        boolean V = ve2.V(nb2Var2.n);
        boolean t0 = ve2.t0(nb2Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + fi3.q(li7.s1(djc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752261;
            } else if (t0) {
                i3 = 2131749132;
            } else {
                i3 = 2131749135;
            }
            rtbVar3.setText(am.P2(jh6.a0(null, null, i3, str), jwb.Xl, null, new ti5(chatFull2, this, (byte) 19), false));
        } else {
            if (V) {
                i2 = 2131752262;
            } else if (t0) {
                i2 = 2131749133;
            } else {
                i2 = 2131749136;
            }
            rtbVar3.setText(jh6.M0(i2, null));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        yk5 yk5Var4 = new yk5(context, 23);
        this.S = yk5Var4;
        yk5Var4.setHeight(46);
        this.S.setText(jh6.M0(2131745519, null));
        this.R.addView(this.S, b1f.o(-1, -2));
        ftb ftbVar = new ftb(context);
        this.T = ftbVar;
        ftbVar.f(jh6.M0(2131745717, null), this.c0, false);
        this.T.setOnClickListener(new hb2(this, (byte) 4));
        this.R.addView(this.T, b1f.o(-1, -2));
        this.U = new rtb(12, this.resourceProvider, context);
        if (this.b0 && !ve2.n0(this.Y)) {
            this.U.setText(jh6.M0(2131745716, null));
        } else {
            this.U.setText(jh6.M0(2131745715, null));
        }
        this.R.addView(this.U, b1f.o(-1, -2));
        String K = ve2.K(this.Y, true);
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
        gz1 gz1Var = this.k0;
        if (gz1Var != null) {
            am.r(gz1Var);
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
                        lb2 lb2Var = this.h;
                        if (z) {
                            lb2Var.setText(jh6.M0(2131748632, null));
                        } else {
                            lb2Var.setText(jh6.M0(2131748631, null));
                        }
                        this.h.setTextColorByKey(jwb.p7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(jh6.M0(2131748636, null));
                        this.h.setTextColorByKey(jwb.p7);
                        return;
                    }
                }
            } else {
                this.h.setText(jh6.M0(2131748636, null));
                this.h.setTextColorByKey(jwb.p7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            lb2 lb2Var2 = this.h;
            if (length > 32) {
                lb2Var2.setText(jh6.M0(2131748635, null));
                this.h.setTextColorByKey(jwb.p7);
                return;
            }
            lb2Var2.setText(jh6.M0(2131748649, null));
            this.h.setTextColorByKey(jwb.F6);
            this.j0 = str;
            gz1 gz1Var2 = new gz1(this, str, (byte) 27);
            this.k0 = gz1Var2;
            am.g3(gz1Var2, 300L);
            return;
        }
        boolean z2 = this.b0;
        lb2 lb2Var3 = this.h;
        if (z2) {
            lb2Var3.setText(jh6.M0(2131748634, null));
        } else {
            lb2Var3.setText(jh6.M0(2131748633, null));
        }
        this.h.setTextColorByKey(jwb.p7);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                i0();
            }
        } else if (i == ru7.A1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                iq5 iq5Var = this.parentLayout;
                if (iq5Var != null && iq5Var.getLastFragment() == this) {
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
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new ca1((byte) 3, this, z)), this.classGuid);
    }

    public final void f0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        am.g3(this.r0, 200L);
        if (getParentActivity() != null) {
            String K = ve2.K(this.Y, true);
            if (!this.W) {
                n7 n7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(n7Var.getText().toString()) : n7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        am.C3(this.h);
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
                if (!ve2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new tk7(this) {
                        public final rb2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            rb2 rb2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        rb2Var.a0 = j;
                                        rb2Var.Y = rb2Var.getMessagesController().M0(Long.valueOf(j));
                                        rb2Var.f0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        rb2Var.a0 = j;
                                        rb2Var.Y = rb2Var.getMessagesController().M0(Long.valueOf(j));
                                        rb2Var.f0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        rb2Var.a0 = j;
                                        rb2Var.Y = rb2Var.getMessagesController().M0(Long.valueOf(j));
                                        li7 messagesController = rb2Var.getMessagesController();
                                        long j2 = -rb2Var.a0;
                                        TLRPC.Chat chat = rb2Var.Y;
                                        boolean z2 = rb2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.s5(j2, 0, z2, null);
                                        rb2Var.f0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                li7 messagesController = getMessagesController();
                long j = this.a0;
                eb2 eb2Var = new eb2(this, (byte) 1);
                eb2 eb2Var2 = new eb2(this, (byte) 2);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = str;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new lf7(messagesController, j, str, eb2Var, this, tL_channels_updateUsername, eb2Var2), 64);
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
                        tL_channels_deactivateAllUsernames.channel = li7.i1(this.Y);
                        getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new db2(this, (byte) 2));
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
                    if (!ve2.T(chat)) {
                        h0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new tk7(this) {
                            public final rb2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                rb2 rb2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            rb2Var.a0 = j2;
                                            rb2Var.Y = rb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            rb2Var.f0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            rb2Var.a0 = j2;
                                            rb2Var.Y = rb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            rb2Var.f0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            rb2Var.a0 = j2;
                                            rb2Var.Y = rb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            li7 messagesController2 = rb2Var.getMessagesController();
                                            long j22 = -rb2Var.a0;
                                            TLRPC.Chat chat2 = rb2Var.Y;
                                            boolean z22 = rb2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.s5(j22, 0, z22, null);
                                            rb2Var.f0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    li7 messagesController2 = getMessagesController();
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
                    if (!this.b0 && !ve2.T(this.Y)) {
                        nb2 nb2Var = this.V;
                        if (nb2Var.f || nb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new tk7(this) {
                                public final rb2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    rb2 rb2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                rb2Var.a0 = j22;
                                                rb2Var.Y = rb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                rb2Var.f0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                rb2Var.a0 = j22;
                                                rb2Var.Y = rb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                rb2Var.f0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                rb2Var.a0 = j22;
                                                rb2Var.Y = rb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                li7 messagesController22 = rb2Var.getMessagesController();
                                                long j222 = -rb2Var.a0;
                                                TLRPC.Chat chat22 = rb2Var.Y;
                                                boolean z22 = rb2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.s5(j222, 0, z22, null);
                                                rb2Var.f0();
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
                        li7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new zb5(messagesController3, null, null, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        li7 messagesController4 = getMessagesController();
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
        da6 da6Var = new da6(2, this.currentAccount, null, getParentActivity(), this);
        da6Var.m2 = this.b0;
        da6Var.y2 = new eb2(this, (byte) 0);
        showDialog(da6Var);
    }

    @Override
    public final c6a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = jwb.i6;
        arrayList.add(new jxb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb((View) null, 4, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.p7));
        arrayList.add(new jxb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = jwb.d6;
        arrayList.add(new jxb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.T, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.M6));
        arrayList.add(new jxb(this.T, 0, new Class[]{ftb.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, jwb.N6));
        arrayList.add(new jxb(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.h0, 0, new Class[]{og6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ixb) null, jwb.h6));
        arrayList.add(new jxb(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        return arrayList;
    }

    public final void h0(boolean z) {
        if (!z) {
            am.r(this.r0);
        }
        tta ttaVar = this.r;
        if (ttaVar != null) {
            ttaVar.b(z);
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
            this.d.setText(jh6.M0(2131752508, null));
            rtb rtbVar = this.d;
            int i9 = jwb.p7;
            rtbVar.setTag(Integer.valueOf(i9));
            hxb.X(this.d.getTextView(), i9, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z = this.e0;
            og6 og6Var = this.h0;
            if (z) {
                og6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                og6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            rtb rtbVar2 = this.d;
            int i10 = jwb.B6;
            rtbVar2.setTag(Integer.valueOf(i10));
            hxb.X(this.d.getTextView(), i10, null);
            boolean z2 = this.o0;
            mka mkaVar = this.K;
            if (z2) {
                mkaVar.setVisibility(8);
            } else {
                mkaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z3 = this.b0;
            rtb rtbVar3 = this.d;
            boolean z4 = this.W;
            if (z3) {
                if (z4) {
                    i6 = 2131752291;
                } else {
                    i6 = 2131752226;
                }
                rtbVar3.setText(jh6.M0(i6, null));
                yk5 yk5Var = this.e;
                if (this.W) {
                    M02 = jh6.M0(2131752369, null);
                } else {
                    M02 = jh6.M0(2131752351, null);
                }
                yk5Var.setText(M02);
            } else {
                if (z4) {
                    i = 2131748366;
                } else {
                    i = 2131748363;
                }
                rtbVar3.setText(jh6.M0(i, null));
                yk5 yk5Var2 = this.e;
                if (this.W) {
                    M0 = jh6.M0(2131752369, null);
                } else {
                    M0 = jh6.M0(2131752351, null);
                }
                yk5Var2.setText(M0);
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
                M = am.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            bb6 bb6Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            bb6Var.setLink(str);
            this.H.c(this.m0, this.a0);
            lb2 lb2Var = this.h;
            if (!this.W && lb2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            lb2Var.setVisibility(i4);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.a0));
            rtb rtbVar4 = this.J;
            if (N0 != null && N0.paid_media_allowed && ve2.V(M03)) {
                i5 = 2131748420;
            } else {
                i5 = 2131748421;
            }
            rtbVar4.setText(jh6.M0(i5, null));
        }
        boolean z5 = true;
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        nb2 nb2Var = this.V;
        if (nb2Var != null) {
            if (this.b0 && !this.W) {
                i7 = 8;
            } else {
                i7 = 0;
            }
            nb2Var.setVisibility(i7);
            nb2 nb2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            if (chatFull == null || chatFull.linked_chat_id == 0 || this.b0) {
                z5 = false;
            }
            nb2Var2.c(z5);
        }
        qb2 qb2Var = this.L;
        if (qb2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i8 = 0;
            }
            qb2Var.setVisibility(i8);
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
            am.H3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rb2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ru7.V);
        getNotificationCenter().n(this, ru7.A1);
        am.B2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        am.Y2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.m0 = tL_chatInviteExported;
            bb6 bb6Var = this.H;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            bb6Var.setLink(str);
            this.H.c(this.m0, this.a0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            og6 og6Var = this.h0;
            if (og6Var != null && og6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(jwb.x0(null, jwb.h6, false));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof mb) {
                        mb mbVar = (mb) childAt;
                        mbVar.d.p(mbVar.f);
                        mbVar.a.invalidate();
                    }
                }
            }
            ny5 ny5Var = this.q0;
            if (ny5Var != null) {
                ny5Var.updateColors();
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
