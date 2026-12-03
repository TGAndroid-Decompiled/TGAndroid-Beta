package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class ng5 extends e implements as7, ta4, View.OnClickListener, a8d {
    public ss4 E;
    public boolean F;
    public b91 G;
    public final long H;
    public final long I;
    public TLRPC.ChatFull J;
    public bm6 K;
    public final int L;
    public String M;
    public final int N;
    public final boolean O;
    public final boolean P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public boolean T;
    public boolean U;
    public final int V;
    public final boolean W;
    public final boolean X;
    public vg5 Y;
    public vg5 Z;
    public final byte a;
    public bm6 a0;
    public final ua4 b;
    public ArrayList b0;
    public final dn0 c;
    public vg5 c0;
    public po4 d;
    public int d0;
    public z81 e;
    public wb8 e0;
    public kt4 f;
    public boolean f0;
    public final HashSet g0;
    public eg5 h;
    public boolean h0;
    public boolean i0;
    public ArrayList j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public mc9 n;
    public int n0;
    public int o0;
    public final Rect p0;
    public final vs3 q0;
    public w86 r;
    public final c35 r0;
    public t8b s;
    public nnc s0;
    public final ArrayList t0;
    public final RectF u0;
    public final RectF v0;
    public lg5 w;
    public ig5 x;
    public hg5 y;

    public ng5(Bundle bundle) {
        super(bundle);
        byte b;
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            b = 48;
        } else {
            b = 0;
        }
        this.a = b;
        k63 k63Var = k63.h;
        this.b = new ua4(3, this, k63Var, 350L);
        this.c = new dn0(4, this, k63Var, 350L, false);
        this.a0 = new bm6();
        this.b0 = new ArrayList();
        this.g0 = new HashSet();
        this.m0 = -4;
        this.p0 = new Rect();
        ArrayList arrayList = new ArrayList(2);
        this.t0 = arrayList;
        RectF rectF = new RectF();
        this.u0 = rectF;
        RectF rectF2 = new RectF();
        this.v0 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        int i3 = bundle.getInt("chatType", 0);
        this.N = i3;
        this.O = bundle.getBoolean("forImport", false);
        boolean z = bundle.getBoolean("isAlwaysShare", false);
        this.P = z;
        boolean z2 = bundle.getBoolean("isNeverShare", false);
        this.Q = z2;
        boolean z3 = bundle.getBoolean("isCall", false);
        this.R = z3;
        boolean z4 = bundle.getBoolean("addToGroup", false);
        this.S = z4;
        this.V = bundle.getInt("chatAddType", 0);
        this.W = bundle.getBoolean("allowPremium", false);
        this.X = bundle.getBoolean("allowMiniapps", false);
        this.H = bundle.getLong("chatId");
        this.I = bundle.getLong("channelId");
        if (!z && !z2 && !z4) {
            if (z3) {
                this.L = getMessagesController().n4.G3.f() - 1;
            } else {
                if (i3 == 0) {
                    i = getMessagesController().S2;
                } else {
                    i = getMessagesController().R2;
                }
                this.L = i;
            }
        } else {
            this.L = 0;
        }
        if (i2 >= 31) {
            this.q0 = new vs3(false);
            this.r0 = new c35(null);
            return;
        }
        this.q0 = null;
        this.r0 = null;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            l0();
            kt4 kt4Var = this.f;
            ua4 ua4Var2 = this.b;
            kt4Var.setTranslationY(ua4Var2.f);
            k0();
            this.e.setTranslationY(pl.M(48.0f) + ua4Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((dn0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            i0();
            k0();
        }
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.Si));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.n6));
        hashSet.add(Integer.valueOf(wtb.Ri));
        hashSet.add(Integer.valueOf(wtb.Qi));
        hashSet.add(Integer.valueOf(wtb.e7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override
    public final boolean canBeginSlide() {
        return h0(true);
    }

    @Override
    public final a createActionBar(Context context) {
        a createActionBar = super.createActionBar(context);
        createActionBar.setAddToContainer(false);
        return createActionBar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        this.U = false;
        this.T = false;
        this.b0.clear();
        this.a0.b();
        this.c0 = null;
        boolean z = this.S;
        int i3 = this.N;
        if (i3 == 2) {
            this.F = true;
        } else {
            this.F = !z;
        }
        this.actionBar.setBackgroundColor(0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        boolean isEmpty = TextUtils.isEmpty(this.M);
        boolean z2 = this.Q;
        boolean z3 = this.P;
        boolean z4 = this.R;
        if (!isEmpty) {
            this.actionBar.setTitle(this.M);
        } else if (i3 == 2) {
            this.actionBar.setTitle(qf6.M0(2131752499, null));
        } else if (z4) {
            this.actionBar.setTitle(qf6.M0(2131748031, null));
        } else if (z) {
            int i4 = (this.I > 0L ? 1 : (this.I == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(qf6.M0(2131752499, null));
            } else {
                aVar.setTitle(qf6.M0(2131749246, null));
            }
        } else {
            int i5 = this.V;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(qf6.M0(2131750762, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(qf6.M0(2131754254, null));
                } else {
                    aVar2.setTitle(qf6.M0(2131754252, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(qf6.M0(2131750686, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(qf6.M0(2131748035, null));
                } else {
                    aVar3.setTitle(qf6.M0(2131748033, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131748016;
                } else {
                    i = 2131748032;
                }
                aVar4.setTitle(qf6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 23));
        this.f = new kt4(context, this.resourceProvider);
        hd hdVar = new hd((byte) 25, context, this);
        this.fragmentView = hdVar;
        hdVar.setFocusableInTouchMode(true);
        hdVar.setDescendantFocusability(131072);
        eg5 eg5Var = new eg5(this, context, this.currentAccount);
        this.h = eg5Var;
        eg5Var.setDelegate(new ag5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new bg5(this, (byte) 1));
        eg5 eg5Var2 = this.h;
        this.a0 = eg5Var2.b;
        this.b0 = eg5Var2.c;
        w0();
        this.f.r.setOnEditorActionListener(new j(this, (byte) 12));
        this.f.r.setOnKeyListener(new fg5(this, (byte) 0));
        this.f.r.addTextChangedListener(new b7(this, (byte) 25));
        ArrayList arrayList = this.j0;
        if (arrayList != null) {
            t0(arrayList, this.k0, this.l0);
        }
        mn4 mn4Var = new mn4(context, null);
        mn4Var.setViewType(6);
        mn4Var.x = false;
        t8b t8bVar = new t8b(context, mn4Var, 1, null);
        this.s = t8bVar;
        t8bVar.addView(mn4Var);
        this.s.e(true, false);
        this.s.d.setText(qf6.M0(2131747885, null));
        this.r = new w86(1, false);
        mc9 mc9Var = new mc9(context, null);
        this.n = mc9Var;
        mc9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        mc9 mc9Var2 = this.n;
        lg5 lg5Var = new lg5(this, context);
        this.w = lg5Var;
        mc9Var2.setAdapter(lg5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        mc9 mc9Var3 = this.n;
        if (qf6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        mc9Var3.setVerticalScrollbarPosition(i2);
        mc9 mc9Var4 = this.n;
        float f = -this.a;
        hdVar.addView(mc9Var4, sye.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        hdVar.addView(this.s);
        this.n.setOnItemClickListener(new l0(this, context, (byte) 13));
        this.n.setOnScrollListener(new hq2(this, (byte) 18));
        mc9 mc9Var5 = this.n;
        mc9Var5.X1 = true;
        mc9Var5.Y1 = false;
        ss4 ss4Var = new ss4(this.resourceProvider, context, false);
        this.E = ss4Var;
        if (!z2 && !z3 && !z) {
            ee0 ee0Var = new ee0(false);
            ee0Var.l = (short) 180;
            ee0Var.invalidateSelf();
            this.E.c.setImageDrawable(ee0Var);
        } else {
            ss4Var.c.setImageResource(2131231201);
        }
        if (!z4) {
            hdVar.addView(this.E, ss4.b());
        }
        this.E.setOnClickListener(new bg5(this, (byte) 2));
        this.E.e(this.F, false);
        this.E.setContentDescription(qf6.M0(2131747968, null));
        if (z4) {
            this.G = new b91(this, context);
            View view = new View(context);
            uub.h(wtb.d7, this.resourceProvider, view);
            this.G.addView(view, sye.d(-1, 1.0f / pl.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(pl.M(14.0f), pl.M(14.0f), pl.M(14.0f), pl.M(14.0f));
            this.G.addView(linearLayout, sye.e(-1, -2, 87));
            b61 b61Var = new b61(this.resourceProvider, context, true);
            b61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new no2(2131232642, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) qf6.M0(2131749227, null));
            b61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(b61Var, sye.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            b61Var.setOnClickListener(new bg5(this, (byte) 3));
            b61 b61Var2 = new b61(this.resourceProvider, context, true);
            b61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new no2(2131232644, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) qf6.M0(2131749228, null));
            b61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(b61Var2, sye.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            b61Var2.setOnClickListener(new bg5(this, (byte) 4));
            hdVar.addView(this.G, sye.e(-1, -2, 87));
            i0();
        }
        x0();
        po4 po4Var = new po4(this, context);
        this.d = po4Var;
        hdVar.addView(po4Var, sye.e(-1, 0, 48));
        hdVar.addView(this.actionBar);
        hdVar.addView(this.f, sye.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        hdVar.addView(this.h);
        mc9 mc9Var6 = this.n;
        Objects.requireNonNull(mc9Var6);
        this.s0 = new nnc(mc9Var6, hdVar, new dg5(mc9Var6, (byte) 0));
        this.n.H0(new cg5(this, (byte) 3));
        z81 z81Var = new z81(context, this.parentLayout);
        this.e = z81Var;
        ((dn0) z81Var.c).a(false, false);
        hdVar.addView(this.e, sye.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        View view2 = this.fragmentView;
        ag5 ag5Var = new ag5(this, (byte) 3);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(view2, ag5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.N) {
            lg5 lg5Var = this.w;
            if (lg5Var != null) {
                lg5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = ah7.u5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof wg5) {
                            ((wg5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == es7.R) {
            removeSelfFromStack();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void g0() {
        vs3 vs3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (vs3Var = this.q0) != null) {
            int M = pl.M(48.0f);
            float measuredHeight = this.actionBar.getMeasuredHeight() + pl.M(48.0f) + this.d0;
            RectF rectF = this.u0;
            rectF.set(0.0f, 0.0f, this.fragmentView.getMeasuredWidth(), measuredHeight);
            float f = -M;
            rectF.inset(0.0f, f);
            if (this.G != null) {
                RectF rectF2 = this.v0;
                rectF2.set(0.0f, this.fragmentView.getMeasuredHeight() - this.G.getMeasuredHeight(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                rectF2.inset(0.0f, f);
            }
            if (this.G != null && this.c.e > 0.0f) {
                i = 2;
            } else {
                i = 1;
            }
            vs3Var.g(i, this.t0);
            vs3Var.e(this.s0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l7));
        arrayList.add(new wub(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m7));
        arrayList.add(new wub(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n7));
        arrayList.add(new wub(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        arrayList.add(new wub(this.n, 4, new Class[]{wg5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.Ri));
        arrayList.add(new wub(this.n, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.i7));
        arrayList.add(new wub(this.n, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.j7));
        arrayList.add(new wub(this.n, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, wtb.k7));
        arrayList.add(new wub(this.h.getSpansContainer(), 0, new Class[]{vg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ti));
        arrayList.add(new wub(this.h.getSpansContainer(), 0, new Class[]{vg5.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.Ui));
        arrayList.add(new wub(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
        arrayList.add(new wub(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.y6));
        if (this.e0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    public final boolean h0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng5.h0(boolean):boolean");
    }

    public final void i0() {
        int i;
        b91 b91Var = this.G;
        if (b91Var == null) {
            return;
        }
        float f = this.c.e;
        b91Var.setTranslationY((1.0f - f) * pl.M(12.0f));
        this.G.setAlpha(f);
        b91 b91Var2 = this.G;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        b91Var2.setVisibility(i);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ss4 ss4Var = this.E;
        if (ss4Var != null) {
            ss4Var.setTranslationY(-Math.max(this.n0, this.o0));
        }
    }

    public final void k0() {
        if (this.n.d1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.n0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + pl.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int x = x07.x(b, this.n.getMeasuredHeight(), (int) ((pl.M(76.0f) + i) * this.c.e));
        Rect rect = this.p0;
        rect.set(0, measuredHeight, measuredWidth, x);
        this.n.setClipBounds(rect);
    }

    public final void l0() {
        int i;
        byte b;
        if (this.R) {
            i = pl.M(76.0f);
        } else {
            i = 0;
        }
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + pl.M(b + 48) + ((int) this.b.f), 0, pl.M(this.a) + this.n0 + i);
        this.s.setPadding(0, 0, 0, this.n0);
    }

    public final void m0() {
        String M0;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        int childCount = this.n.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof wg5) {
                wg5 wg5Var = (wg5) childAt;
                Object object = wg5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            if (this.Y != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            wg5Var.c(z2, true);
                            wg5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.Z != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            wg5Var.c(z, true);
                            wg5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    bm6 bm6Var = this.K;
                    if (bm6Var != null && bm6Var.h(j) >= 0) {
                        wg5Var.c(true, false);
                        wg5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.a0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        wg5Var.c(z3, true);
                        wg5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof i95) {
                this.n.getClass();
                if (RecyclerView.S(childAt) == this.w.w) {
                    i95 i95Var = (i95) childAt;
                    if (this.Y == null && this.a0.i()) {
                        M0 = "";
                    } else {
                        M0 = qf6.M0(2131751414, null);
                    }
                    i95Var.a(M0, new bg5(this, (byte) 0));
                }
            }
        }
    }

    public final void n0(Canvas canvas, RectF rectF, Paint paint) {
        c35 c35Var;
        canvas.drawRect(rectF, paint);
        if (Build.VERSION.SDK_INT >= 29 && mka.f() && (c35Var = this.r0) != null) {
            c35Var.e(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
            int alpha = paint.getAlpha();
            paint.setAlpha(178);
            canvas.drawRect(rectF, paint);
            paint.setAlpha(alpha);
        }
    }

    public final HashSet o0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.a0.m(); i++) {
            hashSet.add(Long.valueOf(this.a0.j(i)));
        }
        return hashSet;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!h0(z)) {
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onClick(View view) {
        vg5 vg5Var = (vg5) view;
        if (vg5Var.E) {
            this.c0 = null;
            this.h.c(vg5Var);
            x0();
            m0();
            return;
        }
        vg5 vg5Var2 = this.c0;
        if (vg5Var2 != null) {
            vg5Var2.a();
        }
        this.c0 = vg5Var;
        vg5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, es7.R);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.R);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            kt4 kt4Var = this.f;
            if (kt4Var != null) {
                kt4Var.updateColors();
            }
            ss4 ss4Var = this.E;
            if (ss4Var != null) {
                ss4Var.updateColors();
            }
            y0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void p(d9d d9dVar) {
        this.o0 = d9dVar.a.f(8).d;
        j0();
    }

    public final void p0(Context context, View view, int i) {
        long j;
        String str;
        u31 K;
        boolean z;
        lg5 lg5Var = this.w;
        if (i == lg5Var.x) {
            int i2 = this.currentAccount;
            stb stbVar = this.resourceProvider;
            cg5 cg5Var = new cg5(this, (byte) 0);
            qd qdVar = new qd(3, null, context);
            qdVar.q(500L);
            TL_phone.createConferenceCall createconferencecall = new TL_phone.createConferenceCall();
            createconferencecall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(createconferencecall, new dv0(i2, qdVar, context, stbVar, cg5Var, (byte) 1));
            return;
        }
        long j2 = this.I;
        if (i == 0 && lg5Var.G != 0 && !lg5Var.n) {
            TLRPC.ChatFull chatFull = this.J;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            wb8 wb8Var = new wb8(context, this, chatFull, this.H, z);
            this.e0 = wb8Var;
            showDialog(wb8Var);
        } else if (view instanceof wg5) {
            wg5 wg5Var = (wg5) view;
            if (wg5Var.r) {
                vg5 vg5Var = this.Y;
                if (vg5Var == null) {
                    vg5 vg5Var2 = new vg5(this.f.r.getContext(), "premium");
                    this.Y = vg5Var2;
                    this.h.a(vg5Var2);
                    this.Y.setOnClickListener(this);
                } else {
                    this.h.c(vg5Var);
                    this.Y = null;
                }
                m0();
            } else if (wg5Var.s) {
                vg5 vg5Var3 = this.Z;
                if (vg5Var3 == null) {
                    vg5 vg5Var4 = new vg5(this.f.r.getContext(), "miniapps");
                    this.Z = vg5Var4;
                    this.h.a(vg5Var4);
                    this.Z.setOnClickListener(this);
                } else {
                    this.h.c(vg5Var3);
                    this.Z = null;
                }
                m0();
            } else {
                Object object = wg5Var.getObject();
                boolean z2 = object instanceof TLRPC.User;
                if (z2) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    return;
                }
                bm6 bm6Var = this.K;
                if (bm6Var == null || bm6Var.h(j) < 0) {
                    if (wg5Var.P) {
                        int i3 = -this.m0;
                        this.m0 = i3;
                        pl.C3(i3, wg5Var, null);
                        wx0.APP_ERROR.a();
                        if (j >= 0) {
                            str = mhc.r(ah7.s1(this.currentAccount).X1(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (ah7.s1(this.currentAccount).N3()) {
                            K = c41.b0(this).Q(2131624213, 36, pl.U2(qf6.a0(null, null, 2131743399, str)));
                        } else {
                            K = c41.b0(this).K(2131624213, pl.U2(qf6.a0(null, null, 2131743399, str)), qf6.M0(2131743398, null), new cg5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    vg5 vg5Var5 = (vg5) this.a0.f(j);
                    if (vg5Var5 != null) {
                        this.h.c(vg5Var5);
                    } else {
                        int i4 = this.L;
                        if (i4 == 0 || this.a0.m() != i4) {
                            if (this.N == 0 && this.a0.m() == getMessagesController().Q2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = qf6.M0(2131689472, null);
                                qd qdVar2 = alertDialog$Builder.a;
                                qdVar2.S = M0;
                                qdVar2.U = qf6.M0(2131745007, null);
                                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                showDialog(qdVar2);
                                return;
                            }
                            if (z2) {
                                TLRPC.User user = (TLRPC.User) object;
                                if (this.S && user.bot) {
                                    if (j2 == 0) {
                                        if (user.bot_nochats) {
                                            try {
                                                c41.b0(this).t(qf6.M0(2131753093, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = oe2.w(4, M02);
                                        qd qdVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            qdVar3.S = qf6.M0(2131754454, null);
                                            qdVar3.U = qf6.M0(2131754453, null);
                                            alertDialog$Builder2.j(qf6.M0(2131754459, null), new y54(this, user, (byte) 6));
                                            alertDialog$Builder2.g(qf6.M0(2131752562, null), null);
                                        } else {
                                            qdVar3.U = qf6.M0(2131752539, null);
                                            alertDialog$Builder2.j(qf6.M0(2131747545, null), null);
                                        }
                                        showDialog(qdVar3);
                                        return;
                                    }
                                }
                                getMessagesController().j4(user, !this.U, false);
                            } else if (object instanceof TLRPC.Chat) {
                                getMessagesController().b4((TLRPC.Chat) object, !this.U);
                            }
                            vg5 vg5Var6 = new vg5(this.f.r.getContext(), object);
                            this.h.a(vg5Var6);
                            vg5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    x0();
                    if (!this.U && !this.T) {
                        m0();
                    } else {
                        pl.G3(this.f.r);
                    }
                    if (this.f.r.length() > 0) {
                        this.f.r.setText((CharSequence) null);
                    }
                }
            }
        }
    }

    public final void q0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.a0.m(); i2++) {
            arrayList.add(getMessagesController().X1(Long.valueOf(this.a0.j(i2))));
        }
        hg5 hg5Var = this.y;
        if (hg5Var != null) {
            hg5Var.g(i, arrayList);
        }
        finishFragment();
    }

    public final boolean s0() {
        boolean z;
        int M;
        int M2;
        boolean i = this.a0.i();
        boolean z2 = this.S;
        int i2 = this.N;
        boolean z3 = false;
        if (!i || i2 == 2 || !z2) {
            long j = this.H;
            if (z2) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String G = qf6.G(this.a0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.a0.m(); i3++) {
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.a0.j(i3)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(jx2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    ah7 messagesController = getMessagesController();
                    if (j == 0) {
                        j = this.I;
                    }
                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
                    String str = "";
                    if (this.a0.m() > 5) {
                        int m = this.a0.m();
                        if (M0 != null) {
                            str = M0.title;
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pl.U2(qf6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.a0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new zdc(pl.o()), indexOf, format.length() + indexOf, 33);
                        }
                        qdVar.U = spannableStringBuilder;
                    } else {
                        if (M0 != null) {
                            str = M0.title;
                        }
                        qdVar.U = pl.U2(qf6.a0(null, null, 2131754392, sb, str));
                    }
                    ji2[] ji2VarArr = new ji2[1];
                    if (!oe2.T(M0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        ji2 ji2Var = new ji2(1, this.resourceProvider, getParentActivity());
                        ji2VarArr[0] = ji2Var;
                        ji2Var.setBackground(wtb.L0(false));
                        ji2VarArr[0].setMultiline(true);
                        if (this.a0.m() == 1) {
                            ji2VarArr[0].e(pl.U2(qf6.a0(null, null, 2131754386, mhc.k(getMessagesController().X1(Long.valueOf(this.a0.j(0))), true))), "", true, false, false);
                        } else {
                            ji2VarArr[0].e(qf6.M0(2131754391, null), "", true, false, false);
                        }
                        ji2 ji2Var2 = ji2VarArr[0];
                        if (qf6.a0) {
                            M = pl.M(16.0f);
                        } else {
                            M = pl.M(8.0f);
                        }
                        if (qf6.a0) {
                            M2 = pl.M(8.0f);
                        } else {
                            M2 = pl.M(16.0f);
                        }
                        ji2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(ji2VarArr[0], sye.o(-1, -2));
                        ji2VarArr[0].setOnClickListener(new re(ji2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(qf6.M0(2131754479, null), new y54(this, ji2VarArr, (byte) 7));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                    showDialog(qdVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.a0.m(); i4++) {
                    arrayList.add(getMessagesController().q1(getMessagesController().X1(Long.valueOf(this.a0.j(i4)))));
                }
                ah7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = new TLRPC.TL_channels_inviteToChannel();
                    tL_channels_inviteToChannel.channel = messagesController2.h1(j);
                    tL_channels_inviteToChannel.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(tL_channels_inviteToChannel, new qc7(messagesController2, tL_channels_inviteToChannel, j, (byte) 7));
                }
                getNotificationCenter().k(es7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new cw1(bundle), true);
                return true;
            } else if (this.F) {
                if (z2) {
                    q0(0);
                    return true;
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < this.a0.m(); i5++) {
                    arrayList2.add(Long.valueOf(this.a0.j(i5)));
                }
                if (!this.P && !this.Q) {
                    Bundle bundle2 = new Bundle();
                    int size = arrayList2.size();
                    long[] jArr = new long[size];
                    for (int i6 = 0; i6 < size; i6++) {
                        jArr[i6] = ((Long) arrayList2.get(i6)).longValue();
                    }
                    bundle2.putLongArray("result", jArr);
                    bundle2.putInt("chatType", i2);
                    bundle2.putBoolean("forImport", this.O);
                    presentFragment(new tg5(bundle2));
                    return true;
                }
                ig5 ig5Var = this.x;
                if (ig5Var != null) {
                    if (this.Y != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.Z != null) {
                        z3 = true;
                    }
                    ig5Var.a(arrayList2, z, z3);
                }
                finishFragment();
                return true;
            }
        }
        return false;
    }

    public final void t0(ArrayList arrayList, boolean z, boolean z2) {
        Object X1;
        HashSet hashSet = this.g0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.h0 = z;
        this.i0 = z2;
        eg5 eg5Var = this.h;
        if (eg5Var == null) {
            this.j0 = arrayList;
            this.k0 = z;
            this.l0 = z2;
            return;
        }
        vg5 vg5Var = this.Y;
        if (z) {
            if (vg5Var == null) {
                vg5 vg5Var2 = new vg5(getParentActivity(), "premium");
                this.Y = vg5Var2;
                this.h.a(vg5Var2);
                this.Y.setOnClickListener(this);
            }
        } else if (vg5Var != null) {
            eg5Var.c(vg5Var);
            this.Y = null;
        }
        vg5 vg5Var3 = this.Z;
        if (z2) {
            if (vg5Var3 == null) {
                vg5 vg5Var4 = new vg5(getParentActivity(), "miniApps");
                this.Z = vg5Var4;
                this.h.a(vg5Var4);
                this.Z.setOnClickListener(this);
            }
        } else if (vg5Var3 != null) {
            this.h.c(vg5Var3);
            this.Z = null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Long l = (Long) obj;
            long longValue = l.longValue();
            if (longValue < 0) {
                X1 = getMessagesController().M0(Long.valueOf(-longValue));
            } else {
                X1 = getMessagesController().X1(l);
            }
            if (X1 != null) {
                vg5 vg5Var5 = new vg5(getParentActivity(), X1);
                this.h.a(vg5Var5);
                vg5Var5.setOnClickListener(this);
            }
        }
        nt4 nt4Var = this.h.d;
        AnimatorSet animatorSet = nt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            nt4Var.a.setupEndValues();
            nt4Var.a.cancel();
        }
        pl.X3(this.n);
    }

    public final void u0(int i) {
        if (this.isPaused) {
            return;
        }
        pl.L(this.n, new fn3(this, i, (byte) 16));
    }

    public final void v0() {
        if (this.G == null) {
            return;
        }
        this.c.a(!this.a0.i(), true);
    }

    public final void w0() {
        lg5 lg5Var;
        l7 l7Var = this.f.r;
        if (l7Var == null) {
            return;
        }
        if (this.N == 2) {
            l7Var.setHint(qf6.M0(2131754389, null));
        } else if (!this.S && ((lg5Var = this.w) == null || lg5Var.H != 0)) {
            if (!this.P && !this.Q) {
                if (this.R) {
                    l7Var.setHint(qf6.M0(2131748030, null));
                    return;
                } else {
                    l7Var.setHint(qf6.M0(2131745308, null));
                    return;
                }
            }
            l7Var.setHint(qf6.M0(2131745481, null));
        } else {
            l7Var.setHint(qf6.M0(2131745482, null));
        }
    }

    public final void x0() {
        boolean z = this.P;
        int i = this.N;
        boolean z2 = this.S;
        if (!z && !this.Q && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(qf6.G(this.a0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.a0.i();
                int i3 = this.L;
                if (i2) {
                    this.actionBar.setSubtitle(qf6.a0(null, null, 2131748362, qf6.G(i3 + (this.R ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(qf6.J0(this.a0.m(), "MembersCountSelected"), Integer.valueOf(this.a0.m()), Integer.valueOf(i3)));
                }
            }
        }
        if (i != 2 && z2) {
            if (this.F && this.b0.isEmpty()) {
                this.E.e(false, true);
                this.F = false;
            } else if (!this.F && !this.b0.isEmpty()) {
                this.E.e(true, true);
                this.F = true;
            }
        }
    }

    public final void y0() {
        try {
            mc9 mc9Var = this.n;
            if (mc9Var != null) {
                mc9Var.E1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            eg5 eg5Var = this.h;
            if (eg5Var != null && eg5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof vg5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void Q() {
    }

    public void r0(HashSet hashSet) {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void G(float f, int i) {
    }
}
