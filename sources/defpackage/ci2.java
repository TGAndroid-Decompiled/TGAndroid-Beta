package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ci2 extends to9 {
    public final Context c;
    public boolean d;
    public final di2 e;

    public ci2(di2 di2Var, Context context) {
        this.e = di2Var;
        if (di2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        TLRPC.Chat chat;
        int i = vp9Var.f;
        di2 di2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = di2Var.T;
        int i2 = di2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = di2Var.R;
        if (!di2Var.x.creator || ((i2 != 0 && (i2 != 2 || !di2Var.O)) || i != 4 || vp9Var.b() != di2Var.i0)) {
            if (di2Var.M) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = vp9Var.b();
                    if (b == di2Var.a0) {
                        if (!tL_chatAdminRights.add_admins && ((chat = di2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || di2Var.O) {
                        if (b == di2Var.b0) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !di2Var.I) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == di2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == di2Var.d0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == di2Var.e0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == di2Var.f0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == di2Var.g0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == di2Var.O0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == di2Var.h0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == di2Var.i0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == di2Var.j0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == di2Var.k0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == di2Var.l0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == di2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == di2Var.q0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == di2Var.Y0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == di2Var.Z0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == di2Var.a1) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == di2Var.r0) {
                                    return tL_chatAdminRights.manage_linked_peers;
                                }
                            }
                        }
                    } else {
                        return false;
                    }
                }
                if (i == 3 || i == 1 || i == 5 || i == 8 || i == 11) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int b() {
        return this.e.Z;
    }

    @Override
    public final long c(int i) {
        di2 di2Var = this.e;
        if (di2Var.H == 2) {
            if (i == di2Var.a0) {
                return 1L;
            }
            if (i == di2Var.b0) {
                return 2L;
            }
            if (i == di2Var.c0) {
                return 3L;
            }
            if (i == di2Var.f0) {
                return 4L;
            }
            if (i == di2Var.g0) {
                return 5L;
            }
            if (i == di2Var.h0) {
                return 6L;
            }
            if (i == di2Var.i0) {
                return 7L;
            }
            if (i == di2Var.j0) {
                return 8L;
            }
            if (i == di2Var.k0) {
                return 9L;
            }
            if (i == di2Var.l0) {
                return 10L;
            }
            if (i == di2Var.s0) {
                return 11L;
            }
            if (i == di2Var.t0) {
                return 12L;
            }
            if (i == di2Var.u0) {
                return 13L;
            }
            if (i == di2Var.v0) {
                return 14L;
            }
            if (i == di2Var.w0) {
                return 15L;
            }
            if (i == di2Var.x0) {
                return 16L;
            }
            if (i == di2Var.y0) {
                return 17L;
            }
            if (i == di2Var.z0) {
                return 18L;
            }
            if (i == di2Var.A0) {
                return 19L;
            }
            if (i == di2Var.C0) {
                return 20L;
            }
            if (i == di2Var.F0) {
                return 21L;
            }
            if (i == di2Var.L0) {
                return 22L;
            }
            if (i == di2Var.M0) {
                return 23L;
            }
            if (i == di2Var.N0) {
                return 24L;
            }
            if (i == di2Var.O0) {
                return 25L;
            }
            if (i == di2Var.P0) {
                return 26L;
            }
            if (i == di2Var.Q0) {
                return 27L;
            }
            if (i == di2Var.B0) {
                return 28L;
            }
            if (i == di2Var.q0) {
                return 29L;
            }
            if (i == di2Var.G0) {
                return 30L;
            }
            if (i == di2Var.I0) {
                return 31L;
            }
            if (i == di2Var.H0) {
                return 32L;
            }
            if (i == di2Var.J0) {
                return 33L;
            }
            if (i == di2Var.K0) {
                return 34L;
            }
            if (i == di2Var.D0) {
                return 35L;
            }
            if (i == di2Var.R0) {
                return 36L;
            }
            if (i == di2Var.T0) {
                return 37L;
            }
            if (i == di2Var.U0) {
                return 38L;
            }
            if (i == di2Var.V0) {
                return 39L;
            }
            if (i == di2Var.W0) {
                return 40L;
            }
            if (i == di2Var.Y0) {
                return 41L;
            }
            if (i == di2Var.Z0) {
                return 42L;
            }
            if (i == di2Var.a1) {
                return 43L;
            }
            if (i == di2Var.d0) {
                return 44L;
            }
            if (i == di2Var.m0) {
                return 45L;
            }
            if (i == di2Var.n0) {
                return 46L;
            }
            if (i == di2Var.o0) {
                return 47L;
            }
            if (i == di2Var.p0) {
                return 48L;
            }
            if (i == di2Var.r0) {
                return 49L;
            }
            if (i == di2Var.e0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        di2 di2Var = this.e;
        if (i != di2Var.L0 && i != di2Var.N0 && i != di2Var.M0 && i != di2Var.F0 && i != di2Var.G0 && i != di2Var.I0 && i != di2Var.H0 && i != di2Var.K0 && i != di2Var.J0 && i != di2Var.n0 && i != di2Var.T0 && i != di2Var.U0 && i != di2Var.V0 && i != di2Var.Y0 && i != di2Var.Z0 && i != di2Var.a1) {
            if (i != di2Var.D0 && i != di2Var.R0 && i != di2Var.W0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != di2Var.s0 && i != di2Var.u0 && i != di2Var.P0 && i != di2Var.w0) {
                    if (i != 2 && i != di2Var.y0) {
                        if (i != di2Var.b0 && i != di2Var.c0 && i != di2Var.d0 && i != di2Var.f0 && i != di2Var.g0 && i != di2Var.h0 && i != di2Var.j0 && i != di2Var.k0 && i != di2Var.l0 && i != di2Var.m0 && i != di2Var.C0 && i != di2Var.i0 && i != di2Var.O0 && i != di2Var.a0 && i != di2Var.q0 && i != di2Var.o0 && i != di2Var.r0 && i != di2Var.e0) {
                            if (i == di2Var.v0 || i == di2Var.A0 || i == di2Var.p0) {
                                return 1;
                            }
                            if (i == di2Var.Q0) {
                                return 6;
                            }
                            if (i == di2Var.z0) {
                                return 11;
                            }
                            if (i != di2Var.B0) {
                                return 2;
                            }
                            return 8;
                        }
                        return 4;
                    }
                    return 3;
                }
                return 5;
            }
            return 9;
        }
        return 10;
    }

    @Override
    public final void t(defpackage.vp9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci2.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View dwcVar;
        View xr5Var;
        int i2;
        int i3;
        h8c h8cVar;
        Context context = this.c;
        di2 di2Var = this.e;
        switch (i) {
            case 0:
                dwcVar = new dwc(context, null);
                n9c.h(l8c.X5, null, dwcVar);
                break;
            case 1:
                dwcVar = new s5c(context);
                break;
            case 2:
            default:
                dwcVar = new b7c(context);
                n9c.h(l8c.X5, null, dwcVar);
                break;
            case 3:
                xr5Var = new xr5(this.c, l8c.F6, 21, 15, true, null);
                n9c.h(l8c.X5, null, xr5Var);
                dwcVar = xr5Var;
                break;
            case 4:
            case 9:
                dwcVar = new f5c(context);
                n9c.h(l8c.X5, null, dwcVar);
                break;
            case 5:
                dwcVar = new qva(context, (dg9) null);
                break;
            case 6:
                dwcVar = new m5c(null, context, false);
                n9c.h(l8c.X5, null, dwcVar);
                break;
            case 7:
                az8 az8Var = new az8(context, 0, null, null);
                n9c.h(l8c.X5, null, az8Var);
                az8Var.d(new d7(this, (byte) 12));
                dwcVar = az8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                di2Var.d = frameLayout;
                int i4 = l8c.U6;
                n9c.h(i4, null, frameLayout);
                di2Var.e = new FrameLayout(context);
                kp kpVar = new kp(context, true, false, false);
                di2Var.f = kpVar;
                kpVar.setTypeface(cn.o());
                di2Var.f.setTextColor(-1);
                di2Var.f.setTextSize(cn.M(14.0f));
                di2Var.f.setGravity(17);
                kp kpVar2 = di2Var.f;
                StringBuilder sb = new StringBuilder(xo6.M0(2131754452, null));
                sb.append(" ");
                if (di2Var.O) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(xo6.M0(i2, null));
                kpVar2.setText(sb.toString());
                di2Var.e.addView(di2Var.f, mgf.e(-2, -2, 17));
                di2Var.e.setBackground(d8c.f(l8c.xi, 4.0f));
                di2Var.e.setOnClickListener(new z91(this, (byte) 16));
                di2Var.d.addView(di2Var.e, mgf.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                di2Var.d.setLayoutParams(new hp9(-1, -2));
                View view = new View(context);
                n9c.h(i4, null, view);
                di2Var.d.setClipChildren(false);
                di2Var.d.setClipToPadding(false);
                di2Var.d.addView(view, mgf.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                dwcVar = di2Var.d;
                break;
            case 10:
                jl2 jl2Var = new jl2(4, 21, di2Var.getResourceProvider(), this.c, false);
                jl2Var.setPad(1);
                jl2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                jl2Var.getCheckBoxRound().b(l8c.P6, l8c.a7, l8c.e7);
                jl2Var.setEnabled(true);
                n9c.h(l8c.X5, null, jl2Var);
                dwcVar = jl2Var;
                break;
            case 11:
                i3 = ((e) di2Var).currentAccount;
                h8cVar = ((e) di2Var).resourceProvider;
                xr5Var = new b4c(i3, -di2Var.s, h8cVar, this.c);
                dwcVar = xr5Var;
                break;
        }
        return new vp9(dwcVar);
    }

    @Override
    public final void y(vp9 vp9Var) {
        int b = vp9Var.b();
        di2 di2Var = this.e;
        if (b == di2Var.y0) {
            di2Var.z0(vp9Var.a);
        }
    }

    @Override
    public final void z(vp9 vp9Var) {
        int b = vp9Var.b();
        di2 di2Var = this.e;
        if (b == di2Var.z0 && di2Var.getParentActivity() != null) {
            cn.x1(di2Var.getParentActivity().getCurrentFocus());
        }
    }
}
