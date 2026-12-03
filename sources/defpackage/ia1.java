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
public final class ia1 extends e implements zr7, dn6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public ul3 I;
    public FrameLayout J;
    public y91 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public gea O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public gp0 a;
    public u86 b;
    public pfc c;
    public View d;
    public d07 e;
    public qs4 f;
    public kn4 h;
    public w91 n;
    public boolean r;
    public boolean s;
    public hra w;
    public final ArrayList x;
    public boolean y;

    public ia1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void k0(e eVar) {
        eVar.presentFragment(new ca1(wt2.l("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void m0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final rtb rtbVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        final byte b;
        int i3 = wtb.h5;
        int v0 = wtb.v0(i3, rtbVar);
        final ky0 ky0Var = new ky0(1, rtbVar, context, false);
        ky0Var.o0(v0);
        ky0Var.H(v0);
        ky0Var.p0(i3);
        ky0Var.I(i3);
        final String[] strArr = {str};
        LinearLayout j = cn9.j(context, 1);
        j.setPadding(0, 0, 0, ol.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, sye.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232793);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, sye.e(-1, -1, 17));
        int M = ol.M(80.0f);
        int i4 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i4, rtbVar));
        qub M2 = uub.M(i4);
        frameLayout2.setBackground(K);
        uub.j(frameLayout2, K, M2, null, rtbVar);
        frameLayout.addView(frameLayout2, sye.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231250);
        int i5 = wtb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView2, i5, rtbVar, mode);
        int i6 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i6, rtbVar), 1, -1);
        qub M3 = uub.M(i6);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M3, rtbVar);
        if (z2) {
            frameLayout.addView(imageView2, sye.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = wtb.G6;
        ma6 a = t6f.a(context, 20.0f, i7, true, rtbVar);
        a.setText(of6.M0(2131749218, null));
        a.setGravity(17);
        j.addView(a, sye.t(-1, -2, 17, 32, 16, 32, 8));
        ma6 a2 = t6f.a(context, 14.0f, i7, false, rtbVar);
        a2.setText(of6.M0(2131749219, null));
        a2.setGravity(17);
        a2.setMaxWidth(ek5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, sye.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        d5f.b(frameLayout3, 0.01f, 1.2f);
        int i8 = wtb.a7;
        eg0 Z = wtb.Z(wtb.v0(i8, rtbVar), wtb.v(wtb.v0(i8, rtbVar), wtb.v0(i6, rtbVar)), 12, 12);
        qub M4 = uub.M(i8);
        qub p = uub.p(i8, i6);
        frameLayout3.setBackground(Z);
        uub.j(frameLayout3, Z, M4, p, rtbVar);
        j.addView(frameLayout3, sye.t(-1, -2, 7, 16, 0, 16, 0));
        ma6 a3 = t6f.a(context, 13.0f, i7, false, rtbVar);
        a3.setPadding(ol.M(16.0f), ol.M(14.0f), 0, ol.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231250));
        imageView3.setContentDescription(of6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        uub.s(imageView3, wtb.r5, rtbVar, mode);
        frameLayout3.addView(imageView3, sye.e(40, 48, 21));
        LinearLayout j2 = cn9.j(context, 0);
        j.addView(j2, sye.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        a61 a61Var = new a61(rtbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) of6.M0(2131749226, null));
        spannableStringBuilder.setSpan(new mo2(2131232112, 0), 0, 1, 33);
        a61Var.i(spannableStringBuilder, false, true);
        j2.addView(a61Var, sye.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        a61 a61Var2 = new a61(rtbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) of6.M0(2131749220, null));
        spannableStringBuilder2.setSpan(new mo2(2131232372, 0), 0, 1, 33);
        a61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(a61Var2, sye.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        ky0[] ky0VarArr = new ky0[1];
        if (z) {
            z91 z91Var = new z91(context, rtbVar);
            z91Var.setGravity(17);
            uub.X(z91Var, wtb.z6, rtbVar);
            z91Var.setText(" " + of6.M0(2131749225, null) + " ");
            z91Var.setTextSize(14.0f);
            j.addView(z91Var, sye.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            ej7 ej7Var = new ej7(str, i2, ky0VarArr, (byte) 9);
            ma6 a4 = t6f.a(context, 14.0f, i7, false, rtbVar);
            a4.setText(ol.E2(ol.O2(of6.M0(2131749224, null), -1, 0, ej7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(ek5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, sye.t(-1, -2, 17, 32, 8, 32, 12));
            d5f.b(a4, 0.05f, 1.2f);
            b = 0;
            a4.setOnClickListener(new r91(ej7Var, (byte) 0));
        } else {
            i2 = i;
            b = 0;
        }
        ky0Var.N = j;
        ky0Var.show();
        ky0VarArr[b] = ky0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                rtb rtbVar2 = rtbVar;
                ky0 ky0Var2 = ky0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        ol.g(strArr2[0]);
                        new b41(ky0Var2.E, rtbVar2).i(of6.M0(2131748664, null)).j();
                        return;
                    default:
                        ol.g(strArr2[0]);
                        new b41(ky0Var2.E, rtbVar2).i(of6.M0(2131748664, null)).j();
                        return;
                }
            }
        });
        a61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                rtb rtbVar2 = rtbVar;
                ky0 ky0Var2 = ky0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        ol.g(strArr2[0]);
                        new b41(ky0Var2.E, rtbVar2).i(of6.M0(2131748664, null)).j();
                        return;
                    default:
                        ol.g(strArr2[0]);
                        new b41(ky0Var2.E, rtbVar2).i(of6.M0(2131748664, null)).j();
                        return;
                }
            }
        });
        final du duVar = new du(inputGroupCall, i2, strArr, frameLayout3, a3, ky0Var, rtbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ky0 ky0Var2 = ky0.this;
                by0 by0Var = ky0Var2.c;
                rtb rtbVar2 = rtbVar;
                by5 I = by5.I(by0Var, rtbVar2, frameLayout3);
                String M0 = of6.M0(2131751724, null);
                String[] strArr2 = strArr;
                I.b(2131232111, M0, new rv0(strArr2, ky0Var2, rtbVar2, (byte) 14), false);
                I.b(2131232328, of6.M0(2131750425, null), new x31(context, strArr2, (byte) 5), false);
                I.m(2131232116, duVar, of6.M0(2131745737, null), z2, true);
                I.c0();
            }
        });
        a61Var2.setOnClickListener(new uh(context, str, strArr, rtbVar, ky0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new jg(ky0Var, rtbVar, imageView2, duVar, (byte) 7));
        }
    }

    @Override
    public final a35 A() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void a0(ArrayList arrayList, ea1 ea1Var) {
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
            di2 di2Var = ea1Var.e;
            if (di2Var != null) {
                di2Var.a(false, true);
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
        di2 di2Var2 = ea1Var.e;
        if (di2Var2 != null) {
            di2Var2.a(true, true);
        }
        o0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.r7));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.p6));
        hashSet.add(Integer.valueOf(wtb.z9));
        hashSet.add(Integer.valueOf(wtb.A9));
        hashSet.add(Integer.valueOf(wtb.Zl));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.c7));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    public final void b0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    public final void c0() {
        pfc pfcVar = this.c;
        eu5 eu5Var = this.mSystemInsets;
        ch0.i(pfcVar, eu5Var.b, eu5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(ol.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(ol.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (ch0.h(this.mSystemInsets.b) - ol.M(14.0f)) - ol.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new de0(false));
        }
        this.simpleActionBar.setTitle(of6.M0(2131752569, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 16));
        hra a = this.simpleActionBar.E().a(10, 2131231250);
        this.w = a;
        a.setContentDescription(of6.M0(2131754834, null));
        this.w.e(4, 2131232061, of6.M0(2131749068, null));
        this.w.Q(4, getMessagesController().w());
        a8 e = this.w.e(3, 2131232116, of6.M0(2131751546, null));
        int i2 = wtb.p7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        pfc pfcVar = new pfc(this, new c(this, (byte) 21), new v91(this), new v91(this));
        this.c = pfcVar;
        pfcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.y1();
        this.c.setSectionsDrawBackground(true);
        this.c.g3.r = false;
        w91 w91Var = new w91((byte) 0, context, this);
        this.n = w91Var;
        this.fragmentView = w91Var;
        kn4 kn4Var = new kn4(context, null);
        this.h = kn4Var;
        kn4Var.setViewType(8);
        uub.h(wtb.a7, null, this.h);
        this.h.x = false;
        this.a = new gp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        pfc pfcVar2 = this.c;
        u86 u86Var = new u86(1, false);
        this.b = u86Var;
        pfcVar2.setLayoutManager(u86Var);
        pfc pfcVar3 = this.c;
        if (of6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        pfcVar3.setVerticalScrollbarPosition(i);
        d07 d07Var = new d07(this.c, this.b);
        this.e = d07Var;
        d25 d25Var = this.glassEngine;
        Objects.requireNonNull(d25Var);
        d07Var.n = new ah0(d25Var, (byte) 26);
        this.n.addView(this.c, sye.e(-1, -1, 3));
        this.n.addView(this.a, sye.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, sye.e(-1, 0, 48));
        this.c.setOnScrollListener(new x91(this));
        boolean z = this.y;
        gp0 gp0Var = this.a;
        if (z) {
            gp0Var.c();
        } else {
            gp0Var.d();
        }
        qs4 qs4Var = new qs4(this.resourceProvider, context, false);
        this.f = qs4Var;
        qs4Var.c.setImageResource(2131231095);
        this.f.setContentDescription(of6.M0(2131752607, null));
        this.f.setOnClickListener(new k91(this, (byte) 1));
        this.n.addView(this.f, qs4.b());
        ul3 ul3Var = new ul3(context);
        this.I = ul3Var;
        ul3Var.setPadding(ol.M(11.0f), ol.M(7.0f) + ol.M(14.0f), ol.M(11.0f), ol.M(7.0f) + ol.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new l91(this, (byte) 1));
        ul3 ul3Var2 = this.I;
        gm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(h0e.n(this.resourceProvider));
        c.s(ol.M(24.0f));
        c.r(ol.M(7.0f));
        ul3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        y91 y91Var = new y91(this, context, this, this.n, this.resourceProvider);
        this.K = y91Var;
        this.J.addView(y91Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, sye.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new sy(this, (byte) 4));
        if (this.s) {
            View view2 = this.fragmentView;
            v91 v91Var = new v91(this);
            WeakHashMap weakHashMap = jnc.a;
            bnc.i(view2, v91Var);
        }
        return this.fragmentView;
    }

    public final void d0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        gp0 gp0Var = this.a;
        if (gp0Var != null && !this.E) {
            gp0Var.c();
        }
        pfc pfcVar = this.c;
        if (pfcVar != null) {
            pfcVar.g3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new ff(this, (byte) 10), 2), this.classGuid);
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e0(boolean z) {
        di2 di2Var;
        this.simpleActionBar.M();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            pfc pfcVar = this.c;
            if (i < childCount) {
                View childAt = pfcVar.getChildAt(i);
                if ((childAt instanceof ea1) && (di2Var = ((ea1) childAt).e) != null) {
                    di2Var.a(false, z);
                }
                i++;
            } else {
                pfcVar.g3.O(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia1.g0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.c, 0, new Class[]{te6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, wtb.h6));
        qs4 qs4Var = this.f;
        if (qs4Var != null) {
            arrayList.add(new wub(qs4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.O9));
            arrayList.add(new wub(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.P9));
            arrayList.add(new wub(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Q9));
        }
        return arrayList;
    }

    public final void h0(pd pdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        pdVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().i4(groupcall.users, false);
            getMessagesController().b4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new g33(getParentActivity(), hashSet));
            } else {
                arc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new g33(getParentActivity(), hashSet));
            } else {
                b41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void i0(pd pdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        pdVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().i4(groupcall.users, false);
            getMessagesController().b4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new g33(getParentActivity(), hashSet));
            } else {
                arc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new g33(getParentActivity(), hashSet));
            } else {
                b41.b0(this).g0(tL_error, false);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final a35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(bec becVar, View view) {
        int i = becVar.d;
        if (i == 2) {
            l0(true);
            t31 J = b41.b0(this).J(2131623990, ol.T2(of6.M0(2131749204, null)), of6.M0(2131743526, null), 5000, true, new l91(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            k0(this);
        } else {
            Object obj = becVar.H;
            boolean z = obj instanceof fa1;
            int i2 = ds7.s;
            if (z) {
                fa1 fa1Var = (fa1) obj;
                ArrayList arrayList = fa1Var.c;
                if (this.simpleActionBar.N()) {
                    a0(arrayList, (ea1) view);
                } else if (fa1Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = fa1Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = fa1Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    pd pdVar = new pd(3, null, getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = getMessagesController().l4.G3.f();
                    pdVar.setOnCancelListener(new n91(this, getConnectionsManager().sendRequest(getgroupcall, new m91(this, pdVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), (byte) 0));
                    pdVar.q(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", s87.B0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new bw1(bundle), this.r);
                }
            } else if (view instanceof ha1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((ha1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new bw1(bundle2), this.r);
            }
        }
    }

    public final void l0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        xgc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.g3.O(true);
        hra hraVar = this.w;
        if (hraVar != null) {
            hraVar.Q(4, getMessagesController().w());
        }
        ds7.f(this.currentAccount).k(ds7.R5, new Object[0]);
    }

    public final void n0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        pd pdVar = alertDialog$Builder.a;
        if (z) {
            pdVar.S = of6.M0(2131751546, null);
            pdVar.U = of6.M0(2131751545, null);
        } else {
            pdVar.S = of6.M0(2131751516, null);
            pdVar.U = of6.M0(2131751456, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ii2 ii2Var = new ii2(getParentActivity(), 1);
        ii2Var.setBackground(wtb.L0(false));
        ii2Var.e(of6.M0(2131751515, null), "", false, false, false);
        if (of6.a0) {
            i = ol.M(8.0f);
        } else {
            i = 0;
        }
        if (of6.a0) {
            M = 0;
        } else {
            M = ol.M(8.0f);
        }
        ii2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(ii2Var, sye.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ii2Var.setOnClickListener(new ke(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(of6.M0(2131751555, null), new ih(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, null);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0() {
        boolean z;
        boolean N = this.simpleActionBar.N();
        ArrayList arrayList = this.H;
        if (N) {
            z = true;
            if (arrayList.isEmpty()) {
                e0(true);
                return;
            }
        } else {
            ara araVar = this.simpleActionBar;
            if (araVar.e == null) {
                araVar.z().c(2, 2131232116, ol.M(54.0f), of6.M0(2131751555, null));
            }
            this.simpleActionBar.g0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.N()) {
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
        yg7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        gea geaVar = this.O;
        if (geaVar != null) {
            geaVar.a();
            this.O = null;
        }
        ds7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        gea geaVar2 = new gea(notificationCenter, this);
        geaVar2.b(1);
        geaVar2.b(ds7.v);
        geaVar2.b(ds7.z2);
        geaVar2.b(ds7.T);
        geaVar2.b(ds7.v2);
        this.O = geaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = ol.M(72.0f);
        } else {
            i = 0;
        }
        this.P = i;
        if (this.s) {
            i2 = ol.M(64.0f);
        }
        this.Q = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        gea geaVar = this.O;
        if (geaVar != null) {
            geaVar.a();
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
                arc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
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
            arc.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        arc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        pfc pfcVar = this.c;
        if (pfcVar != null) {
            pfcVar.g3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            pfc pfcVar = this.c;
            if (pfcVar != null) {
                int childCount = pfcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof ea1) {
                        ((ea1) childAt).d.z(0);
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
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
    public final void v() {
        if (this.b.K0() < 15) {
            this.c.C0(0);
            return;
        }
        d07 d07Var = this.e;
        d07Var.b = 1;
        d07Var.o(0, 0, false, false);
    }

    public ia1() {
        this(null);
    }

    @Override
    public final void H() {
    }
}
