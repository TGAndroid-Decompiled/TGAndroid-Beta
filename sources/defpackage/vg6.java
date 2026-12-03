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
public final class vg6 extends e implements as7 {
    public boolean E;
    public int F;
    public boolean G;
    public qfc a;
    public era b;
    public boolean c;
    public FrameLayout d;
    public o52 e;
    public FrameLayout f;
    public ng6 h;
    public zk2 n;
    public kc0 r;
    public boolean s;
    public TLRPC.TL_businessLocation w;
    public TLRPC.GeoPoint x;
    public String y;

    public vg6() {
        super(null);
        this.F = -4;
    }

    public final void Z(boolean z) {
        boolean z2;
        if (this.b != null) {
            this.b.a(a0(), z);
            qfc qfcVar = this.a;
            if (qfcVar != null && qfcVar.g3 != null) {
                boolean z3 = this.G;
                if (this.w != null && (this.x != null || !TextUtils.isEmpty(this.y))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z3 != z2) {
                    this.a.g3.O(true);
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
                wx0.APP_ERROR.a();
                o52 o52Var = this.e;
                int i = -this.F;
                this.F = i;
                pl.C3(i, o52Var, null);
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
        getConnectionsManager().sendRequest(updatebusinesslocation, new ig6(this, (byte) 0));
        getMessagesStorage().m2(Y1, false);
    }

    public final void c0() {
        String str;
        lfc lfcVar;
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
        o52 o52Var = this.e;
        if (o52Var != null) {
            this.c = true;
            o52Var.setText(str);
            o52 o52Var2 = this.e;
            o52Var2.setSelection(o52Var2.getText().length());
            this.c = false;
        }
        d0();
        qfc qfcVar = this.a;
        if (qfcVar != null && (lfcVar = qfcVar.g3) != null) {
            lfcVar.O(true);
        }
        this.s = true;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(qf6.M0(2131752671, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv5(this, (byte) 4));
        this.b = this.simpleActionBar.B(1, qf6.M0(2131745659, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        o52 o52Var = new o52(this, getParentActivity());
        this.e = o52Var;
        o52Var.setTextSize(1, 17.0f);
        uub.D(this.e, wtb.H6, null);
        o52 o52Var2 = this.e;
        int i = wtb.G6;
        uub.X(o52Var2, i, null);
        this.e.setBackgroundDrawable(null);
        int i2 = 5;
        this.e.setMaxLines(5);
        this.e.setSingleLine(false);
        this.e.setPadding(0, 0, pl.M(42.0f), 0);
        o52 o52Var3 = this.e;
        if (!qf6.a0) {
            i2 = 3;
        }
        o52Var3.setGravity(i2 | 48);
        this.e.setInputType(180225);
        this.e.setHint(qf6.M0(2131752670, null));
        uub.v(this.e, i, null);
        this.e.setCursorSize(pl.M(19.0f));
        this.e.setCursorWidth(1.5f);
        this.e.addTextChangedListener(new b7(this, (byte) 26));
        this.e.setFilters(new InputFilter[]{new lg6((byte) 0)});
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.addView(this.e, sye.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.d;
        int i3 = wtb.d6;
        uub.h(i3, getResourceProvider(), frameLayout3);
        o52 o52Var4 = this.e;
        if (o52Var4 != null) {
            this.c = true;
            o52Var4.setText(this.y);
            o52 o52Var5 = this.e;
            o52Var5.setSelection(o52Var5.getText().length());
            this.c = false;
        }
        this.r = new kc0((byte) 6, context, this);
        cmb c = nr3.c(0.2f, wtb.Gc);
        stb resourceProvider = getResourceProvider();
        c.m = i;
        c.o = resourceProvider;
        c.t = true;
        c.k = this.r.getImageReceiver();
        zk2 zk2Var = new zk2(c);
        this.n = zk2Var;
        zk2Var.setCallback(this.r);
        uub.h(i3, getResourceProvider(), this.r);
        this.h = new ng6(this, context);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.f = frameLayout4;
        frameLayout4.addView(this.r, sye.c(-1.0f, -1));
        this.f.addView(this.h, sye.d(-2, -2.0f, 17, 0.0f, -31.0f, 0.0f, 0.0f));
        d0();
        qfc qfcVar = new qfc(this, new ax4(this, (byte) 15), new bg6(this, (byte) 0), null);
        this.a = qfcVar;
        qfcVar.y1();
        this.a.setSectionsDrawBackground(true);
        qfc qfcVar2 = this.a;
        qfcVar2.g3.r = false;
        frameLayout.addView(qfcVar2, sye.c(-1.0f, -1));
        c0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        kc0 kc0Var;
        int measuredWidth;
        ng6 ng6Var = this.h;
        if (ng6Var != null && (kc0Var = this.r) != null) {
            if (this.x != null) {
                ng6Var.setAlpha(0.0f);
                this.h.setTranslationY(-pl.M(12.0f));
                if (this.r.getMeasuredWidth() <= 0) {
                    measuredWidth = pl.q.x;
                } else {
                    measuredWidth = this.r.getMeasuredWidth();
                }
                float f = pl.p;
                int i = (int) (measuredWidth / f);
                int min = Math.min(2, (int) Math.ceil(f));
                kc0 kc0Var2 = this.r;
                TLRPC.GeoPoint geoPoint = this.x;
                kc0Var2.q(er5.p(b4d.a(geoPoint.lat, geoPoint._long, 0L, min * i, min * 240, 15, min)), dq1.o(i, "_240"), this.n, null);
                return;
            }
            kc0Var.setImageBitmap(null);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.E0) {
            c0();
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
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
                String M0 = qf6.M0(2131743474, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131752663, null);
                alertDialog$Builder.j(qf6.M0(2131754201, null), new bg6(this, (byte) 1));
                alertDialog$Builder.g(qf6.M0(2131747294, null), new bg6(this, (byte) 2));
                showDialog(qdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.E0);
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
