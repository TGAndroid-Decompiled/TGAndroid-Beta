package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rg3 implements jlc, we9, gl7 {
    public final byte a;
    public final wg3 b;

    public rg3(wg3 wg3Var, byte b) {
        this.a = b;
        this.b = wg3Var;
    }

    @Override
    public final void b(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg3.b(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        wg3 wg3Var = this.b;
        sgc G = wg3Var.O1.G(i - 1);
        if (G != null) {
            vg3 vg3Var = wg3Var.b2;
            vg3 vg3Var2 = wg3Var.a2;
            vg3 vg3Var3 = wg3Var.Z1;
            vg3 vg3Var4 = wg3Var.c2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = wg3Var.n2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !wg3Var.g2;
                wg3Var.g2 = z2;
                ((jtb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    vg3Var3.g(i5);
                } else if (i4 == 1) {
                    vg3Var2.g(i5);
                    wg3Var.W0();
                } else if (i2 == 3) {
                    vg3Var.g(i5);
                    wg3Var.W0();
                } else if (i4 == 2) {
                    vg3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg3Var.getContext());
                        String M0 = kh6.M0(2131743307, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131743306, null);
                        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                        deVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        wg3Var.X0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        wg3Var.X0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        wg3Var.X0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        wg3Var.X0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        wg3Var.X0();
                    }
                    wg3Var.O1.O(true);
                } else if (i3 == 40) {
                    wg3Var.p2 = !wg3Var.p2;
                    wg3Var.N0();
                    wg3Var.O1.O(true);
                    wg3Var.y0();
                } else if (i2 == 100) {
                    wg3Var.s2 = false;
                    boolean z3 = !wg3Var.t2;
                    wg3Var.t2 = z3;
                    wg3Var.u2 = z3;
                    wg3Var.N0();
                    wg3Var.O1.O(true);
                    wg3Var.y0();
                    wg3Var.W0();
                } else if (i3 == 38) {
                    boolean z4 = wg3Var.X1;
                    wg3Var.X1 = !z4;
                    if (!z4) {
                        zArr = wg3Var.e2;
                    } else {
                        zArr = wg3Var.d2;
                    }
                    if (vg3Var4.g != 0) {
                        vg3Var4.e = zArr;
                        vg3Var4.h();
                        vg3Var4.i();
                    }
                    wg3Var.O1.O(true);
                    wg3Var.X0();
                }
            } else if (i2 == 0) {
                vg3Var3.f();
            } else if (i2 == 1) {
                vg3Var2.f();
                wg3Var.W0();
            } else if (i2 == 3) {
                vg3Var.f();
                wg3Var.W0();
            } else if (i2 == 2) {
                vg3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wg3Var.getContext());
                    String M02 = kh6.M0(2131743307, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    deVar2.U = kh6.M0(2131743306, null);
                    alertDialog$Builder2.j(kh6.M0(2131747497, null), null);
                    deVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    wg3Var.X0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        wg3Var.X0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        wg3Var.X0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        wg3Var.X0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        wg3Var.X0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        wg3Var.X0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        wg3Var.X0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            wg3Var.X0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !wg3Var.m2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                wg3Var.X0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= wg3Var.O1.E.size()) {
                                        break;
                                    }
                                    sgc G2 = wg3Var.O1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        ig9 L = wg3Var.j1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -wg3Var.w2;
                                            wg3Var.w2 = f3;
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
                            wg3Var.X0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                wg3Var.t2 = !wg3Var.t2;
                                wg3Var.W0();
                            } else if (i2 == 102) {
                                wg3Var.u2 = !wg3Var.u2;
                                wg3Var.S0();
                            }
                        }
                        z = true;
                    }
                }
                wg3Var.O1.O(z);
            }
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        wg3 wg3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(kw1.ga(j));
                }
                wg3Var.dismiss();
                return;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(kw1.ga(j));
                }
                wg3Var.dismiss();
                return;
        }
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
