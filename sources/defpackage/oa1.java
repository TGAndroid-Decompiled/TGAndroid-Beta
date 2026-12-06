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
public final class oa1 extends e implements ut7, vn6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public am3 I;
    public FrameLayout J;
    public ea1 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public zfa O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public mp0 a;
    public l96 b;
    public mhc c;
    public View d;
    public v07 e;
    public ct4 f;
    public wn4 h;
    public ca1 n;
    public boolean r;
    public boolean s;
    public hta w;
    public final ArrayList x;
    public boolean y;

    public oa1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void k0(e eVar) {
        eVar.presentFragment(new ia1(gu2.k("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void m0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final nvb nvbVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        final byte b;
        int i3 = svb.h5;
        int w0 = svb.w0(i3, nvbVar);
        final qy0 qy0Var = new qy0(1, nvbVar, context, false);
        qy0Var.o0(w0);
        qy0Var.G(w0);
        qy0Var.p0(i3);
        qy0Var.H(i3);
        final String[] strArr = {str};
        LinearLayout j = to9.j(context, 1);
        j.setPadding(0, 0, 0, ul.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, n0f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232797);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, n0f.e(-1, -1, 17));
        int M = ul.M(80.0f);
        int i4 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i4, nvbVar));
        mwb M2 = qwb.M(i4);
        frameLayout2.setBackground(K);
        qwb.j(frameLayout2, K, M2, null, nvbVar);
        frameLayout.addView(frameLayout2, n0f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231250);
        int i5 = svb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView2, i5, nvbVar, mode);
        int i6 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i6, nvbVar), 1, -1);
        mwb M3 = qwb.M(i6);
        imageView2.setBackground(f0);
        qwb.j(imageView2, f0, null, M3, nvbVar);
        if (z2) {
            frameLayout.addView(imageView2, n0f.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = svb.G6;
        db6 a = s8f.a(context, 20.0f, i7, true, nvbVar);
        a.setText(fg6.M0(2131749219, null));
        a.setGravity(17);
        j.addView(a, n0f.t(-1, -2, 17, 32, 16, 32, 8));
        db6 a2 = s8f.a(context, 14.0f, i7, false, nvbVar);
        a2.setText(fg6.M0(2131749220, null));
        a2.setGravity(17);
        a2.setMaxWidth(uk5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, n0f.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        b7f.b(frameLayout3, 0.01f, 1.2f);
        int i8 = svb.a7;
        kg0 Z = svb.Z(svb.w0(i8, nvbVar), svb.v(svb.w0(i8, nvbVar), svb.w0(i6, nvbVar)), 12, 12);
        mwb M4 = qwb.M(i8);
        mwb p = qwb.p(i8, i6);
        frameLayout3.setBackground(Z);
        qwb.j(frameLayout3, Z, M4, p, nvbVar);
        j.addView(frameLayout3, n0f.t(-1, -2, 7, 16, 0, 16, 0));
        db6 a3 = s8f.a(context, 13.0f, i7, false, nvbVar);
        a3.setPadding(ul.M(16.0f), ul.M(14.0f), 0, ul.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, n0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231250));
        imageView3.setContentDescription(fg6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        qwb.s(imageView3, svb.r5, nvbVar, mode);
        frameLayout3.addView(imageView3, n0f.e(40, 48, 21));
        LinearLayout j2 = to9.j(context, 0);
        j.addView(j2, n0f.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        g61 g61Var = new g61(nvbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) fg6.M0(2131749227, null));
        spannableStringBuilder.setSpan(new ro2(2131232112, 0), 0, 1, 33);
        g61Var.i(spannableStringBuilder, false, true);
        j2.addView(g61Var, n0f.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        g61 g61Var2 = new g61(nvbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) fg6.M0(2131749221, null));
        spannableStringBuilder2.setSpan(new ro2(2131232372, 0), 0, 1, 33);
        g61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(g61Var2, n0f.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        qy0[] qy0VarArr = new qy0[1];
        if (z) {
            fa1 fa1Var = new fa1(context, nvbVar);
            fa1Var.setGravity(17);
            qwb.X(fa1Var, svb.z6, nvbVar);
            fa1Var.setText(" " + fg6.M0(2131749226, null) + " ");
            fa1Var.setTextSize(14.0f);
            j.addView(fa1Var, n0f.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            wj7 wj7Var = new wj7(str, i2, qy0VarArr, (byte) 9);
            db6 a4 = s8f.a(context, 14.0f, i7, false, nvbVar);
            a4.setText(ul.F2(ul.P2(fg6.M0(2131749225, null), -1, 0, wj7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(uk5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, n0f.t(-1, -2, 17, 32, 8, 32, 12));
            b7f.b(a4, 0.05f, 1.2f);
            b = 0;
            a4.setOnClickListener(new x91(wj7Var, (byte) 0));
        } else {
            i2 = i;
            b = 0;
        }
        qy0Var.N = j;
        qy0Var.show();
        qy0VarArr[b] = qy0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                nvb nvbVar2 = nvbVar;
                qy0 qy0Var2 = qy0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        ul.g(strArr2[0]);
                        new h41(qy0Var2.E, nvbVar2).i(fg6.M0(2131748665, null)).j();
                        return;
                    default:
                        ul.g(strArr2[0]);
                        new h41(qy0Var2.E, nvbVar2).i(fg6.M0(2131748665, null)).j();
                        return;
                }
            }
        });
        g61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                nvb nvbVar2 = nvbVar;
                qy0 qy0Var2 = qy0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        ul.g(strArr2[0]);
                        new h41(qy0Var2.E, nvbVar2).i(fg6.M0(2131748665, null)).j();
                        return;
                    default:
                        ul.g(strArr2[0]);
                        new h41(qy0Var2.E, nvbVar2).i(fg6.M0(2131748665, null)).j();
                        return;
                }
            }
        });
        final ju juVar = new ju(inputGroupCall, i2, strArr, frameLayout3, a3, qy0Var, nvbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                qy0 qy0Var2 = qy0.this;
                hy0 hy0Var = qy0Var2.c;
                nvb nvbVar2 = nvbVar;
                sy5 I = sy5.I(hy0Var, nvbVar2, frameLayout3);
                String M0 = fg6.M0(2131751725, null);
                String[] strArr2 = strArr;
                I.b(2131232111, M0, new xv0(strArr2, qy0Var2, nvbVar2, (byte) 14), false);
                I.b(2131232328, fg6.M0(2131750426, null), new d41(context, strArr2, (byte) 5), false);
                I.m(2131232116, juVar, fg6.M0(2131745695, null), z2, true);
                I.c0();
            }
        });
        g61Var2.setOnClickListener(new bi(context, str, strArr, nvbVar, qy0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new qg(qy0Var, nvbVar, imageView2, juVar, (byte) 7));
        }
    }

    @Override
    public final q35 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void a0(ArrayList arrayList, ka1 ka1Var) {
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
            ii2 ii2Var = ka1Var.e;
            if (ii2Var != null) {
                ii2Var.a(false, true);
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
        ii2 ii2Var2 = ka1Var.e;
        if (ii2Var2 != null) {
            ii2Var2.a(true, true);
        }
        o0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.r7));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.p6));
        hashSet.add(Integer.valueOf(svb.z9));
        hashSet.add(Integer.valueOf(svb.A9));
        hashSet.add(Integer.valueOf(svb.Xl));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.c7));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    public final void b0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    public final void c0() {
        mhc mhcVar = this.c;
        uu5 uu5Var = this.mSystemInsets;
        hh0.i(mhcVar, uu5Var.b, uu5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(ul.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(ul.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (hh0.h(this.mSystemInsets.b) - ul.M(14.0f)) - ul.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new je0(false));
        }
        this.simpleActionBar.setTitle(fg6.M0(2131752570, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 16));
        hta a = this.simpleActionBar.D().a(10, 2131231250);
        this.w = a;
        a.setContentDescription(fg6.M0(2131754834, null));
        this.w.e(4, 2131232061, fg6.M0(2131749069, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, 2131232116, fg6.M0(2131751547, null));
        int i2 = svb.p7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        mhc mhcVar = new mhc(this, new c(this, (byte) 21), new ba1(this), new ba1(this));
        this.c = mhcVar;
        mhcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.y1();
        this.c.setSectionsDrawBackground(true);
        this.c.h3.r = false;
        ca1 ca1Var = new ca1((byte) 0, context, this);
        this.n = ca1Var;
        this.fragmentView = ca1Var;
        wn4 wn4Var = new wn4(context, null);
        this.h = wn4Var;
        wn4Var.setViewType(8);
        qwb.h(svb.a7, null, this.h);
        this.h.x = false;
        this.a = new mp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        mhc mhcVar2 = this.c;
        l96 l96Var = new l96(1, false);
        this.b = l96Var;
        mhcVar2.setLayoutManager(l96Var);
        mhc mhcVar3 = this.c;
        if (fg6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        mhcVar3.setVerticalScrollbarPosition(i);
        v07 v07Var = new v07(this.c, this.b);
        this.e = v07Var;
        t25 t25Var = this.glassEngine;
        Objects.requireNonNull(t25Var);
        v07Var.n = new wh0(t25Var, (byte) 25);
        this.n.addView(this.c, n0f.e(-1, -1, 3));
        this.n.addView(this.a, n0f.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, n0f.e(-1, 0, 48));
        this.c.setOnScrollListener(new da1(this));
        boolean z = this.y;
        mp0 mp0Var = this.a;
        if (z) {
            mp0Var.c();
        } else {
            mp0Var.d();
        }
        ct4 ct4Var = new ct4(this.resourceProvider, context, false);
        this.f = ct4Var;
        ct4Var.c.setImageResource(2131231095);
        this.f.setContentDescription(fg6.M0(2131752608, null));
        this.f.setOnClickListener(new q91(this, (byte) 1));
        this.n.addView(this.f, ct4.b());
        am3 am3Var = new am3(context);
        this.I = am3Var;
        am3Var.setPadding(ul.M(11.0f), ul.M(7.0f) + ul.M(14.0f), ul.M(11.0f), ul.M(7.0f) + ul.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new r91(this, (byte) 1));
        am3 am3Var2 = this.I;
        lm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(c2e.n(this.resourceProvider));
        c.s(ul.M(24.0f));
        c.r(ul.M(7.0f));
        am3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        ea1 ea1Var = new ea1(this, context, this, this.n, this.resourceProvider);
        this.K = ea1Var;
        this.J.addView(ea1Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, n0f.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new yy(this, (byte) 4));
        if (this.s) {
            View view2 = this.fragmentView;
            ba1 ba1Var = new ba1(this);
            WeakHashMap weakHashMap = gpc.a;
            yoc.i(view2, ba1Var);
        }
        return this.fragmentView;
    }

    public final void d0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        mp0 mp0Var = this.a;
        if (mp0Var != null && !this.E) {
            mp0Var.c();
        }
        mhc mhcVar = this.c;
        if (mhcVar != null) {
            mhcVar.h3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new nf(this, (byte) 10), 2), this.classGuid);
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e0(boolean z) {
        ii2 ii2Var;
        this.simpleActionBar.L();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            mhc mhcVar = this.c;
            if (i < childCount) {
                View childAt = mhcVar.getChildAt(i);
                if ((childAt instanceof ka1) && (ii2Var = ((ka1) childAt).e) != null) {
                    ii2Var.a(false, z);
                }
                i++;
            } else {
                mhcVar.h3.O(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa1.g0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.c, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, svb.h6));
        ct4 ct4Var = this.f;
        if (ct4Var != null) {
            arrayList.add(new swb(ct4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.O9));
            arrayList.add(new swb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.P9));
            arrayList.add(new swb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Q9));
        }
        return arrayList;
    }

    public final void h0(wd wdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        wdVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new l33(getParentActivity(), hashSet));
            } else {
                xsc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new l33(getParentActivity(), hashSet));
            } else {
                h41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void i0(wd wdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        wdVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new l33(getParentActivity(), hashSet));
            } else {
                xsc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new l33(getParentActivity(), hashSet));
            } else {
                h41.b0(this).g0(tL_error, false);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final q35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(yfc yfcVar, View view) {
        int i = yfcVar.d;
        if (i == 2) {
            l0(true);
            z31 J = h41.b0(this).J(2131623990, ul.U2(fg6.M0(2131749205, null)), fg6.M0(2131743482, null), 5000, true, new r91(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            k0(this);
        } else {
            Object obj = yfcVar.H;
            boolean z = obj instanceof la1;
            int i2 = yt7.s;
            if (z) {
                la1 la1Var = (la1) obj;
                ArrayList arrayList = la1Var.c;
                if (this.simpleActionBar.M()) {
                    a0(arrayList, (ka1) view);
                } else if (la1Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = la1Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = la1Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    wd wdVar = new wd(3, null, getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = getMessagesController().n4.H3.f();
                    wdVar.setOnCancelListener(new t91(this, getConnectionsManager().sendRequest(getgroupcall, new s91(this, wdVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), (byte) 0));
                    wdVar.t(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", k97.B0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new gw1(bundle), this.r);
                }
            } else if (view instanceof na1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((na1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new gw1(bundle2), this.r);
            }
        }
    }

    public final void l0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        uic userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.h3.O(true);
        hta htaVar = this.w;
        if (htaVar != null) {
            htaVar.Q(4, getMessagesController().w());
        }
        yt7.f(this.currentAccount).k(yt7.T5, new Object[0]);
    }

    public final void n0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        wd wdVar = alertDialog$Builder.a;
        if (z) {
            wdVar.S = fg6.M0(2131751547, null);
            wdVar.U = fg6.M0(2131751546, null);
        } else {
            wdVar.S = fg6.M0(2131751517, null);
            wdVar.U = fg6.M0(2131751457, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ni2 ni2Var = new ni2(getParentActivity(), 1);
        ni2Var.setBackground(svb.M0(false));
        ni2Var.e(fg6.M0(2131751516, null), "", false, false, false);
        if (fg6.a0) {
            i = ul.M(8.0f);
        } else {
            i = 0;
        }
        if (fg6.a0) {
            M = 0;
        } else {
            M = ul.M(8.0f);
        }
        ni2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(ni2Var, n0f.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ni2Var.setOnClickListener(new re(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(fg6.M0(2131751556, null), new ph(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0() {
        boolean z;
        boolean M = this.simpleActionBar.M();
        ArrayList arrayList = this.H;
        if (M) {
            z = true;
            if (arrayList.isEmpty()) {
                e0(true);
                return;
            }
        } else {
            ata ataVar = this.simpleActionBar;
            if (ataVar.e == null) {
                ataVar.A().c(2, 2131232116, ul.M(54.0f), fg6.M0(2131751556, null));
            }
            this.simpleActionBar.g0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.M()) {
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
        qh7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        zfa zfaVar = this.O;
        if (zfaVar != null) {
            zfaVar.a();
            this.O = null;
        }
        yt7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zfa zfaVar2 = new zfa(notificationCenter, this);
        zfaVar2.b(1);
        zfaVar2.b(yt7.v);
        zfaVar2.b(yt7.B2);
        zfaVar2.b(yt7.V);
        zfaVar2.b(yt7.x2);
        this.O = zfaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = ul.M(72.0f);
        } else {
            i = 0;
        }
        this.P = i;
        if (this.s) {
            i2 = ul.M(64.0f);
        }
        this.Q = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        zfa zfaVar = this.O;
        if (zfaVar != null) {
            zfaVar.a();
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
                xsc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            if (this.L != null) {
                userFull = getMessagesController().Y1(this.L.id);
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
            xsc.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        xsc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        mhc mhcVar = this.c;
        if (mhcVar != null) {
            mhcVar.h3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            mhc mhcVar = this.c;
            if (mhcVar != null) {
                int childCount = mhcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof ka1) {
                        ((ka1) childAt).d.A(0);
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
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
    public final void w() {
        if (this.b.K0() < 15) {
            this.c.C0(0);
            return;
        }
        v07 v07Var = this.e;
        v07Var.b = 1;
        v07Var.o(0, 0, false, false);
    }

    public oa1() {
        this(null);
    }

    @Override
    public final void G() {
    }
}
