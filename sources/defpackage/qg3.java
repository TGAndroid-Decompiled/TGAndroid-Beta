package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class qg3 implements alc, ne9, tk7 {
    public final byte a;
    public final vg3 b;

    public qg3(vg3 vg3Var, byte b) {
        this.a = b;
        this.b = vg3Var;
    }

    @Override
    public final void b(int r18, org.telegram.tgnet.TLObject r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg3.b(int, org.telegram.tgnet.TLObject):void");
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        boolean z;
        boolean[] zArr;
        vg3 vg3Var = this.b;
        ggc G = vg3Var.O1.G(i - 1);
        if (G != null) {
            ug3 ug3Var = vg3Var.b2;
            ug3 ug3Var2 = vg3Var.a2;
            ug3 ug3Var3 = vg3Var.Z1;
            ug3 ug3Var4 = vg3Var.c2;
            TLRPC.TL_chatBannedRights tL_chatBannedRights = vg3Var.n2;
            int i2 = G.d;
            if (i2 == 103) {
                boolean z2 = !vg3Var.g2;
                vg3Var.g2 = z2;
                ((etb) view).setChecked(z2);
                return;
            }
            int i3 = G.a;
            if (i3 == 37) {
                int i4 = i2 >>> 24;
                int i5 = 16777215 & i2;
                if (i4 == 0) {
                    ug3Var3.g(i5);
                } else if (i4 == 1) {
                    ug3Var2.g(i5);
                    vg3Var.W0();
                } else if (i2 == 3) {
                    ug3Var.g(i5);
                    vg3Var.W0();
                } else if (i4 == 2) {
                    ug3Var4.g(i5);
                }
            } else if (i3 != 36 && i3 != 35) {
                if (i3 == 39) {
                    if (G.u) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg3Var.getContext());
                        String M0 = jh6.M0(2131743293, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        ceVar.U = jh6.M0(2131743292, null);
                        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                        ceVar.show();
                        return;
                    }
                    if (i2 == 2) {
                        tL_chatBannedRights.invite_users = !tL_chatBannedRights.invite_users;
                        vg3Var.X0();
                    } else if (i2 == 3) {
                        tL_chatBannedRights.pin_messages = !tL_chatBannedRights.pin_messages;
                        vg3Var.X0();
                    } else if (i2 == 4) {
                        tL_chatBannedRights.change_info = !tL_chatBannedRights.change_info;
                        vg3Var.X0();
                    } else if (i2 == 5) {
                        tL_chatBannedRights.manage_topics = !tL_chatBannedRights.manage_topics;
                        vg3Var.X0();
                    } else if (i2 == 0) {
                        tL_chatBannedRights.send_plain = !tL_chatBannedRights.send_plain;
                        vg3Var.X0();
                    }
                    vg3Var.O1.O(true);
                } else if (i3 == 40) {
                    vg3Var.p2 = !vg3Var.p2;
                    vg3Var.N0();
                    vg3Var.O1.O(true);
                    vg3Var.y0();
                } else if (i2 == 100) {
                    vg3Var.s2 = false;
                    boolean z3 = !vg3Var.t2;
                    vg3Var.t2 = z3;
                    vg3Var.u2 = z3;
                    vg3Var.N0();
                    vg3Var.O1.O(true);
                    vg3Var.y0();
                    vg3Var.W0();
                } else if (i3 == 38) {
                    boolean z4 = vg3Var.X1;
                    vg3Var.X1 = !z4;
                    if (!z4) {
                        zArr = vg3Var.e2;
                    } else {
                        zArr = vg3Var.d2;
                    }
                    if (ug3Var4.g != 0) {
                        ug3Var4.e = zArr;
                        ug3Var4.h();
                        ug3Var4.i();
                    }
                    vg3Var.O1.O(true);
                    vg3Var.X0();
                }
            } else if (i2 == 0) {
                ug3Var3.f();
            } else if (i2 == 1) {
                ug3Var2.f();
                vg3Var.W0();
            } else if (i2 == 3) {
                ug3Var.f();
                vg3Var.W0();
            } else if (i2 == 2) {
                ug3Var4.f();
            } else if (i3 == 35) {
                if (G.u) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vg3Var.getContext());
                    String M02 = jh6.M0(2131743293, null);
                    ce ceVar2 = alertDialog$Builder2.a;
                    ceVar2.S = M02;
                    ceVar2.U = jh6.M0(2131743292, null);
                    alertDialog$Builder2.j(jh6.M0(2131747489, null), null);
                    ceVar2.show();
                    return;
                }
                if (i2 == 6) {
                    z = true;
                    tL_chatBannedRights.send_photos = !tL_chatBannedRights.send_photos;
                    vg3Var.X0();
                } else {
                    z = true;
                    if (i2 == 7) {
                        tL_chatBannedRights.send_videos = !tL_chatBannedRights.send_videos;
                        vg3Var.X0();
                    } else if (i2 == 9) {
                        tL_chatBannedRights.send_audios = !tL_chatBannedRights.send_audios;
                        vg3Var.X0();
                    } else if (i2 == 8) {
                        tL_chatBannedRights.send_docs = !tL_chatBannedRights.send_docs;
                        vg3Var.X0();
                    } else if (i2 == 11) {
                        tL_chatBannedRights.send_roundvideos = !tL_chatBannedRights.send_roundvideos;
                        vg3Var.X0();
                    } else if (i2 == 10) {
                        tL_chatBannedRights.send_voices = !tL_chatBannedRights.send_voices;
                        vg3Var.X0();
                    } else if (i2 == 15) {
                        tL_chatBannedRights.send_reactions = !tL_chatBannedRights.send_reactions;
                        vg3Var.X0();
                    } else {
                        if (i2 == 12) {
                            boolean z5 = !tL_chatBannedRights.send_stickers;
                            tL_chatBannedRights.send_inline = z5;
                            tL_chatBannedRights.send_gifs = z5;
                            tL_chatBannedRights.send_games = z5;
                            tL_chatBannedRights.send_stickers = z5;
                            vg3Var.X0();
                        } else if (i2 == 14) {
                            if (!tL_chatBannedRights.send_plain && !vg3Var.m2.send_plain) {
                                tL_chatBannedRights.embed_links = !tL_chatBannedRights.embed_links;
                                vg3Var.X0();
                            } else {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= vg3Var.O1.E.size()) {
                                        break;
                                    }
                                    ggc G2 = vg3Var.O1.G(i6);
                                    if (G2.a == 39 && G2.d == 0) {
                                        zf9 L = vg3Var.j1.L(i6 + 1);
                                        if (L != null) {
                                            View view2 = L.a;
                                            float f3 = -vg3Var.w2;
                                            vg3Var.w2 = f3;
                                            am.D3(f3, view2, null);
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
                            vg3Var.X0();
                        } else {
                            z = true;
                            if (i2 == 101) {
                                vg3Var.t2 = !vg3Var.t2;
                                vg3Var.W0();
                            } else if (i2 == 102) {
                                vg3Var.u2 = !vg3Var.u2;
                                vg3Var.S0();
                            }
                        }
                        z = true;
                    }
                }
                vg3Var.O1.O(z);
            }
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        vg3 vg3Var = this.b;
        switch (b) {
            case 5:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(hw1.ha(j));
                }
                vg3Var.dismiss();
                return;
            default:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.presentFragment(hw1.ha(j));
                }
                vg3Var.dismiss();
                return;
        }
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
