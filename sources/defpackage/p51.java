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
public final class p51 extends dic implements zu7 {
    public String E;
    public TLRPC.InputDocument F;
    public boolean G;
    public String H;
    public String I;
    public long J;
    public boolean K;
    public boolean L;
    public o51 M;
    public aua f;
    public l51 h;
    public k51 n;
    public h2a r;
    public n51 s;
    public n51 w;
    public TLRPC.Document y;
    public final i51 e = new i51(this, (byte) 1);
    public boolean x = true;

    public p51() {
        dy6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.z0;
        mediaDataController.p1();
        this.y = document;
        this.L = i0();
    }

    public static int d0(p51 p51Var) {
        return p51Var.classGuid;
    }

    public static int e0(p51 p51Var) {
        return p51Var.classGuid;
    }

    @Override
    public final void Z(ArrayList arrayList, bic bicVar) {
        arrayList.add(sgc.k(this.h));
        arrayList.add(sgc.v(kh6.M0(2131752698, null)));
        arrayList.add(sgc.k(this.s));
        arrayList.add(sgc.k(this.w));
        if (this.x) {
            arrayList.add(sgc.f(kh6.M0(2131752694, null), kh6.M0(2131752693, null), 1));
        } else if (this.E != null) {
            String M0 = kh6.M0(2131752694, null);
            String str = this.E;
            sgc sgcVar = new sgc(3);
            sgcVar.d = 1;
            sgcVar.m = M0;
            sgcVar.H = str;
            arrayList.add(sgcVar);
        } else {
            String M02 = kh6.M0(2131752694, null);
            TLRPC.Document document = this.y;
            sgc sgcVar2 = new sgc(3);
            sgcVar2.d = 1;
            sgcVar2.m = M02;
            sgcVar2.H = document;
            arrayList.add(sgcVar2);
        }
        arrayList.add(sgc.D(kh6.M0(2131752697, null)));
        boolean i0 = i0();
        this.L = !i0;
        if (!i0) {
            arrayList.add(sgc.D(null));
            sgc e = sgc.e(2, kh6.M0(2131752695, null));
            e.s = true;
            arrayList.add(e);
        }
        sgc sgcVar3 = new sgc(8);
        sgcVar3.m = null;
        arrayList.add(sgcVar3);
    }

    @Override
    public final void b0(sgc sgcVar, View view) {
        View[] viewPages;
        int i = sgcVar.d;
        if (i == 1) {
            mz3 mz3Var = new mz3(getResourceProvider(), getParentActivity(), true, true);
            mz3Var.u1 = new q11(this, view, (byte) 1);
            mz3Var.v1 = new i51(this, (byte) 0);
            for (View view2 : mz3Var.l1.getViewPages()) {
                if (view2 instanceof bz3) {
                    az3 az3Var = ((bz3) view2).c;
                    if (az3Var.I == null) {
                        az3Var.D(null);
                    }
                }
            }
            showDialog(mz3Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            bm.w1(this.s.d);
            bm.w1(this.w.d);
            this.x = true;
            this.n.c("", "");
            k51 k51Var = this.n;
            dy6 d0 = dy6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            this.y = document;
            k51Var.setSticker(document);
            i51 i51Var = this.e;
            bm.r(i51Var);
            bm.g3(i51Var, 5000L);
            g0(true);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        bm.Y2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new xb2(context, this.currentAccount, this.y, getResourceProvider());
        l51 l51Var = new l51(this, context);
        this.h = l51Var;
        l51Var.setWillNotDraw(false);
        int M = bm.M(16.0f);
        k51 k51Var = this.n;
        l51 l51Var2 = this.h;
        Paint themedPaint = getThemedPaint("paintChatActionBackground");
        int i = nwb.a;
        this.r = new h2a(k51Var, l51Var2, M, themedPaint);
        this.n.setBackground(new ColorDrawable(0));
        m51 m51Var = new m51(context, (byte) 0);
        m51Var.setScaleType(ImageView.ScaleType.MATRIX);
        m51Var.setImageDrawable(pu8.d(null, this.currentAccount, getUserConfig().e(), nwb.I.o()));
        this.h.addView(m51Var, k1f.e(-1, -1, 119));
        this.h.addView(this.n, k1f.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        n51 n51Var = new n51(this, context, kh6.M0(2131752692, null), getMessagesController().n4.v2.f(), this.resourceProvider, (byte) 0);
        this.s = n51Var;
        n51Var.r = true;
        n51Var.setShowLimitOnFocus(true);
        n51 n51Var2 = this.s;
        int i2 = nwb.d6;
        lxb.h(i2, getResourceProvider(), n51Var2);
        this.s.setDivider(true);
        n51 n51Var3 = this.s;
        n51Var3.getClass();
        g92 g92Var = new g92(n51Var3, (byte) 1);
        kw3 kw3Var = n51Var3.d;
        kw3Var.setImeOptions(6);
        kw3Var.setOnEditorActionListener(new gz1(g92Var, (byte) 2));
        n51 n51Var4 = new n51(this, context, kh6.M0(2131752696, null), getMessagesController().n4.w2.f(), this.resourceProvider, (byte) 1);
        this.w = n51Var4;
        n51Var4.setShowLimitOnFocus(true);
        lxb.h(i2, getResourceProvider(), this.w);
        this.w.setDivider(true);
        n51 n51Var5 = this.w;
        n51Var5.getClass();
        g92 g92Var2 = new g92(n51Var5, (byte) 1);
        kw3 kw3Var2 = n51Var5.d;
        kw3Var2.setImeOptions(6);
        kw3Var2.setOnEditorActionListener(new gz1(g92Var2, (byte) 2));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.h3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 12));
        this.f = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        g0(false);
        this.a.addOnLayoutChangeListener(new rx0(this, (byte) 1));
        this.a.j(new y(this, (byte) 10));
        za zaVar = this.a;
        zaVar.j3 = true;
        zaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        l0();
        new h36(this.fragmentView, false, new sg2(this, (byte) 10));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.G0) {
            l0();
        }
    }

    public final void g0(boolean z) {
        if (this.f != null) {
            this.f.a(h0(), z);
            za zaVar = this.a;
            if (zaVar != null && zaVar.h3 != null && this.L != (!i0())) {
                za zaVar2 = this.a;
                if (zaVar2 != null && zaVar2.getChildCount() > 0) {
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
                        if (this.c == 0 && top > bm.M(88.0f)) {
                            this.d = bm.M(88.0f);
                        }
                        this.a.g3.g1(i2, view.getTop() - this.a.getPaddingTop());
                    }
                }
                this.a.h3.O(true);
                int i4 = this.c;
                if (i4 >= 0) {
                    za zaVar3 = this.a;
                    zaVar3.g3.g1(i4, this.d - zaVar3.getPaddingTop());
                }
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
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
        n51 n51Var = this.s;
        if (n51Var != null && this.w != null) {
            if (!TextUtils.isEmpty(n51Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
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
        p51 p51Var;
        yy2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.M == null) {
            p51Var = this;
            o51 o51Var = new o51(p51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            p51Var.M = o51Var;
            o51Var.d3 = new oo6(p51Var);
        } else {
            p51Var = this;
        }
        p51Var.M.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        p51Var.M.X0(1, false);
        o51 o51Var2 = p51Var.M;
        o51Var2.Y2 = true;
        o51Var2.b0(new c(p51Var, (byte) 20));
        p51Var.M.v0();
        o51 o51Var3 = p51Var.M;
        o51Var3.z0 = null;
        if (p51Var.visibleDialog != null) {
            o51Var3.show();
        } else {
            p51Var.showDialog(o51Var3);
        }
    }

    public final void k0() {
        TLRPC.Document document;
        aua auaVar = this.f;
        if (auaVar.y.f) {
            return;
        }
        auaVar.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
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
                    xi7 messagesController = getMessagesController();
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
            if (Y1 != null) {
                Y1.flags2 |= 16;
                TL_account.TL_businessIntro tL_businessIntro = new TL_account.TL_businessIntro();
                Y1.business_intro = tL_businessIntro;
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro3 = updatebusinessintro.intro;
                tL_businessIntro.title = tL_inputBusinessIntro3.title;
                tL_businessIntro.description = tL_inputBusinessIntro3.description;
                if (!this.x && (document = this.y) != null) {
                    tL_businessIntro.flags |= 1;
                    tL_businessIntro.sticker = document;
                }
            }
        } else if (Y1 != null) {
            Y1.flags2 &= -17;
            Y1.business_intro = null;
        }
        getConnectionsManager().sendRequest(updatebusinessintro, new tf(this, (byte) 9));
        getMessagesStorage().m2(Y1, false);
    }

    public final void l0() {
        TLRPC.Document document;
        long j;
        boolean z;
        bic bicVar;
        if (this.K) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = Y1.business_intro;
        n51 n51Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.H = str;
            n51Var.setText(str);
            n51 n51Var2 = this.w;
            String str2 = Y1.business_intro.description;
            this.I = str2;
            n51Var2.setText(str2);
            document = Y1.business_intro.sticker;
            this.y = document;
        } else {
            this.H = "";
            n51Var.setText("");
            n51 n51Var3 = this.w;
            this.I = "";
            n51Var3.setText("");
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
        k51 k51Var = this.n;
        if (k51Var != null) {
            k51Var.c(this.s.getText().toString(), this.w.getText().toString());
            k51 k51Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                dy6 d0 = dy6.d0(this.currentAccount);
                TLRPC.Document document3 = d0.z0;
                d0.p1();
                document2 = document3;
            }
            k51Var2.setSticker(document2);
        }
        if (this.x) {
            i51 i51Var = this.e;
            bm.r(i51Var);
            bm.g3(i51Var, 5000L);
        }
        za zaVar = this.a;
        if (zaVar != null && (bicVar = zaVar.h3) != null) {
            bicVar.O(true);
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
        k51 k51Var = this.n;
        if (k51Var != null && k51Var.isAttachedToWindow() && this.x) {
            k51 k51Var2 = this.n;
            dy6 d0 = dy6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            i51 i51Var = new i51(this, (byte) 2);
            if (document == null) {
                k51Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = k51Var2.G;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            k51Var2.n.getImageReceiver().h1 = new vb2(k51Var2, i51Var);
            tob f = vr3.f(document, nwb.cd, 1.0f, null);
            if (f != null) {
                k51Var2.n.q(ws5.b(document), xb2.a(document), f, document);
            } else {
                k51Var2.n.j(ws5.b(document), xb2.a(document), ws5.c(hf4.x(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            k51Var2.n.setOnClickListener(new cd1(k51Var2, document, (byte) 18));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (h0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = kh6.M0(2131743423, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131752691, null);
                alertDialog$Builder.j(kh6.M0(2131754201, null), new vd(this) {
                    public final p51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void m(de deVar2, int i) {
                        byte b = r2;
                        p51 p51Var = this.b;
                        switch (b) {
                            case 0:
                                p51Var.k0();
                                return;
                            default:
                                p51Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(kh6.M0(2131747246, null), new vd(this) {
                    public final p51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void m(de deVar2, int i) {
                        byte b = r2;
                        p51 p51Var = this.b;
                        switch (b) {
                            case 0:
                                p51Var.k0();
                                return;
                            default:
                                p51Var.finishFragment();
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
        getNotificationCenter().b(this, dv7.G0);
        dy6.d0(this.currentAccount).D(0);
        dy6.d0(this.currentAccount).Y0(false, true, false, 0);
        dy6.d0(this.currentAccount).Y0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
