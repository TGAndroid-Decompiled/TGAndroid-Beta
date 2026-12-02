package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gg3 implements tic, bc9, jj7 {
    public final byte a;
    public final lg3 b;

    public gg3(lg3 lg3Var, byte b) {
        this.a = b;
        this.b = lg3Var;
    }

    @Override
    public final void c(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg3.c(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        lg3 lg3Var = this.b;
        cec G = lg3Var.O1.G(i - 1);
        if (G != null) {
            kg3 kg3Var = lg3Var.b2;
            kg3 kg3Var2 = lg3Var.a2;
            kg3 kg3Var3 = lg3Var.Z1;
            kg3 kg3Var4 = lg3Var.c2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = lg3Var.n2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !lg3Var.g2;
                lg3Var.g2 = z2;
                ((tqb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    kg3Var3.g(i5);
                } else if (i4 == 1) {
                    kg3Var2.g(i5);
                    lg3Var.W0();
                } else if (i2 == 3) {
                    kg3Var.g(i5);
                    lg3Var.W0();
                } else if (i4 == 2) {
                    kg3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg3Var.getContext());
                        String M0 = pf6.M0(2131743360, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = pf6.M0(2131743359, null);
                        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                        pdVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        lg3Var.X0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        lg3Var.X0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        lg3Var.X0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        lg3Var.X0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        lg3Var.X0();
                    }
                    lg3Var.O1.O(true);
                } else if (i3 == 40) {
                    lg3Var.p2 = !lg3Var.p2;
                    lg3Var.N0();
                    lg3Var.O1.O(true);
                    lg3Var.y0();
                } else if (i2 == 100) {
                    lg3Var.s2 = false;
                    boolean z3 = !lg3Var.t2;
                    lg3Var.t2 = z3;
                    lg3Var.u2 = z3;
                    lg3Var.N0();
                    lg3Var.O1.O(true);
                    lg3Var.y0();
                    lg3Var.W0();
                } else if (i3 == 38) {
                    boolean z4 = lg3Var.X1;
                    lg3Var.X1 = !z4;
                    if (!z4) {
                        zArr = lg3Var.e2;
                    } else {
                        zArr = lg3Var.d2;
                    }
                    if (kg3Var4.g != 0) {
                        kg3Var4.e = zArr;
                        kg3Var4.h();
                        kg3Var4.i();
                    }
                    lg3Var.O1.O(true);
                    lg3Var.X0();
                }
            } else if (i2 == 0) {
                kg3Var3.f();
            } else if (i2 == 1) {
                kg3Var2.f();
                lg3Var.W0();
            } else if (i2 == 3) {
                kg3Var.f();
                lg3Var.W0();
            } else if (i2 == 2) {
                kg3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lg3Var.getContext());
                    String M02 = pf6.M0(2131743360, null);
                    pd pdVar2 = alertDialog$Builder2.a;
                    pdVar2.S = M02;
                    pdVar2.U = pf6.M0(2131743359, null);
                    alertDialog$Builder2.j(pf6.M0(2131747545, null), null);
                    pdVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    lg3Var.X0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        lg3Var.X0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        lg3Var.X0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        lg3Var.X0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        lg3Var.X0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        lg3Var.X0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        lg3Var.X0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            lg3Var.X0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !lg3Var.m2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                lg3Var.X0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= lg3Var.O1.E.size()) {
                                        break;
                                    }
                                    cec G2 = lg3Var.O1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        pd9 L = lg3Var.j1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -lg3Var.w2;
                                            lg3Var.w2 = f3;
                                            ol.B3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                vx0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            lg3Var.X0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                lg3Var.t2 = !lg3Var.t2;
                                lg3Var.W0();
                            } else if (i2 == 102) {
                                lg3Var.u2 = !lg3Var.u2;
                                lg3Var.S0();
                            }
                        }
                        z = true;
                    }
                }
                lg3Var.O1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        lg3 lg3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(bw1.ga(j));
                }
                lg3Var.dismiss();
                return;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(bw1.ga(j));
                }
                lg3Var.dismiss();
                return;
        }
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
