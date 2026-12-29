package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class sh3 implements xbf, rg9, wm7 {
    public final byte a;
    public final yh3 b;

    public sh3(yh3 yh3Var, byte b) {
        this.a = b;
        this.b = yh3Var;
    }

    @Override
    public final void b(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh3.b(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        yh3 yh3Var = this.b;
        v6f G = yh3Var.R1.G(i - 1);
        if (G != null) {
            xh3 xh3Var = yh3Var.e2;
            xh3 xh3Var2 = yh3Var.d2;
            xh3 xh3Var3 = yh3Var.c2;
            xh3 xh3Var4 = yh3Var.f2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = yh3Var.q2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !yh3Var.j2;
                yh3Var.j2 = z2;
                ((sie) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    xh3Var3.g(i5);
                } else if (i4 == 1) {
                    xh3Var2.g(i5);
                    yh3Var.X0();
                } else if (i2 == 3) {
                    xh3Var.g(i5);
                    yh3Var.X0();
                } else if (i4 == 2) {
                    xh3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh3Var.getContext());
                        String M0 = fj6.M0(2131743134, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(2131743133, null);
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        zeVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        yh3Var.Y0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        yh3Var.Y0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        yh3Var.Y0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        yh3Var.Y0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        yh3Var.Y0();
                    }
                    yh3Var.R1.O(true);
                } else if (i3 == 40) {
                    yh3Var.s2 = !yh3Var.s2;
                    yh3Var.O0();
                    yh3Var.R1.O(true);
                    yh3Var.z0();
                } else if (i2 == 100) {
                    yh3Var.v2 = false;
                    boolean z3 = !yh3Var.w2;
                    yh3Var.w2 = z3;
                    yh3Var.x2 = z3;
                    yh3Var.O0();
                    yh3Var.R1.O(true);
                    yh3Var.z0();
                    yh3Var.X0();
                } else if (i3 == 38) {
                    boolean z4 = yh3Var.a2;
                    yh3Var.a2 = !z4;
                    if (!z4) {
                        zArr = yh3Var.h2;
                    } else {
                        zArr = yh3Var.g2;
                    }
                    if (xh3Var4.g != 0) {
                        xh3Var4.e = zArr;
                        xh3Var4.h();
                        xh3Var4.i();
                    }
                    yh3Var.R1.O(true);
                    yh3Var.Y0();
                }
            } else if (i2 == 0) {
                xh3Var3.f();
            } else if (i2 == 1) {
                xh3Var2.f();
                yh3Var.X0();
            } else if (i2 == 3) {
                xh3Var.f();
                yh3Var.X0();
            } else if (i2 == 2) {
                xh3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yh3Var.getContext());
                    String M02 = fj6.M0(2131743134, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    zeVar2.X = fj6.M0(2131743133, null);
                    alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                    zeVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    yh3Var.Y0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        yh3Var.Y0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        yh3Var.Y0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        yh3Var.Y0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        yh3Var.Y0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        yh3Var.Y0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        yh3Var.Y0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            yh3Var.Y0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !yh3Var.p2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                yh3Var.Y0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= yh3Var.R1.H.size()) {
                                        break;
                                    }
                                    v6f G2 = yh3Var.R1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        ci9 N = yh3Var.m1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -yh3Var.z2;
                                            yh3Var.z2 = f3;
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
                            yh3Var.Y0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                yh3Var.w2 = !yh3Var.w2;
                                yh3Var.X0();
                            } else if (i2 == 102) {
                                yh3Var.x2 = !yh3Var.x2;
                                yh3Var.T0();
                            }
                        }
                        z = true;
                    }
                }
                yh3Var.R1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        yh3 yh3Var = this.b;
        switch (b) {
            case 5:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(yv1.ra(j));
                }
                yh3Var.dismiss();
                return;
            default:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.presentFragment(yv1.ra(j));
                }
                yh3Var.dismiss();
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
