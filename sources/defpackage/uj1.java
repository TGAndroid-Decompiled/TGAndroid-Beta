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
public final class uj1 extends e implements uv7, nu5 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public zl5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public pa9 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public fc6 T;
    public va9 U;
    public va9 V;
    public jge W;
    public jge X;
    public kg1 Y;
    public zl5 Z;
    public pta a;
    public int a0;
    public q6a b;
    public String b0;
    public sj1 c;
    public nj1 c0;
    public yka d;
    public boolean d0;
    public od0 e;
    public boolean e0;
    public t91 f;
    public boolean f0;
    public xzb g0;
    public qj1 h;
    public boolean h0;
    public jge i0;
    public final ArrayList j0;
    public ph6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public p3c p0;
    public p3c q0;
    public rj1 r;
    public TLRPC.VideoSize r0;
    public final sd0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final ou5 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public w7f x0;
    public TLRPC.FileLocation y;
    public ze y0;
    public final lj1 z0;

    public uj1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        this.n0 = true;
        this.z0 = new lj1(this, (byte) 4);
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new sd0((wie) null);
            this.w = new ou5(1, true, true);
            ?? tLMethod = new TLMethod();
            tLMethod.username = "1";
            tLMethod.channel = new TLObject();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mj1(this, (byte) 2));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                u0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new mj1(this, (byte) 0));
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
        rj1 rj1Var = this.r;
        if (rj1Var == null) {
            return;
        }
        rj1Var.setProgress(f);
    }

    @Override
    public final void V(boolean z, boolean z2) {
        rj1 rj1Var = this.r;
        if (rj1Var == null) {
            return;
        }
        rj1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.b7));
        hashSet.add(Integer.valueOf(aje.a7));
        hashSet.add(Integer.valueOf(aje.F6));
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
        sj1 sj1Var;
        final uj1 uj1Var = this;
        sj1 sj1Var2 = uj1Var.c;
        if (sj1Var2 != null) {
            sj1Var2.q();
        }
        boolean z2 = true;
        uj1Var.setHasOwnBackground(true);
        uj1Var.simpleActionBar.setBackButtonImage(2131231249);
        uj1Var.simpleActionBar.setActionBarMenuOnItemClick(new s8(uj1Var, (byte) 23));
        mta mtaVar = uj1Var.simpleActionBar;
        int i11 = uj1Var.l0;
        if (i11 == 0) {
            i = 2131751676;
        } else if (uj1Var.x0 == null) {
            i = 2131747819;
        } else {
            i = 2131751277;
        }
        uj1Var.a = mtaVar.D(1, ki6.M0(i, null), null, null);
        t1 t1Var = new t1(context, (byte) 12);
        uj1Var.O = t1Var;
        t1Var.setOrientation(1);
        q6a q6aVar = new q6a(context, uj1Var.O, uj1Var.resourceProvider, false);
        uj1Var.b = q6aVar;
        q6aVar.setFillViewport(true);
        uj1Var.b.setDrawBackground(true);
        uj1Var.b.setOverScrollMode(0);
        uj1Var.b.addView(uj1Var.O, new FrameLayout.LayoutParams(-1, -2));
        if (i11 == 0) {
            uj1Var.simpleActionBar.setTitle(ki6.M0(2131747920, null));
            zz0 zz0Var = new zz0(uj1Var, context, (byte) 1);
            zz0Var.setOnTouchListener(new q8((byte) 24));
            zz0Var.addView(uj1Var.b, nqh.g());
            uj1Var.fragmentView = zz0Var;
            FrameLayout frameLayout = new FrameLayout(context);
            uj1Var.O.addView(frameLayout, nqh.o(-1, -2));
            od0 od0Var = new od0((byte) 2, context, uj1Var);
            uj1Var.e = od0Var;
            od0Var.setRoundRadius(nm.M(32.0f));
            sd0 sd0Var = uj1Var.s;
            sd0Var.j(5L, null, null, null);
            uj1Var.e.setImageDrawable(sd0Var);
            od0 od0Var2 = uj1Var.e;
            boolean z3 = ki6.a0;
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
            frameLayout.addView(od0Var2, nqh.d(64, 64.0f, i12, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            t91 t91Var = new t91(uj1Var, context, paint, (byte) 1);
            uj1Var.f = t91Var;
            t91Var.setContentDescription(ki6.M0(2131752136, null));
            t91 t91Var2 = uj1Var.f;
            boolean z4 = ki6.a0;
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
            frameLayout.addView(t91Var2, nqh.d(64, 64.0f, i13, f3, 12.0f, f4, 12.0f));
            uj1Var.f.setOnClickListener(new oj1(uj1Var, (byte) 1));
            uj1Var.N = new pa9(2131623959, nm.M(60.0f), nm.M(60.0f), false, null);
            qj1 qj1Var = new qj1((byte) 0, context, uj1Var);
            uj1Var.h = qj1Var;
            qj1Var.setScaleType(ImageView.ScaleType.CENTER);
            uj1Var.h.setAnimation(uj1Var.N);
            uj1Var.h.setEnabled(false);
            uj1Var.h.setClickable(false);
            uj1Var.h.setPadding(nm.M(0.0f), 0, 0, nm.M(1.0f));
            qj1 qj1Var2 = uj1Var.h;
            boolean z5 = ki6.a0;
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
            frameLayout.addView(qj1Var2, nqh.d(64, 64.0f, i14, f5, 12.0f, f6, 12.0f));
            rj1 rj1Var = new rj1(uj1Var, context, (byte) 0);
            uj1Var.r = rj1Var;
            rj1Var.setSize(nm.M(30.0f));
            uj1Var.r.setProgressColor(-1);
            uj1Var.r.setNoProgress(false);
            rj1 rj1Var2 = uj1Var.r;
            boolean z6 = ki6.a0;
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
            frameLayout.addView(rj1Var2, nqh.d(64, 64.0f, i15, f7, 12.0f, f8, 12.0f));
            uj1Var.q0(false, false);
            sj1 sj1Var3 = new sj1(context, zz0Var, uj1Var, 0, false, null, (byte) 0);
            uj1Var = uj1Var;
            uj1Var.c = sj1Var3;
            sj1Var3.N = true;
            sj1Var3.setHint(ki6.M0(2131751047, null));
            String str = uj1Var.I;
            if (str != null) {
                uj1Var.c.setText(str);
                uj1Var.I = null;
            }
            uj1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            uj1Var.c.getEditText().setSingleLine(true);
            uj1Var.c.getEditText().setImeOptions(5);
            uj1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(uj1Var) {
                public final uj1 b;

                {
                    this.b = uj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
                    byte b = r2;
                    uj1 uj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i16 != 5 || TextUtils.isEmpty(uj1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            uj1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i16 != 6) {
                                return false;
                            }
                            uj1Var2.p0();
                            return true;
                    }
                }
            });
            uj1Var.c.getEditText().addTextChangedListener(new tj1(uj1Var, (byte) 0));
            sj1 sj1Var4 = uj1Var.c;
            boolean z7 = ki6.a0;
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
            frameLayout.addView(sj1Var4, nqh.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            uj1Var.O.addView(new yka(context, (g59) null), nqh.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            uj1Var.O.addView(frameLayout2, nqh.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            uj1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            cke.D(uj1Var.x, aje.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = uj1Var.x;
            int i16 = aje.A6;
            cke.X(editTextBoldCursor2, i16, null);
            uj1Var.x.setBackgroundDrawable(null);
            uj1Var.x.setPadding(0, 0, 0, nm.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = uj1Var.x;
            if (ki6.a0) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            editTextBoldCursor3.setGravity(i10);
            uj1Var.x.setInputType(180225);
            uj1Var.x.setImeOptions(6);
            uj1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            uj1Var.x.setHint(ki6.M0(2131751382, null));
            cke.v(uj1Var.x, i16, null);
            uj1Var.x.setCursorSize(nm.M(20.0f));
            uj1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(uj1Var.x, nqh.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            uj1Var.x.setOnEditorActionListener(new TextView.OnEditorActionListener(uj1Var) {
                public final uj1 b;

                {
                    this.b = uj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i162, KeyEvent keyEvent) {
                    byte b = r2;
                    uj1 uj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i162 != 5 || TextUtils.isEmpty(uj1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            uj1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i162 != 6) {
                                return false;
                            }
                            uj1Var2.p0();
                            return true;
                    }
                }
            });
            jge jgeVar = new jge(context, uj1Var.resourceProvider);
            uj1Var.X = jgeVar;
            jgeVar.setText(ki6.M0(2131751385, null));
            uj1Var.O.addView(uj1Var.X, nqh.o(-1, -2));
            pta ptaVar = uj1Var.a;
            if (ptaVar != null && i11 == 0 && (sj1Var = uj1Var.c) != null) {
                if (sj1Var.a.length() <= 0) {
                    z2 = false;
                }
                ptaVar.a(z2, false);
            }
        } else if (i11 == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(uj1Var.b, nqh.g());
            uj1Var.fragmentView = frameLayout3;
            gj7 messagesController = uj1Var.getMessagesController();
            long j = uj1Var.m0;
            tub O0 = messagesController.O0(Long.valueOf(j));
            if (O0 != null && (!pe2.T(O0) || pe2.n0(O0))) {
                z = true;
            } else {
                z = false;
            }
            uj1Var.M = z;
            mta mtaVar2 = uj1Var.simpleActionBar;
            if (z) {
                i2 = 2131749042;
            } else {
                i2 = 2131752222;
            }
            mtaVar2.setTitle(ki6.M0(i2, null));
            zl5 zl5Var = new zl5(context, 23);
            uj1Var.K = zl5Var;
            zl5Var.setHeight(46);
            zl5 zl5Var2 = uj1Var.K;
            if (uj1Var.M) {
                i3 = 2131749033;
            } else {
                i3 = 2131752200;
            }
            zl5Var2.setText(ki6.M0(i3, null));
            uj1Var.O.addView(uj1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            uj1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            uj1Var.O.addView(uj1Var.J, nqh.o(-1, -2));
            uj1Var.U = new va9(context, false);
            Boolean bool = uj1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                uj1Var.e0 = true;
            }
            boolean z8 = uj1Var.M;
            va9 va9Var = uj1Var.U;
            if (z8) {
                va9Var.b(ki6.M0(2131748277, null), ki6.M0(2131748276, null), false, !uj1Var.e0);
            } else {
                va9Var.b(ki6.M0(2131752247, null), ki6.M0(2131752244, null), false, !uj1Var.e0);
            }
            uj1Var.U.setOnClickListener(new oj1(uj1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                uj1Var.J.addView(uj1Var.U, nqh.o(-1, -2));
            }
            uj1Var.V = new va9(context, false);
            if (bool != null && bool.booleanValue()) {
                uj1Var.e0 = false;
            }
            boolean z9 = uj1Var.M;
            va9 va9Var2 = uj1Var.V;
            if (z9) {
                va9Var2.b(ki6.M0(2131748280, null), ki6.M0(2131748279, null), false, uj1Var.e0);
            } else {
                va9Var2.b(ki6.M0(2131752258, null), ki6.M0(2131752257, null), false, uj1Var.e0);
            }
            uj1Var.V.setOnClickListener(new oj1(uj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                uj1Var.J.addView(uj1Var.V, nqh.o(-1, -2));
            }
            yka ykaVar = new yka(context, (g59) null);
            uj1Var.d = ykaVar;
            uj1Var.O.addView(ykaVar, nqh.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            uj1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            uj1Var.O.addView(uj1Var.Q, nqh.o(-1, -2));
            zl5 zl5Var3 = new zl5(context, 23);
            uj1Var.Z = zl5Var3;
            uj1Var.Q.addView(zl5Var3);
            LinearLayout linearLayout3 = new LinearLayout(context);
            uj1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            uj1Var.Q.addView(uj1Var.R, nqh.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            uj1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(gj7.w1(uj1Var.currentAccount).S2 + "/");
            uj1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = uj1Var.L;
            int i17 = aje.B6;
            cke.D(editTextBoldCursor5, i17, null);
            EditTextBoldCursor editTextBoldCursor6 = uj1Var.L;
            int i18 = aje.A6;
            cke.X(editTextBoldCursor6, i18, null);
            uj1Var.L.setMaxLines(1);
            uj1Var.L.setLines(1);
            uj1Var.L.setEnabled(false);
            uj1Var.L.setBackgroundDrawable(null);
            uj1Var.L.setPadding(0, 0, 0, 0);
            uj1Var.L.setSingleLine(true);
            uj1Var.L.setInputType(163840);
            uj1Var.L.setImeOptions(6);
            uj1Var.R.addView(uj1Var.L, nqh.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            uj1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            cke.D(uj1Var.x, i17, null);
            cke.X(uj1Var.x, i18, null);
            uj1Var.x.setMaxLines(1);
            uj1Var.x.setLines(1);
            uj1Var.x.setBackgroundDrawable(null);
            uj1Var.x.setPadding(0, 0, 0, 0);
            uj1Var.x.setSingleLine(true);
            uj1Var.x.setInputType(163872);
            uj1Var.x.setImeOptions(6);
            uj1Var.x.setHint(ki6.M0(2131752190, null));
            cke.v(uj1Var.x, i18, null);
            uj1Var.x.setCursorSize(nm.M(20.0f));
            uj1Var.x.setCursorWidth(1.5f);
            uj1Var.R.addView(uj1Var.x, nqh.o(-1, 36));
            uj1Var.x.addTextChangedListener(new tj1(uj1Var, (byte) 1));
            LinearLayout linearLayout4 = new LinearLayout(context);
            uj1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            uj1Var.Q.addView(uj1Var.S, nqh.o(-1, -2));
            fc6 fc6Var = new fc6(context, uj1Var, null, true, pe2.T(uj1Var.getMessagesController().O0(Long.valueOf(j))));
            uj1Var.T = fc6Var;
            fc6Var.b(true);
            uj1Var.T.e(0, null, false);
            uj1Var.S.addView(uj1Var.T);
            kg1 kg1Var = new kg1((byte) 1, context, uj1Var);
            uj1Var.Y = kg1Var;
            cke.G(kg1Var, aje.D6, null);
            cke.C(uj1Var.Y, aje.E6, null);
            uj1Var.Y.setTextSize(1, 15.0f);
            kg1 kg1Var2 = uj1Var.Y;
            if (ki6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            kg1Var2.setGravity(i4);
            uj1Var.Y.setVisibility(8);
            uj1Var.Y.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
            LinearLayout linearLayout5 = uj1Var.Q;
            kg1 kg1Var3 = uj1Var.Y;
            if (ki6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            linearLayout5.addView(kg1Var3, nqh.t(-2, -2, i5, 20, 3, 20, 7));
            jge jgeVar2 = new jge(context, uj1Var.resourceProvider);
            uj1Var.W = jgeVar2;
            uj1Var.O.addView(jgeVar2, nqh.o(-1, -2));
            ph6 ph6Var = new ph6(context);
            uj1Var.k0 = ph6Var;
            uj1Var.O.addView(ph6Var, nqh.o(-1, -2));
            LinearLayout linearLayout6 = new LinearLayout(context);
            uj1Var.P = linearLayout6;
            linearLayout6.setOrientation(1);
            uj1Var.O.addView(uj1Var.P, nqh.o(-1, -2));
            jge jgeVar3 = new jge(context, uj1Var.resourceProvider);
            uj1Var.i0 = jgeVar3;
            uj1Var.O.addView(jgeVar3, nqh.o(-1, -2));
            uj1Var.u0();
        }
        return uj1Var.fragmentView;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.U) {
            ze zeVar = this.y0;
            if (zeVar != null) {
                try {
                    zeVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
            t0(false);
            this.v0 = false;
        } else if (i == yv7.T) {
            ze zeVar2 = this.y0;
            if (zeVar2 != null) {
                try {
                    zeVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    tg4.g(e2, true);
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
                gj7.w1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            uj1 uj1Var = new uj1(bundle);
            uj1Var.x0 = this.x0;
            presentFragment(uj1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        ou5 ou5Var = this.w;
        if (ou5Var != null && ou5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        ou5 ou5Var = this.w;
        if ((ou5Var == null || dialog != ou5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final q6a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sj1 sj1Var = this.c;
        int i = aje.e6;
        arrayList.add(new eke(sj1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        sj1 sj1Var2 = this.c;
        int i2 = aje.f6;
        arrayList.add(new eke(sj1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = aje.c6;
        arrayList.add(new eke(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.k0, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.V, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i3));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int v0 = aje.v0(null, aje.I7, false);
        int v02 = aje.v0(null, aje.J7, false);
        int v03 = aje.v0(null, aje.K7, false);
        int v04 = aje.v0(null, aje.L7, false);
        int v05 = aje.v0(null, aje.M7, false);
        int v06 = aje.v0(null, aje.N7, false);
        int v07 = aje.v0(null, aje.O7, false) + ((v06 + ((v05 + ((v04 + ((v03 + ((v02 + ((v0 + (aje.v0(null, aje.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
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
        nj1 nj1Var = this.c0;
        if (nj1Var != null) {
            nm.r(nj1Var);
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
                        this.Y.setText(ki6.M0(2131748544, null));
                        kg1 kg1Var = this.Y;
                        int i2 = aje.j7;
                        kg1Var.setTag(Integer.valueOf(i2));
                        cke.X(this.Y, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.Y.setText(ki6.M0(2131748548, null));
                        kg1 kg1Var2 = this.Y;
                        int i3 = aje.j7;
                        kg1Var2.setTag(Integer.valueOf(i3));
                        cke.X(this.Y, i3, null);
                        return;
                    }
                }
            } else {
                this.Y.setText(ki6.M0(2131748548, null));
                kg1 kg1Var3 = this.Y;
                int i4 = aje.j7;
                kg1Var3.setTag(Integer.valueOf(i4));
                cke.X(this.Y, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            kg1 kg1Var4 = this.Y;
            if (length > 32) {
                kg1Var4.setText(ki6.M0(2131748547, null));
                kg1 kg1Var5 = this.Y;
                int i5 = aje.j7;
                kg1Var5.setTag(Integer.valueOf(i5));
                cke.X(this.Y, i5, null);
                return;
            }
            kg1Var4.setText(ki6.M0(2131748561, null));
            kg1 kg1Var6 = this.Y;
            int i6 = aje.z6;
            kg1Var6.setTag(Integer.valueOf(i6));
            cke.X(this.Y, i6, null);
            this.b0 = str;
            nj1 nj1Var2 = new nj1(this, str, (byte) 0);
            this.c0 = nj1Var2;
            nm.i3(nj1Var2, 300L);
            return;
        }
        this.Y.setText(ki6.M0(2131748546, null));
        kg1 kg1Var7 = this.Y;
        int i7 = aje.j7;
        kg1Var7.setTag(Integer.valueOf(i7));
        cke.X(this.Y, i7, null);
    }

    public final void l0(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.username = str;
        tLMethod.channel = gj7.w1(this.currentAccount).j1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new dp0(this, str, (Object) tLMethod, (byte) 14), 2);
    }

    public final void m0(tub tubVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.channel = gj7.k1(tubVar);
        tLMethod.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mj1(this, (byte) 1), 64);
    }

    public final void n0(View view) {
        tub currentChannel = ((lb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131689472, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            zeVar.X = nm.X2(ki6.a0("RevokeLinkAlert", null, 2131745583, gj7.w1(i).S2 + "/" + pe2.K(currentChannel, false), currentChannel.title));
        } else {
            zeVar.X = nm.X2(ki6.a0("RevokeLinkAlertChannel", null, 2131745582, gj7.w1(i).S2 + "/" + pe2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131745585, null), new y11(this, currentChannel, (byte) 10));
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
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        sj1 sj1Var = this.c;
        if (sj1Var != null && sj1Var.e) {
            if (z) {
                sj1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.T);
        yv7.f(this.currentAccount).b(this, yv7.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            gj7 messagesController = getMessagesController();
            long j = this.m0;
            vub P0 = messagesController.P0(j);
            if (P0 != null) {
                this.g0 = P0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = getMessagesController().n1(-j);
                tLMethod.admin_id = getMessagesController().u1(getUserConfig().f());
                tLMethod.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new mj1(this, (byte) 3));
            }
        }
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.a = this;
            ou5Var.b = this;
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
        yv7.f(this.currentAccount).n(this, yv7.T);
        yv7.f(this.currentAccount).n(this, yv7.U);
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.c();
        }
        nm.C2(getParentActivity(), this.classGuid);
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.u();
        }
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        sj1 sj1Var = this.c;
        if (sj1Var != null) {
            sj1Var.v();
        }
        nm.a3(getParentActivity(), this.classGuid);
        ou5 ou5Var = this.w;
        if (ou5Var != null) {
            ou5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            j0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            ph6 ph6Var = this.k0;
            if (ph6Var != null && ph6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(aje.v0(null, aje.b6, false));
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.l0 != 1) {
            this.c.requestFocus();
            sj1 sj1Var = this.c;
            tx3 tx3Var = sj1Var.a;
            tx3Var.requestFocus();
            yx3 yx3Var = sj1Var.T;
            if (yx3Var != null) {
                ((v22) ((pp6) yx3Var).b).v(tx3Var);
            } else {
                nm.J3(tx3Var);
            }
        }
    }

    @Override
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new kj1(this, p3cVar, p3cVar2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    public final void p0() {
        lj1 lj1Var = this.z0;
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
                    nm.i3(lj1Var, 200L);
                    if (this.w.g()) {
                        this.u0 = true;
                    } else {
                        this.w0 = Integer.valueOf(gj7.w1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    }
                }
            }
        } else if (i == 1) {
            boolean z = this.e0;
            long j = this.m0;
            if (!z) {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ki6.M0(2131752245, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131752246, null);
                    alertDialog$Builder.j(ki6.M0(2131751964, null), null);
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
                    nm.i3(lj1Var, 200L);
                    gj7 w1 = gj7.w1(this.currentAccount);
                    String str = this.b0;
                    lj1 lj1Var2 = new lj1(this, (byte) 2);
                    lj1 lj1Var3 = new lj1(this, (byte) 3);
                    ?? tLMethod = new TLMethod();
                    long j2 = this.m0;
                    tLMethod.channel = w1.j1(j2);
                    tLMethod.username = str;
                    w1.getConnectionsManager().sendRequest(tLMethod, new fe7(w1, j2, str, lj1Var2, this, (esd) tLMethod, lj1Var3), 64);
                }
            } else {
                w7f w7fVar = this.x0;
                if (w7fVar != null) {
                    w7fVar.a(this, Long.valueOf(j));
                }
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new jj5(bundle), true);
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
                qj1 qj1Var = this.h;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(qj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.r, property, 1.0f));
            } else {
                if (this.h.getVisibility() != 0) {
                    this.h.setAlpha(0.0f);
                }
                this.h.setVisibility(0);
                AnimatorSet animatorSet3 = this.n;
                qj1 qj1Var2 = this.h;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(qj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.r, property2, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new y7(this, z, (byte) 12));
            this.n.start();
            return;
        }
        qj1 qj1Var3 = this.h;
        if (z) {
            qj1Var3.setAlpha(1.0f);
            this.h.setVisibility(4);
            this.r.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        qj1Var3.setAlpha(1.0f);
        this.h.setVisibility(0);
        this.r.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void r0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131744285, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131744286, null);
        alertDialog$Builder.j(ki6.M0(2131742658, null), null);
        alertDialog$Builder.g(ki6.M0(2131744294, null), new ld1(this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            ou5 ou5Var = this.w;
            if (ou5Var != null) {
                ou5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                sj1 sj1Var = this.c;
                if (sj1Var != null) {
                    sj1Var.setText(string);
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
        gb6 gb6Var = new gb6(2, this.currentAccount, null, getParentActivity(), this);
        gb6Var.p2 = true;
        gb6Var.B2 = new lj1(this, (byte) 1);
        showDialog(gb6Var);
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            ou5 ou5Var = this.w;
            if (ou5Var != null && (str = ou5Var.f) != null) {
                bundle.putString("path", str);
            }
            sj1 sj1Var = this.c;
            if (sj1Var != null) {
                String obj = sj1Var.getText().toString();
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
        pta ptaVar = this.a;
        if (ptaVar != null) {
            ptaVar.b(z);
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
            this.W.setText(ki6.M0(2131752476, null));
            jge jgeVar = this.W;
            int i6 = aje.j7;
            jgeVar.setTag(Integer.valueOf(i6));
            cke.X(this.W.getTextView(), i6, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z = this.h0;
            ph6 ph6Var = this.k0;
            if (z) {
                ph6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                ph6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        } else {
            jge jgeVar2 = this.W;
            int i7 = aje.v6;
            jgeVar2.setTag(Integer.valueOf(i7));
            cke.X(this.W.getTextView(), i7, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.M;
            jge jgeVar3 = this.W;
            boolean z3 = this.e0;
            if (z2) {
                if (z3) {
                    i4 = 2131748278;
                } else {
                    i4 = 2131748275;
                }
                jgeVar3.setText(ki6.M0(i4, null));
                zl5 zl5Var = this.Z;
                if (this.e0) {
                    M02 = ki6.M0(2131752334, null);
                } else {
                    M02 = ki6.M0(2131752316, null);
                }
                zl5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131752256;
                } else {
                    i = 2131752191;
                }
                jgeVar3.setText(ki6.M0(i, null));
                zl5 zl5Var2 = this.Z;
                if (this.e0) {
                    M0 = ki6.M0(2131752334, null);
                } else {
                    M0 = ki6.M0(2131752316, null);
                }
                zl5Var2.setText(M0);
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
            fc6 fc6Var = this.T;
            xzb xzbVar = this.g0;
            if (xzbVar != null) {
                str = xzbVar.link;
            }
            fc6Var.setLink(str);
            kg1 kg1Var = this.Y;
            if (!this.e0 && kg1Var.length() != 0) {
                i5 = 0;
            }
            kg1Var.setVisibility(i5);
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
