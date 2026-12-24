package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBusinessIntro;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class g71 extends uuc implements f38 {
    public String H;
    public TLRPC.InputDocument I;
    public boolean J;
    public String K;
    public String L;
    public long M;
    public boolean N;
    public boolean O;
    public f71 P;
    public y4b f;
    public c71 h;
    public b71 n;
    public oca r;
    public e71 s;
    public e71 w;
    public TLRPC.Document y;
    public final z61 e = new z61(this, (byte) 1);
    public boolean x = true;

    public g71() {
        x57 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.C0;
        mediaDataController.q1();
        this.y = document;
        this.O = p0();
    }

    public static int k0(g71 g71Var) {
        return g71Var.classGuid;
    }

    public static int l0(g71 g71Var) {
        return g71Var.classGuid;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        cn.Z2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new de2(context, this.currentAccount, this.y, getResourceProvider());
        c71 c71Var = new c71(this, context);
        this.h = c71Var;
        c71Var.setWillNotDraw(false);
        this.r = l8c.f0(cn.M(16.0f), this.n, this.h, getResourceProvider());
        d71 d71Var = new d71(context, (byte) 0);
        d71Var.setScaleType(ImageView.ScaleType.MATRIX);
        d71Var.setImageDrawable(s39.d(null, this.currentAccount, getUserConfig().e(), l8c.I.o()));
        this.h.addView(d71Var, mgf.e(-1, -1, 119));
        this.h.addView(this.n, mgf.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        e71 e71Var = new e71(this, context, xo6.M0(2131752661, null), getMessagesController().r4.z2.f(), this.resourceProvider, (byte) 0);
        this.s = e71Var;
        e71Var.r = true;
        e71Var.setShowLimitOnFocus(true);
        e71 e71Var2 = this.s;
        int i = l8c.X5;
        n9c.h(i, getResourceProvider(), e71Var2);
        this.s.setDivider(true);
        e71 e71Var3 = this.s;
        e71Var3.getClass();
        e71Var3.d(new eb2(e71Var3, (byte) 1));
        e71 e71Var4 = new e71(this, context, xo6.M0(2131752665, null), getMessagesController().r4.A2.f(), this.resourceProvider, (byte) 1);
        this.w = e71Var4;
        e71Var4.setShowLimitOnFocus(true);
        n9c.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        e71 e71Var5 = this.w;
        e71Var5.getClass();
        e71Var5.d(new eb2(e71Var5, (byte) 1));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 13));
        this.f = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        n0(false);
        this.a.addOnLayoutChangeListener(new ez0(this, (byte) 1));
        this.a.l(new x(this, (byte) 11));
        za zaVar = this.a;
        zaVar.l3 = true;
        zaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        s0();
        new sa6(this.fragmentView, false, new hj2(this, (byte) 9));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.G0) {
            s0();
        }
    }

    @Override
    public final void g0(ArrayList arrayList, suc sucVar) {
        arrayList.add(htc.k(this.h));
        arrayList.add(htc.v(xo6.M0(2131752667, null)));
        arrayList.add(htc.k(this.s));
        arrayList.add(htc.k(this.w));
        if (this.x) {
            arrayList.add(htc.f(xo6.M0(2131752663, null), xo6.M0(2131752662, null), 1));
        } else if (this.H != null) {
            String M0 = xo6.M0(2131752663, null);
            String str = this.H;
            htc htcVar = new htc(3);
            htcVar.d = 1;
            htcVar.m = M0;
            htcVar.H = str;
            arrayList.add(htcVar);
        } else {
            String M02 = xo6.M0(2131752663, null);
            TLRPC.Document document = this.y;
            htc htcVar2 = new htc(3);
            htcVar2.d = 1;
            htcVar2.m = M02;
            htcVar2.H = document;
            arrayList.add(htcVar2);
        }
        arrayList.add(htc.E(xo6.M0(2131752666, null)));
        boolean p0 = p0();
        this.O = !p0;
        if (!p0) {
            arrayList.add(htc.E(null));
            htc e = htc.e(2, xo6.M0(2131752664, null));
            e.s = true;
            arrayList.add(e);
        }
        htc htcVar3 = new htc(8);
        htcVar3.m = null;
        arrayList.add(htcVar3);
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return xo6.M0(2131752668, null);
    }

    @Override
    public final void i0(htc htcVar, View view) {
        View[] viewPages;
        int i = htcVar.d;
        if (i == 1) {
            d44 d44Var = new d44(getResourceProvider(), getParentActivity(), true, true);
            d44Var.x1 = new g31(this, view, (byte) 1);
            d44Var.y1 = new z61(this, (byte) 0);
            for (View view2 : d44Var.o1.getViewPages()) {
                if (view2 instanceof s34) {
                    r34 r34Var = ((s34) view2).c;
                    if (r34Var.L == null) {
                        r34Var.D(null);
                    }
                }
            }
            showDialog(d44Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            cn.x1(this.s.d);
            cn.x1(this.w.d);
            this.x = true;
            this.n.c("", "");
            b71 b71Var = this.n;
            x57 e0 = x57.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            this.y = document;
            b71Var.setSticker(document);
            z61 z61Var = this.e;
            cn.r(z61Var);
            cn.h3(z61Var, 5000L);
            n0(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(boolean z) {
        if (this.f != null) {
            this.f.a(o0(), z);
            za zaVar = this.a;
            if (zaVar != null && zaVar.j3 != null && this.O != (!p0())) {
                za zaVar2 = this.a;
                if (zaVar2 != null && zaVar2.getChildCount() > 0) {
                    View view = null;
                    int i = Integer.MAX_VALUE;
                    int i2 = -1;
                    for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                        int U = RecyclerView.U(this.a.getChildAt(i3));
                        View childAt = this.a.getChildAt(i3);
                        if (U != -1 && childAt.getTop() < i) {
                            i = childAt.getTop();
                            i2 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        this.c = i2;
                        int top = view.getTop();
                        this.d = top;
                        if (this.c == 0 && top > cn.M(88.0f)) {
                            this.d = cn.M(88.0f);
                        }
                        this.a.i3.g1(i2, view.getTop() - this.a.getPaddingTop());
                    }
                }
                this.a.j3.O(true);
                int i4 = this.c;
                if (i4 >= 0) {
                    za zaVar3 = this.a;
                    zaVar3.i3.g1(i4, this.d - zaVar3.getPaddingTop());
                }
            }
        }
    }

    public final boolean o0() {
        long j;
        TLRPC.Document document;
        String charSequence = this.s.getText().toString();
        String str = this.K;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (TextUtils.equals(charSequence, str)) {
            String charSequence2 = this.w.getText().toString();
            String str3 = this.L;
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
                if (j == this.M) {
                    if (z || this.I == null) {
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

    @Override
    public final boolean onBackPressed(boolean z) {
        if (o0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = xo6.M0(2131743281, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131752660, null);
                alertDialog$Builder.j(xo6.M0(2131754169, null), new we(this) {
                    public final g71 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void y(ef efVar2, int i) {
                        byte b = r2;
                        g71 g71Var = this.b;
                        switch (b) {
                            case 0:
                                g71Var.r0();
                                return;
                            default:
                                g71Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(xo6.M0(2131747142, null), new we(this) {
                    public final g71 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void y(ef efVar2, int i) {
                        byte b = r2;
                        g71 g71Var = this.b;
                        switch (b) {
                            case 0:
                                g71Var.r0();
                                return;
                            default:
                                g71Var.finishFragment();
                                return;
                        }
                    }
                });
                showDialog(efVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.G0);
        x57.e0(this.currentAccount).E(0);
        x57.e0(this.currentAccount).Z0(false, true, false, 0);
        x57.e0(this.currentAccount).Z0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.G0);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        e71 e71Var = this.s;
        if (e71Var != null && this.w != null) {
            if (!TextUtils.isEmpty(e71Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void q0() {
        g71 g71Var;
        p13.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.P == null) {
            g71Var = this;
            f71 f71Var = new f71(g71Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            g71Var.P = f71Var;
            f71Var.g3 = new fxd(g71Var, (byte) 13);
        } else {
            g71Var = this;
        }
        g71Var.P.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        g71Var.P.X0(1, false);
        f71 f71Var2 = g71Var.P;
        f71Var2.b3 = true;
        f71Var2.a0(new c(g71Var, (byte) 20));
        g71Var.P.u0();
        f71 f71Var3 = g71Var.P;
        f71Var3.C0 = null;
        if (g71Var.visibleDialog != null) {
            f71Var3.show();
        } else {
            g71Var.showDialog(f71Var3);
        }
    }

    public final void r0() {
        TLRPC.Document document;
        y4b y4bVar = this.f;
        if (y4bVar.y.f) {
            return;
        }
        y4bVar.b(true);
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        TLMethod_account_updateBusinessIntro tLMethod_account_updateBusinessIntro = new TLMethod_account_updateBusinessIntro();
        TLRPC.TL_inputDocument tL_inputDocument = null;
        if (!p0()) {
            TL_account.TL_inputBusinessIntro tL_inputBusinessIntro = new TL_account.TL_inputBusinessIntro();
            tLMethod_account_updateBusinessIntro.intro = tL_inputBusinessIntro;
            tL_inputBusinessIntro.title = this.s.getText().toString();
            tLMethod_account_updateBusinessIntro.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.I != null)) {
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro2 = tLMethod_account_updateBusinessIntro.intro;
                tL_inputBusinessIntro2.flags |= 1;
                TLRPC.InputDocument inputDocument = this.I;
                if (inputDocument != null) {
                    tL_inputBusinessIntro2.sticker = inputDocument;
                } else {
                    pq7 messagesController = getMessagesController();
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
            if (b2 != null) {
                b2.flags2 |= 16;
                TL_account.TL_businessIntro tL_businessIntro = new TL_account.TL_businessIntro();
                b2.business_intro = tL_businessIntro;
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro3 = tLMethod_account_updateBusinessIntro.intro;
                tL_businessIntro.title = tL_inputBusinessIntro3.title;
                tL_businessIntro.description = tL_inputBusinessIntro3.description;
                if (!this.x && (document = this.y) != null) {
                    tL_businessIntro.flags |= 1;
                    tL_businessIntro.sticker = document;
                }
            }
        } else if (b2 != null) {
            b2.flags2 &= -17;
            b2.business_intro = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessIntro, new ug(this, (byte) 9));
        getMessagesStorage().p2(b2, false);
    }

    public final void s0() {
        TLRPC.Document document;
        long j;
        boolean z;
        suc sucVar;
        if (this.N) {
            return;
        }
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        if (b2 == null) {
            getMessagesController().s3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = b2.business_intro;
        e71 e71Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.K = str;
            e71Var.setText(str);
            e71 e71Var2 = this.w;
            String str2 = b2.business_intro.description;
            this.L = str2;
            e71Var2.setText(str2);
            document = b2.business_intro.sticker;
            this.y = document;
        } else {
            this.K = "";
            e71Var.setText("");
            e71 e71Var3 = this.w;
            this.L = "";
            e71Var3.setText("");
            document = null;
            this.I = null;
            this.y = null;
        }
        if (document == null) {
            j = 0;
        } else {
            j = document.id;
        }
        this.M = j;
        if (document == null) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        b71 b71Var = this.n;
        if (b71Var != null) {
            b71Var.c(this.s.getText().toString(), this.w.getText().toString());
            b71 b71Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                x57 e0 = x57.e0(this.currentAccount);
                TLRPC.Document document3 = e0.C0;
                e0.q1();
                document2 = document3;
            }
            b71Var2.setSticker(document2);
        }
        if (this.x) {
            z61 z61Var = this.e;
            cn.r(z61Var);
            cn.h3(z61Var, 5000L);
        }
        za zaVar = this.a;
        if (zaVar != null && (sucVar = zaVar.j3) != null) {
            sucVar.O(true);
        }
        this.N = true;
    }

    public final void t0() {
        if (!(this.h.getParent() instanceof View)) {
            return;
        }
        int top = ((View) this.h.getParent()).getTop();
        int measuredHeight = this.h.getMeasuredHeight() - cn.M(36.0f);
        float i = Utilities.i((top + measuredHeight) / measuredHeight, 1.0f, 0.65f);
        this.n.setScaleX(i);
        this.n.setScaleY(i);
        this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
        this.h.invalidate();
    }

    public final void u0() {
        b71 b71Var = this.n;
        if (b71Var != null && b71Var.isAttachedToWindow() && this.x) {
            b71 b71Var2 = this.n;
            x57 e0 = x57.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            z61 z61Var = new z61(this, (byte) 2);
            if (document == null) {
                b71Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = b71Var2.J;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            b71Var2.n.getImageReceiver().k1 = new be2(b71Var2, z61Var);
            q0c f = hw3.f(document, l8c.Wc, 1.0f, null);
            if (f != null) {
                b71Var2.n.q(xz5.b(document), de2.a(document), f, document);
            } else {
                b71Var2.n.j(xz5.b(document), de2.a(document), xz5.c(ok4.y(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            b71Var2.n.setOnClickListener(new ve1(b71Var2, document, (byte) 18));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
