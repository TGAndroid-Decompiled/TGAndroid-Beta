package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ve2 extends t99 {
    public final Context c;
    public boolean d;
    public final we2 e;

    public ve2(we2 we2Var, Context context) {
        this.e = we2Var;
        if (we2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        TLRPC.Chat chat;
        int i = xa9Var.f;
        we2 we2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = we2Var.Q;
        int i2 = we2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = we2Var.O;
        if (!we2Var.x.creator || ((i2 != 0 && (i2 != 2 || !we2Var.L)) || i != 4 || xa9Var.b() != we2Var.f0)) {
            if (we2Var.J) {
                if ((i2 == 0 || i2 == 2) && i == 4) {
                    int b = xa9Var.b();
                    if (b == we2Var.X) {
                        if (!tL_chatAdminRights.add_admins && ((chat = we2Var.x) == null || !chat.creator)) {
                            return false;
                        }
                    } else if (i2 != 2 || we2Var.L) {
                        if (b == we2Var.Y) {
                            if (tL_chatAdminRights.change_info) {
                                if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !we2Var.F) {
                                    return false;
                                }
                            } else {
                                return false;
                            }
                        } else if (b == we2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        } else {
                            if (b == we2Var.a0) {
                                return tL_chatAdminRights.manage_direct_messages;
                            }
                            if (b == we2Var.b0) {
                                return tL_chatAdminRights.manage_welcome_messages;
                            }
                            if (b == we2Var.c0) {
                                return tL_chatAdminRights.edit_messages;
                            }
                            if (b == we2Var.d0) {
                                return tL_chatAdminRights.delete_messages;
                            }
                            if (b == we2Var.L0) {
                                return tL_chatAdminRights.manage_call;
                            }
                            if (b == we2Var.e0) {
                                return tL_chatAdminRights.add_admins;
                            }
                            if (b == we2Var.f0) {
                                return tL_chatAdminRights.anonymous;
                            }
                            if (b == we2Var.g0) {
                                return tL_chatAdminRights.ban_users;
                            }
                            if (b == we2Var.h0) {
                                return tL_chatAdminRights.invite_users;
                            }
                            if (b == we2Var.i0) {
                                if (tL_chatAdminRights.pin_messages) {
                                    if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                        return false;
                                    }
                                } else {
                                    return false;
                                }
                            } else if (b == we2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            } else {
                                if (b == we2Var.n0) {
                                    return tL_chatAdminRights.manage_topics;
                                }
                                if (b == we2Var.V0) {
                                    return tL_chatAdminRights.post_stories;
                                }
                                if (b == we2Var.W0) {
                                    return tL_chatAdminRights.edit_stories;
                                }
                                if (b == we2Var.X0) {
                                    return tL_chatAdminRights.delete_stories;
                                }
                                if (b == we2Var.o0) {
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
        return this.e.W;
    }

    @Override
    public final long c(int i) {
        we2 we2Var = this.e;
        if (we2Var.E == 2) {
            if (i == we2Var.X) {
                return 1L;
            }
            if (i == we2Var.Y) {
                return 2L;
            }
            if (i == we2Var.Z) {
                return 3L;
            }
            if (i == we2Var.c0) {
                return 4L;
            }
            if (i == we2Var.d0) {
                return 5L;
            }
            if (i == we2Var.e0) {
                return 6L;
            }
            if (i == we2Var.f0) {
                return 7L;
            }
            if (i == we2Var.g0) {
                return 8L;
            }
            if (i == we2Var.h0) {
                return 9L;
            }
            if (i == we2Var.i0) {
                return 10L;
            }
            if (i == we2Var.p0) {
                return 11L;
            }
            if (i == we2Var.q0) {
                return 12L;
            }
            if (i == we2Var.r0) {
                return 13L;
            }
            if (i == we2Var.s0) {
                return 14L;
            }
            if (i == we2Var.t0) {
                return 15L;
            }
            if (i == we2Var.u0) {
                return 16L;
            }
            if (i == we2Var.v0) {
                return 17L;
            }
            if (i == we2Var.w0) {
                return 18L;
            }
            if (i == we2Var.x0) {
                return 19L;
            }
            if (i == we2Var.z0) {
                return 20L;
            }
            if (i == we2Var.C0) {
                return 21L;
            }
            if (i == we2Var.I0) {
                return 22L;
            }
            if (i == we2Var.J0) {
                return 23L;
            }
            if (i == we2Var.K0) {
                return 24L;
            }
            if (i == we2Var.L0) {
                return 25L;
            }
            if (i == we2Var.M0) {
                return 26L;
            }
            if (i == we2Var.N0) {
                return 27L;
            }
            if (i == we2Var.y0) {
                return 28L;
            }
            if (i == we2Var.n0) {
                return 29L;
            }
            if (i == we2Var.D0) {
                return 30L;
            }
            if (i == we2Var.F0) {
                return 31L;
            }
            if (i == we2Var.E0) {
                return 32L;
            }
            if (i == we2Var.G0) {
                return 33L;
            }
            if (i == we2Var.H0) {
                return 34L;
            }
            if (i == we2Var.A0) {
                return 35L;
            }
            if (i == we2Var.O0) {
                return 36L;
            }
            if (i == we2Var.Q0) {
                return 37L;
            }
            if (i == we2Var.R0) {
                return 38L;
            }
            if (i == we2Var.S0) {
                return 39L;
            }
            if (i == we2Var.T0) {
                return 40L;
            }
            if (i == we2Var.V0) {
                return 41L;
            }
            if (i == we2Var.W0) {
                return 42L;
            }
            if (i == we2Var.X0) {
                return 43L;
            }
            if (i == we2Var.a0) {
                return 44L;
            }
            if (i == we2Var.j0) {
                return 45L;
            }
            if (i == we2Var.k0) {
                return 46L;
            }
            if (i == we2Var.l0) {
                return 47L;
            }
            if (i == we2Var.m0) {
                return 48L;
            }
            if (i == we2Var.o0) {
                return 49L;
            }
            if (i == we2Var.b0) {
                return 50L;
            }
            return 0L;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        we2 we2Var = this.e;
        if (i != we2Var.I0 && i != we2Var.K0 && i != we2Var.J0 && i != we2Var.C0 && i != we2Var.D0 && i != we2Var.F0 && i != we2Var.E0 && i != we2Var.H0 && i != we2Var.G0 && i != we2Var.k0 && i != we2Var.Q0 && i != we2Var.R0 && i != we2Var.S0 && i != we2Var.V0 && i != we2Var.W0 && i != we2Var.X0) {
            if (i != we2Var.A0 && i != we2Var.O0 && i != we2Var.T0) {
                if (i == 0) {
                    return 0;
                }
                if (i != 1 && i != we2Var.p0 && i != we2Var.r0 && i != we2Var.M0 && i != we2Var.t0) {
                    if (i != 2 && i != we2Var.v0) {
                        if (i != we2Var.Y && i != we2Var.Z && i != we2Var.a0 && i != we2Var.c0 && i != we2Var.d0 && i != we2Var.e0 && i != we2Var.g0 && i != we2Var.h0 && i != we2Var.i0 && i != we2Var.j0 && i != we2Var.z0 && i != we2Var.f0 && i != we2Var.L0 && i != we2Var.X && i != we2Var.n0 && i != we2Var.l0 && i != we2Var.o0 && i != we2Var.b0) {
                            if (i == we2Var.s0 || i == we2Var.x0 || i == we2Var.m0) {
                                return 1;
                            }
                            if (i == we2Var.N0) {
                                return 6;
                            }
                            if (i == we2Var.w0) {
                                return 11;
                            }
                            if (i != we2Var.y0) {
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
    public final void t(defpackage.xa9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve2.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View wdcVar;
        View fh5Var;
        int i2;
        int i3;
        wqb wqbVar;
        Context context = this.c;
        we2 we2Var = this.e;
        switch (i) {
            case 0:
                wdcVar = new wdc(context, null);
                asb.h(brb.d6, null, wdcVar);
                break;
            case 1:
                wdcVar = new job(context);
                break;
            case 2:
            default:
                wdcVar = new rpb(context);
                asb.h(brb.d6, null, wdcVar);
                break;
            case 3:
                fh5Var = new fh5(this.c, brb.L6, 21, 15, true, null);
                asb.h(brb.d6, null, fh5Var);
                wdcVar = fh5Var;
                break;
            case 4:
            case 9:
                wdcVar = new wnb(context);
                asb.h(brb.d6, null, wdcVar);
                break;
            case 5:
                wdcVar = new kfa(context, (mk9) null);
                break;
            case 6:
                wdcVar = new dob(null, context, false);
                asb.h(brb.d6, null, wdcVar);
                break;
            case 7:
                lk8 lk8Var = new lk8(context, 0, null, null);
                asb.h(brb.d6, null, lk8Var);
                lk8Var.c(new b7(this, (byte) 13));
                wdcVar = lk8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                we2Var.d = frameLayout;
                int i4 = brb.a7;
                asb.h(i4, null, frameLayout);
                we2Var.e = new FrameLayout(context);
                jo joVar = new jo(context, true, false, false);
                we2Var.f = joVar;
                joVar.setTypeface(hm.o());
                we2Var.f.setTextColor(-1);
                we2Var.f.setTextSize(hm.L(14.0f));
                we2Var.f.setGravity(17);
                jo joVar2 = we2Var.f;
                StringBuilder sb = new StringBuilder(nd6.M0(2131754452, null));
                sb.append(" ");
                if (we2Var.L) {
                    i2 = 2131754451;
                } else {
                    i2 = 2131754450;
                }
                sb.append(nd6.M0(i2, null));
                joVar2.setText(sb.toString());
                we2Var.e.addView(we2Var.f, dve.e(-2, -2, 17));
                we2Var.e.setBackground(sqb.f(brb.Fi, 4.0f));
                we2Var.e.setOnClickListener(new l81(this, (byte) 15));
                we2Var.d.addView(we2Var.e, dve.d(-1, 48.0f, 119, 14.0f, 28.0f, 14.0f, 14.0f));
                we2Var.d.setLayoutParams(new ja9(-1, -2));
                View view = new View(context);
                asb.h(i4, null, view);
                we2Var.d.setClipChildren(false);
                we2Var.d.setClipToPadding(false);
                we2Var.d.addView(view, dve.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                wdcVar = we2Var.d;
                break;
            case 10:
                ai2 ai2Var = new ai2(this.c, 4, 21, false, we2Var.getResourceProvider());
                ai2Var.setPad(1);
                ai2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ai2Var.getCheckBoxRound().b(brb.V6, brb.g7, brb.k7);
                ai2Var.setEnabled(true);
                asb.h(brb.d6, null, ai2Var);
                wdcVar = ai2Var;
                break;
            case 11:
                i3 = ((e) we2Var).currentAccount;
                wqbVar = ((e) we2Var).resourceProvider;
                fh5Var = new tmb(i3, -we2Var.s, wqbVar, this.c);
                wdcVar = fh5Var;
                break;
        }
        return new xa9(wdcVar);
    }

    @Override
    public final void y(xa9 xa9Var) {
        int b = xa9Var.b();
        we2 we2Var = this.e;
        if (b == we2Var.v0) {
            we2Var.r0(xa9Var.a);
        }
    }

    @Override
    public final void z(xa9 xa9Var) {
        int b = xa9Var.b();
        we2 we2Var = this.e;
        if (b == we2Var.w0 && we2Var.getParentActivity() != null) {
            hm.t1(we2Var.getParentActivity().getCurrentFocus());
        }
    }
}
