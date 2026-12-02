package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class nf3 implements yhc, jb9, pi7 {
    public final byte a;
    public final sf3 b;

    public nf3(sf3 sf3Var, byte b) {
        this.a = b;
        this.b = sf3Var;
    }

    @Override
    public final void c(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf3.c(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        sf3 sf3Var = this.b;
        hdc G = sf3Var.O1.G(i - 1);
        if (G != null) {
            rf3 rf3Var = sf3Var.b2;
            rf3 rf3Var2 = sf3Var.a2;
            rf3 rf3Var3 = sf3Var.Z1;
            rf3 rf3Var4 = sf3Var.c2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = sf3Var.n2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !sf3Var.g2;
                sf3Var.g2 = z2;
                ((aqb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    rf3Var3.g(i5);
                } else if (i4 == 1) {
                    rf3Var2.g(i5);
                    sf3Var.W0();
                } else if (i2 == 3) {
                    rf3Var.g(i5);
                    sf3Var.W0();
                } else if (i4 == 2) {
                    rf3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sf3Var.getContext());
                        String M0 = ue6.M0(2131743361, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131743360, null);
                        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                        hdVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        sf3Var.X0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        sf3Var.X0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        sf3Var.X0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        sf3Var.X0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        sf3Var.X0();
                    }
                    sf3Var.O1.O(true);
                } else if (i3 == 40) {
                    sf3Var.p2 = !sf3Var.p2;
                    sf3Var.N0();
                    sf3Var.O1.O(true);
                    sf3Var.y0();
                } else if (i2 == 100) {
                    sf3Var.s2 = false;
                    boolean z3 = !sf3Var.t2;
                    sf3Var.t2 = z3;
                    sf3Var.u2 = z3;
                    sf3Var.N0();
                    sf3Var.O1.O(true);
                    sf3Var.y0();
                    sf3Var.W0();
                } else if (i3 == 38) {
                    boolean z4 = sf3Var.X1;
                    sf3Var.X1 = !z4;
                    if (!z4) {
                        zArr = sf3Var.e2;
                    } else {
                        zArr = sf3Var.d2;
                    }
                    if (rf3Var4.g != 0) {
                        rf3Var4.e = zArr;
                        rf3Var4.h();
                        rf3Var4.i();
                    }
                    sf3Var.O1.O(true);
                    sf3Var.X0();
                }
            } else if (i2 == 0) {
                rf3Var3.f();
            } else if (i2 == 1) {
                rf3Var2.f();
                sf3Var.W0();
            } else if (i2 == 3) {
                rf3Var.f();
                sf3Var.W0();
            } else if (i2 == 2) {
                rf3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(sf3Var.getContext());
                    String M02 = ue6.M0(2131743361, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M02;
                    hdVar2.U = ue6.M0(2131743360, null);
                    alertDialog$Builder2.j(ue6.M0(2131747545, null), null);
                    hdVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    sf3Var.X0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        sf3Var.X0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        sf3Var.X0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        sf3Var.X0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        sf3Var.X0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        sf3Var.X0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        sf3Var.X0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            sf3Var.X0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !sf3Var.m2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                sf3Var.X0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= sf3Var.O1.E.size()) {
                                        break;
                                    }
                                    hdc G2 = sf3Var.O1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        zc9 L = sf3Var.j1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -sf3Var.w2;
                                            sf3Var.w2 = f3;
                                            gl.B3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                jx0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            sf3Var.X0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                sf3Var.t2 = !sf3Var.t2;
                                sf3Var.W0();
                            } else if (i2 == 102) {
                                sf3Var.u2 = !sf3Var.u2;
                                sf3Var.S0();
                            }
                        }
                        z = true;
                    }
                }
                sf3Var.O1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        sf3 sf3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(ov1.ga(j));
                }
                sf3Var.dismiss();
                return;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(ov1.ga(j));
                }
                sf3Var.dismiss();
                return;
        }
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
