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
public final class e71 extends ltc implements r28 {
    public String H;
    public TLRPC.InputDocument I;
    public boolean J;
    public String K;
    public String L;
    public long M;
    public boolean N;
    public boolean O;
    public d71 P;
    public y3b f;
    public a71 h;
    public z61 n;
    public oba r;
    public c71 s;
    public c71 w;
    public TLRPC.Document y;
    public final x61 e = new x61(this, (byte) 1);
    public boolean x = true;

    public e71() {
        i57 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.C0;
        mediaDataController.q1();
        this.y = document;
        this.O = p0();
    }

    public static int k0(e71 e71Var) {
        return e71Var.classGuid;
    }

    public static int l0(e71 e71Var) {
        return e71Var.classGuid;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        cn.Z2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new ce2(context, this.currentAccount, this.y, getResourceProvider());
        a71 a71Var = new a71(this, context);
        this.h = a71Var;
        a71Var.setWillNotDraw(false);
        this.r = d7c.f0(cn.M(16.0f), this.n, this.h, getResourceProvider());
        b71 b71Var = new b71(context, (byte) 0);
        b71Var.setScaleType(ImageView.ScaleType.MATRIX);
        b71Var.setImageDrawable(s29.d(null, this.currentAccount, getUserConfig().e(), d7c.I.o()));
        this.h.addView(b71Var, eff.e(-1, -1, 119));
        this.h.addView(this.n, eff.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        c71 c71Var = new c71(this, context, uo6.M0(2131752661, null), getMessagesController().r4.z2.f(), this.resourceProvider, (byte) 0);
        this.s = c71Var;
        c71Var.r = true;
        c71Var.setShowLimitOnFocus(true);
        c71 c71Var2 = this.s;
        int i = d7c.X5;
        f8c.h(i, getResourceProvider(), c71Var2);
        this.s.setDivider(true);
        c71 c71Var3 = this.s;
        c71Var3.getClass();
        c71Var3.d(new cb2(c71Var3, (byte) 1));
        c71 c71Var4 = new c71(this, context, uo6.M0(2131752665, null), getMessagesController().r4.A2.f(), this.resourceProvider, (byte) 1);
        this.w = c71Var4;
        c71Var4.setShowLimitOnFocus(true);
        f8c.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        c71 c71Var5 = this.w;
        c71Var5.getClass();
        c71Var5.d(new cb2(c71Var5, (byte) 1));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 13));
        this.f = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        n0(false);
        this.a.addOnLayoutChangeListener(new dz0(this, (byte) 1));
        this.a.l(new x(this, (byte) 11));
        za zaVar = this.a;
        zaVar.l3 = true;
        zaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        s0();
        new pa6(this.fragmentView, false, new fj2(this, (byte) 9));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.G0) {
            s0();
        }
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        arrayList.add(yrc.k(this.h));
        arrayList.add(yrc.v(uo6.M0(2131752667, null)));
        arrayList.add(yrc.k(this.s));
        arrayList.add(yrc.k(this.w));
        if (this.x) {
            arrayList.add(yrc.f(uo6.M0(2131752663, null), uo6.M0(2131752662, null), 1));
        } else if (this.H != null) {
            String M0 = uo6.M0(2131752663, null);
            String str = this.H;
            yrc yrcVar = new yrc(3);
            yrcVar.d = 1;
            yrcVar.m = M0;
            yrcVar.H = str;
            arrayList.add(yrcVar);
        } else {
            String M02 = uo6.M0(2131752663, null);
            TLRPC.Document document = this.y;
            yrc yrcVar2 = new yrc(3);
            yrcVar2.d = 1;
            yrcVar2.m = M02;
            yrcVar2.H = document;
            arrayList.add(yrcVar2);
        }
        arrayList.add(yrc.E(uo6.M0(2131752666, null)));
        boolean p0 = p0();
        this.O = !p0;
        if (!p0) {
            arrayList.add(yrc.E(null));
            yrc e = yrc.e(2, uo6.M0(2131752664, null));
            e.s = true;
            arrayList.add(e);
        }
        yrc yrcVar3 = new yrc(8);
        yrcVar3.m = null;
        arrayList.add(yrcVar3);
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131752668, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        View[] viewPages;
        int i = yrcVar.d;
        if (i == 1) {
            b44 b44Var = new b44(getResourceProvider(), getParentActivity(), true, true);
            b44Var.x1 = new e31(this, view, (byte) 1);
            b44Var.y1 = new x61(this, (byte) 0);
            for (View view2 : b44Var.o1.getViewPages()) {
                if (view2 instanceof q34) {
                    p34 p34Var = ((q34) view2).c;
                    if (p34Var.L == null) {
                        p34Var.D(null);
                    }
                }
            }
            showDialog(b44Var);
        } else if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            cn.x1(this.s.d);
            cn.x1(this.w.d);
            this.x = true;
            this.n.c("", "");
            z61 z61Var = this.n;
            i57 e0 = i57.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            this.y = document;
            z61Var.setSticker(document);
            x61 x61Var = this.e;
            cn.r(x61Var);
            cn.h3(x61Var, 5000L);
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
                String M0 = uo6.M0(2131743284, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131752660, null);
                alertDialog$Builder.j(uo6.M0(2131754169, null), new we(this) {
                    public final e71 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void y(ef efVar2, int i) {
                        byte b = r2;
                        e71 e71Var = this.b;
                        switch (b) {
                            case 0:
                                e71Var.r0();
                                return;
                            default:
                                e71Var.finishFragment();
                                return;
                        }
                    }
                });
                alertDialog$Builder.g(uo6.M0(2131747145, null), new we(this) {
                    public final e71 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void y(ef efVar2, int i) {
                        byte b = r2;
                        e71 e71Var = this.b;
                        switch (b) {
                            case 0:
                                e71Var.r0();
                                return;
                            default:
                                e71Var.finishFragment();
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
        getNotificationCenter().b(this, v28.G0);
        i57.e0(this.currentAccount).E(0);
        i57.e0(this.currentAccount).Z0(false, true, false, 0);
        i57.e0(this.currentAccount).Z0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.G0);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        c71 c71Var = this.s;
        if (c71Var != null && this.w != null) {
            if (!TextUtils.isEmpty(c71Var.getText()) || !TextUtils.isEmpty(this.w.getText()) || !this.x) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void q0() {
        e71 e71Var;
        n13.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() != null && getParentActivity() != null && this.P == null) {
            e71Var = this;
            d71 d71Var = new d71(e71Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            e71Var.P = d71Var;
            d71Var.g3 = new wvd(e71Var, (byte) 13);
        } else {
            e71Var = this;
        }
        e71Var.P.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        e71Var.P.X0(1, false);
        d71 d71Var2 = e71Var.P;
        d71Var2.b3 = true;
        d71Var2.a0(new c(e71Var, (byte) 20));
        e71Var.P.v0();
        d71 d71Var3 = e71Var.P;
        d71Var3.C0 = null;
        if (e71Var.visibleDialog != null) {
            d71Var3.show();
        } else {
            e71Var.showDialog(d71Var3);
        }
    }

    public final void r0() {
        TLRPC.Document document;
        y3b y3bVar = this.f;
        if (y3bVar.y.f) {
            return;
        }
        y3bVar.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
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
                    cq7 messagesController = getMessagesController();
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
            if (c2 != null) {
                c2.flags2 |= 16;
                TL_account.TL_businessIntro tL_businessIntro = new TL_account.TL_businessIntro();
                c2.business_intro = tL_businessIntro;
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro3 = tLMethod_account_updateBusinessIntro.intro;
                tL_businessIntro.title = tL_inputBusinessIntro3.title;
                tL_businessIntro.description = tL_inputBusinessIntro3.description;
                if (!this.x && (document = this.y) != null) {
                    tL_businessIntro.flags |= 1;
                    tL_businessIntro.sticker = document;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -17;
            c2.business_intro = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessIntro, new ug(this, (byte) 9));
        getMessagesStorage().p2(c2, false);
    }

    public final void s0() {
        TLRPC.Document document;
        long j;
        boolean z;
        jtc jtcVar;
        if (this.N) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = c2.business_intro;
        c71 c71Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.K = str;
            c71Var.setText(str);
            c71 c71Var2 = this.w;
            String str2 = c2.business_intro.description;
            this.L = str2;
            c71Var2.setText(str2);
            document = c2.business_intro.sticker;
            this.y = document;
        } else {
            this.K = "";
            c71Var.setText("");
            c71 c71Var3 = this.w;
            this.L = "";
            c71Var3.setText("");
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
        z61 z61Var = this.n;
        if (z61Var != null) {
            z61Var.c(this.s.getText().toString(), this.w.getText().toString());
            z61 z61Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                i57 e0 = i57.e0(this.currentAccount);
                TLRPC.Document document3 = e0.C0;
                e0.q1();
                document2 = document3;
            }
            z61Var2.setSticker(document2);
        }
        if (this.x) {
            x61 x61Var = this.e;
            cn.r(x61Var);
            cn.h3(x61Var, 5000L);
        }
        za zaVar = this.a;
        if (zaVar != null && (jtcVar = zaVar.j3) != null) {
            jtcVar.O(true);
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

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        z61 z61Var = this.n;
        if (z61Var != null && z61Var.isAttachedToWindow() && this.x) {
            z61 z61Var2 = this.n;
            i57 e0 = i57.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            x61 x61Var = new x61(this, (byte) 2);
            if (document == null) {
                z61Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = z61Var2.J;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            z61Var2.n.getImageReceiver().k1 = new ae2(z61Var2, x61Var);
            jzb f = fw3.f(document, d7c.Wc, 1.0f, null);
            if (f != null) {
                z61Var2.n.q(tz5.b(document), ce2.a(document), f, document);
            } else {
                z61Var2.n.j(tz5.b(document), ce2.a(document), tz5.c(mk4.y(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            z61Var2.n.setOnClickListener(new te1(z61Var2, document, (byte) 18));
        }
    }
}
