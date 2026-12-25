package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateBusinessLocation;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class aq6 extends e implements r28 {
    public boolean H;
    public int I;
    public boolean J;
    public ptc a;
    public y3b b;
    public boolean c;
    public FrameLayout d;
    public p72 e;
    public FrameLayout f;
    public sp6 h;
    public xn2 n;
    public ge0 r;
    public boolean s;
    public TLRPC.TL_businessLocation w;
    public TLRPC.GeoPoint x;
    public String y;

    public aq6() {
        super(null);
        this.I = -4;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131752641, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 4));
        this.b = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        p72 p72Var = new p72(this, getParentActivity());
        this.e = p72Var;
        p72Var.setTextSize(1, 17.0f);
        f8c.D(this.e, d7c.B6, null);
        p72 p72Var2 = this.e;
        int i = d7c.A6;
        f8c.X(p72Var2, i, null);
        this.e.setBackgroundDrawable(null);
        int i2 = 5;
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, cn.M(42.0f), 0);
        p72 p72Var3 = this.e;
        if (!uo6.a0) {
            i2 = 3;
        }
        p72Var3.setGravity(i2 | 48);
        this.e.setInputType(180225);
        this.e.setHint(uo6.M0(2131752640, null));
        f8c.v(this.e, i, null);
        this.e.setCursorSize(cn.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new d7(this, (byte) 29));
        this.e.setFilters(new InputFilter[]{new qp6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, eff.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i3 = d7c.X5;
        f8c.h(i3, getResourceProvider(), frameLayout3);
        p72 p72Var4 = this.e;
        if (p72Var4 != null) {
            this.c = true;
            p72Var4.setText(this.y);
            p72 p72Var5 = this.e;
            p72Var5.setSelection(p72Var5.getText().length());
            this.c = false;
        }
        this.r = new ge0((byte) 6, context, this);
        jzb c = fw3.c(0.2f, d7c.Ac);
        z6c resourceProvider = getResourceProvider();
        c.l = i;
        c.n = resourceProvider;
        c.s = true;
        c.j = this.r.getImageReceiver();
        xn2 xn2Var = new xn2(c);
        this.n = xn2Var;
        xn2Var.setCallback(this.r);
        f8c.h(i3, getResourceProvider(), this.r);
        this.h = new sp6(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, eff.c(-1.0f, -1));
        this.f.addView(this.h, eff.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        k0();
        ptc ptcVar = new ptc(this, new m35(this, (byte) 15), new gp6(this, (byte) 0), null);
        this.a = ptcVar;
        ptcVar.z1();
        this.a.setSectionsDrawBackground(true);
        ptc ptcVar2 = this.a;
        ptcVar2.j3.r = false;
        frameLayout.addView(ptcVar2, eff.c(-1.0f, -1));
        j0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.G0) {
            j0();
        }
    }

    public final void g0(boolean z) {
        boolean z2;
        if (this.b != null) {
            this.b.a(h0(), z);
            ptc ptcVar = this.a;
            if (ptcVar != null && ptcVar.j3 != null) {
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

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final boolean h0() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        boolean z5;
        boolean z6;
        TLRPC.GeoPoint geoPoint;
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
        TLRPC.TL_businessLocation tL_businessLocation = this.w;
        if (tL_businessLocation != null && !(tL_businessLocation.geo_point instanceof TLRPC.TL_geoPointEmpty)) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 != z4) {
            return true;
        }
        String str2 = this.y;
        if (tL_businessLocation != null) {
            str = tL_businessLocation.address;
        } else {
            str = "";
        }
        if (!TextUtils.equals(str2, str)) {
            return true;
        }
        TLRPC.GeoPoint geoPoint2 = this.x;
        if (geoPoint2 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        TLRPC.TL_businessLocation tL_businessLocation2 = this.w;
        if (tL_businessLocation2 != null && tL_businessLocation2.geo_point != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z5 != z6) {
            return true;
        }
        if (geoPoint2 == null || (tL_businessLocation2 != null && (geoPoint = tL_businessLocation2.geo_point) != null && ((geoPoint instanceof TLRPC.TL_geoPointEmpty) || (geoPoint2.lat == geoPoint.lat && geoPoint2._long == geoPoint._long)))) {
            return false;
        }
        return true;
    }

    public final void i0() {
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
            if (!h0()) {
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
                sz0.APP_ERROR.a();
                p72 p72Var = this.e;
                int i = -this.I;
                this.I = i;
                cn.E3(i, p72Var, null);
                return;
            }
        }
        this.b.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
        if (!z) {
            if (this.x != null) {
                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                tLMethod_account_updateBusinessLocation.geo_point = tL_inputGeoPoint;
                TLRPC.GeoPoint geoPoint = this.x;
                tL_inputGeoPoint.lat = geoPoint.lat;
                tL_inputGeoPoint._long = geoPoint._long;
            }
            tLMethod_account_updateBusinessLocation.address = this.y;
            if (c2 != null) {
                c2.flags2 |= 2;
                TLRPC.TL_businessLocation tL_businessLocation = new TLRPC.TL_businessLocation();
                c2.business_location = tL_businessLocation;
                tL_businessLocation.address = this.y;
                if (this.x != null) {
                    tL_businessLocation.flags |= 1;
                    tL_businessLocation.geo_point = new TLRPC.TL_geoPoint();
                    TLRPC.GeoPoint geoPoint2 = c2.business_location.geo_point;
                    TLRPC.GeoPoint geoPoint3 = this.x;
                    geoPoint2.lat = geoPoint3.lat;
                    geoPoint2._long = geoPoint3._long;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -3;
            c2.business_location = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new np6(this, (byte) 0));
        getMessagesStorage().p2(c2, false);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !h0();
    }

    public final void j0() {
        String str;
        jtc jtcVar;
        if (this.s) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.TL_businessLocation tL_businessLocation = c2.business_location;
        this.w = tL_businessLocation;
        if (tL_businessLocation != null) {
            this.x = tL_businessLocation.geo_point;
            str = tL_businessLocation.address;
            this.y = str;
        } else {
            this.x = null;
            str = "";
            this.y = "";
        }
        p72 p72Var = this.e;
        if (p72Var != null) {
            this.c = true;
            p72Var.setText(str);
            p72 p72Var2 = this.e;
            p72Var2.setSelection(p72Var2.getText().length());
            this.c = false;
        }
        k0();
        ptc ptcVar = this.a;
        if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
            jtcVar.O(true);
        }
        this.s = true;
    }

    public final void k0() {
        ge0 ge0Var;
        int measuredWidth;
        sp6 sp6Var = this.h;
        if (sp6Var != null && (ge0Var = this.r) != null) {
            if (this.x != null) {
                sp6Var.setAlpha(0.0f);
                this.h.setTranslationY(-cn.M(12.0f));
                if (this.r.getMeasuredWidth() <= 0) {
                    measuredWidth = cn.q.x;
                } else {
                    measuredWidth = this.r.getMeasuredWidth();
                }
                float f = cn.p;
                int i = (int) (measuredWidth / f);
                int min = Math.min(2, (int) Math.ceil(f));
                ge0 ge0Var2 = this.r;
                TLRPC.GeoPoint geoPoint = this.x;
                ge0Var2.q(tz5.p(bkd.a(geoPoint.lat, geoPoint._long, 0L, min * i, min * 240, 15, min)), bs1.o(i, "_240"), this.n, null);
                return;
            }
            ge0Var.setImageBitmap(null);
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
        if (h0() && !z2) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = uo6.M0(2131743284, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131752633, null);
                alertDialog$Builder.j(uo6.M0(2131754169, null), new gp6(this, (byte) 1));
                alertDialog$Builder.g(uo6.M0(2131747145, null), new gp6(this, (byte) 2));
                showDialog(efVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
