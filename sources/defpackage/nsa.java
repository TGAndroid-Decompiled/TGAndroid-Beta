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
public abstract class nsa extends FrameLayout implements rle, ax7, ui3, wg9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final ij3 j2 = new ij3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = nm.M(7.0f);
    public static final int m2 = nm.M(7.0f) + nm.M(14.0f);
    public final dt1 A0;
    public final jva A1;
    public final pm1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final jpa D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final dn3 G0;
    public long G1;
    public final gra H;
    public final FrameLayout H0;
    public boolean H1;
    public final era I;
    public final sa1 I0;
    public int I1;
    public final bra J;
    public final int J0;
    public final xa8 J1;
    public final zra K;
    public final Paint K0;
    public pfb K1;
    public final asa L;
    public boolean L0;
    public float L1;
    public final zqa M;
    public boolean M0;
    public boolean M1;
    public final dqa N;
    public af9 N0;
    public SpannableStringBuilder N1;
    public final eqa O;
    public final int[] O0;
    public int O1;
    public final gqa P;
    public int P0;
    public kn0 P1;
    public final cra Q;
    public int Q0;
    public nn0 Q1;
    public final n16 R;
    public boolean R0;
    public boolean R1;
    public final ara S;
    public final SparseArray[] S0;
    public int S1;
    public final ara T;
    public int T0;
    public int T1;
    public final mra U;
    public boolean U0;
    public int U1;
    public final mra V;
    public long V0;
    public int V1;
    public final mra W;
    public dxb W0;
    public d65 W1;
    public l2d X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final jra a0;
    public boolean a1;
    public int a2;
    public final lp4 b;
    public final lra[] b0;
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
    public final gva f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final nqa g1;
    public int g2;
    public final nva h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final dsa[] i1;
    public final lc9 j0;
    public final gsa j1;
    public final r7 k0;
    public final e k1;
    public final r7 l0;
    public int l1;
    public final r7 m0;
    public boolean m1;
    public final isa n;
    public final r7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final csa r;
    public final NumberTextView r0;
    public boolean r1;
    public final bsa s;
    public final LinearLayout s0;
    public final fra s1;
    public final ImageView t0;
    public an5 t1;
    public final ff0 u0;
    public final ule u1;
    public final ArrayList v0;
    public final a75 v1;
    public final bsa w;
    public final ArrayList w0;
    public final zia w1;
    public final bsa x;
    public final ArrayList x0;
    public boolean x1;
    public final xra y;
    public final ArrayList y0;
    public ArrayList y1;
    public final sqa z0;
    public n19 z1;

    public nsa(android.content.Context r36, long r37, defpackage.gsa r39, int r40, java.util.ArrayList r41, defpackage.dxb r42, defpackage.l2d r43, int r44, int r45, org.telegram.ui.ActionBar.e r46, defpackage.fra r47, int r48, defpackage.ule r49, defpackage.kn0 r50) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.<init>(android.content.Context, long, gsa, int, java.util.ArrayList, dxb, l2d, int, int, org.telegram.ui.ActionBar.e, fra, int, ule, kn0):void");
    }

    public static boolean A0(int i) {
        if ((i & (-65536)) == 65536) {
            return true;
        }
        return false;
    }

    public static nj G(int i, long j, ule uleVar, Context context) {
        nj njVar = new nj(context, uleVar);
        ImageView imageView = (ImageView) njVar.d;
        TextView textView = (TextView) njVar.c;
        if (i == 0) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747732, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747734, null));
            return njVar;
        } else if (i == 1) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747693, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747694, null));
            return njVar;
        } else if (i == 2) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747688, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747689, null));
            return njVar;
        } else if (i == 3) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747690, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747691, null));
            return njVar;
        } else if (i == 4) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747695, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747696, null));
            return njVar;
        } else if (i == 5) {
            if (gj3.B(j)) {
                textView.setText(fj6.M0(2131747692, null));
                return njVar;
            }
            textView.setText(fj6.M0(2131747744, null));
            return njVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(fj6.M0(2131747742, null));
            return njVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return njVar;
        }
    }

    public static void L1(hqa hqaVar, int i) {
        int i3;
        int i4;
        if (s0(hqaVar) && i > 0) {
            iqa iqaVar = hqaVar.s;
            s22 s22Var = hqaVar.N;
            int i5 = iqaVar.J;
            s22Var.b(i, f0(i5), i5, f0(i5));
            i3 = s22Var.d;
            i4 = s22Var.e;
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (hqaVar.h.getPaddingLeft() == i3 && hqaVar.h.getPaddingRight() == i4) {
            return;
        }
        kqa kqaVar = hqaVar.h;
        kqaVar.setPadding(i3, kqaVar.getPaddingTop(), i4, hqaVar.h.getPaddingBottom());
    }

    public static int S(View view) {
        if (view instanceof qsa) {
            return ((qsa) view).getMessageId();
        }
        if (view instanceof cpa) {
            return ((cpa) view).getMessage().j1();
        }
        if (view instanceof yoa) {
            return ((yoa) view).getMessage().j1();
        }
        return 0;
    }

    public static pnc a0(int i, boolean z) {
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
                                    return pnc.profileTabGifts;
                                }
                                return pnc.profileTabPosts;
                            }
                            return pnc.profileTabGifs;
                        }
                        return pnc.profileTabMusic;
                    }
                    return pnc.profileTabLinks;
                }
                return pnc.profileTabVoice;
            }
            return pnc.profileTabFiles;
        }
        return pnc.profileTabMedia;
    }

    public static xfb b(nsa nsaVar) {
        return nsaVar.getStoriesController();
    }

    public static int b0(pnc pncVar) {
        if (pncVar == pnc.profileTabPosts) {
            return 8;
        }
        if (pncVar == pnc.profileTabMedia) {
            return 0;
        }
        if (pncVar == pnc.profileTabGifts) {
            return 14;
        }
        if (pncVar == pnc.profileTabMusic) {
            return 4;
        }
        if (pncVar == pnc.profileTabVoice) {
            return 2;
        }
        if (pncVar == pnc.profileTabLinks) {
            return 3;
        }
        if (pncVar == pnc.profileTabFiles) {
            return 1;
        }
        if (pncVar == pnc.profileTabGifs) {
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
        if (qe2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private lsa getReorderingAlbumAdapter() {
        return A1(z1(getClosestTab())).c;
    }

    public xfb getStoriesController() {
        return mk7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int l1(ch9 ch9Var) {
        int i = 0;
        if (ch9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = ch9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof qsa) {
            ch9Var.getLayoutManager().getClass();
            i = ((oh9) childAt.getLayoutParams()).b.bottom;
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

    public static boolean s0(lra lraVar) {
        kqa kqaVar;
        if (lraVar != null && (kqaVar = lraVar.h) != null && (kqaVar.getAdapter() instanceof isa)) {
            return true;
        }
        return false;
    }

    public void setHeaderEnabled(boolean z) {
        gva gvaVar = this.f;
        if (gvaVar != null) {
            gvaVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(kra kraVar) {
        if (this.R1 && kraVar != null) {
            kraVar.m3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kraVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i3 = -this.T1;
                if (i != i3 || marginLayoutParams.bottomMargin != (-this.U1)) {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.bottomMargin = -this.U1;
                    kraVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        jva jvaVar = this.A1;
        if (jvaVar != null) {
            jvaVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new tpa(this, z, (byte) 1)).start();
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

    public static void t1(lra lraVar, dsa[] dsaVarArr, boolean z) {
        t8a t8aVar;
        if (z) {
            if (apa.r1 > 0 && lraVar.H == null && !lraVar.J && lraVar.h.getFastScroll() != null && lraVar.h.getFastScroll().e0 && lraVar.h.getFastScroll().getVisibility() == 0 && dsaVarArr[0].c() >= 50) {
                int i = apa.r1;
                int i3 = i - 1;
                if (i != i3) {
                    apa.r1 = i3;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", apa.r1).apply();
                }
                lraVar.J = true;
                Context context = lraVar.getContext();
                sn8 sn8Var = new sn8(context, (byte) 12);
                TextView textView = new TextView(context);
                sh4.u(14.0f, 2131744931, 1, textView, null);
                textView.setMaxLines(3);
                int i4 = yle.ag;
                ane.X(textView, i4, null);
                int M = nm.M(6.0f);
                int i5 = yle.bg;
                ShapeDrawable Z = yle.Z(M, yle.v0(null, i5, false));
                wme M2 = ane.M(i5);
                sn8Var.setBackground(Z);
                ane.j(sn8Var, Z, M2, null, null);
                sn8Var.addView(textView, euh.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(so2.p(yle.v0(null, i4, false), 76));
                paint2.setColor(yle.v0(null, i4, false));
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
                sn8Var.addView((View) view, euh.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                lraVar.H = sn8Var;
                lraVar.addView(sn8Var, euh.c(-2.0f, -2));
                lraVar.H.setAlpha(0.0f);
                lraVar.H.setScaleX(0.8f);
                lraVar.H.setScaleY(0.8f);
                lraVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                lraVar.invalidate();
                t8a t8aVar2 = new t8a(lraVar, sn8Var, (byte) 15);
                lraVar.I = t8aVar2;
                nm.i3(t8aVar2, 4000L);
            }
        } else if (lraVar.H != null && (t8aVar = lraVar.I) != null) {
            nm.r(t8aVar);
            lraVar.I.run();
            lraVar.I = null;
            lraVar.H = null;
        }
    }

    public final void A(defpackage.lra r34, defpackage.ch9 r35, defpackage.xb6 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.A(lra, ch9, xb6):void");
    }

    public final msa A1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        msa msaVar = (msa) hashMap.get(valueOf);
        if (msaVar == null) {
            msa msaVar2 = new msa(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), msaVar2);
            this.c2.put(Integer.valueOf(msaVar2.a), Integer.valueOf(i));
            return msaVar2;
        }
        return msaVar;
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
                ((nva) r7Var).Z(z4, z);
            }
            nva nvaVar = this.h;
            if (nvaVar != null) {
                if (z3 && q() && !o0() && i0(closestTab)) {
                    z5 = true;
                }
                nvaVar.Z(z5, z2);
            }
        }
    }

    public final boolean B0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !A0(getClosestTab())) || !this.r1)) {
            eqa eqaVar = this.O;
            if (eqaVar == null || !eqaVar.h()) {
                gqa gqaVar = this.P;
                if ((gqaVar == null || !gqaVar.f) && !t0() && !this.Z0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final msa B1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (msa) this.b2.get(num);
    }

    public final void C() {
        char c;
        char c2;
        float abs;
        View childAt;
        int U;
        float f;
        float measuredWidth;
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[0];
        if (lraVar != null && lraVarArr[1] != null) {
            float f2 = 0.0f;
            gqa gqaVar = this.P;
            if (gqaVar != null) {
                if (n0(lraVar.y) && lraVarArr[0].y != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (lraVarArr[1].getVisibility() == 0) {
                    if (n0(lraVarArr[1].y) && lraVarArr[1].y != 9) {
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
                        measuredWidth = lraVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    gqaVar.setTranslationX(measuredWidth);
                } else {
                    gqaVar.setTranslationX(lraVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(gqaVar.getTranslationX()) / gqaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < lraVarArr.length; i++) {
                    if (lraVarArr[i].getVisibility() == 0) {
                        kqa kqaVar = lraVarArr[i].h;
                        if (kqaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = kqaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            U = -1;
                        } else {
                            U = RecyclerView.U(childAt);
                        }
                        if (lraVarArr[i].e()) {
                            f = Math.max(-nm.M(48.0f), lraVarArr[i].d() - kqaVar.getPaddingTop());
                        } else if (U == 0) {
                            f = childAt.getY() - kqaVar.getPaddingTop();
                        } else if (kqaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -nm.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (lraVarArr[i].getTranslationX() / lraVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / nm.O(48.0f)));
                float V1 = nm.V1(0.9f, 1.0f, l);
                gqaVar.setAlpha(l);
                gqaVar.setScaleX(V1);
                gqaVar.setScaleY(V1);
                gqaVar.setTranslationY(this.B1 + f3);
                f2 = abs;
            }
            dn3 dn3Var = this.G0;
            if (dn3Var != null) {
                dn3Var.setTranslationY(this.B1);
            }
            if (this.L1 != f2) {
                this.L1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(int i, int i3, int i4, boolean z) {
        w();
        dsa[] dsaVarArr = this.i1;
        dsaVarArr[i].a.clear();
        dsaVarArr[i].b[0].clear();
        dsaVarArr[i].b[1].clear();
        dsa dsaVar = dsaVarArr[i];
        dsaVar.j[0] = i3;
        dsaVar.i[0] = false;
        dsaVar.l = false;
        dsaVar.m = i4;
        dsaVar.n = (dsaVar.c() - i4) - 1;
        dsa dsaVar2 = dsaVarArr[i];
        if (dsaVar2.n < 0) {
            dsaVar2.n = 0;
        }
        dsaVar2.k = i3;
        dsaVar2.o = true;
        dsaVar2.g = false;
        dsaVar2.p++;
        lra R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            w();
            int i5 = 0;
            while (true) {
                lra[] lraVarArr = this.b0;
                if (i5 < lraVarArr.length) {
                    lra lraVar = lraVarArr[i5];
                    if (lraVar.y == i) {
                        lraVar.s.g1(Math.min(dsaVarArr[i].c() - 1, dsaVarArr[i].m), 0);
                    }
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final lsa C1(int i) {
        msa B1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.D():boolean");
    }

    public final void D0(String str) {
        getStoriesController().q(this.c1, str, new aqa(this, (byte) 0));
    }

    public final int D1(gh9 gh9Var) {
        if (gh9Var == this.S) {
            return 8;
        }
        if (gh9Var == this.T) {
            return 9;
        }
        for (msa msaVar : this.b2.values()) {
            if (msaVar.c == gh9Var) {
                return msaVar.a;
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
        dqa dqaVar = this.N;
        if (dqaVar != null) {
            dqaVar.h();
            dqaVar.j();
        }
        s1(false);
        P1(z);
        zra zraVar = this.K;
        if (zraVar != null) {
            zraVar.x.clear();
        }
        return true;
    }

    public final void E0(TL_stories.StoryItem storyItem, qfb qfbVar) {
        getStoriesController().b(qfbVar.a, this.c1, storyItem);
        nm.i3(new t8a(this, qfbVar, (byte) 17), 100L);
    }

    public final void E1(boolean z) {
        lra[] lraVarArr;
        lra[] lraVarArr2;
        r7 r7Var;
        uh9 uh9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        uh9 uh9Var2;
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
        uh9 uh9Var3;
        int i9;
        int i10;
        boolean z8;
        int i11;
        boolean z9;
        int i12;
        boolean z10;
        boolean z11;
        int i13;
        uh9 uh9Var4;
        w();
        eqa eqaVar = this.O;
        if (eqaVar != null) {
            eqaVar.j();
        }
        int i14 = 0;
        while (true) {
            lraVarArr = this.b0;
            if (i14 >= lraVarArr.length) {
                break;
            }
            lraVarArr[i14].h.I0();
            i14++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lraVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = nm.M(P0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        gh9 adapter = lraVarArr[z ? 1 : 0].h.getAdapter();
        gh9 gh9Var = this.S;
        n16 n16Var = this.R;
        if (adapter == gh9Var) {
            n16Var.h(null);
        }
        boolean z12 = this.M0;
        gva gvaVar = this.f;
        fra fraVar = this.s1;
        a aVar = this.e;
        String str = "";
        xra xraVar = this.y;
        r7 r7Var2 = this.e0;
        int i15 = 100;
        if (z12 && this.L0) {
            lra lraVar = lraVarArr[z ? 1 : 0];
            if (lraVar.f == null) {
                lraVar.f = new uh9();
            }
            lra lraVar2 = lraVarArr[z ? 1 : 0];
            uh9 uh9Var5 = lraVar2.f;
            asa asaVar = this.L;
            jra jraVar = this.a0;
            mra mraVar = this.V;
            mra mraVar2 = this.W;
            mra mraVar3 = this.U;
            if (z) {
                int i16 = lraVar2.y;
                if (i16 != 0) {
                    uh9Var4 = uh9Var5;
                    if (i16 != 2 && i16 != 5 && i16 != 6 && (i16 != 7 || fraVar.f0())) {
                        if (r7Var2 != null) {
                            str = r7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i17 = lraVarArr[z ? 1 : 0].y;
                        if (i17 == 1) {
                            if (mraVar3 != null) {
                                mraVar3.G(str2, false);
                                if (adapter != mraVar3) {
                                    k1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar3);
                                }
                            }
                        } else if (i17 == 3) {
                            if (mraVar2 != null) {
                                mraVar2.G(str2, false);
                                if (adapter != mraVar2) {
                                    k1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar2);
                                }
                            }
                        } else if (i17 == 4) {
                            if (mraVar != null) {
                                mraVar.G(str2, false);
                                if (adapter != mraVar) {
                                    k1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(mraVar);
                                }
                            }
                        } else if (i17 == 7) {
                            if (jraVar != null) {
                                jraVar.F(str2, false);
                                if (adapter != jraVar) {
                                    k1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(jraVar);
                                }
                            }
                        } else if (i17 == 11) {
                            if (asaVar != null) {
                                asaVar.E(this.N0, str2);
                                if (adapter != asaVar) {
                                    k1(adapter);
                                    lraVarArr[z ? 1 : 0].h.setAdapter(asaVar);
                                }
                            }
                        } else if (i17 == 15 && xraVar != null && adapter != xraVar) {
                            k1(adapter);
                            kqa kqaVar = lraVarArr[z ? 1 : 0].h;
                            xraVar.r = kqaVar;
                            kqaVar.setAdapter(xraVar);
                        }
                    }
                }
                this.M0 = false;
                dt1 dt1Var = this.A0;
                if (dt1Var != null) {
                    dt1Var.g(false);
                }
                this.L0 = false;
                E1(true);
                return;
            }
            uh9Var4 = uh9Var5;
            if (lraVar2.h != null) {
                int i18 = lraVar2.y;
                if (i18 == 1) {
                    if (adapter != mraVar3) {
                        k1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar3);
                    }
                    mraVar3.f();
                } else if (i18 == 3) {
                    if (adapter != mraVar2) {
                        k1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar2);
                    }
                    mraVar2.f();
                } else if (i18 == 4) {
                    if (adapter != mraVar) {
                        k1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(mraVar);
                    }
                    mraVar.f();
                } else if (i18 == 7) {
                    if (adapter != jraVar) {
                        k1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(jraVar);
                    }
                    jraVar.f();
                } else if (i18 == 11) {
                    if (adapter != asaVar) {
                        k1(adapter);
                        lraVarArr[z ? 1 : 0].h.setAdapter(asaVar);
                    }
                    asaVar.f();
                }
            }
            lraVarArr2 = lraVarArr;
            r7Var = r7Var2;
            uh9Var3 = uh9Var4;
            i = 4;
            z4 = false;
            z7 = false;
            i6 = 8;
        } else {
            lra lraVar3 = lraVarArr[z ? 1 : 0];
            if (lraVar3.e == null) {
                lraVar3.e = new uh9();
            }
            lra lraVar4 = lraVarArr[z ? 1 : 0];
            uh9 uh9Var6 = lraVar4.e;
            lraVar4.h.setPinnedHeaderShadowDrawable(null);
            int i19 = lraVarArr[z ? 1 : 0].y;
            if (i19 == 8 || A0(i19)) {
                layoutParams.topMargin = nm.M(P0());
            }
            kqa kqaVar2 = lraVarArr[z ? 1 : 0].h;
            int paddingLeft = kqaVar2.getPaddingLeft();
            lra lraVar5 = lraVarArr[z ? 1 : 0];
            lraVarArr2 = lraVarArr;
            kqa kqaVar3 = lraVar5.h;
            int V = V(lraVar5.y);
            kqaVar3.k3 = V;
            int paddingRight = lraVarArr2[z ? 1 : 0].h.getPaddingRight();
            kqa kqaVar4 = lraVarArr2[z ? 1 : 0].h;
            int U = U(z0());
            kqaVar4.l3 = U;
            kqaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i20 = lraVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            gh9 gh9Var2 = this.s;
            era eraVar = this.I;
            zra zraVar = this.K;
            View view = this.N;
            zqa zqaVar = this.M;
            r7Var = r7Var2;
            dsa[] dsaVarArr = this.i1;
            if (i20 == 0) {
                gh9 gh9Var3 = this.n;
                if (adapter != gh9Var3) {
                    k1(adapter);
                    lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var3);
                }
                int i21 = -nm.M(1.0f);
                layoutParams.rightMargin = i21;
                layoutParams.leftMargin = i21;
                dsa dsaVar = dsaVarArr[0];
                if (dsaVar.h && !dsaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i15 = iArr[0];
                lraVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                uh9Var = dsaVarArr[0].t;
                z4 = z10;
                z2 = false;
            } else {
                if (i20 == 1) {
                    dsa dsaVar2 = dsaVarArr[1];
                    if (dsaVar2.h && !dsaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != gh9Var2) {
                        k1(adapter);
                        lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var2);
                    }
                } else if (i20 == 2) {
                    dsa dsaVar3 = dsaVarArr[2];
                    if (dsaVar3.h && !dsaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gh9 gh9Var4 = this.w;
                    if (adapter != gh9Var4) {
                        k1(adapter);
                        lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var4);
                    }
                } else {
                    if (i20 == 3) {
                        gh9 gh9Var5 = this.r;
                        if (adapter != gh9Var5) {
                            k1(adapter);
                            lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var5);
                        }
                    } else if (i20 == 4) {
                        dsa dsaVar4 = dsaVarArr[4];
                        if (dsaVar4.h && !dsaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        gh9 gh9Var6 = this.x;
                        if (adapter != gh9Var6) {
                            k1(adapter);
                            lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var6);
                        }
                    } else {
                        if (i20 == 5) {
                            gh9 gh9Var7 = this.H;
                            if (adapter != gh9Var7) {
                                k1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var7);
                            }
                        } else if (i20 == 15) {
                            if (adapter != xraVar) {
                                k1(adapter);
                                kqa kqaVar5 = lraVarArr2[z ? 1 : 0].h;
                                xraVar.r = kqaVar5;
                                kqaVar5.setAdapter(xraVar);
                            }
                        } else if (i20 == 6) {
                            if (adapter != eraVar) {
                                k1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(eraVar);
                            }
                        } else if (i20 == 7) {
                            gh9 gh9Var8 = this.Q;
                            if (adapter != gh9Var8) {
                                k1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var8);
                            }
                        } else if (n0(i20)) {
                            gh9 C1 = C1(lraVarArr2[z ? 1 : 0].y);
                            if (adapter != C1) {
                                k1(adapter);
                                lraVarArr2[z ? 1 : 0].h.setAdapter(C1);
                                lraVarArr2[z ? 1 : 0].h.getClass();
                            }
                            lra lraVar6 = lraVarArr2[z ? 1 : 0];
                            if (lraVar6.y != 9) {
                                n16Var.h(lraVar6.h);
                            }
                            i15 = iArr[1];
                        } else {
                            int i22 = lraVarArr2[z ? 1 : 0].y;
                            if (i22 == 10) {
                                gh9 gh9Var9 = this.J;
                                if (adapter != gh9Var9) {
                                    k1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(gh9Var9);
                                }
                            } else if (i22 == 11) {
                                if (adapter != zraVar) {
                                    k1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(zraVar);
                                    n16 n16Var2 = zraVar.w;
                                    kqa kqaVar6 = lraVarArr2[z ? 1 : 0].h;
                                    zraVar.s = kqaVar6;
                                    n16Var2.h(kqaVar6);
                                }
                                uh9Var = zraVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i22 == 12) {
                                if (adapter != null) {
                                    k1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (zqaVar.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    nm.F2(zqaVar);
                                    lraVarArr2[z ? 1 : 0].addView(zqaVar, euh.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    r1(nm.M(56.0f) + this.S1, zqaVar);
                                }
                            } else if (i22 == 13) {
                                if (adapter != null) {
                                    k1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    nm.F2(view);
                                    lraVarArr2[z ? 1 : 0].addView(view);
                                    r1(this.S1, view);
                                }
                            } else if (i22 == 14) {
                                if (adapter != null) {
                                    k1(adapter);
                                    lraVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (eqaVar != null && eqaVar.getParent() != lraVarArr2[z ? 1 : 0]) {
                                    nm.F2(eqaVar);
                                    lraVarArr2[z ? 1 : 0].addView(eqaVar);
                                    lraVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        uh9Var = uh9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    uh9Var = uh9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                uh9Var = uh9Var6;
                z2 = true;
            }
            O1(lraVarArr2[z ? 1 : 0]);
            if (z2) {
                lraVarArr2[z ? 1 : 0].h.setSections(false);
                uh9Var2 = uh9Var;
            } else {
                kqa kqaVar7 = lraVarArr2[z ? 1 : 0].h;
                kqaVar7.getClass();
                uh9Var2 = uh9Var;
                ane.l(kqaVar7, 20, yle.c6, kqaVar7.r2);
                kqaVar7.X2 = false;
                kqaVar7.L2 = null;
                kqaVar7.M2 = null;
                kqaVar7.P2 = 0.0f;
                kqaVar7.Q2 = null;
                kqaVar7.R2 = null;
                kqaVar7.N2 = null;
                og9 og9Var = kqaVar7.K2;
                if (og9Var != null) {
                    kqaVar7.v0(og9Var);
                    kqaVar7.K2 = null;
                }
                vl0 vl0Var = kqaVar7.V2;
                if (vl0Var != null) {
                    kqaVar7.v0(vl0Var);
                    kqaVar7.V2 = null;
                }
            }
            N1(lraVarArr2[z ? 1 : 0]);
            lra lraVar7 = lraVarArr2[z ? 1 : 0];
            int i23 = lraVar7.y;
            kqa kqaVar8 = lraVar7.h;
            if (i23 == 11) {
                kqaVar8.setItemAnimator(lraVar7.d);
            } else {
                kqaVar8.setItemAnimator(null);
                if (zraVar != null && lraVarArr2[z ? 1 : 0].h == zraVar.s) {
                    n16 n16Var3 = zraVar.w;
                    zraVar.s = null;
                    n16Var3.h(null);
                }
            }
            if (zqaVar != null && lraVarArr2[z ? 1 : 0].y != 12 && zqaVar.getParent() == lraVarArr2[z ? 1 : 0]) {
                zqaVar.a.onRemoveFromParent();
                lraVarArr2[z ? 1 : 0].removeView(zqaVar);
            }
            if (view != null && lraVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                lra lraVar8 = lraVarArr2[z ? 1 : 0];
                if (parent == lraVar8) {
                    lraVar8.removeView(view);
                }
            }
            if (eqaVar != null && lraVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = eqaVar.getParent();
                lra lraVar9 = lraVarArr2[z ? 1 : 0];
                if (parent2 == lraVar9) {
                    lraVar9.removeView(eqaVar);
                }
            }
            int i24 = lraVarArr2[z ? 1 : 0].y;
            if (i24 != 0 && i24 != 11 && !n0(i24) && (i9 = lraVarArr2[z ? 1 : 0].y) != 2 && i9 != 5 && i9 != 6 && ((i9 != 7 || fraVar.f0()) && (i10 = lraVarArr2[z ? 1 : 0].y) != 10 && i10 != 13 && i10 != 14)) {
                if (z) {
                    if (r7Var != null && r7Var.getVisibility() == 4) {
                        if (gvaVar != null) {
                            z9 = gvaVar.Q;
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
            int i25 = lraVarArr2[z ? 1 : 0].y;
            if (i25 == 6) {
                if (!eraVar.e && !eraVar.h && eraVar.d.isEmpty()) {
                    eraVar.E(0L);
                }
            } else if (i25 != 7) {
                if (n0(i25)) {
                    lsa C12 = C1(lraVarArr2[z ? 1 : 0].y);
                    if (C12 != null) {
                        pfb pfbVar = C12.s;
                        C12.Q();
                        p42 p42Var = lraVarArr2[z ? 1 : 0].r;
                        if (pfbVar != null && (pfbVar.k() || (g0() && pfbVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        p42Var.e(z5, z);
                        if (pfbVar != null && pfbVar.g() > 0 && !x0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i26 = lraVarArr2[z ? 1 : 0].y;
                    if (i26 != 10 && i26 != 11 && i26 != 12 && i26 != 13 && i26 != 14) {
                        if (i26 == 15) {
                            i26 = 8;
                        }
                        dsa dsaVar5 = dsaVarArr[i26];
                        if (!dsaVar5.g && !dsaVar5.i[0] && dsaVar5.a.isEmpty()) {
                            dsaVarArr[i26].g = true;
                            gh9Var2.f();
                            if (i26 == 0) {
                                byte b = dsaVarArr[0].q;
                                if (b == 1) {
                                    i4 = 6;
                                } else if (b == 2) {
                                    i4 = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i4, this.d, 1, eVar.getClassGuid(), dsaVarArr[i4].p, null, null);
                            }
                            i4 = i26;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i4, this.d, 1, eVar2.getClassGuid(), dsaVarArr[i4].p, null, null);
                        }
                    }
                }
            }
            int i27 = lraVarArr2[z ? 1 : 0].y;
            if (i27 != 8 && !A0(i27)) {
                lra lraVar10 = lraVarArr2[z ? 1 : 0];
                if (lraVar10.y == 9) {
                    if (y0()) {
                        lraVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        lraVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        lraVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        lraVarArr2[z ? 1 : 0].r.setStickerType(11);
                        lraVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        lraVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    lraVarArr2[z ? 1 : 0].r.d.setText(fj6.M0(2131747782, null));
                    od6 od6Var = lraVarArr2[z ? 1 : 0].r.e;
                    if (z0()) {
                        str = fj6.M0(2131747783, null);
                    }
                    od6Var.setText(str);
                    lraVarArr2[z ? 1 : 0].r.f.setOnClickListener(new ipa(this, (byte) 2));
                    i6 = 8;
                } else {
                    lraVar10.r.b.setVisibility(0);
                    lraVarArr2[z ? 1 : 0].r.setStickerType(1);
                    lraVarArr2[z ? 1 : 0].r.d.setText(fj6.M0(2131747703, null));
                    lraVarArr2[z ? 1 : 0].r.e.setText(fj6.M0(2131745336, null));
                    i6 = 8;
                    lraVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            } else {
                lra lraVar11 = lraVarArr2[z ? 1 : 0];
                p42 p42Var2 = lraVar11.r;
                boolean A0 = A0(lraVar11.y);
                int z1 = z1(lraVarArr2[z ? 1 : 0].y);
                cg0 cg0Var = p42Var2.b;
                w61 w61Var = p42Var2.f;
                if (!A0 && !y0() && !p0()) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                cg0Var.setVisibility(i5);
                if (A0) {
                    w61Var.setVisibility(0);
                    w61Var.h(fj6.M0(2131744225, null), false);
                    i6 = 8;
                } else if (y0()) {
                    i6 = 8;
                    w61Var.setVisibility(8);
                } else {
                    i6 = 8;
                    p42Var2.setStickerType(11);
                    if (!x0()) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    w61Var.setVisibility(i7);
                    w61Var.h(g(), false);
                }
                qza qzaVar = p42Var2.d;
                if (A0) {
                    qzaVar.setText(fj6.M0(2131744203, null));
                    p42Var2.e.setText(fj6.M0(2131744204, null));
                } else {
                    if (!x0()) {
                        if (z0()) {
                            i8 = 2131747712;
                        } else {
                            i8 = 2131747683;
                        }
                    } else {
                        i8 = 2131747740;
                    }
                    qzaVar.setText(fj6.M0(i8, null));
                    od6 od6Var2 = p42Var2.e;
                    if (z0()) {
                        str = fj6.M0(2131747684, null);
                    }
                    od6Var2.setText(str);
                }
                w61Var.setOnClickListener(new t39(this, A0, z1, (byte) 1));
            }
            z7 = false;
            lraVarArr2[z ? 1 : 0].h.setVisibility(0);
            uh9Var3 = uh9Var2;
        }
        int i28 = i15;
        lra lraVar12 = lraVarArr2[z ? 1 : 0];
        lraVar12.b = z4;
        I1(lraVar12, z7);
        lraVarArr2[z ? 1 : 0].s.x1(i28);
        lraVarArr2[z ? 1 : 0].h.e0();
        if (uh9Var3 != null) {
            lraVarArr2[z ? 1 : 0].h.setRecycledViewPool(uh9Var3);
        }
        if (this.o0 == 2) {
            if (gvaVar != null) {
                z11 = gvaVar.Q;
            } else {
                z11 = aVar.r0;
            }
            if (z11) {
                this.q0 = true;
                if (gvaVar != null) {
                    gvaVar.y(true);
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
        gva gvaVar = this.f;
        if (gvaVar != null) {
            r7Var = gvaVar.B().a(i, i3);
        } else {
            int i4 = yle.t8;
            int e0 = e0(i4);
            int i5 = yle.s8;
            r7 r7Var2 = new r7(context, null, e0, e0(i5), false, null);
            r7Var2.setIcon(i3);
            r7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(r7Var2, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
            this.E0.add(r7Var2);
            lc9 iconView = r7Var2.getIconView();
            ule uleVar = this.u1;
            if (iconView != null) {
                ane.s(r7Var2.getIconView(), i5, uleVar, PorterDuff.Mode.SRC_IN);
            }
            if (r7Var2.getBackground() != null) {
                Drawable background = r7Var2.getBackground();
                wme M = ane.M(i4);
                r7Var2.setBackground(background);
                ane.j(r7Var2, background, null, M, uleVar);
            }
            r7Var = r7Var2;
        }
        r7Var.setContentDescription(str);
        r7Var.setOnClickListener(new jb(this, i, (byte) 7));
        return r7Var;
    }

    public final void F0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.c1, str, new yn9(this, storyItem, (byte) 10));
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

    public final void G0(HashSet hashSet, TL_stories.StoryItem storyItem, h16 h16Var, qfb qfbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(qfbVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(qfbVar.a, j, storyItem);
            a0 = fj6.a0(null, null, 2131744151, qfbVar.b);
        } else {
            xfb storiesController = getStoriesController();
            int i = qfbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = fj6.a0(null, null, 2131743910, qfbVar.b);
        }
        v41.b0(this.k1).Q(2131623990, 36, nm.X2(a0)).j();
        h16Var.v();
    }

    public final void G1() {
        if (this.f == null) {
            try {
                int e0 = e0(yle.s8);
                int e02 = e0(yle.t8);
                if (e0 != this.g2 || e02 != this.h2) {
                    this.g2 = e0;
                    this.h2 = e02;
                    r7[] r7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                    for (int i = 0; i < 5; i++) {
                        r7 r7Var = r7VarArr[i];
                        if (r7Var != null) {
                            r7Var.setIconColor(e0);
                            if (r7Var.getBackground() != null) {
                                yle.G1(r7Var.getBackground(), e02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final sqa H(Context context) {
        sqa sqaVar = new sqa(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            sqaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        sqaVar.f0 = (short) 320;
        int i3 = yle.oi;
        int i4 = yle.ni;
        sqaVar.P = i3;
        sqaVar.Q = i4;
        sqaVar.updateColors();
        sqaVar.setUseMinimalWidth(true);
        sqaVar.setDelegate(new v87(this, (byte) 26));
        return sqaVar;
    }

    public final void H0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.c1, storyItem);
    }

    public final void H1() {
        kqa kqaVar;
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i < lraVarArr.length) {
                lra lraVar = lraVarArr[i];
                if (lraVar != null && (kqaVar = lraVar.h) != null && kqaVar.g0()) {
                    post(new jpa(this, (byte) 13));
                    return;
                }
                i++;
            } else {
                isa isaVar = this.n;
                if (isaVar != null) {
                    isaVar.f();
                }
                bsa bsaVar = this.s;
                if (bsaVar != null) {
                    bsaVar.f();
                }
                bsa bsaVar2 = this.w;
                if (bsaVar2 != null) {
                    bsaVar2.f();
                }
                csa csaVar = this.r;
                if (csaVar != null) {
                    csaVar.X(false);
                }
                bsa bsaVar3 = this.x;
                if (bsaVar3 != null) {
                    bsaVar3.f();
                }
                xra xraVar = this.y;
                if (xraVar != null) {
                    xraVar.f();
                }
                gra graVar = this.H;
                if (graVar != null) {
                    graVar.f();
                }
                ara araVar = this.S;
                if (araVar != null) {
                    araVar.f();
                }
                for (msa msaVar : this.b2.values()) {
                    msaVar.c.f();
                }
                return;
            }
        }
    }

    public boolean I() {
        return this instanceof hl5;
    }

    public final void I0(int i, TL_stories.StoryItem storyItem, String str) {
        n19 n19Var = new n19(this, i, storyItem, (byte) 10);
        xfb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.c1, arrayList);
        v41.b0(this.k1).K(2131623980, nm.X2(fj6.G(1, "StoryRemovedFromAlbumTitle", str)), fj6.M0(2131743300, null), n19Var).j();
    }

    public final void I1(lra lraVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (lraVar.b && this.a && !lraVar.e()) {
            z2 = true;
        } else {
            z2 = false;
        }
        jg9 fastScroll = lraVar.h.getFastScroll();
        ObjectAnimator objectAnimator = lraVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            lraVar.c.cancel();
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
                lraVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new wl4(fastScroll));
            lraVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        eqa eqaVar = this.O;
        if (eqaVar != null && eqaVar.h()) {
            i49 currentPage = eqaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            eqaVar.m(false, false);
        }
        gqa gqaVar = this.P;
        if (gqaVar != null && gqaVar.f) {
            x1(false);
        }
    }

    public final void J0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        v41.b0(this.k1).G(2131623980, 5000, fj6.G(1, "StoryArchived", new Object[0])).j();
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
                int i = yle.t8;
                qw9 d0 = yle.d0(e0(i), 5, -1);
                wme M = ane.M(i);
                r7Var.setBackground(d0);
                ane.j(r7Var, d0, null, M, this.u1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        lra[] lraVarArr = this.b0;
        motionEvent.offsetLocation(x - lraVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - lraVarArr[0].getY()) - lraVarArr[0].h.getFastScroll().getY());
        return lraVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void K1() {
        int i;
        eqa eqaVar = this.O;
        if (eqaVar != null) {
            int M = nm.M(48.0f) + this.S1;
            dn3 dn3Var = this.G0;
            if (dn3Var != null) {
                i = (int) dn3Var.c(nm.M(7.0f));
            } else {
                i = 0;
            }
            eqaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        dsa[] dsaVarArr = this.j1.n;
        if (dsaVarArr == null) {
            return false;
        }
        dsa[] dsaVarArr2 = this.i1;
        if (i == 0) {
            dsa dsaVar = dsaVarArr2[i];
            if (!dsaVar.h) {
                int[] iArr = dsaVar.f;
                int[] iArr2 = dsaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = dsaVarArr2[i].f;
            int[] iArr4 = dsaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        dsaVarArr2[i].a.addAll(dsaVarArr[i].a);
        dsaVarArr2[i].c.addAll(dsaVarArr[i].c);
        for (Map.Entry entry : dsaVarArr[i].d.entrySet()) {
            dsaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            dsaVarArr2[i].b[i3] = dsaVarArr[i].b[i3].clone();
            dsa dsaVar2 = dsaVarArr2[i];
            int[] iArr5 = dsaVar2.j;
            dsa dsaVar3 = dsaVarArr[i];
            iArr5[i3] = dsaVar3.j[i3];
            dsaVar2.i[i3] = dsaVar3.i[i3];
        }
        dsaVarArr2[i].e.addAll(dsaVarArr[i].e);
        return !dsaVarArr[i].a.isEmpty();
    }

    public final void L0(int i, long j) {
        lfb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = mk7.w1(i3).n1(A.b);
        tLMethod.album_id = ((qfb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, null);
        A.g(true);
    }

    public final boolean M(int i, ora oraVar) {
        final ?? r15;
        ora oraVar2;
        ora oraVar3;
        boolean z;
        boolean z2;
        pfb pfbVar;
        bxb O0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        dqa dqaVar;
        dqa dqaVar2;
        ?? r11;
        byte b;
        int i3;
        y6b y6bVar;
        boolean w;
        String str;
        a8 a8Var;
        boolean z3;
        ora oraVar4;
        a8 a8Var2;
        a8 a8Var3;
        msa B1;
        boolean n0 = n0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        mk7 w1 = mk7.w1(currentAccount);
        long j = this.c1;
        k2d b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (A0(i) && h && (B1 = B1(i)) != null) {
            int i4 = B1.b;
            oraVar.X0(2131231776, new npa(this, i4, (byte) 0), fj6.M0(2131744218, null), false, true);
            h(oraVar, eVar, this.c1, i4);
            oraVar.X0(2131232813, new npa(this, i4, (byte) 2), fj6.M0(2131744210, null), false, true);
            oraVar.X0(2131232123, new npa(this, i4, (byte) 3), fj6.M0(2131744216, null), true, true);
            oraVar.o0();
            i(oraVar);
            return true;
        }
        if (i == 14) {
            eqa eqaVar = this.O;
            if (eqaVar != null) {
                i49 currentPage = eqaVar.getCurrentPage();
                if (currentPage == null) {
                    y6bVar = null;
                } else {
                    y6bVar = currentPage.e;
                }
                if (y6bVar != null) {
                    long j3 = eqaVar.c;
                    int i5 = eqaVar.b;
                    if (j3 == t9f.h(i5).e()) {
                        w = true;
                    } else if (j3 >= 0) {
                        w = false;
                    } else {
                        w = qe2.w(5, mk7.w1(i5).O0(Long.valueOf(-j3)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!y6bVar.c) {
                        str = 0;
                        a8Var = oraVar.X0(2131231903, new t8a(y6bVar, runnableArr, (byte) 16), fj6.M0(2131750075, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        a8Var = null;
                        z3 = false;
                    }
                    if (eqaVar.b()) {
                        oraVar.X0(2131231838, new jpa(this, (byte) 11), fj6.M0(2131749976, str), false, true);
                        z3 = true;
                    }
                    if (eqaVar.e.h()) {
                        if (y6bVar.i().isEmpty() && !currentPage.d) {
                            oraVar4 = oraVar;
                        } else {
                            oraVar.X0(2131232813, new jpa(this, (byte) 12), fj6.M0(2131749910, str), false, true);
                            oraVar4 = oraVar;
                        }
                        z3 = true;
                    } else {
                        oraVar4 = oraVar;
                    }
                    if (z3) {
                        oraVar4.o0();
                    }
                    a8 q0 = oraVar4.q0(fj6.M0(2131750073, str));
                    a8 q02 = oraVar4.q0(fj6.M0(2131750077, str));
                    a8 q03 = oraVar4.q0(fj6.M0(2131750072, str));
                    a8 q04 = oraVar4.q0(fj6.M0(2131750074, str));
                    if (w) {
                        oraVar4.o0();
                        a8 q05 = oraVar4.q0(fj6.M0(2131750079, str));
                        a8Var3 = oraVar4.q0(fj6.M0(2131750078, str));
                        a8Var2 = q05;
                    } else {
                        a8Var2 = str;
                        a8Var3 = a8Var2;
                    }
                    y6b y6bVar2 = y6bVar;
                    bca bcaVar = new bca(a8Var, y6bVar2, q0, q02, q03, q04, w, a8Var2, a8Var3);
                    a8 a8Var4 = a8Var2;
                    a8 a8Var5 = a8Var3;
                    runnableArr[0] = bcaVar;
                    bcaVar.run();
                    l49.l(q0, y6bVar2, runnableArr[0], 1);
                    l49.l(q02, y6bVar2, runnableArr[0], 2);
                    l49.l(q03, y6bVar2, runnableArr[0], 4);
                    l49.l(q04, y6bVar2, runnableArr[0], 8);
                    if (w) {
                        l49.l(a8Var4, y6bVar2, runnableArr[0], 256);
                        l49.l(a8Var5, y6bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit && (dqaVar = this.N) != null) {
            int itemsCount = dqaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().r4.K2.f()) {
                r11 = 0;
                dqaVar2 = dqaVar;
                b = 5;
                oraVar.X0(2131232059, new jpa(this, (byte) 4), fj6.M0(2131746248, null), false, true);
            } else {
                dqaVar2 = dqaVar;
                r11 = 0;
                b = 5;
            }
            if (itemsCount > 1 && !dqaVar2.d()) {
                oraVar.X0(2131232813, new jpa(this, b), fj6.M0(2131746221, r11), false, true);
            }
            if (itemsCount > 0) {
                if (dqaVar2.d()) {
                    i3 = 2131746219;
                } else {
                    i3 = 2131746220;
                }
                oraVar.X0(2131232372, new jpa(this, (byte) 6), fj6.M0(i3, r11), false, true);
            }
            if (!TextUtils.isEmpty(dqaVar2.getCurrentLang())) {
                oraVar.X0(2131232123, new jpa(this, (byte) 7), fj6.a0(r11, r11, 2131746222, h2f.H0(dqaVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            oraVar.X0(2131232128, new jpa(this, (byte) 8), fj6.M0(2131745393, null), false, true);
            oraVar.o0();
            oraVar.X0(2131232198, new jpa(this, (byte) 9), fj6.M0(2131754383, null), false, true);
            oraVar.X0(2131232123, new jpa(this, (byte) 10), fj6.M0(2131751513, null), false, true);
            return true;
        } else {
            if ((i == 8 || A0(i)) && h) {
                r15 = 1;
                oraVar2 = oraVar;
                oraVar2.X0(2131231778, new jpa(this, (byte) 2), fj6.M0(2131744227, null), false, true);
                oraVar2.o0();
            } else {
                oraVar2 = oraVar;
                r15 = 1;
            }
            i(oraVar2);
            if (!gj3.B(j)) {
                if (b2 == null || !b2.bot) {
                    oraVar2.X0(2131232092, new npa(this, i, r15), fj6.M0(2131752585, null), false, true);
                    if (this.W0 != null && !z0() && (O0 = mk7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) != null && (tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        oraVar3 = oraVar;
                        oraVar3.X0(2131232066, new jpa(this, (byte) 3), fj6.M0(2131747342, null), false, true);
                    } else {
                        oraVar3 = oraVar;
                    }
                    dsa[] dsaVarArr = this.i1;
                    if (!n0) {
                        dsa dsaVar = dsaVarArr[0];
                        if (!dsaVar.s || !dsaVar.r) {
                            boolean[] zArr = dsaVar.i;
                            if (zArr[0] && zArr[r15] && dsaVar.l) {
                                return r15;
                            }
                        }
                    }
                    oraVar3.o0();
                    final a8 q06 = oraVar3.q0(fj6.M0(2131748259, null));
                    final a8 q07 = oraVar3.q0(fj6.M0(2131748258, null));
                    if (n0) {
                        final lsa C1 = C1(i);
                        if (C1 != null && (pfbVar = C1.s) != null) {
                            q06.setChecked(pfbVar.n);
                            q07.setChecked(C1.s.o);
                        }
                        q06.setOnClickListener(new View.OnClickListener(this) {
                            public final nsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b3 = r5;
                                final lsa lsaVar = C1;
                                final a8 a8Var6 = q07;
                                final a8 a8Var7 = q06;
                                nsa nsaVar = this.b;
                                switch (b3) {
                                    case 0:
                                        nsaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                pfb pfbVar2;
                                                pfb pfbVar3;
                                                byte b4 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                lsa lsaVar2 = lsaVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (lsaVar2 != null && (pfbVar2 = lsaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            pfbVar2.n = z4;
                                                            pfbVar2.o = z5;
                                                            pfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (lsaVar2 != null && (pfbVar3 = lsaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            pfbVar3.n = z6;
                                                            pfbVar3.o = z7;
                                                            pfbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        nsaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                pfb pfbVar2;
                                                pfb pfbVar3;
                                                byte b4 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                lsa lsaVar2 = lsaVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (lsaVar2 != null && (pfbVar2 = lsaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            pfbVar2.n = z4;
                                                            pfbVar2.o = z5;
                                                            pfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (lsaVar2 != null && (pfbVar3 = lsaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            pfbVar3.n = z6;
                                                            pfbVar3.o = z7;
                                                            pfbVar3.d(true);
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
                            public final nsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b3 = r5;
                                final lsa lsaVar = C1;
                                final a8 a8Var6 = q06;
                                final a8 a8Var7 = q07;
                                nsa nsaVar = this.b;
                                switch (b3) {
                                    case 0:
                                        nsaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                pfb pfbVar2;
                                                pfb pfbVar3;
                                                byte b4 = r4;
                                                a8 a8Var8 = a8Var6;
                                                a8 a8Var9 = a8Var7;
                                                lsa lsaVar2 = lsaVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (lsaVar2 != null && (pfbVar2 = lsaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            pfbVar2.n = z4;
                                                            pfbVar2.o = z5;
                                                            pfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (lsaVar2 != null && (pfbVar3 = lsaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            pfbVar3.n = z6;
                                                            pfbVar3.o = z7;
                                                            pfbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        nsaVar.F1(a8Var7, a8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                pfb pfbVar2;
                                                pfb pfbVar3;
                                                byte b4 = r4;
                                                a8 a8Var8 = a8Var7;
                                                a8 a8Var9 = a8Var6;
                                                lsa lsaVar2 = lsaVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (lsaVar2 != null && (pfbVar2 = lsaVar2.s) != null) {
                                                            boolean z4 = a8Var9.getCheckView().a.q;
                                                            boolean z5 = a8Var8.getCheckView().a.q;
                                                            pfbVar2.n = z4;
                                                            pfbVar2.o = z5;
                                                            pfbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (lsaVar2 != null && (pfbVar3 = lsaVar2.s) != null) {
                                                            boolean z6 = a8Var9.getCheckView().a.q;
                                                            boolean z7 = a8Var8.getCheckView().a.q;
                                                            pfbVar3.n = z6;
                                                            pfbVar3.o = z7;
                                                            pfbVar3.d(true);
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
                        return r15;
                    }
                    byte b3 = dsaVarArr[0].q;
                    if (b3 != 0 && b3 != r15) {
                        z = false;
                    } else {
                        z = r15;
                    }
                    q06.setChecked(z);
                    byte b4 = dsaVarArr[0].q;
                    if (b4 != 0 && b4 != 2) {
                        z2 = false;
                    } else {
                        z2 = r15;
                    }
                    q07.setChecked(z2);
                    q06.setOnClickListener(new View.OnClickListener(this) {
                        public final nsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b5 = r4;
                            final a8 a8Var6 = q07;
                            final a8 a8Var7 = q06;
                            final nsa nsaVar = this.b;
                            switch (b5) {
                                case 0:
                                    nsaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            nsa nsaVar2 = nsaVar;
                                            switch (b6) {
                                                case 0:
                                                    nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    nsaVar2.y();
                                                    return;
                                                default:
                                                    nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    nsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    nsaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            nsa nsaVar2 = nsaVar;
                                            switch (b6) {
                                                case 0:
                                                    nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    nsaVar2.y();
                                                    return;
                                                default:
                                                    nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    nsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    q07.setOnClickListener(new View.OnClickListener(this) {
                        public final nsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b5 = r15;
                            final a8 a8Var6 = q06;
                            final a8 a8Var7 = q07;
                            final nsa nsaVar = this.b;
                            switch (b5) {
                                case 0:
                                    nsaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            a8 a8Var8 = a8Var6;
                                            a8 a8Var9 = a8Var7;
                                            nsa nsaVar2 = nsaVar;
                                            switch (b6) {
                                                case 0:
                                                    nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    nsaVar2.y();
                                                    return;
                                                default:
                                                    nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    nsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    nsaVar.F1(a8Var7, a8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            a8 a8Var8 = a8Var7;
                                            a8 a8Var9 = a8Var6;
                                            nsa nsaVar2 = nsaVar;
                                            switch (b6) {
                                                case 0:
                                                    nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    nsaVar2.y();
                                                    return;
                                                default:
                                                    nsaVar2.i1[0].q = (a8Var9.getCheckView().a.q && a8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    nsaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    return r15;
                }
                return r15;
            }
            return r15;
        }
        return true;
    }

    public final void M0(int i, String str, long j) {
        lfb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((qfb) A.h.get(c)).b = str;
        ?? tLMethod = new TLMethod();
        tLMethod.peer = mk7.w1(i3).n1(A.b);
        tLMethod.album_id = i;
        tLMethod.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, null);
        A.g(true);
    }

    public final void M1(boolean z) {
        eqa eqaVar;
        gqa gqaVar;
        boolean z2 = true;
        B(true, true);
        lc9 lc9Var = this.j0;
        if (lc9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((eqaVar = this.O) == null || !eqaVar.h()) && ((gqaVar = this.P) == null || !gqaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        lc9Var.setAlpha(f);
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

    public final void N(int i, ch9 ch9Var, boolean z) {
        pra praVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((xb6) ch9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (K0 <= ((pra) arrayList.get(i3)).b) {
                        praVar = (pra) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    praVar = null;
                    break;
                }
            }
            if (praVar == null) {
                praVar = (pra) h50.g(1, arrayList);
            }
            if (praVar != null) {
                C0(i, praVar.d, praVar.b + 1, z);
            }
        }
    }

    public final void N0(boolean z) {
        long j = this.d;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !x0()) {
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = i2[i3];
                dsa[] dsaVarArr = this.i1;
                if (!dsaVarArr[i4].h || z) {
                    long j3 = this.c1;
                    if (!gj3.B(j3)) {
                        dsaVarArr[i4].h = false;
                        ?? tLMethod = new TLMethod();
                        if (i4 == 0) {
                            byte b = dsaVarArr[i4].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tLMethod, new jv6(this, dsaVarArr[i4].p, i4, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void N1(lra lraVar) {
        boolean z;
        boolean h1 = lraVar.h.h1();
        if (h1) {
            lraVar.h.setSectionsDrawBackground(this.R1);
        }
        if (this.R1 && !h1 && lraVar.y != 15) {
            z = true;
        } else {
            z = false;
        }
        lraVar.setDrawPageBackground(z);
        if (lraVar.y == 15) {
            Drawable drawable = lraVar.S;
            if (drawable == null) {
                drawable = lraVar.getBackground();
            }
            Drawable d = tw8.d(drawable, this.k1.getCurrentAccount(), this.c1, yle.I.o());
            if (!this.R1) {
                lraVar.setWallpaper(null);
                lraVar.setBackground(d);
                lraVar.setOutlineProvider(new hk((byte) 17));
                lraVar.setClipToOutline(true);
                return;
            }
            lraVar.setBackground(null);
            lraVar.setClipToOutline(false);
            lraVar.setWallpaper(d);
            return;
        }
        lraVar.setClipToOutline(false);
        lraVar.setBackground(null);
        lraVar.setWallpaper(null);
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
        dsa[] dsaVarArr = this.i1;
        if (i == 0) {
            byte b = dsaVarArr[0].q;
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
        dsaVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, dsaVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), dsaVarArr[i].p, null, null);
    }

    public final void O1(lra lraVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i3 = lraVar.y;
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
        FrameLayout.LayoutParams d = euh.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(lraVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = lraVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        lraVar.n.setLayoutParams(d);
    }

    public final String P(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        dqa dqaVar;
        if (!p0()) {
            return fj6.M0(2131752960, null);
        }
        if (z && (dqaVar = this.N) != null) {
            return dqaVar.getBotPreviewsSubtitle();
        }
        ara araVar = this.S;
        if (araVar != null && araVar.s != null) {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < araVar.s.i.size(); i4++) {
                dc7 dc7Var = (dc7) araVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = dc7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (dc7.Y4(messageMedia.document)) {
                        i3++;
                    } else if (dc7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i3 = 0;
        }
        if (i == 0 && i3 == 0) {
            return fj6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(fj6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(fj6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public int P0() {
        return 0;
    }

    public final void P1(boolean z) {
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i < lraVarArr.length) {
                int childCount = lraVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = lraVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof cpa) {
                        ((cpa) childAt).b(false, z);
                    } else if (childAt instanceof qsa) {
                        ((qsa) childAt).j(false, z);
                    } else if (childAt instanceof fpa) {
                        ((fpa) childAt).f(false, z);
                    } else if (childAt instanceof yoa) {
                        ((yoa) childAt).e(false, z);
                    } else if (childAt instanceof sy2) {
                        ((sy2) childAt).c(false, z);
                    } else if (childAt instanceof yi3) {
                        ((yi3) childAt).c0(false, z);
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
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[1];
        float f2 = 0.0f;
        if (lraVar != null && lraVar.y == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        lra lraVar2 = lraVarArr[0];
        if (lraVar2 != null && lraVar2.y == 11) {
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

    public final lra R(int i) {
        int i3 = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i3 < lraVarArr.length) {
                lra lraVar = lraVarArr[i3];
                if (lraVar != null && lraVar.y == i) {
                    return lraVar;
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
        lra lraVar = this.b0[1];
        if (lraVar == null || lraVar.y != 11) {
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
        scaleX.scaleY(f3).withEndAction(new tpa(this, z, (byte) 0)).setDuration(420L).setInterpolator(i63.h).start();
    }

    public final void S0() {
        pfb pfbVar;
        pfb pfbVar2;
        this.w1.a();
        ara araVar = this.S;
        if (araVar != null && (pfbVar2 = araVar.s) != null && pfbVar2 != null) {
            pfbVar2.z(araVar.w);
        }
        ara araVar2 = this.T;
        if (araVar2 != null && (pfbVar = araVar2.s) != null && pfbVar != null) {
            pfbVar.z(araVar2.w);
        }
        for (msa msaVar : this.b2.values()) {
            ara araVar3 = msaVar.c;
            pfb pfbVar3 = araVar3.s;
            if (pfbVar3 != null && pfbVar3 != null) {
                pfbVar3.z(araVar3.w);
            }
        }
    }

    public final void S1() {
        boolean z;
        int i;
        pfb pfbVar;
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
                    dc7 dc7Var = (dc7) sparseArrayArr[0].valueAt(i4);
                    ara araVar = this.S;
                    if (araVar != null && (pfbVar = araVar.s) != null && !pfbVar.m(dc7Var.j1())) {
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

    public final void T0(int i, View view, dc7 dc7Var, int i3) {
        d5d d5dVar;
        String str;
        char c;
        int i4;
        int i5;
        boolean z;
        if (dc7Var != null && !t0()) {
            gqa gqaVar = this.P;
            if (gqaVar == null || !gqaVar.f) {
                int i6 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i6 = 0;
                String str2 = null;
                pfb pfbVar = null;
                if (this.r1) {
                    int i7 = 8;
                    if (i3 != 8 || p()) {
                        if (dc7.E0(dc7Var.k) == this.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.S0;
                        if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                            sparseArrayArr[c].remove(dc7Var.j1());
                            if (!dc7Var.s(null, false)) {
                                this.T0--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(dc7Var.j1(), dc7Var);
                                if (!dc7Var.s(null, false)) {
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
                        if (view instanceof cpa) {
                            cpa cpaVar = (cpa) view;
                            if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                                z2 = true;
                            }
                            cpaVar.b(z2, true);
                        } else if (view instanceof rsa) {
                            rsa rsaVar = (rsa) view;
                            if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            rsaVar.b(0, z, true);
                        } else if (view instanceof fpa) {
                            fpa fpaVar = (fpa) view;
                            if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                                z3 = true;
                            }
                            fpaVar.f(z3, true);
                        } else if (view instanceof yoa) {
                            yoa yoaVar = (yoa) view;
                            if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                                z4 = true;
                            }
                            yoaVar.e(z4, true);
                        } else if (view instanceof sy2) {
                            sy2 sy2Var = (sy2) view;
                            if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                                z5 = true;
                            }
                            sy2Var.c(z5, true);
                        } else if (view instanceof qsa) {
                            qsa qsaVar = (qsa) view;
                            if (sparseArrayArr[c].indexOfKey(dc7Var.j1()) >= 0) {
                                z6 = true;
                            }
                            qsaVar.j(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    nqa nqaVar = this.g1;
                    dsa[] dsaVarArr = this.i1;
                    e eVar = this.k1;
                    if (i3 == 0) {
                        dsa dsaVar = dsaVarArr[i3];
                        int i8 = i - dsaVar.m;
                        if (i8 >= 0 && i8 < dsaVar.a.size()) {
                            PhotoViewer.s0().U1(null, eVar, null);
                            PhotoViewer.s0().o1(dsaVarArr[i3].a, i8, this.c1, this.V0, this.d, nqaVar);
                        }
                    } else if (i3 != 2 && i3 != 4) {
                        if (i3 == 5) {
                            PhotoViewer.s0().U1(null, eVar, null);
                            int indexOf = dsaVarArr[i3].a.indexOf(dc7Var);
                            if (indexOf < 0) {
                                PhotoViewer.s0().o1(zt6.t(dc7Var), 0, 0L, 0L, 0L, nqaVar);
                            } else {
                                PhotoViewer.s0().o1(dsaVarArr[i3].a, indexOf, this.c1, this.V0, this.d, nqaVar);
                            }
                        } else if (i3 == 1) {
                            if (view instanceof cpa) {
                                cpa cpaVar2 = (cpa) view;
                                TLRPC.Document I0 = dc7Var.I0();
                                if (cpaVar2.K) {
                                    if (dc7Var.x()) {
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        int indexOf2 = dsaVarArr[i3].a.indexOf(dc7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.s0().o1(zt6.t(dc7Var), 0, 0L, 0L, 0L, nqaVar);
                                            return;
                                        }
                                        PhotoViewer.s0().o1(dsaVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, nqaVar);
                                        return;
                                    }
                                    nm.u2(dc7Var, eVar.getParentActivity(), eVar);
                                } else if (!cpaVar2.J) {
                                    dc7 message = cpaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().a0(I0, message, 0, 0);
                                    cpaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(I0);
                                    cpaVar2.f(true);
                                }
                            }
                        } else if (i3 == 3) {
                            try {
                                if (dc7.s1(dc7Var.k) != null) {
                                    d5dVar = dc7.s1(dc7Var.k).webpage;
                                } else {
                                    d5dVar = null;
                                }
                                if (d5dVar != null && !(d5dVar instanceof f5d)) {
                                    if (d5dVar.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(dc7Var) == null) {
                                            eVar.createArticleViewer(false).L(dc7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = d5dVar.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        hz3.E0(eVar, dc7Var, this.g1, d5dVar.site_name, d5dVar.description, d5dVar.url, d5dVar.embed_url, d5dVar.embed_width, d5dVar.embed_height, -1, false);
                                        return;
                                    }
                                    str = d5dVar.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((fpa) view).I;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    f1(str);
                                }
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        } else if (n0(i3)) {
                            lsa C1 = C1(i3);
                            if (C1 != null) {
                                pfbVar = C1.s;
                            }
                            if (pfbVar != null) {
                                lmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int j1 = dc7Var.j1();
                                fgb a = fgb.a(this.b0[0].h);
                                a.e = new w6a(pfbVar, (byte) 7);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                                    i6 = nm.M(68.0f);
                                }
                                a.s += i6;
                                orCreateStoryViewer.G(context, j1, pfbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof yoa) {
                        ((yoa) view).a();
                    }
                }
                J1();
            }
        }
    }

    public void T1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.T1(boolean):void");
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

    public final boolean U0(dc7 dc7Var, View view, int i, boolean z) {
        gqa gqaVar;
        char c;
        int i3;
        int i4;
        final TL_stories.StoryItem storyItem;
        byte b;
        ara araVar;
        pfb pfbVar;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && dc7Var != null && ((gqaVar = this.P) == null || !gqaVar.f)) {
                nm.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                int i5 = 8;
                if (z && ((A0(getClosestTab()) || getClosestTab() == 8) && !this.r1)) {
                    if (view instanceof qsa) {
                        qsa qsaVar = (qsa) view;
                        qsaVar.k(qsaVar.r, qsaVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = dc7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean A0 = A0(getClosestTab());
                        h16 L = h16.L(eVar, view);
                        h16 M = L.M();
                        M.b(2131231249, fj6.M0(2131753710, null), new hp1(L, (byte) 0), false);
                        M.k();
                        h16.e(M, getStoriesController().A(j, true), hashSet, true, new uka(this, storyItem2, L, (byte) 3), new bw0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231778, fj6.M0(2131744225, null), new d30(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232372, fj6.M0(2131744209, null), new xma(this, dc7Var, view, i, (byte) 3), false);
                        if (A0) {
                            int z1 = z1(getClosestTab());
                            String v = getStoriesController().v(z1, j);
                            L.b(2131232813, fj6.M0(2131744210, null), new npa(this, z1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232344, fj6.M0(2131744211, null), new xma(this, z1, storyItem, v, (byte) 4), false);
                            b = 3;
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (araVar = this.S) != null && (pfbVar = araVar.s) != null) {
                                if (pfbVar.m(storyItem.id)) {
                                    L.b(2131231008, fj6.M0(2131744207, null), new Runnable(this) {
                                        public final nsa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            nsa nsaVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.u1, nsaVar.getContext());
                                                    String M0 = fj6.M0(2131751410, null);
                                                    ze zeVar = alertDialog$Builder.a;
                                                    zeVar.V = M0;
                                                    zeVar.X = fj6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(fj6.M0(2131751521, null), new zpa(nsaVar, storyItem3));
                                                    alertDialog$Builder.g(fj6.M0(2131752532, null), new xha((byte) 10));
                                                    zeVar.show();
                                                    zeVar.i();
                                                    return;
                                                case 1:
                                                    nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    nsaVar.J0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231004, fj6.M0(2131744212, null), new Runnable(this) {
                                        public final nsa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            nsa nsaVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.u1, nsaVar.getContext());
                                                    String M0 = fj6.M0(2131751410, null);
                                                    ze zeVar = alertDialog$Builder.a;
                                                    zeVar.V = M0;
                                                    zeVar.X = fj6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(fj6.M0(2131751521, null), new zpa(nsaVar, storyItem3));
                                                    alertDialog$Builder.g(fj6.M0(2131752532, null), new xha((byte) 10));
                                                    zeVar.show();
                                                    zeVar.i();
                                                    return;
                                                case 1:
                                                    nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    nsaVar.J0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            b = 3;
                            L.b(2131232066, fj6.M0(2131744217, null), new Runnable(this) {
                                public final nsa b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b2 = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    nsa nsaVar = this.b;
                                    switch (b2) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.u1, nsaVar.getContext());
                                            String M0 = fj6.M0(2131751410, null);
                                            ze zeVar = alertDialog$Builder.a;
                                            zeVar.V = M0;
                                            zeVar.X = fj6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(fj6.M0(2131751521, null), new zpa(nsaVar, storyItem3));
                                            alertDialog$Builder.g(fj6.M0(2131752532, null), new xha((byte) 10));
                                            zeVar.show();
                                            zeVar.i();
                                            return;
                                        case 1:
                                            nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            nsaVar.J0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232123, fj6.M0(2131751521, null), new Runnable(this) {
                            public final nsa b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                nsa nsaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nsaVar.u1, nsaVar.getContext());
                                        String M0 = fj6.M0(2131751410, null);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.V = M0;
                                        zeVar.X = fj6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(fj6.M0(2131751521, null), new zpa(nsaVar, storyItem3));
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), new xha((byte) 10));
                                        zeVar.show();
                                        zeVar.i();
                                        return;
                                    case 1:
                                        nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        nsaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        nsaVar.J0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = b;
                        L.u = true;
                        L.v = true;
                        L.S = true;
                        L.T = b;
                        Point point = nm.q;
                        int min = Math.min((int) (Math.min(point.x, point.y) * 0.6777f), (int) (((Math.max(point.x, point.y) * 0.4333f) * 3.0f) / 4.0f));
                        L.U = min;
                        L.V = (min << 2) / b;
                        L.t = true;
                        L.g0 = true;
                        L.o0 = true;
                        L.c0();
                        return true;
                    }
                } else {
                    if (dc7.E0(dc7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(dc7Var.j1(), dc7Var);
                    if (!dc7Var.s(null, false)) {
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
                    if (view instanceof cpa) {
                        ((cpa) view).b(true, true);
                    } else if (view instanceof rsa) {
                        ((rsa) view).b(i, true, true);
                    } else if (view instanceof fpa) {
                        ((fpa) view).f(true, true);
                    } else if (view instanceof yoa) {
                        ((yoa) view).e(true, true);
                    } else if (view instanceof sy2) {
                        ((sy2) view).c(true, true);
                    } else if (view instanceof qsa) {
                        ((qsa) view).j(true, true);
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
        lra lraVar = this.b0[0];
        if (s0(lraVar)) {
            vd5 vd5Var = lraVar.O;
            ud5 ud5Var = vd5Var.b;
            ch9 ch9Var = vd5Var.a;
            if (vd5Var.e == 0 && vd5Var.c.g(i3) >= 0 && ch9Var.getWidth() > 0 && ch9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(ch9Var.getHeight(), ud5Var.r0()));
                float height2 = ch9Var.getHeight() - ch9Var.getPaddingBottom();
                float width = ch9Var.getWidth() / 2.0f;
                if (height2 > max) {
                    height = (max + height2) / 2.0f;
                } else {
                    height = ch9Var.getHeight() / 2.0f;
                }
                if (ud5Var.K(height)) {
                    wd5 wd5Var = vd5Var.d;
                    if (wd5Var.e == 2) {
                        wd5Var.e = (byte) 3;
                        wd5Var.g = -1;
                        wd5Var.f = -1;
                    }
                    if (vd5Var.b(width, height)) {
                        vd5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (s0(lraVar)) {
            lraVar.s.x1(i3);
            lraVar.h.e0();
            nm.a4(lraVar.h);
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
            lra[] lraVarArr = this.b0;
            boolean z = false;
            lra lraVar = lraVarArr[0];
            if (lraVar != null) {
                boolean n0 = n0(lraVar.y);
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
                        apa.C(T);
                    } else if (Y(lraVarArr[0].y) >= 5 || A0(lraVarArr[0].y)) {
                        apa.G(T);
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
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && i0(lraVar.y)) {
            f2 = 0.0f + f;
        }
        lra lraVar2 = lraVarArr[0];
        if (lraVar2 != null && i0(lraVar2.y)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void W0(float f) {
        lra lraVar;
        int i;
        int i3;
        lra lraVar2;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        lra[] lraVarArr = this.b0;
        if (i4 != 0 || lraVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                lraVarArr[0].setTranslationX((-f) * lraVar2.getMeasuredWidth());
                lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() - (lraVarArr[0].getMeasuredWidth() * f));
            } else {
                lraVarArr[0].setTranslationX(lraVar.getMeasuredWidth() * f);
                lraVarArr[1].setTranslationX((lraVarArr[0].getMeasuredWidth() * f) - lraVarArr[0].getMeasuredWidth());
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
                lra lraVar3 = lraVarArr[0];
                lraVarArr[0] = lraVarArr[1];
                lraVarArr[1] = lraVar3;
                lraVar3.setVisibility(8);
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
            lra[] lraVarArr = this.b0;
            boolean z = false;
            lra lraVar = lraVarArr[0];
            if (lraVar != null) {
                if (!this.d1 || !n0(lraVar.y)) {
                    boolean n0 = n0(lraVarArr[0].y);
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
                            apa.C(T);
                        } else if (Y(lraVarArr[0].y) >= 5 || A0(lraVarArr[0].y)) {
                            apa.G(T);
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
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && w0(lraVar.y) && lraVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        lra lraVar2 = lraVarArr[0];
        if (lraVar2 != null && w0(lraVar2.y) && lraVarArr[0].y != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final int Y(int i) {
        lsa C1;
        pfb pfbVar;
        if (n0(i) && (C1 = C1(i)) != null && (pfbVar = C1.s) != null) {
            return pfbVar.g();
        }
        return 0;
    }

    public final int Z(int i) {
        float f;
        gqa gqaVar = this.P;
        if (gqaVar != null && (A0(i) || i == 8)) {
            f = gqaVar.getVisibilityFactor() * nm.M(40.0f);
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
        jsa jsaVar = this.T.x;
        if (jsaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            jsaVar.b(z4);
        }
        jsa jsaVar2 = this.S.x;
        if (jsaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            jsaVar2.b(z3);
        }
        for (msa msaVar : this.b2.values()) {
            ara araVar = msaVar.c;
            if (araVar.s != null) {
                jsa jsaVar3 = araVar.x;
                if (z && getClosestTab() == msaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jsaVar3.b(z2);
            }
        }
        r7 r7Var = this.e0;
        if (r7Var != null) {
            dt1 dt1Var = this.A0;
            if (dt1Var != null && dt1Var.a() && getSelectedTab() == 11) {
                i = 2131745397;
            } else {
                i = 2131745365;
            }
            r7Var.setSearchFieldHint(fj6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public void a1(float f) {
        R0();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.ui));
        hashSet.add(Integer.valueOf(yle.X5));
        hashSet.add(Integer.valueOf(yle.si));
        hashSet.add(Integer.valueOf(yle.ti));
        hashSet.add(Integer.valueOf(yle.E6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.kj));
        hashSet.add(Integer.valueOf(yle.ri));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.di));
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.r7));
        hashSet.add(Integer.valueOf(yle.n7));
        hashSet.add(Integer.valueOf(yle.q7));
        hashSet.add(Integer.valueOf(yle.Vd));
        hashSet.add(Integer.valueOf(yle.hd));
    }

    public final void b1(int i, long j, e eVar) {
        new gca(eVar, j, this.f1[1], new bv7(this, j, i, (byte) 2)).show();
    }

    public final float c0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i3 >= lraVarArr.length) {
                break;
            }
            lra lraVar = lraVarArr[i3];
            if (lraVar != null) {
                int i5 = lraVar.y;
                if ((z && i == 8 && A0(i5)) || i5 == i) {
                    i4++;
                    width = lraVarArr[i3].getTranslationX();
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
        qk.s0(eVar, fj6.M0(2131751521, null), nm.X2(fj6.a0(null, null, 2131744215, getStoriesController().v(i, j))), fj6.M0(2131751521, null), true, new hz1(this, j, i, (byte) 6));
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i3 < lraVarArr.length) {
                lra lraVar = lraVarArr[i3];
                if (lraVar != null) {
                    int i4 = lraVar.y;
                    if ((z && i == 8 && A0(i4)) || i4 == i) {
                        f = (1.0f - Math.abs(lraVarArr[i3].getTranslationX() / getWidth())) + f;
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
        ule resourceProvider = eVar.getResourceProvider();
        ch chVar = new ch(this, j, i, (byte) 6);
        Pattern pattern = qk.a;
        qk.O(context, eVar, fj6.M0(2131744202, null), fj6.M0(2131744201, null), fj6.M0(2131744200, null), v, 12, fj6.M0(2131745809, null), resourceProvider, chVar);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        sqa sqaVar = this.z0;
        if (sqaVar != null) {
            canvas.save();
            canvas.translate(sqaVar.getX(), sqaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        sa1 sa1Var = this.I0;
        if (sa1Var != null) {
            int i = sa1Var.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(sa1Var.getX(), sa1Var.getY());
                sa1Var.setDrawOverlay(true);
                sa1Var.draw(canvas);
                sa1Var.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof lra) && this.V1 < this.T1) {
            canvas.save();
            canvas.clipRect(0, -this.V1, getWidth(), getHeight() + this.U1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.I0 && this.G0 == null) {
            canvas.save();
            lra[] lraVarArr = this.b0;
            float top = lraVarArr[0].getTop();
            gqa gqaVar = this.P;
            if (gqaVar != null && ((i = lraVarArr[0].y) == 8 || A0(i))) {
                top -= gqaVar.getVisualHeight();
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
        ule uleVar = this.u1;
        if (uleVar != null) {
            return uleVar.h(i);
        }
        return yle.v0(null, i, false);
    }

    public final void e1(int i, boolean z) {
        lra[] lraVarArr = this.b0;
        if (lraVarArr[0].y == i) {
            return;
        }
        lra lraVar = lraVarArr[1];
        lraVar.y = i;
        lraVar.setVisibility(0);
        k0();
        E1(true);
        this.a1 = z;
        Z0();
        m(!w0(i));
        M1(true);
    }

    public final void f(View view) {
        lra[] lraVarArr = this.b0;
        addView(view, Math.max(indexOfChild(lraVarArr[0]), indexOfChild(lraVarArr[1])) + 1, euh.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final void f1(String str) {
        boolean I3 = nm.I3(str);
        e eVar = this.k1;
        if (I3) {
            qk.n0(eVar, str, true, true);
        } else {
            f21.u(eVar.getParentActivity(), str);
        }
    }

    public final SpannableStringBuilder g() {
        if (this.N1 == null) {
            this.N1 = new SpannableStringBuilder();
            boolean p0 = p0();
            SpannableStringBuilder spannableStringBuilder = this.N1;
            if (p0) {
                spannableStringBuilder.append((CharSequence) fj6.M0(2131746233, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new to2(2131231152, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) fj6.M0(2131744229, null));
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

    public SparseArray<dc7> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        lra lraVar;
        lra lraVar2;
        boolean z;
        boolean z2;
        pfb pfbVar;
        pfb pfbVar2;
        float f = 1.0f;
        lra[] lraVarArr = this.b0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (lraVar2 = lraVarArr[1]) != null && lraVar.r != null && lraVar2.r != null) {
            int i = lraVar.y;
            int i3 = lraVar2.y;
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
                float visibilityFactor = 1.0f - lraVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - lraVarArr[1].r.getVisibilityFactor();
                lsa C1 = C1(lraVarArr[0].y);
                if (i == 8 || (C1 != null && (pfbVar2 = C1.s) != null && pfbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                lsa C12 = C1(i3);
                if (i3 != 8 && (C12 == null || (pfbVar = C12.s) == null || pfbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return nm.V1(visibilityFactor, f, Math.abs(lraVarArr[0].getTranslationX() / lraVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[1];
        if (lraVar != null && lraVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return lraVarArr[1].y;
            }
            if (Math.abs(lraVarArr[1].getTranslationX()) < lraVarArr[1].getMeasuredWidth() / 2.0f) {
                return lraVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public ch9 getCurrentListView() {
        zqa zqaVar;
        lra lraVar = this.b0[0];
        int i = lraVar.y;
        if (i == 13) {
            return this.N.getCurrentListView();
        }
        if (i == 14) {
            return this.O.getCurrentListView();
        }
        if (i == 12 && (zqaVar = this.M) != null) {
            return zqaVar.a.E0;
        }
        return lraVar.h;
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

    public lc9 getSearchOptionsItem() {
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
        gqa gqaVar = this.P;
        if (gqaVar != null && currentTabId == 8) {
            int currentAlbumId = gqaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return A1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public mdc getStoriesArea() {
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
            lra[] lraVarArr = this.b0;
            if (i < lraVarArr.length) {
                lra lraVar = lraVarArr[i];
                if (lraVar != null) {
                    f = ((1.0f - Math.abs(lraVar.getTranslationX() / getWidth())) * lraVar.y) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<cne> getThemeDescriptions() {
        ArrayList<cne> arrayList = new ArrayList<>();
        arrayList.add(new cne(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.t6));
        int i = yle.t8;
        arrayList.add(new cne(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        r7 r7Var = this.l0;
        if (r7Var != null) {
            arrayList.add(new cne(r7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        }
        r7 r7Var2 = this.k0;
        if (r7Var2 != null) {
            arrayList.add(new cne(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = yle.s8;
        ImageView imageView = this.t0;
        arrayList.add(new cne(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (bne) null, i3));
        arrayList.add(new cne(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (bne) null, yle.pi));
        sqa sqaVar = this.z0;
        arrayList.add(new cne(sqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.oi));
        arrayList.add(new cne(sqaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.ni));
        arrayList.add(new cne(sqaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.qi));
        sa1 sa1Var = this.I0;
        if (sa1Var != null) {
            arrayList.add(new cne(sa1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bne) null, yle.p7));
            arrayList.add(new cne(sa1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bne) null, yle.o7));
            arrayList.add(new cne(sa1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (bne) null, yle.s7));
            arrayList.add(new cne(sa1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (bne) null, yle.u7));
        }
        final int i4 = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i4 < lraVarArr.length) {
                bne bneVar = new bne() {
                    @Override
                    public final void b() {
                        lra[] lraVarArr2 = nsa.this.b0;
                        int i5 = i4;
                        kqa kqaVar = lraVarArr2[i5].h;
                        if (kqaVar != null) {
                            int childCount = kqaVar.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                View childAt = lraVarArr2[i5].h.getChildAt(i6);
                                if (childAt instanceof rsa) {
                                    rsa rsaVar = (rsa) childAt;
                                    for (int i7 = 0; i7 < 6; i7++) {
                                        rsaVar.a[i7].e.invalidate();
                                    }
                                } else if (childAt instanceof l59) {
                                    ((l59) childAt).x(0);
                                } else if (childAt instanceof q9f) {
                                    ((q9f) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new cne(lraVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
                arrayList.add(new cne(lraVarArr[i4].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.c6));
                arrayList.add(new cne(lraVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
                int i5 = yle.b6;
                arrayList.add(new cne(lraVarArr[i4].h, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, i5));
                arrayList.add(new cne(lraVarArr[i4].h, 0, new Class[]{q9f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, bneVar, yle.h6));
                arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.I7));
                arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.J7));
                arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.K7));
                arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.L7));
                arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.M7));
                arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.N7));
                arrayList.add(new cne((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, bneVar, yle.O7));
                int i6 = yle.c7;
                arrayList.add(new cne(lraVarArr[i4].h, 8192, new Class[]{cpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i6));
                int i7 = yle.e7;
                arrayList.add(new cne(lraVarArr[i4].h, 16384, new Class[]{cpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i7));
                arrayList.add(new cne(lraVarArr[i4].h, 8, new Class[]{cpa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bne) null, yle.ij));
                arrayList.add(new cne(lraVarArr[i4].h, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, i5));
                arrayList.add(new cne(lraVarArr[i4].h, 8192, new Class[]{yoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i6));
                arrayList.add(new cne(lraVarArr[i4].h, 16384, new Class[]{yoa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i7));
                arrayList.add(new cne(lraVarArr[i4].h, 8192, new Class[]{fpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i6));
                arrayList.add(new cne(lraVarArr[i4].h, 16384, new Class[]{fpa.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i7));
                arrayList.add(new cne(lraVarArr[i4].h, 8192, new Class[]{rsa.class}, (Paint) null, (Drawable[]) null, bneVar, i6));
                arrayList.add(new cne(lraVarArr[i4].h, 16384, new Class[]{rsa.class}, (Paint) null, (Drawable[]) null, bneVar, i7));
                arrayList.add(new cne(lraVarArr[i4].h, 0, new Class[]{sy2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (bne) null, yle.ui));
                arrayList.add(new cne(lraVarArr[i4].h, 8192, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, bneVar, i6));
                arrayList.add(new cne(lraVarArr[i4].h, 16384, new Class[]{sy2.class}, (Paint) null, (Drawable[]) null, bneVar, i7));
                arrayList.add(new cne(lraVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (bne) null, yle.V6));
                arrayList.add(new cne(lraVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
                arrayList.add(new cne(lraVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.s6));
                i4++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(ora oraVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = faf.p(mk7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)));
        } else {
            K = qe2.K(mk7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        zt6.x(sb, mk7.w1(eVar.getCurrentAccount()).S2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        oraVar.X0(2131231770, new uka(this, sb2, eVar, (byte) 2), fj6.M0(2131744208, null), false, true);
    }

    public final boolean h0() {
        SparseArray[] sparseArrayArr;
        dc7 dc7Var;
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
                if (num.intValue() > 0 && (dc7Var = (dc7) sparseArrayArr[i].get(num.intValue())) != null && (message = dc7Var.k) != null && message.noforwards) {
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
        ara araVar = this.S;
        if (araVar != null && araVar.s != null) {
            e eVar = this.k1;
            if (z && arrayList.size() > eVar.getMessagesController().r4.H2.f()) {
                h50.w(fj6.G(eVar.getMessagesController().r4.H2.f(), "StoriesPinLimit", new Object[0]), v41.b0(eVar), 2131623982, 36);
                return;
            }
            pfb pfbVar = araVar.s;
            int i = pfbVar.c;
            ArrayList arrayList2 = pfbVar.g;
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
            if (arrayList3.size() > mk7.w1(i).r4.H2.f()) {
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
                    pfbVar.d(true);
                    yde ydeVar = new yde();
                    ydeVar.id.addAll(arrayList2);
                    ydeVar.peer = mk7.w1(i).n1(pfbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(ydeVar, new bg1((byte) 13));
                }
                z4 = z2;
            }
            if (z4) {
                h50.w(fj6.G(eVar.getMessagesController().r4.H2.f(), "StoriesPinLimit", new Object[0]), v41.b0(eVar), 2131623982, 36);
            } else if (z) {
                v41.b0(eVar).I(2131624071, nm.X2(fj6.G(arrayList.size(), "StoriesPinned", new Object[0])), fj6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                h50.w(fj6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), v41.b0(eVar), 2131624077, 36);
            }
        }
    }

    public final void i(ora oraVar) {
        float f;
        final View[] viewArr = {oraVar.X0(2131232453, new Runnable(this) {
            public final nsa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                nsa nsaVar = this.b;
                switch (b) {
                    case 0:
                        nsaVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        nsaVar.W1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, fj6.M0(2131748256, null), false, false), oraVar.X0(2131232454, new Runnable(this) {
            public final nsa b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                nsa nsaVar = this.b;
                switch (b) {
                    case 0:
                        nsaVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        nsaVar.W1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, fj6.M0(2131748255, null), false, false)};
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
        lra lraVar;
        dqa dqaVar;
        int i3;
        int i4;
        int closestTab = getClosestTab();
        sqa sqaVar = this.z0;
        SparseIntArray sparseIntArray = sqaVar.S;
        int i5 = sqaVar.n;
        int i6 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i7 = sparseIntArray.get(i5 + i, -1);
        gqa gqaVar = this.P;
        if (gqaVar != null) {
            if (!A0(closestTab) && closestTab != 8) {
                if (A0(i7) || i7 == 8) {
                    i6 = gqaVar.getCurrentAlbumId();
                }
            } else {
                pjf pjfVar = gqaVar.b;
                SparseIntArray sparseIntArray2 = pjfVar.f0;
                int i8 = pjfVar.J;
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
                lra[] lraVarArr = this.b0;
                lra lraVar2 = lraVarArr[0];
                if (lraVar2 != null && lraVar2.y == 13 && (dqaVar = this.N) != null) {
                    qs0 qs0Var = dqaVar.n;
                    if (!z) {
                    }
                }
                lra lraVar3 = lraVarArr[0];
                eqa eqaVar = this.O;
                if (lraVar3 != null && lraVar3.y == 14 && eqaVar != null) {
                    qs0 qs0Var2 = eqaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (lraVar = lraVarArr[0]) == null || lraVar.y != 13) && ((eqaVar == null || !eqaVar.h()) && (gqaVar == null || !gqaVar.f))) {
                    M1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    k0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    sqaVar.setEnabled(false);
                    lra lraVar4 = lraVarArr[1];
                    lraVar4.y = i7;
                    lraVar4.setVisibility(0);
                    this.a1 = z;
                    E1(true);
                    if (z) {
                        lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth());
                    } else {
                        lraVarArr[1].setTranslationX(-lraVarArr[0].getMeasuredWidth());
                    }
                    a1(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void j(kqa kqaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = kqaVar.getChildCount();
        lp4 lp4Var = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = kqaVar.getChildAt(i3);
            if (childAt instanceof lp4) {
                lp4Var = childAt;
            }
        }
        if (lp4Var != null) {
            kqaVar.removeView(lp4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new wqa(this, kqaVar, sparseBooleanArray, lp4Var, i));
    }

    public final boolean j0() {
        ArrayList arrayList;
        eqa eqaVar = this.O;
        if (eqaVar != null && eqaVar.h()) {
            return eqaVar.g();
        }
        gqa gqaVar = this.P;
        if (gqaVar != null && gqaVar.f) {
            if (!gqaVar.a()) {
                lsa reorderingAlbumAdapter = getReorderingAlbumAdapter();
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
    public final void k(yi3 yi3Var) {
        int i;
        e eVar = this.k1;
        if (eVar != null && eVar.getMessagesController().S1().J(yi3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            lmb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = yi3Var.getDialogId();
            fgb a = fgb.a((ch9) yi3Var.getParent());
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
        pm1 pm1Var = this.B0;
        if (pm1Var.getTag() == null) {
            return;
        }
        pm1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(pm1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(pm1Var, View.TRANSLATION_Y, (-nm.M(48.0f)) + this.F0));
        this.C0.setInterpolator(i63.g);
        this.C0.addListener(new tqa(this, (byte) 0));
        this.C0.start();
    }

    public final void k1(gh9 gh9Var) {
        if (gh9Var instanceof isa) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (gh9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            xra xraVar = this.y;
            if (gh9Var == xraVar) {
                xraVar.r = null;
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
        lc9 lc9Var = this.j0;
        if (lc9Var != null && this.M1 != z) {
            this.M1 = z;
            if (!z && lc9Var.getAnimatedDrawable().e0 < 20) {
                lc9Var.getAnimatedDrawable().L(0);
            } else {
                ic9 animatedDrawable = lc9Var.getAnimatedDrawable();
                if (this.M1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            lc9Var.getAnimatedDrawable().start();
        }
    }

    public boolean m0() {
        return !(this instanceof hl5);
    }

    public final void m1(int i) {
        sqa sqaVar;
        if (!this.C1 && (sqaVar = this.z0) != null) {
            this.R0 = true;
            sqaVar.h(null, i, sqaVar.T.get(i));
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
        sqa sqaVar = this.z0;
        if (sqaVar != null) {
            if (A0(i)) {
                i3 = 8;
            } else {
                i3 = i;
            }
            sqaVar.j(f, i3);
        }
        gqa gqaVar = this.P;
        if (gqaVar != null) {
            pjf pjfVar = gqaVar.b;
            if (A0(i)) {
                pjfVar.h(f, z1(i));
            } else if (i == 8) {
                pjfVar.h(f, 0);
            }
        }
    }

    public boolean o0() {
        return false;
    }

    public final void o1(ArrayList arrayList, dxb dxbVar) {
        int i = 0;
        while (true) {
            lra[] lraVarArr = this.b0;
            if (i < lraVarArr.length) {
                lra lraVar = lraVarArr[i];
                if (lraVar.y != 7 || lraVar.h.getAdapter() == null || lraVarArr[i].h.getAdapter().b() == 0 || this.k1.getMessagesController().S1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.d == 0) {
                    cra craVar = this.Q;
                    craVar.d = dxbVar;
                    craVar.e = arrayList;
                }
                T1(true);
                for (int i3 = 0; i3 < lraVarArr.length; i3++) {
                    lra lraVar2 = lraVarArr[i3];
                    if (lraVar2.y == 7 && lraVar2.h.getAdapter() != null) {
                        nm.t2(lraVarArr[i3].h);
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
            lra[] lraVarArr = this.b0;
            if (i < lraVarArr.length) {
                kqa kqaVar = lraVarArr[i].h;
                if (kqaVar != null) {
                    kqaVar.getViewTreeObserver().addOnPreDrawListener(new xqa(this, i, (byte) 0));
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
        nsa nsaVar;
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i);
        fra fraVar = this.s1;
        int i7 = 0;
        if (fraVar.f() != null) {
            i4 = fraVar.f().getHeight();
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
                if (childAt instanceof lra) {
                    nsaVar = this;
                    i5 = i;
                    nsaVar.measureChildWithMargins(childAt, i5, 0, View.MeasureSpec.makeMeasureSpec(i4, 1073741824), 0);
                    kqa kqaVar = ((lra) childAt).h;
                    kqaVar.setPadding(kqaVar.getPaddingLeft(), kqaVar.i3, kqaVar.getPaddingRight(), kqaVar.j3);
                } else {
                    nsaVar = this;
                    i5 = i;
                    i6 = i3;
                    nsaVar.measureChildWithMargins(childAt, i5, 0, i6, 0);
                    i7++;
                    this = nsaVar;
                    i = i5;
                    i3 = i6;
                }
            } else {
                nsaVar = this;
                i5 = i;
            }
            i6 = i3;
            i7++;
            this = nsaVar;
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
                    an5 an5Var = this.t1;
                    if (an5Var != null) {
                        an5Var.f(true);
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
                    lra[] lraVarArr = this.b0;
                    if (z3 && (!this.a1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!i1(motionEvent, z)) {
                            this.n1 = true;
                            this.m1 = false;
                            lraVarArr[0].setTranslationX(0.0f);
                            lra lraVar = lraVarArr[1];
                            if (this.a1) {
                                i3 = lraVarArr[0].getMeasuredWidth();
                            } else {
                                i3 = -lraVarArr[0].getMeasuredWidth();
                            }
                            lraVar.setTranslationX(i3);
                            n1(0.0f, lraVarArr[1].y);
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
                        lraVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() + x);
                        } else {
                            lraVarArr[1].setTranslationX(x - lraVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / lraVarArr[0].getMeasuredWidth();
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
                        n1(abs2, lraVarArr[1].y);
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
            k2d b2 = mk7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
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
        k2d b2;
        long j = this.c1;
        if (j > 0 && (b2 = mk7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot) {
            return true;
        }
        return false;
    }

    public final void p1(int i, int i3, int i4, int i5) {
        lra[] lraVarArr;
        boolean z;
        boolean z2 = true;
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        eqa eqaVar = this.O;
        if (eqaVar != null) {
            if (eqaVar.Q != i3 || eqaVar.R != i4) {
                eqaVar.Q = i3;
                eqaVar.R = i4;
                if (i3 == 0 && i4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                eqaVar.setClipChildren(z);
                eqaVar.h.setClipChildren((i3 == 0 && i4 == 0) ? false : false);
                eqaVar.q();
            }
            K1();
        }
        for (lra lraVar : this.b0) {
            if (lraVar != null) {
                lraVar.setClipChildren(false);
                N1(lraVar);
                setPageOverscan(lraVar.h);
                int paddingTop = lraVar.h.getPaddingTop();
                kqa kqaVar = lraVar.h;
                int paddingLeft = kqaVar.getPaddingLeft();
                kqa kqaVar2 = lraVar.h;
                int V = V(lraVar.y);
                kqaVar2.k3 = V;
                int paddingRight = lraVar.h.getPaddingRight();
                kqa kqaVar3 = lraVar.h;
                int U = U(z0());
                kqaVar3.l3 = U;
                kqaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - lraVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    nm.K(lraVar.h, new lpa(lraVar, paddingTop2, (byte) 0));
                }
                lraVar.r.setPadding(0, i, 0, i5);
                zqa zqaVar = this.M;
                if (zqaVar != null && zqaVar.getParent() == lraVar) {
                    r1(nm.M(56.0f) + i, zqaVar);
                }
                dqa dqaVar = this.N;
                if (dqaVar != null && dqaVar.getParent() == lraVar) {
                    r1(i, dqaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public boolean q() {
        return !(this instanceof hl5);
    }

    public final boolean q0() {
        e eVar;
        if (this.W0 != null && (eVar = this.k1) != null) {
            return qe2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
        }
        return false;
    }

    public final void q1(int i, boolean z) {
        this.r0.a(i, z);
        gva gvaVar = this.f;
        if (gvaVar != null) {
            gvaVar.a0(i, z);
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
        lra lraVar;
        lra[] lraVarArr = this.b0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null) {
            boolean n0 = n0(lraVar.y);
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
            gva gvaVar = this.f;
            if (gvaVar != null) {
                if (z) {
                    S1();
                    gvaVar.h0();
                } else {
                    gvaVar.M();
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
            this.E1.addListener(new uqa(this, z, (byte) 0));
            this.E1.start();
            if (z) {
                S1();
            }
        }
    }

    public void setChatInfo(dxb dxbVar) {
        boolean z;
        int i;
        dxb dxbVar2 = this.W0;
        if (dxbVar2 != null && dxbVar2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.W0 = dxbVar;
        if (dxbVar != null) {
            long j = dxbVar.migrated_from_chat_id;
            if (j != 0 && this.V0 == 0) {
                this.V0 = -j;
                int i3 = 0;
                while (true) {
                    dsa[] dsaVarArr = this.i1;
                    if (i3 >= dsaVarArr.length) {
                        break;
                    }
                    if (dsaVarArr[i3].b[1].size() == 0) {
                        dsa dsaVar = dsaVarArr[i3];
                        dsaVar.j[1] = this.W0.migrated_from_max_id;
                        dsaVar.i[1] = false;
                    }
                    i3++;
                }
            }
        }
        dxb dxbVar3 = this.W0;
        if (dxbVar3 != null && z != dxbVar3.stories_pinned_available) {
            sqa sqaVar = this.z0;
            if (sqaVar != null) {
                if (o0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                sqaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(an5 an5Var) {
        this.t1 = an5Var;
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
                sqa sqaVar = this.z0;
                int currentTabId = sqaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && q0() && currentTabId != sqaVar.getFirstTabId()) {
                    int firstTabId = sqaVar.getFirstTabId();
                    sqaVar.setInitialTabId(firstTabId);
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
            lra[] lraVarArr = this.b0;
            if (i7 >= lraVarArr.length) {
                break;
            }
            lraVarArr[i7].setTranslationY(this.B1);
            i7++;
        }
        dn3 dn3Var = this.G0;
        if (dn3Var != null) {
            if (dn3Var != null) {
                dn3Var.setTranslationY(this.B1);
            }
        } else {
            sa1 sa1Var = this.I0;
            if (sa1Var != null) {
                sa1Var.setTranslationY(nm.M(48.0f) + i3);
            }
        }
        this.F0 = i3;
        pm1 pm1Var = this.B0;
        if (pm1Var.getTag() == null) {
            i6 = -nm.M(48.0f);
        }
        pm1Var.setTranslationY(i6 + this.F0);
    }

    public void setPagesGlassEngine(d65 d65Var) {
        lra[] lraVarArr;
        this.W1 = d65Var;
        eqa eqaVar = this.O;
        if (eqaVar != null) {
            eqaVar.setGlassEngine(d65Var);
        }
        for (lra lraVar : this.b0) {
            if (lraVar != null) {
                lraVar.h.setCaptureSectionsDecoratorAllowed(true);
                d65Var.b(lraVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            lra[] lraVarArr = this.b0;
            if (lraVarArr != null) {
                for (lra lraVar : lraVarArr) {
                    if (lraVar != null) {
                        kqa kqaVar = lraVar.h;
                        int paddingLeft = kqaVar.getPaddingLeft();
                        kqa kqaVar2 = lraVar.h;
                        int i3 = kqaVar2.i3;
                        int paddingRight = kqaVar2.getPaddingRight();
                        kqa kqaVar3 = lraVar.h;
                        int U = U(z0());
                        kqaVar3.l3 = U;
                        kqaVar.setPadding(paddingLeft, i3, paddingRight, U);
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
                lra[] lraVarArr = this.b0;
                if (i < lraVarArr.length) {
                    I1(lraVarArr[i], true);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUserInfo(l2d l2dVar) {
        boolean z;
        l2d l2dVar2 = this.X0;
        if (l2dVar2 != null && l2dVar2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.X0 = l2dVar;
        T1(true);
        if (l2dVar != null && z != l2dVar.stories_pinned_available) {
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
            lra[] lraVarArr = this.b0;
            if (i4 >= lraVarArr.length) {
                break;
            }
            p42 p42Var = lraVarArr[i4].r;
            int measuredHeight = getMeasuredHeight();
            lra lraVar = lraVarArr[i4];
            p42 p42Var2 = lraVar.r;
            int i5 = lraVar.y;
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
            if (p42Var2.a.getMeasuredHeight() > 0) {
                M = p42Var2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = nm.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, nm.M(30.0f) + (((M3 << 1) + M) - (p42Var2.getPaddingTop() - p42Var2.getPaddingBottom()))))) / 2.0f;
            p42Var.setTranslationY(f2);
            lraVarArr[i4].n.setTranslationY(-f2);
            i4++;
        }
        dqa dqaVar = this.N;
        if (dqaVar != null) {
            dqaVar.setVisibleHeight(i);
        }
        eqa eqaVar = this.O;
        if (eqaVar != null) {
            eqaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        lra lraVar;
        lra[] lraVarArr = this.b0;
        if (lraVarArr != null && (lraVar = lraVarArr[0]) != null && (!this.d1 || !n0(lraVar.y))) {
            boolean n0 = n0(lraVarArr[0].y);
            int i = this.f1[n0 ? 1 : 0];
            if (i != T(n0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        lra[] lraVarArr = this.b0;
        if (lraVarArr == null) {
            return false;
        }
        for (lra lraVar : lraVarArr) {
            if (lraVar != null && lraVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final boolean u0() {
        lra[] lraVarArr = this.b0;
        lra lraVar = lraVarArr[0];
        if (lraVar == null || lraVar.h.getFastScroll() == null || !lraVarArr[0].h.getFastScroll().n) {
            return false;
        }
        return true;
    }

    public final void u1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.u1(int, boolean):void");
    }

    @Override
    public final void updateColors() {
        lra[] lraVarArr;
        try {
            this.v1.a(e0(yle.X5));
            ff0 ff0Var = this.u0;
            if (ff0Var != null) {
                ff0Var.a(e0(yle.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(yle.s8));
            }
            G1();
            invalidate();
            for (lra lraVar : this.b0) {
                if (lraVar != null && lraVar.P) {
                    lraVar.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final boolean v0() {
        eqa eqaVar = this.O;
        if (eqaVar == null || !eqaVar.h()) {
            gqa gqaVar = this.P;
            if (gqaVar != null && gqaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void v1(int i) {
        int z1 = z1(getClosestTab());
        gqa gqaVar = this.P;
        if (z1 != i) {
            if (gqaVar != null) {
                gqaVar.b.f(i, gqaVar.d.i(i));
                return;
            }
            return;
        }
        gqaVar.setReorderingAlbums(true);
        msa A1 = A1(i);
        ara araVar = A1.c;
        lra R = R(A1.a);
        if (R == null) {
            return;
        }
        kqa kqaVar = R.h;
        for (int i3 = 0; i3 < kqaVar.getChildCount(); i3++) {
            View childAt = kqaVar.getChildAt(i3);
            if (childAt instanceof qsa) {
                ((qsa) childAt).l(true, true);
            }
        }
        if (araVar != null) {
            if (!araVar.y) {
                araVar.y = true;
            }
            this.y1 = araVar.P();
        }
        M1(true);
    }

    public final void w() {
        vd5 vd5Var;
        View[] viewPages;
        dqa dqaVar = this.N;
        if (dqaVar != null && (viewPages = dqaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof bt0) {
                    ((bt0) view).h.c();
                }
            }
        }
        lra[] lraVarArr = this.b0;
        if (lraVarArr != null) {
            for (lra lraVar : lraVarArr) {
                if (lraVar != null && (vd5Var = lraVar.O) != null) {
                    vd5Var.c();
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
            lra[] lraVarArr = this.b0;
            if (i < lraVarArr.length) {
                int childCount = lraVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = lraVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof sy2) {
                        ImageReceiver photoImage = ((sy2) childAt).getPhotoImage();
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
        lra[] lraVarArr;
        ch9 ch9Var;
        dqa dqaVar;
        zqa zqaVar;
        eqa eqaVar;
        View[] viewPages;
        for (lra lraVar : this.b0) {
            if (lraVar != null && lraVar.getVisibility() == 0) {
                if (lraVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (tjf.c(lraVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        lraVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (lraVar.y == 14 && (eqaVar = this.O) != null && eqaVar.getParent() == lraVar) {
                    for (View view : eqaVar.h.getViewPages()) {
                        if ((view instanceof i49) && view.getVisibility() == 0) {
                            xa xaVar = ((i49) view).f;
                            vm0.a(xaVar, canvas, rectF, xaVar, viewGroup);
                        }
                    }
                } else {
                    if (lraVar.y == 12 && (zqaVar = this.M) != null && zqaVar.getParent() == lraVar) {
                        ch9Var = zqaVar.a.E0;
                    } else if (lraVar.y == 13 && (dqaVar = this.N) != null && dqaVar.getParent() == lraVar) {
                        ch9Var = dqaVar.getCurrentListView();
                    } else {
                        ch9Var = lraVar.h;
                    }
                    if (ch9Var != null && ch9Var.getVisibility() == 0) {
                        vm0.a(ch9Var, canvas, rectF, ch9Var, viewGroup);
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
        msa A1 = A1(z1(getClosestTab()));
        ara araVar = A1.c;
        if (araVar != null && araVar.s != null) {
            ArrayList P = araVar.P();
            ArrayList arrayList = this.y1;
            if (arrayList != null && !arrayList.equals(P)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (this.y1 == null || z2) {
                    araVar.s.C(P, true);
                }
            } else if (z2) {
                araVar.s.C(this.y1, false);
                araVar.f();
            }
        }
        this.y1 = null;
        gqa gqaVar = this.P;
        if (z) {
            gqaVar.setReorderingAlbums(false);
        } else {
            gqaVar.d(false, false);
        }
        lra R = R(A1.a);
        if (R != null) {
            kqa kqaVar = R.h;
            for (int i = 0; i < kqaVar.getChildCount(); i++) {
                View childAt = kqaVar.getChildAt(i);
                if (childAt instanceof qsa) {
                    ((qsa) childAt).l(false, true);
                }
            }
        }
        if (araVar != null && araVar.y) {
            araVar.y = false;
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nsa.y():void");
    }

    public boolean y0() {
        return false;
    }

    public final void y1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float measuredWidth;
        lra lraVar;
        lra lraVar2;
        int measuredWidth2;
        lra lraVar3;
        lra lraVar4;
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
                lra[] lraVarArr = this.b0;
                float x = lraVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                if (Math.abs(x) < lraVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.b1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f8a(this, (byte) 11));
                boolean z3 = this.b1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(lraVarArr[1], property, lraVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(lraVarArr[1], property, -lraVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = lraVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], property, -lraVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(lraVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(lraVarArr[0], property, lraVar.getMeasuredWidth()), ObjectAnimator.ofFloat(lraVarArr[1], property, 0.0f), ofFloat);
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
                this.Y0.addListener(new tqa(this, (byte) 1));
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
        sqa sqaVar = this.z0;
        if (!sqaVar.e(sqaVar.getCurrentTabId())) {
            int firstTabId = sqaVar.getFirstTabId();
            sqaVar.setInitialTabId(firstTabId);
            this.b0[0].y = firstTabId;
            E1(false);
            int[] iArr = this.j1.a;
            if (iArr[0] >= 0 && iArr[1] >= 0) {
                currentTabId = -1;
            } else {
                currentTabId = sqaVar.getCurrentTabId();
            }
            this.Q0 = currentTabId;
        }
    }

    public boolean z0() {
        return false;
    }

    public final int z1(int i) {
        msa B1 = B1(i);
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
    public final void o(yi3 yi3Var) {
    }

    @Override
    public final void u(yi3 yi3Var) {
    }

    @Override
    public final void v(yi3 yi3Var) {
    }
}
