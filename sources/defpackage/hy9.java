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
public final class hy9 extends Dialog implements ut7, VoIPService.StateListener {
    public static hy9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final ata F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final mi2 H;
    public boolean H0;
    public final mi2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final jta K;
    public cy9 K0;
    public final e03 L;
    public final ox9 L0;
    public final hta M;
    public final ox9 M0;
    public final c8 N;
    public final ox9 N0;
    public final c8 O;
    public final ox9 O0;
    public final c8 P;
    public final wx9 P0;
    public final c8 Q;
    public uu5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final ox9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final qe2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final b83 e;
    public int e0;
    public final gy9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public jxa l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final ox9 q0;
    public final t25 r;
    public Surface r0;
    public final ey9 s;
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

    public hy9(LaunchActivity launchActivity, k5 k5Var, qe2 qe2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        boolean z;
        float f;
        b83 b83Var = new b83();
        this.e = b83Var;
        t25 t25Var = new t25();
        this.r = t25Var;
        this.L = new e03(this);
        this.R = uu5.e;
        this.Z = new ox9(this, (byte) 6);
        this.h0 = ul.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new ox9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new ox9(this, (byte) 1);
        this.M0 = new ox9(this, (byte) 2);
        this.N0 = new ox9(this, (byte) 3);
        this.O0 = new ox9(this, (byte) 4);
        this.P0 = new wx9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = qe2Var;
        this.d = chat;
        ArrayList arrayList = qe2Var.f;
        if (!arrayList.isEmpty() && ((re2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((re2) arrayList.get(0)).c;
        }
        gy9 gy9Var = new gy9(this, launchActivity);
        this.f = gy9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new xx9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final hy9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                hy9 hy9Var = this.b;
                switch (b) {
                    case 0:
                        ox9 ox9Var = hy9Var.Z;
                        if (hy9Var.g()) {
                            if (hy9Var.a0) {
                                hy9Var.a0 = false;
                                ul.r(ox9Var);
                                hy9Var.l(!hy9Var.W, true);
                                return;
                            }
                            hy9Var.a0 = true;
                            ul.f3(ox9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (hy9Var.T) {
                            hy9Var.k(!hy9Var.n0, true);
                            return;
                        } else {
                            hy9Var.m(true, true);
                            return;
                        }
                    case 1:
                        hy9Var.j();
                        hy9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = hy9Var.a;
                        hy9Var.j();
                        if (hy9Var.v0) {
                            if (hy9Var.g()) {
                                hy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (ul.Q1()) {
                                hy9Var.m(true, true);
                                return;
                            } else {
                                if (hy9Var.S == hy9Var.h()) {
                                    hy9Var.m(true, true);
                                }
                                if (hy9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        hy9Var.j();
                        td5.g1(hy9Var.getContext(), new ox9(hy9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new yx9(this));
        frameLayout.addView(textureView, n0f.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(ul.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, n0f.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(qo2.o(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, n0f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        gy9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{qo2.o(-16777216, 204), qo2.o(-16777216, 102), 0}));
        gy9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{qo2.o(-16777216, 204), qo2.o(-16777216, 102), 0}));
        gy9Var.addView(view2);
        ata ataVar = new ata(launchActivity, b83Var);
        this.F = ataVar;
        ataVar.setOccupyStatusBar(false);
        ataVar.setForceSkipTouches(true);
        ataVar.setTitleColor(-1);
        ataVar.setSubtitleColor(qo2.o(-1, 179));
        ataVar.d0(-1, false);
        ataVar.c0(qo2.o(-1, 42), false);
        ataVar.setBackButtonImage(2131231246);
        n35 n35Var = new n35();
        n35Var.a(-14933463);
        n35 n35Var2 = n35Var;
        if (Build.VERSION.SDK_INT >= 31) {
            ey9 ey9Var = new ey9(new am9(gy9Var, (byte) 11));
            this.s = ey9Var;
            n35Var2 = ey9Var;
        }
        ?? nm0Var = new nm0(n35Var2, n35Var2, n35Var2);
        t25Var.i(gy9Var);
        nm0Var.j = t25Var;
        nm0Var.k = true;
        wr wrVar = new wr(this, (byte) 6);
        rm0 rm0Var = new rm0(b83Var);
        rm0Var.e = new am9(wrVar, (byte) 12);
        rm0Var.d(0, 0);
        rm0Var.c(0, 0);
        rm0Var.b(0, 0);
        ataVar.a0 = nm0Var;
        ataVar.b0 = rm0Var;
        ataVar.B();
        jta jtaVar = new jta(launchActivity);
        this.K = jtaVar;
        jtaVar.setOnShownChanged(new en0((byte) 25));
        ataVar.setMenuOverlayProvider(new bh0(this, (byte) 6));
        gta D = ataVar.D();
        D.a(1, 2131232437).setContentDescription(fg6.M0(2131754803, null));
        boolean W = se2.W(chat);
        hta a = D.a(2, 2131231250);
        this.M = a;
        a.setContentDescription(fg6.M0(2131754834, null));
        this.N = a.e(9, 2131232211, fg6.M0(2131742931, null));
        if (W) {
            i = 2131743079;
        } else {
            i = 2131742978;
        }
        this.O = a.e(10, 2131232124, fg6.M0(i, null));
        this.P = a.e(11, 2131232439, fg6.M0(2131742942, null));
        if (W) {
            i2 = 2131743075;
        } else {
            i2 = 2131742974;
        }
        c8 e = a.e(12, 2131232095, fg6.M0(i2, null));
        this.Q = e;
        int w0 = svb.w0(svb.q7, b83Var);
        e.d(w0, w0);
        ataVar.setActionBarMenuOnItemClick(new ay9(this));
        gy9Var.addView(ataVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        wr wrVar2 = new wr(this, (byte) 6);
        rm0 rm0Var2 = new rm0(b83Var);
        rm0Var2.e = new am9(wrVar2, (byte) 12);
        rm0Var2.d(0, 0);
        rm0Var2.c(0, 0);
        rm0Var2.b(0, 0);
        mi2 mi2Var = new mi2(launchActivity, 2131232443, nm0Var, rm0Var2, fg6.M0(2131743031, null));
        this.H = mi2Var;
        mi2Var.setOnClickListener(new View.OnClickListener(this) {
            public final hy9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                hy9 hy9Var = this.b;
                switch (b) {
                    case 0:
                        ox9 ox9Var = hy9Var.Z;
                        if (hy9Var.g()) {
                            if (hy9Var.a0) {
                                hy9Var.a0 = false;
                                ul.r(ox9Var);
                                hy9Var.l(!hy9Var.W, true);
                                return;
                            }
                            hy9Var.a0 = true;
                            ul.f3(ox9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (hy9Var.T) {
                            hy9Var.k(!hy9Var.n0, true);
                            return;
                        } else {
                            hy9Var.m(true, true);
                            return;
                        }
                    case 1:
                        hy9Var.j();
                        hy9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = hy9Var.a;
                        hy9Var.j();
                        if (hy9Var.v0) {
                            if (hy9Var.g()) {
                                hy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (ul.Q1()) {
                                hy9Var.m(true, true);
                                return;
                            } else {
                                if (hy9Var.S == hy9Var.h()) {
                                    hy9Var.m(true, true);
                                }
                                if (hy9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        hy9Var.j();
                        td5.g1(hy9Var.getContext(), new ox9(hy9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        wr wrVar3 = new wr(this, (byte) 6);
        rm0 rm0Var3 = new rm0(b83Var);
        rm0Var3.e = new am9(wrVar3, (byte) 12);
        rm0Var3.d(0, 0);
        rm0Var3.c(0, 0);
        rm0Var3.b(0, 0);
        mi2 mi2Var2 = new mi2(launchActivity, 2131232831, nm0Var, rm0Var3, fg6.M0(2131742972, null));
        this.I = mi2Var2;
        mi2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final hy9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                hy9 hy9Var = this.b;
                switch (b) {
                    case 0:
                        ox9 ox9Var = hy9Var.Z;
                        if (hy9Var.g()) {
                            if (hy9Var.a0) {
                                hy9Var.a0 = false;
                                ul.r(ox9Var);
                                hy9Var.l(!hy9Var.W, true);
                                return;
                            }
                            hy9Var.a0 = true;
                            ul.f3(ox9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (hy9Var.T) {
                            hy9Var.k(!hy9Var.n0, true);
                            return;
                        } else {
                            hy9Var.m(true, true);
                            return;
                        }
                    case 1:
                        hy9Var.j();
                        hy9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = hy9Var.a;
                        hy9Var.j();
                        if (hy9Var.v0) {
                            if (hy9Var.g()) {
                                hy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (ul.Q1()) {
                                hy9Var.m(true, true);
                                return;
                            } else {
                                if (hy9Var.S == hy9Var.h()) {
                                    hy9Var.m(true, true);
                                }
                                if (hy9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        hy9Var.j();
                        td5.g1(hy9Var.getContext(), new ox9(hy9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        rx9 rx9Var = new rx9(qo2.o(qo2.k(svb.x0(null, svb.sh, false), -14933463), 191));
        rm0 rm0Var4 = new rm0(b83Var);
        rm0Var4.e = new am9(rx9Var, (byte) 12);
        rm0Var4.d(0, 0);
        rm0Var4.c(0, 0);
        rm0Var4.b(0, 0);
        mi2 mi2Var3 = new mi2(launchActivity, 2131232442, nm0Var, rm0Var4, fg6.M0(2131742958, null));
        mi2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final hy9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                hy9 hy9Var = this.b;
                switch (b) {
                    case 0:
                        ox9 ox9Var = hy9Var.Z;
                        if (hy9Var.g()) {
                            if (hy9Var.a0) {
                                hy9Var.a0 = false;
                                ul.r(ox9Var);
                                hy9Var.l(!hy9Var.W, true);
                                return;
                            }
                            hy9Var.a0 = true;
                            ul.f3(ox9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (hy9Var.T) {
                            hy9Var.k(!hy9Var.n0, true);
                            return;
                        } else {
                            hy9Var.m(true, true);
                            return;
                        }
                    case 1:
                        hy9Var.j();
                        hy9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = hy9Var.a;
                        hy9Var.j();
                        if (hy9Var.v0) {
                            if (hy9Var.g()) {
                                hy9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (ul.Q1()) {
                                hy9Var.m(true, true);
                                return;
                            } else {
                                if (hy9Var.S == hy9Var.h()) {
                                    hy9Var.m(true, true);
                                }
                                if (hy9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        hy9Var.j();
                        td5.g1(hy9Var.getContext(), new ox9(hy9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(mi2Var, n0f.o(104, 92));
        linearLayout.addView(mi2Var2, n0f.o(104, 92));
        linearLayout.addView(mi2Var3, n0f.o(104, 92));
        gy9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        gy9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        gy9Var.addView(jtaVar, new FrameLayout.LayoutParams(-1, -1));
        ux9 ux9Var = new ux9(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(gy9Var, ux9Var);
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

    public static void o(wd wdVar) {
        wdVar.m(svb.x0(null, svb.jh, false));
        wdVar.show();
        wdVar.r(svb.x0(null, svb.ch, false));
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
        ata ataVar = this.F;
        ataVar.setAlpha(f);
        ataVar.setVisibility(i);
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
        alertDialog$Builder.a.J = svb.eh;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(svb.T(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = svb.ch;
        editTextBoldCursor.setTextColor(svb.x0(null, i, false));
        editTextBoldCursor.setHintTextColor(svb.x0(null, svb.dh, false));
        editTextBoldCursor.setCursorColor(svb.x0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, ul.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, n0f.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = yt7.x2;
        qe2 qe2Var = this.c;
        if (i == i5) {
            if (qe2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (qe2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == yt7.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == qe2Var.c) {
                s();
            }
        } else if (i == yt7.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = se2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131743046;
                    } else {
                        i4 = 2131742913;
                    }
                    M0 = fg6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = f10.k(new StringBuilder(fg6.M0(2131751063, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131743072;
                    } else {
                        i3 = 2131742964;
                    }
                    M0 = fg6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                wd wdVar = c.a;
                wdVar.S = fg6.M0(2131742900, null);
                wdVar.U = M0;
                c.j(fg6.M0(2131747506, null), null);
                c.i(new sx9(this, (byte) 1));
                try {
                    o(wdVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == yt7.E2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        ul.r(this.q0);
        this.a0 = false;
        ul.r(this.Z);
        ul.r(this.M0);
        ul.r(this.N0);
        ul.r(this.O0);
        cy9 cy9Var = this.K0;
        if (cy9Var != null) {
            cy9Var.dismiss();
        }
        ox9 ox9Var = new ox9(this, (byte) 0);
        gy9 gy9Var = this.f;
        hy9 hy9Var = gy9Var.P;
        hy9Var.H0 = true;
        hy9Var.u();
        if (!hy9Var.T && gy9Var.getHeight() != 0) {
            gy9Var.a(gy9Var.getHeight() - hy9Var.e0, 250L, ox9Var);
        } else {
            gy9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(ox9Var).start();
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        ul.r(this.q0);
        this.a0 = false;
        ul.r(this.Z);
        ul.r(this.M0);
        ul.r(this.N0);
        ul.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        yt7.f(i).n(this, yt7.x2);
        yt7.f(i2).n(this, yt7.O0);
        yt7.f(i2).n(this, yt7.V);
        yt7.e().n(this, yt7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        ox9 ox9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(ox9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        td5.p5 = false;
        yt7.e().k(yt7.G2, new Object[0]);
        af5.k(launchActivity);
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
        qh7 s1 = qh7.s1(i);
        String K = se2.K(this.d, false);
        if (se2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                o = null;
            } else {
                o = ez6.o(s1.P2, "/", K, new StringBuilder());
            }
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            qe2 qe2Var = this.c;
            exportgroupcallinvite.call = qe2Var.h(qe2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new iq7(this, o, (byte) 18));
        } else if (!TextUtils.isEmpty(K)) {
            i(ez6.o(s1.P2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull N0 = s1.N0(this.d.id);
            if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(N0.exported_invite.link, true);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = qh7.l1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new iq7(this, N0, (byte) 19));
        }
    }

    public final boolean g() {
        if (this.T) {
            if (ul.Q1() || this.S == h()) {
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
                if (se2.W(this.d)) {
                    i = 2131743074;
                } else {
                    i = 2131742966;
                }
                str2 = fg6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            cy9 cy9Var = new cy9(this, getContext(), str2, str);
            this.K0 = cy9Var;
            cy9Var.j2 = new cp8(this, (byte) 11);
            cy9Var.setOnDismissListener(new sx9(this, (byte) 0));
            this.K0.show();
        }
    }

    public final void j() {
        ox9 ox9Var = this.q0;
        ul.r(ox9Var);
        if (this.T && this.n0 && !this.J0) {
            ul.f3(ox9Var, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy9.k(boolean, boolean):void");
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
                this.Y.setInterpolator(n63.f);
                this.Y.addUpdateListener(new qx9(this, (byte) 2));
                this.Y.addListener(new by9(this, (byte) 0));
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
        ul.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        gy9 gy9Var = this.f;
        gy9Var.i();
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
        if (z2 && gy9Var.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(n63.f);
            this.V.addUpdateListener(new qx9(this, (byte) 0));
            this.V.addListener(new by9(this, (byte) 1));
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
        this.F.h0();
        lm0 lm0Var = (lm0) this.H.c;
        lm0Var.updateColors();
        lm0Var.invalidateSelf();
        lm0 lm0Var2 = (lm0) this.I.c;
        lm0Var2.updateColors();
        lm0Var2.invalidateSelf();
        u();
        a(this.o0);
        gy9 gy9Var = this.f;
        gy9Var.requestLayout();
        gy9Var.invalidate();
    }

    @Override
    public final void onBackPressed() {
        jta jtaVar = this.K;
        if (jtaVar.I) {
            jtaVar.a(true);
        } else if (this.T) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        xbf abdVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        gy9 gy9Var = this.f;
        setContentView(gy9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = j21.a;
        attributes.flags = i | (-2147278464);
        ul.h2();
        ul.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        gy9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        tbf.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.m0 = z2;
        cp8 cp8Var = new cp8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            abdVar = new cbd(window, cp8Var);
        } else if (i3 >= 30) {
            abdVar = new cbd(window, cp8Var);
        } else if (i3 >= 26) {
            abdVar = new abd(window, cp8Var);
        } else {
            abdVar = new abd(window, cp8Var);
        }
        abdVar.b();
        abdVar.d();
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
            this.y0.addUpdateListener(new qx9(this, (byte) 3));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        qe2 qe2Var = this.c;
        boolean z = qe2Var.w;
        c8 c8Var = this.P;
        if (z) {
            c8Var.setSubtext(ul.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - qe2Var.b.record_start_date, false, false));
            ul.f3(this.O0, 1000L);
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
            i = 2131232833;
        } else {
            i = 2131232831;
        }
        if (!this.v0) {
            i2 = 2131742986;
        } else if (g) {
            i2 = 2131742954;
        } else {
            i2 = 2131742972;
        }
        String M0 = fg6.M0(i2, null);
        mi2 mi2Var = this.I;
        ((ImageView) mi2Var.b).setImageResource(i);
        ((TextView) mi2Var.d).setText(M0);
        mi2Var.setContentDescription(M0);
        boolean z = this.v0;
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
        qh7 s1 = qh7.s1(this.b.a);
        qe2 qe2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(qe2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (!TextUtils.isEmpty(qe2Var.b.title)) {
            str = qe2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        ata ataVar = this.F;
        if (!TextUtils.equals(ataVar.getTitle(), str)) {
            ataVar.setTitle(str);
        }
        if (ataVar.getTitleTextView() != null && (ataVar.getTitleTextView().getRightDrawable() == null || this.w0 != qe2Var.w)) {
            this.w0 = qe2Var.w;
            ataVar.getTitleTextView().i(null);
            ataVar.getTitleTextView().i(this.L);
        }
        boolean z2 = false;
        ataVar.setSubtitle(fg6.G(qe2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = se2.w(14, this.d);
        if (!se2.t0(this.d) && !se2.y(3, this.d)) {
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
        if (qe2Var.w) {
            i5 = 2131742917;
        } else {
            i5 = 2131742942;
        }
        c8Var.setText(fg6.M0(i5, null));
        if (se2.t0(this.d) || (se2.N(this.d) && se2.w(3, this.d))) {
            z2 = true;
        }
        mi2 mi2Var = this.H;
        ((ImageView) mi2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        mi2Var.setAlpha(f);
        ul.r(this.O0);
        q();
        p();
    }

    @Override
    public final void show() {
        gl8 gl8Var;
        super.show();
        k5 k5Var = this.b;
        yt7.f(k5Var.a).a(this, yt7.x2);
        yt7.f(k5Var.a).a(this, yt7.O0);
        yt7.f(k5Var.a).a(this, yt7.V);
        yt7.e().a(this, yt7.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        my9 my9Var = my9.w;
        if (my9Var != null && (gl8Var = my9Var.a) != null && gl8Var.g()) {
            my9 my9Var2 = my9.w;
            if (my9Var2.a != null) {
                el8 el8Var = my9Var2.e;
                my9Var2.e = null;
                my9Var2.b.a = null;
                my9Var2.a.a(new iy9(my9Var2, el8Var, (byte) 0));
                ul.e3(new hl6((byte) 22));
            }
        }
        td5.p5 = true;
        yt7.e().k(yt7.G2, new Object[0]);
        af5.k(this.a);
        this.f.O = true;
        v();
        s();
        ul.f3(this.M0, 15000L);
        ul.f3(this.N0, 2000L);
    }

    public final void t() {
        xbf abdVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        cp8 cp8Var = new cp8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            abdVar = new cbd(window, cp8Var);
        } else if (i >= 30) {
            abdVar = new cbd(window, cp8Var);
        } else if (i >= 26) {
            abdVar = new abd(window, cp8Var);
        } else {
            abdVar = new abd(window, cp8Var);
        }
        if (!this.T && this.m0 && this.f.g() > this.R.b / 2) {
            z = true;
        } else {
            z = false;
        }
        abdVar.c(z);
        if (g() && !this.n0) {
            abdVar.a();
        } else {
            abdVar.e();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.J0 && !this.H0) {
            gy9 gy9Var = this.f;
            if (gy9Var.isShown() && gy9Var.getAlpha() >= 1.0f && gy9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || gy9Var.g() <= 0)) {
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
