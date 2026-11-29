package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class g51 extends pcc implements kp7 {
    public String E;
    public TLRPC.InputDocument F;
    public boolean G;
    public String H;
    public String I;
    public long J;
    public boolean K;
    public boolean L;
    public f51 M;
    public hoa f;
    public c51 h;
    public b51 n;
    public qqb r;
    public e51 s;
    public e51 w;
    public TLRPC.Document y;
    public final z41 e = new z41(this, (byte) 1);
    public boolean x = true;

    public g51() {
        iu6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.z0;
        mediaDataController.p1();
        this.y = document;
        this.L = i0();
    }

    public static int d0(g51 g51Var) {
        return g51Var.classGuid;
    }

    public static int e0(g51 g51Var) {
        return g51Var.classGuid;
    }

    @Override
    public final void Z(ArrayList arrayList, ncc nccVar) {
        arrayList.add(ebc.k(this.h));
        arrayList.add(ebc.u(nd6.M0(2131752673, null)));
        arrayList.add(ebc.k(this.s));
        arrayList.add(ebc.k(this.w));
        if (this.x) {
            arrayList.add(ebc.f(nd6.M0(2131752669, null), nd6.M0(2131752668, null), 1));
        } else if (this.E != null) {
            String M0 = nd6.M0(2131752669, null);
            String str = this.E;
            ebc ebcVar = new ebc(3);
            ebcVar.d = 1;
            ebcVar.m = M0;
            ebcVar.H = str;
            arrayList.add(ebcVar);
        } else {
            String M02 = nd6.M0(2131752669, null);
            TLRPC.Document document = this.y;
            ebc ebcVar2 = new ebc(3);
            ebcVar2.d = 1;
            ebcVar2.m = M02;
            ebcVar2.H = document;
            arrayList.add(ebcVar2);
        }
        arrayList.add(ebc.C(nd6.M0(2131752672, null)));
        boolean i0 = i0();
        this.L = !i0;
        if (!i0) {
            arrayList.add(ebc.C(null));
            ebc e = ebc.e(2, nd6.M0(2131752670, null));
            e.s = true;
            arrayList.add(e);
        }
        ebc ebcVar3 = new ebc(8);
        ebcVar3.m = null;
        arrayList.add(ebcVar3);
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
        View[] viewPages;
        int i = ebcVar.d;
        if (i == 1) {
            fy3 fy3Var = new fy3(getResourceProvider(), getParentActivity(), true, true);
            fy3Var.y1 = new h11(this, view, (byte) 1);
            fy3Var.z1 = new z41(this, (byte) 0);
            for (View view2 : fy3Var.p1.getViewPages()) {
                if (view2 instanceof ux3) {
                    tx3 tx3Var = ((ux3) view2).c;
                    if (tx3Var.I == null) {
                        tx3Var.D(null);
                    }
                }
            }
            showDialog(fy3Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            hm.t1(this.s.d);
            hm.t1(this.w.d);
            this.x = true;
            this.n.c("", "");
            b51 b51Var = this.n;
            iu6 d0 = iu6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            this.y = document;
            b51Var.setSticker(document);
            z41 z41Var = this.e;
            hm.r(z41Var);
            hm.d3(z41Var, 5000L);
            g0(true);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        hm.V2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new cb2(context, this.currentAccount, this.y, getResourceProvider());
        c51 c51Var = new c51(this, context);
        this.h = c51Var;
        c51Var.setWillNotDraw(false);
        int L = hm.L(16.0f);
        b51 b51Var = this.n;
        c51 c51Var2 = this.h;
        Paint themedPaint = getThemedPaint("paintChatActionBackground");
        int i = brb.a;
        this.r = new qqb(b51Var, c51Var2, L, themedPaint);
        this.n.setBackground(new ColorDrawable(0));
        d51 d51Var = new d51(context, (byte) 0);
        d51Var.setScaleType(ImageView.ScaleType.MATRIX);
        d51Var.setImageDrawable(ap8.d(null, this.currentAccount, getUserConfig().e(), brb.I.o()));
        this.h.addView(d51Var, dve.e(-1, -1, 119));
        this.h.addView(this.n, dve.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        e51 e51Var = new e51(this, context, nd6.M0(2131752667, null), getMessagesController().m4.s2.f(), this.resourceProvider, (byte) 0);
        this.s = e51Var;
        e51Var.r = true;
        e51Var.setShowLimitOnFocus(true);
        e51 e51Var2 = this.s;
        int i2 = brb.d6;
        asb.h(i2, getResourceProvider(), e51Var2);
        this.s.setDivider(true);
        e51 e51Var3 = this.s;
        e51Var3.getClass();
        e51Var3.d(new l82(e51Var3, (byte) 1));
        e51 e51Var4 = new e51(this, context, nd6.M0(2131752671, null), getMessagesController().m4.t2.f(), this.resourceProvider, (byte) 1);
        this.w = e51Var4;
        e51Var4.setShowLimitOnFocus(true);
        asb.h(i2, getResourceProvider(), this.w);
        this.w.setDivider(true);
        e51 e51Var5 = this.w;
        e51Var5.getClass();
        e51Var5.d(new l82(e51Var5, (byte) 1));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.t1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 12));
        this.f = this.simpleActionBar.u(nd6.M0(2131745642, null));
        g0(false);
        this.a.addOnLayoutChangeListener(new ix0(this, (byte) 1));
        this.a.j(new y(this, (byte) 11));
        wa waVar = this.a;
        waVar.i3 = true;
        waVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        l0();
        new nz5(this.fragmentView, false, new zf2(this, (byte) 10));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.E0) {
            l0();
        }
    }

    public final void g0(boolean z) {
        if (this.f != null) {
            this.f.a(h0(), z);
            wa waVar = this.a;
            if (waVar != null && waVar.g3 != null && this.L != (!i0())) {
                wa waVar2 = this.a;
                if (waVar2 != null && waVar2.getChildCount() > 0) {
                    View view = null;
                    int i = Integer.MAX_VALUE;
                    int i2 = -1;
                    for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                        int S = RecyclerView.S(this.a.getChildAt(i3));
                        View childAt = this.a.getChildAt(i3);
                        if (S != -1 && childAt.getTop() < i) {
                            i = childAt.getTop();
                            i2 = S;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        this.c = i2;
                        int top = view.getTop();
                        this.d = top;
                        if (this.c == 0 && top > hm.L(88.0f)) {
                            this.d = hm.L(88.0f);
                        }
                        this.a.f3.g1(i2, view.getTop() - this.a.getPaddingTop());
                    }
                }
                this.a.g3.O(true);
                int i4 = this.c;
                if (i4 >= 0) {
                    wa waVar3 = this.a;
                    waVar3.f3.g1(i4, this.d - waVar3.getPaddingTop());
                }
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    public final boolean h0() {
        long j;
        TLRPC.Document document;
        String charSequence = this.s.getText().toString();
        String str = this.H;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (TextUtils.equals(charSequence, str)) {
            String charSequence2 = this.w.getText().toString();
            String str3 = this.I;
            if (str3 != null) {
                str2 = str3;
            }
            if (TextUtils.equals(charSequence2, str2)) {
                boolean z = this.x;
                if (!z && (document = this.y) != null) {
                    j = document.id;
                } else {
                    j = 0;
                }
                if (j == this.J) {
                    if (z || this.F == null) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean i0() {
        e51 e51Var = this.s;
        if (e51Var != null && this.w != null) {
            if (!TextUtils.isEmpty(e51Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        g51 g51Var;
        xx2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.M == null) {
            g51Var = this;
            f51 f51Var = new f51(g51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            g51Var.M = f51Var;
            f51Var.W3 = new jcd(g51Var, (byte) 14);
        } else {
            g51Var = this;
        }
        g51Var.M.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        g51Var.M.u1(1, false);
        f51 f51Var2 = g51Var.M;
        f51Var2.R3 = true;
        f51Var2.R0(new c(g51Var, (byte) 20));
        g51Var.M.a1();
        f51 f51Var3 = g51Var.M;
        f51Var3.s1 = null;
        if (g51Var.visibleDialog != null) {
            f51Var3.show();
        } else {
            g51Var.showDialog(f51Var3);
        }
    }

    public final void k0() {
        TLRPC.Document document;
        hoa hoaVar = this.f;
        if (hoaVar.y.f) {
            return;
        }
        hoaVar.b(true);
        TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
        TL_account.updateBusinessIntro updatebusinessintro = new TL_account.updateBusinessIntro();
        TLRPC.TL_inputDocument tL_inputDocument = null;
        if (!i0()) {
            updatebusinessintro.flags |= 1;
            TL_account.TL_inputBusinessIntro tL_inputBusinessIntro = new TL_account.TL_inputBusinessIntro();
            updatebusinessintro.intro = tL_inputBusinessIntro;
            tL_inputBusinessIntro.title = this.s.getText().toString();
            updatebusinessintro.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.F != null)) {
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro2 = updatebusinessintro.intro;
                tL_inputBusinessIntro2.flags |= 1;
                TLRPC.InputDocument inputDocument = this.F;
                if (inputDocument != null) {
                    tL_inputBusinessIntro2.sticker = inputDocument;
                } else {
                    ye7 messagesController = getMessagesController();
                    TLRPC.Document document2 = this.y;
                    messagesController.getClass();
                    if (document2 != null) {
                        tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_inputDocument.id = document2.id;
                        tL_inputDocument.access_hash = document2.access_hash;
                        byte[] bArr = document2.file_reference;
                        tL_inputDocument.file_reference = bArr;
                        if (bArr == null) {
                            tL_inputDocument.file_reference = new byte[0];
                        }
                    }
                    tL_inputBusinessIntro2.sticker = tL_inputDocument;
                }
            }
            if (Z1 != null) {
                Z1.flags2 |= 16;
                TL_account.TL_businessIntro tL_businessIntro = new TL_account.TL_businessIntro();
                Z1.business_intro = tL_businessIntro;
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro3 = updatebusinessintro.intro;
                tL_businessIntro.title = tL_inputBusinessIntro3.title;
                tL_businessIntro.description = tL_inputBusinessIntro3.description;
                if (!this.x && (document = this.y) != null) {
                    tL_businessIntro.flags |= 1;
                    tL_businessIntro.sticker = document;
                }
            }
        } else if (Z1 != null) {
            Z1.flags2 &= -17;
            Z1.business_intro = null;
        }
        getConnectionsManager().sendRequest(updatebusinessintro, new zf(this, (byte) 9));
        getMessagesStorage().l2(Z1, false);
    }

    public final void l0() {
        TLRPC.Document document;
        long j;
        boolean z;
        ncc nccVar;
        if (this.K) {
            return;
        }
        TLRPC.UserFull Z1 = getMessagesController().Z1(getUserConfig().e());
        if (Z1 == null) {
            getMessagesController().p3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = Z1.business_intro;
        e51 e51Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.H = str;
            e51Var.setText(str);
            e51 e51Var2 = this.w;
            String str2 = Z1.business_intro.description;
            this.I = str2;
            e51Var2.setText(str2);
            document = Z1.business_intro.sticker;
            this.y = document;
        } else {
            this.H = "";
            e51Var.setText("");
            e51 e51Var3 = this.w;
            this.I = "";
            e51Var3.setText("");
            document = null;
            this.F = null;
            this.y = null;
        }
        if (document == null) {
            j = 0;
        } else {
            j = document.id;
        }
        this.J = j;
        if (document == null) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        b51 b51Var = this.n;
        if (b51Var != null) {
            b51Var.c(this.s.getText().toString(), this.w.getText().toString());
            b51 b51Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                iu6 d0 = iu6.d0(this.currentAccount);
                TLRPC.Document document3 = d0.z0;
                d0.p1();
                document2 = document3;
            }
            b51Var2.setSticker(document2);
        }
        if (this.x) {
            z41 z41Var = this.e;
            hm.r(z41Var);
            hm.d3(z41Var, 5000L);
        }
        wa waVar = this.a;
        if (waVar != null && (nccVar = waVar.g3) != null) {
            nccVar.O(true);
        }
        this.K = true;
    }

    public final void m0() {
        if (!(this.h.getParent() instanceof View)) {
            return;
        }
        int top = ((View) this.h.getParent()).getTop();
        int measuredHeight = this.h.getMeasuredHeight() - hm.L(36.0f);
        float i = Utilities.i((top + measuredHeight) / measuredHeight, 1.0f, 0.65f);
        this.n.setScaleX(i);
        this.n.setScaleY(i);
        this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
        this.h.invalidate();
    }

    public final void n0() {
        b51 b51Var = this.n;
        if (b51Var != null && b51Var.isAttachedToWindow() && this.x) {
            b51 b51Var2 = this.n;
            iu6 d0 = iu6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            z41 z41Var = new z41(this, (byte) 2);
            if (document == null) {
                b51Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = b51Var2.G;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            b51Var2.n.getImageReceiver().h1 = new ab2(b51Var2, z41Var);
            gjb f = sq3.f(document, brb.cd, 1.0f, null);
            if (f != null) {
                b51Var2.n.q(ep5.b(document), cb2.a(document), f, document);
            } else {
                b51Var2.n.j(ep5.b(document), cb2.a(document), ep5.c(ad4.w(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            b51Var2.n.setOnClickListener(new tc1(b51Var2, document, (byte) 18));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (h0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = nd6.M0(2131743458, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131752666, null);
                alertDialog$Builder.j(nd6.M0(2131754177, null), new fe(this) {
                    public final g51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void v(ie ieVar2, int i) {
                        byte b = r2;
                        g51 g51Var = this.b;
                        switch (b) {
                            case 0:
                                g51Var.k0();
                                return;
                            default:
                                g51Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(nd6.M0(2131747275, null), new fe(this) {
                    public final g51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void v(ie ieVar2, int i) {
                        byte b = r2;
                        g51 g51Var = this.b;
                        switch (b) {
                            case 0:
                                g51Var.k0();
                                return;
                            default:
                                g51Var.finishFragment();
                                return;
                        }
                    }
                });
                showDialog(ieVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.E0);
        iu6.d0(this.currentAccount).D(0);
        iu6.d0(this.currentAccount).Y0(false, true, false, 0);
        iu6.d0(this.currentAccount).Y0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
