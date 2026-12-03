package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class ij1 extends e implements as7, tr5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public String G;
    public LinearLayout H;
    public hj5 I;
    public EditTextBoldCursor J;
    public boolean K;
    public l79 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public LinearLayout Q;
    public h96 R;
    public r79 S;
    public r79 T;
    public grb U;
    public TextView V;
    public vf1 W;
    public hj5 X;
    public int Y;
    public String Z;
    public r7 a;
    public y31 a0;
    public e63 b;
    public boolean b0;
    public tj2 c;
    public boolean c0;
    public ow3 d;
    public boolean d0;
    public fia e;
    public TLRPC.TL_chatInviteExported e0;
    public kc0 f;
    public boolean f0;
    public grb g0;
    public z81 h;
    public final ArrayList h0;
    public ve6 i0;
    public final int j0;
    public final long k0;
    public boolean l0;
    public final Boolean m0;
    public fj1 n;
    public TLRPC.InputFile n0;
    public TLRPC.InputFile o0;
    public TLRPC.VideoSize p0;
    public String q0;
    public AnimatorSet r;
    public double r0;
    public gj1 s;
    public boolean s0;
    public boolean t0;
    public Integer u0;
    public jic v0;
    public final pc0 w;
    public qd w0;
    public final ur5 x;
    public final zi1 x0;
    public EditTextBoldCursor y;
    public ValueAnimator y0;
    public int z0;

    public ij1(Bundle bundle) {
        super(bundle);
        this.h0 = new ArrayList();
        this.l0 = true;
        this.x0 = new zi1(this, (byte) 0);
        int i = bundle.getInt("step", 0);
        this.j0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.m0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.w = new pc0((stb) null);
            this.x = new ur5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new bj1(this, (byte) 1));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.l0 = z;
            this.c0 = !z;
            if (!z && !this.f0) {
                this.f0 = true;
                n0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new bj1(this, (byte) 0));
            }
        }
        this.k0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final void J(float f) {
        gj1 gj1Var = this.s;
        if (gj1Var == null) {
            return;
        }
        gj1Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        gj1 gj1Var = this.s;
        if (gj1Var == null) {
            return;
        }
        gj1Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new aj1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.h7));
        hashSet.add(Integer.valueOf(wtb.g7));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.s8));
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
        int i7;
        float f;
        float f2;
        int i8;
        float f3;
        float f4;
        int i9;
        float f5;
        float f6;
        int i10;
        float f7;
        float f8;
        float f9;
        float f10;
        int i11;
        int i12;
        int i13;
        final ij1 ij1Var = this;
        ow3 ow3Var = ij1Var.d;
        if (ow3Var != null) {
            ow3Var.q();
        }
        ij1Var.actionBar.setBackButtonImage(2131231246);
        ij1Var.actionBar.setAllowOverlayTitle(true);
        ij1Var.actionBar.setActionBarMenuOnItemClick(new r8(ij1Var, (byte) 22));
        r6 w = ij1Var.actionBar.w();
        Drawable e = a10.e(context, 2131231248);
        int i14 = wtb.v8;
        int w0 = wtb.w0(null, i14, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e.setColorFilter(new PorterDuffColorFilter(w0, mode));
        tj2 tj2Var = new tj2(wtb.w0(null, i14, false));
        ij1Var.c = tj2Var;
        e63 e63Var = new e63(e, tj2Var);
        ij1Var.b = e63Var;
        int M = pl.M(56.0f);
        String M0 = qf6.M0(2131751311, null);
        boolean z2 = w.c;
        a aVar = w.b;
        if (z2) {
            i = aVar.r0;
        } else {
            i = aVar.q0;
        }
        r7 c = w.c(1, 0, null, i, e63Var, M, M0, null);
        ij1Var.a = c;
        uub.x(c, e, i14, null, mode);
        int i15 = ij1Var.j0;
        if (i15 == 0) {
            ij1Var.actionBar.setTitle(qf6.M0(2131748029, null));
            hz0 hz0Var = new hz0(ij1Var, context, (byte) 1);
            hz0Var.setOnTouchListener(new p8((byte) 26));
            ij1Var.fragmentView = hz0Var;
            int i16 = wtb.d6;
            hz0Var.setTag(Integer.valueOf(i16));
            uub.h(i16, null, ij1Var.fragmentView);
            LinearLayout linearLayout = new LinearLayout(context);
            ij1Var.M = linearLayout;
            linearLayout.setOrientation(1);
            hz0Var.addView(ij1Var.M, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            ij1Var.M.addView(frameLayout, sye.o(-1, -2));
            kc0 kc0Var = new kc0((byte) 2, context, ij1Var);
            ij1Var.f = kc0Var;
            kc0Var.setRoundRadius(pl.M(32.0f));
            pc0 pc0Var = ij1Var.w;
            pc0Var.j(5L, null, null, null);
            ij1Var.f.setImageDrawable(pc0Var);
            kc0 kc0Var2 = ij1Var.f;
            boolean z3 = qf6.a0;
            if (z3) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i17 = i7 | 48;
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
            frameLayout.addView(kc0Var2, sye.d(64, 64.0f, i17, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            z81 z81Var = new z81(ij1Var, context, paint, (byte) 1);
            ij1Var.h = z81Var;
            z81Var.setContentDescription(qf6.M0(2131752169, null));
            z81 z81Var2 = ij1Var.h;
            boolean z4 = qf6.a0;
            if (z4) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            int i18 = i8 | 48;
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
            frameLayout.addView(z81Var2, sye.d(64, 64.0f, i18, f3, 12.0f, f4, 12.0f));
            ij1Var.h.setOnClickListener(new cj1(ij1Var, (byte) 1));
            ij1Var.L = new l79(2131623959, pl.M(60.0f), pl.M(60.0f), false, null);
            fj1 fj1Var = new fj1((byte) 0, context, ij1Var);
            ij1Var.n = fj1Var;
            fj1Var.setScaleType(ImageView.ScaleType.CENTER);
            ij1Var.n.setAnimation(ij1Var.L);
            ij1Var.n.setEnabled(false);
            ij1Var.n.setClickable(false);
            ij1Var.n.setPadding(pl.M(0.0f), 0, 0, pl.M(1.0f));
            fj1 fj1Var2 = ij1Var.n;
            boolean z5 = qf6.a0;
            if (z5) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i19 = i9 | 48;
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
            frameLayout.addView(fj1Var2, sye.d(64, 64.0f, i19, f5, 12.0f, f6, 12.0f));
            gj1 gj1Var = new gj1(ij1Var, context, (byte) 0);
            ij1Var.s = gj1Var;
            gj1Var.setSize(pl.M(30.0f));
            ij1Var.s.setProgressColor(-1);
            ij1Var.s.setNoProgress(false);
            gj1 gj1Var2 = ij1Var.s;
            boolean z6 = qf6.a0;
            if (z6) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            int i20 = i10 | 48;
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
            frameLayout.addView(gj1Var2, sye.d(64, 64.0f, i20, f7, 12.0f, f8, 12.0f));
            ij1Var.j0(false, false);
            ow3 ow3Var2 = new ow3(context, hz0Var, ij1Var, 0, false, null);
            ij1Var = ij1Var;
            ij1Var.d = ow3Var2;
            ow3Var2.setHint(qf6.M0(2131751081, null));
            String str = ij1Var.G;
            if (str != null) {
                ij1Var.d.setText(str);
                ij1Var.G = null;
            }
            ij1Var.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            ij1Var.d.getEditText().setSingleLine(true);
            ij1Var.d.getEditText().setImeOptions(5);
            ij1Var.d.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(ij1Var) {
                public final ij1 b;

                {
                    this.b = ij1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i21, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b = r2;
                    ij1 ij1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i21 != 5 || TextUtils.isEmpty(ij1Var2.d.getEditText().getText())) {
                                return false;
                            }
                            ij1Var2.y.requestFocus();
                            return true;
                        default:
                            if (i21 != 6 || (r7Var = ij1Var2.a) == null) {
                                return false;
                            }
                            r7Var.performClick();
                            return true;
                    }
                }
            });
            ow3 ow3Var3 = ij1Var.d;
            boolean z7 = qf6.a0;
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
            frameLayout.addView(ow3Var3, sye.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            ij1Var.y = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 18.0f);
            uub.D(ij1Var.y, wtb.H6, null);
            EditTextBoldCursor editTextBoldCursor2 = ij1Var.y;
            int i21 = wtb.G6;
            uub.X(editTextBoldCursor2, i21, null);
            ij1Var.y.setBackgroundDrawable(null);
            uub.F(ij1Var.y, wtb.k6, wtb.l6, wtb.p7, ij1Var.getResourceProvider());
            ij1Var.y.setPadding(0, 0, 0, pl.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = ij1Var.y;
            if (qf6.a0) {
                i11 = 5;
            } else {
                i11 = 3;
            }
            editTextBoldCursor3.setGravity(i11);
            ij1Var.y.setInputType(180225);
            ij1Var.y.setImeOptions(6);
            ij1Var.y.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            ij1Var.y.setHint(qf6.M0(2131751416, null));
            uub.v(ij1Var.y, i21, null);
            ij1Var.y.setCursorSize(pl.M(20.0f));
            ij1Var.y.setCursorWidth(1.5f);
            ij1Var.M.addView(ij1Var.y, sye.k(24.0f, 18.0f, 24.0f, 0.0f, -1, -2));
            ij1Var.y.setOnEditorActionListener(new TextView.OnEditorActionListener(ij1Var) {
                public final ij1 b;

                {
                    this.b = ij1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i212, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b = r2;
                    ij1 ij1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i212 != 5 || TextUtils.isEmpty(ij1Var2.d.getEditText().getText())) {
                                return false;
                            }
                            ij1Var2.y.requestFocus();
                            return true;
                        default:
                            if (i212 != 6 || (r7Var = ij1Var2.a) == null) {
                                return false;
                            }
                            r7Var.performClick();
                            return true;
                    }
                }
            });
            ij1Var.y.addTextChangedListener(new hj1((byte) 0));
            TextView textView = new TextView(context);
            ij1Var.V = textView;
            textView.setTextSize(1, 15.0f);
            uub.X(ij1Var.V, wtb.F6, null);
            TextView textView2 = ij1Var.V;
            if (qf6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            textView2.setGravity(i12);
            ij1Var.V.setText(qf6.M0(2131751419, null));
            LinearLayout linearLayout2 = ij1Var.M;
            TextView textView3 = ij1Var.V;
            if (qf6.a0) {
                i13 = 5;
            } else {
                i13 = 3;
            }
            linearLayout2.addView(textView3, sye.t(-2, -2, i13, 24, 10, 24, 20));
        } else if (i15 == 1) {
            ScrollView scrollView = new ScrollView(context);
            ij1Var.fragmentView = scrollView;
            scrollView.setFillViewport(true);
            LinearLayout linearLayout3 = new LinearLayout(context);
            ij1Var.M = linearLayout3;
            linearLayout3.setOrientation(1);
            scrollView.addView(ij1Var.M, new FrameLayout.LayoutParams(-1, -2));
            ah7 messagesController = ij1Var.getMessagesController();
            long j = ij1Var.k0;
            TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
            if (M02 != null && (!oe2.T(M02) || oe2.n0(M02))) {
                z = true;
            } else {
                z = false;
            }
            ij1Var.K = z;
            a aVar2 = ij1Var.actionBar;
            if (z) {
                i2 = 2131749146;
            } else {
                i2 = 2131752255;
            }
            aVar2.setTitle(qf6.M0(i2, null));
            View view = ij1Var.fragmentView;
            int i22 = wtb.a7;
            view.setTag(Integer.valueOf(i22));
            uub.h(i22, null, ij1Var.fragmentView);
            hj5 hj5Var = new hj5(context, 23);
            ij1Var.I = hj5Var;
            hj5Var.setHeight(46);
            hj5 hj5Var2 = ij1Var.I;
            int i23 = wtb.d6;
            uub.h(i23, null, hj5Var2);
            hj5 hj5Var3 = ij1Var.I;
            if (ij1Var.K) {
                i3 = 2131749137;
            } else {
                i3 = 2131752233;
            }
            hj5Var3.setText(qf6.M0(i3, null));
            ij1Var.M.addView(ij1Var.I);
            LinearLayout linearLayout4 = new LinearLayout(context);
            ij1Var.H = linearLayout4;
            linearLayout4.setOrientation(1);
            uub.h(i23, null, ij1Var.H);
            ij1Var.M.addView(ij1Var.H, sye.o(-1, -2));
            r79 r79Var = new r79(context, false);
            ij1Var.S = r79Var;
            fg0 L0 = wtb.L0(false);
            int i24 = wtb.i6;
            qub M2 = uub.M(i24);
            r79Var.setBackground(L0);
            uub.j(r79Var, L0, null, M2, null);
            Boolean bool = ij1Var.m0;
            if (bool != null && !bool.booleanValue()) {
                ij1Var.c0 = true;
            }
            boolean z8 = ij1Var.K;
            r79 r79Var2 = ij1Var.S;
            if (z8) {
                i4 = 1;
                r79Var2.b(qf6.M0(2131748381, null), qf6.M0(2131748380, null), false, !ij1Var.c0);
            } else {
                i4 = 1;
                r79Var2.b(qf6.M0(2131752280, null), qf6.M0(2131752277, null), false, !ij1Var.c0);
            }
            ij1Var.S.setOnClickListener(new cj1(ij1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                ij1Var.H.addView(ij1Var.S, sye.o(-1, -2));
            }
            r79 r79Var3 = new r79(context, false);
            ij1Var.T = r79Var3;
            fg0 L02 = wtb.L0(false);
            qub M3 = uub.M(i24);
            r79Var3.setBackground(L02);
            uub.j(r79Var3, L02, null, M3, null);
            if (bool != null && bool.booleanValue()) {
                ij1Var.c0 = false;
            }
            boolean z9 = ij1Var.K;
            r79 r79Var4 = ij1Var.T;
            if (z9) {
                r79Var4.b(qf6.M0(2131748384, null), qf6.M0(2131748383, null), false, ij1Var.c0);
            } else {
                r79Var4.b(qf6.M0(2131752291, null), qf6.M0(2131752290, null), false, ij1Var.c0);
            }
            ij1Var.T.setOnClickListener(new cj1(ij1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                ij1Var.H.addView(ij1Var.T, sye.o(-1, -2));
            }
            fia fiaVar = new fia(context, (ep9) null);
            ij1Var.e = fiaVar;
            ij1Var.M.addView(fiaVar, sye.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            ij1Var.O = linearLayout5;
            linearLayout5.setOrientation(i4);
            uub.h(i23, null, ij1Var.O);
            ij1Var.M.addView(ij1Var.O, sye.o(-1, -2));
            hj5 hj5Var4 = new hj5(context);
            ij1Var.X = hj5Var4;
            ij1Var.O.addView(hj5Var4);
            LinearLayout linearLayout6 = new LinearLayout(context);
            ij1Var.P = linearLayout6;
            linearLayout6.setOrientation(0);
            ij1Var.O.addView(ij1Var.P, sye.k(21.0f, 7.0f, 21.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            ij1Var.J = editTextBoldCursor4;
            editTextBoldCursor4.setText(ah7.s1(ij1Var.currentAccount).P2 + "/");
            ij1Var.J.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = ij1Var.J;
            int i25 = wtb.H6;
            uub.D(editTextBoldCursor5, i25, null);
            EditTextBoldCursor editTextBoldCursor6 = ij1Var.J;
            int i26 = wtb.G6;
            uub.X(editTextBoldCursor6, i26, null);
            ij1Var.J.setMaxLines(1);
            ij1Var.J.setLines(1);
            ij1Var.J.setEnabled(false);
            ij1Var.J.setBackgroundDrawable(null);
            ij1Var.J.setPadding(0, 0, 0, 0);
            ij1Var.J.setSingleLine(true);
            ij1Var.J.setInputType(163840);
            ij1Var.J.setImeOptions(6);
            ij1Var.P.addView(ij1Var.J, sye.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            ij1Var.y = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            uub.D(ij1Var.y, i25, null);
            uub.X(ij1Var.y, i26, null);
            ij1Var.y.setMaxLines(1);
            ij1Var.y.setLines(1);
            ij1Var.y.setBackgroundDrawable(null);
            ij1Var.y.setPadding(0, 0, 0, 0);
            ij1Var.y.setSingleLine(true);
            ij1Var.y.setInputType(163872);
            ij1Var.y.setImeOptions(6);
            ij1Var.y.setHint(qf6.M0(2131752223, null));
            uub.v(ij1Var.y, i26, null);
            ij1Var.y.setCursorSize(pl.M(20.0f));
            ij1Var.y.setCursorWidth(1.5f);
            ij1Var.P.addView(ij1Var.y, sye.o(-1, 36));
            ij1Var.y.addTextChangedListener(new b7(ij1Var, (byte) 6));
            LinearLayout linearLayout7 = new LinearLayout(context);
            ij1Var.Q = linearLayout7;
            linearLayout7.setOrientation(1);
            ij1Var.O.addView(ij1Var.Q, sye.o(-1, -2));
            h96 h96Var = new h96(context, ij1Var, null, true, oe2.T(ij1Var.getMessagesController().M0(Long.valueOf(j))));
            ij1Var.R = h96Var;
            h96Var.b(true);
            ij1Var.R.d(0, null, false);
            ij1Var.Q.addView(ij1Var.R);
            vf1 vf1Var = new vf1((byte) 1, context, ij1Var);
            ij1Var.W = vf1Var;
            uub.G(vf1Var, wtb.J6, null);
            uub.C(ij1Var.W, wtb.K6, null);
            ij1Var.W.setTextSize(1, 15.0f);
            vf1 vf1Var2 = ij1Var.W;
            if (qf6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            vf1Var2.setGravity(i5);
            ij1Var.W.setVisibility(8);
            ij1Var.W.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
            LinearLayout linearLayout8 = ij1Var.O;
            vf1 vf1Var3 = ij1Var.W;
            if (qf6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            linearLayout8.addView(vf1Var3, sye.t(-2, -2, i6, 18, 3, 18, 7));
            grb grbVar = new grb(context);
            ij1Var.U = grbVar;
            int i27 = wtb.b7;
            uub.Z(grbVar, context, 2131231236, i27);
            ij1Var.M.addView(ij1Var.U, sye.o(-1, -2));
            ve6 ve6Var = new ve6(context);
            ij1Var.i0 = ve6Var;
            ij1Var.M.addView(ve6Var, sye.o(-1, -2));
            LinearLayout linearLayout9 = new LinearLayout(context);
            ij1Var.N = linearLayout9;
            uub.h(i23, null, linearLayout9);
            ij1Var.N.setOrientation(1);
            ij1Var.M.addView(ij1Var.N, sye.o(-1, -2));
            grb grbVar2 = new grb(context);
            ij1Var.g0 = grbVar2;
            uub.Z(grbVar2, context, 2131231236, i27);
            ij1Var.M.addView(ij1Var.g0, sye.o(-1, -2));
            ij1Var.n0();
        }
        return ij1Var.fragmentView;
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0() {
        int w0 = wtb.w0(null, wtb.O7, false);
        int w02 = wtb.w0(null, wtb.P7, false);
        int w03 = wtb.w0(null, wtb.Q7, false);
        int w04 = wtb.w0(null, wtb.R7, false);
        int w05 = wtb.w0(null, wtb.S7, false);
        int w06 = wtb.w0(null, wtb.T7, false);
        int w07 = wtb.w0(null, wtb.U7, false) + ((w06 + ((w05 + ((w04 + ((w03 + ((w02 + ((w0 + (wtb.w0(null, wtb.J7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (w07 != this.z0) {
            this.z0 = w07;
            LinearLayout linearLayout = this.N;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.N.getChildAt(i);
                    if (childAt instanceof kb) {
                        kb kbVar = (kb) childAt;
                        kbVar.d.p(kbVar.f);
                        kbVar.a.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.S) {
            qd qdVar = this.w0;
            if (qdVar != null) {
                try {
                    qdVar.dismiss();
                    this.w0 = null;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
            m0(false);
            this.t0 = false;
        } else if (i == es7.R) {
            qd qdVar2 = this.w0;
            if (qdVar2 != null) {
                try {
                    qdVar2.dismiss();
                    this.w0 = null;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
            }
            long longValue = ((Long) objArr[0]).longValue();
            Bundle bundle = new Bundle();
            bundle.putInt("step", 1);
            bundle.putLong("chat_id", longValue);
            bundle.putBoolean("canCreatePublic", this.l0);
            Boolean bool = this.m0;
            if (bool != null) {
                bundle.putBoolean("forcePublic", bool.booleanValue());
            }
            if (this.n0 != null || this.o0 != null || this.p0 != null) {
                ah7.s1(this.currentAccount).z(longValue, null, this.n0, this.o0, this.p0, this.r0, this.q0, this.E, this.F, null);
            }
            ij1 ij1Var = new ij1(bundle);
            ij1Var.v0 = this.v0;
            presentFragment(ij1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        ur5 ur5Var = this.x;
        if (ur5Var != null && ur5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        ur5 ur5Var = this.x;
        if ((ur5Var == null || dialog != ur5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    public final void e0(String str) {
        if (str != null && str.length() > 0) {
            this.W.setVisibility(0);
        } else {
            this.W.setVisibility(8);
        }
        y31 y31Var = this.a0;
        if (y31Var != null) {
            pl.r(y31Var);
            this.a0 = null;
            this.Z = null;
            if (this.Y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Y, true);
            }
        }
        this.b0 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        this.W.setText(qf6.M0(2131748648, null));
                        vf1 vf1Var = this.W;
                        int i2 = wtb.p7;
                        vf1Var.setTag(Integer.valueOf(i2));
                        uub.X(this.W, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.W.setText(qf6.M0(2131748652, null));
                        vf1 vf1Var2 = this.W;
                        int i3 = wtb.p7;
                        vf1Var2.setTag(Integer.valueOf(i3));
                        uub.X(this.W, i3, null);
                        return;
                    }
                }
            } else {
                this.W.setText(qf6.M0(2131748652, null));
                vf1 vf1Var3 = this.W;
                int i4 = wtb.p7;
                vf1Var3.setTag(Integer.valueOf(i4));
                uub.X(this.W, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            vf1 vf1Var4 = this.W;
            if (length > 32) {
                vf1Var4.setText(qf6.M0(2131748651, null));
                vf1 vf1Var5 = this.W;
                int i5 = wtb.p7;
                vf1Var5.setTag(Integer.valueOf(i5));
                uub.X(this.W, i5, null);
                return;
            }
            vf1Var4.setText(qf6.M0(2131748665, null));
            vf1 vf1Var6 = this.W;
            int i6 = wtb.F6;
            vf1Var6.setTag(Integer.valueOf(i6));
            uub.X(this.W, i6, null);
            this.Z = str;
            y31 y31Var2 = new y31(this, str, (byte) 27);
            this.a0 = y31Var2;
            pl.f3(y31Var2, 300L);
            return;
        }
        this.W.setText(qf6.M0(2131748650, null));
        vf1 vf1Var7 = this.W;
        int i7 = wtb.p7;
        vf1Var7.setTag(Integer.valueOf(i7));
        uub.X(this.W, i7, null);
    }

    public final void f0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = ah7.s1(this.currentAccount).h1(this.k0);
        this.Y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new do0(this, str, tL_channels_checkUsername, (byte) 14), 2);
    }

    public final void g0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = ah7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new bj1(this, (byte) 2), 64);
    }

    @Override
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.d.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ow3 ow3Var = this.d;
        int i = wtb.k6;
        arrayList.add(new wub(ow3Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        ow3 ow3Var2 = this.d;
        int i2 = wtb.l6;
        arrayList.add(new wub(ow3Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.y, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.y, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.e, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.b7));
        LinearLayout linearLayout = this.Q;
        int i3 = wtb.i6;
        arrayList.add(new wub(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.i0, 0, new Class[]{ve6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, wtb.h6));
        arrayList.add(new wub(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        return arrayList;
    }

    public final void h0(View view) {
        TLRPC.Chat currentChannel = ((kb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qf6.M0(2131689472, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            qdVar.U = pl.U2(qf6.a0("RevokeLinkAlert", null, 2131745734, ah7.s1(i).P2 + "/" + oe2.K(currentChannel, false), currentChannel.title));
        } else {
            qdVar.U = pl.U2(qf6.a0("RevokeLinkAlertChannel", null, 2131745733, ah7.s1(i).P2 + "/" + oe2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(qf6.M0(2131745736, null), new g11(this, currentChannel, (byte) 10));
        showDialog(qdVar);
    }

    public final void i0(qd qdVar) {
        this.t0 = false;
        this.s0 = false;
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        m0(false);
        qdVar.dismiss();
    }

    public final void j0(boolean z, boolean z2) {
        if (this.n == null) {
            return;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.r.cancel();
            this.r = null;
        }
        if (z2) {
            this.r = new AnimatorSet();
            if (z) {
                this.s.setVisibility(0);
                AnimatorSet animatorSet2 = this.r;
                fj1 fj1Var = this.n;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(fj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.s, property, 1.0f));
            } else {
                if (this.n.getVisibility() != 0) {
                    this.n.setAlpha(0.0f);
                }
                this.n.setVisibility(0);
                AnimatorSet animatorSet3 = this.r;
                fj1 fj1Var2 = this.n;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(fj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.s, property2, 0.0f));
            }
            this.r.setDuration(180L);
            this.r.addListener(new y7((byte) 13, this, z));
            this.r.start();
            return;
        }
        fj1 fj1Var3 = this.n;
        if (z) {
            fj1Var3.setAlpha(1.0f);
            this.n.setVisibility(4);
            this.s.setAlpha(1.0f);
            this.s.setVisibility(0);
            return;
        }
        fj1Var3.setAlpha(1.0f);
        this.n.setVisibility(0);
        this.s.setAlpha(0.0f);
        this.s.setVisibility(4);
    }

    public final void k0() {
        if (this.w0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qf6.M0(2131744473, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131744474, null);
        alertDialog$Builder.j(qf6.M0(2131742849, null), null);
        alertDialog$Builder.g(qf6.M0(2131744482, null), new se1(this, (byte) 2));
        this.w0 = alertDialog$Builder.o();
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        k86 k86Var = new k86(2, this.currentAccount, null, getParentActivity(), this);
        k86Var.m2 = true;
        k86Var.y2 = new zi1(this, (byte) 1);
        showDialog(k86Var);
    }

    public final void m0(boolean z) {
        float f;
        if (!z) {
            pl.r(this.x0);
        }
        if (this.b != null) {
            ValueAnimator valueAnimator = this.y0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = this.b.c;
            float f3 = 0.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.y0 = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 27));
            ValueAnimator valueAnimator2 = this.y0;
            float f4 = this.b.c;
            if (z) {
                f3 = 1.0f;
            }
            valueAnimator2.setDuration(Math.abs(f4 - f3) * 200.0f);
            this.y0.setInterpolator(k63.f);
            this.y0.start();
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
        if (this.e == null) {
            return;
        }
        int i5 = 8;
        String str = null;
        if (!this.c0 && !this.l0) {
            this.U.setText(qf6.M0(2131752506, null));
            grb grbVar = this.U;
            int i6 = wtb.p7;
            grbVar.setTag(Integer.valueOf(i6));
            uub.X(this.U.getTextView(), i6, null);
            this.O.setVisibility(8);
            this.e.setVisibility(8);
            if (this.f0) {
                this.i0.setVisibility(0);
                this.N.setVisibility(8);
                grb grbVar2 = this.U;
                uub.Z(grbVar2, grbVar2.getContext(), 2131231236, wtb.b7);
                this.g0.setVisibility(8);
            } else {
                grb grbVar3 = this.U;
                uub.Z(grbVar3, grbVar3.getContext(), 2131231235, wtb.b7);
                this.i0.setVisibility(8);
                this.N.setVisibility(0);
                this.g0.setVisibility(0);
            }
        } else {
            grb grbVar4 = this.U;
            int i7 = wtb.B6;
            grbVar4.setTag(Integer.valueOf(i7));
            uub.X(this.U.getTextView(), i7, null);
            this.e.setVisibility(0);
            this.g0.setVisibility(8);
            this.N.setVisibility(8);
            grb grbVar5 = this.U;
            uub.Z(grbVar5, grbVar5.getContext(), 2131231236, wtb.b7);
            this.O.setVisibility(0);
            this.i0.setVisibility(8);
            boolean z = this.K;
            grb grbVar6 = this.U;
            boolean z2 = this.c0;
            if (z) {
                if (z2) {
                    i4 = 2131748382;
                } else {
                    i4 = 2131748379;
                }
                grbVar6.setText(qf6.M0(i4, null));
                hj5 hj5Var = this.X;
                if (this.c0) {
                    M02 = qf6.M0(2131752367, null);
                } else {
                    M02 = qf6.M0(2131752349, null);
                }
                hj5Var.setText(M02);
            } else {
                if (z2) {
                    i = 2131752289;
                } else {
                    i = 2131752224;
                }
                grbVar6.setText(qf6.M0(i, null));
                hj5 hj5Var2 = this.X;
                if (this.c0) {
                    M0 = qf6.M0(2131752367, null);
                } else {
                    M0 = qf6.M0(2131752349, null);
                }
                hj5Var2.setText(M0);
            }
            LinearLayout linearLayout = this.P;
            if (this.c0) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.Q;
            if (this.c0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
            LinearLayout linearLayout3 = this.O;
            if (this.c0) {
                M = 0;
            } else {
                M = pl.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            h96 h96Var = this.R;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            }
            h96Var.setLink(str);
            vf1 vf1Var = this.W;
            if (!this.c0 && vf1Var.length() != 0) {
                i5 = 0;
            }
            vf1Var.setVisibility(i5);
        }
        this.S.a(!this.c0);
        this.T.a(this.c0);
        this.y.clearFocus();
        pl.v1(this.y);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        ur5 ur5Var = this.x;
        if (ur5Var != null) {
            ur5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        ow3 ow3Var = this.d;
        if (ow3Var == null || !ow3Var.e) {
            return true;
        }
        if (z) {
            ow3Var.m(true);
            return false;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.R);
        es7.f(this.currentAccount).b(this, es7.S);
        if (this.j0 == 1 && !this.d0 && this.e0 == null) {
            ah7 messagesController = getMessagesController();
            long j = this.k0;
            TLRPC.ChatFull N0 = messagesController.N0(j);
            if (N0 != null) {
                this.e0 = N0.exported_invite;
            }
            if (this.e0 == null) {
                this.d0 = true;
                TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
                tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-j);
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
                tL_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new bj1(this, (byte) 3));
            }
        }
        ur5 ur5Var = this.x;
        if (ur5Var != null) {
            ur5Var.a = this;
            ur5Var.b = this;
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        es7.f(this.currentAccount).n(this, es7.R);
        es7.f(this.currentAccount).n(this, es7.S);
        ur5 ur5Var = this.x;
        if (ur5Var != null) {
            ur5Var.c();
        }
        pl.A2(getParentActivity(), this.classGuid);
        ow3 ow3Var = this.d;
        if (ow3Var != null) {
            ow3Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        ow3 ow3Var = this.d;
        if (ow3Var != null) {
            ow3Var.u();
        }
        ur5 ur5Var = this.x;
        if (ur5Var != null) {
            ur5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ur5 ur5Var = this.x;
        if (ur5Var != null) {
            ur5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ow3 ow3Var = this.d;
        if (ow3Var != null) {
            ow3Var.v();
        }
        pl.X2(getParentActivity(), this.classGuid);
        ur5 ur5Var = this.x;
        if (ur5Var != null) {
            ur5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            tj2 tj2Var = this.c;
            if (tj2Var != null) {
                tj2Var.b(wtb.w0(null, wtb.v8, false));
            }
            ve6 ve6Var = this.i0;
            if (ve6Var != null && ve6Var.getChildCount() > 0 && (this.i0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.i0.getChildAt(0)).setProgressColor(wtb.w0(null, wtb.h6, false));
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.j0 != 1) {
            this.d.requestFocus();
            ow3 ow3Var = this.d;
            hw3 hw3Var = ow3Var.a;
            hw3Var.requestFocus();
            nw3 nw3Var = ow3Var.Q;
            if (nw3Var != null) {
                ((x22) ((rfd) nw3Var).a).v(hw3Var);
            } else {
                pl.G3(hw3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.j0 == 0) {
            ur5 ur5Var = this.x;
            if (ur5Var != null) {
                ur5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                ow3 ow3Var = this.d;
                if (ow3Var != null) {
                    ow3Var.setText(string);
                } else {
                    this.G = string;
                }
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.j0 == 0) {
            ur5 ur5Var = this.x;
            if (ur5Var != null && (str = ur5Var.f) != null) {
                bundle.putString("path", str);
            }
            ow3 ow3Var = this.d;
            if (ow3Var != null) {
                String obj = ow3Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void U() {
    }
}
