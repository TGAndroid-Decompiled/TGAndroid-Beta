package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vk3 implements nyc, jo9, ys7 {
    public final byte a;
    public final bl3 b;

    public vk3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void b(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk3.b(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        bl3 bl3Var = this.b;
        htc G = bl3Var.R1.G(i - 1);
        if (G != null) {
            al3 al3Var = bl3Var.e2;
            al3 al3Var2 = bl3Var.d2;
            al3 al3Var3 = bl3Var.c2;
            al3 al3Var4 = bl3Var.f2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = bl3Var.q2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !bl3Var.j2;
                bl3Var.j2 = z2;
                ((f5c) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    al3Var3.g(i5);
                } else if (i4 == 1) {
                    al3Var2.g(i5);
                    bl3Var.X0();
                } else if (i2 == 3) {
                    al3Var.g(i5);
                    bl3Var.X0();
                } else if (i4 == 2) {
                    al3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bl3Var.getContext());
                        String M0 = xo6.M0(2131743165, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = xo6.M0(2131743164, null);
                        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                        efVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        bl3Var.Y0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        bl3Var.Y0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        bl3Var.Y0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        bl3Var.Y0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        bl3Var.Y0();
                    }
                    bl3Var.R1.O(true);
                } else if (i3 == 40) {
                    bl3Var.s2 = !bl3Var.s2;
                    bl3Var.O0();
                    bl3Var.R1.O(true);
                    bl3Var.z0();
                } else if (i2 == 100) {
                    bl3Var.v2 = false;
                    boolean z3 = !bl3Var.w2;
                    bl3Var.w2 = z3;
                    bl3Var.x2 = z3;
                    bl3Var.O0();
                    bl3Var.R1.O(true);
                    bl3Var.z0();
                    bl3Var.X0();
                } else if (i3 == 38) {
                    boolean z4 = bl3Var.a2;
                    bl3Var.a2 = !z4;
                    if (!z4) {
                        zArr = bl3Var.h2;
                    } else {
                        zArr = bl3Var.g2;
                    }
                    if (al3Var4.g != 0) {
                        al3Var4.e = zArr;
                        al3Var4.h();
                        al3Var4.i();
                    }
                    bl3Var.R1.O(true);
                    bl3Var.Y0();
                }
            } else if (i2 == 0) {
                al3Var3.f();
            } else if (i2 == 1) {
                al3Var2.f();
                bl3Var.X0();
            } else if (i2 == 3) {
                al3Var.f();
                bl3Var.X0();
            } else if (i2 == 2) {
                al3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bl3Var.getContext());
                    String M02 = xo6.M0(2131743165, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    efVar2.X = xo6.M0(2131743164, null);
                    alertDialog$Builder2.j(xo6.M0(2131747393, null), null);
                    efVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    bl3Var.Y0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        bl3Var.Y0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        bl3Var.Y0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        bl3Var.Y0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        bl3Var.Y0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        bl3Var.Y0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        bl3Var.Y0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            bl3Var.Y0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !bl3Var.p2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                bl3Var.Y0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= bl3Var.R1.H.size()) {
                                        break;
                                    }
                                    htc G2 = bl3Var.R1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        vp9 N = bl3Var.m1.N(i6 + 1);
                                        if (N != null) {
                                            View view2 = N.a;
                                            float f3 = -bl3Var.z2;
                                            bl3Var.z2 = f3;
                                            cn.E3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                tz0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            bl3Var.Y0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                bl3Var.w2 = !bl3Var.w2;
                                bl3Var.X0();
                            } else if (i2 == 102) {
                                bl3Var.x2 = !bl3Var.x2;
                                bl3Var.T0();
                            }
                        }
                        z = true;
                    }
                }
                bl3Var.R1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 5:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(yx1.na(j));
                }
                bl3Var.dismiss();
                return;
            default:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    R2.presentFragment(yx1.na(j));
                }
                bl3Var.dismiss();
                return;
        }
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
