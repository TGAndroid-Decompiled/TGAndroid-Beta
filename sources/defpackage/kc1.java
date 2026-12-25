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
public final class kc1 extends e implements r28, ow6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public hq3 L;
    public FrameLayout M;
    public ac1 N;
    public TLRPC.User O;
    public TLRPC.Chat P;
    public Long Q;
    public qqa R;
    public int S;
    public int T;
    public float U;
    public int V;
    public hr0 a;
    public bi6 b;
    public ptc c;
    public View d;
    public c97 e;
    public uy4 f;
    public nt4 h;
    public yb1 n;
    public boolean r;
    public boolean s;
    public c4b w;
    public final ArrayList x;
    public boolean y;

    public kc1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void r0(e eVar) {
        eVar.presentFragment(new ec1(yw2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void t0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final z6c z6cVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        int i3 = d7c.b5;
        int u0 = d7c.u0(i3, z6cVar);
        final h01 h01Var = new h01(1, z6cVar, context, false);
        h01Var.o0(u0);
        h01Var.F(u0);
        h01Var.p0(i3);
        h01Var.H(i3);
        final String[] strArr = {str};
        LinearLayout j = hd9.j(context, 1);
        j.setPadding(0, 0, 0, cn.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, eff.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232805);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, eff.e(-1, -1, 17));
        int M = cn.M(80.0f);
        int i4 = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.u0(i4, z6cVar));
        b8c M2 = f8c.M(i4);
        frameLayout2.setBackground(I);
        f8c.j(frameLayout2, I, M2, null, z6cVar);
        frameLayout.addView(frameLayout2, eff.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231253);
        int i5 = d7c.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView2, i5, z6cVar, mode);
        int i6 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i6, z6cVar), 1, -1);
        b8c M3 = f8c.M(i6);
        imageView2.setBackground(d0);
        f8c.j(imageView2, d0, null, M3, z6cVar);
        if (z2) {
            frameLayout.addView(imageView2, eff.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = d7c.A6;
        tj6 a = eof.a(context, 20.0f, i7, true, z6cVar);
        a.setText(uo6.M0(2131749114, null));
        a.setGravity(17);
        j.addView(a, eff.t(-1, -2, 17, 32, 16, 32, 8));
        tj6 a2 = eof.a(context, 14.0f, i7, false, z6cVar);
        a2.setText(uo6.M0(2131749115, null));
        a2.setGravity(17);
        a2.setMaxWidth(ss5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, eff.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        slf.b(frameLayout3, 0.01f, 1.2f);
        int i8 = d7c.U6;
        k3a X = d7c.X(d7c.u0(i8, z6cVar), d7c.s(d7c.u0(i8, z6cVar), d7c.u0(i6, z6cVar)), 12, 12);
        b8c M4 = f8c.M(i8);
        b8c p = f8c.p(i8, i6);
        frameLayout3.setBackground(X);
        f8c.j(frameLayout3, X, M4, p, z6cVar);
        j.addView(frameLayout3, eff.t(-1, -2, 7, 16, 0, 16, 0));
        tj6 a3 = eof.a(context, 13.0f, i7, false, z6cVar);
        a3.setPadding(cn.M(16.0f), cn.M(14.0f), 0, cn.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231253));
        imageView3.setContentDescription(uo6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        f8c.s(imageView3, d7c.l5, z6cVar, mode);
        frameLayout3.addView(imageView3, eff.e(40, 48, 21));
        LinearLayout j2 = hd9.j(context, 0);
        j.addView(j2, eff.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        d81 d81Var = new d81(z6cVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) uo6.M0(2131749122, null));
        spannableStringBuilder.setSpan(new nr2(2131232119, 0), 0, 1, 33);
        d81Var.i(spannableStringBuilder, false, true);
        j2.addView(d81Var, eff.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        d81 d81Var2 = new d81(z6cVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) uo6.M0(2131749116, null));
        spannableStringBuilder2.setSpan(new nr2(2131232379, 0), 0, 1, 33);
        d81Var2.i(spannableStringBuilder2, false, true);
        j2.addView(d81Var2, eff.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        h01[] h01VarArr = new h01[1];
        if (z) {
            bc1 bc1Var = new bc1(context, z6cVar);
            bc1Var.setGravity(17);
            f8c.X(bc1Var, d7c.t6, z6cVar);
            bc1Var.setText(" " + uo6.M0(2131749121, null) + " ");
            bc1Var.setTextSize(14.0f);
            j.addView(bc1Var, eff.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            gs7 gs7Var = new gs7(str, i2, h01VarArr, (byte) 9);
            tj6 a4 = eof.a(context, 14.0f, i7, false, z6cVar);
            a4.setText(cn.H2(cn.R2(uo6.M0(2131749120, null), -1, 0, gs7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(ss5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, eff.t(-1, -2, 17, 32, 8, 32, 12));
            slf.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new x91(gs7Var, (byte) 2));
        } else {
            i2 = i;
        }
        h01Var.Q = j;
        h01Var.show();
        h01VarArr[0] = h01Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                z6c z6cVar2 = z6cVar;
                h01 h01Var2 = h01Var;
                String[] strArr2 = strArr;
                switch (b) {
                    case 0:
                        cn.g(strArr2[0]);
                        new b61(h01Var2.H, z6cVar2).i(uo6.M0(2131748560, null)).j();
                        return;
                    default:
                        cn.g(strArr2[0]);
                        new b61(h01Var2.H, z6cVar2).i(uo6.M0(2131748560, null)).j();
                        return;
                }
            }
        });
        d81Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                z6c z6cVar2 = z6cVar;
                h01 h01Var2 = h01Var;
                String[] strArr2 = strArr;
                switch (b) {
                    case 0:
                        cn.g(strArr2[0]);
                        new b61(h01Var2.H, z6cVar2).i(uo6.M0(2131748560, null)).j();
                        return;
                    default:
                        cn.g(strArr2[0]);
                        new b61(h01Var2.H, z6cVar2).i(uo6.M0(2131748560, null)).j();
                        return;
                }
            }
        });
        final rv rvVar = new rv(inputGroupCall, i2, strArr, frameLayout3, a3, h01Var, z6cVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                h01 h01Var2 = h01.this;
                yz0 yz0Var = h01Var2.c;
                z6c z6cVar2 = z6cVar;
                d76 I2 = d76.I(yz0Var, z6cVar2, frameLayout3);
                String M0 = uo6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(2131232118, M0, new jy0(strArr2, h01Var2, z6cVar2, (byte) 13), false);
                I2.b(2131232335, uo6.M0(2131750352, null), new f31(context, strArr2, (byte) 8), false);
                I2.m(2131232123, rvVar, uo6.M0(2131745584, null), z2, true);
                I2.c0();
            }
        });
        d81Var2.setOnClickListener(new ij(context, str, strArr, z6cVar, h01Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new xh(h01Var, z6cVar, imageView2, rvVar, (byte) 7));
        }
    }

    @Override
    public final jb5 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.l7));
        hashSet.add(Integer.valueOf(d7c.u6));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.T8));
        hashSet.add(Integer.valueOf(d7c.R8));
        hashSet.add(Integer.valueOf(d7c.j6));
        hashSet.add(Integer.valueOf(d7c.t9));
        hashSet.add(Integer.valueOf(d7c.u9));
        hashSet.add(Integer.valueOf(d7c.Rl));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.W6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        }
        this.simpleActionBar.setTitle(uo6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        c4b a = this.simpleActionBar.F().a(10, 2131231253);
        this.w = a;
        a.setContentDescription(uo6.M0(2131754834, null));
        this.w.e(4, 2131232068, uo6.M0(2131748964, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, 2131232123, uo6.M0(2131751512, null));
        int i2 = d7c.j7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        ptc ptcVar = new ptc(this, new c(this, (byte) 21), new xb1(this), new xb1(this));
        this.c = ptcVar;
        ptcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        yb1 yb1Var = new yb1((byte) 0, context, this);
        this.n = yb1Var;
        this.fragmentView = yb1Var;
        nt4 nt4Var = new nt4(context, null);
        this.h = nt4Var;
        nt4Var.setViewType(8);
        f8c.h(d7c.U6, null, this.h);
        this.h.x = false;
        this.a = new hr0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        ptc ptcVar2 = this.c;
        bi6 bi6Var = new bi6(1, false);
        this.b = bi6Var;
        ptcVar2.setLayoutManager(bi6Var);
        ptc ptcVar3 = this.c;
        if (uo6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        ptcVar3.setVerticalScrollbarPosition(i);
        c97 c97Var = new c97(this.c, this.b);
        this.e = c97Var;
        ia5 ia5Var = this.glassEngine;
        Objects.requireNonNull(ia5Var);
        c97Var.h = new wg0(ia5Var, (byte) 28);
        this.n.addView(this.c, eff.e(-1, -1, 3));
        this.n.addView(this.a, eff.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, eff.e(-1, 0, 48));
        this.c.setOnScrollListener(new zb1(this));
        boolean z = this.y;
        hr0 hr0Var = this.a;
        if (z) {
            hr0Var.c();
        } else {
            hr0Var.d();
        }
        uy4 uy4Var = new uy4(this.resourceProvider, context, false);
        this.f = uy4Var;
        uy4Var.c.setImageResource(2131231096);
        this.f.setContentDescription(uo6.M0(2131752577, null));
        this.f.setOnClickListener(new nb1(this, (byte) 1));
        this.n.addView(this.f, uy4.b());
        hq3 hq3Var = new hq3(context);
        this.L = hq3Var;
        hq3Var.setPadding(cn.M(11.0f), cn.M(7.0f) + cn.M(14.0f), cn.M(11.0f), cn.M(7.0f) + cn.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new ob1(this, (byte) 1));
        hq3 hq3Var2 = this.L;
        ho0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(che.o(this.resourceProvider));
        c.s(cn.M(24.0f));
        c.r(cn.M(7.0f));
        hq3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        ac1 ac1Var = new ac1(this, context, this, this.n, this.resourceProvider);
        this.N = ac1Var;
        this.M.addView(ac1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, eff.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new k00(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            xb1 xb1Var = new xb1(this);
            WeakHashMap weakHashMap = b3d.a;
            t2d.i(view2, xb1Var);
        }
        return this.fragmentView;
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.c, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, d7c.b6));
        uy4 uy4Var = this.f;
        if (uy4Var != null) {
            arrayList.add(new h8c(uy4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.I9));
            arrayList.add(new h8c(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.J9));
            arrayList.add(new h8c(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.K9));
        }
        return arrayList;
    }

    public final void h0(ArrayList arrayList, gc1 gc1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean m0 = m0(arrayList);
        ArrayList arrayList2 = this.K;
        if (m0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            dl2 dl2Var = gc1Var.e;
            if (dl2Var != null) {
                dl2Var.a(false, true);
            }
            w0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        dl2 dl2Var2 = gc1Var.e;
        if (dl2Var2 != null) {
            dl2Var2.a(true, true);
        }
        w0();
    }

    public final void i0() {
        this.f.setTranslationY(((-this.V) - this.T) - this.U);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ptc ptcVar = this.c;
        x26 x26Var = this.mSystemInsets;
        zi0.i(ptcVar, x26Var.b, x26Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(cn.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(cn.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (zi0.h(this.mSystemInsets.b) - cn.M(14.0f)) - cn.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    @Override
    public final jb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        hr0 hr0Var = this.a;
        if (hr0Var != null && !this.H) {
            hr0Var.c();
        }
        ptc ptcVar = this.c;
        if (ptcVar != null) {
            ptcVar.j3.O(true);
        }
        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        tLMethod_messages_search.limit = i2;
        tLMethod_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tLMethod_messages_search.q = "";
        tLMethod_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_search, new ug(this, (byte) 10), 2), this.classGuid);
    }

    public final void l0(boolean z) {
        dl2 dl2Var;
        this.simpleActionBar.M();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            ptc ptcVar = this.c;
            if (i < childCount) {
                View childAt = ptcVar.getChildAt(i);
                if ((childAt instanceof gc1) && (dl2Var = ((gc1) childAt).e) != null) {
                    dl2Var.a(false, z);
                }
                i++;
            } else {
                ptcVar.j3.O(true);
                return;
            }
        }
    }

    public final boolean m0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.K.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    public final void n0(org.telegram.tgnet.TLObject r18, org.telegram.tgnet.TLRPC.TL_error r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc1.n0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(ef efVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        efVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().p4(groupcall.users, false);
            getMessagesController().i4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new h63(getParentActivity(), hashSet));
            } else {
                t6d.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new h63(getParentActivity(), hashSet));
            } else {
                b61.b0(this).g0(tL_error, false);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.N()) {
            if (z) {
                l0(true);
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
        k0(0, 50);
        cq7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        qqa qqaVar = this.R;
        if (qqaVar != null) {
            qqaVar.a();
            this.R = null;
        }
        v28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qqa qqaVar2 = new qqa(notificationCenter, this);
        qqaVar2.b(1);
        qqaVar2.b(v28.v);
        qqaVar2.b(v28.B2);
        qqaVar2.b(v28.V);
        qqaVar2.b(v28.x2);
        this.R = qqaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = cn.M(72.0f);
        } else {
            i = 0;
        }
        this.S = i;
        if (this.s) {
            i2 = cn.M(64.0f);
        }
        this.T = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        qqa qqaVar = this.R;
        if (qqaVar != null) {
            qqaVar.a();
            this.R = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.V = i4;
        j0();
        i0();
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
                t6d.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            if (this.O != null) {
                userFull = getMessagesController().c2(this.O.id);
            }
            TLRPC.User user = this.O;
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
            t6d.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        t6d.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ptc ptcVar = this.c;
        if (ptcVar != null) {
            ptcVar.j3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ptc ptcVar = this.c;
            if (ptcVar != null) {
                int childCount = ptcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof gc1) {
                        ((gc1) childAt).d.x(0);
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void p0(ef efVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        efVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().p4(groupcall.users, false);
            getMessagesController().i4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new h63(getParentActivity(), hashSet));
            } else {
                t6d.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new h63(getParentActivity(), hashSet));
            } else {
                b61.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void q0(yrc yrcVar, View view) {
        int i = yrcVar.d;
        if (i == 2) {
            s0(true);
            u51 J = b61.b0(this).J(2131623990, cn.W2(uo6.M0(2131749100, null)), uo6.M0(2131743334, null), 5000, true, new ob1(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            r0(this);
        } else {
            Object obj = yrcVar.H;
            boolean z = obj instanceof hc1;
            int i2 = v28.s;
            if (z) {
                hc1 hc1Var = (hc1) obj;
                ArrayList arrayList = hc1Var.c;
                if (this.simpleActionBar.N()) {
                    h0(arrayList, (gc1) view);
                } else if (hc1Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = hc1Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = hc1Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    ef efVar = new ef(3, null, getParentActivity());
                    TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
                    tLMethod_phone_getGroupCall.call = tL_inputGroupCallInviteMessage;
                    tLMethod_phone_getGroupCall.limit = getMessagesController().r4.L3.f();
                    efVar.setOnCancelListener(new qb1(this, getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new pb1(this, efVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), (byte) 0));
                    efVar.r(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", qh7.E0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new wx1(bundle), this.r);
                }
            } else if (view instanceof jc1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((jc1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new wx1(bundle2), this.r);
            }
        }
    }

    public final void s0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        yuc userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        c4b c4bVar = this.w;
        if (c4bVar != null) {
            c4bVar.Q(4, getMessagesController().w());
        }
        v28.f(this.currentAccount).k(v28.X5, new Object[0]);
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ef efVar = alertDialog$Builder.a;
        if (z) {
            efVar.V = uo6.M0(2131751512, null);
            efVar.X = uo6.M0(2131751511, null);
        } else {
            efVar.V = uo6.M0(2131751482, null);
            efVar.X = uo6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        hl2 hl2Var = new hl2(getParentActivity(), 1);
        hl2Var.setBackground(d7c.L0(false));
        hl2Var.e(uo6.M0(2131751481, null), "", false, false, false);
        if (uo6.a0) {
            i = cn.M(8.0f);
        } else {
            i = 0;
        }
        if (uo6.a0) {
            M = 0;
        } else {
            M = cn.M(8.0f);
        }
        hl2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(hl2Var, eff.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        hl2Var.setOnClickListener(new zf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(uo6.M0(2131751521, null), new wi(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, null);
        }
    }

    public final void w0() {
        boolean z;
        boolean N = this.simpleActionBar.N();
        ArrayList arrayList = this.K;
        if (N) {
            z = true;
            if (arrayList.isEmpty()) {
                l0(true);
                return;
            }
        } else {
            v3b v3bVar = this.simpleActionBar;
            if (v3bVar.e == null) {
                v3bVar.C().c(2, 2131232123, cn.M(54.0f), uo6.M0(2131751521, null));
            }
            this.simpleActionBar.g0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override
    public final void y() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        c97 c97Var = this.e;
        c97Var.b = 1;
        c97Var.d(0, 0, false, false);
    }

    public kc1() {
        this(null);
    }

    @Override
    public final void K() {
    }
}
