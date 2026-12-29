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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class vj1 extends e implements ax7, pu5 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public bm5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public ic9 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public jc6 T;
    public oc9 U;
    public oc9 V;
    public fje W;
    public fje X;
    public lg1 Y;
    public bm5 Z;
    public jva a;
    public int a0;
    public m8a b;
    public String b0;
    public tj1 c;
    public oj1 c0;
    public tma d;
    public boolean d0;
    public od0 e;
    public boolean e0;
    public u91 f;
    public boolean f0;
    public o2c g0;
    public rj1 h;
    public boolean h0;
    public fje i0;
    public final ArrayList j0;
    public th6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public g6c p0;
    public g6c q0;
    public sj1 r;
    public TLRPC.VideoSize r0;
    public final sd0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final qu5 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public nbf x0;
    public TLRPC.FileLocation y;
    public ze y0;
    public final mj1 z0;

    public vj1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        this.n0 = true;
        this.z0 = new mj1(this, (byte) 4);
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new sd0((ule) null);
            this.w = new qu5(1, true, true);
            ?? tLMethod = new TLMethod();
            tLMethod.username = "1";
            tLMethod.channel = new TLObject();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new nj1(this, (byte) 2));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                u0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new nj1(this, (byte) 0));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void N(float f) {
        sj1 sj1Var = this.r;
        if (sj1Var == null) {
            return;
        }
        sj1Var.setProgress(f);
    }

    @Override
    public final void W(boolean z, boolean z2) {
        sj1 sj1Var = this.r;
        if (sj1Var == null) {
            return;
        }
        sj1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.b7));
        hashSet.add(Integer.valueOf(yle.a7));
        hashSet.add(Integer.valueOf(yle.F6));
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
        tj1 tj1Var;
        final vj1 vj1Var = this;
        tj1 tj1Var2 = vj1Var.c;
        if (tj1Var2 != null) {
            tj1Var2.q();
        }
        boolean z2 = true;
        vj1Var.setHasOwnBackground(true);
        vj1Var.simpleActionBar.setBackButtonImage(2131231249);
        vj1Var.simpleActionBar.setActionBarMenuOnItemClick(new s8(vj1Var, (byte) 23));
        gva gvaVar = vj1Var.simpleActionBar;
        int i11 = vj1Var.l0;
        if (i11 == 0) {
            i = 2131751676;
        } else if (vj1Var.x0 == null) {
            i = 2131747786;
        } else {
            i = 2131751277;
        }
        vj1Var.a = gvaVar.D(1, fj6.M0(i, null), null, null);
        t1 t1Var = new t1(context, (byte) 12);
        vj1Var.O = t1Var;
        t1Var.setOrientation(1);
        m8a m8aVar = new m8a(context, vj1Var.O, vj1Var.resourceProvider, false);
        vj1Var.b = m8aVar;
        m8aVar.setFillViewport(true);
        vj1Var.b.setDrawBackground(true);
        vj1Var.b.setOverScrollMode(0);
        vj1Var.b.addView(vj1Var.O, new FrameLayout.LayoutParams(-1, -2));
        if (i11 == 0) {
            vj1Var.simpleActionBar.setTitle(fj6.M0(2131747887, null));
            zz0 zz0Var = new zz0(vj1Var, context, (byte) 1);
            zz0Var.setOnTouchListener(new q8((byte) 24));
            zz0Var.addView(vj1Var.b, euh.g());
            vj1Var.fragmentView = zz0Var;
            FrameLayout frameLayout = new FrameLayout(context);
            vj1Var.O.addView(frameLayout, euh.o(-1, -2));
            od0 od0Var = new od0((byte) 2, context, vj1Var);
            vj1Var.e = od0Var;
            od0Var.setRoundRadius(nm.M(32.0f));
            sd0 sd0Var = vj1Var.s;
            sd0Var.j(5L, null, null, null);
            vj1Var.e.setImageDrawable(sd0Var);
            od0 od0Var2 = vj1Var.e;
            boolean z3 = fj6.a0;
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
            frameLayout.addView(od0Var2, euh.d(64, 64.0f, i12, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            u91 u91Var = new u91(vj1Var, context, paint, (byte) 1);
            vj1Var.f = u91Var;
            u91Var.setContentDescription(fj6.M0(2131752136, null));
            u91 u91Var2 = vj1Var.f;
            boolean z4 = fj6.a0;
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
            frameLayout.addView(u91Var2, euh.d(64, 64.0f, i13, f3, 12.0f, f4, 12.0f));
            vj1Var.f.setOnClickListener(new pj1(vj1Var, (byte) 1));
            vj1Var.N = new ic9(2131623959, nm.M(60.0f), nm.M(60.0f), false, null);
            rj1 rj1Var = new rj1((byte) 0, context, vj1Var);
            vj1Var.h = rj1Var;
            rj1Var.setScaleType(ImageView.ScaleType.CENTER);
            vj1Var.h.setAnimation(vj1Var.N);
            vj1Var.h.setEnabled(false);
            vj1Var.h.setClickable(false);
            vj1Var.h.setPadding(nm.M(0.0f), 0, 0, nm.M(1.0f));
            rj1 rj1Var2 = vj1Var.h;
            boolean z5 = fj6.a0;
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
            frameLayout.addView(rj1Var2, euh.d(64, 64.0f, i14, f5, 12.0f, f6, 12.0f));
            sj1 sj1Var = new sj1(vj1Var, context, (byte) 0);
            vj1Var.r = sj1Var;
            sj1Var.setSize(nm.M(30.0f));
            vj1Var.r.setProgressColor(-1);
            vj1Var.r.setNoProgress(false);
            sj1 sj1Var2 = vj1Var.r;
            boolean z6 = fj6.a0;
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
            frameLayout.addView(sj1Var2, euh.d(64, 64.0f, i15, f7, 12.0f, f8, 12.0f));
            vj1Var.q0(false, false);
            tj1 tj1Var3 = new tj1(context, zz0Var, vj1Var, 0, false, null, (byte) 0);
            vj1Var = vj1Var;
            vj1Var.c = tj1Var3;
            tj1Var3.N = true;
            tj1Var3.setHint(fj6.M0(2131751047, null));
            String str = vj1Var.I;
            if (str != null) {
                vj1Var.c.setText(str);
                vj1Var.I = null;
            }
            vj1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            vj1Var.c.getEditText().setSingleLine(true);
            vj1Var.c.getEditText().setImeOptions(5);
            vj1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(vj1Var) {
                public final vj1 b;

                {
                    this.b = vj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
                    byte b = r2;
                    vj1 vj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i16 != 5 || TextUtils.isEmpty(vj1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            vj1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i16 != 6) {
                                return false;
                            }
                            vj1Var2.p0();
                            return true;
                    }
                }
            });
            vj1Var.c.getEditText().addTextChangedListener(new uj1(vj1Var, (byte) 0));
            tj1 tj1Var4 = vj1Var.c;
            boolean z7 = fj6.a0;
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
            frameLayout.addView(tj1Var4, euh.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            vj1Var.O.addView(new tma(context, (y69) null), euh.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            vj1Var.O.addView(frameLayout2, euh.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            vj1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            ane.D(vj1Var.x, yle.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = vj1Var.x;
            int i16 = yle.A6;
            ane.X(editTextBoldCursor2, i16, null);
            vj1Var.x.setBackgroundDrawable(null);
            vj1Var.x.setPadding(0, 0, 0, nm.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = vj1Var.x;
            if (fj6.a0) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            editTextBoldCursor3.setGravity(i10);
            vj1Var.x.setInputType(180225);
            vj1Var.x.setImeOptions(6);
            vj1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            vj1Var.x.setHint(fj6.M0(2131751382, null));
            ane.v(vj1Var.x, i16, null);
            vj1Var.x.setCursorSize(nm.M(20.0f));
            vj1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(vj1Var.x, euh.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            vj1Var.x.setOnEditorActionListener(new TextView.OnEditorActionListener(vj1Var) {
                public final vj1 b;

                {
                    this.b = vj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i162, KeyEvent keyEvent) {
                    byte b = r2;
                    vj1 vj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i162 != 5 || TextUtils.isEmpty(vj1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            vj1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i162 != 6) {
                                return false;
                            }
                            vj1Var2.p0();
                            return true;
                    }
                }
            });
            fje fjeVar = new fje(context, vj1Var.resourceProvider);
            vj1Var.X = fjeVar;
            fjeVar.setText(fj6.M0(2131751385, null));
            vj1Var.O.addView(vj1Var.X, euh.o(-1, -2));
            jva jvaVar = vj1Var.a;
            if (jvaVar != null && i11 == 0 && (tj1Var = vj1Var.c) != null) {
                if (tj1Var.a.length() <= 0) {
                    z2 = false;
                }
                jvaVar.a(z2, false);
            }
        } else if (i11 == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(vj1Var.b, euh.g());
            vj1Var.fragmentView = frameLayout3;
            mk7 messagesController = vj1Var.getMessagesController();
            long j = vj1Var.m0;
            bxb O0 = messagesController.O0(Long.valueOf(j));
            if (O0 != null && (!qe2.T(O0) || qe2.n0(O0))) {
                z = true;
            } else {
                z = false;
            }
            vj1Var.M = z;
            gva gvaVar2 = vj1Var.simpleActionBar;
            if (z) {
                i2 = 2131749042;
            } else {
                i2 = 2131752222;
            }
            gvaVar2.setTitle(fj6.M0(i2, null));
            bm5 bm5Var = new bm5(context, 23);
            vj1Var.K = bm5Var;
            bm5Var.setHeight(46);
            bm5 bm5Var2 = vj1Var.K;
            if (vj1Var.M) {
                i3 = 2131749033;
            } else {
                i3 = 2131752200;
            }
            bm5Var2.setText(fj6.M0(i3, null));
            vj1Var.O.addView(vj1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            vj1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            vj1Var.O.addView(vj1Var.J, euh.o(-1, -2));
            vj1Var.U = new oc9(context, false);
            Boolean bool = vj1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                vj1Var.e0 = true;
            }
            boolean z8 = vj1Var.M;
            oc9 oc9Var = vj1Var.U;
            if (z8) {
                oc9Var.b(fj6.M0(2131748244, null), fj6.M0(2131748243, null), false, !vj1Var.e0);
            } else {
                oc9Var.b(fj6.M0(2131752247, null), fj6.M0(2131752244, null), false, !vj1Var.e0);
            }
            vj1Var.U.setOnClickListener(new pj1(vj1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                vj1Var.J.addView(vj1Var.U, euh.o(-1, -2));
            }
            vj1Var.V = new oc9(context, false);
            if (bool != null && bool.booleanValue()) {
                vj1Var.e0 = false;
            }
            boolean z9 = vj1Var.M;
            oc9 oc9Var2 = vj1Var.V;
            if (z9) {
                oc9Var2.b(fj6.M0(2131748247, null), fj6.M0(2131748246, null), false, vj1Var.e0);
            } else {
                oc9Var2.b(fj6.M0(2131752258, null), fj6.M0(2131752257, null), false, vj1Var.e0);
            }
            vj1Var.V.setOnClickListener(new pj1(vj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                vj1Var.J.addView(vj1Var.V, euh.o(-1, -2));
            }
            tma tmaVar = new tma(context, (y69) null);
            vj1Var.d = tmaVar;
            vj1Var.O.addView(tmaVar, euh.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            vj1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            vj1Var.O.addView(vj1Var.Q, euh.o(-1, -2));
            bm5 bm5Var3 = new bm5(context, 23);
            vj1Var.Z = bm5Var3;
            vj1Var.Q.addView(bm5Var3);
            LinearLayout linearLayout3 = new LinearLayout(context);
            vj1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            vj1Var.Q.addView(vj1Var.R, euh.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            vj1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(mk7.w1(vj1Var.currentAccount).S2 + "/");
            vj1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = vj1Var.L;
            int i17 = yle.B6;
            ane.D(editTextBoldCursor5, i17, null);
            EditTextBoldCursor editTextBoldCursor6 = vj1Var.L;
            int i18 = yle.A6;
            ane.X(editTextBoldCursor6, i18, null);
            vj1Var.L.setMaxLines(1);
            vj1Var.L.setLines(1);
            vj1Var.L.setEnabled(false);
            vj1Var.L.setBackgroundDrawable(null);
            vj1Var.L.setPadding(0, 0, 0, 0);
            vj1Var.L.setSingleLine(true);
            vj1Var.L.setInputType(163840);
            vj1Var.L.setImeOptions(6);
            vj1Var.R.addView(vj1Var.L, euh.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            vj1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            ane.D(vj1Var.x, i17, null);
            ane.X(vj1Var.x, i18, null);
            vj1Var.x.setMaxLines(1);
            vj1Var.x.setLines(1);
            vj1Var.x.setBackgroundDrawable(null);
            vj1Var.x.setPadding(0, 0, 0, 0);
            vj1Var.x.setSingleLine(true);
            vj1Var.x.setInputType(163872);
            vj1Var.x.setImeOptions(6);
            vj1Var.x.setHint(fj6.M0(2131752190, null));
            ane.v(vj1Var.x, i18, null);
            vj1Var.x.setCursorSize(nm.M(20.0f));
            vj1Var.x.setCursorWidth(1.5f);
            vj1Var.R.addView(vj1Var.x, euh.o(-1, 36));
            vj1Var.x.addTextChangedListener(new uj1(vj1Var, (byte) 1));
            LinearLayout linearLayout4 = new LinearLayout(context);
            vj1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            vj1Var.Q.addView(vj1Var.S, euh.o(-1, -2));
            jc6 jc6Var = new jc6(context, vj1Var, null, true, qe2.T(vj1Var.getMessagesController().O0(Long.valueOf(j))));
            vj1Var.T = jc6Var;
            jc6Var.b(true);
            vj1Var.T.e(0, null, false);
            vj1Var.S.addView(vj1Var.T);
            lg1 lg1Var = new lg1((byte) 1, context, vj1Var);
            vj1Var.Y = lg1Var;
            ane.G(lg1Var, yle.D6, null);
            ane.C(vj1Var.Y, yle.E6, null);
            vj1Var.Y.setTextSize(1, 15.0f);
            lg1 lg1Var2 = vj1Var.Y;
            if (fj6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            lg1Var2.setGravity(i4);
            vj1Var.Y.setVisibility(8);
            vj1Var.Y.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
            LinearLayout linearLayout5 = vj1Var.Q;
            lg1 lg1Var3 = vj1Var.Y;
            if (fj6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            linearLayout5.addView(lg1Var3, euh.t(-2, -2, i5, 20, 3, 20, 7));
            fje fjeVar2 = new fje(context, vj1Var.resourceProvider);
            vj1Var.W = fjeVar2;
            vj1Var.O.addView(fjeVar2, euh.o(-1, -2));
            th6 th6Var = new th6(context);
            vj1Var.k0 = th6Var;
            vj1Var.O.addView(th6Var, euh.o(-1, -2));
            LinearLayout linearLayout6 = new LinearLayout(context);
            vj1Var.P = linearLayout6;
            linearLayout6.setOrientation(1);
            vj1Var.O.addView(vj1Var.P, euh.o(-1, -2));
            fje fjeVar3 = new fje(context, vj1Var.resourceProvider);
            vj1Var.i0 = fjeVar3;
            vj1Var.O.addView(fjeVar3, euh.o(-1, -2));
            vj1Var.u0();
        }
        return vj1Var.fragmentView;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.U) {
            ze zeVar = this.y0;
            if (zeVar != null) {
                try {
                    zeVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
            t0(false);
            this.v0 = false;
        } else if (i == ex7.T) {
            ze zeVar2 = this.y0;
            if (zeVar2 != null) {
                try {
                    zeVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    ug4.g(e2, true);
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
                mk7.w1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            vj1 vj1Var = new vj1(bundle);
            vj1Var.x0 = this.x0;
            presentFragment(vj1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        qu5 qu5Var = this.w;
        if (qu5Var != null && qu5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        qu5 qu5Var = this.w;
        if ((qu5Var == null || dialog != qu5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final m8a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        tj1 tj1Var = this.c;
        int i = yle.e6;
        arrayList.add(new cne(tj1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        tj1 tj1Var2 = this.c;
        int i2 = yle.f6;
        arrayList.add(new cne(tj1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = yle.c6;
        arrayList.add(new cne(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.k0, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.V, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i3));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int v0 = yle.v0(null, yle.I7, false);
        int v02 = yle.v0(null, yle.J7, false);
        int v03 = yle.v0(null, yle.K7, false);
        int v04 = yle.v0(null, yle.L7, false);
        int v05 = yle.v0(null, yle.M7, false);
        int v06 = yle.v0(null, yle.N7, false);
        int v07 = yle.v0(null, yle.O7, false) + ((v06 + ((v05 + ((v04 + ((v03 + ((v02 + ((v0 + (yle.v0(null, yle.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v07 != this.A0) {
            this.A0 = v07;
            LinearLayout linearLayout = this.P;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.P.getChildAt(i);
                    if (childAt instanceof lb) {
                        lb lbVar = (lb) childAt;
                        lbVar.d.o(lbVar.f);
                        lbVar.a.invalidate();
                    }
                }
            }
        }
    }

    public final void k0(String str) {
        if (str != null && str.length() > 0) {
            this.Y.setVisibility(0);
        } else {
            this.Y.setVisibility(8);
        }
        oj1 oj1Var = this.c0;
        if (oj1Var != null) {
            nm.r(oj1Var);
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
                        this.Y.setText(fj6.M0(2131748541, null));
                        lg1 lg1Var = this.Y;
                        int i2 = yle.j7;
                        lg1Var.setTag(Integer.valueOf(i2));
                        ane.X(this.Y, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.Y.setText(fj6.M0(2131748545, null));
                        lg1 lg1Var2 = this.Y;
                        int i3 = yle.j7;
                        lg1Var2.setTag(Integer.valueOf(i3));
                        ane.X(this.Y, i3, null);
                        return;
                    }
                }
            } else {
                this.Y.setText(fj6.M0(2131748545, null));
                lg1 lg1Var3 = this.Y;
                int i4 = yle.j7;
                lg1Var3.setTag(Integer.valueOf(i4));
                ane.X(this.Y, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            lg1 lg1Var4 = this.Y;
            if (length > 32) {
                lg1Var4.setText(fj6.M0(2131748544, null));
                lg1 lg1Var5 = this.Y;
                int i5 = yle.j7;
                lg1Var5.setTag(Integer.valueOf(i5));
                ane.X(this.Y, i5, null);
                return;
            }
            lg1Var4.setText(fj6.M0(2131748558, null));
            lg1 lg1Var6 = this.Y;
            int i6 = yle.z6;
            lg1Var6.setTag(Integer.valueOf(i6));
            ane.X(this.Y, i6, null);
            this.b0 = str;
            oj1 oj1Var2 = new oj1(this, str, (byte) 0);
            this.c0 = oj1Var2;
            nm.i3(oj1Var2, 300L);
            return;
        }
        this.Y.setText(fj6.M0(2131748543, null));
        lg1 lg1Var7 = this.Y;
        int i7 = yle.j7;
        lg1Var7.setTag(Integer.valueOf(i7));
        ane.X(this.Y, i7, null);
    }

    public final void l0(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.username = str;
        tLMethod.channel = mk7.w1(this.currentAccount).j1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new dp0(this, str, (Object) tLMethod, (byte) 14), 2);
    }

    public final void m0(bxb bxbVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.channel = mk7.k1(bxbVar);
        tLMethod.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new nj1(this, (byte) 1), 64);
    }

    public final void n0(View view) {
        bxb currentChannel = ((lb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            zeVar.X = nm.X2(fj6.a0("RevokeLinkAlert", null, 2131745550, mk7.w1(i).S2 + "/" + qe2.K(currentChannel, false), currentChannel.title));
        } else {
            zeVar.X = nm.X2(fj6.a0("RevokeLinkAlertChannel", null, 2131745549, mk7.w1(i).S2 + "/" + qe2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131745552, null), new z11(this, currentChannel, (byte) 10));
        showDialog(zeVar);
    }

    public final void o0(ze zeVar) {
        this.v0 = false;
        this.u0 = false;
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        t0(false);
        zeVar.dismiss();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        qu5 qu5Var = this.w;
        if (qu5Var != null) {
            qu5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        tj1 tj1Var = this.c;
        if (tj1Var != null && tj1Var.e) {
            if (z) {
                tj1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.T);
        ex7.f(this.currentAccount).b(this, ex7.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            mk7 messagesController = getMessagesController();
            long j = this.m0;
            dxb P0 = messagesController.P0(j);
            if (P0 != null) {
                this.g0 = P0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = getMessagesController().n1(-j);
                tLMethod.admin_id = getMessagesController().u1(getUserConfig().f());
                tLMethod.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new nj1(this, (byte) 3));
            }
        }
        qu5 qu5Var = this.w;
        if (qu5Var != null) {
            qu5Var.a = this;
            qu5Var.b = this;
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
        ex7.f(this.currentAccount).n(this, ex7.T);
        ex7.f(this.currentAccount).n(this, ex7.U);
        qu5 qu5Var = this.w;
        if (qu5Var != null) {
            qu5Var.c();
        }
        nm.C2(getParentActivity(), this.classGuid);
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            tj1Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            tj1Var.u();
        }
        qu5 qu5Var = this.w;
        if (qu5Var != null) {
            qu5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        qu5 qu5Var = this.w;
        if (qu5Var != null) {
            qu5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        tj1 tj1Var = this.c;
        if (tj1Var != null) {
            tj1Var.v();
        }
        nm.a3(getParentActivity(), this.classGuid);
        qu5 qu5Var = this.w;
        if (qu5Var != null) {
            qu5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            j0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            th6 th6Var = this.k0;
            if (th6Var != null && th6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(yle.v0(null, yle.b6, false));
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.l0 != 1) {
            this.c.requestFocus();
            tj1 tj1Var = this.c;
            ux3 ux3Var = tj1Var.a;
            ux3Var.requestFocus();
            zx3 zx3Var = tj1Var.T;
            if (zx3Var != null) {
                ((w22) ((kq6) zx3Var).b).v(ux3Var);
            } else {
                nm.J3(ux3Var);
            }
        }
    }

    @Override
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1(this, g6cVar, g6cVar2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    public final void p0() {
        mj1 mj1Var = this.z0;
        int i = this.l0;
        if (i == 0) {
            if (getParentActivity() != null) {
                if (this.v0) {
                    r0();
                } else if (this.c.a.length() == 0) {
                    Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator != null) {
                        vibrator.vibrate(200L);
                    }
                    nm.E3(this.c);
                } else {
                    this.v0 = true;
                    nm.i3(mj1Var, 200L);
                    if (this.w.g()) {
                        this.u0 = true;
                    } else {
                        this.w0 = Integer.valueOf(mk7.w1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    }
                }
            }
        } else if (i == 1) {
            boolean z = this.e0;
            long j = this.m0;
            if (!z) {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fj6.M0(2131752245, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(2131752246, null);
                    alertDialog$Builder.j(fj6.M0(2131751964, null), null);
                    showDialog(zeVar);
                    return;
                } else if (!this.d0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    nm.E3(this.Y);
                    return;
                } else {
                    nm.i3(mj1Var, 200L);
                    mk7 w1 = mk7.w1(this.currentAccount);
                    String str = this.b0;
                    mj1 mj1Var2 = new mj1(this, (byte) 2);
                    mj1 mj1Var3 = new mj1(this, (byte) 3);
                    ?? tLMethod = new TLMethod();
                    long j2 = this.m0;
                    tLMethod.channel = w1.j1(j2);
                    tLMethod.username = str;
                    w1.getConnectionsManager().sendRequest(tLMethod, new mf7(w1, j2, str, mj1Var2, this, (zud) tLMethod, mj1Var3), 64);
                }
            } else {
                nbf nbfVar = this.x0;
                if (nbfVar != null) {
                    nbfVar.a(this, Long.valueOf(j));
                }
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new lj5(bundle), true);
            }
        }
    }

    public final void q0(boolean z, boolean z2) {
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
                rj1 rj1Var = this.h;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(rj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.r, property, 1.0f));
            } else {
                if (this.h.getVisibility() != 0) {
                    this.h.setAlpha(0.0f);
                }
                this.h.setVisibility(0);
                AnimatorSet animatorSet3 = this.n;
                rj1 rj1Var2 = this.h;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(rj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.r, property2, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new y7(this, z, (byte) 12));
            this.n.start();
            return;
        }
        rj1 rj1Var3 = this.h;
        if (z) {
            rj1Var3.setAlpha(1.0f);
            this.h.setVisibility(4);
            this.r.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        rj1Var3.setAlpha(1.0f);
        this.h.setVisibility(0);
        this.r.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void r0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131744252, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131744253, null);
        alertDialog$Builder.j(fj6.M0(2131742623, null), null);
        alertDialog$Builder.g(fj6.M0(2131744261, null), new md1(this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            qu5 qu5Var = this.w;
            if (qu5Var != null) {
                qu5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                tj1 tj1Var = this.c;
                if (tj1Var != null) {
                    tj1Var.setText(string);
                } else {
                    this.I = string;
                }
            }
        }
    }

    public final void s0() {
        if (getParentActivity() == null) {
            return;
        }
        kb6 kb6Var = new kb6(2, this.currentAccount, null, getParentActivity(), this);
        kb6Var.p2 = true;
        kb6Var.B2 = new mj1(this, (byte) 1);
        showDialog(kb6Var);
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            qu5 qu5Var = this.w;
            if (qu5Var != null && (str = qu5Var.f) != null) {
                bundle.putString("path", str);
            }
            tj1 tj1Var = this.c;
            if (tj1Var != null) {
                String obj = tj1Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    public final void t0(boolean z) {
        if (!z) {
            nm.r(this.z0);
        }
        jva jvaVar = this.a;
        if (jvaVar != null) {
            jvaVar.b(z);
        }
    }

    public final void u0() {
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
            this.W.setText(fj6.M0(2131752476, null));
            fje fjeVar = this.W;
            int i6 = yle.j7;
            fjeVar.setTag(Integer.valueOf(i6));
            ane.X(this.W.getTextView(), i6, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z = this.h0;
            th6 th6Var = this.k0;
            if (z) {
                th6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                th6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        } else {
            fje fjeVar2 = this.W;
            int i7 = yle.v6;
            fjeVar2.setTag(Integer.valueOf(i7));
            ane.X(this.W.getTextView(), i7, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.M;
            fje fjeVar3 = this.W;
            boolean z3 = this.e0;
            if (z2) {
                if (z3) {
                    i4 = 2131748245;
                } else {
                    i4 = 2131748242;
                }
                fjeVar3.setText(fj6.M0(i4, null));
                bm5 bm5Var = this.Z;
                if (this.e0) {
                    M02 = fj6.M0(2131752334, null);
                } else {
                    M02 = fj6.M0(2131752316, null);
                }
                bm5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131752256;
                } else {
                    i = 2131752191;
                }
                fjeVar3.setText(fj6.M0(i, null));
                bm5 bm5Var2 = this.Z;
                if (this.e0) {
                    M0 = fj6.M0(2131752334, null);
                } else {
                    M0 = fj6.M0(2131752316, null);
                }
                bm5Var2.setText(M0);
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
                M = nm.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            jc6 jc6Var = this.T;
            o2c o2cVar = this.g0;
            if (o2cVar != null) {
                str = o2cVar.link;
            }
            jc6Var.setLink(str);
            lg1 lg1Var = this.Y;
            if (!this.e0 && lg1Var.length() != 0) {
                i5 = 0;
            }
            lg1Var.setVisibility(i5);
        }
        this.U.a(!this.e0);
        this.V.a(this.e0);
        this.x.clearFocus();
        nm.x1(this.x);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void c0() {
    }
}
