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
import org.telegram.tlgen.TLMethod_messages_getSearchResultsPositions;
import org.telegram.tlgen.TLMethod_stories_deleteAlbum;
import org.telegram.tlgen.TLMethod_stories_togglePinnedToTop;
import org.telegram.tlgen.TLMethod_stories_updateAlbum;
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
public abstract class a2b extends FrameLayout implements e8c, f38, yl3, oo9 {
    public static final int[] i2 = {0, 1, 2, 4};
    public static final mm3 j2 = new mm3((byte) 3);
    public static final int[] k2 = {2, 3, 4, 5, 6, 9};
    public static final int l2 = cn.M(7.0f);
    public static final int m2 = cn.M(7.0f) + cn.M(14.0f);
    public final wza A0;
    public final y4b A1;
    public final fo1 B0;
    public int B1;
    public AnimatorSet C0;
    public boolean C1;
    public final hya D0;
    public int D1;
    public final ArrayList E0;
    public AnimatorSet E1;
    public float F0;
    public final SparseArray F1;
    public final jq3 G0;
    public long G1;
    public final r0b H;
    public final FrameLayout H0;
    public boolean H1;
    public final p0b I;
    public final vza I0;
    public int I1;
    public final n0b J;
    public final int J0;
    public final f0b J1;
    public final l1b K;
    public final Paint K0;
    public mpb K1;
    public final m1b L;
    public boolean L0;
    public float L1;
    public final i0b M;
    public boolean M0;
    public boolean M1;
    public final cza N;
    public pm9 N0;
    public SpannableStringBuilder N1;
    public final dza O;
    public final int[] O0;
    public int O1;
    public final gza P;
    public int P0;
    public ko0 P1;
    public final o0b Q;
    public int Q0;
    public no0 Q1;
    public final m76 R;
    public boolean R0;
    public boolean R1;
    public final k0b S;
    public final SparseArray[] S0;
    public int S1;
    public final m0b T;
    public int T0;
    public int T1;
    public final x0b U;
    public boolean U0;
    public int U1;
    public final x0b V;
    public long V0;
    public int V1;
    public final x0b W;
    public TLRPC.ChatFull W0;
    public ka5 W1;
    public TLRPC.UserFull X0;
    public float X1;
    public AnimatorSet Y0;
    public final RectF Y1;
    public boolean Z0;
    public Runnable Z1;
    public boolean a;
    public final u0b a0;
    public boolean a1;
    public int a2;
    public final pt4 b;
    public final w0b[] b0;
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
    public final v4b f;
    public float f0;
    public final int[] f1;
    public boolean f2;
    public float g0;
    public final nza g1;
    public int g2;
    public final c5b h;
    public final TextView h0;
    public float h1;
    public int h2;
    public final ImageView i0;
    public final p1b[] i1;
    public final yj9 j0;
    public final s1b j1;
    public final t7 k0;
    public final e k1;
    public final t7 l0;
    public int l1;
    public final t7 m0;
    public boolean m1;
    public final u1b n;
    public final t7 n0;
    public boolean n1;
    public byte o0;
    public int o1;
    public final Drawable p0;
    public int p1;
    public boolean q0;
    public VelocityTracker q1;
    public final o1b r;
    public final NumberTextView r0;
    public boolean r1;
    public final n1b s;
    public final LinearLayout s0;
    public final q0b s1;
    public final ImageView t0;
    public ws5 t1;
    public final ag0 u0;
    public final h8c u1;
    public final ArrayList v0;
    public final hb5 v1;
    public final n1b w;
    public final ArrayList w0;
    public final qra w1;
    public final n1b x;
    public final ArrayList x0;
    public boolean x1;
    public final j1b y;
    public final ArrayList y0;
    public ArrayList y1;
    public final yza z0;
    public s89 z1;

    public a2b(android.content.Context r43, long r44, defpackage.s1b r46, int r47, java.util.ArrayList r48, org.telegram.tgnet.TLRPC.ChatFull r49, org.telegram.tgnet.TLRPC.UserFull r50, int r51, int r52, org.telegram.ui.ActionBar.e r53, defpackage.q0b r54, int r55, defpackage.h8c r56, defpackage.ko0 r57) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2b.<init>(android.content.Context, long, s1b, int, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChatFull, org.telegram.tgnet.TLRPC$UserFull, int, int, org.telegram.ui.ActionBar.e, q0b, int, h8c, ko0):void");
    }

    public static xj G(int i, long j, h8c h8cVar, Context context) {
        xj xjVar = new xj(context, h8cVar);
        ImageView imageView = (ImageView) xjVar.d;
        TextView textView = (TextView) xjVar.c;
        if (i == 0) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747762, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747764, null));
            return xjVar;
        } else if (i == 1) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747723, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747724, null));
            return xjVar;
        } else if (i == 2) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747718, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747719, null));
            return xjVar;
        } else if (i == 3) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747720, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747721, null));
            return xjVar;
        } else if (i == 4) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747725, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747726, null));
            return xjVar;
        } else if (i == 5) {
            if (km3.B(j)) {
                textView.setText(xo6.M0(2131747722, null));
                return xjVar;
            }
            textView.setText(xo6.M0(2131747774, null));
            return xjVar;
        } else if (i == 6) {
            imageView.setImageDrawable(null);
            textView.setText(xo6.M0(2131747772, null));
            return xjVar;
        } else {
            if (i == 7) {
                imageView.setImageDrawable(null);
                textView.setText("");
            }
            return xjVar;
        }
    }

    public static void K1(hza hzaVar, int i) {
        int i3;
        int i4;
        if (r0(hzaVar) && i > 0) {
            iza izaVar = hzaVar.s;
            w42 w42Var = hzaVar.N;
            int i5 = izaVar.J;
            w42Var.b(i, e0(i5), i5, e0(i5));
            i3 = w42Var.d;
            i4 = w42Var.e;
        } else {
            i3 = 0;
            i4 = 0;
        }
        if (hzaVar.h.getPaddingLeft() == i3 && hzaVar.h.getPaddingRight() == i4) {
            return;
        }
        kza kzaVar = hzaVar.h;
        kzaVar.setPadding(i3, kzaVar.getPaddingTop(), i4, hzaVar.h.getPaddingBottom());
    }

    public static int R(View view) {
        if (view instanceof d2b) {
            return ((d2b) view).getMessageId();
        }
        if (view instanceof aya) {
            return ((aya) view).getMessage().i1();
        }
        if (view instanceof wxa) {
            return ((wxa) view).getMessage().i1();
        }
        return 0;
    }

    public static TLRPC.ProfileTab Z(int i, boolean z) {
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

    public static int a0(TLRPC.ProfileTab profileTab) {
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

    public static upb b(a2b a2bVar) {
        return a2bVar.getStoriesController();
    }

    public static int e0(int i) {
        float f;
        if (i >= 9) {
            f = 1.0f;
        } else {
            f = 2.0f;
        }
        return cn.M(f);
    }

    public long getPlaylistTopicId() {
        if (hh2.b0(this.k1.getCurrentAccount(), this.c1)) {
            return this.d;
        }
        return 0L;
    }

    private x1b getReorderingAlbumAdapter() {
        return z1(y1(getClosestTab())).c;
    }

    public upb getStoriesController() {
        return pq7.v1(this.k1.getCurrentAccount()).R1();
    }

    public static int k1(uo9 uo9Var) {
        int i = 0;
        if (uo9Var.getChildCount() == 0) {
            return 0;
        }
        View childAt = uo9Var.getChildAt(0);
        int measuredHeight = childAt.getMeasuredHeight();
        if (childAt instanceof d2b) {
            uo9Var.getLayoutManager().getClass();
            i = ((hp9) childAt.getLayoutParams()).b.bottom;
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

    public static boolean r0(w0b w0bVar) {
        kza kzaVar;
        if (w0bVar != null && (kzaVar = w0bVar.h) != null && (kzaVar.getAdapter() instanceof u1b)) {
            return true;
        }
        return false;
    }

    public static void s1(w0b w0bVar, p1b[] p1bVarArr, boolean z) {
        aha ahaVar;
        if (z) {
            if (yxa.r1 > 0 && w0bVar.H == null && !w0bVar.J && w0bVar.h.getFastScroll() != null && w0bVar.h.getFastScroll().e0 && w0bVar.h.getFastScroll().getVisibility() == 0 && p1bVarArr[0].c() >= 50) {
                int i = yxa.r1;
                int i3 = i - 1;
                if (i != i3) {
                    yxa.r1 = i3;
                    org.telegram.messenger.a.b.getSharedPreferences("mainconfig", 0).edit().putInt("fastScrollHintCount", yxa.r1).apply();
                }
                w0bVar.J = true;
                Context context = w0bVar.getContext();
                p89 p89Var = new p89(context, (byte) 6);
                TextView textView = new TextView(context);
                rl4.u(14.0f, 2131744961, 1, textView, null);
                textView.setMaxLines(3);
                int i4 = l8c.ag;
                n9c.X(textView, i4, null);
                int M = cn.M(6.0f);
                int i5 = l8c.bg;
                ShapeDrawable Z = l8c.Z(M, l8c.v0(null, i5, false));
                j9c M2 = n9c.M(i5);
                p89Var.setBackground(Z);
                n9c.j(p89Var, Z, M2, null, null);
                p89Var.addView(textView, mgf.d(-2, -2.0f, 16, 46.0f, 8.0f, 8.0f, 8.0f));
                ?? view = new View(context);
                view.a = new Random();
                Paint paint = new Paint(1);
                view.b = paint;
                Paint paint2 = new Paint(1);
                view.c = paint2;
                view.f = 1.0f;
                view.h = 0.0f;
                paint.setColor(or2.p(l8c.v0(null, i4, false), 76));
                paint2.setColor(l8c.v0(null, i4, false));
                Paint paint3 = new Paint();
                view.d = paint3;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new LinearGradient(0.0f, cn.M(4.0f), 0.0f, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
                paint3.setXfermode(new PorterDuffXfermode(mode));
                Paint paint4 = new Paint();
                view.e = paint4;
                paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(4.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
                paint4.setXfermode(new PorterDuffXfermode(mode));
                p89Var.addView((View) view, mgf.d(29, 32.0f, 0, 8.0f, 8.0f, 8.0f, 8.0f));
                w0bVar.H = p89Var;
                w0bVar.addView(p89Var, mgf.c(-2.0f, -2));
                w0bVar.H.setAlpha(0.0f);
                w0bVar.H.setScaleX(0.8f);
                w0bVar.H.setScaleY(0.8f);
                w0bVar.H.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                w0bVar.invalidate();
                aha ahaVar2 = new aha(w0bVar, p89Var, (byte) 15);
                w0bVar.I = ahaVar2;
                cn.h3(ahaVar2, 4000L);
            }
        } else if (w0bVar.H != null && (ahaVar = w0bVar.I) != null) {
            cn.r(ahaVar);
            w0bVar.I.run();
            w0bVar.I = null;
            w0bVar.H = null;
        }
    }

    public void setHeaderEnabled(boolean z) {
        v4b v4bVar = this.f;
        if (v4bVar != null) {
            v4bVar.setEnabled(z);
        } else {
            this.e.setEnabled(z);
        }
    }

    private void setPageOverscan(v0b v0bVar) {
        if (this.R1 && v0bVar != null) {
            v0bVar.m3 = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v0bVar.getLayoutParams();
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                int i3 = -this.T1;
                if (i != i3 || marginLayoutParams.bottomMargin != (-this.U1)) {
                    marginLayoutParams.topMargin = i3;
                    marginLayoutParams.bottomMargin = -this.U1;
                    v0bVar.setLayoutParams(marginLayoutParams);
                }
            }
        }
    }

    public void setReorderSaveShown(boolean z) {
        float f;
        float f2;
        y4b y4bVar = this.A1;
        if (y4bVar != null) {
            y4bVar.c(z, true);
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
        scaleX.scaleY(f3).withEndAction(new rya(this, z, (byte) 1)).start();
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

    public final void A(defpackage.w0b r34, defpackage.uo9 r35, defpackage.di6 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2b.A(w0b, uo9, di6):void");
    }

    public final boolean A0() {
        if (!p() || ((getClosestTab() != 8 && getClosestTab() != 13 && !z0(getClosestTab())) || !this.r1)) {
            dza dzaVar = this.O;
            if (dzaVar == null || !dzaVar.h()) {
                gza gzaVar = this.P;
                if ((gzaVar == null || !gzaVar.f) && !s0() && !this.Z0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final z1b A1(int i) {
        Integer num = (Integer) this.c2.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return (z1b) this.b2.get(num);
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
                ((c5b) t7Var).Y(z4, z);
            }
            c5b c5bVar = this.h;
            if (c5bVar != null) {
                if (z3 && q() && !n0() && h0(closestTab)) {
                    z5 = true;
                }
                c5bVar.Y(z5, z2);
            }
        }
    }

    public final void B0(int i, int i3, int i4, boolean z) {
        w();
        p1b[] p1bVarArr = this.i1;
        p1bVarArr[i].a.clear();
        p1bVarArr[i].b[0].clear();
        p1bVarArr[i].b[1].clear();
        p1b p1bVar = p1bVarArr[i];
        p1bVar.j[0] = i3;
        p1bVar.i[0] = false;
        p1bVar.l = false;
        p1bVar.m = i4;
        p1bVar.n = (p1bVar.c() - i4) - 1;
        p1b p1bVar2 = p1bVarArr[i];
        if (p1bVar2.n < 0) {
            p1bVar2.n = 0;
        }
        p1bVar2.k = i3;
        p1bVar2.o = true;
        p1bVar2.g = false;
        p1bVar2.p++;
        w0b Q = Q(i);
        if (Q != null && Q.h.getAdapter() != null) {
            Q.h.getAdapter().f();
        }
        if (z) {
            w();
            int i5 = 0;
            while (true) {
                w0b[] w0bVarArr = this.b0;
                if (i5 < w0bVarArr.length) {
                    w0b w0bVar = w0bVarArr[i5];
                    if (w0bVar.y == i) {
                        w0bVar.s.g1(Math.min(p1bVarArr[i].c() - 1, p1bVarArr[i].m), 0);
                    }
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final x1b B1(int i) {
        z1b A1;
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
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[0];
        if (w0bVar != null && w0bVarArr[1] != null) {
            float f2 = 0.0f;
            gza gzaVar = this.P;
            if (gzaVar != null) {
                if (m0(w0bVar.y) && w0bVarArr[0].y != 9) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (w0bVarArr[1].getVisibility() == 0) {
                    if (m0(w0bVarArr[1].y) && w0bVarArr[1].y != 9) {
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
                        measuredWidth = w0bVarArr[0].getMeasuredWidth();
                        abs = 0.0f;
                    }
                    gzaVar.setTranslationX(measuredWidth);
                } else {
                    gzaVar.setTranslationX(w0bVarArr[c ^ 1].getTranslationX());
                    abs = 1.0f - (Math.abs(gzaVar.getTranslationX()) / gzaVar.getMeasuredWidth());
                }
                float f3 = 0.0f;
                for (int i = 0; i < w0bVarArr.length; i++) {
                    if (w0bVarArr[i].getVisibility() == 0) {
                        kza kzaVar = w0bVarArr[i].h;
                        if (kzaVar.getChildCount() == 0) {
                            childAt = null;
                        } else {
                            childAt = kzaVar.getChildAt(0);
                        }
                        if (childAt == null) {
                            U = -1;
                        } else {
                            U = RecyclerView.U(childAt);
                        }
                        if (w0bVarArr[i].e()) {
                            f = Math.max(-cn.M(48.0f), w0bVarArr[i].d() - kzaVar.getPaddingTop());
                        } else if (U == 0) {
                            f = childAt.getY() - kzaVar.getPaddingTop();
                        } else if (kzaVar.getChildCount() == 0) {
                            f = 0.0f;
                        } else {
                            f = -cn.M(48.0f);
                        }
                        f3 += Utilities.l(1.0f - (w0bVarArr[i].getTranslationX() / w0bVarArr[i].getMeasuredWidth())) * f;
                    }
                }
                float l = Utilities.l(1.0f - ((-f3) / cn.O(48.0f)));
                float V1 = cn.V1(0.9f, 1.0f, l);
                gzaVar.setAlpha(l);
                gzaVar.setScaleX(V1);
                gzaVar.setScaleY(V1);
                gzaVar.setTranslationY(this.B1 + f3);
                f2 = abs;
            }
            jq3 jq3Var = this.G0;
            if (jq3Var != null) {
                jq3Var.setTranslationY(this.B1);
            }
            if (this.L1 != f2) {
                this.L1 = f2;
                invalidate();
            }
        }
    }

    public final void C0(String str) {
        getStoriesController().q(this.c1, str, new zya(this, (byte) 0));
    }

    public final int C1(zo9 zo9Var) {
        if (zo9Var == this.S) {
            return 8;
        }
        if (zo9Var == this.T) {
            return 9;
        }
        for (z1b z1bVar : this.b2.values()) {
            if (z1bVar.c == zo9Var) {
                return z1bVar.a;
            }
        }
        return -1;
    }

    public final boolean D() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2b.D():boolean");
    }

    public final void D0(TL_stories.StoryItem storyItem, npb npbVar) {
        getStoriesController().b(npbVar.a, this.c1, storyItem);
        cn.h3(new aha(this, npbVar, (byte) 17), 100L);
    }

    public final void D1(boolean z) {
        w0b[] w0bVarArr;
        w0b[] w0bVarArr2;
        t7 t7Var;
        np9 np9Var;
        boolean z2;
        boolean z3;
        boolean z4;
        np9 np9Var2;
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
        np9 np9Var3;
        int i9;
        int i10;
        boolean z8;
        int i11;
        boolean z9;
        int i12;
        boolean z10;
        boolean z11;
        int i13;
        np9 np9Var4;
        w();
        dza dzaVar = this.O;
        if (dzaVar != null) {
            dzaVar.j();
        }
        int i14 = 0;
        while (true) {
            w0bVarArr = this.b0;
            if (i14 >= w0bVarArr.length) {
                break;
            }
            w0bVarArr[i14].h.I0();
            i14++;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w0bVarArr[z ? 1 : 0].getLayoutParams();
        layoutParams.topMargin = cn.M(O0());
        layoutParams.rightMargin = 0;
        layoutParams.leftMargin = 0;
        zo9 adapter = w0bVarArr[z ? 1 : 0].h.getAdapter();
        zo9 zo9Var = this.S;
        m76 m76Var = this.R;
        if (adapter == zo9Var) {
            m76Var.h(null);
        }
        boolean z12 = this.M0;
        v4b v4bVar = this.f;
        q0b q0bVar = this.s1;
        a aVar = this.e;
        String str = "";
        j1b j1bVar = this.y;
        t7 t7Var2 = this.e0;
        int i15 = 100;
        if (z12 && this.L0) {
            w0b w0bVar = w0bVarArr[z ? 1 : 0];
            if (w0bVar.f == null) {
                w0bVar.f = new np9();
            }
            w0b w0bVar2 = w0bVarArr[z ? 1 : 0];
            np9 np9Var5 = w0bVar2.f;
            m1b m1bVar = this.L;
            u0b u0bVar = this.a0;
            x0b x0bVar = this.V;
            x0b x0bVar2 = this.W;
            x0b x0bVar3 = this.U;
            if (z) {
                int i16 = w0bVar2.y;
                if (i16 != 0) {
                    np9Var4 = np9Var5;
                    if (i16 != 2 && i16 != 5 && i16 != 6 && (i16 != 7 || q0bVar.e0())) {
                        if (t7Var2 != null) {
                            str = t7Var2.getSearchField().getText().toString();
                        }
                        String str2 = str;
                        int i17 = w0bVarArr[z ? 1 : 0].y;
                        if (i17 == 1) {
                            if (x0bVar3 != null) {
                                x0bVar3.G(str2, false);
                                if (adapter != x0bVar3) {
                                    j1(adapter);
                                    w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar3);
                                }
                            }
                        } else if (i17 == 3) {
                            if (x0bVar2 != null) {
                                x0bVar2.G(str2, false);
                                if (adapter != x0bVar2) {
                                    j1(adapter);
                                    w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar2);
                                }
                            }
                        } else if (i17 == 4) {
                            if (x0bVar != null) {
                                x0bVar.G(str2, false);
                                if (adapter != x0bVar) {
                                    j1(adapter);
                                    w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar);
                                }
                            }
                        } else if (i17 == 7) {
                            if (u0bVar != null) {
                                u0bVar.F(str2, false);
                                if (adapter != u0bVar) {
                                    j1(adapter);
                                    w0bVarArr[z ? 1 : 0].h.setAdapter(u0bVar);
                                }
                            }
                        } else if (i17 == 11) {
                            if (m1bVar != null) {
                                m1bVar.E(this.N0, str2);
                                if (adapter != m1bVar) {
                                    j1(adapter);
                                    w0bVarArr[z ? 1 : 0].h.setAdapter(m1bVar);
                                }
                            }
                        } else if (i17 == 15 && j1bVar != null && adapter != j1bVar) {
                            j1(adapter);
                            kza kzaVar = w0bVarArr[z ? 1 : 0].h;
                            j1bVar.r = kzaVar;
                            kzaVar.setAdapter(j1bVar);
                        }
                    }
                }
                this.M0 = false;
                wza wzaVar = this.A0;
                if (wzaVar != null) {
                    wzaVar.g(false);
                }
                this.L0 = false;
                D1(true);
                return;
            }
            np9Var4 = np9Var5;
            if (w0bVar2.h != null) {
                int i18 = w0bVar2.y;
                if (i18 == 1) {
                    if (adapter != x0bVar3) {
                        j1(adapter);
                        w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar3);
                    }
                    x0bVar3.f();
                } else if (i18 == 3) {
                    if (adapter != x0bVar2) {
                        j1(adapter);
                        w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar2);
                    }
                    x0bVar2.f();
                } else if (i18 == 4) {
                    if (adapter != x0bVar) {
                        j1(adapter);
                        w0bVarArr[z ? 1 : 0].h.setAdapter(x0bVar);
                    }
                    x0bVar.f();
                } else if (i18 == 7) {
                    if (adapter != u0bVar) {
                        j1(adapter);
                        w0bVarArr[z ? 1 : 0].h.setAdapter(u0bVar);
                    }
                    u0bVar.f();
                } else if (i18 == 11) {
                    if (adapter != m1bVar) {
                        j1(adapter);
                        w0bVarArr[z ? 1 : 0].h.setAdapter(m1bVar);
                    }
                    m1bVar.f();
                }
            }
            w0bVarArr2 = w0bVarArr;
            t7Var = t7Var2;
            np9Var3 = np9Var4;
            i4 = 4;
            z4 = false;
            z7 = false;
            i6 = 8;
        } else {
            w0b w0bVar3 = w0bVarArr[z ? 1 : 0];
            if (w0bVar3.e == null) {
                w0bVar3.e = new np9();
            }
            w0b w0bVar4 = w0bVarArr[z ? 1 : 0];
            np9 np9Var6 = w0bVar4.e;
            w0bVar4.h.setPinnedHeaderShadowDrawable(null);
            int i19 = w0bVarArr[z ? 1 : 0].y;
            if (i19 == 8 || z0(i19)) {
                layoutParams.topMargin = cn.M(O0());
            }
            kza kzaVar2 = w0bVarArr[z ? 1 : 0].h;
            int paddingLeft = kzaVar2.getPaddingLeft();
            w0b w0bVar5 = w0bVarArr[z ? 1 : 0];
            w0bVarArr2 = w0bVarArr;
            kza kzaVar3 = w0bVar5.h;
            int U = U(w0bVar5.y);
            kzaVar3.k3 = U;
            int paddingRight = w0bVarArr2[z ? 1 : 0].h.getPaddingRight();
            kza kzaVar4 = w0bVarArr2[z ? 1 : 0].h;
            int T = T(y0());
            kzaVar4.l3 = T;
            kzaVar2.setPadding(paddingLeft, U, paddingRight, T);
            int i20 = w0bVarArr2[z ? 1 : 0].y;
            int[] iArr = this.f1;
            zo9 zo9Var2 = this.s;
            p0b p0bVar = this.I;
            l1b l1bVar = this.K;
            View view = this.N;
            i0b i0bVar = this.M;
            t7Var = t7Var2;
            p1b[] p1bVarArr = this.i1;
            if (i20 == 0) {
                zo9 zo9Var3 = this.n;
                if (adapter != zo9Var3) {
                    j1(adapter);
                    w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var3);
                }
                int i21 = -cn.M(1.0f);
                layoutParams.rightMargin = i21;
                layoutParams.leftMargin = i21;
                p1b p1bVar = p1bVarArr[0];
                if (p1bVar.h && !p1bVar.e.isEmpty()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i15 = iArr[0];
                w0bVarArr2[z ? 1 : 0].h.setPinnedHeaderShadowDrawable(this.p0);
                np9Var = p1bVarArr[0].t;
                z4 = z10;
                z2 = false;
            } else {
                if (i20 == 1) {
                    p1b p1bVar2 = p1bVarArr[1];
                    if (p1bVar2.h && !p1bVar2.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (adapter != zo9Var2) {
                        j1(adapter);
                        w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var2);
                    }
                } else if (i20 == 2) {
                    p1b p1bVar3 = p1bVarArr[2];
                    if (p1bVar3.h && !p1bVar3.e.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zo9 zo9Var4 = this.w;
                    if (adapter != zo9Var4) {
                        j1(adapter);
                        w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var4);
                    }
                } else {
                    if (i20 == 3) {
                        zo9 zo9Var5 = this.r;
                        if (adapter != zo9Var5) {
                            j1(adapter);
                            w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var5);
                        }
                    } else if (i20 == 4) {
                        p1b p1bVar4 = p1bVarArr[4];
                        if (p1bVar4.h && !p1bVar4.e.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zo9 zo9Var6 = this.x;
                        if (adapter != zo9Var6) {
                            j1(adapter);
                            w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var6);
                        }
                    } else {
                        if (i20 == 5) {
                            zo9 zo9Var7 = this.H;
                            if (adapter != zo9Var7) {
                                j1(adapter);
                                w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var7);
                            }
                        } else if (i20 == 15) {
                            if (adapter != j1bVar) {
                                j1(adapter);
                                kza kzaVar5 = w0bVarArr2[z ? 1 : 0].h;
                                j1bVar.r = kzaVar5;
                                kzaVar5.setAdapter(j1bVar);
                            }
                        } else if (i20 == 6) {
                            if (adapter != p0bVar) {
                                j1(adapter);
                                w0bVarArr2[z ? 1 : 0].h.setAdapter(p0bVar);
                            }
                        } else if (i20 == 7) {
                            zo9 zo9Var8 = this.Q;
                            if (adapter != zo9Var8) {
                                j1(adapter);
                                w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var8);
                            }
                        } else if (m0(i20)) {
                            zo9 B1 = B1(w0bVarArr2[z ? 1 : 0].y);
                            if (adapter != B1) {
                                j1(adapter);
                                w0bVarArr2[z ? 1 : 0].h.setAdapter(B1);
                                w0bVarArr2[z ? 1 : 0].h.getClass();
                            }
                            w0b w0bVar6 = w0bVarArr2[z ? 1 : 0];
                            if (w0bVar6.y != 9) {
                                m76Var.h(w0bVar6.h);
                            }
                            i15 = iArr[1];
                        } else {
                            int i22 = w0bVarArr2[z ? 1 : 0].y;
                            if (i22 == 10) {
                                zo9 zo9Var9 = this.J;
                                if (adapter != zo9Var9) {
                                    j1(adapter);
                                    w0bVarArr2[z ? 1 : 0].h.setAdapter(zo9Var9);
                                }
                            } else if (i22 == 11) {
                                if (adapter != l1bVar) {
                                    j1(adapter);
                                    w0bVarArr2[z ? 1 : 0].h.setAdapter(l1bVar);
                                    m76 m76Var2 = l1bVar.w;
                                    kza kzaVar6 = w0bVarArr2[z ? 1 : 0].h;
                                    l1bVar.s = kzaVar6;
                                    m76Var2.h(kzaVar6);
                                }
                                np9Var = l1bVar.r;
                                z2 = true;
                                z4 = false;
                            } else if (i22 == 12) {
                                if (adapter != null) {
                                    j1(adapter);
                                    w0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (i0bVar.getParent() != w0bVarArr2[z ? 1 : 0]) {
                                    cn.F2(i0bVar);
                                    w0bVarArr2[z ? 1 : 0].addView(i0bVar, mgf.d(-1, -1.0f, 119, 0.0f, 56.0f, 0.0f, 0.0f));
                                    q1(cn.M(56.0f) + this.S1, i0bVar);
                                }
                            } else if (i22 == 13) {
                                if (adapter != null) {
                                    j1(adapter);
                                    w0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (view != null && view.getParent() != w0bVarArr2[z ? 1 : 0]) {
                                    cn.F2(view);
                                    w0bVarArr2[z ? 1 : 0].addView(view);
                                    q1(this.S1, view);
                                }
                            } else if (i22 == 14) {
                                if (adapter != null) {
                                    j1(adapter);
                                    w0bVarArr2[z ? 1 : 0].h.setAdapter(null);
                                }
                                if (dzaVar != null && dzaVar.getParent() != w0bVarArr2[z ? 1 : 0]) {
                                    cn.F2(dzaVar);
                                    w0bVarArr2[z ? 1 : 0].addView(dzaVar);
                                    w0bVarArr2[z ? 1 : 0].r.setVisibility(4);
                                }
                            }
                        }
                        np9Var = np9Var6;
                        z2 = false;
                        z4 = false;
                    }
                    np9Var = np9Var6;
                    z2 = true;
                    z4 = false;
                }
                z4 = z3;
                np9Var = np9Var6;
                z2 = true;
            }
            N1(w0bVarArr2[z ? 1 : 0]);
            if (z2) {
                w0bVarArr2[z ? 1 : 0].h.setSections(false);
                np9Var2 = np9Var;
            } else {
                kza kzaVar7 = w0bVarArr2[z ? 1 : 0].h;
                kzaVar7.getClass();
                np9Var2 = np9Var;
                n9c.l(kzaVar7, 20, l8c.c6, kzaVar7.r2);
                kzaVar7.X2 = false;
                kzaVar7.L2 = null;
                kzaVar7.M2 = null;
                kzaVar7.P2 = 0.0f;
                kzaVar7.Q2 = null;
                kzaVar7.R2 = null;
                kzaVar7.N2 = null;
                go9 go9Var = kzaVar7.K2;
                if (go9Var != null) {
                    kzaVar7.v0(go9Var);
                    kzaVar7.K2 = null;
                }
                vm0 vm0Var = kzaVar7.V2;
                if (vm0Var != null) {
                    kzaVar7.v0(vm0Var);
                    kzaVar7.V2 = null;
                }
            }
            M1(w0bVarArr2[z ? 1 : 0]);
            w0b w0bVar7 = w0bVarArr2[z ? 1 : 0];
            int i23 = w0bVar7.y;
            kza kzaVar8 = w0bVar7.h;
            if (i23 == 11) {
                kzaVar8.setItemAnimator(w0bVar7.d);
            } else {
                kzaVar8.setItemAnimator(null);
                if (l1bVar != null && w0bVarArr2[z ? 1 : 0].h == l1bVar.s) {
                    m76 m76Var3 = l1bVar.w;
                    l1bVar.s = null;
                    m76Var3.h(null);
                }
            }
            if (i0bVar != null && w0bVarArr2[z ? 1 : 0].y != 12 && i0bVar.getParent() == w0bVarArr2[z ? 1 : 0]) {
                i0bVar.a.onRemoveFromParent();
                w0bVarArr2[z ? 1 : 0].removeView(i0bVar);
            }
            if (view != null && w0bVarArr2[z ? 1 : 0].y != 13) {
                ViewParent parent = view.getParent();
                w0b w0bVar8 = w0bVarArr2[z ? 1 : 0];
                if (parent == w0bVar8) {
                    w0bVar8.removeView(view);
                }
            }
            if (dzaVar != null && w0bVarArr2[z ? 1 : 0].y != 14) {
                ViewParent parent2 = dzaVar.getParent();
                w0b w0bVar9 = w0bVarArr2[z ? 1 : 0];
                if (parent2 == w0bVar9) {
                    w0bVar9.removeView(dzaVar);
                }
            }
            int i24 = w0bVarArr2[z ? 1 : 0].y;
            if (i24 != 0 && i24 != 11 && !m0(i24) && (i9 = w0bVarArr2[z ? 1 : 0].y) != 2 && i9 != 5 && i9 != 6 && ((i9 != 7 || q0bVar.e0()) && (i10 = w0bVarArr2[z ? 1 : 0].y) != 10 && i10 != 13 && i10 != 14)) {
                if (z) {
                    if (t7Var != null && t7Var.getVisibility() == 4) {
                        if (v4bVar != null) {
                            z9 = v4bVar.Q;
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
            int i25 = w0bVarArr2[z ? 1 : 0].y;
            if (i25 == 6) {
                if (!p0bVar.e && !p0bVar.h && p0bVar.d.isEmpty()) {
                    p0bVar.E(0L);
                }
            } else if (i25 != 7) {
                if (m0(i25)) {
                    x1b B12 = B1(w0bVarArr2[z ? 1 : 0].y);
                    if (B12 != null) {
                        mpb mpbVar = B12.s;
                        B12.Q();
                        uza uzaVar = w0bVarArr2[z ? 1 : 0].r;
                        if (mpbVar != null && (mpbVar.k() || (f0() && mpbVar.g() > 0))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        uzaVar.e(z5, z);
                        if (mpbVar != null && mpbVar.g() > 0 && !w0()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z4 = z6;
                    }
                } else {
                    int i26 = w0bVarArr2[z ? 1 : 0].y;
                    if (i26 != 10 && i26 != 11 && i26 != 12 && i26 != 13 && i26 != 14) {
                        if (i26 == 15) {
                            i26 = 8;
                        }
                        p1b p1bVar5 = p1bVarArr[i26];
                        if (!p1bVar5.g && !p1bVar5.i[0] && p1bVar5.a.isEmpty()) {
                            p1bVarArr[i26].g = true;
                            zo9Var2.f();
                            if (i26 == 0) {
                                byte b = p1bVarArr[0].q;
                                if (b == 1) {
                                    i3 = 6;
                                } else if (b == 2) {
                                    i3 = 7;
                                }
                                e eVar = this.k1;
                                eVar.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar.getClassGuid(), p1bVarArr[i3].p, null, null);
                            }
                            i3 = i26;
                            e eVar2 = this.k1;
                            eVar2.getMediaDataController().R0(this.c1, 50, 0, 0, i3, this.d, 1, eVar2.getClassGuid(), p1bVarArr[i3].p, null, null);
                        }
                    }
                }
            }
            int i27 = w0bVarArr2[z ? 1 : 0].y;
            if (i27 != 8 && !z0(i27)) {
                w0b w0bVar10 = w0bVarArr2[z ? 1 : 0];
                if (w0bVar10.y == 9) {
                    if (x0()) {
                        w0bVarArr2[z ? 1 : 0].r.b.setVisibility(8);
                        w0bVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                    } else {
                        w0bVarArr2[z ? 1 : 0].r.b.setVisibility(0);
                        w0bVarArr2[z ? 1 : 0].r.setStickerType(11);
                        w0bVarArr2[z ? 1 : 0].r.f.setVisibility(0);
                        w0bVarArr2[z ? 1 : 0].r.f.h(g(), false);
                    }
                    w0bVarArr2[z ? 1 : 0].r.d.setText(xo6.M0(2131747812, null));
                    vj6 vj6Var = w0bVarArr2[z ? 1 : 0].r.e;
                    if (y0()) {
                        str = xo6.M0(2131747813, null);
                    }
                    vj6Var.setText(str);
                    i4 = 4;
                    w0bVarArr2[z ? 1 : 0].r.f.setOnClickListener(new gya(this, (byte) 4));
                    i6 = 8;
                } else {
                    i4 = 4;
                    w0bVar10.r.b.setVisibility(0);
                    w0bVarArr2[z ? 1 : 0].r.setStickerType(1);
                    w0bVarArr2[z ? 1 : 0].r.d.setText(xo6.M0(2131747733, null));
                    w0bVarArr2[z ? 1 : 0].r.e.setText(xo6.M0(2131745366, null));
                    i6 = 8;
                    w0bVarArr2[z ? 1 : 0].r.f.setVisibility(8);
                }
            } else {
                i4 = 4;
                w0b w0bVar11 = w0bVarArr2[z ? 1 : 0];
                uza uzaVar2 = w0bVar11.r;
                boolean z0 = z0(w0bVar11.y);
                int y1 = y1(w0bVarArr2[z ? 1 : 0].y);
                yg0 yg0Var = uzaVar2.b;
                f81 f81Var = uzaVar2.f;
                if (!z0 && !x0() && !o0()) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                yg0Var.setVisibility(i5);
                if (z0) {
                    f81Var.setVisibility(0);
                    f81Var.h(xo6.M0(2131744255, null), false);
                    i6 = 8;
                } else if (x0()) {
                    i6 = 8;
                    f81Var.setVisibility(8);
                } else {
                    i6 = 8;
                    uzaVar2.setStickerType(11);
                    if (!w0()) {
                        i7 = 0;
                    } else {
                        i7 = 8;
                    }
                    f81Var.setVisibility(i7);
                    f81Var.h(g(), false);
                }
                e9b e9bVar = uzaVar2.d;
                if (z0) {
                    e9bVar.setText(xo6.M0(2131744233, null));
                    uzaVar2.e.setText(xo6.M0(2131744234, null));
                } else {
                    if (!w0()) {
                        if (y0()) {
                            i8 = 2131747742;
                        } else {
                            i8 = 2131747713;
                        }
                    } else {
                        i8 = 2131747770;
                    }
                    e9bVar.setText(xo6.M0(i8, null));
                    vj6 vj6Var2 = uzaVar2.e;
                    if (y0()) {
                        str = xo6.M0(2131747714, null);
                    }
                    vj6Var2.setText(str);
                }
                f81Var.setOnClickListener(new za9(this, z0, y1, (byte) 1));
            }
            z7 = false;
            w0bVarArr2[z ? 1 : 0].h.setVisibility(0);
            np9Var3 = np9Var2;
        }
        int i28 = i15;
        w0b w0bVar12 = w0bVarArr2[z ? 1 : 0];
        w0bVar12.b = z4;
        H1(w0bVar12, z7);
        w0bVarArr2[z ? 1 : 0].s.x1(i28);
        w0bVarArr2[z ? 1 : 0].h.e0();
        if (np9Var3 != null) {
            w0bVarArr2[z ? 1 : 0].h.setRecycledViewPool(np9Var3);
        }
        if (this.o0 == 2) {
            if (v4bVar != null) {
                z11 = v4bVar.Q;
            } else {
                z11 = aVar.r0;
            }
            if (z11) {
                this.q0 = true;
                if (v4bVar != null) {
                    v4bVar.y(true);
                } else {
                    aVar.s(true);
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
        cza czaVar = this.N;
        if (czaVar != null) {
            czaVar.h();
            czaVar.j();
        }
        r1(false);
        O1(z);
        l1b l1bVar = this.K;
        if (l1bVar != null) {
            l1bVar.x.clear();
        }
        return true;
    }

    public final void E0(TL_stories.StoryItem storyItem, String str) {
        getStoriesController().q(this.c1, str, new vh9(this, storyItem, (byte) 12));
    }

    public final void E1(c8 c8Var, c8 c8Var2, Runnable runnable) {
        if (this.x1) {
            return;
        }
        if (!c8Var2.getCheckView().a.q && c8Var.getCheckView().a.q) {
            float f = -this.h1;
            this.h1 = f;
            cn.E3(f, c8Var, null);
            return;
        }
        c8Var.setChecked(!c8Var.getCheckView().a.q);
        runnable.run();
    }

    public final t7 F(Context context, int i, int i3, String str) {
        t7 t7Var;
        v4b v4bVar = this.f;
        if (v4bVar != null) {
            t7Var = v4bVar.B().a(i, i3);
        } else {
            int i4 = l8c.t8;
            int d0 = d0(i4);
            int i5 = l8c.s8;
            t7 t7Var2 = new t7(context, null, d0, d0(i5), false, null);
            t7Var2.setIcon(i3);
            t7Var2.setDuplicateParentStateEnabled(false);
            this.s0.addView(t7Var2, new LinearLayout.LayoutParams(cn.M(54.0f), -1));
            this.E0.add(t7Var2);
            yj9 iconView = t7Var2.getIconView();
            h8c h8cVar = this.u1;
            if (iconView != null) {
                n9c.s(t7Var2.getIconView(), i5, h8cVar, PorterDuff.Mode.SRC_IN);
            }
            if (t7Var2.getBackground() != null) {
                Drawable background = t7Var2.getBackground();
                j9c M = n9c.M(i4);
                t7Var2.setBackground(background);
                n9c.j(t7Var2, background, null, M, h8cVar);
            }
            t7Var = t7Var2;
        }
        t7Var.setContentDescription(str);
        t7Var.setOnClickListener(new lb(this, i, (byte) 7));
        return t7Var;
    }

    public final void F0(HashSet hashSet, TL_stories.StoryItem storyItem, g76 g76Var, npb npbVar) {
        String a0;
        boolean contains = hashSet.contains(Integer.valueOf(npbVar.a));
        long j = this.c1;
        if (contains) {
            getStoriesController().b(npbVar.a, j, storyItem);
            a0 = xo6.a0(null, null, 2131744181, npbVar.b);
        } else {
            upb storiesController = getStoriesController();
            int i = npbVar.a;
            storiesController.getClass();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(storyItem);
            storiesController.e0(i, j, arrayList);
            a0 = xo6.a0(null, null, 2131743941, npbVar.b);
        }
        d61.b0(this.k1).Q(2131623990, 36, cn.W2(a0)).j();
        g76Var.v();
    }

    public final void F1() {
        if (this.f == null) {
            try {
                int d0 = d0(l8c.s8);
                int d02 = d0(l8c.t8);
                if (d0 != this.g2 || d02 != this.h2) {
                    this.g2 = d0;
                    this.h2 = d02;
                    t7[] t7VarArr = {this.l0, this.k0, this.m0, this.n0, this.c0};
                    for (int i = 0; i < 5; i++) {
                        t7 t7Var = t7VarArr[i];
                        if (t7Var != null) {
                            t7Var.setIconColor(d0);
                            if (t7Var.getBackground() != null) {
                                l8c.G1(t7Var.getBackground(), d02, true);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    public final void G0(int i, TL_stories.StoryItem storyItem) {
        getStoriesController().b(i, this.c1, storyItem);
    }

    public final void G1() {
        kza kzaVar;
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i < w0bVarArr.length) {
                w0b w0bVar = w0bVarArr[i];
                if (w0bVar != null && (kzaVar = w0bVar.h) != null && kzaVar.g0()) {
                    post(new hya(this, (byte) 13));
                    return;
                }
                i++;
            } else {
                u1b u1bVar = this.n;
                if (u1bVar != null) {
                    u1bVar.f();
                }
                n1b n1bVar = this.s;
                if (n1bVar != null) {
                    n1bVar.f();
                }
                n1b n1bVar2 = this.w;
                if (n1bVar2 != null) {
                    n1bVar2.f();
                }
                o1b o1bVar = this.r;
                if (o1bVar != null) {
                    o1bVar.X(false);
                }
                n1b n1bVar3 = this.x;
                if (n1bVar3 != null) {
                    n1bVar3.f();
                }
                j1b j1bVar = this.y;
                if (j1bVar != null) {
                    j1bVar.f();
                }
                r0b r0bVar = this.H;
                if (r0bVar != null) {
                    r0bVar.f();
                }
                k0b k0bVar = this.S;
                if (k0bVar != null) {
                    k0bVar.f();
                }
                for (z1b z1bVar : this.b2.values()) {
                    z1bVar.c.f();
                }
                return;
            }
        }
    }

    public final yza H(Context context) {
        yza yzaVar = new yza(this, context, this.u1);
        int i = this.P0;
        if (i != -1) {
            yzaVar.setInitialTabId(i);
            this.P0 = -1;
        }
        yzaVar.f0 = (short) 320;
        int i3 = l8c.oi;
        int i4 = l8c.ni;
        yzaVar.P = i3;
        yzaVar.Q = i4;
        yzaVar.updateColors();
        yzaVar.setUseMinimalWidth(true);
        yzaVar.setDelegate(new zza(this));
        return yzaVar;
    }

    public final void H0(int i, TL_stories.StoryItem storyItem, String str) {
        s89 s89Var = new s89(this, i, storyItem, (byte) 10);
        upb storiesController = getStoriesController();
        storiesController.getClass();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        storiesController.e0(i, this.c1, arrayList);
        d61.b0(this.k1).K(2131623980, cn.W2(xo6.G(1, "StoryRemovedFromAlbumTitle", str)), xo6.M0(2131743331, null), s89Var).j();
    }

    public final void H1(w0b w0bVar, boolean z) {
        boolean z2;
        Integer num = 1;
        int i = 0;
        if (w0bVar.b && this.a && !w0bVar.e()) {
            z2 = true;
        } else {
            z2 = false;
        }
        bo9 fastScroll = w0bVar.h.getFastScroll();
        ObjectAnimator objectAnimator = w0bVar.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            w0bVar.c.cancel();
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
                w0bVar.c = ofFloat;
                ofFloat.setDuration(150L).start();
                fastScroll.setTag(num);
            }
        } else if (fastScroll.getTag() != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fastScroll, property, fastScroll.getAlpha(), 0.0f);
            ofFloat2.addListener(new yp4(fastScroll));
            w0bVar.c = ofFloat2;
            ofFloat2.setDuration(150L).start();
            fastScroll.animate().setListener(null).cancel();
            fastScroll.setTag(null);
        }
    }

    public boolean I() {
        return this instanceof cr5;
    }

    public final void I0(TL_stories.StoryItem storyItem) {
        getStoriesController().r0(this.c1, new ArrayList(Collections.singletonList(storyItem)), false, null);
        d61.b0(this.k1).G(2131623980, 5000, xo6.G(1, "StoryArchived", new Object[0])).j();
    }

    public final void I1() {
        boolean z;
        float f;
        t7 t7Var = this.k0;
        if (t7Var != null) {
            if (!this.k1.getMessagesController().H2(this.c1) && !g0()) {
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
                int i = l8c.t8;
                l4a d0 = l8c.d0(d0(i), 5, -1);
                j9c M = n9c.M(i);
                t7Var.setBackground(d0);
                n9c.j(t7Var, d0, null, M, this.u1);
            }
        }
    }

    public final void J() {
        dza dzaVar = this.O;
        if (dzaVar != null && dzaVar.h()) {
            ob9 currentPage = dzaVar.getCurrentPage();
            if (currentPage != null) {
                currentPage.b();
            }
            dzaVar.m(false, false);
        }
        gza gzaVar = this.P;
        if (gzaVar != null && gzaVar.f) {
            w1(false);
        }
    }

    public final void J0(int i, long j, ArrayList arrayList) {
        getStoriesController().a(i, j, arrayList);
    }

    public final void J1() {
        int i;
        dza dzaVar = this.O;
        if (dzaVar != null) {
            int M = cn.M(48.0f) + this.S1;
            jq3 jq3Var = this.G0;
            if (jq3Var != null) {
                i = (int) jq3Var.c(cn.M(7.0f));
            } else {
                i = 0;
            }
            dzaVar.setPaddingTop(M + i);
        }
    }

    public final boolean K(MotionEvent motionEvent) {
        View view = (View) getParent();
        float x = (-view.getX()) - getX();
        w0b[] w0bVarArr = this.b0;
        motionEvent.offsetLocation(x - w0bVarArr[0].h.getFastScroll().getX(), (((-view.getY()) - getY()) - w0bVarArr[0].getY()) - w0bVarArr[0].h.getFastScroll().getY());
        return w0bVarArr[0].h.getFastScroll().dispatchTouchEvent(motionEvent);
    }

    public final void K0(int i, long j) {
        ipb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        TLMethod_stories_deleteAlbum tLMethod_stories_deleteAlbum = new TLMethod_stories_deleteAlbum();
        tLMethod_stories_deleteAlbum.peer = pq7.v1(i3).m1(A.b);
        tLMethod_stories_deleteAlbum.album_id = ((npb) A.h.remove(c)).a;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_deleteAlbum, null);
        A.g(true);
    }

    public final boolean L(int i) {
        p1b[] p1bVarArr = this.j1.n;
        if (p1bVarArr == null) {
            return false;
        }
        p1b[] p1bVarArr2 = this.i1;
        if (i == 0) {
            p1b p1bVar = p1bVarArr2[i];
            if (!p1bVar.h) {
                int[] iArr = p1bVar.f;
                int[] iArr2 = p1bVarArr[i].f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
        } else {
            int[] iArr3 = p1bVarArr2[i].f;
            int[] iArr4 = p1bVarArr[i].f;
            iArr3[0] = iArr4[0];
            iArr3[1] = iArr4[1];
        }
        p1bVarArr2[i].a.addAll(p1bVarArr[i].a);
        p1bVarArr2[i].c.addAll(p1bVarArr[i].c);
        for (Map.Entry entry : p1bVarArr[i].d.entrySet()) {
            p1bVarArr2[i].d.put((String) entry.getKey(), new ArrayList((Collection) entry.getValue()));
        }
        for (int i3 = 0; i3 < 2; i3++) {
            p1bVarArr2[i].b[i3] = p1bVarArr[i].b[i3].clone();
            p1b p1bVar2 = p1bVarArr2[i];
            int[] iArr5 = p1bVar2.j;
            p1b p1bVar3 = p1bVarArr[i];
            iArr5[i3] = p1bVar3.j[i3];
            p1bVar2.i[i3] = p1bVar3.i[i3];
        }
        p1bVarArr2[i].e.addAll(p1bVarArr[i].e);
        return !p1bVarArr[i].a.isEmpty();
    }

    public final void L0(int i, String str, long j) {
        ipb A = getStoriesController().A(j, true);
        int i3 = A.a;
        int c = A.c(i);
        if (c == -1) {
            return;
        }
        ((npb) A.h.get(c)).b = str;
        TLMethod_stories_updateAlbum tLMethod_stories_updateAlbum = new TLMethod_stories_updateAlbum();
        tLMethod_stories_updateAlbum.peer = pq7.v1(i3).m1(A.b);
        tLMethod_stories_updateAlbum.album_id = i;
        tLMethod_stories_updateAlbum.title = str;
        ConnectionsManager.getInstance(i3).sendRequest(tLMethod_stories_updateAlbum, null);
        A.g(true);
    }

    public final void L1(boolean z) {
        dza dzaVar;
        gza gzaVar;
        boolean z2 = true;
        B(true, true);
        yj9 yj9Var = this.j0;
        if (yj9Var == null) {
            return;
        }
        float f = 0.0f;
        if (!this.M0 && (((dzaVar = this.O) == null || !dzaVar.h()) && ((gzaVar = this.P) == null || !gzaVar.f))) {
            f = Utilities.i(this.f0 + this.g0, 1.0f, 0.0f);
        }
        yj9Var.setAlpha(f);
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

    public final boolean M(int i, z0b z0bVar) {
        final ?? r15;
        z0b z0bVar2;
        z0b z0bVar3;
        boolean z;
        boolean z2;
        mpb mpbVar;
        TLRPC.Chat N0;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        cza czaVar;
        cza czaVar2;
        ?? r11;
        byte b;
        int i3;
        pgb pgbVar;
        boolean w;
        String str;
        c8 c8Var;
        boolean z3;
        z0b z0bVar4;
        c8 c8Var2;
        c8 c8Var3;
        z1b A1;
        boolean m0 = m0(i);
        e eVar = this.k1;
        int currentAccount = eVar.getCurrentAccount();
        pq7 v1 = pq7.v1(currentAccount);
        long j = this.c1;
        TLRPC.User a2 = v1.a2(Long.valueOf(j));
        boolean h = getStoriesController().h(j);
        if (z0(i) && h && (A1 = A1(i)) != null) {
            int i4 = A1.b;
            z0bVar.X1(2131231776, new lya(this, i4, (byte) 0), xo6.M0(2131744248, null), false, true);
            h(z0bVar, eVar, this.c1, i4);
            z0bVar.X1(2131232813, new lya(this, i4, (byte) 2), xo6.M0(2131744240, null), false, true);
            z0bVar.X1(2131232123, new lya(this, i4, (byte) 3), xo6.M0(2131744246, null), true, true);
            z0bVar.z0();
            i(z0bVar);
            return true;
        }
        if (i == 14) {
            dza dzaVar = this.O;
            if (dzaVar != null) {
                ob9 currentPage = dzaVar.getCurrentPage();
                if (currentPage == null) {
                    pgbVar = null;
                } else {
                    pgbVar = currentPage.e;
                }
                if (pgbVar != null) {
                    long j3 = dzaVar.c;
                    int i5 = dzaVar.b;
                    if (j3 == hwc.h(i5).e()) {
                        w = true;
                    } else if (j3 >= 0) {
                        w = false;
                    } else {
                        w = hh2.w(5, pq7.v1(i5).N0(Long.valueOf(-j3)));
                    }
                    Runnable[] runnableArr = new Runnable[1];
                    if (!pgbVar.c) {
                        str = 0;
                        c8Var = z0bVar.X1(2131231903, new aha(pgbVar, runnableArr, (byte) 16), xo6.M0(2131750076, null), false, false);
                        z3 = true;
                    } else {
                        str = 0;
                        c8Var = null;
                        z3 = false;
                    }
                    if (dzaVar.b()) {
                        z0bVar.X1(2131231838, new hya(this, (byte) 11), xo6.M0(2131749977, str), false, true);
                        z3 = true;
                    }
                    if (dzaVar.e.h()) {
                        if (pgbVar.i().isEmpty() && !currentPage.d) {
                            z0bVar4 = z0bVar;
                        } else {
                            z0bVar.X1(2131232813, new hya(this, (byte) 12), xo6.M0(2131749911, str), false, true);
                            z0bVar4 = z0bVar;
                        }
                        z3 = true;
                    } else {
                        z0bVar4 = z0bVar;
                    }
                    if (z3) {
                        z0bVar4.z0();
                    }
                    c8 D0 = z0bVar4.D0(xo6.M0(2131750074, str));
                    c8 D02 = z0bVar4.D0(xo6.M0(2131750078, str));
                    c8 D03 = z0bVar4.D0(xo6.M0(2131750073, str));
                    c8 D04 = z0bVar4.D0(xo6.M0(2131750075, str));
                    if (w) {
                        z0bVar4.z0();
                        c8 D05 = z0bVar4.D0(xo6.M0(2131750080, str));
                        c8Var3 = z0bVar4.D0(xo6.M0(2131750079, str));
                        c8Var2 = D05;
                    } else {
                        c8Var2 = str;
                        c8Var3 = c8Var2;
                    }
                    pgb pgbVar2 = pgbVar;
                    rka rkaVar = new rka(c8Var, pgbVar2, D0, D02, D03, D04, w, c8Var2, c8Var3);
                    c8 c8Var4 = c8Var2;
                    c8 c8Var5 = c8Var3;
                    runnableArr[0] = rkaVar;
                    rkaVar.run();
                    sb9.l(D0, pgbVar2, runnableArr[0], 1);
                    sb9.l(D02, pgbVar2, runnableArr[0], 2);
                    sb9.l(D03, pgbVar2, runnableArr[0], 4);
                    sb9.l(D04, pgbVar2, runnableArr[0], 8);
                    if (w) {
                        sb9.l(c8Var4, pgbVar2, runnableArr[0], 256);
                        sb9.l(c8Var5, pgbVar2, runnableArr[0], 512);
                        return true;
                    }
                }
            }
            return false;
        } else if (i == 13 && a2 != null && a2.bot && a2.bot_has_main_app && a2.bot_can_edit && (czaVar = this.N) != null) {
            int itemsCount = czaVar.getItemsCount();
            if (itemsCount < eVar.getMessagesController().r4.H2.f()) {
                r11 = 0;
                czaVar2 = czaVar;
                b = 5;
                z0bVar.X1(2131232059, new hya(this, (byte) 4), xo6.M0(2131746278, null), false, true);
            } else {
                czaVar2 = czaVar;
                r11 = 0;
                b = 5;
            }
            if (itemsCount > 1 && !czaVar2.d()) {
                z0bVar.X1(2131232813, new hya(this, b), xo6.M0(2131746251, r11), false, true);
            }
            if (itemsCount > 0) {
                if (czaVar2.d()) {
                    i3 = 2131746249;
                } else {
                    i3 = 2131746250;
                }
                z0bVar.X1(2131232372, new hya(this, (byte) 6), xo6.M0(i3, r11), false, true);
            }
            if (!TextUtils.isEmpty(czaVar2.getCurrentLang())) {
                z0bVar.X1(2131232123, new hya(this, (byte) 7), xo6.a0(r11, r11, 2131746252, voc.G0(czaVar2.getCurrentLang(), r11, r11)), true, true);
                return true;
            }
        } else if (i == 11) {
            z0bVar.X1(2131232128, new hya(this, (byte) 8), xo6.M0(2131745423, null), false, true);
            z0bVar.z0();
            z0bVar.X1(2131232198, new hya(this, (byte) 9), xo6.M0(2131754383, null), false, true);
            z0bVar.X1(2131232123, new hya(this, (byte) 10), xo6.M0(2131751513, null), false, true);
            return true;
        } else {
            if ((i == 8 || z0(i)) && h) {
                r15 = 1;
                z0bVar2 = z0bVar;
                z0bVar2.X1(2131231778, new hya(this, (byte) 2), xo6.M0(2131744257, null), false, true);
                z0bVar2.z0();
            } else {
                z0bVar2 = z0bVar;
                r15 = 1;
            }
            i(z0bVar2);
            if (!km3.B(j)) {
                if (a2 == null || !a2.bot) {
                    z0bVar2.X1(2131232092, new lya(this, i, r15), xo6.M0(2131752585, null), false, true);
                    if (this.W0 != null && !y0() && (N0 = pq7.v1(currentAccount).N0(Long.valueOf(this.W0.id))) != null && (tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.edit_stories) {
                        z0bVar3 = z0bVar;
                        z0bVar3.X1(2131232066, new hya(this, (byte) 3), xo6.M0(2131747372, null), false, true);
                    } else {
                        z0bVar3 = z0bVar;
                    }
                    p1b[] p1bVarArr = this.i1;
                    if (!m0) {
                        p1b p1bVar = p1bVarArr[0];
                        if (!p1bVar.s || !p1bVar.r) {
                            boolean[] zArr = p1bVar.i;
                            if (zArr[0] && zArr[r15] && p1bVar.l) {
                                return r15;
                            }
                        }
                    }
                    z0bVar3.z0();
                    final c8 D06 = z0bVar3.D0(xo6.M0(2131748289, null));
                    final c8 D07 = z0bVar3.D0(xo6.M0(2131748288, null));
                    if (m0) {
                        final x1b B1 = B1(i);
                        if (B1 != null && (mpbVar = B1.s) != null) {
                            D06.setChecked(mpbVar.n);
                            D07.setChecked(B1.s.o);
                        }
                        D06.setOnClickListener(new View.OnClickListener(this) {
                            public final a2b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final x1b x1bVar = B1;
                                final c8 c8Var6 = D07;
                                final c8 c8Var7 = D06;
                                a2b a2bVar = this.b;
                                switch (b2) {
                                    case 0:
                                        a2bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                mpb mpbVar2;
                                                mpb mpbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                x1b x1bVar2 = x1bVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (x1bVar2 != null && (mpbVar2 = x1bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            mpbVar2.n = z4;
                                                            mpbVar2.o = z5;
                                                            mpbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (x1bVar2 != null && (mpbVar3 = x1bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            mpbVar3.n = z6;
                                                            mpbVar3.o = z7;
                                                            mpbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        a2bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                mpb mpbVar2;
                                                mpb mpbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                x1b x1bVar2 = x1bVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (x1bVar2 != null && (mpbVar2 = x1bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            mpbVar2.n = z4;
                                                            mpbVar2.o = z5;
                                                            mpbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (x1bVar2 != null && (mpbVar3 = x1bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            mpbVar3.n = z6;
                                                            mpbVar3.o = z7;
                                                            mpbVar3.d(true);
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
                        D07.setOnClickListener(new View.OnClickListener(this) {
                            public final a2b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view) {
                                byte b2 = r5;
                                final x1b x1bVar = B1;
                                final c8 c8Var6 = D06;
                                final c8 c8Var7 = D07;
                                a2b a2bVar = this.b;
                                switch (b2) {
                                    case 0:
                                        a2bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                mpb mpbVar2;
                                                mpb mpbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var6;
                                                c8 c8Var9 = c8Var7;
                                                x1b x1bVar2 = x1bVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (x1bVar2 != null && (mpbVar2 = x1bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            mpbVar2.n = z4;
                                                            mpbVar2.o = z5;
                                                            mpbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (x1bVar2 != null && (mpbVar3 = x1bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            mpbVar3.n = z6;
                                                            mpbVar3.o = z7;
                                                            mpbVar3.d(true);
                                                            return;
                                                        }
                                                        return;
                                                }
                                            }
                                        });
                                        return;
                                    default:
                                        a2bVar.E1(c8Var7, c8Var6, new Runnable() {
                                            @Override
                                            public final void run() {
                                                mpb mpbVar2;
                                                mpb mpbVar3;
                                                byte b3 = r4;
                                                c8 c8Var8 = c8Var7;
                                                c8 c8Var9 = c8Var6;
                                                x1b x1bVar2 = x1bVar;
                                                switch (b3) {
                                                    case 0:
                                                        if (x1bVar2 != null && (mpbVar2 = x1bVar2.s) != null) {
                                                            boolean z4 = c8Var9.getCheckView().a.q;
                                                            boolean z5 = c8Var8.getCheckView().a.q;
                                                            mpbVar2.n = z4;
                                                            mpbVar2.o = z5;
                                                            mpbVar2.d(true);
                                                            return;
                                                        }
                                                        return;
                                                    default:
                                                        if (x1bVar2 != null && (mpbVar3 = x1bVar2.s) != null) {
                                                            boolean z6 = c8Var9.getCheckView().a.q;
                                                            boolean z7 = c8Var8.getCheckView().a.q;
                                                            mpbVar3.n = z6;
                                                            mpbVar3.o = z7;
                                                            mpbVar3.d(true);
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
                    byte b2 = p1bVarArr[0].q;
                    if (b2 != 0 && b2 != r15) {
                        z = false;
                    } else {
                        z = r15;
                    }
                    D06.setChecked(z);
                    byte b3 = p1bVarArr[0].q;
                    if (b3 != 0 && b3 != 2) {
                        z2 = false;
                    } else {
                        z2 = r15;
                    }
                    D07.setChecked(z2);
                    D06.setOnClickListener(new View.OnClickListener(this) {
                        public final a2b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r4;
                            final c8 c8Var6 = D07;
                            final c8 c8Var7 = D06;
                            final a2b a2bVar = this.b;
                            switch (b4) {
                                case 0:
                                    a2bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            a2b a2bVar2 = a2bVar;
                                            switch (b5) {
                                                case 0:
                                                    a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    a2bVar2.y();
                                                    return;
                                                default:
                                                    a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    a2bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    a2bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            a2b a2bVar2 = a2bVar;
                                            switch (b5) {
                                                case 0:
                                                    a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    a2bVar2.y();
                                                    return;
                                                default:
                                                    a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    a2bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                            }
                        }
                    });
                    D07.setOnClickListener(new View.OnClickListener(this) {
                        public final a2b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b4 = r15;
                            final c8 c8Var6 = D06;
                            final c8 c8Var7 = D07;
                            final a2b a2bVar = this.b;
                            switch (b4) {
                                case 0:
                                    a2bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var6;
                                            c8 c8Var9 = c8Var7;
                                            a2b a2bVar2 = a2bVar;
                                            switch (b5) {
                                                case 0:
                                                    a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    a2bVar2.y();
                                                    return;
                                                default:
                                                    a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    a2bVar2.y();
                                                    return;
                                            }
                                        }
                                    });
                                    return;
                                default:
                                    a2bVar.E1(c8Var7, c8Var6, new Runnable() {
                                        @Override
                                        public final void run() {
                                            byte b5 = r4;
                                            byte b6 = 0;
                                            c8 c8Var8 = c8Var7;
                                            c8 c8Var9 = c8Var6;
                                            a2b a2bVar2 = a2bVar;
                                            switch (b5) {
                                                case 0:
                                                    a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 2 : (byte) 2;
                                                    a2bVar2.y();
                                                    return;
                                                default:
                                                    a2bVar2.i1[0].q = (c8Var9.getCheckView().a.q && c8Var8.getCheckView().a.q) ? (byte) 1 : (byte) 1;
                                                    a2bVar2.y();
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

    public final void M0(boolean z) {
        long j = this.d;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0 && !w0()) {
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = i2[i3];
                p1b[] p1bVarArr = this.i1;
                if (!p1bVarArr[i4].h || z) {
                    long j3 = this.c1;
                    if (!km3.B(j3)) {
                        p1bVarArr[i4].h = false;
                        TLMethod_messages_getSearchResultsPositions tLMethod_messages_getSearchResultsPositions = new TLMethod_messages_getSearchResultsPositions();
                        if (i4 == 0) {
                            byte b = p1bVarArr[i4].q;
                            if (b == 1) {
                                tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotos();
                            } else if (b == 2) {
                                tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterVideo();
                            } else {
                                tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
                            }
                        } else if (i4 == 1) {
                            tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterDocument();
                        } else if (i4 == 2) {
                            tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterRoundVoice();
                        } else {
                            tLMethod_messages_getSearchResultsPositions.filter = new TLRPC.TL_inputMessagesFilterMusic();
                        }
                        tLMethod_messages_getSearchResultsPositions.limit = 100;
                        e eVar = this.k1;
                        tLMethod_messages_getSearchResultsPositions.peer = eVar.getMessagesController().m1(j3);
                        if (i != 0 && eVar.getUserConfig().e() == j3) {
                            tLMethod_messages_getSearchResultsPositions.saved_peer_id = eVar.getMessagesController().m1(j);
                        }
                        ConnectionsManager.getInstance(eVar.getCurrentAccount()).bindRequestToGuid(ConnectionsManager.getInstance(eVar.getCurrentAccount()).sendRequest(tLMethod_messages_getSearchResultsPositions, new i17(this, p1bVarArr[i4].p, i4, (byte) 2)), eVar.getClassGuid());
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void M1(w0b w0bVar) {
        boolean z;
        boolean h1 = w0bVar.h.h1();
        if (h1) {
            w0bVar.h.setSectionsDrawBackground(this.R1);
        }
        if (this.R1 && !h1 && w0bVar.y != 15) {
            z = true;
        } else {
            z = false;
        }
        w0bVar.setDrawPageBackground(z);
        if (w0bVar.y == 15) {
            Drawable drawable = w0bVar.S;
            if (drawable == null) {
                drawable = w0bVar.getBackground();
            }
            Drawable d = s39.d(drawable, this.k1.getCurrentAccount(), this.c1, l8c.I.o());
            if (!this.R1) {
                w0bVar.setWallpaper(null);
                w0bVar.setBackground(d);
                w0bVar.setOutlineProvider(new tk((byte) 15));
                w0bVar.setClipToOutline(true);
                return;
            }
            w0bVar.setBackground(null);
            w0bVar.setClipToOutline(false);
            w0bVar.setWallpaper(d);
            return;
        }
        w0bVar.setClipToOutline(false);
        w0bVar.setBackground(null);
        w0bVar.setWallpaper(null);
    }

    public final void N(int i, uo9 uo9Var, boolean z) {
        a1b a1bVar;
        ArrayList arrayList = this.i1[i].e;
        int K0 = ((di6) uo9Var.getLayoutManager()).K0();
        if (K0 >= 0) {
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (K0 <= ((a1b) arrayList.get(i3)).b) {
                        a1bVar = (a1b) arrayList.get(i3);
                        break;
                    }
                    i3++;
                } else {
                    a1bVar = null;
                    break;
                }
            }
            if (a1bVar == null) {
                a1bVar = (a1b) y50.g(1, arrayList);
            }
            if (a1bVar != null) {
                B0(i, a1bVar.d, a1bVar.b + 1, z);
            }
        }
    }

    public final void N0(int i) {
        int i3;
        int i4 = 2;
        p1b[] p1bVarArr = this.i1;
        if (i == 0) {
            byte b = p1bVarArr[0].q;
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
        p1bVarArr[i].g = true;
        e eVar = this.k1;
        eVar.getMediaDataController().R0(this.c1, 50, 0, p1bVarArr[i].k, i3, this.d, 1, eVar.getClassGuid(), p1bVarArr[i].p, null, null);
    }

    public final void N1(w0b w0bVar) {
        boolean z;
        float f;
        int i;
        float f2;
        int i3 = w0bVar.y;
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
        FrameLayout.LayoutParams d = mgf.d(-1, -1.0f, 119, f, f3, f2, f2);
        d.topMargin = Y(w0bVar.y) + d.topMargin;
        ViewGroup.LayoutParams layoutParams = w0bVar.n.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.leftMargin == d.leftMargin && layoutParams2.topMargin == d.topMargin && layoutParams2.rightMargin == d.rightMargin && layoutParams2.bottomMargin == d.bottomMargin && layoutParams2.gravity == d.gravity) {
                return;
            }
        }
        w0bVar.n.setLayoutParams(d);
    }

    public final void O(int i) {
        ((WindowManager) org.telegram.messenger.a.b.getSystemService("window")).getDefaultDisplay().getRotation();
        if (i == 0) {
            if (!cn.S1() && org.telegram.messenger.a.b.getResources().getConfiguration().orientation == 2) {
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
            w0b[] w0bVarArr = this.b0;
            if (i < w0bVarArr.length) {
                int childCount = w0bVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = w0bVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof aya) {
                        ((aya) childAt).b(false, z);
                    } else if (childAt instanceof d2b) {
                        ((d2b) childAt).j(false, z);
                    } else if (childAt instanceof dya) {
                        ((dya) childAt).f(false, z);
                    } else if (childAt instanceof wxa) {
                        ((wxa) childAt).e(false, z);
                    } else if (childAt instanceof t13) {
                        ((t13) childAt).c(false, z);
                    } else if (childAt instanceof cm3) {
                        ((cm3) childAt).a0(false, z);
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
        cza czaVar;
        if (!o0()) {
            return xo6.M0(2131752960, null);
        }
        if (z && (czaVar = this.N) != null) {
            return czaVar.getBotPreviewsSubtitle();
        }
        k0b k0bVar = this.S;
        if (k0bVar != null && k0bVar.s != null) {
            i = 0;
            i3 = 0;
            for (int i4 = 0; i4 < k0bVar.s.i.size(); i4++) {
                fi7 fi7Var = (fi7) k0bVar.s.i.get(i4);
                TL_stories.StoryItem storyItem = fi7Var.l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    if (fi7.W4(messageMedia.document)) {
                        i3++;
                    } else if (fi7Var.l.media.photo != null) {
                        i++;
                    }
                }
            }
        } else {
            i = 0;
            i3 = 0;
        }
        if (i == 0 && i3 == 0) {
            return xo6.M0(2131752960, null);
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            sb.append(xo6.G(i, "Images", new Object[0]));
        }
        if (i3 > 0) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(xo6.G(i3, "Videos", new Object[0]));
        }
        return sb.toString();
    }

    public final void P1(float f) {
        t7 t7Var = this.d0;
        if (t7Var == null) {
            return;
        }
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[1];
        float f2 = 0.0f;
        if (w0bVar != null && w0bVar.y == 11) {
            f2 = 0.0f + f;
        }
        int i = 0;
        w0b w0bVar2 = w0bVarArr[0];
        if (w0bVar2 != null && w0bVar2.y == 11) {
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

    public final w0b Q(int i) {
        int i3 = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i3 < w0bVarArr.length) {
                w0b w0bVar = w0bVarArr[i3];
                if (w0bVar != null && w0bVar.y == i) {
                    return w0bVar;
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
        w0b w0bVar = this.b0[1];
        if (w0bVar == null || w0bVar.y != 11) {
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
        scaleX.scaleY(f3).withEndAction(new rya(this, z, (byte) 0)).setDuration(420L).setInterpolator(m93.h).start();
    }

    public final void R0() {
        mpb mpbVar;
        mpb mpbVar2;
        this.w1.a();
        k0b k0bVar = this.S;
        if (k0bVar != null && (mpbVar2 = k0bVar.s) != null && mpbVar2 != null) {
            mpbVar2.z(k0bVar.w);
        }
        m0b m0bVar = this.T;
        if (m0bVar != null && (mpbVar = m0bVar.s) != null && mpbVar != null) {
            mpbVar.z(m0bVar.w);
        }
        for (z1b z1bVar : this.b2.values()) {
            y1b y1bVar = z1bVar.c;
            mpb mpbVar3 = y1bVar.s;
            if (mpbVar3 != null && mpbVar3 != null) {
                mpbVar3.z(y1bVar.w);
            }
        }
    }

    public final void R1() {
        boolean z;
        int i;
        mpb mpbVar;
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
                    fi7 fi7Var = (fi7) sparseArrayArr[0].valueAt(i4);
                    k0b k0bVar = this.S;
                    if (k0bVar != null && (mpbVar = k0bVar.s) != null && !mpbVar.m(fi7Var.i1())) {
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

    public final void S0(int i, View view, fi7 fi7Var, int i3) {
        TLRPC.WebPage webPage;
        String str;
        char c;
        int i4;
        int i5;
        boolean z;
        if (fi7Var != null && !s0()) {
            gza gzaVar = this.P;
            if (gzaVar == null || !gzaVar.f) {
                int i6 = 0;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                i6 = 0;
                String str2 = null;
                mpb mpbVar = null;
                if (this.r1) {
                    int i7 = 8;
                    if (i3 != 8 || p()) {
                        if (fi7.E0(fi7Var.k) == this.c1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        SparseArray[] sparseArrayArr = this.S0;
                        if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                            sparseArrayArr[c].remove(fi7Var.i1());
                            if (!fi7Var.s(null, false)) {
                                this.T0--;
                            }
                        } else {
                            if (sparseArrayArr[1].size() + sparseArrayArr[0].size() < 100) {
                                sparseArrayArr[c].put(fi7Var.i1(), fi7Var);
                                if (!fi7Var.s(null, false)) {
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
                        if (view instanceof aya) {
                            aya ayaVar = (aya) view;
                            if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                                z2 = true;
                            }
                            ayaVar.b(z2, true);
                        } else if (view instanceof e2b) {
                            e2b e2bVar = (e2b) view;
                            if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            e2bVar.b(0, z, true);
                        } else if (view instanceof dya) {
                            dya dyaVar = (dya) view;
                            if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                                z3 = true;
                            }
                            dyaVar.f(z3, true);
                        } else if (view instanceof wxa) {
                            wxa wxaVar = (wxa) view;
                            if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                                z4 = true;
                            }
                            wxaVar.e(z4, true);
                        } else if (view instanceof t13) {
                            t13 t13Var = (t13) view;
                            if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                                z5 = true;
                            }
                            t13Var.c(z5, true);
                        } else if (view instanceof d2b) {
                            d2b d2bVar = (d2b) view;
                            if (sparseArrayArr[c].indexOfKey(fi7Var.i1()) >= 0) {
                                z6 = true;
                            }
                            d2bVar.j(z6, true);
                        }
                    } else {
                        return;
                    }
                } else {
                    nza nzaVar = this.g1;
                    p1b[] p1bVarArr = this.i1;
                    e eVar = this.k1;
                    if (i3 == 0) {
                        p1b p1bVar = p1bVarArr[i3];
                        int i8 = i - p1bVar.m;
                        if (i8 >= 0 && i8 < p1bVar.a.size()) {
                            PhotoViewer.r0().U1(null, eVar, null);
                            PhotoViewer.r0().o1(p1bVarArr[i3].a, i8, this.c1, this.V0, this.d, nzaVar);
                        }
                    } else if (i3 != 2 && i3 != 4) {
                        if (i3 == 5) {
                            PhotoViewer.r0().U1(null, eVar, null);
                            int indexOf = p1bVarArr[i3].a.indexOf(fi7Var);
                            if (indexOf < 0) {
                                PhotoViewer.r0().o1(yz6.r(fi7Var), 0, 0L, 0L, 0L, nzaVar);
                            } else {
                                PhotoViewer.r0().o1(p1bVarArr[i3].a, indexOf, this.c1, this.V0, this.d, nzaVar);
                            }
                        } else if (i3 == 1) {
                            if (view instanceof aya) {
                                aya ayaVar2 = (aya) view;
                                TLRPC.Document I0 = fi7Var.I0();
                                if (ayaVar2.K) {
                                    if (fi7Var.x()) {
                                        PhotoViewer.r0().U1(null, eVar, null);
                                        int indexOf2 = p1bVarArr[i3].a.indexOf(fi7Var);
                                        if (indexOf2 < 0) {
                                            PhotoViewer.r0().o1(yz6.r(fi7Var), 0, 0L, 0L, 0L, nzaVar);
                                            return;
                                        }
                                        PhotoViewer.r0().o1(p1bVarArr[i3].a, indexOf2, this.c1, this.V0, this.d, nzaVar);
                                        return;
                                    }
                                    cn.u2(fi7Var, eVar.getParentActivity(), eVar);
                                } else if (!ayaVar2.J) {
                                    fi7 message = ayaVar2.getMessage();
                                    message.P = true;
                                    eVar.getFileLoader().a0(I0, message, 0, 0);
                                    ayaVar2.f(true);
                                } else {
                                    eVar.getFileLoader().g(I0);
                                    ayaVar2.f(true);
                                }
                            }
                        } else if (i3 == 3) {
                            try {
                                if (fi7.r1(fi7Var.k) != null) {
                                    webPage = fi7.r1(fi7Var.k).webpage;
                                } else {
                                    webPage = null;
                                }
                                if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                    if (webPage.cached_page != null) {
                                        LaunchActivity launchActivity = LaunchActivity.O1;
                                        if (launchActivity == null || launchActivity.P() == null || LaunchActivity.O1.P().k(fi7Var) == null) {
                                            eVar.createArticleViewer(false).L(fi7Var, null, null, null);
                                            return;
                                        }
                                        return;
                                    }
                                    String str3 = webPage.embed_url;
                                    if (str3 != null && str3.length() != 0) {
                                        n24.E0(eVar, fi7Var, this.g1, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                        return;
                                    }
                                    str = webPage.url;
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    ArrayList arrayList = ((dya) view).I;
                                    if (arrayList.size() > 0) {
                                        str2 = ((CharSequence) arrayList.get(0)).toString();
                                    }
                                    str = str2;
                                }
                                if (str != null) {
                                    e1(str);
                                }
                            } catch (Exception e) {
                                tk4.g(e, true);
                            }
                        } else if (m0(i3)) {
                            x1b B1 = B1(i3);
                            if (B1 != null) {
                                mpbVar = B1.s;
                            }
                            if (mpbVar != null) {
                                lwb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
                                Context context = getContext();
                                int i1 = fi7Var.i1();
                                cqb a = cqb.a(this.b0[0].h);
                                a.e = new wka(mpbVar, (byte) 4);
                                if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                                    i6 = cn.M(68.0f);
                                }
                                a.s += i6;
                                orCreateStoryViewer.G(context, i1, mpbVar, a);
                            } else {
                                return;
                            }
                        }
                    } else if (view instanceof wxa) {
                        ((wxa) view).a();
                    }
                }
                I1();
            }
        }
    }

    public void S1(boolean r48) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2b.S1(boolean):void");
    }

    public final int T(boolean z) {
        int i;
        int i3 = this.O1 + this.U1;
        if (z) {
            i = cn.M(52.0f);
        } else {
            i = 0;
        }
        return i3 + i;
    }

    public final boolean T0(fi7 fi7Var, View view, int i, boolean z) {
        gza gzaVar;
        char c;
        int i3;
        int i4;
        int i5;
        final TL_stories.StoryItem storyItem;
        k0b k0bVar;
        mpb mpbVar;
        if (!this.r1) {
            e eVar = this.k1;
            if (eVar.getParentActivity() != null && fi7Var != null && ((gzaVar = this.P) == null || !gzaVar.f)) {
                cn.x1(eVar.getParentActivity().getCurrentFocus());
                long j = this.c1;
                if (z && ((z0(getClosestTab()) || getClosestTab() == 8) && !this.r1)) {
                    if (view instanceof d2b) {
                        d2b d2bVar = (d2b) view;
                        d2bVar.k(d2bVar.r, d2bVar.n, true);
                    }
                    TL_stories.StoryItem storyItem2 = fi7Var.l;
                    if (storyItem2 != null) {
                        HashSet hashSet = new HashSet();
                        ArrayList<Integer> arrayList = storyItem2.albums;
                        if (arrayList != null) {
                            hashSet.addAll(arrayList);
                        }
                        boolean z0 = z0(getClosestTab());
                        g76 L = g76.L(eVar, view);
                        g76 M = L.M();
                        M.b(2131231249, xo6.M0(2131753710, null), new yq1(L, (byte) 0), false);
                        M.k();
                        g76.e(M, getStoriesController().A(j, true), hashSet, true, new sta(this, storyItem2, L, (byte) 2), new gx0(this, hashSet, storyItem2, L, (byte) 22));
                        L.b(2131231778, xo6.M0(2131744255, null), new u30(L, M, (byte) 12), false);
                        L.k();
                        L.b(2131232372, xo6.M0(2131744239, null), new qxa(this, fi7Var, view, i, (byte) 2), false);
                        if (z0) {
                            int y1 = y1(getClosestTab());
                            String v = getStoriesController().v(y1, j);
                            L.b(2131232813, xo6.M0(2131744240, null), new lya(this, y1, (byte) 4), false);
                            storyItem = storyItem2;
                            L.b(2131232344, xo6.M0(2131744241, null), new qxa(this, y1, storyItem, v, (byte) 3), false);
                        } else {
                            storyItem = storyItem2;
                            if (getClosestTab() == 8 && (k0bVar = this.S) != null && (mpbVar = k0bVar.s) != null) {
                                if (mpbVar.m(storyItem.id)) {
                                    L.b(2131231008, xo6.M0(2131744237, null), new Runnable(this) {
                                        public final a2b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            a2b a2bVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a2bVar.u1, a2bVar.getContext());
                                                    String M0 = xo6.M0(2131751410, null);
                                                    ef efVar = alertDialog$Builder.a;
                                                    efVar.V = M0;
                                                    efVar.X = xo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(xo6.M0(2131751521, null), new yya(a2bVar, storyItem3));
                                                    alertDialog$Builder.g(xo6.M0(2131752532, null), new vga((byte) 11));
                                                    efVar.show();
                                                    efVar.i();
                                                    return;
                                                case 1:
                                                    a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    a2bVar.I0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                } else {
                                    L.b(2131231004, xo6.M0(2131744242, null), new Runnable(this) {
                                        public final a2b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b = r3;
                                            TL_stories.StoryItem storyItem3 = storyItem;
                                            a2b a2bVar = this.b;
                                            switch (b) {
                                                case 0:
                                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a2bVar.u1, a2bVar.getContext());
                                                    String M0 = xo6.M0(2131751410, null);
                                                    ef efVar = alertDialog$Builder.a;
                                                    efVar.V = M0;
                                                    efVar.X = xo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                                    alertDialog$Builder.j(xo6.M0(2131751521, null), new yya(a2bVar, storyItem3));
                                                    alertDialog$Builder.g(xo6.M0(2131752532, null), new vga((byte) 11));
                                                    efVar.show();
                                                    efVar.i();
                                                    return;
                                                case 1:
                                                    a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                                    return;
                                                case 2:
                                                    a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                                    return;
                                                default:
                                                    a2bVar.I0(storyItem3);
                                                    return;
                                            }
                                        }
                                    }, false);
                                }
                            }
                            L.b(2131232066, xo6.M0(2131744247, null), new Runnable(this) {
                                public final a2b b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    TL_stories.StoryItem storyItem3 = storyItem;
                                    a2b a2bVar = this.b;
                                    switch (b) {
                                        case 0:
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a2bVar.u1, a2bVar.getContext());
                                            String M0 = xo6.M0(2131751410, null);
                                            ef efVar = alertDialog$Builder.a;
                                            efVar.V = M0;
                                            efVar.X = xo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                            alertDialog$Builder.j(xo6.M0(2131751521, null), new yya(a2bVar, storyItem3));
                                            alertDialog$Builder.g(xo6.M0(2131752532, null), new vga((byte) 11));
                                            efVar.show();
                                            efVar.i();
                                            return;
                                        case 1:
                                            a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                            return;
                                        case 2:
                                            a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                            return;
                                        default:
                                            a2bVar.I0(storyItem3);
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232123, xo6.M0(2131751521, null), new Runnable(this) {
                            public final a2b b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r3;
                                TL_stories.StoryItem storyItem3 = storyItem;
                                a2b a2bVar = this.b;
                                switch (b) {
                                    case 0:
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a2bVar.u1, a2bVar.getContext());
                                        String M0 = xo6.M0(2131751410, null);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.V = M0;
                                        efVar.X = xo6.G(1, "DeleteStoriesSubtitle", new Object[0]);
                                        alertDialog$Builder.j(xo6.M0(2131751521, null), new yya(a2bVar, storyItem3));
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), new vga((byte) 11));
                                        efVar.show();
                                        efVar.i();
                                        return;
                                    case 1:
                                        a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), false);
                                        return;
                                    case 2:
                                        a2bVar.g1(new ArrayList(Collections.singletonList(Integer.valueOf(storyItem3.id))), true);
                                        return;
                                    default:
                                        a2bVar.I0(storyItem3);
                                        return;
                                }
                            }
                        }, true);
                        L.i = (byte) 3;
                        L.u = true;
                        L.v = true;
                        L.S = true;
                        L.T = (byte) 3;
                        Point point = cn.q;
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
                    if (fi7.E0(fi7Var.k) == j) {
                        c = 0;
                    } else {
                        c = 1;
                    }
                    SparseArray[] sparseArrayArr = this.S0;
                    sparseArrayArr[c].put(fi7Var.i1(), fi7Var);
                    if (!fi7Var.s(null, false)) {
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
                        cn.y(view2);
                        arrayList2.add(ObjectAnimator.ofFloat(view2, View.SCALE_Y, 0.1f, 1.0f));
                        i6++;
                    }
                    animatorSet.playTogether(arrayList2);
                    animatorSet.setDuration(250L);
                    animatorSet.start();
                    this.U0 = false;
                    if (view instanceof aya) {
                        ((aya) view).b(true, true);
                    } else if (view instanceof e2b) {
                        ((e2b) view).b(i, true, true);
                    } else if (view instanceof dya) {
                        ((dya) view).f(true, true);
                    } else if (view instanceof wxa) {
                        ((wxa) view).e(true, true);
                    } else if (view instanceof t13) {
                        ((t13) view).c(true, true);
                    } else if (view instanceof d2b) {
                        ((d2b) view).j(true, true);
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
        w0b w0bVar = this.b0[0];
        if (r0(w0bVar)) {
            gi5 gi5Var = w0bVar.O;
            fi5 fi5Var = gi5Var.b;
            uo9 uo9Var = gi5Var.a;
            if (gi5Var.e == 0 && gi5Var.c.g(i3) >= 0 && uo9Var.getWidth() > 0 && uo9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(uo9Var.getHeight(), fi5Var.M()));
                float height2 = uo9Var.getHeight() - uo9Var.getPaddingBottom();
                float width = uo9Var.getWidth() / 2.0f;
                if (height2 > max) {
                    height = (max + height2) / 2.0f;
                } else {
                    height = uo9Var.getHeight() / 2.0f;
                }
                if (fi5Var.x(height)) {
                    hi5 hi5Var = gi5Var.d;
                    if (hi5Var.e == 2) {
                        hi5Var.e = (byte) 3;
                        hi5Var.g = -1;
                        hi5Var.f = -1;
                    }
                    if (gi5Var.b(width, height)) {
                        gi5Var.l(i3);
                        return;
                    }
                }
            }
        }
        this.f1[i] = i3;
        if (r0(w0bVar)) {
            w0bVar.s.x1(i3);
            w0bVar.h.e0();
            cn.Z3(w0bVar.h);
        }
    }

    public final int U(int i) {
        int i3;
        int Y = Y(i) + cn.M(54.0f) + this.S1 + this.T1 + this.e2;
        int i4 = 0;
        if (i == 9) {
            i3 = cn.M(64.0f);
        } else {
            i3 = 0;
        }
        int i5 = Y + i3;
        if (i == 0 || m0(i)) {
            i4 = cn.M(2.0f);
        }
        return i5 + i4;
    }

    public boolean U0(TLRPC.ChatParticipant chatParticipant, boolean z, View view) {
        return false;
    }

    public final Boolean U1(View view, View view2) {
        if (!s0()) {
            w0b[] w0bVarArr = this.b0;
            boolean z = false;
            w0b w0bVar = w0bVarArr[0];
            if (w0bVar != null) {
                boolean m0 = m0(w0bVar.y);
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
                        yxa.C(S);
                    } else if (X(w0bVarArr[0].y) >= 5 || z0(w0bVarArr[0].y)) {
                        yxa.G(S);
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
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[1];
        if (w0bVar != null && h0(w0bVar.y)) {
            f2 = 0.0f + f;
        }
        w0b w0bVar2 = w0bVarArr[0];
        if (w0bVar2 != null && h0(w0bVar2.y)) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final void V0(float f) {
        w0b w0bVar;
        int i;
        int i3;
        w0b w0bVar2;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        w0b[] w0bVarArr = this.b0;
        if (i4 != 0 || w0bVarArr[1].getVisibility() == 0) {
            if (this.a1) {
                w0bVarArr[0].setTranslationX((-f) * w0bVar2.getMeasuredWidth());
                w0bVarArr[1].setTranslationX(w0bVarArr[0].getMeasuredWidth() - (w0bVarArr[0].getMeasuredWidth() * f));
            } else {
                w0bVarArr[0].setTranslationX(w0bVar.getMeasuredWidth() * f);
                w0bVarArr[1].setTranslationX((w0bVarArr[0].getMeasuredWidth() * f) - w0bVarArr[0].getMeasuredWidth());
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
                w0b w0bVar3 = w0bVarArr[0];
                w0bVarArr[0] = w0bVarArr[1];
                w0bVarArr[1] = w0bVar3;
                w0bVar3.setVisibility(8);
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
            w0b[] w0bVarArr = this.b0;
            boolean z = false;
            w0b w0bVar = w0bVarArr[0];
            if (w0bVar != null) {
                if (!this.d1 || !m0(w0bVar.y)) {
                    boolean m0 = m0(w0bVarArr[0].y);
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
                            yxa.C(S);
                        } else if (X(w0bVarArr[0].y) >= 5 || z0(w0bVarArr[0].y)) {
                            yxa.G(S);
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
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[1];
        if (w0bVar != null && v0(w0bVar.y) && w0bVarArr[1].y != 11) {
            f2 = 0.0f + f;
        }
        w0b w0bVar2 = w0bVarArr[0];
        if (w0bVar2 != null && v0(w0bVar2.y) && w0bVarArr[0].y != 11) {
            return (1.0f - f) + f2;
        }
        return f2;
    }

    public final int X(int i) {
        x1b B1;
        mpb mpbVar;
        if (m0(i) && (B1 = B1(i)) != null && (mpbVar = B1.s) != null) {
            return mpbVar.g();
        }
        return 0;
    }

    public final int Y(int i) {
        float f;
        gza gzaVar = this.P;
        if (gzaVar != null && (z0(i) || i == 8)) {
            f = gzaVar.getVisibilityFactor() * cn.M(40.0f);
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
        v1b v1bVar = this.T.x;
        if (v1bVar != null) {
            if (z && getClosestTab() == 9) {
                z4 = true;
            } else {
                z4 = false;
            }
            v1bVar.b(z4);
        }
        v1b v1bVar2 = this.S.x;
        if (v1bVar2 != null) {
            if (z && getClosestTab() == 8) {
                z3 = true;
            } else {
                z3 = false;
            }
            v1bVar2.b(z3);
        }
        for (z1b z1bVar : this.b2.values()) {
            y1b y1bVar = z1bVar.c;
            if (y1bVar.s != null) {
                v1b v1bVar3 = y1bVar.x;
                if (z && getClosestTab() == z1bVar.a) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v1bVar3.b(z2);
            }
        }
        t7 t7Var = this.e0;
        if (t7Var != null) {
            wza wzaVar = this.A0;
            if (wzaVar != null && wzaVar.a() && getSelectedTab() == 11) {
                i = 2131745427;
            } else {
                i = 2131745395;
            }
            t7Var.setSearchFieldHint(xo6.M0(i, null));
        }
        C();
        B(true, true);
    }

    public void Z0(float f) {
        Q0();
    }

    public final void a1(int i, long j, e eVar) {
        new xka(eVar, j, this.f1[1], new g18(this, j, i, (byte) 2)).show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.ui));
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.si));
        hashSet.add(Integer.valueOf(l8c.ti));
        hashSet.add(Integer.valueOf(l8c.E6));
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.kj));
        hashSet.add(Integer.valueOf(l8c.ri));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.di));
        hashSet.add(Integer.valueOf(l8c.Y6));
        hashSet.add(Integer.valueOf(l8c.Z6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.r7));
        hashSet.add(Integer.valueOf(l8c.n7));
        hashSet.add(Integer.valueOf(l8c.q7));
        hashSet.add(Integer.valueOf(l8c.Vd));
        hashSet.add(Integer.valueOf(l8c.hd));
    }

    public final float b0(int i, boolean z) {
        float width = getWidth();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i3 >= w0bVarArr.length) {
                break;
            }
            w0b w0bVar = w0bVarArr[i3];
            if (w0bVar != null) {
                int i5 = w0bVar.y;
                if ((z && i == 8 && z0(i5)) || i5 == i) {
                    i4++;
                    width = w0bVarArr[i3].getTranslationX();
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
        el.s0(eVar, xo6.M0(2131751521, null), cn.W2(xo6.a0(null, null, 2131744245, getStoriesController().v(i, j))), xo6.M0(2131751521, null), true, new i12(this, j, i, (byte) 6));
    }

    public final float c0(int i, boolean z) {
        float f = 0.0f;
        int i3 = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i3 < w0bVarArr.length) {
                w0b w0bVar = w0bVarArr[i3];
                if (w0bVar != null) {
                    int i4 = w0bVar.y;
                    if ((z && i == 8 && z0(i4)) || i4 == i) {
                        f = (1.0f - Math.abs(w0bVarArr[i3].getTranslationX() / getWidth())) + f;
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
        h8c resourceProvider = eVar.getResourceProvider();
        gh ghVar = new gh(this, j, i, (byte) 6);
        Pattern pattern = el.a;
        el.O(context, eVar, xo6.M0(2131744232, null), xo6.M0(2131744231, null), xo6.M0(2131744230, null), v, 12, xo6.M0(2131745839, null), resourceProvider, ghVar);
    }

    public final int d0(int i) {
        h8c h8cVar = this.u1;
        if (h8cVar != null) {
            return h8cVar.h(i);
        }
        return l8c.v0(null, i, false);
    }

    public final void d1(int i, boolean z) {
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr[0].y == i) {
            return;
        }
        w0b w0bVar = w0bVarArr[1];
        w0bVar.y = i;
        w0bVar.setVisibility(0);
        j0();
        D1(true);
        this.a1 = z;
        Y0();
        m(!v0(i));
        L1(true);
    }

    @Override
    public final void didReceivedNotification(int r43, int r44, java.lang.Object... r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2b.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yza yzaVar = this.z0;
        if (yzaVar != null) {
            canvas.save();
            canvas.translate(yzaVar.getX(), yzaVar.getY());
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        vza vzaVar = this.I0;
        if (vzaVar != null) {
            int i = vzaVar.a0;
            if ((i == 3 || i == 1) && this.G0 == null) {
                canvas.save();
                canvas.translate(vzaVar.getX(), vzaVar.getY());
                vzaVar.setDrawOverlay(true);
                vzaVar.draw(canvas);
                vzaVar.setDrawOverlay(false);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        if (this.R1 && (view instanceof w0b) && this.V1 < this.T1) {
            canvas.save();
            canvas.clipRect(0, -this.V1, getWidth(), getHeight() + this.U1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        } else if (view == this.I0 && this.G0 == null) {
            canvas.save();
            w0b[] w0bVarArr = this.b0;
            float top = w0bVarArr[0].getTop();
            gza gzaVar = this.P;
            if (gzaVar != null && ((i = w0bVarArr[0].y) == 8 || z0(i))) {
                top -= gzaVar.getVisualHeight();
            }
            canvas.clipRect(0.0f, top, view.getMeasuredWidth(), view.getMeasuredHeight() + top + cn.M(12.0f));
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    public final void e1(String str) {
        boolean H3 = cn.H3(str);
        e eVar = this.k1;
        if (H3) {
            el.n0(eVar, str, true, true);
        } else {
            m31.u(eVar.getParentActivity(), str);
        }
    }

    public final void f(View view) {
        w0b[] w0bVarArr = this.b0;
        addView(view, Math.max(indexOfChild(w0bVarArr[0]), indexOfChild(w0bVarArr[1])) + 1, mgf.e(-1, 0, 48));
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
                spannableStringBuilder.append((CharSequence) xo6.M0(2131746263, null));
            } else {
                spannableStringBuilder.append((CharSequence) "c");
                this.N1.setSpan(new pr2(2131231152, 0), 0, 1, 33);
                this.N1.append((CharSequence) "  ").append((CharSequence) xo6.M0(2131744259, null));
            }
        }
        return this.N1;
    }

    public final boolean g0() {
        SparseArray[] sparseArrayArr;
        fi7 fi7Var;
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
                if (num.intValue() > 0 && (fi7Var = (fi7) sparseArrayArr[i].get(num.intValue())) != null && (message = fi7Var.k) != null && message.noforwards) {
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
        k0b k0bVar = this.S;
        if (k0bVar != null && k0bVar.s != null) {
            e eVar = this.k1;
            if (z && arrayList.size() > eVar.getMessagesController().r4.E2.f()) {
                y50.w(xo6.G(eVar.getMessagesController().r4.E2.f(), "StoriesPinLimit", new Object[0]), d61.b0(eVar), 2131623982, 36);
                return;
            }
            mpb mpbVar = k0bVar.s;
            int i = mpbVar.c;
            ArrayList arrayList2 = mpbVar.g;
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
            if (arrayList3.size() > pq7.v1(i).r4.E2.f()) {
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
                    mpbVar.d(true);
                    TLMethod_stories_togglePinnedToTop tLMethod_stories_togglePinnedToTop = new TLMethod_stories_togglePinnedToTop();
                    tLMethod_stories_togglePinnedToTop.id.addAll(arrayList2);
                    tLMethod_stories_togglePinnedToTop.peer = pq7.v1(i).m1(mpbVar.d);
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_togglePinnedToTop, new lj2((byte) 11));
                }
                z4 = z2;
            }
            if (z4) {
                y50.w(xo6.G(eVar.getMessagesController().r4.E2.f(), "StoriesPinLimit", new Object[0]), d61.b0(eVar), 2131623982, 36);
            } else if (z) {
                d61.b0(eVar).I(2131624071, cn.W2(xo6.G(arrayList.size(), "StoriesPinned", new Object[0])), xo6.G(arrayList.size(), "StoriesPinnedText", new Object[0])).j();
            } else {
                y50.w(xo6.G(arrayList.size(), "StoriesUnpinned", new Object[0]), d61.b0(eVar), 2131624077, 36);
            }
        }
    }

    public SparseArray<fi7> getActionModeSelected() {
        return this.S0[0];
    }

    public float getBottomButtonStoriesVisibility() {
        w0b w0bVar;
        w0b w0bVar2;
        boolean z;
        boolean z2;
        mpb mpbVar;
        mpb mpbVar2;
        float f = 1.0f;
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr != null && (w0bVar = w0bVarArr[0]) != null && (w0bVar2 = w0bVarArr[1]) != null && w0bVar.r != null && w0bVar2.r != null) {
            int i = w0bVar.y;
            int i3 = w0bVar2.y;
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
                float visibilityFactor = 1.0f - w0bVarArr[0].r.getVisibilityFactor();
                float visibilityFactor2 = 1.0f - w0bVarArr[1].r.getVisibilityFactor();
                x1b B1 = B1(w0bVarArr[0].y);
                if (i == 8 || (B1 != null && (mpbVar2 = B1.s) != null && mpbVar2.g() > 0)) {
                    visibilityFactor = 1.0f;
                }
                x1b B12 = B1(i3);
                if (i3 != 8 && (B12 == null || (mpbVar = B12.s) == null || mpbVar.g() <= 0)) {
                    f = visibilityFactor2;
                }
                if (!z) {
                    visibilityFactor = f;
                }
                if (!z2) {
                    f = visibilityFactor;
                }
                return cn.V1(visibilityFactor, f, Math.abs(w0bVarArr[0].getTranslationX() / w0bVarArr[0].getMeasuredWidth()));
            }
        }
        return 1.0f;
    }

    public int getClosestTab() {
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[1];
        if (w0bVar != null && w0bVar.getVisibility() == 0) {
            if (this.Z0 && !this.b1) {
                return w0bVarArr[1].y;
            }
            if (Math.abs(w0bVarArr[1].getTranslationX()) < w0bVarArr[1].getMeasuredWidth() / 2.0f) {
                return w0bVarArr[1].y;
            }
        }
        return getSelectedTab();
    }

    public uo9 getCurrentListView() {
        i0b i0bVar;
        w0b w0bVar = this.b0[0];
        int i = w0bVar.y;
        if (i == 13) {
            return this.N.getCurrentListView();
        }
        if (i == 14) {
            return this.O.getCurrentListView();
        }
        if (i == 12 && (i0bVar = this.M) != null) {
            return i0bVar.a.E0;
        }
        return w0bVar.h;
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

    public yj9 getSearchOptionsItem() {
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
        gza gzaVar = this.P;
        if (gzaVar != null && currentTabId == 8) {
            int currentAlbumId = gzaVar.getCurrentAlbumId();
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
            w0b[] w0bVarArr = this.b0;
            if (i < w0bVarArr.length) {
                w0b w0bVar = w0bVarArr[i];
                if (w0bVar != null) {
                    f = ((1.0f - Math.abs(w0bVar.getTranslationX() / getWidth())) * w0bVar.y) + f;
                }
                i++;
            } else {
                return f;
            }
        }
    }

    public ArrayList<p9c> getThemeDescriptions() {
        ArrayList<p9c> arrayList = new ArrayList<>();
        arrayList.add(new p9c(this.r0, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.t6));
        int i = l8c.t8;
        arrayList.add(new p9c(this.c0, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        t7 t7Var = this.l0;
        if (t7Var != null) {
            arrayList.add(new p9c(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        }
        t7 t7Var2 = this.k0;
        if (t7Var2 != null) {
            arrayList.add(new p9c(t7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        }
        Drawable[] drawableArr = {this.u0};
        int i3 = l8c.s8;
        ImageView imageView = this.t0;
        arrayList.add(new p9c(imageView, 8, (Class[]) null, (Paint) null, drawableArr, (o9c) null, i3));
        arrayList.add(new p9c(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.s0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.z0, 0, new Class[]{ScrollSlidingTextTabStrip.class}, new String[]{"selectorDrawable"}, (Drawable[]) null, (o9c) null, l8c.pi));
        yza yzaVar = this.z0;
        arrayList.add(new p9c(yzaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.oi));
        arrayList.add(new p9c(yzaVar.getTabsContainer(), 262148, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.ni));
        arrayList.add(new p9c(yzaVar.getTabsContainer(), 65568, new Class[]{TextView.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.qi));
        vza vzaVar = this.I0;
        if (vzaVar != null) {
            arrayList.add(new p9c(vzaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (o9c) null, l8c.p7));
            arrayList.add(new p9c(vzaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (o9c) null, l8c.o7));
            arrayList.add(new p9c(vzaVar, 262145, new Class[]{FragmentContextView.class}, new String[]{"frameLayout"}, (Drawable[]) null, (o9c) null, l8c.s7));
            arrayList.add(new p9c(vzaVar, 262148, new Class[]{FragmentContextView.class}, new String[]{"titleTextView"}, (Drawable[]) null, (o9c) null, l8c.u7));
        }
        final int i4 = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i4 < w0bVarArr.length) {
                o9c o9cVar = new o9c() {
                    @Override
                    public final void b() {
                        w0b[] w0bVarArr2 = a2b.this.b0;
                        int i5 = i4;
                        kza kzaVar = w0bVarArr2[i5].h;
                        if (kzaVar != null) {
                            int childCount = kzaVar.getChildCount();
                            for (int i6 = 0; i6 < childCount; i6++) {
                                View childAt = w0bVarArr2[i5].h.getChildAt(i6);
                                if (childAt instanceof e2b) {
                                    e2b e2bVar = (e2b) childAt;
                                    for (int i7 = 0; i7 < 6; i7++) {
                                        e2bVar.a[i7].e.invalidate();
                                    }
                                } else if (childAt instanceof tc9) {
                                    ((tc9) childAt).x(0);
                                } else if (childAt instanceof ewc) {
                                    ((ewc) childAt).i(0);
                                }
                            }
                        }
                    }

                    @Override
                    public final void a(float f) {
                    }
                };
                arrayList.add(new p9c(w0bVarArr[i4].h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.m8));
                arrayList.add(new p9c(w0bVarArr[i4].h, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.c6));
                arrayList.add(new p9c(w0bVarArr[i4].r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
                int i5 = l8c.b6;
                arrayList.add(new p9c(w0bVarArr[i4].h, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, i5));
                arrayList.add(new p9c(w0bVarArr[i4].h, 0, new Class[]{ewc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, o9cVar, l8c.h6));
                arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.I7));
                arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.J7));
                arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.K7));
                arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.L7));
                arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.M7));
                arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.N7));
                arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, l8c.O7));
                int i6 = l8c.c7;
                arrayList.add(new p9c(w0bVarArr[i4].h, 8192, new Class[]{aya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i6));
                int i7 = l8c.e7;
                arrayList.add(new p9c(w0bVarArr[i4].h, 16384, new Class[]{aya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i7));
                arrayList.add(new p9c(w0bVarArr[i4].h, 8, new Class[]{aya.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (o9c) null, l8c.ij));
                arrayList.add(new p9c(w0bVarArr[i4].h, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, i5));
                arrayList.add(new p9c(w0bVarArr[i4].h, 8192, new Class[]{wxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i6));
                arrayList.add(new p9c(w0bVarArr[i4].h, 16384, new Class[]{wxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i7));
                arrayList.add(new p9c(w0bVarArr[i4].h, 8192, new Class[]{dya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i6));
                arrayList.add(new p9c(w0bVarArr[i4].h, 16384, new Class[]{dya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i7));
                arrayList.add(new p9c(w0bVarArr[i4].h, 8192, new Class[]{e2b.class}, (Paint) null, (Drawable[]) null, o9cVar, i6));
                arrayList.add(new p9c(w0bVarArr[i4].h, 16384, new Class[]{e2b.class}, (Paint) null, (Drawable[]) null, o9cVar, i7));
                arrayList.add(new p9c(w0bVarArr[i4].h, 0, new Class[]{t13.class}, new String[]{"backgroundPaint"}, (Drawable[]) null, (o9c) null, l8c.ui));
                arrayList.add(new p9c(w0bVarArr[i4].h, 8192, new Class[]{t13.class}, (Paint) null, (Drawable[]) null, o9cVar, i6));
                arrayList.add(new p9c(w0bVarArr[i4].h, 16384, new Class[]{t13.class}, (Paint) null, (Drawable[]) null, o9cVar, i7));
                arrayList.add(new p9c(w0bVarArr[i4].h, 0, (Class[]) null, (Paint) null, new Drawable[]{this.p0}, (o9c) null, l8c.V6));
                arrayList.add(new p9c(w0bVarArr[i4].r.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A6));
                arrayList.add(new p9c(w0bVarArr[i4].r.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.s6));
                i4++;
            } else {
                return arrayList;
            }
        }
    }

    public int getTopPanelShift() {
        return this.e2;
    }

    public final void h(z0b z0bVar, e eVar, long j, int i) {
        String K;
        if (j > 0) {
            K = uwc.p(pq7.v1(eVar.getCurrentAccount()).a2(Long.valueOf(j)));
        } else {
            K = hh2.K(pq7.v1(eVar.getCurrentAccount()).N0(Long.valueOf(-j)), false);
        }
        if (K == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("https://");
        yz6.v(sb, pq7.v1(eVar.getCurrentAccount()).S2, "/", K, "/a/");
        sb.append(i);
        String sb2 = sb.toString();
        z0bVar.X1(2131231770, new sta(this, sb2, eVar, (byte) 1), xo6.M0(2131744238, null), false, true);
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
        w0b w0bVar;
        cza czaVar;
        int i3;
        int i4;
        int closestTab = getClosestTab();
        yza yzaVar = this.z0;
        SparseIntArray sparseIntArray = yzaVar.S;
        int i5 = yzaVar.n;
        int i6 = -1;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i7 = sparseIntArray.get(i5 + i, -1);
        gza gzaVar = this.P;
        if (gzaVar != null) {
            if (!z0(closestTab) && closestTab != 8) {
                if (z0(i7) || i7 == 8) {
                    i6 = gzaVar.getCurrentAlbumId();
                }
            } else {
                y5d y5dVar = gzaVar.b;
                SparseIntArray sparseIntArray2 = y5dVar.f0;
                int i8 = y5dVar.J;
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
                w0b[] w0bVarArr = this.b0;
                w0b w0bVar2 = w0bVarArr[0];
                if (w0bVar2 != null && w0bVar2.y == 13 && (czaVar = this.N) != null) {
                    tt0 tt0Var = czaVar.n;
                    if (!z) {
                    }
                }
                w0b w0bVar3 = w0bVarArr[0];
                dza dzaVar = this.O;
                if (w0bVar3 != null && w0bVar3.y == 14 && dzaVar != null) {
                    tt0 tt0Var2 = dzaVar.h;
                    if (!z) {
                    }
                }
                if ((!this.r1 || (w0bVar = w0bVarArr[0]) == null || w0bVar.y != 13) && ((dzaVar == null || !dzaVar.h()) && (gzaVar == null || !gzaVar.f))) {
                    L1(false);
                    getParent().requestDisallowInterceptTouchEvent(true);
                    j0();
                    this.n1 = false;
                    this.m1 = true;
                    this.o1 = (int) motionEvent.getX();
                    setHeaderEnabled(false);
                    yzaVar.setEnabled(false);
                    w0b w0bVar4 = w0bVarArr[1];
                    w0bVar4.y = i7;
                    w0bVar4.setVisibility(0);
                    this.a1 = z;
                    D1(true);
                    if (z) {
                        w0bVarArr[1].setTranslationX(w0bVarArr[0].getMeasuredWidth());
                    } else {
                        w0bVarArr[1].setTranslationX(-w0bVarArr[0].getMeasuredWidth());
                    }
                    Z0(getTabProgress());
                    return true;
                }
            }
        }
        return false;
    }

    public final void i(z0b z0bVar) {
        float f;
        final View[] viewArr = {z0bVar.X1(2131232453, new Runnable(this) {
            public final a2b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                a2b a2bVar = this.b;
                switch (b) {
                    case 0:
                        a2bVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        a2bVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, xo6.M0(2131748286, null), false, false), z0bVar.X1(2131232454, new Runnable(this) {
            public final a2b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r3;
                View[] viewArr2 = viewArr;
                a2b a2bVar = this.b;
                switch (b) {
                    case 0:
                        a2bVar.U1(viewArr2[0], viewArr2[1]);
                        return;
                    default:
                        a2bVar.V1(viewArr2[0], viewArr2[1]);
                        return;
                }
            }
        }, xo6.M0(2131748285, null), false, false)};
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
        dza dzaVar = this.O;
        if (dzaVar != null && dzaVar.h()) {
            return dzaVar.g();
        }
        gza gzaVar = this.P;
        if (gzaVar != null && gzaVar.f) {
            if (!gzaVar.a()) {
                x1b reorderingAlbumAdapter = getReorderingAlbumAdapter();
                if (reorderingAlbumAdapter != null && (arrayList = this.y1) != null && !arrayList.equals(reorderingAlbumAdapter.P())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void j(kza kzaVar, int i, SparseBooleanArray sparseBooleanArray) {
        int childCount = kzaVar.getChildCount();
        pt4 pt4Var = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = kzaVar.getChildAt(i3);
            if (childAt instanceof pt4) {
                pt4Var = childAt;
            }
        }
        if (pt4Var != null) {
            kzaVar.removeView(pt4Var);
        }
        getViewTreeObserver().addOnPreDrawListener(new c0b(this, kzaVar, sparseBooleanArray, pt4Var, i));
    }

    public final void j0() {
        cn.r(this.D0);
        fo1 fo1Var = this.B0;
        if (fo1Var.getTag() == null) {
            return;
        }
        fo1Var.setTag(null);
        AnimatorSet animatorSet = this.C0;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.C0 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.C0 = animatorSet2;
        animatorSet2.setDuration(180L);
        this.C0.playTogether(ObjectAnimator.ofFloat(fo1Var, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(fo1Var, View.TRANSLATION_Y, (-cn.M(48.0f)) + this.F0));
        this.C0.setInterpolator(m93.g);
        this.C0.addListener(new a0b(this, (byte) 0));
        this.C0.start();
    }

    public final void j1(zo9 zo9Var) {
        if (zo9Var instanceof u1b) {
            ArrayList arrayList = this.v0;
            ArrayList arrayList2 = this.w0;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        } else if (zo9Var == this.x) {
            ArrayList arrayList3 = this.x0;
            ArrayList arrayList4 = this.y0;
            arrayList3.addAll(arrayList4);
            arrayList4.clear();
        } else {
            j1b j1bVar = this.y;
            if (zo9Var == j1bVar) {
                j1bVar.r = null;
            }
        }
    }

    @Override
    public final void k(cm3 cm3Var) {
        int i;
        e eVar = this.k1;
        if (eVar != null && eVar.getMessagesController().R1().J(cm3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            lwb orCreateStoryViewer = eVar.getOrCreateStoryViewer();
            Context context = eVar.getContext();
            long dialogId = cm3Var.getDialogId();
            cqb a = cqb.a((uo9) cm3Var.getParent());
            if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).v1) {
                i = cn.M(68.0f);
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
        return !(this instanceof cr5);
    }

    public final void l1(int i) {
        yza yzaVar;
        if (!this.C1 && (yzaVar = this.z0) != null) {
            this.R0 = true;
            yzaVar.h(null, i, yzaVar.T.get(i));
        }
    }

    public final void m(boolean z) {
        int i;
        yj9 yj9Var = this.j0;
        if (yj9Var != null && this.M1 != z) {
            this.M1 = z;
            if (!z && yj9Var.getAnimatedDrawable().e0 < 20) {
                yj9Var.getAnimatedDrawable().L(0);
            } else {
                vj9 animatedDrawable = yj9Var.getAnimatedDrawable();
                if (this.M1) {
                    i = 50;
                } else {
                    i = 100;
                }
                animatedDrawable.L(i);
            }
            yj9Var.getAnimatedDrawable().start();
        }
    }

    public final void m1(float f, int i) {
        int i3;
        yza yzaVar = this.z0;
        if (yzaVar != null) {
            if (z0(i)) {
                i3 = 8;
            } else {
                i3 = i;
            }
            yzaVar.j(f, i3);
        }
        gza gzaVar = this.P;
        if (gzaVar != null) {
            y5d y5dVar = gzaVar.b;
            if (z0(i)) {
                y5dVar.h(f, y1(i));
            } else if (i == 8) {
                y5dVar.h(f, 0);
            }
        }
    }

    public final void n() {
        int i = this.S1;
        int i3 = this.e2;
        q1((cn.M(6.666f) + i) - m2, this.G0);
        int i4 = i + i3;
        q1(i4, this.z0);
        q1(i4, this.s0);
        q1(cn.M(52.0f) + i + i3, this.B0);
        q1(cn.M(4.0f) + i + i3, this.A0);
        q1(cn.M(48.0f) + i + i3, this.P);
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
            w0b[] w0bVarArr = this.b0;
            if (i < w0bVarArr.length) {
                w0b w0bVar = w0bVarArr[i];
                if (w0bVar.y != 7 || w0bVar.h.getAdapter() == null || w0bVarArr[i].h.getAdapter().b() == 0 || this.k1.getMessagesController().R1().j.size() <= 0) {
                    i++;
                } else {
                    return;
                }
            } else {
                if (this.d == 0) {
                    o0b o0bVar = this.Q;
                    o0bVar.d = chatFull;
                    o0bVar.e = arrayList;
                }
                S1(true);
                for (int i3 = 0; i3 < w0bVarArr.length; i3++) {
                    w0b w0bVar2 = w0bVarArr[i3];
                    if (w0bVar2.y == 7 && w0bVar2.h.getAdapter() != null) {
                        cn.t2(w0bVarArr[i3].h);
                    }
                }
                return;
            }
        }
    }

    public final boolean o0() {
        TLRPC.User a2;
        long j = this.c1;
        if (j > 0 && (a2 = pq7.v1(this.k1.getCurrentAccount()).a2(Long.valueOf(j))) != null && a2.bot) {
            return true;
        }
        return false;
    }

    public final void o1(int i, int i3, int i4, int i5) {
        w0b[] w0bVarArr;
        boolean z;
        boolean z2;
        this.R1 = true;
        this.S1 = i;
        this.T1 = i3;
        this.U1 = i4;
        this.O1 = i5;
        n();
        dza dzaVar = this.O;
        if (dzaVar != null) {
            if (dzaVar.Q != i3 || dzaVar.R != i4) {
                dzaVar.Q = i3;
                dzaVar.R = i4;
                if (i3 == 0 && i4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                dzaVar.setClipChildren(z);
                tt0 tt0Var = dzaVar.h;
                if (i3 == 0 && i4 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tt0Var.setClipChildren(z2);
                dzaVar.q();
            }
            J1();
        }
        for (w0b w0bVar : this.b0) {
            if (w0bVar != null) {
                w0bVar.setClipChildren(false);
                M1(w0bVar);
                setPageOverscan(w0bVar.h);
                int paddingTop = w0bVar.h.getPaddingTop();
                kza kzaVar = w0bVar.h;
                int paddingLeft = kzaVar.getPaddingLeft();
                kza kzaVar2 = w0bVar.h;
                int U = U(w0bVar.y);
                kzaVar2.k3 = U;
                int paddingRight = w0bVar.h.getPaddingRight();
                kza kzaVar3 = w0bVar.h;
                int T = T(y0());
                kzaVar3.l3 = T;
                kzaVar.setPadding(paddingLeft, U, paddingRight, T);
                int paddingTop2 = paddingTop - w0bVar.h.getPaddingTop();
                if (paddingTop2 != 0) {
                    cn.K(w0bVar.h, new kya(w0bVar, paddingTop2, (byte) 1));
                }
                w0bVar.r.setPadding(0, i, 0, i5);
                i0b i0bVar = this.M;
                if (i0bVar != null && i0bVar.getParent() == w0bVar) {
                    q1(cn.M(56.0f) + i, i0bVar);
                }
                cza czaVar = this.N;
                if (czaVar != null && czaVar.getParent() == w0bVar) {
                    q1(i, czaVar);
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
            w0b[] w0bVarArr = this.b0;
            if (i < w0bVarArr.length) {
                kza kzaVar = w0bVarArr[i].h;
                if (kzaVar != null) {
                    kzaVar.getViewTreeObserver().addOnPreDrawListener(new d0b(this, i, (byte) 0));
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
        a2b a2bVar;
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i);
        q0b q0bVar = this.s1;
        int i7 = 0;
        if (q0bVar.d() != null) {
            i4 = q0bVar.d().getHeight();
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
                if (childAt instanceof w0b) {
                    a2bVar = this;
                    i5 = i;
                    a2bVar.measureChildWithMargins(childAt, i5, 0, View.MeasureSpec.makeMeasureSpec(i4, 1073741824), 0);
                    kza kzaVar = ((w0b) childAt).h;
                    kzaVar.setPadding(kzaVar.getPaddingLeft(), kzaVar.i3, kzaVar.getPaddingRight(), kzaVar.j3);
                } else {
                    a2bVar = this;
                    i5 = i;
                    i6 = i3;
                    a2bVar.measureChildWithMargins(childAt, i5, 0, i6, 0);
                    i7++;
                    this = a2bVar;
                    i = i5;
                    i3 = i6;
                }
            } else {
                a2bVar = this;
                i5 = i;
            }
            i6 = i3;
            i7++;
            this = a2bVar;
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
                    ws5 ws5Var = this.t1;
                    if (ws5Var != null) {
                        ws5Var.f(true);
                    }
                }
                if (motionEvent != null && motionEvent.getAction() == 0 && !this.m1 && !this.n1) {
                    if (motionEvent.getY() >= cn.M(90.0f) + this.S1) {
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
                    w0b[] w0bVarArr = this.b0;
                    if (z3 && (!this.a1 ? x < 0 : x > 0)) {
                        if (x < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!h1(motionEvent, z)) {
                            this.n1 = true;
                            this.m1 = false;
                            w0bVarArr[0].setTranslationX(0.0f);
                            w0b w0bVar = w0bVarArr[1];
                            if (this.a1) {
                                i3 = w0bVarArr[0].getMeasuredWidth();
                            } else {
                                i3 = -w0bVarArr[0].getMeasuredWidth();
                            }
                            w0bVar.setTranslationX(i3);
                            m1(0.0f, w0bVarArr[1].y);
                            Z0(getTabProgress());
                        }
                    }
                    if (this.n1 && !this.m1) {
                        if (Math.abs(x) >= cn.d1(true, 0.3f) && Math.abs(x) > abs) {
                            if (x < 0) {
                                z2 = true;
                            }
                            h1(motionEvent, z2);
                        }
                    } else if (this.m1) {
                        w0bVarArr[0].setTranslationX(x);
                        if (this.a1) {
                            w0bVarArr[1].setTranslationX(w0bVarArr[0].getMeasuredWidth() + x);
                        } else {
                            w0bVarArr[1].setTranslationX(x - w0bVarArr[0].getMeasuredWidth());
                        }
                        float abs2 = Math.abs(x) / w0bVarArr[0].getMeasuredWidth();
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
                        m1(abs2, w0bVarArr[1].y);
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
            TLRPC.User a2 = pq7.v1(eVar.getCurrentAccount()).a2(Long.valueOf(j));
            if (a2 == null || !a2.bot || !a2.bot_can_edit) {
                return false;
            }
            return true;
        } else if (!y0()) {
            if (eVar == null || !eVar.getMessagesController().R1().g(j)) {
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
            return hh2.V(eVar.getMessagesController().N0(Long.valueOf(this.W0.id)));
        }
        return false;
    }

    public final void p1(int i, boolean z) {
        this.r0.a(i, z);
        v4b v4bVar = this.f;
        if (v4bVar != null) {
            v4bVar.Y(i, z);
        }
    }

    public boolean q() {
        return !(this instanceof cr5);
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
            v4b v4bVar = this.f;
            if (v4bVar != null) {
                if (z) {
                    R1();
                    v4bVar.f0();
                } else {
                    v4bVar.L();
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
            this.E1.addListener(new kua((byte) 1, this, z));
            this.E1.start();
            if (z) {
                R1();
            }
        }
    }

    public final boolean s() {
        w0b w0bVar;
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr != null && (w0bVar = w0bVarArr[0]) != null) {
            boolean m0 = m0(w0bVar.y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean s0() {
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr == null) {
            return false;
        }
        for (w0b w0bVar : w0bVarArr) {
            if (w0bVar != null && w0bVar.e()) {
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
                    p1b[] p1bVarArr = this.i1;
                    if (i3 >= p1bVarArr.length) {
                        break;
                    }
                    if (p1bVarArr[i3].b[1].size() == 0) {
                        p1b p1bVar = p1bVarArr[i3];
                        p1bVar.j[1] = this.W0.migrated_from_max_id;
                        p1bVar.i[1] = false;
                    }
                    i3++;
                }
            }
        }
        TLRPC.ChatFull chatFull3 = this.W0;
        if (chatFull3 != null && z != chatFull3.stories_pinned_available) {
            yza yzaVar = this.z0;
            if (yzaVar != null) {
                if (n0()) {
                    i = 9;
                } else {
                    i = 8;
                }
                yzaVar.setInitialTabId(i);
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

    public void setForwardRestrictedHint(ws5 ws5Var) {
        this.t1 = ws5Var;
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
                yza yzaVar = this.z0;
                int currentTabId = yzaVar.getCurrentTabId();
                if (currentTabId == this.Q0 && !this.R0 && p0() && currentTabId != yzaVar.getFirstTabId()) {
                    int firstTabId = yzaVar.getFirstTabId();
                    yzaVar.setInitialTabId(firstTabId);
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
            w0b[] w0bVarArr = this.b0;
            if (i7 >= w0bVarArr.length) {
                break;
            }
            w0bVarArr[i7].setTranslationY(this.B1);
            i7++;
        }
        jq3 jq3Var = this.G0;
        if (jq3Var != null) {
            if (jq3Var != null) {
                jq3Var.setTranslationY(this.B1);
            }
        } else {
            vza vzaVar = this.I0;
            if (vzaVar != null) {
                vzaVar.setTranslationY(cn.M(48.0f) + i3);
            }
        }
        this.F0 = i3;
        fo1 fo1Var = this.B0;
        if (fo1Var.getTag() == null) {
            i6 = -cn.M(48.0f);
        }
        fo1Var.setTranslationY(i6 + this.F0);
    }

    public void setPagesGlassEngine(ka5 ka5Var) {
        w0b[] w0bVarArr;
        this.W1 = ka5Var;
        dza dzaVar = this.O;
        if (dzaVar != null) {
            dzaVar.setGlassEngine(ka5Var);
        }
        for (w0b w0bVar : this.b0) {
            if (w0bVar != null) {
                w0bVar.h.setCaptureSectionsDecoratorAllowed(true);
                ka5Var.b(w0bVar.h);
            }
        }
    }

    public void setPagesPaddingBottom(int i) {
        if (this.O1 != i) {
            this.O1 = i;
            w0b[] w0bVarArr = this.b0;
            if (w0bVarArr != null) {
                for (w0b w0bVar : w0bVarArr) {
                    if (w0bVar != null) {
                        kza kzaVar = w0bVar.h;
                        int paddingLeft = kzaVar.getPaddingLeft();
                        kza kzaVar2 = w0bVar.h;
                        int i3 = kzaVar2.i3;
                        int paddingRight = kzaVar2.getPaddingRight();
                        kza kzaVar3 = w0bVar.h;
                        int T = T(y0());
                        kzaVar3.l3 = T;
                        kzaVar.setPadding(paddingLeft, i3, paddingRight, T);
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
                w0b[] w0bVarArr = this.b0;
                if (i < w0bVarArr.length) {
                    H1(w0bVarArr[i], true);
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
            w0b[] w0bVarArr = this.b0;
            if (i4 >= w0bVarArr.length) {
                break;
            }
            uza uzaVar = w0bVarArr[i4].r;
            int measuredHeight = getMeasuredHeight();
            w0b w0bVar = w0bVarArr[i4];
            uza uzaVar2 = w0bVar.r;
            int i5 = w0bVar.y;
            if (i5 != 8 && !z0(i5)) {
                z = false;
            } else {
                z = true;
            }
            int M2 = cn.M(48.0f) + this.S1;
            if (z) {
                i3 = cn.M(42.0f);
            } else {
                i3 = 0;
            }
            int M3 = cn.M(12.0f) + M2 + i3;
            if (uzaVar2.a.getMeasuredHeight() > 0) {
                M = uzaVar2.a.getMeasuredHeight();
            } else {
                if (z) {
                    f = 160.0f;
                } else {
                    f = 96.0f;
                }
                M = cn.M(f);
            }
            float f2 = (-(measuredHeight - Math.max(i, cn.M(30.0f) + (((M3 << 1) + M) - (uzaVar2.getPaddingTop() - uzaVar2.getPaddingBottom()))))) / 2.0f;
            uzaVar.setTranslationY(f2);
            w0bVarArr[i4].n.setTranslationY(-f2);
            i4++;
        }
        cza czaVar = this.N;
        if (czaVar != null) {
            czaVar.setVisibleHeight(i);
        }
        dza dzaVar = this.O;
        if (dzaVar != null) {
            dzaVar.setVisibleHeight(i);
        }
    }

    public final boolean t() {
        w0b w0bVar;
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr != null && (w0bVar = w0bVarArr[0]) != null && (!this.d1 || !m0(w0bVar.y))) {
            boolean m0 = m0(w0bVarArr[0].y);
            int i = this.f1[m0 ? 1 : 0];
            if (i != S(m0 ? 1 : 0, i, false)) {
                return true;
            }
        }
        return false;
    }

    public final boolean t0() {
        w0b[] w0bVarArr = this.b0;
        w0b w0bVar = w0bVarArr[0];
        if (w0bVar == null || w0bVar.h.getFastScroll() == null || !w0bVarArr[0].h.getFastScroll().n) {
            return false;
        }
        return true;
    }

    public final void t1(int r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2b.t1(int, boolean):void");
    }

    public final boolean u0() {
        dza dzaVar = this.O;
        if (dzaVar == null || !dzaVar.h()) {
            gza gzaVar = this.P;
            if (gzaVar != null && gzaVar.f) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void u1(int i) {
        int y1 = y1(getClosestTab());
        gza gzaVar = this.P;
        if (y1 != i) {
            if (gzaVar != null) {
                gzaVar.b.f(i, gzaVar.d.i(i));
                return;
            }
            return;
        }
        gzaVar.setReorderingAlbums(true);
        z1b z1 = z1(i);
        y1b y1bVar = z1.c;
        w0b Q = Q(z1.a);
        if (Q == null) {
            return;
        }
        kza kzaVar = Q.h;
        for (int i3 = 0; i3 < kzaVar.getChildCount(); i3++) {
            View childAt = kzaVar.getChildAt(i3);
            if (childAt instanceof d2b) {
                ((d2b) childAt).l(true, true);
            }
        }
        if (y1bVar != null) {
            if (!y1bVar.y) {
                y1bVar.y = true;
            }
            this.y1 = y1bVar.P();
        }
        L1(true);
    }

    @Override
    public final void updateColors() {
        w0b[] w0bVarArr;
        try {
            this.v1.a(d0(l8c.X5));
            ag0 ag0Var = this.u0;
            if (ag0Var != null) {
                ag0Var.a(d0(l8c.s8));
            }
            NumberTextView numberTextView = this.r0;
            if (numberTextView != null) {
                numberTextView.setTextColor(d0(l8c.s8));
            }
            F1();
            invalidate();
            for (w0b w0bVar : this.b0) {
                if (w0bVar != null && w0bVar.P) {
                    w0bVar.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final boolean v0(int i) {
        if (i == 7) {
            return this.s1.e0();
        }
        if (!w0() && i != 0 && !m0(i) && i != 2 && i != 5 && i != 6 && i != 11 && i != 10 && i != 13 && i != 14 && i != 15) {
            return true;
        }
        return false;
    }

    public final void v1() {
        int i = 0;
        while (true) {
            w0b[] w0bVarArr = this.b0;
            if (i < w0bVarArr.length) {
                int childCount = w0bVarArr[i].h.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = w0bVarArr[i].h.getChildAt(i3);
                    if (childAt instanceof t13) {
                        ImageReceiver photoImage = ((t13) childAt).getPhotoImage();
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
        gi5 gi5Var;
        View[] viewPages;
        cza czaVar = this.N;
        if (czaVar != null && (viewPages = czaVar.n.getViewPages()) != null) {
            for (View view : viewPages) {
                if (view instanceof du0) {
                    ((du0) view).h.c();
                }
            }
        }
        w0b[] w0bVarArr = this.b0;
        if (w0bVarArr != null) {
            for (w0b w0bVar : w0bVarArr) {
                if (w0bVar != null && (gi5Var = w0bVar.O) != null) {
                    gi5Var.c();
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
        z1b z1 = z1(y1(getClosestTab()));
        y1b y1bVar = z1.c;
        if (y1bVar != null && y1bVar.s != null) {
            ArrayList P = y1bVar.P();
            ArrayList arrayList = this.y1;
            if (arrayList != null && !arrayList.equals(P)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (this.y1 == null || z2) {
                    y1bVar.s.C(P, true);
                }
            } else if (z2) {
                y1bVar.s.C(this.y1, false);
                y1bVar.f();
            }
        }
        this.y1 = null;
        gza gzaVar = this.P;
        if (z) {
            gzaVar.setReorderingAlbums(false);
        } else {
            gzaVar.d(false, false);
        }
        w0b Q = Q(z1.a);
        if (Q != null) {
            kza kzaVar = Q.h;
            for (int i = 0; i < kzaVar.getChildCount(); i++) {
                View childAt = kzaVar.getChildAt(i);
                if (childAt instanceof d2b) {
                    ((d2b) childAt).l(false, true);
                }
            }
        }
        if (y1bVar != null && y1bVar.y) {
            y1bVar.y = false;
        }
    }

    public final void x(Canvas canvas, RectF rectF, ViewGroup viewGroup) {
        w0b[] w0bVarArr;
        uo9 uo9Var;
        cza czaVar;
        i0b i0bVar;
        dza dzaVar;
        View[] viewPages;
        for (w0b w0bVar : this.b0) {
            if (w0bVar != null && w0bVar.getVisibility() == 0) {
                if (w0bVar.S != null) {
                    RectF rectF2 = this.Y1;
                    if (c6d.c(w0bVar, viewGroup, rectF2)) {
                        canvas.save();
                        canvas.translate(rectF2.left, rectF2.top);
                        w0bVar.c(canvas);
                        canvas.restore();
                    }
                }
                if (w0bVar.y == 14 && (dzaVar = this.O) != null && dzaVar.getParent() == w0bVar) {
                    for (View view : dzaVar.h.getViewPages()) {
                        if ((view instanceof ob9) && view.getVisibility() == 0) {
                            za zaVar = ((ob9) view).f;
                            vn0.a(zaVar, canvas, rectF, zaVar, viewGroup);
                        }
                    }
                } else {
                    if (w0bVar.y == 12 && (i0bVar = this.M) != null && i0bVar.getParent() == w0bVar) {
                        uo9Var = i0bVar.a.E0;
                    } else if (w0bVar.y == 13 && (czaVar = this.N) != null && czaVar.getParent() == w0bVar) {
                        uo9Var = czaVar.getCurrentListView();
                    } else {
                        uo9Var = w0bVar.h;
                    }
                    if (uo9Var != null && uo9Var.getVisibility() == 0) {
                        vn0.a(uo9Var, canvas, rectF, uo9Var, viewGroup);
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
        w0b w0bVar;
        w0b w0bVar2;
        int measuredWidth2;
        w0b w0bVar3;
        w0b w0bVar4;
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
                w0b[] w0bVarArr = this.b0;
                float x = w0bVarArr[0].getX();
                this.Y0 = new AnimatorSet();
                if (Math.abs(x) < w0bVarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                this.b1 = z;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new mia(this, (byte) 10));
                boolean z3 = this.b1;
                Property property = View.TRANSLATION_X;
                if (z3) {
                    measuredWidth = Math.abs(x);
                    boolean z4 = this.a1;
                    AnimatorSet animatorSet = this.Y0;
                    if (z4) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(w0bVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(w0bVarArr[1], property, w0bVar4.getMeasuredWidth()), ofFloat);
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(w0bVarArr[0], property, 0.0f), ObjectAnimator.ofFloat(w0bVarArr[1], property, -w0bVar3.getMeasuredWidth()), ofFloat);
                    }
                } else {
                    measuredWidth = w0bVarArr[0].getMeasuredWidth() - Math.abs(x);
                    boolean z5 = this.a1;
                    AnimatorSet animatorSet2 = this.Y0;
                    if (z5) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(w0bVarArr[0], property, -w0bVar2.getMeasuredWidth()), ObjectAnimator.ofFloat(w0bVarArr[1], property, 0.0f), ofFloat);
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(w0bVarArr[0], property, w0bVar.getMeasuredWidth()), ObjectAnimator.ofFloat(w0bVarArr[1], property, 0.0f), ofFloat);
                    }
                }
                this.Y0.setInterpolator(j2);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (cn.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs = Math.abs(f);
                if (abs > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                this.Y0.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                this.Y0.addListener(new a0b(this, (byte) 1));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2b.y():void");
    }

    public boolean y0() {
        return false;
    }

    public final int y1(int i) {
        z1b A1 = A1(i);
        if (A1 == null) {
            return -1;
        }
        return A1.b;
    }

    public final void z() {
        int currentTabId;
        yza yzaVar = this.z0;
        if (!yzaVar.e(yzaVar.getCurrentTabId())) {
            int firstTabId = yzaVar.getFirstTabId();
            yzaVar.setInitialTabId(firstTabId);
            this.b0[0].y = firstTabId;
            D1(false);
            int[] iArr = this.j1.a;
            if (iArr[0] >= 0 && iArr[1] >= 0) {
                currentTabId = -1;
            } else {
                currentTabId = yzaVar.getCurrentTabId();
            }
            this.Q0 = currentTabId;
        }
    }

    public final z1b z1(int i) {
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = this.b2;
        z1b z1bVar = (z1b) hashMap.get(valueOf);
        if (z1bVar == null) {
            z1b z1bVar2 = new z1b(this, getContext(), i);
            hashMap.put(Integer.valueOf(i), z1bVar2);
            this.c2.put(Integer.valueOf(z1bVar2.a), Integer.valueOf(i));
            return z1bVar2;
        }
        return z1bVar;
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
    public final void o(cm3 cm3Var) {
    }

    @Override
    public final void u(cm3 cm3Var) {
    }

    @Override
    public final void v(cm3 cm3Var) {
    }
}
