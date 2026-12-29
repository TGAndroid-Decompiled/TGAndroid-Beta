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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ab1 extends e implements ax7, xq6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public dn3 L;
    public FrameLayout M;
    public sa1 N;
    public k2d O;
    public bxb P;
    public Long Q;
    public zia R;
    public int S;
    public int T;
    public float U;
    public int V;
    public fq0 a;
    public xb6 b;
    public l8f c;
    public View d;
    public t37 e;
    public ru4 f;
    public lp4 h;
    public qa1 n;
    public boolean r;
    public boolean s;
    public nva w;
    public final ArrayList x;
    public boolean y;

    public ab1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void s0(e eVar) {
        eVar.presentFragment(new ua1(eu2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void u0(final Context context, int i, y6c y6cVar, String str, final ule uleVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        int i3 = yle.b5;
        int u0 = yle.u0(i3, uleVar);
        final dz0 dz0Var = new dz0(1, uleVar, context, false);
        dz0Var.p0(u0);
        dz0Var.E(u0);
        dz0Var.q0(i3);
        dz0Var.F(i3);
        final String[] strArr = {str};
        LinearLayout j = y69.j(context, 1);
        j.setPadding(0, 0, 0, nm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, euh.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232805);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, euh.e(-1, -1, 17));
        int M = nm.M(80.0f);
        int i4 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i4, uleVar));
        wme M2 = ane.M(i4);
        frameLayout2.setBackground(I);
        ane.j(frameLayout2, I, M2, null, uleVar);
        frameLayout.addView(frameLayout2, euh.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231253);
        int i5 = yle.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView2, i5, uleVar, mode);
        int i6 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i6, uleVar), 1, -1);
        wme M3 = ane.M(i6);
        imageView2.setBackground(d0);
        ane.j(imageView2, d0, null, M3, uleVar);
        if (z2) {
            frameLayout.addView(imageView2, euh.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = yle.A6;
        od6 a = s3i.a(context, 20.0f, i7, true, uleVar);
        a.setText(fj6.M0(2131749114, null));
        a.setGravity(17);
        j.addView(a, euh.t(-1, -2, 17, 32, 16, 32, 8));
        od6 a2 = s3i.a(context, 14.0f, i7, false, uleVar);
        a2.setText(fj6.M0(2131749115, null));
        a2.setGravity(17);
        a2.setMaxWidth(an5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, euh.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        u0i.b(frameLayout3, 0.01f, 1.2f);
        int i8 = yle.U6;
        qw9 X = yle.X(yle.u0(i8, uleVar), yle.s(yle.u0(i8, uleVar), yle.u0(i6, uleVar)), 12, 12);
        wme M4 = ane.M(i8);
        wme p = ane.p(i8, i6);
        frameLayout3.setBackground(X);
        ane.j(frameLayout3, X, M4, p, uleVar);
        j.addView(frameLayout3, euh.t(-1, -2, 7, 16, 0, 16, 0));
        od6 a3 = s3i.a(context, 13.0f, i7, false, uleVar);
        a3.setPadding(nm.M(16.0f), nm.M(14.0f), 0, nm.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, euh.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231253));
        imageView3.setContentDescription(fj6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        ane.s(imageView3, yle.l5, uleVar, mode);
        frameLayout3.addView(imageView3, euh.e(40, 48, 21));
        LinearLayout j2 = y69.j(context, 0);
        j.addView(j2, euh.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        w61 w61Var = new w61(uleVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) fj6.M0(2131749122, null));
        spannableStringBuilder.setSpan(new to2(2131232119, 0), 0, 1, 33);
        w61Var.i(spannableStringBuilder, false, true);
        j2.addView(w61Var, euh.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        w61 w61Var2 = new w61(uleVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) fj6.M0(2131749116, null));
        spannableStringBuilder2.setSpan(new to2(2131232379, 0), 0, 1, 33);
        w61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(w61Var2, euh.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        dz0[] dz0VarArr = new dz0[1];
        if (z) {
            xs0 xs0Var = new xs0(context, uleVar, (byte) 1);
            xs0Var.setGravity(17);
            ane.X(xs0Var, yle.t6, uleVar);
            xs0Var.setText(" " + fj6.M0(2131749121, null) + " ");
            xs0Var.setTextSize(14.0f);
            j.addView(xs0Var, euh.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            qm7 qm7Var = new qm7(str, i2, dz0VarArr, (byte) 9);
            od6 a4 = s3i.a(context, 14.0f, i7, false, uleVar);
            a4.setText(nm.I2(nm.S2(fj6.M0(2131749120, null), -1, 0, qm7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(an5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, euh.t(-1, -2, 17, 32, 8, 32, 12));
            u0i.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new p81(qm7Var, (byte) 2));
        } else {
            i2 = i;
        }
        dz0Var.Q = j;
        dz0Var.show();
        dz0VarArr[0] = dz0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                ule uleVar2 = uleVar;
                dz0 dz0Var2 = dz0Var;
                String[] strArr2 = strArr;
                switch (b) {
                    case 0:
                        nm.g(strArr2[0]);
                        new v41(dz0Var2.H, uleVar2).i(fj6.M0(2131748557, null)).j();
                        return;
                    default:
                        nm.g(strArr2[0]);
                        new v41(dz0Var2.H, uleVar2).i(fj6.M0(2131748557, null)).j();
                        return;
                }
            }
        });
        w61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                ule uleVar2 = uleVar;
                dz0 dz0Var2 = dz0Var;
                String[] strArr2 = strArr;
                switch (b) {
                    case 0:
                        nm.g(strArr2[0]);
                        new v41(dz0Var2.H, uleVar2).i(fj6.M0(2131748557, null)).j();
                        return;
                    default:
                        nm.g(strArr2[0]);
                        new v41(dz0Var2.H, uleVar2).i(fj6.M0(2131748557, null)).j();
                        return;
                }
            }
        });
        final bv bvVar = new bv(y6cVar, i2, strArr, frameLayout3, a3, dz0Var, uleVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                dz0 dz0Var2 = dz0.this;
                uy0 uy0Var = dz0Var2.c;
                ule uleVar2 = uleVar;
                h16 I2 = h16.I(uy0Var, uleVar2, frameLayout3);
                String M0 = fj6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(2131232118, M0, new kw0(strArr2, dz0Var2, uleVar2, (byte) 14), false);
                I2.b(2131232335, fj6.M0(2131750352, null), new a21(context, strArr2, (byte) 8), false);
                I2.m(2131232123, bvVar, fj6.M0(2131745551, null), z2, true);
                I2.c0();
            }
        });
        w61Var2.setOnClickListener(new yi(context, str, strArr, uleVar, dz0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new th(dz0Var, uleVar, imageView2, bvVar, (byte) 7));
        }
    }

    @Override
    public final e75 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.l7));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.j6));
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.u9));
        hashSet.add(Integer.valueOf(yle.Rl));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.W6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        }
        this.simpleActionBar.setTitle(fj6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 17));
        nva a = this.simpleActionBar.E().a(10, 2131231253);
        this.w = a;
        a.setContentDescription(fj6.M0(2131754834, null));
        this.w.e(4, 2131232068, fj6.M0(2131748964, null));
        this.w.R(4, getMessagesController().w());
        a8 e = this.w.e(3, 2131232123, fj6.M0(2131751512, null));
        int i2 = yle.j7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        l8f l8fVar = new l8f(this, new d(this, (byte) 21), new pa1(this), new pa1(this));
        this.c = l8fVar;
        l8fVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        qa1 qa1Var = new qa1((byte) 0, context, this);
        this.n = qa1Var;
        this.fragmentView = qa1Var;
        lp4 lp4Var = new lp4(context, null);
        this.h = lp4Var;
        lp4Var.setViewType(8);
        ane.h(yle.U6, null, this.h);
        this.h.x = false;
        this.a = new fq0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        l8f l8fVar2 = this.c;
        xb6 xb6Var = new xb6(1, false);
        this.b = xb6Var;
        l8fVar2.setLayoutManager(xb6Var);
        l8f l8fVar3 = this.c;
        if (fj6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        l8fVar3.setVerticalScrollbarPosition(i);
        t37 t37Var = new t37(this.c, this.b);
        this.e = t37Var;
        d65 d65Var = this.glassEngine;
        Objects.requireNonNull(d65Var);
        t37Var.h = new ag0(d65Var, (byte) 28);
        this.n.addView(this.c, euh.e(-1, -1, 3));
        this.n.addView(this.a, euh.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, euh.e(-1, 0, 48));
        this.c.setOnScrollListener(new ra1(this));
        boolean z = this.y;
        fq0 fq0Var = this.a;
        if (z) {
            fq0Var.c();
        } else {
            fq0Var.d();
        }
        ru4 ru4Var = new ru4(this.resourceProvider, context, false);
        this.f = ru4Var;
        ru4Var.c.setImageResource(2131231096);
        this.f.setContentDescription(fj6.M0(2131752577, null));
        this.f.setOnClickListener(new fa1(this, (byte) 1));
        this.n.addView(this.f, ru4.b());
        dn3 dn3Var = new dn3(context);
        this.L = dn3Var;
        dn3Var.setPadding(nm.M(11.0f), nm.M(7.0f) + nm.M(14.0f), nm.M(11.0f), nm.M(7.0f) + nm.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new ga1(this, (byte) 1));
        dn3 dn3Var2 = this.L;
        in0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(awg.o(this.resourceProvider));
        c.s(nm.M(24.0f));
        c.r(nm.M(7.0f));
        dn3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        sa1 sa1Var = new sa1(this, context, this, this.n, this.resourceProvider, (byte) 0);
        this.N = sa1Var;
        this.M.addView(sa1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, euh.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new tz(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            pa1 pa1Var = new pa1(this);
            WeakHashMap weakHashMap = cif.a;
            uhf.i(view2, pa1Var);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.c, 0, new Class[]{th6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bne) null, yle.b6));
        ru4 ru4Var = this.f;
        if (ru4Var != null) {
            arrayList.add(new cne(ru4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.I9));
            arrayList.add(new cne(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.J9));
            arrayList.add(new cne(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.K9));
        }
        return arrayList;
    }

    public final void i0(ArrayList arrayList, wa1 wa1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean n0 = n0(arrayList);
        ArrayList arrayList2 = this.K;
        if (n0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            ki2 ki2Var = wa1Var.e;
            if (ki2Var != null) {
                ki2Var.a(false, true);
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
        ki2 ki2Var2 = wa1Var.e;
        if (ki2Var2 != null) {
            ki2Var2.a(true, true);
        }
        w0();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.f.setTranslationY(((-this.V) - this.T) - this.U);
    }

    @Override
    public final e75 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        l8f l8fVar = this.c;
        ex5 ex5Var = this.mSystemInsets;
        di0.i(l8fVar, ex5Var.b, ex5Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(nm.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(nm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (di0.h(this.mSystemInsets.b) - nm.M(14.0f)) - nm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    public final void l0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        fq0 fq0Var = this.a;
        if (fq0Var != null && !this.H) {
            fq0Var.c();
        }
        l8f l8fVar = this.c;
        if (l8fVar != null) {
            l8fVar.j3.O(true);
        }
        k5e k5eVar = new k5e();
        k5eVar.limit = i2;
        k5eVar.peer = new TLObject();
        k5eVar.filter = new TLObject();
        k5eVar.q = "";
        k5eVar.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(k5eVar, new fg(this, (byte) 10), 2), this.classGuid);
    }

    public final void m0(boolean z) {
        ki2 ki2Var;
        this.simpleActionBar.M();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            l8f l8fVar = this.c;
            if (i < childCount) {
                View childAt = l8fVar.getChildAt(i);
                if ((childAt instanceof wa1) && (ki2Var = ((wa1) childAt).e) != null) {
                    ki2Var.a(false, z);
                }
                i++;
            } else {
                l8fVar.j3.O(true);
                return;
            }
        }
    }

    public final boolean n0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.K.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(org.telegram.tgnet.TLObject r18, org.telegram.tgnet.TLRPC.TL_error r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab1.o0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.N()) {
            if (z) {
                m0(true);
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
        l0(0, 50);
        mk7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        zia ziaVar = this.R;
        if (ziaVar != null) {
            ziaVar.a();
            this.R = null;
        }
        ex7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zia ziaVar2 = new zia(notificationCenter, this);
        ziaVar2.b(1);
        ziaVar2.b(ex7.v);
        ziaVar2.b(ex7.B2);
        ziaVar2.b(ex7.V);
        ziaVar2.b(ex7.x2);
        this.R = ziaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = nm.M(72.0f);
        } else {
            i = 0;
        }
        this.S = i;
        if (this.s) {
            i2 = nm.M(64.0f);
        }
        this.T = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        zia ziaVar = this.R;
        if (ziaVar != null) {
            ziaVar.a();
            this.R = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.V = i4;
        k0();
        j0();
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
        l2d l2dVar = null;
        if (iArr.length > 0 && z) {
            if (i == 103) {
                ulf.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            if (this.O != null) {
                l2dVar = getMessagesController().c2(this.O.id);
            }
            k2d k2dVar = this.O;
            if (i == 102) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i != 102 && (l2dVar == null || !l2dVar.video_calls_available)) {
                z3 = false;
            } else {
                z3 = true;
            }
            ulf.m(k2dVar, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        ulf.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        l8f l8fVar = this.c;
        if (l8fVar != null) {
            l8fVar.j3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l8f l8fVar = this.c;
            if (l8fVar != null) {
                int childCount = l8fVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof wa1) {
                        ((wa1) childAt).d.x(0);
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void p0(ze zeVar, TLObject tLObject, HashSet hashSet, a7c a7cVar, boolean z, TLRPC.TL_error tL_error) {
        zeVar.dismiss();
        if (tLObject instanceof ijd) {
            ijd ijdVar = (ijd) tLObject;
            getMessagesController().o4(ijdVar.users, false);
            getMessagesController().h4(ijdVar.chats, false);
            if (ijdVar.participants.isEmpty()) {
                showDialog(new f33(getParentActivity(), hashSet));
            } else {
                ulf.g(getParentActivity(), this.currentAccount, a7cVar, z, ijdVar.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new f33(getParentActivity(), hashSet));
            } else {
                v41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void q0(ze zeVar, TLObject tLObject, HashSet hashSet, a7c a7cVar, boolean z, TLRPC.TL_error tL_error) {
        zeVar.dismiss();
        if (tLObject instanceof ijd) {
            ijd ijdVar = (ijd) tLObject;
            getMessagesController().o4(ijdVar.users, false);
            getMessagesController().h4(ijdVar.chats, false);
            if (ijdVar.participants.isEmpty()) {
                showDialog(new f33(getParentActivity(), hashSet));
            } else {
                ulf.g(getParentActivity(), this.currentAccount, a7cVar, z, ijdVar.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new f33(getParentActivity(), hashSet));
            } else {
                v41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void r0(v6f v6fVar, View view) {
        int i = v6fVar.d;
        if (i == 2) {
            t0(true);
            o41 J = v41.b0(this).J(2131623990, nm.X2(fj6.M0(2131749100, null)), fj6.M0(2131743300, null), 5000, true, new ga1(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            s0(this);
        } else {
            Object obj = v6fVar.H;
            boolean z = obj instanceof xa1;
            int i2 = ex7.s;
            if (z) {
                xa1 xa1Var = (xa1) obj;
                ArrayList arrayList = xa1Var.c;
                if (this.simpleActionBar.N()) {
                    i0(arrayList, (wa1) view);
                } else if (xa1Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = xa1Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = xa1Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((k2d) obj2).id));
                    }
                    ?? tLObject = new TLObject();
                    tLObject.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    ze zeVar = new ze(3, null, getParentActivity());
                    ?? tLMethod = new TLMethod();
                    tLMethod.call = tLObject;
                    tLMethod.limit = getMessagesController().r4.O3.f();
                    zeVar.setOnCancelListener(new ia1(this, getConnectionsManager().sendRequest(tLMethod, new ha1(this, zeVar, hashSet, tLObject, z2, (byte) 0)), (byte) 0));
                    zeVar.r(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", dc7.E0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new yv1(bundle), this.r);
                }
            } else if (view instanceof za1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((za1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new yv1(bundle2), this.r);
            }
        }
    }

    public final void t0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        t9f userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        nva nvaVar = this.w;
        if (nvaVar != null) {
            nvaVar.R(4, getMessagesController().w());
        }
        ex7.f(this.currentAccount).k(ex7.X5, new Object[0]);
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
        ze zeVar = alertDialog$Builder.a;
        if (z) {
            zeVar.V = fj6.M0(2131751512, null);
            zeVar.X = fj6.M0(2131751511, null);
        } else {
            zeVar.V = fj6.M0(2131751482, null);
            zeVar.X = fj6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        oi2 oi2Var = new oi2(getParentActivity(), 1);
        oi2Var.setBackground(yle.L0(false));
        oi2Var.e(fj6.M0(2131751481, null), "", false, false, false);
        if (fj6.a0) {
            i = nm.M(8.0f);
        } else {
            i = 0;
        }
        if (fj6.a0) {
            M = 0;
        } else {
            M = nm.M(8.0f);
        }
        oi2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(oi2Var, euh.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        oi2Var.setOnClickListener(new kf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(fj6.M0(2131751521, null), new ii(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, null);
        }
    }

    public final void w0() {
        boolean z;
        boolean N = this.simpleActionBar.N();
        ArrayList arrayList = this.K;
        if (N) {
            z = true;
            if (arrayList.isEmpty()) {
                m0(true);
                return;
            }
        } else {
            gva gvaVar = this.simpleActionBar;
            if (gvaVar.e == null) {
                gvaVar.B().c(2, 2131232123, nm.M(54.0f), fj6.M0(2131751521, null));
            }
            this.simpleActionBar.h0();
            z = false;
        }
        this.simpleActionBar.a0(arrayList.size(), z);
    }

    @Override
    public final void y() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        t37 t37Var = this.e;
        t37Var.b = 1;
        t37Var.d(0, 0, false, false);
    }

    public ab1() {
        this(null);
    }

    @Override
    public final void L() {
    }
}
