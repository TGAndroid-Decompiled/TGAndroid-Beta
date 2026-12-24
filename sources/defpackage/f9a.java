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
import org.telegram.tlgen.TLMethod_messages_exportChatInvite;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class f9a extends Dialog implements f38, VoIPService.StateListener {
    public static f9a T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final v4b I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final il2 K;
    public boolean K0;
    public final il2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final e5b N;
    public a9a N0;
    public final a33 O;
    public final m8a O0;
    public final c5b P;
    public final m8a P0;
    public final c8 Q;
    public final m8a Q0;
    public final c8 R;
    public final m8a R0;
    public final c8 S;
    public final u8a S0;
    public final c8 T;
    public b36 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final k5 b;
    public ValueAnimator b0;
    public final fh2 c;
    public final m8a c0;
    public TLRPC.Chat d;
    public boolean d0;
    public final cb3 e;
    public float e0;
    public final e9a f;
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
    public g9b o0;
    public boolean p0;
    public boolean q0;
    public final ka5 r;
    public float r0;
    public final c9a s;
    public ValueAnimator s0;
    public final m8a t0;
    public Surface u0;
    public boolean v0;
    public final RadialProgressView w;
    public float w0;
    public final TextView x;
    public boolean x0;
    public final View y;
    public boolean y0;
    public boolean z0;

    public f9a(LaunchActivity launchActivity, k5 k5Var, fh2 fh2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        float f;
        cb3 cb3Var = new cb3();
        this.e = cb3Var;
        ka5 ka5Var = new ka5();
        this.r = ka5Var;
        this.O = new a33(this);
        this.U = b36.e;
        this.c0 = new m8a(this, (byte) 6);
        this.k0 = cn.M(5.0f);
        boolean z = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new m8a(this, (byte) 7);
        this.I0 = -1L;
        this.O0 = new m8a(this, (byte) 1);
        this.P0 = new m8a(this, (byte) 2);
        this.Q0 = new m8a(this, (byte) 3);
        this.R0 = new m8a(this, (byte) 4);
        this.S0 = new u8a(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = fh2Var;
        this.d = chat;
        ArrayList arrayList = fh2Var.f;
        if (!arrayList.isEmpty() && ((gh2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((gh2) arrayList.get(0)).c;
        }
        e9a e9aVar = new e9a(this, launchActivity);
        this.f = e9aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new v8a(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final f9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                f9a f9aVar = this.b;
                switch (b) {
                    case 0:
                        m8a m8aVar = f9aVar.c0;
                        if (f9aVar.g()) {
                            if (f9aVar.d0) {
                                f9aVar.d0 = false;
                                cn.r(m8aVar);
                                f9aVar.l(!f9aVar.Z, true);
                                return;
                            }
                            f9aVar.d0 = true;
                            cn.h3(m8aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (f9aVar.W) {
                            f9aVar.k(!f9aVar.q0, true);
                            return;
                        } else {
                            f9aVar.m(true, true);
                            return;
                        }
                    case 1:
                        f9aVar.j();
                        f9aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = f9aVar.a;
                        f9aVar.j();
                        if (f9aVar.y0) {
                            if (f9aVar.g()) {
                                f9aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cn.S1()) {
                                f9aVar.m(true, true);
                                return;
                            } else {
                                if (f9aVar.V == f9aVar.h()) {
                                    f9aVar.m(true, true);
                                }
                                if (f9aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        f9aVar.j();
                        yl5.h1(f9aVar.getContext(), new m8a(f9aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new w8a(this));
        frameLayout.addView(textureView, mgf.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(cn.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, mgf.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(or2.p(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, mgf.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        e9aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{or2.p(-16777216, 204), or2.p(-16777216, 102), 0}));
        e9aVar.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{or2.p(-16777216, 204), or2.p(-16777216, 102), 0}));
        e9aVar.addView(view2);
        v4b v4bVar = new v4b(launchActivity, cb3Var);
        this.I = v4bVar;
        v4bVar.setOccupyStatusBar(false);
        v4bVar.setForceSkipTouches(true);
        v4bVar.setTitleColor(-1);
        v4bVar.setSubtitleColor(or2.p(-1, 179));
        v4bVar.c0(-1, false);
        v4bVar.b0(or2.p(-1, 42), false);
        v4bVar.setBackButtonImage(2131231249);
        hb5 hb5Var = new hb5();
        hb5Var.a(-14933463);
        hb5 hb5Var2 = hb5Var;
        if (Build.VERSION.SDK_INT >= 31) {
            c9a c9aVar = new c9a(new jk9(e9aVar, (byte) 16));
            this.s = c9aVar;
            hb5Var2 = c9aVar;
        }
        ?? ko0Var = new ko0(hb5Var2, hb5Var2, hb5Var2);
        ka5Var.i(e9aVar);
        ko0Var.j = ka5Var;
        ko0Var.k = true;
        b79 b79Var = new b79(this, (byte) 1);
        no0 no0Var = new no0(cb3Var);
        no0Var.e = new jk9(b79Var, (byte) 17);
        no0Var.f(0, 0);
        no0Var.e(0, 0);
        no0Var.d(0, 0);
        v4bVar.d0 = ko0Var;
        v4bVar.e0 = no0Var;
        v4bVar.C();
        e5b e5bVar = new e5b(launchActivity);
        this.N = e5bVar;
        e5bVar.setOnShownChanged(new ap0((byte) 24));
        v4bVar.setMenuOverlayProvider(new si0(this, (byte) 6));
        b5b E = v4bVar.E();
        E.a(1, 2131232444).setContentDescription(xo6.M0(2131754803, null));
        boolean W = hh2.W(chat);
        c5b a = E.a(2, 2131231253);
        this.P = a;
        a.setContentDescription(xo6.M0(2131754834, null));
        this.Q = a.e(9, 2131232218, xo6.M0(2131742779, null));
        if (W) {
            i = 2131742927;
        } else {
            i = 2131742826;
        }
        this.R = a.e(10, 2131232131, xo6.M0(i, null));
        this.S = a.e(11, 2131232446, xo6.M0(2131742790, null));
        if (W) {
            i2 = 2131742923;
        } else {
            i2 = 2131742822;
        }
        c8 e = a.e(12, 2131232102, xo6.M0(i2, null));
        this.T = e;
        int u0 = l8c.u0(l8c.k7, cb3Var);
        e.d(u0, u0);
        v4bVar.setActionBarMenuOnItemClick(new y8a(this));
        e9aVar.addView(v4bVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        b79 b79Var2 = new b79(this, (byte) 1);
        no0 no0Var2 = new no0(cb3Var);
        no0Var2.e = new jk9(b79Var2, (byte) 17);
        no0Var2.f(0, 0);
        no0Var2.e(0, 0);
        no0Var2.d(0, 0);
        il2 il2Var = new il2(launchActivity, 2131232450, ko0Var, no0Var2, xo6.M0(2131742879, null));
        this.K = il2Var;
        il2Var.setOnClickListener(new View.OnClickListener(this) {
            public final f9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                f9a f9aVar = this.b;
                switch (b) {
                    case 0:
                        m8a m8aVar = f9aVar.c0;
                        if (f9aVar.g()) {
                            if (f9aVar.d0) {
                                f9aVar.d0 = false;
                                cn.r(m8aVar);
                                f9aVar.l(!f9aVar.Z, true);
                                return;
                            }
                            f9aVar.d0 = true;
                            cn.h3(m8aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (f9aVar.W) {
                            f9aVar.k(!f9aVar.q0, true);
                            return;
                        } else {
                            f9aVar.m(true, true);
                            return;
                        }
                    case 1:
                        f9aVar.j();
                        f9aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = f9aVar.a;
                        f9aVar.j();
                        if (f9aVar.y0) {
                            if (f9aVar.g()) {
                                f9aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cn.S1()) {
                                f9aVar.m(true, true);
                                return;
                            } else {
                                if (f9aVar.V == f9aVar.h()) {
                                    f9aVar.m(true, true);
                                }
                                if (f9aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        f9aVar.j();
                        yl5.h1(f9aVar.getContext(), new m8a(f9aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        b79 b79Var3 = new b79(this, (byte) 1);
        no0 no0Var3 = new no0(cb3Var);
        no0Var3.e = new jk9(b79Var3, (byte) 17);
        no0Var3.f(0, 0);
        no0Var3.e(0, 0);
        no0Var3.d(0, 0);
        il2 il2Var2 = new il2(launchActivity, 2131232839, ko0Var, no0Var3, xo6.M0(2131742820, null));
        this.L = il2Var2;
        il2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final f9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                f9a f9aVar = this.b;
                switch (b) {
                    case 0:
                        m8a m8aVar = f9aVar.c0;
                        if (f9aVar.g()) {
                            if (f9aVar.d0) {
                                f9aVar.d0 = false;
                                cn.r(m8aVar);
                                f9aVar.l(!f9aVar.Z, true);
                                return;
                            }
                            f9aVar.d0 = true;
                            cn.h3(m8aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (f9aVar.W) {
                            f9aVar.k(!f9aVar.q0, true);
                            return;
                        } else {
                            f9aVar.m(true, true);
                            return;
                        }
                    case 1:
                        f9aVar.j();
                        f9aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = f9aVar.a;
                        f9aVar.j();
                        if (f9aVar.y0) {
                            if (f9aVar.g()) {
                                f9aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cn.S1()) {
                                f9aVar.m(true, true);
                                return;
                            } else {
                                if (f9aVar.V == f9aVar.h()) {
                                    f9aVar.m(true, true);
                                }
                                if (f9aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        f9aVar.j();
                        yl5.h1(f9aVar.getContext(), new m8a(f9aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        p8a p8aVar = new p8a(or2.p(or2.l(l8c.v0(null, l8c.mh, false), -14933463), 191));
        no0 no0Var4 = new no0(cb3Var);
        no0Var4.e = new jk9(p8aVar, (byte) 17);
        no0Var4.f(0, 0);
        no0Var4.e(0, 0);
        no0Var4.d(0, 0);
        il2 il2Var3 = new il2(launchActivity, 2131232449, ko0Var, no0Var4, xo6.M0(2131742806, null));
        il2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final f9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                f9a f9aVar = this.b;
                switch (b) {
                    case 0:
                        m8a m8aVar = f9aVar.c0;
                        if (f9aVar.g()) {
                            if (f9aVar.d0) {
                                f9aVar.d0 = false;
                                cn.r(m8aVar);
                                f9aVar.l(!f9aVar.Z, true);
                                return;
                            }
                            f9aVar.d0 = true;
                            cn.h3(m8aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (f9aVar.W) {
                            f9aVar.k(!f9aVar.q0, true);
                            return;
                        } else {
                            f9aVar.m(true, true);
                            return;
                        }
                    case 1:
                        f9aVar.j();
                        f9aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = f9aVar.a;
                        f9aVar.j();
                        if (f9aVar.y0) {
                            if (f9aVar.g()) {
                                f9aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cn.S1()) {
                                f9aVar.m(true, true);
                                return;
                            } else {
                                if (f9aVar.V == f9aVar.h()) {
                                    f9aVar.m(true, true);
                                }
                                if (f9aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        f9aVar.j();
                        yl5.h1(f9aVar.getContext(), new m8a(f9aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(il2Var, mgf.o(104, 92));
        linearLayout.addView(il2Var2, mgf.o(104, 92));
        linearLayout.addView(il2Var3, mgf.o(104, 92));
        e9aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        e9aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        e9aVar.addView(e5bVar, new FrameLayout.LayoutParams(-1, -1));
        s8a s8aVar = new s8a(this);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(e9aVar, s8aVar);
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

    public static void o(ef efVar) {
        efVar.k(l8c.v0(null, l8c.dh, false));
        efVar.show();
        efVar.p(l8c.v0(null, l8c.Wg, false));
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
        v4b v4bVar = this.I;
        v4bVar.setAlpha(f);
        v4bVar.setVisibility(i);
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
        alertDialog$Builder.a.M = l8c.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(l8c.R(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = l8c.Wg;
        editTextBoldCursor.setTextColor(l8c.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(l8c.v0(null, l8c.Xg, false));
        editTextBoldCursor.setCursorColor(l8c.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, cn.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, mgf.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = j38.x2;
        fh2 fh2Var = this.c;
        if (i == i5) {
            if (fh2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (fh2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == j38.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == fh2Var.c) {
                s();
            }
        } else if (i == j38.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = hh2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131742894;
                    } else {
                        i4 = 2131742761;
                    }
                    M0 = xo6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = y50.k(new StringBuilder(xo6.M0(2131751028, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131742920;
                    } else {
                        i3 = 2131742812;
                    }
                    M0 = xo6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                ef efVar = c.a;
                efVar.V = xo6.M0(2131742748, null);
                efVar.X = M0;
                c.j(xo6.M0(2131747393, null), null);
                c.i(new q8a(this, (byte) 1));
                try {
                    o(efVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == j38.E2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        cn.r(this.t0);
        this.d0 = false;
        cn.r(this.c0);
        cn.r(this.P0);
        cn.r(this.Q0);
        cn.r(this.R0);
        a9a a9aVar = this.N0;
        if (a9aVar != null) {
            a9aVar.dismiss();
        }
        m8a m8aVar = new m8a(this, (byte) 0);
        e9a e9aVar = this.f;
        f9a f9aVar = e9aVar.S;
        f9aVar.K0 = true;
        f9aVar.u();
        if (!f9aVar.W && e9aVar.getHeight() != 0) {
            e9aVar.a(e9aVar.getHeight() - f9aVar.h0, 250L, m8aVar);
        } else {
            e9aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(m8aVar).start();
        }
    }

    public final void e() {
        this.N.a(false);
        this.r.i(null);
        this.M0 = true;
        cn.r(this.t0);
        this.d0 = false;
        cn.r(this.c0);
        cn.r(this.P0);
        cn.r(this.Q0);
        cn.r(this.R0);
        if (T0 == this) {
            T0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        j38.f(i).n(this, j38.x2);
        j38.f(i2).n(this, j38.O0);
        j38.f(i2).n(this, j38.V);
        j38.e().n(this, j38.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        m8a m8aVar = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(m8aVar);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        yl5.s5 = false;
        j38.e().k(j38.G2, new Object[0]);
        fn5.k(launchActivity);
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
        pq7 v1 = pq7.v1(i);
        String K = hh2.K(this.d, false);
        if (hh2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                o = null;
            } else {
                o = yz6.o(v1.S2, "/", K, new StringBuilder());
            }
            TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
            fh2 fh2Var = this.c;
            tLMethod_phone_exportGroupCallInvite.call = fh2Var.h(fh2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_exportGroupCallInvite, new al7(this, o, (byte) 20));
        } else if (!TextUtils.isEmpty(K)) {
            i(yz6.o(v1.S2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull O0 = v1.O0(this.d.id);
            if (O0 != null && (tL_chatInviteExported = O0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(O0.exported_invite.link, true);
                return;
            }
            TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
            tLMethod_messages_exportChatInvite.peer = pq7.o1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_exportChatInvite, new al7(this, O0, (byte) 21));
        }
    }

    public final boolean g() {
        if (this.W) {
            if (cn.S1() || this.V == h()) {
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
                if (hh2.W(this.d)) {
                    i = 2131742922;
                } else {
                    i = 2131742814;
                }
                str2 = xo6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            a9a a9aVar = new a9a(this, getContext(), str2, str);
            this.N0 = a9aVar;
            a9aVar.m2 = new dw8(this, (byte) 13);
            a9aVar.setOnDismissListener(new q8a(this, (byte) 0));
            this.N0.show();
        }
    }

    public final void j() {
        m8a m8aVar = this.t0;
        cn.r(m8aVar);
        if (this.W && this.q0 && !this.M0) {
            cn.h3(m8aVar, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f9a.k(boolean, boolean):void");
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
                this.b0.setInterpolator(m93.f);
                this.b0.addUpdateListener(new o8a(this, (byte) 2));
                this.b0.addListener(new z8a(this, (byte) 0));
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
        cn.r(this.c0);
        if (!z) {
            l(false, z2);
        }
        e9a e9aVar = this.f;
        e9aVar.i();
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
        if (z2 && e9aVar.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(m93.f);
            this.Y.addUpdateListener(new o8a(this, (byte) 0));
            this.Y.addListener(new z8a(this, (byte) 1));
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
        this.I.g0();
        io0 io0Var = (io0) this.K.c;
        io0Var.updateColors();
        io0Var.invalidateSelf();
        io0 io0Var2 = (io0) this.L.c;
        io0Var2.updateColors();
        io0Var2.invalidateSelf();
        u();
        a(this.r0);
        e9a e9aVar = this.f;
        e9aVar.requestLayout();
        e9aVar.invalidate();
    }

    @Override
    public final void onBackPressed() {
        e5b e5bVar = this.N;
        if (e5bVar.L) {
            e5bVar.a(true);
        } else if (this.W) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        bsf sqdVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        e9a e9aVar = this.f;
        setContentView(e9aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = g41.a;
        attributes.flags = i | (-2147278464);
        cn.j2();
        cn.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        e9aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        xrf.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.p0 = z2;
        eg9 eg9Var = new eg9(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            sqdVar = new uqd(window, eg9Var);
        } else if (i3 >= 30) {
            sqdVar = new uqd(window, eg9Var);
        } else if (i3 >= 26) {
            sqdVar = new sqd(window, eg9Var);
        } else {
            sqdVar = new sqd(window, eg9Var);
        }
        sqdVar.d();
        sqdVar.f();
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
            this.B0.addUpdateListener(new o8a(this, (byte) 3));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        fh2 fh2Var = this.c;
        boolean z = fh2Var.w;
        c8 c8Var = this.S;
        if (z) {
            c8Var.setSubtext(cn.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - fh2Var.b.record_start_date, false, false));
            cn.h3(this.R0, 1000L);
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
            i2 = 2131742834;
        } else if (g) {
            i2 = 2131742802;
        } else {
            i2 = 2131742820;
        }
        String M0 = xo6.M0(i2, null);
        il2 il2Var = this.L;
        ((ImageView) il2Var.b).setImageResource(i);
        ((TextView) il2Var.d).setText(M0);
        il2Var.setContentDescription(M0);
        boolean z = this.y0;
        ((ImageView) il2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        il2Var.setAlpha(f);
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
        pq7 v1 = pq7.v1(this.b.a);
        fh2 fh2Var = this.c;
        TLRPC.Chat N0 = v1.N0(Long.valueOf(fh2Var.c));
        if (N0 != null) {
            this.d = N0;
        }
        if (!TextUtils.isEmpty(fh2Var.b.title)) {
            str = fh2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        v4b v4bVar = this.I;
        if (!TextUtils.equals(v4bVar.getTitle(), str)) {
            v4bVar.setTitle(str);
        }
        if (v4bVar.getTitleTextView() != null && (v4bVar.getTitleTextView().getRightDrawable() == null || this.z0 != fh2Var.w)) {
            this.z0 = fh2Var.w;
            v4bVar.getTitleTextView().i(null);
            v4bVar.getTitleTextView().i(this.O);
        }
        boolean z2 = false;
        v4bVar.setSubtitle(xo6.G(fh2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = hh2.w(14, this.d);
        if (!hh2.t0(this.d) && !hh2.y(3, this.d)) {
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
        if (fh2Var.w) {
            i5 = 2131742765;
        } else {
            i5 = 2131742790;
        }
        c8Var.setText(xo6.M0(i5, null));
        if (hh2.t0(this.d) || (hh2.N(this.d) && hh2.w(3, this.d))) {
            z2 = true;
        }
        il2 il2Var = this.K;
        ((ImageView) il2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        il2Var.setAlpha(f);
        cn.r(this.R0);
        q();
        p();
    }

    @Override
    public final void show() {
        lv8 lv8Var;
        super.show();
        k5 k5Var = this.b;
        j38.f(k5Var.a).a(this, j38.x2);
        j38.f(k5Var.a).a(this, j38.O0);
        j38.f(k5Var.a).a(this, j38.V);
        j38.e().a(this, j38.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        j9a j9aVar = j9a.w;
        if (j9aVar != null && (lv8Var = j9aVar.a) != null && lv8Var.g()) {
            j9a j9aVar2 = j9a.w;
            if (j9aVar2.a != null) {
                jv8 jv8Var = j9aVar2.e;
                j9aVar2.e = null;
                j9aVar2.b.a = null;
                j9aVar2.a.a(new vh9(j9aVar2, jv8Var, (byte) 6));
                cn.g3(new hz6((byte) 21));
            }
        }
        yl5.s5 = true;
        j38.e().k(j38.G2, new Object[0]);
        fn5.k(this.a);
        this.f.R = true;
        v();
        s();
        cn.h3(this.P0, 15000L);
        cn.h3(this.Q0, 2000L);
    }

    public final void t() {
        bsf sqdVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        eg9 eg9Var = new eg9(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            sqdVar = new uqd(window, eg9Var);
        } else if (i >= 30) {
            sqdVar = new uqd(window, eg9Var);
        } else if (i >= 26) {
            sqdVar = new sqd(window, eg9Var);
        } else {
            sqdVar = new sqd(window, eg9Var);
        }
        if (!this.W && this.p0 && this.f.g() > this.U.b / 2) {
            z = true;
        } else {
            z = false;
        }
        sqdVar.e(z);
        if (g() && !this.q0) {
            sqdVar.a();
        } else {
            sqdVar.g();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.M0 && !this.K0) {
            e9a e9aVar = this.f;
            if (e9aVar.isShown() && e9aVar.getAlpha() >= 1.0f && e9aVar.getTranslationY() == 0.0f && (this.X >= 1.0f || e9aVar.g() <= 0)) {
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
