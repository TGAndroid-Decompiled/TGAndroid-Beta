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
public abstract class tla extends FrameLayout implements tue, ss7, dh3, lb9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final rh3 j2 = new rh3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = pm.M(7.0f);
    public static final int m2 = pm.M(7.0f) + pm.M(14.0f);
    public final gs1 A0;
    public final soa A1;
    public final wl1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final xia D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final ml3 G0;
    public long G1;
    public final rka H;
    public final FrameLayout H0;
    public boolean H1;
    public final pka I;
    public final ea1 I0;
    public int I1;
    public final mka J;
    public final int J0;
    public final m59 J1;
    public final gla K;
    public final Paint K0;
    public l8b K1;
    public final hla L;
    public boolean L0;
    public float L1;
    public final kka M;
    public boolean M0;
    public boolean M1;
    public final rja N;
    public p99 N0;
    public SpannableStringBuilder N1;
    public final sja O;
    public final int[] O0;
    public int O1;
    public final uja P;
    public int P0;
    public en0 P1;
    public final nka Q;
    public int Q0;
    public hn0 Q1;
    public final cy5 R;
    public boolean R0;
    public boolean R1;
    public final lka S;
    public final SparseArray[] S0;
    public int S1;
    public final lka T;
    public int T0;
    public int T1;
    public final xka U;
    public boolean U0;
    public int U1;
    public final xka V;
    public long V0;
    public int V1;
    public final xka W;
    public lqb W0;
    public j35 W1;
    public t8d X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final uka a0;
    public boolean a1;
    public int a2;
    public final zm4 b;
    public final wka[] b0;
    public boolean b1;
    public final HashMap b2;
    public final boolean c;
    public final t7 c0;
    public final long c1;
    public final HashMap c2;
    public final long d;
    public final t7 d0;
    public boolean d1;
    public int d2;
    public final a e;
    public final t7 e0;
    public boolean e1;
    public int e2;
    public final poa f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final aka g1;
    public int g2;
    public final woa h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final kla[] i1;
    public final d79 j0;
    public final nla j1;
    public final t7 k0;
    public final e k1;
    public final t7 l0;
    public int l1;
    public final t7 m0;
    public boolean m1;
    public final pla n;
    public final t7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final jla r;
    public final NumberTextView r0;
    public boolean r1;
    public final ila s;
    public final LinearLayout s0;
    public final qka s1;
    public final ImageView t0;
    public wj5 t1;
    public final ze0 u0;
    public final wue u1;
    public final ArrayList v0;
    public final g45 v1;
    public final ila w;
    public final ArrayList w0;
    public final r7g w1;
    public final ila x;
    public final ArrayList x0;
    public boolean x1;
    public final ela y;
    public final ArrayList y0;
    public ArrayList y1;
    public final eka z0;
    public lw8 z1;

    public tla(android.content.Context r43, long r44, defpackage.nla r46, int r47, java.util.ArrayList r48, defpackage.lqb r49, defpackage.t8d r50, int r51, int r52, org.telegram.ui.ActionBar.e r53, defpackage.qka r54, int r55, defpackage.wue r56, defpackage.en0 r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tla.<init>(android.content.Context, long, nla, int, java.util.ArrayList, lqb, t8d, int, int, org.telegram.ui.ActionBar.e, qka, int, wue, en0):void");
    }

    public static boolean A0(int i) {
        if ((i & (-65536)) == 65536) {
            return true;
        }
        return false;
    }

    public static pj G(int i, long j, wue wueVar, Context context) {
        pj pjVar = new pj(context, wueVar);
        ImageView imageView = (ImageView) pjVar.d;
        TextView textView = (TextView) pjVar.c;
        if (i == 0) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747732, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747734, null));
            return pjVar;
        } else if (i == 1) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747693, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747694, null));
            return pjVar;
        } else if (i == 2) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747688, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747689, null));
            return pjVar;
        } else if (i == 3) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747690, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747691, null));
            return pjVar;
        } else if (i == 4) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747695, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747696, null));
            return pjVar;
        } else if (i == 5) {
            if (nth.B(j)) {
                textView.setText(rf6.M0(2131747692, null));
                return pjVar;
            }
            textView.setText(rf6.M0(2131747744, null));
            return pjVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(rf6.M0(2131747742, null));
            return pjVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return pjVar;
        }
    }

    public static void L1(vja vjaVar, int i) {
        int i3;
        int i4;
        if (s0(vjaVar) && i > 0) {
            wja wjaVar = vjaVar.s;
            o12 o12Var = vjaVar.N;
            int i5 = wjaVar.J;
            o12Var.b(i, f0(i5), i5, f0(i5));
            i3 = o12Var.d;
            i4 = o12Var.e;
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (vjaVar.h.getPaddingLeft() == i3 && vjaVar.h.getPaddingRight() == i4) {
            return;
        }
        yja yjaVar = vjaVar.h;
        yjaVar.setPadding(i3, yjaVar.getPaddingTop(), i4, vjaVar.h.getPaddingBottom());
    }

    public static int S(View view) {
        if (view instanceof wla) {
            return ((wla) view).getMessageId();
        }
        if (view instanceof qia) {
            return ((qia) view).getMessage().j1();
        }
        if (view instanceof mia) {
            return ((mia) view).getMessage().j1();
        }
        return 0;
    }

    public static lqc a0(int i, boolean z) {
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
                                    return lqc.profileTabGifts;
                                }
                                return lqc.profileTabPosts;
                            }
                            return lqc.profileTabGifs;
                        }
                        return lqc.profileTabMusic;
                    }
                    return lqc.profileTabLinks;
                }
                return lqc.profileTabVoice;
            }
            return lqc.profileTabFiles;
        }
        return lqc.profileTabMedia;
    }

    public static int b0(lqc lqcVar) {
        if (lqcVar == lqc.profileTabPosts) {
            return 8;
        }
        if (lqcVar == lqc.profileTabMedia) {
            return 0;
        }
        if (lqcVar == lqc.profileTabGifts) {
            return 14;
        }
        if (lqcVar == lqc.profileTabMusic) {
            return 4;
        }
        if (lqcVar == lqc.profileTabVoice) {
            return 2;
        }
        if (lqcVar == lqc.profileTabLinks) {
            return 3;
        }
        if (lqcVar == lqc.profileTabFiles) {
            return 1;
        }
        if (lqcVar == lqc.profileTabGifs) {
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
        return pm.M(f);
    }

    public long getPlaylistTopicId() {
        if (gd2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private rla getReorderingAlbumAdapter() {
        return A1(z1(getClosestTab())).c;
    }

    public t8b getStoriesController() {
        return gg7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int l1(rb9 rb9Var) {
        int i = 0;
        if (rb9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = rb9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof wla) {
            rb9Var.getLayoutManager().getClass();
            i = ((dc9) childAt.getLayoutParams()).b.bottom;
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

    public static boolean s0(wka wkaVar) {
        yja yjaVar;
        if (wkaVar != null && (yjaVar = wkaVar.h) != null && (yjaVar.getAdapter() instanceof pla)) {
            return true;
        }
        return false;
    }

    public void setHeaderEnabled(boolean z) {
        poa poaVar = this.f;
        if (poaVar != null) {
            poaVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(vka vkaVar) {
        if (this.R1 && vkaVar != null) {
            vkaVar.m3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vkaVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i3 = -this.T1;
                if (i != i3 || marginLayoutParams.bottomMargin != (-this.U1)) {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.bottomMargin = -this.U1;
                    vkaVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        soa soaVar = this.A1;
        if (soaVar != null) {
            soaVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new hja(this, z, (byte) 1)).start();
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

    public static void t1(wka wkaVar, kla[] klaVarArr, boolean z) {
        s2a s2aVar;
        if (z) {
            if (oia.r1 > 0 && wkaVar.H == null && !wkaVar.J && wkaVar.h.getFastScroll() != null && wkaVar.h.getFastScroll().e0 && wkaVar.h.getFastScroll().getVisibility() == 0 && klaVarArr[0].c() >= 50) {
                int i = oia.r1;
                int i3 = i - 1;
                if (i != i3) {
                    oia.r1 = i3;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", oia.r1).apply();
                }
                wkaVar.J = true;
                Context context = wkaVar.getContext();
                yi8 yi8Var = new yi8(context, (byte) 12);
                TextView textView = new TextView(context);
                of4.v(14.0f, 2131744931, 1, textView, null);
                textView.setMaxLines(3);
                int i4 = ave.ag;
                bwe.X(textView, i4, null);
                int M = pm.M(6.0f);
                int i5 = ave.bg;
                ShapeDrawable Z = ave.Z(M, ave.v0(null, i5, false));
                xve M2 = bwe.M(i5);
                yi8Var.setBackground(Z);
                bwe.j(yi8Var, Z, M2, null, null);
                yi8Var.addView(textView, g2i.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(en2.p(ave.v0(null, i4, false), 76));
                paint2.setColor(ave.v0(null, i4, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, pm.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                yi8Var.addView((View) view, g2i.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                wkaVar.H = yi8Var;
                wkaVar.addView(yi8Var, g2i.c(-2.0f, -2));
                wkaVar.H.setAlpha(0.0f);
                wkaVar.H.setScaleX(0.8f);
                wkaVar.H.setScaleY(0.8f);
                wkaVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                wkaVar.invalidate();
                s2a s2aVar2 = new s2a(wkaVar, yi8Var, (byte) 15);
                wkaVar.I = s2aVar2;
                pm.i3(s2aVar2, 4000L);
            }
        } else if (wkaVar.H != null && (s2aVar = wkaVar.I) != null) {
            pm.r(s2aVar);
            wkaVar.I.run();
            wkaVar.I = null;
            wkaVar.H = null;
        }
    }

    public final void A(defpackage.wka r34, defpackage.rb9 r35, defpackage.l86 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tla.A(wka, rb9, l86):void");
    }

    public final sla A1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        sla slaVar = (sla) hashMap.get(valueOf);
        if (slaVar == null) {
            sla slaVar2 = new sla(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), slaVar2);
            this.c2.put(Integer.valueOf(slaVar2.a), Integer.valueOf(i));
            return slaVar2;
        }
        return slaVar;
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
            t7 t7Var = this.e0;
            if (t7Var != null) {
                if (z3 && q() && (w0(closestTab) || (closestTab == 11 && l0()))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ((woa) t7Var).Z(z4, z);
            }
            woa woaVar = this.h;
            if (woaVar != null) {
                if (z3 && q() && !o0() && i0(closestTab)) {
                    z5 = true;
                }
                woaVar.Z(z5, z2);
            }
        }
    }

    public final boolean B0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !A0(getClosestTab())) || !this.r1)) {
            sja sjaVar = this.O;
            if (sjaVar == null || !sjaVar.h()) {
                uja ujaVar = this.P;
                if ((ujaVar == null || !ujaVar.f) && !t0() && !this.Z0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final sla B1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (sla) this.b2.get(num);
    }

    public final void C() {
        char c;
        char c2;
        float abs;
        View childAt;
        int U;
        float f;
        float measuredWidth;
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[0];
        if (wkaVar != null && wkaVarArr[1] != null) {
            float f2 = 0.0f;
            uja ujaVar = this.P;
            if (ujaVar != null) {
                if (n0(wkaVar.y) && wkaVarArr[0].y != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (wkaVarArr[1].getVisibility() == 0) {
                    if (n0(wkaVarArr[1].y) && wkaVarArr[1].y != 9) {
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
                        measuredWidth = wkaVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    ujaVar.setTranslationX(measuredWidth);
                } else {
                    ujaVar.setTranslationX(wkaVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(ujaVar.getTranslationX()) / ujaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < wkaVarArr.length; i++) {
                    if (wkaVarArr[i].getVisibility() == 0) {
                        yja yjaVar = wkaVarArr[i].h;
                        if (yjaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = yjaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            U = -1;
                        } else {
                            U = RecyclerView.U(childAt);
                        }
                        if (wkaVarArr[i].e()) {
                            f = Math.max(-pm.M(48.0f), wkaVarArr[i].d() - yjaVar.getPaddingTop());
                        } else if (U == 0) {
                            f = childAt.getY() - yjaVar.getPaddingTop();
                        } else if (yjaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -pm.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (wkaVarArr[i].getTranslationX() / wkaVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / pm.O(48.0f)));
                float V1 = pm.V1(0.9f, 1.0f, l);
                ujaVar.setAlpha(l);
                ujaVar.setScaleX(V1);
                ujaVar.setScaleY(V1);
                ujaVar.setTranslationY(this.B1 + f3);
                f2 = abs;
            }
            ml3 ml3Var = this.G0;
            if (ml3Var != null) {
                ml3Var.setTranslationY(this.B1);
            }
            if (this.L1 != f2) {
                this.L1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(int i, int i3, int i4, boolean z) {
        w();
        kla[] klaVarArr = this.i1;
        klaVarArr[i].a.clear();
        klaVarArr[i].b[0].clear();
        klaVarArr[i].b[1].clear();
        kla klaVar = klaVarArr[i];
        klaVar.j[0] = i3;
        klaVar.i[0] = false;
        klaVar.l = false;
        klaVar.m = i4;
        klaVar.n = (klaVar.c() - i4) - 1;
        kla klaVar2 = klaVarArr[i];
        if (klaVar2.n < 0) {
            klaVar2.n = 0;
        }
        klaVar2.k = i3;
        klaVar2.o = true;
        klaVar2.g = false;
        klaVar2.p++;
        wka R = R(i);
        if (R != null && R.h.getAdapter() != null) {
            R.h.getAdapter().f();
        }
        if (z) {
            w();
            int i5 = 0;
            while (true) {
                wka[] wkaVarArr = this.b0;
                if (i5 < wkaVarArr.length) {
                    wka wkaVar = wkaVarArr[i5];
                    if (wkaVar.y == i) {
                        wkaVar.s.g1(Math.min(klaVarArr[i].c() - 1, klaVarArr[i].m), 0);
                    }
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final rla C1(int i) {
        sla B1;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tla.D():boolean");
    }

    public final void D0(String str) {
        getStoriesController().q(this.c1, str, new nja(this, (byte) 0));
    }

    public final int D1(vb9 vb9Var) {
        if (vb9Var == this.S) {
            return 8;
        }
        if (vb9Var == this.T) {
            return 9;
        }
        for (sla slaVar : this.b2.values()) {
            if (slaVar.c == vb9Var) {
                return slaVar.a;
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
        rja rjaVar = this.N;
        if (rjaVar != null) {
            rjaVar.h();
            rjaVar.j();
        }
        s1(false);
        P1(z);
        gla glaVar = this.K;
        if (glaVar != null) {
            glaVar.x.clear();
        }
        return true;
    }

    public final void E0(e0d e0dVar, m8b m8bVar) {
        getStoriesController().b(m8bVar.a, this.c1, e0dVar);
        pm.i3(new s2a(this, m8bVar, (byte) 17), 100L);
    }

    public final void E1(boolean z) {
        wka[] wkaVarArr;
        wka[] wkaVarArr2;
        t7 t7Var;
        jc9 jc9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        jc9 jc9Var2;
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
        jc9 jc9Var3;
        int i9;
        int i10;
        boolean z8;
        int i11;
        boolean z9;
        int i12;
        boolean z10;
        boolean z11;
        int i13;
        jc9 jc9Var4;
        w();
        sja sjaVar = this.O;
        if (sjaVar != null) {
            sjaVar.j();
        }
        int i14 = 0;
        while (true) {
            wkaVarArr = this.b0;
            if (i14 >= wkaVarArr.length) {
                break;
            }
            wkaVarArr[i14].h.I0();
            i14++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wkaVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = pm.M(P0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        vb9 adapter = wkaVarArr[z ? 1 : 0].h.getAdapter();
        vb9 vb9Var = this.S;
        cy5 cy5Var = this.R;
        if (adapter == vb9Var) {
            cy5Var.h(null);
        }
        boolean z12 = this.M0;
        poa poaVar = this.f;
        qka qkaVar = this.s1;
        a aVar = this.e;
        String str = "";
        ela elaVar = this.y;
        t7 t7Var2 = this.e0;
        int i15 = 100;
        if (z12 && this.L0) {
            wka wkaVar = wkaVarArr[z ? 1 : 0];
            if (wkaVar.f == null) {
                wkaVar.f = new jc9();
            }
            wka wkaVar2 = wkaVarArr[z ? 1 : 0];
            jc9 jc9Var5 = wkaVar2.f;
            hla hlaVar = this.L;
            uka ukaVar = this.a0;
            xka xkaVar = this.V;
            xka xkaVar2 = this.W;
            xka xkaVar3 = this.U;
            if (z) {
                int i16 = wkaVar2.y;
                if (i16 != 0) {
                    jc9Var4 = jc9Var5;
                    if (i16 != 2 && i16 != 5 && i16 != 6 && (i16 != 7 || qkaVar.h0())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i17 = wkaVarArr[z ? 1 : 0].y;
                        if (i17 == 1) {
                            if (xkaVar3 != null) {
                                xkaVar3.G(str2, false);
                                if (adapter != xkaVar3) {
                                    k1(adapter);
                                    wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar3);
                                }
                            }
                        } else if (i17 == 3) {
                            if (xkaVar2 != null) {
                                xkaVar2.G(str2, false);
                                if (adapter != xkaVar2) {
                                    k1(adapter);
                                    wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar2);
                                }
                            }
                        } else if (i17 == 4) {
                            if (xkaVar != null) {
                                xkaVar.G(str2, false);
                                if (adapter != xkaVar) {
                                    k1(adapter);
                                    wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar);
                                }
                            }
                        } else if (i17 == 7) {
                            if (ukaVar != null) {
                                ukaVar.F(str2, false);
                                if (adapter != ukaVar) {
                                    k1(adapter);
                                    wkaVarArr[z ? 1 : 0].h.setAdapter(ukaVar);
                                }
                            }
                        } else if (i17 == 11) {
                            if (hlaVar != null) {
                                hlaVar.E(this.N0, str2);
                                if (adapter != hlaVar) {
                                    k1(adapter);
                                    wkaVarArr[z ? 1 : 0].h.setAdapter(hlaVar);
                                }
                            }
                        } else if (i17 == 15 && elaVar != null && adapter != elaVar) {
                            k1(adapter);
                            yja yjaVar = wkaVarArr[z ? 1 : 0].h;
                            elaVar.r = yjaVar;
                            yjaVar.setAdapter(elaVar);
                        }
                    }
                }
                this.M0 = false;
                gs1 gs1Var = this.A0;
                if (gs1Var != null) {
                    gs1Var.g(false);
                }
                this.L0 = false;
                E1(true);
                return;
            }
            jc9Var4 = jc9Var5;
            if (wkaVar2.h != null) {
                int i18 = wkaVar2.y;
                if (i18 == 1) {
                    if (adapter != xkaVar3) {
                        k1(adapter);
                        wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar3);
                    }
                    xkaVar3.f();
                } else if (i18 == 3) {
                    if (adapter != xkaVar2) {
                        k1(adapter);
                        wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar2);
                    }
                    xkaVar2.f();
                } else if (i18 == 4) {
                    if (adapter != xkaVar) {
                        k1(adapter);
                        wkaVarArr[z ? 1 : 0].h.setAdapter(xkaVar);
                    }
                    xkaVar.f();
                } else if (i18 == 7) {
                    if (adapter != ukaVar) {
                        k1(adapter);
                        wkaVarArr[z ? 1 : 0].h.setAdapter(ukaVar);
                    }
                    ukaVar.f();
                } else if (i18 == 11) {
                    if (adapter != hlaVar) {
                        k1(adapter);
                        wkaVarArr[z ? 1 : 0].h.setAdapter(hlaVar);
                    }
                    hlaVar.f();
                }
            }
            wkaVarArr2 = wkaVarArr;
            t7Var = t7Var2;
            jc9Var3 = jc9Var4;
            i = 4;
            z4 = false;
            z7 = false;
            i6 = 8;
        } else {
            wka wkaVar3 = wkaVarArr[z ? 1 : 0];
            if (wkaVar3.e == null) {
                wkaVar3.e = new jc9();
            }
            wka wkaVar4 = wkaVarArr[z ? 1 : 0];
            jc9 jc9Var6 = wkaVar4.e;
            wkaVar4.h.setPinnedHeaderShadowDrawable(null);
            int i19 = wkaVarArr[z ? 1 : 0].y;
            if (i19 == 8 || A0(i19)) {
                layoutParams.topMargin = pm.M(P0());
            }
            yja yjaVar2 = wkaVarArr[z ? 1 : 0].h;
            int paddingLeft = yjaVar2.getPaddingLeft();
            wka wkaVar5 = wkaVarArr[z ? 1 : 0];
            wkaVarArr2 = wkaVarArr;
            yja yjaVar3 = wkaVar5.h;
            int V = V(wkaVar5.y);
            yjaVar3.k3 = V;
            int paddingRight = wkaVarArr2[z ? 1 : 0].h.getPaddingRight();
            yja yjaVar4 = wkaVarArr2[z ? 1 : 0].h;
            int U = U(z0());
            yjaVar4.l3 = U;
            yjaVar2.setPadding(paddingLeft, V, paddingRight, U);
            int i20 = wkaVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            vb9 vb9Var2 = this.s;
            pka pkaVar = this.I;
            gla glaVar = this.K;
            View view = this.N;
            kka kkaVar = this.M;
            t7Var = t7Var2;
            kla[] klaVarArr = this.i1;
            if (i20 == 0) {
                vb9 vb9Var3 = this.n;
                if (adapter != vb9Var3) {
                    k1(adapter);
                    wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var3);
                }
                int i21 = -pm.M(1.0f);
                layoutParams.rightMargin = i21;
                layoutParams.leftMargin = i21;
                kla klaVar = klaVarArr[0];
                if (klaVar.h && !klaVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i15 = iArr[0];
                wkaVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                jc9Var = klaVarArr[0].t;
                z4 = z10;
                z2 = false;
            } else {
                if (i20 == 1) {
                    kla klaVar2 = klaVarArr[1];
                    if (klaVar2.h && !klaVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != vb9Var2) {
                        k1(adapter);
                        wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var2);
                    }
                } else if (i20 == 2) {
                    kla klaVar3 = klaVarArr[2];
                    if (klaVar3.h && !klaVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    vb9 vb9Var4 = this.w;
                    if (adapter != vb9Var4) {
                        k1(adapter);
                        wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var4);
                    }
                } else {
                    if (i20 == 3) {
                        vb9 vb9Var5 = this.r;
                        if (adapter != vb9Var5) {
                            k1(adapter);
                            wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var5);
                        }
                    } else if (i20 == 4) {
                        kla klaVar4 = klaVarArr[4];
                        if (klaVar4.h && !klaVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        vb9 vb9Var6 = this.x;
                        if (adapter != vb9Var6) {
                            k1(adapter);
                            wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var6);
                        }
                    } else {
                        if (i20 == 5) {
                            vb9 vb9Var7 = this.H;
                            if (adapter != vb9Var7) {
                                k1(adapter);
                                wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var7);
                            }
                        } else if (i20 == 15) {
                            if (adapter != elaVar) {
                                k1(adapter);
                                yja yjaVar5 = wkaVarArr2[z ? 1 : 0].h;
                                elaVar.r = yjaVar5;
                                yjaVar5.setAdapter(elaVar);
                            }
                        } else if (i20 == 6) {
                            if (adapter != pkaVar) {
                                k1(adapter);
                                wkaVarArr2[z ? 1 : 0].h.setAdapter(pkaVar);
                            }
                        } else if (i20 == 7) {
                            vb9 vb9Var8 = this.Q;
                            if (adapter != vb9Var8) {
                                k1(adapter);
                                wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var8);
                            }
                        } else if (n0(i20)) {
                            vb9 C1 = C1(wkaVarArr2[z ? 1 : 0].y);
                            if (adapter != C1) {
                                k1(adapter);
                                wkaVarArr2[z ? 1 : 0].h.setAdapter(C1);
                                wkaVarArr2[z ? 1 : 0].h.getClass();
                            }
                            wka wkaVar6 = wkaVarArr2[z ? 1 : 0];
                            if (wkaVar6.y != 9) {
                                cy5Var.h(wkaVar6.h);
                            }
                            i15 = iArr[1];
                        } else {
                            int i22 = wkaVarArr2[z ? 1 : 0].y;
                            if (i22 == 10) {
                                vb9 vb9Var9 = this.J;
                                if (adapter != vb9Var9) {
                                    k1(adapter);
                                    wkaVarArr2[z ? 1 : 0].h.setAdapter(vb9Var9);
                                }
                            } else if (i22 == 11) {
                                if (adapter != glaVar) {
                                    k1(adapter);
                                    wkaVarArr2[z ? 1 : 0].h.setAdapter(glaVar);
                                    cy5 cy5Var2 = glaVar.w;
                                    yja yjaVar6 = wkaVarArr2[z ? 1 : 0].h;
                                    glaVar.s = yjaVar6;
                                    cy5Var2.h(yjaVar6);
                                }
                                jc9Var = glaVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i22 == 12) {
                                if (adapter != null) {
                                    k1(adapter);
                                    wkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (kkaVar.getParent() != wkaVarArr2[z ? 1 : 0]) {
                                    pm.F2(kkaVar);
                                    wkaVarArr2[z ? 1 : 0].addView(kkaVar, g2i.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    r1(pm.M(56.0f) + this.S1, kkaVar);
                                }
                            } else if (i22 == 13) {
                                if (adapter != null) {
                                    k1(adapter);
                                    wkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != wkaVarArr2[z ? 1 : 0]) {
                                    pm.F2(view);
                                    wkaVarArr2[z ? 1 : 0].addView(view);
                                    r1(this.S1, view);
                                }
                            } else if (i22 == 14) {
                                if (adapter != null) {
                                    k1(adapter);
                                    wkaVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (sjaVar != null && sjaVar.getParent() != wkaVarArr2[z ? 1 : 0]) {
                                    pm.F2(sjaVar);
                                    wkaVarArr2[z ? 1 : 0].addView(sjaVar);
                                    wkaVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        jc9Var = jc9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    jc9Var = jc9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                jc9Var = jc9Var6;
                z2 = true;
            }
            O1(wkaVarArr2[z ? 1 : 0]);
            if (z2) {
                wkaVarArr2[z ? 1 : 0].h.setSections(false);
                jc9Var2 = jc9Var;
            } else {
                yja yjaVar7 = wkaVarArr2[z ? 1 : 0].h;
                yjaVar7.getClass();
                jc9Var2 = jc9Var;
                bwe.l(yjaVar7, 20, ave.c6, yjaVar7.r2);
                yjaVar7.X2 = false;
                yjaVar7.L2 = null;
                yjaVar7.M2 = null;
                yjaVar7.P2 = 0.0f;
                yjaVar7.Q2 = null;
                yjaVar7.R2 = null;
                yjaVar7.N2 = null;
                db9 db9Var = yjaVar7.K2;
                if (db9Var != null) {
                    yjaVar7.v0(db9Var);
                    yjaVar7.K2 = null;
                }
                pl0 pl0Var = yjaVar7.V2;
                if (pl0Var != null) {
                    yjaVar7.v0(pl0Var);
                    yjaVar7.V2 = null;
                }
            }
            N1(wkaVarArr2[z ? 1 : 0]);
            wka wkaVar7 = wkaVarArr2[z ? 1 : 0];
            int i23 = wkaVar7.y;
            yja yjaVar8 = wkaVar7.h;
            if (i23 == 11) {
                yjaVar8.setItemAnimator(wkaVar7.d);
            } else {
                yjaVar8.setItemAnimator(null);
                if (glaVar != null && wkaVarArr2[z ? 1 : 0].h == glaVar.s) {
                    cy5 cy5Var3 = glaVar.w;
                    glaVar.s = null;
                    cy5Var3.h(null);
                }
            }
            if (kkaVar != null && wkaVarArr2[z ? 1 : 0].y != 12 && kkaVar.getParent() == wkaVarArr2[z ? 1 : 0]) {
                kkaVar.a.onRemoveFromParent();
                wkaVarArr2[z ? 1 : 0].removeView(kkaVar);
            }
            if (view != null && wkaVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                wka wkaVar8 = wkaVarArr2[z ? 1 : 0];
                if (parent == wkaVar8) {
                    wkaVar8.removeView(view);
                }
            }
            if (sjaVar != null && wkaVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = sjaVar.getParent();
                wka wkaVar9 = wkaVarArr2[z ? 1 : 0];
                if (parent2 == wkaVar9) {
                    wkaVar9.removeView(sjaVar);
                }
            }
            int i24 = wkaVarArr2[z ? 1 : 0].y;
            if (i24 != 0 && i24 != 11 && !n0(i24) && (i9 = wkaVarArr2[z ? 1 : 0].y) != 2 && i9 != 5 && i9 != 6 && ((i9 != 7 || qkaVar.h0()) && (i10 = wkaVarArr2[z ? 1 : 0].y) != 10 && i10 != 13 && i10 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (poaVar != null) {
                            z9 = poaVar.Q;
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
                    if (t7Var != null) {
                        i = 4;
                        if (t7Var.getVisibility() == 4) {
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
                    if (t7Var != null) {
                        if (!z0() && !this.M0) {
                            i3 = 4;
                        } else {
                            i3 = 8;
                        }
                        setSearchItemVisibility(i3);
                    }
                }
            }
            int i25 = wkaVarArr2[z ? 1 : 0].y;
            if (i25 == 6) {
                if (!pkaVar.e && !pkaVar.h && pkaVar.d.isEmpty()) {
                    pkaVar.E(0L);
                }
            } else if (i25 != 7) {
                if (n0(i25)) {
                    rla C12 = C1(wkaVarArr2[z ? 1 : 0].y);
                    if (C12 != null) {
                        l8b l8bVar = C12.s;
                        C12.Q();
                        l32 l32Var = wkaVarArr2[z ? 1 : 0].r;
                        if (l8bVar != null && (l8bVar.k() || (g0() && l8bVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        l32Var.e(z5, z);
                        if (l8bVar != null && l8bVar.g() > 0 && !x0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i26 = wkaVarArr2[z ? 1 : 0].y;
                    if (i26 != 10 && i26 != 11 && i26 != 12 && i26 != 13 && i26 != 14) {
                        if (i26 == 15) {
                            i26 = 8;
                        }
                        kla klaVar5 = klaVarArr[i26];
                        if (!klaVar5.g && !klaVar5.i[0] && klaVar5.a.isEmpty()) {
                            klaVarArr[i26].g = true;
                            vb9Var2.f();
                            if (i26 == 0) {
                                byte b = klaVarArr[0].q;
                                if (b == 1) {
                                    i4 = 6;
                                } else if (b == 2) {
                                    i4 = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i4, this.d, 1, eVar.getClassGuid(), klaVarArr[i4].p, null, null);
                            }
                            i4 = i26;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i4, this.d, 1, eVar2.getClassGuid(), klaVarArr[i4].p, null, null);
                        }
                    }
                }
            }
            int i27 = wkaVarArr2[z ? 1 : 0].y;
            if (i27 != 8 && !A0(i27)) {
                wka wkaVar10 = wkaVarArr2[z ? 1 : 0];
                if (wkaVar10.y == 9) {
                    if (y0()) {
                        wkaVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        wkaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        wkaVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        wkaVarArr2[z ? 1 : 0].r.setStickerType(11);
                        wkaVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        wkaVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    wkaVarArr2[z ? 1 : 0].r.d.setText(rf6.M0(2131747782, null));
                    aa6 aa6Var = wkaVarArr2[z ? 1 : 0].r.e;
                    if (z0()) {
                        str = rf6.M0(2131747783, null);
                    }
                    aa6Var.setText(str);
                    wkaVarArr2[z ? 1 : 0].r.f.setOnClickListener(new wia(this, (byte) 2));
                    i6 = 8;
                } else {
                    wkaVar10.r.b.setVisibility(0);
                    wkaVarArr2[z ? 1 : 0].r.setStickerType(1);
                    wkaVarArr2[z ? 1 : 0].r.d.setText(rf6.M0(2131747703, null));
                    wkaVarArr2[z ? 1 : 0].r.e.setText(rf6.M0(2131745336, null));
                    i6 = 8;
                    wkaVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            } else {
                wka wkaVar11 = wkaVarArr2[z ? 1 : 0];
                l32 l32Var2 = wkaVar11.r;
                boolean A0 = A0(wkaVar11.y);
                int z1 = z1(wkaVarArr2[z ? 1 : 0].y);
                wf0 wf0Var = l32Var2.b;
                k61 k61Var = l32Var2.f;
                if (!A0 && !y0() && !p0()) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                wf0Var.setVisibility(i5);
                if (A0) {
                    k61Var.setVisibility(0);
                    k61Var.h(rf6.M0(2131744223, null), false);
                    i6 = 8;
                } else if (y0()) {
                    i6 = 8;
                    k61Var.setVisibility(8);
                } else {
                    i6 = 8;
                    l32Var2.setStickerType(11);
                    if (!x0()) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    k61Var.setVisibility(i7);
                    k61Var.h(g(), false);
                }
                ysa ysaVar = l32Var2.d;
                if (A0) {
                    ysaVar.setText(rf6.M0(2131744201, null));
                    l32Var2.e.setText(rf6.M0(2131744202, null));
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
                    ysaVar.setText(rf6.M0(i8, null));
                    aa6 aa6Var2 = l32Var2.e;
                    if (z0()) {
                        str = rf6.M0(2131747684, null);
                    }
                    aa6Var2.setText(str);
                }
                k61Var.setOnClickListener(new oy8(this, A0, z1, (byte) 1));
            }
            z7 = false;
            wkaVarArr2[z ? 1 : 0].h.setVisibility(0);
            jc9Var3 = jc9Var2;
        }
        int i28 = i15;
        wka wkaVar12 = wkaVarArr2[z ? 1 : 0];
        wkaVar12.b = z4;
        I1(wkaVar12, z7);
        wkaVarArr2[z ? 1 : 0].s.x1(i28);
        wkaVarArr2[z ? 1 : 0].h.e0();
        if (jc9Var3 != null) {
            wkaVarArr2[z ? 1 : 0].h.setRecycledViewPool(jc9Var3);
        }
        if (this.o0 == 2) {
            if (poaVar != null) {
                z11 = poaVar.Q;
            } else {
                z11 = aVar.r0;
            }
            if (z11) {
                this.q0 = true;
                if (poaVar != null) {
                    poaVar.y(true);
                } else {
                    aVar.t(true);
                }
                this.o0 = (byte) 0;
                this.f0 = 0.0f;
                if (t7Var != null) {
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

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        poa poaVar = this.f;
        if (poaVar != null) {
            t7Var = poaVar.B().a(i, i3);
        } else {
            int i4 = ave.t8;
            int e0 = e0(i4);
            int i5 = ave.s8;
            t7 t7Var2 = new t7(context, null, e0, e0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(pm.M(54.0f), -1));
            this.E0.add(t7Var2);
            d79 iconView = t7Var2.getIconView();
            wue wueVar = this.u1;
            if (iconView != null) {
                bwe.s(t7Var2.getIconView(), i5, wueVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                xve M = bwe.M(i4);
                t7Var2.setBackground(background);
                bwe.j(t7Var2, background, null, M, wueVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void F0(e0d e0dVar, String str) {
        getStoriesController().q(this.c1, str, new li9(this, e0dVar, (byte) 10));
    }

    public final void F1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.x1) {
            return;
        }
        if (!c8Var2.getCheckView().a.q && c8Var.getCheckView().a.q) {
            float f = -this.h1;
            this.h1 = f;
            pm.F3(f, c8Var, null);
            return;
        }
        c8Var.setChecked(!c8Var.getCheckView().a.q);
        runnable.run();
    }

    public final void G0(HashSet hashSet, e0d e0dVar, wx5 wx5Var, m8b m8bVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(m8bVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(m8bVar.a, j, e0dVar);
            a0 = rf6.a0(null, null, 2131744149, m8bVar.b);
        } else {
            t8b storiesController = getStoriesController();
            int i = m8bVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(e0dVar);
            storiesController.e0(i, j, arrayList);
            a0 = rf6.a0(null, null, 2131743908, m8bVar.b);
        }
        j41.b0(this.k1).Q(2131623990, 36, pm.X2(a0)).j();
        wx5Var.v();
    }

    public final void G1() {
        if (this.f == null) {
            try {
                int e0 = e0(ave.s8);
                int e02 = e0(ave.t8);
                if (e0 != this.g2 || e02 != this.h2) {
                    this.g2 = e0;
                    this.h2 = e02;
                    t7[] t7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(e0);
                            if (t7Var.getBackground() != null) {
                                ave.G1(t7Var.getBackground(), e02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    public final eka H(Context context) {
        eka ekaVar = new eka(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            ekaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        ekaVar.f0 = (short) 320;
        int i3 = ave.oi;
        int i4 = ave.ni;
        ekaVar.P = i3;
        ekaVar.Q = i4;
        ekaVar.updateColors();
        ekaVar.setUseMinimalWidth(true);
        ekaVar.setDelegate(new fx6(this, (byte) 29));
        return ekaVar;
    }

    public final void H0(int i, e0d e0dVar) {
        getStoriesController().b(i, this.c1, e0dVar);
    }

    public final void H1() {
        yja yjaVar;
        int i = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i < wkaVarArr.length) {
                wka wkaVar = wkaVarArr[i];
                if (wkaVar != null && (yjaVar = wkaVar.h) != null && yjaVar.g0()) {
                    post(new xia(this, (byte) 13));
                    return;
                }
                i++;
            } else {
                pla plaVar = this.n;
                if (plaVar != null) {
                    plaVar.f();
                }
                ila ilaVar = this.s;
                if (ilaVar != null) {
                    ilaVar.f();
                }
                ila ilaVar2 = this.w;
                if (ilaVar2 != null) {
                    ilaVar2.f();
                }
                jla jlaVar = this.r;
                if (jlaVar != null) {
                    jlaVar.X(false);
                }
                ila ilaVar3 = this.x;
                if (ilaVar3 != null) {
                    ilaVar3.f();
                }
                ela elaVar = this.y;
                if (elaVar != null) {
                    elaVar.f();
                }
                rka rkaVar = this.H;
                if (rkaVar != null) {
                    rkaVar.f();
                }
                lka lkaVar = this.S;
                if (lkaVar != null) {
                    lkaVar.f();
                }
                for (sla slaVar : this.b2.values()) {
                    slaVar.c.f();
                }
                return;
            }
        }
    }

    public boolean I() {
        return this instanceof ei5;
    }

    public final void I0(int i, e0d e0dVar, String str) {
        lw8 lw8Var = new lw8(this, i, e0dVar, (byte) 10);
        t8b storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(e0dVar);
        storiesController.e0(i, this.c1, arrayList);
        j41.b0(this.k1).K(2131623980, pm.X2(rf6.G(1, "StoryRemovedFromAlbumTitle", str)), rf6.M0(2131743298, null), lw8Var).j();
    }

    public final void I1(wka wkaVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (wkaVar.b && this.a && !wkaVar.e()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ya9 fastScroll = wkaVar.h.getFastScroll();
        ObjectAnimator objectAnimator = wkaVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            wkaVar.c.cancel();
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
                wkaVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new ij4(fastScroll));
            wkaVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public final void J() {
        sja sjaVar = this.O;
        if (sjaVar != null && sjaVar.h()) {
            cz8 currentPage = sjaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            sjaVar.m(false, false);
        }
        uja ujaVar = this.P;
        if (ujaVar != null && ujaVar.f) {
            x1(false);
        }
    }

    public final void J0(e0d e0dVar) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(e0dVar)), false, null);
        j41.b0(this.k1).G(2131623980, 5000, rf6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void J1() {
        boolean z;
        float f;
        t7 t7Var = this.k0;
        if (t7Var != null) {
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
            t7Var.setAlpha(f);
            if (z) {
                if (t7Var.getBackground() != null) {
                    t7Var.setBackground(null);
                }
            } else if (t7Var.getBackground() == null) {
                int i = ave.t8;
                rq9 d0 = ave.d0(e0(i), 5, -1);
                xve M = bwe.M(i);
                t7Var.setBackground(d0);
                bwe.j(t7Var, d0, null, M, this.u1);
            }
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        wka[] wkaVarArr = this.b0;
        motionEvent.offsetLocation(x - wkaVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - wkaVarArr[0].getY()) - wkaVarArr[0].h.getFastScroll().getY());
        return wkaVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void K1() {
        int i;
        sja sjaVar = this.O;
        if (sjaVar != null) {
            int M = pm.M(48.0f) + this.S1;
            ml3 ml3Var = this.G0;
            if (ml3Var != null) {
                i = (int) ml3Var.c(pm.M(7.0f));
            } else {
                i = 0;
            }
            sjaVar.setPaddingTop(M + i);
        }
    }

    public final boolean L(int i) {
        kla[] klaVarArr = this.j1.n;
        if (klaVarArr == null) {
            return false;
        }
        kla[] klaVarArr2 = this.i1;
        if (i == 0) {
            kla klaVar = klaVarArr2[i];
            if (!klaVar.h) {
                int[] iArr = klaVar.f;
                int[] iArr2 = klaVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = klaVarArr2[i].f;
            int[] iArr4 = klaVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        klaVarArr2[i].a.addAll(klaVarArr[i].a);
        klaVarArr2[i].c.addAll(klaVarArr[i].c);
        for (Map.Entry entry : klaVarArr[i].d.entrySet()) {
            klaVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            klaVarArr2[i].b[i3] = klaVarArr[i].b[i3].clone();
            kla klaVar2 = klaVarArr2[i];
            int[] iArr5 = klaVar2.j;
            kla klaVar3 = klaVarArr[i];
            iArr5[i3] = klaVar3.j[i3];
            klaVar2.i[i3] = klaVar3.i[i3];
        }
        klaVarArr2[i].e.addAll(klaVarArr[i].e);
        return !klaVarArr[i].a.isEmpty();
    }

    public final void L0(int i, long j) {
        h8b A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.w1(i3).n1(A.b);
        tLMethod.album_id = ((m8b) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, null);
        A.g(true);
    }

    public final boolean M(int i, zka zkaVar) {
        final ?? r15;
        zka zkaVar2;
        zka zkaVar3;
        boolean z;
        boolean z2;
        l8b l8bVar;
        iqb O0;
        jqb jqbVar;
        rja rjaVar;
        rja rjaVar2;
        ?? r11;
        byte b;
        int i3;
        c0b c0bVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z3;
        zka zkaVar4;
        c8 c8Var2;
        c8 c8Var3;
        sla B1;
        boolean n0 = n0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        gg7 w1 = gg7.w1(currentAccount);
        long j = this.c1;
        s8d b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (A0(i) && h && (B1 = B1(i)) != null) {
            int i4 = B1.b;
            zkaVar.p0(2131231776, new bja(this, i4, (byte) 0), rf6.M0(2131744216, null), false, true);
            h(zkaVar, eVar, this.c1, i4);
            zkaVar.p0(2131232813, new bja(this, i4, (byte) 2), rf6.M0(2131744208, null), false, true);
            zkaVar.p0(2131232123, new bja(this, i4, (byte) 3), rf6.M0(2131744214, null), true, true);
            zkaVar.t();
            i(zkaVar);
            return true;
        }
        if (i == 14) {
            sja sjaVar = this.O;
            if (sjaVar != null) {
                cz8 currentPage = sjaVar.getCurrentPage();
                if (currentPage == null) {
                    c0bVar = null;
                } else {
                    c0bVar = currentPage.e;
                }
                if (c0bVar != null) {
                    long j3 = sjaVar.c;
                    int i5 = sjaVar.b;
                    if (j3 == zhf.h(i5).e()) {
                        w = true;
                    } else if (j3 >= 0) {
                        w = false;
                    } else {
                        w = gd2.w(5, gg7.w1(i5).O0(Long.valueOf(-j3)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!c0bVar.c) {
                        str = 0;
                        c8Var = zkaVar.p0(2131231903, new s2a(c0bVar, runnableArr, (byte) 16), rf6.M0(2131750075, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z3 = false;
                    }
                    if (sjaVar.b()) {
                        zkaVar.p0(2131231838, new xia(this, (byte) 11), rf6.M0(2131749976, str), false, true);
                        z3 = true;
                    }
                    if (sjaVar.e.h()) {
                        if (c0bVar.i().isEmpty() && !currentPage.d) {
                            zkaVar4 = zkaVar;
                        } else {
                            zkaVar.p0(2131232813, new xia(this, (byte) 12), rf6.M0(2131749910, str), false, true);
                            zkaVar4 = zkaVar;
                        }
                        z3 = true;
                    } else {
                        zkaVar4 = zkaVar;
                    }
                    if (z3) {
                        zkaVar4.t();
                    }
                    c8 A = zkaVar4.A(rf6.M0(2131750073, str));
                    c8 A2 = zkaVar4.A(rf6.M0(2131750077, str));
                    c8 A3 = zkaVar4.A(rf6.M0(2131750072, str));
                    c8 A4 = zkaVar4.A(rf6.M0(2131750074, str));
                    if (w) {
                        zkaVar4.t();
                        c8 A5 = zkaVar4.A(rf6.M0(2131750079, str));
                        c8Var3 = zkaVar4.A(rf6.M0(2131750078, str));
                        c8Var2 = A5;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    c0b c0bVar2 = c0bVar;
                    b6a b6aVar = new b6a(c8Var, c0bVar2, A, A2, A3, A4, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = b6aVar;
                    b6aVar.run();
                    fz8.l(A, c0bVar2, runnableArr[0], 1);
                    fz8.l(A2, c0bVar2, runnableArr[0], 2);
                    fz8.l(A3, c0bVar2, runnableArr[0], 4);
                    fz8.l(A4, c0bVar2, runnableArr[0], 8);
                    if (w) {
                        fz8.l(c8Var4, c0bVar2, runnableArr[0], 256);
                        fz8.l(c8Var5, c0bVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit && (rjaVar = this.N) != null) {
            int itemsCount = rjaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().r4.K2.f()) {
                r11 = 0;
                rjaVar2 = rjaVar;
                b = 5;
                zkaVar.p0(2131232059, new xia(this, (byte) 4), rf6.M0(2131746248, null), false, true);
            } else {
                rjaVar2 = rjaVar;
                r11 = 0;
                b = 5;
            }
            if (itemsCount > 1 && !rjaVar2.d()) {
                zkaVar.p0(2131232813, new xia(this, b), rf6.M0(2131746221, r11), false, true);
            }
            if (itemsCount > 0) {
                if (rjaVar2.d()) {
                    i3 = 2131746219;
                } else {
                    i3 = 2131746220;
                }
                zkaVar.p0(2131232372, new xia(this, (byte) 6), rf6.M0(i3, r11), false, true);
            }
            if (!TextUtils.isEmpty(rjaVar2.getCurrentLang())) {
                zkaVar.p0(2131232123, new xia(this, (byte) 7), rf6.a0(r11, r11, 2131746222, paf.H0(rjaVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            zkaVar.p0(2131232128, new xia(this, (byte) 8), rf6.M0(2131745393, null), false, true);
            zkaVar.t();
            zkaVar.p0(2131232198, new xia(this, (byte) 9), rf6.M0(2131754383, null), false, true);
            zkaVar.p0(2131232123, new xia(this, (byte) 10), rf6.M0(2131751513, null), false, true);
            return true;
        } else {
            if ((i == 8 || A0(i)) && h) {
                r15 = 1;
                zkaVar2 = zkaVar;
                zkaVar2.p0(2131231778, new xia(this, (byte) 2), rf6.M0(2131744225, null), false, true);
                zkaVar2.t();
            } else {
                zkaVar2 = zkaVar;
                r15 = 1;
            }
            i(zkaVar2);
            if (!nth.B(j)) {
                if (b2 == null || !b2.bot) {
                    zkaVar2.p0(2131232092, new bja(this, i, r15), rf6.M0(2131752585, null), false, true);
                    if (this.W0 != null && !z0() && (O0 = gg7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) != null && (jqbVar = O0.admin_rights) != null && jqbVar.edit_stories) {
                        zkaVar3 = zkaVar;
                        zkaVar3.p0(2131232066, new xia(this, (byte) 3), rf6.M0(2131747342, null), false, true);
                    } else {
                        zkaVar3 = zkaVar;
                    }
                    kla[] klaVarArr = this.i1;
                    if (!n0) {
                        kla klaVar = klaVarArr[0];
                        if (!klaVar.s || !klaVar.r) {
                            boolean[] zArr = klaVar.i;
                            if (zArr[0] && zArr[r15] && klaVar.l) {
                                return r15;
                            }
                        }
                    }
                    zkaVar3.t();
                    final c8 A6 = zkaVar3.A(rf6.M0(2131748259, null));
                    final c8 A7 = zkaVar3.A(rf6.M0(2131748258, null));
                    if (n0) {
                        final rla C1 = C1(i);
                        if (C1 != null && (l8bVar = C1.s) != null) {
                            A6.setChecked(l8bVar.n);
                            A7.setChecked(C1.s.o);
                        }
                        A6.setOnClickListener(new View.OnClickListener(this) {
                            public final tla b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b3 = r5;
                                final rla rlaVar = C1;
                                final c8 c8Var6 = A7;
                                final c8 c8Var7 = A6;
                                tla tlaVar = this.b;
                                switch (b3) {
                                    case 0:
                                        tlaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                l8b l8bVar2;
                                                l8b l8bVar3;
                                                byte b4 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                rla rlaVar2 = rlaVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (rlaVar2 != null && (l8bVar2 = rlaVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            l8bVar2.n = z4;
                                                            l8bVar2.o = z5;
                                                            l8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (rlaVar2 != null && (l8bVar3 = rlaVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            l8bVar3.n = z6;
                                                            l8bVar3.o = z7;
                                                            l8bVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        tlaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                l8b l8bVar2;
                                                l8b l8bVar3;
                                                byte b4 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                rla rlaVar2 = rlaVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (rlaVar2 != null && (l8bVar2 = rlaVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            l8bVar2.n = z4;
                                                            l8bVar2.o = z5;
                                                            l8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (rlaVar2 != null && (l8bVar3 = rlaVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            l8bVar3.n = z6;
                                                            l8bVar3.o = z7;
                                                            l8bVar3.d(true);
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
                        A7.setOnClickListener(new View.OnClickListener(this) {
                            public final tla b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b3 = r5;
                                final rla rlaVar = C1;
                                final c8 c8Var6 = A6;
                                final c8 c8Var7 = A7;
                                tla tlaVar = this.b;
                                switch (b3) {
                                    case 0:
                                        tlaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                l8b l8bVar2;
                                                l8b l8bVar3;
                                                byte b4 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                rla rlaVar2 = rlaVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (rlaVar2 != null && (l8bVar2 = rlaVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            l8bVar2.n = z4;
                                                            l8bVar2.o = z5;
                                                            l8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (rlaVar2 != null && (l8bVar3 = rlaVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            l8bVar3.n = z6;
                                                            l8bVar3.o = z7;
                                                            l8bVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        tlaVar.F1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                l8b l8bVar2;
                                                l8b l8bVar3;
                                                byte b4 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                rla rlaVar2 = rlaVar;
                                                switch (b4) {
                                                    case 0:
                                                        if (rlaVar2 != null && (l8bVar2 = rlaVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            l8bVar2.n = z4;
                                                            l8bVar2.o = z5;
                                                            l8bVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (rlaVar2 != null && (l8bVar3 = rlaVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            l8bVar3.n = z6;
                                                            l8bVar3.o = z7;
                                                            l8bVar3.d(true);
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
                    byte b3 = klaVarArr[0].q;
                    if (b3 != 0 && b3 != r15) {
                        z = false;
                    } else {
                        z = r15;
                    }
                    A6.setChecked(z);
                    byte b4 = klaVarArr[0].q;
                    if (b4 != 0 && b4 != 2) {
                        z2 = false;
                    } else {
                        z2 = r15;
                    }
                    A7.setChecked(z2);
                    A6.setOnClickListener(new View.OnClickListener(this) {
                        public final tla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b5 = r4;
                            final c8 c8Var6 = A7;
                            final c8 c8Var7 = A6;
                            final tla tlaVar = this.b;
                            switch (b5) {
                                case 0:
                                    tlaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            tla tlaVar2 = tlaVar;
                                            switch (b6) {
                                                case 0:
                                                    tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    tlaVar2.y();
                                                    return;
                                                default:
                                                    tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    tlaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    tlaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            tla tlaVar2 = tlaVar;
                                            switch (b6) {
                                                case 0:
                                                    tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    tlaVar2.y();
                                                    return;
                                                default:
                                                    tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    tlaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    A7.setOnClickListener(new View.OnClickListener(this) {
                        public final tla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b5 = r15;
                            final c8 c8Var6 = A6;
                            final c8 c8Var7 = A7;
                            final tla tlaVar = this.b;
                            switch (b5) {
                                case 0:
                                    tlaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            tla tlaVar2 = tlaVar;
                                            switch (b6) {
                                                case 0:
                                                    tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    tlaVar2.y();
                                                    return;
                                                default:
                                                    tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    tlaVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    tlaVar.F1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            byte b7 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            tla tlaVar2 = tlaVar;
                                            switch (b6) {
                                                case 0:
                                                    tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    tlaVar2.y();
                                                    return;
                                                default:
                                                    tlaVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    tlaVar2.y();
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
        h8b A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((m8b) A.h.get(c)).b = str;
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.w1(i3).n1(A.b);
        tLMethod.album_id = i;
        tLMethod.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, null);
        A.g(true);
    }

    public final void M1(boolean z) {
        sja sjaVar;
        uja ujaVar;
        boolean z2 = true;
        B(true, true);
        d79 d79Var = this.j0;
        if (d79Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((sjaVar = this.O) == null || !sjaVar.h()) && ((ujaVar = this.P) == null || !ujaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        d79Var.setAlpha(f);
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

    public final void N(int i, rb9 rb9Var, boolean z) {
        ala alaVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((l86) rb9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (K0 <= ((ala) arrayList.get(i3)).b) {
                        alaVar = (ala) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    alaVar = null;
                    break;
                }
            }
            if (alaVar == null) {
                alaVar = (ala) c50.g(1, arrayList);
            }
            if (alaVar != null) {
                C0(i, alaVar.d, alaVar.b + 1, z);
            }
        }
    }

    public final void N0(boolean z) {
        long j = this.d;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !x0()) {
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = i2[i3];
                kla[] klaVarArr = this.i1;
                if (!klaVarArr[i4].h || z) {
                    long j3 = this.c1;
                    if (!nth.B(j3)) {
                        klaVarArr[i4].h = false;
                        ?? tLMethod = new TLMethod();
                        if (i4 == 0) {
                            byte b = klaVarArr[i4].q;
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
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tLMethod, new mr6(this, klaVarArr[i4].p, i4, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void N1(wka wkaVar) {
        boolean z;
        boolean h1 = wkaVar.h.h1();
        if (h1) {
            wkaVar.h.setSectionsDrawBackground(this.R1);
        }
        if (this.R1 && !h1 && wkaVar.y != 15) {
            z = true;
        } else {
            z = false;
        }
        wkaVar.setDrawPageBackground(z);
        if (wkaVar.y == 15) {
            Drawable drawable = wkaVar.S;
            if (drawable == null) {
                drawable = wkaVar.getBackground();
            }
            Drawable d = ur8.d(drawable, this.k1.getCurrentAccount(), this.c1, ave.I.o());
            if (!this.R1) {
                wkaVar.setWallpaper(null);
                wkaVar.setBackground(d);
                wkaVar.setOutlineProvider(new jk((byte) 17));
                wkaVar.setClipToOutline(true);
                return;
            }
            wkaVar.setBackground(null);
            wkaVar.setClipToOutline(false);
            wkaVar.setWallpaper(d);
            return;
        }
        wkaVar.setClipToOutline(false);
        wkaVar.setBackground(null);
        wkaVar.setWallpaper(null);
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (!pm.S1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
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
        kla[] klaVarArr = this.i1;
        if (i == 0) {
            byte b = klaVarArr[0].q;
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
        klaVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, klaVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), klaVarArr[i].p, null, null);
    }

    public final void O1(wka wkaVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i3 = wkaVar.y;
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
        FrameLayout.LayoutParams d = g2i.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Z(wkaVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = wkaVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        wkaVar.n.setLayoutParams(d);
    }

    public final String P(boolean z) {
        int i;
        int i3;
        mfc mfcVar;
        rja rjaVar;
        if (!p0()) {
            return rf6.M0(2131752960, null);
        }
        if (z && (rjaVar = this.N) != null) {
            return rjaVar.getBotPreviewsSubtitle();
        }
        lka lkaVar = this.S;
        if (lkaVar != null && lkaVar.s != null) {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < lkaVar.s.i.size(); i4++) {
                z77 z77Var = (z77) lkaVar.s.i.get(i4);
                e0d e0dVar = z77Var.l;
                if (e0dVar != null && (mfcVar = e0dVar.media) != null) {
                    if (z77.Y4(mfcVar.document)) {
                        i3++;
                    } else if (z77Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i3 = 0;
        }
        if (i == 0 && i3 == 0) {
            return rf6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(rf6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(rf6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public int P0() {
        return 0;
    }

    public final void P1(boolean z) {
        int i = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i < wkaVarArr.length) {
                int childCount = wkaVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = wkaVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof qia) {
                        ((qia) childAt).b(false, z);
                    } else if (childAt instanceof wla) {
                        ((wla) childAt).j(false, z);
                    } else if (childAt instanceof tia) {
                        ((tia) childAt).f(false, z);
                    } else if (childAt instanceof mia) {
                        ((mia) childAt).e(false, z);
                    } else if (childAt instanceof dx2) {
                        ((dx2) childAt).c(false, z);
                    } else if (childAt instanceof hh3) {
                        ((hh3) childAt).a0(false, z);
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
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[1];
        float f2 = 0.0f;
        if (wkaVar != null && wkaVar.y == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        wka wkaVar2 = wkaVarArr[0];
        if (wkaVar2 != null && wkaVar2.y == 11) {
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

    public final wka R(int i) {
        int i3 = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i3 < wkaVarArr.length) {
                wka wkaVar = wkaVarArr[i3];
                if (wkaVar != null && wkaVar.y == i) {
                    return wkaVar;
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
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        boolean z = true;
        wka wkaVar = this.b0[1];
        if (wkaVar == null || wkaVar.y != 11) {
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
        scaleX.scaleY(f3).withEndAction(new hja(this, z, (byte) 0)).setDuration(420L).setInterpolator(t43.h).start();
    }

    public final void S0() {
        l8b l8bVar;
        l8b l8bVar2;
        this.w1.a();
        lka lkaVar = this.S;
        if (lkaVar != null && (l8bVar2 = lkaVar.s) != null && l8bVar2 != null) {
            l8bVar2.z(lkaVar.w);
        }
        lka lkaVar2 = this.T;
        if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null && l8bVar != null) {
            l8bVar.z(lkaVar2.w);
        }
        for (sla slaVar : this.b2.values()) {
            lka lkaVar3 = slaVar.c;
            l8b l8bVar3 = lkaVar3.s;
            if (l8bVar3 != null && l8bVar3 != null) {
                l8bVar3.z(lkaVar3.w);
            }
        }
    }

    public final void S1() {
        boolean z;
        int i;
        l8b l8bVar;
        boolean p0 = p0();
        t7 t7Var = this.n0;
        t7 t7Var2 = this.m0;
        int i3 = 8;
        if (p0) {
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
                SparseArray[] sparseArrayArr = this.S0;
                if (i4 < sparseArrayArr[0].size()) {
                    z77 z77Var = (z77) sparseArrayArr[0].valueAt(i4);
                    lka lkaVar = this.S;
                    if (lkaVar != null && (l8bVar = lkaVar.s) != null && !l8bVar.m(z77Var.j1())) {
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
        } else if (A0(getClosestTab())) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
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

    public final void T0(int i, View view, z77 z77Var, int i3) {
        tcd tcdVar;
        String str;
        char c;
        int i4;
        int i5;
        boolean z;
        if (z77Var != null && !t0()) {
            uja ujaVar = this.P;
            if (ujaVar == null || !ujaVar.f) {
                int i6 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i6 = 0;
                String str2 = null;
                l8b l8bVar = null;
                if (this.r1) {
                    int i7 = 8;
                    if (i3 != 8 || p()) {
                        if (z77.E0(z77Var.k) == this.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.S0;
                        if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                            sparseArrayArr[c].remove(z77Var.j1());
                            if (!z77Var.s(false, null)) {
                                this.T0--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(z77Var.j1(), z77Var);
                                if (!z77Var.s(false, null)) {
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
                            S1();
                        }
                        this.U0 = false;
                        if (view instanceof qia) {
                            qia qiaVar = (qia) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                                z2 = true;
                            }
                            qiaVar.b(z2, true);
                        } else if (view instanceof xla) {
                            xla xlaVar = (xla) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            xlaVar.b(0, z, true);
                        } else if (view instanceof tia) {
                            tia tiaVar = (tia) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                                z3 = true;
                            }
                            tiaVar.f(z3, true);
                        } else if (view instanceof mia) {
                            mia miaVar = (mia) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                                z4 = true;
                            }
                            miaVar.e(z4, true);
                        } else if (view instanceof dx2) {
                            dx2 dx2Var = (dx2) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                                z5 = true;
                            }
                            dx2Var.c(z5, true);
                        } else if (view instanceof wla) {
                            wla wlaVar = (wla) view;
                            if (sparseArrayArr[c].indexOfKey(z77Var.j1()) >= 0) {
                                z6 = true;
                            }
                            wlaVar.j(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    aka akaVar = this.g1;
                    kla[] klaVarArr = this.i1;
                    e eVar = this.k1;
                    if (i3 == 0) {
                        kla klaVar = klaVarArr[i3];
                        int i8 = i - klaVar.m;
                        if (i8 >= 0 && i8 < klaVar.a.size()) {
                            PhotoViewer.q0().U1(null, eVar, null);
                            PhotoViewer.q0().o1(klaVarArr[i3].a, i8, this.c1, this.V0, this.d, akaVar);
                        }
                    } else if (i3 != 2 && i3 != 4) {
                        if (i3 == 5) {
                            PhotoViewer.q0().U1(null, eVar, null);
                            int indexOf = klaVarArr[i3].a.indexOf(z77Var);
                            if (indexOf < 0) {
                                PhotoViewer.q0().o1(zo6.t(z77Var), 0, 0L, 0L, 0L, akaVar);
                            } else {
                                PhotoViewer.q0().o1(klaVarArr[i3].a, indexOf, this.c1, this.V0, this.d, akaVar);
                            }
                        } else if (i3 == 1) {
                            if (view instanceof qia) {
                                qia qiaVar2 = (qia) view;
                                TLRPC.Document I0 = z77Var.I0();
                                if (qiaVar2.K) {
                                    if (z77Var.x()) {
                                        PhotoViewer.q0().U1(null, eVar, null);
                                        int indexOf2 = klaVarArr[i3].a.indexOf(z77Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.q0().o1(zo6.t(z77Var), 0, 0L, 0L, 0L, akaVar);
                                            return;
                                        }
                                        PhotoViewer.q0().o1(klaVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, akaVar);
                                        return;
                                    }
                                    pm.u2(z77Var, eVar.getParentActivity(), eVar);
                                } else if (!qiaVar2.J) {
                                    z77 message = qiaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().a0(I0, message, 0, 0);
                                    qiaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(I0);
                                    qiaVar2.f(true);
                                }
                            }
                        } else if (i3 == 3) {
                            try {
                                if (z77.s1(z77Var.k) != null) {
                                    tcdVar = z77.s1(z77Var.k).webpage;
                                } else {
                                    tcdVar = null;
                                }
                                if (tcdVar != null && !(tcdVar instanceof fdd)) {
                                    if (tcdVar.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(z77Var) == null) {
                                            eVar.createArticleViewer(false).L(z77Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = tcdVar.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        px3.D0(eVar, z77Var, this.g1, tcdVar.site_name, tcdVar.description, tcdVar.url, tcdVar.embed_url, tcdVar.embed_width, tcdVar.embed_height, -1, false);
                                        return;
                                    }
                                    str = tcdVar.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((tia) view).I;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    f1(str);
                                }
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                        } else if (n0(i3)) {
                            rla C1 = C1(i3);
                            if (C1 != null) {
                                l8bVar = C1.s;
                            }
                            if (l8bVar != null) {
                                efb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int j1 = z77Var.j1();
                                b9b a = b9b.a(this.b0[0].h);
                                a.e = new uv9(l8bVar, (byte) 9);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                                    i6 = pm.M(68.0f);
                                }
                                a.s += i6;
                                orCreateStoryViewer.G(context, j1, l8bVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof mia) {
                        ((mia) view).a();
                    }
                }
                J1();
            }
        }
    }

    public void T1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tla.T1(boolean):void");
    }

    public final int U(boolean z) {
        int i;
        int i3 = this.O1 + this.U1;
        if (z) {
            i = pm.M(52.0f);
        } else {
            i = 0;
        }
        return i3 + i;
    }

    public final boolean U0(z77 z77Var, View view, int i, boolean z) {
        uja ujaVar;
        char c;
        int i3;
        int i4;
        final e0d e0dVar;
        byte b;
        lka lkaVar;
        l8b l8bVar;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && z77Var != null && ((ujaVar = this.P) == null || !ujaVar.f)) {
                pm.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                int i5 = 8;
                if (z && ((A0(getClosestTab()) || getClosestTab() == 8) && !this.r1)) {
                    if (view instanceof wla) {
                        wla wlaVar = (wla) view;
                        wlaVar.k(wlaVar.r, wlaVar.n, true);
                    }
                    e0d e0dVar2 = z77Var.l;
                    if (e0dVar2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = e0dVar2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean A0 = A0(getClosestTab());
                        wx5 L = wx5.L(eVar, view);
                        wx5 M = L.M();
                        M.b(2131231249, rf6.M0(2131753710, null), new po1(L, (byte) 0), false);
                        M.k();
                        wx5.e(M, getStoriesController().A(j, true), hashSet, true, new lea(this, e0dVar2, L, (byte) 3), new qv0(this, hashSet, e0dVar2, L, (byte) 22));
                        L.b(2131231778, rf6.M0(2131744223, null), new y20(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232372, rf6.M0(2131744207, null), new mga(this, z77Var, view, i, (byte) 3), false);
                        if (A0) {
                            int z1 = z1(getClosestTab());
                            String v = getStoriesController().v(z1, j);
                            L.b(2131232813, rf6.M0(2131744208, null), new bja(this, z1, (byte) 4), false);
                            e0dVar = e0dVar2;
                            L.b(2131232344, rf6.M0(2131744209, null), new mga(this, z1, e0dVar, v, (byte) 4), false);
                            b = 3;
                        } else {
                            e0dVar = e0dVar2;
                            if (getClosestTab() == 8 && (lkaVar = this.S) != null && (l8bVar = lkaVar.s) != null) {
                                if (l8bVar.m(e0dVar.id)) {
                                    L.b(2131231008, rf6.M0(2131744205, null), new Runnable(this) {
                                        public final tla b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            e0d e0dVar3 = e0dVar;
                                            tla tlaVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tlaVar.u1, tlaVar.getContext());
                                                    String M0 = rf6.M0(2131751410, null);
                                                    bf bfVar = alertDialog$Builder.a;
                                                    bfVar.V = M0;
                                                    bfVar.X = rf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(rf6.M0(2131751521, null), new oja(tlaVar, e0dVar3));
                                                    alertDialog$Builder.g(rf6.M0(2131752532, null), new qba((byte) 10));
                                                    bfVar.show();
                                                    bfVar.i();
                                                    return;
                                                case 1:
                                                    tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), false);
                                                    return;
                                                case 2:
                                                    tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), true);
                                                    return;
                                                default:
                                                    tlaVar.J0(e0dVar3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231004, rf6.M0(2131744210, null), new Runnable(this) {
                                        public final tla b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r3;
                                            e0d e0dVar3 = e0dVar;
                                            tla tlaVar = this.b;
                                            switch (b2) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tlaVar.u1, tlaVar.getContext());
                                                    String M0 = rf6.M0(2131751410, null);
                                                    bf bfVar = alertDialog$Builder.a;
                                                    bfVar.V = M0;
                                                    bfVar.X = rf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(rf6.M0(2131751521, null), new oja(tlaVar, e0dVar3));
                                                    alertDialog$Builder.g(rf6.M0(2131752532, null), new qba((byte) 10));
                                                    bfVar.show();
                                                    bfVar.i();
                                                    return;
                                                case 1:
                                                    tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), false);
                                                    return;
                                                case 2:
                                                    tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), true);
                                                    return;
                                                default:
                                                    tlaVar.J0(e0dVar3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            b = 3;
                            L.b(2131232066, rf6.M0(2131744215, null), new Runnable(this) {
                                public final tla b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b2 = r3;
                                    e0d e0dVar3 = e0dVar;
                                    tla tlaVar = this.b;
                                    switch (b2) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tlaVar.u1, tlaVar.getContext());
                                            String M0 = rf6.M0(2131751410, null);
                                            bf bfVar = alertDialog$Builder.a;
                                            bfVar.V = M0;
                                            bfVar.X = rf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(rf6.M0(2131751521, null), new oja(tlaVar, e0dVar3));
                                            alertDialog$Builder.g(rf6.M0(2131752532, null), new qba((byte) 10));
                                            bfVar.show();
                                            bfVar.i();
                                            return;
                                        case 1:
                                            tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), false);
                                            return;
                                        case 2:
                                            tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), true);
                                            return;
                                        default:
                                            tlaVar.J0(e0dVar3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232123, rf6.M0(2131751521, null), new Runnable(this) {
                            public final tla b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b2 = r3;
                                e0d e0dVar3 = e0dVar;
                                tla tlaVar = this.b;
                                switch (b2) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tlaVar.u1, tlaVar.getContext());
                                        String M0 = rf6.M0(2131751410, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M0;
                                        bfVar.X = rf6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(rf6.M0(2131751521, null), new oja(tlaVar, e0dVar3));
                                        alertDialog$Builder.g(rf6.M0(2131752532, null), new qba((byte) 10));
                                        bfVar.show();
                                        bfVar.i();
                                        return;
                                    case 1:
                                        tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), false);
                                        return;
                                    case 2:
                                        tlaVar.h1(new ArrayList(Collections.singletonList(Integer.valueOf(e0dVar3.id))), true);
                                        return;
                                    default:
                                        tlaVar.J0(e0dVar3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = b;
                        L.u = true;
                        L.v = true;
                        L.S = true;
                        L.T = b;
                        Point point = pm.q;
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
                    if (z77.E0(z77Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(z77Var.j1(), z77Var);
                    if (!z77Var.s(false, null)) {
                        this.T0++;
                    }
                    if (this.T0 == 0) {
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
                        pm.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i6++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof qia) {
                        ((qia) view).b(true, true);
                    } else if (view instanceof xla) {
                        ((xla) view).b(i, true, true);
                    } else if (view instanceof tia) {
                        ((tia) view).f(true, true);
                    } else if (view instanceof mia) {
                        ((mia) view).e(true, true);
                    } else if (view instanceof dx2) {
                        ((dx2) view).c(true, true);
                    } else if (view instanceof wla) {
                        ((wla) view).j(true, true);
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
        wka wkaVar = this.b0[0];
        if (s0(wkaVar)) {
            bb5 bb5Var = wkaVar.O;
            ab5 ab5Var = bb5Var.b;
            rb9 rb9Var = bb5Var.a;
            if (bb5Var.e == 0 && bb5Var.c.g(i3) >= 0 && rb9Var.getWidth() > 0 && rb9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(rb9Var.getHeight(), ab5Var.W1()));
                float height2 = rb9Var.getHeight() - rb9Var.getPaddingBottom();
                float width = rb9Var.getWidth() / 2.0f;
                if (height2 > max) {
                    height = (max + height2) / 2.0f;
                } else {
                    height = rb9Var.getHeight() / 2.0f;
                }
                if (ab5Var.t0(height)) {
                    cb5 cb5Var = bb5Var.d;
                    if (cb5Var.e == 2) {
                        cb5Var.e = (byte) 3;
                        cb5Var.g = -1;
                        cb5Var.f = -1;
                    }
                    if (bb5Var.b(width, height)) {
                        bb5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (s0(wkaVar)) {
            wkaVar.s.x1(i3);
            wkaVar.h.e0();
            pm.a4(wkaVar.h);
        }
    }

    public final int V(int i) {
        int i3;
        int Z = Z(i) + pm.M(54.0f) + this.S1 + this.T1 + this.e2;
        int i4 = 0;
        if (i == 9) {
            i3 = pm.M(64.0f);
        } else {
            i3 = 0;
        }
        int i5 = Z + i3;
        if (i == 0 || n0(i)) {
            i4 = pm.M(2.0f);
        }
        return i5 + i4;
    }

    public boolean V0(ksb ksbVar, boolean z, View view) {
        return false;
    }

    public final Boolean V1(View view, View view2) {
        if (!t0()) {
            wka[] wkaVarArr = this.b0;
            boolean z = false;
            wka wkaVar = wkaVarArr[0];
            if (wkaVar != null) {
                boolean n0 = n0(wkaVar.y);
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
                        oia.C(T);
                    } else if (Y(wkaVarArr[0].y) >= 5 || A0(wkaVarArr[0].y)) {
                        oia.G(T);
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
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[1];
        if (wkaVar != null && i0(wkaVar.y)) {
            f2 = 0.0f + f;
        }
        wka wkaVar2 = wkaVarArr[0];
        if (wkaVar2 != null && i0(wkaVar2.y)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void W0(float f) {
        wka wkaVar;
        int i;
        int i3;
        wka wkaVar2;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        wka[] wkaVarArr = this.b0;
        if (i4 != 0 || wkaVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                wkaVarArr[0].setTranslationX((-f) * wkaVar2.getMeasuredWidth());
                wkaVarArr[1].setTranslationX(wkaVarArr[0].getMeasuredWidth() - (wkaVarArr[0].getMeasuredWidth() * f));
            } else {
                wkaVarArr[0].setTranslationX(wkaVar.getMeasuredWidth() * f);
                wkaVarArr[1].setTranslationX((wkaVarArr[0].getMeasuredWidth() * f) - wkaVarArr[0].getMeasuredWidth());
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
            t7 t7Var = this.e0;
            if (t7Var != null && !q()) {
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
                wka wkaVar3 = wkaVarArr[0];
                wkaVarArr[0] = wkaVarArr[1];
                wkaVarArr[1] = wkaVar3;
                wkaVar3.setVisibility(8);
                if (t7Var != null && this.o0 == 2) {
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
            wka[] wkaVarArr = this.b0;
            boolean z = false;
            wka wkaVar = wkaVarArr[0];
            if (wkaVar != null) {
                if (!this.d1 || !n0(wkaVar.y)) {
                    boolean n0 = n0(wkaVarArr[0].y);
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
                            oia.C(T);
                        } else if (Y(wkaVarArr[0].y) >= 5 || A0(wkaVarArr[0].y)) {
                            oia.G(T);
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
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[1];
        if (wkaVar != null && w0(wkaVar.y) && wkaVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        wka wkaVar2 = wkaVarArr[0];
        if (wkaVar2 != null && w0(wkaVar2.y) && wkaVarArr[0].y != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final int Y(int i) {
        rla C1;
        l8b l8bVar;
        if (n0(i) && (C1 = C1(i)) != null && (l8bVar = C1.s) != null) {
            return l8bVar.g();
        }
        return 0;
    }

    public final int Z(int i) {
        float f;
        uja ujaVar = this.P;
        if (ujaVar != null && (A0(i) || i == 8)) {
            f = ujaVar.getVisibilityFactor() * pm.M(40.0f);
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
        qla qlaVar = this.T.x;
        if (qlaVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            qlaVar.b(z4);
        }
        qla qlaVar2 = this.S.x;
        if (qlaVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            qlaVar2.b(z3);
        }
        for (sla slaVar : this.b2.values()) {
            lka lkaVar = slaVar.c;
            if (lkaVar.s != null) {
                qla qlaVar3 = lkaVar.x;
                if (z && getClosestTab() == slaVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qlaVar3.b(z2);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            gs1 gs1Var = this.A0;
            if (gs1Var != null && gs1Var.a() && getSelectedTab() == 11) {
                i = 2131745397;
            } else {
                i = 2131745365;
            }
            t7Var.setSearchFieldHint(rf6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public void a1(float f) {
        R0();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.ui));
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.si));
        hashSet.add(Integer.valueOf(ave.ti));
        hashSet.add(Integer.valueOf(ave.E6));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.kj));
        hashSet.add(Integer.valueOf(ave.ri));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.di));
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.r7));
        hashSet.add(Integer.valueOf(ave.n7));
        hashSet.add(Integer.valueOf(ave.q7));
        hashSet.add(Integer.valueOf(ave.Vd));
        hashSet.add(Integer.valueOf(ave.hd));
    }

    public final void b1(int i, long j, e eVar) {
        new g6a(eVar, j, this.f1[1], new uq7(this, j, i, (byte) 2)).show();
    }

    public final float c0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i3 >= wkaVarArr.length) {
                break;
            }
            wka wkaVar = wkaVarArr[i3];
            if (wkaVar != null) {
                int i5 = wkaVar.y;
                if ((z && i == 8 && A0(i5)) || i5 == i) {
                    i4++;
                    width = wkaVarArr[i3].getTranslationX();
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
        sk.s0(eVar, rf6.M0(2131751521, null), pm.X2(rf6.a0(null, null, 2131744213, getStoriesController().v(i, j))), rf6.M0(2131751521, null), true, new gy1(this, j, i, (byte) 6));
    }

    public final float d0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i3 < wkaVarArr.length) {
                wka wkaVar = wkaVarArr[i3];
                if (wkaVar != null) {
                    int i4 = wkaVar.y;
                    if ((z && i == 8 && A0(i4)) || i4 == i) {
                        f = (1.0f - Math.abs(wkaVarArr[i3].getTranslationX() / getWidth())) + f;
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
        wue resourceProvider = eVar.getResourceProvider();
        eh ehVar = new eh(this, j, i, (byte) 6);
        Pattern pattern = sk.a;
        sk.O(context, eVar, rf6.M0(2131744200, null), rf6.M0(2131744199, null), rf6.M0(2131744198, null), v, 12, rf6.M0(2131745809, null), resourceProvider, ehVar);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tla.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        eka ekaVar = this.z0;
        if (ekaVar != null) {
            canvas.save();
            canvas.translate(ekaVar.getX(), ekaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        ea1 ea1Var = this.I0;
        if (ea1Var != null) {
            int i = ea1Var.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(ea1Var.getX(), ea1Var.getY());
                ea1Var.setDrawOverlay(true);
                ea1Var.draw(canvas);
                ea1Var.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof wka) && this.V1 < this.T1) {
            canvas.save();
            canvas.clipRect(0, -this.V1, getWidth(), getHeight() + this.U1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.I0 && this.G0 == null) {
            canvas.save();
            wka[] wkaVarArr = this.b0;
            float top = wkaVarArr[0].getTop();
            uja ujaVar = this.P;
            if (ujaVar != null && ((i = wkaVarArr[0].y) == 8 || A0(i))) {
                top -= ujaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + pm.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final int e0(int i) {
        wue wueVar = this.u1;
        if (wueVar != null) {
            return wueVar.h(i);
        }
        return ave.v0(null, i, false);
    }

    public final void e1(int i, boolean z) {
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr[0].y == i) {
            return;
        }
        wka wkaVar = wkaVarArr[1];
        wkaVar.y = i;
        wkaVar.setVisibility(0);
        k0();
        E1(true);
        this.a1 = z;
        Z0();
        m(!w0(i));
        M1(true);
    }

    public final void f(View view) {
        wka[] wkaVarArr = this.b0;
        addView(view, Math.max(indexOfChild(wkaVarArr[0]), indexOfChild(wkaVarArr[1])) + 1, g2i.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final void f1(String str) {
        boolean I3 = pm.I3(str);
        e eVar = this.k1;
        if (I3) {
            sk.n0(eVar, str, true, true);
        } else {
            j4h.u(eVar.getParentActivity(), str);
        }
    }

    public final SpannableStringBuilder g() {
        if (this.N1 == null) {
            this.N1 = new SpannableStringBuilder();
            boolean p0 = p0();
            SpannableStringBuilder spannableStringBuilder = this.N1;
            if (p0) {
                spannableStringBuilder.append((CharSequence) rf6.M0(2131746233, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new fn2(2131231152, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) rf6.M0(2131744227, null));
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

    public SparseArray<z77> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        wka wkaVar;
        wka wkaVar2;
        boolean z;
        boolean z2;
        l8b l8bVar;
        l8b l8bVar2;
        float f = 1.0f;
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr != null && (wkaVar = wkaVarArr[0]) != null && (wkaVar2 = wkaVarArr[1]) != null && wkaVar.r != null && wkaVar2.r != null) {
            int i = wkaVar.y;
            int i3 = wkaVar2.y;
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
                float visibilityFactor = 1.0f - wkaVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - wkaVarArr[1].r.getVisibilityFactor();
                rla C1 = C1(wkaVarArr[0].y);
                if (i == 8 || (C1 != null && (l8bVar2 = C1.s) != null && l8bVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                rla C12 = C1(i3);
                if (i3 != 8 && (C12 == null || (l8bVar = C12.s) == null || l8bVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return pm.V1(visibilityFactor, f, Math.abs(wkaVarArr[0].getTranslationX() / wkaVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[1];
        if (wkaVar != null && wkaVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return wkaVarArr[1].y;
            }
            if (Math.abs(wkaVarArr[1].getTranslationX()) < wkaVarArr[1].getMeasuredWidth() / 2.0f) {
                return wkaVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public rb9 getCurrentListView() {
        kka kkaVar;
        wka wkaVar = this.b0[0];
        int i = wkaVar.y;
        if (i == 13) {
            return this.N.getCurrentListView();
        }
        if (i == 14) {
            return this.O.getCurrentListView();
        }
        if (i == 12 && (kkaVar = this.M) != null) {
            return kkaVar.a.E0;
        }
        return wkaVar.h;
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

    public t7 getSearchItem() {
        return this.e0;
    }

    public d79 getSearchOptionsItem() {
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
        uja ujaVar = this.P;
        if (ujaVar != null && currentTabId == 8) {
            int currentAlbumId = ujaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return A1(currentAlbumId).a;
            }
        }
        return currentTabId;
    }

    public r9c getStoriesArea() {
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
            wka[] wkaVarArr = this.b0;
            if (i < wkaVarArr.length) {
                wka wkaVar = wkaVarArr[i];
                if (wkaVar != null) {
                    f = ((1.0f - Math.abs(wkaVar.getTranslationX() / getWidth())) * wkaVar.y) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        arrayList.add(new dwe(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.t6));
        int i = ave.t8;
        arrayList.add(new dwe(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new dwe(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new dwe(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = ave.s8;
        ImageView imageView = this.t0;
        arrayList.add(new dwe(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (cwe) null, i3));
        arrayList.add(new dwe(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (cwe) null, ave.pi));
        eka ekaVar = this.z0;
        arrayList.add(new dwe(ekaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.oi));
        arrayList.add(new dwe(ekaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.ni));
        arrayList.add(new dwe(ekaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.qi));
        ea1 ea1Var = this.I0;
        if (ea1Var != null) {
            arrayList.add(new dwe(ea1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (cwe) null, ave.p7));
            arrayList.add(new dwe(ea1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (cwe) null, ave.o7));
            arrayList.add(new dwe(ea1Var, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (cwe) null, ave.s7));
            arrayList.add(new dwe(ea1Var, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (cwe) null, ave.u7));
        }
        final int i4 = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i4 < wkaVarArr.length) {
                cwe cweVar = new cwe() {
                    @Override
                    public final void b() {
                        wka[] wkaVarArr2 = tla.this.b0;
                        int i5 = i4;
                        yja yjaVar = wkaVarArr2[i5].h;
                        if (yjaVar != null) {
                            int childCount = yjaVar.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                View childAt = wkaVarArr2[i5].h.getChildAt(i6);
                                if (childAt instanceof xla) {
                                    xla xlaVar = (xla) childAt;
                                    for (int i7 = 0; i7 < 6; i7++) {
                                        xlaVar.a[i7].e.invalidate();
                                    }
                                } else if (childAt instanceof f09) {
                                    ((f09) childAt).w(0);
                                } else if (childAt instanceof whf) {
                                    ((whf) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new dwe(wkaVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
                arrayList.add(new dwe(wkaVarArr[i4].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.c6));
                arrayList.add(new dwe(wkaVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
                int i5 = ave.b6;
                arrayList.add(new dwe(wkaVarArr[i4].h, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, i5));
                arrayList.add(new dwe(wkaVarArr[i4].h, 0, new Class[]{whf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, cweVar, ave.h6));
                arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.I7));
                arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.J7));
                arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.K7));
                arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.L7));
                arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.M7));
                arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.N7));
                arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, cweVar, ave.O7));
                int i6 = ave.c7;
                arrayList.add(new dwe(wkaVarArr[i4].h, 8192, new Class[]{qia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i6));
                int i7 = ave.e7;
                arrayList.add(new dwe(wkaVarArr[i4].h, 16384, new Class[]{qia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i7));
                arrayList.add(new dwe(wkaVarArr[i4].h, 8, new Class[]{qia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (cwe) null, ave.ij));
                arrayList.add(new dwe(wkaVarArr[i4].h, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, i5));
                arrayList.add(new dwe(wkaVarArr[i4].h, 8192, new Class[]{mia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i6));
                arrayList.add(new dwe(wkaVarArr[i4].h, 16384, new Class[]{mia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i7));
                arrayList.add(new dwe(wkaVarArr[i4].h, 8192, new Class[]{tia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i6));
                arrayList.add(new dwe(wkaVarArr[i4].h, 16384, new Class[]{tia.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i7));
                arrayList.add(new dwe(wkaVarArr[i4].h, 8192, new Class[]{xla.class}, (Paint) null, (Drawable[]) null, cweVar, i6));
                arrayList.add(new dwe(wkaVarArr[i4].h, 16384, new Class[]{xla.class}, (Paint) null, (Drawable[]) null, cweVar, i7));
                arrayList.add(new dwe(wkaVarArr[i4].h, 0, new Class[]{dx2.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (cwe) null, ave.ui));
                arrayList.add(new dwe(wkaVarArr[i4].h, 8192, new Class[]{dx2.class}, (Paint) null, (Drawable[]) null, cweVar, i6));
                arrayList.add(new dwe(wkaVarArr[i4].h, 16384, new Class[]{dx2.class}, (Paint) null, (Drawable[]) null, cweVar, i7));
                arrayList.add(new dwe(wkaVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (cwe) null, ave.V6));
                arrayList.add(new dwe(wkaVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
                arrayList.add(new dwe(wkaVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.s6));
                i4++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(zka zkaVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = iif.p(gg7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)));
        } else {
            K = gd2.K(false, gg7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)));
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        dd8.r(sb, gg7.w1(eVar.getCurrentAccount()).S2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        zkaVar.p0(2131231770, new lea(this, sb2, eVar, (byte) 2), rf6.M0(2131744206, null), false, true);
    }

    public final boolean h0() {
        SparseArray[] sparseArrayArr;
        z77 z77Var;
        fac facVar;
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
                if (num.intValue() > 0 && (z77Var = (z77) sparseArrayArr[i].get(num.intValue())) != null && (facVar = z77Var.k) != null && facVar.noforwards) {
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
        lka lkaVar = this.S;
        if (lkaVar != null && lkaVar.s != null) {
            e eVar = this.k1;
            if (z && arrayList.size() > eVar.getMessagesController().r4.H2.f()) {
                c50.w(rf6.G(eVar.getMessagesController().r4.H2.f(), "StoriesPinLimit", new Object[0]), j41.b0(eVar), 2131623982, 36);
                return;
            }
            l8b l8bVar = lkaVar.s;
            int i = l8bVar.c;
            ArrayList arrayList2 = l8bVar.g;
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
            if (arrayList3.size() > gg7.w1(i).r4.H2.f()) {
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
                    l8bVar.d(true);
                    zme zmeVar = new zme();
                    zmeVar.id.addAll(arrayList2);
                    zmeVar.peer = gg7.w1(i).n1(l8bVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(zmeVar, new mf1((byte) 13));
                }
                z4 = z2;
            }
            if (z4) {
                c50.w(rf6.G(eVar.getMessagesController().r4.H2.f(), "StoriesPinLimit", new Object[0]), j41.b0(eVar), 2131623982, 36);
            } else if (z) {
                j41.b0(eVar).I(2131624071, pm.X2(rf6.G(arrayList.size(), "StoriesPinned", new Object[0])), rf6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                c50.w(rf6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), j41.b0(eVar), 2131624077, 36);
            }
        }
    }

    public final void i(zka zkaVar) {
        float f;
        final View[] viewArr = {zkaVar.p0(2131232453, new Runnable(this) {
            public final tla b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                tla tlaVar = this.b;
                switch (b) {
                    case 0:
                        tlaVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        tlaVar.W1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, rf6.M0(2131748256, null), false, false), zkaVar.p0(2131232454, new Runnable(this) {
            public final tla b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                tla tlaVar = this.b;
                switch (b) {
                    case 0:
                        tlaVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        tlaVar.W1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, rf6.M0(2131748255, null), false, false)};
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
        wka wkaVar;
        rja rjaVar;
        int i3;
        int i4;
        int closestTab = getClosestTab();
        eka ekaVar = this.z0;
        SparseIntArray sparseIntArray = ekaVar.S;
        int i5 = ekaVar.n;
        int i6 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i7 = sparseIntArray.get(i5 + i, -1);
        uja ujaVar = this.P;
        if (ujaVar != null) {
            if (!A0(closestTab) && closestTab != 8) {
                if (A0(i7) || i7 == 8) {
                    i6 = ujaVar.getCurrentAlbumId();
                }
            } else {
                trf trfVar = ujaVar.b;
                SparseIntArray sparseIntArray2 = trfVar.f0;
                int i8 = trfVar.J;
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
                wka[] wkaVarArr = this.b0;
                wka wkaVar2 = wkaVarArr[0];
                if (wkaVar2 != null && wkaVar2.y == 13 && (rjaVar = this.N) != null) {
                    hs0 hs0Var = rjaVar.n;
                    if (!z) {
                    }
                }
                wka wkaVar3 = wkaVarArr[0];
                sja sjaVar = this.O;
                if (wkaVar3 != null && wkaVar3.y == 14 && sjaVar != null) {
                    hs0 hs0Var2 = sjaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (wkaVar = wkaVarArr[0]) == null || wkaVar.y != 13) && ((sjaVar == null || !sjaVar.h()) && (ujaVar == null || !ujaVar.f))) {
                    M1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    k0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    ekaVar.setEnabled(false);
                    wka wkaVar4 = wkaVarArr[1];
                    wkaVar4.y = i7;
                    wkaVar4.setVisibility(0);
                    this.a1 = z;
                    E1(true);
                    if (z) {
                        wkaVarArr[1].setTranslationX(wkaVarArr[0].getMeasuredWidth());
                    } else {
                        wkaVarArr[1].setTranslationX(-wkaVarArr[0].getMeasuredWidth());
                    }
                    a1(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void j(yja yjaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = yjaVar.getChildCount();
        zm4 zm4Var = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = yjaVar.getChildAt(i3);
            if (childAt instanceof zm4) {
                zm4Var = childAt;
            }
        }
        if (zm4Var != null) {
            yjaVar.removeView(zm4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new ika(this, yjaVar, sparseBooleanArray, zm4Var, i));
    }

    public final boolean j0() {
        ArrayList arrayList;
        sja sjaVar = this.O;
        if (sjaVar != null && sjaVar.h()) {
            return sjaVar.g();
        }
        uja ujaVar = this.P;
        if (ujaVar != null && ujaVar.f) {
            if (!ujaVar.a()) {
                rla reorderingAlbumAdapter = getReorderingAlbumAdapter();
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
    public final void k(hh3 hh3Var) {
        int i;
        e eVar = this.k1;
        if (eVar != null && eVar.getMessagesController().S1().J(hh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            efb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = hh3Var.getDialogId();
            b9b a = b9b.a((rb9) hh3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                i = pm.M(68.0f);
            } else {
                i = 0;
            }
            a.s += i;
            orCreateStoryViewer.H(context, dialogId, a);
        }
    }

    public final void k0() {
        pm.r(this.D0);
        wl1 wl1Var = this.B0;
        if (wl1Var.getTag() == null) {
            return;
        }
        wl1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(wl1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(wl1Var, View.TRANSLATION_Y, (-pm.M(48.0f)) + this.F0));
        this.C0.setInterpolator(t43.g);
        this.C0.addListener(new fka(this, (byte) 0));
        this.C0.start();
    }

    public final void k1(vb9 vb9Var) {
        if (vb9Var instanceof pla) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (vb9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            ela elaVar = this.y;
            if (vb9Var == elaVar) {
                elaVar.r = null;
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
        d79 d79Var = this.j0;
        if (d79Var != null && this.M1 != z) {
            this.M1 = z;
            if (!z && d79Var.getAnimatedDrawable().e0 < 20) {
                d79Var.getAnimatedDrawable().L(0);
            } else {
                a79 animatedDrawable = d79Var.getAnimatedDrawable();
                if (this.M1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            d79Var.getAnimatedDrawable().start();
        }
    }

    public boolean m0() {
        return !(this instanceof ei5);
    }

    public final void m1(int i) {
        eka ekaVar;
        if (!this.C1 && (ekaVar = this.z0) != null) {
            this.R0 = true;
            ekaVar.h(null, i, ekaVar.T.get(i));
        }
    }

    public final void n() {
        int i = this.S1;
        int i3 = this.e2;
        r1((pm.M(6.666f) + i) - m2, this.G0);
        int i4 = i + i3;
        r1(i4, this.z0);
        r1(i4, this.s0);
        r1(pm.M(52.0f) + i + i3, this.B0);
        r1(pm.M(4.0f) + i + i3, this.A0);
        r1(pm.M(48.0f) + i + i3, this.P);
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
        eka ekaVar = this.z0;
        if (ekaVar != null) {
            if (A0(i)) {
                i3 = 8;
            } else {
                i3 = i;
            }
            ekaVar.j(f, i3);
        }
        uja ujaVar = this.P;
        if (ujaVar != null) {
            trf trfVar = ujaVar.b;
            if (A0(i)) {
                trfVar.h(f, z1(i));
            } else if (i == 8) {
                trfVar.h(f, 0);
            }
        }
    }

    public boolean o0() {
        return false;
    }

    public final void o1(ArrayList arrayList, lqb lqbVar) {
        int i = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i < wkaVarArr.length) {
                wka wkaVar = wkaVarArr[i];
                if (wkaVar.y != 7 || wkaVar.h.getAdapter() == null || wkaVarArr[i].h.getAdapter().b() == 0 || this.k1.getMessagesController().S1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.d == 0) {
                    nka nkaVar = this.Q;
                    nkaVar.d = lqbVar;
                    nkaVar.e = arrayList;
                }
                T1(true);
                for (int i3 = 0; i3 < wkaVarArr.length; i3++) {
                    wka wkaVar2 = wkaVarArr[i3];
                    if (wkaVar2.y == 7 && wkaVar2.h.getAdapter() != null) {
                        pm.t2(wkaVarArr[i3].h);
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
            wka[] wkaVarArr = this.b0;
            if (i < wkaVarArr.length) {
                yja yjaVar = wkaVarArr[i].h;
                if (yjaVar != null) {
                    yjaVar.getViewTreeObserver().addOnPreDrawListener(new jka(this, i, (byte) 0));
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
        tla tlaVar;
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i);
        qka qkaVar = this.s1;
        int i7 = 0;
        if (qkaVar.f() != null) {
            i4 = qkaVar.f().getHeight();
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
                if (childAt instanceof wka) {
                    tlaVar = this;
                    i5 = i;
                    tlaVar.measureChildWithMargins(childAt, i5, 0, View.MeasureSpec.makeMeasureSpec(i4, 1073741824), 0);
                    yja yjaVar = ((wka) childAt).h;
                    yjaVar.setPadding(yjaVar.getPaddingLeft(), yjaVar.i3, yjaVar.getPaddingRight(), yjaVar.j3);
                } else {
                    tlaVar = this;
                    i5 = i;
                    i6 = i3;
                    tlaVar.measureChildWithMargins(childAt, i5, 0, i6, 0);
                    i7++;
                    this = tlaVar;
                    i = i5;
                    i3 = i6;
                }
            } else {
                tlaVar = this;
                i5 = i;
            }
            i6 = i3;
            i7++;
            this = tlaVar;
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
                    wj5 wj5Var = this.t1;
                    if (wj5Var != null) {
                        wj5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.m1 && !this.n1) {
                    if (motionEvent.getY() >= pm.M(90.0f) + this.S1) {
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
                    wka[] wkaVarArr = this.b0;
                    if (z3 && (!this.a1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!i1(motionEvent, z)) {
                            this.n1 = true;
                            this.m1 = false;
                            wkaVarArr[0].setTranslationX(0.0f);
                            wka wkaVar = wkaVarArr[1];
                            if (this.a1) {
                                i3 = wkaVarArr[0].getMeasuredWidth();
                            } else {
                                i3 = -wkaVarArr[0].getMeasuredWidth();
                            }
                            wkaVar.setTranslationX(i3);
                            n1(0.0f, wkaVarArr[1].y);
                            a1(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= pm.d1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            i1(motionEvent, z2);
                        }
                    } else if (this.m1) {
                        wkaVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            wkaVarArr[1].setTranslationX(wkaVarArr[0].getMeasuredWidth() + x);
                        } else {
                            wkaVarArr[1].setTranslationX(x - wkaVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / wkaVarArr[0].getMeasuredWidth();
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
                        n1(abs2, wkaVarArr[1].y);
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
            s8d b2 = gg7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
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
        s8d b2;
        long j = this.c1;
        if (j > 0 && (b2 = gg7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot) {
            return true;
        }
        return false;
    }

    public final void p1(int i, int i3, int i4, int i5) {
        wka[] wkaVarArr;
        boolean z;
        boolean z2 = true;
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        sja sjaVar = this.O;
        if (sjaVar != null) {
            if (sjaVar.Q != i3 || sjaVar.R != i4) {
                sjaVar.Q = i3;
                sjaVar.R = i4;
                if (i3 == 0 && i4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                sjaVar.setClipChildren(z);
                sjaVar.h.setClipChildren((i3 == 0 && i4 == 0) ? false : false);
                sjaVar.q();
            }
            K1();
        }
        for (wka wkaVar : this.b0) {
            if (wkaVar != null) {
                wkaVar.setClipChildren(false);
                N1(wkaVar);
                setPageOverscan(wkaVar.h);
                int paddingTop = wkaVar.h.getPaddingTop();
                yja yjaVar = wkaVar.h;
                int paddingLeft = yjaVar.getPaddingLeft();
                yja yjaVar2 = wkaVar.h;
                int V = V(wkaVar.y);
                yjaVar2.k3 = V;
                int paddingRight = wkaVar.h.getPaddingRight();
                yja yjaVar3 = wkaVar.h;
                int U = U(z0());
                yjaVar3.l3 = U;
                yjaVar.setPadding(paddingLeft, V, paddingRight, U);
                int paddingTop2 = paddingTop - wkaVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    pm.K(wkaVar.h, new zia(wkaVar, paddingTop2, (byte) 0));
                }
                wkaVar.r.setPadding(0, i, 0, i5);
                kka kkaVar = this.M;
                if (kkaVar != null && kkaVar.getParent() == wkaVar) {
                    r1(pm.M(56.0f) + i, kkaVar);
                }
                rja rjaVar = this.N;
                if (rjaVar != null && rjaVar.getParent() == wkaVar) {
                    r1(i, rjaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    public boolean q() {
        return !(this instanceof ei5);
    }

    public final boolean q0() {
        e eVar;
        if (this.W0 != null && (eVar = this.k1) != null) {
            return gd2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
        }
        return false;
    }

    public final void q1(int i, boolean z) {
        this.r0.a(i, z);
        poa poaVar = this.f;
        if (poaVar != null) {
            poaVar.Z(i, z);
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
        wka wkaVar;
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr != null && (wkaVar = wkaVarArr[0]) != null) {
            boolean n0 = n0(wkaVar.y);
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
            poa poaVar = this.f;
            if (poaVar != null) {
                if (z) {
                    S1();
                    poaVar.g0();
                } else {
                    poaVar.L();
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
            this.E1.addListener(new gka(this, z, (byte) 0));
            this.E1.start();
            if (z) {
                S1();
            }
        }
    }

    public void setChatInfo(lqb lqbVar) {
        boolean z;
        int i;
        lqb lqbVar2 = this.W0;
        if (lqbVar2 != null && lqbVar2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.W0 = lqbVar;
        if (lqbVar != null) {
            long j = lqbVar.migrated_from_chat_id;
            if (j != 0 && this.V0 == 0) {
                this.V0 = -j;
                int i3 = 0;
                while (true) {
                    kla[] klaVarArr = this.i1;
                    if (i3 >= klaVarArr.length) {
                        break;
                    }
                    if (klaVarArr[i3].b[1].size() == 0) {
                        kla klaVar = klaVarArr[i3];
                        klaVar.j[1] = this.W0.migrated_from_max_id;
                        klaVar.i[1] = false;
                    }
                    i3++;
                }
            }
        }
        lqb lqbVar3 = this.W0;
        if (lqbVar3 != null && z != lqbVar3.stories_pinned_available) {
            eka ekaVar = this.z0;
            if (ekaVar != null) {
                if (o0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                ekaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(wj5 wj5Var) {
        this.t1 = wj5Var;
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
                eka ekaVar = this.z0;
                int currentTabId = ekaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && q0() && currentTabId != ekaVar.getFirstTabId()) {
                    int firstTabId = ekaVar.getFirstTabId();
                    ekaVar.setInitialTabId(firstTabId);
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
            wka[] wkaVarArr = this.b0;
            if (i7 >= wkaVarArr.length) {
                break;
            }
            wkaVarArr[i7].setTranslationY(this.B1);
            i7++;
        }
        ml3 ml3Var = this.G0;
        if (ml3Var != null) {
            if (ml3Var != null) {
                ml3Var.setTranslationY(this.B1);
            }
        } else {
            ea1 ea1Var = this.I0;
            if (ea1Var != null) {
                ea1Var.setTranslationY(pm.M(48.0f) + i3);
            }
        }
        this.F0 = i3;
        wl1 wl1Var = this.B0;
        if (wl1Var.getTag() == null) {
            i6 = -pm.M(48.0f);
        }
        wl1Var.setTranslationY(i6 + this.F0);
    }

    public void setPagesGlassEngine(j35 j35Var) {
        wka[] wkaVarArr;
        this.W1 = j35Var;
        sja sjaVar = this.O;
        if (sjaVar != null) {
            sjaVar.setGlassEngine(j35Var);
        }
        for (wka wkaVar : this.b0) {
            if (wkaVar != null) {
                wkaVar.h.setCaptureSectionsDecoratorAllowed(true);
                j35Var.b(wkaVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            wka[] wkaVarArr = this.b0;
            if (wkaVarArr != null) {
                for (wka wkaVar : wkaVarArr) {
                    if (wkaVar != null) {
                        yja yjaVar = wkaVar.h;
                        int paddingLeft = yjaVar.getPaddingLeft();
                        yja yjaVar2 = wkaVar.h;
                        int i3 = yjaVar2.i3;
                        int paddingRight = yjaVar2.getPaddingRight();
                        yja yjaVar3 = wkaVar.h;
                        int U = U(z0());
                        yjaVar3.l3 = U;
                        yjaVar.setPadding(paddingLeft, i3, paddingRight, U);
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
                wka[] wkaVarArr = this.b0;
                if (i < wkaVarArr.length) {
                    I1(wkaVarArr[i], true);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUserInfo(t8d t8dVar) {
        boolean z;
        t8d t8dVar2 = this.X0;
        if (t8dVar2 != null && t8dVar2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.X0 = t8dVar;
        T1(true);
        if (t8dVar != null && z != t8dVar.stories_pinned_available) {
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
            wka[] wkaVarArr = this.b0;
            if (i4 >= wkaVarArr.length) {
                break;
            }
            l32 l32Var = wkaVarArr[i4].r;
            int measuredHeight = getMeasuredHeight();
            wka wkaVar = wkaVarArr[i4];
            l32 l32Var2 = wkaVar.r;
            int i5 = wkaVar.y;
            if (i5 != 8 && !A0(i5)) {
                z = false;
            } else {
                z = true;
            }
            int M2 = pm.M(48.0f) + this.S1;
            if (z) {
                i3 = pm.M(42.0f);
            } else {
                i3 = 0;
            }
            int M3 = pm.M(12.0f) + M2 + i3;
            if (l32Var2.a.getMeasuredHeight() > 0) {
                M = l32Var2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = pm.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, pm.M(30.0f) + (((M3 << 1) + M) - (l32Var2.getPaddingTop() - l32Var2.getPaddingBottom()))))) / 2.0f;
            l32Var.setTranslationY(f2);
            wkaVarArr[i4].n.setTranslationY(-f2);
            i4++;
        }
        rja rjaVar = this.N;
        if (rjaVar != null) {
            rjaVar.setVisibleHeight(i);
        }
        sja sjaVar = this.O;
        if (sjaVar != null) {
            sjaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        wka wkaVar;
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr != null && (wkaVar = wkaVarArr[0]) != null && (!this.d1 || !n0(wkaVar.y))) {
            boolean n0 = n0(wkaVarArr[0].y);
            int i = this.f1[n0 ? 1 : 0];
            if (i != T(n0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr == null) {
            return false;
        }
        for (wka wkaVar : wkaVarArr) {
            if (wkaVar != null && wkaVar.e()) {
                return true;
            }
        }
        return false;
    }

    public final boolean u0() {
        wka[] wkaVarArr = this.b0;
        wka wkaVar = wkaVarArr[0];
        if (wkaVar == null || wkaVar.h.getFastScroll() == null || !wkaVarArr[0].h.getFastScroll().n) {
            return false;
        }
        return true;
    }

    public final void u1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tla.u1(int, boolean):void");
    }

    @Override
    public final void updateColors() {
        wka[] wkaVarArr;
        try {
            this.v1.a(e0(ave.X5));
            ze0 ze0Var = this.u0;
            if (ze0Var != null) {
                ze0Var.a(e0(ave.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(e0(ave.s8));
            }
            G1();
            invalidate();
            for (wka wkaVar : this.b0) {
                if (wkaVar != null && wkaVar.P) {
                    wkaVar.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final boolean v0() {
        sja sjaVar = this.O;
        if (sjaVar == null || !sjaVar.h()) {
            uja ujaVar = this.P;
            if (ujaVar != null && ujaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void v1(int i) {
        int z1 = z1(getClosestTab());
        uja ujaVar = this.P;
        if (z1 != i) {
            if (ujaVar != null) {
                ujaVar.b.f(i, ujaVar.d.i(i));
                return;
            }
            return;
        }
        ujaVar.setReorderingAlbums(true);
        sla A1 = A1(i);
        lka lkaVar = A1.c;
        wka R = R(A1.a);
        if (R == null) {
            return;
        }
        yja yjaVar = R.h;
        for (int i3 = 0; i3 < yjaVar.getChildCount(); i3++) {
            View childAt = yjaVar.getChildAt(i3);
            if (childAt instanceof wla) {
                ((wla) childAt).l(true, true);
            }
        }
        if (lkaVar != null) {
            if (!lkaVar.y) {
                lkaVar.y = true;
            }
            this.y1 = lkaVar.P();
        }
        M1(true);
    }

    public final void w() {
        bb5 bb5Var;
        View[] viewPages;
        rja rjaVar = this.N;
        if (rjaVar != null && (viewPages = rjaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof qs0) {
                    ((qs0) view).h.c();
                }
            }
        }
        wka[] wkaVarArr = this.b0;
        if (wkaVarArr != null) {
            for (wka wkaVar : wkaVarArr) {
                if (wkaVar != null && (bb5Var = wkaVar.O) != null) {
                    bb5Var.c();
                }
            }
        }
    }

    public final boolean w0(int i) {
        if (i == 7) {
            return this.s1.h0();
        }
        if (!x0() && i != 0 && !n0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void w1() {
        int i = 0;
        while (true) {
            wka[] wkaVarArr = this.b0;
            if (i < wkaVarArr.length) {
                int childCount = wkaVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = wkaVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof dx2) {
                        ImageReceiver photoImage = ((dx2) childAt).getPhotoImage();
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
        wka[] wkaVarArr;
        rb9 rb9Var;
        rja rjaVar;
        kka kkaVar;
        sja sjaVar;
        View[] viewPages;
        for (wka wkaVar : this.b0) {
            if (wkaVar != null && wkaVar.getVisibility() == 0) {
                if (wkaVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (xrf.c(wkaVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        wkaVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (wkaVar.y == 14 && (sjaVar = this.O) != null && sjaVar.getParent() == wkaVar) {
                    for (View view : sjaVar.h.getViewPages()) {
                        if ((view instanceof cz8) && view.getVisibility() == 0) {
                            za zaVar = ((cz8) view).f;
                            pm0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    if (wkaVar.y == 12 && (kkaVar = this.M) != null && kkaVar.getParent() == wkaVar) {
                        rb9Var = kkaVar.a.E0;
                    } else if (wkaVar.y == 13 && (rjaVar = this.N) != null && rjaVar.getParent() == wkaVar) {
                        rb9Var = rjaVar.getCurrentListView();
                    } else {
                        rb9Var = wkaVar.h;
                    }
                    if (rb9Var != null && rb9Var.getVisibility() == 0) {
                        pm0.a(rb9Var, canvas, rectF, rb9Var, viewGroup);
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
        sla A1 = A1(z1(getClosestTab()));
        lka lkaVar = A1.c;
        if (lkaVar != null && lkaVar.s != null) {
            ArrayList P = lkaVar.P();
            ArrayList arrayList = this.y1;
            if (arrayList != null && !arrayList.equals(P)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (this.y1 == null || z2) {
                    lkaVar.s.C(P, true);
                }
            } else if (z2) {
                lkaVar.s.C(this.y1, false);
                lkaVar.f();
            }
        }
        this.y1 = null;
        uja ujaVar = this.P;
        if (z) {
            ujaVar.setReorderingAlbums(false);
        } else {
            ujaVar.d(false, false);
        }
        wka R = R(A1.a);
        if (R != null) {
            yja yjaVar = R.h;
            for (int i = 0; i < yjaVar.getChildCount(); i++) {
                View childAt = yjaVar.getChildAt(i);
                if (childAt instanceof wla) {
                    ((wla) childAt).l(false, true);
                }
            }
        }
        if (lkaVar != null && lkaVar.y) {
            lkaVar.y = false;
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tla.y():void");
    }

    public boolean y0() {
        return false;
    }

    public final void y1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float measuredWidth;
        wka wkaVar;
        wka wkaVar2;
        int measuredWidth2;
        wka wkaVar3;
        wka wkaVar4;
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
                wka[] wkaVarArr = this.b0;
                float x = wkaVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                if (Math.abs(x) < wkaVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.b1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f2a(this, (byte) 11));
                boolean z3 = this.b1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wkaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(wkaVarArr[1], property, wkaVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(wkaVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(wkaVarArr[1], property, -wkaVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = wkaVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wkaVarArr[0], property, -wkaVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(wkaVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(wkaVarArr[0], property, wkaVar.getMeasuredWidth()), ObjectAnimator.ofFloat(wkaVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (pm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.Y0.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.Y0.addListener(new fka(this, (byte) 1));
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
        eka ekaVar = this.z0;
        if (!ekaVar.e(ekaVar.getCurrentTabId())) {
            int firstTabId = ekaVar.getFirstTabId();
            ekaVar.setInitialTabId(firstTabId);
            this.b0[0].y = firstTabId;
            E1(false);
            int[] iArr = this.j1.a;
            if (iArr[0] >= 0 && iArr[1] >= 0) {
                currentTabId = -1;
            } else {
                currentTabId = ekaVar.getCurrentTabId();
            }
            this.Q0 = currentTabId;
        }
    }

    public boolean z0() {
        return false;
    }

    public final int z1(int i) {
        sla B1 = B1(i);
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
    public final void o(hh3 hh3Var) {
    }

    @Override
    public final void u(hh3 hh3Var) {
    }

    @Override
    public final void v(hh3 hh3Var) {
    }
}
