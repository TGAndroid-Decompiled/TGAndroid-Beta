package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public abstract class m0b extends FrameLayout implements c6c, r18, uk3, vm9 {
    public static final int[] h2 = {0, 1, 2, 4};
    public static final il3 i2 = new il3((byte) 3);
    public static final int[] j2 = {2, 3, 4, 5, 6, 9};
    public static final int k2 = cm.M(7.0f);
    public static final int l2 = cm.M(7.0f) + cm.M(14.0f);
    public final fya A0;
    public boolean A1;
    public final hn1 B0;
    public int B1;
    public AnimatorSet C0;
    public AnimatorSet C1;
    public final pwa D0;
    public final SparseArray D1;
    public final ArrayList E0;
    public long E1;
    public float F0;
    public boolean F1;
    public final ep3 G0;
    public int G1;
    public final bza H;
    public final FrameLayout H0;
    public final oya H1;
    public final zya I;
    public final eya I0;
    public onb I1;
    public final xya J;
    public final int J0;
    public float J1;
    public final xza K;
    public final Paint K0;
    public boolean K1;
    public final yza L;
    public boolean L0;
    public SpannableStringBuilder L1;
    public final rya M;
    public boolean M0;
    public int M1;
    public final lxa N;
    public vk9 N0;
    public lza N1;
    public final mxa O;
    public final int[] O0;
    public jn0 O1;
    public final pxa P;
    public int P0;
    public m69 P1;
    public final yya Q;
    public final SparseArray[] Q0;
    public boolean Q1;
    public final e66 R;
    public int R0;
    public int R1;
    public final tya S;
    public boolean S0;
    public int S1;
    public final vya T;
    public long T0;
    public int T1;
    public final iza U;
    public TLRPC.ChatFull U0;
    public int U1;
    public final iza V;
    public TLRPC.UserFull V0;
    public b95 V1;
    public final iza W;
    public AnimatorSet W0;
    public float W1;
    public boolean X0;
    public final RectF X1;
    public boolean Y0;
    public Runnable Y1;
    public boolean Z0;
    public int Z1;
    public boolean a;
    public final fza a0;
    public final long a1;
    public final HashMap a2;
    public final js4 b;
    public final hza[] b0;
    public boolean b1;
    public final HashMap b2;
    public final boolean c;
    public final t7 c0;
    public boolean c1;
    public int c2;
    public final long d;
    public final t7 d0;
    public final int[] d1;
    public int d2;
    public final a e;
    public final t7 e0;
    public final wxa e1;
    public boolean e2;
    public final z2b f;
    public float f0;
    public float f1;
    public int f2;
    public float g0;
    public final b0b[] g1;
    public int g2;
    public final g3b h;
    public final TextView h0;
    public final e0b h1;
    public final ImageView i0;
    public final e i1;
    public final ei9 j0;
    public int j1;
    public final t7 k0;
    public boolean k1;
    public final t7 l0;
    public boolean l1;
    public final t7 m0;
    public int m1;
    public final g0b n;
    public final t7 n0;
    public int n1;
    public byte o0;
    public VelocityTracker o1;
    public final Drawable p0;
    public boolean p1;
    public boolean q0;
    public final aza q1;
    public final a0b r;
    public final NumberTextView r0;
    public pr5 r1;
    public final zza s;
    public final LinearLayout s0;
    public final f6c s1;
    public final ImageView t0;
    public final y95 t1;
    public final af0 u0;
    public final zpa u1;
    public final ArrayList v0;
    public boolean v1;
    public final zza w;
    public final ArrayList w0;
    public ArrayList w1;
    public final zza x;
    public final ArrayList x0;
    public e59 x1;
    public final vza y;
    public final ArrayList y0;
    public final c3b y1;
    public final hya z0;
    public int z1;

    public m0b(android.content.Context r43, long r44, defpackage.e0b r46, int r47, java.util.ArrayList r48, org.telegram.tgnet.TLRPC.ChatFull r49, org.telegram.tgnet.TLRPC.UserFull r50, int r51, int r52, org.telegram.ui.ActionBar.e r53, defpackage.aza r54, int r55, defpackage.f6c r56, defpackage.jn0 r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0b.<init>(android.content.Context, long, e0b, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, aza, int, f6c, jn0):void");
    }

    public static xi G(int i, long j, f6c f6cVar, Context context) {
        xi xiVar = new xi(context, f6cVar);
        ImageView imageView = (ImageView) xiVar.d;
        TextView textView = (TextView) xiVar.c;
        if (i == 0) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747806, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747808, null));
            return xiVar;
        } else if (i == 1) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747767, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747768, null));
            return xiVar;
        } else if (i == 2) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747762, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747763, null));
            return xiVar;
        } else if (i == 3) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747764, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747765, null));
            return xiVar;
        } else if (i == 4) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747769, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747770, null));
            return xiVar;
        } else if (i == 5) {
            if (gl3.B(j)) {
                textView.setText(on6.M0(2131747766, null));
                return xiVar;
            }
            textView.setText(on6.M0(2131747818, null));
            return xiVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(on6.M0(2131747816, null));
            return xiVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return xiVar;
        }
    }

    public static void J1(qxa qxaVar, int i) {
        int i3;
        int i4;
        if (q0(qxaVar) && i > 0) {
            rxa rxaVar = qxaVar.s;
            z32 z32Var = qxaVar.N;
            int i5 = rxaVar.J;
            z32Var.b(i, d0(i5), i5, d0(i5));
            i3 = z32Var.d;
            i4 = z32Var.e;
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (qxaVar.h.getPaddingLeft() == i3 && qxaVar.h.getPaddingRight() == i4) {
            return;
        }
        txa txaVar = qxaVar.h;
        txaVar.setPadding(i3, txaVar.getPaddingTop(), i4, qxaVar.h.getPaddingBottom());
    }

    public static int Q(View view) {
        if (view instanceof p0b) {
            return ((p0b) view).getMessageId();
        }
        if (view instanceof jwa) {
            return ((jwa) view).getMessage().f1();
        }
        if (view instanceof fwa) {
            return ((fwa) view).getMessage().f1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab Y(int i, boolean z) {
        if (i != 8 && i != 14 && !z) {
            return null;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 8) {
                                    if (i != 14) {
                                        return null;
                                    }
                                    return new TLRPC.TL_profileTabGifts();
                                }
                                return new TLRPC.TL_profileTabPosts();
                            }
                            return new TLRPC.TL_profileTabGifs();
                        }
                        return new TLRPC.TL_profileTabMusic();
                    }
                    return new TLRPC.TL_profileTabLinks();
                }
                return new TLRPC.TL_profileTabVoice();
            }
            return new TLRPC.TL_profileTabFiles();
        }
        return new TLRPC.TL_profileTabMedia();
    }

    public static int Z(TLRPC.ProfileTab profileTab) {
        if (profileTab instanceof TLRPC.TL_profileTabPosts) {
            return 8;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMedia) {
            return 0;
        }
        if (profileTab instanceof TLRPC.TL_profileTabGifts) {
            return 14;
        }
        if (profileTab instanceof TLRPC.TL_profileTabMusic) {
            return 4;
        }
        if (profileTab instanceof TLRPC.TL_profileTabVoice) {
            return 2;
        }
        if (profileTab instanceof TLRPC.TL_profileTabLinks) {
            return 3;
        }
        if (profileTab instanceof TLRPC.TL_profileTabFiles) {
            return 1;
        }
        if (profileTab instanceof TLRPC.TL_profileTabGifs) {
            return 5;
        }
        return -1;
    }

    public static vnb b(m0b m0bVar) {
        return m0bVar.getStoriesController();
    }

    public static int d0(int i) {
        float f;
        if (i >= 9) {
            f = 1.0f;
        } else {
            f = 2.0f;
        }
        return cm.M(f);
    }

    public long getPlaylistTopicId() {
        if (dg2.b0(this.i1.getCurrentAccount(), this.a1)) {
            return this.d;
        }
        return 0L;
    }

    private j0b getReorderingAlbumAdapter() {
        return y1(x1(getClosestTab())).c;
    }

    public vnb getStoriesController() {
        return ep7.s1(this.i1.getCurrentAccount()).O1();
    }

    public static int j1(bn9 bn9Var) {
        int i = 0;
        if (bn9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = bn9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof p0b) {
            bn9Var.getLayoutManager().getClass();
            i = ((on9) childAt.getLayoutParams()).b.bottom;
        }
        return measuredHeight + i;
    }

    public static boolean l0(int i) {
        if (i != 8 && i != 9 && !y0(i)) {
            return false;
        }
        return true;
    }

    public static void p1(int i, View view) {
        if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.topMargin != i) {
                marginLayoutParams.topMargin = i;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static boolean q0(hza hzaVar) {
        txa txaVar;
        if (hzaVar != null && (txaVar = hzaVar.h) != null && (txaVar.getAdapter() instanceof g0b)) {
            return true;
        }
        return false;
    }

    public static void r1(hza hzaVar, b0b[] b0bVarArr, boolean z) {
        gka gkaVar;
        if (z) {
            if (hwa.r1 > 0 && hzaVar.H == null && !hzaVar.J && hzaVar.h.getFastScroll() != null && hzaVar.h.getFastScroll().e0 && hzaVar.h.getFastScroll().getVisibility() == 0 && b0bVarArr[0].c() >= 50) {
                int i = hwa.r1;
                int i3 = i - 1;
                if (i != i3) {
                    hwa.r1 = i3;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", hwa.r1).apply();
                }
                hzaVar.J = true;
                Context context = hzaVar.getContext();
                d79 d79Var = new d79(context, (byte) 6);
                TextView textView = new TextView(context);
                nk4.u(14.0f, 2131745006, 1, textView, null);
                textView.setMaxLines(3);
                int i4 = j6c.ag;
                m7c.X(textView, i4, null);
                int M = cm.M(6.0f);
                int i5 = j6c.bg;
                ShapeDrawable Y = j6c.Y(M, j6c.v0(null, i5, false));
                i7c M2 = m7c.M(i5);
                d79Var.setBackground(Y);
                m7c.j(d79Var, Y, M2, null, null);
                d79Var.addView(textView, zdf.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(lq2.o(j6c.v0(null, i4, false), 76));
                paint2.setColor(j6c.v0(null, i4, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, cm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                d79Var.addView((View) view, zdf.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                hzaVar.H = d79Var;
                hzaVar.addView(d79Var, zdf.c(-2.0f, -2));
                hzaVar.H.setAlpha(0.0f);
                hzaVar.H.setScaleX(0.8f);
                hzaVar.H.setScaleY(0.8f);
                hzaVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                hzaVar.invalidate();
                gka gkaVar2 = new gka(hzaVar, d79Var, (byte) 11);
                hzaVar.I = gkaVar2;
                cm.g3(gkaVar2, 4000L);
            }
        } else if (hzaVar.H != null && (gkaVar = hzaVar.I) != null) {
            cm.r(gkaVar);
            hzaVar.I.run();
            hzaVar.I = null;
            hzaVar.H = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        z2b z2bVar = this.f;
        if (z2bVar != null) {
            z2bVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(gza gzaVar) {
        if (this.Q1 && gzaVar != null) {
            gzaVar.n3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gzaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i3 = -this.S1;
                if (i != i3 || marginLayoutParams.bottomMargin != (-this.T1)) {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.bottomMargin = -this.T1;
                    gzaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        c3b c3bVar = this.y1;
        if (c3bVar != null) {
            c3bVar.c(z, true);
            return;
        }
        TextView textView = this.h0;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        ViewPropertyAnimator animate = textView.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.4f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.4f;
        }
        scaleX.scaleY(f3).withEndAction(new axa(this, z, (byte) 1)).start();
    }

    public void setSearchItemVisibility(int i) {
        t7 t7Var = this.e0;
        if (t7Var == null) {
            return;
        }
        if (this.f != null) {
            B(true, true);
        } else {
            t7Var.setVisibility(i);
        }
    }

    public static boolean y0(int i) {
        if ((i & (-65536)) == 65536) {
            return true;
        }
        return false;
    }

    public final void A(defpackage.hza r35, defpackage.bn9 r36, defpackage.ug6 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0b.A(hza, bn9, ug6):void");
    }

    public final void A0(int i, int i3, int i4, boolean z) {
        w();
        b0b[] b0bVarArr = this.g1;
        b0bVarArr[i].a.clear();
        b0bVarArr[i].b[0].clear();
        b0bVarArr[i].b[1].clear();
        b0b b0bVar = b0bVarArr[i];
        b0bVar.j[0] = i3;
        b0bVar.i[0] = false;
        b0bVar.l = false;
        b0bVar.m = i4;
        b0bVar.n = (b0bVar.c() - i4) - 1;
        b0b b0bVar2 = b0bVarArr[i];
        if (b0bVar2.n < 0) {
            b0bVar2.n = 0;
        }
        b0bVar2.k = i3;
        b0bVar2.o = true;
        b0bVar2.g = false;
        b0bVar2.p++;
        hza P = P(i);
        if (P != null && P.h.getAdapter() != null) {
            P.h.getAdapter().f();
        }
        if (z) {
            w();
            int i5 = 0;
            while (true) {
                hza[] hzaVarArr = this.b0;
                if (i5 < hzaVarArr.length) {
                    hza hzaVar = hzaVarArr[i5];
                    if (hzaVar.y == i) {
                        hzaVar.s.g1(Math.min(b0bVarArr[i].c() - 1, b0bVarArr[i].m), 0);
                    }
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final j0b A1(int i) {
        l0b z1;
        if (i == 8) {
            return this.S;
        }
        if (i == 9) {
            return this.T;
        }
        if (y0(i) && (z1 = z1(i)) != null) {
            return z1.c;
        }
        return null;
    }

    public final void B(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z5 = false;
            if (this.e2 && !t0()) {
                z3 = true;
            } else {
                z3 = false;
            }
            t7 t7Var = this.e0;
            if (t7Var != null) {
                if (z3 && q() && (u0(closestTab) || (closestTab == 11 && j0()))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ((g3b) t7Var).Y(z4, z);
            }
            g3b g3bVar = this.h;
            if (g3bVar != null) {
                if (z3 && q() && !m0() && g0(closestTab)) {
                    z5 = true;
                }
                g3bVar.Y(z5, z2);
            }
        }
    }

    public final void B0(String str) {
        getStoriesController().q(this.a1, str, new jxa(this, (byte) 0));
    }

    public final int B1(gn9 gn9Var) {
        if (gn9Var == this.S) {
            return 8;
        }
        if (gn9Var == this.T) {
            return 9;
        }
        for (l0b l0bVar : this.a2.values()) {
            if (l0bVar.c == gn9Var) {
                return l0bVar.a;
            }
        }
        return -1;
    }

    public final void C() {
        char c;
        char c2;
        float abs;
        View childAt;
        int U;
        float f;
        float measuredWidth;
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[0];
        if (hzaVar != null && hzaVarArr[1] != null) {
            float f2 = 0.0f;
            pxa pxaVar = this.P;
            if (pxaVar != null) {
                if (l0(hzaVar.y) && hzaVarArr[0].y != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (hzaVarArr[1].getVisibility() == 0) {
                    if (l0(hzaVarArr[1].y) && hzaVarArr[1].y != 9) {
                        c2 = 1;
                    } else {
                        c2 = 0;
                    }
                } else {
                    c2 = c;
                }
                if (c == c2) {
                    if (c != 0) {
                        measuredWidth = 0.0f;
                        abs = 1.0f;
                    } else {
                        measuredWidth = hzaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    pxaVar.setTranslationX(measuredWidth);
                } else {
                    pxaVar.setTranslationX(hzaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(pxaVar.getTranslationX()) / pxaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < hzaVarArr.length; i++) {
                    if (hzaVarArr[i].getVisibility() == 0) {
                        txa txaVar = hzaVarArr[i].h;
                        if (txaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = txaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            U = -1;
                        } else {
                            U = RecyclerView.U(childAt);
                        }
                        if (hzaVarArr[i].e()) {
                            f = Math.max(-cm.M(48.0f), hzaVarArr[i].d() - txaVar.getPaddingTop());
                        } else if (U == 0) {
                            f = childAt.getY() - txaVar.getPaddingTop();
                        } else if (txaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -cm.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (hzaVarArr[i].getTranslationX() / hzaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / cm.O(48.0f)));
                float U1 = cm.U1(0.9f, 1.0f, l);
                pxaVar.setAlpha(l);
                pxaVar.setScaleX(U1);
                pxaVar.setScaleY(U1);
                pxaVar.setTranslationY(this.z1 + f3);
                f2 = abs;
            }
            ep3 ep3Var = this.G0;
            if (ep3Var != null) {
                ep3Var.setTranslationY(this.z1);
            }
            if (this.J1 != f2) {
                this.J1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(TL_stories.StoryItem storyItem, pnb pnbVar) {
        getStoriesController().b(pnbVar.a, this.a1, storyItem);
        cm.g3(new gka(this, pnbVar, (byte) 13), 100L);
    }

    public final void C1(boolean z) {
        hza[] hzaVarArr;
        hza[] hzaVarArr2;
        t7 t7Var;
        un9 un9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        un9 un9Var2;
        int i;
        int i3;
        boolean z5;
        boolean z6;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z7;
        un9 un9Var3;
        int i9;
        int i10;
        boolean z8;
        int i11;
        boolean z9;
        int i12;
        boolean z10;
        boolean z11;
        int i13;
        un9 un9Var4;
        w();
        mxa mxaVar = this.O;
        if (mxaVar != null) {
            mxaVar.j();
        }
        int i14 = 0;
        while (true) {
            hzaVarArr = this.b0;
            if (i14 >= hzaVarArr.length) {
                break;
            }
            hzaVarArr[i14].h.I0();
            i14++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hzaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = cm.M(N0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        gn9 adapter = hzaVarArr[z ? 1 : 0].h.getAdapter();
        gn9 gn9Var = this.S;
        e66 e66Var = this.R;
        if (adapter == gn9Var) {
            e66Var.h(null);
        }
        boolean z12 = this.M0;
        z2b z2bVar = this.f;
        aza azaVar = this.q1;
        a aVar = this.e;
        String str = "";
        vza vzaVar = this.y;
        t7 t7Var2 = this.e0;
        int i15 = 100;
        if (z12 && this.L0) {
            hza hzaVar = hzaVarArr[z ? 1 : 0];
            if (hzaVar.f == null) {
                hzaVar.f = new un9();
            }
            hza hzaVar2 = hzaVarArr[z ? 1 : 0];
            un9 un9Var5 = hzaVar2.f;
            yza yzaVar = this.L;
            fza fzaVar = this.a0;
            iza izaVar = this.V;
            iza izaVar2 = this.W;
            iza izaVar3 = this.U;
            if (z) {
                int i16 = hzaVar2.y;
                if (i16 != 0) {
                    un9Var4 = un9Var5;
                    if (i16 != 2 && i16 != 5 && i16 != 6 && (i16 != 7 || azaVar.e0())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i17 = hzaVarArr[z ? 1 : 0].y;
                        if (i17 == 1) {
                            if (izaVar3 != null) {
                                izaVar3.G(str2, false);
                                if (adapter != izaVar3) {
                                    i1(adapter);
                                    hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar3);
                                }
                            }
                        } else if (i17 == 3) {
                            if (izaVar2 != null) {
                                izaVar2.G(str2, false);
                                if (adapter != izaVar2) {
                                    i1(adapter);
                                    hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar2);
                                }
                            }
                        } else if (i17 == 4) {
                            if (izaVar != null) {
                                izaVar.G(str2, false);
                                if (adapter != izaVar) {
                                    i1(adapter);
                                    hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar);
                                }
                            }
                        } else if (i17 == 7) {
                            if (fzaVar != null) {
                                fzaVar.F(str2, false);
                                if (adapter != fzaVar) {
                                    i1(adapter);
                                    hzaVarArr[z ? 1 : 0].h.setAdapter(fzaVar);
                                }
                            }
                        } else if (i17 == 11) {
                            if (yzaVar != null) {
                                yzaVar.E(this.N0, str2);
                                if (adapter != yzaVar) {
                                    i1(adapter);
                                    hzaVarArr[z ? 1 : 0].h.setAdapter(yzaVar);
                                }
                            }
                        } else if (i17 == 15 && vzaVar != null && adapter != vzaVar) {
                            i1(adapter);
                            txa txaVar = hzaVarArr[z ? 1 : 0].h;
                            vzaVar.r = txaVar;
                            txaVar.setAdapter(vzaVar);
                        }
                    }
                }
                this.M0 = false;
                fya fyaVar = this.A0;
                if (fyaVar != null) {
                    fyaVar.g(false);
                }
                this.L0 = false;
                C1(true);
                return;
            }
            un9Var4 = un9Var5;
            if (hzaVar2.h != null) {
                int i18 = hzaVar2.y;
                if (i18 == 1) {
                    if (adapter != izaVar3) {
                        i1(adapter);
                        hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar3);
                    }
                    izaVar3.f();
                } else if (i18 == 3) {
                    if (adapter != izaVar2) {
                        i1(adapter);
                        hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar2);
                    }
                    izaVar2.f();
                } else if (i18 == 4) {
                    if (adapter != izaVar) {
                        i1(adapter);
                        hzaVarArr[z ? 1 : 0].h.setAdapter(izaVar);
                    }
                    izaVar.f();
                } else if (i18 == 7) {
                    if (adapter != fzaVar) {
                        i1(adapter);
                        hzaVarArr[z ? 1 : 0].h.setAdapter(fzaVar);
                    }
                    fzaVar.f();
                } else if (i18 == 11) {
                    if (adapter != yzaVar) {
                        i1(adapter);
                        hzaVarArr[z ? 1 : 0].h.setAdapter(yzaVar);
                    }
                    yzaVar.f();
                }
            }
            hzaVarArr2 = hzaVarArr;
            t7Var = t7Var2;
            un9Var3 = un9Var4;
            i4 = 4;
            z4 = false;
            z7 = false;
            i6 = 8;
        } else {
            hza hzaVar3 = hzaVarArr[z ? 1 : 0];
            if (hzaVar3.e == null) {
                hzaVar3.e = new un9();
            }
            hza hzaVar4 = hzaVarArr[z ? 1 : 0];
            un9 un9Var6 = hzaVar4.e;
            hzaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i19 = hzaVarArr[z ? 1 : 0].y;
            if (i19 == 8 || y0(i19)) {
                layoutParams.topMargin = cm.M(N0());
            }
            txa txaVar2 = hzaVarArr[z ? 1 : 0].h;
            int paddingLeft = txaVar2.getPaddingLeft();
            hza hzaVar5 = hzaVarArr[z ? 1 : 0];
            hzaVarArr2 = hzaVarArr;
            txa txaVar3 = hzaVar5.h;
            int T = T(hzaVar5.y);
            txaVar3.l3 = T;
            int paddingRight = hzaVarArr2[z ? 1 : 0].h.getPaddingRight();
            txa txaVar4 = hzaVarArr2[z ? 1 : 0].h;
            int S = S(x0());
            txaVar4.m3 = S;
            txaVar2.setPadding(paddingLeft, T, paddingRight, S);
            int i20 = hzaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.d1;
            gn9 gn9Var2 = this.s;
            zya zyaVar = this.I;
            xza xzaVar = this.K;
            View view = this.N;
            rya ryaVar = this.M;
            t7Var = t7Var2;
            b0b[] b0bVarArr = this.g1;
            if (i20 == 0) {
                gn9 gn9Var3 = this.n;
                if (adapter != gn9Var3) {
                    i1(adapter);
                    hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var3);
                }
                int i21 = -cm.M(1.0f);
                layoutParams.rightMargin = i21;
                layoutParams.leftMargin = i21;
                b0b b0bVar = b0bVarArr[0];
                if (b0bVar.h && !b0bVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i15 = iArr[0];
                hzaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                un9Var = b0bVarArr[0].t;
                z4 = z10;
                z2 = false;
            } else {
                if (i20 == 1) {
                    b0b b0bVar2 = b0bVarArr[1];
                    if (b0bVar2.h && !b0bVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != gn9Var2) {
                        i1(adapter);
                        hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var2);
                    }
                } else if (i20 == 2) {
                    b0b b0bVar3 = b0bVarArr[2];
                    if (b0bVar3.h && !b0bVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gn9 gn9Var4 = this.w;
                    if (adapter != gn9Var4) {
                        i1(adapter);
                        hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var4);
                    }
                } else {
                    if (i20 == 3) {
                        gn9 gn9Var5 = this.r;
                        if (adapter != gn9Var5) {
                            i1(adapter);
                            hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var5);
                        }
                    } else if (i20 == 4) {
                        b0b b0bVar4 = b0bVarArr[4];
                        if (b0bVar4.h && !b0bVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        gn9 gn9Var6 = this.x;
                        if (adapter != gn9Var6) {
                            i1(adapter);
                            hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var6);
                        }
                    } else {
                        if (i20 == 5) {
                            gn9 gn9Var7 = this.H;
                            if (adapter != gn9Var7) {
                                i1(adapter);
                                hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var7);
                            }
                        } else if (i20 == 15) {
                            if (adapter != vzaVar) {
                                i1(adapter);
                                txa txaVar5 = hzaVarArr2[z ? 1 : 0].h;
                                vzaVar.r = txaVar5;
                                txaVar5.setAdapter(vzaVar);
                            }
                        } else if (i20 == 6) {
                            if (adapter != zyaVar) {
                                i1(adapter);
                                hzaVarArr2[z ? 1 : 0].h.setAdapter(zyaVar);
                            }
                        } else if (i20 == 7) {
                            gn9 gn9Var8 = this.Q;
                            if (adapter != gn9Var8) {
                                i1(adapter);
                                hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var8);
                            }
                        } else if (l0(i20)) {
                            gn9 A1 = A1(hzaVarArr2[z ? 1 : 0].y);
                            if (adapter != A1) {
                                i1(adapter);
                                hzaVarArr2[z ? 1 : 0].h.setAdapter(A1);
                                hzaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            hza hzaVar6 = hzaVarArr2[z ? 1 : 0];
                            if (hzaVar6.y != 9) {
                                e66Var.h(hzaVar6.h);
                            }
                            i15 = iArr[1];
                        } else {
                            int i22 = hzaVarArr2[z ? 1 : 0].y;
                            if (i22 == 10) {
                                gn9 gn9Var9 = this.J;
                                if (adapter != gn9Var9) {
                                    i1(adapter);
                                    hzaVarArr2[z ? 1 : 0].h.setAdapter(gn9Var9);
                                }
                            } else if (i22 == 11) {
                                if (adapter != xzaVar) {
                                    i1(adapter);
                                    hzaVarArr2[z ? 1 : 0].h.setAdapter(xzaVar);
                                    e66 e66Var2 = xzaVar.w;
                                    txa txaVar6 = hzaVarArr2[z ? 1 : 0].h;
                                    xzaVar.s = txaVar6;
                                    e66Var2.h(txaVar6);
                                }
                                un9Var = xzaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i22 == 12) {
                                if (adapter != null) {
                                    i1(adapter);
                                    hzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (ryaVar.getParent() != hzaVarArr2[z ? 1 : 0]) {
                                    cm.E2(ryaVar);
                                    hzaVarArr2[z ? 1 : 0].addView(ryaVar, zdf.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    p1(cm.M(56.0f) + this.R1, ryaVar);
                                }
                            } else if (i22 == 13) {
                                if (adapter != null) {
                                    i1(adapter);
                                    hzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != hzaVarArr2[z ? 1 : 0]) {
                                    cm.E2(view);
                                    hzaVarArr2[z ? 1 : 0].addView(view);
                                    p1(this.R1, view);
                                }
                            } else if (i22 == 14) {
                                if (adapter != null) {
                                    i1(adapter);
                                    hzaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (mxaVar != null && mxaVar.getParent() != hzaVarArr2[z ? 1 : 0]) {
                                    cm.E2(mxaVar);
                                    hzaVarArr2[z ? 1 : 0].addView(mxaVar);
                                    hzaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        un9Var = un9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    un9Var = un9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                un9Var = un9Var6;
                z2 = true;
            }
            M1(hzaVarArr2[z ? 1 : 0]);
            if (z2) {
                hzaVarArr2[z ? 1 : 0].h.setSections(false);
                un9Var2 = un9Var;
            } else {
                txa txaVar7 = hzaVarArr2[z ? 1 : 0].h;
                txaVar7.getClass();
                un9Var2 = un9Var;
                m7c.l(txaVar7, 20, j6c.c6, txaVar7.r2);
                txaVar7.X2 = false;
                txaVar7.L2 = null;
                txaVar7.M2 = null;
                txaVar7.P2 = 0.0f;
                txaVar7.Q2 = null;
                txaVar7.R2 = null;
                txaVar7.N2 = null;
                nm9 nm9Var = txaVar7.K2;
                if (nm9Var != null) {
                    txaVar7.v0(nm9Var);
                    txaVar7.K2 = null;
                }
                ul0 ul0Var = txaVar7.V2;
                if (ul0Var != null) {
                    txaVar7.v0(ul0Var);
                    txaVar7.V2 = null;
                }
            }
            L1(hzaVarArr2[z ? 1 : 0]);
            hza hzaVar7 = hzaVarArr2[z ? 1 : 0];
            int i23 = hzaVar7.y;
            txa txaVar8 = hzaVar7.h;
            if (i23 == 11) {
                txaVar8.setItemAnimator(hzaVar7.d);
            } else {
                txaVar8.setItemAnimator(null);
                if (xzaVar != null && hzaVarArr2[z ? 1 : 0].h == xzaVar.s) {
                    e66 e66Var3 = xzaVar.w;
                    xzaVar.s = null;
                    e66Var3.h(null);
                }
            }
            if (ryaVar != null && hzaVarArr2[z ? 1 : 0].y != 12 && ryaVar.getParent() == hzaVarArr2[z ? 1 : 0]) {
                ryaVar.a.onRemoveFromParent();
                hzaVarArr2[z ? 1 : 0].removeView(ryaVar);
            }
            if (view != null && hzaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                hza hzaVar8 = hzaVarArr2[z ? 1 : 0];
                if (parent == hzaVar8) {
                    hzaVar8.removeView(view);
                }
            }
            if (mxaVar != null && hzaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = mxaVar.getParent();
                hza hzaVar9 = hzaVarArr2[z ? 1 : 0];
                if (parent2 == hzaVar9) {
                    hzaVar9.removeView(mxaVar);
                }
            }
            int i24 = hzaVarArr2[z ? 1 : 0].y;
            if (i24 != 0 && i24 != 11 && !l0(i24) && (i9 = hzaVarArr2[z ? 1 : 0].y) != 2 && i9 != 5 && i9 != 6 && ((i9 != 7 || azaVar.e0()) && (i10 = hzaVarArr2[z ? 1 : 0].y) != 10 && i10 != 13 && i10 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (z2bVar != null) {
                            z9 = z2bVar.Q;
                        } else {
                            z9 = aVar.r0;
                        }
                        if (!z9) {
                            if (q()) {
                                this.o0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                if (x0()) {
                                    i12 = 8;
                                } else {
                                    i12 = 4;
                                }
                                setSearchItemVisibility(i12);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.f0 = V(f);
                            O1(1.0f - f);
                            z8 = false;
                        }
                    }
                    z8 = false;
                    this.o0 = (byte) 0;
                    this.f0 = 1.0f;
                } else {
                    z8 = false;
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (q()) {
                            this.o0 = (byte) 0;
                            this.f0 = 1.0f;
                            setSearchItemVisibility(0);
                        } else {
                            if (x0()) {
                                i11 = 8;
                            } else {
                                i11 = 4;
                            }
                            setSearchItemVisibility(i11);
                            this.f0 = 0.0f;
                        }
                    }
                }
                K1(z8);
            } else if (z) {
                this.o0 = (byte) 2;
            } else {
                this.o0 = (byte) 0;
                if (t7Var != null) {
                    if (!x0() && !this.M0) {
                        i = 4;
                    } else {
                        i = 8;
                    }
                    setSearchItemVisibility(i);
                }
            }
            int i25 = hzaVarArr2[z ? 1 : 0].y;
            if (i25 == 6) {
                if (!zyaVar.e && !zyaVar.h && zyaVar.d.isEmpty()) {
                    zyaVar.E(0L);
                }
            } else if (i25 != 7) {
                if (l0(i25)) {
                    j0b A12 = A1(hzaVarArr2[z ? 1 : 0].y);
                    if (A12 != null) {
                        onb onbVar = A12.s;
                        A12.Q();
                        dya dyaVar = hzaVarArr2[z ? 1 : 0].r;
                        if (onbVar != null && (onbVar.k() || (e0() && onbVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        dyaVar.e(z5, z);
                        if (onbVar != null && onbVar.g() > 0 && !v0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i26 = hzaVarArr2[z ? 1 : 0].y;
                    if (i26 != 10 && i26 != 11 && i26 != 12 && i26 != 13 && i26 != 14) {
                        if (i26 == 15) {
                            i26 = 8;
                        }
                        b0b b0bVar5 = b0bVarArr[i26];
                        if (!b0bVar5.g && !b0bVar5.i[0] && b0bVar5.a.isEmpty()) {
                            b0bVarArr[i26].g = true;
                            gn9Var2.f();
                            if (i26 == 0) {
                                byte b = b0bVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.i1;
                                eVar.getMediaDataController().Q0(this.a1, 50, 0, 0, i3, this.d, 1, eVar.getClassGuid(), b0bVarArr[i3].p, null, null);
                            }
                            i3 = i26;
                            e eVar2 = this.i1;
                            eVar2.getMediaDataController().Q0(this.a1, 50, 0, 0, i3, this.d, 1, eVar2.getClassGuid(), b0bVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i27 = hzaVarArr2[z ? 1 : 0].y;
            if (i27 != 8 && !y0(i27)) {
                hza hzaVar10 = hzaVarArr2[z ? 1 : 0];
                if (hzaVar10.y == 9) {
                    if (w0()) {
                        hzaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        hzaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        hzaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        hzaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        hzaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        hzaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    hzaVarArr2[z ? 1 : 0].r.d.setText(on6.M0(2131747856, null));
                    mi6 mi6Var = hzaVarArr2[z ? 1 : 0].r.e;
                    if (x0()) {
                        str = on6.M0(2131747857, null);
                    }
                    mi6Var.setText(str);
                    i4 = 4;
                    hzaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new qwa(this, (byte) 4));
                    i6 = 8;
                } else {
                    i4 = 4;
                    hzaVar10.r.b.setVisibility(0);
                    hzaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    hzaVarArr2[z ? 1 : 0].r.d.setText(on6.M0(2131747777, null));
                    hzaVarArr2[z ? 1 : 0].r.e.setText(on6.M0(2131745411, null));
                    i6 = 8;
                    hzaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            } else {
                i4 = 4;
                hza hzaVar11 = hzaVarArr2[z ? 1 : 0];
                dya dyaVar2 = hzaVar11.r;
                boolean y0 = y0(hzaVar11.y);
                int x1 = x1(hzaVarArr2[z ? 1 : 0].y);
                xf0 xf0Var = dyaVar2.b;
                f71 f71Var = dyaVar2.f;
                if (!y0 && !w0() && !n0()) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                xf0Var.setVisibility(i5);
                if (y0) {
                    f71Var.setVisibility(0);
                    f71Var.h(on6.M0(2131744329, null), false);
                    i6 = 8;
                } else if (w0()) {
                    i6 = 8;
                    f71Var.setVisibility(8);
                } else {
                    i6 = 8;
                    dyaVar2.setStickerType(11);
                    if (!v0()) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    f71Var.setVisibility(i7);
                    f71Var.h(g(), false);
                }
                h7b h7bVar = dyaVar2.d;
                if (y0) {
                    h7bVar.setText(on6.M0(2131744307, null));
                    dyaVar2.e.setText(on6.M0(2131744308, null));
                } else {
                    if (!v0()) {
                        if (x0()) {
                            i8 = 2131747786;
                        } else {
                            i8 = 2131747757;
                        }
                    } else {
                        i8 = 2131747814;
                    }
                    h7bVar.setText(on6.M0(i8, null));
                    mi6 mi6Var2 = dyaVar2.e;
                    if (x0()) {
                        str = on6.M0(2131747758, null);
                    }
                    mi6Var2.setText(str);
                }
                f71Var.setOnClickListener(new l99(this, y0, x1, (byte) 1));
            }
            z7 = false;
            hzaVarArr2[z ? 1 : 0].h.setVisibility(0);
            un9Var3 = un9Var2;
        }
        int i28 = i15;
        hza hzaVar12 = hzaVarArr2[z ? 1 : 0];
        hzaVar12.b = z4;
        G1(hzaVar12, z7);
        hzaVarArr2[z ? 1 : 0].s.x1(i28);
        hzaVarArr2[z ? 1 : 0].h.e0();
        if (un9Var3 != null) {
            hzaVarArr2[z ? 1 : 0].h.setRecycledViewPool(un9Var3);
        }
        if (this.o0 == 2) {
            if (z2bVar != null) {
                z11 = z2bVar.Q;
            } else {
                z11 = aVar.r0;
            }
            if (z11) {
                this.q0 = true;
                if (z2bVar != null) {
                    z2bVar.w(true);
                } else {
                    aVar.r(true);
                }
                this.o0 = (byte) 0;
                this.f0 = 0.0f;
                if (t7Var != null) {
                    if (x0()) {
                        i13 = i6;
                    } else {
                        i13 = i4;
                    }
                    setSearchItemVisibility(i13);
                }
                K1(false);
            }
        }
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0b.D():boolean");
    }

    public final void D0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.a1, str, new tv9(this, storyItem, (byte) 9));
    }

    public final void D1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.v1) {
            return;
        }
        if (!c8Var2.getCheckView().a.q && c8Var.getCheckView().a.q) {
            float f = -this.f1;
            this.f1 = f;
            cm.D3(f, c8Var, null);
            return;
        }
        c8Var.setChecked(!c8Var.getCheckView().a.q);
        runnable.run();
    }

    public final boolean E(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.p1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.Q0;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.R0 = 0;
        O0(sparseArrayArr[0]);
        lxa lxaVar = this.N;
        if (lxaVar != null) {
            lxaVar.h();
            lxaVar.j();
        }
        q1(false);
        N1(z);
        xza xzaVar = this.K;
        if (xzaVar != null) {
            xzaVar.x.clear();
        }
        return true;
    }

    public final void E0(HashSet hashSet, TL_stories.StoryItem storyItem, y56 y56Var, pnb pnbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(pnbVar.a));
        long j = this.a1;
        if (contains) {
            getStoriesController().b(pnbVar.a, j, storyItem);
            a0 = on6.a0(null, null, 2131744255, pnbVar.b);
        } else {
            vnb storiesController = getStoriesController();
            int i = pnbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = on6.a0(null, null, 2131744015, pnbVar.b);
        }
        d51.b0(this.i1).Q(2131623990, 36, cm.V2(a0)).j();
        y56Var.v();
    }

    public final void E1() {
        if (this.f == null) {
            try {
                int c0 = c0(j6c.s8);
                int c02 = c0(j6c.t8);
                if (c0 != this.f2 || c02 != this.g2) {
                    this.f2 = c0;
                    this.g2 = c02;
                    t7[] t7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(c0);
                            if (t7Var.getBackground() != null) {
                                j6c.F1(t7Var.getBackground(), c02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        z2b z2bVar = this.f;
        if (z2bVar != null) {
            t7Var = z2bVar.z().a(i, i3);
        } else {
            int i4 = j6c.t8;
            int c0 = c0(i4);
            int i5 = j6c.s8;
            t7 t7Var2 = new t7(context, null, c0, c0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(cm.M(54.0f), -1));
            this.E0.add(t7Var2);
            ei9 iconView = t7Var2.getIconView();
            f6c f6cVar = this.s1;
            if (iconView != null) {
                m7c.s(t7Var2.getIconView(), i5, f6cVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                i7c M = m7c.M(i4);
                t7Var2.setBackground(background);
                m7c.j(t7Var2, background, null, M, f6cVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void F0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.a1, storyItem);
    }

    public final void F1() {
        txa txaVar;
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i < hzaVarArr.length) {
                hza hzaVar = hzaVarArr[i];
                if (hzaVar != null && (txaVar = hzaVar.h) != null && txaVar.g0()) {
                    post(new pwa(this, (byte) 14));
                    return;
                }
                i++;
            } else {
                g0b g0bVar = this.n;
                if (g0bVar != null) {
                    g0bVar.f();
                }
                zza zzaVar = this.s;
                if (zzaVar != null) {
                    zzaVar.f();
                }
                zza zzaVar2 = this.w;
                if (zzaVar2 != null) {
                    zzaVar2.f();
                }
                a0b a0bVar = this.r;
                if (a0bVar != null) {
                    a0bVar.X(false);
                }
                zza zzaVar3 = this.x;
                if (zzaVar3 != null) {
                    zzaVar3.f();
                }
                vza vzaVar = this.y;
                if (vzaVar != null) {
                    vzaVar.f();
                }
                bza bzaVar = this.H;
                if (bzaVar != null) {
                    bzaVar.f();
                }
                tya tyaVar = this.S;
                if (tyaVar != null) {
                    tyaVar.f();
                }
                for (l0b l0bVar : this.a2.values()) {
                    l0bVar.c.f();
                }
                return;
            }
        }
    }

    public final void G0(int i, TL_stories.StoryItem storyItem, String str) {
        e59 e59Var = new e59(this, i, storyItem, (byte) 11);
        vnb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.a1, arrayList);
        d51.b0(this.i1).K(2131623980, cm.V2(on6.G(1, "StoryRemovedFromAlbumTitle", str)), on6.M0(2131743407, null), e59Var).j();
    }

    public final void G1(hza hzaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (hzaVar.b && this.a && !hzaVar.e()) {
            z2 = true;
        } else {
            z2 = false;
        }
        im9 fastScroll = hzaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = hzaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            hzaVar.c.cancel();
        }
        if (!z) {
            fastScroll.animate().setListener(null).cancel();
            if (!z2) {
                i = 8;
            }
            fastScroll.setVisibility(i);
            if (!z2) {
                num = null;
            }
            fastScroll.setTag(num);
            fastScroll.setAlpha(1.0f);
            fastScroll.setScaleX(1.0f);
            fastScroll.setScaleY(1.0f);
            return;
        }
        Property property = View.ALPHA;
        if (z2) {
            if (fastScroll.getTag() == null) {
                fastScroll.animate().setListener(null).cancel();
                if (fastScroll.getVisibility() != 0) {
                    fastScroll.setVisibility(0);
                    fastScroll.setAlpha(0.0f);
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 1.0f);
                hzaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new ro4(fastScroll));
            hzaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public boolean H() {
        return this instanceof vp5;
    }

    public final void H0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.a1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        d51.b0(this.i1).G(2131623980, 5000, on6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void H1() {
        boolean z;
        float f;
        t7 t7Var = this.k0;
        if (t7Var != null) {
            if (!this.i1.getMessagesController().E2(this.a1) && !f0()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            t7Var.setAlpha(f);
            if (z) {
                if (t7Var.getBackground() != null) {
                    t7Var.setBackground(null);
                }
            } else if (t7Var.getBackground() == null) {
                int i = j6c.t8;
                w2a c0 = j6c.c0(c0(i), 5, -1);
                i7c M = m7c.M(i);
                t7Var.setBackground(c0);
                m7c.j(t7Var, c0, null, M, this.s1);
            }
        }
    }

    public final void I() {
        mxa mxaVar = this.O;
        if (mxaVar != null && mxaVar.h()) {
            aa9 currentPage = mxaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            mxaVar.m(false, false);
        }
        pxa pxaVar = this.P;
        if (pxaVar != null && pxaVar.f) {
            v1(false);
        }
    }

    public final void I0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void I1() {
        int i;
        mxa mxaVar = this.O;
        if (mxaVar != null) {
            int M = cm.M(48.0f) + this.R1;
            ep3 ep3Var = this.G0;
            if (ep3Var != null) {
                i = (int) ep3Var.c(cm.M(7.0f));
            } else {
                i = 0;
            }
            mxaVar.setPaddingTop(M + i);
        }
    }

    public final boolean J(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        hza[] hzaVarArr = this.b0;
        motionEvent.offsetLocation(x - hzaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - hzaVarArr[0].getY()) - hzaVarArr[0].h.getFastScroll().getY());
        return hzaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void J0(int i, long j) {
        knb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TL_stories.TL_deleteAlbum tL_deleteAlbum = new TL_stories.TL_deleteAlbum();
        tL_deleteAlbum.peer = ep7.s1(i3).j1(A.b);
        tL_deleteAlbum.album_id = ((pnb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i3).sendRequest(tL_deleteAlbum, null);
        A.g(true);
    }

    public final boolean K(int i) {
        b0b[] b0bVarArr = this.h1.n;
        if (b0bVarArr == null) {
            return false;
        }
        b0b[] b0bVarArr2 = this.g1;
        if (i == 0) {
            b0b b0bVar = b0bVarArr2[i];
            if (!b0bVar.h) {
                int[] iArr = b0bVar.f;
                int[] iArr2 = b0bVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = b0bVarArr2[i].f;
            int[] iArr4 = b0bVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        b0bVarArr2[i].a.addAll(b0bVarArr[i].a);
        b0bVarArr2[i].c.addAll(b0bVarArr[i].c);
        for (Map.Entry entry : b0bVarArr[i].d.entrySet()) {
            b0bVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            b0bVarArr2[i].b[i3] = b0bVarArr[i].b[i3].clone();
            b0b b0bVar2 = b0bVarArr2[i];
            int[] iArr5 = b0bVar2.j;
            b0b b0bVar3 = b0bVarArr[i];
            iArr5[i3] = b0bVar3.j[i3];
            b0bVar2.i[i3] = b0bVar3.i[i3];
        }
        b0bVarArr2[i].e.addAll(b0bVarArr[i].e);
        return !b0bVarArr[i].a.isEmpty();
    }

    public final void K0(int i, String str, long j) {
        knb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((pnb) A.h.get(c)).b = str;
        TL_stories.TL_updateAlbum tL_updateAlbum = new TL_stories.TL_updateAlbum();
        tL_updateAlbum.peer = ep7.s1(i3).j1(A.b);
        tL_updateAlbum.album_id = i;
        tL_updateAlbum.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tL_updateAlbum, null);
        A.g(true);
    }

    public final void K1(boolean z) {
        mxa mxaVar;
        pxa pxaVar;
        boolean z2 = true;
        B(true, true);
        ei9 ei9Var = this.j0;
        if (ei9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((mxaVar = this.O) == null || !mxaVar.h()) && ((pxaVar = this.P) == null || !pxaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        ei9Var.setAlpha(f);
        if (z) {
            if (U(1.0f) <= 0.5f) {
                z2 = false;
            }
            m(z2);
        } else if (this.o0 == 2) {
            if (this.g0 <= 0.1f) {
                z2 = false;
            }
            m(z2);
        } else {
            if (this.f0 >= 0.1f) {
                z2 = false;
            }
            m(z2);
        }
    }

    public final boolean L(int i, kza kzaVar) {
        final ?? r14;
        kza kzaVar2;
        kza kzaVar3;
        boolean z;
        boolean z2;
        onb onbVar;
        TLRPC.Chat M0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        lxa lxaVar;
        ?? r13;
        int i3;
        reb rebVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z3;
        kza kzaVar4;
        c8 c8Var2;
        c8 c8Var3;
        l0b z1;
        boolean l0 = l0(i);
        e eVar = this.i1;
        int currentAccount = eVar.getCurrentAccount();
        ep7 s1 = ep7.s1(currentAccount);
        long j = this.a1;
        TLRPC.User X1 = s1.X1(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (y0(i) && h && (z1 = z1(i)) != null) {
            int i4 = z1.b;
            kzaVar.x1(2131231775, new uwa(this, i4, (byte) 0), on6.M0(2131744322, null), false, true);
            h(kzaVar, eVar, this.a1, i4);
            kzaVar.x1(2131232812, new uwa(this, i4, (byte) 2), on6.M0(2131744314, null), false, true);
            kzaVar.x1(2131232122, new uwa(this, i4, (byte) 3), on6.M0(2131744320, null), true, true);
            kzaVar.A0();
            i(kzaVar);
            return true;
        }
        if (i == 14) {
            mxa mxaVar = this.O;
            if (mxaVar != null) {
                aa9 currentPage = mxaVar.getCurrentPage();
                if (currentPage == null) {
                    rebVar = null;
                } else {
                    rebVar = currentPage.e;
                }
                if (rebVar != null) {
                    long j3 = mxaVar.c;
                    int i5 = mxaVar.b;
                    if (j3 == ztc.h(i5).e()) {
                        w = true;
                    } else if (j3 >= 0) {
                        w = false;
                    } else {
                        w = dg2.w(5, ep7.s1(i5).M0(Long.valueOf(-j3)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!rebVar.c) {
                        str = 0;
                        c8Var = kzaVar.x1(2131231902, new gka(rebVar, runnableArr, (byte) 12), on6.M0(2131750122, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z3 = false;
                    }
                    if (mxaVar.b()) {
                        kzaVar.x1(2131231837, new pwa(this, (byte) 12), on6.M0(2131750023, str), false, true);
                        z3 = true;
                    }
                    if (mxaVar.e.h()) {
                        if (rebVar.i().isEmpty() && !currentPage.d) {
                            kzaVar4 = kzaVar;
                        } else {
                            kzaVar.x1(2131232812, new pwa(this, (byte) 13), on6.M0(2131749957, str), false, true);
                            kzaVar4 = kzaVar;
                        }
                        z3 = true;
                    } else {
                        kzaVar4 = kzaVar;
                    }
                    if (z3) {
                        kzaVar4.A0();
                    }
                    c8 E0 = kzaVar4.E0(on6.M0(2131750120, str));
                    c8 E02 = kzaVar4.E0(on6.M0(2131750124, str));
                    c8 E03 = kzaVar4.E0(on6.M0(2131750119, str));
                    c8 E04 = kzaVar4.E0(on6.M0(2131750121, str));
                    if (w) {
                        kzaVar4.A0();
                        c8 E05 = kzaVar4.E0(on6.M0(2131750126, str));
                        c8Var3 = kzaVar4.E0(on6.M0(2131750125, str));
                        c8Var2 = E05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    reb rebVar2 = rebVar;
                    zia ziaVar = new zia(c8Var, rebVar2, E0, E02, E03, E04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = ziaVar;
                    ziaVar.run();
                    ea9.l(E0, rebVar2, runnableArr[0], 1);
                    ea9.l(E02, rebVar2, runnableArr[0], 2);
                    ea9.l(E03, rebVar2, runnableArr[0], 4);
                    ea9.l(E04, rebVar2, runnableArr[0], 8);
                    if (w) {
                        ea9.l(c8Var4, rebVar2, runnableArr[0], 256);
                        ea9.l(c8Var5, rebVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit && (lxaVar = this.N) != null) {
            int itemsCount = lxaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().q4.C2.f()) {
                r13 = 0;
                kzaVar.x1(2131232058, new pwa(this, (byte) 5), on6.M0(2131746323, null), false, true);
            } else {
                r13 = 0;
            }
            if (itemsCount > 1 && !lxaVar.d()) {
                kzaVar.x1(2131232812, new pwa(this, (byte) 6), on6.M0(2131746296, r13), false, true);
            }
            if (itemsCount > 0) {
                if (lxaVar.d()) {
                    i3 = 2131746294;
                } else {
                    i3 = 2131746295;
                }
                kzaVar.x1(2131232371, new pwa(this, (byte) 7), on6.M0(i3, r13), false, true);
            }
            if (!TextUtils.isEmpty(lxaVar.getCurrentLang())) {
                kzaVar.x1(2131232122, new pwa(this, (byte) 8), on6.a0(r13, r13, 2131746297, rmc.F0(lxaVar.getCurrentLang(), r13, r13, false)), true, true);
                return true;
            }
        } else if (i == 11) {
            kzaVar.x1(2131232127, new pwa(this, (byte) 9), on6.M0(2131745468, null), false, true);
            kzaVar.A0();
            kzaVar.x1(2131232197, new pwa(this, (byte) 10), on6.M0(2131754383, null), false, true);
            kzaVar.x1(2131232122, new pwa(this, (byte) 11), on6.M0(2131751549, null), false, true);
            return true;
        } else {
            if ((i == 8 || y0(i)) && h) {
                r14 = 1;
                kzaVar2 = kzaVar;
                kzaVar2.x1(2131231777, new pwa(this, (byte) 3), on6.M0(2131744331, null), false, true);
                kzaVar2.A0();
            } else {
                kzaVar2 = kzaVar;
                r14 = 1;
            }
            i(kzaVar2);
            if (!gl3.B(j)) {
                if (X1 == null || !X1.bot) {
                    kzaVar2.x1(2131232091, new uwa(this, i, r14), on6.M0(2131752617, null), false, true);
                    if (this.U0 != null && !x0() && (M0 = ep7.s1(currentAccount).M0(Long.valueOf(this.U0.id))) != null && (tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        kzaVar3 = kzaVar;
                        kzaVar3.x1(2131232065, new pwa(this, (byte) 4), on6.M0(2131747416, null), false, true);
                    } else {
                        kzaVar3 = kzaVar;
                    }
                    b0b[] b0bVarArr = this.g1;
                    if (!l0) {
                        b0b b0bVar = b0bVarArr[0];
                        if (!b0bVar.s || !b0bVar.r) {
                            boolean[] zArr = b0bVar.i;
                            if (zArr[0] && zArr[r14] && b0bVar.l) {
                                return r14;
                            }
                        }
                    }
                    kzaVar3.A0();
                    final c8 E06 = kzaVar3.E0(on6.M0(2131748335, null));
                    final c8 E07 = kzaVar3.E0(on6.M0(2131748334, null));
                    if (l0) {
                        final j0b A1 = A1(i);
                        if (A1 != null && (onbVar = A1.s) != null) {
                            E06.setChecked(onbVar.n);
                            E07.setChecked(A1.s.o);
                        }
                        E06.setOnClickListener(new View.OnClickListener(this) {
                            public final m0b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final j0b j0bVar = A1;
                                final c8 c8Var6 = E07;
                                final c8 c8Var7 = E06;
                                m0b m0bVar = this.b;
                                switch (b) {
                                    case 0:
                                        m0bVar.D1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                onb onbVar2;
                                                onb onbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                j0b j0bVar2 = j0bVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (j0bVar2 != null && (onbVar2 = j0bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            onbVar2.n = z4;
                                                            onbVar2.o = z5;
                                                            onbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (j0bVar2 != null && (onbVar3 = j0bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            onbVar3.n = z6;
                                                            onbVar3.o = z7;
                                                            onbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        m0bVar.D1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                onb onbVar2;
                                                onb onbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                j0b j0bVar2 = j0bVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (j0bVar2 != null && (onbVar2 = j0bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            onbVar2.n = z4;
                                                            onbVar2.o = z5;
                                                            onbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (j0bVar2 != null && (onbVar3 = j0bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            onbVar3.n = z6;
                                                            onbVar3.o = z7;
                                                            onbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        E07.setOnClickListener(new View.OnClickListener(this) {
                            public final m0b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final j0b j0bVar = A1;
                                final c8 c8Var6 = E06;
                                final c8 c8Var7 = E07;
                                m0b m0bVar = this.b;
                                switch (b) {
                                    case 0:
                                        m0bVar.D1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                onb onbVar2;
                                                onb onbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                j0b j0bVar2 = j0bVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (j0bVar2 != null && (onbVar2 = j0bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            onbVar2.n = z4;
                                                            onbVar2.o = z5;
                                                            onbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (j0bVar2 != null && (onbVar3 = j0bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            onbVar3.n = z6;
                                                            onbVar3.o = z7;
                                                            onbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        m0bVar.D1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                onb onbVar2;
                                                onb onbVar3;
                                                byte b2 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                j0b j0bVar2 = j0bVar;
                                                switch (b2) {
                                                    case 0:
                                                        if (j0bVar2 != null && (onbVar2 = j0bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            onbVar2.n = z4;
                                                            onbVar2.o = z5;
                                                            onbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (j0bVar2 != null && (onbVar3 = j0bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            onbVar3.n = z6;
                                                            onbVar3.o = z7;
                                                            onbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                }
                            }
                        });
                        return r14;
                    }
                    byte b = b0bVarArr[0].q;
                    if (b != 0 && b != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    E06.setChecked(z);
                    byte b2 = b0bVarArr[0].q;
                    if (b2 != 0 && b2 != 2) {
                        z2 = false;
                    } else {
                        z2 = r14;
                    }
                    E07.setChecked(z2);
                    E06.setOnClickListener(new View.OnClickListener(this) {
                        public final m0b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r4;
                            final c8 c8Var6 = E07;
                            final c8 c8Var7 = E06;
                            final m0b m0bVar = this.b;
                            switch (b3) {
                                case 0:
                                    m0bVar.D1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            m0b m0bVar2 = m0bVar;
                                            switch (b4) {
                                                case 0:
                                                    m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    m0bVar2.y();
                                                    return;
                                                default:
                                                    m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    m0bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    m0bVar.D1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            m0b m0bVar2 = m0bVar;
                                            switch (b4) {
                                                case 0:
                                                    m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    m0bVar2.y();
                                                    return;
                                                default:
                                                    m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    m0bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    E07.setOnClickListener(new View.OnClickListener(this) {
                        public final m0b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b3 = r14;
                            final c8 c8Var6 = E06;
                            final c8 c8Var7 = E07;
                            final m0b m0bVar = this.b;
                            switch (b3) {
                                case 0:
                                    m0bVar.D1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            m0b m0bVar2 = m0bVar;
                                            switch (b4) {
                                                case 0:
                                                    m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    m0bVar2.y();
                                                    return;
                                                default:
                                                    m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    m0bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    m0bVar.D1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b4 = r4;
                                            byte b5 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            m0b m0bVar2 = m0bVar;
                                            switch (b4) {
                                                case 0:
                                                    m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    m0bVar2.y();
                                                    return;
                                                default:
                                                    m0bVar2.g1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    m0bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    return r14;
                }
                return r14;
            }
            return r14;
        }
        return true;
    }

    public final void L0(boolean z) {
        long j = this.d;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !v0()) {
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = h2[i3];
                b0b[] b0bVarArr = this.g1;
                if (!b0bVarArr[i4].h || z) {
                    long j3 = this.a1;
                    if (!gl3.B(j3)) {
                        b0bVarArr[i4].h = false;
                        TLRPC.TL_messages_getSearchResultsPositions tL_messages_getSearchResultsPositions = new TLRPC.TL_messages_getSearchResultsPositions();
                        if (i4 == 0) {
                            byte b = b0bVarArr[i4].q;
                            if (b == 1) {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                            } else if (b == 2) {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterVideo();
                            } else {
                                tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                            }
                        } else if (i4 == 1) {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterDocument();
                        } else if (i4 == 2) {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
                        } else {
                            tL_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterMusic();
                        }
                        tL_messages_getSearchResultsPositions.limit = 100;
                        e eVar = this.i1;
                        tL_messages_getSearchResultsPositions.peer = eVar.getMessagesController().j1(j3);
                        if (i != 0 && eVar.getUserConfig().e() == j3) {
                            tL_messages_getSearchResultsPositions.flags |= 4;
                            tL_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().j1(j);
                        }
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tL_messages_getSearchResultsPositions, new xz6(this, b0bVarArr[i4].p, i4, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void L1(hza hzaVar) {
        boolean z;
        boolean g1 = hzaVar.h.g1();
        if (this.N1 != null) {
            if (g1) {
                hzaVar.h.setSectionsDrawBackground(false);
                txa txaVar = hzaVar.h;
                txaVar.setSectionsBackgroundDrawer(new g8a(this, txaVar, (byte) 7));
            }
            hzaVar.setDrawPageBackground(false);
        } else {
            if (g1) {
                hzaVar.h.setSectionsDrawBackground(this.Q1);
            }
            if (this.Q1 && !g1 && hzaVar.y != 15) {
                z = true;
            } else {
                z = false;
            }
            hzaVar.setDrawPageBackground(z);
        }
        if (hzaVar.y == 15) {
            Drawable drawable = hzaVar.S;
            if (drawable == null) {
                drawable = hzaVar.getBackground();
            }
            Drawable d = f29.d(drawable, this.i1.getCurrentAccount(), this.a1, j6c.I.o());
            if (!this.Q1) {
                hzaVar.setWallpaper(null);
                hzaVar.setBackground(d);
                hzaVar.setOutlineProvider(new tj((byte) 15));
                hzaVar.setClipToOutline(true);
                return;
            }
            hzaVar.setBackground(null);
            hzaVar.setClipToOutline(false);
            hzaVar.setWallpaper(d);
            return;
        }
        hzaVar.setClipToOutline(false);
        hzaVar.setBackground(null);
        hzaVar.setWallpaper(null);
    }

    public final void M(int i, bn9 bn9Var, boolean z) {
        mza mzaVar;
        ArrayList arrayList = this.g1[i].e;
        int K0 = ((ug6) bn9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (K0 <= ((mza) arrayList.get(i3)).b) {
                        mzaVar = (mza) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    mzaVar = null;
                    break;
                }
            }
            if (mzaVar == null) {
                mzaVar = (mza) y40.g(1, arrayList);
            }
            if (mzaVar != null) {
                A0(i, mzaVar.d, mzaVar.b + 1, z);
            }
        }
    }

    public final void M0(int i) {
        int i3;
        int i4 = 2;
        b0b[] b0bVarArr = this.g1;
        if (i == 0) {
            byte b = b0bVarArr[0].q;
            if (b == 1) {
                i4 = 6;
            } else if (b == 2) {
                i4 = 7;
            } else {
                i3 = 0;
            }
            i3 = i4;
        } else if (i == 1) {
            i3 = 1;
        } else {
            if (i != 2) {
                i4 = 4;
                if (i != 4) {
                    i4 = 5;
                    if (i != 5) {
                        i4 = 3;
                    }
                }
            }
            i3 = i4;
        }
        b0bVarArr[i].g = true;
        e eVar = this.i1;
        eVar.getMediaDataController().Q0(this.a1, 50, 0, b0bVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), b0bVarArr[i].p, null, null);
    }

    public final void M1(hza hzaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i3 = hzaVar.y;
        if (i3 != 0 && !l0(i3)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            f = 0.0f;
        } else {
            f = 12.0f;
        }
        if (z) {
            i = 8;
        } else {
            i = 12;
        }
        float f3 = i + 48;
        if (z) {
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
        }
        FrameLayout.LayoutParams d = zdf.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = X(hzaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = hzaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        hzaVar.n.setLayoutParams(d);
    }

    public final void N(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (!cm.R1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
                this.r0.setTextSize(18);
            } else {
                this.r0.setTextSize(20);
            }
        }
        if (i == 0) {
            this.n.f();
        }
    }

    public int N0() {
        return 0;
    }

    public final void N1(boolean z) {
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i < hzaVarArr.length) {
                int childCount = hzaVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = hzaVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof jwa) {
                        ((jwa) childAt).b(false, z);
                    } else if (childAt instanceof p0b) {
                        ((p0b) childAt).j(false, z);
                    } else if (childAt instanceof mwa) {
                        ((mwa) childAt).f(false, z);
                    } else if (childAt instanceof fwa) {
                        ((fwa) childAt).e(false, z);
                    } else if (childAt instanceof r03) {
                        ((r03) childAt).c(false, z);
                    } else if (childAt instanceof yk3) {
                        ((yk3) childAt).b0(false, z);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final String O(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        lxa lxaVar;
        if (!n0()) {
            return on6.M0(2131752992, null);
        }
        if (z && (lxaVar = this.N) != null) {
            return lxaVar.getBotPreviewsSubtitle();
        }
        tya tyaVar = this.S;
        if (tyaVar != null && tyaVar.s != null) {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < tyaVar.s.i.size(); i4++) {
                ug7 ug7Var = (ug7) tyaVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = ug7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (ug7.P4(messageMedia.document)) {
                        i3++;
                    } else if (ug7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i3 = 0;
        }
        if (i == 0 && i3 == 0) {
            return on6.M0(2131752992, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(on6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(on6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void O1(float f) {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[1];
        float f2 = 0.0f;
        if (hzaVar != null && hzaVar.y == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        hza hzaVar2 = hzaVarArr[0];
        if (hzaVar2 != null && hzaVar2.y == 11) {
            f2 += 1.0f - f;
        }
        t7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        t7Var.setScaleX(f3);
        t7Var.setScaleY(f3);
        if (f2 <= 0.01f) {
            i = 8;
        }
        t7Var.setVisibility(i);
    }

    public final hza P(int i) {
        int i3 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i3 < hzaVarArr.length) {
                hza hzaVar = hzaVarArr[i3];
                if (hzaVar != null && hzaVar.y == i) {
                    return hzaVar;
                }
                i3++;
            } else {
                return null;
            }
        }
    }

    public final void P1() {
        float f;
        float f2;
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        boolean z = true;
        hza hzaVar = this.b0[1];
        if (hzaVar == null || hzaVar.y != 11) {
            z = false;
        }
        if (z) {
            t7Var.setVisibility(0);
        }
        ViewPropertyAnimator animate = t7Var.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.85f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.85f;
        }
        scaleX.scaleY(f3).withEndAction(new axa(this, z, (byte) 0)).setDuration(420L).setInterpolator(i83.h).start();
    }

    public final void Q0() {
        onb onbVar;
        onb onbVar2;
        this.u1.a();
        tya tyaVar = this.S;
        if (tyaVar != null && (onbVar2 = tyaVar.s) != null && onbVar2 != null) {
            onbVar2.z(tyaVar.w);
        }
        vya vyaVar = this.T;
        if (vyaVar != null && (onbVar = vyaVar.s) != null && onbVar != null) {
            onbVar.z(vyaVar.w);
        }
        for (l0b l0bVar : this.a2.values()) {
            k0b k0bVar = l0bVar.c;
            onb onbVar3 = k0bVar.s;
            if (onbVar3 != null && onbVar3 != null) {
                onbVar3.z(k0bVar.w);
            }
        }
    }

    public final void Q1() {
        boolean z;
        int i;
        onb onbVar;
        boolean n0 = n0();
        t7 t7Var = this.n0;
        t7 t7Var2 = this.m0;
        int i3 = 8;
        if (n0) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 9) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 8) {
            int i4 = 0;
            while (true) {
                SparseArray[] sparseArrayArr = this.Q0;
                if (i4 < sparseArrayArr[0].size()) {
                    ug7 ug7Var = (ug7) sparseArrayArr[0].valueAt(i4);
                    tya tyaVar = this.S;
                    if (tyaVar != null && (onbVar = tyaVar.s) != null && !onbVar.m(ug7Var.f1())) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            if (t7Var2 != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                t7Var2.setVisibility(i);
            }
            if (t7Var != null) {
                if (!z) {
                    i3 = 0;
                }
                t7Var.setVisibility(i3);
            }
        } else if (y0(getClosestTab())) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
        }
    }

    public final int R(int i, int i3, boolean z) {
        int i4;
        int i5 = 1;
        if (!z) {
            i4 = 1;
        } else {
            i4 = -1;
        }
        int i6 = i3 + i4;
        if (i6 > 6) {
            if (!z) {
                i6 = 9;
            } else {
                i6 = 6;
            }
        }
        return Utilities.j(i6, 9, (this.b1 && i == 1) ? 2 : 2);
    }

    public final void R0(int i, View view, ug7 ug7Var, int i3) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i4;
        int i5;
        boolean z;
        if (ug7Var != null && !r0()) {
            pxa pxaVar = this.P;
            if (pxaVar == null || !pxaVar.f) {
                int i6 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i6 = 0;
                String str2 = null;
                onb onbVar = null;
                if (this.p1) {
                    int i7 = 8;
                    if (i3 != 8 || p()) {
                        if (ug7.B0(ug7Var.k) == this.a1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.Q0;
                        if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                            sparseArrayArr[c].remove(ug7Var.f1());
                            if (!ug7Var.s(null, false)) {
                                this.R0--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(ug7Var.f1(), ug7Var);
                                if (!ug7Var.s(null, false)) {
                                    this.R0++;
                                }
                            } else {
                                return;
                            }
                        }
                        O0(sparseArrayArr[0]);
                        if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                            q1(false);
                        } else {
                            o1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                            if (this.R0 == 0) {
                                i4 = 0;
                            } else {
                                i4 = 8;
                            }
                            this.c0.setVisibility(i4);
                            t7 t7Var = this.l0;
                            if (t7Var != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14 && sparseArrayArr[0].size() == 1) {
                                    i5 = 0;
                                } else {
                                    i5 = 8;
                                }
                                t7Var.setVisibility(i5);
                            }
                            t7 t7Var2 = this.k0;
                            if (t7Var2 != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                                    i7 = 0;
                                }
                                t7Var2.setVisibility(i7);
                            }
                            Q1();
                        }
                        this.S0 = false;
                        if (view instanceof jwa) {
                            jwa jwaVar = (jwa) view;
                            if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                                z2 = true;
                            }
                            jwaVar.b(z2, true);
                        } else if (view instanceof q0b) {
                            q0b q0bVar = (q0b) view;
                            if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            q0bVar.b(0, z, true);
                        } else if (view instanceof mwa) {
                            mwa mwaVar = (mwa) view;
                            if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                                z3 = true;
                            }
                            mwaVar.f(z3, true);
                        } else if (view instanceof fwa) {
                            fwa fwaVar = (fwa) view;
                            if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                                z4 = true;
                            }
                            fwaVar.e(z4, true);
                        } else if (view instanceof r03) {
                            r03 r03Var = (r03) view;
                            if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                                z5 = true;
                            }
                            r03Var.c(z5, true);
                        } else if (view instanceof p0b) {
                            p0b p0bVar = (p0b) view;
                            if (sparseArrayArr[c].indexOfKey(ug7Var.f1()) >= 0) {
                                z6 = true;
                            }
                            p0bVar.j(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    wxa wxaVar = this.e1;
                    b0b[] b0bVarArr = this.g1;
                    e eVar = this.i1;
                    if (i3 == 0) {
                        b0b b0bVar = b0bVarArr[i3];
                        int i8 = i - b0bVar.m;
                        if (i8 >= 0 && i8 < b0bVar.a.size()) {
                            PhotoViewer.q0().T1(null, eVar, null);
                            PhotoViewer.q0().n1(b0bVarArr[i3].a, i8, this.a1, this.T0, this.d, wxaVar);
                        }
                    } else if (i3 != 2 && i3 != 4) {
                        if (i3 == 5) {
                            PhotoViewer.q0().T1(null, eVar, null);
                            int indexOf = b0bVarArr[i3].a.indexOf(ug7Var);
                            if (indexOf < 0) {
                                PhotoViewer.q0().n1(ny6.r(ug7Var), 0, 0L, 0L, 0L, wxaVar);
                            } else {
                                PhotoViewer.q0().n1(b0bVarArr[i3].a, indexOf, this.a1, this.T0, this.d, wxaVar);
                            }
                        } else if (i3 == 1) {
                            if (view instanceof jwa) {
                                jwa jwaVar2 = (jwa) view;
                                TLRPC.Document F0 = ug7Var.F0();
                                if (jwaVar2.K) {
                                    if (ug7Var.x()) {
                                        PhotoViewer.q0().T1(null, eVar, null);
                                        int indexOf2 = b0bVarArr[i3].a.indexOf(ug7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.q0().n1(ny6.r(ug7Var), 0, 0L, 0L, 0L, wxaVar);
                                            return;
                                        }
                                        PhotoViewer.q0().n1(b0bVarArr[i3].a, indexOf2, this.a1, this.T0, this.d, wxaVar);
                                        return;
                                    }
                                    cm.t2(ug7Var, eVar.getParentActivity(), eVar);
                                } else if (!jwaVar2.J) {
                                    ug7 message = jwaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().Z(F0, message, 0, 0);
                                    jwaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(F0);
                                    jwaVar2.f(true);
                                }
                            }
                        } else if (i3 == 3) {
                            try {
                                if (ug7.o1(ug7Var.k) != null) {
                                    webPage = ug7.o1(ug7Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.L1;
                                        if (launchActivity == null || launchActivity.O() == null || LaunchActivity.L1.O().k(ug7Var) == null) {
                                            eVar.createArticleViewer(false).L(ug7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        f14.D0(eVar, ug7Var, this.e1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((mwa) view).I;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    d1(str);
                                }
                            } catch (Exception e) {
                                pj4.g(e, true);
                            }
                        } else if (l0(i3)) {
                            j0b A1 = A1(i3);
                            if (A1 != null) {
                                onbVar = A1.s;
                            }
                            if (onbVar != null) {
                                kub orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int f1 = ug7Var.f1();
                                dob a = dob.a(this.b0[0].h);
                                a.e = new uva(onbVar, (byte) 1);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                                    i6 = cm.M(68.0f);
                                }
                                a.s += i6;
                                orCreateStoryViewer.G(context, f1, onbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof fwa) {
                        ((fwa) view).a();
                    }
                }
                H1();
            }
        }
    }

    public void R1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0b.R1(boolean):void");
    }

    public final int S(boolean z) {
        int i;
        int i3 = this.M1 + this.T1;
        if (z) {
            i = cm.M(52.0f);
        } else {
            i = 0;
        }
        return i3 + i;
    }

    public final boolean S0(ug7 ug7Var, View view, int i, boolean z) {
        pxa pxaVar;
        char c;
        int i3;
        int i4;
        final TL_stories.StoryItem storyItem;
        tya tyaVar;
        onb onbVar;
        if (!this.p1) {
            e eVar = this.i1;
            if (eVar.getParentActivity() != null && ug7Var != null && ((pxaVar = this.P) == null || !pxaVar.f)) {
                cm.w1(eVar.getParentActivity().getCurrentFocus());
                long j = this.a1;
                int i5 = 8;
                if (z && ((y0(getClosestTab()) || getClosestTab() == 8) && !this.p1)) {
                    if (view instanceof p0b) {
                        p0b p0bVar = (p0b) view;
                        p0bVar.k(p0bVar.r, p0bVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = ug7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean y0 = y0(getClosestTab());
                        y56 L = y56.L(eVar, view);
                        y56 M = L.M();
                        M.b(2131231248, on6.M0(2131753742, null), new aq1(L, (byte) 0), false);
                        M.k();
                        y56.e(M, getStoriesController().A(j, true), hashSet, true, new es9(this, storyItem2, L, (byte) 27), new hw0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231777, on6.M0(2131744329, null), new t20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232371, on6.M0(2131744313, null), new qta(this, ug7Var, view, i, (byte) 4), false);
                        if (y0) {
                            int x1 = x1(getClosestTab());
                            String v = getStoriesController().v(x1, j);
                            L.b(2131232812, on6.M0(2131744314, null), new uwa(this, x1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232343, on6.M0(2131744315, null), new qta(this, x1, storyItem, v, (byte) 5), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (tyaVar = this.S) != null && (onbVar = tyaVar.s) != null) {
                                if (onbVar.m(storyItem.id)) {
                                    L.b(2131231007, on6.M0(2131744311, null), new Runnable(this) {
                                        public final m0b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            m0b m0bVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m0bVar.s1, m0bVar.getContext());
                                                    String M0 = on6.M0(2131751446, null);
                                                    ee eeVar = alertDialog$Builder.a;
                                                    eeVar.V = M0;
                                                    eeVar.X = on6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(on6.M0(2131751557, null), new hxa(m0bVar, storyItem3));
                                                    alertDialog$Builder.g(on6.M0(2131752564, null), new ffa((byte) 11));
                                                    eeVar.show();
                                                    eeVar.i();
                                                    return;
                                                case 1:
                                                    m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    m0bVar.H0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231003, on6.M0(2131744316, null), new Runnable(this) {
                                        public final m0b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            m0b m0bVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m0bVar.s1, m0bVar.getContext());
                                                    String M0 = on6.M0(2131751446, null);
                                                    ee eeVar = alertDialog$Builder.a;
                                                    eeVar.V = M0;
                                                    eeVar.X = on6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(on6.M0(2131751557, null), new hxa(m0bVar, storyItem3));
                                                    alertDialog$Builder.g(on6.M0(2131752564, null), new ffa((byte) 11));
                                                    eeVar.show();
                                                    eeVar.i();
                                                    return;
                                                case 1:
                                                    m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    m0bVar.H0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232065, on6.M0(2131744321, null), new Runnable(this) {
                                public final m0b b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    m0b m0bVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m0bVar.s1, m0bVar.getContext());
                                            String M0 = on6.M0(2131751446, null);
                                            ee eeVar = alertDialog$Builder.a;
                                            eeVar.V = M0;
                                            eeVar.X = on6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(on6.M0(2131751557, null), new hxa(m0bVar, storyItem3));
                                            alertDialog$Builder.g(on6.M0(2131752564, null), new ffa((byte) 11));
                                            eeVar.show();
                                            eeVar.i();
                                            return;
                                        case 1:
                                            m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            m0bVar.H0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232122, on6.M0(2131751557, null), new Runnable(this) {
                            public final m0b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                m0b m0bVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m0bVar.s1, m0bVar.getContext());
                                        String M0 = on6.M0(2131751446, null);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.V = M0;
                                        eeVar.X = on6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(on6.M0(2131751557, null), new hxa(m0bVar, storyItem3));
                                        alertDialog$Builder.g(on6.M0(2131752564, null), new ffa((byte) 11));
                                        eeVar.show();
                                        eeVar.i();
                                        return;
                                    case 1:
                                        m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        m0bVar.f1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        m0bVar.H0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.S = true;
                        L.T = (byte) 3;
                        Point point = cm.q;
                        int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                        L.U = min;
                        L.V = (min << 2) / 3;
                        L.t = true;
                        L.g0 = true;
                        L.o0 = true;
                        L.c0();
                        return true;
                    }
                } else {
                    if (ug7.B0(ug7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.Q0;
                    sparseArrayArr[c].put(ug7Var.f1(), ug7Var);
                    if (!ug7Var.s(null, false)) {
                        this.R0++;
                    }
                    if (this.R0 == 0) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    this.c0.setVisibility(i3);
                    t7 t7Var = this.l0;
                    if (t7Var != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        } else {
                            i4 = 8;
                        }
                        t7Var.setVisibility(i4);
                    }
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i5 = 0;
                        }
                        t7Var2.setVisibility(i5);
                    }
                    o1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    int i6 = 0;
                    while (true) {
                        ArrayList arrayList3 = this.E0;
                        if (i6 >= arrayList3.size()) {
                            break;
                        }
                        View view2 = (View) arrayList3.get(i6);
                        cm.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i6++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.S0 = false;
                    if (view instanceof jwa) {
                        ((jwa) view).b(true, true);
                    } else if (view instanceof q0b) {
                        ((q0b) view).b(i, true, true);
                    } else if (view instanceof mwa) {
                        ((mwa) view).f(true, true);
                    } else if (view instanceof fwa) {
                        ((fwa) view).e(true, true);
                    } else if (view instanceof r03) {
                        ((r03) view).c(true, true);
                    } else if (view instanceof p0b) {
                        ((p0b) view).j(true, true);
                    }
                    if (!this.p1) {
                        q1(true);
                    }
                    O0(sparseArrayArr[0]);
                    H1();
                    return true;
                }
            }
        }
        return false;
    }

    public final void S1(int i, int i3) {
        float height;
        hza hzaVar = this.b0[0];
        if (q0(hzaVar)) {
            zg5 zg5Var = hzaVar.O;
            yg5 yg5Var = zg5Var.b;
            bn9 bn9Var = zg5Var.a;
            if (zg5Var.e == 0 && zg5Var.c.g(i3) >= 0 && bn9Var.getWidth() > 0 && bn9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(bn9Var.getHeight(), yg5Var.N()));
                float height2 = bn9Var.getHeight() - bn9Var.getPaddingBottom();
                float width = bn9Var.getWidth() / 2.0f;
                if (height2 > max) {
                    height = (max + height2) / 2.0f;
                } else {
                    height = bn9Var.getHeight() / 2.0f;
                }
                if (yg5Var.x(height)) {
                    ah5 ah5Var = zg5Var.d;
                    if (ah5Var.e == 2) {
                        ah5Var.e = (byte) 3;
                        ah5Var.g = -1;
                        ah5Var.f = -1;
                    }
                    if (zg5Var.b(width, height)) {
                        zg5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.d1[i] = i3;
        if (q0(hzaVar)) {
            hzaVar.s.x1(i3);
            hzaVar.h.e0();
            cm.Y3(hzaVar.h);
        }
    }

    public final int T(int i) {
        int i3;
        int X = X(i) + cm.M(54.0f) + this.R1 + this.S1 + this.d2;
        int i4 = 0;
        if (i == 9) {
            i3 = cm.M(64.0f);
        } else {
            i3 = 0;
        }
        int i5 = X + i3;
        if (i == 0 || l0(i)) {
            i4 = cm.M(2.0f);
        }
        return i5 + i4;
    }

    public boolean T0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean T1(View view, View view2) {
        if (!r0()) {
            hza[] hzaVarArr = this.b0;
            boolean z = false;
            hza hzaVar = hzaVarArr[0];
            if (hzaVar != null) {
                boolean l0 = l0(hzaVar.y);
                int[] iArr = this.d1;
                int R = R(l0 ? 1 : 0, iArr[l0 ? 1 : 0], true);
                if (view != null && R == R(l0 ? 1 : 0, R, true)) {
                    view.setEnabled(false);
                    view.animate().alpha(0.5f).start();
                }
                if (iArr[l0 ? 1 : 0] != R) {
                    if (view2 != null && !view2.isEnabled()) {
                        view2.setEnabled(true);
                        view2.animate().alpha(1.0f).start();
                    }
                    if (!l0) {
                        hwa.A(R);
                    } else if (W(hzaVarArr[0].y) >= 5 || y0(hzaVarArr[0].y)) {
                        hwa.E(R);
                    }
                    S1(l0 ? 1 : 0, R);
                }
                if (R != R(l0 ? 1 : 0, R, true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            return null;
        }
        return null;
    }

    public final float U(float f) {
        float f2 = 0.0f;
        if (m0()) {
            return 0.0f;
        }
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[1];
        if (hzaVar != null && g0(hzaVar.y)) {
            f2 = 0.0f + f;
        }
        hza hzaVar2 = hzaVarArr[0];
        if (hzaVar2 != null && g0(hzaVar2.y)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void U0(float f) {
        hza hzaVar;
        int i;
        int i3;
        hza hzaVar2;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        hza[] hzaVarArr = this.b0;
        if (i4 != 0 || hzaVarArr[1].getVisibility() == 0) {
            if (this.Y0) {
                hzaVarArr[0].setTranslationX((-f) * hzaVar2.getMeasuredWidth());
                hzaVarArr[1].setTranslationX(hzaVarArr[0].getMeasuredWidth() - (hzaVarArr[0].getMeasuredWidth() * f));
            } else {
                hzaVarArr[0].setTranslationX(hzaVar.getMeasuredWidth() * f);
                hzaVarArr[1].setTranslationX((hzaVarArr[0].getMeasuredWidth() * f) - hzaVarArr[0].getMeasuredWidth());
            }
            Y0(getTabProgress());
            float U = U(f);
            this.g0 = U;
            int i5 = 4;
            if (U != 0.0f && q() && !m0()) {
                i = 0;
            } else {
                i = 4;
            }
            this.i0.setVisibility(i);
            t7 t7Var = this.e0;
            if (t7Var != null && !q()) {
                if (x0()) {
                    i3 = 8;
                } else {
                    i3 = 4;
                }
                setSearchItemVisibility(i3);
                this.f0 = 0.0f;
            } else {
                this.f0 = V(f);
                P1();
            }
            K1(false);
            if (i4 == 0) {
                hza hzaVar3 = hzaVarArr[0];
                hzaVarArr[0] = hzaVarArr[1];
                hzaVarArr[1] = hzaVar3;
                hzaVar3.setVisibility(8);
                if (t7Var != null && this.o0 == 2) {
                    if (x0()) {
                        i5 = 8;
                    }
                    setSearchItemVisibility(i5);
                }
                this.o0 = (byte) 0;
                u1();
            }
        }
    }

    public final Boolean U1(View view, View view2) {
        if (!r0()) {
            hza[] hzaVarArr = this.b0;
            boolean z = false;
            hza hzaVar = hzaVarArr[0];
            if (hzaVar != null) {
                if (!this.b1 || !l0(hzaVar.y)) {
                    boolean l0 = l0(hzaVarArr[0].y);
                    int[] iArr = this.d1;
                    int R = R(l0 ? 1 : 0, iArr[l0 ? 1 : 0], false);
                    if (view2 != null && R == R(l0 ? 1 : 0, R, false)) {
                        view2.setEnabled(false);
                        view2.animate().alpha(0.5f).start();
                    }
                    if (iArr[l0 ? 1 : 0] != R) {
                        if (view != null && !view.isEnabled()) {
                            view.setEnabled(true);
                            view.animate().alpha(1.0f).start();
                        }
                        if (!l0) {
                            hwa.A(R);
                        } else if (W(hzaVarArr[0].y) >= 5 || y0(hzaVarArr[0].y)) {
                            hwa.E(R);
                        }
                        S1(l0 ? 1 : 0, R);
                    }
                    if (R != R(l0 ? 1 : 0, R, false)) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (m0()) {
            return 0.0f;
        }
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[1];
        if (hzaVar != null && u0(hzaVar.y) && hzaVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        hza hzaVar2 = hzaVarArr[0];
        if (hzaVar2 != null && u0(hzaVar2.y) && hzaVarArr[0].y != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final int W(int i) {
        j0b A1;
        onb onbVar;
        if (l0(i) && (A1 = A1(i)) != null && (onbVar = A1.s) != null) {
            return onbVar.g();
        }
        return 0;
    }

    public final int X(int i) {
        float f;
        pxa pxaVar = this.P;
        if (pxaVar != null && (y0(i) || i == 8)) {
            f = pxaVar.getVisibilityFactor() * cm.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public void X0() {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        if (!x0() && !m0()) {
            z = false;
        } else {
            z = true;
        }
        h0b h0bVar = this.T.x;
        if (h0bVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            h0bVar.b(z4);
        }
        h0b h0bVar2 = this.S.x;
        if (h0bVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            h0bVar2.b(z3);
        }
        for (l0b l0bVar : this.a2.values()) {
            k0b k0bVar = l0bVar.c;
            if (k0bVar.s != null) {
                h0b h0bVar3 = k0bVar.x;
                if (z && getClosestTab() == l0bVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                h0bVar3.b(z2);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            fya fyaVar = this.A0;
            if (fyaVar != null && fyaVar.a() && getSelectedTab() == 11) {
                i = 2131745472;
            } else {
                i = 2131745440;
            }
            t7Var.setSearchFieldHint(on6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public void Y0(float f) {
        P0();
    }

    public final void Z0(int i, long j, e eVar) {
        new eja(eVar, j, this.d1[1], new tz7(this, j, i, (byte) 2)).show();
    }

    public final float a0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i3 >= hzaVarArr.length) {
                break;
            }
            hza hzaVar = hzaVarArr[i3];
            if (hzaVar != null) {
                int i5 = hzaVar.y;
                if ((z && i == 8 && y0(i5)) || i5 == i) {
                    i4++;
                    width = hzaVarArr[i3].getTranslationX();
                }
            }
            i3++;
        }
        if (i4 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void a1(int i, long j, e eVar) {
        ek.s0(eVar, on6.M0(2131751557, null), cm.V2(on6.a0(null, null, 2131744319, getStoriesController().v(i, j))), on6.M0(2131751557, null), true, new k02(this, j, i, (byte) 6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.ui));
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.si));
        hashSet.add(Integer.valueOf(j6c.ti));
        hashSet.add(Integer.valueOf(j6c.E6));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.kj));
        hashSet.add(Integer.valueOf(j6c.ri));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.di));
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.r7));
        hashSet.add(Integer.valueOf(j6c.n7));
        hashSet.add(Integer.valueOf(j6c.q7));
        hashSet.add(Integer.valueOf(j6c.Vd));
        hashSet.add(Integer.valueOf(j6c.hd));
    }

    public final float b0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i3 < hzaVarArr.length) {
                hza hzaVar = hzaVarArr[i3];
                if (hzaVar != null) {
                    int i4 = hzaVar.y;
                    if ((z && i == 8 && y0(i4)) || i4 == i) {
                        f = (1.0f - Math.abs(hzaVarArr[i3].getTranslationX() / getWidth())) + f;
                    }
                }
                i3++;
            } else {
                return f;
            }
        }
    }

    public final void b1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        f6c resourceProvider = eVar.getResourceProvider();
        gg ggVar = new gg(this, j, i, (byte) 6);
        Pattern pattern = ek.a;
        ek.O(context, eVar, on6.M0(2131744306, null), on6.M0(2131744305, null), on6.M0(2131744304, null), v, 12, on6.M0(2131745884, null), resourceProvider, ggVar);
    }

    public final int c0(int i) {
        f6c f6cVar = this.s1;
        if (f6cVar != null) {
            return f6cVar.i(i);
        }
        return j6c.v0(null, i, false);
    }

    public final void c1(int i, boolean z) {
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr[0].y == i) {
            return;
        }
        hza hzaVar = hzaVarArr[1];
        hzaVar.y = i;
        hzaVar.setVisibility(0);
        i0();
        C1(true);
        this.Y0 = z;
        X0();
        m(!u0(i));
        K1(true);
    }

    public final void d1(String str) {
        boolean G3 = cm.G3(str);
        e eVar = this.i1;
        if (G3) {
            ek.n0(eVar, str, true, true);
        } else {
            l21.u(eVar.getParentActivity(), str);
        }
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0b.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hya hyaVar = this.z0;
        if (hyaVar != null) {
            canvas.save();
            canvas.translate(hyaVar.getX(), hyaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        eya eyaVar = this.I0;
        if (eyaVar != null) {
            int i = eyaVar.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(eyaVar.getX(), eyaVar.getY());
                eyaVar.setDrawOverlay(true);
                eyaVar.draw(canvas);
                eyaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.Q1 && (view instanceof hza) && this.U1 < this.S1) {
            canvas.save();
            canvas.clipRect(0, -this.U1, getWidth(), getHeight() + this.T1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.I0 && this.G0 == null) {
            canvas.save();
            hza[] hzaVarArr = this.b0;
            float top = hzaVarArr[0].getTop();
            pxa pxaVar = this.P;
            if (pxaVar != null && ((i = hzaVarArr[0].y) == 8 || y0(i))) {
                top -= pxaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + cm.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final boolean e0() {
        if (this.i1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public int e1() {
        return -1;
    }

    public final void f(View view) {
        hza[] hzaVarArr = this.b0;
        addView(view, Math.max(indexOfChild(hzaVarArr[0]), indexOfChild(hzaVarArr[1])) + 1, zdf.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        SparseArray[] sparseArrayArr;
        ug7 ug7Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                sparseArrayArr = this.Q0;
                if (i3 >= sparseArrayArr[i].size()) {
                    break;
                }
                arrayList.add(Integer.valueOf(sparseArrayArr[i].keyAt(i3)));
                i3++;
            }
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                Integer num = (Integer) obj;
                if (num.intValue() > 0 && (ug7Var = (ug7) sparseArrayArr[i].get(num.intValue())) != null && (message = ug7Var.k) != null && message.noforwards) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return z;
            }
        }
        return z;
    }

    public final void f1(ArrayList arrayList, boolean z) {
        boolean z2;
        boolean z3;
        tya tyaVar = this.S;
        if (tyaVar != null && tyaVar.s != null) {
            e eVar = this.i1;
            if (z && arrayList.size() > eVar.getMessagesController().q4.z2.f()) {
                y40.w(on6.G(eVar.getMessagesController().q4.z2.f(), "StoriesPinLimit", new Object[0]), d51.b0(eVar), 2131623982, 36);
                return;
            }
            onb onbVar = tyaVar.s;
            int i = onbVar.c;
            ArrayList arrayList2 = onbVar.g;
            ArrayList arrayList3 = new ArrayList(arrayList2);
            boolean z4 = true;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Integer num = (Integer) arrayList.get(size);
                num.getClass();
                if (z) {
                    if (!arrayList3.contains(num)) {
                        arrayList3.add(0, num);
                    }
                } else if (arrayList3.contains(num)) {
                    arrayList3.remove(num);
                }
            }
            if (arrayList3.size() > ep7.s1(i).q4.z2.f()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (arrayList2.size() != arrayList3.size()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList2.size()) {
                            break;
                        } else if (arrayList2.get(i3) != arrayList3.get(i3)) {
                            z3 = true;
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                if (z3) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList3);
                    onbVar.d(true);
                    TL_stories.TL_togglePinnedToTop tL_togglePinnedToTop = new TL_stories.TL_togglePinnedToTop();
                    tL_togglePinnedToTop.id.addAll(arrayList2);
                    tL_togglePinnedToTop.peer = ep7.s1(i).j1(onbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tL_togglePinnedToTop, new hi2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                y40.w(on6.G(eVar.getMessagesController().q4.z2.f(), "StoriesPinLimit", new Object[0]), d51.b0(eVar), 2131623982, 36);
            } else if (z) {
                d51.b0(eVar).I(2131624070, cm.V2(on6.G(arrayList.size(), "StoriesPinned", new Object[0])), on6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                y40.w(on6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), d51.b0(eVar), 2131624076, 36);
            }
        }
    }

    public final SpannableStringBuilder g() {
        if (this.L1 == null) {
            this.L1 = new SpannableStringBuilder();
            boolean n0 = n0();
            SpannableStringBuilder spannableStringBuilder = this.L1;
            if (n0) {
                spannableStringBuilder.append((CharSequence) on6.M0(2131746308, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.L1.setSpan(new mq2(2131231151, 0), 0, 1, 33);
                this.L1.append((CharSequence) "  ").append((CharSequence) on6.M0(2131744333, null));
            }
        }
        return this.L1;
    }

    public final boolean g0(int i) {
        if (i != 0) {
            if (((i != 8 && !y0(i)) || !TextUtils.isEmpty(getStoriesHashtag())) && i != 9 && i != 11 && i != 13) {
                if (i != 14 || this.O == null) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean g1(MotionEvent motionEvent, boolean z) {
        int i;
        hza hzaVar;
        lxa lxaVar;
        int i3;
        int i4;
        int closestTab = getClosestTab();
        hya hyaVar = this.z0;
        SparseIntArray sparseIntArray = hyaVar.S;
        int i5 = hyaVar.n;
        int i6 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i7 = sparseIntArray.get(i5 + i, -1);
        pxa pxaVar = this.P;
        if (pxaVar != null) {
            if (!y0(closestTab) && closestTab != 8) {
                if (y0(i7) || i7 == 8) {
                    i6 = pxaVar.getCurrentAlbumId();
                }
            } else {
                o3d o3dVar = pxaVar.b;
                SparseIntArray sparseIntArray2 = o3dVar.f0;
                int i8 = o3dVar.J;
                if (z) {
                    i4 = 1;
                } else {
                    i4 = -1;
                }
                i6 = sparseIntArray2.get(i8 + i4, -1);
            }
            if (i6 == 0) {
                i7 = 8;
            } else if (i6 > 0) {
                i7 = y1(i6).a;
            }
        }
        if (i7 >= 0) {
            if (this.e0 != null && !q()) {
                if (x0()) {
                    i3 = 8;
                } else {
                    i3 = 4;
                }
                setSearchItemVisibility(i3);
                this.f0 = 0.0f;
            } else {
                this.f0 = V(0.0f);
                O1(0.0f);
            }
            if ((!this.M0 || getSelectedTab() != 11) && (!p() || !this.p1 || (getClosestTab() != 8 && !y0(getClosestTab())))) {
                hza[] hzaVarArr = this.b0;
                hza hzaVar2 = hzaVarArr[0];
                if (hzaVar2 != null && hzaVar2.y == 13 && (lxaVar = this.N) != null) {
                    ts0 ts0Var = lxaVar.n;
                    if (!z) {
                    }
                }
                hza hzaVar3 = hzaVarArr[0];
                mxa mxaVar = this.O;
                if (hzaVar3 != null && hzaVar3.y == 14 && mxaVar != null) {
                    ts0 ts0Var2 = mxaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.p1 || (hzaVar = hzaVarArr[0]) == null || hzaVar.y != 13) && ((mxaVar == null || !mxaVar.h()) && (pxaVar == null || !pxaVar.f))) {
                    K1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    i0();
                    this.l1 = false;
                    this.k1 = true;
                    this.m1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    hyaVar.setEnabled(false);
                    hza hzaVar4 = hzaVarArr[1];
                    hzaVar4.y = i7;
                    hzaVar4.setVisibility(0);
                    this.Y0 = z;
                    C1(true);
                    if (z) {
                        hzaVarArr[1].setTranslationX(hzaVarArr[0].getMeasuredWidth());
                    } else {
                        hzaVarArr[1].setTranslationX(-hzaVarArr[0].getMeasuredWidth());
                    }
                    Y0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public SparseArray<ug7> getActionModeSelected() {
        return this.Q0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        hza hzaVar;
        hza hzaVar2;
        boolean z;
        boolean z2;
        onb onbVar;
        onb onbVar2;
        float f = 1.0f;
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr != null && (hzaVar = hzaVarArr[0]) != null && (hzaVar2 = hzaVarArr[1]) != null && hzaVar.r != null && hzaVar2.r != null) {
            int i = hzaVar.y;
            int i3 = hzaVar2.y;
            if (!y0(i) && i != 8) {
                z = false;
            } else {
                z = true;
            }
            if (!y0(i3) && i3 != 8) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z || z2) {
                float visibilityFactor = 1.0f - hzaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - hzaVarArr[1].r.getVisibilityFactor();
                j0b A1 = A1(hzaVarArr[0].y);
                if (i == 8 || (A1 != null && (onbVar2 = A1.s) != null && onbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                j0b A12 = A1(i3);
                if (i3 != 8 && (A12 == null || (onbVar = A12.s) == null || onbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return cm.U1(visibilityFactor, f, Math.abs(hzaVarArr[0].getTranslationX() / hzaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[1];
        if (hzaVar != null && hzaVar.getVisibility() == 0) {
            if (this.X0 && !this.Z0) {
                return hzaVarArr[1].y;
            }
            if (Math.abs(hzaVarArr[1].getTranslationX()) < hzaVarArr[1].getMeasuredWidth() / 2.0f) {
                return hzaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public bn9 getCurrentListView() {
        rya ryaVar;
        hza hzaVar = this.b0[0];
        int i = hzaVar.y;
        if (i == 13) {
            return this.N.getCurrentListView();
        }
        if (i == 14) {
            return this.O.getCurrentListView();
        }
        if (i == 12 && (ryaVar = this.M) != null) {
            return ryaVar.a.D0;
        }
        return hzaVar.h;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.g1[0].q;
    }

    public TextView getSaveItem() {
        return this.h0;
    }

    public t7 getSearchItem() {
        return this.e0;
    }

    public ei9 getSearchOptionsItem() {
        return this.j0;
    }

    public int getSectionContentAboveTop() {
        if (this.Q1) {
            return Math.min(this.U1, this.S1);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.z0.getCurrentTabId();
        pxa pxaVar = this.P;
        if (pxaVar != null && currentTabId == 8) {
            int currentAlbumId = pxaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return y1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public TL_stories.MediaArea getStoriesArea() {
        return null;
    }

    public String getStoriesHashtag() {
        return null;
    }

    public String getStoriesHashtagUsername() {
        return null;
    }

    @Deprecated
    public float getTabProgress() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i < hzaVarArr.length) {
                hza hzaVar = hzaVarArr[i];
                if (hzaVar != null) {
                    f = ((1.0f - Math.abs(hzaVar.getTranslationX() / getWidth())) * hzaVar.y) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<o7c> getThemeDescriptions() {
        ArrayList<o7c> arrayList = new ArrayList<>();
        arrayList.add(new o7c(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.t6));
        int i = j6c.t8;
        arrayList.add(new o7c(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new o7c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new o7c(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = j6c.s8;
        ImageView imageView = this.t0;
        arrayList.add(new o7c(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (n7c) null, i3));
        arrayList.add(new o7c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (n7c) null, j6c.pi));
        hya hyaVar = this.z0;
        arrayList.add(new o7c(hyaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.oi));
        arrayList.add(new o7c(hyaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.ni));
        arrayList.add(new o7c(hyaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.qi));
        eya eyaVar = this.I0;
        if (eyaVar != null) {
            arrayList.add(new o7c(eyaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (n7c) null, j6c.p7));
            arrayList.add(new o7c(eyaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (n7c) null, j6c.o7));
            arrayList.add(new o7c(eyaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (n7c) null, j6c.s7));
            arrayList.add(new o7c(eyaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (n7c) null, j6c.u7));
        }
        final int i4 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i4 < hzaVarArr.length) {
                n7c n7cVar = new n7c() {
                    @Override
                    public final void b() {
                        hza[] hzaVarArr2 = m0b.this.b0;
                        int i5 = i4;
                        txa txaVar = hzaVarArr2[i5].h;
                        if (txaVar != null) {
                            int childCount = txaVar.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                View childAt = hzaVarArr2[i5].h.getChildAt(i6);
                                if (childAt instanceof q0b) {
                                    q0b q0bVar = (q0b) childAt;
                                    for (int i7 = 0; i7 < 6; i7++) {
                                        q0bVar.a[i7].e.invalidate();
                                    }
                                } else if (childAt instanceof cb9) {
                                    ((cb9) childAt).y(0);
                                } else if (childAt instanceof wtc) {
                                    ((wtc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new o7c(hzaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
                arrayList.add(new o7c(hzaVarArr[i4].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.c6));
                arrayList.add(new o7c(hzaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
                int i5 = j6c.b6;
                arrayList.add(new o7c(hzaVarArr[i4].h, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, i5));
                arrayList.add(new o7c(hzaVarArr[i4].h, 0, new Class[]{wtc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, n7cVar, j6c.h6));
                arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.I7));
                arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.J7));
                arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.K7));
                arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.L7));
                arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.M7));
                arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.N7));
                arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.O7));
                int i6 = j6c.c7;
                arrayList.add(new o7c(hzaVarArr[i4].h, 8192, new Class[]{jwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i6));
                int i7 = j6c.e7;
                arrayList.add(new o7c(hzaVarArr[i4].h, 16384, new Class[]{jwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i7));
                arrayList.add(new o7c(hzaVarArr[i4].h, 8, new Class[]{jwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (n7c) null, j6c.ij));
                arrayList.add(new o7c(hzaVarArr[i4].h, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, i5));
                arrayList.add(new o7c(hzaVarArr[i4].h, 8192, new Class[]{fwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i6));
                arrayList.add(new o7c(hzaVarArr[i4].h, 16384, new Class[]{fwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i7));
                arrayList.add(new o7c(hzaVarArr[i4].h, 8192, new Class[]{mwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i6));
                arrayList.add(new o7c(hzaVarArr[i4].h, 16384, new Class[]{mwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i7));
                arrayList.add(new o7c(hzaVarArr[i4].h, 8192, new Class[]{q0b.class}, (Paint) null, (Drawable[]) null, n7cVar, i6));
                arrayList.add(new o7c(hzaVarArr[i4].h, 16384, new Class[]{q0b.class}, (Paint) null, (Drawable[]) null, n7cVar, i7));
                arrayList.add(new o7c(hzaVarArr[i4].h, 0, new Class[]{r03.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (n7c) null, j6c.ui));
                arrayList.add(new o7c(hzaVarArr[i4].h, 8192, new Class[]{r03.class}, (Paint) null, (Drawable[]) null, n7cVar, i6));
                arrayList.add(new o7c(hzaVarArr[i4].h, 16384, new Class[]{r03.class}, (Paint) null, (Drawable[]) null, n7cVar, i7));
                arrayList.add(new o7c(hzaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (n7c) null, j6c.V6));
                arrayList.add(new o7c(hzaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
                arrayList.add(new o7c(hzaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.s6));
                i4++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.d2;
    }

    public final void h(kza kzaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = muc.p(ep7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)));
        } else {
            K = dg2.K(ep7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        ny6.v(sb, ep7.s1(eVar.getCurrentAccount()).S2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        kzaVar.x1(2131231769, new es9(this, sb2, eVar, (byte) 26), on6.M0(2131744312, null), false, true);
    }

    public final boolean h0() {
        ArrayList arrayList;
        mxa mxaVar = this.O;
        if (mxaVar != null && mxaVar.h()) {
            return mxaVar.g();
        }
        pxa pxaVar = this.P;
        if (pxaVar != null && pxaVar.f) {
            if (!pxaVar.a()) {
                j0b reorderingAlbumAdapter = getReorderingAlbumAdapter();
                if (reorderingAlbumAdapter != null && (arrayList = this.w1) != null && !arrayList.equals(reorderingAlbumAdapter.P())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void i(kza kzaVar) {
        float f;
        final View[] viewArr = {kzaVar.x1(2131232452, new Runnable(this) {
            public final m0b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                m0b m0bVar = this.b;
                switch (b) {
                    case 0:
                        m0bVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        m0bVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, on6.M0(2131748332, null), false, false), kzaVar.x1(2131232453, new Runnable(this) {
            public final m0b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                m0b m0bVar = this.b;
                switch (b) {
                    case 0:
                        m0bVar.T1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        m0bVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, on6.M0(2131748331, null), false, false)};
        View view = viewArr[0];
        float f2 = 0.5f;
        if (view != null) {
            view.setEnabled(s());
            View view2 = viewArr[0];
            if (s()) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            view2.setAlpha(f);
        }
        View view3 = viewArr[1];
        if (view3 != null) {
            view3.setEnabled(t());
            View view4 = viewArr[1];
            if (t()) {
                f2 = 1.0f;
            }
            view4.setAlpha(f2);
        }
    }

    public final void i0() {
        cm.r(this.D0);
        hn1 hn1Var = this.B0;
        if (hn1Var.getTag() == null) {
            return;
        }
        hn1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(hn1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(hn1Var, View.TRANSLATION_Y, (-cm.M(48.0f)) + this.F0));
        this.C0.setInterpolator(i83.g);
        this.C0.addListener(new jya(this, (byte) 0));
        this.C0.start();
    }

    public final void i1(gn9 gn9Var) {
        if (gn9Var instanceof g0b) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (gn9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            vza vzaVar = this.y;
            if (gn9Var == vzaVar) {
                vzaVar.r = null;
            }
        }
    }

    public final void j(txa txaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = txaVar.getChildCount();
        js4 js4Var = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = txaVar.getChildAt(i3);
            if (childAt instanceof js4) {
                js4Var = childAt;
            }
        }
        if (js4Var != null) {
            txaVar.removeView(js4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new lya(this, txaVar, sparseBooleanArray, js4Var, i));
    }

    public boolean j0() {
        return false;
    }

    @Override
    public final void k(yk3 yk3Var) {
        int i;
        e eVar = this.i1;
        if (eVar != null && eVar.getMessagesController().O1().J(yk3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            kub orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = yk3Var.getDialogId();
            dob a = dob.a((bn9) yk3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                i = cm.M(68.0f);
            } else {
                i = 0;
            }
            a.s += i;
            orCreateStoryViewer.H(context, dialogId, a);
        }
    }

    public boolean k0() {
        return !(this instanceof vp5);
    }

    public final void k1(int i) {
        hya hyaVar;
        if (!this.A1 && (hyaVar = this.z0) != null) {
            hyaVar.h(null, i, hyaVar.T.get(i));
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void l1(float f, int i) {
        int i3;
        hya hyaVar = this.z0;
        if (hyaVar != null) {
            if (y0(i)) {
                i3 = 8;
            } else {
                i3 = i;
            }
            hyaVar.j(f, i3);
        }
        pxa pxaVar = this.P;
        if (pxaVar != null) {
            o3d o3dVar = pxaVar.b;
            if (y0(i)) {
                o3dVar.h(f, x1(i));
            } else if (i == 8) {
                o3dVar.h(f, 0);
            }
        }
    }

    public final void m(boolean z) {
        int i;
        ei9 ei9Var = this.j0;
        if (ei9Var != null && this.K1 != z) {
            this.K1 = z;
            if (!z && ei9Var.getAnimatedDrawable().e0 < 20) {
                ei9Var.getAnimatedDrawable().L(0);
            } else {
                bi9 animatedDrawable = ei9Var.getAnimatedDrawable();
                if (this.K1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            ei9Var.getAnimatedDrawable().start();
        }
    }

    public boolean m0() {
        return false;
    }

    public final void m1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i < hzaVarArr.length) {
                hza hzaVar = hzaVarArr[i];
                if (hzaVar.y != 7 || hzaVar.h.getAdapter() == null || hzaVarArr[i].h.getAdapter().b() == 0 || this.i1.getMessagesController().O1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.d == 0) {
                    yya yyaVar = this.Q;
                    yyaVar.d = chatFull;
                    yyaVar.e = arrayList;
                }
                R1(true);
                for (int i3 = 0; i3 < hzaVarArr.length; i3++) {
                    hza hzaVar2 = hzaVarArr[i3];
                    if (hzaVar2.y == 7 && hzaVar2.h.getAdapter() != null) {
                        cm.s2(hzaVarArr[i3].h);
                    }
                }
                return;
            }
        }
    }

    public final void n() {
        int i = this.R1;
        int i3 = this.d2;
        p1((cm.M(6.666f) + i) - l2, this.G0);
        int i4 = i + i3;
        p1(i4, this.z0);
        p1(i4, this.s0);
        p1(cm.M(52.0f) + i + i3, this.B0);
        p1(cm.M(4.0f) + i + i3, this.A0);
        p1(cm.M(48.0f) + i + i3, this.P);
        if (this.Z1 != i3) {
            this.Z1 = i3;
            Runnable runnable = this.Y1;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final boolean n0() {
        TLRPC.User X1;
        long j = this.a1;
        if (j > 0 && (X1 = ep7.s1(this.i1.getCurrentAccount()).X1(Long.valueOf(j))) != null && X1.bot) {
            return true;
        }
        return false;
    }

    public final void n1(int i, int i3, int i4, int i5) {
        hza[] hzaVarArr;
        boolean z;
        boolean z2;
        this.Q1 = true;
        this.R1 = i;
        this.S1 = i3;
        this.T1 = i4;
        this.M1 = i5;
        n();
        mxa mxaVar = this.O;
        if (mxaVar != null) {
            if (mxaVar.Q != i3 || mxaVar.R != i4) {
                mxaVar.Q = i3;
                mxaVar.R = i4;
                if (i3 == 0 && i4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                mxaVar.setClipChildren(z);
                ts0 ts0Var = mxaVar.h;
                if (i3 == 0 && i4 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ts0Var.setClipChildren(z2);
                mxaVar.q();
            }
            I1();
        }
        for (hza hzaVar : this.b0) {
            if (hzaVar != null) {
                hzaVar.setClipChildren(false);
                L1(hzaVar);
                setPageOverscan(hzaVar.h);
                int paddingTop = hzaVar.h.getPaddingTop();
                txa txaVar = hzaVar.h;
                int paddingLeft = txaVar.getPaddingLeft();
                txa txaVar2 = hzaVar.h;
                int T = T(hzaVar.y);
                txaVar2.l3 = T;
                int paddingRight = hzaVar.h.getPaddingRight();
                txa txaVar3 = hzaVar.h;
                int S = S(x0());
                txaVar3.m3 = S;
                txaVar.setPadding(paddingLeft, T, paddingRight, S);
                int paddingTop2 = paddingTop - hzaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    cm.K(hzaVar.h, new twa(hzaVar, paddingTop2, (byte) 1));
                }
                hzaVar.r.setPadding(0, i, 0, i5);
                rya ryaVar = this.M;
                if (ryaVar != null && ryaVar.getParent() == hzaVar) {
                    p1(cm.M(56.0f) + i, ryaVar);
                }
                lxa lxaVar = this.N;
                if (lxaVar != null && lxaVar.getParent() == hzaVar) {
                    p1(i, lxaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public final boolean o0() {
        e eVar;
        if (this.U0 != null && (eVar = this.i1) != null) {
            return dg2.V(eVar.getMessagesController().M0(Long.valueOf(this.U0.id)));
        }
        return false;
    }

    public final void o1(int i, boolean z) {
        this.r0.a(i, z);
        z2b z2bVar = this.f;
        if (z2bVar != null) {
            z2bVar.X(i, z);
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i < hzaVarArr.length) {
                txa txaVar = hzaVarArr[i].h;
                if (txaVar != null) {
                    txaVar.getViewTreeObserver().addOnPreDrawListener(new mya(this, i, (byte) 0));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!D() && !this.z0.L && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onMeasure(int i, int i3) {
        int i4;
        m0b m0bVar;
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i);
        aza azaVar = this.q1;
        int i7 = 0;
        if (azaVar.d() != null) {
            i4 = azaVar.d().getHeight();
        } else {
            i4 = 0;
        }
        if (i4 == 0) {
            i4 = View.MeasureSpec.getSize(i3);
        }
        setMeasuredDimension(size, i4);
        int childCount = getChildCount();
        while (i7 < childCount) {
            View childAt = this.getChildAt(i7);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt instanceof hza) {
                    m0bVar = this;
                    i5 = i;
                    m0bVar.measureChildWithMargins(childAt, i5, 0, View.MeasureSpec.makeMeasureSpec(i4, 1073741824), 0);
                    txa txaVar = ((hza) childAt).h;
                    txaVar.setPadding(txaVar.getPaddingLeft(), txaVar.j3, txaVar.getPaddingRight(), txaVar.k3);
                } else {
                    m0bVar = this;
                    i5 = i;
                    i6 = i3;
                    m0bVar.measureChildWithMargins(childAt, i5, 0, i6, 0);
                    i7++;
                    this = m0bVar;
                    i = i5;
                    i3 = i6;
                }
            } else {
                m0bVar = this;
                i5 = i;
            }
            i6 = i3;
            i7++;
            this = m0bVar;
            i = i5;
            i3 = i6;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        int i3;
        boolean z2 = false;
        if (!this.A1) {
            e eVar = this.i1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).h() && !D() && !r0()) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.o1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.o1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    pr5 pr5Var = this.r1;
                    if (pr5Var != null) {
                        pr5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.k1 && !this.l1) {
                    if (motionEvent.getY() >= cm.M(90.0f) + this.R1) {
                        this.j1 = motionEvent.getPointerId(0);
                        this.l1 = true;
                        this.m1 = (int) motionEvent.getX();
                        this.n1 = (int) motionEvent.getY();
                        this.o1.clear();
                        return this.k1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.j1) {
                    int x = (int) (motionEvent.getX() - this.m1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.n1);
                    boolean z3 = this.k1;
                    hza[] hzaVarArr = this.b0;
                    if (z3 && (!this.Y0 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!g1(motionEvent, z)) {
                            this.l1 = true;
                            this.k1 = false;
                            hzaVarArr[0].setTranslationX(0.0f);
                            hza hzaVar = hzaVarArr[1];
                            if (this.Y0) {
                                i3 = hzaVarArr[0].getMeasuredWidth();
                            } else {
                                i3 = -hzaVarArr[0].getMeasuredWidth();
                            }
                            hzaVar.setTranslationX(i3);
                            l1(0.0f, hzaVarArr[1].y);
                            Y0(getTabProgress());
                        }
                    }
                    if (this.l1 && !this.k1) {
                        if (Math.abs(x) >= cm.c1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            g1(motionEvent, z2);
                        }
                    } else if (this.k1) {
                        hzaVarArr[0].setTranslationX(x);
                        if (this.Y0) {
                            hzaVarArr[1].setTranslationX(hzaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            hzaVarArr[1].setTranslationX(x - hzaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / hzaVarArr[0].getMeasuredWidth();
                        if (!q()) {
                            this.f0 = 0.0f;
                        } else {
                            this.f0 = V(abs2);
                            O1(abs2);
                            float U = U(abs2);
                            this.g0 = U;
                            if (U != 0.0f && q() && !m0()) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                            this.i0.setVisibility(i);
                        }
                        K1(false);
                        l1(abs2, hzaVarArr[1].y);
                        Y0(getTabProgress());
                        X0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.j1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    w1(motionEvent);
                }
                return this.k1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean n0 = n0();
        long j = this.a1;
        e eVar = this.i1;
        if (n0) {
            TLRPC.User X1 = ep7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j));
            if (X1 == null || !X1.bot || !X1.bot_can_edit) {
                return false;
            }
            return true;
        } else if (!x0()) {
            if (eVar == null || !eVar.getMessagesController().O1().g(j)) {
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public final boolean p0() {
        if (!t0()) {
            int closestTab = getClosestTab();
            if (p() && this.p1) {
                if (closestTab == 8 || closestTab == 13 || y0(closestTab)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public boolean q() {
        return !(this instanceof vp5);
    }

    public void q1(boolean z) {
        float f;
        if (this.p1 != z) {
            this.p1 = z;
            V0();
            z2b z2bVar = this.f;
            if (z2bVar != null) {
                if (z) {
                    Q1();
                    z2bVar.e0();
                } else {
                    z2bVar.J();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.C1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.s0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.C1 = animatorSet2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, View.ALPHA, f));
            this.C1.setDuration(180L);
            this.C1.addListener(new tsa((byte) 1, this, z));
            this.C1.start();
            if (z) {
                Q1();
            }
        }
    }

    public final boolean r0() {
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr == null) {
            return false;
        }
        for (hza hzaVar : hzaVarArr) {
            if (hzaVar != null && hzaVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final boolean s() {
        hza hzaVar;
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr != null && (hzaVar = hzaVarArr[0]) != null) {
            boolean l0 = l0(hzaVar.y);
            int i = this.d1[l0 ? 1 : 0];
            if (i != R(l0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0() {
        hza[] hzaVarArr = this.b0;
        hza hzaVar = hzaVarArr[0];
        if (hzaVar == null || hzaVar.h.getFastScroll() == null || !hzaVarArr[0].h.getFastScroll().n) {
            return false;
        }
        return true;
    }

    public final void s1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0b.s1(int, boolean):void");
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        int i;
        TLRPC.ChatFull chatFull2 = this.U0;
        if (chatFull2 != null && chatFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.U0 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.T0 == 0) {
                this.T0 = -j;
                int i3 = 0;
                while (true) {
                    b0b[] b0bVarArr = this.g1;
                    if (i3 >= b0bVarArr.length) {
                        break;
                    }
                    if (b0bVarArr[i3].b[1].size() == 0) {
                        b0b b0bVar = b0bVarArr[i3];
                        b0bVar.j[1] = this.U0.migrated_from_max_id;
                        b0bVar.i[1] = false;
                    }
                    i3++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.U0;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            hya hyaVar = this.z0;
            if (hyaVar != null) {
                if (m0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                hyaVar.setInitialTabId(i);
            }
            R1(true);
            C1(false);
        }
    }

    public void setCommonGroupsCount(int i) {
        if (this.d == 0) {
            this.O0[6] = i;
        }
        R1(true);
        z();
    }

    public void setForwardRestrictedHint(pr5 pr5Var) {
        this.r1 = pr5Var;
    }

    public void setMergeDialogId(long j) {
        this.T0 = j;
    }

    public void setNewMediaCounts(int[] iArr) {
        int[] iArr2;
        int i = 0;
        while (true) {
            iArr2 = this.O0;
            if (i > 6 || iArr2[i] >= 0) {
                break;
            }
            i++;
        }
        System.arraycopy(iArr, 0, iArr2, 0, 6);
        R1(true);
        z();
        if (iArr2[0] >= 0) {
            L0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.Y1 = runnable;
    }

    @Override
    public final void setPadding(int i, int i3, int i4, int i5) {
        this.z1 = i3;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i7 >= hzaVarArr.length) {
                break;
            }
            hzaVarArr[i7].setTranslationY(this.z1);
            i7++;
        }
        ep3 ep3Var = this.G0;
        if (ep3Var != null) {
            if (ep3Var != null) {
                ep3Var.setTranslationY(this.z1);
            }
        } else {
            eya eyaVar = this.I0;
            if (eyaVar != null) {
                eyaVar.setTranslationY(cm.M(48.0f) + i3);
            }
        }
        this.F0 = i3;
        hn1 hn1Var = this.B0;
        if (hn1Var.getTag() == null) {
            i6 = -cm.M(48.0f);
        }
        hn1Var.setTranslationY(i6 + this.F0);
    }

    public void setPagesBackground(lza lzaVar) {
        hza[] hzaVarArr;
        this.N1 = lzaVar;
        for (hza hzaVar : this.b0) {
            if (hzaVar != null) {
                L1(hzaVar);
                hzaVar.invalidate();
            }
        }
    }

    public void setPagesGlassEngine(b95 b95Var) {
        hza[] hzaVarArr;
        this.V1 = b95Var;
        mxa mxaVar = this.O;
        if (mxaVar != null) {
            mxaVar.setGlassEngine(b95Var);
        }
        for (hza hzaVar : this.b0) {
            if (hzaVar != null) {
                hzaVar.h.setCaptureSectionsDecoratorAllowed(true);
                b95Var.b(hzaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.M1 != i) {
            this.M1 = i;
            hza[] hzaVarArr = this.b0;
            if (hzaVarArr != null) {
                for (hza hzaVar : hzaVarArr) {
                    if (hzaVar != null) {
                        txa txaVar = hzaVar.h;
                        int paddingLeft = txaVar.getPaddingLeft();
                        txa txaVar2 = hzaVar.h;
                        int i3 = txaVar2.j3;
                        int paddingRight = txaVar2.getPaddingRight();
                        txa txaVar3 = hzaVar.h;
                        int S = S(x0());
                        txaVar3.m3 = S;
                        txaVar.setPadding(paddingLeft, i3, paddingRight, S);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.U1 != i) {
            this.U1 = i;
            invalidate();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setPinnedToTop(boolean z) {
        if (this.a != z) {
            w();
            this.a = z;
            int i = 0;
            while (true) {
                hza[] hzaVarArr = this.b0;
                if (i < hzaVarArr.length) {
                    G1(hzaVarArr[i], true);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        boolean z;
        TLRPC.UserFull userFull2 = this.V0;
        if (userFull2 != null && userFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.V0 = userFull;
        R1(true);
        if (userFull != null && z != userFull.stories_pinned_available) {
            k1(8);
        }
    }

    public void setVisibleHeight(int i) {
        boolean z;
        int i3;
        float f;
        int M;
        this.B1 = i;
        int i4 = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i4 >= hzaVarArr.length) {
                break;
            }
            dya dyaVar = hzaVarArr[i4].r;
            int measuredHeight = getMeasuredHeight();
            hza hzaVar = hzaVarArr[i4];
            dya dyaVar2 = hzaVar.r;
            int i5 = hzaVar.y;
            if (i5 != 8 && !y0(i5)) {
                z = false;
            } else {
                z = true;
            }
            int M2 = cm.M(48.0f) + this.R1;
            if (z) {
                i3 = cm.M(42.0f);
            } else {
                i3 = 0;
            }
            int M3 = cm.M(12.0f) + M2 + i3;
            if (dyaVar2.a.getMeasuredHeight() > 0) {
                M = dyaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = cm.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, cm.M(30.0f) + (((M3 << 1) + M) - (dyaVar2.getPaddingTop() - dyaVar2.getPaddingBottom()))))) / 2.0f;
            dyaVar.setTranslationY(f2);
            hzaVarArr[i4].n.setTranslationY(-f2);
            i4++;
        }
        lxa lxaVar = this.N;
        if (lxaVar != null) {
            lxaVar.setVisibleHeight(i);
        }
        mxa mxaVar = this.O;
        if (mxaVar != null) {
            mxaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        hza hzaVar;
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr != null && (hzaVar = hzaVarArr[0]) != null && (!this.b1 || !l0(hzaVar.y))) {
            boolean l0 = l0(hzaVarArr[0].y);
            int i = this.d1[l0 ? 1 : 0];
            if (i != R(l0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        mxa mxaVar = this.O;
        if (mxaVar == null || !mxaVar.h()) {
            pxa pxaVar = this.P;
            if (pxaVar != null && pxaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void t1(int i) {
        int x1 = x1(getClosestTab());
        pxa pxaVar = this.P;
        if (x1 != i) {
            if (pxaVar != null) {
                pxaVar.b.f(i, pxaVar.d.i(i));
                return;
            }
            return;
        }
        pxaVar.setReorderingAlbums(true);
        l0b y1 = y1(i);
        k0b k0bVar = y1.c;
        hza P = P(y1.a);
        if (P == null) {
            return;
        }
        txa txaVar = P.h;
        for (int i3 = 0; i3 < txaVar.getChildCount(); i3++) {
            View childAt = txaVar.getChildAt(i3);
            if (childAt instanceof p0b) {
                ((p0b) childAt).l(true, true);
            }
        }
        if (k0bVar != null) {
            if (!k0bVar.y) {
                k0bVar.y = true;
            }
            this.w1 = k0bVar.P();
        }
        K1(true);
    }

    public final boolean u0(int i) {
        if (i == 7) {
            return this.q1.e0();
        }
        if (!v0() && i != 0 && !l0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void u1() {
        int i = 0;
        while (true) {
            hza[] hzaVarArr = this.b0;
            if (i < hzaVarArr.length) {
                int childCount = hzaVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = hzaVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof r03) {
                        ImageReceiver photoImage = ((r03) childAt).getPhotoImage();
                        if (i == 0) {
                            photoImage.x0 = true;
                            photoImage.v0(false);
                        } else {
                            photoImage.x0 = false;
                            photoImage.w0();
                        }
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        hza[] hzaVarArr;
        try {
            this.t1.a(c0(j6c.X5));
            af0 af0Var = this.u0;
            if (af0Var != null) {
                af0Var.a(c0(j6c.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(c0(j6c.s8));
            }
            E1();
            invalidate();
            for (hza hzaVar : this.b0) {
                if (hzaVar != null && hzaVar.P) {
                    hzaVar.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public boolean v0() {
        if (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) {
            return false;
        }
        return true;
    }

    public final void v1(boolean z) {
        boolean z2;
        l0b y1 = y1(x1(getClosestTab()));
        k0b k0bVar = y1.c;
        if (k0bVar != null && k0bVar.s != null) {
            ArrayList P = k0bVar.P();
            ArrayList arrayList = this.w1;
            if (arrayList != null && !arrayList.equals(P)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (this.w1 == null || z2) {
                    k0bVar.s.C(P, true);
                }
            } else if (z2) {
                k0bVar.s.C(this.w1, false);
                k0bVar.f();
            }
        }
        this.w1 = null;
        pxa pxaVar = this.P;
        if (z) {
            pxaVar.setReorderingAlbums(false);
        } else {
            pxaVar.d(false, false);
        }
        hza P2 = P(y1.a);
        if (P2 != null) {
            txa txaVar = P2.h;
            for (int i = 0; i < txaVar.getChildCount(); i++) {
                View childAt = txaVar.getChildAt(i);
                if (childAt instanceof p0b) {
                    ((p0b) childAt).l(false, true);
                }
            }
        }
        if (k0bVar != null && k0bVar.y) {
            k0bVar.y = false;
        }
    }

    public final void w() {
        zg5 zg5Var;
        View[] viewPages;
        lxa lxaVar = this.N;
        if (lxaVar != null && (viewPages = lxaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof dt0) {
                    ((dt0) view).h.c();
                }
            }
        }
        hza[] hzaVarArr = this.b0;
        if (hzaVarArr != null) {
            for (hza hzaVar : hzaVarArr) {
                if (hzaVar != null && (zg5Var = hzaVar.O) != null) {
                    zg5Var.c();
                }
            }
        }
    }

    public boolean w0() {
        return false;
    }

    public final void w1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float measuredWidth;
        hza hzaVar;
        hza hzaVar2;
        int measuredWidth2;
        hza hzaVar3;
        hza hzaVar4;
        boolean z2;
        VelocityTracker velocityTracker = this.o1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.J0);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.o1.getXVelocity();
                f2 = this.o1.getYVelocity();
                if (!this.k1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    g1(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.k1) {
                hza[] hzaVarArr = this.b0;
                float x = hzaVarArr[0].getX();
                this.W0 = new AnimatorSet();
                if (Math.abs(x) < hzaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.Z0 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new vha(this, (byte) 9));
                boolean z3 = this.Z0;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.Y0;
                    AnimatorSet animatorSet = this.W0;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(hzaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(hzaVarArr[1], property, hzaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(hzaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(hzaVarArr[1], property, -hzaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = hzaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.Y0;
                    AnimatorSet animatorSet2 = this.W0;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(hzaVarArr[0], property, -hzaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(hzaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(hzaVarArr[0], property, hzaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(hzaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.W0.setInterpolator(i2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (cm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.W0.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.W0.addListener(new jya(this, (byte) 1));
                this.W0.start();
                this.X0 = true;
                this.k1 = false;
                X0();
            } else {
                this.l1 = false;
                setHeaderEnabled(true);
                this.z0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.o1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.o1 = null;
            }
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        hza[] hzaVarArr;
        bn9 bn9Var;
        lxa lxaVar;
        rya ryaVar;
        mxa mxaVar;
        View[] viewPages;
        for (hza hzaVar : this.b0) {
            if (hzaVar != null && hzaVar.getVisibility() == 0) {
                if (hzaVar.S != null) {
                    RectF rectF2 = this.X1;
                    if (s3d.c(hzaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        hzaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (hzaVar.y == 14 && (mxaVar = this.O) != null && mxaVar.getParent() == hzaVar) {
                    for (View view : mxaVar.h.getViewPages()) {
                        if ((view instanceof aa9) && view.getVisibility() == 0) {
                            za zaVar = ((aa9) view).f;
                            um0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    if (hzaVar.y == 12 && (ryaVar = this.M) != null && ryaVar.getParent() == hzaVar) {
                        bn9Var = ryaVar.a.D0;
                    } else if (hzaVar.y == 13 && (lxaVar = this.N) != null && lxaVar.getParent() == hzaVar) {
                        bn9Var = lxaVar.getCurrentListView();
                    } else {
                        bn9Var = hzaVar.h;
                    }
                    if (bn9Var != null && bn9Var.getVisibility() == 0) {
                        um0.a(bn9Var, canvas, rectF, bn9Var, viewGroup);
                    }
                }
            }
        }
    }

    public boolean x0() {
        return false;
    }

    public final int x1(int i) {
        l0b z1 = z1(i);
        if (z1 == null) {
            return -1;
        }
        return z1.b;
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m0b.y():void");
    }

    public final l0b y1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.a2;
        l0b l0bVar = (l0b) hashMap.get(valueOf);
        if (l0bVar == null) {
            l0b l0bVar2 = new l0b(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), l0bVar2);
            this.b2.put(Integer.valueOf(l0bVar2.a), Integer.valueOf(i));
            return l0bVar2;
        }
        return l0bVar;
    }

    public final void z() {
        hya hyaVar = this.z0;
        if (!hyaVar.e(hyaVar.getCurrentTabId())) {
            int firstTabId = hyaVar.getFirstTabId();
            hyaVar.setInitialTabId(firstTabId);
            this.b0[0].y = firstTabId;
            C1(false);
        }
    }

    public final boolean z0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !y0(getClosestTab())) || !this.p1)) {
            mxa mxaVar = this.O;
            if (mxaVar == null || !mxaVar.h()) {
                pxa pxaVar = this.P;
                if ((pxaVar == null || !pxaVar.f) && !r0() && !this.X0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final l0b z1(int i) {
        Integer num = (Integer) this.b2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (l0b) this.a2.get(num);
    }

    public void P0() {
    }

    public void V0() {
    }

    @Override
    public final void r() {
    }

    public void O0(SparseArray sparseArray) {
    }

    public void W0(boolean z) {
    }

    public int h1(int i) {
        return i;
    }

    @Override
    public final void o(yk3 yk3Var) {
    }

    @Override
    public final void u(yk3 yk3Var) {
    }

    @Override
    public final void v(yk3 yk3Var) {
    }
}
