package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ka1 extends e implements kp7, el6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public el3 I;
    public FrameLayout J;
    public aa1 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public nba O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public jp0 a;
    public v66 b;
    public scc c;
    public View d;
    public ey6 e;
    public br4 f;
    public xl4 h;
    public y91 n;
    public boolean r;
    public boolean s;
    public moa w;
    public final ArrayList x;
    public boolean y;

    public ka1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void k0(e eVar) {
        eVar.presentFragment(new ea1(ht2.l("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void m0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final wqb wqbVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        final byte b;
        int i3 = brb.h5;
        int v0 = brb.v0(i3, wqbVar);
        final my0 my0Var = new my0(1, wqbVar, context, false);
        my0Var.t0(v0);
        my0Var.K(v0);
        my0Var.u0(i3);
        my0Var.L(i3);
        final String[] strArr = {str};
        LinearLayout j = mk9.j(context, 1);
        j.setPadding(0, 0, 0, hm.L(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, dve.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232790);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, dve.e(-1, -1, 17));
        int L = hm.L(80.0f);
        int i4 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i4, wqbVar));
        wrb M = asb.M(i4);
        frameLayout2.setBackground(K);
        asb.j(frameLayout2, K, M, null, wqbVar);
        frameLayout.addView(frameLayout2, dve.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231248);
        int i5 = brb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView2, i5, wqbVar, mode);
        int i6 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i6, wqbVar), 1, -1);
        wrb M2 = asb.M(i6);
        imageView2.setBackground(f0);
        asb.j(imageView2, f0, null, M2, wqbVar);
        if (z2) {
            frameLayout.addView(imageView2, dve.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = brb.G6;
        n86 a = k3f.a(context, 20.0f, i7, true, wqbVar);
        a.setText(nd6.M0(2131749194, null));
        a.setGravity(17);
        j.addView(a, dve.t(-1, -2, 17, 32, 16, 32, 8));
        n86 a2 = k3f.a(context, 14.0f, i7, false, wqbVar);
        a2.setText(nd6.M0(2131749195, null));
        a2.setGravity(17);
        a2.setMaxWidth(ei5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, dve.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        s1f.b(frameLayout3, 0.01f, 1.2f);
        int i8 = brb.a7;
        hg0 Z = brb.Z(brb.v0(i8, wqbVar), brb.v(brb.v0(i8, wqbVar), brb.v0(i6, wqbVar)), 12, 12);
        wrb M3 = asb.M(i8);
        wrb p = asb.p(i8, i6);
        frameLayout3.setBackground(Z);
        asb.j(frameLayout3, Z, M3, p, wqbVar);
        j.addView(frameLayout3, dve.t(-1, -2, 7, 16, 0, 16, 0));
        n86 a3 = k3f.a(context, 13.0f, i7, false, wqbVar);
        a3.setPadding(hm.L(16.0f), hm.L(14.0f), 0, hm.L(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, dve.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231248));
        imageView3.setContentDescription(nd6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        asb.s(imageView3, brb.r5, wqbVar, mode);
        frameLayout3.addView(imageView3, dve.e(40, 48, 21));
        LinearLayout j2 = mk9.j(context, 0);
        j.addView(j2, dve.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        c61 c61Var = new c61(wqbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) nd6.M0(2131749202, null));
        spannableStringBuilder.setSpan(new do2(2131232110, 0), 0, 1, 33);
        c61Var.i(spannableStringBuilder, false, true);
        j2.addView(c61Var, dve.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        c61 c61Var2 = new c61(wqbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) nd6.M0(2131749196, null));
        spannableStringBuilder2.setSpan(new do2(2131232370, 0), 0, 1, 33);
        c61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(c61Var2, dve.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        my0[] my0VarArr = new my0[1];
        if (z) {
            ba1 ba1Var = new ba1(context, wqbVar);
            ba1Var.setGravity(17);
            asb.X(ba1Var, brb.z6, wqbVar);
            ba1Var.setText(" " + nd6.M0(2131749201, null) + " ");
            ba1Var.setTextSize(14.0f);
            j.addView(ba1Var, dve.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            eh7 eh7Var = new eh7(str, i2, my0VarArr, (byte) 9);
            n86 a4 = k3f.a(context, 14.0f, i7, false, wqbVar);
            a4.setText(hm.D2(hm.N2(nd6.M0(2131749200, null), -1, 0, eh7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(ei5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, dve.t(-1, -2, 17, 32, 8, 32, 12));
            s1f.b(a4, 0.05f, 1.2f);
            b = 1;
            a4.setOnClickListener(new l81(eh7Var, (byte) 1));
        } else {
            i2 = i;
            b = 1;
        }
        my0Var.O = j;
        my0Var.show();
        my0VarArr[0] = my0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = r4;
                wqb wqbVar2 = wqbVar;
                my0 my0Var2 = my0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        hm.g(strArr2[0]);
                        new d41(my0Var2.F, wqbVar2).i(nd6.M0(2131748643, null)).j();
                        return;
                    default:
                        hm.g(strArr2[0]);
                        new d41(my0Var2.F, wqbVar2).i(nd6.M0(2131748643, null)).j();
                        return;
                }
            }
        });
        c61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                wqb wqbVar2 = wqbVar;
                my0 my0Var2 = my0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        hm.g(strArr2[0]);
                        new d41(my0Var2.F, wqbVar2).i(nd6.M0(2131748643, null)).j();
                        return;
                    default:
                        hm.g(strArr2[0]);
                        new d41(my0Var2.F, wqbVar2).i(nd6.M0(2131748643, null)).j();
                        return;
                }
            }
        });
        final ru ruVar = new ru(inputGroupCall, i2, strArr, frameLayout3, a3, my0Var, wqbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                my0 my0Var2 = my0.this;
                dy0 dy0Var = my0Var2.c;
                wqb wqbVar2 = wqbVar;
                bw5 G = bw5.G(dy0Var, wqbVar2, frameLayout3);
                String M0 = nd6.M0(2131751700, null);
                String[] strArr2 = strArr;
                G.b(2131232109, M0, new tv0(strArr2, my0Var2, wqbVar2, (byte) 14), false);
                G.b(2131232326, nd6.M0(2131750401, null), new z31(context, strArr2, (byte) 6), false);
                G.l(2131232114, ruVar, nd6.M0(2131745718, null), z2, true);
                G.a0();
            }
        });
        c61Var2.setOnClickListener(new ni(context, str, strArr, wqbVar, my0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new ch(my0Var, wqbVar, imageView2, ruVar, (byte) 7));
        }
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void a0(ArrayList arrayList, ga1 ga1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean f0 = f0(arrayList);
        ArrayList arrayList2 = this.H;
        if (f0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            vh2 vh2Var = ga1Var.e;
            if (vh2Var != null) {
                vh2Var.a(false, true);
            }
            o0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        vh2 vh2Var2 = ga1Var.e;
        if (vh2Var2 != null) {
            vh2Var2.a(true, true);
        }
        o0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.r7));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.p6));
        hashSet.add(Integer.valueOf(brb.z9));
        hashSet.add(Integer.valueOf(brb.A9));
        hashSet.add(Integer.valueOf(brb.Zl));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.c7));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    public final void b0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    public final void c0() {
        scc sccVar = this.c;
        gs5 gs5Var = this.mSystemInsets;
        fh0.g(sccVar, gs5Var.b, gs5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(hm.L(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(hm.L(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (fh0.f(this.mSystemInsets.b) - hm.L(14.0f)) - hm.L(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        }
        this.simpleActionBar.setTitle(nd6.M0(2131752545, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 16));
        moa a = this.simpleActionBar.v().a(10, 2131231248);
        this.w = a;
        a.setContentDescription(nd6.M0(2131754834, null));
        this.w.e(4, 2131232059, nd6.M0(2131749044, null));
        this.w.Q(4, getMessagesController().w());
        a8 e = this.w.e(3, 2131232114, nd6.M0(2131751522, null));
        int i2 = brb.p7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        scc sccVar = new scc(this, new c(this, (byte) 21), new x91(this), new x91(this));
        this.c = sccVar;
        sccVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.t1();
        this.c.setSectionsDrawBackground(true);
        this.c.g3.r = false;
        y91 y91Var = new y91((byte) 0, context, this);
        this.n = y91Var;
        this.fragmentView = y91Var;
        xl4 xl4Var = new xl4(context, null);
        this.h = xl4Var;
        xl4Var.setViewType(8);
        asb.h(brb.a7, null, this.h);
        this.h.x = false;
        this.a = new jp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        scc sccVar2 = this.c;
        v66 v66Var = new v66(1, false);
        this.b = v66Var;
        sccVar2.setLayoutManager(v66Var);
        scc sccVar3 = this.c;
        if (nd6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        sccVar3.setVerticalScrollbarPosition(i);
        ey6 ey6Var = new ey6(this.c, this.b);
        this.e = ey6Var;
        o05 o05Var = this.glassEngine;
        Objects.requireNonNull(o05Var);
        ey6Var.n = new zg0(o05Var, (byte) 28);
        this.n.addView(this.c, dve.e(-1, -1, 3));
        this.n.addView(this.a, dve.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().a(this.d));
        this.n.addView(this.d, dve.e(-1, 0, 48));
        this.c.setOnScrollListener(new z91(this));
        boolean z = this.y;
        jp0 jp0Var = this.a;
        if (z) {
            jp0Var.c();
        } else {
            jp0Var.d();
        }
        br4 br4Var = new br4(this.resourceProvider, context, false);
        this.f = br4Var;
        br4Var.c.setImageResource(2131231093);
        this.f.setContentDescription(nd6.M0(2131752583, null));
        this.f.setOnClickListener(new n91(this, (byte) 1));
        this.n.addView(this.f, br4.b());
        el3 el3Var = new el3(context);
        this.I = el3Var;
        el3Var.setPadding(hm.L(11.0f), hm.L(7.0f) + hm.L(14.0f), hm.L(11.0f), hm.L(7.0f) + hm.L(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new o91(this, (byte) 1));
        el3 el3Var2 = this.I;
        jm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(swd.n(this.resourceProvider));
        c.s(hm.L(24.0f));
        c.r(hm.L(7.0f));
        el3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        aa1 aa1Var = new aa1(this, context, this, this.n, this.resourceProvider);
        this.K = aa1Var;
        this.J.addView(aa1Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, dve.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new s20(this, (byte) 3));
        if (this.s) {
            View view2 = this.fragmentView;
            x91 x91Var = new x91(this);
            WeakHashMap weakHashMap = lkc.a;
            dkc.i(view2, x91Var);
        }
        return this.fragmentView;
    }

    public final void d0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        jp0 jp0Var = this.a;
        if (jp0Var != null && !this.E) {
            jp0Var.c();
        }
        scc sccVar = this.c;
        if (sccVar != null) {
            sccVar.g3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new zf(this, (byte) 10), 2), this.classGuid);
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e0(boolean z) {
        vh2 vh2Var;
        this.simpleActionBar.y();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            scc sccVar = this.c;
            if (i < childCount) {
                View childAt = sccVar.getChildAt(i);
                if ((childAt instanceof ga1) && (vh2Var = ((ga1) childAt).e) != null) {
                    vh2Var.a(false, z);
                }
                i++;
            } else {
                sccVar.g3.O(true);
                return;
            }
        }
    }

    public final boolean f0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.H.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    public final void g0(org.telegram.tgnet.TLObject r18, org.telegram.tgnet.TLRPC.TL_error r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka1.g0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.c, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, brb.h6));
        br4 br4Var = this.f;
        if (br4Var != null) {
            arrayList.add(new csb(br4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.O9));
            arrayList.add(new csb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.P9));
            arrayList.add(new csb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Q9));
        }
        return arrayList;
    }

    public final void h0(ie ieVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        ieVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new p23(getParentActivity(), hashSet));
            } else {
                aoc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new p23(getParentActivity(), hashSet));
            } else {
                d41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void i0(ie ieVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        ieVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new p23(getParentActivity(), hashSet));
            } else {
                aoc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new p23(getParentActivity(), hashSet));
            } else {
                d41.b0(this).g0(tL_error, false);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k15 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0(ebc ebcVar, View view) {
        int i = ebcVar.d;
        if (i == 2) {
            l0(true);
            v31 J = d41.b0(this).J(2131623990, hm.S2(nd6.M0(2131749180, null)), nd6.M0(2131743508, null), 5000, true, new o91(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            k0(this);
        } else {
            Object obj = ebcVar.H;
            boolean z = obj instanceof ha1;
            int i2 = op7.s;
            if (z) {
                ha1 ha1Var = (ha1) obj;
                ArrayList arrayList = ha1Var.c;
                if (this.simpleActionBar.z()) {
                    a0(arrayList, (ga1) view);
                } else if (ha1Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = ha1Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = ha1Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    ie ieVar = new ie(3, null, getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = getMessagesController().m4.E3.f();
                    ieVar.setOnCancelListener(new q91(this, getConnectionsManager().sendRequest(getgroupcall, new p91(this, ieVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), (byte) 0));
                    ieVar.q(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", s67.B0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new zv1(bundle), this.r);
                }
            } else if (view instanceof ja1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((ja1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new zv1(bundle2), this.r);
            }
        }
    }

    public final void l0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        aec userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.g3.O(true);
        moa moaVar = this.w;
        if (moaVar != null) {
            moaVar.Q(4, getMessagesController().w());
        }
        op7.f(this.currentAccount).k(op7.R5, new Object[0]);
    }

    public final void n0(boolean z) {
        int i;
        int L;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ie ieVar = alertDialog$Builder.a;
        if (z) {
            ieVar.S = nd6.M0(2131751522, null);
            ieVar.U = nd6.M0(2131751521, null);
        } else {
            ieVar.S = nd6.M0(2131751492, null);
            ieVar.U = nd6.M0(2131751432, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ai2 ai2Var = new ai2(getParentActivity(), 1);
        ai2Var.setBackground(brb.L0(false));
        ai2Var.e(nd6.M0(2131751491, null), "", false, false, false);
        if (nd6.a0) {
            i = hm.L(8.0f);
        } else {
            i = 0;
        }
        if (nd6.a0) {
            L = 0;
        } else {
            L = hm.L(8.0f);
        }
        ai2Var.setPadding(i, 0, L, 0);
        frameLayout.addView(ai2Var, dve.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ai2Var.setOnClickListener(new df(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(nd6.M0(2131751531, null), new bi(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, null);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0() {
        boolean z;
        boolean z2 = this.simpleActionBar.z();
        ArrayList arrayList = this.H;
        if (z2) {
            z = true;
            if (arrayList.isEmpty()) {
                e0(true);
                return;
            }
        } else {
            eoa eoaVar = this.simpleActionBar;
            if (eoaVar.e == null) {
                eoaVar.s().c(2, 2131232114, hm.L(54.0f), nd6.M0(2131751531, null));
            }
            this.simpleActionBar.M();
            z = false;
        }
        this.simpleActionBar.I(arrayList.size(), z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.z()) {
            if (z) {
                e0(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        int i;
        super.onFragmentCreate();
        int i2 = 0;
        d0(0, 50);
        ye7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        nba nbaVar = this.O;
        if (nbaVar != null) {
            nbaVar.a();
            this.O = null;
        }
        op7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        nba nbaVar2 = new nba(notificationCenter, this);
        nbaVar2.b(1);
        nbaVar2.b(op7.v);
        nbaVar2.b(op7.z2);
        nbaVar2.b(op7.T);
        nbaVar2.b(op7.v2);
        this.O = nbaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = hm.L(72.0f);
        } else {
            i = 0;
        }
        this.P = i;
        if (this.s) {
            i2 = hm.L(64.0f);
        }
        this.Q = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        nba nbaVar = this.O;
        if (nbaVar != null) {
            nbaVar.a();
            this.O = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        c0();
        b0();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        boolean z3;
        if (i != 101 && i != 102 && i != 103) {
            return;
        }
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                if (iArr[i2] != 0) {
                    z = false;
                    break;
                }
                i2++;
            } else {
                z = true;
                break;
            }
        }
        TLRPC.UserFull userFull = null;
        if (iArr.length > 0 && z) {
            if (i == 103) {
                aoc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            if (this.L != null) {
                userFull = getMessagesController().Z1(this.L.id);
            }
            TLRPC.User user = this.L;
            if (i == 102) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i != 102 && (userFull == null || !userFull.video_calls_available)) {
                z3 = false;
            } else {
                z3 = true;
            }
            aoc.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        aoc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        scc sccVar = this.c;
        if (sccVar != null) {
            sccVar.g3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            scc sccVar = this.c;
            if (sccVar != null) {
                int childCount = sccVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof ga1) {
                        ((ga1) childAt).d.C(0);
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void u() {
        if (this.b.K0() < 15) {
            this.c.A0(0);
            return;
        }
        ey6 ey6Var = this.e;
        ey6Var.b = 1;
        ey6Var.m(0, 0, false, false);
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final k15 z() {
        return getBaseSimpleGlass().d();
    }

    public ka1() {
        this(null);
    }

    @Override
    public final void F() {
    }
}
