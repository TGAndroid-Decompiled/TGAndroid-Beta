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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class kz9 extends Dialog implements uv7, VoIPService.StateListener {
    public static kz9 T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final mta I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final mi2 K;
    public boolean K0;
    public final mi2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final vta N;
    public fz9 N0;
    public final xz2 O;
    public final uy9 O0;
    public final tta P;
    public final uy9 P0;
    public final a8 Q;
    public final uy9 Q0;
    public final a8 R;
    public final uy9 R0;
    public final a8 S;
    public final cz9 S0;
    public final a8 T;
    public dx5 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final j5 b;
    public ValueAnimator b0;
    public final ne2 c;
    public final uy9 c0;
    public tub d;
    public boolean d0;
    public final x73 e;
    public float e0;
    public final jz9 f;
    public float f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public float l0;
    public float m0;
    public final TextureView n;
    public ValueAnimator n0;
    public xxa o0;
    public boolean p0;
    public boolean q0;
    public final c65 r;
    public float r0;
    public final hz9 s;
    public ValueAnimator s0;
    public final uy9 t0;
    public Surface u0;
    public boolean v0;
    public final RadialProgressView w;
    public float w0;
    public final TextView x;
    public boolean x0;
    public final View y;
    public boolean y0;
    public boolean z0;

    public kz9(LaunchActivity launchActivity, j5 j5Var, ne2 ne2Var, tub tubVar) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        float f;
        x73 x73Var = new x73();
        this.e = x73Var;
        c65 c65Var = new c65();
        this.r = c65Var;
        this.O = new xz2(this);
        this.U = dx5.e;
        this.c0 = new uy9(this, (byte) 2);
        this.k0 = nm.M(5.0f);
        boolean z = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new uy9(this, (byte) 4);
        this.I0 = -1L;
        this.O0 = new uy9(this, (byte) 5);
        this.P0 = new uy9(this, (byte) 6);
        this.Q0 = new uy9(this, (byte) 7);
        this.R0 = new uy9(this, (byte) 1);
        this.S0 = new cz9(this);
        this.a = launchActivity;
        this.b = j5Var;
        this.c = ne2Var;
        this.d = tubVar;
        ArrayList arrayList = ne2Var.f;
        if (!arrayList.isEmpty() && ((oe2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((oe2) arrayList.get(0)).c;
        }
        jz9 jz9Var = new jz9(this, launchActivity);
        this.f = jz9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new cn0(this, (byte) 9));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final kz9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                kz9 kz9Var = this.b;
                switch (b) {
                    case 0:
                        uy9 uy9Var = kz9Var.c0;
                        if (kz9Var.g()) {
                            if (kz9Var.d0) {
                                kz9Var.d0 = false;
                                nm.r(uy9Var);
                                kz9Var.l(!kz9Var.Z, true);
                                return;
                            }
                            kz9Var.d0 = true;
                            nm.i3(uy9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (kz9Var.W) {
                            kz9Var.k(!kz9Var.q0, true);
                            return;
                        } else {
                            kz9Var.m(true, true);
                            return;
                        }
                    case 1:
                        kz9Var.j();
                        kz9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = kz9Var.a;
                        kz9Var.j();
                        if (kz9Var.y0) {
                            if (kz9Var.g()) {
                                kz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (nm.S1()) {
                                kz9Var.m(true, true);
                                return;
                            } else {
                                if (kz9Var.V == kz9Var.h()) {
                                    kz9Var.m(true, true);
                                }
                                if (kz9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        kz9Var.j();
                        mg5.h1(kz9Var.getContext(), new uy9(kz9Var, (byte) 3), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new yy5(this, (byte) 3));
        frameLayout.addView(textureView, nqh.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(nm.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, nqh.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(ro2.p(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, nqh.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        jz9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ro2.p(-16777216, 204), ro2.p(-16777216, 102), 0}));
        jz9Var.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{ro2.p(-16777216, 204), ro2.p(-16777216, 102), 0}));
        jz9Var.addView(view2);
        mta mtaVar = new mta(launchActivity, x73Var);
        this.I = mtaVar;
        mtaVar.setOccupyStatusBar(false);
        mtaVar.setForceSkipTouches(true);
        mtaVar.setTitleColor(-1);
        mtaVar.setSubtitleColor(ro2.p(-1, 179));
        mtaVar.e0(-1, false);
        mtaVar.d0(ro2.p(-1, 42), false);
        mtaVar.setBackButtonImage(2131231249);
        z65 z65Var = new z65();
        z65Var.a(-14933463);
        z65 z65Var2 = z65Var;
        if (Build.VERSION.SDK_INT >= 31) {
            hz9 hz9Var = new hz9(new tb9(jz9Var, (byte) 15));
            this.s = hz9Var;
            z65Var2 = hz9Var;
        }
        ?? kn0Var = new kn0(z65Var2, z65Var2, z65Var2);
        c65Var.i(jz9Var);
        kn0Var.j = c65Var;
        kn0Var.k = true;
        iy8 iy8Var = new iy8(this, (byte) 1);
        nn0 nn0Var = new nn0(x73Var);
        nn0Var.e = new tb9(iy8Var, (byte) 16);
        nn0Var.f(0, 0);
        nn0Var.e(0, 0);
        nn0Var.d(0, 0);
        mtaVar.d0 = kn0Var;
        mtaVar.e0 = nn0Var;
        mtaVar.C();
        vta vtaVar = new vta(launchActivity);
        this.N = vtaVar;
        vtaVar.setOnShownChanged(new ao0((byte) 24));
        mtaVar.setMenuOverlayProvider(new wh0(this, (byte) 6));
        sta E = mtaVar.E();
        E.a(1, 2131232444).setContentDescription(ki6.M0(2131754803, null));
        boolean W = pe2.W(tubVar);
        tta a = E.a(2, 2131231253);
        this.P = a;
        a.setContentDescription(ki6.M0(2131754834, null));
        this.Q = a.e(9, 2131232218, ki6.M0(2131742782, null));
        if (W) {
            i = 2131742930;
        } else {
            i = 2131742829;
        }
        this.R = a.e(10, 2131232131, ki6.M0(i, null));
        this.S = a.e(11, 2131232446, ki6.M0(2131742793, null));
        if (W) {
            i2 = 2131742926;
        } else {
            i2 = 2131742825;
        }
        a8 e = a.e(12, 2131232102, ki6.M0(i2, null));
        this.T = e;
        int u0 = aje.u0(aje.k7, x73Var);
        e.d(u0, u0);
        mtaVar.setActionBarMenuOnItemClick(new uv8(this, (byte) 13));
        jz9Var.addView(mtaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        iy8 iy8Var2 = new iy8(this, (byte) 1);
        nn0 nn0Var2 = new nn0(x73Var);
        nn0Var2.e = new tb9(iy8Var2, (byte) 16);
        nn0Var2.f(0, 0);
        nn0Var2.e(0, 0);
        nn0Var2.d(0, 0);
        mi2 mi2Var = new mi2(launchActivity, 2131232450, kn0Var, nn0Var2, ki6.M0(2131742882, null));
        this.K = mi2Var;
        mi2Var.setOnClickListener(new View.OnClickListener(this) {
            public final kz9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                kz9 kz9Var = this.b;
                switch (b) {
                    case 0:
                        uy9 uy9Var = kz9Var.c0;
                        if (kz9Var.g()) {
                            if (kz9Var.d0) {
                                kz9Var.d0 = false;
                                nm.r(uy9Var);
                                kz9Var.l(!kz9Var.Z, true);
                                return;
                            }
                            kz9Var.d0 = true;
                            nm.i3(uy9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (kz9Var.W) {
                            kz9Var.k(!kz9Var.q0, true);
                            return;
                        } else {
                            kz9Var.m(true, true);
                            return;
                        }
                    case 1:
                        kz9Var.j();
                        kz9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = kz9Var.a;
                        kz9Var.j();
                        if (kz9Var.y0) {
                            if (kz9Var.g()) {
                                kz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (nm.S1()) {
                                kz9Var.m(true, true);
                                return;
                            } else {
                                if (kz9Var.V == kz9Var.h()) {
                                    kz9Var.m(true, true);
                                }
                                if (kz9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        kz9Var.j();
                        mg5.h1(kz9Var.getContext(), new uy9(kz9Var, (byte) 3), false, false);
                        return;
                }
            }
        });
        iy8 iy8Var3 = new iy8(this, (byte) 1);
        nn0 nn0Var3 = new nn0(x73Var);
        nn0Var3.e = new tb9(iy8Var3, (byte) 16);
        nn0Var3.f(0, 0);
        nn0Var3.e(0, 0);
        nn0Var3.d(0, 0);
        mi2 mi2Var2 = new mi2(launchActivity, 2131232839, kn0Var, nn0Var3, ki6.M0(2131742823, null));
        this.L = mi2Var2;
        mi2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final kz9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                kz9 kz9Var = this.b;
                switch (b) {
                    case 0:
                        uy9 uy9Var = kz9Var.c0;
                        if (kz9Var.g()) {
                            if (kz9Var.d0) {
                                kz9Var.d0 = false;
                                nm.r(uy9Var);
                                kz9Var.l(!kz9Var.Z, true);
                                return;
                            }
                            kz9Var.d0 = true;
                            nm.i3(uy9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (kz9Var.W) {
                            kz9Var.k(!kz9Var.q0, true);
                            return;
                        } else {
                            kz9Var.m(true, true);
                            return;
                        }
                    case 1:
                        kz9Var.j();
                        kz9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = kz9Var.a;
                        kz9Var.j();
                        if (kz9Var.y0) {
                            if (kz9Var.g()) {
                                kz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (nm.S1()) {
                                kz9Var.m(true, true);
                                return;
                            } else {
                                if (kz9Var.V == kz9Var.h()) {
                                    kz9Var.m(true, true);
                                }
                                if (kz9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        kz9Var.j();
                        mg5.h1(kz9Var.getContext(), new uy9(kz9Var, (byte) 3), false, false);
                        return;
                }
            }
        });
        yy9 yy9Var = new yy9(ro2.p(ro2.l(aje.v0(null, aje.mh, false), -14933463), 191));
        nn0 nn0Var4 = new nn0(x73Var);
        nn0Var4.e = new tb9(yy9Var, (byte) 16);
        nn0Var4.f(0, 0);
        nn0Var4.e(0, 0);
        nn0Var4.d(0, 0);
        mi2 mi2Var3 = new mi2(launchActivity, 2131232449, kn0Var, nn0Var4, ki6.M0(2131742809, null));
        mi2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final kz9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                kz9 kz9Var = this.b;
                switch (b) {
                    case 0:
                        uy9 uy9Var = kz9Var.c0;
                        if (kz9Var.g()) {
                            if (kz9Var.d0) {
                                kz9Var.d0 = false;
                                nm.r(uy9Var);
                                kz9Var.l(!kz9Var.Z, true);
                                return;
                            }
                            kz9Var.d0 = true;
                            nm.i3(uy9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (kz9Var.W) {
                            kz9Var.k(!kz9Var.q0, true);
                            return;
                        } else {
                            kz9Var.m(true, true);
                            return;
                        }
                    case 1:
                        kz9Var.j();
                        kz9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = kz9Var.a;
                        kz9Var.j();
                        if (kz9Var.y0) {
                            if (kz9Var.g()) {
                                kz9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (nm.S1()) {
                                kz9Var.m(true, true);
                                return;
                            } else {
                                if (kz9Var.V == kz9Var.h()) {
                                    kz9Var.m(true, true);
                                }
                                if (kz9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        kz9Var.j();
                        mg5.h1(kz9Var.getContext(), new uy9(kz9Var, (byte) 3), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(mi2Var, nqh.o(104, 92));
        linearLayout.addView(mi2Var2, nqh.o(104, 92));
        linearLayout.addView(mi2Var3, nqh.o(104, 92));
        jz9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        jz9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        jz9Var.addView(vtaVar, new FrameLayout.LayoutParams(-1, -1));
        az9 az9Var = new az9(this);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(jz9Var, az9Var);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        z = (sharedInstance == null || sharedInstance.getCallState() != 3) ? false : z;
        this.y0 = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.A0 = f;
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

    public static void o(ze zeVar) {
        zeVar.k(aje.v0(null, aje.dh, false));
        zeVar.show();
        zeVar.p(aje.v0(null, aje.Wg, false));
    }

    public final void a(float f) {
        int i;
        int i2;
        this.r0 = f;
        int i3 = 0;
        if (f <= 0.0f) {
            i = 4;
        } else {
            i = 0;
        }
        mta mtaVar = this.I;
        mtaVar.setAlpha(f);
        mtaVar.setVisibility(i);
        LinearLayout linearLayout = this.J;
        linearLayout.setAlpha(f);
        linearLayout.setVisibility(i);
        float f2 = f * this.X;
        View view = this.y;
        view.setAlpha(f2);
        View view2 = this.H;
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
        alertDialog$Builder.a.M = aje.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(aje.R(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = aje.Wg;
        editTextBoldCursor.setTextColor(aje.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(aje.v0(null, aje.Xg, false));
        editTextBoldCursor.setCursorColor(aje.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, nqh.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = yv7.x2;
        ne2 ne2Var = this.c;
        if (i == i5) {
            if (ne2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (ne2Var.b instanceof k1c) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == yv7.V) {
            if (((vub) objArr[0]).id == ne2Var.c) {
                s();
            }
        } else if (i == yv7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = pe2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131742897;
                    } else {
                        i4 = 2131742764;
                    }
                    M0 = ki6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = h50.k(new StringBuilder(ki6.M0(2131751028, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131742923;
                    } else {
                        i3 = 2131742815;
                    }
                    M0 = ki6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                ze zeVar = c.a;
                zeVar.V = ki6.M0(2131742751, null);
                zeVar.X = M0;
                c.j(ki6.M0(2131747396, null), null);
                c.i(new xy9(this, (byte) 0));
                try {
                    o(zeVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == yv7.E2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        nm.r(this.t0);
        this.d0 = false;
        nm.r(this.c0);
        nm.r(this.P0);
        nm.r(this.Q0);
        nm.r(this.R0);
        fz9 fz9Var = this.N0;
        if (fz9Var != null) {
            fz9Var.dismiss();
        }
        uy9 uy9Var = new uy9(this, (byte) 0);
        jz9 jz9Var = this.f;
        kz9 kz9Var = jz9Var.S;
        kz9Var.K0 = true;
        kz9Var.u();
        if (!kz9Var.W && jz9Var.getHeight() != 0) {
            jz9Var.a(jz9Var.getHeight() - kz9Var.h0, 250L, uy9Var);
        } else {
            jz9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(uy9Var).start();
        }
    }

    public final void e() {
        this.N.a(false);
        this.r.i(null);
        this.M0 = true;
        nm.r(this.t0);
        this.d0 = false;
        nm.r(this.c0);
        nm.r(this.P0);
        nm.r(this.Q0);
        nm.r(this.R0);
        if (T0 == this) {
            T0 = null;
        }
        v();
        j5 j5Var = this.b;
        int i = j5Var.a;
        int i2 = j5Var.a;
        yv7.f(i).n(this, yv7.x2);
        yv7.f(i2).n(this, yv7.O0);
        yv7.f(i2).n(this, yv7.V);
        yv7.e().n(this, yv7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        uy9 uy9Var = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(uy9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        mg5.s5 = false;
        yv7.e().k(yv7.G2, new Object[0]);
        rh5.k(launchActivity);
    }

    public final void f() {
        xzb xzbVar;
        String q;
        if (this.d == null) {
            return;
        }
        j5 j5Var = this.b;
        int i = j5Var.a;
        int i2 = j5Var.a;
        gj7 w1 = gj7.w1(i);
        String K = pe2.K(this.d, false);
        if (pe2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                q = null;
            } else {
                q = ss6.q(w1.S2, "/", K, new StringBuilder());
            }
            ?? tLMethod = new TLMethod();
            ne2 ne2Var = this.c;
            tLMethod.call = ne2Var.h(ne2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new eh7(this, q, (byte) 19));
        } else if (!TextUtils.isEmpty(K)) {
            i(ss6.q(w1.S2, "/", K, new StringBuilder()), true);
        } else {
            vub P0 = w1.P0(this.d.id);
            if (P0 != null && (xzbVar = P0.exported_invite) != null && !TextUtils.isEmpty(xzbVar.link)) {
                i(P0.exported_invite.link, true);
                return;
            }
            ?? tLMethod2 = new TLMethod();
            tLMethod2.peer = gj7.o1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new eh7(this, P0, (byte) 20));
        }
    }

    public final boolean g() {
        if (this.W) {
            if (nm.S1() || this.V == h()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean h() {
        float f = this.w0;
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
        if (!this.M0 && !TextUtils.isEmpty(str) && this.N0 == null) {
            if (z) {
                if (pe2.W(this.d)) {
                    i = 2131742925;
                } else {
                    i = 2131742817;
                }
                str2 = ki6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            fz9 fz9Var = new fz9(this, getContext(), str2, str);
            this.N0 = fz9Var;
            fz9Var.m2 = new ph8(this, (byte) 12);
            fz9Var.setOnDismissListener(new xy9(this, (byte) 1));
            this.N0.show();
        }
    }

    public final void j() {
        uy9 uy9Var = this.t0;
        nm.r(uy9Var);
        if (this.W && this.q0 && !this.M0) {
            nm.i3(uy9Var, 3000L);
        }
    }

    public final void k(boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz9.k(boolean, boolean):void");
    }

    public final void l(boolean z, boolean z2) {
        float f;
        this.Z = z;
        ValueAnimator valueAnimator = this.b0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b0 = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2) {
            float f2 = this.a0;
            if (f2 != f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                this.b0 = ofFloat;
                ofFloat.setDuration(250L);
                this.b0.setInterpolator(h63.f);
                this.b0.addUpdateListener(new wy9(this, (byte) 3));
                this.b0.addListener(new ez9(this, (byte) 0));
                this.b0.start();
                return;
            }
        }
        if (this.a0 != f) {
            this.a0 = f;
            this.f.requestLayout();
        }
    }

    public final void m(boolean z, boolean z2) {
        float f;
        if (this.W == z) {
            return;
        }
        this.W = z;
        this.d0 = false;
        nm.r(this.c0);
        if (!z) {
            l(false, z2);
        }
        jz9 jz9Var = this.f;
        jz9Var.i();
        this.N.a(false);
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
        if (z2 && jz9Var.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(h63.f);
            this.Y.addUpdateListener(new wy9(this, (byte) 0));
            this.Y.addListener(new ez9(this, (byte) 1));
            this.Y.start();
        } else {
            n(f);
        }
        k(true, false);
        r();
        t();
    }

    public final void n(float f) {
        this.X = f;
        this.I.i0();
        in0 in0Var = (in0) this.K.c;
        in0Var.updateColors();
        in0Var.invalidateSelf();
        in0 in0Var2 = (in0) this.L.c;
        in0Var2.updateColors();
        in0Var2.invalidateSelf();
        u();
        a(this.r0);
        jz9 jz9Var = this.f;
        jz9Var.requestLayout();
        jz9Var.invalidate();
    }

    @Override
    public final void onBackPressed() {
        vta vtaVar = this.N;
        if (vtaVar.L) {
            vtaVar.a(true);
        } else if (this.W) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        t2i h0gVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        jz9 jz9Var = this.f;
        setContentView(jz9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = y21.a;
        attributes.flags = i | (-2147278464);
        nm.j2();
        nm.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        jz9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        p2i.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.p0 = z2;
        p77 p77Var = new p77(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            h0gVar = new j0g(window, p77Var);
        } else if (i3 >= 30) {
            h0gVar = new j0g(window, p77Var);
        } else if (i3 >= 26) {
            h0gVar = new h0g(window, p77Var);
        } else {
            h0gVar = new h0g(window, p77Var);
        }
        h0gVar.d();
        h0gVar.f();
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
        if (!this.x0 && (sharedInstance == null || sharedInstance.getCallState() != 3)) {
            z = false;
        } else {
            z = true;
        }
        if (this.y0 != z) {
            this.y0 = z;
            ValueAnimator valueAnimator = this.B0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = this.A0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.B0 = ofFloat;
            ofFloat.setDuration(300L);
            this.B0.addUpdateListener(new wy9(this, (byte) 1));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        ne2 ne2Var = this.c;
        boolean z = ne2Var.w;
        a8 a8Var = this.S;
        if (z) {
            a8Var.setSubtext(nm.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - ne2Var.b.record_start_date, false, false));
            nm.i3(this.R0, 1000L);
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
            i = 2131232841;
        } else {
            i = 2131232839;
        }
        if (!this.y0) {
            i2 = 2131742837;
        } else if (g) {
            i2 = 2131742805;
        } else {
            i2 = 2131742823;
        }
        String M0 = ki6.M0(i2, null);
        mi2 mi2Var = this.L;
        ((ImageView) mi2Var.b).setImageResource(i);
        ((TextView) mi2Var.d).setText(M0);
        mi2Var.setContentDescription(M0);
        boolean z = this.y0;
        ((ImageView) mi2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        mi2Var.setAlpha(f);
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
        gj7 w1 = gj7.w1(this.b.a);
        ne2 ne2Var = this.c;
        tub O0 = w1.O0(Long.valueOf(ne2Var.c));
        if (O0 != null) {
            this.d = O0;
        }
        if (!TextUtils.isEmpty(ne2Var.b.title)) {
            str = ne2Var.b.title;
        } else {
            tub tubVar = this.d;
            if (tubVar != null) {
                str = tubVar.title;
            } else {
                str = "";
            }
        }
        mta mtaVar = this.I;
        if (!TextUtils.equals(mtaVar.getTitle(), str)) {
            mtaVar.setTitle(str);
        }
        if (mtaVar.getTitleTextView() != null && (mtaVar.getTitleTextView().getRightDrawable() == null || this.z0 != ne2Var.w)) {
            this.z0 = ne2Var.w;
            mtaVar.getTitleTextView().i(null);
            mtaVar.getTitleTextView().i(this.O);
        }
        boolean z2 = false;
        mtaVar.setSubtitle(ki6.G(ne2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = pe2.w(14, this.d);
        if (!pe2.t0(this.d) && !pe2.y(3, this.d)) {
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
        this.Q.setVisibility(i);
        if (w) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.R.setVisibility(i2);
        if (w) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        a8 a8Var = this.S;
        a8Var.setVisibility(i3);
        if (w) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        this.T.setVisibility(i4);
        if (w || z) {
            i6 = 0;
        }
        this.P.setVisibility(i6);
        if (ne2Var.w) {
            i5 = 2131742768;
        } else {
            i5 = 2131742793;
        }
        a8Var.setText(ki6.M0(i5, null));
        if (pe2.t0(this.d) || (pe2.N(this.d) && pe2.w(3, this.d))) {
            z2 = true;
        }
        mi2 mi2Var = this.K;
        ((ImageView) mi2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        mi2Var.setAlpha(f);
        nm.r(this.R0);
        q();
        p();
    }

    @Override
    public final void show() {
        xm8 xm8Var;
        super.show();
        j5 j5Var = this.b;
        yv7.f(j5Var.a).a(this, yv7.x2);
        yv7.f(j5Var.a).a(this, yv7.O0);
        yv7.f(j5Var.a).a(this, yv7.V);
        yv7.e().a(this, yv7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        oz9 oz9Var = oz9.w;
        if (oz9Var != null && (xm8Var = oz9Var.a) != null && xm8Var.g()) {
            oz9 oz9Var2 = oz9.w;
            if (oz9Var2.a != null) {
                vm8 vm8Var = oz9Var2.e;
                oz9Var2.e = null;
                oz9Var2.b.a = null;
                oz9Var2.a.a(new jl9(oz9Var2, vm8Var, (byte) 5));
                nm.h3(new yt6((byte) 20));
            }
        }
        mg5.s5 = true;
        yv7.e().k(yv7.G2, new Object[0]);
        rh5.k(this.a);
        this.f.R = true;
        v();
        s();
        nm.i3(this.P0, 15000L);
        nm.i3(this.Q0, 2000L);
    }

    public final void t() {
        t2i h0gVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        p77 p77Var = new p77(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            h0gVar = new j0g(window, p77Var);
        } else if (i >= 30) {
            h0gVar = new j0g(window, p77Var);
        } else if (i >= 26) {
            h0gVar = new h0g(window, p77Var);
        } else {
            h0gVar = new h0g(window, p77Var);
        }
        if (!this.W && this.p0 && this.f.g() > this.U.b / 2) {
            z = true;
        } else {
            z = false;
        }
        h0gVar.e(z);
        if (g() && !this.q0) {
            h0gVar.a();
        } else {
            h0gVar.g();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.M0 && !this.K0) {
            jz9 jz9Var = this.f;
            if (jz9Var.isShown() && jz9Var.getAlpha() >= 1.0f && jz9Var.getTranslationY() == 0.0f && (this.X >= 1.0f || jz9Var.g() <= 0)) {
                z = true;
                if (z != this.J0 || (findViewById = this.a.findViewById(16908290)) == null) {
                }
                this.J0 = z;
                if (z) {
                    i = 4;
                }
                findViewById.setVisibility(i);
                return;
            }
        }
        z = false;
        if (z != this.J0) {
        }
    }

    public final void v() {
        boolean z;
        u();
        if (this.u0 != null && !this.L0 && !this.M0 && this.f.isShown()) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.v0) {
            if (z) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    this.v0 = true;
                    sharedInstance.setRtmpStreamVideoOutput(this.S0, null);
                    return;
                }
                return;
            }
            VoIPService sharedInstance2 = VoIPService.getSharedInstance();
            if (this.v0 && sharedInstance2 != null) {
                this.v0 = false;
                sharedInstance2.setRtmpStreamVideoOutput(null, null);
                return;
            }
            this.v0 = false;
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
