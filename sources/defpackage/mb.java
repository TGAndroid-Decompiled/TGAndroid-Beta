package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mb extends sz0 {
    public kgf R1;
    public wpb S1;
    public ArrayList T1;
    public bm6 U1;
    public final boolean V1;
    public final os0 W1;
    public boolean X1;
    public boolean Y1;
    public boolean Z1;
    public dg1 a2;
    public int b2;

    public mb(e eVar, wpb wpbVar, bm6 bm6Var, boolean z) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        this.S1 = new TLObject();
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = false;
        this.t1 = 0.35f;
        D();
        int i = ave.c5;
        int u0 = ave.u0(i, this.K0);
        this.b2 = u0;
        o0(u0);
        P0();
        this.w1 = true;
        wpb wpbVar2 = this.S1;
        if (wpbVar != null) {
            wpbVar2.join = wpbVar.join;
            wpbVar2.leave = wpbVar.leave;
            wpbVar2.edit_rank = wpbVar.edit_rank;
            wpbVar2.invite = wpbVar.invite;
            wpbVar2.ban = wpbVar.ban;
            wpbVar2.unban = wpbVar.unban;
            wpbVar2.kick = wpbVar.kick;
            wpbVar2.unkick = wpbVar.unkick;
            wpbVar2.promote = wpbVar.promote;
            wpbVar2.demote = wpbVar.demote;
            wpbVar2.info = wpbVar.info;
            wpbVar2.settings = wpbVar.settings;
            wpbVar2.pinned = wpbVar.pinned;
            wpbVar2.edit = wpbVar.edit;
            wpbVar2.delete = wpbVar.delete;
            wpbVar2.group_call = wpbVar.group_call;
            wpbVar2.invites = wpbVar.invites;
        } else {
            wpbVar2.join = true;
            wpbVar2.leave = true;
            wpbVar2.edit_rank = true;
            wpbVar2.invite = true;
            wpbVar2.ban = true;
            wpbVar2.unban = true;
            wpbVar2.kick = true;
            wpbVar2.unkick = true;
            wpbVar2.promote = true;
            wpbVar2.demote = true;
            wpbVar2.info = true;
            wpbVar2.settings = true;
            wpbVar2.pinned = true;
            wpbVar2.edit = true;
            wpbVar2.delete = true;
            wpbVar2.group_call = true;
            wpbVar2.invites = true;
        }
        if (bm6Var != null) {
            this.U1 = bm6Var.clone();
        }
        this.V1 = z;
        this.R1.O(false);
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        this.m1.setOnItemClickListener(new l0(this, (byte) 5));
        os0 os0Var = new os0(getContext(), this.K0, (rb9) null);
        this.W1 = os0Var;
        os0Var.setClickable(true);
        os0Var.setOrientation(1);
        os0Var.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(10.0f));
        bwe.h(i, this.K0, os0Var);
        k61 k61Var = new k61(this.K0, getContext(), true);
        k61Var.f();
        k61Var.i(rf6.M0(2131750926, null), false, true);
        k61Var.setOnClickListener(new j1(this, (byte) 6));
        os0Var.addView(k61Var, g2i.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(os0Var, g2i.f(-2.0f, -1, 87, i2, 0, i2, 0));
        rb9 rb9Var = this.m1;
        int i3 = this.v0;
        rb9Var.setPadding(i3, 0, i3, pm.M(68.0f));
        this.m1.z1();
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new d(this, (byte) 6), this.K0);
        this.R1 = kgfVar;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131751002, null);
    }

    public final String U0(int i) {
        int i2;
        int i3;
        int i4;
        wpb wpbVar = this.S1;
        int i5 = 0;
        if (i != 0) {
            if (i != 1) {
                return ((wpbVar.delete ? 1 : 0) + (wpbVar.edit ? 1 : 0) + (wpbVar.pinned ? 1 : 0)) + "/3";
            }
            StringBuilder sb = new StringBuilder();
            if (wpbVar.info || wpbVar.settings) {
                i5 = 1;
            }
            sb.append(i5 + (wpbVar.invites ? 1 : 0) + (wpbVar.group_call ? 1 : 0));
            sb.append("/3");
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        if (!wpbVar.promote && !wpbVar.demote) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        boolean z = this.V1;
        if (z && (wpbVar.kick || wpbVar.ban || wpbVar.unkick || wpbVar.unban)) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        int i6 = i2 + i3;
        if (wpbVar.invite || wpbVar.join) {
            i5 = 1;
        }
        sb2.append(i6 + i5 + (wpbVar.leave ? 1 : 0) + (wpbVar.edit_rank ? 1 : 0));
        sb2.append("/");
        if (z) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        sb2.append(i4);
        return sb2.toString();
    }

    public final void V0(ArrayList arrayList) {
        this.T1 = arrayList;
        if (arrayList != null && this.U1 == null) {
            this.U1 = new bm6();
            ArrayList arrayList2 = this.T1;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long n = nth.n(((TLRPC.ChannelParticipant) obj).peer);
                this.U1.k(n, gg7.w1(this.a).b2(Long.valueOf(n)));
            }
        }
        kgf kgfVar = this.R1;
        if (kgfVar != null) {
            kgfVar.O(true);
        }
    }

    @Override
    public final void j0(float f) {
        super.j0(f);
        this.W1.setTranslationY(-f);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = ave.u0(ave.c5, this.K0);
            if (u0 != this.b2) {
                this.b2 = u0;
                o0(u0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return !this.m1.canScrollVertically(-1);
    }
}
