package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bg3 implements bkf, gb9, qi7 {
    public final byte a;
    public final gg3 b;

    public bg3(gg3 gg3Var, byte b) {
        this.a = b;
        this.b = gg3Var;
    }

    @Override
    public final void d(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg3.d(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        gg3 gg3Var = this.b;
        aff G = gg3Var.R1.G(i - 1);
        if (G != null) {
            fg3 fg3Var = gg3Var.e2;
            fg3 fg3Var2 = gg3Var.d2;
            fg3 fg3Var3 = gg3Var.c2;
            fg3 fg3Var4 = gg3Var.f2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = gg3Var.q2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !gg3Var.j2;
                gg3Var.j2 = z2;
                ((ure) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    fg3Var3.g(i5);
                } else if (i4 == 1) {
                    fg3Var2.g(i5);
                    gg3Var.X0();
                } else if (i2 == 3) {
                    fg3Var.g(i5);
                    gg3Var.X0();
                } else if (i4 == 2) {
                    fg3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gg3Var.getContext());
                        String M0 = rf6.M0(2131743132, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        bfVar.X = rf6.M0(2131743131, null);
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        bfVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        gg3Var.Y0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        gg3Var.Y0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        gg3Var.Y0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        gg3Var.Y0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        gg3Var.Y0();
                    }
                    gg3Var.R1.O(true);
                } else if (i3 == 40) {
                    gg3Var.s2 = !gg3Var.s2;
                    gg3Var.O0();
                    gg3Var.R1.O(true);
                    gg3Var.y0();
                } else if (i2 == 100) {
                    gg3Var.v2 = false;
                    boolean z3 = !gg3Var.w2;
                    gg3Var.w2 = z3;
                    gg3Var.x2 = z3;
                    gg3Var.O0();
                    gg3Var.R1.O(true);
                    gg3Var.y0();
                    gg3Var.X0();
                } else if (i3 == 38) {
                    boolean z4 = gg3Var.a2;
                    gg3Var.a2 = !z4;
                    if (!z4) {
                        zArr = gg3Var.h2;
                    } else {
                        zArr = gg3Var.g2;
                    }
                    if (fg3Var4.g != 0) {
                        fg3Var4.e = zArr;
                        fg3Var4.h();
                        fg3Var4.i();
                    }
                    gg3Var.R1.O(true);
                    gg3Var.Y0();
                }
            } else if (i2 == 0) {
                fg3Var3.f();
            } else if (i2 == 1) {
                fg3Var2.f();
                gg3Var.X0();
            } else if (i2 == 3) {
                fg3Var.f();
                gg3Var.X0();
            } else if (i2 == 2) {
                fg3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gg3Var.getContext());
                    String M02 = rf6.M0(2131743132, null);
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M02;
                    bfVar2.X = rf6.M0(2131743131, null);
                    alertDialog$Builder2.j(rf6.M0(2131747363, null), null);
                    bfVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    gg3Var.Y0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        gg3Var.Y0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        gg3Var.Y0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        gg3Var.Y0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        gg3Var.Y0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        gg3Var.Y0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        gg3Var.Y0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            gg3Var.Y0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !gg3Var.p2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                gg3Var.Y0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= gg3Var.R1.H.size()) {
                                        break;
                                    }
                                    aff G2 = gg3Var.R1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        rc9 N = gg3Var.m1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -gg3Var.z2;
                                            gg3Var.z2 = f3;
                                            pm.F3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                dy0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            gg3Var.Y0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                gg3Var.w2 = !gg3Var.w2;
                                gg3Var.X0();
                            } else if (i2 == 102) {
                                gg3Var.x2 = !gg3Var.x2;
                                gg3Var.T0();
                            }
                        }
                        z = true;
                    }
                }
                gg3Var.R1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        gg3 gg3Var = this.b;
        switch (b) {
            case 5:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(wu1.ra(j));
                }
                gg3Var.dismiss();
                return;
            default:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.presentFragment(wu1.ra(j));
                }
                gg3Var.dismiss();
                return;
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
