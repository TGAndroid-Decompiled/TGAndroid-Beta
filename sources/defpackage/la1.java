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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class la1 extends e implements ss7, gn6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public ml3 L;
    public FrameLayout M;
    public ea1 N;
    public s8d O;
    public iqb P;
    public Long Q;
    public r7g R;
    public int S;
    public int T;
    public float U;
    public int V;
    public xp0 a;
    public l86 b;
    public pgf c;
    public View d;
    public vz6 e;
    public ds4 f;
    public zm4 h;
    public ca1 n;
    public boolean r;
    public boolean s;
    public woa w;
    public final ArrayList x;
    public boolean y;

    public la1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void r0(e eVar) {
        eVar.presentFragment(new fa1(os2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void t0(final Context context, int i, c2c c2cVar, String str, final wue wueVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        int i3 = ave.b5;
        int u0 = ave.u0(i3, wueVar);
        final sy0 sy0Var = new sy0(1, wueVar, context, false);
        sy0Var.o0(u0);
        sy0Var.E(u0);
        sy0Var.p0(i3);
        sy0Var.F(i3);
        final String[] strArr = {str};
        LinearLayout j = dd8.j(context, 1);
        j.setPadding(0, 0, 0, pm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, g2i.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232805);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, g2i.e(-1, -1, 17));
        int M = pm.M(80.0f);
        int i4 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i4, wueVar));
        xve M2 = bwe.M(i4);
        frameLayout2.setBackground(I);
        bwe.j(frameLayout2, I, M2, null, wueVar);
        frameLayout.addView(frameLayout2, g2i.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231253);
        int i5 = ave.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView2, i5, wueVar, mode);
        int i6 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i6, wueVar), 1, -1);
        xve M3 = bwe.M(i6);
        imageView2.setBackground(d0);
        bwe.j(imageView2, d0, null, M3, wueVar);
        if (z2) {
            frameLayout.addView(imageView2, g2i.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = ave.A6;
        aa6 a = nci.a(context, 20.0f, i7, true, wueVar);
        a.setText(rf6.M0(2131749114, null));
        a.setGravity(17);
        j.addView(a, g2i.t(-1, -2, 17, 32, 16, 32, 8));
        aa6 a2 = nci.a(context, 14.0f, i7, false, wueVar);
        a2.setText(rf6.M0(2131749115, null));
        a2.setGravity(17);
        a2.setMaxWidth(wj5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, g2i.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        u8i.b(frameLayout3, 0.01f, 1.2f);
        int i8 = ave.U6;
        rq9 X = ave.X(ave.u0(i8, wueVar), ave.s(ave.u0(i8, wueVar), ave.u0(i6, wueVar)), 12, 12);
        xve M4 = bwe.M(i8);
        xve p = bwe.p(i8, i6);
        frameLayout3.setBackground(X);
        bwe.j(frameLayout3, X, M4, p, wueVar);
        j.addView(frameLayout3, g2i.t(-1, -2, 7, 16, 0, 16, 0));
        aa6 a3 = nci.a(context, 13.0f, i7, false, wueVar);
        a3.setPadding(pm.M(16.0f), pm.M(14.0f), 0, pm.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231253));
        imageView3.setContentDescription(rf6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        bwe.s(imageView3, ave.l5, wueVar, mode);
        frameLayout3.addView(imageView3, g2i.e(40, 48, 21));
        LinearLayout j2 = dd8.j(context, 0);
        j.addView(j2, g2i.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        k61 k61Var = new k61(wueVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) rf6.M0(2131749122, null));
        spannableStringBuilder.setSpan(new fn2(2131232119, 0), 0, 1, 33);
        k61Var.i(spannableStringBuilder, false, true);
        j2.addView(k61Var, g2i.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        k61 k61Var2 = new k61(wueVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) rf6.M0(2131749116, null));
        spannableStringBuilder2.setSpan(new fn2(2131232379, 0), 0, 1, 33);
        k61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(k61Var2, g2i.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        sy0[] sy0VarArr = new sy0[1];
        if (z) {
            ns0 ns0Var = new ns0(context, wueVar, (byte) 1);
            ns0Var.setGravity(17);
            bwe.X(ns0Var, ave.t6, wueVar);
            ns0Var.setText(" " + rf6.M0(2131749121, null) + " ");
            ns0Var.setTextSize(14.0f);
            j.addView(ns0Var, g2i.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            rg7 rg7Var = new rg7(str, i2, sy0VarArr, (byte) 9);
            aa6 a4 = nci.a(context, 14.0f, i7, false, wueVar);
            a4.setText(pm.I2(pm.S2(rf6.M0(2131749120, null), -1, 0, rg7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(wj5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, g2i.t(-1, -2, 17, 32, 8, 32, 12));
            u8i.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new d81(rg7Var, (byte) 2));
        } else {
            i2 = i;
        }
        sy0Var.Q = j;
        sy0Var.show();
        sy0VarArr[0] = sy0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                wue wueVar2 = wueVar;
                sy0 sy0Var2 = sy0Var;
                String[] strArr2 = strArr;
                switch (b) {
                    case 0:
                        pm.g(strArr2[0]);
                        new j41(sy0Var2.H, wueVar2).i(rf6.M0(2131748557, null)).j();
                        return;
                    default:
                        pm.g(strArr2[0]);
                        new j41(sy0Var2.H, wueVar2).i(rf6.M0(2131748557, null)).j();
                        return;
                }
            }
        });
        k61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r4;
                wue wueVar2 = wueVar;
                sy0 sy0Var2 = sy0Var;
                String[] strArr2 = strArr;
                switch (b) {
                    case 0:
                        pm.g(strArr2[0]);
                        new j41(sy0Var2.H, wueVar2).i(rf6.M0(2131748557, null)).j();
                        return;
                    default:
                        pm.g(strArr2[0]);
                        new j41(sy0Var2.H, wueVar2).i(rf6.M0(2131748557, null)).j();
                        return;
                }
            }
        });
        final cv cvVar = new cv(c2cVar, i2, strArr, frameLayout3, a3, sy0Var, wueVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                sy0 sy0Var2 = sy0.this;
                jy0 jy0Var = sy0Var2.c;
                wue wueVar2 = wueVar;
                wx5 I2 = wx5.I(jy0Var, wueVar2, frameLayout3);
                String M0 = rf6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(2131232118, M0, new zv0(strArr2, sy0Var2, wueVar2, (byte) 14), false);
                I2.b(2131232335, rf6.M0(2131750352, null), new p11(context, strArr2, (byte) 8), false);
                I2.m(2131232123, cvVar, rf6.M0(2131745551, null), z2, true);
                I2.c0();
            }
        });
        k61Var2.setOnClickListener(new bj(context, str, strArr, wueVar, sy0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new vh(sy0Var, wueVar, imageView2, cvVar, (byte) 7));
        }
    }

    @Override
    public final k45 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.l7));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.j6));
        hashSet.add(Integer.valueOf(ave.t9));
        hashSet.add(Integer.valueOf(ave.u9));
        hashSet.add(Integer.valueOf(ave.Rl));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.W6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        }
        this.simpleActionBar.setTitle(rf6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        woa a = this.simpleActionBar.E().a(10, 2131231253);
        this.w = a;
        a.setContentDescription(rf6.M0(2131754834, null));
        this.w.e(4, 2131232068, rf6.M0(2131748964, null));
        this.w.R(4, getMessagesController().w());
        c8 e = this.w.e(3, 2131232123, rf6.M0(2131751512, null));
        int i2 = ave.j7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        pgf pgfVar = new pgf(this, new d(this, (byte) 21), new ba1(this), new ba1(this));
        this.c = pgfVar;
        pgfVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        ca1 ca1Var = new ca1((byte) 0, context, this);
        this.n = ca1Var;
        this.fragmentView = ca1Var;
        zm4 zm4Var = new zm4(context, null);
        this.h = zm4Var;
        zm4Var.setViewType(8);
        bwe.h(ave.U6, null, this.h);
        this.h.x = false;
        this.a = new xp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        pgf pgfVar2 = this.c;
        l86 l86Var = new l86(1, false);
        this.b = l86Var;
        pgfVar2.setLayoutManager(l86Var);
        pgf pgfVar3 = this.c;
        if (rf6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        pgfVar3.setVerticalScrollbarPosition(i);
        vz6 vz6Var = new vz6(this.c, this.b);
        this.e = vz6Var;
        j35 j35Var = this.glassEngine;
        Objects.requireNonNull(j35Var);
        vz6Var.h = new uf0(j35Var, (byte) 28);
        this.n.addView(this.c, g2i.e(-1, -1, 3));
        this.n.addView(this.a, g2i.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, g2i.e(-1, 0, 48));
        this.c.setOnScrollListener(new da1(this, (byte) 0));
        boolean z = this.y;
        xp0 xp0Var = this.a;
        if (z) {
            xp0Var.c();
        } else {
            xp0Var.d();
        }
        ds4 ds4Var = new ds4(this.resourceProvider, context, false);
        this.f = ds4Var;
        ds4Var.c.setImageResource(2131231096);
        this.f.setContentDescription(rf6.M0(2131752577, null));
        this.f.setOnClickListener(new r91(this, (byte) 1));
        this.n.addView(this.f, ds4.b());
        ml3 ml3Var = new ml3(context);
        this.L = ml3Var;
        ml3Var.setPadding(pm.M(11.0f), pm.M(7.0f) + pm.M(14.0f), pm.M(11.0f), pm.M(7.0f) + pm.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new s91(this, (byte) 1));
        ml3 ml3Var2 = this.L;
        cn0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(u3h.o(this.resourceProvider));
        c.s(pm.M(24.0f));
        c.r(pm.M(7.0f));
        ml3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        ea1 ea1Var = new ea1(this, context, this, this.n, this.resourceProvider, (byte) 0);
        this.N = ea1Var;
        this.M.addView(ea1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, g2i.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new pz(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            ba1 ba1Var = new ba1(this);
            WeakHashMap weakHashMap = fqf.a;
            xpf.i(view2, ba1Var);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void f0(ArrayList arrayList, ha1 ha1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean m0 = m0(arrayList);
        ArrayList arrayList2 = this.K;
        if (m0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((fac) arrayList.get(i)).id));
            }
            xg2 xg2Var = ha1Var.e;
            if (xg2Var != null) {
                xg2Var.a(false, true);
            }
            v0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((fac) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        xg2 xg2Var2 = ha1Var.e;
        if (xg2Var2 != null) {
            xg2Var2.a(true, true);
        }
        v0();
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.c, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, ave.b6));
        ds4 ds4Var = this.f;
        if (ds4Var != null) {
            arrayList.add(new dwe(ds4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.I9));
            arrayList.add(new dwe(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.J9));
            arrayList.add(new dwe(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.K9));
        }
        return arrayList;
    }

    public final void i0() {
        this.f.setTranslationY(((-this.V) - this.T) - this.U);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final k45 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0() {
        pgf pgfVar = this.c;
        ut5 ut5Var = this.mSystemInsets;
        xh0.i(pgfVar, ut5Var.b, ut5Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(pm.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(pm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (xh0.h(this.mSystemInsets.b) - pm.M(14.0f)) - pm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    public final void k0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        xp0 xp0Var = this.a;
        if (xp0Var != null && !this.H) {
            xp0Var.c();
        }
        pgf pgfVar = this.c;
        if (pgfVar != null) {
            pgfVar.j3.O(true);
        }
        lee leeVar = new lee();
        leeVar.limit = i2;
        leeVar.peer = new TLObject();
        leeVar.filter = new TLObject();
        leeVar.q = "";
        leeVar.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(leeVar, new hg(this, (byte) 10), 2), this.classGuid);
    }

    public final void l0(boolean z) {
        xg2 xg2Var;
        this.simpleActionBar.L();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            pgf pgfVar = this.c;
            if (i < childCount) {
                View childAt = pgfVar.getChildAt(i);
                if ((childAt instanceof ha1) && (xg2Var = ((ha1) childAt).e) != null) {
                    xg2Var.a(false, z);
                }
                i++;
            } else {
                pgfVar.j3.O(true);
                return;
            }
        }
    }

    public final boolean m0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.K.contains(Integer.valueOf(((fac) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    public final void n0(defpackage.jxb r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la1.n0(jxb, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(bf bfVar, TLObject tLObject, HashSet hashSet, e2c e2cVar, boolean z, jxb jxbVar) {
        bfVar.dismiss();
        if (tLObject instanceof csd) {
            csd csdVar = (csd) tLObject;
            getMessagesController().o4(csdVar.users, false);
            getMessagesController().h4(csdVar.chats, false);
            if (csdVar.participants.isEmpty()) {
                showDialog(new r13(getParentActivity(), hashSet));
            } else {
                pei.g(getParentActivity(), this.currentAccount, e2cVar, z, csdVar.call, null);
            }
        } else if (jxbVar != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(jxbVar.text)) {
                showDialog(new r13(getParentActivity(), hashSet));
            } else {
                j41.b0(this).f0(jxbVar, false);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.M()) {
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
        gg7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        r7g r7gVar = this.R;
        if (r7gVar != null) {
            r7gVar.a();
            this.R = null;
        }
        ws7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        r7g r7gVar2 = new r7g(notificationCenter, this);
        r7gVar2.b(1);
        r7gVar2.b(ws7.v);
        r7gVar2.b(ws7.B2);
        r7gVar2.b(ws7.V);
        r7gVar2.b(ws7.x2);
        this.R = r7gVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = pm.M(72.0f);
        } else {
            i = 0;
        }
        this.S = i;
        if (this.s) {
            i2 = pm.M(64.0f);
        }
        this.T = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        r7g r7gVar = this.R;
        if (r7gVar != null) {
            r7gVar.a();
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
        t8d t8dVar = null;
        if (iArr.length > 0 && z) {
            if (i == 103) {
                pei.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            if (this.O != null) {
                t8dVar = getMessagesController().c2(this.O.id);
            }
            s8d s8dVar = this.O;
            if (i == 102) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i != 102 && (t8dVar == null || !t8dVar.video_calls_available)) {
                z3 = false;
            } else {
                z3 = true;
            }
            pei.m(s8dVar, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        pei.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        pgf pgfVar = this.c;
        if (pgfVar != null) {
            pgfVar.j3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            pgf pgfVar = this.c;
            if (pgfVar != null) {
                int childCount = pgfVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof ha1) {
                        ((ha1) childAt).d.w(0);
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0(bf bfVar, TLObject tLObject, HashSet hashSet, e2c e2cVar, boolean z, jxb jxbVar) {
        bfVar.dismiss();
        if (tLObject instanceof csd) {
            csd csdVar = (csd) tLObject;
            getMessagesController().o4(csdVar.users, false);
            getMessagesController().h4(csdVar.chats, false);
            if (csdVar.participants.isEmpty()) {
                showDialog(new r13(getParentActivity(), hashSet));
            } else {
                pei.g(getParentActivity(), this.currentAccount, e2cVar, z, csdVar.call, null);
            }
        } else if (jxbVar != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(jxbVar.text)) {
                showDialog(new r13(getParentActivity(), hashSet));
            } else {
                j41.b0(this).f0(jxbVar, false);
            }
        }
    }

    public final void q0(aff affVar, View view) {
        int i = affVar.d;
        if (i == 2) {
            s0(true);
            c41 J = j41.b0(this).J(2131623990, pm.X2(rf6.M0(2131749100, null)), rf6.M0(2131743298, null), 5000, true, new s91(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            r0(this);
        } else {
            Object obj = affVar.H;
            boolean z = obj instanceof ia1;
            int i2 = ws7.s;
            if (z) {
                ia1 ia1Var = (ia1) obj;
                ArrayList arrayList = ia1Var.c;
                if (this.simpleActionBar.M()) {
                    f0(arrayList, (ha1) view);
                } else if (ia1Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = ia1Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = ia1Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((s8d) obj2).id));
                    }
                    ?? tLObject = new TLObject();
                    tLObject.msg_id = ((fac) arrayList.get(0)).id;
                    bf bfVar = new bf(3, null, getParentActivity());
                    ?? tLMethod = new TLMethod();
                    tLMethod.call = tLObject;
                    tLMethod.limit = getMessagesController().r4.O3.f();
                    bfVar.setOnCancelListener(new u91(this, getConnectionsManager().sendRequest(tLMethod, new t91(this, bfVar, hashSet, tLObject, z2, (byte) 0)), (byte) 0));
                    bfVar.r(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", z77.E0((fac) arrayList.get(0)));
                    bundle.putInt("message_id", ((fac) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new wu1(bundle), this.r);
                }
            } else if (view instanceof ka1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((ka1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new wu1(bundle2), this.r);
            }
        }
    }

    public final void s0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        zhf userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        woa woaVar = this.w;
        if (woaVar != null) {
            woaVar.R(4, getMessagesController().w());
        }
        ws7.f(this.currentAccount).k(ws7.X5, new Object[0]);
    }

    public final void u0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        bf bfVar = alertDialog$Builder.a;
        if (z) {
            bfVar.V = rf6.M0(2131751512, null);
            bfVar.X = rf6.M0(2131751511, null);
        } else {
            bfVar.V = rf6.M0(2131751482, null);
            bfVar.X = rf6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        bh2 bh2Var = new bh2(getParentActivity(), 1);
        bh2Var.setBackground(ave.L0(false));
        bh2Var.e(rf6.M0(2131751481, null), "", false, false, false);
        if (rf6.a0) {
            i = pm.M(8.0f);
        } else {
            i = 0;
        }
        if (rf6.a0) {
            M = 0;
        } else {
            M = pm.M(8.0f);
        }
        bh2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(bh2Var, g2i.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        bh2Var.setOnClickListener(new nf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(rf6.M0(2131751521, null), new li(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, null);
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
            this.c.E0(0);
            return;
        }
        vz6 vz6Var = this.e;
        vz6Var.b = 1;
        vz6Var.d(0, 0, false, false);
    }

    public final void v0() {
        boolean z;
        boolean M = this.simpleActionBar.M();
        ArrayList arrayList = this.K;
        if (M) {
            z = true;
            if (arrayList.isEmpty()) {
                l0(true);
                return;
            }
        } else {
            poa poaVar = this.simpleActionBar;
            if (poaVar.e == null) {
                poaVar.B().c(2, 2131232123, pm.M(54.0f), rf6.M0(2131751521, null));
            }
            this.simpleActionBar.g0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    public la1() {
        this(null);
    }

    @Override
    public final void K() {
    }
}
