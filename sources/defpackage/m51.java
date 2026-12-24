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
public final class m51 extends lmc implements tw7 {
    public String E;
    public TLRPC.InputDocument F;
    public boolean G;
    public String H;
    public String I;
    public long J;
    public boolean K;
    public boolean L;
    public l51 M;
    public gxa f;
    public i51 h;
    public h51 n;
    public e5a r;
    public k51 s;
    public k51 w;
    public TLRPC.Document y;
    public final f51 e = new f51(this, (byte) 1);
    public boolean x = true;

    public m51() {
        uz6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.z0;
        mediaDataController.q1();
        this.y = document;
        this.L = i0();
    }

    public static int d0(m51 m51Var) {
        return m51Var.classGuid;
    }

    public static int e0(m51 m51Var) {
        return m51Var.classGuid;
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        arrayList.add(ykc.k(this.h));
        arrayList.add(ykc.v(wi6.M0(2131752699, null)));
        arrayList.add(ykc.k(this.s));
        arrayList.add(ykc.k(this.w));
        if (this.x) {
            arrayList.add(ykc.f(wi6.M0(2131752695, null), wi6.M0(2131752694, null), 1));
        } else if (this.E != null) {
            String M0 = wi6.M0(2131752695, null);
            String str = this.E;
            ykc ykcVar = new ykc(3);
            ykcVar.d = 1;
            ykcVar.m = M0;
            ykcVar.H = str;
            arrayList.add(ykcVar);
        } else {
            String M02 = wi6.M0(2131752695, null);
            TLRPC.Document document = this.y;
            ykc ykcVar2 = new ykc(3);
            ykcVar2.d = 1;
            ykcVar2.m = M02;
            ykcVar2.H = document;
            arrayList.add(ykcVar2);
        }
        arrayList.add(ykc.E(wi6.M0(2131752698, null)));
        boolean i0 = i0();
        this.L = !i0;
        if (!i0) {
            arrayList.add(ykc.E(null));
            ykc e = ykc.e(2, wi6.M0(2131752696, null));
            e.s = true;
            arrayList.add(e);
        }
        ykc ykcVar3 = new ykc(8);
        ykcVar3.m = null;
        arrayList.add(ykcVar3);
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131752700, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        View[] viewPages;
        int i = ykcVar.d;
        if (i == 1) {
            b04 b04Var = new b04(getResourceProvider(), getParentActivity(), true, true);
            b04Var.u1 = new n11(this, view, (byte) 1);
            b04Var.v1 = new f51(this, (byte) 0);
            for (View view2 : b04Var.l1.getViewPages()) {
                if (view2 instanceof qz3) {
                    pz3 pz3Var = ((qz3) view2).c;
                    if (pz3Var.I == null) {
                        pz3Var.D(null);
                    }
                }
            }
            showDialog(b04Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            bm.x1(this.s.d);
            bm.x1(this.w.d);
            this.x = true;
            this.n.c("", "");
            h51 h51Var = this.n;
            uz6 e0 = uz6.e0(this.currentAccount);
            TLRPC.Document document = e0.z0;
            e0.q1();
            this.y = document;
            h51Var.setSticker(document);
            f51 f51Var = this.e;
            bm.r(f51Var);
            bm.h3(f51Var, 5000L);
            g0(true);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        bm.Z2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new yb2(context, this.currentAccount, this.y, getResourceProvider());
        i51 i51Var = new i51(this, context);
        this.h = i51Var;
        i51Var.setWillNotDraw(false);
        this.r = p0c.f0(bm.M(16.0f), this.n, this.h, getResourceProvider());
        j51 j51Var = new j51(context, (byte) 0);
        j51Var.setScaleType(ImageView.ScaleType.MATRIX);
        j51Var.setImageDrawable(cx8.d(null, this.currentAccount, getUserConfig().e(), p0c.I.o()));
        this.h.addView(j51Var, o6f.e(-1, -1, 119));
        this.h.addView(this.n, o6f.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        k51 k51Var = new k51(this, context, wi6.M0(2131752693, null), getMessagesController().n4.z2.f(), this.resourceProvider, (byte) 0);
        this.s = k51Var;
        k51Var.r = true;
        k51Var.setShowLimitOnFocus(true);
        k51 k51Var2 = this.s;
        int i = p0c.X5;
        r1c.h(i, getResourceProvider(), k51Var2);
        this.s.setDivider(true);
        k51 k51Var3 = this.s;
        k51Var3.getClass();
        k51Var3.d(new z82(k51Var3, (byte) 1));
        k51 k51Var4 = new k51(this, context, wi6.M0(2131752697, null), getMessagesController().n4.A2.f(), this.resourceProvider, (byte) 1);
        this.w = k51Var4;
        k51Var4.setShowLimitOnFocus(true);
        r1c.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        k51 k51Var5 = this.w;
        k51Var5.getClass();
        k51Var5.d(new z82(k51Var5, (byte) 1));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 13));
        this.f = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        g0(false);
        this.a.addOnLayoutChangeListener(new nx0(this, (byte) 1));
        this.a.l(new y(this, (byte) 10));
        za zaVar = this.a;
        zaVar.i3 = true;
        zaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        l0();
        new r46(this.fragmentView, false, new ah2(this, (byte) 10));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.G0) {
            l0();
        }
    }

    public final void g0(boolean z) {
        if (this.f != null) {
            this.f.a(h0(), z);
            za zaVar = this.a;
            if (zaVar != null && zaVar.g3 != null && this.L != (!i0())) {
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
                        if (this.c == 0 && top > bm.M(88.0f)) {
                            this.d = bm.M(88.0f);
                        }
                        this.a.f3.g1(i2, view.getTop() - this.a.getPaddingTop());
                    }
                }
                this.a.g3.O(true);
                int i4 = this.c;
                if (i4 >= 0) {
                    za zaVar3 = this.a;
                    zaVar3.f3.g1(i4, this.d - zaVar3.getPaddingTop());
                }
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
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
        k51 k51Var = this.s;
        if (k51Var != null && this.w != null) {
            if (!TextUtils.isEmpty(k51Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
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
        m51 m51Var;
        fz2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.M == null) {
            m51Var = this;
            l51 l51Var = new l51(m51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            m51Var.M = l51Var;
            l51Var.d3 = new mnd(m51Var, (byte) 13);
        } else {
            m51Var = this;
        }
        m51Var.M.p1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        m51Var.M.X0(1, false);
        l51 l51Var2 = m51Var.M;
        l51Var2.Y2 = true;
        l51Var2.a0(new c(m51Var, (byte) 20));
        m51Var.M.v0();
        l51 l51Var3 = m51Var.M;
        l51Var3.z0 = null;
        if (m51Var.visibleDialog != null) {
            l51Var3.show();
        } else {
            m51Var.showDialog(l51Var3);
        }
    }

    public final void k0() {
        TLRPC.Document document;
        gxa gxaVar = this.f;
        if (gxaVar.y.f) {
            return;
        }
        gxaVar.b(true);
        TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
        TLMethod_account_updateBusinessIntro tLMethod_account_updateBusinessIntro = new TLMethod_account_updateBusinessIntro();
        TLRPC.TL_inputDocument tL_inputDocument = null;
        if (!i0()) {
            TL_account.TL_inputBusinessIntro tL_inputBusinessIntro = new TL_account.TL_inputBusinessIntro();
            tLMethod_account_updateBusinessIntro.intro = tL_inputBusinessIntro;
            tL_inputBusinessIntro.title = this.s.getText().toString();
            tLMethod_account_updateBusinessIntro.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.F != null)) {
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro2 = tLMethod_account_updateBusinessIntro.intro;
                tL_inputBusinessIntro2.flags |= 1;
                TLRPC.InputDocument inputDocument = this.F;
                if (inputDocument != null) {
                    tL_inputBusinessIntro2.sticker = inputDocument;
                } else {
                    pk7 messagesController = getMessagesController();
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
            if (a2 != null) {
                a2.flags2 |= 16;
                TL_account.TL_businessIntro tL_businessIntro = new TL_account.TL_businessIntro();
                a2.business_intro = tL_businessIntro;
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro3 = tLMethod_account_updateBusinessIntro.intro;
                tL_businessIntro.title = tL_inputBusinessIntro3.title;
                tL_businessIntro.description = tL_inputBusinessIntro3.description;
                if (!this.x && (document = this.y) != null) {
                    tL_businessIntro.flags |= 1;
                    tL_businessIntro.sticker = document;
                }
            }
        } else if (a2 != null) {
            a2.flags2 &= -17;
            a2.business_intro = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessIntro, new tf(this, (byte) 9));
        getMessagesStorage().p2(a2, false);
    }

    public final void l0() {
        TLRPC.Document document;
        long j;
        boolean z;
        jmc jmcVar;
        if (this.K) {
            return;
        }
        TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
        if (a2 == null) {
            getMessagesController().q3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = a2.business_intro;
        k51 k51Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.H = str;
            k51Var.setText(str);
            k51 k51Var2 = this.w;
            String str2 = a2.business_intro.description;
            this.I = str2;
            k51Var2.setText(str2);
            document = a2.business_intro.sticker;
            this.y = document;
        } else {
            this.H = "";
            k51Var.setText("");
            k51 k51Var3 = this.w;
            this.I = "";
            k51Var3.setText("");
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
        h51 h51Var = this.n;
        if (h51Var != null) {
            h51Var.c(this.s.getText().toString(), this.w.getText().toString());
            h51 h51Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                uz6 e0 = uz6.e0(this.currentAccount);
                TLRPC.Document document3 = e0.z0;
                e0.q1();
                document2 = document3;
            }
            h51Var2.setSticker(document2);
        }
        if (this.x) {
            f51 f51Var = this.e;
            bm.r(f51Var);
            bm.h3(f51Var, 5000L);
        }
        za zaVar = this.a;
        if (zaVar != null && (jmcVar = zaVar.g3) != null) {
            jmcVar.O(true);
        }
        this.K = true;
    }

    public final void m0() {
        if (!(this.h.getParent() instanceof View)) {
            return;
        }
        int top = ((View) this.h.getParent()).getTop();
        int measuredHeight = this.h.getMeasuredHeight() - bm.M(36.0f);
        float i = Utilities.i((top + measuredHeight) / measuredHeight, 1.0f, 0.65f);
        this.n.setScaleX(i);
        this.n.setScaleY(i);
        this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
        this.h.invalidate();
    }

    public final void n0() {
        h51 h51Var = this.n;
        if (h51Var != null && h51Var.isAttachedToWindow() && this.x) {
            h51 h51Var2 = this.n;
            uz6 e0 = uz6.e0(this.currentAccount);
            TLRPC.Document document = e0.z0;
            e0.q1();
            f51 f51Var = new f51(this, (byte) 2);
            if (document == null) {
                h51Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = h51Var2.G;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            h51Var2.n.getImageReceiver().h1 = new wb2(h51Var2, f51Var);
            tsb f = os3.f(document, p0c.Wc, 1.0f, null);
            if (f != null) {
                h51Var2.n.q(gu5.b(document), yb2.a(document), f, document);
            } else {
                h51Var2.n.j(gu5.b(document), yb2.a(document), gu5.c(uf4.y(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            h51Var2.n.setOnClickListener(new cd1(h51Var2, document, (byte) 18));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (h0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = wi6.M0(2131743312, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131752692, null);
                alertDialog$Builder.j(wi6.M0(2131754201, null), new vd(this) {
                    public final m51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(de deVar2, int i) {
                        byte b = r2;
                        m51 m51Var = this.b;
                        switch (b) {
                            case 0:
                                m51Var.k0();
                                return;
                            default:
                                m51Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(wi6.M0(2131747173, null), new vd(this) {
                    public final m51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(de deVar2, int i) {
                        byte b = r2;
                        m51 m51Var = this.b;
                        switch (b) {
                            case 0:
                                m51Var.k0();
                                return;
                            default:
                                m51Var.finishFragment();
                                return;
                        }
                    }
                });
                showDialog(deVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.G0);
        uz6.e0(this.currentAccount).E(0);
        uz6.e0(this.currentAccount).Z0(false, true, false, 0);
        uz6.e0(this.currentAccount).Z0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
