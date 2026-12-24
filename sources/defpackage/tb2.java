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
import org.telegram.tlgen.TLMethod_channels_deactivateAllUsernames;
import org.telegram.tlgen.TLMethod_channels_toggleJoinToSend;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class tb2 extends e implements tw7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public oc6 H;
    public gxb I;
    public wxb J;
    public aoa K;
    public sb2 L;
    public boolean M;
    public final ArrayList N;
    public final ArrayList O;
    public bg1 P;
    public final ArrayList Q;
    public LinearLayout R;
    public jm5 S;
    public kxb T;
    public wxb U;
    public pb2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public lb2 a;
    public long a0;
    public n7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public wxb d;
    public boolean d0;
    public jm5 e;
    public boolean e0;
    public jm5 f;
    public aoa f0;
    public final ArrayList g0;
    public nb2 h;
    public bi6 h0;
    public int i0;
    public String j0;
    public dz1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public final boolean o0;
    public final HashMap p0;
    public a06 q0;
    public gxa r;
    public boolean r0;
    public LinearLayout s;
    public final gb2 s0;
    public Boolean t0;
    public boolean u0;
    public id9 w;
    public id9 x;
    public LinearLayout y;

    public tb2(long j, boolean z) {
        super(null);
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.Q = new ArrayList();
        this.d0 = true;
        this.g0 = new ArrayList();
        this.p0 = new HashMap();
        this.s0 = new gb2(this, (byte) 5);
        this.u0 = false;
        this.a0 = j;
        this.o0 = z;
    }

    public static k0c Z(tb2 tb2Var) {
        return tb2Var.resourceProvider;
    }

    public static boolean e0(TLRPC.Chat chat) {
        ArrayList<TLRPC.TL_username> arrayList;
        if (chat != null && (arrayList = chat.usernames) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.TL_username tL_username = arrayList.get(i);
                i++;
                TLRPC.TL_username tL_username2 = tL_username;
                if (tL_username2 != null && !tL_username2.editable) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.D6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.b7));
        hashSet.add(Integer.valueOf(p0c.a7));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.q6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
    }

    public final void b0() {
        boolean z;
        gxa gxaVar = this.r;
        if (gxaVar == null) {
            return;
        }
        if (!this.W && this.b.length() <= 0) {
            z = false;
            ArrayList arrayList = this.O;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList.get(i);
                    if (tL_username == null || !tL_username.active || TextUtils.isEmpty(tL_username.username)) {
                    }
                }
            }
            gxaVar.a(z, true);
        }
        z = true;
        gxaVar.a(z, true);
    }

    public final void c0(String str) {
        if (str != null && str.length() > 0) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        dz1 dz1Var = this.k0;
        if (dz1Var != null) {
            bm.r(dz1Var);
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
                        nb2 nb2Var = this.h;
                        if (z) {
                            nb2Var.setText(wi6.M0(2131748574, null));
                        } else {
                            nb2Var.setText(wi6.M0(2131748573, null));
                        }
                        this.h.setTextColorByKey(p0c.j7);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.h.setText(wi6.M0(2131748578, null));
                        this.h.setTextColorByKey(p0c.j7);
                        return;
                    }
                }
            } else {
                this.h.setText(wi6.M0(2131748578, null));
                this.h.setTextColorByKey(p0c.j7);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            nb2 nb2Var2 = this.h;
            if (length > 32) {
                nb2Var2.setText(wi6.M0(2131748577, null));
                this.h.setTextColorByKey(p0c.j7);
                return;
            }
            nb2Var2.setText(wi6.M0(2131748591, null));
            this.h.setTextColorByKey(p0c.z6);
            this.j0 = str;
            dz1 dz1Var2 = new dz1(this, str, (byte) 25);
            this.k0 = dz1Var2;
            bm.h3(dz1Var2, 300L);
            return;
        }
        boolean z2 = this.b0;
        nb2 nb2Var3 = this.h;
        if (z2) {
            nb2Var3.setText(wi6.M0(2131748576, null));
        } else {
            nb2Var3.setText(wi6.M0(2131748575, null));
        }
        this.h.setTextColorByKey(p0c.j7);
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new kb2(this, context));
        if (!this.r0) {
            this.r = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        }
        this.n = new u1(context, (byte) 9);
        this.a = new lb2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, n6f.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z2 = this.r0;
        boolean z3 = this.o0;
        if (z2) {
            this.simpleActionBar.setTitle(wi6.M0(2131752404, null));
        } else if (z3) {
            this.simpleActionBar.setTitle(wi6.M0(2131743407, null));
        } else {
            boolean z4 = this.b0;
            dxa dxaVar = this.simpleActionBar;
            if (z4) {
                dxaVar.setTitle(wi6.M0(2131752254, null));
            } else {
                dxaVar.setTitle(wi6.M0(2131749072, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, n6f.o(-1, -2));
        jm5 jm5Var = new jm5(context, 23);
        this.f = jm5Var;
        jm5Var.setHeight(46);
        boolean z5 = this.b0;
        jm5 jm5Var2 = this.f;
        if (z5) {
            jm5Var2.setText(wi6.M0(2131752232, null));
        } else {
            jm5Var2.setText(wi6.M0(2131749063, null));
        }
        this.s.addView(this.f);
        id9 id9Var = new id9(context, false);
        this.x = id9Var;
        if (this.b0) {
            id9Var.b(wi6.M0(2131752290, null), wi6.M0(2131752289, null), false, this.W);
        } else {
            id9Var.b(wi6.M0(2131748310, null), wi6.M0(2131748309, null), false, this.W);
        }
        this.s.addView(this.x, n6f.o(-1, -2));
        this.x.setOnClickListener(new jb2(this, (byte) 1));
        id9 id9Var2 = new id9(context, false);
        this.w = id9Var2;
        if (this.b0) {
            id9Var2.b(wi6.M0(2131752279, null), wi6.M0(2131752276, null), false, !this.W);
        } else {
            id9Var2.b(wi6.M0(2131748307, null), wi6.M0(2131748306, null), false, !this.W);
        }
        this.s.addView(this.w, n6f.o(-1, -2));
        this.w.setOnClickListener(new jb2(this, (byte) 2));
        aoa aoaVar = new aoa(context, (nu9) null);
        this.K = aoaVar;
        this.n.addView(aoaVar, n6f.o(-1, -2));
        if (z3) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, n6f.o(-1, -2));
        jm5 jm5Var3 = new jm5(context, 23);
        this.e = jm5Var3;
        this.E.addView(jm5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, n6f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().P2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i4 = p0c.B6;
        r1c.D(editTextBoldCursor2, i4, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i5 = p0c.A6;
        r1c.X(editTextBoldCursor3, i5, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, n6f.o(-2, 36));
        n7 n7Var = new n7((byte) 1, context, this);
        this.b = n7Var;
        n7Var.setTextSize(1, 18.0f);
        r1c.D(this.b, i4, null);
        r1c.X(this.b, i5, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(wi6.M0(2131752222, null));
        r1c.v(this.b, i5, null);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, n6f.o(-1, 36));
        this.b.addTextChangedListener(new d7(this, (byte) 10));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, n6f.o(-1, -2));
        oc6 oc6Var = new oc6(context, this, null, true, bf2.T(this.Y));
        this.H = oc6Var;
        oc6Var.setDelegate(new mb2(this, context));
        this.H.e(0, null, false);
        this.G.addView(this.H);
        nb2 nb2Var = new nb2(this, context, this.resourceProvider);
        this.h = nb2Var;
        nb2Var.setBottomPadding(6);
        this.n.addView(this.h, n6f.o(-2, -2));
        wxb wxbVar = new wxb(12, this.resourceProvider, context);
        this.d = wxbVar;
        wxbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, n6f.o(-1, -2));
        bi6 bi6Var = new bi6(context);
        this.h0 = bi6Var;
        this.n.addView(bi6Var, n6f.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, n6f.o(-1, -2));
        aoa aoaVar2 = new aoa(context, (nu9) null);
        this.f0 = aoaVar2;
        this.n.addView(aoaVar2, n6f.o(-1, -2));
        u1 u1Var = this.n;
        sb2 sb2Var = new sb2(this, context);
        this.L = sb2Var;
        u1Var.addView(sb2Var, n6f.o(-1, -2));
        sb2 sb2Var2 = this.L;
        if (!this.W && !this.O.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        sb2Var2.setVisibility(i);
        gxb gxbVar = new gxb(context);
        this.I = gxbVar;
        gxbVar.o(2131232218, wi6.M0(2131748364, null), false);
        this.I.setOnClickListener(new jb2(this, (byte) 3));
        this.n.addView(this.I, n6f.o(-1, -2));
        wxb wxbVar2 = new wxb(12, this.resourceProvider, context);
        this.J = wxbVar2;
        this.n.addView(wxbVar2, n6f.o(-1, -2));
        pb2 pb2Var = new pb2(this, context, this.Y, context);
        this.V = pb2Var;
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null && chatFull.linked_chat_id != 0 && !this.b0) {
            z = true;
        } else {
            z = false;
        }
        pb2Var.c(z);
        pb2 pb2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        wxb wxbVar3 = pb2Var2.e;
        boolean V = bf2.V(pb2Var2.n);
        boolean t0 = bf2.t0(pb2Var2.n);
        if (chatFull2 != null && chatFull2.guard_bot_id != 0) {
            String str = "@" + qi3.q(pk7.u1(znc.t0).Z1(Long.valueOf(chatFull2.guard_bot_id)));
            if (V) {
                i3 = 2131752258;
            } else if (t0) {
                i3 = 2131749074;
            } else {
                i3 = 2131749077;
            }
            wxbVar3.setText(bm.Q2(wi6.a0(null, null, i3, str), p0c.Rl, null, new ek5(chatFull2, this, (byte) 19), false));
        } else {
            if (V) {
                i2 = 2131752259;
            } else if (t0) {
                i2 = 2131749075;
            } else {
                i2 = 2131749078;
            }
            wxbVar3.setText(wi6.M0(i2, null));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        jm5 jm5Var4 = new jm5(context, 23);
        this.S = jm5Var4;
        jm5Var4.setHeight(46);
        this.S.setText(wi6.M0(2131745453, null));
        this.R.addView(this.S, n6f.o(-1, -2));
        kxb kxbVar = new kxb(context);
        this.T = kxbVar;
        kxbVar.f(wi6.M0(2131745651, null), this.c0, false);
        this.T.setOnClickListener(new jb2(this, (byte) 4));
        this.R.addView(this.T, n6f.o(-1, -2));
        this.U = new wxb(12, this.resourceProvider, context);
        if (this.b0 && !bf2.n0(this.Y)) {
            this.U.setText(wi6.M0(2131745650, null));
        } else {
            this.U.setText(wi6.M0(2131745649, null));
        }
        this.R.addView(this.U, n6f.o(-1, -2));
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

    public final void d0(boolean z) {
        TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
        tLMethod_messages_exportChatInvite.legacy_revoke_permanent = true;
        tLMethod_messages_exportChatInvite.peer = getMessagesController().l1(-this.a0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_exportChatInvite, new ca1((byte) 3, this, z)), this.classGuid);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                i0();
            }
        } else if (i == xw7.A1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                tr5 tr5Var = this.parentLayout;
                if (tr5Var != null && tr5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void f0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        bm.h3(this.s0, 200L);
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
                        bm.D3(this.h);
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
                    getMessagesController().R(getParentActivity(), this.a0, this, new ym7(this) {
                        public final tb2 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(long j) {
                            byte b = r2;
                            tb2 tb2Var = this.b;
                            switch (b) {
                                case 0:
                                    if (j != 0) {
                                        tb2Var.a0 = j;
                                        tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j));
                                        tb2Var.f0();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (j != 0) {
                                        tb2Var.a0 = j;
                                        tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j));
                                        tb2Var.f0();
                                        return;
                                    }
                                    return;
                                default:
                                    if (j != 0) {
                                        tb2Var.a0 = j;
                                        tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j));
                                        pk7 messagesController = tb2Var.getMessagesController();
                                        long j2 = -tb2Var.a0;
                                        TLRPC.Chat chat = tb2Var.Y;
                                        boolean z2 = tb2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.u5(j2, 0, z2, null);
                                        tb2Var.f0();
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, null);
                    return;
                }
                pk7 messagesController = getMessagesController();
                long j = this.a0;
                gb2 gb2Var = new gb2(this, (byte) 1);
                gb2 gb2Var2 = new gb2(this, (byte) 2);
                messagesController.getClass();
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                tLMethod_channels_updateUsername.channel = messagesController.h1(j);
                tLMethod_channels_updateUsername.username = str;
                messagesController.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new nh7(messagesController, j, str, gb2Var, this, tLMethod_channels_updateUsername, gb2Var2), 64);
                return;
            }
            if (this.W && (arrayList = this.Y.usernames) != null && !arrayList.isEmpty()) {
                if (this.u0) {
                    z = false;
                } else {
                    this.u0 = true;
                    boolean z2 = false;
                    for (int i = 0; i < this.Y.usernames.size(); i++) {
                        TLRPC.TL_username tL_username = this.Y.usernames.get(i);
                        if (tL_username != null && tL_username.active && !tL_username.editable) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        TLMethod_channels_deactivateAllUsernames tLMethod_channels_deactivateAllUsernames = new TLMethod_channels_deactivateAllUsernames();
                        tLMethod_channels_deactivateAllUsernames.channel = pk7.i1(this.Y);
                        getConnectionsManager().sendRequest(tLMethod_channels_deactivateAllUsernames, new fb2(this, (byte) 2));
                    } else {
                        this.u0 = false;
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
                        getMessagesController().R(getParentActivity(), this.a0, this, new ym7(this) {
                            public final tb2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run(long j2) {
                                byte b = r2;
                                tb2 tb2Var = this.b;
                                switch (b) {
                                    case 0:
                                        if (j2 != 0) {
                                            tb2Var.a0 = j2;
                                            tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            tb2Var.f0();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (j2 != 0) {
                                            tb2Var.a0 = j2;
                                            tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            tb2Var.f0();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (j2 != 0) {
                                            tb2Var.a0 = j2;
                                            tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j2));
                                            pk7 messagesController2 = tb2Var.getMessagesController();
                                            long j22 = -tb2Var.a0;
                                            TLRPC.Chat chat2 = tb2Var.Y;
                                            boolean z22 = tb2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.u5(j22, 0, z22, null);
                                            tb2Var.f0();
                                            return;
                                        }
                                        return;
                                }
                            }
                        }, null);
                        return;
                    }
                    pk7 messagesController2 = getMessagesController();
                    long j2 = -this.a0;
                    TLRPC.Chat chat2 = this.Y;
                    boolean z3 = this.c0;
                    chat2.noforwards = z3;
                    messagesController2.u5(j2, 0, z3, null);
                }
                if (this.V != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.b0 && !bf2.T(this.Y)) {
                        pb2 pb2Var = this.V;
                        if (pb2Var.f || pb2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new ym7(this) {
                                public final tb2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run(long j22) {
                                    byte b = r2;
                                    tb2 tb2Var = this.b;
                                    switch (b) {
                                        case 0:
                                            if (j22 != 0) {
                                                tb2Var.a0 = j22;
                                                tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                tb2Var.f0();
                                                return;
                                            }
                                            return;
                                        case 1:
                                            if (j22 != 0) {
                                                tb2Var.a0 = j22;
                                                tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                tb2Var.f0();
                                                return;
                                            }
                                            return;
                                        default:
                                            if (j22 != 0) {
                                                tb2Var.a0 = j22;
                                                tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(j22));
                                                pk7 messagesController22 = tb2Var.getMessagesController();
                                                long j222 = -tb2Var.a0;
                                                TLRPC.Chat chat22 = tb2Var.Y;
                                                boolean z22 = tb2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.u5(j222, 0, z22, null);
                                                tb2Var.f0();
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
                        pk7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLMethod_channels_toggleJoinToSend tLMethod_channels_toggleJoinToSend = new TLMethod_channels_toggleJoinToSend();
                        tLMethod_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tLMethod_channels_toggleJoinToSend.enabled = z4;
                        messagesController3.getConnectionsManager().sendRequest(tLMethod_channels_toggleJoinToSend, new jd5(messagesController3, null, null, (byte) 25), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        pk7 messagesController4 = getMessagesController();
                        long j4 = this.a0;
                        TLRPC.Chat chat4 = this.Y;
                        boolean z5 = this.V.h;
                        chat4.join_request = z5;
                        messagesController4.t5(j4, 0L, z5, this.X, false, null, null);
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
        qb6 qb6Var = new qb6(2, this.currentAccount, null, getParentActivity(), this);
        qb6Var.m2 = this.b0;
        qb6Var.y2 = new gb2(this, (byte) 0);
        showDialog(qb6Var);
    }

    @Override
    public final h9a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = p0c.c6;
        arrayList.add(new t1c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c((View) null, 4, new Class[]{fzb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.j7));
        arrayList.add(new t1c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = p0c.X5;
        arrayList.add(new t1c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.T, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.G6));
        arrayList.add(new t1c(this.T, 0, new Class[]{kxb.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.H6));
        arrayList.add(new t1c(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.h0, 0, new Class[]{bi6.class}, new String[]{"progressBar"}, (Drawable[]) null, (s1c) null, p0c.b6));
        arrayList.add(new t1c(this.w, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.x, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        return arrayList;
    }

    public final void h0(boolean z) {
        if (!z) {
            bm.r(this.s0);
        }
        gxa gxaVar = this.r;
        if (gxaVar != null) {
            gxaVar.b(z);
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
        int i8;
        int i9;
        if (this.K == null) {
            return;
        }
        if (!this.W && !this.d0 && getUserConfig().p()) {
            this.d.setText(wi6.M0(2131752508, null));
            wxb wxbVar = this.d;
            int i10 = p0c.j7;
            wxbVar.setTag(Integer.valueOf(i10));
            r1c.X(this.d.getTextView(), i10, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z = this.e0;
            bi6 bi6Var = this.h0;
            if (z) {
                bi6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                bi6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        } else {
            wxb wxbVar2 = this.d;
            int i11 = p0c.v6;
            wxbVar2.setTag(Integer.valueOf(i11));
            r1c.X(this.d.getTextView(), i11, null);
            aoa aoaVar = this.K;
            if (this.o0) {
                aoaVar.setVisibility(8);
            } else {
                aoaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.b0;
            wxb wxbVar3 = this.d;
            boolean z3 = this.W;
            if (z2) {
                if (z3) {
                    i6 = 2131752288;
                } else {
                    i6 = 2131752223;
                }
                wxbVar3.setText(wi6.M0(i6, null));
                jm5 jm5Var = this.e;
                if (this.W) {
                    M02 = wi6.M0(2131752366, null);
                } else {
                    M02 = wi6.M0(2131752348, null);
                }
                jm5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131748308;
                } else {
                    i = 2131748305;
                }
                wxbVar3.setText(wi6.M0(i, null));
                jm5 jm5Var2 = this.e;
                if (this.W) {
                    M0 = wi6.M0(2131752366, null);
                } else {
                    M0 = wi6.M0(2131752348, null);
                }
                jm5Var2.setText(M0);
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
            oc6 oc6Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            } else {
                str = null;
            }
            oc6Var.setLink(str);
            this.H.c(this.m0, this.a0);
            nb2 nb2Var = this.h;
            if (!this.W && nb2Var.a.length() != 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            nb2Var.setVisibility(i4);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.a0));
            wxb wxbVar4 = this.J;
            if (N0 != null && N0.paid_media_allowed && bf2.V(M03)) {
                i5 = 2131748362;
            } else {
                i5 = 2131748363;
            }
            wxbVar4.setText(wi6.M0(i5, null));
        }
        boolean z4 = true;
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        pb2 pb2Var = this.V;
        if (pb2Var != null) {
            if (this.b0 && !this.W) {
                i9 = 8;
            } else {
                i9 = 0;
            }
            pb2Var.setVisibility(i9);
            pb2 pb2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            pb2Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : false);
        }
        sb2 sb2Var = this.L;
        if (sb2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            sb2Var.setVisibility(i8);
        }
        if (this.r0) {
            for (int i12 = 0; i12 < this.n.getChildCount(); i12++) {
                View childAt = this.n.getChildAt(i12);
                if (childAt == this.L) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                childAt.setVisibility(i7);
            }
        }
        b0();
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
            bm.I3(this.b);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.V);
        getNotificationCenter().n(this, xw7.A1);
        bm.C2(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onResume() {
        String str;
        super.onResume();
        bm.Z2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.m0 = tL_chatInviteExported;
            oc6 oc6Var = this.H;
            if (tL_chatInviteExported == null) {
                str = null;
            } else {
                str = tL_chatInviteExported.link;
            }
            oc6Var.setLink(str);
            this.H.c(this.m0, this.a0);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            bi6 bi6Var = this.h0;
            if (bi6Var != null && bi6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(p0c.v0(null, p0c.b6, false));
            }
        } catch (Exception e) {
            zf4.g(e, true);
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
            a06 a06Var = this.q0;
            if (a06Var != null) {
                a06Var.updateColors();
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
