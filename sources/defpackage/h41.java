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
public final class h41 extends ldc implements hq7 {
    public String E;
    public TLRPC.InputDocument F;
    public boolean G;
    public String H;
    public String I;
    public long J;
    public boolean K;
    public boolean L;
    public g41 M;
    public fpa f;
    public d41 h;
    public c41 n;
    public by9 r;
    public f41 s;
    public f41 w;
    public TLRPC.Document y;
    public final a41 e = new a41(this, (byte) 1);
    public boolean x = true;

    public h41() {
        qu6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.z0;
        mediaDataController.p1();
        this.y = document;
        this.L = h0();
    }

    public static int c0(h41 h41Var) {
        return h41Var.classGuid;
    }

    public static int d0(h41 h41Var) {
        return h41Var.classGuid;
    }

    @Override
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        arrayList.add(acc.k(this.h));
        arrayList.add(acc.u(xd6.M0(2131752697, null)));
        arrayList.add(acc.k(this.s));
        arrayList.add(acc.k(this.w));
        if (this.x) {
            arrayList.add(acc.f(xd6.M0(2131752693, null), xd6.M0(2131752692, null), 1));
        } else if (this.E != null) {
            String M0 = xd6.M0(2131752693, null);
            String str = this.E;
            acc accVar = new acc(3);
            accVar.d = 1;
            accVar.m = M0;
            accVar.H = str;
            arrayList.add(accVar);
        } else {
            String M02 = xd6.M0(2131752693, null);
            TLRPC.Document document = this.y;
            acc accVar2 = new acc(3);
            accVar2.d = 1;
            accVar2.m = M02;
            accVar2.H = document;
            arrayList.add(accVar2);
        }
        arrayList.add(acc.C(xd6.M0(2131752696, null)));
        boolean h0 = h0();
        this.L = !h0;
        if (!h0) {
            arrayList.add(acc.C(null));
            acc e = acc.e(2, xd6.M0(2131752694, null));
            e.s = true;
            arrayList.add(e);
        }
        acc accVar3 = new acc(8);
        accVar3.m = null;
        arrayList.add(accVar3);
    }

    @Override
    public final void a0(acc accVar, View view) {
        View[] viewPages;
        int i = accVar.d;
        if (i == 1) {
            lx3 lx3Var = new lx3(getResourceProvider(), getParentActivity(), true, true);
            lx3Var.y1 = new i01(this, view, (byte) 1);
            lx3Var.z1 = new a41(this, (byte) 0);
            for (View view2 : lx3Var.p1.getViewPages()) {
                if (view2 instanceof ax3) {
                    zw3 zw3Var = ((ax3) view2).c;
                    if (zw3Var.I == null) {
                        zw3Var.D(null);
                    }
                }
            }
            showDialog(lx3Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            hl.u1(this.s.d);
            hl.u1(this.w.d);
            this.x = true;
            this.n.c("", "");
            c41 c41Var = this.n;
            qu6 d0 = qu6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            this.y = document;
            c41Var.setSticker(document);
            a41 a41Var = this.e;
            hl.r(a41Var);
            hl.e3(a41Var, 5000L);
            f0(true);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        hl.W2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new ga2(context, this.currentAccount, this.y, getResourceProvider());
        d41 d41Var = new d41(this, context);
        this.h = d41Var;
        d41Var.setWillNotDraw(false);
        int M = hl.M(16.0f);
        c41 c41Var = this.n;
        d41 d41Var2 = this.h;
        Paint themedPaint = getThemedPaint("paintChatActionBackground");
        int i = xrb.a;
        this.r = new by9(c41Var, d41Var2, M, themedPaint);
        this.n.setBackground(new ColorDrawable(0));
        e41 e41Var = new e41(context, (byte) 0);
        e41Var.setScaleType(ImageView.ScaleType.MATRIX);
        e41Var.setImageDrawable(zp8.d(null, this.currentAccount, getUserConfig().e(), xrb.I.o()));
        this.h.addView(e41Var, rwe.e(-1, -1, 119));
        this.h.addView(this.n, rwe.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        f41 f41Var = new f41(this, context, xd6.M0(2131752691, null), getMessagesController().l4.t2.f(), this.resourceProvider, (byte) 0);
        this.s = f41Var;
        f41Var.r = true;
        f41Var.setShowLimitOnFocus(true);
        f41 f41Var2 = this.s;
        int i2 = xrb.d6;
        vsb.h(i2, getResourceProvider(), f41Var2);
        this.s.setDivider(true);
        f41 f41Var3 = this.s;
        f41Var3.getClass();
        p72 p72Var = new p72(f41Var3, (byte) 1);
        mu3 mu3Var = f41Var3.d;
        mu3Var.setImeOptions(6);
        mu3Var.setOnEditorActionListener(new yx1(p72Var, (byte) 2));
        f41 f41Var4 = new f41(this, context, xd6.M0(2131752695, null), getMessagesController().l4.u2.f(), this.resourceProvider, (byte) 1);
        this.w = f41Var4;
        f41Var4.setShowLimitOnFocus(true);
        vsb.h(i2, getResourceProvider(), this.w);
        this.w.setDivider(true);
        f41 f41Var5 = this.w;
        f41Var5.getClass();
        p72 p72Var2 = new p72(f41Var5, (byte) 1);
        mu3 mu3Var2 = f41Var5.d;
        mu3Var2.setImeOptions(6);
        mu3Var2.setOnEditorActionListener(new yx1(p72Var2, (byte) 2));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.u1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 12));
        this.f = this.simpleActionBar.t(xd6.M0(2131745666, null));
        f0(false);
        this.a.addOnLayoutChangeListener(new jw0(this, (byte) 1));
        this.a.j(new y(this, (byte) 10));
        wa waVar = this.a;
        waVar.i3 = true;
        waVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        k0();
        new vz5(this.fragmentView, false, new df2(this, (byte) 10));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.E0) {
            k0();
        }
    }

    public final void f0(boolean z) {
        if (this.f != null) {
            this.f.a(g0(), z);
            wa waVar = this.a;
            if (waVar != null && waVar.g3 != null && this.L != (!h0())) {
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
                        if (this.c == 0 && top > hl.M(88.0f)) {
                            this.d = hl.M(88.0f);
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

    public final boolean g0() {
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

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final boolean h0() {
        f41 f41Var = this.s;
        if (f41Var != null && this.w != null) {
            if (!TextUtils.isEmpty(f41Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void i0() {
        h41 h41Var;
        cx2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.M == null) {
            h41Var = this;
            g41 g41Var = new g41(h41Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            h41Var.M = g41Var;
            g41Var.W3 = new pdd(h41Var, (byte) 14);
        } else {
            h41Var = this;
        }
        h41Var.M.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        h41Var.M.u1(1, false);
        g41 g41Var2 = h41Var.M;
        g41Var2.R3 = true;
        g41Var2.R0(new c(h41Var, (byte) 20));
        h41Var.M.a1();
        g41 g41Var3 = h41Var.M;
        g41Var3.s1 = null;
        if (h41Var.visibleDialog != null) {
            g41Var3.show();
        } else {
            h41Var.showDialog(g41Var3);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        TLRPC.Document document;
        fpa fpaVar = this.f;
        if (fpaVar.y.f) {
            return;
        }
        fpaVar.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        TL_account.updateBusinessIntro updatebusinessintro = new TL_account.updateBusinessIntro();
        TLRPC.TL_inputDocument tL_inputDocument = null;
        if (!h0()) {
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
                    ef7 messagesController = getMessagesController();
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
        getConnectionsManager().sendRequest(updatebusinessintro, new ye(this, (byte) 9));
        getMessagesStorage().l2(Y1, false);
    }

    public final void k0() {
        TLRPC.Document document;
        long j;
        boolean z;
        jdc jdcVar;
        if (this.K) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = Y1.business_intro;
        f41 f41Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.H = str;
            f41Var.setText(str);
            f41 f41Var2 = this.w;
            String str2 = Y1.business_intro.description;
            this.I = str2;
            f41Var2.setText(str2);
            document = Y1.business_intro.sticker;
            this.y = document;
        } else {
            this.H = "";
            f41Var.setText("");
            f41 f41Var3 = this.w;
            this.I = "";
            f41Var3.setText("");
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
        c41 c41Var = this.n;
        if (c41Var != null) {
            c41Var.c(this.s.getText().toString(), this.w.getText().toString());
            c41 c41Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                qu6 d0 = qu6.d0(this.currentAccount);
                TLRPC.Document document3 = d0.z0;
                d0.p1();
                document2 = document3;
            }
            c41Var2.setSticker(document2);
        }
        if (this.x) {
            a41 a41Var = this.e;
            hl.r(a41Var);
            hl.e3(a41Var, 5000L);
        }
        wa waVar = this.a;
        if (waVar != null && (jdcVar = waVar.g3) != null) {
            jdcVar.O(true);
        }
        this.K = true;
    }

    public final void l0() {
        if (!(this.h.getParent() instanceof View)) {
            return;
        }
        int top = ((View) this.h.getParent()).getTop();
        int measuredHeight = this.h.getMeasuredHeight() - hl.M(36.0f);
        float i = Utilities.i((top + measuredHeight) / measuredHeight, 1.0f, 0.65f);
        this.n.setScaleX(i);
        this.n.setScaleY(i);
        this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
        this.h.invalidate();
    }

    public final void m0() {
        c41 c41Var = this.n;
        if (c41Var != null && c41Var.isAttachedToWindow() && this.x) {
            c41 c41Var2 = this.n;
            qu6 d0 = qu6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            a41 a41Var = new a41(this, (byte) 2);
            if (document == null) {
                c41Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = c41Var2.G;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            c41Var2.n.getImageReceiver().h1 = new ea2(c41Var2, a41Var);
            dkb f = yp3.f(document, xrb.cd, 1.0f, null);
            if (f != null) {
                c41Var2.n.q(mp5.b(document), ga2.a(document), f, document);
            } else {
                c41Var2.n.j(mp5.b(document), ga2.a(document), mp5.c(zc4.x(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            c41Var2.n.setOnClickListener(new ub1(c41Var2, document, (byte) 18));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (g0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = xd6.M0(2131743482, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131752690, null);
                alertDialog$Builder.j(xd6.M0(2131754201, null), new fd(this) {
                    public final h41 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(id idVar2, int i) {
                        byte b = r2;
                        h41 h41Var = this.b;
                        switch (b) {
                            case 0:
                                h41Var.j0();
                                return;
                            default:
                                h41Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(xd6.M0(2131747299, null), new fd(this) {
                    public final h41 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void u(id idVar2, int i) {
                        byte b = r2;
                        h41 h41Var = this.b;
                        switch (b) {
                            case 0:
                                h41Var.j0();
                                return;
                            default:
                                h41Var.finishFragment();
                                return;
                        }
                    }
                });
                showDialog(idVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, lq7.E0);
        qu6.d0(this.currentAccount).D(0);
        qu6.d0(this.currentAccount).Y0(false, true, false, 0);
        qu6.d0(this.currentAccount).Y0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
