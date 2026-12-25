package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tk3 implements fxc, jn9, ks7 {
    public final byte a;
    public final zk3 b;

    public tk3(zk3 zk3Var, byte b) {
        this.a = b;
        this.b = zk3Var;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void b(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk3.b(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        zk3 zk3Var = this.b;
        yrc G = zk3Var.R1.G(i - 1);
        if (G != null) {
            yk3 yk3Var = zk3Var.e2;
            yk3 yk3Var2 = zk3Var.d2;
            yk3 yk3Var3 = zk3Var.c2;
            yk3 yk3Var4 = zk3Var.f2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = zk3Var.q2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !zk3Var.j2;
                zk3Var.j2 = z2;
                ((z3c) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    yk3Var3.g(i5);
                } else if (i4 == 1) {
                    yk3Var2.g(i5);
                    zk3Var.X0();
                } else if (i2 == 3) {
                    yk3Var.g(i5);
                    zk3Var.X0();
                } else if (i4 == 2) {
                    yk3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zk3Var.getContext());
                        String M0 = uo6.M0(2131743168, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = uo6.M0(2131743167, null);
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        efVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        zk3Var.Y0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        zk3Var.Y0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        zk3Var.Y0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        zk3Var.Y0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        zk3Var.Y0();
                    }
                    zk3Var.R1.O(true);
                } else if (i3 == 40) {
                    zk3Var.s2 = !zk3Var.s2;
                    zk3Var.O0();
                    zk3Var.R1.O(true);
                    zk3Var.z0();
                } else if (i2 == 100) {
                    zk3Var.v2 = false;
                    boolean z3 = !zk3Var.w2;
                    zk3Var.w2 = z3;
                    zk3Var.x2 = z3;
                    zk3Var.O0();
                    zk3Var.R1.O(true);
                    zk3Var.z0();
                    zk3Var.X0();
                } else if (i3 == 38) {
                    boolean z4 = zk3Var.a2;
                    zk3Var.a2 = !z4;
                    if (!z4) {
                        zArr = zk3Var.h2;
                    } else {
                        zArr = zk3Var.g2;
                    }
                    if (yk3Var4.g != 0) {
                        yk3Var4.e = zArr;
                        yk3Var4.h();
                        yk3Var4.i();
                    }
                    zk3Var.R1.O(true);
                    zk3Var.Y0();
                }
            } else if (i2 == 0) {
                yk3Var3.f();
            } else if (i2 == 1) {
                yk3Var2.f();
                zk3Var.X0();
            } else if (i2 == 3) {
                yk3Var.f();
                zk3Var.X0();
            } else if (i2 == 2) {
                yk3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zk3Var.getContext());
                    String M02 = uo6.M0(2131743168, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    efVar2.X = uo6.M0(2131743167, null);
                    alertDialog$Builder2.j(uo6.M0(2131747396, null), null);
                    efVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    zk3Var.Y0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        zk3Var.Y0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        zk3Var.Y0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        zk3Var.Y0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        zk3Var.Y0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        zk3Var.Y0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        zk3Var.Y0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            zk3Var.Y0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !zk3Var.p2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                zk3Var.Y0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= zk3Var.R1.H.size()) {
                                        break;
                                    }
                                    yrc G2 = zk3Var.R1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        vo9 N = zk3Var.m1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -zk3Var.z2;
                                            zk3Var.z2 = f3;
                                            cn.E3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                sz0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            zk3Var.Y0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                zk3Var.w2 = !zk3Var.w2;
                                zk3Var.X0();
                            } else if (i2 == 102) {
                                zk3Var.x2 = !zk3Var.x2;
                                zk3Var.T0();
                            }
                        }
                        z = true;
                    }
                }
                zk3Var.R1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        zk3 zk3Var = this.b;
        switch (b) {
            case 5:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(wx1.oa(j));
                }
                zk3Var.dismiss();
                return;
            default:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.presentFragment(wx1.oa(j));
                }
                zk3Var.dismiss();
                return;
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
