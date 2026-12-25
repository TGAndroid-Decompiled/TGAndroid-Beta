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
public final class f8a extends Dialog implements r28, VoIPService.StateListener {
    public static f8a T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final v3b I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final gl2 K;
    public boolean K0;
    public final gl2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final e4b N;
    public a8a N0;
    public final y23 O;
    public final m7a O0;
    public final c4b P;
    public final m7a P0;
    public final c8 Q;
    public final m7a Q0;
    public final c8 R;
    public final m7a R0;
    public final c8 S;
    public final u7a S0;
    public final c8 T;
    public x26 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final k5 b;
    public ValueAnimator b0;
    public final dh2 c;
    public final m7a c0;
    public TLRPC.Chat d;
    public boolean d0;
    public final ab3 e;
    public float e0;
    public final e8a f;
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
    public h8b o0;
    public boolean p0;
    public boolean q0;
    public final ia5 r;
    public float r0;
    public final c8a s;
    public ValueAnimator s0;
    public final m7a t0;
    public Surface u0;
    public boolean v0;
    public final RadialProgressView w;
    public float w0;
    public final TextView x;
    public boolean x0;
    public final View y;
    public boolean y0;
    public boolean z0;

    public f8a(LaunchActivity launchActivity, k5 k5Var, dh2 dh2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        float f;
        ab3 ab3Var = new ab3();
        this.e = ab3Var;
        ia5 ia5Var = new ia5();
        this.r = ia5Var;
        this.O = new y23(this);
        this.U = x26.e;
        this.c0 = new m7a(this, (byte) 6);
        this.k0 = cn.M(5.0f);
        boolean z = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new m7a(this, (byte) 7);
        this.I0 = -1L;
        this.O0 = new m7a(this, (byte) 1);
        this.P0 = new m7a(this, (byte) 2);
        this.Q0 = new m7a(this, (byte) 3);
        this.R0 = new m7a(this, (byte) 4);
        this.S0 = new u7a(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = dh2Var;
        this.d = chat;
        ArrayList arrayList = dh2Var.f;
        if (!arrayList.isEmpty() && ((eh2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((eh2) arrayList.get(0)).c;
        }
        e8a e8aVar = new e8a(this, launchActivity);
        this.f = e8aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new v7a(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final f8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                f8a f8aVar = this.b;
                switch (b) {
                    case 0:
                        m7a m7aVar = f8aVar.c0;
                        if (f8aVar.g()) {
                            if (f8aVar.d0) {
                                f8aVar.d0 = false;
                                cn.r(m7aVar);
                                f8aVar.l(!f8aVar.Z, true);
                                return;
                            }
                            f8aVar.d0 = true;
                            cn.h3(m7aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (f8aVar.W) {
                            f8aVar.k(!f8aVar.q0, true);
                            return;
                        } else {
                            f8aVar.m(true, true);
                            return;
                        }
                    case 1:
                        f8aVar.j();
                        f8aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = f8aVar.a;
                        f8aVar.j();
                        if (f8aVar.y0) {
                            if (f8aVar.g()) {
                                f8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cn.S1()) {
                                f8aVar.m(true, true);
                                return;
                            } else {
                                if (f8aVar.V == f8aVar.h()) {
                                    f8aVar.m(true, true);
                                }
                                if (f8aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        f8aVar.j();
                        ul5.h1(f8aVar.getContext(), new m7a(f8aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new w7a(this));
        frameLayout.addView(textureView, eff.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(cn.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, eff.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(mr2.p(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, eff.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        e8aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{mr2.p(-16777216, 204), mr2.p(-16777216, 102), 0}));
        e8aVar.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{mr2.p(-16777216, 204), mr2.p(-16777216, 102), 0}));
        e8aVar.addView(view2);
        v3b v3bVar = new v3b(launchActivity, ab3Var);
        this.I = v3bVar;
        v3bVar.setOccupyStatusBar(false);
        v3bVar.setForceSkipTouches(true);
        v3bVar.setTitleColor(-1);
        v3bVar.setSubtitleColor(mr2.p(-1, 179));
        v3bVar.d0(-1, false);
        v3bVar.c0(mr2.p(-1, 42), false);
        v3bVar.setBackButtonImage(2131231249);
        fb5 fb5Var = new fb5();
        fb5Var.a(-14933463);
        fb5 fb5Var2 = fb5Var;
        if (Build.VERSION.SDK_INT >= 31) {
            c8a c8aVar = new c8a(new zj9(e8aVar, (byte) 15));
            this.s = c8aVar;
            fb5Var2 = c8aVar;
        }
        ?? jo0Var = new jo0(fb5Var2, fb5Var2, fb5Var2);
        ia5Var.i(e8aVar);
        jo0Var.j = ia5Var;
        jo0Var.k = true;
        c69 c69Var = new c69(this, (byte) 1);
        mo0 mo0Var = new mo0(ab3Var);
        mo0Var.e = new zj9(c69Var, (byte) 16);
        mo0Var.f(0, 0);
        mo0Var.e(0, 0);
        mo0Var.d(0, 0);
        v3bVar.d0 = jo0Var;
        v3bVar.e0 = mo0Var;
        v3bVar.D();
        e4b e4bVar = new e4b(launchActivity);
        this.N = e4bVar;
        e4bVar.setOnShownChanged(new zo0((byte) 24));
        v3bVar.setMenuOverlayProvider(new si0(this, (byte) 6));
        b4b F = v3bVar.F();
        F.a(1, 2131232444).setContentDescription(uo6.M0(2131754803, null));
        boolean W = fh2.W(chat);
        c4b a = F.a(2, 2131231253);
        this.P = a;
        a.setContentDescription(uo6.M0(2131754834, null));
        this.Q = a.e(9, 2131232218, uo6.M0(2131742782, null));
        if (W) {
            i = 2131742930;
        } else {
            i = 2131742829;
        }
        this.R = a.e(10, 2131232131, uo6.M0(i, null));
        this.S = a.e(11, 2131232446, uo6.M0(2131742793, null));
        if (W) {
            i2 = 2131742926;
        } else {
            i2 = 2131742825;
        }
        c8 e = a.e(12, 2131232102, uo6.M0(i2, null));
        this.T = e;
        int u0 = d7c.u0(d7c.k7, ab3Var);
        e.d(u0, u0);
        v3bVar.setActionBarMenuOnItemClick(new y7a(this));
        e8aVar.addView(v3bVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        c69 c69Var2 = new c69(this, (byte) 1);
        mo0 mo0Var2 = new mo0(ab3Var);
        mo0Var2.e = new zj9(c69Var2, (byte) 16);
        mo0Var2.f(0, 0);
        mo0Var2.e(0, 0);
        mo0Var2.d(0, 0);
        gl2 gl2Var = new gl2(launchActivity, 2131232450, jo0Var, mo0Var2, uo6.M0(2131742882, null));
        this.K = gl2Var;
        gl2Var.setOnClickListener(new View.OnClickListener(this) {
            public final f8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                f8a f8aVar = this.b;
                switch (b) {
                    case 0:
                        m7a m7aVar = f8aVar.c0;
                        if (f8aVar.g()) {
                            if (f8aVar.d0) {
                                f8aVar.d0 = false;
                                cn.r(m7aVar);
                                f8aVar.l(!f8aVar.Z, true);
                                return;
                            }
                            f8aVar.d0 = true;
                            cn.h3(m7aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (f8aVar.W) {
                            f8aVar.k(!f8aVar.q0, true);
                            return;
                        } else {
                            f8aVar.m(true, true);
                            return;
                        }
                    case 1:
                        f8aVar.j();
                        f8aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = f8aVar.a;
                        f8aVar.j();
                        if (f8aVar.y0) {
                            if (f8aVar.g()) {
                                f8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cn.S1()) {
                                f8aVar.m(true, true);
                                return;
                            } else {
                                if (f8aVar.V == f8aVar.h()) {
                                    f8aVar.m(true, true);
                                }
                                if (f8aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        f8aVar.j();
                        ul5.h1(f8aVar.getContext(), new m7a(f8aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        c69 c69Var3 = new c69(this, (byte) 1);
        mo0 mo0Var3 = new mo0(ab3Var);
        mo0Var3.e = new zj9(c69Var3, (byte) 16);
        mo0Var3.f(0, 0);
        mo0Var3.e(0, 0);
        mo0Var3.d(0, 0);
        gl2 gl2Var2 = new gl2(launchActivity, 2131232839, jo0Var, mo0Var3, uo6.M0(2131742823, null));
        this.L = gl2Var2;
        gl2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final f8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                f8a f8aVar = this.b;
                switch (b) {
                    case 0:
                        m7a m7aVar = f8aVar.c0;
                        if (f8aVar.g()) {
                            if (f8aVar.d0) {
                                f8aVar.d0 = false;
                                cn.r(m7aVar);
                                f8aVar.l(!f8aVar.Z, true);
                                return;
                            }
                            f8aVar.d0 = true;
                            cn.h3(m7aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (f8aVar.W) {
                            f8aVar.k(!f8aVar.q0, true);
                            return;
                        } else {
                            f8aVar.m(true, true);
                            return;
                        }
                    case 1:
                        f8aVar.j();
                        f8aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = f8aVar.a;
                        f8aVar.j();
                        if (f8aVar.y0) {
                            if (f8aVar.g()) {
                                f8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cn.S1()) {
                                f8aVar.m(true, true);
                                return;
                            } else {
                                if (f8aVar.V == f8aVar.h()) {
                                    f8aVar.m(true, true);
                                }
                                if (f8aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        f8aVar.j();
                        ul5.h1(f8aVar.getContext(), new m7a(f8aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        p7a p7aVar = new p7a(mr2.p(mr2.l(d7c.v0(null, d7c.mh, false), -14933463), 191));
        mo0 mo0Var4 = new mo0(ab3Var);
        mo0Var4.e = new zj9(p7aVar, (byte) 16);
        mo0Var4.f(0, 0);
        mo0Var4.e(0, 0);
        mo0Var4.d(0, 0);
        gl2 gl2Var3 = new gl2(launchActivity, 2131232449, jo0Var, mo0Var4, uo6.M0(2131742809, null));
        gl2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final f8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                f8a f8aVar = this.b;
                switch (b) {
                    case 0:
                        m7a m7aVar = f8aVar.c0;
                        if (f8aVar.g()) {
                            if (f8aVar.d0) {
                                f8aVar.d0 = false;
                                cn.r(m7aVar);
                                f8aVar.l(!f8aVar.Z, true);
                                return;
                            }
                            f8aVar.d0 = true;
                            cn.h3(m7aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (f8aVar.W) {
                            f8aVar.k(!f8aVar.q0, true);
                            return;
                        } else {
                            f8aVar.m(true, true);
                            return;
                        }
                    case 1:
                        f8aVar.j();
                        f8aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = f8aVar.a;
                        f8aVar.j();
                        if (f8aVar.y0) {
                            if (f8aVar.g()) {
                                f8aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cn.S1()) {
                                f8aVar.m(true, true);
                                return;
                            } else {
                                if (f8aVar.V == f8aVar.h()) {
                                    f8aVar.m(true, true);
                                }
                                if (f8aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        f8aVar.j();
                        ul5.h1(f8aVar.getContext(), new m7a(f8aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(gl2Var, eff.o(104, 92));
        linearLayout.addView(gl2Var2, eff.o(104, 92));
        linearLayout.addView(gl2Var3, eff.o(104, 92));
        e8aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        e8aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        e8aVar.addView(e4bVar, new FrameLayout.LayoutParams(-1, -1));
        s7a s7aVar = new s7a(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(e8aVar, s7aVar);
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
        efVar.k(d7c.v0(null, d7c.dh, false));
        efVar.show();
        efVar.p(d7c.v0(null, d7c.Wg, false));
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
        v3b v3bVar = this.I;
        v3bVar.setAlpha(f);
        v3bVar.setVisibility(i);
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
        alertDialog$Builder.a.M = d7c.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(d7c.R(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = d7c.Wg;
        editTextBoldCursor.setTextColor(d7c.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(d7c.v0(null, d7c.Xg, false));
        editTextBoldCursor.setCursorColor(d7c.v0(null, i, false));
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
        linearLayout.addView(editTextBoldCursor, eff.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = v28.x2;
        dh2 dh2Var = this.c;
        if (i == i5) {
            if (dh2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (dh2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == v28.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == dh2Var.c) {
                s();
            }
        } else if (i == v28.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = fh2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131742897;
                    } else {
                        i4 = 2131742764;
                    }
                    M0 = uo6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = y50.k(new StringBuilder(uo6.M0(2131751028, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131742923;
                    } else {
                        i3 = 2131742815;
                    }
                    M0 = uo6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                ef efVar = c.a;
                efVar.V = uo6.M0(2131742751, null);
                efVar.X = M0;
                c.j(uo6.M0(2131747396, null), null);
                c.i(new q7a(this, (byte) 1));
                try {
                    o(efVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == v28.E2 && VoIPService.getSharedInstance() == null) {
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
        a8a a8aVar = this.N0;
        if (a8aVar != null) {
            a8aVar.dismiss();
        }
        m7a m7aVar = new m7a(this, (byte) 0);
        e8a e8aVar = this.f;
        f8a f8aVar = e8aVar.S;
        f8aVar.K0 = true;
        f8aVar.u();
        if (!f8aVar.W && e8aVar.getHeight() != 0) {
            e8aVar.a(e8aVar.getHeight() - f8aVar.h0, 250L, m7aVar);
        } else {
            e8aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(m7aVar).start();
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
        v28.f(i).n(this, v28.x2);
        v28.f(i2).n(this, v28.O0);
        v28.f(i2).n(this, v28.V);
        v28.e().n(this, v28.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        m7a m7aVar = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(m7aVar);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        ul5.s5 = false;
        v28.e().k(v28.G2, new Object[0]);
        bn5.k(launchActivity);
    }

    public final void f() {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        String p;
        if (this.d == null) {
            return;
        }
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        cq7 w1 = cq7.w1(i);
        String K = fh2.K(this.d, false);
        if (fh2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                p = null;
            } else {
                p = jz6.p(w1.S2, "/", K, new StringBuilder());
            }
            TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
            dh2 dh2Var = this.c;
            tLMethod_phone_exportGroupCallInvite.call = dh2Var.h(dh2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_exportGroupCallInvite, new ao7(this, p, (byte) 19));
        } else if (!TextUtils.isEmpty(K)) {
            i(jz6.p(w1.S2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull P0 = w1.P0(this.d.id);
            if (P0 != null && (tL_chatInviteExported = P0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(P0.exported_invite.link, true);
                return;
            }
            TLMethod_messages_exportChatInvite tLMethod_messages_exportChatInvite = new TLMethod_messages_exportChatInvite();
            tLMethod_messages_exportChatInvite.peer = cq7.p1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_exportChatInvite, new ao7(this, P0, (byte) 20));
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
                if (fh2.W(this.d)) {
                    i = 2131742925;
                } else {
                    i = 2131742817;
                }
                str2 = uo6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            a8a a8aVar = new a8a(this, getContext(), str2, str);
            this.N0 = a8aVar;
            a8aVar.m2 = new dv8(this, (byte) 13);
            a8aVar.setOnDismissListener(new q7a(this, (byte) 0));
            this.N0.show();
        }
    }

    public final void j() {
        m7a m7aVar = this.t0;
        cn.r(m7aVar);
        if (this.W && this.q0 && !this.M0) {
            cn.h3(m7aVar, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f8a.k(boolean, boolean):void");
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
                this.b0.setInterpolator(k93.f);
                this.b0.addUpdateListener(new o7a(this, (byte) 2));
                this.b0.addListener(new z7a(this, (byte) 0));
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
        e8a e8aVar = this.f;
        e8aVar.i();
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
        if (z2 && e8aVar.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(k93.f);
            this.Y.addUpdateListener(new o7a(this, (byte) 0));
            this.Y.addListener(new z7a(this, (byte) 1));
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
        ho0 ho0Var = (ho0) this.K.c;
        ho0Var.updateColors();
        ho0Var.invalidateSelf();
        ho0 ho0Var2 = (ho0) this.L.c;
        ho0Var2.updateColors();
        ho0Var2.invalidateSelf();
        u();
        a(this.r0);
        e8a e8aVar = this.f;
        e8aVar.requestLayout();
        e8aVar.invalidate();
    }

    @Override
    public final void onBackPressed() {
        e4b e4bVar = this.N;
        if (e4bVar.L) {
            e4bVar.a(true);
        } else if (this.W) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        tqf jpdVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        e8a e8aVar = this.f;
        setContentView(e8aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = e41.a;
        attributes.flags = i | (-2147278464);
        cn.j2();
        cn.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        e8aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        rqf.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.p0 = z2;
        ef9 ef9Var = new ef9(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            jpdVar = new lpd(window, ef9Var);
        } else if (i3 >= 30) {
            jpdVar = new lpd(window, ef9Var);
        } else if (i3 >= 26) {
            jpdVar = new jpd(window, ef9Var);
        } else {
            jpdVar = new jpd(window, ef9Var);
        }
        jpdVar.d();
        jpdVar.f();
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
            this.B0.addUpdateListener(new o7a(this, (byte) 3));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        dh2 dh2Var = this.c;
        boolean z = dh2Var.w;
        c8 c8Var = this.S;
        if (z) {
            c8Var.setSubtext(cn.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - dh2Var.b.record_start_date, false, false));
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
            i2 = 2131742837;
        } else if (g) {
            i2 = 2131742805;
        } else {
            i2 = 2131742823;
        }
        String M0 = uo6.M0(i2, null);
        gl2 gl2Var = this.L;
        ((ImageView) gl2Var.b).setImageResource(i);
        ((TextView) gl2Var.d).setText(M0);
        gl2Var.setContentDescription(M0);
        boolean z = this.y0;
        ((ImageView) gl2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        gl2Var.setAlpha(f);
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
        cq7 w1 = cq7.w1(this.b.a);
        dh2 dh2Var = this.c;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(dh2Var.c));
        if (O0 != null) {
            this.d = O0;
        }
        if (!TextUtils.isEmpty(dh2Var.b.title)) {
            str = dh2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        v3b v3bVar = this.I;
        if (!TextUtils.equals(v3bVar.getTitle(), str)) {
            v3bVar.setTitle(str);
        }
        if (v3bVar.getTitleTextView() != null && (v3bVar.getTitleTextView().getRightDrawable() == null || this.z0 != dh2Var.w)) {
            this.z0 = dh2Var.w;
            v3bVar.getTitleTextView().i(null);
            v3bVar.getTitleTextView().i(this.O);
        }
        boolean z2 = false;
        v3bVar.setSubtitle(uo6.G(dh2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = fh2.w(14, this.d);
        if (!fh2.t0(this.d) && !fh2.y(3, this.d)) {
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
        if (dh2Var.w) {
            i5 = 2131742768;
        } else {
            i5 = 2131742793;
        }
        c8Var.setText(uo6.M0(i5, null));
        if (fh2.t0(this.d) || (fh2.N(this.d) && fh2.w(3, this.d))) {
            z2 = true;
        }
        gl2 gl2Var = this.K;
        ((ImageView) gl2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        gl2Var.setAlpha(f);
        cn.r(this.R0);
        q();
        p();
    }

    @Override
    public final void show() {
        lu8 lu8Var;
        super.show();
        k5 k5Var = this.b;
        v28.f(k5Var.a).a(this, v28.x2);
        v28.f(k5Var.a).a(this, v28.O0);
        v28.f(k5Var.a).a(this, v28.V);
        v28.e().a(this, v28.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        j8a j8aVar = j8a.w;
        if (j8aVar != null && (lu8Var = j8aVar.a) != null && lu8Var.g()) {
            j8a j8aVar2 = j8a.w;
            if (j8aVar2.a != null) {
                ju8 ju8Var = j8aVar2.e;
                j8aVar2.e = null;
                j8aVar2.b.a = null;
                j8aVar2.a.a(new ut9(j8aVar2, ju8Var, (byte) 5));
                cn.g3(new sy6((byte) 21));
            }
        }
        ul5.s5 = true;
        v28.e().k(v28.G2, new Object[0]);
        bn5.k(this.a);
        this.f.R = true;
        v();
        s();
        cn.h3(this.P0, 15000L);
        cn.h3(this.Q0, 2000L);
    }

    public final void t() {
        tqf jpdVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        ef9 ef9Var = new ef9(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            jpdVar = new lpd(window, ef9Var);
        } else if (i >= 30) {
            jpdVar = new lpd(window, ef9Var);
        } else if (i >= 26) {
            jpdVar = new jpd(window, ef9Var);
        } else {
            jpdVar = new jpd(window, ef9Var);
        }
        if (!this.W && this.p0 && this.f.g() > this.U.b / 2) {
            z = true;
        } else {
            z = false;
        }
        jpdVar.e(z);
        if (g() && !this.q0) {
            jpdVar.a();
        } else {
            jpdVar.g();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.M0 && !this.K0) {
            e8a e8aVar = this.f;
            if (e8aVar.isShown() && e8aVar.getAlpha() >= 1.0f && e8aVar.getTranslationY() == 0.0f && (this.X >= 1.0f || e8aVar.g() <= 0)) {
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
