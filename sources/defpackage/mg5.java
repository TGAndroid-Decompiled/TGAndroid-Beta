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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class mg5 extends e implements ss7, ka4, View.OnClickListener, nag {
    public ds4 H;
    public boolean I;
    public b10 J;
    public final long K;
    public final long L;
    public lqb M;
    public bm6 N;
    public final int O;
    public String P;
    public final int Q;
    public final boolean R;
    public final boolean S;
    public final boolean T;
    public final boolean U;
    public final boolean V;
    public boolean W;
    public boolean X;
    public final int Y;
    public final boolean Z;
    public final byte a;
    public final boolean a0;
    public final la4 b;
    public sg5 b0;
    public final zn0 c;
    public sg5 c0;
    public bd d;
    public bm6 d0;
    public i91 e;
    public ArrayList e0;
    public vs4 f;
    public sg5 f0;
    public int g0;
    public eg5 h;
    public fc8 h0;
    public boolean i0;
    public final HashSet j0;
    public boolean k0;
    public boolean l0;
    public ArrayList m0;
    public rb9 n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public l86 r;
    public int r0;
    public r5b s;
    public final Rect s0;
    public final ts3 t0;
    public final k45 u0;
    public iqf v0;
    public kg5 w;
    public final ArrayList w0;
    public hg5 x;
    public final RectF x0;
    public gg5 y;
    public final RectF y0;

    public mg5(Bundle bundle) {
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
        t43 t43Var = t43.h;
        this.b = new la4(3, this, t43Var, 350L);
        this.c = new zn0(4, this, t43Var, 350L, false);
        this.d0 = new bm6();
        this.e0 = new ArrayList();
        this.j0 = new HashSet();
        this.p0 = -4;
        this.s0 = new Rect();
        ArrayList arrayList = new ArrayList(2);
        this.w0 = arrayList;
        RectF rectF = new RectF();
        this.x0 = rectF;
        RectF rectF2 = new RectF();
        this.y0 = rectF2;
        arrayList.add(rectF);
        arrayList.add(rectF2);
        int i3 = bundle.getInt("chatType", 0);
        this.Q = i3;
        this.R = bundle.getBoolean("forImport", false);
        boolean z = bundle.getBoolean("isAlwaysShare", false);
        this.S = z;
        boolean z2 = bundle.getBoolean("isNeverShare", false);
        this.T = z2;
        boolean z3 = bundle.getBoolean("isCall", false);
        this.U = z3;
        boolean z4 = bundle.getBoolean("addToGroup", false);
        this.V = z4;
        this.Y = bundle.getInt("chatAddType", 0);
        this.Z = bundle.getBoolean("allowPremium", false);
        this.a0 = bundle.getBoolean("allowMiniapps", false);
        this.K = bundle.getLong("chatId");
        this.L = bundle.getLong("channelId");
        if (!z && !z2 && !z4) {
            if (z3) {
                this.O = getMessagesController().r4.O3.f() - 1;
            } else {
                if (i3 == 0) {
                    i = getMessagesController().V2;
                } else {
                    i = getMessagesController().U2;
                }
                this.O = i;
            }
        } else {
            this.O = 0;
        }
        if (i2 >= 31) {
            this.t0 = new ts3(false);
            this.u0 = new k45(null);
            return;
        }
        this.t0 = null;
        this.u0 = null;
    }

    public final void A0(ArrayList arrayList, boolean z, boolean z2) {
        Object b2;
        HashSet hashSet = this.j0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.k0 = z;
        this.l0 = z2;
        eg5 eg5Var = this.h;
        if (eg5Var == null) {
            this.m0 = arrayList;
            this.n0 = z;
            this.o0 = z2;
            return;
        }
        sg5 sg5Var = this.b0;
        if (z) {
            if (sg5Var == null) {
                sg5 sg5Var2 = new sg5(getParentActivity(), "premium");
                this.b0 = sg5Var2;
                this.h.a(sg5Var2);
                this.b0.setOnClickListener(this);
            }
        } else if (sg5Var != null) {
            eg5Var.c(sg5Var);
            this.b0 = null;
        }
        sg5 sg5Var3 = this.c0;
        if (z2) {
            if (sg5Var3 == null) {
                sg5 sg5Var4 = new sg5(getParentActivity(), "miniApps");
                this.c0 = sg5Var4;
                this.h.a(sg5Var4);
                this.c0.setOnClickListener(this);
            }
        } else if (sg5Var3 != null) {
            this.h.c(sg5Var3);
            this.c0 = null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Long l = (Long) obj;
            long longValue = l.longValue();
            if (longValue < 0) {
                b2 = getMessagesController().O0(Long.valueOf(-longValue));
            } else {
                b2 = getMessagesController().b2(l);
            }
            if (b2 != null) {
                sg5 sg5Var5 = new sg5(getParentActivity(), b2);
                this.h.a(sg5Var5);
                sg5Var5.setOnClickListener(this);
            }
        }
        ys4 ys4Var = this.h.d;
        AnimatorSet animatorSet = ys4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ys4Var.a.setupEndValues();
            ys4Var.a.cancel();
        }
        pm.a4(this.n);
    }

    public final void B0(int i) {
        if (this.isPaused) {
            return;
        }
        pm.L(this.n, new w03(this, i, (byte) 16));
    }

    public final void C0() {
        if (this.J == null) {
            return;
        }
        this.c.a(!this.d0.i(), true);
    }

    public final void D0() {
        kg5 kg5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.Q == 2) {
            n7Var.setHint(rf6.M0(2131754389, null));
        } else if (!this.V && ((kg5Var = this.w) == null || kg5Var.K != 0)) {
            if (!this.S && !this.T) {
                if (this.U) {
                    n7Var.setHint(rf6.M0(2131747888, null));
                    return;
                } else {
                    n7Var.setHint(rf6.M0(2131745118, null));
                    return;
                }
            }
            n7Var.setHint(rf6.M0(2131745297, null));
        } else {
            n7Var.setHint(rf6.M0(2131745298, null));
        }
    }

    public final void E0() {
        boolean z = this.S;
        int i = this.Q;
        boolean z2 = this.V;
        if (!z && !this.T && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(rf6.G(this.d0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.d0.i();
                int i3 = this.O;
                if (i2) {
                    this.actionBar.setSubtitle(rf6.a0(null, null, 2131748225, rf6.G(i3 + (this.U ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(rf6.J0(this.d0.m(), "MembersCountSelected"), Integer.valueOf(this.d0.m()), Integer.valueOf(i3)));
                }
            }
        }
        if (i != 2 && z2) {
            if (this.I && this.e0.isEmpty()) {
                this.H.e(false, true);
                this.I = false;
            } else if (!this.I && !this.e0.isEmpty()) {
                this.H.e(true, true);
                this.I = true;
            }
        }
    }

    public final void F0() {
        try {
            rb9 rb9Var = this.n;
            if (rb9Var != null) {
                rb9Var.F1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            eg5 eg5Var = this.h;
            if (eg5Var != null && eg5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof sg5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            s0();
            vs4 vs4Var = this.f;
            la4 la4Var2 = this.b;
            vs4Var.setTranslationY(la4Var2.f);
            r0();
            this.e.setTranslationY(pm.M(48.0f) + la4Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((zn0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            p0();
            r0();
        }
    }

    @Override
    public final View Y() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.Ki));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.h6));
        hashSet.add(Integer.valueOf(ave.Ji));
        hashSet.add(Integer.valueOf(ave.Ii));
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final boolean canBeginSlide() {
        return o0(true);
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
        int i3;
        this.X = false;
        this.W = false;
        this.e0.clear();
        this.d0.b();
        this.f0 = null;
        boolean z = this.V;
        int i4 = this.Q;
        if (i4 == 2) {
            this.I = true;
        } else {
            this.I = !z;
        }
        this.actionBar.setBackgroundColor(0);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        boolean isEmpty = TextUtils.isEmpty(this.P);
        boolean z2 = this.T;
        boolean z3 = this.S;
        boolean z4 = this.U;
        if (!isEmpty) {
            this.actionBar.setTitle(this.P);
        } else if (i4 == 2) {
            this.actionBar.setTitle(rf6.M0(2131752469, null));
        } else if (z4) {
            this.actionBar.setTitle(rf6.M0(2131747889, null));
        } else if (z) {
            int i5 = (this.L > 0L ? 1 : (this.L == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i5 != 0) {
                aVar.setTitle(rf6.M0(2131752469, null));
            } else {
                aVar.setTitle(rf6.M0(2131749142, null));
            }
        } else {
            int i6 = this.Y;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i6 == 2) {
                    aVar2.setTitle(rf6.M0(2131750728, null));
                } else if (i6 == 1) {
                    aVar2.setTitle(rf6.M0(2131754222, null));
                } else {
                    aVar2.setTitle(rf6.M0(2131754220, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i6 == 2) {
                    aVar3.setTitle(rf6.M0(2131750652, null));
                } else if (i6 == 1) {
                    aVar3.setTitle(rf6.M0(2131747893, null));
                } else {
                    aVar3.setTitle(rf6.M0(2131747891, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i4 == 0) {
                    i = 2131747874;
                } else {
                    i = 2131747890;
                }
                aVar4.setTitle(rf6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 24));
        this.f = new vs4(context, this.resourceProvider);
        ke keVar = new ke((byte) 28, context, this);
        this.fragmentView = keVar;
        keVar.setFocusableInTouchMode(true);
        keVar.setDescendantFocusability(131072);
        eg5 eg5Var = new eg5(this, context, this.currentAccount);
        this.h = eg5Var;
        eg5Var.setDelegate(new ag5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new bg5(this, (byte) 1));
        eg5 eg5Var2 = this.h;
        this.d0 = eg5Var2.b;
        this.e0 = eg5Var2.c;
        D0();
        this.f.r.setOnEditorActionListener(new u6(this, (byte) 14));
        this.f.r.setOnKeyListener(new fg5(this, (byte) 0));
        this.f.r.addTextChangedListener(new ez4(this, (byte) 4));
        ArrayList arrayList = this.m0;
        if (arrayList != null) {
            A0(arrayList, this.n0, this.o0);
        }
        zm4 zm4Var = new zm4(context, null);
        zm4Var.setViewType(6);
        zm4Var.x = false;
        r5b r5bVar = new r5b(context, zm4Var, 1, null);
        this.s = r5bVar;
        r5bVar.addView(zm4Var);
        this.s.e(true, false);
        this.s.d.setText(rf6.M0(2131747703, null));
        this.r = new l86(1, false);
        rb9 rb9Var = new rb9(context, null);
        this.n = rb9Var;
        rb9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        rb9 rb9Var2 = this.n;
        kg5 kg5Var = new kg5(this, context);
        this.w = kg5Var;
        rb9Var2.setAdapter(kg5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        rb9 rb9Var3 = this.n;
        if (rf6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        rb9Var3.setVerticalScrollbarPosition(i2);
        rb9 rb9Var4 = this.n;
        float f = -this.a;
        keVar.addView(rb9Var4, g2i.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        keVar.addView(this.s);
        this.n.setOnItemClickListener(new k0(this, context, (byte) 13));
        this.n.setOnScrollListener(new qo2(this, (byte) 21));
        rb9 rb9Var5 = this.n;
        rb9Var5.a2 = true;
        rb9Var5.b2 = false;
        ds4 ds4Var = new ds4(this.resourceProvider, context, false);
        this.H = ds4Var;
        if (!z2 && !z3 && !z) {
            ze0 ze0Var = new ze0(false);
            ze0Var.l = (short) 180;
            ze0Var.invalidateSelf();
            this.H.c.setImageDrawable(ze0Var);
        } else {
            ds4Var.c.setImageResource(2131231204);
        }
        if (!z4) {
            keVar.addView(this.H, ds4.b());
        }
        this.H.setOnClickListener(new bg5(this, (byte) 2));
        this.H.e(this.I, false);
        this.H.setContentDescription(rf6.M0(2131747786, null));
        if (z4) {
            this.J = new b10(this, context);
            View view = new View(context);
            bwe.h(ave.X6, this.resourceProvider, view);
            this.J.addView(view, g2i.d(-1, 1.0f / pm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(pm.M(14.0f), pm.M(14.0f), pm.M(14.0f), pm.M(14.0f));
            this.J.addView(linearLayout, g2i.e(-1, -2, 87));
            k61 k61Var = new k61(this.resourceProvider, context, true);
            k61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new fn2(2131232653, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) rf6.M0(2131749123, null));
            k61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(k61Var, g2i.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            k61Var.setOnClickListener(new bg5(this, (byte) 3));
            k61 k61Var2 = new k61(this.resourceProvider, context, true);
            k61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new fn2(2131232655, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) rf6.M0(2131749124, null));
            k61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(k61Var2, g2i.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            k61Var2.setOnClickListener(new bg5(this, (byte) 4));
            i3 = -1;
            keVar.addView(this.J, g2i.e(-1, -2, 87));
            p0();
        } else {
            i3 = -1;
        }
        E0();
        bd bdVar = new bd(this, context);
        this.d = bdVar;
        keVar.addView(bdVar, g2i.e(i3, 0, 48));
        keVar.addView(this.actionBar);
        keVar.addView(this.f, g2i.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        keVar.addView(this.h);
        rb9 rb9Var6 = this.n;
        Objects.requireNonNull(rb9Var6);
        this.v0 = new iqf(rb9Var6, keVar, new dg5(rb9Var6, (byte) 0));
        this.n.J0(new cg5(this, (byte) 3));
        i91 i91Var = new i91(context, this.parentLayout);
        this.e = i91Var;
        ((zn0) i91Var.c).a(false, false);
        keVar.addView(this.e, g2i.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        View view2 = this.fragmentView;
        ag5 ag5Var = new ag5(this, (byte) 3);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(view2, ag5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.N) {
            kg5 kg5Var = this.w;
            if (kg5Var != null) {
                kg5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = gg7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof tg5) {
                            ((tg5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ws7.T) {
            removeSelfFromStack();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        arrayList.add(new dwe(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f7));
        arrayList.add(new dwe(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.g7));
        arrayList.add(new dwe(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.h7));
        arrayList.add(new dwe(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(this.n, 4, new Class[]{tg5.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.Ji));
        arrayList.add(new dwe(this.n, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.c7));
        arrayList.add(new dwe(this.n, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.d7));
        arrayList.add(new dwe(this.n, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.e7));
        arrayList.add(new dwe(this.h.getSpansContainer(), 0, new Class[]{sg5.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Li));
        arrayList.add(new dwe(this.h.getSpansContainer(), 0, new Class[]{sg5.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Mi));
        arrayList.add(new dwe(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
        arrayList.add(new dwe(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.s6));
        if (this.h0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0() {
        ts3 ts3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (ts3Var = this.t0) != null) {
            int M = pm.M(48.0f);
            float measuredHeight = this.actionBar.getMeasuredHeight() + pm.M(48.0f) + this.g0;
            RectF rectF = this.x0;
            rectF.set(0.0f, 0.0f, this.fragmentView.getMeasuredWidth(), measuredHeight);
            float f = -M;
            rectF.inset(0.0f, f);
            if (this.J != null) {
                RectF rectF2 = this.y0;
                rectF2.set(0.0f, this.fragmentView.getMeasuredHeight() - this.J.getMeasuredHeight(), this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
                rectF2.inset(0.0f, f);
            }
            if (this.J != null && this.c.e > 0.0f) {
                i = 2;
            } else {
                i = 1;
            }
            ts3Var.g(i, this.w0);
            ts3Var.e(this.v0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public final boolean o0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg5.o0(boolean):boolean");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!o0(z)) {
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onClick(View view) {
        sg5 sg5Var = (sg5) view;
        if (sg5Var.H) {
            this.f0 = null;
            this.h.c(sg5Var);
            E0();
            t0();
            return;
        }
        sg5 sg5Var2 = this.f0;
        if (sg5Var2 != null) {
            sg5Var2.a();
        }
        this.f0 = sg5Var;
        sg5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ws7.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.T);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            vs4 vs4Var = this.f;
            if (vs4Var != null) {
                vs4Var.updateColors();
            }
            ds4 ds4Var = this.H;
            if (ds4Var != null) {
                ds4Var.updateColors();
            }
            F0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0() {
        int i;
        b10 b10Var = this.J;
        if (b10Var == null) {
            return;
        }
        float f = this.c.e;
        b10Var.setTranslationY((1.0f - f) * pm.M(12.0f));
        this.J.setAlpha(f);
        b10 b10Var2 = this.J;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        b10Var2.setVisibility(i);
    }

    @Override
    public final void q(qbg qbgVar) {
        this.r0 = qbgVar.a.f(8).d;
        q0();
    }

    public final void q0() {
        ds4 ds4Var = this.H;
        if (ds4Var != null) {
            ds4Var.setTranslationY(-Math.max(this.q0, this.r0));
        }
    }

    public final void r0() {
        if (this.n.f1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.q0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + pm.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int A = zo6.A(b, this.n.getMeasuredHeight(), (int) ((pm.M(76.0f) + i) * this.c.e));
        Rect rect = this.s0;
        rect.set(0, measuredHeight, measuredWidth, A);
        this.n.setClipBounds(rect);
    }

    public final void s0() {
        int i;
        byte b;
        if (this.U) {
            i = pm.M(76.0f);
        } else {
            i = 0;
        }
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + pm.M(b + 48) + ((int) this.b.f), 0, pm.M(this.a) + this.q0 + i);
        this.s.setPadding(0, 0, 0, this.q0);
    }

    public final void t0() {
        String M0;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        int childCount = this.n.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof tg5) {
                tg5 tg5Var = (tg5) childAt;
                Object object = tg5Var.getObject();
                if (object instanceof s8d) {
                    j = ((s8d) object).id;
                } else if (object instanceof iqb) {
                    j = -((iqb) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            if (this.b0 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            tg5Var.c(z2, true);
                            tg5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.c0 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tg5Var.c(z, true);
                            tg5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    bm6 bm6Var = this.N;
                    if (bm6Var != null && bm6Var.h(j) >= 0) {
                        tg5Var.c(true, false);
                        tg5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.d0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        tg5Var.c(z3, true);
                        tg5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof qa5) {
                this.n.getClass();
                if (RecyclerView.U(childAt) == this.w.w) {
                    qa5 qa5Var = (qa5) childAt;
                    if (this.b0 == null && this.d0.i()) {
                        M0 = "";
                    } else {
                        M0 = rf6.M0(2131751380, null);
                    }
                    qa5Var.a(M0, new bg5(this, (byte) 0));
                }
            }
        }
    }

    public final void u0(Canvas canvas, RectF rectF, Paint paint) {
        k45 k45Var;
        canvas.drawRect(rectF, paint);
        if (oia.f() && (k45Var = this.u0) != null) {
            k45Var.f(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
            int alpha = paint.getAlpha();
            paint.setAlpha(178);
            canvas.drawRect(rectF, paint);
            paint.setAlpha(alpha);
        }
    }

    public final HashSet v0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.d0.m(); i++) {
            hashSet.add(Long.valueOf(this.d0.j(i)));
        }
        return hashSet;
    }

    public final void w0(Context context, View view, int i) {
        long j;
        String str;
        c41 K;
        boolean z;
        kg5 kg5Var = this.w;
        if (i == kg5Var.x) {
            int i2 = this.currentAccount;
            wue wueVar = this.resourceProvider;
            cg5 cg5Var = new cg5(this, (byte) 0);
            bf bfVar = new bf(3, null, context);
            bfVar.r(500L);
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new kv0(i2, bfVar, context, wueVar, cg5Var, (byte) 1));
            return;
        }
        long j2 = this.L;
        if (i == 0 && kg5Var.J != 0 && !kg5Var.n) {
            lqb lqbVar = this.M;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            fc8 fc8Var = new fc8(context, this, lqbVar, this.K, z);
            this.h0 = fc8Var;
            showDialog(fc8Var);
        } else if (view instanceof tg5) {
            tg5 tg5Var = (tg5) view;
            if (tg5Var.r) {
                sg5 sg5Var = this.b0;
                if (sg5Var == null) {
                    sg5 sg5Var2 = new sg5(this.f.r.getContext(), "premium");
                    this.b0 = sg5Var2;
                    this.h.a(sg5Var2);
                    this.b0.setOnClickListener(this);
                } else {
                    this.h.c(sg5Var);
                    this.b0 = null;
                }
                t0();
            } else if (tg5Var.s) {
                sg5 sg5Var3 = this.c0;
                if (sg5Var3 == null) {
                    sg5 sg5Var4 = new sg5(this.f.r.getContext(), "miniapps");
                    this.c0 = sg5Var4;
                    this.h.a(sg5Var4);
                    this.c0.setOnClickListener(this);
                } else {
                    this.h.c(sg5Var3);
                    this.c0 = null;
                }
                t0();
            } else {
                Object object = tg5Var.getObject();
                boolean z2 = object instanceof s8d;
                if (z2) {
                    j = ((s8d) object).id;
                } else if (object instanceof iqb) {
                    j = -((iqb) object).id;
                } else {
                    return;
                }
                bm6 bm6Var = this.N;
                if (bm6Var == null || bm6Var.h(j) < 0) {
                    if (tg5Var.S) {
                        int i3 = -this.p0;
                        this.p0 = i3;
                        pm.F3(i3, tg5Var, null);
                        dy0.APP_ERROR.a();
                        if (j >= 0) {
                            str = iif.r(gg7.w1(this.currentAccount).b2(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (gg7.w1(this.currentAccount).R3()) {
                            K = j41.b0(this).Q(2131624228, 36, pm.X2(rf6.a0(null, null, 2131743173, str)));
                        } else {
                            K = j41.b0(this).K(2131624228, pm.X2(rf6.a0(null, null, 2131743173, str)), rf6.M0(2131743172, null), new cg5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    sg5 sg5Var5 = (sg5) this.d0.f(j);
                    if (sg5Var5 != null) {
                        this.h.c(sg5Var5);
                    } else {
                        int i4 = this.O;
                        if (i4 == 0 || this.d0.m() != i4) {
                            if (this.Q == 0 && this.d0.m() == getMessagesController().T2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = rf6.M0(2131689472, null);
                                bf bfVar2 = alertDialog$Builder.a;
                                bfVar2.V = M0;
                                bfVar2.X = rf6.M0(2131744786, null);
                                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                showDialog(bfVar2);
                                return;
                            }
                            if (z2) {
                                s8d s8dVar = (s8d) object;
                                if (this.V && s8dVar.bot) {
                                    if (j2 == 0) {
                                        if (s8dVar.bot_nochats) {
                                            try {
                                                j41.b0(this).t(rf6.M0(2131753063, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                qe4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        iqb O0 = getMessagesController().O0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = gd2.w(4, O0);
                                        bf bfVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            bfVar3.V = rf6.M0(2131754454, null);
                                            bfVar3.X = rf6.M0(2131754453, null);
                                            alertDialog$Builder2.j(rf6.M0(2131754459, null), new sv3(this, s8dVar, (byte) 9));
                                            alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                        } else {
                                            bfVar3.X = rf6.M0(2131752509, null);
                                            alertDialog$Builder2.j(rf6.M0(2131747363, null), null);
                                        }
                                        showDialog(bfVar3);
                                        return;
                                    }
                                }
                                getMessagesController().n4(s8dVar, !this.X, false);
                            } else if (object instanceof iqb) {
                                getMessagesController().f4(!this.X, (iqb) object);
                            }
                            sg5 sg5Var6 = new sg5(this.f.r.getContext(), object);
                            this.h.a(sg5Var6);
                            sg5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    E0();
                    if (!this.X && !this.W) {
                        t0();
                    } else {
                        pm.J3(this.f.r);
                    }
                    if (this.f.r.length() > 0) {
                        this.f.r.setText((CharSequence) null);
                    }
                }
            }
        }
    }

    public final void x0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.d0.m(); i2++) {
            arrayList.add(getMessagesController().b2(Long.valueOf(this.d0.j(i2))));
        }
        gg5 gg5Var = this.y;
        if (gg5Var != null) {
            gg5Var.g(i, arrayList);
        }
        finishFragment();
    }

    public final boolean z0() {
        boolean z;
        int M;
        int M2;
        boolean i = this.d0.i();
        boolean z2 = this.V;
        int i2 = this.Q;
        boolean z3 = false;
        if (!i || i2 == 2 || !z2) {
            long j = this.K;
            if (z2) {
                if (getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String G = rf6.G(this.d0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.d0.m(); i3++) {
                        s8d b2 = getMessagesController().b2(Long.valueOf(this.d0.j(i3)));
                        if (b2 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(uv2.m(0, b2.first_name, b2.last_name));
                            sb.append("**");
                        }
                    }
                    gg7 messagesController = getMessagesController();
                    if (j == 0) {
                        j = this.L;
                    }
                    iqb O0 = messagesController.O0(Long.valueOf(j));
                    String str = "";
                    if (this.d0.m() > 5) {
                        int m = this.d0.m();
                        if (O0 != null) {
                            str = O0.title;
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(rf6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.d0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new xef(pm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        bfVar.X = spannableStringBuilder;
                    } else {
                        if (O0 != null) {
                            str = O0.title;
                        }
                        bfVar.X = pm.X2(rf6.a0(null, null, 2131754392, sb, str));
                    }
                    bh2[] bh2VarArr = new bh2[1];
                    if (!gd2.T(O0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        bh2 bh2Var = new bh2(1, this.resourceProvider, getParentActivity());
                        bh2VarArr[0] = bh2Var;
                        bh2Var.setBackground(ave.L0(false));
                        bh2VarArr[0].setMultiline(true);
                        if (this.d0.m() == 1) {
                            bh2VarArr[0].e(pm.X2(rf6.a0(null, null, 2131754386, iif.k(getMessagesController().b2(Long.valueOf(this.d0.j(0))), true))), "", true, false, false);
                        } else {
                            bh2VarArr[0].e(rf6.M0(2131754391, null), "", true, false, false);
                        }
                        bh2 bh2Var2 = bh2VarArr[0];
                        if (rf6.a0) {
                            M = pm.M(16.0f);
                        } else {
                            M = pm.M(8.0f);
                        }
                        if (rf6.a0) {
                            M2 = pm.M(8.0f);
                        } else {
                            M2 = pm.M(16.0f);
                        }
                        bh2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(bh2VarArr[0], g2i.o(-1, -2));
                        bh2VarArr[0].setOnClickListener(new ui(bh2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(rf6.M0(2131754479, null), new sv3(this, bh2VarArr, (byte) 10));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    showDialog(bfVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<w7c> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.d0.m(); i4++) {
                    arrayList.add(getMessagesController().u1(getMessagesController().b2(Long.valueOf(this.d0.j(i4)))));
                }
                gg7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    y2e y2eVar = new y2e();
                    y2eVar.channel = messagesController2.j1(j);
                    y2eVar.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(y2eVar, new ec7(messagesController2, y2eVar, j, (byte) 8));
                }
                getNotificationCenter().k(ws7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new wu1(bundle), true);
                return true;
            } else if (this.I) {
                if (z2) {
                    x0(0);
                    return true;
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i5 = 0; i5 < this.d0.m(); i5++) {
                    arrayList2.add(Long.valueOf(this.d0.j(i5)));
                }
                if (!this.S && !this.T) {
                    Bundle bundle2 = new Bundle();
                    int size = arrayList2.size();
                    long[] jArr = new long[size];
                    for (int i6 = 0; i6 < size; i6++) {
                        jArr[i6] = ((Long) arrayList2.get(i6)).longValue();
                    }
                    bundle2.putLongArray("result", jArr);
                    bundle2.putInt("chatType", i2);
                    bundle2.putBoolean("forImport", this.R);
                    presentFragment(new qg5(bundle2));
                    return true;
                }
                hg5 hg5Var = this.x;
                if (hg5Var != null) {
                    if (this.b0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.c0 != null) {
                        z3 = true;
                    }
                    hg5Var.a(arrayList2, z, z3);
                }
                finishFragment();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void W() {
    }

    @Override
    public final void y() {
    }

    public void y0(HashSet hashSet) {
    }

    @Override
    public final void G0(float f, int i) {
    }
}
