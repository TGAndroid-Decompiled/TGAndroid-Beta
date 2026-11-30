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
public final class ii1 extends e implements ap7, xo5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public String G;
    public LinearLayout H;
    public kg5 I;
    public EditTextBoldCursor J;
    public boolean K;
    public j49 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public LinearLayout Q;
    public l66 R;
    public p49 S;
    public p49 T;
    public xnb U;
    public TextView V;
    public ve1 W;
    public kg5 X;
    public int Y;
    public String Z;
    public r7 a;
    public a31 a0;
    public n43 b;
    public boolean b0;
    public li2 c;
    public boolean c0;
    public su3 d;
    public boolean d0;
    public efa e;
    public TLRPC.TL_chatInviteExported e0;
    public mb0 f;
    public boolean f0;
    public xnb g0;
    public b81 h;
    public final ArrayList h0;
    public yb6 i0;
    public final int j0;
    public final long k0;
    public boolean l0;
    public final Boolean m0;
    public fi1 n;
    public TLRPC.InputFile n0;
    public TLRPC.InputFile o0;
    public TLRPC.VideoSize p0;
    public String q0;
    public AnimatorSet r;
    public double r0;
    public gi1 s;
    public boolean s0;
    public boolean t0;
    public Integer u0;
    public zec v0;
    public final rb0 w;
    public hd w0;
    public final yo5 x;
    public final zh1 x0;
    public EditTextBoldCursor y;
    public ValueAnimator y0;
    public int z0;

    public ii1(Bundle bundle) {
        super(bundle);
        this.h0 = new ArrayList();
        this.l0 = true;
        this.x0 = new zh1(this, (byte) 0);
        int i = bundle.getInt("step", 0);
        this.j0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.m0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.w = new rb0((kqb) null);
            this.x = new yo5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new bi1(this, (byte) 1));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.l0 = z;
            this.c0 = !z;
            if (!z && !this.f0) {
                this.f0 = true;
                l0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new bi1(this, (byte) 0));
            }
        }
        this.k0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final void G(float f) {
        gi1 gi1Var = this.s;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(f);
    }

    @Override
    public final void N(boolean z, boolean z2) {
        gi1 gi1Var = this.s;
        if (gi1Var == null) {
            return;
        }
        gi1Var.setProgress(0.0f);
    }

    @Override
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new ai1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.h7));
        hashSet.add(Integer.valueOf(pqb.g7));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final void b0() {
        int w0 = pqb.w0(null, pqb.O7, false);
        int w02 = pqb.w0(null, pqb.P7, false);
        int w03 = pqb.w0(null, pqb.Q7, false);
        int w04 = pqb.w0(null, pqb.R7, false);
        int w05 = pqb.w0(null, pqb.S7, false);
        int w06 = pqb.w0(null, pqb.T7, false);
        int w07 = pqb.w0(null, pqb.U7, false) + ((w06 + ((w05 + ((w04 + ((w03 + ((w02 + ((w0 + (pqb.w0(null, pqb.J7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (w07 != this.z0) {
            this.z0 = w07;
            LinearLayout linearLayout = this.N;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.N.getChildAt(i);
                    if (childAt instanceof jb) {
                        jb jbVar = (jb) childAt;
                        jbVar.d.p(jbVar.f);
                        jbVar.a.invalidate();
                    }
                }
            }
        }
    }

    public final void c0(String str) {
        if (str != null && str.length() > 0) {
            this.W.setVisibility(0);
        } else {
            this.W.setVisibility(8);
        }
        a31 a31Var = this.a0;
        if (a31Var != null) {
            gl.r(a31Var);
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
                        this.W.setText(sc6.M0(2131748651, null));
                        ve1 ve1Var = this.W;
                        int i2 = pqb.p7;
                        ve1Var.setTag(Integer.valueOf(i2));
                        nrb.X(this.W, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.W.setText(sc6.M0(2131748655, null));
                        ve1 ve1Var2 = this.W;
                        int i3 = pqb.p7;
                        ve1Var2.setTag(Integer.valueOf(i3));
                        nrb.X(this.W, i3, null);
                        return;
                    }
                }
            } else {
                this.W.setText(sc6.M0(2131748655, null));
                ve1 ve1Var3 = this.W;
                int i4 = pqb.p7;
                ve1Var3.setTag(Integer.valueOf(i4));
                nrb.X(this.W, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            ve1 ve1Var4 = this.W;
            if (length > 32) {
                ve1Var4.setText(sc6.M0(2131748654, null));
                ve1 ve1Var5 = this.W;
                int i5 = pqb.p7;
                ve1Var5.setTag(Integer.valueOf(i5));
                nrb.X(this.W, i5, null);
                return;
            }
            ve1Var4.setText(sc6.M0(2131748668, null));
            ve1 ve1Var6 = this.W;
            int i6 = pqb.F6;
            ve1Var6.setTag(Integer.valueOf(i6));
            nrb.X(this.W, i6, null);
            this.Z = str;
            a31 a31Var2 = new a31(this, str, (byte) 27);
            this.a0 = a31Var2;
            gl.e3(a31Var2, 300L);
            return;
        }
        this.W.setText(sc6.M0(2131748653, null));
        ve1 ve1Var7 = this.W;
        int i7 = pqb.p7;
        ve1Var7.setTag(Integer.valueOf(i7));
        nrb.X(this.W, i7, null);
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
        final ii1 ii1Var = this;
        su3 su3Var = ii1Var.d;
        if (su3Var != null) {
            su3Var.o();
        }
        ii1Var.actionBar.setBackButtonImage(2131231246);
        ii1Var.actionBar.setAllowOverlayTitle(true);
        ii1Var.actionBar.setActionBarMenuOnItemClick(new r8(ii1Var, (byte) 22));
        r6 u = ii1Var.actionBar.u();
        Drawable e = b00.e(context, 2131231248);
        int i14 = pqb.v8;
        int w0 = pqb.w0(null, i14, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e.setColorFilter(new PorterDuffColorFilter(w0, mode));
        li2 li2Var = new li2(pqb.w0(null, i14, false));
        ii1Var.c = li2Var;
        n43 n43Var = new n43(e, li2Var);
        ii1Var.b = n43Var;
        int M = gl.M(56.0f);
        String M0 = sc6.M0(2131751311, null);
        boolean z2 = u.c;
        a aVar = u.b;
        if (z2) {
            i = aVar.r0;
        } else {
            i = aVar.q0;
        }
        r7 c = u.c(1, 0, null, i, n43Var, M, M0, null);
        ii1Var.a = c;
        nrb.x(c, e, i14, null, mode);
        int i15 = ii1Var.j0;
        if (i15 == 0) {
            ii1Var.actionBar.setTitle(sc6.M0(2131748032, null));
            jy0 jy0Var = new jy0(ii1Var, context, (byte) 1);
            jy0Var.setOnTouchListener(new p8((byte) 26));
            ii1Var.fragmentView = jy0Var;
            int i16 = pqb.d6;
            jy0Var.setTag(Integer.valueOf(i16));
            nrb.h(i16, null, ii1Var.fragmentView);
            LinearLayout linearLayout = new LinearLayout(context);
            ii1Var.M = linearLayout;
            linearLayout.setOrientation(1);
            jy0Var.addView(ii1Var.M, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            ii1Var.M.addView(frameLayout, que.o(-1, -2));
            mb0 mb0Var = new mb0((byte) 2, context, ii1Var);
            ii1Var.f = mb0Var;
            mb0Var.setRoundRadius(gl.M(32.0f));
            rb0 rb0Var = ii1Var.w;
            rb0Var.j(5L, null, null, null);
            ii1Var.f.setImageDrawable(rb0Var);
            mb0 mb0Var2 = ii1Var.f;
            boolean z3 = sc6.a0;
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
            frameLayout.addView(mb0Var2, que.d(64, 64.0f, i17, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            b81 b81Var = new b81(ii1Var, context, paint, (byte) 1);
            ii1Var.h = b81Var;
            b81Var.setContentDescription(sc6.M0(2131752169, null));
            b81 b81Var2 = ii1Var.h;
            boolean z4 = sc6.a0;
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
            frameLayout.addView(b81Var2, que.d(64, 64.0f, i18, f3, 12.0f, f4, 12.0f));
            ii1Var.h.setOnClickListener(new ci1(ii1Var, (byte) 1));
            ii1Var.L = new j49(2131623959, gl.M(60.0f), gl.M(60.0f), false, null);
            fi1 fi1Var = new fi1((byte) 0, context, ii1Var);
            ii1Var.n = fi1Var;
            fi1Var.setScaleType(ImageView.ScaleType.CENTER);
            ii1Var.n.setAnimation(ii1Var.L);
            ii1Var.n.setEnabled(false);
            ii1Var.n.setClickable(false);
            ii1Var.n.setPadding(gl.M(0.0f), 0, 0, gl.M(1.0f));
            fi1 fi1Var2 = ii1Var.n;
            boolean z5 = sc6.a0;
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
            frameLayout.addView(fi1Var2, que.d(64, 64.0f, i19, f5, 12.0f, f6, 12.0f));
            gi1 gi1Var = new gi1(ii1Var, context, (byte) 0);
            ii1Var.s = gi1Var;
            gi1Var.setSize(gl.M(30.0f));
            ii1Var.s.setProgressColor(-1);
            ii1Var.s.setNoProgress(false);
            gi1 gi1Var2 = ii1Var.s;
            boolean z6 = sc6.a0;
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
            frameLayout.addView(gi1Var2, que.d(64, 64.0f, i20, f7, 12.0f, f8, 12.0f));
            ii1Var.h0(false, false);
            su3 su3Var2 = new su3(context, jy0Var, ii1Var, 0, false, null);
            ii1Var = ii1Var;
            ii1Var.d = su3Var2;
            su3Var2.setHint(sc6.M0(2131751081, null));
            String str = ii1Var.G;
            if (str != null) {
                ii1Var.d.setText(str);
                ii1Var.G = null;
            }
            ii1Var.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            ii1Var.d.getEditText().setSingleLine(true);
            ii1Var.d.getEditText().setImeOptions(5);
            ii1Var.d.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(ii1Var) {
                public final ii1 b;

                {
                    this.b = ii1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i21, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b = r2;
                    ii1 ii1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i21 != 5 || TextUtils.isEmpty(ii1Var2.d.getEditText().getText())) {
                                return false;
                            }
                            ii1Var2.y.requestFocus();
                            return true;
                        default:
                            if (i21 != 6 || (r7Var = ii1Var2.a) == null) {
                                return false;
                            }
                            r7Var.performClick();
                            return true;
                    }
                }
            });
            su3 su3Var3 = ii1Var.d;
            boolean z7 = sc6.a0;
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
            frameLayout.addView(su3Var3, que.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            ii1Var.y = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 18.0f);
            nrb.D(ii1Var.y, pqb.H6, null);
            EditTextBoldCursor editTextBoldCursor2 = ii1Var.y;
            int i21 = pqb.G6;
            nrb.X(editTextBoldCursor2, i21, null);
            ii1Var.y.setBackgroundDrawable(null);
            nrb.F(ii1Var.y, pqb.k6, pqb.l6, pqb.p7, ii1Var.getResourceProvider());
            ii1Var.y.setPadding(0, 0, 0, gl.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = ii1Var.y;
            if (sc6.a0) {
                i11 = 5;
            } else {
                i11 = 3;
            }
            editTextBoldCursor3.setGravity(i11);
            ii1Var.y.setInputType(180225);
            ii1Var.y.setImeOptions(6);
            ii1Var.y.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            ii1Var.y.setHint(sc6.M0(2131751416, null));
            nrb.v(ii1Var.y, i21, null);
            ii1Var.y.setCursorSize(gl.M(20.0f));
            ii1Var.y.setCursorWidth(1.5f);
            ii1Var.M.addView(ii1Var.y, que.k(24.0f, 18.0f, 24.0f, 0.0f, -1, -2));
            ii1Var.y.setOnEditorActionListener(new TextView.OnEditorActionListener(ii1Var) {
                public final ii1 b;

                {
                    this.b = ii1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i212, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b = r2;
                    ii1 ii1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i212 != 5 || TextUtils.isEmpty(ii1Var2.d.getEditText().getText())) {
                                return false;
                            }
                            ii1Var2.y.requestFocus();
                            return true;
                        default:
                            if (i212 != 6 || (r7Var = ii1Var2.a) == null) {
                                return false;
                            }
                            r7Var.performClick();
                            return true;
                    }
                }
            });
            ii1Var.y.addTextChangedListener(new hi1((byte) 0));
            TextView textView = new TextView(context);
            ii1Var.V = textView;
            textView.setTextSize(1, 15.0f);
            nrb.X(ii1Var.V, pqb.F6, null);
            TextView textView2 = ii1Var.V;
            if (sc6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            textView2.setGravity(i12);
            ii1Var.V.setText(sc6.M0(2131751419, null));
            LinearLayout linearLayout2 = ii1Var.M;
            TextView textView3 = ii1Var.V;
            if (sc6.a0) {
                i13 = 5;
            } else {
                i13 = 3;
            }
            linearLayout2.addView(textView3, que.t(-2, -2, i13, 24, 10, 24, 20));
        } else if (i15 == 1) {
            ScrollView scrollView = new ScrollView(context);
            ii1Var.fragmentView = scrollView;
            scrollView.setFillViewport(true);
            LinearLayout linearLayout3 = new LinearLayout(context);
            ii1Var.M = linearLayout3;
            linearLayout3.setOrientation(1);
            scrollView.addView(ii1Var.M, new FrameLayout.LayoutParams(-1, -2));
            ce7 messagesController = ii1Var.getMessagesController();
            long j = ii1Var.k0;
            TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
            if (M02 != null && (!fd2.T(M02) || fd2.n0(M02))) {
                z = true;
            } else {
                z = false;
            }
            ii1Var.K = z;
            a aVar2 = ii1Var.actionBar;
            if (z) {
                i2 = 2131749146;
            } else {
                i2 = 2131752255;
            }
            aVar2.setTitle(sc6.M0(i2, null));
            View view = ii1Var.fragmentView;
            int i22 = pqb.a7;
            view.setTag(Integer.valueOf(i22));
            nrb.h(i22, null, ii1Var.fragmentView);
            kg5 kg5Var = new kg5(context, 23);
            ii1Var.I = kg5Var;
            kg5Var.setHeight(46);
            kg5 kg5Var2 = ii1Var.I;
            int i23 = pqb.d6;
            nrb.h(i23, null, kg5Var2);
            kg5 kg5Var3 = ii1Var.I;
            if (ii1Var.K) {
                i3 = 2131749137;
            } else {
                i3 = 2131752233;
            }
            kg5Var3.setText(sc6.M0(i3, null));
            ii1Var.M.addView(ii1Var.I);
            LinearLayout linearLayout4 = new LinearLayout(context);
            ii1Var.H = linearLayout4;
            linearLayout4.setOrientation(1);
            nrb.h(i23, null, ii1Var.H);
            ii1Var.M.addView(ii1Var.H, que.o(-1, -2));
            p49 p49Var = new p49(context, false);
            ii1Var.S = p49Var;
            hf0 L0 = pqb.L0(false);
            int i24 = pqb.i6;
            jrb M2 = nrb.M(i24);
            p49Var.setBackground(L0);
            nrb.j(p49Var, L0, null, M2, null);
            Boolean bool = ii1Var.m0;
            if (bool != null && !bool.booleanValue()) {
                ii1Var.c0 = true;
            }
            boolean z8 = ii1Var.K;
            p49 p49Var2 = ii1Var.S;
            if (z8) {
                i4 = 1;
                p49Var2.b(sc6.M0(2131748384, null), sc6.M0(2131748383, null), false, !ii1Var.c0);
            } else {
                i4 = 1;
                p49Var2.b(sc6.M0(2131752280, null), sc6.M0(2131752277, null), false, !ii1Var.c0);
            }
            ii1Var.S.setOnClickListener(new ci1(ii1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                ii1Var.H.addView(ii1Var.S, que.o(-1, -2));
            }
            p49 p49Var3 = new p49(context, false);
            ii1Var.T = p49Var3;
            hf0 L02 = pqb.L0(false);
            jrb M3 = nrb.M(i24);
            p49Var3.setBackground(L02);
            nrb.j(p49Var3, L02, null, M3, null);
            if (bool != null && bool.booleanValue()) {
                ii1Var.c0 = false;
            }
            boolean z9 = ii1Var.K;
            p49 p49Var4 = ii1Var.T;
            if (z9) {
                p49Var4.b(sc6.M0(2131748387, null), sc6.M0(2131748386, null), false, ii1Var.c0);
            } else {
                p49Var4.b(sc6.M0(2131752291, null), sc6.M0(2131752290, null), false, ii1Var.c0);
            }
            ii1Var.T.setOnClickListener(new ci1(ii1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                ii1Var.H.addView(ii1Var.T, que.o(-1, -2));
            }
            efa efaVar = new efa(context, (ck9) null);
            ii1Var.e = efaVar;
            ii1Var.M.addView(efaVar, que.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            ii1Var.O = linearLayout5;
            linearLayout5.setOrientation(i4);
            nrb.h(i23, null, ii1Var.O);
            ii1Var.M.addView(ii1Var.O, que.o(-1, -2));
            kg5 kg5Var4 = new kg5(context);
            ii1Var.X = kg5Var4;
            ii1Var.O.addView(kg5Var4);
            LinearLayout linearLayout6 = new LinearLayout(context);
            ii1Var.P = linearLayout6;
            linearLayout6.setOrientation(0);
            ii1Var.O.addView(ii1Var.P, que.k(21.0f, 7.0f, 21.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            ii1Var.J = editTextBoldCursor4;
            editTextBoldCursor4.setText(ce7.s1(ii1Var.currentAccount).N2 + "/");
            ii1Var.J.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = ii1Var.J;
            int i25 = pqb.H6;
            nrb.D(editTextBoldCursor5, i25, null);
            EditTextBoldCursor editTextBoldCursor6 = ii1Var.J;
            int i26 = pqb.G6;
            nrb.X(editTextBoldCursor6, i26, null);
            ii1Var.J.setMaxLines(1);
            ii1Var.J.setLines(1);
            ii1Var.J.setEnabled(false);
            ii1Var.J.setBackgroundDrawable(null);
            ii1Var.J.setPadding(0, 0, 0, 0);
            ii1Var.J.setSingleLine(true);
            ii1Var.J.setInputType(163840);
            ii1Var.J.setImeOptions(6);
            ii1Var.P.addView(ii1Var.J, que.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            ii1Var.y = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            nrb.D(ii1Var.y, i25, null);
            nrb.X(ii1Var.y, i26, null);
            ii1Var.y.setMaxLines(1);
            ii1Var.y.setLines(1);
            ii1Var.y.setBackgroundDrawable(null);
            ii1Var.y.setPadding(0, 0, 0, 0);
            ii1Var.y.setSingleLine(true);
            ii1Var.y.setInputType(163872);
            ii1Var.y.setImeOptions(6);
            ii1Var.y.setHint(sc6.M0(2131752223, null));
            nrb.v(ii1Var.y, i26, null);
            ii1Var.y.setCursorSize(gl.M(20.0f));
            ii1Var.y.setCursorWidth(1.5f);
            ii1Var.P.addView(ii1Var.y, que.o(-1, 36));
            ii1Var.y.addTextChangedListener(new b7(ii1Var, (byte) 6));
            LinearLayout linearLayout7 = new LinearLayout(context);
            ii1Var.Q = linearLayout7;
            linearLayout7.setOrientation(1);
            ii1Var.O.addView(ii1Var.Q, que.o(-1, -2));
            l66 l66Var = new l66(context, ii1Var, null, true, fd2.T(ii1Var.getMessagesController().M0(Long.valueOf(j))));
            ii1Var.R = l66Var;
            l66Var.b(true);
            ii1Var.R.d(0, null, false);
            ii1Var.Q.addView(ii1Var.R);
            ve1 ve1Var = new ve1((byte) 1, context, ii1Var);
            ii1Var.W = ve1Var;
            nrb.G(ve1Var, pqb.J6, null);
            nrb.C(ii1Var.W, pqb.K6, null);
            ii1Var.W.setTextSize(1, 15.0f);
            ve1 ve1Var2 = ii1Var.W;
            if (sc6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            ve1Var2.setGravity(i5);
            ii1Var.W.setVisibility(8);
            ii1Var.W.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
            LinearLayout linearLayout8 = ii1Var.O;
            ve1 ve1Var3 = ii1Var.W;
            if (sc6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            linearLayout8.addView(ve1Var3, que.t(-2, -2, i6, 18, 3, 18, 7));
            xnb xnbVar = new xnb(context);
            ii1Var.U = xnbVar;
            int i27 = pqb.b7;
            nrb.Z(xnbVar, context, 2131231236, i27);
            ii1Var.M.addView(ii1Var.U, que.o(-1, -2));
            yb6 yb6Var = new yb6(context);
            ii1Var.i0 = yb6Var;
            ii1Var.M.addView(yb6Var, que.o(-1, -2));
            LinearLayout linearLayout9 = new LinearLayout(context);
            ii1Var.N = linearLayout9;
            nrb.h(i23, null, linearLayout9);
            ii1Var.N.setOrientation(1);
            ii1Var.M.addView(ii1Var.N, que.o(-1, -2));
            xnb xnbVar2 = new xnb(context);
            ii1Var.g0 = xnbVar2;
            nrb.Z(xnbVar2, context, 2131231236, i27);
            ii1Var.M.addView(ii1Var.g0, que.o(-1, -2));
            ii1Var.l0();
        }
        return ii1Var.fragmentView;
    }

    public final void d0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = ce7.s1(this.currentAccount).h1(this.k0);
        this.Y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new fn0(this, str, tL_channels_checkUsername, (byte) 14), 2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.S) {
            hd hdVar = this.w0;
            if (hdVar != null) {
                try {
                    hdVar.dismiss();
                    this.w0 = null;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
            k0(false);
            this.t0 = false;
        } else if (i == ep7.R) {
            hd hdVar2 = this.w0;
            if (hdVar2 != null) {
                try {
                    hdVar2.dismiss();
                    this.w0 = null;
                } catch (Exception e2) {
                    yc4.g(e2, true);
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
                ce7.s1(this.currentAccount).z(longValue, null, this.n0, this.o0, this.p0, this.r0, this.q0, this.E, this.F, null);
            }
            ii1 ii1Var = new ii1(bundle);
            ii1Var.v0 = this.v0;
            presentFragment(ii1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        yo5 yo5Var = this.x;
        if (yo5Var != null && yo5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        yo5 yo5Var = this.x;
        if ((yo5Var == null || dialog != yo5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    public final void e0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = ce7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new bi1(this, (byte) 2), 64);
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f0(View view) {
        TLRPC.Chat currentChannel = ((jb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            hdVar.U = gl.T2(sc6.a0("RevokeLinkAlert", null, 2131745741, ce7.s1(i).N2 + "/" + fd2.K(currentChannel, false), currentChannel.title));
        } else {
            hdVar.U = gl.T2(sc6.a0("RevokeLinkAlertChannel", null, 2131745740, ce7.s1(i).N2 + "/" + fd2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131745743, null), new i01(this, currentChannel, (byte) 10));
        showDialog(hdVar);
    }

    public final void g0(hd hdVar) {
        this.t0 = false;
        this.s0 = false;
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        k0(false);
        hdVar.dismiss();
    }

    @Override
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.d.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        su3 su3Var = this.d;
        int i = pqb.k6;
        arrayList.add(new prb(su3Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        su3 su3Var2 = this.d;
        int i2 = pqb.l6;
        arrayList.add(new prb(su3Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.y, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.y, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.e, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.b7));
        LinearLayout linearLayout = this.Q;
        int i3 = pqb.i6;
        arrayList.add(new prb(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(this.i0, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, pqb.h6));
        arrayList.add(new prb(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i3));
        return arrayList;
    }

    public final void h0(boolean z, boolean z2) {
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
                fi1 fi1Var = this.n;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(fi1Var, property, 0.0f), ObjectAnimator.ofFloat(this.s, property, 1.0f));
            } else {
                if (this.n.getVisibility() != 0) {
                    this.n.setAlpha(0.0f);
                }
                this.n.setVisibility(0);
                AnimatorSet animatorSet3 = this.r;
                fi1 fi1Var2 = this.n;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(fi1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.s, property2, 0.0f));
            }
            this.r.setDuration(180L);
            this.r.addListener(new y7((byte) 13, this, z));
            this.r.start();
            return;
        }
        fi1 fi1Var3 = this.n;
        if (z) {
            fi1Var3.setAlpha(1.0f);
            this.n.setVisibility(4);
            this.s.setAlpha(1.0f);
            this.s.setVisibility(0);
            return;
        }
        fi1Var3.setAlpha(1.0f);
        this.n.setVisibility(0);
        this.s.setAlpha(0.0f);
        this.s.setVisibility(4);
    }

    public final void i0() {
        if (this.w0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(2131744481, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131744482, null);
        alertDialog$Builder.j(sc6.M0(2131742857, null), null);
        alertDialog$Builder.g(sc6.M0(2131744490, null), new td1(this, (byte) 2));
        this.w0 = alertDialog$Builder.o();
    }

    public final void j0() {
        if (getParentActivity() == null) {
            return;
        }
        o56 o56Var = new o56(2, this.currentAccount, null, getParentActivity(), this);
        o56Var.q2 = true;
        o56Var.C2 = new zh1(this, (byte) 1);
        showDialog(o56Var);
    }

    public final void k0(boolean z) {
        float f;
        if (!z) {
            gl.r(this.x0);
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
            ofFloat.addUpdateListener(new g0(this, (byte) 26));
            ValueAnimator valueAnimator2 = this.y0;
            float f4 = this.b.c;
            if (z) {
                f3 = 1.0f;
            }
            valueAnimator2.setDuration(Math.abs(f4 - f3) * 200.0f);
            this.y0.setInterpolator(t43.f);
            this.y0.start();
        }
    }

    public final void l0() {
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
            this.U.setText(sc6.M0(2131752506, null));
            xnb xnbVar = this.U;
            int i6 = pqb.p7;
            xnbVar.setTag(Integer.valueOf(i6));
            nrb.X(this.U.getTextView(), i6, null);
            this.O.setVisibility(8);
            this.e.setVisibility(8);
            if (this.f0) {
                this.i0.setVisibility(0);
                this.N.setVisibility(8);
                xnb xnbVar2 = this.U;
                nrb.Z(xnbVar2, xnbVar2.getContext(), 2131231236, pqb.b7);
                this.g0.setVisibility(8);
            } else {
                xnb xnbVar3 = this.U;
                nrb.Z(xnbVar3, xnbVar3.getContext(), 2131231235, pqb.b7);
                this.i0.setVisibility(8);
                this.N.setVisibility(0);
                this.g0.setVisibility(0);
            }
        } else {
            xnb xnbVar4 = this.U;
            int i7 = pqb.B6;
            xnbVar4.setTag(Integer.valueOf(i7));
            nrb.X(this.U.getTextView(), i7, null);
            this.e.setVisibility(0);
            this.g0.setVisibility(8);
            this.N.setVisibility(8);
            xnb xnbVar5 = this.U;
            nrb.Z(xnbVar5, xnbVar5.getContext(), 2131231236, pqb.b7);
            this.O.setVisibility(0);
            this.i0.setVisibility(8);
            boolean z = this.K;
            xnb xnbVar6 = this.U;
            boolean z2 = this.c0;
            if (z) {
                if (z2) {
                    i4 = 2131748385;
                } else {
                    i4 = 2131748382;
                }
                xnbVar6.setText(sc6.M0(i4, null));
                kg5 kg5Var = this.X;
                if (this.c0) {
                    M02 = sc6.M0(2131752367, null);
                } else {
                    M02 = sc6.M0(2131752349, null);
                }
                kg5Var.setText(M02);
            } else {
                if (z2) {
                    i = 2131752289;
                } else {
                    i = 2131752224;
                }
                xnbVar6.setText(sc6.M0(i, null));
                kg5 kg5Var2 = this.X;
                if (this.c0) {
                    M0 = sc6.M0(2131752367, null);
                } else {
                    M0 = sc6.M0(2131752349, null);
                }
                kg5Var2.setText(M0);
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
                M = gl.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            l66 l66Var = this.R;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            }
            l66Var.setLink(str);
            ve1 ve1Var = this.W;
            if (!this.c0 && ve1Var.length() != 0) {
                i5 = 0;
            }
            ve1Var.setVisibility(i5);
        }
        this.S.a(!this.c0);
        this.T.a(this.c0);
        this.y.clearFocus();
        gl.u1(this.y);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        yo5 yo5Var = this.x;
        if (yo5Var != null) {
            yo5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        su3 su3Var = this.d;
        if (su3Var == null || !su3Var.e) {
            return true;
        }
        if (z) {
            su3Var.k(true);
            return false;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.R);
        ep7.f(this.currentAccount).b(this, ep7.S);
        if (this.j0 == 1 && !this.d0 && this.e0 == null) {
            ce7 messagesController = getMessagesController();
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
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new bi1(this, (byte) 3));
            }
        }
        yo5 yo5Var = this.x;
        if (yo5Var != null) {
            yo5Var.a = this;
            yo5Var.b = this;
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
        ep7.f(this.currentAccount).n(this, ep7.R);
        ep7.f(this.currentAccount).n(this, ep7.S);
        yo5 yo5Var = this.x;
        if (yo5Var != null) {
            yo5Var.c();
        }
        gl.z2(getParentActivity(), this.classGuid);
        su3 su3Var = this.d;
        if (su3Var != null) {
            su3Var.o();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        su3 su3Var = this.d;
        if (su3Var != null) {
            su3Var.r();
        }
        yo5 yo5Var = this.x;
        if (yo5Var != null) {
            yo5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        yo5 yo5Var = this.x;
        if (yo5Var != null) {
            yo5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        su3 su3Var = this.d;
        if (su3Var != null) {
            su3Var.s();
        }
        gl.W2(getParentActivity(), this.classGuid);
        yo5 yo5Var = this.x;
        if (yo5Var != null) {
            yo5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            b0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            li2 li2Var = this.c;
            if (li2Var != null) {
                li2Var.b(pqb.w0(null, pqb.v8, false));
            }
            yb6 yb6Var = this.i0;
            if (yb6Var != null && yb6Var.getChildCount() > 0 && (this.i0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.i0.getChildAt(0)).setProgressColor(pqb.w0(null, pqb.h6, false));
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.j0 != 1) {
            this.d.requestFocus();
            mu3 mu3Var = this.d.a;
            mu3Var.requestFocus();
            gl.F3(mu3Var);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.j0 == 0) {
            yo5 yo5Var = this.x;
            if (yo5Var != null) {
                yo5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                su3 su3Var = this.d;
                if (su3Var != null) {
                    su3Var.setText(string);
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
            yo5 yo5Var = this.x;
            if (yo5Var != null && (str = yo5Var.f) != null) {
                bundle.putString("path", str);
            }
            su3 su3Var = this.d;
            if (su3Var != null) {
                String obj = su3Var.getText().toString();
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
    public final void S() {
    }
}
