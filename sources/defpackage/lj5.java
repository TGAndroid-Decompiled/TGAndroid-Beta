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
public class lj5 extends e implements ax7, lc4, View.OnClickListener, x2g {
    public ru4 H;
    public boolean I;
    public v91 J;
    public final long K;
    public final long L;
    public dxb M;
    public sp6 N;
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
    public final mc4 b;
    public rj5 b0;
    public final fo0 c;
    public rj5 c0;
    public zc d;
    public sp6 d0;
    public u91 e;
    public ArrayList e0;
    public jv4 f;
    public rj5 f0;
    public int g0;
    public dj5 h;
    public bh8 h0;
    public boolean i0;
    public final HashSet j0;
    public boolean k0;
    public boolean l0;
    public ArrayList m0;
    public ch9 n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public xb6 r;
    public int r0;
    public scb s;
    public final Rect s0;
    public final ju3 t0;
    public final e75 u0;
    public fif v0;
    public jj5 w;
    public final ArrayList w0;
    public gj5 x;
    public final RectF x0;
    public fj5 y;
    public final RectF y0;

    public lj5(Bundle bundle) {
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
        i63 i63Var = i63.h;
        this.b = new mc4(3, this, i63Var, 350L);
        this.c = new fo0(4, this, i63Var, 350L, false);
        this.d0 = new sp6();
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
            this.t0 = new ju3(false);
            this.u0 = new e75(null);
            return;
        }
        this.t0 = null;
        this.u0 = null;
    }

    public final boolean A0() {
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
                    String G = fj6.G(this.d0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.d0.m(); i3++) {
                        k2d b2 = getMessagesController().b2(Long.valueOf(this.d0.j(i3)));
                        if (b2 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(jx2.m(0, b2.first_name, b2.last_name));
                            sb.append("**");
                        }
                    }
                    mk7 messagesController = getMessagesController();
                    if (j == 0) {
                        j = this.L;
                    }
                    bxb O0 = messagesController.O0(Long.valueOf(j));
                    String str = "";
                    if (this.d0.m() > 5) {
                        int m = this.d0.m();
                        if (O0 != null) {
                            str = O0.title;
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nm.X2(fj6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.d0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new s6f(nm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        zeVar.X = spannableStringBuilder;
                    } else {
                        if (O0 != null) {
                            str = O0.title;
                        }
                        zeVar.X = nm.X2(fj6.a0(null, null, 2131754392, sb, str));
                    }
                    oi2[] oi2VarArr = new oi2[1];
                    if (!qe2.T(O0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        oi2 oi2Var = new oi2(1, this.resourceProvider, getParentActivity());
                        oi2VarArr[0] = oi2Var;
                        oi2Var.setBackground(yle.L0(false));
                        oi2VarArr[0].setMultiline(true);
                        if (this.d0.m() == 1) {
                            oi2VarArr[0].e(nm.X2(fj6.a0(null, null, 2131754386, faf.k(getMessagesController().b2(Long.valueOf(this.d0.j(0))), true))), "", true, false, false);
                        } else {
                            oi2VarArr[0].e(fj6.M0(2131754391, null), "", true, false, false);
                        }
                        oi2 oi2Var2 = oi2VarArr[0];
                        if (fj6.a0) {
                            M = nm.M(16.0f);
                        } else {
                            M = nm.M(8.0f);
                        }
                        if (fj6.a0) {
                            M2 = nm.M(8.0f);
                        } else {
                            M2 = nm.M(16.0f);
                        }
                        oi2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(oi2VarArr[0], euh.o(-1, -2));
                        oi2VarArr[0].setOnClickListener(new si(oi2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(fj6.M0(2131754479, null), new jx3(this, oi2VarArr, (byte) 10));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    showDialog(zeVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<sbc> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.d0.m(); i4++) {
                    arrayList.add(getMessagesController().u1(getMessagesController().b2(Long.valueOf(this.d0.j(i4)))));
                }
                mk7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    wtd wtdVar = new wtd();
                    wtdVar.channel = messagesController2.j1(j);
                    wtdVar.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(wtdVar, new eg7(messagesController2, wtdVar, j, (byte) 8));
                }
                getNotificationCenter().k(ex7.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new yv1(bundle), true);
                return true;
            } else if (this.I) {
                if (z2) {
                    y0(0);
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
                    presentFragment(new pj5(bundle2));
                    return true;
                }
                gj5 gj5Var = this.x;
                if (gj5Var != null) {
                    if (this.b0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.c0 != null) {
                        z3 = true;
                    }
                    gj5Var.a(arrayList2, z, z3);
                }
                finishFragment();
                return true;
            }
        }
        return false;
    }

    public final void B0(ArrayList arrayList, boolean z, boolean z2) {
        Object b2;
        HashSet hashSet = this.j0;
        hashSet.clear();
        hashSet.addAll(arrayList);
        this.k0 = z;
        this.l0 = z2;
        dj5 dj5Var = this.h;
        if (dj5Var == null) {
            this.m0 = arrayList;
            this.n0 = z;
            this.o0 = z2;
            return;
        }
        rj5 rj5Var = this.b0;
        if (z) {
            if (rj5Var == null) {
                rj5 rj5Var2 = new rj5(getParentActivity(), "premium");
                this.b0 = rj5Var2;
                this.h.a(rj5Var2);
                this.b0.setOnClickListener(this);
            }
        } else if (rj5Var != null) {
            dj5Var.c(rj5Var);
            this.b0 = null;
        }
        rj5 rj5Var3 = this.c0;
        if (z2) {
            if (rj5Var3 == null) {
                rj5 rj5Var4 = new rj5(getParentActivity(), "miniApps");
                this.c0 = rj5Var4;
                this.h.a(rj5Var4);
                this.c0.setOnClickListener(this);
            }
        } else if (rj5Var3 != null) {
            this.h.c(rj5Var3);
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
                rj5 rj5Var5 = new rj5(getParentActivity(), b2);
                this.h.a(rj5Var5);
                rj5Var5.setOnClickListener(this);
            }
        }
        mv4 mv4Var = this.h.d;
        AnimatorSet animatorSet = mv4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            mv4Var.a.setupEndValues();
            mv4Var.a.cancel();
        }
        nm.a4(this.n);
    }

    public final void C0(int i) {
        if (this.isPaused) {
            return;
        }
        nm.L(this.n, new l23(this, i, (byte) 16));
    }

    public final void D0() {
        if (this.J == null) {
            return;
        }
        this.c.a(!this.d0.i(), true);
    }

    public final void E0() {
        jj5 jj5Var;
        l7 l7Var = this.f.r;
        if (l7Var == null) {
            return;
        }
        if (this.Q == 2) {
            l7Var.setHint(fj6.M0(2131754389, null));
        } else if (!this.V && ((jj5Var = this.w) == null || jj5Var.K != 0)) {
            if (!this.S && !this.T) {
                if (this.U) {
                    l7Var.setHint(fj6.M0(2131747888, null));
                    return;
                } else {
                    l7Var.setHint(fj6.M0(2131745118, null));
                    return;
                }
            }
            l7Var.setHint(fj6.M0(2131745297, null));
        } else {
            l7Var.setHint(fj6.M0(2131745298, null));
        }
    }

    public final void F0() {
        boolean z = this.S;
        int i = this.Q;
        boolean z2 = this.V;
        if (!z && !this.T && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(fj6.G(this.d0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.d0.i();
                int i3 = this.O;
                if (i2) {
                    this.actionBar.setSubtitle(fj6.a0(null, null, 2131748225, fj6.G(i3 + (this.U ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(fj6.J0(this.d0.m(), "MembersCountSelected"), Integer.valueOf(this.d0.m()), Integer.valueOf(i3)));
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

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            t0();
            jv4 jv4Var = this.f;
            mc4 mc4Var2 = this.b;
            jv4Var.setTranslationY(mc4Var2.f);
            s0();
            this.e.setTranslationY(nm.M(48.0f) + mc4Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((fo0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            q0();
            s0();
        }
    }

    public final void G0() {
        try {
            ch9 ch9Var = this.n;
            if (ch9Var != null) {
                ch9Var.F1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            dj5 dj5Var = this.h;
            if (dj5Var != null && dj5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof rj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final View Z() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.Ki));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.h6));
        hashSet.add(Integer.valueOf(yle.Ji));
        hashSet.add(Integer.valueOf(yle.Ii));
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final boolean canBeginSlide() {
        return p0(true);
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
        this.X = false;
        this.W = false;
        this.e0.clear();
        this.d0.b();
        this.f0 = null;
        boolean z = this.V;
        int i3 = this.Q;
        if (i3 == 2) {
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
        } else if (i3 == 2) {
            this.actionBar.setTitle(fj6.M0(2131752469, null));
        } else if (z4) {
            this.actionBar.setTitle(fj6.M0(2131747889, null));
        } else if (z) {
            int i4 = (this.L > 0L ? 1 : (this.L == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(fj6.M0(2131752469, null));
            } else {
                aVar.setTitle(fj6.M0(2131749142, null));
            }
        } else {
            int i5 = this.Y;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(fj6.M0(2131750728, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(fj6.M0(2131754222, null));
                } else {
                    aVar2.setTitle(fj6.M0(2131754220, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(fj6.M0(2131750652, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(fj6.M0(2131747893, null));
                } else {
                    aVar3.setTitle(fj6.M0(2131747891, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131747874;
                } else {
                    i = 2131747890;
                }
                aVar4.setTitle(fj6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 24));
        this.f = new jv4(context, this.resourceProvider);
        ie ieVar = new ie((byte) 28, context, this);
        this.fragmentView = ieVar;
        ieVar.setFocusableInTouchMode(true);
        ieVar.setDescendantFocusability(131072);
        dj5 dj5Var = new dj5(this, context, this.currentAccount);
        this.h = dj5Var;
        dj5Var.setDelegate(new zi5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new aj5(this, (byte) 1));
        dj5 dj5Var2 = this.h;
        this.d0 = dj5Var2.b;
        this.e0 = dj5Var2.c;
        E0();
        this.f.r.setOnEditorActionListener(new s6(this, (byte) 14));
        this.f.r.setOnKeyListener(new ej5(this, (byte) 0));
        this.f.r.addTextChangedListener(new i25(this, (byte) 2));
        ArrayList arrayList = this.m0;
        if (arrayList != null) {
            B0(arrayList, this.n0, this.o0);
        }
        lp4 lp4Var = new lp4(context, null);
        lp4Var.setViewType(6);
        lp4Var.x = false;
        scb scbVar = new scb(context, lp4Var, 1, null);
        this.s = scbVar;
        scbVar.addView(lp4Var);
        this.s.e(true, false);
        this.s.d.setText(fj6.M0(2131747703, null));
        this.r = new xb6(1, false);
        ch9 ch9Var = new ch9(context, null);
        this.n = ch9Var;
        ch9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        ch9 ch9Var2 = this.n;
        jj5 jj5Var = new jj5(this, context);
        this.w = jj5Var;
        ch9Var2.setAdapter(jj5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        ch9 ch9Var3 = this.n;
        if (fj6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        ch9Var3.setVerticalScrollbarPosition(i2);
        ch9 ch9Var4 = this.n;
        float f = -this.a;
        ieVar.addView(ch9Var4, euh.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        ieVar.addView(this.s);
        this.n.setOnItemClickListener(new k0(this, context, (byte) 13));
        this.n.setOnScrollListener(new fq2(this, (byte) 20));
        ch9 ch9Var5 = this.n;
        ch9Var5.a2 = true;
        ch9Var5.b2 = false;
        ru4 ru4Var = new ru4(this.resourceProvider, context, false);
        this.H = ru4Var;
        if (!z2 && !z3 && !z) {
            ff0 ff0Var = new ff0(false);
            ff0Var.l = (short) 180;
            ff0Var.invalidateSelf();
            this.H.c.setImageDrawable(ff0Var);
        } else {
            ru4Var.c.setImageResource(2131231204);
        }
        if (!z4) {
            ieVar.addView(this.H, ru4.b());
        }
        this.H.setOnClickListener(new aj5(this, (byte) 2));
        this.H.e(this.I, false);
        this.H.setContentDescription(fj6.M0(2131747786, null));
        if (z4) {
            this.J = new v91(this, context);
            View view = new View(context);
            ane.h(yle.X6, this.resourceProvider, view);
            this.J.addView(view, euh.d(-1, 1.0f / nm.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(nm.M(14.0f), nm.M(14.0f), nm.M(14.0f), nm.M(14.0f));
            this.J.addView(linearLayout, euh.e(-1, -2, 87));
            w61 w61Var = new w61(this.resourceProvider, context, true);
            w61Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new to2(2131232653, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) fj6.M0(2131749123, null));
            w61Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(w61Var, euh.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            w61Var.setOnClickListener(new aj5(this, (byte) 3));
            w61 w61Var2 = new w61(this.resourceProvider, context, true);
            w61Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new to2(2131232655, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) fj6.M0(2131749124, null));
            w61Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(w61Var2, euh.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            w61Var2.setOnClickListener(new aj5(this, (byte) 4));
            ieVar.addView(this.J, euh.e(-1, -2, 87));
            q0();
        }
        F0();
        zc zcVar = new zc(this, context);
        this.d = zcVar;
        ieVar.addView(zcVar, euh.e(-1, 0, 48));
        ieVar.addView(this.actionBar);
        ieVar.addView(this.f, euh.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        ieVar.addView(this.h);
        ch9 ch9Var6 = this.n;
        Objects.requireNonNull(ch9Var6);
        this.v0 = new fif(ch9Var6, ieVar, new cj5(ch9Var6, (byte) 0));
        this.n.J0(new bj5(this, (byte) 3));
        u91 u91Var = new u91(context, this.parentLayout);
        this.e = u91Var;
        ((fo0) u91Var.c).a(false, false);
        ieVar.addView(this.e, euh.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        View view2 = this.fragmentView;
        zi5 zi5Var = new zi5(this, (byte) 3);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(view2, zi5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.N) {
            jj5 jj5Var = this.w;
            if (jj5Var != null) {
                jj5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = mk7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof sj5) {
                            ((sj5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == ex7.T) {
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
        arrayList.add(new cne(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f7));
        arrayList.add(new cne(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.g7));
        arrayList.add(new cne(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.h7));
        arrayList.add(new cne(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(this.n, 4, new Class[]{sj5.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.Ji));
        arrayList.add(new cne(this.n, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.c7));
        arrayList.add(new cne(this.n, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.d7));
        arrayList.add(new cne(this.n, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.e7));
        arrayList.add(new cne(this.h.getSpansContainer(), 0, new Class[]{rj5.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Li));
        arrayList.add(new cne(this.h.getSpansContainer(), 0, new Class[]{rj5.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Mi));
        arrayList.add(new cne(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
        arrayList.add(new cne(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.s6));
        if (this.h0 != null) {
            arrayList.addAll(new ArrayList());
        }
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0() {
        ju3 ju3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (ju3Var = this.t0) != null) {
            int M = nm.M(48.0f);
            float measuredHeight = this.actionBar.getMeasuredHeight() + nm.M(48.0f) + this.g0;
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
            ju3Var.g(i, this.w0);
            ju3Var.e(this.v0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!p0(z)) {
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onClick(View view) {
        rj5 rj5Var = (rj5) view;
        if (rj5Var.H) {
            this.f0 = null;
            this.h.c(rj5Var);
            F0();
            u0();
            return;
        }
        rj5 rj5Var2 = this.f0;
        if (rj5Var2 != null) {
            rj5Var2.a();
        }
        this.f0 = rj5Var;
        rj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ex7.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ex7.T);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            jv4 jv4Var = this.f;
            if (jv4Var != null) {
                jv4Var.updateColors();
            }
            ru4 ru4Var = this.H;
            if (ru4Var != null) {
                ru4Var.updateColors();
            }
            G0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final boolean p0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj5.p0(boolean):boolean");
    }

    public final void q0() {
        int i;
        v91 v91Var = this.J;
        if (v91Var == null) {
            return;
        }
        float f = this.c.e;
        v91Var.setTranslationY((1.0f - f) * nm.M(12.0f));
        this.J.setAlpha(f);
        v91 v91Var2 = this.J;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        v91Var2.setVisibility(i);
    }

    @Override
    public final void r(b4g b4gVar) {
        this.r0 = b4gVar.a.f(8).d;
        r0();
    }

    public final void r0() {
        ru4 ru4Var = this.H;
        if (ru4Var != null) {
            ru4Var.setTranslationY(-Math.max(this.q0, this.r0));
        }
    }

    public final void s0() {
        if (this.n.f1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.q0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + nm.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int A = zt6.A(b, this.n.getMeasuredHeight(), (int) ((nm.M(76.0f) + i) * this.c.e));
        Rect rect = this.s0;
        rect.set(0, measuredHeight, measuredWidth, A);
        this.n.setClipBounds(rect);
    }

    public final void t0() {
        int i;
        byte b;
        if (this.U) {
            i = nm.M(76.0f);
        } else {
            i = 0;
        }
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + nm.M(b + 48) + ((int) this.b.f), 0, nm.M(this.a) + this.q0 + i);
        this.s.setPadding(0, 0, 0, this.q0);
    }

    public final void u0() {
        String M0;
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        int childCount = this.n.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.n.getChildAt(i);
            if (childAt instanceof sj5) {
                sj5 sj5Var = (sj5) childAt;
                Object object = sj5Var.getObject();
                if (object instanceof k2d) {
                    j = ((k2d) object).id;
                } else if (object instanceof bxb) {
                    j = -((bxb) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            if (this.b0 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            sj5Var.c(z2, true);
                            sj5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.c0 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            sj5Var.c(z, true);
                            sj5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    sp6 sp6Var = this.N;
                    if (sp6Var != null && sp6Var.h(j) >= 0) {
                        sj5Var.c(true, false);
                        sj5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.d0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        sj5Var.c(z3, true);
                        sj5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof kd5) {
                this.n.getClass();
                if (RecyclerView.U(childAt) == this.w.w) {
                    kd5 kd5Var = (kd5) childAt;
                    if (this.b0 == null && this.d0.i()) {
                        M0 = "";
                    } else {
                        M0 = fj6.M0(2131751380, null);
                    }
                    kd5Var.a(M0, new aj5(this, (byte) 0));
                }
            }
        }
    }

    public final void v0(Canvas canvas, RectF rectF, Paint paint) {
        e75 e75Var;
        canvas.drawRect(rectF, paint);
        if (apa.f() && (e75Var = this.u0) != null) {
            e75Var.n(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
            int alpha = paint.getAlpha();
            paint.setAlpha(178);
            canvas.drawRect(rectF, paint);
            paint.setAlpha(alpha);
        }
    }

    public final HashSet w0() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.d0.m(); i++) {
            hashSet.add(Long.valueOf(this.d0.j(i)));
        }
        return hashSet;
    }

    public final void x0(Context context, View view, int i) {
        long j;
        String str;
        o41 K;
        boolean z;
        jj5 jj5Var = this.w;
        if (i == jj5Var.x) {
            int i2 = this.currentAccount;
            ule uleVar = this.resourceProvider;
            bj5 bj5Var = new bj5(this, (byte) 0);
            ze zeVar = new ze(3, null, context);
            zeVar.r(500L);
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new vv0(i2, zeVar, context, uleVar, bj5Var, (byte) 1));
            return;
        }
        long j2 = this.L;
        if (i == 0 && jj5Var.J != 0 && !jj5Var.n) {
            dxb dxbVar = this.M;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            bh8 bh8Var = new bh8(context, this, dxbVar, this.K, z);
            this.h0 = bh8Var;
            showDialog(bh8Var);
        } else if (view instanceof sj5) {
            sj5 sj5Var = (sj5) view;
            if (sj5Var.r) {
                rj5 rj5Var = this.b0;
                if (rj5Var == null) {
                    rj5 rj5Var2 = new rj5(this.f.r.getContext(), "premium");
                    this.b0 = rj5Var2;
                    this.h.a(rj5Var2);
                    this.b0.setOnClickListener(this);
                } else {
                    this.h.c(rj5Var);
                    this.b0 = null;
                }
                u0();
            } else if (sj5Var.s) {
                rj5 rj5Var3 = this.c0;
                if (rj5Var3 == null) {
                    rj5 rj5Var4 = new rj5(this.f.r.getContext(), "miniapps");
                    this.c0 = rj5Var4;
                    this.h.a(rj5Var4);
                    this.c0.setOnClickListener(this);
                } else {
                    this.h.c(rj5Var3);
                    this.c0 = null;
                }
                u0();
            } else {
                Object object = sj5Var.getObject();
                boolean z2 = object instanceof k2d;
                if (z2) {
                    j = ((k2d) object).id;
                } else if (object instanceof bxb) {
                    j = -((bxb) object).id;
                } else {
                    return;
                }
                sp6 sp6Var = this.N;
                if (sp6Var == null || sp6Var.h(j) < 0) {
                    if (sj5Var.S) {
                        int i3 = -this.p0;
                        this.p0 = i3;
                        nm.F3(i3, sj5Var, null);
                        oy0.APP_ERROR.a();
                        if (j >= 0) {
                            str = faf.r(mk7.w1(this.currentAccount).b2(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (mk7.w1(this.currentAccount).R3()) {
                            K = v41.b0(this).Q(2131624228, 36, nm.X2(fj6.a0(null, null, 2131743175, str)));
                        } else {
                            K = v41.b0(this).K(2131624228, nm.X2(fj6.a0(null, null, 2131743175, str)), fj6.M0(2131743174, null), new bj5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    rj5 rj5Var5 = (rj5) this.d0.f(j);
                    if (rj5Var5 != null) {
                        this.h.c(rj5Var5);
                    } else {
                        int i4 = this.O;
                        if (i4 == 0 || this.d0.m() != i4) {
                            if (this.Q == 0 && this.d0.m() == getMessagesController().T2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = fj6.M0(2131689472, null);
                                ze zeVar2 = alertDialog$Builder.a;
                                zeVar2.V = M0;
                                zeVar2.X = fj6.M0(2131744788, null);
                                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                showDialog(zeVar2);
                                return;
                            }
                            if (z2) {
                                k2d k2dVar = (k2d) object;
                                if (this.V && k2dVar.bot) {
                                    if (j2 == 0) {
                                        if (k2dVar.bot_nochats) {
                                            try {
                                                v41.b0(this).t(fj6.M0(2131753063, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                ug4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        bxb O0 = getMessagesController().O0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = qe2.w(4, O0);
                                        ze zeVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            zeVar3.V = fj6.M0(2131754454, null);
                                            zeVar3.X = fj6.M0(2131754453, null);
                                            alertDialog$Builder2.j(fj6.M0(2131754459, null), new jx3(this, k2dVar, (byte) 9));
                                            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                        } else {
                                            zeVar3.X = fj6.M0(2131752509, null);
                                            alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                                        }
                                        showDialog(zeVar3);
                                        return;
                                    }
                                }
                                getMessagesController().n4(k2dVar, !this.X, false);
                            } else if (object instanceof bxb) {
                                getMessagesController().f4((bxb) object, !this.X);
                            }
                            rj5 rj5Var6 = new rj5(this.f.r.getContext(), object);
                            this.h.a(rj5Var6);
                            rj5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    F0();
                    if (!this.X && !this.W) {
                        u0();
                    } else {
                        nm.J3(this.f.r);
                    }
                    if (this.f.r.length() > 0) {
                        this.f.r.setText((CharSequence) null);
                    }
                }
            }
        }
    }

    public final void y0(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.d0.m(); i2++) {
            arrayList.add(getMessagesController().b2(Long.valueOf(this.d0.j(i2))));
        }
        fj5 fj5Var = this.y;
        if (fj5Var != null) {
            fj5Var.h(i, arrayList);
        }
        finishFragment();
    }

    @Override
    public final void X() {
    }

    @Override
    public final void z() {
    }

    public void z0(HashSet hashSet) {
    }

    @Override
    public final void V(float f, int i) {
    }
}
