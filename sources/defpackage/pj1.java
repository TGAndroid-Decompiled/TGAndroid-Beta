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
public final class pj1 extends e implements nu7, kt5 {
    public TLRPC.FileLocation E;
    public String F;
    public LinearLayout G;
    public yk5 H;
    public EditTextBoldCursor I;
    public boolean J;
    public z99 K;
    public u1 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public bb6 Q;
    public fa9 R;
    public fa9 S;
    public rtb T;
    public rtb U;
    public cg1 V;
    public yk5 W;
    public int X;
    public String Y;
    public i41 Z;
    public tta a;
    public boolean a0;
    public c6a b;
    public boolean b0;
    public nj1 c;
    public boolean c0;
    public mka d;
    public TLRPC.TL_chatInviteExported d0;
    public uc0 e;
    public boolean e0;
    public k91 f;
    public rtb f0;
    public final ArrayList g0;
    public lj1 h;
    public og6 h0;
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
    public mj1 r;
    public boolean r0;
    public final zc0 s;
    public boolean s0;
    public Integer t0;
    public qkc u0;
    public ce v0;
    public final lt5 w;
    public final gj1 w0;
    public EditTextBoldCursor x;
    public int x0;
    public TLRPC.FileLocation y;

    public pj1(Bundle bundle) {
        super(bundle);
        this.g0 = new ArrayList();
        this.k0 = true;
        this.w0 = new gj1(this, (byte) 0);
        int i = bundle.getInt("step", 0);
        this.i0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.l0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new zc0((ewb) null);
            this.w = new lt5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new hj1(this, (byte) 1));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.k0 = z;
            this.b0 = !z;
            if (!z && !this.e0) {
                this.e0 = true;
                n0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new hj1(this, (byte) 0));
            }
        }
        this.j0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final void J(float f) {
        mj1 mj1Var = this.r;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        mj1 mj1Var = this.r;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        am.f3(new kj1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.h7));
        hashSet.add(Integer.valueOf(jwb.g7));
        hashSet.add(Integer.valueOf(jwb.L6));
    }

    public final void c0() {
        int x0 = jwb.x0(null, jwb.O7, false);
        int x02 = jwb.x0(null, jwb.P7, false);
        int x03 = jwb.x0(null, jwb.Q7, false);
        int x04 = jwb.x0(null, jwb.R7, false);
        int x05 = jwb.x0(null, jwb.S7, false);
        int x06 = jwb.x0(null, jwb.T7, false);
        int x07 = jwb.x0(null, jwb.U7, false) + ((x06 + ((x05 + ((x04 + ((x03 + ((x02 + ((x0 + (jwb.x0(null, jwb.J7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (x07 != this.x0) {
            this.x0 = x07;
            LinearLayout linearLayout = this.M;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.M.getChildAt(i);
                    if (childAt instanceof mb) {
                        mb mbVar = (mb) childAt;
                        mbVar.d.p(mbVar.f);
                        mbVar.a.invalidate();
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
        nj1 nj1Var;
        final pj1 pj1Var = this;
        nj1 nj1Var2 = pj1Var.c;
        if (nj1Var2 != null) {
            nj1Var2.q();
        }
        boolean z2 = true;
        pj1Var.setHasOwnBackground(true);
        pj1Var.simpleActionBar.setBackButtonImage(2131231246);
        pj1Var.simpleActionBar.setActionBarMenuOnItemClick(new t8(pj1Var, (byte) 23));
        qta qtaVar = pj1Var.simpleActionBar;
        int i11 = pj1Var.i0;
        if (i11 == 0) {
            i = 2131751712;
        } else if (pj1Var.u0 == null) {
            i = 2131747912;
        } else {
            i = 2131751313;
        }
        pj1Var.a = qtaVar.C(1, jh6.M0(i, null), null, null);
        u1 u1Var = new u1(context, (byte) 9);
        pj1Var.L = u1Var;
        u1Var.setOrientation(1);
        c6a c6aVar = new c6a(context, pj1Var.L, pj1Var.resourceProvider, false);
        pj1Var.b = c6aVar;
        c6aVar.setFillViewport(true);
        pj1Var.b.setDrawBackground(true);
        pj1Var.b.setOverScrollMode(0);
        pj1Var.b.addView(pj1Var.L, new FrameLayout.LayoutParams(-1, -2));
        if (i11 == 0) {
            pj1Var.simpleActionBar.setTitle(jh6.M0(2131748013, null));
            rz0 rz0Var = new rz0(pj1Var, context, (byte) 1);
            rz0Var.setOnTouchListener(new r8((byte) 24));
            rz0Var.addView(pj1Var.b, b1f.g());
            pj1Var.fragmentView = rz0Var;
            FrameLayout frameLayout = new FrameLayout(context);
            pj1Var.L.addView(frameLayout, b1f.o(-1, -2));
            uc0 uc0Var = new uc0((byte) 2, context, pj1Var);
            pj1Var.e = uc0Var;
            uc0Var.setRoundRadius(am.M(32.0f));
            zc0 zc0Var = pj1Var.s;
            zc0Var.j(5L, null, null, null);
            pj1Var.e.setImageDrawable(zc0Var);
            uc0 uc0Var2 = pj1Var.e;
            boolean z3 = jh6.a0;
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
            frameLayout.addView(uc0Var2, b1f.d(64, 64.0f, i12, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            k91 k91Var = new k91(pj1Var, context, paint, (byte) 1);
            pj1Var.f = k91Var;
            k91Var.setContentDescription(jh6.M0(2131752171, null));
            k91 k91Var2 = pj1Var.f;
            boolean z4 = jh6.a0;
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
            frameLayout.addView(k91Var2, b1f.d(64, 64.0f, i13, f3, 12.0f, f4, 12.0f));
            pj1Var.f.setOnClickListener(new ij1(pj1Var, (byte) 1));
            pj1Var.K = new z99(2131623959, am.M(60.0f), am.M(60.0f), false, null);
            lj1 lj1Var = new lj1((byte) 0, context, pj1Var);
            pj1Var.h = lj1Var;
            lj1Var.setScaleType(ImageView.ScaleType.CENTER);
            pj1Var.h.setAnimation(pj1Var.K);
            pj1Var.h.setEnabled(false);
            pj1Var.h.setClickable(false);
            pj1Var.h.setPadding(am.M(0.0f), 0, 0, am.M(1.0f));
            lj1 lj1Var2 = pj1Var.h;
            boolean z5 = jh6.a0;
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
            frameLayout.addView(lj1Var2, b1f.d(64, 64.0f, i14, f5, 12.0f, f6, 12.0f));
            mj1 mj1Var = new mj1(pj1Var, context, (byte) 0);
            pj1Var.r = mj1Var;
            mj1Var.setSize(am.M(30.0f));
            pj1Var.r.setProgressColor(-1);
            pj1Var.r.setNoProgress(false);
            mj1 mj1Var2 = pj1Var.r;
            boolean z6 = jh6.a0;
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
            frameLayout.addView(mj1Var2, b1f.d(64, 64.0f, i15, f7, 12.0f, f8, 12.0f));
            pj1Var.j0(false, false);
            nj1 nj1Var3 = new nj1(context, rz0Var, pj1Var, 0, false, null, (byte) 0);
            pj1Var = pj1Var;
            pj1Var.c = nj1Var3;
            nj1Var3.K = true;
            nj1Var3.setHint(jh6.M0(2131751083, null));
            String str = pj1Var.F;
            if (str != null) {
                pj1Var.c.setText(str);
                pj1Var.F = null;
            }
            pj1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            pj1Var.c.getEditText().setSingleLine(true);
            pj1Var.c.getEditText().setImeOptions(5);
            pj1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(pj1Var) {
                public final pj1 b;

                {
                    this.b = pj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
                    byte b = r2;
                    pj1 pj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i16 != 5 || TextUtils.isEmpty(pj1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            pj1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i16 != 6) {
                                return false;
                            }
                            pj1Var2.i0();
                            return true;
                    }
                }
            });
            pj1Var.c.getEditText().addTextChangedListener(new oj1(pj1Var, (byte) 0));
            nj1 nj1Var4 = pj1Var.c;
            boolean z7 = jh6.a0;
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
            frameLayout.addView(nj1Var4, b1f.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            pj1Var.L.addView(new mka(context, (gp9) null), b1f.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            pj1Var.L.addView(frameLayout2, b1f.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            pj1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            hxb.D(pj1Var.x, jwb.H6, null);
            EditTextBoldCursor editTextBoldCursor2 = pj1Var.x;
            int i16 = jwb.G6;
            hxb.X(editTextBoldCursor2, i16, null);
            pj1Var.x.setBackgroundDrawable(null);
            pj1Var.x.setPadding(0, 0, 0, am.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = pj1Var.x;
            if (jh6.a0) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            editTextBoldCursor3.setGravity(i10);
            pj1Var.x.setInputType(180225);
            pj1Var.x.setImeOptions(6);
            pj1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            pj1Var.x.setHint(jh6.M0(2131751418, null));
            hxb.v(pj1Var.x, i16, null);
            pj1Var.x.setCursorSize(am.M(20.0f));
            pj1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(pj1Var.x, b1f.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            pj1Var.x.setOnEditorActionListener(new TextView.OnEditorActionListener(pj1Var) {
                public final pj1 b;

                {
                    this.b = pj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i162, KeyEvent keyEvent) {
                    byte b = r2;
                    pj1 pj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i162 != 5 || TextUtils.isEmpty(pj1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            pj1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i162 != 6) {
                                return false;
                            }
                            pj1Var2.i0();
                            return true;
                    }
                }
            });
            rtb rtbVar = new rtb(context, pj1Var.resourceProvider);
            pj1Var.U = rtbVar;
            rtbVar.setText(jh6.M0(2131751421, null));
            pj1Var.L.addView(pj1Var.U, b1f.o(-1, -2));
            tta ttaVar = pj1Var.a;
            if (ttaVar != null && i11 == 0 && (nj1Var = pj1Var.c) != null) {
                if (nj1Var.a.length() <= 0) {
                    z2 = false;
                }
                ttaVar.a(z2, false);
            }
        } else if (i11 == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(pj1Var.b, b1f.g());
            pj1Var.fragmentView = frameLayout3;
            li7 messagesController = pj1Var.getMessagesController();
            long j = pj1Var.j0;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (M0 != null && (!ve2.T(M0) || ve2.n0(M0))) {
                z = true;
            } else {
                z = false;
            }
            pj1Var.J = z;
            qta qtaVar2 = pj1Var.simpleActionBar;
            if (z) {
                i2 = 2131749130;
            } else {
                i2 = 2131752257;
            }
            qtaVar2.setTitle(jh6.M0(i2, null));
            yk5 yk5Var = new yk5(context, 23);
            pj1Var.H = yk5Var;
            yk5Var.setHeight(46);
            yk5 yk5Var2 = pj1Var.H;
            if (pj1Var.J) {
                i3 = 2131749121;
            } else {
                i3 = 2131752235;
            }
            yk5Var2.setText(jh6.M0(i3, null));
            pj1Var.L.addView(pj1Var.H);
            LinearLayout linearLayout = new LinearLayout(context);
            pj1Var.G = linearLayout;
            linearLayout.setOrientation(1);
            pj1Var.L.addView(pj1Var.G, b1f.o(-1, -2));
            pj1Var.R = new fa9(context, false);
            Boolean bool = pj1Var.l0;
            if (bool != null && !bool.booleanValue()) {
                pj1Var.b0 = true;
            }
            boolean z8 = pj1Var.J;
            fa9 fa9Var = pj1Var.R;
            if (z8) {
                fa9Var.b(jh6.M0(2131748365, null), jh6.M0(2131748364, null), false, !pj1Var.b0);
            } else {
                fa9Var.b(jh6.M0(2131752282, null), jh6.M0(2131752279, null), false, !pj1Var.b0);
            }
            pj1Var.R.setOnClickListener(new ij1(pj1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                pj1Var.G.addView(pj1Var.R, b1f.o(-1, -2));
            }
            pj1Var.S = new fa9(context, false);
            if (bool != null && bool.booleanValue()) {
                pj1Var.b0 = false;
            }
            boolean z9 = pj1Var.J;
            fa9 fa9Var2 = pj1Var.S;
            if (z9) {
                fa9Var2.b(jh6.M0(2131748368, null), jh6.M0(2131748367, null), false, pj1Var.b0);
            } else {
                fa9Var2.b(jh6.M0(2131752293, null), jh6.M0(2131752292, null), false, pj1Var.b0);
            }
            pj1Var.S.setOnClickListener(new ij1(pj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                pj1Var.G.addView(pj1Var.S, b1f.o(-1, -2));
            }
            mka mkaVar = new mka(context, (gp9) null);
            pj1Var.d = mkaVar;
            pj1Var.L.addView(mkaVar, b1f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            pj1Var.N = linearLayout2;
            linearLayout2.setOrientation(1);
            pj1Var.L.addView(pj1Var.N, b1f.o(-1, -2));
            yk5 yk5Var3 = new yk5(context, 23);
            pj1Var.W = yk5Var3;
            pj1Var.N.addView(yk5Var3);
            LinearLayout linearLayout3 = new LinearLayout(context);
            pj1Var.O = linearLayout3;
            linearLayout3.setOrientation(0);
            pj1Var.N.addView(pj1Var.O, b1f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            pj1Var.I = editTextBoldCursor4;
            editTextBoldCursor4.setText(li7.s1(pj1Var.currentAccount).P2 + "/");
            pj1Var.I.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = pj1Var.I;
            int i17 = jwb.H6;
            hxb.D(editTextBoldCursor5, i17, null);
            EditTextBoldCursor editTextBoldCursor6 = pj1Var.I;
            int i18 = jwb.G6;
            hxb.X(editTextBoldCursor6, i18, null);
            pj1Var.I.setMaxLines(1);
            pj1Var.I.setLines(1);
            pj1Var.I.setEnabled(false);
            pj1Var.I.setBackgroundDrawable(null);
            pj1Var.I.setPadding(0, 0, 0, 0);
            pj1Var.I.setSingleLine(true);
            pj1Var.I.setInputType(163840);
            pj1Var.I.setImeOptions(6);
            pj1Var.O.addView(pj1Var.I, b1f.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            pj1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            hxb.D(pj1Var.x, i17, null);
            hxb.X(pj1Var.x, i18, null);
            pj1Var.x.setMaxLines(1);
            pj1Var.x.setLines(1);
            pj1Var.x.setBackgroundDrawable(null);
            pj1Var.x.setPadding(0, 0, 0, 0);
            pj1Var.x.setSingleLine(true);
            pj1Var.x.setInputType(163872);
            pj1Var.x.setImeOptions(6);
            pj1Var.x.setHint(jh6.M0(2131752225, null));
            hxb.v(pj1Var.x, i18, null);
            pj1Var.x.setCursorSize(am.M(20.0f));
            pj1Var.x.setCursorWidth(1.5f);
            pj1Var.O.addView(pj1Var.x, b1f.o(-1, 36));
            pj1Var.x.addTextChangedListener(new oj1(pj1Var, (byte) 1));
            LinearLayout linearLayout4 = new LinearLayout(context);
            pj1Var.P = linearLayout4;
            linearLayout4.setOrientation(1);
            pj1Var.N.addView(pj1Var.P, b1f.o(-1, -2));
            bb6 bb6Var = new bb6(context, pj1Var, null, true, ve2.T(pj1Var.getMessagesController().M0(Long.valueOf(j))));
            pj1Var.Q = bb6Var;
            bb6Var.b(true);
            pj1Var.Q.e(0, null, false);
            pj1Var.P.addView(pj1Var.Q);
            cg1 cg1Var = new cg1((byte) 1, context, pj1Var);
            pj1Var.V = cg1Var;
            hxb.G(cg1Var, jwb.J6, null);
            hxb.C(pj1Var.V, jwb.K6, null);
            pj1Var.V.setTextSize(1, 15.0f);
            cg1 cg1Var2 = pj1Var.V;
            if (jh6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            cg1Var2.setGravity(i4);
            pj1Var.V.setVisibility(8);
            pj1Var.V.setPadding(am.M(3.0f), 0, am.M(3.0f), 0);
            LinearLayout linearLayout5 = pj1Var.N;
            cg1 cg1Var3 = pj1Var.V;
            if (jh6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            linearLayout5.addView(cg1Var3, b1f.t(-2, -2, i5, 20, 3, 20, 7));
            rtb rtbVar2 = new rtb(context, pj1Var.resourceProvider);
            pj1Var.T = rtbVar2;
            pj1Var.L.addView(rtbVar2, b1f.o(-1, -2));
            og6 og6Var = new og6(context);
            pj1Var.h0 = og6Var;
            pj1Var.L.addView(og6Var, b1f.o(-1, -2));
            LinearLayout linearLayout6 = new LinearLayout(context);
            pj1Var.M = linearLayout6;
            linearLayout6.setOrientation(1);
            pj1Var.L.addView(pj1Var.M, b1f.o(-1, -2));
            rtb rtbVar3 = new rtb(context, pj1Var.resourceProvider);
            pj1Var.f0 = rtbVar3;
            pj1Var.L.addView(rtbVar3, b1f.o(-1, -2));
            pj1Var.n0();
        }
        return pj1Var.fragmentView;
    }

    public final void d0(String str) {
        if (str != null && str.length() > 0) {
            this.V.setVisibility(0);
        } else {
            this.V.setVisibility(8);
        }
        i41 i41Var = this.Z;
        if (i41Var != null) {
            am.r(i41Var);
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
                        this.V.setText(jh6.M0(2131748632, null));
                        cg1 cg1Var = this.V;
                        int i2 = jwb.p7;
                        cg1Var.setTag(Integer.valueOf(i2));
                        hxb.X(this.V, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.V.setText(jh6.M0(2131748636, null));
                        cg1 cg1Var2 = this.V;
                        int i3 = jwb.p7;
                        cg1Var2.setTag(Integer.valueOf(i3));
                        hxb.X(this.V, i3, null);
                        return;
                    }
                }
            } else {
                this.V.setText(jh6.M0(2131748636, null));
                cg1 cg1Var3 = this.V;
                int i4 = jwb.p7;
                cg1Var3.setTag(Integer.valueOf(i4));
                hxb.X(this.V, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            cg1 cg1Var4 = this.V;
            if (length > 32) {
                cg1Var4.setText(jh6.M0(2131748635, null));
                cg1 cg1Var5 = this.V;
                int i5 = jwb.p7;
                cg1Var5.setTag(Integer.valueOf(i5));
                hxb.X(this.V, i5, null);
                return;
            }
            cg1Var4.setText(jh6.M0(2131748649, null));
            cg1 cg1Var6 = this.V;
            int i6 = jwb.F6;
            cg1Var6.setTag(Integer.valueOf(i6));
            hxb.X(this.V, i6, null);
            this.Y = str;
            i41 i41Var2 = new i41(this, str, (byte) 28);
            this.Z = i41Var2;
            am.g3(i41Var2, 300L);
            return;
        }
        this.V.setText(jh6.M0(2131748634, null));
        cg1 cg1Var7 = this.V;
        int i7 = jwb.p7;
        cg1Var7.setTag(Integer.valueOf(i7));
        hxb.X(this.V, i7, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.U) {
            ce ceVar = this.v0;
            if (ceVar != null) {
                try {
                    ceVar.dismiss();
                    this.v0 = null;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
            m0(false);
            this.s0 = false;
        } else if (i == ru7.T) {
            ce ceVar2 = this.v0;
            if (ceVar2 != null) {
                try {
                    ceVar2.dismiss();
                    this.v0 = null;
                } catch (Exception e2) {
                    lf4.g(e2, true);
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
                li7.s1(this.currentAccount).z(longValue, null, this.m0, this.n0, this.o0, this.q0, this.p0, this.y, this.E, null);
            }
            pj1 pj1Var = new pj1(bundle);
            pj1Var.u0 = this.u0;
            presentFragment(pj1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        lt5 lt5Var = this.w;
        if (lt5Var != null && lt5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        lt5 lt5Var = this.w;
        if ((lt5Var == null || dialog != lt5Var.c) && super.dismissDialogOnPause(dialog)) {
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
        tL_channels_checkUsername.channel = li7.s1(this.currentAccount).h1(this.j0);
        this.X = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new oo0(this, str, tL_channels_checkUsername, (byte) 14), 2);
    }

    public final void f0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = li7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new hj1(this, (byte) 2), 64);
    }

    public final void g0(View view) {
        TLRPC.Chat currentChannel = ((mb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131689472, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            ceVar.U = am.V2(jh6.a0("RevokeLinkAlert", null, 2131745677, li7.s1(i).P2 + "/" + ve2.K(currentChannel, false), currentChannel.title));
        } else {
            ceVar.U = am.V2(jh6.a0("RevokeLinkAlertChannel", null, 2131745676, li7.s1(i).P2 + "/" + ve2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131745679, null), new q11(this, currentChannel, (byte) 10));
        showDialog(ceVar);
    }

    @Override
    public final vk8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final c6a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        nj1 nj1Var = this.c;
        int i = jwb.k6;
        arrayList.add(new jxb(nj1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        nj1 nj1Var2 = this.c;
        int i2 = jwb.l6;
        arrayList.add(new jxb(nj1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        LinearLayout linearLayout = this.P;
        int i3 = jwb.i6;
        arrayList.add(new jxb(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(this.h0, 0, new Class[]{og6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ixb) null, jwb.h6));
        arrayList.add(new jxb(this.R, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i3));
        return arrayList;
    }

    public final void h0(ce ceVar) {
        this.s0 = false;
        this.r0 = false;
        if (this.t0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.t0.intValue(), true);
            this.t0 = null;
        }
        m0(false);
        ceVar.dismiss();
    }

    public final void i0() {
        gj1 gj1Var = this.w0;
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
                    am.C3(this.c);
                } else {
                    this.s0 = true;
                    am.g3(gj1Var, 200L);
                    if (this.w.g()) {
                        this.r0 = true;
                    } else {
                        this.t0 = Integer.valueOf(li7.s1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    }
                }
            }
        } else if (i == 1) {
            boolean z = this.b0;
            long j = this.j0;
            if (!z) {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = jh6.M0(2131752280, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = jh6.M0(2131752281, null);
                    alertDialog$Builder.j(jh6.M0(2131752000, null), null);
                    showDialog(ceVar);
                    return;
                } else if (!this.a0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    am.C3(this.V);
                    return;
                } else {
                    am.g3(gj1Var, 200L);
                    li7 s1 = li7.s1(this.currentAccount);
                    String str = this.Y;
                    gj1 gj1Var2 = new gj1(this, (byte) 3);
                    gj1 gj1Var3 = new gj1(this, (byte) 4);
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    long j2 = this.j0;
                    tL_channels_updateUsername.channel = s1.h1(j2);
                    tL_channels_updateUsername.username = str;
                    s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new lf7(s1, j2, str, gj1Var2, this, tL_channels_updateUsername, gj1Var3), 64);
                }
            } else {
                qkc qkcVar = this.u0;
                if (qkcVar != null) {
                    qkcVar.a(this, Long.valueOf(j));
                }
            }
            if (this.u0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new ei5(bundle), true);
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
                lj1 lj1Var = this.h;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(lj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.r, property, 1.0f));
            } else {
                if (this.h.getVisibility() != 0) {
                    this.h.setAlpha(0.0f);
                }
                this.h.setVisibility(0);
                AnimatorSet animatorSet3 = this.n;
                lj1 lj1Var2 = this.h;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(lj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.r, property2, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new a8((byte) 13, this, z));
            this.n.start();
            return;
        }
        lj1 lj1Var3 = this.h;
        if (z) {
            lj1Var3.setAlpha(1.0f);
            this.h.setVisibility(4);
            this.r.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        lj1Var3.setAlpha(1.0f);
        this.h.setVisibility(0);
        this.r.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void k0() {
        if (this.v0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131744408, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131744409, null);
        alertDialog$Builder.j(jh6.M0(2131742784, null), null);
        alertDialog$Builder.g(jh6.M0(2131744417, null), new bf1(this, (byte) 2));
        this.v0 = alertDialog$Builder.o();
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        da6 da6Var = new da6(2, this.currentAccount, null, getParentActivity(), this);
        da6Var.m2 = true;
        da6Var.y2 = new gj1(this, (byte) 2);
        showDialog(da6Var);
    }

    public final void m0(boolean z) {
        if (!z) {
            am.r(this.w0);
        }
        tta ttaVar = this.a;
        if (ttaVar != null) {
            ttaVar.b(z);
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
            this.T.setText(jh6.M0(2131752508, null));
            rtb rtbVar = this.T;
            int i6 = jwb.p7;
            rtbVar.setTag(Integer.valueOf(i6));
            hxb.X(this.T.getTextView(), i6, null);
            this.N.setVisibility(8);
            this.d.setVisibility(8);
            boolean z = this.e0;
            og6 og6Var = this.h0;
            if (z) {
                og6Var.setVisibility(0);
                this.M.setVisibility(8);
                this.f0.setVisibility(8);
            } else {
                og6Var.setVisibility(8);
                this.M.setVisibility(0);
                this.f0.setVisibility(0);
            }
        } else {
            rtb rtbVar2 = this.T;
            int i7 = jwb.B6;
            rtbVar2.setTag(Integer.valueOf(i7));
            hxb.X(this.T.getTextView(), i7, null);
            this.d.setVisibility(0);
            this.f0.setVisibility(8);
            this.M.setVisibility(8);
            this.N.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.J;
            rtb rtbVar3 = this.T;
            boolean z3 = this.b0;
            if (z2) {
                if (z3) {
                    i4 = 2131748366;
                } else {
                    i4 = 2131748363;
                }
                rtbVar3.setText(jh6.M0(i4, null));
                yk5 yk5Var = this.W;
                if (this.b0) {
                    M02 = jh6.M0(2131752369, null);
                } else {
                    M02 = jh6.M0(2131752351, null);
                }
                yk5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131752291;
                } else {
                    i = 2131752226;
                }
                rtbVar3.setText(jh6.M0(i, null));
                yk5 yk5Var2 = this.W;
                if (this.b0) {
                    M0 = jh6.M0(2131752369, null);
                } else {
                    M0 = jh6.M0(2131752351, null);
                }
                yk5Var2.setText(M0);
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
                M = am.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            bb6 bb6Var = this.Q;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.d0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            }
            bb6Var.setLink(str);
            cg1 cg1Var = this.V;
            if (!this.b0 && cg1Var.length() != 0) {
                i5 = 0;
            }
            cg1Var.setVisibility(i5);
        }
        this.R.a(!this.b0);
        this.S.a(this.b0);
        this.x.clearFocus();
        am.w1(this.x);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        lt5 lt5Var = this.w;
        if (lt5Var != null) {
            lt5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        nj1 nj1Var = this.c;
        if (nj1Var != null && nj1Var.e) {
            if (z) {
                nj1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.T);
        ru7.f(this.currentAccount).b(this, ru7.U);
        if (this.i0 == 1 && !this.c0 && this.d0 == null) {
            li7 messagesController = getMessagesController();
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
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new hj1(this, (byte) 3));
            }
        }
        lt5 lt5Var = this.w;
        if (lt5Var != null) {
            lt5Var.a = this;
            lt5Var.b = this;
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
        ru7.f(this.currentAccount).n(this, ru7.T);
        ru7.f(this.currentAccount).n(this, ru7.U);
        lt5 lt5Var = this.w;
        if (lt5Var != null) {
            lt5Var.c();
        }
        am.B2(getParentActivity(), this.classGuid);
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.u();
        }
        lt5 lt5Var = this.w;
        if (lt5Var != null) {
            lt5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        lt5 lt5Var = this.w;
        if (lt5Var != null) {
            lt5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.v();
        }
        am.Y2(getParentActivity(), this.classGuid);
        lt5 lt5Var = this.w;
        if (lt5Var != null) {
            lt5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            c0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            og6 og6Var = this.h0;
            if (og6Var != null && og6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(jwb.x0(null, jwb.h6, false));
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.i0 != 1) {
            this.c.requestFocus();
            nj1 nj1Var = this.c;
            pw3 pw3Var = nj1Var.a;
            pw3Var.requestFocus();
            uw3 uw3Var = nj1Var.Q;
            if (uw3Var != null) {
                ((b32) ((xhd) uw3Var).a).w(pw3Var);
            } else {
                am.H3(pw3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.i0 == 0) {
            lt5 lt5Var = this.w;
            if (lt5Var != null) {
                lt5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                nj1 nj1Var = this.c;
                if (nj1Var != null) {
                    nj1Var.setText(string);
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
            lt5 lt5Var = this.w;
            if (lt5Var != null && (str = lt5Var.f) != null) {
                bundle.putString("path", str);
            }
            nj1 nj1Var = this.c;
            if (nj1Var != null) {
                String obj = nj1Var.getText().toString();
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
