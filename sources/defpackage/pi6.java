package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class pi6 extends e implements zu7 {
    public boolean E;
    public int F;
    public boolean G;
    public gic a;
    public aua b;
    public boolean c;
    public FrameLayout d;
    public w52 e;
    public FrameLayout f;
    public hi6 h;
    public hl2 n;
    public uc0 r;
    public boolean s;
    public TLRPC.TL_businessLocation w;
    public TLRPC.GeoPoint x;
    public String y;

    public pi6() {
        super(null);
        this.F = -4;
    }

    public final void Z(boolean z) {
        boolean z2;
        if (this.b != null) {
            this.b.a(a0(), z);
            gic gicVar = this.a;
            if (gicVar != null && gicVar.h3 != null) {
                boolean z3 = this.G;
                if (this.w != null && (this.x != null || !TextUtils.isEmpty(this.y))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z3 != z2) {
                    this.a.h3.O(true);
                }
            }
        }
    }

    public final boolean a0() {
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

    public final void b0() {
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
            if (!a0()) {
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
                gy0.APP_ERROR.a();
                w52 w52Var = this.e;
                int i = -this.F;
                this.F = i;
                bm.D3(i, w52Var, null);
                return;
            }
        }
        this.b.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
        if (!z) {
            if (this.x != null) {
                updatebusinesslocation.flags |= 2;
                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                updatebusinesslocation.geo_point = tL_inputGeoPoint;
                TLRPC.GeoPoint geoPoint = this.x;
                tL_inputGeoPoint.lat = geoPoint.lat;
                tL_inputGeoPoint._long = geoPoint._long;
            }
            updatebusinesslocation.flags |= 1;
            updatebusinesslocation.address = this.y;
            if (Y1 != null) {
                Y1.flags2 |= 2;
                TLRPC.TL_businessLocation tL_businessLocation = new TLRPC.TL_businessLocation();
                Y1.business_location = tL_businessLocation;
                tL_businessLocation.address = this.y;
                if (this.x != null) {
                    tL_businessLocation.flags |= 1;
                    tL_businessLocation.geo_point = new TLRPC.TL_geoPoint();
                    TLRPC.GeoPoint geoPoint2 = Y1.business_location.geo_point;
                    TLRPC.GeoPoint geoPoint3 = this.x;
                    geoPoint2.lat = geoPoint3.lat;
                    geoPoint2._long = geoPoint3._long;
                }
            }
        } else if (Y1 != null) {
            Y1.flags2 &= -3;
            Y1.business_location = null;
        }
        getConnectionsManager().sendRequest(updatebusinesslocation, new ci6(this, (byte) 0));
        getMessagesStorage().m2(Y1, false);
    }

    public final void c0() {
        String str;
        bic bicVar;
        if (this.s) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TLRPC.TL_businessLocation tL_businessLocation = Y1.business_location;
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
        w52 w52Var = this.e;
        if (w52Var != null) {
            this.c = true;
            w52Var.setText(str);
            w52 w52Var2 = this.e;
            w52Var2.setSelection(w52Var2.getText().length());
            this.c = false;
        }
        d0();
        gic gicVar = this.a;
        if (gicVar != null && (bicVar = gicVar.h3) != null) {
            bicVar.O(true);
        }
        this.s = true;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131752672, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 4));
        this.b = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        w52 w52Var = new w52(this, getParentActivity());
        this.e = w52Var;
        w52Var.setTextSize(1, 17.0f);
        lxb.D(this.e, nwb.H6, null);
        w52 w52Var2 = this.e;
        int i = nwb.G6;
        lxb.X(w52Var2, i, null);
        this.e.setBackgroundDrawable(null);
        int i2 = 5;
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, bm.M(42.0f), 0);
        w52 w52Var3 = this.e;
        if (!kh6.a0) {
            i2 = 3;
        }
        w52Var3.setGravity(i2 | 48);
        this.e.setInputType(180225);
        this.e.setHint(kh6.M0(2131752671, null));
        lxb.v(this.e, i, null);
        this.e.setCursorSize(bm.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new d7(this, (byte) 28));
        this.e.setFilters(new InputFilter[]{new fi6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, k1f.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i3 = nwb.d6;
        lxb.h(i3, getResourceProvider(), frameLayout3);
        w52 w52Var4 = this.e;
        if (w52Var4 != null) {
            this.c = true;
            w52Var4.setText(this.y);
            w52 w52Var5 = this.e;
            w52Var5.setSelection(w52Var5.getText().length());
            this.c = false;
        }
        this.r = new uc0((byte) 6, context, this);
        tob c = vr3.c(0.2f, nwb.Gc);
        iwb resourceProvider = getResourceProvider();
        c.m = i;
        c.o = resourceProvider;
        c.t = true;
        c.k = this.r.getImageReceiver();
        hl2 hl2Var = new hl2(c);
        this.n = hl2Var;
        hl2Var.setCallback(this.r);
        lxb.h(i3, getResourceProvider(), this.r);
        this.h = new hi6(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, k1f.c(-1.0f, -1));
        this.f.addView(this.h, k1f.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        d0();
        gic gicVar = new gic(this, new sx4(this, (byte) 15), new vh6(this, (byte) 0), null);
        this.a = gicVar;
        gicVar.y1();
        this.a.setSectionsDrawBackground(true);
        gic gicVar2 = this.a;
        gicVar2.h3.r = false;
        frameLayout.addView(gicVar2, k1f.c(-1.0f, -1));
        c0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        uc0 uc0Var;
        int measuredWidth;
        hi6 hi6Var = this.h;
        if (hi6Var != null && (uc0Var = this.r) != null) {
            if (this.x != null) {
                hi6Var.setAlpha(0.0f);
                this.h.setTranslationY(-bm.M(12.0f));
                if (this.r.getMeasuredWidth() <= 0) {
                    measuredWidth = bm.q.x;
                } else {
                    measuredWidth = this.r.getMeasuredWidth();
                }
                float f = bm.p;
                int i = (int) (measuredWidth / f);
                int min = Math.min(2, (int) Math.ceil(f));
                uc0 uc0Var2 = this.r;
                TLRPC.GeoPoint geoPoint = this.x;
                uc0Var2.q(ws5.p(q6d.a(geoPoint.lat, geoPoint._long, 0L, min * i, min * 240, 15, min)), nq1.p(i, "_240"), this.n, null);
                return;
            }
            uc0Var.setImageBitmap(null);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.G0) {
            c0();
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !a0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        boolean z2;
        if (this.x == null && TextUtils.isEmpty(this.y)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (a0() && !z2) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = kh6.M0(2131743423, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131752664, null);
                alertDialog$Builder.j(kh6.M0(2131754201, null), new vh6(this, (byte) 1));
                alertDialog$Builder.g(kh6.M0(2131747246, null), new vh6(this, (byte) 2));
                showDialog(deVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.G0);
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
