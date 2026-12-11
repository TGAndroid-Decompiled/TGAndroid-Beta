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
public final class ta1 extends e implements nu7, ap6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public dm3 I;
    public FrameLayout J;
    public ja1 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public k7d O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public sp0 a;
    public pa6 b;
    public whc c;
    public View d;
    public n17 e;
    public gt4 f;
    public ao4 h;
    public ha1 n;
    public boolean r;
    public boolean s;
    public xta w;
    public final ArrayList x;
    public boolean y;

    public ta1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void l0(e eVar) {
        eVar.presentFragment(new na1(ku2.k("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void n0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final ewb ewbVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        final byte b;
        int i3 = jwb.h5;
        int w0 = jwb.w0(i3, ewbVar);
        final vy0 vy0Var = new vy0(1, ewbVar, context, false);
        vy0Var.o0(w0);
        vy0Var.G(w0);
        vy0Var.p0(i3);
        vy0Var.H(i3);
        final String[] strArr = {str};
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(0, 0, 0, am.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, b1f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232800);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, b1f.e(-1, -1, 17));
        int M = am.M(80.0f);
        int i4 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.w0(i4, ewbVar));
        dxb M2 = hxb.M(i4);
        frameLayout2.setBackground(K);
        hxb.j(frameLayout2, K, M2, null, ewbVar);
        frameLayout.addView(frameLayout2, b1f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231250);
        int i5 = jwb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView2, i5, ewbVar, mode);
        int i6 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i6, ewbVar), 1, -1);
        dxb M3 = hxb.M(i6);
        imageView2.setBackground(f0);
        hxb.j(imageView2, f0, null, M3, ewbVar);
        if (z2) {
            frameLayout.addView(imageView2, b1f.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = jwb.G6;
        hc6 a = e9f.a(context, 20.0f, i7, true, ewbVar);
        a.setText(jh6.M0(2131749202, null));
        a.setGravity(17);
        j.addView(a, b1f.t(-1, -2, 17, 32, 16, 32, 8));
        hc6 a2 = e9f.a(context, 14.0f, i7, false, ewbVar);
        a2.setText(jh6.M0(2131749203, null));
        a2.setGravity(17);
        a2.setMaxWidth(xl5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, b1f.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        n7f.b(frameLayout3, 0.01f, 1.2f);
        int i8 = jwb.a7;
        pg0 Z = jwb.Z(jwb.w0(i8, ewbVar), jwb.v(jwb.w0(i8, ewbVar), jwb.w0(i6, ewbVar)), 12, 12);
        dxb M4 = hxb.M(i8);
        dxb p = hxb.p(i8, i6);
        frameLayout3.setBackground(Z);
        hxb.j(frameLayout3, Z, M4, p, ewbVar);
        j.addView(frameLayout3, b1f.t(-1, -2, 7, 16, 0, 16, 0));
        hc6 a3 = e9f.a(context, 13.0f, i7, false, ewbVar);
        a3.setPadding(am.M(16.0f), am.M(14.0f), 0, am.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, b1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231250));
        imageView3.setContentDescription(jh6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        hxb.s(imageView3, jwb.r5, ewbVar, mode);
        frameLayout3.addView(imageView3, b1f.e(40, 48, 21));
        LinearLayout j2 = gp9.j(context, 0);
        j.addView(j2, b1f.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        l61 l61Var = new l61(ewbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) jh6.M0(2131749210, null));
        spannableStringBuilder.setSpan(new wo2(2131232114, 0), 0, 1, 33);
        l61Var.i(spannableStringBuilder, false, true);
        j2.addView(l61Var, b1f.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        l61 l61Var2 = new l61(ewbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) jh6.M0(2131749204, null));
        spannableStringBuilder2.setSpan(new wo2(2131232374, 0), 0, 1, 33);
        l61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(l61Var2, b1f.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        vy0[] vy0VarArr = new vy0[1];
        if (z) {
            ka1 ka1Var = new ka1(context, ewbVar);
            ka1Var.setGravity(17);
            hxb.X(ka1Var, jwb.z6, ewbVar);
            ka1Var.setText(" " + jh6.M0(2131749209, null) + " ");
            ka1Var.setTextSize(14.0f);
            j.addView(ka1Var, b1f.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            pk7 pk7Var = new pk7(str, i2, vy0VarArr, (byte) 9);
            hc6 a4 = e9f.a(context, 14.0f, i7, false, ewbVar);
            a4.setText(am.G2(am.Q2(jh6.M0(2131749208, null), -1, 0, pk7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(xl5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, b1f.t(-1, -2, 17, 32, 8, 32, 12));
            n7f.b(a4, 0.05f, 1.2f);
            b = 1;
            a4.setOnClickListener(new u81(pk7Var, (byte) 1));
        } else {
            i2 = i;
            b = 1;
        }
        vy0Var.N = j;
        vy0Var.show();
        vy0VarArr[0] = vy0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = r4;
                ewb ewbVar2 = ewbVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        am.g(strArr2[0]);
                        new m41(vy0Var2.E, ewbVar2).i(jh6.M0(2131748648, null)).j();
                        return;
                    default:
                        am.g(strArr2[0]);
                        new m41(vy0Var2.E, ewbVar2).i(jh6.M0(2131748648, null)).j();
                        return;
                }
            }
        });
        l61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                ewb ewbVar2 = ewbVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        am.g(strArr2[0]);
                        new m41(vy0Var2.E, ewbVar2).i(jh6.M0(2131748648, null)).j();
                        return;
                    default:
                        am.g(strArr2[0]);
                        new m41(vy0Var2.E, ewbVar2).i(jh6.M0(2131748648, null)).j();
                        return;
                }
            }
        });
        final ou ouVar = new ou(inputGroupCall, i2, strArr, frameLayout3, a3, vy0Var, ewbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                vy0 vy0Var2 = vy0.this;
                my0 my0Var = vy0Var2.c;
                ewb ewbVar2 = ewbVar;
                uz5 I = uz5.I(my0Var, ewbVar2, frameLayout3);
                String M0 = jh6.M0(2131751726, null);
                String[] strArr2 = strArr;
                I.b(2131232113, M0, new xw0(strArr2, vy0Var2, ewbVar2, (byte) 13), false);
                I.b(2131232330, jh6.M0(2131750427, null), new i41(context, strArr2, (byte) 6), false);
                I.m(2131232118, ouVar, jh6.M0(2131745678, null), z2, true);
                I.c0();
            }
        });
        l61Var2.setOnClickListener(new gi(context, str, strArr, ewbVar, vy0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new vg(vy0Var, ewbVar, imageView2, ouVar, (byte) 7));
        }
    }

    @Override
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.r7));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.Z8));
        hashSet.add(Integer.valueOf(jwb.X8));
        hashSet.add(Integer.valueOf(jwb.p6));
        hashSet.add(Integer.valueOf(jwb.z9));
        hashSet.add(Integer.valueOf(jwb.A9));
        hashSet.add(Integer.valueOf(jwb.Xl));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.c7));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    public final void b0(ArrayList arrayList, pa1 pa1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean g0 = g0(arrayList);
        ArrayList arrayList2 = this.H;
        if (g0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            mi2 mi2Var = pa1Var.e;
            if (mi2Var != null) {
                mi2Var.a(false, true);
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
        mi2 mi2Var2 = pa1Var.e;
        if (mi2Var2 != null) {
            mi2Var2.a(true, true);
        }
        p0();
    }

    public final void c0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        }
        this.simpleActionBar.setTitle(jh6.M0(2131752571, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 17));
        xta a = this.simpleActionBar.D().a(10, 2131231250);
        this.w = a;
        a.setContentDescription(jh6.M0(2131754834, null));
        this.w.e(4, 2131232063, jh6.M0(2131749052, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, 2131232118, jh6.M0(2131751548, null));
        int i2 = jwb.p7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        whc whcVar = new whc(this, new c(this, (byte) 21), new ga1(this), new ga1(this));
        this.c = whcVar;
        whcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.y1();
        this.c.setSectionsDrawBackground(true);
        this.c.h3.r = false;
        ha1 ha1Var = new ha1((byte) 0, context, this);
        this.n = ha1Var;
        this.fragmentView = ha1Var;
        ao4 ao4Var = new ao4(context, null);
        this.h = ao4Var;
        ao4Var.setViewType(8);
        hxb.h(jwb.a7, null, this.h);
        this.h.x = false;
        this.a = new sp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        whc whcVar2 = this.c;
        pa6 pa6Var = new pa6(1, false);
        this.b = pa6Var;
        whcVar2.setLayoutManager(pa6Var);
        whc whcVar3 = this.c;
        if (jh6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        whcVar3.setVerticalScrollbarPosition(i);
        n17 n17Var = new n17(this.c, this.b);
        this.e = n17Var;
        y35 y35Var = this.glassEngine;
        Objects.requireNonNull(y35Var);
        n17Var.h = new mh0(y35Var, (byte) 26);
        this.n.addView(this.c, b1f.e(-1, -1, 3));
        this.n.addView(this.a, b1f.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, b1f.e(-1, 0, 48));
        this.c.setOnScrollListener(new ia1(this));
        boolean z = this.y;
        sp0 sp0Var = this.a;
        if (z) {
            sp0Var.c();
        } else {
            sp0Var.d();
        }
        gt4 gt4Var = new gt4(this.resourceProvider, context, false);
        this.f = gt4Var;
        gt4Var.c.setImageResource(2131231095);
        this.f.setContentDescription(jh6.M0(2131752609, null));
        this.f.setOnClickListener(new w91(this, (byte) 1));
        this.n.addView(this.f, gt4.b());
        dm3 dm3Var = new dm3(context);
        this.I = dm3Var;
        dm3Var.setPadding(am.M(11.0f), am.M(7.0f) + am.M(14.0f), am.M(11.0f), am.M(7.0f) + am.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new x91(this, (byte) 1));
        dm3 dm3Var2 = this.I;
        rm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(o2e.n(this.resourceProvider));
        c.s(am.M(24.0f));
        c.r(am.M(7.0f));
        dm3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        ja1 ja1Var = new ja1(this, context, this, this.n, this.resourceProvider);
        this.K = ja1Var;
        this.J.addView(ja1Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, b1f.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new cz(this, (byte) 4));
        if (this.s) {
            View view2 = this.fragmentView;
            ga1 ga1Var = new ga1(this);
            WeakHashMap weakHashMap = qpc.a;
            ipc.i(view2, ga1Var);
        }
        return this.fragmentView;
    }

    public final void d0() {
        whc whcVar = this.c;
        xv5 xv5Var = this.mSystemInsets;
        oh0.i(whcVar, xv5Var.b, xv5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(am.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(am.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (oh0.h(this.mSystemInsets.b) - am.M(14.0f)) - am.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        sp0 sp0Var = this.a;
        if (sp0Var != null && !this.E) {
            sp0Var.c();
        }
        whc whcVar = this.c;
        if (whcVar != null) {
            whcVar.h3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new sf(this, (byte) 10), 2), this.classGuid);
    }

    public final void f0(boolean z) {
        mi2 mi2Var;
        this.simpleActionBar.L();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            whc whcVar = this.c;
            if (i < childCount) {
                View childAt = whcVar.getChildAt(i);
                if ((childAt instanceof pa1) && (mi2Var = ((pa1) childAt).e) != null) {
                    mi2Var.a(false, z);
                }
                i++;
            } else {
                whcVar.h3.O(true);
                return;
            }
        }
    }

    public final boolean g0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.H.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.c, 0, new Class[]{og6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ixb) null, jwb.h6));
        gt4 gt4Var = this.f;
        if (gt4Var != null) {
            arrayList.add(new jxb(gt4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.O9));
            arrayList.add(new jxb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.P9));
            arrayList.add(new jxb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Q9));
        }
        return arrayList;
    }

    public final void h0(org.telegram.tgnet.TLObject r18, org.telegram.tgnet.TLRPC.TL_error r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta1.h0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public final void i0(ce ceVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        ceVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new p33(getParentActivity(), hashSet));
            } else {
                gtc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new p33(getParentActivity(), hashSet));
            } else {
                m41.b0(this).g0(tL_error, false);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(ce ceVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        ceVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new p33(getParentActivity(), hashSet));
            } else {
                gtc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new p33(getParentActivity(), hashSet));
            } else {
                m41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void k0(ggc ggcVar, View view) {
        int i = ggcVar.d;
        if (i == 2) {
            m0(true);
            e41 J = m41.b0(this).J(2131623990, am.V2(jh6.M0(2131749188, null)), jh6.M0(2131743459, null), 5000, true, new x91(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            l0(this);
        } else {
            Object obj = ggcVar.H;
            boolean z = obj instanceof qa1;
            int i2 = ru7.s;
            if (z) {
                qa1 qa1Var = (qa1) obj;
                ArrayList arrayList = qa1Var.c;
                if (this.simpleActionBar.M()) {
                    b0(arrayList, (pa1) view);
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
                    ce ceVar = new ce(3, null, getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = getMessagesController().n4.G3.f();
                    ceVar.setOnCancelListener(new z91(this, getConnectionsManager().sendRequest(getgroupcall, new y91(this, ceVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), (byte) 0));
                    ceVar.r(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", ca7.B0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new hw1(bundle), this.r);
                }
            } else if (view instanceof sa1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((sa1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new hw1(bundle2), this.r);
            }
        }
    }

    public final void m0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        djc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.h3.O(true);
        xta xtaVar = this.w;
        if (xtaVar != null) {
            xtaVar.Q(4, getMessagesController().w());
        }
        ru7.f(this.currentAccount).k(ru7.T5, new Object[0]);
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ce ceVar = alertDialog$Builder.a;
        if (z) {
            ceVar.S = jh6.M0(2131751548, null);
            ceVar.U = jh6.M0(2131751547, null);
        } else {
            ceVar.S = jh6.M0(2131751518, null);
            ceVar.U = jh6.M0(2131751458, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ri2 ri2Var = new ri2(getParentActivity(), 1);
        ri2Var.setBackground(jwb.M0(false));
        ri2Var.e(jh6.M0(2131751517, null), "", false, false, false);
        if (jh6.a0) {
            i = am.M(8.0f);
        } else {
            i = 0;
        }
        if (jh6.a0) {
            M = 0;
        } else {
            M = am.M(8.0f);
        }
        ri2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(ri2Var, b1f.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ri2Var.setOnClickListener(new we(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(jh6.M0(2131751557, null), new uh(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.M()) {
            if (z) {
                f0(true);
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
        e0(0, 50);
        li7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        k7d k7dVar = this.O;
        if (k7dVar != null) {
            k7dVar.a();
            this.O = null;
        }
        ru7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        k7d k7dVar2 = new k7d(notificationCenter, this);
        k7dVar2.b(1);
        k7dVar2.b(ru7.v);
        k7dVar2.b(ru7.B2);
        k7dVar2.b(ru7.V);
        k7dVar2.b(ru7.x2);
        this.O = k7dVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = am.M(72.0f);
        } else {
            i = 0;
        }
        this.P = i;
        if (this.s) {
            i2 = am.M(64.0f);
        }
        this.Q = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        k7d k7dVar = this.O;
        if (k7dVar != null) {
            k7dVar.a();
            this.O = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        d0();
        c0();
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
                gtc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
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
            gtc.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        gtc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        whc whcVar = this.c;
        if (whcVar != null) {
            whcVar.h3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            whc whcVar = this.c;
            if (whcVar != null) {
                int childCount = whcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof pa1) {
                        ((pa1) childAt).d.y(0);
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void p0() {
        boolean z;
        boolean M = this.simpleActionBar.M();
        ArrayList arrayList = this.H;
        if (M) {
            z = true;
            if (arrayList.isEmpty()) {
                f0(true);
                return;
            }
        } else {
            qta qtaVar = this.simpleActionBar;
            if (qtaVar.e == null) {
                qtaVar.A().c(2, 2131232118, am.M(54.0f), jh6.M0(2131751557, null));
            }
            this.simpleActionBar.g0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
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
        n17 n17Var = this.e;
        n17Var.b = 1;
        n17Var.d(0, 0, false, false);
    }

    public ta1() {
        this(null);
    }

    @Override
    public final void G() {
    }
}
