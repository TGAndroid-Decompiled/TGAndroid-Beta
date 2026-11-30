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
public final class k91 extends e implements ap7, jk6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public gk3 I;
    public FrameLayout J;
    public a91 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public hba O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public jo0 a;
    public a66 b;
    public hcc c;
    public View d;
    public lx6 e;
    public wq4 f;
    public pl4 h;
    public y81 n;
    public boolean r;
    public boolean s;
    public doa w;
    public final ArrayList x;
    public boolean y;

    public k91(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void i0(e eVar) {
        eVar.presentFragment(new e91(ks2.l("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void k0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final kqb kqbVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        final byte b;
        int i3 = pqb.h5;
        int v0 = pqb.v0(i3, kqbVar);
        final nx0 nx0Var = new nx0(1, kqbVar, context, false);
        nx0Var.s0(v0);
        nx0Var.K(v0);
        nx0Var.t0(i3);
        nx0Var.L(i3);
        final String[] strArr = {str};
        LinearLayout j = ck9.j(context, 1);
        j.setPadding(0, 0, 0, gl.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, que.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232792);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, que.e(-1, -1, 17));
        int M = gl.M(80.0f);
        int i4 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.v0(i4, kqbVar));
        jrb M2 = nrb.M(i4);
        frameLayout2.setBackground(K);
        nrb.j(frameLayout2, K, M2, null, kqbVar);
        frameLayout.addView(frameLayout2, que.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231250);
        int i5 = pqb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView2, i5, kqbVar, mode);
        int i6 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i6, kqbVar), 1, -1);
        jrb M3 = nrb.M(i6);
        imageView2.setBackground(f0);
        nrb.j(imageView2, f0, null, M3, kqbVar);
        if (z2) {
            frameLayout.addView(imageView2, que.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = pqb.G6;
        s76 a = y2f.a(context, 20.0f, i7, true, kqbVar);
        a.setText(sc6.M0(2131749218, null));
        a.setGravity(17);
        j.addView(a, que.t(-1, -2, 17, 32, 16, 32, 8));
        s76 a2 = y2f.a(context, 14.0f, i7, false, kqbVar);
        a2.setText(sc6.M0(2131749219, null));
        a2.setGravity(17);
        a2.setMaxWidth(jh5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, que.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        g1f.b(frameLayout3, 0.01f, 1.2f);
        int i8 = pqb.a7;
        hf0 Z = pqb.Z(pqb.v0(i8, kqbVar), pqb.v(pqb.v0(i8, kqbVar), pqb.v0(i6, kqbVar)), 12, 12);
        jrb M4 = nrb.M(i8);
        jrb p = nrb.p(i8, i6);
        frameLayout3.setBackground(Z);
        nrb.j(frameLayout3, Z, M4, p, kqbVar);
        j.addView(frameLayout3, que.t(-1, -2, 7, 16, 0, 16, 0));
        s76 a3 = y2f.a(context, 13.0f, i7, false, kqbVar);
        a3.setPadding(gl.M(16.0f), gl.M(14.0f), 0, gl.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, que.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231250));
        imageView3.setContentDescription(sc6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        nrb.s(imageView3, pqb.r5, kqbVar, mode);
        frameLayout3.addView(imageView3, que.e(40, 48, 21));
        LinearLayout j2 = ck9.j(context, 0);
        j.addView(j2, que.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        d51 d51Var = new d51(kqbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) sc6.M0(2131749226, null));
        spannableStringBuilder.setSpan(new fn2(2131232112, 0), 0, 1, 33);
        d51Var.i(spannableStringBuilder, false, true);
        j2.addView(d51Var, que.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        d51 d51Var2 = new d51(kqbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) sc6.M0(2131749220, null));
        spannableStringBuilder2.setSpan(new fn2(2131232372, 0), 0, 1, 33);
        d51Var2.i(spannableStringBuilder2, false, true);
        j2.addView(d51Var2, que.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        nx0[] nx0VarArr = new nx0[1];
        if (z) {
            b91 b91Var = new b91(context, kqbVar);
            b91Var.setGravity(17);
            nrb.X(b91Var, pqb.z6, kqbVar);
            b91Var.setText(" " + sc6.M0(2131749225, null) + " ");
            b91Var.setTextSize(14.0f);
            j.addView(b91Var, que.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            ig7 ig7Var = new ig7(str, i2, nx0VarArr, (byte) 9);
            s76 a4 = y2f.a(context, 14.0f, i7, false, kqbVar);
            a4.setText(gl.E2(gl.O2(sc6.M0(2131749224, null), -1, 0, ig7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(jh5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, que.t(-1, -2, 17, 32, 8, 32, 12));
            g1f.b(a4, 0.05f, 1.2f);
            b = 0;
            a4.setOnClickListener(new t81(ig7Var, (byte) 0));
        } else {
            i2 = i;
            b = 0;
        }
        nx0Var.O = j;
        nx0Var.show();
        nx0VarArr[b] = nx0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                kqb kqbVar2 = kqbVar;
                nx0 nx0Var2 = nx0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        gl.g(strArr2[0]);
                        new e31(nx0Var2.F, kqbVar2).i(sc6.M0(2131748667, null)).j();
                        return;
                    default:
                        gl.g(strArr2[0]);
                        new e31(nx0Var2.F, kqbVar2).i(sc6.M0(2131748667, null)).j();
                        return;
                }
            }
        });
        d51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                kqb kqbVar2 = kqbVar;
                nx0 nx0Var2 = nx0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        gl.g(strArr2[0]);
                        new e31(nx0Var2.F, kqbVar2).i(sc6.M0(2131748667, null)).j();
                        return;
                    default:
                        gl.g(strArr2[0]);
                        new e31(nx0Var2.F, kqbVar2).i(sc6.M0(2131748667, null)).j();
                        return;
                }
            }
        });
        final rt rtVar = new rt(inputGroupCall, i2, strArr, frameLayout3, a3, nx0Var, kqbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                nx0 nx0Var2 = nx0.this;
                ex0 ex0Var = nx0Var2.c;
                kqb kqbVar2 = kqbVar;
                gv5 I = gv5.I(ex0Var, kqbVar2, frameLayout3);
                String M0 = sc6.M0(2131751724, null);
                String[] strArr2 = strArr;
                I.b(2131232111, M0, new tu0(strArr2, nx0Var2, kqbVar2, (byte) 14), false);
                I.b(2131232328, sc6.M0(2131750425, null), new a31(context, strArr2, (byte) 5), false);
                I.m(2131232116, rtVar, sc6.M0(2131745742, null), z2, true);
                I.c0();
            }
        });
        d51Var2.setOnClickListener(new mh(context, str, strArr, kqbVar, nx0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new bg(nx0Var, kqbVar, imageView2, rtVar, (byte) 7));
        }
    }

    @Override
    public final o05 A() {
        return getBaseSimpleGlass().d();
    }

    @Override
    public final boolean V(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void Y(ArrayList arrayList, g91 g91Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean d0 = d0(arrayList);
        ArrayList arrayList2 = this.H;
        if (d0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            xg2 xg2Var = g91Var.e;
            if (xg2Var != null) {
                xg2Var.a(false, true);
            }
            m0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        xg2 xg2Var2 = g91Var.e;
        if (xg2Var2 != null) {
            xg2Var2.a(true, true);
        }
        m0();
    }

    public final void Z() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    public final void a0() {
        hcc hccVar = this.c;
        lr5 lr5Var = this.mSystemInsets;
        eg0.g(hccVar, lr5Var.b, lr5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(gl.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(gl.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (eg0.f(this.mSystemInsets.b) - gl.M(14.0f)) - gl.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.r7));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.Z8));
        hashSet.add(Integer.valueOf(pqb.X8));
        hashSet.add(Integer.valueOf(pqb.p6));
        hashSet.add(Integer.valueOf(pqb.z9));
        hashSet.add(Integer.valueOf(pqb.A9));
        hashSet.add(Integer.valueOf(pqb.Zl));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.c7));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final void b0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        jo0 jo0Var = this.a;
        if (jo0Var != null && !this.E) {
            jo0Var.c();
        }
        hcc hccVar = this.c;
        if (hccVar != null) {
            hccVar.g3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new xe(this, (byte) 10), 2), this.classGuid);
    }

    public final void c0(boolean z) {
        xg2 xg2Var;
        this.simpleActionBar.y();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            hcc hccVar = this.c;
            if (i < childCount) {
                View childAt = hccVar.getChildAt(i);
                if ((childAt instanceof g91) && (xg2Var = ((g91) childAt).e) != null) {
                    xg2Var.a(false, z);
                }
                i++;
            } else {
                hccVar.g3.O(true);
                return;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        }
        this.simpleActionBar.setTitle(sc6.M0(2131752569, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 16));
        doa a = this.simpleActionBar.v().a(10, 2131231250);
        this.w = a;
        a.setContentDescription(sc6.M0(2131754834, null));
        this.w.e(4, 2131232061, sc6.M0(2131749068, null));
        this.w.Q(4, getMessagesController().w());
        a8 e = this.w.e(3, 2131232116, sc6.M0(2131751546, null));
        int i2 = pqb.p7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        hcc hccVar = new hcc(this, new c(this, (byte) 21), new x81(this), new x81(this));
        this.c = hccVar;
        hccVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.u1();
        this.c.setSectionsDrawBackground(true);
        this.c.g3.r = false;
        y81 y81Var = new y81((byte) 0, context, this);
        this.n = y81Var;
        this.fragmentView = y81Var;
        pl4 pl4Var = new pl4(context, null);
        this.h = pl4Var;
        pl4Var.setViewType(8);
        nrb.h(pqb.a7, null, this.h);
        this.h.x = false;
        this.a = new jo0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        hcc hccVar2 = this.c;
        a66 a66Var = new a66(1, false);
        this.b = a66Var;
        hccVar2.setLayoutManager(a66Var);
        hcc hccVar3 = this.c;
        if (sc6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        hccVar3.setVerticalScrollbarPosition(i);
        lx6 lx6Var = new lx6(this.c, this.b);
        this.e = lx6Var;
        sz4 sz4Var = this.glassEngine;
        Objects.requireNonNull(sz4Var);
        lx6Var.n = new tg0(sz4Var, (byte) 26);
        this.n.addView(this.c, que.e(-1, -1, 3));
        this.n.addView(this.a, que.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().a(this.d));
        this.n.addView(this.d, que.e(-1, 0, 48));
        this.c.setOnScrollListener(new z81(this));
        boolean z = this.y;
        jo0 jo0Var = this.a;
        if (z) {
            jo0Var.c();
        } else {
            jo0Var.d();
        }
        wq4 wq4Var = new wq4(this.resourceProvider, context, false);
        this.f = wq4Var;
        wq4Var.c.setImageResource(2131231095);
        this.f.setContentDescription(sc6.M0(2131752607, null));
        this.f.setOnClickListener(new m81(this, (byte) 1));
        this.n.addView(this.f, wq4.b());
        gk3 gk3Var = new gk3(context);
        this.I = gk3Var;
        gk3Var.setPadding(gl.M(11.0f), gl.M(7.0f) + gl.M(14.0f), gl.M(11.0f), gl.M(7.0f) + gl.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new n81(this, (byte) 1));
        gk3 gk3Var2 = this.I;
        jl0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(awd.n(this.resourceProvider));
        c.s(gl.M(24.0f));
        c.r(gl.M(7.0f));
        gk3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        a91 a91Var = new a91(this, context, this, this.n, this.resourceProvider);
        this.K = a91Var;
        this.J.addView(a91Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, que.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new s10(this, (byte) 3));
        if (this.s) {
            View view2 = this.fragmentView;
            x81 x81Var = new x81(this);
            WeakHashMap weakHashMap = zjc.a;
            rjc.i(view2, x81Var);
        }
        return this.fragmentView;
    }

    public final boolean d0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.H.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k91.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e0(org.telegram.tgnet.TLObject r18, org.telegram.tgnet.TLRPC.TL_error r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k91.e0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public final void f0(hd hdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        hdVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().j4(groupcall.users, false);
            getMessagesController().c4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new s13(getParentActivity(), hashSet));
            } else {
                pnc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new s13(getParentActivity(), hashSet));
            } else {
                e31.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void g0(hd hdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        hdVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().j4(groupcall.users, false);
            getMessagesController().c4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new s13(getParentActivity(), hashSet));
            } else {
                pnc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new s13(getParentActivity(), hashSet));
            } else {
                e31.b0(this).g0(tL_error, false);
            }
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.c, 0, new Class[]{yb6.class}, new String[]{"progressBar"}, (Drawable[]) null, (orb) null, pqb.h6));
        wq4 wq4Var = this.f;
        if (wq4Var != null) {
            arrayList.add(new prb(wq4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.O9));
            arrayList.add(new prb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.P9));
            arrayList.add(new prb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Q9));
        }
        return arrayList;
    }

    public final void h0(tac tacVar, View view) {
        int i = tacVar.d;
        if (i == 2) {
            j0(true);
            w21 J = e31.b0(this).J(2131623990, gl.T2(sc6.M0(2131749204, null)), sc6.M0(2131743532, null), 5000, true, new n81(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            i0(this);
        } else {
            Object obj = tacVar.H;
            boolean z = obj instanceof h91;
            int i2 = ep7.s;
            if (z) {
                h91 h91Var = (h91) obj;
                ArrayList arrayList = h91Var.c;
                if (this.simpleActionBar.z()) {
                    Y(arrayList, (g91) view);
                } else if (h91Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = h91Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = h91Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    hd hdVar = new hd(3, null, getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = getMessagesController().l4.E3.f();
                    hdVar.setOnCancelListener(new p81(this, getConnectionsManager().sendRequest(getgroupcall, new o81(this, hdVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), (byte) 0));
                    hdVar.q(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", y57.B0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new cv1(bundle), this.r);
                }
            } else if (view instanceof j91) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((j91) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new cv1(bundle2), this.r);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final o05 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        pdc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.g3.O(true);
        doa doaVar = this.w;
        if (doaVar != null) {
            doaVar.Q(4, getMessagesController().w());
        }
        ep7.f(this.currentAccount).k(ep7.R5, new Object[0]);
    }

    public final void l0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        hd hdVar = alertDialog$Builder.a;
        if (z) {
            hdVar.S = sc6.M0(2131751546, null);
            hdVar.U = sc6.M0(2131751545, null);
        } else {
            hdVar.S = sc6.M0(2131751516, null);
            hdVar.U = sc6.M0(2131751456, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        bh2 bh2Var = new bh2(getParentActivity(), 1);
        bh2Var.setBackground(pqb.L0(false));
        bh2Var.e(sc6.M0(2131751515, null), "", false, false, false);
        if (sc6.a0) {
            i = gl.M(8.0f);
        } else {
            i = 0;
        }
        if (sc6.a0) {
            M = 0;
        } else {
            M = gl.M(8.0f);
        }
        bh2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(bh2Var, que.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        bh2Var.setOnClickListener(new ce(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(sc6.M0(2131751555, null), new ah(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, null);
        }
    }

    public final void m0() {
        boolean z;
        boolean z2 = this.simpleActionBar.z();
        ArrayList arrayList = this.H;
        if (z2) {
            z = true;
            if (arrayList.isEmpty()) {
                c0(true);
                return;
            }
        } else {
            vna vnaVar = this.simpleActionBar;
            if (vnaVar.e == null) {
                vnaVar.r().c(2, 2131232116, gl.M(54.0f), sc6.M0(2131751555, null));
            }
            this.simpleActionBar.L();
            z = false;
        }
        this.simpleActionBar.H(arrayList.size(), z);
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.z()) {
            if (z) {
                c0(true);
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
        b0(0, 50);
        ce7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        hba hbaVar = this.O;
        if (hbaVar != null) {
            hbaVar.a();
            this.O = null;
        }
        ep7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        hba hbaVar2 = new hba(notificationCenter, this);
        hbaVar2.b(1);
        hbaVar2.b(ep7.v);
        hbaVar2.b(ep7.A2);
        hbaVar2.b(ep7.T);
        hbaVar2.b(ep7.w2);
        this.O = hbaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = gl.M(72.0f);
        } else {
            i = 0;
        }
        this.P = i;
        if (this.s) {
            i2 = gl.M(64.0f);
        }
        this.Q = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        hba hbaVar = this.O;
        if (hbaVar != null) {
            hbaVar.a();
            this.O = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        a0();
        Z();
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
                pnc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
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
            pnc.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        pnc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        hcc hccVar = this.c;
        if (hccVar != null) {
            hccVar.g3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            hcc hccVar = this.c;
            if (hccVar != null) {
                int childCount = hccVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof g91) {
                        ((g91) childAt).d.D(0);
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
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
            this.c.B0(0);
            return;
        }
        lx6 lx6Var = this.e;
        lx6Var.b = 1;
        lx6Var.k(0, 0, false, false);
    }

    public k91() {
        this(null);
    }
}
