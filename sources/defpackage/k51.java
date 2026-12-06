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
public final class k51 extends jhc implements ut7 {
    public String E;
    public TLRPC.InputDocument F;
    public boolean G;
    public String H;
    public String I;
    public long J;
    public boolean K;
    public boolean L;
    public j51 M;
    public dta f;
    public g51 h;
    public f51 n;
    public m1a r;
    public i51 s;
    public i51 w;
    public TLRPC.Document y;
    public final d51 e = new d51(this, (byte) 1);
    public boolean x = true;

    public k51() {
        yw6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.z0;
        mediaDataController.p1();
        this.y = document;
        this.L = i0();
    }

    public static int d0(k51 k51Var) {
        return k51Var.classGuid;
    }

    public static int e0(k51 k51Var) {
        return k51Var.classGuid;
    }

    @Override
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        arrayList.add(yfc.k(this.h));
        arrayList.add(yfc.v(fg6.M0(2131752698, null)));
        arrayList.add(yfc.k(this.s));
        arrayList.add(yfc.k(this.w));
        if (this.x) {
            arrayList.add(yfc.f(fg6.M0(2131752694, null), fg6.M0(2131752693, null), 1));
        } else if (this.E != null) {
            String M0 = fg6.M0(2131752694, null);
            String str = this.E;
            yfc yfcVar = new yfc(3);
            yfcVar.d = 1;
            yfcVar.m = M0;
            yfcVar.H = str;
            arrayList.add(yfcVar);
        } else {
            String M02 = fg6.M0(2131752694, null);
            TLRPC.Document document = this.y;
            yfc yfcVar2 = new yfc(3);
            yfcVar2.d = 1;
            yfcVar2.m = M02;
            yfcVar2.H = document;
            arrayList.add(yfcVar2);
        }
        arrayList.add(yfc.D(fg6.M0(2131752697, null)));
        boolean i0 = i0();
        this.L = !i0;
        if (!i0) {
            arrayList.add(yfc.D(null));
            yfc e = yfc.e(2, fg6.M0(2131752695, null));
            e.s = true;
            arrayList.add(e);
        }
        yfc yfcVar3 = new yfc(8);
        yfcVar3.m = null;
        arrayList.add(yfcVar3);
    }

    @Override
    public final void b0(yfc yfcVar, View view) {
        View[] viewPages;
        int i = yfcVar.d;
        if (i == 1) {
            iz3 iz3Var = new iz3(getResourceProvider(), getParentActivity(), true, true);
            iz3Var.u1 = new l11(this, view, (byte) 1);
            iz3Var.v1 = new d51(this, (byte) 0);
            for (View view2 : iz3Var.l1.getViewPages()) {
                if (view2 instanceof xy3) {
                    wy3 wy3Var = ((xy3) view2).c;
                    if (wy3Var.I == null) {
                        wy3Var.D(null);
                    }
                }
            }
            showDialog(iz3Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            ul.v1(this.s.d);
            ul.v1(this.w.d);
            this.x = true;
            this.n.c("", "");
            f51 f51Var = this.n;
            yw6 d0 = yw6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            this.y = document;
            f51Var.setSticker(document);
            d51 d51Var = this.e;
            ul.r(d51Var);
            ul.f3(d51Var, 5000L);
            g0(true);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        ul.X2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new sb2(context, this.currentAccount, this.y, getResourceProvider());
        g51 g51Var = new g51(this, context);
        this.h = g51Var;
        g51Var.setWillNotDraw(false);
        int M = ul.M(16.0f);
        f51 f51Var = this.n;
        g51 g51Var2 = this.h;
        Paint themedPaint = getThemedPaint("paintChatActionBackground");
        int i = svb.a;
        this.r = new m1a(f51Var, g51Var2, M, themedPaint);
        this.n.setBackground(new ColorDrawable(0));
        h51 h51Var = new h51(context, (byte) 0);
        h51Var.setScaleType(ImageView.ScaleType.MATRIX);
        h51Var.setImageDrawable(jt8.d(null, this.currentAccount, getUserConfig().e(), svb.I.o()));
        this.h.addView(h51Var, n0f.e(-1, -1, 119));
        this.h.addView(this.n, n0f.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        i51 i51Var = new i51(this, context, fg6.M0(2131752692, null), getMessagesController().n4.v2.f(), this.resourceProvider, (byte) 0);
        this.s = i51Var;
        i51Var.r = true;
        i51Var.setShowLimitOnFocus(true);
        i51 i51Var2 = this.s;
        int i2 = svb.d6;
        qwb.h(i2, getResourceProvider(), i51Var2);
        this.s.setDivider(true);
        i51 i51Var3 = this.s;
        i51Var3.getClass();
        c92 c92Var = new c92(i51Var3, (byte) 1);
        gw3 gw3Var = i51Var3.d;
        gw3Var.setImeOptions(6);
        gw3Var.setOnEditorActionListener(new cz1(c92Var, (byte) 2));
        i51 i51Var4 = new i51(this, context, fg6.M0(2131752696, null), getMessagesController().n4.w2.f(), this.resourceProvider, (byte) 1);
        this.w = i51Var4;
        i51Var4.setShowLimitOnFocus(true);
        qwb.h(i2, getResourceProvider(), this.w);
        this.w.setDivider(true);
        i51 i51Var5 = this.w;
        i51Var5.getClass();
        c92 c92Var2 = new c92(i51Var5, (byte) 1);
        gw3 gw3Var2 = i51Var5.d;
        gw3Var2.setImeOptions(6);
        gw3Var2.setOnEditorActionListener(new cz1(c92Var2, (byte) 2));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.h3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 12));
        this.f = this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
        g0(false);
        this.a.addOnLayoutChangeListener(new mx0(this, (byte) 1));
        this.a.j(new y(this, (byte) 10));
        ya yaVar = this.a;
        yaVar.j3 = true;
        yaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        l0();
        new c26(this.fragmentView, false, new og2(this, (byte) 10));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.G0) {
            l0();
        }
    }

    public final void g0(boolean z) {
        if (this.f != null) {
            this.f.a(h0(), z);
            ya yaVar = this.a;
            if (yaVar != null && yaVar.h3 != null && this.L != (!i0())) {
                ya yaVar2 = this.a;
                if (yaVar2 != null && yaVar2.getChildCount() > 0) {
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
                        if (this.c == 0 && top > ul.M(88.0f)) {
                            this.d = ul.M(88.0f);
                        }
                        this.a.g3.g1(i2, view.getTop() - this.a.getPaddingTop());
                    }
                }
                this.a.h3.O(true);
                int i4 = this.c;
                if (i4 >= 0) {
                    ya yaVar3 = this.a;
                    yaVar3.g3.g1(i4, this.d - yaVar3.getPaddingTop());
                }
            }
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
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
        i51 i51Var = this.s;
        if (i51Var != null && this.w != null) {
            if (!TextUtils.isEmpty(i51Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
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
        k51 k51Var;
        ty2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.M == null) {
            k51Var = this;
            j51 j51Var = new j51(k51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            k51Var.M = j51Var;
            j51Var.d3 = new in6(k51Var);
        } else {
            k51Var = this;
        }
        k51Var.M.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        k51Var.M.X0(1, false);
        j51 j51Var2 = k51Var.M;
        j51Var2.Y2 = true;
        j51Var2.b0(new c(k51Var, (byte) 20));
        k51Var.M.v0();
        j51 j51Var3 = k51Var.M;
        j51Var3.z0 = null;
        if (k51Var.visibleDialog != null) {
            j51Var3.show();
        } else {
            k51Var.showDialog(j51Var3);
        }
    }

    public final void k0() {
        TLRPC.Document document;
        dta dtaVar = this.f;
        if (dtaVar.y.f) {
            return;
        }
        dtaVar.b(true);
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
                    qh7 messagesController = getMessagesController();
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
        getConnectionsManager().sendRequest(updatebusinessintro, new nf(this, (byte) 9));
        getMessagesStorage().m2(Y1, false);
    }

    public final void l0() {
        TLRPC.Document document;
        long j;
        boolean z;
        hhc hhcVar;
        if (this.K) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = Y1.business_intro;
        i51 i51Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.H = str;
            i51Var.setText(str);
            i51 i51Var2 = this.w;
            String str2 = Y1.business_intro.description;
            this.I = str2;
            i51Var2.setText(str2);
            document = Y1.business_intro.sticker;
            this.y = document;
        } else {
            this.H = "";
            i51Var.setText("");
            i51 i51Var3 = this.w;
            this.I = "";
            i51Var3.setText("");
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
        f51 f51Var = this.n;
        if (f51Var != null) {
            f51Var.c(this.s.getText().toString(), this.w.getText().toString());
            f51 f51Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                yw6 d0 = yw6.d0(this.currentAccount);
                TLRPC.Document document3 = d0.z0;
                d0.p1();
                document2 = document3;
            }
            f51Var2.setSticker(document2);
        }
        if (this.x) {
            d51 d51Var = this.e;
            ul.r(d51Var);
            ul.f3(d51Var, 5000L);
        }
        ya yaVar = this.a;
        if (yaVar != null && (hhcVar = yaVar.h3) != null) {
            hhcVar.O(true);
        }
        this.K = true;
    }

    public final void m0() {
        if (!(this.h.getParent() instanceof View)) {
            return;
        }
        int top = ((View) this.h.getParent()).getTop();
        int measuredHeight = this.h.getMeasuredHeight() - ul.M(36.0f);
        float i = Utilities.i((top + measuredHeight) / measuredHeight, 1.0f, 0.65f);
        this.n.setScaleX(i);
        this.n.setScaleY(i);
        this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
        this.h.invalidate();
    }

    public final void n0() {
        f51 f51Var = this.n;
        if (f51Var != null && f51Var.isAttachedToWindow() && this.x) {
            f51 f51Var2 = this.n;
            yw6 d0 = yw6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            d51 d51Var = new d51(this, (byte) 2);
            if (document == null) {
                f51Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = f51Var2.G;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            f51Var2.n.getImageReceiver().h1 = new qb2(f51Var2, d51Var);
            xnb f = sr3.f(document, svb.cd, 1.0f, null);
            if (f != null) {
                f51Var2.n.q(sr5.b(document), sb2.a(document), f, document);
            } else {
                f51Var2.n.j(sr5.b(document), sb2.a(document), sr5.c(df4.x(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            f51Var2.n.setOnClickListener(new xc1(f51Var2, document, (byte) 18));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (h0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fg6.M0(2131743432, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131752691, null);
                alertDialog$Builder.j(fg6.M0(2131754201, null), new td(this) {
                    public final k51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(wd wdVar2, int i) {
                        byte b = r2;
                        k51 k51Var = this.b;
                        switch (b) {
                            case 0:
                                k51Var.k0();
                                return;
                            default:
                                k51Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(fg6.M0(2131747255, null), new td(this) {
                    public final k51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(wd wdVar2, int i) {
                        byte b = r2;
                        k51 k51Var = this.b;
                        switch (b) {
                            case 0:
                                k51Var.k0();
                                return;
                            default:
                                k51Var.finishFragment();
                                return;
                        }
                    }
                });
                showDialog(wdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yt7.G0);
        yw6.d0(this.currentAccount).D(0);
        yw6.d0(this.currentAccount).Y0(false, true, false, 0);
        yw6.d0(this.currentAccount).Y0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
