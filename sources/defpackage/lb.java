package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lb extends rz0 {
    public hhc O1;
    public TLRPC.TL_channelAdminLogEventsFilter P1;
    public ArrayList Q1;
    public qm6 R1;
    public final boolean S1;
    public final gs0 T1;
    public boolean U1;
    public boolean V1;
    public boolean W1;
    public ig1 X1;
    public int Y1;

    public lb(e eVar, TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter, qm6 qm6Var, boolean z) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        this.P1 = new TLRPC.TL_channelAdminLogEventsFilter();
        this.U1 = false;
        this.V1 = false;
        this.W1 = false;
        this.q1 = 0.35f;
        F();
        int i = svb.i5;
        int w0 = svb.w0(i, this.H0);
        this.Y1 = w0;
        o0(w0);
        O0();
        this.t1 = true;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = this.P1;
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
        if (qm6Var != null) {
            this.R1 = qm6Var.clone();
        }
        this.S1 = z;
        this.O1.O(false);
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        this.j1.setOnItemClickListener(new m0(this, (byte) 5));
        gs0 gs0Var = new gs0(getContext(), this.H0, (ce9) null);
        this.T1 = gs0Var;
        gs0Var.setClickable(true);
        gs0Var.setOrientation(1);
        gs0Var.setPadding(ul.M(10.0f), ul.M(10.0f), ul.M(10.0f), ul.M(10.0f));
        qwb.h(i, this.H0, gs0Var);
        g61 g61Var = new g61(this.H0, getContext(), true);
        g61Var.f();
        g61Var.i(fg6.M0(2131750961, null), false, true);
        g61Var.setOnClickListener(new k1(this, (byte) 6));
        gs0Var.addView(g61Var, n0f.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.addView(gs0Var, n0f.f(-2.0f, -1, 87, i2, 0, i2, 0));
        ce9 ce9Var = this.j1;
        int i3 = this.s0;
        ce9Var.setPadding(i3, 0, i3, ul.M(68.0f));
        this.j1.y1();
    }

    @Override
    public final boolean A() {
        return !this.j1.canScrollVertically(-1);
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, true, new c(this, (byte) 6), this.H0);
        this.O1 = hhcVar;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131751037, null);
    }

    public final String T0(int i) {
        int i2;
        int i3;
        int i4;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.P1;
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
        boolean z = this.S1;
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
        this.Q1 = arrayList;
        if (arrayList != null && this.R1 == null) {
            this.R1 = new qm6();
            ArrayList arrayList2 = this.Q1;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long n = ai3.n(((TLRPC.ChannelParticipant) obj).peer);
                this.R1.k(n, qh7.s1(this.a).X1(Long.valueOf(n)));
            }
        }
        hhc hhcVar = this.O1;
        if (hhcVar != null) {
            hhcVar.O(true);
        }
    }

    @Override
    public final void j0(float f) {
        super.j0(f);
        this.T1.setTranslationY(-f);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int w0 = svb.w0(svb.i5, this.H0);
            if (w0 != this.Y1) {
                this.Y1 = w0;
                o0(w0);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
