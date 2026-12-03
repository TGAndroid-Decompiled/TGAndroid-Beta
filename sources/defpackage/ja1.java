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
public final class ja1 extends e implements as7, fn6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public vl3 I;
    public FrameLayout J;
    public z91 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public hea O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public hp0 a;
    public w86 b;
    public qfc c;
    public View d;
    public e07 e;
    public ss4 f;
    public mn4 h;
    public x91 n;
    public boolean r;
    public boolean s;
    public ira w;
    public final ArrayList x;
    public boolean y;

    public ja1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void k0(e eVar) {
        eVar.presentFragment(new da1(zt2.k("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void m0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final stb stbVar, boolean z, final boolean z2) {
        String str2;
        int i2;
        final byte b;
        int i3 = wtb.h5;
        int v0 = wtb.v0(i3, stbVar);
        final ly0 ly0Var = new ly0(1, stbVar, context, false);
        ly0Var.o0(v0);
        ly0Var.H(v0);
        ly0Var.p0(i3);
        ly0Var.I(i3);
        final String[] strArr = {str};
        LinearLayout i4 = ep9.i(context, 1);
        i4.setPadding(0, 0, 0, pl.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i4.addView(frameLayout, sye.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232793);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, sye.e(-1, -1, 17));
        int M = pl.M(80.0f);
        int i5 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i5, stbVar));
        qub M2 = uub.M(i5);
        frameLayout2.setBackground(K);
        uub.j(frameLayout2, K, M2, null, stbVar);
        frameLayout.addView(frameLayout2, sye.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231250);
        int i6 = wtb.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView2, i6, stbVar, mode);
        int i7 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i7, stbVar), 1, -1);
        qub M3 = uub.M(i7);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M3, stbVar);
        if (z2) {
            frameLayout.addView(imageView2, sye.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i8 = wtb.G6;
        oa6 a = t6f.a(context, 20.0f, i8, true, stbVar);
        a.setText(qf6.M0(2131749218, null));
        a.setGravity(17);
        i4.addView(a, sye.t(-1, -2, 17, 32, 16, 32, 8));
        oa6 a2 = t6f.a(context, 14.0f, i8, false, stbVar);
        a2.setText(qf6.M0(2131749219, null));
        a2.setGravity(17);
        a2.setMaxWidth(gk5.a(a2.getText(), a2.getPaint()));
        i4.addView(a2, sye.t(-1, -2, 17, 32, 0, 32, 18));
        if (str.startsWith("https://")) {
            str2 = str.substring(8);
        } else {
            str2 = str;
        }
        final FrameLayout frameLayout3 = new FrameLayout(context);
        d5f.b(frameLayout3, 0.01f, 1.2f);
        int i9 = wtb.a7;
        fg0 Z = wtb.Z(wtb.v0(i9, stbVar), wtb.v(wtb.v0(i9, stbVar), wtb.v0(i7, stbVar)), 12, 12);
        qub M4 = uub.M(i9);
        qub p = uub.p(i9, i7);
        frameLayout3.setBackground(Z);
        uub.j(frameLayout3, Z, M4, p, stbVar);
        i4.addView(frameLayout3, sye.t(-1, -2, 7, 16, 0, 16, 0));
        oa6 a3 = t6f.a(context, 13.0f, i8, false, stbVar);
        a3.setPadding(pl.M(16.0f), pl.M(14.0f), 0, pl.M(14.0f));
        a3.setText(str2);
        frameLayout3.addView(a3, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(2131231250));
        imageView3.setContentDescription(qf6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        uub.s(imageView3, wtb.r5, stbVar, mode);
        frameLayout3.addView(imageView3, sye.e(40, 48, 21));
        LinearLayout i10 = ep9.i(context, 0);
        i4.addView(i10, sye.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        b61 b61Var = new b61(stbVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) qf6.M0(2131749226, null));
        spannableStringBuilder.setSpan(new no2(2131232112, 0), 0, 1, 33);
        b61Var.i(spannableStringBuilder, false, true);
        i10.addView(b61Var, sye.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        b61 b61Var2 = new b61(stbVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) qf6.M0(2131749220, null));
        spannableStringBuilder2.setSpan(new no2(2131232372, 0), 0, 1, 33);
        b61Var2.i(spannableStringBuilder2, false, true);
        i10.addView(b61Var2, sye.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        ly0[] ly0VarArr = new ly0[1];
        if (z) {
            aa1 aa1Var = new aa1(context, stbVar);
            aa1Var.setGravity(17);
            uub.X(aa1Var, wtb.z6, stbVar);
            aa1Var.setText(" " + qf6.M0(2131749225, null) + " ");
            aa1Var.setTextSize(14.0f);
            i4.addView(aa1Var, sye.t(190, -2, 1, 28, 12, 28, 8));
            i2 = i;
            fj7 fj7Var = new fj7(str, i2, ly0VarArr, (byte) 9);
            oa6 a4 = t6f.a(context, 14.0f, i8, false, stbVar);
            a4.setText(pl.F2(pl.P2(qf6.M0(2131749224, null), -1, 0, fj7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(gk5.a(a4.getText(), a4.getPaint()));
            i4.addView(a4, sye.t(-1, -2, 17, 32, 8, 32, 12));
            d5f.b(a4, 0.05f, 1.2f);
            b = 0;
            a4.setOnClickListener(new s91(fj7Var, (byte) 0));
        } else {
            i2 = i;
            b = 0;
        }
        ly0Var.N = i4;
        ly0Var.show();
        ly0VarArr[b] = ly0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                stb stbVar2 = stbVar;
                ly0 ly0Var2 = ly0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        pl.g(strArr2[0]);
                        new c41(ly0Var2.E, stbVar2).i(qf6.M0(2131748664, null)).j();
                        return;
                    default:
                        pl.g(strArr2[0]);
                        new c41(ly0Var2.E, stbVar2).i(qf6.M0(2131748664, null)).j();
                        return;
                }
            }
        });
        b61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b2 = b;
                stb stbVar2 = stbVar;
                ly0 ly0Var2 = ly0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        pl.g(strArr2[0]);
                        new c41(ly0Var2.E, stbVar2).i(qf6.M0(2131748664, null)).j();
                        return;
                    default:
                        pl.g(strArr2[0]);
                        new c41(ly0Var2.E, stbVar2).i(qf6.M0(2131748664, null)).j();
                        return;
                }
            }
        });
        final eu euVar = new eu(inputGroupCall, i2, strArr, frameLayout3, a3, ly0Var, stbVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ly0 ly0Var2 = ly0.this;
                cy0 cy0Var = ly0Var2.c;
                stb stbVar2 = stbVar;
                dy5 I = dy5.I(cy0Var, stbVar2, frameLayout3);
                String M0 = qf6.M0(2131751724, null);
                String[] strArr2 = strArr;
                I.b(2131232111, M0, new sv0(strArr2, ly0Var2, stbVar2, (byte) 14), false);
                I.b(2131232328, qf6.M0(2131750425, null), new y31(context, strArr2, (byte) 5), false);
                I.m(2131232116, euVar, qf6.M0(2131745735, null), z2, true);
                I.c0();
            }
        });
        b61Var2.setOnClickListener(new vh(context, str, strArr, stbVar, ly0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new kg(ly0Var, stbVar, imageView2, euVar, (byte) 7));
        }
    }

    @Override
    public final c35 A() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return true;
    }

    public final void a0(ArrayList arrayList, fa1 fa1Var) {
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
            ei2 ei2Var = fa1Var.e;
            if (ei2Var != null) {
                ei2Var.a(false, true);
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
        ei2 ei2Var2 = fa1Var.e;
        if (ei2Var2 != null) {
            ei2Var2.a(true, true);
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
        qfc qfcVar = this.c;
        gu5 gu5Var = this.mSystemInsets;
        dh0.i(qfcVar, gu5Var.b, gu5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(pl.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(pl.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (dh0.h(this.mSystemInsets.b) - pl.M(14.0f)) - pl.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        }
        this.simpleActionBar.setTitle(qf6.M0(2131752569, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 16));
        ira a = this.simpleActionBar.C().a(10, 2131231250);
        this.w = a;
        a.setContentDescription(qf6.M0(2131754834, null));
        this.w.e(4, 2131232061, qf6.M0(2131749068, null));
        this.w.Q(4, getMessagesController().w());
        a8 e = this.w.e(3, 2131232116, qf6.M0(2131751546, null));
        int i2 = wtb.p7;
        e.d(getThemedColor(i2), getThemedColor(i2));
        qfc qfcVar = new qfc(this, new c(this, (byte) 21), new w91(this), new w91(this));
        this.c = qfcVar;
        qfcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.y1();
        this.c.setSectionsDrawBackground(true);
        this.c.g3.r = false;
        x91 x91Var = new x91((byte) 0, context, this);
        this.n = x91Var;
        this.fragmentView = x91Var;
        mn4 mn4Var = new mn4(context, null);
        this.h = mn4Var;
        mn4Var.setViewType(8);
        uub.h(wtb.a7, null, this.h);
        this.h.x = false;
        this.a = new hp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        qfc qfcVar2 = this.c;
        w86 w86Var = new w86(1, false);
        this.b = w86Var;
        qfcVar2.setLayoutManager(w86Var);
        qfc qfcVar3 = this.c;
        if (qf6.a0) {
            i = 1;
        } else {
            i = 2;
        }
        qfcVar3.setVerticalScrollbarPosition(i);
        e07 e07Var = new e07(this.c, this.b);
        this.e = e07Var;
        f25 f25Var = this.glassEngine;
        Objects.requireNonNull(f25Var);
        e07Var.n = new bh0(f25Var, (byte) 26);
        this.n.addView(this.c, sye.e(-1, -1, 3));
        this.n.addView(this.a, sye.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, sye.e(-1, 0, 48));
        this.c.setOnScrollListener(new y91(this));
        boolean z = this.y;
        hp0 hp0Var = this.a;
        if (z) {
            hp0Var.c();
        } else {
            hp0Var.d();
        }
        ss4 ss4Var = new ss4(this.resourceProvider, context, false);
        this.f = ss4Var;
        ss4Var.c.setImageResource(2131231095);
        this.f.setContentDescription(qf6.M0(2131752607, null));
        this.f.setOnClickListener(new l91(this, (byte) 1));
        this.n.addView(this.f, ss4.b());
        vl3 vl3Var = new vl3(context);
        this.I = vl3Var;
        vl3Var.setPadding(pl.M(11.0f), pl.M(7.0f) + pl.M(14.0f), pl.M(11.0f), pl.M(7.0f) + pl.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new m91(this, (byte) 1));
        vl3 vl3Var2 = this.I;
        hm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(h0e.n(this.resourceProvider));
        c.s(pl.M(24.0f));
        c.r(pl.M(7.0f));
        vl3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        z91 z91Var = new z91(this, context, this, this.n, this.resourceProvider);
        this.K = z91Var;
        this.J.addView(z91Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, sye.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new ty(this, (byte) 4));
        if (this.s) {
            View view2 = this.fragmentView;
            w91 w91Var = new w91(this);
            WeakHashMap weakHashMap = knc.a;
            cnc.i(view2, w91Var);
        }
        return this.fragmentView;
    }

    public final void d0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        hp0 hp0Var = this.a;
        if (hp0Var != null && !this.E) {
            hp0Var.c();
        }
        qfc qfcVar = this.c;
        if (qfcVar != null) {
            qfcVar.g3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new gf(this, (byte) 10), 2), this.classGuid);
    }

    @Override
    public final void didReceivedNotification(int r18, int r19, java.lang.Object... r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja1.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e0(boolean z) {
        ei2 ei2Var;
        this.simpleActionBar.L();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            qfc qfcVar = this.c;
            if (i < childCount) {
                View childAt = qfcVar.getChildAt(i);
                if ((childAt instanceof fa1) && (ei2Var = ((fa1) childAt).e) != null) {
                    ei2Var.a(false, z);
                }
                i++;
            } else {
                qfcVar.g3.O(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja1.g0(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.c, 0, new Class[]{ve6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, wtb.h6));
        ss4 ss4Var = this.f;
        if (ss4Var != null) {
            arrayList.add(new wub(ss4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.O9));
            arrayList.add(new wub(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.P9));
            arrayList.add(new wub(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Q9));
        }
        return arrayList;
    }

    public final void h0(qd qdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        qdVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new h33(getParentActivity(), hashSet));
            } else {
                brc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new h33(getParentActivity(), hashSet));
            } else {
                c41.b0(this).g0(tL_error, false);
            }
        }
    }

    public final void i0(qd qdVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        qdVar.dismiss();
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            getMessagesController().k4(groupcall.users, false);
            getMessagesController().d4(groupcall.chats, false);
            if (groupcall.participants.isEmpty()) {
                showDialog(new h33(getParentActivity(), hashSet));
            } else {
                brc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
            }
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                showDialog(new h33(getParentActivity(), hashSet));
            } else {
                c41.b0(this).g0(tL_error, false);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final c35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(cec cecVar, View view) {
        int i = cecVar.d;
        if (i == 2) {
            l0(true);
            u31 J = c41.b0(this).J(2131623990, pl.U2(qf6.M0(2131749204, null)), qf6.M0(2131743524, null), 5000, true, new m91(this, (byte) 0));
            J.j = 5000;
            J.j();
        } else if (i == 1) {
            k0(this);
        } else {
            Object obj = cecVar.H;
            boolean z = obj instanceof ga1;
            int i2 = es7.s;
            if (z) {
                ga1 ga1Var = (ga1) obj;
                ArrayList arrayList = ga1Var.c;
                if (this.simpleActionBar.M()) {
                    a0(arrayList, (fa1) view);
                } else if (ga1Var.a != 0 && !arrayList.isEmpty()) {
                    boolean z2 = ga1Var.e;
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = ga1Var.b;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
                    qd qdVar = new qd(3, null, getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = getMessagesController().n4.G3.f();
                    qdVar.setOnCancelListener(new o91(this, getConnectionsManager().sendRequest(getgroupcall, new n91(this, qdVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), (byte) 0));
                    qdVar.q(600L);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", u87.B0((TLRPC.Message) arrayList.get(0)));
                    bundle.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
                    getNotificationCenter().k(i2, new Object[0]);
                    presentFragment(new cw1(bundle), this.r);
                }
            } else if (view instanceof ia1) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("chat_id", ((ia1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new cw1(bundle2), this.r);
            }
        }
    }

    public final void l0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        ygc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.g3.O(true);
        ira iraVar = this.w;
        if (iraVar != null) {
            iraVar.Q(4, getMessagesController().w());
        }
        es7.f(this.currentAccount).k(es7.R5, new Object[0]);
    }

    public final void n0(boolean z) {
        int i;
        int M;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        qd qdVar = alertDialog$Builder.a;
        if (z) {
            qdVar.S = qf6.M0(2131751546, null);
            qdVar.U = qf6.M0(2131751545, null);
        } else {
            qdVar.S = qf6.M0(2131751516, null);
            qdVar.U = qf6.M0(2131751456, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ji2 ji2Var = new ji2(getParentActivity(), 1);
        ji2Var.setBackground(wtb.L0(false));
        ji2Var.e(qf6.M0(2131751515, null), "", false, false, false);
        if (qf6.a0) {
            i = pl.M(8.0f);
        } else {
            i = 0;
        }
        if (qf6.a0) {
            M = 0;
        } else {
            M = pl.M(8.0f);
        }
        ji2Var.setPadding(i, 0, M, 0);
        frameLayout.addView(ji2Var, sye.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ji2Var.setOnClickListener(new le(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(qf6.M0(2131751555, null), new jh(this, z, zArr, (byte) 2));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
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
        boolean M = this.simpleActionBar.M();
        ArrayList arrayList = this.H;
        if (M) {
            z = true;
            if (arrayList.isEmpty()) {
                e0(true);
                return;
            }
        } else {
            bra braVar = this.simpleActionBar;
            if (braVar.e == null) {
                braVar.z().c(2, 2131232116, pl.M(54.0f), qf6.M0(2131751555, null));
            }
            this.simpleActionBar.f0();
            z = false;
        }
        this.simpleActionBar.Y(arrayList.size(), z);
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
        ah7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        hea heaVar = this.O;
        if (heaVar != null) {
            heaVar.a();
            this.O = null;
        }
        es7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        hea heaVar2 = new hea(notificationCenter, this);
        heaVar2.b(1);
        heaVar2.b(es7.v);
        heaVar2.b(es7.z2);
        heaVar2.b(es7.T);
        heaVar2.b(es7.v2);
        this.O = heaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        if (this.s) {
            i = pl.M(72.0f);
        } else {
            i = 0;
        }
        this.P = i;
        if (this.s) {
            i2 = pl.M(64.0f);
        }
        this.Q = i2;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        hea heaVar = this.O;
        if (heaVar != null) {
            heaVar.a();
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
                brc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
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
            brc.m(user, z2, z3, getParentActivity(), null, getAccountInstance());
            return;
        }
        brc.h(getParentActivity(), null, i);
    }

    @Override
    public final void onResume() {
        super.onResume();
        qfc qfcVar = this.c;
        if (qfcVar != null) {
            qfcVar.g3.O(true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            qfc qfcVar = this.c;
            if (qfcVar != null) {
                int childCount = qfcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof fa1) {
                        ((fa1) childAt).d.z(0);
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
        e07 e07Var = this.e;
        e07Var.b = 1;
        e07Var.o(0, 0, false, false);
    }

    public ja1() {
        this(null);
    }

    @Override
    public final void H() {
    }
}
