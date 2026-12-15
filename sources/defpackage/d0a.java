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
public final class d0a extends Dialog implements ov7, VoIPService.StateListener {
    public static d0a Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final cva F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final cj2 H;
    public boolean H0;
    public final cj2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final lva K;
    public yz9 K0;
    public final t03 L;
    public final kz9 L0;
    public final jva M;
    public final kz9 M0;
    public final c8 N;
    public final kz9 N0;
    public final c8 O;
    public final kz9 O0;
    public final c8 P;
    public final sz9 P0;
    public final c8 Q;
    public vw5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final kz9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final ze2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final s83 e;
    public int e0;
    public final c0a f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public nza l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final kz9 q0;
    public final m45 r;
    public Surface r0;
    public final a0a s;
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

    public d0a(LaunchActivity launchActivity, k5 k5Var, ze2 ze2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        boolean z;
        float f;
        s83 s83Var = new s83();
        this.e = s83Var;
        m45 m45Var = new m45();
        this.r = m45Var;
        this.L = new t03(this);
        this.R = vw5.e;
        this.Z = new kz9(this, (byte) 6);
        this.h0 = bm.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new kz9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new kz9(this, (byte) 1);
        this.M0 = new kz9(this, (byte) 2);
        this.N0 = new kz9(this, (byte) 3);
        this.O0 = new kz9(this, (byte) 4);
        this.P0 = new sz9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = ze2Var;
        this.d = chat;
        ArrayList arrayList = ze2Var.f;
        if (!arrayList.isEmpty() && ((af2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((af2) arrayList.get(0)).c;
        }
        c0a c0aVar = new c0a(this, launchActivity);
        this.f = c0aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new tz9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final d0a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                d0a d0aVar = this.b;
                switch (b) {
                    case 0:
                        kz9 kz9Var = d0aVar.Z;
                        if (d0aVar.g()) {
                            if (d0aVar.a0) {
                                d0aVar.a0 = false;
                                bm.r(kz9Var);
                                d0aVar.l(!d0aVar.W, true);
                                return;
                            }
                            d0aVar.a0 = true;
                            bm.g3(kz9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (d0aVar.T) {
                            d0aVar.k(!d0aVar.n0, true);
                            return;
                        } else {
                            d0aVar.m(true, true);
                            return;
                        }
                    case 1:
                        d0aVar.j();
                        d0aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = d0aVar.a;
                        d0aVar.j();
                        if (d0aVar.v0) {
                            if (d0aVar.g()) {
                                d0aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (bm.R1()) {
                                d0aVar.m(true, true);
                                return;
                            } else {
                                if (d0aVar.S == d0aVar.h()) {
                                    d0aVar.m(true, true);
                                }
                                if (d0aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        d0aVar.j();
                        vf5.g1(d0aVar.getContext(), new kz9(d0aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new uz9(this));
        frameLayout.addView(textureView, j3f.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(bm.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, j3f.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(hp2.o(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, j3f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        c0aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{hp2.o(-16777216, 204), hp2.o(-16777216, 102), 0}));
        c0aVar.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{hp2.o(-16777216, 204), hp2.o(-16777216, 102), 0}));
        c0aVar.addView(view2);
        cva cvaVar = new cva(launchActivity, s83Var);
        this.F = cvaVar;
        cvaVar.setOccupyStatusBar(false);
        cvaVar.setForceSkipTouches(true);
        cvaVar.setTitleColor(-1);
        cvaVar.setSubtitleColor(hp2.o(-1, 179));
        cvaVar.c0(-1, false);
        cvaVar.b0(hp2.o(-1, 42), false);
        cvaVar.setBackButtonImage(2131231246);
        j55 j55Var = new j55();
        j55Var.a(-14933463);
        j55 j55Var2 = j55Var;
        if (Build.VERSION.SDK_INT >= 31) {
            a0a a0aVar = new a0a(new un9(c0aVar, (byte) 11));
            this.s = a0aVar;
            j55Var2 = a0aVar;
        }
        ?? tm0Var = new tm0(j55Var2, j55Var2, j55Var2);
        m45Var.i(c0aVar);
        tm0Var.j = m45Var;
        tm0Var.k = true;
        es esVar = new es(this, (byte) 6);
        xm0 xm0Var = new xm0(s83Var);
        xm0Var.e = new un9(esVar, (byte) 12);
        xm0Var.d(0, 0);
        xm0Var.c(0, 0);
        xm0Var.b(0, 0);
        cvaVar.a0 = tm0Var;
        cvaVar.b0 = xm0Var;
        cvaVar.B();
        lva lvaVar = new lva(launchActivity);
        this.K = lvaVar;
        lvaVar.setOnShownChanged(new jn0((byte) 24));
        cvaVar.setMenuOverlayProvider(new gh0(this, (byte) 6));
        iva D = cvaVar.D();
        D.a(1, 2131232439).setContentDescription(ii6.M0(2131754803, null));
        boolean W = bf2.W(chat);
        jva a = D.a(2, 2131231250);
        this.M = a;
        a.setContentDescription(ii6.M0(2131754834, null));
        this.N = a.e(9, 2131232213, ii6.M0(2131742891, null));
        if (W) {
            i = 2131743039;
        } else {
            i = 2131742938;
        }
        this.O = a.e(10, 2131232126, ii6.M0(i, null));
        this.P = a.e(11, 2131232441, ii6.M0(2131742902, null));
        if (W) {
            i2 = 2131743035;
        } else {
            i2 = 2131742934;
        }
        c8 e = a.e(12, 2131232097, ii6.M0(i2, null));
        this.Q = e;
        int u0 = eyb.u0(eyb.k7, s83Var);
        e.d(u0, u0);
        cvaVar.setActionBarMenuOnItemClick(new wz9(this));
        c0aVar.addView(cvaVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        es esVar2 = new es(this, (byte) 6);
        xm0 xm0Var2 = new xm0(s83Var);
        xm0Var2.e = new un9(esVar2, (byte) 12);
        xm0Var2.d(0, 0);
        xm0Var2.c(0, 0);
        xm0Var2.b(0, 0);
        cj2 cj2Var = new cj2(launchActivity, 2131232445, tm0Var, xm0Var2, ii6.M0(2131742991, null));
        this.H = cj2Var;
        cj2Var.setOnClickListener(new View.OnClickListener(this) {
            public final d0a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                d0a d0aVar = this.b;
                switch (b) {
                    case 0:
                        kz9 kz9Var = d0aVar.Z;
                        if (d0aVar.g()) {
                            if (d0aVar.a0) {
                                d0aVar.a0 = false;
                                bm.r(kz9Var);
                                d0aVar.l(!d0aVar.W, true);
                                return;
                            }
                            d0aVar.a0 = true;
                            bm.g3(kz9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (d0aVar.T) {
                            d0aVar.k(!d0aVar.n0, true);
                            return;
                        } else {
                            d0aVar.m(true, true);
                            return;
                        }
                    case 1:
                        d0aVar.j();
                        d0aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = d0aVar.a;
                        d0aVar.j();
                        if (d0aVar.v0) {
                            if (d0aVar.g()) {
                                d0aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (bm.R1()) {
                                d0aVar.m(true, true);
                                return;
                            } else {
                                if (d0aVar.S == d0aVar.h()) {
                                    d0aVar.m(true, true);
                                }
                                if (d0aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        d0aVar.j();
                        vf5.g1(d0aVar.getContext(), new kz9(d0aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        es esVar3 = new es(this, (byte) 6);
        xm0 xm0Var3 = new xm0(s83Var);
        xm0Var3.e = new un9(esVar3, (byte) 12);
        xm0Var3.d(0, 0);
        xm0Var3.c(0, 0);
        xm0Var3.b(0, 0);
        cj2 cj2Var2 = new cj2(launchActivity, 2131232834, tm0Var, xm0Var3, ii6.M0(2131742932, null));
        this.I = cj2Var2;
        cj2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final d0a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                d0a d0aVar = this.b;
                switch (b) {
                    case 0:
                        kz9 kz9Var = d0aVar.Z;
                        if (d0aVar.g()) {
                            if (d0aVar.a0) {
                                d0aVar.a0 = false;
                                bm.r(kz9Var);
                                d0aVar.l(!d0aVar.W, true);
                                return;
                            }
                            d0aVar.a0 = true;
                            bm.g3(kz9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (d0aVar.T) {
                            d0aVar.k(!d0aVar.n0, true);
                            return;
                        } else {
                            d0aVar.m(true, true);
                            return;
                        }
                    case 1:
                        d0aVar.j();
                        d0aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = d0aVar.a;
                        d0aVar.j();
                        if (d0aVar.v0) {
                            if (d0aVar.g()) {
                                d0aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (bm.R1()) {
                                d0aVar.m(true, true);
                                return;
                            } else {
                                if (d0aVar.S == d0aVar.h()) {
                                    d0aVar.m(true, true);
                                }
                                if (d0aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        d0aVar.j();
                        vf5.g1(d0aVar.getContext(), new kz9(d0aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        nz9 nz9Var = new nz9(hp2.o(hp2.k(eyb.v0(null, eyb.mh, false), -14933463), 191));
        xm0 xm0Var4 = new xm0(s83Var);
        xm0Var4.e = new un9(nz9Var, (byte) 12);
        xm0Var4.d(0, 0);
        xm0Var4.c(0, 0);
        xm0Var4.b(0, 0);
        cj2 cj2Var3 = new cj2(launchActivity, 2131232444, tm0Var, xm0Var4, ii6.M0(2131742918, null));
        cj2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final d0a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                d0a d0aVar = this.b;
                switch (b) {
                    case 0:
                        kz9 kz9Var = d0aVar.Z;
                        if (d0aVar.g()) {
                            if (d0aVar.a0) {
                                d0aVar.a0 = false;
                                bm.r(kz9Var);
                                d0aVar.l(!d0aVar.W, true);
                                return;
                            }
                            d0aVar.a0 = true;
                            bm.g3(kz9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (d0aVar.T) {
                            d0aVar.k(!d0aVar.n0, true);
                            return;
                        } else {
                            d0aVar.m(true, true);
                            return;
                        }
                    case 1:
                        d0aVar.j();
                        d0aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = d0aVar.a;
                        d0aVar.j();
                        if (d0aVar.v0) {
                            if (d0aVar.g()) {
                                d0aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (bm.R1()) {
                                d0aVar.m(true, true);
                                return;
                            } else {
                                if (d0aVar.S == d0aVar.h()) {
                                    d0aVar.m(true, true);
                                }
                                if (d0aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        d0aVar.j();
                        vf5.g1(d0aVar.getContext(), new kz9(d0aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(cj2Var, j3f.o(104, 92));
        linearLayout.addView(cj2Var2, j3f.o(104, 92));
        linearLayout.addView(cj2Var3, j3f.o(104, 92));
        c0aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        c0aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        c0aVar.addView(lvaVar, new FrameLayout.LayoutParams(-1, -1));
        qz9 qz9Var = new qz9(this);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(c0aVar, qz9Var);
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

    public static void o(de deVar) {
        deVar.k(eyb.v0(null, eyb.dh, false));
        deVar.show();
        deVar.p(eyb.v0(null, eyb.Wg, false));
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
        cva cvaVar = this.F;
        cvaVar.setAlpha(f);
        cvaVar.setVisibility(i);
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
        alertDialog$Builder.a.J = eyb.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(eyb.Q(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = eyb.Wg;
        editTextBoldCursor.setTextColor(eyb.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(eyb.v0(null, eyb.Xg, false));
        editTextBoldCursor.setCursorColor(eyb.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, j3f.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = sv7.x2;
        ze2 ze2Var = this.c;
        if (i == i5) {
            if (ze2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (ze2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == sv7.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == ze2Var.c) {
                s();
            }
        } else if (i == sv7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = bf2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131743006;
                    } else {
                        i4 = 2131742873;
                    }
                    M0 = ii6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = o40.l(new StringBuilder(ii6.M0(2131751064, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131743032;
                    } else {
                        i3 = 2131742924;
                    }
                    M0 = ii6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                de deVar = c.a;
                deVar.S = ii6.M0(2131742860, null);
                deVar.U = M0;
                c.j(ii6.M0(2131747473, null), null);
                c.i(new oz9(this, (byte) 1));
                try {
                    o(deVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == sv7.E2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        bm.r(this.q0);
        this.a0 = false;
        bm.r(this.Z);
        bm.r(this.M0);
        bm.r(this.N0);
        bm.r(this.O0);
        yz9 yz9Var = this.K0;
        if (yz9Var != null) {
            yz9Var.dismiss();
        }
        kz9 kz9Var = new kz9(this, (byte) 0);
        c0a c0aVar = this.f;
        d0a d0aVar = c0aVar.P;
        d0aVar.H0 = true;
        d0aVar.u();
        if (!d0aVar.T && c0aVar.getHeight() != 0) {
            c0aVar.a(c0aVar.getHeight() - d0aVar.e0, 250L, kz9Var);
        } else {
            c0aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(kz9Var).start();
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        bm.r(this.q0);
        this.a0 = false;
        bm.r(this.Z);
        bm.r(this.M0);
        bm.r(this.N0);
        bm.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        sv7.f(i).n(this, sv7.x2);
        sv7.f(i2).n(this, sv7.O0);
        sv7.f(i2).n(this, sv7.V);
        sv7.e().n(this, sv7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        kz9 kz9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(kz9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        vf5.p5 = false;
        sv7.e().k(sv7.G2, new Object[0]);
        dh5.k(launchActivity);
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
        mj7 s1 = mj7.s1(i);
        String K = bf2.K(this.d, false);
        if (bf2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                o = null;
            } else {
                o = e37.o(s1.P2, "/", K, new StringBuilder());
            }
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            ze2 ze2Var = this.c;
            exportgroupcallinvite.call = ze2Var.h(ze2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new ds7(this, o, (byte) 17));
        } else if (!TextUtils.isEmpty(K)) {
            i(e37.o(s1.P2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull N0 = s1.N0(this.d.id);
            if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(N0.exported_invite.link, true);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = mj7.l1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new ds7(this, N0, (byte) 18));
        }
    }

    public final boolean g() {
        if (this.T) {
            if (bm.R1() || this.S == h()) {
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
                if (bf2.W(this.d)) {
                    i = 2131743034;
                } else {
                    i = 2131742926;
                }
                str2 = ii6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            yz9 yz9Var = new yz9(this, getContext(), str2, str);
            this.K0 = yz9Var;
            yz9Var.j2 = new jv8(this, (byte) 10);
            yz9Var.setOnDismissListener(new oz9(this, (byte) 0));
            this.K0.show();
        }
    }

    public final void j() {
        kz9 kz9Var = this.q0;
        bm.r(kz9Var);
        if (this.T && this.n0 && !this.J0) {
            bm.g3(kz9Var, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d0a.k(boolean, boolean):void");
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
                this.Y.setInterpolator(f73.f);
                this.Y.addUpdateListener(new mz9(this, (byte) 2));
                this.Y.addListener(new xz9(this, (byte) 0));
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
        bm.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        c0a c0aVar = this.f;
        c0aVar.i();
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
        if (z2 && c0aVar.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(f73.f);
            this.V.addUpdateListener(new mz9(this, (byte) 0));
            this.V.addListener(new xz9(this, (byte) 1));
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
        this.F.g0();
        rm0 rm0Var = (rm0) this.H.c;
        rm0Var.updateColors();
        rm0Var.invalidateSelf();
        rm0 rm0Var2 = (rm0) this.I.c;
        rm0Var2.updateColors();
        rm0Var2.invalidateSelf();
        u();
        a(this.o0);
        c0a c0aVar = this.f;
        c0aVar.requestLayout();
        c0aVar.invalidate();
    }

    @Override
    public final void onBackPressed() {
        lva lvaVar = this.K;
        if (lvaVar.I) {
            lvaVar.a(true);
        } else if (this.T) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        qef qddVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        c0a c0aVar = this.f;
        setContentView(c0aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = o21.a;
        attributes.flags = i | (-2147278464);
        bm.i2();
        bm.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        c0aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        mef.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.m0 = z2;
        lx8 lx8Var = new lx8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            qddVar = new sdd(window, lx8Var);
        } else if (i3 >= 30) {
            qddVar = new sdd(window, lx8Var);
        } else if (i3 >= 26) {
            qddVar = new qdd(window, lx8Var);
        } else {
            qddVar = new qdd(window, lx8Var);
        }
        qddVar.d();
        qddVar.f();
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
            this.y0.addUpdateListener(new mz9(this, (byte) 3));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        ze2 ze2Var = this.c;
        boolean z = ze2Var.w;
        c8 c8Var = this.P;
        if (z) {
            c8Var.setSubtext(bm.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - ze2Var.b.record_start_date, false, false));
            bm.g3(this.O0, 1000L);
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
            i = 2131232836;
        } else {
            i = 2131232834;
        }
        if (!this.v0) {
            i2 = 2131742946;
        } else if (g) {
            i2 = 2131742914;
        } else {
            i2 = 2131742932;
        }
        String M0 = ii6.M0(i2, null);
        cj2 cj2Var = this.I;
        ((ImageView) cj2Var.b).setImageResource(i);
        ((TextView) cj2Var.d).setText(M0);
        cj2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) cj2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        cj2Var.setAlpha(f);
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
        mj7 s1 = mj7.s1(this.b.a);
        ze2 ze2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(ze2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (!TextUtils.isEmpty(ze2Var.b.title)) {
            str = ze2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        cva cvaVar = this.F;
        if (!TextUtils.equals(cvaVar.getTitle(), str)) {
            cvaVar.setTitle(str);
        }
        if (cvaVar.getTitleTextView() != null && (cvaVar.getTitleTextView().getRightDrawable() == null || this.w0 != ze2Var.w)) {
            this.w0 = ze2Var.w;
            cvaVar.getTitleTextView().i(null);
            cvaVar.getTitleTextView().i(this.L);
        }
        boolean z2 = false;
        cvaVar.setSubtitle(ii6.G(ze2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = bf2.w(14, this.d);
        if (!bf2.t0(this.d) && !bf2.y(3, this.d)) {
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
        c8 c8Var = this.P;
        c8Var.setVisibility(i3);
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
        if (ze2Var.w) {
            i5 = 2131742877;
        } else {
            i5 = 2131742902;
        }
        c8Var.setText(ii6.M0(i5, null));
        if (bf2.t0(this.d) || (bf2.N(this.d) && bf2.w(3, this.d))) {
            z2 = true;
        }
        cj2 cj2Var = this.H;
        ((ImageView) cj2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        cj2Var.setAlpha(f);
        bm.r(this.O0);
        q();
        p();
    }

    @Override
    public final void show() {
        hn8 hn8Var;
        super.show();
        k5 k5Var = this.b;
        sv7.f(k5Var.a).a(this, sv7.x2);
        sv7.f(k5Var.a).a(this, sv7.O0);
        sv7.f(k5Var.a).a(this, sv7.V);
        sv7.e().a(this, sv7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        h0a h0aVar = h0a.w;
        if (h0aVar != null && (hn8Var = h0aVar.a) != null && hn8Var.g()) {
            h0a h0aVar2 = h0a.w;
            if (h0aVar2.a != null) {
                fn8 fn8Var = h0aVar2.e;
                h0aVar2.e = null;
                h0aVar2.b.a = null;
                h0aVar2.a.a(new uo9(h0aVar2, fn8Var, (byte) 3));
                bm.f3(new ln6((byte) 22));
            }
        }
        vf5.p5 = true;
        sv7.e().k(sv7.G2, new Object[0]);
        dh5.k(this.a);
        this.f.O = true;
        v();
        s();
        bm.g3(this.M0, 15000L);
        bm.g3(this.N0, 2000L);
    }

    public final void t() {
        qef qddVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        lx8 lx8Var = new lx8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            qddVar = new sdd(window, lx8Var);
        } else if (i >= 30) {
            qddVar = new sdd(window, lx8Var);
        } else if (i >= 26) {
            qddVar = new qdd(window, lx8Var);
        } else {
            qddVar = new qdd(window, lx8Var);
        }
        if (!this.T && this.m0 && this.f.g() > this.R.b / 2) {
            z = true;
        } else {
            z = false;
        }
        qddVar.e(z);
        if (g() && !this.n0) {
            qddVar.a();
        } else {
            qddVar.g();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.J0 && !this.H0) {
            c0a c0aVar = this.f;
            if (c0aVar.isShown() && c0aVar.getAlpha() >= 1.0f && c0aVar.getTranslationY() == 0.0f && (this.U >= 1.0f || c0aVar.g() <= 0)) {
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
