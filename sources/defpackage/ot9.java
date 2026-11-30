package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class ot9 extends Dialog implements ap7, VoIPService.StateListener {
    public static ot9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final vna F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final ah2 H;
    public boolean H0;
    public final ah2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final foa K;
    public jt9 K0;
    public final ly2 L;
    public final vs9 L0;
    public final doa M;
    public final vs9 M0;
    public final a8 N;
    public final vs9 N0;
    public final a8 O;
    public final vs9 O0;
    public final a8 P;
    public final dt9 P0;
    public final a8 Q;
    public lr5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final vs9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final dd2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final g63 e;
    public int e0;
    public final nt9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public hsa l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final vs9 q0;
    public final sz4 r;
    public Surface r0;
    public final lt9 s;
    public boolean s0;
    public float t0;
    public boolean u0;
    public boolean v0;
    public final RadialProgressView w;
    public boolean w0;
    public final TextView x;
    public float x0;
    public final View y;
    public ValueAnimator y0;
    public int z0;

    public ot9(LaunchActivity launchActivity, k5 k5Var, dd2 dd2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        boolean z;
        float f;
        g63 g63Var = new g63();
        this.e = g63Var;
        sz4 sz4Var = new sz4();
        this.r = sz4Var;
        this.L = new ly2(this);
        this.R = lr5.e;
        this.Z = new vs9(this, (byte) 6);
        this.h0 = gl.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new vs9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new vs9(this, (byte) 1);
        this.M0 = new vs9(this, (byte) 2);
        this.N0 = new vs9(this, (byte) 3);
        this.O0 = new vs9(this, (byte) 4);
        this.P0 = new dt9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = dd2Var;
        this.d = chat;
        ArrayList arrayList = dd2Var.f;
        if (!arrayList.isEmpty() && ((ed2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((ed2) arrayList.get(0)).c;
        }
        nt9 nt9Var = new nt9(this, launchActivity);
        this.f = nt9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new et9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ot9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                ot9 ot9Var = this.b;
                switch (b) {
                    case 0:
                        vs9 vs9Var = ot9Var.Z;
                        if (ot9Var.g()) {
                            if (ot9Var.a0) {
                                ot9Var.a0 = false;
                                gl.r(vs9Var);
                                ot9Var.l(!ot9Var.W, true);
                                return;
                            }
                            ot9Var.a0 = true;
                            gl.e3(vs9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ot9Var.T) {
                            ot9Var.k(!ot9Var.n0, true);
                            return;
                        } else {
                            ot9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ot9Var.j();
                        ot9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ot9Var.a;
                        ot9Var.j();
                        if (ot9Var.v0) {
                            if (ot9Var.g()) {
                                ot9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (gl.P1()) {
                                ot9Var.m(true, true);
                                return;
                            } else {
                                if (ot9Var.S == ot9Var.h()) {
                                    ot9Var.m(true, true);
                                }
                                if (ot9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ot9Var.j();
                        ha5.m1(ot9Var.getContext(), new vs9(ot9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new ft9(this));
        frameLayout.addView(textureView, que.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(gl.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, que.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(en2.o(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, que.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        nt9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{en2.o(-16777216, 204), en2.o(-16777216, 102), 0}));
        nt9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.o(-16777216, 204), en2.o(-16777216, 102), 0}));
        nt9Var.addView(view2);
        vna vnaVar = new vna(launchActivity, g63Var);
        this.F = vnaVar;
        vnaVar.setOccupyStatusBar(false);
        vnaVar.setForceSkipTouches(true);
        vnaVar.setTitleColor(-1);
        vnaVar.setSubtitleColor(en2.o(-1, 179));
        vnaVar.s0 = true;
        vnaVar.m0 = -1;
        vnaVar.updateColors();
        int o = en2.o(-1, 42);
        vnaVar.t0 = true;
        vnaVar.o0 = o;
        vnaVar.updateColors();
        vnaVar.setBackButtonImage(2131231246);
        l05 l05Var = new l05();
        l05Var.a(-14933463);
        l05 l05Var2 = l05Var;
        if (Build.VERSION.SDK_INT >= 31) {
            lt9 lt9Var = new lt9(new ud9(nt9Var, (byte) 12));
            this.s = lt9Var;
            l05Var2 = lt9Var;
        }
        ?? ll0Var = new ll0(l05Var2, l05Var2, l05Var2);
        sz4Var.i(nt9Var);
        ll0Var.j = sz4Var;
        ll0Var.k = true;
        er erVar = new er(this, (byte) 6);
        ol0 ol0Var = new ol0(g63Var);
        ol0Var.e = new ud9(erVar, (byte) 13);
        ol0Var.f(0, 0);
        ol0Var.e(0, 0);
        ol0Var.d(0, 0);
        vnaVar.S = ll0Var;
        vnaVar.T = ol0Var;
        vnaVar.s();
        foa foaVar = new foa(launchActivity);
        this.K = foaVar;
        foaVar.setOnShownChanged(new bm0((byte) 25));
        vnaVar.setMenuOverlayProvider(new yf0(this, (byte) 5));
        coa v = vnaVar.v();
        v.a(1, 2131232437).setContentDescription(sc6.M0(2131754803, null));
        boolean W = fd2.W(chat);
        doa a = v.a(2, 2131231250);
        this.M = a;
        a.setContentDescription(sc6.M0(2131754834, null));
        this.N = a.e(9, 2131232211, sc6.M0(2131742981, null));
        if (W) {
            i = 2131743129;
        } else {
            i = 2131743028;
        }
        this.O = a.e(10, 2131232124, sc6.M0(i, null));
        this.P = a.e(11, 2131232439, sc6.M0(2131742992, null));
        if (W) {
            i2 = 2131743125;
        } else {
            i2 = 2131743024;
        }
        a8 e = a.e(12, 2131232095, sc6.M0(i2, null));
        this.Q = e;
        int v0 = pqb.v0(pqb.q7, g63Var);
        e.d(v0, v0);
        vnaVar.setActionBarMenuOnItemClick(new ht9(this));
        nt9Var.addView(vnaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        er erVar2 = new er(this, (byte) 6);
        ol0 ol0Var2 = new ol0(g63Var);
        ol0Var2.e = new ud9(erVar2, (byte) 13);
        ol0Var2.f(0, 0);
        ol0Var2.e(0, 0);
        ol0Var2.d(0, 0);
        ah2 ah2Var = new ah2(launchActivity, 2131232443, ll0Var, ol0Var2, sc6.M0(2131743081, null));
        this.H = ah2Var;
        ah2Var.setOnClickListener(new View.OnClickListener(this) {
            public final ot9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                ot9 ot9Var = this.b;
                switch (b) {
                    case 0:
                        vs9 vs9Var = ot9Var.Z;
                        if (ot9Var.g()) {
                            if (ot9Var.a0) {
                                ot9Var.a0 = false;
                                gl.r(vs9Var);
                                ot9Var.l(!ot9Var.W, true);
                                return;
                            }
                            ot9Var.a0 = true;
                            gl.e3(vs9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ot9Var.T) {
                            ot9Var.k(!ot9Var.n0, true);
                            return;
                        } else {
                            ot9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ot9Var.j();
                        ot9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ot9Var.a;
                        ot9Var.j();
                        if (ot9Var.v0) {
                            if (ot9Var.g()) {
                                ot9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (gl.P1()) {
                                ot9Var.m(true, true);
                                return;
                            } else {
                                if (ot9Var.S == ot9Var.h()) {
                                    ot9Var.m(true, true);
                                }
                                if (ot9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ot9Var.j();
                        ha5.m1(ot9Var.getContext(), new vs9(ot9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        er erVar3 = new er(this, (byte) 6);
        ol0 ol0Var3 = new ol0(g63Var);
        ol0Var3.e = new ud9(erVar3, (byte) 13);
        ol0Var3.f(0, 0);
        ol0Var3.e(0, 0);
        ol0Var3.d(0, 0);
        ah2 ah2Var2 = new ah2(launchActivity, 2131232826, ll0Var, ol0Var3, sc6.M0(2131743022, null));
        this.I = ah2Var2;
        ah2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ot9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                ot9 ot9Var = this.b;
                switch (b) {
                    case 0:
                        vs9 vs9Var = ot9Var.Z;
                        if (ot9Var.g()) {
                            if (ot9Var.a0) {
                                ot9Var.a0 = false;
                                gl.r(vs9Var);
                                ot9Var.l(!ot9Var.W, true);
                                return;
                            }
                            ot9Var.a0 = true;
                            gl.e3(vs9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ot9Var.T) {
                            ot9Var.k(!ot9Var.n0, true);
                            return;
                        } else {
                            ot9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ot9Var.j();
                        ot9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ot9Var.a;
                        ot9Var.j();
                        if (ot9Var.v0) {
                            if (ot9Var.g()) {
                                ot9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (gl.P1()) {
                                ot9Var.m(true, true);
                                return;
                            } else {
                                if (ot9Var.S == ot9Var.h()) {
                                    ot9Var.m(true, true);
                                }
                                if (ot9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ot9Var.j();
                        ha5.m1(ot9Var.getContext(), new vs9(ot9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        ys9 ys9Var = new ys9(en2.o(en2.k(pqb.w0(null, pqb.uh, false), -14933463), 191));
        ol0 ol0Var4 = new ol0(g63Var);
        ol0Var4.e = new ud9(ys9Var, (byte) 13);
        ol0Var4.f(0, 0);
        ol0Var4.e(0, 0);
        ol0Var4.d(0, 0);
        ah2 ah2Var3 = new ah2(launchActivity, 2131232442, ll0Var, ol0Var4, sc6.M0(2131743008, null));
        ah2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final ot9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                ot9 ot9Var = this.b;
                switch (b) {
                    case 0:
                        vs9 vs9Var = ot9Var.Z;
                        if (ot9Var.g()) {
                            if (ot9Var.a0) {
                                ot9Var.a0 = false;
                                gl.r(vs9Var);
                                ot9Var.l(!ot9Var.W, true);
                                return;
                            }
                            ot9Var.a0 = true;
                            gl.e3(vs9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ot9Var.T) {
                            ot9Var.k(!ot9Var.n0, true);
                            return;
                        } else {
                            ot9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ot9Var.j();
                        ot9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ot9Var.a;
                        ot9Var.j();
                        if (ot9Var.v0) {
                            if (ot9Var.g()) {
                                ot9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (gl.P1()) {
                                ot9Var.m(true, true);
                                return;
                            } else {
                                if (ot9Var.S == ot9Var.h()) {
                                    ot9Var.m(true, true);
                                }
                                if (ot9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ot9Var.j();
                        ha5.m1(ot9Var.getContext(), new vs9(ot9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(ah2Var, que.o(104, 92));
        linearLayout.addView(ah2Var2, que.o(104, 92));
        linearLayout.addView(ah2Var3, que.o(104, 92));
        nt9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        nt9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        nt9Var.addView(foaVar, new FrameLayout.LayoutParams(-1, -1));
        bt9 bt9Var = new bt9(this);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(nt9Var, bt9Var);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.getCallState() == 3) {
            z = true;
        } else {
            z = false;
        }
        this.v0 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.x0 = f;
        s();
    }

    public static int b(int i, Bitmap bitmap) {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = i; i5 < i + 2; i5++) {
            for (int i6 = 0; i6 < 4; i6++) {
                int pixel = bitmap.getPixel(i6, i5);
                i2 += Color.red(pixel);
                i3 += Color.green(pixel);
                i4 += Color.blue(pixel);
            }
        }
        return Color.rgb(i2 / 8, i3 / 8, i4 / 8);
    }

    public static void o(hd hdVar) {
        hdVar.j(pqb.w0(null, pqb.lh, false));
        hdVar.show();
        hdVar.o(pqb.w0(null, pqb.eh, false));
    }

    public final void a(float f) {
        int i;
        int i2;
        this.o0 = f;
        int i3 = 0;
        if (f <= 0.0f) {
            i = 4;
        } else {
            i = 0;
        }
        vna vnaVar = this.F;
        vnaVar.setAlpha(f);
        vnaVar.setVisibility(i);
        LinearLayout linearLayout = this.G;
        linearLayout.setAlpha(f);
        linearLayout.setVisibility(i);
        float f2 = f * this.U;
        View view = this.y;
        view.setAlpha(f2);
        View view2 = this.E;
        view2.setAlpha(f2);
        int i4 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i4 <= 0) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        view.setVisibility(i2);
        if (i4 <= 0) {
            i3 = 4;
        }
        view2.setVisibility(i3);
    }

    public final AlertDialog$Builder c() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.e, getContext());
        alertDialog$Builder.a.J = pqb.gh;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(pqb.T(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = pqb.eh;
        editTextBoldCursor.setTextColor(pqb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(pqb.w0(null, pqb.fh, false));
        editTextBoldCursor.setCursorColor(pqb.w0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, que.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = ep7.w2;
        dd2 dd2Var = this.c;
        if (i == i5) {
            if (dd2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (dd2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == ep7.T) {
            if (((TLRPC.ChatFull) objArr[0]).id == dd2Var.c) {
                s();
            }
        } else if (i == ep7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = fd2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131743096;
                    } else {
                        i4 = 2131742963;
                    }
                    M0 = sc6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = b00.k(new StringBuilder(sc6.M0(2131751062, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131743122;
                    } else {
                        i3 = 2131743014;
                    }
                    M0 = sc6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                hd hdVar = c.a;
                hdVar.S = sc6.M0(2131742950, null);
                hdVar.U = M0;
                c.j(sc6.M0(2131747550, null), null);
                c.i(new zs9(this, (byte) 1));
                try {
                    o(hdVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == ep7.D2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        gl.r(this.q0);
        this.a0 = false;
        gl.r(this.Z);
        gl.r(this.M0);
        gl.r(this.N0);
        gl.r(this.O0);
        jt9 jt9Var = this.K0;
        if (jt9Var != null) {
            jt9Var.dismiss();
        }
        vs9 vs9Var = new vs9(this, (byte) 0);
        nt9 nt9Var = this.f;
        ot9 ot9Var = nt9Var.P;
        ot9Var.H0 = true;
        ot9Var.u();
        if (!ot9Var.T && nt9Var.getHeight() != 0) {
            nt9Var.a(nt9Var.getHeight() - ot9Var.e0, 250L, vs9Var);
        } else {
            nt9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(vs9Var).start();
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        gl.r(this.q0);
        this.a0 = false;
        gl.r(this.Z);
        gl.r(this.M0);
        gl.r(this.N0);
        gl.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        ep7.f(i).n(this, ep7.w2);
        ep7.f(i2).n(this, ep7.M0);
        ep7.f(i2).n(this, ep7.T);
        ep7.e().n(this, ep7.D2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        vs9 vs9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(vs9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        ha5.t5 = false;
        ep7.e().k(ep7.F2, new Object[0]);
        pb5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        String o;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        ce7 s1 = ce7.s1(i);
        String K = fd2.K(this.d, false);
        if (fd2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                o = null;
            } else {
                o = uv6.o(s1.N2, "/", K, new StringBuilder());
            }
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            dd2 dd2Var = this.c;
            exportgroupcallinvite.call = dd2Var.h(dd2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new zm7(this, o, (byte) 18));
        } else if (!TextUtils.isEmpty(K)) {
            i(uv6.o(s1.N2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull N0 = s1.N0(this.d.id);
            if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(N0.exported_invite.link, true);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = ce7.l1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new zm7(this, N0, (byte) 19));
        }
    }

    public final boolean g() {
        if (this.T) {
            if (gl.P1() || this.S == h()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean h() {
        float f = this.t0;
        if (f <= 0.0f) {
            f = 1.7777778f;
        }
        if (f >= 1.0f) {
            return true;
        }
        return false;
    }

    public final void i(String str, boolean z) {
        String str2;
        int i;
        if (!this.J0 && !TextUtils.isEmpty(str) && this.K0 == null) {
            if (z) {
                if (fd2.W(this.d)) {
                    i = 2131743124;
                } else {
                    i = 2131743016;
                }
                str2 = sc6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            jt9 jt9Var = new jt9(this, getContext(), str2, str);
            this.K0 = jt9Var;
            jt9Var.n2 = new gh9(this, (byte) 4);
            jt9Var.setOnDismissListener(new zs9(this, (byte) 0));
            this.K0.show();
        }
    }

    public final void j() {
        vs9 vs9Var = this.q0;
        gl.r(vs9Var);
        if (this.T && this.n0 && !this.J0) {
            gl.e3(vs9Var, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ot9.k(boolean, boolean):void");
    }

    public final void l(boolean z, boolean z2) {
        float f;
        this.W = z;
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Y = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2) {
            float f2 = this.X;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.Y = ofFloat;
                ofFloat.setDuration(250L);
                this.Y.setInterpolator(t43.f);
                this.Y.addUpdateListener(new xs9(this, (byte) 2));
                this.Y.addListener(new it9(this, (byte) 0));
                this.Y.start();
                return;
            }
        }
        if (this.X != f) {
            this.X = f;
            this.f.requestLayout();
        }
    }

    public final void m(boolean z, boolean z2) {
        float f;
        if (this.T == z) {
            return;
        }
        this.T = z;
        this.a0 = false;
        gl.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        nt9 nt9Var = this.f;
        nt9Var.i();
        this.K.a(false);
        ValueAnimator valueAnimator = this.V;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.V = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2 && nt9Var.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(t43.f);
            this.V.addUpdateListener(new xs9(this, (byte) 0));
            this.V.addListener(new it9(this, (byte) 1));
            this.V.start();
        } else {
            n(f);
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.U = f;
        this.F.M();
        jl0 jl0Var = (jl0) this.H.c;
        jl0Var.updateColors();
        jl0Var.invalidateSelf();
        jl0 jl0Var2 = (jl0) this.I.c;
        jl0Var2.updateColors();
        jl0Var2.invalidateSelf();
        u();
        a(this.o0);
        nt9 nt9Var = this.f;
        nt9Var.requestLayout();
        nt9Var.invalidate();
    }

    @Override
    public final void onBackPressed() {
        foa foaVar = this.K;
        if (foaVar.I) {
            foaVar.a(true);
        } else if (this.T) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        b6f j5dVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        nt9 nt9Var = this.f;
        setContentView(nt9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = g11.a;
        attributes.flags = i | (-2147278464);
        gl.g2();
        gl.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        nt9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        y5f.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.m0 = z2;
        gh9 gh9Var = new gh9(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            j5dVar = new l5d(window, gh9Var);
        } else if (i3 >= 30) {
            j5dVar = new l5d(window, gh9Var);
        } else if (i3 >= 26) {
            j5dVar = new j5d(window, gh9Var);
        } else {
            j5dVar = new j5d(window, gh9Var);
        }
        j5dVar.b();
        j5dVar.d();
        t();
    }

    @Override
    public final void onStateChanged(int i) {
        if (i == 11) {
            dismiss();
        } else {
            p();
        }
    }

    public final void p() {
        boolean z;
        float f;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (!this.u0 && (sharedInstance == null || sharedInstance.getCallState() != 3)) {
            z = false;
        } else {
            z = true;
        }
        if (this.v0 != z) {
            this.v0 = z;
            ValueAnimator valueAnimator = this.y0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = this.x0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.y0 = ofFloat;
            ofFloat.setDuration(300L);
            this.y0.addUpdateListener(new xs9(this, (byte) 3));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        dd2 dd2Var = this.c;
        boolean z = dd2Var.w;
        a8 a8Var = this.P;
        if (z) {
            a8Var.setSubtext(gl.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - dd2Var.b.record_start_date, false, false));
            gl.e3(this.O0, 1000L);
            return;
        }
        a8Var.setSubtext(null);
    }

    public final void r() {
        int i;
        int i2;
        float f;
        boolean g = g();
        if (g) {
            i = 2131232828;
        } else {
            i = 2131232826;
        }
        if (!this.v0) {
            i2 = 2131743036;
        } else if (g) {
            i2 = 2131743004;
        } else {
            i2 = 2131743022;
        }
        String M0 = sc6.M0(i2, null);
        ah2 ah2Var = this.I;
        ((ImageView) ah2Var.b).setImageResource(i);
        ((TextView) ah2Var.d).setText(M0);
        ah2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) ah2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        ah2Var.setAlpha(f);
    }

    public final void s() {
        String str;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        ce7 s1 = ce7.s1(this.b.a);
        dd2 dd2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(dd2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (!TextUtils.isEmpty(dd2Var.b.title)) {
            str = dd2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        vna vnaVar = this.F;
        if (!TextUtils.equals(vnaVar.getTitle(), str)) {
            vnaVar.setTitle(str);
        }
        if (vnaVar.getTitleTextView() != null && (vnaVar.getTitleTextView().getRightDrawable() == null || this.w0 != dd2Var.w)) {
            this.w0 = dd2Var.w;
            vnaVar.getTitleTextView().i(null);
            vnaVar.getTitleTextView().i(this.L);
        }
        boolean z2 = false;
        vnaVar.setSubtitle(sc6.G(dd2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = fd2.w(14, this.d);
        if (!fd2.t0(this.d) && !fd2.y(3, this.d)) {
            z = false;
        } else {
            z = true;
        }
        int i6 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.N.setVisibility(i);
        if (w) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.O.setVisibility(i2);
        if (w) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a8 a8Var = this.P;
        a8Var.setVisibility(i3);
        if (w) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        this.Q.setVisibility(i4);
        if (w || z) {
            i6 = 0;
        }
        this.M.setVisibility(i6);
        if (dd2Var.w) {
            i5 = 2131742967;
        } else {
            i5 = 2131742992;
        }
        a8Var.setText(sc6.M0(i5, null));
        if (fd2.t0(this.d) || (fd2.N(this.d) && fd2.w(3, this.d))) {
            z2 = true;
        }
        ah2 ah2Var = this.H;
        ((ImageView) ah2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        ah2Var.setAlpha(f);
        gl.r(this.O0);
        q();
        p();
    }

    @Override
    public final void show() {
        og8 og8Var;
        super.show();
        k5 k5Var = this.b;
        ep7.f(k5Var.a).a(this, ep7.w2);
        ep7.f(k5Var.a).a(this, ep7.M0);
        ep7.f(k5Var.a).a(this, ep7.T);
        ep7.e().a(this, ep7.D2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        st9 st9Var = st9.w;
        if (st9Var != null && (og8Var = st9Var.a) != null && og8Var.g()) {
            st9 st9Var2 = st9.w;
            if (st9Var2.a != null) {
                mg8 mg8Var = st9Var2.e;
                st9Var2.e = null;
                st9Var2.b.a = null;
                st9Var2.a.a(new s45(st9Var2, mg8Var, (byte) 29));
                gl.d3(new uh6((byte) 22));
            }
        }
        ha5.t5 = true;
        ep7.e().k(ep7.F2, new Object[0]);
        pb5.k(this.a);
        this.f.O = true;
        v();
        s();
        gl.e3(this.M0, 15000L);
        gl.e3(this.N0, 2000L);
    }

    public final void t() {
        b6f j5dVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        gh9 gh9Var = new gh9(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            j5dVar = new l5d(window, gh9Var);
        } else if (i >= 30) {
            j5dVar = new l5d(window, gh9Var);
        } else if (i >= 26) {
            j5dVar = new j5d(window, gh9Var);
        } else {
            j5dVar = new j5d(window, gh9Var);
        }
        if (!this.T && this.m0 && this.f.g() > this.R.b / 2) {
            z = true;
        } else {
            z = false;
        }
        j5dVar.c(z);
        if (g() && !this.n0) {
            j5dVar.a();
        } else {
            j5dVar.e();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.J0 && !this.H0) {
            nt9 nt9Var = this.f;
            if (nt9Var.isShown() && nt9Var.getAlpha() >= 1.0f && nt9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || nt9Var.g() <= 0)) {
                z = true;
                if (z != this.G0 || (findViewById = this.a.findViewById(16908290)) == null) {
                }
                this.G0 = z;
                if (z) {
                    i = 4;
                }
                findViewById.setVisibility(i);
                return;
            }
        }
        z = false;
        if (z != this.G0) {
        }
    }

    public final void v() {
        boolean z;
        u();
        if (this.r0 != null && !this.I0 && !this.J0 && this.f.isShown()) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.s0) {
            if (z) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    this.s0 = true;
                    sharedInstance.setRtmpStreamVideoOutput(this.P0, null);
                    return;
                }
                return;
            }
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (this.s0 && sharedInstance2 != null) {
                this.s0 = false;
                sharedInstance2.setRtmpStreamVideoOutput(null, null);
                return;
            }
            this.s0 = false;
        }
    }

    @Override
    public final void onAudioSettingsChanged() {
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onCameraSwitch(boolean z) {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
