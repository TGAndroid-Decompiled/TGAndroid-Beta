package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class kk6 extends e implements ax7 {
    public boolean H;
    public int I;
    public boolean J;
    public l8f a;
    public jva b;
    public boolean c;
    public FrameLayout d;
    public l52 e;
    public FrameLayout f;
    public u91 h;
    public dl2 n;
    public od0 r;
    public boolean s;
    public hub w;
    public k3c x;
    public String y;

    public kk6() {
        super(null);
        this.I = -4;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131752641, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 4));
        this.b = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        l52 l52Var = new l52(this, getParentActivity());
        this.e = l52Var;
        l52Var.setTextSize(1, 17.0f);
        ane.D(this.e, yle.B6, null);
        l52 l52Var2 = this.e;
        int i = yle.A6;
        ane.X(l52Var2, i, null);
        this.e.setBackgroundDrawable(null);
        int i2 = 5;
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, nm.M(42.0f), 0);
        l52 l52Var3 = this.e;
        if (!fj6.a0) {
            i2 = 3;
        }
        l52Var3.setGravity(i2 | 48);
        this.e.setInputType(180225);
        this.e.setHint(fj6.M0(2131752640, null));
        ane.v(this.e, i, null);
        this.e.setCursorSize(nm.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new i25(this, (byte) 4));
        this.e.setFilters(new InputFilter[]{new bk6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, euh.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i3 = yle.X5;
        ane.h(i3, getResourceProvider(), frameLayout3);
        l52 l52Var4 = this.e;
        if (l52Var4 != null) {
            this.c = true;
            l52Var4.setText(this.y);
            l52 l52Var5 = this.e;
            l52Var5.setSelection(l52Var5.getText().length());
            this.c = false;
        }
        this.r = new od0((byte) 6, context, this);
        tqb c = bt3.c(0.2f, yle.Ac);
        ule resourceProvider = getResourceProvider();
        c.l = i;
        c.n = resourceProvider;
        c.s = true;
        c.j = this.r.getImageReceiver();
        dl2 dl2Var = new dl2(c);
        this.n = dl2Var;
        dl2Var.setCallback(this.r);
        ane.h(i3, getResourceProvider(), this.r);
        this.h = new u91(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, euh.c(-1.0f, -1));
        this.f.addView(this.h, euh.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        l0();
        l8f l8fVar = new l8f(this, new jz4(this, (byte) 15), new rj6(this, (byte) 0), null);
        this.a = l8fVar;
        l8fVar.z1();
        this.a.setSectionsDrawBackground(true);
        l8f l8fVar2 = this.a;
        l8fVar2.j3.r = false;
        frameLayout.addView(l8fVar2, euh.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.G0) {
            k0();
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        boolean z2;
        if (this.b != null) {
            this.b.a(i0(), z);
            l8f l8fVar = this.a;
            if (l8fVar != null && l8fVar.j3 != null) {
                boolean z3 = this.J;
                if (this.w != null && (this.x != null || !TextUtils.isEmpty(this.y))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z3 != z2) {
                    this.a.j3.O(true);
                }
            }
        }
    }

    public final boolean i0() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        boolean z5;
        boolean z6;
        k3c k3cVar;
        if (this.x == null && TextUtils.isEmpty(this.y)) {
            z = false;
        } else {
            z = true;
        }
        if (this.w != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            return true;
        }
        if (this.x == null && TextUtils.isEmpty(this.y)) {
            z3 = false;
        } else {
            z3 = true;
        }
        hub hubVar = this.w;
        if (hubVar != null && !(hubVar.geo_point instanceof m3c)) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 != z4) {
            return true;
        }
        String str2 = this.y;
        if (hubVar != null) {
            str = hubVar.address;
        } else {
            str = "";
        }
        if (!TextUtils.equals(str2, str)) {
            return true;
        }
        k3c k3cVar2 = this.x;
        if (k3cVar2 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        hub hubVar2 = this.w;
        if (hubVar2 != null && hubVar2.geo_point != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 != z6) {
            return true;
        }
        if (k3cVar2 == null || (hubVar2 != null && (k3cVar = hubVar2.geo_point) != null && ((k3cVar instanceof m3c) || (k3cVar2.lat == k3cVar.lat && k3cVar2._long == k3cVar._long)))) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !i0();
    }

    public final void j0() {
        boolean z;
        String trim;
        if (this.b.y.f) {
            return;
        }
        if (this.x == null && TextUtils.isEmpty(this.y)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (!i0()) {
                finishFragment();
                return;
            }
            String str = this.y;
            if (str == null) {
                trim = "";
            } else {
                trim = str.trim();
            }
            if (TextUtils.isEmpty(trim) || trim.length() > 96) {
                oy0.APP_ERROR.a();
                l52 l52Var = this.e;
                int i = -this.I;
                this.I = i;
                nm.F3(i, l52Var, null);
                return;
            }
        }
        this.b.b(true);
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        ?? tLMethod = new TLMethod();
        if (!z) {
            if (this.x != null) {
                x6c x6cVar = new x6c((byte) 0);
                tLMethod.geo_point = x6cVar;
                k3c k3cVar = this.x;
                x6cVar.lat = k3cVar.lat;
                x6cVar._long = k3cVar._long;
            }
            tLMethod.address = this.y;
            if (c2 != null) {
                c2.flags2 |= 2;
                ?? tLObject = new TLObject();
                c2.business_location = tLObject;
                tLObject.address = this.y;
                if (this.x != null) {
                    tLObject.flags |= 1;
                    tLObject.geo_point = new TLObject();
                    k3c k3cVar2 = c2.business_location.geo_point;
                    k3c k3cVar3 = this.x;
                    k3cVar2.lat = k3cVar3.lat;
                    k3cVar2._long = k3cVar3._long;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -3;
            c2.business_location = null;
        }
        getConnectionsManager().sendRequest(tLMethod, new yj6(this, (byte) 0));
        getMessagesStorage().r2(c2, false);
    }

    public final void k0() {
        String str;
        f8f f8fVar;
        if (this.s) {
            return;
        }
        l2d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        hub hubVar = c2.business_location;
        this.w = hubVar;
        if (hubVar != null) {
            this.x = hubVar.geo_point;
            str = hubVar.address;
            this.y = str;
        } else {
            this.x = null;
            str = "";
            this.y = "";
        }
        l52 l52Var = this.e;
        if (l52Var != null) {
            this.c = true;
            l52Var.setText(str);
            l52 l52Var2 = this.e;
            l52Var2.setSelection(l52Var2.getText().length());
            this.c = false;
        }
        l0();
        l8f l8fVar = this.a;
        if (l8fVar != null && (f8fVar = l8fVar.j3) != null) {
            f8fVar.O(true);
        }
        this.s = true;
    }

    public final void l0() {
        od0 od0Var;
        int measuredWidth;
        u91 u91Var = this.h;
        if (u91Var != null && (od0Var = this.r) != null) {
            if (this.x != null) {
                u91Var.setAlpha(0.0f);
                this.h.setTranslationY(-nm.M(12.0f));
                if (this.r.getMeasuredWidth() <= 0) {
                    measuredWidth = nm.q.x;
                } else {
                    measuredWidth = this.r.getMeasuredWidth();
                }
                float f = nm.p;
                int i = (int) (measuredWidth / f);
                int min = Math.min(2, (int) Math.ceil(f));
                od0 od0Var2 = this.r;
                k3c k3cVar = this.x;
                od0Var2.q(au5.p(wyf.a(k3cVar.lat, k3cVar._long, 0L, min * i, min * 240, 15, min)), oq1.o(i, "_240"), this.n, null);
                return;
            }
            od0Var.setImageBitmap(null);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        boolean z2;
        if (this.x == null && TextUtils.isEmpty(this.y)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0() && !z2) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fj6.M0(2131743250, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131752633, null);
                alertDialog$Builder.j(fj6.M0(2131754169, null), new rj6(this, (byte) 1));
                alertDialog$Builder.g(fj6.M0(2131747112, null), new rj6(this, (byte) 2));
                showDialog(zeVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
