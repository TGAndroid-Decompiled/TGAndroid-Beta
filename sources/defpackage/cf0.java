package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class cf0 extends e implements uv7 {
    public int H;
    public int I;
    public int J;
    public pta a;
    public t4f b;
    public k61 c;
    public boolean d;
    public boolean e;
    public int f;
    public qrb h;
    public byte n;
    public boolean r;
    public boolean s;
    public boolean w;
    public byte x;
    public int y;

    @Override
    public final View createView(Context context) {
        asb asbVar;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 7));
        this.a = this.simpleActionBar.D(1, ki6.M0(2131745508, null), null, null);
        h0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        k61 k61Var = new k61(this, new qz(this, (byte) 11));
        this.c = k61Var;
        k61Var.h = this.s;
        qrb qrbVar = this.h;
        if (qrbVar == null) {
            asbVar = null;
        } else {
            asbVar = qrbVar.recipients;
        }
        k61Var.j(asbVar);
        t4f t4fVar = new t4f(this, new d(this, (byte) 14), new af0(this, (byte) 0), null);
        this.b = t4fVar;
        t4fVar.z1();
        this.b.setSectionsDrawBackground(true);
        t4f t4fVar2 = this.b;
        t4fVar2.j3.r = false;
        frameLayout.addView(t4fVar2, nqh.c(-1.0f, -1));
        l0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        o4f o4fVar;
        if (i == yv7.H1) {
            t4f t4fVar = this.b;
            if (t4fVar != null && (o4fVar = t4fVar.j3) != null) {
                o4fVar.O(true);
            }
            h0(true);
        } else if (i == yv7.G0) {
            l0();
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(j0(), z);
    }

    public final void i0(ArrayList arrayList, o4f o4fVar) {
        boolean z;
        boolean z2;
        String M0 = ki6.M0(2131752781, null);
        String M02 = ki6.M0(2131752778, null);
        d3f d3fVar = new d3f(2);
        d3fVar.m = M0;
        d3fVar.p = M02;
        d3fVar.n = "RestrictedEmoji";
        d3fVar.o = "💤";
        arrayList.add(d3fVar);
        d3f i = d3f.i(1, ki6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(d3f.E(null));
        if (this.r) {
            p99 d = q99.f(this.currentAccount).d("away");
            if (d != null) {
                d3f d3fVar2 = new d3f(17);
                d3fVar2.H = d;
                arrayList.add(d3fVar2);
            } else {
                d3f c = d3f.c(2, 2131232036, ki6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(d3f.E(null));
            arrayList.add(d3f.v(ki6.M0(2131752773, null)));
            d3f y = d3f.y(3, ki6.M0(2131752772, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            y.N(z);
            arrayList.add(y);
            if (this.d) {
                d3f y2 = d3f.y(4, ki6.M0(2131752765, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y2.N(z2);
                arrayList.add(y2);
            }
            d3f y3 = d3f.y(5, ki6.M0(2131752771, null));
            if (this.x == 2) {
                z3 = true;
            }
            y3.N(z3);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(d3f.E(null));
                arrayList.add(d3f.v(ki6.M0(2131752773, null)));
                arrayList.add(d3f.f(ki6.M0(2131752767, null), ki6.Q(this.I), 8));
                arrayList.add(d3f.f(ki6.M0(2131752770, null), ki6.Q(this.J), 9));
            }
            arrayList.add(d3f.E(null));
            d3f i2 = d3f.i(10, ki6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(d3f.E(ki6.M0(2131752774, null)));
            arrayList.add(d3f.v(ki6.M0(2131752631, null)));
            d3f y4 = d3f.y(6, ki6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            d3f y5 = d3f.y(7, ki6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(d3f.E(null));
            this.c.a(arrayList, o4fVar, true);
            arrayList.add(d3f.E(null));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        boolean z;
        k61 k61Var;
        if (this.e) {
            boolean z2 = this.r;
            qrb qrbVar = this.h;
            if (qrbVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 == z) {
                if (z2 && qrbVar != null) {
                    if (qrbVar.recipients.exclude_selected == this.s && ((k61Var = this.c) == null || !k61Var.g())) {
                        byte b = this.n;
                        byte b2 = this.x;
                        if (b != b2 || this.h.offline_only != this.w || (b2 == 2 && (this.y != this.I || this.H != this.J))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void k0() {
        if (!this.a.y.f) {
            if (!j0()) {
                finishFragment();
                return;
            }
            p99 d = q99.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    oy0.APP_ERROR.a();
                    View K1 = this.b.K1(2);
                    int i = -this.f;
                    this.f = i;
                    nm.F3(i, K1, null);
                    t4f t4fVar = this.b;
                    t4fVar.E0(t4fVar.J1(2));
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            rzc c2 = getMessagesController().c2(getUserConfig().e());
            ?? tLMethod = new TLMethod();
            if (this.r) {
                TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
                tLMethod.message = tL_inputBusinessAwayMessage;
                tL_inputBusinessAwayMessage.offline_only = this.w;
                tL_inputBusinessAwayMessage.shortcut_id = d.a;
                tL_inputBusinessAwayMessage.recipients = this.c.e();
                byte b = this.x;
                if (b == 0) {
                    tLMethod.message.schedule = new TLObject();
                } else if (b == 1) {
                    tLMethod.message.schedule = new TLObject();
                } else if (b == 2) {
                    ?? tLObject = new TLObject();
                    tLObject.start_date = this.I;
                    tLObject.end_date = this.J;
                    tLMethod.message.schedule = tLObject;
                }
                if (c2 != null) {
                    c2.flags2 |= 8;
                    ?? tLObject2 = new TLObject();
                    c2.business_away_message = tLObject2;
                    tLObject2.offline_only = this.w;
                    tLObject2.shortcut_id = d.a;
                    tLObject2.recipients = this.c.f();
                    c2.business_away_message.schedule = tLMethod.message.schedule;
                }
            } else if (c2 != null) {
                c2.flags2 &= -9;
                c2.business_away_message = null;
            }
            getConnectionsManager().sendRequest(tLMethod, new fg(this, (byte) 2));
            getMessagesStorage().q2(c2, false);
        }
    }

    public final void l0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf0.l0():void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (j0()) {
            if (z) {
                if (!this.r) {
                    k0();
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ki6.M0(2131743284, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131752763, null);
                alertDialog$Builder.j(ki6.M0(2131754169, null), new af0(this, (byte) 1));
                alertDialog$Builder.g(ki6.M0(2131747145, null), new af0(this, (byte) 2));
                showDialog(zeVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.H1);
        getNotificationCenter().b(this, yv7.G0);
        q99.f(this.currentAccount).h();
        l0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.H1);
        getNotificationCenter().n(this, yv7.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
