package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rh3 implements g8f, ze9, rl7 {
    public final byte a;
    public final xh3 b;

    public rh3(xh3 xh3Var, byte b) {
        this.a = b;
        this.b = xh3Var;
    }

    @Override
    public final void b(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh3.b(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        xh3 xh3Var = this.b;
        d3f G = xh3Var.R1.G(i - 1);
        if (G != null) {
            wh3 wh3Var = xh3Var.e2;
            wh3 wh3Var2 = xh3Var.d2;
            wh3 wh3Var3 = xh3Var.c2;
            wh3 wh3Var4 = xh3Var.f2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = xh3Var.q2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !xh3Var.j2;
                xh3Var.j2 = z2;
                ((wfe) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    wh3Var3.g(i5);
                } else if (i4 == 1) {
                    wh3Var2.g(i5);
                    xh3Var.X0();
                } else if (i2 == 3) {
                    wh3Var.g(i5);
                    xh3Var.X0();
                } else if (i4 == 2) {
                    wh3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xh3Var.getContext());
                        String M0 = ki6.M0(2131743168, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.M0(2131743167, null);
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                        zeVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        xh3Var.Y0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        xh3Var.Y0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        xh3Var.Y0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        xh3Var.Y0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        xh3Var.Y0();
                    }
                    xh3Var.R1.O(true);
                } else if (i3 == 40) {
                    xh3Var.s2 = !xh3Var.s2;
                    xh3Var.O0();
                    xh3Var.R1.O(true);
                    xh3Var.z0();
                } else if (i2 == 100) {
                    xh3Var.v2 = false;
                    boolean z3 = !xh3Var.w2;
                    xh3Var.w2 = z3;
                    xh3Var.x2 = z3;
                    xh3Var.O0();
                    xh3Var.R1.O(true);
                    xh3Var.z0();
                    xh3Var.X0();
                } else if (i3 == 38) {
                    boolean z4 = xh3Var.a2;
                    xh3Var.a2 = !z4;
                    if (!z4) {
                        zArr = xh3Var.h2;
                    } else {
                        zArr = xh3Var.g2;
                    }
                    if (wh3Var4.g != 0) {
                        wh3Var4.e = zArr;
                        wh3Var4.h();
                        wh3Var4.i();
                    }
                    xh3Var.R1.O(true);
                    xh3Var.Y0();
                }
            } else if (i2 == 0) {
                wh3Var3.f();
            } else if (i2 == 1) {
                wh3Var2.f();
                xh3Var.X0();
            } else if (i2 == 3) {
                wh3Var.f();
                xh3Var.X0();
            } else if (i2 == 2) {
                wh3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xh3Var.getContext());
                    String M02 = ki6.M0(2131743168, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    zeVar2.X = ki6.M0(2131743167, null);
                    alertDialog$Builder2.j(ki6.M0(2131747396, null), null);
                    zeVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    xh3Var.Y0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        xh3Var.Y0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        xh3Var.Y0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        xh3Var.Y0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        xh3Var.Y0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        xh3Var.Y0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        xh3Var.Y0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            xh3Var.Y0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !xh3Var.p2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                xh3Var.Y0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= xh3Var.R1.H.size()) {
                                        break;
                                    }
                                    d3f G2 = xh3Var.R1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        kg9 N = xh3Var.m1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -xh3Var.z2;
                                            xh3Var.z2 = f3;
                                            nm.F3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                oy0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            xh3Var.Y0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                xh3Var.w2 = !xh3Var.w2;
                                xh3Var.X0();
                            } else if (i2 == 102) {
                                xh3Var.x2 = !xh3Var.x2;
                                xh3Var.T0();
                            }
                        }
                        z = true;
                    }
                }
                xh3Var.R1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        xh3 xh3Var = this.b;
        switch (b) {
            case 5:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(yv1.ra(j));
                }
                xh3Var.dismiss();
                return;
            default:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.presentFragment(yv1.ra(j));
                }
                xh3Var.dismiss();
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
