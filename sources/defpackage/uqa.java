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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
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
public abstract class uqa extends FrameLayout implements tie, uv7, ti3, ef9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final hj3 j2 = new hj3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = nm.M(7.0f);
    public static final int m2 = nm.M(7.0f) + nm.M(14.0f);
    public final bt1 A0;
    public final pta A1;
    public final om1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final ona D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final cn3 G0;
    public long G1;
    public final npa H;
    public final FrameLayout H0;
    public boolean H1;
    public final lpa I;
    public final ra1 I0;
    public int I1;
    public final ipa J;
    public final int J0;
    public final f98 J1;
    public final gqa K;
    public final Paint K0;
    public wdb K1;
    public final hqa L;
    public boolean L0;
    public float L1;
    public final gpa M;
    public boolean M0;
    public boolean M1;
    public final koa N;
    public id9 N0;
    public SpannableStringBuilder N1;
    public final loa O;
    public final int[] O0;
    public int O1;
    public final noa P;
    public int P0;
    public kn0 P1;
    public final jpa Q;
    public int Q0;
    public nn0 Q1;
    public final m16 R;
    public boolean R0;
    public boolean R1;
    public final hpa S;
    public final SparseArray[] S0;
    public int S1;
    public final hpa T;
    public int T0;
    public int T1;
    public final tpa U;
    public boolean U0;
    public int U1;
    public final tpa V;
    public long V0;
    public int V1;
    public final tpa W;
    public vub W0;
    public c65 W1;
    public rzc X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final qpa a0;
    public boolean a1;
    public int a2;
    public final kp4 b;
    public final spa[] b0;
    public boolean b1;
    public final HashMap b2;
    public final boolean c;
    public final r7 c0;
    public final long c1;
    public final HashMap c2;
    public final long d;
    public final r7 d0;
    public boolean d1;
    public int d2;
    public final a e;
    public final r7 e0;
    public boolean e1;
    public int e2;
    public final mta f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final uoa g1;
    public int g2;
    public final tta h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final kqa[] i1;
    public final sa9 j0;
    public final nqa j1;
    public final r7 k0;
    public final e k1;
    public final r7 l0;
    public int l1;
    public final r7 m0;
    public boolean m1;
    public final pqa n;
    public final r7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final jqa r;
    public final NumberTextView r0;
    public boolean r1;
    public final iqa s;
    public final LinearLayout s0;
    public final mpa s1;
    public final ImageView t0;
    public ym5 t1;
    public final ff0 u0;
    public final wie u1;
    public final ArrayList v0;
    public final z65 v1;
    public final iqa w;
    public final ArrayList w0;
    public final fha w1;
    public final iqa x;
    public final ArrayList x0;
    public boolean x1;
    public final eqa y;
    public final ArrayList y0;
    public ArrayList y1;
    public final zoa z0;
    public wz8 z1;

    public uqa(android.content.Context r36, long r37, defpackage.nqa r39, int r40, java.util.ArrayList r41, defpackage.vub r42, defpackage.rzc r43, int r44, int r45, org.telegram.ui.ActionBar.e r46, defpackage.mpa r47, int r48, defpackage.wie r49, defpackage.kn0 r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uqa.<init>(android.content.Context, long, nqa, int, java.util.ArrayList, vub, rzc, int, int, org.telegram.ui.ActionBar.e, mpa, int, wie, kn0):void");
    }

    public static boolean A0(int i) {
        if ((i & (-65536)) == 65536) {
            return true;
        }
        return false;
    }

    public static nj G(int i, long j, wie wieVar, Context context) {
        nj njVar = new nj(context, wieVar);
        ImageView imageView = (ImageView) njVar.d;
        TextView textView = (TextView) njVar.c;
        if (i == 0) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747765, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747767, null));
            return njVar;
        } else if (i == 1) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747726, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747727, null));
            return njVar;
        } else if (i == 2) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747721, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747722, null));
            return njVar;
        } else if (i == 3) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747723, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747724, null));
            return njVar;
        } else if (i == 4) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747728, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747729, null));
            return njVar;
        } else if (i == 5) {
            if (fj3.B(j)) {
                textView.setText(ki6.M0(2131747725, null));
                return njVar;
            }
            textView.setText(ki6.M0(2131747777, null));
            return njVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(ki6.M0(2131747775, null));
            return njVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return njVar;
        }
    }

    public static void L1(ooa ooaVar, int i) {
        int i3;
        int i4;
        if (s0(ooaVar) && i > 0) {
            poa poaVar = ooaVar.s;
            r22 r22Var = ooaVar.N;
            int i5 = poaVar.J;
            r22Var.b(i, f0(i5), i5, f0(i5));
            i3 = r22Var.d;
            i4 = r22Var.e;
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (ooaVar.h.getPaddingLeft() == i3 && ooaVar.h.getPaddingRight() == i4) {
            return;
        }
        roa roaVar = ooaVar.h;
        roaVar.setPadding(i3, roaVar.getPaddingTop(), i4, ooaVar.h.getPaddingBottom());
    }

    public static int S(View view) {
        if (view instanceof xqa) {
            return ((xqa) view).getMessageId();
        }
        if (view instanceof hna) {
            return ((hna) view).getMessage().j1();
        }
        if (view instanceof dna) {
            return ((dna) view).getMessage().j1();
        }
        return 0;
    }

    public static xkc a0(int i, boolean z) {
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
                                    return xkc.profileTabGifts;
                                }
                                return xkc.profileTabPosts;
                            }
                            return xkc.profileTabGifs;
                        }
                        return xkc.profileTabMusic;
                    }
                    return xkc.profileTabLinks;
                }
                return xkc.profileTabVoice;
            }
            return xkc.profileTabFiles;
        }
        return xkc.profileTabMedia;
    }

    public static deb b(uqa uqaVar) {
        return uqaVar.getStoriesController();
    }

    public static int b0(xkc xkcVar) {
        if (xkcVar == xkc.profileTabPosts) {
            return 8;
        }
        if (xkcVar == xkc.profileTabMedia) {
            return 0;
        }
        if (xkcVar == xkc.profileTabGifts) {
            return 14;
        }
        if (xkcVar == xkc.profileTabMusic) {
            return 4;
        }
        if (xkcVar == xkc.profileTabVoice) {
            return 2;
        }
        if (xkcVar == xkc.profileTabLinks) {
            return 3;
        }
        if (xkcVar == xkc.profileTabFiles) {
            return 1;
        }
        if (xkcVar == xkc.profileTabGifs) {
            return 5;
        }
        return -1;
    }

    public static int f0(int i) {
        float f;
        if (i >= 9) {
            f = 1.0f;
        } else {
            f = 2.0f;
        }
        return nm.M(f);
    }

    public long getPlaylistTopicId() {
        if (pe2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private sqa getReorderingAlbumAdapter() {
        return A1(z1(getClosestTab())).c;
    }

    public deb getStoriesController() {
        return gj7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int l1(kf9 kf9Var) {
        int i = 0;
        if (kf9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = kf9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof xqa) {
            kf9Var.getLayoutManager().getClass();
            i = ((wf9) childAt.getLayoutParams()).b.bottom;
        }
        return measuredHeight + i;
    }

    public static boolean n0(int i) {
        if (i != 8 && i != 9 && !A0(i)) {
            return false;
        }
        return true;
    }

    public static void r1(int i, View view) {
        if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.topMargin != i) {
                marginLayoutParams.topMargin = i;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static boolean s0(spa spaVar) {
        roa roaVar;
        if (spaVar != null && (roaVar = spaVar.h) != null && (roaVar.getAdapter() instanceof pqa)) {
            return true;
        }
        return false;
    }

    public void setHeaderEnabled(boolean z) {
        mta mtaVar = this.f;
        if (mtaVar != null) {
            mtaVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(rpa rpaVar) {
        if (this.R1 && rpaVar != null) {
            rpaVar.m3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rpaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i3 = -this.T1;
                if (i != i3 || marginLayoutParams.bottomMargin != (-this.U1)) {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.bottomMargin = -this.U1;
                    rpaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        pta ptaVar = this.A1;
        if (ptaVar != null) {
            ptaVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new zna(this, z, (byte) 1)).start();
    }

    public void setSearchItemVisibility(int i) {
        r7 r7Var = this.e0;
        if (r7Var == null) {
            return;
        }
        if (this.f != null) {
            B(true, true);
        } else {
            r7Var.setVisibility(i);
        }
    }

    public static void t1(spa spaVar, kqa[] kqaVarArr, boolean z) {
        mda mdaVar;
        if (z) {
            if (fna.r1 > 0 && spaVar.H == null && !spaVar.J && spaVar.h.getFastScroll() != null && spaVar.h.getFastScroll().e0 && spaVar.h.getFastScroll().getVisibility() == 0 && kqaVarArr[0].c() >= 50) {
                int i = fna.r1;
                int i3 = i - 1;
                if (i != i3) {
                    fna.r1 = i3;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", fna.r1).apply();
                }
                spaVar.J = true;
                Context context = spaVar.getContext();
                am8 am8Var = new am8(context, (byte) 12);
                TextView textView = new TextView(context);
                rh4.u(14.0f, 2131744964, 1, textView, null);
                textView.setMaxLines(3);
                int i4 = aje.ag;
                cke.X(textView, i4, null);
                int M = nm.M(6.0f);
                int i5 = aje.bg;
                ShapeDrawable Z = aje.Z(M, aje.v0(null, i5, false));
                yje M2 = cke.M(i5);
                am8Var.setBackground(Z);
                cke.j(am8Var, Z, M2, null, null);
                am8Var.addView(textView, nqh.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(ro2.p(aje.v0(null, i4, false), 76));
                paint2.setColor(aje.v0(null, i4, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, nm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                am8Var.addView((View) view, nqh.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                spaVar.H = am8Var;
                spaVar.addView(am8Var, nqh.c(-2.0f, -2));
                spaVar.H.setAlpha(0.0f);
                spaVar.H.setScaleX(0.8f);
                spaVar.H.setScaleY(0.8f);
                spaVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                spaVar.invalidate();
                mda mdaVar2 = new mda(spaVar, am8Var, (byte) 10);
                spaVar.I = mdaVar2;
                nm.i3(mdaVar2, 4000L);
            }
        } else if (spaVar.H != null && (mdaVar = spaVar.I) != null) {
            nm.r(mdaVar);
            spaVar.I.run();
            spaVar.I = null;
            spaVar.H = null;
        }
    }

    public final void A(defpackage.spa r34, defpackage.kf9 r35, defpackage.tb6 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uqa.A(spa, kf9, tb6):void");
    }

    public final tqa A1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        tqa tqaVar = (tqa) hashMap.get(valueOf);
        if (tqaVar == null) {
            tqa tqaVar2 = new tqa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), tqaVar2);
            this.c2.put(Integer.valueOf(tqaVar2.a), Integer.valueOf(i));
            return tqaVar2;
        }
        return tqaVar;
    }

    public final void B(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z5 = false;
            if (this.f2 && !v0()) {
                z3 = true;
            } else {
                z3 = false;
            }
            r7 r7Var = this.e0;
            if (r7Var != null) {
                if (z3 && q() && (w0(closestTab) || (closestTab == 11 && l0()))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ((tta) r7Var).Y(z4, z);
            }
            tta ttaVar = this.h;
            if (ttaVar != null) {
                if (z3 && q() && !o0() && i0(closestTab)) {
                    z5 = true;
                }
                ttaVar.Y(z5, z2);
            }
        }
    }

    public final boolean B0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !A0(getClosestTab())) || !this.r1)) {
            loa loaVar = this.O;
            if (loaVar == null || !loaVar.h()) {
                noa noaVar = this.P;
                if ((noaVar == null || !noaVar.f) && !t0() && !this.Z0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final tqa B1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (tqa) this.b2.get(num);
    }

    public final void C() {
        char c;
        char c2;
        float abs;
        View childAt;
        int U;
        float f;
        float measuredWidth;
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[0];
        if (spaVar != null && spaVarArr[1] != null) {
            float f2 = 0.0f;
            noa noaVar = this.P;
            if (noaVar != null) {
                if (n0(spaVar.y) && spaVarArr[0].y != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (spaVarArr[1].getVisibility() == 0) {
                    if (n0(spaVarArr[1].y) && spaVarArr[1].y != 9) {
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
                        measuredWidth = spaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    noaVar.setTranslationX(measuredWidth);
                } else {
                    noaVar.setTranslationX(spaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(noaVar.getTranslationX()) / noaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < spaVarArr.length; i++) {
                    if (spaVarArr[i].getVisibility() == 0) {
                        roa roaVar = spaVarArr[i].h;
                        if (roaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = roaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            U = -1;
                        } else {
                            U = RecyclerView.U(childAt);
                        }
                        if (spaVarArr[i].e()) {
                            f = Math.max(-nm.M(48.0f), spaVarArr[i].d() - roaVar.getPaddingTop());
                        } else if (U == 0) {
                            f = childAt.getY() - roaVar.getPaddingTop();
                        } else if (roaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -nm.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (spaVarArr[i].getTranslationX() / spaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / nm.O(48.0f)));
                float V1 = nm.V1(0.9f, 1.0f, l);
                noaVar.setAlpha(l);
                noaVar.setScaleX(V1);
                noaVar.setScaleY(V1);
                noaVar.setTranslationY(this.B1 + f3);
                f2 = abs;
            }
            cn3 cn3Var = this.G0;
            if (cn3Var != null) {
                cn3Var.setTranslationY(this.B1);
            }
            if (this.L1 != f2) {
                this.L1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(int i, int i3, int i4, boolean z) {
        w();
        kqa[] kqaVarArr = this.i1;
        kqaVarArr[i].a.clear();
        kqaVarArr[i].b[0].clear();
        kqaVarArr[i].b[1].clear();
        kqa kqaVar = kqaVarArr[i];
        kqaVar.j[0] = i3;
        kqaVar.i[0] = false;
        kqaVar.l = false;
        kqaVar.m = i4;
        kqaVar.n = (kqaVar.c() - i4) - 1;
        kqa kqaVar2 = kqaVarArr[i];
        if (kqaVar2.n < 0) {
            kqaVar2.n = 0;
        }
        kqaVar2.k = i3;
        kqaVar2.o = true;
        kqaVar2.g = false;
        kqaVar2.p++;
        spa R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            w();
            int i5 = 0;
            while (true) {
                spa[] spaVarArr = this.b0;
                if (i5 < spaVarArr.length) {
                    spa spaVar = spaVarArr[i5];
                    if (spaVar.y == i) {
                        spaVar.s.g1(Math.min(kqaVarArr[i].c() - 1, kqaVarArr[i].m), 0);
                    }
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final sqa C1(int i) {
        tqa B1;
        if (i == 8) {
            return this.S;
        }
        if (i == 9) {
            return this.T;
        }
        if (A0(i) && (B1 = B1(i)) != null) {
            return B1.c;
        }
        return null;
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uqa.D():boolean");
    }

    public final void D0(String str) {
        getStoriesController().q(this.c1, str, new hoa(this, (byte) 0));
    }

    public final int D1(of9 of9Var) {
        if (of9Var == this.S) {
            return 8;
        }
        if (of9Var == this.T) {
            return 9;
        }
        for (tqa tqaVar : this.b2.values()) {
            if (tqaVar.c == of9Var) {
                return tqaVar.a;
            }
        }
        return -1;
    }

    public final boolean E(boolean z) {
        SparseArray[] sparseArrayArr;
        if (!this.r1) {
            return false;
        }
        int i = 1;
        while (true) {
            sparseArrayArr = this.S0;
            if (i < 0) {
                break;
            }
            sparseArrayArr[i].clear();
            i--;
        }
        this.T0 = 0;
        Q0(sparseArrayArr[0]);
        koa koaVar = this.N;
        if (koaVar != null) {
            koaVar.h();
            koaVar.j();
        }
        s1(false);
        P1(z);
        gqa gqaVar = this.K;
        if (gqaVar != null) {
            gqaVar.x.clear();
        }
        return true;
    }

    public final void E0(TL_stories.StoryItem storyItem, xdb xdbVar) {
        getStoriesController().b(xdbVar.a, this.c1, storyItem);
        nm.i3(new mda(this, xdbVar, (byte) 12), 100L);
    }

    public final void E1(boolean z) {
        spa[] spaVarArr;
        spa[] spaVarArr2;
        r7 r7Var;
        cg9 cg9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        cg9 cg9Var2;
        int i;
        int i3;
        int i4;
        boolean z5;
        boolean z6;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z7;
        cg9 cg9Var3;
        int i9;
        int i10;
        boolean z8;
        int i11;
        boolean z9;
        int i12;
        boolean z10;
        boolean z11;
        int i13;
        cg9 cg9Var4;
        w();
        loa loaVar = this.O;
        if (loaVar != null) {
            loaVar.j();
        }
        int i14 = 0;
        while (true) {
            spaVarArr = this.b0;
            if (i14 >= spaVarArr.length) {
                break;
            }
            spaVarArr[i14].h.I0();
            i14++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) spaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = nm.M(P0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        of9 adapter = spaVarArr[z ? 1 : 0].h.getAdapter();
        of9 of9Var = this.S;
        m16 m16Var = this.R;
        if (adapter == of9Var) {
            m16Var.h(null);
        }
        boolean z12 = this.M0;
        mta mtaVar = this.f;
        mpa mpaVar = this.s1;
        a aVar = this.e;
        String str = "";
        eqa eqaVar = this.y;
        r7 r7Var2 = this.e0;
        int i15 = 100;
        if (z12 && this.L0) {
            spa spaVar = spaVarArr[z ? 1 : 0];
            if (spaVar.f == null) {
                spaVar.f = new cg9();
            }
            spa spaVar2 = spaVarArr[z ? 1 : 0];
            cg9 cg9Var5 = spaVar2.f;
            hqa hqaVar = this.L;
            qpa qpaVar = this.a0;
            tpa tpaVar = this.V;
            tpa tpaVar2 = this.W;
            tpa tpaVar3 = this.U;
            if (z) {
                int i16 = spaVar2.y;
                if (i16 != 0) {
                    cg9Var4 = cg9Var5;
                    if (i16 != 2 && i16 != 5 && i16 != 6 && (i16 != 7 || mpaVar.f0())) {
                        if (r7Var2 != null) {
                            str = r7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i17 = spaVarArr[z ? 1 : 0].y;
                        if (i17 == 1) {
                            if (tpaVar3 != null) {
                                tpaVar3.G(str2, false);
                                if (adapter != tpaVar3) {
                                    k1(adapter);
                                    spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar3);
                                }
                            }
                        } else if (i17 == 3) {
                            if (tpaVar2 != null) {
                                tpaVar2.G(str2, false);
                                if (adapter != tpaVar2) {
                                    k1(adapter);
                                    spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar2);
                                }
                            }
                        } else if (i17 == 4) {
                            if (tpaVar != null) {
                                tpaVar.G(str2, false);
                                if (adapter != tpaVar) {
                                    k1(adapter);
                                    spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar);
                                }
                            }
                        } else if (i17 == 7) {
                            if (qpaVar != null) {
                                qpaVar.F(str2, false);
                                if (adapter != qpaVar) {
                                    k1(adapter);
                                    spaVarArr[z ? 1 : 0].h.setAdapter(qpaVar);
                                }
                            }
                        } else if (i17 == 11) {
                            if (hqaVar != null) {
                                hqaVar.E(this.N0, str2);
                                if (adapter != hqaVar) {
                                    k1(adapter);
                                    spaVarArr[z ? 1 : 0].h.setAdapter(hqaVar);
                                }
                            }
                        } else if (i17 == 15 && eqaVar != null && adapter != eqaVar) {
                            k1(adapter);
                            roa roaVar = spaVarArr[z ? 1 : 0].h;
                            eqaVar.r = roaVar;
                            roaVar.setAdapter(eqaVar);
                        }
                    }
                }
                this.M0 = false;
                bt1 bt1Var = this.A0;
                if (bt1Var != null) {
                    bt1Var.g(false);
                }
                this.L0 = false;
                E1(true);
                return;
            }
            cg9Var4 = cg9Var5;
            if (spaVar2.h != null) {
                int i18 = spaVar2.y;
                if (i18 == 1) {
                    if (adapter != tpaVar3) {
                        k1(adapter);
                        spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar3);
                    }
                    tpaVar3.f();
                } else if (i18 == 3) {
                    if (adapter != tpaVar2) {
                        k1(adapter);
                        spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar2);
                    }
                    tpaVar2.f();
                } else if (i18 == 4) {
                    if (adapter != tpaVar) {
                        k1(adapter);
                        spaVarArr[z ? 1 : 0].h.setAdapter(tpaVar);
                    }
                    tpaVar.f();
                } else if (i18 == 7) {
                    if (adapter != qpaVar) {
                        k1(adapter);
                        spaVarArr[z ? 1 : 0].h.setAdapter(qpaVar);
                    }
                    qpaVar.f();
                } else if (i18 == 11) {
                    if (adapter != hqaVar) {
                        k1(adapter);
                        spaVarArr[z ? 1 : 0].h.setAdapter(hqaVar);
                    }
                    hqaVar.f();
                }
            }
            spaVarArr2 = spaVarArr;
            r7Var = r7Var2;
            cg9Var3 = cg9Var4;
            i = 4;
            z4 = false;
            z7 = false;
            i6 = 8;
        } else {
            spa spaVar3 = spaVarArr[z ? 1 : 0];
            if (spaVar3.e == null) {
                spaVar3.e = new cg9();
            }
            spa spaVar4 = spaVarArr[z ? 1 : 0];
            cg9 cg9Var6 = spaVar4.e;
            spaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i19 = spaVarArr[z ? 1 : 0].y;
            if (i19 == 8 || A0(i19)) {
                layoutParams.topMargin = nm.M(P0());
            }
            roa roaVar2 = spaVarArr[z ? 1 : 0].h;
            int paddingLeft = roaVar2.getPaddingLeft();
            spa spaVar5 = spaVarArr[z ? 1 : 0];
            spaVarArr2 = spaVarArr;
            roa roaVar3 = spaVar5.h;
            int V = V(spaVar5.y);
            roaVar3.k3 = V;
            int paddingRight = spaVarArr2[z ? 1 : 0].h.getPaddingRight();
            roa roaVar4 = spaVarArr2[z ? 1 : 0].h;
            int U = U(z0());
            roaVar4.l3 = U;
            roaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i20 = spaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            of9 of9Var2 = this.s;
            lpa lpaVar = this.I;
            gqa gqaVar = this.K;
            View view = this.N;
            gpa gpaVar = this.M;
            r7Var = r7Var2;
            kqa[] kqaVarArr = this.i1;
            if (i20 == 0) {
                of9 of9Var3 = this.n;
                if (adapter != of9Var3) {
                    k1(adapter);
                    spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var3);
                }
                int i21 = -nm.M(1.0f);
                layoutParams.rightMargin = i21;
                layoutParams.leftMargin = i21;
                kqa kqaVar = kqaVarArr[0];
                if (kqaVar.h && !kqaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i15 = iArr[0];
                spaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                cg9Var = kqaVarArr[0].t;
                z4 = z10;
                z2 = false;
            } else {
                if (i20 == 1) {
                    kqa kqaVar2 = kqaVarArr[1];
                    if (kqaVar2.h && !kqaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != of9Var2) {
                        k1(adapter);
                        spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var2);
                    }
                } else if (i20 == 2) {
                    kqa kqaVar3 = kqaVarArr[2];
                    if (kqaVar3.h && !kqaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    of9 of9Var4 = this.w;
                    if (adapter != of9Var4) {
                        k1(adapter);
                        spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var4);
                    }
                } else {
                    if (i20 == 3) {
                        of9 of9Var5 = this.r;
                        if (adapter != of9Var5) {
                            k1(adapter);
                            spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var5);
                        }
                    } else if (i20 == 4) {
                        kqa kqaVar4 = kqaVarArr[4];
                        if (kqaVar4.h && !kqaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        of9 of9Var6 = this.x;
                        if (adapter != of9Var6) {
                            k1(adapter);
                            spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var6);
                        }
                    } else {
                        if (i20 == 5) {
                            of9 of9Var7 = this.H;
                            if (adapter != of9Var7) {
                                k1(adapter);
                                spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var7);
                            }
                        } else if (i20 == 15) {
                            if (adapter != eqaVar) {
                                k1(adapter);
                                roa roaVar5 = spaVarArr2[z ? 1 : 0].h;
                                eqaVar.r = roaVar5;
                                roaVar5.setAdapter(eqaVar);
                            }
                        } else if (i20 == 6) {
                            if (adapter != lpaVar) {
                                k1(adapter);
                                spaVarArr2[z ? 1 : 0].h.setAdapter(lpaVar);
                            }
                        } else if (i20 == 7) {
                            of9 of9Var8 = this.Q;
                            if (adapter != of9Var8) {
                                k1(adapter);
                                spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var8);
                            }
                        } else if (n0(i20)) {
                            of9 C1 = C1(spaVarArr2[z ? 1 : 0].y);
                            if (adapter != C1) {
                                k1(adapter);
                                spaVarArr2[z ? 1 : 0].h.setAdapter(C1);
                                spaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            spa spaVar6 = spaVarArr2[z ? 1 : 0];
                            if (spaVar6.y != 9) {
                                m16Var.h(spaVar6.h);
                            }
                            i15 = iArr[1];
                        } else {
                            int i22 = spaVarArr2[z ? 1 : 0].y;
                            if (i22 == 10) {
                                of9 of9Var9 = this.J;
                                if (adapter != of9Var9) {
                                    k1(adapter);
                                    spaVarArr2[z ? 1 : 0].h.setAdapter(of9Var9);
                                }
                            } else if (i22 == 11) {
                                if (adapter != gqaVar) {
                                    k1(adapter);
                                    spaVarArr2[z ? 1 : 0].h.setAdapter(gqaVar);
                                    m16 m16Var2 = gqaVar.w;
                                    roa roaVar6 = spaVarArr2[z ? 1 : 0].h;
                                    gqaVar.s = roaVar6;
                                    m16Var2.h(roaVar6);
                                }
                                cg9Var = gqaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i22 == 12) {
                                if (adapter != null) {
                                    k1(adapter);
                                    spaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (gpaVar.getParent() != spaVarArr2[z ? 1 : 0]) {
                                    nm.F2(gpaVar);
                                    spaVarArr2[z ? 1 : 0].addView(gpaVar, nqh.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    r1(nm.M(56.0f) + this.S1, gpaVar);
                                }
                            } else if (i22 == 13) {
                                if (adapter != null) {
                                    k1(adapter);
                                    spaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != spaVarArr2[z ? 1 : 0]) {
                                    nm.F2(view);
                                    spaVarArr2[z ? 1 : 0].addView(view);
                                    r1(this.S1, view);
                                }
                            } else if (i22 == 14) {
                                if (adapter != null) {
                                    k1(adapter);
                                    spaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (loaVar != null && loaVar.getParent() != spaVarArr2[z ? 1 : 0]) {
                                    nm.F2(loaVar);
                                    spaVarArr2[z ? 1 : 0].addView(loaVar);
                                    spaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        cg9Var = cg9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    cg9Var = cg9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                cg9Var = cg9Var6;
                z2 = true;
            }
            O1(spaVarArr2[z ? 1 : 0]);
            if (z2) {
                spaVarArr2[z ? 1 : 0].h.setSections(false);
                cg9Var2 = cg9Var;
            } else {
                roa roaVar7 = spaVarArr2[z ? 1 : 0].h;
                roaVar7.getClass();
                cg9Var2 = cg9Var;
                cke.l(roaVar7, 20, aje.c6, roaVar7.r2);
                roaVar7.X2 = false;
                roaVar7.L2 = null;
                roaVar7.M2 = null;
                roaVar7.P2 = 0.0f;
                roaVar7.Q2 = null;
                roaVar7.R2 = null;
                roaVar7.N2 = null;
                we9 we9Var = roaVar7.K2;
                if (we9Var != null) {
                    roaVar7.v0(we9Var);
                    roaVar7.K2 = null;
                }
                vl0 vl0Var = roaVar7.V2;
                if (vl0Var != null) {
                    roaVar7.v0(vl0Var);
                    roaVar7.V2 = null;
                }
            }
            N1(spaVarArr2[z ? 1 : 0]);
            spa spaVar7 = spaVarArr2[z ? 1 : 0];
            int i23 = spaVar7.y;
            roa roaVar8 = spaVar7.h;
            if (i23 == 11) {
                roaVar8.setItemAnimator(spaVar7.d);
            } else {
                roaVar8.setItemAnimator(null);
                if (gqaVar != null && spaVarArr2[z ? 1 : 0].h == gqaVar.s) {
                    m16 m16Var3 = gqaVar.w;
                    gqaVar.s = null;
                    m16Var3.h(null);
                }
            }
            if (gpaVar != null && spaVarArr2[z ? 1 : 0].y != 12 && gpaVar.getParent() == spaVarArr2[z ? 1 : 0]) {
                gpaVar.a.onRemoveFromParent();
                spaVarArr2[z ? 1 : 0].removeView(gpaVar);
            }
            if (view != null && spaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                spa spaVar8 = spaVarArr2[z ? 1 : 0];
                if (parent == spaVar8) {
                    spaVar8.removeView(view);
                }
            }
            if (loaVar != null && spaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = loaVar.getParent();
                spa spaVar9 = spaVarArr2[z ? 1 : 0];
                if (parent2 == spaVar9) {
                    spaVar9.removeView(loaVar);
                }
            }
            int i24 = spaVarArr2[z ? 1 : 0].y;
            if (i24 != 0 && i24 != 11 && !n0(i24) && (i9 = spaVarArr2[z ? 1 : 0].y) != 2 && i9 != 5 && i9 != 6 && ((i9 != 7 || mpaVar.f0()) && (i10 = spaVarArr2[z ? 1 : 0].y) != 10 && i10 != 13 && i10 != 14)) {
                if (z) {
                    if (r7Var != null && r7Var.getVisibility() == 4) {
                        if (mtaVar != null) {
                            z9 = mtaVar.Q;
                        } else {
                            z9 = aVar.r0;
                        }
                        if (!z9) {
                            if (q()) {
                                this.o0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                if (z0()) {
                                    i12 = 8;
                                } else {
                                    i12 = 4;
                                }
                                setSearchItemVisibility(i12);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.f0 = X(f);
                            Q1(1.0f - f);
                            i = 4;
                            z8 = false;
                            M1(z8);
                        }
                    }
                    z8 = false;
                    this.o0 = (byte) 0;
                    this.f0 = 1.0f;
                    i = 4;
                    M1(z8);
                } else {
                    z8 = false;
                    if (r7Var != null) {
                        i = 4;
                        if (r7Var.getVisibility() == 4) {
                            if (q()) {
                                this.o0 = (byte) 0;
                                this.f0 = 1.0f;
                                setSearchItemVisibility(0);
                            } else {
                                if (z0()) {
                                    i11 = 8;
                                } else {
                                    i11 = 4;
                                }
                                setSearchItemVisibility(i11);
                                this.f0 = 0.0f;
                            }
                        }
                        M1(z8);
                    }
                    i = 4;
                    M1(z8);
                }
            } else {
                i = 4;
                if (z) {
                    this.o0 = (byte) 2;
                } else {
                    this.o0 = (byte) 0;
                    if (r7Var != null) {
                        if (!z0() && !this.M0) {
                            i3 = 4;
                        } else {
                            i3 = 8;
                        }
                        setSearchItemVisibility(i3);
                    }
                }
            }
            int i25 = spaVarArr2[z ? 1 : 0].y;
            if (i25 == 6) {
                if (!lpaVar.e && !lpaVar.h && lpaVar.d.isEmpty()) {
                    lpaVar.E(0L);
                }
            } else if (i25 != 7) {
                if (n0(i25)) {
                    sqa C12 = C1(spaVarArr2[z ? 1 : 0].y);
                    if (C12 != null) {
                        wdb wdbVar = C12.s;
                        C12.Q();
                        o42 o42Var = spaVarArr2[z ? 1 : 0].r;
                        if (wdbVar != null && (wdbVar.k() || (g0() && wdbVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        o42Var.e(z5, z);
                        if (wdbVar != null && wdbVar.g() > 0 && !x0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i26 = spaVarArr2[z ? 1 : 0].y;
                    if (i26 != 10 && i26 != 11 && i26 != 12 && i26 != 13 && i26 != 14) {
                        if (i26 == 15) {
                            i26 = 8;
                        }
                        kqa kqaVar5 = kqaVarArr[i26];
                        if (!kqaVar5.g && !kqaVar5.i[0] && kqaVar5.a.isEmpty()) {
                            kqaVarArr[i26].g = true;
                            of9Var2.f();
                            if (i26 == 0) {
                                byte b = kqaVarArr[0].q;
                                if (b == 1) {
                                    i4 = 6;
                                } else if (b == 2) {
                                    i4 = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i4, this.d, 1, eVar.getClassGuid(), kqaVarArr[i4].p, null, null);
                            }
                            i4 = i26;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i4, this.d, 1, eVar2.getClassGuid(), kqaVarArr[i4].p, null, null);
                        }
                    }
                }
            }
            int i27 = spaVarArr2[z ? 1 : 0].y;
            if (i27 != 8 && !A0(i27)) {
                spa spaVar10 = spaVarArr2[z ? 1 : 0];
                if (spaVar10.y == 9) {
                    if (y0()) {
                        spaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        spaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        spaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        spaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        spaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        spaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    spaVarArr2[z ? 1 : 0].r.d.setText(ki6.M0(2131747815, null));
                    kd6 kd6Var = spaVarArr2[z ? 1 : 0].r.e;
                    if (z0()) {
                        str = ki6.M0(2131747816, null);
                    }
                    kd6Var.setText(str);
                    spaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new nna(this, (byte) 2));
                    i6 = 8;
                } else {
                    spaVar10.r.b.setVisibility(0);
                    spaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    spaVarArr2[z ? 1 : 0].r.d.setText(ki6.M0(2131747736, null));
                    spaVarArr2[z ? 1 : 0].r.e.setText(ki6.M0(2131745369, null));
                    i6 = 8;
                    spaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            } else {
                spa spaVar11 = spaVarArr2[z ? 1 : 0];
                o42 o42Var2 = spaVar11.r;
                boolean A0 = A0(spaVar11.y);
                int z1 = z1(spaVarArr2[z ? 1 : 0].y);
                cg0 cg0Var = o42Var2.b;
                v61 v61Var = o42Var2.f;
                if (!A0 && !y0() && !p0()) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                cg0Var.setVisibility(i5);
                if (A0) {
                    v61Var.setVisibility(0);
                    v61Var.h(ki6.M0(2131744258, null), false);
                    i6 = 8;
                } else if (y0()) {
                    i6 = 8;
                    v61Var.setVisibility(8);
                } else {
                    i6 = 8;
                    o42Var2.setStickerType(11);
                    if (!x0()) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    v61Var.setVisibility(i7);
                    v61Var.h(g(), false);
                }
                vxa vxaVar = o42Var2.d;
                if (A0) {
                    vxaVar.setText(ki6.M0(2131744236, null));
                    o42Var2.e.setText(ki6.M0(2131744237, null));
                } else {
                    if (!x0()) {
                        if (z0()) {
                            i8 = 2131747745;
                        } else {
                            i8 = 2131747716;
                        }
                    } else {
                        i8 = 2131747773;
                    }
                    vxaVar.setText(ki6.M0(i8, null));
                    kd6 kd6Var2 = o42Var2.e;
                    if (z0()) {
                        str = ki6.M0(2131747717, null);
                    }
                    kd6Var2.setText(str);
                }
                v61Var.setOnClickListener(new c29(this, A0, z1, (byte) 1));
            }
            z7 = false;
            spaVarArr2[z ? 1 : 0].h.setVisibility(0);
            cg9Var3 = cg9Var2;
        }
        int i28 = i15;
        spa spaVar12 = spaVarArr2[z ? 1 : 0];
        spaVar12.b = z4;
        I1(spaVar12, z7);
        spaVarArr2[z ? 1 : 0].s.x1(i28);
        spaVarArr2[z ? 1 : 0].h.e0();
        if (cg9Var3 != null) {
            spaVarArr2[z ? 1 : 0].h.setRecycledViewPool(cg9Var3);
        }
        if (this.o0 == 2) {
            if (mtaVar != null) {
                z11 = mtaVar.Q;
            } else {
                z11 = aVar.r0;
            }
            if (z11) {
                this.q0 = true;
                if (mtaVar != null) {
                    mtaVar.y(true);
                } else {
                    aVar.t(true);
                }
                this.o0 = (byte) 0;
                this.f0 = 0.0f;
                if (r7Var != null) {
                    if (z0()) {
                        i13 = i6;
                    } else {
                        i13 = i;
                    }
                    setSearchItemVisibility(i13);
                }
                M1(false);
            }
        }
    }

    public final r7 F(Context context, int i, int i3, String str) {
        r7 r7Var;
        mta mtaVar = this.f;
        if (mtaVar != null) {
            r7Var = mtaVar.B().a(i, i3);
        } else {
            int i4 = aje.t8;
            int e0 = e0(i4);
            int i5 = aje.s8;
            r7 r7Var2 = new r7(context, null, e0, e0(i5), false, null);
            r7Var2.setIcon(i3);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(r7Var2, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
            this.E0.add(r7Var2);
            sa9 iconView = r7Var2.getIconView();
            wie wieVar = this.u1;
            if (iconView != null) {
                cke.s(r7Var2.getIconView(), i5, wieVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                yje M = cke.M(i4);
                r7Var2.setBackground(background);
                cke.j(r7Var2, background, null, M, wieVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new jb(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.c1, str, new jl9(this, storyItem, (byte) 11));
    }

    public final void F1(a8 a8Var, a8 a8Var2, Runnable runnable) {
        if (this.x1) {
            return;
        }
        if (!a8Var2.getCheckView().a.q && a8Var.getCheckView().a.q) {
            float f = -this.h1;
            this.h1 = f;
            nm.F3(f, a8Var, null);
            return;
        }
        a8Var.setChecked(!a8Var.getCheckView().a.q);
        runnable.run();
    }

    public final void G0(HashSet hashSet, TL_stories.StoryItem storyItem, g16 g16Var, xdb xdbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(xdbVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(xdbVar.a, j, storyItem);
            a0 = ki6.a0(null, null, 2131744184, xdbVar.b);
        } else {
            deb storiesController = getStoriesController();
            int i = xdbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = ki6.a0(null, null, 2131743944, xdbVar.b);
        }
        u41.b0(this.k1).Q(2131623990, 36, nm.X2(a0)).j();
        g16Var.v();
    }

    public final void G1() {
        if (this.f == null) {
            try {
                int e0 = e0(aje.s8);
                int e02 = e0(aje.t8);
                if (e0 != this.g2 || e02 != this.h2) {
                    this.g2 = e0;
                    this.h2 = e02;
                    r7[] r7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                    for (int i = 0; i < 5; i++) {
                        r7 r7Var = r7VarArr[i];
                        if (r7Var != null) {
                            r7Var.setIconColor(e0);
                            if (r7Var.getBackground() != null) {
                                aje.G1(r7Var.getBackground(), e02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final zoa H(Context context) {
        zoa zoaVar = new zoa(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            zoaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        zoaVar.f0 = (short) 320;
        int i3 = aje.oi;
        int i4 = aje.ni;
        zoaVar.P = i3;
        zoaVar.Q = i4;
        zoaVar.updateColors();
        zoaVar.setUseMinimalWidth(true);
        zoaVar.setDelegate(new p77(this, (byte) 26));
        return zoaVar;
    }

    public final void H0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.c1, storyItem);
    }

    public final void H1() {
        roa roaVar;
        int i = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i < spaVarArr.length) {
                spa spaVar = spaVarArr[i];
                if (spaVar != null && (roaVar = spaVar.h) != null && roaVar.g0()) {
                    post(new ona(this, (byte) 13));
                    return;
                }
                i++;
            } else {
                pqa pqaVar = this.n;
                if (pqaVar != null) {
                    pqaVar.f();
                }
                iqa iqaVar = this.s;
                if (iqaVar != null) {
                    iqaVar.f();
                }
                iqa iqaVar2 = this.w;
                if (iqaVar2 != null) {
                    iqaVar2.f();
                }
                jqa jqaVar = this.r;
                if (jqaVar != null) {
                    jqaVar.X(false);
                }
                iqa iqaVar3 = this.x;
                if (iqaVar3 != null) {
                    iqaVar3.f();
                }
                eqa eqaVar = this.y;
                if (eqaVar != null) {
                    eqaVar.f();
                }
                npa npaVar = this.H;
                if (npaVar != null) {
                    npaVar.f();
                }
                hpa hpaVar = this.S;
                if (hpaVar != null) {
                    hpaVar.f();
                }
                for (tqa tqaVar : this.b2.values()) {
                    tqaVar.c.f();
                }
                return;
            }
        }
    }

    public boolean I() {
        return this instanceof fl5;
    }

    public final void I0(int i, TL_stories.StoryItem storyItem, String str) {
        wz8 wz8Var = new wz8(this, i, storyItem, (byte) 12);
        deb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.c1, arrayList);
        u41.b0(this.k1).K(2131623980, nm.X2(ki6.G(1, "StoryRemovedFromAlbumTitle", str)), ki6.M0(2131743334, null), wz8Var).j();
    }

    public final void I1(spa spaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (spaVar.b && this.a && !spaVar.e()) {
            z2 = true;
        } else {
            z2 = false;
        }
        re9 fastScroll = spaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = spaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            spaVar.c.cancel();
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
                spaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new vl4(fastScroll));
            spaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        loa loaVar = this.O;
        if (loaVar != null && loaVar.h()) {
            q29 currentPage = loaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            loaVar.m(false, false);
        }
        noa noaVar = this.P;
        if (noaVar != null && noaVar.f) {
            x1(false);
        }
    }

    public final void J0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        u41.b0(this.k1).G(2131623980, 5000, ki6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void J1() {
        boolean z;
        float f;
        r7 r7Var = this.k0;
        if (r7Var != null) {
            if (!this.k1.getMessagesController().I2(this.c1) && !h0()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            r7Var.setAlpha(f);
            if (z) {
                if (r7Var.getBackground() != null) {
                    r7Var.setBackground(null);
                }
            } else if (r7Var.getBackground() == null) {
                int i = aje.t8;
                wu9 d0 = aje.d0(e0(i), 5, -1);
                yje M = cke.M(i);
                r7Var.setBackground(d0);
                cke.j(r7Var, d0, null, M, this.u1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        spa[] spaVarArr = this.b0;
        motionEvent.offsetLocation(x - spaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - spaVarArr[0].getY()) - spaVarArr[0].h.getFastScroll().getY());
        return spaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void K1() {
        int i;
        loa loaVar = this.O;
        if (loaVar != null) {
            int M = nm.M(48.0f) + this.S1;
            cn3 cn3Var = this.G0;
            if (cn3Var != null) {
                i = (int) cn3Var.c(nm.M(7.0f));
            } else {
                i = 0;
            }
            loaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        kqa[] kqaVarArr = this.j1.n;
        if (kqaVarArr == null) {
            return false;
        }
        kqa[] kqaVarArr2 = this.i1;
        if (i == 0) {
            kqa kqaVar = kqaVarArr2[i];
            if (!kqaVar.h) {
                int[] iArr = kqaVar.f;
                int[] iArr2 = kqaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = kqaVarArr2[i].f;
            int[] iArr4 = kqaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        kqaVarArr2[i].a.addAll(kqaVarArr[i].a);
        kqaVarArr2[i].c.addAll(kqaVarArr[i].c);
        for (Map.Entry entry : kqaVarArr[i].d.entrySet()) {
            kqaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            kqaVarArr2[i].b[i3] = kqaVarArr[i].b[i3].clone();
            kqa kqaVar2 = kqaVarArr2[i];
            int[] iArr5 = kqaVar2.j;
            kqa kqaVar3 = kqaVarArr[i];
            iArr5[i3] = kqaVar3.j[i3];
            kqaVar2.i[i3] = kqaVar3.i[i3];
        }
        kqaVarArr2[i].e.addAll(kqaVarArr[i].e);
        return !kqaVarArr[i].a.isEmpty();
    }

    public final void L0(int i, long j) {
        sdb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gj7.w1(i3).n1(A.b);
        tLMethod.album_id = ((xdb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, null);
        A.g(true);
    }

    public final boolean M(int i, vpa vpaVar) {
        final ?? r14;
        vpa vpaVar2;
        vpa vpaVar3;
        boolean z;
        boolean z2;
        wdb wdbVar;
        tub O0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        koa koaVar;
        ?? r10;
        koa koaVar2;
        int i3;
        f5b f5bVar;
        boolean w;
        String str;
        a8 a8Var;
        boolean z3;
        vpa vpaVar4;
        a8 a8Var2;
        a8 a8Var3;
        tqa B1;
        boolean n0 = n0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        gj7 w1 = gj7.w1(currentAccount);
        long j = this.c1;
        qzc b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (A0(i) && h && (B1 = B1(i)) != null) {
            int i4 = B1.b;
            vpaVar.N0(2131231776, new sna(this, i4, (byte) 0), ki6.M0(2131744251, null), false, true);
            h(vpaVar, eVar, this.c1, i4);
            vpaVar.N0(2131232813, new sna(this, i4, (byte) 2), ki6.M0(2131744243, null), false, true);
            vpaVar.N0(2131232123, new sna(this, i4, (byte) 3), ki6.M0(2131744249, null), true, true);
            vpaVar.U();
            i(vpaVar);
            return true;
        }
        if (i == 14) {
            loa loaVar = this.O;
            if (loaVar != null) {
                q29 currentPage = loaVar.getCurrentPage();
                if (currentPage == null) {
                    f5bVar = null;
                } else {
                    f5bVar = currentPage.e;
                }
                if (f5bVar != null) {
                    long j3 = loaVar.c;
                    int i5 = loaVar.b;
                    if (j3 == b6f.h(i5).e()) {
                        w = true;
                    } else if (j3 >= 0) {
                        w = false;
                    } else {
                        w = pe2.w(5, gj7.w1(i5).O0(Long.valueOf(-j3)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!f5bVar.c) {
                        str = 0;
                        a8Var = vpaVar.N0(2131231903, new mda(f5bVar, runnableArr, (byte) 11), ki6.M0(2131750075, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        a8Var = null;
                        z3 = false;
                    }
                    if (loaVar.b()) {
                        vpaVar.N0(2131231838, new ona(this, (byte) 11), ki6.M0(2131749976, str), false, true);
                        z3 = true;
                    }
                    if (loaVar.e.h()) {
                        if (f5bVar.i().isEmpty() && !currentPage.d) {
                            vpaVar4 = vpaVar;
                        } else {
                            vpaVar.N0(2131232813, new ona(this, (byte) 12), ki6.M0(2131749910, str), false, true);
                            vpaVar4 = vpaVar;
                        }
                        z3 = true;
                    } else {
                        vpaVar4 = vpaVar;
                    }
                    if (z3) {
                        vpaVar4.U();
                    }
                    a8 q0 = vpaVar4.q0(ki6.M0(2131750073, str));
                    a8 q02 = vpaVar4.q0(ki6.M0(2131750077, str));
                    a8 q03 = vpaVar4.q0(ki6.M0(2131750072, str));
                    a8 q04 = vpaVar4.q0(ki6.M0(2131750074, str));
                    if (w) {
                        vpaVar4.U();
                        a8 q05 = vpaVar4.q0(ki6.M0(2131750079, str));
                        a8Var3 = vpaVar4.q0(ki6.M0(2131750078, str));
                        a8Var2 = q05;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    f5b f5bVar2 = f5bVar;
                    gaa gaaVar = new gaa(a8Var, f5bVar2, q0, q02, q03, q04, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = gaaVar;
                    gaaVar.run();
                    t29.l(q0, f5bVar2, runnableArr[0], 1);
                    t29.l(q02, f5bVar2, runnableArr[0], 2);
                    t29.l(q03, f5bVar2, runnableArr[0], 4);
                    t29.l(q04, f5bVar2, runnableArr[0], 8);
                    if (w) {
                        t29.l(a8Var4, f5bVar2, runnableArr[0], 256);
                        t29.l(a8Var5, f5bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit && (koaVar = this.N) != null) {
            int itemsCount = koaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().r4.I2.f()) {
                koaVar2 = koaVar;
                r10 = 0;
                vpaVar.N0(2131232059, new ona(this, (byte) 4), ki6.M0(2131746281, null), false, true);
            } else {
                r10 = 0;
                koaVar2 = koaVar;
            }
            if (itemsCount > 1 && !koaVar2.d()) {
                vpaVar.N0(2131232813, new ona(this, (byte) 5), ki6.M0(2131746254, r10), false, true);
            }
            if (itemsCount > 0) {
                if (koaVar2.d()) {
                    i3 = 2131746252;
                } else {
                    i3 = 2131746253;
                }
                vpaVar.N0(2131232372, new ona(this, (byte) 6), ki6.M0(i3, r10), false, true);
            }
            if (!TextUtils.isEmpty(koaVar2.getCurrentLang())) {
                vpaVar.N0(2131232123, new ona(this, (byte) 7), ki6.a0(r10, r10, 2131746255, yye.G0(koaVar2.getCurrentLang(), r10, r10)), true, true);
                return true;
            }
        } else if (i == 11) {
            vpaVar.N0(2131232128, new ona(this, (byte) 8), ki6.M0(2131745426, null), false, true);
            vpaVar.U();
            vpaVar.N0(2131232198, new ona(this, (byte) 9), ki6.M0(2131754383, null), false, true);
            vpaVar.N0(2131232123, new ona(this, (byte) 10), ki6.M0(2131751513, null), false, true);
            return true;
        } else {
            if ((i == 8 || A0(i)) && h) {
                r14 = 1;
                vpaVar2 = vpaVar;
                vpaVar2.N0(2131231778, new ona(this, (byte) 2), ki6.M0(2131744260, null), false, true);
                vpaVar2.U();
            } else {
                vpaVar2 = vpaVar;
                r14 = 1;
            }
            i(vpaVar2);
            if (!fj3.B(j)) {
                if (b2 == null || !b2.bot) {
                    vpaVar2.N0(2131232092, new sna(this, i, r14), ki6.M0(2131752585, null), false, true);
                    if (this.W0 != null && !z0() && (O0 = gj7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) != null && (tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        vpaVar3 = vpaVar;
                        vpaVar3.N0(2131232066, new ona(this, (byte) 3), ki6.M0(2131747375, null), false, true);
                    } else {
                        vpaVar3 = vpaVar;
                    }
                    kqa[] kqaVarArr = this.i1;
                    if (!n0) {
                        kqa kqaVar = kqaVarArr[0];
                        if (!kqaVar.s || !kqaVar.r) {
                            boolean[] zArr = kqaVar.i;
                            if (zArr[0] && zArr[r14] && kqaVar.l) {
                                return r14;
                            }
                        }
                    }
                    vpaVar3.U();
                    final a8 q06 = vpaVar3.q0(ki6.M0(2131748292, null));
                    final a8 q07 = vpaVar3.q0(ki6.M0(2131748291, null));
                    if (n0) {
                        final sqa C1 = C1(i);
                        if (C1 != null && (wdbVar = C1.s) != null) {
                            q06.setChecked(wdbVar.n);
                            q07.setChecked(C1.s.o);
                        }
                        q06.setOnClickListener(new View.OnClickListener(this) {
                            public final uqa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final sqa sqaVar = C1;
                                final a8 a8Var6 = q07;
                                final a8 a8Var7 = q06;
                                uqa uqaVar = this.b;
                                switch (b) {
                                    case 0:
                                        uqaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                wdb wdbVar2;
                                                wdb wdbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                sqa sqaVar2 = sqaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (sqaVar2 != null && (wdbVar2 = sqaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            wdbVar2.n = z4;
                                                            wdbVar2.o = z5;
                                                            wdbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (sqaVar2 != null && (wdbVar3 = sqaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            wdbVar3.n = z6;
                                                            wdbVar3.o = z7;
                                                            wdbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        uqaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                wdb wdbVar2;
                                                wdb wdbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                sqa sqaVar2 = sqaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (sqaVar2 != null && (wdbVar2 = sqaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            wdbVar2.n = z4;
                                                            wdbVar2.o = z5;
                                                            wdbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (sqaVar2 != null && (wdbVar3 = sqaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            wdbVar3.n = z6;
                                                            wdbVar3.o = z7;
                                                            wdbVar3.d(true);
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
                        q07.setOnClickListener(new View.OnClickListener(this) {
                            public final uqa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final sqa sqaVar = C1;
                                final a8 a8Var6 = q06;
                                final a8 a8Var7 = q07;
                                uqa uqaVar = this.b;
                                switch (b) {
                                    case 0:
                                        uqaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                wdb wdbVar2;
                                                wdb wdbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                sqa sqaVar2 = sqaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (sqaVar2 != null && (wdbVar2 = sqaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            wdbVar2.n = z4;
                                                            wdbVar2.o = z5;
                                                            wdbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (sqaVar2 != null && (wdbVar3 = sqaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            wdbVar3.n = z6;
                                                            wdbVar3.o = z7;
                                                            wdbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        uqaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                wdb wdbVar2;
                                                wdb wdbVar3;
                                                byte b3 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                sqa sqaVar2 = sqaVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (sqaVar2 != null && (wdbVar2 = sqaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            wdbVar2.n = z4;
                                                            wdbVar2.o = z5;
                                                            wdbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (sqaVar2 != null && (wdbVar3 = sqaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            wdbVar3.n = z6;
                                                            wdbVar3.o = z7;
                                                            wdbVar3.d(true);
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
                    byte b = kqaVarArr[0].q;
                    if (b != 0 && b != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    q06.setChecked(z);
                    byte b3 = kqaVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r14;
                    }
                    q07.setChecked(z2);
                    q06.setOnClickListener(new View.OnClickListener(this) {
                        public final uqa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final a8 a8Var6 = q07;
                            final a8 a8Var7 = q06;
                            final uqa uqaVar = this.b;
                            switch (b4) {
                                case 0:
                                    uqaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            uqa uqaVar2 = uqaVar;
                                            switch (b5) {
                                                case 0:
                                                    uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    uqaVar2.y();
                                                    return;
                                                default:
                                                    uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    uqaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    uqaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            uqa uqaVar2 = uqaVar;
                                            switch (b5) {
                                                case 0:
                                                    uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    uqaVar2.y();
                                                    return;
                                                default:
                                                    uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    uqaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    q07.setOnClickListener(new View.OnClickListener(this) {
                        public final uqa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r14;
                            final a8 a8Var6 = q06;
                            final a8 a8Var7 = q07;
                            final uqa uqaVar = this.b;
                            switch (b4) {
                                case 0:
                                    uqaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            uqa uqaVar2 = uqaVar;
                                            switch (b5) {
                                                case 0:
                                                    uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    uqaVar2.y();
                                                    return;
                                                default:
                                                    uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    uqaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    uqaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            uqa uqaVar2 = uqaVar;
                                            switch (b5) {
                                                case 0:
                                                    uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    uqaVar2.y();
                                                    return;
                                                default:
                                                    uqaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    uqaVar2.y();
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

    public final void M0(int i, String str, long j) {
        sdb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((xdb) A.h.get(c)).b = str;
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gj7.w1(i3).n1(A.b);
        tLMethod.album_id = i;
        tLMethod.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, null);
        A.g(true);
    }

    public final void M1(boolean z) {
        loa loaVar;
        noa noaVar;
        boolean z2 = true;
        B(true, true);
        sa9 sa9Var = this.j0;
        if (sa9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((loaVar = this.O) == null || !loaVar.h()) && ((noaVar = this.P) == null || !noaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        sa9Var.setAlpha(f);
        if (z) {
            if (W(1.0f) <= 0.5f) {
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

    public final void N(int i, kf9 kf9Var, boolean z) {
        wpa wpaVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((tb6) kf9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (K0 <= ((wpa) arrayList.get(i3)).b) {
                        wpaVar = (wpa) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    wpaVar = null;
                    break;
                }
            }
            if (wpaVar == null) {
                wpaVar = (wpa) h50.g(1, arrayList);
            }
            if (wpaVar != null) {
                C0(i, wpaVar.d, wpaVar.b + 1, z);
            }
        }
    }

    public final void N0(boolean z) {
        long j = this.d;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !x0()) {
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = i2[i3];
                kqa[] kqaVarArr = this.i1;
                if (!kqaVarArr[i4].h || z) {
                    long j3 = this.c1;
                    if (!fj3.B(j3)) {
                        kqaVarArr[i4].h = false;
                        ?? tLMethod = new TLMethod();
                        if (i4 == 0) {
                            byte b = kqaVarArr[i4].q;
                            if (b == 1) {
                                tLMethod.filter = new TLObject();
                            } else if (b == 2) {
                                tLMethod.filter = new TLObject();
                            } else {
                                tLMethod.filter = new TLObject();
                            }
                        } else if (i4 == 1) {
                            tLMethod.filter = new TLObject();
                        } else if (i4 == 2) {
                            tLMethod.filter = new TLObject();
                        } else {
                            tLMethod.filter = new TLObject();
                        }
                        tLMethod.limit = 100;
                        e eVar = this.k1;
                        tLMethod.peer = eVar.getMessagesController().n1(j3);
                        if (i != 0 && eVar.getUserConfig().e() == j3) {
                            tLMethod.saved_peer_id = eVar.getMessagesController().n1(j);
                        }
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tLMethod, new du6(this, kqaVarArr[i4].p, i4, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void N1(spa spaVar) {
        boolean z;
        boolean h1 = spaVar.h.h1();
        if (h1) {
            spaVar.h.setSectionsDrawBackground(this.R1);
        }
        if (this.R1 && !h1 && spaVar.y != 15) {
            z = true;
        } else {
            z = false;
        }
        spaVar.setDrawPageBackground(z);
        if (spaVar.y == 15) {
            Drawable drawable = spaVar.S;
            if (drawable == null) {
                drawable = spaVar.getBackground();
            }
            Drawable d = av8.d(drawable, this.k1.getCurrentAccount(), this.c1, aje.I.o());
            if (!this.R1) {
                spaVar.setWallpaper(null);
                spaVar.setBackground(d);
                spaVar.setOutlineProvider(new hk((byte) 17));
                spaVar.setClipToOutline(true);
                return;
            }
            spaVar.setBackground(null);
            spaVar.setClipToOutline(false);
            spaVar.setWallpaper(d);
            return;
        }
        spaVar.setClipToOutline(false);
        spaVar.setBackground(null);
        spaVar.setWallpaper(null);
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (!nm.S1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
                this.r0.setTextSize(18);
            } else {
                this.r0.setTextSize(20);
            }
        }
        if (i == 0) {
            this.n.f();
        }
    }

    public final void O0(int i) {
        int i3;
        int i4 = 2;
        kqa[] kqaVarArr = this.i1;
        if (i == 0) {
            byte b = kqaVarArr[0].q;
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
        kqaVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, kqaVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), kqaVarArr[i].p, null, null);
    }

    public final void O1(spa spaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i3 = spaVar.y;
        if (i3 != 0 && !n0(i3)) {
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
        FrameLayout.LayoutParams d = nqh.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(spaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = spaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        spaVar.n.setLayoutParams(d);
    }

    public final String P(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        koa koaVar;
        if (!p0()) {
            return ki6.M0(2131752960, null);
        }
        if (z && (koaVar = this.N) != null) {
            return koaVar.getBotPreviewsSubtitle();
        }
        hpa hpaVar = this.S;
        if (hpaVar != null && hpaVar.s != null) {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < hpaVar.s.i.size(); i4++) {
                xa7 xa7Var = (xa7) hpaVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = xa7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (xa7.X4(messageMedia.document)) {
                        i3++;
                    } else if (xa7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i3 = 0;
        }
        if (i == 0 && i3 == 0) {
            return ki6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(ki6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(ki6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public int P0() {
        return 0;
    }

    public final void P1(boolean z) {
        int i = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i < spaVarArr.length) {
                int childCount = spaVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = spaVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof hna) {
                        ((hna) childAt).b(false, z);
                    } else if (childAt instanceof xqa) {
                        ((xqa) childAt).j(false, z);
                    } else if (childAt instanceof kna) {
                        ((kna) childAt).f(false, z);
                    } else if (childAt instanceof dna) {
                        ((dna) childAt).e(false, z);
                    } else if (childAt instanceof qy2) {
                        ((qy2) childAt).c(false, z);
                    } else if (childAt instanceof xi3) {
                        ((xi3) childAt).c0(false, z);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final int Q(boolean z) {
        if (z) {
            int[] iArr = this.O0;
            if (iArr[0] != 0) {
                return 0;
            }
            if (this.j1.f) {
                return 12;
            }
            if (iArr[1] != 0) {
                return 1;
            }
            return 14;
        }
        return 14;
    }

    public final void Q1(float f) {
        r7 r7Var = this.d0;
        if (r7Var == null) {
            return;
        }
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[1];
        float f2 = 0.0f;
        if (spaVar != null && spaVar.y == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        spa spaVar2 = spaVarArr[0];
        if (spaVar2 != null && spaVar2.y == 11) {
            f2 += 1.0f - f;
        }
        r7Var.setAlpha(f2);
        float f3 = (0.15f * f2) + 0.85f;
        r7Var.setScaleX(f3);
        r7Var.setScaleY(f3);
        if (f2 <= 0.01f) {
            i = 8;
        }
        r7Var.setVisibility(i);
    }

    public final spa R(int i) {
        int i3 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i3 < spaVarArr.length) {
                spa spaVar = spaVarArr[i3];
                if (spaVar != null && spaVar.y == i) {
                    return spaVar;
                }
                i3++;
            } else {
                return null;
            }
        }
    }

    public final void R1() {
        float f;
        float f2;
        r7 r7Var = this.d0;
        if (r7Var == null) {
            return;
        }
        boolean z = true;
        spa spaVar = this.b0[1];
        if (spaVar == null || spaVar.y != 11) {
            z = false;
        }
        if (z) {
            r7Var.setVisibility(0);
        }
        ViewPropertyAnimator animate = r7Var.animate();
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
        scaleX.scaleY(f3).withEndAction(new zna(this, z, (byte) 0)).setDuration(420L).setInterpolator(h63.h).start();
    }

    public final void S0() {
        wdb wdbVar;
        wdb wdbVar2;
        this.w1.a();
        hpa hpaVar = this.S;
        if (hpaVar != null && (wdbVar2 = hpaVar.s) != null && wdbVar2 != null) {
            wdbVar2.z(hpaVar.w);
        }
        hpa hpaVar2 = this.T;
        if (hpaVar2 != null && (wdbVar = hpaVar2.s) != null && wdbVar != null) {
            wdbVar.z(hpaVar2.w);
        }
        for (tqa tqaVar : this.b2.values()) {
            hpa hpaVar3 = tqaVar.c;
            wdb wdbVar3 = hpaVar3.s;
            if (wdbVar3 != null && wdbVar3 != null) {
                wdbVar3.z(hpaVar3.w);
            }
        }
    }

    public final void S1() {
        boolean z;
        int i;
        wdb wdbVar;
        boolean p0 = p0();
        r7 r7Var = this.n0;
        r7 r7Var2 = this.m0;
        int i3 = 8;
        if (p0) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 9) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
        } else if (getClosestTab() == 8) {
            int i4 = 0;
            while (true) {
                SparseArray[] sparseArrayArr = this.S0;
                if (i4 < sparseArrayArr[0].size()) {
                    xa7 xa7Var = (xa7) sparseArrayArr[0].valueAt(i4);
                    hpa hpaVar = this.S;
                    if (hpaVar != null && (wdbVar = hpaVar.s) != null && !wdbVar.m(xa7Var.j1())) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            if (r7Var2 != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                r7Var2.setVisibility(i);
            }
            if (r7Var != null) {
                if (!z) {
                    i3 = 0;
                }
                r7Var.setVisibility(i3);
            }
        } else if (A0(getClosestTab())) {
            if (r7Var2 != null) {
                r7Var2.setVisibility(8);
            }
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
        }
    }

    public final int T(int i, int i3, boolean z) {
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
        return Utilities.j(i6, 9, (this.d1 && i == 1) ? 2 : 2);
    }

    public final void T0(int i, View view, xa7 xa7Var, int i3) {
        j2d j2dVar;
        String str;
        char c;
        int i4;
        int i5;
        boolean z;
        if (xa7Var != null && !t0()) {
            noa noaVar = this.P;
            if (noaVar == null || !noaVar.f) {
                int i6 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i6 = 0;
                String str2 = null;
                wdb wdbVar = null;
                if (this.r1) {
                    int i7 = 8;
                    if (i3 != 8 || p()) {
                        if (xa7.E0(xa7Var.k) == this.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.S0;
                        if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                            sparseArrayArr[c].remove(xa7Var.j1());
                            if (!xa7Var.s(null, false)) {
                                this.T0--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(xa7Var.j1(), xa7Var);
                                if (!xa7Var.s(null, false)) {
                                    this.T0++;
                                }
                            } else {
                                return;
                            }
                        }
                        Q0(sparseArrayArr[0]);
                        if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                            s1(false);
                        } else {
                            q1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
                            if (this.T0 == 0) {
                                i4 = 0;
                            } else {
                                i4 = 8;
                            }
                            this.c0.setVisibility(i4);
                            r7 r7Var = this.l0;
                            if (r7Var != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14 && sparseArrayArr[0].size() == 1) {
                                    i5 = 0;
                                } else {
                                    i5 = 8;
                                }
                                r7Var.setVisibility(i5);
                            }
                            r7 r7Var2 = this.k0;
                            if (r7Var2 != null) {
                                if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                                    i7 = 0;
                                }
                                r7Var2.setVisibility(i7);
                            }
                            S1();
                        }
                        this.U0 = false;
                        if (view instanceof hna) {
                            hna hnaVar = (hna) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                                z2 = true;
                            }
                            hnaVar.b(z2, true);
                        } else if (view instanceof yqa) {
                            yqa yqaVar = (yqa) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            yqaVar.b(0, z, true);
                        } else if (view instanceof kna) {
                            kna knaVar = (kna) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                                z3 = true;
                            }
                            knaVar.f(z3, true);
                        } else if (view instanceof dna) {
                            dna dnaVar = (dna) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                                z4 = true;
                            }
                            dnaVar.e(z4, true);
                        } else if (view instanceof qy2) {
                            qy2 qy2Var = (qy2) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                                z5 = true;
                            }
                            qy2Var.c(z5, true);
                        } else if (view instanceof xqa) {
                            xqa xqaVar = (xqa) view;
                            if (sparseArrayArr[c].indexOfKey(xa7Var.j1()) >= 0) {
                                z6 = true;
                            }
                            xqaVar.j(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    uoa uoaVar = this.g1;
                    kqa[] kqaVarArr = this.i1;
                    e eVar = this.k1;
                    if (i3 == 0) {
                        kqa kqaVar = kqaVarArr[i3];
                        int i8 = i - kqaVar.m;
                        if (i8 >= 0 && i8 < kqaVar.a.size()) {
                            PhotoViewer.s0().U1(null, eVar, null);
                            PhotoViewer.s0().o1(kqaVarArr[i3].a, i8, this.c1, this.V0, this.d, uoaVar);
                        }
                    } else if (i3 != 2 && i3 != 4) {
                        if (i3 == 5) {
                            PhotoViewer.s0().U1(null, eVar, null);
                            int indexOf = kqaVarArr[i3].a.indexOf(xa7Var);
                            if (indexOf < 0) {
                                PhotoViewer.s0().o1(ss6.t(xa7Var), 0, 0L, 0L, 0L, uoaVar);
                            } else {
                                PhotoViewer.s0().o1(kqaVarArr[i3].a, indexOf, this.c1, this.V0, this.d, uoaVar);
                            }
                        } else if (i3 == 1) {
                            if (view instanceof hna) {
                                hna hnaVar2 = (hna) view;
                                TLRPC.Document I0 = xa7Var.I0();
                                if (hnaVar2.K) {
                                    if (xa7Var.x()) {
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        int indexOf2 = kqaVarArr[i3].a.indexOf(xa7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.s0().o1(ss6.t(xa7Var), 0, 0L, 0L, 0L, uoaVar);
                                            return;
                                        }
                                        PhotoViewer.s0().o1(kqaVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, uoaVar);
                                        return;
                                    }
                                    nm.u2(xa7Var, eVar.getParentActivity(), eVar);
                                } else if (!hnaVar2.J) {
                                    xa7 message = hnaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().a0(I0, message, 0, 0);
                                    hnaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(I0);
                                    hnaVar2.f(true);
                                }
                            }
                        } else if (i3 == 3) {
                            try {
                                if (xa7.s1(xa7Var.k) != null) {
                                    j2dVar = xa7.s1(xa7Var.k).webpage;
                                } else {
                                    j2dVar = null;
                                }
                                if (j2dVar != null && !(j2dVar instanceof l2d)) {
                                    if (j2dVar.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(xa7Var) == null) {
                                            eVar.createArticleViewer(false).L(xa7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = j2dVar.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        gz3.E0(eVar, xa7Var, this.g1, j2dVar.site_name, j2dVar.description, j2dVar.url, j2dVar.embed_url, j2dVar.embed_width, j2dVar.embed_height, -1, false);
                                        return;
                                    }
                                    str = j2dVar.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((kna) view).I;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    f1(str);
                                }
                            } catch (Exception e) {
                                tg4.g(e, true);
                            }
                        } else if (n0(i3)) {
                            sqa C1 = C1(i3);
                            if (C1 != null) {
                                wdbVar = C1.s;
                            }
                            if (wdbVar != null) {
                                qkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int j1 = xa7Var.j1();
                                leb a = leb.a(this.b0[0].h);
                                a.e = new saa(wdbVar, (byte) 3);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                                    i6 = nm.M(68.0f);
                                }
                                a.s += i6;
                                orCreateStoryViewer.G(context, j1, wdbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof dna) {
                        ((dna) view).a();
                    }
                }
                J1();
            }
        }
    }

    public void T1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uqa.T1(boolean):void");
    }

    public final int U(boolean z) {
        int i;
        int i3 = this.O1 + this.U1;
        if (z) {
            i = nm.M(52.0f);
        } else {
            i = 0;
        }
        return i3 + i;
    }

    public final boolean U0(xa7 xa7Var, View view, int i, boolean z) {
        noa noaVar;
        char c;
        int i3;
        int i4;
        final TL_stories.StoryItem storyItem;
        hpa hpaVar;
        wdb wdbVar;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && xa7Var != null && ((noaVar = this.P) == null || !noaVar.f)) {
                nm.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                int i5 = 8;
                if (z && ((A0(getClosestTab()) || getClosestTab() == 8) && !this.r1)) {
                    if (view instanceof xqa) {
                        xqa xqaVar = (xqa) view;
                        xqaVar.k(xqaVar.r, xqaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = xa7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean A0 = A0(getClosestTab());
                        g16 L = g16.L(eVar, view);
                        g16 M = L.M();
                        M.b(2131231249, ki6.M0(2131753710, null), new dp1(L, (byte) 0), false);
                        M.k();
                        g16.e(M, getStoriesController().A(j, true), hashSet, true, new xna(this, storyItem2, L, (byte) 1), new bw0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231778, ki6.M0(2131744258, null), new d30(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232372, ki6.M0(2131744242, null), new yma(this, xa7Var, view, i, (byte) 2), false);
                        if (A0) {
                            int z1 = z1(getClosestTab());
                            String v = getStoriesController().v(z1, j);
                            L.b(2131232813, ki6.M0(2131744243, null), new sna(this, z1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232344, ki6.M0(2131744244, null), new yma(this, z1, storyItem, v, (byte) 3), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (hpaVar = this.S) != null && (wdbVar = hpaVar.s) != null) {
                                if (wdbVar.m(storyItem.id)) {
                                    L.b(2131231008, ki6.M0(2131744240, null), new Runnable(this) {
                                        public final uqa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            uqa uqaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uqaVar.u1, uqaVar.getContext());
                                                    String M0 = ki6.M0(2131751410, null);
                                                    ze zeVar = alertDialog$Builder.a;
                                                    zeVar.V = M0;
                                                    zeVar.X = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ki6.M0(2131751521, null), new goa(uqaVar, storyItem3));
                                                    alertDialog$Builder.g(ki6.M0(2131752532, null), new t6a((byte) 11));
                                                    zeVar.show();
                                                    zeVar.i();
                                                    return;
                                                case 1:
                                                    uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    uqaVar.J0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231004, ki6.M0(2131744245, null), new Runnable(this) {
                                        public final uqa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            uqa uqaVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uqaVar.u1, uqaVar.getContext());
                                                    String M0 = ki6.M0(2131751410, null);
                                                    ze zeVar = alertDialog$Builder.a;
                                                    zeVar.V = M0;
                                                    zeVar.X = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(ki6.M0(2131751521, null), new goa(uqaVar, storyItem3));
                                                    alertDialog$Builder.g(ki6.M0(2131752532, null), new t6a((byte) 11));
                                                    zeVar.show();
                                                    zeVar.i();
                                                    return;
                                                case 1:
                                                    uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    uqaVar.J0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232066, ki6.M0(2131744250, null), new Runnable(this) {
                                public final uqa b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    uqa uqaVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uqaVar.u1, uqaVar.getContext());
                                            String M0 = ki6.M0(2131751410, null);
                                            ze zeVar = alertDialog$Builder.a;
                                            zeVar.V = M0;
                                            zeVar.X = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(ki6.M0(2131751521, null), new goa(uqaVar, storyItem3));
                                            alertDialog$Builder.g(ki6.M0(2131752532, null), new t6a((byte) 11));
                                            zeVar.show();
                                            zeVar.i();
                                            return;
                                        case 1:
                                            uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            uqaVar.J0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232123, ki6.M0(2131751521, null), new Runnable(this) {
                            public final uqa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                uqa uqaVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uqaVar.u1, uqaVar.getContext());
                                        String M0 = ki6.M0(2131751410, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M0;
                                        zeVar.X = ki6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(ki6.M0(2131751521, null), new goa(uqaVar, storyItem3));
                                        alertDialog$Builder.g(ki6.M0(2131752532, null), new t6a((byte) 11));
                                        zeVar.show();
                                        zeVar.i();
                                        return;
                                    case 1:
                                        uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        uqaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        uqaVar.J0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.S = true;
                        L.T = (byte) 3;
                        Point point = nm.q;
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
                    if (xa7.E0(xa7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(xa7Var.j1(), xa7Var);
                    if (!xa7Var.s(null, false)) {
                        this.T0++;
                    }
                    if (this.T0 == 0) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    this.c0.setVisibility(i3);
                    r7 r7Var = this.l0;
                    if (r7Var != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        } else {
                            i4 = 8;
                        }
                        r7Var.setVisibility(i4);
                    }
                    r7 r7Var2 = this.k0;
                    if (r7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i5 = 0;
                        }
                        r7Var2.setVisibility(i5);
                    }
                    q1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    int i6 = 0;
                    while (true) {
                        ArrayList arrayList3 = this.E0;
                        if (i6 >= arrayList3.size()) {
                            break;
                        }
                        View view2 = (View) arrayList3.get(i6);
                        nm.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i6++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof hna) {
                        ((hna) view).b(true, true);
                    } else if (view instanceof yqa) {
                        ((yqa) view).b(i, true, true);
                    } else if (view instanceof kna) {
                        ((kna) view).f(true, true);
                    } else if (view instanceof dna) {
                        ((dna) view).e(true, true);
                    } else if (view instanceof qy2) {
                        ((qy2) view).c(true, true);
                    } else if (view instanceof xqa) {
                        ((xqa) view).j(true, true);
                    }
                    if (!this.r1) {
                        s1(true);
                    }
                    Q0(sparseArrayArr[0]);
                    J1();
                    return true;
                }
            }
        }
        return false;
    }

    public final void U1(int i, int i3) {
        float height;
        spa spaVar = this.b0[0];
        if (s0(spaVar)) {
            td5 td5Var = spaVar.O;
            sd5 sd5Var = td5Var.b;
            kf9 kf9Var = td5Var.a;
            if (td5Var.e == 0 && td5Var.c.g(i3) >= 0 && kf9Var.getWidth() > 0 && kf9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(kf9Var.getHeight(), sd5Var.s0()));
                float height2 = kf9Var.getHeight() - kf9Var.getPaddingBottom();
                float width = kf9Var.getWidth() / 2.0f;
                if (height2 > max) {
                    height = (max + height2) / 2.0f;
                } else {
                    height = kf9Var.getHeight() / 2.0f;
                }
                if (sd5Var.K(height)) {
                    ud5 ud5Var = td5Var.d;
                    if (ud5Var.e == 2) {
                        ud5Var.e = (byte) 3;
                        ud5Var.g = -1;
                        ud5Var.f = -1;
                    }
                    if (td5Var.b(width, height)) {
                        td5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (s0(spaVar)) {
            spaVar.s.x1(i3);
            spaVar.h.e0();
            nm.a4(spaVar.h);
        }
    }

    public final int V(int i) {
        int i3;
        int Z = Z(i) + nm.M(54.0f) + this.S1 + this.T1 + this.e2;
        int i4 = 0;
        if (i == 9) {
            i3 = nm.M(64.0f);
        } else {
            i3 = 0;
        }
        int i5 = Z + i3;
        if (i == 0 || n0(i)) {
            i4 = nm.M(2.0f);
        }
        return i5 + i4;
    }

    public boolean V0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean V1(View view, View view2) {
        if (!t0()) {
            spa[] spaVarArr = this.b0;
            boolean z = false;
            spa spaVar = spaVarArr[0];
            if (spaVar != null) {
                boolean n0 = n0(spaVar.y);
                int[] iArr = this.f1;
                int T = T(n0 ? 1 : 0, iArr[n0 ? 1 : 0], true);
                if (view != null && T == T(n0 ? 1 : 0, T, true)) {
                    view.setEnabled(false);
                    view.animate().alpha(0.5f).start();
                }
                if (iArr[n0 ? 1 : 0] != T) {
                    if (view2 != null && !view2.isEnabled()) {
                        view2.setEnabled(true);
                        view2.animate().alpha(1.0f).start();
                    }
                    if (!n0) {
                        fna.C(T);
                    } else if (Y(spaVarArr[0].y) >= 5 || A0(spaVarArr[0].y)) {
                        fna.G(T);
                    }
                    U1(n0 ? 1 : 0, T);
                }
                if (T != T(n0 ? 1 : 0, T, true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            return null;
        }
        return null;
    }

    public final float W(float f) {
        float f2 = 0.0f;
        if (o0()) {
            return 0.0f;
        }
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[1];
        if (spaVar != null && i0(spaVar.y)) {
            f2 = 0.0f + f;
        }
        spa spaVar2 = spaVarArr[0];
        if (spaVar2 != null && i0(spaVar2.y)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void W0(float f) {
        spa spaVar;
        int i;
        int i3;
        spa spaVar2;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        spa[] spaVarArr = this.b0;
        if (i4 != 0 || spaVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                spaVarArr[0].setTranslationX((-f) * spaVar2.getMeasuredWidth());
                spaVarArr[1].setTranslationX(spaVarArr[0].getMeasuredWidth() - (spaVarArr[0].getMeasuredWidth() * f));
            } else {
                spaVarArr[0].setTranslationX(spaVar.getMeasuredWidth() * f);
                spaVarArr[1].setTranslationX((spaVarArr[0].getMeasuredWidth() * f) - spaVarArr[0].getMeasuredWidth());
            }
            a1(getTabProgress());
            float W = W(f);
            this.g0 = W;
            int i5 = 4;
            if (W != 0.0f && q() && !o0()) {
                i = 0;
            } else {
                i = 4;
            }
            this.i0.setVisibility(i);
            r7 r7Var = this.e0;
            if (r7Var != null && !q()) {
                if (z0()) {
                    i3 = 8;
                } else {
                    i3 = 4;
                }
                setSearchItemVisibility(i3);
                this.f0 = 0.0f;
            } else {
                this.f0 = X(f);
                R1();
            }
            M1(false);
            if (i4 == 0) {
                spa spaVar3 = spaVarArr[0];
                spaVarArr[0] = spaVarArr[1];
                spaVarArr[1] = spaVar3;
                spaVar3.setVisibility(8);
                if (r7Var != null && this.o0 == 2) {
                    if (z0()) {
                        i5 = 8;
                    }
                    setSearchItemVisibility(i5);
                }
                this.o0 = (byte) 0;
                w1();
            }
        }
    }

    public final Boolean W1(View view, View view2) {
        if (!t0()) {
            spa[] spaVarArr = this.b0;
            boolean z = false;
            spa spaVar = spaVarArr[0];
            if (spaVar != null) {
                if (!this.d1 || !n0(spaVar.y)) {
                    boolean n0 = n0(spaVarArr[0].y);
                    int[] iArr = this.f1;
                    int T = T(n0 ? 1 : 0, iArr[n0 ? 1 : 0], false);
                    if (view2 != null && T == T(n0 ? 1 : 0, T, false)) {
                        view2.setEnabled(false);
                        view2.animate().alpha(0.5f).start();
                    }
                    if (iArr[n0 ? 1 : 0] != T) {
                        if (view != null && !view.isEnabled()) {
                            view.setEnabled(true);
                            view.animate().alpha(1.0f).start();
                        }
                        if (!n0) {
                            fna.C(T);
                        } else if (Y(spaVarArr[0].y) >= 5 || A0(spaVarArr[0].y)) {
                            fna.G(T);
                        }
                        U1(n0 ? 1 : 0, T);
                    }
                    if (T != T(n0 ? 1 : 0, T, false)) {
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

    public final float X(float f) {
        float f2 = 0.0f;
        if (o0()) {
            return 0.0f;
        }
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[1];
        if (spaVar != null && w0(spaVar.y) && spaVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        spa spaVar2 = spaVarArr[0];
        if (spaVar2 != null && w0(spaVar2.y) && spaVarArr[0].y != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final int Y(int i) {
        sqa C1;
        wdb wdbVar;
        if (n0(i) && (C1 = C1(i)) != null && (wdbVar = C1.s) != null) {
            return wdbVar.g();
        }
        return 0;
    }

    public final int Z(int i) {
        float f;
        noa noaVar = this.P;
        if (noaVar != null && (A0(i) || i == 8)) {
            f = noaVar.getVisibilityFactor() * nm.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public void Z0() {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        if (!z0() && !o0()) {
            z = false;
        } else {
            z = true;
        }
        qqa qqaVar = this.T.x;
        if (qqaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            qqaVar.b(z4);
        }
        qqa qqaVar2 = this.S.x;
        if (qqaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            qqaVar2.b(z3);
        }
        for (tqa tqaVar : this.b2.values()) {
            hpa hpaVar = tqaVar.c;
            if (hpaVar.s != null) {
                qqa qqaVar3 = hpaVar.x;
                if (z && getClosestTab() == tqaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qqaVar3.b(z2);
            }
        }
        r7 r7Var = this.e0;
        if (r7Var != null) {
            bt1 bt1Var = this.A0;
            if (bt1Var != null && bt1Var.a() && getSelectedTab() == 11) {
                i = 2131745430;
            } else {
                i = 2131745398;
            }
            r7Var.setSearchFieldHint(ki6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public void a1(float f) {
        R0();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.ui));
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.si));
        hashSet.add(Integer.valueOf(aje.ti));
        hashSet.add(Integer.valueOf(aje.E6));
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.kj));
        hashSet.add(Integer.valueOf(aje.ri));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.di));
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.r7));
        hashSet.add(Integer.valueOf(aje.n7));
        hashSet.add(Integer.valueOf(aje.q7));
        hashSet.add(Integer.valueOf(aje.Vd));
        hashSet.add(Integer.valueOf(aje.hd));
    }

    public final void b1(int i, long j, e eVar) {
        new laa(eVar, j, this.f1[1], new wt7(this, j, i, (byte) 2)).show();
    }

    public final float c0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i3 >= spaVarArr.length) {
                break;
            }
            spa spaVar = spaVarArr[i3];
            if (spaVar != null) {
                int i5 = spaVar.y;
                if ((z && i == 8 && A0(i5)) || i5 == i) {
                    i4++;
                    width = spaVarArr[i3].getTranslationX();
                }
            }
            i3++;
        }
        if (i4 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void c1(int i, long j, e eVar) {
        qk.s0(eVar, ki6.M0(2131751521, null), nm.X2(ki6.a0(null, null, 2131744248, getStoriesController().v(i, j))), ki6.M0(2131751521, null), true, new gz1(this, j, i, (byte) 6));
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i3 < spaVarArr.length) {
                spa spaVar = spaVarArr[i3];
                if (spaVar != null) {
                    int i4 = spaVar.y;
                    if ((z && i == 8 && A0(i4)) || i4 == i) {
                        f = (1.0f - Math.abs(spaVarArr[i3].getTranslationX() / getWidth())) + f;
                    }
                }
                i3++;
            } else {
                return f;
            }
        }
    }

    public final void d1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        wie resourceProvider = eVar.getResourceProvider();
        ch chVar = new ch(this, j, i, (byte) 6);
        Pattern pattern = qk.a;
        qk.O(context, eVar, ki6.M0(2131744235, null), ki6.M0(2131744234, null), ki6.M0(2131744233, null), v, 12, ki6.M0(2131745842, null), resourceProvider, chVar);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uqa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zoa zoaVar = this.z0;
        if (zoaVar != null) {
            canvas.save();
            canvas.translate(zoaVar.getX(), zoaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        ra1 ra1Var = this.I0;
        if (ra1Var != null) {
            int i = ra1Var.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(ra1Var.getX(), ra1Var.getY());
                ra1Var.setDrawOverlay(true);
                ra1Var.draw(canvas);
                ra1Var.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof spa) && this.V1 < this.T1) {
            canvas.save();
            canvas.clipRect(0, -this.V1, getWidth(), getHeight() + this.U1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.I0 && this.G0 == null) {
            canvas.save();
            spa[] spaVarArr = this.b0;
            float top = spaVarArr[0].getTop();
            noa noaVar = this.P;
            if (noaVar != null && ((i = spaVarArr[0].y) == 8 || A0(i))) {
                top -= noaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + nm.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final int e0(int i) {
        wie wieVar = this.u1;
        if (wieVar != null) {
            return wieVar.h(i);
        }
        return aje.v0(null, i, false);
    }

    public final void e1(int i, boolean z) {
        spa[] spaVarArr = this.b0;
        if (spaVarArr[0].y == i) {
            return;
        }
        spa spaVar = spaVarArr[1];
        spaVar.y = i;
        spaVar.setVisibility(0);
        k0();
        E1(true);
        this.a1 = z;
        Z0();
        m(!w0(i));
        M1(true);
    }

    public final void f(View view) {
        spa[] spaVarArr = this.b0;
        addView(view, Math.max(indexOfChild(spaVarArr[0]), indexOfChild(spaVarArr[1])) + 1, nqh.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final void f1(String str) {
        boolean I3 = nm.I3(str);
        e eVar = this.k1;
        if (I3) {
            qk.n0(eVar, str, true, true);
        } else {
            e21.u(eVar.getParentActivity(), str);
        }
    }

    public final SpannableStringBuilder g() {
        if (this.N1 == null) {
            this.N1 = new SpannableStringBuilder();
            boolean p0 = p0();
            SpannableStringBuilder spannableStringBuilder = this.N1;
            if (p0) {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131746266, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new so2(2131231152, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) ki6.M0(2131744262, null));
            }
        }
        return this.N1;
    }

    public final boolean g0() {
        if (this.k1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public int g1() {
        return -1;
    }

    public SparseArray<xa7> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        spa spaVar;
        spa spaVar2;
        boolean z;
        boolean z2;
        wdb wdbVar;
        wdb wdbVar2;
        float f = 1.0f;
        spa[] spaVarArr = this.b0;
        if (spaVarArr != null && (spaVar = spaVarArr[0]) != null && (spaVar2 = spaVarArr[1]) != null && spaVar.r != null && spaVar2.r != null) {
            int i = spaVar.y;
            int i3 = spaVar2.y;
            if (!A0(i) && i != 8) {
                z = false;
            } else {
                z = true;
            }
            if (!A0(i3) && i3 != 8) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z || z2) {
                float visibilityFactor = 1.0f - spaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - spaVarArr[1].r.getVisibilityFactor();
                sqa C1 = C1(spaVarArr[0].y);
                if (i == 8 || (C1 != null && (wdbVar2 = C1.s) != null && wdbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                sqa C12 = C1(i3);
                if (i3 != 8 && (C12 == null || (wdbVar = C12.s) == null || wdbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return nm.V1(visibilityFactor, f, Math.abs(spaVarArr[0].getTranslationX() / spaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[1];
        if (spaVar != null && spaVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return spaVarArr[1].y;
            }
            if (Math.abs(spaVarArr[1].getTranslationX()) < spaVarArr[1].getMeasuredWidth() / 2.0f) {
                return spaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public kf9 getCurrentListView() {
        gpa gpaVar;
        spa spaVar = this.b0[0];
        int i = spaVar.y;
        if (i == 13) {
            return this.N.getCurrentListView();
        }
        if (i == 14) {
            return this.O.getCurrentListView();
        }
        if (i == 12 && (gpaVar = this.M) != null) {
            return gpaVar.a.E0;
        }
        return spaVar.h;
    }

    public int getInitialTab() {
        return 0;
    }

    public int getPhotosVideosTypeFilter() {
        return this.i1[0].q;
    }

    public TextView getSaveItem() {
        return this.h0;
    }

    public r7 getSearchItem() {
        return this.e0;
    }

    public sa9 getSearchOptionsItem() {
        return this.j0;
    }

    public int getSectionContentAboveTop() {
        if (this.R1) {
            return Math.min(this.V1, this.T1);
        }
        return 0;
    }

    public int getSelectedTab() {
        int currentTabId = this.z0.getCurrentTabId();
        noa noaVar = this.P;
        if (noaVar != null && currentTabId == 8) {
            int currentAlbumId = noaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return A1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public uac getStoriesArea() {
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
            spa[] spaVarArr = this.b0;
            if (i < spaVarArr.length) {
                spa spaVar = spaVarArr[i];
                if (spaVar != null) {
                    f = ((1.0f - Math.abs(spaVar.getTranslationX() / getWidth())) * spaVar.y) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        arrayList.add(new eke(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.t6));
        int i = aje.t8;
        arrayList.add(new eke(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        r7 r7Var = this.l0;
        if (r7Var != null) {
            arrayList.add(new eke(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        }
        r7 r7Var2 = this.k0;
        if (r7Var2 != null) {
            arrayList.add(new eke(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = aje.s8;
        ImageView imageView = this.t0;
        arrayList.add(new eke(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (dke) null, i3));
        arrayList.add(new eke(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        arrayList.add(new eke(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (dke) null, aje.pi));
        zoa zoaVar = this.z0;
        arrayList.add(new eke(zoaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.oi));
        arrayList.add(new eke(zoaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.ni));
        arrayList.add(new eke(zoaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.qi));
        ra1 ra1Var = this.I0;
        if (ra1Var != null) {
            arrayList.add(new eke(ra1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dke) null, aje.p7));
            arrayList.add(new eke(ra1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (dke) null, aje.o7));
            arrayList.add(new eke(ra1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (dke) null, aje.s7));
            arrayList.add(new eke(ra1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (dke) null, aje.u7));
        }
        final int i4 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i4 < spaVarArr.length) {
                dke dkeVar = new dke() {
                    @Override
                    public final void b() {
                        spa[] spaVarArr2 = uqa.this.b0;
                        int i5 = i4;
                        roa roaVar = spaVarArr2[i5].h;
                        if (roaVar != null) {
                            int childCount = roaVar.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                View childAt = spaVarArr2[i5].h.getChildAt(i6);
                                if (childAt instanceof yqa) {
                                    yqa yqaVar = (yqa) childAt;
                                    for (int i7 = 0; i7 < 6; i7++) {
                                        yqaVar.a[i7].e.invalidate();
                                    }
                                } else if (childAt instanceof t39) {
                                    ((t39) childAt).x(0);
                                } else if (childAt instanceof y5f) {
                                    ((y5f) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new eke(spaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
                arrayList.add(new eke(spaVarArr[i4].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.c6));
                arrayList.add(new eke(spaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
                int i5 = aje.b6;
                arrayList.add(new eke(spaVarArr[i4].h, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, i5));
                arrayList.add(new eke(spaVarArr[i4].h, 0, new Class[]{y5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, dkeVar, aje.h6));
                arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.I7));
                arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.J7));
                arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.K7));
                arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.L7));
                arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.M7));
                arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.N7));
                arrayList.add(new eke((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dkeVar, aje.O7));
                int i6 = aje.c7;
                arrayList.add(new eke(spaVarArr[i4].h, 8192, new Class[]{hna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i6));
                int i7 = aje.e7;
                arrayList.add(new eke(spaVarArr[i4].h, 16384, new Class[]{hna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i7));
                arrayList.add(new eke(spaVarArr[i4].h, 8, new Class[]{hna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dke) null, aje.ij));
                arrayList.add(new eke(spaVarArr[i4].h, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, i5));
                arrayList.add(new eke(spaVarArr[i4].h, 8192, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i6));
                arrayList.add(new eke(spaVarArr[i4].h, 16384, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i7));
                arrayList.add(new eke(spaVarArr[i4].h, 8192, new Class[]{kna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i6));
                arrayList.add(new eke(spaVarArr[i4].h, 16384, new Class[]{kna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i7));
                arrayList.add(new eke(spaVarArr[i4].h, 8192, new Class[]{yqa.class}, (Paint) null, (Drawable[]) null, dkeVar, i6));
                arrayList.add(new eke(spaVarArr[i4].h, 16384, new Class[]{yqa.class}, (Paint) null, (Drawable[]) null, dkeVar, i7));
                arrayList.add(new eke(spaVarArr[i4].h, 0, new Class[]{qy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (dke) null, aje.ui));
                arrayList.add(new eke(spaVarArr[i4].h, 8192, new Class[]{qy2.class}, (Paint) null, (Drawable[]) null, dkeVar, i6));
                arrayList.add(new eke(spaVarArr[i4].h, 16384, new Class[]{qy2.class}, (Paint) null, (Drawable[]) null, dkeVar, i7));
                arrayList.add(new eke(spaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (dke) null, aje.V6));
                arrayList.add(new eke(spaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
                arrayList.add(new eke(spaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.s6));
                i4++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(vpa vpaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = n6f.p(gj7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)));
        } else {
            K = pe2.K(gj7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        ss6.x(sb, gj7.w1(eVar.getCurrentAccount()).S2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        vpaVar.N0(2131231770, new xna(this, sb2, eVar, (byte) 0), ki6.M0(2131744241, null), false, true);
    }

    public final boolean h0() {
        SparseArray[] sparseArrayArr;
        xa7 xa7Var;
        TLRPC.Message message;
        boolean z = false;
        for (int i = 1; i >= 0; i--) {
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (true) {
                sparseArrayArr = this.S0;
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
                if (num.intValue() > 0 && (xa7Var = (xa7) sparseArrayArr[i].get(num.intValue())) != null && (message = xa7Var.k) != null && message.noforwards) {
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

    public final void h1(ArrayList arrayList, boolean z) {
        boolean z2;
        boolean z3;
        hpa hpaVar = this.S;
        if (hpaVar != null && hpaVar.s != null) {
            e eVar = this.k1;
            if (z && arrayList.size() > eVar.getMessagesController().r4.F2.f()) {
                h50.w(ki6.G(eVar.getMessagesController().r4.F2.f(), "StoriesPinLimit", new Object[0]), u41.b0(eVar), 2131623982, 36);
                return;
            }
            wdb wdbVar = hpaVar.s;
            int i = wdbVar.c;
            ArrayList arrayList2 = wdbVar.g;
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
            if (arrayList3.size() > gj7.w1(i).r4.F2.f()) {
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
                    wdbVar.d(true);
                    bbe bbeVar = new bbe();
                    bbeVar.id.addAll(arrayList2);
                    bbeVar.peer = gj7.w1(i).n1(wdbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(bbeVar, new ag1((byte) 13));
                }
                z4 = z2;
            }
            if (z4) {
                h50.w(ki6.G(eVar.getMessagesController().r4.F2.f(), "StoriesPinLimit", new Object[0]), u41.b0(eVar), 2131623982, 36);
            } else if (z) {
                u41.b0(eVar).I(2131624071, nm.X2(ki6.G(arrayList.size(), "StoriesPinned", new Object[0])), ki6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                h50.w(ki6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), u41.b0(eVar), 2131624077, 36);
            }
        }
    }

    public final void i(vpa vpaVar) {
        float f;
        final View[] viewArr = {vpaVar.N0(2131232453, new Runnable(this) {
            public final uqa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                uqa uqaVar = this.b;
                switch (b) {
                    case 0:
                        uqaVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        uqaVar.W1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ki6.M0(2131748289, null), false, false), vpaVar.N0(2131232454, new Runnable(this) {
            public final uqa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                uqa uqaVar = this.b;
                switch (b) {
                    case 0:
                        uqaVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        uqaVar.W1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, ki6.M0(2131748288, null), false, false)};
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

    public final boolean i0(int i) {
        if (i != 0) {
            if (((i != 8 && !A0(i)) || !TextUtils.isEmpty(getStoriesHashtag())) && i != 9 && i != 11 && i != 13) {
                if (i != 14 || this.O == null) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean i1(MotionEvent motionEvent, boolean z) {
        int i;
        spa spaVar;
        koa koaVar;
        int i3;
        int i4;
        int closestTab = getClosestTab();
        zoa zoaVar = this.z0;
        SparseIntArray sparseIntArray = zoaVar.S;
        int i5 = zoaVar.n;
        int i6 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i7 = sparseIntArray.get(i5 + i, -1);
        noa noaVar = this.P;
        if (noaVar != null) {
            if (!A0(closestTab) && closestTab != 8) {
                if (A0(i7) || i7 == 8) {
                    i6 = noaVar.getCurrentAlbumId();
                }
            } else {
                sff sffVar = noaVar.b;
                SparseIntArray sparseIntArray2 = sffVar.f0;
                int i8 = sffVar.J;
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
                i7 = A1(i6).a;
            }
        }
        if (i7 >= 0) {
            if (this.e0 != null && !q()) {
                if (z0()) {
                    i3 = 8;
                } else {
                    i3 = 4;
                }
                setSearchItemVisibility(i3);
                this.f0 = 0.0f;
            } else {
                this.f0 = X(0.0f);
                Q1(0.0f);
            }
            if ((!this.M0 || getSelectedTab() != 11) && (!p() || !this.r1 || (getClosestTab() != 8 && !A0(getClosestTab())))) {
                spa[] spaVarArr = this.b0;
                spa spaVar2 = spaVarArr[0];
                if (spaVar2 != null && spaVar2.y == 13 && (koaVar = this.N) != null) {
                    qs0 qs0Var = koaVar.n;
                    if (!z) {
                    }
                }
                spa spaVar3 = spaVarArr[0];
                loa loaVar = this.O;
                if (spaVar3 != null && spaVar3.y == 14 && loaVar != null) {
                    qs0 qs0Var2 = loaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (spaVar = spaVarArr[0]) == null || spaVar.y != 13) && ((loaVar == null || !loaVar.h()) && (noaVar == null || !noaVar.f))) {
                    M1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    k0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    zoaVar.setEnabled(false);
                    spa spaVar4 = spaVarArr[1];
                    spaVar4.y = i7;
                    spaVar4.setVisibility(0);
                    this.a1 = z;
                    E1(true);
                    if (z) {
                        spaVarArr[1].setTranslationX(spaVarArr[0].getMeasuredWidth());
                    } else {
                        spaVarArr[1].setTranslationX(-spaVarArr[0].getMeasuredWidth());
                    }
                    a1(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void j(roa roaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = roaVar.getChildCount();
        kp4 kp4Var = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = roaVar.getChildAt(i3);
            if (childAt instanceof kp4) {
                kp4Var = childAt;
            }
        }
        if (kp4Var != null) {
            roaVar.removeView(kp4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new dpa(this, roaVar, sparseBooleanArray, kp4Var, i));
    }

    public final boolean j0() {
        ArrayList arrayList;
        loa loaVar = this.O;
        if (loaVar != null && loaVar.h()) {
            return loaVar.g();
        }
        noa noaVar = this.P;
        if (noaVar != null && noaVar.f) {
            if (!noaVar.a()) {
                sqa reorderingAlbumAdapter = getReorderingAlbumAdapter();
                if (reorderingAlbumAdapter != null && (arrayList = this.y1) != null && !arrayList.equals(reorderingAlbumAdapter.P())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void k(xi3 xi3Var) {
        int i;
        e eVar = this.k1;
        if (eVar != null && eVar.getMessagesController().S1().J(xi3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            qkb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = xi3Var.getDialogId();
            leb a = leb.a((kf9) xi3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                i = nm.M(68.0f);
            } else {
                i = 0;
            }
            a.s += i;
            orCreateStoryViewer.H(context, dialogId, a);
        }
    }

    public final void k0() {
        nm.r(this.D0);
        om1 om1Var = this.B0;
        if (om1Var.getTag() == null) {
            return;
        }
        om1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(om1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(om1Var, View.TRANSLATION_Y, (-nm.M(48.0f)) + this.F0));
        this.C0.setInterpolator(h63.g);
        this.C0.addListener(new apa(this, (byte) 0));
        this.C0.start();
    }

    public final void k1(of9 of9Var) {
        if (of9Var instanceof pqa) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (of9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            eqa eqaVar = this.y;
            if (of9Var == eqaVar) {
                eqaVar.r = null;
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return false;
    }

    public final void m(boolean z) {
        int i;
        sa9 sa9Var = this.j0;
        if (sa9Var != null && this.M1 != z) {
            this.M1 = z;
            if (!z && sa9Var.getAnimatedDrawable().e0 < 20) {
                sa9Var.getAnimatedDrawable().L(0);
            } else {
                pa9 animatedDrawable = sa9Var.getAnimatedDrawable();
                if (this.M1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            sa9Var.getAnimatedDrawable().start();
        }
    }

    public boolean m0() {
        return !(this instanceof fl5);
    }

    public final void m1(int i) {
        zoa zoaVar;
        if (!this.C1 && (zoaVar = this.z0) != null) {
            this.R0 = true;
            zoaVar.h(null, i, zoaVar.T.get(i));
        }
    }

    public final void n() {
        int i = this.S1;
        int i3 = this.e2;
        r1((nm.M(6.666f) + i) - m2, this.G0);
        int i4 = i + i3;
        r1(i4, this.z0);
        r1(i4, this.s0);
        r1(nm.M(52.0f) + i + i3, this.B0);
        r1(nm.M(4.0f) + i + i3, this.A0);
        r1(nm.M(48.0f) + i + i3, this.P);
        if (this.a2 != i3) {
            this.a2 = i3;
            Runnable runnable = this.Z1;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void n1(float f, int i) {
        int i3;
        zoa zoaVar = this.z0;
        if (zoaVar != null) {
            if (A0(i)) {
                i3 = 8;
            } else {
                i3 = i;
            }
            zoaVar.j(f, i3);
        }
        noa noaVar = this.P;
        if (noaVar != null) {
            sff sffVar = noaVar.b;
            if (A0(i)) {
                sffVar.h(f, z1(i));
            } else if (i == 8) {
                sffVar.h(f, 0);
            }
        }
    }

    public boolean o0() {
        return false;
    }

    public final void o1(ArrayList arrayList, vub vubVar) {
        int i = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i < spaVarArr.length) {
                spa spaVar = spaVarArr[i];
                if (spaVar.y != 7 || spaVar.h.getAdapter() == null || spaVarArr[i].h.getAdapter().b() == 0 || this.k1.getMessagesController().S1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.d == 0) {
                    jpa jpaVar = this.Q;
                    jpaVar.d = vubVar;
                    jpaVar.e = arrayList;
                }
                T1(true);
                for (int i3 = 0; i3 < spaVarArr.length; i3++) {
                    spa spaVar2 = spaVarArr[i3];
                    if (spaVar2.y == 7 && spaVar2.h.getAdapter() != null) {
                        nm.t2(spaVarArr[i3].h);
                    }
                }
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i < spaVarArr.length) {
                roa roaVar = spaVarArr[i].h;
                if (roaVar != null) {
                    roaVar.getViewTreeObserver().addOnPreDrawListener(new epa(this, i, (byte) 0));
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
        uqa uqaVar;
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i);
        mpa mpaVar = this.s1;
        int i7 = 0;
        if (mpaVar.f() != null) {
            i4 = mpaVar.f().getHeight();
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
                if (childAt instanceof spa) {
                    uqaVar = this;
                    i5 = i;
                    uqaVar.measureChildWithMargins(childAt, i5, 0, View.MeasureSpec.makeMeasureSpec(i4, 1073741824), 0);
                    roa roaVar = ((spa) childAt).h;
                    roaVar.setPadding(roaVar.getPaddingLeft(), roaVar.i3, roaVar.getPaddingRight(), roaVar.j3);
                } else {
                    uqaVar = this;
                    i5 = i;
                    i6 = i3;
                    uqaVar.measureChildWithMargins(childAt, i5, 0, i6, 0);
                    i7++;
                    this = uqaVar;
                    i = i5;
                    i3 = i6;
                }
            } else {
                uqaVar = this;
                i5 = i;
            }
            i6 = i3;
            i7++;
            this = uqaVar;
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
        if (!this.C1) {
            e eVar = this.k1;
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).i() && !D() && !t0()) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.q1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.q1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    ym5 ym5Var = this.t1;
                    if (ym5Var != null) {
                        ym5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.m1 && !this.n1) {
                    if (motionEvent.getY() >= nm.M(90.0f) + this.S1) {
                        this.l1 = motionEvent.getPointerId(0);
                        this.n1 = true;
                        this.o1 = (int) motionEvent.getX();
                        this.p1 = (int) motionEvent.getY();
                        this.q1.clear();
                        return this.m1;
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.l1) {
                    int x = (int) (motionEvent.getX() - this.o1);
                    int abs = Math.abs(((int) motionEvent.getY()) - this.p1);
                    boolean z3 = this.m1;
                    spa[] spaVarArr = this.b0;
                    if (z3 && (!this.a1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!i1(motionEvent, z)) {
                            this.n1 = true;
                            this.m1 = false;
                            spaVarArr[0].setTranslationX(0.0f);
                            spa spaVar = spaVarArr[1];
                            if (this.a1) {
                                i3 = spaVarArr[0].getMeasuredWidth();
                            } else {
                                i3 = -spaVarArr[0].getMeasuredWidth();
                            }
                            spaVar.setTranslationX(i3);
                            n1(0.0f, spaVarArr[1].y);
                            a1(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= nm.d1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            i1(motionEvent, z2);
                        }
                    } else if (this.m1) {
                        spaVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            spaVarArr[1].setTranslationX(spaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            spaVarArr[1].setTranslationX(x - spaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / spaVarArr[0].getMeasuredWidth();
                        if (!q()) {
                            this.f0 = 0.0f;
                        } else {
                            this.f0 = X(abs2);
                            Q1(abs2);
                            float W = W(abs2);
                            this.g0 = W;
                            if (W != 0.0f && q() && !o0()) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                            this.i0.setVisibility(i);
                        }
                        M1(false);
                        n1(abs2, spaVarArr[1].y);
                        a1(getTabProgress());
                        Z0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.l1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    y1(motionEvent);
                }
                return this.m1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean p0 = p0();
        long j = this.c1;
        e eVar = this.k1;
        if (p0) {
            qzc b2 = gj7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
            if (b2 == null || !b2.bot || !b2.bot_can_edit) {
                return false;
            }
            return true;
        } else if (!z0()) {
            if (eVar == null || !eVar.getMessagesController().S1().g(j)) {
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public final boolean p0() {
        qzc b2;
        long j = this.c1;
        if (j > 0 && (b2 = gj7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot) {
            return true;
        }
        return false;
    }

    public final void p1(int i, int i3, int i4, int i5) {
        spa[] spaVarArr;
        boolean z;
        boolean z2 = true;
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        loa loaVar = this.O;
        if (loaVar != null) {
            if (loaVar.Q != i3 || loaVar.R != i4) {
                loaVar.Q = i3;
                loaVar.R = i4;
                if (i3 == 0 && i4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                loaVar.setClipChildren(z);
                loaVar.h.setClipChildren((i3 == 0 && i4 == 0) ? false : false);
                loaVar.q();
            }
            K1();
        }
        for (spa spaVar : this.b0) {
            if (spaVar != null) {
                spaVar.setClipChildren(false);
                N1(spaVar);
                setPageOverscan(spaVar.h);
                int paddingTop = spaVar.h.getPaddingTop();
                roa roaVar = spaVar.h;
                int paddingLeft = roaVar.getPaddingLeft();
                roa roaVar2 = spaVar.h;
                int V = V(spaVar.y);
                roaVar2.k3 = V;
                int paddingRight = spaVar.h.getPaddingRight();
                roa roaVar3 = spaVar.h;
                int U = U(z0());
                roaVar3.l3 = U;
                roaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - spaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    nm.K(spaVar.h, new qna(spaVar, paddingTop2, (byte) 0));
                }
                spaVar.r.setPadding(0, i, 0, i5);
                gpa gpaVar = this.M;
                if (gpaVar != null && gpaVar.getParent() == spaVar) {
                    r1(nm.M(56.0f) + i, gpaVar);
                }
                koa koaVar = this.N;
                if (koaVar != null && koaVar.getParent() == spaVar) {
                    r1(i, koaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public boolean q() {
        return !(this instanceof fl5);
    }

    public final boolean q0() {
        e eVar;
        if (this.W0 != null && (eVar = this.k1) != null) {
            return pe2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
        }
        return false;
    }

    public final void q1(int i, boolean z) {
        this.r0.a(i, z);
        mta mtaVar = this.f;
        if (mtaVar != null) {
            mtaVar.Z(i, z);
        }
    }

    public final boolean r0() {
        if (!v0()) {
            int closestTab = getClosestTab();
            if (p() && this.r1) {
                if (closestTab == 8 || closestTab == 13 || A0(closestTab)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean s() {
        spa spaVar;
        spa[] spaVarArr = this.b0;
        if (spaVarArr != null && (spaVar = spaVarArr[0]) != null) {
            boolean n0 = n0(spaVar.y);
            int i = this.f1[n0 ? 1 : 0];
            if (i != T(n0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public void s1(boolean z) {
        float f;
        if (this.r1 != z) {
            this.r1 = z;
            X0();
            mta mtaVar = this.f;
            if (mtaVar != null) {
                if (z) {
                    S1();
                    mtaVar.h0();
                } else {
                    mtaVar.M();
                }
                B(true, true);
                return;
            }
            AnimatorSet animatorSet = this.E1;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            LinearLayout linearLayout = this.s0;
            if (z) {
                linearLayout.setVisibility(0);
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.E1 = animatorSet2;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(linearLayout, View.ALPHA, f));
            this.E1.setDuration(180L);
            this.E1.addListener(new bpa(this, z, (byte) 0));
            this.E1.start();
            if (z) {
                S1();
            }
        }
    }

    public void setChatInfo(vub vubVar) {
        boolean z;
        int i;
        vub vubVar2 = this.W0;
        if (vubVar2 != null && vubVar2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.W0 = vubVar;
        if (vubVar != null) {
            long j = vubVar.migrated_from_chat_id;
            if (j != 0 && this.V0 == 0) {
                this.V0 = -j;
                int i3 = 0;
                while (true) {
                    kqa[] kqaVarArr = this.i1;
                    if (i3 >= kqaVarArr.length) {
                        break;
                    }
                    if (kqaVarArr[i3].b[1].size() == 0) {
                        kqa kqaVar = kqaVarArr[i3];
                        kqaVar.j[1] = this.W0.migrated_from_max_id;
                        kqaVar.i[1] = false;
                    }
                    i3++;
                }
            }
        }
        vub vubVar3 = this.W0;
        if (vubVar3 != null && z != vubVar3.stories_pinned_available) {
            zoa zoaVar = this.z0;
            if (zoaVar != null) {
                if (o0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                zoaVar.setInitialTabId(i);
            }
            T1(true);
            E1(false);
        }
    }

    public void setCommonGroupsCount(int i) {
        if (this.d == 0) {
            this.O0[6] = i;
        }
        T1(true);
        z();
    }

    public void setForwardRestrictedHint(ym5 ym5Var) {
        this.t1 = ym5Var;
    }

    public void setMergeDialogId(long j) {
        this.V0 = j;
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
        T1(true);
        z();
        if (this.Q0 != -1) {
            int[] iArr3 = this.j1.a;
            if (iArr3[0] >= 0 && iArr3[1] >= 0) {
                zoa zoaVar = this.z0;
                int currentTabId = zoaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && q0() && currentTabId != zoaVar.getFirstTabId()) {
                    int firstTabId = zoaVar.getFirstTabId();
                    zoaVar.setInitialTabId(firstTabId);
                    this.b0[0].y = firstTabId;
                    E1(false);
                }
                this.Q0 = -1;
            }
        }
        if (iArr2[0] >= 0) {
            N0(false);
        }
    }

    public void setOnTopPanelShiftChanged(Runnable runnable) {
        this.Z1 = runnable;
    }

    @Override
    public final void setPadding(int i, int i3, int i4, int i5) {
        this.B1 = i3;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i7 >= spaVarArr.length) {
                break;
            }
            spaVarArr[i7].setTranslationY(this.B1);
            i7++;
        }
        cn3 cn3Var = this.G0;
        if (cn3Var != null) {
            if (cn3Var != null) {
                cn3Var.setTranslationY(this.B1);
            }
        } else {
            ra1 ra1Var = this.I0;
            if (ra1Var != null) {
                ra1Var.setTranslationY(nm.M(48.0f) + i3);
            }
        }
        this.F0 = i3;
        om1 om1Var = this.B0;
        if (om1Var.getTag() == null) {
            i6 = -nm.M(48.0f);
        }
        om1Var.setTranslationY(i6 + this.F0);
    }

    public void setPagesGlassEngine(c65 c65Var) {
        spa[] spaVarArr;
        this.W1 = c65Var;
        loa loaVar = this.O;
        if (loaVar != null) {
            loaVar.setGlassEngine(c65Var);
        }
        for (spa spaVar : this.b0) {
            if (spaVar != null) {
                spaVar.h.setCaptureSectionsDecoratorAllowed(true);
                c65Var.b(spaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            spa[] spaVarArr = this.b0;
            if (spaVarArr != null) {
                for (spa spaVar : spaVarArr) {
                    if (spaVar != null) {
                        roa roaVar = spaVar.h;
                        int paddingLeft = roaVar.getPaddingLeft();
                        roa roaVar2 = spaVar.h;
                        int i3 = roaVar2.i3;
                        int paddingRight = roaVar2.getPaddingRight();
                        roa roaVar3 = spaVar.h;
                        int U = U(z0());
                        roaVar3.l3 = U;
                        roaVar.setPadding(paddingLeft, i3, paddingRight, U);
                    }
                }
            }
        }
    }

    public void setPagesVisibleOverscanTop(int i) {
        if (this.V1 != i) {
            this.V1 = i;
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
                spa[] spaVarArr = this.b0;
                if (i < spaVarArr.length) {
                    I1(spaVarArr[i], true);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUserInfo(rzc rzcVar) {
        boolean z;
        rzc rzcVar2 = this.X0;
        if (rzcVar2 != null && rzcVar2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.X0 = rzcVar;
        T1(true);
        if (rzcVar != null && z != rzcVar.stories_pinned_available) {
            m1(8);
        }
    }

    public void setVisibleHeight(int i) {
        boolean z;
        int i3;
        float f;
        int M;
        this.D1 = i;
        int i4 = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i4 >= spaVarArr.length) {
                break;
            }
            o42 o42Var = spaVarArr[i4].r;
            int measuredHeight = getMeasuredHeight();
            spa spaVar = spaVarArr[i4];
            o42 o42Var2 = spaVar.r;
            int i5 = spaVar.y;
            if (i5 != 8 && !A0(i5)) {
                z = false;
            } else {
                z = true;
            }
            int M2 = nm.M(48.0f) + this.S1;
            if (z) {
                i3 = nm.M(42.0f);
            } else {
                i3 = 0;
            }
            int M3 = nm.M(12.0f) + M2 + i3;
            if (o42Var2.a.getMeasuredHeight() > 0) {
                M = o42Var2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = nm.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, nm.M(30.0f) + (((M3 << 1) + M) - (o42Var2.getPaddingTop() - o42Var2.getPaddingBottom()))))) / 2.0f;
            o42Var.setTranslationY(f2);
            spaVarArr[i4].n.setTranslationY(-f2);
            i4++;
        }
        koa koaVar = this.N;
        if (koaVar != null) {
            koaVar.setVisibleHeight(i);
        }
        loa loaVar = this.O;
        if (loaVar != null) {
            loaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        spa spaVar;
        spa[] spaVarArr = this.b0;
        if (spaVarArr != null && (spaVar = spaVarArr[0]) != null && (!this.d1 || !n0(spaVar.y))) {
            boolean n0 = n0(spaVarArr[0].y);
            int i = this.f1[n0 ? 1 : 0];
            if (i != T(n0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        spa[] spaVarArr = this.b0;
        if (spaVarArr == null) {
            return false;
        }
        for (spa spaVar : spaVarArr) {
            if (spaVar != null && spaVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final boolean u0() {
        spa[] spaVarArr = this.b0;
        spa spaVar = spaVarArr[0];
        if (spaVar == null || spaVar.h.getFastScroll() == null || !spaVarArr[0].h.getFastScroll().n) {
            return false;
        }
        return true;
    }

    public final void u1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uqa.u1(int, boolean):void");
    }

    @Override
    public final void updateColors() {
        spa[] spaVarArr;
        try {
            this.v1.a(e0(aje.X5));
            ff0 ff0Var = this.u0;
            if (ff0Var != null) {
                ff0Var.a(e0(aje.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(aje.s8));
            }
            G1();
            invalidate();
            for (spa spaVar : this.b0) {
                if (spaVar != null && spaVar.P) {
                    spaVar.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final boolean v0() {
        loa loaVar = this.O;
        if (loaVar == null || !loaVar.h()) {
            noa noaVar = this.P;
            if (noaVar != null && noaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void v1(int i) {
        int z1 = z1(getClosestTab());
        noa noaVar = this.P;
        if (z1 != i) {
            if (noaVar != null) {
                noaVar.b.f(i, noaVar.d.i(i));
                return;
            }
            return;
        }
        noaVar.setReorderingAlbums(true);
        tqa A1 = A1(i);
        hpa hpaVar = A1.c;
        spa R = R(A1.a);
        if (R == null) {
            return;
        }
        roa roaVar = R.h;
        for (int i3 = 0; i3 < roaVar.getChildCount(); i3++) {
            View childAt = roaVar.getChildAt(i3);
            if (childAt instanceof xqa) {
                ((xqa) childAt).l(true, true);
            }
        }
        if (hpaVar != null) {
            if (!hpaVar.y) {
                hpaVar.y = true;
            }
            this.y1 = hpaVar.P();
        }
        M1(true);
    }

    public final void w() {
        td5 td5Var;
        View[] viewPages;
        koa koaVar = this.N;
        if (koaVar != null && (viewPages = koaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof bt0) {
                    ((bt0) view).h.c();
                }
            }
        }
        spa[] spaVarArr = this.b0;
        if (spaVarArr != null) {
            for (spa spaVar : spaVarArr) {
                if (spaVar != null && (td5Var = spaVar.O) != null) {
                    td5Var.c();
                }
            }
        }
    }

    public final boolean w0(int i) {
        if (i == 7) {
            return this.s1.f0();
        }
        if (!x0() && i != 0 && !n0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void w1() {
        int i = 0;
        while (true) {
            spa[] spaVarArr = this.b0;
            if (i < spaVarArr.length) {
                int childCount = spaVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = spaVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof qy2) {
                        ImageReceiver photoImage = ((qy2) childAt).getPhotoImage();
                        if (i == 0) {
                            photoImage.x0 = true;
                            photoImage.u0(false);
                        } else {
                            photoImage.x0 = false;
                            photoImage.v0();
                        }
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        spa[] spaVarArr;
        kf9 kf9Var;
        koa koaVar;
        gpa gpaVar;
        loa loaVar;
        View[] viewPages;
        for (spa spaVar : this.b0) {
            if (spaVar != null && spaVar.getVisibility() == 0) {
                if (spaVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (wff.c(spaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        spaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (spaVar.y == 14 && (loaVar = this.O) != null && loaVar.getParent() == spaVar) {
                    for (View view : loaVar.h.getViewPages()) {
                        if ((view instanceof q29) && view.getVisibility() == 0) {
                            xa xaVar = ((q29) view).f;
                            vm0.a(xaVar, canvas, rectF, xaVar, viewGroup);
                        }
                    }
                } else {
                    if (spaVar.y == 12 && (gpaVar = this.M) != null && gpaVar.getParent() == spaVar) {
                        kf9Var = gpaVar.a.E0;
                    } else if (spaVar.y == 13 && (koaVar = this.N) != null && koaVar.getParent() == spaVar) {
                        kf9Var = koaVar.getCurrentListView();
                    } else {
                        kf9Var = spaVar.h;
                    }
                    if (kf9Var != null && kf9Var.getVisibility() == 0) {
                        vm0.a(kf9Var, canvas, rectF, kf9Var, viewGroup);
                    }
                }
            }
        }
    }

    public boolean x0() {
        if (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) {
            return false;
        }
        return true;
    }

    public final void x1(boolean z) {
        boolean z2;
        tqa A1 = A1(z1(getClosestTab()));
        hpa hpaVar = A1.c;
        if (hpaVar != null && hpaVar.s != null) {
            ArrayList P = hpaVar.P();
            ArrayList arrayList = this.y1;
            if (arrayList != null && !arrayList.equals(P)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (this.y1 == null || z2) {
                    hpaVar.s.C(P, true);
                }
            } else if (z2) {
                hpaVar.s.C(this.y1, false);
                hpaVar.f();
            }
        }
        this.y1 = null;
        noa noaVar = this.P;
        if (z) {
            noaVar.setReorderingAlbums(false);
        } else {
            noaVar.d(false, false);
        }
        spa R = R(A1.a);
        if (R != null) {
            roa roaVar = R.h;
            for (int i = 0; i < roaVar.getChildCount(); i++) {
                View childAt = roaVar.getChildAt(i);
                if (childAt instanceof xqa) {
                    ((xqa) childAt).l(false, true);
                }
            }
        }
        if (hpaVar != null && hpaVar.y) {
            hpaVar.y = false;
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uqa.y():void");
    }

    public boolean y0() {
        return false;
    }

    public final void y1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float measuredWidth;
        spa spaVar;
        spa spaVar2;
        int measuredWidth2;
        spa spaVar3;
        spa spaVar4;
        boolean z2;
        VelocityTracker velocityTracker = this.q1;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, this.J0);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.q1.getXVelocity();
                f2 = this.q1.getYVelocity();
                if (!this.m1 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i1(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.m1) {
                spa[] spaVarArr = this.b0;
                float x = spaVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                if (Math.abs(x) < spaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.b1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new k6a(this, (byte) 11));
                boolean z3 = this.b1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(spaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(spaVarArr[1], property, spaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(spaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(spaVarArr[1], property, -spaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = spaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(spaVarArr[0], property, -spaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(spaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(spaVarArr[0], property, spaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(spaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (nm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.Y0.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.Y0.addListener(new apa(this, (byte) 1));
                this.Y0.start();
                this.Z0 = true;
                this.m1 = false;
                Z0();
            } else {
                this.n1 = false;
                setHeaderEnabled(true);
                this.z0.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.q1;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.q1 = null;
            }
        }
    }

    public final void z() {
        int currentTabId;
        zoa zoaVar = this.z0;
        if (!zoaVar.e(zoaVar.getCurrentTabId())) {
            int firstTabId = zoaVar.getFirstTabId();
            zoaVar.setInitialTabId(firstTabId);
            this.b0[0].y = firstTabId;
            E1(false);
            int[] iArr = this.j1.a;
            if (iArr[0] >= 0 && iArr[1] >= 0) {
                currentTabId = -1;
            } else {
                currentTabId = zoaVar.getCurrentTabId();
            }
            this.Q0 = currentTabId;
        }
    }

    public boolean z0() {
        return false;
    }

    public final int z1(int i) {
        tqa B1 = B1(i);
        if (B1 == null) {
            return -1;
        }
        return B1.b;
    }

    public void R0() {
    }

    public void X0() {
    }

    @Override
    public final void r() {
    }

    public void Q0(SparseArray sparseArray) {
    }

    public void Y0(boolean z) {
    }

    public int j1(int i) {
        return i;
    }

    @Override
    public final void o(xi3 xi3Var) {
    }

    @Override
    public final void u(xi3 xi3Var) {
    }

    @Override
    public final void v(xi3 xi3Var) {
    }
}
