package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_checkUsername;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvites;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class jl1 extends e implements r28, h06 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public tr5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public vi9 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public ni6 T;
    public bj9 U;
    public bj9 V;
    public m4c W;
    public m4c X;
    public wh1 Y;
    public tr5 Z;
    public y3b a;
    public int a0;
    public tfa b;
    public String b0;
    public hl1 c;
    public bl1 c0;
    public qua d;
    public boolean d0;
    public ge0 e;
    public boolean e0;
    public cb1 f;
    public boolean f0;
    public TLRPC.TL_chatInviteExported g0;
    public fl1 h;
    public boolean h0;
    public m4c i0;
    public final ArrayList j0;
    public zn6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public TLRPC.InputFile p0;
    public TLRPC.InputFile q0;
    public gl1 r;
    public TLRPC.VideoSize r0;
    public final le0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final i06 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public vwc x0;
    public TLRPC.FileLocation y;
    public ef y0;
    public final zk1 z0;

    public jl1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        this.n0 = true;
        this.z0 = new zk1(this, (byte) 0);
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new le0((z6c) null);
            this.w = new i06(1, true, true);
            TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
            tLMethod_channels_checkUsername.username = "1";
            tLMethod_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new al1(this, (byte) 1));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                t0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new al1(this, (byte) 0));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final void M(float f) {
        gl1 gl1Var = this.r;
        if (gl1Var == null) {
            return;
        }
        gl1Var.setProgress(f);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        gl1 gl1Var = this.r;
        if (gl1Var == null) {
            return;
        }
        gl1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.b7));
        hashSet.add(Integer.valueOf(d7c.a7));
        hashSet.add(Integer.valueOf(d7c.F6));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new el1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        float f2;
        int i7;
        float f3;
        float f4;
        int i8;
        float f5;
        float f6;
        int i9;
        float f7;
        float f8;
        float f9;
        float f10;
        int i10;
        hl1 hl1Var;
        final jl1 jl1Var = this;
        hl1 hl1Var2 = jl1Var.c;
        if (hl1Var2 != null) {
            hl1Var2.q();
        }
        boolean z2 = true;
        jl1Var.setHasOwnBackground(true);
        jl1Var.simpleActionBar.setBackButtonImage(2131231249);
        jl1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(jl1Var, (byte) 23));
        v3b v3bVar = jl1Var.simpleActionBar;
        int i11 = jl1Var.l0;
        if (i11 == 0) {
            i = 2131751676;
        } else if (jl1Var.x0 == null) {
            i = 2131747819;
        } else {
            i = 2131751277;
        }
        jl1Var.a = v3bVar.E(1, uo6.M0(i, null), null, null);
        t1 t1Var = new t1(context, (byte) 9);
        jl1Var.O = t1Var;
        t1Var.setOrientation(1);
        tfa tfaVar = new tfa(context, jl1Var.O, jl1Var.resourceProvider, false);
        jl1Var.b = tfaVar;
        tfaVar.setFillViewport(true);
        jl1Var.b.setDrawBackground(true);
        jl1Var.b.setOverScrollMode(0);
        jl1Var.b.addView(jl1Var.O, new FrameLayout.LayoutParams(-1, -2));
        if (i11 == 0) {
            jl1Var.simpleActionBar.setTitle(uo6.M0(2131747920, null));
            e11 e11Var = new e11(jl1Var, context, (byte) 1);
            e11Var.setOnTouchListener(new s8((byte) 24));
            e11Var.addView(jl1Var.b, eff.g());
            jl1Var.fragmentView = e11Var;
            FrameLayout frameLayout = new FrameLayout(context);
            jl1Var.O.addView(frameLayout, eff.o(-1, -2));
            ge0 ge0Var = new ge0((byte) 2, context, jl1Var);
            jl1Var.e = ge0Var;
            ge0Var.setRoundRadius(cn.M(32.0f));
            le0 le0Var = jl1Var.s;
            le0Var.j(5L, null, null, null);
            jl1Var.e.setImageDrawable(le0Var);
            ge0 ge0Var2 = jl1Var.e;
            boolean z3 = uo6.a0;
            if (z3) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            int i12 = i6 | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 16.0f;
            }
            if (z3) {
                f2 = 16.0f;
            } else {
                f2 = 0.0f;
            }
            frameLayout.addView(ge0Var2, eff.d(64, 64.0f, i12, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            cb1 cb1Var = new cb1(jl1Var, context, paint, (byte) 1);
            jl1Var.f = cb1Var;
            cb1Var.setContentDescription(uo6.M0(2131752136, null));
            cb1 cb1Var2 = jl1Var.f;
            boolean z4 = uo6.a0;
            if (z4) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i13 = i7 | 48;
            if (z4) {
                f3 = 0.0f;
            } else {
                f3 = 16.0f;
            }
            if (z4) {
                f4 = 16.0f;
            } else {
                f4 = 0.0f;
            }
            frameLayout.addView(cb1Var2, eff.d(64, 64.0f, i13, f3, 12.0f, f4, 12.0f));
            jl1Var.f.setOnClickListener(new cl1(jl1Var, (byte) 1));
            jl1Var.N = new vi9(2131623959, cn.M(60.0f), cn.M(60.0f), false, null);
            fl1 fl1Var = new fl1((byte) 0, context, jl1Var);
            jl1Var.h = fl1Var;
            fl1Var.setScaleType(ImageView.ScaleType.CENTER);
            jl1Var.h.setAnimation(jl1Var.N);
            jl1Var.h.setEnabled(false);
            jl1Var.h.setClickable(false);
            jl1Var.h.setPadding(cn.M(0.0f), 0, 0, cn.M(1.0f));
            fl1 fl1Var2 = jl1Var.h;
            boolean z5 = uo6.a0;
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            int i14 = i8 | 48;
            if (z5) {
                f5 = 0.0f;
            } else {
                f5 = 15.0f;
            }
            if (z5) {
                f6 = 15.0f;
            } else {
                f6 = 0.0f;
            }
            frameLayout.addView(fl1Var2, eff.d(64, 64.0f, i14, f5, 12.0f, f6, 12.0f));
            gl1 gl1Var = new gl1(jl1Var, context, (byte) 0);
            jl1Var.r = gl1Var;
            gl1Var.setSize(cn.M(30.0f));
            jl1Var.r.setProgressColor(-1);
            jl1Var.r.setNoProgress(false);
            gl1 gl1Var2 = jl1Var.r;
            boolean z6 = uo6.a0;
            if (z6) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i15 = i9 | 48;
            if (z6) {
                f7 = 0.0f;
            } else {
                f7 = 16.0f;
            }
            if (z6) {
                f8 = 16.0f;
            } else {
                f8 = 0.0f;
            }
            frameLayout.addView(gl1Var2, eff.d(64, 64.0f, i15, f7, 12.0f, f8, 12.0f));
            jl1Var.p0(false, false);
            hl1 hl1Var3 = new hl1(context, e11Var, jl1Var, 0, false, null, (byte) 0);
            jl1Var = jl1Var;
            jl1Var.c = hl1Var3;
            hl1Var3.N = true;
            hl1Var3.setHint(uo6.M0(2131751047, null));
            String str = jl1Var.I;
            if (str != null) {
                jl1Var.c.setText(str);
                jl1Var.I = null;
            }
            jl1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            jl1Var.c.getEditText().setSingleLine(true);
            jl1Var.c.getEditText().setImeOptions(5);
            jl1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(jl1Var) {
                public final jl1 b;

                {
                    this.b = jl1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
                    byte b = r2;
                    jl1 jl1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i16 != 5 || TextUtils.isEmpty(jl1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            jl1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i16 != 6) {
                                return false;
                            }
                            jl1Var2.o0();
                            return true;
                    }
                }
            });
            jl1Var.c.getEditText().addTextChangedListener(new il1(jl1Var, (byte) 0));
            hl1 hl1Var4 = jl1Var.c;
            boolean z7 = uo6.a0;
            if (z7) {
                f9 = 5.0f;
            } else {
                f9 = 96.0f;
            }
            if (z7) {
                f10 = 96.0f;
            } else {
                f10 = 5.0f;
            }
            frameLayout.addView(hl1Var4, eff.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            jl1Var.O.addView(new qua(context, (hd9) null), eff.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            jl1Var.O.addView(frameLayout2, eff.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            jl1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            f8c.D(jl1Var.x, d7c.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = jl1Var.x;
            int i16 = d7c.A6;
            f8c.X(editTextBoldCursor2, i16, null);
            jl1Var.x.setBackgroundDrawable(null);
            jl1Var.x.setPadding(0, 0, 0, cn.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = jl1Var.x;
            if (uo6.a0) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            editTextBoldCursor3.setGravity(i10);
            jl1Var.x.setInputType(180225);
            jl1Var.x.setImeOptions(6);
            jl1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            jl1Var.x.setHint(uo6.M0(2131751382, null));
            f8c.v(jl1Var.x, i16, null);
            jl1Var.x.setCursorSize(cn.M(20.0f));
            jl1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(jl1Var.x, eff.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            jl1Var.x.setOnEditorActionListener(new TextView.OnEditorActionListener(jl1Var) {
                public final jl1 b;

                {
                    this.b = jl1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i162, KeyEvent keyEvent) {
                    byte b = r2;
                    jl1 jl1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i162 != 5 || TextUtils.isEmpty(jl1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            jl1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i162 != 6) {
                                return false;
                            }
                            jl1Var2.o0();
                            return true;
                    }
                }
            });
            m4c m4cVar = new m4c(context, jl1Var.resourceProvider);
            jl1Var.X = m4cVar;
            m4cVar.setText(uo6.M0(2131751385, null));
            jl1Var.O.addView(jl1Var.X, eff.o(-1, -2));
            y3b y3bVar = jl1Var.a;
            if (y3bVar != null && i11 == 0 && (hl1Var = jl1Var.c) != null) {
                if (hl1Var.a.length() <= 0) {
                    z2 = false;
                }
                y3bVar.a(z2, false);
            }
        } else if (i11 == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(jl1Var.b, eff.g());
            jl1Var.fragmentView = frameLayout3;
            cq7 messagesController = jl1Var.getMessagesController();
            long j = jl1Var.m0;
            TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
            if (O0 != null && (!fh2.T(O0) || fh2.n0(O0))) {
                z = true;
            } else {
                z = false;
            }
            jl1Var.M = z;
            v3b v3bVar2 = jl1Var.simpleActionBar;
            if (z) {
                i2 = 2131749042;
            } else {
                i2 = 2131752222;
            }
            v3bVar2.setTitle(uo6.M0(i2, null));
            tr5 tr5Var = new tr5(context, 23);
            jl1Var.K = tr5Var;
            tr5Var.setHeight(46);
            tr5 tr5Var2 = jl1Var.K;
            if (jl1Var.M) {
                i3 = 2131749033;
            } else {
                i3 = 2131752200;
            }
            tr5Var2.setText(uo6.M0(i3, null));
            jl1Var.O.addView(jl1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            jl1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            jl1Var.O.addView(jl1Var.J, eff.o(-1, -2));
            jl1Var.U = new bj9(context, false);
            Boolean bool = jl1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                jl1Var.e0 = true;
            }
            boolean z8 = jl1Var.M;
            bj9 bj9Var = jl1Var.U;
            if (z8) {
                bj9Var.b(uo6.M0(2131748277, null), uo6.M0(2131748276, null), false, !jl1Var.e0);
            } else {
                bj9Var.b(uo6.M0(2131752247, null), uo6.M0(2131752244, null), false, !jl1Var.e0);
            }
            jl1Var.U.setOnClickListener(new cl1(jl1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                jl1Var.J.addView(jl1Var.U, eff.o(-1, -2));
            }
            jl1Var.V = new bj9(context, false);
            if (bool != null && bool.booleanValue()) {
                jl1Var.e0 = false;
            }
            boolean z9 = jl1Var.M;
            bj9 bj9Var2 = jl1Var.V;
            if (z9) {
                bj9Var2.b(uo6.M0(2131748280, null), uo6.M0(2131748279, null), false, jl1Var.e0);
            } else {
                bj9Var2.b(uo6.M0(2131752258, null), uo6.M0(2131752257, null), false, jl1Var.e0);
            }
            jl1Var.V.setOnClickListener(new cl1(jl1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                jl1Var.J.addView(jl1Var.V, eff.o(-1, -2));
            }
            qua quaVar = new qua(context, (hd9) null);
            jl1Var.d = quaVar;
            jl1Var.O.addView(quaVar, eff.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            jl1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            jl1Var.O.addView(jl1Var.Q, eff.o(-1, -2));
            tr5 tr5Var3 = new tr5(context, 23);
            jl1Var.Z = tr5Var3;
            jl1Var.Q.addView(tr5Var3);
            LinearLayout linearLayout3 = new LinearLayout(context);
            jl1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            jl1Var.Q.addView(jl1Var.R, eff.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            jl1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(cq7.w1(jl1Var.currentAccount).S2 + "/");
            jl1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = jl1Var.L;
            int i17 = d7c.B6;
            f8c.D(editTextBoldCursor5, i17, null);
            EditTextBoldCursor editTextBoldCursor6 = jl1Var.L;
            int i18 = d7c.A6;
            f8c.X(editTextBoldCursor6, i18, null);
            jl1Var.L.setMaxLines(1);
            jl1Var.L.setLines(1);
            jl1Var.L.setEnabled(false);
            jl1Var.L.setBackgroundDrawable(null);
            jl1Var.L.setPadding(0, 0, 0, 0);
            jl1Var.L.setSingleLine(true);
            jl1Var.L.setInputType(163840);
            jl1Var.L.setImeOptions(6);
            jl1Var.R.addView(jl1Var.L, eff.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            jl1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            f8c.D(jl1Var.x, i17, null);
            f8c.X(jl1Var.x, i18, null);
            jl1Var.x.setMaxLines(1);
            jl1Var.x.setLines(1);
            jl1Var.x.setBackgroundDrawable(null);
            jl1Var.x.setPadding(0, 0, 0, 0);
            jl1Var.x.setSingleLine(true);
            jl1Var.x.setInputType(163872);
            jl1Var.x.setImeOptions(6);
            jl1Var.x.setHint(uo6.M0(2131752190, null));
            f8c.v(jl1Var.x, i18, null);
            jl1Var.x.setCursorSize(cn.M(20.0f));
            jl1Var.x.setCursorWidth(1.5f);
            jl1Var.R.addView(jl1Var.x, eff.o(-1, 36));
            jl1Var.x.addTextChangedListener(new il1(jl1Var, (byte) 1));
            LinearLayout linearLayout4 = new LinearLayout(context);
            jl1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            jl1Var.Q.addView(jl1Var.S, eff.o(-1, -2));
            ni6 ni6Var = new ni6(context, jl1Var, null, true, fh2.T(jl1Var.getMessagesController().O0(Long.valueOf(j))));
            jl1Var.T = ni6Var;
            ni6Var.b(true);
            jl1Var.T.e(0, null, false);
            jl1Var.S.addView(jl1Var.T);
            wh1 wh1Var = new wh1((byte) 1, context, jl1Var);
            jl1Var.Y = wh1Var;
            f8c.G(wh1Var, d7c.D6, null);
            f8c.C(jl1Var.Y, d7c.E6, null);
            jl1Var.Y.setTextSize(1, 15.0f);
            wh1 wh1Var2 = jl1Var.Y;
            if (uo6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            wh1Var2.setGravity(i4);
            jl1Var.Y.setVisibility(8);
            jl1Var.Y.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
            LinearLayout linearLayout5 = jl1Var.Q;
            wh1 wh1Var3 = jl1Var.Y;
            if (uo6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            linearLayout5.addView(wh1Var3, eff.t(-2, -2, i5, 20, 3, 20, 7));
            m4c m4cVar2 = new m4c(context, jl1Var.resourceProvider);
            jl1Var.W = m4cVar2;
            jl1Var.O.addView(m4cVar2, eff.o(-1, -2));
            zn6 zn6Var = new zn6(context);
            jl1Var.k0 = zn6Var;
            jl1Var.O.addView(zn6Var, eff.o(-1, -2));
            LinearLayout linearLayout6 = new LinearLayout(context);
            jl1Var.P = linearLayout6;
            linearLayout6.setOrientation(1);
            jl1Var.O.addView(jl1Var.P, eff.o(-1, -2));
            m4c m4cVar3 = new m4c(context, jl1Var.resourceProvider);
            jl1Var.i0 = m4cVar3;
            jl1Var.O.addView(m4cVar3, eff.o(-1, -2));
            jl1Var.t0();
        }
        return jl1Var.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.U) {
            ef efVar = this.y0;
            if (efVar != null) {
                try {
                    efVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
            s0(false);
            this.v0 = false;
        } else if (i == v28.T) {
            ef efVar2 = this.y0;
            if (efVar2 != null) {
                try {
                    efVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            }
            long longValue = ((Long) objArr[0]).longValue();
            Bundle bundle = new Bundle();
            bundle.putInt("step", 1);
            bundle.putLong("chat_id", longValue);
            bundle.putBoolean("canCreatePublic", this.n0);
            Boolean bool = this.o0;
            if (bool != null) {
                bundle.putBoolean("forcePublic", bool.booleanValue());
            }
            if (this.p0 != null || this.q0 != null || this.r0 != null) {
                cq7.w1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            jl1 jl1Var = new jl1(bundle);
            jl1Var.x0 = this.x0;
            presentFragment(jl1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        i06 i06Var = this.w;
        if (i06Var != null && i06Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        i06 i06Var = this.w;
        if ((i06Var == null || dialog != i06Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final tfa getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        hl1 hl1Var = this.c;
        int i = d7c.e6;
        arrayList.add(new h8c(hl1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        hl1 hl1Var2 = this.c;
        int i2 = d7c.f6;
        arrayList.add(new h8c(hl1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = d7c.c6;
        arrayList.add(new h8c(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.k0, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, d7c.b6));
        arrayList.add(new h8c(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.V, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        return arrayList;
    }

    public final void i0() {
        int v0 = d7c.v0(null, d7c.I7, false);
        int v02 = d7c.v0(null, d7c.J7, false);
        int v03 = d7c.v0(null, d7c.K7, false);
        int v04 = d7c.v0(null, d7c.L7, false);
        int v05 = d7c.v0(null, d7c.M7, false);
        int v06 = d7c.v0(null, d7c.N7, false);
        int v07 = d7c.v0(null, d7c.O7, false) + ((v06 + ((v05 + ((v04 + ((v03 + ((v02 + ((v0 + (d7c.v0(null, d7c.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v07 != this.A0) {
            this.A0 = v07;
            LinearLayout linearLayout = this.P;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.P.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.p(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str) {
        if (str != null && str.length() > 0) {
            this.Y.setVisibility(0);
        } else {
            this.Y.setVisibility(8);
        }
        bl1 bl1Var = this.c0;
        if (bl1Var != null) {
            cn.r(bl1Var);
            this.c0 = null;
            this.b0 = null;
            if (this.a0 != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.a0, true);
            }
        }
        this.d0 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        this.Y.setText(uo6.M0(2131748544, null));
                        wh1 wh1Var = this.Y;
                        int i2 = d7c.j7;
                        wh1Var.setTag(Integer.valueOf(i2));
                        f8c.X(this.Y, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.Y.setText(uo6.M0(2131748548, null));
                        wh1 wh1Var2 = this.Y;
                        int i3 = d7c.j7;
                        wh1Var2.setTag(Integer.valueOf(i3));
                        f8c.X(this.Y, i3, null);
                        return;
                    }
                }
            } else {
                this.Y.setText(uo6.M0(2131748548, null));
                wh1 wh1Var3 = this.Y;
                int i4 = d7c.j7;
                wh1Var3.setTag(Integer.valueOf(i4));
                f8c.X(this.Y, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            wh1 wh1Var4 = this.Y;
            if (length > 32) {
                wh1Var4.setText(uo6.M0(2131748547, null));
                wh1 wh1Var5 = this.Y;
                int i5 = d7c.j7;
                wh1Var5.setTag(Integer.valueOf(i5));
                f8c.X(this.Y, i5, null);
                return;
            }
            wh1Var4.setText(uo6.M0(2131748561, null));
            wh1 wh1Var6 = this.Y;
            int i6 = d7c.z6;
            wh1Var6.setTag(Integer.valueOf(i6));
            f8c.X(this.Y, i6, null);
            this.b0 = str;
            bl1 bl1Var2 = new bl1(this, str, (byte) 0);
            this.c0 = bl1Var2;
            cn.h3(bl1Var2, 300L);
            return;
        }
        this.Y.setText(uo6.M0(2131748546, null));
        wh1 wh1Var7 = this.Y;
        int i7 = d7c.j7;
        wh1Var7.setTag(Integer.valueOf(i7));
        f8c.X(this.Y, i7, null);
    }

    public final void k0(String str) {
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
        tLMethod_channels_checkUsername.username = str;
        tLMethod_channels_checkUsername.channel = cq7.w1(this.currentAccount).j1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new dq0(this, str, tLMethod_channels_checkUsername, (byte) 14), 2);
    }

    public final void l0(TLRPC.Chat chat) {
        TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
        tLMethod_channels_updateUsername.channel = cq7.k1(chat);
        tLMethod_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_updateUsername, new al1(this, (byte) 2), 64);
    }

    public final void m0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            efVar.X = cn.W2(uo6.a0("RevokeLinkAlert", null, 2131745583, cq7.w1(i).S2 + "/" + fh2.K(currentChannel, false), currentChannel.title));
        } else {
            efVar.X = cn.W2(uo6.a0("RevokeLinkAlertChannel", null, 2131745582, cq7.w1(i).S2 + "/" + fh2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.j(uo6.M0(2131745585, null), new e31(this, currentChannel, (byte) 10));
        showDialog(efVar);
    }

    public final void n0(ef efVar) {
        this.v0 = false;
        this.u0 = false;
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        s0(false);
        efVar.dismiss();
    }

    public final void o0() {
        zk1 zk1Var = this.z0;
        int i = this.l0;
        if (i == 0) {
            if (getParentActivity() != null) {
                if (this.v0) {
                    q0();
                } else if (this.c.a.length() == 0) {
                    Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator != null) {
                        vibrator.vibrate(200L);
                    }
                    cn.D3(this.c);
                } else {
                    this.v0 = true;
                    cn.h3(zk1Var, 200L);
                    if (this.w.g()) {
                        this.u0 = true;
                    } else {
                        this.w0 = Integer.valueOf(cq7.w1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    }
                }
            }
        } else if (i == 1) {
            boolean z = this.e0;
            long j = this.m0;
            if (!z) {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = uo6.M0(2131752245, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131752246, null);
                    alertDialog$Builder.j(uo6.M0(2131751964, null), null);
                    showDialog(efVar);
                    return;
                } else if (!this.d0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    cn.D3(this.Y);
                    return;
                } else {
                    cn.h3(zk1Var, 200L);
                    cq7 w1 = cq7.w1(this.currentAccount);
                    String str = this.b0;
                    zk1 zk1Var2 = new zk1(this, (byte) 3);
                    zk1 zk1Var3 = new zk1(this, (byte) 4);
                    TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                    long j2 = this.m0;
                    tLMethod_channels_updateUsername.channel = w1.j1(j2);
                    tLMethod_channels_updateUsername.username = str;
                    w1.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new zm7(w1, j2, str, zk1Var2, this, tLMethod_channels_updateUsername, zk1Var3), 64);
                }
            } else {
                vwc vwcVar = this.x0;
                if (vwcVar != null) {
                    vwcVar.a(this, Long.valueOf(j));
                }
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new ap5(bundle), true);
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        hl1 hl1Var = this.c;
        if (hl1Var != null && hl1Var.e) {
            if (z) {
                hl1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        v28.f(this.currentAccount).b(this, v28.T);
        v28.f(this.currentAccount).b(this, v28.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            cq7 messagesController = getMessagesController();
            long j = this.m0;
            TLRPC.ChatFull P0 = messagesController.P0(j);
            if (P0 != null) {
                this.g0 = P0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
                tLMethod_messages_getExportedChatInvites.peer = getMessagesController().n1(-j);
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().u1(getUserConfig().f());
                tLMethod_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getExportedChatInvites, new al1(this, (byte) 3));
            }
        }
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.a = this;
            i06Var.b = this;
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        v28.f(this.currentAccount).n(this, v28.T);
        v28.f(this.currentAccount).n(this, v28.U);
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.c();
        }
        cn.C2(getParentActivity(), this.classGuid);
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.u();
        }
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        hl1 hl1Var = this.c;
        if (hl1Var != null) {
            hl1Var.v();
        }
        cn.Z2(getParentActivity(), this.classGuid);
        i06 i06Var = this.w;
        if (i06Var != null) {
            i06Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            zn6 zn6Var = this.k0;
            if (zn6Var != null && zn6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(d7c.v0(null, d7c.b6, false));
            }
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.l0 != 1) {
            this.c.requestFocus();
            hl1 hl1Var = this.c;
            y04 y04Var = hl1Var.a;
            y04Var.requestFocus();
            d14 d14Var = hl1Var.T;
            if (d14Var != null) {
                ((y42) ((wvd) d14Var).b).v(y04Var);
            } else {
                cn.I3(y04Var);
            }
        }
    }

    public final void p0(boolean z, boolean z2) {
        if (this.h == null) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        if (z2) {
            this.n = new AnimatorSet();
            if (z) {
                this.r.setVisibility(0);
                AnimatorSet animatorSet2 = this.n;
                fl1 fl1Var = this.h;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(fl1Var, property, 0.0f), ObjectAnimator.ofFloat(this.r, property, 1.0f));
            } else {
                if (this.h.getVisibility() != 0) {
                    this.h.setAlpha(0.0f);
                }
                this.h.setVisibility(0);
                AnimatorSet animatorSet3 = this.n;
                fl1 fl1Var2 = this.h;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(fl1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.r, property2, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new a8((byte) 12, this, z));
            this.n.start();
            return;
        }
        fl1 fl1Var3 = this.h;
        if (z) {
            fl1Var3.setAlpha(1.0f);
            this.h.setVisibility(4);
            this.r.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        fl1Var3.setAlpha(1.0f);
        this.h.setVisibility(0);
        this.r.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void q0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = uo6.M0(2131744285, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131744286, null);
        alertDialog$Builder.j(uo6.M0(2131742658, null), null);
        alertDialog$Builder.g(uo6.M0(2131744294, null), new ye1(this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    public final void r0() {
        if (getParentActivity() == null) {
            return;
        }
        ph6 ph6Var = new ph6(2, this.currentAccount, null, getParentActivity(), this);
        ph6Var.p2 = true;
        ph6Var.B2 = new zk1(this, (byte) 2);
        showDialog(ph6Var);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            i06 i06Var = this.w;
            if (i06Var != null) {
                i06Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                hl1 hl1Var = this.c;
                if (hl1Var != null) {
                    hl1Var.setText(string);
                } else {
                    this.I = string;
                }
            }
        }
    }

    public final void s0(boolean z) {
        if (!z) {
            cn.r(this.z0);
        }
        y3b y3bVar = this.a;
        if (y3bVar != null) {
            y3bVar.b(z);
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            i06 i06Var = this.w;
            if (i06Var != null && (str = i06Var.f) != null) {
                bundle.putString("path", str);
            }
            hl1 hl1Var = this.c;
            if (hl1Var != null) {
                String obj = hl1Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    public final void t0() {
        int i;
        String M0;
        int i2;
        int i3;
        int M;
        int i4;
        String M02;
        if (this.d == null) {
            return;
        }
        int i5 = 8;
        String str = null;
        if (!this.e0 && !this.n0) {
            this.W.setText(uo6.M0(2131752476, null));
            m4c m4cVar = this.W;
            int i6 = d7c.j7;
            m4cVar.setTag(Integer.valueOf(i6));
            f8c.X(this.W.getTextView(), i6, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z = this.h0;
            zn6 zn6Var = this.k0;
            if (z) {
                zn6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                zn6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        } else {
            m4c m4cVar2 = this.W;
            int i7 = d7c.v6;
            m4cVar2.setTag(Integer.valueOf(i7));
            f8c.X(this.W.getTextView(), i7, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.M;
            m4c m4cVar3 = this.W;
            boolean z3 = this.e0;
            if (z2) {
                if (z3) {
                    i4 = 2131748278;
                } else {
                    i4 = 2131748275;
                }
                m4cVar3.setText(uo6.M0(i4, null));
                tr5 tr5Var = this.Z;
                if (this.e0) {
                    M02 = uo6.M0(2131752334, null);
                } else {
                    M02 = uo6.M0(2131752316, null);
                }
                tr5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131752256;
                } else {
                    i = 2131752191;
                }
                m4cVar3.setText(uo6.M0(i, null));
                tr5 tr5Var2 = this.Z;
                if (this.e0) {
                    M0 = uo6.M0(2131752334, null);
                } else {
                    M0 = uo6.M0(2131752316, null);
                }
                tr5Var2.setText(M0);
            }
            LinearLayout linearLayout = this.R;
            if (this.e0) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.S;
            if (this.e0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
            LinearLayout linearLayout3 = this.Q;
            if (this.e0) {
                M = 0;
            } else {
                M = cn.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            ni6 ni6Var = this.T;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.g0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            }
            ni6Var.setLink(str);
            wh1 wh1Var = this.Y;
            if (!this.e0 && wh1Var.length() != 0) {
                i5 = 0;
            }
            wh1Var.setVisibility(i5);
        }
        this.U.a(!this.e0);
        this.V.a(this.e0);
        this.x.clearFocus();
        cn.x1(this.x);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void a0() {
    }
}
