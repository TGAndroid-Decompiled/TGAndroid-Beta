package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ayb extends e implements kr7 {
    public vec a;
    public LinearLayout b;
    public z55 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Z(ArrayList arrayList, qec qecVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        cyb b = cyb.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            qecVar.V();
            String M0 = ue6.M0(2131743763, null);
            hdc hdcVar = new hdc(9);
            hdcVar.d = -1;
            hdcVar.m = M0;
            hdcVar.M(this.h);
            arrayList.add(hdcVar);
            qecVar.U();
            arrayList.add(hdc.D(ue6.a0(null, null, 2131743762, b.d(this.n, true))));
        }
        qecVar.V();
        if (!z) {
            pp1.o(2131743761, null, arrayList);
        }
        boolean z3 = true;
        int i = 0;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            TLRPC.TL_timezone tL_timezone = (TLRPC.TL_timezone) arrayList2.get(i);
            CharSequence e = cyb.e(tL_timezone, false);
            if (z) {
                String replace = gl.J3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = gl.J3(this.e).toLowerCase();
                if (nm9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = gl.v1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = cyb.f(tL_timezone);
            hdc hdcVar2 = new hdc(10);
            hdcVar2.d = i;
            hdcVar2.m = e;
            hdcVar2.o = f;
            hdcVar2.M(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            hdcVar2.g = z2;
            arrayList.add(hdcVar2);
            z3 = false;
            i++;
        }
        qecVar.U();
        if (z3) {
            arrayList.add(hdc.m(this.b));
        } else {
            arrayList.add(hdc.D(null));
        }
    }

    public final void a0(hdc hdcVar, View view) {
        if (hdcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                z55 z55Var = this.c;
                if (z55Var != null) {
                    z55Var.a(str);
                }
            }
            ((bqb) view).setChecked(this.h);
            this.a.g3.O(true);
        } else if (view.isEnabled()) {
            cyb b = cyb.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = hdcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(hdcVar.d)).id;
                    this.n = str2;
                    z55 z55Var2 = this.c;
                    if (z55Var2 != null) {
                        z55Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.x(true);
                    }
                    this.a.g3.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131743759, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 20));
        sqa a = this.simpleActionBar.F().a(1, 2131232506);
        a.N();
        a.E0 = new b20(this, (byte) 23);
        a.setSearchFieldHint(ue6.M0(2131745554, null));
        FrameLayout frameLayout = new FrameLayout(context);
        vec vecVar = new vec(this, new h9b(this, (byte) 7), new ioa(this, (byte) 29), null);
        this.a = vecVar;
        vecVar.x1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, vxe.c(-1.0f, -1));
        this.a.setOnScrollListener(new x5b(this, (byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(gl.M(500.0f));
        ne0 ne0Var = new ne0(context);
        ne0Var.getImageReceiver().A1 = false;
        nv6.d0(this.currentAccount).f2(ne0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(ne0Var, vxe.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(ue6.M0(2131743760, null));
        cub.X(textView, etb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, vxe.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vec vecVar;
        qec qecVar;
        if (i == or7.s3 && (vecVar = this.a) != null && (qecVar = vecVar.g3) != null) {
            qecVar.O(true);
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = cyb.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, or7.s3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.s3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
