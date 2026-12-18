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
public final class nb1 extends e implements r18, hv6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public ep3 L;
    public FrameLayout M;
    public db1 N;
    public TLRPC.User O;
    public TLRPC.Chat P;
    public Long Q;
    public zpa R;
    public int S;
    public int T;
    public float U;
    public int V;
    public iq0 a;
    public ug6 b;
    public qsc c;
    public View d;
    public f87 e;
    public sx4 f;
    public js4 h;
    public bb1 n;
    public boolean r;
    public boolean s;
    public g3b w;
    public final ArrayList x;
    public boolean y;

    public nb1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void r0(e eVar) {
        eVar.presentFragment(new hb1(xv2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void t0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final f6c f6cVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        final byte b;
        int i3 = j6c.b5;
        int u0 = j6c.u0(i3, f6cVar);
        final jz0 jz0Var = new jz0(1, f6cVar, context, false);
        jz0Var.n0(u0);
        jz0Var.E(u0);
        jz0Var.o0(i3);
        jz0Var.G(i3);
        final String[] strArr = {str};
        LinearLayout k = le9.k(context, 1);
        k.setPadding(0, 0, 0, cm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        k.addView(frameLayout, zdf.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232804);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, zdf.e(-1, -1, 17));
        int M = cm.M(80.0f);
        int i4 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.u0(i4, f6cVar));
        i7c M2 = m7c.M(i4);
        frameLayout2.setBackground(H);
        m7c.j(frameLayout2, H, M2, null, f6cVar);
        frameLayout.addView(frameLayout2, zdf.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231252);
        int i5 = j6c.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView2, i5, f6cVar, mode);
        int i6 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i6, f6cVar), 1, -1);
        i7c M3 = m7c.M(i6);
        imageView2.setBackground(c0);
        m7c.j(imageView2, c0, null, M3, f6cVar);
        if (z2) {
            frameLayout.addView(imageView2, zdf.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = j6c.A6;
        mi6 a = ymf.a(context, 20.0f, i7, true, f6cVar);
        a.setText(on6.M0(2131749157, null));
        a.setGravity(17);
        k.addView(a, zdf.t(-1, -2, 17, 32, 16, 32, 8));
        mi6 a2 = ymf.a(context, 14.0f, i7, false, f6cVar);
        a2.setText(on6.M0(2131749158, null));
        a2.setGravity(17);
        a2.setMaxWidth(pr5.a(a2.getText(), a2.getPaint()));
        k.addView(a2, zdf.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        nkf.b(frameLayout3, 0.01f, 1.2f);
        int i8 = j6c.U6;
        w2a W = j6c.W(j6c.u0(i8, f6cVar), j6c.s(j6c.u0(i8, f6cVar), j6c.u0(i6, f6cVar)), 12, 12);
        i7c M4 = m7c.M(i8);
        i7c p = m7c.p(i8, i6);
        frameLayout3.setBackground(W);
        m7c.j(frameLayout3, W, M4, p, f6cVar);
        k.addView(frameLayout3, zdf.t(-1, -2, 7, 16, 0, 16, 0));
        mi6 a3 = ymf.a(context, 13.0f, i7, false, f6cVar);
        a3.setPadding(cm.M(16.0f), cm.M(14.0f), 0, cm.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231252));
        imageView3.setContentDescription(on6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        m7c.s(imageView3, j6c.l5, f6cVar, mode);
        frameLayout3.addView(imageView3, zdf.e(40, 48, 21));
        LinearLayout k2 = le9.k(context, 0);
        k.addView(k2, zdf.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        f71 f71Var = new f71(f6cVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) on6.M0(2131749165, null));
        spannableStringBuilder.setSpan(new mq2(2131232118, 0), 0, 1, 33);
        f71Var.i(spannableStringBuilder, false, true);
        k2.addView(f71Var, zdf.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        f71 f71Var2 = new f71(f6cVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) on6.M0(2131749159, null));
        spannableStringBuilder2.setSpan(new mq2(2131232378, 0), 0, 1, 33);
        f71Var2.i(spannableStringBuilder2, false, true);
        k2.addView(f71Var2, zdf.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        jz0[] jz0VarArr = new jz0[1];
        if (z) {
            eb1 eb1Var = new eb1(context, f6cVar);
            eb1Var.setGravity(17);
            m7c.X(eb1Var, j6c.t6, f6cVar);
            eb1Var.setText(" " + on6.M0(2131749164, null) + " ");
            eb1Var.setTextSize(14.0f);
            k.addView(eb1Var, zdf.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            ir7 ir7Var = new ir7(str, i2, jz0VarArr, (byte) 9);
            mi6 a4 = ymf.a(context, 14.0f, i7, false, f6cVar);
            a4.setText(cm.G2(cm.Q2(on6.M0(2131749163, null), -1, 0, ir7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(pr5.a(a4.getText(), a4.getPaint()));
            k.addView(a4, zdf.t(-1, -2, 17, 32, 8, 32, 12));
            nkf.b(a4, 0.05f, 1.2f);
            b = 1;
            a4.setOnClickListener(new o91(ir7Var, (byte) 1));
        } else {
            i2 = i;
            b = 1;
        }
        jz0Var.Q = k;
        jz0Var.show();
        jz0VarArr[0] = jz0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = r4;
                f6c f6cVar2 = f6cVar;
                jz0 jz0Var2 = jz0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        cm.g(strArr2[0]);
                        new d51(jz0Var2.H, f6cVar2).i(on6.M0(2131748603, null)).j();
                        return;
                    default:
                        cm.g(strArr2[0]);
                        new d51(jz0Var2.H, f6cVar2).i(on6.M0(2131748603, null)).j();
                        return;
                }
            }
        });
        f71Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                f6c f6cVar2 = f6cVar;
                jz0 jz0Var2 = jz0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        cm.g(strArr2[0]);
                        new d51(jz0Var2.H, f6cVar2).i(on6.M0(2131748603, null)).j();
                        return;
                    default:
                        cm.g(strArr2[0]);
                        new d51(jz0Var2.H, f6cVar2).i(on6.M0(2131748603, null)).j();
                        return;
                }
            }
        });
        final ru ruVar = new ru(inputGroupCall, i2, strArr, frameLayout3, a3, jz0Var, f6cVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                jz0 jz0Var2 = jz0.this;
                az0 az0Var = jz0Var2.c;
                f6c f6cVar2 = f6cVar;
                y56 I = y56.I(az0Var, f6cVar2, frameLayout3);
                String M0 = on6.M0(2131751726, null);
                String[] strArr2 = strArr;
                I.b(2131232117, M0, new lx0(strArr2, jz0Var2, f6cVar2, (byte) 13), false);
                I.b(2131232334, on6.M0(2131750399, null), new m21(context, strArr2, (byte) 7), false);
                I.m(2131232122, ruVar, on6.M0(2131745626, null), z2, true);
                I.c0();
            }
        });
        f71Var2.setOnClickListener(new ii(context, str, strArr, f6cVar, jz0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new xg(jz0Var, f6cVar, imageView2, ruVar, (byte) 7));
        }
    }

    @Override
    public final ca5 E() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.l7));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.j6));
        hashSet.add(Integer.valueOf(j6c.t9));
        hashSet.add(Integer.valueOf(j6c.u9));
        hashSet.add(Integer.valueOf(j6c.Rl));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.W6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new af0(false));
        }
        this.simpleActionBar.setTitle(on6.M0(2131752571, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        g3b a = this.simpleActionBar.C().a(10, 2131231252);
        this.w = a;
        a.setContentDescription(on6.M0(2131754834, null));
        this.w.e(4, 2131232067, on6.M0(2131749007, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, 2131232122, on6.M0(2131751548, null));
        int i2 = j6c.j7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        qsc qscVar = new qsc(this, new c(this, (byte) 21), new ab1(this), new ab1(this));
        this.c = qscVar;
        qscVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.y1();
        this.c.setSectionsDrawBackground(true);
        this.c.k3.r = false;
        bb1 bb1Var = new bb1((byte) 0, context, this);
        this.n = bb1Var;
        this.fragmentView = bb1Var;
        js4 js4Var = new js4(context, null);
        this.h = js4Var;
        js4Var.setViewType(8);
        m7c.h(j6c.U6, null, this.h);
        this.h.x = false;
        this.a = new iq0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        qsc qscVar2 = this.c;
        ug6 ug6Var = new ug6(1, false);
        this.b = ug6Var;
        qscVar2.setLayoutManager(ug6Var);
        qsc qscVar3 = this.c;
        if (on6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        qscVar3.setVerticalScrollbarPosition(i);
        f87 f87Var = new f87(this.c, this.b);
        this.e = f87Var;
        b95 b95Var = this.glassEngine;
        Objects.requireNonNull(b95Var);
        f87Var.h = new xh0(b95Var, (byte) 26);
        this.n.addView(this.c, zdf.e(-1, -1, 3));
        this.n.addView(this.a, zdf.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, zdf.e(-1, 0, 48));
        this.c.setOnScrollListener(new cb1(this));
        boolean z = this.y;
        iq0 iq0Var = this.a;
        if (z) {
            iq0Var.c();
        } else {
            iq0Var.d();
        }
        sx4 sx4Var = new sx4(this.resourceProvider, context, false);
        this.f = sx4Var;
        sx4Var.c.setImageResource(2131231095);
        this.f.setContentDescription(on6.M0(2131752609, null));
        this.f.setOnClickListener(new qa1(this, (byte) 1));
        this.n.addView(this.f, sx4.b());
        ep3 ep3Var = new ep3(context);
        this.L = ep3Var;
        ep3Var.setPadding(cm.M(11.0f), cm.M(7.0f) + cm.M(14.0f), cm.M(11.0f), cm.M(7.0f) + cm.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new ra1(this, (byte) 1));
        ep3 ep3Var2 = this.L;
        hn0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(pfe.n(this.resourceProvider));
        c.s(cm.M(24.0f));
        c.r(cm.M(7.0f));
        ep3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        db1 db1Var = new db1(this, context, this, this.n, this.resourceProvider);
        this.N = db1Var;
        this.M.addView(db1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, zdf.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new iz(this, (byte) 4));
        if (this.s) {
            View view2 = this.fragmentView;
            ab1 ab1Var = new ab1(this);
            WeakHashMap weakHashMap = c2d.a;
            u1d.i(view2, ab1Var);
        }
        return this.fragmentView;
    }

    @Override
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.c, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, j6c.b6));
        sx4 sx4Var = this.f;
        if (sx4Var != null) {
            arrayList.add(new o7c(sx4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.I9));
            arrayList.add(new o7c(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.J9));
            arrayList.add(new o7c(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.K9));
        }
        return arrayList;
    }

    public final void h0(ArrayList arrayList, jb1 jb1Var) {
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
            ck2 ck2Var = jb1Var.e;
            if (ck2Var != null) {
                ck2Var.a(false, true);
            }
            v0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        ck2 ck2Var2 = jb1Var.e;
        if (ck2Var2 != null) {
            ck2Var2.a(true, true);
        }
        v0();
    }

    public final void i0() {
        this.f.setTranslationY(((-this.V) - this.T) - this.U);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        qsc qscVar = this.c;
        u16 u16Var = this.mSystemInsets;
        zh0.i(qscVar, u16Var.b, u16Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(cm.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(cm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (zh0.h(this.mSystemInsets.b) - cm.M(14.0f)) - cm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    @Override
    public final ca5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        iq0 iq0Var = this.a;
        if (iq0Var != null && !this.H) {
            iq0Var.c();
        }
        qsc qscVar = this.c;
        if (qscVar != null) {
            qscVar.k3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new uf(this, (byte) 10), 2), this.classGuid);
    }

    public final void l0(boolean z) {
        ck2 ck2Var;
        this.simpleActionBar.J();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            qsc qscVar = this.c;
            if (i < childCount) {
                View childAt = qscVar.getChildAt(i);
                if ((childAt instanceof jb1) && (ck2Var = ((jb1) childAt).e) != null) {
                    ck2Var.a(false, z);
                }
                i++;
            } else {
                qscVar.k3.O(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb1.n0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(ee eeVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        eeVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new g53(getParentActivity(), hashSet));
            } else {
                u5d.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new g53(getParentActivity(), hashSet));
            } else {
                d51.b0(this).g0(tL_error, false);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.simpleActionBar.K()) {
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
        ep7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        zpa zpaVar = this.R;
        if (zpaVar != null) {
            zpaVar.a();
            this.R = null;
        }
        v18 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zpa zpaVar2 = new zpa(notificationCenter, this);
        zpaVar2.c(1);
        zpaVar2.c(v18.v);
        zpaVar2.c(v18.B2);
        zpaVar2.c(v18.V);
        zpaVar2.c(v18.x2);
        this.R = zpaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = cm.M(72.0f);
        } else {
            i = 0;
        }
        this.S = i;
        if (this.s) {
            i2 = cm.M(64.0f);
        }
        this.T = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        zpa zpaVar = this.R;
        if (zpaVar != null) {
            zpaVar.a();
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
                u5d.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                return;
            }
            if (this.O != null) {
                userFull = getMessagesController().Y1(this.O.id);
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
            u5d.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        u5d.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        qsc qscVar = this.c;
        if (qscVar != null) {
            qscVar.k3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            qsc qscVar = this.c;
            if (qscVar != null) {
                int childCount = qscVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof jb1) {
                        ((jb1) childAt).d.y(0);
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void p0(ee eeVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        eeVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new g53(getParentActivity(), hashSet));
            } else {
                u5d.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new g53(getParentActivity(), hashSet));
            } else {
                d51.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void q0(zqc zqcVar, View view) {
        int i = zqcVar.d;
        if (i == 2) {
            s0(true);
            w41 J = d51.b0(this).J(2131623990, cm.V2(on6.M0(2131749143, null)), on6.M0(2131743407, null), 5000, true, new ra1(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            r0(this);
        } else {
            Object obj = zqcVar.H;
            boolean z = obj instanceof kb1;
            int i2 = v18.s;
            if (z) {
                kb1 kb1Var = (kb1) obj;
                ArrayList arrayList = kb1Var.c;
                if (this.simpleActionBar.K()) {
                    h0(arrayList, (jb1) view);
                } else if (kb1Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = kb1Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = kb1Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    ee eeVar = new ee(3, null, getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = getMessagesController().q4.G3.f();
                    eeVar.setOnCancelListener(new ta1(this, getConnectionsManager().sendRequest(getgroupcall, new sa1(this, eeVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), (byte) 0));
                    eeVar.r(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", ug7.B0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new zw1(bundle), this.r);
                }
            } else if (view instanceof mb1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((mb1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new zw1(bundle2), this.r);
            }
        }
    }

    public final void s0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        ztc userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.k3.O(true);
        g3b g3bVar = this.w;
        if (g3bVar != null) {
            g3bVar.Q(4, getMessagesController().w());
        }
        v18.f(this.currentAccount).k(v18.T5, new Object[0]);
    }

    public final void u0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ee eeVar = alertDialog$Builder.a;
        if (z) {
            eeVar.V = on6.M0(2131751548, null);
            eeVar.X = on6.M0(2131751547, null);
        } else {
            eeVar.V = on6.M0(2131751518, null);
            eeVar.X = on6.M0(2131751458, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        gk2 gk2Var = new gk2(getParentActivity(), 1);
        gk2Var.setBackground(j6c.K0(false));
        gk2Var.e(on6.M0(2131751517, null), "", false, false, false);
        if (on6.a0) {
            i = cm.M(8.0f);
        } else {
            i = 0;
        }
        if (on6.a0) {
            M = 0;
        } else {
            M = cm.M(8.0f);
        }
        gk2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(gk2Var, zdf.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        gk2Var.setOnClickListener(new ye(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(on6.M0(2131751557, null), new wh(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, null);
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

    public final void v0() {
        boolean z;
        boolean K = this.simpleActionBar.K();
        ArrayList arrayList = this.K;
        if (K) {
            z = true;
            if (arrayList.isEmpty()) {
                l0(true);
                return;
            }
        } else {
            z2b z2bVar = this.simpleActionBar;
            if (z2bVar.e == null) {
                z2bVar.z().c(2, 2131232122, cm.M(54.0f), on6.M0(2131751557, null));
            }
            this.simpleActionBar.e0();
            z = false;
        }
        this.simpleActionBar.X(arrayList.size(), z);
    }

    @Override
    public final void x() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        f87 f87Var = this.e;
        f87Var.b = 1;
        f87Var.d(0, 0, false, false);
    }

    public nb1() {
        this(null);
    }

    @Override
    public final void J() {
    }
}
