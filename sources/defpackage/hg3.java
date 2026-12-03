package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hg3 implements tic, bc9, jj7 {
    public final byte a;
    public final mg3 b;

    public hg3(mg3 mg3Var, byte b) {
        this.a = b;
        this.b = mg3Var;
    }

    @Override
    public final void c(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg3.c(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        mg3 mg3Var = this.b;
        cec G = mg3Var.O1.G(i - 1);
        if (G != null) {
            lg3 lg3Var = mg3Var.b2;
            lg3 lg3Var2 = mg3Var.a2;
            lg3 lg3Var3 = mg3Var.Z1;
            lg3 lg3Var4 = mg3Var.c2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = mg3Var.n2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !mg3Var.g2;
                mg3Var.g2 = z2;
                ((tqb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    lg3Var3.g(i5);
                } else if (i4 == 1) {
                    lg3Var2.g(i5);
                    mg3Var.W0();
                } else if (i2 == 3) {
                    lg3Var.g(i5);
                    mg3Var.W0();
                } else if (i4 == 2) {
                    lg3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mg3Var.getContext());
                        String M0 = qf6.M0(2131743357, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = qf6.M0(2131743356, null);
                        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                        qdVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        mg3Var.X0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        mg3Var.X0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        mg3Var.X0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        mg3Var.X0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        mg3Var.X0();
                    }
                    mg3Var.O1.O(true);
                } else if (i3 == 40) {
                    mg3Var.p2 = !mg3Var.p2;
                    mg3Var.N0();
                    mg3Var.O1.O(true);
                    mg3Var.y0();
                } else if (i2 == 100) {
                    mg3Var.s2 = false;
                    boolean z3 = !mg3Var.t2;
                    mg3Var.t2 = z3;
                    mg3Var.u2 = z3;
                    mg3Var.N0();
                    mg3Var.O1.O(true);
                    mg3Var.y0();
                    mg3Var.W0();
                } else if (i3 == 38) {
                    boolean z4 = mg3Var.X1;
                    mg3Var.X1 = !z4;
                    if (!z4) {
                        zArr = mg3Var.e2;
                    } else {
                        zArr = mg3Var.d2;
                    }
                    if (lg3Var4.g != 0) {
                        lg3Var4.e = zArr;
                        lg3Var4.h();
                        lg3Var4.i();
                    }
                    mg3Var.O1.O(true);
                    mg3Var.X0();
                }
            } else if (i2 == 0) {
                lg3Var3.f();
            } else if (i2 == 1) {
                lg3Var2.f();
                mg3Var.W0();
            } else if (i2 == 3) {
                lg3Var.f();
                mg3Var.W0();
            } else if (i2 == 2) {
                lg3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mg3Var.getContext());
                    String M02 = qf6.M0(2131743357, null);
                    qd qdVar2 = alertDialog$Builder2.a;
                    qdVar2.S = M02;
                    qdVar2.U = qf6.M0(2131743356, null);
                    alertDialog$Builder2.j(qf6.M0(2131747545, null), null);
                    qdVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    mg3Var.X0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        mg3Var.X0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        mg3Var.X0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        mg3Var.X0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        mg3Var.X0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        mg3Var.X0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        mg3Var.X0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            mg3Var.X0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !mg3Var.m2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                mg3Var.X0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= mg3Var.O1.E.size()) {
                                        break;
                                    }
                                    cec G2 = mg3Var.O1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        pd9 L = mg3Var.j1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -mg3Var.w2;
                                            mg3Var.w2 = f3;
                                            pl.C3(f3, view2, null);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                                wx0.APP_ERROR.a();
                                return;
                            }
                        } else if (i2 == 13) {
                            z = true;
                            tL_chatBannedRights.send_polls = !tL_chatBannedRights.send_polls;
                            mg3Var.X0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                mg3Var.t2 = !mg3Var.t2;
                                mg3Var.W0();
                            } else if (i2 == 102) {
                                mg3Var.u2 = !mg3Var.u2;
                                mg3Var.S0();
                            }
                        }
                        z = true;
                    }
                }
                mg3Var.O1.O(z);
            }
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        mg3 mg3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(cw1.ga(j));
                }
                mg3Var.dismiss();
                return;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(cw1.ga(j));
                }
                mg3Var.dismiss();
                return;
        }
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
