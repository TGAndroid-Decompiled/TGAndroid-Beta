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
public final class r7a extends Dialog implements r18, VoIPService.StateListener {
    public static r7a T0;
    public float A0;
    public ValueAnimator B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public final View H;
    public int H0;
    public final z2b I;
    public long I0;
    public final LinearLayout J;
    public boolean J0;
    public final fk2 K;
    public boolean K0;
    public final fk2 L;
    public boolean L0;
    public final UndoView M;
    public boolean M0;
    public final i3b N;
    public m7a N0;
    public final y13 O;
    public final y6a O0;
    public final g3b P;
    public final y6a P0;
    public final c8 Q;
    public final y6a Q0;
    public final c8 R;
    public final y6a R0;
    public final c8 S;
    public final g7a S0;
    public final c8 T;
    public u16 U;
    public boolean V;
    public boolean W;
    public float X;
    public ValueAnimator Y;
    public boolean Z;
    public final LaunchActivity a;
    public float a0;
    public final k5 b;
    public ValueAnimator b0;
    public final bg2 c;
    public final y6a c0;
    public TLRPC.Chat d;
    public boolean d0;
    public final y93 e;
    public float e0;
    public final q7a f;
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
    public j7b o0;
    public boolean p0;
    public boolean q0;
    public final b95 r;
    public float r0;
    public final o7a s;
    public ValueAnimator s0;
    public final y6a t0;
    public Surface u0;
    public boolean v0;
    public final RadialProgressView w;
    public float w0;
    public final TextView x;
    public boolean x0;
    public final View y;
    public boolean y0;
    public boolean z0;

    public r7a(LaunchActivity launchActivity, k5 k5Var, bg2 bg2Var, TLRPC.Chat chat) {
        super(launchActivity, 2131755352);
        int i;
        int i2;
        float f;
        y93 y93Var = new y93();
        this.e = y93Var;
        b95 b95Var = new b95();
        this.r = b95Var;
        this.O = new y13(this);
        this.U = u16.e;
        this.c0 = new y6a(this, (byte) 6);
        this.k0 = cm.M(5.0f);
        boolean z = true;
        this.q0 = true;
        this.r0 = 1.0f;
        this.t0 = new y6a(this, (byte) 7);
        this.I0 = -1L;
        this.O0 = new y6a(this, (byte) 1);
        this.P0 = new y6a(this, (byte) 2);
        this.Q0 = new y6a(this, (byte) 3);
        this.R0 = new y6a(this, (byte) 4);
        this.S0 = new g7a(this);
        this.a = launchActivity;
        this.b = k5Var;
        this.c = bg2Var;
        this.d = chat;
        ArrayList arrayList = bg2Var.f;
        if (!arrayList.isEmpty() && ((cg2) arrayList.get(0)).c > 0.0f) {
            this.w0 = ((cg2) arrayList.get(0)).c;
        }
        q7a q7aVar = new q7a(this, launchActivity);
        this.f = q7aVar;
        FrameLayout frameLayout = new FrameLayout(launchActivity);
        this.h = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setOutlineProvider(new h7a(this));
        frameLayout.setClipToOutline(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final r7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                int i3 = 1;
                r7a r7aVar = this.b;
                switch (b) {
                    case 0:
                        y6a y6aVar = r7aVar.c0;
                        if (r7aVar.g()) {
                            if (r7aVar.d0) {
                                r7aVar.d0 = false;
                                cm.r(y6aVar);
                                r7aVar.l(!r7aVar.Z, true);
                                return;
                            }
                            r7aVar.d0 = true;
                            cm.g3(y6aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (r7aVar.W) {
                            r7aVar.k(!r7aVar.q0, true);
                            return;
                        } else {
                            r7aVar.m(true, true);
                            return;
                        }
                    case 1:
                        r7aVar.j();
                        r7aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = r7aVar.a;
                        r7aVar.j();
                        if (r7aVar.y0) {
                            if (r7aVar.g()) {
                                r7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cm.R1()) {
                                r7aVar.m(true, true);
                                return;
                            } else {
                                if (r7aVar.V == r7aVar.h()) {
                                    r7aVar.m(true, true);
                                }
                                if (r7aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        r7aVar.j();
                        rk5.g1(r7aVar.getContext(), new y6a(r7aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        TextureView textureView = new TextureView(launchActivity);
        this.n = textureView;
        textureView.setSurfaceTextureListener(new i7a(this));
        frameLayout.addView(textureView, zdf.e(-1, -1, 17));
        RadialProgressView radialProgressView = new RadialProgressView(launchActivity, null);
        this.w = radialProgressView;
        radialProgressView.setSize(cm.M(36.0f));
        radialProgressView.setProgressColor(-1);
        frameLayout.addView(radialProgressView, zdf.e(48, 48, 17));
        TextView textView = new TextView(launchActivity);
        this.x = textView;
        textView.setTextColor(lq2.o(-1, 204));
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setVisibility(8);
        frameLayout.addView(textView, zdf.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        q7aVar.addView(frameLayout);
        View view = new View(launchActivity);
        this.y = view;
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lq2.o(-16777216, 204), lq2.o(-16777216, 102), 0}));
        q7aVar.addView(view);
        View view2 = new View(launchActivity);
        this.H = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{lq2.o(-16777216, 204), lq2.o(-16777216, 102), 0}));
        q7aVar.addView(view2);
        z2b z2bVar = new z2b(launchActivity, y93Var);
        this.I = z2bVar;
        z2bVar.setOccupyStatusBar(false);
        z2bVar.setForceSkipTouches(true);
        z2bVar.setTitleColor(-1);
        z2bVar.setSubtitleColor(lq2.o(-1, 179));
        z2bVar.b0(-1, false);
        z2bVar.a0(lq2.o(-1, 42), false);
        z2bVar.setBackButtonImage(2131231248);
        y95 y95Var = new y95();
        y95Var.a(-14933463);
        y95 y95Var2 = y95Var;
        if (Build.VERSION.SDK_INT >= 31) {
            o7a o7aVar = new o7a(new dp9(q7aVar, (byte) 13));
            this.s = o7aVar;
            y95Var2 = o7aVar;
        }
        ?? jn0Var = new jn0(y95Var2, y95Var2, y95Var2);
        b95Var.i(q7aVar);
        jn0Var.j = b95Var;
        jn0Var.k = true;
        fs fsVar = new fs(this, (byte) 6);
        nn0 nn0Var = new nn0(y93Var);
        nn0Var.e = new dp9(fsVar, (byte) 14);
        nn0Var.d(0, 0);
        nn0Var.c(0, 0);
        nn0Var.b(0, 0);
        z2bVar.d0 = jn0Var;
        z2bVar.e0 = nn0Var;
        z2bVar.A();
        i3b i3bVar = new i3b(launchActivity);
        this.N = i3bVar;
        i3bVar.setOnShownChanged(new ao0((byte) 24));
        z2bVar.setMenuOverlayProvider(new rh0(this, (byte) 6));
        f3b C = z2bVar.C();
        C.a(1, 2131232443).setContentDescription(on6.M0(2131754803, null));
        boolean W = dg2.W(chat);
        g3b a = C.a(2, 2131231252);
        this.P = a;
        a.setContentDescription(on6.M0(2131754834, null));
        this.Q = a.e(9, 2131232217, on6.M0(2131742855, null));
        if (W) {
            i = 2131743003;
        } else {
            i = 2131742902;
        }
        this.R = a.e(10, 2131232130, on6.M0(i, null));
        this.S = a.e(11, 2131232445, on6.M0(2131742866, null));
        if (W) {
            i2 = 2131742999;
        } else {
            i2 = 2131742898;
        }
        c8 e = a.e(12, 2131232101, on6.M0(i2, null));
        this.T = e;
        int u0 = j6c.u0(j6c.k7, y93Var);
        e.d(u0, u0);
        z2bVar.setActionBarMenuOnItemClick(new k7a(this));
        q7aVar.addView(z2bVar);
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.J = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        fs fsVar2 = new fs(this, (byte) 6);
        nn0 nn0Var2 = new nn0(y93Var);
        nn0Var2.e = new dp9(fsVar2, (byte) 14);
        nn0Var2.d(0, 0);
        nn0Var2.c(0, 0);
        nn0Var2.b(0, 0);
        fk2 fk2Var = new fk2(launchActivity, 2131232449, jn0Var, nn0Var2, on6.M0(2131742955, null));
        this.K = fk2Var;
        fk2Var.setOnClickListener(new View.OnClickListener(this) {
            public final r7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                r7a r7aVar = this.b;
                switch (b) {
                    case 0:
                        y6a y6aVar = r7aVar.c0;
                        if (r7aVar.g()) {
                            if (r7aVar.d0) {
                                r7aVar.d0 = false;
                                cm.r(y6aVar);
                                r7aVar.l(!r7aVar.Z, true);
                                return;
                            }
                            r7aVar.d0 = true;
                            cm.g3(y6aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (r7aVar.W) {
                            r7aVar.k(!r7aVar.q0, true);
                            return;
                        } else {
                            r7aVar.m(true, true);
                            return;
                        }
                    case 1:
                        r7aVar.j();
                        r7aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = r7aVar.a;
                        r7aVar.j();
                        if (r7aVar.y0) {
                            if (r7aVar.g()) {
                                r7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cm.R1()) {
                                r7aVar.m(true, true);
                                return;
                            } else {
                                if (r7aVar.V == r7aVar.h()) {
                                    r7aVar.m(true, true);
                                }
                                if (r7aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        r7aVar.j();
                        rk5.g1(r7aVar.getContext(), new y6a(r7aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        fs fsVar3 = new fs(this, (byte) 6);
        nn0 nn0Var3 = new nn0(y93Var);
        nn0Var3.e = new dp9(fsVar3, (byte) 14);
        nn0Var3.d(0, 0);
        nn0Var3.c(0, 0);
        nn0Var3.b(0, 0);
        fk2 fk2Var2 = new fk2(launchActivity, 2131232838, jn0Var, nn0Var3, on6.M0(2131742896, null));
        this.L = fk2Var2;
        fk2Var2.setOnClickListener(new View.OnClickListener(this) {
            public final r7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                r7a r7aVar = this.b;
                switch (b) {
                    case 0:
                        y6a y6aVar = r7aVar.c0;
                        if (r7aVar.g()) {
                            if (r7aVar.d0) {
                                r7aVar.d0 = false;
                                cm.r(y6aVar);
                                r7aVar.l(!r7aVar.Z, true);
                                return;
                            }
                            r7aVar.d0 = true;
                            cm.g3(y6aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (r7aVar.W) {
                            r7aVar.k(!r7aVar.q0, true);
                            return;
                        } else {
                            r7aVar.m(true, true);
                            return;
                        }
                    case 1:
                        r7aVar.j();
                        r7aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = r7aVar.a;
                        r7aVar.j();
                        if (r7aVar.y0) {
                            if (r7aVar.g()) {
                                r7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cm.R1()) {
                                r7aVar.m(true, true);
                                return;
                            } else {
                                if (r7aVar.V == r7aVar.h()) {
                                    r7aVar.m(true, true);
                                }
                                if (r7aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        r7aVar.j();
                        rk5.g1(r7aVar.getContext(), new y6a(r7aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        b7a b7aVar = new b7a(lq2.o(lq2.k(j6c.v0(null, j6c.mh, false), -14933463), 191));
        nn0 nn0Var4 = new nn0(y93Var);
        nn0Var4.e = new dp9(b7aVar, (byte) 14);
        nn0Var4.d(0, 0);
        nn0Var4.c(0, 0);
        nn0Var4.b(0, 0);
        fk2 fk2Var3 = new fk2(launchActivity, 2131232448, jn0Var, nn0Var4, on6.M0(2131742882, null));
        fk2Var3.setOnClickListener(new View.OnClickListener(this) {
            public final r7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                int i3 = 1;
                r7a r7aVar = this.b;
                switch (b) {
                    case 0:
                        y6a y6aVar = r7aVar.c0;
                        if (r7aVar.g()) {
                            if (r7aVar.d0) {
                                r7aVar.d0 = false;
                                cm.r(y6aVar);
                                r7aVar.l(!r7aVar.Z, true);
                                return;
                            }
                            r7aVar.d0 = true;
                            cm.g3(y6aVar, ViewConfiguration.getDoubleTapTimeout());
                            return;
                        } else if (r7aVar.W) {
                            r7aVar.k(!r7aVar.q0, true);
                            return;
                        } else {
                            r7aVar.m(true, true);
                            return;
                        }
                    case 1:
                        r7aVar.j();
                        r7aVar.f();
                        return;
                    case 2:
                        LaunchActivity launchActivity2 = r7aVar.a;
                        r7aVar.j();
                        if (r7aVar.y0) {
                            if (r7aVar.g()) {
                                r7aVar.m(false, true);
                                launchActivity2.setRequestedOrientation(-1);
                                return;
                            } else if (cm.R1()) {
                                r7aVar.m(true, true);
                                return;
                            } else {
                                if (r7aVar.V == r7aVar.h()) {
                                    r7aVar.m(true, true);
                                }
                                if (r7aVar.h()) {
                                    i3 = 6;
                                }
                                launchActivity2.setRequestedOrientation(i3);
                                return;
                            }
                        }
                        return;
                    default:
                        r7aVar.j();
                        rk5.g1(r7aVar.getContext(), new y6a(r7aVar, (byte) 5), false, false);
                        return;
                }
            }
        });
        linearLayout.addView(fk2Var, zdf.o(104, 92));
        linearLayout.addView(fk2Var2, zdf.o(104, 92));
        linearLayout.addView(fk2Var3, zdf.o(104, 92));
        q7aVar.addView(linearLayout);
        UndoView undoView = new UndoView(launchActivity);
        this.M = undoView;
        q7aVar.addView(undoView, new FrameLayout.LayoutParams(-1, -2));
        q7aVar.addView(i3bVar, new FrameLayout.LayoutParams(-1, -1));
        e7a e7aVar = new e7a(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(q7aVar, e7aVar);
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

    public static void o(ee eeVar) {
        eeVar.k(j6c.v0(null, j6c.dh, false));
        eeVar.show();
        eeVar.p(j6c.v0(null, j6c.Wg, false));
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
        z2b z2bVar = this.I;
        z2bVar.setAlpha(f);
        z2bVar.setVisibility(i);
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
        alertDialog$Builder.a.M = j6c.Yg;
        return alertDialog$Builder;
    }

    public final EditTextBoldCursor d(AlertDialog$Builder alertDialog$Builder, CharSequence charSequence) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(j6c.Q(getContext()));
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i = j6c.Wg;
        editTextBoldCursor.setTextColor(j6c.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(j6c.v0(null, j6c.Xg, false));
        editTextBoldCursor.setCursorColor(j6c.v0(null, i, false));
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setHint(charSequence);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, cm.M(4.0f), 0, 0);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(editTextBoldCursor, zdf.t(-1, 36, 51, 24, 6, 24, 12));
        alertDialog$Builder.n(linearLayout);
        return editTextBoldCursor;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        String M0;
        int i4;
        int i5 = v18.x2;
        bg2 bg2Var = this.c;
        if (i == i5) {
            if (bg2Var.b.id == ((Long) objArr[1]).longValue()) {
                if (bg2Var.b instanceof TLRPC.TL_groupCallDiscarded) {
                    dismiss();
                } else {
                    s();
                }
            }
        } else if (i == v18.V) {
            if (((TLRPC.ChatFull) objArr[0]).id == bg2Var.c) {
                s();
            }
        } else if (i == v18.O0) {
            if (((Integer) objArr[0]).intValue() == 6) {
                String str = (String) objArr[1];
                boolean W = dg2.W(this.d);
                if ("GROUPCALL_PARTICIPANTS_TOO_MUCH".equals(str)) {
                    if (W) {
                        i4 = 2131742970;
                    } else {
                        i4 = 2131742837;
                    }
                    M0 = on6.M0(i4, null);
                } else if (!"ANONYMOUS_CALLS_DISABLED".equals(str) && !"GROUPCALL_ANONYMOUS_FORBIDDEN".equals(str)) {
                    M0 = y40.k(new StringBuilder(on6.M0(2131751064, null)), "\n", str);
                } else {
                    if (W) {
                        i3 = 2131742996;
                    } else {
                        i3 = 2131742888;
                    }
                    M0 = on6.M0(i3, null);
                }
                AlertDialog$Builder c = c();
                ee eeVar = c.a;
                eeVar.V = on6.M0(2131742824, null);
                eeVar.X = M0;
                c.j(on6.M0(2131747437, null), null);
                c.i(new c7a(this, (byte) 1));
                try {
                    o(eeVar);
                } catch (Exception unused) {
                }
            }
        } else if (i == v18.E2 && VoIPService.getSharedInstance() == null) {
            dismiss();
        }
    }

    @Override
    public final void dismiss() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        cm.r(this.t0);
        this.d0 = false;
        cm.r(this.c0);
        cm.r(this.P0);
        cm.r(this.Q0);
        cm.r(this.R0);
        m7a m7aVar = this.N0;
        if (m7aVar != null) {
            m7aVar.dismiss();
        }
        y6a y6aVar = new y6a(this, (byte) 0);
        q7a q7aVar = this.f;
        r7a r7aVar = q7aVar.S;
        r7aVar.K0 = true;
        r7aVar.u();
        if (!r7aVar.W && q7aVar.getHeight() != 0) {
            q7aVar.a(q7aVar.getHeight() - r7aVar.h0, 250L, y6aVar);
        } else {
            q7aVar.animate().alpha(0.0f).setDuration(150L).withEndAction(y6aVar).start();
        }
    }

    public final void e() {
        this.N.a(false);
        this.r.i(null);
        this.M0 = true;
        cm.r(this.t0);
        this.d0 = false;
        cm.r(this.c0);
        cm.r(this.P0);
        cm.r(this.Q0);
        cm.r(this.R0);
        if (T0 == this) {
            T0 = null;
        }
        v();
        k5 k5Var = this.b;
        int i = k5Var.a;
        int i2 = k5Var.a;
        v18.f(i).n(this, v18.x2);
        v18.f(i2).n(this, v18.O0);
        v18.f(i2).n(this, v18.V);
        v18.e().n(this, v18.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        y6a y6aVar = this.O0;
        LaunchActivity launchActivity = this.a;
        launchActivity.d1.remove(y6aVar);
        launchActivity.setRequestedOrientation(-1);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        rk5.s5 = false;
        v18.e().k(v18.G2, new Object[0]);
        yl5.k(launchActivity);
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
        ep7 s1 = ep7.s1(i);
        String K = dg2.K(this.d, false);
        if (dg2.t0(this.d)) {
            if (TextUtils.isEmpty(K)) {
                o = null;
            } else {
                o = ny6.o(s1.S2, "/", K, new StringBuilder());
            }
            TL_phone.exportGroupCallInvite exportgroupcallinvite = new TL_phone.exportGroupCallInvite();
            bg2 bg2Var = this.c;
            exportgroupcallinvite.call = bg2Var.h(bg2Var.a);
            ConnectionsManager.getInstance(i2).sendRequest(exportgroupcallinvite, new ym7(this, o, (byte) 18));
        } else if (!TextUtils.isEmpty(K)) {
            i(ny6.o(s1.S2, "/", K, new StringBuilder()), true);
        } else {
            TLRPC.ChatFull N0 = s1.N0(this.d.id);
            if (N0 != null && (tL_chatInviteExported = N0.exported_invite) != null && !TextUtils.isEmpty(tL_chatInviteExported.link)) {
                i(N0.exported_invite.link, true);
                return;
            }
            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
            tL_messages_exportChatInvite.peer = ep7.l1(this.d);
            ConnectionsManager.getInstance(i2).sendRequest(tL_messages_exportChatInvite, new ym7(this, N0, (byte) 19));
        }
    }

    public final boolean g() {
        if (this.W) {
            if (cm.R1() || this.V == h()) {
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
                if (dg2.W(this.d)) {
                    i = 2131742998;
                } else {
                    i = 2131742890;
                }
                str2 = on6.a0(null, null, i, str);
            } else {
                str2 = str;
            }
            m7a m7aVar = new m7a(this, getContext(), str2, str);
            this.N0 = m7aVar;
            m7aVar.m2 = new it8(this, (byte) 12);
            m7aVar.setOnDismissListener(new c7a(this, (byte) 0));
            this.N0.show();
        }
    }

    public final void j() {
        y6a y6aVar = this.t0;
        cm.r(y6aVar);
        if (this.W && this.q0 && !this.M0) {
            cm.g3(y6aVar, 3000L);
        }
    }

    public final void k(boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7a.k(boolean, boolean):void");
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
                this.b0.setInterpolator(i83.f);
                this.b0.addUpdateListener(new a7a(this, (byte) 2));
                this.b0.addListener(new l7a(this, (byte) 0));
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
        cm.r(this.c0);
        if (!z) {
            l(false, z2);
        }
        q7a q7aVar = this.f;
        q7aVar.i();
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
        if (z2 && q7aVar.getWidth() > 0) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.X, f);
            this.Y = ofFloat;
            ofFloat.setDuration(250L);
            this.Y.setInterpolator(i83.f);
            this.Y.addUpdateListener(new a7a(this, (byte) 0));
            this.Y.addListener(new l7a(this, (byte) 1));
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
        this.I.f0();
        hn0 hn0Var = (hn0) this.K.c;
        hn0Var.updateColors();
        hn0Var.invalidateSelf();
        hn0 hn0Var2 = (hn0) this.L.c;
        hn0Var2.updateColors();
        hn0Var2.invalidateSelf();
        u();
        a(this.r0);
        q7a q7aVar = this.f;
        q7aVar.requestLayout();
        q7aVar.invalidate();
    }

    @Override
    public final void onBackPressed() {
        i3b i3bVar = this.N;
        if (i3bVar.L) {
            i3bVar.a(true);
        } else if (this.W) {
            m(false, true);
            this.a.setRequestedOrientation(-1);
        } else {
            dismiss();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        opf dodVar;
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        q7a q7aVar = this.f;
        setContentView(q7aVar, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.flags = (-2147286656) | i;
        attributes.softInputMode = 48;
        boolean z = g31.a;
        attributes.flags = i | (-2147278464);
        cm.i2();
        cm.m(attributes);
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 >= 30) {
            attributes.setFitInsetsTypes(0);
        }
        window.setAttributes(attributes);
        q7aVar.setSystemUiVisibility(1792);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i2 >= 29) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        kpf.a(window);
        if ((this.a.getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0) {
            z2 = true;
        }
        this.p0 = z2;
        kf8 kf8Var = new kf8(window.getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            dodVar = new fod(window, kf8Var);
        } else if (i3 >= 30) {
            dodVar = new fod(window, kf8Var);
        } else if (i3 >= 26) {
            dodVar = new dod(window, kf8Var);
        } else {
            dodVar = new dod(window, kf8Var);
        }
        dodVar.d();
        dodVar.f();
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
            this.B0.addUpdateListener(new a7a(this, (byte) 3));
            this.B0.start();
        }
        r();
    }

    public final void q() {
        if (this.M0) {
            return;
        }
        bg2 bg2Var = this.c;
        boolean z = bg2Var.w;
        c8 c8Var = this.S;
        if (z) {
            c8Var.setSubtext(cm.h0(ConnectionsManager.getInstance(this.b.a).getCurrentTime() - bg2Var.b.record_start_date, false, false));
            cm.g3(this.R0, 1000L);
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
            i = 2131232840;
        } else {
            i = 2131232838;
        }
        if (!this.y0) {
            i2 = 2131742910;
        } else if (g) {
            i2 = 2131742878;
        } else {
            i2 = 2131742896;
        }
        String M0 = on6.M0(i2, null);
        fk2 fk2Var = this.L;
        ((ImageView) fk2Var.b).setImageResource(i);
        ((TextView) fk2Var.d).setText(M0);
        fk2Var.setContentDescription(M0);
        boolean z = this.y0;
        ((ImageView) fk2Var.b).setEnabled(z);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        fk2Var.setAlpha(f);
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
        ep7 s1 = ep7.s1(this.b.a);
        bg2 bg2Var = this.c;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(bg2Var.c));
        if (M0 != null) {
            this.d = M0;
        }
        if (!TextUtils.isEmpty(bg2Var.b.title)) {
            str = bg2Var.b.title;
        } else {
            TLRPC.Chat chat = this.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
        }
        z2b z2bVar = this.I;
        if (!TextUtils.equals(z2bVar.getTitle(), str)) {
            z2bVar.setTitle(str);
        }
        if (z2bVar.getTitleTextView() != null && (z2bVar.getTitleTextView().getRightDrawable() == null || this.z0 != bg2Var.w)) {
            this.z0 = bg2Var.w;
            z2bVar.getTitleTextView().i(null);
            z2bVar.getTitleTextView().i(this.O);
        }
        boolean z2 = false;
        z2bVar.setSubtitle(on6.G(bg2Var.b.participants_count, "ViewersWatching", new Object[0]));
        boolean w = dg2.w(14, this.d);
        if (!dg2.t0(this.d) && !dg2.y(3, this.d)) {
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
        if (bg2Var.w) {
            i5 = 2131742841;
        } else {
            i5 = 2131742866;
        }
        c8Var.setText(on6.M0(i5, null));
        if (dg2.t0(this.d) || (dg2.N(this.d) && dg2.w(3, this.d))) {
            z2 = true;
        }
        fk2 fk2Var = this.K;
        ((ImageView) fk2Var.b).setEnabled(z2);
        if (z2) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        fk2Var.setAlpha(f);
        cm.r(this.R0);
        q();
        p();
    }

    @Override
    public final void show() {
        zt8 zt8Var;
        super.show();
        k5 k5Var = this.b;
        v18.f(k5Var.a).a(this, v18.x2);
        v18.f(k5Var.a).a(this, v18.O0);
        v18.f(k5Var.a).a(this, v18.V);
        v18.e().a(this, v18.E2);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        this.a.d1.add(this.O0);
        v7a v7aVar = v7a.w;
        if (v7aVar != null && (zt8Var = v7aVar.a) != null && zt8Var.g()) {
            v7a v7aVar2 = v7a.w;
            if (v7aVar2.a != null) {
                xt8 xt8Var = v7aVar2.e;
                v7aVar2.e = null;
                v7aVar2.b.a = null;
                v7aVar2.a.a(new tv9(v7aVar2, xt8Var, (byte) 3));
                cm.f3(new us6((byte) 22));
            }
        }
        rk5.s5 = true;
        v18.e().k(v18.G2, new Object[0]);
        yl5.k(this.a);
        this.f.R = true;
        v();
        s();
        cm.g3(this.P0, 15000L);
        cm.g3(this.Q0, 2000L);
    }

    public final void t() {
        opf dodVar;
        boolean z;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        kf8 kf8Var = new kf8(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            dodVar = new fod(window, kf8Var);
        } else if (i >= 30) {
            dodVar = new fod(window, kf8Var);
        } else if (i >= 26) {
            dodVar = new dod(window, kf8Var);
        } else {
            dodVar = new dod(window, kf8Var);
        }
        if (!this.W && this.p0 && this.f.g() > this.U.b / 2) {
            z = true;
        } else {
            z = false;
        }
        dodVar.e(z);
        if (g() && !this.q0) {
            dodVar.a();
        } else {
            dodVar.g();
        }
    }

    public final void u() {
        boolean z;
        View findViewById;
        int i = 0;
        if (!this.M0 && !this.K0) {
            q7a q7aVar = this.f;
            if (q7aVar.isShown() && q7aVar.getAlpha() >= 1.0f && q7aVar.getTranslationY() == 0.0f && (this.X >= 1.0f || q7aVar.g() <= 0)) {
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
