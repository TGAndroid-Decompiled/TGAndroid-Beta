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
public abstract class s1b extends FrameLayout implements hrd, a38, rl3, io9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final fm3 j2 = new fm3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = an.M(7.0f);
    public static final int m2 = an.M(7.0f) + an.M(14.0f);
    public final nza A0;
    public final q4b A1;
    public final zn1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final yxa D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final cq3 G0;
    public long G1;
    public final j0b H;
    public final FrameLayout H0;
    public boolean H1;
    public final h0b I;
    public final mza I0;
    public int I1;
    public final f0b J;
    public final int J0;
    public final xza J1;
    public final d1b K;
    public final Paint K0;
    public fpb K1;
    public final e1b L;
    public boolean L0;
    public float L1;
    public final a0b M;
    public boolean M0;
    public boolean M1;
    public final tya N;
    public jm9 N0;
    public SpannableStringBuilder N1;
    public final uya O;
    public final int[] O0;
    public int O1;
    public final xya P;
    public int P0;
    public go0 P1;
    public final g0b Q;
    public int Q0;
    public jo0 Q1;
    public final e76 R;
    public boolean R0;
    public boolean R1;
    public final c0b S;
    public final SparseArray[] S0;
    public int S1;
    public final e0b T;
    public int T0;
    public int T1;
    public final p0b U;
    public boolean U0;
    public int U1;
    public final p0b V;
    public long V0;
    public int V1;
    public final p0b W;
    public TLRPC.ChatFull W0;
    public ea5 W1;
    public TLRPC.UserFull X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final m0b a0;
    public boolean a1;
    public int a2;
    public final it4 b;
    public final o0b[] b0;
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
    public final n4b f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final eza g1;
    public int g2;
    public final u4b h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final h1b[] i1;
    public final tj9 j0;
    public final k1b j1;
    public final t7 k0;
    public final e k1;
    public final t7 l0;
    public int l1;
    public final t7 m0;
    public boolean m1;
    public final m1b n;
    public final t7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final g1b r;
    public final NumberTextView r0;
    public boolean r1;
    public final f1b s;
    public final LinearLayout s0;
    public final i0b s1;
    public final ImageView t0;
    public ns5 t1;
    public final yf0 u0;
    public final krd u1;
    public final ArrayList v0;
    public final bb5 v1;
    public final f1b w;
    public final ArrayList w0;
    public final t5f w1;
    public final f1b x;
    public final ArrayList x0;
    public boolean x1;
    public final b1b y;
    public final ArrayList y0;
    public ArrayList y1;
    public final pza z0;
    public p89 z1;

    public s1b(android.content.Context r43, long r44, defpackage.k1b r46, int r47, java.util.ArrayList r48, org.telegram.tgnet.TLRPC.ChatFull r49, org.telegram.tgnet.TLRPC.UserFull r50, int r51, int r52, org.telegram.ui.ActionBar.e r53, defpackage.i0b r54, int r55, defpackage.krd r56, defpackage.go0 r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1b.<init>(android.content.Context, long, k1b, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, i0b, int, krd, go0):void");
    }

    public static wj G(int i, long j, krd krdVar, Context context) {
        wj wjVar = new wj(context, krdVar);
        ImageView imageView = (ImageView) wjVar.d;
        TextView textView = (TextView) wjVar.c;
        if (i == 0) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747765, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747767, null));
            return wjVar;
        } else if (i == 1) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747726, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747727, null));
            return wjVar;
        } else if (i == 2) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747721, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747722, null));
            return wjVar;
        } else if (i == 3) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747723, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747724, null));
            return wjVar;
        } else if (i == 4) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747728, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747729, null));
            return wjVar;
        } else if (i == 5) {
            if (dm3.B(j)) {
                textView.setText(qo6.M0(2131747725, null));
                return wjVar;
            }
            textView.setText(qo6.M0(2131747777, null));
            return wjVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(qo6.M0(2131747775, null));
            return wjVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return wjVar;
        }
    }

    public static void K1(yya yyaVar, int i) {
        int i3;
        int i4;
        if (r0(yyaVar) && i > 0) {
            zya zyaVar = yyaVar.s;
            p42 p42Var = yyaVar.N;
            int i5 = zyaVar.J;
            p42Var.b(i, e0(i5), i5, e0(i5));
            i3 = p42Var.d;
            i4 = p42Var.e;
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (yyaVar.h.getPaddingLeft() == i3 && yyaVar.h.getPaddingRight() == i4) {
            return;
        }
        bza bzaVar = yyaVar.h;
        bzaVar.setPadding(i3, bzaVar.getPaddingTop(), i4, yyaVar.h.getPaddingBottom());
    }

    public static int R(View view) {
        if (view instanceof v1b) {
            return ((v1b) view).getMessageId();
        }
        if (view instanceof rxa) {
            return ((rxa) view).getMessage().i1();
        }
        if (view instanceof nxa) {
            return ((nxa) view).getMessage().i1();
        }
        return 0;
    }

    public static e7c Z(int i, boolean z) {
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
                                    return e7c.profileTabGifts;
                                }
                                return e7c.profileTabPosts;
                            }
                            return e7c.profileTabGifs;
                        }
                        return e7c.profileTabMusic;
                    }
                    return e7c.profileTabLinks;
                }
                return e7c.profileTabVoice;
            }
            return e7c.profileTabFiles;
        }
        return e7c.profileTabMedia;
    }

    public static int a0(e7c e7cVar) {
        if (e7cVar == e7c.profileTabPosts) {
            return 8;
        }
        if (e7cVar == e7c.profileTabMedia) {
            return 0;
        }
        if (e7cVar == e7c.profileTabGifts) {
            return 14;
        }
        if (e7cVar == e7c.profileTabMusic) {
            return 4;
        }
        if (e7cVar == e7c.profileTabVoice) {
            return 2;
        }
        if (e7cVar == e7c.profileTabLinks) {
            return 3;
        }
        if (e7cVar == e7c.profileTabFiles) {
            return 1;
        }
        if (e7cVar == e7c.profileTabGifs) {
            return 5;
        }
        return -1;
    }

    public static npb b(s1b s1bVar) {
        return s1bVar.getStoriesController();
    }

    public static int e0(int i) {
        float f;
        if (i >= 9) {
            f = 1.0f;
        } else {
            f = 2.0f;
        }
        return an.M(f);
    }

    public long getPlaylistTopicId() {
        if (yg2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private p1b getReorderingAlbumAdapter() {
        return z1(y1(getClosestTab())).c;
    }

    public npb getStoriesController() {
        return kq7.w1(this.k1.getCurrentAccount()).S1();
    }

    public static int k1(oo9 oo9Var) {
        int i = 0;
        if (oo9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = oo9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof v1b) {
            oo9Var.getLayoutManager().getClass();
            i = ((bp9) childAt.getLayoutParams()).b.bottom;
        }
        return measuredHeight + i;
    }

    public static boolean m0(int i) {
        if (i != 8 && i != 9 && !z0(i)) {
            return false;
        }
        return true;
    }

    public static void q1(int i, View view) {
        if (view != null && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.topMargin != i) {
                marginLayoutParams.topMargin = i;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static boolean r0(o0b o0bVar) {
        bza bzaVar;
        if (o0bVar != null && (bzaVar = o0bVar.h) != null && (bzaVar.getAdapter() instanceof m1b)) {
            return true;
        }
        return false;
    }

    public static void s1(o0b o0bVar, h1b[] h1bVarArr, boolean z) {
        tja tjaVar;
        if (z) {
            if (pxa.r1 > 0 && o0bVar.H == null && !o0bVar.J && o0bVar.h.getFastScroll() != null && o0bVar.h.getFastScroll().e0 && o0bVar.h.getFastScroll().getVisibility() == 0 && h1bVarArr[0].c() >= 50) {
                int i = pxa.r1;
                int i3 = i - 1;
                if (i != i3) {
                    pxa.r1 = i3;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", pxa.r1).apply();
                }
                o0bVar.J = true;
                Context context = o0bVar.getContext();
                k79 k79Var = new k79(context, (byte) 7);
                TextView textView = new TextView(context);
                kl4.u(14.0f, 2131744964, 1, textView, null);
                textView.setMaxLines(3);
                int i4 = ord.ag;
                qsd.X(textView, i4, null);
                int M = an.M(6.0f);
                int i5 = ord.bg;
                ShapeDrawable Z = ord.Z(M, ord.v0(null, i5, false));
                msd M2 = qsd.M(i5);
                k79Var.setBackground(Z);
                qsd.j(k79Var, Z, M2, null, null);
                k79Var.addView(textView, tzg.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(gr2.p(ord.v0(null, i4, false), 76));
                paint2.setColor(ord.v0(null, i4, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, an.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, an.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                k79Var.addView((View) view, tzg.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                o0bVar.H = k79Var;
                o0bVar.addView(k79Var, tzg.c(-2.0f, -2));
                o0bVar.H.setAlpha(0.0f);
                o0bVar.H.setScaleX(0.8f);
                o0bVar.H.setScaleY(0.8f);
                o0bVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                o0bVar.invalidate();
                tja tjaVar2 = new tja(o0bVar, k79Var, (byte) 13);
                o0bVar.I = tjaVar2;
                an.i3(tjaVar2, 4000L);
            }
        } else if (o0bVar.H != null && (tjaVar = o0bVar.I) != null) {
            an.r(tjaVar);
            o0bVar.I.run();
            o0bVar.I = null;
            o0bVar.H = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        n4b n4bVar = this.f;
        if (n4bVar != null) {
            n4bVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(n0b n0bVar) {
        if (this.R1 && n0bVar != null) {
            n0bVar.m3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n0bVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i3 = -this.T1;
                if (i != i3 || marginLayoutParams.bottomMargin != (-this.U1)) {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.bottomMargin = -this.U1;
                    n0bVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        q4b q4bVar = this.A1;
        if (q4bVar != null) {
            q4bVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new iya(this, z, (byte) 1)).start();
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

    public static boolean z0(int i) {
        if ((i & (-65536)) == 65536) {
            return true;
        }
        return false;
    }

    public final void A(defpackage.o0b r34, defpackage.oo9 r35, defpackage.xh6 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1b.A(o0b, oo9, xh6):void");
    }

    public final boolean A0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !z0(getClosestTab())) || !this.r1)) {
            uya uyaVar = this.O;
            if (uyaVar == null || !uyaVar.h()) {
                xya xyaVar = this.P;
                if ((xyaVar == null || !xyaVar.f) && !s0() && !this.Z0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final r1b A1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (r1b) this.b2.get(num);
    }

    public final void B(boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (this.f != null) {
            int closestTab = getClosestTab();
            boolean z5 = false;
            if (this.f2 && !u0()) {
                z3 = true;
            } else {
                z3 = false;
            }
            t7 t7Var = this.e0;
            if (t7Var != null) {
                if (z3 && q() && (v0(closestTab) || (closestTab == 11 && k0()))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ((u4b) t7Var).Y(z4, z);
            }
            u4b u4bVar = this.h;
            if (u4bVar != null) {
                if (z3 && q() && !n0() && h0(closestTab)) {
                    z5 = true;
                }
                u4bVar.Y(z5, z2);
            }
        }
    }

    public final void B0(int i, int i3, int i4, boolean z) {
        w();
        h1b[] h1bVarArr = this.i1;
        h1bVarArr[i].a.clear();
        h1bVarArr[i].b[0].clear();
        h1bVarArr[i].b[1].clear();
        h1b h1bVar = h1bVarArr[i];
        h1bVar.j[0] = i3;
        h1bVar.i[0] = false;
        h1bVar.l = false;
        h1bVar.m = i4;
        h1bVar.n = (h1bVar.c() - i4) - 1;
        h1b h1bVar2 = h1bVarArr[i];
        if (h1bVar2.n < 0) {
            h1bVar2.n = 0;
        }
        h1bVar2.k = i3;
        h1bVar2.o = true;
        h1bVar2.g = false;
        h1bVar2.p++;
        o0b Q = Q(i);
        if (Q != null && Q.h.getAdapter() != null) {
            Q.h.getAdapter().f();
        }
        if (z) {
            w();
            int i5 = 0;
            while (true) {
                o0b[] o0bVarArr = this.b0;
                if (i5 < o0bVarArr.length) {
                    o0b o0bVar = o0bVarArr[i5];
                    if (o0bVar.y == i) {
                        o0bVar.s.g1(Math.min(h1bVarArr[i].c() - 1, h1bVarArr[i].m), 0);
                    }
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final p1b B1(int i) {
        r1b A1;
        if (i == 8) {
            return this.S;
        }
        if (i == 9) {
            return this.T;
        }
        if (z0(i) && (A1 = A1(i)) != null) {
            return A1.c;
        }
        return null;
    }

    public final void C() {
        char c;
        char c2;
        float abs;
        View childAt;
        int U;
        float f;
        float measuredWidth;
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[0];
        if (o0bVar != null && o0bVarArr[1] != null) {
            float f2 = 0.0f;
            xya xyaVar = this.P;
            if (xyaVar != null) {
                if (m0(o0bVar.y) && o0bVarArr[0].y != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (o0bVarArr[1].getVisibility() == 0) {
                    if (m0(o0bVarArr[1].y) && o0bVarArr[1].y != 9) {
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
                        measuredWidth = o0bVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    xyaVar.setTranslationX(measuredWidth);
                } else {
                    xyaVar.setTranslationX(o0bVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(xyaVar.getTranslationX()) / xyaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < o0bVarArr.length; i++) {
                    if (o0bVarArr[i].getVisibility() == 0) {
                        bza bzaVar = o0bVarArr[i].h;
                        if (bzaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = bzaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            U = -1;
                        } else {
                            U = RecyclerView.U(childAt);
                        }
                        if (o0bVarArr[i].e()) {
                            f = Math.max(-an.M(48.0f), o0bVarArr[i].d() - bzaVar.getPaddingTop());
                        } else if (U == 0) {
                            f = childAt.getY() - bzaVar.getPaddingTop();
                        } else if (bzaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -an.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (o0bVarArr[i].getTranslationX() / o0bVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / an.O(48.0f)));
                float V1 = an.V1(0.9f, 1.0f, l);
                xyaVar.setAlpha(l);
                xyaVar.setScaleX(V1);
                xyaVar.setScaleY(V1);
                xyaVar.setTranslationY(this.B1 + f3);
                f2 = abs;
            }
            cq3 cq3Var = this.G0;
            if (cq3Var != null) {
                cq3Var.setTranslationY(this.B1);
            }
            if (this.L1 != f2) {
                this.L1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(String str) {
        getStoriesController().q(this.c1, str, new qya(this, (byte) 0));
    }

    public final int C1(to9 to9Var) {
        if (to9Var == this.S) {
            return 8;
        }
        if (to9Var == this.T) {
            return 9;
        }
        for (r1b r1bVar : this.b2.values()) {
            if (r1bVar.c == to9Var) {
                return r1bVar.a;
            }
        }
        return -1;
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1b.D():boolean");
    }

    public final void D0(TL_stories.StoryItem storyItem, gpb gpbVar) {
        getStoriesController().b(gpbVar.a, this.c1, storyItem);
        an.i3(new tja(this, gpbVar, (byte) 15), 100L);
    }

    public final void D1(boolean z) {
        o0b[] o0bVarArr;
        o0b[] o0bVarArr2;
        t7 t7Var;
        hp9 hp9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        hp9 hp9Var2;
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
        hp9 hp9Var3;
        int i9;
        int i10;
        boolean z8;
        int i11;
        boolean z9;
        int i12;
        boolean z10;
        boolean z11;
        int i13;
        hp9 hp9Var4;
        w();
        uya uyaVar = this.O;
        if (uyaVar != null) {
            uyaVar.j();
        }
        int i14 = 0;
        while (true) {
            o0bVarArr = this.b0;
            if (i14 >= o0bVarArr.length) {
                break;
            }
            o0bVarArr[i14].h.I0();
            i14++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o0bVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = an.M(O0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        to9 adapter = o0bVarArr[z ? 1 : 0].h.getAdapter();
        to9 to9Var = this.S;
        e76 e76Var = this.R;
        if (adapter == to9Var) {
            e76Var.h(null);
        }
        boolean z12 = this.M0;
        n4b n4bVar = this.f;
        i0b i0bVar = this.s1;
        a aVar = this.e;
        String str = "";
        b1b b1bVar = this.y;
        t7 t7Var2 = this.e0;
        int i15 = 100;
        if (z12 && this.L0) {
            o0b o0bVar = o0bVarArr[z ? 1 : 0];
            if (o0bVar.f == null) {
                o0bVar.f = new hp9();
            }
            o0b o0bVar2 = o0bVarArr[z ? 1 : 0];
            hp9 hp9Var5 = o0bVar2.f;
            e1b e1bVar = this.L;
            m0b m0bVar = this.a0;
            p0b p0bVar = this.V;
            p0b p0bVar2 = this.W;
            p0b p0bVar3 = this.U;
            if (z) {
                int i16 = o0bVar2.y;
                if (i16 != 0) {
                    hp9Var4 = hp9Var5;
                    if (i16 != 2 && i16 != 5 && i16 != 6 && (i16 != 7 || i0bVar.f0())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i17 = o0bVarArr[z ? 1 : 0].y;
                        if (i17 == 1) {
                            if (p0bVar3 != null) {
                                p0bVar3.G(str2, false);
                                if (adapter != p0bVar3) {
                                    j1(adapter);
                                    o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar3);
                                }
                            }
                        } else if (i17 == 3) {
                            if (p0bVar2 != null) {
                                p0bVar2.G(str2, false);
                                if (adapter != p0bVar2) {
                                    j1(adapter);
                                    o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar2);
                                }
                            }
                        } else if (i17 == 4) {
                            if (p0bVar != null) {
                                p0bVar.G(str2, false);
                                if (adapter != p0bVar) {
                                    j1(adapter);
                                    o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar);
                                }
                            }
                        } else if (i17 == 7) {
                            if (m0bVar != null) {
                                m0bVar.F(str2, false);
                                if (adapter != m0bVar) {
                                    j1(adapter);
                                    o0bVarArr[z ? 1 : 0].h.setAdapter(m0bVar);
                                }
                            }
                        } else if (i17 == 11) {
                            if (e1bVar != null) {
                                e1bVar.E(this.N0, str2);
                                if (adapter != e1bVar) {
                                    j1(adapter);
                                    o0bVarArr[z ? 1 : 0].h.setAdapter(e1bVar);
                                }
                            }
                        } else if (i17 == 15 && b1bVar != null && adapter != b1bVar) {
                            j1(adapter);
                            bza bzaVar = o0bVarArr[z ? 1 : 0].h;
                            b1bVar.r = bzaVar;
                            bzaVar.setAdapter(b1bVar);
                        }
                    }
                }
                this.M0 = false;
                nza nzaVar = this.A0;
                if (nzaVar != null) {
                    nzaVar.g(false);
                }
                this.L0 = false;
                D1(true);
                return;
            }
            hp9Var4 = hp9Var5;
            if (o0bVar2.h != null) {
                int i18 = o0bVar2.y;
                if (i18 == 1) {
                    if (adapter != p0bVar3) {
                        j1(adapter);
                        o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar3);
                    }
                    p0bVar3.f();
                } else if (i18 == 3) {
                    if (adapter != p0bVar2) {
                        j1(adapter);
                        o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar2);
                    }
                    p0bVar2.f();
                } else if (i18 == 4) {
                    if (adapter != p0bVar) {
                        j1(adapter);
                        o0bVarArr[z ? 1 : 0].h.setAdapter(p0bVar);
                    }
                    p0bVar.f();
                } else if (i18 == 7) {
                    if (adapter != m0bVar) {
                        j1(adapter);
                        o0bVarArr[z ? 1 : 0].h.setAdapter(m0bVar);
                    }
                    m0bVar.f();
                } else if (i18 == 11) {
                    if (adapter != e1bVar) {
                        j1(adapter);
                        o0bVarArr[z ? 1 : 0].h.setAdapter(e1bVar);
                    }
                    e1bVar.f();
                }
            }
            o0bVarArr2 = o0bVarArr;
            t7Var = t7Var2;
            hp9Var3 = hp9Var4;
            i4 = 4;
            z4 = false;
            z7 = false;
            i6 = 8;
        } else {
            o0b o0bVar3 = o0bVarArr[z ? 1 : 0];
            if (o0bVar3.e == null) {
                o0bVar3.e = new hp9();
            }
            o0b o0bVar4 = o0bVarArr[z ? 1 : 0];
            hp9 hp9Var6 = o0bVar4.e;
            o0bVar4.h.setPinnedHeaderShadowDrawable(null);
            int i19 = o0bVarArr[z ? 1 : 0].y;
            if (i19 == 8 || z0(i19)) {
                layoutParams.topMargin = an.M(O0());
            }
            bza bzaVar2 = o0bVarArr[z ? 1 : 0].h;
            int paddingLeft = bzaVar2.getPaddingLeft();
            o0b o0bVar5 = o0bVarArr[z ? 1 : 0];
            o0bVarArr2 = o0bVarArr;
            bza bzaVar3 = o0bVar5.h;
            int U = U(o0bVar5.y);
            bzaVar3.k3 = U;
            int paddingRight = o0bVarArr2[z ? 1 : 0].h.getPaddingRight();
            bza bzaVar4 = o0bVarArr2[z ? 1 : 0].h;
            int T = T(y0());
            bzaVar4.l3 = T;
            bzaVar2.setPadding(paddingLeft, U, paddingRight, T);
            int i20 = o0bVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            to9 to9Var2 = this.s;
            h0b h0bVar = this.I;
            d1b d1bVar = this.K;
            View view = this.N;
            a0b a0bVar = this.M;
            t7Var = t7Var2;
            h1b[] h1bVarArr = this.i1;
            if (i20 == 0) {
                to9 to9Var3 = this.n;
                if (adapter != to9Var3) {
                    j1(adapter);
                    o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var3);
                }
                int i21 = -an.M(1.0f);
                layoutParams.rightMargin = i21;
                layoutParams.leftMargin = i21;
                h1b h1bVar = h1bVarArr[0];
                if (h1bVar.h && !h1bVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i15 = iArr[0];
                o0bVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                hp9Var = h1bVarArr[0].t;
                z4 = z10;
                z2 = false;
            } else {
                if (i20 == 1) {
                    h1b h1bVar2 = h1bVarArr[1];
                    if (h1bVar2.h && !h1bVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != to9Var2) {
                        j1(adapter);
                        o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var2);
                    }
                } else if (i20 == 2) {
                    h1b h1bVar3 = h1bVarArr[2];
                    if (h1bVar3.h && !h1bVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    to9 to9Var4 = this.w;
                    if (adapter != to9Var4) {
                        j1(adapter);
                        o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var4);
                    }
                } else {
                    if (i20 == 3) {
                        to9 to9Var5 = this.r;
                        if (adapter != to9Var5) {
                            j1(adapter);
                            o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var5);
                        }
                    } else if (i20 == 4) {
                        h1b h1bVar4 = h1bVarArr[4];
                        if (h1bVar4.h && !h1bVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        to9 to9Var6 = this.x;
                        if (adapter != to9Var6) {
                            j1(adapter);
                            o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var6);
                        }
                    } else {
                        if (i20 == 5) {
                            to9 to9Var7 = this.H;
                            if (adapter != to9Var7) {
                                j1(adapter);
                                o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var7);
                            }
                        } else if (i20 == 15) {
                            if (adapter != b1bVar) {
                                j1(adapter);
                                bza bzaVar5 = o0bVarArr2[z ? 1 : 0].h;
                                b1bVar.r = bzaVar5;
                                bzaVar5.setAdapter(b1bVar);
                            }
                        } else if (i20 == 6) {
                            if (adapter != h0bVar) {
                                j1(adapter);
                                o0bVarArr2[z ? 1 : 0].h.setAdapter(h0bVar);
                            }
                        } else if (i20 == 7) {
                            to9 to9Var8 = this.Q;
                            if (adapter != to9Var8) {
                                j1(adapter);
                                o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var8);
                            }
                        } else if (m0(i20)) {
                            to9 B1 = B1(o0bVarArr2[z ? 1 : 0].y);
                            if (adapter != B1) {
                                j1(adapter);
                                o0bVarArr2[z ? 1 : 0].h.setAdapter(B1);
                                o0bVarArr2[z ? 1 : 0].h.getClass();
                            }
                            o0b o0bVar6 = o0bVarArr2[z ? 1 : 0];
                            if (o0bVar6.y != 9) {
                                e76Var.h(o0bVar6.h);
                            }
                            i15 = iArr[1];
                        } else {
                            int i22 = o0bVarArr2[z ? 1 : 0].y;
                            if (i22 == 10) {
                                to9 to9Var9 = this.J;
                                if (adapter != to9Var9) {
                                    j1(adapter);
                                    o0bVarArr2[z ? 1 : 0].h.setAdapter(to9Var9);
                                }
                            } else if (i22 == 11) {
                                if (adapter != d1bVar) {
                                    j1(adapter);
                                    o0bVarArr2[z ? 1 : 0].h.setAdapter(d1bVar);
                                    e76 e76Var2 = d1bVar.w;
                                    bza bzaVar6 = o0bVarArr2[z ? 1 : 0].h;
                                    d1bVar.s = bzaVar6;
                                    e76Var2.h(bzaVar6);
                                }
                                hp9Var = d1bVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i22 == 12) {
                                if (adapter != null) {
                                    j1(adapter);
                                    o0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (a0bVar.getParent() != o0bVarArr2[z ? 1 : 0]) {
                                    an.F2(a0bVar);
                                    o0bVarArr2[z ? 1 : 0].addView(a0bVar, tzg.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    q1(an.M(56.0f) + this.S1, a0bVar);
                                }
                            } else if (i22 == 13) {
                                if (adapter != null) {
                                    j1(adapter);
                                    o0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != o0bVarArr2[z ? 1 : 0]) {
                                    an.F2(view);
                                    o0bVarArr2[z ? 1 : 0].addView(view);
                                    q1(this.S1, view);
                                }
                            } else if (i22 == 14) {
                                if (adapter != null) {
                                    j1(adapter);
                                    o0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (uyaVar != null && uyaVar.getParent() != o0bVarArr2[z ? 1 : 0]) {
                                    an.F2(uyaVar);
                                    o0bVarArr2[z ? 1 : 0].addView(uyaVar);
                                    o0bVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        hp9Var = hp9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    hp9Var = hp9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                hp9Var = hp9Var6;
                z2 = true;
            }
            N1(o0bVarArr2[z ? 1 : 0]);
            if (z2) {
                o0bVarArr2[z ? 1 : 0].h.setSections(false);
                hp9Var2 = hp9Var;
            } else {
                bza bzaVar7 = o0bVarArr2[z ? 1 : 0].h;
                bzaVar7.getClass();
                hp9Var2 = hp9Var;
                qsd.l(bzaVar7, 20, ord.c6, bzaVar7.r2);
                bzaVar7.X2 = false;
                bzaVar7.L2 = null;
                bzaVar7.M2 = null;
                bzaVar7.P2 = 0.0f;
                bzaVar7.Q2 = null;
                bzaVar7.R2 = null;
                bzaVar7.N2 = null;
                ao9 ao9Var = bzaVar7.K2;
                if (ao9Var != null) {
                    bzaVar7.v0(ao9Var);
                    bzaVar7.K2 = null;
                }
                rm0 rm0Var = bzaVar7.V2;
                if (rm0Var != null) {
                    bzaVar7.v0(rm0Var);
                    bzaVar7.V2 = null;
                }
            }
            M1(o0bVarArr2[z ? 1 : 0]);
            o0b o0bVar7 = o0bVarArr2[z ? 1 : 0];
            int i23 = o0bVar7.y;
            bza bzaVar8 = o0bVar7.h;
            if (i23 == 11) {
                bzaVar8.setItemAnimator(o0bVar7.d);
            } else {
                bzaVar8.setItemAnimator(null);
                if (d1bVar != null && o0bVarArr2[z ? 1 : 0].h == d1bVar.s) {
                    e76 e76Var3 = d1bVar.w;
                    d1bVar.s = null;
                    e76Var3.h(null);
                }
            }
            if (a0bVar != null && o0bVarArr2[z ? 1 : 0].y != 12 && a0bVar.getParent() == o0bVarArr2[z ? 1 : 0]) {
                a0bVar.a.onRemoveFromParent();
                o0bVarArr2[z ? 1 : 0].removeView(a0bVar);
            }
            if (view != null && o0bVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                o0b o0bVar8 = o0bVarArr2[z ? 1 : 0];
                if (parent == o0bVar8) {
                    o0bVar8.removeView(view);
                }
            }
            if (uyaVar != null && o0bVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = uyaVar.getParent();
                o0b o0bVar9 = o0bVarArr2[z ? 1 : 0];
                if (parent2 == o0bVar9) {
                    o0bVar9.removeView(uyaVar);
                }
            }
            int i24 = o0bVarArr2[z ? 1 : 0].y;
            if (i24 != 0 && i24 != 11 && !m0(i24) && (i9 = o0bVarArr2[z ? 1 : 0].y) != 2 && i9 != 5 && i9 != 6 && ((i9 != 7 || i0bVar.f0()) && (i10 = o0bVarArr2[z ? 1 : 0].y) != 10 && i10 != 13 && i10 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (n4bVar != null) {
                            z9 = n4bVar.Q;
                        } else {
                            z9 = aVar.r0;
                        }
                        if (!z9) {
                            if (q()) {
                                this.o0 = (byte) 1;
                                setSearchItemVisibility(0);
                            } else {
                                if (y0()) {
                                    i12 = 8;
                                } else {
                                    i12 = 4;
                                }
                                setSearchItemVisibility(i12);
                            }
                            float f = z ? 1.0f : 0.0f;
                            this.f0 = W(f);
                            P1(1.0f - f);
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
                            if (y0()) {
                                i11 = 8;
                            } else {
                                i11 = 4;
                            }
                            setSearchItemVisibility(i11);
                            this.f0 = 0.0f;
                        }
                    }
                }
                L1(z8);
            } else if (z) {
                this.o0 = (byte) 2;
            } else {
                this.o0 = (byte) 0;
                if (t7Var != null) {
                    if (!y0() && !this.M0) {
                        i = 4;
                    } else {
                        i = 8;
                    }
                    setSearchItemVisibility(i);
                }
            }
            int i25 = o0bVarArr2[z ? 1 : 0].y;
            if (i25 == 6) {
                if (!h0bVar.e && !h0bVar.h && h0bVar.d.isEmpty()) {
                    h0bVar.E(0L);
                }
            } else if (i25 != 7) {
                if (m0(i25)) {
                    p1b B12 = B1(o0bVarArr2[z ? 1 : 0].y);
                    if (B12 != null) {
                        fpb fpbVar = B12.s;
                        B12.Q();
                        lza lzaVar = o0bVarArr2[z ? 1 : 0].r;
                        if (fpbVar != null && (fpbVar.k() || (f0() && fpbVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        lzaVar.e(z5, z);
                        if (fpbVar != null && fpbVar.g() > 0 && !w0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i26 = o0bVarArr2[z ? 1 : 0].y;
                    if (i26 != 10 && i26 != 11 && i26 != 12 && i26 != 13 && i26 != 14) {
                        if (i26 == 15) {
                            i26 = 8;
                        }
                        h1b h1bVar5 = h1bVarArr[i26];
                        if (!h1bVar5.g && !h1bVar5.i[0] && h1bVar5.a.isEmpty()) {
                            h1bVarArr[i26].g = true;
                            to9Var2.f();
                            if (i26 == 0) {
                                byte b = h1bVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar.getClassGuid(), h1bVarArr[i3].p, null, null);
                            }
                            i3 = i26;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar2.getClassGuid(), h1bVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i27 = o0bVarArr2[z ? 1 : 0].y;
            if (i27 != 8 && !z0(i27)) {
                o0b o0bVar10 = o0bVarArr2[z ? 1 : 0];
                if (o0bVar10.y == 9) {
                    if (x0()) {
                        o0bVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        o0bVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        o0bVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        o0bVarArr2[z ? 1 : 0].r.setStickerType(11);
                        o0bVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        o0bVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    o0bVarArr2[z ? 1 : 0].r.d.setText(qo6.M0(2131747815, null));
                    pj6 pj6Var = o0bVarArr2[z ? 1 : 0].r.e;
                    if (y0()) {
                        str = qo6.M0(2131747816, null);
                    }
                    pj6Var.setText(str);
                    i4 = 4;
                    o0bVarArr2[z ? 1 : 0].r.f.setOnClickListener(new xxa(this, (byte) 4));
                    i6 = 8;
                } else {
                    i4 = 4;
                    o0bVar10.r.b.setVisibility(0);
                    o0bVarArr2[z ? 1 : 0].r.setStickerType(1);
                    o0bVarArr2[z ? 1 : 0].r.d.setText(qo6.M0(2131747736, null));
                    o0bVarArr2[z ? 1 : 0].r.e.setText(qo6.M0(2131745369, null));
                    i6 = 8;
                    o0bVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            } else {
                i4 = 4;
                o0b o0bVar11 = o0bVarArr2[z ? 1 : 0];
                lza lzaVar2 = o0bVar11.r;
                boolean z0 = z0(o0bVar11.y);
                int y1 = y1(o0bVarArr2[z ? 1 : 0].y);
                vg0 vg0Var = lzaVar2.b;
                z71 z71Var = lzaVar2.f;
                if (!z0 && !x0() && !o0()) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                vg0Var.setVisibility(i5);
                if (z0) {
                    z71Var.setVisibility(0);
                    z71Var.h(qo6.M0(2131744258, null), false);
                    i6 = 8;
                } else if (x0()) {
                    i6 = 8;
                    z71Var.setVisibility(8);
                } else {
                    i6 = 8;
                    lzaVar2.setStickerType(11);
                    if (!w0()) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    z71Var.setVisibility(i7);
                    z71Var.h(g(), false);
                }
                x8b x8bVar = lzaVar2.d;
                if (z0) {
                    x8bVar.setText(qo6.M0(2131744236, null));
                    lzaVar2.e.setText(qo6.M0(2131744237, null));
                } else {
                    if (!w0()) {
                        if (y0()) {
                            i8 = 2131747745;
                        } else {
                            i8 = 2131747716;
                        }
                    } else {
                        i8 = 2131747773;
                    }
                    x8bVar.setText(qo6.M0(i8, null));
                    pj6 pj6Var2 = lzaVar2.e;
                    if (y0()) {
                        str = qo6.M0(2131747717, null);
                    }
                    pj6Var2.setText(str);
                }
                z71Var.setOnClickListener(new va9(this, z0, y1, (byte) 1));
            }
            z7 = false;
            o0bVarArr2[z ? 1 : 0].h.setVisibility(0);
            hp9Var3 = hp9Var2;
        }
        int i28 = i15;
        o0b o0bVar12 = o0bVarArr2[z ? 1 : 0];
        o0bVar12.b = z4;
        H1(o0bVar12, z7);
        o0bVarArr2[z ? 1 : 0].s.x1(i28);
        o0bVarArr2[z ? 1 : 0].h.e0();
        if (hp9Var3 != null) {
            o0bVarArr2[z ? 1 : 0].h.setRecycledViewPool(hp9Var3);
        }
        if (this.o0 == 2) {
            if (n4bVar != null) {
                z11 = n4bVar.Q;
            } else {
                z11 = aVar.r0;
            }
            if (z11) {
                this.q0 = true;
                if (n4bVar != null) {
                    n4bVar.y(true);
                } else {
                    aVar.t(true);
                }
                this.o0 = (byte) 0;
                this.f0 = 0.0f;
                if (t7Var != null) {
                    if (y0()) {
                        i13 = i6;
                    } else {
                        i13 = i4;
                    }
                    setSearchItemVisibility(i13);
                }
                L1(false);
            }
        }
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
        P0(sparseArrayArr[0]);
        tya tyaVar = this.N;
        if (tyaVar != null) {
            tyaVar.h();
            tyaVar.j();
        }
        r1(false);
        O1(z);
        d1b d1bVar = this.K;
        if (d1bVar != null) {
            d1bVar.x.clear();
        }
        return true;
    }

    public final void E0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.c1, str, new pu9(this, storyItem, (byte) 11));
    }

    public final void E1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.x1) {
            return;
        }
        if (!c8Var2.getCheckView().a.q && c8Var.getCheckView().a.q) {
            float f = -this.h1;
            this.h1 = f;
            an.F3(f, c8Var, null);
            return;
        }
        c8Var.setChecked(!c8Var.getCheckView().a.q);
        runnable.run();
    }

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        n4b n4bVar = this.f;
        if (n4bVar != null) {
            t7Var = n4bVar.B().a(i, i3);
        } else {
            int i4 = ord.t8;
            int d0 = d0(i4);
            int i5 = ord.s8;
            t7 t7Var2 = new t7(context, null, d0, d0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(an.M(54.0f), -1));
            this.E0.add(t7Var2);
            tj9 iconView = t7Var2.getIconView();
            krd krdVar = this.u1;
            if (iconView != null) {
                qsd.s(t7Var2.getIconView(), i5, krdVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                msd M = qsd.M(i4);
                t7Var2.setBackground(background);
                qsd.j(t7Var2, background, null, M, krdVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void F0(HashSet hashSet, TL_stories.StoryItem storyItem, y66 y66Var, gpb gpbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(gpbVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(gpbVar.a, j, storyItem);
            a0 = qo6.a0(null, null, 2131744184, gpbVar.b);
        } else {
            npb storiesController = getStoriesController();
            int i = gpbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = qo6.a0(null, null, 2131743944, gpbVar.b);
        }
        x51.b0(this.k1).Q(2131623990, 36, an.X2(a0)).j();
        y66Var.v();
    }

    public final void F1() {
        if (this.f == null) {
            try {
                int d0 = d0(ord.s8);
                int d02 = d0(ord.t8);
                if (d0 != this.g2 || d02 != this.h2) {
                    this.g2 = d0;
                    this.h2 = d02;
                    t7[] t7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(d0);
                            if (t7Var.getBackground() != null) {
                                ord.G1(t7Var.getBackground(), d02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public final void G0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.c1, storyItem);
    }

    public final void G1() {
        bza bzaVar;
        int i = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i < o0bVarArr.length) {
                o0b o0bVar = o0bVarArr[i];
                if (o0bVar != null && (bzaVar = o0bVar.h) != null && bzaVar.g0()) {
                    post(new yxa(this, (byte) 13));
                    return;
                }
                i++;
            } else {
                m1b m1bVar = this.n;
                if (m1bVar != null) {
                    m1bVar.f();
                }
                f1b f1bVar = this.s;
                if (f1bVar != null) {
                    f1bVar.f();
                }
                f1b f1bVar2 = this.w;
                if (f1bVar2 != null) {
                    f1bVar2.f();
                }
                g1b g1bVar = this.r;
                if (g1bVar != null) {
                    g1bVar.X(false);
                }
                f1b f1bVar3 = this.x;
                if (f1bVar3 != null) {
                    f1bVar3.f();
                }
                b1b b1bVar = this.y;
                if (b1bVar != null) {
                    b1bVar.f();
                }
                j0b j0bVar = this.H;
                if (j0bVar != null) {
                    j0bVar.f();
                }
                c0b c0bVar = this.S;
                if (c0bVar != null) {
                    c0bVar.f();
                }
                for (r1b r1bVar : this.b2.values()) {
                    r1bVar.c.f();
                }
                return;
            }
        }
    }

    public final pza H(Context context) {
        pza pzaVar = new pza(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            pzaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        pzaVar.f0 = (short) 320;
        int i3 = ord.oi;
        int i4 = ord.ni;
        pzaVar.P = i3;
        pzaVar.Q = i4;
        pzaVar.updateColors();
        pzaVar.setUseMinimalWidth(true);
        pzaVar.setDelegate(new qza(this));
        return pzaVar;
    }

    public final void H0(int i, TL_stories.StoryItem storyItem, String str) {
        p89 p89Var = new p89(this, i, storyItem, (byte) 12);
        npb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.c1, arrayList);
        x51.b0(this.k1).K(2131623980, an.X2(qo6.G(1, "StoryRemovedFromAlbumTitle", str)), qo6.M0(2131743334, null), p89Var).j();
    }

    public final void H1(o0b o0bVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (o0bVar.b && this.a && !o0bVar.e()) {
            z2 = true;
        } else {
            z2 = false;
        }
        vn9 fastScroll = o0bVar.h.getFastScroll();
        ObjectAnimator objectAnimator = o0bVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            o0bVar.c.cancel();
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
                o0bVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new pp4(fastScroll));
            o0bVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public boolean I() {
        return this instanceof tq5;
    }

    public final void I0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        x51.b0(this.k1).G(2131623980, 5000, qo6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void I1() {
        boolean z;
        float f;
        t7 t7Var = this.k0;
        if (t7Var != null) {
            if (!this.k1.getMessagesController().I2(this.c1) && !g0()) {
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
                int i = ord.t8;
                e4a d0 = ord.d0(d0(i), 5, -1);
                msd M = qsd.M(i);
                t7Var.setBackground(d0);
                qsd.j(t7Var, d0, null, M, this.u1);
            }
        }
    }

    public final void J() {
        uya uyaVar = this.O;
        if (uyaVar != null && uyaVar.h()) {
            kb9 currentPage = uyaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            uyaVar.m(false, false);
        }
        xya xyaVar = this.P;
        if (xyaVar != null && xyaVar.f) {
            w1(false);
        }
    }

    public final void J0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void J1() {
        int i;
        uya uyaVar = this.O;
        if (uyaVar != null) {
            int M = an.M(48.0f) + this.S1;
            cq3 cq3Var = this.G0;
            if (cq3Var != null) {
                i = (int) cq3Var.c(an.M(7.0f));
            } else {
                i = 0;
            }
            uyaVar.setPaddingTop(M + i);
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        o0b[] o0bVarArr = this.b0;
        motionEvent.offsetLocation(x - o0bVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - o0bVarArr[0].getY()) - o0bVarArr[0].h.getFastScroll().getY());
        return o0bVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j) {
        bpb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = kq7.w1(i3).n1(A.b);
        tLMethod.album_id = ((gpb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, null);
        A.g(true);
    }

    public final boolean L(int i) {
        h1b[] h1bVarArr = this.j1.n;
        if (h1bVarArr == null) {
            return false;
        }
        h1b[] h1bVarArr2 = this.i1;
        if (i == 0) {
            h1b h1bVar = h1bVarArr2[i];
            if (!h1bVar.h) {
                int[] iArr = h1bVar.f;
                int[] iArr2 = h1bVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = h1bVarArr2[i].f;
            int[] iArr4 = h1bVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        h1bVarArr2[i].a.addAll(h1bVarArr[i].a);
        h1bVarArr2[i].c.addAll(h1bVarArr[i].c);
        for (Map.Entry entry : h1bVarArr[i].d.entrySet()) {
            h1bVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            h1bVarArr2[i].b[i3] = h1bVarArr[i].b[i3].clone();
            h1b h1bVar2 = h1bVarArr2[i];
            int[] iArr5 = h1bVar2.j;
            h1b h1bVar3 = h1bVarArr[i];
            iArr5[i3] = h1bVar3.j[i3];
            h1bVar2.i[i3] = h1bVar3.i[i3];
        }
        h1bVarArr2[i].e.addAll(h1bVarArr[i].e);
        return !h1bVarArr[i].a.isEmpty();
    }

    public final void L0(int i, String str, long j) {
        bpb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((gpb) A.h.get(c)).b = str;
        ?? tLMethod = new TLMethod();
        tLMethod.peer = kq7.w1(i3).n1(A.b);
        tLMethod.album_id = i;
        tLMethod.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod, null);
        A.g(true);
    }

    public final void L1(boolean z) {
        uya uyaVar;
        xya xyaVar;
        boolean z2 = true;
        B(true, true);
        tj9 tj9Var = this.j0;
        if (tj9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((uyaVar = this.O) == null || !uyaVar.h()) && ((xyaVar = this.P) == null || !xyaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        tj9Var.setAlpha(f);
        if (z) {
            if (V(1.0f) <= 0.5f) {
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

    public final boolean M(int i, r0b r0bVar) {
        final ?? r14;
        r0b r0bVar2;
        r0b r0bVar3;
        boolean z;
        boolean z2;
        fpb fpbVar;
        TLRPC.Chat O0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        tya tyaVar;
        ?? r9;
        int i3;
        jgb jgbVar;
        boolean w;
        String str;
        int i4;
        c8 c8Var;
        boolean z3;
        r0b r0bVar4;
        c8 c8Var2;
        c8 c8Var3;
        r1b A1;
        boolean m0 = m0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        kq7 w1 = kq7.w1(currentAccount);
        long j = this.c1;
        TLRPC.User b2 = w1.b2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (z0(i) && h && (A1 = A1(i)) != null) {
            int i5 = A1.b;
            r0bVar.a2(2131231776, new cya(this, i5, (byte) 0), qo6.M0(2131744251, null), false, true);
            h(r0bVar, eVar, this.c1, i5);
            r0bVar.a2(2131232813, new cya(this, i5, (byte) 2), qo6.M0(2131744243, null), false, true);
            r0bVar.a2(2131232123, new cya(this, i5, (byte) 3), qo6.M0(2131744249, null), true, true);
            r0bVar.A0();
            i(r0bVar);
            return true;
        }
        if (i == 14) {
            uya uyaVar = this.O;
            if (uyaVar != null) {
                kb9 currentPage = uyaVar.getCurrentPage();
                if (currentPage == null) {
                    jgbVar = null;
                } else {
                    jgbVar = currentPage.e;
                }
                if (jgbVar != null) {
                    long j3 = uyaVar.c;
                    int i6 = uyaVar.b;
                    if (j3 == mfe.h(i6).e()) {
                        w = true;
                    } else if (j3 >= 0) {
                        w = false;
                    } else {
                        w = yg2.w(5, kq7.w1(i6).O0(Long.valueOf(-j3)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!jgbVar.c) {
                        str = 0;
                        i4 = 4;
                        c8Var = r0bVar.a2(2131231903, new tja(jgbVar, runnableArr, (byte) 14), qo6.M0(2131750075, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        i4 = 4;
                        c8Var = null;
                        z3 = false;
                    }
                    if (uyaVar.b()) {
                        r0bVar.a2(2131231838, new yxa(this, (byte) 11), qo6.M0(2131749976, str), false, true);
                        z3 = true;
                    }
                    if (uyaVar.e.h()) {
                        if (jgbVar.i().isEmpty() && !currentPage.d) {
                            r0bVar4 = r0bVar;
                        } else {
                            r0bVar.a2(2131232813, new yxa(this, (byte) 12), qo6.M0(2131749910, str), false, true);
                            r0bVar4 = r0bVar;
                        }
                        z3 = true;
                    } else {
                        r0bVar4 = r0bVar;
                    }
                    if (z3) {
                        r0bVar4.A0();
                    }
                    c8 E0 = r0bVar4.E0(qo6.M0(2131750073, str));
                    c8 E02 = r0bVar4.E0(qo6.M0(2131750077, str));
                    c8 E03 = r0bVar4.E0(qo6.M0(2131750072, str));
                    c8 E04 = r0bVar4.E0(qo6.M0(2131750074, str));
                    if (w) {
                        r0bVar4.A0();
                        c8 E05 = r0bVar4.E0(qo6.M0(2131750079, str));
                        c8Var3 = r0bVar4.E0(qo6.M0(2131750078, str));
                        c8Var2 = E05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    jgb jgbVar2 = jgbVar;
                    kka kkaVar = new kka(c8Var, jgbVar2, E0, E02, E03, E04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = kkaVar;
                    kkaVar.run();
                    ob9.l(E0, jgbVar2, runnableArr[0], 1);
                    ob9.l(E02, jgbVar2, runnableArr[0], 2);
                    ob9.l(E03, jgbVar2, runnableArr[0], i4);
                    ob9.l(E04, jgbVar2, runnableArr[0], 8);
                    if (w) {
                        ob9.l(c8Var4, jgbVar2, runnableArr[0], 256);
                        ob9.l(c8Var5, jgbVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit && (tyaVar = this.N) != null) {
            int itemsCount = tyaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().r4.J2.f()) {
                r9 = 0;
                r0bVar.a2(2131232059, new yxa(this, (byte) 4), qo6.M0(2131746281, null), false, true);
            } else {
                r9 = 0;
            }
            if (itemsCount > 1 && !tyaVar.d()) {
                r0bVar.a2(2131232813, new yxa(this, (byte) 5), qo6.M0(2131746254, r9), false, true);
            }
            if (itemsCount > 0) {
                if (tyaVar.d()) {
                    i3 = 2131746252;
                } else {
                    i3 = 2131746253;
                }
                r0bVar.a2(2131232372, new yxa(this, (byte) 6), qo6.M0(i3, r9), false, true);
            }
            if (!TextUtils.isEmpty(tyaVar.getCurrentLang())) {
                r0bVar.a2(2131232123, new yxa(this, (byte) 7), qo6.a0(r9, r9, 2131746255, a8e.G0(tyaVar.getCurrentLang(), r9, r9)), true, true);
                return true;
            }
        } else if (i == 11) {
            r0bVar.a2(2131232128, new yxa(this, (byte) 8), qo6.M0(2131745426, null), false, true);
            r0bVar.A0();
            r0bVar.a2(2131232198, new yxa(this, (byte) 9), qo6.M0(2131754383, null), false, true);
            r0bVar.a2(2131232123, new yxa(this, (byte) 10), qo6.M0(2131751513, null), false, true);
            return true;
        } else {
            if ((i == 8 || z0(i)) && h) {
                r14 = 1;
                r0bVar2 = r0bVar;
                r0bVar2.a2(2131231778, new yxa(this, (byte) 2), qo6.M0(2131744260, null), false, true);
                r0bVar2.A0();
            } else {
                r0bVar2 = r0bVar;
                r14 = 1;
            }
            i(r0bVar2);
            if (!dm3.B(j)) {
                if (b2 == null || !b2.bot) {
                    r0bVar2.a2(2131232092, new cya(this, i, r14), qo6.M0(2131752585, null), false, true);
                    if (this.W0 != null && !y0() && (O0 = kq7.w1(currentAccount).O0(Long.valueOf(this.W0.id))) != null && (tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        r0bVar3 = r0bVar;
                        r0bVar3.a2(2131232066, new yxa(this, (byte) 3), qo6.M0(2131747375, null), false, true);
                    } else {
                        r0bVar3 = r0bVar;
                    }
                    h1b[] h1bVarArr = this.i1;
                    if (!m0) {
                        h1b h1bVar = h1bVarArr[0];
                        if (!h1bVar.s || !h1bVar.r) {
                            boolean[] zArr = h1bVar.i;
                            if (zArr[0] && zArr[r14] && h1bVar.l) {
                                return r14;
                            }
                        }
                    }
                    r0bVar3.A0();
                    final c8 E06 = r0bVar3.E0(qo6.M0(2131748292, null));
                    final c8 E07 = r0bVar3.E0(qo6.M0(2131748291, null));
                    if (m0) {
                        final p1b B1 = B1(i);
                        if (B1 != null && (fpbVar = B1.s) != null) {
                            E06.setChecked(fpbVar.n);
                            E07.setChecked(B1.s.o);
                        }
                        E06.setOnClickListener(new View.OnClickListener(this) {
                            public final s1b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final p1b p1bVar = B1;
                                final c8 c8Var6 = E07;
                                final c8 c8Var7 = E06;
                                s1b s1bVar = this.b;
                                switch (b) {
                                    case 0:
                                        s1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                fpb fpbVar2;
                                                fpb fpbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                p1b p1bVar2 = p1bVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (p1bVar2 != null && (fpbVar2 = p1bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            fpbVar2.n = z4;
                                                            fpbVar2.o = z5;
                                                            fpbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (p1bVar2 != null && (fpbVar3 = p1bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            fpbVar3.n = z6;
                                                            fpbVar3.o = z7;
                                                            fpbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        s1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                fpb fpbVar2;
                                                fpb fpbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                p1b p1bVar2 = p1bVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (p1bVar2 != null && (fpbVar2 = p1bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            fpbVar2.n = z4;
                                                            fpbVar2.o = z5;
                                                            fpbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (p1bVar2 != null && (fpbVar3 = p1bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            fpbVar3.n = z6;
                                                            fpbVar3.o = z7;
                                                            fpbVar3.d(true);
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
                            public final s1b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b = r5;
                                final p1b p1bVar = B1;
                                final c8 c8Var6 = E06;
                                final c8 c8Var7 = E07;
                                s1b s1bVar = this.b;
                                switch (b) {
                                    case 0:
                                        s1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                fpb fpbVar2;
                                                fpb fpbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                p1b p1bVar2 = p1bVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (p1bVar2 != null && (fpbVar2 = p1bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            fpbVar2.n = z4;
                                                            fpbVar2.o = z5;
                                                            fpbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (p1bVar2 != null && (fpbVar3 = p1bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            fpbVar3.n = z6;
                                                            fpbVar3.o = z7;
                                                            fpbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        s1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                fpb fpbVar2;
                                                fpb fpbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                p1b p1bVar2 = p1bVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (p1bVar2 != null && (fpbVar2 = p1bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            fpbVar2.n = z4;
                                                            fpbVar2.o = z5;
                                                            fpbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (p1bVar2 != null && (fpbVar3 = p1bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            fpbVar3.n = z6;
                                                            fpbVar3.o = z7;
                                                            fpbVar3.d(true);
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
                    byte b = h1bVarArr[0].q;
                    if (b != 0 && b != r14) {
                        z = false;
                    } else {
                        z = r14;
                    }
                    E06.setChecked(z);
                    byte b3 = h1bVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r14;
                    }
                    E07.setChecked(z2);
                    E06.setOnClickListener(new View.OnClickListener(this) {
                        public final s1b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final c8 c8Var6 = E07;
                            final c8 c8Var7 = E06;
                            final s1b s1bVar = this.b;
                            switch (b4) {
                                case 0:
                                    s1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            s1b s1bVar2 = s1bVar;
                                            switch (b5) {
                                                case 0:
                                                    s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    s1bVar2.y();
                                                    return;
                                                default:
                                                    s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    s1bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    s1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            s1b s1bVar2 = s1bVar;
                                            switch (b5) {
                                                case 0:
                                                    s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    s1bVar2.y();
                                                    return;
                                                default:
                                                    s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    s1bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    E07.setOnClickListener(new View.OnClickListener(this) {
                        public final s1b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r14;
                            final c8 c8Var6 = E06;
                            final c8 c8Var7 = E07;
                            final s1b s1bVar = this.b;
                            switch (b4) {
                                case 0:
                                    s1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            s1b s1bVar2 = s1bVar;
                                            switch (b5) {
                                                case 0:
                                                    s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    s1bVar2.y();
                                                    return;
                                                default:
                                                    s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    s1bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    s1bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            s1b s1bVar2 = s1bVar;
                                            switch (b5) {
                                                case 0:
                                                    s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    s1bVar2.y();
                                                    return;
                                                default:
                                                    s1bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    s1bVar2.y();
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

    public final void M0(boolean z) {
        long j = this.d;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !w0()) {
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = i2[i3];
                h1b[] h1bVarArr = this.i1;
                if (!h1bVarArr[i4].h || z) {
                    long j3 = this.c1;
                    if (!dm3.B(j3)) {
                        h1bVarArr[i4].h = false;
                        ?? tLMethod = new TLMethod();
                        if (i4 == 0) {
                            byte b = h1bVarArr[i4].q;
                            if (b == 1) {
                                tLMethod.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                            } else if (b == 2) {
                                tLMethod.filter = new TLRPC.TL_inputMessagesFilterVideo();
                            } else {
                                tLMethod.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                            }
                        } else if (i4 == 1) {
                            tLMethod.filter = new TLRPC.TL_inputMessagesFilterDocument();
                        } else if (i4 == 2) {
                            tLMethod.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
                        } else {
                            tLMethod.filter = new TLRPC.TL_inputMessagesFilterMusic();
                        }
                        tLMethod.limit = 100;
                        e eVar = this.k1;
                        tLMethod.peer = eVar.getMessagesController().n1(j3);
                        if (i != 0 && eVar.getUserConfig().e() == j3) {
                            tLMethod.saved_peer_id = eVar.getMessagesController().n1(j);
                        }
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tLMethod, new b17(this, h1bVarArr[i4].p, i4, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void M1(o0b o0bVar) {
        boolean z;
        boolean h1 = o0bVar.h.h1();
        if (h1) {
            o0bVar.h.setSectionsDrawBackground(this.R1);
        }
        if (this.R1 && !h1 && o0bVar.y != 15) {
            z = true;
        } else {
            z = false;
        }
        o0bVar.setDrawPageBackground(z);
        if (o0bVar.y == 15) {
            Drawable drawable = o0bVar.S;
            if (drawable == null) {
                drawable = o0bVar.getBackground();
            }
            Drawable d = n39.d(drawable, this.k1.getCurrentAccount(), this.c1, ord.I.o());
            if (!this.R1) {
                o0bVar.setWallpaper(null);
                o0bVar.setBackground(d);
                o0bVar.setOutlineProvider(new sk((byte) 15));
                o0bVar.setClipToOutline(true);
                return;
            }
            o0bVar.setBackground(null);
            o0bVar.setClipToOutline(false);
            o0bVar.setWallpaper(d);
            return;
        }
        o0bVar.setClipToOutline(false);
        o0bVar.setBackground(null);
        o0bVar.setWallpaper(null);
    }

    public final void N(int i, oo9 oo9Var, boolean z) {
        s0b s0bVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((xh6) oo9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (K0 <= ((s0b) arrayList.get(i3)).b) {
                        s0bVar = (s0b) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    s0bVar = null;
                    break;
                }
            }
            if (s0bVar == null) {
                s0bVar = (s0b) w50.g(1, arrayList);
            }
            if (s0bVar != null) {
                B0(i, s0bVar.d, s0bVar.b + 1, z);
            }
        }
    }

    public final void N0(int i) {
        int i3;
        int i4 = 2;
        h1b[] h1bVarArr = this.i1;
        if (i == 0) {
            byte b = h1bVarArr[0].q;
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
        h1bVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, h1bVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), h1bVarArr[i].p, null, null);
    }

    public final void N1(o0b o0bVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i3 = o0bVar.y;
        if (i3 != 0 && !m0(i3)) {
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
        FrameLayout.LayoutParams d = tzg.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Y(o0bVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = o0bVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        o0bVar.n.setLayoutParams(d);
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (!an.S1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
                this.r0.setTextSize(18);
            } else {
                this.r0.setTextSize(20);
            }
        }
        if (i == 0) {
            this.n.f();
        }
    }

    public int O0() {
        return 0;
    }

    public final void O1(boolean z) {
        int i = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i < o0bVarArr.length) {
                int childCount = o0bVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = o0bVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof rxa) {
                        ((rxa) childAt).b(false, z);
                    } else if (childAt instanceof v1b) {
                        ((v1b) childAt).j(false, z);
                    } else if (childAt instanceof uxa) {
                        ((uxa) childAt).f(false, z);
                    } else if (childAt instanceof nxa) {
                        ((nxa) childAt).e(false, z);
                    } else if (childAt instanceof l13) {
                        ((l13) childAt).c(false, z);
                    } else if (childAt instanceof vl3) {
                        ((vl3) childAt).a0(false, z);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final String P(boolean z) {
        int i;
        int i3;
        TLRPC.MessageMedia messageMedia;
        tya tyaVar;
        if (!o0()) {
            return qo6.M0(2131752960, null);
        }
        if (z && (tyaVar = this.N) != null) {
            return tyaVar.getBotPreviewsSubtitle();
        }
        c0b c0bVar = this.S;
        if (c0bVar != null && c0bVar.s != null) {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < c0bVar.s.i.size(); i4++) {
                vh7 vh7Var = (vh7) c0bVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = vh7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (vh7.W4(messageMedia.document)) {
                        i3++;
                    } else if (vh7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i3 = 0;
        }
        if (i == 0 && i3 == 0) {
            return qo6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(qo6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(qo6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void P1(float f) {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[1];
        float f2 = 0.0f;
        if (o0bVar != null && o0bVar.y == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        o0b o0bVar2 = o0bVarArr[0];
        if (o0bVar2 != null && o0bVar2.y == 11) {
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

    public final o0b Q(int i) {
        int i3 = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i3 < o0bVarArr.length) {
                o0b o0bVar = o0bVarArr[i3];
                if (o0bVar != null && o0bVar.y == i) {
                    return o0bVar;
                }
                i3++;
            } else {
                return null;
            }
        }
    }

    public final void Q1() {
        float f;
        float f2;
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        boolean z = true;
        o0b o0bVar = this.b0[1];
        if (o0bVar == null || o0bVar.y != 11) {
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
        scaleX.scaleY(f3).withEndAction(new iya(this, z, (byte) 0)).setDuration(420L).setInterpolator(d93.h).start();
    }

    public final void R0() {
        fpb fpbVar;
        fpb fpbVar2;
        this.w1.a();
        c0b c0bVar = this.S;
        if (c0bVar != null && (fpbVar2 = c0bVar.s) != null && fpbVar2 != null) {
            fpbVar2.z(c0bVar.w);
        }
        e0b e0bVar = this.T;
        if (e0bVar != null && (fpbVar = e0bVar.s) != null && fpbVar != null) {
            fpbVar.z(e0bVar.w);
        }
        for (r1b r1bVar : this.b2.values()) {
            q1b q1bVar = r1bVar.c;
            fpb fpbVar3 = q1bVar.s;
            if (fpbVar3 != null && fpbVar3 != null) {
                fpbVar3.z(q1bVar.w);
            }
        }
    }

    public final void R1() {
        boolean z;
        int i;
        fpb fpbVar;
        boolean o0 = o0();
        t7 t7Var = this.n0;
        t7 t7Var2 = this.m0;
        int i3 = 8;
        if (o0) {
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
                    vh7 vh7Var = (vh7) sparseArrayArr[0].valueAt(i4);
                    c0b c0bVar = this.S;
                    if (c0bVar != null && (fpbVar = c0bVar.s) != null && !fpbVar.m(vh7Var.i1())) {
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
        } else if (z0(getClosestTab())) {
            if (t7Var2 != null) {
                t7Var2.setVisibility(8);
            }
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
        }
    }

    public final int S(int i, int i3, boolean z) {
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

    public final void S0(int i, View view, vh7 vh7Var, int i3) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i4;
        int i5;
        boolean z;
        if (vh7Var != null && !s0()) {
            xya xyaVar = this.P;
            if (xyaVar == null || !xyaVar.f) {
                int i6 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i6 = 0;
                String str2 = null;
                fpb fpbVar = null;
                if (this.r1) {
                    int i7 = 8;
                    if (i3 != 8 || p()) {
                        if (vh7.E0(vh7Var.k) == this.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.S0;
                        if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                            sparseArrayArr[c].remove(vh7Var.i1());
                            if (!vh7Var.s(null, false)) {
                                this.T0--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(vh7Var.i1(), vh7Var);
                                if (!vh7Var.s(null, false)) {
                                    this.T0++;
                                }
                            } else {
                                return;
                            }
                        }
                        P0(sparseArrayArr[0]);
                        if (sparseArrayArr[0].size() == 0 && sparseArrayArr[1].size() == 0) {
                            r1(false);
                        } else {
                            p1(sparseArrayArr[1].size() + sparseArrayArr[0].size(), true);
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
                            R1();
                        }
                        this.U0 = false;
                        if (view instanceof rxa) {
                            rxa rxaVar = (rxa) view;
                            if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                                z2 = true;
                            }
                            rxaVar.b(z2, true);
                        } else if (view instanceof w1b) {
                            w1b w1bVar = (w1b) view;
                            if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            w1bVar.b(0, z, true);
                        } else if (view instanceof uxa) {
                            uxa uxaVar = (uxa) view;
                            if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                                z3 = true;
                            }
                            uxaVar.f(z3, true);
                        } else if (view instanceof nxa) {
                            nxa nxaVar = (nxa) view;
                            if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                                z4 = true;
                            }
                            nxaVar.e(z4, true);
                        } else if (view instanceof l13) {
                            l13 l13Var = (l13) view;
                            if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                                z5 = true;
                            }
                            l13Var.c(z5, true);
                        } else if (view instanceof v1b) {
                            v1b v1bVar = (v1b) view;
                            if (sparseArrayArr[c].indexOfKey(vh7Var.i1()) >= 0) {
                                z6 = true;
                            }
                            v1bVar.j(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    eza ezaVar = this.g1;
                    h1b[] h1bVarArr = this.i1;
                    e eVar = this.k1;
                    if (i3 == 0) {
                        h1b h1bVar = h1bVarArr[i3];
                        int i8 = i - h1bVar.m;
                        if (i8 >= 0 && i8 < h1bVar.a.size()) {
                            PhotoViewer.s0().U1(null, eVar, null);
                            PhotoViewer.s0().o1(h1bVarArr[i3].a, i8, this.c1, this.V0, this.d, ezaVar);
                        }
                    } else if (i3 != 2 && i3 != 4) {
                        if (i3 == 5) {
                            PhotoViewer.s0().U1(null, eVar, null);
                            int indexOf = h1bVarArr[i3].a.indexOf(vh7Var);
                            if (indexOf < 0) {
                                PhotoViewer.s0().o1(qz6.s(vh7Var), 0, 0L, 0L, 0L, ezaVar);
                            } else {
                                PhotoViewer.s0().o1(h1bVarArr[i3].a, indexOf, this.c1, this.V0, this.d, ezaVar);
                            }
                        } else if (i3 == 1) {
                            if (view instanceof rxa) {
                                rxa rxaVar2 = (rxa) view;
                                TLRPC.Document I0 = vh7Var.I0();
                                if (rxaVar2.K) {
                                    if (vh7Var.x()) {
                                        PhotoViewer.s0().U1(null, eVar, null);
                                        int indexOf2 = h1bVarArr[i3].a.indexOf(vh7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.s0().o1(qz6.s(vh7Var), 0, 0L, 0L, 0L, ezaVar);
                                            return;
                                        }
                                        PhotoViewer.s0().o1(h1bVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, ezaVar);
                                        return;
                                    }
                                    an.u2(vh7Var, eVar.getParentActivity(), eVar);
                                } else if (!rxaVar2.J) {
                                    vh7 message = rxaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().a0(I0, message, 0, 0);
                                    rxaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(I0);
                                    rxaVar2.f(true);
                                }
                            }
                        } else if (i3 == 3) {
                            try {
                                if (vh7.r1(vh7Var.k) != null) {
                                    webPage = vh7.r1(vh7Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(vh7Var) == null) {
                                            eVar.createArticleViewer(false).L(vh7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        i24.E0(eVar, vh7Var, this.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((uxa) view).I;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    e1(str);
                                }
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                        } else if (m0(i3)) {
                            p1b B1 = B1(i3);
                            if (B1 != null) {
                                fpbVar = B1.s;
                            }
                            if (fpbVar != null) {
                                ewb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int i1 = vh7Var.i1();
                                vpb a = vpb.a(this.b0[0].h);
                                a.e = new qha(fpbVar, (byte) 5);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                                    i6 = an.M(68.0f);
                                }
                                a.s += i6;
                                orCreateStoryViewer.G(context, i1, fpbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof nxa) {
                        ((nxa) view).a();
                    }
                }
                I1();
            }
        }
    }

    public void S1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1b.S1(boolean):void");
    }

    public final int T(boolean z) {
        int i;
        int i3 = this.O1 + this.U1;
        if (z) {
            i = an.M(52.0f);
        } else {
            i = 0;
        }
        return i3 + i;
    }

    public final boolean T0(vh7 vh7Var, View view, int i, boolean z) {
        xya xyaVar;
        char c;
        int i3;
        int i4;
        int i5;
        final TL_stories.StoryItem storyItem;
        c0b c0bVar;
        fpb fpbVar;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && vh7Var != null && ((xyaVar = this.P) == null || !xyaVar.f)) {
                an.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                if (z && ((z0(getClosestTab()) || getClosestTab() == 8) && !this.r1)) {
                    if (view instanceof v1b) {
                        v1b v1bVar = (v1b) view;
                        v1bVar.k(v1bVar.r, v1bVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = vh7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean z0 = z0(getClosestTab());
                        y66 L = y66.L(eVar, view);
                        y66 M = L.M();
                        M.b(2131231249, qo6.M0(2131753710, null), new sq1(L, (byte) 0), false);
                        M.k();
                        y66.e(M, getStoriesController().A(j, true), hashSet, true, new kta(this, storyItem2, L, (byte) 2), new bx0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231778, qo6.M0(2131744258, null), new s30(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232372, qo6.M0(2131744242, null), new ixa(this, vh7Var, view, i, (byte) 2), false);
                        if (z0) {
                            int y1 = y1(getClosestTab());
                            String v = getStoriesController().v(y1, j);
                            L.b(2131232813, qo6.M0(2131744243, null), new cya(this, y1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232344, qo6.M0(2131744244, null), new ixa(this, y1, storyItem, v, (byte) 3), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (c0bVar = this.S) != null && (fpbVar = c0bVar.s) != null) {
                                if (fpbVar.m(storyItem.id)) {
                                    L.b(2131231008, qo6.M0(2131744240, null), new Runnable(this) {
                                        public final s1b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            s1b s1bVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s1bVar.u1, s1bVar.getContext());
                                                    String M0 = qo6.M0(2131751410, null);
                                                    df dfVar = alertDialog$Builder.a;
                                                    dfVar.V = M0;
                                                    dfVar.X = qo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(qo6.M0(2131751521, null), new pya(s1bVar, storyItem3));
                                                    alertDialog$Builder.g(qo6.M0(2131752532, null), new oga((byte) 11));
                                                    dfVar.show();
                                                    dfVar.i();
                                                    return;
                                                case 1:
                                                    s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    s1bVar.I0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231004, qo6.M0(2131744245, null), new Runnable(this) {
                                        public final s1b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            s1b s1bVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s1bVar.u1, s1bVar.getContext());
                                                    String M0 = qo6.M0(2131751410, null);
                                                    df dfVar = alertDialog$Builder.a;
                                                    dfVar.V = M0;
                                                    dfVar.X = qo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(qo6.M0(2131751521, null), new pya(s1bVar, storyItem3));
                                                    alertDialog$Builder.g(qo6.M0(2131752532, null), new oga((byte) 11));
                                                    dfVar.show();
                                                    dfVar.i();
                                                    return;
                                                case 1:
                                                    s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    s1bVar.I0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232066, qo6.M0(2131744250, null), new Runnable(this) {
                                public final s1b b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    s1b s1bVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s1bVar.u1, s1bVar.getContext());
                                            String M0 = qo6.M0(2131751410, null);
                                            df dfVar = alertDialog$Builder.a;
                                            dfVar.V = M0;
                                            dfVar.X = qo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(qo6.M0(2131751521, null), new pya(s1bVar, storyItem3));
                                            alertDialog$Builder.g(qo6.M0(2131752532, null), new oga((byte) 11));
                                            dfVar.show();
                                            dfVar.i();
                                            return;
                                        case 1:
                                            s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            s1bVar.I0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232123, qo6.M0(2131751521, null), new Runnable(this) {
                            public final s1b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                s1b s1bVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s1bVar.u1, s1bVar.getContext());
                                        String M0 = qo6.M0(2131751410, null);
                                        df dfVar = alertDialog$Builder.a;
                                        dfVar.V = M0;
                                        dfVar.X = qo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(qo6.M0(2131751521, null), new pya(s1bVar, storyItem3));
                                        alertDialog$Builder.g(qo6.M0(2131752532, null), new oga((byte) 11));
                                        dfVar.show();
                                        dfVar.i();
                                        return;
                                    case 1:
                                        s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        s1bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        s1bVar.I0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.S = true;
                        L.T = (byte) 3;
                        Point point = an.q;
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
                    if (vh7.E0(vh7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(vh7Var.i1(), vh7Var);
                    if (!vh7Var.s(null, false)) {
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
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        t7Var.setVisibility(i5);
                    }
                    t7 t7Var2 = this.k0;
                    if (t7Var2 != null) {
                        if (getClosestTab() != 8 && getClosestTab() != 13 && getClosestTab() != 14) {
                            i4 = 0;
                        } else {
                            i4 = 8;
                        }
                        t7Var2.setVisibility(i4);
                    }
                    p1(1, false);
                    AnimatorSet animatorSet = new AnimatorSet();
                    ArrayList arrayList2 = new ArrayList();
                    int i6 = 0;
                    while (true) {
                        ArrayList arrayList3 = this.E0;
                        if (i6 >= arrayList3.size()) {
                            break;
                        }
                        View view2 = (View) arrayList3.get(i6);
                        an.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i6++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof rxa) {
                        ((rxa) view).b(true, true);
                    } else if (view instanceof w1b) {
                        ((w1b) view).b(i, true, true);
                    } else if (view instanceof uxa) {
                        ((uxa) view).f(true, true);
                    } else if (view instanceof nxa) {
                        ((nxa) view).e(true, true);
                    } else if (view instanceof l13) {
                        ((l13) view).c(true, true);
                    } else if (view instanceof v1b) {
                        ((v1b) view).j(true, true);
                    }
                    if (!this.r1) {
                        r1(true);
                    }
                    P0(sparseArrayArr[0]);
                    I1();
                    return true;
                }
            }
        }
        return false;
    }

    public final void T1(int i, int i3) {
        float height;
        o0b o0bVar = this.b0[0];
        if (r0(o0bVar)) {
            xh5 xh5Var = o0bVar.O;
            wh5 wh5Var = xh5Var.b;
            oo9 oo9Var = xh5Var.a;
            if (xh5Var.e == 0 && xh5Var.c.g(i3) >= 0 && oo9Var.getWidth() > 0 && oo9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(oo9Var.getHeight(), wh5Var.I()));
                float height2 = oo9Var.getHeight() - oo9Var.getPaddingBottom();
                float width = oo9Var.getWidth() / 2.0f;
                if (height2 > max) {
                    height = (max + height2) / 2.0f;
                } else {
                    height = oo9Var.getHeight() / 2.0f;
                }
                if (wh5Var.w(height)) {
                    yh5 yh5Var = xh5Var.d;
                    if (yh5Var.e == 2) {
                        yh5Var.e = (byte) 3;
                        yh5Var.g = -1;
                        yh5Var.f = -1;
                    }
                    if (xh5Var.b(width, height)) {
                        xh5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (r0(o0bVar)) {
            o0bVar.s.x1(i3);
            o0bVar.h.e0();
            an.a4(o0bVar.h);
        }
    }

    public final int U(int i) {
        int i3;
        int Y = Y(i) + an.M(54.0f) + this.S1 + this.T1 + this.e2;
        int i4 = 0;
        if (i == 9) {
            i3 = an.M(64.0f);
        } else {
            i3 = 0;
        }
        int i5 = Y + i3;
        if (i == 0 || m0(i)) {
            i4 = an.M(2.0f);
        }
        return i5 + i4;
    }

    public boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean U1(View view, View view2) {
        if (!s0()) {
            o0b[] o0bVarArr = this.b0;
            boolean z = false;
            o0b o0bVar = o0bVarArr[0];
            if (o0bVar != null) {
                boolean m0 = m0(o0bVar.y);
                int[] iArr = this.f1;
                int S = S(m0 ? 1 : 0, iArr[m0 ? 1 : 0], true);
                if (view != null && S == S(m0 ? 1 : 0, S, true)) {
                    view.setEnabled(false);
                    view.animate().alpha(0.5f).start();
                }
                if (iArr[m0 ? 1 : 0] != S) {
                    if (view2 != null && !view2.isEnabled()) {
                        view2.setEnabled(true);
                        view2.animate().alpha(1.0f).start();
                    }
                    if (!m0) {
                        pxa.C(S);
                    } else if (X(o0bVarArr[0].y) >= 5 || z0(o0bVarArr[0].y)) {
                        pxa.G(S);
                    }
                    T1(m0 ? 1 : 0, S);
                }
                if (S != S(m0 ? 1 : 0, S, true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            return null;
        }
        return null;
    }

    public final float V(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[1];
        if (o0bVar != null && h0(o0bVar.y)) {
            f2 = 0.0f + f;
        }
        o0b o0bVar2 = o0bVarArr[0];
        if (o0bVar2 != null && h0(o0bVar2.y)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void V0(float f) {
        o0b o0bVar;
        int i;
        int i3;
        o0b o0bVar2;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        o0b[] o0bVarArr = this.b0;
        if (i4 != 0 || o0bVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                o0bVarArr[0].setTranslationX((-f) * o0bVar2.getMeasuredWidth());
                o0bVarArr[1].setTranslationX(o0bVarArr[0].getMeasuredWidth() - (o0bVarArr[0].getMeasuredWidth() * f));
            } else {
                o0bVarArr[0].setTranslationX(o0bVar.getMeasuredWidth() * f);
                o0bVarArr[1].setTranslationX((o0bVarArr[0].getMeasuredWidth() * f) - o0bVarArr[0].getMeasuredWidth());
            }
            Z0(getTabProgress());
            float V = V(f);
            this.g0 = V;
            int i5 = 4;
            if (V != 0.0f && q() && !n0()) {
                i = 0;
            } else {
                i = 4;
            }
            this.i0.setVisibility(i);
            t7 t7Var = this.e0;
            if (t7Var != null && !q()) {
                if (y0()) {
                    i3 = 8;
                } else {
                    i3 = 4;
                }
                setSearchItemVisibility(i3);
                this.f0 = 0.0f;
            } else {
                this.f0 = W(f);
                Q1();
            }
            L1(false);
            if (i4 == 0) {
                o0b o0bVar3 = o0bVarArr[0];
                o0bVarArr[0] = o0bVarArr[1];
                o0bVarArr[1] = o0bVar3;
                o0bVar3.setVisibility(8);
                if (t7Var != null && this.o0 == 2) {
                    if (y0()) {
                        i5 = 8;
                    }
                    setSearchItemVisibility(i5);
                }
                this.o0 = (byte) 0;
                v1();
            }
        }
    }

    public final Boolean V1(View view, View view2) {
        if (!s0()) {
            o0b[] o0bVarArr = this.b0;
            boolean z = false;
            o0b o0bVar = o0bVarArr[0];
            if (o0bVar != null) {
                if (!this.d1 || !m0(o0bVar.y)) {
                    boolean m0 = m0(o0bVarArr[0].y);
                    int[] iArr = this.f1;
                    int S = S(m0 ? 1 : 0, iArr[m0 ? 1 : 0], false);
                    if (view2 != null && S == S(m0 ? 1 : 0, S, false)) {
                        view2.setEnabled(false);
                        view2.animate().alpha(0.5f).start();
                    }
                    if (iArr[m0 ? 1 : 0] != S) {
                        if (view != null && !view.isEnabled()) {
                            view.setEnabled(true);
                            view.animate().alpha(1.0f).start();
                        }
                        if (!m0) {
                            pxa.C(S);
                        } else if (X(o0bVarArr[0].y) >= 5 || z0(o0bVarArr[0].y)) {
                            pxa.G(S);
                        }
                        T1(m0 ? 1 : 0, S);
                    }
                    if (S != S(m0 ? 1 : 0, S, false)) {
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

    public final float W(float f) {
        float f2 = 0.0f;
        if (n0()) {
            return 0.0f;
        }
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[1];
        if (o0bVar != null && v0(o0bVar.y) && o0bVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        o0b o0bVar2 = o0bVarArr[0];
        if (o0bVar2 != null && v0(o0bVar2.y) && o0bVarArr[0].y != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final int X(int i) {
        p1b B1;
        fpb fpbVar;
        if (m0(i) && (B1 = B1(i)) != null && (fpbVar = B1.s) != null) {
            return fpbVar.g();
        }
        return 0;
    }

    public final int Y(int i) {
        float f;
        xya xyaVar = this.P;
        if (xyaVar != null && (z0(i) || i == 8)) {
            f = xyaVar.getVisibilityFactor() * an.M(40.0f);
        } else {
            f = 0.0f;
        }
        return (int) f;
    }

    public void Y0() {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        if (!y0() && !n0()) {
            z = false;
        } else {
            z = true;
        }
        n1b n1bVar = this.T.x;
        if (n1bVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            n1bVar.b(z4);
        }
        n1b n1bVar2 = this.S.x;
        if (n1bVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            n1bVar2.b(z3);
        }
        for (r1b r1bVar : this.b2.values()) {
            q1b q1bVar = r1bVar.c;
            if (q1bVar.s != null) {
                n1b n1bVar3 = q1bVar.x;
                if (z && getClosestTab() == r1bVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                n1bVar3.b(z2);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            nza nzaVar = this.A0;
            if (nzaVar != null && nzaVar.a() && getSelectedTab() == 11) {
                i = 2131745430;
            } else {
                i = 2131745398;
            }
            t7Var.setSearchFieldHint(qo6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public void Z0(float f) {
        Q0();
    }

    public final void a1(int i, long j, e eVar) {
        new pka(eVar, j, this.f1[1], new c18(this, j, i, (byte) 2)).show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.ui));
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.si));
        hashSet.add(Integer.valueOf(ord.ti));
        hashSet.add(Integer.valueOf(ord.E6));
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.kj));
        hashSet.add(Integer.valueOf(ord.ri));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.T8));
        hashSet.add(Integer.valueOf(ord.R8));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.di));
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.r7));
        hashSet.add(Integer.valueOf(ord.n7));
        hashSet.add(Integer.valueOf(ord.q7));
        hashSet.add(Integer.valueOf(ord.Vd));
        hashSet.add(Integer.valueOf(ord.hd));
    }

    public final float b0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i3 >= o0bVarArr.length) {
                break;
            }
            o0b o0bVar = o0bVarArr[i3];
            if (o0bVar != null) {
                int i5 = o0bVar.y;
                if ((z && i == 8 && z0(i5)) || i5 == i) {
                    i4++;
                    width = o0bVarArr[i3].getTranslationX();
                }
            }
            i3++;
        }
        if (i4 == 2) {
            return 0.0f;
        }
        return width;
    }

    public final void b1(int i, long j, e eVar) {
        dl.s0(eVar, qo6.M0(2131751521, null), an.X2(qo6.a0(null, null, 2131744248, getStoriesController().v(i, j))), qo6.M0(2131751521, null), true, new b12(this, j, i, (byte) 6));
    }

    public final float c0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i3 < o0bVarArr.length) {
                o0b o0bVar = o0bVarArr[i3];
                if (o0bVar != null) {
                    int i4 = o0bVar.y;
                    if ((z && i == 8 && z0(i4)) || i4 == i) {
                        f = (1.0f - Math.abs(o0bVarArr[i3].getTranslationX() / getWidth())) + f;
                    }
                }
                i3++;
            } else {
                return f;
            }
        }
    }

    public final void c1(int i, long j, e eVar) {
        String v = getStoriesController().v(i, j);
        Context context = eVar.getContext();
        krd resourceProvider = eVar.getResourceProvider();
        fh fhVar = new fh(this, j, i, (byte) 6);
        Pattern pattern = dl.a;
        dl.O(context, eVar, qo6.M0(2131744235, null), qo6.M0(2131744234, null), qo6.M0(2131744233, null), v, 12, qo6.M0(2131745842, null), resourceProvider, fhVar);
    }

    public final int d0(int i) {
        krd krdVar = this.u1;
        if (krdVar != null) {
            return krdVar.h(i);
        }
        return ord.v0(null, i, false);
    }

    public final void d1(int i, boolean z) {
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr[0].y == i) {
            return;
        }
        o0b o0bVar = o0bVarArr[1];
        o0bVar.y = i;
        o0bVar.setVisibility(0);
        j0();
        D1(true);
        this.a1 = z;
        Y0();
        m(!v0(i));
        L1(true);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1b.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        pza pzaVar = this.z0;
        if (pzaVar != null) {
            canvas.save();
            canvas.translate(pzaVar.getX(), pzaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        mza mzaVar = this.I0;
        if (mzaVar != null) {
            int i = mzaVar.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(mzaVar.getX(), mzaVar.getY());
                mzaVar.setDrawOverlay(true);
                mzaVar.draw(canvas);
                mzaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof o0b) && this.V1 < this.T1) {
            canvas.save();
            canvas.clipRect(0, -this.V1, getWidth(), getHeight() + this.U1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.I0 && this.G0 == null) {
            canvas.save();
            o0b[] o0bVarArr = this.b0;
            float top = o0bVarArr[0].getTop();
            xya xyaVar = this.P;
            if (xyaVar != null && ((i = o0bVarArr[0].y) == 8 || z0(i))) {
                top -= xyaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + an.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final void e1(String str) {
        boolean I3 = an.I3(str);
        e eVar = this.k1;
        if (I3) {
            dl.n0(eVar, str, true, true);
        } else {
            g31.u(eVar.getParentActivity(), str);
        }
    }

    public final void f(View view) {
        o0b[] o0bVarArr = this.b0;
        addView(view, Math.max(indexOfChild(o0bVarArr[0]), indexOfChild(o0bVarArr[1])) + 1, tzg.e(-1, 0, 48));
        view.getLayoutParams().height = 0;
    }

    public final boolean f0() {
        if (this.k1.getConnectionsManager().getConnectionState() == 3) {
            return true;
        }
        return false;
    }

    public int f1() {
        return -1;
    }

    public final SpannableStringBuilder g() {
        if (this.N1 == null) {
            this.N1 = new SpannableStringBuilder();
            boolean o0 = o0();
            SpannableStringBuilder spannableStringBuilder = this.N1;
            if (o0) {
                spannableStringBuilder.append((CharSequence) qo6.M0(2131746266, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new hr2(2131231152, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) qo6.M0(2131744262, null));
            }
        }
        return this.N1;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        vh7 vh7Var;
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
                if (num.intValue() > 0 && (vh7Var = (vh7) sparseArrayArr[i].get(num.intValue())) != null && (message = vh7Var.k) != null && message.noforwards) {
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

    public final void g1(ArrayList arrayList, boolean z) {
        boolean z2;
        boolean z3;
        c0b c0bVar = this.S;
        if (c0bVar != null && c0bVar.s != null) {
            e eVar = this.k1;
            if (z && arrayList.size() > eVar.getMessagesController().r4.G2.f()) {
                w50.w(qo6.G(eVar.getMessagesController().r4.G2.f(), "StoriesPinLimit", new Object[0]), x51.b0(eVar), 2131623982, 36);
                return;
            }
            fpb fpbVar = c0bVar.s;
            int i = fpbVar.c;
            ArrayList arrayList2 = fpbVar.g;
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
            if (arrayList3.size() > kq7.w1(i).r4.G2.f()) {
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
                    fpbVar.d(true);
                    ejd ejdVar = new ejd();
                    ejdVar.id.addAll(arrayList2);
                    ejdVar.peer = kq7.w1(i).n1(fpbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(ejdVar, new cj2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                w50.w(qo6.G(eVar.getMessagesController().r4.G2.f(), "StoriesPinLimit", new Object[0]), x51.b0(eVar), 2131623982, 36);
            } else if (z) {
                x51.b0(eVar).I(2131624071, an.X2(qo6.G(arrayList.size(), "StoriesPinned", new Object[0])), qo6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                w50.w(qo6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), x51.b0(eVar), 2131624077, 36);
            }
        }
    }

    public SparseArray<vh7> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        o0b o0bVar;
        o0b o0bVar2;
        boolean z;
        boolean z2;
        fpb fpbVar;
        fpb fpbVar2;
        float f = 1.0f;
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr != null && (o0bVar = o0bVarArr[0]) != null && (o0bVar2 = o0bVarArr[1]) != null && o0bVar.r != null && o0bVar2.r != null) {
            int i = o0bVar.y;
            int i3 = o0bVar2.y;
            if (!z0(i) && i != 8) {
                z = false;
            } else {
                z = true;
            }
            if (!z0(i3) && i3 != 8) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z || z2) {
                float visibilityFactor = 1.0f - o0bVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - o0bVarArr[1].r.getVisibilityFactor();
                p1b B1 = B1(o0bVarArr[0].y);
                if (i == 8 || (B1 != null && (fpbVar2 = B1.s) != null && fpbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                p1b B12 = B1(i3);
                if (i3 != 8 && (B12 == null || (fpbVar = B12.s) == null || fpbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return an.V1(visibilityFactor, f, Math.abs(o0bVarArr[0].getTranslationX() / o0bVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[1];
        if (o0bVar != null && o0bVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return o0bVarArr[1].y;
            }
            if (Math.abs(o0bVarArr[1].getTranslationX()) < o0bVarArr[1].getMeasuredWidth() / 2.0f) {
                return o0bVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public oo9 getCurrentListView() {
        a0b a0bVar;
        o0b o0bVar = this.b0[0];
        int i = o0bVar.y;
        if (i == 13) {
            return this.N.getCurrentListView();
        }
        if (i == 14) {
            return this.O.getCurrentListView();
        }
        if (i == 12 && (a0bVar = this.M) != null) {
            return a0bVar.a.E0;
        }
        return o0bVar.h;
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

    public tj9 getSearchOptionsItem() {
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
        xya xyaVar = this.P;
        if (xyaVar != null && currentTabId == 8) {
            int currentAlbumId = xyaVar.getCurrentAlbumId();
            if (currentAlbumId == 0) {
                return 8;
            }
            if (currentAlbumId > 0) {
                return z1(currentAlbumId).a;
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
            o0b[] o0bVarArr = this.b0;
            if (i < o0bVarArr.length) {
                o0b o0bVar = o0bVarArr[i];
                if (o0bVar != null) {
                    f = ((1.0f - Math.abs(o0bVar.getTranslationX() / getWidth())) * o0bVar.y) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<ssd> getThemeDescriptions() {
        ArrayList<ssd> arrayList = new ArrayList<>();
        arrayList.add(new ssd(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.t6));
        int i = ord.t8;
        arrayList.add(new ssd(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new ssd(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new ssd(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = ord.s8;
        ImageView imageView = this.t0;
        arrayList.add(new ssd(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (rsd) null, i3));
        arrayList.add(new ssd(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (rsd) null, ord.pi));
        pza pzaVar = this.z0;
        arrayList.add(new ssd(pzaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.oi));
        arrayList.add(new ssd(pzaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.ni));
        arrayList.add(new ssd(pzaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.qi));
        mza mzaVar = this.I0;
        if (mzaVar != null) {
            arrayList.add(new ssd(mzaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rsd) null, ord.p7));
            arrayList.add(new ssd(mzaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rsd) null, ord.o7));
            arrayList.add(new ssd(mzaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rsd) null, ord.s7));
            arrayList.add(new ssd(mzaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (rsd) null, ord.u7));
        }
        final int i4 = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i4 < o0bVarArr.length) {
                rsd rsdVar = new rsd() {
                    @Override
                    public final void b() {
                        o0b[] o0bVarArr2 = s1b.this.b0;
                        int i5 = i4;
                        bza bzaVar = o0bVarArr2[i5].h;
                        if (bzaVar != null) {
                            int childCount = bzaVar.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                View childAt = o0bVarArr2[i5].h.getChildAt(i6);
                                if (childAt instanceof w1b) {
                                    w1b w1bVar = (w1b) childAt;
                                    for (int i7 = 0; i7 < 6; i7++) {
                                        w1bVar.a[i7].e.invalidate();
                                    }
                                } else if (childAt instanceof pc9) {
                                    ((pc9) childAt).u(0);
                                } else if (childAt instanceof jfe) {
                                    ((jfe) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new ssd(o0bVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
                arrayList.add(new ssd(o0bVarArr[i4].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.c6));
                arrayList.add(new ssd(o0bVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
                int i5 = ord.b6;
                arrayList.add(new ssd(o0bVarArr[i4].h, 0, new Class[]{vn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rsd) null, i5));
                arrayList.add(new ssd(o0bVarArr[i4].h, 0, new Class[]{jfe.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, rsdVar, ord.h6));
                arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.I7));
                arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.J7));
                arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.K7));
                arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.L7));
                arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.M7));
                arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.N7));
                arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.O7));
                int i6 = ord.c7;
                arrayList.add(new ssd(o0bVarArr[i4].h, 8192, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i6));
                int i7 = ord.e7;
                arrayList.add(new ssd(o0bVarArr[i4].h, 16384, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i7));
                arrayList.add(new ssd(o0bVarArr[i4].h, 8, new Class[]{rxa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rsd) null, ord.ij));
                arrayList.add(new ssd(o0bVarArr[i4].h, 0, new Class[]{vn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rsd) null, i5));
                arrayList.add(new ssd(o0bVarArr[i4].h, 8192, new Class[]{nxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i6));
                arrayList.add(new ssd(o0bVarArr[i4].h, 16384, new Class[]{nxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i7));
                arrayList.add(new ssd(o0bVarArr[i4].h, 8192, new Class[]{uxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i6));
                arrayList.add(new ssd(o0bVarArr[i4].h, 16384, new Class[]{uxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i7));
                arrayList.add(new ssd(o0bVarArr[i4].h, 8192, new Class[]{w1b.class}, (Paint) null, (Drawable[]) null, rsdVar, i6));
                arrayList.add(new ssd(o0bVarArr[i4].h, 16384, new Class[]{w1b.class}, (Paint) null, (Drawable[]) null, rsdVar, i7));
                arrayList.add(new ssd(o0bVarArr[i4].h, 0, new Class[]{l13.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (rsd) null, ord.ui));
                arrayList.add(new ssd(o0bVarArr[i4].h, 8192, new Class[]{l13.class}, (Paint) null, (Drawable[]) null, rsdVar, i6));
                arrayList.add(new ssd(o0bVarArr[i4].h, 16384, new Class[]{l13.class}, (Paint) null, (Drawable[]) null, rsdVar, i7));
                arrayList.add(new ssd(o0bVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (rsd) null, ord.V6));
                arrayList.add(new ssd(o0bVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A6));
                arrayList.add(new ssd(o0bVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.s6));
                i4++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(r0b r0bVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = zfe.p(kq7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)));
        } else {
            K = yg2.K(kq7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        qz6.w(sb, kq7.w1(eVar.getCurrentAccount()).S2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        r0bVar.a2(2131231770, new kta(this, sb2, eVar, (byte) 1), qo6.M0(2131744241, null), false, true);
    }

    public final boolean h0(int i) {
        if (i != 0) {
            if (((i != 8 && !z0(i)) || !TextUtils.isEmpty(getStoriesHashtag())) && i != 9 && i != 11 && i != 13) {
                if (i != 14 || this.O == null) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean h1(MotionEvent motionEvent, boolean z) {
        int i;
        o0b o0bVar;
        tya tyaVar;
        int i3;
        int i4;
        int closestTab = getClosestTab();
        pza pzaVar = this.z0;
        SparseIntArray sparseIntArray = pzaVar.S;
        int i5 = pzaVar.n;
        int i6 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i7 = sparseIntArray.get(i5 + i, -1);
        xya xyaVar = this.P;
        if (xyaVar != null) {
            if (!z0(closestTab) && closestTab != 8) {
                if (z0(i7) || i7 == 8) {
                    i6 = xyaVar.getCurrentAlbumId();
                }
            } else {
                epe epeVar = xyaVar.b;
                SparseIntArray sparseIntArray2 = epeVar.f0;
                int i8 = epeVar.J;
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
                i7 = z1(i6).a;
            }
        }
        if (i7 >= 0) {
            if (this.e0 != null && !q()) {
                if (y0()) {
                    i3 = 8;
                } else {
                    i3 = 4;
                }
                setSearchItemVisibility(i3);
                this.f0 = 0.0f;
            } else {
                this.f0 = W(0.0f);
                P1(0.0f);
            }
            if ((!this.M0 || getSelectedTab() != 11) && (!p() || !this.r1 || (getClosestTab() != 8 && !z0(getClosestTab())))) {
                o0b[] o0bVarArr = this.b0;
                o0b o0bVar2 = o0bVarArr[0];
                if (o0bVar2 != null && o0bVar2.y == 13 && (tyaVar = this.N) != null) {
                    ot0 ot0Var = tyaVar.n;
                    if (!z) {
                    }
                }
                o0b o0bVar3 = o0bVarArr[0];
                uya uyaVar = this.O;
                if (o0bVar3 != null && o0bVar3.y == 14 && uyaVar != null) {
                    ot0 ot0Var2 = uyaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (o0bVar = o0bVarArr[0]) == null || o0bVar.y != 13) && ((uyaVar == null || !uyaVar.h()) && (xyaVar == null || !xyaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    pzaVar.setEnabled(false);
                    o0b o0bVar4 = o0bVarArr[1];
                    o0bVar4.y = i7;
                    o0bVar4.setVisibility(0);
                    this.a1 = z;
                    D1(true);
                    if (z) {
                        o0bVarArr[1].setTranslationX(o0bVarArr[0].getMeasuredWidth());
                    } else {
                        o0bVarArr[1].setTranslationX(-o0bVarArr[0].getMeasuredWidth());
                    }
                    Z0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void i(r0b r0bVar) {
        float f;
        final View[] viewArr = {r0bVar.a2(2131232453, new Runnable(this) {
            public final s1b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                s1b s1bVar = this.b;
                switch (b) {
                    case 0:
                        s1bVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        s1bVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, qo6.M0(2131748289, null), false, false), r0bVar.a2(2131232454, new Runnable(this) {
            public final s1b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                s1b s1bVar = this.b;
                switch (b) {
                    case 0:
                        s1bVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        s1bVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, qo6.M0(2131748288, null), false, false)};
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

    public final boolean i0() {
        ArrayList arrayList;
        uya uyaVar = this.O;
        if (uyaVar != null && uyaVar.h()) {
            return uyaVar.g();
        }
        xya xyaVar = this.P;
        if (xyaVar != null && xyaVar.f) {
            if (!xyaVar.a()) {
                p1b reorderingAlbumAdapter = getReorderingAlbumAdapter();
                if (reorderingAlbumAdapter != null && (arrayList = this.y1) != null && !arrayList.equals(reorderingAlbumAdapter.P())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void j(bza bzaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = bzaVar.getChildCount();
        it4 it4Var = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = bzaVar.getChildAt(i3);
            if (childAt instanceof it4) {
                it4Var = childAt;
            }
        }
        if (it4Var != null) {
            bzaVar.removeView(it4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new uza(this, bzaVar, sparseBooleanArray, it4Var, i));
    }

    public final void j0() {
        an.r(this.D0);
        zn1 zn1Var = this.B0;
        if (zn1Var.getTag() == null) {
            return;
        }
        zn1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(zn1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(zn1Var, View.TRANSLATION_Y, (-an.M(48.0f)) + this.F0));
        this.C0.setInterpolator(d93.g);
        this.C0.addListener(new rza(this, (byte) 0));
        this.C0.start();
    }

    public final void j1(to9 to9Var) {
        if (to9Var instanceof m1b) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (to9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            b1b b1bVar = this.y;
            if (to9Var == b1bVar) {
                b1bVar.r = null;
            }
        }
    }

    @Override
    public final void k(vl3 vl3Var) {
        int i;
        e eVar = this.k1;
        if (eVar != null && eVar.getMessagesController().S1().J(vl3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            ewb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = vl3Var.getDialogId();
            vpb a = vpb.a((oo9) vl3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                i = an.M(68.0f);
            } else {
                i = 0;
            }
            a.s += i;
            orCreateStoryViewer.H(context, dialogId, a);
        }
    }

    public boolean k0() {
        return false;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public boolean l0() {
        return !(this instanceof tq5);
    }

    public final void l1(int i) {
        pza pzaVar;
        if (!this.C1 && (pzaVar = this.z0) != null) {
            this.R0 = true;
            pzaVar.h(null, i, pzaVar.T.get(i));
        }
    }

    public final void m(boolean z) {
        int i;
        tj9 tj9Var = this.j0;
        if (tj9Var != null && this.M1 != z) {
            this.M1 = z;
            if (!z && tj9Var.getAnimatedDrawable().e0 < 20) {
                tj9Var.getAnimatedDrawable().L(0);
            } else {
                qj9 animatedDrawable = tj9Var.getAnimatedDrawable();
                if (this.M1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            tj9Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(float f, int i) {
        int i3;
        pza pzaVar = this.z0;
        if (pzaVar != null) {
            if (z0(i)) {
                i3 = 8;
            } else {
                i3 = i;
            }
            pzaVar.j(f, i3);
        }
        xya xyaVar = this.P;
        if (xyaVar != null) {
            epe epeVar = xyaVar.b;
            if (z0(i)) {
                epeVar.h(f, y1(i));
            } else if (i == 8) {
                epeVar.h(f, 0);
            }
        }
    }

    public final void n() {
        int i = this.S1;
        int i3 = this.e2;
        q1((an.M(6.666f) + i) - m2, this.G0);
        int i4 = i + i3;
        q1(i4, this.z0);
        q1(i4, this.s0);
        q1(an.M(52.0f) + i + i3, this.B0);
        q1(an.M(4.0f) + i + i3, this.A0);
        q1(an.M(48.0f) + i + i3, this.P);
        if (this.a2 != i3) {
            this.a2 = i3;
            Runnable runnable = this.Z1;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public boolean n0() {
        return false;
    }

    public final void n1(ArrayList arrayList, TLRPC.ChatFull chatFull) {
        int i = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i < o0bVarArr.length) {
                o0b o0bVar = o0bVarArr[i];
                if (o0bVar.y != 7 || o0bVar.h.getAdapter() == null || o0bVarArr[i].h.getAdapter().b() == 0 || this.k1.getMessagesController().S1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.d == 0) {
                    g0b g0bVar = this.Q;
                    g0bVar.d = chatFull;
                    g0bVar.e = arrayList;
                }
                S1(true);
                for (int i3 = 0; i3 < o0bVarArr.length; i3++) {
                    o0b o0bVar2 = o0bVarArr[i3];
                    if (o0bVar2.y == 7 && o0bVar2.h.getAdapter() != null) {
                        an.t2(o0bVarArr[i3].h);
                    }
                }
                return;
            }
        }
    }

    public final boolean o0() {
        TLRPC.User b2;
        long j = this.c1;
        if (j > 0 && (b2 = kq7.w1(this.k1.getCurrentAccount()).b2(Long.valueOf(j))) != null && b2.bot) {
            return true;
        }
        return false;
    }

    public final void o1(int i, int i3, int i4, int i5) {
        o0b[] o0bVarArr;
        boolean z;
        boolean z2;
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        uya uyaVar = this.O;
        if (uyaVar != null) {
            if (uyaVar.Q != i3 || uyaVar.R != i4) {
                uyaVar.Q = i3;
                uyaVar.R = i4;
                if (i3 == 0 && i4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                uyaVar.setClipChildren(z);
                ot0 ot0Var = uyaVar.h;
                if (i3 == 0 && i4 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ot0Var.setClipChildren(z2);
                uyaVar.q();
            }
            J1();
        }
        for (o0b o0bVar : this.b0) {
            if (o0bVar != null) {
                o0bVar.setClipChildren(false);
                M1(o0bVar);
                setPageOverscan(o0bVar.h);
                int paddingTop = o0bVar.h.getPaddingTop();
                bza bzaVar = o0bVar.h;
                int paddingLeft = bzaVar.getPaddingLeft();
                bza bzaVar2 = o0bVar.h;
                int U = U(o0bVar.y);
                bzaVar2.k3 = U;
                int paddingRight = o0bVar.h.getPaddingRight();
                bza bzaVar3 = o0bVar.h;
                int T = T(y0());
                bzaVar3.l3 = T;
                bzaVar.setPadding(paddingLeft, U, paddingRight, T);
                int paddingTop2 = paddingTop - o0bVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    an.K(o0bVar.h, new bya(o0bVar, paddingTop2, (byte) 1));
                }
                o0bVar.r.setPadding(0, i, 0, i5);
                a0b a0bVar = this.M;
                if (a0bVar != null && a0bVar.getParent() == o0bVar) {
                    q1(an.M(56.0f) + i, a0bVar);
                }
                tya tyaVar = this.N;
                if (tyaVar != null && tyaVar.getParent() == o0bVar) {
                    q1(i, tyaVar);
                }
            }
        }
        setClipChildren(false);
        requestLayout();
        invalidate();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i < o0bVarArr.length) {
                bza bzaVar = o0bVarArr[i].h;
                if (bzaVar != null) {
                    bzaVar.getViewTreeObserver().addOnPreDrawListener(new vza(this, i, (byte) 0));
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
        s1b s1bVar;
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i);
        i0b i0bVar = this.s1;
        int i7 = 0;
        if (i0bVar.d() != null) {
            i4 = i0bVar.d().getHeight();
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
                if (childAt instanceof o0b) {
                    s1bVar = this;
                    i5 = i;
                    s1bVar.measureChildWithMargins(childAt, i5, 0, View.MeasureSpec.makeMeasureSpec(i4, 1073741824), 0);
                    bza bzaVar = ((o0b) childAt).h;
                    bzaVar.setPadding(bzaVar.getPaddingLeft(), bzaVar.i3, bzaVar.getPaddingRight(), bzaVar.j3);
                } else {
                    s1bVar = this;
                    i5 = i;
                    i6 = i3;
                    s1bVar.measureChildWithMargins(childAt, i5, 0, i6, 0);
                    i7++;
                    this = s1bVar;
                    i = i5;
                    i3 = i6;
                }
            } else {
                s1bVar = this;
                i5 = i;
            }
            i6 = i3;
            i7++;
            this = s1bVar;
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
            if (eVar.getParentLayout() != null && !((ActionBarLayout) eVar.getParentLayout()).i() && !D() && !s0()) {
                if (motionEvent != null) {
                    VelocityTracker velocityTracker = this.q1;
                    if (velocityTracker == null) {
                        velocityTracker = VelocityTracker.obtain();
                        this.q1 = velocityTracker;
                    }
                    velocityTracker.addMovement(motionEvent);
                    ns5 ns5Var = this.t1;
                    if (ns5Var != null) {
                        ns5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.m1 && !this.n1) {
                    if (motionEvent.getY() >= an.M(90.0f) + this.S1) {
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
                    o0b[] o0bVarArr = this.b0;
                    if (z3 && (!this.a1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!h1(motionEvent, z)) {
                            this.n1 = true;
                            this.m1 = false;
                            o0bVarArr[0].setTranslationX(0.0f);
                            o0b o0bVar = o0bVarArr[1];
                            if (this.a1) {
                                i3 = o0bVarArr[0].getMeasuredWidth();
                            } else {
                                i3 = -o0bVarArr[0].getMeasuredWidth();
                            }
                            o0bVar.setTranslationX(i3);
                            m1(0.0f, o0bVarArr[1].y);
                            Z0(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= an.d1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            h1(motionEvent, z2);
                        }
                    } else if (this.m1) {
                        o0bVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            o0bVarArr[1].setTranslationX(o0bVarArr[0].getMeasuredWidth() + x);
                        } else {
                            o0bVarArr[1].setTranslationX(x - o0bVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / o0bVarArr[0].getMeasuredWidth();
                        if (!q()) {
                            this.f0 = 0.0f;
                        } else {
                            this.f0 = W(abs2);
                            P1(abs2);
                            float V = V(abs2);
                            this.g0 = V;
                            if (V != 0.0f && q() && !n0()) {
                                i = 0;
                            } else {
                                i = 4;
                            }
                            this.i0.setVisibility(i);
                        }
                        L1(false);
                        m1(abs2, o0bVarArr[1].y);
                        Z0(getTabProgress());
                        Y0();
                    }
                } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.l1 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                    x1(motionEvent);
                }
                return this.m1;
            }
        }
        return false;
    }

    public final boolean p() {
        boolean o0 = o0();
        long j = this.c1;
        e eVar = this.k1;
        if (o0) {
            TLRPC.User b2 = kq7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j));
            if (b2 == null || !b2.bot || !b2.bot_can_edit) {
                return false;
            }
            return true;
        } else if (!y0()) {
            if (eVar == null || !eVar.getMessagesController().S1().g(j)) {
                return false;
            }
            return true;
        } else {
            return true;
        }
    }

    public final boolean p0() {
        e eVar;
        if (this.W0 != null && (eVar = this.k1) != null) {
            return yg2.V(eVar.getMessagesController().O0(Long.valueOf(this.W0.id)));
        }
        return false;
    }

    public final void p1(int i, boolean z) {
        this.r0.a(i, z);
        n4b n4bVar = this.f;
        if (n4bVar != null) {
            n4bVar.Z(i, z);
        }
    }

    public boolean q() {
        return !(this instanceof tq5);
    }

    public final boolean q0() {
        if (!u0()) {
            int closestTab = getClosestTab();
            if (p() && this.r1) {
                if (closestTab == 8 || closestTab == 13 || z0(closestTab)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public void r1(boolean z) {
        float f;
        if (this.r1 != z) {
            this.r1 = z;
            W0();
            n4b n4bVar = this.f;
            if (n4bVar != null) {
                if (z) {
                    R1();
                    n4bVar.h0();
                } else {
                    n4bVar.L();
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
            this.E1.addListener(new sza((byte) 0, this, z));
            this.E1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean s() {
        o0b o0bVar;
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr != null && (o0bVar = o0bVarArr[0]) != null) {
            boolean m0 = m0(o0bVar.y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0() {
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr == null) {
            return false;
        }
        for (o0b o0bVar : o0bVarArr) {
            if (o0bVar != null && o0bVar.e()) {
                return true;
            }
        }
        return false;
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        boolean z;
        int i;
        TLRPC.ChatFull chatFull2 = this.W0;
        if (chatFull2 != null && chatFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.W0 = chatFull;
        if (chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.V0 == 0) {
                this.V0 = -j;
                int i3 = 0;
                while (true) {
                    h1b[] h1bVarArr = this.i1;
                    if (i3 >= h1bVarArr.length) {
                        break;
                    }
                    if (h1bVarArr[i3].b[1].size() == 0) {
                        h1b h1bVar = h1bVarArr[i3];
                        h1bVar.j[1] = this.W0.migrated_from_max_id;
                        h1bVar.i[1] = false;
                    }
                    i3++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.W0;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            pza pzaVar = this.z0;
            if (pzaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                pzaVar.setInitialTabId(i);
            }
            S1(true);
            D1(false);
        }
    }

    public void setCommonGroupsCount(int i) {
        if (this.d == 0) {
            this.O0[6] = i;
        }
        S1(true);
        z();
    }

    public void setForwardRestrictedHint(ns5 ns5Var) {
        this.t1 = ns5Var;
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
        S1(true);
        z();
        if (this.Q0 != -1) {
            int[] iArr3 = this.j1.a;
            if (iArr3[0] >= 0 && iArr3[1] >= 0) {
                pza pzaVar = this.z0;
                int currentTabId = pzaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && p0() && currentTabId != pzaVar.getFirstTabId()) {
                    int firstTabId = pzaVar.getFirstTabId();
                    pzaVar.setInitialTabId(firstTabId);
                    this.b0[0].y = firstTabId;
                    D1(false);
                }
                this.Q0 = -1;
            }
        }
        if (iArr2[0] >= 0) {
            M0(false);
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
            o0b[] o0bVarArr = this.b0;
            if (i7 >= o0bVarArr.length) {
                break;
            }
            o0bVarArr[i7].setTranslationY(this.B1);
            i7++;
        }
        cq3 cq3Var = this.G0;
        if (cq3Var != null) {
            if (cq3Var != null) {
                cq3Var.setTranslationY(this.B1);
            }
        } else {
            mza mzaVar = this.I0;
            if (mzaVar != null) {
                mzaVar.setTranslationY(an.M(48.0f) + i3);
            }
        }
        this.F0 = i3;
        zn1 zn1Var = this.B0;
        if (zn1Var.getTag() == null) {
            i6 = -an.M(48.0f);
        }
        zn1Var.setTranslationY(i6 + this.F0);
    }

    public void setPagesGlassEngine(ea5 ea5Var) {
        o0b[] o0bVarArr;
        this.W1 = ea5Var;
        uya uyaVar = this.O;
        if (uyaVar != null) {
            uyaVar.setGlassEngine(ea5Var);
        }
        for (o0b o0bVar : this.b0) {
            if (o0bVar != null) {
                o0bVar.h.setCaptureSectionsDecoratorAllowed(true);
                ea5Var.b(o0bVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            o0b[] o0bVarArr = this.b0;
            if (o0bVarArr != null) {
                for (o0b o0bVar : o0bVarArr) {
                    if (o0bVar != null) {
                        bza bzaVar = o0bVar.h;
                        int paddingLeft = bzaVar.getPaddingLeft();
                        bza bzaVar2 = o0bVar.h;
                        int i3 = bzaVar2.i3;
                        int paddingRight = bzaVar2.getPaddingRight();
                        bza bzaVar3 = o0bVar.h;
                        int T = T(y0());
                        bzaVar3.l3 = T;
                        bzaVar.setPadding(paddingLeft, i3, paddingRight, T);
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
                o0b[] o0bVarArr = this.b0;
                if (i < o0bVarArr.length) {
                    H1(o0bVarArr[i], true);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUserInfo(TLRPC.UserFull userFull) {
        boolean z;
        TLRPC.UserFull userFull2 = this.X0;
        if (userFull2 != null && userFull2.stories_pinned_available) {
            z = true;
        } else {
            z = false;
        }
        this.X0 = userFull;
        S1(true);
        if (userFull != null && z != userFull.stories_pinned_available) {
            l1(8);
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
            o0b[] o0bVarArr = this.b0;
            if (i4 >= o0bVarArr.length) {
                break;
            }
            lza lzaVar = o0bVarArr[i4].r;
            int measuredHeight = getMeasuredHeight();
            o0b o0bVar = o0bVarArr[i4];
            lza lzaVar2 = o0bVar.r;
            int i5 = o0bVar.y;
            if (i5 != 8 && !z0(i5)) {
                z = false;
            } else {
                z = true;
            }
            int M2 = an.M(48.0f) + this.S1;
            if (z) {
                i3 = an.M(42.0f);
            } else {
                i3 = 0;
            }
            int M3 = an.M(12.0f) + M2 + i3;
            if (lzaVar2.a.getMeasuredHeight() > 0) {
                M = lzaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = an.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, an.M(30.0f) + (((M3 << 1) + M) - (lzaVar2.getPaddingTop() - lzaVar2.getPaddingBottom()))))) / 2.0f;
            lzaVar.setTranslationY(f2);
            o0bVarArr[i4].n.setTranslationY(-f2);
            i4++;
        }
        tya tyaVar = this.N;
        if (tyaVar != null) {
            tyaVar.setVisibleHeight(i);
        }
        uya uyaVar = this.O;
        if (uyaVar != null) {
            uyaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        o0b o0bVar;
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr != null && (o0bVar = o0bVarArr[0]) != null && (!this.d1 || !m0(o0bVar.y))) {
            boolean m0 = m0(o0bVarArr[0].y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        o0b[] o0bVarArr = this.b0;
        o0b o0bVar = o0bVarArr[0];
        if (o0bVar == null || o0bVar.h.getFastScroll() == null || !o0bVarArr[0].h.getFastScroll().n) {
            return false;
        }
        return true;
    }

    public final void t1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1b.t1(int, boolean):void");
    }

    public final boolean u0() {
        uya uyaVar = this.O;
        if (uyaVar == null || !uyaVar.h()) {
            xya xyaVar = this.P;
            if (xyaVar != null && xyaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void u1(int i) {
        int y1 = y1(getClosestTab());
        xya xyaVar = this.P;
        if (y1 != i) {
            if (xyaVar != null) {
                xyaVar.b.f(i, xyaVar.d.i(i));
                return;
            }
            return;
        }
        xyaVar.setReorderingAlbums(true);
        r1b z1 = z1(i);
        q1b q1bVar = z1.c;
        o0b Q = Q(z1.a);
        if (Q == null) {
            return;
        }
        bza bzaVar = Q.h;
        for (int i3 = 0; i3 < bzaVar.getChildCount(); i3++) {
            View childAt = bzaVar.getChildAt(i3);
            if (childAt instanceof v1b) {
                ((v1b) childAt).l(true, true);
            }
        }
        if (q1bVar != null) {
            if (!q1bVar.y) {
                q1bVar.y = true;
            }
            this.y1 = q1bVar.P();
        }
        L1(true);
    }

    @Override
    public final void updateColors() {
        o0b[] o0bVarArr;
        try {
            this.v1.a(d0(ord.X5));
            yf0 yf0Var = this.u0;
            if (yf0Var != null) {
                yf0Var.a(d0(ord.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(d0(ord.s8));
            }
            F1();
            invalidate();
            for (o0b o0bVar : this.b0) {
                if (o0bVar != null && o0bVar.P) {
                    o0bVar.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final boolean v0(int i) {
        if (i == 7) {
            return this.s1.f0();
        }
        if (!w0() && i != 0 && !m0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void v1() {
        int i = 0;
        while (true) {
            o0b[] o0bVarArr = this.b0;
            if (i < o0bVarArr.length) {
                int childCount = o0bVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = o0bVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof l13) {
                        ImageReceiver photoImage = ((l13) childAt).getPhotoImage();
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

    public final void w() {
        xh5 xh5Var;
        View[] viewPages;
        tya tyaVar = this.N;
        if (tyaVar != null && (viewPages = tyaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof yt0) {
                    ((yt0) view).h.c();
                }
            }
        }
        o0b[] o0bVarArr = this.b0;
        if (o0bVarArr != null) {
            for (o0b o0bVar : o0bVarArr) {
                if (o0bVar != null && (xh5Var = o0bVar.O) != null) {
                    xh5Var.c();
                }
            }
        }
    }

    public boolean w0() {
        if (TextUtils.isEmpty(getStoriesHashtag()) && getStoriesArea() == null) {
            return false;
        }
        return true;
    }

    public final void w1(boolean z) {
        boolean z2;
        r1b z1 = z1(y1(getClosestTab()));
        q1b q1bVar = z1.c;
        if (q1bVar != null && q1bVar.s != null) {
            ArrayList P = q1bVar.P();
            ArrayList arrayList = this.y1;
            if (arrayList != null && !arrayList.equals(P)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (this.y1 == null || z2) {
                    q1bVar.s.C(P, true);
                }
            } else if (z2) {
                q1bVar.s.C(this.y1, false);
                q1bVar.f();
            }
        }
        this.y1 = null;
        xya xyaVar = this.P;
        if (z) {
            xyaVar.setReorderingAlbums(false);
        } else {
            xyaVar.d(false, false);
        }
        o0b Q = Q(z1.a);
        if (Q != null) {
            bza bzaVar = Q.h;
            for (int i = 0; i < bzaVar.getChildCount(); i++) {
                View childAt = bzaVar.getChildAt(i);
                if (childAt instanceof v1b) {
                    ((v1b) childAt).l(false, true);
                }
            }
        }
        if (q1bVar != null && q1bVar.y) {
            q1bVar.y = false;
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        o0b[] o0bVarArr;
        oo9 oo9Var;
        tya tyaVar;
        a0b a0bVar;
        uya uyaVar;
        View[] viewPages;
        for (o0b o0bVar : this.b0) {
            if (o0bVar != null && o0bVar.getVisibility() == 0) {
                if (o0bVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (ipe.c(o0bVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        o0bVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (o0bVar.y == 14 && (uyaVar = this.O) != null && uyaVar.getParent() == o0bVar) {
                    for (View view : uyaVar.h.getViewPages()) {
                        if ((view instanceof kb9) && view.getVisibility() == 0) {
                            za zaVar = ((kb9) view).f;
                            rn0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    if (o0bVar.y == 12 && (a0bVar = this.M) != null && a0bVar.getParent() == o0bVar) {
                        oo9Var = a0bVar.a.E0;
                    } else if (o0bVar.y == 13 && (tyaVar = this.N) != null && tyaVar.getParent() == o0bVar) {
                        oo9Var = tyaVar.getCurrentListView();
                    } else {
                        oo9Var = o0bVar.h;
                    }
                    if (oo9Var != null && oo9Var.getVisibility() == 0) {
                        rn0.a(oo9Var, canvas, rectF, oo9Var, viewGroup);
                    }
                }
            }
        }
    }

    public boolean x0() {
        return false;
    }

    public final void x1(MotionEvent motionEvent) {
        float f;
        float f2;
        boolean z;
        float measuredWidth;
        o0b o0bVar;
        o0b o0bVar2;
        int measuredWidth2;
        o0b o0bVar3;
        o0b o0bVar4;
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
                    h1(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.m1) {
                o0b[] o0bVarArr = this.b0;
                float x = o0bVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                if (Math.abs(x) < o0bVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.b1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new fga(this, (byte) 11));
                boolean z3 = this.b1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(o0bVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(o0bVarArr[1], property, o0bVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(o0bVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(o0bVarArr[1], property, -o0bVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = o0bVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(o0bVarArr[0], property, -o0bVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(o0bVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(o0bVarArr[0], property, o0bVar.getMeasuredWidth()), ObjectAnimator.ofFloat(o0bVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (an.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.Y0.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.Y0.addListener(new rza(this, (byte) 1));
                this.Y0.start();
                this.Z0 = true;
                this.m1 = false;
                Y0();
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

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1b.y():void");
    }

    public boolean y0() {
        return false;
    }

    public final int y1(int i) {
        r1b A1 = A1(i);
        if (A1 == null) {
            return -1;
        }
        return A1.b;
    }

    public final void z() {
        int currentTabId;
        pza pzaVar = this.z0;
        if (!pzaVar.e(pzaVar.getCurrentTabId())) {
            int firstTabId = pzaVar.getFirstTabId();
            pzaVar.setInitialTabId(firstTabId);
            this.b0[0].y = firstTabId;
            D1(false);
            int[] iArr = this.j1.a;
            if (iArr[0] >= 0 && iArr[1] >= 0) {
                currentTabId = -1;
            } else {
                currentTabId = pzaVar.getCurrentTabId();
            }
            this.Q0 = currentTabId;
        }
    }

    public final r1b z1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        r1b r1bVar = (r1b) hashMap.get(valueOf);
        if (r1bVar == null) {
            r1b r1bVar2 = new r1b(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), r1bVar2);
            this.c2.put(Integer.valueOf(r1bVar2.a), Integer.valueOf(i));
            return r1bVar2;
        }
        return r1bVar;
    }

    public void Q0() {
    }

    public void W0() {
    }

    @Override
    public final void r() {
    }

    public void P0(SparseArray sparseArray) {
    }

    public void X0(boolean z) {
    }

    public int i1(int i) {
        return i;
    }

    @Override
    public final void o(vl3 vl3Var) {
    }

    @Override
    public final void u(vl3 vl3Var) {
    }

    @Override
    public final void v(vl3 vl3Var) {
    }
}
