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
public final class ow9 extends Dialog implements as7, VoIPService.StateListener {
    public static ow9 Q0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final View E;
    public int E0;
    public final bra F;
    public long F0;
    public final LinearLayout G;
    public boolean G0;
    public final ii2 H;
    public boolean H0;
    public final ii2 I;
    public boolean I0;
    public final UndoView J;
    public boolean J0;
    public final kra K;
    public jw9 K0;
    public final a03 L;
    public final vv9 L0;
    public final ira M;
    public final vv9 M0;
    public final a8 N;
    public final vv9 N0;
    public final a8 O;
    public final vv9 O0;
    public final a8 P;
    public final dw9 P0;
    public final a8 Q;
    public gu5 R;
    public boolean S;
    public boolean T;
    public float U;
    public ValueAnimator V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public final vv9 Z;
    public final LaunchActivity a;
    public boolean a0;
    public final k5 b;
    public float b0;
    public final me2 c;
    public float c0;
    public TLRPC.Chat d;
    public int d0;
    public final x73 e;
    public int e0;
    public final nw9 f;
    public int f0;
    public int g0;
    public final FrameLayout h;
    public int h0;
    public float i0;
    public float j0;
    public ValueAnimator k0;
    public nva l0;
    public boolean m0;
    public final TextureView n;
    public boolean n0;
    public float o0;
    public ValueAnimator p0;
    public final vv9 q0;
    public final f25 r;
    public Surface r0;
    public final lw9 s;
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

    public ow9(LaunchActivity launchActivity, k5 k5Var, me2 me2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        boolean z;
        float f;
        x73 x73Var = new x73();
        this.e = x73Var;
        f25 f25Var = new f25();
        this.r = f25Var;
        this.L = new a03(this);
        this.R = gu5.e;
        this.Z = new vv9(this, (byte) 6);
        this.h0 = pl.M(5.0f);
        this.n0 = true;
        this.o0 = 1.0f;
        this.q0 = new vv9(this, (byte) 7);
        this.F0 = -1L;
        this.L0 = new vv9(this, (byte) 1);
        this.M0 = new vv9(this, (byte) 2);
        this.N0 = new vv9(this, (byte) 3);
        this.O0 = new vv9(this, (byte) 4);
        this.P0 = new dw9(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = me2Var;
        this.d = chat;
        ArrayList arrayList = me2Var.f;
        if (!arrayList.isEmpty() && ((ne2) arrayList.get(0)).c > 0.0f) {
            this.t0 = ((ne2) arrayList.get(0)).c;
        }
        nw9 nw9Var = new nw9(this, launchActivity);
        this.f = nw9Var;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new ew9(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ow9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                ow9 ow9Var = this.b;
                switch (b) {
                    case 0:
                        vv9 vv9Var = ow9Var.Z;
                        if (ow9Var.g()) {
                            if (ow9Var.a0) {
                                ow9Var.a0 = false;
                                pl.r(vv9Var);
                                ow9Var.l(!ow9Var.W, true);
                                return;
                            }
                            ow9Var.a0 = true;
                            pl.f3(vv9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ow9Var.T) {
                            ow9Var.k(!ow9Var.n0, true);
                            return;
                        } else {
                            ow9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ow9Var.j();
                        ow9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ow9Var.a;
                        ow9Var.j();
                        if (ow9Var.v0) {
                            if (ow9Var.g()) {
                                ow9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pl.Q1()) {
                                ow9Var.m(true, true);
                                return;
                            } else {
                                if (ow9Var.S == ow9Var.h()) {
                                    ow9Var.m(true, true);
                                }
                                if (ow9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ow9Var.j();
                        fd5.g1(ow9Var.getContext(), new vv9(ow9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new fw9(this));
        frameLayout.addView(textureView, sye.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(pl.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, sye.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(mo2.o(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, sye.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        nw9Var.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{mo2.o(-16777216, 204), mo2.o(-16777216, 102), 0}));
        nw9Var.addView(view);
        View view2 = new View(launchActivity);
        this.E = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mo2.o(-16777216, 204), mo2.o(-16777216, 102), 0}));
        nw9Var.addView(view2);
        bra braVar = new bra(launchActivity, x73Var);
        this.F = braVar;
        braVar.setOccupyStatusBar(false);
        braVar.setForceSkipTouches(true);
        braVar.setTitleColor(-1);
        braVar.setSubtitleColor(mo2.o(-1, 179));
        braVar.c0(-1, false);
        braVar.b0(mo2.o(-1, 42), false);
        braVar.setBackButtonImage(2131231246);
        z25 z25Var = new z25();
        z25Var.a(-14933463);
        z25 z25Var2 = z25Var;
        if (Build.VERSION.SDK_INT >= 31) {
            lw9 lw9Var = new lw9(new jk9(nw9Var, (byte) 11));
            this.s = lw9Var;
            z25Var2 = lw9Var;
        }
        ?? jm0Var = new jm0(z25Var2, z25Var2, z25Var2);
        f25Var.i(nw9Var);
        jm0Var.j = f25Var;
        jm0Var.k = true;
        rr rrVar = new rr(this, (byte) 6);
        mm0 mm0Var = new mm0(x73Var);
        mm0Var.e = new jk9(rrVar, (byte) 12);
        mm0Var.f(0, 0);
        mm0Var.e(0, 0);
        mm0Var.d(0, 0);
        braVar.a0 = jm0Var;
        braVar.b0 = mm0Var;
        braVar.A();
        kra kraVar = new kra(launchActivity);
        this.K = kraVar;
        kraVar.setOnShownChanged(new zm0((byte) 25));
        braVar.setMenuOverlayProvider(new wg0(this, (byte) 6));
        hra C = braVar.C();
        C.a(1, 2131232437).setContentDescription(qf6.M0(2131754803, null));
        boolean W = oe2.W(chat);
        ira a = C.a(2, 2131231250);
        this.M = a;
        a.setContentDescription(qf6.M0(2131754834, null));
        this.N = a.e(9, 2131232211, qf6.M0(2131742973, null));
        if (W) {
            i = 2131743121;
        } else {
            i = 2131743020;
        }
        this.O = a.e(10, 2131232124, qf6.M0(i, null));
        this.P = a.e(11, 2131232439, qf6.M0(2131742984, null));
        if (W) {
            i2 = 2131743117;
        } else {
            i2 = 2131743016;
        }
        a8 e = a.e(12, 2131232095, qf6.M0(i2, null));
        this.Q = e;
        int v0 = wtb.v0(wtb.q7, x73Var);
        e.d(v0, v0);
        braVar.setActionBarMenuOnItemClick(new hw9(this));
        nw9Var.addView(braVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.G = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        rr rrVar2 = new rr(this, (byte) 6);
        mm0 mm0Var2 = new mm0(x73Var);
        mm0Var2.e = new jk9(rrVar2, (byte) 12);
        mm0Var2.f(0, 0);
        mm0Var2.e(0, 0);
        mm0Var2.d(0, 0);
        ii2 ii2Var = new ii2(launchActivity, 2131232443, jm0Var, mm0Var2, qf6.M0(2131743073, null));
        this.H = ii2Var;
        ii2Var.setOnClickListener(new View.OnClickListener(this) {
            public final ow9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                ow9 ow9Var = this.b;
                switch (b) {
                    case 0:
                        vv9 vv9Var = ow9Var.Z;
                        if (ow9Var.g()) {
                            if (ow9Var.a0) {
                                ow9Var.a0 = false;
                                pl.r(vv9Var);
                                ow9Var.l(!ow9Var.W, true);
                                return;
                            }
                            ow9Var.a0 = true;
                            pl.f3(vv9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ow9Var.T) {
                            ow9Var.k(!ow9Var.n0, true);
                            return;
                        } else {
                            ow9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ow9Var.j();
                        ow9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ow9Var.a;
                        ow9Var.j();
                        if (ow9Var.v0) {
                            if (ow9Var.g()) {
                                ow9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pl.Q1()) {
                                ow9Var.m(true, true);
                                return;
                            } else {
                                if (ow9Var.S == ow9Var.h()) {
                                    ow9Var.m(true, true);
                                }
                                if (ow9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ow9Var.j();
                        fd5.g1(ow9Var.getContext(), new vv9(ow9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        rr rrVar3 = new rr(this, (byte) 6);
        mm0 mm0Var3 = new mm0(x73Var);
        mm0Var3.e = new jk9(rrVar3, (byte) 12);
        mm0Var3.f(0, 0);
        mm0Var3.e(0, 0);
        mm0Var3.d(0, 0);
        ii2 ii2Var2 = new ii2(launchActivity, 2131232827, jm0Var, mm0Var3, qf6.M0(2131743014, null));
        this.I = ii2Var2;
        ii2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ow9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                ow9 ow9Var = this.b;
                switch (b) {
                    case 0:
                        vv9 vv9Var = ow9Var.Z;
                        if (ow9Var.g()) {
                            if (ow9Var.a0) {
                                ow9Var.a0 = false;
                                pl.r(vv9Var);
                                ow9Var.l(!ow9Var.W, true);
                                return;
                            }
                            ow9Var.a0 = true;
                            pl.f3(vv9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ow9Var.T) {
                            ow9Var.k(!ow9Var.n0, true);
                            return;
                        } else {
                            ow9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ow9Var.j();
                        ow9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ow9Var.a;
                        ow9Var.j();
                        if (ow9Var.v0) {
                            if (ow9Var.g()) {
                                ow9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pl.Q1()) {
                                ow9Var.m(true, true);
                                return;
                            } else {
                                if (ow9Var.S == ow9Var.h()) {
                                    ow9Var.m(true, true);
                                }
                                if (ow9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ow9Var.j();
                        fd5.g1(ow9Var.getContext(), new vv9(ow9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        yv9 yv9Var = new yv9(mo2.o(mo2.k(wtb.w0(null, wtb.uh, false), -14933463), 191));
        mm0 mm0Var4 = new mm0(x73Var);
        mm0Var4.e = new jk9(yv9Var, (byte) 12);
        mm0Var4.f(0, 0);
        mm0Var4.e(0, 0);
        mm0Var4.d(0, 0);
        ii2 ii2Var3 = new ii2(launchActivity, 2131232442, jm0Var, mm0Var4, qf6.M0(2131743000, null));
        ii2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final ow9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                ow9 ow9Var = this.b;
                switch (b) {
                    case 0:
                        vv9 vv9Var = ow9Var.Z;
                        if (ow9Var.g()) {
                            if (ow9Var.a0) {
                                ow9Var.a0 = false;
                                pl.r(vv9Var);
                                ow9Var.l(!ow9Var.W, true);
                                return;
                            }
                            ow9Var.a0 = true;
                            pl.f3(vv9Var, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (ow9Var.T) {
                            ow9Var.k(!ow9Var.n0, true);
                            return;
                        } else {
                            ow9Var.m(true, true);
                            return;
                        }
                    case 1:
                        ow9Var.j();
                        ow9Var.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = ow9Var.a;
                        ow9Var.j();
                        if (ow9Var.v0) {
                            if (ow9Var.g()) {
                                ow9Var.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (pl.Q1()) {
                                ow9Var.m(true, true);
                                return;
                            } else {
                                if (ow9Var.S == ow9Var.h()) {
                                    ow9Var.m(true, true);
                                }
                                if (ow9Var.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        ow9Var.j();
                        fd5.g1(ow9Var.getContext(), new vv9(ow9Var, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(ii2Var, sye.o(104, 92));
        linearLayout.addView(ii2Var2, sye.o(104, 92));
        linearLayout.addView(ii2Var3, sye.o(104, 92));
        nw9Var.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.J = undoView;
        nw9Var.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        nw9Var.addView(kraVar, new FrameLayout.LayoutParams(-1, -1));
        bw9 bw9Var = new bw9(this);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(nw9Var, bw9Var);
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

    public static void o(qd qdVar) {
        qdVar.j(wtb.w0(null, wtb.lh, false));
        qdVar.show();
        qdVar.o(wtb.w0(null, wtb.eh, false));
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
        bra braVar = this.F;
        braVar.setAlpha(f);
        braVar.setVisibility(i);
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
        alertDialog$Builder.a.J = wtb.gh;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(wtb.T(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = wtb.eh;
        editTextBoldCursor.setTextColor(wtb.w0(null, i, false));
        editTextBoldCursor.setHintTextColor(wtb.w0(null, wtb.fh, false));
        editTextBoldCursor.setCursorColor(wtb.w0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, sye.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = es7.v2;
        me2 me2Var = this.c;
        if (i == i5) {
            if (me2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (me2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == es7.T) {
            if (((TLRPC.ChatFull) objArr[0]).id == me2Var.c) {
                s();
            }
        } else if (i == es7.M0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = oe2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131743088;
                    } else {
                        i4 = 2131742955;
                    }
                    M0 = qf6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = a10.k(new StringBuilder(qf6.M0(2131751062, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131743114;
                    } else {
                        i3 = 2131743006;
                    }
                    M0 = qf6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                qd qdVar = c.a;
                qdVar.S = qf6.M0(2131742942, null);
                qdVar.U = M0;
                c.j(qf6.M0(2131747545, null), null);
                c.i(new zv9(this, (byte) 1));
                try {
                    o(qdVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == es7.C2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.J0) {
            return;
        }
        this.J0 = true;
        pl.r(this.q0);
        this.a0 = false;
        pl.r(this.Z);
        pl.r(this.M0);
        pl.r(this.N0);
        pl.r(this.O0);
        jw9 jw9Var = this.K0;
        if (jw9Var != null) {
            jw9Var.dismiss();
        }
        vv9 vv9Var = new vv9(this, (byte) 0);
        nw9 nw9Var = this.f;
        ow9 ow9Var = nw9Var.P;
        ow9Var.H0 = true;
        ow9Var.u();
        if (!ow9Var.T && nw9Var.getHeight() != 0) {
            nw9Var.a(nw9Var.getHeight() - ow9Var.e0, 250L, vv9Var);
        } else {
            nw9Var.animate().alpha(0.0f).setDuration(150L).withEndAction(vv9Var).start();
        }
    }

    public final void e() {
        this.K.a(false);
        this.r.i(null);
        this.J0 = true;
        pl.r(this.q0);
        this.a0 = false;
        pl.r(this.Z);
        pl.r(this.M0);
        pl.r(this.N0);
        pl.r(this.O0);
        if (Q0 == this) {
            Q0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        es7.f(i).n(this, es7.v2);
        es7.f(i2).n(this, es7.M0);
        es7.f(i2).n(this, es7.T);
        es7.e().n(this, es7.C2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        vv9 vv9Var = this.L0;
        LaunchActivity launchActivity = this.a;
        launchActivity.a1.remove(vv9Var);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        fd5.p5 = false;
        es7.e().k(es7.E2, new Object[0]);
        ne5.k(launchActivity);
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
        ah7 s1 = ah7.s1(i);
        String K = oe2.K(this.d, false);
        if (oe2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                o = null;
            } else {
                o = x07.o(s1.P2, "/", K, new StringBuilder());
            }
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            me2 me2Var = this.c;
            exportgroupcallinvite.call = me2Var.h(me2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new rp7(this, o, (byte) 18));
        } else if (!TextUtils.isEmpty(K)) {
            i(x07.o(s1.P2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull N0 = s1.N0(this.d.id);
            if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(N0.exported_invite.link, true);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = ah7.l1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new rp7(this, N0, (byte) 19));
        }
    }

    public final boolean g() {
        if (this.T) {
            if (pl.Q1() || this.S == h()) {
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
                if (oe2.W(this.d)) {
                    i = 2131743116;
                } else {
                    i = 2131743008;
                }
                str2 = qf6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            jw9 jw9Var = new jw9(this, getContext(), str2, str);
            this.K0 = jw9Var;
            jw9Var.j2 = new yt8(this, (byte) 11);
            jw9Var.setOnDismissListener(new zv9(this, (byte) 0));
            this.K0.show();
        }
    }

    public final void j() {
        vv9 vv9Var = this.q0;
        pl.r(vv9Var);
        if (this.T && this.n0 && !this.J0) {
            pl.f3(vv9Var, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow9.k(boolean, boolean):void");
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
                this.Y.setInterpolator(k63.f);
                this.Y.addUpdateListener(new xv9(this, (byte) 2));
                this.Y.addListener(new iw9(this, (byte) 0));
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
        pl.r(this.Z);
        if (!z) {
            l(false, z2);
        }
        nw9 nw9Var = this.f;
        nw9Var.i();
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
        if (z2 && nw9Var.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U, f);
            this.V = ofFloat;
            ofFloat.setDuration(250L);
            this.V.setInterpolator(k63.f);
            this.V.addUpdateListener(new xv9(this, (byte) 0));
            this.V.addListener(new iw9(this, (byte) 1));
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
        hm0 hm0Var = (hm0) this.H.c;
        hm0Var.updateColors();
        hm0Var.invalidateSelf();
        hm0 hm0Var2 = (hm0) this.I.c;
        hm0Var2.updateColors();
        hm0Var2.invalidateSelf();
        u();
        a(this.o0);
        nw9 nw9Var = this.f;
        nw9Var.requestLayout();
        nw9Var.invalidate();
    }

    @Override
    public final void onBackPressed() {
        kra kraVar = this.K;
        if (kraVar.I) {
            kraVar.a(true);
        } else if (this.T) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        y9f e9dVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        nw9 nw9Var = this.f;
        setContentView(nw9Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = e21.a;
        attributes.flags = i | (-2147278464);
        pl.h2();
        pl.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        nw9Var.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        v9f.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.m0 = z2;
        yt8 yt8Var = new yt8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            e9dVar = new g9d(window, yt8Var);
        } else if (i3 >= 30) {
            e9dVar = new g9d(window, yt8Var);
        } else if (i3 >= 26) {
            e9dVar = new e9d(window, yt8Var);
        } else {
            e9dVar = new e9d(window, yt8Var);
        }
        e9dVar.b();
        e9dVar.d();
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
            this.y0.addUpdateListener(new xv9(this, (byte) 3));
            this.y0.start();
        }
        r();
    }

    public final void q() {
        if (this.J0) {
            return;
        }
        me2 me2Var = this.c;
        boolean z = me2Var.w;
        a8 a8Var = this.P;
        if (z) {
            a8Var.setSubtext(pl.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - me2Var.b.record_start_date, false, false));
            pl.f3(this.O0, 1000L);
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
            i = 2131232829;
        } else {
            i = 2131232827;
        }
        if (!this.v0) {
            i2 = 2131743028;
        } else if (g) {
            i2 = 2131742996;
        } else {
            i2 = 2131743014;
        }
        String M0 = qf6.M0(i2, null);
        ii2 ii2Var = this.I;
        ((ImageView) ii2Var.b).setImageResource(i);
        ((TextView) ii2Var.d).setText(M0);
        ii2Var.setContentDescription(M0);
        boolean z = this.v0;
        ((ImageView) ii2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        ii2Var.setAlpha(f);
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
        ah7 s1 = ah7.s1(this.b.a);
        me2 me2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(me2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (!TextUtils.isEmpty(me2Var.b.title)) {
            str = me2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        bra braVar = this.F;
        if (!TextUtils.equals(braVar.getTitle(), str)) {
            braVar.setTitle(str);
        }
        if (braVar.getTitleTextView() != null && (braVar.getTitleTextView().getRightDrawable() == null || this.w0 != me2Var.w)) {
            this.w0 = me2Var.w;
            braVar.getTitleTextView().i(null);
            braVar.getTitleTextView().i(this.L);
        }
        boolean z2 = false;
        braVar.setSubtitle(qf6.G(me2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = oe2.w(14, this.d);
        if (!oe2.t0(this.d) && !oe2.y(3, this.d)) {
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
        if (me2Var.w) {
            i5 = 2131742959;
        } else {
            i5 = 2131742984;
        }
        a8Var.setText(qf6.M0(i5, null));
        if (oe2.t0(this.d) || (oe2.N(this.d) && oe2.w(3, this.d))) {
            z2 = true;
        }
        ii2 ii2Var = this.H;
        ((ImageView) ii2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        ii2Var.setAlpha(f);
        pl.r(this.O0);
        q();
        p();
    }

    @Override
    public final void show() {
        sj8 sj8Var;
        super.show();
        k5 k5Var = this.b;
        es7.f(k5Var.a).a(this, es7.v2);
        es7.f(k5Var.a).a(this, es7.M0);
        es7.f(k5Var.a).a(this, es7.T);
        es7.e().a(this, es7.C2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.a1.add(this.L0);
        tw9 tw9Var = tw9.w;
        if (tw9Var != null && (sj8Var = tw9Var.a) != null && sj8Var.g()) {
            tw9 tw9Var2 = tw9.w;
            if (tw9Var2.a != null) {
                pj8 pj8Var = tw9Var2.e;
                tw9Var2.e = null;
                tw9Var2.b.a = null;
                tw9Var2.a.a(new pw9(tw9Var2, pj8Var, (byte) 0));
                pl.e3(new sk6((byte) 22));
            }
        }
        fd5.p5 = true;
        es7.e().k(es7.E2, new Object[0]);
        ne5.k(this.a);
        this.f.O = true;
        v();
        s();
        pl.f3(this.M0, 15000L);
        pl.f3(this.N0, 2000L);
    }

    public final void t() {
        y9f e9dVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        yt8 yt8Var = new yt8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            e9dVar = new g9d(window, yt8Var);
        } else if (i >= 30) {
            e9dVar = new g9d(window, yt8Var);
        } else if (i >= 26) {
            e9dVar = new e9d(window, yt8Var);
        } else {
            e9dVar = new e9d(window, yt8Var);
        }
        if (!this.T && this.m0 && this.f.g() > this.R.b / 2) {
            z = true;
        } else {
            z = false;
        }
        e9dVar.c(z);
        if (g() && !this.n0) {
            e9dVar.a();
        } else {
            e9dVar.e();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.J0 && !this.H0) {
            nw9 nw9Var = this.f;
            if (nw9Var.isShown() && nw9Var.getAlpha() >= 1.0f && nw9Var.getTranslationY() == 0.0f && (this.U >= 1.0f || nw9Var.g() <= 0)) {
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
