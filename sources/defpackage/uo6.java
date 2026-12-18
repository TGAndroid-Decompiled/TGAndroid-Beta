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
public final class uo6 extends e implements r18 {
    public boolean H;
    public int I;
    public boolean J;
    public qsc a;
    public c3b b;
    public boolean c;
    public FrameLayout d;
    public u62 e;
    public FrameLayout f;
    public mo6 h;
    public wm2 n;
    public gd0 r;
    public boolean s;
    public TLRPC.TL_businessLocation w;
    public TLRPC.GeoPoint x;
    public String y;

    public uo6() {
        super(null);
        this.I = -4;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131752673, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 4));
        this.b = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        u62 u62Var = new u62(this, getParentActivity());
        this.e = u62Var;
        u62Var.setTextSize(1, 17.0f);
        m7c.D(this.e, j6c.B6, null);
        u62 u62Var2 = this.e;
        int i = j6c.A6;
        m7c.X(u62Var2, i, null);
        this.e.setBackgroundDrawable(null);
        int i2 = 5;
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, cm.M(42.0f), 0);
        u62 u62Var3 = this.e;
        if (!on6.a0) {
            i2 = 3;
        }
        u62Var3.setGravity(i2 | 48);
        this.e.setInputType(180225);
        this.e.setHint(on6.M0(2131752672, null));
        m7c.v(this.e, i, null);
        this.e.setCursorSize(cm.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new d7(this, (byte) 28));
        this.e.setFilters(new InputFilter[]{new ko6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, zdf.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i3 = j6c.X5;
        m7c.h(i3, getResourceProvider(), frameLayout3);
        u62 u62Var4 = this.e;
        if (u62Var4 != null) {
            this.c = true;
            u62Var4.setText(this.y);
            u62 u62Var5 = this.e;
            u62Var5.setSelection(u62Var5.getText().length());
            this.c = false;
        }
        this.r = new gd0((byte) 6, context, this);
        oyb c = av3.c(0.2f, j6c.Ac);
        f6c resourceProvider = getResourceProvider();
        c.l = i;
        c.n = resourceProvider;
        c.s = true;
        c.j = this.r.getImageReceiver();
        wm2 wm2Var = new wm2(c);
        this.n = wm2Var;
        wm2Var.setCallback(this.r);
        m7c.h(i3, getResourceProvider(), this.r);
        this.h = new mo6(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, zdf.c(-1.0f, -1));
        this.f.addView(this.h, zdf.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        k0();
        qsc qscVar = new qsc(this, new k25(this, (byte) 15), new ao6(this, (byte) 0), null);
        this.a = qscVar;
        qscVar.y1();
        this.a.setSectionsDrawBackground(true);
        qsc qscVar2 = this.a;
        qscVar2.k3.r = false;
        frameLayout.addView(qscVar2, zdf.c(-1.0f, -1));
        j0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.G0) {
            j0();
        }
    }

    public final void g0(boolean z) {
        boolean z2;
        if (this.b != null) {
            this.b.a(h0(), z);
            qsc qscVar = this.a;
            if (qscVar != null && qscVar.k3 != null) {
                boolean z3 = this.J;
                if (this.w != null && (this.x != null || !TextUtils.isEmpty(this.y))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z3 != z2) {
                    this.a.k3.O(true);
                }
            }
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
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
                uy0.APP_ERROR.a();
                u62 u62Var = this.e;
                int i = -this.I;
                this.I = i;
                cm.D3(i, u62Var, null);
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
        getConnectionsManager().sendRequest(updatebusinesslocation, new ho6(this, (byte) 0));
        getMessagesStorage().p2(Y1, false);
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
        ksc kscVar;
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
        u62 u62Var = this.e;
        if (u62Var != null) {
            this.c = true;
            u62Var.setText(str);
            u62 u62Var2 = this.e;
            u62Var2.setSelection(u62Var2.getText().length());
            this.c = false;
        }
        k0();
        qsc qscVar = this.a;
        if (qscVar != null && (kscVar = qscVar.k3) != null) {
            kscVar.O(true);
        }
        this.s = true;
    }

    public final void k0() {
        gd0 gd0Var;
        int measuredWidth;
        mo6 mo6Var = this.h;
        if (mo6Var != null && (gd0Var = this.r) != null) {
            if (this.x != null) {
                mo6Var.setAlpha(0.0f);
                this.h.setTranslationY(-cm.M(12.0f));
                if (this.r.getMeasuredWidth() <= 0) {
                    measuredWidth = cm.q.x;
                } else {
                    measuredWidth = this.r.getMeasuredWidth();
                }
                float f = cm.p;
                int i = (int) (measuredWidth / f);
                int min = Math.min(2, (int) Math.ceil(f));
                gd0 gd0Var2 = this.r;
                TLRPC.GeoPoint geoPoint = this.x;
                gd0Var2.q(qy5.p(vid.a(geoPoint.lat, geoPoint._long, 0L, min * i, min * 240, 15, min)), fr1.o(i, "_240"), this.n, null);
                return;
            }
            gd0Var.setImageBitmap(null);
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
                String M0 = on6.M0(2131743357, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131752665, null);
                alertDialog$Builder.j(on6.M0(2131754201, null), new ao6(this, (byte) 1));
                alertDialog$Builder.g(on6.M0(2131747186, null), new ao6(this, (byte) 2));
                showDialog(eeVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.G0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
