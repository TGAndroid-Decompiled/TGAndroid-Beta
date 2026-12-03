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
public final class f51 extends nfc implements as7 {
    public String E;
    public TLRPC.InputDocument F;
    public boolean G;
    public String H;
    public String I;
    public long J;
    public boolean K;
    public boolean L;
    public e51 M;
    public era f;
    public b51 h;
    public a51 n;
    public uz9 r;
    public d51 s;
    public d51 w;
    public TLRPC.Document y;
    public final y41 e = new y41(this, (byte) 1);
    public boolean x = true;

    public f51() {
        iw6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.z0;
        mediaDataController.p1();
        this.y = document;
        this.L = i0();
    }

    public static int d0(f51 f51Var) {
        return f51Var.classGuid;
    }

    public static int e0(f51 f51Var) {
        return f51Var.classGuid;
    }

    @Override
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        arrayList.add(cec.k(this.h));
        arrayList.add(cec.v(qf6.M0(2131752697, null)));
        arrayList.add(cec.k(this.s));
        arrayList.add(cec.k(this.w));
        if (this.x) {
            arrayList.add(cec.f(qf6.M0(2131752693, null), qf6.M0(2131752692, null), 1));
        } else if (this.E != null) {
            String M0 = qf6.M0(2131752693, null);
            String str = this.E;
            cec cecVar = new cec(3);
            cecVar.d = 1;
            cecVar.m = M0;
            cecVar.H = str;
            arrayList.add(cecVar);
        } else {
            String M02 = qf6.M0(2131752693, null);
            TLRPC.Document document = this.y;
            cec cecVar2 = new cec(3);
            cecVar2.d = 1;
            cecVar2.m = M02;
            cecVar2.H = document;
            arrayList.add(cecVar2);
        }
        arrayList.add(cec.D(qf6.M0(2131752696, null)));
        boolean i0 = i0();
        this.L = !i0;
        if (!i0) {
            arrayList.add(cec.D(null));
            cec e = cec.e(2, qf6.M0(2131752694, null));
            e.s = true;
            arrayList.add(e);
        }
        cec cecVar3 = new cec(8);
        cecVar3.m = null;
        arrayList.add(cecVar3);
    }

    @Override
    public final CharSequence a0() {
        return qf6.M0(2131752698, null);
    }

    @Override
    public final void b0(cec cecVar, View view) {
        View[] viewPages;
        int i = cecVar.d;
        if (i == 1) {
            dz3 dz3Var = new dz3(getResourceProvider(), getParentActivity(), true, true);
            dz3Var.u1 = new g11(this, view, (byte) 1);
            dz3Var.v1 = new y41(this, (byte) 0);
            for (View view2 : dz3Var.l1.getViewPages()) {
                if (view2 instanceof sy3) {
                    ry3 ry3Var = ((sy3) view2).c;
                    if (ry3Var.I == null) {
                        ry3Var.D(null);
                    }
                }
            }
            showDialog(dz3Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            pl.v1(this.s.d);
            pl.v1(this.w.d);
            this.x = true;
            this.n.c("", "");
            a51 a51Var = this.n;
            iw6 d0 = iw6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            this.y = document;
            a51Var.setSticker(document);
            y41 y41Var = this.e;
            pl.r(y41Var);
            pl.f3(y41Var, 5000L);
            g0(true);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        pl.X2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new ob2(context, this.currentAccount, this.y, getResourceProvider());
        b51 b51Var = new b51(this, context);
        this.h = b51Var;
        b51Var.setWillNotDraw(false);
        int M = pl.M(16.0f);
        a51 a51Var = this.n;
        b51 b51Var2 = this.h;
        Paint themedPaint = getThemedPaint("paintChatActionBackground");
        int i = wtb.a;
        this.r = new uz9(a51Var, b51Var2, M, themedPaint);
        this.n.setBackground(new ColorDrawable(0));
        c51 c51Var = new c51(context, (byte) 0);
        c51Var.setScaleType(ImageView.ScaleType.MATRIX);
        c51Var.setImageDrawable(tr8.d(null, this.currentAccount, getUserConfig().e(), wtb.I.o()));
        this.h.addView(c51Var, sye.e(-1, -1, 119));
        this.h.addView(this.n, sye.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        d51 d51Var = new d51(this, context, qf6.M0(2131752691, null), getMessagesController().n4.u2.f(), this.resourceProvider, (byte) 0);
        this.s = d51Var;
        d51Var.r = true;
        d51Var.setShowLimitOnFocus(true);
        d51 d51Var2 = this.s;
        int i2 = wtb.d6;
        uub.h(i2, getResourceProvider(), d51Var2);
        this.s.setDivider(true);
        d51 d51Var3 = this.s;
        d51Var3.getClass();
        y82 y82Var = new y82(d51Var3, (byte) 1);
        bw3 bw3Var = d51Var3.d;
        bw3Var.setImeOptions(6);
        bw3Var.setOnEditorActionListener(new yy1(y82Var, (byte) 2));
        d51 d51Var4 = new d51(this, context, qf6.M0(2131752695, null), getMessagesController().n4.v2.f(), this.resourceProvider, (byte) 1);
        this.w = d51Var4;
        d51Var4.setShowLimitOnFocus(true);
        uub.h(i2, getResourceProvider(), this.w);
        this.w.setDivider(true);
        d51 d51Var5 = this.w;
        d51Var5.getClass();
        y82 y82Var2 = new y82(d51Var5, (byte) 1);
        bw3 bw3Var2 = d51Var5.d;
        bw3Var2.setImeOptions(6);
        bw3Var2.setOnEditorActionListener(new yy1(y82Var2, (byte) 2));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.g3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 12));
        this.f = this.simpleActionBar.B(1, qf6.M0(2131745659, null), null, null);
        g0(false);
        this.a.addOnLayoutChangeListener(new hx0(this, (byte) 1));
        this.a.j(new y(this, (byte) 10));
        wa waVar = this.a;
        waVar.i3 = true;
        waVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        l0();
        new o16(this.fragmentView, false, new kg2(this, (byte) 10));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.E0) {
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
                        if (this.c == 0 && top > pl.M(88.0f)) {
                            this.d = pl.M(88.0f);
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
    public final mc9 getListViewForSimpleGlass() {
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
        d51 d51Var = this.s;
        if (d51Var != null && this.w != null) {
            if (!TextUtils.isEmpty(d51Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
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
        f51 f51Var;
        py2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.M == null) {
            f51Var = this;
            e51 e51Var = new e51(f51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            f51Var.M = e51Var;
            e51Var.d3 = new rfd(f51Var);
        } else {
            f51Var = this;
        }
        f51Var.M.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        f51Var.M.X0(1, false);
        e51 e51Var2 = f51Var.M;
        e51Var2.Y2 = true;
        e51Var2.b0(new c(f51Var, (byte) 20));
        f51Var.M.v0();
        e51 e51Var3 = f51Var.M;
        e51Var3.z0 = null;
        if (f51Var.visibleDialog != null) {
            e51Var3.show();
        } else {
            f51Var.showDialog(e51Var3);
        }
    }

    public final void k0() {
        TLRPC.Document document;
        era eraVar = this.f;
        if (eraVar.y.f) {
            return;
        }
        eraVar.b(true);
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
                    ah7 messagesController = getMessagesController();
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
        getConnectionsManager().sendRequest(updatebusinessintro, new gf(this, (byte) 9));
        getMessagesStorage().m2(Y1, false);
    }

    public final void l0() {
        TLRPC.Document document;
        long j;
        boolean z;
        lfc lfcVar;
        if (this.K) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = Y1.business_intro;
        d51 d51Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.H = str;
            d51Var.setText(str);
            d51 d51Var2 = this.w;
            String str2 = Y1.business_intro.description;
            this.I = str2;
            d51Var2.setText(str2);
            document = Y1.business_intro.sticker;
            this.y = document;
        } else {
            this.H = "";
            d51Var.setText("");
            d51 d51Var3 = this.w;
            this.I = "";
            d51Var3.setText("");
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
        a51 a51Var = this.n;
        if (a51Var != null) {
            a51Var.c(this.s.getText().toString(), this.w.getText().toString());
            a51 a51Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                iw6 d0 = iw6.d0(this.currentAccount);
                TLRPC.Document document3 = d0.z0;
                d0.p1();
                document2 = document3;
            }
            a51Var2.setSticker(document2);
        }
        if (this.x) {
            y41 y41Var = this.e;
            pl.r(y41Var);
            pl.f3(y41Var, 5000L);
        }
        wa waVar = this.a;
        if (waVar != null && (lfcVar = waVar.g3) != null) {
            lfcVar.O(true);
        }
        this.K = true;
    }

    public final void m0() {
        if (!(this.h.getParent() instanceof View)) {
            return;
        }
        int top = ((View) this.h.getParent()).getTop();
        int measuredHeight = this.h.getMeasuredHeight() - pl.M(36.0f);
        float i = Utilities.i((top + measuredHeight) / measuredHeight, 1.0f, 0.65f);
        this.n.setScaleX(i);
        this.n.setScaleY(i);
        this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
        this.h.invalidate();
    }

    public final void n0() {
        a51 a51Var = this.n;
        if (a51Var != null && a51Var.isAttachedToWindow() && this.x) {
            a51 a51Var2 = this.n;
            iw6 d0 = iw6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            y41 y41Var = new y41(this, (byte) 2);
            if (document == null) {
                a51Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = a51Var2.G;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            a51Var2.n.getImageReceiver().h1 = new mb2(a51Var2, y41Var);
            cmb f = nr3.f(document, wtb.cd, 1.0f, null);
            if (f != null) {
                a51Var2.n.q(er5.b(document), ob2.a(document), f, document);
            } else {
                a51Var2.n.j(er5.b(document), ob2.a(document), er5.c(qe4.x(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            a51Var2.n.setOnClickListener(new sc1(a51Var2, document, (byte) 18));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (h0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qf6.M0(2131743474, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131752690, null);
                alertDialog$Builder.j(qf6.M0(2131754201, null), new nd(this) {
                    public final f51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(qd qdVar2, int i) {
                        byte b = r2;
                        f51 f51Var = this.b;
                        switch (b) {
                            case 0:
                                f51Var.k0();
                                return;
                            default:
                                f51Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(qf6.M0(2131747294, null), new nd(this) {
                    public final f51 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void n(qd qdVar2, int i) {
                        byte b = r2;
                        f51 f51Var = this.b;
                        switch (b) {
                            case 0:
                                f51Var.k0();
                                return;
                            default:
                                f51Var.finishFragment();
                                return;
                        }
                    }
                });
                showDialog(qdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.E0);
        iw6.d0(this.currentAccount).D(0);
        iw6.d0(this.currentAccount).Y0(false, true, false, 0);
        iw6.d0(this.currentAccount).Y0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.E0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
