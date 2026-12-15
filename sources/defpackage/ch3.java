package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ch3 implements cnc, tf9, ul7 {
    public final byte a;
    public final hh3 b;

    public ch3(hh3 hh3Var, byte b) {
        this.a = b;
        this.b = hh3Var;
    }

    @Override
    public final void b(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch3.b(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        hh3 hh3Var = this.b;
        iic G = hh3Var.O1.G(i - 1);
        if (G != null) {
            gh3 gh3Var = hh3Var.b2;
            gh3 gh3Var2 = hh3Var.a2;
            gh3 gh3Var3 = hh3Var.Z1;
            gh3 gh3Var4 = hh3Var.c2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = hh3Var.n2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !hh3Var.g2;
                hh3Var.g2 = z2;
                ((bvb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    gh3Var3.g(i5);
                } else if (i4 == 1) {
                    gh3Var2.g(i5);
                    hh3Var.W0();
                } else if (i2 == 3) {
                    gh3Var.g(i5);
                    hh3Var.W0();
                } else if (i4 == 2) {
                    gh3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh3Var.getContext());
                        String M0 = ii6.M0(2131743277, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = ii6.M0(2131743276, null);
                        alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                        deVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        hh3Var.X0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        hh3Var.X0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        hh3Var.X0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        hh3Var.X0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        hh3Var.X0();
                    }
                    hh3Var.O1.O(true);
                } else if (i3 == 40) {
                    hh3Var.p2 = !hh3Var.p2;
                    hh3Var.N0();
                    hh3Var.O1.O(true);
                    hh3Var.y0();
                } else if (i2 == 100) {
                    hh3Var.s2 = false;
                    boolean z3 = !hh3Var.t2;
                    hh3Var.t2 = z3;
                    hh3Var.u2 = z3;
                    hh3Var.N0();
                    hh3Var.O1.O(true);
                    hh3Var.y0();
                    hh3Var.W0();
                } else if (i3 == 38) {
                    boolean z4 = hh3Var.X1;
                    hh3Var.X1 = !z4;
                    if (!z4) {
                        zArr = hh3Var.e2;
                    } else {
                        zArr = hh3Var.d2;
                    }
                    if (gh3Var4.g != 0) {
                        gh3Var4.e = zArr;
                        gh3Var4.h();
                        gh3Var4.i();
                    }
                    hh3Var.O1.O(true);
                    hh3Var.X0();
                }
            } else if (i2 == 0) {
                gh3Var3.f();
            } else if (i2 == 1) {
                gh3Var2.f();
                hh3Var.W0();
            } else if (i2 == 3) {
                gh3Var.f();
                hh3Var.W0();
            } else if (i2 == 2) {
                gh3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(hh3Var.getContext());
                    String M02 = ii6.M0(2131743277, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    deVar2.U = ii6.M0(2131743276, null);
                    alertDialog$Builder2.j(ii6.M0(2131747473, null), null);
                    deVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    hh3Var.X0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        hh3Var.X0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        hh3Var.X0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        hh3Var.X0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        hh3Var.X0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        hh3Var.X0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        hh3Var.X0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            hh3Var.X0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !hh3Var.m2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                hh3Var.X0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= hh3Var.O1.E.size()) {
                                        break;
                                    }
                                    iic G2 = hh3Var.O1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        fh9 M = hh3Var.j1.M(i6 + 1);
                                        if (M != null) {
                                            View view2 = M.a;
                                            float f3 = -hh3Var.w2;
                                            hh3Var.w2 = f3;
                                            bm.D3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                gy0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            hh3Var.X0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                hh3Var.t2 = !hh3Var.t2;
                                hh3Var.W0();
                            } else if (i2 == 102) {
                                hh3Var.u2 = !hh3Var.u2;
                                hh3Var.S0();
                            }
                        }
                        z = true;
                    }
                }
                hh3Var.O1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        hh3 hh3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(gw1.da(j));
                }
                hh3Var.dismiss();
                return;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(gw1.da(j));
                }
                hh3Var.dismiss();
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
