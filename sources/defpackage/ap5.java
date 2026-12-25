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
import org.telegram.tlgen.TLMethod_channels_inviteToChannel;
import org.telegram.tlgen.TLMethod_phone_createConferenceCall;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class ap5 extends e implements r28, fg4, View.OnClickListener, eod {
    public uy4 H;
    public boolean I;
    public db1 J;
    public final long K;
    public final long L;
    public TLRPC.ChatFull M;
    public jv6 N;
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
    public final gg4 b;
    public hp5 b0;
    public final ep0 c;
    public hp5 c0;
    public dd d;
    public jv6 d0;
    public cb1 e;
    public ArrayList e0;
    public mz4 f;
    public hp5 f0;
    public int g0;
    public ro5 h;
    public rm8 h0;
    public boolean i0;
    public final HashSet j0;
    public boolean k0;
    public boolean l0;
    public ArrayList m0;
    public un9 n;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public bi6 r;
    public int r0;
    public plb s;
    public final Rect s0;
    public final ox3 t0;
    public final jb5 u0;
    public e3d v0;
    public yo5 w;
    public final ArrayList w0;
    public vo5 x;
    public final RectF x0;
    public uo5 y;
    public final RectF y0;

    public ap5(Bundle bundle) {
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
        k93 k93Var = k93.h;
        this.b = new gg4(3, this, k93Var, 350L);
        this.c = new ep0(4, this, k93Var, 350L, false);
        this.d0 = new jv6();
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
                this.O = getMessagesController().r4.L3.f() - 1;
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
            this.t0 = new ox3(false);
            this.u0 = new jb5(null);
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
                    String G = uo6.G(this.d0.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < this.d0.m(); i3++) {
                        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.d0.j(i3)));
                        if (b2 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(h03.m(0, b2.first_name, b2.last_name));
                            sb.append("**");
                        }
                    }
                    cq7 messagesController = getMessagesController();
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
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.W2(uo6.G(m, "AddManyMembersAlertNamesText", str)));
                        String format = String.format("%d", Integer.valueOf(this.d0.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new vrc(cn.o()), indexOf, format.length() + indexOf, 33);
                        }
                        efVar.X = spannableStringBuilder;
                    } else {
                        if (O0 != null) {
                            str = O0.title;
                        }
                        efVar.X = cn.W2(uo6.a0(null, null, 2131754392, sb, str));
                    }
                    hl2[] hl2VarArr = new hl2[1];
                    if (!fh2.T(O0)) {
                        LinearLayout linearLayout = new LinearLayout(getParentActivity());
                        linearLayout.setOrientation(1);
                        hl2 hl2Var = new hl2(1, this.resourceProvider, getParentActivity());
                        hl2VarArr[0] = hl2Var;
                        hl2Var.setBackground(d7c.L0(false));
                        hl2VarArr[0].setMultiline(true);
                        if (this.d0.m() == 1) {
                            hl2VarArr[0].e(cn.W2(uo6.a0(null, null, 2131754386, lvc.k(getMessagesController().b2(Long.valueOf(this.d0.j(0))), true))), "", true, false, false);
                        } else {
                            hl2VarArr[0].e(uo6.M0(2131754391, null), "", true, false, false);
                        }
                        hl2 hl2Var2 = hl2VarArr[0];
                        if (uo6.a0) {
                            M = cn.M(16.0f);
                        } else {
                            M = cn.M(8.0f);
                        }
                        if (uo6.a0) {
                            M2 = cn.M(8.0f);
                        } else {
                            M2 = cn.M(16.0f);
                        }
                        hl2Var2.setPadding(M, 0, M2, 0);
                        linearLayout.addView(hl2VarArr[0], eff.o(-1, -2));
                        hl2VarArr[0].setOnClickListener(new fg(hl2VarArr, (byte) 3));
                        alertDialog$Builder.n(linearLayout);
                    }
                    alertDialog$Builder.j(uo6.M0(2131754479, null), new v44(this, hl2VarArr, (byte) 9));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                    showDialog(efVar);
                    return true;
                }
            } else if (i2 == 2) {
                ArrayList<TLRPC.InputUser> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < this.d0.m(); i4++) {
                    arrayList.add(getMessagesController().u1(getMessagesController().b2(Long.valueOf(this.d0.j(i4)))));
                }
                cq7 messagesController2 = getMessagesController();
                messagesController2.getClass();
                if (!arrayList.isEmpty()) {
                    TLMethod_channels_inviteToChannel tLMethod_channels_inviteToChannel = new TLMethod_channels_inviteToChannel();
                    tLMethod_channels_inviteToChannel.channel = messagesController2.j1(j);
                    tLMethod_channels_inviteToChannel.users = arrayList;
                    messagesController2.getConnectionsManager().sendRequest(tLMethod_channels_inviteToChannel, new rl7(messagesController2, tLMethod_channels_inviteToChannel, j, (byte) 7));
                }
                getNotificationCenter().k(v28.s, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", j);
                bundle.putBoolean("just_created_chat", true);
                presentFragment(new wx1(bundle), true);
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
                    presentFragment(new fp5(bundle2));
                    return true;
                }
                vo5 vo5Var = this.x;
                if (vo5Var != null) {
                    if (this.b0 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.c0 != null) {
                        z3 = true;
                    }
                    vo5Var.a(arrayList2, z, z3);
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
        ro5 ro5Var = this.h;
        if (ro5Var == null) {
            this.m0 = arrayList;
            this.n0 = z;
            this.o0 = z2;
            return;
        }
        hp5 hp5Var = this.b0;
        if (z) {
            if (hp5Var == null) {
                hp5 hp5Var2 = new hp5(getParentActivity(), "premium");
                this.b0 = hp5Var2;
                this.h.a(hp5Var2);
                this.b0.setOnClickListener(this);
            }
        } else if (hp5Var != null) {
            ro5Var.c(hp5Var);
            this.b0 = null;
        }
        hp5 hp5Var3 = this.c0;
        if (z2) {
            if (hp5Var3 == null) {
                hp5 hp5Var4 = new hp5(getParentActivity(), "miniApps");
                this.c0 = hp5Var4;
                this.h.a(hp5Var4);
                this.c0.setOnClickListener(this);
            }
        } else if (hp5Var3 != null) {
            this.h.c(hp5Var3);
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
                hp5 hp5Var5 = new hp5(getParentActivity(), b2);
                this.h.a(hp5Var5);
                hp5Var5.setOnClickListener(this);
            }
        }
        pz4 pz4Var = this.h.d;
        AnimatorSet animatorSet = pz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            pz4Var.a.setupEndValues();
            pz4Var.a.cancel();
        }
        cn.Z3(this.n);
    }

    public final void C0(int i) {
        if (this.isPaused) {
            return;
        }
        cn.L(this.n, new l53(this, i, (byte) 16));
    }

    public final void D0() {
        if (this.J == null) {
            return;
        }
        this.c.a(!this.d0.i(), true);
    }

    public final void E0() {
        yo5 yo5Var;
        n7 n7Var = this.f.r;
        if (n7Var == null) {
            return;
        }
        if (this.Q == 2) {
            n7Var.setHint(uo6.M0(2131754389, null));
        } else if (!this.V && ((yo5Var = this.w) == null || yo5Var.K != 0)) {
            if (!this.S && !this.T) {
                if (this.U) {
                    n7Var.setHint(uo6.M0(2131747921, null));
                    return;
                } else {
                    n7Var.setHint(uo6.M0(2131745151, null));
                    return;
                }
            }
            n7Var.setHint(uo6.M0(2131745330, null));
        } else {
            n7Var.setHint(uo6.M0(2131745331, null));
        }
    }

    public final void F0() {
        boolean z = this.S;
        int i = this.Q;
        boolean z2 = this.V;
        if (!z && !this.T && !z2) {
            if (i == 2) {
                this.actionBar.setSubtitle(uo6.G(this.d0.m(), "Members", new Object[0]));
            } else {
                boolean i2 = this.d0.i();
                int i3 = this.O;
                if (i2) {
                    this.actionBar.setSubtitle(uo6.a0(null, null, 2131748258, uo6.G(i3 + (this.U ? 1 : 0), "Members", new Object[0])));
                } else {
                    this.actionBar.setSubtitle(String.format(uo6.J0(this.d0.m(), "MembersCountSelected"), Integer.valueOf(this.d0.m()), Integer.valueOf(i3)));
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
            un9 un9Var = this.n;
            if (un9Var != null) {
                un9Var.F1();
                if (this.n.getFastScroll() != null) {
                    this.n.getFastScroll().invalidate();
                }
            }
            ro5 ro5Var = this.h;
            if (ro5Var != null && ro5Var.getSpansContainer() != null) {
                ViewGroup spansContainer = this.h.getSpansContainer();
                for (int i = 0; i < spansContainer.getChildCount(); i++) {
                    View childAt = spansContainer.getChildAt(i);
                    if (childAt instanceof hp5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final View X() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.Ki));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.h6));
        hashSet.add(Integer.valueOf(d7c.Ji));
        hashSet.add(Integer.valueOf(d7c.Ii));
        hashSet.add(Integer.valueOf(d7c.Y6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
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
            this.actionBar.setTitle(uo6.M0(2131752469, null));
        } else if (z4) {
            this.actionBar.setTitle(uo6.M0(2131747922, null));
        } else if (z) {
            int i4 = (this.L > 0L ? 1 : (this.L == 0L ? 0 : -1));
            a aVar = this.actionBar;
            if (i4 != 0) {
                aVar.setTitle(uo6.M0(2131752469, null));
            } else {
                aVar.setTitle(uo6.M0(2131749142, null));
            }
        } else {
            int i5 = this.Y;
            if (z3) {
                a aVar2 = this.actionBar;
                if (i5 == 2) {
                    aVar2.setTitle(uo6.M0(2131750728, null));
                } else if (i5 == 1) {
                    aVar2.setTitle(uo6.M0(2131754222, null));
                } else {
                    aVar2.setTitle(uo6.M0(2131754220, null));
                }
            } else if (z2) {
                a aVar3 = this.actionBar;
                if (i5 == 2) {
                    aVar3.setTitle(uo6.M0(2131750652, null));
                } else if (i5 == 1) {
                    aVar3.setTitle(uo6.M0(2131747926, null));
                } else {
                    aVar3.setTitle(uo6.M0(2131747924, null));
                }
            } else {
                a aVar4 = this.actionBar;
                if (i3 == 0) {
                    i = 2131747907;
                } else {
                    i = 2131747923;
                }
                aVar4.setTitle(uo6.M0(i, null));
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new zk2(this, (byte) 24));
        this.f = new mz4(context, this.resourceProvider);
        me meVar = new me((byte) 26, context, this);
        this.fragmentView = meVar;
        meVar.setFocusableInTouchMode(true);
        meVar.setDescendantFocusability(131072);
        ro5 ro5Var = new ro5(this, context, this.currentAccount);
        this.h = ro5Var;
        ro5Var.setDelegate(new no5(this, (byte) 0));
        this.h.getSpansContainer().setOnClickListener(new oo5(this, (byte) 1));
        ro5 ro5Var2 = this.h;
        this.d0 = ro5Var2.b;
        this.e0 = ro5Var2.c;
        E0();
        this.f.r.setOnEditorActionListener(new t6(this, (byte) 14));
        this.f.r.setOnKeyListener(new so5(this, (byte) 0));
        this.f.r.addTextChangedListener(new d7(this, (byte) 27));
        ArrayList arrayList = this.m0;
        if (arrayList != null) {
            B0(arrayList, this.n0, this.o0);
        }
        nt4 nt4Var = new nt4(context, null);
        nt4Var.setViewType(6);
        nt4Var.x = false;
        plb plbVar = new plb(context, nt4Var, 1, null);
        this.s = plbVar;
        plbVar.addView(nt4Var);
        this.s.e(true, false);
        this.s.d.setText(uo6.M0(2131747736, null));
        this.r = new bi6(1, false);
        un9 un9Var = new un9(context, null);
        this.n = un9Var;
        un9Var.setFastScrollEnabled(0);
        this.n.setEmptyView(this.s);
        un9 un9Var2 = this.n;
        yo5 yo5Var = new yo5(this, context);
        this.w = yo5Var;
        un9Var2.setAdapter(yo5Var);
        this.n.setLayoutManager(this.r);
        this.n.setVerticalScrollBarEnabled(false);
        this.n.setClipToPadding(false);
        un9 un9Var3 = this.n;
        if (uo6.a0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        un9Var3.setVerticalScrollbarPosition(i2);
        un9 un9Var4 = this.n;
        float f = -this.a;
        meVar.addView(un9Var4, eff.d(-1, -1.0f, 119, 0.0f, f, 0.0f, f));
        meVar.addView(this.s);
        this.n.setOnItemClickListener(new k0(this, context, (byte) 13));
        this.n.setOnScrollListener(new zs2(this, (byte) 20));
        un9 un9Var5 = this.n;
        un9Var5.a2 = true;
        un9Var5.b2 = false;
        uy4 uy4Var = new uy4(this.resourceProvider, context, false);
        this.H = uy4Var;
        if (!z2 && !z3 && !z) {
            ag0 ag0Var = new ag0(false);
            ag0Var.l = (short) 180;
            ag0Var.invalidateSelf();
            this.H.c.setImageDrawable(ag0Var);
        } else {
            uy4Var.c.setImageResource(2131231204);
        }
        if (!z4) {
            meVar.addView(this.H, uy4.b());
        }
        this.H.setOnClickListener(new oo5(this, (byte) 2));
        this.H.e(this.I, false);
        this.H.setContentDescription(uo6.M0(2131747819, null));
        if (z4) {
            this.J = new db1(this, context);
            View view = new View(context);
            f8c.h(d7c.X6, this.resourceProvider, view);
            this.J.addView(view, eff.d(-1, 1.0f / cn.p, 55, 0.0f, 0.0f, 0.0f, 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(0);
            linearLayout.setPadding(cn.M(14.0f), cn.M(14.0f), cn.M(14.0f), cn.M(14.0f));
            this.J.addView(linearLayout, eff.e(-1, -2, 87));
            d81 d81Var = new d81(this.resourceProvider, context, true);
            d81Var.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "x  ");
            spannableStringBuilder.setSpan(new nr2(2131232653, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) uo6.M0(2131749123, null));
            d81Var.i(spannableStringBuilder, false, true);
            linearLayout.addView(d81Var, eff.q(-1, 48, 1.0f, 119, 0, 0, 6, 0));
            d81Var.setOnClickListener(new oo5(this, (byte) 3));
            d81 d81Var2 = new d81(this.resourceProvider, context, true);
            d81Var2.f();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "x  ");
            spannableStringBuilder2.setSpan(new nr2(2131232655, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) uo6.M0(2131749124, null));
            d81Var2.i(spannableStringBuilder2, false, true);
            linearLayout.addView(d81Var2, eff.q(-1, 48, 1.0f, 119, 6, 0, 0, 0));
            d81Var2.setOnClickListener(new oo5(this, (byte) 4));
            meVar.addView(this.J, eff.e(-1, -2, 87));
            p0();
        }
        F0();
        dd ddVar = new dd(this, context);
        this.d = ddVar;
        meVar.addView(ddVar, eff.e(-1, 0, 48));
        meVar.addView(this.actionBar);
        meVar.addView(this.f, eff.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        meVar.addView(this.h);
        un9 un9Var6 = this.n;
        Objects.requireNonNull(un9Var6);
        this.v0 = new e3d(un9Var6, meVar, new qo5(un9Var6, (byte) 0));
        this.n.J0(new po5(this, (byte) 3));
        cb1 cb1Var = new cb1(context, this.parentLayout);
        this.e = cb1Var;
        ((ep0) cb1Var.c).a(false, false);
        meVar.addView(this.e, eff.e(-1, 5, 48));
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        View view2 = this.fragmentView;
        no5 no5Var = new no5(this, (byte) 3);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(view2, no5Var);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.N) {
            yo5 yo5Var = this.w;
            if (yo5Var != null) {
                yo5Var.f();
            }
        } else if (i == 2) {
            if (this.n != null) {
                int intValue = ((Integer) objArr[0]).intValue();
                int childCount = this.n.getChildCount();
                int i3 = cq7.A5;
                if ((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) {
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = this.n.getChildAt(i4);
                        if (childAt instanceof ip5) {
                            ((ip5) childAt).f(intValue);
                        }
                    }
                }
            }
        } else if (i == v28.T) {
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
        arrayList.add(new h8c(this.h, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.X5));
        arrayList.add(new h8c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.f7));
        arrayList.add(new h8c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.g7));
        arrayList.add(new h8c(this.n, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.h7));
        arrayList.add(new h8c(this.s, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.s, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        arrayList.add(new h8c(this.n, 4, new Class[]{ip5.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, d7c.Ji));
        arrayList.add(new h8c(this.n, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.c7));
        arrayList.add(new h8c(this.n, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.d7));
        arrayList.add(new h8c(this.n, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, d7c.e7));
        arrayList.add(new h8c(this.h.getSpansContainer(), 0, new Class[]{hp5.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Li));
        arrayList.add(new h8c(this.h.getSpansContainer(), 0, new Class[]{hp5.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Mi));
        arrayList.add(new h8c(this.s.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.A6));
        arrayList.add(new h8c(this.s.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.s6));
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
        ox3 ox3Var;
        int i;
        if (Build.VERSION.SDK_INT >= 31 && (ox3Var = this.t0) != null) {
            int M = cn.M(48.0f);
            float measuredHeight = this.actionBar.getMeasuredHeight() + cn.M(48.0f) + this.g0;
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
            ox3Var.g(i, this.w0);
            ox3Var.e(this.v0, this.fragmentView.getMeasuredWidth(), this.fragmentView.getMeasuredHeight());
        }
    }

    public final boolean o0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap5.o0(boolean):boolean");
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
        hp5 hp5Var = (hp5) view;
        if (hp5Var.H) {
            this.f0 = null;
            this.h.c(hp5Var);
            F0();
            t0();
            return;
        }
        hp5 hp5Var2 = this.f0;
        if (hp5Var2 != null) {
            hp5Var2.a();
        }
        this.f0 = hp5Var;
        hp5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.N);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, v28.T);
        getUserConfig().s();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.N);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v28.T);
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            mz4 mz4Var = this.f;
            if (mz4Var != null) {
                mz4Var.updateColors();
            }
            uy4 uy4Var = this.H;
            if (uy4Var != null) {
                uy4Var.updateColors();
            }
            G0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void p0() {
        int i;
        db1 db1Var = this.J;
        if (db1Var == null) {
            return;
        }
        float f = this.c.e;
        db1Var.setTranslationY((1.0f - f) * cn.M(12.0f));
        this.J.setAlpha(f);
        db1 db1Var2 = this.J;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        db1Var2.setVisibility(i);
    }

    @Override
    public final void q(ipd ipdVar) {
        this.r0 = ipdVar.a.f(8).d;
        q0();
    }

    public final void q0() {
        uy4 uy4Var = this.H;
        if (uy4Var != null) {
            uy4Var.setTranslationY(-Math.max(this.q0, this.r0));
        }
    }

    public final void r0() {
        if (this.n.f1()) {
            this.n.setClipBounds(null);
            return;
        }
        int i = this.q0;
        byte b = this.a;
        int measuredHeight = this.actionBar.getMeasuredHeight() + cn.M(b + 48) + ((int) this.b.f);
        int measuredWidth = this.n.getMeasuredWidth();
        int z = jz6.z(b, this.n.getMeasuredHeight(), (int) ((cn.M(76.0f) + i) * this.c.e));
        Rect rect = this.s0;
        rect.set(0, measuredHeight, measuredWidth, z);
        this.n.setClipBounds(rect);
    }

    public final void s0() {
        int i;
        byte b;
        if (this.U) {
            i = cn.M(76.0f);
        } else {
            i = 0;
        }
        this.n.setPadding(0, this.actionBar.getMeasuredHeight() + cn.M(b + 48) + ((int) this.b.f), 0, cn.M(this.a) + this.q0 + i);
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
            if (childAt instanceof ip5) {
                ip5 ip5Var = (ip5) childAt;
                Object object = ip5Var.getObject();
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
                            ip5Var.c(z2, true);
                            ip5Var.setCheckBoxEnabled(true);
                        } else if ("miniapps".equalsIgnoreCase(str)) {
                            if (this.c0 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ip5Var.c(z, true);
                            ip5Var.setCheckBoxEnabled(true);
                        }
                    }
                    j = 0;
                }
                if (j != 0) {
                    jv6 jv6Var = this.N;
                    if (jv6Var != null && jv6Var.h(j) >= 0) {
                        ip5Var.c(true, false);
                        ip5Var.setCheckBoxEnabled(false);
                    } else {
                        if (this.d0.h(j) >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ip5Var.c(z3, true);
                        ip5Var.setCheckBoxEnabled(true);
                    }
                }
            } else if (childAt instanceof rh5) {
                this.n.getClass();
                if (RecyclerView.U(childAt) == this.w.w) {
                    rh5 rh5Var = (rh5) childAt;
                    if (this.b0 == null && this.d0.i()) {
                        M0 = "";
                    } else {
                        M0 = uo6.M0(2131751380, null);
                    }
                    rh5Var.a(M0, new oo5(this, (byte) 0));
                }
            }
        }
    }

    public final void v0(Canvas canvas, RectF rectF, Paint paint) {
        jb5 jb5Var;
        canvas.drawRect(rectF, paint);
        if (xwa.f() && (jb5Var = this.u0) != null) {
            jb5Var.h(rectF.left, rectF.top, rectF.right, rectF.bottom, canvas);
            int alpha = paint.getAlpha();
            paint.setAlpha(178);
            canvas.drawRect(rectF, paint);
            paint.setAlpha(alpha);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 3) {
            int paddingTop = this.n.getPaddingTop();
            s0();
            mz4 mz4Var = this.f;
            gg4 gg4Var2 = this.b;
            mz4Var.setTranslationY(gg4Var2.f);
            r0();
            this.e.setTranslationY(cn.M(48.0f) + gg4Var2.f);
            this.d.invalidate();
            int paddingTop2 = this.n.getPaddingTop();
            if (paddingTop2 != paddingTop && !((ep0) this.e.c).f) {
                this.n.scrollBy(0, paddingTop - paddingTop2);
            }
        } else if (i == 4) {
            p0();
            r0();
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
        u51 K;
        boolean z;
        yo5 yo5Var = this.w;
        if (i == yo5Var.x) {
            int i2 = this.currentAccount;
            z6c z6cVar = this.resourceProvider;
            po5 po5Var = new po5(this, (byte) 0);
            ef efVar = new ef(3, null, context);
            efVar.r(500L);
            TLMethod_phone_createConferenceCall tLMethod_phone_createConferenceCall = new TLMethod_phone_createConferenceCall();
            tLMethod_phone_createConferenceCall.random_id = Utilities.b.nextInt();
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_createConferenceCall, new zw0(i2, efVar, context, z6cVar, po5Var, (byte) 1));
            return;
        }
        long j2 = this.L;
        if (i == 0 && yo5Var.J != 0 && !yo5Var.n) {
            TLRPC.ChatFull chatFull = this.M;
            if (j2 != 0) {
                z = true;
            } else {
                z = false;
            }
            rm8 rm8Var = new rm8(context, this, chatFull, this.K, z);
            this.h0 = rm8Var;
            showDialog(rm8Var);
        } else if (view instanceof ip5) {
            ip5 ip5Var = (ip5) view;
            if (ip5Var.r) {
                hp5 hp5Var = this.b0;
                if (hp5Var == null) {
                    hp5 hp5Var2 = new hp5(this.f.r.getContext(), "premium");
                    this.b0 = hp5Var2;
                    this.h.a(hp5Var2);
                    this.b0.setOnClickListener(this);
                } else {
                    this.h.c(hp5Var);
                    this.b0 = null;
                }
                t0();
            } else if (ip5Var.s) {
                hp5 hp5Var3 = this.c0;
                if (hp5Var3 == null) {
                    hp5 hp5Var4 = new hp5(this.f.r.getContext(), "miniapps");
                    this.c0 = hp5Var4;
                    this.h.a(hp5Var4);
                    this.c0.setOnClickListener(this);
                } else {
                    this.h.c(hp5Var3);
                    this.c0 = null;
                }
                t0();
            } else {
                Object object = ip5Var.getObject();
                boolean z2 = object instanceof TLRPC.User;
                if (z2) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    return;
                }
                jv6 jv6Var = this.N;
                if (jv6Var == null || jv6Var.h(j) < 0) {
                    if (ip5Var.S) {
                        int i3 = -this.p0;
                        this.p0 = i3;
                        cn.E3(i3, ip5Var, null);
                        sz0.APP_ERROR.a();
                        if (j >= 0) {
                            str = lvc.r(cq7.w1(this.currentAccount).b2(Long.valueOf(j)));
                        } else {
                            str = "";
                        }
                        if (cq7.w1(this.currentAccount).S3()) {
                            K = b61.b0(this).Q(2131624228, 36, cn.W2(uo6.a0(null, null, 2131743209, str)));
                        } else {
                            K = b61.b0(this).K(2131624228, cn.W2(uo6.a0(null, null, 2131743209, str)), uo6.M0(2131743208, null), new po5(this, (byte) 2));
                        }
                        K.j();
                        return;
                    }
                    hp5 hp5Var5 = (hp5) this.d0.f(j);
                    if (hp5Var5 != null) {
                        this.h.c(hp5Var5);
                    } else {
                        int i4 = this.O;
                        if (i4 == 0 || this.d0.m() != i4) {
                            if (this.Q == 0 && this.d0.m() == getMessagesController().T2) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = uo6.M0(2131689472, null);
                                ef efVar2 = alertDialog$Builder.a;
                                efVar2.V = M0;
                                efVar2.X = uo6.M0(2131744821, null);
                                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                showDialog(efVar2);
                                return;
                            }
                            if (z2) {
                                TLRPC.User user = (TLRPC.User) object;
                                if (this.V && user.bot) {
                                    if (j2 == 0) {
                                        if (user.bot_nochats) {
                                            try {
                                                b61.b0(this).t(uo6.M0(2131753063, null), null).j();
                                                return;
                                            } catch (Exception e) {
                                                rk4.g(e, true);
                                                return;
                                            }
                                        }
                                    } else {
                                        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(j2));
                                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                                        boolean w = fh2.w(4, O0);
                                        ef efVar3 = alertDialog$Builder2.a;
                                        if (w) {
                                            efVar3.V = uo6.M0(2131754454, null);
                                            efVar3.X = uo6.M0(2131754453, null);
                                            alertDialog$Builder2.j(uo6.M0(2131754459, null), new v44(this, user, (byte) 8));
                                            alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                        } else {
                                            efVar3.X = uo6.M0(2131752509, null);
                                            alertDialog$Builder2.j(uo6.M0(2131747396, null), null);
                                        }
                                        showDialog(efVar3);
                                        return;
                                    }
                                }
                                getMessagesController().o4(user, !this.X, false);
                            } else if (object instanceof TLRPC.Chat) {
                                getMessagesController().g4((TLRPC.Chat) object, !this.X);
                            }
                            hp5 hp5Var6 = new hp5(this.f.r.getContext(), object);
                            this.h.a(hp5Var6);
                            hp5Var6.setOnClickListener(this);
                        } else {
                            return;
                        }
                    }
                    F0();
                    if (!this.X && !this.W) {
                        t0();
                    } else {
                        cn.I3(this.f.r);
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
        uo5 uo5Var = this.y;
        if (uo5Var != null) {
            uo5Var.f(i, arrayList);
        }
        finishFragment();
    }

    @Override
    public final void V() {
    }

    @Override
    public final void z() {
    }

    public void z0(HashSet hashSet) {
    }

    @Override
    public final void u0(float f, int i) {
    }
}
