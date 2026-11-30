package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qe3 implements jfc, a99, mg7 {
    public final byte a;
    public final ve3 b;

    public qe3(ve3 ve3Var, byte b) {
        this.a = b;
        this.b = ve3Var;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final void b(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe3.b(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        ve3 ve3Var = this.b;
        tac G = ve3Var.S1.G(i - 1);
        if (G != null) {
            ue3 ue3Var = ve3Var.f2;
            ue3 ue3Var2 = ve3Var.e2;
            ue3 ue3Var3 = ve3Var.d2;
            ue3 ue3Var4 = ve3Var.g2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = ve3Var.r2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !ve3Var.k2;
                ve3Var.k2 = z2;
                ((knb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    ue3Var3.g(i5);
                } else if (i4 == 1) {
                    ue3Var2.g(i5);
                    ve3Var.c1();
                } else if (i2 == 3) {
                    ue3Var.g(i5);
                    ve3Var.c1();
                } else if (i4 == 2) {
                    ue3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ve3Var.getContext());
                        String M0 = sc6.M0(2131743366, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = sc6.M0(2131743365, null);
                        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                        hdVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        ve3Var.d1();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        ve3Var.d1();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        ve3Var.d1();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        ve3Var.d1();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        ve3Var.d1();
                    }
                    ve3Var.S1.O(true);
                } else if (i3 == 40) {
                    ve3Var.t2 = !ve3Var.t2;
                    ve3Var.T0();
                    ve3Var.S1.O(true);
                    ve3Var.E0();
                } else if (i2 == 100) {
                    ve3Var.w2 = false;
                    boolean z3 = !ve3Var.x2;
                    ve3Var.x2 = z3;
                    ve3Var.y2 = z3;
                    ve3Var.T0();
                    ve3Var.S1.O(true);
                    ve3Var.E0();
                    ve3Var.c1();
                } else if (i3 == 38) {
                    boolean z4 = ve3Var.b2;
                    ve3Var.b2 = !z4;
                    if (!z4) {
                        zArr = ve3Var.i2;
                    } else {
                        zArr = ve3Var.h2;
                    }
                    if (ue3Var4.g != 0) {
                        ue3Var4.e = zArr;
                        ue3Var4.h();
                        ue3Var4.i();
                    }
                    ve3Var.S1.O(true);
                    ve3Var.d1();
                }
            } else if (i2 == 0) {
                ue3Var3.f();
            } else if (i2 == 1) {
                ue3Var2.f();
                ve3Var.c1();
            } else if (i2 == 3) {
                ue3Var.f();
                ve3Var.c1();
            } else if (i2 == 2) {
                ue3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ve3Var.getContext());
                    String M02 = sc6.M0(2131743366, null);
                    hd hdVar2 = alertDialog$Builder2.a;
                    hdVar2.S = M02;
                    hdVar2.U = sc6.M0(2131743365, null);
                    alertDialog$Builder2.j(sc6.M0(2131747550, null), null);
                    hdVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    ve3Var.d1();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        ve3Var.d1();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        ve3Var.d1();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        ve3Var.d1();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        ve3Var.d1();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        ve3Var.d1();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        ve3Var.d1();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            ve3Var.d1();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !ve3Var.q2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                ve3Var.d1();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= ve3Var.S1.E.size()) {
                                        break;
                                    }
                                    tac G2 = ve3Var.S1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        na9 L = ve3Var.n1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -ve3Var.A2;
                                            ve3Var.A2 = f3;
                                            gl.B3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                yw0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            ve3Var.d1();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                ve3Var.x2 = !ve3Var.x2;
                                ve3Var.c1();
                            } else if (i2 == 102) {
                                ve3Var.y2 = !ve3Var.y2;
                                ve3Var.Y0();
                            }
                        }
                        z = true;
                    }
                }
                ve3Var.S1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        ve3 ve3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(cv1.ga(j));
                }
                ve3Var.dismiss();
                return;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(cv1.ga(j));
                }
                ve3Var.dismiss();
                return;
        }
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
