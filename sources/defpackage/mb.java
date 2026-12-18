package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mb extends k01 {
    public ksc R1;
    public TLRPC.TL_channelAdminLogEventsFilter S1;
    public ArrayList T1;
    public cu6 U1;
    public final boolean V1;
    public final at0 W1;
    public boolean X1;
    public boolean Y1;
    public boolean Z1;
    public ih1 a2;
    public int b2;

    public mb(e eVar, TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter, cu6 cu6Var, boolean z) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        this.S1 = new TLRPC.TL_channelAdminLogEventsFilter();
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = false;
        this.t1 = 0.35f;
        D();
        int i = j6c.c5;
        int u0 = j6c.u0(i, this.K0);
        this.b2 = u0;
        n0(u0);
        O0();
        this.w1 = true;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = this.S1;
        if (tL_channelAdminLogEventsFilter != null) {
            tL_channelAdminLogEventsFilter2.join = tL_channelAdminLogEventsFilter.join;
            tL_channelAdminLogEventsFilter2.leave = tL_channelAdminLogEventsFilter.leave;
            tL_channelAdminLogEventsFilter2.edit_rank = tL_channelAdminLogEventsFilter.edit_rank;
            tL_channelAdminLogEventsFilter2.invite = tL_channelAdminLogEventsFilter.invite;
            tL_channelAdminLogEventsFilter2.ban = tL_channelAdminLogEventsFilter.ban;
            tL_channelAdminLogEventsFilter2.unban = tL_channelAdminLogEventsFilter.unban;
            tL_channelAdminLogEventsFilter2.kick = tL_channelAdminLogEventsFilter.kick;
            tL_channelAdminLogEventsFilter2.unkick = tL_channelAdminLogEventsFilter.unkick;
            tL_channelAdminLogEventsFilter2.promote = tL_channelAdminLogEventsFilter.promote;
            tL_channelAdminLogEventsFilter2.demote = tL_channelAdminLogEventsFilter.demote;
            tL_channelAdminLogEventsFilter2.info = tL_channelAdminLogEventsFilter.info;
            tL_channelAdminLogEventsFilter2.settings = tL_channelAdminLogEventsFilter.settings;
            tL_channelAdminLogEventsFilter2.pinned = tL_channelAdminLogEventsFilter.pinned;
            tL_channelAdminLogEventsFilter2.edit = tL_channelAdminLogEventsFilter.edit;
            tL_channelAdminLogEventsFilter2.delete = tL_channelAdminLogEventsFilter.delete;
            tL_channelAdminLogEventsFilter2.group_call = tL_channelAdminLogEventsFilter.group_call;
            tL_channelAdminLogEventsFilter2.invites = tL_channelAdminLogEventsFilter.invites;
        } else {
            tL_channelAdminLogEventsFilter2.join = true;
            tL_channelAdminLogEventsFilter2.leave = true;
            tL_channelAdminLogEventsFilter2.edit_rank = true;
            tL_channelAdminLogEventsFilter2.invite = true;
            tL_channelAdminLogEventsFilter2.ban = true;
            tL_channelAdminLogEventsFilter2.unban = true;
            tL_channelAdminLogEventsFilter2.kick = true;
            tL_channelAdminLogEventsFilter2.unkick = true;
            tL_channelAdminLogEventsFilter2.promote = true;
            tL_channelAdminLogEventsFilter2.demote = true;
            tL_channelAdminLogEventsFilter2.info = true;
            tL_channelAdminLogEventsFilter2.settings = true;
            tL_channelAdminLogEventsFilter2.pinned = true;
            tL_channelAdminLogEventsFilter2.edit = true;
            tL_channelAdminLogEventsFilter2.delete = true;
            tL_channelAdminLogEventsFilter2.group_call = true;
            tL_channelAdminLogEventsFilter2.invites = true;
        }
        if (cu6Var != null) {
            this.U1 = cu6Var.clone();
        }
        this.V1 = z;
        this.R1.O(false);
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        this.m1.setOnItemClickListener(new l0(this, (byte) 5));
        at0 at0Var = new at0(getContext(), this.K0, (bn9) null);
        this.W1 = at0Var;
        at0Var.setClickable(true);
        at0Var.setOrientation(1);
        at0Var.setPadding(cm.M(10.0f), cm.M(10.0f), cm.M(10.0f), cm.M(10.0f));
        m7c.h(i, this.K0, at0Var);
        f71 f71Var = new f71(this.K0, getContext(), true);
        f71Var.f();
        f71Var.i(on6.M0(2131750962, null), false, true);
        f71Var.setOnClickListener(new j1(this, (byte) 6));
        at0Var.addView(f71Var, zdf.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(at0Var, zdf.f(-2.0f, -1, 87, i2, 0, i2, 0));
        bn9 bn9Var = this.m1;
        int i3 = this.v0;
        bn9Var.setPadding(i3, 0, i3, cm.M(68.0f));
        this.m1.y1();
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, true, new c(this, (byte) 6), this.K0);
        this.R1 = kscVar;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131751038, null);
    }

    public final String T0(int i) {
        int i2;
        int i3;
        int i4;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.S1;
        int i5 = 0;
        if (i != 0) {
            if (i != 1) {
                return ((tL_channelAdminLogEventsFilter.delete ? 1 : 0) + (tL_channelAdminLogEventsFilter.edit ? 1 : 0) + (tL_channelAdminLogEventsFilter.pinned ? 1 : 0)) + "/3";
            }
            StringBuilder sb = new StringBuilder();
            if (tL_channelAdminLogEventsFilter.info || tL_channelAdminLogEventsFilter.settings) {
                i5 = 1;
            }
            sb.append(i5 + (tL_channelAdminLogEventsFilter.invites ? 1 : 0) + (tL_channelAdminLogEventsFilter.group_call ? 1 : 0));
            sb.append("/3");
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        if (!tL_channelAdminLogEventsFilter.promote && !tL_channelAdminLogEventsFilter.demote) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        boolean z = this.V1;
        if (z && (tL_channelAdminLogEventsFilter.kick || tL_channelAdminLogEventsFilter.ban || tL_channelAdminLogEventsFilter.unkick || tL_channelAdminLogEventsFilter.unban)) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i6 = i2 + i3;
        if (tL_channelAdminLogEventsFilter.invite || tL_channelAdminLogEventsFilter.join) {
            i5 = 1;
        }
        sb2.append(i6 + i5 + (tL_channelAdminLogEventsFilter.leave ? 1 : 0) + (tL_channelAdminLogEventsFilter.edit_rank ? 1 : 0));
        sb2.append("/");
        if (z) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        sb2.append(i4);
        return sb2.toString();
    }

    public final void U0(ArrayList arrayList) {
        this.T1 = arrayList;
        if (arrayList != null && this.U1 == null) {
            this.U1 = new cu6();
            ArrayList arrayList2 = this.T1;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long n = gl3.n(((TLRPC.ChannelParticipant) obj).peer);
                this.U1.k(n, ep7.s1(this.a).X1(Long.valueOf(n)));
            }
        }
        ksc kscVar = this.R1;
        if (kscVar != null) {
            kscVar.O(true);
        }
    }

    @Override
    public final void i0(float f) {
        super.i0(f);
        this.W1.setTranslationY(-f);
    }

    @Override
    public final void k0() {
        try {
            super.k0();
            int u0 = j6c.u0(j6c.c5, this.K0);
            if (u0 != this.b2) {
                this.b2 = u0;
                n0(u0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return !this.m1.canScrollVertically(-1);
    }
}
