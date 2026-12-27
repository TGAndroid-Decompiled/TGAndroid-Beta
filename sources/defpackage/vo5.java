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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class vo5 extends e implements a38, ag4, View.OnClickListener, t8f {
    public qy4 H;
    public boolean I;
    public za1 J;
    public final long K;
    public final long L;
    public TLRPC.ChatFull M;
    public fv6 N;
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
    public final bg4 b;
    public cp5 b0;
    public final bp0 c;
    public cp5 c0;
    public dd d;
    public fv6 d0;
    public ya1 e;
    public ArrayList e0;
    public iz4 f;
    public cp5 f0;
    public int g0;
    public mo5 h;
    public nn8 h0;
    public boolean i0;
    public final HashSet j0;
    public boolean k0;
    public boolean l0;
    public ArrayList m0;
    public oo9 n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public xh6 r;
    public int r0;
    public hmb s;
    public final Rect s0;
    public final kx3 t0;
    public final fb5 u0;
    public vne v0;
    public to5 w;
    public final ArrayList w0;
    public qo5 x;
    public final RectF x0;
    public po5 y;
    public final RectF y0;

    public vo5(Bundle bundle) {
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
        d93 d93Var = d93.h;
        this.b = new bg4(3, this, d93Var, 350L);
        this.c = new bp0(4, this, d93Var, 350L, false);
        this.d0 = new fv6();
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
                this.O = getMessagesController().r4.N3.f() - 1;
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
            this.t0 = new kx3(false);
            this.u0 = new fb5(null);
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
                    String G = qo6.G(this.d0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.d0.m(); i3++) {
                        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.d0.j(i3)));
                        if (b2 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(b03.m(0, b2.first_name, b2.last_name));
                            sb.append("**");
                        }
                    }
                    kq7 messagesController = getMessagesController();
                    if (j == 0) {
                        j = this.L;
                    }
                    TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
                    String str = "";
                    if (this.d0.m() > 5) {
                        int m = this.d0.m();
                        if (O0 != null) {
                            str = O0.title;
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.X2(qo6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.d0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new ice(an.o()), indexOf, format.length() + indexOf, 33);
                        }
                        dfVar.X = spannableStringBuilder;
                    } else {
                        if (O0 != null) {
                            str = O0.title;
                        }
                        dfVar.X = an.X2(qo6.a0(null, null, 2131754392, sb, str));
                    }
                    al2[] al2VarArr = new al2[1];
                    if (!yg2.T(O0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        al2 al2Var = new al2(1, this.resourceProvider, getParentActivity());
                        al2VarArr[0] = al2Var;
                        al2Var.setBackground(ord.L0(false));
                        al2VarArr[0].setMultiline(true);
                        if (this.d0.m() == 1) {
                            al2VarArr[0].e(an.X2(qo6.a0(null, null, 2131754386, zfe.k(getMessagesController().b2(Long.valueOf(this.d0.j(0))), true))), "", true, false, false);
                        } else {
                            al2VarArr[0].e(qo6.M0(2131754391, null), "", true, false, false);
                        }
                        al2 al2Var2 = al2VarArr[0];
                        if (qo6.a0) {
                            M = an.M(16.0f);
                        } else {
                            M = an.M(8.0f);
                        }
                        if (qo6.a0) {
                            M2 = an.M(8.0f);
                        } else {
                            M2 = an.M(16.0f);
                        }
                        al2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(al2VarArr[0], tzg.o(-1, -2));
                        al2VarArr[0].setOnClickListener(new eg(al2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(qo6.M0(2131754479, null), new j04(this, al2VarArr, (byte) 10));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    showDialog(dfVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.d0.m(); i4++) {
                    arrayList.add(getMessagesController().u1(getMessagesController().b2(Long.valueOf(this.d0.j(i4)))));
                }
                kq7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    yyc yycVar = new yyc();
                    yycVar.channel = messagesController2.j1(j);
                    yycVar.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(yycVar, new zl7(messagesController2, yycVar, j, (byte) 7));
                }
                getNotificationCenter().k(e38.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new rx1(bundle), true);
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
                    presentFragment(new ap5(bundle2));
                    return true;
                }
                qo5 qo5Var = this.x;
                if (qo5Var != null) {
                    if (this.b0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.c0 != null) {
                        z3 = true;
                    }
                    qo5Var.a(arrayList2, z, z3);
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
        mo5 mo5Var = this.h;
        if (mo5Var == null) {
            this.m0 = arrayList;
            this.n0 = z;
            this.o0 = z2;
            return;
        }
        cp5 cp5Var = this.b0;
        if (z) {
            if (cp5Var == null) {
                cp5 cp5Var2 = new cp5(getParentActivity(), "premium");
                this.b0 = cp5Var2;
                this.h.a(cp5Var2);
                this.b0.setOnClickListener(this);
            }
        } else if (cp5Var != null) {
            mo5Var.c(cp5Var);
            this.b0 = null;
        }
        cp5 cp5Var3 = this.c0;
        if (z2) {
            if (cp5Var3 == null) {
                cp5 cp5Var4 = new cp5(getParentActivity(), "miniApps");
                this.c0 = cp5Var4;
                this.h.a(cp5Var4);
                this.c0.setOnClickListener(this);
            }
        } else if (cp5Var3 != null) {
            this.h.c(cp5Var3);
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
                cp5 cp5Var5 = new cp5(getParentActivity(), b2);
                this.h.a(cp5Var5);
                cp5Var5.setOnClickListener(this);
            }
        }
        lz4 lz4Var = this.h.d;
        AnimatorSet animatorSet = lz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            lz4Var.a.setupEndValues();
            lz4Var.a.cancel();
        }
        an.a4(this.n);
    }

    public final void C0(int i) {
        if (this.isPaused) {
            return;
        }
        an.L(this.n, new f53(this, i, (byte) 16));
    }

    public final void D0() {
        if (this.J == null) {
            return;
        }
        this.c.a(!this.d0.i(), true);
    }

    public final void E0() {
        to5 to5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.Q == 2) {
            n7Var.setHint(qo6.M0(2131754389, null));
        } else if (!this.V && ((to5Var = this.w) == null || to5Var.K != 0)) {
            if (!this.S && !this.T) {
                if (this.U) {
                    n7Var.setHint(qo6.M0(2131747921, null));
                    return;
                } else {
                    n7Var.setHint(qo6.M0(2131745151, null));
                    return;
                }
            }
            n7Var.setHint(qo6.M0(2131745330, null));
        } else {
            n7Var.setHint(qo6.M0(2131745331, null));
        }
    }

    public final void F0() {
        boolean z = this.S;
        int i = this.Q;
        boolean z2 = this.V;
        if (!z && !this.T && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(qo6.G(this.d0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.d0.i();
                int i3 = this.O;
                if (i2) {
                    this.actionBar.setSubtitle(qo6.a0(null, null, 2131748258, qo6.G(i3 + (this.U ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(qo6.J0(this.d0.m(), "MembersCountSelected"), Integer.valueOf(this.d0.m()), Integer.valueOf(i3)));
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

    public final void G0() {
        try {
            oo9 oo9Var = this.n;
            if (oo9Var != null) {
                oo9Var.F1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            mo5 mo5Var = this.h;
            if (mo5Var != null && mo5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof cp5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            t0();
            iz4 iz4Var = this.f;
            bg4 bg4Var2 = this.b;
            iz4Var.setTranslationY(bg4Var2.f);
            s0();
            this.e.setTranslationY(an.M(48.0f) + bg4Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((bp0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            q0();
            s0();
        }
    }

    @Override
    public final View X() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.Ki));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.h6));
        hashSet.add(Integer.valueOf(ord.Ji));
        hashSet.add(Integer.valueOf(ord.Ii));
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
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
            this.actionBar.setTitle(qo6.M0(2131752469, null));
        } else if (z4) {
            this.actionBar.setTitle(qo6.M0(2131747922, null));
        } else if (z) {
            int i4 = (this.L > 0L ? 1 : (this.L == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(qo6.M0(2131752469, null));
            } else {
                aVar.setTitle(qo6.M0(2131749142, null));
            }
        } else {
            int i5 = this.Y;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(qo6.M0(2131750728, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(qo6.M0(2131754222, null));
                } else {
                    aVar2.setTitle(qo6.M0(2131754220, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(qo6.M0(2131750652, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(qo6.M0(2131747926, null));
                } else {
                    aVar3.setTitle(qo6.M0(2131747924, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131747907;
                } else {
                    i = 2131747923;
                }
                aVar4.setTitle(qo6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 24));
        this.f = new iz4(context, this.resourceProvider);
        me meVar = new me((byte) 26, context, this);
        this.fragmentView = meVar;
        meVar.setFocusableInTouchMode(true);
        meVar.setDescendantFocusability(131072);
        mo5 mo5Var = new mo5(this, context, this.currentAccount);
        this.h = mo5Var;
        mo5Var.setDelegate(new io5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new jo5(this, (byte) 1));
        mo5 mo5Var2 = this.h;
        this.d0 = mo5Var2.b;
        this.e0 = mo5Var2.c;
        E0();
        this.f.r.setOnEditorActionListener(new t6(this, (byte) 14));
        this.f.r.setOnKeyListener(new no5(this, (byte) 0));
        this.f.r.addTextChangedListener(new d7(this, (byte) 27));
        ArrayList arrayList = this.m0;
        if (arrayList != null) {
            B0(arrayList, this.n0, this.o0);
        }
        it4 it4Var = new it4(context, null);
        it4Var.setViewType(6);
        it4Var.x = false;
        hmb hmbVar = new hmb(context, it4Var, 1, null);
        this.s = hmbVar;
        hmbVar.addView(it4Var);
        this.s.e(true, false);
        this.s.d.setText(qo6.M0(2131747736, null));
        this.r = new xh6(1, false);
        oo9 oo9Var = new oo9(context, null);
        this.n = oo9Var;
        oo9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        oo9 oo9Var2 = this.n;
        to5 to5Var = new to5(this, context);
        this.w = to5Var;
        oo9Var2.setAdapter(to5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        oo9 oo9Var3 = this.n;
        if (qo6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        oo9Var3.setVerticalScrollbarPosition(i2);
        oo9 oo9Var4 = this.n;
        float f = -this.a;
        meVar.addView(oo9Var4, tzg.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        meVar.addView(this.s);
        this.n.setOnItemClickListener(new k0(this, context, (byte) 13));
        this.n.setOnScrollListener(new ts2(this, (byte) 20));
        oo9 oo9Var5 = this.n;
        oo9Var5.a2 = true;
        oo9Var5.b2 = false;
        qy4 qy4Var = new qy4(this.resourceProvider, context, false);
        this.H = qy4Var;
        if (!z2 && !z3 && !z) {
            yf0 yf0Var = new yf0(false);
            yf0Var.l = (short) 180;
            yf0Var.invalidateSelf();
            this.H.c.setImageDrawable(yf0Var);
        } else {
            qy4Var.c.setImageResource(2131231204);
        }
        if (!z4) {
            meVar.addView(this.H, qy4.b());
        }
        this.H.setOnClickListener(new jo5(this, (byte) 2));
        this.H.e(this.I, false);
        this.H.setContentDescription(qo6.M0(2131747819, null));
        if (z4) {
            this.J = new za1(this, context);
            View view = new View(context);
            qsd.h(ord.X6, this.resourceProvider, view);
            this.J.addView(view, tzg.d(-1, 1.0f / an.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(an.M(14.0f), an.M(14.0f), an.M(14.0f), an.M(14.0f));
            this.J.addView(linearLayout, tzg.e(-1, -2, 87));
            z71 z71Var = new z71(this.resourceProvider, context, true);
            z71Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new hr2(2131232653, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) qo6.M0(2131749123, null));
            z71Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(z71Var, tzg.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            z71Var.setOnClickListener(new jo5(this, (byte) 3));
            z71 z71Var2 = new z71(this.resourceProvider, context, true);
            z71Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new hr2(2131232655, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) qo6.M0(2131749124, null));
            z71Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(z71Var2, tzg.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            z71Var2.setOnClickListener(new jo5(this, (byte) 4));
            meVar.addView(this.J, tzg.e(-1, -2, 87));
            q0();
        }
        F0();
        dd ddVar = new dd(this, context);
        this.d = ddVar;
        meVar.addView(ddVar, tzg.e(-1, 0, 48));
        meVar.addView(this.actionBar);
        meVar.addView(this.f, tzg.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        meVar.addView(this.h);
        oo9 oo9Var6 = this.n;
        Objects.requireNonNull(oo9Var6);
        this.v0 = new vne(oo9Var6, meVar, new lo5(oo9Var6, (byte) 0));
        this.n.J0(new ko5(this, (byte) 3));
        ya1 ya1Var = new ya1(context, this.parentLayout);
        this.e = ya1Var;
        ((bp0) ya1Var.c).a(false, false);
        meVar.addView(this.e, tzg.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        View view2 = this.fragmentView;
        io5 io5Var = new io5(this, (byte) 3);
        WeakHashMap weakHashMap = sne.a;
        kne.i(view2, io5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.N) {
            to5 to5Var = this.w;
            if (to5Var != null) {
                to5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = kq7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof dp5) {
                            ((dp5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == e38.T) {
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
        arrayList.add(new ssd(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        arrayList.add(new ssd(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f7));
        arrayList.add(new ssd(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.g7));
        arrayList.add(new ssd(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.h7));
        arrayList.add(new ssd(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        arrayList.add(new ssd(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b6));
        arrayList.add(new ssd(this.n, 4, new Class[]{dp5.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.Ji));
        arrayList.add(new ssd(this.n, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.c7));
        arrayList.add(new ssd(this.n, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.d7));
        arrayList.add(new ssd(this.n, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.e7));
        arrayList.add(new ssd(this.h.getSpansContainer(), 0, new Class[]{cp5.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Li));
        arrayList.add(new ssd(this.h.getSpansContainer(), 0, new Class[]{cp5.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Mi));
        arrayList.add(new ssd(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A6));
        arrayList.add(new ssd(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.s6));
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
        kx3 kx3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (kx3Var = this.t0) != null) {
            int M = an.M(48.0f);
            float measuredHeight = this.actionBar.getMeasuredHeight() + an.M(48.0f) + this.g0;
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
            kx3Var.g(i, this.w0);
            kx3Var.e(this.v0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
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
        cp5 cp5Var = (cp5) view;
        if (cp5Var.H) {
            this.f0 = null;
            this.h.c(cp5Var);
            F0();
            u0();
            return;
        }
        cp5 cp5Var2 = this.f0;
        if (cp5Var2 != null) {
            cp5Var2.a();
        }
        this.f0 = cp5Var;
        cp5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, e38.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, e38.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, e38.T);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            iz4 iz4Var = this.f;
            if (iz4Var != null) {
                iz4Var.updateColors();
            }
            qy4 qy4Var = this.H;
            if (qy4Var != null) {
                qy4Var.updateColors();
            }
            G0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final boolean p0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vo5.p0(boolean):boolean");
    }

    @Override
    public final void q(w9f w9fVar) {
        this.r0 = w9fVar.a.f(8).d;
        r0();
    }

    public final void q0() {
        int i;
        za1 za1Var = this.J;
        if (za1Var == null) {
            return;
        }
        float f = this.c.e;
        za1Var.setTranslationY((1.0f - f) * an.M(12.0f));
        this.J.setAlpha(f);
        za1 za1Var2 = this.J;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        za1Var2.setVisibility(i);
    }

    public final void r0() {
        qy4 qy4Var = this.H;
        if (qy4Var != null) {
            qy4Var.setTranslationY(-Math.max(this.q0, this.r0));
        }
    }

    public final void s0() {
        if (this.n.f1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.q0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + an.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int z = qz6.z(b, this.n.getMeasuredHeight(), (int) ((an.M(76.0f) + i) * this.c.e));
        Rect rect = this.s0;
        rect.set(0, measuredHeight, measuredWidth, z);
        this.n.setClipBounds(rect);
    }

    public final void t0() {
        int i;
        byte b;
        if (this.U) {
            i = an.M(76.0f);
        } else {
            i = 0;
        }
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + an.M(b + 48) + ((int) this.b.f), 0, an.M(this.a) + this.q0 + i);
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
            if (childAt instanceof dp5) {
                dp5 dp5Var = (dp5) childAt;
                Object object = dp5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    if (object instanceof String) {
                        String str = (String) object;
                        if ("premium".equalsIgnoreCase(str)) {
                            if (this.b0 != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            dp5Var.c(z2, true);
                            dp5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.c0 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            dp5Var.c(z, true);
                            dp5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    fv6 fv6Var = this.N;
                    if (fv6Var != null && fv6Var.h(j) >= 0) {
                        dp5Var.c(true, false);
                        dp5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.d0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        dp5Var.c(z3, true);
                        dp5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof mh5) {
                this.n.getClass();
                if (RecyclerView.U(childAt) == this.w.w) {
                    mh5 mh5Var = (mh5) childAt;
                    if (this.b0 == null && this.d0.i()) {
                        M0 = "";
                    } else {
                        M0 = qo6.M0(2131751380, null);
                    }
                    mh5Var.a(M0, new jo5(this, (byte) 0));
                }
            }
        }
    }

    public final void v0(Canvas canvas, RectF rectF, Paint paint) {
        fb5 fb5Var;
        canvas.drawRect(rectF, paint);
        if (pxa.f() && (fb5Var = this.u0) != null) {
            fb5Var.h(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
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
        q51 K;
        boolean z;
        to5 to5Var = this.w;
        if (i == to5Var.x) {
            int i2 = this.currentAccount;
            krd krdVar = this.resourceProvider;
            ko5 ko5Var = new ko5(this, (byte) 0);
            df dfVar = new df(3, null, context);
            dfVar.r(500L);
            ?? tLMethod = new TLMethod();
            tLMethod.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new vw0(i2, dfVar, context, krdVar, ko5Var, (byte) 1));
            return;
        }
        long j2 = this.L;
        if (i == 0 && to5Var.J != 0 && !to5Var.n) {
            TLRPC.ChatFull chatFull = this.M;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            nn8 nn8Var = new nn8(context, this, chatFull, this.K, z);
            this.h0 = nn8Var;
            showDialog(nn8Var);
        } else if (view instanceof dp5) {
            dp5 dp5Var = (dp5) view;
            if (dp5Var.r) {
                cp5 cp5Var = this.b0;
                if (cp5Var == null) {
                    cp5 cp5Var2 = new cp5(this.f.r.getContext(), "premium");
                    this.b0 = cp5Var2;
                    this.h.a(cp5Var2);
                    this.b0.setOnClickListener(this);
                } else {
                    this.h.c(cp5Var);
                    this.b0 = null;
                }
                u0();
            } else if (dp5Var.s) {
                cp5 cp5Var3 = this.c0;
                if (cp5Var3 == null) {
                    cp5 cp5Var4 = new cp5(this.f.r.getContext(), "miniapps");
                    this.c0 = cp5Var4;
                    this.h.a(cp5Var4);
                    this.c0.setOnClickListener(this);
                } else {
                    this.h.c(cp5Var3);
                    this.c0 = null;
                }
                u0();
            } else {
                Object object = dp5Var.getObject();
                boolean z2 = object instanceof TLRPC.User;
                if (z2) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    return;
                }
                fv6 fv6Var = this.N;
                if (fv6Var == null || fv6Var.h(j) < 0) {
                    if (dp5Var.S) {
                        int i3 = -this.p0;
                        this.p0 = i3;
                        an.F3(i3, dp5Var, null);
                        oz0.APP_ERROR.a();
                        if (j >= 0) {
                            str = zfe.r(kq7.w1(this.currentAccount).b2(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (kq7.w1(this.currentAccount).T3()) {
                            K = x51.b0(this).Q(2131624228, 36, an.X2(qo6.a0(null, null, 2131743209, str)));
                        } else {
                            K = x51.b0(this).K(2131624228, an.X2(qo6.a0(null, null, 2131743209, str)), qo6.M0(2131743208, null), new ko5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    cp5 cp5Var5 = (cp5) this.d0.f(j);
                    if (cp5Var5 != null) {
                        this.h.c(cp5Var5);
                    } else {
                        int i4 = this.O;
                        if (i4 == 0 || this.d0.m() != i4) {
                            if (this.Q == 0 && this.d0.m() == getMessagesController().T2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = qo6.M0(2131689472, null);
                                df dfVar2 = alertDialog$Builder.a;
                                dfVar2.V = M0;
                                dfVar2.X = qo6.M0(2131744821, null);
                                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                showDialog(dfVar2);
                                return;
                            }
                            if (z2) {
                                TLRPC.User user = (TLRPC.User) object;
                                if (this.V && user.bot) {
                                    if (j2 == 0) {
                                        if (user.bot_nochats) {
                                            try {
                                                x51.b0(this).t(qo6.M0(2131753063, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                mk4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = yg2.w(4, O0);
                                        df dfVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            dfVar3.V = qo6.M0(2131754454, null);
                                            dfVar3.X = qo6.M0(2131754453, null);
                                            alertDialog$Builder2.j(qo6.M0(2131754459, null), new j04(this, user, (byte) 9));
                                            alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                                        } else {
                                            dfVar3.X = qo6.M0(2131752509, null);
                                            alertDialog$Builder2.j(qo6.M0(2131747396, null), null);
                                        }
                                        showDialog(dfVar3);
                                        return;
                                    }
                                }
                                getMessagesController().p4(user, !this.X, false);
                            } else if (object instanceof TLRPC.Chat) {
                                getMessagesController().h4((TLRPC.Chat) object, !this.X);
                            }
                            cp5 cp5Var6 = new cp5(this.f.r.getContext(), object);
                            this.h.a(cp5Var6);
                            cp5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    F0();
                    if (!this.X && !this.W) {
                        u0();
                    } else {
                        an.J3(this.f.r);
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
        po5 po5Var = this.y;
        if (po5Var != null) {
            po5Var.h(i, arrayList);
        }
        finishFragment();
    }

    @Override
    public final void V() {
    }

    @Override
    public final void y() {
    }

    public void z0(HashSet hashSet) {
    }

    @Override
    public final void e0(float f, int i) {
    }
}
