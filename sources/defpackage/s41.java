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
public final class s41 extends sec implements kr7 {
    public String E;
    public TLRPC.InputDocument F;
    public boolean G;
    public String H;
    public String I;
    public long J;
    public boolean K;
    public boolean L;
    public r41 M;
    public oqa f;
    public o41 h;
    public n41 n;
    public ez9 r;
    public q41 s;
    public q41 w;
    public TLRPC.Document y;
    public final l41 e = new l41(this, (byte) 1);
    public boolean x = true;

    public s41() {
        nv6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.z0;
        mediaDataController.p1();
        this.y = document;
        this.L = i0();
    }

    public static int d0(s41 s41Var) {
        return s41Var.classGuid;
    }

    public static int e0(s41 s41Var) {
        return s41Var.classGuid;
    }

    @Override
    public final void Z(ArrayList arrayList, qec qecVar) {
        arrayList.add(hdc.k(this.h));
        arrayList.add(hdc.v(ue6.M0(2131752697, null)));
        arrayList.add(hdc.k(this.s));
        arrayList.add(hdc.k(this.w));
        if (this.x) {
            arrayList.add(hdc.f(ue6.M0(2131752693, null), ue6.M0(2131752692, null), 1));
        } else if (this.E != null) {
            String M0 = ue6.M0(2131752693, null);
            String str = this.E;
            hdc hdcVar = new hdc(3);
            hdcVar.d = 1;
            hdcVar.m = M0;
            hdcVar.H = str;
            arrayList.add(hdcVar);
        } else {
            String M02 = ue6.M0(2131752693, null);
            TLRPC.Document document = this.y;
            hdc hdcVar2 = new hdc(3);
            hdcVar2.d = 1;
            hdcVar2.m = M02;
            hdcVar2.H = document;
            arrayList.add(hdcVar2);
        }
        arrayList.add(hdc.D(ue6.M0(2131752696, null)));
        boolean i0 = i0();
        this.L = !i0;
        if (!i0) {
            arrayList.add(hdc.D(null));
            hdc e = hdc.e(2, ue6.M0(2131752694, null));
            e.s = true;
            arrayList.add(e);
        }
        hdc hdcVar3 = new hdc(8);
        hdcVar3.m = null;
        arrayList.add(hdcVar3);
    }

    @Override
    public final CharSequence a0() {
        return ue6.M0(2131752698, null);
    }

    @Override
    public final void b0(hdc hdcVar, View view) {
        View[] viewPages;
        int i = hdcVar.d;
        if (i == 1) {
            iy3 iy3Var = new iy3(getResourceProvider(), getParentActivity(), true, true);
            iy3Var.u1 = new t01(this, view, (byte) 1);
            iy3Var.v1 = new l41(this, (byte) 0);
            for (View view2 : iy3Var.l1.getViewPages()) {
                if (view2 instanceof xx3) {
                    wx3 wx3Var = ((xx3) view2).c;
                    if (wx3Var.I == null) {
                        wx3Var.D(null);
                    }
                }
            }
            showDialog(iy3Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            gl.u1(this.s.d);
            gl.u1(this.w.d);
            this.x = true;
            this.n.c("", "");
            n41 n41Var = this.n;
            nv6 d0 = nv6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            this.y = document;
            n41Var.setSticker(document);
            l41 l41Var = this.e;
            gl.r(l41Var);
            gl.e3(l41Var, 5000L);
            g0(true);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        gl.W2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new ab2(context, this.currentAccount, this.y, getResourceProvider());
        o41 o41Var = new o41(this, context);
        this.h = o41Var;
        o41Var.setWillNotDraw(false);
        int M = gl.M(16.0f);
        n41 n41Var = this.n;
        o41 o41Var2 = this.h;
        Paint themedPaint = getThemedPaint("paintChatActionBackground");
        int i = etb.a;
        this.r = new ez9(n41Var, o41Var2, M, themedPaint);
        this.n.setBackground(new ColorDrawable(0));
        p41 p41Var = new p41(context, (byte) 0);
        p41Var.setScaleType(ImageView.ScaleType.MATRIX);
        p41Var.setImageDrawable(er8.d(null, this.currentAccount, getUserConfig().e(), etb.I.o()));
        this.h.addView(p41Var, vxe.e(-1, -1, 119));
        this.h.addView(this.n, vxe.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        q41 q41Var = new q41(this, context, ue6.M0(2131752691, null), getMessagesController().l4.t2.f(), this.resourceProvider, (byte) 0);
        this.s = q41Var;
        q41Var.r = true;
        q41Var.setShowLimitOnFocus(true);
        q41 q41Var2 = this.s;
        int i2 = etb.d6;
        cub.h(i2, getResourceProvider(), q41Var2);
        this.s.setDivider(true);
        q41 q41Var3 = this.s;
        q41Var3.getClass();
        k82 k82Var = new k82(q41Var3, (byte) 1);
        gv3 gv3Var = q41Var3.d;
        gv3Var.setImeOptions(6);
        gv3Var.setOnEditorActionListener(new ky1(k82Var, (byte) 2));
        q41 q41Var4 = new q41(this, context, ue6.M0(2131752695, null), getMessagesController().l4.u2.f(), this.resourceProvider, (byte) 1);
        this.w = q41Var4;
        q41Var4.setShowLimitOnFocus(true);
        cub.h(i2, getResourceProvider(), this.w);
        this.w.setDivider(true);
        q41 q41Var5 = this.w;
        q41Var5.getClass();
        k82 k82Var2 = new k82(q41Var5, (byte) 1);
        gv3 gv3Var2 = q41Var5.d;
        gv3Var2.setImeOptions(6);
        gv3Var2.setOnEditorActionListener(new ky1(k82Var2, (byte) 2));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 12));
        this.f = this.simpleActionBar.C(1, ue6.M0(2131745664, null), null, null);
        g0(false);
        this.a.addOnLayoutChangeListener(new uw0(this, (byte) 1));
        this.a.j(new y(this, (byte) 10));
        va vaVar = this.a;
        vaVar.i3 = true;
        vaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        l0();
        new s06(this.fragmentView, false, new wf2(this, (byte) 10));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.E0) {
            l0();
        }
    }

    public final void g0(boolean z) {
        if (this.f != null) {
            this.f.a(h0(), z);
            va vaVar = this.a;
            if (vaVar != null && vaVar.g3 != null && this.L != (!i0())) {
                va vaVar2 = this.a;
                if (vaVar2 != null && vaVar2.getChildCount() > 0) {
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
                        if (this.c == 0 && top > gl.M(88.0f)) {
                            this.d = gl.M(88.0f);
                        }
                        this.a.f3.g1(i2, view.getTop() - this.a.getPaddingTop());
                    }
                }
                this.a.g3.O(true);
                int i4 = this.c;
                if (i4 >= 0) {
                    va vaVar3 = this.a;
                    vaVar3.f3.g1(i4, this.d - vaVar3.getPaddingTop());
                }
            }
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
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
        q41 q41Var = this.s;
        if (q41Var != null && this.w != null) {
            if (!TextUtils.isEmpty(q41Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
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
        s41 s41Var;
        vx2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.M == null) {
            s41Var = this;
            r41 r41Var = new r41(s41Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            s41Var.M = r41Var;
            r41Var.d3 = new sed(s41Var);
        } else {
            s41Var = this;
        }
        s41Var.M.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        s41Var.M.X0(1, false);
        r41 r41Var2 = s41Var.M;
        r41Var2.Y2 = true;
        r41Var2.b0(new c(s41Var, (byte) 20));
        s41Var.M.v0();
        r41 r41Var3 = s41Var.M;
        r41Var3.z0 = null;
        if (s41Var.visibleDialog != null) {
            r41Var3.show();
        } else {
            s41Var.showDialog(r41Var3);
        }
    }

    public final void k0() {
        TLRPC.Document document;
        oqa oqaVar = this.f;
        if (oqaVar.y.f) {
            return;
        }
        oqaVar.b(true);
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
                    fg7 messagesController = getMessagesController();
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
        getConnectionsManager().sendRequest(updatebusinessintro, new xe(this, (byte) 9));
        getMessagesStorage().l2(Y1, false);
    }

    public final void l0() {
        TLRPC.Document document;
        long j;
        boolean z;
        qec qecVar;
        if (this.K) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = Y1.business_intro;
        q41 q41Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.H = str;
            q41Var.setText(str);
            q41 q41Var2 = this.w;
            String str2 = Y1.business_intro.description;
            this.I = str2;
            q41Var2.setText(str2);
            document = Y1.business_intro.sticker;
            this.y = document;
        } else {
            this.H = "";
            q41Var.setText("");
            q41 q41Var3 = this.w;
            this.I = "";
            q41Var3.setText("");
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
        n41 n41Var = this.n;
        if (n41Var != null) {
            n41Var.c(this.s.getText().toString(), this.w.getText().toString());
            n41 n41Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                nv6 d0 = nv6.d0(this.currentAccount);
                TLRPC.Document document3 = d0.z0;
                d0.p1();
                document2 = document3;
            }
            n41Var2.setSticker(document2);
        }
        if (this.x) {
            l41 l41Var = this.e;
            gl.r(l41Var);
            gl.e3(l41Var, 5000L);
        }
        va vaVar = this.a;
        if (vaVar != null && (qecVar = vaVar.g3) != null) {
            qecVar.O(true);
        }
        this.K = true;
    }

    public final void m0() {
        if (!(this.h.getParent() instanceof View)) {
            return;
        }
        int top = ((View) this.h.getParent()).getTop();
        int measuredHeight = this.h.getMeasuredHeight() - gl.M(36.0f);
        float i = Utilities.i((top + measuredHeight) / measuredHeight, 1.0f, 0.65f);
        this.n.setScaleX(i);
        this.n.setScaleY(i);
        this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
        this.h.invalidate();
    }

    public final void n0() {
        n41 n41Var = this.n;
        if (n41Var != null && n41Var.isAttachedToWindow() && this.x) {
            n41 n41Var2 = this.n;
            nv6 d0 = nv6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            l41 l41Var = new l41(this, (byte) 2);
            if (document == null) {
                n41Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = n41Var2.G;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            n41Var2.n.getImageReceiver().h1 = new ya2(n41Var2, l41Var);
            jlb f = rq3.f(document, etb.cd, 1.0f, null);
            if (f != null) {
                n41Var2.n.q(iq5.b(document), ab2.a(document), f, document);
            } else {
                n41Var2.n.j(iq5.b(document), ab2.a(document), iq5.c(ud4.x(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            n41Var2.n.setOnClickListener(new fc1(n41Var2, document, (byte) 18));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (h0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ue6.M0(2131743480, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131752690, null);
                alertDialog$Builder.j(ue6.M0(2131754201, null), new ed(this) {
                    public final s41 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(hd hdVar2, int i) {
                        byte b = r2;
                        s41 s41Var = this.b;
                        switch (b) {
                            case 0:
                                s41Var.k0();
                                return;
                            default:
                                s41Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(ue6.M0(2131747297, null), new ed(this) {
                    public final s41 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void r(hd hdVar2, int i) {
                        byte b = r2;
                        s41 s41Var = this.b;
                        switch (b) {
                            case 0:
                                s41Var.k0();
                                return;
                            default:
                                s41Var.finishFragment();
                                return;
                        }
                    }
                });
                showDialog(hdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, or7.E0);
        nv6.d0(this.currentAccount).D(0);
        nv6.d0(this.currentAccount).Y0(false, true, false, 0);
        nv6.d0(this.currentAccount).Y0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
