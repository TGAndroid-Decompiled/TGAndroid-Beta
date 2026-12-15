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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class sj1 extends e implements ov7, iu5 {
    public TLRPC.FileLocation E;
    public String F;
    public LinearLayout G;
    public wl5 H;
    public EditTextBoldCursor I;
    public boolean J;
    public eb9 K;
    public u1 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public ac6 Q;
    public kb9 R;
    public kb9 S;
    public ovb T;
    public ovb U;
    public gg1 V;
    public wl5 W;
    public int X;
    public String Y;
    public i41 Z;
    public fva a;
    public boolean a0;
    public k7a b;
    public boolean b0;
    public qj1 c;
    public boolean c0;
    public ama d;
    public TLRPC.TL_chatInviteExported d0;
    public vc0 e;
    public boolean e0;
    public n91 f;
    public ovb f0;
    public final ArrayList g0;
    public oj1 h;
    public nh6 h0;
    public final int i0;
    public final long j0;
    public boolean k0;
    public final Boolean l0;
    public TLRPC.InputFile m0;
    public AnimatorSet n;
    public TLRPC.InputFile n0;
    public TLRPC.VideoSize o0;
    public String p0;
    public double q0;
    public pj1 r;
    public boolean r0;
    public final ad0 s;
    public boolean s0;
    public Integer t0;
    public smc u0;
    public de v0;
    public final ju5 w;
    public final jj1 w0;
    public EditTextBoldCursor x;
    public int x0;
    public TLRPC.FileLocation y;

    public sj1(Bundle bundle) {
        super(bundle);
        this.g0 = new ArrayList();
        this.k0 = true;
        this.w0 = new jj1(this, (byte) 0);
        int i = bundle.getInt("step", 0);
        this.i0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.l0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new ad0((ayb) null);
            this.w = new ju5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new kj1(this, (byte) 1));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.k0 = z;
            this.b0 = !z;
            if (!z && !this.e0) {
                this.e0 = true;
                n0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new kj1(this, (byte) 0));
            }
        }
        this.j0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final void J(float f) {
        pj1 pj1Var = this.r;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        pj1 pj1Var = this.r;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new nj1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.b7));
        hashSet.add(Integer.valueOf(eyb.a7));
        hashSet.add(Integer.valueOf(eyb.F6));
    }

    public final void c0() {
        int v0 = eyb.v0(null, eyb.I7, false);
        int v02 = eyb.v0(null, eyb.J7, false);
        int v03 = eyb.v0(null, eyb.K7, false);
        int v04 = eyb.v0(null, eyb.L7, false);
        int v05 = eyb.v0(null, eyb.M7, false);
        int v06 = eyb.v0(null, eyb.N7, false);
        int v07 = eyb.v0(null, eyb.O7, false) + ((v06 + ((v05 + ((v04 + ((v03 + ((v02 + ((v0 + (eyb.v0(null, eyb.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v07 != this.x0) {
            this.x0 = v07;
            LinearLayout linearLayout = this.M;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.M.getChildAt(i);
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
        qj1 qj1Var;
        final sj1 sj1Var = this;
        qj1 qj1Var2 = sj1Var.c;
        if (qj1Var2 != null) {
            qj1Var2.q();
        }
        boolean z2 = true;
        sj1Var.setHasOwnBackground(true);
        sj1Var.simpleActionBar.setBackButtonImage(2131231246);
        sj1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(sj1Var, (byte) 23));
        cva cvaVar = sj1Var.simpleActionBar;
        int i11 = sj1Var.i0;
        if (i11 == 0) {
            i = 2131751712;
        } else if (sj1Var.u0 == null) {
            i = 2131747896;
        } else {
            i = 2131751313;
        }
        sj1Var.a = cvaVar.C(1, ii6.M0(i, null), null, null);
        u1 u1Var = new u1(context, (byte) 9);
        sj1Var.L = u1Var;
        u1Var.setOrientation(1);
        k7a k7aVar = new k7a(context, sj1Var.L, sj1Var.resourceProvider, false);
        sj1Var.b = k7aVar;
        k7aVar.setFillViewport(true);
        sj1Var.b.setDrawBackground(true);
        sj1Var.b.setOverScrollMode(0);
        sj1Var.b.addView(sj1Var.L, new FrameLayout.LayoutParams(-1, -2));
        if (i11 == 0) {
            sj1Var.simpleActionBar.setTitle(ii6.M0(2131747997, null));
            rz0 rz0Var = new rz0(sj1Var, context, (byte) 1);
            rz0Var.setOnTouchListener(new s8((byte) 24));
            rz0Var.addView(sj1Var.b, j3f.g());
            sj1Var.fragmentView = rz0Var;
            FrameLayout frameLayout = new FrameLayout(context);
            sj1Var.L.addView(frameLayout, j3f.o(-1, -2));
            vc0 vc0Var = new vc0((byte) 2, context, sj1Var);
            sj1Var.e = vc0Var;
            vc0Var.setRoundRadius(bm.M(32.0f));
            ad0 ad0Var = sj1Var.s;
            ad0Var.j(5L, null, null, null);
            sj1Var.e.setImageDrawable(ad0Var);
            vc0 vc0Var2 = sj1Var.e;
            boolean z3 = ii6.a0;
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
            frameLayout.addView(vc0Var2, j3f.d(64, 64.0f, i12, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            n91 n91Var = new n91(sj1Var, context, paint, (byte) 1);
            sj1Var.f = n91Var;
            n91Var.setContentDescription(ii6.M0(2131752171, null));
            n91 n91Var2 = sj1Var.f;
            boolean z4 = ii6.a0;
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
            frameLayout.addView(n91Var2, j3f.d(64, 64.0f, i13, f3, 12.0f, f4, 12.0f));
            sj1Var.f.setOnClickListener(new lj1(sj1Var, (byte) 1));
            sj1Var.K = new eb9(2131623959, bm.M(60.0f), bm.M(60.0f), false, null);
            oj1 oj1Var = new oj1((byte) 0, context, sj1Var);
            sj1Var.h = oj1Var;
            oj1Var.setScaleType(ImageView.ScaleType.CENTER);
            sj1Var.h.setAnimation(sj1Var.K);
            sj1Var.h.setEnabled(false);
            sj1Var.h.setClickable(false);
            sj1Var.h.setPadding(bm.M(0.0f), 0, 0, bm.M(1.0f));
            oj1 oj1Var2 = sj1Var.h;
            boolean z5 = ii6.a0;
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
            frameLayout.addView(oj1Var2, j3f.d(64, 64.0f, i14, f5, 12.0f, f6, 12.0f));
            pj1 pj1Var = new pj1(sj1Var, context, (byte) 0);
            sj1Var.r = pj1Var;
            pj1Var.setSize(bm.M(30.0f));
            sj1Var.r.setProgressColor(-1);
            sj1Var.r.setNoProgress(false);
            pj1 pj1Var2 = sj1Var.r;
            boolean z6 = ii6.a0;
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
            frameLayout.addView(pj1Var2, j3f.d(64, 64.0f, i15, f7, 12.0f, f8, 12.0f));
            sj1Var.j0(false, false);
            qj1 qj1Var3 = new qj1(context, rz0Var, sj1Var, 0, false, null, (byte) 0);
            sj1Var = sj1Var;
            sj1Var.c = qj1Var3;
            qj1Var3.K = true;
            qj1Var3.setHint(ii6.M0(2131751083, null));
            String str = sj1Var.F;
            if (str != null) {
                sj1Var.c.setText(str);
                sj1Var.F = null;
            }
            sj1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            sj1Var.c.getEditText().setSingleLine(true);
            sj1Var.c.getEditText().setImeOptions(5);
            sj1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(sj1Var) {
                public final sj1 b;

                {
                    this.b = sj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
                    byte b = r2;
                    sj1 sj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i16 != 5 || TextUtils.isEmpty(sj1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            sj1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i16 != 6) {
                                return false;
                            }
                            sj1Var2.i0();
                            return true;
                    }
                }
            });
            sj1Var.c.getEditText().addTextChangedListener(new rj1(sj1Var, (byte) 0));
            qj1 qj1Var4 = sj1Var.c;
            boolean z7 = ii6.a0;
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
            frameLayout.addView(qj1Var4, j3f.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            sj1Var.L.addView(new ama(context, (qs9) null), j3f.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            sj1Var.L.addView(frameLayout2, j3f.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            sj1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            gzb.D(sj1Var.x, eyb.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = sj1Var.x;
            int i16 = eyb.A6;
            gzb.X(editTextBoldCursor2, i16, null);
            sj1Var.x.setBackgroundDrawable(null);
            sj1Var.x.setPadding(0, 0, 0, bm.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = sj1Var.x;
            if (ii6.a0) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            editTextBoldCursor3.setGravity(i10);
            sj1Var.x.setInputType(180225);
            sj1Var.x.setImeOptions(6);
            sj1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            sj1Var.x.setHint(ii6.M0(2131751418, null));
            gzb.v(sj1Var.x, i16, null);
            sj1Var.x.setCursorSize(bm.M(20.0f));
            sj1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(sj1Var.x, j3f.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            sj1Var.x.setOnEditorActionListener(new TextView.OnEditorActionListener(sj1Var) {
                public final sj1 b;

                {
                    this.b = sj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i162, KeyEvent keyEvent) {
                    byte b = r2;
                    sj1 sj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i162 != 5 || TextUtils.isEmpty(sj1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            sj1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i162 != 6) {
                                return false;
                            }
                            sj1Var2.i0();
                            return true;
                    }
                }
            });
            ovb ovbVar = new ovb(context, sj1Var.resourceProvider);
            sj1Var.U = ovbVar;
            ovbVar.setText(ii6.M0(2131751421, null));
            sj1Var.L.addView(sj1Var.U, j3f.o(-1, -2));
            fva fvaVar = sj1Var.a;
            if (fvaVar != null && i11 == 0 && (qj1Var = sj1Var.c) != null) {
                if (qj1Var.a.length() <= 0) {
                    z2 = false;
                }
                fvaVar.a(z2, false);
            }
        } else if (i11 == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(sj1Var.b, j3f.g());
            sj1Var.fragmentView = frameLayout3;
            mj7 messagesController = sj1Var.getMessagesController();
            long j = sj1Var.j0;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (M0 != null && (!bf2.T(M0) || bf2.n0(M0))) {
                z = true;
            } else {
                z = false;
            }
            sj1Var.J = z;
            cva cvaVar2 = sj1Var.simpleActionBar;
            if (z) {
                i2 = 2131749121;
            } else {
                i2 = 2131752257;
            }
            cvaVar2.setTitle(ii6.M0(i2, null));
            wl5 wl5Var = new wl5(context, 23);
            sj1Var.H = wl5Var;
            wl5Var.setHeight(46);
            wl5 wl5Var2 = sj1Var.H;
            if (sj1Var.J) {
                i3 = 2131749112;
            } else {
                i3 = 2131752235;
            }
            wl5Var2.setText(ii6.M0(i3, null));
            sj1Var.L.addView(sj1Var.H);
            LinearLayout linearLayout = new LinearLayout(context);
            sj1Var.G = linearLayout;
            linearLayout.setOrientation(1);
            sj1Var.L.addView(sj1Var.G, j3f.o(-1, -2));
            sj1Var.R = new kb9(context, false);
            Boolean bool = sj1Var.l0;
            if (bool != null && !bool.booleanValue()) {
                sj1Var.b0 = true;
            }
            boolean z8 = sj1Var.J;
            kb9 kb9Var = sj1Var.R;
            if (z8) {
                kb9Var.b(ii6.M0(2131748356, null), ii6.M0(2131748355, null), false, !sj1Var.b0);
            } else {
                kb9Var.b(ii6.M0(2131752282, null), ii6.M0(2131752279, null), false, !sj1Var.b0);
            }
            sj1Var.R.setOnClickListener(new lj1(sj1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                sj1Var.G.addView(sj1Var.R, j3f.o(-1, -2));
            }
            sj1Var.S = new kb9(context, false);
            if (bool != null && bool.booleanValue()) {
                sj1Var.b0 = false;
            }
            boolean z9 = sj1Var.J;
            kb9 kb9Var2 = sj1Var.S;
            if (z9) {
                kb9Var2.b(ii6.M0(2131748359, null), ii6.M0(2131748358, null), false, sj1Var.b0);
            } else {
                kb9Var2.b(ii6.M0(2131752293, null), ii6.M0(2131752292, null), false, sj1Var.b0);
            }
            sj1Var.S.setOnClickListener(new lj1(sj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                sj1Var.G.addView(sj1Var.S, j3f.o(-1, -2));
            }
            ama amaVar = new ama(context, (qs9) null);
            sj1Var.d = amaVar;
            sj1Var.L.addView(amaVar, j3f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            sj1Var.N = linearLayout2;
            linearLayout2.setOrientation(1);
            sj1Var.L.addView(sj1Var.N, j3f.o(-1, -2));
            wl5 wl5Var3 = new wl5(context, 23);
            sj1Var.W = wl5Var3;
            sj1Var.N.addView(wl5Var3);
            LinearLayout linearLayout3 = new LinearLayout(context);
            sj1Var.O = linearLayout3;
            linearLayout3.setOrientation(0);
            sj1Var.N.addView(sj1Var.O, j3f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            sj1Var.I = editTextBoldCursor4;
            editTextBoldCursor4.setText(mj7.s1(sj1Var.currentAccount).P2 + "/");
            sj1Var.I.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = sj1Var.I;
            int i17 = eyb.B6;
            gzb.D(editTextBoldCursor5, i17, null);
            EditTextBoldCursor editTextBoldCursor6 = sj1Var.I;
            int i18 = eyb.A6;
            gzb.X(editTextBoldCursor6, i18, null);
            sj1Var.I.setMaxLines(1);
            sj1Var.I.setLines(1);
            sj1Var.I.setEnabled(false);
            sj1Var.I.setBackgroundDrawable(null);
            sj1Var.I.setPadding(0, 0, 0, 0);
            sj1Var.I.setSingleLine(true);
            sj1Var.I.setInputType(163840);
            sj1Var.I.setImeOptions(6);
            sj1Var.O.addView(sj1Var.I, j3f.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            sj1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            gzb.D(sj1Var.x, i17, null);
            gzb.X(sj1Var.x, i18, null);
            sj1Var.x.setMaxLines(1);
            sj1Var.x.setLines(1);
            sj1Var.x.setBackgroundDrawable(null);
            sj1Var.x.setPadding(0, 0, 0, 0);
            sj1Var.x.setSingleLine(true);
            sj1Var.x.setInputType(163872);
            sj1Var.x.setImeOptions(6);
            sj1Var.x.setHint(ii6.M0(2131752225, null));
            gzb.v(sj1Var.x, i18, null);
            sj1Var.x.setCursorSize(bm.M(20.0f));
            sj1Var.x.setCursorWidth(1.5f);
            sj1Var.O.addView(sj1Var.x, j3f.o(-1, 36));
            sj1Var.x.addTextChangedListener(new rj1(sj1Var, (byte) 1));
            LinearLayout linearLayout4 = new LinearLayout(context);
            sj1Var.P = linearLayout4;
            linearLayout4.setOrientation(1);
            sj1Var.N.addView(sj1Var.P, j3f.o(-1, -2));
            ac6 ac6Var = new ac6(context, sj1Var, null, true, bf2.T(sj1Var.getMessagesController().M0(Long.valueOf(j))));
            sj1Var.Q = ac6Var;
            ac6Var.b(true);
            sj1Var.Q.e(0, null, false);
            sj1Var.P.addView(sj1Var.Q);
            gg1 gg1Var = new gg1((byte) 1, context, sj1Var);
            sj1Var.V = gg1Var;
            gzb.G(gg1Var, eyb.D6, null);
            gzb.C(sj1Var.V, eyb.E6, null);
            sj1Var.V.setTextSize(1, 15.0f);
            gg1 gg1Var2 = sj1Var.V;
            if (ii6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            gg1Var2.setGravity(i4);
            sj1Var.V.setVisibility(8);
            sj1Var.V.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
            LinearLayout linearLayout5 = sj1Var.N;
            gg1 gg1Var3 = sj1Var.V;
            if (ii6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            linearLayout5.addView(gg1Var3, j3f.t(-2, -2, i5, 20, 3, 20, 7));
            ovb ovbVar2 = new ovb(context, sj1Var.resourceProvider);
            sj1Var.T = ovbVar2;
            sj1Var.L.addView(ovbVar2, j3f.o(-1, -2));
            nh6 nh6Var = new nh6(context);
            sj1Var.h0 = nh6Var;
            sj1Var.L.addView(nh6Var, j3f.o(-1, -2));
            LinearLayout linearLayout6 = new LinearLayout(context);
            sj1Var.M = linearLayout6;
            linearLayout6.setOrientation(1);
            sj1Var.L.addView(sj1Var.M, j3f.o(-1, -2));
            ovb ovbVar3 = new ovb(context, sj1Var.resourceProvider);
            sj1Var.f0 = ovbVar3;
            sj1Var.L.addView(ovbVar3, j3f.o(-1, -2));
            sj1Var.n0();
        }
        return sj1Var.fragmentView;
    }

    public final void d0(String str) {
        if (str != null && str.length() > 0) {
            this.V.setVisibility(0);
        } else {
            this.V.setVisibility(8);
        }
        i41 i41Var = this.Z;
        if (i41Var != null) {
            bm.r(i41Var);
            this.Z = null;
            this.Y = null;
            if (this.X != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
            }
        }
        this.a0 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        this.V.setText(ii6.M0(2131748623, null));
                        gg1 gg1Var = this.V;
                        int i2 = eyb.j7;
                        gg1Var.setTag(Integer.valueOf(i2));
                        gzb.X(this.V, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.V.setText(ii6.M0(2131748627, null));
                        gg1 gg1Var2 = this.V;
                        int i3 = eyb.j7;
                        gg1Var2.setTag(Integer.valueOf(i3));
                        gzb.X(this.V, i3, null);
                        return;
                    }
                }
            } else {
                this.V.setText(ii6.M0(2131748627, null));
                gg1 gg1Var3 = this.V;
                int i4 = eyb.j7;
                gg1Var3.setTag(Integer.valueOf(i4));
                gzb.X(this.V, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            gg1 gg1Var4 = this.V;
            if (length > 32) {
                gg1Var4.setText(ii6.M0(2131748626, null));
                gg1 gg1Var5 = this.V;
                int i5 = eyb.j7;
                gg1Var5.setTag(Integer.valueOf(i5));
                gzb.X(this.V, i5, null);
                return;
            }
            gg1Var4.setText(ii6.M0(2131748640, null));
            gg1 gg1Var6 = this.V;
            int i6 = eyb.z6;
            gg1Var6.setTag(Integer.valueOf(i6));
            gzb.X(this.V, i6, null);
            this.Y = str;
            i41 i41Var2 = new i41(this, str, (byte) 28);
            this.Z = i41Var2;
            bm.g3(i41Var2, 300L);
            return;
        }
        this.V.setText(ii6.M0(2131748625, null));
        gg1 gg1Var7 = this.V;
        int i7 = eyb.j7;
        gg1Var7.setTag(Integer.valueOf(i7));
        gzb.X(this.V, i7, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.U) {
            de deVar = this.v0;
            if (deVar != null) {
                try {
                    deVar.dismiss();
                    this.v0 = null;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
            m0(false);
            this.s0 = false;
        } else if (i == sv7.T) {
            de deVar2 = this.v0;
            if (deVar2 != null) {
                try {
                    deVar2.dismiss();
                    this.v0 = null;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
            }
            long longValue = ((Long) objArr[0]).longValue();
            Bundle bundle = new Bundle();
            bundle.putInt("step", 1);
            bundle.putLong("chat_id", longValue);
            bundle.putBoolean("canCreatePublic", this.k0);
            Boolean bool = this.l0;
            if (bool != null) {
                bundle.putBoolean("forcePublic", bool.booleanValue());
            }
            if (this.m0 != null || this.n0 != null || this.o0 != null) {
                mj7.s1(this.currentAccount).z(longValue, null, this.m0, this.n0, this.o0, this.q0, this.p0, this.y, this.E, null);
            }
            sj1 sj1Var = new sj1(bundle);
            sj1Var.u0 = this.u0;
            presentFragment(sj1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        ju5 ju5Var = this.w;
        if (ju5Var != null && ju5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        ju5 ju5Var = this.w;
        if ((ju5Var == null || dialog != ju5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void e0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = mj7.s1(this.currentAccount).h1(this.j0);
        this.X = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new oo0(this, str, tL_channels_checkUsername, (byte) 14), 2);
    }

    public final void f0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = mj7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new kj1(this, (byte) 2), 64);
    }

    public final void g0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ii6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            deVar.U = bm.V2(ii6.a0("RevokeLinkAlert", null, 2131745661, mj7.s1(i).P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
        } else {
            deVar.U = bm.V2(ii6.a0("RevokeLinkAlertChannel", null, 2131745660, mj7.s1(i).P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        alertDialog$Builder.j(ii6.M0(2131745663, null), new q11(this, currentChannel, (byte) 10));
        showDialog(deVar);
    }

    @Override
    public final zl8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final k7a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        qj1 qj1Var = this.c;
        int i = eyb.e6;
        arrayList.add(new izb(qj1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        qj1 qj1Var2 = this.c;
        int i2 = eyb.f6;
        arrayList.add(new izb(qj1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        LinearLayout linearLayout = this.P;
        int i3 = eyb.c6;
        arrayList.add(new izb(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i3));
        arrayList.add(new izb(this.h0, 0, new Class[]{nh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (hzb) null, eyb.b6));
        arrayList.add(new izb(this.R, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i3));
        arrayList.add(new izb(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i3));
        return arrayList;
    }

    public final void h0(de deVar) {
        this.s0 = false;
        this.r0 = false;
        if (this.t0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.t0.intValue(), true);
            this.t0 = null;
        }
        m0(false);
        deVar.dismiss();
    }

    public final void i0() {
        jj1 jj1Var = this.w0;
        int i = this.i0;
        if (i == 0) {
            if (getParentActivity() != null) {
                if (this.s0) {
                    k0();
                } else if (this.c.a.length() == 0) {
                    Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator != null) {
                        vibrator.vibrate(200L);
                    }
                    bm.C3(this.c);
                } else {
                    this.s0 = true;
                    bm.g3(jj1Var, 200L);
                    if (this.w.g()) {
                        this.r0 = true;
                    } else {
                        this.t0 = Integer.valueOf(mj7.s1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    }
                }
            }
        } else if (i == 1) {
            boolean z = this.b0;
            long j = this.j0;
            if (!z) {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ii6.M0(2131752280, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = ii6.M0(2131752281, null);
                    alertDialog$Builder.j(ii6.M0(2131752000, null), null);
                    showDialog(deVar);
                    return;
                } else if (!this.a0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    bm.C3(this.V);
                    return;
                } else {
                    bm.g3(jj1Var, 200L);
                    mj7 s1 = mj7.s1(this.currentAccount);
                    String str = this.Y;
                    jj1 jj1Var2 = new jj1(this, (byte) 3);
                    jj1 jj1Var3 = new jj1(this, (byte) 4);
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    long j2 = this.j0;
                    tL_channels_updateUsername.channel = s1.h1(j2);
                    tL_channels_updateUsername.username = str;
                    s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new mg7(s1, j2, str, jj1Var2, this, tL_channels_updateUsername, jj1Var3), 64);
                }
            } else {
                smc smcVar = this.u0;
                if (smcVar != null) {
                    smcVar.a(this, Long.valueOf(j));
                }
            }
            if (this.u0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new cj5(bundle), true);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z, boolean z2) {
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
                oj1 oj1Var = this.h;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(oj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.r, property, 1.0f));
            } else {
                if (this.h.getVisibility() != 0) {
                    this.h.setAlpha(0.0f);
                }
                this.h.setVisibility(0);
                AnimatorSet animatorSet3 = this.n;
                oj1 oj1Var2 = this.h;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(oj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.r, property2, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new a8((byte) 13, this, z));
            this.n.start();
            return;
        }
        oj1 oj1Var3 = this.h;
        if (z) {
            oj1Var3.setAlpha(1.0f);
            this.h.setVisibility(4);
            this.r.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        oj1Var3.setAlpha(1.0f);
        this.h.setVisibility(0);
        this.r.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void k0() {
        if (this.v0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ii6.M0(2131744392, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.M0(2131744393, null);
        alertDialog$Builder.j(ii6.M0(2131742767, null), null);
        alertDialog$Builder.g(ii6.M0(2131744401, null), new ff1(this, (byte) 2));
        this.v0 = alertDialog$Builder.o();
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        cb6 cb6Var = new cb6(2, this.currentAccount, null, getParentActivity(), this);
        cb6Var.m2 = true;
        cb6Var.y2 = new jj1(this, (byte) 2);
        showDialog(cb6Var);
    }

    public final void m0(boolean z) {
        if (!z) {
            bm.r(this.w0);
        }
        fva fvaVar = this.a;
        if (fvaVar != null) {
            fvaVar.b(z);
        }
    }

    public final void n0() {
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
        if (!this.b0 && !this.k0) {
            this.T.setText(ii6.M0(2131752508, null));
            ovb ovbVar = this.T;
            int i6 = eyb.j7;
            ovbVar.setTag(Integer.valueOf(i6));
            gzb.X(this.T.getTextView(), i6, null);
            this.N.setVisibility(8);
            this.d.setVisibility(8);
            boolean z = this.e0;
            nh6 nh6Var = this.h0;
            if (z) {
                nh6Var.setVisibility(0);
                this.M.setVisibility(8);
                this.f0.setVisibility(8);
            } else {
                nh6Var.setVisibility(8);
                this.M.setVisibility(0);
                this.f0.setVisibility(0);
            }
        } else {
            ovb ovbVar2 = this.T;
            int i7 = eyb.v6;
            ovbVar2.setTag(Integer.valueOf(i7));
            gzb.X(this.T.getTextView(), i7, null);
            this.d.setVisibility(0);
            this.f0.setVisibility(8);
            this.M.setVisibility(8);
            this.N.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.J;
            ovb ovbVar3 = this.T;
            boolean z3 = this.b0;
            if (z2) {
                if (z3) {
                    i4 = 2131748357;
                } else {
                    i4 = 2131748354;
                }
                ovbVar3.setText(ii6.M0(i4, null));
                wl5 wl5Var = this.W;
                if (this.b0) {
                    M02 = ii6.M0(2131752369, null);
                } else {
                    M02 = ii6.M0(2131752351, null);
                }
                wl5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131752291;
                } else {
                    i = 2131752226;
                }
                ovbVar3.setText(ii6.M0(i, null));
                wl5 wl5Var2 = this.W;
                if (this.b0) {
                    M0 = ii6.M0(2131752369, null);
                } else {
                    M0 = ii6.M0(2131752351, null);
                }
                wl5Var2.setText(M0);
            }
            LinearLayout linearLayout = this.O;
            if (this.b0) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.P;
            if (this.b0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
            LinearLayout linearLayout3 = this.N;
            if (this.b0) {
                M = 0;
            } else {
                M = bm.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            ac6 ac6Var = this.Q;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.d0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            }
            ac6Var.setLink(str);
            gg1 gg1Var = this.V;
            if (!this.b0 && gg1Var.length() != 0) {
                i5 = 0;
            }
            gg1Var.setVisibility(i5);
        }
        this.R.a(!this.b0);
        this.S.a(this.b0);
        this.x.clearFocus();
        bm.w1(this.x);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        ju5 ju5Var = this.w;
        if (ju5Var != null) {
            ju5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        qj1 qj1Var = this.c;
        if (qj1Var != null && qj1Var.e) {
            if (z) {
                qj1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        sv7.f(this.currentAccount).b(this, sv7.T);
        sv7.f(this.currentAccount).b(this, sv7.U);
        if (this.i0 == 1 && !this.c0 && this.d0 == null) {
            mj7 messagesController = getMessagesController();
            long j = this.j0;
            TLRPC.ChatFull N0 = messagesController.N0(j);
            if (N0 != null) {
                this.d0 = N0.exported_invite;
            }
            if (this.d0 == null) {
                this.c0 = true;
                TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
                tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-j);
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
                tL_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new kj1(this, (byte) 3));
            }
        }
        ju5 ju5Var = this.w;
        if (ju5Var != null) {
            ju5Var.a = this;
            ju5Var.b = this;
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.t0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.t0.intValue(), true);
            this.t0 = null;
        }
        sv7.f(this.currentAccount).n(this, sv7.T);
        sv7.f(this.currentAccount).n(this, sv7.U);
        ju5 ju5Var = this.w;
        if (ju5Var != null) {
            ju5Var.c();
        }
        bm.B2(getParentActivity(), this.classGuid);
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.u();
        }
        ju5 ju5Var = this.w;
        if (ju5Var != null) {
            ju5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ju5 ju5Var = this.w;
        if (ju5Var != null) {
            ju5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        qj1 qj1Var = this.c;
        if (qj1Var != null) {
            qj1Var.v();
        }
        bm.Y2(getParentActivity(), this.classGuid);
        ju5 ju5Var = this.w;
        if (ju5Var != null) {
            ju5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            c0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            nh6 nh6Var = this.h0;
            if (nh6Var != null && nh6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(eyb.v0(null, eyb.b6, false));
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.i0 != 1) {
            this.c.requestFocus();
            qj1 qj1Var = this.c;
            fx3 fx3Var = qj1Var.a;
            fx3Var.requestFocus();
            lx3 lx3Var = qj1Var.Q;
            if (lx3Var != null) {
                ((b32) ((ckd) lx3Var).a).w(fx3Var);
            } else {
                bm.H3(fx3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.i0 == 0) {
            ju5 ju5Var = this.w;
            if (ju5Var != null) {
                ju5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                qj1 qj1Var = this.c;
                if (qj1Var != null) {
                    qj1Var.setText(string);
                } else {
                    this.F = string;
                }
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.i0 == 0) {
            ju5 ju5Var = this.w;
            if (ju5Var != null && (str = ju5Var.f) != null) {
                bundle.putString("path", str);
            }
            qj1 qj1Var = this.c;
            if (qj1Var != null) {
                String obj = qj1Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void U() {
    }
}
