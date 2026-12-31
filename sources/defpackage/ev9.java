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
public final class ev9 extends Dialog implements ss7, VoIPService.StateListener {
    public static ev9 T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final poa I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final ah2 K;
    public boolean K0;
    public final ah2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final yoa N;
    public v N0;
    public final ky2 O;
    public final pu9 O0;
    public final woa P;
    public final pu9 P0;
    public final c8 Q;
    public final pu9 Q0;
    public final c8 R;
    public final pu9 R0;
    public final c8 S;
    public final xu9 S0;
    public final c8 T;
    public ut5 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final l5 b;
    public ValueAnimator b0;
    public final ed2 c;
    public final pu9 c0;
    public iqb d;
    public boolean d0;
    public final j63 e;
    public float e0;
    public final dv9 f;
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
    public ata o0;
    public boolean p0;
    public boolean q0;
    public final j35 r;
    public float r0;
    public final bv9 s;
    public ValueAnimator s0;
    public final pu9 t0;
    public Surface u0;
    public boolean v0;
    public final RadialProgressView w;
    public float w0;
    public final TextView x;
    public boolean x0;
    public final View y;
    public boolean y0;
    public boolean z0;

    public ev9(LaunchActivity launchActivity, l5 l5Var, ed2 ed2Var, iqb iqbVar) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        float f;
        j63 j63Var = new j63();
        this.e = j63Var;
        j35 j35Var = new j35();
        this.r = j35Var;
        this.O = new ky2(this);
        this.U = ut5.e;
        this.c0 = new pu9(this, (byte) 2);
        this.k0 = pm.M(5.0f);
        boolean z = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new pu9(this, (byte) 4);
        this.I0 = -1L;
        this.O0 = new pu9(this, (byte) 5);
        this.P0 = new pu9(this, (byte) 6);
        this.Q0 = new pu9(this, (byte) 7);
        this.R0 = new pu9(this, (byte) 1);
        this.S0 = new xu9(this);
        this.a = launchActivity;
        this.b = l5Var;
        this.c = ed2Var;
        this.d = iqbVar;
        ArrayList arrayList = ed2Var.f;
        if (!arrayList.isEmpty() && ((fd2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((fd2) arrayList.get(0)).c;
        }
        dv9 dv9Var = new dv9(this, launchActivity);
        this.f = dv9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new wm0(this, (byte) 9));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ev9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                ev9 ev9Var = this.b;
                switch (b) {
                    case 0:
                        pu9 pu9Var = ev9Var.c0;
                        if (ev9Var.g()) {
                            if (ev9Var.d0) {
                                ev9Var.d0 = false;
                                pm.r(pu9Var);
                                ev9Var.l(!ev9Var.Z, true);
                                return;
                            }
                            ev9Var.d0 = true;
                            pm.i3(pu9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ev9Var.W) {
                            ev9Var.k(!ev9Var.q0, true);
                            return;
                        } else {
                            ev9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ev9Var.j();
                        ev9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ev9Var.a;
                        ev9Var.j();
                        if (ev9Var.y0) {
                            if (ev9Var.g()) {
                                ev9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pm.S1()) {
                                ev9Var.m(true, true);
                                return;
                            } else {
                                if (ev9Var.V == ev9Var.h()) {
                                    ev9Var.m(true, true);
                                }
                                if (ev9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ev9Var.j();
                        rd5.h1(ev9Var.getContext(), new pu9(ev9Var, (byte) 3), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new nv5(this, (byte) 3));
        frameLayout.addView(textureView, g2i.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(pm.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, g2i.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(en2.p(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, g2i.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        dv9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{en2.p(-16777216, 204), en2.p(-16777216, 102), 0}));
        dv9Var.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{en2.p(-16777216, 204), en2.p(-16777216, 102), 0}));
        dv9Var.addView(view2);
        poa poaVar = new poa(launchActivity, j63Var);
        this.I = poaVar;
        poaVar.setOccupyStatusBar(false);
        poaVar.setForceSkipTouches(true);
        poaVar.setTitleColor(-1);
        poaVar.setSubtitleColor(en2.p(-1, 179));
        poaVar.d0(-1, false);
        poaVar.c0(en2.p(-1, 42), false);
        poaVar.setBackButtonImage(2131231249);
        g45 g45Var = new g45();
        g45Var.a(-14933463);
        g45 g45Var2 = g45Var;
        if (Build.VERSION.SDK_INT >= 31) {
            bv9 bv9Var = new bv9(new s09(dv9Var, (byte) 21));
            this.s = bv9Var;
            g45Var2 = bv9Var;
        }
        ?? en0Var = new en0(g45Var2, g45Var2, g45Var2);
        j35Var.i(dv9Var);
        en0Var.j = j35Var;
        en0Var.k = true;
        av8 av8Var = new av8(this, (byte) 1);
        hn0 hn0Var = new hn0(j63Var);
        hn0Var.e = new s09(av8Var, (byte) 22);
        hn0Var.f(0, 0);
        hn0Var.e(0, 0);
        hn0Var.d(0, 0);
        poaVar.d0 = en0Var;
        poaVar.e0 = hn0Var;
        poaVar.C();
        yoa yoaVar = new yoa(launchActivity);
        this.N = yoaVar;
        yoaVar.setOnShownChanged(new un0((byte) 25));
        poaVar.setMenuOverlayProvider(new qh0(this, (byte) 6));
        voa E = poaVar.E();
        E.a(1, 2131232444).setContentDescription(rf6.M0(2131754803, null));
        boolean W = gd2.W(iqbVar);
        woa a = E.a(2, 2131231253);
        this.P = a;
        a.setContentDescription(rf6.M0(2131754834, null));
        this.Q = a.e(9, 2131232218, rf6.M0(2131742745, null));
        if (W) {
            i = 2131742893;
        } else {
            i = 2131742792;
        }
        this.R = a.e(10, 2131232131, rf6.M0(i, null));
        this.S = a.e(11, 2131232446, rf6.M0(2131742756, null));
        if (W) {
            i2 = 2131742889;
        } else {
            i2 = 2131742788;
        }
        c8 e = a.e(12, 2131232102, rf6.M0(i2, null));
        this.T = e;
        int u0 = ave.u0(ave.k7, j63Var);
        e.d(u0, u0);
        poaVar.setActionBarMenuOnItemClick(new po8(this, (byte) 16));
        dv9Var.addView(poaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        av8 av8Var2 = new av8(this, (byte) 1);
        hn0 hn0Var2 = new hn0(j63Var);
        hn0Var2.e = new s09(av8Var2, (byte) 22);
        hn0Var2.f(0, 0);
        hn0Var2.e(0, 0);
        hn0Var2.d(0, 0);
        ah2 ah2Var = new ah2(launchActivity, 2131232450, en0Var, hn0Var2, rf6.M0(2131742845, null));
        this.K = ah2Var;
        ah2Var.setOnClickListener(new View.OnClickListener(this) {
            public final ev9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                ev9 ev9Var = this.b;
                switch (b) {
                    case 0:
                        pu9 pu9Var = ev9Var.c0;
                        if (ev9Var.g()) {
                            if (ev9Var.d0) {
                                ev9Var.d0 = false;
                                pm.r(pu9Var);
                                ev9Var.l(!ev9Var.Z, true);
                                return;
                            }
                            ev9Var.d0 = true;
                            pm.i3(pu9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ev9Var.W) {
                            ev9Var.k(!ev9Var.q0, true);
                            return;
                        } else {
                            ev9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ev9Var.j();
                        ev9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ev9Var.a;
                        ev9Var.j();
                        if (ev9Var.y0) {
                            if (ev9Var.g()) {
                                ev9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pm.S1()) {
                                ev9Var.m(true, true);
                                return;
                            } else {
                                if (ev9Var.V == ev9Var.h()) {
                                    ev9Var.m(true, true);
                                }
                                if (ev9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ev9Var.j();
                        rd5.h1(ev9Var.getContext(), new pu9(ev9Var, (byte) 3), false, false);
                        return;
                }
            }
        });
        av8 av8Var3 = new av8(this, (byte) 1);
        hn0 hn0Var3 = new hn0(j63Var);
        hn0Var3.e = new s09(av8Var3, (byte) 22);
        hn0Var3.f(0, 0);
        hn0Var3.e(0, 0);
        hn0Var3.d(0, 0);
        ah2 ah2Var2 = new ah2(launchActivity, 2131232839, en0Var, hn0Var3, rf6.M0(2131742786, null));
        this.L = ah2Var2;
        ah2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ev9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                ev9 ev9Var = this.b;
                switch (b) {
                    case 0:
                        pu9 pu9Var = ev9Var.c0;
                        if (ev9Var.g()) {
                            if (ev9Var.d0) {
                                ev9Var.d0 = false;
                                pm.r(pu9Var);
                                ev9Var.l(!ev9Var.Z, true);
                                return;
                            }
                            ev9Var.d0 = true;
                            pm.i3(pu9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ev9Var.W) {
                            ev9Var.k(!ev9Var.q0, true);
                            return;
                        } else {
                            ev9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ev9Var.j();
                        ev9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ev9Var.a;
                        ev9Var.j();
                        if (ev9Var.y0) {
                            if (ev9Var.g()) {
                                ev9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pm.S1()) {
                                ev9Var.m(true, true);
                                return;
                            } else {
                                if (ev9Var.V == ev9Var.h()) {
                                    ev9Var.m(true, true);
                                }
                                if (ev9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ev9Var.j();
                        rd5.h1(ev9Var.getContext(), new pu9(ev9Var, (byte) 3), false, false);
                        return;
                }
            }
        });
        tu9 tu9Var = new tu9(en2.p(en2.l(ave.v0(null, ave.mh, false), -14933463), 191));
        hn0 hn0Var4 = new hn0(j63Var);
        hn0Var4.e = new s09(tu9Var, (byte) 22);
        hn0Var4.f(0, 0);
        hn0Var4.e(0, 0);
        hn0Var4.d(0, 0);
        ah2 ah2Var3 = new ah2(launchActivity, 2131232449, en0Var, hn0Var4, rf6.M0(2131742772, null));
        ah2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final ev9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                ev9 ev9Var = this.b;
                switch (b) {
                    case 0:
                        pu9 pu9Var = ev9Var.c0;
                        if (ev9Var.g()) {
                            if (ev9Var.d0) {
                                ev9Var.d0 = false;
                                pm.r(pu9Var);
                                ev9Var.l(!ev9Var.Z, true);
                                return;
                            }
                            ev9Var.d0 = true;
                            pm.i3(pu9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ev9Var.W) {
                            ev9Var.k(!ev9Var.q0, true);
                            return;
                        } else {
                            ev9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ev9Var.j();
                        ev9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ev9Var.a;
                        ev9Var.j();
                        if (ev9Var.y0) {
                            if (ev9Var.g()) {
                                ev9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pm.S1()) {
                                ev9Var.m(true, true);
                                return;
                            } else {
                                if (ev9Var.V == ev9Var.h()) {
                                    ev9Var.m(true, true);
                                }
                                if (ev9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ev9Var.j();
                        rd5.h1(ev9Var.getContext(), new pu9(ev9Var, (byte) 3), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(ah2Var, g2i.o(104, 92));
        linearLayout.addView(ah2Var2, g2i.o(104, 92));
        linearLayout.addView(ah2Var3, g2i.o(104, 92));
        dv9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        dv9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        dv9Var.addView(yoaVar, new FrameLayout.LayoutParams(-1, -1));
        vu9 vu9Var = new vu9(this);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(dv9Var, vu9Var);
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

    public static void o(bf bfVar) {
        bfVar.k(ave.v0(null, ave.dh, false));
        bfVar.show();
        bfVar.p(ave.v0(null, ave.Wg, false));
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
        poa poaVar = this.I;
        poaVar.setAlpha(f);
        poaVar.setVisibility(i);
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
        alertDialog$Builder.a.M = ave.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(ave.R(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = ave.Wg;
        editTextBoldCursor.setTextColor(ave.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(ave.v0(null, ave.Xg, false));
        editTextBoldCursor.setCursorColor(ave.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, pm.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, g2i.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = ws7.x2;
        ed2 ed2Var = this.c;
        if (i == i5) {
            if (ed2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (ed2Var.b instanceof ezb) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == ws7.V) {
            if (((lqb) objArr[0]).id == ed2Var.c) {
                s();
            }
        } else if (i == ws7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = gd2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131742860;
                    } else {
                        i4 = 2131742727;
                    }
                    M0 = rf6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = c50.k(new StringBuilder(rf6.M0(2131751028, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131742886;
                    } else {
                        i3 = 2131742778;
                    }
                    M0 = rf6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                bf bfVar = c.a;
                bfVar.V = rf6.M0(2131742714, null);
                bfVar.X = M0;
                c.j(rf6.M0(2131747363, null), null);
                c.i(new su9(this, (byte) 0));
                try {
                    o(bfVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == ws7.E2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        pm.r(this.t0);
        this.d0 = false;
        pm.r(this.c0);
        pm.r(this.P0);
        pm.r(this.Q0);
        pm.r(this.R0);
        v vVar = this.N0;
        if (vVar != null) {
            vVar.dismiss();
        }
        pu9 pu9Var = new pu9(this, (byte) 0);
        dv9 dv9Var = this.f;
        ev9 ev9Var = dv9Var.S;
        ev9Var.K0 = true;
        ev9Var.u();
        if (!ev9Var.W && dv9Var.getHeight() != 0) {
            dv9Var.a(dv9Var.getHeight() - ev9Var.h0, 250L, pu9Var);
        } else {
            dv9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(pu9Var).start();
        }
    }

    public final void e() {
        this.N.a(false);
        this.r.i(null);
        this.M0 = true;
        pm.r(this.t0);
        this.d0 = false;
        pm.r(this.c0);
        pm.r(this.P0);
        pm.r(this.Q0);
        pm.r(this.R0);
        if (T0 == this) {
            T0 = null;
        }
        v();
        l5 l5Var = this.b;
        int i = l5Var.a;
        int i2 = l5Var.a;
        ws7.f(i).n(this, ws7.x2);
        ws7.f(i2).n(this, ws7.O0);
        ws7.f(i2).n(this, ws7.V);
        ws7.e().n(this, ws7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        pu9 pu9Var = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(pu9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        rd5.s5 = false;
        ws7.e().k(ws7.G2, new Object[0]);
        we5.k(launchActivity);
    }

    public final void f() {
        kxb kxbVar;
        String q;
        if (this.d == null) {
            return;
        }
        l5 l5Var = this.b;
        int i = l5Var.a;
        int i2 = l5Var.a;
        gg7 w1 = gg7.w1(i);
        String K = gd2.K(false, this.d);
        if (gd2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                q = null;
            } else {
                q = zo6.q(w1.S2, "/", K, new StringBuilder());
            }
            ?? tLMethod = new TLMethod();
            ed2 ed2Var = this.c;
            tLMethod.call = ed2Var.h(ed2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new pa7(this, q, (byte) 20));
        } else if (!TextUtils.isEmpty(K)) {
            i(zo6.q(w1.S2, "/", K, new StringBuilder()), true);
        } else {
            lqb P0 = w1.P0(this.d.id);
            if (P0 != null && (kxbVar = P0.exported_invite) != null && !TextUtils.isEmpty(kxbVar.link)) {
                i(P0.exported_invite.link, true);
                return;
            }
            ?? tLMethod2 = new TLMethod();
            tLMethod2.peer = gg7.o1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new pa7(this, P0, (byte) 21));
        }
    }

    public final boolean g() {
        if (this.W) {
            if (pm.S1() || this.V == h()) {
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
                if (gd2.W(this.d)) {
                    i = 2131742888;
                } else {
                    i = 2131742780;
                }
                str2 = rf6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            v vVar = new v(this, getContext(), str2, str);
            this.N0 = vVar;
            vVar.m2 = new je8(this, (byte) 15);
            vVar.setOnDismissListener(new su9(this, (byte) 1));
            this.N0.show();
        }
    }

    public final void j() {
        pu9 pu9Var = this.t0;
        pm.r(pu9Var);
        if (this.W && this.q0 && !this.M0) {
            pm.i3(pu9Var, 3000L);
        }
    }

    public final void k(boolean r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ev9.k(boolean, boolean):void");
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
                this.b0.setInterpolator(t43.f);
                this.b0.addUpdateListener(new ru9(this, (byte) 3));
                this.b0.addListener(new zu9(this, (byte) 0));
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
        pm.r(this.c0);
        if (!z) {
            l(false, z2);
        }
        dv9 dv9Var = this.f;
        dv9Var.i();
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
        if (z2 && dv9Var.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(t43.f);
            this.Y.addUpdateListener(new ru9(this, (byte) 0));
            this.Y.addListener(new zu9(this, (byte) 1));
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
        this.I.h0();
        cn0 cn0Var = (cn0) this.K.c;
        cn0Var.updateColors();
        cn0Var.invalidateSelf();
        cn0 cn0Var2 = (cn0) this.L.c;
        cn0Var2.updateColors();
        cn0Var2.invalidateSelf();
        u();
        a(this.r0);
        dv9 dv9Var = this.f;
        dv9Var.requestLayout();
        dv9Var.invalidate();
    }

    @Override
    public final void onBackPressed() {
        yoa yoaVar = this.N;
        if (yoaVar.L) {
            yoaVar.a(true);
        } else if (this.W) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        cfi rbgVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        dv9 dv9Var = this.f;
        setContentView(dv9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = n21.a;
        attributes.flags = i | (-2147278464);
        pm.j2();
        pm.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        dv9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        zei.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.p0 = z2;
        ina inaVar = new ina(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            rbgVar = new tbg(window, inaVar);
        } else if (i3 >= 30) {
            rbgVar = new tbg(window, inaVar);
        } else if (i3 >= 26) {
            rbgVar = new rbg(window, inaVar);
        } else {
            rbgVar = new rbg(window, inaVar);
        }
        rbgVar.d();
        rbgVar.f();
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
            this.B0.addUpdateListener(new ru9(this, (byte) 1));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        ed2 ed2Var = this.c;
        boolean z = ed2Var.w;
        c8 c8Var = this.S;
        if (z) {
            c8Var.setSubtext(pm.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - ed2Var.b.record_start_date, false, false));
            pm.i3(this.R0, 1000L);
            return;
        }
        c8Var.setSubtext(null);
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
            i2 = 2131742800;
        } else if (g) {
            i2 = 2131742768;
        } else {
            i2 = 2131742786;
        }
        String M0 = rf6.M0(i2, null);
        ah2 ah2Var = this.L;
        ((ImageView) ah2Var.b).setImageResource(i);
        ((TextView) ah2Var.d).setText(M0);
        ah2Var.setContentDescription(M0);
        boolean z = this.y0;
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
        gg7 w1 = gg7.w1(this.b.a);
        ed2 ed2Var = this.c;
        iqb O0 = w1.O0(Long.valueOf(ed2Var.c));
        if (O0 != null) {
            this.d = O0;
        }
        if (!TextUtils.isEmpty(ed2Var.b.title)) {
            str = ed2Var.b.title;
        } else {
            iqb iqbVar = this.d;
            if (iqbVar != null) {
                str = iqbVar.title;
            } else {
                str = "";
            }
        }
        poa poaVar = this.I;
        if (!TextUtils.equals(poaVar.getTitle(), str)) {
            poaVar.setTitle(str);
        }
        if (poaVar.getTitleTextView() != null && (poaVar.getTitleTextView().getRightDrawable() == null || this.z0 != ed2Var.w)) {
            this.z0 = ed2Var.w;
            poaVar.getTitleTextView().i(null);
            poaVar.getTitleTextView().i(this.O);
        }
        boolean z2 = false;
        poaVar.setSubtitle(rf6.G(ed2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = gd2.w(14, this.d);
        if (!gd2.t0(this.d) && !gd2.y(3, this.d)) {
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
        c8 c8Var = this.S;
        c8Var.setVisibility(i3);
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
        if (ed2Var.w) {
            i5 = 2131742731;
        } else {
            i5 = 2131742756;
        }
        c8Var.setText(rf6.M0(i5, null));
        if (gd2.t0(this.d) || (gd2.N(this.d) && gd2.w(3, this.d))) {
            z2 = true;
        }
        ah2 ah2Var = this.K;
        ((ImageView) ah2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        ah2Var.setAlpha(f);
        pm.r(this.R0);
        q();
        p();
    }

    @Override
    public final void show() {
        vj8 vj8Var;
        super.show();
        l5 l5Var = this.b;
        ws7.f(l5Var.a).a(this, ws7.x2);
        ws7.f(l5Var.a).a(this, ws7.O0);
        ws7.f(l5Var.a).a(this, ws7.V);
        ws7.e().a(this, ws7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        iv9 iv9Var = iv9.w;
        if (iv9Var != null && (vj8Var = iv9Var.a) != null && vj8Var.g()) {
            iv9 iv9Var2 = iv9.w;
            if (iv9Var2.a != null) {
                tj8 tj8Var = iv9Var2.e;
                iv9Var2.e = null;
                iv9Var2.b.a = null;
                iv9Var2.a.a(new li9(iv9Var2, tj8Var, (byte) 4));
                pm.h3(new uj6((byte) 24));
            }
        }
        rd5.s5 = true;
        ws7.e().k(ws7.G2, new Object[0]);
        we5.k(this.a);
        this.f.R = true;
        v();
        s();
        pm.i3(this.P0, 15000L);
        pm.i3(this.Q0, 2000L);
    }

    public final void t() {
        cfi rbgVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        ina inaVar = new ina(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            rbgVar = new tbg(window, inaVar);
        } else if (i >= 30) {
            rbgVar = new tbg(window, inaVar);
        } else if (i >= 26) {
            rbgVar = new rbg(window, inaVar);
        } else {
            rbgVar = new rbg(window, inaVar);
        }
        if (!this.W && this.p0 && this.f.g() > this.U.b / 2) {
            z = true;
        } else {
            z = false;
        }
        rbgVar.e(z);
        if (g() && !this.q0) {
            rbgVar.a();
        } else {
            rbgVar.g();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.M0 && !this.K0) {
            dv9 dv9Var = this.f;
            if (dv9Var.isShown() && dv9Var.getAlpha() >= 1.0f && dv9Var.getTranslationY() == 0.0f && (this.X >= 1.0f || dv9Var.g() <= 0)) {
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
