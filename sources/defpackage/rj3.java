package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rj3 implements bwc, qm9, mr7 {
    public final byte a;
    public final wj3 b;

    public rj3(wj3 wj3Var, byte b) {
        this.a = b;
        this.b = wj3Var;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void b(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj3.b(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        wj3 wj3Var = this.b;
        zqc G = wj3Var.R1.G(i - 1);
        if (G != null) {
            vj3 vj3Var = wj3Var.e2;
            vj3 vj3Var2 = wj3Var.d2;
            vj3 vj3Var3 = wj3Var.c2;
            vj3 vj3Var4 = wj3Var.f2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = wj3Var.q2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !wj3Var.j2;
                wj3Var.j2 = z2;
                ((e3c) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    vj3Var3.g(i5);
                } else if (i4 == 1) {
                    vj3Var2.g(i5);
                    wj3Var.W0();
                } else if (i2 == 3) {
                    vj3Var.g(i5);
                    wj3Var.W0();
                } else if (i4 == 2) {
                    vj3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wj3Var.getContext());
                        String M0 = on6.M0(2131743241, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131743240, null);
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        eeVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        wj3Var.X0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        wj3Var.X0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        wj3Var.X0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        wj3Var.X0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        wj3Var.X0();
                    }
                    wj3Var.R1.O(true);
                } else if (i3 == 40) {
                    wj3Var.s2 = !wj3Var.s2;
                    wj3Var.N0();
                    wj3Var.R1.O(true);
                    wj3Var.x0();
                } else if (i2 == 100) {
                    wj3Var.v2 = false;
                    boolean z3 = !wj3Var.w2;
                    wj3Var.w2 = z3;
                    wj3Var.x2 = z3;
                    wj3Var.N0();
                    wj3Var.R1.O(true);
                    wj3Var.x0();
                    wj3Var.W0();
                } else if (i3 == 38) {
                    boolean z4 = wj3Var.a2;
                    wj3Var.a2 = !z4;
                    if (!z4) {
                        zArr = wj3Var.h2;
                    } else {
                        zArr = wj3Var.g2;
                    }
                    if (vj3Var4.g != 0) {
                        vj3Var4.e = zArr;
                        vj3Var4.h();
                        vj3Var4.i();
                    }
                    wj3Var.R1.O(true);
                    wj3Var.X0();
                }
            } else if (i2 == 0) {
                vj3Var3.f();
            } else if (i2 == 1) {
                vj3Var2.f();
                wj3Var.W0();
            } else if (i2 == 3) {
                vj3Var.f();
                wj3Var.W0();
            } else if (i2 == 2) {
                vj3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(wj3Var.getContext());
                    String M02 = on6.M0(2131743241, null);
                    ee eeVar2 = alertDialog$Builder2.a;
                    eeVar2.V = M02;
                    eeVar2.X = on6.M0(2131743240, null);
                    alertDialog$Builder2.j(on6.M0(2131747437, null), null);
                    eeVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    wj3Var.X0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        wj3Var.X0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        wj3Var.X0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        wj3Var.X0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        wj3Var.X0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        wj3Var.X0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        wj3Var.X0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            wj3Var.X0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !wj3Var.p2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                wj3Var.X0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= wj3Var.R1.H.size()) {
                                        break;
                                    }
                                    zqc G2 = wj3Var.R1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        co9 N = wj3Var.m1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -wj3Var.z2;
                                            wj3Var.z2 = f3;
                                            cm.D3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                uy0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            wj3Var.X0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                wj3Var.w2 = !wj3Var.w2;
                                wj3Var.W0();
                            } else if (i2 == 102) {
                                wj3Var.x2 = !wj3Var.x2;
                                wj3Var.S0();
                            }
                        }
                        z = true;
                    }
                }
                wj3Var.R1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        wj3 wj3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(zw1.ka(j));
                }
                wj3Var.dismiss();
                return;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(zw1.ka(j));
                }
                wj3Var.dismiss();
                return;
        }
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
