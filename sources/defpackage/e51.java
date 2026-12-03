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
public final class e51 extends mfc implements zr7 {
    public String E;
    public TLRPC.InputDocument F;
    public boolean G;
    public String H;
    public String I;
    public long J;
    public boolean K;
    public boolean L;
    public d51 M;
    public dra f;
    public a51 h;
    public z41 n;
    public tz9 r;
    public c51 s;
    public c51 w;
    public TLRPC.Document y;
    public final x41 e = new x41(this, (byte) 1);
    public boolean x = true;

    public e51() {
        gw6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.z0;
        mediaDataController.p1();
        this.y = document;
        this.L = i0();
    }

    public static int d0(e51 e51Var) {
        return e51Var.classGuid;
    }

    public static int e0(e51 e51Var) {
        return e51Var.classGuid;
    }

    @Override
    public final void Z(ArrayList arrayList, kfc kfcVar) {
        arrayList.add(bec.k(this.h));
        arrayList.add(bec.v(of6.M0(2131752697, null)));
        arrayList.add(bec.k(this.s));
        arrayList.add(bec.k(this.w));
        if (this.x) {
            arrayList.add(bec.f(of6.M0(2131752693, null), of6.M0(2131752692, null), 1));
        } else if (this.E != null) {
            String M0 = of6.M0(2131752693, null);
            String str = this.E;
            bec becVar = new bec(3);
            becVar.d = 1;
            becVar.m = M0;
            becVar.H = str;
            arrayList.add(becVar);
        } else {
            String M02 = of6.M0(2131752693, null);
            TLRPC.Document document = this.y;
            bec becVar2 = new bec(3);
            becVar2.d = 1;
            becVar2.m = M02;
            becVar2.H = document;
            arrayList.add(becVar2);
        }
        arrayList.add(bec.D(of6.M0(2131752696, null)));
        boolean i0 = i0();
        this.L = !i0;
        if (!i0) {
            arrayList.add(bec.D(null));
            bec e = bec.e(2, of6.M0(2131752694, null));
            e.s = true;
            arrayList.add(e);
        }
        bec becVar3 = new bec(8);
        becVar3.m = null;
        arrayList.add(becVar3);
    }

    @Override
    public final CharSequence a0() {
        return of6.M0(2131752698, null);
    }

    @Override
    public final void b0(bec becVar, View view) {
        View[] viewPages;
        int i = becVar.d;
        if (i == 1) {
            cz3 cz3Var = new cz3(getResourceProvider(), getParentActivity(), true, true);
            cz3Var.u1 = new f11(this, view, (byte) 1);
            cz3Var.v1 = new x41(this, (byte) 0);
            for (View view2 : cz3Var.l1.getViewPages()) {
                if (view2 instanceof ry3) {
                    qy3 qy3Var = ((ry3) view2).c;
                    if (qy3Var.I == null) {
                        qy3Var.D(null);
                    }
                }
            }
            showDialog(cz3Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            ol.u1(this.s.d);
            ol.u1(this.w.d);
            this.x = true;
            this.n.c("", "");
            z41 z41Var = this.n;
            gw6 d0 = gw6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            this.y = document;
            z41Var.setSticker(document);
            x41 x41Var = this.e;
            ol.r(x41Var);
            ol.e3(x41Var, 5000L);
            g0(true);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        ol.W2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new nb2(context, this.currentAccount, this.y, getResourceProvider());
        a51 a51Var = new a51(this, context);
        this.h = a51Var;
        a51Var.setWillNotDraw(false);
        int M = ol.M(16.0f);
        z41 z41Var = this.n;
        a51 a51Var2 = this.h;
        Paint themedPaint = getThemedPaint("paintChatActionBackground");
        int i = wtb.a;
        this.r = new tz9(z41Var, a51Var2, M, themedPaint);
        this.n.setBackground(new ColorDrawable(0));
        b51 b51Var = new b51(context, (byte) 0);
        b51Var.setScaleType(ImageView.ScaleType.MATRIX);
        b51Var.setImageDrawable(sr8.d(null, this.currentAccount, getUserConfig().e(), wtb.I.o()));
        this.h.addView(b51Var, sye.e(-1, -1, 119));
        this.h.addView(this.n, sye.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        c51 c51Var = new c51(this, context, of6.M0(2131752691, null), getMessagesController().l4.u2.f(), this.resourceProvider, (byte) 0);
        this.s = c51Var;
        c51Var.r = true;
        c51Var.setShowLimitOnFocus(true);
        c51 c51Var2 = this.s;
        int i2 = wtb.d6;
        uub.h(i2, getResourceProvider(), c51Var2);
        this.s.setDivider(true);
        c51 c51Var3 = this.s;
        c51Var3.getClass();
        x82 x82Var = new x82(c51Var3, (byte) 1);
        aw3 aw3Var = c51Var3.d;
        aw3Var.setImeOptions(6);
        aw3Var.setOnEditorActionListener(new xy1(x82Var, (byte) 2));
        c51 c51Var4 = new c51(this, context, of6.M0(2131752695, null), getMessagesController().l4.v2.f(), this.resourceProvider, (byte) 1);
        this.w = c51Var4;
        c51Var4.setShowLimitOnFocus(true);
        uub.h(i2, getResourceProvider(), this.w);
        this.w.setDivider(true);
        c51 c51Var5 = this.w;
        c51Var5.getClass();
        x82 x82Var2 = new x82(c51Var5, (byte) 1);
        aw3 aw3Var2 = c51Var5.d;
        aw3Var2.setImeOptions(6);
        aw3Var2.setOnEditorActionListener(new xy1(x82Var2, (byte) 2));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 12));
        this.f = this.simpleActionBar.B(1, of6.M0(2131745661, null), null, null);
        g0(false);
        this.a.addOnLayoutChangeListener(new gx0(this, (byte) 1));
        this.a.j(new y(this, (byte) 10));
        wa waVar = this.a;
        waVar.i3 = true;
        waVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        l0();
        new m16(this.fragmentView, false, new jg2(this, (byte) 10));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.E0) {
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
                        if (this.c == 0 && top > ol.M(88.0f)) {
                            this.d = ol.M(88.0f);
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
    public final lc9 getListViewForSimpleGlass() {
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
        c51 c51Var = this.s;
        if (c51Var != null && this.w != null) {
            if (!TextUtils.isEmpty(c51Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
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
        e51 e51Var;
        oy2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.M == null) {
            e51Var = this;
            d51 d51Var = new d51(e51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            e51Var.M = d51Var;
            d51Var.d3 = new rfd(e51Var);
        } else {
            e51Var = this;
        }
        e51Var.M.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        e51Var.M.X0(1, false);
        d51 d51Var2 = e51Var.M;
        d51Var2.Y2 = true;
        d51Var2.b0(new c(e51Var, (byte) 20));
        e51Var.M.v0();
        d51 d51Var3 = e51Var.M;
        d51Var3.z0 = null;
        if (e51Var.visibleDialog != null) {
            d51Var3.show();
        } else {
            e51Var.showDialog(d51Var3);
        }
    }

    public final void k0() {
        TLRPC.Document document;
        dra draVar = this.f;
        if (draVar.y.f) {
            return;
        }
        draVar.b(true);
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
                    yg7 messagesController = getMessagesController();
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
        getConnectionsManager().sendRequest(updatebusinessintro, new ff(this, (byte) 9));
        getMessagesStorage().l2(Y1, false);
    }

    public final void l0() {
        TLRPC.Document document;
        long j;
        boolean z;
        kfc kfcVar;
        if (this.K) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().n3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = Y1.business_intro;
        c51 c51Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.H = str;
            c51Var.setText(str);
            c51 c51Var2 = this.w;
            String str2 = Y1.business_intro.description;
            this.I = str2;
            c51Var2.setText(str2);
            document = Y1.business_intro.sticker;
            this.y = document;
        } else {
            this.H = "";
            c51Var.setText("");
            c51 c51Var3 = this.w;
            this.I = "";
            c51Var3.setText("");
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
        z41 z41Var = this.n;
        if (z41Var != null) {
            z41Var.c(this.s.getText().toString(), this.w.getText().toString());
            z41 z41Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                gw6 d0 = gw6.d0(this.currentAccount);
                TLRPC.Document document3 = d0.z0;
                d0.p1();
                document2 = document3;
            }
            z41Var2.setSticker(document2);
        }
        if (this.x) {
            x41 x41Var = this.e;
            ol.r(x41Var);
            ol.e3(x41Var, 5000L);
        }
        wa waVar = this.a;
        if (waVar != null && (kfcVar = waVar.g3) != null) {
            kfcVar.O(true);
        }
        this.K = true;
    }

    public final void m0() {
        if (!(this.h.getParent() instanceof View)) {
            return;
        }
        int top = ((View) this.h.getParent()).getTop();
        int measuredHeight = this.h.getMeasuredHeight() - ol.M(36.0f);
        float i = Utilities.i((top + measuredHeight) / measuredHeight, 1.0f, 0.65f);
        this.n.setScaleX(i);
        this.n.setScaleY(i);
        this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
        this.h.invalidate();
    }

    public final void n0() {
        z41 z41Var = this.n;
        if (z41Var != null && z41Var.isAttachedToWindow() && this.x) {
            z41 z41Var2 = this.n;
            gw6 d0 = gw6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            x41 x41Var = new x41(this, (byte) 2);
            if (document == null) {
                z41Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = z41Var2.G;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            z41Var2.n.getImageReceiver().h1 = new lb2(z41Var2, x41Var);
            bmb f = mr3.f(document, wtb.cd, 1.0f, null);
            if (f != null) {
                z41Var2.n.q(cr5.b(document), nb2.a(document), f, document);
            } else {
                z41Var2.n.j(cr5.b(document), nb2.a(document), cr5.c(pe4.x(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            z41Var2.n.setOnClickListener(new rc1(z41Var2, document, (byte) 18));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (h0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = of6.M0(2131743476, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131752690, null);
                alertDialog$Builder.j(of6.M0(2131754201, null), new md(this) {
                    public final e51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(pd pdVar2, int i) {
                        byte b = r2;
                        e51 e51Var = this.b;
                        switch (b) {
                            case 0:
                                e51Var.k0();
                                return;
                            default:
                                e51Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(of6.M0(2131747294, null), new md(this) {
                    public final e51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(pd pdVar2, int i) {
                        byte b = r2;
                        e51 e51Var = this.b;
                        switch (b) {
                            case 0:
                                e51Var.k0();
                                return;
                            default:
                                e51Var.finishFragment();
                                return;
                        }
                    }
                });
                showDialog(pdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ds7.E0);
        gw6.d0(this.currentAccount).D(0);
        gw6.d0(this.currentAccount).Y0(false, true, false, 0);
        gw6.d0(this.currentAccount).Y0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
