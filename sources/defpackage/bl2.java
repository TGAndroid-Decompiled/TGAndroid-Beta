package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateConnectedBot;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class bl2 extends e {
    public static final int Y = -2;
    public static final int Z = -3;
    public static final int a0 = -4;
    public static final int b0 = -5;
    public static final int c0 = -6;
    public static final int d0 = -7;
    public static final int e0 = -8;
    public static final int f0 = -9;
    public static final int g0 = -10;
    public static final int h0 = -11;
    public static final int i0 = -12;
    public static final int j0 = -13;
    public static final int k0 = -14;
    public static final int l0 = -15;
    public static final int m0 = -16;
    public static final int n0 = -17;
    public static final int o0 = -18;
    public static final int p0 = -19;
    public static final int q0 = -20;
    public static final int r0 = -21;
    public String H;
    public int I;
    public final uk2 J;
    public TL_account.connectedBots K;
    public TL_account.TL_connectedBot L;
    public boolean M;
    public TL_account.TL_businessBotRights N;
    public boolean O;
    public boolean P;
    public TLRPC.User Q;
    public final LongSparseArray R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public y3b a;
    public al2 b;
    public ptc c;
    public wca d;
    public FrameLayout e;
    public EditTextBoldCursor f;
    public View h;
    public b6 n;
    public TextView r;
    public ImageView s;
    public s71 w;
    public boolean x;
    public boolean y;

    public bl2() {
        super(null);
        this.I = 0;
        this.J = new uk2(this, (byte) 4);
        this.N = TL_account.TL_businessBotRights.makeDefault();
        this.Q = null;
        this.R = new LongSparseArray();
        this.S = -4;
        this.T = true;
        this.U = false;
        this.V = false;
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        TL_account.TL_businessBotRecipients tL_businessBotRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131752726, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 0));
        this.a = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        new LinearLayout(getParentActivity()).setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
        this.f = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        f8c.D(this.f, d7c.B6, null);
        EditTextBoldCursor editTextBoldCursor2 = this.f;
        int i4 = d7c.A6;
        f8c.X(editTextBoldCursor2, i4, null);
        this.f.setBackgroundDrawable(null);
        this.f.setMaxLines(1);
        this.f.setLines(1);
        this.f.setPadding(0, 0, 0, 0);
        this.f.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor3 = this.f;
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor3.setGravity(i | 48);
        this.f.setInputType(180224);
        this.f.setImeOptions(6);
        this.f.setHint(uo6.M0(2131752759, null));
        f8c.v(this.f, i4, null);
        this.f.setCursorSize(cn.M(19.0f));
        this.f.setCursorWidth(1.5f);
        this.f.setOnEditorActionListener(new t6(this, (byte) 9));
        this.f.addTextChangedListener(new d7(this, (byte) 13));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        frameLayout2.addView(this.f, eff.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.e;
        int i5 = d7c.X5;
        f8c.h(i5, getResourceProvider(), frameLayout3);
        View view = new View(context);
        this.h = view;
        f8c.h(d7c.X6, getResourceProvider(), view);
        FrameLayout frameLayout4 = this.e;
        View view2 = this.h;
        float f = 1.0f / cn.p;
        boolean z = uo6.a0;
        if (z) {
            i2 = 0;
        } else {
            i2 = 21;
        }
        float f2 = i2;
        if (z) {
            i3 = 21;
        } else {
            i3 = 0;
        }
        frameLayout4.addView(view2, eff.d(-1, f, 87, f2, 0.0f, i3, 0.0f));
        b6 b6Var = new b6(context, (byte) 6);
        this.n = b6Var;
        f8c.h(i5, getResourceProvider(), b6Var);
        TextView textView = new TextView(context);
        this.r = textView;
        textView.setText(uo6.M0(2131752754, null));
        this.r.setTextSize(1, 14.0f);
        TextView textView2 = this.r;
        int i6 = d7c.t6;
        f8c.X(textView2, i6, getResourceProvider());
        this.n.addView(this.r, eff.e(-2, -2, 17));
        this.s = new ImageView(context);
        al2 al2Var = new al2(getThemedColor(i6));
        this.s.setScaleType(ImageView.ScaleType.CENTER);
        this.s.setImageDrawable(al2Var);
        this.b = al2Var;
        this.n.addView(this.s, eff.e(-2, -2, 17));
        this.s.setAlpha(0.0f);
        this.s.setTranslationY(cn.M(8.0f));
        wca wcaVar = new wca(true);
        this.d = wcaVar;
        wcaVar.a = new wvd(this, (byte) 21);
        s71 s71Var = new s71(this, new uk2(this, (byte) 3));
        this.w = s71Var;
        TL_account.TL_connectedBot tL_connectedBot = this.L;
        if (tL_connectedBot == null) {
            tL_businessBotRecipients = null;
        } else {
            tL_businessBotRecipients = tL_connectedBot.recipients;
        }
        s71Var.i(tL_businessBotRecipients);
        ptc ptcVar = new ptc(this, new nc2(this, (byte) 5), new xk2(this, (byte) 3), null);
        this.c = ptcVar;
        ptcVar.z1();
        this.c.setSectionsDrawBackground(true);
        ptc ptcVar2 = this.c;
        ptcVar2.j3.r = false;
        frameLayout.addView(ptcVar2, eff.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void g0(int i, boolean z, final Runnable runnable) {
        if (!this.O && i == k0 && z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = uo6.M0(2131752730, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = cn.W2(uo6.a0(null, null, 2131752731, lvc.p(this.Q)));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            alertDialog$Builder.j(uo6.M0(2131754237, null), new we(this) {
                public final bl2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i2) {
                    byte b = r3;
                    Runnable runnable2 = runnable;
                    bl2 bl2Var = this.b;
                    switch (b) {
                        case 0:
                            bl2Var.O = true;
                            runnable2.run();
                            return;
                        default:
                            bl2Var.P = true;
                            runnable2.run();
                            return;
                    }
                }
            });
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        } else if (!this.P && z && (i == n0 || i == o0 || i == p0 || i == q0)) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M02 = uo6.M0(2131752730, null);
            ef efVar2 = alertDialog$Builder2.a;
            efVar2.V = M02;
            efVar2.X = cn.W2(uo6.a0(null, null, 2131752744, lvc.p(this.Q)));
            alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
            alertDialog$Builder2.j(uo6.M0(2131754237, null), new we(this) {
                public final bl2 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar22, int i2) {
                    byte b = r3;
                    Runnable runnable2 = runnable;
                    bl2 bl2Var = this.b;
                    switch (b) {
                        case 0:
                            bl2Var.O = true;
                            runnable2.run();
                            return;
                        default:
                            bl2Var.P = true;
                            runnable2.run();
                            return;
                    }
                }
            });
            alertDialog$Builder2.c(-1);
            alertDialog$Builder2.o();
        } else {
            runnable.run();
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(i0(), z);
    }

    public final boolean i0() {
        boolean z;
        boolean z2;
        long j;
        s71 s71Var;
        if (this.X) {
            TLRPC.User user = this.Q;
            if (user != null) {
                z = true;
            } else {
                z = false;
            }
            TL_account.TL_connectedBot tL_connectedBot = this.L;
            if (tL_connectedBot != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                long j2 = 0;
                if (user == null) {
                    j = 0;
                } else {
                    j = user.id;
                }
                if (tL_connectedBot != null) {
                    j2 = tL_connectedBot.bot_id;
                }
                if (j != j2 || (user != null && (!this.N.equals(tL_connectedBot.rights) || ((s71Var = this.w) != null && s71Var.g())))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLObject tLObject) {
        cq7.w1(this.currentAccount).e4((TLRPC.Updates) tLObject, false);
    }

    public final void k0(TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        e T;
        if (tL_error != null) {
            this.a.b(false);
            b61.e0(tL_error);
        } else if (tLObject instanceof TLRPC.TL_boolFalse) {
            this.a.b(false);
            bxb.v(null, 2131743328, b61.b0(this), null);
        } else {
            if (tLObject instanceof TLRPC.Updates) {
                Utilities.d.b(new je2(this, tLObject, (byte) 18));
            }
            int i = iArr[0] + 1;
            iArr[0] = i;
            if (i == arrayList.size()) {
                w61.a(this.currentAccount).b();
                cq7 messagesController = getMessagesController();
                messagesController.n1.clear();
                messagesController.u1.clear();
                finishFragment();
                if (z && user != null) {
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        b61.b0(T2).Q(2131623990, 36, uo6.a0(null, null, 2131752760, lvc.r(user))).j();
                    }
                } else if (user != null && (T = LaunchActivity.T()) != null) {
                    b61.b0(T).Q(2131623990, 36, uo6.a0(null, null, 2131752727, lvc.r(user))).j();
                }
            }
        }
    }

    public final void l0(yrc yrcVar, final View view) {
        if (yrcVar.g && !this.w.h(yrcVar)) {
            int i = yrcVar.d;
            if (i == -1) {
                s71 s71Var = this.w;
                this.M = true;
                s71Var.h = true;
                this.c.j3.O(true);
                h0(true);
            } else if (i == Y) {
                s71 s71Var2 = this.w;
                this.M = false;
                s71Var2.h = false;
                this.c.j3.O(true);
                h0(true);
            } else if (i == Z) {
                this.Q = null;
                this.c.j3.O(true);
                h0(true);
            } else if (yrcVar.a == 13) {
                TLRPC.User user = (TLRPC.User) this.R.get(yrcVar.y);
                if (user != null) {
                    if (!user.bot_business) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                        String M0 = uo6.M0(2131752752, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = cn.W2(uo6.M0(2131752753, null));
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        showDialog(efVar);
                        return;
                    }
                    this.Q = user;
                    cn.x1(this.f);
                    this.c.j3.O(true);
                    h0(true);
                }
            } else if (i == a0) {
                boolean z = !this.T;
                this.T = z;
                ((z3c) view).setChecked(z);
                this.c.j3.O(true);
            } else if (i == b0) {
                int i2 = -this.S;
                this.S = i2;
                cn.E3(i2, view, null);
            } else if (i == c0) {
                TL_account.TL_businessBotRights tL_businessBotRights = this.N;
                boolean z2 = !tL_businessBotRights.reply;
                tL_businessBotRights.reply = z2;
                ((hl2) view).c(z2, true);
                this.c.j3.O(true);
                h0(true);
            } else if (i == d0) {
                TL_account.TL_businessBotRights tL_businessBotRights2 = this.N;
                boolean z3 = !tL_businessBotRights2.read_messages;
                tL_businessBotRights2.read_messages = z3;
                ((hl2) view).c(z3, true);
                this.c.j3.O(true);
                h0(true);
            } else if (i == e0) {
                TL_account.TL_businessBotRights tL_businessBotRights3 = this.N;
                boolean z4 = !tL_businessBotRights3.delete_sent_messages;
                tL_businessBotRights3.delete_sent_messages = z4;
                ((hl2) view).c(z4, true);
                this.c.j3.O(true);
                h0(true);
            } else if (i == f0) {
                TL_account.TL_businessBotRights tL_businessBotRights4 = this.N;
                boolean z5 = !tL_businessBotRights4.delete_received_messages;
                tL_businessBotRights4.delete_received_messages = z5;
                ((hl2) view).c(z5, true);
                this.c.j3.O(true);
                h0(true);
            } else if (i == g0) {
                boolean z6 = !this.U;
                this.U = z6;
                ((z3c) view).setChecked(z6);
                this.c.j3.O(true);
            } else if (i == h0) {
                TL_account.TL_businessBotRights tL_businessBotRights5 = this.N;
                boolean z7 = !tL_businessBotRights5.edit_name;
                tL_businessBotRights5.edit_name = z7;
                ((hl2) view).c(z7, true);
                this.c.j3.O(true);
                h0(true);
            } else if (i == i0) {
                TL_account.TL_businessBotRights tL_businessBotRights6 = this.N;
                boolean z8 = !tL_businessBotRights6.edit_bio;
                tL_businessBotRights6.edit_bio = z8;
                ((hl2) view).c(z8, true);
                this.c.j3.O(true);
                h0(true);
            } else if (i == j0) {
                TL_account.TL_businessBotRights tL_businessBotRights7 = this.N;
                boolean z9 = !tL_businessBotRights7.edit_profile_photo;
                tL_businessBotRights7.edit_profile_photo = z9;
                ((hl2) view).c(z9, true);
                this.c.j3.O(true);
                h0(true);
            } else if (i == k0) {
                g0(i, !this.N.edit_username, new Runnable(this) {
                    public final bl2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        bl2 bl2Var = this.b;
                        bl2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = bl2Var.N;
                                boolean z10 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z10;
                                ((hl2) view2).c(z10, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = bl2Var.N;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((hl2) view2).c(z11, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = bl2Var.N;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((hl2) view2).c(z12, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = bl2Var.N;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((hl2) view2).c(z13, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = bl2Var.N;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((hl2) view2).c(z14, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = bl2Var.N;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((hl2) view2).c(z15, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                        }
                    }
                });
            } else if (i == l0) {
                boolean z10 = !this.V;
                this.V = z10;
                ((z3c) view).setChecked(z10);
                this.c.j3.O(true);
            } else if (i == m0) {
                g0(i, !this.N.view_gifts, new Runnable(this) {
                    public final bl2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        bl2 bl2Var = this.b;
                        bl2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = bl2Var.N;
                                boolean z102 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z102;
                                ((hl2) view2).c(z102, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = bl2Var.N;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((hl2) view2).c(z11, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = bl2Var.N;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((hl2) view2).c(z12, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = bl2Var.N;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((hl2) view2).c(z13, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = bl2Var.N;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((hl2) view2).c(z14, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = bl2Var.N;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((hl2) view2).c(z15, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                        }
                    }
                });
            } else if (i == n0) {
                g0(i, !this.N.sell_gifts, new Runnable(this) {
                    public final bl2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        bl2 bl2Var = this.b;
                        bl2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = bl2Var.N;
                                boolean z102 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z102;
                                ((hl2) view2).c(z102, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = bl2Var.N;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((hl2) view2).c(z11, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = bl2Var.N;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((hl2) view2).c(z12, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = bl2Var.N;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((hl2) view2).c(z13, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = bl2Var.N;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((hl2) view2).c(z14, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = bl2Var.N;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((hl2) view2).c(z15, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                        }
                    }
                });
            } else if (i == o0) {
                g0(i, !this.N.change_gift_settings, new Runnable(this) {
                    public final bl2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        bl2 bl2Var = this.b;
                        bl2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = bl2Var.N;
                                boolean z102 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z102;
                                ((hl2) view2).c(z102, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = bl2Var.N;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((hl2) view2).c(z11, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = bl2Var.N;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((hl2) view2).c(z12, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = bl2Var.N;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((hl2) view2).c(z13, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = bl2Var.N;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((hl2) view2).c(z14, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = bl2Var.N;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((hl2) view2).c(z15, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                        }
                    }
                });
            } else if (i == p0) {
                g0(i, !this.N.transfer_and_upgrade_gifts, new Runnable(this) {
                    public final bl2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        bl2 bl2Var = this.b;
                        bl2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = bl2Var.N;
                                boolean z102 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z102;
                                ((hl2) view2).c(z102, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = bl2Var.N;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((hl2) view2).c(z11, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = bl2Var.N;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((hl2) view2).c(z12, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = bl2Var.N;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((hl2) view2).c(z13, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = bl2Var.N;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((hl2) view2).c(z14, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = bl2Var.N;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((hl2) view2).c(z15, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                        }
                    }
                });
            } else if (i == q0) {
                g0(i, !this.N.transfer_stars, new Runnable(this) {
                    public final bl2 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        View view2 = view;
                        bl2 bl2Var = this.b;
                        bl2Var.getClass();
                        switch (b) {
                            case 0:
                                TL_account.TL_businessBotRights tL_businessBotRights8 = bl2Var.N;
                                boolean z102 = !tL_businessBotRights8.view_gifts;
                                tL_businessBotRights8.view_gifts = z102;
                                ((hl2) view2).c(z102, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 1:
                                TL_account.TL_businessBotRights tL_businessBotRights9 = bl2Var.N;
                                boolean z11 = !tL_businessBotRights9.sell_gifts;
                                tL_businessBotRights9.sell_gifts = z11;
                                ((hl2) view2).c(z11, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 2:
                                TL_account.TL_businessBotRights tL_businessBotRights10 = bl2Var.N;
                                boolean z12 = !tL_businessBotRights10.change_gift_settings;
                                tL_businessBotRights10.change_gift_settings = z12;
                                ((hl2) view2).c(z12, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 3:
                                TL_account.TL_businessBotRights tL_businessBotRights11 = bl2Var.N;
                                boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                                tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                                ((hl2) view2).c(z13, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            case 4:
                                TL_account.TL_businessBotRights tL_businessBotRights12 = bl2Var.N;
                                boolean z14 = !tL_businessBotRights12.transfer_stars;
                                tL_businessBotRights12.transfer_stars = z14;
                                ((hl2) view2).c(z14, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                            default:
                                TL_account.TL_businessBotRights tL_businessBotRights13 = bl2Var.N;
                                boolean z15 = !tL_businessBotRights13.edit_username;
                                tL_businessBotRights13.edit_username = z15;
                                ((hl2) view2).c(z15, true);
                                bl2Var.c.j3.O(true);
                                bl2Var.h0(true);
                                return;
                        }
                    }
                });
            } else if (i == r0) {
                g0(i, !this.N.manage_stories, new uk2(this, (byte) 0));
            }
        }
    }

    public final void m0() {
        boolean z;
        TLRPC.User user;
        TL_account.TL_connectedBot tL_connectedBot;
        if (!this.a.y.f) {
            if (!i0()) {
                finishFragment();
            } else if (this.w.k(this.c)) {
                TLRPC.User user2 = this.Q;
                if (user2 != null && ((tL_connectedBot = this.L) == null || tL_connectedBot.bot_id != user2.id)) {
                    z = true;
                } else {
                    z = false;
                }
                ArrayList arrayList = new ArrayList();
                TL_account.TL_connectedBot tL_connectedBot2 = this.L;
                if (tL_connectedBot2 != null && ((user = this.Q) == null || tL_connectedBot2.bot_id != user.id)) {
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot.deleted = true;
                    tLMethod_account_updateConnectedBot.bot = getMessagesController().s1(this.L.bot_id);
                    tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    arrayList.add(tLMethod_account_updateConnectedBot);
                }
                if (this.Q != null) {
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot2 = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot2.deleted = false;
                    tLMethod_account_updateConnectedBot2.rights = this.N;
                    tLMethod_account_updateConnectedBot2.bot = getMessagesController().u1(this.Q);
                    tLMethod_account_updateConnectedBot2.recipients = this.w.b();
                    arrayList.add(tLMethod_account_updateConnectedBot2);
                    TL_account.TL_connectedBot tL_connectedBot3 = this.L;
                    if (tL_connectedBot3 != null) {
                        tL_connectedBot3.bot_id = this.Q.id;
                        tL_connectedBot3.recipients = this.w.c();
                        this.L.rights = this.N;
                    }
                }
                if (arrayList.isEmpty()) {
                    finishFragment();
                    return;
                }
                int[] iArr = {0};
                for (int i = 0; i < arrayList.size(); i++) {
                    getConnectionsManager().sendRequest((TLMethod) arrayList.get(i), new vk2(this, iArr, arrayList, z, user2, (byte) 0));
                }
            }
        }
    }

    public final void n0() {
        boolean z;
        float f;
        float f2;
        boolean z2 = this.x;
        boolean e = this.d.e();
        boolean z3 = true;
        LongSparseArray longSparseArray = this.R;
        if (!e && !this.y && longSparseArray.size() <= 0) {
            z = false;
        } else {
            z = true;
        }
        if (z2 != z) {
            if (!this.d.e() && !this.y && longSparseArray.size() <= 0) {
                z3 = false;
            }
            this.x = z3;
            ViewPropertyAnimator animate = this.r.animate();
            float f3 = 1.0f;
            float f4 = 0.0f;
            if (z3) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z3) {
                f2 = -cn.M(8.0f);
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator duration = alpha.translationY(f2).setDuration(320L);
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).start();
            ViewPropertyAnimator animate2 = this.s.animate();
            if (!z3) {
                f3 = 0.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f3);
            if (!z3) {
                f4 = cn.M(8.0f);
            }
            alpha2.translationY(f4).setDuration(320L).setInterpolator(k93Var).start();
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (i0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = uo6.M0(2131743284, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131752729, null);
                alertDialog$Builder.j(uo6.M0(2131754169, null), new xk2(this, (byte) 0));
                alertDialog$Builder.g(uo6.M0(2131747145, null), new xk2(this, (byte) 1));
                showDialog(efVar);
                return false;
            }
        } else if (this.Q != null || i0() || (this.d.d.isEmpty() && this.d.e.isEmpty())) {
            return super.onBackPressed(z);
        } else {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = uo6.M0(2131752755, null);
                ef efVar2 = alertDialog$Builder2.a;
                efVar2.V = M02;
                efVar2.X = uo6.M0(2131752756, null);
                alertDialog$Builder2.j(uo6.M0(2131752757, null), new xk2(this, (byte) 2));
                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                showDialog(efVar2);
            }
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        if (!this.W && !this.X) {
            this.W = true;
            w61.a(this.currentAccount).c(new fj2(this, (byte) 24));
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            al2 al2Var = this.b;
            if (al2Var != null) {
                al2Var.b(getThemedColor(d7c.t6));
                ImageView imageView = this.s;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
