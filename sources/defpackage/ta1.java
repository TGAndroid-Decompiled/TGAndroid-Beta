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
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ta1 extends e implements tw7, pq6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public rm3 I;
    public FrameLayout J;
    public ja1 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public xcd O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public qp0 a;
    public cc6 b;
    public pmc c;
    public View d;
    public q37 e;
    public wt4 f;
    public po4 h;
    public ha1 n;
    public boolean r;
    public boolean s;
    public kxa w;
    public final ArrayList x;
    public boolean y;

    public ta1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void k0(e eVar) {
        eVar.presentFragment(new na1(xu2.j("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void m0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final k0c k0cVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        final byte b;
        int i3 = p0c.b5;
        int u0 = p0c.u0(i3, k0cVar);
        final ry0 ry0Var = new ry0(1, k0cVar, context, false);
        ry0Var.p0(u0);
        ry0Var.G(u0);
        ry0Var.q0(i3);
        ry0Var.H(i3);
        final String[] strArr = {str};
        LinearLayout i4 = nu9.i(context, 1);
        i4.setPadding(0, 0, 0, bm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i4.addView(frameLayout, n6f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232804);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, n6f.e(-1, -1, 17));
        int M = bm.M(80.0f);
        int i5 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i5, k0cVar));
        n1c M2 = r1c.M(i5);
        frameLayout2.setBackground(I);
        r1c.j(frameLayout2, I, M2, null, k0cVar);
        frameLayout.addView(frameLayout2, n6f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231252);
        int i6 = p0c.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView2, i6, k0cVar, mode);
        int i7 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i7, k0cVar), 1, -1);
        n1c M3 = r1c.M(i7);
        imageView2.setBackground(d0);
        r1c.j(imageView2, d0, null, M3, k0cVar);
        if (z2) {
            frameLayout.addView(imageView2, n6f.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i8 = p0c.A6;
        ud6 a = sef.a(context, 20.0f, i8, true, k0cVar);
        a.setText(wi6.M0(2131749144, null));
        a.setGravity(17);
        i4.addView(a, n6f.t(-1, -2, 17, 32, 16, 32, 8));
        ud6 a2 = sef.a(context, 14.0f, i8, false, k0cVar);
        a2.setText(wi6.M0(2131749145, null));
        a2.setGravity(17);
        a2.setMaxWidth(in5.a(a2.getText(), a2.getPaint()));
        i4.addView(a2, n6f.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        bdf.b(frameLayout3, 0.01f, 1.2f);
        int i9 = p0c.U6;
        tx9 X = p0c.X(p0c.u0(i9, k0cVar), p0c.s(p0c.u0(i9, k0cVar), p0c.u0(i7, k0cVar)), 12, 12);
        n1c M4 = r1c.M(i9);
        n1c p = r1c.p(i9, i7);
        frameLayout3.setBackground(X);
        r1c.j(frameLayout3, X, M4, p, k0cVar);
        i4.addView(frameLayout3, n6f.t(-1, -2, 7, 16, 0, 16, 0));
        ud6 a3 = sef.a(context, 13.0f, i8, false, k0cVar);
        a3.setPadding(bm.M(16.0f), bm.M(14.0f), 0, bm.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, n6f.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231252));
        imageView3.setContentDescription(wi6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        r1c.s(imageView3, p0c.l5, k0cVar, mode);
        frameLayout3.addView(imageView3, n6f.e(40, 48, 21));
        LinearLayout i10 = nu9.i(context, 0);
        i4.addView(i10, n6f.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        l61 l61Var = new l61(k0cVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) wi6.M0(2131749152, null));
        spannableStringBuilder.setSpan(new gp2(2131232118, 0), 0, 1, 33);
        l61Var.i(spannableStringBuilder, false, true);
        i10.addView(l61Var, n6f.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        l61 l61Var2 = new l61(k0cVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) wi6.M0(2131749146, null));
        spannableStringBuilder2.setSpan(new gp2(2131232378, 0), 0, 1, 33);
        l61Var2.i(spannableStringBuilder2, false, true);
        i10.addView(l61Var2, n6f.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        ry0[] ry0VarArr = new ry0[1];
        if (z) {
            ka1 ka1Var = new ka1(context, k0cVar);
            ka1Var.setGravity(17);
            r1c.X(ka1Var, p0c.t6, k0cVar);
            ka1Var.setText(" " + wi6.M0(2131749151, null) + " ");
            ka1Var.setTextSize(14.0f);
            i4.addView(ka1Var, n6f.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            um7 um7Var = new um7(str, i2, ry0VarArr, (byte) 9);
            ud6 a4 = sef.a(context, 14.0f, i8, false, k0cVar);
            a4.setText(bm.H2(bm.R2(wi6.M0(2131749150, null), -1, 0, um7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(in5.a(a4.getText(), a4.getPaint()));
            i4.addView(a4, n6f.t(-1, -2, 17, 32, 8, 32, 12));
            bdf.b(a4, 0.05f, 1.2f);
            b = 1;
            a4.setOnClickListener(new u81(um7Var, (byte) 1));
        } else {
            i2 = i;
            b = 1;
        }
        ry0Var.N = i4;
        ry0Var.show();
        ry0VarArr[0] = ry0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = r4;
                k0c k0cVar2 = k0cVar;
                ry0 ry0Var2 = ry0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        bm.g(strArr2[0]);
                        new j41(ry0Var2.E, k0cVar2).i(wi6.M0(2131748590, null)).j();
                        return;
                    default:
                        bm.g(strArr2[0]);
                        new j41(ry0Var2.E, k0cVar2).i(wi6.M0(2131748590, null)).j();
                        return;
                }
            }
        });
        l61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                k0c k0cVar2 = k0cVar;
                ry0 ry0Var2 = ry0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        bm.g(strArr2[0]);
                        new j41(ry0Var2.E, k0cVar2).i(wi6.M0(2131748590, null)).j();
                        return;
                    default:
                        bm.g(strArr2[0]);
                        new j41(ry0Var2.E, k0cVar2).i(wi6.M0(2131748590, null)).j();
                        return;
                }
            }
        });
        final pu puVar = new pu(inputGroupCall, i2, strArr, frameLayout3, a3, ry0Var, k0cVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ry0 ry0Var2 = ry0.this;
                iy0 iy0Var = ry0Var2.c;
                k0c k0cVar2 = k0cVar;
                g16 I2 = g16.I(iy0Var, k0cVar2, frameLayout3);
                String M0 = wi6.M0(2131751723, null);
                String[] strArr2 = strArr;
                I2.b(2131232117, M0, new tw0(strArr2, ry0Var2, k0cVar2, (byte) 13), false);
                I2.b(2131232334, wi6.M0(2131750386, null), new f41(context, strArr2, (byte) 6), false);
                I2.m(2131232122, puVar, wi6.M0(2131745612, null), z2, true);
                I2.c0();
            }
        });
        l61Var2.setOnClickListener(new hi(context, str, strArr, k0cVar, ry0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new wg(ry0Var, k0cVar, imageView2, puVar, (byte) 7));
        }
    }

    @Override
    public final y55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final boolean W(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void a0(ArrayList arrayList, pa1 pa1Var) {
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
            yi2 yi2Var = pa1Var.e;
            if (yi2Var != null) {
                yi2Var.a(false, true);
            }
            p0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        yi2 yi2Var2 = pa1Var.e;
        if (yi2Var2 != null) {
            yi2Var2.a(true, true);
        }
        p0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.l7));
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.T8));
        hashSet.add(Integer.valueOf(p0c.R8));
        hashSet.add(Integer.valueOf(p0c.j6));
        hashSet.add(Integer.valueOf(p0c.t9));
        hashSet.add(Integer.valueOf(p0c.u9));
        hashSet.add(Integer.valueOf(p0c.Rl));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.W6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    public final void b0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    public final void c0() {
        pmc pmcVar = this.c;
        hx5 hx5Var = this.mSystemInsets;
        oh0.i(pmcVar, hx5Var.b, hx5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(bm.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(bm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (oh0.h(this.mSystemInsets.b) - bm.M(14.0f)) - bm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        }
        this.simpleActionBar.setTitle(wi6.M0(2131752571, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        kxa a = this.simpleActionBar.D().a(10, 2131231252);
        this.w = a;
        a.setContentDescription(wi6.M0(2131754834, null));
        this.w.e(4, 2131232067, wi6.M0(2131748994, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, 2131232122, wi6.M0(2131751545, null));
        int i2 = p0c.j7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        pmc pmcVar = new pmc(this, new c(this, (byte) 21), new ga1(this), new ga1(this));
        this.c = pmcVar;
        pmcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.g3.r = false;
        ha1 ha1Var = new ha1((byte) 0, context, this);
        this.n = ha1Var;
        this.fragmentView = ha1Var;
        po4 po4Var = new po4(context, null);
        this.h = po4Var;
        po4Var.setViewType(8);
        r1c.h(p0c.U6, null, this.h);
        this.h.x = false;
        this.a = new qp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        pmc pmcVar2 = this.c;
        cc6 cc6Var = new cc6(1, false);
        this.b = cc6Var;
        pmcVar2.setLayoutManager(cc6Var);
        pmc pmcVar3 = this.c;
        if (wi6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        pmcVar3.setVerticalScrollbarPosition(i);
        q37 q37Var = new q37(this.c, this.b);
        this.e = q37Var;
        x45 x45Var = this.glassEngine;
        Objects.requireNonNull(x45Var);
        q37Var.h = new mh0(x45Var, (byte) 26);
        this.n.addView(this.c, n6f.e(-1, -1, 3));
        this.n.addView(this.a, n6f.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, n6f.e(-1, 0, 48));
        this.c.setOnScrollListener(new ia1(this));
        boolean z = this.y;
        qp0 qp0Var = this.a;
        if (z) {
            qp0Var.c();
        } else {
            qp0Var.d();
        }
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.f = wt4Var;
        wt4Var.c.setImageResource(2131231095);
        this.f.setContentDescription(wi6.M0(2131752609, null));
        this.f.setOnClickListener(new w91(this, (byte) 1));
        this.n.addView(this.f, wt4.b());
        rm3 rm3Var = new rm3(context);
        this.I = rm3Var;
        rm3Var.setPadding(bm.M(11.0f), bm.M(7.0f) + bm.M(14.0f), bm.M(11.0f), bm.M(7.0f) + bm.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new x91(this, (byte) 1));
        rm3 rm3Var2 = this.I;
        qm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(v7e.o(this.resourceProvider));
        c.s(bm.M(24.0f));
        c.r(bm.M(7.0f));
        rm3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        ja1 ja1Var = new ja1(this, context, this, this.n, this.resourceProvider);
        this.K = ja1Var;
        this.J.addView(ja1Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, n6f.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new dz(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            ga1 ga1Var = new ga1(this);
            WeakHashMap weakHashMap = cvc.a;
            uuc.i(view2, ga1Var);
        }
        return this.fragmentView;
    }

    public final void d0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        qp0 qp0Var = this.a;
        if (qp0Var != null && !this.E) {
            qp0Var.c();
        }
        pmc pmcVar = this.c;
        if (pmcVar != null) {
            pmcVar.g3.O(true);
        }
        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        tLMethod_messages_search.limit = i2;
        tLMethod_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tLMethod_messages_search.q = "";
        tLMethod_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_search, new tf(this, (byte) 10), 2), this.classGuid);
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e0(boolean z) {
        yi2 yi2Var;
        this.simpleActionBar.K();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            pmc pmcVar = this.c;
            if (i < childCount) {
                View childAt = pmcVar.getChildAt(i);
                if ((childAt instanceof pa1) && (yi2Var = ((pa1) childAt).e) != null) {
                    yi2Var.a(false, z);
                }
                i++;
            } else {
                pmcVar.g3.O(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta1.g0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.c, 0, new Class[]{bi6.class}, new String[]{"progressBar"}, (Drawable[]) null, (s1c) null, p0c.b6));
        wt4 wt4Var = this.f;
        if (wt4Var != null) {
            arrayList.add(new t1c(wt4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.I9));
            arrayList.add(new t1c(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.J9));
            arrayList.add(new t1c(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.K9));
        }
        return arrayList;
    }

    public final void h0(de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().m4(groupcall.users, false);
            getMessagesController().f4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new y33(getParentActivity(), hashSet));
            } else {
                syc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new y33(getParentActivity(), hashSet));
            } else {
                j41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void i0(de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().m4(groupcall.users, false);
            getMessagesController().f4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new y33(getParentActivity(), hashSet));
            } else {
                syc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new y33(getParentActivity(), hashSet));
            } else {
                j41.b0(this).g0(tL_error, false);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final y55 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(ykc ykcVar, View view) {
        int i = ykcVar.d;
        if (i == 2) {
            l0(true);
            b41 J = j41.b0(this).J(2131623990, bm.W2(wi6.M0(2131749130, null)), wi6.M0(2131743362, null), 5000, true, new x91(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            k0(this);
        } else {
            Object obj = ykcVar.H;
            boolean z = obj instanceof qa1;
            int i2 = xw7.s;
            if (z) {
                qa1 qa1Var = (qa1) obj;
                ArrayList arrayList = qa1Var.c;
                if (this.simpleActionBar.L()) {
                    a0(arrayList, (pa1) view);
                } else if (qa1Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = qa1Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = qa1Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    de deVar = new de(3, null, getParentActivity());
                    TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
                    tLMethod_phone_getGroupCall.call = tL_inputGroupCallInviteMessage;
                    tLMethod_phone_getGroupCall.limit = getMessagesController().n4.L3.f();
                    deVar.setOnCancelListener(new z91(this, getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new y91(this, deVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), (byte) 0));
                    deVar.r(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", fc7.E0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new zv1(bundle), this.r);
                }
            } else if (view instanceof sa1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((sa1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new zv1(bundle2), this.r);
            }
        }
    }

    public final void l0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        znc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.g3.O(true);
        kxa kxaVar = this.w;
        if (kxaVar != null) {
            kxaVar.Q(4, getMessagesController().w());
        }
        xw7.f(this.currentAccount).k(xw7.W5, new Object[0]);
    }

    public final void n0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = wi6.M0(2131751545, null);
            deVar.U = wi6.M0(2131751544, null);
        } else {
            deVar.S = wi6.M0(2131751515, null);
            deVar.U = wi6.M0(2131751455, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        dj2 dj2Var = new dj2(getParentActivity(), 1);
        dj2Var.setBackground(p0c.L0(false));
        dj2Var.e(wi6.M0(2131751514, null), "", false, false, false);
        if (wi6.a0) {
            i = bm.M(8.0f);
        } else {
            i = 0;
        }
        if (wi6.a0) {
            M = 0;
        } else {
            M = bm.M(8.0f);
        }
        dj2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(dj2Var, n6f.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        dj2Var.setOnClickListener(new xe(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(wi6.M0(2131751554, null), new vh(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, null);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.L()) {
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
        pk7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        xcd xcdVar = this.O;
        if (xcdVar != null) {
            xcdVar.a();
            this.O = null;
        }
        xw7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        xcd xcdVar2 = new xcd(notificationCenter, this);
        xcdVar2.b(1);
        xcdVar2.b(xw7.v);
        xcdVar2.b(xw7.B2);
        xcdVar2.b(xw7.V);
        xcdVar2.b(xw7.x2);
        this.O = xcdVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = bm.M(72.0f);
        } else {
            i = 0;
        }
        this.P = i;
        if (this.s) {
            i2 = bm.M(64.0f);
        }
        this.Q = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        xcd xcdVar = this.O;
        if (xcdVar != null) {
            xcdVar.a();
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
                syc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            if (this.L != null) {
                userFull = getMessagesController().a2(this.L.id);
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
            syc.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        syc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        pmc pmcVar = this.c;
        if (pmcVar != null) {
            pmcVar.g3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            pmc pmcVar = this.c;
            if (pmcVar != null) {
                int childCount = pmcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof pa1) {
                        ((pa1) childAt).d.z(0);
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0() {
        boolean z;
        boolean L = this.simpleActionBar.L();
        ArrayList arrayList = this.H;
        if (L) {
            z = true;
            if (arrayList.isEmpty()) {
                e0(true);
                return;
            }
        } else {
            dxa dxaVar = this.simpleActionBar;
            if (dxaVar.e == null) {
                dxaVar.A().c(2, 2131232122, bm.M(54.0f), wi6.M0(2131751554, null));
            }
            this.simpleActionBar.e0();
            z = false;
        }
        this.simpleActionBar.X(arrayList.size(), z);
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
    public final void v() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        q37 q37Var = this.e;
        q37Var.b = 1;
        q37Var.d(0, 0, false, false);
    }

    public ta1() {
        this(null);
    }

    @Override
    public final void F() {
    }
}
